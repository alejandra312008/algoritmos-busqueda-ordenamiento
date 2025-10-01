@echo off
echo ========================================
echo   ALGORITMOS DE BUSQUEDA Y ORDENAMIENTO
echo ========================================
echo.
echo Compilando y ejecutando el proyecto...
echo.

mvn clean compile exec:java -Dexec.mainClass="com.algoritmos.busqueda.ordenamiento.Main"

echo.
echo ========================================
echo   EJECUCION COMPLETADA
echo ========================================
pause
