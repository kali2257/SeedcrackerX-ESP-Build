@echo off
echo [SeedcrackerX Build Script] Checking environment...

:: Check for Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Java is not installed! Please install Java 21.
    pause
    exit /b
)

echo [INFO] Starting build process...
echo [INFO] This will download all missing libraries (approx. 1GB+). Please wait.

:: Run Gradle build
call gradlew.bat assemble

if %errorlevel% equ 0 (
    echo.
    echo [SUCCESS] Build complete! 
    echo [INFO] You can find your mod file in: build\libs\
    pause
) else (
    echo.
    echo [ERROR] Build failed. Check the errors above.
    pause
)
