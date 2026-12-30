package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab78Stage4Part1Exercises = listOf(
    Exercise(
        id = "u78_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他向我道歉了。",
        targetPinyin = "Tā xiàng wǒ dàoqiàn le.",
        targetTranslation = "Dia sudah meminta maaf kepada saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "向:xiàng", "他:Tā", "道歉:dàoqiàn", "了。:le."),
        correctAnswer = "他,向,我,道歉,了。",
        audioToSpeak = "他向我道歉了。"
    ),
    Exercise(
        id = "u78_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师指出了我的错误。",
        targetPinyin = "Lǎoshī zhǐchū le wǒde cuòwù.",
        targetTranslation = "Guru menunjukkan kesalahan saya.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("指出:zhǐchū", "了:le", "老师:Lǎoshī", "我的:wǒde", "错误。:cuòwù."),
        correctAnswer = "老师,指出,了,我的,错误。",
        audioToSpeak = "老师指出了我的错误。"
    ),
    Exercise(
        id = "u78_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他向我道歉了。",
        targetPinyin = "Tā xiàng wǒ dàoqiàn le.",
        targetTranslation = "Dia sudah meminta maaf kepada saya.",
        sentenceWithBlank = "____ 向 我 道歉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "我:wǒ", "向:xiàng"),
        correctAnswer = "他,了。",
        audioToSpeak = "他向我道歉了。"
    ),
    Exercise(
        id = "u78_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师指出了我的错误。",
        targetPinyin = "Lǎoshī zhǐchū le wǒde cuòwù.",
        targetTranslation = "Guru menunjukkan kesalahan saya.",
        sentenceWithBlank = "____ 指出 了 我的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "错误。:cuòwù.", "指出:zhǐchū", "了:le"),
        correctAnswer = "老师,错误。",
        audioToSpeak = "老师指出了我的错误。"
    ),
    Exercise(
        id = "u78_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指出",
        targetPinyin = "zhǐchū",
        targetTranslation = "Menunjukkan / menyoroti",
        correctAnswer = "Menunjukkan / menyoroti",
        audioToSpeak = "指出",
        pictureOptions = listOf(
            PictureOption("u78_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u78_s4_p1_opt1_1", "Menunjukkan / menyoroti", "", R.drawable.art_pos_out, true),
            PictureOption("u78_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u78_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u78_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不满",
        targetPinyin = "bùmǎn",
        targetTranslation = "Tidak puas",
        correctAnswer = "Tidak puas",
        audioToSpeak = "不满",
        pictureOptions = listOf(
            PictureOption("u78_s4_p1_opt2_1", "Tidak puas", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u78_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u78_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u78_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u78_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道歉",
        targetPinyin = "dàoqiàn",
        targetTranslation = "Meminta maaf",
        correctAnswer = "Meminta maaf",
        audioToSpeak = "道歉",
        pictureOptions = listOf(
            PictureOption("u78_s4_p1_q3_pc1_opt2", "Meminta maaf", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u78_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u78_s4_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u78_s4_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u78_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s4_p1_m3_1", "指出", "zhǐchū", "Menunjukkan / menyoroti"),
            MatchPairItem("u78_s4_p1_m3_2", "不满", "bùmǎn", "Tidak puas"),
            MatchPairItem("u78_s4_p1_m3_3", "道歉", "dàoqiàn", "Meminta maaf")
        )
    ),

    Exercise(
        id = "u78_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menunjukkan / menyoroti",
        sentenceWithBlank = "指出 (________)",
        targetHanzi = "指出",
        targetPinyin = "zhǐchū",
        correctAnswer = "zhichu",
        keyboardKeys = listOf("z", "h", "i", "c", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "指出"
    ),

    Exercise(
        id = "u78_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak puas",
        sentenceWithBlank = "不满 (________)",
        targetHanzi = "不满",
        targetPinyin = "bùmǎn",
        correctAnswer = "buman",
        keyboardKeys = listOf("b", "u", "m", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "不满"
    ),

    Exercise(
        id = "u78_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 向 我 道歉 了。",
        targetPinyin = "Tā xiàng wǒ dàoqiàn le.",
        targetTranslation = "Dia sudah meminta maaf kepada saya.",
        correctAnswer = "Dia sudah meminta maaf kepada saya.",
        audioToSpeak = "他向我道歉了。",
        options = listOf(
            "Dia sudah meminta maaf kepada saya.",
            "Hari ini jalanan sangat ramai.",
            "Dari luar terdengar suara yang sangat keras.",
            "Tahun ini baju dengan warna seperti ini sangat populer."
        )
    ),

    Exercise(
        id = "u78_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 指出 了 我的 错误。",
        targetPinyin = "Lǎoshī zhǐchū le wǒde cuòwù.",
        targetTranslation = "Guru menunjukkan kesalahan saya.",
        correctAnswer = "Guru menunjukkan kesalahan saya.",
        illustrationRes = 0,
        audioToSpeak = "老师指出了我的错误。",
        options = listOf(
            "Guru menunjukkan kesalahan saya.",
            "Kamu berbuat salah, seharusnya segera meminta maaf.",
            "Kami sudah tiba di tujuan.",
            "Soal ini sangat mudah."
        )
    ),

    Exercise(
        id = "u78_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sudah meminta maaf kepada saya.",
        targetHanzi = "他 向 我 道歉 了。",
        targetPinyin = "Tā xiàng wǒ dàoqiàn le.",
        wordChips = listOf("我:wǒ", "向:xiàng", "他:Tā", "道歉:dàoqiàn", "了。:le."),
        correctAnswer = "他,向,我,道歉,了。",
        illustrationRes = 0,
        audioToSpeak = "他向我道歉了。"
    ),

    Exercise(
        id = "u78_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru menunjukkan kesalahan saya.",
        targetHanzi = "老师 指出 了 我的 错误。",
        targetPinyin = "Lǎoshī zhǐchū le wǒde cuòwù.",
        wordChips = listOf("指出:zhǐchū", "了:le", "老师:Lǎoshī", "我的:wǒde", "错误。:cuòwù."),
        correctAnswer = "老师,指出,了,我的,错误。",
        audioToSpeak = "老师指出了我的错误。"
    )
)

val bab78Stage4Part2Exercises = listOf(
    Exercise(
        id = "u78_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不满",
        targetPinyin = "bùmǎn",
        targetTranslation = "Tidak puas",
        correctAnswer = "Tidak puas",
        audioToSpeak = "不满",
        pictureOptions = listOf(
            PictureOption("u78_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u78_s4_p2_opt1_1", "Tidak puas", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u78_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u78_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u78_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道歉",
        targetPinyin = "dàoqiàn",
        targetTranslation = "Meminta maaf",
        correctAnswer = "Meminta maaf",
        audioToSpeak = "道歉",
        pictureOptions = listOf(
            PictureOption("u78_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u78_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u78_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u78_s4_p2_opt2_1", "Meminta maaf", "", R.drawable.art_expr_oops_sorry, true)
        )
    ),

    Exercise(
        id = "u78_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指出",
        targetPinyin = "zhǐchū",
        targetTranslation = "Menunjukkan / menyoroti",
        correctAnswer = "Menunjukkan / menyoroti",
        audioToSpeak = "指出",
        pictureOptions = listOf(
            PictureOption("u78_s4_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u78_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u78_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u78_s4_p2_q3_pc1_opt2", "Menunjukkan / menyoroti", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u78_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s4_p2_m3_1", "指出", "zhǐchū", "Menunjukkan / menyoroti"),
            MatchPairItem("u78_s4_p2_m3_2", "不满", "bùmǎn", "Tidak puas"),
            MatchPairItem("u78_s4_p2_m3_3", "道歉", "dàoqiàn", "Meminta maaf")
        )
    ),

    Exercise(
        id = "u78_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak puas",
        sentenceWithBlank = "不满 (________)",
        targetHanzi = "不满",
        targetPinyin = "bùmǎn",
        correctAnswer = "buman",
        keyboardKeys = listOf("b", "u", "m", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "不满"
    ),

    Exercise(
        id = "u78_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meminta maaf",
        sentenceWithBlank = "道歉 (________)",
        targetHanzi = "道歉",
        targetPinyin = "dàoqiàn",
        correctAnswer = "daoqian",
        keyboardKeys = listOf("d", "a", "o", "q", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "道歉"
    ),

    Exercise(
        id = "u78_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客人 对 这个 结果 很 不满。",
        targetPinyin = "Kèrén duì zhège jiéguǒ hěn bùmǎn.",
        targetTranslation = "Tamu sangat tidak puas dengan hasil ini.",
        correctAnswer = "Tamu sangat tidak puas dengan hasil ini.",
        audioToSpeak = "客人对这个结果很不满。",
        options = listOf(
            "Tamu sangat tidak puas dengan hasil ini.",
            "Dari luar terdengar suara yang sangat keras.",
            "Tahun ini baju dengan warna seperti ini sangat populer.",
            "Dia sudah meminta maaf kepada saya."
        )
    ),

    Exercise(
        id = "u78_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 做错了 事 应该 马上 道歉。",
        targetPinyin = "Nǐ zuòcuòle shì yīnggāi mǎshàng dàoqiàn.",
        targetTranslation = "Kamu berbuat salah, seharusnya segera meminta maaf.",
        correctAnswer = "Kamu berbuat salah, seharusnya segera meminta maaf.",
        illustrationRes = 0,
        audioToSpeak = "你做错了事应该马上道歉。",
        options = listOf(
            "Kamu berbuat salah, seharusnya segera meminta maaf.",
            "Kami sudah tiba di tujuan.",
            "Soal ini sangat mudah.",
            "Sekarang bepergian naik kereta bawah tanah sangat praktis."
        )
    ),

    Exercise(
        id = "u78_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tamu sangat tidak puas dengan hasil ini.",
        targetHanzi = "客人 对 这个 结果 很 不满。",
        targetPinyin = "Kèrén duì zhège jiéguǒ hěn bùmǎn.",
        wordChips = listOf("不满。:bùmǎn.", "结果:jiéguǒ", "对:duì", "这个:zhège", "很:hěn", "客人:Kèrén"),
        correctAnswer = "客人,对,这个,结果,很,不满。",
        illustrationRes = 0,
        audioToSpeak = "客人对这个结果很不满。"
    ),

    Exercise(
        id = "u78_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu berbuat salah, seharusnya segera meminta maaf.",
        targetHanzi = "你 做错了 事 应该 马上 道歉。",
        targetPinyin = "Nǐ zuòcuòle shì yīnggāi mǎshàng dàoqiàn.",
        wordChips = listOf("事:shì", "做错了:zuòcuòle", "马上:mǎshàng", "道歉。:dàoqiàn.", "应该:yīnggāi", "你:Nǐ"),
        correctAnswer = "你,做错了,事,应该,马上,道歉。",
        audioToSpeak = "你做错了事应该马上道歉。"
    )
)
