<#
.SYNOPSIS
  Gom thông tin cần review (commit, diff, SUBMISSION.md, kết quả test) thành file Markdown để dán vào chat.

.EXAMPLE
  .\tools\review-pack.ps1 -Lab labs/lab01-clean-code -Base HEAD~3 -RunTests   # làm trên main: so với 3 commit trước
  .\tools\review-pack.ps1 -Lab labs/lab01-clean-code -RunTests                 # làm trên branch: so với main
  .\tools\review-pack.ps1 -Lab labs/order-service -Base main -MaxLines 400
  .\tools\review-pack.ps1 -Lab submissions                  # bài lý thuyết / quiz

.NOTES
  Chạy từ thư mục gốc repo. Làm thẳng trên main thì truyền -Base HEAD~N (N = số commit của bài). Tương thích Windows PowerShell 5.1 và PowerShell 7.
  Nếu bị chặn chạy script: Set-ExecutionPolicy -Scope CurrentUser RemoteSigned
#>
param(
    [Parameter(Mandatory = $true)][string]$Lab,   # thư mục cần review, vd labs/lab01-clean-code
    [string]$Base = "main",                       # nhánh so sánh
    [int]$MaxLines = 500,                         # mỗi phần tối đa bao nhiêu dòng (để dán vừa 1 tin nhắn)
    [string]$OutDir = ".",                        # nơi ghi file review-pack*.md
    [switch]$RunTests                             # chạy mvn test cho module (nếu có pom.xml)
)

$ErrorActionPreference = "Stop"
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
$OutputEncoding = [System.Text.Encoding]::UTF8

function Invoke-Git([string[]]$GitArgs) {
    $out = & git @GitArgs 2>&1
    if ($LASTEXITCODE -ne 0) { throw "git $($GitArgs -join ' ') failed:`n$out" }
    return ($out | ForEach-Object { "$_" })
}

# --- Kiểm tra môi trường -------------------------------------------------
$repoRoot = (Invoke-Git @("rev-parse", "--show-toplevel")) | Select-Object -First 1
Set-Location $repoRoot
$Lab = $Lab.Replace("\", "/").TrimEnd("/")
if (-not (Test-Path $Lab)) { throw "Không tìm thấy thư mục '$Lab' (tính từ gốc repo $repoRoot)" }
$branch = (Invoke-Git @("rev-parse", "--abbrev-ref", "HEAD")) | Select-Object -First 1
if ($branch -eq $Base) { throw "Đang ở nhánh '$Base' nên diff so với chính nó sẽ rỗng. Dùng -Base HEAD~N (N = số commit của bài, xem: git log --oneline -5)." }
$mergeBase = (Invoke-Git @("merge-base", $Base, "HEAD")) | Select-Object -First 1

# --- Thu thập ------------------------------------------------------------
$commits = Invoke-Git @("log", "--oneline", "--no-decorate", "$mergeBase..HEAD", "--", $Lab)
$stat    = Invoke-Git @("diff", "--stat", $mergeBase, "--", $Lab)
$diff    = Invoke-Git @("diff", $mergeBase, "--", $Lab)
$uncommitted = Invoke-Git @("status", "--porcelain", "--", $Lab)

$submission = $null
$subPath = Join-Path $Lab "SUBMISSION.md"
if (Test-Path $subPath) { $submission = Get-Content $subPath -Encoding UTF8 }

$testSummary = $null
if ($RunTests) {
    if (Test-Path (Join-Path $Lab "pom.xml")) {
        Write-Host "Đang chạy mvn test cho $Lab ..." -ForegroundColor Cyan
        $mvnOut = & mvn -B -q -pl $Lab -am test 2>&1 | ForEach-Object { "$_" }
        $exit = $LASTEXITCODE
        $testSummary = @("exit code: $exit") + ($mvnOut | Where-Object { $_ -match "Tests run:|FAIL|ERROR|BUILD|expected|but was" } | Select-Object -First 60)
        if ($exit -eq 0 -and $testSummary.Count -eq 1) { $testSummary += "Tất cả test pass (mvn -q không in chi tiết)." }
    } else {
        Write-Warning "$Lab không có pom.xml — bỏ qua -RunTests"
    }
}

# --- Phần đầu (header) --------------------------------------------------
$header = New-Object System.Collections.Generic.List[string]
$header.Add("# Review pack: $Lab")
$header.Add("")
$header.Add("- Repo: dev-prac-3 | Branch: ``$branch`` | So với: ``$Base`` | Tạo lúc: $(Get-Date -Format 'yyyy-MM-dd HH:mm')")
if ($uncommitted) { $header.Add("- ⚠️ Có thay đổi CHƯA commit (không nằm trong diff dưới): $($uncommitted.Count) file") }
$header.Add("")
$header.Add("## Commits")
$header.Add('```')
if ($commits) { $commits | ForEach-Object { $header.Add($_) } } else { $header.Add("(không có commit nào)") }
$header.Add('```')
$header.Add("")
$header.Add("## Files changed")
$header.Add('```')
$stat | ForEach-Object { $header.Add($_) }
$header.Add('```')
if ($testSummary) {
    $header.Add("")
    $header.Add("## Test result")
    $header.Add('```')
    $testSummary | ForEach-Object { $header.Add($_) }
    $header.Add('```')
}
if ($submission) {
    $header.Add("")
    $header.Add("## SUBMISSION.md")
    $submission | ForEach-Object { $header.Add($_) }
} else {
    $header.Add("")
    $header.Add("> (Không có SUBMISSION.md trong $Lab)")
}

# --- Chia diff thành nhiều phần (cắt ở ranh giới file) -------------------
$chunks = New-Object System.Collections.Generic.List[object]
$current = New-Object System.Collections.Generic.List[string]
foreach ($line in $diff) {
    if ($line.StartsWith("diff --git") -and $current.Count -ge $MaxLines) {
        $chunks.Add($current); $current = New-Object System.Collections.Generic.List[string]
    }
    $current.Add($line)
}
if ($current.Count -gt 0) { $chunks.Add($current) }
if ($chunks.Count -eq 0) { $chunks.Add((New-Object System.Collections.Generic.List[string])) }

# --- Ghi file ------------------------------------------------------------
Get-ChildItem -Path $OutDir -Filter "review-pack*.md" -ErrorAction SilentlyContinue | Remove-Item
$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
$total = $chunks.Count
$written = @()
for ($i = 0; $i -lt $total; $i++) {
    $part = New-Object System.Collections.Generic.List[string]
    if ($i -eq 0) { $header | ForEach-Object { $part.Add($_) }; $part.Add("") }
    else { $part.Add("# Review pack: $Lab — tiếp theo"); $part.Add("") }
    $part.Add("## Diff (phần $($i + 1)/$total)")
    $part.Add('```diff')
    if ($chunks[$i].Count -gt 0) { $chunks[$i] | ForEach-Object { $part.Add($_) } } else { $part.Add("(diff rỗng)") }
    $part.Add('```')
    if ($i -lt $total - 1) { $part.Add(""); $part.Add("_Còn phần tiếp theo — chưa review vội, đợi đủ $total phần._") }

    if ($total -eq 1) { $name = "review-pack.md" } else { $name = "review-pack-$($i + 1)-of-$total.md" }
    $path = Join-Path (Resolve-Path $OutDir) $name
    [System.IO.File]::WriteAllText($path, ($part -join "`n") + "`n", $utf8NoBom)
    $written += $path
}

Write-Host ""
Write-Host "Đã tạo $total file:" -ForegroundColor Green
$written | ForEach-Object { Write-Host "  $_ ($((Get-Content $_).Count) dòng)" }
if ($total -eq 1 -and (Get-Command Set-Clipboard -ErrorAction SilentlyContinue)) {
    try { Get-Content $written[0] -Raw -Encoding UTF8 | Set-Clipboard; Write-Host "Đã copy vào clipboard — dán thẳng vào chat." -ForegroundColor Green } catch { }
}
Write-Host "Nhớ: đầu chat dán đoạn 'Context' trong PROMPTS.md trước." -ForegroundColor Yellow
