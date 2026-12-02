package com.example.data.repository

import com.example.data.model.AppLanguage
import com.example.data.model.EducationLevel
import com.example.data.model.FormStepGuideItem
import com.example.data.model.LearningLevel
import com.example.data.model.McqQuestion
import com.example.data.model.NmmsPaperSection
import com.example.data.model.NmmsTaggedQuestion
import com.example.data.model.RoutineBlock
import com.example.data.model.RoutineBuilderInput
import com.example.data.model.ScholarshipOpportunity
import com.example.data.model.SyllabusChapter
import com.example.data.model.TodaySlide

data class NmmsRevisionSummary(
    val id: String,
    val paperSection: NmmsPaperSection,
    val titleEn: String,
    val titleHi: String,
    val keyPointsEn: List<String>,
    val keyPointsHi: List<String>
)

object AdvanceLearningCatalog {

    val nmmsBiharFormSteps: List<FormStepGuideItem> = listOf(
        FormStepGuideItem(
            stepNumber = 1,
            titleEn = "Keep Your Documents Ready Slowly",
            titleHi = "पहले आराम से सभी जरूरी दस्तावेज तैयार रखें",
            explanationEn = "Before opening the form portal, place all original papers beside you so you never feel rushed mid-form.",
            explanationHi = "ऑनलाइन फॉर्म खोलने से पहले सभी मूल कागज़ात अपने पास रख लें ताकि बीच में घबराहट न हो।",
            fieldChecklist = listOf(
                "Class 7 final marksheet / progress report",
                "Student Aadhaar Card (name & DOB must match school register)",
                "Family Income Certificate (issued by Circle Officer / Block Office)",
                "Caste / EWS / Disability Certificate (only if applicable)",
                "Aadhaar-seeded Student Bank Account Passbook & IFSC Code",
                "Recent passport-size colour photo & clean signature on white paper"
            ),
            safetyTip = "Privacy Reminder: Never share Aadhaar PDF, bank PIN, OTP, or passwords inside any chat box."
        ),
        FormStepGuideItem(
            stepNumber = 2,
            titleEn = "Verify the Official Portal & Notification",
            titleHi = "केवल आधिकारिक सरकारी वेबसाइट ही खोलें",
            explanationEn = "Always confirm the web address ends with .gov.in or .nic.in (such as scert.bihar.gov.in). Read the active year's circular first.",
            explanationHi = "हमेशा जाँच लें कि वेबसाइट के अंत में .gov.in या .nic.in हो (जैसे scert.bihar.gov.in)। पहले उस वर्ष की आधिकारिक सूचना ध्यान से पढ़ें।",
            fieldChecklist = listOf(
                "Check SCERT Bihar official portal: scert.bihar.gov.in",
                "Read the official last date and school head verification instructions",
                "Ask your school teacher / Headmaster if your school code is already registered"
            ),
            safetyTip = "Smart Study never asks for OTPs and never submits forms automatically—you apply safely on the official site."
        ),
        FormStepGuideItem(
            stepNumber = 3,
            titleEn = "Student Registration & Name Spelling Check",
            titleHi = "रजिस्ट्रेशन और नाम-जन्मतिथि की सही जांच",
            explanationEn = "Enter your exact name, father's/mother's name, and date of birth matching your school admission register and Class 7 marksheet.",
            explanationHi = "अपना नाम, माता-पिता का नाम और जन्मतिथि बिल्कुल स्कूल के रजिस्टर और कक्षा 7 की अंकतालिका के अनुसार भरें।",
            fieldChecklist = listOf(
                "Avoid nicknames or extra spaces in First/Middle/Last Name",
                "Use an active parent/family mobile number for official registration SMS",
                "Note down your Application / Registration ID in a physical notebook"
            ),
            safetyTip = "Keep your portal password written safely in your personal study diary, never in public chats."
        ),
        FormStepGuideItem(
            stepNumber = 4,
            titleEn = "School, Family Income & Category Details",
            titleHi = "स्कूल विवरण, आय और श्रेणी सही चुनें",
            explanationEn = "Select your District, Block, UDISE / School Code carefully. Enter your annual family income and certificate number accurately.",
            explanationHi = "अपना जिला, प्रखंड और स्कूल का नाम/UDISE कोड ध्यान से चुनें। आय प्रमाण पत्र की संख्या और वार्षिक आय सही भरें।",
            fieldChecklist = listOf(
                "Verify School Type (Government / Government-Aided / Local Body)",
                "Enter Income Certificate number & issue date exactly as printed",
                "Double-check IFSC code and Bank Account Number digit-by-digit"
            ),
            safetyTip = "If unsure about School Code or Medium of Exam (Hindi/English), confirm calmly with your class teacher."
        ),
        FormStepGuideItem(
            stepNumber = 5,
            titleEn = "Clean Photo & Certificate Upload",
            titleHi = "साफ फोटो और दस्तावेज अपलोड करें",
            explanationEn = "Scan or photograph documents in bright daylight with all 4 corners visible. Follow the file format (JPG/PDF) and KB size limit shown on the portal.",
            explanationHi = "दिन के उजाले में साफ फोटो खींचें ताकि अक्षर धुंधले न हों। वेबसाइट पर बताई गई फाइल साइज (KB) सीमा का ध्यान रखें।",
            fieldChecklist = listOf(
                "Passport photo has plain light background and clear face",
                "Signature is in dark blue/black ink on plain white paper",
                "All uploaded certificate numbers match the uploaded image"
            ),
            safetyTip = "Do not upload blurred photos—take a second to zoom in and verify readability."
        ),
        FormStepGuideItem(
            stepNumber = 6,
            titleEn = "Calm Final Preview, Submit & School Approval",
            titleHi = "अंतिम जांच, सबमिट और स्कूल सत्यापन",
            explanationEn = "Read every line on the Preview page slowly. Submit on the official portal yourself, download/print the confirmation PDF, and submit a copy to your Headmaster if required by SCERT rules.",
            explanationHi = "सबमिट करने से पहले Preview पेज की हर लाइन आराम से पढ़ें। खुद सबमिट करके रसीद (PDF) डाउनलोड करें और जरूरत होने पर स्कूल प्रधानाध्यापक को प्रति दें।",
            fieldChecklist = listOf(
                "Review name, category, exam medium, and exam centre preference",
                "Save printed acknowledgement & note admit card window",
                "Return to Smart Study and tap 'Mark Form Completed' to pause reminders!"
            ),
            safetyTip = "Congratulations! Remember: Smart Study only guides you—official submission happens only when YOU submit on the official portal."
        )
    )

    fun genericScholarshipSteps(portalUrl: String, examLabel: String): List<FormStepGuideItem> = listOf(
        FormStepGuideItem(
            stepNumber = 1,
            titleEn = "Collect Core Documents for $examLabel",
            titleHi = "$examLabel के लिए जरूरी कागज़ात इकट्ठा करें",
            explanationEn = "Prepare Aadhaar, previous marksheet, income/category certificate, bonafide letter, and Aadhaar-linked bank passbook before starting.",
            explanationHi = "शुरू करने से पहले आधार, पिछली कक्षा की अंकतालिका, आय/जाति प्रमाण पत्र, बोनाफाइड और बैंक पासबुक तैयार रखें।",
            fieldChecklist = listOf(
                "Recent marksheet / roll code & roll number",
                "Aadhaar Card & active mobile number",
                "Bank passbook (student's own Aadhaar-seeded account preferred)"
            ),
            safetyTip = "Never type passwords, OTPs, or private bank details in chat."
        ),
        FormStepGuideItem(
            stepNumber = 2,
            titleEn = "Open Official Portal & Read Guidelines",
            titleHi = "आधिकारिक पोर्टल खोलकर निर्देश पढ़ें",
            explanationEn = "Visit the official government website ($portalUrl), check eligibility for your class & state, and verify active dates.",
            explanationHi = "आधिकारिक सरकारी वेबसाइट ($portalUrl) पर जाकर अपनी कक्षा और राज्य की पात्रता व अंतिम तिथि जाँचें।",
            fieldChecklist = listOf(
                "Confirm the website uses https:// and .gov.in / .nic.in",
                "Check registration deadline and correction window"
            ),
            safetyTip = "Smart Study never submits official forms for you—always submit personally on $portalUrl."
        ),
        FormStepGuideItem(
            stepNumber = 3,
            titleEn = "Fill Personal, Academic & Bank Details Carefully",
            titleHi = "व्यक्तिगत, शैक्षणिक और बैंक विवरण ध्यान से भरें",
            explanationEn = "Match every letter of your name, roll number, and IFSC code with your original certificates.",
            explanationHi = "नाम का हर अक्षर, रोल नंबर और IFSC कोड अपने मूल कागज़ात से मिलाकर भरें।",
            fieldChecklist = listOf(
                "Double-check Roll Code / Roll Number & Total Marks",
                "Verify Bank IFSC & Account Number twice"
            ),
            safetyTip = "Take your time—most portals offer 'Save as Draft' before final lock."
        ),
        FormStepGuideItem(
            stepNumber = 4,
            titleEn = "Preview, Self-Submit & Save Receipt",
            titleHi = "प्रीव्यू जांचें, सबमिट करें और रसीद संभालें",
            explanationEn = "Review the preview carefully, submit on the official portal, save the acknowledgement PDF, and mark completed here.",
            explanationHi = "पूरा फॉर्म दोबारा जांचकर आधिकारिक पोर्टल पर सबमिट करें, रसीद सुरक्षित रखें और यहाँ 'Completed' चिन्हित करें।",
            fieldChecklist = listOf(
                "Download acknowledgement PDF after submission",
                "Keep track of verification status on the official portal"
            ),
            safetyTip = "Never share your application login password or OTP with anyone."
        )
    )

    val scholarshipOpportunities: List<ScholarshipOpportunity> = listOf(
        ScholarshipOpportunity(
            id = "sch_bihar_nmms_8",
            titleEn = "Bihar NMMS Scholarship Exam (SCERT Bihar)",
            titleHi = "बिहार NMMS छात्रवृत्ति परीक्षा (कक्षा 8)",
            states = listOf("Bihar"),
            applicableLevels = listOf(EducationLevel.CLASS_8, EducationLevel.CLASS_7),
            streamOrCategory = "Govt / Aided School Merit-cum-Means",
            expectedWindowEn = "Expected Cycle: Notification usually Aug–Oct • Exam typically Nov–Jan (6–12 mo advance prep window)",
            expectedWindowHi = "संभावित समय: अधिसूचना प्रायः अगस्त–अक्टूबर • परीक्षा नवंबर–जनवरी (तारीख अभी आधिकारिक रूप से अंतिम नहीं)",
            isConfirmedDate = false,
            statusBadge = "Tentative / Expected (date not yet finalized)",
            isNewLaunchAlert = true,
            eligibilityEn = "Class 8 students in Govt / Govt-aided / local body schools in Bihar with ≥55% in Class 7 (5% relaxation for SC/ST) and parental income within official limit.",
            eligibilityHi = "बिहार के सरकारी / सहायता प्राप्त स्कूलों में कक्षा 8 के विद्यार्थी (कक्षा 7 में न्यूनतम 55%, SC/ST हेतु 5% छूट) व निर्धारित पारिवारिक आय सीमा।",
            requiredDocuments = listOf(
                "Aadhaar Card & Passport Photo",
                "Class 7 Marksheet",
                "Family Income Certificate (CO/Block level)",
                "Caste / Disability Certificate (if applicable)",
                "School Bonafide & Bank Passbook (Aadhaar-seeded)"
            ),
            officialPortalUrl = "https://scert.bihar.gov.in",
            advanceGuidanceEn = "Advance Tip (6–12 months ahead): Because Income & Caste certificates can take 2–3 weeks at the Block/RTPS office, prepare them early and practice MAT + SAT in Class 7–8.",
            advanceGuidanceHi = "अग्रिम सुझाव (6–12 माह पहले): आय और जाति प्रमाण पत्र बनने में 2–3 सप्ताह लग सकते हैं, इसलिए इन्हें समय से तैयार रखें और MAT + SAT का अभ्यास शुरू कर दें।",
            formSteps = nmmsBiharFormSteps
        ),
        ScholarshipOpportunity(
            id = "sch_bihar_matric_10",
            titleEn = "Bihar Mukhyamantri Balak / Balika Protsahan Yojana (Class 10)",
            titleHi = "बिहार मुख्यमंत्री बालक / बालिका प्रोत्साहन योजना (मैट्रिक प्रथम श्रेणी)",
            states = listOf("Bihar"),
            applicableLevels = listOf(EducationLevel.CLASS_10, EducationLevel.CLASS_9),
            streamOrCategory = "BSEB Class 10 1st Division Encouragement",
            expectedWindowEn = "Expected Cycle: Usually opens Apr–Jul after BSEB Matric results",
            expectedWindowHi = "संभावित समय: बिहार बोर्ड कक्षा 10 परिणाम के बाद अप्रैल–जुलाई (तारीख अभी घोषित नहीं)",
            isConfirmedDate = false,
            statusBadge = "Tentative / Expected (date not yet finalized)",
            isNewLaunchAlert = false,
            eligibilityEn = "Students passing BSEB Class 10 Board Exam with 1st Division (and eligible 2nd Division SC/ST categories per Bihar Education Dept rules).",
            eligibilityHi = "बिहार बोर्ड (BSEB) कक्षा 10 प्रथम श्रेणी (तथा नियमानुसार पात्र द्वितीय श्रेणी SC/ST) से उत्तीर्ण विद्यार्थी।",
            requiredDocuments = listOf(
                "BSEB Class 10 Registration Number & Marksheet",
                "Student Aadhaar Card",
                "Aadhaar-seeded Bank Account Passbook",
                "Income / Category details & Active Mobile Number"
            ),
            officialPortalUrl = "https://medhasoft.bih.nic.in",
            advanceGuidanceEn = "Advance Tip: Ensure your Bank Account is Aadhaar-seeded (DBT enabled) and student name on Aadhaar matches your BSEB admit card.",
            advanceGuidanceHi = "अग्रिम सुझाव: आपका बैंक खाता आधार से सीडेड (DBT चालू) होना चाहिए और आधार पर नाम बोर्ड प्रवेश पत्र से मेल खाना चाहिए।",
            formSteps = genericScholarshipSteps("https://medhasoft.bih.nic.in", "Bihar Class 10 Protsahan")
        ),
        ScholarshipOpportunity(
            id = "sch_bihar_inter_12",
            titleEn = "Bihar Mukhyamantri Kanya Utthan Yojana (Inter Class 12)",
            titleHi = "बिहार मुख्यमंत्री कन्या उत्थान योजना (इंटरमीडिएट पास)",
            states = listOf("Bihar"),
            applicableLevels = listOf(EducationLevel.CLASS_12, EducationLevel.CLASS_11),
            streamOrCategory = "BSEB Class 12 Unmarried Girl Student Support",
            expectedWindowEn = "Expected Cycle: Usually opens May–Aug after BSEB Class 12 results",
            expectedWindowHi = "संभावित समय: इंटर परिणाम के बाद मई–अगस्त (अंतिम तिथि आधिकारिक पोर्टल पर आएगी)",
            isConfirmedDate = false,
            statusBadge = "Tentative / Expected (date not yet finalized)",
            isNewLaunchAlert = false,
            eligibilityEn = "Unmarried female students who pass BSEB Intermediate (Class 12) examination in any stream (Science/Arts/Commerce).",
            eligibilityHi = "बिहार बोर्ड (BSEB) इंटरमीडिएट उत्तीर्ण अविवाहित छात्राएँ (विज्ञान / कला / वाणिज्य)।",
            requiredDocuments = listOf(
                "Class 12 Registration No. & Marksheet",
                "Aadhaar Card & Bank Passbook in student's own name",
                "Mobile & Email ID for official verification"
            ),
            officialPortalUrl = "https://medhasoft.bih.nic.in",
            advanceGuidanceEn = "Advance Tip: Open an individual Aadhaar-seeded bank account in the student's own name before board results.",
            advanceGuidanceHi = "अग्रिम सुझाव: बोर्ड परीक्षा से पहले ही छात्रा के स्वयं के नाम से आधार-लिंक्ड बैंक खाता खुलवा लें।",
            formSteps = genericScholarshipSteps("https://medhasoft.bih.nic.in", "Bihar Kanya Utthan (Inter)")
        ),
        ScholarshipOpportunity(
            id = "sch_bihar_pms_college",
            titleEn = "Bihar Post-Matric Scholarship (PMS Bihar) & Student Credit Card",
            titleHi = "बिहार पोस्ट-मैट्रिक छात्रवृत्ति एवं स्टूडेंट क्रेडिट कार्ड",
            states = listOf("Bihar"),
            applicableLevels = listOf(
                EducationLevel.CLASS_11,
                EducationLevel.CLASS_12,
                EducationLevel.DIPLOMA,
                EducationLevel.COLLEGE_UG,
                EducationLevel.POSTGRADUATE
            ),
            streamOrCategory = "BC / EBC / SC / ST & Higher Education",
            expectedWindowEn = "Expected Cycle: Annual portal cycles generally open Aug–Nov",
            expectedWindowHi = "संभावित समय: वार्षिक आवेदन प्रायः अगस्त–नवंबर के बीच (तिथि पोर्टल अधिसूचना पर निर्भर)",
            isConfirmedDate = false,
            statusBadge = "Tentative / Expected (date not yet finalized)",
            isNewLaunchAlert = false,
            eligibilityEn = "Permanent residents of Bihar studying in Class 11–12, Diploma, UG, or PG (eligible BC/EBC/SC/ST categories & income norms).",
            eligibilityHi = "बिहार के स्थायी निवासी विद्यार्थी जो कक्षा 11–12, डिप्लोमा, स्नातक या स्नातकोत्तर में पढ़ रहे हैं।",
            requiredDocuments = listOf(
                "Bonafide Certificate & Fee Receipt from Institution",
                "Domicile (आवास), Income (आय) & Caste (जाति) Certificates",
                "Previous Exam Marksheet & Aadhaar Card"
            ),
            officialPortalUrl = "https://pmsonline.bih.nic.in",
            advanceGuidanceEn = "Advance Tip: Keep Bihar RTPS Domicile, Caste, and latest Income Certificates updated each academic session.",
            advanceGuidanceHi = "अग्रिम सुझाव: प्रत्येक शैक्षणिक सत्र के लिए नवीनतम आवास, जाति और आय प्रमाण पत्र तैयार रखें।",
            formSteps = genericScholarshipSteps("https://pmsonline.bih.nic.in", "PMS Bihar Scholarship")
        ),
        ScholarshipOpportunity(
            id = "sch_nsp_nmms_allindia",
            titleEn = "National Means-cum-Merit Scholarship (NSP / State SCERT)",
            titleHi = "राष्ट्रीय आय सह मेधा छात्रवृत्ति (NMMS — सभी राज्य)",
            states = listOf("All India", "Uttar Pradesh", "Bihar", "Madhya Pradesh", "Rajasthan", "Maharashtra", "Delhi NCR", "Haryana", "Jharkhand", "Uttarakhand", "West Bengal", "Gujarat", "Karnataka", "Tamil Nadu", "Other State / UT"),
            applicableLevels = listOf(EducationLevel.CLASS_8, EducationLevel.CLASS_9, EducationLevel.CLASS_10),
            streamOrCategory = "Class 8 Fresh Exam + Class 9–12 NSP Renewal",
            expectedWindowEn = "Expected Cycle: State forms Aug–Nov • NSP Renewal usually Jul–Oct",
            expectedWindowHi = "संभावित समय: राज्य फॉर्म अगस्त–नवंबर • NSP नवीनीकरण जुलाई–अक्टूबर (आधिकारिक तिथि प्रतीक्षित)",
            isConfirmedDate = false,
            statusBadge = "Tentative / Expected (date not yet finalized)",
            isNewLaunchAlert = false,
            eligibilityEn = "Class 8 students in govt/aided schools for fresh exam; already-selected NMMS scholars in Class 9–12 for annual NSP renewal.",
            eligibilityHi = "कक्षा 8 के लिए नई परीक्षा तथा पूर्व में चयनित कक्षा 9–12 विद्यार्थियों के लिए NSP पर वार्षिक नवीनीकरण।",
            requiredDocuments = listOf(
                "OTR (One Time Registration) on National Scholarship Portal",
                "Previous Class Marksheet & School Bonafide",
                "Income Certificate & Bank Passbook"
            ),
            officialPortalUrl = "https://scholarships.gov.in",
            advanceGuidanceEn = "Advance Tip: Already passed NMMS in Class 8? Don't miss annual NSP renewal in Class 9, 10, 11, and 12!",
            advanceGuidanceHi = "अग्रिम सुझाव: यदि आप कक्षा 8 में NMMS पास कर चुके हैं, तो कक्षा 9–12 में हर साल NSP पर Renewal जरूर करें।",
            formSteps = genericScholarshipSteps("https://scholarships.gov.in", "NSP NMMS")
        ),
        ScholarshipOpportunity(
            id = "sch_inspire_she_12",
            titleEn = "INSPIRE Scholarship (SHE) & Central Sector Scheme (CSSS)",
            titleHi = "INSPIRE (विज्ञान उच्च शिक्षा) एवं केंद्रीय क्षेत्र छात्रवृत्ति",
            states = listOf("All India", "Bihar", "Uttar Pradesh", "Madhya Pradesh", "Rajasthan", "Maharashtra", "Delhi NCR", "Haryana", "Jharkhand", "Uttarakhand", "West Bengal", "Gujarat", "Karnataka", "Tamil Nadu", "Other State / UT"),
            applicableLevels = listOf(EducationLevel.CLASS_12, EducationLevel.COLLEGE_UG),
            streamOrCategory = "Science Merit & Top Class 12 Board Rankers",
            expectedWindowEn = "Expected Cycle: Usually Sep–Nov after Class 12 admission in B.Sc./Integrated M.Sc.",
            expectedWindowHi = "संभावित समय: कक्षा 12 के बाद कॉलेज प्रवेश पर सितंबर–नवंबर (तिथि आधिकारिक पोर्टल पर आएगी)",
            isConfirmedDate = false,
            statusBadge = "Tentative / Expected (date not yet finalized)",
            isNewLaunchAlert = false,
            eligibilityEn = "Top 1% students in Class 12 Board exams pursuing Basic & Natural Sciences (INSPIRE) or top 20th percentile in Class 12 for CSSS (NSP).",
            eligibilityHi = "कक्षा 12 बोर्ड में शीर्ष अंक प्राप्त कर विज्ञान/स्नातक पाठ्यक्रम में प्रवेश लेने वाले विद्यार्थी।",
            requiredDocuments = listOf(
                "Class 12 Advisory Note / Marksheet",
                "College Admission Endorsement Form signed by Principal",
                "Aadhaar Card & SBI/Nationalized Bank Account"
            ),
            officialPortalUrl = "https://online-inspire.gov.in",
            advanceGuidanceEn = "Advance Tip: Aim for strong Class 12 board percentage and download your State Board's INSPIRE Eligibility Note after results.",
            advanceGuidanceHi = "अग्रिम सुझाव: कक्षा 12 बोर्ड में उच्च प्रतिशत का लक्ष्य रखें और परिणाम के बाद बोर्ड का Advisory Note संभालें।",
            formSteps = genericScholarshipSteps("https://online-inspire.gov.in", "INSPIRE SHE Scholarship")
        )
    )

    fun filterScholarships(state: String, level: EducationLevel?): List<ScholarshipOpportunity> {
        return scholarshipOpportunities.filter { item ->
            val matchesState = state == "All States" ||
                item.states.contains("All India") ||
                item.states.any { it.equals(state, ignoreCase = true) }
            val matchesLevel = level == null ||
                level in item.applicableLevels ||
                (level == EducationLevel.CLASS_6 && EducationLevel.CLASS_7 in item.applicableLevels)
            matchesState && matchesLevel
        }
    }

    val nmmsQuestionBank: List<NmmsTaggedQuestion> = listOf(
        // MAT Reasoning Questions (6 questions)
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.MAT,
            topicLabel = "Number Series",
            question = McqQuestion(
                id = "nmms_mat_1",
                chapterId = "nmms_mat",
                topicTag = "MAT • Number Series",
                questionEn = "Find the missing number in the series: 3, 7, 15, 31, 63, ?",
                questionHi = "श्रृंखला में लुप्त संख्या ज्ञात कीजिए: 3, 7, 15, 31, 63, ?",
                options = listOf("95", "125", "127", "131"),
                correctOptionIndex = 2,
                explanation = "Each term follows (previous × 2) + 1: 3×2+1=7, 7×2+1=15, 15×2+1=31, 31×2+1=63, so 63×2+1 = 127.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Number series questions appear in every NMMS MAT paper; checking differences or ×2±k patterns solves them in under 20 seconds."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.MAT,
            topicLabel = "Letter Coding",
            question = McqQuestion(
                id = "nmms_mat_2",
                chapterId = "nmms_mat",
                topicTag = "MAT • Coding-Decoding",
                questionEn = "If STUDY is written as TUVEZ, how will SMART be written in the same code?",
                questionHi = "यदि किसी कूट भाषा में STUDY को TUVEZ लिखा जाता है, तो SMART को कैसे लिखा जाएगा?",
                options = listOf("TNBSU", "TLZQS", "TNBSV", "UNBSU"),
                correctOptionIndex = 0,
                explanation = "Each letter shifts +1 forward in the alphabet: S→T, M→N, A→B, R→S, T→U = TNBSU.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Alphabet shift coding (+1, -1, +2) is a core high-scoring MAT topic."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.MAT,
            topicLabel = "Analogy",
            question = McqQuestion(
                id = "nmms_mat_3",
                chapterId = "nmms_mat",
                topicTag = "MAT • Word Analogy",
                questionEn = "Thermometer : Temperature :: Barometer : ?",
                questionHi = "थर्मामीटर : तापमान :: बैरोमीटर : ?",
                options = listOf("Rainfall (वर्षा)", "Atmospheric Pressure (वायुमंडलीय दाब)", "Humidity (आर्द्रता)", "Wind Speed (पवन गति)"),
                correctOptionIndex = 1,
                explanation = "A thermometer measures temperature; a barometer measures atmospheric pressure.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Analogy links MAT reasoning with everyday science instruments."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.MAT,
            topicLabel = "Odd One Out",
            question = McqQuestion(
                id = "nmms_mat_4",
                chapterId = "nmms_mat",
                topicTag = "MAT • Classification",
                questionEn = "Choose the odd one out: 16, 25, 36, 48",
                questionHi = "बेमेल संख्या चुनिए: 16, 25, 36, 48",
                options = listOf("16", "25", "36", "48"),
                correctOptionIndex = 3,
                explanation = "16 (4²), 25 (5²), and 36 (6²) are perfect squares, whereas 48 is not a perfect square.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Recognizing squares (1² to 25²) and cubes makes NMMS classification questions effortless."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.MAT,
            topicLabel = "Direction Sense",
            question = McqQuestion(
                id = "nmms_mat_5",
                chapterId = "nmms_mat",
                topicTag = "MAT • Direction Sense",
                questionEn = "A student walks 4 km North, turns East and walks 3 km. How far is the student from the starting point?",
                questionHi = "एक विद्यार्थी 4 किमी उत्तर की ओर चलता है, फिर पूर्व मुड़कर 3 किमी चलता है। प्रारंभिक बिंदु से वह कितनी दूर है?",
                options = listOf("7 km", "5 km", "1 km", "6 km"),
                correctOptionIndex = 1,
                explanation = "By Pythagoras theorem, distance = √(4² + 3²) = √(16 + 9) = √25 = 5 km.",
                difficultyLevel = LearningLevel.LEVEL_3,
                whyConceptMatters = "Direction + Pythagoras triples like (3,4,5) and (5,12,13) are frequently tested in NMMS."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.MAT,
            topicLabel = "Calendar / Logical",
            question = McqQuestion(
                id = "nmms_mat_6",
                chapterId = "nmms_mat",
                topicTag = "MAT • Calendar Logic",
                questionEn = "If 1st January of a non-leap year is Monday, which day will 15th January be?",
                questionHi = "यदि किसी सामान्य वर्ष में 1 जनवरी को सोमवार है, तो 15 जनवरी को कौन-सा दिन होगा?",
                options = listOf("Sunday (रविवार)", "Monday (सोमवार)", "Tuesday (मंगलवार)", "Wednesday (बुधवार)"),
                correctOptionIndex = 1,
                explanation = "Days elapsed = 15 - 1 = 14 days = 2 exact weeks (0 odd days), so 15th January is also Monday.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Counting odd days modulo 7 solves all calendar puzzles cleanly."
            )
        ),
        // SAT Scholastic Questions (6 questions: Science, Math, SST)
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.SAT,
            topicLabel = "Science • Force & Pressure",
            question = McqQuestion(
                id = "nmms_sat_1",
                chapterId = "ch_sci_force",
                topicTag = "SAT Science • Pressure",
                questionEn = "Why do school bags have wide straps instead of thin strings?",
                questionHi = "स्कूल बैग के पट्टे (straps) पतली डोरी की बजाय चौड़े क्यों बनाए जाते हैं?",
                options = listOf(
                    "To increase pressure on shoulders",
                    "To increase contact area and reduce pressure on shoulders",
                    "To decrease the mass of books",
                    "To remove gravitational force"
                ),
                correctOptionIndex = 1,
                explanation = "Pressure = Force / Area. Wide straps increase contact area, lowering pressure for the same bag weight.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Direct application of P = F / A from NCERT Class 8 Science."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.SAT,
                topicLabel = "Math • Linear Equations",
            question = McqQuestion(
                id = "nmms_sat_2",
                chapterId = "ch_math_linear",
                topicTag = "SAT Math • Equations",
                questionEn = "If 3x - 7 = 14, what is the value of 2x + 1?",
                questionHi = "यदि 3x - 7 = 14 हो, तो 2x + 1 का मान क्या होगा?",
                options = listOf("14", "15", "17", "21"),
                correctOptionIndex = 1,
                explanation = "3x = 14 + 7 = 21 → x = 7. Therefore 2x + 1 = 2(7) + 1 = 15.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "NMMS Math often asks for a follow-up expression (2x+1) after solving for x—always read the final line!"
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.SAT,
            topicLabel = "Science • Light",
            question = McqQuestion(
                id = "nmms_sat_3",
                chapterId = "ch_sci_light",
                topicTag = "SAT Science • Reflection",
                questionEn = "If the angle between the incident ray and the mirror surface is 35°, what is the angle of reflection?",
                questionHi = "यदि आपतित किरण और दर्पण की सतह के बीच का कोण 35° है, तो परावर्तन कोण कितना होगा?",
                options = listOf("35°", "55°", "70°", "90°"),
                correctOptionIndex = 1,
                explanation = "Angle of incidence is measured from the Normal (90°): i = 90° - 35° = 55°. Since ∠i = ∠r, angle of reflection = 55°.",
                difficultyLevel = LearningLevel.LEVEL_3,
                whyConceptMatters = "A classic NMMS trap: always check whether the angle is given from the mirror surface or from the Normal."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.SAT,
            topicLabel = "SST • Indian Constitution",
            question = McqQuestion(
                id = "nmms_sat_4",
                chapterId = "ch_sst_constitution",
                topicTag = "SAT SST • Civics",
                questionEn = "Which Fundamental Right protects citizens from discrimination on grounds of religion, race, caste, sex, or place of birth?",
                questionHi = "कौन-सा मौलिक अधिकार धर्म, मूलवंश, जाति, लिंग या जन्म स्थान के आधार पर भेदभाव से रक्षा करता है?",
                options = listOf(
                    "Right to Freedom",
                    "Right to Equality (Articles 14–18)",
                    "Right against Exploitation",
                    "Cultural & Educational Rights"
                ),
                correctOptionIndex = 1,
                explanation = "Right to Equality (Article 15) explicitly prohibits discrimination on grounds of religion, race, caste, sex, or place of birth.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Social Studies makes up ~35 questions in NMMS SAT, and Fundamental Rights are tested almost every year."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.SAT,
            topicLabel = "Math • Percentages & Profit",
            question = McqQuestion(
                id = "nmms_sat_5",
                chapterId = "ch_math_linear",
                topicTag = "SAT Math • Ratio & Percent",
                questionEn = "A study book marked at ₹200 is sold at 15% discount. What is the selling price?",
                questionHi = "₹200 अंकित मूल्य वाली एक किताब 15% छूट पर बेची जाती है। विक्रय मूल्य क्या है?",
                options = listOf("₹185", "₹170", "₹175", "₹180"),
                correctOptionIndex = 1,
                explanation = "15% of ₹200 = (15/100) × 200 = ₹30 discount. Selling price = ₹200 - ₹30 = ₹170.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Discount, percentage, and ratio calculations are essential in both Class 8 Math and SAT."
            )
        ),
        NmmsTaggedQuestion(
            paperSection = NmmsPaperSection.SAT,
            topicLabel = "Science • Acids & Bases",
            question = McqQuestion(
                id = "nmms_sat_6",
                chapterId = "ch_sci_nutrition_7",
                topicTag = "SAT Science • Class 7 Chemistry",
                questionEn = "What colour change does an acidic solution (like lemon juice) produce on blue litmus paper?",
                questionHi = "नींबू के रस जैसा अम्लीय विलयन नीले लिटमस पत्र का रंग कैसा कर देता है?",
                options = listOf("Turns Red (लाल)", "Remains Blue (नीला रहता है)", "Turns Green (हरा)", "Becomes Colourless (रंगहीन)"),
                correctOptionIndex = 0,
                explanation = "Acids turn blue litmus paper red, whereas bases turn red litmus paper blue.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "NMMS SAT draws equally from Class 7 and Class 8 NCERT textbooks."
            )
        )
    )

    val nmmsRevisionCards: List<NmmsRevisionSummary> = listOf(
        NmmsRevisionSummary(
            id = "rev_mat_shortcuts",
            paperSection = NmmsPaperSection.MAT,
            titleEn = "MAT High-Yield Reasoning Shortcuts",
            titleHi = "MAT (मानसिक योग्यता) त्वरित सूत्र व ट्रिक्स",
            keyPointsEn = listOf(
                "Memorize squares 1²–25² and cubes 1³–12³ for instant number series solving.",
                "Write A=1..Z=26 (EJOTY = 5, 10, 15, 20, 25) quickly on rough sheet for coding-decoding.",
                "In Direction questions, mark N-E-S-W cross and watch for (3,4,5) / (5,12,13) triangles."
            ),
            keyPointsHi = listOf(
                "संख्या श्रृंखला तेज़ हल करने के लिए 1–25 के वर्ग और 1–12 के घन याद रखें।",
                "अक्षर कूट (Coding) के लिए EJOTY (E=5, J=10, O=15, T=20, Y=25) सूत्र उपयोग करें।",
                "दिशा प्रश्नों में पहले कागज पर N-E-S-W बना लें ताकि बायाँ-दायाँ गलती न हो।"
            )
        ),
        NmmsRevisionSummary(
            id = "rev_sat_ncert",
            paperSection = NmmsPaperSection.SAT,
            titleEn = "SAT Class 7–8 Core Focus Areas",
            titleHi = "SAT (शैक्षिक योग्यता) कक्षा 7–8 मुख्य विषय",
            keyPointsEn = listOf(
                "Science (~35 Qs): Force & Pressure, Light & Eye, Heat Transfer, Acids-Bases, Cell & Microorganisms.",
                "Mathematics (~20 Qs): Linear Equations, Squares & Square Roots, Profit-Loss, Mensuration.",
                "Social Studies (~35 Qs): Constitution & Fundamental Rights, 1857 Revolt, Resources & Climate."
            ),
            keyPointsHi = listOf(
                "विज्ञान (~35 प्रश्न): बल व दाब, प्रकाश व नेत्र, ऊष्मा संचरण, अम्ल-क्षार, सूक्ष्मजीव व कोशिका।",
                "गणित (~20 प्रश्न): रैखिक समीकरण, वर्ग-वर्गमूल, प्रतिशत व लाभ-हानि, क्षेत्रमिति।",
                "सामाजिक विज्ञान (~35 प्रश्न): भारतीय संविधान व मौलिक अधिकार, 1857 क्रांति, संसाधन।"
            )
        )
    )

    fun buildSlidesForChapter(chapter: SyllabusChapter, customTopic: String, lang: AppLanguage): List<TodaySlide> {
        val mat = chapter.levelMaterials[LearningLevel.LEVEL_2] ?: chapter.levelMaterials.values.firstOrNull()
        val effectiveTopic = customTopic.ifBlank { chapter.topics.firstOrNull()?.titleEn ?: chapter.titleEn }
        return listOf(
            TodaySlide(
                slideNumber = 1,
                titleEn = "${chapter.titleEn} — Overview",
                titleHi = "${chapter.titleHi} — परिचय",
                bulletPoints = listOf(
                    "Board & Subject: ${chapter.board.label} • ${chapter.subject}",
                    "Today's Focus Topic: $effectiveTopic",
                    if (lang == AppLanguage.HINDI) chapter.introductionHi else chapter.introductionEn
                ),
                keyTakeaway = "Start calmly by connecting the topic name with something you already see in daily life."
            ),
            TodaySlide(
                slideNumber = 2,
                titleEn = "Core Idea in Simple Words",
                titleHi = "सरल शब्दों में मुख्य विचार",
                bulletPoints = listOf(
                    mat?.simpleExplanation ?: chapter.introductionEn,
                    chapter.introductionHi
                ) + chapter.learningObjectives.take(2),
                keyTakeaway = "If you can explain the main idea in 2 simple sentences, you truly understand it."
            ),
            TodaySlide(
                slideNumber = 3,
                titleEn = "Key Definitions & Governing Rules",
                titleHi = "मुख्य परिभाषाएँ व नियम",
                bulletPoints = (mat?.definitionsAndRules ?: chapter.studyMaterialSections).take(4),
                keyTakeaway = "Highlight SI units, formulas, and conditions so you don't lose easy marks in MCQs."
            ),
            TodaySlide(
                slideNumber = 4,
                titleEn = "Everyday Worked Examples",
                titleHi = "दैनिक जीवन के उदाहरण",
                bulletPoints = (mat?.examples ?: chapter.topics.map { "${it.titleEn}: ${it.summaryEn}" }).take(4),
                keyTakeaway = "Visualizing real examples locks the concept in long-term memory."
            ),
            TodaySlide(
                slideNumber = 5,
                titleEn = "Important Revision & Exam Points",
                titleHi = "परीक्षा के लिए महत्वपूर्ण बिंदु",
                bulletPoints = (mat?.importantPoints ?: chapter.studyMaterialSections).take(4),
                keyTakeaway = "Review these bullet points once before sleep for strong retention."
            ),
            TodaySlide(
                slideNumber = 6,
                titleEn = "Self-Check Prompts",
                titleHi = "स्वयं को परखें (अभ्यास)",
                bulletPoints = (mat?.practicePrompts ?: listOf("Write 3 key takeaways from ${chapter.titleEn} in your own words.")).take(3),
                keyTakeaway = "Try answering 3 quick MCQs right after viewing these slides!"
            )
        )
    }

    fun buildSupportiveRoutine(input: RoutineBuilderInput): List<RoutineBlock> {
        val totalMinutes = (input.availableStudyHours * 60).toInt().coerceIn(60, 360)
        val hasMorningSchool = input.schoolSchedule.contains("7:00", ignoreCase = true) ||
            input.schoolSchedule.contains("6:30", ignoreCase = true)
        val blocks = mutableListOf<RoutineBlock>()

        blocks += RoutineBlock(
            timeSlot = if (hasMorningSchool) "6:00 AM – 6:20 AM" else "6:45 AM – 7:15 AM",
            titleEn = "Light Morning Recall & Fresh Start",
            titleHi = "सुबह की हल्की दोहराई (बिना तनाव)",
            durationMinutes = 20,
            categoryTag = "Warm-up"
        )

        blocks += RoutineBlock(
            timeSlot = input.schoolSchedule,
            titleEn = "School Classes & Active Listening",
            titleHi = "स्कूल कक्षाएँ व ध्यान से समझना",
            durationMinutes = 300,
            categoryTag = "School",
            isRestOrBreak = false
        )

        blocks += RoutineBlock(
            timeSlot = if (hasMorningSchool) "2:00 PM – 3:30 PM" else "3:15 PM – 4:15 PM",
            titleEn = "Lunch, Rest & Mind Recharge (Important!)",
            titleHi = "दोपहर का भोजन, आराम और ताज़गी (जरूरी)",
            durationMinutes = 60,
            categoryTag = "Rest & Self-Care",
            isRestOrBreak = true
        )

        if (!input.coachingSchedule.startsWith("None", ignoreCase = true)) {
            blocks += RoutineBlock(
                timeSlot = "4:15 PM – 5:30 PM",
                titleEn = "Coaching / Guided Practice (${input.coachingSchedule})",
                titleHi = "कोचिंग / मार्गदर्शन अभ्यास",
                durationMinutes = 75,
                categoryTag = "Coaching"
            )
        }

        val matMins = when {
            input.focusPriority.contains("MAT", ignoreCase = true) && !input.focusPriority.contains("Balanced", ignoreCase = true) ->
                (totalMinutes * 0.45).toInt().coerceAtLeast(25)
            else -> (totalMinutes * 0.35).toInt().coerceAtLeast(25)
        }
        val satMins = (totalMinutes * 0.35).toInt().coerceAtLeast(25)
        val hwMins = (totalMinutes - matMins - satMins).coerceAtLeast(20)

        blocks += RoutineBlock(
            timeSlot = if (!input.coachingSchedule.startsWith("None", ignoreCase = true)) "6:00 PM – 6:45 PM" else "4:30 PM – 5:15 PM",
            titleEn = "NMMS MAT Reasoning Practice (Series / Coding)",
            titleHi = "NMMS MAT तर्कशक्ति अभ्यास (सीरीज़ / कोडिंग)",
            durationMinutes = matMins,
            categoryTag = "MAT Focus"
        )

        if (input.includeGentleBreaksAndRest) {
            blocks += RoutineBlock(
                timeSlot = "15 min Break",
                titleEn = "Water, Stretch & Outdoor / Hobby Time",
                titleHi = "पानी, स्ट्रेचिंग व खेल/शौक का समय",
                durationMinutes = 15,
                categoryTag = "Gentle Break",
                isRestOrBreak = true
            )
        }

        blocks += RoutineBlock(
            timeSlot = "7:00 PM – 7:45 PM",
            titleEn = "NMMS SAT Concept Study (Science / Math / SST)",
            titleHi = "NMMS SAT विषय अध्ययन (विज्ञान / गणित / सा. विज्ञान)",
            durationMinutes = satMins,
            categoryTag = "SAT Focus"
        )

        blocks += RoutineBlock(
            timeSlot = "8:30 PM – 9:10 PM",
            titleEn = "School Homework & Calm 5-Min Revision",
            titleHi = "स्कूल होमवर्क व 5 मिनट शांत रिवीजन",
            durationMinutes = hwMins,
            categoryTag = "Homework & Revision"
        )

        blocks += RoutineBlock(
            timeSlot = "9:30 PM onwards",
            titleEn = "Screen-Free Wind Down & Good Sleep (8 hrs)",
            titleHi = "पर्याप्त नींद व बिना स्क्रीन विश्राम",
            durationMinutes = 30,
            categoryTag = "Rest & Sleep",
            isRestOrBreak = true
        )

        return blocks
    }
}
