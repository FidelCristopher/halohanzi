package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage1Part1Exercises = listOf(
    Exercise(
        id = "u167_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步行",
        targetPinyin = "bùxíng",
        targetTranslation = "berjalan kaki",
        correctAnswer = "berjalan kaki",
        audioToSpeak = "步行",
        pictureOptions = listOf(
            PictureOption("u167_s1_p1_opt1_1", "berjalan kaki", "", R.drawable.art_sport_running, true),
            PictureOption("u167_s1_p1_opt1_2", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u167_s1_p1_opt1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u167_s1_p1_opt1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u167_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车辆",
        targetPinyin = "chēliàng",
        targetTranslation = "kendaraan",
        correctAnswer = "kendaraan",
        audioToSpeak = "车辆",
        pictureOptions = listOf(
            PictureOption("u167_s1_p1_opt2_1", "kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s1_p1_opt2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u167_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u167_s1_p1_opt2_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u167_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s1_p1_m3_1", "步行", "bùxíng", "berjalan kaki"),
            MatchPairItem("u167_s1_p1_m3_2", "车辆", "chēliàng", "kendaraan"),
            MatchPairItem("u167_s1_p1_m3_3", "车主", "chēzhǔ", "pemilik kendaraan"),
            MatchPairItem("u167_s1_p1_m3_4", "飞行", "fēixíng", "terbang / penerbangan")
        )
    ),

    Exercise(
        id = "u167_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjalan kaki",
        sentenceWithBlank = "步行 (________)",
        targetHanzi = "步行",
        targetPinyin = "bùxíng",
        correctAnswer = "buxing",
        keyboardKeys = listOf("b", "u", "x", "i", "n", "g", "c", "h", "e", "l", "a", "f"),
        audioToSpeak = "步行"
    ),

    Exercise(
        id = "u167_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kendaraan",
        sentenceWithBlank = "车辆 (________)",
        targetHanzi = "车辆",
        targetPinyin = "chēliàng",
        correctAnswer = "cheliang",
        keyboardKeys = listOf("c", "h", "e", "l", "i", "a", "n", "g", "b", "u", "x", "z"),
        audioToSpeak = "车辆"
    ),

    Exercise(
        id = "u167_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 这里 到 地铁站 步行 只要 十 分钟 。",
        targetPinyin = "Cóng zhèlǐ dào dìtiězhàn bùxíng zhǐyào shí fēnzhōng .",
        targetTranslation = "Dari sini ke stasiun kereta bawah tanah hanya butuh sepuluh menit berjalan kaki.",
        correctAnswer = "Dari sini ke stasiun kereta bawah tanah hanya butuh sepuluh menit berjalan kaki.",
        audioToSpeak = "从这里到地铁站步行只要十分钟。",
        options = listOf(
            "Dari sini ke stasiun kereta bawah tanah hanya butuh sepuluh menit berjalan kaki.",
            "Stasiun kereta bawah tanah di kota ini sedang diperbaiki hingga akhir bulan.",
            "Semua kendaraan dilarang berhenti di depan pintu masuk stasiun utama.",
            "Penerbangan menuju kota tujuan memakan waktu sekitar dua jam."
        )
    ),

    Exercise(
        id = "u167_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早 高峰 期间 这 条 路上 的 车辆 非常 多 。",
        targetPinyin = "Zǎo gāofēng qījiān zhè tiáo lùshang de chēliàng fēicháng duō .",
        targetTranslation = "Selama jam sibuk pagi, kendaraan di jalan ini sangat banyak.",
        correctAnswer = "Selama jam sibuk pagi, kendaraan di jalan ini sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "早高峰期间这条路上的车辆非常多。",
        options = listOf(
            "Selama jam sibuk pagi, kendaraan di jalan ini sangat banyak.",
            "Jalan raya menuju bandara baru saja dibuka untuk umum pagi ini.",
            "Pemilik kendaraan wajib memeriksa rem sebelum berangkat jauh.",
            "Banyak warga memilih berjalan kaki agar lebih sehat di pagi hari."
        )
    ),

    Exercise(
        id = "u167_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika jaraknya dekat, saya lebih suka berjalan kaki ke kantor.",
        targetHanzi = "如果 距离 近 ， 我 更 喜欢 步行 去 上班 。",
        targetPinyin = "Rúguǒ jùlí jìn , wǒ gèng xǐhuan bùxíng qù shàngbān .",
        wordChips = listOf("如果:Rúguǒ", "距离:jùlí", "近:jìn", "，:,", "我:wǒ", "更:gèng", "喜欢:xǐhuan", "步行:bùxíng", "去:qù", "上班:shàngbān", "。:."),
        correctAnswer = "如果,距离,近,，,我,更,喜欢,步行,去,上班,。",
        illustrationRes = 0,
        audioToSpeak = "如果距离近，我更喜欢步行去上班。"
    ),

    Exercise(
        id = "u167_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kawasan ini hanya mengizinkan pejalan kaki masuk, semua kendaraan dilarang melintas.",
        targetHanzi = "这里 只 允许 步行 ， 禁止 任何 车辆 通行 。",
        targetPinyin = "Zhèlǐ zhǐ yǔnxǔ bùxíng , jìnzhǐ rènhé chēliàng tōngxíng .",
        wordChips = listOf("这里:Zhèlǐ", "只:zhǐ", "允许:yǔnxǔ", "步行:bùxíng", "，:,", "禁止:jìnzhǐ", "任何:rènhé", "车辆:chēliàng", "通行:tōngxíng", "。:."),
        correctAnswer = "这里,只,允许,步行,，,禁止,任何,车辆,通行,。",
        audioToSpeak = "这里只允许步行，禁止任何车辆通行。"
    ),

    Exercise(
        id = "u167_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Petugas lalu lintas sedang mengatur kendaraan di persimpangan dengan tertib.",
        targetHanzi = "交警 正在 路口 指挥 过往 的 车辆 。",
        targetPinyin = "Jiāojǐng zhèngzài lùkǒu zhǐhuī guòwǎng de chēliàng .",
        wordChips = listOf("交警:Jiāojǐng", "正在:zhèngzài", "路口:lùkǒu", "指挥:zhǐhuī", "过往:guòwǎng", "的:de", "车辆:chēliàng", "。:."),
        correctAnswer = "交警,正在,路口,指挥,过往,的,车辆,。",
        audioToSpeak = "交警正在路口指挥过往的车辆。"
    )
)

val bab167Stage1Part2Exercises = listOf(
    Exercise(
        id = "u167_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车主",
        targetPinyin = "chēzhǔ",
        targetTranslation = "pemilik kendaraan",
        correctAnswer = "pemilik kendaraan",
        audioToSpeak = "车主",
        pictureOptions = listOf(
            PictureOption("u167_s1_p2_opt1_1", "pemilik kendaraan", "", R.drawable.art_trans_taxi, true),
            PictureOption("u167_s1_p2_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u167_s1_p2_opt1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u167_s1_p2_opt1_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u167_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞行",
        targetPinyin = "fēixíng",
        targetTranslation = "terbang / penerbangan",
        correctAnswer = "terbang / penerbangan",
        audioToSpeak = "飞行",
        pictureOptions = listOf(
            PictureOption("u167_s1_p2_opt2_1", "terbang / penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u167_s1_p2_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u167_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u167_s1_p2_opt2_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u167_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s1_p2_m3_1", "车主", "chēzhǔ", "pemilik kendaraan"),
            MatchPairItem("u167_s1_p2_m3_2", "飞行", "fēixíng", "terbang / penerbangan"),
            MatchPairItem("u167_s1_p2_m3_3", "步行", "bùxíng", "berjalan kaki"),
            MatchPairItem("u167_s1_p2_m3_4", "车辆", "chēliàng", "kendaraan")
        )
    ),

    Exercise(
        id = "u167_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemilik kendaraan",
        sentenceWithBlank = "车主 (________)",
        targetHanzi = "车主",
        targetPinyin = "chēzhǔ",
        correctAnswer = "chezhu",
        keyboardKeys = listOf("c", "h", "e", "z", "u", "f", "i", "x", "n", "g", "b", "l"),
        audioToSpeak = "车主"
    ),

    Exercise(
        id = "u167_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbang / penerbangan",
        sentenceWithBlank = "飞行 (________)",
        targetHanzi = "飞行",
        targetPinyin = "fēixíng",
        correctAnswer = "feixing",
        keyboardKeys = listOf("f", "e", "i", "x", "n", "g", "c", "h", "z", "u", "b", "a"),
        audioToSpeak = "飞行"
    ),

    Exercise(
        id = "u167_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 那 位 白色 汽车 的 车主 马上 移 一下 车 。",
        targetPinyin = "Qǐng nà wèi báisè qìchē de chēzhǔ mǎshàng yí yíxià chē .",
        targetTranslation = "Mohon pemilik mobil putih itu segera memindahkan kendaraannya.",
        correctAnswer = "Mohon pemilik mobil putih itu segera memindahkan kendaraannya.",
        audioToSpeak = "请那位白色汽车的车主马上移一下车。",
        options = listOf(
            "Mohon pemilik mobil putih itu segera memindahkan kendaraannya.",
            "Mobil putih itu baru saja dibersihkan di bengkel dekat rumah.",
            "Penumpang pesawat diminta segera menuju pintu keberangkatan.",
            "Perjalanan darat dengan mobil pribadi terasa sangat nyaman."
        )
    ),

    Exercise(
        id = "u167_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 架 飞机 已经 平稳 飞行 了 三 个 小时 。",
        targetPinyin = "Zhè jià fēijī yǐjīng píngwěn fēixíng le sān gè xiǎoshí .",
        targetTranslation = "Pesawat ini sudah terbang dengan stabil selama tiga jam.",
        correctAnswer = "Pesawat ini sudah terbang dengan stabil selama tiga jam.",
        illustrationRes = 0,
        audioToSpeak = "这架飞机已经平稳飞行了三个小时。",
        options = listOf(
            "Pesawat ini sudah terbang dengan stabil selama tiga jam.",
            "Jadwal penerbangan pagi ditunda karena kabut tebal di landasan.",
            "Pemilik mobil listrik semakin banyak di kota besar tahun ini.",
            "Kami memutuskan berjalan kaki menyusuri tepi danau sore ini."
        )
    ),

    Exercise(
        id = "u167_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum berkendara jauh, pemilik kendaraan harus memeriksa kondisi ban.",
        targetHanzi = "出发 前 ， 车主 必须 检查 轮胎 状况 。",
        targetPinyin = "Chūfā qián , chēzhǔ bìxū jiǎnchá lúntāi zhuàngkuàng .",
        wordChips = listOf("出发:Chūfā", "前:qián", "，:,", "车主:chēzhǔ", "必须:bìxū", "检查:jiǎnchá", "轮胎:lúntāi", "状况:zhuàngkuàng", "。:."),
        correctAnswer = "出发,前,，,车主,必须,检查,轮胎,状况,。",
        illustrationRes = 0,
        audioToSpeak = "出发前，车主必须检查轮胎状况。"
    ),

    Exercise(
        id = "u167_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama penerbangan berlangsung, mohon matikan ponsel atau aktifkan mode pesawat.",
        targetHanzi = "飞行 期间 请 将 手机 调 至 飞行 模式 。",
        targetPinyin = "Fēixíng qījiān qǐng jiāng shǒujī tiáo zhì fēixíng móshì .",
        wordChips = listOf("飞行:Fēixíng", "期间:qījiān", "请:qǐng", "将:jiāng", "手机:shǒujī", "调:tiáo", "至:zhì", "飞行:fēixíng", "模式:móshì", "。:."),
        correctAnswer = "飞行,期间,请,将,手机,调,至,飞行,模式,。",
        audioToSpeak = "飞行期间请将手机调至飞行模式。"
    ),

    Exercise(
        id = "u167_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penerbangan internasional jarak jauh ini memerlukan waktu lebih dari sepuluh jam.",
        targetHanzi = "这 次 国际 航班 的 飞行 时间 超过 十 小时 。",
        targetPinyin = "Zhè cì guójì hángbān de fēixíng shíjiān chāoguò shí xiǎoshí .",
        wordChips = listOf("这:Zhè", "次:cì", "国际:guójì", "航班:hángbān", "的:de", "飞行:fēixíng", "时间:shíjiān", "超过:chāoguò", "十:shí", "小时:xiǎoshí", "。:."),
        correctAnswer = "这,次,国际,航班,的,飞行,时间,超过,十,小时,。",
        audioToSpeak = "这次国际航班的飞行时间超过十小时。"
    )
)
