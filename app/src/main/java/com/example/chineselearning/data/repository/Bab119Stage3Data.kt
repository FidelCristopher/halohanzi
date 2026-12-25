package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 119 (New HSK 5) — Stage 3: 美味, 烧, 烧烤, 食用
val bab119Stage3Part1Exercises = listOf(
    Exercise(
        id = "u119_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美味",
        targetPinyin = "měiwèi",
        targetTranslation = "lezat / kelezatan",
        correctAnswer = "lezat / kelezatan",
        audioToSpeak = "美味",
        pictureOptions = listOf(
            PictureOption("u119_s3_p1_q1_o_1", "lezat / kelezatan", "", R.drawable.art_food_noodles, true),
            PictureOption("u119_s3_p1_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u119_s3_p1_q1_o_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u119_s3_p1_q1_o_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u119_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烧",
        targetPinyin = "shāo",
        targetTranslation = "memasak / membakar",
        correctAnswer = "memasak / membakar",
        audioToSpeak = "烧",
        pictureOptions = listOf(
            PictureOption("u119_s3_p1_q2_o_1", "memasak / membakar", "", R.drawable.art_weather_hot, true),
            PictureOption("u119_s3_p1_q2_o_2", "cuaca dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u119_s3_p1_q2_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u119_s3_p1_q2_o_4", "ujian", "", R.drawable.art_edu_exam_test, false)
        )
    ),

    Exercise(
        id = "u119_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s3_p1_q3_1", "美味", "měiwèi", "lezat / kelezatan"),
            MatchPairItem("u119_s3_p1_q3_2", "烧", "shāo", "memasak / mendidihkan"),
            MatchPairItem("u119_s3_p1_q3_3", "佳肴", "jiāyáo", "hidangan istimewa"),
            MatchPairItem("u119_s3_p1_q3_4", "开水", "kāishuǐ", "air mendidih")
        )
    ),

    Exercise(
        id = "u119_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lezat / kelezatan",
        sentenceWithBlank = "美味 (________)",
        targetHanzi = "美味",
        targetPinyin = "měiwèi",
        correctAnswer = "meiwei",
        keyboardKeys = listOf("m", "e", "i", "w", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "美味"
    ),

    Exercise(
        id = "u119_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasak / membakar",
        sentenceWithBlank = "烧 (________)",
        targetHanzi = "烧",
        targetPinyin = "shāo",
        correctAnswer = "shao",
        keyboardKeys = listOf("s", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "烧"
    ),

    Exercise(
        id = "u119_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 亲手 做 的 红烧肉 是 我 记忆 中 最 美味 的 菜",
        targetPinyin = "Nǎinai qīnshǒu zuò de hóngshāoròu shì wǒ jìyì zhōng zuì měiwèi de cài",
        targetTranslation = "Daging semur buatan tangan nenek adalah hidangan paling lezat dalam ingatanku.",
        options = listOf(
            "Daging semur buatan tangan nenek adalah hidangan paling lezat dalam ingatanku.",
            "Lagu rakyat yang dinyanyikan kakek adalah melodi paling indah di masa kecilku.",
            "Buku dongeng yang dibelikan ibu adalah hadiah paling berkesan di ulang tahunku.",
            "Perjalanan kereta ke pantai selatan adalah liburan paling seru bersama keluargaku."
        ),
        correctAnswer = "Daging semur buatan tangan nenek adalah hidangan paling lezat dalam ingatanku.",
        audioToSpeak = "奶奶亲手做的红烧肉是我记忆中最美味的菜。"
    ),

    Exercise(
        id = "u119_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客人 快 到 了 请 先 烧 一 壶 热水 泡茶",
        targetPinyin = "Kèrén kuài dào le qǐng xiān shāo yì hú rèshuǐ pàochá",
        targetTranslation = "Tamu sebentar lagi tiba, tolong rebus dulu satu teko air panas untuk menyeduh teh.",
        options = listOf(
            "Tamu sebentar lagi tiba, tolong rebus dulu satu teko air panas untuk menyeduh teh.",
            "Rapat sebentar lagi mulai, tolong bagikan dulu agenda acara kepada peserta.",
            "Hujan sebentar lagi turun, tolong angkat dulu jemuran pakaian dari balkon.",
            "Kereta sebentar lagi berangkat, tolong siapkan dulu tiket di pintu peron."
        ),
        correctAnswer = "Tamu sebentar lagi tiba, tolong rebus dulu satu teko air panas untuk menyeduh teh.",
        audioToSpeak = "客人快到了请先烧一壶热水泡茶。"
    ),

    Exercise(
        id = "u119_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 夜市 小吃 既 实惠 又 非常 美味",
        targetPinyin = "Zhè jiā yèshì xiǎochī jì shíhuì yòu fēicháng měiwèi",
        targetTranslation = "Jajanan pasar malam ini terjangkau sekaligus sangat lezat.",
        sentenceWithBlank = "Jajanan pasar malam ini terjangkau sekaligus sangat ________.",
        options = listOf("lezat", "sibuk", "sempit", "berat"),
        correctAnswer = "lezat",
        audioToSpeak = "这家夜市小吃既实惠又非常美味。"
    ),

    Exercise(
        id = "u119_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah sangat pandai memasak ikan rebus kecap yang harum.",
        targetHanzi = "爸爸 特别 会 烧 红烧鱼",
        targetPinyin = "Bàba tèbié huì shāo hóngshāoyú",
        wordChips = listOf("爸爸:Bàba", "特别:tèbié", "会:huì", "烧:shāo", "红烧鱼:hóngshāoyú"),
        correctAnswer = "爸爸,特别,会,烧,红烧鱼",
        illustrationRes = 0,
        audioToSpeak = "爸爸特别会烧红烧鱼。"
    ),

    Exercise(
        id = "u119_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hidangan makan malam hari ini sungguh kaya warna dan lezat.",
        targetHanzi = "今晚 的 菜肴 非常 美味",
        targetPinyin = "Jīnwǎn de càiyáo fēicháng měiwèi",
        wordChips = listOf("今晚:Jīnwǎn", "的:de", "菜肴:càiyáo", "非常:fēicháng", "美味:měiwèi"),
        correctAnswer = "今晚,的,菜肴,非常,美味",
        audioToSpeak = "今晚的菜肴非常美味。"
    )
)

val bab119Stage3Part2Exercises = listOf(
    Exercise(
        id = "u119_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烧烤",
        targetPinyin = "shāokǎo",
        targetTranslation = "barbekyu / panggang",
        correctAnswer = "barbekyu / panggang",
        audioToSpeak = "烧烤",
        pictureOptions = listOf(
            PictureOption("u119_s3_p2_q1_o_1", "barbekyu / panggang", "", R.drawable.art_two_friends, true),
            PictureOption("u119_s3_p2_q1_o_2", "belajar", "", R.drawable.art_edu_study, false),
            PictureOption("u119_s3_p2_q1_o_3", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u119_s3_p2_q1_o_4", "kamar mandi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u119_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食用",
        targetPinyin = "shíyòng",
        targetTranslation = "dikonsumsi / layak makan",
        correctAnswer = "dikonsumsi / layak makan",
        audioToSpeak = "食用",
        pictureOptions = listOf(
            PictureOption("u119_s3_p2_q2_o_1", "dikonsumsi / layak makan", "", R.drawable.art_med_healthy, true),
            PictureOption("u119_s3_p2_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u119_s3_p2_q2_o_3", "pertanyaan", "", R.drawable.art_log_question, false),
            PictureOption("u119_s3_p2_q2_o_4", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u119_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s3_p2_q3_1", "烧烤", "shāokǎo", "barbekyu"),
            MatchPairItem("u119_s3_p2_q3_2", "食用", "shíyòng", "dikonsumsi / pangan"),
            MatchPairItem("u119_s3_p2_q3_3", "户外", "hùwài", "luar ruangan"),
            MatchPairItem("u119_s3_p2_q3_4", "安全", "ānquán", "aman")
        )
    ),

    Exercise(
        id = "u119_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barbekyu / panggang",
        sentenceWithBlank = "烧烤 (________)",
        targetHanzi = "烧烤",
        targetPinyin = "shāokǎo",
        correctAnswer = "shaokao",
        keyboardKeys = listOf("s", "h", "a", "o", "k", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "烧烤"
    ),

    Exercise(
        id = "u119_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dikonsumsi / layak makan",
        sentenceWithBlank = "食用 (________)",
        targetHanzi = "食用",
        targetPinyin = "shíyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "食用"
    ),

    Exercise(
        id = "u119_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 和 好友 在 郊外 营地 举办 了 烧烤 聚会",
        targetPinyin = "Zhōumò wǒmen hé hǎoyǒu zài jiāowài yíngdì jǔbàn le shāokǎo jùhuì",
        targetTranslation = "Akhir pekan kami bersama sahabat mengadakan acara kumpul barbekyu di perkemahan pinggiran kota.",
        options = listOf(
            "Akhir pekan kami bersama sahabat mengadakan acara kumpul barbekyu di perkemahan pinggiran kota.",
            "Akhir pekan kami bersama keluarga menonton pertunjukan teater di pusat kesenian.",
            "Akhir pekan kami bersama rekan kerja mengikuti lomba lari amal di taman kota.",
            "Akhir pekan kami bersama teman sekelas mengunjungi pameran buku internasional."
        ),
        correctAnswer = "Akhir pekan kami bersama sahabat mengadakan acara kumpul barbekyu di perkemahan pinggiran kota.",
        audioToSpeak = "周末我们和好友在郊外营地举办了烧烤聚会。"
    ),

    Exercise(
        id = "u119_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 务必 确认 食品 保质期 后 再 放心 食用",
        targetPinyin = "Qǐng wùbì quèrèn shípǐn bǎozhìqī hòu zài fàngxīn shíyòng",
        targetTranslation = "Harap pastikan memeriksa tanggal kedaluwarsa makanan sebelum dikonsumsi dengan tenang.",
        options = listOf(
            "Harap pastikan memeriksa tanggal kedaluwarsa makanan sebelum dikonsumsi dengan tenang.",
            "Harap pastikan menyimpan struk pembelian sebelum meninggalkan meja kasir.",
            "Harap pastikan mematikan kompor gas sebelum meninggalkan dapur rumah.",
            "Harap pastikan mengunci pintu kamar sebelum berangkat bekerja pagi."
        ),
        correctAnswer = "Harap pastikan memeriksa tanggal kedaluwarsa makanan sebelum dikonsumsi dengan tenang.",
        audioToSpeak = "请务必确认食品保质期后再放心食用。"
    ),

    Exercise(
        id = "u119_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这种 植物 榨 出来 的 食用 油 既 清香 又 健康",
        targetPinyin = "Zhèzhǒng zhíwù zhà chūlái de shíyòng yóu jì qīngxiāng yòu jiànkāng",
        targetTranslation = "Minyak goreng konsumsi dari tanaman ini harum sekaligus sehat.",
        sentenceWithBlank = "Minyak goreng ________ dari tanaman ini harum sekaligus sehat.",
        options = listOf("konsumsi", "bensin", "mawar", "ketua"),
        correctAnswer = "konsumsi",
        audioToSpeak = "这种植物榨出来的食用油既清香又健康。"
    ),

    Exercise(
        id = "u119_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makanan panggang barbekyu enak tetapi sebaiknya tidak dimakan berlebihan.",
        targetHanzi = "烧烤 虽 香 但 不宜 多 吃",
        targetPinyin = "Shāokǎo suī xiāng dàn bùyí duō chī",
        wordChips = listOf("烧烤:Shāokǎo", "虽:suī", "香:xiāng", "但:dàn", "不宜:bùyí", "多:duō", "吃:chī"),
        correctAnswer = "烧烤,虽,香,但,不宜,多,吃",
        illustrationRes = 0,
        audioToSpeak = "烧烤虽香但不宜多吃。"
    ),

    Exercise(
        id = "u119_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buah segar ini dapat langsung dicuci bersih lalu dikonsumsi.",
        targetHanzi = "这种 水果 洗净 就 可以 食用",
        targetPinyin = "Zhèzhǒng shuǐguǒ xǐjìng jiù kěyǐ shíyòng",
        wordChips = listOf("这种:Zhèzhǒng", "水果:shuǐguǒ", "洗净:xǐjìng", "就:jiù", "可以:kěyǐ", "食用:shíyòng"),
        correctAnswer = "这种,水果,洗净,就,可以,食用",
        audioToSpeak = "这种水果洗净就可以食用。"
    )
)
