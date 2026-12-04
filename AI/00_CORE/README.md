# WORK\AI — Merkezi Yapay Zekâ Yönetim Alanı (`00_CORE`)

**Sürüm:** 1.0.0  
**Tarih:** 2026-11-21  
**Workspace:** `C:\Users\DELL\OneDrive\Desktop\WORK`  
**Kanonik Ortak Hafıza (`AI_Hafiza`):** `C:\Users\DELL\Drive'ım\AI_Hafiza`

Bu dizin; **Antigravity**, **Gemini Desktop**, **Claude (Anthropic)** ve **Codex** araçlarının ortak kullanabileceği, gizli veri ve yedeklerden arındırılmış, sürdürülebilir AI yönetim merkezidir.

---

## Mimari İlkeler

1. **Tek Kaynak (Single Source of Truth):**
   - Ortak hafıza dosyaları yalnızca `C:\Users\DELL\Drive'ım\AI_Hafiza` içinde yaşar; buraya kopyalanmaz ve symlink/junction ile bağlanmaz.
   - Antigravity'nin otomatik keşfettiği dosyalar (`WORK\AGENTS.md`, `WORK\.agents\skills\`, `C:\Users\DELL\.gemini\GEMINI.md`) kendi zorunlu konumlarında kalır.
2. **Sıfır Gizli Bilgi:** `WORK\AI` altında yalnızca paylaşılabilir, ticari sır ve kimlik bilgisi içermeyen Markdown ve JSON dosyaları tutulur.
3. **OneDrive ve Git Uyumluluğu:** Symlink/junction kullanılmaz; `AI/08_BACKUPS/*` (bu klasördeki `README.md` hariç) `.gitignore` ile Git dışı tutulur.

---

## Klasör Haritası

| Klasör | Amaç |
| :--- | :--- |
| `00_CORE/` | Merkezi sistem haritası ve yönetişim giriş noktası (bu dosya) |
| `01_SHARED_MEMORY/` | `AI_Hafiza` konum işaretçisi, erişim/senkronizasyon protokolü ve hafıza güncelleme notları |
| `02_AGENTS_SKILLS/` | Workspace ve global beceri kataloğu + çoklu ajan rol haritası |
| `03_PROMPTS/` | Yeniden kullanılabilir sistem, inceleme ve denetim prompt kütüphanesi |
| `04_PROJECTS/` | Aktif projelerin ticari sır içermeyen teknik bağlam özetleri |
| `05_TOOLS_CONFIG/` | Kurulu AI araçları ve yapılandırma konumları envanteri (sıfır secret) |
| `06_WORKFLOWS/` | Çoklu ajan akışları, kalite kapıları ve standart çalışma prosedürleri |
| `07_DOCUMENTATION/` | Teknik dokümantasyon ve `project-starter` şablon referansları |
| `08_BACKUPS/` | Yedekleme politikası ve referans (ham yedek dosyaları Git dışı) |
| `09_REPORTS/` | Denetim, optimizasyon ve sistem durumu raporları indeksi |

---

## Temel Kural Referansları (Yerinde Korunan Dosyalar)
- Workspace otomatik kuralı: `../../AGENTS.md`
- Ana yönetişim kılavuzu: `../../ANTIGRAVITY_MASTER_RULES.md`
- Sistem durumu panosu: `../../ANTIGRAVITY_SYSTEM_STATUS.md`
- Global Antigravity kuralları: `C:\Users\DELL\.gemini\GEMINI.md`
