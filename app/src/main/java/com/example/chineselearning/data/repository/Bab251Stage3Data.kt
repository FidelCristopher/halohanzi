package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 251 - Stage 3: Menyaring, Menyeleksi & Mata Kuliah Pilihan
 * Kosakata: 筛选 (shāixuǎn), 选拔 (xuǎnbá), 选修 (xuǎnxiū)
 */

val bab251Stage3Part1Exercises = listOf(
    Exercise(
        id = "u251_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "筛选",
        targetPinyin = "shāixuǎn",
        targetTranslation = "menyaring / memfilter",
        correctAnswer = "menyaring / memfilter",
        audioToSpeak = "筛选",
        pictureOptions = listOf(
            PictureOption("u251_s3_p1_p1_1", "menyaring / memfilter", "", R.drawable.art_edu_study, true),
            PictureOption("u251_s3_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u251_s3_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u251_s3_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u251_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选拔",
        targetPinyin = "xuǎnbá",
        targetTranslation = "menyeleksi bakat",
        correctAnswer = "menyeleksi bakat",
        audioToSpeak = "选拔",
        pictureOptions = listOf(
            PictureOption("u251_s3_p1_p2_1", "menyeleksi bakat", "", R.drawable.art_tour_travel, true),
            PictureOption("u251_s3_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u251_s3_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u251_s3_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u251_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s3_p1_q3_1", "筛选", "shāixuǎn", "menyaring / memfilter"),
            MatchPairItem("u251_s3_p1_q3_2", "选拔", "xuǎnbá", "menyeleksi bakat"),
            MatchPairItem("u251_s3_p1_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s3_p1_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyaring / memfilter",
        sentenceWithBlank = "筛选 (________)",
        targetHanzi = "筛选",
        targetPinyin = "shāixuǎn",
        correctAnswer = "shaixuan",
        keyboardKeys = listOf("s", "h", "a", "i", "x", "u", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "筛选"
    ),
    Exercise(
        id = "u251_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeleksi bakat",
        sentenceWithBlank = "选拔 (________)",
        targetHanzi = "选拔",
        targetPinyin = "xuǎnbá",
        correctAnswer = "xuanba",
        keyboardKeys = listOf("x", "u", "a", "n", "b", "e", "i", "o", "d", "g", "h", "j"),
        audioToSpeak = "选拔"
    ),
    Exercise(
        id = "u251_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 认真 筛选 我们 找到 合适的 供应商",
        targetPinyin = "Jīngguò rènzhēn shāixuǎn wǒmen zhǎodào héshìde gōngyìngshāng",
        targetTranslation = "Setelah penyaringan cermat, kami menemukan pemasok yang tepat.",
        options = listOf(
            "Setelah penyaringan cermat, kami menemukan pemasok yang tepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah penyaringan cermat, kami menemukan pemasok yang tepat.",
        audioToSpeak = "经过认真筛选我们找到合适的供应商。"
    ),
    Exercise(
        id = "u251_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 正在 选拔 参加 演讲 比赛 的 选手",
        targetPinyin = "Xuéxiào zhèngzài xuǎnbá cānjiā yǎnjiǎng bǐsài de xuǎnshǒu",
        targetTranslation = "Sekolah sedang menyeleksi peserta untuk lomba pidato.",
        options = listOf(
            "Sekolah sedang menyeleksi peserta untuk lomba pidato.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekolah sedang menyeleksi peserta untuk lomba pidato.",
        audioToSpeak = "学校正在选拔参加演讲比赛的选手。"
    ),
    Exercise(
        id = "u251_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 认真 筛选 我们 找到 合适的 供应商",
        targetPinyin = "Jīngguò rènzhēn shāixuǎn wǒmen zhǎodào héshìde gōngyìngshāng",
        targetTranslation = "Setelah penyaringan cermat, kami menemukan pemasok yang tepat.",
        sentenceWithBlank = "Setelah penyaringan cermat, kami menemukan pemasok yang tepat. (arti 筛选 = ________)",
        options = listOf("menyaring", "warga negara", "demokrasi", "setara"),
        correctAnswer = "menyaring",
        audioToSpeak = "经过认真筛选我们找到合适的供应商。"
    ),
    Exercise(
        id = "u251_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah penyaringan cermat, kami menemukan pemasok yang tepat.",
        targetHanzi = "经过 认真 筛选 我们 找到 合适的 供应商",
        targetPinyin = "Jīngguò rènzhēn shāixuǎn wǒmen zhǎodào héshìde gōngyìngshāng",
        wordChips = listOf("经过:Jīngguò", "认真:rènzhēn", "筛选:shāixuǎn", "我们:wǒmen", "找到:zhǎodào", "合适的:héshìde", "供应商:gōngyìngshāng"),
        correctAnswer = "经过,认真,筛选,我们,找到,合适的,供应商",
        illustrationRes = 0,
        audioToSpeak = "经过认真筛选我们找到合适的供应商。"
    ),
    Exercise(
        id = "u251_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekolah sedang menyeleksi peserta untuk lomba pidato.",
        targetHanzi = "学校 正在 选拔 参加 演讲 比赛 的 选手",
        targetPinyin = "Xuéxiào zhèngzài xuǎnbá cānjiā yǎnjiǎng bǐsài de xuǎnshǒu",
        wordChips = listOf("学校:Xuéxiào", "正在:zhèngzài", "选拔:xuǎnbá", "参加:cānjiā", "演讲:yǎnjiǎng", "比赛:bǐsài", "的:de", "选手:xuǎnshǒu"),
        correctAnswer = "学校,正在,选拔,参加,演讲,比赛,的,选手",
        audioToSpeak = "学校正在选拔参加演讲比赛的选手。"
    )
)

val bab251Stage3Part2Exercises = listOf(
    Exercise(
        id = "u251_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选拔",
        targetPinyin = "xuǎnbá",
        targetTranslation = "menyeleksi bakat",
        correctAnswer = "menyeleksi bakat",
        audioToSpeak = "选拔",
        pictureOptions = listOf(
            PictureOption("u251_s3_p2_p1_1", "menyeleksi bakat", "", R.drawable.art_two_friends, true),
            PictureOption("u251_s3_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u251_s3_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u251_s3_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u251_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选修",
        targetPinyin = "xuǎnxiū",
        targetTranslation = "mengambil mata kuliah pilihan",
        correctAnswer = "mengambil mata kuliah pilihan",
        audioToSpeak = "选修",
        pictureOptions = listOf(
            PictureOption("u251_s3_p2_p2_1", "mengambil mata kuliah pilihan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u251_s3_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u251_s3_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u251_s3_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u251_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s3_p2_q3_1", "选拔", "xuǎnbá", "menyeleksi bakat"),
            MatchPairItem("u251_s3_p2_q3_2", "选修", "xuǎnxiū", "mengambil mata kuliah pilihan"),
            MatchPairItem("u251_s3_p2_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s3_p2_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeleksi bakat",
        sentenceWithBlank = "选拔 (________)",
        targetHanzi = "选拔",
        targetPinyin = "xuǎnbá",
        correctAnswer = "xuanba",
        keyboardKeys = listOf("x", "u", "a", "n", "b", "e", "i", "o", "d", "g", "h", "j"),
        audioToSpeak = "选拔"
    ),
    Exercise(
        id = "u251_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil mata kuliah pilihan",
        sentenceWithBlank = "选修 (________)",
        targetHanzi = "选修",
        targetPinyin = "xuǎnxiū",
        correctAnswer = "xuanxiu",
        keyboardKeys = listOf("x", "u", "a", "n", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "选修"
    ),
    Exercise(
        id = "u251_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这学期 我 选修 了 一门 摄影 艺术课",
        targetPinyin = "Zhèxuéqī wǒ xuǎnxiū le yìmén shèyǐng yìshùkè",
        targetTranslation = "Semester ini saya mengambil satu mata kuliah pilihan seni fotografi.",
        options = listOf(
            "Semester ini saya mengambil satu mata kuliah pilihan seni fotografi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semester ini saya mengambil satu mata kuliah pilihan seni fotografi.",
        audioToSpeak = "这学期我选修了一门摄影艺术课。"
    ),
    Exercise(
        id = "u251_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "购物 网站 可以 按 价格 筛选 商品",
        targetPinyin = "Gòuwù wǎngzhàn kěyǐ àn jiàgé shāixuǎn shāngpǐn",
        targetTranslation = "Situs belanja bisa menyaring barang berdasarkan harga.",
        options = listOf(
            "Situs belanja bisa menyaring barang berdasarkan harga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Situs belanja bisa menyaring barang berdasarkan harga.",
        audioToSpeak = "购物网站可以按价格筛选商品。"
    ),
    Exercise(
        id = "u251_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这学期 我 选修 了 一门 摄影 艺术课",
        targetPinyin = "Zhèxuéqī wǒ xuǎnxiū le yìmén shèyǐng yìshùkè",
        targetTranslation = "Semester ini saya mengambil satu mata kuliah pilihan seni fotografi.",
        sentenceWithBlank = "Semester ini saya mengambil satu mata kuliah pilihan seni fotografi. (arti 选拔 = ________)",
        options = listOf("menyeleksi bakat", "warga negara", "demokrasi", "setara"),
        correctAnswer = "menyeleksi bakat",
        audioToSpeak = "这学期我选修了一门摄影艺术课。"
    ),
    Exercise(
        id = "u251_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semester ini saya mengambil satu mata kuliah pilihan seni fotografi.",
        targetHanzi = "这学期 我 选修 了 一门 摄影 艺术课",
        targetPinyin = "Zhèxuéqī wǒ xuǎnxiū le yìmén shèyǐng yìshùkè",
        wordChips = listOf("这学期:Zhèxuéqī", "我:wǒ", "选修:xuǎnxiū", "了:le", "一门:yìmén", "摄影:shèyǐng", "艺术课:yìshùkè"),
        correctAnswer = "这学期,我,选修,了,一门,摄影,艺术课",
        illustrationRes = 0,
        audioToSpeak = "这学期我选修了一门摄影艺术课。"
    ),
    Exercise(
        id = "u251_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Situs belanja bisa menyaring barang berdasarkan harga.",
        targetHanzi = "购物 网站 可以 按 价格 筛选 商品",
        targetPinyin = "Gòuwù wǎngzhàn kěyǐ àn jiàgé shāixuǎn shāngpǐn",
        wordChips = listOf("购物:Gòuwù", "网站:wǎngzhàn", "可以:kěyǐ", "按:àn", "价格:jiàgé", "筛选:shāixuǎn", "商品:shāngpǐn"),
        correctAnswer = "购物,网站,可以,按,价格,筛选,商品",
        audioToSpeak = "购物网站可以按价格筛选商品。"
    )
)
