package com.example.data.repository

import com.example.data.model.ApplicationFaqItem
import com.example.data.model.ApplicationGuideCategory
import com.example.data.model.ApplicationGuideItem

object ApplicationGuideCatalog {

    const val LAST_VERIFICATION_DATE = "2026-11-30"

    val guides: List<ApplicationGuideItem> = listOf(
        ApplicationGuideItem(
            id = "guide_nmms",
            category = ApplicationGuideCategory.NMMS_SCHOLARSHIP,
            titleEn = "NMMS Scholarship (National Means-cum-Merit Scholarship)",
            titleHi = "NMMS छात्रवृत्ति (राष्ट्रीय आय सह मेधा छात्रवृत्ति परीक्षा)",
            officialSourceLabel = "SCERT / State Portal & National Scholarship Portal (NSP)",
            officialWebsiteUrl = "https://scholarships.gov.in",
            lastVerifiedDate = LAST_VERIFICATION_DATE,
            isDatesTentative = true,
            introductionHi = "NMMS भारत सरकार के शिक्षा मंत्रालय की छात्रवृत्ति योजना है जिसका उद्देश्य आर्थिक रूप से कमजोर लेकिन मेधावी कक्षा 8 के विद्यार्थियों को कक्षा 9 से 12 तक पढ़ाई जारी रखने में सहायता प्रदान करना है। स्मार्ट स्टडी केवल चरणबद्ध मार्गदर्शन देता है—यह कभी आपकी ओर से फॉर्म सबमिट नहीं करता।",
            eligibilityHi = "1. विद्यार्थी किसी सरकारी, सरकारी सहायता प्राप्त या स्थानीय निकाय विद्यालय में कक्षा 8 में नियमित अध्ययनरत हो।\n2. कक्षा 7 की परीक्षा कम से कम निर्धारित न्यूनतम अंकों (सामान्य वर्ग ~55%, आरक्षित वर्ग 5% छूट — राज्य अधिसूचना देखें) से उत्तीर्ण की हो।\n3. माता-पिता/अभिभावक की वार्षिक आय केंद्र सरकार के निर्धारित मानक सीमा के भीतर हो (सटीक सीमा के लिए वर्तमान वर्ष का आधिकारिक ब्रोशर अवश्य देखें)।",
            applicationDatesHi = "स्थिति: संभावित (Tentative) — अधिकांश राज्यों (जैसे बिहार SCERT / UP) में परीक्षा आवेदन सितंबर–नवंबर के बीच तथा चयन के बाद NSP क्लेम अगस्त–अक्टूबर में खुलते हैं। वर्तमान सत्र की सटीक तिथियां अभी घोषित होने पर अपने राज्य के SCERT पोर्टल से सत्यापित करें।",
            requiredDocumentsChecklist = listOf(
                "कक्षा 7 का अंकपत्र (Marksheet)",
                "सक्षम अधिकारी द्वारा जारी पारिवारिक आय प्रमाणपत्र (Income Certificate)",
                "जाति / दिव्यांग प्रमाणपत्र (यदि लागू हो)",
                "आधार कार्ड एवं पासपोर्ट साइज फ़ोटो",
                "विद्यालय प्रधानाध्यापक (Headmaster) द्वारा सत्यापन",
                "बैंक खाता पासबुक (छात्र के नाम पर, आधार से लिंक्ड/DBT सक्रिय)"
            ),
            registrationProcessHi = listOf(
                "1. अपने राज्य के आधिकारिक SCERT / परीक्षा बोर्ड पोर्टल (या NSP क्लेम हेतु scholarships.gov.in) पर जाएँ।",
                "2. 'NMMS New Registration' चुनें और स्कूल UDISE कोड व जन्मतिथि सावधानी से भरें।",
                "3. जनरेट हुआ Application ID लिखकर सुरक्षित रखें (OTP कभी किसी अजनबी को न दें)।"
            ),
            stepByStepFormHi = listOf(
                "चरण 1: छात्र का नाम, माता-पिता का नाम और जन्मतिथि स्कूल रिकॉर्ड के अनुसार अक्षरशः भरें।",
                "चरण 2: कक्षा 7 के अंक, विद्यालय का नाम व पता, और पारिवारिक आय विवरण भरें।",
                "चरण 3: परीक्षा माध्यम (हिंदी/अंग्रेज़ी) और श्रेणी चुनकर Preview देखें।",
                "चरण 4: प्रधानाध्यापक (Headmaster) से फॉर्म अप्रूव करवाना न भूलें—क्योंकि कई राज्यों में स्कूल अप्रूवल अनिवार्य है।"
            ),
            documentUploadGuidanceHi = listOf(
                "फ़ोटो स्पष्ट पृष्ठभूमि में JPEG/JPG फॉर्मेट में तय KB सीमा के भीतर अपलोड करें।",
                "आय व जाति प्रमाणपत्र साफ़ स्कैन (PDF) हों—धुंधला कागज़ अस्वीकृत हो सकता है।",
                "बैंक खाता संख्या और IFSC कोड पासबुक से दो बार मिलाएं।"
            ),
            finalSubmissionGuidanceHi = listOf(
                "Final Submit दबाने से पहले 'Print Draft / Preview' में नाम, जन्मतिथि और स्कूल UDISE कोड जांचें।",
                "सबमिट के बाद Acknowledgement Receipt की PDF डाउनलोड कर प्रिंट संभालें।"
            ),
            applicationStatusInfoHi = "आधिकारिक वेबसाइट पर Application Number और जन्मतिथि डालकर 'Check Application Status / Admit Card' देखा जा सकता है। चयन के बाद कक्षा 9 में scholarships.gov.in (NSP) पर क्लेम और OTR सत्यापन आवश्यक होता है।",
            commonMistakesHi = listOf(
                "स्कूल रिकॉर्ड और आधार में नाम की स्पेलिंग अलग होना।",
                "स्कूल हेडमास्टर द्वारा ऑनलाइन Verification न करवाना।",
                "समय सीमा (Last Date) के अंतिम घंटे का इंतज़ार करना।"
            ),
            faqs = listOf(
                ApplicationFaqItem("क्या Smart Study मेरा NMMS फॉर्म भर देगा?", "नहीं। Smart Study केवल सरल हिंदी में मार्गदर्शन और दस्तावेज़ चेकलिस्ट देता है। आपको स्वयं या अभिभावक/विद्यालय की सहायता से आधिकारिक पोर्टल पर फॉर्म भरना होता है।"),
                ApplicationFaqItem("NMMS परीक्षा में क्या पूछा जाता है?", "दो पेपर होते हैं: MAT (मानसिक योग्यता एवं रीज़निंग) और SAT (विज्ञान, गणित और सामाजिक विज्ञान)। दोनों के अभ्यास के लिए NMMS Revision सेक्शन देखें।")
            )
        ),
        ApplicationGuideItem(
            id = "guide_bihar_pms",
            category = ApplicationGuideCategory.BIHAR_SCHOLARSHIPS,
            titleEn = "Bihar Post Matric & Chief Minister Scholarship Portals",
            titleHi = "बिहार पोस्ट मैट्रिक एवं मुख्यमंत्री छात्रवृत्ति पोर्टल मार्गदर्शन",
            officialSourceLabel = "PMS Online Bihar & Medhasoft (Bihar Govt)",
            officialWebsiteUrl = "https://pmsonline.bih.nic.in",
            lastVerifiedDate = LAST_VERIFICATION_DATE,
            isDatesTentative = true,
            introductionHi = "बिहार सरकार (शिक्षा विभाग) द्वारा अनुसूचित जाति/जनजाति/पिछड़ा/अति-पिछड़ा एवं मेधावी विद्यार्थियों के लिए Post Matric Scholarship (PMS Online) और मुख्यमंत्री मेधावृत्ति / बालक-बालिका प्रोत्साहन योजना (Medhasoft) संचालित की जाती हैं।",
            eligibilityHi = "1. आवेदक बिहार राज्य का स्थायी निवासी हो।\n2. मान्यता प्राप्त विद्यालय/महाविद्यालय में पात्र कक्षा (मैट्रिक बाद Post Matric या बोर्ड उत्तीर्ण प्रोत्साहन) में नामांकित हो।\n3. संबंधित योजना के अनुसार आय, श्रेणी व उत्तीर्ण प्रतिशत की शर्तें आधिकारिक पोर्टल नोटिस के अनुसार हों।",
            applicationDatesHi = "स्थिति: संभावित (Tentative) — प्रत्येक शैक्षणिक सत्र के लिए पोर्टल सूचना के अनुसार अलग-अलग तिथियां (सामान्यतः परीक्षा परिणाम या नामांकन के बाद) जारी होती हैं। वर्तमान सक्रिय सत्र की तिथि आधिकारिक वेबसाइट पर ही देखें।",
            requiredDocumentsChecklist = listOf(
                "आवासीय प्रमाणपत्र (Domicile / Residence Certificate)",
                "आय प्रमाणपत्र (Income Certificate) — नवीनतम",
                "जाति प्रमाणपत्र (Caste Certificate) यदि लागू हो",
                "बोनफ़ाइड सर्टिफ़िकेट (Bonafide Certificate) एवं शुल्क रसीद",
                "पिछली कक्षा का अंकपत्र व आधार कार्ड",
                "DBT/NPCI सीडेड सक्रिय बैंक खाता"
            ),
            registrationProcessHi = listOf(
                "1. आधिकारिक बिहार पोर्टल (pmsonline.bih.nic.in या medhasoft.bih.nic.in) खोलें।",
                "2. सही श्रेणी (SC/ST या BC/EBC या 10th/12th प्रोत्साहन) चुनकर Student Registration करें।",
                "3. आधार एवं बैंक खाता सत्यापन पूरा होने पर User ID व Password सुरक्षित रखें।"
            ),
            stepByStepFormHi = listOf(
                "चरण 1: पंजीकरण लॉगिन के बाद व्यक्तिगत विवरण और आवासीय पता भरें।",
                "चरण 2: संस्थान (College/School) और पाठ्यक्रम चुनकर शुल्क विवरण दर्ज करें।",
                "चरण 3: Bonafide व आय/जाति प्रमाणपत्र नंबर व जारी तिथि सावधानी से भरें।"
            ),
            documentUploadGuidanceHi = listOf(
                "सभी प्रमाणपत्र मूल (Original) स्कैन किए हुए PDF के रूप में तय साइज़ सीमा में अपलोड करें।",
                "संस्थान की मुहर एवं हस्ताक्षर वाला Bonafide ही मान्य होता है।"
            ),
            finalSubmissionGuidanceHi = listOf(
                "Finalise Application करने के बाद कोई सुधार कठिन होता है; इसलिए Preview ध्यान से पढ़ें।",
                "अंतिम रसीद डाउनलोड कर एक प्रति अपने पास रखें।"
            ),
            applicationStatusInfoHi = "पोर्टल पर 'Verify Your Application Status' में Application ID / Aadhaar Number (आधिकारिक साइट पर ही) से इंस्टिट्यूट, कमिटी और पेमेंट वेरिफिकेशन की स्थिति देखी जा सकती है।",
            commonMistakesHi = listOf(
                "बैंक खाता आधार/NPCI DBT से सीडेड न होना।",
                "एक वर्ष से अधिक पुराना आय प्रमाणपत्र लगा देना (पोर्टल के ताज़ा नियम देखें)।",
                "गलत लिंक या नकली WhatsApp फॉरवर्ड वेबसाइट खोलना।"
            ),
            faqs = listOf(
                ApplicationFaqItem("क्या PMS और Medhasoft दोनों के लिंक अलग हैं?", "हाँ, Post Matric के लिए pmsonline.bih.nic.in और मैट्रिक/इंटर प्रोत्साहन व अन्य स्कूली योजनाओं के लिए medhasoft.bih.nic.in आधिकारिक बिहार पोर्टल हैं।"),
                ApplicationFaqItem("तारीख कन्फर्म न होने पर क्या करें?", "आवेदन विंडो खुलने से पहले ऊपर 'Tentative' माना जाता है; सभी दस्तावेज़ पहले से बनवाकर तैयार रखें।")
            )
        ),
        ApplicationGuideItem(
            id = "guide_nsp_national",
            category = ApplicationGuideCategory.NATIONAL_SCHOLARSHIPS,
            titleEn = "National Scholarship Portal (NSP) & OTR System",
            titleHi = "राष्ट्रीय छात्रवृत्ति पोर्टल (NSP) एवं OTR पंजीकरण गाइड",
            officialSourceLabel = "National Scholarship Portal (Govt. of India)",
            officialWebsiteUrl = "https://scholarships.gov.in",
            lastVerifiedDate = LAST_VERIFICATION_DATE,
            isDatesTentative = true,
            introductionHi = "National Scholarship Portal (NSP) भारत सरकार का एकीकृत पोर्टल है जहाँ केंद्रीय योजनाओं (जैसे Pre-Matric, Post-Matric, NMMS Claim, CSSS, Minorities/Divyangjan छात्रवृत्तियाँ) के आवेदन किए जाते हैं। इसमें अब OTR (One Time Registration) प्रक्रिया लागू है।",
            eligibilityHi = "हर योजना (Scheme) की पात्रता अलग होती है—जैसे कक्षा, न्यूनतम अंक प्रतिशत, और पारिवारिक आय सीमा। NSP पोर्टल के 'Schemes / Guidelines' सेक्शन में अपनी योजना की आधिकारिक PDF अवश्य पढ़ें।",
            applicationDatesHi = "स्थिति: संभावित (Tentative) — आमतौर पर NSP शैक्षणिक वर्ष की आवेदन विंडो जुलाई–नवंबर के आसपास खुलती है। प्रत्येक योजना की वास्तविक अंतिम तिथि अलग हो सकती है—आधिकारिक पोर्टल पर ही जांचें।",
            requiredDocumentsChecklist = listOf(
                "OTR (One Time Registration) नंबर",
                "आधार कार्ड (Face Auth ऐप से सत्यापन यदि लागू हो)",
                "संस्थान द्वारा सत्यापित Bonafide (यदि आवश्यक हो)",
                "पिछली परीक्षा की अंकतालिका",
                "आवश्यकतानुसार आय, जाति एवं दिव्यांग प्रमाणपत्र",
                "बैंक खाता (आधार सीडेड DBT हेतु)"
            ),
            registrationProcessHi = listOf(
                "1. scholarships.gov.in पर 'Students -> Apply for Scholarship / OTR' खोलें।",
                "2. आधार आधारित e-KYC प्रक्रिया के माध्यम से 14 अंकों का OTR प्राप्त करें (यह बार-बार पंजीकरण से बचाता है)।",
                "3. OTR से लॉगिन कर अपनी पात्र योजना चुनें।"
            ),
            stepByStepFormHi = listOf(
                "चरण 1: OTR से लॉगिन करके शैक्षणिक विवरण, वर्तमान कक्षा व संस्थान चुनें।",
                "चरण 2: पात्रता के अनुसार उपलब्ध योजनाओं (Schemes) की सूची में से सही योजना चुनें।",
                "चरण 3: आवश्यक दस्तावेज़ अपलोड करें और 'Final Submit' करें।"
            ),
            documentUploadGuidanceHi = listOf(
                "NSP पर सामान्यतः एक तय राशि से कम की छात्रवृत्तियों के लिए दस्तावेज़ अपलोड सीमा अलग होती है—पोर्टल पर लाल रंग के अनिवार्य चिह्न (*) देखें।",
                "संस्थान का AISHE / DISE कोड सही चुनें।"
            ),
            finalSubmissionGuidanceHi = listOf(
                "Final Submit के बाद अपने स्कूल/कॉलेज के Nodal Officer से ऑनलाइन Institute Verification करवाना अनिवार्य है।",
                "बिना Institute Verification के आवेदन आगे नहीं बढ़ता।"
            ),
            applicationStatusInfoHi = "NSP पर OTR व पासवर्ड से लॉगिन कर 'Track Status' में Institute Verification, District/State Verification और PFMS पेमेंट स्थिति देखी जाती है।",
            commonMistakesHi = listOf(
                "गलत राज्य या गलत स्कूल/कॉलेज चुन लेना।",
                "फ़ोन पर अनजान एजेंट को OTR या पासवर्ड दे देना।",
                "Renewal छात्रों द्वारा Fresh आवेदन कर देना (Renewal छात्र केवल Renewal विकल्प चुनें)।"
            ),
            faqs = listOf(
                ApplicationFaqItem("OTR क्या है?", "One Time Registration एक स्थायी नंबर है जिसे एक बार आधार सत्यापन के बाद हर साल छात्रवृत्ति आवेदन व नवीनीकरण के लिए उपयोग किया जाता है।"),
                ApplicationFaqItem("क्या पिछले साल के छात्र को दोबारा Fresh भरना होगा?", "नहीं, यदि आप उसी योजना को जारी रख रहे हैं तो 'Renewal' आवेदन चुनें।")
            )
        ),
        ApplicationGuideItem(
            id = "guide_jnvst_competitive",
            category = ApplicationGuideCategory.COMPETITIVE_EXAMS,
            titleEn = "JNVST (Navodaya Vidyalaya) & AISSEE (Sainik School)",
            titleHi = "जवाहर नवोदय विद्यालय (JNVST) एवं सैनिक स्कूल (AISSEE) प्रवेश परीक्षा गाइड",
            officialSourceLabel = "Navodaya Vidyalaya Samiti (NVS) / NTA",
            officialWebsiteUrl = "https://navodaya.gov.in",
            lastVerifiedDate = LAST_VERIFICATION_DATE,
            isDatesTentative = true,
            introductionHi = "जवाहर नवोदय विद्यालय चयन परीक्षा (कक्षा 6, 9 व 11) तथा अखिल भारतीय सैनिक स्कूल प्रवेश परीक्षा (AISSEE कक्षा 6 व 9) प्रमुख आवासीय विद्यालय प्रवेश परीक्षाएँ हैं।",
            eligibilityHi = "आयु सीमा (Date of Birth Range), जिले में निवास/अध्ययन की शर्तें और पिछली कक्षा की उत्तीर्ण स्थिति प्रत्येक वर्ष के आधिकारिक Prospectus में प्रकाशित होती हैं। अनदेखी में अनुमान न लगाएं।",
            applicationDatesHi = "स्थिति: संभावित (Tentative) — NVS आवेदन प्रायः जुलाई–सितंबर तथा परीक्षा दो चरणों (शीतकालीन/ग्रीष्मकालीन) में होती है; AISSEE NTA द्वारा लगभग अक्टूबर–दिसंबर विंडो में घोषित होता है। वास्तविक तिथि हमेशा navodaya.gov.in व exams.nta.ac.in पर देखें।",
            requiredDocumentsChecklist = listOf(
                "अभ्यर्थी का पासपोर्ट फ़ोटो और हस्ताक्षर (तय आकार में)",
                "अभिभावक के हस्ताक्षर",
                "प्रधानाध्यापक द्वारा प्रमाणित Study Certificate (NVS प्रारूप)",
                "जन्म प्रमाणपत्र एवं आवासीय प्रमाणपत्र",
                "श्रेणी प्रमाणपत्र (SC/ST/OBC-NCL/Divyang यदि लागू)"
            ),
            registrationProcessHi = listOf(
                "1. NVS के लिए navodaya.gov.in या cbseitms.rcil.gov.in/nvs तथा सैनिक स्कूल के लिए exams.nta.ac.in पर जाएं।",
                "2. आधिकारिक Prospectus PDF डाउनलोड कर आयु सीमा मिलाएं।",
                "3. ऑनलाइन पंजीकरण कर Application नंबर नोट करें।"
            ),
            stepByStepFormHi = listOf(
                "चरण 1: राज्य, जिला, ब्लॉक और विद्यालय की ग्रामीण/शहरी श्रेणी सही चुनें।",
                "चरण 2: माता-पिता व छात्र का विवरण और परीक्षा माध्यम भाषा चुनें।",
                "चरण 3: Study Certificate पर प्रधानाध्यापक के हस्ताक्षर करवाकर अपलोड करें।"
            ),
            documentUploadGuidanceHi = listOf(
                "NVS Study Certificate पर फ़ोटो और हस्ताक्षर दोनों स्पष्ट दिखने चाहिए।",
                "अभ्यर्थी व अभिभावक के हस्ताक्षर अलग-अलग बॉक्स में सही अपलोड करें।"
            ),
            finalSubmissionGuidanceHi = listOf(
                "प्रिंटआउट संभालकर रखें क्योंकि प्रवेश पत्र (Admit Card) डाउनलोड करने में Application Number लगता है।",
                "Correction Window खुलने पर ही त्रुटि सुधारी जा सकती है।"
            ),
            applicationStatusInfoHi = "आधिकारिक परीक्षा पोर्टल पर Application Number और जन्मतिथि से Application Status, Correction Window और Admit Card देखा जाता है।",
            commonMistakesHi = listOf("ग्रामीण (Rural) बनाम शहरी (Urban) विद्यालय कोटा गलत भर देना—कक्षा 3, 4, 5 के विद्यालय की वास्तविक स्थिति देखें।"),
            faqs = listOf(
                ApplicationFaqItem("क्या एक छात्र दो बार कक्षा 6 JNVST दे सकता है?", "नहीं, आधिकारिक NVS नियमों के अनुसार कक्षा 6 चयन परीक्षा में केवल एक अवसर की अनुमति होती है।"),
                ApplicationFaqItem("सैनिक स्कूल परीक्षा कौन कराता है?", "अखिल भारतीय सैनिक स्कूल प्रवेश परीक्षा (AISSEE) सामान्यतः NTA (National Testing Agency) द्वारा आयोजित की जाती है।")
            )
        ),
        ApplicationGuideItem(
            id = "guide_school_admissions",
            category = ApplicationGuideCategory.SCHOOL_ADMISSIONS,
            titleEn = "KVS Admission & State Board (OFSS Bihar Class 11) Guide",
            titleHi = "केंद्रीय विद्यालय (KVS) एवं बिहार बोर्ड (OFSS कक्षा 11) विद्यालय प्रवेश गाइड",
            officialSourceLabel = "Kendriya Vidyalaya Sangathan & BSEB OFSS",
            officialWebsiteUrl = "https://kvsangathan.nic.in",
            lastVerifiedDate = LAST_VERIFICATION_DATE,
            isDatesTentative = true,
            introductionHi = "विद्यालय प्रवेश प्रणाली जैसे KVS ऑनलाइन बालवाटिका/कक्षा 1 प्रवेश तथा बिहार बोर्ड की OFSS (Online Facilitation System for Students) कक्षा 11 प्रवेश प्रक्रिया पूर्णतः पारदर्शी ऑनलाइन पोर्टल द्वारा संचालित होती है।",
            eligibilityHi = "KVS कक्षा 1 के लिए आयु मानदंड (आमतौर पर 31 मार्च तक 6 वर्ष) तथा OFSS कक्षा 11 के लिए किसी मान्यता प्राप्त बोर्ड से कक्षा 10 उत्तीर्ण होना आवश्यक है।",
            applicationDatesHi = "स्थिति: संभावित (Tentative) — KVS आवेदन प्रायः मार्च–अप्रैल में तथा OFSS कक्षा 11 प्रवेश बोर्ड 10वीं परिणाम के तुरंत बाद शुरू होते हैं। सटीक तिथियां kvsangathan.nic.in या ofssbihar.net पर सत्यापित करें।",
            requiredDocumentsChecklist = listOf(
                "जन्म प्रमाणपत्र (KVS हेतु) या 10वीं अंकपत्र/रोल कोड (OFSS हेतु)",
                "आवासीय पते का प्रमाण",
                "पासपोर्ट साइज फ़ोटो",
                "जाति / EWS / BPL प्रमाणपत्र (यदि लागू)",
                "स्थानांतरण प्रमाणपत्र (TC / SLC) प्रवेश के समय"
            ),
            registrationProcessHi = listOf(
                "1. संबंधित आधिकारिक प्रवेश पोर्टल खोलें और 'New Registration / Common Application Form' चुनें।",
                "2. माता-पिता के सक्रिय मोबाइल नंबर/ईमेल से पंजीकरण करें (केवल अभिभावक के सामने)।"
            ),
            stepByStepFormHi = listOf(
                "चरण 1: छात्र का विवरण, पिछली परीक्षा रोल नंबर/अंक भरें।",
                "चरण 2: कम से कम 10 से 20 पसंद के विद्यालय (OFSS) या प्राथमिकता श्रेणी (KVS) सावधानी से चुनें।",
                "चरण 3: स्कूल/संकाय (Science / Arts / Commerce) की प्राथमिकता क्रम में लगाएं।"
            ),
            documentUploadGuidanceHi = listOf(
                "सही आकार में रंगीन पासपोर्ट फ़ोटो अपलोड करें (सेल्फ़ी नहीं)।",
                "प्रवेश मेरिट सूची आने पर मूल TC (Transfer Certificate) विद्यालय में जमा करना होता है।"
            ),
            finalSubmissionGuidanceHi = listOf(
                "पसंद किए गए विद्यालयों की सूची को लॉक करने से पहले अच्छी तरह जांच लें।",
                "Common Application Form (CAF) की प्रति सुरक्षित रखें।"
            ),
            applicationStatusInfoHi = "लॉगिन करके Merit List / Intimation Letter डाउनलोड किया जाता है। यदि पहली पसंद का कॉलेज नहीं मिला तो 'Slide Up' विकल्प के नियम पढ़ें।",
            commonMistakesHi = listOf("केवल 1 या 2 उच्च कट-ऑफ वाले कॉलेज चुनना, जिससे मेरिट लिस्ट में नाम नहीं आता।"),
            faqs = listOf(
                ApplicationFaqItem("OFSS में कितने विकल्प चुनने चाहिए?", "कट-ऑफ के जोखिम से बचने के लिए अपनी पसंद के अनुसार पर्याप्त संख्या में (सामान्यतः 10+) विद्यालयों का क्रम सावधानी से भरें।"),
                ApplicationFaqItem("क्या अभिभावक की मदद लेना ज़रूरी है?", "हाँ, स्कूल प्रवेश आवेदन हमेशा माता-पिता या अभिभावक की उपस्थिति में भरें।")
            )
        ),
        ApplicationGuideItem(
            id = "guide_other_apaar_digilocker",
            category = ApplicationGuideCategory.OTHER_EDUCATION,
            titleEn = "APAAR ID (One Nation One Student ID) & DigiLocker Academic",
            titleHi = "APAAR ID (एक राष्ट्र एक विद्यार्थी पहचान) एवं DigiLocker शैक्षणिक गाइड",
            officialSourceLabel = "Ministry of Education / Academic Bank of Credits & DigiLocker",
            officialWebsiteUrl = "https://apaar.education.gov.in",
            lastVerifiedDate = LAST_VERIFICATION_DATE,
            isDatesTentative = false,
            introductionHi = "APAAR (Automated Permanent Academic Account Registry) एक 12-अंकीय डिजिटल शैक्षणिक पहचान संख्या है जो आपके अंकपत्र, प्रमाणपत्र और छात्रवृत्ति रिकॉर्ड को DigiLocker के माध्यम से सुरक्षित रूप से जोड़ती है।",
            eligibilityHi = "भारत के स्कूल एवं कॉलेज विद्यार्थी (नाबालिग विद्यार्थियों के लिए माता-पिता/अभिभावक की लिखित सहमति (Consent) तथा विद्यालय द्वारा UDISE+ सत्यापन आवश्यक है)।",
            applicationDatesHi = "स्थिति: सतत प्रक्रिया (Ongoing) — विद्यालय और उच्च शिक्षण संस्थान सत्र भर अभिभावक सहमति के साथ APAAR ID निर्माण प्रक्रिया चलाते हैं।",
            requiredDocumentsChecklist = listOf(
                "विद्यालय नामांकन एवं UDISE+ / PEN विवरण",
                "अभिभावक सहमति पत्र (नाबालिग छात्र हेतु अनिवार्य)",
                "आधार विवरण (नाम व जन्मतिथि विद्यालय रिकॉर्ड से मेल खाती हो)"
            ),
            registrationProcessHi = listOf(
                "1. स्कूल विद्यार्थियों का APAAR मुख्यतः विद्यालय के माध्यम से अभिभावक की सहमति लेकर बनाया जाता है।",
                "2. कॉलेज छात्र digilocker.gov.in या abc.gov.in के माध्यम से अपनी ABC/APAAR ID बना सकते हैं।"
            ),
            stepByStepFormHi = listOf(
                "चरण 1: अपने विद्यालय से जांचें कि UDISE+ में आपका नाम और जन्मतिथि सही है या नहीं।",
                "चरण 2: माता-पिता द्वारा सहमति पत्र (Consent Form) पर हस्ताक्षर करवाएं।",
                "चरण 3: बन जाने के बाद DigiLocker के 'Issued Documents' में अपनी APAAR ID देखें।"
            ),
            documentUploadGuidanceHi = listOf(
                "कभी भी किसी अजनबी वेबसाइट पर अपना आधार या OTP न दें — केवल स्कूल प्रशासन या digilocker.gov.in का प्रयोग करें।"
            ),
            finalSubmissionGuidanceHi = listOf(
                "अपनी 12-अंकीय APAAR ID नंबर सुरक्षित नोट करें — भविष्य की परीक्षाओं व छात्रवृत्तियों में यह उपयोगी है।"
            ),
            applicationStatusInfoHi = "स्कूल पोर्टल या digilocker.gov.in में लॉगिन कर Issued Documents में APAAR ID की सक्रिय स्थिति देखी जा सकती है।",
            commonMistakesHi = listOf("स्कूल रजिस्टर और आधार कार्ड में जन्मतिथि अलग होने पर बिना सुधारे आवेदन करना, जिससे सत्यापन रुक जाता है।"),
            faqs = listOf(
                ApplicationFaqItem("क्या नाबालिग छात्र बिना माता-पिता की सहमति के APAAR बना सकते हैं?", "नहीं, विद्यालय स्तर पर नाबालिग छात्रों के लिए माता-पिता/अभिभावक की सहमति अनिवार्य है।"),
                ApplicationFaqItem("DigiLocker क्या सुरक्षित है?", "हाँ, DigiLocker भारत सरकार के MeitY द्वारा संचालित आधिकारिक डिजिटल लॉकर सेवा है।")
            )
        )
    )

    fun filterGuides(category: ApplicationGuideCategory?, query: String): List<ApplicationGuideItem> {
        val q = query.trim()
        return guides.filter { g ->
            val catMatch = category == null || g.category == category
            val qMatch = q.isBlank() ||
                g.titleHi.contains(q, ignoreCase = true) ||
                g.titleEn.contains(q, ignoreCase = true) ||
                g.introductionHi.contains(q, ignoreCase = true) ||
                g.officialSourceLabel.contains(q, ignoreCase = true)
            catMatch && qMatch
        }
    }
}
