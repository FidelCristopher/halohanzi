package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab194Stage2Part1Exercises = listOf(
    Exercise(
        id = "u194_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "登山时要时刻照顾好同伴",
        targetPinyin = "Dēngshān shí yào shíkè zhàogu hǎo tóngbàn",
        targetTranslation = "Saat mendaki gunung harus selalu menjaga rekan.",
        dialogueSpeakerText = "这部电影的故事非常贴近生活",
        dialogueSpeakerPinyin = "Zhè bù diànyǐng de gùshi fēicháng tiējìn shēnghuó",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:yào", "时刻:shíkè", "好:hǎo", "照顾:zhàogu", "时:shí", "同伴:tóngbàn", "登山:Dēngshān"),
        correctAnswer = "登山,时,要,时刻,照顾,好,同伴",
        audioToSpeak = "登山时要时刻照顾好同伴"
    ),
    Exercise(
        id = "u194_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部电影的故事非常贴近生活",
        targetPinyin = "Zhè bù diànyǐng de gùshi fēicháng tiējìn shēnghuó",
        targetTranslation = "Cerita film ini sangat dekat dengan kehidupan nyata.",
        dialogueSpeakerText = "登山时要时刻照顾好同伴",
        dialogueSpeakerPinyin = "Dēngshān shí yào shíkè zhàogu hǎo tóngbàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("故事:gùshi", "非常:fēicháng", "这:Zhè", "部:bù", "电影:diànyǐng", "的:de", "生活:shēnghuó", "贴近:tiējìn"),
        correctAnswer = "这,部,电影,的,故事,非常,贴近,生活",
        audioToSpeak = "这部电影的故事非常贴近生活"
    ),
    Exercise(
        id = "u194_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "登山时要时刻照顾好同伴",
        targetPinyin = "Dēngshān shí yào shíkè zhàogu hǎo tóngbàn",
        targetTranslation = "Saat mendaki gunung harus selalu menjaga rekan.",
        sentenceWithBlank = "____ 时 要 时刻 照顾 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("登山:Dēngshān", "同伴:tóngbàn", "要:yào", "时刻:shíkè"),
        correctAnswer = "登山,同伴",
        audioToSpeak = "登山时要时刻照顾好同伴"
    ),
    Exercise(
        id = "u194_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部电影的故事非常贴近生活",
        targetPinyin = "Zhè bù diànyǐng de gùshi fēicháng tiējìn shēnghuó",
        targetTranslation = "Cerita film ini sangat dekat dengan kehidupan nyata.",
        sentenceWithBlank = "____ 部 电影 的 故事 非常 贴近 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "生活:shēnghuó", "故事:gùshi", "非常:fēicháng"),
        correctAnswer = "这,生活",
        audioToSpeak = "这部电影的故事非常贴近生活"
    ),
    Exercise(
        id = "u194_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同伴",
        targetPinyin = "tóngbàn",
        targetTranslation = "rekan / teman seperjalanan",
        correctAnswer = "rekan / teman seperjalanan",
        audioToSpeak = "同伴",
        pictureOptions = listOf(
            PictureOption("u194_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u194_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u194_s2_p1_opt1_1", "rekan / teman seperjalanan", "", R.drawable.art_two_friends, true),
            PictureOption("u194_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u194_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贴近",
        targetPinyin = "tiējìn",
        targetTranslation = "mendekati / akrab dengan",
        correctAnswer = "mendekati / akrab dengan",
        audioToSpeak = "贴近",
        pictureOptions = listOf(
            PictureOption("u194_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u194_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u194_s2_p1_opt2_1", "mendekati / akrab dengan", "", R.drawable.art_rel_couple, true),
            PictureOption("u194_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u194_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "默默",
        targetPinyin = "mòmò",
        targetTranslation = "diam-diam / tanpa pamrih",
        correctAnswer = "diam-diam / tanpa pamrih",
        audioToSpeak = "默默",
        pictureOptions = listOf(
            PictureOption("u194_s2_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u194_s2_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u194_s2_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u194_s2_p1_q3_pc1_opt4", "diam-diam / tanpa pamrih", "", R.drawable.art_expr_shh_quiet, true)
        )
    ),
    Exercise(
        id = "u194_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s2_p1_m3_1", "同伴", "tóngbàn", "rekan / teman seperjalanan"),
            MatchPairItem("u194_s2_p1_m3_2", "贴近", "tiējìn", "mendekati / akrab dengan"),
            MatchPairItem("u194_s2_p1_m3_3", "默默", "mòmò", "diam-diam / tanpa pamrih")
        )
    ),

    Exercise(
        id = "u194_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan / teman seperjalanan",
        sentenceWithBlank = "同伴 (________)",
        targetHanzi = "同伴",
        targetPinyin = "tóngbàn",
        correctAnswer = "tongban",
        keyboardKeys = listOf("t", "o", "n", "g", "b", "a", "e", "i", "u", "h", "s", "l"),
        audioToSpeak = "同伴"
    ),

    Exercise(
        id = "u194_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendekati / akrab dengan",
        sentenceWithBlank = "贴近 (________)",
        targetHanzi = "贴近",
        targetPinyin = "tiējìn",
        correctAnswer = "tiejin",
        keyboardKeys = listOf("t", "i", "e", "j", "n", "a", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "贴近"
    ),

    Exercise(
        id = "u194_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "登山 时 要 时刻 照顾 好 同伴",
        targetPinyin = "Dēngshān shí yào shíkè zhàogu hǎo tóngbàn",
        targetTranslation = "Saat mendaki gunung harus selalu menjaga rekan.",
        correctAnswer = "Saat mendaki gunung harus selalu menjaga rekan.",
        audioToSpeak = "登山时要时刻照顾好同伴",
        options = listOf(
            "Saat mendaki gunung harus selalu menjaga rekan.",
            "Ibu selalu mendukung saya diam-diam di belakang.",
            "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
            "Saya menitipkan kucing pada teman beberapa hari."
        )
    ),

    Exercise(
        id = "u194_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 部 电影 的 故事 非常 贴近 生活",
        targetPinyin = "Zhè bù diànyǐng de gùshi fēicháng tiējìn shēnghuó",
        targetTranslation = "Cerita film ini sangat dekat dengan kehidupan nyata.",
        correctAnswer = "Cerita film ini sangat dekat dengan kehidupan nyata.",
        illustrationRes = 0,
        audioToSpeak = "这部电影的故事非常贴近生活",
        options = listOf(
            "Cerita film ini sangat dekat dengan kehidupan nyata.",
            "Naik pesawat tidak diizinkan membawa barang berbahaya.",
            "Mereka sudah menetapkan hubungan kerja sama jangka panjang.",
            "Bepergian wisata ingat membawa kartu identitas."
        )
    ),

    Exercise(
        id = "u194_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mendaki gunung harus selalu menjaga rekan.",
        targetHanzi = "登山 时 要 时刻 照顾 好 同伴",
        targetPinyin = "Dēngshān shí yào shíkè zhàogu hǎo tóngbàn",
        wordChips = listOf("要:yào", "时刻:shíkè", "好:hǎo", "照顾:zhàogu", "时:shí", "同伴:tóngbàn", "登山:Dēngshān"),
        correctAnswer = "登山,时,要,时刻,照顾,好,同伴",
        illustrationRes = 0,
        audioToSpeak = "登山时要时刻照顾好同伴"
    ),

    Exercise(
        id = "u194_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cerita film ini sangat dekat dengan kehidupan nyata.",
        targetHanzi = "这 部 电影 的 故事 非常 贴近 生活",
        targetPinyin = "Zhè bù diànyǐng de gùshi fēicháng tiējìn shēnghuó",
        wordChips = listOf("故事:gùshi", "非常:fēicháng", "这:Zhè", "部:bù", "电影:diànyǐng", "的:de", "生活:shēnghuó", "贴近:tiējìn"),
        correctAnswer = "这,部,电影,的,故事,非常,贴近,生活",
        audioToSpeak = "这部电影的故事非常贴近生活"
    )
)

val bab194Stage2Part2Exercises = listOf(
    Exercise(
        id = "u194_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贴近",
        targetPinyin = "tiējìn",
        targetTranslation = "mendekati / akrab dengan",
        correctAnswer = "mendekati / akrab dengan",
        audioToSpeak = "贴近",
        pictureOptions = listOf(
            PictureOption("u194_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u194_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u194_s2_p2_opt1_1", "mendekati / akrab dengan", "", R.drawable.art_rel_couple, true),
            PictureOption("u194_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u194_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "默默",
        targetPinyin = "mòmò",
        targetTranslation = "diam-diam / tanpa pamrih",
        correctAnswer = "diam-diam / tanpa pamrih",
        audioToSpeak = "默默",
        pictureOptions = listOf(
            PictureOption("u194_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u194_s2_p2_opt2_1", "diam-diam / tanpa pamrih", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u194_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u194_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u194_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同伴",
        targetPinyin = "tóngbàn",
        targetTranslation = "rekan / teman seperjalanan",
        correctAnswer = "rekan / teman seperjalanan",
        audioToSpeak = "同伴",
        pictureOptions = listOf(
            PictureOption("u194_s2_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u194_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u194_s2_p2_q3_pc1_opt2", "rekan / teman seperjalanan", "", R.drawable.art_two_friends, true),
            PictureOption("u194_s2_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u194_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s2_p2_m3_1", "同伴", "tóngbàn", "rekan / teman seperjalanan"),
            MatchPairItem("u194_s2_p2_m3_2", "贴近", "tiējìn", "mendekati / akrab dengan"),
            MatchPairItem("u194_s2_p2_m3_3", "默默", "mòmò", "diam-diam / tanpa pamrih")
        )
    ),

    Exercise(
        id = "u194_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendekati / akrab dengan",
        sentenceWithBlank = "贴近 (________)",
        targetHanzi = "贴近",
        targetPinyin = "tiējìn",
        correctAnswer = "tiejin",
        keyboardKeys = listOf("t", "i", "e", "j", "n", "a", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "贴近"
    ),

    Exercise(
        id = "u194_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diam-diam / tanpa pamrih",
        sentenceWithBlank = "默默 (________)",
        targetHanzi = "默默",
        targetPinyin = "mòmò",
        correctAnswer = "momo",
        keyboardKeys = listOf("m", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "默默"
    ),

    Exercise(
        id = "u194_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "母亲 总是 在 背后 默默 支持 着 我",
        targetPinyin = "Mǔqīn zǒngshì zài bèihòu mòmò zhīchí zhe wǒ",
        targetTranslation = "Ibu selalu mendukung saya diam-diam di belakang.",
        correctAnswer = "Ibu selalu mendukung saya diam-diam di belakang.",
        audioToSpeak = "母亲总是在背后默默支持着我",
        options = listOf(
            "Ibu selalu mendukung saya diam-diam di belakang.",
            "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
            "Saya menitipkan kucing pada teman beberapa hari.",
            "Naik pesawat tidak diizinkan membawa barang berbahaya."
        )
    ),

    Exercise(
        id = "u194_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "和 同伴 一起 旅行 快乐 会 加倍",
        targetPinyin = "Hé tóngbàn yìqǐ lǚxíng kuàilè huì jiābèi",
        targetTranslation = "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
        correctAnswer = "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
        illustrationRes = 0,
        audioToSpeak = "和同伴一起旅行快乐会加倍",
        options = listOf(
            "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
            "Mereka sudah menetapkan hubungan kerja sama jangka panjang.",
            "Bepergian wisata ingat membawa kartu identitas.",
            "Menerima telepon asing harus waspada penipu."
        )
    ),

    Exercise(
        id = "u194_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu selalu mendukung saya diam-diam di belakang.",
        targetHanzi = "母亲 总是 在 背后 默默 支持 着 我",
        targetPinyin = "Mǔqīn zǒngshì zài bèihòu mòmò zhīchí zhe wǒ",
        wordChips = listOf("默默:mòmò", "母亲:Mǔqīn", "总是:zǒngshì", "我:wǒ", "背后:bèihòu", "支持:zhīchí", "在:zài", "着:zhe"),
        correctAnswer = "母亲,总是,在,背后,默默,支持,着,我",
        illustrationRes = 0,
        audioToSpeak = "母亲总是在背后默默支持着我"
    ),

    Exercise(
        id = "u194_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
        targetHanzi = "和 同伴 一起 旅行 快乐 会 加倍",
        targetPinyin = "Hé tóngbàn yìqǐ lǚxíng kuàilè huì jiābèi",
        wordChips = listOf("会:huì", "一起:yìqǐ", "和:Hé", "旅行:lǚxíng", "同伴:tóngbàn", "快乐:kuàilè", "加倍:jiābèi"),
        correctAnswer = "和,同伴,一起,旅行,快乐,会,加倍",
        audioToSpeak = "和同伴一起旅行快乐会加倍"
    )
)
