# Project Agent Rules — <PROJECT_NAME>

Bu dosya, `<PROJECT_NAME>` projesi üzerinde çalışan AI ajanlar için yerel kuralları tanımlar.

## Temel Komutlar (Yalnızca Gerçek Komutları Yazın)
- **Kurulum:** `<INSTALL_COMMAND>`
- **Derleme (Build):** `<BUILD_COMMAND>`
- **Lint / Format:** `<LINT_COMMAND>`
- **Test:** `<TEST_COMMAND>`

## Proje Kuralları
- Değişiklikten önce mevcut dosyaları ve `git status -sb` durumunu incele.
- Mevcut çalışan işlevleri ve kullanıcı verilerini koru; değişiklik öncesi yedek al.
- Gizli anahtar, token veya parola içeren hiçbir değeri koda veya dokümanlara yazma.
- Çalıştırılmayan testi "geçti" olarak raporlama; proje dışı araç uydurma.
- Değişiklik sonrası `quality-gate-runner` ve projenin kendi test/lint komutlarını çalıştır.

## Mimari ve Kapsam Notları
- `<CRITICAL_CONSTRAINTS_OR_DATA_STORAGE_NOTES>`
