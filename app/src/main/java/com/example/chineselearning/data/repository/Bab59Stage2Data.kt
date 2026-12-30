package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage2Part1Exercises = listOf(
    Exercise(
        id = "u59_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是诚实的人。",
        targetPinyin = "Tā shì chéngshí de rén.",
        targetTranslation = "Dia adalah orang yang jujur.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "是:shì", "诚实:chéngshí", "的:de", "人。:rén."),
        correctAnswer = "他,是,诚实,的,人。",
        audioToSpeak = "他是诚实的人。"
    ),
    Exercise(
        id = "u59_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天实在太热了！",
        targetPinyin = "Jīntiān shízài tài rè le!",
        targetTranslation = "Hari ini sungguh terlalu panas!",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("热:rè", "今天:Jīntiān", "实在:shízài", "了！:le!", "太:tài"),
        correctAnswer = "今天,实在,太,热,了！",
        audioToSpeak = "今天实在太热了！"
    ),
    Exercise(
        id = "u59_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是诚实的人。",
        targetPinyin = "Tā shì chéngshí de rén.",
        targetTranslation = "Dia adalah orang yang jujur.",
        sentenceWithBlank = "____ 是 诚实 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "人。:rén.", "是:shì", "诚实:chéngshí"),
        correctAnswer = "他,人。",
        audioToSpeak = "他是诚实的人。"
    ),
    Exercise(
        id = "u59_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天实在太热了！",
        targetPinyin = "Jīntiān shízài tài rè le!",
        targetTranslation = "Hari ini sungguh terlalu panas!",
        sentenceWithBlank = "____ 实在 太 热 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "了！:le!", "热:rè", "实在:shízài"),
        correctAnswer = "今天,了！",
        audioToSpeak = "今天实在太热了！"
    ),
    Exercise(
        id = "u59_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诚实",
        targetPinyin = "chéngshí",
        targetTranslation = "Jujur",
        correctAnswer = "Jujur",
        audioToSpeak = "诚实",
        pictureOptions = listOf(
            PictureOption("u59_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u59_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u59_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u59_s2_p1_opt1_1", "Jujur", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u59_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实在",
        targetPinyin = "shízài",
        targetTranslation = "Sungguh / jujur",
        correctAnswer = "Sungguh / jujur",
        audioToSpeak = "实在",
        pictureOptions = listOf(
            PictureOption("u59_s2_p1_opt2_1", "Sungguh / jujur", "", R.drawable.art_edu_notebook, true),
            PictureOption("u59_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u59_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u59_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u59_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "积极",
        targetPinyin = "jījí",
        targetTranslation = "Positif / aktif",
        correctAnswer = "Positif / aktif",
        audioToSpeak = "积极",
        pictureOptions = listOf(
            PictureOption("u59_s2_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u59_s2_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u59_s2_p1_q3_pc1_opt1", "Positif / aktif", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u59_s2_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u59_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s2_p1_m3_1", "诚实", "chéngshí", "Jujur"),
            MatchPairItem("u59_s2_p1_m3_2", "实在", "shízài", "Sungguh / jujur"),
            MatchPairItem("u59_s2_p1_m3_3", "积极", "jījí", "Positif / aktif")
        )
    ),

    Exercise(
        id = "u59_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jujur",
        sentenceWithBlank = "诚实 (________)",
        targetHanzi = "诚实",
        targetPinyin = "chéngshí",
        correctAnswer = "chengshi",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "s", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "诚实"
    ),

    Exercise(
        id = "u59_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sungguh / jujur",
        sentenceWithBlank = "实在 (________)",
        targetHanzi = "实在",
        targetPinyin = "shízài",
        correctAnswer = "shizai",
        keyboardKeys = listOf("s", "h", "i", "z", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "实在"
    ),

    Exercise(
        id = "u59_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 诚实 的 人。",
        targetPinyin = "Tā shì chéngshí de rén.",
        targetTranslation = "Dia adalah orang yang jujur.",
        correctAnswer = "Dia adalah orang yang jujur.",
        audioToSpeak = "他是诚实的人。",
        options = listOf(
            "Dia adalah orang yang jujur.",
            "Para siswa semuanya sangat aktif di kelas.",
            "Anak yang jujur disukai semua orang.",
            "Kamu sangat berani!"
        )
    ),

    Exercise(
        id = "u59_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 实在 太 热 了！",
        targetPinyin = "Jīntiān shízài tài rè le!",
        targetTranslation = "Hari ini sungguh terlalu panas!",
        correctAnswer = "Hari ini sungguh terlalu panas!",
        illustrationRes = 0,
        audioToSpeak = "今天实在太热了！",
        options = listOf(
            "Hari ini sungguh terlalu panas!",
            "Saya berani pergi sendirian.",
            "Dia sangat percaya diri saat berbicara.",
            "Orang yang berani tidak takut kesulitan."
        )
    ),

    Exercise(
        id = "u59_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah orang yang jujur.",
        targetHanzi = "他 是 诚实 的 人。",
        targetPinyin = "Tā shì chéngshí de rén.",
        wordChips = listOf("他:Tā", "是:shì", "诚实:chéngshí", "的:de", "人。:rén."),
        correctAnswer = "他,是,诚实,的,人。",
        illustrationRes = 0,
        audioToSpeak = "他是诚实的人。"
    ),

    Exercise(
        id = "u59_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini sungguh terlalu panas!",
        targetHanzi = "今天 实在 太 热 了！",
        targetPinyin = "Jīntiān shízài tài rè le!",
        wordChips = listOf("热:rè", "今天:Jīntiān", "实在:shízài", "了！:le!", "太:tài"),
        correctAnswer = "今天,实在,太,热,了！",
        audioToSpeak = "今天实在太热了！"
    )
)

val bab59Stage2Part2Exercises = listOf(
    Exercise(
        id = "u59_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实在",
        targetPinyin = "shízài",
        targetTranslation = "Sungguh / jujur",
        correctAnswer = "Sungguh / jujur",
        audioToSpeak = "实在",
        pictureOptions = listOf(
            PictureOption("u59_s2_p2_opt1_1", "Sungguh / jujur", "", R.drawable.art_edu_school, true),
            PictureOption("u59_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u59_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u59_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u59_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "积极",
        targetPinyin = "jījí",
        targetTranslation = "Positif / aktif",
        correctAnswer = "Positif / aktif",
        audioToSpeak = "积极",
        pictureOptions = listOf(
            PictureOption("u59_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u59_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u59_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u59_s2_p2_opt2_1", "Positif / aktif", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u59_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诚实",
        targetPinyin = "chéngshí",
        targetTranslation = "Jujur",
        correctAnswer = "Jujur",
        audioToSpeak = "诚实",
        pictureOptions = listOf(
            PictureOption("u59_s2_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u59_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u59_s2_p2_q3_pc1_opt2", "Jujur", "", R.drawable.art_rel_care, true),
            PictureOption("u59_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u59_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s2_p2_m3_1", "诚实", "chéngshí", "Jujur"),
            MatchPairItem("u59_s2_p2_m3_2", "实在", "shízài", "Sungguh / jujur"),
            MatchPairItem("u59_s2_p2_m3_3", "积极", "jījí", "Positif / aktif")
        )
    ),

    Exercise(
        id = "u59_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sungguh / jujur",
        sentenceWithBlank = "实在 (________)",
        targetHanzi = "实在",
        targetPinyin = "shízài",
        correctAnswer = "shizai",
        keyboardKeys = listOf("s", "h", "i", "z", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "实在"
    ),

    Exercise(
        id = "u59_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Positif / aktif",
        sentenceWithBlank = "积极 (________)",
        targetHanzi = "积极",
        targetPinyin = "jījí",
        correctAnswer = "jiji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "积极"
    ),

    Exercise(
        id = "u59_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学生 们 上课 都 非常 积极。",
        targetPinyin = "Xuésheng men shàngkè dōu fēicháng jījí.",
        targetTranslation = "Para siswa semuanya sangat aktif di kelas.",
        correctAnswer = "Para siswa semuanya sangat aktif di kelas.",
        audioToSpeak = "学生们上课都非常积极。",
        options = listOf(
            "Para siswa semuanya sangat aktif di kelas.",
            "Anak yang jujur disukai semua orang.",
            "Kamu sangat berani!",
            "Saya berani pergi sendirian."
        )
    ),

    Exercise(
        id = "u59_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "诚实 的 孩子 大家 都 喜欢。",
        targetPinyin = "Chéngshí de háizi dàjiā dōu xǐhuan.",
        targetTranslation = "Anak yang jujur disukai semua orang.",
        correctAnswer = "Anak yang jujur disukai semua orang.",
        illustrationRes = 0,
        audioToSpeak = "诚实的孩子大家都喜欢。",
        options = listOf(
            "Anak yang jujur disukai semua orang.",
            "Dia sangat percaya diri saat berbicara.",
            "Orang yang berani tidak takut kesulitan.",
            "Tolong lihat dengan saksama."
        )
    ),

    Exercise(
        id = "u59_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para siswa semuanya sangat aktif di kelas.",
        targetHanzi = "学生 们 上课 都 非常 积极。",
        targetPinyin = "Xuésheng men shàngkè dōu fēicháng jījí.",
        wordChips = listOf("们:men", "积极。:jījí.", "上课:shàngkè", "都:dōu", "非常:fēicháng", "学生:Xuésheng"),
        correctAnswer = "学生,们,上课,都,非常,积极。",
        illustrationRes = 0,
        audioToSpeak = "学生们上课都非常积极。"
    ),

    Exercise(
        id = "u59_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak yang jujur disukai semua orang.",
        targetHanzi = "诚实 的 孩子 大家 都 喜欢。",
        targetPinyin = "Chéngshí de háizi dàjiā dōu xǐhuan.",
        wordChips = listOf("诚实:Chéngshí", "的:de", "大家:dàjiā", "孩子:háizi", "都:dōu", "喜欢。:xǐhuan."),
        correctAnswer = "诚实,的,孩子,大家,都,喜欢。",
        audioToSpeak = "诚实的孩子大家都喜欢。"
    )
)
