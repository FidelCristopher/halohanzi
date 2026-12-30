package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab208Stage6Part1Exercises = listOf(
    Exercise(
        id = "u208_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "虽然这款相机价格昂贵但画质极佳",
        targetPinyin = "Suīrán zhè kuǎn xiàngjī jiàgé ángguì dàn huàzhì jíjiā",
        targetTranslation = "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa.",
        dialogueSpeakerText = "用图表展示数据让报告更直观",
        dialogueSpeakerPinyin = "Yòng túbiǎo zhǎnshì shùjù ràng bàogào gèng zhíguān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("昂贵:ángguì", "极佳:jíjiā", "画质:huàzhì", "但:dàn", "相机:xiàngjī", "虽然:Suīrán", "价格:jiàgé", "这:zhè", "款:kuǎn"),
        correctAnswer = "虽然,这,款,相机,价格,昂贵,但,画质,极佳",
        audioToSpeak = "虽然这款相机价格昂贵但画质极佳"
    ),
    Exercise(
        id = "u208_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "用图表展示数据让报告更直观",
        targetPinyin = "Yòng túbiǎo zhǎnshì shùjù ràng bàogào gèng zhíguān",
        targetTranslation = "Memakai grafik menampilkan data membuat laporan lebih jelas.",
        dialogueSpeakerText = "虽然这款相机价格昂贵但画质极佳",
        dialogueSpeakerPinyin = "Suīrán zhè kuǎn xiàngjī jiàgé ángguì dàn huàzhì jíjiā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("直观:zhíguān", "报告:bàogào", "展示:zhǎnshì", "更:gèng", "让:ràng", "用:Yòng", "图表:túbiǎo", "数据:shùjù"),
        correctAnswer = "用,图表,展示,数据,让,报告,更,直观",
        audioToSpeak = "用图表展示数据让报告更直观"
    ),
    Exercise(
        id = "u208_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "虽然这款相机价格昂贵但画质极佳",
        targetPinyin = "Suīrán zhè kuǎn xiàngjī jiàgé ángguì dàn huàzhì jíjiā",
        targetTranslation = "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa.",
        sentenceWithBlank = "____ 这 款 相机 价格 昂贵 但 画质 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("虽然:Suīrán", "极佳:jíjiā", "昂贵:ángguì", "画质:huàzhì"),
        correctAnswer = "虽然,极佳",
        audioToSpeak = "虽然这款相机价格昂贵但画质极佳"
    ),
    Exercise(
        id = "u208_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "用图表展示数据让报告更直观",
        targetPinyin = "Yòng túbiǎo zhǎnshì shùjù ràng bàogào gèng zhíguān",
        targetTranslation = "Memakai grafik menampilkan data membuat laporan lebih jelas.",
        sentenceWithBlank = "____ 图表 展示 数据 让 报告 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("用:Yòng", "直观:zhíguān", "报告:bàogào", "展示:zhǎnshì"),
        correctAnswer = "用,直观",
        audioToSpeak = "用图表展示数据让报告更直观"
    ),
    Exercise(
        id = "u208_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "昂贵",
        targetPinyin = "ángguì",
        targetTranslation = "mahal sekali",
        correctAnswer = "mahal sekali",
        audioToSpeak = "昂贵",
        pictureOptions = listOf(
            PictureOption("u208_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u208_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u208_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u208_s6_p1_opt1_1", "mahal sekali", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u208_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图表",
        targetPinyin = "túbiǎo",
        targetTranslation = "grafik / diagram",
        correctAnswer = "grafik / diagram",
        audioToSpeak = "图表",
        pictureOptions = listOf(
            PictureOption("u208_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u208_s6_p1_opt2_1", "grafik / diagram", "", R.drawable.art_edu_notebook, true),
            PictureOption("u208_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u208_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u208_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打卡",
        targetPinyin = "dǎkǎ",
        targetTranslation = "absen / check-in tempat hits",
        correctAnswer = "absen / check-in tempat hits",
        audioToSpeak = "打卡",
        pictureOptions = listOf(
            PictureOption("u208_s6_p1_q3_pc1_opt3", "absen / check-in tempat hits", "", R.drawable.art_edu_notebook, true),
            PictureOption("u208_s6_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u208_s6_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u208_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u208_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s6_p1_m3_1", "昂贵", "ángguì", "mahal sekali"),
            MatchPairItem("u208_s6_p1_m3_2", "图表", "túbiǎo", "grafik / diagram"),
            MatchPairItem("u208_s6_p1_m3_3", "打卡", "dǎkǎ", "absen / check-in tempat hits")
        )
    ),

    Exercise(
        id = "u208_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahal sekali",
        sentenceWithBlank = "昂贵 (________)",
        targetHanzi = "昂贵",
        targetPinyin = "ángguì",
        correctAnswer = "anggui",
        keyboardKeys = listOf("a", "n", "g", "u", "i", "e", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "昂贵"
    ),

    Exercise(
        id = "u208_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "grafik / diagram",
        sentenceWithBlank = "图表 (________)",
        targetHanzi = "图表",
        targetPinyin = "túbiǎo",
        correctAnswer = "tubiao",
        keyboardKeys = listOf("t", "u", "b", "i", "a", "o", "e", "n", "g", "h", "s", "l"),
        audioToSpeak = "图表"
    ),

    Exercise(
        id = "u208_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 这 款 相机 价格 昂贵 但 画质 极佳",
        targetPinyin = "Suīrán zhè kuǎn xiàngjī jiàgé ángguì dàn huàzhì jíjiā",
        targetTranslation = "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa.",
        correctAnswer = "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa.",
        audioToSpeak = "虽然这款相机价格昂贵但画质极佳",
        options = listOf(
            "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa.",
            "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
            "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik.",
            "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan."
        )
    ),

    Exercise(
        id = "u208_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "用 图表 展示 数据 让 报告 更 直观",
        targetPinyin = "Yòng túbiǎo zhǎnshì shùjù ràng bàogào gèng zhíguān",
        targetTranslation = "Memakai grafik menampilkan data membuat laporan lebih jelas.",
        correctAnswer = "Memakai grafik menampilkan data membuat laporan lebih jelas.",
        illustrationRes = 0,
        audioToSpeak = "用图表展示数据让报告更直观",
        options = listOf(
            "Memakai grafik menampilkan data membuat laporan lebih jelas.",
            "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa.",
            "Setiap pagi tiba di kantor hal pertama adalah absen.",
            "Akhir pekan kafe populer ini menarik banyak orang untuk check-in."
        )
    ),

    Exercise(
        id = "u208_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa.",
        targetHanzi = "虽然 这 款 相机 价格 昂贵 但 画质 极佳",
        targetPinyin = "Suīrán zhè kuǎn xiàngjī jiàgé ángguì dàn huàzhì jíjiā",
        wordChips = listOf("昂贵:ángguì", "极佳:jíjiā", "画质:huàzhì", "但:dàn", "相机:xiàngjī", "虽然:Suīrán", "价格:jiàgé", "这:zhè", "款:kuǎn"),
        correctAnswer = "虽然,这,款,相机,价格,昂贵,但,画质,极佳",
        illustrationRes = 0,
        audioToSpeak = "虽然这款相机价格昂贵但画质极佳"
    ),

    Exercise(
        id = "u208_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memakai grafik menampilkan data membuat laporan lebih jelas.",
        targetHanzi = "用 图表 展示 数据 让 报告 更 直观",
        targetPinyin = "Yòng túbiǎo zhǎnshì shùjù ràng bàogào gèng zhíguān",
        wordChips = listOf("直观:zhíguān", "报告:bàogào", "展示:zhǎnshì", "更:gèng", "让:ràng", "用:Yòng", "图表:túbiǎo", "数据:shùjù"),
        correctAnswer = "用,图表,展示,数据,让,报告,更,直观",
        audioToSpeak = "用图表展示数据让报告更直观"
    )
)

val bab208Stage6Part2Exercises = listOf(
    Exercise(
        id = "u208_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图表",
        targetPinyin = "túbiǎo",
        targetTranslation = "grafik / diagram",
        correctAnswer = "grafik / diagram",
        audioToSpeak = "图表",
        pictureOptions = listOf(
            PictureOption("u208_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u208_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u208_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u208_s6_p2_opt1_1", "grafik / diagram", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u208_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打卡",
        targetPinyin = "dǎkǎ",
        targetTranslation = "absen / check-in tempat hits",
        correctAnswer = "absen / check-in tempat hits",
        audioToSpeak = "打卡",
        pictureOptions = listOf(
            PictureOption("u208_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u208_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u208_s6_p2_opt2_1", "absen / check-in tempat hits", "", R.drawable.art_edu_notebook, true),
            PictureOption("u208_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u208_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "昂贵",
        targetPinyin = "ángguì",
        targetTranslation = "mahal sekali",
        correctAnswer = "mahal sekali",
        audioToSpeak = "昂贵",
        pictureOptions = listOf(
            PictureOption("u208_s6_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u208_s6_p2_q3_pc1_opt4", "mahal sekali", "", R.drawable.art_yuan_currency, true),
            PictureOption("u208_s6_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u208_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u208_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s6_p2_m3_1", "昂贵", "ángguì", "mahal sekali"),
            MatchPairItem("u208_s6_p2_m3_2", "图表", "túbiǎo", "grafik / diagram"),
            MatchPairItem("u208_s6_p2_m3_3", "打卡", "dǎkǎ", "absen / check-in tempat hits")
        )
    ),

    Exercise(
        id = "u208_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "grafik / diagram",
        sentenceWithBlank = "图表 (________)",
        targetHanzi = "图表",
        targetPinyin = "túbiǎo",
        correctAnswer = "tubiao",
        keyboardKeys = listOf("t", "u", "b", "i", "a", "o", "e", "n", "g", "h", "s", "l"),
        audioToSpeak = "图表"
    ),

    Exercise(
        id = "u208_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "absen / check-in tempat hits",
        sentenceWithBlank = "打卡 (________)",
        targetHanzi = "打卡",
        targetPinyin = "dǎkǎ",
        correctAnswer = "daka",
        keyboardKeys = listOf("d", "a", "k", "e", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打卡"
    ),

    Exercise(
        id = "u208_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 早上 到 公司 第一 件事 就是 打卡",
        targetPinyin = "Měitiān zǎoshang dào gōngsī dìyī jiànshì jiùshì dǎkǎ",
        targetTranslation = "Setiap pagi tiba di kantor hal pertama adalah absen.",
        correctAnswer = "Setiap pagi tiba di kantor hal pertama adalah absen.",
        audioToSpeak = "每天早上到公司第一件事就是打卡",
        options = listOf(
            "Setiap pagi tiba di kantor hal pertama adalah absen.",
            "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik.",
            "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan.",
            "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat."
        )
    ),

    Exercise(
        id = "u208_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 这 家 网红 咖啡馆 吸引 了 很多 人 来 打卡",
        targetPinyin = "Zhōumò zhè jiā wǎnghóng kāfēiguǎn xīyǐn le hěnduō rén lái dǎkǎ",
        targetTranslation = "Akhir pekan kafe populer ini menarik banyak orang untuk check-in.",
        correctAnswer = "Akhir pekan kafe populer ini menarik banyak orang untuk check-in.",
        illustrationRes = 0,
        audioToSpeak = "周末这家网红咖啡馆吸引了很多人来打卡",
        options = listOf(
            "Akhir pekan kafe populer ini menarik banyak orang untuk check-in.",
            "Memakai grafik menampilkan data membuat laporan lebih jelas.",
            "Setiap pagi tiba di kantor hal pertama adalah absen.",
            "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi."
        )
    ),

    Exercise(
        id = "u208_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi tiba di kantor hal pertama adalah absen.",
        targetHanzi = "每天 早上 到 公司 第一 件事 就是 打卡",
        targetPinyin = "Měitiān zǎoshang dào gōngsī dìyī jiànshì jiùshì dǎkǎ",
        wordChips = listOf("打卡:dǎkǎ", "到:dào", "第一:dìyī", "每天:Měitiān", "公司:gōngsī", "就是:jiùshì", "件事:jiànshì", "早上:zǎoshang"),
        correctAnswer = "每天,早上,到,公司,第一,件事,就是,打卡",
        illustrationRes = 0,
        audioToSpeak = "每天早上到公司第一件事就是打卡"
    ),

    Exercise(
        id = "u208_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kafe populer ini menarik banyak orang untuk check-in.",
        targetHanzi = "周末 这 家 网红 咖啡馆 吸引 了 很多 人 来 打卡",
        targetPinyin = "Zhōumò zhè jiā wǎnghóng kāfēiguǎn xīyǐn le hěnduō rén lái dǎkǎ",
        wordChips = listOf("了:le", "咖啡馆:kāfēiguǎn", "吸引:xīyǐn", "家:jiā", "很多:hěnduō", "来:lái", "人:rén", "周末:Zhōumò", "这:zhè", "打卡:dǎkǎ", "网红:wǎnghóng"),
        correctAnswer = "周末,这,家,网红,咖啡馆,吸引,了,很多,人,来,打卡",
        audioToSpeak = "周末这家网红咖啡馆吸引了很多人来打卡"
    )
)
