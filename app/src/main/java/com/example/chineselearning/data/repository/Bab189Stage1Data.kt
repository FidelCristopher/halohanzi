package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab189Stage1Part1Exercises = listOf(
    Exercise(
        id = "u189_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "遇到问题要先反思自己",
        targetPinyin = "Yùdào wèntí yào xiān fǎnsī zìjǐ",
        targetTranslation = "Menghadapi masalah harus refleksi diri dulu.",
        dialogueSpeakerText = "他虽然很优秀但非常谦虚",
        dialogueSpeakerPinyin = "Tā suīrán hěn yōuxiù dàn fēicháng qiānxū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("问题:wèntí", "先:xiān", "反思:fǎnsī", "自己:zìjǐ", "遇到:Yùdào", "要:yào"),
        correctAnswer = "遇到,问题,要,先,反思,自己",
        audioToSpeak = "遇到问题要先反思自己"
    ),
    Exercise(
        id = "u189_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他虽然很优秀但非常谦虚",
        targetPinyin = "Tā suīrán hěn yōuxiù dàn fēicháng qiānxū",
        targetTranslation = "Meski sangat unggul dia tetap sangat rendah hati.",
        dialogueSpeakerText = "遇到问题要先反思自己",
        dialogueSpeakerPinyin = "Yùdào wèntí yào xiān fǎnsī zìjǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "非常:fēicháng", "谦虚:qiānxū", "但:dàn", "很:hěn", "优秀:yōuxiù", "虽然:suīrán"),
        correctAnswer = "他,虽然,很,优秀,但,非常,谦虚",
        audioToSpeak = "他虽然很优秀但非常谦虚"
    ),
    Exercise(
        id = "u189_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "遇到问题要先反思自己",
        targetPinyin = "Yùdào wèntí yào xiān fǎnsī zìjǐ",
        targetTranslation = "Menghadapi masalah harus refleksi diri dulu.",
        sentenceWithBlank = "____ 问题 要 先 反思 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("遇到:Yùdào", "自己:zìjǐ", "问题:wèntí", "先:xiān"),
        correctAnswer = "遇到,自己",
        audioToSpeak = "遇到问题要先反思自己"
    ),
    Exercise(
        id = "u189_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他虽然很优秀但非常谦虚",
        targetPinyin = "Tā suīrán hěn yōuxiù dàn fēicháng qiānxū",
        targetTranslation = "Meski sangat unggul dia tetap sangat rendah hati.",
        sentenceWithBlank = "____ 虽然 很 优秀 但 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "谦虚:qiānxū", "非常:fēicháng", "但:dàn"),
        correctAnswer = "他,谦虚",
        audioToSpeak = "他虽然很优秀但非常谦虚"
    ),
    Exercise(
        id = "u189_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反思",
        targetPinyin = "fǎnsī",
        targetTranslation = "merefleksikan diri",
        correctAnswer = "merefleksikan diri",
        audioToSpeak = "反思",
        pictureOptions = listOf(
            PictureOption("u189_s1_p1_opt1_1", "merefleksikan diri", "", R.drawable.art_edu_study, true),
            PictureOption("u189_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u189_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u189_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u189_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谦虚",
        targetPinyin = "qiānxū",
        targetTranslation = "rendah hati",
        correctAnswer = "rendah hati",
        audioToSpeak = "谦虚",
        pictureOptions = listOf(
            PictureOption("u189_s1_p1_opt2_1", "rendah hati", "", R.drawable.art_work_gentleman, true),
            PictureOption("u189_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u189_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u189_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u189_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夸",
        targetPinyin = "kuā",
        targetTranslation = "memuji",
        correctAnswer = "memuji",
        audioToSpeak = "夸",
        pictureOptions = listOf(
            PictureOption("u189_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u189_s1_p1_q3_pc1_opt3", "memuji", "", R.drawable.art_body_mouth, true),
            PictureOption("u189_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u189_s1_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u189_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s1_p1_m3_1", "反思", "fǎnsī", "merefleksikan diri"),
            MatchPairItem("u189_s1_p1_m3_2", "谦虚", "qiānxū", "rendah hati"),
            MatchPairItem("u189_s1_p1_m3_3", "夸", "kuā", "memuji")
        )
    ),

    Exercise(
        id = "u189_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merefleksikan diri",
        sentenceWithBlank = "反思 (________)",
        targetHanzi = "反思",
        targetPinyin = "fǎnsī",
        correctAnswer = "fansi",
        keyboardKeys = listOf("f", "a", "n", "s", "i", "e", "o", "u", "g", "h", "t", "l"),
        audioToSpeak = "反思"
    ),

    Exercise(
        id = "u189_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rendah hati",
        sentenceWithBlank = "谦虚 (________)",
        targetHanzi = "谦虚",
        targetPinyin = "qiānxū",
        correctAnswer = "qianxu",
        keyboardKeys = listOf("q", "i", "a", "n", "x", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "谦虚"
    ),

    Exercise(
        id = "u189_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 问题 要 先 反思 自己",
        targetPinyin = "Yùdào wèntí yào xiān fǎnsī zìjǐ",
        targetTranslation = "Menghadapi masalah harus refleksi diri dulu.",
        correctAnswer = "Menghadapi masalah harus refleksi diri dulu.",
        audioToSpeak = "遇到问题要先反思自己",
        options = listOf(
            "Menghadapi masalah harus refleksi diri dulu.",
            "Kita harus menghormati privasi orang lain.",
            "Semua orang mendaftar menjadi relawan secara sukarela.",
            "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain."
        )
    ),

    Exercise(
        id = "u189_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 虽然 很 优秀 但 非常 谦虚",
        targetPinyin = "Tā suīrán hěn yōuxiù dàn fēicháng qiānxū",
        targetTranslation = "Meski sangat unggul dia tetap sangat rendah hati.",
        correctAnswer = "Meski sangat unggul dia tetap sangat rendah hati.",
        illustrationRes = 0,
        audioToSpeak = "他虽然很优秀但非常谦虚",
        options = listOf(
            "Meski sangat unggul dia tetap sangat rendah hati.",
            "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain.",
            "Saat berselancar di internet harus jaga privasi pribadi.",
            "Standar estetika setiap orang berbeda-beda."
        )
    ),

    Exercise(
        id = "u189_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi masalah harus refleksi diri dulu.",
        targetHanzi = "遇到 问题 要 先 反思 自己",
        targetPinyin = "Yùdào wèntí yào xiān fǎnsī zìjǐ",
        wordChips = listOf("问题:wèntí", "先:xiān", "反思:fǎnsī", "自己:zìjǐ", "遇到:Yùdào", "要:yào"),
        correctAnswer = "遇到,问题,要,先,反思,自己",
        illustrationRes = 0,
        audioToSpeak = "遇到问题要先反思自己"
    ),

    Exercise(
        id = "u189_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski sangat unggul dia tetap sangat rendah hati.",
        targetHanzi = "他 虽然 很 优秀 但 非常 谦虚",
        targetPinyin = "Tā suīrán hěn yōuxiù dàn fēicháng qiānxū",
        wordChips = listOf("他:Tā", "非常:fēicháng", "谦虚:qiānxū", "但:dàn", "很:hěn", "优秀:yōuxiù", "虽然:suīrán"),
        correctAnswer = "他,虽然,很,优秀,但,非常,谦虚",
        audioToSpeak = "他虽然很优秀但非常谦虚"
    )
)

val bab189Stage1Part2Exercises = listOf(
    Exercise(
        id = "u189_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谦虚",
        targetPinyin = "qiānxū",
        targetTranslation = "rendah hati",
        correctAnswer = "rendah hati",
        audioToSpeak = "谦虚",
        pictureOptions = listOf(
            PictureOption("u189_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u189_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u189_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u189_s1_p2_opt1_1", "rendah hati", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u189_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夸",
        targetPinyin = "kuā",
        targetTranslation = "memuji",
        correctAnswer = "memuji",
        audioToSpeak = "夸",
        pictureOptions = listOf(
            PictureOption("u189_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u189_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u189_s1_p2_opt2_1", "memuji", "", R.drawable.art_body_mouth, true),
            PictureOption("u189_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u189_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反思",
        targetPinyin = "fǎnsī",
        targetTranslation = "merefleksikan diri",
        correctAnswer = "merefleksikan diri",
        audioToSpeak = "反思",
        pictureOptions = listOf(
            PictureOption("u189_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u189_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u189_s1_p2_q3_pc1_opt1", "merefleksikan diri", "", R.drawable.art_edu_study, true),
            PictureOption("u189_s1_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u189_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s1_p2_m3_1", "反思", "fǎnsī", "merefleksikan diri"),
            MatchPairItem("u189_s1_p2_m3_2", "谦虚", "qiānxū", "rendah hati"),
            MatchPairItem("u189_s1_p2_m3_3", "夸", "kuā", "memuji")
        )
    ),

    Exercise(
        id = "u189_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rendah hati",
        sentenceWithBlank = "谦虚 (________)",
        targetHanzi = "谦虚",
        targetPinyin = "qiānxū",
        correctAnswer = "qianxu",
        keyboardKeys = listOf("q", "i", "a", "n", "x", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "谦虚"
    ),

    Exercise(
        id = "u189_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memuji",
        sentenceWithBlank = "夸 (________)",
        targetHanzi = "夸",
        targetPinyin = "kuā",
        correctAnswer = "kua",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "夸"
    ),

    Exercise(
        id = "u189_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 夸 她 的 作文 写 得 很 生动",
        targetPinyin = "Lǎoshī kuā tā de zuòwén xiě de hěn shēngdòng",
        targetTranslation = "Guru memuji karangannya ditulis dengan sangat hidup.",
        correctAnswer = "Guru memuji karangannya ditulis dengan sangat hidup.",
        audioToSpeak = "老师夸她的作文写得很生动",
        options = listOf(
            "Guru memuji karangannya ditulis dengan sangat hidup.",
            "Semua orang mendaftar menjadi relawan secara sukarela.",
            "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain.",
            "Saat berselancar di internet harus jaga privasi pribadi."
        )
    ),

    Exercise(
        id = "u189_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谦虚 使 人 不断 进步",
        targetPinyin = "Qiānxū shǐ rén búduàn jìnbù",
        targetTranslation = "Kerendahan hati membuat orang terus maju.",
        correctAnswer = "Kerendahan hati membuat orang terus maju.",
        illustrationRes = 0,
        audioToSpeak = "谦虚使人不断进步",
        options = listOf(
            "Kerendahan hati membuat orang terus maju.",
            "Saat berselancar di internet harus jaga privasi pribadi.",
            "Standar estetika setiap orang berbeda-beda.",
            "Dia memaparkan jalannya peristiwa dengan jelas."
        )
    ),

    Exercise(
        id = "u189_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memuji karangannya ditulis dengan sangat hidup.",
        targetHanzi = "老师 夸 她 的 作文 写 得 很 生动",
        targetPinyin = "Lǎoshī kuā tā de zuòwén xiě de hěn shēngdòng",
        wordChips = listOf("生动:shēngdòng", "写:xiě", "的:de", "作文:zuòwén", "很:hěn", "夸:kuā", "她:tā", "得:de", "老师:Lǎoshī"),
        correctAnswer = "老师,夸,她,的,作文,写,得,很,生动",
        illustrationRes = 0,
        audioToSpeak = "老师夸她的作文写得很生动"
    ),

    Exercise(
        id = "u189_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerendahan hati membuat orang terus maju.",
        targetHanzi = "谦虚 使 人 不断 进步",
        targetPinyin = "Qiānxū shǐ rén búduàn jìnbù",
        wordChips = listOf("使:shǐ", "谦虚:Qiānxū", "人:rén", "不断:búduàn", "进步:jìnbù"),
        correctAnswer = "谦虚,使,人,不断,进步",
        audioToSpeak = "谦虚使人不断进步"
    )
)
