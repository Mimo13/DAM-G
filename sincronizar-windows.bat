@echo off
setlocal EnableExtensions

set "PROJECT_ROOT=%~dp0"
set "REPOSITORY_URL=https://github.com/Mimo13/DAM-G.git"
set "BRANCH=main"
set "WORK_ROOT="
set "WORK_ROOT_CREATED=0"
set "RESULT=0"

where git >nul 2>nul
if errorlevel 1 (
    echo Error: Git no esta instalado o no esta disponible en PATH.
    set "RESULT=1"
    goto :cleanup
)

if not exist "%PROJECT_ROOT%src\" (
    echo Error: no se encontro la carpeta src en "%PROJECT_ROOT%".
    set "RESULT=1"
    goto :cleanup
)

:choose_work_root
set "WORK_ROOT=%TEMP%\dam-g-sync-%RANDOM%-%RANDOM%"
if exist "%WORK_ROOT%\" goto :choose_work_root
mkdir "%WORK_ROOT%" >nul 2>nul
if errorlevel 1 goto :failed
set "WORK_ROOT_CREATED=1"
set "CHECKOUT=%WORK_ROOT%\repository"

echo Clonando la rama %BRANCH%...
git clone --quiet --single-branch --branch "%BRANCH%" "%REPOSITORY_URL%" "%CHECKOUT%"
if errorlevel 1 goto :failed

echo Copiando archivos del proyecto...
robocopy "%PROJECT_ROOT%" "%CHECKOUT%" /E ^
    /XD "%PROJECT_ROOT%.git" "%PROJECT_ROOT%.venv" "%PROJECT_ROOT%venv" ^
        "%PROJECT_ROOT%bin" "%PROJECT_ROOT%target" "%PROJECT_ROOT%build" ^
        "%PROJECT_ROOT%node_modules" "%PROJECT_ROOT%__pycache__" ^
    /XF "*.class" "*.pyc" "*.pdf" ".DS_Store"
if errorlevel 8 goto :failed

git -C "%CHECKOUT%" add --all
if errorlevel 1 goto :failed

git -C "%CHECKOUT%" diff --cached --quiet
if not errorlevel 1 (
    echo No hay cambios que subir.
    goto :cleanup
)

git -C "%CHECKOUT%" commit -m "Sincroniza proyecto"
if errorlevel 1 goto :failed

git -C "%CHECKOUT%" push origin "%BRANCH%"
if errorlevel 1 goto :failed

echo Sincronizacion completada correctamente.
goto :cleanup

:failed
echo Error: no se pudo completar la sincronizacion. Revisa la salida anterior.
set "RESULT=1"

:cleanup
if "%WORK_ROOT_CREATED%"=="1" if exist "%WORK_ROOT%\" rmdir /s /q "%WORK_ROOT%"
exit /b %RESULT%
