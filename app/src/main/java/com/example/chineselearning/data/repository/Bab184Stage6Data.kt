package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage6Part1Exercises = listOf(
    Exercise(
        id = "u184_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们班大多是女生。",
        targetPinyin = "Wǒmen bān dàduō shì nǚshēng.",
        targetTranslation = "Kelas kami sebagian besar perempuan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("班:bān", "女生。:nǚshēng.", "大多:dàduō", "是:shì", "我们:Wǒmen"),
        correctAnswer = "我们,班,大多,是,女生。",
        audioToSpeak = "我们班大多是女生。"
    ),
    Exercise(
        id = "u184_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公园里游客众多。",
        targetPinyin = "Gōngyuán lǐ yóukè zhòngduō.",
        targetTranslation = "Di taman pengunjungnya sangat banyak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("游客:yóukè", "公园:Gōngyuán", "众多。:zhòngduō.", "里:lǐ"),
        correctAnswer = "公园,里,游客,众多。",
        audioToSpeak = "公园里游客众多。"
    ),
    Exercise(
        id = "u184_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们班大多是女生。",
        targetPinyin = "Wǒmen bān dàduō shì nǚshēng.",
        targetTranslation = "Kelas kami sebagian besar perempuan.",
        sentenceWithBlank = "____ 班 大多 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "女生。:nǚshēng.", "班:bān", "大多:dàduō"),
        correctAnswer = "我们,女生。",
        audioToSpeak = "我们班大多是女生。"
    ),
    Exercise(
        id = "u184_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公园里游客众多。",
        targetPinyin = "Gōngyuán lǐ yóukè zhòngduō.",
        targetTranslation = "Di taman pengunjungnya sangat banyak.",
        sentenceWithBlank = "____ 里 游客 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公园:Gōngyuán", "众多。:zhòngduō.", "游客:yóukè", "里:lǐ"),
        correctAnswer = "公园,众多。",
        audioToSpeak = "公园里游客众多。"
    ),
    Exercise(
        id = "u184_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大多",
        targetPinyin = "dàduō",
        targetTranslation = "sebagian besar, kebanyakan",
        correctAnswer = "sebagian besar, kebanyakan",
        audioToSpeak = "大多",
        pictureOptions = listOf(
            PictureOption("u184_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u184_s6_p1_opt1_1", "sebagian besar, kebanyakan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u184_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u184_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u184_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大批",
        targetPinyin = "dàpī",
        targetTranslation = "dalam jumlah besar",
        correctAnswer = "dalam jumlah besar",
        audioToSpeak = "大批",
        pictureOptions = listOf(
            PictureOption("u184_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u184_s6_p1_opt2_1", "dalam jumlah besar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u184_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u184_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众多",
        targetPinyin = "zhòngduō",
        targetTranslation = "sangat banyak, berlimpah",
        correctAnswer = "sangat banyak, berlimpah",
        audioToSpeak = "众多",
        pictureOptions = listOf(
            PictureOption("u184_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u184_s6_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u184_s6_p1_q3_pc1_opt2", "sangat banyak, berlimpah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u184_s6_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u184_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s6_p1_m3_1", "大多", "dàduō", "sebagian besar, kebanyakan"),
            MatchPairItem("u184_s6_p1_m3_2", "大批", "dàpī", "dalam jumlah besar"),
            MatchPairItem("u184_s6_p1_m3_3", "众多", "zhòngduō", "sangat banyak, berlimpah")
        )
    ),

    Exercise(
        id = "u184_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagian besar, kebanyakan",
        sentenceWithBlank = "大多 (________)",
        targetHanzi = "大多",
        targetPinyin = "dàduō",
        correctAnswer = "daduo",
        keyboardKeys = listOf("d", "a", "u", "o", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "大多"
    ),

    Exercise(
        id = "u184_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam jumlah besar",
        sentenceWithBlank = "大批 (________)",
        targetHanzi = "大批",
        targetPinyin = "dàpī",
        correctAnswer = "dapi",
        keyboardKeys = listOf("d", "a", "p", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大批"
    ),

    Exercise(
        id = "u184_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班 大多 是 女生。",
        targetPinyin = "Wǒmen bān dàduō shì nǚshēng.",
        targetTranslation = "Kelas kami sebagian besar perempuan.",
        correctAnswer = "Kelas kami sebagian besar perempuan.",
        audioToSpeak = "我们班大多是女生。",
        options = listOf(
            "Kelas kami sebagian besar perempuan.",
            "Lingkungan di sini sangat indah.",
            "Ketinggian gunung ini adalah seribu meter.",
            "Tarian yang ia bawakan sangat anggun."
        )
    ),

    Exercise(
        id = "u184_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公园 里 游客 众多。",
        targetPinyin = "Gōngyuán lǐ yóukè zhòngduō.",
        targetTranslation = "Di taman pengunjungnya sangat banyak.",
        correctAnswer = "Di taman pengunjungnya sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "公园里游客众多。",
        options = listOf(
            "Di taman pengunjungnya sangat banyak.",
            "Kelas kami sebagian besar perempuan.",
            "Saat liburan, rombongan besar wisatawan datang ke sini.",
            "Sebagian besar toko di sini buka pukul delapan."
        )
    ),

    Exercise(
        id = "u184_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelas kami sebagian besar perempuan.",
        targetHanzi = "我们 班 大多 是 女生。",
        targetPinyin = "Wǒmen bān dàduō shì nǚshēng.",
        wordChips = listOf("班:bān", "女生。:nǚshēng.", "大多:dàduō", "是:shì", "我们:Wǒmen"),
        correctAnswer = "我们,班,大多,是,女生。",
        illustrationRes = 0,
        audioToSpeak = "我们班大多是女生。"
    ),

    Exercise(
        id = "u184_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di taman pengunjungnya sangat banyak.",
        targetHanzi = "公园 里 游客 众多。",
        targetPinyin = "Gōngyuán lǐ yóukè zhòngduō.",
        wordChips = listOf("游客:yóukè", "公园:Gōngyuán", "众多。:zhòngduō.", "里:lǐ"),
        correctAnswer = "公园,里,游客,众多。",
        audioToSpeak = "公园里游客众多。"
    )
)

val bab184Stage6Part2Exercises = listOf(
    Exercise(
        id = "u184_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大批",
        targetPinyin = "dàpī",
        targetTranslation = "dalam jumlah besar",
        correctAnswer = "dalam jumlah besar",
        audioToSpeak = "大批",
        pictureOptions = listOf(
            PictureOption("u184_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u184_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u184_s6_p2_opt1_1", "dalam jumlah besar", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u184_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众多",
        targetPinyin = "zhòngduō",
        targetTranslation = "sangat banyak, berlimpah",
        correctAnswer = "sangat banyak, berlimpah",
        audioToSpeak = "众多",
        pictureOptions = listOf(
            PictureOption("u184_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u184_s6_p2_opt2_1", "sangat banyak, berlimpah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u184_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u184_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u184_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大多",
        targetPinyin = "dàduō",
        targetTranslation = "sebagian besar, kebanyakan",
        correctAnswer = "sebagian besar, kebanyakan",
        audioToSpeak = "大多",
        pictureOptions = listOf(
            PictureOption("u184_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u184_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u184_s6_p2_q3_pc1_opt3", "sebagian besar, kebanyakan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u184_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u184_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s6_p2_m3_1", "大多", "dàduō", "sebagian besar, kebanyakan"),
            MatchPairItem("u184_s6_p2_m3_2", "大批", "dàpī", "dalam jumlah besar"),
            MatchPairItem("u184_s6_p2_m3_3", "众多", "zhòngduō", "sangat banyak, berlimpah")
        )
    ),

    Exercise(
        id = "u184_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam jumlah besar",
        sentenceWithBlank = "大批 (________)",
        targetHanzi = "大批",
        targetPinyin = "dàpī",
        correctAnswer = "dapi",
        keyboardKeys = listOf("d", "a", "p", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大批"
    ),

    Exercise(
        id = "u184_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat banyak, berlimpah",
        sentenceWithBlank = "众多 (________)",
        targetHanzi = "众多",
        targetPinyin = "zhòngduō",
        correctAnswer = "zhongduo",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "u", "a", "e", "i", "s", "t"),
        audioToSpeak = "众多"
    ),

    Exercise(
        id = "u184_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "假期 大批 游客 来 这 里。",
        targetPinyin = "Jiàqī dàpī yóukè lái zhè lǐ.",
        targetTranslation = "Saat liburan, rombongan besar wisatawan datang ke sini.",
        correctAnswer = "Saat liburan, rombongan besar wisatawan datang ke sini.",
        audioToSpeak = "假期大批游客来这里。",
        options = listOf(
            "Saat liburan, rombongan besar wisatawan datang ke sini.",
            "Ketinggian gunung ini adalah seribu meter.",
            "Tarian yang ia bawakan sangat anggun.",
            "Ia kekurangan pengalaman kerja."
        )
    ),

    Exercise(
        id = "u184_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 里 大多 商店 八点 开门。",
        targetPinyin = "Zhè lǐ dàduō shāngdiàn bādiǎn kāimén.",
        targetTranslation = "Sebagian besar toko di sini buka pukul delapan.",
        correctAnswer = "Sebagian besar toko di sini buka pukul delapan.",
        illustrationRes = 0,
        audioToSpeak = "这里大多商店八点开门。",
        options = listOf(
            "Sebagian besar toko di sini buka pukul delapan.",
            "Di taman pengunjungnya sangat banyak.",
            "Saat liburan, rombongan besar wisatawan datang ke sini.",
            "Cuaca perlahan-lahan menjadi dingin."
        )
    ),

    Exercise(
        id = "u184_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat liburan, rombongan besar wisatawan datang ke sini.",
        targetHanzi = "假期 大批 游客 来 这 里。",
        targetPinyin = "Jiàqī dàpī yóukè lái zhè lǐ.",
        wordChips = listOf("这:zhè", "假期:Jiàqī", "大批:dàpī", "游客:yóukè", "里。:lǐ.", "来:lái"),
        correctAnswer = "假期,大批,游客,来,这,里。",
        illustrationRes = 0,
        audioToSpeak = "假期大批游客来这里。"
    ),

    Exercise(
        id = "u184_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebagian besar toko di sini buka pukul delapan.",
        targetHanzi = "这 里 大多 商店 八点 开门。",
        targetPinyin = "Zhè lǐ dàduō shāngdiàn bādiǎn kāimén.",
        wordChips = listOf("商店:shāngdiàn", "大多:dàduō", "这:Zhè", "里:lǐ", "八点:bādiǎn", "开门。:kāimén."),
        correctAnswer = "这,里,大多,商店,八点,开门。",
        audioToSpeak = "这里大多商店八点开门。"
    )
)
