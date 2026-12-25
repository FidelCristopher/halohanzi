package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab44Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (新鲜 -> segar)
    Exercise(
        id = "u44_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新鲜",
        targetPinyin = "xīnxiān",
        targetTranslation = "segar",
        correctAnswer = "segar",
        audioToSpeak = "新鲜",
        pictureOptions = listOf(
            PictureOption("u44_s3_p1_opt1", "segar", "", R.drawable.ic_food_vegetables, true),
            PictureOption("u44_s3_p1_opt2", "apel", "", R.drawable.ic_food_apple, false),
            PictureOption("u44_s3_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sayur baru petik sangat segar.)
    Exercise(
        id = "u44_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sayuran yang baru dipetik sangat segar.",
        targetHanzi = "刚 摘 的 蔬菜 特别 新鲜 水灵 。",
        targetPinyin = "Gāng zhāi de shūcài tèbié xīnxiān shuǐlíng .",
        wordChips = listOf("刚:Gāng", "摘:zhāi", "的:de", "蔬菜:shūcài", "特别:tèbié", "新鲜:xīnxiān", "水灵:shuǐlíng", "。:."),
        correctAnswer = "刚,摘,的,蔬菜,特别,新鲜,水灵,。",
        audioToSpeak = "刚从菜园采摘下来的黄瓜蔬菜特别新鲜水灵。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Macam & Segar)
    Exercise(
        id = "u44_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p1_m1", "种", "zhǒng", "macam / jenis"),
            MatchPairItem("u44_s3_p1_m2", "新鲜", "xīnxiān", "segar"),
            MatchPairItem("u44_s3_p1_m3", "蔬菜", "shūcài", "sayur-mayur"),
            MatchPairItem("u44_s3_p1_m4", "超市", "chāoshì", "supermarket")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (macam -> zhǒng)
    Exercise(
        id = "u44_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macam / jenis",
        sentenceWithBlank = "种 (________)",
        targetHanzi = "种",
        targetPinyin = "zhǒng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "种"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di supermarket tertata berbagai macam buah segar.",
        targetHanzi = "超市 里 摆放 着 各种 新鲜 水果 。",
        targetPinyin = "Chāoshì lǐ bǎifàng zhe gèzhǒng xīnxiān shuǐguǒ .",
        wordChips = listOf("超市:Chāoshì", "里:lǐ", "摆放:bǎifàng", "着:zhe", "各种:gèzhǒng", "新鲜:xīnxiān", "水果:shuǐguǒ", "。:."),
        correctAnswer = "超市,里,摆放,着,各种,新鲜,水果,。",
        illustrationRes = 0,
        audioToSpeak = "这家超市里摆满了各种各样的新鲜水果。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 早上 买 的 鱼 非常 新鲜 。",
        targetPinyin = "Jīntiān zǎoshang mǎi de yú fēicháng xīnxiān .",
        targetTranslation = "Ikan yang dibeli pagi ini sangat segar.",
        correctAnswer = "Jīntiān zǎoshang mǎi de yú fēicháng xīnxiān .\n今天 早上 买 的 鱼 非常 新鲜 。",
        options = listOf(
            "Jīntiān zǎoshang mǎi de yú fēicháng xīnxiān .\n今天 早上 买 的 鱼 非常 新鲜 。",
            "Jīntiān xiàwǔ mǎi de xiā fēicháng huópō .\n今天 下午 买 的 虾 非常 活泼 。",
            "Jīntiān bàngwǎn mǎi de cài fēicháng cuìnèn .\n今天 傍晚 买 的 菜 非常 脆嫩 。"
        ),
        audioToSpeak = "今天早上买的鱼非常新鲜。"
    ),

    // 7. Soal 7: Pilihan Gambar (种 -> macam / ragam)
    Exercise(
        id = "u44_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种",
        targetPinyin = "zhǒng",
        targetTranslation = "macam / ragam",
        correctAnswer = "macam / ragam",
        audioToSpeak = "种",
        pictureOptions = listOf(
            PictureOption("u44_s3_p1_opt7_1", "macam / ragam", "", R.drawable.ic_shop_goods, true),
            PictureOption("u44_s3_p1_opt7_2", "supermarket", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s3_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (segar -> xīnxiān)
    Exercise(
        id = "u44_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segar",
        sentenceWithBlank = "新鲜 (________)",
        targetHanzi = "新鲜",
        targetPinyin = "xīnxiān",
        correctAnswer = "xinxian",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "新鲜"
    ),

    // 9. Soal 9: Susun Kalimat (Toko ini menjual puluhan macam jajanan.)
    Exercise(
        id = "u44_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko ini menjual berbagai macam jajanan tradisional.",
        targetHanzi = "这家 店 卖 很多 种 传统 点心 。",
        targetPinyin = "Zhèjiā diàn mài hěnduō zhǒng chuántǒng diǎnxin .",
        wordChips = listOf("这家:Zhèjiā", "店:diàn", "卖:mài", "很多:hěnduō", "种:zhǒng", "传统:chuántǒng", "点心:diǎnxin", "。:."),
        correctAnswer = "这家,店,卖,很多,种,传统,点心,。",
        audioToSpeak = "这家店卖很多种传统点心。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Ragam & Segar)
    Exercise(
        id = "u44_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p1_m10_1", "种", "zhǒng", "macam / ragam"),
            MatchPairItem("u44_s3_p1_m10_2", "新鲜", "xīnxiān", "segar"),
            MatchPairItem("u44_s3_p1_m3", "点心", "diǎnxin", "jajanan"),
            MatchPairItem("u44_s3_p1_m4", "摆放", "bǎifàng", "ditata")
        )
    )
)

val bab44Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (外卖 -> makanan pesan-antar)
    Exercise(
        id = "u44_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外卖",
        targetPinyin = "wàimài",
        targetTranslation = "makanan pesan-antar",
        correctAnswer = "makanan pesan-antar",
        audioToSpeak = "外卖",
        pictureOptions = listOf(
            PictureOption("u44_s3_p2_opt1", "makanan pesan-antar", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u44_s3_p2_opt2", "barang bekas", "", R.drawable.ic_shop_goods, false),
            PictureOption("u44_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Walau sepeda ini lama tapi enak dinaiki.)
    Exercise(
        id = "u44_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Walaupun sepeda ini usang tapi enak dikendarai.",
        targetHanzi = "这 辆 自行车 虽然 旧 但 好骑 。",
        targetPinyin = "Zhè liàng zìxíngchē suīrán jiù dàn hǎoqí .",
        wordChips = listOf("这:Zhè", "辆:liàng", "自行车:zìxíngchē", "虽然:suīrán", "旧:jiù", "但:dàn", "好骑:hǎoqí", "。:."),
        correctAnswer = "这,辆,自行车,虽然,旧,但,好骑,。",
        audioToSpeak = "这辆自行车虽然显得有点儿旧，但骑起来很好。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lama/Usang & Makanan Antar)
    Exercise(
        id = "u44_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p2_m1", "旧", "jiù", "lama / bekas"),
            MatchPairItem("u44_s3_p2_m2", "外卖", "wàimài", "makanan pesan-antar"),
            MatchPairItem("u44_s3_p2_m3_1", "加班", "jiābān", "lembur kerja"),
            MatchPairItem("u44_s3_p2_m4", "手机", "shǒujī", "ponsel")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lama/usang -> jiù)
    Exercise(
        id = "u44_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lama / usang",
        sentenceWithBlank = "旧 (________)",
        targetHanzi = "旧",
        targetPinyin = "jiù",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "旧"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lembur malam dia pesan makanan antar pakai ponsel.",
        targetHanzi = "加班 晚 了 他 用 手机 点 外卖 。",
        targetPinyin = "Jiābān wǎn le tā yòng shǒujī diǎn wàimài .",
        wordChips = listOf("加班:Jiābān", "晚:wǎn", "了:le", "他:tā", "用:yòng", "手机:shǒujī", "点:diǎn", "外卖:wàimài", "。:."),
        correctAnswer = "加班,晚,了,他,用,手机,点,外卖,。",
        illustrationRes = 0,
        audioToSpeak = "下班太晚没时间做饭，他用手机点了一份热外卖。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "二手 市场 上 的 旧 书 价格 便宜 。",
        targetPinyin = "Èrshǒu shìchǎng shang de jiù shū jiàgé piányi .",
        targetTranslation = "Buku bekas di pasar loak harganya murah.",
        correctAnswer = "Èrshǒu shìchǎng shang de jiù shū jiàgé piányi .\n二手 市场 上 的 旧 书 价格 便宜 。",
        options = listOf(
            "Èrshǒu shìchǎng shang de jiù shū jiàgé piányi .\n二手 市场 上 的 旧 书 价格 便宜 。",
            "Jiùhuò diànpùlǐ de jiù zhuō zhìliàng jiēshi .\n旧货 店铺里 的 旧 桌 质量 结实 。",
            "Gǔwán jiēshìlǐ de jiù cí niándài jiǔyuǎn .\n古玩 街市里 的 旧 瓷 年代 久远 。"
        ),
        audioToSpeak = "二手市场上的旧书价格便宜。"
    ),

    // 7. Soal 7: Pilihan Gambar (旧 -> bekas / usang)
    Exercise(
        id = "u44_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旧",
        targetPinyin = "jiù",
        targetTranslation = "bekas / usang",
        correctAnswer = "bekas / usang",
        audioToSpeak = "旧",
        pictureOptions = listOf(
            PictureOption("u44_s3_p2_opt7_1", "bekas / usang", "", R.drawable.ic_shop_goods, true),
            PictureOption("u44_s3_p2_opt7_2", "makanan antar", "", R.drawable.art_food_chinese_cuisine, false),
            PictureOption("u44_s3_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (makanan antar -> wàimài)
    Exercise(
        id = "u44_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan pesan-antar",
        sentenceWithBlank = "外卖 (________)",
        targetHanzi = "外卖",
        targetPinyin = "wàimài",
        correctAnswer = "waimai",
        keyboardKeys = listOf("w", "a", "i", "m", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "外卖"
    ),

    // 9. Soal 9: Susun Kalimat (Kurir makanan lekas mengantar makanan hangat.)
    Exercise(
        id = "u44_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kurir dengan cepat mengantar makanan hangat.",
        targetHanzi = "外卖员 很快 送 来 了 热 饭菜 。",
        targetPinyin = "Wàimàiyuán hěnkuài sòng lái le rè fàncài .",
        wordChips = listOf("外卖员:Wàimàiyuán", "很快:hěnkuài", "送:sòng", "来:lái", "了:le", "热:rè", "饭菜:fàncài", "。:."),
        correctAnswer = "外卖员,很快,送,来,了,热,饭菜,。",
        audioToSpeak = "外卖员很快送来了热饭菜。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bekas & Makanan Antar)
    Exercise(
        id = "u44_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p2_m10_1", "旧", "jiù", "bekas / usang"),
            MatchPairItem("u44_s3_p2_m10_2", "外卖", "wàimài", "makanan antar"),
            MatchPairItem("u44_s3_p2_m3", "便宜", "piányi", "murah"),
            MatchPairItem("u44_s3_p2_m4", "饭菜", "fàncài", "hidangan makanan")
        )
    )
)
