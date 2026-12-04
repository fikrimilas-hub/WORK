Add-Type -AssemblyName System.Drawing

function Draw-MryLogo {
    param(
        [string]$outputPath,
        [string]$format = "PNG",
        [bool]$isDark = $false,
        [bool]$isMono = $false,
        [bool]$isSquare = $false
    )

    $w = if ($isSquare) { 1000 } else { 2080 }
    $h = if ($isSquare) { 1000 } else { 480 }

    $bmp = New-Object System.Drawing.Bitmap($w, $h)
    $g = [System.Drawing.Graphics]::FromImage($bmp)
    $g.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::AntiAlias
    $g.TextRenderingHint = [System.Drawing.Text.TextRenderingHint]::AntiAliasGridFit
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic

    # Zemin Belirleme
    if ($format -eq "JPG") {
        $bgBrush = if ($isDark) { New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(9, 27, 51)) } else { New-Object System.Drawing.SolidBrush([System.Drawing.Color]::White) }
        $g.FillRectangle($bgBrush, 0, 0, $w, $h)
    } elseif ($isDark) {
        $bgBrush = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(9, 27, 51))
        $g.FillRectangle($bgBrush, 0, 0, $w, $h)
    } elseif ($isSquare) {
        # Kare profil için þýk koyu lacivert zemin
        $bgBrush = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(9, 32, 63))
        $g.FillRectangle($bgBrush, 0, 0, $w, $h)
    } else {
        $g.Clear([System.Drawing.Color]::Transparent)
    }

    # Renk tanýmlarý
    $cNavy = if ($isDark -or $isSquare) { [System.Drawing.Color]::White } elseif ($isMono) { [System.Drawing.Color]::Black } else { [System.Drawing.Color]::FromArgb(9, 32, 63) }
    $cBlue = if ($isMono) { [System.Drawing.Color]::Black } elseif ($isDark -or $isSquare) { [System.Drawing.Color]::FromArgb(0, 163, 255) } else { [System.Drawing.Color]::FromArgb(0, 102, 255) }
    $cCyan = if ($isMono) { [System.Drawing.Color]::Black } else { [System.Drawing.Color]::FromArgb(0, 210, 255) }
    $cSub = if ($isDark -or $isSquare) { [System.Drawing.Color]::FromArgb(148, 163, 184) } elseif ($isMono) { [System.Drawing.Color]::FromArgb(60, 60, 60) } else { [System.Drawing.Color]::FromArgb(80, 102, 128) }
    $cInnerDot = if ($isDark -or $isSquare) { [System.Drawing.Color]::FromArgb(9, 32, 63) } else { [System.Drawing.Color]::White }

    $bNavy = New-Object System.Drawing.SolidBrush($cNavy)
    $bBlue = New-Object System.Drawing.SolidBrush($cBlue)
    $bCyan = New-Object System.Drawing.SolidBrush($cCyan)
    $bSub = New-Object System.Drawing.SolidBrush($cSub)
    $bInnerDot = New-Object System.Drawing.SolidBrush($cInnerDot)

    # Ýkon Koordinatlarý
    $cx = if ($isSquare) { 500 } else { 308 }
    $cy = if ($isSquare) { 500 } else { 240 }
    $scale = if ($isSquare) { 1.8 } else { 1.0 }

    # Sol Devre Çizgileri
    $pCircuit = New-Object System.Drawing.Pen($cBlue, (20 * $scale))
    $pCircuit.StartCap = [System.Drawing.Drawing2D.LineCap]::Round
    $pCircuit.EndCap = [System.Drawing.Drawing2D.LineCap]::Round

    $yNode1 = $cy - (56 * $scale)
    $yNode2 = $cy + (56 * $scale)
    $xNodeL = $cx - (208 * $scale)
    $xNodeR = $cx - (80 * $scale)

    $g.DrawLine($pCircuit, [float]$xNodeL, [float]$yNode1, [float]$xNodeR, [float]$yNode1)
    $g.DrawLine($pCircuit, [float]$xNodeL, [float]$yNode2, [float]$xNodeR, [float]$yNode2)

    # Devre Düðümleri
    $rNode = 28 * $scale
    $rInner = 12 * $scale
    $g.FillEllipse($bBlue, [float]($xNodeL - $rNode), [float]($yNode1 - $rNode), [float]($rNode*2), [float]($rNode*2))
    $g.FillEllipse($bInnerDot, [float]($xNodeL - $rInner), [float]($yNode1 - $rInner), [float]($rInner*2), [float]($rInner*2))

    $g.FillEllipse($bBlue, [float]($xNodeL - $rNode), [float]($yNode2 - $rNode), [float]($rNode*2), [float]($rNode*2))
    $g.FillEllipse($bInnerDot, [float]($xNodeL - $rInner), [float]($yNode2 - $rInner), [float]($rInner*2), [float]($rInner*2))

    # Dýþ Halka
    $rOuter = 176 * $scale
    $pRing = New-Object System.Drawing.Pen($cBlue, (22 * $scale))
    $pRing.DashPattern = @(7.0, 1.2)
    $g.DrawEllipse($pRing, [float]($cx - $rOuter), [float]($cy - $rOuter), [float]($rOuter*2), [float]($rOuter*2))

    # Ýç Diyafram Býçaklarý
    $rBladeOut = 144 * $scale
    $rBladeIn = 48 * $scale

    # 1. Býçak (Üst/Sað)
    $path1 = New-Object System.Drawing.Drawing2D.GraphicsPath
    $path1.AddArc([float]($cx - $rBladeOut), [float]($cy - $rBladeOut), [float]($rBladeOut*2), [float]($rBladeOut*2), 270, 90)
    $path1.AddLine([float]($cx + $rBladeOut), [float]$cy, [float]($cx + $rBladeIn), [float]$cy)
    $path1.AddArc([float]($cx - $rBladeIn), [float]($cy - $rBladeIn), [float]($rBladeIn*2), [float]($rBladeIn*2), 0, -90)
    $path1.CloseFigure()
    $g.FillPath($bNavy, $path1)

    # 2. Býçak (Sað/Alt)
    $path2 = New-Object System.Drawing.Drawing2D.GraphicsPath
    $path2.AddArc([float]($cx - $rBladeOut), [float]($cy - $rBladeOut), [float]($rBladeOut*2), [float]($rBladeOut*2), 0, 90)
    $path2.AddLine([float]$cx, [float]($cy + $rBladeOut), [float]$cx, [float]($cy + $rBladeIn))
    $path2.AddArc([float]($cx - $rBladeIn), [float]($cy - $rBladeIn), [float]($rBladeIn*2), [float]($rBladeIn*2), 90, -90)
    $path2.CloseFigure()
    $g.FillPath($bBlue, $path2)

    # 3. Býçak (Alt/Sol)
    $path3 = New-Object System.Drawing.Drawing2D.GraphicsPath
    $path3.AddArc([float]($cx - $rBladeOut), [float]($cy - $rBladeOut), [float]($rBladeOut*2), [float]($rBladeOut*2), 90, 90)
    $path3.AddLine([float]($cx - $rBladeOut), [float]$cy, [float]($cx - $rBladeIn), [float]$cy)
    $path3.AddArc([float]($cx - $rBladeIn), [float]($cy - $rBladeIn), [float]($rBladeIn*2), [float]($rBladeIn*2), 180, -90)
    $path3.CloseFigure()
    $g.FillPath($bNavy, $path3)

    # Merkez Odak Noktasý
    $rCenter = 34 * $scale
    $rCenterInner = 14 * $scale
    $g.FillEllipse($bCyan, [float]($cx - $rCenter), [float]($cy - $rCenter), [float]($rCenter*2), [float]($rCenter*2))
    $g.FillEllipse($bInnerDot, [float]($cx - $rCenterInner), [float]($cy - $rCenterInner), [float]($rCenterInner*2), [float]($rCenterInner*2))

    # Tipografi (Sadece yatay logolarda)
    if (-not $isSquare) {
        $fontTitle = New-Object System.Drawing.Font("Segoe UI", 120, [System.Drawing.FontStyle]::Bold)
        $fontSub = New-Object System.Drawing.Font("Segoe UI", 34, [System.Drawing.FontStyle]::Bold)

        $tx = 600
        $ty = 135

        # MRY
        $g.DrawString("MRY", $fontTitle, $bNavy, [float]$tx, [float]$ty)
        $mryWidth = $g.MeasureString("MRY", $fontTitle).Width - 25

        # TECH
        $g.DrawString("TECH", $fontTitle, $bBlue, [float]($tx + $mryWidth), [float]$ty)

        # BÝLÝÞÝM TEKNOLOJÝLERÝ
        # Geniþ letter-spacing için harf harf çizim
        $subText = "B Ý L Ý Þ Ý M   T E K N O L O J Ý L E R Ý"
        $g.DrawString($subText, $fontSub, $bSub, [float]($tx + 8), [float]($ty + 195))
    }

    $g.Dispose()

    # Kaydetme
    if ($format -eq "JPG") {
        $codec = [System.Drawing.Imaging.ImageCodecInfo]::GetImageEncoders() | Where-Object { $_.FormatDescription -eq "JPEG" }
        $encoderParams = New-Object System.Drawing.Imaging.EncoderParameters(1)
        $encoderParams.Param[0] = New-Object System.Drawing.Imaging.EncoderParameter([System.Drawing.Imaging.Encoder]::Quality, [long]100)
        $bmp.Save($outputPath, $codec, $encoderParams)
    } else {
        $bmp.Save($outputPath, [System.Drawing.Imaging.ImageFormat]::Png)
    }

    $bmp.Dispose()
    Write-Host "Oluþturuldu: $outputPath"
}

$dir = "c:\Users\DELL\OneDrive\Desktop\WORK\MRYTECH\MRYTECH_Logo_Paketi"
Draw-MryLogo -outputPath "$dir\MRYTECH_Logo_AcikZemin.png" -format "PNG"
Draw-MryLogo -outputPath "$dir\MRYTECH_Logo_AcikZemin.jpg" -format "JPG"
Draw-MryLogo -outputPath "$dir\MRYTECH_Logo_KoyuZemin.png" -format "PNG" -isDark $true
Draw-MryLogo -outputPath "$dir\MRYTECH_Logo_KoyuZemin.jpg" -format "JPG" -isDark $true
Draw-MryLogo -outputPath "$dir\MRYTECH_Logo_Monokrom_Siyah.png" -format "PNG" -isMono $true
Draw-MryLogo -outputPath "$dir\MRYTECH_Logo_Kare_Profil.png" -format "PNG" -isSquare $true
Draw-MryLogo -outputPath "$dir\MRYTECH_Logo_Kare_Profil.jpg" -format "JPG" -isSquare $true
