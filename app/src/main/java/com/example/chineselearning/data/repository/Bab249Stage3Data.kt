package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 249 - Stage 3: Menarik Kembali, Melemah & Tertutup
 * Kosakata: 撤回 (chèhuí), 减弱 (jiǎnruò), 封闭 (fēngbì)
 */

val bab249Stage3Part1Exercises = listOf(
    Exercise(
        id = "u249_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "发错消息后两分钟内可以撤回",
        targetPinyin = "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí",
        targetTranslation = "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.",
        dialogueSpeakerText = "傍晚时分台风的风力已经明显减弱",
        dialogueSpeakerPinyin = "Bàngwǎn shífēn táifēng de fēnglì yǐjīng míngxiǎn jiǎnruò",
        dialogueBlankIsFirst = true,
        wordChips = listOf("内:nèi", "后:hòu", "可以:kěyǐ", "消息:xiāoxi", "两分钟:liǎngfēnzhōng", "撤回:chèhuí", "发错:Fācuò"),
        correctAnswer = "发错,消息,后,两分钟,内,可以,撤回",
        audioToSpeak = "发错消息后两分钟内可以撤回。"
    ),
    Exercise(
        id = "u249_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "傍晚时分台风的风力已经明显减弱",
        targetPinyin = "Bàngwǎn shífēn táifēng de fēnglì yǐjīng míngxiǎn jiǎnruò",
        targetTranslation = "Menjelang sore, kekuatan angin topan sudah melemah drastis.",
        dialogueSpeakerText = "发错消息后两分钟内可以撤回",
        dialogueSpeakerPinyin = "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时分:shífēn", "的:de", "风力:fēnglì", "减弱:jiǎnruò", "傍晚:Bàngwǎn", "明显:míngxiǎn", "已经:yǐjīng", "台风:táifēng"),
        correctAnswer = "傍晚,时分,台风,的,风力,已经,明显,减弱",
        audioToSpeak = "傍晚时分台风的风力已经明显减弱。"
    ),
    Exercise(
        id = "u249_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "发错消息后两分钟内可以撤回",
        targetPinyin = "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí",
        targetTranslation = "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.",
        sentenceWithBlank = "____ 消息 后 两分钟 内 可以 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("发错:Fācuò", "撤回:chèhuí", "内:nèi", "后:hòu"),
        correctAnswer = "发错,撤回",
        audioToSpeak = "发错消息后两分钟内可以撤回。"
    ),
    Exercise(
        id = "u249_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "傍晚时分台风的风力已经明显减弱",
        targetPinyin = "Bàngwǎn shífēn táifēng de fēnglì yǐjīng míngxiǎn jiǎnruò",
        targetTranslation = "Menjelang sore, kekuatan angin topan sudah melemah drastis.",
        sentenceWithBlank = "____ 时分 台风 的 风力 已经 明显 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("傍晚:Bàngwǎn", "减弱:jiǎnruò", "时分:shífēn", "的:de"),
        correctAnswer = "傍晚,减弱",
        audioToSpeak = "傍晚时分台风的风力已经明显减弱。"
    ),
    Exercise(
        id = "u249_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撤回",
        targetPinyin = "chèhuí",
        targetTranslation = "menarik kembali pesan",
        correctAnswer = "menarik kembali pesan",
        audioToSpeak = "撤回",
        pictureOptions = listOf(
            PictureOption("u249_s3_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u249_s3_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u249_s3_p1_p1_1", "menarik kembali pesan", "", R.drawable.art_digi_communication, true),
            PictureOption("u249_s3_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u249_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减弱",
        targetPinyin = "jiǎnruò",
        targetTranslation = "melemah / berkurang",
        correctAnswer = "melemah / berkurang",
        audioToSpeak = "减弱",
        pictureOptions = listOf(
            PictureOption("u249_s3_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u249_s3_p1_p2_1", "melemah / berkurang", "", R.drawable.art_two_friends, true),
            PictureOption("u249_s3_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u249_s3_p1_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u249_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s3_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u249_s3_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u249_s3_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u249_s3_p1_q3_pc1_opt3", "diplomasi", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u249_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s3_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u249_s3_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u249_s3_p1_q3_pc2_opt3", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s3_p1_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u249_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s3_p1_q3_1", "撤回", "chèhuí", "menarik kembali pesan"),
            MatchPairItem("u249_s3_p1_q3_2", "减弱", "jiǎnruò", "melemah / berkurang"),
            MatchPairItem("u249_s3_p1_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s3_p1_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik kembali pesan",
        sentenceWithBlank = "撤回 (________)",
        targetHanzi = "撤回",
        targetPinyin = "chèhuí",
        correctAnswer = "chehui",
        keyboardKeys = listOf("c", "h", "e", "u", "i", "a", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "撤回"
    ),
    Exercise(
        id = "u249_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melemah / berkurang",
        sentenceWithBlank = "减弱 (________)",
        targetHanzi = "减弱",
        targetPinyin = "jiǎnruò",
        correctAnswer = "jianruo",
        keyboardKeys = listOf("j", "i", "a", "n", "r", "u", "o", "e", "b", "d", "g", "h"),
        audioToSpeak = "减弱"
    ),
    Exercise(
        id = "u249_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发错 消息 后 两分钟 内 可以 撤回",
        targetPinyin = "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí",
        targetTranslation = "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.",
        options = listOf(
            "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.",
        audioToSpeak = "发错消息后两分钟内可以撤回。"
    ),
    Exercise(
        id = "u249_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 时分 台风 的 风力 已经 明显 减弱",
        targetPinyin = "Bàngwǎn shífēn táifēng de fēnglì yǐjīng míngxiǎn jiǎnruò",
        targetTranslation = "Menjelang sore, kekuatan angin topan sudah melemah drastis.",
        options = listOf(
            "Menjelang sore, kekuatan angin topan sudah melemah drastis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjelang sore, kekuatan angin topan sudah melemah drastis.",
        audioToSpeak = "傍晚时分台风的风力已经明显减弱。"
    ),
    Exercise(
        id = "u249_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "发错 消息 后 两分钟 内 可以 撤回",
        targetPinyin = "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí",
        targetTranslation = "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.",
        sentenceWithBlank = "Arti dari 「撤回」 adalah ________.",
        options = listOf("diplomasi", "interaksi sosial", "dalam dan luar negeri", "menarik kembali pesan"),
        correctAnswer = "menarik kembali pesan",
        audioToSpeak = "发错消息后两分钟内可以撤回。"
    ),
    Exercise(
        id = "u249_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.",
        targetHanzi = "发错 消息 后 两分钟 内 可以 撤回",
        targetPinyin = "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí",
        wordChips = listOf("内:nèi", "后:hòu", "可以:kěyǐ", "消息:xiāoxi", "两分钟:liǎngfēnzhōng", "撤回:chèhuí", "发错:Fācuò"),
        correctAnswer = "发错,消息,后,两分钟,内,可以,撤回",
        illustrationRes = 0,
        audioToSpeak = "发错消息后两分钟内可以撤回。"
    ),
    Exercise(
        id = "u249_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menjelang sore, kekuatan angin topan sudah melemah drastis.",
        targetHanzi = "傍晚 时分 台风 的 风力 已经 明显 减弱",
        targetPinyin = "Bàngwǎn shífēn táifēng de fēnglì yǐjīng míngxiǎn jiǎnruò",
        wordChips = listOf("时分:shífēn", "的:de", "风力:fēnglì", "减弱:jiǎnruò", "傍晚:Bàngwǎn", "明显:míngxiǎn", "已经:yǐjīng", "台风:táifēng"),
        correctAnswer = "傍晚,时分,台风,的,风力,已经,明显,减弱",
        audioToSpeak = "傍晚时分台风的风力已经明显减弱。"
    )
)

val bab249Stage3Part2Exercises = listOf(
    Exercise(
        id = "u249_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减弱",
        targetPinyin = "jiǎnruò",
        targetTranslation = "melemah / berkurang",
        correctAnswer = "melemah / berkurang",
        audioToSpeak = "减弱",
        pictureOptions = listOf(
            PictureOption("u249_s3_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u249_s3_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u249_s3_p2_p1_1", "melemah / berkurang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u249_s3_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u249_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "封闭",
        targetPinyin = "fēngbì",
        targetTranslation = "ditutup / tertutup",
        correctAnswer = "ditutup / tertutup",
        audioToSpeak = "封闭",
        pictureOptions = listOf(
            PictureOption("u249_s3_p2_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u249_s3_p2_p2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u249_s3_p2_p2_1", "ditutup / tertutup", "", R.drawable.art_edu_notebook, true),
            PictureOption("u249_s3_p2_p2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u249_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s3_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u249_s3_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u249_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u249_s3_p2_q3_pc1_opt2", "diplomasi", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u249_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s3_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u249_s3_p2_q3_pc2_opt3", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s3_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u249_s3_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u249_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s3_p2_q3_1", "减弱", "jiǎnruò", "melemah / berkurang"),
            MatchPairItem("u249_s3_p2_q3_2", "封闭", "fēngbì", "ditutup / tertutup"),
            MatchPairItem("u249_s3_p2_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s3_p2_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melemah / berkurang",
        sentenceWithBlank = "减弱 (________)",
        targetHanzi = "减弱",
        targetPinyin = "jiǎnruò",
        correctAnswer = "jianruo",
        keyboardKeys = listOf("j", "i", "a", "n", "r", "u", "o", "e", "b", "d", "g", "h"),
        audioToSpeak = "减弱"
    ),
    Exercise(
        id = "u249_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ditutup / tertutup",
        sentenceWithBlank = "封闭 (________)",
        targetHanzi = "封闭",
        targetPinyin = "fēngbì",
        correctAnswer = "fengbi",
        keyboardKeys = listOf("f", "e", "n", "g", "b", "i", "a", "o", "u", "d", "h", "j"),
        audioToSpeak = "封闭"
    ),
    Exercise(
        id = "u249_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 道路 维修 这个 路口 暂时 封闭",
        targetPinyin = "Yīnwèi dàolù wéixiū zhège lùkǒu zànshí fēngbì",
        targetTranslation = "Karena perbaikan jalan, persimpangan ini ditutup sementara.",
        options = listOf(
            "Karena perbaikan jalan, persimpangan ini ditutup sementara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena perbaikan jalan, persimpangan ini ditutup sementara.",
        audioToSpeak = "因为道路维修这个路口暂时封闭。"
    ),
    Exercise(
        id = "u249_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨势 减弱 后 我们 决定 继续 出发",
        targetPinyin = "Yǔshì jiǎnruò hòu wǒmen juédìng jìxù chūfā",
        targetTranslation = "Setelah hujan mereda, kami memutuskan melanjutkan perjalanan.",
        options = listOf(
            "Setelah hujan mereda, kami memutuskan melanjutkan perjalanan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah hujan mereda, kami memutuskan melanjutkan perjalanan.",
        audioToSpeak = "雨势减弱后我们决定继续出发。"
    ),
    Exercise(
        id = "u249_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "因为 道路 维修 这个 路口 暂时 封闭",
        targetPinyin = "Yīnwèi dàolù wéixiū zhège lùkǒu zànshí fēngbì",
        targetTranslation = "Karena perbaikan jalan, persimpangan ini ditutup sementara.",
        sentenceWithBlank = "Arti dari 「减弱」 adalah ________.",
        options = listOf("diplomasi", "interaksi sosial", "dalam dan luar negeri", "melemah"),
        correctAnswer = "melemah",
        audioToSpeak = "因为道路维修这个路口暂时封闭。"
    ),
    Exercise(
        id = "u249_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena perbaikan jalan, persimpangan ini ditutup sementara.",
        targetHanzi = "因为 道路 维修 这个 路口 暂时 封闭",
        targetPinyin = "Yīnwèi dàolù wéixiū zhège lùkǒu zànshí fēngbì",
        wordChips = listOf("道路:dàolù", "封闭:fēngbì", "这个:zhège", "维修:wéixiū", "路口:lùkǒu", "暂时:zànshí", "因为:Yīnwèi"),
        correctAnswer = "因为,道路,维修,这个,路口,暂时,封闭",
        illustrationRes = 0,
        audioToSpeak = "因为道路维修这个路口暂时封闭。"
    ),
    Exercise(
        id = "u249_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah hujan mereda, kami memutuskan melanjutkan perjalanan.",
        targetHanzi = "雨势 减弱 后 我们 决定 继续 出发",
        targetPinyin = "Yǔshì jiǎnruò hòu wǒmen juédìng jìxù chūfā",
        wordChips = listOf("后:hòu", "减弱:jiǎnruò", "我们:wǒmen", "出发:chūfā", "继续:jìxù", "雨势:Yǔshì", "决定:juédìng"),
        correctAnswer = "雨势,减弱,后,我们,决定,继续,出发",
        audioToSpeak = "雨势减弱后我们决定继续出发。"
    )
)
