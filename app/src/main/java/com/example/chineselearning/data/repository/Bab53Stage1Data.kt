package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 53 - Stage 1: Makin, Bahkan & Tidak Hanya
 * Kosakata: 越 (yuè), 而且 (érqiě), 不但 (búdàn)
 */

val bab53Stage1Part1Exercises = listOf(
    Exercise(
        id = "u53_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的中文越说越好",
        targetPinyin = "Nǐde Zhōngwén yuèshuō yuè hǎo",
        targetTranslation = "Bahasa Mandarinmu makin lama makin lancar.",
        dialogueSpeakerText = "这家店菜好吃而且便宜",
        dialogueSpeakerPinyin = "Zhèjiā diàncài hǎochī érqiě piányi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("中文:Zhōngwén", "越:yuè", "好:hǎo", "越说:yuèshuō", "你的:Nǐde"),
        correctAnswer = "你的,中文,越说,越,好",
        audioToSpeak = "你的中文越说越好。"
    ),
    Exercise(
        id = "u53_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店菜好吃而且便宜",
        targetPinyin = "Zhèjiā diàncài hǎochī érqiě piányi",
        targetTranslation = "Masakan kedai ini enak sekaligus murah.",
        dialogueSpeakerText = "你的中文越说越好",
        dialogueSpeakerPinyin = "Nǐde Zhōngwén yuèshuō yuè hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("便宜:piányi", "店菜:diàncài", "这家:Zhèjiā", "好吃:hǎochī", "而且:érqiě"),
        correctAnswer = "这家,店菜,好吃,而且,便宜",
        audioToSpeak = "这家店菜好吃而且便宜。"
    ),
    Exercise(
        id = "u53_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的中文越说越好",
        targetPinyin = "Nǐde Zhōngwén yuèshuō yuè hǎo",
        targetTranslation = "Bahasa Mandarinmu makin lama makin lancar.",
        sentenceWithBlank = "____ 中文 越说 越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你的:Nǐde", "好:hǎo", "中文:Zhōngwén", "越:yuè"),
        correctAnswer = "你的,好",
        audioToSpeak = "你的中文越说越好。"
    ),
    Exercise(
        id = "u53_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店菜好吃而且便宜",
        targetPinyin = "Zhèjiā diàncài hǎochī érqiě piányi",
        targetTranslation = "Masakan kedai ini enak sekaligus murah.",
        sentenceWithBlank = "____ 店菜 好吃 而且 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "便宜:piányi", "店菜:diàncài", "好吃:hǎochī"),
        correctAnswer = "这家,便宜",
        audioToSpeak = "这家店菜好吃而且便宜。"
    ),
    Exercise(
        id = "u53_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s1_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u53_s1_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u53_s1_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u53_s1_p1_p1_1", "makin bertambah", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u53_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s1_p1_p2_1", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s1_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u53_s1_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u53_s1_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u53_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不但",
        targetPinyin = "búdàn",
        targetTranslation = "tidak hanya",
        correctAnswer = "tidak hanya",
        audioToSpeak = "不但",
        pictureOptions = listOf(
            PictureOption("u53_s1_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u53_s1_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u53_s1_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u53_s1_p1_q3_pc1_opt2", "tidak hanya", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u53_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只有",
        targetPinyin = "zhǐyǒu",
        targetTranslation = "hanya jika",
        correctAnswer = "hanya jika",
        audioToSpeak = "只有",
        pictureOptions = listOf(
            PictureOption("u53_s1_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u53_s1_p1_q3_pc2_opt2", "hanya jika", "", R.drawable.art_two_friends, true),
            PictureOption("u53_s1_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s1_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u53_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p1_q3_1", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s1_p1_q3_2", "而且", "érqiě", "bahkan / serta"),
            MatchPairItem("u53_s1_p1_q3_3", "不但", "búdàn", "tidak hanya"),
            MatchPairItem("u53_s1_p1_q3_4", "只有", "zhǐyǒu", "hanya jika")
        )
    ),
    Exercise(
        id = "u53_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makin bertambah",
        sentenceWithBlank = "越 (________)",
        targetHanzi = "越",
        targetPinyin = "yuè",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "越"
    ),
    Exercise(
        id = "u53_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahkan / serta",
        sentenceWithBlank = "而且 (________)",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        correctAnswer = "erqie",
        keyboardKeys = listOf("e", "r", "q", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "而且"
    ),
    Exercise(
        id = "u53_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你的 中文 越说 越 好",
        targetPinyin = "Nǐde Zhōngwén yuèshuō yuè hǎo",
        targetTranslation = "Bahasa Mandarinmu makin lama makin lancar.",
        options = listOf(
            "Bahasa Mandarinmu makin lama makin lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahasa Mandarinmu makin lama makin lancar.",
        audioToSpeak = "你的中文越说越好。"
    ),
    Exercise(
        id = "u53_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店菜 好吃 而且 便宜",
        targetPinyin = "Zhèjiā diàncài hǎochī érqiě piányi",
        targetTranslation = "Masakan kedai ini enak sekaligus murah.",
        options = listOf(
            "Masakan kedai ini enak sekaligus murah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masakan kedai ini enak sekaligus murah.",
        audioToSpeak = "这家店菜好吃而且便宜。"
    ),
    Exercise(
        id = "u53_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你的 中文 越说 越 好",
        targetPinyin = "Nǐde Zhōngwén yuèshuō yuè hǎo",
        targetTranslation = "Bahasa Mandarinmu makin lama makin lancar.",
        sentenceWithBlank = "Arti dari 「越」 adalah ________.",
        options = listOf("bahkan", "hanya jika", "tidak hanya", "makin bertambah"),
        correctAnswer = "makin bertambah",
        audioToSpeak = "你的中文越说越好。"
    ),
    Exercise(
        id = "u53_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahasa Mandarinmu makin lama makin lancar.",
        targetHanzi = "你的 中文 越说 越 好",
        targetPinyin = "Nǐde Zhōngwén yuèshuō yuè hǎo",
        wordChips = listOf("中文:Zhōngwén", "越:yuè", "好:hǎo", "越说:yuèshuō", "你的:Nǐde"),
        correctAnswer = "你的,中文,越说,越,好",
        illustrationRes = 0,
        audioToSpeak = "你的中文越说越好。"
    ),
    Exercise(
        id = "u53_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Masakan kedai ini enak sekaligus murah.",
        targetHanzi = "这家 店菜 好吃 而且 便宜",
        targetPinyin = "Zhèjiā diàncài hǎochī érqiě piányi",
        wordChips = listOf("便宜:piányi", "店菜:diàncài", "这家:Zhèjiā", "好吃:hǎochī", "而且:érqiě"),
        correctAnswer = "这家,店菜,好吃,而且,便宜",
        audioToSpeak = "这家店菜好吃而且便宜。"
    )
)

val bab53Stage1Part2Exercises = listOf(
    Exercise(
        id = "u53_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s1_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u53_s1_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u53_s1_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u53_s1_p2_p1_1", "bahkan / serta", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u53_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不但",
        targetPinyin = "búdàn",
        targetTranslation = "tidak hanya",
        correctAnswer = "tidak hanya",
        audioToSpeak = "不但",
        pictureOptions = listOf(
            PictureOption("u53_s1_p2_p2_1", "tidak hanya", "", R.drawable.art_mod_wrong, true),
            PictureOption("u53_s1_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u53_s1_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u53_s1_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u53_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s1_p2_q3_pc1_opt1", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s1_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u53_s1_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s1_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u53_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只有",
        targetPinyin = "zhǐyǒu",
        targetTranslation = "hanya jika",
        correctAnswer = "hanya jika",
        audioToSpeak = "只有",
        pictureOptions = listOf(
            PictureOption("u53_s1_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u53_s1_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u53_s1_p2_q3_pc2_opt1", "hanya jika", "", R.drawable.art_two_friends, true),
            PictureOption("u53_s1_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u53_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p2_q3_1", "而且", "érqiě", "bahkan / serta"),
            MatchPairItem("u53_s1_p2_q3_2", "不但", "búdàn", "tidak hanya"),
            MatchPairItem("u53_s1_p2_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s1_p2_q3_4", "只有", "zhǐyǒu", "hanya jika")
        )
    ),
    Exercise(
        id = "u53_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahkan / serta",
        sentenceWithBlank = "而且 (________)",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        correctAnswer = "erqie",
        keyboardKeys = listOf("e", "r", "q", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "而且"
    ),
    Exercise(
        id = "u53_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak hanya",
        sentenceWithBlank = "不但 (________)",
        targetHanzi = "不但",
        targetPinyin = "búdàn",
        correctAnswer = "budan",
        keyboardKeys = listOf("b", "u", "d", "a", "n", "e", "i", "o", "g", "h", "j", "l"),
        audioToSpeak = "不但"
    ),
    Exercise(
        id = "u53_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她不但钢琴 弹得好而且 还会画 非常 漂亮的 水彩画",
        targetPinyin = "Tābúdàngāngqín tándehǎoérqiě háihuìhuà fēicháng piàoliangde shuǐcǎihuà",
        targetTranslation = "Ia tidak hanya pandai main piano, tapi juga bisa melukis cat air yang indah.",
        options = listOf(
            "Ia tidak hanya pandai main piano, tapi juga bisa melukis cat air yang indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia tidak hanya pandai main piano, tapi juga bisa melukis cat air yang indah.",
        audioToSpeak = "她不但钢琴弹得好而且还会画非常漂亮的水彩画。"
    ),
    Exercise(
        id = "u53_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着了解越 深入我对 中国传统 文化的 兴趣也越 浓厚",
        targetPinyin = "Suízheliǎojiěyuè shēnrùwǒduì Zhōngguóchuántǒng wénhuàde xìngqùyěyuè nónghòu",
        targetTranslation = "Seiring pemahaman makin dalam, minat saya pada budaya tradisional Tiongkok makin kuat.",
        options = listOf(
            "Seiring pemahaman makin dalam, minat saya pada budaya tradisional Tiongkok makin kuat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Seiring pemahaman makin dalam, minat saya pada budaya tradisional Tiongkok makin kuat.",
        audioToSpeak = "随着了解越深入我对中国传统文化的兴趣也越浓厚。"
    ),
    Exercise(
        id = "u53_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她不但钢琴 弹得好而且 还会画 非常 漂亮的 水彩画",
        targetPinyin = "Tābúdàngāngqín tándehǎoérqiě háihuìhuà fēicháng piàoliangde shuǐcǎihuà",
        targetTranslation = "Ia tidak hanya pandai main piano, tapi juga bisa melukis cat air yang indah.",
        sentenceWithBlank = "Arti dari 「而且」 adalah ________.",
        options = listOf("makin bertambah", "bahkan", "tidak hanya", "hanya jika"),
        correctAnswer = "bahkan",
        audioToSpeak = "她不但钢琴弹得好而且还会画非常漂亮的水彩画。"
    ),
    Exercise(
        id = "u53_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia tidak hanya pandai main piano, tapi juga bisa melukis cat air yang indah.",
        targetHanzi = "她不但钢琴 弹得好而且 还会画 非常 漂亮的 水彩画",
        targetPinyin = "Tābúdàngāngqín tándehǎoérqiě háihuìhuà fēicháng piàoliangde shuǐcǎihuà",
        wordChips = listOf("还会画:háihuìhuà", "弹得好而且:tándehǎoérqiě", "非常:fēicháng", "漂亮的:piàoliangde", "水彩画:shuǐcǎihuà", "她不但钢琴:Tābúdàngāngqín"),
        correctAnswer = "她不但钢琴,弹得好而且,还会画,非常,漂亮的,水彩画",
        illustrationRes = 0,
        audioToSpeak = "她不但钢琴弹得好而且还会画非常漂亮的水彩画。"
    ),
    Exercise(
        id = "u53_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Seiring pemahaman makin dalam, minat saya pada budaya tradisional Tiongkok makin kuat.",
        targetHanzi = "随着了解越 深入我对 中国传统 文化的 兴趣也越 浓厚",
        targetPinyin = "Suízheliǎojiěyuè shēnrùwǒduì Zhōngguóchuántǒng wénhuàde xìngqùyěyuè nónghòu",
        wordChips = listOf("中国传统:Zhōngguóchuántǒng", "随着了解越:Suízheliǎojiěyuè", "文化的:wénhuàde", "浓厚:nónghòu", "兴趣也越:xìngqùyěyuè", "深入我对:shēnrùwǒduì"),
        correctAnswer = "随着了解越,深入我对,中国传统,文化的,兴趣也越,浓厚",
        audioToSpeak = "随着了解越深入我对中国传统文化的兴趣也越浓厚。"
    )
)
