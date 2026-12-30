package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 252 - Stage 1: Memantau, Mengawasi & Transparan
 * Kosakata: 监测 (jiāncè), 监督 (jiāndū), 透明 (tòumíng)
 */

val bab252Stage1Part1Exercises = listOf(
    Exercise(
        id = "u252_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "环保部门每天监测城市空气质量",
        targetPinyin = "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng",
        targetTranslation = "Dinas lingkungan setiap hari memantau kualitas udara kota.",
        dialogueSpeakerText = "欢迎广大市民监督我们的服务质量",
        dialogueSpeakerPinyin = "Huānyíng guǎngdà shìmín jiāndū wǒmen de fúwù zhìliàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("环保:Huánbǎo", "空气:kōngqì", "每天:měitiān", "监测:jiāncè", "质量:zhìliàng", "部门:bùmén", "城市:chéngshì"),
        correctAnswer = "环保,部门,每天,监测,城市,空气,质量",
        audioToSpeak = "环保部门每天监测城市空气质量。"
    ),
    Exercise(
        id = "u252_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "欢迎广大市民监督我们的服务质量",
        targetPinyin = "Huānyíng guǎngdà shìmín jiāndū wǒmen de fúwù zhìliàng",
        targetTranslation = "Kami menyambut warga untuk mengawasi kualitas layanan kami.",
        dialogueSpeakerText = "环保部门每天监测城市空气质量",
        dialogueSpeakerPinyin = "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("市民:shìmín", "我们:wǒmen", "服务:fúwù", "广大:guǎngdà", "的:de", "监督:jiāndū", "质量:zhìliàng", "欢迎:Huānyíng"),
        correctAnswer = "欢迎,广大,市民,监督,我们,的,服务,质量",
        audioToSpeak = "欢迎广大市民监督我们的服务质量。"
    ),
    Exercise(
        id = "u252_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "环保部门每天监测城市空气质量",
        targetPinyin = "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng",
        targetTranslation = "Dinas lingkungan setiap hari memantau kualitas udara kota.",
        sentenceWithBlank = "____ 部门 每天 监测 城市 空气 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("环保:Huánbǎo", "质量:zhìliàng", "空气:kōngqì", "每天:měitiān"),
        correctAnswer = "环保,质量",
        audioToSpeak = "环保部门每天监测城市空气质量。"
    ),
    Exercise(
        id = "u252_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "欢迎广大市民监督我们的服务质量",
        targetPinyin = "Huānyíng guǎngdà shìmín jiāndū wǒmen de fúwù zhìliàng",
        targetTranslation = "Kami menyambut warga untuk mengawasi kualitas layanan kami.",
        sentenceWithBlank = "____ 广大 市民 监督 我们 的 服务 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("欢迎:Huānyíng", "质量:zhìliàng", "市民:shìmín", "我们:wǒmen"),
        correctAnswer = "欢迎,质量",
        audioToSpeak = "欢迎广大市民监督我们的服务质量。"
    ),
    Exercise(
        id = "u252_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s1_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u252_s1_p1_p1_1", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s1_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u252_s1_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u252_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s1_p1_p2_1", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s1_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u252_s1_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u252_s1_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u252_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "透明",
        targetPinyin = "tòumíng",
        targetTranslation = "transparan / bening",
        correctAnswer = "transparan / bening",
        audioToSpeak = "透明",
        pictureOptions = listOf(
            PictureOption("u252_s1_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u252_s1_p1_q3_pc1_opt3", "transparan / bening", "", R.drawable.art_tour_travel, true),
            PictureOption("u252_s1_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u252_s1_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u252_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共计",
        targetPinyin = "gòngjì",
        targetTranslation = "berjumlah total",
        correctAnswer = "berjumlah total",
        audioToSpeak = "共计",
        pictureOptions = listOf(
            PictureOption("u252_s1_p1_q3_pc2_opt1", "berjumlah total", "", R.drawable.art_yuan_currency, true),
            PictureOption("u252_s1_p1_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u252_s1_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u252_s1_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u252_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s1_p1_q3_1", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s1_p1_q3_2", "监督", "jiāndū", "mengawasi"),
            MatchPairItem("u252_s1_p1_q3_3", "透明", "tòumíng", "transparan / bening"),
            MatchPairItem("u252_s1_p1_q3_4", "共计", "gòngjì", "berjumlah total")
        )
    ),
    Exercise(
        id = "u252_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memantau / monitoring",
        sentenceWithBlank = "监测 (________)",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        correctAnswer = "jiance",
        keyboardKeys = listOf("j", "i", "a", "n", "c", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "监测"
    ),
    Exercise(
        id = "u252_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengawasi",
        sentenceWithBlank = "监督 (________)",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        correctAnswer = "jiandu",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "u", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "监督"
    ),
    Exercise(
        id = "u252_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "环保 部门 每天 监测 城市 空气 质量",
        targetPinyin = "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng",
        targetTranslation = "Dinas lingkungan setiap hari memantau kualitas udara kota.",
        options = listOf(
            "Dinas lingkungan setiap hari memantau kualitas udara kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dinas lingkungan setiap hari memantau kualitas udara kota.",
        audioToSpeak = "环保部门每天监测城市空气质量。"
    ),
    Exercise(
        id = "u252_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 广大 市民 监督 我们 的 服务 质量",
        targetPinyin = "Huānyíng guǎngdà shìmín jiāndū wǒmen de fúwù zhìliàng",
        targetTranslation = "Kami menyambut warga untuk mengawasi kualitas layanan kami.",
        options = listOf(
            "Kami menyambut warga untuk mengawasi kualitas layanan kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami menyambut warga untuk mengawasi kualitas layanan kami.",
        audioToSpeak = "欢迎广大市民监督我们的服务质量。"
    ),
    Exercise(
        id = "u252_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "环保 部门 每天 监测 城市 空气 质量",
        targetPinyin = "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng",
        targetTranslation = "Dinas lingkungan setiap hari memantau kualitas udara kota.",
        sentenceWithBlank = "Dinas lingkungan setiap hari ________ kualitas udara kota.",
        options = listOf("mengawasi", "berjumlah total", "memantau", "transparan"),
        correctAnswer = "memantau",
        audioToSpeak = "环保部门每天监测城市空气质量。"
    ),
    Exercise(
        id = "u252_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dinas lingkungan setiap hari memantau kualitas udara kota.",
        targetHanzi = "环保 部门 每天 监测 城市 空气 质量",
        targetPinyin = "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng",
        wordChips = listOf("环保:Huánbǎo", "空气:kōngqì", "每天:měitiān", "监测:jiāncè", "质量:zhìliàng", "部门:bùmén", "城市:chéngshì"),
        correctAnswer = "环保,部门,每天,监测,城市,空气,质量",
        illustrationRes = 0,
        audioToSpeak = "环保部门每天监测城市空气质量。"
    ),
    Exercise(
        id = "u252_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami menyambut warga untuk mengawasi kualitas layanan kami.",
        targetHanzi = "欢迎 广大 市民 监督 我们 的 服务 质量",
        targetPinyin = "Huānyíng guǎngdà shìmín jiāndū wǒmen de fúwù zhìliàng",
        wordChips = listOf("市民:shìmín", "我们:wǒmen", "服务:fúwù", "广大:guǎngdà", "的:de", "监督:jiāndū", "质量:zhìliàng", "欢迎:Huānyíng"),
        correctAnswer = "欢迎,广大,市民,监督,我们,的,服务,质量",
        audioToSpeak = "欢迎广大市民监督我们的服务质量。"
    )
)

val bab252Stage1Part2Exercises = listOf(
    Exercise(
        id = "u252_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s1_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u252_s1_p2_p1_1", "mengawasi", "", R.drawable.art_edu_study, true),
            PictureOption("u252_s1_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u252_s1_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u252_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "透明",
        targetPinyin = "tòumíng",
        targetTranslation = "transparan / bening",
        correctAnswer = "transparan / bening",
        audioToSpeak = "透明",
        pictureOptions = listOf(
            PictureOption("u252_s1_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u252_s1_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u252_s1_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u252_s1_p2_p2_1", "transparan / bening", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u252_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s1_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u252_s1_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u252_s1_p2_q3_pc1_opt2", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s1_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u252_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共计",
        targetPinyin = "gòngjì",
        targetTranslation = "berjumlah total",
        correctAnswer = "berjumlah total",
        audioToSpeak = "共计",
        pictureOptions = listOf(
            PictureOption("u252_s1_p2_q3_pc2_opt2", "berjumlah total", "", R.drawable.art_yuan_currency, true),
            PictureOption("u252_s1_p2_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u252_s1_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u252_s1_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u252_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s1_p2_q3_1", "监督", "jiāndū", "mengawasi"),
            MatchPairItem("u252_s1_p2_q3_2", "透明", "tòumíng", "transparan / bening"),
            MatchPairItem("u252_s1_p2_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s1_p2_q3_4", "共计", "gòngjì", "berjumlah total")
        )
    ),
    Exercise(
        id = "u252_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengawasi",
        sentenceWithBlank = "监督 (________)",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        correctAnswer = "jiandu",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "u", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "监督"
    ),
    Exercise(
        id = "u252_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "transparan / bening",
        sentenceWithBlank = "透明 (________)",
        targetHanzi = "透明",
        targetPinyin = "tòumíng",
        correctAnswer = "touming",
        keyboardKeys = listOf("t", "o", "u", "m", "i", "n", "g", "a", "e", "b", "d", "h"),
        audioToSpeak = "透明"
    ),
    Exercise(
        id = "u252_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店 价格 公开 透明 大家 买得 放心",
        targetPinyin = "Zhèjiā diàn jiàgé gōngkāi tòumíng dàjiā mǎide fàngxīn",
        targetTranslation = "Harga di toko ini terbuka dan transparan sehingga pembeli tenang.",
        options = listOf(
            "Harga di toko ini terbuka dan transparan sehingga pembeli tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harga di toko ini terbuka dan transparan sehingga pembeli tenang.",
        audioToSpeak = "这家店价格公开透明大家买得放心。"
    ),
    Exercise(
        id = "u252_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买了 一个 透明 的 玻璃 水杯",
        targetPinyin = "Wǒ mǎile yígè tòumíng de bōli shuǐbēi",
        targetTranslation = "Saya membeli sebuah gelas kaca yang bening transparan.",
        options = listOf(
            "Saya membeli sebuah gelas kaca yang bening transparan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli sebuah gelas kaca yang bening transparan.",
        audioToSpeak = "我买了一个透明的玻璃水杯。"
    ),
    Exercise(
        id = "u252_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 店 价格 公开 透明 大家 买得 放心",
        targetPinyin = "Zhèjiā diàn jiàgé gōngkāi tòumíng dàjiā mǎide fàngxīn",
        targetTranslation = "Harga di toko ini terbuka dan transparan sehingga pembeli tenang.",
        sentenceWithBlank = "Arti dari 「监督」 adalah ________.",
        options = listOf("berjumlah total", "memantau", "mengawasi", "transparan"),
        correctAnswer = "mengawasi",
        audioToSpeak = "这家店价格公开透明大家买得放心。"
    ),
    Exercise(
        id = "u252_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga di toko ini terbuka dan transparan sehingga pembeli tenang.",
        targetHanzi = "这家 店 价格 公开 透明 大家 买得 放心",
        targetPinyin = "Zhèjiā diàn jiàgé gōngkāi tòumíng dàjiā mǎide fàngxīn",
        wordChips = listOf("价格:jiàgé", "店:diàn", "大家:dàjiā", "放心:fàngxīn", "这家:Zhèjiā", "买得:mǎide", "透明:tòumíng", "公开:gōngkāi"),
        correctAnswer = "这家,店,价格,公开,透明,大家,买得,放心",
        illustrationRes = 0,
        audioToSpeak = "这家店价格公开透明大家买得放心。"
    ),
    Exercise(
        id = "u252_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya membeli sebuah gelas kaca yang bening transparan.",
        targetHanzi = "我 买了 一个 透明 的 玻璃 水杯",
        targetPinyin = "Wǒ mǎile yígè tòumíng de bōli shuǐbēi",
        wordChips = listOf("玻璃:bōli", "水杯:shuǐbēi", "透明:tòumíng", "的:de", "一个:yígè", "买了:mǎile", "我:Wǒ"),
        correctAnswer = "我,买了,一个,透明,的,玻璃,水杯",
        audioToSpeak = "我买了一个透明的玻璃水杯。"
    )
)
