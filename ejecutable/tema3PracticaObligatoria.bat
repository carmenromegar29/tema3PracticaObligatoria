@echo off
chcp 65001 > nul
"%~dp0runtime\bin\java" -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp "%~dp0tema3PracticaObligatoria.jar" Main
pause