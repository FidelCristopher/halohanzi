package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab196Stage2Part1Exercises = listOf(
    Exercise(
        id = "u196_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春节时晚辈要给长辈拜年",
        targetPinyin = "Chūnjié shí wǎnbèi yào gěi zhǎngbèi bàinián",
        targetTranslation = "Saat Imlek yang muda memberi salam tahun baru pada yang lebih tua.",
        dialogueSpeakerText = "我们应该铭记祖先的智慧",
        dialogueSpeakerPinyin = "Wǒmen yīnggāi míngjì zǔxiān de zhìhuì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时:shí", "要:yào", "春节:Chūnjié", "长辈:zhǎngbèi", "晚辈:wǎnbèi", "给:gěi", "拜年:bàinián"),
        correctAnswer = "春节,时,晚辈,要,给,长辈,拜年",
        audioToSpeak = "春节时晚辈要给长辈拜年"
    ),
    Exercise(
        id = "u196_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们应该铭记祖先的智慧",
        targetPinyin = "Wǒmen yīnggāi míngjì zǔxiān de zhìhuì",
        targetTranslation = "Kita harus mengenang kebijaksanaan leluhur.",
        dialogueSpeakerText = "春节时晚辈要给长辈拜年",
        dialogueSpeakerPinyin = "Chūnjié shí wǎnbèi yào gěi zhǎngbèi bàinián",
        dialogueBlankIsFirst = false,
        wordChips = listOf("应该:yīnggāi", "祖先:zǔxiān", "智慧:zhìhuì", "我们:Wǒmen", "铭记:míngjì", "的:de"),
        correctAnswer = "我们,应该,铭记,祖先,的,智慧",
        audioToSpeak = "我们应该铭记祖先的智慧"
    ),
    Exercise(
        id = "u196_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春节时晚辈要给长辈拜年",
        targetPinyin = "Chūnjié shí wǎnbèi yào gěi zhǎngbèi bàinián",
        targetTranslation = "Saat Imlek yang muda memberi salam tahun baru pada yang lebih tua.",
        sentenceWithBlank = "____ 时 晚辈 要 给 长辈 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春节:Chūnjié", "拜年:bàinián", "时:shí", "要:yào"),
        correctAnswer = "春节,拜年",
        audioToSpeak = "春节时晚辈要给长辈拜年"
    ),
    Exercise(
        id = "u196_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们应该铭记祖先的智慧",
        targetPinyin = "Wǒmen yīnggāi míngjì zǔxiān de zhìhuì",
        targetTranslation = "Kita harus mengenang kebijaksanaan leluhur.",
        sentenceWithBlank = "____ 应该 铭记 祖先 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "智慧:zhìhuì", "应该:yīnggāi", "祖先:zǔxiān"),
        correctAnswer = "我们,智慧",
        audioToSpeak = "我们应该铭记祖先的智慧"
    ),
    Exercise(
        id = "u196_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长辈",
        targetPinyin = "zhǎngbèi",
        targetTranslation = "orang yang lebih tua / tetua",
        correctAnswer = "orang yang lebih tua / tetua",
        audioToSpeak = "长辈",
        pictureOptions = listOf(
            PictureOption("u196_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u196_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u196_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u196_s2_p1_opt1_1", "orang yang lebih tua / tetua", "", R.drawable.art_fam_father, true)
        )
    ),

    Exercise(
        id = "u196_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祖先",
        targetPinyin = "zǔxiān",
        targetTranslation = "leluhur / nenek moyang",
        correctAnswer = "leluhur / nenek moyang",
        audioToSpeak = "祖先",
        pictureOptions = listOf(
            PictureOption("u196_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u196_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u196_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u196_s2_p1_opt2_1", "leluhur / nenek moyang", "", R.drawable.art_fam_father, true)
        )
    ),

    Exercise(
        id = "u196_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后代",
        targetPinyin = "hòudài",
        targetTranslation = "keturunan / generasi penerus",
        correctAnswer = "keturunan / generasi penerus",
        audioToSpeak = "后代",
        pictureOptions = listOf(
            PictureOption("u196_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u196_s2_p1_q3_pc1_opt2", "keturunan / generasi penerus", "", R.drawable.art_pos_down, true),
            PictureOption("u196_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u196_s2_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u196_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s2_p1_m3_1", "长辈", "zhǎngbèi", "orang yang lebih tua / tetua"),
            MatchPairItem("u196_s2_p1_m3_2", "祖先", "zǔxiān", "leluhur / nenek moyang"),
            MatchPairItem("u196_s2_p1_m3_3", "后代", "hòudài", "keturunan / generasi penerus")
        )
    ),

    Exercise(
        id = "u196_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang yang lebih tua / tetua",
        sentenceWithBlank = "长辈 (________)",
        targetHanzi = "长辈",
        targetPinyin = "zhǎngbèi",
        correctAnswer = "zhangbei",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "b", "e", "i", "o", "u", "s", "t"),
        audioToSpeak = "长辈"
    ),

    Exercise(
        id = "u196_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "leluhur / nenek moyang",
        sentenceWithBlank = "祖先 (________)",
        targetHanzi = "祖先",
        targetPinyin = "zǔxiān",
        correctAnswer = "zuxian",
        keyboardKeys = listOf("z", "u", "x", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "祖先"
    ),

    Exercise(
        id = "u196_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 时 晚辈 要 给 长辈 拜年",
        targetPinyin = "Chūnjié shí wǎnbèi yào gěi zhǎngbèi bàinián",
        targetTranslation = "Saat Imlek yang muda memberi salam tahun baru pada yang lebih tua.",
        correctAnswer = "Saat Imlek yang muda memberi salam tahun baru pada yang lebih tua.",
        audioToSpeak = "春节时晚辈要给长辈拜年",
        options = listOf(
            "Saat Imlek yang muda memberi salam tahun baru pada yang lebih tua.",
            "Melindungi lingkungan adalah demi kesejahteraan generasi penerus.",
            "Menghormati tetua adalah tradisi keluarga kami.",
            "Di depan rumah sakit ada banyak keluarga pasien yang menunggu."
        )
    ),

    Exercise(
        id = "u196_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 应该 铭记 祖先 的 智慧",
        targetPinyin = "Wǒmen yīnggāi míngjì zǔxiān de zhìhuì",
        targetTranslation = "Kita harus mengenang kebijaksanaan leluhur.",
        correctAnswer = "Kita harus mengenang kebijaksanaan leluhur.",
        illustrationRes = 0,
        audioToSpeak = "我们应该铭记祖先的智慧",
        options = listOf(
            "Kita harus mengenang kebijaksanaan leluhur.",
            "Bumi adalah rumah bersama umat manusia.",
            "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.",
            "Kita harus bersama menjaga kampung halaman yang indah."
        )
    ),

    Exercise(
        id = "u196_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat Imlek yang muda memberi salam tahun baru pada yang lebih tua.",
        targetHanzi = "春节 时 晚辈 要 给 长辈 拜年",
        targetPinyin = "Chūnjié shí wǎnbèi yào gěi zhǎngbèi bàinián",
        wordChips = listOf("时:shí", "要:yào", "春节:Chūnjié", "长辈:zhǎngbèi", "晚辈:wǎnbèi", "给:gěi", "拜年:bàinián"),
        correctAnswer = "春节,时,晚辈,要,给,长辈,拜年",
        illustrationRes = 0,
        audioToSpeak = "春节时晚辈要给长辈拜年"
    ),

    Exercise(
        id = "u196_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus mengenang kebijaksanaan leluhur.",
        targetHanzi = "我们 应该 铭记 祖先 的 智慧",
        targetPinyin = "Wǒmen yīnggāi míngjì zǔxiān de zhìhuì",
        wordChips = listOf("应该:yīnggāi", "祖先:zǔxiān", "智慧:zhìhuì", "我们:Wǒmen", "铭记:míngjì", "的:de"),
        correctAnswer = "我们,应该,铭记,祖先,的,智慧",
        audioToSpeak = "我们应该铭记祖先的智慧"
    )
)

val bab196Stage2Part2Exercises = listOf(
    Exercise(
        id = "u196_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祖先",
        targetPinyin = "zǔxiān",
        targetTranslation = "leluhur / nenek moyang",
        correctAnswer = "leluhur / nenek moyang",
        audioToSpeak = "祖先",
        pictureOptions = listOf(
            PictureOption("u196_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u196_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u196_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u196_s2_p2_opt1_1", "leluhur / nenek moyang", "", R.drawable.art_fam_father, true)
        )
    ),

    Exercise(
        id = "u196_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后代",
        targetPinyin = "hòudài",
        targetTranslation = "keturunan / generasi penerus",
        correctAnswer = "keturunan / generasi penerus",
        audioToSpeak = "后代",
        pictureOptions = listOf(
            PictureOption("u196_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u196_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u196_s2_p2_opt2_1", "keturunan / generasi penerus", "", R.drawable.art_pos_down, true),
            PictureOption("u196_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u196_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长辈",
        targetPinyin = "zhǎngbèi",
        targetTranslation = "orang yang lebih tua / tetua",
        correctAnswer = "orang yang lebih tua / tetua",
        audioToSpeak = "长辈",
        pictureOptions = listOf(
            PictureOption("u196_s2_p2_q3_pc1_opt2", "orang yang lebih tua / tetua", "", R.drawable.art_fam_father, true),
            PictureOption("u196_s2_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u196_s2_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u196_s2_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u196_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s2_p2_m3_1", "长辈", "zhǎngbèi", "orang yang lebih tua / tetua"),
            MatchPairItem("u196_s2_p2_m3_2", "祖先", "zǔxiān", "leluhur / nenek moyang"),
            MatchPairItem("u196_s2_p2_m3_3", "后代", "hòudài", "keturunan / generasi penerus")
        )
    ),

    Exercise(
        id = "u196_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "leluhur / nenek moyang",
        sentenceWithBlank = "祖先 (________)",
        targetHanzi = "祖先",
        targetPinyin = "zǔxiān",
        correctAnswer = "zuxian",
        keyboardKeys = listOf("z", "u", "x", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "祖先"
    ),

    Exercise(
        id = "u196_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keturunan / generasi penerus",
        sentenceWithBlank = "后代 (________)",
        targetHanzi = "后代",
        targetPinyin = "hòudài",
        correctAnswer = "houdai",
        keyboardKeys = listOf("h", "o", "u", "d", "a", "i", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "后代"
    ),

    Exercise(
        id = "u196_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 环境 是 为了 造福 后代",
        targetPinyin = "Bǎohù huánjìng shì wèile zàofú hòudài",
        targetTranslation = "Melindungi lingkungan adalah demi kesejahteraan generasi penerus.",
        correctAnswer = "Melindungi lingkungan adalah demi kesejahteraan generasi penerus.",
        audioToSpeak = "保护环境是为了造福后代",
        options = listOf(
            "Melindungi lingkungan adalah demi kesejahteraan generasi penerus.",
            "Menghormati tetua adalah tradisi keluarga kami.",
            "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
            "Bumi adalah rumah bersama umat manusia."
        )
    ),

    Exercise(
        id = "u196_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "尊重 长辈 是 我们 家 的 传统",
        targetPinyin = "Zūnzhòng zhǎngbèi shì wǒmen jiā de chuántǒng",
        targetTranslation = "Menghormati tetua adalah tradisi keluarga kami.",
        correctAnswer = "Menghormati tetua adalah tradisi keluarga kami.",
        illustrationRes = 0,
        audioToSpeak = "尊重长辈是我们家的传统",
        options = listOf(
            "Menghormati tetua adalah tradisi keluarga kami.",
            "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.",
            "Kita harus bersama menjaga kampung halaman yang indah.",
            "Sekolah berkomitmen membina talenta unggul."
        )
    ),

    Exercise(
        id = "u196_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melindungi lingkungan adalah demi kesejahteraan generasi penerus.",
        targetHanzi = "保护 环境 是 为了 造福 后代",
        targetPinyin = "Bǎohù huánjìng shì wèile zàofú hòudài",
        wordChips = listOf("造福:zàofú", "保护:Bǎohù", "后代:hòudài", "为了:wèile", "环境:huánjìng", "是:shì"),
        correctAnswer = "保护,环境,是,为了,造福,后代",
        illustrationRes = 0,
        audioToSpeak = "保护环境是为了造福后代"
    ),

    Exercise(
        id = "u196_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghormati tetua adalah tradisi keluarga kami.",
        targetHanzi = "尊重 长辈 是 我们 家 的 传统",
        targetPinyin = "Zūnzhòng zhǎngbèi shì wǒmen jiā de chuántǒng",
        wordChips = listOf("传统:chuántǒng", "长辈:zhǎngbèi", "是:shì", "尊重:Zūnzhòng", "我们:wǒmen", "家:jiā", "的:de"),
        correctAnswer = "尊重,长辈,是,我们,家,的,传统",
        audioToSpeak = "尊重长辈是我们家的传统"
    )
)
