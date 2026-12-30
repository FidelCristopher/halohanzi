package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 36 - Stage 2: Lift, Lantai & Aman
 * Kosakata: 电梯 (diàntī), 层 (céng), 安全 (ānquán)
 */

val bab36Stage2Part1Exercises = listOf(
    Exercise(
        id = "u36_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们坐电梯上十层",
        targetPinyin = "Wǒmen zuò diàntī shàngshí céng",
        targetTranslation = "Kita naik lift ke lantai sepuluh.",
        dialogueSpeakerText = "出门在外注意安全",
        dialogueSpeakerPinyin = "Chūmén zàiwài zhùyì ānquán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("坐:zuò", "电梯:diàntī", "上十:shàngshí", "层:céng", "我们:Wǒmen"),
        correctAnswer = "我们,坐,电梯,上十,层",
        audioToSpeak = "我们坐电梯上十层。"
    ),
    Exercise(
        id = "u36_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门在外注意安全",
        targetPinyin = "Chūmén zàiwài zhùyì ānquán",
        targetTranslation = "Saat bepergian di luar perhatikan keselamatan.",
        dialogueSpeakerText = "我们坐电梯上十层",
        dialogueSpeakerPinyin = "Wǒmen zuò diàntī shàngshí céng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("安全:ānquán", "注意:zhùyì", "出门:Chūmén", "在外:zàiwài"),
        correctAnswer = "出门,在外,注意,安全",
        audioToSpeak = "出门在外注意安全。"
    ),
    Exercise(
        id = "u36_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们坐电梯上十层",
        targetPinyin = "Wǒmen zuò diàntī shàngshí céng",
        targetTranslation = "Kita naik lift ke lantai sepuluh.",
        sentenceWithBlank = "____ 坐 电梯 上十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "层:céng", "坐:zuò", "电梯:diàntī"),
        correctAnswer = "我们,层",
        audioToSpeak = "我们坐电梯上十层。"
    ),
    Exercise(
        id = "u36_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门在外注意安全",
        targetPinyin = "Chūmén zàiwài zhùyì ānquán",
        targetTranslation = "Saat bepergian di luar perhatikan keselamatan.",
        sentenceWithBlank = "____ 在外 注意 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "安全:ānquán", "注意:zhùyì", "在外:zàiwài"),
        correctAnswer = "出门,安全",
        audioToSpeak = "出门在外注意安全。"
    ),
    Exercise(
        id = "u36_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电梯",
        targetPinyin = "diàntī",
        targetTranslation = "lift / elevator",
        correctAnswer = "lift / elevator",
        audioToSpeak = "电梯",
        pictureOptions = listOf(
            PictureOption("u36_s2_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u36_s2_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u36_s2_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u36_s2_p1_p1_1", "lift / elevator", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u36_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "层",
        targetPinyin = "céng",
        targetTranslation = "lantai / lapis",
        correctAnswer = "lantai / lapis",
        audioToSpeak = "层",
        pictureOptions = listOf(
            PictureOption("u36_s2_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u36_s2_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u36_s2_p1_p2_1", "lantai / lapis", "", R.drawable.art_fam_room, true),
            PictureOption("u36_s2_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u36_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s2_p1_q3_pc1_opt4", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s2_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u36_s2_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s2_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u36_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s2_p1_q3_pc2_opt4", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s2_p1_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u36_s2_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u36_s2_p1_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u36_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p1_q3_1", "电梯", "diàntī", "lift / elevator"),
            MatchPairItem("u36_s2_p1_q3_2", "层", "céng", "lantai / lapis"),
            MatchPairItem("u36_s2_p1_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s2_p1_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lift / elevator",
        sentenceWithBlank = "电梯 (________)",
        targetHanzi = "电梯",
        targetPinyin = "diàntī",
        correctAnswer = "dianti",
        keyboardKeys = listOf("d", "i", "a", "n", "t", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "电梯"
    ),
    Exercise(
        id = "u36_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lantai / lapis",
        sentenceWithBlank = "层 (________)",
        targetHanzi = "层",
        targetPinyin = "céng",
        correctAnswer = "ceng",
        keyboardKeys = listOf("c", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "层"
    ),
    Exercise(
        id = "u36_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 坐 电梯 上十 层",
        targetPinyin = "Wǒmen zuò diàntī shàngshí céng",
        targetTranslation = "Kita naik lift ke lantai sepuluh.",
        options = listOf(
            "Kita naik lift ke lantai sepuluh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita naik lift ke lantai sepuluh.",
        audioToSpeak = "我们坐电梯上十层。"
    ),
    Exercise(
        id = "u36_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 在外 注意 安全",
        targetPinyin = "Chūmén zàiwài zhùyì ānquán",
        targetTranslation = "Saat bepergian di luar perhatikan keselamatan.",
        options = listOf(
            "Saat bepergian di luar perhatikan keselamatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat bepergian di luar perhatikan keselamatan.",
        audioToSpeak = "出门在外注意安全。"
    ),
    Exercise(
        id = "u36_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 坐 电梯 上十 层",
        targetPinyin = "Wǒmen zuò diàntī shàngshí céng",
        targetTranslation = "Kita naik lift ke lantai sepuluh.",
        sentenceWithBlank = "Kita naik ________ ke lantai sepuluh.",
        options = listOf("tangga", "di sekitar", "lift", "kompleks perumahan"),
        correctAnswer = "lift",
        audioToSpeak = "我们坐电梯上十层。"
    ),
    Exercise(
        id = "u36_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita naik lift ke lantai sepuluh.",
        targetHanzi = "我们 坐 电梯 上十 层",
        targetPinyin = "Wǒmen zuò diàntī shàngshí céng",
        wordChips = listOf("坐:zuò", "电梯:diàntī", "上十:shàngshí", "层:céng", "我们:Wǒmen"),
        correctAnswer = "我们,坐,电梯,上十,层",
        illustrationRes = 0,
        audioToSpeak = "我们坐电梯上十层。"
    ),
    Exercise(
        id = "u36_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat bepergian di luar perhatikan keselamatan.",
        targetHanzi = "出门 在外 注意 安全",
        targetPinyin = "Chūmén zàiwài zhùyì ānquán",
        wordChips = listOf("安全:ānquán", "注意:zhùyì", "出门:Chūmén", "在外:zàiwài"),
        correctAnswer = "出门,在外,注意,安全",
        audioToSpeak = "出门在外注意安全。"
    )
)

val bab36Stage2Part2Exercises = listOf(
    Exercise(
        id = "u36_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "层",
        targetPinyin = "céng",
        targetTranslation = "lantai / lapis",
        correctAnswer = "lantai / lapis",
        audioToSpeak = "层",
        pictureOptions = listOf(
            PictureOption("u36_s2_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u36_s2_p2_p1_1", "lantai / lapis", "", R.drawable.art_fam_room, true),
            PictureOption("u36_s2_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u36_s2_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u36_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安全",
        targetPinyin = "ānquán",
        targetTranslation = "aman / keselamatan",
        correctAnswer = "aman / keselamatan",
        audioToSpeak = "安全",
        pictureOptions = listOf(
            PictureOption("u36_s2_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u36_s2_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u36_s2_p2_p2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u36_s2_p2_p2_1", "aman / keselamatan", "", R.drawable.art_law_police_station, true)
        )
    ),
    Exercise(
        id = "u36_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s2_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u36_s2_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u36_s2_p2_q3_pc1_opt1", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s2_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u36_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s2_p2_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u36_s2_p2_q3_pc2_opt1", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s2_p2_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u36_s2_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u36_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p2_q3_1", "层", "céng", "lantai / lapis"),
            MatchPairItem("u36_s2_p2_q3_2", "安全", "ānquán", "aman / keselamatan"),
            MatchPairItem("u36_s2_p2_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s2_p2_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lantai / lapis",
        sentenceWithBlank = "层 (________)",
        targetHanzi = "层",
        targetPinyin = "céng",
        correctAnswer = "ceng",
        keyboardKeys = listOf("c", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "层"
    ),
    Exercise(
        id = "u36_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aman / keselamatan",
        sentenceWithBlank = "安全 (________)",
        targetHanzi = "安全",
        targetPinyin = "ānquán",
        correctAnswer = "anquan",
        keyboardKeys = listOf("a", "n", "q", "u", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "安全"
    ),
    Exercise(
        id = "u36_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这栋大楼 一共 二十层 电梯运行 非常 平稳",
        targetPinyin = "Zhèdòngdàlóu yígòng èrshícéng diàntīyùnxíng fēicháng píngwěn",
        targetTranslation = "Gedung ini total dua puluh lantai, liftnya berjalan sangat halus.",
        options = listOf(
            "Gedung ini total dua puluh lantai, liftnya berjalan sangat halus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gedung ini total dua puluh lantai, liftnya berjalan sangat halus.",
        audioToSpeak = "这栋大楼一共二十层电梯运行非常平稳。"
    ),
    Exercise(
        id = "u36_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区晚上 路灯 明亮 治安 非常 安全",
        targetPinyin = "Xiǎoqūwǎnshang lùdēng míngliàng zhìān fēicháng ānquán",
        targetTranslation = "Malam hari lampu kompleks terang dan keamanannya sangat terjaga.",
        options = listOf(
            "Malam hari lampu kompleks terang dan keamanannya sangat terjaga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam hari lampu kompleks terang dan keamanannya sangat terjaga.",
        audioToSpeak = "小区晚上路灯明亮治安非常安全。"
    ),
    Exercise(
        id = "u36_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这栋大楼 一共 二十层 电梯运行 非常 平稳",
        targetPinyin = "Zhèdòngdàlóu yígòng èrshícéng diàntīyùnxíng fēicháng píngwěn",
        targetTranslation = "Gedung ini total dua puluh lantai, liftnya berjalan sangat halus.",
        sentenceWithBlank = "Gedung ini total dua puluh ________, liftnya berjalan sangat halus.",
        options = listOf("di sekitar", "kompleks perumahan", "lantai", "tangga"),
        correctAnswer = "lantai",
        audioToSpeak = "这栋大楼一共二十层电梯运行非常平稳。"
    ),
    Exercise(
        id = "u36_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gedung ini total dua puluh lantai, liftnya berjalan sangat halus.",
        targetHanzi = "这栋大楼 一共 二十层 电梯运行 非常 平稳",
        targetPinyin = "Zhèdòngdàlóu yígòng èrshícéng diàntīyùnxíng fēicháng píngwěn",
        wordChips = listOf("平稳:píngwěn", "非常:fēicháng", "一共:yígòng", "二十层:èrshícéng", "这栋大楼:Zhèdòngdàlóu", "电梯运行:diàntīyùnxíng"),
        correctAnswer = "这栋大楼,一共,二十层,电梯运行,非常,平稳",
        illustrationRes = 0,
        audioToSpeak = "这栋大楼一共二十层电梯运行非常平稳。"
    ),
    Exercise(
        id = "u36_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Malam hari lampu kompleks terang dan keamanannya sangat terjaga.",
        targetHanzi = "小区晚上 路灯 明亮 治安 非常 安全",
        targetPinyin = "Xiǎoqūwǎnshang lùdēng míngliàng zhìān fēicháng ānquán",
        wordChips = listOf("安全:ānquán", "小区晚上:Xiǎoqūwǎnshang", "明亮:míngliàng", "非常:fēicháng", "治安:zhìān", "路灯:lùdēng"),
        correctAnswer = "小区晚上,路灯,明亮,治安,非常,安全",
        audioToSpeak = "小区晚上路灯明亮治安非常安全。"
    )
)
