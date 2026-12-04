# Shared AI Memory Pointer (`01_SHARED_MEMORY`)

> **KURAL:** Bu klasörde gerçek hafıza dosyalarının kopyası, symlink'i veya junction'ı **BULUNMAZ**. Tüm araçlar doğrudan aşağıdaki kanonik kaynağa erişir.

## Kanonik Konum (Single Source of Truth)
- **Yerel Yol:** `C:\Users\DELL\Drive'ım\AI_Hafiza`
- **Bulut Kaynağı:** Google Drive (`AI_Hafiza` klasörü)
- **Neden Symlink / Junction Yok?**
  - `git config core.symlinks = false` ve Windows Developer Mode etkin değil.
  - OneDrive içinden Google Drive'a junction bağlamak çift bulut senkronizasyon çakışmasına yol açar.

---

## Araç Bazlı Erişim Yöntemleri

| AI Aracı | Erişim Yöntemi | Ana Dosyalar |
| :--- | :--- | :--- |
| **Antigravity** | Doğrudan yerel dosya sistemi okuma/yazma (`C:\Users\DELL\Drive'ım\AI_Hafiza`) | `00_MASTER_INDEX.md`, `Claude_Notlari.txt`, `sessions/*.md`, `Ortak Yapay Zeka Hafızası ve Çalışma Notları.txt` |
| **Gemini Desktop** | `@Google Drive` uzantısı üzerinden okuma | `00_MASTER_INDEX.md`, `Ortak Yapay Zeka Hafızası ve Çalışma Notları.txt`, `Gemini_Gecmis_Notlari.gdoc` |
| **Claude (Anthropic)** | Google Drive bağlayıcısı (pull/push modeli) | `Claude_Notlari.txt`, `00_MASTER_INDEX.md` |
| **Google NotebookLM** | "Kaynak Ekle → Google Drive" ile okuma | `AI_Hafiza` içindeki seçili dokümanlar |

---

## Oturum Senkronizasyon Protokolü

### Oturum Başlangıcı (Session Start)
1. `C:\Users\DELL\Drive'ım\AI_Hafiza\00_MASTER_INDEX.md` dosyasını oku.
2. `C:\Users\DELL\Drive'ım\AI_Hafiza\Claude_Notlari.txt` dosyasını oku (diğer oturumlardaki kararları ve kapsam dışı bırakılan konuları doğrula).
3. İlgili `sessions/` kayıtlarını incele.

### Oturum Bitişi (Session End)
1. Tamamlanan işleri, değiştirilen dosyaları, teknik kararları, gerçek test sonuçlarını ve açık görevleri kaydet.
2. `C:\Users\DELL\Drive'ım\AI_Hafiza\sessions\YYYY-MM-DD_<konu>.md` dosyasını oluştur.
3. `00_MASTER_INDEX.md` tablosuna ekle ve gerekirse `Ortak Yapay Zeka Hafızası ve Çalışma Notları.txt` sonuna (mevcut içeriği bozmadan) özet ekle.
4. **Asla geçmiş bilgi uydurma; gizli anahtar, parola veya hassas ticari/kişisel veri yazma.**

## İlgili Beceri
- `../../.agents/skills/ai-hafiza-sync/SKILL.md`
