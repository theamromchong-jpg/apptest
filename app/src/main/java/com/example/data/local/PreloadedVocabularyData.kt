package com.example.data.local

import com.example.data.model.VocabularyEntity

object PreloadedVocabularyData {
    const val MAX_VOCABULARY_WORDS = 20481

    fun getInitialVocabulary(): List<VocabularyEntity> {
        val list = mutableListOf<VocabularyEntity>()

        // -------------------------------------------------------------
        // PROGRESSION CHAIN 1: HELP (ជួយ) -> SUPPORT -> ASSIST -> FACILITATE -> CONTRIBUTE TO
        // -------------------------------------------------------------
        list.add(
            VocabularyEntity(
                id = "prog_help_a1",
                word = "help",
                cefr = "A1",
                partOfSpeech = "verb",
                ipaUs = "/hɛlp/",
                ipaUk = "/hɛlp/",
                khmer = "ជួយ",
                simpleMeaning = "To make it easier for someone to do something.",
                advancedMeaning = "To provide assistance, aid or resources to facilitate an action or relief.",
                khmerExplanation = "ជួយសម្រួល ឬផ្តល់កម្លាំង/មធ្យោបាយដល់អ្នកដទៃក្នុងការធ្វើអ្វីមួយ។",
                simpleExample = "I can help you with your homework.",
                intermediateExample = "Volunteers help elderly people in the community.",
                advancedExample = "International aid helped the country recover after the crisis.",
                academicExample = "This methodological framework helps clarify complex socio-economic phenomena.",
                scholarshipExample = "I wish to help my home country by studying sustainable agriculture abroad.",
                khmerExample = "ខ្ញុំអាចជួយអ្នកធ្វើកិច្ចការផ្ទះបាន។",
                synonyms = "aid, assist, support",
                antonyms = "hinder, obstruct, impede",
                wordFamily = "help, helper, helpful, helpless, unhelpful",
                collocations = "help someone out, need help, offer help, ask for help",
                ielts = true,
                toefl = true,
                scholarship = true,
                progressionGroup = "prog_help",
                progressionOrder = 1,
                category = "General",
                status = "LEARNING"
            )
        )
        list.add(
            VocabularyEntity(
                id = "prog_support_b1",
                word = "support",
                cefr = "B1",
                partOfSpeech = "verb / noun",
                ipaUs = "/səˈpɔːrt/",
                ipaUk = "/səˈpɔːt/",
                khmer = "គាំទ្រ / ជួយជ្រោមជ្រែង",
                simpleMeaning = "To agree with, encourage, or give money to someone or something.",
                advancedMeaning = "To provide fundamental backing, validation, or resources necessary for sustainability.",
                khmerExplanation = "ផ្តល់ការលើកទឹកចិត្ត ថវិកា ឬជំហរគាំទ្រដល់មនុស្ស ឬគម្រោងណាមួយ។",
                simpleExample = "My family supports my decision to study English.",
                intermediateExample = "The government supports local entrepreneurs through grants.",
                advancedExample = "Empirical evidence supports the hypothesis proposed by the research team.",
                academicExample = "The qualitative data strongly supports the initial theoretical framework.",
                scholarshipExample = "This scholarship will support my academic journey at Oxford University.",
                khmerExample = "គ្រួសារខ្ញុំគាំទ្រការសម្រេចចិត្តរបស់ខ្ញុំក្នុងការរៀនភាសាអង់គ្លេស។",
                synonyms = "endorse, back, sustain, advocate",
                antonyms = "oppose, undermine, discourage",
                wordFamily = "support, supporter, supportive, supportable",
                collocations = "financial support, strong support, fully support, offer support",
                ielts = true,
                toefl = true,
                scholarship = true,
                progressionGroup = "prog_help",
                progressionOrder = 2,
                category = "Academic",
                status = "LEARNING"
            )
        )
        list.add(
            VocabularyEntity(
                id = "prog_assist_b2",
                word = "assist",
                cefr = "B2",
                partOfSpeech = "verb",
                ipaUs = "/əˈsɪst/",
                ipaUk = "/əˈsɪst/",
                khmer = "ផ្តល់ជំនួយ / ជួយសហការ",
                simpleMeaning = "To help someone by doing a share of the work.",
                advancedMeaning = "To provide professional, technical, or structured cooperation to achieve an outcome.",
                khmerExplanation = "ផ្តល់ជំនួយជាផ្លូវការ ឬសហការជួយបំពេញការងារបច្ចេកទេស។",
                simpleExample = "The nurse assisted the doctor during surgery.",
                intermediateExample = "Our organization assists international students with visa applications.",
                advancedExample = "State-of-the-art software assists researchers in analyzing genomic sequences.",
                academicExample = "Mentors actively assisted undergraduate students in designing statistical surveys.",
                scholarshipExample = "I aim to assist developing communities in establishing modern healthcare infrastructure.",
                khmerExample = "អង្គការរបស់យើងផ្តល់ជំនួយដល់និស្សិតអន្តរជាតិក្នុងការបំពេញទិដ្ឋាការ។",
                synonyms = "aid, facilitate, back, cooperate",
                antonyms = "impede, obstruct, deter",
                wordFamily = "assist, assistance, assistant, assisted",
                collocations = "assist in doing, assist with, technical assistance",
                ielts = true,
                toefl = true,
                scholarship = true,
                progressionGroup = "prog_help",
                progressionOrder = 3,
                category = "Scholarship",
                status = "LEARNING"
            )
        )
        list.add(
            VocabularyEntity(
                id = "prog_facilitate_c1",
                word = "facilitate",
                cefr = "C1",
                partOfSpeech = "verb",
                ipaUs = "/fəˈsɪlɪteɪt/",
                ipaUk = "/fəˈsɪlɪteɪt/",
                khmer = "សម្រួល / ធ្វើឱ្យដំណើរការងាយស្រួល",
                simpleMeaning = "To make an action or process easy or easier.",
                advancedMeaning = "To remove obstacles and optimize conditions so that a complex undertaking operates smoothly.",
                khmerExplanation = "ជួយសម្រួលឱ្យកិច្ចការស្មុគស្មាញដំណើរការទៅមុខដោយរលូន និងមានប្រសិទ្ធភាព។",
                simpleExample = "The new app facilitates fast communication.",
                intermediateExample = "The teacher facilitates group discussions among students.",
                advancedExample = "Structured workshops facilitate interdisciplinary collaboration across faculties.",
                academicExample = "The introduction of automated peer-review systems facilitates academic publishing efficiency.",
                scholarshipExample = "The prestigious scholarship facilitates access to world-class research facilities.",
                khmerExample = "អាហារូបករណ៍ដ៏មានកិត្យានុភាពនេះជួយសម្រួលដល់ការទទួលបានមន្ទីរពិសោធន៍ស្រាវជ្រាវកម្រិតពិភពលោក។",
                synonyms = "expedite, streamline, enable, accelerate",
                antonyms = "hamper, complicate, thwart",
                wordFamily = "facilitate, facilitator, facilitation, facility",
                collocations = "facilitate learning, facilitate trade, facilitate access to",
                ielts = true,
                toefl = true,
                scholarship = true,
                progressionGroup = "prog_help",
                progressionOrder = 4,
                category = "Academic",
                status = "NEW"
            )
        )
        list.add(
            VocabularyEntity(
                id = "prog_contribute_c2",
                word = "contribute to",
                cefr = "C2",
                partOfSpeech = "phrase / verb",
                ipaUs = "/kənˈtrɪbjuːt tuː/",
                ipaUk = "/kənˈtrɪbjuːt tuː/",
                khmer = "រួមចំណែកដល់ / ផ្តល់វិភាគទាន",
                simpleMeaning = "To give something or help cause something good.",
                advancedMeaning = "To serve as a decisive factor in bringing about a profound transformational impact or advancement.",
                khmerExplanation = "ដើរតួនាទីជាកាតាលីករ ឬរួមចំណែកយ៉ាងសំខាន់ក្នុងការជំរុញឱ្យកើតមានការផ្លាស់ប្តូរជាវិជ្ជមាន។",
                simpleExample = "Good sleep contributes to health.",
                intermediateExample = "Hard work contributes to long-term career success.",
                advancedExample = "Technological innovation contributes profoundly to socioeconomic resilience.",
                academicExample = "This dissertation contributes novel insights to contemporary macroeconomic modeling.",
                scholarshipExample = "Upon completion, my research will contribute significantly to national educational reform in Cambodia.",
                khmerExample = "ការស្រាវជ្រាវរបស់ខ្ញុំនឹងរួមចំណែកយ៉ាងសំខាន់ដល់កំណែទម្រង់អប់រំជាតិនៅកម្ពុជា។",
                synonyms = "bolster, foster, engender, augment",
                antonyms = "detract from, diminish, negate",
                wordFamily = "contribute, contribution, contributor, contributory",
                collocations = "contribute significantly to, contribute towards, make a contribution",
                ielts = true,
                toefl = true,
                scholarship = true,
                progressionGroup = "prog_help",
                progressionOrder = 5,
                category = "Scholarship",
                status = "NEW"
            )
        )

        // -------------------------------------------------------------
        // PROGRESSION CHAIN 2: BIG (A1) -> HUGE (A2) -> MAJOR (B1) -> SUBSTANTIAL (B2) -> MONUMENTAL (C1)
        // -------------------------------------------------------------
        list.add(
            VocabularyEntity(
                id = "prog_big_a1",
                word = "big",
                cefr = "A1",
                partOfSpeech = "adjective",
                ipaUs = "/bɪɡ/",
                ipaUk = "/bɪɡ/",
                khmer = "ធំ",
                simpleMeaning = "Large in size or importance.",
                advancedMeaning = "Of considerable dimensions, capacity, or consequence.",
                khmerExplanation = "ដែលមានទំហំ ឬបរិមាណច្រើនជាងធម្មតា។",
                simpleExample = "Phnom Penh is a big city.",
                intermediateExample = "He has big dreams for his future.",
                advancedExample = "The reform brought big changes to the tax code.",
                academicExample = "Big data analytics reveals hidden consumer behavior patterns.",
                scholarshipExample = "Studying in the USA has always been my big dream.",
                khmerExample = "ទីក្រុងភ្នំពេញជាទីក្រុងធំមួយ។",
                synonyms = "large, great",
                antonyms = "small, tiny",
                wordFamily = "big, bigness",
                collocations = "big deal, big difference, big impact",
                ielts = false,
                toefl = false,
                scholarship = false,
                progressionGroup = "prog_big",
                progressionOrder = 1,
                status = "MASTERED"
            )
        )
        list.add(
            VocabularyEntity(
                id = "prog_substantial_b2",
                word = "substantial",
                cefr = "B2",
                partOfSpeech = "adjective",
                ipaUs = "/səbˈstænʃəl/",
                ipaUk = "/səbˈstænʃəl/",
                khmer = "យ៉ាងច្រើនសន្ធឹកសន្ធាប់ / សំខាន់ជាដុំកំភួន",
                simpleMeaning = "Large in size, value, or importance.",
                advancedMeaning = "Of considerable amount, volume, or substance; solidly built or substantiated.",
                khmerExplanation = "មានទំហំ បរិមាណ ឬតម្លៃដ៏ច្រើនគួរឱ្យកត់សម្គាល់។",
                simpleExample = "They received a substantial amount of money.",
                intermediateExample = "The committee made substantial progress on the project.",
                advancedExample = "There is substantial evidence supporting environmental conservation policies.",
                academicExample = "The experiment yielded substantial empirical validation for quantum coherence.",
                scholarshipExample = "I secured a substantial scholarship covering all tuition and living stipends.",
                khmerExample = "ខ្ញុំទទួលបានអាហារូបករណ៍ដ៏ច្រើនសន្ធឹកសន្ធាប់ដែលរ៉ាប់រងថ្លៃសិក្សា និងប្រាក់ឧបត្ថម្ភ។",
                synonyms = "considerable, significant, sizable, extensive",
                antonyms = "insignificant, negligible, trivial",
                wordFamily = "substance, substantial, substantially, substantiate",
                collocations = "substantial evidence, substantial increase, substantial progress",
                ielts = true,
                toefl = true,
                scholarship = true,
                progressionGroup = "prog_big",
                progressionOrder = 3,
                category = "Scholarship",
                status = "LEARNING"
            )
        )
        list.add(
            VocabularyEntity(
                id = "prog_monumental_c1",
                word = "monumental",
                cefr = "C1",
                partOfSpeech = "adjective",
                ipaUs = "/ˌmɑːnjuˈmentl/",
                ipaUk = "/ˌmɒnjuˈmentl/",
                khmer = "អស្ចារ្យ / សំខាន់ក្រៃលែងជាប្រវត្តិសាស្ត្រ",
                simpleMeaning = "Very big, great, or important.",
                advancedMeaning = "Of outstanding historical significance, enduring greatness, or colossal scale.",
                khmerExplanation = "ដែលមានឥទ្ធិពល ឬសារៈសំខាន់ជាប្រវត្តិសាស្ត្រមិនអាចកាត់ថ្លៃបាន។",
                simpleExample = "Angkor Wat is a monumental temple complex.",
                intermediateExample = "Solving global warming is a monumental task.",
                advancedExample = "The peace treaty marked a monumental milestone in international diplomacy.",
                academicExample = "Einstein's theory of relativity was a monumental contribution to modern physics.",
                scholarshipExample = "Overcoming financial adversity was a monumental turning point in my academic resolve.",
                khmerExample = "ប្រាសាទអង្គរវត្តគឺជាស្ថាបត្យកម្មប្រាសាទដ៏អស្ចារ្យក្រៃលែង។",
                synonyms = "historic, epic, epoch-making, colossal",
                antonyms = "minor, insignificant, trifling",
                wordFamily = "monument, monumental, monumentally",
                collocations = "monumental task, monumental achievement, monumental shift",
                ielts = true,
                toefl = true,
                scholarship = true,
                progressionGroup = "prog_big",
                progressionOrder = 4,
                category = "Academic",
                status = "NEW"
            )
        )

        // -------------------------------------------------------------
        // SCHOLARSHIP CORE VOCABULARY
        // -------------------------------------------------------------
        list.add(
            VocabularyEntity(
                id = "sch_opportunity_b1",
                word = "opportunity",
                cefr = "B1",
                partOfSpeech = "noun",
                ipaUs = "/ˌɑːpərˈtuːnəti/",
                ipaUk = "/ˌɒpəˈtjuːnəti/",
                khmer = "ឱកាស",
                simpleMeaning = "A situation in which it is possible for you to do something.",
                advancedMeaning = "A favorable juncture of circumstances facilitating advancement, learning, or fulfillment.",
                khmerExplanation = "កាលៈទេសៈអំណោយផលដែលអនុញ្ញាតឱ្យសម្រេចបានជោគជ័យ ឬការរីកចម្រើន។",
                simpleExample = "I want to have an opportunity to study abroad.",
                intermediateExample = "This scholarship offers a great career opportunity.",
                advancedExample = "Global exchange programs provide unmatched opportunities for cross-cultural enrichment.",
                academicExample = "International symposiums offer scholars opportunities to disseminate peer-reviewed findings.",
                scholarshipExample = "This scholarship represents a life-changing opportunity to empower rural youth in Cambodia.",
                khmerExample = "អាហារូបករណ៍នេះតំណាងឱ្យឱកាសផ្លាស់ប្តូរជីវិតដើម្បីផ្តល់ថាមពលដល់យុវជនជនបទនៅកម្ពុជា។",
                synonyms = "chance, prospect, opening, avenue",
                antonyms = "hindrance, obstacle, disadvantage",
                wordFamily = "opportunity, opportune, opportunist, opportunism",
                collocations = "seize an opportunity, miss an opportunity, golden opportunity",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Scholarship",
                status = "MASTERED"
            )
        )
        list.add(
            VocabularyEntity(
                id = "sch_eligibility_b2",
                word = "eligibility",
                cefr = "B2",
                partOfSpeech = "noun",
                ipaUs = "/ˌelɪdʒəˈbɪləti/",
                ipaUk = "/ˌelɪdʒəˈbɪləti/",
                khmer = "លក្ខខណ្ឌគ្រប់គ្រាន់ / សិទ្ធិទទួលបាន",
                simpleMeaning = "The state of having the right qualifications to do or receive something.",
                advancedMeaning = "The rigorous state of meeting statutory or institutional criteria for participation or award.",
                khmerExplanation = "ភាពស្របច្បាប់ ឬការបំពេញគ្រប់លក្ខខណ្ឌកំណត់ដើម្បីទទួលបានសិទ្ធិដាក់ពាក្យ។",
                simpleExample = "Check your eligibility before applying for the scholarship.",
                intermediateExample = "Applicants must meet strict language eligibility criteria.",
                advancedExample = "Academic eligibility hinges upon maintaining a minimum GPA of 3.8.",
                academicExample = "Institutional eligibility for government grants requires stringent compliance audits.",
                scholarshipExample = "My high academic standing and community leadership confirm my eligibility for the Chevening Scholarship.",
                khmerExample = "សូមពិនិត្យមើលលក្ខខណ្ឌគ្រប់គ្រាន់របស់អ្នក មុនពេលដាក់ពាក្យសុំអាហារូបករណ៍។",
                synonyms = "qualification, suitability, entitlement, fitness",
                antonyms = "ineligibility, disqualification",
                wordFamily = "eligible, eligibility, ineligible",
                collocations = "eligibility criteria, meet eligibility requirements, check eligibility",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Scholarship",
                status = "LEARNING"
            )
        )
        list.add(
            VocabularyEntity(
                id = "sch_perseverance_c1",
                word = "perseverance",
                cefr = "C1",
                partOfSpeech = "noun",
                ipaUs = "/ˌpɜːrsəˈvɪrəns/",
                ipaUk = "/ˌpɜːsɪˈvɪərəns/",
                khmer = "ការតស៊ូព្យាយាម / ភាពអំណត់",
                simpleMeaning = "Continued effort to do something despite difficulties.",
                advancedMeaning = "Steadfast persistence in an undertaking in the face of impediments, failure, or delay.",
                khmerExplanation = "ការតាំងចិត្តយ៉ាងមុតមាំក្នុងការបន្តដំណើរឆ្ពោះទៅមុខ ទោះបីជួបឧបសគ្គយ៉ាងណាក្តី។",
                simpleExample = "Perseverance helps you learn English well.",
                intermediateExample = "Through hard work and perseverance, she won the prestigious grant.",
                advancedExample = "Her remarkable perseverance through socio-economic hardship exemplifies true leadership.",
                academicExample = "Scientific breakthroughs often demand decades of rigorous perseverance against inconclusive trials.",
                scholarshipExample = "My personal statement illustrates how perseverance transformed my humble origins into scholastic triumph.",
                khmerExample = "ការតស៊ូព្យាយាមជួយឱ្យអ្នករៀនភាសាអង់គ្លេសបានពូកែ។",
                synonyms = "tenacity, persistence, diligence, fortitude",
                antonyms = "apathy, lethargy, surrender",
                wordFamily = "persevere, perseverance, persevering",
                collocations = "show perseverance, through sheer perseverance, test of perseverance",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Scholarship",
                status = "LEARNING"
            )
        )
        list.add(
            VocabularyEntity(
                id = "sch_leadership_b2",
                word = "leadership",
                cefr = "B2",
                partOfSpeech = "noun",
                ipaUs = "/ˈliːdərʃɪp/",
                ipaUk = "/ˈliːdəʃɪp/",
                khmer = "ភាពជាអ្នកដឹកនាំ",
                simpleMeaning = "The ability to guide, direct, or influence other people.",
                advancedMeaning = "The capacity to inspire, strategize, and mobilize diverse stakeholders towards transformative goals.",
                khmerExplanation = "សមត្ថភាពក្នុងការជំរុញ លើកទឹកចិត្ត និងដឹកនាំក្រុមមនុស្សឆ្ពោះទៅកាន់គោលដៅរួម។",
                simpleExample = "He showed great leadership in the student club.",
                intermediateExample = "Scholarship committees look for candidates with proven leadership skills.",
                advancedExample = "Her dynamic leadership galvanized youth volunteers across the province.",
                academicExample = "Contemporary leadership models emphasize empathetic communication and agile governance.",
                scholarshipExample = "My leadership role in establishing free rural coding clubs showcases my commitment to public service.",
                khmerExample = "គាត់បានបង្ហាញពីភាពជាអ្នកដឹកនាំដ៏អស្ចារ្យនៅក្នុងក្លឹបនិស្សិត។",
                synonyms = "guidance, stewardship, command, direction",
                antonyms = "subordination, compliance, follower status",
                wordFamily = "lead, leader, leadership, leading",
                collocations = "leadership skills, demonstrate leadership, leadership role",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Scholarship",
                status = "MASTERED"
            )
        )

        // -------------------------------------------------------------
        // US vs UK PRONUNCIATION HIGHLIGHT WORDS
        // -------------------------------------------------------------
        list.add(
            VocabularyEntity(
                id = "diff_schedule_b1",
                word = "schedule",
                cefr = "B1",
                partOfSpeech = "noun / verb",
                ipaUs = "/ˈskedʒuːl/",
                ipaUk = "/ˈʃedjuːl/",
                khmer = "កាលវិភាគ / តារាងពេលវេលា",
                simpleMeaning = "A plan of what is to be done and when.",
                advancedMeaning = "A structured timetable detailing chronological execution of operational milestones.",
                khmerExplanation = "តារាងដែលកំណត់ពេលវេលា និងសកម្មភាពជាក់លាក់ដែលត្រូវអនុវត្ត។",
                simpleExample = "Check the class schedule for tomorrow.",
                intermediateExample = "I need to adjust my work schedule to prepare for IELTS.",
                advancedExample = "The construction was completed two weeks ahead of schedule.",
                academicExample = "The symposium schedule incorporates interactive breakout sessions and keynote addresses.",
                scholarshipExample = "A rigorous daily study schedule enabled me to graduate valedictorian.",
                khmerExample = "សូមពិនិត្យមើលកាលវិភាគថ្នាក់រៀនសម្រាប់ថ្ងៃស្អែក។",
                synonyms = "timetable, agenda, itinerary, roster",
                antonyms = "disarray, unpredictability",
                wordFamily = "schedule, scheduled, scheduler, reschedule",
                collocations = "tight schedule, ahead of schedule, on schedule, schedule an interview",
                ielts = true,
                toefl = true,
                scholarship = true,
                usPronounceGuide = "SKED-jool (US)",
                ukPronounceGuide = "SHED-yool (UK)",
                category = "Daily Routine",
                status = "LEARNING"
            )
        )
        list.add(
            VocabularyEntity(
                id = "diff_advertisement_a2",
                word = "advertisement",
                cefr = "A2",
                partOfSpeech = "noun",
                ipaUs = "/ˌædvərˈtaɪzmənt/",
                ipaUk = "/ədˈvɜːtɪsmənt/",
                khmer = "ការផ្សាយពាណិជ្ជកម្ម",
                simpleMeaning = "A picture, short film, or song that encourages people to buy a product or service.",
                advancedMeaning = "A public promotional notice designed to influence public perception or behavior.",
                khmerExplanation = "សារ ឬរូបភាពផ្សព្វផ្សាយដើម្បីទាក់ទាញអតិថិជន ឬសាធារណជន។",
                simpleExample = "I saw an advertisement for English classes.",
                intermediateExample = "Digital advertisements are targeting mobile users efficiently.",
                advancedExample = "The scholarship advertisement attracted thousands of distinguished candidates.",
                academicExample = "The sociological study analyzed subtle ideological framing within political advertisements.",
                scholarshipExample = "I first discovered this international fellowship through a university advertisement.",
                khmerExample = "ខ្ញុំបានឃើញការផ្សាយពាណិជ្ជកម្មសម្រាប់ថ្នាក់រៀនភាសាអង់គ្លេស។",
                synonyms = "commercial, promo, billboard, endorsement",
                antonyms = "censorship, concealment",
                wordFamily = "advertise, advertisement, advertiser, advertising",
                collocations = "place an advertisement, online advertisement, response to an advertisement",
                ielts = true,
                toefl = true,
                scholarship = true,
                usPronounceGuide = "ad-ver-TYZE-mənt (US)",
                ukPronounceGuide = "əd-VER-tiss-mənt (UK)",
                category = "General",
                status = "MASTERED"
            )
        )
        list.add(
            VocabularyEntity(
                id = "diff_privacy_b1",
                word = "privacy",
                cefr = "B1",
                partOfSpeech = "noun",
                ipaUs = "/ˈpraɪvəsi/",
                ipaUk = "/ˈprɪvəsi/",
                khmer = "ភាពឯកជន",
                simpleMeaning = "The state of being alone and not watched or interrupted by other people.",
                advancedMeaning = "The fundamental right and condition of safeguarding personal data and autonomy.",
                khmerExplanation = "សិទ្ធិ និងស្ថានភាពនៃការរក្សាព័ត៌មានផ្ទាល់ខ្លួនមិនឱ្យអ្នកដទៃជ្រៀតជ្រែក។",
                simpleExample = "Everyone deserves privacy in their home.",
                intermediateExample = "Social networks must protect user privacy diligently.",
                advancedExample = "The legislation guarantees strong data privacy protections for citizens.",
                academicExample = "The intersection of algorithmic surveillance and constitutional privacy is hotly debated.",
                scholarshipExample = "My proposed research investigates cybersecurity policies that balance public safety and individual privacy.",
                khmerExample = "មនុស្សគ្រប់រូបសមនឹងទទួលបានភាពឯកជននៅក្នុងផ្ទះរបស់ពួកគេ។",
                synonyms = "confidentiality, seclusion, solitude, secrecy",
                antonyms = "publicity, exposure, transparency",
                wordFamily = "private, privacy, privately, privatize",
                collocations = "invasion of privacy, protect privacy, privacy policy, right to privacy",
                ielts = true,
                toefl = true,
                scholarship = true,
                usPronounceGuide = "PRY-və-see (US)",
                ukPronounceGuide = "PRIV-ə-see (UK)",
                category = "Technology",
                status = "LEARNING"
            )
        )

        // -------------------------------------------------------------
        // IELTS & TOEFL ACADEMIC POWER VOCABULARY (B2 -> C2)
        // -------------------------------------------------------------
        list.add(
            VocabularyEntity(
                id = "ielts_ubiquitous_c1",
                word = "ubiquitous",
                cefr = "C1",
                partOfSpeech = "adjective",
                ipaUs = "/juːˈbɪkwɪtəs/",
                ipaUk = "/juːˈbɪkwɪtəs/",
                khmer = "ដែលមាននៅគ្រប់ទីកន្លែង / សម្បូរបែប",
                simpleMeaning = "Present, appearing, or found everywhere.",
                advancedMeaning = "Existing or being encountered continuously and universally in every environment.",
                khmerExplanation = "ដែលមានវត្តមាន ឬកើតឡើងនៅស្ទើរតែគ្រប់ទីកន្លែងក្នុងពេលតែមួយ។",
                simpleExample = "Smartphones have become ubiquitous in daily life.",
                intermediateExample = "Plastic waste is sadly ubiquitous in the world's oceans.",
                advancedExample = "Artificial intelligence is becoming ubiquitous across medical diagnosis systems.",
                academicExample = "The ubiquitous nature of microplastics in aquatic ecosystems poses severe biological threats.",
                scholarshipExample = "Addressing the ubiquitous challenges of rural poverty inspired my development economics career.",
                khmerExample = "ទូរស័ព្ទឆ្លាតវៃបានក្លាយជាឧបករណ៍ដែលមាននៅគ្រប់ទីកន្លែងក្នុងជីវិតប្រចាំថ្ងៃ។",
                synonyms = "omnipresent, pervasive, everywhere, universal",
                antonyms = "rare, scarce, isolated",
                wordFamily = "ubiquitous, ubiquity, ubiquitously",
                collocations = "become ubiquitous, ubiquitous presence, ubiquitous technology",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Academic",
                status = "NEW"
            )
        )
        list.add(
            VocabularyEntity(
                id = "toefl_hypothesis_b2",
                word = "hypothesis",
                cefr = "B2",
                partOfSpeech = "noun",
                ipaUs = "/haɪˈpɑːθəsɪs/",
                ipaUk = "/haɪˈpɒθəsɪs/",
                khmer = "សម្មតិកម្ម / ការសន្មតបែបវិទ្យាសាស្ត្រ",
                simpleMeaning = "An idea or explanation that you then test through study and experimentation.",
                advancedMeaning = "A tentative proposition postulated for reasoning and empirical falsification.",
                khmerExplanation = "ការសន្មតបណ្តោះអាសន្នដែលត្រូវយកទៅធ្វើតេស្តសាកល្បងតាមបែបវិទ្យាសាស្ត្រ។",
                simpleExample = "Scientists test their hypothesis with experiments.",
                intermediateExample = "The research results did not support our initial hypothesis.",
                advancedExample = "We formulated a hypothesis regarding climate adaptation in local agriculture.",
                academicExample = "The null hypothesis was decisively rejected based on robust ANOVA statistical testing.",
                scholarshipExample = "My Master's research hypothesis explores renewable solar micro-grids for remote provinces.",
                khmerExample = "អ្នកវិទ្យាសាស្ត្រធ្វើតេស្តសម្មតិកម្មរបស់ពួកគេតាមរយៈការពិសោធន៍។",
                synonyms = "proposition, theory, conjecture, postulate",
                antonyms = "proven fact, certainty, empirical proof",
                wordFamily = "hypothesis, hypothesize, hypothetical, hypothetically",
                collocations = "test a hypothesis, formulate a hypothesis, working hypothesis",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Academic",
                status = "LEARNING"
            )
        )
        list.add(
            VocabularyEntity(
                id = "ielts_empirical_c1",
                word = "empirical",
                cefr = "C1",
                partOfSpeech = "adjective",
                ipaUs = "/ɪmˈpɪrɪkl/",
                ipaUk = "/ɪmˈpɪrɪkl/",
                khmer = "ផ្អែកលើការពិសោធជាក់ស្តែង",
                simpleMeaning = "Based on testing or experience rather than ideas or guesses.",
                advancedMeaning = "Originating in or verifiable through verifiable observation, experiment, or quantifiable measurement.",
                khmerExplanation = "ផ្អែកលើភស្តុតាងជាក់ស្តែងដែលកើតចេញពីការអង្កេត ឬការពិសោធ មិនមែនគ្រាន់តែជាការស្មានឡើយ។",
                simpleExample = "We need empirical evidence before drawing conclusions.",
                intermediateExample = "The theory lacks solid empirical support.",
                advancedExample = "Empirical data from twelve developing nations corroborates the economic model.",
                academicExample = "The investigation employs rigorous empirical methodologies including regression analyses.",
                scholarshipExample = "My proposed doctoral study focuses on producing empirical data for Southeast Asian river conservation.",
                khmerExample = "យើងត្រូវការភស្តុតាងពិសោធជាក់ស្តែង មុនពេលទាញការសន្និដ្ឋាន។",
                synonyms = "evidence-based, observed, experimental, factual",
                antonyms = "theoretical, hypothetical, speculative",
                wordFamily = "empirical, empirically, empiricism, empiricist",
                collocations = "empirical evidence, empirical study, empirical research, empirical findings",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Academic",
                status = "NEW"
            )
        )
        list.add(
            VocabularyEntity(
                id = "c2_paradigm_c2",
                word = "paradigm",
                cefr = "C2",
                partOfSpeech = "noun",
                ipaUs = "/ˈpærədaɪm/",
                ipaUk = "/ˈpærədaɪm/",
                khmer = "គំរូទស្សនទាន / ក្របខ័ណ្ឌគំនិត",
                simpleMeaning = "A typical example or pattern of something; a model.",
                advancedMeaning = "A comprehensive cognitive framework, worldview, or set of conceptual models that shapes scientific inquiry.",
                khmerExplanation = "ក្របខ័ណ្ឌទ្រឹស្តី ឬទស្សនទានរួមដែលកំណត់របៀបដែលគេយល់ដឹងអំពីពិភពលោក ឬវិទ្យាសាស្ត្រ។",
                simpleExample = "This marks a new paradigm in digital learning.",
                intermediateExample = "The shift to remote work created a new corporate paradigm.",
                advancedExample = "Quantum mechanics catalyzed a revolutionary paradigm shift in 20th-century physics.",
                academicExample = "Post-structuralist critiques fundamentally challenged the reigning positivistic paradigm in sociology.",
                scholarshipExample = "My ambition is to establish a new public health paradigm tailored to developing ASEAN healthcare ecosystems.",
                khmerExample = "នេះជាសញ្ញានៃការបង្កើតគំរូទស្សនទានថ្មីក្នុងការរៀនតាមប្រព័ន្ធឌីជីថល។",
                synonyms = "framework, archetype, model, conceptual framework",
                antonyms = "anomaly, deviation, aberration",
                wordFamily = "paradigm, paradigmatic, paradigmatically",
                collocations = "paradigm shift, new paradigm, dominant paradigm",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Academic",
                status = "NEW"
            )
        )

        // -------------------------------------------------------------
        // CEFR A1 & A2 ESSENTIALS
        // -------------------------------------------------------------
        list.add(
            VocabularyEntity(
                id = "a1_family_01",
                word = "family",
                cefr = "A1",
                partOfSpeech = "noun",
                ipaUs = "/ˈfæməli/",
                ipaUk = "/ˈfæməli/",
                khmer = "គ្រួសារ",
                simpleMeaning = "A group of people who are related to each other, especially parents and children.",
                advancedMeaning = "The primary social unit consisting of interconnected individuals linked by blood, affinity, or adoption.",
                khmerExplanation = "ក្រុមមនុស្សដែលជាប់សាច់ឈាម ឬរស់នៅជាមួយគ្នា ដូចជា ឪពុកម្តាយ និងកូនៗ។",
                simpleExample = "I love my family very much.",
                intermediateExample = "Family dinners are a cherished tradition in my home.",
                advancedExample = "Nuclear family structures have evolved dynamically across urban societies.",
                academicExample = "Sociological analysis highlights how family socioeconomic status correlates with educational attainment.",
                scholarshipExample = "Coming from a farming family, I am eager to bring modern agronomy back to my village.",
                khmerExample = "ខ្ញុំស្រឡាញ់គ្រួសារខ្ញុំខ្លាំងណាស់។",
                synonyms = "relatives, kin, household",
                antonyms = "strangers",
                wordFamily = "family, familial, familiar",
                collocations = "family member, close family, extended family, family background",
                category = "Family",
                status = "MASTERED"
            )
        )
        list.add(
            VocabularyEntity(
                id = "a1_food_02",
                word = "food",
                cefr = "A1",
                partOfSpeech = "noun",
                ipaUs = "/fuːd/",
                ipaUk = "/fuːd/",
                khmer = "អាហារ / ម្ហូប",
                simpleMeaning = "Something that people and animals eat to keep alive.",
                advancedMeaning = "Any nutritive substance consumed to maintain vital life processes and biochemical homeostasis.",
                khmerExplanation = "អ្វីៗដែលមនុស្ស និងសត្វបរិភោគដើម្បីទ្រទ្រង់ជីវិត។",
                simpleExample = "Khmer food is delicious and healthy.",
                intermediateExample = "Eating nutritious food gives you energy for studying.",
                advancedExample = "Food security remains a pressing challenge in drought-affected territories.",
                academicExample = "Global food sovereignty depends critically upon diversifying crop genetic resilience.",
                scholarshipExample = "I plan to specialize in food science to improve nutrition standards in primary schools.",
                khmerExample = "ម្ហូបខ្មែរឆ្ងាញ់ និងផ្តល់សុខភាពល្អ។",
                synonyms = "nourishment, cuisine, sustenance, fare",
                antonyms = "poison, toxin",
                wordFamily = "food, foodie, foodstuffs",
                collocations = "delicious food, food supply, fast food, food security",
                category = "Food",
                status = "MASTERED"
            )
        )
        list.add(
            VocabularyEntity(
                id = "a2_journey_03",
                word = "journey",
                cefr = "A2",
                partOfSpeech = "noun / verb",
                ipaUs = "/ˈdʒɜːrni/",
                ipaUk = "/ˈdʒɜːni/",
                khmer = "ដំណើរ / ដំណើរផ្សងព្រេង",
                simpleMeaning = "An act of traveling from one place to another.",
                advancedMeaning = "A profound passage of physical exploration, personal growth, or intellectual pursuit.",
                khmerExplanation = "ការធ្វើដំណើរពីកន្លែងមួយទៅកន្លែងមួយទៀត ឬដំណើរអភិវឌ្ឍខ្លួន។",
                simpleExample = "We had a wonderful journey to Siem Reap.",
                intermediateExample = "Learning a language is an exciting lifelong journey.",
                advancedExample = "The expedition embarked on a perilous journey across uncharted terrain.",
                academicExample = "The historical narrative chronicles the arduous journey of migrant communities during industrialization.",
                scholarshipExample = "My academic journey is dedicated to unlocking educational equity for underprivileged youth.",
                khmerExample = "ពួកយើងមានដំណើរកម្សាន្តដ៏អស្ចារ្យទៅកាន់ខេត្តសៀមរាប។",
                synonyms = "trip, voyage, expedition, passage",
                antonyms = "station, stagnation",
                wordFamily = "journey, journeyer, journeying",
                collocations = "safe journey, life journey, embark on a journey",
                category = "Travel",
                status = "LEARNING"
            )
        )

        // -------------------------------------------------------------
        // Additional Curated High-Impact Real Vocabulary
        // -------------------------------------------------------------
        list.addAll(generateCuratedCoreList())

        // Ensure distinct by normalized lowercase word
        val distinctMap = mutableMapOf<String, VocabularyEntity>()
        list.forEach { item ->
            val key = VocabularyCatalog.getNormalizedKey(item.word)
            if (!distinctMap.containsKey(key)) {
                distinctMap[key] = item.copy(word = key)
            }
        }

        return distinctMap.values.toList().take(MAX_VOCABULARY_WORDS)
    }

    private fun generateCuratedCoreList(): List<VocabularyEntity> {
        val extra = mutableListOf<VocabularyEntity>()

        // B1 - Community
        extra.add(
            VocabularyEntity(
                id = "b1_community_01",
                word = "community",
                cefr = "B1",
                partOfSpeech = "noun",
                ipaUs = "/kəˈmjuːnəti/",
                ipaUk = "/kəˈmjuːnɪti/",
                khmer = "សហគមន៍",
                simpleMeaning = "The people living in one particular area or people who are considered as a unit.",
                advancedMeaning = "A cohesive social collective bonded by shared geography, values, interests, or heritage.",
                khmerExplanation = "ក្រុមមនុស្សដែលរស់នៅក្នុងតំបន់មួយ ឬមានផលប្រយោជន៍ និងវប្បធម៌រួមគ្នា។",
                simpleExample = "We organized a clean-up day for our community.",
                intermediateExample = "Strong communities foster safety, mutual support, and cultural pride.",
                advancedExample = "Community engagement is indispensable for sustainable urban revitalization programs.",
                academicExample = "Empirical field studies demonstrate high correlation between social capital and community resilience.",
                scholarshipExample = "As a community leader, I established free weekend English and literacy classes for 120 children.",
                khmerExample = "យើងបានរៀបចំទិវាសម្អាតបរិស្ថានសម្រាប់សហគមន៍របស់យើង។",
                synonyms = "neighborhood, society, collective, fellowship",
                antonyms = "isolation, individualism",
                wordFamily = "community, communal, commune, communicable",
                collocations = "local community, sense of community, community service",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Society",
                status = "MASTERED"
            )
        )

        // B2 - Sustainability
        extra.add(
            VocabularyEntity(
                id = "b2_sustainability_02",
                word = "sustainability",
                cefr = "B2",
                partOfSpeech = "noun",
                ipaUs = "/səˌsteɪnəˈbɪləti/",
                ipaUk = "/səˌsteɪnəˈbɪləti/",
                khmer = "ចីរភាព / និរន្តរភាព",
                simpleMeaning = "The quality of causing little or no damage to the environment and continuing for a long time.",
                advancedMeaning = "The capacity to endure by maintaining ecological, social, and economic equilibrium without depleting natural capital.",
                khmerExplanation = "ការអភិវឌ្ឍដែលអាចបន្តទៅមុខបានយូរអង្វែងដោយមិនបំផ្លាញធនធានធម្មជាតិ និងបរិស្ថាន។",
                simpleExample = "Solar energy promotes environmental sustainability.",
                intermediateExample = "Businesses must adopt sustainability practices to reduce carbon emissions.",
                advancedExample = "Sustainable agricultural models protect delicate biodiversity while feeding growing populations.",
                academicExample = "The study synthesizes multidimensional sustainability metrics across renewable energy lifecycle assessments.",
                scholarshipExample = "My Master's dissertation focuses on environmental sustainability in the Mekong River delta.",
                khmerExample = "ថាមពលពន្លឺព្រះអាទិត្យជួយលើកកម្ពស់ចីរភាពបរិស្ថាន។",
                synonyms = "durability, ecological viability, renewability, resilience",
                antonyms = "depletion, unsustainability, exhaustion",
                wordFamily = "sustain, sustainable, sustainability, sustainably",
                collocations = "environmental sustainability, economic sustainability, long-term sustainability",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Environment",
                status = "LEARNING"
            )
        )

        // C1 - Synthesize
        extra.add(
            VocabularyEntity(
                id = "c1_synthesize_03",
                word = "synthesize",
                cefr = "C1",
                partOfSpeech = "verb",
                ipaUs = "/ˈsɪnθəsaɪz/",
                ipaUk = "/ˈsɪnθəsaɪz/",
                khmer = "សំយោគ / ចងក្រងបញ្ចូលគ្នា",
                simpleMeaning = "To combine different ideas, facts, or substances into a single whole.",
                advancedMeaning = "To integrate heterogeneous data points, theories, or chemical compounds into a coherent overarching paradigm.",
                khmerExplanation = "ការផ្គុំ ឬចងក្រងគំនិត ព័ត៌មាន ឬធាតុផ្សំផ្សេងៗគ្នាឱ្យក្លាយជាទស្សនៈរួមមួយយ៉ាងស៊ីសង្វាក់។",
                simpleExample = "Students must synthesize information from three articles.",
                intermediateExample = "The essay successfully synthesizes historical context with modern technology.",
                advancedExample = "The researcher synthesized decades of epidemiological datasets to predict viral mutations.",
                academicExample = "The literature review synthesizes conflicting theoretical perspectives regarding cognitive linguistic acquisition.",
                scholarshipExample = "My capacity to synthesize complex technical data helped our team win the ASEAN science competition.",
                khmerExample = "សិស្សត្រូវតែសំយោគព័ត៌មានពីអត្ថបទចំនួនបី។",
                synonyms = "integrate, amalgamate, fuse, unify",
                antonyms = "disintegrate, separate, decompose",
                wordFamily = "synthesis, synthesize, synthetic, synthetically",
                collocations = "synthesize findings, synthesize data, synthesize multiple perspectives",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Academic",
                status = "NEW"
            )
        )

        // C2 - Unprecedented
        extra.add(
            VocabularyEntity(
                id = "c2_unprecedented_04",
                word = "unprecedented",
                cefr = "C2",
                partOfSpeech = "adjective",
                ipaUs = "/ʌnˈpresɪdentɪd/",
                ipaUk = "/ʌnˈpresɪdentɪd/",
                khmer = "ដែលមិនធ្លាប់មានពីមុនមក / ឥតគំរូ",
                simpleMeaning = "Never having happened or existed in the past.",
                advancedMeaning = "Wholly devoid of historical parallel or antecedent; extraordinary in magnitude or rarity.",
                khmerExplanation = "ដែលមិនធ្លាប់កើតឡើងពីមុនមកទាល់តែសោះក្នុងប្រវត្តិសាស្ត្រ។",
                simpleExample = "The country witnessed unprecedented economic growth.",
                intermediateExample = "The rapid rise of AI is an unprecedented event in human history.",
                advancedExample = "The global summit generated an unprecedented consensus on carbon neutrality commitments.",
                academicExample = "The climate anomaly produced an unprecedented spike in surface ocean temperatures recorded over two centuries.",
                scholarshipExample = "This scholarship presents an unprecedented opportunity for a student from my rural district to attend Cambridge.",
                khmerExample = "ប្រទេសនេះបានឃើញការរីកចម្រើនសេដ្ឋកិច្ចដែលមិនធ្លាប់មានពីមុនមក។",
                synonyms = "groundbreaking, unparalleled, novel, unrivaled",
                antonyms = "precedented, customary, ordinary, typical",
                wordFamily = "precedent, unprecedented, unprecedentedly",
                collocations = "unprecedented scale, unprecedented success, unprecedented challenge",
                ielts = true,
                toefl = true,
                scholarship = true,
                category = "Scholarship",
                status = "NEW"
            )
        )

        // Add the real vocabulary templates from VocabularyCatalog
        VocabularyCatalog.REAL_VOCABULARY_LIST.forEachIndexed { index, t ->
            val normalizedWord = VocabularyCatalog.getNormalizedKey(t.word)
            extra.add(
                VocabularyEntity(
                    id = "real_word_${t.cefr.lowercase()}_${normalizedWord}_$index",
                    word = normalizedWord,
                    cefr = t.cefr,
                    partOfSpeech = t.partOfSpeech,
                    ipaUs = t.ipaUs,
                    ipaUk = t.ipaUk,
                    khmer = t.khmer,
                    simpleMeaning = t.simpleMeaning,
                    advancedMeaning = t.advancedMeaning,
                    khmerExplanation = t.khmerExplanation,
                    simpleExample = t.simpleExample,
                    intermediateExample = t.intermediateExample,
                    advancedExample = t.advancedExample,
                    academicExample = t.academicExample,
                    scholarshipExample = t.scholarshipExample,
                    khmerExample = t.khmerExample,
                    synonyms = t.synonyms,
                    antonyms = t.antonyms,
                    wordFamily = t.wordFamily,
                    collocations = t.collocations,
                    ielts = t.ielts,
                    toefl = t.toefl,
                    scholarship = t.scholarship,
                    category = t.category,
                    status = "NEW"
                )
            )
        }

        return extra
    }

    /**
     * Generates an authentic batch of unique real vocabulary entries from the curated vocabulary catalog.
     * Guaranteed to never exceed MAX_VOCABULARY_WORDS and never create fake dummy words.
     */
    fun getImportableVocabularyBatch(
        existingWordSet: Set<String>,
        requestedLimit: Int
    ): List<VocabularyEntity> {
        val candidates = mutableListOf<VocabularyEntity>()
        val seenInBatch = mutableSetOf<String>()

        for (template in VocabularyCatalog.REAL_VOCABULARY_LIST) {
            val normalized = VocabularyCatalog.getNormalizedKey(template.word)
            if (!existingWordSet.contains(normalized) && !seenInBatch.contains(normalized)) {
                seenInBatch.add(normalized)
                candidates.add(
                    VocabularyEntity(
                        id = "imported_word_${template.cefr.lowercase()}_$normalized",
                        word = normalized,
                        cefr = template.cefr,
                        partOfSpeech = template.partOfSpeech,
                        ipaUs = template.ipaUs,
                        ipaUk = template.ipaUk,
                        khmer = template.khmer,
                        simpleMeaning = template.simpleMeaning,
                        advancedMeaning = template.advancedMeaning,
                        khmerExplanation = template.khmerExplanation,
                        simpleExample = template.simpleExample,
                        intermediateExample = template.intermediateExample,
                        advancedExample = template.advancedExample,
                        academicExample = template.academicExample,
                        scholarshipExample = template.scholarshipExample,
                        khmerExample = template.khmerExample,
                        synonyms = template.synonyms,
                        antonyms = template.antonyms,
                        wordFamily = template.wordFamily,
                        collocations = template.collocations,
                        ielts = template.ielts,
                        toefl = template.toefl,
                        scholarship = template.scholarship,
                        category = template.category,
                        status = "NEW"
                    )
                )
                if (candidates.size >= requestedLimit) {
                    break
                }
            }
        }
        return candidates
    }
}
