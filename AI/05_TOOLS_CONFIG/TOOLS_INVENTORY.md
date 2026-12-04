# AI Tools & Configuration Inventory (`05_TOOLS_CONFIG`)

> **GÜVENLİK KURALI:** Bu klasörde hiçbir API anahtarı, OAuth token, parola veya gerçek `.env` / `mcp_config.json` kopyası tutulmaz. Yalnızca konum haritası ve şablonlar yer alır.

## Kurulu Araçlar ve Yapılandırma Yolları

| Araç | Yapılandırma Yolu (Yerinde Korunur) | Durum |
| :--- | :--- | :--- |
| **Antigravity Global Rules** | `C:\Users\DELL\.gemini\GEMINI.md` | Aktif (3.180 byte < 24 KB limit) |
| **Antigravity Global Config** | `C:\Users\DELL\.gemini\config\` (`config.json`, `mcp_config.json`, `plugins/`, `skills/`) | Aktif (4 plugin, 30 skill, 6 MCP tanımı) |
| **Antigravity Workspace Rules** | `C:\Users\DELL\OneDrive\Desktop\WORK\AGENTS.md` | Aktif (2.289 byte < 24 KB limit) |
| **Antigravity IDE** | `C:\Users\DELL\.antigravity-ide\` | Kurulu |
| **Gemini Desktop** | `C:\Users\DELL\AppData\Roaming\Gemini` | Kurulu (`@Google Drive` → `AI_Hafiza`) |
| **Claude (Anthropic)** | `C:\Users\DELL\.claude` | Kurulu (Google Drive bağlayıcısı → `AI_Hafiza`) |
| **Codex** | `C:\Users\DELL\.codex` | Global dizin mevcut |
| **VS Code Workspace** | `C:\Users\DELL\OneDrive\Desktop\WORK\.vscode\settings.json` | Mevcut |
| **Kalite Kapısı Politikası** | `../../.antigravity/quality-gates.json` | Aktif |

## Yerel Runtime Ortamı
- **Shell:** Windows PowerShell 5.1 (`pwsh` kurulu değil — betikler PS 5.1 uyumlu yazılır)
- **Git:** `C:\Program Files\Git\cmd\git.exe` (`core.symlinks = false`)
- **Python:** `C:\Python314\python.exe` (+ `WORK\.venv`)
- **Node.js / npm:** `C:\Program Files\nodejs\node.exe`
