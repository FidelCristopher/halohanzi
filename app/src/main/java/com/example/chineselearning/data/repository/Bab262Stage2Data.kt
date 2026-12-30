package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 262 - Stage 2: Tatap Muka, Dimensi & Berat Sebelah
 * Kosakata: 当面 (dāngmiàn), 层面 (céngmiàn), 片面 (piànmiàn)
 */

val bab262Stage2Part1Exercises = listOf(
    Exercise(
        id = "u262_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有重要的事情我们最好当面沟通清楚",
        targetPinyin = "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu",
        targetTranslation = "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.",
        dialogueSpeakerText = "看问题不能太片面要全面了解情况",
        dialogueSpeakerPinyin = "Kànwèntí bùnéng tài piànmiàn yào quánmiàn liǎojiě qíngkuàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:Yǒu", "事情:shìqing", "清楚:qīngchu", "我们:wǒmen", "沟通:gōutōng", "当面:dāngmiàn", "重要的:zhòngyàode", "最好:zuìhǎo"),
        correctAnswer = "有,重要的,事情,我们,最好,当面,沟通,清楚",
        audioToSpeak = "有重要的事情我们最好当面沟通清楚。"
    ),
    Exercise(
        id = "u262_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看问题不能太片面要全面了解情况",
        targetPinyin = "Kànwèntí bùnéng tài piànmiàn yào quánmiàn liǎojiě qíngkuàng",
        targetTranslation = "Melihat masalah tidak boleh sepihak, harus memahami keseluruhan situasi.",
        dialogueSpeakerText = "有重要的事情我们最好当面沟通清楚",
        dialogueSpeakerPinyin = "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不能:bùnéng", "全面:quánmiàn", "了解:liǎojiě", "太:tài", "要:yào", "看问题:Kànwèntí", "情况:qíngkuàng", "片面:piànmiàn"),
        correctAnswer = "看问题,不能,太,片面,要,全面,了解,情况",
        audioToSpeak = "看问题不能太片面要全面了解情况。"
    ),
    Exercise(
        id = "u262_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有重要的事情我们最好当面沟通清楚",
        targetPinyin = "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu",
        targetTranslation = "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.",
        sentenceWithBlank = "____ 重要的 事情 我们 最好 当面 沟通 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有:Yǒu", "清楚:qīngchu", "事情:shìqing", "我们:wǒmen"),
        correctAnswer = "有,清楚",
        audioToSpeak = "有重要的事情我们最好当面沟通清楚。"
    ),
    Exercise(
        id = "u262_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看问题不能太片面要全面了解情况",
        targetPinyin = "Kànwèntí bùnéng tài piànmiàn yào quánmiàn liǎojiě qíngkuàng",
        targetTranslation = "Melihat masalah tidak boleh sepihak, harus memahami keseluruhan situasi.",
        sentenceWithBlank = "____ 不能 太 片面 要 全面 了解 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看问题:Kànwèntí", "情况:qíngkuàng", "不能:bùnéng", "全面:quánmiàn"),
        correctAnswer = "看问题,情况",
        audioToSpeak = "看问题不能太片面要全面了解情况。"
    ),
    Exercise(
        id = "u262_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当面",
        targetPinyin = "dāngmiàn",
        targetTranslation = "secara langsung / tatap muka",
        correctAnswer = "secara langsung / tatap muka",
        audioToSpeak = "当面",
        pictureOptions = listOf(
            PictureOption("u262_s2_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u262_s2_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u262_s2_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u262_s2_p1_p1_1", "secara langsung / tatap muka", "", R.drawable.art_body_face, true)
        )
    ),
    Exercise(
        id = "u262_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "层面",
        targetPinyin = "céngmiàn",
        targetTranslation = "tingkatan / aspek",
        correctAnswer = "tingkatan / aspek",
        audioToSpeak = "层面",
        pictureOptions = listOf(
            PictureOption("u262_s2_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u262_s2_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u262_s2_p1_p2_1", "tingkatan / aspek", "", R.drawable.art_work_clipboard, true),
            PictureOption("u262_s2_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u262_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s2_p1_q3_pc1_opt1", "bahasa ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u262_s2_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u262_s2_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u262_s2_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u262_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s2_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u262_s2_p1_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u262_s2_p1_q3_pc2_opt2", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s2_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u262_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s2_p1_q3_1", "当面", "dāngmiàn", "secara langsung / tatap muka"),
            MatchPairItem("u262_s2_p1_q3_2", "层面", "céngmiàn", "tingkatan / aspek"),
            MatchPairItem("u262_s2_p1_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s2_p1_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara langsung / tatap muka",
        sentenceWithBlank = "当面 (________)",
        targetHanzi = "当面",
        targetPinyin = "dāngmiàn",
        correctAnswer = "dangmian",
        keyboardKeys = listOf("d", "a", "n", "g", "m", "i", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "当面"
    ),
    Exercise(
        id = "u262_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkatan / aspek",
        sentenceWithBlank = "层面 (________)",
        targetHanzi = "层面",
        targetPinyin = "céngmiàn",
        correctAnswer = "cengmian",
        keyboardKeys = listOf("c", "e", "n", "g", "m", "i", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "层面"
    ),
    Exercise(
        id = "u262_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 重要的 事情 我们 最好 当面 沟通 清楚",
        targetPinyin = "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu",
        targetTranslation = "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.",
        options = listOf(
            "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.",
        audioToSpeak = "有重要的事情我们最好当面沟通清楚。"
    ),
    Exercise(
        id = "u262_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看问题 不能 太 片面 要 全面 了解 情况",
        targetPinyin = "Kànwèntí bùnéng tài piànmiàn yào quánmiàn liǎojiě qíngkuàng",
        targetTranslation = "Melihat masalah tidak boleh sepihak, harus memahami keseluruhan situasi.",
        options = listOf(
            "Melihat masalah tidak boleh sepihak, harus memahami keseluruhan situasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melihat masalah tidak boleh sepihak, harus memahami keseluruhan situasi.",
        audioToSpeak = "看问题不能太片面要全面了解情况。"
    ),
    Exercise(
        id = "u262_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "有 重要的 事情 我们 最好 当面 沟通 清楚",
        targetPinyin = "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu",
        targetTranslation = "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.",
        sentenceWithBlank = "Arti dari 「当面」 adalah ________.",
        options = listOf("tertulis", "profil singkat", "bahasa ibu", "secara langsung"),
        correctAnswer = "secara langsung",
        audioToSpeak = "有重要的事情我们最好当面沟通清楚。"
    ),
    Exercise(
        id = "u262_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.",
        targetHanzi = "有 重要的 事情 我们 最好 当面 沟通 清楚",
        targetPinyin = "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu",
        wordChips = listOf("有:Yǒu", "事情:shìqing", "清楚:qīngchu", "我们:wǒmen", "沟通:gōutōng", "当面:dāngmiàn", "重要的:zhòngyàode", "最好:zuìhǎo"),
        correctAnswer = "有,重要的,事情,我们,最好,当面,沟通,清楚",
        illustrationRes = 0,
        audioToSpeak = "有重要的事情我们最好当面沟通清楚。"
    ),
    Exercise(
        id = "u262_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Melihat masalah tidak boleh sepihak, harus memahami keseluruhan situasi.",
        targetHanzi = "看问题 不能 太 片面 要 全面 了解 情况",
        targetPinyin = "Kànwèntí bùnéng tài piànmiàn yào quánmiàn liǎojiě qíngkuàng",
        wordChips = listOf("不能:bùnéng", "全面:quánmiàn", "了解:liǎojiě", "太:tài", "要:yào", "看问题:Kànwèntí", "情况:qíngkuàng", "片面:piànmiàn"),
        correctAnswer = "看问题,不能,太,片面,要,全面,了解,情况",
        audioToSpeak = "看问题不能太片面要全面了解情况。"
    )
)

val bab262Stage2Part2Exercises = listOf(
    Exercise(
        id = "u262_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "层面",
        targetPinyin = "céngmiàn",
        targetTranslation = "tingkatan / aspek",
        correctAnswer = "tingkatan / aspek",
        audioToSpeak = "层面",
        pictureOptions = listOf(
            PictureOption("u262_s2_p2_p1_1", "tingkatan / aspek", "", R.drawable.art_work_clipboard, true),
            PictureOption("u262_s2_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u262_s2_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u262_s2_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u262_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "片面",
        targetPinyin = "piànmiàn",
        targetTranslation = "berat sebelah / sepihak",
        correctAnswer = "berat sebelah / sepihak",
        audioToSpeak = "片面",
        pictureOptions = listOf(
            PictureOption("u262_s2_p2_p2_1", "berat sebelah / sepihak", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u262_s2_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u262_s2_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u262_s2_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u262_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s2_p2_q3_pc1_opt2", "bahasa ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u262_s2_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u262_s2_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u262_s2_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u262_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s2_p2_q3_pc2_opt1", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s2_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u262_s2_p2_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u262_s2_p2_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u262_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s2_p2_q3_1", "层面", "céngmiàn", "tingkatan / aspek"),
            MatchPairItem("u262_s2_p2_q3_2", "片面", "piànmiàn", "berat sebelah / sepihak"),
            MatchPairItem("u262_s2_p2_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s2_p2_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkatan / aspek",
        sentenceWithBlank = "层面 (________)",
        targetHanzi = "层面",
        targetPinyin = "céngmiàn",
        correctAnswer = "cengmian",
        keyboardKeys = listOf("c", "e", "n", "g", "m", "i", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "层面"
    ),
    Exercise(
        id = "u262_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat sebelah / sepihak",
        sentenceWithBlank = "片面 (________)",
        targetHanzi = "片面",
        targetPinyin = "piànmiàn",
        correctAnswer = "pianmian",
        keyboardKeys = listOf("p", "i", "a", "n", "m", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "片面"
    ),
    Exercise(
        id = "u262_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 方案 在 技术 层面 已经 完全 可行",
        targetPinyin = "Zhège fāng'àn zài jìshù céngmiàn yǐjīng wánquán kěxíng",
        targetTranslation = "Rencana ini dari aspek teknis sudah sepenuhnya dapat dijalankan.",
        options = listOf(
            "Rencana ini dari aspek teknis sudah sepenuhnya dapat dijalankan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rencana ini dari aspek teknis sudah sepenuhnya dapat dijalankan.",
        audioToSpeak = "这个方案在技术层面已经完全可行。"
    ),
    Exercise(
        id = "u262_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我 想 当面 向 你 表达 感谢",
        targetPinyin = "Míngtiān wǒ xiǎng dāngmiàn xiàng nǐ biǎodá gǎnxiè",
        targetTranslation = "Besok saya ingin mengucapkan terima kasih kepadamu secara langsung.",
        options = listOf(
            "Besok saya ingin mengucapkan terima kasih kepadamu secara langsung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok saya ingin mengucapkan terima kasih kepadamu secara langsung.",
        audioToSpeak = "明天我想当面向你表达感谢。"
    ),
    Exercise(
        id = "u262_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 方案 在 技术 层面 已经 完全 可行",
        targetPinyin = "Zhège fāng'àn zài jìshù céngmiàn yǐjīng wánquán kěxíng",
        targetTranslation = "Rencana ini dari aspek teknis sudah sepenuhnya dapat dijalankan.",
        sentenceWithBlank = "Arti dari 「层面」 adalah ________.",
        options = listOf("profil singkat", "tingkatan", "tertulis", "bahasa ibu"),
        correctAnswer = "tingkatan",
        audioToSpeak = "这个方案在技术层面已经完全可行。"
    ),
    Exercise(
        id = "u262_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rencana ini dari aspek teknis sudah sepenuhnya dapat dijalankan.",
        targetHanzi = "这个 方案 在 技术 层面 已经 完全 可行",
        targetPinyin = "Zhège fāng'àn zài jìshù céngmiàn yǐjīng wánquán kěxíng",
        wordChips = listOf("这个:Zhège", "已经:yǐjīng", "在:zài", "技术:jìshù", "可行:kěxíng", "方案:fāng'àn", "完全:wánquán", "层面:céngmiàn"),
        correctAnswer = "这个,方案,在,技术,层面,已经,完全,可行",
        illustrationRes = 0,
        audioToSpeak = "这个方案在技术层面已经完全可行。"
    ),
    Exercise(
        id = "u262_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok saya ingin mengucapkan terima kasih kepadamu secara langsung.",
        targetHanzi = "明天 我 想 当面 向 你 表达 感谢",
        targetPinyin = "Míngtiān wǒ xiǎng dāngmiàn xiàng nǐ biǎodá gǎnxiè",
        wordChips = listOf("想:xiǎng", "你:nǐ", "当面:dāngmiàn", "感谢:gǎnxiè", "我:wǒ", "明天:Míngtiān", "表达:biǎodá", "向:xiàng"),
        correctAnswer = "明天,我,想,当面,向,你,表达,感谢",
        audioToSpeak = "明天我想当面向你表达感谢。"
    )
)
