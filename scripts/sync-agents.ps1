# Sync agent config so Codex, Gemini CLI and Claude Code share one source of truth.
#
#   Sources (edit these):  CLAUDE.md, .agents/skills/<name>/
#   Generated (never edit): AGENTS.md (Codex), GEMINI.md (Gemini CLI), .claude/skills/ (Claude Code)
#
# Codex and Gemini CLI read .agents/skills/ directly; only Claude Code needs a copy.
#
# Usage (from repo root):
#   powershell -File scripts/sync-agents.ps1          # write generated files
#   powershell -File scripts/sync-agents.ps1 -Check   # exit 1 if anything is out of sync

param([switch]$Check)

$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$utf8 = New-Object System.Text.UTF8Encoding($false)
$drift = New-Object System.Collections.Generic.List[string]

function Get-Generated([string]$target) {
    $src = [IO.File]::ReadAllText((Join-Path $root 'CLAUDE.md'), $utf8)
    $header = "<!-- GENERATED from CLAUDE.md by scripts/sync-agents.ps1 for $target. Do not edit: edit CLAUDE.md and re-run the script. -->`n`n"
    return $header + ($src -replace "`r`n", "`n")
}

function Sync-Text([string]$relPath, [string]$content) {
    $path = Join-Path $root $relPath
    $current = if (Test-Path $path) { [IO.File]::ReadAllText($path, $utf8) } else { $null }
    if ($current -ceq $content) { return }
    if ($Check) { $drift.Add($relPath); return }
    [IO.File]::WriteAllText($path, $content, $utf8)
    Write-Host "wrote $relPath"
}

function Get-RelFiles([string]$dir) {
    $map = @{}
    if (-not (Test-Path $dir)) { return $map }
    $base = (Resolve-Path $dir).Path.TrimEnd('\', '/')
    Get-ChildItem -Path $dir -Recurse -File | ForEach-Object {
        $rel = $_.FullName.Substring($base.Length + 1).Replace('\', '/')
        $map[$rel] = (Get-FileHash -Algorithm SHA256 -Path $_.FullName).Hash
    }
    return $map
}

# 1. Instruction files
Sync-Text 'AGENTS.md' (Get-Generated 'Codex')
Sync-Text 'GEMINI.md' (Get-Generated 'Gemini CLI')

# 2. Skills: mirror .agents/skills -> .claude/skills (fully generated)
$srcDir = Join-Path $root '.agents/skills'
$dstDir = Join-Path $root '.claude/skills'
$src = Get-RelFiles $srcDir
$dst = Get-RelFiles $dstDir

foreach ($rel in $src.Keys) {
    if ($dst.ContainsKey($rel) -and $dst[$rel] -eq $src[$rel]) { continue }
    if ($Check) { $drift.Add(".claude/skills/$rel"); continue }
    $to = Join-Path $dstDir $rel
    New-Item -ItemType Directory -Force -Path (Split-Path -Parent $to) | Out-Null
    Copy-Item -Force -Path (Join-Path $srcDir $rel) -Destination $to
    Write-Host "copied .claude/skills/$rel"
}
foreach ($rel in $dst.Keys) {
    if ($src.ContainsKey($rel)) { continue }
    if ($Check) { $drift.Add(".claude/skills/$rel (stale)"); continue }
    Remove-Item -Force -Path (Join-Path $dstDir $rel)
    Write-Host "removed stale .claude/skills/$rel"
}
if (-not $Check -and (Test-Path $dstDir)) {
    Get-ChildItem -Path $dstDir -Recurse -Directory | Sort-Object { $_.FullName.Length } -Descending |
        Where-Object { -not (Get-ChildItem -Path $_.FullName -Force) } |
        ForEach-Object { Remove-Item -Force -Path $_.FullName }
}

if ($Check) {
    if ($drift.Count -gt 0) {
        Write-Host 'Out of sync (run scripts/sync-agents.ps1):'
        $drift | ForEach-Object { Write-Host "  $_" }
        exit 1
    }
    Write-Host 'Agent config in sync.'
} else {
    Write-Host 'Done.'
}
