@echo off
echo ========================================
echo   Sistema Bancario - Modulo Clientes
echo ========================================
echo.

:menu
echo Seleccione una opcion:
echo.
echo [1] Compilar el proyecto
echo [2] Ejecutar la aplicacion
echo [3] Ejecutar tests
echo [4] Limpiar y compilar
echo [5] Abrir Swagger UI
echo [6] Abrir H2 Console
echo [7] Ver estructura del proyecto
echo [8] Salir
echo.
set /p option="Opcion: "

if "%option%"=="1" goto compile
if "%option%"=="2" goto run
if "%option%"=="3" goto test
if "%option%"=="4" goto clean
if "%option%"=="5" goto swagger
if "%option%"=="6" goto h2
if "%option%"=="7" goto structure
if "%option%"=="8" goto end
echo Opcion invalida
goto menu

:compile
echo.
echo Compilando proyecto...
call gradlew.bat build -x test
echo.
echo Compilacion completada!
pause
goto menu

:run
echo.
echo Iniciando aplicacion...
echo.
echo La aplicacion estara disponible en:
echo - API: http://localhost:8080/api/clientes
echo - Swagger: http://localhost:8080/swagger-ui.html
echo - H2 Console: http://localhost:8080/h2-console
echo.
echo Presiona Ctrl+C para detener
echo.
call gradlew.bat bootRun
pause
goto menu

:test
echo.
echo Ejecutando tests...
call gradlew.bat test
echo.
echo Tests completados!
echo Ver reporte en: build\reports\tests\test\index.html
pause
goto menu

:clean
echo.
echo Limpiando y compilando...
call gradlew.bat clean build
echo.
echo Proceso completado!
pause
goto menu

:swagger
echo.
echo Abriendo Swagger UI...
start http://localhost:8080/swagger-ui.html
goto menu

:h2
echo.
echo Abriendo H2 Console...
echo.
echo Configuracion:
echo - JDBC URL: jdbc:h2:mem:bancodb
echo - Usuario: sa
echo - Password: (vacio)
start http://localhost:8080/h2-console
goto menu

:structure
echo.
type ESTRUCTURA.md
echo.
pause
goto menu

:end
echo.
echo Hasta pronto!
exit
