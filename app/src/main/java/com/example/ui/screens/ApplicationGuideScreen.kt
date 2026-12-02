package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ApplicationGuideCategory
import com.example.data.model.ApplicationGuideItem
import com.example.data.repository.ApplicationGuideCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudyStatPillChip
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.localized
import com.example.ui.theme.CardBorderSubtle
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ErrorRedSoft
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ApplicationGuideScreen(
    uiState: SmartStudyUiState,
    onMarkReviewed: (guideId: String, titleHi: String) -> Unit,
    onToggleDocChecked: (docKey: String) -> Unit,
    onPortalOpenFailed: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    val uriHandler = LocalUriHandler.current
    var selectedCategory by remember { mutableStateOf<ApplicationGuideCategory?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedGuideId by remember { mutableStateOf<String?>(ApplicationGuideCatalog.guides.firstOrNull()?.id) }

    val filteredGuides = remember(selectedCategory, searchQuery) {
        ApplicationGuideCatalog.filterGuides(selectedCategory, searchQuery)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1040.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                title = localized(
                    lang,
                    "स्मार्ट आवेदन गाइड (Smart Application Guide)",
                    "Smart Application Guide"
                ),
                subtitle = "सभी 12 चरणों के साथ छात्रवृत्ति, प्रवेश और परीक्षा आवेदन की सुरक्षित व सत्यापित जानकारी।",
                eyebrow = localized(lang, "आवेदन एवं दस्तावेज़ गाइड", "OFFICIAL PORTAL GUIDE"),
                icon = Icons.Rounded.Assignment,
                trailingContent = {
                    SmartStudyStatPillChip(
                        label = "जाँच: ${ApplicationGuideCatalog.LAST_VERIFICATION_DATE}",
                        icon = Icons.Rounded.Verified,
                        backgroundColor = WarmYellowSoft,
                        contentColor = InkPrimary
                    )
                }
            )

            // Important Guide-Only Safety Notice
            SmartStudyCalloutBanner(
                text = "महत्वपूर्ण सुरक्षा सूचना: Smart Study केवल चरणबद्ध मार्गदर्शन और दस्तावेज़ चेकलिस्ट प्रदान करता है। यह कभी भी आपकी ओर से फॉर्म सबमिट नहीं करता और न ही OTP/पासवर्ड मांगता है।",
                icon = Icons.Rounded.Security,
                backgroundColor = PurpleSoft.copy(alpha = 0.72f),
                borderColor = PurplePrimary.copy(alpha = 0.35f),
                contentColor = PurpleDeep
            )

            // Category Filter & Search
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            label = { Text("गाइड खोजें (जैसे NMMS, Bihar, NSP, Navodaya, APAAR)") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("app_guide_search")
                        )
                        if (selectedCategory != null || searchQuery.isNotBlank()) {
                            OutlinedButton(
                                onClick = {
                                    selectedCategory = null
                                    searchQuery = ""
                                },
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("app_guide_clear_filters")
                            ) {
                                Text("फ़िल्टर साफ़ करें")
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text("सभी श्रेणियाँ (${ApplicationGuideCatalog.guides.size})") }
                        )
                        ApplicationGuideCategory.entries.forEach { cat ->
                            FilterChip(
                                selected = selectedCategory == cat,
                                onClick = { selectedCategory = cat },
                                label = { Text(cat.labelHi) },
                                modifier = Modifier.testTag("app_guide_cat_${cat.name.lowercase()}")
                            )
                        }
                    }
                }

            if (filteredGuides.isEmpty()) {
                SmartStudyEmptyStateCard(
                    title = "चयनित श्रेणी या खोज के लिए कोई आवेदन गाइड नहीं मिला।",
                    message = "कृपया 'फ़िल्टर साफ़ करें' दबाकर सभी उपलब्ध आवेदन गाइड देखें।",
                    icon = Icons.Rounded.SearchOff,
                    actionLabel = "फ़िल्टर साफ़ करें",
                    onActionClick = {
                        selectedCategory = null
                        searchQuery = ""
                    }
                )
            } else {
                filteredGuides.forEach { guide ->
                    val isExpanded = expandedGuideId == guide.id
                    val isReviewed = guide.id in uiState.reviewedGuideIds
                    ApplicationGuideCard(
                        guide = guide,
                        isExpanded = isExpanded,
                        isReviewed = isReviewed,
                        checkedDocKeys = uiState.checkedGuideDocKeys,
                        onToggleExpand = {
                            expandedGuideId = if (isExpanded) null else guide.id
                        },
                        onMarkReviewed = { onMarkReviewed(guide.id, guide.titleHi) },
                        onToggleDocChecked = onToggleDocChecked,
                        onOpenOfficialPortal = {
                            try {
                                uriHandler.openUri(guide.officialWebsiteUrl)
                            } catch (_: Exception) {
                                onPortalOpenFailed(
                                    "आधिकारिक वेबसाइट खुल नहीं सकी: ${guide.officialWebsiteUrl}"
                                )
                            }
                        }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ApplicationGuideCard(
    guide: ApplicationGuideItem,
    isExpanded: Boolean,
    isReviewed: Boolean,
    checkedDocKeys: Set<String>,
    onToggleExpand: () -> Unit,
    onMarkReviewed: () -> Unit,
    onToggleDocChecked: (String) -> Unit,
    onOpenOfficialPortal: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, if (isReviewed) SuccessGreen.copy(alpha = 0.5f) else DividerSubtle),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onToggleExpand)
                    .padding(4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(color = SkyBlueSoft, shape = RoundedCornerShape(50)) {
                            Text(
                                text = guide.category.labelHi,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = RoyalBlueDeep,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Surface(
                            color = if (guide.isDatesTentative) WarmYellowSoft else SuccessGreenSoft,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (guide.isDatesTentative) "संभावित तिथियाँ (Tentative)" else "सतत / सत्यापित प्रक्रिया",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (guide.isDatesTentative) InkPrimary else SuccessGreen,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (isReviewed) {
                            Surface(color = SuccessGreenSoft, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "समीक्षा पूर्ण ✓",
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SuccessGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Text(
                        text = guide.titleHi,
                        style = MaterialTheme.typography.titleLarge,
                        color = RoyalBlueDeep
                    )
                    Text(
                        text = "${guide.titleEn} • स्रोत: ${guide.officialSourceLabel} • जांच तिथि: ${guide.lastVerifiedDate}",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }

                Icon(
                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = "गाइड विवरण खोलें/बंद करें",
                    tint = RoyalBlueDeep
                )
            }

            if (isExpanded) {
                HorizontalDivider(color = DividerSubtle)

                GuideSectionBlock("1. परिचय (Introduction)", listOf(guide.introductionHi))
                GuideSectionBlock("2. पात्रता (Eligibility)", guide.eligibilityHi.lines())
                GuideSectionBlock(
                    "3. आवेदन तिथियाँ व स्थिति (Application Dates)",
                    listOf(guide.applicationDatesHi)
                )

                // 4. Interactive Required Documents Checklist
                Surface(
                    color = SkyBlueSoft.copy(alpha = 0.35f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "4. आवश्यक दस्तावेज़ चेकलिस्ट (Required Documents Checklist)",
                            style = MaterialTheme.typography.titleSmall,
                            color = RoyalBlueDeep,
                            fontWeight = FontWeight.Bold
                        )
                        guide.requiredDocumentsChecklist.forEachIndexed { idx, doc ->
                            val docKey = "${guide.id}_doc_$idx"
                            val checked = docKey in checkedDocKeys
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onToggleDocChecked(docKey) },
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = checked,
                                    onCheckedChange = { onToggleDocChecked(docKey) }
                                )
                                Text(
                                    text = doc,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkPrimary
                                )
                            }
                        }
                    }
                }

                // 5. Official Website
                Surface(
                    color = SuccessGreenSoft.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.Verified, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "5. आधिकारिक वेबसाइट (Official Website)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = SuccessGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = guide.officialWebsiteUrl,
                                style = MaterialTheme.typography.bodyMedium,
                                color = RoyalBlueDeep
                            )
                        }
                        OutlinedButton(
                            onClick = onOpenOfficialPortal,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("guide_portal_${guide.id}")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("खोलें")
                        }
                    }
                }

                GuideSectionBlock("6. पंजीकरण प्रक्रिया (Registration Process)", guide.registrationProcessHi)
                GuideSectionBlock("7. चरणबद्ध फॉर्म भरने के निर्देश (Step-by-Step Form)", guide.stepByStepFormHi)
                GuideSectionBlock("8. दस्तावेज़ अपलोड मार्गदर्शन (Document Upload)", guide.documentUploadGuidanceHi)
                GuideSectionBlock("9. अंतिम सबमिशन जाँच (Final Submission)", guide.finalSubmissionGuidanceHi)
                GuideSectionBlock("10. आवेदन स्थिति जांच (Application Status Info)", listOf(guide.applicationStatusInfoHi))

                // 11. Common Mistakes
                Surface(
                    color = ErrorRedSoft.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(18.dp))
                            Text(
                                text = "11. सामान्य गलतियाँ जिनसे बचें (Common Mistakes)",
                                style = MaterialTheme.typography.titleSmall,
                                color = ErrorRed,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        guide.commonMistakesHi.forEach { mistake ->
                            Text("• $mistake", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                        }
                    }
                }

                // 12. FAQs
                Surface(
                    color = PurpleSoft.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "12. अक्सर पूछे जाने वाले प्रश्न (FAQs)",
                            style = MaterialTheme.typography.titleSmall,
                            color = PurpleDeep,
                            fontWeight = FontWeight.Bold
                        )
                        guide.faqs.forEach { faq ->
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text("प्र: ${faq.questionHi}", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                                Text("उ: ${faq.answerHi}", style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                            }
                        }
                    }
                }

                Button(
                    onClick = onMarkReviewed,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isReviewed) SuccessGreen else WarmYellow,
                        contentColor = if (isReviewed) PureWhite else InkPrimary
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("guide_mark_reviewed_${guide.id}")
                ) {
                    Icon(
                        imageVector = if (isReviewed) Icons.Rounded.CheckCircle else Icons.Rounded.Assignment,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (isReviewed) "गाइड समीक्षा पूर्ण चिह्नित ✓" else "मैंने यह गाइड पढ़ व समझ ली है",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun GuideSectionBlock(title: String, lines: List<String>) {
    Surface(
        color = SkyBlueSoft.copy(alpha = 0.25f),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, DividerSubtle),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = RoyalBlueDeep,
                fontWeight = FontWeight.Bold
            )
            lines.filter { it.isNotBlank() }.forEach { line ->
                Text("• $line", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
            }
        }
    }
}
