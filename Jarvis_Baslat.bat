@echo off
title AntiGravity Jarvis Launcher
chcp 65001 >nul
cls
echo ========================================================
echo             AntiGravity Jarvis Baslatiliyor...
echo ========================================================
echo.
cd /d "C:\Users\DELL\Documents\Codex\2026-10-04\https-github-com-kashishjhala1905-antigravity-jarvis\work\Antigravity-Jarvis"

echo Arayuz aciliyor: http://127.0.0.1:8765
start http://127.0.0.1:8765

python -m antigravity_jarvis
pause
