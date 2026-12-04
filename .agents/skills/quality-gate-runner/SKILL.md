---
name: quality-gate-runner
description: >-
  Run automated local quality gates for Antigravity workspaces and projects: skill
  frontmatter validation, rule file size checks (24 KB limit), JSON syntax validation,
  Python/Node syntax checks, secret pattern scanning, and git diff summary. Use before
  completing any meaningful change or generating a verification report.
---

# Quality Gate Runner

**Yapılandırma:** `.antigravity/quality-gates.json`  
**Çalıştırılabilir Betik:** [run_quality_gates.ps1](./scripts/run_quality_gates.ps1)

## Çalıştırma

Workspace kökünden çalıştır:

```powershell
powershell -ExecutionPolicy Bypass -File ".agents/skills/quality-gate-runner/scripts/run_quality_gates.ps1"
```

Belirli bir hedef proje alt dizini için:

```powershell
powershell -ExecutionPolicy Bypass -File ".agents/skills/quality-gate-runner/scripts/run_quality_gates.ps1" -TargetPath "CRM MRYTECH"
```

## Uygulanan Kontroller

1. **Kural Dosyaları Boyut Kontrolü:** `AGENTS.md` ve global `GEMINI.md` dosyalarının Antigravity'nin 24.000 byte limitinin altında olduğunu doğrular.
2. **Skill Frontmatter Doğrulama:** `.agents/skills/*/SKILL.md` dosyalarının geçerli YAML frontmatter (`name` ve `description`) içerdiğini doğrular.
3. **JSON Sentaks Kontrolü:** `.antigravity/*.json` ve hedef dizindeki yapılandırma JSON dosyalarını doğrular.
4. **Gizli Anahtar (Secret) Taraması:** Yapılandırma, beceri ve şablon dosyalarında yaygın anahtar/token kalıplarını (`sk-`, `AKIA`, `ghp_`, `ntn_`, `PRIVATE KEY`) tarar.
5. **Dil Bazlı Sentaks Kontrolü:** Hedef dizinde desteklenen proje dosyaları varsa Python (`python -m py_compile`) veya Node (`node --check`) sentaks doğrulaması çalıştırır.
6. **Git Durum Özeti:** Çalışma ağacındaki değişiklik sayısını raporlar (değişiklik yapmaz).

## Raporlama Kuralı

- Çıkış kodu `0` değilse hatayı incele, düzelt ve betiği yeniden çalıştır.
- Projede mevcut olmayan (ör. birim test paketi bulunmayan) kontrolleri `SKIPPED` olarak raporla; asla `PASSED` gösterme.
