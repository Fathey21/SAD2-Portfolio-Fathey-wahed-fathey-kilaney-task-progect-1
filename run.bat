@echo off
echo تشغيل نظام شركة الاستثمار...
echo.

REM التحقق من وجود Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo خطأ: Java غير مثبت على النظام
    echo يرجى تثبيت Java Development Kit (JDK) من:
    echo https://www.oracle.com/java/technologies/downloads/
    echo أو
    echo https://adoptium.net/
    echo.
    pause
    exit /b 1
)

echo Java موجود - تجميع وتشغيل المشروع...
echo.

REM تعيين الترميز إلى UTF-8 لضمان عرض صحيح
chcp 65001 >nul

REM حذف الملفات المترجمة القديمة
del /Q *.class >nul 2>&1

REM تجميع
javac *.java
if %errorlevel% neq 0 (
    echo فشل التجميع. تحقق من الأخطاء أعلاه.
    echo.
    pause
    exit /b 1
)

echo.
echo تشغيل البرنامج...
echo.

REM التشغيل
java Main

echo.
echo انتهى تشغيل البرنامج.
pause
