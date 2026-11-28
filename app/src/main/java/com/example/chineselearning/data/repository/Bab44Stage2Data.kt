package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab44Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (斤 -> jin / 500g)
    Exercise(
        id = "u44_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "斤",
        targetPinyin = "jīn",
        targetTranslation = "jin (500g)",
        correctAnswer = "jin (500g)",
        audioToSpeak = "斤",
        pictureOptions = listOf(
            PictureOption("u44_s2_p1_opt1", "jin (500g)", "", R.drawable.ic_price_tag, true),
            PictureOption("u44_s2_p1_opt2", "supermarket", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tomat segar lima yuan satu jin.)
    Exercise(
        id = "u44_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tomat segar harganya lima yuan satu jin.",
        targetHanzi = "新鲜 西红柿 五 块 钱 一 斤 。",
        targetPinyin = "Xīnxiān xīhóngshì wǔ kuài qián yì jīn .",
        wordChips = listOf("新鲜:Xīnxiān", "西红柿:xīhóngshì", "五:wǔ", "块:kuài", "钱:qián", "一:yì", "斤:jīn", "。:."),
        correctAnswer = "新鲜,西红柿,五,块,钱,一,斤,。",
        audioToSpeak = "新鲜西红柿五块钱一斤。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jin & Kilogram)
    Exercise(
        id = "u44_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p1_m1", "斤", "jīn", "jin (setengah kilo)"),
            MatchPairItem("u44_s2_p1_m2", "公斤", "gōngjīn", "kilogram (kg)"),
            MatchPairItem("u44_s2_p1_m3", "西红柿", "xīhóngshì", "tomat"),
            MatchPairItem("u44_s2_p1_m4", "水果", "shuǐguǒ", "buah-buahan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (jin -> jīn)
    Exercise(
        id = "u44_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jin (500 gram)",
        sentenceWithBlank = "斤 (________)",
        targetHanzi = "斤",
        targetPinyin = "jīn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "斤"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekotak buah ini beratnya sekitar lima kilogram.",
        targetHanzi = "这 箱 水果 大约 有 五 公斤 。",
        targetPinyin = "Zhè xiāng shuǐguǒ dàyuē yǒu wǔ gōngjīn .",
        wordChips = listOf("这:zhè", "箱:xiāng", "水果:shuǐguǒ", "大约:dàyuē", "有:yǒu", "五:wǔ", "公斤:gōngjīn", "。:."),
        correctAnswer = "这,箱,水果,大约,有,五,公斤,。",
        illustrationRes = 0,
        audioToSpeak = "这箱进口水果的毛重大约有五公斤左右。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 称 三 斤 苹果 。",
        targetPinyin = "Qǐng bāng wǒ chēng sān jīn píngguǒ .",
        targetTranslation = "Tolong timbang tiga jin buah apel ini.",
        correctAnswer = "Qǐng bāng wǒ chēng sān jīn píngguǒ .\n请 帮 我 称 三 斤 苹果 。",
        options = listOf(
            "Qǐng bāng wǒ chēng sān jīn píngguǒ .\n请 帮 我 称 三 斤 苹果 。",
            "Qǐng bāng wǒ tiāo liǎng jīn xiāngjiāo .\n请 帮 我 挑 两 斤 香蕉 。",
            "Qǐng bāng wǒ chēng sì jīn pútáo .\n请 帮 我 称 四 斤 葡萄 。"
        ),
        audioToSpeak = "请帮我称三斤苹果。"
    ),

    // 7. Soal 7: Pilihan Gambar (公斤 -> kilogram)
    Exercise(
        id = "u44_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公斤",
        targetPinyin = "gōngjīn",
        targetTranslation = "kilogram",
        correctAnswer = "kilogram",
        audioToSpeak = "公斤",
        pictureOptions = listOf(
            PictureOption("u44_s2_p1_opt7_1", "kilogram", "", R.drawable.ic_price_tag, true),
            PictureOption("u44_s2_p1_opt7_2", "apel", "", R.drawable.ic_food_apple, false),
            PictureOption("u44_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kilogram -> gōngjīn)
    Exercise(
        id = "u44_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kilogram",
        sentenceWithBlank = "公斤 (________)",
        targetHanzi = "公斤",
        targetPinyin = "gōngjīn",
        correctAnswer = "gongjin",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "e", "u", "b", "d", "h", "l"),
        audioToSpeak = "公斤"
    ),

    // 9. Soal 9: Susun Kalimat (Satu kilogram persis sama dengan dua jin.)
    Exercise(
        id = "u44_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Satu kilogram tepat sama dengan berat dua jin.",
        targetHanzi = "一 公斤 正好 等于 两 斤 重 。",
        targetPinyin = "Yì gōngjīn zhènghǎo děngyú liǎng jīn zhòng .",
        wordChips = listOf("一:Yì", "公斤:gōngjīn", "正好:zhènghǎo", "等于:děngyú", "两:liǎng", "斤:jīn", "重:zhòng", "。:."),
        correctAnswer = "一,公斤,正好,等于,两,斤,重,。",
        audioToSpeak = "一公斤正好等于两斤重。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jin & Kilogram)
    Exercise(
        id = "u44_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p1_m10_1", "斤", "jīn", "jin"),
            MatchPairItem("u44_s2_p1_m10_2", "公斤", "gōngjīn", "kilogram"),
            MatchPairItem("u44_s2_p1_m3", "苹果", "píngguǒ", "apel"),
            MatchPairItem("u44_s2_p1_m4", "大约", "dàyuē", "kira-kira")
        )
    )
)

val bab44Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (角 -> jiao)
    Exercise(
        id = "u44_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角",
        targetPinyin = "jiǎo",
        targetTranslation = "jiao (uang)",
        correctAnswer = "jiao (uang)",
        audioToSpeak = "角",
        pictureOptions = listOf(
            PictureOption("u44_s2_p2_opt1", "jiao (uang)", "", R.drawable.ic_two_yuan, true),
            PictureOption("u44_s2_p2_opt2", "dompet", "", R.drawable.ic_money_pouch, false),
            PictureOption("u44_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pensil ini harganya satu yuan lima jiao.)
    Exercise(
        id = "u44_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pensil ini dijual satu yuan lima jiao.",
        targetHanzi = "这 支 铅笔 卖 一 块 五 角 。",
        targetPinyin = "Zhè zhī qiānbǐ mài yí kuài wǔ jiǎo .",
        wordChips = listOf("这:zhè", "支:zhī", "铅笔:qiānbǐ", "卖:mài", "一:yí", "块:kuài", "五:wǔ", "角:jiǎo", "。:."),
        correctAnswer = "这,支,铅笔,卖,一,块,五,角,。",
        audioToSpeak = "这支铅笔的价格是一块五角钱。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jiao & Mao)
    Exercise(
        id = "u44_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p2_m1", "角", "jiǎo", "jiao (formal)"),
            MatchPairItem("u44_s2_p2_m2", "毛", "máo", "mao (lisan)"),
            MatchPairItem("u44_s2_p2_m3", "铅笔", "qiānbǐ", "pensil"),
            MatchPairItem("u44_s2_p2_m4", "零钱", "língqián", "uang receh")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (jiao -> jiǎo)
    Exercise(
        id = "u44_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jiao",
        sentenceWithBlank = "角 (________)",
        targetHanzi = "角",
        targetPinyin = "jiǎo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "角"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pasar lima mao uang pun bisa dikembalikan.",
        targetHanzi = "菜市场 里 五 毛 钱 能 找零 。",
        targetPinyin = "Càishìchǎng lǐ wǔ máo qián néng zhǎolíng .",
        wordChips = listOf("菜市场:Càishìchǎng", "里:lǐ", "五:wǔ", "毛:máo", "钱:qián", "能:néng", "找零:zhǎolíng", "。:."),
        correctAnswer = "菜市场,里,五,毛,钱,能,找零,。",
        illustrationRes = 0,
        audioToSpeak = "在农贸市场买菜，五毛钱也可以找零。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 本子 三 块 八 毛 钱 。",
        targetPinyin = "Zhège běnzi sān kuài bā máo qián .",
        targetTranslation = "Buku catatan ini tiga yuan delapan mao.",
        correctAnswer = "Zhège běnzi sān kuài bā máo qián .\n这个 本子 三 块 八 毛 钱 。",
        options = listOf(
            "Zhège běnzi sān kuài bā máo qián .\n这个 本子 三 块 八 毛 钱 。",
            "Zhèzhī gāngbǐ liù kuài jiǔ máo qián .\n这支 钢笔 六 块 九 毛 钱 。",
            "Zhèpíng yǐnliào sì kuài liǎng máo qián .\n这瓶 饮料 四 块 两 毛 钱 。"
        ),
        audioToSpeak = "这个本子三块八毛钱。"
    ),

    // 7. Soal 7: Pilihan Gambar (毛 -> mao uang)
    Exercise(
        id = "u44_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛",
        targetPinyin = "máo",
        targetTranslation = "mao (uang)",
        correctAnswer = "mao (uang)",
        audioToSpeak = "毛",
        pictureOptions = listOf(
            PictureOption("u44_s2_p2_opt7_1", "mao (uang)", "", R.drawable.ic_two_yuan, true),
            PictureOption("u44_s2_p2_opt7_2", "dompet", "", R.drawable.ic_money_pouch, false),
            PictureOption("u44_s2_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u44_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mao -> máo)
    Exercise(
        id = "u44_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mao (satuan uang)",
        sentenceWithBlank = "毛 (________)",
        targetHanzi = "毛",
        targetPinyin = "máo",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "毛"
    ),

    // 9. Soal 9: Susun Kalimat (Satu jiao dalam lisan disebut satu mao.)
    Exercise(
        id = "u44_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Satu jiao di ragam lisan disebut satu mao.",
        targetHanzi = "一 角 钱 口语 里 叫 一 毛 。",
        targetPinyin = "Yì jiǎo qián kǒuyǔ lǐ jiào yì máo .",
        wordChips = listOf("一:Yì", "角:jiǎo", "钱:qián", "口语:kǒuyǔ", "里:lǐ", "叫:jiào", "一:yì", "毛:máo", "。:."),
        correctAnswer = "一,角,钱,口语,里,叫,一,毛,。",
        audioToSpeak = "一角钱口语里叫一毛。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jiao & Mao)
    Exercise(
        id = "u44_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p2_m10_1", "角", "jiǎo", "jiao"),
            MatchPairItem("u44_s2_p2_m10_2", "毛", "máo", "mao"),
            MatchPairItem("u44_s2_p2_m3", "找零", "zhǎolíng", "kembalian"),
            MatchPairItem("u44_s2_p2_m4", "本子", "běnzi", "buku catatan")
        )
    )
)
