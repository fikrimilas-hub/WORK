# Multi-Agent Engineering Workflow Architecture

**Sürüm:** 1.0.0  
**Tarih:** 2026-11-21  
**Platform:** Antigravity Native Orchestration (`invoke_subagent`, `define_subagent`, `swarm`, `run_workflow`)

Bu doküman, karmaşık mühendislik görevlerinin tek bir bağlam penceresinde sıkışmadan, roller arasında ayrıştırılarak ve bağımsız doğrulamayla yürütülmesi için standart çoklu ajan mimarisini tanımlar.

---

## 1. Rol Matrisi ve Antigravity Eşleşmesi

| Rol | Sorumluluk | Yerleşik Antigravity Aracı / Becerisi | Çalışma Alanı Modu |
| :--- | :--- | :--- | :--- |
| **Architect / Coordinator** | Görev ayrıştırma, risk analizi, kabul kriteri tanımı, nihai karar ve kullanıcı iletişimi | Ana Ajan (Coordinator) | `inherit` |
| **Researcher** | Kod tabanı, belge ve konfigürasyon taraması; salt okunur analiz | `invoke_subagent` (`TypeName: "research"`) | `inherit` (salt okunur) |
| **Implementer** | Belirlenen dosya kapsamında kod/belge üretimi ve yerel test | `invoke_subagent` (`TypeName: "self"`) veya `swarm` (`action: "add"`) | `inherit` (tek yazıcı) / `share` (paralel yazıcılar) |
| **Reviewer** | Değişikliğin kabul kriterleri, güvenlik ve regresyon açısından bağımsız denetimi | `fast-review` (1 inceleyici) veya `panel-majority-vote` (3 inceleyici) | `inherit` (salt okunur) |
| **QA / Verifier** | Sentaks, lint, test, gizli anahtar taraması ve `git diff` doğrulaması | `quality-gate-runner` + `validation-gates` | `inherit` |
| **Browser Verifier** | Canlı web arayüzü, konsol hatası ve kullanıcı akışı kontrolü | `invoke_subagent` (`TypeName: "browser"`) | Tarayıcı (DevTools) |

---

## 2. Orkestrasyon Kalıpları

### Kalıp A: Standart Değişiklik (Orta Ölçekli Görev)
```text
Coordinator (Plan + Kabul Kriteri)
   ├──► Researcher (İlgili dosyalar ve bağımlılık taraması)
   └──► Implementer (Yedek + Değişiklik + Birim Test)
           └──► QA (quality-gate-runner)
                   └──► Reviewer (fast-review -> PASS / FAIL)
```

### Kalıp B: Paralel Modül Çalışması (Büyük Görev)
- Birden fazla bağımsız modül/dosya grubu aynı anda düzenlenecekse:
  - **Kod tabanlı fan-out / pipeline:** `run_workflow` (bkz. `run-workflow` becerisi).
  - **Sürü (Swarm) işbirliği:** `swarm` ile `workspace: "share"` kullanarak her yazıcıya izole çalışma kopyası verilir; iş bittiğinde sonuçlar ana çalışma kopyasına alınır.

### Kalıp C: Yüksek Riskli Değişiklik (Auth, Veri Silme, Migrasyon, Güvenlik)
- `fast-review` yerine `panel-majority-vote` uygulanır (3 izole inceleyici; çoğunluk kararı + tüm `MUST-FIX` maddelerinin giderilmesi zorunlu).

---

## 3. Alt Ajan Görevlendirme (Brief) Standardı

Her alt ajan çağrısı şu 4 bilgiyi açıkça içermelidir:
1. **Hedef ve Kapsam:** Hangi sorunun çözüleceği ve **yalnızca hangi dosyalara** dokunulabileceği.
2. **Kabul Kriterleri:** İşin "tamamlandı" sayılması için ölçülebilir koşullar.
3. **Kısıtlar:** Yedekleme zorunluluğu, dokunulmayacak alanlar, gizli bilgi yasağı.
4. **Beklenen Çıktı:** Değiştirilen dosyalar, çalıştırılan komutlar ve ham sonuç özeti.

---

## 4. Hata Yönetimi ve Eskalasyon

- **1. veya 2. `FAIL`:** Geri bildirim yazara iletilir, düzeltilir ve tekrar incelenir.
- **3. `FAIL`:** `panel-majority-vote` devreye alınır veya görev durdurulup kanıtlarla kullanıcıya raporlanır.
- **Desteklenmeyen Yetenek:** Ortamda bulunmayan bir araç/eklenti varsa uydurma yapılmaz; kısıt raporlanır ve en uygun yerel alternatif uygulanır.
