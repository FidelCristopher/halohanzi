package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 244 - Stage 3: Mengambil Risiko, Menerjang & Untungnya
 * Kosakata: 冒险 (màoxiǎn), 冒 (mào), 多亏 (duōkuī)
 */

val bab244Stage3Part1Exercises = listOf(
    Exercise(
        id = "u244_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冒险",
        targetPinyin = "màoxiǎn",
        targetTranslation = "mengambil risiko / petualangan",
        correctAnswer = "mengambil risiko / petualangan",
        audioToSpeak = "冒险",
        pictureOptions = listOf(
            PictureOption("u244_s3_p1_p1_1", "mengambil risiko / petualangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u244_s3_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u244_s3_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u244_s3_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u244_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冒",
        targetPinyin = "mào",
        targetTranslation = "menerjang / mengepul",
        correctAnswer = "menerjang / mengepul",
        audioToSpeak = "冒",
        pictureOptions = listOf(
            PictureOption("u244_s3_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u244_s3_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u244_s3_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u244_s3_p1_p2_1", "menerjang / mengepul", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u244_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s3_p1_q3_pc1_opt2", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s3_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u244_s3_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u244_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u244_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s3_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u244_s3_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u244_s3_p1_q3_pc2_opt3", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s3_p1_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u244_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s3_p1_q3_1", "冒险", "màoxiǎn", "mengambil risiko / petualangan"),
            MatchPairItem("u244_s3_p1_q3_2", "冒", "mào", "menerjang / mengepul"),
            MatchPairItem("u244_s3_p1_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s3_p1_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil risiko / petualangan",
        sentenceWithBlank = "冒险 (________)",
        targetHanzi = "冒险",
        targetPinyin = "màoxiǎn",
        correctAnswer = "maoxian",
        keyboardKeys = listOf("m", "a", "o", "x", "i", "n", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "冒险"
    ),
    Exercise(
        id = "u244_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerjang / mengepul",
        sentenceWithBlank = "冒 (________)",
        targetHanzi = "冒",
        targetPinyin = "mào",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "冒"
    ),
    Exercise(
        id = "u244_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天色 已经 晚了 别 冒险 走 山路 了",
        targetPinyin = "Tiānsè yǐjīng wǎnle bié màoxiǎn zǒu shānlù le",
        targetTranslation = "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung.",
        options = listOf(
            "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung.",
        audioToSpeak = "天色已经晚了别冒险走山路了。"
    ),
    Exercise(
        id = "u244_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快递员 冒 着 大雨 把 包裹 准时 送到",
        targetPinyin = "Kuàidìyuán mào zhe dàyǔ bǎ bāoguǒ zhǔnshí sòngdào",
        targetTranslation = "Kurir menerjang hujan deras untuk mengantar paket tepat waktu.",
        options = listOf(
            "Kurir menerjang hujan deras untuk mengantar paket tepat waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kurir menerjang hujan deras untuk mengantar paket tepat waktu.",
        audioToSpeak = "快递员冒着大雨把包裹准时送到。"
    ),
    Exercise(
        id = "u244_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天色 已经 晚了 别 冒险 走 山路 了",
        targetPinyin = "Tiānsè yǐjīng wǎnle bié màoxiǎn zǒu shānlù le",
        targetTranslation = "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung.",
        sentenceWithBlank = "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung. (arti 冒险 = ________)",
        options = listOf("mengambil risiko", "memperluas", "mendirikan usaha", "pabrikan"),
        correctAnswer = "mengambil risiko",
        audioToSpeak = "天色已经晚了别冒险走山路了。"
    ),
    Exercise(
        id = "u244_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung.",
        targetHanzi = "天色 已经 晚了 别 冒险 走 山路 了",
        targetPinyin = "Tiānsè yǐjīng wǎnle bié màoxiǎn zǒu shānlù le",
        wordChips = listOf("山路:shānlù", "晚了:wǎnle", "别:bié", "走:zǒu", "天色:Tiānsè", "冒险:màoxiǎn", "了:le", "已经:yǐjīng"),
        correctAnswer = "天色,已经,晚了,别,冒险,走,山路,了",
        illustrationRes = 0,
        audioToSpeak = "天色已经晚了别冒险走山路了。"
    ),
    Exercise(
        id = "u244_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kurir menerjang hujan deras untuk mengantar paket tepat waktu.",
        targetHanzi = "快递员 冒 着 大雨 把 包裹 准时 送到",
        targetPinyin = "Kuàidìyuán mào zhe dàyǔ bǎ bāoguǒ zhǔnshí sòngdào",
        wordChips = listOf("冒:mào", "送到:sòngdào", "快递员:Kuàidìyuán", "把:bǎ", "包裹:bāoguǒ", "准时:zhǔnshí", "着:zhe", "大雨:dàyǔ"),
        correctAnswer = "快递员,冒,着,大雨,把,包裹,准时,送到",
        audioToSpeak = "快递员冒着大雨把包裹准时送到。"
    )
)

val bab244Stage3Part2Exercises = listOf(
    Exercise(
        id = "u244_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冒",
        targetPinyin = "mào",
        targetTranslation = "menerjang / mengepul",
        correctAnswer = "menerjang / mengepul",
        audioToSpeak = "冒",
        pictureOptions = listOf(
            PictureOption("u244_s3_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u244_s3_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u244_s3_p2_p1_1", "menerjang / mengepul", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s3_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u244_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多亏",
        targetPinyin = "duōkuī",
        targetTranslation = "untungnya / berkat",
        correctAnswer = "untungnya / berkat",
        audioToSpeak = "多亏",
        pictureOptions = listOf(
            PictureOption("u244_s3_p2_p2_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u244_s3_p2_p2_1", "untungnya / berkat", "", R.drawable.art_yuan_currency, true),
            PictureOption("u244_s3_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u244_s3_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u244_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u244_s3_p2_q3_pc1_opt2", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s3_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u244_s3_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u244_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s3_p2_q3_pc2_opt1", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s3_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u244_s3_p2_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u244_s3_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u244_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s3_p2_q3_1", "冒", "mào", "menerjang / mengepul"),
            MatchPairItem("u244_s3_p2_q3_2", "多亏", "duōkuī", "untungnya / berkat"),
            MatchPairItem("u244_s3_p2_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s3_p2_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerjang / mengepul",
        sentenceWithBlank = "冒 (________)",
        targetHanzi = "冒",
        targetPinyin = "mào",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "冒"
    ),
    Exercise(
        id = "u244_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "untungnya / berkat",
        sentenceWithBlank = "多亏 (________)",
        targetHanzi = "多亏",
        targetPinyin = "duōkuī",
        correctAnswer = "duokui",
        keyboardKeys = listOf("d", "u", "o", "k", "i", "a", "e", "b", "g", "h", "j", "l"),
        audioToSpeak = "多亏"
    ),
    Exercise(
        id = "u244_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多亏 你 提醒 我 差点 忘了 带 护照",
        targetPinyin = "Duōkuī nǐ tíxǐng wǒ chàdiǎn wàngle dài hùzhào",
        targetTranslation = "Untungnya kamu mengingatkan, saya hampir lupa membawa paspor.",
        options = listOf(
            "Untungnya kamu mengingatkan, saya hampir lupa membawa paspor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Untungnya kamu mengingatkan, saya hampir lupa membawa paspor.",
        audioToSpeak = "多亏你提醒我差点忘了带护照。"
    ),
    Exercise(
        id = "u244_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 出锅 的 包子 正在 冒 着 热气",
        targetPinyin = "Gāng chūguō de bāozi zhèngzài mào zhe rèqì",
        targetTranslation = "Bakpao yang baru diangkat dari kukusan sedang mengepulkan uap panas.",
        options = listOf(
            "Bakpao yang baru diangkat dari kukusan sedang mengepulkan uap panas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bakpao yang baru diangkat dari kukusan sedang mengepulkan uap panas.",
        audioToSpeak = "刚出锅的包子正在冒着热气。"
    ),
    Exercise(
        id = "u244_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "多亏 你 提醒 我 差点 忘了 带 护照",
        targetPinyin = "Duōkuī nǐ tíxǐng wǒ chàdiǎn wàngle dài hùzhào",
        targetTranslation = "Untungnya kamu mengingatkan, saya hampir lupa membawa paspor.",
        sentenceWithBlank = "Untungnya kamu mengingatkan, saya hampir lupa membawa paspor. (arti 冒 = ________)",
        options = listOf("menerjang", "memperluas", "pabrikan", "mendirikan usaha"),
        correctAnswer = "menerjang",
        audioToSpeak = "多亏你提醒我差点忘了带护照。"
    ),
    Exercise(
        id = "u244_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untungnya kamu mengingatkan, saya hampir lupa membawa paspor.",
        targetHanzi = "多亏 你 提醒 我 差点 忘了 带 护照",
        targetPinyin = "Duōkuī nǐ tíxǐng wǒ chàdiǎn wàngle dài hùzhào",
        wordChips = listOf("提醒:tíxǐng", "多亏:Duōkuī", "你:nǐ", "带:dài", "差点:chàdiǎn", "护照:hùzhào", "忘了:wàngle", "我:wǒ"),
        correctAnswer = "多亏,你,提醒,我,差点,忘了,带,护照",
        illustrationRes = 0,
        audioToSpeak = "多亏你提醒我差点忘了带护照。"
    ),
    Exercise(
        id = "u244_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bakpao yang baru diangkat dari kukusan sedang mengepulkan uap panas.",
        targetHanzi = "刚 出锅 的 包子 正在 冒 着 热气",
        targetPinyin = "Gāng chūguō de bāozi zhèngzài mào zhe rèqì",
        wordChips = listOf("着:zhe", "出锅:chūguō", "刚:Gāng", "冒:mào", "包子:bāozi", "正在:zhèngzài", "热气:rèqì", "的:de"),
        correctAnswer = "刚,出锅,的,包子,正在,冒,着,热气",
        audioToSpeak = "刚出锅的包子正在冒着热气。"
    )
)
