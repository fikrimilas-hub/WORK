# AI Backups Policy & Index (`08_BACKUPS`)

> **GIT KURALI:** `.gitignore` kapsamında `AI/08_BACKUPS/*` hariç tutulmuştur; yalnızca bu `README.md` dosyası Git'te izlenir. Ham yedek arşivleri, kişisel/global yapılandırma kopyaları veya `AI_Hafiza` yedekleri **asla** GitHub'a yüklenmez.

## Mevcut Yedek Konumları (Korunuyor)
- `../../.antigravity/backup/TEKLİF.0_backup.xlsx` (mevcut ticari yedek — dokunulmaz)
- `../../.antigravity/backup/2026-11-21_optimization/` (Faz 1 öncesi yedekler)
- `../../.antigravity/backup/config_2026-11-21_023920/` (Faz 2 SHA-256 doğrulamalı 49 dosyalık yapılandırma yedeği)

## Yedekleme ve Kurtarma Rehberi
- Strateji ve geri yükleme adımları: `../../.antigravity/docs/BACKUP_STRATEGY.md`
- Çalıştırılabilir yedekleme betiği: `../../.agents/skills/quality-gate-runner/scripts/backup_antigravity_config.ps1`
