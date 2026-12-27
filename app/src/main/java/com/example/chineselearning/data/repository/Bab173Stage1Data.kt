package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage1Part1Exercises = listOf(
    Exercise(
        id = "u173_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胆小",
        targetPinyin = "dǎnxiǎo",
        targetTranslation = "penakut",
        correctAnswer = "penakut",
        audioToSpeak = "胆小",
        pictureOptions = listOf(
            PictureOption("u173_s1_p1_opt1_1", "penakut", "", R.drawable.art_child_boy, true),
            PictureOption("u173_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u173_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u173_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电视台",
        targetPinyin = "diànshìtái",
        targetTranslation = "stasiun televisi",
        correctAnswer = "stasiun televisi",
        audioToSpeak = "电视台",
        pictureOptions = listOf(
            PictureOption("u173_s1_p1_opt2_1", "stasiun televisi", "", R.drawable.art_digi_camera, true),
            PictureOption("u173_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u173_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u173_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s1_p1_m3_1", "胆小", "dǎnxiǎo", "penakut"),
            MatchPairItem("u173_s1_p1_m3_2", "电视台", "diànshìtái", "stasiun televisi"),
            MatchPairItem("u173_s1_p1_m3_3", "国画", "guóhuà", "lukisan tradisional Tiongkok"),
            MatchPairItem("u173_s1_p1_m3_4", "剧场", "jùchǎng", "gedung teater")
        )
    ),

    Exercise(
        id = "u173_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penakut",
        sentenceWithBlank = "胆小 (________)",
        targetHanzi = "胆小",
        targetPinyin = "dǎnxiǎo",
        correctAnswer = "danxiao",
        keyboardKeys = listOf("d", "a", "n", "x", "i", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "胆小"
    ),

    Exercise(
        id = "u173_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stasiun televisi",
        sentenceWithBlank = "电视台 (________)",
        targetHanzi = "电视台",
        targetPinyin = "diànshìtái",
        correctAnswer = "dianshitai",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "t", "e", "o", "u", "g", "l"),
        audioToSpeak = "电视台"
    ),

    Exercise(
        id = "u173_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 看 这 只 小猫 胆小 ， 熟 了 以后 很 粘人 。",
        targetPinyin = "Bié kàn zhè zhī xiǎomāo dǎnxiǎo , shú le yǐhòu hěn niánrén .",
        targetTranslation = "Jangan lihat kucing kecil ini penakut, setelah akrab ia sangat manja.",
        correctAnswer = "Jangan lihat kucing kecil ini penakut, setelah akrab ia sangat manja.",
        audioToSpeak = "别看这只小猫胆小，熟了以后很粘人。",
        options = listOf(
            "Jangan lihat kucing kecil ini penakut, setelah akrab ia sangat manja.",
            "Stasiun televisi lokal akan menayangkan film dokumenter baru.",
            "Kakek sangat suka melukis lukisan tradisional Tiongkok.",
            "Akhir pekan ini kami menonton drama di gedung teater."
        )
    ),

    Exercise(
        id = "u173_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 毕业 后 进 了 当地 的 电视台 工作 。",
        targetPinyin = "Tā bìyè hòu jìn le dāngdì de diànshìtái gōngzuò .",
        targetTranslation = "Setelah lulus ia masuk bekerja di stasiun televisi setempat.",
        correctAnswer = "Setelah lulus ia masuk bekerja di stasiun televisi setempat.",
        illustrationRes = 0,
        audioToSpeak = "她毕业后进了当地的电视台工作。",
        options = listOf(
            "Setelah lulus ia masuk bekerja di stasiun televisi setempat.",
            "Adik agak penakut kalau disuruh menonton film horor.",
            "Lukisan pemandangan Tiongkok itu terlihat sangat tenang.",
            "Gedung teater baru ini bisa menampung seribu penonton."
        )
    ),

    Exercise(
        id = "u173_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya agak penakut, tidak berani menonton film horor sendirian.",
        targetHanzi = "我 比较 胆小 ， 不敢 一个人 看 恐怖片 。",
        targetPinyin = "Wǒ bǐjiào dǎnxiǎo , bùgǎn yígèrén kàn kǒngbùpiàn .",
        wordChips = listOf("我:Wǒ", "比较:bǐjiào", "胆小:dǎnxiǎo", "，:,", "不敢:bùgǎn", "一个人:yígèrén", "看:kàn", "恐怖片:kǒngbùpiàn", "。:."),
        correctAnswer = "我,比较,胆小,，,不敢,一个人,看,恐怖片,。",
        illustrationRes = 0,
        audioToSpeak = "我比较胆小，不敢一个人看恐怖片。"
    ),

    Exercise(
        id = "u173_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Stasiun televisi ini setiap malam menayangkan acara budaya.",
        targetHanzi = "这家 电视台 每天 晚上 都 有 文化 节目 。",
        targetPinyin = "Zhèjiā diànshìtái měitiān wǎnshang dōu yǒu wénhuà jiémù .",
        wordChips = listOf("这家:Zhèjiā", "电视台:diànshìtái", "每天:měitiān", "晚上:wǎnshang", "都:dōu", "有:yǒu", "文化:wénhuà", "节目:jiémù", "。:."),
        correctAnswer = "这家,电视台,每天,晚上,都,有,文化,节目,。",
        audioToSpeak = "这家电视台每天晚上都有文化节目。"
    ),

    Exercise(
        id = "u173_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu kecil saya sangat penakut, sekarang jauh lebih berani.",
        targetHanzi = "小时候 我 很 胆小 ， 现在 勇敢 多 了 。",
        targetPinyin = "Xiǎoshíhou wǒ hěn dǎnxiǎo , xiànzài yǒnggǎn duō le .",
        wordChips = listOf("小时候:Xiǎoshíhou", "我:wǒ", "很:hěn", "胆小:dǎnxiǎo", "，:,", "现在:xiànzài", "勇敢:yǒnggǎn", "多:duō", "了:le", "。:."),
        correctAnswer = "小时候,我,很,胆小,，,现在,勇敢,多,了,。",
        audioToSpeak = "小时候我很胆小，现在勇敢多了。"
    )
)

val bab173Stage1Part2Exercises = listOf(
    Exercise(
        id = "u173_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国画",
        targetPinyin = "guóhuà",
        targetTranslation = "lukisan tradisional Tiongkok",
        correctAnswer = "lukisan tradisional Tiongkok",
        audioToSpeak = "国画",
        pictureOptions = listOf(
            PictureOption("u173_s1_p2_opt1_1", "lukisan tradisional Tiongkok", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u173_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u173_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u173_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧场",
        targetPinyin = "jùchǎng",
        targetTranslation = "gedung teater",
        correctAnswer = "gedung teater",
        audioToSpeak = "剧场",
        pictureOptions = listOf(
            PictureOption("u173_s1_p2_opt2_1", "gedung teater", "", R.drawable.art_edu_school, true),
            PictureOption("u173_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u173_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u173_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u173_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s1_p2_m3_1", "胆小", "dǎnxiǎo", "penakut"),
            MatchPairItem("u173_s1_p2_m3_2", "电视台", "diànshìtái", "stasiun televisi"),
            MatchPairItem("u173_s1_p2_m3_3", "国画", "guóhuà", "lukisan tradisional Tiongkok"),
            MatchPairItem("u173_s1_p2_m3_4", "剧场", "jùchǎng", "gedung teater")
        )
    ),

    Exercise(
        id = "u173_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lukisan tradisional Tiongkok",
        sentenceWithBlank = "国画 (________)",
        targetHanzi = "国画",
        targetPinyin = "guóhuà",
        correctAnswer = "guohua",
        keyboardKeys = listOf("g", "u", "o", "h", "a", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "国画"
    ),

    Exercise(
        id = "u173_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung teater",
        sentenceWithBlank = "剧场 (________)",
        targetHanzi = "剧场",
        targetPinyin = "jùchǎng",
        correctAnswer = "juchang",
        keyboardKeys = listOf("j", "u", "c", "h", "a", "n", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "剧场"
    ),

    Exercise(
        id = "u173_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 墙 上 挂 着 一 幅 精美 的 国画 。",
        targetPinyin = "Kètīng qiáng shàng guà zhe yì fú jīngměi de guóhuà .",
        targetTranslation = "Di dinding ruang tamu tergantung sebuah lukisan tradisional Tiongkok yang indah.",
        correctAnswer = "Di dinding ruang tamu tergantung sebuah lukisan tradisional Tiongkok yang indah.",
        audioToSpeak = "客厅墙上挂着一幅精美的国画。",
        options = listOf(
            "Di dinding ruang tamu tergantung sebuah lukisan tradisional Tiongkok yang indah.",
            "Penonton mulai memasuki gedung teater sebelum pertunjukan dimulai.",
            "Ia terlalu penakut untuk naik ke atas panggung.",
            "Stasiun televisi itu sedang merekrut pembawa acara baru."
        )
    ),

    Exercise(
        id = "u173_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今晚 剧场 里 有 一 场 精彩 的 音乐会 。",
        targetPinyin = "Jīnwǎn jùchǎng lǐ yǒu yì chǎng jīngcǎi de yīnyuèhuì .",
        targetTranslation = "Malam ini di gedung teater ada konser musik yang memukau.",
        correctAnswer = "Malam ini di gedung teater ada konser musik yang memukau.",
        illustrationRes = 0,
        audioToSpeak = "今晚剧场里有一场精彩的音乐会。",
        options = listOf(
            "Malam ini di gedung teater ada konser musik yang memukau.",
            "Ia belajar melukis lukisan tradisional Tiongkok sejak kecil.",
            "Jangan terlalu penakut, cobalah tampil dengan percaya diri.",
            "Stasiun televisi akan menyiarkan festival musik tahunan."
        )
    ),

    Exercise(
        id = "u173_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pensiun, kakek mulai berlatih melukis lukisan tradisional Tiongkok.",
        targetHanzi = "爷爷 退休 后 开始 练习 画 国画 。",
        targetPinyin = "Yéye tuìxiū hòu kāishǐ liànxí huà guóhuà .",
        wordChips = listOf("爷爷:Yéye", "退休:tuìxiū", "后:hòu", "开始:kāishǐ", "练习:liànxí", "画:huà", "国画:guóhuà", "。:."),
        correctAnswer = "爷爷,退休,后,开始,练习,画,国画,。",
        illustrationRes = 0,
        audioToSpeak = "爷爷退休后开始练习画国画。"
    ),

    Exercise(
        id = "u173_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kualitas suara gedung teater ini luar biasa bagus.",
        targetHanzi = "这 座 剧场 的 音响 效果 特别 棒 。",
        targetPinyin = "Zhè zuò jùchǎng de yīnxiǎng xiàoguǒ tèbié bàng .",
        wordChips = listOf("这:Zhè", "座:zuò", "剧场:jùchǎng", "的:de", "音响:yīnxiǎng", "效果:xiàoguǒ", "特别:tèbié", "棒:bàng", "。:."),
        correctAnswer = "这,座,剧场,的,音响,效果,特别,棒,。",
        audioToSpeak = "这座剧场的音响效果特别棒。"
    ),

    Exercise(
        id = "u173_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami tiba di pintu masuk gedung teater setengah jam lebih awal.",
        targetHanzi = "我们 提前 半 小时 到 了 剧场 门口 。",
        targetPinyin = "Wǒmen tíqián bàn xiǎoshí dào le jùchǎng ménkǒu .",
        wordChips = listOf("我们:Wǒmen", "提前:tíqián", "半:bàn", "小时:xiǎoshí", "到:dào", "了:le", "剧场:jùchǎng", "门口:ménkǒu", "。:."),
        correctAnswer = "我们,提前,半,小时,到,了,剧场,门口,。",
        audioToSpeak = "我们提前半小时到了剧场门口。"
    )
)
