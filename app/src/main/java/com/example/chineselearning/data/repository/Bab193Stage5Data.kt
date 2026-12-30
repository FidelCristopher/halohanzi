package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab193Stage5Part1Exercises = listOf(
    Exercise(
        id = "u193_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "网购在消费中占的比重越来越大",
        targetPinyin = "Wǎnggòu zài xiāofèi zhōng zhàn de bǐzhòng yuèláiyuè dà",
        targetTranslation = "Porsi belanja daring dalam konsumsi semakin besar.",
        dialogueSpeakerText = "各地过春节的习俗各不相同",
        dialogueSpeakerPinyin = "Gèdì guò Chūnjié de xísú gè bù xiāngtóng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "消费:xiāofèi", "占:zhàn", "中:zhōng", "越来越:yuèláiyuè", "网购:Wǎnggòu", "在:zài", "比重:bǐzhòng", "大:dà"),
        correctAnswer = "网购,在,消费,中,占,的,比重,越来越,大",
        audioToSpeak = "网购在消费中占的比重越来越大"
    ),
    Exercise(
        id = "u193_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "各地过春节的习俗各不相同",
        targetPinyin = "Gèdì guò Chūnjié de xísú gè bù xiāngtóng",
        targetTranslation = "Adat merayakan Imlek di berbagai daerah berbeda-beda.",
        dialogueSpeakerText = "网购在消费中占的比重越来越大",
        dialogueSpeakerPinyin = "Wǎnggòu zài xiāofèi zhōng zhàn de bǐzhòng yuèláiyuè dà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("习俗:xísú", "各地:Gèdì", "春节:Chūnjié", "不:bù", "过:guò", "的:de", "相同:xiāngtóng", "各:gè"),
        correctAnswer = "各地,过,春节,的,习俗,各,不,相同",
        audioToSpeak = "各地过春节的习俗各不相同"
    ),
    Exercise(
        id = "u193_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "网购在消费中占的比重越来越大",
        targetPinyin = "Wǎnggòu zài xiāofèi zhōng zhàn de bǐzhòng yuèláiyuè dà",
        targetTranslation = "Porsi belanja daring dalam konsumsi semakin besar.",
        sentenceWithBlank = "____ 在 消费 中 占 的 比重 越来越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("网购:Wǎnggòu", "大:dà", "的:de", "消费:xiāofèi"),
        correctAnswer = "网购,大",
        audioToSpeak = "网购在消费中占的比重越来越大"
    ),
    Exercise(
        id = "u193_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "各地过春节的习俗各不相同",
        targetPinyin = "Gèdì guò Chūnjié de xísú gè bù xiāngtóng",
        targetTranslation = "Adat merayakan Imlek di berbagai daerah berbeda-beda.",
        sentenceWithBlank = "____ 过 春节 的 习俗 各 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("各地:Gèdì", "相同:xiāngtóng", "习俗:xísú", "春节:Chūnjié"),
        correctAnswer = "各地,相同",
        audioToSpeak = "各地过春节的习俗各不相同"
    ),
    Exercise(
        id = "u193_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比重",
        targetPinyin = "bǐzhòng",
        targetTranslation = "proporsi / porsi",
        correctAnswer = "proporsi / porsi",
        audioToSpeak = "比重",
        pictureOptions = listOf(
            PictureOption("u193_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u193_s5_p1_opt1_1", "proporsi / porsi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u193_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u193_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u193_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "习俗",
        targetPinyin = "xísú",
        targetTranslation = "adat istiadat / tradisi",
        correctAnswer = "adat istiadat / tradisi",
        audioToSpeak = "习俗",
        pictureOptions = listOf(
            PictureOption("u193_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u193_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u193_s5_p1_opt2_1", "adat istiadat / tradisi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u193_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u193_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猜测",
        targetPinyin = "cāicè",
        targetTranslation = "menduga / menebak",
        correctAnswer = "menduga / menebak",
        audioToSpeak = "猜测",
        pictureOptions = listOf(
            PictureOption("u193_s5_p1_q3_pc1_opt4", "menduga / menebak", "", R.drawable.art_log_question, true),
            PictureOption("u193_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u193_s5_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u193_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u193_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s5_p1_m3_1", "比重", "bǐzhòng", "proporsi / porsi"),
            MatchPairItem("u193_s5_p1_m3_2", "习俗", "xísú", "adat istiadat / tradisi"),
            MatchPairItem("u193_s5_p1_m3_3", "猜测", "cāicè", "menduga / menebak")
        )
    ),

    Exercise(
        id = "u193_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "proporsi / porsi",
        sentenceWithBlank = "比重 (________)",
        targetHanzi = "比重",
        targetPinyin = "bǐzhòng",
        correctAnswer = "bizhong",
        keyboardKeys = listOf("b", "i", "z", "h", "o", "n", "g", "a", "e", "u", "s", "t"),
        audioToSpeak = "比重"
    ),

    Exercise(
        id = "u193_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adat istiadat / tradisi",
        sentenceWithBlank = "习俗 (________)",
        targetHanzi = "习俗",
        targetPinyin = "xísú",
        correctAnswer = "xisu",
        keyboardKeys = listOf("x", "i", "s", "u", "a", "e", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "习俗"
    ),

    Exercise(
        id = "u193_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "网购 在 消费 中 占 的 比重 越来越 大",
        targetPinyin = "Wǎnggòu zài xiāofèi zhōng zhàn de bǐzhòng yuèláiyuè dà",
        targetTranslation = "Porsi belanja daring dalam konsumsi semakin besar.",
        correctAnswer = "Porsi belanja daring dalam konsumsi semakin besar.",
        audioToSpeak = "网购在消费中占的比重越来越大",
        options = listOf(
            "Porsi belanja daring dalam konsumsi semakin besar.",
            "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun.",
            "Mendengar kabar ini hati semua orang terasa berat.",
            "Tolong jaga baik-baik barang berharga Anda."
        )
    ),

    Exercise(
        id = "u193_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "各地 过 春节 的 习俗 各 不 相同",
        targetPinyin = "Gèdì guò Chūnjié de xísú gè bù xiāngtóng",
        targetTranslation = "Adat merayakan Imlek di berbagai daerah berbeda-beda.",
        correctAnswer = "Adat merayakan Imlek di berbagai daerah berbeda-beda.",
        illustrationRes = 0,
        audioToSpeak = "各地过春节的习俗各不相同",
        options = listOf(
            "Adat merayakan Imlek di berbagai daerah berbeda-beda.",
            "Sebelum ada bukti jangan sembarangan menduga.",
            "Memahami adat setempat membuat perjalanan lebih menyenangkan.",
            "Hujan turun, ayo kita berteduh di bawah atap dulu."
        )
    ),

    Exercise(
        id = "u193_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Porsi belanja daring dalam konsumsi semakin besar.",
        targetHanzi = "网购 在 消费 中 占 的 比重 越来越 大",
        targetPinyin = "Wǎnggòu zài xiāofèi zhōng zhàn de bǐzhòng yuèláiyuè dà",
        wordChips = listOf("的:de", "消费:xiāofèi", "占:zhàn", "中:zhōng", "越来越:yuèláiyuè", "网购:Wǎnggòu", "在:zài", "比重:bǐzhòng", "大:dà"),
        correctAnswer = "网购,在,消费,中,占,的,比重,越来越,大",
        illustrationRes = 0,
        audioToSpeak = "网购在消费中占的比重越来越大"
    ),

    Exercise(
        id = "u193_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adat merayakan Imlek di berbagai daerah berbeda-beda.",
        targetHanzi = "各地 过 春节 的 习俗 各 不 相同",
        targetPinyin = "Gèdì guò Chūnjié de xísú gè bù xiāngtóng",
        wordChips = listOf("习俗:xísú", "各地:Gèdì", "春节:Chūnjié", "不:bù", "过:guò", "的:de", "相同:xiāngtóng", "各:gè"),
        correctAnswer = "各地,过,春节,的,习俗,各,不,相同",
        audioToSpeak = "各地过春节的习俗各不相同"
    )
)

val bab193Stage5Part2Exercises = listOf(
    Exercise(
        id = "u193_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "习俗",
        targetPinyin = "xísú",
        targetTranslation = "adat istiadat / tradisi",
        correctAnswer = "adat istiadat / tradisi",
        audioToSpeak = "习俗",
        pictureOptions = listOf(
            PictureOption("u193_s5_p2_opt1_1", "adat istiadat / tradisi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u193_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u193_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u193_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u193_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猜测",
        targetPinyin = "cāicè",
        targetTranslation = "menduga / menebak",
        correctAnswer = "menduga / menebak",
        audioToSpeak = "猜测",
        pictureOptions = listOf(
            PictureOption("u193_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u193_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u193_s5_p2_opt2_1", "menduga / menebak", "", R.drawable.art_log_question, true),
            PictureOption("u193_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u193_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比重",
        targetPinyin = "bǐzhòng",
        targetTranslation = "proporsi / porsi",
        correctAnswer = "proporsi / porsi",
        audioToSpeak = "比重",
        pictureOptions = listOf(
            PictureOption("u193_s5_p2_q3_pc1_opt1", "proporsi / porsi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u193_s5_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u193_s5_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u193_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u193_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s5_p2_m3_1", "比重", "bǐzhòng", "proporsi / porsi"),
            MatchPairItem("u193_s5_p2_m3_2", "习俗", "xísú", "adat istiadat / tradisi"),
            MatchPairItem("u193_s5_p2_m3_3", "猜测", "cāicè", "menduga / menebak")
        )
    ),

    Exercise(
        id = "u193_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adat istiadat / tradisi",
        sentenceWithBlank = "习俗 (________)",
        targetHanzi = "习俗",
        targetPinyin = "xísú",
        correctAnswer = "xisu",
        keyboardKeys = listOf("x", "i", "s", "u", "a", "e", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "习俗"
    ),

    Exercise(
        id = "u193_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menduga / menebak",
        sentenceWithBlank = "猜测 (________)",
        targetHanzi = "猜测",
        targetPinyin = "cāicè",
        correctAnswer = "caice",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "猜测"
    ),

    Exercise(
        id = "u193_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没有 证据 之前 不要 随便 猜测",
        targetPinyin = "Méiyǒu zhèngjù zhīqián búyào suíbiàn cāicè",
        targetTranslation = "Sebelum ada bukti jangan sembarangan menduga.",
        correctAnswer = "Sebelum ada bukti jangan sembarangan menduga.",
        audioToSpeak = "没有证据之前不要随便猜测",
        options = listOf(
            "Sebelum ada bukti jangan sembarangan menduga.",
            "Mendengar kabar ini hati semua orang terasa berat.",
            "Tolong jaga baik-baik barang berharga Anda.",
            "Fokus kerja perusahaan tahun ini adalah riset produk."
        )
    ),

    Exercise(
        id = "u193_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "了解 当地 习俗 能 让 旅行 更 愉快",
        targetPinyin = "Liǎojiě dāngdì xísú néng ràng lǚxíng gèng yúkuài",
        targetTranslation = "Memahami adat setempat membuat perjalanan lebih menyenangkan.",
        correctAnswer = "Memahami adat setempat membuat perjalanan lebih menyenangkan.",
        illustrationRes = 0,
        audioToSpeak = "了解当地习俗能让旅行更愉快",
        options = listOf(
            "Memahami adat setempat membuat perjalanan lebih menyenangkan.",
            "Sebelum ada bukti jangan sembarangan menduga.",
            "Hujan turun, ayo kita berteduh di bawah atap dulu.",
            "Asal mau berusaha tekun pasti bisa menguasainya."
        )
    ),

    Exercise(
        id = "u193_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ada bukti jangan sembarangan menduga.",
        targetHanzi = "没有 证据 之前 不要 随便 猜测",
        targetPinyin = "Méiyǒu zhèngjù zhīqián búyào suíbiàn cāicè",
        wordChips = listOf("不要:búyào", "证据:zhèngjù", "随便:suíbiàn", "之前:zhīqián", "猜测:cāicè", "没有:Méiyǒu"),
        correctAnswer = "没有,证据,之前,不要,随便,猜测",
        illustrationRes = 0,
        audioToSpeak = "没有证据之前不要随便猜测"
    ),

    Exercise(
        id = "u193_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memahami adat setempat membuat perjalanan lebih menyenangkan.",
        targetHanzi = "了解 当地 习俗 能 让 旅行 更 愉快",
        targetPinyin = "Liǎojiě dāngdì xísú néng ràng lǚxíng gèng yúkuài",
        wordChips = listOf("习俗:xísú", "能:néng", "了解:Liǎojiě", "愉快:yúkuài", "当地:dāngdì", "让:ràng", "旅行:lǚxíng", "更:gèng"),
        correctAnswer = "了解,当地,习俗,能,让,旅行,更,愉快",
        audioToSpeak = "了解当地习俗能让旅行更愉快"
    )
)
