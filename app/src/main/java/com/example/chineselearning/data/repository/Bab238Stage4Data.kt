package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 238 - Stage 4: Dana, Go Public & Aset
 * Kosakata: 基金 (jījīn), 上市 (shàngshì), 资产 (zīchǎn)
 */

val bab238Stage4Part1Exercises = listOf(
    Exercise(
        id = "u238_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每月定投一点指数基金",
        targetPinyin = "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn",
        targetTranslation = "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.",
        dialogueSpeakerText = "今年的新鲜草莓已经提前上市了",
        dialogueSpeakerPinyin = "Jīnnián de xīnxiān cǎoméi yǐjīng tíqián shàngshì le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("指数:zhǐshù", "每月:měiyuè", "基金:jījīn", "我:Wǒ", "一点:yìdiǎn", "定投:dìngtóu"),
        correctAnswer = "我,每月,定投,一点,指数,基金",
        audioToSpeak = "我每月定投一点指数基金。"
    ),
    Exercise(
        id = "u238_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年的新鲜草莓已经提前上市了",
        targetPinyin = "Jīnnián de xīnxiān cǎoméi yǐjīng tíqián shàngshì le",
        targetTranslation = "Stroberi segar tahun ini sudah rilis di pasar lebih awal.",
        dialogueSpeakerText = "我每月定投一点指数基金",
        dialogueSpeakerPinyin = "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今年:Jīnnián", "已经:yǐjīng", "提前:tíqián", "上市:shàngshì", "的:de", "草莓:cǎoméi", "了:le", "新鲜:xīnxiān"),
        correctAnswer = "今年,的,新鲜,草莓,已经,提前,上市,了",
        audioToSpeak = "今年的新鲜草莓已经提前上市了。"
    ),
    Exercise(
        id = "u238_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每月定投一点指数基金",
        targetPinyin = "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn",
        targetTranslation = "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.",
        sentenceWithBlank = "____ 每月 定投 一点 指数 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "基金:jījīn", "指数:zhǐshù", "每月:měiyuè"),
        correctAnswer = "我,基金",
        audioToSpeak = "我每月定投一点指数基金。"
    ),
    Exercise(
        id = "u238_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年的新鲜草莓已经提前上市了",
        targetPinyin = "Jīnnián de xīnxiān cǎoméi yǐjīng tíqián shàngshì le",
        targetTranslation = "Stroberi segar tahun ini sudah rilis di pasar lebih awal.",
        sentenceWithBlank = "____ 的 新鲜 草莓 已经 提前 上市 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "了:le", "已经:yǐjīng", "提前:tíqián"),
        correctAnswer = "今年,了",
        audioToSpeak = "今年的新鲜草莓已经提前上市了。"
    ),
    Exercise(
        id = "u238_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基金",
        targetPinyin = "jījīn",
        targetTranslation = "reksa dana / dana",
        correctAnswer = "reksa dana / dana",
        audioToSpeak = "基金",
        pictureOptions = listOf(
            PictureOption("u238_s4_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u238_s4_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u238_s4_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u238_s4_p1_p1_1", "reksa dana / dana", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u238_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上市",
        targetPinyin = "shàngshì",
        targetTranslation = "melantai di bursa / rilis",
        correctAnswer = "melantai di bursa / rilis",
        audioToSpeak = "上市",
        pictureOptions = listOf(
            PictureOption("u238_s4_p1_p2_1", "melantai di bursa / rilis", "", R.drawable.art_city_plaza, true),
            PictureOption("u238_s4_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u238_s4_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u238_s4_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u238_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u238_s4_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u238_s4_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u238_s4_p1_q3_pc1_opt2", "keuangan / finansial", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s4_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u238_s4_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u238_s4_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u238_s4_p1_q3_pc2_opt1", "harta / properti", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s4_p1_q3_1", "基金", "jījīn", "reksa dana / dana"),
            MatchPairItem("u238_s4_p1_q3_2", "上市", "shàngshì", "melantai di bursa / rilis"),
            MatchPairItem("u238_s4_p1_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s4_p1_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "reksa dana / dana",
        sentenceWithBlank = "基金 (________)",
        targetHanzi = "基金",
        targetPinyin = "jījīn",
        correctAnswer = "jijin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "基金"
    ),
    Exercise(
        id = "u238_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melantai di bursa / rilis",
        sentenceWithBlank = "上市 (________)",
        targetHanzi = "上市",
        targetPinyin = "shàngshì",
        correctAnswer = "shangshi",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "i", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "上市"
    ),
    Exercise(
        id = "u238_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每月 定投 一点 指数 基金",
        targetPinyin = "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn",
        targetTranslation = "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.",
        options = listOf(
            "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.",
        audioToSpeak = "我每月定投一点指数基金。"
    ),
    Exercise(
        id = "u238_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 的 新鲜 草莓 已经 提前 上市 了",
        targetPinyin = "Jīnnián de xīnxiān cǎoméi yǐjīng tíqián shàngshì le",
        targetTranslation = "Stroberi segar tahun ini sudah rilis di pasar lebih awal.",
        options = listOf(
            "Stroberi segar tahun ini sudah rilis di pasar lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Stroberi segar tahun ini sudah rilis di pasar lebih awal.",
        audioToSpeak = "今年的新鲜草莓已经提前上市了。"
    ),
    Exercise(
        id = "u238_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 每月 定投 一点 指数 基金",
        targetPinyin = "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn",
        targetTranslation = "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.",
        sentenceWithBlank = "Saya rutin menabung sedikit di ________ indeks setiap bulan.",
        options = listOf("kekayaan", "reksa dana", "keuangan", "harta"),
        correctAnswer = "reksa dana",
        audioToSpeak = "我每月定投一点指数基金。"
    ),
    Exercise(
        id = "u238_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.",
        targetHanzi = "我 每月 定投 一点 指数 基金",
        targetPinyin = "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn",
        wordChips = listOf("指数:zhǐshù", "每月:měiyuè", "基金:jījīn", "我:Wǒ", "一点:yìdiǎn", "定投:dìngtóu"),
        correctAnswer = "我,每月,定投,一点,指数,基金",
        illustrationRes = 0,
        audioToSpeak = "我每月定投一点指数基金。"
    ),
    Exercise(
        id = "u238_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Stroberi segar tahun ini sudah rilis di pasar lebih awal.",
        targetHanzi = "今年 的 新鲜 草莓 已经 提前 上市 了",
        targetPinyin = "Jīnnián de xīnxiān cǎoméi yǐjīng tíqián shàngshì le",
        wordChips = listOf("今年:Jīnnián", "已经:yǐjīng", "提前:tíqián", "上市:shàngshì", "的:de", "草莓:cǎoméi", "了:le", "新鲜:xīnxiān"),
        correctAnswer = "今年,的,新鲜,草莓,已经,提前,上市,了",
        audioToSpeak = "今年的新鲜草莓已经提前上市了。"
    )
)

val bab238Stage4Part2Exercises = listOf(
    Exercise(
        id = "u238_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上市",
        targetPinyin = "shàngshì",
        targetTranslation = "melantai di bursa / rilis",
        correctAnswer = "melantai di bursa / rilis",
        audioToSpeak = "上市",
        pictureOptions = listOf(
            PictureOption("u238_s4_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u238_s4_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u238_s4_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u238_s4_p2_p1_1", "melantai di bursa / rilis", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u238_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资产",
        targetPinyin = "zīchǎn",
        targetTranslation = "aset",
        correctAnswer = "aset",
        audioToSpeak = "资产",
        pictureOptions = listOf(
            PictureOption("u238_s4_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u238_s4_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u238_s4_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u238_s4_p2_p2_1", "aset", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u238_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s4_p2_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u238_s4_p2_q3_pc1_opt4", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s4_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u238_s4_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u238_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s4_p2_q3_pc2_opt1", "harta / properti", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s4_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u238_s4_p2_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u238_s4_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u238_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s4_p2_q3_1", "上市", "shàngshì", "melantai di bursa / rilis"),
            MatchPairItem("u238_s4_p2_q3_2", "资产", "zīchǎn", "aset"),
            MatchPairItem("u238_s4_p2_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s4_p2_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melantai di bursa / rilis",
        sentenceWithBlank = "上市 (________)",
        targetHanzi = "上市",
        targetPinyin = "shàngshì",
        correctAnswer = "shangshi",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "i", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "上市"
    ),
    Exercise(
        id = "u238_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aset",
        sentenceWithBlank = "资产 (________)",
        targetHanzi = "资产",
        targetPinyin = "zīchǎn",
        correctAnswer = "zichan",
        keyboardKeys = listOf("z", "i", "c", "h", "a", "n", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "资产"
    ),
    Exercise(
        id = "u238_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房子 和 存款 都 属于 家庭 资产",
        targetPinyin = "Fángzi hé cúnkuǎn dōu shǔyú jiātíng zīchǎn",
        targetTranslation = "Rumah dan tabungan semuanya termasuk aset keluarga.",
        options = listOf(
            "Rumah dan tabungan semuanya termasuk aset keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah dan tabungan semuanya termasuk aset keluarga.",
        audioToSpeak = "房子和存款都属于家庭资产。"
    ),
    Exercise(
        id = "u238_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那家 创业 公司 去年 成功 上市 了",
        targetPinyin = "Nàjiā chuàngyè gōngsī qùnián chénggōng shàngshì le",
        targetTranslation = "Perusahaan rintisan itu berhasil melantai di bursa tahun lalu.",
        options = listOf(
            "Perusahaan rintisan itu berhasil melantai di bursa tahun lalu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perusahaan rintisan itu berhasil melantai di bursa tahun lalu.",
        audioToSpeak = "那家创业公司去年成功上市了。"
    ),
    Exercise(
        id = "u238_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "房子 和 存款 都 属于 家庭 资产",
        targetPinyin = "Fángzi hé cúnkuǎn dōu shǔyú jiātíng zīchǎn",
        targetTranslation = "Rumah dan tabungan semuanya termasuk aset keluarga.",
        sentenceWithBlank = "Arti dari 「上市」 adalah ________.",
        options = listOf("harta", "melantai di bursa", "kekayaan", "keuangan"),
        correctAnswer = "melantai di bursa",
        audioToSpeak = "房子和存款都属于家庭资产。"
    ),
    Exercise(
        id = "u238_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah dan tabungan semuanya termasuk aset keluarga.",
        targetHanzi = "房子 和 存款 都 属于 家庭 资产",
        targetPinyin = "Fángzi hé cúnkuǎn dōu shǔyú jiātíng zīchǎn",
        wordChips = listOf("资产:zīchǎn", "和:hé", "属于:shǔyú", "都:dōu", "房子:Fángzi", "家庭:jiātíng", "存款:cúnkuǎn"),
        correctAnswer = "房子,和,存款,都,属于,家庭,资产",
        illustrationRes = 0,
        audioToSpeak = "房子和存款都属于家庭资产。"
    ),
    Exercise(
        id = "u238_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perusahaan rintisan itu berhasil melantai di bursa tahun lalu.",
        targetHanzi = "那家 创业 公司 去年 成功 上市 了",
        targetPinyin = "Nàjiā chuàngyè gōngsī qùnián chénggōng shàngshì le",
        wordChips = listOf("去年:qùnián", "成功:chénggōng", "上市:shàngshì", "公司:gōngsī", "创业:chuàngyè", "了:le", "那家:Nàjiā"),
        correctAnswer = "那家,创业,公司,去年,成功,上市,了",
        audioToSpeak = "那家创业公司去年成功上市了。"
    )
)
