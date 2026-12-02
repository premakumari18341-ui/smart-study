package com.example.data.repository

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.CertificateRequirementProgress
import com.example.data.model.ContentPublishStatus
import com.example.data.model.CustomCmsMcq
import com.example.data.model.CustomCmsNote
import com.example.data.model.LearningHistoryEntry
import com.example.data.model.NotificationPreferences
import com.example.data.model.SecretCodeEntry
import com.example.data.model.SecretCodeRedemptionRecord
import com.example.data.model.WeakTopicRecord
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64

private val Context.phase4To6DataStore by preferencesDataStore(name = "smart_study_phase4_6_prefs")

data class Phase4To6PersistedData(
    val completedDigitalSkillIds: Set<String> = emptySet(),
    val digitalSkillQuizScores: Map<String, Int> = emptyMap(),
    val lastDigitalLessonId: String? = null,
    val reviewedGuideIds: Set<String> = emptySet(),
    val checkedGuideDocKeys: Set<String> = emptySet(),
    val weakTopics: List<WeakTopicRecord> = emptyList(),
    val learningHistory: List<LearningHistoryEntry> = emptyList(),
    val cmsNotes: List<CustomCmsNote> = emptyList(),
    val cmsMcqs: List<CustomCmsMcq> = emptyList(),
    val notificationPrefs: NotificationPreferences = NotificationPreferences(),
    val readNotificationIds: Set<String> = emptySet(),
    val adminPinConfigured: Boolean = false,
    val ownerPinConfigured: Boolean = false,
    val redeemedSecretCodes: Set<String> = emptySet(),
    val redeemedSecretCodeRecords: Map<String, SecretCodeRedemptionRecord> = emptyMap(),
    val ownerCustomSecretCodes: List<SecretCodeEntry> = emptyList(),
    val ownerWhatsappNumber: String = TPointShopCatalog.DEFAULT_OWNER_WHATSAPP_NUMBER
)

class Phase4To6LocalStore(private val context: Context) {

    private object Keys {
        val COMPLETED_DS_IDS = stringPreferencesKey("completed_ds_ids_json")
        val DS_QUIZ_SCORES = stringPreferencesKey("ds_quiz_scores_json")
        val LAST_DS_LESSON_ID = stringPreferencesKey("last_ds_lesson_id")
        val REVIEWED_GUIDE_IDS = stringPreferencesKey("reviewed_guide_ids_json")
        val CHECKED_GUIDE_DOCS = stringPreferencesKey("checked_guide_docs_json")
        val WEAK_TOPICS = stringPreferencesKey("weak_topics_json")
        val LEARNING_HISTORY = stringPreferencesKey("learning_history_json")
        val CMS_NOTES = stringPreferencesKey("cms_notes_json")
        val CMS_MCQS = stringPreferencesKey("cms_mcqs_json")
        val PREF_STUDY = booleanPreferencesKey("notif_pref_study")
        val PREF_REVISION = booleanPreferencesKey("notif_pref_revision")
        val PREF_SCHOLARSHIP = booleanPreferencesKey("notif_pref_scholarship")
        val PREF_EXAM = booleanPreferencesKey("notif_pref_exam")
        val READ_NOTIF_IDS = stringPreferencesKey("read_notif_ids_json")
        val ADMIN_PIN_SALT = stringPreferencesKey("admin_pin_salt")
        val ADMIN_PIN_HASH = stringPreferencesKey("admin_pin_hash")
        val OWNER_PIN_SALT = stringPreferencesKey("owner_pin_salt")
        val OWNER_PIN_HASH = stringPreferencesKey("owner_pin_hash")
        val REDEEMED_SECRET_CODES = stringPreferencesKey("redeemed_secret_codes_json")
        val REDEEMED_SECRET_CODE_RECORDS = stringPreferencesKey("redeemed_secret_code_records_json")
        val OWNER_CUSTOM_CODES = stringPreferencesKey("owner_custom_codes_json")
        val OWNER_WHATSAPP_NUMBER = stringPreferencesKey("owner_whatsapp_number")
    }

    val stateFlow: Flow<Phase4To6PersistedData> = context.phase4To6DataStore.data.map { prefs ->
        Phase4To6PersistedData(
            completedDigitalSkillIds = decodeStringSet(prefs[Keys.COMPLETED_DS_IDS]),
            digitalSkillQuizScores = decodeIntMap(prefs[Keys.DS_QUIZ_SCORES]),
            lastDigitalLessonId = prefs[Keys.LAST_DS_LESSON_ID]?.takeIf { it.isNotBlank() },
            reviewedGuideIds = decodeStringSet(prefs[Keys.REVIEWED_GUIDE_IDS]),
            checkedGuideDocKeys = decodeStringSet(prefs[Keys.CHECKED_GUIDE_DOCS]),
            weakTopics = decodeWeakTopics(prefs[Keys.WEAK_TOPICS]),
            learningHistory = decodeHistory(prefs[Keys.LEARNING_HISTORY]),
            cmsNotes = decodeCmsNotes(prefs[Keys.CMS_NOTES]),
            cmsMcqs = decodeCmsMcqs(prefs[Keys.CMS_MCQS]),
            notificationPrefs = NotificationPreferences(
                studyRemindersEnabled = prefs[Keys.PREF_STUDY] ?: true,
                revisionRemindersEnabled = prefs[Keys.PREF_REVISION] ?: true,
                scholarshipAlertsEnabled = prefs[Keys.PREF_SCHOLARSHIP] ?: true,
                examAlertsEnabled = prefs[Keys.PREF_EXAM] ?: true
            ),
            readNotificationIds = decodeStringSet(prefs[Keys.READ_NOTIF_IDS]),
            adminPinConfigured = !prefs[Keys.ADMIN_PIN_HASH].isNullOrBlank(),
            ownerPinConfigured = !prefs[Keys.OWNER_PIN_HASH].isNullOrBlank(),
            redeemedSecretCodes = decodeStringSet(prefs[Keys.REDEEMED_SECRET_CODES]),
            redeemedSecretCodeRecords = decodeRedemptionRecords(prefs[Keys.REDEEMED_SECRET_CODE_RECORDS]),
            ownerCustomSecretCodes = decodeSecretCodes(prefs[Keys.OWNER_CUSTOM_CODES]),
            ownerWhatsappNumber = prefs[Keys.OWNER_WHATSAPP_NUMBER]
                ?.takeIf { it.isNotBlank() }
                ?.let { TPointShopCatalog.normalizeWhatsappE164Digits(it) }
                ?: TPointShopCatalog.DEFAULT_OWNER_WHATSAPP_NUMBER
        )
    }

    suspend fun toggleDigitalLessonCompleted(lessonId: String, titleHi: String, titleEn: String): Boolean {
        var nowCompleted = false
        context.phase4To6DataStore.edit { prefs ->
            val set = decodeStringSet(prefs[Keys.COMPLETED_DS_IDS]).toMutableSet()
            nowCompleted = if (lessonId in set) {
                set.remove(lessonId)
                false
            } else {
                set.add(lessonId)
                true
            }
            prefs[Keys.COMPLETED_DS_IDS] = encodeStringSet(set)
            prefs[Keys.LAST_DS_LESSON_ID] = lessonId
            if (nowCompleted) {
                val history = decodeHistory(prefs[Keys.LEARNING_HISTORY]).toMutableList()
                history.add(
                    0,
                    LearningHistoryEntry(
                        id = "hist_ds_${System.currentTimeMillis()}",
                        timestampMillis = System.currentTimeMillis(),
                        categoryTag = "Digital Skills",
                        titleHi = "पूर्ण: $titleHi",
                        titleEn = "Completed: $titleEn",
                        detailText = "डिजिटल कौशल पाठ पूर्ण चिह्नित किया गया।"
                    )
                )
                prefs[Keys.LEARNING_HISTORY] = encodeHistory(history.take(80))
            }
        }
        return nowCompleted
    }

    suspend fun setLastDigitalLesson(lessonId: String) {
        context.phase4To6DataStore.edit { prefs ->
            prefs[Keys.LAST_DS_LESSON_ID] = lessonId
        }
    }

    suspend fun recordDigitalQuizResult(
        lessonId: String,
        lessonTitleHi: String,
        lessonTitleEn: String,
        scorePercent: Int,
        wrongTopics: List<String>
    ) {
        context.phase4To6DataStore.edit { prefs ->
            val scores = decodeIntMap(prefs[Keys.DS_QUIZ_SCORES]).toMutableMap()
            val prevBest = scores[lessonId] ?: 0
            if (scorePercent >= prevBest) {
                scores[lessonId] = scorePercent
            }
            prefs[Keys.DS_QUIZ_SCORES] = encodeIntMap(scores)
            prefs[Keys.LAST_DS_LESSON_ID] = lessonId

            if (scorePercent >= 60) {
                val completed = decodeStringSet(prefs[Keys.COMPLETED_DS_IDS]).toMutableSet()
                completed.add(lessonId)
                prefs[Keys.COMPLETED_DS_IDS] = encodeStringSet(completed)
            }

            if (wrongTopics.isNotEmpty()) {
                val weak = decodeWeakTopics(prefs[Keys.WEAK_TOPICS]).toMutableList()
                val now = System.currentTimeMillis()
                wrongTopics.forEach { topic ->
                    val existingIdx = weak.indexOfFirst { it.topicTag.equals(topic, ignoreCase = true) }
                    if (existingIdx >= 0) {
                        val old = weak[existingIdx]
                        weak[existingIdx] = old.copy(incorrectCount = old.incorrectCount + 1, lastAttemptMillis = now)
                    } else {
                        weak.add(0, WeakTopicRecord(topicTag = topic, sourceModule = "Digital Skills", incorrectCount = 1, lastAttemptMillis = now))
                    }
                }
                prefs[Keys.WEAK_TOPICS] = encodeWeakTopics(weak.take(40))
            }

            val history = decodeHistory(prefs[Keys.LEARNING_HISTORY]).toMutableList()
            history.add(
                0,
                LearningHistoryEntry(
                    id = "hist_dsq_${System.currentTimeMillis()}",
                    timestampMillis = System.currentTimeMillis(),
                    categoryTag = "Digital Skills Quiz",
                    titleHi = "$lessonTitleHi ($scorePercent%)",
                    titleEn = "$lessonTitleEn ($scorePercent%)",
                    detailText = if (scorePercent >= 60) "क्विज़ उत्तीर्ण" else "अभ्यास जारी (पुनरावृत्ति सुझाव)"
                )
            )
            prefs[Keys.LEARNING_HISTORY] = encodeHistory(history.take(80))
        }
    }

    suspend fun recordTestOutcome(
        sourceModule: String,
        titleHi: String,
        titleEn: String,
        scorePercent: Int,
        wrongTopics: List<String>
    ) {
        context.phase4To6DataStore.edit { prefs ->
            if (wrongTopics.isNotEmpty()) {
                val weak = decodeWeakTopics(prefs[Keys.WEAK_TOPICS]).toMutableList()
                val now = System.currentTimeMillis()
                wrongTopics.forEach { topic ->
                    val existingIdx = weak.indexOfFirst { it.topicTag.equals(topic, ignoreCase = true) }
                    if (existingIdx >= 0) {
                        val old = weak[existingIdx]
                        weak[existingIdx] = old.copy(incorrectCount = old.incorrectCount + 1, lastAttemptMillis = now)
                    } else {
                        weak.add(0, WeakTopicRecord(topicTag = topic, sourceModule = sourceModule, incorrectCount = 1, lastAttemptMillis = now))
                    }
                }
                prefs[Keys.WEAK_TOPICS] = encodeWeakTopics(weak.take(40))
            }

            val history = decodeHistory(prefs[Keys.LEARNING_HISTORY]).toMutableList()
            history.add(
                0,
                LearningHistoryEntry(
                    id = "hist_test_${System.currentTimeMillis()}",
                    timestampMillis = System.currentTimeMillis(),
                    categoryTag = sourceModule,
                    titleHi = "$titleHi ($scorePercent%)",
                    titleEn = "$titleEn ($scorePercent%)",
                    detailText = if (wrongTopics.isEmpty()) "सभी उत्तर सही!" else "सुधार क्षेत्र: ${wrongTopics.distinct().joinToString(", ")}"
                )
            )
            prefs[Keys.LEARNING_HISTORY] = encodeHistory(history.take(80))
        }
    }

    suspend fun markWeakTopicRevised(topicTag: String) {
        context.phase4To6DataStore.edit { prefs ->
            val weak = decodeWeakTopics(prefs[Keys.WEAK_TOPICS]).filterNot { it.topicTag.equals(topicTag, ignoreCase = true) }
            prefs[Keys.WEAK_TOPICS] = encodeWeakTopics(weak)

            val history = decodeHistory(prefs[Keys.LEARNING_HISTORY]).toMutableList()
            history.add(
                0,
                LearningHistoryEntry(
                    id = "hist_rev_${System.currentTimeMillis()}",
                    timestampMillis = System.currentTimeMillis(),
                    categoryTag = "Smart Revision",
                    titleHi = "पुनरावृत्ति पूर्ण: $topicTag",
                    titleEn = "Revised: $topicTag",
                    detailText = "कमज़ोर विषय की पुनरावृत्ति चिह्नित।"
                )
            )
            prefs[Keys.LEARNING_HISTORY] = encodeHistory(history.take(80))
        }
    }

    suspend fun markGuideReviewed(guideId: String, guideTitleHi: String) {
        context.phase4To6DataStore.edit { prefs ->
            val set = decodeStringSet(prefs[Keys.REVIEWED_GUIDE_IDS]).toMutableSet()
            val added = set.add(guideId)
            prefs[Keys.REVIEWED_GUIDE_IDS] = encodeStringSet(set)
            if (added) {
                val history = decodeHistory(prefs[Keys.LEARNING_HISTORY]).toMutableList()
                history.add(
                    0,
                    LearningHistoryEntry(
                        id = "hist_guide_${System.currentTimeMillis()}",
                        timestampMillis = System.currentTimeMillis(),
                        categoryTag = "Application Guide",
                        titleHi = "समीक्षा: $guideTitleHi",
                        titleEn = "Reviewed Guide",
                        detailText = "दस्तावेज़ व आवेदन चरण पढ़े गए।"
                    )
                )
                prefs[Keys.LEARNING_HISTORY] = encodeHistory(history.take(80))
            }
        }
    }

    suspend fun toggleGuideDocChecked(docKey: String) {
        context.phase4To6DataStore.edit { prefs ->
            val set = decodeStringSet(prefs[Keys.CHECKED_GUIDE_DOCS]).toMutableSet()
            if (docKey in set) set.remove(docKey) else set.add(docKey)
            prefs[Keys.CHECKED_GUIDE_DOCS] = encodeStringSet(set)
        }
    }

    suspend fun upsertCmsNote(note: CustomCmsNote) {
        context.phase4To6DataStore.edit { prefs ->
            val list = decodeCmsNotes(prefs[Keys.CMS_NOTES]).toMutableList()
            val idx = list.indexOfFirst { it.id == note.id }
            if (idx >= 0) list[idx] = note else list.add(0, note)
            prefs[Keys.CMS_NOTES] = encodeCmsNotes(list)
        }
    }

    suspend fun deleteCmsNote(noteId: String) {
        context.phase4To6DataStore.edit { prefs ->
            val list = decodeCmsNotes(prefs[Keys.CMS_NOTES]).filterNot { it.id == noteId }
            prefs[Keys.CMS_NOTES] = encodeCmsNotes(list)
        }
    }

    suspend fun upsertCmsMcq(mcq: CustomCmsMcq) {
        context.phase4To6DataStore.edit { prefs ->
            val list = decodeCmsMcqs(prefs[Keys.CMS_MCQS]).toMutableList()
            val idx = list.indexOfFirst { it.id == mcq.id }
            if (idx >= 0) list[idx] = mcq else list.add(0, mcq)
            prefs[Keys.CMS_MCQS] = encodeCmsMcqs(list)
        }
    }

    suspend fun deleteCmsMcq(mcqId: String) {
        context.phase4To6DataStore.edit { prefs ->
            val list = decodeCmsMcqs(prefs[Keys.CMS_MCQS]).filterNot { it.id == mcqId }
            prefs[Keys.CMS_MCQS] = encodeCmsMcqs(list)
        }
    }

    suspend fun updateNotificationPreferences(newPrefs: NotificationPreferences) {
        context.phase4To6DataStore.edit { prefs ->
            prefs[Keys.PREF_STUDY] = newPrefs.studyRemindersEnabled
            prefs[Keys.PREF_REVISION] = newPrefs.revisionRemindersEnabled
            prefs[Keys.PREF_SCHOLARSHIP] = newPrefs.scholarshipAlertsEnabled
            prefs[Keys.PREF_EXAM] = newPrefs.examAlertsEnabled
        }
    }

    suspend fun markNotificationRead(notifId: String) {
        context.phase4To6DataStore.edit { prefs ->
            val set = decodeStringSet(prefs[Keys.READ_NOTIF_IDS]).toMutableSet()
            set.add(notifId)
            prefs[Keys.READ_NOTIF_IDS] = encodeStringSet(set)
        }
    }

    suspend fun setupLocalAdminPin(rawPin: String): Boolean {
        val clean = rawPin.trim()
        if (clean.length < 6) return false
        val salt = generateSalt()
        val hash = sha256(salt, clean)
        context.phase4To6DataStore.edit { prefs ->
            prefs[Keys.ADMIN_PIN_SALT] = salt
            prefs[Keys.ADMIN_PIN_HASH] = hash
        }
        return true
    }

    suspend fun verifyLocalAdminPin(rawPin: String): Boolean {
        val prefs = context.phase4To6DataStore.data.first()
        val salt = prefs[Keys.ADMIN_PIN_SALT].orEmpty()
        val expectedHash = prefs[Keys.ADMIN_PIN_HASH].orEmpty()
        if (salt.isBlank() || expectedHash.isBlank()) return false
        return sha256(salt, rawPin.trim()) == expectedHash
    }

    suspend fun setupOwnerPin(rawPin: String): Boolean {
        val clean = rawPin.trim()
        if (clean.length < 6) return false
        val salt = generateSalt()
        val hash = sha256(salt, clean)
        context.phase4To6DataStore.edit { prefs ->
            prefs[Keys.OWNER_PIN_SALT] = salt
            prefs[Keys.OWNER_PIN_HASH] = hash
        }
        return true
    }

    suspend fun verifyOwnerPin(rawPin: String): Boolean {
        val prefs = context.phase4To6DataStore.data.first()
        val salt = prefs[Keys.OWNER_PIN_SALT].orEmpty()
        val expectedHash = prefs[Keys.OWNER_PIN_HASH].orEmpty()
        if (salt.isBlank() || expectedHash.isBlank()) return false
        return sha256(salt, rawPin.trim()) == expectedHash
    }

    suspend fun markSecretCodeRedeemed(
        normalizedCode: String,
        redeemedBy: String,
        redeemedAtMillis: Long = System.currentTimeMillis()
    ): Boolean {
        var added = false
        context.phase4To6DataStore.edit { prefs ->
            val set = decodeStringSet(prefs[Keys.REDEEMED_SECRET_CODES]).toMutableSet()
            val records = decodeRedemptionRecords(prefs[Keys.REDEEMED_SECRET_CODE_RECORDS]).toMutableMap()
            if (normalizedCode !in set && normalizedCode !in records) {
                set.add(normalizedCode)
                records[normalizedCode] = SecretCodeRedemptionRecord(
                    code = normalizedCode,
                    redeemedBy = redeemedBy.ifBlank { "Student" },
                    redeemedAtMillis = redeemedAtMillis
                )
                prefs[Keys.REDEEMED_SECRET_CODES] = encodeStringSet(set)
                prefs[Keys.REDEEMED_SECRET_CODE_RECORDS] = encodeRedemptionRecords(records)
                added = true
            }
        }
        return added
    }

    suspend fun addOwnerCustomSecretCode(entry: SecretCodeEntry): Boolean {
        var added = false
        context.phase4To6DataStore.edit { prefs ->
            val list = decodeSecretCodes(prefs[Keys.OWNER_CUSTOM_CODES]).toMutableList()
            if (list.none { it.code.equals(entry.code, ignoreCase = true) }) {
                list.add(0, entry.copy(tPointsBonus = TPointShopCatalog.SECRET_CODE_T_POINTS))
                prefs[Keys.OWNER_CUSTOM_CODES] = encodeSecretCodes(list)
                added = true
            }
        }
        return added
    }

    suspend fun updateOwnerWhatsappNumber(rawNumber: String) {
        val normalized = if (rawNumber.isBlank()) {
            TPointShopCatalog.DEFAULT_OWNER_WHATSAPP_NUMBER
        } else {
            TPointShopCatalog.normalizeWhatsappE164Digits(rawNumber).take(15)
        }
        context.phase4To6DataStore.edit { prefs ->
            prefs[Keys.OWNER_WHATSAPP_NUMBER] = normalized
        }
    }

    suspend fun clearProgressOnly() {
        context.phase4To6DataStore.edit { prefs ->
            prefs.remove(Keys.COMPLETED_DS_IDS)
            prefs.remove(Keys.DS_QUIZ_SCORES)
            prefs.remove(Keys.LAST_DS_LESSON_ID)
            prefs.remove(Keys.REVIEWED_GUIDE_IDS)
            prefs.remove(Keys.CHECKED_GUIDE_DOCS)
            prefs.remove(Keys.WEAK_TOPICS)
            prefs.remove(Keys.LEARNING_HISTORY)
            prefs.remove(Keys.READ_NOTIF_IDS)
        }
    }

    private fun decodeStringSet(raw: String?): Set<String> {
        if (raw.isNullOrBlank()) return emptySet()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { arr.optString(it) }.filter { it.isNotBlank() }.toSet()
        } catch (_: Exception) {
            emptySet()
        }
    }

    private fun encodeStringSet(set: Set<String>): String = JSONArray(set.toList()).toString()

    private fun decodeIntMap(raw: String?): Map<String, Int> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val obj = JSONObject(raw)
            buildMap {
                obj.keys().forEach { key -> put(key, obj.optInt(key, 0)) }
            }
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun encodeIntMap(map: Map<String, Int>): String {
        val obj = JSONObject()
        map.forEach { (k, v) -> obj.put(k, v) }
        return obj.toString()
    }

    private fun decodeWeakTopics(raw: String?): List<WeakTopicRecord> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                WeakTopicRecord(
                    topicTag = o.optString("topicTag"),
                    sourceModule = o.optString("sourceModule"),
                    incorrectCount = o.optInt("incorrectCount", 1),
                    lastAttemptMillis = o.optLong("lastAttemptMillis", System.currentTimeMillis())
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeWeakTopics(list: List<WeakTopicRecord>): String {
        val arr = JSONArray()
        list.forEach { w ->
            arr.put(
                JSONObject().apply {
                    put("topicTag", w.topicTag)
                    put("sourceModule", w.sourceModule)
                    put("incorrectCount", w.incorrectCount)
                    put("lastAttemptMillis", w.lastAttemptMillis)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeHistory(raw: String?): List<LearningHistoryEntry> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                LearningHistoryEntry(
                    id = o.optString("id"),
                    timestampMillis = o.optLong("timestampMillis", System.currentTimeMillis()),
                    categoryTag = o.optString("categoryTag"),
                    titleHi = o.optString("titleHi"),
                    titleEn = o.optString("titleEn"),
                    detailText = o.optString("detailText")
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeHistory(list: List<LearningHistoryEntry>): String {
        val arr = JSONArray()
        list.forEach { h ->
            arr.put(
                JSONObject().apply {
                    put("id", h.id)
                    put("timestampMillis", h.timestampMillis)
                    put("categoryTag", h.categoryTag)
                    put("titleHi", h.titleHi)
                    put("titleEn", h.titleEn)
                    put("detailText", h.detailText)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeCmsNotes(raw: String?): List<CustomCmsNote> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                CustomCmsNote(
                    id = o.optString("id"),
                    titleEn = o.optString("titleEn"),
                    titleHi = o.optString("titleHi"),
                    subject = o.optString("subject"),
                    classLabel = o.optString("classLabel"),
                    bodyText = o.optString("bodyText"),
                    status = ContentPublishStatus.entries.firstOrNull { it.name == o.optString("status") } ?: ContentPublishStatus.DRAFT,
                    updatedAtMillis = o.optLong("updatedAtMillis", System.currentTimeMillis())
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeCmsNotes(list: List<CustomCmsNote>): String {
        val arr = JSONArray()
        list.forEach { n ->
            arr.put(
                JSONObject().apply {
                    put("id", n.id)
                    put("titleEn", n.titleEn)
                    put("titleHi", n.titleHi)
                    put("subject", n.subject)
                    put("classLabel", n.classLabel)
                    put("bodyText", n.bodyText)
                    put("status", n.status.name)
                    put("updatedAtMillis", n.updatedAtMillis)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeCmsMcqs(raw: String?): List<CustomCmsMcq> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                val opts = o.optJSONArray("options")?.let { j ->
                    (0 until j.length()).map { j.optString(it) }
                } ?: emptyList()
                CustomCmsMcq(
                    id = o.optString("id"),
                    targetChapterOrCategory = o.optString("target"),
                    questionHi = o.optString("questionHi"),
                    questionEn = o.optString("questionEn"),
                    options = opts,
                    correctIndex = o.optInt("correctIndex", 0),
                    explanationHi = o.optString("explanationHi"),
                    status = ContentPublishStatus.entries.firstOrNull { it.name == o.optString("status") } ?: ContentPublishStatus.DRAFT,
                    updatedAtMillis = o.optLong("updatedAtMillis", System.currentTimeMillis())
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeCmsMcqs(list: List<CustomCmsMcq>): String {
        val arr = JSONArray()
        list.forEach { m ->
            arr.put(
                JSONObject().apply {
                    put("id", m.id)
                    put("target", m.targetChapterOrCategory)
                    put("questionHi", m.questionHi)
                    put("questionEn", m.questionEn)
                    put("options", JSONArray(m.options))
                    put("correctIndex", m.correctIndex)
                    put("explanationHi", m.explanationHi)
                    put("status", m.status.name)
                    put("updatedAtMillis", m.updatedAtMillis)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeSecretCodes(raw: String?): List<SecretCodeEntry> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).mapNotNull { i ->
                val o = arr.getJSONObject(i)
                val code = o.optString("code").trim().uppercase()
                if (code.isBlank()) return@mapNotNull null
                SecretCodeEntry(
                    code = code,
                    tPointsBonus = TPointShopCatalog.SECRET_CODE_T_POINTS,
                    isZeroPaymentGift = o.optBoolean("isZeroPaymentGift", true),
                    packLabelHi = o.optString("packLabelHi")
                        .ifBlank { "सीक्रेट / चीप कोड (+${TPointShopCatalog.SECRET_CODE_T_POINTS} T Points • केवल 1 बार)" },
                    isCustomOwnerCode = o.optBoolean("isCustomOwnerCode", true)
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeSecretCodes(list: List<SecretCodeEntry>): String {
        val arr = JSONArray()
        list.forEach { c ->
            arr.put(
                JSONObject().apply {
                    put("code", c.code)
                    put("tPointsBonus", TPointShopCatalog.SECRET_CODE_T_POINTS)
                    put("isZeroPaymentGift", c.isZeroPaymentGift)
                    put("packLabelHi", c.packLabelHi)
                    put("isCustomOwnerCode", c.isCustomOwnerCode)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeRedemptionRecords(raw: String?): Map<String, SecretCodeRedemptionRecord> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val arr = JSONArray(raw)
            buildMap {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    val code = o.optString("code").trim().uppercase()
                    if (code.isNotBlank()) {
                        put(
                            code,
                            SecretCodeRedemptionRecord(
                                code = code,
                                redeemedBy = o.optString("redeemedBy", "Student"),
                                redeemedAtMillis = o.optLong("redeemedAtMillis", System.currentTimeMillis())
                            )
                        )
                    }
                }
            }
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun encodeRedemptionRecords(records: Map<String, SecretCodeRedemptionRecord>): String {
        val arr = JSONArray()
        records.values.forEach { r ->
            arr.put(
                JSONObject().apply {
                    put("code", r.code)
                    put("redeemedBy", r.redeemedBy)
                    put("redeemedAtMillis", r.redeemedAtMillis)
                }
            )
        }
        return arr.toString()
    }

    companion object {
        fun generateSalt(): String {
            val bytes = ByteArray(16)
            SecureRandom().nextBytes(bytes)
            return Base64.getEncoder().encodeToString(bytes)
        }

        fun sha256(salt: String, secret: String): String {
            val digest = MessageDigest.getInstance("SHA-256")
            val bytes = digest.digest("$salt:$secret".toByteArray(Charsets.UTF_8))
            return bytes.joinToString("") { "%02x".format(it) }
        }

        fun computeCertificates(
            completedChapterCount: Int,
            earnedChapterPointCount: Int,
            completedDigitalSkillCount: Int,
            passedDigitalQuizCount: Int,
            reviewedGuideCount: Int,
            nmmsScorePercent: Int?
        ): List<CertificateRequirementProgress> {
            val dsLessonSteps = completedDigitalSkillCount.coerceAtMost(3)
            val dsQuizSteps = passedDigitalQuizCount.coerceAtMost(1)
            val dsUnlocked = completedDigitalSkillCount >= 3 && passedDigitalQuizCount >= 1

            val chSteps = completedChapterCount.coerceAtMost(2)
            val chTestSteps = earnedChapterPointCount.coerceAtMost(1)
            val chUnlocked = completedChapterCount >= 2 && earnedChapterPointCount >= 1

            val guideSteps = reviewedGuideCount.coerceAtMost(2)
            val nmmsStep = if ((nmmsScorePercent ?: 0) >= 60) 1 else 0
            val nmmsUnlocked = reviewedGuideCount >= 2 && (nmmsScorePercent ?: 0) >= 60

            return listOf(
                CertificateRequirementProgress(
                    id = "cert_digital_skills",
                    titleHi = "डिजिटल कौशल आधारभूत प्रमाणपत्र",
                    titleEn = "Digital Skills Foundation Certificate",
                    subtitleHi = "कंप्यूटर, साइबर सुरक्षा एवं उत्पादकता कौशल",
                    criteriaSummaryHi = "कम से कम 3 डिजिटल कौशल पाठ पूर्ण करें (${dsLessonSteps}/3) और 1 क्विज़ ≥60% से उत्तीर्ण करें (${dsQuizSteps}/1)।",
                    completedSteps = dsLessonSteps + dsQuizSteps,
                    totalSteps = 4,
                    isUnlocked = dsUnlocked
                ),
                CertificateRequirementProgress(
                    id = "cert_chapter_mastery",
                    titleHi = "अध्याय दक्षता प्रमाणपत्र",
                    titleEn = "Academic Chapter Mastery Certificate",
                    subtitleHi = "पाठ्यक्रम अध्ययन एवं अध्याय मूल्यांकन",
                    criteriaSummaryHi = "कम से कम 2 अध्याय पूर्ण करें (${chSteps}/2) और 1 अध्याय टेस्ट में अंक अर्जित करें (${chTestSteps}/1)।",
                    completedSteps = chSteps + chTestSteps,
                    totalSteps = 3,
                    isUnlocked = chUnlocked
                ),
                CertificateRequirementProgress(
                    id = "cert_scholarship_nmms",
                    titleHi = "छात्रवृत्ति एवं NMMS तैयारी प्रमाणपत्र",
                    titleEn = "Scholarship & NMMS Readiness Certificate",
                    subtitleHi = "NMMS MAT/SAT अभ्यास एवं आवेदन मार्गदर्शन",
                    criteriaSummaryHi = "कम से कम 2 आवेदन गाइड की समीक्षा करें (${guideSteps}/2) और NMMS अभ्यास टेस्ट में ≥60% प्राप्त करें (${nmmsStep}/1)।",
                    completedSteps = guideSteps + nmmsStep,
                    totalSteps = 3,
                    isUnlocked = nmmsUnlocked
                )
            )
        }
    }
}
