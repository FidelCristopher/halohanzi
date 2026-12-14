package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab34Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (矿泉水 -> air mineral)
    Exercise(
        id = "u34_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矿泉水",
        targetPinyin = "kuàngquánshuǐ",
        targetTranslation = "air mineral",
        correctAnswer = "air mineral",
        audioToSpeak = "矿泉水",
        pictureOptions = listOf(
            PictureOption("u34_s5_p1_opt1", "air mineral", "", R.drawable.art_food_water, true),
            PictureOption("u34_s5_p1_opt2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u34_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u34_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sebelum mendaki bawa dua botol air mineral.)
    Exercise(
        id = "u34_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum mendaki di tas harus bawa dua botol air mineral.",
        targetHanzi = "登山 前 书包 里 一定 要 带 两 瓶 矿泉水 。",
        targetPinyin = "Dēngshān qián shūbāo lǐ yídìng yào dài liǎng píng kuàngquánshuǐ .",
        wordChips = listOf("登山:dēngshān", "前:qián", "书包:shūbāo", "里:lǐ", "一定:yídìng", "要:yào", "带:dài", "两:liǎng", "瓶:píng", "矿泉水:kuàngquánshuǐ", "。:."),
        correctAnswer = "登山,前,书包,里,一定,要,带,两,瓶,矿泉水,。",
        audioToSpeak = "登山前书包里一定要带两瓶矿泉水。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Air Mineral & Mi Instan)
    Exercise(
        id = "u34_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p1_m1", "矿泉水", "kuàngquánshuǐ", "air mineral"),
            MatchPairItem("u34_s5_p1_m2", "方便面", "fāngbiànmiàn", "mi instan"),
            MatchPairItem("u34_s5_p1_m3", "登山", "dēngshān", "mendaki gunung"),
            MatchPairItem("u34_s5_p1_m4", "加班", "jiābān", "lembur kerja")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (air mineral -> kuàngquánshuǐ)
    Exercise(
        id = "u34_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air mineral",
        sentenceWithBlank = "矿泉水 (________)",
        targetHanzi = "矿泉水",
        targetPinyin = "kuàngquánshuǐ",
        correctAnswer = "kuangquanshui",
        keyboardKeys = listOf("k", "u", "a", "n", "g", "q", "s", "h", "i", "e", "o", "b"),
        audioToSpeak = "矿泉水"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lembur terlalu malam dia sering makan mi instan di kantor.",
        targetHanzi = "加班 太 晚 的 时候 他 常 在 办公室 吃 方便面 。",
        targetPinyin = "Jiābān tài wǎn de shíhou tā cháng zài bàngōngshì chī fāngbiànmiàn .",
        wordChips = listOf("加班:jiābān", "太:tài", "晚:wǎn", "的:de", "时候:shíhou", "他:tā", "常:cháng", "在:zài", "办公室:bàngōngshì", "吃:chī", "方便面:fāngbiànmiàn", "。:."),
        correctAnswer = "加班,太,晚,的,时候,他,常,在,办公室,吃,方便面,。",
        illustrationRes = 0,
        audioToSpeak = "加班太晚的时候他常在办公室吃方便面。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 来 一 瓶 常温 的 矿泉水 。",
        targetPinyin = "Qǐng gěi wǒ lái yì píng chángwēn de kuàngquánshuǐ .",
        targetTranslation = "Tolong beri saya sebotol air mineral suhu normal.",
        correctAnswer = "Qǐng gěi wǒ lái yì píng chángwēn de kuàngquánshuǐ .\n请 给 我 来 一 瓶 常温 的 矿泉水 。",
        options = listOf(
            "Qǐng gěi wǒ lái yì píng chángwēn de kuàngquánshuǐ .\n请 给 我 来 一 瓶 常温 的 矿泉水 。",
            "Qǐng gěi tā lái yì wǎn rèténgténg de niúròumiàn .\n请 给 他 来 一 碗 热腾腾 的 牛肉面 。",
            "Qǐng gěi wǒ lái yì bēi bīngliáng de níngméngshuǐ .\n请 给 我 来 一 杯 冰凉 的 柠檬水 。"
        ),
        audioToSpeak = "请给我来一瓶常温的矿泉水。"
    ),

    // 7. Soal 7: Pilihan Gambar (方便面 -> mi instan)
    Exercise(
        id = "u34_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方便面",
        targetPinyin = "fāngbiànmiàn",
        targetTranslation = "mi instan",
        correctAnswer = "mi instan",
        audioToSpeak = "方便面",
        pictureOptions = listOf(
            PictureOption("u34_s5_p1_opt7_1", "mi instan", "", R.drawable.art_food_noodles, true),
            PictureOption("u34_s5_p1_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u34_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u34_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mi instan -> fāngbiànmiàn)
    Exercise(
        id = "u34_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mi instan",
        sentenceWithBlank = "方便面 (________)",
        targetHanzi = "方便面",
        targetPinyin = "fāngbiànmiàn",
        correctAnswer = "fangbianmian",
        keyboardKeys = listOf("f", "a", "n", "g", "b", "i", "m", "e", "o", "u", "d", "h"),
        audioToSpeak = "方便面"
    ),

    // 9. Soal 9: Susun Kalimat (Masak mi instan hanya butuh 3 menit.)
    Exercise(
        id = "u34_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memasak semangkuk mi instan panas hanya butuh tiga menit.",
        targetHanzi = "煮 一 碗 热 方便面 只 需要 三 分钟 。",
        targetPinyin = "Zhǔ yì wǎn rè fāngbiànmiàn zhǐ xūyào sān fēnzhōng .",
        wordChips = listOf("煮:zhǔ", "一:yì", "碗:wǎn", "热:rè", "方便面:fāngbiànmiàn", "只:zhǐ", "需要:xūyào", "三:sān", "分钟:fēnzhōng", "。:."),
        correctAnswer = "煮,一,碗,热,方便面,只,需要,三,分钟,。",
        audioToSpeak = "煮一碗热方便面只需要三分钟。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Air Mineral & Mi)
    Exercise(
        id = "u34_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p1_m10_1", "矿泉水", "kuàngquánshuǐ", "air mineral"),
            MatchPairItem("u34_s5_p1_m2", "方便面", "fāngbiànmiàn", "mi instan"),
            MatchPairItem("u34_s5_p1_m3", "办公室", "bàngōngshì", "kantor"),
            MatchPairItem("u34_s5_p1_m4", "分钟", "fēnzhōng", "menit")
        )
    )
)

val bab34Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (冰 -> es batu / dingin)
    Exercise(
        id = "u34_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰",
        targetPinyin = "bīng",
        targetTranslation = "es batu / dingin",
        correctAnswer = "es batu / dingin",
        audioToSpeak = "冰",
        pictureOptions = listOf(
            PictureOption("u34_s5_p2_opt1", "es batu / dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u34_s5_p2_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u34_s5_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u34_s5_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Hari panas, tambahkan es di teh hitam.)
    Exercise(
        id = "u34_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari terlalu panas, tolong tambahkan sedikit es di teh hitam.",
        targetHanzi = "天 太 热 了 ， 请 在 红茶 里 加 点儿 冰 。",
        targetPinyin = "Tiān tài rè le , qǐng zài hóngchá lǐ jiā diǎnr bīng .",
        wordChips = listOf("天:tiān", "太:tài", "热:rè", "了:le", "，:,", "请:qǐng", "在:zài", "红茶:hóngchá", "里:lǐ", "加:jiā", "点儿:diǎnr", "冰:bīng", "。:."),
        correctAnswer = "天,太,热,了,，,请,在,红茶,里,加,点儿,冰,。",
        audioToSpeak = "天太热了，请在红茶里加点儿冰。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Es & Es Krim)
    Exercise(
        id = "u34_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p2_m1", "冰", "bīng", "es / dingin"),
            MatchPairItem("u34_s5_p2_m2", "冰激凌", "bīngjīlíng", "es krim"),
            MatchPairItem("u34_s5_p2_m3", "红茶", "hóngchá", "teh hitam"),
            MatchPairItem("u34_s5_p2_m4", "巧克力", "qiǎokèlì", "cokelat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (es -> bīng)
    Exercise(
        id = "u34_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es / dingin",
        sentenceWithBlank = "冰 (________)",
        targetHanzi = "冰",
        targetPinyin = "bīng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "冰"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas anak-anak paling suka makan es krim cokelat.",
        targetHanzi = "夏天 孩子 们 最 喜欢 吃 巧克力 冰激凌 。",
        targetPinyin = "Xiàtiān háizi men zuì xǐhuan chī qiǎokèlì bīngjīlíng .",
        wordChips = listOf("夏天:xiàtiān", "孩子:háizi", "们:men", "最:zuì", "喜欢:xǐhuan", "吃:chī", "巧克力:qiǎokèlì", "冰激凌:bīngjīlíng", "。:."),
        correctAnswer = "夏天,孩子,们,最,喜欢,吃,巧克力,冰激凌,。",
        illustrationRes = 0,
        audioToSpeak = "夏天孩子们最喜欢吃巧克力冰激凌。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "加 了 冰 的 冷饮 非常 解渴 舒服 。",
        targetPinyin = "Jiā le bīng de lěngyǐn fēicháng jiěkě shūfu .",
        targetTranslation = "Minuman dingin dengan es sangat melegakan dahaga.",
        correctAnswer = "Jiā le bīng de lěngyǐn fēicháng jiěkě shūfu .\n加 了 冰 的 冷饮 非常 解渴 舒服 。",
        options = listOf(
            "Jiā le bīng de lěngyǐn fēicháng jiěkě shūfu .\n加 了 冰 的 冷饮 非常 解渴 舒服 。",
            "Jiā le táng de kāfēi fēicháng tiánměi kěkǒu .\n加 了 糖 的 咖啡 非常 甜美 可口 。",
            "Zhǔ hǎo de lǜchá fēicháng qīngxiāng yírén .\n煮 好 的 绿茶 非常 清香 怡人 。"
        ),
        audioToSpeak = "加了冰的冷饮非常解渴舒服。"
    ),

    // 7. Soal 7: Pilihan Gambar (冰激凌 -> es krim)
    Exercise(
        id = "u34_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰激凌",
        targetPinyin = "bīngjīlíng",
        targetTranslation = "es krim",
        correctAnswer = "es krim",
        audioToSpeak = "冰激凌",
        pictureOptions = listOf(
            PictureOption("u34_s5_p2_opt7_1", "es krim", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s5_p2_opt7_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u34_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (es krim -> bīngjīlíng)
    Exercise(
        id = "u34_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es krim",
        sentenceWithBlank = "冰激凌 (________)",
        targetHanzi = "冰激凌",
        targetPinyin = "bīngjīlíng",
        correctAnswer = "bingjiling",
        keyboardKeys = listOf("b", "i", "n", "g", "j", "l", "a", "e", "o", "u", "d", "h"),
        audioToSpeak = "冰激凌"
    ),

    // 9. Soal 9: Susun Kalimat (Adik membeli es krim yang manis.)
    Exercise(
        id = "u34_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan membeli sebuah es krim yang manis.",
        targetHanzi = "妹妹 买 了 一 个 甜 甜 的 冰激凌 。",
        targetPinyin = "Mèimei mǎi le yí gè tián tián de bīngjīlíng .",
        wordChips = listOf("妹妹:mèimei", "买:mǎi", "了:le", "一:yí", "个:gè", "甜:tián", "甜:tián", "的:de", "冰激凌:bīngjīlíng", "。:."),
        correctAnswer = "妹妹,买,了,一,个,甜,甜,的,冰激凌,。",
        audioToSpeak = "妹妹买了一个甜甜的冰激凌。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kuliner Bab 34)
    Exercise(
        id = "u34_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p2_m10_1", "蛋糕", "dàngāo", "kue tart"),
            MatchPairItem("u34_s5_p2_m10_2", "筷子", "kuàizi", "sumpit"),
            MatchPairItem("u34_s5_p2_m10_3", "啤酒", "píjiǔ", "bir"),
            MatchPairItem("u34_s5_p2_m10_4", "冰激凌", "bīngjīlíng", "es krim")
        )
    )
)
