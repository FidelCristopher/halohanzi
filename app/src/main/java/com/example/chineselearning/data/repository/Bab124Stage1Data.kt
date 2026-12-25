package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 124 (New HSK 5) — Stage 1: 充值, 大型, 大于, 当年
val bab124Stage1Part1Exercises = listOf(
    Exercise(
        id = "u124_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充值",
        targetPinyin = "chōngzhí",
        targetTranslation = "isi ulang / top up",
        correctAnswer = "isi ulang / top up",
        audioToSpeak = "充值",
        pictureOptions = listOf(
            PictureOption("u124_s1_p1_q1_o_1", "isi ulang / top up", "", R.drawable.art_yuan_currency, true),
            PictureOption("u124_s1_p1_q1_o_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u124_s1_p1_q1_o_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u124_s1_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u124_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大型",
        targetPinyin = "dàxíng",
        targetTranslation = "skala besar",
        correctAnswer = "skala besar",
        audioToSpeak = "大型",
        pictureOptions = listOf(
            PictureOption("u124_s1_p1_q2_o_1", "skala besar", "", R.drawable.art_shop_mall, true),
            PictureOption("u124_s1_p1_q2_o_2", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u124_s1_p1_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u124_s1_p1_q2_o_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u124_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s1_p1_q3_1", "充值", "chōngzhí", "isi ulang / top up"),
            MatchPairItem("u124_s1_p1_q3_2", "大型", "dàxíng", "skala besar"),
            MatchPairItem("u124_s1_p1_q3_3", "会员卡", "huìyuánkǎ", "kartu anggota"),
            MatchPairItem("u124_s1_p1_q3_4", "晚会", "wǎnhuì", "acara malam")
        )
    ),

    Exercise(
        id = "u124_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "isi ulang / top up",
        sentenceWithBlank = "充值 (________)",
        targetHanzi = "充值",
        targetPinyin = "chōngzhí",
        correctAnswer = "chongzhi",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "z", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "充值"
    ),

    Exercise(
        id = "u124_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "skala besar",
        sentenceWithBlank = "大型 (________)",
        targetHanzi = "大型",
        targetPinyin = "dàxíng",
        correctAnswer = "daxing",
        keyboardKeys = listOf("d", "a", "x", "i", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "大型"
    ),

    Exercise(
        id = "u124_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 用 手机 给 公交卡 充值 几 秒 就 能 到账",
        targetPinyin = "Xiànzài yòng shǒujī gěi gōngjiāokǎ chōngzhí jǐ miǎo jiù néng dàozhàng",
        targetTranslation = "Sekarang mengisi ulang kartu transportasi lewat ponsel langsung masuk dalam beberapa detik.",
        options = listOf(
            "Sekarang mengisi ulang kartu transportasi lewat ponsel langsung masuk dalam beberapa detik.",
            "Sekarang memesan tiket kereta cepat lewat situs resmi hanya butuh satu menit.",
            "Sekarang mencari rute tercepat di kota besar sangat mudah dengan peta digital.",
            "Sekarang membaca koran pagi di ponsel menjadi kebiasaan banyak pekerja muda."
        ),
        correctAnswer = "Sekarang mengisi ulang kartu transportasi lewat ponsel langsung masuk dalam beberapa detik.",
        audioToSpeak = "现在用手机给公交卡充值几秒就能到账。"
    ),

    Exercise(
        id = "u124_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "本 周末 市 体育馆 将 举办 一 场 大型 音乐 晚会",
        targetPinyin = "Běn zhōumò shì tǐyùguǎn jiāng jǔbàn yì chǎng dàxíng yīnyuè wǎnhuì",
        targetTranslation = "Akhir pekan ini gedung olahraga kota akan menggelar konser musik skala besar.",
        options = listOf(
            "Akhir pekan ini gedung olahraga kota akan menggelar konser musik skala besar.",
            "Bulan depan perpustakaan daerah akan membuka ruang baca baru di lantai tiga.",
            "Besok pagi sekolah dasar ini akan mengadakan lomba melukis bertema alam.",
            "Malam ini restoran baru di pusat kota akan menyajikan menu hidangan spesial."
        ),
        correctAnswer = "Akhir pekan ini gedung olahraga kota akan menggelar konser musik skala besar.",
        audioToSpeak = "本周末市体育馆将举办一场大型音乐晚会。"
    ),

    Exercise(
        id = "u124_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "活动 现场 搭建 了 一 座 气派 的 大型 舞台",
        targetPinyin = "Huódòng xiànchǎng dājiàn le yí zuò qìpài de dàxíng wǔtái",
        targetTranslation = "Di lokasi acara didirikan sebuah panggung skala besar yang megah.",
        sentenceWithBlank = "Di lokasi acara didirikan sebuah panggung ________ yang megah.",
        options = listOf("skala besar", "dangkal", "miring", "singkat"),
        correctAnswer = "skala besar",
        audioToSpeak = "活动现场搭建了一座气派的大型舞台。"
    ),

    Exercise(
        id = "u124_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum berangkat, saya mengisi ulang saldo kartu makan kampus dulu.",
        targetHanzi = "我 先 给 校园卡 充值 一百 元",
        targetPinyin = "Wǒ xiān gěi xiàoyuánkǎ chōngzhí yìbǎi yuán",
        wordChips = listOf("我:Wǒ", "先:xiān", "给:gěi", "校园卡:xiàoyuánkǎ", "充值:chōngzhí", "一百:yìbǎi", "元:yuán"),
        correctAnswer = "我,先,给,校园卡,充值,一百,元",
        illustrationRes = 0,
        audioToSpeak = "我先给校园卡充值一百元。"
    ),

    Exercise(
        id = "u124_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran buku skala besar ini menarik ribuan pengunjung setiap hari.",
        targetHanzi = "这场 大型 书展 非常 热闹",
        targetPinyin = "Zhèchǎng dàxíng shūzhǎn fēicháng rènao",
        wordChips = listOf("这场:Zhèchǎng", "大型:dàxíng", "书展:shūzhǎn", "非常:fēicháng", "热闹:rènao"),
        correctAnswer = "这场,大型,书展,非常,热闹",
        audioToSpeak = "这场大型书展非常热闹。"
    )
)

val bab124Stage1Part2Exercises = listOf(
    Exercise(
        id = "u124_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大于",
        targetPinyin = "dàyú",
        targetTranslation = "lebih besar dari",
        correctAnswer = "lebih besar dari",
        audioToSpeak = "大于",
        pictureOptions = listOf(
            PictureOption("u124_s1_p2_q1_o_1", "lebih besar dari", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u124_s1_p2_q1_o_2", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u124_s1_p2_q1_o_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u124_s1_p2_q1_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u124_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当年",
        targetPinyin = "dāngnián",
        targetTranslation = "tahun itu / masa lalu",
        correctAnswer = "tahun itu / masa lalu",
        audioToSpeak = "当年",
        pictureOptions = listOf(
            PictureOption("u124_s1_p2_q2_o_1", "tahun itu / masa lalu", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u124_s1_p2_q2_o_2", "anak kecil", "", R.drawable.art_child_boy, false),
            PictureOption("u124_s1_p2_q2_o_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u124_s1_p2_q2_o_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u124_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s1_p2_q3_1", "大于", "dàyú", "lebih besar dari"),
            MatchPairItem("u124_s1_p2_q3_2", "当年", "dāngnián", "tahun itu / dulu"),
            MatchPairItem("u124_s1_p2_q3_3", "收获", "shōuhuò", "hasil / perolehan"),
            MatchPairItem("u124_s1_p2_q3_4", "往事", "wǎngshì", "kenangan lampau")
        )
    ),

    Exercise(
        id = "u124_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebih besar dari",
        sentenceWithBlank = "大于 (________)",
        targetHanzi = "大于",
        targetPinyin = "dàyú",
        correctAnswer = "dayu",
        keyboardKeys = listOf("d", "a", "y", "u", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "大于"
    ),

    Exercise(
        id = "u124_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun itu / masa lalu",
        sentenceWithBlank = "当年 (________)",
        targetHanzi = "当年",
        targetPinyin = "dāngnián",
        correctAnswer = "dangnian",
        keyboardKeys = listOf("d", "a", "n", "g", "i", "e", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "当年"
    ),

    Exercise(
        id = "u124_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 公益 活动 的 实际 报名 人数 远远 大于 预期",
        targetPinyin = "Zhè cì gōngyì huódòng de shíjì bàomíng rénshù yuǎnyuǎn dàyú yùqī",
        targetTranslation = "Jumlah pendaftar nyata kegiatan sosial kali ini jauh lebih besar dari perkiraan.",
        options = listOf(
            "Jumlah pendaftar nyata kegiatan sosial kali ini jauh lebih besar dari perkiraan.",
            "Durasi penerbangan langsung ke ibu kota kali ini jauh lebih singkat dari biasanya.",
            "Kualitas hasil panen buah jeruk tahun ini jauh lebih manis dari tahun lalu.",
            "Suasana perayaan tahun baru di alun-alun jauh lebih meriah dari sebelumnya."
        ),
        correctAnswer = "Jumlah pendaftar nyata kegiatan sosial kali ini jauh lebih besar dari perkiraan.",
        audioToSpeak = "这次公益活动的实际报名人数远远大于预期。"
    ),

    Exercise(
        id = "u124_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 同学 聚会 时 大家 兴致勃勃 地 聊起 当年 的 趣事",
        targetPinyin = "Lǎo tóngxué jùhuì shí dàjiā xìngzhìbóbó de liáoqǐ dāngnián de qùshì",
        targetTranslation = "Saat reuni teman lama, semua bersemangat mengenang kisah seru masa lalu.",
        options = listOf(
            "Saat reuni teman lama, semua bersemangat mengenang kisah seru masa lalu.",
            "Saat rapat kerja bulanan, seluruh divisi memaparkan capaian proyek masing-masing.",
            "Saat jamuan makan malam, tuan rumah mempersilakan para tamu mencicipi hidangan.",
            "Saat berjalan di taman bunga, wisatawan berfoto bersama di depan air mancur."
        ),
        correctAnswer = "Saat reuni teman lama, semua bersemangat mengenang kisah seru masa lalu.",
        audioToSpeak = "老同学聚会时大家兴致勃勃地聊起当年的趣事。"
    ),

    Exercise(
        id = "u124_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经历 过 风雨 后 这 份 友谊 的 意义 远 大于 一切",
        targetPinyin = "Jīnglì guo fēngyǔ hòu zhè fèn yǒuyì de yìyì yuǎn dàyú yíqiè",
        targetTranslation = "Setelah melewati suka duka, makna persahabatan ini jauh lebih besar dari segalanya.",
        sentenceWithBlank = "Setelah melewati suka duka, makna persahabatan ini jauh ________ segalanya.",
        options = listOf("lebih besar dari", "lebih dangkal dari", "miring ke arah", "berpamitan dengan"),
        correctAnswer = "lebih besar dari",
        audioToSpeak = "经历过风雨后这份友谊的意义远大于一切。"
    ),

    Exercise(
        id = "u124_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pohon kecil yang kami tanam tahun itu kini sudah tumbuh tinggi.",
        targetHanzi = "当年 种 的 小树 已经 长大 了",
        targetPinyin = "Dāngnián zhòng de xiǎoshù yǐjīng zhǎngdà le",
        wordChips = listOf("当年:Dāngnián", "种:zhòng", "的:de", "小树:xiǎoshù", "已经:yǐjīng", "长大:zhǎngdà", "了:le"),
        correctAnswer = "当年,种,的,小树,已经,长大,了",
        illustrationRes = 0,
        audioToSpeak = "当年种的小树已经长大了。"
    ),

    Exercise(
        id = "u124_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manfaat membaca setiap hari jauh lebih besar dari yang kita bayangkan.",
        targetHanzi = "阅读 的 收获 远远 大于 想象",
        targetPinyin = "Yuèdú de shōuhuò yuǎnyuǎn dàyú xiǎngxiàng",
        wordChips = listOf("阅读:Yuèdú", "的:de", "收获:shōuhuò", "远远:yuǎnyuǎn", "大于:dàyú", "想象:xiǎngxiàng"),
        correctAnswer = "阅读,的,收获,远远,大于,想象",
        audioToSpeak = "阅读的收获远远大于想象。"
    )
)
