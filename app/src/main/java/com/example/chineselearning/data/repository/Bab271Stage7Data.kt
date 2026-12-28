package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 271 - Stage 7: Bunga Krisan & Seruan Wah
 * Kosakata: 菊花 (júhuā), 哇 (wā)
 */

val bab271Stage7Part1Exercises = listOf(
    Exercise(
        id = "u271_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "菊花",
        targetPinyin = "júhuā",
        targetTranslation = "bunga krisan",
        correctAnswer = "bunga krisan",
        audioToSpeak = "菊花",
        pictureOptions = listOf(
            PictureOption("u271_s7_p1_p1_1", "bunga krisan", "", R.drawable.art_nature_flower, true),
            PictureOption("u271_s7_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u271_s7_p1_p1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u271_s7_p1_p1_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u271_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哇",
        targetPinyin = "wā",
        targetTranslation = "wah / wow",
        correctAnswer = "wah / wow",
        audioToSpeak = "哇",
        pictureOptions = listOf(
            PictureOption("u271_s7_p1_p2_1", "wah / wow", "", R.drawable.art_expr_wow, true),
            PictureOption("u271_s7_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u271_s7_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u271_s7_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u271_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s7_p1_q3_pc1_opt1", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s7_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u271_s7_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u271_s7_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u271_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s7_p1_q3_pc2_opt1", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s7_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u271_s7_p1_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u271_s7_p1_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u271_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s7_p1_q3_1", "菊花", "júhuā", "bunga krisan"),
            MatchPairItem("u271_s7_p1_q3_2", "哇", "wā", "wah / wow"),
            MatchPairItem("u271_s7_p1_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s7_p1_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga krisan",
        sentenceWithBlank = "菊花 (________)",
        targetHanzi = "菊花",
        targetPinyin = "júhuā",
        correctAnswer = "juhua",
        keyboardKeys = listOf("j", "u", "h", "a", "e", "i", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "菊花"
    ),
    Exercise(
        id = "u271_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wah / wow",
        sentenceWithBlank = "哇 (________)",
        targetHanzi = "哇",
        targetPinyin = "wā",
        correctAnswer = "wa",
        keyboardKeys = listOf("w", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "哇"
    ),
    Exercise(
        id = "u271_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 公园 里 举办 了 盛大的 菊花 展览",
        targetPinyin = "Qiūtiān gōngyuán lǐ jǔbàn le shèngdàde júhuā zhǎnlǎn",
        targetTranslation = "Di musim gugur taman mengadakan pameran bunga krisan yang meriah.",
        options = listOf(
            "Di musim gugur taman mengadakan pameran bunga krisan yang meriah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di musim gugur taman mengadakan pameran bunga krisan yang meriah.",
        audioToSpeak = "秋天公园里举办了盛大的菊花展览。"
    ),
    Exercise(
        id = "u271_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哇今晚 的 星空 真是 太 璀璨 迷人 了",
        targetPinyin = "Wājīnwǎn de xīngkōng zhēnshì tài cuǐcàn mírén le",
        targetTranslation = "Wah, langit berbintang malam ini sungguh sangat indah berkilauan!",
        options = listOf(
            "Wah, langit berbintang malam ini sungguh sangat indah berkilauan!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Wah, langit berbintang malam ini sungguh sangat indah berkilauan!",
        audioToSpeak = "哇今晚的星空真是太璀璨迷人了。"
    ),
    Exercise(
        id = "u271_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "秋天 公园 里 举办 了 盛大的 菊花 展览",
        targetPinyin = "Qiūtiān gōngyuán lǐ jǔbàn le shèngdàde júhuā zhǎnlǎn",
        targetTranslation = "Di musim gugur taman mengadakan pameran bunga krisan yang meriah.",
        sentenceWithBlank = "Di musim gugur taman mengadakan pameran bunga krisan yang meriah. (arti 菊花 = ________)",
        options = listOf("poin utama", "unsur penting", "menimbang", "bunga krisan"),
        correctAnswer = "bunga krisan",
        audioToSpeak = "秋天公园里举办了盛大的菊花展览。"
    ),
    Exercise(
        id = "u271_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di musim gugur taman mengadakan pameran bunga krisan yang meriah.",
        targetHanzi = "秋天 公园 里 举办 了 盛大的 菊花 展览",
        targetPinyin = "Qiūtiān gōngyuán lǐ jǔbàn le shèngdàde júhuā zhǎnlǎn",
        wordChips = listOf("盛大的:shèngdàde", "举办:jǔbàn", "里:lǐ", "秋天:Qiūtiān", "菊花:júhuā", "展览:zhǎnlǎn", "了:le", "公园:gōngyuán"),
        correctAnswer = "秋天,公园,里,举办,了,盛大的,菊花,展览",
        illustrationRes = 0,
        audioToSpeak = "秋天公园里举办了盛大的菊花展览。"
    ),
    Exercise(
        id = "u271_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Wah, langit berbintang malam ini sungguh sangat indah berkilauan!",
        targetHanzi = "哇今晚 的 星空 真是 太 璀璨 迷人 了",
        targetPinyin = "Wājīnwǎn de xīngkōng zhēnshì tài cuǐcàn mírén le",
        wordChips = listOf("璀璨:cuǐcàn", "星空:xīngkōng", "的:de", "真是:zhēnshì", "了:le", "哇今晚:Wājīnwǎn", "太:tài", "迷人:mírén"),
        correctAnswer = "哇今晚,的,星空,真是,太,璀璨,迷人,了",
        audioToSpeak = "哇今晚的星空真是太璀璨迷人了。"
    )
)

val bab271Stage7Part2Exercises = listOf(
    Exercise(
        id = "u271_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "菊花",
        targetPinyin = "júhuā",
        targetTranslation = "bunga krisan",
        correctAnswer = "bunga krisan",
        audioToSpeak = "菊花",
        pictureOptions = listOf(
            PictureOption("u271_s7_p2_p1_1", "bunga krisan", "", R.drawable.art_nature_flower, true),
            PictureOption("u271_s7_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u271_s7_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u271_s7_p2_p1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u271_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哇",
        targetPinyin = "wā",
        targetTranslation = "wah / wow",
        correctAnswer = "wah / wow",
        audioToSpeak = "哇",
        pictureOptions = listOf(
            PictureOption("u271_s7_p2_p2_1", "wah / wow", "", R.drawable.art_expr_wow, true),
            PictureOption("u271_s7_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u271_s7_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u271_s7_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u271_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s7_p2_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u271_s7_p2_q3_pc1_opt2", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s7_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u271_s7_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u271_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s7_p2_q3_pc2_opt1", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s7_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u271_s7_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u271_s7_p2_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u271_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s7_p2_q3_1", "菊花", "júhuā", "bunga krisan"),
            MatchPairItem("u271_s7_p2_q3_2", "哇", "wā", "wah / wow"),
            MatchPairItem("u271_s7_p2_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s7_p2_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga krisan",
        sentenceWithBlank = "菊花 (________)",
        targetHanzi = "菊花",
        targetPinyin = "júhuā",
        correctAnswer = "juhua",
        keyboardKeys = listOf("j", "u", "h", "a", "e", "i", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "菊花"
    ),
    Exercise(
        id = "u271_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wah / wow",
        sentenceWithBlank = "哇 (________)",
        targetHanzi = "哇",
        targetPinyin = "wā",
        correctAnswer = "wa",
        keyboardKeys = listOf("w", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "哇"
    ),
    Exercise(
        id = "u271_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 办公 累了 泡 一杯 菊花茶 非常 舒服",
        targetPinyin = "Xiàwǔ bàngōng lèile pào yìbēi júhuāchá fēicháng shūfu",
        targetTranslation = "Sore hari lelah bekerja, menyeduh secangkir teh krisan sangat nyaman.",
        options = listOf(
            "Sore hari lelah bekerja, menyeduh secangkir teh krisan sangat nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore hari lelah bekerja, menyeduh secangkir teh krisan sangat nyaman.",
        audioToSpeak = "下午办公累了泡一杯菊花茶非常舒服。"
    ),
    Exercise(
        id = "u271_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哇 这家 面包店 的 芝士 蛋糕 太香 了",
        targetPinyin = "Wā zhèjiā miànbāodiàn de zhīshì dàngāo tàixiāng le",
        targetTranslation = "Wow, kue keju di toko roti ini harum sekali!",
        options = listOf(
            "Wow, kue keju di toko roti ini harum sekali!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Wow, kue keju di toko roti ini harum sekali!",
        audioToSpeak = "哇这家面包店的芝士蛋糕太香了。"
    ),
    Exercise(
        id = "u271_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午 办公 累了 泡 一杯 菊花茶 非常 舒服",
        targetPinyin = "Xiàwǔ bàngōng lèile pào yìbēi júhuāchá fēicháng shūfu",
        targetTranslation = "Sore hari lelah bekerja, menyeduh secangkir teh krisan sangat nyaman.",
        sentenceWithBlank = "Sore hari lelah bekerja, menyeduh secangkir teh krisan sangat nyaman. (arti 菊花 = ________)",
        options = listOf("unsur penting", "menimbang", "bunga krisan", "poin utama"),
        correctAnswer = "bunga krisan",
        audioToSpeak = "下午办公累了泡一杯菊花茶非常舒服。"
    ),
    Exercise(
        id = "u271_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore hari lelah bekerja, menyeduh secangkir teh krisan sangat nyaman.",
        targetHanzi = "下午 办公 累了 泡 一杯 菊花茶 非常 舒服",
        targetPinyin = "Xiàwǔ bàngōng lèile pào yìbēi júhuāchá fēicháng shūfu",
        wordChips = listOf("泡:pào", "非常:fēicháng", "舒服:shūfu", "菊花茶:júhuāchá", "下午:Xiàwǔ", "办公:bàngōng", "一杯:yìbēi", "累了:lèile"),
        correctAnswer = "下午,办公,累了,泡,一杯,菊花茶,非常,舒服",
        illustrationRes = 0,
        audioToSpeak = "下午办公累了泡一杯菊花茶非常舒服。"
    ),
    Exercise(
        id = "u271_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Wow, kue keju di toko roti ini harum sekali!",
        targetHanzi = "哇 这家 面包店 的 芝士 蛋糕 太香 了",
        targetPinyin = "Wā zhèjiā miànbāodiàn de zhīshì dàngāo tàixiāng le",
        wordChips = listOf("哇:Wā", "面包店:miànbāodiàn", "蛋糕:dàngāo", "了:le", "太香:tàixiāng", "这家:zhèjiā", "的:de", "芝士:zhīshì"),
        correctAnswer = "哇,这家,面包店,的,芝士,蛋糕,太香,了",
        audioToSpeak = "哇这家面包店的芝士蛋糕太香了。"
    )
)
