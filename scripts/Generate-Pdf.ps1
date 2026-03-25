param(
    [Parameter(Mandatory = $true)]
    [string]$InputPath,

    [Parameter(Mandatory = $true)]
    [string]$OutputPath
)

$inputFile = Resolve-Path $InputPath
$lines = Get-Content -LiteralPath $inputFile

function Escape-PdfText {
    param([string]$Text)

    $escaped = $Text.Replace('\', '\\')
    $escaped = $escaped.Replace('(', '\(')
    $escaped = $escaped.Replace(')', '\)')
    return $escaped
}

$fontSize = 12
$leading = 16
$startY = 800

$contentBuilder = New-Object System.Text.StringBuilder
[void]$contentBuilder.AppendLine("BT")
[void]$contentBuilder.AppendLine("/F1 $fontSize Tf")
[void]$contentBuilder.AppendLine("$leading TL")
[void]$contentBuilder.AppendLine("72 $startY Td")

$firstLine = $true
foreach ($line in $lines) {
    $escapedLine = Escape-PdfText $line
    if (-not $firstLine) {
        [void]$contentBuilder.AppendLine("T*")
    }
    [void]$contentBuilder.AppendLine("($escapedLine) Tj")
    $firstLine = $false
}

[void]$contentBuilder.AppendLine("ET")
$contentStream = $contentBuilder.ToString()
$contentLength = [System.Text.Encoding]::ASCII.GetByteCount($contentStream)

$objects = @(
    "1 0 obj`n<< /Type /Catalog /Pages 2 0 R >>`nendobj`n",
    "2 0 obj`n<< /Type /Pages /Kids [3 0 R] /Count 1 >>`nendobj`n",
    "3 0 obj`n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] /Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>`nendobj`n",
    "4 0 obj`n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>`nendobj`n",
    "5 0 obj`n<< /Length $contentLength >>`nstream`n$contentStream" + "endstream`nendobj`n"
)

$pdfBuilder = New-Object System.Text.StringBuilder
[void]$pdfBuilder.Append("%PDF-1.4`n")
$offsets = New-Object System.Collections.Generic.List[int]

foreach ($object in $objects) {
    $offsets.Add([System.Text.Encoding]::ASCII.GetByteCount($pdfBuilder.ToString()))
    [void]$pdfBuilder.Append($object)
}

$xrefOffset = [System.Text.Encoding]::ASCII.GetByteCount($pdfBuilder.ToString())
[void]$pdfBuilder.Append("xref`n")
[void]$pdfBuilder.Append("0 " + ($objects.Count + 1) + "`n")
[void]$pdfBuilder.Append("0000000000 65535 f `n")

foreach ($offset in $offsets) {
    [void]$pdfBuilder.Append(($offset.ToString("D10")) + " 00000 n `n")
}

[void]$pdfBuilder.Append("trailer`n")
[void]$pdfBuilder.Append("<< /Size " + ($objects.Count + 1) + " /Root 1 0 R >>`n")
[void]$pdfBuilder.Append("startxref`n")
[void]$pdfBuilder.Append("$xrefOffset`n")
[void]$pdfBuilder.Append("%%EOF")

[System.IO.File]::WriteAllText($OutputPath, $pdfBuilder.ToString(), [System.Text.Encoding]::ASCII)
