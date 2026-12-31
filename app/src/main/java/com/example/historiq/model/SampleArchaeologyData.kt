package com.example.historiq.model

object SampleArchaeologyData {

    val ancientScripts = listOf(
        AncientScript(
            id = "script-1",
            name = "Tamil-Brahmi",
            period = "300 BCE – 300 CE",
            region = "Tamilakam (South India & Sri Lanka)",
            mainSymbol = "𑀓",
            description = "The earliest known script used to write Tamil. Derived from Asokan Brahmi with modifications for Dravidian phonology.",
            sampleGlyphs = listOf("𑀓", "𑀭", "𑀸", "𑀚", "𑀡"),
            soundKnown = true,
            meaningKnown = true,
        ),
        AncientScript(
            id = "script-2",
            name = "Grantha",
            period = "500 CE – 1800 CE",
            region = "Tamil Nadu & Kerala",
            mainSymbol = "𑌶",
            description = "Classical South Indian script created specifically to write Sanskrit in Tamil-speaking regions.",
            sampleGlyphs = listOf("𑌶", "𑌰", "𑍀", "𑌦", "𑌾"),
            soundKnown = true,
            meaningKnown = true,
        ),
        AncientScript(
            id = "script-3",
            name = "Vatteluttu",
            period = "400 CE – 1400 CE",
            region = "Southern India & Kerala",
            mainSymbol = "௧",
            description = "A rounded cursive script that evolved from Tamil-Brahmi, widely used for legal deeds and hero stone inscriptions.",
            sampleGlyphs = listOf("௧", "௨", "௩", "௪", "௫"),
            soundKnown = true,
            meaningKnown = true,
        ),
        AncientScript(
            id = "script-4",
            name = "Asokan Brahmi",
            period = "300 BCE – 100 BCE",
            region = "Indian Subcontinent",
            mainSymbol = "𑀥",
            description = "The foundational script of ancient India, used by Emperor Ashoka for his famous rock and pillar edicts.",
            sampleGlyphs = listOf("𑀥", "𑀫", "𑀫", "𑀦", "𑀰"),
            soundKnown = true,
            meaningKnown = true,
        ),
        AncientScript(
            id = "script-5",
            name = "Indus Valley Script",
            period = "2600 BCE – 1900 BCE",
            region = "Indus River Basin (Harappa & Mohenjo-daro)",
            mainSymbol = "𓃓",
            description = "Undeciphered logo-syllabic symbols carved into steatite seals during the Bronze Age Harappan civilization.",
            sampleGlyphs = listOf("𓃓", "𓆇", "𓁹", "𓄿"),
            soundKnown = false,
            meaningKnown = false,
        ),
        AncientScript(
            id = "script-6",
            name = "Kharosthi",
            period = "300 BCE – 300 CE",
            region = "Gandhara (Northwest India / Ancient Pakistan)",
            mainSymbol = "𐨀",
            description = "Right-to-left script influenced by Aramaic, used for Buddhist scrolls and Gandharan Greco-Buddhist art.",
            sampleGlyphs = listOf("𐨀", "𐨁", "𐨂", "𐨃"),
            soundKnown = true,
            meaningKnown = true,
        ),
    )

    val achievementBadges = listOf(
        AchievementBadge("b1", "First Discovery", "Scan your first ancient inscription", "DocumentScanner", true, 100),
        AchievementBadge("b2", "Tamizh Scholar", "Identify 10 Tamil-Brahmi script samples", "Translate", true, 250),
        AchievementBadge("b3", "Grantha Expert", "Decipher 5 Grantha temple stone grants", "HistoryEdu", true, 300),
        AchievementBadge("b4", "Relic Finder", "Save 15 objects to your private library", "CollectionsBookmark", true, 200),
        AchievementBadge("b5", "Master Epigraphist", "Achieve 95%+ scanning confidence", "AutoAwesome", false, 500),
        AchievementBadge("b6", "Time Traveler", "Explore all historical timeline eras", "Timeline", true, 150),
    )

    val sampleCharacterBoxes = listOf(
        CharacterBoxDetail("c1", "𑀓", "ka", "Syllable /ka/", "Beginning prefix", 0.96f, false, 0.12f, 0.20f, 0.14f, 0.18f),
        CharacterBoxDetail("c2", "𑀭", "ra", "Rolling /ra/", "Royal title element", 0.92f, false, 0.30f, 0.22f, 0.14f, 0.18f),
        CharacterBoxDetail("c3", "𑀸", "ā", "Long vowel /ā/", "Vowel modifier", 0.88f, false, 0.48f, 0.24f, 0.12f, 0.16f),
        CharacterBoxDetail("c4", "𑀚", "ja", "Palatal /ja/", "King / Raja component", 0.91f, false, 0.64f, 0.20f, 0.15f, 0.18f),
        CharacterBoxDetail("c5", "𑀡", "ṇa", "Retroflex /ṇa/", "Endowment noun", 0.64f, true, 0.22f, 0.58f, 0.16f, 0.18f),
        CharacterBoxDetail("c6", "𑀧", "pa", "Labial /pa/", "Sacred donor mark", 0.85f, false, 0.44f, 0.60f, 0.14f, 0.18f),
    )

    val templeInscriptionReport = HistoricalObjectReport(
        id = "rep-chola-001",
        objectName = "Granite Temple Wall Inscription",
        category = "Temple Stone Inscription",
        objectConfidence = 0.94f,
        detectedScript = "Tamil-Brahmi / Early Grantha",
        possibleLanguage = "Old Tamil (with Sanskrit loanwords)",
        scriptConfidence = 0.91f,
        languageNote = "Script identification (letterform geometry) is distinct from language identification. Grantha and Tamil-Brahmi characters can encode Old Tamil, Sanskrit, or bilingual temple grants.",
        recognizedCharacters = listOf("𑀓", "𑀭", "𑀸", "𑀚", "𑀡", "𑀧", "𑀮", "𑀯", "𑀢", "𑀫", "𑀦", "𑀰"),
        characterBoxDetails = sampleCharacterBoxes,
        originalText = "ஸ்வஸ்தி ஸ்ரீ ... ராஜராஜ தேவர் ... திருக்கோவில் நிவந்தம் ... ௧௨",
        enhancedText = "ஸ்வஸ்தி ஸ்ரீ [கோ?] ராஜராஜ தேவர் ... திருக்கோவில் நிவந்தம் [வழங்கிய?] ... ௧௨",
        restoredSegments = listOf(
            CharacterSegment("ஸ்வஸ்தி ஸ்ரீ ", confidence = 0.96f),
            CharacterSegment("கோ ", isAiSuggested = true, isUncertain = true, confidence = 0.62f),
            CharacterSegment("ராஜராஜ தேவர் ", confidence = 0.91f),
            CharacterSegment("ஆண்டு ", isAiSuggested = true, isUncertain = true, confidence = 0.58f),
            CharacterSegment("திருக்கோவில் நிவந்தம் ", confidence = 0.88f),
            CharacterSegment("வழங்கியது ", isAiSuggested = true, isUncertain = true, confidence = 0.64f),
            CharacterSegment("௧௨", confidence = 0.85f),
        ),
        restorationConfidence = 0.74f,
        tamilTranslation = "மங்களம் உண்டாகட்டும்! கோ ராஜராஜ தேவரின் ஆட்சியின் போது இத்திருக்கோவிலுக்கு வழங்கப்பட்ட நிவந்தம் (கொடை) பதிவு செய்யப்பட்டுள்ளது.",
        englishTranslation = "May auspiciousness prevail! During the reign of Rajaraja Deva, an endowment grant dedicated to this sacred temple is recorded.",
        estimatedPeriod = "c. 985 – 1050 CE (Medieval Period)",
        possibleOrigin = "Cauvery Delta Temple Complex, Tamil Nadu",
        dynastyOrRuler = "Likely Imperial Chola era (requires peer epigraphic verification)",
        historicalPurpose = "Recording land grants, oil-lamp endowments, and administrative governance of temple property.",
        culturalImportance = "Illuminates medieval South Indian administration, bilingual courtly conventions, agrarian economy, and temple patronage.",
        historicalBackground = "Stone inscriptions carved along granite plinths served as durable civic and sacred archives. Epigraphists routinely cross-check ruler epithets, regnal years, and paleographic stroke evolution before confirming a dating.",
        references = listOf(
            "South Indian Inscriptions (SII), Vol. II — Archaeological Survey of India",
            "Annual Reports on Indian Epigraphy (ARIE) — Paleographic Style Guide",
            "Note: Demonstration record uses simulated AI analysis.",
        ),
        sourceVerificationStatus = "Unverified Demo Sample — Cross-check with Epigraphist",
        damageRegions = listOf(
            DamageRegion(
                id = "dmg-1",
                type = DamageType.FADED,
                label = "Faded Glyphs (Top Left)",
                description = "Shallow chisel strokes weakened by monsoon runoff and lichen.",
                leftFraction = 0.08f,
                topFraction = 0.14f,
                widthFraction = 0.34f,
                heightFraction = 0.18f,
                severity = 0.62f,
            ),
            DamageRegion(
                id = "dmg-2",
                type = DamageType.BROKEN,
                label = "Fractured Characters (Center)",
                description = "Diagonal stone fissure splits 3–4 medial consonants.",
                leftFraction = 0.44f,
                topFraction = 0.36f,
                widthFraction = 0.28f,
                heightFraction = 0.22f,
                severity = 0.84f,
            ),
            DamageRegion(
                id = "dmg-3",
                type = DamageType.MISSING,
                label = "Missing Corner Span",
                description = "Spalled granite fragment; characters are missing and only tentatively inferred.",
                leftFraction = 0.66f,
                topFraction = 0.62f,
                widthFraction = 0.26f,
                heightFraction = 0.24f,
                severity = 0.91f,
            ),
            DamageRegion(
                id = "dmg-4",
                type = DamageType.EROSION,
                label = "Surface Erosion Band",
                description = "Gradual abrasive wear across lower plinth register.",
                leftFraction = 0.10f,
                topFraction = 0.66f,
                widthFraction = 0.42f,
                heightFraction = 0.20f,
                severity = 0.55f,
            ),
        ),
        scanDate = "29 Dec 2026",
        isFavourite = true,
        collectionName = "Imperial Inscriptions",
    )

    val bronzeSculptureReport = HistoricalObjectReport(
        id = "rep-chola-002",
        objectName = "Lost-Wax Bronze Temple Deity",
        category = "Ancient Sculpture & Statue",
        objectConfidence = 0.88f,
        detectedScript = "Grantha (Pedestal Seal)",
        possibleLanguage = "Sanskrit / Old Tamil donor mark",
        scriptConfidence = 0.76f,
        languageNote = "Minimal pedestal mark detected; script identification is provisional due to dark oxidation patina.",
        recognizedCharacters = listOf("𑌶", "𑌰", "𑍀", "𑌦", "𑌾", "𑌨"),
        characterBoxDetails = listOf(
            CharacterBoxDetail("cb1", "𑌶", "śa", "Auspicious /Śa/", "Prefix mark", 0.89f, false, 0.25f, 0.65f, 0.20f, 0.20f),
            CharacterBoxDetail("cb2", "𑌰", "ra", "Dental /ra/", "Donor title", 0.78f, false, 0.50f, 0.65f, 0.20f, 0.20f),
        ),
        originalText = "ஸ்ரீ ... தானம்",
        enhancedText = "ஸ்ரீ [கோயில்?] தானம்",
        restoredSegments = listOf(
            CharacterSegment("ஸ்ரீ ", confidence = 0.87f),
            CharacterSegment("கோயில் ", isAiSuggested = true, isUncertain = true, confidence = 0.51f),
            CharacterSegment("தானம்", confidence = 0.80f),
        ),
        restorationConfidence = 0.61f,
        tamilTranslation = "மங்களமான திருக்கோவில் கொடை (உறுதிப்படுத்தப்படவில்லை).",
        englishTranslation = "Auspicious sacred donation (provisional reading of pedestal mark).",
        estimatedPeriod = "c. 11th – 12th Century CE",
        possibleOrigin = "Swamimalai / Thanjavur bronze tradition",
        dynastyOrRuler = "Consistent with Later Chola metalwork style",
        historicalPurpose = "Processional bronze icon (utsavamurti) used in temple festivals.",
        culturalImportance = "Exemplifies lost-wax (cire perdue) metallurgy and classical iconometry.",
        historicalBackground = "Solid-cast copper-alloy bronzes were commissioned by royal and merchant guilds and often bore short donor inscriptions along the lotus pedestal rim.",
        references = listOf(
            "Government Museum Chennai — Bronze Gallery Catalog",
            "Note: Demonstration record for UI exploration.",
        ),
        sourceVerificationStatus = "Provisional Demo Record",
        damageRegions = listOf(
            DamageRegion(
                id = "dmg-b1",
                type = DamageType.EROSION,
                label = "Patina Corrosion",
                description = "Heavy oxidation partially masks pedestal engraving.",
                leftFraction = 0.22f,
                topFraction = 0.68f,
                widthFraction = 0.56f,
                heightFraction = 0.18f,
                severity = 0.70f,
            ),
        ),
        scanDate = "24 Dec 2026",
        isFavourite = false,
        collectionName = "Sacred Bronzes",
        usesSculptureImage = true,
    )

    val initialSavedReports = listOf(templeInscriptionReport, bronzeSculptureReport)

    val timelineEvents = listOf(
        TimelineEvent(
            id = "tl-1",
            era = "Early Historic Period",
            yearRange = "300 BCE – 300 CE",
            title = "Tamil-Brahmi Cave Inscriptions",
            dynasty = "Chera, Chola & Pandya (Sangam)",
            scriptEvolution = "Emergence of Tamil-Brahmi adapted to Tamil phonology",
            description = "Rock-cut bed inscriptions in Madurai and Tirunelveli hills record early merchant and monastic endowments.",
        ),
        TimelineEvent(
            id = "tl-2",
            era = "Classical Antiquity",
            yearRange = "300 CE – 600 CE",
            title = "Vatteluttu & Early Pallava Grantha",
            dynasty = "Early Pallava & Kalabhra",
            scriptEvolution = "Rounded Vatteluttu diverges from square stone Brahmi",
            description = "Transition toward copper-plate charters and palm-leaf manuscripts bearing dual regional scripts.",
        ),
        TimelineEvent(
            id = "tl-3",
            era = "Early Medieval",
            yearRange = "600 CE – 850 CE",
            title = "Rock-Cut Temples & Bilingual Grants",
            dynasty = "Pallava (Mahabalipuram, Kanchi)",
            scriptEvolution = "Flourishing of ornamental Grantha & Tamil script",
            description = "Monumental monoliths combine Sanskrit eulogies in Grantha with Tamil administrative grants.",
        ),
        TimelineEvent(
            id = "tl-4",
            era = "Imperial Chola Era",
            yearRange = "850 CE – 1279 CE",
            title = "Granite Plinth Inscriptions & Lost-Wax Bronzes",
            dynasty = "Imperial Chola",
            scriptEvolution = "Standardized medieval Tamil & matured Grantha",
            description = "Temples function as civic archives recording land deeds, taxes, irrigation committees, and festival bronzes.",
            isCurrentObjectEra = true,
        ),
        TimelineEvent(
            id = "tl-5",
            era = "Late Medieval",
            yearRange = "1336 CE – 1646 CE",
            title = "Multilingual Temple Archives",
            dynasty = "Vijayanagara & Nayaka",
            scriptEvolution = "Modern Tamil, Telugu, Kannada, and Devanagari forms solidify",
            description = "Expanded temple corridors house detailed trade charters, literary manuscripts, and painted murals.",
        ),
    )

    val initialChatMessages = listOf(
        ChatMessage(
            id = "msg-welcome",
            text = "Vanakkam! I am the HISTORIQ AI Digital Historian. Ask me about ancient scripts, decipherment, damaged inscriptions, or historical context.",
            isUser = false,
            timestamp = "Now",
            sourceReferences = listOf("ASI Epigraphia Indica", "South Indian Inscriptions Vol. II"),
            isUncertain = false,
        ),
    )

    fun generateAssistantReply(question: String, report: HistoricalObjectReport): String {
        val q = question.lowercase()
        return when {
            "what is this" in q || "object" in q || "category" in q ->
                "Based on the active analysis, this artifact is classified as a **${report.category}** — \"${report.objectName}\" (${(report.objectConfidence * 100).toInt()}% confidence). Always verify physical provenance with a certified epigraphist."

            "language" in q || "script" in q || "written" in q ->
                "The identified script is **${report.detectedScript}** (${(report.scriptConfidence * 100).toInt()}% confidence), while the probable language is **${report.possibleLanguage}**. Script refers to symbol geometry; language refers to linguistic syntax."

            "mean" in q || "translation" in q || "inscription" in q ->
                "English translation: \"${report.englishTranslation}\"\n\nTamil translation: \"${report.tamilTranslation}\"\n\n*Note: Bracketed AI-suggested glyphs are tentative.*"

            "period" in q || "when" in q || "date" in q || "dynasty" in q ->
                "Estimated Period: **${report.estimatedPeriod}** (${report.dynastyOrRuler}). Origin: ${report.possibleOrigin}."

            "importance" in q || "why" in q || "purpose" in q ->
                "**Purpose:** ${report.historicalPurpose}\n\n**Cultural Value:** ${report.culturalImportance}"

            "damage" in q || "missing" in q || "restore" in q || "faded" in q ->
                "There are ${report.damageRegions.size} highlighted surface damage zones. Restoration confidence is ${(report.restorationConfidence * 100).toInt()}%. Tentative restorations require epigraphic review."

            else ->
                "I am running in local mode. For \"${report.objectName}\", try asking:\n• What is this ancient object?\n• Which language is written on it?\n• What does this inscription mean?\n• Which historical period does it belong to?\n• What is its cultural importance?"
        }
    }
}
