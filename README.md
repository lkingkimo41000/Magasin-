# رفع المشروع على GitHub وبناء APK
1. أنشئ مستودعًا جديدًا على github.com.
2. ارفع كل محتويات هذا المجلد (بما فيه المجلد المخفي .github).
3. ادخل إلى تبويب Actions، ثم Build APK، ثم Run workflow (أو ينطلق تلقائيًا بعد الرفع).
4. بعد 5 إلى 8 دقائق افتح التشغيل الناجح ونزّل الملف MasterPOS-apk من قسم Artifacts، فكّ ضغطه وثبّت app-debug.apk.
5. في Firebase Console ← Authentication ← Settings ← Authorized domains تأكد أن localhost موجود.
