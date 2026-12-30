package com.example.historiq.model

object SampleArchaeologyData {

    val templeInscriptionReport = HistoricalObjectReport(
        id = "rep-chola-001",
        objectName = "Granite Temple Wall Inscription",
        category = "Temple Stone Inscription",
        objectConfidence = 0.93f,
        detectedScript = "Tamil-Brahmi / Early Grantha",
        possibleLanguage = "Old Tamil (with Sanskrit loanwords)",
        scriptConfidence = 0.89f,
        languageNote = "Script identification (letterform geometry) is distinct from language identification. Grantha and Tamil-Brahmi characters can encode Old Tamil, Sanskrit, or bilingual temple grants.",
        recognizedCharacters = listOf("𑀓", "𑀭", "𑀸", "𑀚", "𑀡", "𑀧", "𑀮", "𑀯", "𑀢", "𑀫", "𑀦", "𑀰"),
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
        restorationConfidence = 0.72f,
        tamilTranslation = "மங்களம் உண்டாகட்டும்! கோ ராஜராஜ தேவரின் ஆட்சியின் போது இத்திருக்கோவிலுக்கு வழங்கப்பட்ட நிவந்தம் (கொடை) பதிவு செய்யப்பட்டுள்ளது.",
        englishTranslation = "May auspiciousness prevail! During the reign (regnal year suggested) of Rajaraja Deva, an endowment grant dedicated to this sacred temple is recorded.",
        estimatedPeriod = "c. 985 – 1050 CE (Medieval Period)",
        possibleOrigin = "Cauvery Delta Temple Complex, Tamil Nadu",
        dynastyOrRuler = "Likely Imperial Chola era (requires peer epigraphic verification)",
        historicalPurpose = "Recording land grants, oil-lamp endowments, and administrative governance of temple property.",
        culturalImportance = "Illuminates medieval South Indian administration, bilingual courtly conventions, agrarian economy, and temple patronage.",
        historicalBackground = "Stone inscriptions carved along granite plinths served as durable civic and sacred archives. Epigraphists routinely cross-check ruler epithets, regnal years, and paleographic stroke evolution before confirming a dating.",
        references = listOf(
            "South Indian Inscriptions (SII), Vol. II — Archaeological Survey of India",
            "Annual Reports on Indian Epigraphy (ARIE) — Paleographic Style Guide",
            "Note: This demonstration record uses simulated AI analysis, not a verified field scan.",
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
    )

    val bronzeSculptureReport = HistoricalObjectReport(
        id = "rep-chola-002",
        objectName = "Lost-Wax Bronze Temple Deity",
        category = "Ancient Sculpture & Statue",
        objectConfidence = 0.88f,
        detectedScript = "Grantha (Pedestal Seal)",
        possibleLanguage = "Sanskrit / Old Tamil donor mark",
        scriptConfidence = 0.74f,
        languageNote = "Minimal pedestal mark detected; script identification is provisional due to dark oxidation patina.",
        recognizedCharacters = listOf("𑌶", "𑌰", "𑍀", "𑌦", "𑌾", "𑌨"),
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
            text = "Vanakkam! I am the HISTORIQ AI Digital Archaeologist (demo assistant). Ask about the active object, script vs. language differences, damaged letter restoration, translation, or historical context.",
            isUser = false,
            timestamp = "Now",
        ),
    )

    fun generateAssistantReply(question: String, report: HistoricalObjectReport): String {
        val q = question.lowercase()
        return when {
            "what is this" in q || "object" in q || "category" in q ->
                "Based on the active demo report, this is classified as a **${report.category}** — \"${report.objectName}\" (${(report.objectConfidence * 100).toInt()}% confidence). Always confirm physical material and provenance with a qualified archaeologist."

            "language" in q || "script" in q || "written" in q ->
                "The detected writing system (script) is **${report.detectedScript}** (${(report.scriptConfidence * 100).toInt()}% confidence), while the likely **language** is **${report.possibleLanguage}**. Remember: script describes the letterforms, whereas language describes the words they encode."

            "mean" in q || "translation" in q || "inscription" in q ->
                "Provisional English rendering: \"${report.englishTranslation}\"\n\nTamil rendering: \"${report.tamilTranslation}\"\n\nNote: Uncertain or AI-suggested missing characters are bracketed and must not be treated as confirmed original text."

            "period" in q || "when" in q || "date" in q || "dynasty" in q ->
                "Estimated period: **${report.estimatedPeriod}** (${report.dynastyOrRuler}). Possible origin: ${report.possibleOrigin}."

            "importance" in q || "why" in q || "purpose" in q ->
                "**Purpose:** ${report.historicalPurpose}\n\n**Cultural Importance:** ${report.culturalImportance}"

            "damage" in q || "missing" in q || "restore" in q || "faded" in q ->
                "There are ${report.damageRegions.size} highlighted surface zones (faded strokes, fractures, spalling, and erosion). Restoration confidence is ${(report.restorationConfidence * 100).toInt()}%. Every AI-suggested glyph is marked uncertain for epigraphist review."

            else ->
                "I'm running in local demo mode without a live cloud LLM. For \"${report.objectName}\", you can ask:\n• What is this ancient object?\n• Which language is written on it?\n• What does this inscription mean?\n• Which historical period does it belong to?\n• What is its historical importance?"
        }
    }
}
