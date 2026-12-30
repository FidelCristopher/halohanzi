package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 52 - Stage 5: Kemajuan, Metode & Sederhana
 * Kosakata: 发展 (fāzhǎn), 方法 (fāngfǎ), 简单 (jiǎndān)
 */

val bab52Stage5Part1Exercises = listOf(
    Exercise(
        id = "u52_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "找到合适方法事半功倍",
        targetPinyin = "Zhǎodào héshì fāngfǎ shìbàngōngbèi",
        targetTranslation = "Menemukan metode yang tepat membuat hasil berlipat ganda.",
        dialogueSpeakerText = "这道家常菜做法很简单",
        dialogueSpeakerPinyin = "Zhèdào jiāchángcài zuòfǎ hěn jiǎndān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("事半功倍:shìbàngōngbèi", "合适:héshì", "找到:Zhǎodào", "方法:fāngfǎ"),
        correctAnswer = "找到,合适,方法,事半功倍",
        audioToSpeak = "找到合适方法事半功倍。"
    ),
    Exercise(
        id = "u52_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道家常菜做法很简单",
        targetPinyin = "Zhèdào jiāchángcài zuòfǎ hěn jiǎndān",
        targetTranslation = "Cara membuat masakan rumahan ini sangat sederhana.",
        dialogueSpeakerText = "找到合适方法事半功倍",
        dialogueSpeakerPinyin = "Zhǎodào héshì fāngfǎ shìbàngōngbèi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("简单:jiǎndān", "做法:zuòfǎ", "很:hěn", "这道:Zhèdào", "家常菜:jiāchángcài"),
        correctAnswer = "这道,家常菜,做法,很,简单",
        audioToSpeak = "这道家常菜做法很简单。"
    ),
    Exercise(
        id = "u52_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "找到合适方法事半功倍",
        targetPinyin = "Zhǎodào héshì fāngfǎ shìbàngōngbèi",
        targetTranslation = "Menemukan metode yang tepat membuat hasil berlipat ganda.",
        sentenceWithBlank = "____ 合适 方法 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("找到:Zhǎodào", "事半功倍:shìbàngōngbèi", "合适:héshì", "方法:fāngfǎ"),
        correctAnswer = "找到,事半功倍",
        audioToSpeak = "找到合适方法事半功倍。"
    ),
    Exercise(
        id = "u52_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道家常菜做法很简单",
        targetPinyin = "Zhèdào jiāchángcài zuòfǎ hěn jiǎndān",
        targetTranslation = "Cara membuat masakan rumahan ini sangat sederhana.",
        sentenceWithBlank = "____ 家常菜 做法 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这道:Zhèdào", "简单:jiǎndān", "做法:zuòfǎ", "很:hěn"),
        correctAnswer = "这道,简单",
        audioToSpeak = "这道家常菜做法很简单。"
    ),
    Exercise(
        id = "u52_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发展",
        targetPinyin = "fāzhǎn",
        targetTranslation = "kemajuan / berkembang",
        correctAnswer = "kemajuan / berkembang",
        audioToSpeak = "发展",
        pictureOptions = listOf(
            PictureOption("u52_s5_p1_p1_1", "kemajuan / berkembang", "", R.drawable.art_gram_future, true),
            PictureOption("u52_s5_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u52_s5_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u52_s5_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u52_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方法",
        targetPinyin = "fāngfǎ",
        targetTranslation = "metode / cara kerja",
        correctAnswer = "metode / cara kerja",
        audioToSpeak = "方法",
        pictureOptions = listOf(
            PictureOption("u52_s5_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u52_s5_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u52_s5_p1_p2_1", "metode / cara kerja", "", R.drawable.art_work_clipboard, true),
            PictureOption("u52_s5_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u52_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s5_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u52_s5_p1_q3_pc1_opt4", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s5_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u52_s5_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u52_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s5_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u52_s5_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u52_s5_p1_q3_pc2_opt4", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s5_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u52_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p1_q3_1", "发展", "fāzhǎn", "kemajuan / berkembang"),
            MatchPairItem("u52_s5_p1_q3_2", "方法", "fāngfǎ", "metode / cara kerja"),
            MatchPairItem("u52_s5_p1_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s5_p1_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemajuan / berkembang",
        sentenceWithBlank = "发展 (________)",
        targetHanzi = "发展",
        targetPinyin = "fāzhǎn",
        correctAnswer = "fazhan",
        keyboardKeys = listOf("f", "a", "z", "h", "n", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "发展"
    ),
    Exercise(
        id = "u52_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "metode / cara kerja",
        sentenceWithBlank = "方法 (________)",
        targetHanzi = "方法",
        targetPinyin = "fāngfǎ",
        correctAnswer = "fangfa",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "方法"
    ),
    Exercise(
        id = "u52_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "找到 合适 方法 事半功倍",
        targetPinyin = "Zhǎodào héshì fāngfǎ shìbàngōngbèi",
        targetTranslation = "Menemukan metode yang tepat membuat hasil berlipat ganda.",
        options = listOf(
            "Menemukan metode yang tepat membuat hasil berlipat ganda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menemukan metode yang tepat membuat hasil berlipat ganda.",
        audioToSpeak = "找到合适方法事半功倍。"
    ),
    Exercise(
        id = "u52_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这道 家常菜 做法 很 简单",
        targetPinyin = "Zhèdào jiāchángcài zuòfǎ hěn jiǎndān",
        targetTranslation = "Cara membuat masakan rumahan ini sangat sederhana.",
        options = listOf(
            "Cara membuat masakan rumahan ini sangat sederhana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cara membuat masakan rumahan ini sangat sederhana.",
        audioToSpeak = "这道家常菜做法很简单。"
    ),
    Exercise(
        id = "u52_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "找到 合适 方法 事半功倍",
        targetPinyin = "Zhǎodào héshì fāngfǎ shìbàngōngbèi",
        targetTranslation = "Menemukan metode yang tepat membuat hasil berlipat ganda.",
        sentenceWithBlank = "Arti dari 「发展」 adalah ________.",
        options = listOf("oleh (penanda pasif)", "kemajuan", "berubah menjadi", "partikel disposisi bǎ"),
        correctAnswer = "kemajuan",
        audioToSpeak = "找到合适方法事半功倍。"
    ),
    Exercise(
        id = "u52_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menemukan metode yang tepat membuat hasil berlipat ganda.",
        targetHanzi = "找到 合适 方法 事半功倍",
        targetPinyin = "Zhǎodào héshì fāngfǎ shìbàngōngbèi",
        wordChips = listOf("事半功倍:shìbàngōngbèi", "合适:héshì", "找到:Zhǎodào", "方法:fāngfǎ"),
        correctAnswer = "找到,合适,方法,事半功倍",
        illustrationRes = 0,
        audioToSpeak = "找到合适方法事半功倍。"
    ),
    Exercise(
        id = "u52_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cara membuat masakan rumahan ini sangat sederhana.",
        targetHanzi = "这道 家常菜 做法 很 简单",
        targetPinyin = "Zhèdào jiāchángcài zuòfǎ hěn jiǎndān",
        wordChips = listOf("简单:jiǎndān", "做法:zuòfǎ", "很:hěn", "这道:Zhèdào", "家常菜:jiāchángcài"),
        correctAnswer = "这道,家常菜,做法,很,简单",
        audioToSpeak = "这道家常菜做法很简单。"
    )
)

val bab52Stage5Part2Exercises = listOf(
    Exercise(
        id = "u52_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方法",
        targetPinyin = "fāngfǎ",
        targetTranslation = "metode / cara kerja",
        correctAnswer = "metode / cara kerja",
        audioToSpeak = "方法",
        pictureOptions = listOf(
            PictureOption("u52_s5_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u52_s5_p2_p1_1", "metode / cara kerja", "", R.drawable.art_work_clipboard, true),
            PictureOption("u52_s5_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u52_s5_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u52_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简单",
        targetPinyin = "jiǎndān",
        targetTranslation = "sederhana / ringkas",
        correctAnswer = "sederhana / ringkas",
        audioToSpeak = "简单",
        pictureOptions = listOf(
            PictureOption("u52_s5_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u52_s5_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u52_s5_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u52_s5_p2_p2_1", "sederhana / ringkas", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u52_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s5_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u52_s5_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u52_s5_p2_q3_pc1_opt4", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s5_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u52_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s5_p2_q3_pc2_opt3", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s5_p2_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u52_s5_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u52_s5_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u52_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p2_q3_1", "方法", "fāngfǎ", "metode / cara kerja"),
            MatchPairItem("u52_s5_p2_q3_2", "简单", "jiǎndān", "sederhana / ringkas"),
            MatchPairItem("u52_s5_p2_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s5_p2_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "metode / cara kerja",
        sentenceWithBlank = "方法 (________)",
        targetHanzi = "方法",
        targetPinyin = "fāngfǎ",
        correctAnswer = "fangfa",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "方法"
    ),
    Exercise(
        id = "u52_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sederhana / ringkas",
        sentenceWithBlank = "简单 (________)",
        targetHanzi = "简单",
        targetPinyin = "jiǎndān",
        correctAnswer = "jiandan",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "e", "o", "u", "b", "g", "h", "l"),
        audioToSpeak = "简单"
    ),
    Exercise(
        id = "u52_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着科技 快速发展 人们的 日常出行 变得越来越 便捷",
        targetPinyin = "Suízhekējì kuàisùfāzhǎn rénmende rìchángchūxíng biàndeyuèláiyuè biànjié",
        targetTranslation = "Seiring perkembangan pesat teknologi, mobilitas harian makin praktis.",
        options = listOf(
            "Seiring perkembangan pesat teknologi, mobilitas harian makin praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Seiring perkembangan pesat teknologi, mobilitas harian makin praktis.",
        audioToSpeak = "随着科技快速发展人们的日常出行变得越来越便捷。"
    ),
    Exercise(
        id = "u52_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把复杂 的任务拆解 成几个简单 步骤做 起来就 轻松多了",
        targetPinyin = "Bǎfùzá derènwuchāijiě chéngjǐgèjiǎndān bùzhòuzuò qǐláijiù qīngsōngduōle",
        targetTranslation = "Memecah tugas rumit menjadi beberapa langkah sederhana membuatnya jauh lebih ringan.",
        options = listOf(
            "Memecah tugas rumit menjadi beberapa langkah sederhana membuatnya jauh lebih ringan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Memecah tugas rumit menjadi beberapa langkah sederhana membuatnya jauh lebih ringan.",
        audioToSpeak = "把复杂的任务拆解成几个简单步骤做起来就轻松多了。"
    ),
    Exercise(
        id = "u52_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "随着科技 快速发展 人们的 日常出行 变得越来越 便捷",
        targetPinyin = "Suízhekējì kuàisùfāzhǎn rénmende rìchángchūxíng biàndeyuèláiyuè biànjié",
        targetTranslation = "Seiring perkembangan pesat teknologi, mobilitas harian makin praktis.",
        sentenceWithBlank = "Arti dari 「方法」 adalah ________.",
        options = listOf("oleh (penanda pasif)", "metode", "berubah menjadi", "partikel disposisi bǎ"),
        correctAnswer = "metode",
        audioToSpeak = "随着科技快速发展人们的日常出行变得越来越便捷。"
    ),
    Exercise(
        id = "u52_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seiring perkembangan pesat teknologi, mobilitas harian makin praktis.",
        targetHanzi = "随着科技 快速发展 人们的 日常出行 变得越来越 便捷",
        targetPinyin = "Suízhekējì kuàisùfāzhǎn rénmende rìchángchūxíng biàndeyuèláiyuè biànjié",
        wordChips = listOf("变得越来越:biàndeyuèláiyuè", "日常出行:rìchángchūxíng", "随着科技:Suízhekējì", "便捷:biànjié", "人们的:rénmende", "快速发展:kuàisùfāzhǎn"),
        correctAnswer = "随着科技,快速发展,人们的,日常出行,变得越来越,便捷",
        illustrationRes = 0,
        audioToSpeak = "随着科技快速发展人们的日常出行变得越来越便捷。"
    ),
    Exercise(
        id = "u52_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Memecah tugas rumit menjadi beberapa langkah sederhana membuatnya jauh lebih ringan.",
        targetHanzi = "把复杂 的任务拆解 成几个简单 步骤做 起来就 轻松多了",
        targetPinyin = "Bǎfùzá derènwuchāijiě chéngjǐgèjiǎndān bùzhòuzuò qǐláijiù qīngsōngduōle",
        wordChips = listOf("起来就:qǐláijiù", "成几个简单:chéngjǐgèjiǎndān", "轻松多了:qīngsōngduōle", "的任务拆解:derènwuchāijiě", "把复杂:Bǎfùzá", "步骤做:bùzhòuzuò"),
        correctAnswer = "把复杂,的任务拆解,成几个简单,步骤做,起来就,轻松多了",
        audioToSpeak = "把复杂的任务拆解成几个简单步骤做起来就轻松多了。"
    )
)
