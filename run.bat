@echo off
if not exist out mkdir out
javac -d out src\model\*.java src\io\*.java src\manager\*.java src\gui\*.java src\main\*.java
if %errorlevel%==0 java -cp out main.Main
pause
