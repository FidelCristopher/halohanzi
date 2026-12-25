package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 117 (New HSK 5) — Stage 3: 具备, 具有, 口袋, 龙
val bab117Stage3Part1Exercises = listOf(
    Exercise(
        id = "u117_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具备",
        targetPinyin = "jùbèi",
        targetTranslation = "memiliki syarat / dilengkapi",
        correctAnswer = "memiliki syarat / dilengkapi",
        audioToSpeak = "具备",
        pictureOptions = listOf(
            PictureOption("u117_s3_p1_q1_o_1", "memiliki syarat / dilengkapi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u117_s3_p1_q1_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u117_s3_p1_q1_o_3", "cuaca bersalju", "", R.drawable.art_weather_snow, false),
            PictureOption("u117_s3_p1_q1_o_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u117_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具有",
        targetPinyin = "jùyǒu",
        targetTranslation = "memiliki / mengandung",
        correctAnswer = "memiliki / mengandung",
        audioToSpeak = "具有",
        pictureOptions = listOf(
            PictureOption("u117_s3_p1_q2_o_1", "memiliki / mengandung", "", R.drawable.art_edu_study, true),
            PictureOption("u117_s3_p1_q2_o_2", "kamar mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u117_s3_p1_q2_o_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u117_s3_p1_q2_o_4", "bernyanyi", "", R.drawable.art_digi_music_sing, false)
        )
    ),

    Exercise(
        id = "u117_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s3_p1_q3_1", "具备", "jùbèi", "dilengkapi / punya syarat"),
            MatchPairItem("u117_s3_p1_q3_2", "具有", "jùyǒu", "memiliki / mengandung"),
            MatchPairItem("u117_s3_p1_q3_3", "能力", "nénglì", "kemampuan"),
            MatchPairItem("u117_s3_p1_q3_4", "价值", "jiàzhí", "nilai")
        )
    ),

    Exercise(
        id = "u117_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memiliki syarat / dilengkapi",
        sentenceWithBlank = "具备 (________)",
        targetHanzi = "具备",
        targetPinyin = "jùbèi",
        correctAnswer = "jubei",
        keyboardKeys = listOf("j", "u", "b", "e", "i", "a", "o", "d", "g", "h", "l", "m"),
        audioToSpeak = "具备"
    ),

    Exercise(
        id = "u117_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memiliki / mengandung",
        sentenceWithBlank = "具有 (________)",
        targetHanzi = "具有",
        targetPinyin = "jùyǒu",
        correctAnswer = "juyou",
        keyboardKeys = listOf("j", "u", "y", "o", "a", "e", "i", "b", "d", "g", "h", "l"),
        audioToSpeak = "具有"
    ),

    Exercise(
        id = "u117_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "优秀 的 设计师 需要 具备 丰富 的 审美 能力",
        targetPinyin = "Yōuxiù de shèjìshī xūyào jùbèi fēngfù de shěnměi nénglì",
        targetTranslation = "Desainer yang unggul perlu memiliki kemampuan estetika yang kaya.",
        options = listOf(
            "Desainer yang unggul perlu memiliki kemampuan estetika yang kaya.",
            "Pelari profesional perlu menjaga pola latihan fisik setiap pagi.",
            "Koki berpengalaman perlu memilih bahan masakan segar setiap hari.",
            "Guru bahasa perlu menyiapkan materi latihan interaktif bagi murid."
        ),
        correctAnswer = "Desainer yang unggul perlu memiliki kemampuan estetika yang kaya.",
        audioToSpeak = "优秀的设计师需要具备丰富的审美能力。"
    ),

    Exercise(
        id = "u117_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 古老 的 木质 建筑 具有 极 高 历史 价值",
        targetPinyin = "Zhè zuò gǔlǎo de mùzhì jiànzhù jùyǒu jí gāo lìshǐ jiàzhí",
        targetTranslation = "Bangunan kayu kuno ini memiliki nilai sejarah yang sangat tinggi.",
        options = listOf(
            "Bangunan kayu kuno ini memiliki nilai sejarah yang sangat tinggi.",
            "Taman botani modern ini menyediakan jalur jalan kaki yang luas.",
            "Stasiun kereta cepat ini melayani ribuan penumpang setiap harinya.",
            "Perpustakaan kota ini mengadakan pameran buku langka bulan depan."
        ),
        correctAnswer = "Bangunan kayu kuno ini memiliki nilai sejarah yang sangat tinggi.",
        audioToSpeak = "这座古老的木质建筑具有极高历史价值。"
    ),

    Exercise(
        id = "u117_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 间 新 公寓 已经 具备 了 完善 的 生活 设施",
        targetPinyin = "Zhè jiān xīn gōngyù yǐjīng jùbèi le wánshàn de shēnghuó shèshī",
        targetTranslation = "Apartemen baru ini sudah dilengkapi fasilitas kehidupan yang lengkap.",
        sentenceWithBlank = "Apartemen baru ini sudah ________ fasilitas kehidupan yang lengkap.",
        options = listOf("dilengkapi", "dihapus", "ditunda", "dilipat"),
        correctAnswer = "dilengkapi",
        audioToSpeak = "这间新公寓已经具备了完善的生活设施。"
    ),

    Exercise(
        id = "u117_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karya seni tradisional ini memiliki ciri khas budaya yang kuat.",
        targetHanzi = "这 件 作品 具有 独特 风格",
        targetPinyin = "Zhè jiàn zuòpǐn jùyǒu dútè fēnggé",
        wordChips = listOf("这:Zhè", "件:jiàn", "作品:zuòpǐn", "具有:jùyǒu", "独特:dútè", "风格:fēnggé"),
        correctAnswer = "这,件,作品,具有,独特,风格",
        illustrationRes = 0,
        audioToSpeak = "这件作品具有独特风格。"
    ),

    Exercise(
        id = "u117_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia sudah memiliki pengalaman kerja yang memadai untuk posisi ini.",
        targetHanzi = "她 已经 具备 丰富 工作 经验",
        targetPinyin = "Tā yǐjīng jùbèi fēngfù gōngzuò jīngyàn",
        wordChips = listOf("她:Tā", "已经:yǐjīng", "具备:jùbèi", "丰富:fēngfù", "工作:gōngzuò", "经验:jīngyàn"),
        correctAnswer = "她,已经,具备,丰富,工作,经验",
        audioToSpeak = "她已经具备丰富工作经验。"
    )
)

val bab117Stage3Part2Exercises = listOf(
    Exercise(
        id = "u117_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口袋",
        targetPinyin = "kǒudai",
        targetTranslation = "saku / kantong",
        correctAnswer = "saku / kantong",
        audioToSpeak = "口袋",
        pictureOptions = listOf(
            PictureOption("u117_s3_p2_q1_o_1", "saku / kantong", "", R.drawable.art_cloth_pants, true),
            PictureOption("u117_s3_p2_q1_o_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u117_s3_p2_q1_o_3", "kemeja putih", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u117_s3_p2_q1_o_4", "uang yuan", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u117_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "龙",
        targetPinyin = "lóng",
        targetTranslation = "naga",
        correctAnswer = "naga",
        audioToSpeak = "龙",
        pictureOptions = listOf(
            PictureOption("u117_s3_p2_q2_o_1", "naga", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u117_s3_p2_q2_o_2", "burung kecil", "", R.drawable.art_nature_bird, false),
            PictureOption("u117_s3_p2_q2_o_3", "matahari pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u117_s3_p2_q2_o_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u117_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s3_p2_q3_1", "口袋", "kǒudai", "saku / kantong"),
            MatchPairItem("u117_s3_p2_q3_2", "龙", "lóng", "naga"),
            MatchPairItem("u117_s3_p2_q3_3", "钥匙", "yàoshi", "kunci"),
            MatchPairItem("u117_s3_p2_q3_4", "吉祥", "jíxiáng", "keberuntungan")
        )
    ),

    Exercise(
        id = "u117_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saku / kantong",
        sentenceWithBlank = "口袋 (________)",
        targetHanzi = "口袋",
        targetPinyin = "kǒudai",
        correctAnswer = "koudai",
        keyboardKeys = listOf("k", "o", "u", "d", "a", "i", "e", "b", "g", "h", "j", "l"),
        audioToSpeak = "口袋"
    ),

    Exercise(
        id = "u117_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naga",
        sentenceWithBlank = "龙 (________)",
        targetHanzi = "龙",
        targetPinyin = "lóng",
        correctAnswer = "long",
        keyboardKeys = listOf("l", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "龙"
    ),

    Exercise(
        id = "u117_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 从 外套 口袋 里 掏出 了 一 把 钥匙",
        targetPinyin = "Tā cóng wàitào kǒudai lǐ tāochū le yì bǎ yàoshi",
        targetTranslation = "Ia mengeluarkan sebuah kunci dari dalam saku jaketnya.",
        options = listOf(
            "Ia mengeluarkan sebuah kunci dari dalam saku jaketnya.",
            "Ia menyimpan sebuah buku catatan di atas meja ruang kerjanya.",
            "Ia menggantung sebuah payung biru di samping pintu masuk.",
            "Ia meletakkan sebuah koper kecil di bagasi mobil belakang."
        ),
        correctAnswer = "Ia mengeluarkan sebuah kunci dari dalam saku jaketnya.",
        audioToSpeak = "他从外套口袋里掏出了一把钥匙。"
    ),

    Exercise(
        id = "u117_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 传统 文化 中 龙 象征 着 吉祥 与 力量",
        targetPinyin = "Zài chuántǒng wénhuà zhōng lóng xiàngzhēng zhe jíxiáng yǔ lìliàng",
        targetTranslation = "Dalam budaya tradisional, naga melambangkan keberuntungan dan kekuatan.",
        options = listOf(
            "Dalam budaya tradisional, naga melambangkan keberuntungan dan kekuatan.",
            "Dalam arsitektur modern, kaca lebar menghadirkan cahaya alami maksimal.",
            "Dalam dunia pendidikan, disiplin harian membentuk kebiasaan belajar baik.",
            "Dalam olahraga beregu, kerja sama tim menentukan kemenangan akhir."
        ),
        correctAnswer = "Dalam budaya tradisional, naga melambangkan keberuntungan dan kekuatan.",
        audioToSpeak = "在传统文化中龙象征着吉祥与力量。"
    ),

    Exercise(
        id = "u117_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "手机 放 在 裤子 口袋 里 走路 时 要 小心",
        targetPinyin = "Shǒujī fàng zài kùzi kǒudai lǐ zǒulù shí yào xiǎoxīn",
        targetTranslation = "Ponsel yang ditaruh di saku celana harus dijaga hati-hati saat berjalan.",
        sentenceWithBlank = "Ponsel yang ditaruh di ________ celana harus dijaga hati-hati saat berjalan.",
        options = listOf("saku", "panci", "lemari", "lampu"),
        correctAnswer = "saku",
        audioToSpeak = "手机放在裤子口袋里走路时要小心。"
    ),

    Exercise(
        id = "u117_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertunjukan tari naga saat Tahun Baru Imlek sangat meriah.",
        targetHanzi = "春节 的 舞 龙 表演 很 精彩",
        targetPinyin = "Chūnjié de wǔ lóng biǎoyǎn hěn jīngcǎi",
        wordChips = listOf("春节:Chūnjié", "的:de", "舞:wǔ", "龙:lóng", "表演:biǎoyǎn", "很:hěn", "精彩:jīngcǎi"),
        correctAnswer = "春节,的,舞,龙,表演,很,精彩",
        illustrationRes = 0,
        audioToSpeak = "春节的舞龙表演很精彩。"
    ),

    Exercise(
        id = "u117_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam saku mantelnya tersimpan kartu transportasi umum.",
        targetHanzi = "大衣 口袋 里 装着 公交卡",
        targetPinyin = "Dàyī kǒudai lǐ zhuāngzhe gōngjiāokǎ",
        wordChips = listOf("大衣:Dàyī", "口袋:kǒudai", "里:lǐ", "装着:zhuāngzhe", "公交卡:gōngjiāokǎ"),
        correctAnswer = "大衣,口袋,里,装着,公交卡",
        audioToSpeak = "大衣口袋里装着公交卡。"
    )
)
