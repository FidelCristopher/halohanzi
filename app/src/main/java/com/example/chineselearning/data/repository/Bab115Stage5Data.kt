package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab115Stage5Part1Exercises = listOf(
    Exercise(
        id = "u115_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请明天提交作业。",
        targetPinyin = "Qǐng míngtiān tíjiāo zuòyè.",
        targetTranslation = "Harap serahkan tugas besok.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("明天:míngtiān", "提交:tíjiāo", "作业。:zuòyè.", "请:Qǐng"),
        correctAnswer = "请,明天,提交,作业。",
        audioToSpeak = "请明天提交作业。"
    ),
    Exercise(
        id = "u115_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我替你去买。",
        targetPinyin = "Wǒ tì nǐ qù mǎi.",
        targetTranslation = "Aku membelinya menggantikanmu.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "去:qù", "替:tì", "你:nǐ", "买。:mǎi."),
        correctAnswer = "我,替,你,去,买。",
        audioToSpeak = "我替你去买。"
    ),
    Exercise(
        id = "u115_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请明天提交作业。",
        targetPinyin = "Qǐng míngtiān tíjiāo zuòyè.",
        targetTranslation = "Harap serahkan tugas besok.",
        sentenceWithBlank = "____ 明天 提交 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "作业。:zuòyè.", "明天:míngtiān", "提交:tíjiāo"),
        correctAnswer = "请,作业。",
        audioToSpeak = "请明天提交作业。"
    ),
    Exercise(
        id = "u115_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我替你去买。",
        targetPinyin = "Wǒ tì nǐ qù mǎi.",
        targetTranslation = "Aku membelinya menggantikanmu.",
        sentenceWithBlank = "____ 替 你 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "买。:mǎi.", "去:qù", "替:tì"),
        correctAnswer = "我,买。",
        audioToSpeak = "我替你去买。"
    ),
    Exercise(
        id = "u115_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提交",
        targetPinyin = "tíjiāo",
        targetTranslation = "Menyerahkan / mengajukan",
        correctAnswer = "Menyerahkan / mengajukan",
        audioToSpeak = "提交",
        pictureOptions = listOf(
            PictureOption("u115_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u115_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u115_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u115_s5_p1_opt1_1", "Menyerahkan / mengajukan", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u115_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "替",
        targetPinyin = "tì",
        targetTranslation = "Menggantikan / mewakili",
        correctAnswer = "Menggantikan / mewakili",
        audioToSpeak = "替",
        pictureOptions = listOf(
            PictureOption("u115_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u115_s5_p1_opt2_1", "Menggantikan / mewakili", "", R.drawable.art_nature_bird, true),
            PictureOption("u115_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u115_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u115_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s5_p1_m3_1", "提交", "tíjiāo", "Menyerahkan / mengajukan"),
            MatchPairItem("u115_s5_p1_m3_2", "替", "tì", "Menggantikan / mewakili")
        )
    ),

    Exercise(
        id = "u115_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyerahkan / mengajukan",
        sentenceWithBlank = "提交 (________)",
        targetHanzi = "提交",
        targetPinyin = "tíjiāo",
        correctAnswer = "tijiao",
        keyboardKeys = listOf("t", "i", "j", "a", "o", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "提交"
    ),

    Exercise(
        id = "u115_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggantikan / mewakili",
        sentenceWithBlank = "替 (________)",
        targetHanzi = "替",
        targetPinyin = "tì",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "替"
    ),

    Exercise(
        id = "u115_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 明天 提交 作业。",
        targetPinyin = "Qǐng míngtiān tíjiāo zuòyè.",
        targetTranslation = "Harap serahkan tugas besok.",
        correctAnswer = "Harap serahkan tugas besok.",
        audioToSpeak = "请明天提交作业。",
        options = listOf(
            "Harap serahkan tugas besok.",
            "Saat membeli celana harus melihat panjangnya.",
            "Cepat hentikan dia!",
            "Pendarahannya sudah berhenti."
        )
    ),

    Exercise(
        id = "u115_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 替 你 去 买。",
        targetPinyin = "Wǒ tì nǐ qù mǎi.",
        targetTranslation = "Aku membelinya menggantikanmu.",
        correctAnswer = "Aku membelinya menggantikanmu.",
        illustrationRes = 0,
        audioToSpeak = "我替你去买。",
        options = listOf(
            "Aku membelinya menggantikanmu.",
            "Tolong sampaikan salamku kepada orang tua.",
            "Aku sudah mengajukan permohonan secara daring.",
            "Jeruk manisnya sangat manis."
        )
    ),

    Exercise(
        id = "u115_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap serahkan tugas besok.",
        targetHanzi = "请 明天 提交 作业。",
        targetPinyin = "Qǐng míngtiān tíjiāo zuòyè.",
        wordChips = listOf("明天:míngtiān", "提交:tíjiāo", "作业。:zuòyè.", "请:Qǐng"),
        correctAnswer = "请,明天,提交,作业。",
        illustrationRes = 0,
        audioToSpeak = "请明天提交作业。"
    ),

    Exercise(
        id = "u115_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku membelinya menggantikanmu.",
        targetHanzi = "我 替 你 去 买。",
        targetPinyin = "Wǒ tì nǐ qù mǎi.",
        wordChips = listOf("我:Wǒ", "去:qù", "替:tì", "你:nǐ", "买。:mǎi."),
        correctAnswer = "我,替,你,去,买。",
        audioToSpeak = "我替你去买。"
    )
)

val bab115Stage5Part2Exercises = listOf(
    Exercise(
        id = "u115_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "替",
        targetPinyin = "tì",
        targetTranslation = "Menggantikan / mewakili",
        correctAnswer = "Menggantikan / mewakili",
        audioToSpeak = "替",
        pictureOptions = listOf(
            PictureOption("u115_s5_p2_opt1_1", "Menggantikan / mewakili", "", R.drawable.art_nature_bird, true),
            PictureOption("u115_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u115_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u115_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u115_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提交",
        targetPinyin = "tíjiāo",
        targetTranslation = "Menyerahkan / mengajukan",
        correctAnswer = "Menyerahkan / mengajukan",
        audioToSpeak = "提交",
        pictureOptions = listOf(
            PictureOption("u115_s5_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u115_s5_p2_q2_pc1_opt3", "Menyerahkan / mengajukan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u115_s5_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u115_s5_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u115_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s5_p2_m2_1", "提交", "tíjiāo", "Menyerahkan / mengajukan"),
            MatchPairItem("u115_s5_p2_m2_2", "替", "tì", "Menggantikan / mewakili")
        )
    ),

    Exercise(
        id = "u115_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggantikan / mewakili",
        sentenceWithBlank = "替 (________)",
        targetHanzi = "替",
        targetPinyin = "tì",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "替"
    ),

    Exercise(
        id = "u115_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 替 我 向 父母 问好。",
        targetPinyin = "Qǐng tì wǒ xiàng fùmǔ wènhǎo.",
        targetTranslation = "Tolong sampaikan salamku kepada orang tua.",
        correctAnswer = "Tolong sampaikan salamku kepada orang tua.",
        audioToSpeak = "请替我向父母问好。",
        options = listOf(
            "Tolong sampaikan salamku kepada orang tua.",
            "Cepat hentikan dia!",
            "Pendarahannya sudah berhenti.",
            "Siapa pun tidak bisa menghalangiku belajar."
        )
    ),

    Exercise(
        id = "u115_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 已经 在 网上 提交 申请。",
        targetPinyin = "Wǒ yǐjīng zài wǎngshàng tíjiāo shēnqǐng.",
        targetTranslation = "Aku sudah mengajukan permohonan secara daring.",
        correctAnswer = "Aku sudah mengajukan permohonan secara daring.",
        illustrationRes = 0,
        audioToSpeak = "我已经在网上提交申请。",
        options = listOf(
            "Aku sudah mengajukan permohonan secara daring.",
            "Tolong sampaikan salamku kepada orang tua.",
            "Jeruk manisnya sangat manis.",
            "Panda suka makan bambu."
        )
    ),

    Exercise(
        id = "u115_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong sampaikan salamku kepada orang tua.",
        targetHanzi = "请 替 我 向 父母 问好。",
        targetPinyin = "Qǐng tì wǒ xiàng fùmǔ wènhǎo.",
        wordChips = listOf("请:Qǐng", "我:wǒ", "父母:fùmǔ", "问好。:wènhǎo.", "向:xiàng", "替:tì"),
        correctAnswer = "请,替,我,向,父母,问好。",
        illustrationRes = 0,
        audioToSpeak = "请替我向父母问好。"
    ),

    Exercise(
        id = "u115_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sudah mengajukan permohonan secara daring.",
        targetHanzi = "我 已经 在 网上 提交 申请。",
        targetPinyin = "Wǒ yǐjīng zài wǎngshàng tíjiāo shēnqǐng.",
        wordChips = listOf("网上:wǎngshàng", "在:zài", "已经:yǐjīng", "申请。:shēnqǐng.", "提交:tíjiāo", "我:Wǒ"),
        correctAnswer = "我,已经,在,网上,提交,申请。",
        audioToSpeak = "我已经在网上提交申请。"
    )
)
