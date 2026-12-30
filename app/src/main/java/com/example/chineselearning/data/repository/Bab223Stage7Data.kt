package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab223Stage7Part1Exercises = listOf(
    Exercise(
        id = "u223_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "动物园里的雄狮子看起来非常威风",
        targetPinyin = "Dòngwùyuán lǐ de xióng shīzi kànqǐlái fēicháng wēifēng",
        targetTranslation = "Singa jantan di kebun binatang tampak sangat gagah.",
        dialogueSpeakerText = "端午节我最喜欢吃奶奶包的蛋黄粽子",
        dialogueSpeakerPinyin = "Duānwǔjié wǒ zuì xǐhuan chī nǎinai bāo de dànhuáng zòngzi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("动物园:Dòngwùyuán", "看起来:kànqǐlái", "里:lǐ", "非常:fēicháng", "的:de", "雄:xióng", "狮子:shīzi", "威风:wēifēng"),
        correctAnswer = "动物园,里,的,雄,狮子,看起来,非常,威风",
        audioToSpeak = "动物园里的雄狮子看起来非常威风"
    ),
    Exercise(
        id = "u223_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "端午节我最喜欢吃奶奶包的蛋黄粽子",
        targetPinyin = "Duānwǔjié wǒ zuì xǐhuan chī nǎinai bāo de dànhuáng zòngzi",
        targetTranslation = "Festival Perahu Naga saya paling suka makan bakcang kuning telur buatan nenek.",
        dialogueSpeakerText = "动物园里的雄狮子看起来非常威风",
        dialogueSpeakerPinyin = "Dòngwùyuán lǐ de xióng shīzi kànqǐlái fēicháng wēifēng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("包:bāo", "粽子:zòngzi", "的:de", "最:zuì", "奶奶:nǎinai", "我:wǒ", "蛋黄:dànhuáng", "吃:chī", "喜欢:xǐhuan", "端午节:Duānwǔjié"),
        correctAnswer = "端午节,我,最,喜欢,吃,奶奶,包,的,蛋黄,粽子",
        audioToSpeak = "端午节我最喜欢吃奶奶包的蛋黄粽子"
    ),
    Exercise(
        id = "u223_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "动物园里的雄狮子看起来非常威风",
        targetPinyin = "Dòngwùyuán lǐ de xióng shīzi kànqǐlái fēicháng wēifēng",
        targetTranslation = "Singa jantan di kebun binatang tampak sangat gagah.",
        sentenceWithBlank = "____ 里 的 雄 狮子 看起来 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("动物园:Dòngwùyuán", "威风:wēifēng", "看起来:kànqǐlái", "里:lǐ"),
        correctAnswer = "动物园,威风",
        audioToSpeak = "动物园里的雄狮子看起来非常威风"
    ),
    Exercise(
        id = "u223_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "端午节我最喜欢吃奶奶包的蛋黄粽子",
        targetPinyin = "Duānwǔjié wǒ zuì xǐhuan chī nǎinai bāo de dànhuáng zòngzi",
        targetTranslation = "Festival Perahu Naga saya paling suka makan bakcang kuning telur buatan nenek.",
        sentenceWithBlank = "____ 我 最 喜欢 吃 奶奶 包 的 蛋黄 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("端午节:Duānwǔjié", "粽子:zòngzi", "包:bāo", "的:de"),
        correctAnswer = "端午节,粽子",
        audioToSpeak = "端午节我最喜欢吃奶奶包的蛋黄粽子"
    ),
    Exercise(
        id = "u223_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "狮子",
        targetPinyin = "shīzi",
        targetTranslation = "singa",
        correctAnswer = "singa",
        audioToSpeak = "狮子",
        pictureOptions = listOf(
            PictureOption("u223_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u223_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u223_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u223_s7_p1_opt1_1", "singa", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u223_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粽子",
        targetPinyin = "zòngzi",
        targetTranslation = "bakcang (Zongzi)",
        correctAnswer = "bakcang (Zongzi)",
        audioToSpeak = "粽子",
        pictureOptions = listOf(
            PictureOption("u223_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u223_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u223_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u223_s7_p1_opt2_1", "bakcang (Zongzi)", "", R.drawable.art_food_rice, true)
        )
    ),

    Exercise(
        id = "u223_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s7_p1_m3_1", "狮子", "shīzi", "singa"),
            MatchPairItem("u223_s7_p1_m3_2", "粽子", "zòngzi", "bakcang (Zongzi)")
        )
    ),

    Exercise(
        id = "u223_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "singa",
        sentenceWithBlank = "狮子 (________)",
        targetHanzi = "狮子",
        targetPinyin = "shīzi",
        correctAnswer = "shizi",
        keyboardKeys = listOf("s", "h", "i", "z", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "狮子"
    ),

    Exercise(
        id = "u223_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakcang (Zongzi)",
        sentenceWithBlank = "粽子 (________)",
        targetHanzi = "粽子",
        targetPinyin = "zòngzi",
        correctAnswer = "zongzi",
        keyboardKeys = listOf("z", "o", "n", "g", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "粽子"
    ),

    Exercise(
        id = "u223_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "动物园 里 的 雄 狮子 看起来 非常 威风",
        targetPinyin = "Dòngwùyuán lǐ de xióng shīzi kànqǐlái fēicháng wēifēng",
        targetTranslation = "Singa jantan di kebun binatang tampak sangat gagah.",
        correctAnswer = "Singa jantan di kebun binatang tampak sangat gagah.",
        audioToSpeak = "动物园里的雄狮子看起来非常威风",
        options = listOf(
            "Singa jantan di kebun binatang tampak sangat gagah.",
            "Buku ini menginspirasi saya memikirkan ulang tujuan hidup.",
            "Sering mengerjakan soal logika membuat otak tetap gesit.",
            "Menjaga lingkungan umum mencerminkan kualitas budi warga."
        )
    ),

    Exercise(
        id = "u223_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "端午节 我 最 喜欢 吃 奶奶 包 的 蛋黄 粽子",
        targetPinyin = "Duānwǔjié wǒ zuì xǐhuan chī nǎinai bāo de dànhuáng zòngzi",
        targetTranslation = "Festival Perahu Naga saya paling suka makan bakcang kuning telur buatan nenek.",
        correctAnswer = "Festival Perahu Naga saya paling suka makan bakcang kuning telur buatan nenek.",
        illustrationRes = 0,
        audioToSpeak = "端午节我最喜欢吃奶奶包的蛋黄粽子",
        options = listOf(
            "Festival Perahu Naga saya paling suka makan bakcang kuning telur buatan nenek.",
            "Lengan sweter ini sedikit agak panjang.",
            "Singa jantan di kebun binatang tampak sangat gagah.",
            "Pertunjukan barongsai di bazar Imlek sangat meriah."
        )
    ),

    Exercise(
        id = "u223_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Singa jantan di kebun binatang tampak sangat gagah.",
        targetHanzi = "动物园 里 的 雄 狮子 看起来 非常 威风",
        targetPinyin = "Dòngwùyuán lǐ de xióng shīzi kànqǐlái fēicháng wēifēng",
        wordChips = listOf("动物园:Dòngwùyuán", "看起来:kànqǐlái", "里:lǐ", "非常:fēicháng", "的:de", "雄:xióng", "狮子:shīzi", "威风:wēifēng"),
        correctAnswer = "动物园,里,的,雄,狮子,看起来,非常,威风",
        illustrationRes = 0,
        audioToSpeak = "动物园里的雄狮子看起来非常威风"
    ),

    Exercise(
        id = "u223_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Festival Perahu Naga saya paling suka makan bakcang kuning telur buatan nenek.",
        targetHanzi = "端午节 我 最 喜欢 吃 奶奶 包 的 蛋黄 粽子",
        targetPinyin = "Duānwǔjié wǒ zuì xǐhuan chī nǎinai bāo de dànhuáng zòngzi",
        wordChips = listOf("包:bāo", "粽子:zòngzi", "的:de", "最:zuì", "奶奶:nǎinai", "我:wǒ", "蛋黄:dànhuáng", "吃:chī", "喜欢:xǐhuan", "端午节:Duānwǔjié"),
        correctAnswer = "端午节,我,最,喜欢,吃,奶奶,包,的,蛋黄,粽子",
        audioToSpeak = "端午节我最喜欢吃奶奶包的蛋黄粽子"
    )
)

val bab223Stage7Part2Exercises = listOf(
    Exercise(
        id = "u223_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粽子",
        targetPinyin = "zòngzi",
        targetTranslation = "bakcang (Zongzi)",
        correctAnswer = "bakcang (Zongzi)",
        audioToSpeak = "粽子",
        pictureOptions = listOf(
            PictureOption("u223_s7_p2_opt1_1", "bakcang (Zongzi)", "", R.drawable.art_food_rice, true),
            PictureOption("u223_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u223_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u223_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u223_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "狮子",
        targetPinyin = "shīzi",
        targetTranslation = "singa",
        correctAnswer = "singa",
        audioToSpeak = "狮子",
        pictureOptions = listOf(
            PictureOption("u223_s7_p2_q2_pc1_opt1", "singa", "", R.drawable.art_nature_bird, true),
            PictureOption("u223_s7_p2_q2_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u223_s7_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u223_s7_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u223_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s7_p2_m2_1", "狮子", "shīzi", "singa"),
            MatchPairItem("u223_s7_p2_m2_2", "粽子", "zòngzi", "bakcang (Zongzi)")
        )
    ),

    Exercise(
        id = "u223_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakcang (Zongzi)",
        sentenceWithBlank = "粽子 (________)",
        targetHanzi = "粽子",
        targetPinyin = "zòngzi",
        correctAnswer = "zongzi",
        keyboardKeys = listOf("z", "o", "n", "g", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "粽子"
    ),

    Exercise(
        id = "u223_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 庙会 上 的 舞 狮子 表演 特别 热闹",
        targetPinyin = "Chūnjié miàohuì shàng de wǔ shīzi biǎoyǎn tèbié rènao",
        targetTranslation = "Pertunjukan barongsai di bazar Imlek sangat meriah.",
        correctAnswer = "Pertunjukan barongsai di bazar Imlek sangat meriah.",
        audioToSpeak = "春节庙会上的舞狮子表演特别热闹",
        options = listOf(
            "Pertunjukan barongsai di bazar Imlek sangat meriah.",
            "Sering mengerjakan soal logika membuat otak tetap gesit.",
            "Menjaga lingkungan umum mencerminkan kualitas budi warga.",
            "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan."
        )
    ),

    Exercise(
        id = "u223_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 喜欢 吃 甜 粽子 还是 咸 粽子",
        targetPinyin = "Nǐ xǐhuan chī tián zòngzi háishi xián zòngzi",
        targetTranslation = "Kamu suka makan bakcang manis atau bakcang asin?",
        correctAnswer = "Kamu suka makan bakcang manis atau bakcang asin?",
        illustrationRes = 0,
        audioToSpeak = "你喜欢吃甜粽子还是咸粽子",
        options = listOf(
            "Kamu suka makan bakcang manis atau bakcang asin?",
            "Singa jantan di kebun binatang tampak sangat gagah.",
            "Festival Perahu Naga saya paling suka makan bakcang kuning telur buatan nenek.",
            "Pertunjukan barongsai di bazar Imlek sangat meriah."
        )
    ),

    Exercise(
        id = "u223_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertunjukan barongsai di bazar Imlek sangat meriah.",
        targetHanzi = "春节 庙会 上 的 舞 狮子 表演 特别 热闹",
        targetPinyin = "Chūnjié miàohuì shàng de wǔ shīzi biǎoyǎn tèbié rènao",
        wordChips = listOf("庙会:miàohuì", "春节:Chūnjié", "的:de", "表演:biǎoyǎn", "狮子:shīzi", "上:shàng", "特别:tèbié", "热闹:rènao", "舞:wǔ"),
        correctAnswer = "春节,庙会,上,的,舞,狮子,表演,特别,热闹",
        illustrationRes = 0,
        audioToSpeak = "春节庙会上的舞狮子表演特别热闹"
    ),

    Exercise(
        id = "u223_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu suka makan bakcang manis atau bakcang asin?",
        targetHanzi = "你 喜欢 吃 甜 粽子 还是 咸 粽子",
        targetPinyin = "Nǐ xǐhuan chī tián zòngzi háishi xián zòngzi",
        wordChips = listOf("你:Nǐ", "还是:háishi", "甜:tián", "吃:chī", "粽子:zòngzi", "粽子:zòngzi", "咸:xián", "喜欢:xǐhuan"),
        correctAnswer = "你,喜欢,吃,甜,粽子,还是,咸,粽子",
        audioToSpeak = "你喜欢吃甜粽子还是咸粽子"
    )
)
