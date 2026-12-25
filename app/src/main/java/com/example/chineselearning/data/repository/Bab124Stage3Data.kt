package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 124 (New HSK 5) — Stage 3: 立刻, 年初, 浅, 如今
val bab124Stage3Part1Exercises = listOf(
    Exercise(
        id = "u124_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立刻",
        targetPinyin = "lìkè",
        targetTranslation = "segera / langsung",
        correctAnswer = "segera / langsung",
        audioToSpeak = "立刻",
        pictureOptions = listOf(
            PictureOption("u124_s3_p1_q1_o_1", "segera / langsung", "", R.drawable.art_sport_running, true),
            PictureOption("u124_s3_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u124_s3_p1_q1_o_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u124_s3_p1_q1_o_4", "minum", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u124_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年初",
        targetPinyin = "niánchū",
        targetTranslation = "awal tahun",
        correctAnswer = "awal tahun",
        audioToSpeak = "年初",
        pictureOptions = listOf(
            PictureOption("u124_s3_p1_q2_o_1", "awal tahun", "", R.drawable.art_cal_today, true),
            PictureOption("u124_s3_p1_q2_o_2", "kalender pekan", "", R.drawable.art_cal_week_cycle, false),
            PictureOption("u124_s3_p1_q2_o_3", "matahari pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u124_s3_p1_q2_o_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u124_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s3_p1_q3_1", "立刻", "lìkè", "segera / langsung"),
            MatchPairItem("u124_s3_p1_q3_2", "年初", "niánchū", "awal tahun"),
            MatchPairItem("u124_s3_p1_q3_3", "行动", "xíngdòng", "bertindak"),
            MatchPairItem("u124_s3_p1_q3_4", "目标", "mùbiāo", "target / tujuan")
        )
    ),

    Exercise(
        id = "u124_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segera / langsung",
        sentenceWithBlank = "立刻 (________)",
        targetHanzi = "立刻",
        targetPinyin = "lìkè",
        correctAnswer = "like",
        keyboardKeys = listOf("l", "i", "k", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "立刻"
    ),

    Exercise(
        id = "u124_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "awal tahun",
        sentenceWithBlank = "年初 (________)",
        targetHanzi = "年初",
        targetPinyin = "niánchū",
        correctAnswer = "nianchu",
        keyboardKeys = listOf("n", "i", "a", "c", "h", "u", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "年初"
    ),

    Exercise(
        id = "u124_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "接到 朋友 的 邀请 电话 后 我 立刻 出发 赶往 餐厅",
        targetPinyin = "Jiēdào péngyou de yāoqǐng diànhuà hòu wǒ lìkè chūfā gǎnwǎng cāntīng",
        targetTranslation = "Setelah menerima telepon undangan teman, saya langsung berangkat menuju restoran.",
        options = listOf(
            "Setelah menerima telepon undangan teman, saya langsung berangkat menuju restoran.",
            "Setelah menyelesaikan pekerjaan rumah, saya merapikan buku di atas meja belajar.",
            "Setelah pulang dari pasar pagi, ibu langsung mencuci sayuran di dapur.",
            "Setelah turun dari kereta cepat, kami mencari papan petunjuk arah keluar."
        ),
        correctAnswer = "Setelah menerima telepon undangan teman, saya langsung berangkat menuju restoran.",
        audioToSpeak = "接到朋友的邀请电话后我立刻出发赶往餐厅。"
    ),

    Exercise(
        id = "u124_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 年初 定 下 的 阅读 计划 我 已经 顺利 完成 了",
        targetPinyin = "Jīnnián niánchū dìng xià de yuèdú jìhuà wǒ yǐjīng shùnlì wánchéng le",
        targetTranslation = "Rencana membaca yang ditetapkan pada awal tahun ini sudah berhasil saya tuntaskan.",
        options = listOf(
            "Rencana membaca yang ditetapkan pada awal tahun ini sudah berhasil saya tuntaskan.",
            "Proyek pembangunan jembatan baru yang direncanakan pemerintah mulai dikerjakan.",
            "Pelatihan bahasa asing yang diadakan kampus diikuti ratusan peserta baru.",
            "Koleksi pakaian musim gugur yang dirancang desainer muda mulai dipamerkan."
        ),
        correctAnswer = "Rencana membaca yang ditetapkan pada awal tahun ini sudah berhasil saya tuntaskan.",
        audioToSpeak = "今年年初定下的阅读计划我已经顺利完成了。"
    ),

    Exercise(
        id = "u124_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听到 门铃 响 小狗 立刻 欢快 地 跑 到 门口",
        targetPinyin = "Tīngdào ménlíng xiǎng xiǎogǒu lìkè huānkuài de pǎo dào ménkǒu",
        targetTranslation = "Mendengar bel pintu berbunyi, anak anjing langsung berlari riang ke depan pintu.",
        sentenceWithBlank = "Mendengar bel pintu berbunyi, anak anjing ________ berlari riang ke depan pintu.",
        options = listOf("langsung", "dangkal", "miring", "terlambat"),
        correctAnswer = "langsung",
        audioToSpeak = "听到门铃响小狗立刻欢快地跑到门口。"
    ),

    Exercise(
        id = "u124_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap awal tahun perusahaan mengadakan rapat penyusunan rencana kerja.",
        targetHanzi = "每年 年初 我们 都 制定 新 计划",
        targetPinyin = "Měinián niánchū wǒmen dōu zhìdìng xīn jìhuà",
        wordChips = listOf("每年:Měinián", "年初:niánchū", "我们:wǒmen", "都:dōu", "制定:zhìdìng", "新:xīn", "计划:jìhuà"),
        correctAnswer = "每年,年初,我们,都,制定,新,计划",
        illustrationRes = 0,
        audioToSpeak = "每年年初我们都制定新计划。"
    ),

    Exercise(
        id = "u124_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu melihat pesan darimu, saya segera membalasnya.",
        targetHanzi = "看到 消息 我 立刻 回复 了 你",
        targetPinyin = "Kàndào xiāoxi wǒ lìkè huífù le nǐ",
        wordChips = listOf("看到:Kàndào", "消息:xiāoxi", "我:wǒ", "立刻:lìkè", "回复:huífù", "了:le", "你:nǐ"),
        correctAnswer = "看到,消息,我,立刻,回复,了,你",
        audioToSpeak = "看到消息我立刻回复了你。"
    )
)

val bab124Stage3Part2Exercises = listOf(
    Exercise(
        id = "u124_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浅",
        targetPinyin = "qiǎn",
        targetTranslation = "dangkal / warna muda",
        correctAnswer = "dangkal / warna muda",
        audioToSpeak = "浅",
        pictureOptions = listOf(
            PictureOption("u124_s3_p2_q1_o_1", "dangkal / warna muda", "", R.drawable.art_food_water, true),
            PictureOption("u124_s3_p2_q1_o_2", "kopi / teh", "", R.drawable.art_food_tea, false),
            PictureOption("u124_s3_p2_q1_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u124_s3_p2_q1_o_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u124_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如今",
        targetPinyin = "rújīn",
        targetTranslation = "kini / saat ini",
        correctAnswer = "kini / saat ini",
        audioToSpeak = "如今",
        pictureOptions = listOf(
            PictureOption("u124_s3_p2_q2_o_1", "kini / saat ini", "", R.drawable.art_digi_internet, true),
            PictureOption("u124_s3_p2_q2_o_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u124_s3_p2_q2_o_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u124_s3_p2_q2_o_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u124_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s3_p2_q3_1", "浅", "qiǎn", "dangkal / muda"),
            MatchPairItem("u124_s3_p2_q3_2", "如今", "rújīn", "kini / saat ini"),
            MatchPairItem("u124_s3_p2_q3_3", "浅蓝", "qiǎnlán", "biru muda"),
            MatchPairItem("u124_s3_p2_q3_4", "便捷", "biànjié", "praktis & cepat")
        )
    ),

    Exercise(
        id = "u124_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dangkal / warna muda",
        sentenceWithBlank = "浅 (________)",
        targetHanzi = "浅",
        targetPinyin = "qiǎn",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "浅"
    ),

    Exercise(
        id = "u124_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kini / saat ini",
        sentenceWithBlank = "如今 (________)",
        targetHanzi = "如今",
        targetPinyin = "rújīn",
        correctAnswer = "rujin",
        keyboardKeys = listOf("r", "u", "j", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "如今"
    ),

    Exercise(
        id = "u124_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 小溪 的 水 很 浅 清澈 得 能 看见 鹅卵石",
        targetPinyin = "Zhè tiáo xiǎoxī de shuǐ hěn qiǎn qīngchè de néng kànjiàn éluǎnshí",
        targetTranslation = "Air sungai kecil ini sangat dangkal, begitu jernih hingga batu kerikilnya terlihat.",
        options = listOf(
            "Air sungai kecil ini sangat dangkal, begitu jernih hingga batu kerikilnya terlihat.",
            "Angin pegunungan ini sangat sejuk, begitu nyaman untuk berjalan santai sore hari.",
            "Aroma bunga melati ini sangat harum, tercium hingga ke seluruh halaman rumah.",
            "Suasana desa kecil ini sangat tenang, cocok untuk beristirahat di akhir pekan."
        ),
        correctAnswer = "Air sungai kecil ini sangat dangkal, begitu jernih hingga batu kerikilnya terlihat.",
        audioToSpeak = "这条小溪的水很浅清澈得能看见鹅卵石。"
    ),

    Exercise(
        id = "u124_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如今 移动 支付 普及 出门 购物 变得 十分 便捷",
        targetPinyin = "Rújīn yídòng zhīfù pǔjí chūmén gòuwù biànde shífēn biànjié",
        targetTranslation = "Kini pembayaran seluler meluas, berbelanja di luar menjadi sangat praktis.",
        options = listOf(
            "Kini pembayaran seluler meluas, berbelanja di luar menjadi sangat praktis.",
            "Dulu surat kertas dikirim lewat pos dan butuh berhari-hari untuk sampai.",
            "Besok pagi seluruh anggota tim akan berkumpul membahas jadwal pameran.",
            "Kemarin malam kami menonton pertunjukan kembang api di tepi sungai."
        ),
        correctAnswer = "Kini pembayaran seluler meluas, berbelanja di luar menjadi sangat praktis.",
        audioToSpeak = "如今移动支付普及出门购物变得十分便捷。"
    ),

    Exercise(
        id = "u124_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "夏天 穿 浅 颜色 的 衣服 会 觉得 更 凉爽",
        targetPinyin = "Xiàtiān chuān qiǎn yánsè de yīfu huì juéde gèng liángshuǎng",
        targetTranslation = "Di musim panas mengenakan pakaian berwarna muda akan terasa lebih sejuk.",
        sentenceWithBlank = "Di musim panas mengenakan pakaian berwarna ________ akan terasa lebih sejuk.",
        options = listOf("muda", "miring", "besar", "berat"),
        correctAnswer = "muda",
        audioToSpeak = "夏天穿浅颜色的衣服会觉得更凉爽。"
    ),

    Exercise(
        id = "u124_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kini semakin banyak anak muda gemar belajar kaligrafi tradisional.",
        targetHanzi = "如今 很多 年轻人 喜爱 传统 文化",
        targetPinyin = "Rújīn hěnduō niánqīngrén xǐ'ài chuántǒng wénhuà",
        wordChips = listOf("如今:Rújīn", "很多:hěnduō", "年轻人:niánqīngrén", "喜爱:xǐ'ài", "传统:chuántǒng", "文化:wénhuà"),
        correctAnswer = "如今,很多,年轻人,喜爱,传统,文化",
        illustrationRes = 0,
        audioToSpeak = "如今很多年轻人喜爱传统文化。"
    ),

    Exercise(
        id = "u124_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kolam renang bagian ini cukup dangkal sehingga aman bagi anak-anak.",
        targetHanzi = "这 边 泳池 水 浅 很 安全",
        targetPinyin = "Zhè biān yǒngchí shuǐ qiǎn hěn ānquán",
        wordChips = listOf("这:Zhè", "边:biān", "泳池:yǒngchí", "水:shuǐ", "浅:qiǎn", "很:hěn", "安全:ānquán"),
        correctAnswer = "这,边,泳池,水,浅,很,安全",
        audioToSpeak = "这边泳池水浅很安全。"
    )
)
