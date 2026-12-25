package com.nibrascode.araba.data.calculator

import com.nibrascode.araba.core.model.AppLanguage
import com.nibrascode.araba.core.model.FuelType
import com.nibrascode.araba.core.model.TransmissionType
import com.nibrascode.araba.core.model.Vehicle

object AutoCareOilAndAttentionCatalog {

  private fun note(az: String, tr: String, ru: String, ar: String, en: String) =
    AdvisoryNoteText(az = az, tr = tr, ru = ru, ar = ar, en = en)

  fun recommendForVehicle(vehicle: Vehicle, lang: AppLanguage): VehicleOilScheduleSummary {
    val mk = vehicle.manufacturer.trim().lowercase()
    val md = vehicle.model.trim().lowercase()
    val fuel = vehicle.fuelType
    val trans = vehicle.transmission

    val (engKm, engSpec) = when {
      fuel == FuelType.ELECTRIC -> guideTr(
        lang,
        az = "Mühərrik yağı tələb olunmur (100% Elektrik)",
        tr = "Motor yağı gerekmez (%100 Elektrik)",
        ru = "Моторное масло не требуется (электромобиль)",
        ar = "لا يوجد زيت محرك (سيارة كهربائية 100%)",
        en = "No engine oil required (100% BEV)",
      ) to guideTr(
        lang,
        az = "İstilik nasosu / batareya soyutma mayesi hər 80.000 km və ya 4 ildə yoxlanır",
        tr = "Batarya/inverter soğutma sıvısı 80.000 km veya 4 yılda bir kontrol edilir",
        ru = "Охлаждающая жидкость батареи/инвертора — раз в 80 тыс. км или 4 года",
        ar = "فحص سائل تبريد البطارية والعاكس كل 80 ألف كم أو 4 سنوات",
        en = "Check battery/inverter coolant every 80,000 km or 4 years",
      )

      fuel == FuelType.DIESEL -> guideTr(
        lang,
        az = "6.000 – 8.000 km (şəhər içi/DPF) • max 10.000 km",
        tr = "6.000 – 8.000 km (şehir içi/DPF) • maks 10.000 km",
        ru = "6 000 – 8 000 км (город/DPF) • макс. 10 000 км",
        ar = "6,000 – 8,000 كم (داخل المدينة/DPF) • حد أقصى 10,000 كم",
        en = "6,000 – 8,000 km (city/DPF) • max 10,000 km",
      ) to guideTr(
        lang,
        az = "5W-30 / 0W-30 ACEA C3 və ya C4 (Low-SAPS, DPF qoruyucu)",
        tr = "5W-30 / 0W-30 ACEA C3 veya C4 (Low-SAPS DPF uyumlu)",
        ru = "5W-30 / 0W-30 ACEA C3 или C4 (Low-SAPS для DPF)",
        ar = "5W-30 / 0W-30 ACEA C3 أو C4 منخفض الرماد لحماية DPF",
        en = "5W-30 / 0W-30 ACEA C3 or C4 (Low-SAPS DPF safe)",
      )

      "bmw" in mk || "mini" in mk -> guideTr(
        lang,
        az = "6.000 – 7.500 km (turbo / yüksək işləmə temperaturu)",
        tr = "6.000 – 7.500 km (turbo / yüksek çalışma sıcaklığı)",
        ru = "6 000 – 7 500 км (турбо / высокая термонагрузка)",
        ar = "6,000 – 7,500 كم (محركات التيربو والحرارة العالية)",
        en = "6,000 – 7,500 km (turbocharged / high operating temp)",
      ) to "0W-20 / 5W-30 BMW Longlife-01 / LL-04 / LL-17FE+"

      "mercedes" in mk -> guideTr(
        lang,
        az = "7.000 – 8.500 km (M274/M264 turbo) • max 10.000 km",
        tr = "7.000 – 8.500 km (turbo) • maks 10.000 km",
        ru = "7 000 – 8 500 км (турбо) • макс. 10 000 км",
        ar = "7,000 – 8,500 كم (تيربو) • بحد أقصى 10,000 كم",
        en = "7,000 – 8,500 km (turbo) • max 10,000 km",
      ) to "5W-30 / 5W-40 MB 229.5 / 229.51 / 229.52"

      "volkswagen" in mk || "audi" in mk || "skoda" in mk || "porsche" in mk || "seat" in mk -> guideTr(
        lang,
        az = "6.500 – 8.000 km (TSI/TFSI turbo & birbaşa püskürmə)",
        tr = "6.500 – 8.000 km (TSI/TFSI turbo direkt enjeksiyon)",
        ru = "6 500 – 8 000 км (TSI/TFSI прямой впрыск)",
        ar = "6,500 – 8,000 كم (محركات TSI/TFSI تيربو حقن مباشر)",
        en = "6,500 – 8,000 km (TSI/TFSI turbo GDI)",
      ) to "0W-20 / 5W-30 / 5W-40 VW 504.00 / 508.00"

      ("hyundai" in mk || "kia" in mk || "genesis" in mk) -> guideTr(
        lang,
        az = if ("k5" in md || "optima" in md || "sonata" in md || "santa" in md || "sportage" in md || "tucson" in md || "sorento" in md || "elantra" in md || "cerato" in md || "seltos" in md || "kona" in md || "palisade" in md || "telluride" in md || "creta" in md)
          "5.000 – 7.000 km (GDI/T-GDI şatun yastığı və halqa qoruması)"
        else "6.000 – 7.500 km (Gamma/Nu MPI & GDI)",
        tr = "5.000 – 7.000 km (GDI/Theta-II yatak ve segman koruması)",
        ru = "5 000 – 7 000 км (GDI/Theta-II/Gamma для защиты вкладышей, катализатора и колец)",
        ar = "5,000 – 7,000 كم (لحماية سبائك GDI/Theta-II ومنع الكربون)",
        en = "5,000 – 7,000 km (protects Hyundai/Kia GDI/Theta-II bearings & rings)",
      ) to "5W-30 / 0W-20 API SP / ILSAC GF-6A"

      "toyota" in mk || "lexus" in mk || "honda" in mk || "acura" in mk -> guideTr(
        lang,
        az = if (fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "7.500 – 9.000 km (hibrid soyuq dövr + kondensat)"
        else if ("1.5" in vehicle.engineType.lowercase() || "cr-v" in md || "civic" in md || "accord" in md)
          "6.000 – 7.500 km (turbo yanacaq qarışmasına qarşı)"
        else
          "7.500 – 10.000 km (şəhərdə 8.000 km)",
        tr = if (fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "7.500 – 9.000 km (hibrit soğuk çalışma yoğunlaşması)"
        else "7.500 – 10.000 km (şehir içi 7.500 km)",
        ru = if (fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "7 500 – 9 000 км (гибрид: частые недогревы ДВС)"
        else "7 500 – 10 000 км (в городе лучше 7 500 км)",
        ar = if (fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "7,500 – 9,000 كم (الهجين: كثرة التشغيل المتقطع)"
        else "7,500 – 10,000 كم (يفضل 7,500 كم في المدينة)",
        en = if (fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID)
          "7,500 – 9,000 km (hybrid frequent cold starts)"
        else "7,500 – 10,000 km (7,500 km in heavy city traffic)",
      ) to "0W-16 / 0W-20 / 5W-30 API SP ILSAC GF-6"

      "mazda" in mk || "subaru" in mk -> guideTr(
        lang,
        az = "6.000 – 7.500 km (Skyactiv GDI / Boxer qarışıq yanacaqdan qoruma)",
        tr = "6.000 – 7.500 km (Skyactiv direkt enjeksiyon / Boxer koruması)",
        ru = "6 000 – 7 500 км (Skyactiv GDI / Subaru Boxer: разжижение и кольца)",
        ar = "6,000 – 7,500 كم (مازدا Skyactiv / سوبارو بوكسر)",
        en = "6,000 – 7,500 km (Skyactiv GDI fuel dilution / Boxer ring protection)",
      ) to "0W-20 / 5W-30 API SP ILSAC GF-6A"

      "nissan" in mk || "infiniti" in mk -> guideTr(
        lang,
        az = "6.000 – 8.000 km (QR/VQ/VC-Turbo halqa və zəncir qoruması)",
        tr = "6.000 – 8.000 km (DIG-T / VQ zincir ve segman koruması)",
        ru = "6 000 – 8 000 км (защита цепей и колец HR/QR/VR)",
        ar = "6,000 – 8,000 كم (نيسان وإنفينيتي)",
        en = "6,000 – 8,000 km (protects HR/QR/VR chains & rings)",
      ) to "0W-20 / 5W-30 API SP / ACEA A3-B4 (VQ)"

      fuel == FuelType.HYBRID || fuel == FuelType.PLUG_IN_HYBRID -> guideTr(
        lang,
        az = "7.000 – 8.500 km (hibrid / DM-i / EREV generator yükü)",
        tr = "7.000 – 8.500 km (hibrit / PHEV kısa çalışma çevrimi)",
        ru = "7 000 – 8 500 км (гибрид / PHEV / EREV)",
        ar = "7,000 – 8,500 كم (هايبرد / PHEV)",
        en = "7,000 – 8,500 km (Hybrid / PHEV / EREV)",
      ) to "0W-20 API SP / C5"

      "chery" in mk || "geely" in mk || "changan" in mk || "haval" in mk || "exeed" in mk || "jetour" in mk || "omoda" in mk || "jaecoo" in mk || "mg" in mk -> guideTr(
        lang,
        az = "6.000 – 7.500 km (kiçik həcmli 1.5T/2.0T GDI turbo)",
        tr = "6.000 – 7.500 km (1.5T/2.0T turbo direkt enjeksiyon)",
        ru = "6 000 – 7 500 км (1.5T/2.0T турбо с прямым впрыском)",
        ar = "6,000 – 7,500 كم (تيربو 1.5T/2.0T حقن مباشر)",
        en = "6,000 – 7,500 km (1.5T/2.0T direct-injection turbo)",
      ) to "0W-20 / 5W-30 API SP / ACEA C5"

      "chevrolet" in mk || "opel" in mk || "ravon" in mk || "lada" in mk || "khazar" in mk || "ikco" in mk -> guideTr(
        lang,
        az = "6.500 – 8.000 km (Ecotec istilik yükü / 16V / Cobalt)",
        tr = "6.500 – 8.000 km (Ecotec yüksek sıcaklık / LPG uyumu)",
        ru = "6 500 – 8 000 км (термонагруженный Ecotec / ВАЗ / Cobalt)",
        ar = "6,500 – 8,000 كم (شفروليه إيكوتيك / أوبل / لادا)",
        en = "6,500 – 8,000 km (GM Ecotec thermal load / CIS engines)",
      ) to "5W-30 Dexos1 Gen3 (turbo) / 5W-40 API SN-SP (Lada/IKCO)"

      else -> guideTr(
        lang,
        az = "7.000 – 8.500 km (şəhər) • 10.000 km (magistral)",
        tr = "7.000 – 8.500 km (şehir içi) • 10.000 km (uzun yol)",
        ru = "7 000 – 8 500 км (город) • 10 000 км (трасса)",
        ar = "7,000 – 8,500 كم (المدينة) • 10,000 كم (السفر)",
        en = "7,000 – 8,500 km (city) • 10,000 km (highway)",
      ) to "5W-30 / 0W-20 / 5W-40 API SP (OEM spec)"
    }

    val (boxKm, boxSpec) = when (trans) {
      TransmissionType.CVT -> guideTr(
        lang,
        az = "Hər 40.000 km (+ soyutma kağız filtr & karter təmizliyi)",
        tr = "Her 40.000 km (+ soğutucu kağıt filtresi & karter mıknatısı)",
        ru = "Каждые 40 000 км (+ фильтр тонкой очистки и чистка магнитов)",
        ar = "كل 40,000 كم (+ تغيير فلتر المبرد وتنظيف المغناطيس)",
        en = "Every 40,000 km (+ cooler paper filter & pan magnet cleaning)",
      ) to if ("toyota" in mk || "lexus" in mk) "Toyota CVT FE / TC" else if ("honda" in mk) "Honda HCF-2" else "Nissan NS-3 / OEM CVT Fluid"

      TransmissionType.DCT -> guideTr(
        lang,
        az = "Hər 40.000 – 50.000 km (yaş cüt muftada); quru DSG DQ200: 50.000 km",
        tr = "Islak DCT: her 40.000–50.000 km • Kuru DSG: 50.000 km mekanik/hidrolik",
        ru = "Мокрый DCT/DSG: каждые 40–50 тыс. км • Сухой DQ200: 50 тыс. км",
        ar = "كل 40,000 – 50,000 كم لقير الدبل كلتش الرطب، و50 ألف كم للجاف",
        en = "Every 40,000 – 50,000 km (wet DCT); 50,000 km gear/hydraulic on dry DCT",
      ) to "OEM Wet-DCT / DSG Oil (Pentosin FFL-2 / OEM)"

      TransmissionType.SINGLE_SPEED -> guideTr(
        lang,
        az = if (fuel == FuelType.ELECTRIC || fuel == FuelType.PLUG_IN_HYBRID)
          "EV/DM-i reduktor yağı: hər 40.000 – 60.000 km"
        else "Hibrid e-CVT / reduktor yağı: hər 60.000 km",
        tr = "EV redüktör / e-CVT yağı: her 45.000 – 60.000 km",
        ru = "Масло редуктора EV / e-CVT: каждые 40 000 – 60 000 км",
        ar = "زيت الترس المخفض (EV Reducer) / e-CVT: كل 40–60 ألف كم",
        en = "EV reduction gear / e-CVT oil: every 40,000 – 60,000 km",
      ) to "Low-viscosity EV / ATF WS / BYD EHS Fluid"

      TransmissionType.MANUAL -> guideTr(
        lang,
        az = "Mexaniki qutu yağı: hər 60.000 – 80.000 km (+ mufta mayesi 2 ildən bir)",
        tr = "Manuel şanzıman yağı: 60.000 – 80.000 km (+ debriyaj hidroliği 2 yılda bir)",
        ru = "МКПП: каждые 60 000 – 80 000 км (+ тормозная жидкость в сцеплении)",
        ar = "زيت القير العادي كل 60–80 ألف كم وزيت الكلتش كل سنتين",
        en = "Manual gearbox oil every 60,000 – 80,000 km",
      ) to "75W-80 / 75W-85 API GL-4"

      TransmissionType.AUTOMATIC -> guideTr(
        lang,
        az = "Hər 50.000 – 60.000 km (qismən yenilənmə + karter süzgəci)",
        tr = "Her 50.000 – 60.000 km (kısmi değişim + süzgeç/conta)",
        ru = "Каждые 50 000 – 60 000 км (частичная замена + фильтр)",
        ar = "كل 50,000 – 60,000 كم (تغيير جزئي مع الفلتر دون ضغط جهاز)",
        en = "Every 50,000 – 60,000 km (drain-and-fill + filter/pan)",
      ) to "OEM ATF (Toyota WS / ZF Lifeguard 8 / MB 236.15-17 / SP-IV)"
    }

    val severeNote = guideTr(
      lang,
      az = "Ağır istismar qaydası: Tıxac, yayda +38°C kondisionerlə dayanma, qısa 5 km sürüşlər və tozlu yollar yağın ömrünü 25–30% azaldır.",
      tr = "Ağır şartlar uyarısı: Dur-kalk trafik, sıcak yaz iklimi ve kısa mesafe sürüşler yağ ömrünü %25–30 kısaltır.",
      ru = "Тяжёлые условия: пробки, жара, частый прогрев и короткие поездки (<10 км) сокращают ресурс масла на 25–30%.",
      ar = "تنبيه الظروف الشاقة: الازدحام، حرارة الصيف العالية، والمشاوير القصيرة تقلص عمر الزيت بنسبة 25–30%.",
      en = "Severe-duty rule: Stop-and-go traffic, summer A/C idling, and short <10 km trips cut oil life by 25–30%.",
    )

    return VehicleOilScheduleSummary(
      engineOilInterval = engKm,
      engineOilSpec = engSpec,
      gearboxOilInterval = boxKm,
      gearboxOilSpec = boxSpec,
      severeConditionNote = severeNote,
    )
  }

  fun oilChangeIntervals(): List<OilChangeGuideEntry> = listOf(
    OilChangeGuideEntry(
      id = "oil_gdi_turbo",
      title = note(
        az = "Turbo & Birbaşa Püskürməli Benzin (GDI / TSI / EcoBoost / T-GDI)",
        tr = "Turbo ve Direkt Enjeksiyonlu Benzin (GDI / TSI / EcoBoost / T-GDI)",
        ru = "Турбо-бензин и прямой впрыск (GDI / TSI / TFSI / EcoBoost / T-GDI)",
        ar = "محركات التيربو والحقن المباشر (GDI / TSI / EcoBoost / T-GDI)",
        en = "Turbo & Direct-Injection Petrol (GDI / TSI / EcoBoost / T-GDI)",
      ),
      coveredCars = note(
        az = "BMW N20/B48/B58, VW/Audi/Skoda TSI, Kia/Hyundai 1.6T/2.4 GDI, Chery/Geely/Haval 1.5T/2.0T, Mercedes M274/M264, Ford EcoBoost",
        tr = "BMW N20/B48, VW/Audi TSI, Hyundai/Kia GDI/T-GDI, Chery/Geely 1.5T, Mercedes M274, Ford EcoBoost",
        ru = "BMW N20/B48, VW/Audi TSI, Hyundai/Kia GDI/Theta-II, Chery/Geely/Haval 1.5T/2.0T, Mercedes M274, Ford EcoBoost",
        ar = "BMW N20/B48، فولكس فاجن وأودي TSI، هيونداي وكيا GDI، شيري وجيلي 1.5T، مرسيدس M274، فورد إيكوبوست",
        en = "BMW N20/B48, VW/Audi TSI, Hyundai/Kia GDI & Theta-II, Mercedes M274, Ford EcoBoost, Chery/Geely 1.5T",
      ),
      engineIntervalKm = note(
        az = "5.000 – 7.500 km (şəhər/tıxac) • max 8.000 km",
        tr = "5.000 – 7.500 km (şehir) • maks 8.000 km",
        ru = "5 000 – 7 500 км (город/пробки) • макс. 8 000 км",
        ar = "5,000 – 7,500 كم (المدينة) • حد أقصى 8,000 كم",
        en = "5,000 – 7,500 km (city) • max 8,000 km",
      ),
      gearboxIntervalKm = note(
        az = "Transmissiyadan asılı olaraq 40.000 – 60.000 km",
        tr = "Şanzıman tipine göre 40.000 – 60.000 km",
        ru = "КПП: 40 000 – 60 000 км (по типу трансмиссии)",
        ar = "القير: 40,000 – 60,000 كم حسب نوع الناقل",
        en = "Transmission: 40,000 – 60,000 km by gearbox type",
      ),
      recommendedSpec = note(
        az = "0W-20 / 5W-30 API SP, ILSAC GF-6 (LSPI qorumalı!)",
        tr = "0W-20 / 5W-30 API SP, ILSAC GF-6 (LSPI korumalı)",
        ru = "0W-20 / 5W-30 API SP / ILSAC GF-6 (защита от LSPI)",
        ar = "0W-20 / 5W-30 API SP / ILSAC GF-6 (مضاد للطرق المبكر LSPI)",
        en = "0W-20 / 5W-30 API SP, ILSAC GF-6 (LSPI protection)",
      ),
      whyItMatters = note(
        az = "10.000+ km gözlədikdə yağa benzin qarışır, turbin podşipnikində yağ yanır (kokslaşma), GDI-da halqalar yapışır və şatun yastığı (vkladış) sıradan çıxır.",
        tr = "10.000+ km beklemek yağa yakıt karışmasına, turbo milinin kurum tutmasına ve segman/yatak aşınmasına yol açar.",
        ru = "После 8 тыс. км падает вязкость из-за разжижения топливом, коксуются маслоканалы турбины, залегают кольца и проворачивает вкладыши (особенно Theta-II!).",
        ar = "تجاوز 8 آلاف كم يؤدي لترقق الزيت بالبنزين وتفحم التيربو والتصاق الشنابر وتلف السبائك.",
        en = "Exceeding 7.5–8k km causes fuel dilution, turbo bearing coking, stuck oil-control rings, and rod-bearing wear.",
      ),
    ),
    OilChangeGuideEntry(
      id = "oil_na_petrol",
      title = note(
        az = "Atmosferik Benzin Mühərriklər (MPI / Sadə İnjektor)",
        tr = "Atmosferik Benzinli Motorlar (MPI)",
        ru = "Атмосферные бензиновые двигатели (MPI)",
        ar = "محركات البنزين العادية بدون تيربو (MPI)",
        en = "Naturally Aspirated Petrol Engines (MPI)",
      ),
      coveredCars = note(
        az = "Toyota Camry 2.5/Corolla 1.6, Hyundai Accent/Elantra MPI, Kia Rio, Chevrolet Cobalt/Gentra, Lada 1.6, Nissan 1.6/2.0",
        tr = "Toyota Corolla/Camry, Hyundai Accent/Elantra MPI, Kia Rio, Opel 1.6, Fiat Egea 1.4, Renault 1.6",
        ru = "Toyota Camry/Corolla, Solaris/Rio/Elantra MPI, Cobalt/Gentra, Lada Vesta/Granta, Logan/Duster 1.6",
        ar = "تويوتا كورولا وكامري، هيونداي أكسنت وإلنترا، كيا ريو، نيسان صني، لادا",
        en = "Toyota Corolla/Camry, Hyundai Accent/Elantra MPI, Kia Rio, Chevrolet Cobalt, Lada 1.6, Nissan QR/HR",
      ),
      engineIntervalKm = note(
        az = "7.500 – 9.000 km (şəhər) • 10.000 km (tras)",
        tr = "7.500 – 9.000 km (şehir) • 10.000 km (uzun yol)",
        ru = "7 500 – 8 500 км (город) • 10 000 км (трасса)",
        ar = "7,500 – 9,000 كم (المدينة) • 10,000 كم (الطرق السريعة)",
        en = "7,500 – 9,000 km (city) • 10,000 km (highway)",
      ),
      gearboxIntervalKm = note(
        az = "Avtomat: 50–60 min km • Mexanika: 60–80 min km",
        tr = "Otomatik: 50–60 bin km • Manuel: 60–80 bin km",
        ru = "АКПП: 50–60 тыс. км • МКПП: 60–80 тыс. км",
        ar = "الأوتوماتيك: 50–60 ألف كم • العادي: 60–80 ألف كم",
        en = "Automatic: 50–60k km • Manual: 60–80k km",
      ),
      recommendedSpec = note(
        az = "0W-20 / 5W-30 / 5W-40 API SP / ACEA A3/B4",
        tr = "0W-20 / 5W-30 / 5W-40 API SP / ACEA A3/B4",
        ru = "0W-20 / 5W-30 / 5W-40 API SP / ACEA A3/B4",
        ar = "0W-20 / 5W-30 / 5W-40 حسب دليل المالك",
        en = "0W-20 / 5W-30 / 5W-40 API SP or ACEA A3/B4",
      ),
      whyItMatters = note(
        az = "Sadə mühərriklər dözümlü olsa da, 12–15 min km interval qoyulduqda yağ çamuru (şlam) yığılır, hidrokompensatorlar səslənir və VVT muftası tutulur.",
        tr = "Dayanıklı olsalar da 15.000 km gecikmeler itici sesi, VVT dişlisi aşınması ve yağ yakmaya neden olur.",
        ru = "Даже надёжные атмосферники при интервале 15 тыс. км обрастают лаком, залегают кольца и начинает стучать VVT-i / гидрокомпенсаторы.",
        ar = "رغم متانتها، التأخير إلى 15 ألف كم يسبب ترسبات وتلف التكايات واستهلاك الزيت.",
        en = "Even rugged MPI engines form sludge, varnish VVT solenoids, and stick oil rings if stretched to 15,000 km.",
      ),
    ),
    OilChangeGuideEntry(
      id = "oil_hybrid_phev",
      title = note(
        az = "Hibrid & Plug-in Hibrid / EREV (Prius, Camry Hybrid, BYD DM-i, Li Auto)",
        tr = "Hibrit ve Plug-in Hibrit (Toyota Hybrid, BYD DM-i, Honda e:HEV)",
        ru = "Гибриды / PHEV / EREV (Toyota Prius/Camry, BYD DM-i, Li Auto)",
        ar = "السيارات الهجينة والهايبرد القابل للشحن (تويوتا، BYD DM-i، لي أوتو)",
        en = "Full Hybrids, PHEVs & EREVs (Toyota Hybrid, BYD DM-i, Li Auto)",
      ),
      coveredCars = note(
        az = "Toyota Prius/Camry/RAV4/Aqua/Fielder Hybrid, Hyundai Sonata/Ioniq Hybrid, BYD Qin/Song/Destroyer DM-i, Li Auto L7/L9",
        tr = "Toyota Corolla/C-HR/RAV4 Hybrid, BYD Seal U DM-i, Honda Jazz/CR-V e:HEV, Kia Niro Hybrid",
        ru = "Toyota Prius/Camry/RAV4 Hybrid, BYD Song/Qin DM-i, Li Auto L6/L7/L9, Voyah Free, Honda e:HEV",
        ar = "تويوتا بريوس/كامري/راف4 هايبرد، BYD DM-i، هيونداي سوناتا هايبرد، لي أوتو",
        en = "Toyota Prius/Camry/RAV4 Hybrid, BYD DM-i, Li Auto L7/L9, Honda e:HEV, Kia Niro Hybrid",
      ),
      engineIntervalKm = note(
        az = "7.500 – 9.000 km (və ya ildə 1 dəfə) • EREV-də generator saatına görə 6.000–7.500 km",
        tr = "7.500 – 9.000 km (veya yılda 1 kez)",
        ru = "7 500 – 9 000 км • На EREV (Li Auto/Voyah) 6 000 – 7 500 км",
        ar = "7,500 – 9,000 كم (أو مرة سنوياً) • EREV كل 6–7.5 ألف كم",
        en = "7,500 – 9,000 km (or annual) • 6k–7.5k km on EREV generators",
      ),
      gearboxIntervalKm = note(
        az = "e-CVT / BYD EHS reduktor yağı: 45.000 – 60.000 km",
        tr = "e-CVT / BYD EHS redüktör yağı: 45.000 – 60.000 km",
        ru = "e-CVT / редуктор BYD EHS: каждые 45 000 – 60 000 км",
        ar = "زيت e-CVT / BYD EHS كل 45–60 ألف كم",
        en = "e-CVT / hybrid transaxle fluid: 45,000 – 60,000 km",
      ),
      recommendedSpec = note(
        az = "0W-16 / 0W-20 API SP (yalnız tam sintetik nazik yağ!)",
        tr = "0W-16 / 0W-20 API SP (mutlaka ince tam sentetik)",
        ru = "0W-16 / 0W-20 API SP (строго маловязкое, НЕ лейтe 5W-40!)",
        ar = "0W-16 / 0W-20 API SP (لا تستخدم لزوجة ثقيلة 5W-40 أبداً!)",
        en = "0W-16 / 0W-20 API SP (never use thick 5W-40!)",
      ),
      whyItMatters = note(
        az = "Hibrid mühərriki tez-tez sönüb-yandığı üçün tam qızmır — karterdə su kondensatı və yanacaq yığılır. Qalın 5W-40 tökmək yağ nasosunu və halqaları tez sıradan çıxarır.",
        tr = "Motor sık dur-kalk yaptığı için tam ısınmaz ve nem/yakıt birikir. Kalın 5W-40 yağ kullanmak yakıtı artırır ve motoru aşındırır.",
        ru = "ДВС часто пускается холодным — накапливается влага и бензин в масле. Густое масло 5W-40 нарушает циркуляцию при мгновенных запусках.",
        ar = "التوقف والتشغيل المتكرر يجمع الرطوبة والوقود؛ استخدام زيت ثقيل يضر بطرمبة الزيت والشنابر.",
        en = "Frequent start-stop leaves condensation & raw fuel in oil; heavy 5W-40 starves oil flow on sudden cold restarts.",
      ),
    ),
    OilChangeGuideEntry(
      id = "oil_diesel",
      title = note(
        az = "Dizel Mühərriklər (dCi / BlueHDi / CDI / TDI / CRDi / Skyactiv-D)",
        tr = "Dizel Motorlar (dCi / BlueHDi / TDI / CDI / CRDi / Multijet)",
        ru = "Дизельные моторы (1.5 dCi / 1.5 BlueHDi / TDI / CDI / Skyactiv-D)",
        ar = "محركات الديزل (dCi / BlueHDi / TDI / CDI / CRDi)",
        en = "Diesel Engines (dCi / BlueHDi / TDI / CDI / CRDi / Skyactiv-D)",
      ),
      coveredCars = note(
        az = "Mercedes Sprinter/Vito/E220d, Renault Megane/Duster 1.5 dCi, Peugeot/Citroen 1.5/1.6 HDi, Kia Sorento/Hyundai Santa Fe CRDi, VW TDI, Mazda 2.2D",
        tr = "Renault/Dacia 1.5 dCi, Peugeot/Opel 1.5 BlueHDi, Fiat 1.3 Multijet, VW TDI, Mercedes CDI, Hyundai CRDi",
        ru = "Renault 1.5 dCi, BMW N47/B47, Mercedes OM642/OM651, VW TDI, Hyundai/Kia CRDi, Mazda Skyactiv-D",
        ar = "مرسيدس CDI، رينو 1.5 dCi، هيونداي وكيا CRDi، بيجو HDi، فولكس فاجن TDI",
        en = "Renault 1.5 dCi, Peugeot 1.5 BlueHDi, Mercedes CDI, VW TDI, Hyundai/Kia CRDi, Mazda 2.2D",
      ),
      engineIntervalKm = note(
        az = "6.000 – 8.000 km (kəskin şəkildə 10.000-i keçməyin!)",
        tr = "6.000 – 8.000 km (kesinlikle 10.000'i geçmeyin)",
        ru = "6 000 – 8 000 км (Renault K9K и Skyactiv-D — строго 7 тыс.)",
        ar = "6,000 – 8,000 كم (لا تتجاوز 10 آلاف كم أبداً)",
        en = "6,000 – 8,000 km (never stretch to factory 20k–30k km!)",
      ),
      gearboxIntervalKm = note(
        az = "50.000 – 60.000 km",
        tr = "50.000 – 60.000 km",
        ru = "50 000 – 60 000 км",
        ar = "50,000 – 60,000 كم",
        en = "50,000 – 60,000 km",
      ),
      recommendedSpec = note(
        az = "5W-30 / 0W-30 ACEA C3 / C4 / C2 (mütləq Low-SAPS DPF yağı!)",
        tr = "5W-30 ACEA C3 / C4 / C2 (mutlaka DPF uyumlu Low-SAPS)",
        ru = "5W-30 ACEA C3 / C4 (RN0720 для 1.5 dCi DPF!)",
        ar = "5W-30 ACEA C3 / C4 خاص بفلاتر البيئة DPF",
        en = "5W-30 ACEA C3 / C4 (Low-SAPS for DPF survival)",
      ),
      whyItMatters = note(
        az = "DPF təmizlənməsi (regenerasiya) zamanı mühərrik yağına dizel qarışır və şupda səviyyə qalxır. 1.5 dCi (K9K)-da gecikən yağ şatun vkladışlarını fırladır.",
        tr = "DPF rejenerasyonunda yağa mazot karışır ve yağ incelir. 1.5 dCi'da geciken yağ ana/kol yataklarını bozar.",
        ru = "При прожиге DPF топливо попадает в поддон и разжижает масло. На 1.5 dCi и 2.2 Skyactiv-D это ведёт к провороту вкладышей и масляному голоданию.",
        ar = "أثناء تنظيف فلتر DPF يتسرب الديزل للزيت مما يضعفه ويتلف التيربو وسبائك المحرك.",
        en = "DPF regeneration injects diesel that dilutes sump oil, starving turbo bearings and rod bearings (1.5 dCi / 2.2D).",
      ),
    ),
    OilChangeGuideEntry(
      id = "oil_cvt",
      title = note(
        az = "Variator Sürətlər Qutusu (CVT — JATCO / Toyota / Subaru / Honda)",
        tr = "CVT Otomatik Şanzımanlar (Nissan JATCO / Toyota / Honda / Subaru)",
        ru = "Вариаторы CVT (Nissan / Infiniti / Mitsubishi / Subaru / Toyota / Chery)",
        ar = "ناقل الحركة CVT (نيسان، ميتسوبيشي، سوبارو، هوندا، تويوتا، شيري)",
        en = "CVT Transmissions (JATCO Nissan/Mitsubishi, Toyota, Honda, Subaru)",
      ),
      coveredCars = note(
        az = "Nissan Altima/Sentra/X-Trail/Qashqai/Teana/Juke, Mitsubishi Outlander/ASX, Renault Koleos, Toyota Corolla/RAV4 CVT, Subaru Forester",
        tr = "Nissan Qashqai/X-Trail/Juke, Renault Koleos/Megane CVT, Honda Civic/CR-V CVT, Toyota Corolla CVT, Chery Tiggo CVT",
        ru = "Nissan Qashqai/X-Trail/Teana/Altima, Mitsubishi Outlander/ASX, Subaru Forester/Outback, Toyota K311/K114, Chery CVT",
        ar = "نيسان ألتيما/سنترا/إكس تريل/قشقاي، ميتسوبيشي أوتلاندر، هوندا سيفيك، سوبارو",
        en = "Nissan Altima/Sentra/Rogue/Qashqai, Mitsubishi Outlander, Subaru Forester, Honda Civic CVT, Toyota K311/K114",
      ),
      engineIntervalKm = note(
        az = "Mühərrik: 7.000–8.000 km",
        tr = "Motor: 7.500–8.000 km",
        ru = "Двигатель: 7 500 км",
        ar = "المحرك: 7,500 كم",
        en = "Engine: 7,500–8,000 km",
      ),
      gearboxIntervalKm = note(
        az = "Hər 40.000 km! (Kağız soyutma filtri + karterin açılıb maqnitlərin təmizlənməsi ilə)",
        tr = "Her 40.000 km! (Kağıt soğutma filtresi + karter temizliği şart)",
        ru = "СТРОГО каждые 40 000 км! (С заменой бумажного картриджа теплообменника и чисткой магнитов)",
        ar = "كل 40,000 كم بصرامة! (مع تغيير فلتر المبرد الورقي وتنظيف المغناطيس)",
        en = "STRICTLY every 40,000 km! (+ cooler paper cartridge & pan magnets)",
      ),
      recommendedSpec = note(
        az = "Nissan NS-2 / NS-3, Honda HCF-2, Toyota CVT FE, Subaru Lineartronic CVTF",
        tr = "Orijinal Nissan NS-3, Honda HCF-2, Toyota CVT FE, Subaru CVTF",
        ru = "Только оригинал: NS-2/NS-3, HCF-2, Toyota CVTF FE, Subaru CVTF-II",
        ar = "زيت الوكالة حصراً (NS-3 أو HCF-2 أو CVT FE)",
        en = "Exact OEM CVT fluid only (NS-3 / HCF-2 / CVT FE / CVTF-II)",
      ),
      whyItMatters = note(
        az = "CVT-də polad kəmər konuslara yağ sürtünməsi ilə yapışır. 60–80 min km dəyişmədikdə metal tozları reduksiya klapanını cızır, təzyiq düşür və kəmər qırılır.",
        tr = "CVT yağı bozulduğunda metal tozu basınç valfini çizer, kayış kaçırmaya başlar ve yüksek maliyetli şanzıman arızası oluşur.",
        ru = "Продукты износа забивают соленоиды и клинят редукционный клапан масляного насоса — пробуксовка ремня убивает конусы за считанные недели.",
        ar = "تآكل المعدن يسد الصمامات ويسقط ضغط الزيت فينزلق الحزام الفولاذي ويتلف البكرات.",
        en = "Degraded CVT fluid loses friction control and metal debris scores the pump flow-control valve, causing belt slip and pulley failure.",
      ),
    ),
    OilChangeGuideEntry(
      id = "oil_dct_dsg",
      title = note(
        az = "Cüt Muftalı Robot Qutular (DSG / DCT / PowerShift)",
        tr = "Çift Kavramalı Şanzımanlar (DSG / DCT / EDC / PowerShift)",
        ru = "Роботы с двумя сцеплениями (VW DSG DQ200/250/381/500, Kia/Hyundai 7DCT, Chery/Geely 7DCT)",
        ar = "ناقل الحركة ثنائي القابض (DSG / DCT / 7DCT)",
        en = "Dual-Clutch Transmissions (VW/Audi DSG, Hyundai/Kia 7DCT, Chery/Geely 7DCT)",
      ),
      coveredCars = note(
        az = "VW/Audi/Skoda DSG, Hyundai/Kia 7DCT, Chery Tiggo 7/8/Exeed 7DCT, Geely Coolray/Tugella, Haval Jolion/F7, Renault EDC",
        tr = "VW Golf/Passat/Tiguan DSG, Hyundai/Kia DCT, Chery/Omoda 7DCT, Renault Megane EDC",
        ru = "VW Golf/Passat/Tiguan/Octavia DSG, Hyundai Tucson/Kia Seltos 7DCT, Chery/Geely/Haval 7DCT",
        ar = "فولكس فاجن/أودي DSG، هيونداي/كيا 7DCT، شيري/جيلي/هافال 7DCT",
        en = "VW/Audi/Skoda DSG (DQ200/DQ250/DQ381), Hyundai/Kia 7DCT, Chery/Geely/Haval 7DCT",
      ),
      engineIntervalKm = note(
        az = "Mühərrik: 6.500–7.500 km",
        tr = "Motor: 7.000 km",
        ru = "Двигатель: 7 000 км",
        ar = "المحرك: 7,000 كم",
        en = "Engine: 7,000 km",
      ),
      gearboxIntervalKm = note(
        az = "Yaş (Wet) DCT/DSG: 40.000 – 50.000 km • Quru DQ200 mexaniki + mexatronik yağı: 50.000 km",
        tr = "Islak DCT/DSG: 40.000 – 50.000 km • Kuru DQ200 dişli+mekatronik: 50.000 km",
        ru = "Мокрый DCT/DSG: 40 000 – 50 000 км • Сухой DQ200 (в обе части!): 50 000 км",
        ar = "النوع الرطب: 40–50 ألف كم • الجاف (الترس + الميكاترونيك): 50 ألف كم",
        en = "Wet DCT/DSG: 40k–50k km • Dry DQ200 (both gear + hydraulic): 50k km",
      ),
      recommendedSpec = note(
        az = "G 052 182 / G 055 529 DSG Dual Clutch Fluid; DQ200-də 75W GL-4 + G004000",
        tr = "Çift kavramaya özel DSG/DCT yağı (Pentosin FFL-2 / OEM VW G 052 529)",
        ru = "VW G 052 182 / G 055 529 / FFL-2; для DQ200: 75W GL-4 + G004000 (в мехатроник)",
        ar = "زيت DSG/DCT الأصلي الخاص بكل فئة",
        en = "OEM DCT fluid (VW G 052 182 / G 055 529 / Pentosin FFL-2)",
      ),
      whyItMatters = note(
        az = "Yaş DCT-də friksion tozu mexatronik solenoidlərini tutur. Quru DQ200-də isə rəsmi 'ömürlük' deyilsə də, 50 min km-də mexatronik yağını dəyişmək P17BF xətasının qarşısını alır.",
        tr = "Islak tipde balata tozu mekatroniği tıkarken, kuru DQ200'de yağ değişimi mekatronik basınç arızalarını önler.",
        ru = "Фрикционная пыль забивает соленоиды мехатроника. В сухом DQ200 замена масла в механике и гидравлике продлевает жизнь сцеплению и плате.",
        ar = "تغيير الزيت يمنع انسداد صمامات الميكاترونيك وتآكل صحن الكلتش وتفادي كود الضغط P17BF.",
        en = "Clutch friction dust clogs mechatronic solenoids; servicing both sides of dry DQ200 protects the pump accumulator.",
      ),
    ),
    OilChangeGuideEntry(
      id = "oil_torque_at",
      title = note(
        az = "Klassik Hidrotransformatorlu Avtomat (Toyota, ZF 8HP, Mercedes 7G/9G, GM)",
        tr = "Tam Otomatik Tork Konvertörlü Şanzıman (ZF 8HP, Aisin, 7G/9G-Tronic)",
        ru = "Классические гидротрансформаторные АКПП (Toyota Aisin, ZF 6HP/8HP, Mercedes 7G/9G)",
        ar = "القير الأوتوماتيك التقليدي (تويوتا Aisin، ZF 8HP، مرسيدس 7G/9G)",
        en = "Torque-Converter Automatics (Aisin, ZF 6HP/8HP, Mercedes 7G/9G, GM)",
      ),
      coveredCars = note(
        az = "Toyota Camry/Prado/LC, BMW ZF8, Mercedes 7G/9G-Tronic, Kia/Hyundai 6AT/8AT, Mazda Skyactiv-Drive, Chevrolet 6T40/6L80",
        tr = "Toyota Camry/RAV4, BMW 3/5 (ZF8), Mercedes C/E (7G/9G), Hyundai/Kia 6AT/8AT, Mazda, Ford",
        ru = "Toyota/Lexus, BMW/Audi/JLR (ZF 8HP), Mercedes 7G/9G, Hyundai/Kia 6AT/8AT, Mazda, Chevrolet",
        ar = "تويوتا/لكزس، BMW ZF8، مرسيدس 7G/9G، هيونداي/كيا 6AT/8AT، شفروليه",
        en = "Toyota/Lexus Aisin, BMW/Audi/JLR ZF 8HP, Mercedes 7G/9G, Hyundai/Kia 6AT/8AT, Mazda",
      ),
      engineIntervalKm = note(
        az = "Mühərrik: 7.000–8.500 km",
        tr = "Motor: 7.500–8.500 km",
        ru = "Двигатель: 7 500–8 500 км",
        ar = "المحرك: 7,500–8,500 كم",
        en = "Engine: 7,500–8,500 km",
      ),
      gearboxIntervalKm = note(
        az = "Hər 50.000 – 60.000 km qismən yenilənmə (150+ min km-də təzyiq aparatı ilə yumayın!)",
        tr = "Her 50.000 – 60.000 km kısmi değişim (+ karter filtresi)",
        ru = "Каждые 50 000 – 60 000 км (на ZF8 / 9G меняется пластиковый поддон-фильтр целиком!)",
        ar = "كل 50,000 – 60,000 كم (تغيير جزئي مع الكارتير والفلتر بدون ماكينة سحب)",
        en = "Every 50,000 – 60,000 km drain-and-fill (replace integrated pan/filter on ZF/MB)",
      ),
      recommendedSpec = note(
        az = "Toyota WS, ZF Lifeguard 8, MB 236.15/17, Hyundai SP-IV",
        tr = "Toyota WS, ZF Lifeguard 8, MB 236.15/236.17, ATF SP-IV",
        ru = "Toyota WS, ZF Lifeguard Fluid 8, MB 236.15 / 236.17, Hyundai SP-IV",
        ar = "Toyota WS / ZF Lifeguard 8 / MB 236.15 / SP-IV",
        en = "Toyota WS / ZF Lifeguard 8 / MB 236.15-17 / SP-IV",
      ),
      whyItMatters = note(
        az = "İstehsalçılar 'ömürlük' yazsa da, əslində zəmanət müddətini nəzərdə tutur. Çirkli ATF hidrotransformatoru (Camry XV50 titrəməsi) və solenoidləri sıradan çıxarır.",
        tr = "'Ömürlük yağ' iddiası garanti içindir; 60 bin km'de değişmeyen yağ selenoid ve tork konvertörünü titretir.",
        ru = "Маркетинг «масло на весь срок» означает до конца гарантии (100 тыс. км). Старый ATF вызывает толчки и перегрев гидротрансформатора.",
        ar = "'زيت مدى الحياة' تعني فترة الضمان فقط؛ التأخير يسبب نتعة ورعشة في الطنجرة.",
        en = "'Lifetime fill' only means the factory warranty period. Aged ATF causes lockup shudder and sticky valve-body solenoids.",
      ),
    ),
    OilChangeGuideEntry(
      id = "oil_awd_ev",
      title = note(
        az = "EV Reduktor, Tam Ötürücü (Haldex / xDrive VTG) və Differensial",
        tr = "Elektrikli Redüktör, 4x4 Arazi Şanzımanı (Haldex/xDrive) ve Diferansiyel",
        ru = "Редуктор электромобилей, полный привод (Haldex / xDrive VTG / PTU) и мосты",
        ar = "زيت محركات الكهرباء (EV Reducer) والدبل (Haldex/xDrive) والدفرنس",
        en = "EV Reduction Gear, AWD Couplings (Haldex/xDrive) & Differentials",
      ),
      coveredCars = note(
        az = "BYD EV, Tesla Model 3/Y, Zeekr, VW/Audi/Volvo Haldex, BMW xDrive, Ford AWD PTU, Prado/Land Cruiser körpüləri",
        tr = "BYD/Tesla/Togg EV redüktörü, Tiguan/Kodiaq/Volvo Haldex, BMW xDrive, 4x4 SUV diferansiyelleri",
        ru = "Tesla, BYD EV, Zeekr, VW/Skoda/Volvo (Haldex), BMW xDrive VTG, Prado/LC/Pajero мосты и раздатка",
        ar = "تيسلا وBYD الكهربائية، فولكس فاجن/فولفو Haldex، BMW xDrive، دفرنس الجيوب",
        en = "Tesla/BYD/Zeekr/EV6 drive units, VW/Volvo Haldex, BMW xDrive VTG, SUV diffs",
      ),
      engineIntervalKm = note(
        az = "EV: Mühərrik yağı yoxdur",
        tr = "EV: Motor yağı yok",
        ru = "EV: Моторного масла нет",
        ar = "الكهربائية: بدون زيت محرك",
        en = "EVs: No engine oil",
      ),
      gearboxIntervalKm = note(
        az = "Haldex + nasos toru: 30.000 km • xDrive/EV reduktor/differensial: 40.000 – 50.000 km",
        tr = "Haldex pompa süzgeci: 30–40 bin km • EV redüktör & diferansiyel: 40–50 bin km",
        ru = "Haldex + сетка: 30–40 тыс. км • Редуктор EV / раздатка / мосты: 40–50 тыс. км",
        ar = "مصفاة Haldex: 30–40 ألف كم • دفرنس وEV Reductor: 40–50 ألف كم",
        en = "Haldex + pump screen: 30–40k km • EV reducer / xDrive / diffs: 40–50k km",
      ),
      recommendedSpec = note(
        az = "75W-90 / 75W-85 GL-5 (diff), BMW DTF-1 (xDrive), BYD/Tesla EDF yağları",
        tr = "75W-90 GL-5 (dif), BMW DTF-1 (xDrive), özel EV redüktör yağı",
        ru = "75W-90 GL-5 (мосты), BMW DTF-1 (VTG), Haldex VAG G 060 175, EV EDF",
        ar = "75W-90 GL-5 للدفرنس، BMW DTF-1، زيت EV خاص",
        en = "75W-90 GL-5 (diffs), BMW DTF-1 (VTG), OEM Haldex & EV drive-unit fluid",
      ),
      whyItMatters = note(
        az = "Elektromobillərdə yüksək ani tork reduktor dişlilərində metal tozcuqları əmələ gətirir; Haldex toru tutulanda arxa təkərlər qoşulmur və nasos yanır.",
        tr = "Elektrikli redüktör yağı zamanla metal tozu toplar. Haldex süzgeci tıkanınca 4x4 devre dışı kalır ve pompa yanar.",
        ru = "Высокий крутящий момент EV насыщает масло редуктора стружкой; забитая сетка Haldex сжигает электронасос за 50–60 тыс. км.",
        ar = "العزم الفوري في الكهرباء يخلف رايشاً معدنياً، وانسداد مصفاة Haldex يحرق الطرمبة.",
        en = "Instant EV torque creates fine gear particles in the reducer oil; a clogged Haldex strainer burns out the AWD pump motor.",
      ),
    ),
  )

  fun carAttentionGuides(): List<CarAttentionGuideEntry> = listOf(
    CarAttentionGuideEntry(
      id = "attn_hyundai_kia",
      title = note(
        az = "Hyundai / Kia / Genesis (Benzin GDI, MPI & Hibrid/EV)",
        tr = "Hyundai / Kia / Genesis",
        ru = "Hyundai / Kia / Genesis",
        ar = "هيونداي / كيا / جينيسيس",
        en = "Hyundai / Kia / Genesis",
      ),
      modelsCovered = note(
        az = "Elantra, Sonata, K5/Optima, Tucson, Sportage, Santa Fe, Sorento, Accent, Rio, EV6, Ioniq 5",
        tr = "Elantra, Sonata, K5/Optima, Tucson, Sportage, Santa Fe, Sorento, i20/i30, Ioniq 5, EV6",
        ru = "Solaris/Accent, Rio, Elantra/Cerato, Sonata, K5/Optima, Tucson, Sportage, Santa Fe, Sorento, EV6",
        ar = "إلنترا، سوناتا، K5/أوبتيما، توسان، سبورتاج، سانتا في، سورينتو، أكسنت، ريو",
        en = "Elantra, Sonata, K5/Optima, Tucson, Sportage, Santa Fe, Sorento, Rio, EV6, Ioniq 5",
      ),
      criticalChecks = listOf(
        note(
          az = "1.6/2.0 atmosferiklərdə (2012–2019) katalizator keramikasının ovulub silindrləri cızma riski — 100 min km-də endoskopiya edin.",
          tr = "1.6/2.0 atmosferik modellerde katalizör dağılıp silindir çizebilir — 90–100 bin km'de endoskop kontrolü yaptırın.",
          ru = "На 1.6/2.0 (G4FG/G4NA) разрушающийся катализатор засасывает пыль в цилиндры (задиры!) — делайте эндоскопию каждые 40 тыс. км.",
          ar = "تآكل دبة التلوث في 1.6/2.0 قد يسحب غباراً للأسطوانات — افحصها بالمنظار عند 90–100 ألف كم.",
          en = "On 1.6/2.0 NA engines, inspect catalytic converter honeycomb by borescope around 90k–100k km before dust scores cylinders.",
        ),
        note(
          az = "2.0/2.4 GDI Theta-II (Sonata, K5, Sorento, Santa Fe) mühərriklərində yağ səviyyəsini hər 1.000 km-də yoxlayın və 6.000 km-də yağ dəyişin (şatun yastığı riski).",
          tr = "2.0/2.4 GDI Theta-II motorlarda yağ seviyesini her 1.000 km'de kontrol edin (kol yatağı sarması riski).",
          ru = "2.0/2.4 GDI Theta-II (Sonata, K5, Optima, Sportage): строгая замена масла раз в 5–6 тыс. км из-за риска проворота шатунных вкладышей!",
          ar = "محركات 2.0/2.4 GDI Theta-II: راقب نقص الزيت كل 1000 كم وغيره كل 5–6 آلاف كم لحماية السبائك.",
          en = "2.0/2.4L Theta-II GDI: check dipstick every 1,000 km and change oil at 5k–6k km to prevent connecting-rod bearing knock.",
        ),
        note(
          az = "Tucson/Sportage/Santa Fe AWD-də paylayıcı qutu şlislərini (splines) paslanmadan qorumaq üçün profilaktika yağlaması etdirin; Koreya K5/Sonata LPI-da qaz reduktoru membranını yoxladın.",
          tr = "AWD şaft frezeleri paslanıp sıyırabilir — 60 bin km'de yağlatın; MDPS elektrikli direksiyon kaplin burcunu kontrol edin.",
          ru = "На AWD (Tucson/Sportage/Santa Fe/Sorento) смазывайте шлицы раздатки раз в 60 тыс. км; на К5 LPI проверяйте редуктор газа и дроссель.",
          ar = "في الدفع الرباعي AWD شحّم مسننات الدبل كل 60 ألف كم وتأكد من جلدة الدركسيون MDPS.",
          en = "Grease AWD transfer-case splines every 60k km to prevent stripping; check steering MDPS rubber coupler & EV6/Ioniq ICCU recall.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: Soyuq işəsalmada mühərrik taqqıltısı, yağ səviyyəsi azlığı və endoskopiyada silindr divarlarında cızıq olub-olmadığını yoxladın.",
        tr = "Alım öncesi: Soğuk marşta vuruntu sesi, egzoz/katalizör durumu ve silindir endoskopisini mutlaka baktırın.",
        ru = "Перед покупкой: обязательна эндоскопия цилиндров, прослушка «на холодную» и проверка полного привода на подъёмнике.",
        ar = "قبل الشراء: افحص المحرك على البارد بالمنظار وتأكد من عدم وجود طقطقة أو نقص زيت.",
        en = "Pre-buy rule: Require a cold-start knock listen, cylinder borescope, and AWD engagement check.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_toyota_lexus",
      title = note(
        az = "Toyota / Lexus (Benzin, Hibrid & 4x4 SUV)",
        tr = "Toyota / Lexus",
        ru = "Toyota / Lexus",
        ar = "تويوتا / لكزس",
        en = "Toyota / Lexus",
      ),
      modelsCovered = note(
        az = "Camry, Corolla, Prius, RAV4, Aqua, C-HR, Land Cruiser/Prado, Lexus RX, ES, NX, GX, LX",
        tr = "Corolla, Camry, C-HR, RAV4, Yaris, Land Cruiser/Prado, Lexus NX/RX/ES",
        ru = "Camry, Corolla, Prius, RAV4, Highlander, Land Cruiser/Prado, Lexus RX/NX/ES/LX",
        ar = "كامري، كورولا، بريوس، راف4، لاندكروزر/برادو، لكزس RX/ES/NX/LX",
        en = "Camry, Corolla, Prius, RAV4, Highlander, Land Cruiser/Prado, Lexus RX/ES/NX/GX/LX",
      ),
      criticalChecks = listOf(
        note(
          az = "Hibridlərdə (Prius/Camry/RAV4/Aqua/ES300h): Arxa oturacaq altındakı batareya soyutma ventilyatoru filtrini hər 10–15 min km-də təmizləyin — tutulsa batareya qızıb sıradan çıxır.",
          tr = "Hibrit modellerde arka koltuk altındaki batarya soğutma fan filtresini düzenli temizleyin — tıkanırsa hibrit akü aşırı ısınır.",
          ru = "В гибридах (Prius/Camry/RAV4): регулярно чистите сетку и крыльчатку вентилятора ВВБ; на Prius 30 чистите EGR каждые 80 тыс. км (спасает прокладку ГБЦ!).",
          ar = "في الهجين نظف فلتر مروحة البطارية أسفل المقعد الخلفي؛ وفي بريوس نظف بلف EGR كل 80 ألف كم لحماية وجه الرأس.",
          en = "Clean hybrid battery cooling fan intake filters regularly; on Gen3 Prius (2010–2015) clean EGR cooler/manifold to prevent head gasket failure.",
        ),
        note(
          az = "RAV4 Hybrid (2019–2023) arxa yüksək gərginlikli kabel (Cablegate) birləşməsini korroziyaya qarşı yoxladın; Camry XV50 6AT-də hidrotransformator yağını 50 min km-də dəyişin.",
          tr = "RAV4 Hibrit (2019–2023) arka yüksek voltaj kablosu korozyonunu, Camry/Corolla şanzıman yağını 50 bin km'de bir kontrol ettirin.",
          ru = "На RAV4 Hybrid (2019–2023) осмотрите разъём заднего мотора (Cablegate); на Camry XV50/Highlander меняйте ATF WS каждые 50 тыс. км.",
          ar = "في راف4 هايبرد 2019–2023 افحص فيش الكيبل الخلفي ضد الصدأ؛ وفي كامري غير زيت WS كل 50 ألف كم.",
          en = "Inspect RAV4 Hybrid (2019–2023) rear high-voltage 'Cablegate' connector for corrosion; drain/fill ATF WS every 50k km.",
        ),
        note(
          az = "Land Cruiser / Prado / GX / LX-də KDSS hidravlik klapan qutusunu yağladın və ön əyləc/kardan qollarını şprisləyin.",
          tr = "Land Cruiser / Prado'da KDSS valf kutusunu korozyondan koruyun ve şaft mafsallarını her bakımda gresleyin.",
          ru = "На Land Cruiser / Prado / LX шприцуйте карданы каждые 10 тыс. км и обрабатывайте клапанный блок KDSS от коррозии.",
          ar = "في لاندكروزر وبرادو شحّم أعمدة الكردان في كل صيانة وافحص نظام KDSS ومساعدات الهيدروليك.",
          en = "Grease driveshaft U-joints every oil change on Land Cruiser/Prado/GX/LX and protect underbody KDSS actuator block.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: Hibrid batareya element gərginlik fərqini (Dr. Prius / Techstream ilə ≤0.2V), EGR çirklənməsini və 60–80 km/saatda qutu titrəməsini yoxlayın.",
        tr = "Alım öncesi: Hibrit batarya hücre voltaj dengesini, EGR durumunu ve şanzıman geçişlerini test edin.",
        ru = "Перед покупкой: проверьте разброс ячеек ВВБ сканером, отсутствие эмульсии/газов (Prius) и плавность блокировки АКПП.",
        ar = "قبل الشراء: افحص توازن خلايا بطارية الهجين بالكمبيوتر وثبات الحرارة ونعومة تبديل القير.",
        en = "Pre-buy rule: Scan hybrid block voltages for balance, check coolant tank pressure/EGR, and test lockup smoothness at 60–80 km/h.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_bmw_mini",
      title = note(
        az = "BMW & MINI (N20/N55/B48/B58/N47/N63)",
        tr = "BMW & MINI",
        ru = "BMW и MINI",
        ar = "BMW وميني",
        en = "BMW & MINI",
      ),
      modelsCovered = note(
        az = "3 Series (F30/G20), 5 Series (F10/G30), X3, X5, X6, MINI Cooper",
        tr = "1, 3 (F30/G20), 5 (F10/G30), X1, X3, X5, MINI Cooper",
        ru = "3 серия (F30/G20), 5 серия (F10/G30), X3, X5, X6, MINI",
        ar = "الفئة الثالثة F30/G20، الفئة الخامسة F10/G30، X3، X5، X6، ميني",
        en = "3 Series (F30/G20), 5 Series (F10/G30), X1/X3/X5/X6, MINI",
      ),
      criticalChecks = listOf(
        note(
          az = "N20/N26 (2012–2015 F30/F10): Zəncir və yağ nasosu zəncir yönləndiricilərini 100–120 min km-də mütləq dəyişin — qırılsa mühərrik kilidlənir.",
          tr = "N20 (2012–2015) motorlarda triger zincir paleti 100 bin km civarı değişmezse yağ pompası zinciri kopar ve motor sarar.",
          ru = "N20/N26 (2012–2015): замена цепей ГРМ и маслонасоса обязательна к 100–120 тыс. км до поломки пластиковых планок!",
          ar = "محركات N20 (2012–2015): تغيير طقم الجنزير وجنزير طرمبة الزيت إلزامي حول 100–120 ألف كم.",
          en = "2012–2015 N20/N26: preemptively replace timing & oil-pump chain guides by 100k–120k km before plastic guides snap.",
        ),
        note(
          az = "B48/B58/N55-də plastik yağ filtr korpusu (OFHG) sızması alternator/V-kəmər üzərinə yağ tökə bilər — qopan kəmər qabaq salnikdən mühərrikə sorulur!",
          tr = "Yağ kütüğü (OFHG) kaçağı V-kayışına yağ damlatırsa kayış kopup krank keçesinden motor içine sarılır!",
          ru = "Критично! Течь масляного стакана (OFHG) на N55/B48/B58 разъедает приводной ремень — при обрыве его затягивает под передний сальник прямо в поддон!",
          ar = "خطير جداً: تسرب قاعدة فلتر الزيت يسقط على السير فيتقطع ويسحبه المحرك إلى داخل الكارتير!",
          en = "CRITICAL: Oil Filter Housing Gasket (OFHG) leaks drip onto the serpentine belt — a shredded belt gets sucked past the front crank seal into the sump!",
        ),
        note(
          az = "N47/B47 dizellərdə EGR soyuducusu geriçağırılmasını və ZF8 / xDrive razdatka yağını yoxladın; xDrive-da bütün 4 təkərin eyni ölçüdə olması məcburidir.",
          tr = "xDrive modellerde 4 lastik ebadı/diş derinliği farklı olursa arazi şanzımanı (VTG) kısa sürede bozulur.",
          ru = "На xDrive обязательны строго одинаковые шины (разница износа <2 мм) и замена масла в раздатке (DTF-1) раз в 50 тыс. км.",
          ar = "في نظام xDrive يجب تطابق مقاسات ونقشة الإطارات الأربعة وتغيير زيت الدبل كل 50 ألف كم.",
          en = "Keep all 4 tires identical on xDrive AWD to save the VTG transfer case; verify B48/B58 plastic coolant flanges.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: Altda quru karter, soyutma sistemi təzyiq testi, zəncir tarixçəsi və rəsmi BMW diaqnostika oxunuşu şərtdir.",
        tr = "Alım öncesi: Yağ kaçağı, soğutma plastik boruları, zincir sesi ve ISTA arıza kaydı kontrolü yaptırın.",
        ru = "Перед покупкой: осмотрите передний сальник/стакан на течи, сделайте опрессовку охлаждения и проверьте историю цепей/вкладышей.",
        ar = "قبل الشراء: افحص قاعدة الفلتر وسير المحرك وضغط التبريد وملف صيانة الجنزير بالكمبيوتر.",
        en = "Pre-buy rule: Inspect OFHG/front crank seal, pressure-test cooling plastics, and check timing-chain / xDrive service records.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_mercedes",
      title = note(
        az = "Mercedes-Benz (M271 / M274 / M276 / BlueTEC / Airmatic)",
        tr = "Mercedes-Benz",
        ru = "Mercedes-Benz",
        ar = "مرسيدس بنز",
        en = "Mercedes-Benz",
      ),
      modelsCovered = note(
        az = "C-Class (W204/W205), E-Class (W212/W213), S-Class, GLC/GLE/GLS, Sprinter/Vito",
        tr = "C-Serisi (W204/W205), E-Serisi (W212/W213), CLA, GLA, GLC, Vito, Sprinter",
        ru = "C-Class (W204/W205), E-Class (W212/W213), S-Class, GLC, GLE, Sprinter, Vito",
        ar = "C-Class (W204/W205)، E-Class (W212/W213)، S-Class، GLC/GLE، سبرنتر/فيتو",
        en = "C-Class (W204/W205), E-Class (W212/W213), S-Class, GLC/GLE, Vito/Sprinter",
      ),
      criticalChecks = listOf(
        note(
          az = "M271 Evo (W204 C180/C200/E200): Zəncir və faza ulduzları 80–110 min km-də uzanıb sürüşə bilər; sükan kilidi (ESL) motoru xətası yayğındır.",
          tr = "M271 Evo motorlarda eksantrik dişlisi ve zincir sesi (soğuk marşta hırıltı) ve W204 ESL direksiyon kilidi arızası kontrol edilmelidir.",
          ru = "На M271 (W204): к 90 тыс. км вытягивается цепь и стачиваются звёзды распредвалов, плюс нередко клинит блокиратор руля ESL.",
          ar = "في محرك M271 (W204): افحص طقطقة تروس التايمنج عند التشغيل البارد وقفل المقود ESL.",
          en = "M271 (W204): inspect cam-gear teeth & chain stretch around 90k–110k km and monitor steering lock (ESL) slow unlock.",
        ),
        note(
          az = "M276/M278 V6/V8: Faza maqnit sensorlarından naqillər vasitəsilə motor beyninə (ECU) yağ sızması ('oil wicking') ola bilər — vaxtında qoruyucu pigtail quraşdırın.",
          tr = "M276/M278 ve bazı M274 motorlarda eksantrik sensörlerinden kablo tesisatına ve beyne yağ yürüyebilir — soketleri kuru kontrol edin.",
          ru = "На M276/M278 масло из датчиков распредвалов может по жгуту дойти прямо до ЭБУ! Проверяйте разъёмы и ставьте переходники.",
          ar = "في M276/M278 يتسرب الزيت عبر ظفيرة حساسات الكامات إلى كمبيوتر المحرك ECU — افحص الأفياش بانتظام.",
          en = "M276/M278: cam magnet/sensor oil wicking can climb the harness into the ECU — inspect connectors & install blocker pigtails.",
        ),
        note(
          az = "OM642 V6 dizeldə V-aradakı yağ soyuducu araqatı (bənövşəyi rezin) sızması; Vito/Sprinter-də forsunka altı mis şaybalar ('Black Death' qatranlaşması).",
          tr = "Sprinter/Vito dizellerde enjektör dibinden kurum kaçağı (Black Death) ve 7G/9G-Tronic kart sensörleri takip edilmelidir.",
          ru = "На OM642 текут прокладки теплообменника в развале блока; на Sprinter/Vito следите за медными шайбами форсунок; на S/GL проверьте пневму Airmatic.",
          ar = "في ديزل OM642 تتسرب جلد مبرد الزيت، وفي سبرنتر/فيتو افحص وردات البخاخات؛ وفي S/GLE راقب هبوط الإيرماتيك.",
          en = "OM642 V6 oil cooler V-seal leak; Vito/Sprinter copper injector washers ('Black Death'); Airmatic overnight sag check.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: Soyuq işəsalmada zəncir səsi, M276/M274 maqnit fişlərinin quruluğu və Xentry ilə 7G/9G-Tronic təzyiq adapterlərini yoxlayın.",
        tr = "Alım öncesi: Soğuk marş sesi, sensör soketlerinde yağlanma ve Star/Xentry şanzıman arıza taraması yaptırın.",
        ru = "Перед покупкой: диагностика Xentry, проверка жгута ЭБУ на масло и ночная проверка пневмы (не падает ли кузов).",
        ar = "قبل الشراء: افحص بجهاز Xentry، وتأكد من جفاف أفياش الظفيرة ومن عدم هبوط الهيدروليك ليلاً.",
        en = "Pre-buy rule: Pull Xentry codes, unplug cam sensor connectors to check for oil wicking, and verify cold-start timing silence.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_vag_group",
      title = note(
        az = "Volkswagen / Audi / Skoda / Porsche / SEAT (TSI & DSG)",
        tr = "Volkswagen / Audi / Skoda / SEAT / Porsche",
        ru = "Volkswagen / Audi / Skoda / SEAT / Porsche",
        ar = "فولكس فاجن / أودي / سكودا / بورش",
        en = "VW / Audi / Skoda / Porsche / SEAT",
      ),
      modelsCovered = note(
        az = "Passat, Jetta, Golf, Tiguan, Touareg, Audi A4/A6/Q5/Q7, Skoda Octavia/Superb/Kodiaq, Porsche Cayenne/Macan",
        tr = "Passat, Golf, Jetta, Tiguan, Polo, Octavia, Superb, Kodiaq, Audi A3/A4/Q5/Q7, Porsche Macan/Cayenne",
        ru = "Passat, Tiguan, Golf, Polo, Touareg, Octavia, Kodiaq, Audi A4/A6/Q5/Q7, Porsche Cayenne/Macan",
        ar = "باسات، جيتا، جولف، تيجوان، طوارق، أودي A4/A6/Q5/Q7، سكودا أوكتافيا، بورش كايين/ماكان",
        en = "Passat, Golf, Jetta, Tiguan, Touareg, Octavia, Kodiaq, Audi A4/Q5/Q7, Porsche Cayenne/Macan",
      ),
      criticalChecks = listOf(
        note(
          az = "1.8 / 2.0 TSI (EA888): Plastik su nasosu/termostat korpusunun sızması, PCV (yağ ayırıcı) membranı və zəncir dartıcısının diş sayı yoxlanmalıdır.",
          tr = "TSI/TFSI (EA888) motorlarda plastik devirdaim/termostat kaçağı, PCV membranı ve triger zincir gergisi kontrolü şarttır.",
          ru = "EA888 (1.8/2.0 TSI): течь пластиковой помпы-термостата, порванная мембрана маслоотделителя (PCV) и проверка выхода штока натяжителя цепи.",
          ar = "في محركات EA888: راقب تسرب طرمبة المياه البلاستيكية وتلف بلف التبخير PCV وشداد الجنزير.",
          en = "EA888 TSI/TFSI: check plastic water-pump/thermostat leaks, PCV breather diaphragm failure, and timing chain tensioner notch depth.",
        ),
        note(
          az = "DQ200 quru 7-pilləli DSG: Tıxacda yavaş sürünmədə cüt mufta qızır və mexatronik akkumulyator təzyiq düşməsi (P17BF) yaranır — 'S' rejimi və ya əl rejimi tıxacda kömək edir.",
          tr = "DQ200 kuru DSG'de dur-kalk trafikte 1–2 kararsızlığı kavramayı ısıtır; yoğun trafikte 'S' veya manuel modu kullanın.",
          ru = "DQ200 (1.4/1.6/1.8 с сухим DSG): в пробках переводите селектор в S/Manual; при ошибке P17BF ставят ремкомплект гидроаккумулятора.",
          ar = "قير DQ200 الجاف: في الزحام استخدم الوضع الرياضي S أو اليدوي لتقليل حرارة الكلتش وتفادي عطل P17BF.",
          en = "Dry DQ200 DSG: avoid creeping at half-clutch in traffic; watch for P17BF mechatronic pump accumulator loss.",
        ),
        note(
          az = "Tiguan/Kodiaq/Q5-də Haldex nasosunun torunu 40 min km-də təmizləyin; Cayenne/Macan/Q7-də V6/V8 arxasında plastik soyutma borusu və paylayıcı qutu sızmalarını izləyin.",
          tr = "Haldex 4x4 sistemlerde pompa süzgeci 40 bin km'de temizlenmelidir.",
          ru = "Чистите сетку насоса Haldex каждые 30–40 тыс. км; на Porsche Macan/Cayenne проверяйте задиры (старые V8) и течь передней крышки.",
          ar = "نظف مصفاة Haldex كل 30–40 ألف كم؛ وفي بورش وأودي الكبيرة افحص ليات التبريد والدبل.",
          en = "Clean Haldex AWD pump screen every 30k–40k km; inspect Macan/Cayenne transfer case and V6 valley coolant pipes.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: VCDS / ODIS ilə zəncir faza sapmasını (Group 093), DSG mufta qalıq gedişini və yağ itkisi izlərini yoxlayın.",
        tr = "Alım öncesi: ODIS/VCDS ile DSG kavrama aşınma verilerini ve zincir faz açısını ölçtürün.",
        ru = "Перед покупкой: диагностика VCDS/ODIS — проверка угла цепи (-4° и ниже — замена!) и остатка сцеплений DSG.",
        ar = "قبل الشراء: افحص بـ VCDS/ODIS نسبة تآكل الكلتش وزاوية الجنزير وتسربات المياه.",
        en = "Pre-buy rule: Scan cam phase adaptation & DSG clutch wear reserves with VCDS/ODIS and test shifts warm & cold.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_nissan_infiniti",
      title = note(
        az = "Nissan / Infiniti (JATCO CVT & VQ/VR Turbo)",
        tr = "Nissan / Infiniti",
        ru = "Nissan / Infiniti",
        ar = "نيسان / إنفينيتي",
        en = "Nissan / Infiniti",
      ),
      modelsCovered = note(
        az = "Altima, Sentra, Sunny, Qashqai, X-Trail, Teana, Juke, Patrol, Infiniti Q50/QX60/QX80",
        tr = "Qashqai, X-Trail, Juke, Micra, Navara, Infiniti Q50/QX",
        ru = "Qashqai, X-Trail, Altima, Teana, Juke, Murano, Patrol, Infiniti Q50/QX60/QX80",
        ar = "ألتيما، سنترا، صني، قشقاي، إكس تريل، باترول، إنفينيتي Q50/QX80",
        en = "Altima, Sentra, Qashqai, X-Trail, Murano, Patrol, Infiniti Q50/QX60/QX80",
      ),
      criticalChecks = listOf(
        note(
          az = "JATCO CVT (JF011E/JF015E/JF016E): Yayda tıxacda radiatorun çirklənməsi variatoru qızdırır — radiatorları ildə bir yuduzdurub hər 40 min km-də NS-2/NS-3 yağı + filtr dəyişin.",
          tr = "JATCO CVT şanzımanda ısınmayı önlemek için radyatörü temiz tutun ve 40.000 km'de NS-3 yağ + karter filtresi değiştirin.",
          ru = "Вариатор JATCO (JF015E/JF016E): мойте радиаторы перед летом и меняйте NS-2/NS-3 с двумя фильтрами каждые 40 тыс. км!",
          ar = "قير JATCO CVT: نظف الرديتر قبل الصيف واستبدل الزيت الأصلي والفلترين كل 40 ألف كم.",
          en = "JATCO CVT: keep auxiliary cooler/radiator fins clean for summer heat and change NS-2/NS-3 fluid + paper filter every 40k km.",
        ),
        note(
          az = "Qashqai 1.2 DIG-T (H5Ft) mühərriklərində yüksək yağ azalması və zəncir dartıcısı; Pathfinder/Infiniti QX60-da CVT zəncir sürüşməsi; Patrol/QX80 VK56-da katalizator ovulması və yüksək təzyiq yanacaq nasosu.",
          tr = "1.2 DIG-T motorlarda yağ eksiltme/zincir; Patrol/Infiniti QX80'de katalizör ve yakıt pompası takip edilmelidir.",
          ru = "На Qashqai 1.2 DIG-T — масложор и цепь; на VR30 (Q50 3.0T) — турбины и пористый блок; на Patrol/QX80 — катализаторы и цепи VK56.",
          ar = "في قشقاي 1.2 DIG-T راقب نقص الزيت، وفي باترول/QX80 افحص دبات التلوث وطرمبة البنزين، وفي Q50 3.0T راقب التيربو.",
          en = "1.2 DIG-T oil loss & chain; Infiniti VR30 turbo seals; Patrol/QX80 VK56 catalytic converters & timing chain tensioners.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: CVT-nin isti halda (30 dəq sürüşdən sonra) yoxuşda titrəmədən dartmasını və CVTz50/Consult ilə təzyiq xətalarını (P17F0/P0868) yoxlayın.",
        tr = "Alım öncesi: 20–30 dk sıcak sürüş sonrası yokuşta CVT titremesi ve P17F0/P0868 arıza kodlarını taratın.",
        ru = "Перед покупкой: тест CVT именно «на горячую» (после пробок) и сканирование CVTz50 на ошибки давления P0868 / P17F0!",
        ar = "قبل الشراء: جرب القير CVT وهو ساخن في طلوع وتأكد من خلوه من أكواد الضغط P0868 / P17F0.",
        en = "Pre-buy rule: Test the CVT thoroughly HOT (after 30 min drive) on hills and scan for P0868 / P17F0 fluid-pressure codes.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_chinese_brands",
      title = note(
        az = "Çin Markaları & Hibridlər (BYD, Chery, Geely, Changan, Haval, Zeekr, Li Auto)",
        tr = "Çin Markaları ve Hibrit/EV (BYD, Chery, Geely, MG, Changan, Haval)",
        ru = "Китайские авто и гибриды (BYD, Chery, Geely, Changan, Haval, Zeekr, Li Auto)",
        ar = "السيارات الصينية والهجينة (BYD، شيري، جيلي، شانجان، هافال، زيكر، لي أوتو)",
        en = "Chinese SUVs, PHEVs & EVs (BYD, Chery, Geely, Changan, Haval, Zeekr, Li Auto)",
      ),
      modelsCovered = note(
        az = "BYD Song/Qin/Destroyer/Seal, Chery Tiggo/Omoda/Jetour, Geely Coolray/Monjaro, Changan UNI-T/UNI-K/CS55, Haval Jolion/H6, Zeekr 001, Li Auto L7/L9",
        tr = "BYD Atto3/Seal U, Chery Tiggo 7/8, Omoda 5, Geely Coolray, MG HS/4, Haval Jolion",
        ru = "BYD Song/Qin/Han, Chery Tiggo/Exeed/Omoda/Jetour, Geely Coolray/Monjaro, Changan UNI-K/CS55, Haval Jolion/Dargo, Zeekr, Li Auto",
        ar = "BYD سونغ/تشين، شيري تيجو/جيتور، جيلي كولراي/مونجارو، شانجان UNI-K، هافال، لي أوتو",
        en = "BYD DM-i/EV, Chery Tiggo/Exeed/Omoda/Jetour, Geely Coolray/Monjaro, Changan, Haval, Zeekr, Li Auto",
      ),
      criticalChecks = listOf(
        note(
          az = "1.5T/2.0T GDI benzinlərdə (Chery, Changan, Haval, Geely) mütləq 95 oktan benzin işlədin və yağı 6.000–7.500 km-də dəyişin — 92 benzin detonasiya və şam/katalizator nasazlığına səbəb olur.",
          tr = "1.5T/2.0T direkt enjeksiyonlu motorlarda kaliteli 95 oktan yakıt ve 7.000 km yağ değişimi buji/katalizörü korur.",
          ru = "В 1.5T/2.0T GDI (Chery/Changan/Geely/Haval) строго 95-й бензин (не 92!), смена свечей каждые 30 тыс. км и масла раз в 6–7 тыс. км.",
          ar = "في محركات التيربو الصينية استخدم بنزين 95 حصراً وغير البواجي كل 30 ألف كم والزيت كل 6–7 آلاف كم.",
          en = "Run 95 RON petrol (avoid low octane!) on 1.5T/2.0T GDI engines, replace plugs every 30k km, and change oil every 6k–7.5k km.",
        ),
        note(
          az = "7DCT yaş robot və BYD EHS reduktor yağını 40.000 km-də yeniləyin; qış/duzlu yollarda alt kuzovun (altlıq, arxa qol tikişləri) antikorroziya işlənməsi vacibdir.",
          tr = "7DCT ıslak şanzıman ve BYD EHS redüktör yağını 40–45 bin km'de yenileyin; alt şasi pas korumasını güçlendirin.",
          ru = "Замените масло в 7DCT / редукторе BYD EHS на 40 тыс. км и обязательно сделайте дополнительный антикор днища и скрытых полостей!",
          ar = "غيّر زيت قير 7DCT أو مخفض BYD EHS عند 40 ألف كم واعمل حماية إضافية لأسفل الهيكل ضد الصدأ.",
          en = "Service 7DCT and BYD EHS hybrid reducer fluid every 40k km; apply extra underbody cavity rustproofing if exposed to wet/salted roads.",
        ),
        note(
          az = "BYD Blade LFP batareyanı ayda 1–2 dəfə 100%-ə doldurun (BMS balanslaması); Zeekr/Li Auto pnevma asqılılarda qışa qabaq pnevma quruducusuna antifriz/silikagel xidməti etdirin.",
          tr = "BYD LFP bataryayı ayda 1–2 kez %100 şarj ederek BMS kalibrasyonunu koruyun.",
          ru = "На BYD с батареей Blade LFP заряжайте до 100% 1–2 раза в месяц для калибровки BMS; на Zeekr/Li Auto зимой следите за осушителем пневмы.",
          ar = "في بطاريات BYD Blade LFP اشحن لـ 100% مرة إلى مرتين شهرياً لمعايرة البطارية، وفي زيكر/لي أوتو افحص مجفف الهيدروليك شتاءً.",
          en = "Charge BYD LFP Blade batteries to 100% monthly for BMS calibration; service air-suspension moisture dryers before freezing weather on Zeekr/Li Auto.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: Alt qoruyucu hissələrdə pas izi, kamera/radar kalibrasiya xətaları, 7DCT soyuqda qopma hissi və ehtiyat hissələrinin mövcudluğunu yoxlayın.",
        tr = "Alım öncesi: Alt şasi pası, 360 kamera/ADAS sensörleri ve 7DCT düşük hız geçiş akıcılığını test edin.",
        ru = "Перед покупкой: проверьте 7DCT на пинки при парковке, осмотрите кромки дверей/днище на рыжики и уточните актуальность прошивки.",
        ar = "قبل الشراء: اختبر نعومة القير DCT في السرعات المنخفضة، افحص الكاميرات وأسفل الهيكل من الصدأ.",
        en = "Pre-buy rule: Test low-speed DCT smoothness in traffic, inspect seams/subframes for surface rust, and verify ADAS/BMS software.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_opel_psa_renault",
      title = note(
        az = "Opel, Peugeot, Citroen, Renault, Dacia, Fiat (Avropa kütləvi modellər)",
        tr = "Opel, Peugeot, Citroen, Renault, Dacia, Fiat",
        ru = "Opel, Peugeot, Citroen, Renault, Dacia, Fiat",
        ar = "أوبل، بيجو، سيتروين، رينو، داسيا، فيات",
        en = "Opel, Peugeot, Citroen, Renault, Dacia, Fiat",
      ),
      modelsCovered = note(
        az = "Opel Astra/Insignia/Mokka, Peugeot 3008/208, Citroen C4/C5, Renault Megane/Duster/Logan, Dacia Sandero, Fiat Tipo/Egea/Doblo",
        tr = "Opel Astra/Corsa/Crossland, Peugeot 2008/3008, Citroen C3/C4, Renault Clio/Megane/Duster, Fiat Egea/Doblo",
        ru = "Opel Astra/Insignia, Peugeot 308/3008, Citroen C4/C5, Renault Logan/Duster/Megane/Arkana, Fiat Tipo/Doblo",
        ar = "أوبل أسترا/إنسينيا، بيجو 3008/208، سيتروين، رينو ميغان/داستر/لوجان، فيات تيبو/دوبلو",
        en = "Opel Astra/Insignia, Peugeot 208/3008, Citroen C4, Renault Megane/Duster/Logan, Fiat Tipo/Doblo",
      ),
      criticalChecks = listOf(
        note(
          az = "Peugeot/Citroen/Opel 1.2 PureTech (yaş kəmər): Mühərrik yağı içində fırlanan QRM kəməri dağılıb yağ süzgəcini tutur! Hər 15.000 km-də yağ qapağından kəmər enini yoxlayın və 60 min km-də dəyişin.",
          tr = "1.2 PureTech (Peugeot/Citroen/Opel) ıslak triger kayışı dağılıp yağ süzgecini tıkayabilir — 60.000 km'de mutlaka değiştirin!",
          ru = "1.2 PureTech (Peugeot/Citroen/Opel): «мокрый» ремень ГРМ крошится и забивает маслоприёмник! Проверяйте ширину через горловину и меняйте к 60 тыс. км.",
          ar = "محرك 1.2 PureTech: السير المغمور بالزيت قد يتفتت ويسد مصفاة الزيت — افحصه دورياً وبدّله عند 60 ألف كم.",
          en = "1.2 PureTech wet belt: Inspect belt width through filler cap every oil change and replace by 60k km before debris clogs the oil pickup!",
        ),
        note(
          az = "Opel 1.4T/1.6/1.8 Ecotec: Termostat və yağ soyuducu araqatları sızır (antifrizə yağ qarışır); 2.0 CDTI-da karterdəki yağ nasosu rezin halqası sərtləşib təzyiq xətası verir.",
          tr = "Opel Ecotec'te yağ soğutucu contası (suya yağ karışması) ve termostat kaçağı çok yaygındır.",
          ru = "Opel Ecotec (1.4T/1.6/1.8): течи теплообменника (масло в антифриз!), термостат и мембрана клапанной крышки. На 2.0 CDTI меняйте уплотнитель маслоприёмника!",
          ar = "في أوبل إيكوتيك: تسرب مبرد الزيت (اختلاط زيت بالماء) وكوع الحرارة البلاستيكي من أكثر الأعطال شيوعاً.",
          en = "Opel Ecotec: watch for oil cooler seals mixing oil into coolant and brittle thermostat housings; on 2.0 CDTI replace sump pickup O-ring.",
        ),
        note(
          az = "Peugeot/Opel 1.5 BlueHDi: 2023-dən əvvəlki 7mm eksantrik zənciri qırılma riskinə görə 8mm gücləndirilmiş dəstə yenilənməlidir; Renault 1.5 dCi-da 150 min km-də şatun vkladışlarını yeniləyin.",
          tr = "1.5 BlueHDi'da 7mm ince eksantrik zinciri 8mm sete güncellenmeli; Renault 1.5 dCi'da yatak ömrü için yağ 7 bin km'de değişmelidir.",
          ru = "1.5 BlueHDi (до 2023): слабая 7-мм цепь распредвалов (нужен апгрейд на 8 мм!). Renault 1.5 dCi: профилактическая замена вкладышей на 150 тыс. км.",
          ar = "ديزل 1.5 BlueHDi قبل 2023 يحتاج ترقية جنزير الكامات من 7 مم إلى 8 مم؛ ورينو 1.5 dCi يحتاج عناية فائقة بالزيت.",
          en = "1.5 BlueHDi (pre-2023): upgrade 7mm cam chain to 8mm kit; Renault 1.5 dCi: service oil at 7k km and replace rod bearings proactively.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: Soyutma çənində yağ izi (Opel), PureTech kəmər çatları (yağ qapağından baxın) və DP0/CVT sürətlər qutusunda qızmadan sonrakı zərbələri yoxlayın.",
        tr = "Alım öncesi: Yedek su deposunda yağlanma (Opel), yağ kapağından triger durumu (PureTech) ve dizelde DPF/enjektör kontrolü yapın.",
        ru = "Перед покупкой: загляните в бачок антифриза (нет ли эмульсии от теплообменника) и в маслозаливную горловину (ремень PureTech).",
        ar = "قبل الشراء: افحص قربة الرديتر من أي آثار زيت (أوبل) وافحص السير من غطاء الزيت (بيجو 1.2).",
        en = "Pre-buy rule: Check coolant tank for oil film (Ecotec cooler), inspect PureTech belt surface through oil filler, and test warm gearbox shifts.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_ford_gm_jeep",
      title = note(
        az = "Ford, Chevrolet / Cadillac & Jeep / Dodge (ABŞ & Avropa)",
        tr = "Ford, Chevrolet / Opel-GM, Jeep / Dodge",
        ru = "Ford, Chevrolet / GMC / Cadillac, Jeep / Dodge",
        ar = "فورد، شفروليه / كاديلاك، جيب / دودج",
        en = "Ford, Chevrolet / GM & Jeep / Dodge",
      ),
      modelsCovered = note(
        az = "Ford Focus/Fusion/Escape/Explorer/Mustang, Chevrolet Cruze/Malibu/Equinox/Cobalt/Tahoe, Jeep Wrangler/Grand Cherokee, Dodge Charger/RAM",
        tr = "Ford Focus/Fiesta/Puma/Kuga, Chevrolet Cruze/Aveo/Captiva, Jeep Renegade/Compass/Grand Cherokee",
        ru = "Ford Focus/Mondeo/Explorer, Chevrolet Cruze/Malibu/Cobalt/Tahoe, Cadillac Escalade, Jeep Wrangler/Grand Cherokee, Dodge",
        ar = "فورد فوكس/فيوجن/إكسبلورر، شفروليه كروز/ماليبو/تاهو، جيب رانجلر/جراند شيروكي، دودج",
        en = "Ford Focus/Fusion/Escape/Explorer, Chevrolet Cruze/Malibu/Cobalt/Tahoe, Jeep Wrangler/Grand Cherokee, Dodge",
      ),
      criticalChecks = listOf(
        note(
          az = "Ford Focus/Fiesta (2011–2018) PowerShift DPS6: Quru cüt mufta və TCM bloku — tıxacda əsməyə başlayırsa gecikmədən yoxlatın; 1.0/1.5 EcoBoost-da antifriz azalmasını izləyin.",
          tr = "Ford Focus 2011–2018 PowerShift (DPS6) titreme ve TCM modülü; 1.0 EcoBoost'ta ıslak triger ve su eksiltme takip edilmelidir.",
          ru = "Ford PowerShift DPS6 (2011–2018): износ сцепления/вилок и блок TCM; 1.0 EcoBoost — мокрый ремень; 1.5/2.0 EcoBoost — трещины блока (уходит антифриз!).",
          ar = "فورد فوكس 2011–2018: قير PowerShift ووحدة TCM؛ وفي محركات EcoBoost راقب نقص سائل التبريد.",
          en = "Ford 2011–2018 PowerShift DPS6 clutch forks/TCM; 1.0L wet belt; 1.5L/2.0L EcoBoost (2013–2019) coolant intrusion into cylinders.",
        ),
        note(
          az = "Chevrolet Cruze/Malibu 1.4T/1.8-də plastik termostat, soyutma çəni və yağ soyuducu; Tahoe/Escalade 5.3/6.2 V8-də AFM/DFM hidrokompensator (lifter) və 6L80/8L90 hidrotransformator.",
          tr = "Chevrolet Cruze/Aveo'da yağ soğutucu, termostat ve şanzıman basınç regülatörü sık arıza verir.",
          ru = "Chevrolet Cruze/Malibu: теплообменник, термостат, крышка клапанов и АКПП 6T40. Tahoe/Escalade: гидрокомпенсаторы AFM и бублик 6L80/8L90.",
          ar = "شفروليه كروز/ماليبو: مبرد الزيت وكوع الحرارة البلاستيكي؛ وتاهو/إسكاليد: تكايات AFM وطنجرة القير.",
          en = "Cruze/Malibu: oil cooler, plastic thermostat & 6T40 pressure control; Tahoe/Escalade V8: AFM/DFM lifters & 6L80/8L90 converter.",
        ),
        note(
          az = "Jeep/Dodge 3.6 Pentastar V6: V-hissədəki plastik yağ filtr-soyuducu korpusu sızır (alüminiuma dəyişin!) və klapan qollarında (rocker arm) 'tık-tık' səsi eşidiləndə gecikmədən əvəz edin.",
          tr = "Jeep 3.6 Pentastar V6'da plastik yağ soğutucu sızdırır (alüminyum ile değiştirin) ve itici tıkırtısı eksantriği bozabilir.",
          ru = "Jeep/Dodge 3.6 Pentastar: течёт пластиковый маслоохладитель (ставьте алюминиевый Dorman!) и разбиваются подшипники рокеров.",
          ar = "جيب/دودج 3.6 Pentastar: بدّل قاعدة مبرد الزيت البلاستيكية بألمنيوم وعالج طقطقة التكايات فوراً قبل تآكل الكامة.",
          en = "3.6L Pentastar V6: upgrade leaking plastic oil-filter housing to aluminum and replace ticking rocker arms before cam wear.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: Soyutma sistemində təzyiq, Ford DPS6-da qaz verəndə titrəmə, Jeep V6-da üst qapaqda 'tık-tık' səsi olub-olmadığını yoxlayın.",
        tr = "Alım öncesi: Ford DPS6 titremesi, GM su/yağ karışımı ve 3.6 V6 üstten tıkırtı sesi kontrol edilmelidir.",
        ru = "Перед покупкой: тест DPS6 в горку, осмотр развала 3.6 Pentastar (лужи масла на коробке) и прослушка тикания на холостых.",
        ar = "قبل الشراء: اختبر قير فورد على البارد والساخن، وتأكد من عدم وجود تسريب زيت أسفل 3.6 V6 أو خلط ماء وزيت.",
        en = "Pre-buy rule: Test Ford PowerShift on incline, check Pentastar engine valley for oil pooling, and inspect Ecotec coolant bottle.",
      ),
    ),
    CarAttentionGuideEntry(
      id = "attn_lada_cis_iran",
      title = note(
        az = "Lada (VAZ), UAZ, Khazar / IKCO / Saipa & Ravon/Cobalt",
        tr = "Lada, Khazar / IKCO, Ravon / Chevrolet Cobalt",
        ru = "Lada (Vesta, Granta, Niva), UAZ, Khazar / IKCO, Cobalt / Gentra",
        ar = "لادا، خزر / إيران خودرو، شفروليه كوبالت / جينترا",
        en = "Lada, UAZ, Khazar / IKCO & Chevrolet Cobalt / Gentra",
      ),
      modelsCovered = note(
        az = "Lada Vesta, Granta, Priora, Niva; Khazar SD/LD, AzSamand, Pejo Pars/405/206; Ravon R3/R4, Chevrolet Cobalt/Gentra",
        tr = "Lada Vesta/Granta/Niva, Khazar, IKCO, Chevrolet Cobalt/Lacetti",
        ru = "Lada Granta/Vesta/Priora/Niva, UAZ Patriot, Khazar/IKCO, Ravon/Cobalt/Gentra",
        ar = "لادا فيستا/جرانتا/نيفا، خزر، سايبا، كوبالت/جينترا",
        en = "Lada Vesta/Granta/Niva, UAZ, Khazar SD/LD, IKCO, Cobalt/Gentra",
      ),
      criticalChecks = listOf(
        note(
          az = "Lada 16-klapan mühərriklərdə QRM kəmərini, roliki və su nasosunu (pompa) hər 45–50 min km-də dəyişin — qırılsa klapanlar əyilir; qapı altı və arxaların antikorroziya işlənməsi vacibdir.",
          tr = "Lada 16V motorlarda triger + devirdaim pompası 45–50 bin km'de değişmezse supap eğebilir; kapı altı/çamurluk pas koruması şarttır.",
          ru = "Lada 16V (Priora/Vesta/Granta): замена ремня ГРМ, роликов и помпы каждые 45–50 тыс. км (иначе загнёт клапаны!) + антикор порогов.",
          ar = "في لادا 16 صمام بدّل سير التايمنج مع الطرمبة كل 45–50 ألف كم لتفادي التواء الصمامات.",
          en = "Lada 16V: replace timing belt, rollers & water pump every 45k–50k km (interference risk) and treat sills against rust.",
        ),
        note(
          az = "Khazar / IKCO (EF7 / XU7 / TU5): Yay tıxaclarında soyutma sisteminə, ventilyator relesinə və silindr başlığı araqatına (yanma riski) xüsusi diqqət edin; EF7-də yağ soyuducusu salnikini yoxladın.",
          tr = "Khazar / IKCO (EF7 / XU7) modellerde yaz sıcağında radyatör/fan rölesi ve silindir kapak contası hararet açısından takip edilmelidir.",
          ru = "Khazar / IKCO (EF7 / XU7): летом следите за термостатом, реле вентиляторов и прокладкой ГБЦ; на EF7 проверяйте теплообменник и пластик впуска.",
          ar = "في خزر وIKCO راقب الحرارة في الصيف ومراوح التبريد ووجه الرأس وطرمبة المياه ومبرد زيت EF7.",
          en = "Khazar / IKCO (EF7/XU7): monitor summer coolant fans/relays to prevent head-gasket overheat; check EF7 oil cooler seals.",
        ),
        note(
          az = "Cobalt / Gentra (B15D2 zəncirli): Çox dözümlü olsa da, klapan tənzimlənməsi (qaz varsa hər 40 min km-də!), 6T30 avtomat qutu yağının 50 min km-də yenilənməsi və ön amortizator dayaqları yoxlanmalıdır.",
          tr = "Cobalt / Gentra (B15D2): LPG varsa supap ayarı ve 6T30 otomatik şanzıman yağının 50 bin km'de yenilenmesi şarttır.",
          ru = "Cobalt / Gentra (1.5 B15D2): на газу регулировка клапанов каждые 40 тыс. км, замена ATF 6T30 каждые 50 тыс. км и проверка опоры стоек.",
          ar = "كوبالت/جينترا: في حالة استخدام الغاز اضبط الصمامات كل 40 ألف كم وبدّل زيت القير كل 50 ألف كم.",
          en = "Cobalt/Gentra 1.5L: check valve clearances every 40k km if LPG-equipped and refresh 6T30 ATF every 50k km.",
        ),
      ),
      buyerWarning = note(
        az = "Alış öncəsi: QRM/pompa dəyişimi tarixçəsi, qapı/krel altlarında gizli pas və mühərrikin yüksək temperaturda qaynamadığını yoxlayın.",
        tr = "Alım öncesi: Triger geçmişi, kapı altı/çamurluk pası ve fan açma sıcaklıklarını test edin.",
        ru = "Перед покупкой: проверьте пороги/арки на коррозию, наличие антифриза (не вода!) и работу двух скоростей вентилятора.",
        ar = "قبل الشراء: افحص الصدأ في الأعتاب وأقواس العجلات وتأكد من عمل مروحة التبريد على السرعتين.",
        en = "Pre-buy rule: Check sills/arches for rust, confirm coolant (not tap water) was used, and verify timing belt age.",
      ),
    ),
  )
}
