package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 115 (New HSK 5) — Stage 3: 扇子, 式, 提交, 替
val bab115Stage3Part1Exercises = listOf(
    Exercise(
        id = "u115_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扇子",
        targetPinyin = "shànzi",
        targetTranslation = "kipas tangan",
        correctAnswer = "kipas tangan",
        audioToSpeak = "扇子",
        pictureOptions = listOf(
            PictureOption("u115_s3_p1_q1_o_1", "kipas tangan", "", R.drawable.art_weather_hot, true),
            PictureOption("u115_s3_p1_q1_o_2", "payung hujan", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u115_s3_p1_q1_o_3", "sepatu lari", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u115_s3_p1_q1_o_4", "mantel tebal", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u115_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "式",
        targetPinyin = "shì",
        targetTranslation = "gaya / tipe",
        correctAnswer = "gaya / tipe",
        audioToSpeak = "式",
        pictureOptions = listOf(
            PictureOption("u115_s3_p1_q2_o_1", "gaya / tipe", "", R.drawable.art_fam_home, true),
            PictureOption("u115_s3_p1_q2_o_2", "pesawat terbang", "", R.drawable.art_tour_airport, false),
            PictureOption("u115_s3_p1_q2_o_3", "olahraga renang", "", R.drawable.art_sport_swim, false),
            PictureOption("u115_s3_p1_q2_o_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u115_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s3_p1_q3_1", "扇子", "shànzi", "kipas tangan"),
            MatchPairItem("u115_s3_p1_q3_2", "式", "shì", "gaya / tipe"),
            MatchPairItem("u115_s3_p1_q3_3", "中式", "Zhōngshì", "gaya Tionghoa"),
            MatchPairItem("u115_s3_p1_q3_4", "传统", "chuántǒng", "tradisional")
        )
    ),

    Exercise(
        id = "u115_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kipas tangan",
        sentenceWithBlank = "扇子 (________)",
        targetHanzi = "扇子",
        targetPinyin = "shànzi",
        correctAnswer = "shanzi",
        keyboardKeys = listOf("s", "h", "a", "n", "z", "i", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "扇子"
    ),

    Exercise(
        id = "u115_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gaya / tipe",
        sentenceWithBlank = "式 (________)",
        targetHanzi = "式",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "式"
    ),

    Exercise(
        id = "u115_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 乘凉 时 爷爷 喜欢 拿着 一 把 扇子",
        targetPinyin = "Xiàtiān chéngliáng shí yéye xǐhuan názhe yì bǎ shànzi",
        targetTranslation = "Saat mencari sejuk di musim panas, kakek suka memegang kipas tangan.",
        options = listOf(
            "Saat mencari sejuk di musim panas, kakek suka memegang kipas tangan.",
            "Saat berjalan santai di sore hari, kakek membawa tongkat kayu.",
            "Saat membaca koran pagi, kakek selalu memakai kacamata baca.",
            "Saat minum teh di teras, kakek mendengarkan musik klasik."
        ),
        correctAnswer = "Saat mencari sejuk di musim panas, kakek suka memegang kipas tangan.",
        audioToSpeak = "夏天乘凉时爷爷喜欢拿着一把扇子。"
    ),

    Exercise(
        id = "u115_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 酒店 融合 了 中式 与 现代 建筑 特色",
        targetPinyin = "Zhè zuò jiǔdiàn rónghé le Zhōngshì yǔ xiàndài jiànzhù tèsè",
        targetTranslation = "Hotel ini memadukan ciri arsitektur bergaya Tionghoa dan modern.",
        options = listOf(
            "Hotel ini memadukan ciri arsitektur bergaya Tionghoa dan modern.",
            "Restoran ini menyajikan menu sarapan gratis setiap pagi.",
            "Taman kota ini memiliki jalur lari sepanjang lima kilometer.",
            "Museum sejarah ini menyimpan ratusan koleksi keramik kuno."
        ),
        correctAnswer = "Hotel ini memadukan ciri arsitektur bergaya Tionghoa dan modern.",
        audioToSpeak = "这座酒店融合了中式与现代建筑特色。"
    ),

    Exercise(
        id = "u115_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 买 了 一 把 画着 山水 的 扇子",
        targetPinyin = "Tā mǎi le yì bǎ huàzhe shānshuǐ de shànzi",
        targetTranslation = "Ia membeli sebuah kipas tangan berlukis pemandangan gunung dan air.",
        sentenceWithBlank = "Ia membeli sebuah ________ berlukis pemandangan gunung dan air.",
        options = listOf("kipas", "topi", "jaket", "dompet"),
        correctAnswer = "kipas",
        audioToSpeak = "她买了一把画着山水的扇子。"
    ),

    Exercise(
        id = "u115_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meja bergaya tradisional ini sangat cocok untuk ruang tamu.",
        targetHanzi = "这 张 中式 桌子 很 适合 客厅",
        targetPinyin = "Zhè zhāng Zhōngshì zhuōzi hěn shìhé kètīng",
        wordChips = listOf("这:Zhè", "张:zhāng", "中式:Zhōngshì", "桌子:zhuōzi", "很:hěn", "适合:shìhé", "客厅:kètīng"),
        correctAnswer = "这,张,中式,桌子,很,适合,客厅",
        illustrationRes = 0,
        audioToSpeak = "这张中式桌子很适合客厅。"
    ),

    Exercise(
        id = "u115_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kipas tangan bambu ini terasa sangat ringan dan indah.",
        targetHanzi = "这 把 竹 扇子 又 轻 又 美",
        targetPinyin = "Zhè bǎ zhú shànzi yòu qīng yòu měi",
        wordChips = listOf("这:Zhè", "把:bǎ", "竹:zhú", "扇子:shànzi", "又:yòu", "轻:qīng", "又:yòu", "美:měi"),
        correctAnswer = "这,把,竹,扇子,又,轻,又,美",
        audioToSpeak = "这把竹扇子又轻又美。"
    )
)

val bab115Stage3Part2Exercises = listOf(
    Exercise(
        id = "u115_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提交",
        targetPinyin = "tíjiāo",
        targetTranslation = "menyerahkan / mengajukan",
        correctAnswer = "menyerahkan / mengajukan",
        audioToSpeak = "提交",
        pictureOptions = listOf(
            PictureOption("u115_s3_p2_q1_o_1", "menyerahkan / mengajukan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u115_s3_p2_q1_o_2", "tidur nyenyak", "", R.drawable.art_action_sleep, false),
            PictureOption("u115_s3_p2_q1_o_3", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u115_s3_p2_q1_o_4", "belanja di mal", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u115_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "替",
        targetPinyin = "tì",
        targetTranslation = "menggantikan / mewakili",
        correctAnswer = "menggantikan / mewakili",
        audioToSpeak = "替",
        pictureOptions = listOf(
            PictureOption("u115_s3_p2_q2_o_1", "menggantikan / mewakili", "", R.drawable.art_two_friends, true),
            PictureOption("u115_s3_p2_q2_o_2", "cuaca bersalju", "", R.drawable.art_weather_snow, false),
            PictureOption("u115_s3_p2_q2_o_3", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u115_s3_p2_q2_o_4", "uang yuan", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u115_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s3_p2_q3_1", "提交", "tíjiāo", "menyerahkan"),
            MatchPairItem("u115_s3_p2_q3_2", "替", "tì", "menggantikan"),
            MatchPairItem("u115_s3_p2_q3_3", "申请", "shēnqǐng", "permohonan"),
            MatchPairItem("u115_s3_p2_q3_4", "报告", "bàogào", "laporan")
        )
    ),

    Exercise(
        id = "u115_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerahkan / mengajukan",
        sentenceWithBlank = "提交 (________)",
        targetHanzi = "提交",
        targetPinyin = "tíjiāo",
        correctAnswer = "tijiao",
        keyboardKeys = listOf("t", "i", "j", "a", "o", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "提交"
    ),

    Exercise(
        id = "u115_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggantikan / mewakili",
        sentenceWithBlank = "替 (________)",
        targetHanzi = "替",
        targetPinyin = "tì",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "替"
    ),

    Exercise(
        id = "u115_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 周五 下午 之前 提交 项目 报告",
        targetPinyin = "Qǐng zài zhōuwǔ xiàwǔ zhīqián tíjiāo xiàngmù bàogào",
        targetTranslation = "Harap menyerahkan laporan proyek sebelum Jumat sore.",
        options = listOf(
            "Harap menyerahkan laporan proyek sebelum Jumat sore.",
            "Harap mengonfirmasi kehadiran rapat sebelum Senin pagi.",
            "Harap memesan tiket perjalanan sebelum akhir bulan ini.",
            "Harap mengembalikan buku perpustakaan sebelum liburan tiba."
        ),
        correctAnswer = "Harap menyerahkan laporan proyek sebelum Jumat sore.",
        audioToSpeak = "请在周五下午之前提交项目报告。"
    ),

    Exercise(
        id = "u115_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 今天 生病 了 我 替 你 去 开会 吧",
        targetPinyin = "Nǐ jīntiān shēngbìng le wǒ tì nǐ qù kāihuì ba",
        targetTranslation = "Kamu sakit hari ini, biar saya menggantikanmu pergi rapat.",
        options = listOf(
            "Kamu sakit hari ini, biar saya menggantikanmu pergi rapat.",
            "Kamu lelah hari ini, sebaiknya pulang lebih awal untuk istirahat.",
            "Kamu sibuk hari ini, mari kita tunda makan siang sampai besok.",
            "Kamu datang lebih pagi, tolong bantu menyiapkan ruang rapat."
        ),
        correctAnswer = "Kamu sakit hari ini, biar saya menggantikanmu pergi rapat.",
        audioToSpeak = "你今天生病了我替你去开会吧。"
    ),

    Exercise(
        id = "u115_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "所有 报名 材料 已经 在 网上 提交 了",
        targetPinyin = "Suǒyǒu bàomíng cáiliào yǐjīng zài wǎngshàng tíjiāo le",
        targetTranslation = "Seluruh berkas pendaftaran sudah diajukan secara daring.",
        sentenceWithBlank = "Seluruh berkas pendaftaran sudah ________ secara daring.",
        options = listOf("diajukan", "dihapus", "ditunda", "dibeli"),
        correctAnswer = "diajukan",
        audioToSpeak = "所有报名材料已经在网上提交了。"
    ),

    Exercise(
        id = "u115_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong sampaikan salam hangatku kepada keluargamu.",
        targetHanzi = "请 替 我 向 你 家人 问好",
        targetPinyin = "Qǐng tì wǒ xiàng nǐ jiārén wènhǎo",
        wordChips = listOf("请:Qǐng", "替:tì", "我:wǒ", "向:xiàng", "你:nǐ", "家人:jiārén", "问好:wènhǎo"),
        correctAnswer = "请,替,我,向,你,家人,问好",
        illustrationRes = 0,
        audioToSpeak = "请替我向你家人问好。"
    ),

    Exercise(
        id = "u115_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah menyerahkan formulir lamaran kerja pagi ini.",
        targetHanzi = "我 已经 提交 了 工作 申请表",
        targetPinyin = "Wǒ yǐjīng tíjiāo le gōngzuò shēnqǐngbiǎo",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "提交:tíjiāo", "了:le", "工作:gōngzuò", "申请表:shēnqǐngbiǎo"),
        correctAnswer = "我,已经,提交,了,工作,申请表",
        audioToSpeak = "我已经提交了工作申请表。"
    )
)
