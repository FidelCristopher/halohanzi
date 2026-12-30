package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab196Stage6Part1Exercises = listOf(
    Exercise(
        id = "u196_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座城市成功承办了国际运动会",
        targetPinyin = "Zhè zuò chéngshì chénggōng chéngbàn le guójì yùndònghuì",
        targetTranslation = "Kota ini sukses menyelenggarakan pesta olahraga internasional.",
        dialogueSpeakerText = "任何粗心都可能付出沉重的代价",
        dialogueSpeakerPinyin = "Rènhé cūxīn dōu kěnéng fùchū chénzhòng de dàijià",
        dialogueBlankIsFirst = true,
        wordChips = listOf("座:zuò", "运动会:yùndònghuì", "国际:guójì", "了:le", "承办:chéngbàn", "城市:chéngshì", "成功:chénggōng", "这:Zhè"),
        correctAnswer = "这,座,城市,成功,承办,了,国际,运动会",
        audioToSpeak = "这座城市成功承办了国际运动会"
    ),
    Exercise(
        id = "u196_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "任何粗心都可能付出沉重的代价",
        targetPinyin = "Rènhé cūxīn dōu kěnéng fùchū chénzhòng de dàijià",
        targetTranslation = "Kecerobohan apa pun bisa berujung pengorbanan berat.",
        dialogueSpeakerText = "这座城市成功承办了国际运动会",
        dialogueSpeakerPinyin = "Zhè zuò chéngshì chénggōng chéngbàn le guójì yùndònghuì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("付出:fùchū", "都:dōu", "的:de", "沉重:chénzhòng", "粗心:cūxīn", "可能:kěnéng", "代价:dàijià", "任何:Rènhé"),
        correctAnswer = "任何,粗心,都,可能,付出,沉重,的,代价",
        audioToSpeak = "任何粗心都可能付出沉重的代价"
    ),
    Exercise(
        id = "u196_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座城市成功承办了国际运动会",
        targetPinyin = "Zhè zuò chéngshì chénggōng chéngbàn le guójì yùndònghuì",
        targetTranslation = "Kota ini sukses menyelenggarakan pesta olahraga internasional.",
        sentenceWithBlank = "____ 座 城市 成功 承办 了 国际 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "运动会:yùndònghuì", "座:zuò", "国际:guójì"),
        correctAnswer = "这,运动会",
        audioToSpeak = "这座城市成功承办了国际运动会"
    ),
    Exercise(
        id = "u196_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "任何粗心都可能付出沉重的代价",
        targetPinyin = "Rènhé cūxīn dōu kěnéng fùchū chénzhòng de dàijià",
        targetTranslation = "Kecerobohan apa pun bisa berujung pengorbanan berat.",
        sentenceWithBlank = "____ 粗心 都 可能 付出 沉重 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("任何:Rènhé", "代价:dàijià", "付出:fùchū", "都:dōu"),
        correctAnswer = "任何,代价",
        audioToSpeak = "任何粗心都可能付出沉重的代价"
    ),
    Exercise(
        id = "u196_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承办",
        targetPinyin = "chéngbàn",
        targetTranslation = "menyelenggarakan",
        correctAnswer = "menyelenggarakan",
        audioToSpeak = "承办",
        pictureOptions = listOf(
            PictureOption("u196_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u196_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u196_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u196_s6_p1_opt1_1", "menyelenggarakan", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u196_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代价",
        targetPinyin = "dàijià",
        targetTranslation = "harga yang harus dibayar",
        correctAnswer = "harga yang harus dibayar",
        audioToSpeak = "代价",
        pictureOptions = listOf(
            PictureOption("u196_s6_p1_opt2_1", "harga yang harus dibayar", "", R.drawable.art_yuan_currency, true),
            PictureOption("u196_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u196_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u196_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u196_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "王子",
        targetPinyin = "wángzǐ",
        targetTranslation = "pangeran",
        correctAnswer = "pangeran",
        audioToSpeak = "王子",
        pictureOptions = listOf(
            PictureOption("u196_s6_p1_q3_pc1_opt4", "pangeran", "", R.drawable.art_child_boy, true),
            PictureOption("u196_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u196_s6_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u196_s6_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u196_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s6_p1_m3_1", "承办", "chéngbàn", "menyelenggarakan"),
            MatchPairItem("u196_s6_p1_m3_2", "代价", "dàijià", "harga yang harus dibayar"),
            MatchPairItem("u196_s6_p1_m3_3", "王子", "wángzǐ", "pangeran")
        )
    ),

    Exercise(
        id = "u196_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelenggarakan",
        sentenceWithBlank = "承办 (________)",
        targetHanzi = "承办",
        targetPinyin = "chéngbàn",
        correctAnswer = "chengban",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "b", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "承办"
    ),

    Exercise(
        id = "u196_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga yang harus dibayar",
        sentenceWithBlank = "代价 (________)",
        targetHanzi = "代价",
        targetPinyin = "dàijià",
        correctAnswer = "daijia",
        keyboardKeys = listOf("d", "a", "i", "j", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "代价"
    ),

    Exercise(
        id = "u196_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 城市 成功 承办 了 国际 运动会",
        targetPinyin = "Zhè zuò chéngshì chénggōng chéngbàn le guójì yùndònghuì",
        targetTranslation = "Kota ini sukses menyelenggarakan pesta olahraga internasional.",
        correctAnswer = "Kota ini sukses menyelenggarakan pesta olahraga internasional.",
        audioToSpeak = "这座城市成功承办了国际运动会",
        options = listOf(
            "Kota ini sukses menyelenggarakan pesta olahraga internasional.",
            "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
            "Keponakan laki-laki saya tahun ini masuk kelas satu SD.",
            "Sabtu saya mau mengajak keponakan ke toko buku anak."
        )
    ),

    Exercise(
        id = "u196_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "任何 粗心 都 可能 付出 沉重 的 代价",
        targetPinyin = "Rènhé cūxīn dōu kěnéng fùchū chénzhòng de dàijià",
        targetTranslation = "Kecerobohan apa pun bisa berujung pengorbanan berat.",
        correctAnswer = "Kecerobohan apa pun bisa berujung pengorbanan berat.",
        illustrationRes = 0,
        audioToSpeak = "任何粗心都可能付出沉重的代价",
        options = listOf(
            "Kecerobohan apa pun bisa berujung pengorbanan berat.",
            "Kota ini sukses menyelenggarakan pesta olahraga internasional.",
            "Pangeran dalam dongeng itu berani dan baik hati.",
            "Demi mewujudkan mimpi dia membayar harga yang besar."
        )
    ),

    Exercise(
        id = "u196_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini sukses menyelenggarakan pesta olahraga internasional.",
        targetHanzi = "这 座 城市 成功 承办 了 国际 运动会",
        targetPinyin = "Zhè zuò chéngshì chénggōng chéngbàn le guójì yùndònghuì",
        wordChips = listOf("座:zuò", "运动会:yùndònghuì", "国际:guójì", "了:le", "承办:chéngbàn", "城市:chéngshì", "成功:chénggōng", "这:Zhè"),
        correctAnswer = "这,座,城市,成功,承办,了,国际,运动会",
        illustrationRes = 0,
        audioToSpeak = "这座城市成功承办了国际运动会"
    ),

    Exercise(
        id = "u196_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kecerobohan apa pun bisa berujung pengorbanan berat.",
        targetHanzi = "任何 粗心 都 可能 付出 沉重 的 代价",
        targetPinyin = "Rènhé cūxīn dōu kěnéng fùchū chénzhòng de dàijià",
        wordChips = listOf("付出:fùchū", "都:dōu", "的:de", "沉重:chénzhòng", "粗心:cūxīn", "可能:kěnéng", "代价:dàijià", "任何:Rènhé"),
        correctAnswer = "任何,粗心,都,可能,付出,沉重,的,代价",
        audioToSpeak = "任何粗心都可能付出沉重的代价"
    )
)

val bab196Stage6Part2Exercises = listOf(
    Exercise(
        id = "u196_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代价",
        targetPinyin = "dàijià",
        targetTranslation = "harga yang harus dibayar",
        correctAnswer = "harga yang harus dibayar",
        audioToSpeak = "代价",
        pictureOptions = listOf(
            PictureOption("u196_s6_p2_opt1_1", "harga yang harus dibayar", "", R.drawable.art_yuan_currency, true),
            PictureOption("u196_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u196_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u196_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u196_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "王子",
        targetPinyin = "wángzǐ",
        targetTranslation = "pangeran",
        correctAnswer = "pangeran",
        audioToSpeak = "王子",
        pictureOptions = listOf(
            PictureOption("u196_s6_p2_opt2_1", "pangeran", "", R.drawable.art_child_boy, true),
            PictureOption("u196_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u196_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u196_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u196_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承办",
        targetPinyin = "chéngbàn",
        targetTranslation = "menyelenggarakan",
        correctAnswer = "menyelenggarakan",
        audioToSpeak = "承办",
        pictureOptions = listOf(
            PictureOption("u196_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u196_s6_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u196_s6_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u196_s6_p2_q3_pc1_opt4", "menyelenggarakan", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u196_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s6_p2_m3_1", "承办", "chéngbàn", "menyelenggarakan"),
            MatchPairItem("u196_s6_p2_m3_2", "代价", "dàijià", "harga yang harus dibayar"),
            MatchPairItem("u196_s6_p2_m3_3", "王子", "wángzǐ", "pangeran")
        )
    ),

    Exercise(
        id = "u196_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga yang harus dibayar",
        sentenceWithBlank = "代价 (________)",
        targetHanzi = "代价",
        targetPinyin = "dàijià",
        correctAnswer = "daijia",
        keyboardKeys = listOf("d", "a", "i", "j", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "代价"
    ),

    Exercise(
        id = "u196_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pangeran",
        sentenceWithBlank = "王子 (________)",
        targetHanzi = "王子",
        targetPinyin = "wángzǐ",
        correctAnswer = "wangzi",
        keyboardKeys = listOf("w", "a", "n", "g", "z", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "王子"
    ),

    Exercise(
        id = "u196_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "童话 故事 里 的 王子 勇敢 又 善良",
        targetPinyin = "Tónghuà gùshi lǐ de wángzǐ yǒnggǎn yòu shànliáng",
        targetTranslation = "Pangeran dalam dongeng itu berani dan baik hati.",
        correctAnswer = "Pangeran dalam dongeng itu berani dan baik hati.",
        audioToSpeak = "童话故事里的王子勇敢又善良",
        options = listOf(
            "Pangeran dalam dongeng itu berani dan baik hati.",
            "Keponakan laki-laki saya tahun ini masuk kelas satu SD.",
            "Sabtu saya mau mengajak keponakan ke toko buku anak.",
            "Menunduk melihat ponsel terlalu lama membuat leher pegal."
        )
    ),

    Exercise(
        id = "u196_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 实现 梦想 他 付出 了 很 大 代价",
        targetPinyin = "Wèile shíxiàn mèngxiǎng tā fùchū le hěn dà dàijià",
        targetTranslation = "Demi mewujudkan mimpi dia membayar harga yang besar.",
        correctAnswer = "Demi mewujudkan mimpi dia membayar harga yang besar.",
        illustrationRes = 0,
        audioToSpeak = "为了实现梦想他付出了很大代价",
        options = listOf(
            "Demi mewujudkan mimpi dia membayar harga yang besar.",
            "Kecerobohan apa pun bisa berujung pengorbanan berat.",
            "Pangeran dalam dongeng itu berani dan baik hati.",
            "Roda koper rusak, harus segera diperbaiki."
        )
    ),

    Exercise(
        id = "u196_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pangeran dalam dongeng itu berani dan baik hati.",
        targetHanzi = "童话 故事 里 的 王子 勇敢 又 善良",
        targetPinyin = "Tónghuà gùshi lǐ de wángzǐ yǒnggǎn yòu shànliáng",
        wordChips = listOf("故事:gùshi", "王子:wángzǐ", "里:lǐ", "的:de", "童话:Tónghuà", "又:yòu", "善良:shànliáng", "勇敢:yǒnggǎn"),
        correctAnswer = "童话,故事,里,的,王子,勇敢,又,善良",
        illustrationRes = 0,
        audioToSpeak = "童话故事里的王子勇敢又善良"
    ),

    Exercise(
        id = "u196_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi mewujudkan mimpi dia membayar harga yang besar.",
        targetHanzi = "为了 实现 梦想 他 付出 了 很 大 代价",
        targetPinyin = "Wèile shíxiàn mèngxiǎng tā fùchū le hěn dà dàijià",
        wordChips = listOf("付出:fùchū", "代价:dàijià", "很:hěn", "实现:shíxiàn", "他:tā", "为了:Wèile", "大:dà", "梦想:mèngxiǎng", "了:le"),
        correctAnswer = "为了,实现,梦想,他,付出,了,很,大,代价",
        audioToSpeak = "为了实现梦想他付出了很大代价"
    )
)
