package com.nibrascode.araba.core.i18n

/**
 * Strings for privacy controls, data deletion, permission disclosures and
 * online-feature availability. Translated for every supported language: the five core
 * languages live in this file, the others next to their strings in the "languages" package.
 */
interface PrivacyStrings {
  val dataSectionTitle: String
  val deleteLocalTitle: String
  val deleteLocalDesc: String
  val deleteLocalBtn: String
  val deleteLocalConfirmTitle: String
  val deleteLocalConfirmBody: String
  val deleteAccountTitle: String
  val deleteAccountDesc: String
  val deleteAccountBtn: String
  val deleteAccountConfirmTitle: String
  val deleteAccountConfirmBody: String
  val deleteAccountSignInRequired: String
  val deleteAccountInProgress: String
  val deleteAccountSuccess: String
  val deleteAccountFailed: String
  val policyLinkLabel: String
  val cancel: String
  val confirmDelete: String
  val permContinue: String
  val permNotNow: String
  val permMicTitle: String
  val permMicBody: String
  val permLocationTitle: String
  val permLocationBody: String
  val permBluetoothTitle: String
  val permBluetoothBody: String
  val permNotificationsTitle: String
  val permNotificationsBody: String
  val permDeniedHint: String
  val cloudNotConfigured: String
  val aiNotConfigured: String
  val aiRateLimited: String
  val aiDataNotice: String
  val notifChannelName: String
  val notifChannelDesc: String
}

const val PRIVACY_POLICY_URL = "https://github.com/nibrascode/araba/blob/main/PRIVACY.md"

object PrivacyStringsEn : PrivacyStrings {
  override val dataSectionTitle = "Your data"
  override val deleteLocalTitle = "Delete all data on this device"
  override val deleteLocalDesc = "Removes every vehicle, record, photo, encrypted document, reminder and setting stored by Nibras Araba on this device. Cloud copies are not affected."
  override val deleteLocalBtn = "Delete local data"
  override val deleteLocalConfirmTitle = "Delete all local data?"
  override val deleteLocalConfirmBody = "This cannot be undone. Export an encrypted backup first if you want to keep your records. The app will close when deletion is finished."
  override val deleteAccountTitle = "Delete cloud account"
  override val deleteAccountDesc = "Deletes your synced vehicles and records, removes you from shared garages (garages you own are deleted), and deletes your Nibras Araba sign-in account. Data on this device is kept."
  override val deleteAccountBtn = "Delete account and cloud data"
  override val deleteAccountConfirmTitle = "Delete your account?"
  override val deleteAccountConfirmBody = "All cloud data linked to your Google sign-in will be permanently deleted. You may be asked to confirm your Google account again."
  override val deleteAccountSignInRequired = "Sign in with Google in Backup & Sync to delete a cloud account. If you never signed in, no cloud data exists."
  override val deleteAccountInProgress = "Deleting cloud data…"
  override val deleteAccountSuccess = "Your account and cloud data were deleted."
  override val deleteAccountFailed = "Account deletion failed: {msg}"
  override val policyLinkLabel = "Read the full privacy policy"
  override val cancel = "Cancel"
  override val confirmDelete = "Delete"
  override val permContinue = "Continue"
  override val permNotNow = "Not now"
  override val permMicTitle = "Microphone access"
  override val permMicBody = "Nibras Araba uses the microphone only while you record an engine sound or speak a voice command. Engine audio is analysed on this device and is not stored or uploaded. Only the text summary is sent to the AI assistant if you ask for a diagnosis."
  override val permLocationTitle = "Location access"
  override val permLocationBody = "Nibras Araba uses your location only while you record a trip, save a parking spot or use car mode. Location is stored on this device (and in your cloud backup only if you turn on sync). It is never used in the background or for ads."
  override val permBluetoothTitle = "Nearby devices (Bluetooth)"
  override val permBluetoothBody = "Bluetooth is used to connect to your OBD-II adapter and, if you enable it, to notice when your phone connects to your car so a reminder can be shown. Device names and addresses stay on this device."
  override val permNotificationsTitle = "Notifications"
  override val permNotificationsBody = "Notifications are used for maintenance, document expiry and parking-timer reminders. You can turn them off at any time."
  override val permDeniedHint = "Permission not granted. The feature stays off; you can allow it later in Android Settings › Apps › Nibras Araba › Permissions."
  override val cloudNotConfigured = "Cloud features are not configured in this build. All local features keep working."
  override val aiNotConfigured = "The AI assistant is not configured in this build."
  override val aiRateLimited = "Too many AI requests. Please wait a moment and try again."
  override val aiDataNotice = "Your question, related vehicle data and any attached photo are sent to Google Gemini (via Firebase AI Logic) to generate the answer."
  override val notifChannelName = "Nibras Araba reminders"
  override val notifChannelDesc = "Maintenance, document expiry, parking timer and car-connect reminders"
}

object PrivacyStringsAz : PrivacyStrings {
  override val dataSectionTitle = "Məlumatlarınız"
  override val deleteLocalTitle = "Bu cihazdakı bütün məlumatları sil"
  override val deleteLocalDesc = "Nibras Araba-nın bu cihazda saxladığı bütün avtomobilləri, qeydləri, şəkilləri, şifrəli sənədləri, xatırlatmaları və ayarları silir. Buluddakı nüsxələrə toxunulmur."
  override val deleteLocalBtn = "Yerli məlumatları sil"
  override val deleteLocalConfirmTitle = "Bütün yerli məlumatlar silinsin?"
  override val deleteLocalConfirmBody = "Bu əməliyyat geri qaytarılmır. Qeydlərinizi saxlamaq istəyirsinizsə, əvvəlcə şifrəli ehtiyat nüsxə çıxarın. Silmə bitəndə tətbiq bağlanacaq."
  override val deleteAccountTitle = "Bulud hesabını sil"
  override val deleteAccountDesc = "Sinxron edilmiş avtomobil və qeydlərinizi silir, sizi ortaq qarajlardan çıxarır (sahibi olduğunuz qarajlar silinir) və Nibras Araba giriş hesabınızı silir. Bu cihazdakı məlumatlar qalır."
  override val deleteAccountBtn = "Hesabı və bulud məlumatlarını sil"
  override val deleteAccountConfirmTitle = "Hesabınız silinsin?"
  override val deleteAccountConfirmBody = "Google girişinizə bağlı bütün bulud məlumatları həmişəlik silinəcək. Google hesabınızı yenidən təsdiqləməyiniz istənə bilər."
  override val deleteAccountSignInRequired = "Bulud hesabını silmək üçün Ehtiyat nüsxə və Sinxronizasiya bölməsində Google ilə daxil olun. Heç vaxt daxil olmamısınızsa, bulud məlumatınız yoxdur."
  override val deleteAccountInProgress = "Bulud məlumatları silinir…"
  override val deleteAccountSuccess = "Hesabınız və bulud məlumatlarınız silindi."
  override val deleteAccountFailed = "Hesab silinmədi: {msg}"
  override val policyLinkLabel = "Tam məxfilik siyasətini oxu"
  override val cancel = "Ləğv et"
  override val confirmDelete = "Sil"
  override val permContinue = "Davam et"
  override val permNotNow = "İndi yox"
  override val permMicTitle = "Mikrofona giriş"
  override val permMicBody = "Nibras Araba mikrofondan yalnız mühərrik səsini yazdığınız və ya səsli əmr verdiyiniz zaman istifadə edir. Mühərrik səsi bu cihazda təhlil olunur, saxlanmır və göndərilmir. Diaqnoz istəsəniz, AI köməkçiyə yalnız mətn xülasəsi göndərilir."
  override val permLocationTitle = "Məkana giriş"
  override val permLocationBody = "Nibras Araba məkanınızdan yalnız səfər yazdığınız, parkinq yerini saxladığınız və ya avtomobil rejimindən istifadə etdiyiniz zaman istifadə edir. Məkan bu cihazda saxlanır (sinxronizasiyanı açsanız, bulud nüsxənizdə də). Arxa fonda və reklam üçün heç vaxt istifadə olunmur."
  override val permBluetoothTitle = "Yaxınlıqdakı cihazlar (Bluetooth)"
  override val permBluetoothBody = "Bluetooth OBD-II adapterinə qoşulmaq və, aktiv etsəniz, telefon avtomobilə qoşulanda xatırlatma göstərmək üçün istifadə olunur. Cihaz adları və ünvanları bu cihazda qalır."
  override val permNotificationsTitle = "Bildirişlər"
  override val permNotificationsBody = "Bildirişlər texniki xidmət, sənəd müddəti və parkinq taymeri xatırlatmaları üçündür. İstənilən vaxt söndürə bilərsiniz."
  override val permDeniedHint = "İcazə verilmədi. Bu funksiya söndürülü qalır; sonra Android Ayarları › Tətbiqlər › Nibras Araba › İcazələr bölməsindən aça bilərsiniz."
  override val cloudNotConfigured = "Bu versiyada bulud funksiyaları qurulmayıb. Bütün yerli funksiyalar işləməyə davam edir."
  override val aiNotConfigured = "Bu versiyada AI köməkçi qurulmayıb."
  override val aiRateLimited = "Çox sayda AI sorğusu göndərildi. Bir az gözləyib yenidən cəhd edin."
  override val aiDataNotice = "Cavab hazırlamaq üçün sualınız, əlaqəli avtomobil məlumatları və əlavə etdiyiniz şəkil Google Gemini-yə (Firebase AI Logic vasitəsilə) göndərilir."
  override val notifChannelName = "Nibras Araba xatırlatmaları"
  override val notifChannelDesc = "Texniki xidmət, sənəd müddəti, parkinq taymeri və avtomobilə qoşulma xatırlatmaları"
}

object PrivacyStringsTr : PrivacyStrings {
  override val dataSectionTitle = "Verileriniz"
  override val deleteLocalTitle = "Bu cihazdaki tüm verileri sil"
  override val deleteLocalDesc = "Nibras Araba'nın bu cihazda sakladığı tüm araçları, kayıtları, fotoğrafları, şifreli belgeleri, hatırlatıcıları ve ayarları siler. Buluttaki kopyalar etkilenmez."
  override val deleteLocalBtn = "Yerel verileri sil"
  override val deleteLocalConfirmTitle = "Tüm yerel veriler silinsin mi?"
  override val deleteLocalConfirmBody = "Bu işlem geri alınamaz. Kayıtlarınızı saklamak istiyorsanız önce şifreli bir yedek dışa aktarın. Silme bittiğinde uygulama kapanır."
  override val deleteAccountTitle = "Bulut hesabını sil"
  override val deleteAccountDesc = "Senkronize edilmiş araç ve kayıtlarınızı siler, sizi ortak garajlardan çıkarır (sahibi olduğunuz garajlar silinir) ve Nibras Araba oturum hesabınızı siler. Bu cihazdaki veriler korunur."
  override val deleteAccountBtn = "Hesabı ve bulut verilerini sil"
  override val deleteAccountConfirmTitle = "Hesabınız silinsin mi?"
  override val deleteAccountConfirmBody = "Google oturumunuza bağlı tüm bulut verileri kalıcı olarak silinecek. Google hesabınızı yeniden onaylamanız istenebilir."
  override val deleteAccountSignInRequired = "Bulut hesabını silmek için Yedekleme ve Senkronizasyon bölümünden Google ile giriş yapın. Hiç giriş yapmadıysanız bulut veriniz yoktur."
  override val deleteAccountInProgress = "Bulut verileri siliniyor…"
  override val deleteAccountSuccess = "Hesabınız ve bulut verileriniz silindi."
  override val deleteAccountFailed = "Hesap silinemedi: {msg}"
  override val policyLinkLabel = "Gizlilik politikasının tamamını oku"
  override val cancel = "İptal"
  override val confirmDelete = "Sil"
  override val permContinue = "Devam et"
  override val permNotNow = "Şimdi değil"
  override val permMicTitle = "Mikrofon erişimi"
  override val permMicBody = "Nibras Araba mikrofonu yalnızca motor sesi kaydederken veya sesli komut verirken kullanır. Motor sesi bu cihazda analiz edilir; saklanmaz ve yüklenmez. Teşhis isterseniz AI asistanına yalnızca metin özeti gönderilir."
  override val permLocationTitle = "Konum erişimi"
  override val permLocationBody = "Nibras Araba konumunuzu yalnızca yolculuk kaydederken, park yerini kaydederken veya araç modunu kullanırken kullanır. Konum bu cihazda saklanır (senkronizasyonu açarsanız bulut yedeğinizde de). Arka planda veya reklam için asla kullanılmaz."
  override val permBluetoothTitle = "Yakındaki cihazlar (Bluetooth)"
  override val permBluetoothBody = "Bluetooth, OBD-II adaptörünüze bağlanmak ve etkinleştirirseniz telefonunuz araca bağlandığında hatırlatma göstermek için kullanılır. Cihaz adları ve adresleri bu cihazda kalır."
  override val permNotificationsTitle = "Bildirimler"
  override val permNotificationsBody = "Bildirimler bakım, belge süresi ve park zamanlayıcısı hatırlatmaları için kullanılır. İstediğiniz zaman kapatabilirsiniz."
  override val permDeniedHint = "İzin verilmedi. Özellik kapalı kalır; daha sonra Android Ayarlar › Uygulamalar › Nibras Araba › İzinler bölümünden izin verebilirsiniz."
  override val cloudNotConfigured = "Bu sürümde bulut özellikleri yapılandırılmamış. Tüm yerel özellikler çalışmaya devam eder."
  override val aiNotConfigured = "Bu sürümde AI asistanı yapılandırılmamış."
  override val aiRateLimited = "Çok fazla AI isteği gönderildi. Lütfen biraz bekleyip tekrar deneyin."
  override val aiDataNotice = "Yanıt oluşturmak için sorunuz, ilgili araç verileri ve eklediğiniz fotoğraf Google Gemini'ye (Firebase AI Logic üzerinden) gönderilir."
  override val notifChannelName = "Nibras Araba hatırlatıcıları"
  override val notifChannelDesc = "Bakım, belge süresi, park zamanlayıcısı ve araca bağlanma hatırlatıcıları"
}

object PrivacyStringsRu : PrivacyStrings {
  override val dataSectionTitle = "Ваши данные"
  override val deleteLocalTitle = "Удалить все данные на этом устройстве"
  override val deleteLocalDesc = "Удаляет все автомобили, записи, фото, зашифрованные документы, напоминания и настройки, которые Nibras Araba хранит на этом устройстве. Копии в облаке не затрагиваются."
  override val deleteLocalBtn = "Удалить локальные данные"
  override val deleteLocalConfirmTitle = "Удалить все локальные данные?"
  override val deleteLocalConfirmBody = "Это действие необратимо. Если хотите сохранить записи, сначала экспортируйте зашифрованную резервную копию. После удаления приложение закроется."
  override val deleteAccountTitle = "Удалить облачный аккаунт"
  override val deleteAccountDesc = "Удаляет синхронизированные автомобили и записи, исключает вас из общих гаражей (гаражи, которыми вы владеете, удаляются) и удаляет ваш аккаунт входа Nibras Araba. Данные на этом устройстве сохраняются."
  override val deleteAccountBtn = "Удалить аккаунт и данные в облаке"
  override val deleteAccountConfirmTitle = "Удалить аккаунт?"
  override val deleteAccountConfirmBody = "Все облачные данные, связанные с вашим входом через Google, будут удалены навсегда. Возможно, потребуется ещё раз подтвердить аккаунт Google."
  override val deleteAccountSignInRequired = "Чтобы удалить облачный аккаунт, войдите через Google в разделе «Резервная копия и синхронизация». Если вы никогда не входили, облачных данных нет."
  override val deleteAccountInProgress = "Удаление данных в облаке…"
  override val deleteAccountSuccess = "Аккаунт и данные в облаке удалены."
  override val deleteAccountFailed = "Не удалось удалить аккаунт: {msg}"
  override val policyLinkLabel = "Полная политика конфиденциальности"
  override val cancel = "Отмена"
  override val confirmDelete = "Удалить"
  override val permContinue = "Продолжить"
  override val permNotNow = "Не сейчас"
  override val permMicTitle = "Доступ к микрофону"
  override val permMicBody = "Nibras Araba использует микрофон только во время записи звука двигателя или голосовой команды. Звук двигателя анализируется на устройстве, не сохраняется и не отправляется. Если вы запросите диагностику, ИИ-ассистенту передаётся только текстовое описание."
  override val permLocationTitle = "Доступ к местоположению"
  override val permLocationBody = "Nibras Araba использует местоположение только во время записи поездки, сохранения места парковки или в режиме «В машине». Данные хранятся на устройстве (и в облачной копии, только если вы включили синхронизацию). Они никогда не используются в фоне или для рекламы."
  override val permBluetoothTitle = "Устройства поблизости (Bluetooth)"
  override val permBluetoothBody = "Bluetooth нужен для подключения к адаптеру OBD-II и, если вы включите эту функцию, для напоминания при подключении телефона к автомобилю. Имена и адреса устройств остаются на этом устройстве."
  override val permNotificationsTitle = "Уведомления"
  override val permNotificationsBody = "Уведомления используются для напоминаний о ТО, сроках документов и таймере парковки. Их можно отключить в любой момент."
  override val permDeniedHint = "Разрешение не выдано. Функция останется выключенной; вы можете включить её позже в Настройки Android › Приложения › Nibras Araba › Разрешения."
  override val cloudNotConfigured = "Облачные функции в этой сборке не настроены. Все локальные функции продолжают работать."
  override val aiNotConfigured = "ИИ-ассистент в этой сборке не настроен."
  override val aiRateLimited = "Слишком много запросов к ИИ. Подождите немного и попробуйте снова."
  override val aiDataNotice = "Для ответа ваш вопрос, связанные данные автомобиля и прикреплённое фото отправляются в Google Gemini (через Firebase AI Logic)."
  override val notifChannelName = "Напоминания Nibras Araba"
  override val notifChannelDesc = "Напоминания о ТО, сроках документов, таймере парковки и подключении к автомобилю"
}

object PrivacyStringsAr : PrivacyStrings {
  override val dataSectionTitle = "بياناتك"
  override val deleteLocalTitle = "حذف جميع البيانات على هذا الجهاز"
  override val deleteLocalDesc = "يحذف كل المركبات والسجلات والصور والمستندات المشفّرة والتذكيرات والإعدادات التي يحفظها Nibras Araba على هذا الجهاز. لا تتأثر النسخ السحابية."
  override val deleteLocalBtn = "حذف البيانات المحلية"
  override val deleteLocalConfirmTitle = "حذف جميع البيانات المحلية؟"
  override val deleteLocalConfirmBody = "لا يمكن التراجع عن هذا الإجراء. إذا أردت الاحتفاظ بسجلاتك فصدّر نسخة احتياطية مشفّرة أولاً. سيُغلق التطبيق بعد انتهاء الحذف."
  override val deleteAccountTitle = "حذف الحساب السحابي"
  override val deleteAccountDesc = "يحذف مركباتك وسجلاتك المتزامنة، ويُخرجك من المرائب المشتركة (وتُحذف المرائب التي تملكها)، ويحذف حساب تسجيل الدخول في Nibras Araba. تبقى البيانات على هذا الجهاز."
  override val deleteAccountBtn = "حذف الحساب والبيانات السحابية"
  override val deleteAccountConfirmTitle = "حذف حسابك؟"
  override val deleteAccountConfirmBody = "ستُحذف نهائياً جميع البيانات السحابية المرتبطة بتسجيل دخولك عبر Google. قد يُطلب منك تأكيد حساب Google مرة أخرى."
  override val deleteAccountSignInRequired = "لحذف الحساب السحابي سجّل الدخول عبر Google من قسم النسخ الاحتياطي والمزامنة. إذا لم تسجّل الدخول من قبل فلا توجد لديك بيانات سحابية."
  override val deleteAccountInProgress = "جارٍ حذف البيانات السحابية…"
  override val deleteAccountSuccess = "تم حذف حسابك وبياناتك السحابية."
  override val deleteAccountFailed = "تعذّر حذف الحساب: {msg}"
  override val policyLinkLabel = "اقرأ سياسة الخصوصية كاملة"
  override val cancel = "إلغاء"
  override val confirmDelete = "حذف"
  override val permContinue = "متابعة"
  override val permNotNow = "ليس الآن"
  override val permMicTitle = "الوصول إلى الميكروفون"
  override val permMicBody = "يستخدم Nibras Araba الميكروفون فقط أثناء تسجيل صوت المحرك أو نطق أمر صوتي. يُحلَّل صوت المحرك على هذا الجهاز ولا يُحفظ ولا يُرفع. إذا طلبت تشخيصاً فلا يُرسل إلى المساعد الذكي إلا ملخص نصي."
  override val permLocationTitle = "الوصول إلى الموقع"
  override val permLocationBody = "يستخدم Nibras Araba موقعك فقط أثناء تسجيل رحلة أو حفظ مكان الوقوف أو استخدام وضع القيادة. يُحفظ الموقع على هذا الجهاز (وفي نسختك السحابية فقط إذا فعّلت المزامنة). لا يُستخدم أبداً في الخلفية أو للإعلانات."
  override val permBluetoothTitle = "الأجهزة القريبة (بلوتوث)"
  override val permBluetoothBody = "يُستخدم البلوتوث للاتصال بمحوّل OBD-II، وإذا فعّلت الميزة، لملاحظة اتصال هاتفك بسيارتك وإظهار تذكير. تبقى أسماء الأجهزة وعناوينها على هذا الجهاز."
  override val permNotificationsTitle = "الإشعارات"
  override val permNotificationsBody = "تُستخدم الإشعارات لتذكيرات الصيانة وانتهاء المستندات ومؤقت الوقوف. يمكنك إيقافها في أي وقت."
  override val permDeniedHint = "لم يُمنح الإذن. ستبقى الميزة متوقفة، ويمكنك السماح بها لاحقاً من إعدادات Android › التطبيقات › Nibras Araba › الأذونات."
  override val cloudNotConfigured = "الميزات السحابية غير مهيأة في هذا الإصدار. تستمر جميع الميزات المحلية في العمل."
  override val aiNotConfigured = "المساعد الذكي غير مهيأ في هذا الإصدار."
  override val aiRateLimited = "طلبات كثيرة إلى المساعد الذكي. انتظر قليلاً ثم حاول مجدداً."
  override val aiDataNotice = "لإنشاء الإجابة يُرسل سؤالك وبيانات المركبة المتعلقة به وأي صورة ترفقها إلى Google Gemini (عبر Firebase AI Logic)."
  override val notifChannelName = "تذكيرات Nibras Araba"
  override val notifChannelDesc = "تذكيرات الصيانة وانتهاء المستندات ومؤقت الوقوف والاتصال بالسيارة"
}
