package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 268 - Stage 2: Penuh, Cukup & Memadai
 * Kosakata: 十足 (shízú), 足 (zú), 足以 (zúyǐ)
 */

val bab268Stage2Part1Exercises = listOf(
    Exercise(
        id = "u268_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "充分准备之后他上台时信心十足",
        targetPinyin = "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú",
        targetTranslation = "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.",
        dialogueSpeakerText = "这杯鲜榨橙汁分量很足喝着很过瘾",
        dialogueSpeakerPinyin = "Zhèbēi xiānzhà chéngzhī fènliàng hěnzú hēzhe hěn guòyǐn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("之后:zhīhòu", "上台:shàngtái", "时:shí", "充分:Chōngfèn", "信心:xìnxīn", "十足:shízú", "他:tā", "准备:zhǔnbèi"),
        correctAnswer = "充分,准备,之后,他,上台,时,信心,十足",
        audioToSpeak = "充分准备之后他上台时信心十足。"
    ),
    Exercise(
        id = "u268_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这杯鲜榨橙汁分量很足喝着很过瘾",
        targetPinyin = "Zhèbēi xiānzhà chéngzhī fènliàng hěnzú hēzhe hěn guòyǐn",
        targetTranslation = "Porsi jus jeruk peras ini sangat penuh dan nikmat diminum.",
        dialogueSpeakerText = "充分准备之后他上台时信心十足",
        dialogueSpeakerPinyin = "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喝着:hēzhe", "橙汁:chéngzhī", "鲜榨:xiānzhà", "分量:fènliàng", "很足:hěnzú", "这杯:Zhèbēi", "过瘾:guòyǐn", "很:hěn"),
        correctAnswer = "这杯,鲜榨,橙汁,分量,很足,喝着,很,过瘾",
        audioToSpeak = "这杯鲜榨橙汁分量很足喝着很过瘾。"
    ),
    Exercise(
        id = "u268_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "充分准备之后他上台时信心十足",
        targetPinyin = "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú",
        targetTranslation = "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.",
        sentenceWithBlank = "____ 准备 之后 他 上台 时 信心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("充分:Chōngfèn", "十足:shízú", "之后:zhīhòu", "上台:shàngtái"),
        correctAnswer = "充分,十足",
        audioToSpeak = "充分准备之后他上台时信心十足。"
    ),
    Exercise(
        id = "u268_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这杯鲜榨橙汁分量很足喝着很过瘾",
        targetPinyin = "Zhèbēi xiānzhà chéngzhī fènliàng hěnzú hēzhe hěn guòyǐn",
        targetTranslation = "Porsi jus jeruk peras ini sangat penuh dan nikmat diminum.",
        sentenceWithBlank = "____ 鲜榨 橙汁 分量 很足 喝着 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这杯:Zhèbēi", "过瘾:guòyǐn", "喝着:hēzhe", "橙汁:chéngzhī"),
        correctAnswer = "这杯,过瘾",
        audioToSpeak = "这杯鲜榨橙汁分量很足喝着很过瘾。"
    ),
    Exercise(
        id = "u268_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十足",
        targetPinyin = "shízú",
        targetTranslation = "penuh / seratus persen",
        correctAnswer = "penuh / seratus persen",
        audioToSpeak = "十足",
        pictureOptions = listOf(
            PictureOption("u268_s2_p1_p1_1", "penuh / seratus persen", "", R.drawable.art_num_digits, true),
            PictureOption("u268_s2_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u268_s2_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u268_s2_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u268_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "足",
        targetPinyin = "zú",
        targetTranslation = "cukup / penuh",
        correctAnswer = "cukup / penuh",
        audioToSpeak = "足",
        pictureOptions = listOf(
            PictureOption("u268_s2_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u268_s2_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u268_s2_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u268_s2_p1_p2_1", "cukup / penuh", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u268_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s2_p1_q3_pc1_opt2", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s2_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u268_s2_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u268_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u268_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s2_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u268_s2_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u268_s2_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u268_s2_p1_q3_pc2_opt4", "ekstrem", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u268_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s2_p1_q3_1", "十足", "shízú", "penuh / seratus persen"),
            MatchPairItem("u268_s2_p1_q3_2", "足", "zú", "cukup / penuh"),
            MatchPairItem("u268_s2_p1_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s2_p1_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penuh / seratus persen",
        sentenceWithBlank = "十足 (________)",
        targetHanzi = "十足",
        targetPinyin = "shízú",
        correctAnswer = "shizu",
        keyboardKeys = listOf("s", "h", "i", "z", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "十足"
    ),
    Exercise(
        id = "u268_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / penuh",
        sentenceWithBlank = "足 (________)",
        targetHanzi = "足",
        targetPinyin = "zú",
        correctAnswer = "zu",
        keyboardKeys = listOf("z", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "足"
    ),
    Exercise(
        id = "u268_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "充分 准备 之后 他 上台 时 信心 十足",
        targetPinyin = "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú",
        targetTranslation = "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.",
        options = listOf(
            "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.",
        audioToSpeak = "充分准备之后他上台时信心十足。"
    ),
    Exercise(
        id = "u268_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这杯 鲜榨 橙汁 分量 很足 喝着 很 过瘾",
        targetPinyin = "Zhèbēi xiānzhà chéngzhī fènliàng hěnzú hēzhe hěn guòyǐn",
        targetTranslation = "Porsi jus jeruk peras ini sangat penuh dan nikmat diminum.",
        options = listOf(
            "Porsi jus jeruk peras ini sangat penuh dan nikmat diminum.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Porsi jus jeruk peras ini sangat penuh dan nikmat diminum.",
        audioToSpeak = "这杯鲜榨橙汁分量很足喝着很过瘾。"
    ),
    Exercise(
        id = "u268_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "充分 准备 之后 他 上台 时 信心 十足",
        targetPinyin = "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú",
        targetTranslation = "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.",
        sentenceWithBlank = "Setelah persiapan matang, dia naik panggung dengan percaya diri ________.",
        options = listOf("penuh", "sangat amat", "hebat", "ekstrem"),
        correctAnswer = "penuh",
        audioToSpeak = "充分准备之后他上台时信心十足。"
    ),
    Exercise(
        id = "u268_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.",
        targetHanzi = "充分 准备 之后 他 上台 时 信心 十足",
        targetPinyin = "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú",
        wordChips = listOf("之后:zhīhòu", "上台:shàngtái", "时:shí", "充分:Chōngfèn", "信心:xìnxīn", "十足:shízú", "他:tā", "准备:zhǔnbèi"),
        correctAnswer = "充分,准备,之后,他,上台,时,信心,十足",
        illustrationRes = 0,
        audioToSpeak = "充分准备之后他上台时信心十足。"
    ),
    Exercise(
        id = "u268_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Porsi jus jeruk peras ini sangat penuh dan nikmat diminum.",
        targetHanzi = "这杯 鲜榨 橙汁 分量 很足 喝着 很 过瘾",
        targetPinyin = "Zhèbēi xiānzhà chéngzhī fènliàng hěnzú hēzhe hěn guòyǐn",
        wordChips = listOf("喝着:hēzhe", "橙汁:chéngzhī", "鲜榨:xiānzhà", "分量:fènliàng", "很足:hěnzú", "这杯:Zhèbēi", "过瘾:guòyǐn", "很:hěn"),
        correctAnswer = "这杯,鲜榨,橙汁,分量,很足,喝着,很,过瘾",
        audioToSpeak = "这杯鲜榨橙汁分量很足喝着很过瘾。"
    )
)

val bab268Stage2Part2Exercises = listOf(
    Exercise(
        id = "u268_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "足",
        targetPinyin = "zú",
        targetTranslation = "cukup / penuh",
        correctAnswer = "cukup / penuh",
        audioToSpeak = "足",
        pictureOptions = listOf(
            PictureOption("u268_s2_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u268_s2_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u268_s2_p2_p1_1", "cukup / penuh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u268_s2_p2_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u268_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "足以",
        targetPinyin = "zúyǐ",
        targetTranslation = "cukup untuk",
        correctAnswer = "cukup untuk",
        audioToSpeak = "足以",
        pictureOptions = listOf(
            PictureOption("u268_s2_p2_p2_1", "cukup untuk", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s2_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u268_s2_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u268_s2_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u268_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s2_p2_q3_pc1_opt1", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s2_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u268_s2_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u268_s2_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u268_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s2_p2_q3_pc2_opt4", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s2_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u268_s2_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u268_s2_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u268_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s2_p2_q3_1", "足", "zú", "cukup / penuh"),
            MatchPairItem("u268_s2_p2_q3_2", "足以", "zúyǐ", "cukup untuk"),
            MatchPairItem("u268_s2_p2_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s2_p2_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / penuh",
        sentenceWithBlank = "足 (________)",
        targetHanzi = "足",
        targetPinyin = "zú",
        correctAnswer = "zu",
        keyboardKeys = listOf("z", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "足"
    ),
    Exercise(
        id = "u268_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup untuk",
        sentenceWithBlank = "足以 (________)",
        targetHanzi = "足以",
        targetPinyin = "zúyǐ",
        correctAnswer = "zuyi",
        keyboardKeys = listOf("z", "u", "y", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "足以"
    ),
    Exercise(
        id = "u268_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 证据 已经 足以 说明 事情 的 经过",
        targetPinyin = "Zhèxiē zhèngjù yǐjīng zúyǐ shuōmíng shìqing de jīngguò",
        targetTranslation = "Bukti-bukti ini sudah cukup untuk menjelaskan jalannya peristiwa.",
        options = listOf(
            "Bukti-bukti ini sudah cukup untuk menjelaskan jalannya peristiwa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bukti-bukti ini sudah cukup untuk menjelaskan jalannya peristiwa.",
        audioToSpeak = "这些证据已经足以说明事情的经过。"
    ),
    Exercise(
        id = "u268_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻人 精力 十足 熬夜 后 很快 就 恢复了",
        targetPinyin = "Niánqīngrén jīnglì shízú áoyè hòu hěnkuài jiù huīfùle",
        targetTranslation = "Anak muda tenaganya penuh, habis begadang cepat pulih lagi.",
        options = listOf(
            "Anak muda tenaganya penuh, habis begadang cepat pulih lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak muda tenaganya penuh, habis begadang cepat pulih lagi.",
        audioToSpeak = "年轻人精力十足熬夜后很快就恢复了。"
    ),
    Exercise(
        id = "u268_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这些 证据 已经 足以 说明 事情 的 经过",
        targetPinyin = "Zhèxiē zhèngjù yǐjīng zúyǐ shuōmíng shìqing de jīngguò",
        targetTranslation = "Bukti-bukti ini sudah cukup untuk menjelaskan jalannya peristiwa.",
        sentenceWithBlank = "Bukti-bukti ini sudah ________ untuk menjelaskan jalannya peristiwa.",
        options = listOf("ekstrem", "hebat", "cukup", "sangat amat"),
        correctAnswer = "cukup",
        audioToSpeak = "这些证据已经足以说明事情的经过。"
    ),
    Exercise(
        id = "u268_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bukti-bukti ini sudah cukup untuk menjelaskan jalannya peristiwa.",
        targetHanzi = "这些 证据 已经 足以 说明 事情 的 经过",
        targetPinyin = "Zhèxiē zhèngjù yǐjīng zúyǐ shuōmíng shìqing de jīngguò",
        wordChips = listOf("这些:Zhèxiē", "事情:shìqing", "说明:shuōmíng", "足以:zúyǐ", "证据:zhèngjù", "已经:yǐjīng", "经过:jīngguò", "的:de"),
        correctAnswer = "这些,证据,已经,足以,说明,事情,的,经过",
        illustrationRes = 0,
        audioToSpeak = "这些证据已经足以说明事情的经过。"
    ),
    Exercise(
        id = "u268_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak muda tenaganya penuh, habis begadang cepat pulih lagi.",
        targetHanzi = "年轻人 精力 十足 熬夜 后 很快 就 恢复了",
        targetPinyin = "Niánqīngrén jīnglì shízú áoyè hòu hěnkuài jiù huīfùle",
        wordChips = listOf("十足:shízú", "年轻人:Niánqīngrén", "恢复了:huīfùle", "很快:hěnkuài", "精力:jīnglì", "熬夜:áoyè", "后:hòu", "就:jiù"),
        correctAnswer = "年轻人,精力,十足,熬夜,后,很快,就,恢复了",
        audioToSpeak = "年轻人精力十足熬夜后很快就恢复了。"
    )
)
