package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab44Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (米 -> beras)
    Exercise(
        id = "u44_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "米",
        targetPinyin = "mǐ",
        targetTranslation = "beras",
        correctAnswer = "beras",
        audioToSpeak = "米",
        pictureOptions = listOf(
            PictureOption("u44_s4_p1_opt1", "beras", "", R.drawable.ic_food_rice, true),
            PictureOption("u44_s4_p1_opt2", "supermarket", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s4_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Akhir pekan saya berencana ke supermarket belanja.)
    Exercise(
        id = "u44_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya berencana ke supermarket membeli barang.",
        targetHanzi = "周末 我 打算 去 超市 购买 东西 。",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù chāoshì gòumǎi dōngxi .",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "打算:dǎsuàn", "去:qù", "超市:chāoshì", "购买:gòumǎi", "东西:dōngxi", "。:."),
        correctAnswer = "周末,我,打算,去,超市,购买,东西,。",
        audioToSpeak = "周末我打算去市中心的商业步行街选购衣服。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rencana & Beras)
    Exercise(
        id = "u44_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p1_m1", "打算", "dǎsuàn", "berencana / niat"),
            MatchPairItem("u44_s4_p1_m2", "米", "mǐ", "beras / nasi"),
            MatchPairItem("u44_s4_p1_m3", "面食", "miànshí", "olahan tepung"),
            MatchPairItem("u44_s4_p1_m4", "优质", "yōuzhì", "bermutu unggul")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berencana -> dǎsuàn)
    Exercise(
        id = "u44_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berencana",
        sentenceWithBlank = "打算 (________)",
        targetHanzi = "打算",
        targetPinyin = "dǎsuàn",
        correctAnswer = "dasuan",
        keyboardKeys = listOf("d", "a", "s", "u", "n", "e", "i", "o", "b", "g", "h", "j"),
        audioToSpeak = "打算"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang utara suka olahan mie, orang selatan suka beras.",
        targetHanzi = "北方人 喜 面食 ， 南方人 偏爱 大米 。",
        targetPinyin = "Běifāngrén xǐ miànshí , nánfāngrén piān'ài dàmǐ .",
        wordChips = listOf("北方人:Běifāngrén", "喜:xǐ", "面食:miànshí", "，:,", "南方人:nánfāngrén", "偏爱:piān'ài", "大米:dàmǐ", "。:."),
        correctAnswer = "北方人,喜,面食,，,南方人,偏爱,大米,。",
        illustrationRes = 0,
        audioToSpeak = "北方人喜欢吃面食，而南方人更偏爱吃优质大米。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 买 了 一 袋 优质 大米 。",
        targetPinyin = "Māma mǎi le yí dài yōuzhì dàmǐ .",
        targetTranslation = "Ibu membeli sekantong beras berkualitas unggul.",
        correctAnswer = "Māma mǎi le yí dài yōuzhì dàmǐ .\n妈妈 买 了 一 袋 优质 大米 。",
        options = listOf(
            "Māma mǎi le yí dài yōuzhì dàmǐ .\n妈妈 买 了 一 袋 优质 大米 。",
            "Bàba mǎi le yí dài tiánměi píngguǒ .\n爸爸 买 了 一 袋 甜美 苹果 。",
            "Jiějie mǎi le yí dài xīnxiān shūcài .\n姐姐 买 了 一 袋 新鲜 蔬菜 。"
        ),
        audioToSpeak = "妈妈买了一袋优质大米。"
    ),

    // 7. Soal 7: Pilihan Gambar (打算 -> berencana)
    Exercise(
        id = "u44_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打算",
        targetPinyin = "dǎsuàn",
        targetTranslation = "berencana",
        correctAnswer = "berencana",
        audioToSpeak = "打算",
        pictureOptions = listOf(
            PictureOption("u44_s4_p1_opt7_1", "berencana", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u44_s4_p1_opt7_2", "beras", "", R.drawable.ic_food_rice, false),
            PictureOption("u44_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s4_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (beras -> mǐ)
    Exercise(
        id = "u44_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beras / nasi",
        sentenceWithBlank = "米 (________)",
        targetHanzi = "米",
        targetPinyin = "mǐ",
        correctAnswer = "mi",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "米"
    ),

    // 9. Soal 9: Susun Kalimat (Liburan ini kamu berencana wisata ke mana?)
    Exercise(
        id = "u44_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Liburan musim panas ini kamu berencana wisata ke mana?",
        targetHanzi = "这个 暑假 你 打算 去 哪里 旅游 ？",
        targetPinyin = "Zhège shǔjià nǐ dǎsuàn qù nǎlǐ lǚyóu ?",
        wordChips = listOf("这个:Zhège", "暑假:shǔjià", "你:nǐ", "打算:dǎsuàn", "去:qù", "哪里:nǎlǐ", "旅游:lǚyóu", "？:?"),
        correctAnswer = "这个,暑假,你,打算,去,哪里,旅游,？",
        audioToSpeak = "这个暑假你打算去哪里旅游？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rencana & Beras)
    Exercise(
        id = "u44_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p1_m10_1", "打算", "dǎsuàn", "berencana"),
            MatchPairItem("u44_s4_p1_m10_2", "米", "mǐ", "beras"),
            MatchPairItem("u44_s4_p1_m3", "大米", "dàmǐ", "beras putih"),
            MatchPairItem("u44_s4_p1_m4", "暑假", "shǔjià", "libur musim panas")
        )
    )
)

val bab44Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (西瓜 -> semangka)
    Exercise(
        id = "u44_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西瓜",
        targetPinyin = "xīguā",
        targetTranslation = "semangka",
        correctAnswer = "semangka",
        audioToSpeak = "西瓜",
        pictureOptions = listOf(
            PictureOption("u44_s4_p2_opt1", "semangka", "", R.drawable.ic_food_fruits, true),
            PictureOption("u44_s4_p2_opt2", "pisang", "", R.drawable.ic_food_apple, false),
            PictureOption("u44_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Hari panas makan semangka dingin sangat segar.)
    Exercise(
        id = "u44_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas terik makan semangka dingin sangat segar.",
        targetHanzi = "炎热 夏天 吃 冰镇 西瓜 特别 解渴 。",
        targetPinyin = "Yánrè xiàtiān chī bīngzhèn xīguā tèbié jiěkě .",
        wordChips = listOf("炎热:Yánrè", "夏天:xiàtiān", "吃:chī", "冰镇:bīngzhèn", "西瓜:xīguā", "特别:tèbié", "解渴:jiěkě", "。:."),
        correctAnswer = "炎热,夏天,吃,冰镇,西瓜,特别,解渴,。",
        audioToSpeak = "炎热的夏日里，切开一个冰镇西瓜格外解渴。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Semangka & Pisang)
    Exercise(
        id = "u44_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p2_m1", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u44_s4_p2_m2", "香蕉", "xiāngjiāo", "pisang"),
            MatchPairItem("u44_s4_p2_m3", "盘子", "pánzi", "piring"),
            MatchPairItem("u44_s4_p2_m4", "金黄", "jīnhuáng", "keemasan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (semangka -> xīguā)
    Exercise(
        id = "u44_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semangka",
        sentenceWithBlank = "西瓜 (________)",
        targetHanzi = "西瓜",
        targetPinyin = "xīguā",
        correctAnswer = "xigua",
        keyboardKeys = listOf("x", "i", "g", "u", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "西瓜"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di piring tertata beberapa buah pisang manis.",
        targetHanzi = "盘子 里 摆 着 几个 甜 香蕉 。",
        targetPinyin = "Pánzi lǐ bǎi zhe jǐge tián xiāngjiāo .",
        wordChips = listOf("盘子:Pánzi", "里:lǐ", "摆:bǎi", "着:zhe", "几个:jǐge", "甜:tián", "香蕉:xiāngjiāo", "。:."),
        correctAnswer = "盘子,里,摆,着,几个,甜,香蕉,。",
        illustrationRes = 0,
        audioToSpeak = "桌上的盘子里摆放着几个金黄成熟的甜香蕉。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 西瓜 又 大 又 甜 很 好吃 。",
        targetPinyin = "Zhège xīguā yòu dà yòu tián hěn hǎochī .",
        targetTranslation = "Semangka ini besar dan manis sangat enak.",
        correctAnswer = "Zhège xīguā yòu dà yòu tián hěn hǎochī .\n这个 西瓜 又 大 又 甜 很 好吃 。",
        options = listOf(
            "Zhège xīguā yòu dà yòu tián hěn hǎochī .\n这个 西瓜 又 大 又 甜 很 好吃 。",
            "Nàge bōluó yòu xiāng yòu tián hěn kěkǒu .\n那个 菠萝 又 香 又 甜 很 可口 。",
            "Zhèbǎ xiāngjiāo yòu ruǎn yòu nuò hěn hǎojiáo .\n这把 香蕉 又 软 又 糯 很 好嚼 。"
        ),
        audioToSpeak = "这个西瓜又大又甜很好吃。"
    ),

    // 7. Soal 7: Pilihan Gambar (香蕉 -> pisang)
    Exercise(
        id = "u44_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香蕉",
        targetPinyin = "xiāngjiāo",
        targetTranslation = "pisang",
        correctAnswer = "pisang",
        audioToSpeak = "香蕉",
        pictureOptions = listOf(
            PictureOption("u44_s4_p2_opt7_1", "pisang", "", R.drawable.ic_food_fruits, true),
            PictureOption("u44_s4_p2_opt7_2", "semangka", "", R.drawable.ic_food_apple, false),
            PictureOption("u44_s4_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pisang -> xiāngjiāo)
    Exercise(
        id = "u44_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pisang",
        sentenceWithBlank = "香蕉 (________)",
        targetHanzi = "香蕉",
        targetPinyin = "xiāngjiāo",
        correctAnswer = "xiangjiao",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "j", "o", "e", "u", "b", "d", "h"),
        audioToSpeak = "香蕉"
    ),

    // 9. Soal 9: Susun Kalimat (Monyet di kebun binatang suka makan pisang.)
    Exercise(
        id = "u44_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Monyet di kebun binatang sangat gemar makan pisang.",
        targetHanzi = "动物园 的 猴子 极 喜欢 吃 香蕉 。",
        targetPinyin = "Dòngwùyuán de hóuzi jí xǐhuan chī xiāngjiāo .",
        wordChips = listOf("动物园:Dòngwùyuán", "的:de", "猴子:hóuzi", "极:jí", "喜欢:xǐhuan", "吃:chī", "香蕉:xiāngjiāo", "。:."),
        correctAnswer = "动物园,的,猴子,极,喜欢,吃,香蕉,。",
        audioToSpeak = "动物园的猴子极喜欢吃香蕉。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Semangka & Pisang)
    Exercise(
        id = "u44_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p2_m10_1", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u44_s4_p2_m10_2", "香蕉", "xiāngjiāo", "pisang"),
            MatchPairItem("u44_s4_p2_m3", "解渴", "jiěkě", "pelepas dahaga"),
            MatchPairItem("u44_s4_p2_m4", "猴子", "hóuzi", "monyet / kera")
        )
    )
)
