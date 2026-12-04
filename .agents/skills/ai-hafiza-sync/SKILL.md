---
name: ai-hafiza-sync
description: >-
  Shared AI memory (AI_Hafiza) session start and session end protocol for Antigravity,
  Gemini Desktop, Claude, and NotebookLM. Use at the beginning of meaningful technical
  sessions to load historical context and at the end of sessions to record completed work,
  decisions, modified files, test results, and open tasks without fabricating history.
---

# AI_Hafiza Sync Protocol

**Merkezi Hafıza Klasörü:** `C:\Users\DELL\Drive'ım\AI_Hafiza`

## Session Start Protocol

Anlamlı bir teknik veya proje oturumuna başlarken şu sırayı izle:

1. `C:\Users\DELL\Drive'ım\AI_Hafiza\00_MASTER_INDEX.md` dosyasını oku.
2. `C:\Users\DELL\Drive'ım\AI_Hafiza\Claude_Notlari.txt` dosyasını oku (Claude oturumlarındaki kararları ve kapsam dışı/iptal edilen konuları kontrol et).
3. İlgili proje notlarını ve son oturum kayıtlarını (`AI_Hafiza\sessions\`) incele.
4. Aktif projeyi, teknik mimariyi, önceki kararları ve açık görevleri doğrula.

## Session End Protocol

Anlamlı bir çalışma tamamlandığında şu adımları uygula:

1. **Yedek Kontrolü:** `Ortak Yapay Zeka Hafızası ve Çalışma Notları.txt` dosyasına ekleme yapmadan önce `.antigravity/backup/` altında yedeğinin olduğundan emin ol.
2. **Oturum Dosyası Oluştur:** `C:\Users\DELL\Drive'ım\AI_Hafiza\sessions\YYYY-MM-DD_<kisa_konu>.md` dosyasını şu başlıklarla yaz:
   - Tarih ve Proje / Kapsam
   - Tamamlanan İşler
   - Oluşturulan / Değiştirilen Dosyalar
   - Teknik Kararlar ve Gerekçeleri
   - Gerçekleştirilen Test ve Doğrulama Sonuçları
   - Proje Durumu ve Açık Görevler
3. **Ana İndeksi Güncelle:** `00_MASTER_INDEX.md` içindeki "Son Oturumlar" tablosuna yeni oturum dosyasını ekle.
4. **Ortak Notlara Ekle:** `Ortak Yapay Zeka Hafızası ve Çalışma Notları.txt` dosyasının mevcut içeriğini koruyarak yalnızca sonuna kısa oturum özetini ekle (append).

## Kurallar

- **Asla geçmiş bilgi uydurma.** Dosyalarda bulunmayan kararları varsayma.
- **Kapsam dışı / iptal edilmiş projeleri** (`Claude_Notlari.txt` içinde belirtilenler) yeni özetlere taşıma.
- **Gizli anahtar, parola veya hassas müşteri verisini** ortak hafıza dosyalarına yazma.
- Mevcut `.txt` veya `.gdoc` dosyalarının eski içeriğini silme veya üzerine yazma.
