package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab130Stage2Part1Exercises = listOf(
    Exercise(
        id = "u130_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早起呼吸新鲜空气。",
        targetPinyin = "Zǎoqǐ hūxī xīnxiān kōngqì.",
        targetTranslation = "Bangun pagi menghirup udara segar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("早起:Zǎoqǐ", "呼吸:hūxī", "新鲜:xīnxiān", "空气。:kōngqì."),
        correctAnswer = "早起,呼吸,新鲜,空气。",
        audioToSpeak = "早起呼吸新鲜空气。"
    ),
    Exercise(
        id = "u130_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请给我一根吸管。",
        targetPinyin = "Qǐng gěiwǒ yìgēn xīguǎn.",
        targetTranslation = "Tolong beri saya satu sedotan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "给我:gěiwǒ", "一根:yìgēn", "吸管。:xīguǎn."),
        correctAnswer = "请,给我,一根,吸管。",
        audioToSpeak = "请给我一根吸管。"
    ),
    Exercise(
        id = "u130_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早起呼吸新鲜空气。",
        targetPinyin = "Zǎoqǐ hūxī xīnxiān kōngqì.",
        targetTranslation = "Bangun pagi menghirup udara segar.",
        sentenceWithBlank = "____ 呼吸 新鲜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早起:Zǎoqǐ", "空气。:kōngqì.", "呼吸:hūxī", "新鲜:xīnxiān"),
        correctAnswer = "早起,空气。",
        audioToSpeak = "早起呼吸新鲜空气。"
    ),
    Exercise(
        id = "u130_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请给我一根吸管。",
        targetPinyin = "Qǐng gěiwǒ yìgēn xīguǎn.",
        targetTranslation = "Tolong beri saya satu sedotan.",
        sentenceWithBlank = "____ 给我 一根 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "吸管。:xīguǎn.", "给我:gěiwǒ", "一根:yìgēn"),
        correctAnswer = "请,吸管。",
        audioToSpeak = "请给我一根吸管。"
    ),
    Exercise(
        id = "u130_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呼吸",
        targetPinyin = "hūxī",
        targetTranslation = "bernapas",
        correctAnswer = "bernapas",
        audioToSpeak = "呼吸",
        pictureOptions = listOf(
            PictureOption("u130_s2_p1_opt1_1", "bernapas", "", R.drawable.art_log_question, true),
            PictureOption("u130_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u130_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u130_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u130_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑道",
        targetPinyin = "pǎodào",
        targetTranslation = "lintasan lari",
        correctAnswer = "lintasan lari",
        audioToSpeak = "跑道",
        pictureOptions = listOf(
            PictureOption("u130_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u130_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u130_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u130_s2_p1_opt2_1", "lintasan lari", "", R.drawable.art_sport_running, true)
        )
    ),

    Exercise(
        id = "u130_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸管",
        targetPinyin = "xīguǎn",
        targetTranslation = "sedotan",
        correctAnswer = "sedotan",
        audioToSpeak = "吸管",
        pictureOptions = listOf(
            PictureOption("u130_s2_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u130_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u130_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u130_s2_p1_q3_pc1_opt1", "sedotan", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u130_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s2_p1_m3_1", "呼吸", "hūxī", "bernapas"),
            MatchPairItem("u130_s2_p1_m3_2", "跑道", "pǎodào", "lintasan lari"),
            MatchPairItem("u130_s2_p1_m3_3", "吸管", "xīguǎn", "sedotan")
        )
    ),

    Exercise(
        id = "u130_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bernapas",
        sentenceWithBlank = "呼吸 (________)",
        targetHanzi = "呼吸",
        targetPinyin = "hūxī",
        correctAnswer = "huxi",
        keyboardKeys = listOf("h", "u", "x", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "呼吸"
    ),

    Exercise(
        id = "u130_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lintasan lari",
        sentenceWithBlank = "跑道 (________)",
        targetHanzi = "跑道",
        targetPinyin = "pǎodào",
        correctAnswer = "paodao",
        keyboardKeys = listOf("p", "a", "o", "d", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "跑道"
    ),

    Exercise(
        id = "u130_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早起 呼吸 新鲜 空气。",
        targetPinyin = "Zǎoqǐ hūxī xīnxiān kōngqì.",
        targetTranslation = "Bangun pagi menghirup udara segar.",
        correctAnswer = "Bangun pagi menghirup udara segar.",
        audioToSpeak = "早起呼吸新鲜空气。",
        options = listOf(
            "Bangun pagi menghirup udara segar.",
            "Banyak orang berlari di lintasan pada pagi hari.",
            "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
            "Teh segelas ini terlalu pekat."
        )
    ),

    Exercise(
        id = "u130_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 给我 一根 吸管。",
        targetPinyin = "Qǐng gěiwǒ yìgēn xīguǎn.",
        targetTranslation = "Tolong beri saya satu sedotan.",
        correctAnswer = "Tolong beri saya satu sedotan.",
        illustrationRes = 0,
        audioToSpeak = "请给我一根吸管。",
        options = listOf(
            "Tolong beri saya satu sedotan.",
            "Kami menikmati waktu akhir pekan.",
            "Sebelum membeli susu harus melihat tanggal kedaluwarsa.",
            "Akhir pekan minum teh di rumah sungguh nikmat."
        )
    ),

    Exercise(
        id = "u130_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bangun pagi menghirup udara segar.",
        targetHanzi = "早起 呼吸 新鲜 空气。",
        targetPinyin = "Zǎoqǐ hūxī xīnxiān kōngqì.",
        wordChips = listOf("早起:Zǎoqǐ", "呼吸:hūxī", "新鲜:xīnxiān", "空气。:kōngqì."),
        correctAnswer = "早起,呼吸,新鲜,空气。",
        illustrationRes = 0,
        audioToSpeak = "早起呼吸新鲜空气。"
    ),

    Exercise(
        id = "u130_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong beri saya satu sedotan.",
        targetHanzi = "请 给我 一根 吸管。",
        targetPinyin = "Qǐng gěiwǒ yìgēn xīguǎn.",
        wordChips = listOf("请:Qǐng", "给我:gěiwǒ", "一根:yìgēn", "吸管。:xīguǎn."),
        correctAnswer = "请,给我,一根,吸管。",
        audioToSpeak = "请给我一根吸管。"
    )
)

val bab130Stage2Part2Exercises = listOf(
    Exercise(
        id = "u130_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑道",
        targetPinyin = "pǎodào",
        targetTranslation = "lintasan lari",
        correctAnswer = "lintasan lari",
        audioToSpeak = "跑道",
        pictureOptions = listOf(
            PictureOption("u130_s2_p2_opt1_1", "lintasan lari", "", R.drawable.art_sport_running, true),
            PictureOption("u130_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u130_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u130_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u130_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸管",
        targetPinyin = "xīguǎn",
        targetTranslation = "sedotan",
        correctAnswer = "sedotan",
        audioToSpeak = "吸管",
        pictureOptions = listOf(
            PictureOption("u130_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u130_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u130_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u130_s2_p2_opt2_1", "sedotan", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u130_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呼吸",
        targetPinyin = "hūxī",
        targetTranslation = "bernapas",
        correctAnswer = "bernapas",
        audioToSpeak = "呼吸",
        pictureOptions = listOf(
            PictureOption("u130_s2_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u130_s2_p2_q3_pc1_opt1", "bernapas", "", R.drawable.art_log_question, true),
            PictureOption("u130_s2_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u130_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u130_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s2_p2_m3_1", "呼吸", "hūxī", "bernapas"),
            MatchPairItem("u130_s2_p2_m3_2", "跑道", "pǎodào", "lintasan lari"),
            MatchPairItem("u130_s2_p2_m3_3", "吸管", "xīguǎn", "sedotan")
        )
    ),

    Exercise(
        id = "u130_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lintasan lari",
        sentenceWithBlank = "跑道 (________)",
        targetHanzi = "跑道",
        targetPinyin = "pǎodào",
        correctAnswer = "paodao",
        keyboardKeys = listOf("p", "a", "o", "d", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "跑道"
    ),

    Exercise(
        id = "u130_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedotan",
        sentenceWithBlank = "吸管 (________)",
        targetHanzi = "吸管",
        targetPinyin = "xīguǎn",
        correctAnswer = "xiguan",
        keyboardKeys = listOf("x", "i", "g", "u", "a", "n", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "吸管"
    ),

    Exercise(
        id = "u130_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多人 早晨 在 跑道 上 跑步。",
        targetPinyin = "Hěnduōrén zǎochén zài pǎodào shàng pǎobù.",
        targetTranslation = "Banyak orang berlari di lintasan pada pagi hari.",
        correctAnswer = "Banyak orang berlari di lintasan pada pagi hari.",
        audioToSpeak = "很多人早晨在跑道上跑步。",
        options = listOf(
            "Banyak orang berlari di lintasan pada pagi hari.",
            "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
            "Teh segelas ini terlalu pekat.",
            "Kami menikmati waktu akhir pekan."
        )
    ),

    Exercise(
        id = "u130_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "深 呼吸 可以 让你 放松 下来。",
        targetPinyin = "Shēn hūxī kěyǐ ràngnǐ fàngsōng xiàlái.",
        targetTranslation = "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
        correctAnswer = "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
        illustrationRes = 0,
        audioToSpeak = "深呼吸可以让你放松下来。",
        options = listOf(
            "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
            "Sebelum membeli susu harus melihat tanggal kedaluwarsa.",
            "Akhir pekan minum teh di rumah sungguh nikmat.",
            "Dia gadis yang tegar."
        )
    ),

    Exercise(
        id = "u130_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak orang berlari di lintasan pada pagi hari.",
        targetHanzi = "很多人 早晨 在 跑道 上 跑步。",
        targetPinyin = "Hěnduōrén zǎochén zài pǎodào shàng pǎobù.",
        wordChips = listOf("很多人:Hěnduōrén", "跑道:pǎodào", "跑步。:pǎobù.", "上:shàng", "早晨:zǎochén", "在:zài"),
        correctAnswer = "很多人,早晨,在,跑道,上,跑步。",
        illustrationRes = 0,
        audioToSpeak = "很多人早晨在跑道上跑步。"
    ),

    Exercise(
        id = "u130_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
        targetHanzi = "深 呼吸 可以 让你 放松 下来。",
        targetPinyin = "Shēn hūxī kěyǐ ràngnǐ fàngsōng xiàlái.",
        wordChips = listOf("放松:fàngsōng", "可以:kěyǐ", "让你:ràngnǐ", "深:Shēn", "呼吸:hūxī", "下来。:xiàlái."),
        correctAnswer = "深,呼吸,可以,让你,放松,下来。",
        audioToSpeak = "深呼吸可以让你放松下来。"
    )
)
