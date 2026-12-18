package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage5Part1Exercises = listOf(
    Exercise(
        id = "u84_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市区",
        targetPinyin = "shìqū",
        targetTranslation = "pusat kota",
        correctAnswer = "pusat kota",
        audioToSpeak = "市区",
        pictureOptions = listOf(
            PictureOption("u84_s5_p1_opt1_1", "pusat kota", "", R.drawable.art_work_office, true),
            PictureOption("u84_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u84_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u84_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u84_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pusat kota banyak gedung pencakar langit dan pusat perbelanjaan modern.",
        targetHanzi = "市区 里 有 很多 高楼 和 现代 商场 。",
        targetPinyin = "Shìqū lǐ yǒu hěnduō gāolóu hé xiàndài shāngchǎng .",
        wordChips = listOf("市区:Shìqū", "里:lǐ", "有:yǒu", "很多:hěnduō", "高楼:gāolóu", "和:hé", "现代:xiàndài", "商场:shāngchǎng", "。:."),
        correctAnswer = "市区,里,有,很多,高楼,和,现代,商场,。",
        audioToSpeak = "市区里有很多高楼和现代商场。"
    ),

    Exercise(
        id = "u84_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s5_p1_m3_1", "市区", "shìqū", "pusat kota"),
            MatchPairItem("u84_s5_p1_m3_2", "随便", "suíbiàn", "santai / terserah"),
            MatchPairItem("u84_s5_p1_m3_3", "高楼", "gāolóu", "gedung tinggi"),
            MatchPairItem("u84_s5_p1_m3_4", "拘束", "jūshù", "canggung / kaku")
        )
    ),

    Exercise(
        id = "u84_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pusat kota",
        sentenceWithBlank = "市区 (________)",
        targetHanzi = "市区",
        targetPinyin = "shìqū",
        correctAnswer = "shiqu",
        keyboardKeys = listOf("s", "h", "i", "q", "u", "a", "e", "o", "n", "g", "b", "d"),
        audioToSpeak = "市区"
    ),

    Exercise(
        id = "u84_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Datang ke rumah saya silakan santai saja, jangan sungkan.",
        targetHanzi = "到 我 家 来 请 随便 坐 ， 别 客气 。",
        targetPinyin = "Dào wǒ jiā lái qǐng suíbiàn zuò , bié kèqi .",
        wordChips = listOf("到:Dào", "我:wǒ", "家:jiā", "来:lái", "请:qǐng", "随便:suíbiàn", "坐:zuò", "，:,", "别:bié", "客气:kèqi", "。:."),
        correctAnswer = "到,我,家,来,请,随便,坐,，,别,客气,。",
        illustrationRes = 0,
        audioToSpeak = "到我家来请随便坐，别客气。"
    ),

    Exercise(
        id = "u84_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 公共 场合 不 可以 随便 乱 放 杂物 。",
        targetPinyin = "Zài gōnggòng chǎnghé bù kěyǐ suíbiàn luàn fàng záwù .",
        targetTranslation = "Di ruang publik tidak boleh meletakkan barang sembarangan sesuka hati.",
        correctAnswer = "Zài gōnggòng chǎnghé bù kěyǐ suíbiàn luàn fàng záwù .\n在 公共 场合 不 可以 随便 乱 放 杂物 。",
        options = listOf(
            "Zài gōnggòng chǎnghé bù kěyǐ suíbiàn luàn fàng záwù .\n在 公共 场合 不 可以 随便 乱 放 杂物 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 餐厅 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "在公共场合不可以随便乱放杂物。"
    ),

    Exercise(
        id = "u84_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随便",
        targetPinyin = "suíbiàn",
        targetTranslation = "santai / sesuka hati",
        correctAnswer = "santai / sesuka hati",
        audioToSpeak = "随便",
        pictureOptions = listOf(
            PictureOption("u84_s5_p1_opt7_1", "santai / sesuka hati", "", R.drawable.art_fam_chair, true),
            PictureOption("u84_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u84_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u84_s5_p1_opt7_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u84_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "santai / terserah",
        sentenceWithBlank = "随便 (________)",
        targetHanzi = "随便",
        targetPinyin = "suíbiàn",
        correctAnswer = "suibian",
        keyboardKeys = listOf("s", "u", "i", "b", "a", "n", "e", "o", "g", "c", "d", "h"),
        audioToSpeak = "随便"
    ),

    Exercise(
        id = "u84_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah ini letaknya sangat dekat dengan pusat kota sehingga belanja mudah.",
        targetHanzi = "这套 房子 离 市区 很 近 ， 购物 很 方便 。",
        targetPinyin = "Zhètào fángzi lí shìqū hěn jìn , gòuwù hěn fāngbiàn .",
        wordChips = listOf("这套:Zhètào", "房子:fángzi", "离:lí", "市区:shìqū", "很:hěn", "近:jìn", "，:,", "购物:gòuwù", "很:hěn", "方便:fāngbiàn", "。:."),
        correctAnswer = "这套,房子,离,市区,很,近,，,购物,很,方便,。",
        audioToSpeak = "这套房子离市区很近，购物很方便。"
    ),

    Exercise(
        id = "u84_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s5_p1_m10_1", "市区", "shìqū", "area perkotaan"),
            MatchPairItem("u84_s5_p1_m10_2", "随便", "suíbiàn", "bebas / santai"),
            MatchPairItem("u84_s5_p1_m10_3", "公共", "gōnggòng", "umum / publik"),
            MatchPairItem("u84_s5_p1_m10_4", "购物", "gòuwù", "berbelanja")
        )
    )
)

val bab84Stage5Part2Exercises = listOf(
    Exercise(
        id = "u84_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "院子",
        targetPinyin = "yuànzi",
        targetTranslation = "halaman rumah",
        correctAnswer = "halaman rumah",
        audioToSpeak = "院子",
        pictureOptions = listOf(
            PictureOption("u84_s5_p2_opt1_1", "halaman rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u84_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u84_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u84_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di halaman rumah nenek tertanam banyak bunga dan pohon buah.",
        targetHanzi = "奶奶 家 的 院子 里 种 着 很多 花草 。",
        targetPinyin = "Nǎinai jiā de yuànzi lǐ zhòng zhe hěnduō huācǎo .",
        wordChips = listOf("奶奶:Nǎinai", "家:jiā", "的:de", "院子:yuànzi", "里:lǐ", "种:zhòng", "着:zhe", "很多:hěnduō", "花草:huācǎo", "。:."),
        correctAnswer = "奶奶,家,的,院子,里,种,着,很多,花草,。",
        audioToSpeak = "奶奶家的院子里种着很多花草。"
    ),

    Exercise(
        id = "u84_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s5_p2_m3_1", "院子", "yuànzi", "halaman rumah"),
            MatchPairItem("u84_s5_p2_m3_2", "租", "zū", "menyewa"),
            MatchPairItem("u84_s5_p2_m3_3", "花草", "huācǎo", "bunga & tanaman"),
            MatchPairItem("u84_s5_p2_m3_4", "挂", "guà", "menggantung")
        )
    ),

    Exercise(
        id = "u84_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halaman rumah",
        sentenceWithBlank = "院子 (________)",
        targetHanzi = "院子",
        targetPinyin = "yuànzi",
        correctAnswer = "yuanzi",
        keyboardKeys = listOf("y", "u", "a", "n", "z", "i", "e", "o", "g", "b", "d", "h"),
        audioToSpeak = "院子"
    ),

    Exercise(
        id = "u84_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah lulus kuliah, saya menyewa satu kamar dekat kantor.",
        targetHanzi = "大学 毕业 后 ， 我 在 公司 附近 租 了 一 间 房 。",
        targetPinyin = "Dàxué bìyè hòu , wǒ zài gōngsī fùjìn zū le yì jiān fáng .",
        wordChips = listOf("大学:Dàxué", "毕业:bìyè", "后:hòu", "，:,", "我:wǒ", "在:zài", "公司:gōngsī", "附近:fùjìn", "租:zū", "了:le", "一:yì", "间:jiān", "房:fáng", "。:."),
        correctAnswer = "大学,毕业,后,，,我,在,公司,附近,租,了,一,间,房,。",
        illustrationRes = 0,
        audioToSpeak = "大学毕业后，我在公司附近租了一间房。"
    ),

    Exercise(
        id = "u84_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 墙 上 挂 着 一 幅 漂亮 的 山水画 。",
        targetPinyin = "Kètīng qiáng shàng guà zhe yì fú piàoliang de shānshuǐhuà .",
        targetTranslation = "Di dinding ruang tamu tergantung sebuah lukisan pemandangan gunung dan air yang indah.",
        correctAnswer = "Kètīng qiáng shàng guà zhe yì fú piàoliang de shānshuǐhuà .\n客厅 墙 上 挂 着 一 幅 漂亮 的 山水画 。",
        options = listOf(
            "Kètīng qiáng shàng guà zhe yì fú piàoliang de shānshuǐhuà .\n客厅 墙 上 挂 着 一 幅 漂亮 的 山水画 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "客厅墙上挂着一幅漂亮的山水画。"
    ),

    Exercise(
        id = "u84_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "租",
        targetPinyin = "zū",
        targetTranslation = "menyewa",
        correctAnswer = "menyewa",
        audioToSpeak = "租",
        pictureOptions = listOf(
            PictureOption("u84_s5_p2_opt7_1", "menyewa", "", R.drawable.art_edu_notebook, true),
            PictureOption("u84_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u84_s5_p2_opt7_3", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u84_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u84_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyewa",
        sentenceWithBlank = "租 (________)",
        targetHanzi = "租",
        targetPinyin = "zū",
        correctAnswer = "zu",
        keyboardKeys = listOf("z", "u", "a", "e", "i", "o", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "租"
    ),

    Exercise(
        id = "u84_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami sering minum teh dan mengobrol di halaman rumah.",
        targetHanzi = "周末 我们 常常 在 院子 里 喝茶 聊天 。",
        targetPinyin = "Zhōumò wǒmen chángcháng zài yuànzi lǐ hēchá liáotiān .",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "常常:chángcháng", "在:zài", "院子:yuànzi", "里:lǐ", "喝茶:hēchá", "聊天:liáotiān", "。:."),
        correctAnswer = "周末,我们,常常,在,院子,里,喝茶,聊天,。",
        audioToSpeak = "周末我们常常在院子里喝茶聊天。"
    ),

    Exercise(
        id = "u84_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s5_p2_m10_1", "院子", "yuànzi", "pekarangan"),
            MatchPairItem("u84_s5_p2_m10_2", "租", "zū", "sewa rumah"),
            MatchPairItem("u84_s5_p2_m10_3", "间", "jiān", "satuan kamar"),
            MatchPairItem("u84_s5_p2_m10_4", "山水画", "shānshuǐhuà", "lukisan alam")
        )
    )
)
