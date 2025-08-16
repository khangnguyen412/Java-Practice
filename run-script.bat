@echo off

if exist "build\classes" (
    echo Delete build/classes...
    rmdir /s /q "build\classes"
)

echo Compile Java files...

mkdir build\classes 2>nul
for /r src %%f in (*.java) do (
    javac -d build/classes "%%f"
)

if %errorlevel% equ 0 (
    echo Compile successfully!
) else (
    echo Compile error!
)

echo Run Java program...
java -cp build/classes src.lecture11.main_class