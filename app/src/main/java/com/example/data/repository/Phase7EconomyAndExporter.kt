package com.example.data.repository

import com.example.data.model.SavedAiNote
import com.example.data.model.SecretCodeEntry
import com.example.data.model.TPointPack
import com.example.data.model.TodaySlide
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.nio.charset.StandardCharsets
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

object TPointShopCatalog {

    val packs: List<TPointPack> = listOf(
        TPointPack(
            id = "tpack_20",
            tPoints = 20,
            priceInr = 10,
            titleHi = "स्टार्टर पैक (Starter)",
            titleEn = "Starter Pack",
            badgeHi = "न्यूनतम पैक"
        ),
        TPointPack(
            id = "tpack_50",
            tPoints = 50,
            priceInr = 20,
            titleHi = "लोकप्रिय पैक (Popular)",
            titleEn = "Popular Pack",
            badgeHi = "सबसे लोकप्रिय"
        ),
        TPointPack(
            id = "tpack_100",
            tPoints = 100,
            priceInr = 30,
            titleHi = "मेगा वैल्यू पैक (Value)",
            titleEn = "Mega Value Pack",
            badgeHi = "सर्वोत्तम मूल्य"
        )
    )

    const val SECRET_CODE_T_POINTS = 20
    const val BUILT_IN_CODE_COUNT = 180
    const val DEFAULT_OWNER_WHATSAPP_DISPLAY = "6204684189"
    const val DEFAULT_OWNER_WHATSAPP_NUMBER = "916204684189"

    fun normalizeWhatsappE164Digits(rawNumber: String): String {
        val digits = rawNumber.filter(Char::isDigit)
        return when {
            digits.isBlank() -> DEFAULT_OWNER_WHATSAPP_NUMBER
            digits.length == 10 -> "91$digits"
            digits.length == 11 && digits.startsWith("0") -> "91${digits.drop(1)}"
            else -> digits
        }
    }

    fun buildWhatsAppUrl(rawNumber: String = DEFAULT_OWNER_WHATSAPP_NUMBER, message: String? = null): String {
        val targetDigits = normalizeWhatsappE164Digits(rawNumber)
        return if (message.isNullOrBlank()) {
            "https://wa.me/$targetDigits"
        } else {
            "https://wa.me/$targetDigits?text=${java.net.URLEncoder.encode(message, "UTF-8").replace("+", "%20")}"
        }
    }

    private const val CODE_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"

    /**
     * Generates 180 unique Secret/Cheap Codes (within 150–200 range) in SMART-XXXXXX format
     * managed by the App Owner inside Owner Special Access.
     * Strict Rule: Every code grants strictly 20 T Points and is strictly single-use.
     */
    val builtInSecretCodes: List<SecretCodeEntry> by lazy {
        val list = mutableListOf<SecretCodeEntry>()
        val used = HashSet<String>(BUILT_IN_CODE_COUNT + 16)

        fun suffixFor(index: Int, salt: Int): String {
            var v = (index * 7919 + salt * 104729 + 31337) and 0x7FFFFFFF
            val chars = CharArray(6)
            for (i in 0 until 6) {
                chars[i] = CODE_ALPHABET[v % CODE_ALPHABET.length]
                v = (v / CODE_ALPHABET.length) + (index + 17) * (i + 3)
            }
            return String(chars)
        }

        for (i in 1..BUILT_IN_CODE_COUNT) {
            var code = "SMART-${suffixFor(i, 19)}"
            while (!used.add(code)) {
                code = "SMART-${suffixFor(i, used.size + 41)}"
            }
            list.add(
                SecretCodeEntry(
                    code = code,
                    tPointsBonus = SECRET_CODE_T_POINTS,
                    isZeroPaymentGift = true,
                    packLabelHi = "सीक्रेट / चीप कोड (+$SECRET_CODE_T_POINTS T Points • केवल 1 बार)"
                )
            )
        }
        list
    }

    fun normalizeCode(raw: String): String = raw.trim().uppercase()

    fun findCode(raw: String, ownerCustomCodes: List<SecretCodeEntry>): SecretCodeEntry? {
        val target = normalizeCode(raw)
        if (target.isBlank()) return null
        return ownerCustomCodes.firstOrNull { it.code.equals(target, ignoreCase = true) }
            ?: builtInSecretCodes.firstOrNull { it.code.equals(target, ignoreCase = true) }
    }
}

object GyaanDocumentExporter {

    fun buildExcelCsvContent(
        note: SavedAiNote?,
        fallbackDraftText: String,
        slides: List<TodaySlide>
    ): String = buildString {
        // UTF-8 BOM helps Microsoft Excel open Devanagari Hindi cleanly without encoding issues
        append('\uFEFF')
        appendLine("Section,Topic,Content,Level,Language,Review Status")

        if (note != null) {
            val lvl = note.learningLevel.titleEn
            val lang = note.language.shortLabel
            appendCsvRow("Overview", note.title, note.introSection, lvl, lang, "Ready")
            appendCsvRow("Simple Explanation", note.topic, note.simpleExplanation, lvl, lang, "Ready")
            note.definitionsSection.forEachIndexed { i, d ->
                appendCsvRow("Definition ${i + 1}", note.topic, d, lvl, lang, "Revise")
            }
            note.rulesAndFactsSection.forEachIndexed { i, r ->
                appendCsvRow("Rule & Fact ${i + 1}", note.chapterTitle, r, lvl, lang, "Revise")
            }
            note.examplesSection.forEachIndexed { i, ex ->
                appendCsvRow("Example ${i + 1}", note.topic, ex, lvl, lang, "Practice")
            }
            note.importantPointsSection.forEachIndexed { i, p ->
                appendCsvRow("Key Point ${i + 1}", note.chapterTitle, p, lvl, lang, "Must Know")
            }
            note.qaSection.forEachIndexed { i, (q, a) ->
                appendCsvRow("Q&A ${i + 1}", q, a, lvl, lang, "Test Prep")
            }
            note.practiceSection.forEachIndexed { i, pr ->
                appendCsvRow("Practice ${i + 1}", note.topic, pr, lvl, lang, "Pending")
            }
        } else if (slides.isNotEmpty()) {
            slides.forEach { s ->
                appendCsvRow(
                    section = "Slide ${s.slideNumber}",
                    topic = "${s.titleEn} (${s.titleHi})",
                    content = s.bulletPoints.joinToString(" | ") + " — Takeaway: ${s.keyTakeaway}",
                    level = "Slides",
                    lang = "Bilingual",
                    status = "Ready"
                )
            }
        } else {
            fallbackDraftText.lines()
                .map { it.trim() }
                .filter { it.isNotBlank() }
                .forEachIndexed { idx, line ->
                    appendCsvRow("Line ${idx + 1}", "Study Notes", line, "Custom", "HI/EN", "Saved")
                }
        }
    }

    fun writeExcelCsvFile(
        outDir: File,
        filePrefix: String,
        note: SavedAiNote?,
        fallbackDraftText: String,
        slides: List<TodaySlide>
    ): File {
        outDir.mkdirs()
        val csv = buildExcelCsvContent(note, fallbackDraftText, slides)
        val outFile = File(outDir, "${filePrefix}_${System.currentTimeMillis()}.csv")
        FileOutputStream(outFile).use { fos ->
            fos.write(csv.toByteArray(StandardCharsets.UTF_8))
        }
        return outFile
    }

    fun buildSlidesForExport(
        note: SavedAiNote?,
        fallbackDraftText: String,
        existingSlides: List<TodaySlide>
    ): List<TodaySlide> {
        if (existingSlides.isNotEmpty()) return existingSlides
        if (note != null) {
            val result = mutableListOf<TodaySlide>()
            result.add(
                TodaySlide(
                    slideNumber = 1,
                    titleEn = note.title,
                    titleHi = "${note.chapterTitle} • ${note.learningLevel.titleHi}",
                    bulletPoints = listOf(
                        "Board & Class: ${note.board.label} • ${note.educationLevel.labelEn}",
                        "Subject & Topic: ${note.subject} • ${note.topic}",
                        note.introSection.take(180)
                    ),
                    keyTakeaway = note.simpleExplanation.take(140)
                )
            )
            result.add(
                TodaySlide(
                    slideNumber = 2,
                    titleEn = "Definitions & Core Rules",
                    titleHi = "परिभाषाएँ एवं मुख्य नियम",
                    bulletPoints = (note.definitionsSection + note.rulesAndFactsSection).take(5)
                        .ifEmpty { listOf(note.simpleExplanation) },
                    keyTakeaway = "पहले मुख्य नियम और इकाइयाँ (Units) याद रखें।"
                )
            )
            result.add(
                TodaySlide(
                    slideNumber = 3,
                    titleEn = "Worked Examples & Applications",
                    titleHi = "दैनिक उदाहरण एवं अनुप्रयोग",
                    bulletPoints = note.examplesSection.take(4)
                        .ifEmpty { listOf("रोज़मर्रा के उदाहरण से अवधारणा समझें।") },
                    keyTakeaway = "उदाहरण दोहराने से परीक्षा में गलती कम होती है।"
                )
            )
            result.add(
                TodaySlide(
                    slideNumber = 4,
                    titleEn = "Exam Revision & Practice",
                    titleHi = "परीक्षा पुनरावृत्ति एवं अभ्यास प्रश्न",
                    bulletPoints = (note.importantPointsSection.take(3) + note.qaSection.take(2).map { "${it.first} — ${it.second}" })
                        .ifEmpty { note.practiceSection },
                    keyTakeaway = note.practiceSection.firstOrNull() ?: "अभ्यास प्रश्न हल करें।"
                )
            )
            return result
        }

        val chunks = fallbackDraftText.lines().map { it.trim() }.filter { it.isNotBlank() }.chunked(4)
            .ifEmpty { listOf(listOf("Smart Study Notes Presentation")) }
        return chunks.mapIndexed { idx, lines ->
            TodaySlide(
                slideNumber = idx + 1,
                titleEn = "Smart Study Notes — Slide ${idx + 1}",
                titleHi = "स्लाइड ${idx + 1}",
                bulletPoints = lines,
                keyTakeaway = "Smart Study • GYAAN Local Presentation"
            )
        }
    }

    /**
     * Generates a valid minimal OpenXML PowerPoint (.pptx) archive purely with ZipOutputStream.
     */
    fun buildPptxBytes(slides: List<TodaySlide>): ByteArray {
        val safeSlides = slides.ifEmpty {
            listOf(
                TodaySlide(
                    slideNumber = 1,
                    titleEn = "Smart Study Presentation",
                    titleHi = "स्मार्ट स्टडी प्रस्तुति",
                    bulletPoints = listOf("Structured bilingual study deck generated by Smart Study GYAAN."),
                    keyTakeaway = "पढ़ो • सीखो • आगे बढ़ो"
                )
            )
        }
        val baos = ByteArrayOutputStream()
        ZipOutputStream(baos).use { zos ->
            fun addEntry(path: String, content: String) {
                zos.putNextEntry(ZipEntry(path))
                zos.write(content.toByteArray(StandardCharsets.UTF_8))
                zos.closeEntry()
            }

            addEntry("[Content_Types].xml", buildContentTypesXml(safeSlides.size))
            addEntry("_rels/.rels", ROOT_RELS_XML)
            addEntry("ppt/presentation.xml", buildPresentationXml(safeSlides.size))
            addEntry("ppt/_rels/presentation.xml.rels", buildPresentationRelsXml(safeSlides.size))
            addEntry("ppt/slideMasters/slideMaster1.xml", SLIDE_MASTER_XML)
            addEntry("ppt/slideMasters/_rels/slideMaster1.xml.rels", SLIDE_MASTER_RELS_XML)
            addEntry("ppt/slideLayouts/slideLayout1.xml", SLIDE_LAYOUT_XML)
            addEntry("ppt/slideLayouts/_rels/slideLayout1.xml.rels", SLIDE_LAYOUT_RELS_XML)

            safeSlides.forEachIndexed { idx, slide ->
                val slideNum = idx + 1
                addEntry("ppt/slides/slide$slideNum.xml", buildSlideXml(slide, safeSlides.size))
                addEntry("ppt/slides/_rels/slide$slideNum.xml.rels", SLIDE_RELS_XML)
            }
        }
        return baos.toByteArray()
    }

    fun writePptxFile(
        outDir: File,
        filePrefix: String,
        note: SavedAiNote?,
        fallbackDraftText: String,
        existingSlides: List<TodaySlide>
    ): File {
        outDir.mkdirs()
        val slides = buildSlidesForExport(note, fallbackDraftText, existingSlides)
        val bytes = buildPptxBytes(slides)
        val outFile = File(outDir, "${filePrefix}_${System.currentTimeMillis()}.pptx")
        FileOutputStream(outFile).use { fos ->
            fos.write(bytes)
        }
        return outFile
    }

    private fun StringBuilder.appendCsvRow(
        section: String,
        topic: String,
        content: String,
        level: String,
        lang: String,
        status: String
    ) {
        append(csvEscape(section)).append(',')
        append(csvEscape(topic)).append(',')
        append(csvEscape(content)).append(',')
        append(csvEscape(level)).append(',')
        append(csvEscape(lang)).append(',')
        append(csvEscape(status)).append('\n')
    }

    private fun csvEscape(raw: String): String {
        val clean = raw.replace("\r\n", " ").replace('\n', ' ').trim()
        return if (clean.contains(',') || clean.contains('"') || clean.contains('\n')) {
            "\"${clean.replace("\"", "\"\"")}\""
        } else {
            clean
        }
    }

    private fun xmlEscape(raw: String): String {
        return raw.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;")
    }

    private fun buildContentTypesXml(slideCount: Int): String = buildString {
        appendLine("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
        appendLine("""<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">""")
        appendLine("""  <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>""")
        appendLine("""  <Default Extension="xml" ContentType="application/xml"/>""")
        appendLine("""  <Override PartName="/ppt/presentation.xml" ContentType="application/vnd.openxmlformats-officedocument.presentationml.presentation.main+xml"/>""")
        appendLine("""  <Override PartName="/ppt/slideMasters/slideMaster1.xml" ContentType="application/vnd.openxmlformats-officedocument.presentationml.slideMaster+xml"/>""")
        appendLine("""  <Override PartName="/ppt/slideLayouts/slideLayout1.xml" ContentType="application/vnd.openxmlformats-officedocument.presentationml.slideLayout+xml"/>""")
        for (i in 1..slideCount) {
            appendLine("""  <Override PartName="/ppt/slides/slide$i.xml" ContentType="application/vnd.openxmlformats-officedocument.presentationml.slide+xml"/>""")
        }
        appendLine("""</Types>""")
    }

    private fun buildPresentationXml(slideCount: Int): String = buildString {
        appendLine("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
        appendLine("""<p:presentation xmlns:a="http://schemas.openxmlformats.org/drawingml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships" xmlns:p="http://schemas.openxmlformats.org/presentationml/2006/main">""")
        appendLine("""  <p:sldMasterIdLst><p:sldMasterId id="2147483648" r:id="rId1"/></p:sldMasterIdLst>""")
        appendLine("""  <p:sldIdLst>""")
        for (i in 1..slideCount) {
            appendLine("""    <p:sldId id="${255 + i}" r:id="rId${i + 1}"/>""")
        }
        appendLine("""  </p:sldIdLst>""")
        appendLine("""  <p:sldSz cx="9144000" cy="6858000" type="screen4x3"/>""")
        appendLine("""  <p:notesSz cx="6858000" cy="9144000"/>""")
        appendLine("""</p:presentation>""")
    }

    private fun buildPresentationRelsXml(slideCount: Int): String = buildString {
        appendLine("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
        appendLine("""<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">""")
        appendLine("""  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster" Target="slideMasters/slideMaster1.xml"/>""")
        for (i in 1..slideCount) {
            appendLine("""  <Relationship Id="rId${i + 1}" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/slide" Target="slides/slide$i.xml"/>""")
        }
        appendLine("""</Relationships>""")
    }

    private fun buildSlideXml(slide: TodaySlide, totalSlides: Int): String {
        val titleText = xmlEscape("${slide.titleEn} — ${slide.titleHi} (${slide.slideNumber}/$totalSlides)")
        val bodyParagraphs = (slide.bulletPoints.map { "• $it" } + "Key Takeaway: ${slide.keyTakeaway}")
            .joinToString("") { line ->
                """<a:p><a:r><a:rPr lang="en-IN" sz="1800"/><a:t>${xmlEscape(line)}</a:t></a:r></a:p>"""
            }
        return """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<p:sld xmlns:a="http://schemas.openxmlformats.org/drawingml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships" xmlns:p="http://schemas.openxmlformats.org/presentationml/2006/main">
  <p:cSld>
    <p:spTree>
      <p:nvGrpSpPr><p:cNvPr id="1" name=""/><p:cNvGrpSpPr/><p:nvPr/></p:nvGrpSpPr>
      <p:grpSpPr><a:xfrm><a:off x="0" y="0"/><a:ext cx="0" cy="0"/><a:chOff x="0" y="0"/><a:chExt cx="0" cy="0"/></a:xfrm></p:grpSpPr>
      <p:sp>
        <p:nvSpPr><p:cNvPr id="2" name="Title 1"/><p:cNvSpPr><a:spLocks noGrp="1"/></p:cNvSpPr><p:nvPr><p:ph type="title"/></p:nvPr></p:nvSpPr>
        <p:spPr><a:xfrm><a:off x="457200" y="274638"/><a:ext cx="8229600" cy="1143000"/></a:xfrm></p:spPr>
        <p:txBody><a:bodyPr/><a:lstStyle/><a:p><a:r><a:rPr lang="en-IN" sz="2800" b="1"/><a:t>$titleText</a:t></a:r></a:p></p:txBody>
      </p:sp>
      <p:sp>
        <p:nvSpPr><p:cNvPr id="3" name="Content 2"/><p:cNvSpPr><a:spLocks noGrp="1"/></p:cNvSpPr><p:nvPr><p:ph idx="1"/></p:nvPr></p:nvSpPr>
        <p:spPr><a:xfrm><a:off x="457200" y="1600200"/><a:ext cx="8229600" cy="4525963"/></a:xfrm></p:spPr>
        <p:txBody><a:bodyPr/><a:lstStyle/>$bodyParagraphs</p:txBody>
      </p:sp>
    </p:spTree>
  </p:cSld>
</p:sld>"""
    }

    private const val ROOT_RELS_XML = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="ppt/presentation.xml"/>
</Relationships>"""

    private const val SLIDE_MASTER_XML = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<p:sldMaster xmlns:a="http://schemas.openxmlformats.org/drawingml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships" xmlns:p="http://schemas.openxmlformats.org/presentationml/2006/main">
  <p:cSld><p:spTree><p:nvGrpSpPr><p:cNvPr id="1" name=""/><p:cNvGrpSpPr/><p:nvPr/></p:nvGrpSpPr><p:grpSpPr/></p:spTree></p:cSld>
  <p:clrMap bg1="lt1" tx1="dk1" bg2="lt2" tx2="dk2" accent1="accent1" accent2="accent2" accent3="accent3" accent4="accent4" accent5="accent5" accent6="accent6" hlink="hlink" folHlink="folHlink"/>
  <p:sldLayoutIdLst><p:sldLayoutId id="2147483649" r:id="rId1"/></p:sldLayoutIdLst>
</p:sldMaster>"""

    private const val SLIDE_MASTER_RELS_XML = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideLayout" Target="../slideLayouts/slideLayout1.xml"/>
</Relationships>"""

    private const val SLIDE_LAYOUT_XML = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<p:sldLayout xmlns:a="http://schemas.openxmlformats.org/drawingml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships" xmlns:p="http://schemas.openxmlformats.org/presentationml/2006/main" type="titleAndBody" preserve="1">
  <p:cSld><p:spTree><p:nvGrpSpPr><p:cNvPr id="1" name=""/><p:cNvGrpSpPr/><p:nvPr/></p:nvGrpSpPr><p:grpSpPr/></p:spTree></p:cSld>
</p:sldLayout>"""

    private const val SLIDE_LAYOUT_RELS_XML = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster" Target="../slideMasters/slideMaster1.xml"/>
</Relationships>"""

    private const val SLIDE_RELS_XML = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideLayout" Target="../slideLayouts/slideLayout1.xml"/>
</Relationships>"""
}
