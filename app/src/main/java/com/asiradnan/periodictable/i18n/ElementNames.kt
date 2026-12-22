package com.asiradnan.periodictable.i18n

import com.asiradnan.periodictable.data.Element
import com.asiradnan.periodictable.utils.banglaNames

fun Element.localizedName(language: AppLanguage): String {
    val index = atomicNumber - 1
    return when (language) {
        AppLanguage.ENGLISH -> name
        AppLanguage.BANGLA -> banglaNames.getOrElse(index) { name }
        AppLanguage.HINDI -> hindiNames.getOrElse(index) { name }
        AppLanguage.ARABIC -> arabicNames.getOrElse(index) { name }
        AppLanguage.URDU -> urduNames.getOrElse(index) { name }
        AppLanguage.SPANISH -> spanishNames.getOrElse(index) { name }
        AppLanguage.FRENCH -> frenchNames.getOrElse(index) { name }
        AppLanguage.GERMAN -> germanNames.getOrElse(index) { name }
        AppLanguage.JAPANESE -> japaneseNames.getOrElse(index) { name }
        AppLanguage.CHINESE -> chineseNames.getOrElse(index) { name }
    }
}

val hindiNames = listOf(
    "हाइड्रोजन", "हीलियम", "लिथियम", "बेरिलियम", "बोरॉन",
    "कार्बन", "नाइट्रोजन", "ऑक्सीजन", "फ़्लोरीन", "निऑन",
    "सोडियम", "मैग्नीशियम", "एल्युमीनियम", "सिलिकॉन", "फ़ॉस्फ़ोरस",
    "सल्फ़र", "क्लोरीन", "आर्गन", "पोटैशियम", "कैल्शियम",
    "स्कैंडियम", "टाइटेनियम", "वैनेडियम", "क्रोमियम", "मैंगनीज़",
    "लोहा", "कोबाल्ट", "निकल", "तांबा", "जस्ता",
    "गैलियम", "जर्मेनियम", "आर्सेनिक", "सेलेनियम", "ब्रोमीन",
    "क्रिप्टॉन", "रूबिडियम", "स्ट्रॉन्शियम", "इट्रियम", "ज़िरकोनियम",
    "नायोबियम", "मॉलिब्डेनम", "टेक्नेशियम", "रूथेनियम", "रोडियम",
    "पैलेडियम", "चांदी", "कैडमियम", "इंडियम", "टिन",
    "एंटीमनी", "टेल्यूरियम", "आयोडीन", "ज़ेनॉन", "सीज़ियम",
    "बेरियम", "लैंथेनम", "सीरियम", "प्रैसियोडीमियम", "नियोडीमियम",
    "प्रोमेथियम", "सैमेरियम", "यूरोपियम", "गैडोलिनियम", "टर्बियम",
    "डिस्प्रोसियम", "होल्मियम", "अर्बियम", "थुलियम", "इटर्बियम",
    "ल्यूटिशियम", "हैफ़्नियम", "टैंटलम", "टंगस्टन", "रेनियम",
    "ऑस्मियम", "इरीडियम", "प्लैटिनम", "सोना", "पारा",
    "थैलियम", "सीसा", "बिस्मथ", "पोलोनियम", "एस्टाटीन",
    "रेडॉन", "फ़्रांसियम", "रेडियम", "एक्टिनियम", "थोरियम",
    "प्रोटैक्टिनियम", "यूरेनियम", "नेप्ट्यूनियम", "प्लूटोनियम", "अमेरिशियम",
    "क्यूरियम", "बर्केलियम", "कैलिफ़ोर्नियम", "आइंस्टीनियम", "फ़र्मियम",
    "मेंडेलीवियम", "नोबेलियम", "लॉरेंशियम", "रदरफ़ोर्डियम", "डब्नियम",
    "सीबोर्गियम", "बोरियम", "हैसियम", "माइट्नेरियम", "डार्मस्टैडटियम",
    "रॉन्टजनियम", "कोपरनीशियम", "निहोनियम", "फ़्लेरोवियम", "मॉस्कोवियम",
    "लिवरमोरियम", "टेनेसीन", "ऑगनेसन"
)

val arabicNames = listOf(
    "هيدروجين", "هيليوم", "ليثيوم", "بيريليوم", "بورون",
    "كربون", "نيتروجين", "أكسجين", "فلور", "نيون",
    "صوديوم", "مغنيسيوم", "ألومنيوم", "سيليكون", "فوسفور",
    "كبريت", "كلور", "أرجون", "بوتاسيوم", "كالسيوم",
    "سكانديوم", "تيتانيوم", "فاناديوم", "كروم", "منغنيز",
    "حديد", "كوبالت", "نيكل", "نحاس", "زنك",
    "غاليوم", "جرمانيوم", "زرنيخ", "سيلينيوم", "بروم",
    "كريبتون", "روبيديوم", "سترونشيوم", "إتريوم", "زركونيوم",
    "نيوبيوم", "موليبدنوم", "تكنيشيوم", "روثينيوم", "روديوم",
    "بالاديوم", "فضة", "كادميوم", "إنديوم", "قصدير",
    "إثمد", "تيلوريوم", "يود", "زينون", "سيزيوم",
    "باريوم", "لانثانوم", "سيريوم", "براسيوديميوم", "نيوديميوم",
    "بروميثيوم", "ساماريوم", "يوروبيوم", "غادولينيوم", "تيربيوم",
    "ديسبروسيوم", "هولميوم", "إربيوم", "ثوليوم", "إتيربيوم",
    "لوتيتيوم", "هافنيوم", "تانتالوم", "تنجستن", "رينيوم",
    "أوزميوم", "إريديوم", "بلاتين", "ذهب", "زئبق",
    "ثاليوم", "رصاص", "بزموت", "بولونيوم", "أستاتين",
    "رادون", "فرانسيوم", "راديوم", "أكتينيوم", "ثوريوم",
    "بروتكتينيوم", "يورانيوم", "نبتونيوم", "بلوتونيوم", "أمريسيوم",
    "كوريوم", "بركيليوم", "كاليفورنيوم", "أينشتاينيوم", "فيرميوم",
    "مندليفيوم", "نوبليوم", "لورنسيوم", "رذرفورديوم", "دوبنيوم",
    "سيبورغيوم", "بوريوم", "هاسيوم", "مايتنريوم", "دارمشتاتيوم",
    "رونتجينيوم", "كوبرنيسيوم", "نيهونيوم", "فليروفيوم", "موسكوفيوم",
    "ليفرموريوم", "تينيسين", "أوغانيسون"
)

val urduNames = listOf(
    "ہائیڈروجن", "ہیلیم", "لیتھیم", "بیریلیم", "بورون",
    "کاربن", "نائٹروجن", "آکسیجن", "فلورین", "نیون",
    "سوڈیم", "میگنیشیم", "ایلومینیم", "سلیکون", "فاسفورس",
    "سلفر", "کلورین", "آرگون", "پوٹاشیم", "کیلشیم",
    "اسکینڈیم", "ٹائٹینیم", "وینیڈیم", "کرومیم", "مینگنیز",
    "لوہا", "کوبالٹ", "نکل", "تانبا", "جست",
    "گیلیم", "جرمینیم", "آرسینک", "سیلینیم", "برومین",
    "کرپٹون", "روبیڈیم", "اسٹرونشیم", "یٹریم", "زرکونیم",
    "نائوبیم", "مولبڈینم", "ٹیکنیٹیم", "روتھینیم", "روڈیم",
    "پیلیڈیم", "چاندی", "کیڈمیم", "انڈیم", "ٹن",
    "اینٹیمنی", "ٹیلوریم", "آیوڈین", "زینون", "سیزیم",
    "بیریم", "لینتھینم", "سیریم", "پریسیوڈیمیم", "نیوڈیمیم",
    "پرومیتھیم", "سمیریم", "یوروپیم", "گیڈولینیم", "ٹربیم",
    "ڈسپروسیم", "ہولمیم", "اربیم", "تھولیم", "یٹربیم",
    "لوٹیشیم", "ہیفنیم", "ٹینٹلم", "ٹنگسٹن", "رہینیم",
    "آسمیم", "اریڈیم", "پلاٹینم", "سونا", "پارہ",
    "تھیلیم", "سیسہ", "بسمتھ", "پولونیم", "ایسٹیٹین",
    "ریڈون", "فرانشیم", "ریڈیم", "ایکٹینیم", "تھوریم",
    "پروٹیکٹینیم", "یورینیم", "نیپچونیم", "پلوٹونیم", "امریشیم",
    "کیوریم", "برکیلیم", "کیلیفورنیم", "آئنسٹائنیم", "فرمیم",
    "مینڈیلیویم", "نوبیلیم", "لارنشیم", "ردرفورڈیم", "ڈبنیم",
    "سیبورگیم", "بوہریم", "ہیسیم", "مائٹنریم", "ڈارمسٹیٹیم",
    "روئنٹجینیم", "کوپرنیشیم", "نہونیم", "فلیروویم", "ماسکوویم",
    "لیورموریم", "ٹینیسین", "اوگنیسون"
)

val spanishNames = listOf(
    "Hidrógeno", "Helio", "Litio", "Berilio", "Boro",
    "Carbono", "Nitrógeno", "Oxígeno", "Flúor", "Neón",
    "Sodio", "Magnesio", "Aluminio", "Silicio", "Fósforo",
    "Azufre", "Cloro", "Argón", "Potasio", "Calcio",
    "Escandio", "Titanio", "Vanadio", "Cromo", "Manganeso",
    "Hierro", "Cobalto", "Níquel", "Cobre", "Zinc",
    "Galio", "Germanio", "Arsénico", "Selenio", "Bromo",
    "Kriptón", "Rubidio", "Estroncio", "Itrio", "Circonio",
    "Niobio", "Molibdeno", "Tecnecio", "Rutenio", "Rodio",
    "Paladio", "Plata", "Cadmio", "Indio", "Estaño",
    "Antimonio", "Telurio", "Yodo", "Xenón", "Cesio",
    "Bario", "Lantano", "Cerio", "Praseodimio", "Neodimio",
    "Prometio", "Samario", "Europio", "Gadolinio", "Terbio",
    "Disprosio", "Holmio", "Erbio", "Tulio", "Iterbio",
    "Lutecio", "Hafnio", "Tántalo", "Wolframio", "Renio",
    "Osmio", "Iridio", "Platino", "Oro", "Mercurio",
    "Talio", "Plomo", "Bismuto", "Polonio", "Astato",
    "Radón", "Francio", "Radio", "Actinio", "Torio",
    "Protactinio", "Uranio", "Neptunio", "Plutonio", "Americio",
    "Curio", "Berkelio", "Californio", "Einstenio", "Fermio",
    "Mendelevio", "Nobelio", "Lawrencio", "Rutherfordio", "Dubnio",
    "Seaborgio", "Bohrio", "Hasio", "Meitnerio", "Darmstatio",
    "Roentgenio", "Copernicio", "Nihonio", "Flerovio", "Moscovio",
    "Livermorio", "Teneso", "Oganesón"
)

val frenchNames = listOf(
    "Hydrogène", "Hélium", "Lithium", "Béryllium", "Bore",
    "Carbone", "Azote", "Oxygène", "Fluor", "Néon",
    "Sodium", "Magnésium", "Aluminium", "Silicium", "Phosphore",
    "Soufre", "Chlore", "Argon", "Potassium", "Calcium",
    "Scandium", "Titane", "Vanadium", "Chrome", "Manganèse",
    "Fer", "Cobalt", "Nickel", "Cuivre", "Zinc",
    "Gallium", "Germanium", "Arsenic", "Sélénium", "Brome",
    "Krypton", "Rubidium", "Strontium", "Yttrium", "Zirconium",
    "Niobium", "Molybdène", "Technétium", "Ruthénium", "Rhodium",
    "Palladium", "Argent", "Cadmium", "Indium", "Étain",
    "Antimoine", "Tellure", "Iode", "Xénon", "Césium",
    "Baryum", "Lanthane", "Cérium", "Praséodyme", "Néodyme",
    "Prométhium", "Samarium", "Europium", "Gadolinium", "Terbium",
    "Dysprosium", "Holmium", "Erbium", "Thulium", "Ytterbium",
    "Lutécium", "Hafnium", "Tantale", "Tungstène", "Rhénium",
    "Osmium", "Iridium", "Platine", "Or", "Mercure",
    "Thallium", "Plomb", "Bismuth", "Polonium", "Astate",
    "Radon", "Francium", "Radium", "Actinium", "Thorium",
    "Protactinium", "Uranium", "Neptunium", "Plutonium", "Américium",
    "Curium", "Berkélium", "Californium", "Einsteinium", "Fermium",
    "Mendélévium", "Nobélium", "Lawrencium", "Rutherfordium", "Dubnium",
    "Seaborgium", "Bohrium", "Hassium", "Meitnérium", "Darmstadtium",
    "Roentgenium", "Copernicium", "Nihonium", "Flérovium", "Moscovium",
    "Livermorium", "Tennesse", "Oganesson"
)

val germanNames = listOf(
    "Wasserstoff", "Helium", "Lithium", "Beryllium", "Bor",
    "Kohlenstoff", "Stickstoff", "Sauerstoff", "Fluor", "Neon",
    "Natrium", "Magnesium", "Aluminium", "Silicium", "Phosphor",
    "Schwefel", "Chlor", "Argon", "Kalium", "Calcium",
    "Scandium", "Titan", "Vanadium", "Chrom", "Mangan",
    "Eisen", "Cobalt", "Nickel", "Kupfer", "Zink",
    "Gallium", "Germanium", "Arsen", "Selen", "Brom",
    "Krypton", "Rubidium", "Strontium", "Yttrium", "Zirconium",
    "Niob", "Molybdän", "Technetium", "Ruthenium", "Rhodium",
    "Palladium", "Silber", "Cadmium", "Indium", "Zinn",
    "Antimon", "Tellur", "Iod", "Xenon", "Caesium",
    "Barium", "Lanthan", "Cer", "Praseodym", "Neodym",
    "Promethium", "Samarium", "Europium", "Gadolinium", "Terbium",
    "Dysprosium", "Holmium", "Erbium", "Thulium", "Ytterbium",
    "Lutetium", "Hafnium", "Tantal", "Wolfram", "Rhenium",
    "Osmium", "Iridium", "Platin", "Gold", "Quecksilber",
    "Thallium", "Blei", "Bismut", "Polonium", "Astat",
    "Radon", "Francium", "Radium", "Actinium", "Thorium",
    "Protactinium", "Uran", "Neptunium", "Plutonium", "Americium",
    "Curium", "Berkelium", "Californium", "Einsteinium", "Fermium",
    "Mendelevium", "Nobelium", "Lawrencium", "Rutherfordium", "Dubnium",
    "Seaborgium", "Bohrium", "Hassium", "Meitnerium", "Darmstadtium",
    "Roentgenium", "Copernicium", "Nihonium", "Flerovium", "Moscovium",
    "Livermorium", "Tenness", "Oganesson"
)

val japaneseNames = listOf(
    "水素", "ヘリウム", "リチウム", "ベリリウム", "ホウ素",
    "炭素", "窒素", "酸素", "フッ素", "ネオン",
    "ナトリウム", "マグネシウム", "アルミニウム", "ケイ素", "リン",
    "硫黄", "塩素", "アルゴン", "カリウム", "カルシウム",
    "スカンジウム", "チタン", "バナジウム", "クロム", "マンガン",
    "鉄", "コバルト", "ニッケル", "銅", "亜鉛",
    "ガリウム", "ゲルマニウム", "ヒ素", "セレン", "臭素",
    "クリプトン", "ルビジウム", "ストロンチウム", "イットリウム", "ジルコニウム",
    "ニオブ", "モリブデン", "テクネチウム", "ルテニウム", "ロジウム",
    "パラジウム", "銀", "カドミウム", "インジウム", "スズ",
    "アンチモン", "テルル", "ヨウ素", "キセノン", "セシウム",
    "バリウム", "ランタン", "セリウム", "プラセオジム", "ネオジム",
    "プロメチウム", "サマリウム", "ユウロピウム", "ガドリニウム", "テルビウム",
    "ジスプロシウム", "ホルミウム", "エルビウム", "ツリウム", "イッテルビウム",
    "ルテチウム", "ハフニウム", "タンタル", "タングステン", "レニウム",
    "オスミウム", "イリジウム", "白金", "金", "水銀",
    "タリウム", "鉛", "ビスマス", "ポロニウム", "アスタチン",
    "ラドン", "フランシウム", "ラジウム", "アクチニウム", "トリウム",
    "プロトアクチニウム", "ウラン", "ネプツニウム", "プルトニウム", "アメリシウム",
    "キュリウム", "バークリウム", "カリホルニウム", "アインスタイニウム", "フェルミウム",
    "メンデレビウム", "ノーベリウム", "ローレンシウム", "ラザホージウム", "ドブニウム",
    "シーボーギウム", "ボーリウム", "ハッシウム", "マイトネリウム", "ダームスタチウム",
    "レントゲニウム", "コペルニシウム", "ニホニウム", "フレロビウム", "モスコビウム",
    "リバモリウム", "テネシン", "オガネソン"
)

val chineseNames = listOf(
    "氢", "氦", "锂", "铍", "硼",
    "碳", "氮", "氧", "氟", "氖",
    "钠", "镁", "铝", "硅", "磷",
    "硫", "氯", "氩", "钾", "钙",
    "钪", "钛", "钒", "铬", "锰",
    "铁", "钴", "镍", "铜", "锌",
    "镓", "锗", "砷", "硒", "溴",
    "氪", "铷", "锶", "钇", "锆",
    "铌", "钼", "锝", "钌", "铑",
    "钯", "银", "镉", "铟", "锡",
    "锑", "碲", "碘", "氙", "铯",
    "钡", "镧", "铈", "镨", "钕",
    "钷", "钐", "铕", "钆", "铽",
    "镝", "钬", "铒", "铥", "镱",
    "镥", "铪", "钽", "钨", "铼",
    "锇", "铱", "铂", "金", "汞",
    "铊", "铅", "铋", "钋", "砹",
    "氡", "钫", "镭", "锕", "钍",
    "镤", "铀", "镎", "钚", "镅",
    "锔", "锫", "锎", "锿", "镄",
    "钔", "锘", "铹", "𬬻", "𬭊",
    "𬭳", "𬭛", "𬭶", "鿏", "𫟼",
    "𬬭", "鿔", "鿭", "𫓧", "镆",
    "𫟷", "鿬", "鿫"
)
