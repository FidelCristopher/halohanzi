package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab78Stage7Part1Exercises = listOf(
    Exercise(
        id = "u78_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请给我一张纸巾。",
        targetPinyin = "Qǐng gěi wǒ yìzhāng zhǐjīn.",
        targetTranslation = "Tolong beri saya selembar tisu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "纸巾。:zhǐjīn.", "给:gěi", "一张:yìzhāng", "请:Qǐng"),
        correctAnswer = "请,给,我,一张,纸巾。",
        audioToSpeak = "请给我一张纸巾。"
    ),
    Exercise(
        id = "u78_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你闻这朵花。",
        targetPinyin = "Nǐ wén zhè duǒ huā.",
        targetTranslation = "Ciumlah bunga ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("花。:huā.", "闻:wén", "你:Nǐ", "朵:duǒ", "这:zhè"),
        correctAnswer = "你,闻,这,朵,花。",
        audioToSpeak = "你闻这朵花。"
    ),
    Exercise(
        id = "u78_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请给我一张纸巾。",
        targetPinyin = "Qǐng gěi wǒ yìzhāng zhǐjīn.",
        targetTranslation = "Tolong beri saya selembar tisu.",
        sentenceWithBlank = "____ 给 我 一张 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "纸巾。:zhǐjīn.", "我:wǒ", "给:gěi"),
        correctAnswer = "请,纸巾。",
        audioToSpeak = "请给我一张纸巾。"
    ),
    Exercise(
        id = "u78_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你闻这朵花。",
        targetPinyin = "Nǐ wén zhè duǒ huā.",
        targetTranslation = "Ciumlah bunga ini.",
        sentenceWithBlank = "____ 闻 这 朵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "花。:huā.", "闻:wén", "朵:duǒ"),
        correctAnswer = "你,花。",
        audioToSpeak = "你闻这朵花。"
    ),
    Exercise(
        id = "u78_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闻",
        targetPinyin = "wén",
        targetTranslation = "Mencium aroma",
        correctAnswer = "Mencium aroma",
        audioToSpeak = "闻",
        pictureOptions = listOf(
            PictureOption("u78_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u78_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u78_s7_p1_opt1_1", "Mencium aroma", "", R.drawable.art_body_nose, true),
            PictureOption("u78_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u78_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纸巾",
        targetPinyin = "zhǐjīn",
        targetTranslation = "Tisu / serbet kertas",
        correctAnswer = "Tisu / serbet kertas",
        audioToSpeak = "纸巾",
        pictureOptions = listOf(
            PictureOption("u78_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u78_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u78_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u78_s7_p1_opt2_1", "Tisu / serbet kertas", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u78_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s7_p1_m3_1", "闻", "wén", "Mencium aroma"),
            MatchPairItem("u78_s7_p1_m3_2", "纸巾", "zhǐjīn", "Tisu / serbet kertas")
        )
    ),

    Exercise(
        id = "u78_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencium aroma",
        sentenceWithBlank = "闻 (________)",
        targetHanzi = "闻",
        targetPinyin = "wén",
        correctAnswer = "wen",
        keyboardKeys = listOf("w", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "闻"
    ),

    Exercise(
        id = "u78_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tisu / serbet kertas",
        sentenceWithBlank = "纸巾 (________)",
        targetHanzi = "纸巾",
        targetPinyin = "zhǐjīn",
        correctAnswer = "zhijin",
        keyboardKeys = listOf("z", "h", "i", "j", "n", "a", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "纸巾"
    ),

    Exercise(
        id = "u78_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 一张 纸巾。",
        targetPinyin = "Qǐng gěi wǒ yìzhāng zhǐjīn.",
        targetTranslation = "Tolong beri saya selembar tisu.",
        correctAnswer = "Tolong beri saya selembar tisu.",
        audioToSpeak = "请给我一张纸巾。",
        options = listOf(
            "Tolong beri saya selembar tisu.",
            "Kamu berbuat salah, seharusnya segera meminta maaf.",
            "Kami sudah tiba di tujuan.",
            "Soal ini sangat mudah."
        )
    ),

    Exercise(
        id = "u78_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 闻 这 朵 花。",
        targetPinyin = "Nǐ wén zhè duǒ huā.",
        targetTranslation = "Ciumlah bunga ini.",
        correctAnswer = "Ciumlah bunga ini.",
        illustrationRes = 0,
        audioToSpeak = "你闻这朵花。",
        options = listOf(
            "Ciumlah bunga ini.",
            "Pria ini baru saja lulus kuliah S1.",
            "Tolong beri saya selembar tisu.",
            "Saya mencium aroma harum dari dalam dapur."
        )
    ),

    Exercise(
        id = "u78_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong beri saya selembar tisu.",
        targetHanzi = "请 给 我 一张 纸巾。",
        targetPinyin = "Qǐng gěi wǒ yìzhāng zhǐjīn.",
        wordChips = listOf("我:wǒ", "纸巾。:zhǐjīn.", "给:gěi", "一张:yìzhāng", "请:Qǐng"),
        correctAnswer = "请,给,我,一张,纸巾。",
        illustrationRes = 0,
        audioToSpeak = "请给我一张纸巾。"
    ),

    Exercise(
        id = "u78_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ciumlah bunga ini.",
        targetHanzi = "你 闻 这 朵 花。",
        targetPinyin = "Nǐ wén zhè duǒ huā.",
        wordChips = listOf("花。:huā.", "闻:wén", "你:Nǐ", "朵:duǒ", "这:zhè"),
        correctAnswer = "你,闻,这,朵,花。",
        audioToSpeak = "你闻这朵花。"
    )
)

val bab78Stage7Part2Exercises = listOf(
    Exercise(
        id = "u78_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纸巾",
        targetPinyin = "zhǐjīn",
        targetTranslation = "Tisu / serbet kertas",
        correctAnswer = "Tisu / serbet kertas",
        audioToSpeak = "纸巾",
        pictureOptions = listOf(
            PictureOption("u78_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u78_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u78_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u78_s7_p2_opt1_1", "Tisu / serbet kertas", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u78_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闻",
        targetPinyin = "wén",
        targetTranslation = "Mencium aroma",
        correctAnswer = "Mencium aroma",
        audioToSpeak = "闻",
        pictureOptions = listOf(
            PictureOption("u78_s7_p2_q2_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u78_s7_p2_q2_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u78_s7_p2_q2_pc1_opt2", "Mencium aroma", "", R.drawable.art_body_nose, true),
            PictureOption("u78_s7_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u78_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s7_p2_m2_1", "闻", "wén", "Mencium aroma"),
            MatchPairItem("u78_s7_p2_m2_2", "纸巾", "zhǐjīn", "Tisu / serbet kertas")
        )
    ),

    Exercise(
        id = "u78_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tisu / serbet kertas",
        sentenceWithBlank = "纸巾 (________)",
        targetHanzi = "纸巾",
        targetPinyin = "zhǐjīn",
        correctAnswer = "zhijin",
        keyboardKeys = listOf("z", "h", "i", "j", "n", "a", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "纸巾"
    ),

    Exercise(
        id = "u78_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 闻到了 厨房 里 的 香味。",
        targetPinyin = "Wǒ wéndàole chúfáng lǐ de xiāngwèi.",
        targetTranslation = "Saya mencium aroma harum dari dalam dapur.",
        correctAnswer = "Saya mencium aroma harum dari dalam dapur.",
        audioToSpeak = "我闻到了厨房里的香味。",
        options = listOf(
            "Saya mencium aroma harum dari dalam dapur.",
            "Kami sudah tiba di tujuan.",
            "Soal ini sangat mudah.",
            "Sekarang bepergian naik kereta bawah tanah sangat praktis."
        )
    ),

    Exercise(
        id = "u78_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌子 上 放 着 一盒 纸巾。",
        targetPinyin = "Zhuōzi shàng fàng zhe yìhé zhǐjīn.",
        targetTranslation = "Di atas meja diletakkan sekotak tisu.",
        correctAnswer = "Di atas meja diletakkan sekotak tisu.",
        illustrationRes = 0,
        audioToSpeak = "桌子上放着一盒纸巾。",
        options = listOf(
            "Di atas meja diletakkan sekotak tisu.",
            "Tolong beri saya selembar tisu.",
            "Ciumlah bunga ini.",
            "Saya mencium aroma harum dari dalam dapur."
        )
    ),

    Exercise(
        id = "u78_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mencium aroma harum dari dalam dapur.",
        targetHanzi = "我 闻到了 厨房 里 的 香味。",
        targetPinyin = "Wǒ wéndàole chúfáng lǐ de xiāngwèi.",
        wordChips = listOf("闻到了:wéndàole", "的:de", "香味。:xiāngwèi.", "里:lǐ", "我:Wǒ", "厨房:chúfáng"),
        correctAnswer = "我,闻到了,厨房,里,的,香味。",
        illustrationRes = 0,
        audioToSpeak = "我闻到了厨房里的香味。"
    ),

    Exercise(
        id = "u78_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja diletakkan sekotak tisu.",
        targetHanzi = "桌子 上 放 着 一盒 纸巾。",
        targetPinyin = "Zhuōzi shàng fàng zhe yìhé zhǐjīn.",
        wordChips = listOf("桌子:Zhuōzi", "着:zhe", "放:fàng", "上:shàng", "一盒:yìhé", "纸巾。:zhǐjīn."),
        correctAnswer = "桌子,上,放,着,一盒,纸巾。",
        audioToSpeak = "桌子上放着一盒纸巾。"
    )
)
