package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 7: Menulis & Aksara Hanzi
 * Kosakata: 写 (xiě), 汉字 (Hànzì)
 */

val bab11Stage7Part1Exercises = listOf(
    Exercise(
        id = "u11_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请写你的名字",
        targetPinyin = "Qǐng xiě nǐ de míngzi",
        targetTranslation = "Silakan tulis namamu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("写:xiě", "的:de", "名字:míngzi", "请:Qǐng", "你:nǐ"),
        correctAnswer = "请,写,你,的,名字",
        audioToSpeak = "请写你的名字。"
    ),
    Exercise(
        id = "u11_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天练写汉字",
        targetPinyin = "Wǒ měitiān liàn xiě Hànzì",
        targetTranslation = "Saya setiap hari berlatih menulis Hanzi.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("每天:měitiān", "写:xiě", "练:liàn", "我:Wǒ", "汉字:Hànzì"),
        correctAnswer = "我,每天,练,写,汉字",
        audioToSpeak = "我每天练写汉字。"
    ),
    Exercise(
        id = "u11_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请写你的名字",
        targetPinyin = "Qǐng xiě nǐ de míngzi",
        targetTranslation = "Silakan tulis namamu.",
        sentenceWithBlank = "____ 写 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "名字:míngzi", "写:xiě", "的:de"),
        correctAnswer = "请,名字",
        audioToSpeak = "请写你的名字。"
    ),
    Exercise(
        id = "u11_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天练写汉字",
        targetPinyin = "Wǒ měitiān liàn xiě Hànzì",
        targetTranslation = "Saya setiap hari berlatih menulis Hanzi.",
        sentenceWithBlank = "____ 每天 练 写 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "汉字:Hànzì", "每天:měitiān", "写:xiě"),
        correctAnswer = "我,汉字",
        audioToSpeak = "我每天练写汉字。"
    ),
    Exercise(
        id = "u11_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "写",
        targetPinyin = "xiě",
        targetTranslation = "menulis",
        correctAnswer = "menulis",
        audioToSpeak = "写",
        pictureOptions = listOf(
            PictureOption("u11_s7_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u11_s7_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u11_s7_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u11_s7_p1_p1_1", "menulis", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u11_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汉字",
        targetPinyin = "Hànzì",
        targetTranslation = "aksara Hanzi",
        correctAnswer = "aksara Hanzi",
        audioToSpeak = "汉字",
        pictureOptions = listOf(
            PictureOption("u11_s7_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u11_s7_p1_p2_1", "aksara Hanzi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u11_s7_p1_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u11_s7_p1_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u11_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s7_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u11_s7_p1_q3_pc1_opt1", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s7_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u11_s7_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u11_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s7_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u11_s7_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u11_s7_p1_q3_pc2_opt1", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s7_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u11_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s7_p1_q3_1", "写", "xiě", "menulis"),
            MatchPairItem("u11_s7_p1_q3_2", "汉字", "Hànzì", "aksara Hanzi"),
            MatchPairItem("u11_s7_p1_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s7_p1_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menulis",
        sentenceWithBlank = "写 (________)",
        targetHanzi = "写",
        targetPinyin = "xiě",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "写"
    ),
    Exercise(
        id = "u11_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aksara Hanzi",
        sentenceWithBlank = "汉字 (________)",
        targetHanzi = "汉字",
        targetPinyin = "Hànzì",
        correctAnswer = "hanzi",
        keyboardKeys = listOf("h", "a", "n", "z", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "汉字"
    ),
    Exercise(
        id = "u11_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 写 你 的 名字",
        targetPinyin = "Qǐng xiě nǐ de míngzi",
        targetTranslation = "Silakan tulis namamu.",
        options = listOf(
            "Silakan tulis namamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan tulis namamu.",
        audioToSpeak = "请写你的名字。"
    ),
    Exercise(
        id = "u11_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 练 写 汉字",
        targetPinyin = "Wǒ měitiān liàn xiě Hànzì",
        targetTranslation = "Saya setiap hari berlatih menulis Hanzi.",
        options = listOf(
            "Saya setiap hari berlatih menulis Hanzi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap hari berlatih menulis Hanzi.",
        audioToSpeak = "我每天练写汉字。"
    ),
    Exercise(
        id = "u11_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 写 你 的 名字",
        targetPinyin = "Qǐng xiě nǐ de míngzi",
        targetTranslation = "Silakan tulis namamu.",
        sentenceWithBlank = "Arti dari 「写」 adalah ________.",
        options = listOf("sekolah dasar (SD)", "sekolah", "menulis", "sekolah menengah"),
        correctAnswer = "menulis",
        audioToSpeak = "请写你的名字。"
    ),
    Exercise(
        id = "u11_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan tulis namamu.",
        targetHanzi = "请 写 你 的 名字",
        targetPinyin = "Qǐng xiě nǐ de míngzi",
        wordChips = listOf("写:xiě", "的:de", "名字:míngzi", "请:Qǐng", "你:nǐ"),
        correctAnswer = "请,写,你,的,名字",
        illustrationRes = 0,
        audioToSpeak = "请写你的名字。"
    ),
    Exercise(
        id = "u11_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya setiap hari berlatih menulis Hanzi.",
        targetHanzi = "我 每天 练 写 汉字",
        targetPinyin = "Wǒ měitiān liàn xiě Hànzì",
        wordChips = listOf("每天:měitiān", "写:xiě", "练:liàn", "我:Wǒ", "汉字:Hànzì"),
        correctAnswer = "我,每天,练,写,汉字",
        audioToSpeak = "我每天练写汉字。"
    )
)

val bab11Stage7Part2Exercises = listOf(
    Exercise(
        id = "u11_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "写",
        targetPinyin = "xiě",
        targetTranslation = "menulis",
        correctAnswer = "menulis",
        audioToSpeak = "写",
        pictureOptions = listOf(
            PictureOption("u11_s7_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u11_s7_p2_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u11_s7_p2_p1_1", "menulis", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u11_s7_p2_p1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u11_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汉字",
        targetPinyin = "Hànzì",
        targetTranslation = "aksara Hanzi",
        correctAnswer = "aksara Hanzi",
        audioToSpeak = "汉字",
        pictureOptions = listOf(
            PictureOption("u11_s7_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u11_s7_p2_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u11_s7_p2_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u11_s7_p2_p2_1", "aksara Hanzi", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u11_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s7_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u11_s7_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u11_s7_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u11_s7_p2_q3_pc1_opt4", "sekolah", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s7_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u11_s7_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u11_s7_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u11_s7_p2_q3_pc2_opt2", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s7_p2_q3_1", "写", "xiě", "menulis"),
            MatchPairItem("u11_s7_p2_q3_2", "汉字", "Hànzì", "aksara Hanzi"),
            MatchPairItem("u11_s7_p2_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s7_p2_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menulis",
        sentenceWithBlank = "写 (________)",
        targetHanzi = "写",
        targetPinyin = "xiě",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "写"
    ),
    Exercise(
        id = "u11_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aksara Hanzi",
        sentenceWithBlank = "汉字 (________)",
        targetHanzi = "汉字",
        targetPinyin = "Hànzì",
        correctAnswer = "hanzi",
        keyboardKeys = listOf("h", "a", "n", "z", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "汉字"
    ),
    Exercise(
        id = "u11_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她写的 汉字 又 整齐 又 漂亮",
        targetPinyin = "Tāxiěde Hànzì yòu zhěngqí yòu piàoliang",
        targetTranslation = "Aksara Hanzi yang ditulisnya rapi sekaligus indah.",
        options = listOf(
            "Aksara Hanzi yang ditulisnya rapi sekaligus indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aksara Hanzi yang ditulisnya rapi sekaligus indah.",
        audioToSpeak = "她写的汉字又整齐又漂亮。"
    ),
    Exercise(
        id = "u11_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多写 几遍 汉字 就记 住 了",
        targetPinyin = "Duōxiě jǐbiàn Hànzì jiùjì zhù le",
        targetTranslation = "Tulis beberapa kali lagi, Hanzi-nya pasti langsung hafal.",
        options = listOf(
            "Tulis beberapa kali lagi, Hanzi-nya pasti langsung hafal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tulis beberapa kali lagi, Hanzi-nya pasti langsung hafal.",
        audioToSpeak = "多写几遍汉字就记住了。"
    ),
    Exercise(
        id = "u11_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她写的 汉字 又 整齐 又 漂亮",
        targetPinyin = "Tāxiěde Hànzì yòu zhěngqí yòu piàoliang",
        targetTranslation = "Aksara Hanzi yang ditulisnya rapi sekaligus indah.",
        sentenceWithBlank = "Arti dari 「写」 adalah ________.",
        options = listOf("menulis", "sekolah", "sekolah menengah", "sekolah dasar (SD)"),
        correctAnswer = "menulis",
        audioToSpeak = "她写的汉字又整齐又漂亮。"
    ),
    Exercise(
        id = "u11_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aksara Hanzi yang ditulisnya rapi sekaligus indah.",
        targetHanzi = "她写的 汉字 又 整齐 又 漂亮",
        targetPinyin = "Tāxiěde Hànzì yòu zhěngqí yòu piàoliang",
        wordChips = listOf("整齐:zhěngqí", "又:yòu", "汉字:Hànzì", "她写的:Tāxiěde", "漂亮:piàoliang", "又:yòu"),
        correctAnswer = "她写的,汉字,又,整齐,又,漂亮",
        illustrationRes = 0,
        audioToSpeak = "她写的汉字又整齐又漂亮。"
    ),
    Exercise(
        id = "u11_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tulis beberapa kali lagi, Hanzi-nya pasti langsung hafal.",
        targetHanzi = "多写 几遍 汉字 就记 住 了",
        targetPinyin = "Duōxiě jǐbiàn Hànzì jiùjì zhù le",
        wordChips = listOf("多写:Duōxiě", "了:le", "几遍:jǐbiàn", "住:zhù", "汉字:Hànzì", "就记:jiùjì"),
        correctAnswer = "多写,几遍,汉字,就记,住,了",
        audioToSpeak = "多写几遍汉字就记住了。"
    )
)
