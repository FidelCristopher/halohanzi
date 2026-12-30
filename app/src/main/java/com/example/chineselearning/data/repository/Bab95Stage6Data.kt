package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage6Part1Exercises = listOf(
    Exercise(
        id = "u95_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们两个年龄一样。",
        targetPinyin = "Tāmen liǎngge niánlíng yíyàng.",
        targetTranslation = "Usia mereka berdua sama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("年龄:niánlíng", "两个:liǎngge", "他们:Tāmen", "一样。:yíyàng."),
        correctAnswer = "他们,两个,年龄,一样。",
        audioToSpeak = "他们两个年龄一样。"
    ),
    Exercise(
        id = "u95_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小猫生宝宝了。",
        targetPinyin = "Xiǎo māo shēng bǎobao le.",
        targetTranslation = "Kucing kecil itu sudah melahirkan anak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("宝宝:bǎobao", "小:Xiǎo", "生:shēng", "猫:māo", "了。:le."),
        correctAnswer = "小,猫,生,宝宝,了。",
        audioToSpeak = "小猫生宝宝了。"
    ),
    Exercise(
        id = "u95_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们两个年龄一样。",
        targetPinyin = "Tāmen liǎngge niánlíng yíyàng.",
        targetTranslation = "Usia mereka berdua sama.",
        sentenceWithBlank = "____ 两个 年龄 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "一样。:yíyàng.", "年龄:niánlíng", "两个:liǎngge"),
        correctAnswer = "他们,一样。",
        audioToSpeak = "他们两个年龄一样。"
    ),
    Exercise(
        id = "u95_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小猫生宝宝了。",
        targetPinyin = "Xiǎo māo shēng bǎobao le.",
        targetTranslation = "Kucing kecil itu sudah melahirkan anak.",
        sentenceWithBlank = "____ 猫 生 宝宝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小:Xiǎo", "了。:le.", "宝宝:bǎobao", "生:shēng"),
        correctAnswer = "小,了。",
        audioToSpeak = "小猫生宝宝了。"
    ),
    Exercise(
        id = "u95_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生",
        targetPinyin = "shēng",
        targetTranslation = "Melahirkan / tumbuh",
        correctAnswer = "Melahirkan / tumbuh",
        audioToSpeak = "生",
        pictureOptions = listOf(
            PictureOption("u95_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u95_s6_p1_opt1_1", "Melahirkan / tumbuh", "", R.drawable.art_person_murid, true),
            PictureOption("u95_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u95_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u95_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一生",
        targetPinyin = "yìshēng",
        targetTranslation = "Seumur hidup",
        correctAnswer = "Seumur hidup",
        audioToSpeak = "一生",
        pictureOptions = listOf(
            PictureOption("u95_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u95_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u95_s6_p1_opt2_1", "Seumur hidup", "", R.drawable.art_calendar_clock, true),
            PictureOption("u95_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u95_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年龄",
        targetPinyin = "niánlíng",
        targetTranslation = "Usia / umur",
        correctAnswer = "Usia / umur",
        audioToSpeak = "年龄",
        pictureOptions = listOf(
            PictureOption("u95_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u95_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u95_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u95_s6_p1_q3_pc1_opt1", "Usia / umur", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u95_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s6_p1_m3_1", "生", "shēng", "Melahirkan / tumbuh"),
            MatchPairItem("u95_s6_p1_m3_2", "一生", "yìshēng", "Seumur hidup"),
            MatchPairItem("u95_s6_p1_m3_3", "年龄", "niánlíng", "Usia / umur")
        )
    ),

    Exercise(
        id = "u95_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melahirkan / tumbuh",
        sentenceWithBlank = "生 (________)",
        targetHanzi = "生",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "生"
    ),

    Exercise(
        id = "u95_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seumur hidup",
        sentenceWithBlank = "一生 (________)",
        targetHanzi = "一生",
        targetPinyin = "yìshēng",
        correctAnswer = "yisheng",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "一生"
    ),

    Exercise(
        id = "u95_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 两个 年龄 一样。",
        targetPinyin = "Tāmen liǎngge niánlíng yíyàng.",
        targetTranslation = "Usia mereka berdua sama.",
        correctAnswer = "Usia mereka berdua sama.",
        audioToSpeak = "他们两个年龄一样。",
        options = listOf(
            "Usia mereka berdua sama.",
            "Beruang ini sangat lucu.",
            "Semua hewan membutuhkan makanan yang cukup.",
            "Harimau mencari makanan di dalam hutan."
        )
    ),

    Exercise(
        id = "u95_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小 猫 生 宝宝 了。",
        targetPinyin = "Xiǎo māo shēng bǎobao le.",
        targetTranslation = "Kucing kecil itu sudah melahirkan anak.",
        correctAnswer = "Kucing kecil itu sudah melahirkan anak.",
        illustrationRes = 0,
        audioToSpeak = "小猫生宝宝了。",
        options = listOf(
            "Kucing kecil itu sudah melahirkan anak.",
            "Usia mereka berdua sama.",
            "Kakek seumur hidup sangat suka belajar.",
            "Meskipun usianya sudah tua, tubuhnya tetap sehat."
        )
    ),

    Exercise(
        id = "u95_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Usia mereka berdua sama.",
        targetHanzi = "他们 两个 年龄 一样。",
        targetPinyin = "Tāmen liǎngge niánlíng yíyàng.",
        wordChips = listOf("年龄:niánlíng", "两个:liǎngge", "他们:Tāmen", "一样。:yíyàng."),
        correctAnswer = "他们,两个,年龄,一样。",
        illustrationRes = 0,
        audioToSpeak = "他们两个年龄一样。"
    ),

    Exercise(
        id = "u95_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kucing kecil itu sudah melahirkan anak.",
        targetHanzi = "小 猫 生 宝宝 了。",
        targetPinyin = "Xiǎo māo shēng bǎobao le.",
        wordChips = listOf("宝宝:bǎobao", "小:Xiǎo", "生:shēng", "猫:māo", "了。:le."),
        correctAnswer = "小,猫,生,宝宝,了。",
        audioToSpeak = "小猫生宝宝了。"
    )
)

val bab95Stage6Part2Exercises = listOf(
    Exercise(
        id = "u95_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一生",
        targetPinyin = "yìshēng",
        targetTranslation = "Seumur hidup",
        correctAnswer = "Seumur hidup",
        audioToSpeak = "一生",
        pictureOptions = listOf(
            PictureOption("u95_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u95_s6_p2_opt1_1", "Seumur hidup", "", R.drawable.art_calendar_clock, true),
            PictureOption("u95_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u95_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u95_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年龄",
        targetPinyin = "niánlíng",
        targetTranslation = "Usia / umur",
        correctAnswer = "Usia / umur",
        audioToSpeak = "年龄",
        pictureOptions = listOf(
            PictureOption("u95_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u95_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u95_s6_p2_opt2_1", "Usia / umur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u95_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u95_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生",
        targetPinyin = "shēng",
        targetTranslation = "Melahirkan / tumbuh",
        correctAnswer = "Melahirkan / tumbuh",
        audioToSpeak = "生",
        pictureOptions = listOf(
            PictureOption("u95_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u95_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u95_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u95_s6_p2_q3_pc1_opt1", "Melahirkan / tumbuh", "", R.drawable.art_person_murid, true)
        )
    ),
    Exercise(
        id = "u95_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s6_p2_m3_1", "生", "shēng", "Melahirkan / tumbuh"),
            MatchPairItem("u95_s6_p2_m3_2", "一生", "yìshēng", "Seumur hidup"),
            MatchPairItem("u95_s6_p2_m3_3", "年龄", "niánlíng", "Usia / umur")
        )
    ),

    Exercise(
        id = "u95_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seumur hidup",
        sentenceWithBlank = "一生 (________)",
        targetHanzi = "一生",
        targetPinyin = "yìshēng",
        correctAnswer = "yisheng",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "一生"
    ),

    Exercise(
        id = "u95_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Usia / umur",
        sentenceWithBlank = "年龄 (________)",
        targetHanzi = "年龄",
        targetPinyin = "niánlíng",
        correctAnswer = "nianling",
        keyboardKeys = listOf("n", "i", "a", "l", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "年龄"
    ),

    Exercise(
        id = "u95_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 一生 都 很 爱 学习。",
        targetPinyin = "Yéye yìshēng dōu hěn ài xuéxí.",
        targetTranslation = "Kakek seumur hidup sangat suka belajar.",
        correctAnswer = "Kakek seumur hidup sangat suka belajar.",
        audioToSpeak = "爷爷一生都很爱学习。",
        options = listOf(
            "Kakek seumur hidup sangat suka belajar.",
            "Semua hewan membutuhkan makanan yang cukup.",
            "Harimau mencari makanan di dalam hutan.",
            "Kita harus memperhatikan kebersihan."
        )
    ),

    Exercise(
        id = "u95_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 年龄 大 但 身体 好。",
        targetPinyin = "Suīrán niánlíng dà dàn shēntǐ hǎo.",
        targetTranslation = "Meskipun usianya sudah tua, tubuhnya tetap sehat.",
        correctAnswer = "Meskipun usianya sudah tua, tubuhnya tetap sehat.",
        illustrationRes = 0,
        audioToSpeak = "虽然年龄大但身体好。",
        options = listOf(
            "Meskipun usianya sudah tua, tubuhnya tetap sehat.",
            "Kucing kecil itu sudah melahirkan anak.",
            "Kakek seumur hidup sangat suka belajar.",
            "Kita bertemu kira-kira pukul delapan."
        )
    ),

    Exercise(
        id = "u95_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek seumur hidup sangat suka belajar.",
        targetHanzi = "爷爷 一生 都 很 爱 学习。",
        targetPinyin = "Yéye yìshēng dōu hěn ài xuéxí.",
        wordChips = listOf("学习。:xuéxí.", "一生:yìshēng", "都:dōu", "爷爷:Yéye", "爱:ài", "很:hěn"),
        correctAnswer = "爷爷,一生,都,很,爱,学习。",
        illustrationRes = 0,
        audioToSpeak = "爷爷一生都很爱学习。"
    ),

    Exercise(
        id = "u95_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun usianya sudah tua, tubuhnya tetap sehat.",
        targetHanzi = "虽然 年龄 大 但 身体 好。",
        targetPinyin = "Suīrán niánlíng dà dàn shēntǐ hǎo.",
        wordChips = listOf("虽然:Suīrán", "身体:shēntǐ", "年龄:niánlíng", "但:dàn", "大:dà", "好。:hǎo."),
        correctAnswer = "虽然,年龄,大,但,身体,好。",
        audioToSpeak = "虽然年龄大但身体好。"
    )
)
