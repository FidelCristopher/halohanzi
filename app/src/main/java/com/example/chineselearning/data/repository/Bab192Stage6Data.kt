package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab192Stage6Part1Exercises = listOf(
    Exercise(
        id = "u192_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别为难他了他也做不了主",
        targetPinyin = "Bié wéinán tā le tā yě zuò bù liǎo zhǔ",
        targetTranslation = "Jangan mempersulit dia, dia juga tidak bisa memutuskan.",
        dialogueSpeakerText = "我们参加了为期三天的培训",
        dialogueSpeakerPinyin = "Wǒmen cānjiā le wéiqī sān tiān de péixùn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:tā", "做:zuò", "了:le", "别:Bié", "为难:wéinán", "了:liǎo", "主:zhǔ", "不:bù", "他:tā", "也:yě"),
        correctAnswer = "别,为难,他,了,他,也,做,不,了,主",
        audioToSpeak = "别为难他了他也做不了主"
    ),
    Exercise(
        id = "u192_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们参加了为期三天的培训",
        targetPinyin = "Wǒmen cānjiā le wéiqī sān tiān de péixùn",
        targetTranslation = "Kami mengikuti pelatihan selama tiga hari.",
        dialogueSpeakerText = "别为难他了他也做不了主",
        dialogueSpeakerPinyin = "Bié wéinán tā le tā yě zuò bù liǎo zhǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("培训:péixùn", "参加:cānjiā", "了:le", "三:sān", "的:de", "为期:wéiqī", "我们:Wǒmen", "天:tiān"),
        correctAnswer = "我们,参加,了,为期,三,天,的,培训",
        audioToSpeak = "我们参加了为期三天的培训"
    ),
    Exercise(
        id = "u192_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别为难他了他也做不了主",
        targetPinyin = "Bié wéinán tā le tā yě zuò bù liǎo zhǔ",
        targetTranslation = "Jangan mempersulit dia, dia juga tidak bisa memutuskan.",
        sentenceWithBlank = "____ 为难 他 了 他 也 做 不 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "主:zhǔ", "他:tā", "做:zuò"),
        correctAnswer = "别,主",
        audioToSpeak = "别为难他了他也做不了主"
    ),
    Exercise(
        id = "u192_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们参加了为期三天的培训",
        targetPinyin = "Wǒmen cānjiā le wéiqī sān tiān de péixùn",
        targetTranslation = "Kami mengikuti pelatihan selama tiga hari.",
        sentenceWithBlank = "____ 参加 了 为期 三 天 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "培训:péixùn", "参加:cānjiā", "了:le"),
        correctAnswer = "我们,培训",
        audioToSpeak = "我们参加了为期三天的培训"
    ),
    Exercise(
        id = "u192_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为难",
        targetPinyin = "wéinán",
        targetTranslation = "serba salah / mempersulit",
        correctAnswer = "serba salah / mempersulit",
        audioToSpeak = "为难",
        pictureOptions = listOf(
            PictureOption("u192_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u192_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u192_s6_p1_opt1_1", "serba salah / mempersulit", "", R.drawable.art_log_question, true),
            PictureOption("u192_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u192_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为期",
        targetPinyin = "wéiqī",
        targetTranslation = "berlangsung selama",
        correctAnswer = "berlangsung selama",
        audioToSpeak = "为期",
        pictureOptions = listOf(
            PictureOption("u192_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u192_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u192_s6_p1_opt2_1", "berlangsung selama", "", R.drawable.art_calendar_clock, true),
            PictureOption("u192_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u192_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养老院",
        targetPinyin = "yǎnglǎoyuàn",
        targetTranslation = "panti jompo",
        correctAnswer = "panti jompo",
        audioToSpeak = "养老院",
        pictureOptions = listOf(
            PictureOption("u192_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u192_s6_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u192_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u192_s6_p1_q3_pc1_opt1", "panti jompo", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u192_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s6_p1_m3_1", "为难", "wéinán", "serba salah / mempersulit"),
            MatchPairItem("u192_s6_p1_m3_2", "为期", "wéiqī", "berlangsung selama"),
            MatchPairItem("u192_s6_p1_m3_3", "养老院", "yǎnglǎoyuàn", "panti jompo")
        )
    ),

    Exercise(
        id = "u192_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serba salah / mempersulit",
        sentenceWithBlank = "为难 (________)",
        targetHanzi = "为难",
        targetPinyin = "wéinán",
        correctAnswer = "weinan",
        keyboardKeys = listOf("w", "e", "i", "n", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "为难"
    ),

    Exercise(
        id = "u192_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlangsung selama",
        sentenceWithBlank = "为期 (________)",
        targetHanzi = "为期",
        targetPinyin = "wéiqī",
        correctAnswer = "weiqi",
        keyboardKeys = listOf("w", "e", "i", "q", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "为期"
    ),

    Exercise(
        id = "u192_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 为难 他 了 他 也 做 不 了 主",
        targetPinyin = "Bié wéinán tā le tā yě zuò bù liǎo zhǔ",
        targetTranslation = "Jangan mempersulit dia, dia juga tidak bisa memutuskan.",
        correctAnswer = "Jangan mempersulit dia, dia juga tidak bisa memutuskan.",
        audioToSpeak = "别为难他了他也做不了主",
        options = listOf(
            "Jangan mempersulit dia, dia juga tidak bisa memutuskan.",
            "Kebakaran ini disebabkan oleh faktor manusia.",
            "Di dunia ini tidak ada makan siang gratis.",
            "Di sini ada sumber air panas alami berpemandangan indah."
        )
    ),

    Exercise(
        id = "u192_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 参加 了 为期 三 天 的 培训",
        targetPinyin = "Wǒmen cānjiā le wéiqī sān tiān de péixùn",
        targetTranslation = "Kami mengikuti pelatihan selama tiga hari.",
        correctAnswer = "Kami mengikuti pelatihan selama tiga hari.",
        illustrationRes = 0,
        audioToSpeak = "我们参加了为期三天的培训",
        options = listOf(
            "Kami mengikuti pelatihan selama tiga hari.",
            "Jangan mempersulit dia, dia juga tidak bisa memutuskan.",
            "Akhir pekan para relawan pergi ke panti jompo menjenguk lansia.",
            "Permintaan ini membuatku merasa serba salah."
        )
    ),

    Exercise(
        id = "u192_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan mempersulit dia, dia juga tidak bisa memutuskan.",
        targetHanzi = "别 为难 他 了 他 也 做 不 了 主",
        targetPinyin = "Bié wéinán tā le tā yě zuò bù liǎo zhǔ",
        wordChips = listOf("他:tā", "做:zuò", "了:le", "别:Bié", "为难:wéinán", "了:liǎo", "主:zhǔ", "不:bù", "他:tā", "也:yě"),
        correctAnswer = "别,为难,他,了,他,也,做,不,了,主",
        illustrationRes = 0,
        audioToSpeak = "别为难他了他也做不了主"
    ),

    Exercise(
        id = "u192_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mengikuti pelatihan selama tiga hari.",
        targetHanzi = "我们 参加 了 为期 三 天 的 培训",
        targetPinyin = "Wǒmen cānjiā le wéiqī sān tiān de péixùn",
        wordChips = listOf("培训:péixùn", "参加:cānjiā", "了:le", "三:sān", "的:de", "为期:wéiqī", "我们:Wǒmen", "天:tiān"),
        correctAnswer = "我们,参加,了,为期,三,天,的,培训",
        audioToSpeak = "我们参加了为期三天的培训"
    )
)

val bab192Stage6Part2Exercises = listOf(
    Exercise(
        id = "u192_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为期",
        targetPinyin = "wéiqī",
        targetTranslation = "berlangsung selama",
        correctAnswer = "berlangsung selama",
        audioToSpeak = "为期",
        pictureOptions = listOf(
            PictureOption("u192_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u192_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u192_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u192_s6_p2_opt1_1", "berlangsung selama", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u192_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养老院",
        targetPinyin = "yǎnglǎoyuàn",
        targetTranslation = "panti jompo",
        correctAnswer = "panti jompo",
        audioToSpeak = "养老院",
        pictureOptions = listOf(
            PictureOption("u192_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u192_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u192_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u192_s6_p2_opt2_1", "panti jompo", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u192_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为难",
        targetPinyin = "wéinán",
        targetTranslation = "serba salah / mempersulit",
        correctAnswer = "serba salah / mempersulit",
        audioToSpeak = "为难",
        pictureOptions = listOf(
            PictureOption("u192_s6_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u192_s6_p2_q3_pc1_opt4", "serba salah / mempersulit", "", R.drawable.art_log_question, true),
            PictureOption("u192_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u192_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u192_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s6_p2_m3_1", "为难", "wéinán", "serba salah / mempersulit"),
            MatchPairItem("u192_s6_p2_m3_2", "为期", "wéiqī", "berlangsung selama"),
            MatchPairItem("u192_s6_p2_m3_3", "养老院", "yǎnglǎoyuàn", "panti jompo")
        )
    ),

    Exercise(
        id = "u192_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlangsung selama",
        sentenceWithBlank = "为期 (________)",
        targetHanzi = "为期",
        targetPinyin = "wéiqī",
        correctAnswer = "weiqi",
        keyboardKeys = listOf("w", "e", "i", "q", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "为期"
    ),

    Exercise(
        id = "u192_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panti jompo",
        sentenceWithBlank = "养老院 (________)",
        targetHanzi = "养老院",
        targetPinyin = "yǎnglǎoyuàn",
        correctAnswer = "yanglaoyuan",
        keyboardKeys = listOf("y", "a", "n", "g", "l", "o", "u", "e", "i", "h", "s", "t"),
        audioToSpeak = "养老院"
    ),

    Exercise(
        id = "u192_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 志愿者 们 去 养老院 看望 老人",
        targetPinyin = "Zhōumò zhìyuànzhě men qù yǎnglǎoyuàn kànwàng lǎorén",
        targetTranslation = "Akhir pekan para relawan pergi ke panti jompo menjenguk lansia.",
        correctAnswer = "Akhir pekan para relawan pergi ke panti jompo menjenguk lansia.",
        audioToSpeak = "周末志愿者们去养老院看望老人",
        options = listOf(
            "Akhir pekan para relawan pergi ke panti jompo menjenguk lansia.",
            "Di dunia ini tidak ada makan siang gratis.",
            "Di sini ada sumber air panas alami berpemandangan indah.",
            "Kondisi iklim tahun ini relatif sejuk."
        )
    ),

    Exercise(
        id = "u192_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 请求 让 我 感到 很 为难",
        targetPinyin = "Zhège qǐngqiú ràng wǒ gǎndào hěn wéinán",
        targetTranslation = "Permintaan ini membuatku merasa serba salah.",
        correctAnswer = "Permintaan ini membuatku merasa serba salah.",
        illustrationRes = 0,
        audioToSpeak = "这个请求让我感到很为难",
        options = listOf(
            "Permintaan ini membuatku merasa serba salah.",
            "Kami mengikuti pelatihan selama tiga hari.",
            "Akhir pekan para relawan pergi ke panti jompo menjenguk lansia.",
            "Apel di kulkas disimpan terlalu lama jadi busuk."
        )
    ),

    Exercise(
        id = "u192_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan para relawan pergi ke panti jompo menjenguk lansia.",
        targetHanzi = "周末 志愿者 们 去 养老院 看望 老人",
        targetPinyin = "Zhōumò zhìyuànzhě men qù yǎnglǎoyuàn kànwàng lǎorén",
        wordChips = listOf("们:men", "志愿者:zhìyuànzhě", "看望:kànwàng", "老人:lǎorén", "去:qù", "养老院:yǎnglǎoyuàn", "周末:Zhōumò"),
        correctAnswer = "周末,志愿者,们,去,养老院,看望,老人",
        illustrationRes = 0,
        audioToSpeak = "周末志愿者们去养老院看望老人"
    ),

    Exercise(
        id = "u192_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permintaan ini membuatku merasa serba salah.",
        targetHanzi = "这个 请求 让 我 感到 很 为难",
        targetPinyin = "Zhège qǐngqiú ràng wǒ gǎndào hěn wéinán",
        wordChips = listOf("我:wǒ", "这个:Zhège", "请求:qǐngqiú", "感到:gǎndào", "为难:wéinán", "很:hěn", "让:ràng"),
        correctAnswer = "这个,请求,让,我,感到,很,为难",
        audioToSpeak = "这个请求让我感到很为难"
    )
)
