---
name: project-bootstrap
description: >-
  Initialize a new software project from the reusable project-starter template under
  .antigravity/templates/project-starter/, adapting README, AGENTS.md, ARCHITECTURE.md,
  DEVELOPMENT.md, TESTING.md, CHANGELOG.md, .gitignore, and test layout to the target
  language and project size without over-engineering.
---

# Project Bootstrap

**Şablon Kaynağı:** `.antigravity/templates/project-starter/`

## Adımlar

1. **Kapsamı Belirle:** Hedef dizini, programlama dilini/framework'ünü ve proje ölçeğini (küçük araç / orta uygulama / servis) netleştir.
2. **Hedef Kontrolü:** Hedef klasör zaten doluysa mevcut dosyaların üzerine yazma; kullanıcıyla mutabık kal.
3. **Şablonu Kopyala ve Uyarla:**
   - **Küçük projeler / tek betikler:** Yalnızca `README.md`, `AGENTS.md`, `.gitignore` ve temel `tests/` klasörünü al; gereksiz mimari dokümanı dayatma.
   - **Orta / büyük projeler:** Şablondaki tüm dosyaları (`README.md`, `AGENTS.md`, `ARCHITECTURE.md`, `DEVELOPMENT.md`, `TESTING.md`, `CHANGELOG.md`, `.gitignore`, `tests/`) kopyala.
4. **Yer Tutucuları Doldur:** `<PROJECT_NAME>`, `<TECH_STACK>`, `<TEST_COMMAND>`, `<LINT_COMMAND>` alanlarını gerçek proje komutlarıyla değiştir (tahmini komut bırakma).
5. **Doğrulama:**
   - `git status -sb` ile beklenmeyen dosya olmadığını kontrol et.
   - `quality-gate-runner` ile gizli anahtar ve yapı doğrulaması yap.
