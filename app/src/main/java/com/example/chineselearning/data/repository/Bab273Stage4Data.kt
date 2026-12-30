package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 273 - Stage 4: Optimis, Tidak Sampai & Tertipu
 * Kosakata: 看好 (kànhǎo), 不至于 (búzhìyú), 上当 (shàngdàng)
 */

val bab273Stage4Part1Exercises = listOf(
    Exercise(
        id = "u273_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "许多专家非常看好新能源产业的未来",
        targetPinyin = "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái",
        targetTranslation = "Banyak pakar sangat optimis terhadap masa depan industri energi baru.",
        dialogueSpeakerText = "出门早点走就算堵车也不至于迟到",
        dialogueSpeakerPinyin = "Chūmén zǎodiǎn zǒu jiùsuàn dǔchē yě búzhìyú chídào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("许多:Xǔduō", "专家:zhuānjiā", "的:de", "新能源:xīnnéngyuán", "看好:kànhǎo", "未来:wèilái", "产业:chǎnyè", "非常:fēicháng"),
        correctAnswer = "许多,专家,非常,看好,新能源,产业,的,未来",
        audioToSpeak = "许多专家非常看好新能源产业的未来。"
    ),
    Exercise(
        id = "u273_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门早点走就算堵车也不至于迟到",
        targetPinyin = "Chūmén zǎodiǎn zǒu jiùsuàn dǔchē yě búzhìyú chídào",
        targetTranslation = "Berangkat lebih awal, kalaupun macet tidak sampai terlambat.",
        dialogueSpeakerText = "许多专家非常看好新能源产业的未来",
        dialogueSpeakerPinyin = "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("堵车:dǔchē", "出门:Chūmén", "走:zǒu", "迟到:chídào", "不至于:búzhìyú", "就算:jiùsuàn", "也:yě", "早点:zǎodiǎn"),
        correctAnswer = "出门,早点,走,就算,堵车,也,不至于,迟到",
        audioToSpeak = "出门早点走就算堵车也不至于迟到。"
    ),
    Exercise(
        id = "u273_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "许多专家非常看好新能源产业的未来",
        targetPinyin = "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái",
        targetTranslation = "Banyak pakar sangat optimis terhadap masa depan industri energi baru.",
        sentenceWithBlank = "____ 专家 非常 看好 新能源 产业 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("许多:Xǔduō", "未来:wèilái", "专家:zhuānjiā", "的:de"),
        correctAnswer = "许多,未来",
        audioToSpeak = "许多专家非常看好新能源产业的未来。"
    ),
    Exercise(
        id = "u273_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门早点走就算堵车也不至于迟到",
        targetPinyin = "Chūmén zǎodiǎn zǒu jiùsuàn dǔchē yě búzhìyú chídào",
        targetTranslation = "Berangkat lebih awal, kalaupun macet tidak sampai terlambat.",
        sentenceWithBlank = "____ 早点 走 就算 堵车 也 不至于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "迟到:chídào", "堵车:dǔchē", "走:zǒu"),
        correctAnswer = "出门,迟到",
        audioToSpeak = "出门早点走就算堵车也不至于迟到。"
    ),
    Exercise(
        id = "u273_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看好",
        targetPinyin = "kànhǎo",
        targetTranslation = "optimis / menjagokan",
        correctAnswer = "optimis / menjagokan",
        audioToSpeak = "看好",
        pictureOptions = listOf(
            PictureOption("u273_s4_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u273_s4_p1_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u273_s4_p1_p1_2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u273_s4_p1_p1_1", "optimis / menjagokan", "", R.drawable.art_trophy_celebration, true)
        )
    ),
    Exercise(
        id = "u273_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不至于",
        targetPinyin = "búzhìyú",
        targetTranslation = "tidak sampai / masa sih",
        correctAnswer = "tidak sampai / masa sih",
        audioToSpeak = "不至于",
        pictureOptions = listOf(
            PictureOption("u273_s4_p1_p2_1", "tidak sampai / masa sih", "", R.drawable.art_mod_wrong, true),
            PictureOption("u273_s4_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u273_s4_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u273_s4_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u273_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s4_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u273_s4_p1_q3_pc1_opt4", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s4_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u273_s4_p1_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u273_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s4_p1_q3_pc2_opt4", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s4_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u273_s4_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u273_s4_p1_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u273_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s4_p1_q3_1", "看好", "kànhǎo", "optimis / menjagokan"),
            MatchPairItem("u273_s4_p1_q3_2", "不至于", "búzhìyú", "tidak sampai / masa sih"),
            MatchPairItem("u273_s4_p1_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s4_p1_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "optimis / menjagokan",
        sentenceWithBlank = "看好 (________)",
        targetHanzi = "看好",
        targetPinyin = "kànhǎo",
        correctAnswer = "kanhao",
        keyboardKeys = listOf("k", "a", "n", "h", "o", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "看好"
    ),
    Exercise(
        id = "u273_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak sampai / masa sih",
        sentenceWithBlank = "不至于 (________)",
        targetHanzi = "不至于",
        targetPinyin = "búzhìyú",
        correctAnswer = "buzhiyu",
        keyboardKeys = listOf("b", "u", "z", "h", "i", "y", "a", "e", "o", "d", "g", "j"),
        audioToSpeak = "不至于"
    ),
    Exercise(
        id = "u273_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "许多 专家 非常 看好 新能源 产业 的 未来",
        targetPinyin = "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái",
        targetTranslation = "Banyak pakar sangat optimis terhadap masa depan industri energi baru.",
        options = listOf(
            "Banyak pakar sangat optimis terhadap masa depan industri energi baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak pakar sangat optimis terhadap masa depan industri energi baru.",
        audioToSpeak = "许多专家非常看好新能源产业的未来。"
    ),
    Exercise(
        id = "u273_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 早点 走 就算 堵车 也 不至于 迟到",
        targetPinyin = "Chūmén zǎodiǎn zǒu jiùsuàn dǔchē yě búzhìyú chídào",
        targetTranslation = "Berangkat lebih awal, kalaupun macet tidak sampai terlambat.",
        options = listOf(
            "Berangkat lebih awal, kalaupun macet tidak sampai terlambat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berangkat lebih awal, kalaupun macet tidak sampai terlambat.",
        audioToSpeak = "出门早点走就算堵车也不至于迟到。"
    ),
    Exercise(
        id = "u273_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "许多 专家 非常 看好 新能源 产业 的 未来",
        targetPinyin = "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái",
        targetTranslation = "Banyak pakar sangat optimis terhadap masa depan industri energi baru.",
        sentenceWithBlank = "Banyak pakar sangat ________ terhadap masa depan industri energi baru.",
        options = listOf("lancar jaya tanpa hambatan", "serba bisa", "optimis", "idiom"),
        correctAnswer = "optimis",
        audioToSpeak = "许多专家非常看好新能源产业的未来。"
    ),
    Exercise(
        id = "u273_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak pakar sangat optimis terhadap masa depan industri energi baru.",
        targetHanzi = "许多 专家 非常 看好 新能源 产业 的 未来",
        targetPinyin = "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái",
        wordChips = listOf("许多:Xǔduō", "专家:zhuānjiā", "的:de", "新能源:xīnnéngyuán", "看好:kànhǎo", "未来:wèilái", "产业:chǎnyè", "非常:fēicháng"),
        correctAnswer = "许多,专家,非常,看好,新能源,产业,的,未来",
        illustrationRes = 0,
        audioToSpeak = "许多专家非常看好新能源产业的未来。"
    ),
    Exercise(
        id = "u273_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berangkat lebih awal, kalaupun macet tidak sampai terlambat.",
        targetHanzi = "出门 早点 走 就算 堵车 也 不至于 迟到",
        targetPinyin = "Chūmén zǎodiǎn zǒu jiùsuàn dǔchē yě búzhìyú chídào",
        wordChips = listOf("堵车:dǔchē", "出门:Chūmén", "走:zǒu", "迟到:chídào", "不至于:búzhìyú", "就算:jiùsuàn", "也:yě", "早点:zǎodiǎn"),
        correctAnswer = "出门,早点,走,就算,堵车,也,不至于,迟到",
        audioToSpeak = "出门早点走就算堵车也不至于迟到。"
    )
)

val bab273Stage4Part2Exercises = listOf(
    Exercise(
        id = "u273_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不至于",
        targetPinyin = "búzhìyú",
        targetTranslation = "tidak sampai / masa sih",
        correctAnswer = "tidak sampai / masa sih",
        audioToSpeak = "不至于",
        pictureOptions = listOf(
            PictureOption("u273_s4_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u273_s4_p2_p1_1", "tidak sampai / masa sih", "", R.drawable.art_mod_wrong, true),
            PictureOption("u273_s4_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u273_s4_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u273_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上当",
        targetPinyin = "shàngdàng",
        targetTranslation = "tertipu / kena tipu",
        correctAnswer = "tertipu / kena tipu",
        audioToSpeak = "上当",
        pictureOptions = listOf(
            PictureOption("u273_s4_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u273_s4_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u273_s4_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u273_s4_p2_p2_1", "tertipu / kena tipu", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u273_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s4_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u273_s4_p2_q3_pc1_opt2", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s4_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u273_s4_p2_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u273_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s4_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u273_s4_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u273_s4_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u273_s4_p2_q3_pc2_opt2", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true)
        )
    ),
    Exercise(
        id = "u273_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s4_p2_q3_1", "不至于", "búzhìyú", "tidak sampai / masa sih"),
            MatchPairItem("u273_s4_p2_q3_2", "上当", "shàngdàng", "tertipu / kena tipu"),
            MatchPairItem("u273_s4_p2_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s4_p2_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak sampai / masa sih",
        sentenceWithBlank = "不至于 (________)",
        targetHanzi = "不至于",
        targetPinyin = "búzhìyú",
        correctAnswer = "buzhiyu",
        keyboardKeys = listOf("b", "u", "z", "h", "i", "y", "a", "e", "o", "d", "g", "j"),
        audioToSpeak = "不至于"
    ),
    Exercise(
        id = "u273_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertipu / kena tipu",
        sentenceWithBlank = "上当 (________)",
        targetHanzi = "上当",
        targetPinyin = "shàngdàng",
        correctAnswer = "shangdang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "d", "e", "i", "o", "u", "b", "j"),
        audioToSpeak = "上当"
    ),
    Exercise(
        id = "u273_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "网上 遇到 陌生 链接别 乱点 以免 上当 受骗",
        targetPinyin = "Wǎngshàng yùdào mòshēng liànjiēbié luàndiǎn yǐmiǎn shàngdàng shòupiàn",
        targetTranslation = "Jangan sembarang klik tautan asing di internet agar tidak tertipu.",
        options = listOf(
            "Jangan sembarang klik tautan asing di internet agar tidak tertipu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan sembarang klik tautan asing di internet agar tidak tertipu.",
        audioToSpeak = "网上遇到陌生链接别乱点以免上当受骗。"
    ),
    Exercise(
        id = "u273_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只是 一场 小感冒 休息 两天 就好 不至于 担心",
        targetPinyin = "Zhǐshì yìchǎng xiǎogǎnmào xiūxi liǎngtiān jiùhǎo búzhìyú dānxīn",
        targetTranslation = "Hanya flu ringan, istirahat dua hari sembuh, tidak perlu sampai cemas.",
        options = listOf(
            "Hanya flu ringan, istirahat dua hari sembuh, tidak perlu sampai cemas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hanya flu ringan, istirahat dua hari sembuh, tidak perlu sampai cemas.",
        audioToSpeak = "只是一场小感冒休息两天就好不至于担心。"
    ),
    Exercise(
        id = "u273_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "网上 遇到 陌生 链接别 乱点 以免 上当 受骗",
        targetPinyin = "Wǎngshàng yùdào mòshēng liànjiēbié luàndiǎn yǐmiǎn shàngdàng shòupiàn",
        targetTranslation = "Jangan sembarang klik tautan asing di internet agar tidak tertipu.",
        sentenceWithBlank = "Arti dari 「不至于」 adalah ________.",
        options = listOf("idiom", "serba bisa", "lancar jaya tanpa hambatan", "tidak sampai"),
        correctAnswer = "tidak sampai",
        audioToSpeak = "网上遇到陌生链接别乱点以免上当受骗。"
    ),
    Exercise(
        id = "u273_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan sembarang klik tautan asing di internet agar tidak tertipu.",
        targetHanzi = "网上 遇到 陌生 链接别 乱点 以免 上当 受骗",
        targetPinyin = "Wǎngshàng yùdào mòshēng liànjiēbié luàndiǎn yǐmiǎn shàngdàng shòupiàn",
        wordChips = listOf("上当:shàngdàng", "陌生:mòshēng", "乱点:luàndiǎn", "链接别:liànjiēbié", "网上:Wǎngshàng", "受骗:shòupiàn", "以免:yǐmiǎn", "遇到:yùdào"),
        correctAnswer = "网上,遇到,陌生,链接别,乱点,以免,上当,受骗",
        illustrationRes = 0,
        audioToSpeak = "网上遇到陌生链接别乱点以免上当受骗。"
    ),
    Exercise(
        id = "u273_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hanya flu ringan, istirahat dua hari sembuh, tidak perlu sampai cemas.",
        targetHanzi = "只是 一场 小感冒 休息 两天 就好 不至于 担心",
        targetPinyin = "Zhǐshì yìchǎng xiǎogǎnmào xiūxi liǎngtiān jiùhǎo búzhìyú dānxīn",
        wordChips = listOf("就好:jiùhǎo", "休息:xiūxi", "一场:yìchǎng", "只是:Zhǐshì", "两天:liǎngtiān", "担心:dānxīn", "不至于:búzhìyú", "小感冒:xiǎogǎnmào"),
        correctAnswer = "只是,一场,小感冒,休息,两天,就好,不至于,担心",
        audioToSpeak = "只是一场小感冒休息两天就好不至于担心。"
    )
)
