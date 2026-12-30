package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab218Stage1Part1Exercises = listOf(
    Exercise(
        id = "u218_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋天到了金黄色的农田一望无际",
        targetPinyin = "Qiūtiān dàole jīnhuángsè de nóngtián yíwàngwújì",
        targetTranslation = "Musim gugur tiba, sawah keemasan terbentang tak berujung.",
        dialogueSpeakerText = "健康的土壤才能种出优质的庄稼",
        dialogueSpeakerPinyin = "Jiànkāng de tǔrǎng cáinéng zhòng chū yōuzhì de zhuāngjia",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一望无际:yíwàngwújì", "到了:dàole", "金黄色:jīnhuángsè", "的:de", "秋天:Qiūtiān", "农田:nóngtián"),
        correctAnswer = "秋天,到了,金黄色,的,农田,一望无际",
        audioToSpeak = "秋天到了金黄色的农田一望无际"
    ),
    Exercise(
        id = "u218_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "健康的土壤才能种出优质的庄稼",
        targetPinyin = "Jiànkāng de tǔrǎng cáinéng zhòng chū yōuzhì de zhuāngjia",
        targetTranslation = "Tanah yang sehat baru bisa menumbuhkan tanaman berkualitas.",
        dialogueSpeakerText = "秋天到了金黄色的农田一望无际",
        dialogueSpeakerPinyin = "Qiūtiān dàole jīnhuángsè de nóngtián yíwàngwújì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("庄稼:zhuāngjia", "土壤:tǔrǎng", "出:chū", "的:de", "种:zhòng", "才能:cáinéng", "优质:yōuzhì", "健康:Jiànkāng", "的:de"),
        correctAnswer = "健康,的,土壤,才能,种,出,优质,的,庄稼",
        audioToSpeak = "健康的土壤才能种出优质的庄稼"
    ),
    Exercise(
        id = "u218_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋天到了金黄色的农田一望无际",
        targetPinyin = "Qiūtiān dàole jīnhuángsè de nóngtián yíwàngwújì",
        targetTranslation = "Musim gugur tiba, sawah keemasan terbentang tak berujung.",
        sentenceWithBlank = "____ 到了 金黄色 的 农田 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋天:Qiūtiān", "一望无际:yíwàngwújì", "到了:dàole", "金黄色:jīnhuángsè"),
        correctAnswer = "秋天,一望无际",
        audioToSpeak = "秋天到了金黄色的农田一望无际"
    ),
    Exercise(
        id = "u218_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "健康的土壤才能种出优质的庄稼",
        targetPinyin = "Jiànkāng de tǔrǎng cáinéng zhòng chū yōuzhì de zhuāngjia",
        targetTranslation = "Tanah yang sehat baru bisa menumbuhkan tanaman berkualitas.",
        sentenceWithBlank = "____ 的 土壤 才能 种 出 优质 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("健康:Jiànkāng", "庄稼:zhuāngjia", "土壤:tǔrǎng", "出:chū"),
        correctAnswer = "健康,庄稼",
        audioToSpeak = "健康的土壤才能种出优质的庄稼"
    ),
    Exercise(
        id = "u218_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农田",
        targetPinyin = "nóngtián",
        targetTranslation = "lahan pertanian / sawah",
        correctAnswer = "lahan pertanian / sawah",
        audioToSpeak = "农田",
        pictureOptions = listOf(
            PictureOption("u218_s1_p1_opt1_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u218_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u218_s1_p1_opt1_1", "lahan pertanian / sawah", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u218_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土壤",
        targetPinyin = "tǔrǎng",
        targetTranslation = "tanah (pertanian)",
        correctAnswer = "tanah (pertanian)",
        audioToSpeak = "土壤",
        pictureOptions = listOf(
            PictureOption("u218_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u218_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u218_s1_p1_opt2_1", "tanah (pertanian)", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u218_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丰收",
        targetPinyin = "fēngshōu",
        targetTranslation = "panen raya / melimpah",
        correctAnswer = "panen raya / melimpah",
        audioToSpeak = "丰收",
        pictureOptions = listOf(
            PictureOption("u218_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u218_s1_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u218_s1_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u218_s1_p1_q3_pc1_opt4", "panen raya / melimpah", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u218_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s1_p1_m3_1", "农田", "nóngtián", "lahan pertanian / sawah"),
            MatchPairItem("u218_s1_p1_m3_2", "土壤", "tǔrǎng", "tanah (pertanian)"),
            MatchPairItem("u218_s1_p1_m3_3", "丰收", "fēngshōu", "panen raya / melimpah")
        )
    ),

    Exercise(
        id = "u218_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lahan pertanian / sawah",
        sentenceWithBlank = "农田 (________)",
        targetHanzi = "农田",
        targetPinyin = "nóngtián",
        correctAnswer = "nongtian",
        keyboardKeys = listOf("n", "o", "g", "t", "i", "a", "e", "u", "h", "s", "l", "m"),
        audioToSpeak = "农田"
    ),

    Exercise(
        id = "u218_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah (pertanian)",
        sentenceWithBlank = "土壤 (________)",
        targetHanzi = "土壤",
        targetPinyin = "tǔrǎng",
        correctAnswer = "turang",
        keyboardKeys = listOf("t", "u", "r", "a", "n", "g", "e", "i", "o", "h", "s", "l"),
        audioToSpeak = "土壤"
    ),

    Exercise(
        id = "u218_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 到了 金黄色 的 农田 一望无际",
        targetPinyin = "Qiūtiān dàole jīnhuángsè de nóngtián yíwàngwújì",
        targetTranslation = "Musim gugur tiba, sawah keemasan terbentang tak berujung.",
        correctAnswer = "Musim gugur tiba, sawah keemasan terbentang tak berujung.",
        audioToSpeak = "秋天到了金黄色的农田一望无际",
        options = listOf(
            "Musim gugur tiba, sawah keemasan terbentang tak berujung.",
            "Tanah lembah sungai ini sangat subur, cocok menanam padi.",
            "Lingkar pinggang celana ini agak longgar, perlu pakai ikat pinggang.",
            "Kurangi makanan tinggi gula efektif mencegah obesitas."
        )
    ),

    Exercise(
        id = "u218_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "健康 的 土壤 才能 种 出 优质 的 庄稼",
        targetPinyin = "Jiànkāng de tǔrǎng cáinéng zhòng chū yōuzhì de zhuāngjia",
        targetTranslation = "Tanah yang sehat baru bisa menumbuhkan tanaman berkualitas.",
        correctAnswer = "Tanah yang sehat baru bisa menumbuhkan tanaman berkualitas.",
        illustrationRes = 0,
        audioToSpeak = "健康的土壤才能种出优质的庄稼",
        options = listOf(
            "Tanah yang sehat baru bisa menumbuhkan tanaman berkualitas.",
            "Kurangi makanan tinggi gula efektif mencegah obesitas.",
            "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
            "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri."
        )
    ),

    Exercise(
        id = "u218_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur tiba, sawah keemasan terbentang tak berujung.",
        targetHanzi = "秋天 到了 金黄色 的 农田 一望无际",
        targetPinyin = "Qiūtiān dàole jīnhuángsè de nóngtián yíwàngwújì",
        wordChips = listOf("一望无际:yíwàngwújì", "到了:dàole", "金黄色:jīnhuángsè", "的:de", "秋天:Qiūtiān", "农田:nóngtián"),
        correctAnswer = "秋天,到了,金黄色,的,农田,一望无际",
        illustrationRes = 0,
        audioToSpeak = "秋天到了金黄色的农田一望无际"
    ),

    Exercise(
        id = "u218_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanah yang sehat baru bisa menumbuhkan tanaman berkualitas.",
        targetHanzi = "健康 的 土壤 才能 种 出 优质 的 庄稼",
        targetPinyin = "Jiànkāng de tǔrǎng cáinéng zhòng chū yōuzhì de zhuāngjia",
        wordChips = listOf("庄稼:zhuāngjia", "土壤:tǔrǎng", "出:chū", "的:de", "种:zhòng", "才能:cáinéng", "优质:yōuzhì", "健康:Jiànkāng", "的:de"),
        correctAnswer = "健康,的,土壤,才能,种,出,优质,的,庄稼",
        audioToSpeak = "健康的土壤才能种出优质的庄稼"
    )
)

val bab218Stage1Part2Exercises = listOf(
    Exercise(
        id = "u218_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土壤",
        targetPinyin = "tǔrǎng",
        targetTranslation = "tanah (pertanian)",
        correctAnswer = "tanah (pertanian)",
        audioToSpeak = "土壤",
        pictureOptions = listOf(
            PictureOption("u218_s1_p2_opt1_1", "tanah (pertanian)", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u218_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u218_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u218_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丰收",
        targetPinyin = "fēngshōu",
        targetTranslation = "panen raya / melimpah",
        correctAnswer = "panen raya / melimpah",
        audioToSpeak = "丰收",
        pictureOptions = listOf(
            PictureOption("u218_s1_p2_opt2_1", "panen raya / melimpah", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u218_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u218_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u218_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农田",
        targetPinyin = "nóngtián",
        targetTranslation = "lahan pertanian / sawah",
        correctAnswer = "lahan pertanian / sawah",
        audioToSpeak = "农田",
        pictureOptions = listOf(
            PictureOption("u218_s1_p2_q3_pc1_opt2", "lahan pertanian / sawah", "", R.drawable.art_nature_flower, true),
            PictureOption("u218_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u218_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s1_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u218_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s1_p2_m3_1", "农田", "nóngtián", "lahan pertanian / sawah"),
            MatchPairItem("u218_s1_p2_m3_2", "土壤", "tǔrǎng", "tanah (pertanian)"),
            MatchPairItem("u218_s1_p2_m3_3", "丰收", "fēngshōu", "panen raya / melimpah")
        )
    ),

    Exercise(
        id = "u218_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah (pertanian)",
        sentenceWithBlank = "土壤 (________)",
        targetHanzi = "土壤",
        targetPinyin = "tǔrǎng",
        correctAnswer = "turang",
        keyboardKeys = listOf("t", "u", "r", "a", "n", "g", "e", "i", "o", "h", "s", "l"),
        audioToSpeak = "土壤"
    ),

    Exercise(
        id = "u218_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panen raya / melimpah",
        sentenceWithBlank = "丰收 (________)",
        targetHanzi = "丰收",
        targetPinyin = "fēngshōu",
        correctAnswer = "fengshou",
        keyboardKeys = listOf("f", "e", "n", "g", "s", "h", "o", "u", "a", "i", "t", "l"),
        audioToSpeak = "丰收"
    ),

    Exercise(
        id = "u218_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 风调雨顺 农民 们 迎来 了 大 丰收",
        targetPinyin = "Jīnnián fēngtiáoyǔshùn nóngmín men yínglái le dà fēngshōu",
        targetTranslation = "Tahun ini cuaca mendukung, para petani menyambut panen raya.",
        correctAnswer = "Tahun ini cuaca mendukung, para petani menyambut panen raya.",
        audioToSpeak = "今年风调雨顺农民们迎来了大丰收",
        options = listOf(
            "Tahun ini cuaca mendukung, para petani menyambut panen raya.",
            "Lingkar pinggang celana ini agak longgar, perlu pakai ikat pinggang.",
            "Kurangi makanan tinggi gula efektif mencegah obesitas.",
            "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur."
        )
    ),

    Exercise(
        id = "u218_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现代 灌溉 技术 让 农田 产量 提高 了 很多",
        targetPinyin = "Xiàndài guàngài jìshù ràng nóngtián chǎnliàng tígāo le hěnduō",
        targetTranslation = "Teknologi irigasi modern meningkatkan hasil sawah secara signifikan.",
        correctAnswer = "Teknologi irigasi modern meningkatkan hasil sawah secara signifikan.",
        illustrationRes = 0,
        audioToSpeak = "现代灌溉技术让农田产量提高了很多",
        options = listOf(
            "Teknologi irigasi modern meningkatkan hasil sawah secara signifikan.",
            "Beri sedikit pupuk organik pada pot agar bunga mekar lebih subur.",
            "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri.",
            "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan."
        )
    ),

    Exercise(
        id = "u218_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini cuaca mendukung, para petani menyambut panen raya.",
        targetHanzi = "今年 风调雨顺 农民 们 迎来 了 大 丰收",
        targetPinyin = "Jīnnián fēngtiáoyǔshùn nóngmín men yínglái le dà fēngshōu",
        wordChips = listOf("农民:nóngmín", "们:men", "迎来:yínglái", "丰收:fēngshōu", "大:dà", "了:le", "风调雨顺:fēngtiáoyǔshùn", "今年:Jīnnián"),
        correctAnswer = "今年,风调雨顺,农民,们,迎来,了,大,丰收",
        illustrationRes = 0,
        audioToSpeak = "今年风调雨顺农民们迎来了大丰收"
    ),

    Exercise(
        id = "u218_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknologi irigasi modern meningkatkan hasil sawah secara signifikan.",
        targetHanzi = "现代 灌溉 技术 让 农田 产量 提高 了 很多",
        targetPinyin = "Xiàndài guàngài jìshù ràng nóngtián chǎnliàng tígāo le hěnduō",
        wordChips = listOf("让:ràng", "灌溉:guàngài", "现代:Xiàndài", "农田:nóngtián", "很多:hěnduō", "技术:jìshù", "提高:tígāo", "了:le", "产量:chǎnliàng"),
        correctAnswer = "现代,灌溉,技术,让,农田,产量,提高,了,很多",
        audioToSpeak = "现代灌溉技术让农田产量提高了很多"
    )
)
