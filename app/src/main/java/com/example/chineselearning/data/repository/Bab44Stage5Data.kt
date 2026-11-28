package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab44Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (羊 -> domba / kambing)
    Exercise(
        id = "u44_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羊",
        targetPinyin = "yáng",
        targetTranslation = "kambing",
        correctAnswer = "kambing",
        audioToSpeak = "羊",
        pictureOptions = listOf(
            PictureOption("u44_s5_p1_opt1", "kambing", "", R.drawable.ic_food_meat, true),
            PictureOption("u44_s5_p1_opt2", "ayam", "", R.drawable.ic_food_fish, false),
            PictureOption("u44_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kawanan domba makan rumput di padang.)
    Exercise(
        id = "u44_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di padang rumput kawanan domba santai makan rumput.",
        targetHanzi = "草原 上 群 羊 悠闲 吃 草 。",
        targetPinyin = "Cǎoyuán shang qún yáng yōuxián chī cǎo .",
        wordChips = listOf("草原:Cǎoyuán", "上:shang", "群:qún", "羊:yáng", "悠闲:yōuxián", "吃:chī", "草:cǎo", "。:."),
        correctAnswer = "草原,上,群,羊,悠闲,吃,草,。",
        audioToSpeak = "大草原上成群的白羊在悠闲自在地啃食青草。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kambing & Ayam)
    Exercise(
        id = "u44_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p1_m1", "羊", "yáng", "kambing / domba"),
            MatchPairItem("u44_s5_p1_m2", "鸡", "jī", "ayam"),
            MatchPairItem("u44_s5_p1_m3", "公鸡", "gōngjī", "ayam jantan"),
            MatchPairItem("u44_s5_p1_m4", "草原", "cǎoyuán", "padang rumput")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kambing -> yáng)
    Exercise(
        id = "u44_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kambing / domba",
        sentenceWithBlank = "羊 (________)",
        targetHanzi = "羊",
        targetPinyin = "yáng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "羊"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayam jantan berkokok membangunkan petani.",
        targetHanzi = "农场 的 公鸡 清晨 啼鸣 叫醒 农人 。",
        targetPinyin = "Nóngchǎng de gōngjī qīngchén tímíng jiàoxǐng nóngrén .",
        wordChips = listOf("农场:Nóngchǎng", "的:de", "公鸡:gōngjī", "清晨:qīngchén", "啼鸣:tímíng", "叫醒:jiàoxǐng", "农人:nóngrén", "。:."),
        correctAnswer = "农场,的,公鸡,清晨,啼鸣,叫醒,农人,。",
        illustrationRes = 0,
        audioToSpeak = "农场里的公鸡清晨啼鸣，叫醒了辛勤的农人。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 饭馆 的 烤 羊肉 很 好吃 。",
        targetPinyin = "Zhèjiā fànguǎn de kǎo yángròu hěn hǎochī .",
        targetTranslation = "Daging domba panggang restoran ini sangat enak.",
        correctAnswer = "Zhèjiā fànguǎn de kǎo yángròu hěn hǎochī .\n这家 饭馆 的 烤 羊肉 很 好吃 。",
        options = listOf(
            "Zhèjiā fànguǎn de kǎo yángròu hěn hǎochī .\n这家 饭馆 的 烤 羊肉 很 好吃 。",
            "Nàjiā cānguǎn de jiàng niúròu hěn dìdao .\n那家 餐馆 的 酱 牛肉 很 地道 。",
            "Zhèjiān shítáng de bái qiējī hěn xiānměi .\n这间 食堂 的 白 切鸡 很 鲜美 。"
        ),
        audioToSpeak = "这家饭馆的烤羊肉很好吃。"
    ),

    // 7. Soal 7: Pilihan Gambar (鸡 -> ayam)
    Exercise(
        id = "u44_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸡",
        targetPinyin = "jī",
        targetTranslation = "ayam",
        correctAnswer = "ayam",
        audioToSpeak = "鸡",
        pictureOptions = listOf(
            PictureOption("u44_s5_p1_opt7_1", "ayam", "", R.drawable.ic_food_fish, true),
            PictureOption("u44_s5_p1_opt7_2", "kambing", "", R.drawable.ic_food_meat, false),
            PictureOption("u44_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (ayam -> jī)
    Exercise(
        id = "u44_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ayam",
        sentenceWithBlank = "鸡 (________)",
        targetHanzi = "鸡",
        targetPinyin = "jī",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "鸡"
    ),

    // 9. Soal 9: Susun Kalimat (Sup ayam hangat bermanfaat bagi badan.)
    Exercise(
        id = "u44_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sup ayam hangat sangat bermanfaat bagi tubuh.",
        targetHanzi = "热 鸡汤 对 恢复 身体 很 有益 。",
        targetPinyin = "Rè jītāng duì huīfù shēntǐ hěn yǒuyì .",
        wordChips = listOf("热:Rè", "鸡汤:jītāng", "对:duì", "恢复:huīfù", "身体:shēntǐ", "很:hěn", "有益:yǒuyì", "。:."),
        correctAnswer = "热,鸡汤,对,恢复,身体,很,有益,。",
        audioToSpeak = "热鸡汤对恢复身体很有益。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Ternak Daging)
    Exercise(
        id = "u44_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p1_m10_1", "羊", "yáng", "kambing"),
            MatchPairItem("u44_s5_p1_m10_2", "鸡", "jī", "ayam"),
            MatchPairItem("u44_s5_p1_m3", "鸡汤", "jītāng", "sup ayam"),
            MatchPairItem("u44_s5_p1_m4", "烤羊肉", "kǎoyángròu", "daging kambing panggang")
        )
    )
)

val bab44Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (牛 -> sapi / lembu)
    Exercise(
        id = "u44_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛",
        targetPinyin = "niú",
        targetTranslation = "sapi",
        correctAnswer = "sapi",
        audioToSpeak = "牛",
        pictureOptions = listOf(
            PictureOption("u44_s5_p2_opt1", "sapi", "", R.drawable.ic_food_meat, true),
            PictureOption("u44_s5_p2_opt2", "pasar", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Lembu tua rajin membajak sawah.)
    Exercise(
        id = "u44_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lembu tua rajin membajak sawah di ladang.",
        targetHanzi = "老 黄牛 在 农田 努力 耕地 。",
        targetPinyin = "Lǎo huángniú zài nóngtián nǔlì gēngdì .",
        wordChips = listOf("老:Lǎo", "黄牛:huángniú", "在:zài", "农田:nóngtián", "努力:nǔlì", "耕地:gēngdì", "。:."),
        correctAnswer = "老,黄牛,在,农田,努力,耕地,。",
        audioToSpeak = "老黄牛在农田里努力耕地。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sapi & Memilih)
    Exercise(
        id = "u44_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p2_m1", "牛", "niú", "sapi / lembu"),
            MatchPairItem("u44_s5_p2_m2", "选", "xuǎn", "memilih"),
            MatchPairItem("u44_s5_p2_m3_1", "挑选", "tiāoxuǎn", "memilih-milih"),
            MatchPairItem("u44_s5_p2_m4", "新鲜", "xīnxiān", "segar")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sapi -> niú)
    Exercise(
        id = "u44_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sapi / lembu",
        sentenceWithBlank = "牛 (________)",
        targetHanzi = "牛",
        targetPinyin = "niú",
        correctAnswer = "niu",
        keyboardKeys = listOf("n", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "牛"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelanggan di kios buah memilih apel terbaik.",
        targetHanzi = "顾客 在 水果摊 挑选 最 好 苹果 。",
        targetPinyin = "Gùkè zài shuǐguǒtān tiāoxuǎn zuì hǎo píngguǒ .",
        wordChips = listOf("顾客:Gùkè", "在:zài", "水果摊:shuǐguǒtān", "挑选:tiāoxuǎn", "最:zuì", "好:hǎo", "苹果:píngguǒ", "。:."),
        correctAnswer = "顾客,在,水果摊,挑选,最,好,苹果,。",
        illustrationRes = 0,
        audioToSpeak = "顾客在水果摊前自由挑选最好的苹果。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 卖 的 新鲜 牛肉 质量 很 棒 。",
        targetPinyin = "Chāoshì mài de xīnxiān niúròu zhìliàng hěn bàng .",
        targetTranslation = "Daging sapi segar di supermarket sangat bagus.",
        correctAnswer = "Chāoshì mài de xīnxiān niúròu zhìliàng hěn bàng .\n超市 卖 的 新鲜 牛肉 质量 很 棒 。",
        options = listOf(
            "Chāoshì mài de xīnxiān niúròu zhìliàng hěn bàng .\n超市 卖 的 新鲜 牛肉 质量 很 棒 。",
            "Shìchǎng mài de xīnxiān huóyú wèidào hěn xiān .\n市场 卖 的 新鲜 活鱼 味道 很 鲜 。",
            "Shāngpù mài de nóngjiā jīdàn yíngyǎng hěn gāo .\n商铺 卖 的 农家 鸡蛋 营养 很 高 。"
        ),
        audioToSpeak = "超市卖的新鲜牛肉质量很棒。"
    ),

    // 7. Soal 7: Pilihan Gambar (选 -> memilih)
    Exercise(
        id = "u44_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选",
        targetPinyin = "xuǎn",
        targetTranslation = "memilih",
        correctAnswer = "memilih",
        audioToSpeak = "选",
        pictureOptions = listOf(
            PictureOption("u44_s5_p2_opt7_1", "memilih", "", R.drawable.ic_shop_buy, true),
            PictureOption("u44_s5_p2_opt7_2", "sapi", "", R.drawable.ic_food_meat, false),
            PictureOption("u44_s5_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s5_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (memilih -> xuǎn)
    Exercise(
        id = "u44_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih / menyeleksi",
        sentenceWithBlank = "选 (________)",
        targetHanzi = "选",
        targetPinyin = "xuǎn",
        correctAnswer = "xuan",
        keyboardKeys = listOf("x", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "选"
    ),

    // 9. Soal 9: Susun Kalimat (Tolong bantu saya pilih sebuah semangka manis.)
    Exercise(
        id = "u44_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bantu saya memilih sebuah semangka yang manis.",
        targetHanzi = "请 帮 我 选 一 个 甜 西瓜 。",
        targetPinyin = "Qǐng bāng wǒ xuǎn yí gè tián xīguā .",
        wordChips = listOf("请:Qǐng", "帮:bāng", "我:wǒ", "选:xuǎn", "一:yí", "个:gè", "甜:tián", "西瓜:xīguā", "。:."),
        correctAnswer = "请,帮,我,选,一,个,甜,西瓜,。",
        audioToSpeak = "请帮我选一个甜西瓜。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Belanja & Pembayaran Bab 44)
    Exercise(
        id = "u44_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p2_m10_1", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s5_p2_m10_2", "斤", "jīn", "jin (setengah kilo)"),
            MatchPairItem("u44_s5_p2_m3", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u44_s5_p2_m4", "选", "xuǎn", "memilih")
        )
    )
)
