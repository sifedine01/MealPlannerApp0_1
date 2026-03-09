# إعداد Firebase للتطبيق

## الخطوات المطلوبة:

### 1. إنشاء مشروع Firebase
- اذهب إلى: https://console.firebase.google.com
- اضغط "Add project"
- اسم المشروع: MealPlanner

### 2. إضافة تطبيق Android
- اضغط على أيقونة Android
- Package name: `com.sifedin.mealplanner`
- قم بتنزيل ملف `google-services.json`
- استبدل الملف الموجود في `app/google-services.json`

### 3. تفعيل الخدمات المطلوبة

#### Authentication:
- اذهب إلى Authentication → Sign-in method
- فعّل Email/Password

#### Firestore Database:
- اذهب إلى Firestore Database
- اضغط Create database
- اختر Start in test mode

### 4. Sync Project
```
File → Sync Project with Gradle Files
```

## ملاحظات:
- الملف الحالي `google-services.json` هو ملف نموذجي
- يجب استبداله بالملف الحقيقي من Firebase Console
- بدون الملف الحقيقي، لن تعمل ميزات Login و Sync
