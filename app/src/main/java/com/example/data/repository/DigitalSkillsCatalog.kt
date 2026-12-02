package com.example.data.repository

import com.example.data.model.DigitalSkillCategory
import com.example.data.model.DigitalSkillLesson
import com.example.data.model.DigitalSkillLevel
import com.example.data.model.DigitalSkillTerm
import com.example.data.model.LearningLevel
import com.example.data.model.McqQuestion

object DigitalSkillsCatalog {

    private data class CategoryLessonSpec(
        val category: DigitalSkillCategory,
        val beginnerHi: String,
        val beginnerEn: String,
        val beginnerSteps: List<String>,
        val beginnerExample: String,
        val beginnerMistake: String,
        val beginnerRevision: List<String>,
        val beginnerExercises: List<String>,
        val beginnerQuiz: List<McqSeed>,
        val interHi: String,
        val interEn: String,
        val interSteps: List<String>,
        val interExample: String,
        val interMistake: String,
        val interRevision: List<String>,
        val interExercises: List<String>,
        val interQuiz: List<McqSeed>,
        val advHi: String,
        val advEn: String,
        val advSteps: List<String>,
        val advExample: String,
        val advMistake: String,
        val advRevision: List<String>,
        val advExercises: List<String>,
        val advQuiz: List<McqSeed>,
        val terms: List<DigitalSkillTerm>,
        val visualCaptionHi: String
    )

    private data class McqSeed(
        val qHi: String,
        val qEn: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanation: String
    )

    private val specs: List<CategoryLessonSpec> = listOf(
        CategoryLessonSpec(
            category = DigitalSkillCategory.COMPUTER_FUNDAMENTALS,
            beginnerHi = "कंप्यूटर एक इलेक्ट्रॉनिक मशीन है जो तीन मुख्य चरणों में काम करती है: Input (डेटा लेना), Process (CPU द्वारा गणना/विश्लेषण) और Output (स्क्रीन या प्रिंटर पर परिणाम दिखाना)। Hardware वे हिस्से हैं जिन्हें हम छू सकते हैं (जैसे मॉनिटर, कीबोर्ड) और Software वे प्रोग्राम हैं जो कंप्यूटर को निर्देश देते हैं।",
            beginnerEn = "A computer processes raw input via the CPU and produces meaningful output using coordinated hardware and software.",
            beginnerSteps = listOf(
                "1. कीबोर्ड या माउस (Input Device) से निर्देश दें।",
                "2. CPU (Central Processing Unit) डेटा को RAM की मदद से प्रोसेस करता है।",
                "3. मॉनिटर या स्पीकर (Output Device) पर परिणाम देखें और Storage (SSD/HDD) में सेव करें।"
            ),
            beginnerExample = "जैसे कैलकुलेटर में 25 + 15 टाइप करना Input है, CPU का जोड़ना Process है, और स्क्रीन पर 40 दिखना Output है।",
            beginnerMistake = "सीधे बिजली का प्लग निकालकर कंप्यूटर बंद करना — इससे डेटा खराब हो सकता है; हमेशा Start -> Shut Down से बंद करें।",
            beginnerRevision = listOf("CPU = कंप्यूटर का मस्तिष्क", "RAM = अस्थायी (Volatile) तेज़ मेमोरी", "SSD/HDD = स्थायी संग्रहण"),
            beginnerExercises = listOf("अपने घर या स्कूल में दिखने वाले 3 Input और 3 Output उपकरणों के नाम लिखें।", "कंप्यूटर को Start मेनू से सही ढंग से Shut Down करके देखें।"),
            beginnerQuiz = listOf(
                McqSeed("कंप्यूटर का 'मस्तिष्क' किसे कहा जाता है?", "Which component is called the brain of the computer?", listOf("Monitor", "CPU", "Keyboard", "Printer"), 1, "CPU (Central Processing Unit) सभी गणना और नियंत्रण कार्य करता है।"),
                McqSeed("इनमें से कौन-सा Input Device है?", "Which of these is an Input Device?", listOf("Printer", "Speaker", "Keyboard", "Projector"), 2, "कीबोर्ड से हम कंप्यूटर के अंदर डेटा और अक्षर भेजते हैं।")
            ),
            interHi = "मध्यम स्तर पर समझें कि RAM (Primary Memory) और SSD/HDD (Secondary Storage) में क्या अंतर है। RAM में डेटा केवल तब तक रहता है जब तक बिजली चालू है, जबकि SSD में आपके नोट्स और प्रोग्राम हमेशा के लिए सुरक्षित रहते हैं।",
            interEn = "Understand the role of RAM vs permanent SSD/HDD storage, CPU clock speed, and System vs Application software.",
            interSteps = listOf(
                "1. System Software (जैसे Windows/Linux) हार्डवेयर को चलाता है।",
                "2. Application Software (जैसे MS Word, Browser) विद्यार्थी के कार्य के लिए होते हैं।",
                "3. अधिक RAM होने से एक साथ कई प्रोग्राम बिना रुके (Smoothly) चलते हैं।"
            ),
            interExample = "जब आप बिना Save किए कोई नोट्स लिखते हैं तो वह RAM में होता है; Save दबाने पर वह SSD/Hard Disk में सुरक्षित हो जाता है।",
            interMistake = "RAM और Hard Disk Storage को एक ही समझ लेना — RAM काम करने की मेज़ है और SSD किताबों की अलमारी है।",
            interRevision = listOf("RAM = Volatile (बिजली जाने पर साफ़)", "SSD, HDD से बहुत तेज़ होती है", "OS एक System Software है"),
            interExercises = listOf("सिस्टम सेटिंग्स में जाकर अपने कंप्यूटर या फ़ोन की RAM और Storage क्षमता जांचें।", "कम से कम 3 Application Software की सूची बनाएं।"),
            interQuiz = listOf(
                McqSeed("बिजली बंद होने पर किस मेमोरी का बिना सेव किया डेटा मिट जाता है?", "Which memory loses unsaved data when power turns off?", listOf("SSD", "Hard Disk", "RAM", "Pen Drive"), 2, "RAM एक अस्थायी (Volatile) मेमोरी है।"),
                McqSeed("Windows या Android किस प्रकार का सॉफ्टवेयर है?", "What type of software is Windows or Android?", listOf("Operating System", "Game App", "Spreadsheet", "Hardware"), 0, "Operating System सिस्टम सॉफ्टवेयर है जो पूरे डिवाइस का संचालन करता है।")
            ),
            advHi = "उन्नत स्तर पर हम Hardware Performance (Processor Cores, Cache Memory, Booting Process/BIOS-UEFI) और Peripheral Ports (USB-C, HDMI, Ethernet) के सही चयन को समझते हैं ताकि पढ़ाई, कोडिंग और प्रेजेंटेशन बिना किसी रुकावट के हों।",
            advEn = "Explore BIOS/UEFI boot cycle, multi-core CPU architecture, cache memory, and modern I/O interfaces (USB-C, HDMI).",
            advSteps = listOf(
                "1. पावर दबाने पर BIOS/UEFI हार्डवेयर जांच (POST) करता है और OS लोड करता है।",
                "2. Task Manager (Ctrl+Shift+Esc) से CPU, RAM और Disk उपयोग की निगरानी करें।",
                "3. प्रोजेक्टर या दूसरे मॉनिटर के लिए HDMI / USB-C पोर्ट का सही उपयोग करें।"
            ),
            advExample = "यदि लैपटॉप धीमा चल रहा हो, तो Task Manager में जाकर देखें कि कौन-सा बैकग्राउंड ऐप सबसे अधिक CPU या RAM ले रहा है।",
            advMistake = "अज्ञात स्रोतों से अनचाहे स्टार्टअप प्रोग्राम चालू रखना — इससे बूटिंग समय बहुत बढ़ जाता है।",
            advRevision = listOf("POST = Power-On Self Test", "Ctrl + Shift + Esc = Task Manager", "Cache Memory CPU के सबसे करीब और तेज़ होती है"),
            advExercises = listOf("Task Manager खोलकर वर्तमान CPU और RAM प्रतिशत नोट करें।", "USB-A, USB-C और HDMI पोर्ट के उपयोग की तुलना लिखें।"),
            advQuiz = listOf(
                McqSeed("कंप्यूटर चालू होते समय हार्डवेयर की जांच कौन करता है?", "Which firmware checks hardware during startup?", listOf("MS Paint", "BIOS / UEFI", "Notepad", "Calculator"), 1, "BIOS/UEFI बूटिंग से पहले POST (Power-On Self Test) चलाता है।"),
                McqSeed("Task Manager खोलने का शॉर्टकट क्या है?", "What is the shortcut to open Task Manager in Windows?", listOf("Ctrl + P", "Ctrl + S", "Ctrl + Shift + Esc", "Alt + F4"), 2, "Ctrl + Shift + Esc से सीधे Task Manager खुलता है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Hardware", "भौतिक उपकरण जिन्हें छुआ जा सके"),
                DigitalSkillTerm("Software", "प्रोग्राम व निर्देशों का समूह"),
                DigitalSkillTerm("CPU", "Central Processing Unit (प्रोसेसर)"),
                DigitalSkillTerm("RAM", "अस्थायी तेज़ कार्य मेमोरी")
            ),
            visualCaptionHi = "Input (कीबोर्ड/माउस) -> Process (CPU + RAM) -> Output (स्क्रीन) एवं Storage (SSD)"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.LAPTOP_LEARNING,
            beginnerHi = "लैपटॉप एक पोर्टेबल कंप्यूटर है जिसमें स्क्रीन, कीबोर्ड, टचपैड और बैटरी एक ही बॉडी में जुड़े होते हैं। इसे हमेशा समतल और हवादार सतह पर रखकर चलाएं ताकि नीचे के वेंट्स से हवा निकलती रहे और लैपटॉप ज़्यादा गर्म न हो।",
            beginnerEn = "Learn safe laptop posture, power button, charging indicator, touchpad basics, and clean shutdown.",
            beginnerSteps = listOf(
                "1. स्क्रीन को बीच से हल्के हाथ से खोलें (किनारे से न मोड़ें)।",
                "2. बैटरी कम होने पर ओरिजिनल चार्जर पिन आराम से लगाएं।",
                "3. काम पूरा होने पर Start -> Power -> Shut Down करें, फिर ढक्कन बंद करें।"
            ),
            beginnerExample = "बेड या तकिए पर रखकर लैपटॉप चलाने से हवा रुक जाती है; पढ़ाई के लिए टेबल या सख्त पैड का उपयोग करें।",
            beginnerMistake = "लैपटॉप चालू अवस्था में ही स्क्रीन बंद करके बैग में रख देना — Sleep मोड में यह बैग के अंदर गर्म हो सकता है।",
            beginnerRevision = listOf("समतल सतह = बेहतर कूलिंग", "ढक्कन हमेशा बीच से खोलें", "बैग में रखने से पहले Shut Down करें"),
            beginnerExercises = listOf("लैपटॉप के किनारों पर बने चार्जर, USB और हेडफ़ोन जैक की पहचान करें।", "दो उंगलियों से टचपैड स्क्रॉलिंग का अभ्यास करें।"),
            beginnerQuiz = listOf(
                McqSeed("लैपटॉप को किस सतह पर रखकर चलाना सबसे सुरक्षित है?", "Which surface is safest for using a laptop?", listOf("मुलायम तकिया", "समतल मेज़ / डेस्क", "गीला कपड़ा", "कंबल के अंदर"), 1, "समतल मेज़ पर लैपटॉप के कूलिंग वेंट्स खुले रहते हैं।"),
                McqSeed("लैपटॉप को बैग में रखने से पहले क्या करना चाहिए?", "What should you do before placing a laptop inside a bag?", listOf("उसे पूरी तरह Shut Down करें", "वॉल्यूम बढ़ा दें", "चार्जर लगा रहने दें", "स्क्रीन खुली छोड़ दें"), 0, "Shut Down करने से लैपटॉप बैग में गर्म नहीं होता और बैटरी सुरक्षित रहती है।")
            ),
            interHi = "मध्यम स्तर पर लैपटॉप के Touchpad Gestures (दो उंगली से स्क्रॉल, ज़ूम, तीन उंगली से विंडो बदलना), Wi-Fi व Bluetooth कनेक्ट करना, और Brightness/Battery Saver सेटिंग्स का सही उपयोग सीखें।",
            interEn = "Master multi-finger touchpad gestures, Wi-Fi/Bluetooth pairing, brightness, and Battery Saver modes.",
            interSteps = listOf(
                "1. दो उंगलियों को टचपैड पर ऊपर-नीचे घुमाकर पेज स्क्रॉल करें।",
                "2. टास्कबार के दाएँ कोने से Wi-Fi चुनें और सुरक्षित स्कूल/घर नेटवर्क से जुड़ें।",
                "3. बैटरी 20% से कम हो तो Battery Saver चालू करें।"
            ),
            interExample = "लंबी PDF नोट्स पढ़ते समय माउस के बिना भी दो उंगलियों से स्क्रॉल करके तेज़ी से पढ़ा जा सकता है।",
            interMistake = "हमेशा 100% स्क्रीन ब्राइटनेस रखना — इससे बैटरी जल्दी खत्म होती है और आँखों पर तनाव पड़ता है।",
            interRevision = listOf("2-finger scroll = पेज ऊपर-नीचे", "Battery Saver बैटरी समय बढ़ाता है", "Fn + Function Keys से ब्राइटनेस/वॉल्यूम नियंत्रण"),
            interExercises = listOf("Fn कुंजी के साथ ब्राइटनेस और वॉल्यूम कम-ज़्यादा करके देखें।", "Wi-Fi और Airplane Mode के बीच अंतर नोट करें।"),
            interQuiz = listOf(
                McqSeed("लैपटॉप टचपैड पर दो उंगलियों से ऊपर-नीचे करने पर क्या होता है?", "What does sliding two fingers up/down on a touchpad do?", listOf("कंप्यूटर बंद होता है", "पेज स्क्रॉल होता है", "फ़ाइल डिलीट होती है", "Wi-Fi बंद होता है"), 1, "दो उंगलियों का जेस्चर पेज को ऊपर या नीचे स्क्रॉल करने के लिए होता है।"),
                McqSeed("बैटरी बचाने के लिए कौन-सा विकल्प मददगार है?", "Which setting helps extend laptop battery life?", listOf("Battery Saver चालू करना", "अधिकतम ब्राइटनेस रखना", "सभी गेम्स खोलना", "Bluetooth हमेशा ऑन रखना"), 0, "Battery Saver बैकग्राउंड गतिविधि कम करके बैटरी बचाता है।")
            ),
            advHi = "उन्नत स्तर पर बैटरी हेल्थ के लिए चार्जिंग चक्र (20%–85% नियम), एक्सटर्नल मॉनिटर/प्रोजेक्टर कनेक्शन (Win + P: Duplicate / Extend), और पावर प्लान ऑप्टिमाइज़ेशन सीखें।",
            advEn = "Manage battery longevity, external display projection modes (Win + P), and balanced power profiles.",
            advSteps = listOf(
                "1. प्रोजेक्टर जोड़ने के बाद Win + P दबाकर Duplicate या Extend चुनें।",
                "2. लंबे समय के लिए लैपटॉप 0% पर खाली न छोड़ें; 20–85% चार्ज अच्छा रहता है।",
                "3. वेंट्स की धूल सूखे ब्रश से समय-समय पर साफ़ रखें।"
            ),
            advExample = "क्लास में PPT दिखाते समय Win + P में 'Extend' चुनकर आप लैपटॉप पर अपने नोट्स और प्रोजेक्टर पर स्लाइड अलग-अलग दिखा सकते हैं।",
            advMistake = "बैटरी हर बार 0% होने तक इंतज़ार करना — लिथियम-आयन बैटरी 20% के आसपास चार्ज करने पर लंबी चलती है।",
            advRevision = listOf("Win + P = Display Projection Menu", "Extend Mode = दो अलग स्क्रीन", "20–85% चार्जिंग बैटरी लाइफ के लिए बेहतर"),
            advExercises = listOf("Win + P शॉर्टकट के चारों विकल्प (PC screen only, Duplicate, Extend, Second screen only) लिखें।", "अपने डिवाइस की Power & Battery सेटिंग्स देखें।"),
            advQuiz = listOf(
                McqSeed("प्रोजेक्टर या दूसरी स्क्रीन से जोड़ने का Windows शॉर्टकट क्या है?", "Which shortcut opens display projection modes in Windows?", listOf("Win + L", "Win + P", "Ctrl + P", "Alt + Tab"), 1, "Win + P से Duplicate/Extend स्क्रीन विकल्प खुलते हैं।"),
                McqSeed("लिथियम-आयन लैपटॉप बैटरी के लिए सबसे अच्छा अभ्यास क्या है?", "What is best for lithium-ion laptop battery longevity?", listOf("बार-बार 0% तक खाली करना", "20% के आसपास चार्ज करना और अधिक गर्मी से बचाना", "तकिए पर रखकर चार्ज करना", "सप्ताह भर 0% रखना"), 1, "कम गर्मी और 20–85% चार्ज रेंज बैटरी स्वास्थ्य बनाए रखती है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Touchpad", "माउस जैसा कार्य करने वाला स्पर्श पैड"),
                DigitalSkillTerm("Sleep Mode", "कम बिजली में काम रोककर सुरक्षित रखना"),
                DigitalSkillTerm("Cooling Vents", "गर्म हवा बाहर निकालने के छिद्र")
            ),
            visualCaptionHi = "समतल डेस्क + खुले वेंट्स + सही स्क्रीन कोण + 20–85% बैटरी देखभाल"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.KEYBOARD_MOUSE,
            beginnerHi = "कीबोर्ड पर अक्षर, संख्याएँ (0-9) और विशेष कुंजियाँ (Enter, Spacebar, Backspace, Shift) होती हैं। माउस में Left Click (चुनने के लिए), Right Click (मेनू खोलने के लिए) और Scroll Wheel (पेज घुमाने के लिए) होते हैं।",
            beginnerEn = "Learn core keys (Enter, Backspace, Shift, Caps Lock) and Left/Right/Scroll mouse actions.",
            beginnerSteps = listOf(
                "1. नया पैराग्राफ शुरू करने के लिए Enter और एक अक्षर मिटाने के लिए Backspace दबाएं।",
                "2. किसी शब्द के बीच खाली जगह के लिए Spacebar का उपयोग करें।",
                "3. किसी आइकन को खोलने के लिए Left Double-Click और विकल्प देखने के लिए Right-Click करें।"
            ),
            beginnerExample = "जैसे नाम का पहला अक्षर बड़ा लिखने के लिए Shift दबाए रखकर अक्षर दबाते हैं, जैसे Shift + s = S।",
            beginnerMistake = "अक्षर बड़ा करने के लिए हर बार Caps Lock चालू करके बंद करना भूल जाना — एक अक्षर के लिए Shift अधिक आसान है।",
            beginnerRevision = listOf("Left Click = चुनना / खोलना", "Right Click = विकल्प मेनू", "Backspace = बाईं ओर का अक्षर मिटाना"),
            beginnerExercises = listOf("नोटपैड खोलकर बिना Caps Lock के Shift से अपना नाम टाइप करें।", "किसी आइकन पर Right Click करके Properties देखें।"),
            beginnerQuiz = listOf(
                McqSeed("कर्सर के बाईं ओर का अक्षर मिटाने के लिए कौन-सी कुंजी दबाई जाती है?", "Which key deletes the character to the left of the cursor?", listOf("Enter", "Shift", "Backspace", "Tab"), 2, "Backspace बाईं ओर का अक्षर मिटाती है और Delete दाईं ओर का।"),
                McqSeed("किसी फ़ाइल पर विकल्प मेनू (Context Menu) खोलने के लिए क्या करते हैं?", "Which mouse action opens the context options menu?", listOf("Right Click", "Scroll Up", "Middle Click", "Hover only"), 0, "Right Click करने से Copy, Rename, Delete जैसे विकल्प आते हैं।")
            ),
            interHi = "मध्यम स्तर पर Home Row (A S D F - J K L ;) पर उंगलियाँ रखकर Touch Typing और सबसे उपयोगी Ctrl शॉर्टकट (Ctrl+C Copy, Ctrl+V Paste, Ctrl+Z Undo, Ctrl+S Save) सीखें।",
            interEn = "Practice Home Row finger placement and daily productivity shortcuts: Ctrl+C, Ctrl+V, Ctrl+X, Ctrl+Z, Ctrl+S.",
            interSteps = listOf(
                "1. F और J कुंजी पर बने छोटे उभार (Bumps) महसूस करके तर्जनी उंगलियाँ रखें।",
                "2. टेक्स्ट चुनकर Ctrl + C से कॉपी करें और Ctrl + V से पेस्ट करें।",
                "3. गलती से कुछ मिट जाए तो तुरंत Ctrl + Z (Undo) दबाएं।"
            ),
            interExample = "गलती से पूरा पैराग्राफ हट जाए तो घबराएं नहीं — Ctrl + Z दबाते ही वह वापस आ जाता है।",
            interMistake = "सिर्फ़ एक या दो उंगलियों से कीबोर्ड देखकर टाइप करना — Home Row अभ्यास से गति कई गुना बढ़ती है।",
            interRevision = listOf("F व J पर उभार = Home Row पहचान", "Ctrl+C = Copy, Ctrl+V = Paste", "Ctrl+Z = Undo (पिछला काम वापस)"),
            interExercises = listOf("कीबोर्ड पर बिना देखे F और J कुंजियों का उभार खोजें।", "Ctrl+C और Ctrl+V से एक वाक्य को 3 बार पेस्ट करें और Ctrl+Z से वापस लें।"),
            interQuiz = listOf(
                McqSeed("गलती से हुई क्रिया को तुरंत वापस (Undo) लेने का शॉर्टकट क्या है?", "Which shortcut undoes the last action?", listOf("Ctrl + U", "Ctrl + Z", "Ctrl + P", "Ctrl + C"), 1, "Ctrl + Z से अंतिम परिवर्तन वापस हो जाता है।"),
                McqSeed("Home Row पर किन दो कुंजियों में उंगली पहचान के लिए उभार होता है?", "Which two keys have tactile bumps for Home Row placement?", listOf("A और L", "Q और P", "F और J", "G और H"), 2, "F (बाएँ हाथ) और J (दाएँ हाथ) पर उभार होते हैं।")
            ),
            advHi = "उन्नत स्तर पर बिना माउस छुए संपूर्ण कीबोर्ड नेविगेशन सीखें: Alt + Tab (ऐप बदलना), Ctrl + Shift + Left/Right (पूरे शब्द चुनना), Win + D (डेस्कटॉप देखना) और Drag-and-Drop से फ़ाइलें व्यवस्थित करना।",
            advEn = "Master keyboard-first navigation: Alt+Tab switching, word selection shortcuts, and precise drag-and-drop.",
            advSteps = listOf(
                "1. खुले हुए ऐप्स के बीच तेज़ी से जाने के लिए Alt + Tab दबाएं।",
                "2. Ctrl + Arrow Keys से शब्द-दर-शब्द कर्सर घुमाएं।",
                "3. Ctrl + A से पूरा टेक्स्ट एक साथ चुनें।"
            ),
            advExample = "PDF से नोट्स बनाते समय Alt + Tab से 1 सेकंड में PDF और Notes के बीच स्विच कर सकते हैं।",
            advMistake = "माउस से एक-एक अक्षर चुनकर समय गंवाना — Ctrl + Shift + Arrow या ट्रिपल क्लिक से पूरा पैराग्राफ चुनें।",
            advRevision = listOf("Alt + Tab = खुले ऐप्स बदलना", "Ctrl + A = Select All", "Ctrl + F = पेज में शब्द खोजना"),
            advExercises = listOf("माउस का उपयोग किए बिना Alt + Tab और Ctrl + F का अभ्यास करें।", "टेक्स्ट पर डबल-क्लिक (शब्द) और ट्रिपल-क्लिक (पैराग्राफ) करके देखें।"),
            advQuiz = listOf(
                McqSeed("किसी दस्तावेज़ या वेबपेज में कोई विशेष शब्द खोजने का शॉर्टकट क्या है?", "Which shortcut finds a specific word on a page or document?", listOf("Ctrl + F", "Ctrl + H", "Alt + F4", "Win + E"), 0, "Ctrl + F (Find) से खोज बॉक्स खुलता है।"),
                McqSeed("खुले हुए प्रोग्राम्स के बीच तेज़ी से बदलने के लिए क्या दबाते हैं?", "Which shortcut switches between open applications?", listOf("Shift + Tab", "Alt + Tab", "Ctrl + Tab", "Esc + Tab"), 1, "Alt + Tab सभी खुले ऐप्स के बीच स्विच करता है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Home Row", "मध्य पंक्ति जहाँ उंगलियाँ टिकती हैं"),
                DigitalSkillTerm("Undo (Ctrl+Z)", "अंतिम गलती वापस सुधारना"),
                DigitalSkillTerm("Context Menu", "Right Click से खुलने वाला मेनू")
            ),
            visualCaptionHi = "Home Row (ASDF - JKL;) + शॉर्टकट कुंजियाँ (Ctrl+C / V / Z / F) + Left/Right Click"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.WINDOWS_OS,
            beginnerHi = "Windows एक ऑपरेटिंग सिस्टम है जो स्क्रीन पर Desktop (मुख्य स्क्रीन), Icons (ऐप चिह्न), Taskbar (नीचे की पट्टी) और Start Menu दिखाता है। Start Menu से आप कोई भी ऐप खोल सकते हैं या कंप्यूटर बंद कर सकते हैं।",
            beginnerEn = "Explore the Windows Desktop, Start Menu, Taskbar, Clock/Status tray, and window Maximize/Minimize buttons.",
            beginnerSteps = listOf(
                "1. स्क्रीन के नीचे बाईं ओर या बीच में Start बटन पर क्लिक करें।",
                "2. किसी भी विंडो के ऊपर दाएँ तीन बटन होते हैं: Minimize (—), Maximize (□) और Close (×)।",
                "3. File Explorer खोलने के लिए टास्कबार पर पीले फ़ोल्डर आइकन पर क्लिक करें।"
            ),
            beginnerExample = "जैसे पढ़ाई करते समय कैलकुलेटर छोटा (Minimize) करके टास्कबार में रख सकते हैं और ज़रूरत पड़ने पर फिर खोल सकते हैं।",
            beginnerMistake = "Minimize (—) और Close (×) को एक समझना — Close से काम बंद हो जाता है जबकि Minimize से वह नीचे टास्कबार में खुला रहता है।",
            beginnerRevision = listOf("Start Menu = सभी ऐप्स व पावर विकल्प", "Taskbar = नीचे की पट्टी", "Minimize विंडो को छिपाता है, बंद नहीं करता"),
            beginnerExercises = listOf("Start Menu खोलकर Notepad सर्च करें और खोलें।", "Minimize और Maximize बटन का अंतर करके देखें।"),
            beginnerQuiz = listOf(
                McqSeed("विंडो के ऊपरी दाएँ कोने में '—' (Minimize) बटन का क्या काम है?", "What does the Minimize (—) button do?", listOf("ऐप को टास्कबार में छोटा रखना", "फ़ाइल डिलीट करना", "कंप्यूटर बंद करना", "फ़ॉन्ट बड़ा करना"), 0, "Minimize ऐप को बंद किए बिना टास्कबार में छोटा कर देता है।"),
                McqSeed("Windows में सभी फ़ाइलें और ड्राइव देखने के लिए कौन-सा ऐप उपयोग होता है?", "Which built-in app browses files and drives in Windows?", listOf("Paint", "File Explorer", "Calculator", "Sound Recorder"), 1, "File Explorer (Win + E) से सभी फ़ाइलें और फ़ोल्डर दिखते हैं।")
            ),
            interHi = "मध्यम स्तर पर Snap Windows (एक साथ दो विंडो बाएँ और दाएँ रखना), Windows Settings (Display, Language, Wi-Fi), और Win + E (File Explorer) व Win + L (स्क्रीन लॉक) सीखें।",
            interEn = "Use Snap Layouts (Win + Left/Right) for split-screen study, system Settings, and Win+L screen lock.",
            interSteps = listOf(
                "1. एक विंडो चुनकर Win + Left Arrow दबाएं ताकि वह आधी स्क्रीन में आ जाए।",
                "2. दूसरी तरफ़ Notes या Calculator चुनकर एक साथ देखकर पढ़ाई करें।",
                "3. मेज़ से उठते समय Win + L दबाकर स्क्रीन लॉक करें।"
            ),
            interExample = "आधी स्क्रीन पर YouTube/Smart Study की कक्षा और आधी स्क्रीन पर नोट्स लिखना सबसे असरदार तरीका है।",
            interMistake = "सार्वजनिक या स्कूल कंप्यूटर को बिना Lock या Sign Out किए छोड़ देना।",
            interRevision = listOf("Win + Left/Right = Split Screen", "Win + E = File Explorer", "Win + L = Lock Screen"),
            interExercises = listOf("Win + Left/Right दबाकर दो विंडो एक साथ स्क्रीन पर सेट करें।", "Windows Settings में Time & Language सेक्शन देखें।"),
            interQuiz = listOf(
                McqSeed("कंप्यूटर को तुरंत लॉक करने का Windows शॉर्टकट क्या है?", "Which shortcut immediately locks a Windows PC?", listOf("Win + E", "Win + L", "Win + R", "Ctrl + L"), 1, "Win + L से तुरंत लॉक स्क्रीन आ जाती है।"),
                McqSeed("एक साथ स्क्रीन पर दो ऐप अगल-बगल रखने को क्या कहते हैं?", "What is placing two apps side by side in Windows called?", listOf("Snap Window", "Format Disk", "Defrag", "Safe Boot"), 0, "Snap (Win + Arrow) से दो विंडो आसानी से अगल-बगल सेट हो जाती हैं।")
            ),
            advHi = "उन्नत स्तर पर Virtual Desktops (Win + Ctrl + D), Clipboard History (Win + V), और Snipping Tool (Win + Shift + S) से स्क्रीनशॉट लेकर डिजिटल नोट्स में जोड़ना सीखें।",
            advEn = "Use Snipping Tool (Win+Shift+S), Clipboard History (Win+V), and Virtual Desktops for organized workflows.",
            advSteps = listOf(
                "1. स्क्रीन के किसी चित्र को काटकर कॉपी करने के लिए Win + Shift + S दबाएं।",
                "2. पहले कॉपी की गई कई चीज़ों को देखने के लिए Win + V (Clipboard History) चालू करें।",
                "3. पढ़ाई और प्रोजेक्ट के अलग कार्यक्षेत्र के लिए Virtual Desktop बनाएं।"
            ),
            advExample = "विज्ञान के किसी डायग्राम का स्क्रीनशॉट Win + Shift + S से लेकर सीधे अपने MS Word या PPT प्रोजेक्ट में पेस्ट करें।",
            advMistake = "पूरा स्क्रीनशॉट बार-बार लेना जबकि Snipping Tool केवल ज़रूरी हिस्सा साफ़ काट सकता है।",
            advRevision = listOf("Win + Shift + S = स्क्रीनशॉट स्निप", "Win + V = कॉपी इतिहास", "Win + Ctrl + D = नया वर्चुअल डेस्कटॉप"),
            advExercises = listOf("Win + Shift + S से किसी आइकन या लेख का छोटा स्क्रीनशॉट लें।", "Win + V दबाकर Clipboard History की जाँच करें।"),
            advQuiz = listOf(
                McqSeed("स्क्रीन के किसी चुने हुए हिस्से का स्क्रीनशॉट लेने का शॉर्टकट क्या है?", "Which shortcut captures a selected area screenshot in Windows?", listOf("Win + Shift + S", "Ctrl + Shift + A", "Alt + F1", "Win + Z"), 0, "Win + Shift + S से Snipping Tool खुलता है।"),
                McqSeed("पिछले कई कॉपी किए गए टेक्स्ट देखने के लिए कौन-सा शॉर्टकट काम आता है?", "Which shortcut opens Windows Clipboard History?", listOf("Win + C", "Win + V", "Ctrl + Shift + V", "Alt + V"), 1, "Win + V से हाल में कॉपी की गई सामग्री की सूची दिखती है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Desktop", "कंप्यूटर चालू होने पर दिखने वाली मुख्य स्क्रीन"),
                DigitalSkillTerm("Taskbar", "नीचे की पट्टी जहाँ खुले ऐप दिखते हैं"),
                DigitalSkillTerm("Snap Layout", "एक स्क्रीन पर दो विंडो अगल-बगल सेट करना")
            ),
            visualCaptionHi = "Desktop + Start Menu + Taskbar + Split-Screen Snap Layout"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.MS_WORD,
            beginnerHi = "MS Word एक Word Processor सॉफ्टवेयर है जिसका उपयोग निबंध, स्कूल प्रोजेक्ट, आवेदन पत्र और नोट्स टाइप करने व सजाने के लिए किया जाता है।",
            beginnerEn = "Create documents, adjust fonts, Bold/Italic/Underline, alignment, and save files safely.",
            beginnerSteps = listOf(
                "1. Blank Document खोलें और शीर्षक लिखें।",
                "2. Home टैब से Font, Size और Bold (Ctrl+B), Italic (Ctrl+I), Underline (Ctrl+U) लागू करें।",
                "3. Ctrl + S दबाकर दस्तावेज़ को सही नाम से Save करें।"
            ),
            beginnerExample = "प्रधानाचार्य को अवकाश पत्र लिखते समय शीर्षक Center Align और मुख्य पत्र Left Align रखें।",
            beginnerMistake = "शीर्षक को बीच में लाने के लिए बार-बार Spacebar दबाना — इसके लिए हमेशा Center Align (Ctrl+E) बटन का उपयोग करें।",
            beginnerRevision = listOf("Ctrl+B = Bold, Ctrl+I = Italic", "Ctrl+E = Center Align", "Ctrl+S = Save Document"),
            beginnerExercises = listOf("MS Word में अपना 5 पंक्तियों का परिचय लिखें और शीर्षक को Bold व Center Align करें।", "Document को .docx फॉर्मेट में सेव करें।"),
            beginnerQuiz = listOf(
                McqSeed("टेक्स्ट को गहरा (Bold) करने का कीबोर्ड शॉर्टकट क्या है?", "What is the keyboard shortcut to make text Bold?", listOf("Ctrl + D", "Ctrl + B", "Ctrl + L", "Ctrl + G"), 1, "Ctrl + B टेक्स्ट को Bold करता है।"),
                McqSeed("शीर्षक को पेज के बिल्कुल बीच (Center) में लाने का शॉर्टकट क्या है?", "Which shortcut centers aligned text in MS Word?", listOf("Ctrl + C", "Ctrl + M", "Ctrl + E", "Ctrl + K"), 2, "Ctrl + E से पैराग्राफ Center Align होता है।")
            ),
            interHi = "मध्यम स्तर पर Bullet/Numbered Lists, Insert Table (सारणी), Page Margins, Header/Footer और Page Numbers जोड़ना सीखें ताकि आपका स्कूल असाइनमेंट पेशेवर दिखे।",
            interEn = "Format structured lists, insert tables, set page margins, and add headers, footers & page numbers.",
            interSteps = listOf(
                "1. मुख्य बिंदुओं के लिए Bullets या 1, 2, 3 Numbering चुनें।",
                "2. समय-सारणी या तुलना के लिए Insert -> Table से रो और कॉलम डालें।",
                "3. Insert -> Page Number से हर पृष्ठ पर संख्या डालें।"
            ),
            interExample = "विज्ञान प्रोजेक्ट में 'धातु और अधातु में अंतर' दिखाने के लिए 2-कॉलम वाली Table बनाना बहुत साफ़ दिखता है।",
            interMistake = "टेबल बनाने के बजाय डैश (-) और स्पेस से कॉलम बनाना — इससे प्रिंट करते समय लाइनें टेढ़ी हो जाती हैं।",
            interRevision = listOf("Insert -> Table = तुलना चार्ट", "Header/Footer = हर पेज के ऊपर/नीचे", "Line Spacing 1.15 या 1.5 पढ़ने में साफ़ रहता है"),
            interExercises = listOf("3 कॉलम और 4 पंक्तियों की एक Time Table बनाएं।", "पेज के नीचे Page Number जोड़ें।"),
            interQuiz = listOf(
                McqSeed("प्रोजेक्ट के हर पेज के सबसे ऊपरी हिस्से में पाठ का नाम दिखाने के लिए क्या उपयोग करें?", "Which feature shows a title at the top of every printed page?", listOf("Footnote", "Header", "WordArt", "Drop Cap"), 1, "Header हर पृष्ठ के शीर्ष पर दोहराया जाता है।"),
                McqSeed("अंतर या समय-सारणी दिखाने का सबसे साफ़ तरीका क्या है?", "What is the cleanest way to display comparisons or timetables in Word?", listOf("कई बार Spacebar दबाना", "Insert -> Table का उपयोग", "अक्षर छोटे करना", "Caps Lock चालू करना"), 1, "Table डेटा को पंक्तियों और स्तंभों में व्यवस्थित रखती है।")
            ),
            advHi = "उन्नत स्तर पर Heading Styles (Heading 1, Heading 2), Automatic Table of Contents (विषय-सूची), Spell Check (F7) और Export as PDF सीखें ताकि किसी भी डिवाइस पर फ़ॉर्मेटिंग न बिगड़े।",
            advEn = "Apply Heading Styles, generate an automatic Table of Contents, run Spelling/Grammar check, and export clean PDFs.",
            advSteps = listOf(
                "1. अध्याय शीर्षकों पर Heading 1 और उप-शीर्षकों पर Heading 2 स्टाइल लगाएं।",
                "2. References -> Table of Contents पर क्लिक कर ऑटोमैटिक विषय-सूची बनाएं।",
                "3. File -> Save As / Export -> PDF चुनकर शेयर करने योग्य PDF बनाएं।"
            ),
            advExample = "10 पन्नों के प्रोजेक्ट रिपोर्ट को भेजने से पहले PDF में एक्सपोर्ट करने से मोबाइल और कंप्यूटर दोनों पर वही लेआउट खुलता है।",
            advMistake = "Word फ़ाइल (.docx) बिना PDF बनाए भेजना — दूसरे फ़ोन में फ़ॉन्ट या पेज ब्रेक बदल सकता है।",
            advRevision = listOf("Heading Styles से Table of Contents बनता है", "F7 = Spelling Check", "PDF = प्रिंट व शेयर करने के लिए सर्वोत्तम"),
            advExercises = listOf("Heading 1 और Heading 2 लगाकर 2 सेक्शन लिखें और Table of Contents जोड़ें।", "दस्तावेज़ को PDF के रूप में एक्सपोर्ट करें।"),
            advQuiz = listOf(
                McqSeed("दूसरे डिवाइस पर लेआउट न बिगड़े इसके लिए डॉक्यूमेंट किस फॉर्मेट में भेजना चाहिए?", "Which format preserves exact layout across all devices?", listOf(".txt", ".pdf", ".tmp", ".bat"), 1, "PDF (Portable Document Format) हर डिवाइस पर एक समान दिखता है।"),
                McqSeed("Automatic Table of Contents बनाने के लिए पहले क्या लगाना ज़रूरी है?", "What must be applied to titles before generating an automatic Table of Contents?", listOf("Heading Styles", "Highlight Color", "Text Shadow", "Page Border"), 0, "Heading 1/2 Styles के आधार पर ही Word विषय-सूची बनाता है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Alignment", "टेक्स्ट को बाएँ, दाएँ या बीच में जमाना"),
                DigitalSkillTerm("Table", "Row और Column की व्यवस्थित ग्रिड"),
                DigitalSkillTerm("PDF Export", "अपरिवर्तनीय प्रिंट-रेडी फाइल बनाना")
            ),
            visualCaptionHi = "Header + Heading 1 + Table + Bullet List + Page Number (Footer)"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.MS_EXCEL,
            beginnerHi = "MS Excel एक Spreadsheet प्रोग्राम है जो Rows (1, 2, 3...) और Columns (A, B, C...) से मिलकर बने खानों यानी Cells (जैसे A1, B2) में अंकों और डेटा का हिसाब रखता है।",
            beginnerEn = "Understand Excel Workbooks, Rows, Columns, Cell Addresses (A1, B2), and basic data entry.",
            beginnerSteps = listOf(
                "1. हर कॉलम का नाम अक्षर (A, B, C) और पंक्ति का नाम संख्या (1, 2, 3) होता है।",
                "2. जहाँ कॉलम B और पंक्ति 3 मिलते हैं, उस सेल का पता B3 होता है।",
                "3. पहले कॉलम में विषय और दूसरे कॉलम में प्राप्तांक भरें।"
            ),
            beginnerExample = "एक छात्र की अंकतालिका: A1='Subject', B1='Marks'; A2='Science', B2=88।",
            beginnerMistake = "अंकों के साथ उसी सेल में 'marks' लिख देना (जैसे '88 marks') — इससे Excel उसे संख्या नहीं टेक्स्ट मानता है और जोड़ नहीं पाता!",
            beginnerRevision = listOf("Row = आड़ी पंक्ति (1,2,3)", "Column = खड़ा स्तंभ (A,B,C)", "Cell = दोनों का मिलन बिंदु (जैसे C4)"),
            beginnerExercises = listOf("5 विषयों के नाम और अंक अलग-अलग कॉलम में दर्ज करें।", "C5 और D2 सेल की स्थिति की पहचान करें।"),
            beginnerQuiz = listOf(
                McqSeed("Excel में कॉलम D और पंक्ति 5 के मिलन वाले सेल का पता क्या होगा?", "What is the cell address at Column D and Row 5?", listOf("5D", "D5", "D-5", "Row5ColD"), 1, "Excel सेल एड्रेस में पहले कॉलम अक्षर और फिर पंक्ति संख्या आती है: D5।"),
                McqSeed("गणना करने वाले सेल में केवल क्या लिखना चाहिए?", "What should you enter in a cell used for numeric calculations?", listOf("केवल शुद्ध संख्या जैसे 88", "88 अंक", "88/100 टेक्स्ट", "अस्सी आठ"), 0, "शुद्ध संख्या दर्ज करने पर ही Excel जोड़ या औसत की गणना कर पाता है।")
            ),
            interHi = "मध्यम स्तर पर Excel Formulas सीखें! Excel में हर फ़ॉर्मूला '=' चिह्न से शुरू होता है। कुल जोड़ के लिए `=SUM(B2:B6)`, औसत के लिए `=AVERAGE(B2:B6)`, और अधिकतम/न्यूनतम के लिए `=MAX` व `=MIN` उपयोग करें।",
            interEn = "Write essential formulas starting with '=': SUM, AVERAGE, MIN, MAX, and COUNT.",
            interSteps = listOf(
                "1. जिस सेल में उत्तर चाहिए वहाँ क्लिक करके सबसे पहले `=` टाइप करें।",
                "2. कुल योग के लिए `=SUM(B2:B6)` लिखकर Enter दबाएं।",
                "3. प्रतिशत या औसत के लिए `=AVERAGE(B2:B6)` का प्रयोग करें।"
            ),
            interExample = "यदि B2 से B6 में 5 विषयों के अंक हैं, तो `=SUM(B2:B6)` पल भर में कुल अंक बता देगा — और कोई अंक बदलने पर उत्तर अपने-आप अपडेट हो जाएगा!",
            interMistake = "फ़ॉर्मूले के आगे `=` लगाना भूल जाना — बिना `=` के Excel उसे साधारण शब्द मान लेता है।",
            interRevision = listOf("हर फ़ॉर्मूला `=` से शुरू होता है", "SUM(range) = जोड़", "AVERAGE(range) = औसत"),
            interExercises = listOf("5 अंकों की सूची बनाकर SUM और AVERAGE फ़ॉर्मूला लगाएं।", "एक अंक बदलकर देखें कि कुल योग कैसे तुरंत बदलता है।"),
            interQuiz = listOf(
                McqSeed("MS Excel में कोई भी फ़ॉर्मूला किस चिह्न से शुरू होता है?", "Which symbol must every MS Excel formula start with?", listOf("#", "=", "@", "$"), 1, "Excel में हर फ़ॉर्मूला बराबर (`=`) चिह्न से शुरू होता है।"),
                McqSeed("B2 से B6 तक की सभी संख्याओं को जोड़ने का सही फ़ॉर्मूला क्या है?", "Which formula adds values from cell B2 to B6?", listOf("SUM(B2:B6)", "=ADD(B2-B6)", "=SUM(B2:B6)", "=TOTAL(B2:B6)"), 2, "`=SUM(B2:B6)` सही सिंटैक्स है।")
            ),
            advHi = "उन्नत स्तर पर Data Sorting (A–Z / बड़े से छोटे), Filter (केवल पास या विशिष्ट कक्षा देखना), `=IF(B2>=33,\"Pass\",\"Fail\")` कंडीशनल लॉजिक और Bar/Column Chart बनाना सीखें।",
            advEn = "Apply Sorting, Filtering, IF conditional logic, and generate Column/Pie Charts from data.",
            advSteps = listOf(
                "1. परिणाम निकालने के लिए `=IF(C2>=33, \"Pass\", \"Needs Revision\")` का उपयोग करें।",
                "2. डेटा को बढ़ते/घटते क्रम में जमाने के लिए Data -> Sort चुनें।",
                "3. डेटा चुनकर Insert -> Chart से ग्राफ़ बनाएं।"
            ),
            advExample = "मासिक खर्च या परीक्षा अंकों का Column Chart बनाकर तुरंत देखा जा सकता है कि किस विषय में अधिक मेहनत करनी है।",
            advMistake = "Sort करते समय केवल एक कॉलम चुन लेना — हमेशा पूरी टेबल चुनें वरना छात्रों के नाम और अंक आपस में बदल सकते हैं!",
            advRevision = listOf("IF = शर्त के आधार पर परिणाम", "Filter = केवल ज़रूरी पंक्तियाँ दिखाना", "Insert -> Chart = डेटा विज़ुअलाइज़ेशन"),
            advExercises = listOf("IF फ़ॉर्मूला से Pass/Review स्तंभ बनाएं।", "विषयवार अंकों का एक Bar Chart तैयार करें।"),
            advQuiz = listOf(
                McqSeed("शर्त के आधार पर 'Pass' या 'Fail' दिखाने के लिए कौन-सा Excel फ़ंक्शन उपयोगी है?", "Which Excel function outputs 'Pass' or 'Fail' based on a condition?", listOf("=SUM()", "=IF()", "=LEN()", "=NOW()"), 1, "`=IF(शर्त, सही_उत्तर, गलत_उत्तर)` तार्किक निर्णय लेता है।"),
                McqSeed("डेटा को केवल एक शर्त के अनुसार (जैसे केवल Science विषय) देखने के लिए क्या उपयोग होता है?", "Which tool displays only rows matching a condition?", listOf("Filter", "Wrap Text", "Merge Cells", "Zoom"), 0, "Filter से चुनिंदा मानदंड वाले रिकॉर्ड्स ही स्क्रीन पर दिखते हैं।")
            ),
            terms = listOf(
                DigitalSkillTerm("Cell Range (B2:B6)", "B2 से B6 तक लगातार सेलों का समूह"),
                DigitalSkillTerm("Formula", "`=` से शुरू होने वाला गणना नियम"),
                DigitalSkillTerm("Sort & Filter", "डेटा को क्रमबद्ध करना व छांटना")
            ),
            visualCaptionHi = "Columns (A, B, C) × Rows (1, 2, 3) -> Cell Address + `=SUM(B2:B5)`"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.MS_POWERPOINT,
            beginnerHi = "MS PowerPoint से हम सुंदर Presentation Slides बनाते हैं ताकि कक्षा में किसी विषय (जैसे सौर मंडल या जल संरक्षण) को चित्रों और छोटे बिंदुओं के माध्यम से समझाया जा सके।",
            beginnerEn = "Design clear presentation slides with Title Slide, Title and Content layout, and concise bullets.",
            beginnerSteps = listOf(
                "1. पहली स्लाइड (Title Slide) पर विषय का नाम और अपना नाम लिखें।",
                "2. New Slide (Ctrl+M) से अगली स्लाइड जोड़ें।",
                "3. स्लाइड पर लंबे पैराग्राफ के बजाय 3–5 छोटे बिंदु लिखें।"
            ),
            beginnerExample = "सौर मंडल की प्रस्तुति में पहली स्लाइड पर शीर्षक, दूसरी पर ग्रहों की सूची, और तीसरी पर पृथ्वी के बारे में 4 बिंदु रखें।",
            beginnerMistake = "स्लाइड को किताब के पन्ने की तरह पूरे लंबे पैराग्राफ से भर देना — स्लाइड पढ़ने के लिए नहीं, समझाने के लिए होती है!",
            beginnerRevision = listOf("Ctrl + M = नई स्लाइड", "प्रति स्लाइड 4–5 छोटे बिंदु पर्याप्त", "बड़ा व साफ़ फ़ॉन्ट (कम से कम 24pt)"),
            beginnerExercises = listOf("3 स्लाइड की एक छोटी प्रस्तुति बनाएं: शीर्षक, मुख्य बिंदु और धन्यवाद स्लाइड।", "Slide Layout बदलकर 'Two Content' आज़माएं।"),
            beginnerQuiz = listOf(
                McqSeed("PowerPoint में नई स्लाइड जोड़ने का कीबोर्ड शॉर्टकट क्या है?", "What is the shortcut to insert a new slide in PowerPoint?", listOf("Ctrl + N", "Ctrl + M", "Ctrl + S", "Ctrl + D"), 1, "Ctrl + M नई स्लाइड जोड़ता है, जबकि Ctrl + N नई प्रेजेंटेशन फ़ाइल खोलता है।"),
                McqSeed("एक अच्छी प्रेजेंटेशन स्लाइड कैसी होनी चाहिए?", "How should content on a good presentation slide look?", listOf("छोटे मुख्य बिंदु व स्पष्ट चित्र", "पूरा निबंध छोटे अक्षरों में", "चमकते 10 रंग एक साथ", "बिना शीर्षक के केवल अंक"), 0, "संक्षिप्त बुलेट पॉइंट्स और साफ चित्र दर्शकों को जल्दी समझ आते हैं।")
            ),
            interHi = "मध्यम स्तर पर Design Themes, Picture/Shape जोड़ना, और F5 दबाकर Slide Show (पूरी स्क्रीन पर प्रस्तुति) चलाना सीखें।",
            interEn = "Apply cohesive Themes, insert shapes/diagrams, and present full-screen using F5 / Shift+F5.",
            interSteps = listOf(
                "1. Design टैब से एक शांत, पठनीय थीम चुनें (हल्की पृष्ठभूमि पर गहरा अक्षर)।",
                "2. Insert -> Pictures/Shapes से आरेख या फ़्लोचार्ट जोड़ें।",
                "3. शुरुआत से चलाने के लिए F5 और वर्तमान स्लाइड से चलाने के लिए Shift+F5 दबाएं।"
            ),
            interExample = "पीले रंग की पृष्ठभूमि पर सफ़ेद अक्षर दूर से नहीं दिखते; नीली पृष्ठभूमि पर सफ़ेद या सफ़ेद पर गहरा नीला अक्षर बहुत साफ़ दिखता है।",
            interMistake = "हल्की पृष्ठभूमि पर हल्का फ़ॉन्ट रंग चुनना (कम कॉन्ट्रास्ट) जिससे पिछली बेंच से अक्षर न दिखें।",
            interRevision = listOf("F5 = Slide Show शुरू से", "Shift+F5 = वर्तमान स्लाइड से", "उच्च रंग कॉन्ट्रास्ट हमेशा ज़रूरी"),
            interExercises = listOf("दो आकृतियों (Shapes) और तीर (Arrow) से जल चक्र का आरेख बनाएं।", "F5 से Slide Show चलाकर Arrow Keys से आगे-पीछे जाएं।"),
            interQuiz = listOf(
                McqSeed("PowerPoint Slide Show को पहली स्लाइड से शुरू करने की कुंजी क्या है?", "Which key starts Slide Show from the beginning?", listOf("F1", "F5", "F7", "F12"), 1, "F5 पहली स्लाइड से पूर्ण-स्क्रीन Slide Show शुरू करता है।"),
                McqSeed("स्लाइड पर अक्षर साफ़ पढ़ने के लिए क्या सबसे ज़रूरी है?", "What ensures text on a slide is easily readable?", listOf("उच्च रंग कॉन्ट्रास्ट (Contrast)", "सबसे छोटा 8pt फ़ॉन्ट", "हर शब्द अलग रंग में", "बहुत सारे एनीमेशन"), 0, "हल्के बैकग्राउंड पर गहरा टेक्स्ट या गहरे पर सफ़ेद टेक्स्ट स्पष्ट दिखता है।")
            ),
            advHi = "उन्नत स्तर पर Slide Transitions (स्लाइड बदलने का हल्का प्रभाव), Animations (बिंदुओं को क्रम से दिखाना), Speaker Notes और Handout PDF एक्सपोर्ट सीखें।",
            advEn = "Use subtle Transitions, sequential Animations, Speaker Notes, and export presentation PDFs.",
            advSteps = listOf(
                "1. Transitions टैब से सभी स्लाइडों पर एक सरल Fade या Push प्रभाव लगाएं।",
                "2. मुख्य बिंदुओं पर क्रमशः Appear एनीमेशन लगाएं ताकि हर बिंदु बोलते समय आए।",
                "3. File -> Export -> Create PDF से छात्रों को बांटने योग्य नोट्स बनाएं।"
            ),
            advExample = "प्रश्नों के उत्तर स्लाइड पर एनीमेशन लगाने से पहले प्रश्न दिखता है और क्लिक करने पर उत्तर सामने आता है!",
            advMistake = "हर अक्षर या शब्द पर उछलने-घूमने वाले भारी एनीमेशन लगाना — इससे प्रस्तुति धीमी और ध्यान भटकाने वाली हो जाती है।",
            advRevision = listOf("Transition = एक स्लाइड से दूसरी पर जाना", "Animation = स्लाइड के अंदर ऑब्जेक्ट की गति", "सरल और कम एनीमेशन हमेशा पेशेवर होते हैं"),
            advExercises = listOf("अपनी 3 स्लाइड वाली प्रस्तुति में Fade Transition जोड़ें।", "नीचे Speaker Notes में 2 लाइन का बोलने का नोट लिखें।"),
            advQuiz = listOf(
                McqSeed("एक स्लाइड से दूसरी स्लाइड पर जाते समय दिखने वाले प्रभाव को क्या कहते हैं?", "What is the visual effect when moving from one slide to the next?", listOf("Slide Transition", "Hyperlink", "Crop", "Alignment"), 0, "Slide Transition स्लाइड बदलने के प्रभाव को कहते हैं।"),
                McqSeed("प्रेजेंटेशन में एनीमेशन का उपयोग कैसा होना चाहिए?", "How should animations be used in an educational presentation?", listOf("सीमित, शांत और क्रमबद्ध", "हर वाक्य पर तेज़ घूमने वाला", "ध्वनि प्रभाव के साथ हर अक्षर पर", "केवल लाल रंग में"), 0, "सीमित और शांत एनीमेशन ध्यान केंद्रित रखते हैं।")
            ),
            terms = listOf(
                DigitalSkillTerm("Slide Layout", "शीर्षक, टेक्स्ट व चित्र का ढांचा"),
                DigitalSkillTerm("Transition", "स्लाइड बदलने का प्रभाव"),
                DigitalSkillTerm("Slide Show (F5)", "पूर्ण स्क्रीन प्रस्तुति मोड")
            ),
            visualCaptionHi = "Title Slide -> Bullet Content (4–5 lines) + Diagram -> Slide Show (F5)"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.FILES_FOLDERS,
            beginnerHi = "कंप्यूटर में हर काम एक File के रूप में सेव होता है (जैसे Notes.pdf, Photo.jpg), और एक जैसी फ़ाइलों को एक साथ व्यवस्थित रखने के डिब्बे को Folder कहते हैं।",
            beginnerEn = "Understand Files vs Folders, creating a folder, renaming safely, and Recycle Bin basics.",
            beginnerSteps = listOf(
                "1. खाली जगह पर Right Click -> New -> Folder चुनें या Ctrl+Shift+N दबाएं।",
                "2. फ़ोल्डर का स्पष्ट नाम रखें जैसे 'Class8_Science'।",
                "3. नाम बदलने के लिए फ़ाइल चुनकर F2 (Rename) दबाएं।"
            ),
            beginnerExample = "जैसे स्कूल बैग में अलग-अलग विषयों की कॉपियाँ होती हैं, वैसे ही Documents में Maths, Science और Hindi फ़ोल्डर बनाएं।",
            beginnerMistake = "सभी फ़ाइलें Desktop या Downloads पर बिखरी छोड़ देना — इससे ज़रूरी नोट्स समय पर नहीं मिलते।",
            beginnerRevision = listOf("Ctrl + Shift + N = नया फ़ोल्डर", "F2 = Rename (नाम बदलना)", "Delete की हुई फ़ाइल पहले Recycle Bin में जाती है"),
            beginnerExercises = listOf("Documents में 'SmartStudy_Notes' नाम का एक फ़ोल्डर और उसके अंदर 'Science' सब-फ़ोल्डर बनाएं।", "F2 दबाकर एक फ़ोल्डर का नाम बदलकर देखें।"),
            beginnerQuiz = listOf(
                McqSeed("Windows में नया फ़ोल्डर बनाने का शॉर्टकट क्या है?", "What is the shortcut to create a new folder in Windows?", listOf("Ctrl + Shift + N", "Ctrl + F", "Alt + N", "Win + F"), 0, "Ctrl + Shift + N से तुरंत नया फ़ोल्डर बनता है।"),
                McqSeed("कंप्यूटर में हटाई गई (Deleted) फ़ाइल सामान्यतः पहले कहाँ जाती है?", "Where does a normally deleted file go first in Windows?", listOf("Recycle Bin", "Control Panel", "Taskbar", "Browser"), 0, "सामान्य Delete करने पर फ़ाइल Recycle Bin में जाती है जहाँ से उसे Restore किया जा सकता है।")
            ),
            interHi = "मध्यम स्तर पर Copy vs Move (Cut) का अंतर और File Extensions (.pdf, .docx, .jpg, .mp4, .zip) की पहचान सीखें।",
            interEn = "Differentiate Copy (Ctrl+C) vs Move/Cut (Ctrl+X) and recognize common file extensions.",
            interSteps = listOf(
                "1. फ़ाइल की दूसरी प्रति बनाने के लिए Copy (Ctrl+C) + Paste (Ctrl+V) करें।",
                "2. फ़ाइल को एक जगह से हटाकर दूसरी जगह ले जाने के लिए Cut (Ctrl+X) + Paste (Ctrl+V) करें।",
                "3. नाम के बाद बिंदु (.) वाला हिस्सा Extension होता है जैसे .pdf (दस्तावेज़), .jpg (चित्र)।"
            ),
            interExample = "Downloads से असाइनमेंट को हटाकर Study फ़ोल्डर में रखने के लिए Cut (Ctrl+X) करें ताकि दो डुप्लिकेट न बनें।",
            interMistake = "फ़ाइल Rename करते समय डॉट के बाद वाला Extension (.pdf/.docx) बदल देना — इससे फ़ाइल खुलना बंद हो सकती है!",
            interRevision = listOf("Ctrl+X = Move (Cut)", ".pdf / .docx = दस्तावेज़", ".jpg / .png = चित्र, .mp4 = वीडियो"),
            interExercises = listOf("अपने Downloads फ़ोल्डर में 3 अलग-अलग Extension वाली फ़ाइलों की पहचान करें।", "एक टेस्ट टेक्स्ट फ़ाइल को Copy और Cut करके अंतर देखें।"),
            interQuiz = listOf(
                McqSeed("फ़ाइल को एक फ़ोल्डर से हटाकर दूसरे में ले जाने (Move) के लिए क्या उपयोग होता है?", "Which shortcut cuts/moves a file to another folder?", listOf("Ctrl + C", "Ctrl + X", "Ctrl + P", "Ctrl + B"), 1, "Ctrl + X (Cut) और Ctrl + V (Paste) से फ़ाइल स्थानांतरित होती है।"),
                McqSeed("इनमें से कौन-सा फ़ाइल एक्सटेंशन एक चित्र (Image) को दर्शाता है?", "Which file extension represents an image file?", listOf(".mp3", ".jpg", ".docx", ".xlsx"), 1, ".jpg या .png चित्र (Image) फ़ाइलें होती हैं।")
            ),
            advHi = "उन्नत स्तर पर Folder Hierarchy (कक्षा -> विषय -> अध्याय), ZIP Compression (कई फ़ाइलों को एक छोटा .zip पैक बनाना) और Search Filters (`*.pdf`) सीखें।",
            advEn = "Design clean folder trees, create/extract .zip archives, and search files using wildcard filters.",
            advSteps = listOf(
                "1. पदानुक्रम (Hierarchy) अपनाएं: SmartStudy -> Class_8 -> Science -> Ch01_Force.pdf।",
                "2. कई नोट्स भेजने के लिए सबको चुनें -> Right Click -> Compress to ZIP file।",
                "3. File Explorer के Search बॉक्स में `*.pdf` लिखकर केवल PDF फ़ाइलें खोजें।"
            ),
            advExample = "प्रोजेक्ट के 8 चित्र और 2 PDF एक साथ ईमेल करने के बजाय एक ZIP फ़ाइल बनाकर भेजना तेज़ और आसान है।",
            advMistake = "ZIP फ़ाइल के अंदर से सीधे फ़ाइल संपादित करके सेव करना भूल जाना — हमेशा पहले 'Extract All' करें।",
            advRevision = listOf("Hierarchy = मुख्य -> उप-फ़ोल्डर व्यवस्था", "ZIP = फ़ाइलों का संपीड़ित पैकेट", "`*.pdf` केवल PDF दिखाता है"),
            advExercises = listOf("3 सैंपल फ़ाइलों को चुनकर एक ZIP फ़ाइल बनाएं और फिर नए फ़ोल्डर में Extract करें।", "Search बॉक्स में `*.pdf` चलाकर देखें।"),
            advQuiz = listOf(
                McqSeed("कई फ़ाइलों को एक साथ जोड़कर छोटा पैकेट बनाने को क्या कहते हैं?", "What is bundling and shrinking multiple files into one archive called?", listOf("ZIP Compression", "Formatting", "Booting", "Bookmarking"), 0, "ZIP Compression से फ़ाइल आकार घटता है और शेयर करना आसान होता है।"),
                McqSeed("फ़ोल्डर में केवल PDF फ़ाइलें खोजने के लिए Search में क्या टाइप करेंगे?", "What wildcard search finds only PDF files?", listOf("*.pdf", "pdf//", "#pdf", "all:pdf"), 0, "`*.pdf` से उस फ़ोल्डर की सभी PDF फ़ाइलें दिखती हैं।")
            ),
            terms = listOf(
                DigitalSkillTerm("File Extension", "फ़ाइल के प्रकार की पहचान (.pdf, .jpg)"),
                DigitalSkillTerm("Folder Hierarchy", "मुख्य व उप-फ़ोल्डर का क्रम"),
                DigitalSkillTerm("ZIP Archive", "संकुचित फ़ाइल पैकेट")
            ),
            visualCaptionHi = "SmartStudy -> Class 8 -> Science -> Notes.pdf / Diagram.png"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.INTERNET_GOOGLE_SEARCH,
            beginnerHi = "इंटरनेट दुनिया भर के कंप्यूटर और सर्वर का नेटवर्क है। Google Search इंजन किसी विषय पर जानकारी, वेबसाइट और शैक्षणिक सामग्री सेकंडों में ढूंढने में मदद करता है।",
            beginnerEn = "Understand how the Internet connects devices and how to perform clear keyword-based Google searches.",
            beginnerSteps = listOf(
                "1. ब्राउज़र खोलकर Google सर्च बार में पूरा प्रश्न या मुख्य शब्द लिखें।",
                "2. सामान्य शब्दों के बजाय स्पष्ट शब्द लिखें, जैसे 'NCERT Class 8 Force and Pressure notes'।",
                "3. परिणामों में ऊपर के 'Sponsored / Ad' को छोड़कर विश्वसनीय शैक्षणिक लिंक खोलें।"
            ),
            beginnerExample = "'विज्ञान' लिखने के बजाय 'Class 8 Science Microorganisms summary in Hindi' खोजने पर बिल्कुल सटीक परिणाम मिलते हैं।",
            beginnerMistake = "पहला विज्ञापन (Sponsored) लिंक या बिना देखे किसी अज्ञात वेबसाइट पर क्लिक कर देना।",
            beginnerRevision = listOf("स्पष्ट Keywords = बेहतर परिणाम", "Sponsored/Ad लिंक पर ध्यान दें", "सरकारी साइट (.gov.in / .nic.in) सबसे विश्वसनीय"),
            beginnerExercises = listOf("Google में 'NCERT official textbook portal' खोजें और URL देखें।", "दो अलग-अलग शब्दों से खोज करके परिणामों की तुलना करें।"),
            beginnerQuiz = listOf(
                McqSeed("भारत की आधिकारिक सरकारी वेबसाइटों के पते के अंत में सामान्यतः क्या होता है?", "What domain ending do official Indian government websites usually have?", listOf(".gov.in या .nic.in", ".fun", ".xyz", ".game"), 0, "अधिकारिक सरकारी पोर्टल .gov.in या .nic.in डोमेन का उपयोग करते हैं।"),
                McqSeed("अच्छे Search परिणाम पाने के लिए क्या करना चाहिए?", "How do you get accurate Google search results?", listOf("सटीक मुख्य शब्द (Keywords) व कक्षा लिखें", "केवल एक अक्षर टाइप करें", "पासवर्ड टाइप करें", "बिना पढ़े पहले विज्ञापन पर क्लिक करें"), 0, "कक्षा, विषय और टॉपिक लिखने से सटीक शैक्षणिक परिणाम आते हैं।")
            ),
            interHi = "मध्यम स्तर पर Google Search Operators का जादू सीखें: कोट्स `\"exact phrase\"`, `site:.gov.in` (केवल सरकारी वेबसाइट से खोजना), और `filetype:pdf` (केवल PDF किताब या फॉर्म खोजना)।",
            interEn = "Use exact phrase quotes, site:.gov.in, and filetype:pdf operators to locate official documents fast.",
            interSteps = listOf(
                "1. छात्रवृत्ति जानकारी के लिए खोजें: `NMMS Bihar site:.gov.in`।",
                "2. किसी अध्याय की PDF के लिए लिखें: `Force and Pressure NCERT filetype:pdf`।",
                "3. सटीक वाक्यांश खोजने के लिए उसे `\"...\"` में बंद करें।"
            ),
            interExample = "`NSP scholarship guidelines filetype:pdf site:.gov.in` लिखने से फर्जी ब्लॉग गायब हो जाएंगे और सीधे आधिकारिक PDF दिखेगी!",
            interMistake = "नकली छात्रवृत्ति ब्लॉग्स पर लिखी तारीख को सच मान लेना — हमेशा `site:.gov.in` से आधिकारिक पुष्टि करें।",
            interRevision = listOf("site:.gov.in = केवल सरकारी स्रोत", "filetype:pdf = केवल PDF दस्तावेज़", "\"शब्द\" = बिल्कुल वैसा ही वाक्य"),
            interExercises = listOf("Google में `NMMS scholarship site:.gov.in` चलाकर परिणाम देखें।", "`NCERT science syllabus filetype:pdf` आज़माएं।"),
            interQuiz = listOf(
                McqSeed("केवल सरकारी वेबसाइटों से जानकारी खोजने के लिए कौन-सा Google Operator उपयोगी है?", "Which search operator restricts results to Indian government sites?", listOf("site:.gov.in", "color:blue", "open:govt", "fast:.gov"), 0, "`site:.gov.in` केवल .gov.in वेबसाइटों के परिणाम दिखाता है।"),
                McqSeed("सर्च में केवल PDF फाइलें खोजने के लिए क्या जोड़ा जाता है?", "Which operator searches specifically for PDF files?", listOf("type=doc", "filetype:pdf", "make:pdf", "read:pdf"), 1, "`filetype:pdf` से सीधे PDF परिणाम प्राप्त होते हैं।")
            ),
            advHi = "उन्नत स्तर पर Information Fact-Checking (तथ्यों की जांच), Images/Tools फ़िल्टर (Time: Past Year) और ऑनलाइन पढ़ते समय कॉपीराइट व स्रोत उल्लेख (Citation) का नैतिक नियम सीखें।",
            advEn = "Evaluate source credibility, filter results by date, and practice ethical citation without plagiarism.",
            advSteps = listOf(
                "1. Tools -> Any time -> Past Year चुनकर ताज़ा परीक्षा नियम ही पढ़ें।",
                "2. किसी खबर या योजना की पुष्टि कम से कम दो आधिकारिक स्रोतों से करें।",
                "3. प्रोजेक्ट में जानकारी लेते समय अपने शब्दों में लिखें और स्रोत का नाम दें।"
            ),
            advExample = "पिछले साल की छात्रवृत्ति अंतिम तिथि देखकर भ्रमित न हों — Tools से 'Past Month' या आधिकारिक नोटिस की तारीख देखें।",
            advMistake = "सोशल मीडिया पर वायरल अनजान लिंक या पुराने 2021 के पोस्ट को आज का मान लेना।",
            advRevision = listOf("Tools -> Time Filter = ताज़ा जानकारी", "स्रोत की तिथि व लेखक हमेशा जांचें", "Copy-Paste नहीं, अपने शब्दों में लिखें"),
            advExercises = listOf("किसी एक विज्ञान तथ्य को 2 विश्वसनीय वेबसाइटों से सत्यापित करें।", "Search Tools में जाकर 'Past Year' फ़िल्टर लगाएं।"),
            advQuiz = listOf(
                McqSeed("ताज़ा परीक्षा तिथियाँ देखने के लिए Google Search में कौन-सा फ़िल्टर मदद करता है?", "Which Google Search filter helps find recent exam updates?", listOf("Tools -> Time (Past Month/Year)", "Font Size", "Incognito only", "Dark Mode"), 0, "Time फ़िल्टर से केवल हाल में प्रकाशित अपडेट दिखते हैं।"),
                McqSeed("किसी ऑनलाइन प्रोजेक्ट में जानकारी इस्तेमाल करते समय क्या सही है?", "What is ethical when using online study sources for a project?", listOf("अपने शब्दों में समझकर लिखना व स्रोत बताना", "बिना पढ़े पूरा कॉपी करना", "फ़र्ज़ी नाम लिखना", "अज्ञात अफवाह फैलाना"), 0, "समझकर अपने शब्दों में लिखना और स्रोत का उल्लेख करना सही शैक्षणिक आचरण है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Keyword", "सर्च में लिखा गया मुख्य शब्द"),
                DigitalSkillTerm("Search Operator", "site: या filetype: जैसे विशेष कमांड"),
                DigitalSkillTerm("Fact-Check", "जानकारी की सत्यता की पुष्टि")
            ),
            visualCaptionHi = "सही Keyword + site:.gov.in / filetype:pdf -> विश्वसनीय परिणाम"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.BROWSER_SKILLS,
            beginnerHi = "Web Browser (जैसे Chrome, Edge, Firefox) वह ऐप है जिससे हम इंटरनेट की वेबसाइटें खोलते हैं। ऊपर Address Bar में वेबसाइट का पता (URL) दिखता है और Tabs से एक साथ कई पेज खुलते हैं।",
            beginnerEn = "Navigate Web Browsers using Address Bar, Tabs, Back/Forward, Refresh, and Bookmarks.",
            beginnerSteps = listOf(
                "1. नया पेज खोलने के लिए '+' (Ctrl+T) दबाकर New Tab खोलें।",
                "2. किसी जरूरी वेबसाइट को सेव करने के लिए Address Bar के दाएँ Star (☆) या Ctrl+D दबाएं।",
                "3. पेज सही न खुले तो Refresh (⟳) या F5 दबाएं।"
            ),
            beginnerExample = "Smart Study या NCERT पोर्टल को Bookmark कर लेने से हर बार पूरा पता टाइप नहीं करना पड़ता।",
            beginnerMistake = "ब्राउज़र के सर्च बॉक्स और Address Bar के अंतर को न समझकर वेबसाइट का पूरा URL गलत जगह लिखना।",
            beginnerRevision = listOf("Ctrl + T = नया टैब", "Ctrl + D = पेज Bookmark करना", "Ctrl + W = वर्तमान टैब बंद करना"),
            beginnerExercises = listOf("2 नए Tab खोलकर उनके बीच स्विच करें।", "किसी एक शैक्षणिक साइट को Bookmark करें।"),
            beginnerQuiz = listOf(
                McqSeed("ब्राउज़र में नया टैब (New Tab) खोलने का शॉर्टकट क्या है?", "What is the shortcut to open a new browser tab?", listOf("Ctrl + T", "Ctrl + B", "Ctrl + P", "Ctrl + Z"), 0, "Ctrl + T से नया टैब खुलता है।"),
                McqSeed("पसंदीदा वेबसाइट को बाद के लिए सहेजने को क्या कहते हैं?", "What is saving a favorite website address for quick access called?", listOf("Bookmark", "Format", "Defrag", "Unzip"), 0, "Bookmark (Ctrl+D) वेबसाइट को आसानी से दोबारा खोलने के लिए सहेजता है।")
            ),
            interHi = "मध्यम स्तर पर HTTPS और ताला (Padlock 🔒) चिह्न पहचानना, Downloads Manager (Ctrl+J) देखना, और Pop-up विज्ञापनों से बचना सीखें।",
            interEn = "Verify HTTPS security indicators, track file downloads (Ctrl+J), and avoid deceptive download buttons.",
            interSteps = listOf(
                "1. लॉगिन या फॉर्म भरते समय हमेशा देखें कि पता `https://` से शुरू हो (न कि असुरक्षित http://)।",
                "2. डाउनलोड की गई फ़ाइलें देखने के लिए Ctrl + J दबाएं।",
                "3. किसी पेज पर चमकते 'Download Now' विज्ञापनों पर क्लिक न करें।"
            ),
            interExample = "आधिकारिक छात्रवृत्ति वेबसाइट `https://scholarships.gov.in` में 'https' डेटा को एन्क्रिप्ट रखता है।",
            interMistake = "असली 'Download' लिंक की जगह पेज पर दिखने वाले किसी विज्ञापन बटन को दबा देना, जिससे अनचाही .exe या .apk फ़ाइल आ जाती है।",
            interRevision = listOf("HTTPS = सुरक्षित एन्क्रिप्टेड कनेक्शन", "Ctrl + J = Downloads सूची", "संदिग्ध .apk/.exe फ़ाइल तुरंत न खोलें"),
            interExercises = listOf("ब्राउज़र में Ctrl + J दबाकर अपने पुराने डाउनलोड देखें।", "दो वेबसाइटों के URL में https:// और डोमेन नाम की जांच करें।"),
            interQuiz = listOf(
                McqSeed("किसी वेबसाइट पर जानकारी भेजने से पहले URL में क्या देखना सुरक्षित है?", "What protocol prefix indicates an encrypted website connection?", listOf("https://", "ftp://", "file://", "http://"), 0, "`https://` आपके और वेबसाइट के बीच डेटा को एन्क्रिप्ट रखता है।"),
                McqSeed("ब्राउज़र में डाउनलोड की गई फ़ाइलों की सूची खोलने का शॉर्टकट क्या है?", "Which shortcut opens Downloads in Chrome/Edge?", listOf("Ctrl + J", "Ctrl + Q", "Ctrl + M", "Alt + D"), 0, "Ctrl + J से Downloads पेज खुलता है।")
            ),
            advHi = "उन्नत स्तर पर Incognito / Private Mode (साझा या स्कूल कंप्यूटर पर लॉगिन सुरक्षा), History/Cache साफ़ करना (Ctrl+Shift+Delete) और PDF Reader ज़ूम-प्रिंट नियंत्रण सीखें।",
            advEn = "Use Incognito mode on shared PCs, clear site cache cleanly, and manage browser permissions.",
            advSteps = listOf(
                "1. साइबर कैफ़े या साझा कंप्यूटर पर लॉगिन करने के लिए Ctrl + Shift + N (Incognito Window) का उपयोग करें और बाद में सभी विंडो बंद करें।",
                "2. कोई साइट अटक रही हो तो Ctrl + Shift + Delete से केवल Cached Images साफ़ करें।",
                "3. कैमरा/माइक जैसी अनुमतियों को केवल विश्वसनीय शैक्षणिक साइटों तक सीमित रखें।"
            ),
            advExample = "साझा कंप्यूटर पर Incognito में पढ़ाई करने से बंद करते ही आपकी हिस्ट्री और सेशन कुकीज़ अपने-आप मिट जाती हैं।",
            advMistake = "स्कूल या साइबर कैफ़े के सामान्य ब्राउज़र में 'Save Password' पर क्लिक कर देना!",
            advRevision = listOf("Ctrl+Shift+N = Incognito (साझा PC पर उपयोगी)", "साझा कंप्यूटर पर कभी Password Save न करें", "Site Permissions नियमित जांचें"),
            advExercises = listOf("साझा कंप्यूटर पर Incognito मोड का उपयोग क्यों जरूरी है — 3 बिंदु लिखें।", "ब्राउज़र Settings -> Privacy and Security में Site Permissions देखें।"),
            advQuiz = listOf(
                McqSeed("साझा या स्कूल कंप्यूटर पर वेबसाइट इस्तेमाल करते समय सबसे सुरक्षित तरीका क्या है?", "What is safest when browsing on a shared/cybercafe computer?", listOf("Incognito/Private Window उपयोग करना व पासवर्ड सेव न करना", "'Remember Password' दबाना", "बिना लॉगआउट छोड़ देना", "सभी ऑटोफ़िल चालू रखना"), 0, "Incognito विंडो बंद होने पर स्थानीय हिस्ट्री और लॉगिन सेशन नहीं बचाती।"),
                McqSeed("ब्राउज़र में Cached data और हिस्ट्री साफ़ करने का शॉर्टकट क्या है?", "Which shortcut opens Clear Browsing Data?", listOf("Ctrl + Shift + Delete", "Ctrl + Alt + P", "Shift + F1", "Win + B"), 0, "Ctrl + Shift + Delete से Clear Browsing Data डायलॉग खुलता है।")
            ),
            terms = listOf(
                DigitalSkillTerm("URL", "वेबसाइट का पूरा इंटरनेट पता"),
                DigitalSkillTerm("HTTPS", "सुरक्षित व एन्क्रिप्टेड वेब कनेक्शन"),
                DigitalSkillTerm("Incognito Mode", "बिना स्थानीय हिस्ट्री सहेजे ब्राउज़िंग")
            ),
            visualCaptionHi = "TabBar (+) -> Address Bar (https:// + Lock) -> Bookmarks (☆) & Downloads (Ctrl+J)"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.EMAIL_SKILLS,
            beginnerHi = "Email (Electronic Mail) इंटरनेट के ज़रिए डिजिटल पत्र भेजने का आधिकारिक माध्यम है। हर ईमेल पते में `@` चिह्न होता है, जैसे `student@example.com`। ईमेल में To (प्राप्तकर्ता), Subject (विषय) और Message Body होती है।",
            beginnerEn = "Understand email structure (To, Subject, Body), reading inbox messages, and writing polite student emails.",
            beginnerSteps = listOf(
                "1. Compose (नया ईमेल लिखें) बटन दबाएं।",
                "2. 'To' में प्राप्तकर्ता का बिल्कुल सही ईमेल पता लिखें।",
                "3. 'Subject' में संक्षिप्त विषय लिखें और Body में विनम्र भाषा में संदेश लिखकर Send दबाएं।"
            ),
            beginnerExample = "Subject: Request for Class 8 Science Assignment PDF — इससे शिक्षक तुरंत समझ जाते हैं कि ईमेल किस बारे में है।",
            beginnerMistake = "Subject खाली छोड़ देना या पूरा का पूरा ईमेल ही Subject लाइन में लिख देना!",
            beginnerRevision = listOf("To = जिसे ईमेल भेजना है", "Subject = ईमेल का छोटा शीर्षक", "हर ईमेल पते में '@' चिह्न अनिवार्य"),
            beginnerExercises = listOf("एक शिक्षक को प्रोजेक्ट पूछने के लिए सैंपल ईमेल का प्रारूप कॉपी में लिखें।", "Inbox, Sent और Drafts फ़ोल्डर के अर्थ समझें।"),
            beginnerQuiz = listOf(
                McqSeed("किसी ईमेल का छोटा शीर्षक कहाँ लिखा जाता है?", "Where is the short title of an email written?", listOf("Subject", "Attachment", "BCC", "Trash"), 0, "Subject बॉक्स में ईमेल का संक्षिप्त विषय लिखा जाता है।"),
                McqSeed("अधूरे लिखे और बिना भेजे गए ईमेल किस फ़ोल्डर में सहेजे जाते हैं?", "Where are unsent email drafts automatically saved?", listOf("Drafts", "Spam", "Sent", "Trash"), 0, "बिना भेजे ईमेल Drafts फ़ोल्डर में रहते हैं।")
            ),
            interHi = "मध्यम स्तर पर Attachment (PDF/फ़ोटो जोड़ना) और CC (Carbon Copy) व BCC (Blind Carbon Copy) का सही अंतर सीखें।",
            interEn = "Attach files (PDF/images) properly and distinguish CC vs BCC for group emails.",
            interSteps = listOf(
                "1. फ़ाइल जोड़ने के लिए पेपरक्लिप (📎 Attach) आइकन पर क्लिक करें।",
                "2. CC का उपयोग तब करें जब दूसरों को भी कॉपी दिखानी हो; BCC का उपयोग तब करें जब प्राप्तकर्ताओं के ईमेल पते आपस में छिपाने हों।",
                "3. भेजने से पहले हमेशा जांचें कि सही फ़ाइल Attach हुई है या नहीं!"
            ),
            interExample = "किसी स्कूल ग्रुप को सूचना भेजते समय सभी छात्रों के ईमेल BCC में रखने से एक-दूसरे के ईमेल पते निजी रहते हैं।",
            interMistake = "'कृपया संलग्न फ़ाइल देखें' लिख देना और पेपरक्लिप आइकन से फ़ाइल Attach करना भूल जाना।",
            interRevision = listOf("📎 Paperclip = File Attachment", "CC = सभी पते सबको दिखते हैं", "BCC = ईमेल पते गोपनीय रहते हैं"),
            interExercises = listOf("अभ्यास के लिए एक PDF फ़ाइल जोड़ने (Attach) का क्रम लिखें।", "CC और BCC का एक-एक वास्तविक उदाहरण लिखें।"),
            interQuiz = listOf(
                McqSeed("ईमेल में PDF या फ़ोटो जोड़ने के लिए किस आइकन का उपयोग होता है?", "Which icon represents attaching a file in email?", listOf("पेपरक्लिप (📎)", "कचरा डिब्बा (🗑)", "तारा (⭐)", "स्पीकर (🔊)"), 0, "पेपरक्लिप आइकन फाइल अटैच करने के लिए होता है।"),
                McqSeed("कई लोगों को ईमेल भेजते समय उनके पते एक-दूसरे से छिपाने के लिए क्या उपयोग करें?", "Which field hides recipient email addresses from one another?", listOf("To", "CC", "BCC", "Subject"), 2, "BCC (Blind Carbon Copy) अन्य प्राप्तकर्ताओं को ईमेल पते नहीं दिखाता।")
            ),
            advHi = "उन्नत स्तर पर Spam और Phishing ईमेल की पहचान, ईमेल फ़ोल्डर/लेबल बनाना और सुरक्षित Reply vs Reply All का नियम सीखें।",
            advEn = "Spot Spam/Phishing emails, organize with Labels/Filters, and distinguish Reply vs Reply All.",
            advSteps = listOf(
                "1. 'आपने लॉटरी जीती है' या 'तुरंत OTP/पासवर्ड भेजें' वाले ईमेल Spam/Phishing होते हैं — इन पर कभी क्लिक न करें।",
                "2. प्रेषक (Sender) का असली ईमेल डोमेन ध्यान से जांचें।",
                "3. समूह ईमेल में केवल भेजने वाले को उत्तर देने के लिए Reply चुनें, न कि अनावश्यक Reply All।"
            ),
            advExample = "किसी अनजान ईमेल में बैंक या छात्रवृत्ति पोर्टल का नकली लिंक हो सकता है — सीधे ब्राउज़र में आधिकारिक वेबसाइट खोलकर जांचें।",
            advMistake = "अजनबी ईमेल में आए अटैचमेंट (.zip/.html) को बिना जांचे डाउनलोड करना या Reply All से पूरे ग्रुप को निजी उत्तर भेज देना।",
            advRevision = listOf("असली संस्थान कभी ईमेल में OTP/पासवर्ड नहीं मांगते", "Reply = केवल प्रेषक को उत्तर", "संदिग्ध ईमेल को Report Spam करें"),
            advExercises = listOf("नकली और असली छात्रवृत्ति ईमेल में अंतर करने के 3 तरीके लिखें।", "अपने ईमेल में 'Scholarship' या 'Study' लेबल बनाना सीखें।"),
            advQuiz = listOf(
                McqSeed("यदि कोई ईमेल आपसे पासवर्ड या OTP मांगता है, तो वह क्या हो सकता है?", "If an email asks for your password or OTP, what is it most likely?", listOf("Phishing / धोखाधड़ी ईमेल", "आधिकारिक नियम", "ब्राउज़र अपडेट", "स्कूल प्रमाणपत्र"), 0, "कोई भी असली संस्थान ईमेल से पासवर्ड या OTP नहीं मांगता; यह Phishing है।"),
                McqSeed("समूह ईमेल में केवल मूल प्रेषक को उत्तर देने के लिए क्या दबाना चाहिए?", "How do you respond only to the sender of a group email?", listOf("Reply", "Reply All", "Forward All", "Delete"), 0, "Reply केवल भेजने वाले व्यक्ति को उत्तर भेजता है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Attachment (📎)", "ईमेल के साथ भेजी गई फ़ाइल"),
                DigitalSkillTerm("BCC", "प्राप्तकर्ताओं के ईमेल पते छिपाकर भेजना"),
                DigitalSkillTerm("Phishing", "नकली ईमेल से पासवर्ड/जानकारी चुराने का प्रयास")
            ),
            visualCaptionHi = "From -> To / CC / BCC -> Clear Subject -> Polite Body -> Attachment (📎)"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.ANDROID_MOBILE,
            beginnerHi = "Android स्मार्टफोन पढ़ाई का शक्तिशाली साधन है। इसमें Quick Settings (ऊपर से स्वाइप करके Wi-Fi, ब्राइटनेस, DND), Storage प्रबंधन और Play Store से केवल सत्यापित शैक्षणिक ऐप इंस्टॉल करना सीखना ज़रूरी है।",
            beginnerEn = "Learn Android Quick Settings, Notifications, Storage cleanup, and safe app installation.",
            beginnerSteps = listOf(
                "1. स्क्रीन के ऊपर से नीचे स्वाइप करके Wi-Fi, Mobile Data, Rotation और Do Not Disturb (DND) नियंत्रित करें।",
                "2. पढ़ाई के समय ध्यान भटकाने वाली सूचनाएँ रोकने के लिए Do Not Disturb चालू करें।",
                "3. केवल Google Play Store से ही विश्वसनीय ऐप डाउनलोड करें।"
            ),
            beginnerExample = "ऑनलाइन टेस्ट देते समय Do Not Disturb चालू रखने से अनावश्यक नोटिफिकेशन स्क्रीन पर नहीं आते।",
            beginnerMistake = "किसी भी वेबसाइट से अज्ञात `.apk` फ़ाइल डाउनलोड करके इंस्टॉल करना — इससे वायरस या डेटा चोरी हो सकता है।",
            beginnerRevision = listOf("DND = पढ़ाई के समय शांति", "केवल Play Store से ऐप लें", "Settings -> Storage से खाली जगह देखें"),
            beginnerExercises = listOf("Quick Settings में Do Not Disturb आइकन की पहचान करें।", "Settings -> About Phone में Android संस्करण देखें।"),
            beginnerQuiz = listOf(
                McqSeed("पढ़ाई या टेस्ट के दौरान ध्यान भटकाने वाले संदेश रोकने के लिए क्या चालू करें?", "Which mode silences distracting notifications during study?", listOf("Do Not Disturb (DND)", "Hotspot", "Flashlight", "Location"), 0, "Do Not Disturb पढ़ाई के दौरान पॉपअप व रिंग शांत रखता है।"),
                McqSeed("Android फ़ोन में ऐप डाउनलोड करने का सबसे सुरक्षित स्थान कौन-सा है?", "Where is the safest place to install Android apps?", listOf("Google Play Store", "अज्ञात व्हाट्सएप लिंक", "कोई भी पॉप-अप विज्ञापन", "अजनबी साइट की .apk फ़ाइल"), 0, "Google Play Store Play Protect सुरक्षा जांच प्रदान करता है।")
            ),
            interHi = "मध्यम स्तर पर App Permissions (कैमरा, माइक, लोकेशन), Split Screen (एक साथ दो ऐप) और Storage साफ़ रखना सीखें। जैसे Calculator या Notes ऐप को कैमरा या लोकेशन की कोई ज़रूरत नहीं होती!",
            interEn = "Review App Permissions (least privilege), clean App Cache, and use Split Screen for study.",
            interSteps = listOf(
                "1. Settings -> Apps -> Permissions में देखें कि किस ऐप को Camera या Microphone की अनुमति है।",
                "2. जिस ऐप को काम नहीं, उसकी अनावश्यक अनुमति 'Don't allow' करें।",
                "3. फ़ोन धीमा हो तो Storage -> Cache साफ़ करें (Data नहीं, केवल Cache)।"
            ),
            interExample = "Smart Study के Voice Teacher को केवल जब आप माइक दबाते हैं तभी Microphone अनुमति चाहिए होती है — GPS लोकेशन कभी नहीं।",
            interMistake = "हर ऐप के खुलते ही बिना पढ़े सभी पॉपअप पर 'Allow' दबाते जाना।",
            interRevision = listOf("Least Privilege = केवल ज़रूरी अनुमति", "Clear Cache अस्थायी कचरा साफ़ करता है", "System Updates सुरक्षा बढ़ाते हैं"),
            interExercises = listOf("अपने फ़ोन में 2 ऐप्स की Permissions जांचें कि वे उचित हैं या नहीं।", "एक बड़े ऐप का Cache साइज देखें।"),
            interQuiz = listOf(
                McqSeed("यदि कोई साधारण कैलकुलेटर ऐप आपका Microphone या Contacts मांगे तो क्या करें?", "What should you do if a simple Calculator app asks for Microphone or Contacts?", listOf("Deny / Don't allow करें", "तुरंत Allow करें", "पासवर्ड लिखें", "रीस्टार्ट करें"), 0, "कैलकुलेटर को माइक या कॉन्टैक्ट्स की आवश्यकता नहीं होती, अतः अनुमति न दें।"),
                McqSeed("ऐप का 'Clear Cache' करने से क्या होता है?", "What does 'Clear Cache' do for an Android app?", listOf("केवल अस्थायी फ़ाइलें हटती हैं, खाता सुरक्षित रहता है", "पूरा फ़ोन रीसेट हो जाता है", "ऐप डिलीट हो जाता है", "सिम कार्ड लॉक होता है"), 0, "Clear Cache केवल अस्थायी जंक फ़ाइलें हटाकर स्पेस खाली करता है।")
            ),
            advHi = "उन्नत स्तर पर Digital Wellbeing (दैनिक स्क्रीन टाइम नियंत्रण व Focus Mode), Android Photo Picker (बिना पूरी गैलरी एक्सेस दिए केवल 1 फ़ोटो चुनना) और Screen Lock (PIN/Biometric) सुरक्षा सीखें।",
            advEn = "Use Digital Wellbeing Focus Mode, privacy-first media selection, and strong device screen locks.",
            advSteps = listOf(
                "1. Settings -> Digital Wellbeing -> Focus Mode से पढ़ाई के घंटों में ध्यान भटकाने वाले ऐप रोकें।",
                "2. फ़ोन पर हमेशा कम से कम 6 अंकों का PIN या Pattern + Biometric लॉक रखें।",
                "3. नियमित OS और Play System अपडेट इंस्टॉल करें।"
            ),
            advExample = "शाम 6 से 8 बजे तक Focus Mode चालू करके बिना मोबाइल भटकाव के NMMS व विज्ञान की तैयारी की जा सकती है।",
            advMistake = "फ़ोन बिना Screen Lock (Swipe only) के रखना या 1234 जैसा आसान PIN रखना।",
            advRevision = listOf("Focus Mode = पढ़ाई के समय ऐप विराम", "मज़बूत स्क्रीन लॉक = डेटा सुरक्षा", "Play Protect नियमित स्कैन करता है"),
            advExercises = listOf("Settings में Digital Wellbeing खोलकर आज का स्क्रीन टाइम देखें।", "सुनिश्चित करें कि आपका स्क्रीन लॉक 1234 या जन्मतिथि न हो।"),
            advQuiz = listOf(
                McqSeed("पढ़ाई के समय मनोरंजन ऐप्स को अस्थायी रूप से रोकने के लिए Android में कौन-सा फीचर है?", "Which Android feature temporarily pauses distracting apps?", listOf("Focus Mode (Digital Wellbeing)", "Developer USB", "Screen Cast", "Roaming"), 0, "Digital Wellbeing का Focus Mode पढ़ाई के समय चुने हुए ऐप्स को रोकता है।"),
                McqSeed("इनमें से कौन-सा फ़ोन स्क्रीन PIN सबसे कमज़ोर है?", "Which screen PIN is weakest and easiest to guess?", listOf("1234", "839472", "940281", "715938"), 0, "1234 बहुत सामान्य और आसानी से अनुमान लगाने योग्य पिन है।")
            ),
            terms = listOf(
                DigitalSkillTerm("App Permissions", "ऐप को माइक/कैमरा आदि उपयोग की अनुमति"),
                DigitalSkillTerm("Focus Mode", "अध्ययन के समय विचलन वाले ऐप रोकना"),
                DigitalSkillTerm("Cache", "ऐप की अस्थायी फ़ाइलें")
            ),
            visualCaptionHi = "Quick Settings (DND) -> App Permissions (Least Privilege) -> Focus Mode"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.CYBER_SECURITY,
            beginnerHi = "Cyber Security का अर्थ है अपने कंप्यूटर, मोबाइल, खातों और व्यक्तिगत जानकारी को हैकर्स, वायरस और ऑनलाइन धोखाधड़ी से बचाना। पहला नियम: कभी किसी को अपना Password या OTP न बताएं।",
            beginnerEn = "Learn core cybersecurity hygiene: never share OTPs/passwords, recognize scams, and lock devices.",
            beginnerSteps = listOf(
                "1. बैंक, स्कूल या सरकारी अधिकारी कभी भी फोन/मैसेज पर OTP या पासवर्ड नहीं मांगते।",
                "2. हर खाते का अलग और लंबा पासवर्ड (कम से कम 8–12 अक्षर) रखें।",
                "3. अनजान लिंक ('इनाम जीतें / फ्री रिचार्ज') पर क्लिक न करें।"
            ),
            beginnerExample = "यदि कोई कॉल करके कहे कि 'आपका छात्रवृत्ति पैसा भेजने के लिए OTP बताइए', तो वह 100% धोखाधड़ी (Scam) है!",
            beginnerMistake = "अपना नाम, 123456 या जन्मतिथि को पासवर्ड बना लेना, या एक ही पासवर्ड हर वेबसाइट पर इस्तेमाल करना।",
            beginnerRevision = listOf("OTP किसी से साझा न करें", "मज़बूत पासवर्ड = अक्षर + अंक + चिह्न", "अज्ञात इनाम लिंक = Scam"),
            beginnerExercises = listOf("एक कमज़ोर और एक मज़बूत (नकली उदाहरण) पासवर्ड के बीच के 4 अंतर लिखें।", "अपने परिवार को 'OTP कभी न बताएं' नियम समझाएं।"),
            beginnerQuiz = listOf(
                McqSeed("यदि कोई कॉल करके छात्रवृत्ति या बैंक के नाम पर OTP मांगे तो क्या करना चाहिए?", "What should you do if a caller asks for your OTP for a scholarship?", listOf("कॉल काट दें, कभी OTP न बताएं", "तुरंत OTP बता दें", "आधार फोटो भेज दें", "पिन लिखकर भेजें"), 0, "OTP केवल आपके लिए होता है; कोई भी असली संस्था OTP नहीं मांगती।"),
                McqSeed("मज़बूत पासवर्ड की पहचान क्या है?", "What makes a password strong?", listOf("छोटे-बड़े अक्षर, अंक और विशेष चिह्न (10+ अक्षर)", "केवल 123456", "अपना नाम", "केवल 'password'"), 0, "विविध अक्षर, अंक और चिह्नों वाला लंबा पासवर्ड सबसे सुरक्षित होता है।")
            ),
            interHi = "मध्यम स्तर पर 2FA (Two-Factor Authentication) और Phishing (नकली वेबसाइट/संदेश की पहचान) सीखें। 2FA में पासवर्ड के बाद एक अतिरिक्त कोड की ज़रूरत होती है जिससे खाता दोगुना सुरक्षित होता है।",
            interEn = "Enable Two-Factor Authentication (2FA) and inspect URLs carefully to defeat phishing pages.",
            interSteps = listOf(
                "1. मुख्य ईमेल या खाते में Two-Factor Authentication (2FA) चालू करें।",
                "2. लॉगिन करने से पहले Address Bar में वेबसाइट की स्पेलिंग ध्यान से पढ़ें (जैसे `gov.in` बनाम नकली `gov-help.com`)।",
                "3. संदिग्ध फ़ाइलों के लिए एंटीवायरस / Play Protect स्कैन चालू रखें।"
            ),
            interExample = "कोई नकली साइट `scholarships-gov-free.xyz` जैसी दिख सकती है, जबकि असली साइट `scholarships.gov.in` होती है।",
            interMistake = "लॉगिन पेज का रंग और लोगो देखकर भरोसा कर लेना — हमेशा असली URL डोमेन पढ़ें!",
            interRevision = listOf("2FA = पासवर्ड + दूसरा सत्यापन स्तर", "Phishing = नकली वेबसाइट से डेटा चोरी", "URL की स्पेलिंग हमेशा जांचें"),
            interExercises = listOf("नकली और असली URL के 2 उदाहरणों की तुलना करें।", "ईमेल खाते की Security सेटिंग्स में 2-Step Verification विकल्प देखें।"),
            interQuiz = listOf(
                McqSeed("2FA (Two-Factor Authentication) का मुख्य लाभ क्या है?", "What is the main benefit of Two-Factor Authentication (2FA)?", listOf("पासवर्ड चोरी होने पर भी खाते को अतिरिक्त सुरक्षा मिलती है", "इंटरनेट तेज़ होता है", "स्क्रीन चमकती है", "फ़ाइल PDF बनती है"), 0, "2FA सुरक्षा की दूसरी परत जोड़ता है।"),
                McqSeed("असली सरकारी वेबसाइट की तुलना में Phishing साइट कैसे पहचाने?", "How do you spot a fake phishing website URL?", listOf("गलत स्पेलिंग या संदिग्ध डोमेन जैसे .xyz/.top", "हरा रंग होना", "वेबसाइट का हिंदी में होना", "तस्वीरें दिखना"), 0, "फिशिंग साइटें स्पेलिंग में हेरफेर या गैर-आधिकारिक डोमेन का उपयोग करती हैं।")
            ),
            advHi = "उन्नत स्तर पर Passphrase, Password Hygiene, Public Wi-Fi के खतरे और डेटा बैकअप (3-2-1 नियम या ऑफलाइन बैकअप) सीखें।",
            advEn = "Use memorable Passphrases, avoid sensitive logins on Public Wi-Fi, and keep offline backups.",
            advSteps = listOf(
                "1. लंबे और याद रखने योग्य Passphrase बनाएं (जैसे तीन असंबंधित शब्द + अंक + चिह्न)।",
                "2. रेलवे स्टेशन या अनजान खुले (Open/Public) Wi-Fi पर कभी बैंकिंग या संवेदनशील लॉगिन न करें।",
                "3. ज़रूरी पढ़ाई के नोट्स का बैकअप एक दूसरी ड्राइव या क्लाउड में सुरक्षित रखें।"
            ),
            advExample = "सार्वजनिक खुले Wi-Fi पर डेटा बिना पासवर्ड के नेटवर्क से गुज़र सकता है; संवेदनशील काम के लिए अपने मोबाइल डेटा का उपयोग करें।",
            advMistake = "सभी वेबसाइटों पर एक ही पासवर्ड रखना — एक वेबसाइट लीक होने पर बाकी खाते भी खतरे में आ जाते हैं।",
            advRevision = listOf("हर महत्वपूर्ण खाते का अलग पासवर्ड", "Public Wi-Fi पर संवेदनशील लॉगिन से बचें", "नियमित बैकअप = Ransomware से सुरक्षा"),
            advExercises = listOf("सार्वजनिक Wi-Fi का उपयोग करते समय कौन-से 3 काम नहीं करने चाहिए — सूची बनाएं।", "अपने महत्वपूर्ण प्रोजेक्ट की बैकअप योजना लिखें।"),
            advQuiz = listOf(
                McqSeed("हर खाते के लिए अलग पासवर्ड रखना क्यों ज़रूरी है?", "Why should every important account have a unique password?", listOf("ताकि एक साइट का डेटा लीक होने पर अन्य खाते सुरक्षित रहें", "ताकि याद रखना मुश्किल हो", "ताकि फ़ोन गर्म न हो", "ताकि Wi-Fi चले"), 0, "अलग पासवर्ड एक वेबसाइट के उल्लंघन को अन्य खातों तक फैलने से रोकता है।"),
                McqSeed("सार्वजनिक (Free/Open) Wi-Fi पर किस कार्य से बचना चाहिए?", "What should you avoid on an unsecured public Wi-Fi network?", listOf("बैंकिंग या संवेदनशील पासवर्ड लॉगिन", "ऑफलाइन नोट्स पढ़ना", "कैलकुलेटर चलाना", "समय देखना"), 0, "असुरक्षित पब्लिक Wi-Fi पर पासवर्ड या बैंकिंग लॉगिन जोखिम भरा होता है।")
            ),
            terms = listOf(
                DigitalSkillTerm("2FA", "पासवर्ड के साथ दोहरी सुरक्षा जांच"),
                DigitalSkillTerm("OTP", "One-Time Password — केवल आपके लिए गुप्त कोड"),
                DigitalSkillTerm("Passphrase", "लंबा व सुरक्षित पासवर्ड वाक्य")
            ),
            visualCaptionHi = "Strong Password + 2FA Shield + URL Verification + Zero OTP Sharing"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.ONLINE_SAFETY,
            beginnerHi = "Online Safety हमें सिखाती है कि इंटरनेट पर बात करते या पोस्ट करते समय अपनी व्यक्तिगत पहचान (पूरा पता, स्कूल का नाम, फ़ोन नंबर, माता-पिता की जानकारी, फोटो) अजनबियों से कैसे सुरक्षित रखें।",
            beginnerEn = "Protect personal identity online: never share home address, phone number, or private photos publicly.",
            beginnerSteps = listOf(
                "1. पब्लिक प्रोफाइल पर कभी अपना घर का पता, फोन नंबर या बैंक जानकारी न लिखें।",
                "2. अजनबियों से आए वीडियो कॉल या दोस्ती के अनुरोध स्वीकार न करें।",
                "3. कोई भी ऑनलाइन बात असहज लगे तो तुरंत माता-पिता या शिक्षक को बताएं।"
            ),
            beginnerExample = "Smart Study प्रोफाइल में भी आप अपने नाम की जगह सुरक्षित Display Name चुन सकते हैं और संपर्क नंबर छिपा रहता है।",
            beginnerMistake = "स्टोरी या सोशल मीडिया पर अपने स्कूल आईडी कार्ड या घर के सामने की नंबर प्लेट की फोटो पोस्ट करना।",
            beginnerRevision = listOf("निजी जानकारी गुप्त रखें", "अजनबी चैट से दूर रहें", "समस्या होने पर माता-पिता/शिक्षक से बात करें"),
            beginnerExercises = listOf("5 ऐसी जानकारियाँ लिखें जिन्हें ऑनलाइन पब्लिक कभी नहीं करना चाहिए।", "अपने प्रोफाइल की Privacy Settings की जांच करें।"),
            beginnerQuiz = listOf(
                McqSeed("इनमें से कौन-सी जानकारी कभी भी पब्लिक सोशल प्रोफाइल पर नहीं डालनी चाहिए?", "Which information should NEVER be shared on a public profile?", listOf("घर का पता और मोबाइल नंबर", "पसंदीदा विषय विज्ञान", "पढ़ाई का लक्ष्य", "सामान्य विज्ञान तथ्य"), 0, "घर का पता और मोबाइल नंबर जैसी निजी जानकारी सुरक्षित रखनी चाहिए।"),
                McqSeed("यदि कोई ऑनलाइन अजनबी आपको डराए या अनुचित संदेश भेजे तो क्या करें?", "What should you do if an online stranger sends unsettling messages?", listOf("Block/Report करें और तुरंत माता-पिता या शिक्षक को बताएं", "डरकर जवाब देते रहें", "मिलने चले जाएं", "अपना पता भेजें"), 0, "तुरंत ब्लॉक व रिपोर्ट करें और विश्वसनीय बड़े (माता-पिता/शिक्षक) को बताएं।")
            ),
            interHi = "मध्यम स्तर पर Cyberbullying (ऑनलाइन तंग करना) पहचानना, Block & Report टूल्स का उपयोग और Digital Footprint (इंटरनेट पर छोड़े गए निशान) को समझना सीखें।",
            interEn = "Recognize cyberbullying, use Block/Report safely, and understand your permanent Digital Footprint.",
            interSteps = listOf(
                "1. इंटरनेट पर लिखा गया कोई भी कमेंट हमेशा के लिए रह सकता है (Digital Footprint) — इसलिए हमेशा सम्मानजनक लिखें।",
                "2. किसी भी आपत्तिजनक उपयोगकर्ता को Block और Report करने में संकोच न करें।",
                "3. किसी की बिना अनुमति उसकी तस्वीर या वीडियो साझा न करें।"
            ),
            interExample = "यदि कोई ग्रुप में गलत भाषा का उपयोग करे, तो बहस करने के बजाय स्क्रीनशॉट सबूत रखकर Report व Block करें।",
            interMistake = "गुस्से में आकर ऑनलाइन अपमानजनक जवाब देना — इससे विवाद बढ़ता है।",
            interRevision = listOf("Digital Footprint = ऑनलाइन छवि", "Block & Report = सुरक्षा हथियार", "सम्मानजनक भाषा = सुरक्षित समुदाय"),
            interExercises = listOf("Digital Footprint का अर्थ 2 पंक्तियों में लिखें।", "Smart Study की Privacy/Block सुविधा की समीक्षा करें।"),
            interQuiz = listOf(
                McqSeed("'Digital Footprint' का क्या अर्थ है?", "What does 'Digital Footprint' mean?", listOf("इंटरनेट पर हमारी गतिविधियों का स्थायी रिकॉर्ड", "माउस का आकार", "लैपटॉप का वज़न", "बैटरी प्रतिशत"), 0, "आप ऑनलाइन जो कुछ भी पोस्ट या साझा करते हैं, वह आपका Digital Footprint बनाता है।"),
                McqSeed("ऑनलाइन किसी की तस्वीर पोस्ट करने से पहले क्या ज़रूरी है?", "What is necessary before sharing someone else's photo online?", listOf("उनकी स्पष्ट अनुमति", "फोटो को क्रॉप करना", "केवल शाम को पोस्ट करना", "बिना पूछे डाल देना"), 0, "किसी की निजता का सम्मान करते हुए हमेशा अनुमति लेना आवश्यक है।")
            ),
            advHi = "उन्नत स्तर पर Privacy Controls ऑडिट, Age-Appropriate Content फ़िल्टरिंग, और भारत के साइबर सुरक्षा हेल्पलाइन (1930 / cybercrime.gov.in) की जागरूकता सीखें।",
            advEn = "Audit privacy visibility settings, verify age-safe content rules, and know official cyber help portals.",
            advSteps = listOf(
                "1. हर महीने अपने प्रोफाइल की Visibility ('Verified Students' या 'Only Me') जांचें।",
                "2. किसी छात्र के दस्तावेज़ या आधार जैसे कागज़ात कभी किसी AI चैट या पब्लिक फॉर्म में अपलोड न करें।",
                "3. गंभीर साइबर धोखाधड़ी की स्थिति में अभिभावक की मदद से आधिकारिक हेल्पलाइन (1930) का उपयोग करें।"
            ),
            advExample = "परीक्षा फॉर्म भरते समय हमेशा माता-पिता या स्कूल शिक्षक की देखरेख में ही आधिकारिक `.gov.in` पोर्टल खोलें।",
            advMistake = "एआई चैटबॉट या अनजान ऐप में अपने निजी पहचान पत्र या पासवर्ड टाइप करना।",
            advRevision = listOf("संवेदनशील दस्तावेज़ AI चैट में न डालें", "Visibility 'Only Me' सबसे निजी", "आधिकारिक सहायता: cybercrime.gov.in / 1930"),
            advExercises = listOf("अपनी डिजिटल सुरक्षा के 5 स्वर्णिम नियम पोस्टर रूप में लिखें।", "Smart Study Settings में Blocked Creators व Privacy जांचें।"),
            advQuiz = listOf(
                McqSeed("AI चैट या पब्लिक फॉर्म में इनमें से क्या कभी नहीं लिखना चाहिए?", "What must you NEVER type into an AI chat or public form?", listOf("पासवर्ड, OTP और आधार/बैंक विवरण", "विज्ञान का प्रश्न", "गणित का सूत्र", "अध्याय का नाम"), 0, "निजी दस्तावेज़, OTP और पासवर्ड कभी AI या पब्लिक चैट में साझा न करें।"),
                McqSeed("प्रोफ़ाइल को अन्य सभी उपयोगकर्ताओं से पूरी तरह छुपाने के लिए कौन-सा विकल्प है?", "Which visibility setting keeps your profile hidden from others?", listOf("Only Me (Private)", "Public to All", "Open Guest", "Share Link"), 0, "'Only Me' आपकी प्रोफ़ाइल को केवल आपके लिए निजी रखता है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Digital Footprint", "ऑनलाइन पोस्ट व गतिविधियों का निशान"),
                DigitalSkillTerm("Cyberbullying", "ऑनलाइन माध्यम से किसी को तंग करना"),
                DigitalSkillTerm("Privacy Controls", "कौन आपकी जानकारी देखे इसका नियंत्रण")
            ),
            visualCaptionHi = "Private Info Hidden -> Respectful Digital Footprint -> Block & Report -> Guardian Help"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.CLOUD_STORAGE,
            beginnerHi = "Cloud Storage (जैसे Google Drive, OneDrive) इंटरनेट पर सुरक्षित ऑनलाइन लॉकर जैसा है जहाँ आप अपने नोट्स और प्रोजेक्ट सेव कर सकते हैं और फ़ोन या लैपटॉप कहीं से भी खोल सकते हैं।",
            beginnerEn = "Understand Cloud Storage as secure internet-synced storage accessible across phone and laptop.",
            beginnerSteps = listOf(
                "1. क्लाउड में आपकी फ़ाइलें केवल एक डिवाइस पर नहीं बल्कि ऑनलाइन सर्वर पर भी सुरक्षित रहती हैं।",
                "2. फ़ोन खो जाने या खराब होने पर भी क्लाउड से आपके नोट्स वापस मिल सकते हैं।",
                "3. क्लाउड खाते पर मज़बूत पासवर्ड व 2FA अवश्य रखें।"
            ),
            beginnerExample = "आपने स्कूल के कंप्यूटर पर प्रोजेक्ट बनाया और Cloud में सेव किया — अब घर आकर फ़ोन पर भी उसे पढ़ सकते हैं!",
            beginnerMistake = "क्लाउड को बिना इंटरनेट के चलने वाला समझना — नई फ़ाइल सिंक होने के लिए इंटरनेट आवश्यक है (Offline उपलब्धता पहले चालू करनी होती है)।",
            beginnerRevision = listOf("Cloud = ऑनलाइन सुरक्षित संग्रहण", "कहीं से भी लॉगिन कर एक्सेस", "फ़ोन खराब होने पर भी डेटा सुरक्षित"),
            beginnerExercises = listOf("Local Storage (केवल फ़ोन में) और Cloud Storage (ऑनलाइन) में 2 अंतर लिखें।", "क्लाउड बैकअप के 2 फायदे बताएं।"),
            beginnerQuiz = listOf(
                McqSeed("Cloud Storage का सबसे बड़ा लाभ क्या है?", "What is a major benefit of Cloud Storage?", listOf("इंटरनेट से किसी भी अपने डिवाइस पर फ़ाइलें खुल जाती हैं", "बिना बिजली कंप्यूटर चलता है", "RAM बढ़ जाती है", "स्क्रीन बड़ी हो जाती है"), 0, "क्लाउड में सहेजी फ़ाइलें आप अपने फ़ोन और लैपटॉप दोनों से देख सकते हैं।"),
                McqSeed("यदि कोई दस्तावेज़ केवल आपके फ़ोन के स्थानीय स्टोरेज में है और क्लाउड सिंक नहीं है, तो क्या होगा?", "If a file is only in local device storage with no cloud backup, what happens if the phone resets?", listOf("डेटा मिट सकता है", "डेटा अपने-आप ईमेल हो जाता है", "डेटा डबल हो जाता है", "कुछ नहीं बदलता"), 0, "बिना बैकअप केवल लोकल स्टोरेज में रखा डेटा डिवाइस रीसेट पर खो सकता है।")
            ),
            interHi = "मध्यम स्तर पर क्लाउड में फ़ोल्डर बनाना, फ़ाइल अपलोड करना और Share Link Permissions (Viewer vs Editor) का सुरक्षित उपयोग सीखें।",
            interEn = "Organize cloud folders and control Share Permissions carefully: Viewer vs Commenter vs Editor.",
            interSteps = listOf(
                "1. अपलोड करने के लिए '+ New -> File Upload' चुनें और सही विषय फ़ोल्डर में रखें।",
                "2. किसी मित्र को नोट्स दिखाने के लिए 'Viewer (केवल देखने वाला)' अनुमति ही दें।",
                "3. 'Anyone with the link can Edit' तभी चुनें जब आप चाहते हों कि सामने वाला बदलाव करे।"
            ),
            interExample = "अपने क्लास नोट्स का लिंक ग्रुप में भेजते समय हमेशा 'Viewer' रखें वरना कोई गलती से आपके नोट्स डिलीट कर सकता है!",
            interMistake = "बिना देखे शेयर लिंक को 'Editor' पर सेट करके सार्वजनिक ग्रुप में डाल देना।",
            interRevision = listOf("Viewer = केवल पढ़ सकता है", "Editor = बदल/हटा सकता है", "गोपनीय फ़ाइलें 'Restricted' रखें"),
            interExercises = listOf("Viewer, Commenter और Editor अनुमतियों में अंतर तालिका लिखें।", "क्लाउड फ़ोल्डर व्यवस्थित करने के 3 नियम बताएं।"),
            interQuiz = listOf(
                McqSeed("जब आप केवल चाहते हैं कि दूसरे आपके नोट्स पढ़ें लेकिन बदल न सकें, तो कौन-सी अनुमति दें?", "Which share permission lets others read notes without modifying them?", listOf("Viewer", "Editor", "Owner", "Admin"), 0, "Viewer अनुमति से व्यक्ति केवल देख/पढ़ सकता है, बदलाव नहीं कर सकता।"),
                McqSeed("यदि संवेदनशील दस्तावेज़ किसी के साथ साझा नहीं करना हो तो लिंक सेटिंग क्या रखें?", "Which link setting keeps a private file restricted?", listOf("Restricted (केवल चुने हुए लोग)", "Anyone with the link - Editor", "Public Web", "Open Edit"), 0, "Restricted रखने से केवल आपके द्वारा जोड़े गए लोग ही फ़ाइल देख पाएंगे।")
            ),
            advHi = "उन्नत स्तर पर Auto-Sync बनाम Selective Offline Files, Version History (पुराने डिलीट/बदले संस्करण वापस लाना) और Free Storage Quota प्रबंधन सीखें।",
            advEn = "Manage Offline Access, restore previous revisions via Version History, and optimize storage quota.",
            advSteps = listOf(
                "1. यात्रा में बिना इंटरनेट पढ़ने के लिए केवल जरूरी PDF पर 'Make available offline' चुनें।",
                "2. किसी नोट में गलती से बदलाव हो जाए तो Version History से पिछला संस्करण वापस लाएं।",
                "3. क्लाउड भरने पर बड़ी डुप्लिकेट वीडियो फ़ाइलें हटाकर जगह खाली करें और Trash भी साफ़ करें।"
            ),
            advExample = "क्लाउड से फ़ाइल डिलीट करने के बाद भी वह 30 दिन Trash में जगह घेरती है; तुरंत स्पेस चाहिए तो Trash खाली करें।",
            advMistake = "यह मान लेना कि क्लाउड में सब कुछ असीमित मुफ्त है — मुफ्त स्पेस सीमित (जैसे 15 GB) होता है, इसलिए अनावश्यक बड़े वीडियो न भरें।",
            advRevision = listOf("Make Available Offline = बिना नेट पढ़ना", "Version History = पुराना रूप वापस", "Trash खाली करने पर ही स्पेस मुक्त होता है"),
            advExercises = listOf("यदि 15 GB क्लाउड 98% भर जाए तो उसे सुरक्षित रूप से खाली करने के 3 कदम लिखें।", "Version History कब काम आती है — एक उदाहरण लिखें।"),
            advQuiz = listOf(
                McqSeed("बिना इंटरनेट के किसी ज़रूरी क्लाउड नोट्स को पढ़ने के लिए कौन-सा विकल्प काम आता है?", "Which setting lets you read a cloud file when internet is off?", listOf("Make available offline", "Empty Trash", "Share Publicly", "Rename"), 0, "'Make available offline' उस फ़ाइल की एक कॉपी डिवाइस पर उपलब्ध रखता है।"),
                McqSeed("गलती से बदले गए डॉक्यूमेंट का पिछला संस्करण वापस लाने में क्या मदद करता है?", "Which feature restores an earlier version of an edited cloud document?", listOf("Version History", "Dark Theme", "Sort by Size", "Zip Extract"), 0, "Version History पुराने सहेजे गए संस्करणों को वापस लाने की सुविधा देती है।")
            ),
            terms = listOf(
                DigitalSkillTerm("Sync", "दो डिवाइस में फ़ाइलें अपने-आप बराबर रखना"),
                DigitalSkillTerm("Viewer vs Editor", "केवल पढ़ना बनाम संपादन अधिकार"),
                DigitalSkillTerm("Version History", "दस्तावेज़ के पुराने रूप का रिकॉर्ड")
            ),
            visualCaptionHi = "Phone <-> Encrypted Cloud Locker (Viewer/Editor Permissions) <-> Laptop"
        ),
        CategoryLessonSpec(
            category = DigitalSkillCategory.AI_CODING_BASICS,
            beginnerHi = "AI (Artificial Intelligence) ऐसे कंप्यूटर प्रोग्राम हैं जो प्रश्नों को समझकर समझाने, अनुवाद करने और अभ्यास बनाने में मदद करते हैं। Coding वह भाषा है जिससे हम कंप्यूटर को चरणबद्ध निर्देश (Algorithm) देते हैं।",
            beginnerEn = "Understand how AI study tools work as helpful tutors and what an Algorithm is in basic coding.",
            beginnerSteps = listOf(
                "1. AI को स्पष्ट संदर्भ दें: कक्षा, विषय और सरल भाषा बताएं (इसे Prompt कहते हैं)।",
                "2. AI उत्तर को हमेशा अपनी पाठ्यपुस्तक (NCERT/SCERT) से मिलाएं — AI कभी-कभी गलती कर सकता है।",
                "3. Coding में किसी काम के क्रमबद्ध चरणों को Algorithm कहते हैं।"
            ),
            beginnerExample = "गलत Prompt: 'Force' | सही Prompt: 'कक्षा 8 के छात्र के लिए बल और दाब 2 उदाहरणों के साथ सरल हिंदी में समझाओ।'",
            beginnerMistake = "AI के हर उत्तर को बिना सोचे या किताब से मिलाए 100% सत्य मान लेना — और AI चैट में अपना निजी डेटा डालना!",
            beginnerRevision = listOf("Prompt = AI को दिया गया स्पष्ट प्रश्न/निर्देश", "AI सहायक है, किताब का विकल्प नहीं", "Algorithm = समस्या हल करने के क्रमबद्ध चरण"),
            beginnerExercises = listOf("अपने किसी कठिन अध्याय के लिए एक अच्छा 2-लाइन का Prompt लिखें।", "चाय या समोसा बनाने के 5 क्रमबद्ध चरण (Algorithm) लिखें।"),
            beginnerQuiz = listOf(
                McqSeed("AI टूल को दिए जाने वाले स्पष्ट निर्देश या प्रश्न को क्या कहते हैं?", "What is the instruction or question given to an AI tool called?", listOf("Prompt", "Hardware", "Hardware Port", "Cable"), 0, "AI को दिए जाने वाले निर्देश को Prompt कहते हैं।"),
                McqSeed("किसी समस्या को हल करने के क्रमबद्ध चरणों को कोडिंग में क्या कहते हैं?", "What is a step-by-step sequence of instructions to solve a problem called?", listOf("Algorithm", "Monitor", "Wallpaper", "Modem"), 0, "क्रमबद्ध निर्देशों की श्रृंखला को Algorithm कहते हैं।")
            ),
            interHi = "मध्यम स्तर पर Coding के तीन मुख्य स्तंभ सीखें: Variables (डेटा रखने का डिब्बा), Conditions (`if / else` निर्णय), और Loops (`repeat` किसी काम को दोहराना)।",
            interEn = "Grasp core programming concepts: Variables, If-Else Conditionals, and Loops.",
            interSteps = listOf(
                "1. Variable: जैसे `marks = 85` (मान रखने का नामित स्थान)।",
                "2. Condition: `if (marks >= 60) -> Pass else -> Practice More`।",
                "3. Loop: `for i in 1..10 -> print(2 * i)` से 2 का पहाड़ा कुछ ही पंक्तियों में लिखना!"
            ),
            interExample = "1 से 100 तक संख्याएं लिखने के लिए 100 लाइन कोड लिखने के बजाय एक `for` Loop केवल 2 लाइन में काम पूरा कर देता है।",
            interMistake = "Loop में रुकने की शर्त (Stop Condition) लगाना भूल जाना — इससे 'Infinite Loop' बन जाता है और प्रोग्राम अटक जाता है।",
            interRevision = listOf("Variable = मान संग्रह करने वाला नाम", "If-Else = शर्त के अनुसार निर्णय", "Loop = दोहराए जाने वाले कार्य"),
            interExercises = listOf("अपनी भाषा में `if-else` का एक उदाहरण लिखें (जैसे बारिश होने पर छाता लेना)।", "बताएं कि 1 से 10 तक गिनती के लिए Loop कैसे मदद करता है।"),
            interQuiz = listOf(
                McqSeed("कोडिंग में कोई कार्य बार-बार दोहराने के लिए किसका उपयोग होता है?", "Which coding construct repeats a block of steps automatically?", listOf("Loop", "Font", "Printer", "Margin"), 0, "Loop बार-बार दोहराए जाने वाले कार्यों को संक्षेप में चलाता है।"),
                McqSeed("प्रोग्रामिंग में मान (Value) जैसे `score = 90` रखने वाले नामित स्थान को क्या कहते हैं?", "What stores a named value like `score = 90` in programming?", listOf("Variable", "Cursor", "Icon", "Speaker"), 0, "Variable मेमोरी में मान रखने का नामित कंटेनर होता है।")
            ),
            advHi = "उन्नत स्तर पर Debugging (कोड में गलती खोजना), AI से कोडिंग व पढ़ाई में नैतिक सहायता (AI Output Verify करना, Logic खुद लिखना) और Scratch / Python की ओर पहला कदम सीखें।",
            advEn = "Practice systematic Debugging, verify AI-generated answers/code, and take the first step toward Python/Kotlin.",
            advSteps = listOf(
                "1. कोड में त्रुटि (Bug) आए तो त्रुटि संदेश पढ़कर लाइन-दर-लाइन जांचें — इसे Debugging कहते हैं।",
                "2. AI से कोड या उत्तर मिलने पर उसे छोटे उदाहरण (Test Case) पर चलाकर स्वयं सत्यापित करें।",
                "3. अपने प्रोजेक्ट में हमेशा अपनी समझ से लॉजिक लिखें; कभी पूरा असाइनमेंट बिना समझे कॉपी न करें।"
            ),
            advExample = "जैसे परीक्षा से पहले उत्तर जांचने के लिए 2 छोटे टेस्ट केस (जैसे x=0 और x=5) लगाकर देखना कि सूत्र सही काम कर रहा है या नहीं।",
            advMistake = "बिना पढ़े और बिना चलाए AI द्वारा लिखा कोड या उत्तर सबमिट कर देना — कई बार उसमें छिपे लॉजिक बग होते हैं।",
            advRevision = listOf("Bug = प्रोग्राम में त्रुटि", "Debugging = त्रुटि ढूंढकर ठीक करना", "Verify & Test = AI उपयोग का स्वर्णिम नियम"),
            advExercises = listOf("निम्न Pseudocode में त्रुटि खोजें: 'यदि marks < 33 तो Pass लिखो' — सही सुधार लिखें।", "Scratch या Python के बारे में 3 उपयोग लिखें।"),
            advQuiz = listOf(
                McqSeed("प्रोग्राम में मौजूद त्रुटि (Error) ढूंढकर उसे ठीक करने की प्रक्रिया क्या कहलाती है?", "What is the process of finding and fixing errors in code called?", listOf("Debugging", "Formatting", "Bookmarking", "Phishing"), 0, "कोड की गलतियाँ (Bugs) खोजकर सुधारने को Debugging कहते हैं।"),
                McqSeed("AI से प्राप्त कोड या अध्ययन उत्तर का उपयोग करने का सबसे सही तरीका क्या है?", "What is the responsible way to use AI-generated answers or code?", listOf("स्वयं पढ़कर समझना व तथ्यों/आउटपुट की जांच करना", "बिना पढ़े सीधे जमा करना", "निजी OTP साझा करना", "पाठ्यपुस्तक फेंक देना"), 0, "AI सहायता को हमेशा समझकर और सत्यापित करके ही उपयोग करना चाहिए।")
            ),
            terms = listOf(
                DigitalSkillTerm("Algorithm", "समस्या हल करने के क्रमबद्ध चरण"),
                DigitalSkillTerm("Variable & Loop", "मान संग्रह व दोहराव की संरचना"),
                DigitalSkillTerm("Debugging", "त्रुटि (Bug) खोजकर सुधारना")
            ),
            visualCaptionHi = "Clear Prompt -> Input -> Logic (If/Else + Loop) -> Output & Verification"
        )
    )

    val allLessons: List<DigitalSkillLesson> by lazy {
        specs.flatMap { spec ->
            listOf(
                buildLesson(spec, DigitalSkillLevel.BEGINNER, "प्रारंभिक (Beginner)", spec.beginnerHi, spec.beginnerEn, spec.beginnerSteps, spec.beginnerExample, spec.beginnerMistake, spec.beginnerRevision, spec.beginnerExercises, spec.beginnerQuiz, LearningLevel.LEVEL_1),
                buildLesson(spec, DigitalSkillLevel.INTERMEDIATE, "मध्यम (Intermediate)", spec.interHi, spec.interEn, spec.interSteps, spec.interExample, spec.interMistake, spec.interRevision, spec.interExercises, spec.interQuiz, LearningLevel.LEVEL_2),
                buildLesson(spec, DigitalSkillLevel.ADVANCED, "उन्नत (Advanced)", spec.advHi, spec.advEn, spec.advSteps, spec.advExample, spec.advMistake, spec.advRevision, spec.advExercises, spec.advQuiz, LearningLevel.LEVEL_4)
            )
        }
    }

    private fun buildLesson(
        spec: CategoryLessonSpec,
        level: DigitalSkillLevel,
        levelLabelHi: String,
        hi: String,
        en: String,
        steps: List<String>,
        example: String,
        mistake: String,
        revision: List<String>,
        exercises: List<String>,
        quiz: List<McqSeed>,
        mcqDifficulty: LearningLevel
    ): DigitalSkillLesson {
        val lessonId = "ds_${spec.category.id}_${level.name.lowercase()}"
        return DigitalSkillLesson(
            id = lessonId,
            category = spec.category,
            level = level,
            titleEn = "${spec.category.titleEn} — ${level.labelEn}",
            titleHi = "${spec.category.titleHi} — $levelLabelHi",
            easyExplanationHi = hi,
            explanationEn = en,
            terminology = spec.terms,
            stepByStepHi = steps,
            practicalExamplesHi = listOf(example),
            visualCaptionHi = spec.visualCaptionHi,
            commonMistakesHi = listOf(mistake),
            quickRevisionHi = revision,
            practiceExercisesHi = exercises,
            mcqs = quiz.mapIndexed { idx, seed ->
                McqQuestion(
                    id = "${lessonId}_q${idx + 1}",
                    chapterId = lessonId,
                    topicTag = "${spec.category.titleEn} (${level.labelEn})",
                    questionEn = seed.qEn,
                    questionHi = seed.qHi,
                    options = seed.options,
                    correctOptionIndex = seed.correctIndex,
                    explanation = seed.explanation,
                    difficultyLevel = mcqDifficulty,
                    whyConceptMatters = "यह डिजिटल कौशल सुरक्षित, तेज़ और आत्मनिर्भर डिजिटल पढ़ाई व परीक्षा कार्य के लिए आवश्यक है।",
                    isDemoQuestion = false
                )
            }
        )
    }

    fun lessonFor(category: DigitalSkillCategory, level: DigitalSkillLevel): DigitalSkillLesson {
        return allLessons.first { it.category == category && it.level == level }
    }

    fun filterLessons(
        category: DigitalSkillCategory?,
        level: DigitalSkillLevel?,
        query: String
    ): List<DigitalSkillLesson> {
        val q = query.trim()
        return allLessons.filter { lesson ->
            val catMatch = category == null || lesson.category == category
            val lvlMatch = level == null || lesson.level == level
            val qMatch = q.isBlank() ||
                lesson.titleHi.contains(q, ignoreCase = true) ||
                lesson.titleEn.contains(q, ignoreCase = true) ||
                lesson.easyExplanationHi.contains(q, ignoreCase = true) ||
                lesson.terminology.any { it.termEn.contains(q, ignoreCase = true) || it.meaningHi.contains(q, ignoreCase = true) }
            catMatch && lvlMatch && qMatch
        }
    }

    fun findBestLessonForQuery(query: String): DigitalSkillLesson? {
        val tokens = query.lowercase().split(Regex("\\s+")).filter { it.length >= 3 }
        if (tokens.isEmpty()) return null
        return allLessons.maxByOrNull { lesson ->
            val corpus = "${lesson.category.titleEn} ${lesson.category.titleHi} ${lesson.easyExplanationHi} ${lesson.terminology.joinToString(" ") { it.termEn }}".lowercase()
            tokens.count { it in corpus }
        }?.takeIf { lesson ->
            val corpus = "${lesson.category.titleEn} ${lesson.category.titleHi} ${lesson.easyExplanationHi}".lowercase()
            tokens.any { it in corpus }
        }
    }
}
