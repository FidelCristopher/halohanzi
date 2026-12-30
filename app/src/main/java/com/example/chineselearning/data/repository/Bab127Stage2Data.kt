package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab127Stage2Part1Exercises = listOf(
    Exercise(
        id = "u127_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她笑着挥手。",
        targetPinyin = "Tā xiàozhe huī shǒu.",
        targetTranslation = "Dia melambaikan tangan sambil tersenyum.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("手。:shǒu.", "她:Tā", "笑着:xiàozhe", "挥:huī"),
        correctAnswer = "她,笑着,挥,手。",
        audioToSpeak = "她笑着挥手。"
    ),
    Exercise(
        id = "u127_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别碰这杯热水。",
        targetPinyin = "Bié pèng zhèbēi rèshuǐ.",
        targetTranslation = "Jangan sentuh segelas air panas ini.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("碰:pèng", "别:Bié", "这杯:zhèbēi", "热水。:rèshuǐ."),
        correctAnswer = "别,碰,这杯,热水。",
        audioToSpeak = "别碰这杯热水。"
    ),
    Exercise(
        id = "u127_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她笑着挥手。",
        targetPinyin = "Tā xiàozhe huī shǒu.",
        targetTranslation = "Dia melambaikan tangan sambil tersenyum.",
        sentenceWithBlank = "____ 笑着 挥 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "手。:shǒu.", "笑着:xiàozhe", "挥:huī"),
        correctAnswer = "她,手。",
        audioToSpeak = "她笑着挥手。"
    ),
    Exercise(
        id = "u127_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别碰这杯热水。",
        targetPinyin = "Bié pèng zhèbēi rèshuǐ.",
        targetTranslation = "Jangan sentuh segelas air panas ini.",
        sentenceWithBlank = "____ 碰 这杯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "热水。:rèshuǐ.", "碰:pèng", "这杯:zhèbēi"),
        correctAnswer = "别,热水。",
        audioToSpeak = "别碰这杯热水。"
    ),
    Exercise(
        id = "u127_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挥",
        targetPinyin = "huī",
        targetTranslation = "melambai",
        correctAnswer = "melambai",
        audioToSpeak = "挥",
        pictureOptions = listOf(
            PictureOption("u127_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u127_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u127_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u127_s2_p1_opt1_1", "melambai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u127_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摸",
        targetPinyin = "mō",
        targetTranslation = "menyentuh, meraba",
        correctAnswer = "menyentuh, meraba",
        audioToSpeak = "摸",
        pictureOptions = listOf(
            PictureOption("u127_s2_p1_opt2_1", "menyentuh, meraba", "", R.drawable.art_edu_school, true),
            PictureOption("u127_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u127_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u127_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u127_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碰",
        targetPinyin = "pèng",
        targetTranslation = "menabrak, menyentuh",
        correctAnswer = "menabrak, menyentuh",
        audioToSpeak = "碰",
        pictureOptions = listOf(
            PictureOption("u127_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u127_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u127_s2_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u127_s2_p1_q3_pc1_opt3", "menabrak, menyentuh", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u127_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s2_p1_m3_1", "挥", "huī", "melambai"),
            MatchPairItem("u127_s2_p1_m3_2", "摸", "mō", "menyentuh, meraba"),
            MatchPairItem("u127_s2_p1_m3_3", "碰", "pèng", "menabrak, menyentuh")
        )
    ),

    Exercise(
        id = "u127_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melambai",
        sentenceWithBlank = "挥 (________)",
        targetHanzi = "挥",
        targetPinyin = "huī",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "挥"
    ),

    Exercise(
        id = "u127_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyentuh, meraba",
        sentenceWithBlank = "摸 (________)",
        targetHanzi = "摸",
        targetPinyin = "mō",
        correctAnswer = "mo",
        keyboardKeys = listOf("m", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "摸"
    ),

    Exercise(
        id = "u127_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 笑着 挥 手。",
        targetPinyin = "Tā xiàozhe huī shǒu.",
        targetTranslation = "Dia melambaikan tangan sambil tersenyum.",
        correctAnswer = "Dia melambaikan tangan sambil tersenyum.",
        audioToSpeak = "她笑着挥手。",
        options = listOf(
            "Dia melambaikan tangan sambil tersenyum.",
            "Anak kecil suka mengelus bulu kucing kecil.",
            "Saya tadi tidak sengaja menabrak meja.",
            "Polisi menangkap pencuri itu."
        )
    ),

    Exercise(
        id = "u127_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 碰 这杯 热水。",
        targetPinyin = "Bié pèng zhèbēi rèshuǐ.",
        targetTranslation = "Jangan sentuh segelas air panas ini.",
        correctAnswer = "Jangan sentuh segelas air panas ini.",
        illustrationRes = 0,
        audioToSpeak = "别碰这杯热水。",
        options = listOf(
            "Jangan sentuh segelas air panas ini.",
            "Di sini tidak boleh merokok.",
            "Dua anak sedang berebut satu mainan.",
            "Saya menyempatkan waktu untuk menjenguk kakek."
        )
    ),

    Exercise(
        id = "u127_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia melambaikan tangan sambil tersenyum.",
        targetHanzi = "她 笑着 挥 手。",
        targetPinyin = "Tā xiàozhe huī shǒu.",
        wordChips = listOf("手。:shǒu.", "她:Tā", "笑着:xiàozhe", "挥:huī"),
        correctAnswer = "她,笑着,挥,手。",
        illustrationRes = 0,
        audioToSpeak = "她笑着挥手。"
    ),

    Exercise(
        id = "u127_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan sentuh segelas air panas ini.",
        targetHanzi = "别 碰 这杯 热水。",
        targetPinyin = "Bié pèng zhèbēi rèshuǐ.",
        wordChips = listOf("碰:pèng", "别:Bié", "这杯:zhèbēi", "热水。:rèshuǐ."),
        correctAnswer = "别,碰,这杯,热水。",
        audioToSpeak = "别碰这杯热水。"
    )
)

val bab127Stage2Part2Exercises = listOf(
    Exercise(
        id = "u127_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摸",
        targetPinyin = "mō",
        targetTranslation = "menyentuh, meraba",
        correctAnswer = "menyentuh, meraba",
        audioToSpeak = "摸",
        pictureOptions = listOf(
            PictureOption("u127_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u127_s2_p2_opt1_1", "menyentuh, meraba", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u127_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u127_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u127_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碰",
        targetPinyin = "pèng",
        targetTranslation = "menabrak, menyentuh",
        correctAnswer = "menabrak, menyentuh",
        audioToSpeak = "碰",
        pictureOptions = listOf(
            PictureOption("u127_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u127_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u127_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u127_s2_p2_opt2_1", "menabrak, menyentuh", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u127_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挥",
        targetPinyin = "huī",
        targetTranslation = "melambai",
        correctAnswer = "melambai",
        audioToSpeak = "挥",
        pictureOptions = listOf(
            PictureOption("u127_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u127_s2_p2_q3_pc1_opt2", "melambai", "", R.drawable.art_digi_internet, true),
            PictureOption("u127_s2_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u127_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u127_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s2_p2_m3_1", "挥", "huī", "melambai"),
            MatchPairItem("u127_s2_p2_m3_2", "摸", "mō", "menyentuh, meraba"),
            MatchPairItem("u127_s2_p2_m3_3", "碰", "pèng", "menabrak, menyentuh")
        )
    ),

    Exercise(
        id = "u127_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyentuh, meraba",
        sentenceWithBlank = "摸 (________)",
        targetHanzi = "摸",
        targetPinyin = "mō",
        correctAnswer = "mo",
        keyboardKeys = listOf("m", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "摸"
    ),

    Exercise(
        id = "u127_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menabrak, menyentuh",
        sentenceWithBlank = "碰 (________)",
        targetHanzi = "碰",
        targetPinyin = "pèng",
        correctAnswer = "peng",
        keyboardKeys = listOf("p", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "碰"
    ),

    Exercise(
        id = "u127_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小孩 喜欢 摸 小猫 的 毛。",
        targetPinyin = "Xiǎohái xǐhuan mō xiǎomāo de máo.",
        targetTranslation = "Anak kecil suka mengelus bulu kucing kecil.",
        correctAnswer = "Anak kecil suka mengelus bulu kucing kecil.",
        audioToSpeak = "小孩喜欢摸小猫的毛。",
        options = listOf(
            "Anak kecil suka mengelus bulu kucing kecil.",
            "Saya tadi tidak sengaja menabrak meja.",
            "Polisi menangkap pencuri itu.",
            "Di sini tidak boleh merokok."
        )
    ),

    Exercise(
        id = "u127_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 刚才 不小心 碰 到了 桌子。",
        targetPinyin = "Wǒ gāngcái bùxiǎoxīn pèng dàole zhuōzi.",
        targetTranslation = "Saya tadi tidak sengaja menabrak meja.",
        correctAnswer = "Saya tadi tidak sengaja menabrak meja.",
        illustrationRes = 0,
        audioToSpeak = "我刚才不小心碰到了桌子。",
        options = listOf(
            "Saya tadi tidak sengaja menabrak meja.",
            "Dua anak sedang berebut satu mainan.",
            "Saya menyempatkan waktu untuk menjenguk kakek.",
            "Jalan licin, jangan sampai jatuh."
        )
    ),

    Exercise(
        id = "u127_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kecil suka mengelus bulu kucing kecil.",
        targetHanzi = "小孩 喜欢 摸 小猫 的 毛。",
        targetPinyin = "Xiǎohái xǐhuan mō xiǎomāo de máo.",
        wordChips = listOf("小孩:Xiǎohái", "小猫:xiǎomāo", "毛。:máo.", "摸:mō", "喜欢:xǐhuan", "的:de"),
        correctAnswer = "小孩,喜欢,摸,小猫,的,毛。",
        illustrationRes = 0,
        audioToSpeak = "小孩喜欢摸小猫的毛。"
    ),

    Exercise(
        id = "u127_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tadi tidak sengaja menabrak meja.",
        targetHanzi = "我 刚才 不小心 碰 到了 桌子。",
        targetPinyin = "Wǒ gāngcái bùxiǎoxīn pèng dàole zhuōzi.",
        wordChips = listOf("到了:dàole", "刚才:gāngcái", "我:Wǒ", "碰:pèng", "不小心:bùxiǎoxīn", "桌子。:zhuōzi."),
        correctAnswer = "我,刚才,不小心,碰,到了,桌子。",
        audioToSpeak = "我刚才不小心碰到了桌子。"
    )
)
