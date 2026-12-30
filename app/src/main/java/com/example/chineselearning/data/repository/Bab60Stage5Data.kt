package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage5Part1Exercises = listOf(
    Exercise(
        id = "u60_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我接受你的建议。",
        targetPinyin = "Wǒ jiēshòu nǐ de jiànyì.",
        targetTranslation = "Saya menerima saranmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "的:de", "接受:jiēshòu", "建议。:jiànyì.", "我:Wǒ"),
        correctAnswer = "我,接受,你,的,建议。",
        audioToSpeak = "我接受你的建议。"
    ),
    Exercise(
        id = "u60_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他拒绝了我。",
        targetPinyin = "Tā jùjué le wǒ.",
        targetTranslation = "Dia menolak saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我。:wǒ.", "他:Tā", "了:le", "拒绝:jùjué"),
        correctAnswer = "他,拒绝,了,我。",
        audioToSpeak = "他拒绝了我。"
    ),
    Exercise(
        id = "u60_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我接受你的建议。",
        targetPinyin = "Wǒ jiēshòu nǐ de jiànyì.",
        targetTranslation = "Saya menerima saranmu.",
        sentenceWithBlank = "____ 接受 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "建议。:jiànyì.", "你:nǐ", "的:de"),
        correctAnswer = "我,建议。",
        audioToSpeak = "我接受你的建议。"
    ),
    Exercise(
        id = "u60_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他拒绝了我。",
        targetPinyin = "Tā jùjué le wǒ.",
        targetTranslation = "Dia menolak saya.",
        sentenceWithBlank = "____ 拒绝 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "我。:wǒ.", "了:le", "拒绝:jùjué"),
        correctAnswer = "他,我。",
        audioToSpeak = "他拒绝了我。"
    ),
    Exercise(
        id = "u60_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建议",
        targetPinyin = "jiànyì",
        targetTranslation = "Saran / menyarankan",
        correctAnswer = "Saran / menyarankan",
        audioToSpeak = "建议",
        pictureOptions = listOf(
            PictureOption("u60_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u60_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u60_s5_p1_opt1_1", "Saran / menyarankan", "", R.drawable.art_fam_home, true),
            PictureOption("u60_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u60_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接受",
        targetPinyin = "jiēshòu",
        targetTranslation = "Menerima",
        correctAnswer = "Menerima",
        audioToSpeak = "接受",
        pictureOptions = listOf(
            PictureOption("u60_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u60_s5_p1_opt2_1", "Menerima", "", R.drawable.art_etq_gift, true),
            PictureOption("u60_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u60_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u60_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拒绝",
        targetPinyin = "jùjué",
        targetTranslation = "Menolak",
        correctAnswer = "Menolak",
        audioToSpeak = "拒绝",
        pictureOptions = listOf(
            PictureOption("u60_s5_p1_q3_pc1_opt2", "Menolak", "", R.drawable.art_mod_wrong, true),
            PictureOption("u60_s5_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u60_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u60_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u60_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s5_p1_m3_1", "建议", "jiànyì", "Saran / menyarankan"),
            MatchPairItem("u60_s5_p1_m3_2", "接受", "jiēshòu", "Menerima"),
            MatchPairItem("u60_s5_p1_m3_3", "拒绝", "jùjué", "Menolak")
        )
    ),

    Exercise(
        id = "u60_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saran / menyarankan",
        sentenceWithBlank = "建议 (________)",
        targetHanzi = "建议",
        targetPinyin = "jiànyì",
        correctAnswer = "jianyi",
        keyboardKeys = listOf("j", "i", "a", "n", "y", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "建议"
    ),

    Exercise(
        id = "u60_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerima",
        sentenceWithBlank = "接受 (________)",
        targetHanzi = "接受",
        targetPinyin = "jiēshòu",
        correctAnswer = "jieshou",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "o", "u", "a", "n", "g", "t", "l"),
        audioToSpeak = "接受"
    ),

    Exercise(
        id = "u60_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 接受 你 的 建议。",
        targetPinyin = "Wǒ jiēshòu nǐ de jiànyì.",
        targetTranslation = "Saya menerima saranmu.",
        correctAnswer = "Saya menerima saranmu.",
        audioToSpeak = "我接受你的建议。",
        options = listOf(
            "Saya menerima saranmu.",
            "Tolong lihat dulu petunjuk ini.",
            "Jawabanmu benar!",
            "Tolong segera balas saya."
        )
    ),

    Exercise(
        id = "u60_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 拒绝 了 我。",
        targetPinyin = "Tā jùjué le wǒ.",
        targetTranslation = "Dia menolak saya.",
        correctAnswer = "Dia menolak saya.",
        illustrationRes = 0,
        audioToSpeak = "他拒绝了我。",
        options = listOf(
            "Dia menolak saya.",
            "Saya menyarankan kita berangkat lebih awal besok.",
            "Dia menerima hadiah itu sambil tersenyum.",
            "Guru memuji saya."
        )
    ),

    Exercise(
        id = "u60_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menerima saranmu.",
        targetHanzi = "我 接受 你 的 建议。",
        targetPinyin = "Wǒ jiēshòu nǐ de jiànyì.",
        wordChips = listOf("你:nǐ", "的:de", "接受:jiēshòu", "建议。:jiànyì.", "我:Wǒ"),
        correctAnswer = "我,接受,你,的,建议。",
        illustrationRes = 0,
        audioToSpeak = "我接受你的建议。"
    ),

    Exercise(
        id = "u60_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menolak saya.",
        targetHanzi = "他 拒绝 了 我。",
        targetPinyin = "Tā jùjué le wǒ.",
        wordChips = listOf("我。:wǒ.", "他:Tā", "了:le", "拒绝:jùjué"),
        correctAnswer = "他,拒绝,了,我。",
        audioToSpeak = "他拒绝了我。"
    )
)

val bab60Stage5Part2Exercises = listOf(
    Exercise(
        id = "u60_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接受",
        targetPinyin = "jiēshòu",
        targetTranslation = "Menerima",
        correctAnswer = "Menerima",
        audioToSpeak = "接受",
        pictureOptions = listOf(
            PictureOption("u60_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u60_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u60_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u60_s5_p2_opt1_1", "Menerima", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u60_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拒绝",
        targetPinyin = "jùjué",
        targetTranslation = "Menolak",
        correctAnswer = "Menolak",
        audioToSpeak = "拒绝",
        pictureOptions = listOf(
            PictureOption("u60_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u60_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u60_s5_p2_opt2_1", "Menolak", "", R.drawable.art_mod_wrong, true),
            PictureOption("u60_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u60_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建议",
        targetPinyin = "jiànyì",
        targetTranslation = "Saran / menyarankan",
        correctAnswer = "Saran / menyarankan",
        audioToSpeak = "建议",
        pictureOptions = listOf(
            PictureOption("u60_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u60_s5_p2_q3_pc1_opt1", "Saran / menyarankan", "", R.drawable.art_fam_home, true),
            PictureOption("u60_s5_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u60_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u60_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s5_p2_m3_1", "建议", "jiànyì", "Saran / menyarankan"),
            MatchPairItem("u60_s5_p2_m3_2", "接受", "jiēshòu", "Menerima"),
            MatchPairItem("u60_s5_p2_m3_3", "拒绝", "jùjué", "Menolak")
        )
    ),

    Exercise(
        id = "u60_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerima",
        sentenceWithBlank = "接受 (________)",
        targetHanzi = "接受",
        targetPinyin = "jiēshòu",
        correctAnswer = "jieshou",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "o", "u", "a", "n", "g", "t", "l"),
        audioToSpeak = "接受"
    ),

    Exercise(
        id = "u60_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menolak",
        sentenceWithBlank = "拒绝 (________)",
        targetHanzi = "拒绝",
        targetPinyin = "jùjué",
        correctAnswer = "jujue",
        keyboardKeys = listOf("j", "u", "e", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "拒绝"
    ),

    Exercise(
        id = "u60_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 建议 我们 明天 早点儿 出发。",
        targetPinyin = "Wǒ jiànyì wǒmen míngtiān zǎodiǎnr chūfā.",
        targetTranslation = "Saya menyarankan kita berangkat lebih awal besok.",
        correctAnswer = "Saya menyarankan kita berangkat lebih awal besok.",
        audioToSpeak = "我建议我们明天早点儿出发。",
        options = listOf(
            "Saya menyarankan kita berangkat lebih awal besok.",
            "Jawabanmu benar!",
            "Tolong segera balas saya.",
            "Apa jawaban dari pertanyaan ini?"
        )
    ),

    Exercise(
        id = "u60_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 笑着 接受 了 礼物。",
        targetPinyin = "Tā xiàozhe jiēshòu le lǐwù.",
        targetTranslation = "Dia menerima hadiah itu sambil tersenyum.",
        correctAnswer = "Dia menerima hadiah itu sambil tersenyum.",
        illustrationRes = 0,
        audioToSpeak = "她笑着接受了礼物。",
        options = listOf(
            "Dia menerima hadiah itu sambil tersenyum.",
            "Saya menyarankan kita berangkat lebih awal besok.",
            "Guru memuji saya.",
            "Dia sudah menyetujuinya."
        )
    ),

    Exercise(
        id = "u60_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menyarankan kita berangkat lebih awal besok.",
        targetHanzi = "我 建议 我们 明天 早点儿 出发。",
        targetPinyin = "Wǒ jiànyì wǒmen míngtiān zǎodiǎnr chūfā.",
        wordChips = listOf("我:Wǒ", "出发。:chūfā.", "早点儿:zǎodiǎnr", "我们:wǒmen", "建议:jiànyì", "明天:míngtiān"),
        correctAnswer = "我,建议,我们,明天,早点儿,出发。",
        illustrationRes = 0,
        audioToSpeak = "我建议我们明天早点儿出发。"
    ),

    Exercise(
        id = "u60_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menerima hadiah itu sambil tersenyum.",
        targetHanzi = "她 笑着 接受 了 礼物。",
        targetPinyin = "Tā xiàozhe jiēshòu le lǐwù.",
        wordChips = listOf("她:Tā", "了:le", "笑着:xiàozhe", "接受:jiēshòu", "礼物。:lǐwù."),
        correctAnswer = "她,笑着,接受,了,礼物。",
        audioToSpeak = "她笑着接受了礼物。"
    )
)
