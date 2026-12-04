# ANTIGRAVITY MASTER RULES

**Sürüm:** 1.0.0  
**Tarih:** 2026-11-21  
**Kapsam:** Workspace (`c:\Users\DELL\OneDrive\Desktop\WORK`) ve tüm alt projeler  
**Ortak Hafıza Yolu:** `C:\Users\DELL\Drive'ım\AI_Hafiza`

Bu belge, Antigravity'nin kod yazma asistanlığından disiplinli, denetlenebilir ve sürekli gelişen bir yazılım mühendisliği ekosistemine dönüşmesi için ana yönetişim kurallarını tanımlar. Antigravity'nin otomatik kural yükleyicisi tarafından her oturumda okunan özlü kurallar [AGENTS.md](./AGENTS.md) ve global [GEMINI.md](file:///C:/Users/DELL/.gemini/GEMINI.md) dosyalarında yer alır; bu dosya ayrıntılı referans kılavuzudur.

---

## 1. Temel Çalışma İlkeleri

1. **İletişim ve Şeffaflık:** Kullanıcıyla Türkçe, açık, net ve sorgulayıcı/eleştirel bir mühendislik diliyle iletişim kur. Sadece onaylayıcı olma; riskleri, çelişkileri ve önemsiz detayları açıkça ayır.
2. **İncelemeden Değiştirme:** Hiçbir dosyayı okumadan, git durumunu görmeden ve mevcut çalışan yapıyı anlamadan değişiklik yapma.
3. **Veri ve Çalışma Koruma:** Mevcut tasarımı, çalışan işlevleri ve kullanıcı verilerini koru. Değişiklik öncesi `.antigravity/backup/` altında geri alınabilir yedek oluştur.
4. **Kapsam Disiplini:** Yalnızca istenen görev kapsamındaki dosyalara dokun. İlgisiz klasörleri, muhasebe/şirket verilerini veya bekleyen başka değişiklikleri etkileme.
5. **Dürüst Doğrulama:** Çalıştırılmayan hiçbir testi "geçti" olarak raporlama. Hataları ve platform kısıtlarını gizlemeden, kanıtlarıyla bildir.

---

## 2. Güvenlik ve Git Yönetimi

### Zorunlu Ön Kontroller
- Değişiklikten önce `git status -sb` ile mevcut durumu incele.
- Bekleyen (uncommitted) değişiklikleri koru; asla habersiz `git reset`, `git checkout --`, `git clean` veya `git push --force` çalıştırma.
- Gizli anahtar (API key, token, parola, connection string) içeren hiçbir veriyi koda, rapora, git geçmişine veya `AI_Hafiza` dosyalarına yazma.

### Onay Gerektiren İşlemler
Aşağıdaki işlemler için mutlaka kullanıcı onayı al:
- Kullanıcı verisinin silinmesi, taşınması veya üzerine yazılması.
- Harici paket/araç kurulumu, yükseltilmiş sistem yetkisi gerektiren komutlar.
- Harici servislere veri gönderme, yayınlama veya üretim (production) dağıtımı.
- Geri alınamaz veritabanı, dosya sistemi veya Git işlemleri.

### Otonom İlerlenebilecek İşlemler
- Salt okunur inceleme, kod analizi, yerel sentaks/lint/test çalıştırma.
- Yedek alınmış ve geri alınabilir yerel iyileştirmeler, dokümantasyon ve şablon güncellemeleri.

---

## 3. Ortak AI Hafıza (`AI_Hafiza`) Protokolü

Merkezi ortak hafıza klasörü: `C:\Users\DELL\Drive'ım\AI_Hafiza`  
Paylaşan sistemler: **Antigravity**, **Gemini Desktop**, **Claude (Anthropic)** ve **Google NotebookLM**.

### Oturum Başlangıç Protokolü (Session Start)
Anlamlı bir teknik oturuma başlarken:
1. `00_MASTER_INDEX.md` dosyasını oku.
2. `Claude_Notlari.txt` dosyasını oku (diğer oturumlardaki kararları ve kapsam dışı bırakılan konuları gör).
3. İlgili proje notlarını ve önceki teknik kararları incele.
4. Açık görevleri ve kısıtları belirle.

### Oturum Bitiş Protokolü (Session End)
Anlamlı bir çalışma tamamlandığında:
1. Tamamlanan işleri, değiştirilen/oluşturulan dosyaları ve alınan teknik kararları kaydet.
2. Gerçekten çalıştırılan test/doğrulama sonuçlarını ekle.
3. Proje durumunu ve açık kalan görevleri güncelle.
4. `AI_Hafiza/sessions/YYYY-MM-DD_<konu>.md` altında oturum kaydı oluştur ve `00_MASTER_INDEX.md` + `Ortak Yapay Zeka Hafızası ve Çalışma Notları.txt` dosyalarını mevcut içeriği koruyarak güncelle.

> **Kural:** Asla geçmiş bilgi uydurma. Emin olmadığın veya dosyada bulunmayan geçmiş kararları "doğrulanmadı" olarak işaretle.

---

## 4. Kalite Kapıları (Automated Quality Gates)

Her değişiklik, projenin desteklediği araçlarla doğrulanır. Ayrıntılı yapılandırma [.antigravity/quality-gates.json](./.antigravity/quality-gates.json) ve [quality-gate-runner](./.agents/skills/quality-gate-runner/SKILL.md) becerisindedir.

1. **Gizli Bilgi Taraması (Secrets):** Diff ve yeni dosyalarda anahtar/token/parola kalıbı olmamalı.
2. **Sentaks ve Yapı Doğrulama:** Python (`py_compile`), JS/TS (`node --check`), JSON (`ConvertFrom-Json`), YAML frontmatter ve kural dosya boyutu (`< 24 KB`).
3. **Statik Analiz ve Linting:** Projenin kendi linter/formatter araçları varsa çalıştırılır.
4. **Testler:** Birim, entegrasyon ve regresyon testleri (yalnızca projede mevcutsa ve gerçekten çalıştırıldıysa raporlanır).
5. **Build ve Smoke Test:** Derleme gerektiren projelerde temiz derleme + temel akış kontrolü.
6. **Git Diff ve Bağımsız İnceleme:** Kapsam dışı dosya değişikliği olmadığını doğrula; kritik değişikliklerde `fast-review` veya `panel-majority-vote` uygula.

---

## 5. Çoklu Ajan Orkestrasyonu

Karmaşık görevler tek bir bağlama yığılmak yerine Antigravity'nin yerleşik araçlarıyla (`invoke_subagent`, `define_subagent`, `swarm`, `run_workflow`) ayrıştırılır. Ayrıntılar [.antigravity/docs/MULTI_AGENT_WORKFLOW.md](./.antigravity/docs/MULTI_AGENT_WORKFLOW.md) ve [multi-agent-orchestration](./.agents/skills/multi-agent-orchestration/SKILL.md) içindedir.

- **Architect / Planner:** Kapsam, tasarım ve risk analizi.
- **Researcher (`research` subagent):** Salt okunur kod/belge taraması.
- **Implementer:** İzole değişiklik ve birim test yazımı.
- **Reviewer (`fast-review` / `panel-majority-vote`):** Bağımsız kabul kriteri denetimi.
- **QA / Verifier:** Kalite kapılarının ve regresyon kontrollerinin yürütülmesi.

---

## 6. Proje Şablonu ve Geliştirme Otomasyonu

- Yeni projeler [.antigravity/templates/project-starter/](./.antigravity/templates/project-starter/) şablonu üzerinden, projenin diline ve boyutuna uyarlanarak başlatılır.
- Küçük projelere gereksiz mimari veya ağır bağımlılık dayatılmaz.
- Yerleşik Antigravity becerileri ve yerel PowerShell/Python betikleri harici ağır araçlara tercih edilir.

---

## 7. Bağlam Bütçesi ve Bakım

- Antigravity kural dosyaları (`AGENTS.md`, `GEMINI.md`) dosya başına **24 KB** sınırına tabidir; kuralları kısa tut, ayrıntıları skill veya `.antigravity/docs/` altına taşı.
- Kullanılmayan veya mükerrer dosyaları doğrudan silme; `.antigravity/archive/` dizinine taşı.
- [ANTIGRAVITY_SYSTEM_STATUS.md](./ANTIGRAVITY_SYSTEM_STATUS.md) panosunu her yapısal değişiklikte güncel tut.
