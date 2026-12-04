# -*- coding: utf-8 -*-

def add_inline_functions(fname):
    with open(fname, 'r', encoding='utf-8') as f:
        c = f.read()

    inline_helpers = """    // ==============================================================
    // SEPET SATIR İÇİ DİNAMİK DEĞER GÜNCELLEME FONKSİYONLARI
    // ==============================================================
    function updateCartItemFob(idx, val) {
        if (!cart[idx]) return;
        const num = parseFloat(val);
        if (!isNaN(num) && num >= 0) {
            cart[idx].fob = num;
            recalculateCart();
        }
    }

    function updateCartItemDuty(idx, val) {
        if (!cart[idx]) return;
        const num = parseFloat(val);
        if (!isNaN(num) && num >= 0 && num <= 100) {
            cart[idx].customDutyRate = num;
            cart[idx].dutyRate = num;
            recalculateCart();
        }
    }

    function updateCartItemIgv(idx, val) {
        if (!cart[idx]) return;
        const num = parseFloat(val);
        if (!isNaN(num) && num >= 0 && num <= 100) {
            cart[idx].customIgvRate = num;
            cart[idx].igvRate = num;
            recalculateCart();
        }
    }

    function updateCartItemOtv(idx, val) {
        if (!cart[idx]) return;
        const num = parseFloat(val);
        if (!isNaN(num) && num >= 0 && num <= 100) {
            cart[idx].customOtvRate = num;
            cart[idx].otvRate = num;
            recalculateCart();
        }
    }
"""

    target = "    function changeItemQty(idx, delta) {\n        if (!cart[idx]) return;\n        cart[idx].qty = Math.max(1, cart[idx].qty + delta);\n        recalculateCart();\n    }"

    if "function updateCartItemDuty" not in c:
        if target in c:
            c = c.replace(target, target + "\n\n" + inline_helpers)
            print(f"Added inline helpers to {fname}")
        else:
            print(f"target not found in {fname}")
    else:
        print(f"inline helpers already present in {fname}")

    with open(fname, 'w', encoding='utf-8') as f:
        f.write(c)

for f in ['MRYTECH_CRM_2.html', 'MRYTECH_CRM.html']:
    add_inline_functions(f)
