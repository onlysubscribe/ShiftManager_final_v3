# ShiftManager - Final Development Version (Feature-complete Prototype)

این پروژه نسخهٔ «تقریباً کامل»ٔ اپ مدیریت شیفت است که شامل موارد زیر است:
- UI فارسی و تقویم شمسی (نمایش و انتخاب تاریخ با PersianDate)
- تقویم با تعطیلات رسمی از فایل `assets/holidays.json`
- ثبت و مدیریت شیفت‌ها در Room DB (اضافه/ویرایش/حذف)
- ثبت اضافه‌کاری و جمع‌بندی ماهانه
- ثبت ساعت بیدار باش و زمانبندی اعلان بیدارباش (AlarmManager)
- بکاپ روزانه با WorkManager و export/import محلی JSON
- ادغام نمونه‌ای با Google Drive (نمونهٔ OAuth launcher و مستندات)
- گزارش ماهانه و export CSV
- GitHub Actions workflow برای ساخت APK دیباگ

## نکتهٔ خیلی مهم دربارهٔ تولید APK در این محیط
من قادر نیستم در این محیط Gradle و Android SDK را اجرا کنم تا APK بسازم. اما فایل سورس آماده است و شما می‌توانید:
1. پروژه را در Android Studio باز کنید و `./gradlew assembleDebug` را اجرا کنید تا APK دیباگ ساخته شود.
2. یا پروژه را به GitHub push کنید و از GitHub Actions workflow استفاده کنید — پس از اجرای workflow می‌توانید artifact را دانلود کنید.

## راهنمای راه‌اندازی Google Drive Backup (خلاصه)
برای ادغام واقعی با Google Drive شما باید:
1. به Google Cloud Console بروید و یک پروژه بسازید.
2. OAuth consent screen را پیکربندی کنید و credential‌ از نوع OAuth 2.0 client ID برای Android یا Desktop ایجاد کنید.
3. در اپ از Google Sign-In یا Google Drive REST API استفاده کنید. نمونهٔ کد `app/src/main/java/com/example/shiftmanager/gdrive/GoogleDriveHelper.kt` یک launcher ساده دارد که کاربر را به UI وب Drive هدایت می‌کند؛ برای آپلود/دانلود خودکار شما باید توکن OAuth را بگیرید و از Drive API استفاده کنید.
4. من می‌توانم در صورت تمایل کد کامل آپلود/دانلود با Drive REST را به‌همراه راهنمای کامل OAuth و نمونهٔ storage tokens اضافه کنم.

## چگونه APK بگیریم (دو روش)
### محلی (Android Studio)
- باز کردن پروژه → Gradle sync → Run → یا در ترمینال: `./gradlew assembleDebug`
- فایل APK دیباگ: `app/build/outputs/apk/debug/app-debug.apk`

### با GitHub Actions (خودکار)
- یک مخزن جدید روی GitHub بسازید و این پروژه را push کنید.
- به صفحهٔ Actions بروید و job را اجرا یا صبر کنید تا به صورت خودکار اجرا شود.
- پس از اتمام، در سمت راست artifact `shiftmanager-apk` قابل دانلود خواهد بود.

## تست سریع پس از ساخت APK
- APK دیباگ را با USB روی دستگاه یا با فایل منیجر نصب کنید.
- اول اجرا و اجازه‌های لازم (نوتیفیکیشن، نوشته به حافظه در صورت نیاز) را بدهید.
- در تنظیمات اپ، زمان یادآوری روزانه و بیدارباش را چک کنید و سپس با استفاده از گزینهٔ Export backup از محتوای DB خروجی بگیرید.

## اگر بخواهی من انجام دهم
من می‌توانم به سرعت برایت انجام بدم:
- 1) **آماده‌سازی کامل Google Drive backup**: کد آپلود/دانلود، مدیریت توکن، و UI برایمت اضافه کنم. تو باید OAuth credentials را در اختیار بگذاری (یا من راهنمایی کنم چگونه بسازی).  
- 2) **ساخت APK و ارسال مستقیم**: من نمی‌توانم APK را در این محیط بسازم، اما می‌توانم راهنمایی کنم یا workflow را طوری پیکربندی کنم که artifact به صورت خودکار در GitHub Actions ساخته شود و لینک دانلود را بدهم.  
- 3) **اضافه کردن تست‌های واحد و UI**: برای اطمینان از پایایی اپ.

بگو الآن کدام مورد را می‌خواهی: (A) راه‌اندازی کامل Google Drive Backup — من کد آپلود/دانلود و دستورالعمل کامل را اضافه می‌کنم، یا (B) تنظیم CI برای تولید APK و من دقیقاً راهنمای push و دانلود artifact را برایت می‌نویسم، یا (C) هر دو — من فوراً ادامه می‌دهم و فایل جدید را می‌فرستم.

---
## (آپدیت) راهنمای کامل Google Drive و CI Release

### Google Drive (آپلود/دانلود خودکار پشتیبان)
1. در Google Cloud Console یک پروژه بسازید و OAuth Client ID ایجاد کنید.
2. برای Android: package name و SHA-1 را ثبت کنید یا برای سرور/Desktop از نوع Other استفاده کنید.
3. در اپ از Google Sign-In یا GoogleAccountCredential استفاده کنید تا token بگیرید.
4. کلاس `GoogleDriveManager` در `app/src/main/java/.../gdrive/GoogleDriveManager.kt` نمونهٔ آپلود/دانلود را دارد — شما باید GoogleAccountCredential را مقداردهی کنید.
5. پس از گرفتن credential، می‌توانید `GoogleDriveManager.uploadBackup(localPath)` را فراخوانی کنید.

### GitHub Actions - Release
- Workflow `android-release.yml` می‌سازد، artifact را دانلود کرده و سپس یک Release جدید روی GitHub ایجاد می‌کند و APK را در آن آپلود می‌کند.
- مطمئن شو که مخزن را push کرده و اجازهٔ اجرای Actions را فعال کرده‌ای.
- پس از اجرا، در تب Releases مخزن یک release جدید با APK ساخته‌شده پیدا می‌شود.


## (آپدیت - اجرا شده) منابع برای تعطیلات رسمی و CI signing

منابع اطلاعات تعطیلات رسمی (برای نشان دادن مکان‌هایی که لیست تعطیلات را می‌توان از آن‌ها تهیه کرد):
- TimeAndDate: فهرست تعطیلات ایران برای سال‌های مختلف. citeturn0search0
- OfficeHolidays: تقویم تعطیلات ایران (نمایش تعطیلات ملی). citeturn0search2
- Wikipedia – Public holidays in Iran (مرجع خلاصه تعطیلات رسمی و توضیحات تاریخی). citeturn0search7
- Calendarific: API/فهرست تعطیلات برای سال‌های مختلف. citeturn0search11
- سفارت/کنسولگری‌ها: برخی کنسولگری‌ها لیست تعطیلات رسمی منتشر می‌کنند (مثال: کنسولگری ایران در بمبئی). citeturn0search6


### نحوهٔ اضافه کردن secrets برای امضای release (در GitHub):
- `KEYSTORE_BASE64`: فایل keystore را base64 کن و در این secret قرار بده.
- `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`: مقادیر مربوط به keystore.

### نکتهٔ امنیتی
نگهداری keystore و مقادیر حساس در secrets امن است؛ از قرار دادن مستقیم فایل یا رمز در کد خودداری کن.
