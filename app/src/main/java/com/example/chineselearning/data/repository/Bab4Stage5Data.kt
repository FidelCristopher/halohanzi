package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 5: Sekarang, Jam & Menit
 * Kosakata: 现在 (xiànzài), 点 (diǎn), 分 (fēn)
 */

val bab4Stage5Part1Exercises = listOf(
    Exercise(
        id = "u4_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在几点了",
        targetPinyin = "Xiànzài jǐ diǎn le",
        targetTranslation = "Sekarang pukul berapa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "点:diǎn", "几:jǐ", "现在:Xiànzài"),
        correctAnswer = "现在,几,点,了",
        audioToSpeak = "现在几点了。"
    ),
    Exercise(
        id = "u4_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在八点十分",
        targetPinyin = "Xiànzài bā diǎn shí fēn",
        targetTranslation = "Sekarang pukul delapan lewat sepuluh.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("点:diǎn", "十:shí", "分:fēn", "八:bā", "现在:Xiànzài"),
        correctAnswer = "现在,八,点,十,分",
        audioToSpeak = "现在八点十分。"
    ),
    Exercise(
        id = "u4_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在几点了",
        targetPinyin = "Xiànzài jǐ diǎn le",
        targetTranslation = "Sekarang pukul berapa?",
        sentenceWithBlank = "____ 几 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "了:le", "点:diǎn", "几:jǐ"),
        correctAnswer = "现在,了",
        audioToSpeak = "现在几点了。"
    ),
    Exercise(
        id = "u4_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在八点十分",
        targetPinyin = "Xiànzài bā diǎn shí fēn",
        targetTranslation = "Sekarang pukul delapan lewat sepuluh.",
        sentenceWithBlank = "____ 八 点 十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "分:fēn", "点:diǎn", "十:shí"),
        correctAnswer = "现在,分",
        audioToSpeak = "现在八点十分。"
    ),
    Exercise(
        id = "u4_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现在",
        targetPinyin = "xiànzài",
        targetTranslation = "sekarang",
        correctAnswer = "sekarang",
        audioToSpeak = "现在",
        pictureOptions = listOf(
            PictureOption("u4_s5_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u4_s5_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u4_s5_p1_p1_1", "sekarang", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s5_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u4_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "jam / pukul",
        correctAnswer = "jam / pukul",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u4_s5_p1_p2_1", "jam / pukul", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s5_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u4_s5_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u4_s5_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u4_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s5_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u4_s5_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u4_s5_p1_q3_pc1_opt1", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s5_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u4_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s5_p1_q3_pc2_opt1", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s5_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u4_s5_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u4_s5_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u4_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s5_p1_q3_1", "现在", "xiànzài", "sekarang"),
            MatchPairItem("u4_s5_p1_q3_2", "点", "diǎn", "jam / pukul"),
            MatchPairItem("u4_s5_p1_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s5_p1_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekarang",
        sentenceWithBlank = "现在 (________)",
        targetHanzi = "现在",
        targetPinyin = "xiànzài",
        correctAnswer = "xianzai",
        keyboardKeys = listOf("x", "i", "a", "n", "z", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "现在"
    ),
    Exercise(
        id = "u4_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam / pukul",
        sentenceWithBlank = "点 (________)",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        correctAnswer = "dian",
        keyboardKeys = listOf("d", "i", "a", "n", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "点"
    ),
    Exercise(
        id = "u4_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 几 点 了",
        targetPinyin = "Xiànzài jǐ diǎn le",
        targetTranslation = "Sekarang pukul berapa?",
        options = listOf(
            "Sekarang pukul berapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang pukul berapa?",
        audioToSpeak = "现在几点了。"
    ),
    Exercise(
        id = "u4_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 八 点 十 分",
        targetPinyin = "Xiànzài bā diǎn shí fēn",
        targetTranslation = "Sekarang pukul delapan lewat sepuluh.",
        options = listOf(
            "Sekarang pukul delapan lewat sepuluh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang pukul delapan lewat sepuluh.",
        audioToSpeak = "现在八点十分。"
    ),
    Exercise(
        id = "u4_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 几 点 了",
        targetPinyin = "Xiànzài jǐ diǎn le",
        targetTranslation = "Sekarang pukul berapa?",
        sentenceWithBlank = "________ pukul berapa?",
        options = listOf("besok", "sekarang", "hari ini", "kemarin"),
        correctAnswer = "sekarang",
        audioToSpeak = "现在几点了。"
    ),
    Exercise(
        id = "u4_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang pukul berapa?",
        targetHanzi = "现在 几 点 了",
        targetPinyin = "Xiànzài jǐ diǎn le",
        wordChips = listOf("了:le", "点:diǎn", "几:jǐ", "现在:Xiànzài"),
        correctAnswer = "现在,几,点,了",
        illustrationRes = 0,
        audioToSpeak = "现在几点了。"
    ),
    Exercise(
        id = "u4_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekarang pukul delapan lewat sepuluh.",
        targetHanzi = "现在 八 点 十 分",
        targetPinyin = "Xiànzài bā diǎn shí fēn",
        wordChips = listOf("点:diǎn", "十:shí", "分:fēn", "八:bā", "现在:Xiànzài"),
        correctAnswer = "现在,八,点,十,分",
        audioToSpeak = "现在八点十分。"
    )
)

val bab4Stage5Part2Exercises = listOf(
    Exercise(
        id = "u4_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "jam / pukul",
        correctAnswer = "jam / pukul",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u4_s5_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u4_s5_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u4_s5_p2_p1_1", "jam / pukul", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s5_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u4_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分",
        targetPinyin = "fēn",
        targetTranslation = "menit",
        correctAnswer = "menit",
        audioToSpeak = "分",
        pictureOptions = listOf(
            PictureOption("u4_s5_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u4_s5_p2_p2_1", "menit", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s5_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u4_s5_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u4_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s5_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u4_s5_p2_q3_pc1_opt2", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s5_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u4_s5_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u4_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s5_p2_q3_pc2_opt3", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s5_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u4_s5_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u4_s5_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u4_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s5_p2_q3_1", "点", "diǎn", "jam / pukul"),
            MatchPairItem("u4_s5_p2_q3_2", "分", "fēn", "menit"),
            MatchPairItem("u4_s5_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s5_p2_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam / pukul",
        sentenceWithBlank = "点 (________)",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        correctAnswer = "dian",
        keyboardKeys = listOf("d", "i", "a", "n", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "点"
    ),
    Exercise(
        id = "u4_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menit",
        sentenceWithBlank = "分 (________)",
        targetHanzi = "分",
        targetPinyin = "fēn",
        correctAnswer = "fen",
        keyboardKeys = listOf("f", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "分"
    ),
    Exercise(
        id = "u4_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 九点 了 我们 出发 吧",
        targetPinyin = "Xiànzài jiǔdiǎn le wǒmen chūfā ba",
        targetTranslation = "Sekarang sudah pukul sembilan, yuk kita berangkat.",
        options = listOf(
            "Sekarang sudah pukul sembilan, yuk kita berangkat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang sudah pukul sembilan, yuk kita berangkat.",
        audioToSpeak = "现在九点了我们出发吧。"
    ),
    Exercise(
        id = "u4_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "火车 十 点 二十 分 开车",
        targetPinyin = "Huǒchē shí diǎn èrshí fēn kāichē",
        targetTranslation = "Kereta api berangkat pukul sepuluh lewat dua puluh.",
        options = listOf(
            "Kereta api berangkat pukul sepuluh lewat dua puluh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kereta api berangkat pukul sepuluh lewat dua puluh.",
        audioToSpeak = "火车十点二十分开车。"
    ),
    Exercise(
        id = "u4_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 九点 了 我们 出发 吧",
        targetPinyin = "Xiànzài jiǔdiǎn le wǒmen chūfā ba",
        targetTranslation = "Sekarang sudah pukul sembilan, yuk kita berangkat.",
        sentenceWithBlank = "Arti dari 「点」 adalah ________.",
        options = listOf("besok", "kemarin", "jam", "hari ini"),
        correctAnswer = "jam",
        audioToSpeak = "现在九点了我们出发吧。"
    ),
    Exercise(
        id = "u4_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang sudah pukul sembilan, yuk kita berangkat.",
        targetHanzi = "现在 九点 了 我们 出发 吧",
        targetPinyin = "Xiànzài jiǔdiǎn le wǒmen chūfā ba",
        wordChips = listOf("九点:jiǔdiǎn", "了:le", "我们:wǒmen", "吧:ba", "出发:chūfā", "现在:Xiànzài"),
        correctAnswer = "现在,九点,了,我们,出发,吧",
        illustrationRes = 0,
        audioToSpeak = "现在九点了我们出发吧。"
    ),
    Exercise(
        id = "u4_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kereta api berangkat pukul sepuluh lewat dua puluh.",
        targetHanzi = "火车 十 点 二十 分 开车",
        targetPinyin = "Huǒchē shí diǎn èrshí fēn kāichē",
        wordChips = listOf("分:fēn", "火车:Huǒchē", "点:diǎn", "二十:èrshí", "开车:kāichē", "十:shí"),
        correctAnswer = "火车,十,点,二十,分,开车",
        audioToSpeak = "火车十点二十分开车。"
    )
)
