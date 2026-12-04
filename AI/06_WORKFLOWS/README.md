# Engineering & Multi-Agent Workflows (`06_WORKFLOWS`)

Bu klasör, standart mühendislik akışlarına ve çalıştırılabilir yerel otomasyon komutlarına hızlı erişim sağlar.

## Standart Referans Akışlar
- **Çoklu Ajan Orkestrasyonu:** `../../.antigravity/docs/MULTI_AGENT_WORKFLOW.md`
- **Git Yönetişim ve Seçici Staging:** `../../.antigravity/docs/GIT_GOVERNANCE.md`
- **Yedekleme ve Kurtarma:** `../../.antigravity/docs/BACKUP_STRATEGY.md`
- **OneDrive + Git Risk Azaltma:** `../../.antigravity/docs/ONEDRIVE_GIT_RISK_ASSESSMENT.md`

## Sık Kullanılan Yerel Doğrulama Komutları

### 1. Workspace Kalite Kapısı
```powershell
powershell -ExecutionPolicy Bypass -File ".agents/skills/quality-gate-runner/scripts/run_quality_gates.ps1"
```

### 2. Hedef Proje Sentaks Kontrolü (Yan Etkisiz)
```powershell
powershell -ExecutionPolicy Bypass -File ".agents/skills/quality-gate-runner/scripts/run_quality_gates.ps1" -TargetPath "CRM MRYTECH"
```

### 3. Zaman Damgalı SHA-256 Yapılandırma Yedeği
```powershell
powershell -ExecutionPolicy Bypass -File ".agents/skills/quality-gate-runner/scripts/backup_antigravity_config.ps1"
```
