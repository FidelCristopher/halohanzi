package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 271 - Stage 1: Poin Kunci, Faktor Utama & Menimbang
 * Kosakata: 要点 (yàodiǎn), 要素 (yàosù), 衡量 (héngliáng)
 */

val bab271Stage1Part1Exercises = listOf(
    Exercise(
        id = "u271_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "会议结束前经理总结了三条核心要点",
        targetPinyin = "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn",
        targetTranslation = "Sebelum rapat usai, manajer merangkum tiga poin utama.",
        dialogueSpeakerText = "健康与快乐是衡量幸福的重要标准",
        dialogueSpeakerPinyin = "Jiànkāngyǔ kuàilè shì héngliáng xìngfú de zhòngyào biāozhǔn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("经理:jīnglǐ", "会议:Huìyì", "要点:yàodiǎn", "了:le", "总结:zǒngjié", "结束前:jiéshùqián", "三条:sāntiáo", "核心:héxīn"),
        correctAnswer = "会议,结束前,经理,总结,了,三条,核心,要点",
        audioToSpeak = "会议结束前经理总结了三条核心要点。"
    ),
    Exercise(
        id = "u271_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "健康与快乐是衡量幸福的重要标准",
        targetPinyin = "Jiànkāngyǔ kuàilè shì héngliáng xìngfú de zhòngyào biāozhǔn",
        targetTranslation = "Kesehatan dan kebahagiaan adalah tolok ukur penting kebahagiaan.",
        dialogueSpeakerText = "会议结束前经理总结了三条核心要点",
        dialogueSpeakerPinyin = "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("健康与:Jiànkāngyǔ", "幸福:xìngfú", "快乐:kuàilè", "的:de", "重要:zhòngyào", "是:shì", "衡量:héngliáng", "标准:biāozhǔn"),
        correctAnswer = "健康与,快乐,是,衡量,幸福,的,重要,标准",
        audioToSpeak = "健康与快乐是衡量幸福的重要标准。"
    ),
    Exercise(
        id = "u271_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "会议结束前经理总结了三条核心要点",
        targetPinyin = "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn",
        targetTranslation = "Sebelum rapat usai, manajer merangkum tiga poin utama.",
        sentenceWithBlank = "____ 结束前 经理 总结 了 三条 核心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("会议:Huìyì", "要点:yàodiǎn", "经理:jīnglǐ", "了:le"),
        correctAnswer = "会议,要点",
        audioToSpeak = "会议结束前经理总结了三条核心要点。"
    ),
    Exercise(
        id = "u271_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "健康与快乐是衡量幸福的重要标准",
        targetPinyin = "Jiànkāngyǔ kuàilè shì héngliáng xìngfú de zhòngyào biāozhǔn",
        targetTranslation = "Kesehatan dan kebahagiaan adalah tolok ukur penting kebahagiaan.",
        sentenceWithBlank = "____ 快乐 是 衡量 幸福 的 重要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("健康与:Jiànkāngyǔ", "标准:biāozhǔn", "幸福:xìngfú", "快乐:kuàilè"),
        correctAnswer = "健康与,标准",
        audioToSpeak = "健康与快乐是衡量幸福的重要标准。"
    ),
    Exercise(
        id = "u271_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s1_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u271_s1_p1_p1_1", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s1_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u271_s1_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u271_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s1_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u271_s1_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u271_s1_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u271_s1_p1_p2_1", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u271_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衡量",
        targetPinyin = "héngliáng",
        targetTranslation = "menimbang / mengukur",
        correctAnswer = "menimbang / mengukur",
        audioToSpeak = "衡量",
        pictureOptions = listOf(
            PictureOption("u271_s1_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u271_s1_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u271_s1_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u271_s1_p1_q3_pc1_opt3", "menimbang / mengukur", "", R.drawable.art_expr_hmm_think, true)
        )
    ),
    Exercise(
        id = "u271_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听取",
        targetPinyin = "tīngqǔ",
        targetTranslation = "mendengarkan masukan",
        correctAnswer = "mendengarkan masukan",
        audioToSpeak = "听取",
        pictureOptions = listOf(
            PictureOption("u271_s1_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u271_s1_p1_q3_pc2_opt4", "mendengarkan masukan", "", R.drawable.art_action_listen, true),
            PictureOption("u271_s1_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u271_s1_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u271_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s1_p1_q3_1", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s1_p1_q3_2", "要素", "yàosù", "unsur penting / faktor"),
            MatchPairItem("u271_s1_p1_q3_3", "衡量", "héngliáng", "menimbang / mengukur"),
            MatchPairItem("u271_s1_p1_q3_4", "听取", "tīngqǔ", "mendengarkan masukan")
        )
    ),
    Exercise(
        id = "u271_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "poin utama",
        sentenceWithBlank = "要点 (________)",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        correctAnswer = "yaodian",
        keyboardKeys = listOf("y", "a", "o", "d", "i", "n", "e", "u", "b", "g", "h", "j"),
        audioToSpeak = "要点"
    ),
    Exercise(
        id = "u271_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unsur penting / faktor",
        sentenceWithBlank = "要素 (________)",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        correctAnswer = "yaosu",
        keyboardKeys = listOf("y", "a", "o", "s", "u", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "要素"
    ),
    Exercise(
        id = "u271_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 结束前 经理 总结 了 三条 核心 要点",
        targetPinyin = "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn",
        targetTranslation = "Sebelum rapat usai, manajer merangkum tiga poin utama.",
        options = listOf(
            "Sebelum rapat usai, manajer merangkum tiga poin utama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum rapat usai, manajer merangkum tiga poin utama.",
        audioToSpeak = "会议结束前经理总结了三条核心要点。"
    ),
    Exercise(
        id = "u271_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "健康与 快乐 是 衡量 幸福 的 重要 标准",
        targetPinyin = "Jiànkāngyǔ kuàilè shì héngliáng xìngfú de zhòngyào biāozhǔn",
        targetTranslation = "Kesehatan dan kebahagiaan adalah tolok ukur penting kebahagiaan.",
        options = listOf(
            "Kesehatan dan kebahagiaan adalah tolok ukur penting kebahagiaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kesehatan dan kebahagiaan adalah tolok ukur penting kebahagiaan.",
        audioToSpeak = "健康与快乐是衡量幸福的重要标准。"
    ),
    Exercise(
        id = "u271_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "会议 结束前 经理 总结 了 三条 核心 要点",
        targetPinyin = "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn",
        targetTranslation = "Sebelum rapat usai, manajer merangkum tiga poin utama.",
        sentenceWithBlank = "Sebelum rapat usai, manajer merangkum tiga ________.",
        options = listOf("poin utama", "mendengarkan masukan", "menimbang", "unsur penting"),
        correctAnswer = "poin utama",
        audioToSpeak = "会议结束前经理总结了三条核心要点。"
    ),
    Exercise(
        id = "u271_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum rapat usai, manajer merangkum tiga poin utama.",
        targetHanzi = "会议 结束前 经理 总结 了 三条 核心 要点",
        targetPinyin = "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn",
        wordChips = listOf("经理:jīnglǐ", "会议:Huìyì", "要点:yàodiǎn", "了:le", "总结:zǒngjié", "结束前:jiéshùqián", "三条:sāntiáo", "核心:héxīn"),
        correctAnswer = "会议,结束前,经理,总结,了,三条,核心,要点",
        illustrationRes = 0,
        audioToSpeak = "会议结束前经理总结了三条核心要点。"
    ),
    Exercise(
        id = "u271_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kesehatan dan kebahagiaan adalah tolok ukur penting kebahagiaan.",
        targetHanzi = "健康与 快乐 是 衡量 幸福 的 重要 标准",
        targetPinyin = "Jiànkāngyǔ kuàilè shì héngliáng xìngfú de zhòngyào biāozhǔn",
        wordChips = listOf("健康与:Jiànkāngyǔ", "幸福:xìngfú", "快乐:kuàilè", "的:de", "重要:zhòngyào", "是:shì", "衡量:héngliáng", "标准:biāozhǔn"),
        correctAnswer = "健康与,快乐,是,衡量,幸福,的,重要,标准",
        audioToSpeak = "健康与快乐是衡量幸福的重要标准。"
    )
)

val bab271Stage1Part2Exercises = listOf(
    Exercise(
        id = "u271_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s1_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u271_s1_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u271_s1_p2_p1_1", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s1_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u271_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衡量",
        targetPinyin = "héngliáng",
        targetTranslation = "menimbang / mengukur",
        correctAnswer = "menimbang / mengukur",
        audioToSpeak = "衡量",
        pictureOptions = listOf(
            PictureOption("u271_s1_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u271_s1_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u271_s1_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u271_s1_p2_p2_1", "menimbang / mengukur", "", R.drawable.art_expr_hmm_think, true)
        )
    ),
    Exercise(
        id = "u271_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s1_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u271_s1_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u271_s1_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u271_s1_p2_q3_pc1_opt1", "poin utama", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u271_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听取",
        targetPinyin = "tīngqǔ",
        targetTranslation = "mendengarkan masukan",
        correctAnswer = "mendengarkan masukan",
        audioToSpeak = "听取",
        pictureOptions = listOf(
            PictureOption("u271_s1_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u271_s1_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u271_s1_p2_q3_pc2_opt3", "mendengarkan masukan", "", R.drawable.art_action_listen, true),
            PictureOption("u271_s1_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u271_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s1_p2_q3_1", "要素", "yàosù", "unsur penting / faktor"),
            MatchPairItem("u271_s1_p2_q3_2", "衡量", "héngliáng", "menimbang / mengukur"),
            MatchPairItem("u271_s1_p2_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s1_p2_q3_4", "听取", "tīngqǔ", "mendengarkan masukan")
        )
    ),
    Exercise(
        id = "u271_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unsur penting / faktor",
        sentenceWithBlank = "要素 (________)",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        correctAnswer = "yaosu",
        keyboardKeys = listOf("y", "a", "o", "s", "u", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "要素"
    ),
    Exercise(
        id = "u271_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menimbang / mengukur",
        sentenceWithBlank = "衡量 (________)",
        targetHanzi = "衡量",
        targetPinyin = "héngliáng",
        correctAnswer = "hengliang",
        keyboardKeys = listOf("h", "e", "n", "g", "l", "i", "a", "o", "u", "b", "d", "j"),
        audioToSpeak = "衡量"
    ),
    Exercise(
        id = "u271_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沟通与 信任 是 团队 成功 的 关键 要素",
        targetPinyin = "Gōutōngyǔ xìnrèn shì tuánduì chénggōng de guānjiàn yàosù",
        targetTranslation = "Komunikasi dan kepercayaan adalah unsur kunci keberhasilan tim.",
        options = listOf(
            "Komunikasi dan kepercayaan adalah unsur kunci keberhasilan tim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Komunikasi dan kepercayaan adalah unsur kunci keberhasilan tim.",
        audioToSpeak = "沟通与信任是团队成功的关键要素。"
    ),
    Exercise(
        id = "u271_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "复习 时 先 记住 每章 的 知识 要点",
        targetPinyin = "Fùxí shí xiān jìzhù měizhāng de zhīshi yàodiǎn",
        targetTranslation = "Saat mengulang pelajaran, ingat dulu poin utama setiap bab.",
        options = listOf(
            "Saat mengulang pelajaran, ingat dulu poin utama setiap bab.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mengulang pelajaran, ingat dulu poin utama setiap bab.",
        audioToSpeak = "复习时先记住每章的知识要点。"
    ),
    Exercise(
        id = "u271_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "沟通与 信任 是 团队 成功 的 关键 要素",
        targetPinyin = "Gōutōngyǔ xìnrèn shì tuánduì chénggōng de guānjiàn yàosù",
        targetTranslation = "Komunikasi dan kepercayaan adalah unsur kunci keberhasilan tim.",
        sentenceWithBlank = "Arti dari 「要素」 adalah ________.",
        options = listOf("unsur penting", "menimbang", "poin utama", "mendengarkan masukan"),
        correctAnswer = "unsur penting",
        audioToSpeak = "沟通与信任是团队成功的关键要素。"
    ),
    Exercise(
        id = "u271_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunikasi dan kepercayaan adalah unsur kunci keberhasilan tim.",
        targetHanzi = "沟通与 信任 是 团队 成功 的 关键 要素",
        targetPinyin = "Gōutōngyǔ xìnrèn shì tuánduì chénggōng de guānjiàn yàosù",
        wordChips = listOf("沟通与:Gōutōngyǔ", "成功:chénggōng", "是:shì", "信任:xìnrèn", "关键:guānjiàn", "要素:yàosù", "团队:tuánduì", "的:de"),
        correctAnswer = "沟通与,信任,是,团队,成功,的,关键,要素",
        illustrationRes = 0,
        audioToSpeak = "沟通与信任是团队成功的关键要素。"
    ),
    Exercise(
        id = "u271_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat mengulang pelajaran, ingat dulu poin utama setiap bab.",
        targetHanzi = "复习 时 先 记住 每章 的 知识 要点",
        targetPinyin = "Fùxí shí xiān jìzhù měizhāng de zhīshi yàodiǎn",
        wordChips = listOf("记住:jìzhù", "每章:měizhāng", "的:de", "知识:zhīshi", "复习:Fùxí", "时:shí", "先:xiān", "要点:yàodiǎn"),
        correctAnswer = "复习,时,先,记住,每章,的,知识,要点",
        audioToSpeak = "复习时先记住每章的知识要点。"
    )
)
