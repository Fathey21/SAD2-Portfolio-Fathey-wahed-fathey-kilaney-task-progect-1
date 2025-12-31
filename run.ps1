Write-Host "تشغيل نظام شركة الاستثمار..." -ForegroundColor Green
Write-Host ""

# التحقق من وجود Java
try {
    $javaVersion = java -version 2>&1
    Write-Host "Java موجود - تشغيل المشروع..." -ForegroundColor Yellow
    Write-Host ""
    
    # تشغيل المشروع
    java Main
    
    Write-Host ""
    Write-Host "تم تشغيل المشروع بنجاح!" -ForegroundColor Green
} catch {
    Write-Host "خطأ: Java غير مثبت على النظام" -ForegroundColor Red
    Write-Host "يرجى تثبيت Java Development Kit (JDK) من:" -ForegroundColor Yellow
    Write-Host "https://www.oracle.com/java/technologies/downloads/" -ForegroundColor Cyan
    Write-Host "أو" -ForegroundColor Yellow
    Write-Host "https://adoptium.net/" -ForegroundColor Cyan
    Write-Host ""
}

Read-Host "اضغط Enter للخروج"
