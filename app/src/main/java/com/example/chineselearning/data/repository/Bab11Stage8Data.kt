package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 8: Bahasa Mandarin
 * Kosakata: 汉语 (Hànyǔ), 中文 (Zhōngwén)
 */

val bab11Stage8Part1Exercises = listOf(
    Exercise(
        id = "u11_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我正在学汉语",
        targetPinyin = "Wǒ zhèngzài xué Hànyǔ",
        targetTranslation = "Saya sedang belajar bahasa Mandarin.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "学:xué", "汉语:Hànyǔ", "正在:zhèngzài"),
        correctAnswer = "我,正在,学,汉语",
        audioToSpeak = "我正在学汉语。"
    ),
    Exercise(
        id = "u11_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的中文真好",
        targetPinyin = "Nǐ de Zhōngwén zhēn hǎo",
        targetTranslation = "Bahasa Mandarinmu bagus sekali.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "好:hǎo", "中文:Zhōngwén", "的:de", "你:Nǐ"),
        correctAnswer = "你,的,中文,真,好",
        audioToSpeak = "你的中文真好。"
    ),
    Exercise(
        id = "u11_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我正在学汉语",
        targetPinyin = "Wǒ zhèngzài xué Hànyǔ",
        targetTranslation = "Saya sedang belajar bahasa Mandarin.",
        sentenceWithBlank = "____ 正在 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "汉语:Hànyǔ", "学:xué", "正在:zhèngzài"),
        correctAnswer = "我,汉语",
        audioToSpeak = "我正在学汉语。"
    ),
    Exercise(
        id = "u11_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的中文真好",
        targetPinyin = "Nǐ de Zhōngwén zhēn hǎo",
        targetTranslation = "Bahasa Mandarinmu bagus sekali.",
        sentenceWithBlank = "____ 的 中文 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "好:hǎo", "真:zhēn", "中文:Zhōngwén"),
        correctAnswer = "你,好",
        audioToSpeak = "你的中文真好。"
    ),
    Exercise(
        id = "u11_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汉语",
        targetPinyin = "Hànyǔ",
        targetTranslation = "bahasa Mandarin (lisan)",
        correctAnswer = "bahasa Mandarin (lisan)",
        audioToSpeak = "汉语",
        pictureOptions = listOf(
            PictureOption("u11_s8_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u11_s8_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u11_s8_p1_p1_1", "bahasa Mandarin (lisan)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u11_s8_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u11_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中文",
        targetPinyin = "Zhōngwén",
        targetTranslation = "bahasa Mandarin (umum)",
        correctAnswer = "bahasa Mandarin (umum)",
        audioToSpeak = "中文",
        pictureOptions = listOf(
            PictureOption("u11_s8_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u11_s8_p1_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u11_s8_p1_p2_1", "bahasa Mandarin (umum)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u11_s8_p1_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u11_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s8_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u11_s8_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u11_s8_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u11_s8_p1_q3_pc1_opt2", "sekolah", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s8_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s8_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u11_s8_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u11_s8_p1_q3_pc2_opt3", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s8_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u11_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s8_p1_q3_1", "汉语", "Hànyǔ", "bahasa Mandarin (lisan)"),
            MatchPairItem("u11_s8_p1_q3_2", "中文", "Zhōngwén", "bahasa Mandarin (umum)"),
            MatchPairItem("u11_s8_p1_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s8_p1_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa Mandarin (lisan)",
        sentenceWithBlank = "汉语 (________)",
        targetHanzi = "汉语",
        targetPinyin = "Hànyǔ",
        correctAnswer = "hanyu",
        keyboardKeys = listOf("h", "a", "n", "y", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "汉语"
    ),
    Exercise(
        id = "u11_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa Mandarin (umum)",
        sentenceWithBlank = "中文 (________)",
        targetHanzi = "中文",
        targetPinyin = "Zhōngwén",
        correctAnswer = "zhongwen",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "e", "a", "i", "u", "b", "d"),
        audioToSpeak = "中文"
    ),
    Exercise(
        id = "u11_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 正在 学 汉语",
        targetPinyin = "Wǒ zhèngzài xué Hànyǔ",
        targetTranslation = "Saya sedang belajar bahasa Mandarin.",
        options = listOf(
            "Saya sedang belajar bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sedang belajar bahasa Mandarin.",
        audioToSpeak = "我正在学汉语。"
    ),
    Exercise(
        id = "u11_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 中文 真 好",
        targetPinyin = "Nǐ de Zhōngwén zhēn hǎo",
        targetTranslation = "Bahasa Mandarinmu bagus sekali.",
        options = listOf(
            "Bahasa Mandarinmu bagus sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahasa Mandarinmu bagus sekali.",
        audioToSpeak = "你的中文真好。"
    ),
    Exercise(
        id = "u11_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 正在 学 汉语",
        targetPinyin = "Wǒ zhèngzài xué Hànyǔ",
        targetTranslation = "Saya sedang belajar bahasa Mandarin.",
        sentenceWithBlank = "Saya sedang belajar ________.",
        options = listOf("bahasa Mandarin (lisan)", "sekolah menengah", "sekolah", "sekolah dasar (SD)"),
        correctAnswer = "bahasa Mandarin (lisan)",
        audioToSpeak = "我正在学汉语。"
    ),
    Exercise(
        id = "u11_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang belajar bahasa Mandarin.",
        targetHanzi = "我 正在 学 汉语",
        targetPinyin = "Wǒ zhèngzài xué Hànyǔ",
        wordChips = listOf("我:Wǒ", "学:xué", "汉语:Hànyǔ", "正在:zhèngzài"),
        correctAnswer = "我,正在,学,汉语",
        illustrationRes = 0,
        audioToSpeak = "我正在学汉语。"
    ),
    Exercise(
        id = "u11_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bahasa Mandarinmu bagus sekali.",
        targetHanzi = "你 的 中文 真 好",
        targetPinyin = "Nǐ de Zhōngwén zhēn hǎo",
        wordChips = listOf("真:zhēn", "好:hǎo", "中文:Zhōngwén", "的:de", "你:Nǐ"),
        correctAnswer = "你,的,中文,真,好",
        audioToSpeak = "你的中文真好。"
    )
)

val bab11Stage8Part2Exercises = listOf(
    Exercise(
        id = "u11_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汉语",
        targetPinyin = "Hànyǔ",
        targetTranslation = "bahasa Mandarin (lisan)",
        correctAnswer = "bahasa Mandarin (lisan)",
        audioToSpeak = "汉语",
        pictureOptions = listOf(
            PictureOption("u11_s8_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u11_s8_p2_p1_1", "bahasa Mandarin (lisan)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u11_s8_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u11_s8_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u11_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中文",
        targetPinyin = "Zhōngwén",
        targetTranslation = "bahasa Mandarin (umum)",
        correctAnswer = "bahasa Mandarin (umum)",
        audioToSpeak = "中文",
        pictureOptions = listOf(
            PictureOption("u11_s8_p2_p2_1", "bahasa Mandarin (umum)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u11_s8_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u11_s8_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u11_s8_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u11_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s8_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u11_s8_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u11_s8_p2_q3_pc1_opt1", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s8_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u11_s8_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s8_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u11_s8_p2_q3_pc2_opt2", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s8_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u11_s8_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u11_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s8_p2_q3_1", "汉语", "Hànyǔ", "bahasa Mandarin (lisan)"),
            MatchPairItem("u11_s8_p2_q3_2", "中文", "Zhōngwén", "bahasa Mandarin (umum)"),
            MatchPairItem("u11_s8_p2_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s8_p2_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa Mandarin (lisan)",
        sentenceWithBlank = "汉语 (________)",
        targetHanzi = "汉语",
        targetPinyin = "Hànyǔ",
        correctAnswer = "hanyu",
        keyboardKeys = listOf("h", "a", "n", "y", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "汉语"
    ),
    Exercise(
        id = "u11_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa Mandarin (umum)",
        sentenceWithBlank = "中文 (________)",
        targetHanzi = "中文",
        targetPinyin = "Zhōngwén",
        correctAnswer = "zhongwen",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "e", "a", "i", "u", "b", "d"),
        audioToSpeak = "中文"
    ),
    Exercise(
        id = "u11_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学汉语 让我 认识了 很多 新 朋友",
        targetPinyin = "XuéHànyǔ ràngwǒ rènshile hěnduō xīn péngyou",
        targetTranslation = "Belajar bahasa Mandarin membuat saya mengenal banyak teman baru.",
        options = listOf(
            "Belajar bahasa Mandarin membuat saya mengenal banyak teman baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belajar bahasa Mandarin membuat saya mengenal banyak teman baru.",
        audioToSpeak = "学汉语让我认识了很多新朋友。"
    ),
    Exercise(
        id = "u11_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我会说 一点儿 中文 还在 努力 学",
        targetPinyin = "Wǒhuìshuō yìdiǎnr Zhōngwén háizài nǔlì xué",
        targetTranslation = "Saya bisa sedikit bahasa Mandarin dan masih giat belajar.",
        options = listOf(
            "Saya bisa sedikit bahasa Mandarin dan masih giat belajar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya bisa sedikit bahasa Mandarin dan masih giat belajar.",
        audioToSpeak = "我会说一点儿中文还在努力学。"
    ),
    Exercise(
        id = "u11_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学汉语 让我 认识了 很多 新 朋友",
        targetPinyin = "XuéHànyǔ ràngwǒ rènshile hěnduō xīn péngyou",
        targetTranslation = "Belajar bahasa Mandarin membuat saya mengenal banyak teman baru.",
        sentenceWithBlank = "Belajar ________ membuat saya mengenal banyak teman baru.",
        options = listOf("sekolah dasar (SD)", "bahasa Mandarin (lisan)", "sekolah menengah", "sekolah"),
        correctAnswer = "bahasa Mandarin (lisan)",
        audioToSpeak = "学汉语让我认识了很多新朋友。"
    ),
    Exercise(
        id = "u11_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar bahasa Mandarin membuat saya mengenal banyak teman baru.",
        targetHanzi = "学汉语 让我 认识了 很多 新 朋友",
        targetPinyin = "XuéHànyǔ ràngwǒ rènshile hěnduō xīn péngyou",
        wordChips = listOf("很多:hěnduō", "认识了:rènshile", "学汉语:XuéHànyǔ", "新:xīn", "让我:ràngwǒ", "朋友:péngyou"),
        correctAnswer = "学汉语,让我,认识了,很多,新,朋友",
        illustrationRes = 0,
        audioToSpeak = "学汉语让我认识了很多新朋友。"
    ),
    Exercise(
        id = "u11_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya bisa sedikit bahasa Mandarin dan masih giat belajar.",
        targetHanzi = "我会说 一点儿 中文 还在 努力 学",
        targetPinyin = "Wǒhuìshuō yìdiǎnr Zhōngwén háizài nǔlì xué",
        wordChips = listOf("中文:Zhōngwén", "还在:háizài", "我会说:Wǒhuìshuō", "一点儿:yìdiǎnr", "学:xué", "努力:nǔlì"),
        correctAnswer = "我会说,一点儿,中文,还在,努力,学",
        audioToSpeak = "我会说一点儿中文还在努力学。"
    )
)
