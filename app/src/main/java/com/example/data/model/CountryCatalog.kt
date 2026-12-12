package com.example.data.model

data class CountryOption(
    val name: String,
    val flag: String,
    val code: String
)

object CountryCatalog {
    val countries = listOf(
        CountryOption("Cambodia", "🇰🇭", "KH"),
        CountryOption("Malaysia", "🇲🇾", "MY"),
        CountryOption("United States", "🇺🇸", "US"),
        CountryOption("United Kingdom", "🇬🇧", "GB"),
        CountryOption("Canada", "🇨🇦", "CA"),
        CountryOption("Australia", "🇦🇺", "AU"),
        CountryOption("Japan", "🇯🇵", "JP"),
        CountryOption("South Korea", "🇰🇷", "KR"),
        CountryOption("Thailand", "🇹🇭", "TH"),
        CountryOption("Vietnam", "🇻🇳", "VN"),
        CountryOption("Singapore", "🇸🇬", "SG"),
        CountryOption("India", "🇮🇳", "IN"),
        CountryOption("Philippines", "🇵🇭", "PH"),
        CountryOption("Indonesia", "🇮🇩", "ID"),
        CountryOption("New Zealand", "🇳🇿", "NZ"),
        CountryOption("France", "🇫🇷", "FR"),
        CountryOption("Germany", "🇩🇪", "DE"),
        CountryOption("China", "🇨🇳", "CN"),
        CountryOption("Taiwan", "🇹🇼", "TW"),
        CountryOption("Netherlands", "🇳🇱", "NL"),
        CountryOption("Switzerland", "🇨🇭", "CH"),
        CountryOption("Sweden", "🇸🇪", "SE"),
        CountryOption("Norway", "🇳🇴", "NO"),
        CountryOption("Finland", "🇫🇮", "FI"),
        CountryOption("Denmark", "🇩🇰", "DK"),
        CountryOption("Ireland", "🇮🇪", "IE"),
        CountryOption("Italy", "🇮🇹", "IT"),
        CountryOption("Spain", "🇪🇸", "ES"),
        CountryOption("Brazil", "🇧🇷", "BR"),
        CountryOption("Mexico", "🇲🇽", "MX")
    )

    val avatars = listOf(
        "👨‍🎓",
        "👩‍🎓",
        "🧑‍💻",
        "👨‍🔬",
        "👩‍🔬",
        "🧑‍🏫",
        "👨‍💼",
        "👩‍💼",
        "🌍",
        "📚"
    )

    val scholarshipGoals = listOf(
        "Fulbright / Chevening Scholarship",
        "Erasmus Mundus (Europe)",
        "Australia Awards Scholarship",
        "MEXT Scholarship (Japan)",
        "KGSP Global Korea Scholarship",
        "Chinese Government Scholarship (CSC)",
        "New Zealand ASEAN Scholarship",
        "DAAD Scholarship (Germany)",
        "Vanier CGS (Canada)",
        "General International Scholarship"
    )

    val academicFields = listOf(
        "Computer Science",
        "Engineering",
        "Medicine & Healthcare",
        "Education & Pedagogy",
        "Business & Management",
        "Economics & Finance",
        "Law & International Relations",
        "Social Science",
        "Scientific Research",
        "Arts & Humanities",
        "Technology & AI"
    )
}
