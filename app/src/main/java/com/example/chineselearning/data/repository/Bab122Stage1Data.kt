package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 122 (New HSK 5) — Stage 1: 宝贵, 便利店, 花费, 话费
val bab122Stage1Part1Exercises = listOf(
    Exercise(
        id = "u122_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝贵",
        targetPinyin = "bǎoguì",
        targetTranslation = "berharga",
        correctAnswer = "berharga",
        audioToSpeak = "宝贵",
        pictureOptions = listOf(
            PictureOption("u122_s1_p1_q1_o_1", "berharga", "", R.drawable.art_eval_trophy, true),
            PictureOption("u122_s1_p1_q1_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u122_s1_p1_q1_o_3", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u122_s1_p1_q1_o_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u122_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便利店",
        targetPinyin = "biànlìdiàn",
        targetTranslation = "minimarket",
        correctAnswer = "minimarket",
        audioToSpeak = "便利店",
        pictureOptions = listOf(
            PictureOption("u122_s1_p1_q2_o_1", "minimarket", "", R.drawable.art_shop_mall, true),
            PictureOption("u122_s1_p1_q2_o_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u122_s1_p1_q2_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u122_s1_p1_q2_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u122_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s1_p1_q3_1", "宝贵", "bǎoguì", "berharga"),
            MatchPairItem("u122_s1_p1_q3_2", "便利店", "biànlìdiàn", "minimarket"),
            MatchPairItem("u122_s1_p1_q3_3", "经验", "jīngyàn", "pengalaman"),
            MatchPairItem("u122_s1_p1_q3_4", "全天", "quántiān", "sepanjang hari")
        )
    ),

    Exercise(
        id = "u122_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berharga",
        sentenceWithBlank = "宝贵 (________)",
        targetHanzi = "宝贵",
        targetPinyin = "bǎoguì",
        correctAnswer = "baogui",
        keyboardKeys = listOf("b", "a", "o", "g", "u", "i", "e", "d", "h", "j", "l", "m"),
        audioToSpeak = "宝贵"
    ),

    Exercise(
        id = "u122_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minimarket",
        sentenceWithBlank = "便利店 (________)",
        targetHanzi = "便利店",
        targetPinyin = "biànlìdiàn",
        correctAnswer = "bianlidian",
        keyboardKeys = listOf("b", "i", "a", "n", "l", "d", "e", "o", "u", "g", "h", "j"),
        audioToSpeak = "便利店"
    ),

    Exercise(
        id = "u122_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "非常 感谢 您 在 会议 上 提出 的 宝贵 建议",
        targetPinyin = "Fēicháng gǎnxiè nín zài huìyì shang tíchū de bǎoguì jiànyì",
        targetTranslation = "Terima kasih banyak atas saran berharga yang Anda sampaikan dalam rapat.",
        options = listOf(
            "Terima kasih banyak atas saran berharga yang Anda sampaikan dalam rapat.",
            "Terima kasih banyak atas hadiah ulang tahun yang Anda kirim kemarin.",
            "Terima kasih banyak atas undangan makan malam bersama keluarga Anda.",
            "Terima kasih banyak atas bantuan Anda mencarikan rute menuju bandara."
        ),
        correctAnswer = "Terima kasih banyak atas saran berharga yang Anda sampaikan dalam rapat.",
        audioToSpeak = "非常感谢您在会议上提出的宝贵建议。"
    ),

    Exercise(
        id = "u122_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 门口 的 便利店 二十四 小时 营业 特别 方便",
        targetPinyin = "Xiǎoqū ménkǒu de biànlìdiàn èrshísì xiǎoshí yíngyè tèbié fāngbiàn",
        targetTranslation = "Minimarket di depan kompleks buka dua puluh empat jam, sangat praktis.",
        options = listOf(
            "Minimarket di depan kompleks buka dua puluh empat jam, sangat praktis.",
            "Perpustakaan di pusat kota menyediakan ruang baca yang luas dan tenang.",
            "Restoran di tepi danau menyajikan pemandangan matahari terbenam yang indah.",
            "Stasiun di dekat kantor memiliki jadwal kereta cepat setiap sepuluh menit."
        ),
        correctAnswer = "Minimarket di depan kompleks buka dua puluh empat jam, sangat praktis.",
        audioToSpeak = "小区门口的便利店二十四小时营业特别方便。"
    ),

    Exercise(
        id = "u122_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "时间 是 人生 中 最 宝贵 的 财富 应当 珍惜",
        targetPinyin = "Shíjiān shì rénshēng zhōng zuì bǎoguì de cáifù yīngdāng zhēnxī",
        targetTranslation = "Waktu adalah harta paling berharga dalam hidup yang harus dihargai.",
        sentenceWithBlank = "Waktu adalah harta paling ________ dalam hidup yang harus dihargai.",
        options = listOf("berharga", "murah", "singkat", "dingin"),
        correctAnswer = "berharga",
        audioToSpeak = "时间是人生中最宝贵的财富应当珍惜。"
    ),

    Exercise(
        id = "u122_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mampir ke minimarket sebentar untuk membeli sebotol air mineral.",
        targetHanzi = "我 去 便利店 买 瓶 矿泉水",
        targetPinyin = "Wǒ qù biànlìdiàn mǎi píng kuàngquánshuǐ",
        wordChips = listOf("我:Wǒ", "去:qù", "便利店:biànlìdiàn", "买:mǎi", "瓶:píng", "矿泉水:kuàngquánshuǐ"),
        correctAnswer = "我,去,便利店,买,瓶,矿泉水",
        illustrationRes = 0,
        audioToSpeak = "我去便利店买瓶矿泉水。"
    ),

    Exercise(
        id = "u122_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengalaman kerja lapangan ini sungguh sangat berharga bagi kami.",
        targetHanzi = "这次 实践 经验 非常 宝贵",
        targetPinyin = "Zhècì shíjiàn jīngyàn fēicháng bǎoguì",
        wordChips = listOf("这次:Zhècì", "实践:shíjiàn", "经验:jīngyàn", "非常:fēicháng", "宝贵:bǎoguì"),
        correctAnswer = "这次,实践,经验,非常,宝贵",
        audioToSpeak = "这次实践经验非常宝贵。"
    )
)

val bab122Stage1Part2Exercises = listOf(
    Exercise(
        id = "u122_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花费",
        targetPinyin = "huāfèi",
        targetTranslation = "menghabiskan biaya / waktu",
        correctAnswer = "menghabiskan biaya / waktu",
        audioToSpeak = "花费",
        pictureOptions = listOf(
            PictureOption("u122_s1_p2_q1_o_1", "menghabiskan biaya / waktu", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s1_p2_q1_o_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u122_s1_p2_q1_o_3", "koper", "", R.drawable.art_tour_travel, false),
            PictureOption("u122_s1_p2_q1_o_4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),

    Exercise(
        id = "u122_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话费",
        targetPinyin = "huàfèi",
        targetTranslation = "pulsa / tagihan telepon",
        correctAnswer = "pulsa / tagihan telepon",
        audioToSpeak = "话费",
        pictureOptions = listOf(
            PictureOption("u122_s1_p2_q2_o_1", "pulsa / tagihan telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u122_s1_p2_q2_o_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u122_s1_p2_q2_o_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u122_s1_p2_q2_o_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u122_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s1_p2_q3_1", "花费", "huāfèi", "menghabiskan"),
            MatchPairItem("u122_s1_p2_q3_2", "话费", "huàfèi", "pulsa / tagihan telepon"),
            MatchPairItem("u122_s1_p2_q3_3", "精力", "jīnglì", "tenaga / energi"),
            MatchPairItem("u122_s1_p2_q3_4", "充值", "chōngzhí", "isi ulang")
        )
    ),

    Exercise(
        id = "u122_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghabiskan biaya / waktu",
        sentenceWithBlank = "花费 (________)",
        targetHanzi = "花费",
        targetPinyin = "huāfèi",
        correctAnswer = "huafei",
        keyboardKeys = listOf("h", "u", "a", "f", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "花费"
    ),

    Exercise(
        id = "u122_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulsa / tagihan telepon",
        sentenceWithBlank = "话费 (________)",
        targetHanzi = "话费",
        targetPinyin = "huàfèi",
        correctAnswer = "huafei",
        keyboardKeys = listOf("h", "u", "a", "f", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "话费"
    ),

    Exercise(
        id = "u122_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "完成 这 项 科研 项目 花费 了 团队 整整 一 年 时间",
        targetPinyin = "Wánchéng zhè xiàng kēyán xiàngmù huāfèi le tuánduì zhěngzhěng yì nián shíjiān",
        targetTranslation = "Menyelesaikan proyek riset ini menghabiskan waktu tim selama satu tahun penuh.",
        options = listOf(
            "Menyelesaikan proyek riset ini menghabiskan waktu tim selama satu tahun penuh.",
            "Merencanakan liburan keluarga ini membutuhkan kerja sama seluruh anggota.",
            "Mempelajari kosakata baru setiap pagi meningkatkan kelancaran berbicara.",
            "Menata ulang ruang kerja ini membuat suasana bekerja semakin nyaman."
        ),
        correctAnswer = "Menyelesaikan proyek riset ini menghabiskan waktu tim selama satu tahun penuh.",
        audioToSpeak = "完成这项科研项目花费了团队整整一年时间。"
    ),

    Exercise(
        id = "u122_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 提醒 余额 不足 我 马上 在 网上 充 了 话费",
        targetPinyin = "Shǒujī tíxǐng yú'é bùzú wǒ mǎshàng zài wǎngshàng chōng le huàfèi",
        targetTranslation = "Ponsel mengingatkan saldo kurang, saya langsung mengisi ulang pulsa secara daring.",
        options = listOf(
            "Ponsel mengingatkan saldo kurang, saya langsung mengisi ulang pulsa secara daring.",
            "Cuaca berubah mendung, saya langsung mengambil payung lipat di dekat pintu.",
            "Bel kelas berbunyi, para siswa langsung duduk rapi di bangku masing-masing.",
            "Pesanan makanan tiba, kami langsung menyiapkan piring di meja makan."
        ),
        correctAnswer = "Ponsel mengingatkan saldo kurang, saya langsung mengisi ulang pulsa secara daring.",
        audioToSpeak = "手机提醒余额不足我马上在网上充了话费。"
    ),

    Exercise(
        id = "u122_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 用 手机 应用 交 话费 只需 几 秒钟",
        targetPinyin = "Xiànzài yòng shǒujī yìngyòng jiāo huàfèi zhǐxū jǐ miǎozhōng",
        targetTranslation = "Sekarang membayar tagihan telepon lewat aplikasi ponsel hanya butuh beberapa detik.",
        sentenceWithBlank = "Sekarang membayar ________ lewat aplikasi ponsel hanya butuh beberapa detik.",
        options = listOf("tagihan telepon", "ongkos kirim", "jam beker", "provinsi"),
        correctAnswer = "tagihan telepon",
        audioToSpeak = "现在用手机应用交话费只需几秒钟。"
    ),

    Exercise(
        id = "u122_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perjalanan wisata kali ini tidak menghabiskan biaya terlalu banyak.",
        targetHanzi = "这次 旅行 没 花费 多少 钱",
        targetPinyin = "Zhècì lǚxíng méi huāfèi duōshao qián",
        wordChips = listOf("这次:Zhècì", "旅行:lǚxíng", "没:méi", "花费:huāfèi", "多少:duōshao", "钱:qián"),
        correctAnswer = "这次,旅行,没,花费,多少,钱",
        illustrationRes = 0,
        audioToSpeak = "这次旅行没花费多少钱。"
    ),

    Exercise(
        id = "u122_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap bulan tagihan telepon saya sekitar lima puluh yuan.",
        targetHanzi = "我 每月 话费 大约 五十 元",
        targetPinyin = "Wǒ měiyuè huàfèi dàyuē wǔshí yuán",
        wordChips = listOf("我:Wǒ", "每月:měiyuè", "话费:huàfèi", "大约:dàyuē", "五十:wǔshí", "元:yuán"),
        correctAnswer = "我,每月,话费,大约,五十,元",
        audioToSpeak = "我每月话费大约五十元。"
    )
)
