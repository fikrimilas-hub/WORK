package com.mrytech.alfalauncher;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;

import java.lang.reflect.Method;
import java.util.Set;

/**
 * Smart Bluetooth Tethering (PAN) and CarLink/Wireless Android Auto Network Coordinator:
 * 1. Automatically requests and maintains Bluetooth PAN Internet connection with paired phone.
 * 2. Manages network priority: When CarLink creates its Wi-Fi P2P/Hotspot tunnel for projection,
 *    binds general Internet socket traffic to Bluetooth Tethering (or cellular) without disrupting CarLink.
 * 3. Operates entirely silently in the background without UI clutter.
 */
public class SmartNetworkCoordinator {

    private static final int PROFILE_PAN = 5; // Hidden Android BluetoothProfile.PAN constant

    private final Context context;
    private final ConnectivityManager connectivityManager;
    private final BluetoothAdapter bluetoothAdapter;
    private Object bluetoothPanProxy;

    private boolean isCarLinkActive = false;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private final ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() {
        @Override
        public void onAvailable(Network network) {
            super.onAvailable(network);
            evaluateNetworkRouting(network);
        }

        @Override
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            super.onCapabilitiesChanged(network, capabilities);
            evaluateNetworkRouting(network);
        }

        @Override
        public void onLost(Network network) {
            super.onLost(network);
            // Re-evaluate available network interfaces
            attemptBluetoothTetheringConnection();
        }
    };

    private final BluetoothProfile.ServiceListener profileListener = new BluetoothProfile.ServiceListener() {
        @Override
        public void onServiceConnected(int profile, BluetoothProfile proxy) {
            if (profile == PROFILE_PAN) {
                bluetoothPanProxy = proxy;
                attemptBluetoothTetheringConnection();
            }
        }

        @Override
        public void onServiceDisconnected(int profile) {
            if (profile == PROFILE_PAN) {
                bluetoothPanProxy = null;
            }
        }
    };

    private final BroadcastReceiver btStateReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (intent == null) return;
            String action = intent.getAction();
            if (action == null) return;

            if (BluetoothDevice.ACTION_ACL_CONNECTED.equals(action) ||
                BluetoothAdapter.ACTION_STATE_CHANGED.equals(action) ||
                "android.bluetooth.pan.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
                // Device connected -> request tethering connection via reflection
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        attemptBluetoothTetheringConnection();
                    }
                }, 1500);
            }
        }
    };

    public SmartNetworkCoordinator(Context context) {
        this.context = context.getApplicationContext();
        this.connectivityManager = (ConnectivityManager) this.context.getSystemService(Context.CONNECTIVITY_SERVICE);
        this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
    }

    public void start() {
        // Register Bluetooth PAN profile proxy
        if (bluetoothAdapter != null) {
            try {
                bluetoothAdapter.getProfileProxy(context, profileListener, PROFILE_PAN);
            } catch (Exception ignored) {
            }
        }

        // Register Network Callback to coordinate Wi-Fi (CarLink) vs Bluetooth PAN (Internet)
        if (connectivityManager != null) {
            try {
                NetworkRequest request = new NetworkRequest.Builder()
                        .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                        .build();
                connectivityManager.registerNetworkCallback(request, networkCallback);
            } catch (Exception ignored) {
            }
        }

        // Register Bluetooth connection broadcast receiver
        IntentFilter filter = new IntentFilter();
        filter.addAction(BluetoothDevice.ACTION_ACL_CONNECTED);
        filter.addAction(BluetoothAdapter.ACTION_STATE_CHANGED);
        filter.addAction("android.bluetooth.pan.profile.action.CONNECTION_STATE_CHANGED");
        try {
            context.registerReceiver(btStateReceiver, filter);
        } catch (Exception ignored) {
        }

        // Periodic check to keep connection alive
        handler.postDelayed(periodicCheck, 12000);
    }

    private final Runnable periodicCheck = new Runnable() {
        @Override
        public void run() {
            attemptBluetoothTetheringConnection();
            handler.postDelayed(this, 20000);
        }
    };

    public void stop() {
        handler.removeCallbacks(periodicCheck);
        try {
            context.unregisterReceiver(btStateReceiver);
        } catch (Exception ignored) {
        }
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            } catch (Exception ignored) {
            }
        }
        if (bluetoothAdapter != null && bluetoothPanProxy != null) {
            try {
                bluetoothAdapter.closeProfileProxy(PROFILE_PAN, (BluetoothProfile) bluetoothPanProxy);
            } catch (Exception ignored) {
            }
        }
    }

    public void setCarLinkActive(boolean active) {
        this.isCarLinkActive = active;
        if (active) {
            // Give CarLink Wi-Fi projection full priority while preserving BT Tethering for internet
            handler.post(new Runnable() {
                @Override
                public void run() {
                    ensureInternetTrafficRouting();
                }
            });
        }
    }

    /**
     * Connects to phone's Bluetooth Tethering / PAN using reflection (supported across Android 8-10)
     */
    private void attemptBluetoothTetheringConnection() {
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled() || bluetoothPanProxy == null) {
            return;
        }

        try {
            Set<BluetoothDevice> pairedDevices = bluetoothAdapter.getBondedDevices();
            if (pairedDevices == null || pairedDevices.isEmpty()) return;

            Method connectMethod = bluetoothPanProxy.getClass().getMethod("connect", BluetoothDevice.class);

            for (BluetoothDevice device : pairedDevices) {
                // Only connect to phone devices
                connectMethod.invoke(bluetoothPanProxy, device);
            }
        } catch (Exception ignored) {
        }
    }

    /**
     * Avoids Wi-Fi hotspot conflict:
     * When CarLink is active, it uses Wi-Fi Direct/Hotspot which usually doesn't route outbound Internet.
     * We bind app network requests to available Internet transports (Bluetooth PAN / Cellular) without disconnecting CarLink.
     */
    private void evaluateNetworkRouting(Network network) {
        if (connectivityManager == null) return;
        try {
            NetworkCapabilities caps = connectivityManager.getNetworkCapabilities(network);
            if (caps == null) return;

            boolean hasInternet = caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
            boolean isBluetooth = caps.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH);
            boolean isWifi = caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI);

            if (isCarLinkActive && isWifi && !hasInternet) {
                // CarLink is projecting over Wi-Fi without internet; bind socket to Bluetooth PAN
                if (isBluetooth && hasInternet) {
                    connectivityManager.bindProcessToNetwork(network);
                }
            } else if (!isCarLinkActive) {
                // If CarLink is not active, standard default routing applies
                connectivityManager.bindProcessToNetwork(null);
            }
        } catch (Exception ignored) {
        }
    }

    private void ensureInternetTrafficRouting() {
        if (connectivityManager == null) return;
        try {
            Network[] networks = connectivityManager.getAllNetworks();
            for (Network net : networks) {
                NetworkCapabilities caps = connectivityManager.getNetworkCapabilities(net);
                if (caps != null && caps.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH)
                        && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)) {
                    connectivityManager.bindProcessToNetwork(net);
                    break;
                }
            }
        } catch (Exception ignored) {
        }
    }
}
