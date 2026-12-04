# Agent Skills Catalog (`02_AGENTS_SKILLS`)

> **Not:** Antigravity'nin otomatik keşfettiği çalışan beceriler `../../.agents/skills/` konumunda kalır. Bu dosya tüm AI araçları için merkezi envanter ve katalogdur.

## 1. Çekirdek Ekosistem Becerileri (`WORK/.agents/skills/`)
| Beceri | Amaç | Konum |
| :--- | :--- | :--- |
| `ai-hafiza-sync` | Oturum başı/sonu `AI_Hafiza` senkronizasyon protokolü | `../../.agents/skills/ai-hafiza-sync/SKILL.md` |
| `multi-agent-orchestration` | Native `invoke_subagent`, `swarm`, `run_workflow` orkestrasyonu | `../../.agents/skills/multi-agent-orchestration/SKILL.md` |
| `project-bootstrap` | `.antigravity/templates/project-starter/` şablonundan proje başlatma | `../../.agents/skills/project-bootstrap/SKILL.md` |
| `quality-gate-runner` | Yerel kalite kapısı (`run_quality_gates.ps1`) ve SHA-256 yedekleme (`backup_antigravity_config.ps1`) | `../../.agents/skills/quality-gate-runner/SKILL.md` |

## 2. Mevcut Mühendislik Becerileri (`WORK/.agents/skills/` — 14 Beceri)
- **İnceleme ve Kalite:** `fast-review`, `panel-majority-vote`, `validation-gates`, `testing-workflow`, `security-hardening`
- **Git ve Dağıtım:** `git-workflow`, `github-platform`, `deployment-infrastructure`
- **Mimari ve Veri:** `api-patterns`, `data-engineering`
- **Yazım ve Gelişim:** `technical-writing`, `unslop`, `writing-for-agents`, `self-improvement`

## 3. Global Eklentiler ve Beceriler (`C:\Users\DELL\.gemini\config\`)
- **4 Aktif Plugin:** `cloudflare`, `data-agent-kit-plugin`, `gemini-api`, `modern-web-guidance-plugin`
- **30 Global Skill:** Google Cloud / BigQuery / Spark / GCS / Dataform / dbt / ML becerileri
