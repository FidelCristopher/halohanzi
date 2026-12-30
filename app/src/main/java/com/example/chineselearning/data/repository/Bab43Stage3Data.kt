package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 43 - Stage 3: Pucuk Surat, Email & Kotak Masuk
 * Kosakata: 封 (fēng), 邮件 (yóujiàn), 邮箱 (yóuxiāng)
 */

val bab43Stage3Part1Exercises = listOf(
    Exercise(
        id = "u43_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我给你发了封邮件",
        targetPinyin = "Wǒgěi nǐfā le fēng yóujiàn",
        targetTranslation = "Saya sudah mengirimkan sepucuk email kepadamu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你发:nǐfā", "邮件:yóujiàn", "了:le", "我给:Wǒgěi", "封:fēng"),
        correctAnswer = "我给,你发,了,封,邮件",
        audioToSpeak = "我给你发了封邮件。"
    ),
    Exercise(
        id = "u43_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请查收你的工作邮箱",
        targetPinyin = "Qǐng cháshōu nǐde gōngzuò yóuxiāng",
        targetTranslation = "Silakan periksa kotak masuk email kerjamu.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "邮箱:yóuxiāng", "工作:gōngzuò", "你的:nǐde", "查收:cháshōu"),
        correctAnswer = "请,查收,你的,工作,邮箱",
        audioToSpeak = "请查收你的工作邮箱。"
    ),
    Exercise(
        id = "u43_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我给你发了封邮件",
        targetPinyin = "Wǒgěi nǐfā le fēng yóujiàn",
        targetTranslation = "Saya sudah mengirimkan sepucuk email kepadamu.",
        sentenceWithBlank = "____ 你发 了 封 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我给:Wǒgěi", "邮件:yóujiàn", "你发:nǐfā", "了:le"),
        correctAnswer = "我给,邮件",
        audioToSpeak = "我给你发了封邮件。"
    ),
    Exercise(
        id = "u43_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请查收你的工作邮箱",
        targetPinyin = "Qǐng cháshōu nǐde gōngzuò yóuxiāng",
        targetTranslation = "Silakan periksa kotak masuk email kerjamu.",
        sentenceWithBlank = "____ 查收 你的 工作 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "邮箱:yóuxiāng", "工作:gōngzuò", "你的:nǐde"),
        correctAnswer = "请,邮箱",
        audioToSpeak = "请查收你的工作邮箱。"
    ),
    Exercise(
        id = "u43_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "封",
        targetPinyin = "fēng",
        targetTranslation = "pucuk (surat/email)",
        correctAnswer = "pucuk (surat/email)",
        audioToSpeak = "封",
        pictureOptions = listOf(
            PictureOption("u43_s3_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s3_p1_p1_1", "pucuk (surat/email)", "", R.drawable.art_edu_notebook, true),
            PictureOption("u43_s3_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u43_s3_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u43_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮件",
        targetPinyin = "yóujiàn",
        targetTranslation = "email / surel",
        correctAnswer = "email / surel",
        audioToSpeak = "邮件",
        pictureOptions = listOf(
            PictureOption("u43_s3_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u43_s3_p1_p2_1", "email / surel", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s3_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u43_s3_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u43_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s3_p1_q3_pc1_opt2", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s3_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u43_s3_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s3_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u43_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s3_p1_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u43_s3_p1_q3_pc2_opt3", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s3_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u43_s3_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u43_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p1_q3_1", "封", "fēng", "pucuk (surat/email)"),
            MatchPairItem("u43_s3_p1_q3_2", "邮件", "yóujiàn", "email / surel"),
            MatchPairItem("u43_s3_p1_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s3_p1_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pucuk (surat/email)",
        sentenceWithBlank = "封 (________)",
        targetHanzi = "封",
        targetPinyin = "fēng",
        correctAnswer = "feng",
        keyboardKeys = listOf("f", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "封"
    ),
    Exercise(
        id = "u43_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "email / surel",
        sentenceWithBlank = "邮件 (________)",
        targetHanzi = "邮件",
        targetPinyin = "yóujiàn",
        correctAnswer = "youjian",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "邮件"
    ),
    Exercise(
        id = "u43_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我给 你发 了 封 邮件",
        targetPinyin = "Wǒgěi nǐfā le fēng yóujiàn",
        targetTranslation = "Saya sudah mengirimkan sepucuk email kepadamu.",
        options = listOf(
            "Saya sudah mengirimkan sepucuk email kepadamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah mengirimkan sepucuk email kepadamu.",
        audioToSpeak = "我给你发了封邮件。"
    ),
    Exercise(
        id = "u43_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 查收 你的 工作 邮箱",
        targetPinyin = "Qǐng cháshōu nǐde gōngzuò yóuxiāng",
        targetTranslation = "Silakan periksa kotak masuk email kerjamu.",
        options = listOf(
            "Silakan periksa kotak masuk email kerjamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan periksa kotak masuk email kerjamu.",
        audioToSpeak = "请查收你的工作邮箱。"
    ),
    Exercise(
        id = "u43_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我给 你发 了 封 邮件",
        targetPinyin = "Wǒgěi nǐfā le fēng yóujiàn",
        targetTranslation = "Saya sudah mengirimkan sepucuk email kepadamu.",
        sentenceWithBlank = "Saya sudah mengirimkan se________ email kepadamu.",
        options = listOf("buku elektronik", "pucuk (surat", "situs web", "headphone"),
        correctAnswer = "pucuk (surat",
        audioToSpeak = "我给你发了封邮件。"
    ),
    Exercise(
        id = "u43_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mengirimkan sepucuk email kepadamu.",
        targetHanzi = "我给 你发 了 封 邮件",
        targetPinyin = "Wǒgěi nǐfā le fēng yóujiàn",
        wordChips = listOf("你发:nǐfā", "邮件:yóujiàn", "了:le", "我给:Wǒgěi", "封:fēng"),
        correctAnswer = "我给,你发,了,封,邮件",
        illustrationRes = 0,
        audioToSpeak = "我给你发了封邮件。"
    ),
    Exercise(
        id = "u43_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan periksa kotak masuk email kerjamu.",
        targetHanzi = "请 查收 你的 工作 邮箱",
        targetPinyin = "Qǐng cháshōu nǐde gōngzuò yóuxiāng",
        wordChips = listOf("请:Qǐng", "邮箱:yóuxiāng", "工作:gōngzuò", "你的:nǐde", "查收:cháshōu"),
        correctAnswer = "请,查收,你的,工作,邮箱",
        audioToSpeak = "请查收你的工作邮箱。"
    )
)

val bab43Stage3Part2Exercises = listOf(
    Exercise(
        id = "u43_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮件",
        targetPinyin = "yóujiàn",
        targetTranslation = "email / surel",
        correctAnswer = "email / surel",
        audioToSpeak = "邮件",
        pictureOptions = listOf(
            PictureOption("u43_s3_p2_p1_1", "email / surel", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s3_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u43_s3_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u43_s3_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u43_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮箱",
        targetPinyin = "yóuxiāng",
        targetTranslation = "kotak surat / inbox",
        correctAnswer = "kotak surat / inbox",
        audioToSpeak = "邮箱",
        pictureOptions = listOf(
            PictureOption("u43_s3_p2_p2_1", "kotak surat / inbox", "", R.drawable.art_edu_notebook, true),
            PictureOption("u43_s3_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u43_s3_p2_p2_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u43_s3_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u43_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s3_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u43_s3_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s3_p2_q3_pc1_opt3", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s3_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u43_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s3_p2_q3_pc2_opt1", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s3_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u43_s3_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u43_s3_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u43_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p2_q3_1", "邮件", "yóujiàn", "email / surel"),
            MatchPairItem("u43_s3_p2_q3_2", "邮箱", "yóuxiāng", "kotak surat / inbox"),
            MatchPairItem("u43_s3_p2_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s3_p2_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "email / surel",
        sentenceWithBlank = "邮件 (________)",
        targetHanzi = "邮件",
        targetPinyin = "yóujiàn",
        correctAnswer = "youjian",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "邮件"
    ),
    Exercise(
        id = "u43_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kotak surat / inbox",
        sentenceWithBlank = "邮箱 (________)",
        targetHanzi = "邮箱",
        targetPinyin = "yóuxiāng",
        correctAnswer = "youxiang",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "n", "g", "e", "b", "d", "h"),
        audioToSpeak = "邮箱"
    ),
    Exercise(
        id = "u43_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "合同附件 已经通过 邮件发到 您的 邮箱 里了",
        targetPinyin = "Hétongfùjiàn yǐjīngtōngguò yóujiànfādào nínde yóuxiāng lǐle",
        targetTranslation = "Lampiran kontrak sudah dikirim lewat email ke kotak masuk Anda.",
        options = listOf(
            "Lampiran kontrak sudah dikirim lewat email ke kotak masuk Anda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lampiran kontrak sudah dikirim lewat email ke kotak masuk Anda.",
        audioToSpeak = "合同附件已经通过邮件发到您的邮箱里了。"
    ),
    Exercise(
        id = "u43_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 早上到 公司第一 件事就是 整理邮箱 回复邮件",
        targetPinyin = "Měitiān zǎoshangdào gōngsīdìyī jiànshìjiùshì zhěnglǐyóuxiāng huífùyóujiàn",
        targetTranslation = "Setiap pagi sampai kantor hal pertama adalah merapikan inbox dan membalas email.",
        options = listOf(
            "Setiap pagi sampai kantor hal pertama adalah merapikan inbox dan membalas email.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap pagi sampai kantor hal pertama adalah merapikan inbox dan membalas email.",
        audioToSpeak = "每天早上到公司第一件事就是整理邮箱回复邮件。"
    ),
    Exercise(
        id = "u43_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "合同附件 已经通过 邮件发到 您的 邮箱 里了",
        targetPinyin = "Hétongfùjiàn yǐjīngtōngguò yóujiànfādào nínde yóuxiāng lǐle",
        targetTranslation = "Lampiran kontrak sudah dikirim lewat email ke kotak masuk Anda.",
        sentenceWithBlank = "Lampiran kontrak sudah dikirim lewat ________ ke kotak masuk Anda.",
        options = listOf("headphone", "situs web", "email", "buku elektronik"),
        correctAnswer = "email",
        audioToSpeak = "合同附件已经通过邮件发到您的邮箱里了。"
    ),
    Exercise(
        id = "u43_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lampiran kontrak sudah dikirim lewat email ke kotak masuk Anda.",
        targetHanzi = "合同附件 已经通过 邮件发到 您的 邮箱 里了",
        targetPinyin = "Hétongfùjiàn yǐjīngtōngguò yóujiànfādào nínde yóuxiāng lǐle",
        wordChips = listOf("里了:lǐle", "合同附件:Hétongfùjiàn", "已经通过:yǐjīngtōngguò", "邮件发到:yóujiànfādào", "您的:nínde", "邮箱:yóuxiāng"),
        correctAnswer = "合同附件,已经通过,邮件发到,您的,邮箱,里了",
        illustrationRes = 0,
        audioToSpeak = "合同附件已经通过邮件发到您的邮箱里了。"
    ),
    Exercise(
        id = "u43_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap pagi sampai kantor hal pertama adalah merapikan inbox dan membalas email.",
        targetHanzi = "每天 早上到 公司第一 件事就是 整理邮箱 回复邮件",
        targetPinyin = "Měitiān zǎoshangdào gōngsīdìyī jiànshìjiùshì zhěnglǐyóuxiāng huífùyóujiàn",
        wordChips = listOf("整理邮箱:zhěnglǐyóuxiāng", "回复邮件:huífùyóujiàn", "每天:Měitiān", "件事就是:jiànshìjiùshì", "公司第一:gōngsīdìyī", "早上到:zǎoshangdào"),
        correctAnswer = "每天,早上到,公司第一,件事就是,整理邮箱,回复邮件",
        audioToSpeak = "每天早上到公司第一件事就是整理邮箱回复邮件。"
    )
)
