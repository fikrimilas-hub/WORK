# GIT GOVERNANCE POLICY (WORK)

**Sürüm:** 2.0  
**Tarih:** 2026-11-21  
**Depo Kökü:** `C:\Users\DELL\OneDrive\Desktop\WORK`  
**Remote:** `origin` → `https://github.com/fikrimilas-hub/WORK.git`

Bu belge, `WORK` geliştirme ortamında veri kaybını, gizli/ticari bilgi sızıntısını ve geçmiş bozulmasını önlemek için zorunlu Git yönetişim kurallarını tanımlar.

---

## 1. Temel İlkeler (İstisnasız)

1. **Asla körlemesine `git add .` veya `git add -A` kullanma.** Her zaman yalnızca ilgili dosya/dizinleri seçici olarak stage et (`git add <dosya_yolu>`).
2. **Asla gizli ticari, mali veya kişisel belge commit etme** (bordrolar, teklifler, fiyat listeleri, sözleşmeler, muhasebe, e-imza, WhatsApp yedekleri, API anahtarları).
3. **Commit öncesi mutlaka `git diff --cached --stat` ve `git status --short` incele.**
4. **İlgisiz değişiklikleri farklı commit'lere ayır** (ör. Antigravity altyapısı ile CRM kod değişikliği aynı commit'te olmamalı).
5. **Kullanıcı onayı olmadan asla `git push --force`, `git reset --hard`, `git clean -fd`, `git rebase` (paylaşılmış geçmişte) veya geçmiş yeniden yazma işlemi yapma.**
6. **Silinen dosyaları kullanıcı onayı olmadan otomatik geri yükleme (`git checkout` / `git restore`).** Özellikle harici disk/USB üzerindeki projeler (ör. `Alfa147Launcher`) bağlanıp karşılaştırılmadan Git kayıtlarına dokunulmaz.
7. **Önemli teknik dokümantasyonu (`AGENTS.md`, `ANTIGRAVITY_*.md`, `.antigravity/docs/`, `.agents/skills/`, `.antigravity/templates/`) sürüm kontrolünde tut.**

---

## 2. Depo ve Dal (Branch) Yönetimi

| Dal Adı | Amaç | Kural |
| :--- | :--- | :--- |
| `main` | Ana kararlı dal | Doğrudan deneysel değişiklik yapılmaz; yalnızca doğrulanmış, temiz commit'ler alınır. |
| `feat/<konu>` | Yeni özellik veya altyapı eklemesi | Örneğin `feat/antigravity-governance` |
| `fix/<konu>` | Hata düzeltmesi | Kök neden + regresyon doğrulaması ile |
| `docs/<konu>` | Yalnızca dokümantasyon / kural güncellemesi | Kalite kapısı + gizli anahtar taraması zorunlu |
| `chore/<konu>` | Bakım, `.gitignore`, şablon düzenlemesi | Kapsam dışı dosyalara dokunulmaz |

- Her çalışma öncesi `git rev-parse --show-toplevel`, `git branch -vv` ve `git status --short` çalıştırılır.

---

## 3. Commit Mesajı Standardı (Conventional Commits)

```text
<tip>(<kapsam>): <kısa ve net özet>

[İsteğe bağlı gövde: Neden bu değişiklik yapıldı, hangi testler çalıştırıldı]
```

- **İzin verilen tipler:** `feat`, `fix`, `docs`, `refactor`, `test`, `chore`, `security`
- **Örnekler:**
  - `chore(antigravity): add master rules, skills, quality gates, and starter template`
  - `docs(governance): add git governance, backup strategy, and OneDrive risk assessment`
  - `security(gitignore): exclude payroll, accounting, and commercial offer files`

---

## 4. Seçici Staging (Selective Staging) Prosedürü

1. `git status --short` ile çalışma ağacını incele.
2. Yalnızca hedef kapsamındaki dosyaları tek tek veya belirli alt klasörle ekle:
   ```powershell
   git add AGENTS.md ANTIGRAVITY_MASTER_RULES.md
   ```
3. Stage edilenleri doğrula:
   ```powershell
   git status --short
   git diff --cached --name-status
   ```
4. Gizli bilgi ve kalite kapısı kontrolünü çalıştır:
   ```powershell
   powershell -ExecutionPolicy Bypass -File ".agents/skills/quality-gate-runner/scripts/run_quality_gates.ps1"
   ```
5. Yalnızca her şey temizse commit oluştur; push için ayrı onay al.

---

## 5. Kod İnceleme ve Kalite Kapıları

- **Standart değişiklikler:** `quality-gate-runner` zorunlu; kod değişikliklerinde `fast-review` uygulanır.
- **Yüksek riskli değişiklikler (güvenlik, `.gitignore`, veri silme/taşıma, mimari):** `panel-majority-vote` veya kullanıcı onayı zorunlu.
- Çalıştırılmayan testler asla "geçti" olarak raporlanmaz.

---

## 6. Hassas Veri Koruması ve Yanlışlıkla Commit Durumunda Kurtarma

- Hassas bir dosya yanlışlıkla stage edildiyse (henüz commit edilmeden):
  - `git reset HEAD -- <dosya>` ile stage'den çıkarılır (dosyanın kendisi silinmez).
- Hassas bir anahtar/parola yanlışlıkla commit edildiyse:
  1. İlgili anahtarı/parolayı **derhal iptal et ve yenile (rotate)**.
  2. Remote'a push edilmediyse kullanıcı onayıyla son commit düzeltilir; push edildiyse geçmiş temizliği (`git filter-repo`) kullanıcı onayıyla planlanır.
- Silinmiş bir dosyanın geri yüklenmesi gerekiyorsa (yalnızca kullanıcı onayı sonrası):
  - Önce mevcut disk durumu ve harici yedek/USB kontrol edilir, ardından hedefli `git checkout <commit> -- <yol>` uygulanır.

---

## 7. Sürüm ve Yayın (Release) Yönetimi

- `origin/main` ile senkronize etmeden önce `git log --oneline origin/main..HEAD` incelenir.
- GitHub'a (`origin`) push veya üretim dağıtımı **yalnızca açık kullanıcı onayıyla** yapılır.
- Her önemli altyapı aşaması için `ANTIGRAVITY_SYSTEM_STATUS.md` ve `AI_Hafiza` oturum kaydı güncellenir.
