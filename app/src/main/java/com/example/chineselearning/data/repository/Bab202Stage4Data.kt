package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab202Stage4Part1Exercises = listOf(
    Exercise(
        id = "u202_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们把教室布置得非常温馨",
        targetPinyin = "Wǒmen bǎ jiàoshì bùzhì de fēicháng wēnxīn",
        targetTranslation = "Kami mendekorasi ruang kelas dengan sangat hangat.",
        dialogueSpeakerText = "妈妈买了一块柔软的棉布",
        dialogueSpeakerPinyin = "Māma mǎi le yí kuài róuruǎn de mián bù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("得:de", "布置:bùzhì", "教室:jiàoshì", "温馨:wēnxīn", "我们:Wǒmen", "非常:fēicháng", "把:bǎ"),
        correctAnswer = "我们,把,教室,布置,得,非常,温馨",
        audioToSpeak = "我们把教室布置得非常温馨"
    ),
    Exercise(
        id = "u202_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈买了一块柔软的棉布",
        targetPinyin = "Māma mǎi le yí kuài róuruǎn de mián bù",
        targetTranslation = "Ibu membeli sepotong kain katun yang lembut.",
        dialogueSpeakerText = "我们把教室布置得非常温馨",
        dialogueSpeakerPinyin = "Wǒmen bǎ jiàoshì bùzhì de fēicháng wēnxīn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一:yí", "柔软:róuruǎn", "棉:mián", "了:le", "的:de", "妈妈:Māma", "买:mǎi", "块:kuài", "布:bù"),
        correctAnswer = "妈妈,买,了,一,块,柔软,的,棉,布",
        audioToSpeak = "妈妈买了一块柔软的棉布"
    ),
    Exercise(
        id = "u202_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们把教室布置得非常温馨",
        targetPinyin = "Wǒmen bǎ jiàoshì bùzhì de fēicháng wēnxīn",
        targetTranslation = "Kami mendekorasi ruang kelas dengan sangat hangat.",
        sentenceWithBlank = "____ 把 教室 布置 得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "温馨:wēnxīn", "得:de", "布置:bùzhì"),
        correctAnswer = "我们,温馨",
        audioToSpeak = "我们把教室布置得非常温馨"
    ),
    Exercise(
        id = "u202_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈买了一块柔软的棉布",
        targetPinyin = "Māma mǎi le yí kuài róuruǎn de mián bù",
        targetTranslation = "Ibu membeli sepotong kain katun yang lembut.",
        sentenceWithBlank = "____ 买 了 一 块 柔软 的 棉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "布:bù", "一:yí", "柔软:róuruǎn"),
        correctAnswer = "妈妈,布",
        audioToSpeak = "妈妈买了一块柔软的棉布"
    ),
    Exercise(
        id = "u202_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "布置",
        targetPinyin = "bùzhì",
        targetTranslation = "menata",
        correctAnswer = "menata",
        audioToSpeak = "布置",
        pictureOptions = listOf(
            PictureOption("u202_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u202_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u202_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u202_s4_p1_opt1_1", "menata", "", R.drawable.art_fam_room, true)
        )
    ),

    Exercise(
        id = "u202_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "布",
        targetPinyin = "bù",
        targetTranslation = "kain",
        correctAnswer = "kain",
        audioToSpeak = "布",
        pictureOptions = listOf(
            PictureOption("u202_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u202_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u202_s4_p1_opt2_1", "kain", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u202_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u202_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚固",
        targetPinyin = "jiāngù",
        targetTranslation = "kokoh / kuat",
        correctAnswer = "kokoh / kuat",
        audioToSpeak = "坚固",
        pictureOptions = listOf(
            PictureOption("u202_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u202_s4_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u202_s4_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u202_s4_p1_q3_pc1_opt4", "kokoh / kuat", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u202_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s4_p1_m3_1", "布置", "bùzhì", "menata"),
            MatchPairItem("u202_s4_p1_m3_2", "布", "bù", "kain"),
            MatchPairItem("u202_s4_p1_m3_3", "坚固", "jiāngù", "kokoh / kuat")
        )
    ),

    Exercise(
        id = "u202_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menata",
        sentenceWithBlank = "布置 (________)",
        targetHanzi = "布置",
        targetPinyin = "bùzhì",
        correctAnswer = "buzhi",
        keyboardKeys = listOf("b", "u", "z", "h", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "布置"
    ),

    Exercise(
        id = "u202_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kain",
        sentenceWithBlank = "布 (________)",
        targetHanzi = "布",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "布"
    ),

    Exercise(
        id = "u202_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 把 教室 布置 得 非常 温馨",
        targetPinyin = "Wǒmen bǎ jiàoshì bùzhì de fēicháng wēnxīn",
        targetTranslation = "Kami mendekorasi ruang kelas dengan sangat hangat.",
        correctAnswer = "Kami mendekorasi ruang kelas dengan sangat hangat.",
        audioToSpeak = "我们把教室布置得非常温馨",
        options = listOf(
            "Kami mendekorasi ruang kelas dengan sangat hangat.",
            "Sebelum menulis tesis perlu mengumpulkan banyak referensi.",
            "Penggunaan kedua kata ini sangat mudah dibedakan.",
            "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah."
        )
    ),

    Exercise(
        id = "u202_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 买 了 一 块 柔软 的 棉 布",
        targetPinyin = "Māma mǎi le yí kuài róuruǎn de mián bù",
        targetTranslation = "Ibu membeli sepotong kain katun yang lembut.",
        correctAnswer = "Ibu membeli sepotong kain katun yang lembut.",
        illustrationRes = 0,
        audioToSpeak = "妈妈买了一块柔软的棉布",
        options = listOf(
            "Ibu membeli sepotong kain katun yang lembut.",
            "Tugas yang diberikan guru sudah saya selesaikan.",
            "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
            "Membeli komputer ini bisa memilih pembayaran cicilan."
        )
    ),

    Exercise(
        id = "u202_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami mendekorasi ruang kelas dengan sangat hangat.",
        targetHanzi = "我们 把 教室 布置 得 非常 温馨",
        targetPinyin = "Wǒmen bǎ jiàoshì bùzhì de fēicháng wēnxīn",
        wordChips = listOf("得:de", "布置:bùzhì", "教室:jiàoshì", "温馨:wēnxīn", "我们:Wǒmen", "非常:fēicháng", "把:bǎ"),
        correctAnswer = "我们,把,教室,布置,得,非常,温馨",
        illustrationRes = 0,
        audioToSpeak = "我们把教室布置得非常温馨"
    ),

    Exercise(
        id = "u202_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membeli sepotong kain katun yang lembut.",
        targetHanzi = "妈妈 买 了 一 块 柔软 的 棉 布",
        targetPinyin = "Māma mǎi le yí kuài róuruǎn de mián bù",
        wordChips = listOf("一:yí", "柔软:róuruǎn", "棉:mián", "了:le", "的:de", "妈妈:Māma", "买:mǎi", "块:kuài", "布:bù"),
        correctAnswer = "妈妈,买,了,一,块,柔软,的,棉,布",
        audioToSpeak = "妈妈买了一块柔软的棉布"
    )
)

val bab202Stage4Part2Exercises = listOf(
    Exercise(
        id = "u202_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "布",
        targetPinyin = "bù",
        targetTranslation = "kain",
        correctAnswer = "kain",
        audioToSpeak = "布",
        pictureOptions = listOf(
            PictureOption("u202_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u202_s4_p2_opt1_3", "kemeja", "", R.drawable.art_food_cake, false),
            PictureOption("u202_s4_p2_opt1_1", "kain", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u202_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u202_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚固",
        targetPinyin = "jiāngù",
        targetTranslation = "kokoh / kuat",
        correctAnswer = "kokoh / kuat",
        audioToSpeak = "坚固",
        pictureOptions = listOf(
            PictureOption("u202_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u202_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u202_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u202_s4_p2_opt2_1", "kokoh / kuat", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u202_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "布置",
        targetPinyin = "bùzhì",
        targetTranslation = "menata",
        correctAnswer = "menata",
        audioToSpeak = "布置",
        pictureOptions = listOf(
            PictureOption("u202_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u202_s4_p2_q3_pc1_opt3", "menata", "", R.drawable.art_fam_room, true),
            PictureOption("u202_s4_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u202_s4_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u202_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s4_p2_m3_1", "布置", "bùzhì", "menata"),
            MatchPairItem("u202_s4_p2_m3_2", "布", "bù", "kain"),
            MatchPairItem("u202_s4_p2_m3_3", "坚固", "jiāngù", "kokoh / kuat")
        )
    ),

    Exercise(
        id = "u202_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kain",
        sentenceWithBlank = "布 (________)",
        targetHanzi = "布",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "布"
    ),

    Exercise(
        id = "u202_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kokoh / kuat",
        sentenceWithBlank = "坚固 (________)",
        targetHanzi = "坚固",
        targetPinyin = "jiāngù",
        correctAnswer = "jiangu",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "u", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "坚固"
    ),

    Exercise(
        id = "u202_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 石桥 虽然 古老 但 依然 非常 坚固",
        targetPinyin = "Zhè zuò shíqiáo suīrán gǔlǎo dàn yīrán fēicháng jiāngù",
        targetTranslation = "Jembatan batu ini meski tua tetapi masih sangat kokoh.",
        correctAnswer = "Jembatan batu ini meski tua tetapi masih sangat kokoh.",
        audioToSpeak = "这座石桥虽然古老但依然非常坚固",
        options = listOf(
            "Jembatan batu ini meski tua tetapi masih sangat kokoh.",
            "Penggunaan kedua kata ini sangat mudah dibedakan.",
            "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah.",
            "Kami mendekorasi ruang kelas dengan sangat hangat."
        )
    ),

    Exercise(
        id = "u202_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 布置 的 作业 我 已经 做 完 了",
        targetPinyin = "Lǎoshī bùzhì de zuòyè wǒ yǐjīng zuò wán le",
        targetTranslation = "Tugas yang diberikan guru sudah saya selesaikan.",
        correctAnswer = "Tugas yang diberikan guru sudah saya selesaikan.",
        illustrationRes = 0,
        audioToSpeak = "老师布置的作业我已经做完了",
        options = listOf(
            "Tugas yang diberikan guru sudah saya selesaikan.",
            "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
            "Membeli komputer ini bisa memilih pembayaran cicilan.",
            "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli."
        )
    ),

    Exercise(
        id = "u202_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jembatan batu ini meski tua tetapi masih sangat kokoh.",
        targetHanzi = "这 座 石桥 虽然 古老 但 依然 非常 坚固",
        targetPinyin = "Zhè zuò shíqiáo suīrán gǔlǎo dàn yīrán fēicháng jiāngù",
        wordChips = listOf("这:Zhè", "古老:gǔlǎo", "依然:yīrán", "石桥:shíqiáo", "座:zuò", "虽然:suīrán", "坚固:jiāngù", "非常:fēicháng", "但:dàn"),
        correctAnswer = "这,座,石桥,虽然,古老,但,依然,非常,坚固",
        illustrationRes = 0,
        audioToSpeak = "这座石桥虽然古老但依然非常坚固"
    ),

    Exercise(
        id = "u202_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tugas yang diberikan guru sudah saya selesaikan.",
        targetHanzi = "老师 布置 的 作业 我 已经 做 完 了",
        targetPinyin = "Lǎoshī bùzhì de zuòyè wǒ yǐjīng zuò wán le",
        wordChips = listOf("老师:Lǎoshī", "的:de", "了:le", "作业:zuòyè", "做:zuò", "布置:bùzhì", "完:wán", "我:wǒ", "已经:yǐjīng"),
        correctAnswer = "老师,布置,的,作业,我,已经,做,完,了",
        audioToSpeak = "老师布置的作业我已经做完了"
    )
)
