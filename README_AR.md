# AHMED MOVIES — Android Studio (Java)

مشروع بداية لتطبيق أندرويد يبحث عن بيانات الأفلام ويحتوي على مشغّل فيديو داخلي.

## الموجود حالياً
- بحث أفلام عبر TMDB.
- عرض العنوان والوصف وسنة الإصدار.
- شاشة مخصصة لمصادر المشاهدة.
- مشغّل داخلي مبني على AndroidX Media3 ExoPlayer.
- واجهة عربية داكنة.

## مهم: البحث لا يعني توفر رابط مشاهدة
TMDB يوفر بيانات الأفلام والبوسترات، ولا يمنح روابط تشغيل الأفلام. لهذا السبب شاشة المصادر توضح أن مزوّد بث رسمي لم يُربط بعد. لا يوجد في المشروع كشط لمواقع أو روابط مقرصنة أو تجاوز اشتراكات.

لإضافة مصدر مجاني رسمي:
1. اختر مزوّداً لديه API أو feed رسمي.
2. تأكد من أن شروطه تسمح ببث المحتوى داخل تطبيقات الطرف الثالث.
3. اجعل كود مزوّد الخدمة يعيد رابط HLS أو DASH أو MP4 مصرحاً به.
4. افتح `PlayerActivity` ومرر الرابط في `stream_url`.

مثال فتح المشغل بعد الحصول على رابط مصرح:
```java
Intent intent = new Intent(this, PlayerActivity.class);
intent.putExtra("stream_url", authorizedStreamUrl);
startActivity(intent);
```

## إعداد TMDB
1. أنشئ حساباً في TMDB واحصل على API Read Access Token أو API key من إعدادات حسابك.
2. افتح `app/build.gradle`.
3. استبدل `YOUR_TMDB_API_KEY_HERE` بمفتاحك.
4. لا ترفع المفتاح إلى GitHub بشكل علني. للتطبيق المنشور استخدم خادماً وسيطاً لحماية المفاتيح.

## البناء
- افتح مجلد `AHMED-MOVIES` في Android Studio.
- وافق على Gradle Sync.
- استخدم JDK 17.
- شغّل التطبيق على جهاز أندرويد أو أنشئ APK من Build > Build Bundle(s) / APK(s) > Build APK(s).

## المتطلبات
- Android Studio حديث.
- Android SDK 35.
- اتصال إنترنت.
- مفتاح TMDB لتفعيل البحث.

## الملفات الأساسية
- `MainActivity.java`: واجهة البحث والنتائج.
- `TmdbClient.java`: الاتصال بـ TMDB.
- `SourcesActivity.java`: نقطة ربط مزوّدي البث المرخّصين.
- `PlayerActivity.java`: مشغّل الفيديو الداخلي.
