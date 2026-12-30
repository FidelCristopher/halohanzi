package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab218Stage2Part1Exercises = listOf(
    Exercise(
        id = "u218_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这片河谷土地非常肥沃适合种水稻",
        targetPinyin = "Zhè piàn hégǔ tǔdì fēicháng féiwò shìhé zhòng shuǐdào",
        targetTranslation = "Tanah lembah sungai ini sangat subur, cocok menanam padi.",
        dialogueSpeakerText = "这条裤子腰围有点肥需要系皮带",
        dialogueSpeakerPinyin = "Zhè tiáo kùzi yāowéi yǒudiǎn féi xūyào jì pídài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("种:zhòng", "水稻:shuǐdào", "片:piàn", "肥沃:féiwò", "河谷:hégǔ", "土地:tǔdì", "非常:fēicháng", "这:Zhè", "适合:shìhé"),
        correctAnswer = "这,片,河谷,土地,非常,肥沃,适合,种,水稻",
        audioToSpeak = "这片河谷土地非常肥沃适合种水稻"
    ),
    Exercise(
        id = "u218_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条裤子腰围有点肥需要系皮带",
        targetPinyin = "Zhè tiáo kùzi yāowéi yǒudiǎn féi xūyào jì pídài",
        targetTranslation = "Lingkar pinggang celana ini agak longgar, perlu pakai ikat pinggang.",
        dialogueSpeakerText = "这片河谷土地非常肥沃适合种水稻",
        dialogueSpeakerPinyin = "Zhè piàn hégǔ tǔdì fēicháng féiwò shìhé zhòng shuǐdào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("肥:féi", "需要:xūyào", "系:jì", "这:Zhè", "裤子:kùzi", "皮带:pídài", "腰围:yāowéi", "条:tiáo", "有点:yǒudiǎn"),
        correctAnswer = "这,条,裤子,腰围,有点,肥,需要,系,皮带",
        audioToSpeak = "这条裤子腰围有点肥需要系皮带"
    ),
    Exercise(
        id = "u218_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这片河谷土地非常肥沃适合种水稻",
        targetPinyin = "Zhè piàn hégǔ tǔdì fēicháng féiwò shìhé zhòng shuǐdào",
        targetTranslation = "Tanah lembah sungai ini sangat subur, cocok menanam padi.",
        sentenceWithBlank = "____ 片 河谷 土地 非常 肥沃 适合 种 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "水稻:shuǐdào", "种:zhòng", "片:piàn"),
        correctAnswer = "这,水稻",
        audioToSpeak = "这片河谷土地非常肥沃适合种水稻"
    ),
    Exercise(
        id = "u218_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条裤子腰围有点肥需要系皮带",
        targetPinyin = "Zhè tiáo kùzi yāowéi yǒudiǎn féi xūyào jì pídài",
        targetTranslation = "Lingkar pinggang celana ini agak longgar, perlu pakai ikat pinggang.",
        sentenceWithBlank = "____ 条 裤子 腰围 有点 肥 需要 系 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "皮带:pídài", "肥:féi", "需要:xūyào"),
        correctAnswer = "这,皮带",
        audioToSpeak = "这条裤子腰围有点肥需要系皮带"
    ),
    Exercise(
        id = "u218_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肥沃",
        targetPinyin = "féiwò",
        targetTranslation = "subur (tanah)",
        correctAnswer = "subur (tanah)",
        audioToSpeak = "肥沃",
        pictureOptions = listOf(
            PictureOption("u218_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u218_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u218_s2_p1_opt1_1", "subur (tanah)", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u218_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肥",
        targetPinyin = "féi",
        targetTranslation = "subur / berlemak / longgar",
        correctAnswer = "subur / berlemak / longgar",
        audioToSpeak = "肥",
        pictureOptions = listOf(
            PictureOption("u218_s2_p1_opt2_1", "subur / berlemak / longgar", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u218_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u218_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u218_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肥胖",
        targetPinyin = "féipàng",
        targetTranslation = "obesitas / kegemukan",
        correctAnswer = "obesitas / kegemukan",
        audioToSpeak = "肥胖",
        pictureOptions = listOf(
            PictureOption("u218_s2_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u218_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u218_s2_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u218_s2_p1_q3_pc1_opt3", "obesitas / kegemukan", "", R.drawable.art_med_headache, true)
        )
    ),
    Exercise(
        id = "u218_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s2_p1_m3_1", "肥沃", "féiwò", "subur (tanah)"),
            MatchPairItem("u218_s2_p1_m3_2", "肥", "féi", "subur / berlemak / longgar"),
            MatchPairItem("u218_s2_p1_m3_3", "肥胖", "féipàng", "obesitas / kegemukan")
        )
    ),

    Exercise(
        id = "u218_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "subur (tanah)",
        sentenceWithBlank = "肥沃 (________)",
        targetHanzi = "肥沃",
        targetPinyin = "féiwò",
        correctAnswer = "feiwo",
        keyboardKeys = listOf("f", "e", "i", "w", "o", "a", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "肥沃"
    ),

    Exercise(
        id = "u218_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "subur / berlemak / longgar",
        sentenceWithBlank = "肥 (________)",
        targetHanzi = "肥",
        targetPinyin = "féi",
        correctAnswer = "fei",
        keyboardKeys = listOf("f", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "肥"
    ),

    Exercise(
        id = "u218_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 河谷 土地 非常 肥沃 适合 种 水稻",
        targetPinyin = "Zhè piàn hégǔ tǔdì fēicháng féiwò shìhé zhòng shuǐdào",
        targetTranslation = "Tanah lembah sungai ini sangat subur, cocok menanam padi.",
        correctAnswer = "Tanah lembah sungai ini sangat subur, cocok menanam padi.",
        audioToSpeak = "这片河谷土地非常肥沃适合种水稻",
        options = listOf(
            "Tanah lembah sungai ini sangat subur, cocok menanam padi.",
            "Kurangi makanan tinggi gula efektif mencegah obesitas.",
            "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
            "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri."
        )
    ),

    Exercise(
        id = "u218_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 条 裤子 腰围 有点 肥 需要 系 皮带",
        targetPinyin = "Zhè tiáo kùzi yāowéi yǒudiǎn féi xūyào jì pídài",
        targetTranslation = "Lingkar pinggang celana ini agak longgar, perlu pakai ikat pinggang.",
        correctAnswer = "Lingkar pinggang celana ini agak longgar, perlu pakai ikat pinggang.",
        illustrationRes = 0,
        audioToSpeak = "这条裤子腰围有点肥需要系皮带",
        options = listOf(
            "Lingkar pinggang celana ini agak longgar, perlu pakai ikat pinggang.",
            "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
            "Di musim dingin yang membeku bunga plum tetap mekar gagah.",
            "Akhir pekan produk tani segar di pasar tradisional sangat diminati."
        )
    ),

    Exercise(
        id = "u218_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tanah lembah sungai ini sangat subur, cocok menanam padi.",
        targetHanzi = "这 片 河谷 土地 非常 肥沃 适合 种 水稻",
        targetPinyin = "Zhè piàn hégǔ tǔdì fēicháng féiwò shìhé zhòng shuǐdào",
        wordChips = listOf("种:zhòng", "水稻:shuǐdào", "片:piàn", "肥沃:féiwò", "河谷:hégǔ", "土地:tǔdì", "非常:fēicháng", "这:Zhè", "适合:shìhé"),
        correctAnswer = "这,片,河谷,土地,非常,肥沃,适合,种,水稻",
        illustrationRes = 0,
        audioToSpeak = "这片河谷土地非常肥沃适合种水稻"
    ),

    Exercise(
        id = "u218_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lingkar pinggang celana ini agak longgar, perlu pakai ikat pinggang.",
        targetHanzi = "这 条 裤子 腰围 有点 肥 需要 系 皮带",
        targetPinyin = "Zhè tiáo kùzi yāowéi yǒudiǎn féi xūyào jì pídài",
        wordChips = listOf("肥:féi", "需要:xūyào", "系:jì", "这:Zhè", "裤子:kùzi", "皮带:pídài", "腰围:yāowéi", "条:tiáo", "有点:yǒudiǎn"),
        correctAnswer = "这,条,裤子,腰围,有点,肥,需要,系,皮带",
        audioToSpeak = "这条裤子腰围有点肥需要系皮带"
    )
)

val bab218Stage2Part2Exercises = listOf(
    Exercise(
        id = "u218_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肥",
        targetPinyin = "féi",
        targetTranslation = "subur / berlemak / longgar",
        correctAnswer = "subur / berlemak / longgar",
        audioToSpeak = "肥",
        pictureOptions = listOf(
            PictureOption("u218_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u218_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u218_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u218_s2_p2_opt1_1", "subur / berlemak / longgar", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u218_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肥胖",
        targetPinyin = "féipàng",
        targetTranslation = "obesitas / kegemukan",
        correctAnswer = "obesitas / kegemukan",
        audioToSpeak = "肥胖",
        pictureOptions = listOf(
            PictureOption("u218_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u218_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u218_s2_p2_opt2_1", "obesitas / kegemukan", "", R.drawable.art_med_headache, true),
            PictureOption("u218_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u218_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肥沃",
        targetPinyin = "féiwò",
        targetTranslation = "subur (tanah)",
        correctAnswer = "subur (tanah)",
        audioToSpeak = "肥沃",
        pictureOptions = listOf(
            PictureOption("u218_s2_p2_q3_pc1_opt1", "subur (tanah)", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u218_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u218_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s2_p2_m3_1", "肥沃", "féiwò", "subur (tanah)"),
            MatchPairItem("u218_s2_p2_m3_2", "肥", "féi", "subur / berlemak / longgar"),
            MatchPairItem("u218_s2_p2_m3_3", "肥胖", "féipàng", "obesitas / kegemukan")
        )
    ),

    Exercise(
        id = "u218_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "subur / berlemak / longgar",
        sentenceWithBlank = "肥 (________)",
        targetHanzi = "肥",
        targetPinyin = "féi",
        correctAnswer = "fei",
        keyboardKeys = listOf("f", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "肥"
    ),

    Exercise(
        id = "u218_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obesitas / kegemukan",
        sentenceWithBlank = "肥胖 (________)",
        targetHanzi = "肥胖",
        targetPinyin = "féipàng",
        correctAnswer = "feipang",
        keyboardKeys = listOf("f", "e", "i", "p", "a", "n", "g", "o", "u", "h", "s", "t"),
        audioToSpeak = "肥胖"
    ),

    Exercise(
        id = "u218_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "少 吃 高糖 食物 可以 有效 预防 肥胖",
        targetPinyin = "Shǎo chī gāotáng shíwù kěyǐ yǒuxiào yùfáng féipàng",
        targetTranslation = "Kurangi makanan tinggi gula efektif mencegah obesitas.",
        correctAnswer = "Kurangi makanan tinggi gula efektif mencegah obesitas.",
        audioToSpeak = "少吃高糖食物可以有效预防肥胖",
        options = listOf(
            "Kurangi makanan tinggi gula efektif mencegah obesitas.",
            "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
            "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
            "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan."
        )
    ),

    Exercise(
        id = "u218_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "给 花盆 施 点 有机 肥 花 会 开 得 更 旺",
        targetPinyin = "Gěi huāpén shī diǎn yǒujī féi huā huì kāi de gèng wàng",
        targetTranslation = "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
        correctAnswer = "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
        illustrationRes = 0,
        audioToSpeak = "给花盆施点有机肥花会开得更旺",
        options = listOf(
            "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
            "Di musim dingin yang membeku bunga plum tetap mekar gagah.",
            "Akhir pekan produk tani segar di pasar tradisional sangat diminati.",
            "Saya menyimpan resep praktis ini di ponsel."
        )
    ),

    Exercise(
        id = "u218_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kurangi makanan tinggi gula efektif mencegah obesitas.",
        targetHanzi = "少 吃 高糖 食物 可以 有效 预防 肥胖",
        targetPinyin = "Shǎo chī gāotáng shíwù kěyǐ yǒuxiào yùfáng féipàng",
        wordChips = listOf("肥胖:féipàng", "吃:chī", "食物:shíwù", "高糖:gāotáng", "预防:yùfáng", "可以:kěyǐ", "少:Shǎo", "有效:yǒuxiào"),
        correctAnswer = "少,吃,高糖,食物,可以,有效,预防,肥胖",
        illustrationRes = 0,
        audioToSpeak = "少吃高糖食物可以有效预防肥胖"
    ),

    Exercise(
        id = "u218_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
        targetHanzi = "给 花盆 施 点 有机 肥 花 会 开 得 更 旺",
        targetPinyin = "Gěi huāpén shī diǎn yǒujī féi huā huì kāi de gèng wàng",
        wordChips = listOf("给:Gěi", "开:kāi", "花盆:huāpén", "花:huā", "旺:wàng", "更:gèng", "会:huì", "点:diǎn", "肥:féi", "得:de", "施:shī", "有机:yǒujī"),
        correctAnswer = "给,花盆,施,点,有机,肥,花,会,开,得,更,旺",
        audioToSpeak = "给花盆施点有机肥花会开得更旺"
    )
)
