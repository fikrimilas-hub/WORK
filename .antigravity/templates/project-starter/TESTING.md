# Testing & Quality Gates — <PROJECT_NAME>

## Test Komutları
- **Birim Testleri:** `<UNIT_TEST_COMMAND>`
- **Entegrasyon Testleri:** `<INTEGRATION_TEST_COMMAND>`
- **Lint / Sentaks:** `<LINT_COMMAND>`
- **Antigravity Kalite Kapısı:**
  ```powershell
  powershell -ExecutionPolicy Bypass -File "../.agents/skills/quality-gate-runner/scripts/run_quality_gates.ps1" -TargetPath "<PROJECT_RELATIVE_PATH>"
  ```

## Doğrulama İlkeleri
- Gerçek kullanıcı verisini test verisi olarak kullanma; sentetik (mock/fixture) veri kullan.
- Çalıştırılmayan hiçbir testi başarılı gösterme; desteklenmeyen kontrolleri `SKIPPED` olarak belirt.
- Hata durumunda kök nedeni incele ve düzeltme sonrası tüm ilgili regresyon testlerini tekrar çalıştır.
