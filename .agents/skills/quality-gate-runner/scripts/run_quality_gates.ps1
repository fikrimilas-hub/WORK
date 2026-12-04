param(
    [string]$WorkspaceRoot = (Get-Location).Path,
    [string]$TargetPath = "",
    [switch]$IncludeGlobalRules = $true
)

$ErrorActionPreference = "Stop"
$results = New-Object System.Collections.Generic.List[object]
$failedCount = 0

function Add-GateResult {
    param([string]$Gate, [string]$Status, [string]$Detail)
    $results.Add([PSCustomObject]@{
        Gate   = $Gate
        Status = $Status
        Detail = $Detail
    })
    if ($Status -eq "FAIL") { $script:failedCount++ }
}

Write-Output "=== ANTIGRAVITY QUALITY GATES ==="
Write-Output "Workspace: $WorkspaceRoot"
Write-Output "Timestamp: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"
Write-Output ""

# 1. Rule file size check (Antigravity 24,000 byte cap per rule file)
$ruleFiles = @(Join-Path $WorkspaceRoot "AGENTS.md")
if ($IncludeGlobalRules) {
    $ruleFiles += Join-Path $env:USERPROFILE ".gemini\GEMINI.md"
}
$ruleIssues = @()
$checkedRules = 0
foreach ($rf in $ruleFiles) {
    if (Test-Path $rf) {
        $checkedRules++
        $size = (Get-Item $rf).Length
        if ($size -gt 24000) {
            $ruleIssues += "$rf ($size bytes > 24000)"
        }
    }
}
if ($checkedRules -eq 0) {
    Add-GateResult "RuleSizeCap" "SKIPPED" "No AGENTS.md or global GEMINI.md found."
} elseif ($ruleIssues.Count -eq 0) {
    Add-GateResult "RuleSizeCap" "PASS" "$checkedRules rule file(s) within 24,000-byte Antigravity limit."
} else {
    Add-GateResult "RuleSizeCap" "FAIL" ("Over limit: " + ($ruleIssues -join "; "))
}

# 2. Agent Skills YAML frontmatter check
$skillsDir = Join-Path $WorkspaceRoot ".agents\skills"
if (Test-Path $skillsDir) {
    $skillFiles = Get-ChildItem -Path $skillsDir -Filter "SKILL.md" -Recurse -File
    $invalidSkills = @()
    foreach ($sf in $skillFiles) {
        $raw = Get-Content -LiteralPath $sf.FullName -Raw -Encoding UTF8
        $hasFrontmatter = $raw -match '(?s)^---\r?\n.*?\r?\n---'
        $hasName = $raw -match '(?m)^name:\s*\S+'
        $hasDesc = $raw -match '(?m)^description:\s*\S+'
        if (-not ($hasFrontmatter -and $hasName -and $hasDesc)) {
            $invalidSkills += $sf.Directory.Name
        }
    }
    if ($invalidSkills.Count -eq 0) {
        Add-GateResult "SkillFrontmatter" "PASS" "$($skillFiles.Count) skill(s) validated with name & description."
    } else {
        Add-GateResult "SkillFrontmatter" "FAIL" ("Invalid SKILL.md: " + ($invalidSkills -join ", "))
    }
} else {
    Add-GateResult "SkillFrontmatter" "SKIPPED" ".agents/skills directory not found."
}

# 3. JSON syntax validation
$jsonTargets = @()
$agDir = Join-Path $WorkspaceRoot ".antigravity"
if (Test-Path $agDir) {
    $jsonTargets += Get-ChildItem -Path $agDir -Filter "*.json" -Recurse -File -ErrorAction SilentlyContinue
}
if ($TargetPath -and (Test-Path (Join-Path $WorkspaceRoot $TargetPath))) {
    $jsonTargets += Get-ChildItem -Path (Join-Path $WorkspaceRoot $TargetPath) -Filter "*.json" -Recurse -File -ErrorAction SilentlyContinue
}
if ($jsonTargets.Count -eq 0) {
    Add-GateResult "JsonSyntax" "SKIPPED" "No JSON files in scope."
} else {
    $badJson = @()
    foreach ($jf in $jsonTargets) {
        try {
            $null = Get-Content -LiteralPath $jf.FullName -Raw -Encoding UTF8 | ConvertFrom-Json
        } catch {
            $badJson += "$($jf.Name): $($_.Exception.Message)"
        }
    }
    if ($badJson.Count -eq 0) {
        Add-GateResult "JsonSyntax" "PASS" "$($jsonTargets.Count) JSON file(s) parsed cleanly."
    } else {
        Add-GateResult "JsonSyntax" "FAIL" ($badJson -join "; ")
    }
}

# 4. Secret pattern scan (antigravity configs, skills, templates, root docs)
$scanFiles = @()
$rootDocs = @("AGENTS.md", "ANTIGRAVITY_MASTER_RULES.md", "ANTIGRAVITY_SYSTEM_STATUS.md", "ANTIGRAVITY_OPTIMIZATION_REPORT.md")
foreach ($rd in $rootDocs) {
    $p = Join-Path $WorkspaceRoot $rd
    if (Test-Path $p) { $scanFiles += Get-Item $p }
}
foreach ($sub in @(".agents\skills", ".antigravity\docs", ".antigravity\templates")) {
    $p = Join-Path $WorkspaceRoot $sub
    if (Test-Path $p) {
        $scanFiles += Get-ChildItem -Path $p -Recurse -File -ErrorAction SilentlyContinue
    }
}
if ($TargetPath -and (Test-Path (Join-Path $WorkspaceRoot $TargetPath))) {
    $scanFiles += Get-ChildItem -Path (Join-Path $WorkspaceRoot $TargetPath) -Recurse -File -Include *.py,*.js,*.ts,*.json,*.md,*.ps1,*.env -ErrorAction SilentlyContinue
}

$secretPatterns = @(
    'AKIA[0-9A-Z]{16}',
    'sk-[A-Za-z0-9]{20,}',
    'ghp_[A-Za-z0-9]{20,}',
    'ntn_[A-Za-z0-9]{20,}',
    '-----BEGIN (RSA |EC |OPENSSH )?PRIVATE KEY-----'
)
$secretHits = @()
foreach ($file in $scanFiles) {
    if ($file.FullName -eq $MyInvocation.MyCommand.Path) { continue }
    $content = Get-Content -LiteralPath $file.FullName -Raw -Encoding UTF8 -ErrorAction SilentlyContinue
    if (-not $content) { continue }
    foreach ($pat in $secretPatterns) {
        if ($content -match $pat) {
            $secretHits += "$($file.Name) matched $pat"
        }
    }
}
if ($secretHits.Count -eq 0) {
    Add-GateResult "SecretScan" "PASS" "$($scanFiles.Count) file(s) scanned; 0 secret patterns detected."
} else {
    Add-GateResult "SecretScan" "FAIL" ($secretHits -join "; ")
}

# 5. Language syntax checks (only when -TargetPath is provided)
if ($TargetPath) {
    $fullTarget = Join-Path $WorkspaceRoot $TargetPath
    if (Test-Path $fullTarget) {
        $pyFiles = Get-ChildItem -Path $fullTarget -Filter "*.py" -Recurse -File -ErrorAction SilentlyContinue
        if ($pyFiles.Count -gt 0 -and (Get-Command python -ErrorAction SilentlyContinue)) {
            $pyErrors = @()
            foreach ($pf in $pyFiles) {
                $out = & python -B -c "import ast, sys; ast.parse(open(sys.argv[1], 'r', encoding='utf-8').read(), filename=sys.argv[1])" $pf.FullName 2>&1
                if ($LASTEXITCODE -ne 0) { $pyErrors += "$($pf.Name): $out" }
            }
            if ($pyErrors.Count -eq 0) {
                Add-GateResult "PythonSyntax" "PASS" "$($pyFiles.Count) Python file(s) parsed cleanly (AST, no __pycache__)."
            } else {
                Add-GateResult "PythonSyntax" "FAIL" ($pyErrors -join "; ")
            }
        } else {
            Add-GateResult "PythonSyntax" "SKIPPED" "No Python files in TargetPath or python unavailable."
        }

        $jsFiles = Get-ChildItem -Path $fullTarget -Filter "*.js" -Recurse -File -ErrorAction SilentlyContinue
        if ($jsFiles.Count -gt 0 -and (Get-Command node -ErrorAction SilentlyContinue)) {
            $jsErrors = @()
            foreach ($jf in $jsFiles) {
                $out = & node --check $jf.FullName 2>&1
                if ($LASTEXITCODE -ne 0) { $jsErrors += "$($jf.Name): $out" }
            }
            if ($jsErrors.Count -eq 0) {
                Add-GateResult "NodeJsSyntax" "PASS" "$($jsFiles.Count) JS file(s) checked cleanly."
            } else {
                Add-GateResult "NodeJsSyntax" "FAIL" ($jsErrors -join "; ")
            }
        } else {
            Add-GateResult "NodeJsSyntax" "SKIPPED" "No JS files in TargetPath or node unavailable."
        }
    } else {
        Add-GateResult "TargetSyntax" "FAIL" "TargetPath not found: $fullTarget"
    }
} else {
    Add-GateResult "TargetSyntax" "SKIPPED" "No -TargetPath specified (workspace governance check only)."
}

# 6. PowerShell script parser check (self + scripts under .agents/skills)
$psFiles = Get-ChildItem -Path (Join-Path $WorkspaceRoot ".agents\skills") -Filter "*.ps1" -Recurse -File -ErrorAction SilentlyContinue
if ($psFiles.Count -gt 0) {
    $psErrors = @()
    foreach ($psf in $psFiles) {
        $tokens = $null; $parseErrors = $null
        $null = [System.Management.Automation.Language.Parser]::ParseFile($psf.FullName, [ref]$tokens, [ref]$parseErrors)
        if ($parseErrors.Count -gt 0) {
            $psErrors += "$($psf.Name): $($parseErrors[0].Message)"
        }
    }
    if ($psErrors.Count -eq 0) {
        Add-GateResult "PowerShellSyntax" "PASS" "$($psFiles.Count) PowerShell script(s) parsed cleanly."
    } else {
        Add-GateResult "PowerShellSyntax" "FAIL" ($psErrors -join "; ")
    }
} else {
    Add-GateResult "PowerShellSyntax" "SKIPPED" "No PowerShell scripts found under .agents/skills."
}

# 7. Git status summary (non-destructive)
if (Get-Command git -ErrorAction SilentlyContinue) {
    $gitStatus = & git -C $WorkspaceRoot status --porcelain 2>&1
    if ($LASTEXITCODE -eq 0) {
        $count = ($gitStatus | Measure-Object).Count
        Add-GateResult "GitStatusCheck" "PASS" "Git repository healthy; $count working-tree entry/entries reported."
    } else {
        Add-GateResult "GitStatusCheck" "SKIPPED" "Not a Git repository or git returned error."
    }
} else {
    Add-GateResult "GitStatusCheck" "SKIPPED" "git command not available."
}

$results | Format-Table -AutoSize
Write-Output ""
if ($failedCount -gt 0) {
    Write-Output "OVERALL RESULT: FAIL ($failedCount gate(s) failed)"
    exit 1
} else {
    Write-Output "OVERALL RESULT: PASS (0 failures)"
    exit 0
}
