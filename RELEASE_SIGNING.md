# راه‌اندازی امضای نسخه انتشار تیزچین

این راهنما برای ساخت APK امضاشده و انتشار خودکار آن در بخش **Releases** مخزن است.

## هشدار امنیتی

- فایل keystore و رمزهای آن کلید هویت انتشار برنامه هستند. آن‌ها را در مخزن، Issue، پیام عمومی یا فایل قابل‌دانلود عمومی قرار ندهید.
- فایل `.jks` را در چند محل امن و آفلاین پشتیبان‌گیری کنید. اگر آن را گم کنید، امکان انتشار به‌روزرسانی با همان هویت امضا از بین می‌رود.
- رمز keystore و رمز کلید را ترجیحاً متفاوت انتخاب کنید.
- هیچ‌یک از مقادیر محرمانه را برای دستیار یا افراد دیگر ارسال نکنید.

## ۱. ساخت کلید انتشار

روی محیطی مطمئن که Java و ابزار `keytool` دارد، اجرا کنید:

```bash
keytool -genkeypair -v -keystore tizchin-release.jks -keyalg RSA -keysize 4096 -validity 10000 -alias tizchin-release
```

در پاسخ به پرسش‌ها، رمزهای قوی وارد کنید و فایل `tizchin-release.jks` را امن نگه دارید. نام مستعار کلید در این نمونه `tizchin-release` است؛ اگر نام دیگری انتخاب کردید، همان را در Secret مربوطه ثبت کنید.

## ۲. تبدیل keystore به Base64

Linux:
```bash
base64 -w 0 tizchin-release.jks
```

macOS:
```bash
base64 tizchin-release.jks | tr -d '\\n'
```

خروجی کامل Base64 را کپی کنید. خود فایل keystore را در GitHub بارگذاری نکنید.

## ۳. ثبت GitHub Actions Secrets

در مخزن به مسیر **Settings → Secrets and variables → Actions → New repository secret** بروید و این چهار Secret را جداگانه بسازید:

| نام Secret | مقدار |
|---|---|
| `ANDROID_KEYSTORE_BASE64` | متن کامل Base64 فایل keystore |
| `ANDROID_KEYSTORE_PASSWORD` | رمز keystore |
| `ANDROID_KEY_ALIAS` | نام مستعار کلید، مثلاً `tizchin-release` |
| `ANDROID_KEY_PASSWORD` | رمز خود کلید |

این مقادیر نباید در فایل‌های سورس یا README نوشته شوند.

## ۴. انتشار نسخه

پس از ثبت هر چهار Secret، یک tag جدید با الگوی نسخه‌ای مثل `v1.0.1` روی شاخه `main` ایجاد کنید. گردش‌کار `.github/workflows/release-signed-apk.yml` با دریافت tag اجرا می‌شود و:

1. سورس همان tag را دریافت می‌کند.
2. keystore را موقتاً در runner بازسازی می‌کند.
3. APK نوع Release را امضا و تولید می‌کند.
4. SHA-256 فایل را محاسبه می‌کند.
5. یک GitHub Release می‌سازد یا همان Release را تکمیل می‌کند و APK و فایل checksum را به آن می‌افزاید.

شماره نسخه APK از نام tag گرفته می‌شود. برای مثال tag برابر `v1.0.1` نسخه برنامه را `1.0.1` می‌کند.

## وضعیت فعلی

گردش‌کار و پیکربندی Gradle آماده‌اند؛ اما تا زمانی که چهار Secret بالا توسط مالک مخزن ثبت نشوند، ساخت Release امضاشده عمداً انجام نمی‌شود. کلید خصوصی در این پروژه تولید یا ذخیره نشده است.
