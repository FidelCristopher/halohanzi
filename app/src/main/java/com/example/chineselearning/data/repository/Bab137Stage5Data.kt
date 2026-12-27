package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 137 (New HSK 5) — Stage 5: 雪糕, 以, 雨水, 着凉
val bab137Stage5Part1Exercises = listOf(
    Exercise(
        id = "u137_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雪糕",
        targetPinyin = "xuěgāo",
        targetTranslation = "es krim batang",
        correctAnswer = "es krim batang",
        audioToSpeak = "雪糕",
        pictureOptions = listOf(
            PictureOption("u137_s5_p1_q1_o_1", "es krim batang", "", R.drawable.art_food_cake, true),
            PictureOption("u137_s5_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s5_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u137_s5_p1_q1_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u137_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以",
        targetPinyin = "yǐ",
        targetTranslation = "dengan / menggunakan / agar",
        correctAnswer = "dengan / menggunakan / agar",
        audioToSpeak = "以",
        pictureOptions = listOf(
            PictureOption("u137_s5_p1_q2_o_1", "dengan / menggunakan / agar", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u137_s5_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u137_s5_p1_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u137_s5_p1_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u137_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s5_p1_q3_1", "雪糕", "xuěgāo", "es krim batang"),
            MatchPairItem("u137_s5_p1_q3_2", "以", "yǐ", "dengan / agar"),
            MatchPairItem("u137_s5_p1_q3_3", "炎热", "yánrè", "panas terik"),
            MatchPairItem("u137_s5_p1_q3_4", "为主", "wéizhǔ", "berfokus pada")
        )
    ),

    Exercise(
        id = "u137_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es krim batang",
        sentenceWithBlank = "雪糕 (________)",
        targetHanzi = "雪糕",
        targetPinyin = "xuěgāo",
        correctAnswer = "xuegao",
        keyboardKeys = listOf("x", "u", "e", "g", "a", "o", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "雪糕"
    ),

    Exercise(
        id = "u137_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan / menggunakan / agar",
        sentenceWithBlank = "以 (________)",
        targetHanzi = "以",
        targetPinyin = "yǐ",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "以"
    ),

    Exercise(
        id = "u137_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "盛夏 午后 吃 一 根 冰凉 的 绿豆 雪糕 真是 太 解暑 了",
        targetPinyin = "Shèngxià wǔhòu chī yì gēn bīngliáng de lǜdòu xuěgāo zhēnshì tài jiěshǔ le",
        targetTranslation = "Siang terik musim panas makan sebatang es krim kacang hijau dingin sungguh menyegarkan.",
        options = listOf(
            "Siang terik musim panas makan sebatang es krim kacang hijau dingin sungguh menyegarkan.",
            "Pagi dingin musim gugur minum segelas air hangat membuat tenggorokan terasa nyaman.",
            "Sore cerah akhir pekan bersepeda di tepi sungai membuat pikiran jauh lebih santai.",
            "Malam tenang sebelum tidur membaca beberapa halaman novel membantu tidur lebih pulas."
        ),
        correctAnswer = "Siang terik musim panas makan sebatang es krim kacang hijau dingin sungguh menyegarkan.",
        audioToSpeak = "盛夏午后吃一根冰凉的绿豆雪糕真是太解暑了。"
    ),

    Exercise(
        id = "u137_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 生态 公园 以 保护 原生 湿地 和 候鸟 栖息地 为主",
        targetPinyin = "Zhè zuò shēngtài gōngyuán yǐ bǎohù yuánshēng shīdì hé hòuniǎo qīxīdì wéizhǔ",
        targetTranslation = "Taman ekologi ini berfokus pada pelestarian lahan basah alami dan habitat burung migran.",
        options = listOf(
            "Taman ekologi ini berfokus pada pelestarian lahan basah alami dan habitat burung migran.",
            "Pasar tradisional ini buka sejak subuh menjual sayuran segar dari desa sekitar.",
            "Perpustakaan daerah ini baru saja menambah koleksi buku sains populer untuk remaja.",
            "Stasiun kereta ini menyediakan loker penyimpanan bagasi otomatis di dekat pintu keluar."
        ),
        correctAnswer = "Taman ekologi ini berfokus pada pelestarian lahan basah alami dan habitat burung migran.",
        audioToSpeak = "这座生态公园以保护原生湿地和候鸟栖息地为主。"
    ),

    Exercise(
        id = "u137_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天 太 热 了 咱们 去 便利店 买 两 根 雪糕 吃 吧",
        targetPinyin = "Tiān tài rè le zánmen qù biànlìdiàn mǎi liǎng gēn xuěgāo chī ba",
        targetTranslation = "Cuaca panas sekali, yuk kita ke minimarket beli dua batang es krim.",
        sentenceWithBlank = "Cuaca panas sekali, yuk kita ke minimarket beli dua batang ________.",
        options = listOf("es krim", "baterai", "kabut", "air hujan"),
        correctAnswer = "es krim",
        audioToSpeak = "天太热了咱们去便利店买两根雪糕吃吧。"
    ),

    Exercise(
        id = "u137_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Restoran ini mengutamakan masakan rumahan yang sehat dan rendah minyak.",
        targetHanzi = "这 家 餐馆 以 清淡 家常菜 为主",
        targetPinyin = "Zhè jiā cānguǎn yǐ qīngdàn jiāchángcài wéizhǔ",
        wordChips = listOf("这:Zhè", "家:jiā", "餐馆:cānguǎn", "以:yǐ", "清淡:qīngdàn", "家常菜:jiāchángcài", "为主:wéizhǔ"),
        correctAnswer = "这,家,餐馆,以,清淡,家常菜,为主",
        illustrationRes = 0,
        audioToSpeak = "这家餐馆以清淡家常菜为主。"
    ),

    Exercise(
        id = "u137_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan makan terlalu banyak es krim agar perut tidak sakit.",
        targetHanzi = "别 吃 太 多 雪糕 以免 肚子 不舒服",
        targetPinyin = "Bié chī tài duō xuěgāo yǐmiǎn dùzi bùshūfu",
        wordChips = listOf("别:Bié", "吃:chī", "太:tài", "多:duō", "雪糕:xuěgāo", "以免:yǐmiǎn", "肚子:dùzi", "不舒服:bùshūfu"),
        correctAnswer = "别,吃,太,多,雪糕,以免,肚子,不舒服",
        audioToSpeak = "别吃太多雪糕以免肚子不舒服。"
    )
)

val bab137Stage5Part2Exercises = listOf(
    Exercise(
        id = "u137_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雨水",
        targetPinyin = "yǔshuǐ",
        targetTranslation = "air hujan",
        correctAnswer = "air hujan",
        audioToSpeak = "雨水",
        pictureOptions = listOf(
            PictureOption("u137_s5_p2_q1_o_1", "air hujan", "", R.drawable.art_weather_rain, true),
            PictureOption("u137_s5_p2_q1_o_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u137_s5_p2_q1_o_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u137_s5_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u137_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着凉",
        targetPinyin = "zháoliáng",
        targetTranslation = "masuk angin / kedinginan",
        correctAnswer = "masuk angin / kedinginan",
        audioToSpeak = "着凉",
        pictureOptions = listOf(
            PictureOption("u137_s5_p2_q2_o_1", "masuk angin / kedinginan", "", R.drawable.art_weather_cold, true),
            PictureOption("u137_s5_p2_q2_o_2", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u137_s5_p2_q2_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s5_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u137_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s5_p2_q3_1", "雨水", "yǔshuǐ", "air hujan"),
            MatchPairItem("u137_s5_p2_q3_2", "着凉", "zháoliáng", "masuk angin"),
            MatchPairItem("u137_s5_p2_q3_3", "庄稼", "zhuāngjia", "tanaman pangan"),
            MatchPairItem("u137_s5_p2_q3_4", "保暖", "bǎonuǎn", "menjaga hangat")
        )
    ),

    Exercise(
        id = "u137_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air hujan",
        sentenceWithBlank = "雨水 (________)",
        targetHanzi = "雨水",
        targetPinyin = "yǔshuǐ",
        correctAnswer = "yushui",
        keyboardKeys = listOf("y", "u", "s", "h", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "雨水"
    ),

    Exercise(
        id = "u137_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk angin / kedinginan",
        sentenceWithBlank = "着凉 (________)",
        targetHanzi = "着凉",
        targetPinyin = "zháoliáng",
        correctAnswer = "zhaoliang",
        keyboardKeys = listOf("z", "h", "a", "o", "l", "i", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "着凉"
    ),

    Exercise(
        id = "u137_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 春天 雨水 充沛 田 里 的 庄稼 长 得 格外 茁壮",
        targetPinyin = "Jīnnián chūntiān yǔshuǐ chōngpèi tián lǐ de zhuāngjia zhǎng de géwài zhuózhuàng",
        targetTranslation = "Musim semi tahun ini air hujan melimpah sehingga tanaman di ladang tumbuh sangat subur.",
        options = listOf(
            "Musim semi tahun ini air hujan melimpah sehingga tanaman di ladang tumbuh sangat subur.",
            "Akhir pekan ini jalanan kota sangat lancar sehingga perjalanan ke bandara hanya setengah jam.",
            "Malam hari ini udara di kamar terasa nyaman setelah jendela dibuka sebentar.",
            "Pagi hari ini toko roti sangat ramai karena ada promo roti gandum panggang."
        ),
        correctAnswer = "Musim semi tahun ini air hujan melimpah sehingga tanaman di ladang tumbuh sangat subur.",
        audioToSpeak = "今年春天雨水充沛田里的庄稼长得格外茁壮。"
    ),

    Exercise(
        id = "u137_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 睡觉 记得 盖 好 被子 别 踢 被子 免得 着凉 感冒",
        targetPinyin = "Wǎnshang shuìjiào jìde gài hǎo bèizi bié tī bèizi miǎnde zháoliáng gǎnmào",
        targetTranslation = "Saat tidur malam ingat pakai selimut dengan baik, jangan ditendang agar tidak masuk angin dan flu.",
        options = listOf(
            "Saat tidur malam ingat pakai selimut dengan baik, jangan ditendang agar tidak masuk angin dan flu.",
            "Saat keluar rumah ingat bawa kunci cadangan agar tidak terkunci di luar malam hari.",
            "Saat memasak sup ingat kecilkan api agar kuahnya meresap sempurna dan tidak meluap.",
            "Saat bersepeda di jalan raya ingat kenakan helm pelindung dan patuhi lampu lalu lintas."
        ),
        correctAnswer = "Saat tidur malam ingat pakai selimut dengan baik, jangan ditendang agar tidak masuk angin dan flu.",
        audioToSpeak = "晚上睡觉记得盖好被子别踢被子免得着凉感冒。"
    ),

    Exercise(
        id = "u137_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "淋 了 雨 回家 赶紧 换 干 衣服 防止 受寒 着凉",
        targetPinyin = "Lín le yǔ huíjiā gǎnjǐn huàn gān yīfu fángzhǐ shòuhán zháoliáng",
        targetTranslation = "Setelah kehujanan pulang ke rumah, segera ganti baju kering untuk mencegah masuk angin.",
        sentenceWithBlank = "Setelah kehujanan pulang ke rumah, segera ganti baju kering untuk mencegah ________.",
        options = listOf("masuk angin", "menghangat", "menunggu", "melambangkan"),
        correctAnswer = "masuk angin",
        audioToSpeak = "淋了雨回家赶紧换干衣服防止受寒着凉。"
    ),

    Exercise(
        id = "u137_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taman itu mengumpulkan air hujan untuk menyiram tanaman hias.",
        targetHanzi = "公园 收集 雨水 用来 浇灌 花草",
        targetPinyin = "Gōngyuán shōují yǔshuǐ yònglái jiāoguàn huācǎo",
        wordChips = listOf("公园:Gōngyuán", "收集:shōují", "雨水:yǔshuǐ", "用来:yònglái", "浇灌:jiāoguàn", "花草:huācǎo"),
        correctAnswer = "公园,收集,雨水,用来,浇灌,花草",
        illustrationRes = 0,
        audioToSpeak = "公园收集雨水用来浇灌花草。"
    ),

    Exercise(
        id = "u137_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini anginnya cukup dingin, pakailah jaket agar tidak masuk angin.",
        targetHanzi = "晚上 风 凉 多 穿 点 别 着凉",
        targetPinyin = "Wǎnshang fēng liáng duō chuān diǎn bié zháoliáng",
        wordChips = listOf("晚上:Wǎnshang", "风:fēng", "凉:liáng", "多:duō", "穿:chuān", "点:diǎn", "别:bié", "着凉:zháoliáng"),
        correctAnswer = "晚上,风,凉,多,穿,点,别,着凉",
        audioToSpeak = "晚上风凉多穿点别着凉。"
    )
)
