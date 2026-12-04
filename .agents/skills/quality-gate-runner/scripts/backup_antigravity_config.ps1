param(
    [string]$WorkspaceRoot = (Get-Location).Path,
    [string]$AiHafizaPath = "C:\Users\DELL\Drive'ım\AI_Hafiza",
    [switch]$DryRun
)

$ErrorActionPreference = "Stop"

$timestamp = Get-Date -Format "yyyy-MM-dd_HHmmss"
$backupRoot = Join-Path $WorkspaceRoot ".antigravity\backup"
$destDir = Join-Path $backupRoot "config_$timestamp"

# Define explicit safe targets (never includes .antigravity/backup, .git, .venv, or business folders)
$singleFiles = @(
    @{ Label = "workspace/AGENTS.md"; Path = (Join-Path $WorkspaceRoot "AGENTS.md") },
    @{ Label = "workspace/ANTIGRAVITY_MASTER_RULES.md"; Path = (Join-Path $WorkspaceRoot "ANTIGRAVITY_MASTER_RULES.md") },
    @{ Label = "workspace/ANTIGRAVITY_SYSTEM_STATUS.md"; Path = (Join-Path $WorkspaceRoot "ANTIGRAVITY_SYSTEM_STATUS.md") },
    @{ Label = "workspace/ANTIGRAVITY_OPTIMIZATION_REPORT.md"; Path = (Join-Path $WorkspaceRoot "ANTIGRAVITY_OPTIMIZATION_REPORT.md") },
    @{ Label = "workspace/GIT_REPOSITORY_AUDIT.md"; Path = (Join-Path $WorkspaceRoot "GIT_REPOSITORY_AUDIT.md") },
    @{ Label = "workspace/PHASE2_DATA_SECURITY_REPORT.md"; Path = (Join-Path $WorkspaceRoot "PHASE2_DATA_SECURITY_REPORT.md") },
    @{ Label = "workspace/.antigravity/knowledge.md"; Path = (Join-Path $WorkspaceRoot ".antigravity\knowledge.md") },
    @{ Label = "workspace/.antigravity/quality-gates.json"; Path = (Join-Path $WorkspaceRoot ".antigravity\quality-gates.json") },
    @{ Label = "global/GEMINI.md"; Path = (Join-Path $env:USERPROFILE ".gemini\GEMINI.md") },
    @{ Label = "ai_hafiza/00_MASTER_INDEX.md"; Path = (Join-Path $AiHafizaPath "00_MASTER_INDEX.md") }
)

$dirTargets = @(
    @{ Prefix = "workspace/.agents/skills"; Path = (Join-Path $WorkspaceRoot ".agents\skills") },
    @{ Prefix = "workspace/.antigravity/docs"; Path = (Join-Path $WorkspaceRoot ".antigravity\docs") },
    @{ Prefix = "workspace/.antigravity/templates"; Path = (Join-Path $WorkspaceRoot ".antigravity\templates") },
    @{ Prefix = "ai_hafiza/sessions"; Path = (Join-Path $AiHafizaPath "sessions") }
)

$copyPlan = New-Object System.Collections.Generic.List[object]

foreach ($sf in $singleFiles) {
    if (Test-Path -LiteralPath $sf.Path -PathType Leaf) {
        $copyPlan.Add([PSCustomObject]@{ Source = $sf.Path; RelDest = $sf.Label })
    }
}

foreach ($dt in $dirTargets) {
    if (Test-Path -LiteralPath $dt.Path -PathType Container) {
        $baseFull = (Resolve-Path -LiteralPath $dt.Path).Path
        $files = Get-ChildItem -LiteralPath $baseFull -Recurse -File -ErrorAction SilentlyContinue
        foreach ($f in $files) {
            # Anti-loop guard: never touch backup directory
            if ($f.FullName -like "*\.antigravity\backup\*") { continue }
            $rel = $f.FullName.Substring($baseFull.Length).TrimStart('\') -replace '\\', '/'
            $copyPlan.Add([PSCustomObject]@{ Source = $f.FullName; RelDest = "$($dt.Prefix)/$rel" })
        }
    }
}

Write-Output "=== ANTIGRAVITY SAFE CONFIG BACKUP ==="
Write-Output "Timestamp : $timestamp"
Write-Output "Target    : $destDir"
Write-Output "Files     : $($copyPlan.Count)"

if ($DryRun) {
    Write-Output "MODE: DRY RUN (no files written)"
    $copyPlan | Select-Object RelDest | Format-Table -AutoSize
    exit 0
}

New-Item -ItemType Directory -Force -Path $destDir | Out-Null

$manifestItems = New-Object System.Collections.Generic.List[object]
$mismatchCount = 0
$totalBytes = 0

foreach ($item in $copyPlan) {
    $targetFile = Join-Path $destDir ($item.RelDest -replace '/', '\')
    $targetParent = Split-Path -Parent $targetFile
    if (-not (Test-Path -LiteralPath $targetParent)) {
        New-Item -ItemType Directory -Force -Path $targetParent | Out-Null
    }
    Copy-Item -LiteralPath $item.Source -Destination $targetFile -Force

    $srcHash = (Get-FileHash -LiteralPath $item.Source -Algorithm SHA256).Hash
    $dstHash = (Get-FileHash -LiteralPath $targetFile -Algorithm SHA256).Hash
    $size = (Get-Item -LiteralPath $targetFile).Length
    $totalBytes += $size

    $ok = ($srcHash -eq $dstHash)
    if (-not $ok) { $mismatchCount++ }

    $manifestItems.Add([PSCustomObject]@{
        relativePath = $item.RelDest
        bytes        = $size
        sha256       = $dstHash
        verified     = $ok
    })
}

$manifest = [PSCustomObject]@{
    version       = "2.0"
    createdAt     = (Get-Date -Format "yyyy-MM-ddTHH:mm:ssK")
    workspaceRoot = $WorkspaceRoot
    fileCount     = $manifestItems.Count
    totalBytes    = $totalBytes
    mismatches    = $mismatchCount
    files         = $manifestItems
}

$manifestPath = Join-Path $destDir "backup_manifest.json"
$manifest | ConvertTo-Json -Depth 5 | Out-File -LiteralPath $manifestPath -Encoding UTF8

Write-Output "Total Size: $([math]::Round($totalBytes / 1KB, 2)) KB"
Write-Output "Mismatches: $mismatchCount"
Write-Output "Manifest  : $manifestPath"

if ($mismatchCount -gt 0) {
    Write-Output "BACKUP INTEGRITY: FAIL"
    exit 1
} else {
    Write-Output "BACKUP INTEGRITY: PASS"
    exit 0
}
