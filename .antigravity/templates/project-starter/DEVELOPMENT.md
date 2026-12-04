# Development Guide — <PROJECT_NAME>

## Gereksinimler
- `<RUNTIME_VERSION>`
- `<PACKAGE_MANAGER>`

## Ortam Kurulumu
1. Depoyu klonlayın veya proje dizinine geçin.
2. `.env.example` dosyasını `.env` olarak kopyalayıp yerel değişkenleri doldurun (`.env` dosyasını asla Git'e eklemeyin).
3. Bağımlılıkları kurun: `<INSTALL_COMMAND>`

## Geliştirme Akışı
- Her yeni iş için ayrı dal (branch) veya temiz bir checkpoint oluşturun.
- Küçük, odaklı ve geri alınabilir değişiklikler yapın.
- Commit öncesi lint, test ve gizli anahtar kontrollerini çalıştırın.
