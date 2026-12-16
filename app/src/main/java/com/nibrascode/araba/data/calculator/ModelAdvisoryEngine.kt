package com.nibrascode.araba.data.calculator

import com.nibrascode.araba.core.model.AdvisoryRiskLevel
import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.core.model.DistanceUnit
import com.nibrascode.araba.core.model.FuelType
import com.nibrascode.araba.core.model.MaintenanceRecord
import com.nibrascode.araba.core.model.MaintenanceSchedule
import com.nibrascode.araba.core.model.RepairRecord
import com.nibrascode.araba.core.model.ScheduleStatus
import com.nibrascode.araba.core.model.TransmissionType
import com.nibrascode.araba.core.model.Vehicle
import com.nibrascode.araba.core.model.VehicleModelAdvisory
import com.nibrascode.araba.data.catalog.ModelReliabilityAtlas
import kotlin.math.roundToInt

/**
 * Generates localized vehicle reliability profiles, known model issues,
 * assembly-country market notes, and mileage-stage attention points
 * written natively in all supported languages (AZ, TR, RU, AR, EN).
 */
object ModelAdvisoryEngine {

  private enum class MakeFamily {
    TOYOTA_LEXUS,
    HYUNDAI_KIA_GENESIS,
    BMW_MINI,
    MERCEDES,
    VAG_GROUP, // VW, Audi, Skoda, SEAT, Porsche
    NISSAN_INFINITI,
    HONDA,
    MAZDA,
    SUBARU_MITSUBISHI_SUZUKI,
    FORD,
    GM_CHEVROLET,
    JEEP_DODGE,
    FRENCH_FIAT_OPEL,
    VOLVO_JLR,
    EV_NATIVE, // Tesla, BYD EV
    CHINESE_SUV, // Chery, Geely, Changan, Haval
    LADA,
    GENERIC,
  }

  fun analyze(
    vehicle: Vehicle,
    language: AppLanguage,
    distanceUnit: DistanceUnit = DistanceUnit.KM,
    schedules: List<MaintenanceSchedule> = emptyList(),
    repairs: List<RepairRecord> = emptyList(),
    maintenanceRecords: List<MaintenanceRecord> = emptyList(),
  ): VehicleModelAdvisory {
    val make = vehicle.manufacturer.trim().lowercase()
    val model = vehicle.model.trim().lowercase()
    val odoKm = vehicle.currentOdometerKm
    val year = vehicle.modelYear
    val family = classifyFamily(make, vehicle.fuelType)

    val now = System.currentTimeMillis()
    val overdueCount = schedules.count { s ->
      VehicleHealthCalculator.scheduleStatus(s, odoKm, now) == ScheduleStatus.OVERDUE
    }
    val riskLevel = computeRiskLevel(odoKm, year, overdueCount, repairs.size, family, vehicle.transmission)

    val (specificIssues, specificChecks) = ModelSpecificKnowledgeBase.lookup(
      makeRaw = make,
      modelRaw = model,
      year = year,
      fuel = vehicle.fuelType,
      transmission = vehicle.transmission,
      lang = language,
    )

    val (atlasIssues, atlasChecks) = ModelReliabilityAtlas.advisoryNotes(
      make = vehicle.manufacturer,
      model = vehicle.model,
      year = year,
      lang = language,
    )

    if (language !in setOf(AppLanguage.AZERBAIJANI, AppLanguage.TURKISH, AppLanguage.RUSSIAN, AppLanguage.ARABIC, AppLanguage.ENGLISH)) {
      return LocalizedAdvisoryTranslator.buildLocalizedAdvisory(
        vehicle = vehicle,
        language = language,
        distanceUnit = distanceUnit,
        riskLevel = riskLevel,
        overdueCount = overdueCount,
        repairCount = repairs.size,
        hasMaintHistory = maintenanceRecords.isNotEmpty(),
        modelSpecificIssues = specificIssues + atlasIssues,
        modelSpecificChecks = specificChecks + atlasChecks,
      )
    }

    val commonIssues = mutableListOf<String>()
    val attentionPoints = mutableListOf<String>()

    // 1. Deep Model- & Engine-Specific Risks and Checks
    commonIssues += specificIssues
    attentionPoints += specificChecks

    // 1b. Reliability atlas: generation years to avoid / recommended years and risky units
    atlasIssues.forEach { if (it !in commonIssues) commonIssues += it }
    atlasChecks.forEach { if (it !in attentionPoints) attentionPoints += it }

    // 2. Make-Family Baseline Weak Points (if slot remains or no exact override)
    if (commonIssues.size < 3) {
      commonIssues += brandModelIssues(family, make, model, year, vehicle.fuelType, vehicle.transmission, language)
    }

    // 3. Powertrain / Transmission specific known points
    transmissionAndFuelIssues(vehicle.fuelType, vehicle.transmission, language).let { (issues, checks) ->
      issues.forEach { if (it !in commonIssues) commonIssues += it }
      attentionPoints += checks
    }

    // 4. Mileage-Stage Attention Points
    attentionPoints += mileageStageAttentionPoints(odoKm, distanceUnit, vehicle.fuelType, language)

    // 5. Local Maintenance/Repair Signals (overdue schedules / repeated repairs)
    if (overdueCount > 0) {
      attentionPoints.add(0, overdueScheduleWarning(overdueCount, language))
    }
    if (repairs.size >= 3) {
      attentionPoints += repeatRepairPatternNote(repairs.size, language)
    }
    if (maintenanceRecords.isEmpty() && odoKm > 15_000) {
      attentionPoints += unloggedHistoryNote(language)
    }

    // 6. Production / Assembly Country Note
    val assemblyNote = assemblyCountryNote(vehicle.assemblyCountry, family, language)

    // 7. Mileage Stage Summary
    val mileageStageNote = mileageSummaryLine(odoKm, year, distanceUnit, language)
    val overviewNote = buildOverviewNote(vehicle, riskLevel, language)

    val oilSchedule = AutoCareOilAndAttentionCatalog.recommendForVehicle(vehicle, language)

    return VehicleModelAdvisory(
      riskLevel = riskLevel,
      overviewNote = overviewNote,
      assemblyCountryNote = assemblyNote,
      mileageStageNote = mileageStageNote,
      commonIssues = commonIssues.distinct().take(7),
      attentionPoints = attentionPoints.distinct().take(7),
      oilSchedule = oilSchedule,
    )
  }

  private fun classifyFamily(make: String, fuel: FuelType): MakeFamily = when {
    "toyota" in make || "lexus" in make || "daihatsu" in make || "perodua" in make -> MakeFamily.TOYOTA_LEXUS
    "hyundai" in make || "kia" in make || "genesis" in make || "kgm" in make || "ssangyong" in make -> MakeFamily.HYUNDAI_KIA_GENESIS
    "bmw" in make || "mini" in make || "rolls-royce" in make -> MakeFamily.BMW_MINI
    "mercedes" in make -> MakeFamily.MERCEDES
    "volkswagen" in make || make == "vw" || "audi" in make || "skoda" in make || "seat" in make || "cupra" in make || "porsche" in make || "bentley" in make || "lamborghini" in make -> MakeFamily.VAG_GROUP
    "nissan" in make || "infiniti" in make -> MakeFamily.NISSAN_INFINITI
    "honda" in make || "acura" in make -> MakeFamily.HONDA
    "mazda" in make -> MakeFamily.MAZDA
    "subaru" in make || "mitsubishi" in make || "suzuki" in make || "isuzu" in make -> MakeFamily.SUBARU_MITSUBISHI_SUZUKI
    "ford" in make || "lincoln" in make -> MakeFamily.FORD
    "chevrolet" in make || "gmc" in make || "cadillac" in make || "buick" in make || "daewoo" in make || "ravon" in make -> MakeFamily.GM_CHEVROLET
    "jeep" in make || "dodge" in make || "ram" in make || "chrysler" in make -> MakeFamily.JEEP_DODGE
    "opel" in make || "renault" in make || "dacia" in make || "peugeot" in make || "citroen" in make || "fiat" in make || "alfa" in make || "lancia" in make || "maserati" in make || "ikco" in make || "khazar" in make -> MakeFamily.FRENCH_FIAT_OPEL
    "volvo" in make || "land rover" in make || "jaguar" in make || "saab" in make || "lynk" in make -> MakeFamily.VOLVO_JLR
    "tesla" in make || "zeekr" in make || "nio" in make || "xpeng" in make || "polestar" in make || "rivian" in make || "togg" in make || "avatr" in make || "vinfast" in make || "smart" in make || ("byd" in make && fuel == FuelType.ELECTRIC) -> MakeFamily.EV_NATIVE
    "byd" in make || "chery" in make || "geely" in make || "changan" in make || "haval" in make || "jetour" in make || "exeed" in make || "tank" in make || "omoda" in make || "jaecoo" in make || "li auto" in make || "hongqi" in make || "mg" in make || "gac" in make || "voyah" in make || "leapmotor" in make || "dongfeng" in make || "baic" in make || "great wall" in make || "jac" in make || "foton" in make || "seres" in make || "proton" in make -> MakeFamily.CHINESE_SUV
    "lada" in make || "vaz" in make || "uaz" in make || "gaz" in make || "moskvich" in make || "zaz" in make -> MakeFamily.LADA
    else -> MakeFamily.GENERIC
  }

  private fun computeRiskLevel(
    odoKm: Int,
    year: Int,
    overdueCount: Int,
    repairCount: Int,
    family: MakeFamily,
    transmission: TransmissionType,
  ): AdvisoryRiskLevel {
    var score = 0
    if (odoKm >= 180_000) score += 2 else if (odoKm >= 100_000) score += 1
    if (year <= 2012) score += 2 else if (year <= 2017) score += 1
    if (overdueCount >= 2) score += 3 else if (overdueCount > 0) score += 2
    if (repairCount >= 3) score += 1
    if (family in setOf(MakeFamily.BMW_MINI, MakeFamily.VOLVO_JLR, MakeFamily.VAG_GROUP, MakeFamily.JEEP_DODGE)) score += 1
    if (transmission in setOf(TransmissionType.CVT, TransmissionType.DCT)) {
      score += 1
      if (odoKm >= 120_000) score += 1
    }
    return when {
      score >= 5 -> AdvisoryRiskLevel.HIGH
      score >= 2 -> AdvisoryRiskLevel.MODERATE
      else -> AdvisoryRiskLevel.LOW
    }
  }

  private fun buildOverviewNote(vehicle: Vehicle, risk: AdvisoryRiskLevel, lang: AppLanguage): String {
    val carLabel = "${vehicle.modelYear} ${vehicle.displayTitle}"
    return when (lang) {
      AppLanguage.AZERBAIJANI -> when (risk) {
        AdvisoryRiskLevel.LOW -> "$carLabel ümumi etibarlılıq profilinə görə sabit vəziyyətdədir. Planlı yağ və maye dəyişimi əsas qoruyucu amildir."
        AdvisoryRiskLevel.MODERATE -> "$carLabel üçün yaş, yürüş və ya konstruksiya xüsusiyyətlərinə görə önləyici yoxlamalar vacibdir."
        AdvisoryRiskLevel.HIGH -> "$carLabel yüksək diqqət tələb edən yürüş/model zonasına daxildir — soyutma, transmissiya və asqı diaqnostikası tövsiyə olunur."
      }
      AppLanguage.TURKISH -> when (risk) {
        AdvisoryRiskLevel.LOW -> "$carLabel genel güvenilirlik profiline göre dengeli durumdadır. Düzenli sıvı ve filtre bakımları yeterlidir."
        AdvisoryRiskLevel.MODERATE -> "$carLabel için kilometre, yaş ve aktarma yapısına bağlı önleyici kontroller önem kazanmaktadır."
        AdvisoryRiskLevel.HIGH -> "$carLabel yüksek dikkat gerektiren kilometre/model aralığındadır — soğutma, şanzıman ve yürüyen aksam kontrolü önerilir."
      }
      AppLanguage.RUSSIAN -> when (risk) {
        AdvisoryRiskLevel.LOW -> "$carLabel отличается стабильной надёжностью при соблюдении регламента замены масла и расходников."
        AdvisoryRiskLevel.MODERATE -> "Для $carLabel с учётом пробега и конструкции рекомендованы профилактические проверки ключевых узлов."
        AdvisoryRiskLevel.HIGH -> "$carLabel находится в зоне повышенного внимания по пробегу/возрасту — проверьте охлаждение, КПП и подвеску."
      }
      AppLanguage.ARABIC -> when (risk) {
        AdvisoryRiskLevel.LOW -> "يتمتع $carLabel بموثوقية مستقرة مع الالتزام بالصيانة الدورية وتغيير الزيوت والفلاتر في مواعيدها."
        AdvisoryRiskLevel.MODERATE -> "يحتاج $carLabel إلى فحوصات وقائية دورية تبعاً للمسافة المقطوعة وسنة الصنع ونوع الناقل."
        AdvisoryRiskLevel.HIGH -> "يدخل $carLabel ضمن نطاق المراقبة المكثفة — يُنصح بفحص نظام التبريد وناقل الحركة والتعليق بشكل دقيق."
      }
      else -> when (risk) {
        AdvisoryRiskLevel.LOW -> "$carLabel has a solid baseline reliability profile when routine fluid and filter intervals are respected."
        AdvisoryRiskLevel.MODERATE -> "$carLabel benefits from proactive inspections around mileage-sensitive and powertrain components."
        AdvisoryRiskLevel.HIGH -> "$carLabel is in a high-attention window by mileage/age or powertrain complexity — prioritize cooling, drivetrain, and suspension checks."
      }
    }
  }

  private fun brandModelIssues(
    family: MakeFamily,
    make: String,
    model: String,
    year: Int,
    fuel: FuelType,
    transmission: TransmissionType,
    lang: AppLanguage,
  ): List<String> = when (family) {
    MakeFamily.TOYOTA_LEXUS -> listOfNotNull(
      tr(
        lang,
        az = if ("prius" in model || fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "Hibrid modellərdə (Camry/RAV4/Corolla/Prius Hybrid) batareya soyutma ventilyatorunun tozlama filtrinin tutulması və inverter soyutma nasosu riski."
        else
          "VVT-i faza tənzimləyicisi (soyuq işəsalmada qısa səs), su nasosu sızması və 120.000 km sonrası yağ yığılması.",
        tr = if ("prius" in model || fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "Hibrit modellerde batarya soğutma fanı filtresi tıkanması ve inverter su pompası yorulması görülebilir."
        else
          "Soğuk çalıştırmada VVT-i dişlisi sesi, devirdaim pompası sızıntısı ve yüksek km'de yağ yakma kontrol edilmelidir.",
        ru = if ("prius" in model || fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "В гибридах Toyota/Lexus важно чистить фильтр охлаждения ВВБ и контролировать помпу инвертора."
        else
          "Треск муфты VVT-i при холодном пуске, течь водяной помпы и залегание колец на больших пробегах.",
        ar = if ("prius" in model || fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "في سيارات تويوتا/لكزس الهجينة قد ينسد فلتر مروحة تبريد البطارية أو تضعف مضخة تبريد العاكس."
        else
          "صوت ترس VVT-i عند التشغيل البارد، أو تسرب مضخة المياه، أو استهلاك الزيت بعد المسافات الطويلة.",
        en = if ("prius" in model || fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "Hybrid battery cooling fan intake clogging and inverter coolant pump wear."
        else
          "Cold-start VVT-i cam gear rattle, water pump seepage, and piston ring carbon buildup at higher mileage.",
      ),
      tr(
        lang,
        az = if ("camry" in model || "corolla" in model || "rav4" in model)
          "Sükan sütunu ara valı səs-küyü və 6/8-pilləli və ya CVT transmissiyada vaxtında yağ dəyişilmədikdə titrəmə."
        else
          "KDSS / pnevmatik asqı (Land Cruiser/Prado/LX) və ön əyləc disklərinin əyilməyə meyilliliyi.",
        tr = if ("camry" in model || "corolla" in model || "rav4" in model)
          "Direksiyon ara milinden gelen tıkırtı ve yağı geciken otomatik/CVT şanzımanlarda vuruntu riski."
        else
          "Ağır SUV modellerde (Land Cruiser/Prado/LX) KDSS sistemi ve ön fren disklerinde ısınmaya bağlı eğilme.",
        ru = if ("camry" in model || "corolla" in model || "rav4" in model)
          "Стук рулевого карданчика и толчки АКПП/CVT при несвоевременной замене трансмиссионной жидкости."
        else
          "На внедорожниках Land Cruiser/Prado/LX — закисание клапанов KDSS и коробление передних тормозных дисков.",
        ar = if ("camry" in model || "corolla" in model || "rav4" in model)
          "طقطقة عمود التوجيه وتأخر استجابة القير عند إهمال تغيير زيت القير الأوتوماتيك أو CVT."
        else
          "في فئات الدفع الرباعي (لاندكروزر/برادو/لكزس LX) يُلاحظ تآكل أقراص الفرامل الأمامية وأنظمة التعليق.",
        en = if ("camry" in model || "corolla" in model || "rav4" in model)
          "Intermediate steering shaft clunk and transmission shudder if fluid intervals are skipped."
        else
          "Heavy SUV models (Land Cruiser/Prado/LX): front brake rotor warping and KDSS/suspension bushing wear.",
      ),
    )

    MakeFamily.HYUNDAI_KIA_GENESIS -> listOf(
      tr(
        lang,
        az = "2.0/2.4 GDI və Theta-II (2011–2020 Sonata/K5/Optima/Tucson/Sportage) mühərriklərində sürətli yağ azalması, şatun yastığı (vkladış) aşınması və klapanlarda kurum.",
        tr = "GDI/Theta-II (Sonata/K5/Tucson/Sportage) motorlarda yüksek yağ tüketimi, yatak aşınması ve emme supabı kurum birikimi.",
        ru = "На моторах GDI / Theta-II (Elantra, Sonata, K5, Tucson, Sportage) возможны задиры цилиндров, проворот вкладышей и повышенный угар масла.",
        ar = "في محركات GDI وTheta-II (سوناتا/K5/توسان/سبورتاج) يُلاحظ استهلاك الزيت المبكر أو تراكم الكربون ومشاكل سبائك المحرك.",
        en = "GDI / Theta-II engines (Sonata/K5/Tucson/Sportage): oil consumption, intake valve carbon, and connecting-rod bearing wear if oil intervals exceed 7,500 km.",
      ),
      tr(
        lang,
        az = "Katalizatorun ovulub silindrlərə çəkilmə riski (1.6 / 2.0 atmosferik mühərriklərdə) vəMDPS sükan elastik muftasının dağılması (sükanda boşluq).",
        tr = "Katalitik konvertör dağılması (1.6/2.0 atmosferik) ve MDPS elektrikli direksiyon kaplin burcunun aşınmasıyla direksiyonda boşluk sesi.",
        ru = "Разрушение сотов катализатора на пробегах 80–120 тыс. км и износ эластичной муфты ЭУР (стук при повороте руля).",
        ar = "تآكل دبة التلوث (الكاتاليزر) في بعض الفئات وتلف جلدة عمود الدركسيون الكهربائي مما يسبب طقطقة عند الالتفاف.",
        en = "Catalytic converter substrate breakdown on 1.6/2.0 engines and MDPS steering coupler bushing clunk.",
      ),
    )

    MakeFamily.BMW_MINI -> listOf(
      tr(
        lang,
        az = "Klapan qapağı araqatı, yağ soyuducu gövdəsi (ölçək sızması), plastik soyutma boruları və genişlənmə çəninin çatlaması.",
        tr = "Külbütör kapak contası ve yağ kütüğü contası sızıntıları, plastik soğutma flanşları ve genleşme tankı çatlaması.",
        ru = "Течи прокладки клапанной крышки и масляного стакана, хрупкость пластиковых патрубков охлаждения и расширительного бачка.",
        ar = "تسربات غطاء البلوف ومبرد الزيت، وتلف خراطيم التبريد البلاستيكية وقربة المياه بسبب الحرارة.",
        en = "Valve cover gasket & oil filter housing oil leaks, brittle plastic cooling pipes, and coolant expansion tank cracks.",
      ),
      tr(
        lang,
        az = if (year in 2010..2017)
          "N20/N55/B48 mühərriklərdə zəncir dartıcısı, VANOS/Valvetronic aktuator xətaları və xDrive razdatka (transfer case) titrəməsi."
        else
          "B48/B58 soyutma modulu (yağ filtr korpusu plastik hissələri), VANOS solenoidləri və ZF/xDrive paylayıcı qutu yağı.",
        tr = "VANOS / Valvetronic aktüatör hataları, turbo besleme borusu (charge pipe) çatlaması ve xDrive arazi şanzımanı yağ aşınması.",
        ru = "Ошибки VANOS/Valvetronic, растяжение цепи ГРМ (на N20/N47) и подёргивания раздаточной коробки xDrive.",
        ar = "أعطال حساسات VANOS/Valvetronic وطرمبة المياه الكهربائية، واهتزازات دبل xDrive عند إهمال زيته.",
        en = "VANOS / Valvetronic actuator wear, charge-pipe cracking on turbo units, and xDrive transfer case shudder if fluid is neglected.",
      ),
    )

    MakeFamily.MERCEDES -> listOf(
      tr(
        lang,
        az = "Soyutma sisteminin termostatı və yağ soyuducu sızmaları; W205/W213 və M274/M276 mühərriklərdə balans valı/sep dartıcısı və əlavə akkumulyator xəbərdarlığı.",
        tr = "Termostat ve yağ soğutucu kaçakları, yardımcı akü uyarısı ve bazı M274/M276 motorlarda eksantrik dişlisi/zincir sesi.",
        ru = "Износ муфт распредвалов и цепи ГРМ (M271/M274/M276), течь теплообменника, отказы доп. АКБ и датчиков NOx на дизеле.",
        ar = "مشاكل حساس العمود أو الترس في بعض فئات M274/M276، وتنبيه البطارية الإضافية، وتسربات مبرد الزيت.",
        en = "Camshaft adjuster/timing tensioner wear (M271/M274/M276), oil cooler/thermostat housing leaks, and auxiliary battery faults.",
      ),
      tr(
        lang,
        az = "7G-Tronic / 9G-Tronic elektron plata sensorları, dizel modellərdə (BlueTEC/DPF) NOx sensoru/AdBlue və GLE/S-Class-da Airmatic pnevma yastıqları.",
        tr = "7G/9G-Tronic mekatronik kart sensörleri, dizellerde AdBlue/NOx sensörü ve Airmatic havalı süspansiyon körük sızıntıları.",
        ru = "Сбои платы 7G/9G-Tronic, датчики NOx/AdBlue на BlueTEC и усталость пневмобаллонов Airmatic.",
        ar = "حساسات شريحة القير 7G/9G، ونظام AdBlue/DPF في الديزل، وهبوط مساعدات الهيدروليك (Airmatic) في الفئات العليا.",
        en = "7G/9G-Tronic conductor plate speed sensors, BlueTEC NOx/AdBlue sensors, and Airmatic air-strut leaks on higher trims.",
      ),
    )

    MakeFamily.VAG_GROUP -> listOf(
      tr(
        lang,
        az = "TSI/TFSI mühərriklərdə su nasosu/termostat korpusunun sızması, PCV (karter qazı klapanı) membranı və kollektor kurumlanması.",
        tr = "TSI/TFSI motorlarda devirdaim/termostat gövdesi kaçağı, PCV karter havalandırma valfi arızası ve emme manifoldu kurum birikimi.",
        ru = "Течь пластиковой помпы/термостата TSI/TFSI, мембрана ВКГ (PCV), нагар на впуске и растяжение цепи ГРМ.",
        ar = "تسرب طرمبة المياه ومنظم الحرارة البلاستيكي في TSI/TFSI، وتلف صمام التبخير (PCV)، وتراكم الكربون.",
        en = "TSI/TFSI plastic water pump/thermostat leaks, PCV diaphragm failure, intake carbon buildup, and timing chain stretch on earlier models.",
      ),
      tr(
        lang,
        az = if (transmission == TransmissionType.DCT || "golf" in model || "passat" in model || "octavia" in model || "leon" in model || "a3" in model)
          "DSG (DQ200 quru muftalı) mexatronik kartı/akkumulyator təzyiqi itkisi və sıx tıxacda cüt muftanın qızması/aşırması."
        else
          "Haldex tam ötürücü nasosu filtri (Tiguan/Q5/Kodiaq) və pnevmatik asqı kompressoru (Touareg/Q7/Cayenne).",
        tr = if (transmission == TransmissionType.DCT || "golf" in model || "passat" in model || "octavia" in model || "leon" in model)
          "DSG (özellikle DQ200 kuru kavrama) mekatronik basınç tüpü ve yoğun trafikte kavrama titremesi."
        else
          "Haldex 4x4 pompa süzgeci tıkanması ve Touareg/Q7/Cayenne grubunda havalı süspansiyon valf bloğu.",
        ru = if (transmission == TransmissionType.DCT || "golf" in model || "passat" in model || "octavia" in model || "a3" in model)
          "DSG (особенно сухая DQ200): износ сцепления в пробках и ошибки давления мехатроника."
        else
          "Загрязнение сетки насоса Haldex (Tiguan/Kodiaq/Q5) и течи охлаждения в развале V6/V8.",
        ar = if (transmission == TransmissionType.DCT || "golf" in model || "passat" in model || "octavia" in model)
          "قير DSG: اهتزاز الكلتش الجاف في الزحام الشديد ومشاكل ضغط وحدة الميكاترونيك."
        else
          "انسداد مصفاة مضخة الدفع الرباعي Haldex ومشاكل الهيدروليك في الفئات الكبيرة.",
        en = if (transmission == TransmissionType.DCT || "golf" in model || "passat" in model || "octavia" in model)
          "DSG (especially dry-clutch DQ200) clutch shudder in stop-and-go traffic and mechatronic accumulator faults."
        else
          "Haldex AWD pump screen clogging and valley coolant/PCV leaks on larger SUVs.",
      ),
    )

    MakeFamily.NISSAN_INFINITI -> listOf(
      tr(
        lang,
        az = "JATCO CVT variator qutularında (Altima/Sentra/Rogue/X-Trail/Qashqai) istilikdə dartma, zəncir sürüşməsi və təzyiq xətaları — hər 40.000 km-də yağ + soyutma filtri dəyişilməlidir.",
        tr = "JATCO CVT şanzımanlarda aşırı ısınma sonucu çekiş düşmesi ve kayış aşınması — 40.000 km'de bir NS-2/NS-3 yağı ve karter filtresi değişimi kritiktir.",
        ru = "Вариатор JATCO CVT: перегрев в жаркую погоду и износ ремня/конусов без замены масла NS-2/NS-3 и фильтров каждые 40 тыс. км.",
        ar = "قير الجاتكو CVT (ألتيما/سنترا/إكس تريل/قشقاي) حساس للحرارة ويجب تغيير زيته وفلاتره كل 40 ألف كم.",
        en = "JATCO CVT transmissions (Altima/Sentra/Qashqai/X-Trail): thermal overheating and belt/pulley wear without 40,000 km NS-fluid & filter changes.",
      ),
      tr(
        lang,
        az = "Ön şassinin şar dayaqları/alt qol oynaqları, sükan reykasında səs və VR/VQ/QR mühərriklərdə karter araqatı/katalizator nəzarəti.",
        tr = "Ön alt salıncak burçları, direksiyon kutusu boşluğu ve QR/VQ motorlarda valf kapağı/egzoz sensörü kontrolleri.",
        ru = "Быстрый износ сайлентблоков передних рычагов/ступиц и риск разрушения катализатора.",
        ar = "تآكل جلد المقصات الأمامية وبعض حساسات الأكسجين والانبعاثات مع ارتفاع المسافة المقطوعة.",
        en = "Front lower control arm bushings/wheel bearings wear and O2/catalytic efficiency codes at higher mileage.",
      ),
    )

    MakeFamily.HONDA -> listOf(
      tr(
        lang,
        az = "1.5 Turbo Earth Dreams mühərriklərdə qısa məsafəli soyuq sürüşlərdə yağa yanacaq qarışması (oil dilution) və forsunka çirklənməsi.",
        tr = "1.5 Turbo motorlarda kısa mesafe soğuk kullanımda yağa yakıt karışması ve enjektör kirlenmesi.",
        ru = "На 1.5 Turbo при коротких зимних поездках возможно разжижение масла топливом; на 2.4 i-VTEC — износ выпускного распредвала/цепи.",
        ar = "في محركات 1.5 تيربو مع المشاوير القصيرة قد يختلط البنزين بالزيت، مع حساسية البخاخات لنوع الوقود.",
        en = "1.5T engines: fuel-in-oil dilution on short cold trips and injector fouling; 2.4L engines: VTC actuator cold rattle.",
      ),
      tr(
        lang,
        az = "Kondisioner kompressoru/kondensator sızması (Civic X) və CVT yağının hər 40–50 min km-də HCF-2 ilə yenilənməsi tələbi.",
        tr = "Klima kondansatörü kaçağı (Civic) ve CVT şanzıman yağının 40–50 bin km'de HCF-2 ile yenilenmesi.",
        ru = "Утечка фреона через радиатор/сальник компрессора кондиционера и требовательность вариатора к оригинальному маслу HCF-2.",
        ar = "ضعف رديتر أو كمبروسر المكيف في بعض الموديلات وضرورة تغيير زيت قير CVT (HCF-2) بانتظام.",
        en = "A/C condenser/compressor leaks and strict need for HCF-2 CVT fluid changes every 40,000–50,000 km.",
      ),
    )

    MakeFamily.MAZDA -> listOf(
      tr(
        lang,
        az = "Skyactiv-D (Dizel) versiyalarda kokslaşma, EGR/DPF tutulması və mühərrik yağına dizel qarışması; benzin Skyactiv-G-də isə giriş klapanı kurumu və yan güzgü qatlama mexanizmi.",
        tr = "Skyactiv-D (Dizel) motorlarda DPF tıkanması ve yağ yükselmesi; benzinli Skyactiv-G'de ise yan ayna katlama motoru ve yüksek km'de kurum.",
        ru = "Дизель Skyactiv-D склонен к прогару шайб форсунок и забивке DPF; на бензине — износ привода складывания зеркал и приводного ремня.",
        ar = "في محركات الديزل Skyactiv-D تظهر مشاكل فلتر البيئة DPF، وفي البنزين يُنصح بتنظيف الكربون وفحص طي المرايا الجانبية.",
        en = "Skyactiv-D diesel DPF/injector seal coking; Skyactiv-G petrol intake carbon buildup and power-folding side mirror gear wear.",
      ),
      tr(
        lang,
        az = "Avtomat transmissiyada (Skyactiv-Drive) zərbələrin qarşısını almaq üçün yağın tam olmayan qismən yenilənməsi (60.000 km).",
        tr = "Skyactiv-Drive otomatik şanzıman yağının 60.000 km'de yenilenmesi ve ön amortisör takozlarının kontrolü.",
        ru = "Запотевание/течь передней крышки ГРМ на пробегах свыше 100 тыс. км и износ опор передних стоек.",
        ar = "تآكل كراسي المساعدات الأمامية والحاجة لتغيير زيت القير الأوتوماتيك كل 60 ألف كم.",
        en = "Front strut mount wear, belt tensioner seepage, and 60,000 km ATF refresh on Skyactiv-Drive automatics.",
      ),
    )

    MakeFamily.SUBARU_MITSUBISHI_SUZUKI -> listOf(
      tr(
        lang,
        az = "Subaru FB/EJ mühərriklərində yağ tükənməsi və qapaq/silindr bloku araqatı sızması; Mitsubishi/Suzuki CVT-lərində isə yay aylarında radiatorun təmizlənməsi.",
        tr = "Subaru boksör motorlarda yağ eksiltme ve üst kapak contası terlemesi; Mitsubishi/Suzuki CVT şanzımanlarda soğutucu temizliği.",
        ru = "На Subaru (EJ/FB) контроль уровня масла и потение постелей распредвалов; на Mitsubishi Outlander/ASX/Suzuki — очистка радиатора CVT.",
        ar = "في سوبارو يُنصح بمراقبة نقص الزيت والوجيه، وفي ميتسوبيشي وسوزوكي الاهتمام بتبريد وزيت القير CVT.",
        en = "Boxer oil consumption/cam-carrier seepage (Subaru) and CVT fluid/cooler thermal maintenance (Outlander/ASX/Vitara).",
      ),
      tr(
        lang,
        az = "Arxa təkər podşipnikləri, qabaq əyləc supportlarının paslanaraq tutulması və asqı stabilizator rezinləri.",
        tr = "Arka teker rulmanları ve kaliper pimlerinin sıkışmasına karşı periyodik yağlama kontrolü.",
        ru = "Быстрый износ ступичных подшипников и закисание направляющих суппортов.",
        ar = "فحص رمان البلي الخلفي وتزييت مسامير الكاليبر وتبديل جلد التوازن دورياً.",
        en = "Rear hub wheel bearings, brake caliper slide-pin seizure, and sway-bar link bushings.",
      ),
    )

    MakeFamily.FORD -> listOf(
      tr(
        lang,
        az = "EcoBoost (1.0/1.5/2.0) mühərriklərdə su itkisi/silindr qapağı arası qızma riski, yaş tip dişli kəmər (1.0 EcoBoost) aşınması və yanacaq təzyiq sensorları.",
        tr = "EcoBoost motorlarda soğutma sıvısı kaybı, ıslak triger kayışı (1.0) aşınması ve yüksek basınç yakıt sensörü kontrolleri.",
        ru = "На EcoBoost критичен контроль антифриза и трещин ГБЦ/блока, износ «мокрого» ремня ГРМ (1.0) и ТНВД.",
        ar = "في محركات إيكوبوست (EcoBoost) يجب مراقبة مستوى سائل التبريد والحزام المغمور بالزيت (1.0) وحرارة التيربو.",
        en = "EcoBoost cooling system intrusion/coolant loss monitoring and wet timing belt wear (1.0L/1.5L).",
      ),
      tr(
        lang,
        az = if (year in 2011..2018 && ("focus" in model || "fiesta" in model))
          "PowerShift DPS6 quru cüt muftalı transmissiyada TCM bloku və mufta çəngəllərinin tutulması."
        else
          "6F35 / 10R80 avtomat qutularda gecikmə/zərbə, razdatka (PTU) yağı və turbo soyutma şlanqları.",
        tr = if (year in 2011..2018 && ("focus" in model || "fiesta" in model))
          "PowerShift (DPS6) kuru kavramalı şanzımanda TCM modülü ve kavrama çatalı arızaları."
        else
          "6F35/10R80 otomatik şanzıman vuruntusu, AWD PTU (arazi) yağı ve turbo hortum sızıntıları.",
        ru = if (year in 2011..2018 && ("focus" in model || "fiesta" in model))
          "Робот PowerShift DPS6: износ сцепления, сальников и ошибки модуля TCM."
        else
          "Толчки АКПП 6F35/10R80, перегрев раздатки PTU на AWD и течь помпы (на V6 3.5).",
        ar = if (year in 2011..2018 && ("focus" in model || "fiesta" in model))
          "قير PowerShift (فوكس/فييستا): مشاكل وحدة التحكم TCM وتآكل صحن الكلتش."
        else
          "تبديل زيت القير 6F35/10R80 وزيت الدبل (PTU) وفحص ليات التبريد والتيربو.",
        en = if (year in 2011..2018 && ("focus" in model || "fiesta" in model))
          "PowerShift DPS6 dry-clutch forks and TCM calibration failures."
        else
          "6F35/10R80 harsh shifts, AWD PTU fluid breakdown, and turbo coolant line seepage.",
      ),
    )

    MakeFamily.GM_CHEVROLET -> listOf(
      tr(
        lang,
        az = "Cruze/Malibu/Equinox turbo mühərriklərində plastik termostat, soyutma mayesi genişlənmə çəni, klapan qapağı və yağ soyuducu araqatlarının sızması.",
        tr = "Cruze/Malibu/Equinox turbo modellerde termostat gövdesi, genleşme kabı ve yağ soğutucu conta kaçakları.",
        ru = "На Cruze/Malibu/Tracker — течи теплообменника, термостата, крышки клапанов и сбои системы ВКГ.",
        ar = "في كروز وماليبو وتراكس: تسربات مبرد الزيت، كوع الحرارة البلاستيكي، وقربة المياه وغطاء البلوف.",
        en = "Turbo ECOTEC engines (Cruze/Malibu/Trax): thermostat housing, coolant reservoir, valve cover PCV, and oil cooler leaks.",
      ),
      tr(
        lang,
        az = "Tahoe/Yukon/Escalade (V8 AFM/DFM) modellərində hidrokompensator (lifter) səsi, 6L80/8L90 hidrotransformator və pnevma/Maqnetik amortizator xərcləri.",
        tr = "6T40 şanzıman basınç regülatörü; büyük V8 Tahoe/Yukon modellerinde ise AFM itici sesi ve 8 ileri şanzıman titremesi.",
        ru = "На Tahoe/Yukon/Escalade: износ гидрокомпенсаторов AFM/DFM, гидротрансформатора 6L80/8L90 и амортизаторов Magnetic Ride.",
        ar = "في تاهو ويوكون وإسكاليد: أصوات التكيات (AFM/DFM)، ورعشة طنجرة القير (6L80/8L90)، ومساعدات الماجنتيك.",
        en = "6T40 pressure control solenoid wear; V8 Tahoe/Yukon/Escalade AFM/DFM lifters, torque converter shudder, and suspension struts.",
      ),
    )

    MakeFamily.JEEP_DODGE -> listOf(
      tr(
        lang,
        az = "3.6 Pentastar V6 mühərriklərində yağ filtr-soyuducu korpusunun (V-hissədə) yağ/antifriz axıtması və rokker arm (klapan qolu) taqqıltısı.",
        tr = "3.6 Pentastar V6 motorlarda plastik yağ soğutucu gövdesi kaçağı ve külbütör itici (rocker arm) tıkırtısı.",
        ru = "На 3.6 Pentastar: течь пластикового теплообменника в развале блока и износ рокеров/распредвалов.",
        ar = "في محركات 3.6 بنتاستار: تسرب قاعدة فلتر ومبرد الزيت في الوسط وصوت تكايات الصمامات.",
        en = "3.6L Pentastar V6: oil cooler/filter housing leak in engine valley and rocker-arm roller needle bearing tick.",
      ),
      tr(
        lang,
        az = "TIPM / elektron qoruyucu blok nasazlıqları, mühərrik yastıqları və Wrangler/Grand Cherokee-də ön asqı boşluqları (Death Wobble qarşısını almaq üçün).",
        tr = "TIPM güç dağıtım modülü arızaları, su pompası ve ön düzen rot/burç boşlukları.",
        ru = "Сбои модуля TIPM, течи радиатора и быстрый износ ступиц и шаровых опор.",
        ar = "أعطال علبة الفيوزات الذكية TIPM وضعف كراسي المكينة ومقصات التعليق الأمامية.",
        en = "TIPM electrical relay issues, cooling fan/water pump wear, and front track-bar/ball-joint play.",
      ),
    )

    MakeFamily.FRENCH_FIAT_OPEL -> listOf(
      tr(
        lang,
        az = "Opel/Peugeot/Citroen/Renault modellərində termostat korpusu, yanacaq nasosu, 1.2 PureTech/1.4T-də dişli kəmər/termostat və dizel modellərdə (dCi/HDi/Multijet) DPF/EGR/injektor nəzarəti.",
        tr = "1.2 PureTech ıslak triger kayışı veya Opel Ecotec termostat/yağ soğutucu kaçağı; dCi/HDi/Multijet dizellerde EGR ve DPF tıkanması.",
        ru = "На PureTech/THP — износ «мокрого» ремня ГРМ и ТНВД; на Opel Ecotec — теплообменник/термостат; на dCi/HDi — форсунки и сажевый фильтр.",
        ar = "في أوبل/بيجو/رينو/فيات: فحص سير التايمنج المغمور (PureTech)، وكوع الحرارة/مبرد الزيت، وفلتر البيئة في الديزل.",
        en = "PureTech wet belt degradation, Opel Ecotec thermostat/oil cooler leaks, and dCi/HDi/Multijet EGR/DPF soot buildup.",
      ),
      tr(
        lang,
        az = "Elektrik şüşəqaldıran/mərkəzi kilid naqilləri, ön amortizator dayaqları və sükan ucluqları.",
        tr = "Ön amortisör üst takozları, rot başları ve kapı tesisatı kablo yorulması.",
        ru = "Слабые опорные подшипники стоек, шаровые опоры и жгуты проводов дверей/багажника.",
        ar = "تآكل كراسي المساعدات الأمامية، وأذرعة التوازن، وأسلاك الضفيرة في الأبواب مع التقادم.",
        en = "Front strut top mounts, tie-rod/ball-joint wear on rough roads, and door-loom wiring fatigue.",
      ),
    )

    MakeFamily.VOLVO_JLR -> listOf(
      tr(
        lang,
        az = "Volvo/Land Rover/Jaguar modellərində turbin şlanqları, plastik soyutma boruları (Ingenium/AJ V6-V8), PCV yağ ayırıcısı və yüksək elektronika həssaslığı.",
        tr = "Turbo basınç hortumları, soğutma suyu borusu sızıntıları, PCV yağ ayırıcı diyaframı ve akü/voltaj hassasiyeti.",
        ru = "На Volvo/JLR — подсосы турботракта, течи пластиковых трубок охлаждения (особенно Ingenium/AJ V8), мембрана ВКГ и капризная электрика.",
        ar = "في فولفو ولاند روفر وجاغوار: حساسية أنظمة التبريد والبلاستيك للحرارة، ليات التيربو، والاعتماد الكبير على سلامة البطارية والكهرباء.",
        en = "Turbo charge-pipe splits, plastic coolant crossover pipes (JLR/Volvo), PCV breather traps, and battery-voltage electronics sensitivity.",
      ),
      tr(
        lang,
        az = "Airmatic pnevma asqı kompressoru/balonları (Range Rover/Discovery/XC90) və tam ötürücü Haldex/arxa reduktor qulluğu.",
        tr = "Havalı süspansiyon kompresörü/körük sızıntıları ve Haldex/diferansiyel yağı bakımı.",
        ru = "Усталость пневмокомпрессора/баллонов и необходимость регулярного сервиса муфты Haldex / угловой передачи.",
        ar = "صيانة كمبروسر وبالونات الهيدروليك (Range Rover/XC90) وتغيير زيوت الدفرنس والـ Haldex بانتظام.",
        en = "Air suspension compressor/air-spring leaks and AWD Haldex / bevel-gear oil servicing.",
      ),
    )

    MakeFamily.EV_NATIVE -> listOf(
      tr(
        lang,
        az = "Ağır akkumulyator çəkisi səbəbindən ön/arxa asqı qollarında (upper control arm / bushings) və şinlərin iç tərəfində erkən aşınma.",
        tr = "Yüksek batarya ağırlığı nedeniyle ön/arka salıncak burçlarında gıcırtı ve lastik iç omuz aşınması.",
        ru = "Из-за большой массы батареи быстрее изнашиваются сайлентблоки рычагов подвески (скрип шаровых) и внутренняя часть шин.",
        ar = "بسبب وزن البطارية المرتفع قد تتآكل جلد المقصات (مع صوت صرير) والإطارات بشكل أسرع من السيارات التقليدية.",
        en = "Upper control arm ball-joint creaking/bushing wear and rapid inner-shoulder tire wear due to instant torque & curb weight.",
      ),
      tr(
        lang,
        az = "12V köməkçi batareyanın qəfil zəifləməsi, gizli qapı tutacaqları/şarj portu sensorları və istifadə edilməyən əyləc disklərinin paslanması.",
        tr = "12V yardımcı akünün beklenmedik zayıflaması, gizli kapı kolu/şarj kapağı sensörleri ve az kullanılan fren disklerinde yüzey pası.",
        ru = "Разряд вспомогательной 12В батареи, отказы выдвижных ручек/разъёма зарядки и закисание тормозных суппортов от редкого использования.",
        ar = "ضعف البطارية المساعدة 12 فولت، أعطال مقابض الأبواب المخفية، أو صداً تيل/أقراص الفرامل لقلة استخدامها بسبب الكبح المتجدد.",
        en = "12V auxiliary battery degradation, flush door-handle/charge-port actuators, and brake caliper/rotor surface corrosion from regen braking.",
      ),
    )

    MakeFamily.CHINESE_SUV -> listOf(
      tr(
        lang,
        az = "7-pilləli yaş DCT transmissiyada soyutma və ilkin təchizat yağının vaxtından tez dəyişdirilməsi vacibdir (ilk 40.000 km-də); aşağı sürətlərdə qaz reaksiyasında yüngül gecikmə ola bilər.",
        tr = "7 ileri ıslak DCT şanzımanlarda ilk 40.000 km'de yağ değişimi ve yazılım güncellemesi gecikmeleri azaltır.",
        ru = "На роботах DCT/CVT (Chery/Geely/Changan/Haval) критична ранняя замена масла (каждые 40 тыс. км) и актуальная прошивка КПП.",
        ar = "في السيارات الصينية (شانجان/جيلي/شيري/هافال/BYD) يُوصى بتغيير زيت قير DCT/CVT مبكراً كل 40 ألف كم وتحديث برمجة القير.",
        en = "Wet-DCT / CVT transmissions benefit strongly from early fluid changes (~40,000 km) and TCM firmware updates for smooth low-speed take-off.",
      ),
      tr(
        lang,
        az = "Kuzovun alt hissəsində əlavə korroziya əleyhinə örtük, multimedia/kamera kalibrlənməsi və kiçik həcmli turbo mühərrikdə (1.5T/2.0T) keyfiyyətli 95 benzin + O2/detonasiya nəzarəti.",
        tr = "Alt şasi korozyon koruması, multimedya/360 kamera kalibrasyonu ve 1.5T/2.0T turbo motorlarda kaliteli yakıt + buji kontrolü.",
        ru = "Рекомендуется дополнительный антикор днища/арок, контроль свечей и катушек на 1.5T/2.0T и чистка контактов камер 360.",
        ar = "يُوصى بفحص البواجي ونوعية البنزين (95 فأعلى للتيربو) والتأكد من إحكام عزل أسفل الهيكل وحساسات الكاميرات.",
        en = "Use recommended high-octane fuel on 1.5T/2.0T direct-injection engines, inspect spark plugs every 30k–40k km, and protect underbody seams against rust.",
      ),
    )

    MakeFamily.LADA -> listOf(
      tr(
        lang,
        az = "Qapı/alt qanad tikişlərində erkən korroziya, QRM kəmər gərgisi və su nasosunun (pompa) vaxtından əvvəl səs salması — klapanların əyilmə riskinə görə kəmər gecikdirilməməlidir.",
        tr = "Kapı altı ve çamurluk içi korozyon başlangıcı, triger gergi rulmanı ve devirdaim pompası erken aşınması.",
        ru = "Очаги коррозии порогов/арок, ранний износ ролика ГРМ и водяной помпы (риск загиба клапанов), подсосы воздуха на впуске.",
        ar = "فحص الصدأ في الأعتاب وأقواس العجلات، وتبديل سير التايمنج مع البكرة وطرمبة المياه بانتظام لتفادي انقطاع السير.",
        en = "Sill/wheel-arch rust prevention, early timing-belt tensioner & water-pump wear, and thermostat/cooling fan relay checks.",
      ),
      tr(
        lang,
        az = "Asqıda şar dayaqları (şarovoy), ön amortizator dayaq yastıqları və generator/starter naqil birləşmələrinin oksidləşməsi.",
        tr = "Ön takım rotil/salıncak burçları ve elektrik tesisatı soket oksidasyonu.",
        ru = "Стуки стоек стабилизатора, шаровых опор и окисление масс/разъёмов электропроводки.",
        ar = "تآكل جوزات وربلات المقصات الأمامية وأكسدة توصيلات الكهرباء والأرضي.",
        en = "Ball joints, stabilizer links, and electrical ground/alternator connector corrosion checks.",
      ),
    )

    MakeFamily.GENERIC -> listOf(
      tr(
        lang,
        az = "Mühərrik yağı, soyutma mayesi şlanqları, termostat və əlavə kəmər/rolik aşınması əsas profilaktika nöqtələridir.",
        tr = "Motor yağı, soğutma hortumları, termostat ve V-kayışı/gergi bilyası ana kontrol noktalarıdır.",
        ru = "Основные точки контроля: состояние масла, герметичность системы охлаждения, термостат и приводные ремни с роликами.",
        ar = "نقاط الفحص الأساسية تشمل زيت المحرك، خراطيم التبريد، منظم الحرارة (البلف)، والسيور والشدادات.",
        en = "Core reliability focus: engine oil intervals, cooling hoses/thermostat integrity, and accessory drive belt/tensioner wear.",
      ),
      tr(
        lang,
        az = "Ön şassidə stabilizator çubuqları, şar dayaqlar və əyləc mayesinin rütubət səviyyəsi yoxlanılmalıdır.",
        tr = "Ön takımda Z-rotlar, salıncak burçları ve fren hidroliğinin nem oranı düzenli kontrol edilmelidir.",
        ru = "Проверяйте стойки стабилизатора, сайлентблоки рычагов и содержание влаги в тормозной жидкости.",
        ar = "افحص مسامير التوازن وجلد المقصات ونسبة الرطوبة في زيت الفرامل بانتظام.",
        en = "Front sway-bar links, lower arm bushings, and brake fluid moisture level should be checked periodically.",
      ),
    )
  }

  private fun transmissionAndFuelIssues(
    fuel: FuelType,
    transmission: TransmissionType,
    lang: AppLanguage,
  ): Pair<List<String>, List<String>> {
    val issues = mutableListOf<String>()
    val checks = mutableListOf<String>()

    when (transmission) {
      TransmissionType.CVT -> {
        issues += tr(
          lang,
          az = "CVT variator sürət qutusunda yüksək dövrdə sürüş və ya gecikmiş yağ dəyişimi konus/zəncir aşınmasına səbəb olur.",
          tr = "CVT şanzımanda agresif kullanım ve geciken yağ değişimi kayış/kasnak yüzeyini yıpratır.",
          ru = "Вариатор (CVT) чувствителен к перегревам, пробуксовкам и несвоевременной замене жидкости.",
          ar = "ناقل الحركة CVT حساس للحرارة والقيادة العنيفة ويؤدي تأخير تغيير زيته لتآكل الجنزير والبكرات.",
          en = "CVT drivetrains are heat-sensitive; delayed fluid service accelerates belt/pulley wear.",
        )
        checks += tr(
          lang,
          az = "Hər 40.000 km-də orijinal CVT mayesi və istilikdəyişdirici (soyutma) filtrini dəyişdirin.",
          tr = "Her 40.000 km'de orijinal CVT sıvısı ve filtrelerini yenileyin; radyatörü temiz tutun.",
          ru = "Меняйте масло и фильтры CVT каждые 40 000 км и промывайте радиатор охлаждения.",
          ar = "غيّر زيت قير CVT الأصلي مع الفلتر كل 40,000 كم وتأكد من نظافة مبرد القير.",
          en = "Service CVT fluid & cooler filter every 40,000 km and keep the transmission cooler clean.",
        )
      }
      TransmissionType.DCT -> {
        issues += tr(
          lang,
          az = "İkili muftalı (DCT/DSG) qutular ağır tıxacda sürüş zamanı mufta disklərini və mexatroniki daha tez qızdırır.",
          tr = "Çift kavramalı (DCT/DSG) şanzımanlar sık dur-kalk trafikte kavrama aşınması yaşayabilir.",
          ru = "Роботизированная КПП (DCT/DSG) подвержена перегреву и износу сцепления в глухих пробках.",
          ar = "ناقل الحركة مزدوج القابض (DCT/DSG) قد يتعرض لسخونة الكلتش في الزحام المستمر.",
          en = "Dual-clutch (DCT/DSG) gearboxes experience faster clutch wear in prolonged creep/stop-and-go traffic.",
        )
        checks += tr(
          lang,
          az = "Uzun tıxacda N (neytral) istifadə etməyin, tam dayanın və hər 45.000–60.000 km-də yağ/kalibrləmə yoxladın.",
          tr = "Dur-kalk trafikte yarım gazla ilerlemekten kaçının; 45–60 bin km'de yağ ve adaptasyon yaptırın.",
          ru = "Не «ползите» на полувыжатом сцеплении в пробках и делайте адаптацию/замену масла каждые 45–60 тыс. км.",
          ar = "تجنب الزحف البطيء المستمر بدون توقف تام في الزحام، وافحص زيت وبرمجة الكلتشات كل 45–60 ألف كم.",
          en = "Avoid prolonged creeping on steep grades; inspect clutch adaptation and gearbox fluid every 45,000–60,000 km.",
        )
      }
      TransmissionType.AUTOMATIC -> {
        checks += tr(
          lang,
          az = "Klassik avtomat qutu yağını qismən olaraq hər 50.000–60.000 km-də yeniləyin (yüksək təzyiqli yuma məsləhət görülmür).",
          tr = "Tam otomatik şanzıman yağını 50–60 bin km'de bir (basınçlı yıkama olmadan) yenileyin.",
          ru = "Обновляйте масло в классической АКПП частичной заменой каждые 50 000–60 000 км.",
          ar = "احرص على تبديل زيت القير الأوتوماتيك (تغيير جزئي بدون غسيل ضغط عالٍ) كل 50–60 ألف كم.",
          en = "Refresh automatic transmission fluid via drain-and-fill every 50,000–60,000 km (avoid high-pressure flush on high mileage).",
        )
      }
      TransmissionType.MANUAL -> {
        checks += tr(
          lang,
          az = "Mexaniki qutuda mufta hidravlik mayesini və ikikütləli nazimçarx (flywheel) səsini ildə bir yoxlayın.",
          tr = "Manuel viteslerde debriyaj hidroliğini ve çift kütleli volan sesini kontrol edin.",
          ru = "Проверяйте уровень жидкости сцепления, сальники приводов и состояние двухмассового маховика.",
          ar = "افحص زيت الكلتش وصوت الحذافة ثنائية الكتلة وتبديل زيت القير العادي كل 80 ألف كم.",
          en = "Inspect clutch hydraulic fluid, slave cylinder leaks, and dual-mass flywheel vibration.",
        )
      }
      TransmissionType.SINGLE_SPEED -> Unit
    }

    when (fuel) {
      FuelType.DIESEL -> {
        issues += tr(
          lang,
          az = "Dizel mühərriklərdə yalnız şəhərdaxili qısa sürüşlər DPF (hissəcik filtri) və EGR klapanının tez tutulmasına səbəb olur.",
          tr = "Dizel araçlarda kısa şehir içi sürüşler DPF ve EGR kurum tıkanmasına yol açar.",
          ru = "На дизеле при коротких городских поездках быстро забивается сажевый фильтр (DPF) и клапан EGR.",
          ar = "في سيارات الديزل تسبب المشاوير القصيرة داخل المدينة انسداد فلتر البيئة (DPF) وبلف EGR.",
          en = "Diesel short-trip driving clogs the DPF and EGR valve with soot.",
        )
        checks += tr(
          lang,
          az = "2–3 həftədən bir 20–30 dəq stabil magistral sürüşü ilə DPF regenerasiyasına imkan yaradın; yalnız Low-SAPS (ACEA C3) yağ istifadə edin.",
          tr = "Ayda birkaç kez 20–30 dakika otoyolda sürerek DPF rejenerasyonunu tamamlayın ve DPF uyumlu (ACEA C3) yağ kullanın.",
          ru = "Периодически выезжайте на трассу для прожига DPF и заливайте только малозольное масло (ACEA C3/C4).",
          ar = "قد السيارة على الطريق السريع 20–30 دقيقة دورياً لتفعيل تنظيف DPF واستخدم زيت Low-SAPS المناسب.",
          en = "Take a 25-minute highway drive periodically to complete DPF regeneration and strictly use Low-SAPS oil.",
        )
      }
      FuelType.HYBRID, FuelType.PLUG_IN_HYBRID -> {
        checks += tr(
          lang,
          az = "Hibrid sistemin HV batareya soyutma kanalını/filtrini təmiz saxlayın və qış/yay keçidlərində inverter soyuducunu yoxladın.",
          tr = "Hibrit akü soğutma fanı kanalını tozdan arındırın ve inverter soğutma sıvısı seviyesini kontrol edin.",
          ru = "Очищайте воздухозаборник охлаждения гибридной батареи и проверяйте антифриз в контуре инвертора.",
          ar = "نظّف مجرى وفلتر مروحة تبريد البطارية الهجينة وافحص سائل تبريد الإنفيرتر دورياً.",
          en = "Keep the HV battery cooling fan filter clean and check both engine and inverter coolant reservoirs.",
        )
      }
      FuelType.ELECTRIC -> {
        checks += tr(
          lang,
          az = "Gündəlik şarjı 80%-də saxlayın (LFP akkumulyatorlar üçün həftədə 1 dəfə 100% balanslama), əyləc supportlarını isə illik yağladın.",
          tr = "Günlük şarjda %20–%80 aralığını koruyun (LFP batarya hariç) ve fren kaliper pimlerini yıllık kontrol ettirin.",
          ru = "Для продления ресурса ВВБ держите ежедневный заряд 20–80%, а тормозные суппорты смазывайте раз в год.",
          ar = "حافظ على الشحن اليومي بين 20% و80% (ما عدا بطاريات LFP) وصيانة فحمات/مسامير الفرامل سنوياً.",
          en = "Keep daily charging in the 20%–80% window (unless LFP calls for weekly 100%) and service brake slide pins yearly.",
        )
      }
      FuelType.PETROL -> Unit
    }

    return issues to checks
  }

  private fun mileageStageAttentionPoints(
    odoKm: Int,
    unit: DistanceUnit,
    fuel: FuelType,
    lang: AppLanguage,
  ): List<String> {
    val list = mutableListOf<String>()
    val labelKm = if (unit == DistanceUnit.MILES) {
      "${(odoKm * 0.621371).roundToInt()} mi"
    } else {
      "$odoKm km"
    }
    when {
      odoKm < 60_000 -> {
        list += tr(
          lang,
          az = "Erkən yürüş mərhələsi ($labelKm): mühərrik yağını 7.500–10.000 km-dən gec dəyişməyin; zəmanət və razval/balansı qoruyun.",
          tr = "Erken km dönemi ($labelKm): yağ değişimini 7.500–10.000 km'de sabit tutun, rot-balansı ihmal etmeyin.",
          ru = "Ранний пробег ($labelKm): сократите интервал замены масла до 7,5–10 тыс. км и следите за развалом-схождением.",
          ar = "مرحلة المسافة المبكرة ($labelKm): حافظ على تغيير الزيت كل 7,500–10,000 كم وفحص ميزان الأذرعة.",
          en = "Early mileage ($labelKm): lock in 7,500–10,000 km oil changes and periodic wheel alignment checks.",
        )
      }
      odoKm in 60_000..119_999 -> {
        list += tr(
          lang,
          az = "Orta yürüş mərhələsi ($labelKm): şamlar (sveça), transmissiya yağı, əyləc mayesi, antifriz və asqı rezinlərini yeniləmə vaxtıdır.",
          tr = "Orta km dönemi ($labelKm): bujiler, şanzıman yağı, fren hidroliği, antifriz ve ön takım burçlarını yenileme zamanıdır.",
          ru = "Средний пробег ($labelKm): пора проверить/заменить свечи, масло КПП, тормозную жидкость, антифриз и сайлентблоки.",
          ar = "مرحلة المسافة المتوسطة ($labelKm): حان وقت فحص/تبديل البواجي، زيت القير، زيت الفرامل، ماء الرديتر، وجلد التعليق.",
          en = "Mid-life milestone ($labelKm): prime window for spark plugs, transmission oil, brake fluid flush, coolant, and bushings.",
        )
      }
      odoKm in 120_000..199_999 -> {
        list += tr(
          lang,
          az = "Yüksək orta mərhələ ($labelKm): QRM kəməri/zənciri, su nasosu, termostat, mühərrik/karobka yastıqları və generator yoxlanmalıdır.",
          tr = "120–200 bin km bandı ($labelKm): triger seti/zincir, devirdaim pompası, termostat, motor kulakları ve şarj dinamosu kontrol edilmelidir.",
          ru = "Пробег 120–200 тыс. км ($labelKm): проверьте привод ГРМ (ремень/цепь), помпу, термостат, подушки двигателя и генератор.",
          ar = "مرحلة 120–200 ألف كم ($labelKm): افحص سير/جنزير التايمنج، طرمبة المياه، منظم الحرارة، كراسي المكينة، والدينمو.",
          en = "120k–200k km band ($labelKm): inspect timing belt/chain tension, water pump, thermostat, engine mounts, and alternator.",
        )
      }
      else -> {
        list += tr(
          lang,
          az = "200.000+ km mərhələsi ($labelKm): silindr kompressiyası, soyutma şlanqlarının sərtləşməsi, yağ sızmaları, karter/reduktor və paslanma yoxlanmalıdır.",
          tr = "200.000+ km dönemi ($labelKm): silindir kompresyonu, sertleşen soğutma hortumları, yağ kaçakları, diferansiyel ve şasi pası kontrol edilmelidir.",
          ru = "Пробег 200 000+ км ($labelKm): проверьте компрессию/эндоскопию, резиновые патрубки охлаждения, течи сальников и коррозию кузова.",
          ar = "مرحلة +200 ألف كم ($labelKm): يُنصح بفحص ضغط المحرك، خراطيم التبريد المتصلبة، تهريب الصوف، زيوت الدفرنس، والهيكل.",
          en = "200k+ km veteran stage ($labelKm): check compression/oil seals, aging coolant hoses, differential/transfer fluid, and underbody rust.",
        )
      }
    }
    if (fuel != FuelType.ELECTRIC && odoKm >= 90_000) {
      list += tr(
        lang,
        az = "Yüksək yürüşdə mühərrikin sıxılma əmsalı/katalizator və forsunka təmizliyi yanacaq sərfiyyatını 10-15% yaxşılaşdıra bilər.",
        tr = "90.000 km üzeri araçlarda enjektör, boğaz kelebeği ve oksijen sensörü kontrolü yakıt tüketimini korur.",
        ru = "После 90 000 км чистка дроссельной заслонки, форсунок и диагностика датчиков кислорода стабилизируют расход топлива.",
        ar = "بعد 90,000 كم يساعد تنظيف البوابات والبخاخات وفحص حساسات الأكسجين في الحفاظ على صرفية الوقود.",
        en = "Above 90,000 km, throttle body/injector cleaning and O2 sensor checks help prevent fuel-economy drop.",
      )
    }
    return list
  }

  private fun assemblyCountryNote(
    assemblyCountry: String,
    family: MakeFamily,
    lang: AppLanguage,
  ): String {
    val clean = assemblyCountry.trim()
    if (clean.isBlank()) {
      return tr(
        lang,
        az = "Buraxıldığı dövlət seçilməyib. Profil ayarlarından buraxılış ölkəsini (məs. Yaponiya, Almaniya, ABŞ, Koreya, Çin) əlavə etsəniz bazar spesifikası da göstəriləcək.",
        tr = "Üretim ülkesi belirtilmemiş. Araç profilinden üretim ülkesini (Japonya, Almanya, ABD, Kore, Türkiye vb.) seçerek bölgeye özel notları görebilirsiniz.",
        ru = "Страна сборки не указана. Укажите страну производства в профиле авто для учёта специфики рынка (США, Япония, Европа, Корея, Китай).",
        ar = "لم يتم تحديد بلد التجميع/الصنع. يمكنك تحديده من ملف المركبة للحصول على ملاحظات دقيقة حسب مواصفات السوق.",
        en = "Assembly country not set. Pick the production country in vehicle details for market-specific technical notes.",
      )
    }

    val countryKey = clean.lowercase()
    return when {
      "japan" in countryKey -> tr(
        lang,
        az = "Yaponiya yığımı (Japan Spec): Yüksək zavod yığım keyfiyyəti; yalnız idxaldan sonra qış/duzlu yollar üçün alt korroziya örtüyü və müvafiq region antifriz/yağ spesifikasiyası yoxlanmalıdır.",
        tr = "Japonya üretimi (Japan Spec): Montaj toleransları yüksek ve sağlamdır; ithal araçlarda alt şasi pas koruması ve yerel soğutma sıvısı derecesi kontrol edilmelidir.",
        ru = "Сборка Япония: высокая культура производства и надёжность электрики; при ввозе из морского климата проверьте днище на коррозию и плотность антифриза.",
        ar = "تجميع اليابان: جودة تصنيع عالية؛ يُنصح في السيارات المستوردة بفحص حماية أسفل الهيكل من الصدأ وملاءمة مواصفات التبريد للمناخ الحار.",
        en = "Japan-built specification: tight assembly tolerances; check underbody rustproofing and coolant freeze/boil spec for imported units.",
      )
      "germany" in countryKey || "czech" in countryKey || "slovakia" in countryKey || "hungary" in countryKey || "spain" in countryKey || "uk" in countryKey || "france" in countryKey || "italy" in countryKey || "sweden" in countryKey || "austria" in countryKey || "belgium" in countryKey || "poland" in countryKey || "portugal" in countryKey || "romania" in countryKey || "netherlands" in countryKey -> tr(
        lang,
        az = "$clean / Avropa yığımı (Euro Spec): Emissiya (Euro 5/6, DPF/OPF, AdBlue), uzun intervallı yağ proqramları və mürəkkəb elektron bloklar əsas diqqət nöqtəsidir — yağ dəyişimini 15–30 min deyil, 7.500–10.000 km-ə endirmək tövsiyə olunur.",
        tr = "$clean / Avrupa üretimi (Euro Spec): Euro 5/6 emisyon (DPF/OPF/AdBlue) ve elektronik modül hassasiyeti ön plandadır; fabrikanın uzun yağ değişim aralığını 8.000–10.000 km'ye düşürmek motor ömrünü uzatır.",
        ru = "Европейская сборка ($clean): особое внимание системам экологии (EGR/DPF/OPF/AdBlue) и термонагруженным турбомоторам; сократите «лонглайф» замену масла до 7,5–10 тыс. км.",
        ar = "تجميع أوروبي ($clean): تركيز خاص على أنظمة الانبعاثات الأوروبية (DPF/OPF/AdBlue) والحساسات الإلكترونية؛ يُفضل تقليل فترة تغيير الزيت إلى 7,500–10,000 كم.",
        en = "European-built ($clean Spec): strict Euro emissions hardware (DPF/OPF/AdBlue) and extended service coding — shorten 'LongLife' oil intervals to 7,500–10,000 km.",
      )
      "usa" in countryKey || "canada" in countryKey || "mexico" in countryKey -> tr(
        lang,
        az = "$clean (Şimali Amerika yığımı): Sərt EVAP yanacaq buxarı sistemi, GDI mühərriklərdə oktan tələbi və ABŞ/Kanada bazarından gələn avtomobillərdə soyutma/radiator və qəza tarixçəsi (Carfax/bəndərgah bərpası) yoxlanmalıdır.",
        tr = "$clean (Kuzey Amerika üretimi): EVAP buharlaşma sensörleri, mil tabanlı bakım aralıkları ve ithal araçlarda soğutma/şasi geçmişi kontrol edilmelidir.",
        ru = "Североамериканская сборка ($clean): чувствительная система улавливания паров топлива EVAP (ошибки крышки/клапана), требования к качеству топлива и проверка истории эксплуатации.",
        ar = "تجميع أمريكا الشمالية ($clean): حساسية نظام أبخرة الوقود (EVAP) في الفحص الدوري، وملاءمة نظام التبريد وراديتر المكيف لدرجات الحرارة المرتفعة.",
        en = "North American-built ($clean Spec): sensitive EVAP vapor leak diagnostics, GDI octane quality, and cooling capacity inspection for warm climates.",
      )
      "south korea" in countryKey -> tr(
        lang,
        az = "Cənubi Koreya yığımı (Korea Spec): Daxili bazardan gətirilən dizel (e-VGT) və qaz/benzin (LPI/GDI) modellərdə DPF, yanacaq nasosu, korpus nömrələri və hidravlik əyləc/asqı detalları xüsusi yoxlanmalıdır.",
        tr = "Güney Kore üretimi (Korea Spec): Özellikle ithal dizel (e-VGT) veya GDI/LPI versiyonlarda DPF doluluğu, enjektör ve ön süspansiyon burçları kontrol edilmelidir.",
        ru = "Корейская сборка: на пригнанных авто из Кореи (дизель e-VGT / бензин GDI / LPI) проверьте состояние сажевого фильтра, ТНВД и рулевую рейку.",
        ar = "تجميع كوريا الجنوبية: في الفئات المستوردة (ديزل e-VGT أو بنزين GDI) افحص نظافة فلتر الديزل وحقن الوقود وجلد الدركسيون والمقصات.",
        en = "South Korea-built (Korea Spec): inspect GDI/e-VGT injector cleanliness, DPF soot load on diesels, and steering coupling bushings.",
      )
      "turkey" in countryKey -> tr(
        lang,
        az = "Türkiyə yığımı (Oyak/Tofaş/Hyundai/Toyota/Togg TR): Yüksək kuzov dözümlülüyü və ehtiyat hissə əlçatanlığı üstünlükdür; yay istisində soyutma ventilyatoru/termostat və sıx şəhər sürüşünə görə mufta/əyləc nəzarəti əsasdır.",
        tr = "Türkiye üretimi: Yedek parça bulunabilirliği ve yerel yol uyumunda avantajlıdır; yaz sıcaklarında soğutma fanı/termostat ve şehir içi yoğun kullanımda kavrama/fren aşınması takip edilmelidir.",
        ru = "Турецкая сборка (Toyota/Renault/Hyundai/Fiat/Togg TR): хорошая доступность запчастей; при жаркой эксплуатации следите за чистотой радиаторов, термостатом и износом сцепления.",
        ar = "تجميع تركيا: ميزة توفر قطع الغيار وسهولة الصيانة؛ يُنصح بمراقبة نظام التبريد والمكيف في الأجواء الحارة وتآكل الكلتش والفرامل بالازدحام.",
        en = "Turkey-built specification: strong regional parts availability; prioritize cooling-fan/thermostat health in summer traffic and clutch/brake wear.",
      )
      "china" in countryKey -> tr(
        lang,
        az = "Çin yığımı (China Spec / OEM): Elektron sistemlər və turbo/hibrid aqreqatlar üçün proqram təminatı yenilənmələri, erkən transmissiya yağı (40 min km) və alt hissənin pasdan qorunması vacibdir.",
        tr = "Çin üretimi: Multimedya/ADAS yazılım güncelliği, turbo/DCT modellerde erken şanzıman yağı (40.000 km) ve alt şasi korozyon koruması önemlidir.",
        ru = "Китайская сборка: важны регулярные обновления ПО мультимедиа/КПП, ранняя замена масла в роботе/вариаторе (до 40 тыс. км) и антикор днища.",
        ar = "تجميع الصين: يُفضل تحديث برمجة أنظمة القيادة والقير باستمرار، وتبديل زيت القير مبكراً (40 ألف كم)، وحماية أسفل الهيكل.",
        en = "China-built specification: keep BMS/TCM software updated, refresh DCT/CVT fluid early (40k km), and maintain underbody corrosion protection.",
      )
      "russia" in countryKey || "uzbekistan" in countryKey || "ukraine" in countryKey || "azerbaijan" in countryKey || "iran" in countryKey -> tr(
        lang,
        az = "$clean yığımı (Regional / MDB Spec): Pis/boşluqlu yollara uyğunlaşdırılmış hündür klirens və sərt asqı üstünlükdür; yayda soyutma sisteminin (radiator/qapaq/rele) sazlığı və kuzov altındakı/arka tikişlərində pas əleyhinə örtük əsas diqqət nöqtəsidir.",
        tr = "$clean üretimi (Bölgesel Spec): Bozuk yol şartlarına dayanıklı süspansiyon avantajı vardır; yaz harareti için soğutma kontrolleri ve alt şasi/marşpiyel pas önlemi düzenli yapılmalıdır.",
        ru = "Сборка $clean (Региональная специфика): усиленная подвеска и клиренс для неровных дорог; ключевое внимание — антикоррозийной обработке кузова и проверке системы охлаждения перед жарой.",
        ar = "تجميع $clean: نظام تعليق مهيأ للطرق المتنوعة؛ مع التركيز على فحص الرديتر ودورة التبريد قبل الصيف وحماية أسفل الهيكل من الصدأ.",
        en = "$clean assembly (Regional Spec): reinforced suspension for rough roads, with key focus on cooling-system prep before summer and underbody seam rustproofing.",
      )
      else -> {
        val extra = if (family == MakeFamily.TOYOTA_LEXUS) "" else ""
        tr(
          lang,
          az = "$clean yığımı$extra: Bu istehsal ölkəsinə uyğun VIN/ehtiyat hissə kodlarını saxlayın, iqlimə uyğun yağ viskozluğu (məs. 5W-30/0W-20) və soyutma mayesini nəzarətdə saxlayın.",
          tr = "$clean üretimi: Parça siparişlerinde şasi numarası (VIN) ve üretim ülkesi kodunu baz alın; iklim koşullarına uygun yağ viskozitesini koruyun.",
          ru = "Сборка $clean: при подборе запчастей ориентируйтесь на VIN и рынок сбыта; поддерживайте вязкость масла и температуру закипания антифриза под местный климат.",
          ar = "تجميع $clean: اعتمد على رقم الهيكل (VIN) ومواصفة بلد الصنع عند طلب القطع، والتزم بلزوجة الزيت المناسبة للمناخ.",
          en = "$clean assembly spec: match replacement part numbers via VIN/market code and keep oil viscosity & coolant spec suited to your local climate.",
        )
      }
    }
  }

  private fun mileageSummaryLine(
    odoKm: Int,
    year: Int,
    unit: DistanceUnit,
    lang: AppLanguage,
  ): String {
    val valStr = if (unit == DistanceUnit.MILES) {
      "${(odoKm * 0.621371).roundToInt()} mi"
    } else {
      "$odoKm km"
    }
    return tr(
      lang,
      az = "Cari yürüş: $valStr ($year-ci il modeli)",
      tr = "Mevcut kilometre: $valStr ($year model)",
      ru = "Текущий пробег: $valStr ($year г.в.)",
      ar = "المسافة الحالية: $valStr (موديل $year)",
      en = "Current mileage: $valStr ($year model)",
    )
  }

  private fun overdueScheduleWarning(count: Int, lang: AppLanguage): String = tr(
    lang,
    az = "Hazırda vaxtı keçmiş $count texniki xidmət qrafiki var — ilk növbədə onları tamamlayın.",
    tr = "Şu anda süresi geçmiş $count bakım kalemi bulunuyor — öncelikli olarak bunları tamamlayın.",
    ru = "Обнаружено $count просроченных пунктов ТО — выполните их в первую очередь.",
    ar = "يوجد حالياً $count بنود صيانة متأخرة — يُرجى إنجازها أولاً لتفادي الأعطال.",
    en = "$count maintenance schedule item(s) are currently overdue — address these first.",
  )

  private fun repeatRepairPatternNote(count: Int, lang: AppLanguage): String = tr(
    lang,
    az = "Tarixçədə $count təmir qeydi mövcuddur — təkrarlanan qovşaqları usta ilə kök səbəb üzrə yoxlatın.",
    tr = "Geçmişte $count adet onarım kaydı var — tekrarlayan arızaların kök nedenini ustayla inceleyin.",
    ru = "В истории зафиксировано $count ремонтов — проверьте повторяющиеся узлы на первопричину неисправности.",
    ar = "يوجد $count سجلات إصلاح سابقة — راجع الأعطال المتكررة مع المختص لتحديد السبب الجذري.",
    en = "$count past repairs logged — review recurring systems with a workshop to catch root causes.",
  )

  private fun unloggedHistoryNote(lang: AppLanguage): String = tr(
    lang,
    az = "Bu yürüşdə hələ servis qeydi əlavə edilməyib: yağ, əyləc və transmissiya baxımını daxil edin.",
    tr = "Bu kilometrede henüz bakım kaydı girilmemiş; yağ, fren ve şanzıman geçmişini ekleyin.",
    ru = "Для этого пробега ещё не внесена история ТО — добавьте даты последней замены масла, тормозов и жидкостей.",
    ar = "لا توجد سجلات صيانة مسجلة لهذه المسافة — يُنصح بإدخال مواعيد آخر تبديل زيت وفرامل.",
    en = "No service history logged yet for this odometer reading — record baseline oil, brake, and fluid dates.",
  )

  private fun tr(
    lang: AppLanguage,
    az: String,
    tr: String,
    ru: String,
    ar: String,
    en: String,
  ): String = when (lang) {
    AppLanguage.AZERBAIJANI -> az
    AppLanguage.TURKISH -> tr
    AppLanguage.RUSSIAN -> ru
    AppLanguage.ARABIC -> ar
    else -> en
  }
}
