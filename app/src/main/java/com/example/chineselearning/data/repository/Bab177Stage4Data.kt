package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage4Part1Exercises = listOf(
    Exercise(
        id = "u177_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趋势",
        targetPinyin = "qūshì",
        targetTranslation = "tren / kecenderungan",
        correctAnswer = "tren / kecenderungan",
        audioToSpeak = "趋势",
        pictureOptions = listOf(
            PictureOption("u177_s4_p1_opt1_1", "tren / kecenderungan", "", R.drawable.art_pos_up, true),
            PictureOption("u177_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u177_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u177_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u177_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上涨",
        targetPinyin = "shàngzhǎng",
        targetTranslation = "naik / melonjak (harga)",
        correctAnswer = "naik / melonjak (harga)",
        audioToSpeak = "上涨",
        pictureOptions = listOf(
            PictureOption("u177_s4_p1_opt2_1", "naik / melonjak (harga)", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u177_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u177_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u177_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u177_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s4_p1_m3_1", "趋势", "qūshì", "tren / kecenderungan"),
            MatchPairItem("u177_s4_p1_m3_2", "上涨", "shàngzhǎng", "naik / melonjak (harga)"),
            MatchPairItem("u177_s4_p1_m3_3", "升", "shēng", "naik / terbit / liter"),
            MatchPairItem("u177_s4_p1_m3_4", "形势", "xíngshì", "situasi / kondisi")
        )
    ),

    Exercise(
        id = "u177_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tren / kecenderungan",
        sentenceWithBlank = "趋势 (________)",
        targetHanzi = "趋势",
        targetPinyin = "qūshì",
        correctAnswer = "qushi",
        keyboardKeys = listOf("q", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "趋势"
    ),

    Exercise(
        id = "u177_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik / melonjak (harga)",
        sentenceWithBlank = "上涨 (________)",
        targetHanzi = "上涨",
        targetPinyin = "shàngzhǎng",
        correctAnswer = "shangzhang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "z", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "上涨"
    ),

    Exercise(
        id = "u177_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿色 出行 已经 成为 现代 城市 的 新 趋势 。",
        targetPinyin = "Lǜsè chūxíng yǐjīng chéngwéi xiàndài chéngshì de xīn qūshì .",
        targetTranslation = "Perjalanan ramah lingkungan telah menjadi tren baru kota modern.",
        correctAnswer = "Perjalanan ramah lingkungan telah menjadi tren baru kota modern.",
        audioToSpeak = "绿色出行已经成为现代城市的新趋势。",
        options = listOf(
            "Perjalanan ramah lingkungan telah menjadi tren baru kota modern.",
            "Harga sayur di pasar minggu ini sedikit naik.",
            "Matahari perlahan terbit dari ufuk timur.",
            "Situasi ekonomi global tahun ini penuh tantangan."
        )
    ),

    Exercise(
        id = "u177_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "最近 原材料 价格 上涨 ， 成本 也 跟着 提高 了 。",
        targetPinyin = "Zuìjìn yuáncáiliào jiàgé shàngzhǎng , chéngběn yě gēnzhe tígāo le .",
        targetTranslation = "Akhir-akhir ini harga bahan baku naik, biaya produksi pun ikut meningkat.",
        correctAnswer = "Akhir-akhir ini harga bahan baku naik, biaya produksi pun ikut meningkat.",
        illustrationRes = 0,
        audioToSpeak = "最近原材料价格上涨，成本也跟着提高了。",
        options = listOf(
            "Akhir-akhir ini harga bahan baku naik, biaya produksi pun ikut meningkat.",
            "Tren belanja daring terus berkembang setiap tahun.",
            "Suhu udara siang ini naik lima derajat.",
            "Kita perlu melihat situasi dengan tenang sebelum memutuskan."
        )
    ),

    Exercise(
        id = "u177_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pola makan sehat adalah tren konsumsi yang sangat jelas saat ini.",
        targetHanzi = "健康 饮食 是 现在 非常 明显 的 消费 趋势 。",
        targetPinyin = "Jiànkāng yǐnshí shì xiànzài fēicháng míngxiǎn de xiāofèi qūshì .",
        wordChips = listOf("健康:Jiànkāng", "饮食:yǐnshí", "是:shì", "现在:xiànzài", "非常:fēicháng", "明显:míngxiǎn", "的:de", "消费:xiāofèi", "趋势:qūshì", "。:."),
        correctAnswer = "健康,饮食,是,现在,非常,明显,的,消费,趋势,。",
        illustrationRes = 0,
        audioToSpeak = "健康饮食是现在非常明显的消费趋势。"
    ),

    Exercise(
        id = "u177_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama hari libur, harga tiket pesawat biasanya akan naik.",
        targetHanzi = "节假日 期间 ， 机票 价格 通常 会 上涨 。",
        targetPinyin = "Jiéjiàrì qījiān , jīpiào jiàgé tōngcháng huì shàngzhǎng .",
        wordChips = listOf("节假日:Jiéjiàrì", "期间:qījiān", "，:,", "机票:jīpiào", "价格:jiàgé", "通常:tōngcháng", "会:huì", "上涨:shàngzhǎng", "。:."),
        correctAnswer = "节假日,期间,，,机票,价格,通常,会,上涨,。",
        audioToSpeak = "节假日期间，机票价格通常会上涨。"
    ),

    Exercise(
        id = "u177_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengikuti tren perkembangan industri baru bisa melangkah lebih jauh.",
        targetHanzi = "顺应 行业 发展 趋势 才 能 走 得 更 远 。",
        targetPinyin = "Shùnyìng hángyè fāzhǎn qūshì cái néng zǒu de gèng yuǎn .",
        wordChips = listOf("顺应:Shùnyìng", "行业:hángyè", "发展:fāzhǎn", "趋势:qūshì", "才:cái", "能:néng", "走:zǒu", "得:de", "更:gèng", "远:yuǎn", "。:."),
        correctAnswer = "顺应,行业,发展,趋势,才,能,走,得,更,远,。",
        audioToSpeak = "顺应行业发展趋势才能走得更远。"
    )
)

val bab177Stage4Part2Exercises = listOf(
    Exercise(
        id = "u177_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升",
        targetPinyin = "shēng",
        targetTranslation = "naik / terbit / liter",
        correctAnswer = "naik / terbit / liter",
        audioToSpeak = "升",
        pictureOptions = listOf(
            PictureOption("u177_s4_p2_opt1_1", "naik / terbit / liter", "", R.drawable.art_eval_trophy, true),
            PictureOption("u177_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u177_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u177_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u177_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形势",
        targetPinyin = "xíngshì",
        targetTranslation = "situasi / kondisi",
        correctAnswer = "situasi / kondisi",
        audioToSpeak = "形势",
        pictureOptions = listOf(
            PictureOption("u177_s4_p2_opt2_1", "situasi / kondisi", "", R.drawable.art_log_question, true),
            PictureOption("u177_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u177_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u177_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u177_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s4_p2_m3_1", "趋势", "qūshì", "tren / kecenderungan"),
            MatchPairItem("u177_s4_p2_m3_2", "上涨", "shàngzhǎng", "naik / melonjak (harga)"),
            MatchPairItem("u177_s4_p2_m3_3", "升", "shēng", "naik / terbit / liter"),
            MatchPairItem("u177_s4_p2_m3_4", "形势", "xíngshì", "situasi / kondisi")
        )
    ),

    Exercise(
        id = "u177_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik / terbit / liter",
        sentenceWithBlank = "升 (________)",
        targetHanzi = "升",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "升"
    ),

    Exercise(
        id = "u177_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situasi / kondisi",
        sentenceWithBlank = "形势 (________)",
        targetHanzi = "形势",
        targetPinyin = "xíngshì",
        correctAnswer = "xingshi",
        keyboardKeys = listOf("x", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "形势"
    ),

    Exercise(
        id = "u177_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 ， 太阳 慢慢 地 从 海面 升 了 起来 。",
        targetPinyin = "Qīngchén , tàiyáng mànmàn de cóng hǎimiàn shēng le qǐlái .",
        targetTranslation = "Pagi-pagi sekali, matahari perlahan terbit dari permukaan laut.",
        correctAnswer = "Pagi-pagi sekali, matahari perlahan terbit dari permukaan laut.",
        audioToSpeak = "清晨，太阳慢慢地从海面升了起来。",
        options = listOf(
            "Pagi-pagi sekali, matahari perlahan terbit dari permukaan laut.",
            "Situasi persaingan di pasar saat ini sangat ketat.",
            "Tren kerja fleksibel disukai banyak anak muda.",
            "Harga sewa rumah di pusat kota terus naik."
        )
    ),

    Exercise(
        id = "u177_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "面对 复杂 的 经济 形势 ， 企业 要 灵活 应对 。",
        targetPinyin = "Miànduì fùzá de jīngjì xíngshì , qǐyè yào línghuó yìngduì .",
        targetTranslation = "Menghadapi situasi ekonomi yang rumit, perusahaan harus menyikapinya secara fleksibel.",
        correctAnswer = "Menghadapi situasi ekonomi yang rumit, perusahaan harus menyikapinya secara fleksibel.",
        illustrationRes = 0,
        audioToSpeak = "面对复杂的经济形势，企业要灵活应对。",
        options = listOf(
            "Menghadapi situasi ekonomi yang rumit, perusahaan harus menyikapinya secara fleksibel.",
            "Ia baru saja naik jabatan menjadi manajer departemen.",
            "Tren penggunaan energi bersih semakin meluas.",
            "Harga emas hari ini kembali naik sedikit."
        )
    ),

    Exercise(
        id = "u177_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mobil ini isi penuh bensin kira-kira butuh lima puluh liter.",
        targetHanzi = "这 辆 车 加满 油 大概 需要 五十 升 。",
        targetPinyin = "Zhè liàng chē jiāmǎn yóu dàgài xūyào wǔshí shēng .",
        wordChips = listOf("这:Zhè", "辆:liàng", "车:chē", "加满:jiāmǎn", "油:yóu", "大概:dàgài", "需要:xūyào", "五十:wǔshí", "升:shēng", "。:."),
        correctAnswer = "这,辆,车,加满,油,大概,需要,五十,升,。",
        illustrationRes = 0,
        audioToSpeak = "这辆车加满油大概需要五十升。"
    ),

    Exercise(
        id = "u177_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dilihat saat ini, situasi pertandingan sangat menguntungkan bagi kita.",
        targetHanzi = "目前 看来 ， 这 场 比赛 的 形势 对 我们 很 有利 。",
        targetPinyin = "Mùqián kànlái , zhè chǎng bǐsài de xíngshì duì wǒmen hěn yǒulì .",
        wordChips = listOf("目前:Mùqián", "看来:kànlái", "，:,", "这:zhè", "场:chǎng", "比赛:bǐsài", "的:de", "形势:xíngshì", "对:duì", "我们:wǒmen", "很:hěn", "有利:yǒulì", "。:."),
        correctAnswer = "目前,看来,，,这,场,比赛,的,形势,对,我们,很,有利,。",
        audioToSpeak = "目前看来，这场比赛的形势对我们很有利。"
    ),

    Exercise(
        id = "u177_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berkat kerja keras, tahun ini ia lancar naik menjadi kepala bagian.",
        targetHanzi = "经过 努力 ， 她 今年 顺利 升 为 部门 主管 。",
        targetPinyin = "Jīngguò nǔlì , tā jīnnián shùnlì shēng wéi bùmén zhǔguǎn .",
        wordChips = listOf("经过:Jīngguò", "努力:nǔlì", "，:,", "她:tā", "今年:jīnnián", "顺利:shùnlì", "升:shēng", "为:wéi", "部门:bùmén", "主管:zhǔguǎn", "。:."),
        correctAnswer = "经过,努力,，,她,今年,顺利,升,为,部门,主管,。",
        audioToSpeak = "经过努力，她今年顺利升为部门主管。"
    )
)
