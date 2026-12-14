package com.nibrascode.araba.data.catalog

import com.nibrascode.araba.core.model.FuelType
import com.nibrascode.araba.core.model.TransmissionType

data class CatalogModelSpec(
  val name: String,
  val minYear: Int = 1995,
  val maxYear: Int = 2026,
  val assemblyCountries: List<String>,
  val typicalFuelType: FuelType? = null,
  val typicalTransmission: TransmissionType? = null,
  val engineSummary: String? = null,
  val typicalCapacityCc: Int? = null,
  val horsePowerRange: String? = null,
  val drivetrain: String? = null,
  val bodyStyle: String? = null,
  val tireSizes: String? = null,
)

data class CatalogMakeSpec(
  val manufacturer: String,
  val defaultAssemblyCountries: List<String>,
  val models: List<CatalogModelSpec>,
  val typicalFuelType: FuelType = FuelType.PETROL,
)

data class QuickPickVehicleSpec(
  val manufacturer: String,
  val models: List<String>,
  val typicalFuelType: FuelType = FuelType.PETROL,
)

object VehicleCatalog {

  val ALL_ASSEMBLY_COUNTRIES: List<String> = listOf(
    "Japan",
    "Germany",
    "USA",
    "South Korea",
    "Turkey",
    "China",
    "UK",
    "France",
    "Italy",
    "Sweden",
    "Czechia",
    "Slovakia",
    "Spain",
    "Mexico",
    "Canada",
    "Thailand",
    "Russia",
    "Hungary",
    "Romania",
    "Netherlands",
    "Morocco",
    "Indonesia",
    "Malaysia",
    "India",
    "South Africa",
    "Austria",
    "Belgium",
    "Brazil",
    "Iran",
    "Poland",
    "Portugal",
    "Ukraine",
    "Uzbekistan",
    "Vietnam",
    "Azerbaijan",
    "Other",
  )

  private fun m(
    name: String,
    minYear: Int = 1990,
    maxYear: Int = 2026,
    countries: List<String>,
    fuel: FuelType? = null,
  ) = CatalogModelSpec(name, minYear, maxYear, countries, fuel)

  private val baseCatalog: List<CatalogMakeSpec> = listOf(
    CatalogMakeSpec(
      manufacturer = "Toyota",
      defaultAssemblyCountries = listOf("Japan", "USA", "Turkey", "Thailand", "UK", "Russia", "Canada"),
      models = listOf(
        m("Camry", 1990, 2026, listOf("Japan", "USA", "Russia", "Thailand", "China")),
        m("Corolla", 1988, 2026, listOf("Japan", "Turkey", "USA", "UK", "Canada", "China")),
        m("RAV4", 1996, 2026, listOf("Japan", "Canada", "USA", "Russia", "China"), FuelType.HYBRID),
        m("Land Cruiser", 1990, 2026, listOf("Japan")),
        m("Land Cruiser Prado", 1996, 2026, listOf("Japan")),
        m("Hilux", 1990, 2026, listOf("Thailand", "South Africa"), FuelType.DIESEL),
        m("Yaris", 1999, 2026, listOf("France", "Japan", "Thailand", "Czechia")),
        m("Highlander", 2001, 2026, listOf("USA", "Japan", "China")),
        m("Prius", 2001, 2026, listOf("Japan"), FuelType.HYBRID),
        m("C-HR", 2017, 2026, listOf("Turkey", "Japan"), FuelType.HYBRID),
        m("Avalon", 1998, 2024, listOf("USA", "China")),
        m("Fortuner", 2005, 2026, listOf("Thailand", "India", "South Africa")),
        m("Tacoma", 1995, 2026, listOf("Mexico", "USA")),
        m("Tundra", 2000, 2026, listOf("USA")),
        m("4Runner", 1996, 2026, listOf("Japan")),
        m("Sienna", 2004, 2026, listOf("USA"), FuelType.HYBRID),
        m("bZ4X", 2022, 2026, listOf("Japan", "China"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Lexus",
      defaultAssemblyCountries = listOf("Japan", "Canada", "USA"),
      models = listOf(
        m("ES", 1996, 2026, listOf("Japan", "USA")),
        m("IS", 1999, 2026, listOf("Japan")),
        m("GS", 1996, 2020, listOf("Japan")),
        m("LS", 1992, 2026, listOf("Japan")),
        m("RX", 1999, 2026, listOf("Japan", "Canada")),
        m("NX", 2015, 2026, listOf("Japan", "Canada"), FuelType.HYBRID),
        m("GX", 2003, 2026, listOf("Japan")),
        m("LX", 1996, 2026, listOf("Japan")),
        m("UX", 2019, 2026, listOf("Japan"), FuelType.HYBRID),
        m("TX", 2024, 2026, listOf("USA")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Hyundai",
      defaultAssemblyCountries = listOf("South Korea", "Turkey", "Czechia", "USA", "Russia", "India"),
      models = listOf(
        m("Elantra", 1996, 2026, listOf("South Korea", "USA", "China")),
        m("Sonata", 1996, 2026, listOf("South Korea", "USA", "China")),
        m("Tucson", 2004, 2026, listOf("South Korea", "Czechia", "USA", "China")),
        m("Santa Fe", 2001, 2026, listOf("South Korea", "USA")),
        m("Accent", 1996, 2026, listOf("South Korea", "Russia", "Mexico", "India")),
        m("i10", 2008, 2026, listOf("Turkey", "India")),
        m("i20", 2009, 2026, listOf("Turkey", "India")),
        m("i30", 2007, 2026, listOf("Czechia", "South Korea")),
        m("Kona", 2018, 2026, listOf("South Korea", "Czechia")),
        m("Palisade", 2019, 2026, listOf("South Korea")),
        m("Creta", 2015, 2026, listOf("Russia", "India", "China")),
        m("Azera / Grandeur", 2000, 2026, listOf("South Korea")),
        m("Ioniq 5", 2021, 2026, listOf("South Korea", "USA"), FuelType.ELECTRIC),
        m("Ioniq 6", 2022, 2026, listOf("South Korea"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Kia",
      defaultAssemblyCountries = listOf("South Korea", "Slovakia", "USA", "Mexico", "Russia"),
      models = listOf(
        m("Rio", 2000, 2026, listOf("South Korea", "Russia", "Mexico")),
        m("Cerato / Forte", 2004, 2026, listOf("South Korea", "Mexico")),
        m("K5 / Optima", 2001, 2026, listOf("South Korea", "USA")),
        m("Sportage", 1996, 2026, listOf("South Korea", "Slovakia", "USA")),
        m("Sorento", 2002, 2026, listOf("South Korea", "USA")),
        m("Seltos", 2019, 2026, listOf("South Korea", "India")),
        m("Ceed", 2007, 2026, listOf("Slovakia")),
        m("Picanto", 2004, 2026, listOf("South Korea")),
        m("Carnival", 2002, 2026, listOf("South Korea")),
        m("Telluride", 2020, 2026, listOf("USA")),
        m("K8", 2021, 2026, listOf("South Korea")),
        m("EV6", 2022, 2026, listOf("South Korea"), FuelType.ELECTRIC),
        m("EV9", 2024, 2026, listOf("South Korea", "USA"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Genesis",
      defaultAssemblyCountries = listOf("South Korea", "USA"),
      models = listOf(
        m("G70", 2018, 2026, listOf("South Korea")),
        m("G80", 2017, 2026, listOf("South Korea")),
        m("G90", 2017, 2026, listOf("South Korea")),
        m("GV70", 2021, 2026, listOf("South Korea", "USA")),
        m("GV80", 2020, 2026, listOf("South Korea")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Mercedes-Benz",
      defaultAssemblyCountries = listOf("Germany", "USA", "Hungary", "South Africa", "China"),
      models = listOf(
        m("A-Class", 1998, 2026, listOf("Germany", "Hungary")),
        m("B-Class", 2005, 2026, listOf("Germany", "Hungary")),
        m("C-Class", 1993, 2026, listOf("Germany", "South Africa", "USA", "China")),
        m("E-Class", 1993, 2026, listOf("Germany", "China", "India")),
        m("S-Class", 1991, 2026, listOf("Germany")),
        m("CLA", 2013, 2026, listOf("Hungary", "Germany")),
        m("CLS", 2004, 2023, listOf("Germany")),
        m("GLA", 2014, 2026, listOf("Germany", "China")),
        m("GLB", 2020, 2026, listOf("Mexico", "China")),
        m("GLC", 2016, 2026, listOf("Germany", "China")),
        m("GLE", 2015, 2026, listOf("USA", "Germany")),
        m("GLS", 2016, 2026, listOf("USA")),
        m("G-Class", 1990, 2026, listOf("Germany")),
        m("Vito / V-Class", 1996, 2026, listOf("Spain", "Germany"), FuelType.DIESEL),
        m("Sprinter", 1995, 2026, listOf("Germany", "USA"), FuelType.DIESEL),
        m("EQE", 2022, 2026, listOf("Germany", "China"), FuelType.ELECTRIC),
        m("EQS", 2021, 2026, listOf("Germany", "USA"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "BMW",
      defaultAssemblyCountries = listOf("Germany", "USA", "Mexico", "China", "South Africa"),
      models = listOf(
        m("1 Series", 2004, 2026, listOf("Germany")),
        m("2 Series", 2014, 2026, listOf("Germany", "Mexico")),
        m("3 Series", 1990, 2026, listOf("Germany", "Mexico", "China", "South Africa")),
        m("4 Series", 2014, 2026, listOf("Germany")),
        m("5 Series", 1990, 2026, listOf("Germany", "China")),
        m("7 Series", 1994, 2026, listOf("Germany")),
        m("X1", 2009, 2026, listOf("Germany", "China")),
        m("X3", 2004, 2026, listOf("USA", "South Africa", "China")),
        m("X4", 2014, 2026, listOf("USA")),
        m("X5", 2000, 2026, listOf("USA", "China")),
        m("X6", 2008, 2026, listOf("USA")),
        m("X7", 2019, 2026, listOf("USA")),
        m("i4", 2022, 2026, listOf("Germany"), FuelType.ELECTRIC),
        m("iX", 2022, 2026, listOf("Germany"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Audi",
      defaultAssemblyCountries = listOf("Germany", "Hungary", "Mexico", "Slovakia", "China"),
      models = listOf(
        m("A3", 1996, 2026, listOf("Germany", "Hungary", "China")),
        m("A4", 1995, 2026, listOf("Germany", "China")),
        m("A5", 2007, 2026, listOf("Germany")),
        m("A6", 1995, 2026, listOf("Germany", "China")),
        m("A7", 2011, 2026, listOf("Germany")),
        m("A8", 1994, 2026, listOf("Germany")),
        m("Q3", 2011, 2026, listOf("Hungary", "Spain", "China")),
        m("Q5", 2009, 2026, listOf("Mexico", "Germany", "China")),
        m("Q7", 2006, 2026, listOf("Slovakia")),
        m("Q8", 2018, 2026, listOf("Slovakia")),
        m("Q4 e-tron", 2021, 2026, listOf("Germany", "China"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Volkswagen",
      defaultAssemblyCountries = listOf("Germany", "Mexico", "Slovakia", "Spain", "Russia", "USA", "China"),
      models = listOf(
        m("Golf", 1990, 2026, listOf("Germany", "Mexico", "China")),
        m("Passat", 1993, 2026, listOf("Germany", "USA", "Slovakia", "China")),
        m("Jetta", 1995, 2026, listOf("Mexico", "Germany", "Russia")),
        m("Polo", 1995, 2026, listOf("Spain", "Russia", "South Africa")),
        m("Tiguan", 2007, 2026, listOf("Germany", "Mexico", "Russia", "China")),
        m("Touareg", 2003, 2026, listOf("Slovakia")),
        m("T-Roc", 2018, 2026, listOf("Germany", "China")),
        m("Atlas / Teramont", 2018, 2026, listOf("USA", "China")),
        m("Arteon", 2017, 2025, listOf("Germany")),
        m("Caddy", 2004, 2026, listOf("Germany")),
        m("Transporter / Multivan", 1996, 2026, listOf("Germany"), FuelType.DIESEL),
        m("ID.4", 2021, 2026, listOf("Germany", "USA", "China"), FuelType.ELECTRIC),
        m("ID.6", 2021, 2026, listOf("China"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Porsche",
      defaultAssemblyCountries = listOf("Germany", "Slovakia"),
      models = listOf(
        m("Cayenne", 2003, 2026, listOf("Slovakia", "Germany")),
        m("Macan", 2014, 2026, listOf("Germany")),
        m("Panamera", 2010, 2026, listOf("Germany")),
        m("911", 1990, 2026, listOf("Germany")),
        m("Taycan", 2020, 2026, listOf("Germany"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Opel",
      defaultAssemblyCountries = listOf("Germany", "Spain", "UK", "France"),
      models = listOf(
        m("Astra", 1992, 2026, listOf("Germany", "UK")),
        m("Corsa", 1993, 2026, listOf("Spain", "Germany")),
        m("Insignia", 2009, 2023, listOf("Germany")),
        m("Vectra", 1995, 2008, listOf("Germany", "UK")),
        m("Mokka", 2013, 2026, listOf("France", "Spain")),
        m("Crossland", 2017, 2026, listOf("Spain")),
        m("Grandland", 2018, 2026, listOf("Germany", "France")),
        m("Zafira", 1999, 2026, listOf("Germany", "France")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Skoda",
      defaultAssemblyCountries = listOf("Czechia", "Slovakia", "Russia", "China"),
      models = listOf(
        m("Octavia", 1997, 2026, listOf("Czechia", "Russia", "China")),
        m("Superb", 2002, 2026, listOf("Czechia", "Slovakia", "China")),
        m("Fabia", 2000, 2026, listOf("Czechia")),
        m("Kodiaq", 2017, 2026, listOf("Czechia", "Russia", "China")),
        m("Karoq", 2018, 2026, listOf("Czechia", "Slovakia")),
        m("Rapid", 2012, 2023, listOf("Czechia", "Russia")),
        m("Scala", 2019, 2026, listOf("Czechia")),
        m("Enyaq", 2021, 2026, listOf("Czechia"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "SEAT",
      defaultAssemblyCountries = listOf("Spain", "Czechia", "Germany"),
      models = listOf(
        m("Ibiza", 1996, 2026, listOf("Spain")),
        m("Leon", 2000, 2026, listOf("Spain")),
        m("Ateca", 2016, 2026, listOf("Czechia")),
        m("Arona", 2018, 2026, listOf("Spain")),
        m("Tarraco", 2019, 2025, listOf("Germany")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Renault",
      defaultAssemblyCountries = listOf("France", "Turkey", "Russia", "Spain", "South Korea"),
      models = listOf(
        m("Megane", 1996, 2026, listOf("Turkey", "Spain", "France")),
        m("Clio", 1994, 2026, listOf("Turkey", "France")),
        m("Logan / Symbol", 2005, 2026, listOf("Turkey", "Russia", "France")),
        m("Duster", 2010, 2026, listOf("Russia", "Turkey", "France")),
        m("Kaptur / Captur", 2013, 2026, listOf("Spain", "Russia")),
        m("Koleos", 2008, 2026, listOf("South Korea")),
        m("Talisman", 2016, 2022, listOf("France", "South Korea")),
        m("Fluence", 2010, 2017, listOf("Turkey", "South Korea")),
        m("Austral", 2022, 2026, listOf("Spain")),
        m("Megane E-Tech", 2022, 2026, listOf("France"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Peugeot",
      defaultAssemblyCountries = listOf("France", "Spain", "Slovakia", "China"),
      models = listOf(
        m("208", 2012, 2026, listOf("Slovakia", "France")),
        m("308", 2008, 2026, listOf("France")),
        m("408", 2011, 2026, listOf("France", "China")),
        m("508", 2011, 2026, listOf("France", "China")),
        m("2008", 2013, 2026, listOf("Spain", "France")),
        m("3008", 2009, 2026, listOf("France", "China")),
        m("5008", 2010, 2026, listOf("France")),
        m("Partner / Rifter", 2004, 2026, listOf("Spain", "France")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Citroen",
      defaultAssemblyCountries = listOf("France", "Spain", "Slovakia", "Turkey"),
      models = listOf(
        m("C3", 2002, 2026, listOf("Slovakia", "France")),
        m("C4", 2005, 2026, listOf("Spain", "France")),
        m("C5 Aircross", 2018, 2026, listOf("France")),
        m("C-Elysee", 2013, 2024, listOf("Spain")),
        m("Berlingo", 2004, 2026, listOf("Spain", "France")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Fiat",
      defaultAssemblyCountries = listOf("Turkey", "Italy", "Spain"),
      models = listOf(
        m("Egea / Tipo", 2016, 2026, listOf("Turkey")),
        m("500", 2007, 2026, listOf("Italy", "Mexico")),
        m("Doblo", 2001, 2026, listOf("Turkey", "Spain")),
        m("Fiorino", 2008, 2025, listOf("Turkey")),
        m("Linea", 2007, 2018, listOf("Turkey")),
        m("Panda", 2004, 2026, listOf("Italy")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Alfa Romeo",
      defaultAssemblyCountries = listOf("Italy"),
      models = listOf(
        m("Giulia", 2016, 2026, listOf("Italy")),
        m("Stelvio", 2017, 2026, listOf("Italy")),
        m("Tonale", 2022, 2026, listOf("Italy")),
        m("Giulietta", 2010, 2020, listOf("Italy")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Volvo",
      defaultAssemblyCountries = listOf("Sweden", "China", "USA"),
      models = listOf(
        m("S60", 2001, 2026, listOf("USA", "Sweden", "China")),
        m("S90", 2017, 2026, listOf("China", "Sweden")),
        m("XC40", 2018, 2026, listOf("Sweden", "China")),
        m("XC60", 2009, 2026, listOf("Sweden", "China")),
        m("XC90", 2003, 2026, listOf("Sweden")),
        m("V60", 2011, 2026, listOf("Sweden")),
        m("EX30", 2024, 2026, listOf("China", "Sweden"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Land Rover",
      defaultAssemblyCountries = listOf("UK", "Slovakia"),
      models = listOf(
        m("Range Rover", 1995, 2026, listOf("UK")),
        m("Range Rover Sport", 2005, 2026, listOf("UK")),
        m("Range Rover Velar", 2018, 2026, listOf("UK")),
        m("Range Rover Evoque", 2012, 2026, listOf("UK", "China")),
        m("Discovery", 1998, 2026, listOf("Slovakia", "UK")),
        m("Defender", 2000, 2026, listOf("Slovakia", "UK")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Jaguar",
      defaultAssemblyCountries = listOf("UK"),
      models = listOf(
        m("XE", 2015, 2024, listOf("UK")),
        m("XF", 2008, 2024, listOf("UK")),
        m("F-PACE", 2016, 2026, listOf("UK")),
        m("I-PACE", 2018, 2025, listOf("UK"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Nissan",
      defaultAssemblyCountries = listOf("Japan", "USA", "UK", "Mexico", "Thailand", "Russia"),
      models = listOf(
        m("Altima", 1998, 2026, listOf("USA", "Japan")),
        m("Sentra", 2000, 2026, listOf("Mexico", "USA")),
        m("Sunny / Versa", 2000, 2026, listOf("Mexico", "Japan", "India", "Thailand")),
        m("Maxima", 1995, 2023, listOf("USA", "Japan")),
        m("Qashqai", 2007, 2026, listOf("UK", "Russia", "Japan")),
        m("X-Trail / Rogue", 2001, 2026, listOf("Japan", "USA", "Russia")),
        m("Juke", 2010, 2026, listOf("UK", "Japan")),
        m("Kicks", 2017, 2026, listOf("Mexico", "Thailand")),
        m("Patrol / Armada", 1997, 2026, listOf("Japan")),
        m("Pathfinder", 2000, 2026, listOf("USA", "Japan")),
        m("Murano", 2003, 2026, listOf("USA", "Japan", "Russia")),
        m("Tiida", 2004, 2020, listOf("Japan", "Mexico")),
        m("Leaf", 2011, 2026, listOf("Japan", "UK", "USA"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Infiniti",
      defaultAssemblyCountries = listOf("Japan", "USA", "Mexico"),
      models = listOf(
        m("Q50", 2014, 2024, listOf("Japan")),
        m("Q60", 2017, 2022, listOf("Japan")),
        m("QX50", 2014, 2025, listOf("Mexico", "Japan")),
        m("QX60", 2014, 2026, listOf("USA")),
        m("QX80", 2014, 2026, listOf("Japan")),
        m("FX / QX70", 2003, 2017, listOf("Japan")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Honda",
      defaultAssemblyCountries = listOf("Japan", "USA", "Canada", "UK", "Thailand", "Turkey"),
      models = listOf(
        m("Civic", 1992, 2026, listOf("Japan", "USA", "Canada", "Turkey", "UK")),
        m("Accord", 1994, 2026, listOf("USA", "Japan", "Thailand")),
        m("CR-V", 1997, 2026, listOf("Japan", "USA", "Canada", "UK")),
        m("HR-V", 2014, 2026, listOf("Japan", "Mexico", "Thailand")),
        m("Pilot", 2003, 2026, listOf("USA")),
        m("City", 2008, 2026, listOf("Thailand", "India")),
        m("Fit / Jazz", 2001, 2026, listOf("Japan", "China")),
        m("Odyssey", 1999, 2026, listOf("USA", "Japan")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Mazda",
      defaultAssemblyCountries = listOf("Japan", "Mexico", "USA", "Thailand"),
      models = listOf(
        m("Mazda3", 2004, 2026, listOf("Japan", "Mexico", "Thailand")),
        m("Mazda6", 2003, 2024, listOf("Japan")),
        m("CX-3", 2015, 2026, listOf("Japan", "Thailand")),
        m("CX-30", 2020, 2026, listOf("Japan", "Mexico")),
        m("CX-5", 2012, 2026, listOf("Japan", "China")),
        m("CX-50", 2023, 2026, listOf("USA")),
        m("CX-9", 2007, 2023, listOf("Japan")),
        m("CX-90", 2024, 2026, listOf("Japan")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Subaru",
      defaultAssemblyCountries = listOf("Japan", "USA"),
      models = listOf(
        m("Forester", 1997, 2026, listOf("Japan")),
        m("Outback", 1996, 2026, listOf("USA", "Japan")),
        m("XV / Crosstrek", 2012, 2026, listOf("Japan", "USA")),
        m("Impreza", 1993, 2026, listOf("Japan", "USA")),
        m("Legacy", 1995, 2025, listOf("USA", "Japan")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Mitsubishi",
      defaultAssemblyCountries = listOf("Japan", "Thailand", "Russia"),
      models = listOf(
        m("Outlander", 2003, 2026, listOf("Japan", "Russia")),
        m("Pajero / Montero", 1991, 2021, listOf("Japan")),
        m("Pajero Sport", 2008, 2026, listOf("Thailand", "Russia")),
        m("ASX / Outlander Sport", 2010, 2026, listOf("Japan", "USA")),
        m("Eclipse Cross", 2018, 2026, listOf("Japan")),
        m("Lancer", 1996, 2017, listOf("Japan")),
        m("L200 / Triton", 1996, 2026, listOf("Thailand"), FuelType.DIESEL),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Suzuki",
      defaultAssemblyCountries = listOf("Japan", "Hungary", "India", "Thailand"),
      models = listOf(
        m("Vitara", 1998, 2026, listOf("Hungary", "Japan")),
        m("Grand Vitara", 1998, 2026, listOf("Japan", "India")),
        m("Swift", 2005, 2026, listOf("Japan", "Hungary", "India")),
        m("Jimny", 1998, 2026, listOf("Japan", "India")),
        m("SX4 / S-Cross", 2006, 2026, listOf("Hungary", "Japan")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Ford",
      defaultAssemblyCountries = listOf("USA", "Germany", "Turkey", "Spain", "Mexico", "Canada", "Thailand"),
      models = listOf(
        m("Focus", 1998, 2025, listOf("Germany", "USA", "China")),
        m("Fusion / Mondeo", 1996, 2026, listOf("Mexico", "Spain", "USA", "China")),
        m("Fiesta", 1996, 2023, listOf("Germany", "Mexico")),
        m("Taurus", 1996, 2026, listOf("USA", "China")),
        m("Mustang", 1994, 2026, listOf("USA")),
        m("Escape / Kuga", 2001, 2026, listOf("USA", "Spain")),
        m("Edge", 2007, 2024, listOf("Canada", "China")),
        m("Explorer", 1995, 2026, listOf("USA", "China")),
        m("Expedition", 1997, 2026, listOf("USA")),
        m("F-150", 1997, 2026, listOf("USA")),
        m("Ranger", 1998, 2026, listOf("Thailand", "South Africa", "USA"), FuelType.DIESEL),
        m("Transit / Tourneo", 2000, 2026, listOf("Turkey", "USA"), FuelType.DIESEL),
        m("Bronco", 2021, 2026, listOf("USA")),
        m("Mustang Mach-E", 2021, 2026, listOf("Mexico"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Chevrolet",
      defaultAssemblyCountries = listOf("USA", "Mexico", "South Korea", "China", "Canada"),
      models = listOf(
        m("Cruze", 2009, 2020, listOf("South Korea", "USA", "Russia")),
        m("Malibu", 2004, 2025, listOf("USA", "South Korea", "China")),
        m("Aveo / Sonic", 2004, 2024, listOf("South Korea", "Mexico")),
        m("Trax / Tracker", 2013, 2026, listOf("South Korea", "Mexico", "China")),
        m("Equinox", 2005, 2026, listOf("Mexico", "Canada")),
        m("Captiva", 2007, 2026, listOf("South Korea", "China")),
        m("Traverse", 2009, 2026, listOf("USA")),
        m("Tahoe", 1995, 2026, listOf("USA")),
        m("Suburban", 1995, 2026, listOf("USA")),
        m("Silverado", 1999, 2026, listOf("USA", "Mexico", "Canada")),
        m("Camaro", 2010, 2024, listOf("USA", "Canada")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "GMC",
      defaultAssemblyCountries = listOf("USA", "Mexico"),
      models = listOf(
        m("Terrain", 2010, 2026, listOf("Mexico")),
        m("Acadia", 2007, 2026, listOf("USA")),
        m("Yukon", 1995, 2026, listOf("USA")),
        m("Sierra", 1999, 2026, listOf("USA", "Mexico")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Cadillac",
      defaultAssemblyCountries = listOf("USA", "China"),
      models = listOf(
        m("CT5", 2020, 2026, listOf("USA", "China")),
        m("XT4", 2019, 2026, listOf("USA")),
        m("XT5", 2017, 2026, listOf("USA", "China")),
        m("Escalade", 1999, 2026, listOf("USA")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Jeep",
      defaultAssemblyCountries = listOf("USA", "Italy", "Mexico"),
      models = listOf(
        m("Grand Cherokee", 1993, 2026, listOf("USA")),
        m("Wrangler", 1997, 2026, listOf("USA")),
        m("Compass", 2007, 2026, listOf("Mexico", "Italy", "India")),
        m("Renegade", 2015, 2025, listOf("Italy")),
        m("Cherokee", 2014, 2023, listOf("USA")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Dodge",
      defaultAssemblyCountries = listOf("USA", "Canada", "Mexico"),
      models = listOf(
        m("Charger", 2006, 2026, listOf("Canada")),
        m("Challenger", 2008, 2023, listOf("Canada")),
        m("Durango", 2004, 2026, listOf("USA")),
        m("RAM 1500", 2002, 2026, listOf("USA", "Mexico")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Tesla",
      defaultAssemblyCountries = listOf("USA", "China", "Germany"),
      typicalFuelType = FuelType.ELECTRIC,
      models = listOf(
        m("Model 3", 2017, 2026, listOf("USA", "China"), FuelType.ELECTRIC),
        m("Model Y", 2020, 2026, listOf("USA", "China", "Germany"), FuelType.ELECTRIC),
        m("Model S", 2012, 2026, listOf("USA"), FuelType.ELECTRIC),
        m("Model X", 2016, 2026, listOf("USA"), FuelType.ELECTRIC),
        m("Cybertruck", 2024, 2026, listOf("USA"), FuelType.ELECTRIC),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "BYD",
      defaultAssemblyCountries = listOf("China", "Thailand", "Hungary"),
      typicalFuelType = FuelType.ELECTRIC,
      models = listOf(
        m("Atto 3 / Yuan Plus", 2022, 2026, listOf("China", "Thailand"), FuelType.ELECTRIC),
        m("Seal", 2022, 2026, listOf("China"), FuelType.ELECTRIC),
        m("Dolphin", 2021, 2026, listOf("China", "Thailand"), FuelType.ELECTRIC),
        m("Han", 2020, 2026, listOf("China"), FuelType.ELECTRIC),
        m("Song Plus DM-i", 2021, 2026, listOf("China"), FuelType.PLUG_IN_HYBRID),
        m("Destroyer 05 / Chazor", 2022, 2026, listOf("China"), FuelType.PLUG_IN_HYBRID),
        m("Qin Plus", 2021, 2026, listOf("China"), FuelType.PLUG_IN_HYBRID),
        m("Tang", 2021, 2026, listOf("China"), FuelType.PLUG_IN_HYBRID),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Chery",
      defaultAssemblyCountries = listOf("China"),
      models = listOf(
        m("Tiggo 4 Pro", 2020, 2026, listOf("China")),
        m("Tiggo 7 Pro", 2020, 2026, listOf("China")),
        m("Tiggo 8 Pro", 2020, 2026, listOf("China")),
        m("Arrizo 8", 2022, 2026, listOf("China")),
        m("Omoda C5", 2022, 2026, listOf("China")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Geely",
      defaultAssemblyCountries = listOf("China"),
      models = listOf(
        m("Coolray", 2019, 2026, listOf("China")),
        m("Monjaro / Xingyue L", 2021, 2026, listOf("China")),
        m("Emgrand", 2016, 2026, listOf("China")),
        m("Tugella", 2020, 2026, listOf("China")),
        m("Atlas Pro", 2021, 2026, listOf("China")),
        m("Okavango", 2021, 2026, listOf("China")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Changan",
      defaultAssemblyCountries = listOf("China"),
      models = listOf(
        m("CS35 Plus", 2019, 2026, listOf("China")),
        m("CS55 Plus", 2020, 2026, listOf("China")),
        m("CS75 Plus", 2019, 2026, listOf("China")),
        m("CS95", 2019, 2026, listOf("China")),
        m("UNI-K", 2021, 2026, listOf("China")),
        m("UNI-V", 2022, 2026, listOf("China")),
        m("Eado Plus", 2020, 2026, listOf("China")),
        m("Deepal S07", 2023, 2026, listOf("China"), FuelType.PLUG_IN_HYBRID),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Haval",
      defaultAssemblyCountries = listOf("China", "Russia", "Thailand"),
      models = listOf(
        m("Jolion", 2021, 2026, listOf("China", "Russia")),
        m("H6", 2014, 2026, listOf("China", "Thailand")),
        m("Dargo", 2021, 2026, listOf("China", "Russia")),
        m("F7", 2019, 2025, listOf("China", "Russia")),
      ),
    ),
    CatalogMakeSpec(
      manufacturer = "Lada",
      defaultAssemblyCountries = listOf("Russia"),
      models = listOf(
        m("Vesta", 2015, 2026, listOf("Russia")),
        m("Granta", 2011, 2026, listOf("Russia")),
        m("Niva Legend", 1990, 2026, listOf("Russia")),
        m("Niva Travel", 2021, 2026, listOf("Russia")),
        m("Largus", 2012, 2026, listOf("Russia")),
        m("Priora", 2007, 2018, listOf("Russia")),
      ),
    ),
  )

  val catalog: List<CatalogMakeSpec> by lazy {
    val combined = baseCatalog +
      VehicleCatalogExtensions.extraCatalogMakes +
      VehicleCatalogGlobalAdditions.additionalMakes
    val extraByMake = VehicleCatalogGlobalAdditions.additionalModelsForExistingMakes
    combined.map { make ->
      val additions = extraByMake[make.manufacturer].orEmpty()
      if (additions.isEmpty()) {
        make
      } else {
        val seen = make.models.map { it.name.trim().lowercase() }.toMutableSet()
        val mergedModels = buildList {
          addAll(make.models)
          addAll(additions.filter { seen.add(it.name.trim().lowercase()) })
        }
        make.copy(models = mergedModels)
      }
    }
  }

  val makes: List<QuickPickVehicleSpec> by lazy {
    catalog.map { make ->
      QuickPickVehicleSpec(
        manufacturer = make.manufacturer,
        models = make.models.map { it.name },
        typicalFuelType = make.typicalFuelType,
      )
    }
  }

  fun findMakeSpec(make: String): CatalogMakeSpec? {
    val clean = make.trim()
    return catalog.firstOrNull { it.manufacturer.equals(clean, ignoreCase = true) }
  }

  fun findModelSpec(make: String, model: String): CatalogModelSpec? {
    val cleanModel = model.trim()
    return findMakeSpec(make)?.models?.firstOrNull { it.name.equals(cleanModel, ignoreCase = true) }
  }

  fun modelsForMake(make: String): List<String> =
    findMakeSpec(make)?.models?.map { it.name }.orEmpty()

  fun yearsFor(make: String, model: String): List<Int> {
    val modelSpec = findModelSpec(make, model)
    val minY = modelSpec?.minYear ?: 1985
    val maxY = modelSpec?.maxYear ?: 2026
    return (maxY downTo minY).toList()
  }

  fun assemblyCountriesFor(make: String, model: String): List<String> {
    val modelSpec = findModelSpec(make, model)
    if (modelSpec != null && modelSpec.assemblyCountries.isNotEmpty()) {
      return modelSpec.assemblyCountries
    }
    return findMakeSpec(make)?.defaultAssemblyCountries ?: ALL_ASSEMBLY_COUNTRIES
  }

  /**
   * Countries offered in the "production / assembly country" picker: only where this make/model
   * is built (catalog data). Falls back to the brand's production countries when the model is
   * unknown, and to nothing until a make is chosen. A previously saved value that is no longer
   * in the list is kept so editing an older vehicle never silently drops it.
   */
  fun productionCountryOptions(make: String, model: String, current: String = ""): List<String> {
    if (make.isBlank()) return emptyList()
    val base = if (model.isBlank()) {
      findMakeSpec(make)?.defaultAssemblyCountries ?: ALL_ASSEMBLY_COUNTRIES
    } else {
      assemblyCountriesFor(make, model)
    }
    val saved = current.trim()
    return if (saved.isNotEmpty() && base.none { it.equals(saved, ignoreCase = true) }) {
      listOf(saved) + base
    } else {
      base
    }.distinct()
  }

  fun typicalFuelFor(make: String, model: String): FuelType {
    return findModelSpec(make, model)?.typicalFuelType
      ?: findMakeSpec(make)?.typicalFuelType
      ?: FuelType.PETROL
  }

  fun resolveModelSpecs(
    make: String,
    model: String,
    modelYear: Int? = null,
    fuelOverride: FuelType? = null,
    transmissionOverride: TransmissionType? = null,
  ): ResolvedModelSpecs? = VehicleCatalogExtensions.resolveModelSpecs(
    manufacturer = make,
    model = model,
    modelYear = modelYear,
    fuelOverride = fuelOverride,
    transmissionOverride = transmissionOverride,
  )
}
