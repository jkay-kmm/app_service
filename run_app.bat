@echo off
echo Starting App Service...
echo.
echo Building project...
call gradlew clean build --exclude-task test
if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo.
echo Starting application...
echo You can access:
echo - Swagger UI: http://localhost:8080/swagger-ui.html
echo - API Docs: http://localhost:8080/api-docs
echo - Test Public Endpoint: http://localhost:8080/api/test/public
echo.
call gradlew bootRun
