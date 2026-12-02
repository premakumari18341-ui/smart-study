package com.example.ui.screens

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Redeem
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.model.TPointPack
import com.example.data.repository.TPointShopCatalog
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.example.ui.SmartStudyUiState
import com.example.ui.components.PlannedBadge
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudyRewardItemCard
import com.example.ui.components.SmartStudySegmentedTabs
import com.example.ui.components.SmartStudyStatPillChip
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.localized
import com.example.ui.theme.AmberCoinSoft
import com.example.ui.theme.AmberCoinText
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

private val WhatsAppGreen = Color(0xFF16A34A)
private val WhatsAppGreenSoft = Color(0xFFDCFCE7)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PointsShopScreen(
    uiState: SmartStudyUiState,
    onRedeemSecretCode: (String) -> Unit,
    onOpenQuizChallenge: () -> Unit,
    onOpenOwnerAccess: () -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val lang = uiState.currentLanguage

    var secretCodeInput by remember { mutableStateOf("") }
    var selectedPackForDialog by remember { mutableStateOf<TPointPack?>(null) }
    var ledgerFilterTab by remember { mutableIntStateOf(0) } // 0=All, 1=Earned/Redeemed, 2=Spent

    val tBalanceText = if (uiState.isOwnerUnlimitedMode) {
        "∞ T Points (Owner)"
    } else {
        "${uiState.quizPointBalance} T Points"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 980.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                eyebrow = localized(lang, "टी पॉइंट्स शॉप एवं कोड्स", "T POINTS SHOP & CODES"),
                title = localized(lang, "T Points शॉप व सीक्रेट कोड रिडीम", "T Points Shop & Secret Redeem"),
                subtitle = localized(
                    lang,
                    "हर क्विज़ जीतने पर +1 T Point कमाएँ। पैक विवरण देखें, अभिभावक/WhatsApp सहायता लें या सीक्रेट कोड से T Points जोड़ें।",
                    "Earn +1 T Point per quiz win, inspect T Points packs, coordinate with guardians via WhatsApp, or redeem a Secret Code."
                ),
                icon = Icons.Rounded.Storefront,
                trailingContent = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SmartStudyStatPillChip(
                            label = tBalanceText,
                            icon = if (uiState.isOwnerUnlimitedMode) Icons.Rounded.AllInclusive else Icons.Rounded.MonetizationOn,
                            backgroundColor = WarmYellow,
                            contentColor = InkPrimary
                        )
                        PlannedBadge("Demo / Preview • Manual WhatsApp")
                    }
                }
            )

            SmartStudyCalloutBanner(
                text = localized(
                    lang,
                    "Demo / Preview भुगतान स्थिति: अभी कोई स्वचालित ऑनलाइन UPI/कार्ड पेमेंट गेटवे या ऑटोमैटिक बैंक सेटलमेंट सक्रिय नहीं है। जब तक सत्यापित पेमेंट गेटवे और अभिभावक-सहमति प्रवाह पूरी तरह सेट न हो, केवल मैनुअल WhatsApp समन्वय (6204684189) या Owner Secret Code ही उपलब्ध हैं।",
                    "Demo / Preview Payment Status: Automated online UPI/card payment gateway and automatic bank settlement are NOT active yet. Only Manual WhatsApp Coordination (6204684189) with guardian approval or Owner Secret Codes are active."
                ),
                icon = Icons.Rounded.Security,
                backgroundColor = WarmYellowSoft,
                borderColor = WarmYellow.copy(alpha = 0.6f),
                contentColor = InkPrimary
            )

            // Final T Points Packs Grid (20 = ₹10, 50 = ₹20, 100 = ₹30)
            Text(
                text = localized(lang, "T Points पैक (अंतिम दरें)", "T Points Packs (Final Pricing)"),
                style = MaterialTheme.typography.titleLarge,
                color = RoyalBlueDeep,
                fontWeight = FontWeight.Bold
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TPointShopCatalog.packs.forEach { pack ->
                    SmartStudyRewardItemCard(
                        categoryTag = pack.badgeHi,
                        title = "${pack.tPoints} T Points = ₹${pack.priceInr}",
                        subtitle = "${pack.titleHi} • रील्स व विशेष अध्ययन अनलॉक हेतु",
                        costLabel = "₹${pack.priceInr} (अभिभावक समन्वय)",
                        icon = Icons.Rounded.MonetizationOn,
                        iconTint = AmberCoinText,
                        iconBg = AmberCoinSoft,
                        actionLabel = "पैक चुनें / WhatsApp",
                        enabled = true,
                        onActionClick = { selectedPackForDialog = pack },
                        actionTestTag = "shop_pack_${pack.id}",
                        modifier = Modifier.widthIn(min = 240.dp, max = 310.dp)
                    )
                }
            }

            // Secret Code Search / Redeem Bar right below Packs
            SmartStudySurfaceCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = PurplePrimary.copy(alpha = 0.3f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.Redeem, contentDescription = null, tint = PurplePrimary)
                        Text(
                            text = localized(lang, "सीक्रेट कोड खोजें / रिडीम करें", "Secret Code Search & Redeem"),
                            style = MaterialTheme.typography.titleLarge,
                            color = RoyalBlueDeep
                        )
                    }
                    TextButton(onClick = onOpenOwnerAccess) {
                        Text(if (uiState.isOwnerUnlimitedMode) "Owner Vault ✓" else "Owner Portal →")
                    }
                }
                Text(
                    text = localized(
                        lang,
                        "यदि आपके पास ऐप ओनर से प्राप्त सीक्रेट / चीप कोड (SMART-XXXXXX) है, तो नीचे दर्ज कर के तुरंत +20 T Points प्राप्त करें। प्रत्येक कोड केवल 1 बार उपयोग हो सकता है।",
                        "Enter a Secret/Cheap Code (SMART-XXXXXX) issued by the App Owner to receive strictly +20 T Points. Single-use only."
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = secretCodeInput,
                        onValueChange = { secretCodeInput = it.uppercase() },
                        label = { Text("सीक्रेट कोड लिखें (उदा. SMART-XXXXXX)") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("shop_secret_code_input")
                    )
                    Button(
                        onClick = {
                            onRedeemSecretCode(secretCodeInput)
                            secretCodeInput = ""
                        },
                        enabled = secretCodeInput.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary, contentColor = PureWhite),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .height(54.dp)
                            .testTag("shop_secret_code_submit")
                    ) {
                        Text("लागू करें", fontWeight = FontWeight.Bold)
                    }
                }
                uiState.secretCodeFeedback?.let { (isSuccess, msg) ->
                    Surface(
                        color = if (isSuccess) SuccessGreenSoft else ErrorRedSoft,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(
                            1.dp,
                            if (isSuccess) SuccessGreen.copy(alpha = 0.5f) else ErrorRed.copy(alpha = 0.5f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("shop_secret_code_feedback")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = if (isSuccess) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = if (isSuccess) SuccessGreen else ErrorRed
                            )
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (isSuccess) SuccessGreen else ErrorRed,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
                Text(
                    text = localized(
                        lang,
                        "सुरक्षा सूचना: कोड उपयोग की स्थिति अभी केवल इस डिवाइस पर स्थानीय रूप से सहेजी जाती है, जब तक क्लाउड बैकएंड कनेक्ट न किया जाए।",
                        "Safety Note: Code redemption states are stored locally on this device until a cloud backend is connected."
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    color = InkSecondary
                )
            }

            // WhatsApp Support & Payment Inquiry Card (6204684189 -> https://wa.me/916204684189)
            val resolvedDigits = TPointShopCatalog.normalizeWhatsappE164Digits(uiState.ownerWhatsappNumber)
            val displayDigits = if (resolvedDigits.startsWith("91") && resolvedDigits.length == 12) {
                resolvedDigits.drop(2)
            } else {
                resolvedDigits
            }
            val studentName = uiState.activeStudent?.displayName?.ifBlank { "Student" } ?: "Student"
            val launchOwnerWhatsApp: (String) -> Unit = { prefilledMessage ->
                openWhatsAppSupport(
                    context = context,
                    rawNumber = resolvedDigits,
                    message = prefilledMessage,
                    allowBlankForSharePicker = false,
                    onFallback = {
                        clipboard.setText(AnnotatedString(prefilledMessage))
                        onNotifyMessage("WhatsApp ऐप नहीं मिला — संदेश क्लिपबोर्ड पर कॉपी हो गया है (संपर्क: +91 $displayDigits)।")
                    }
                )
            }

            SmartStudySurfaceCard(
                containerColor = WhatsAppGreenSoft.copy(alpha = 0.55f),
                borderColor = WhatsAppGreen.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(WhatsAppGreen)
                                .clickable(
                                    role = Role.Button,
                                    onClickLabel = "Open WhatsApp support $displayDigits"
                                ) {
                                    launchOwnerWhatsApp(
                                        "नमस्ते! मुझे Smart Study ऐप में T Points पैक (20 T Points = ₹10, 50 T Points = ₹20, 100 T Points = ₹30) या पेमेंट/सीक्रेट कोड के बारे में सहायता चाहिए। विद्यार्थी: $studentName"
                                    )
                                }
                                .testTag("shop_whatsapp_icon_button"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Chat,
                                contentDescription = "WhatsApp Support +91 $displayDigits",
                                tint = PureWhite,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = "WhatsApp सहायता व पेमेंट समन्वय",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "संपर्क: +91 $displayDigits (wa.me/$resolvedDigits) • पैक पूछताछ या कोड सहायता के लिए सीधे WhatsApp खोलें।",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        }
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = {
                            launchOwnerWhatsApp(
                                "नमस्ते! मुझे Smart Study ऐप में T Points पैक (20 T Points = ₹10, 50 T Points = ₹20, 100 T Points = ₹30) या पेमेंट/सीक्रेट कोड के बारे में सहायता चाहिए। विद्यार्थी: $studentName"
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen, contentColor = PureWhite),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("shop_whatsapp_support_button")
                    ) {
                        Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("WhatsApp", fontWeight = FontWeight.Bold)
                    }
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            launchOwnerWhatsApp(
                                "नमस्ते! मुझे Smart Study के T Points पैक की जानकारी चाहिए:\n• 20 T Points = ₹10\n• 50 T Points = ₹20\n• 100 T Points = ₹30\nकृपया अभिभावक-सहमति प्रक्रिया व कोड सहायता बताएं। विद्यार्थी: $studentName"
                            )
                        },
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, WhatsAppGreen.copy(alpha = 0.6f)),
                        modifier = Modifier.testTag("shop_whatsapp_packs_inquiry_button")
                    ) {
                        Icon(Icons.Rounded.Chat, contentDescription = null, tint = WhatsAppGreen, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("पैक पूछताछ (₹10 / ₹20 / ₹30)", color = WhatsAppGreen, fontWeight = FontWeight.SemiBold)
                    }
                    OutlinedButton(
                        onClick = {
                            launchOwnerWhatsApp(
                                "नमस्ते! मुझे Smart Study ऐप में पेमेंट समन्वय या Secret Code रिडीम करने में सहायता चाहिए। विद्यार्थी: $studentName"
                            )
                        },
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, WhatsAppGreen.copy(alpha = 0.6f)),
                        modifier = Modifier.testTag("shop_whatsapp_code_help_button")
                    ) {
                        Icon(Icons.Rounded.Chat, contentDescription = null, tint = WhatsAppGreen, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("पेमेंट / कोड सहायता", color = WhatsAppGreen, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            // T Points Transaction Ledger (Earned / Spent / Redeemed)
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = localized(lang, "T Points खाता इतिहास (Ledger)", "T Points History Ledger"),
                        style = MaterialTheme.typography.titleLarge,
                        color = RoyalBlueDeep
                    )
                    OutlinedButton(onClick = onOpenQuizChallenge, shape = RoundedCornerShape(50)) {
                        Text("+1 T Pt क्विज़ खेलें")
                    }
                }
                SmartStudySegmentedTabs(
                    tabs = listOf("सभी (All)", "अर्जित / कोड", "खर्च (Spent)"),
                    selectedIndex = ledgerFilterTab,
                    onSelectTab = { ledgerFilterTab = it },
                    testTagPrefix = "shop_ledger_tab"
                )
                val filteredTx = uiState.pointTransactions.filter { tx ->
                    when (ledgerFilterTab) {
                        1 -> tx.deltaPoints > 0
                        2 -> tx.deltaPoints < 0
                        else -> true
                    }
                }
                if (filteredTx.isEmpty()) {
                    Text(
                        text = "अभी कोई T Points लेन-देन दर्ज नहीं है। कोई क्विज़ जीतें (+1 T Point) या सीक्रेट कोड रिडीम करें!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkSecondary
                    )
                } else {
                    filteredTx.take(25).forEach { tx ->
                        val positive = tx.deltaPoints >= 0
                        Surface(
                            color = if (positive) SuccessGreenSoft.copy(alpha = 0.55f) else ErrorRedSoft.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, DividerSubtle),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(tx.description, style = MaterialTheme.typography.labelLarge, color = InkPrimary)
                                    Text(
                                        text = if (positive) "क्रेडिट (Earned / Redeemed)" else "रील अनलॉक खर्च",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkSecondary
                                    )
                                }
                                Text(
                                    text = "${if (positive) "+" else ""}${tx.deltaPoints} T Pts",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (positive) SuccessGreen else ErrorRed,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    selectedPackForDialog?.let { pack ->
        val resolvedDigits = TPointShopCatalog.normalizeWhatsappE164Digits(uiState.ownerWhatsappNumber)
        val displayDigits = if (resolvedDigits.startsWith("91") && resolvedDigits.length == 12) {
            resolvedDigits.drop(2)
        } else {
            resolvedDigits
        }
        AlertDialog(
            onDismissRequest = { selectedPackForDialog = null },
            title = { Text("${pack.tPoints} T Points पैक — ₹${pack.priceInr}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("• पैक: ${pack.titleHi} (${pack.tPoints} T Points = ₹${pack.priceInr})")
                    Text("• स्थिति: Demo / Preview — Manual WhatsApp Coordination (+91 $displayDigits)")
                    Text(
                        "• सुरक्षा सूचना: इस ऐप में कोई लाइव ऑनलाइन पेमेंट गेटवे या स्वचालित बैंक सेटलमेंट सक्रिय नहीं है। अभिभावक की सहमति से WhatsApp (+91 $displayDigits) पर पैक पूछताछ भेजें, या प्राप्त Secret Code ऊपर रिडीम बॉक्स में डालें।",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val msg = "नमस्ते! मुझे Smart Study के लिए ${pack.tPoints} T Points पैक (₹${pack.priceInr}) की जानकारी / अभिभावक-अनुमोदित कोड सहायता चाहिए।"
                        openWhatsAppSupport(
                            context = context,
                            rawNumber = resolvedDigits,
                            message = msg,
                            allowBlankForSharePicker = false,
                            onFallback = {
                                clipboard.setText(AnnotatedString(msg))
                                onNotifyMessage("WhatsApp उपलब्ध नहीं है — अनुरोध संदेश क्लिपबोर्ड पर कॉपी हो गया।")
                            }
                        )
                        selectedPackForDialog = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen, contentColor = PureWhite)
                ) {
                    Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("WhatsApp ($displayDigits) पर पूछें")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedPackForDialog = null }) { Text("बंद करें") }
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OwnerAccessScreen(
    uiState: SmartStudyUiState,
    onSetupOwnerPin: (String) -> Unit,
    onUnlockOwnerMode: (String) -> Unit,
    onLockOwnerMode: () -> Unit,
    onCreateCustomCode: (code: String, tPoints: Int, isGift: Boolean) -> Unit,
    onGenerateAdditionalCodes: (count: Int) -> Unit,
    onUpdateWhatsappNumber: (String) -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var pinInput by remember { mutableStateOf("") }
    var whatsappInput by remember(uiState.ownerWhatsappNumber) { mutableStateOf(uiState.ownerWhatsappNumber) }
    var customCodeInput by remember { mutableStateOf("") }
    var codeSearch by remember { mutableStateOf("") }
    var codeFilterTab by remember { mutableIntStateOf(0) } // 0=All, 1=Unused, 2=Used
    var visibleCount by remember { mutableIntStateOf(30) }
    val dateFormatter = remember { SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 980.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                eyebrow = "OWNER SPECIAL ACCESS",
                title = "ओनर अनलिमिटेड एक्सेस व सीक्रेट कोड मैनेजर",
                subtitle = "केवल ऐप ओनर के लिए सुरक्षित विशेष पैनल — असीमित T Points (∞), सभी रील्स/कोर्स अनलॉक और 180+ एक-बारी सीक्रेट कोड का पूर्ण प्रबंधन।",
                icon = Icons.Rounded.WorkspacePremium,
                trailingContent = {
                    SmartStudyStatPillChip(
                        label = if (uiState.isOwnerUnlimitedMode) "∞ Owner Active" else "Locked",
                        icon = if (uiState.isOwnerUnlimitedMode) Icons.Rounded.LockOpen else Icons.Rounded.Lock,
                        backgroundColor = if (uiState.isOwnerUnlimitedMode) WarmYellow else SkyBlueSoft,
                        contentColor = InkPrimary
                    )
                }
            )

            SmartStudyCalloutBanner(
                text = "खाता पृथक्करण नियम: सामान्य विद्यार्थी खाते मानक +1 T Point प्रति क्विज़ व सख़्त +20 T Points एक-बारी सीक्रेट कोड नियम पर चलते हैं। ओनर मोड केवल सत्यापित ओनर पिन से सक्रिय होता है जिसमें असीमित (∞) T Points मिलते हैं।",
                icon = Icons.Rounded.VerifiedUser,
                backgroundColor = SkyBlueSoft,
                borderColor = RoyalBlue.copy(alpha = 0.25f),
                contentColor = RoyalBlueDeep
            )

            if (!uiState.isOwnerUnlimitedMode) {
                SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.Key, contentDescription = null, tint = RoyalBlue)
                        Text(
                            text = if (uiState.ownerPinConfigured) {
                                "ओनर अनलिमिटेड मोड व सीक्रेट कोड मैनेजर अनलॉक करें"
                            } else {
                                "प्रथम बार अपना सुरक्षित ओनर पिन सेट करें (कम से कम 6 अक्षर)"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = RoyalBlueDeep
                        )
                    }
                    Text(
                        text = if (uiState.ownerPinConfigured) {
                            "सुरक्षा जाँच: केवल ऐप ओनर ही पिन दर्ज कर के असीमित T Points और Secret Code Manager पैनल देख सकते हैं।"
                        } else {
                            "कोई भी डिफ़ॉल्ट या खुला पासवर्ड कोड में नहीं रखा गया है। पहली बार कम से कम 6 अक्षरों/अंकों का अपना निजी पिन बनाएं।"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                    OutlinedTextField(
                        value = pinInput,
                        onValueChange = { pinInput = it },
                        label = { Text(if (uiState.ownerPinConfigured) "ओनर पिन दर्ज करें" else "नया ओनर पिन (6+ अक्षर/अंक)") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("owner_pin_input")
                    )
                    Button(
                        onClick = {
                            if (uiState.ownerPinConfigured) {
                                onUnlockOwnerMode(pinInput)
                            } else {
                                onSetupOwnerPin(pinInput)
                            }
                            pinInput = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("owner_pin_submit")
                    ) {
                        Icon(Icons.Rounded.LockOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (uiState.ownerPinConfigured) "Owner Special Access अनलॉक करें" else "पिन सहेजें व अनलॉक करें",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            } else {
                // Active Owner Unlimited Controls
                SmartStudySurfaceCard(
                    containerColor = SuccessGreenSoft.copy(alpha = 0.55f),
                    borderColor = SuccessGreen.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Owner Unlimited Access सक्रिय (∞ T Points)",
                                style = MaterialTheme.typography.titleLarge,
                                color = SuccessGreen,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "ओनर खाते में असीमित T Points हैं — सभी लॉक रील्स, प्रीमियम कोर्स, क्विज़ और टूल्स बिना किसी कटौती के खुले हैं।",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkPrimary
                            )
                        }
                        OutlinedButton(
                            onClick = onLockOwnerMode,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("owner_lock_button")
                        ) {
                            Icon(Icons.Rounded.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("लॉक करें")
                        }
                    }
                }

                // Local-Storage Safety Notice (Honest Transparency)
                SmartStudyCalloutBanner(
                    text = "डेटा संग्रहण सुरक्षा सूचना (Safety Note): सभी सीक्रेट कोड की स्थिति (Unused / Used, किसने व कब रिडीम किया) और नए बनाए गए कोड अभी इस डिवाइस पर स्थानीय रूप से (Local Device Storage) सहेजे जाते हैं, जब तक कोई क्लाउड बैकएंड कनेक्ट न किया जाए।",
                    icon = Icons.Rounded.Info,
                    backgroundColor = WarmYellowSoft,
                    borderColor = WarmYellow.copy(alpha = 0.65f),
                    contentColor = InkPrimary
                )

                // WhatsApp Support Number Config
                SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Text("WhatsApp सहायता नंबर कॉन्फ़िगरेशन", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                    Text(
                        "डिफ़ॉल्ट ओनर WhatsApp नंबर 916204684189 (6204684189 -> wa.me/916204684189) सेट है। चाहें तो आप देश कोड सहित नया नंबर अपडेट कर सकते हैं।",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = whatsappInput,
                            onValueChange = { whatsappInput = it.filter(Char::isDigit).take(15) },
                            label = { Text("WhatsApp नंबर (केवल अंक)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("owner_whatsapp_input")
                        )
                        Button(
                            onClick = { onUpdateWhatsappNumber(whatsappInput) },
                            colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen, contentColor = PureWhite),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .height(54.dp)
                                .testTag("owner_whatsapp_save")
                        ) {
                            Text("सहेजें")
                        }
                    }
                }

                // Generate Additional Secret Codes Card (Strictly +20 T Points, Single-Use)
                SmartStudySurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = PurplePrimary.copy(alpha = 0.35f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "नए सीक्रेट / चीप कोड बनाएँ (Generate Additional Codes)",
                            style = MaterialTheme.typography.titleMedium,
                            color = RoyalBlueDeep,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        SmartStudyStatPillChip(
                            label = "सटीक +${TPointShopCatalog.SECRET_CODE_T_POINTS} T Pts • 1x",
                            icon = Icons.Rounded.Redeem,
                            backgroundColor = PurpleSoft,
                            contentColor = PurpleDeep
                        )
                    }
                    Text(
                        text = "सख़्त नियम: हर नया कोड भी केवल +20 T Points (कम या ज़्यादा नहीं) देगा और केवल 1 बार इस्तेमाल होगा।",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                    OutlinedTextField(
                        value = customCodeInput,
                        onValueChange = { customCodeInput = it.uppercase() },
                        label = { Text("कस्टम कोड (वैकल्पिक — खाली छोड़ें तो SMART-XXXXXX बनेगा)") },
                        placeholder = { Text("उदा. SMART-FREE20") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("owner_custom_code_input")
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                onCreateCustomCode(
                                    customCodeInput,
                                    TPointShopCatalog.SECRET_CODE_T_POINTS,
                                    true
                                )
                                customCodeInput = ""
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("owner_mint_code_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("1 नया कोड बनाएँ (+20 T Pts)")
                        }
                        OutlinedButton(
                            onClick = { onGenerateAdditionalCodes(5) },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("owner_mint_5_codes_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("+5 नए कोड जनरेट करें")
                        }
                        OutlinedButton(
                            onClick = { onGenerateAdditionalCodes(10) },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("owner_mint_10_codes_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("+10 नए कोड जनरेट करें")
                        }
                    }
                }

                // Complete Secret Code Manager Panel (180 pre-generated + owner-generated codes)
                val allCodes = uiState.ownerCustomSecretCodes + TPointShopCatalog.builtInSecretCodes
                val isCodeUsed: (String) -> Boolean = { code ->
                    code in uiState.redeemedSecretCodes || code in uiState.redeemedSecretCodeRecords
                }
                val usedCount = allCodes.count { isCodeUsed(it.code) }
                val unusedCount = allCodes.size - usedCount

                val query = codeSearch.trim()
                val filteredCodes = allCodes.filter { entry ->
                    val record = uiState.redeemedSecretCodeRecords[entry.code]
                    val used = isCodeUsed(entry.code)
                    val matchesSearch = query.isBlank() ||
                        entry.code.contains(query, ignoreCase = true) ||
                        (record?.redeemedBy?.contains(query, ignoreCase = true) == true)
                    val matchesTab = when (codeFilterTab) {
                        1 -> !used
                        2 -> used
                        else -> true
                    }
                    matchesSearch && matchesTab
                }

                SmartStudySurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = RoyalBlue.copy(alpha = 0.28f)
                ) {
                    Text(
                        text = "सीक्रेट कोड मैनेजर (Secret Code Manager)",
                        style = MaterialTheme.typography.titleLarge,
                        color = RoyalBlueDeep,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "कुल ${allCodes.size} अद्वितीय कोड (${TPointShopCatalog.BUILT_IN_CODE_COUNT} प्री-जनरेटेड + ${uiState.ownerCustomSecretCodes.size} अतिरिक्त) • हर कोड = +20 T Points • 1 बार उपयोग",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SmartStudyStatPillChip(
                            label = "कुल: ${allCodes.size}",
                            icon = Icons.Rounded.Redeem,
                            backgroundColor = SkyBlueSoft,
                            contentColor = RoyalBlueDeep
                        )
                        SmartStudyStatPillChip(
                            label = "उपलब्ध (Unused): $unusedCount",
                            icon = Icons.Rounded.CheckCircle,
                            backgroundColor = SuccessGreenSoft,
                            contentColor = SuccessGreen
                        )
                        SmartStudyStatPillChip(
                            label = "उपयोग हुए (Used): $usedCount",
                            icon = Icons.Rounded.Lock,
                            backgroundColor = ErrorRedSoft,
                            contentColor = ErrorRed
                        )
                    }
                    OutlinedTextField(
                        value = codeSearch,
                        onValueChange = {
                            codeSearch = it
                            visibleCount = 30
                        },
                        label = { Text("कोड (SMART-...) या उपयोगकर्ता का नाम खोजें...") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("owner_code_search_input")
                    )
                    SmartStudySegmentedTabs(
                        tabs = listOf(
                            "सभी (${allCodes.size})",
                            "उपलब्ध / Unused ($unusedCount)",
                            "उपयोग हुए / Used ($usedCount)"
                        ),
                        selectedIndex = codeFilterTab,
                        onSelectTab = {
                            codeFilterTab = it
                            visibleCount = 30
                        },
                        testTagPrefix = "owner_vault_tab"
                    )
                    HorizontalDivider(color = DividerSubtle)
                    if (filteredCodes.isEmpty()) {
                        Text(
                            text = "इस फ़िल्टर या खोज के लिए कोई कोड नहीं मिला।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                    } else {
                        filteredCodes.take(visibleCount).forEach { entry ->
                            val isRedeemed = isCodeUsed(entry.code)
                            val record = uiState.redeemedSecretCodeRecords[entry.code]
                            Surface(
                                color = if (isRedeemed) ErrorRedSoft.copy(alpha = 0.45f) else SkyBlueSoft.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, CardBorderSubtle),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(
                                                text = entry.code,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = RoyalBlueDeep,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                            Surface(
                                                color = if (isRedeemed) ErrorRedSoft else SuccessGreenSoft,
                                                shape = RoundedCornerShape(50)
                                            ) {
                                                Text(
                                                    text = if (isRedeemed) "Used" else "Unused • +20 T Pts",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = if (isRedeemed) ErrorRed else SuccessGreen,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        if (isRedeemed) {
                                            val who = record?.redeemedBy ?: "स्थानीय विद्यार्थी (Legacy Record)"
                                            val whenText = record?.let { dateFormatter.format(Date(it.redeemedAtMillis)) }
                                                ?: "समय उपलब्ध नहीं"
                                            Text(
                                                text = "इस्तेमाल करने वाला: $who",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = ErrorRed,
                                                fontWeight = FontWeight.Medium
                                            )
                                            Text(
                                                text = "दिनांक व समय: $whenText",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = InkSecondary
                                            )
                                        } else {
                                            Text(
                                                text = "निःशुल्क उपहार / चीप कोड • सटीक +20 T Points • 1 बार उपयोग",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = SuccessGreen
                                            )
                                        }
                                    }
                                    if (!isRedeemed) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                            IconButton(
                                                onClick = {
                                                    clipboard.setText(AnnotatedString(entry.code))
                                                    onNotifyMessage("कोड ${entry.code} (+20 T Points) कॉपी हो गया!")
                                                },
                                                modifier = Modifier.testTag("copy_code_${entry.code}")
                                            ) {
                                                Icon(
                                                    Icons.Rounded.ContentCopy,
                                                    contentDescription = "Copy ${entry.code}",
                                                    tint = RoyalBlue
                                                )
                                            }
                                            IconButton(
                                                onClick = {
                                                    val shareMsg = "नमस्ते! आपके लिए Smart Study का निःशुल्क सीक्रेट कोड है: ${entry.code}\n\n" +
                                                        "इसे Smart Study ऐप के T Points Shop -> Secret Code बॉक्स में डालें और तुरंत +20 T Points पाएं। (केवल 1 बार उपयोग हेतु)"
                                                    openWhatsAppSupport(
                                                        context = context,
                                                        rawNumber = "",
                                                        message = shareMsg,
                                                        allowBlankForSharePicker = true,
                                                        onFallback = {
                                                            clipboard.setText(AnnotatedString(shareMsg))
                                                            onNotifyMessage("WhatsApp नहीं मिला — संदेश व कोड ${entry.code} क्लिपबोर्ड पर कॉपी हो गया!")
                                                        }
                                                    )
                                                },
                                                modifier = Modifier.testTag("whatsapp_share_code_${entry.code}")
                                            ) {
                                                Icon(
                                                    Icons.Rounded.Share,
                                                    contentDescription = "Share ${entry.code} via WhatsApp",
                                                    tint = WhatsAppGreen
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (filteredCodes.size > visibleCount) {
                        OutlinedButton(
                            onClick = { visibleCount += 30 },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("और कोड दिखाएँ (${filteredCodes.size - visibleCount} शेष)")
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

private fun openWhatsAppSupport(
    context: Context,
    rawNumber: String,
    message: String,
    allowBlankForSharePicker: Boolean = false,
    onFallback: () -> Unit
) {
    val cleanDigits = rawNumber.filter { it.isDigit() }
    val url = if (allowBlankForSharePicker && cleanDigits.isBlank()) {
        "https://wa.me/?text=${Uri.encode(message)}"
    } else {
        TPointShopCatalog.buildWhatsAppUrl(rawNumber = cleanDigits, message = message)
    }
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        onFallback()
    } catch (_: Exception) {
        onFallback()
    }
}
