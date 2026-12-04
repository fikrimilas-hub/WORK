# Workspace Agent Rules (WORK)

Bu dosya Antigravity tarafından bu çalışma alanındaki her oturumda otomatik olarak yüklenir. Ayrıntılı yönetişim kuralları için [ANTIGRAVITY_MASTER_RULES.md](./ANTIGRAVITY_MASTER_RULES.md) dosyasına bakın.

## 1. Oturum Protokolü (`AI_Hafiza`)
- **Merkezi Hafıza Yolu:** `C:\Users\DELL\Drive'ım\AI_Hafiza`
- **Oturum Başında (anlamlı görevlerde):** `00_MASTER_INDEX.md` ve `Claude_Notlari.txt` dosyalarını okuyarak aktif projeleri, önceki kararları ve kapsam dışı konuları doğrula.
- **Oturum Sonunda (anlamlı görevlerde):** `ai-hafiza-sync` becerisini izleyerek oturum özetini `AI_Hafiza/sessions/` altına ekle ve ana indeksi/notları mevcut veriyi bozmadan güncelle. Asla geçmiş bilgi uydurma.

## 2. Güvenlik, Yedekleme ve Git
- Değişiklikten önce ilgili dosyaları oku ve `git status -sb` ile mevcut durumu kontrol et.
- Mevcut dosyaları değiştirmeden önce `.antigravity/backup/` altında geri alınabilir yedek oluştur.
- Kullanıcı onayı olmadan veri silme, taşıma, üzerine yazma, `git reset/checkout --`, `git push --force`, harici kurulum veya üretim dağıtımı yapma.
- Şirket/muhasebe klasörlerine (`MRYTECH`, `FİLAS TEKSTİL`, `MUHASEBE`, `CRM MRYTECH` vb.) yalnızca görev açıkça o alanı kapsıyorsa dokun.
- Gizli anahtar, token veya parolaları asla dosyalara veya raporlara yazma.

## 3. Kalite Kapıları ve Dürüst Raporlama
- Değişiklik sonrası `quality-gate-runner` becerisini (`.agents/skills/quality-gate-runner/scripts/run_quality_gates.ps1`) veya projenin kendi test/lint araçlarını çalıştır.
- Gerçekten çalıştırmadığın hiçbir testi "başarılı" olarak raporlama; kısıtları açıkça belirt.
- Kritik değişikliklerde (auth, veri silme/taşıma, mimari) `fast-review` veya `panel-majority-vote` uygula.

## 4. Beceri ve Mimari Referansları
- Çoklu ajan orkestrasyonu: [MULTI_AGENT_WORKFLOW.md](./.antigravity/docs/MULTI_AGENT_WORKFLOW.md) ve `multi-agent-orchestration` becerisi.
- Yeni proje başlatma: `project-bootstrap` becerisi ve `.antigravity/templates/project-starter/`.
- Sistem durumu panosu: [ANTIGRAVITY_SYSTEM_STATUS.md](./ANTIGRAVITY_SYSTEM_STATUS.md).
- Kullanılmayan dosyaları silme; `.antigravity/archive/` dizinine taşı.
