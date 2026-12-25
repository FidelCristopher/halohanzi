package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 123 (New HSK 5) — Stage 5: 业余, 娱乐, 逐步, 专家
val bab123Stage5Part1Exercises = listOf(
    Exercise(
        id = "u123_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "业余",
        targetPinyin = "yèyú",
        targetTranslation = "waktu luang / amatir",
        correctAnswer = "waktu luang / amatir",
        audioToSpeak = "业余",
        pictureOptions = listOf(
            PictureOption("u123_s5_p1_q1_o_1", "waktu luang / amatir", "", R.drawable.art_digi_camera, true),
            PictureOption("u123_s5_p1_q1_o_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u123_s5_p1_q1_o_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u123_s5_p1_q1_o_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u123_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "娱乐",
        targetPinyin = "yúlè",
        targetTranslation = "hiburan",
        correctAnswer = "hiburan",
        audioToSpeak = "娱乐",
        pictureOptions = listOf(
            PictureOption("u123_s5_p1_q2_o_1", "hiburan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u123_s5_p1_q2_o_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u123_s5_p1_q2_o_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u123_s5_p1_q2_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u123_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s5_p1_q3_1", "业余", "yèyú", "waktu luang / amatir"),
            MatchPairItem("u123_s5_p1_q3_2", "娱乐", "yúlè", "hiburan"),
            MatchPairItem("u123_s5_p1_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u123_s5_p1_q3_4", "放松", "fàngsōng", "rileks")
        )
    ),

    Exercise(
        id = "u123_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu luang / amatir",
        sentenceWithBlank = "业余 (________)",
        targetHanzi = "业余",
        targetPinyin = "yèyú",
        correctAnswer = "yeyu",
        keyboardKeys = listOf("y", "e", "u", "a", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "业余"
    ),

    Exercise(
        id = "u123_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hiburan",
        sentenceWithBlank = "娱乐 (________)",
        targetHanzi = "娱乐",
        targetPinyin = "yúlè",
        correctAnswer = "yule",
        keyboardKeys = listOf("y", "u", "l", "e", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "娱乐"
    ),

    Exercise(
        id = "u123_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "业余 时间 他 喜欢 摄影 和 参加 羽毛球 俱乐部",
        targetPinyin = "Yèyú shíjiān tā xǐhuan shèyǐng hé cānjiā yǔmáoqiú jùlèbù",
        targetTranslation = "Di waktu luang ia gemar fotografi dan mengikuti klub bulu tangkis.",
        options = listOf(
            "Di waktu luang ia gemar fotografi dan mengikuti klub bulu tangkis.",
            "Di ruang kantor ia bertanggung jawab menyusun laporan keuangan bulanan.",
            "Di ruang kelas ia aktif bertanya mengenai tata bahasa baru kepada guru.",
            "Di pasar pagi ia memilih buah-buahan segar untuk seluruh keluarga."
        ),
        correctAnswer = "Di waktu luang ia gemar fotografi dan mengikuti klub bulu tangkis.",
        audioToSpeak = "业余时间他喜欢摄影和参加羽毛球俱乐部。"
    ),

    Exercise(
        id = "u123_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "健康 的 文化 娱乐 活动 能 缓解 工作 带来 的 压力",
        targetPinyin = "Jiànkāng de wénhuà yúlè huódòng néng huǎnjiě gōngzuò dàilái de yālì",
        targetTranslation = "Kegiatan hiburan budaya yang sehat dapat meredakan tekanan akibat pekerjaan.",
        options = listOf(
            "Kegiatan hiburan budaya yang sehat dapat meredakan tekanan akibat pekerjaan.",
            "Pola tidur teratur setiap malam dapat menjaga konsentrasi belajar esok hari.",
            "Peralatan dapur yang tertata rapi dapat mempercepat proses menyiapkan sarapan.",
            "Jaringan transportasi umum yang nyaman dapat mengurangi kemacetan jam sibuk."
        ),
        correctAnswer = "Kegiatan hiburan budaya yang sehat dapat meredakan tekanan akibat pekerjaan.",
        audioToSpeak = "健康的文化娱乐活动能缓解工作带来的压力。"
    ),

    Exercise(
        id = "u123_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听 音乐 和 看 电影 是 他 最 常用 的 娱乐 方式",
        targetPinyin = "Tīng yīnyuè hé kàn diànyǐng shì tā zuì chángyòng de yúlè fāngshì",
        targetTranslation = "Mendengar musik dan menonton film adalah cara hiburan yang paling sering ia pilih.",
        sentenceWithBlank = "Mendengar musik dan menonton film adalah cara ________ yang paling sering ia pilih.",
        options = listOf("hiburan", "bertahap", "keheningan", "warga"),
        correctAnswer = "hiburan",
        audioToSpeak = "听音乐和看电影是他最常用的娱乐方式。"
    ),

    Exercise(
        id = "u123_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun pelukis amatir, karya cat airnya tampak sangat memukau.",
        targetHanzi = "她 虽 是 业余 画家 但 画 得 很 好",
        targetPinyin = "Tā suī shì yèyú huàjiā dàn huà de hěn hǎo",
        wordChips = listOf("她:Tā", "虽:suī", "是:shì", "业余:yèyú", "画家:huàjiā", "但:dàn", "画:huà", "得:de", "很:hěn", "好:hǎo"),
        correctAnswer = "她,虽,是,业余,画家,但,画,得,很,好",
        illustrationRes = 0,
        audioToSpeak = "她虽是业余画家但画得很好。"
    ),

    Exercise(
        id = "u123_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di waktu luang saya rutin berlatih memainkan gitar akustik.",
        targetHanzi = "业余 时间 我 常 练习 弹 吉他",
        targetPinyin = "Yèyú shíjiān wǒ cháng liànxí tán jítā",
        wordChips = listOf("业余:Yèyú", "时间:shíjiān", "我:wǒ", "常:cháng", "练习:liànxí", "弹:tán", "吉他:jítā"),
        correctAnswer = "业余,时间,我,常,练习,弹,吉他",
        audioToSpeak = "业余时间我常练习弹吉他。"
    )
)

val bab123Stage5Part2Exercises = listOf(
    Exercise(
        id = "u123_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逐步",
        targetPinyin = "zhúbù",
        targetTranslation = "secara bertahap",
        correctAnswer = "secara bertahap",
        audioToSpeak = "逐步",
        pictureOptions = listOf(
            PictureOption("u123_s5_p2_q1_o_1", "secara bertahap", "", R.drawable.art_gram_future, true),
            PictureOption("u123_s5_p2_q1_o_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u123_s5_p2_q1_o_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u123_s5_p2_q1_o_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u123_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专家",
        targetPinyin = "zhuānjiā",
        targetTranslation = "pakar / ahli",
        correctAnswer = "pakar / ahli",
        audioToSpeak = "专家",
        pictureOptions = listOf(
            PictureOption("u123_s5_p2_q2_o_1", "pakar / ahli", "", R.drawable.art_person_guru, true),
            PictureOption("u123_s5_p2_q2_o_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u123_s5_p2_q2_o_3", "anak kecil", "", R.drawable.art_child_boy, false),
            PictureOption("u123_s5_p2_q2_o_4", "tetangga", "", R.drawable.art_rel_neighbor, false)
        )
    ),

    Exercise(
        id = "u123_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s5_p2_q3_1", "逐步", "zhúbù", "secara bertahap"),
            MatchPairItem("u123_s5_p2_q3_2", "专家", "zhuānjiā", "pakar / ahli"),
            MatchPairItem("u123_s5_p2_q3_3", "改善", "gǎishàn", "memperbaiki"),
            MatchPairItem("u123_s5_p2_q3_4", "讲座", "jiǎngzuò", "kuliah umum / seminar")
        )
    ),

    Exercise(
        id = "u123_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara bertahap",
        sentenceWithBlank = "逐步 (________)",
        targetHanzi = "逐步",
        targetPinyin = "zhúbù",
        correctAnswer = "zhubu",
        keyboardKeys = listOf("z", "h", "u", "b", "a", "e", "i", "o", "d", "g", "j", "l"),
        audioToSpeak = "逐步"
    ),

    Exercise(
        id = "u123_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pakar / ahli",
        sentenceWithBlank = "专家 (________)",
        targetHanzi = "专家",
        targetPinyin = "zhuānjiā",
        correctAnswer = "zhuanjia",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "j", "i", "e", "o", "b", "d", "g"),
        audioToSpeak = "专家"
    ),

    Exercise(
        id = "u123_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 每天 坚持 练习 她 的 汉语 水平 正在 逐步 提高",
        targetPinyin = "Tōngguò měitiān jiānchí liànxí tā de Hànyǔ shuǐpíng zhèngzài zhúbù tígāo",
        targetTranslation = "Melalui latihan tekun setiap hari, kemampuan bahasa Mandarinnya meningkat secara bertahap.",
        options = listOf(
            "Melalui latihan tekun setiap hari, kemampuan bahasa Mandarinnya meningkat secara bertahap.",
            "Melalui kerja sama erat antar kota, jalur kereta cepat akhirnya selesai dibangun.",
            "Melalui pameran budaya tahunan, kerajinan tradisional makin dikenal wisatawan.",
            "Melalui program penghijauan taman, kualitas udara kota terasa makin sejuk."
        ),
        correctAnswer = "Melalui latihan tekun setiap hari, kemampuan bahasa Mandarinnya meningkat secara bertahap.",
        audioToSpeak = "通过每天坚持练习她的汉语水平正在逐步提高。"
    ),

    Exercise(
        id = "u123_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 邀请 了 一 位 知名 营养 专家 来 举办 健康 讲座",
        targetPinyin = "Xuéxiào yāoqǐng le yí wèi zhīmíng yíngyǎng zhuānjiā lái jǔbàn jiànkāng jiǎngzuò",
        targetTranslation = "Sekolah mengundang seorang pakar gizi ternama untuk mengadakan seminar kesehatan.",
        options = listOf(
            "Sekolah mengundang seorang pakar gizi ternama untuk mengadakan seminar kesehatan.",
            "Perusahaan membuka lowongan magang bagi mahasiswa tingkat akhir bulan depan.",
            "Perpustakaan menyelenggarakan lomba menulis cerita pendek bertema persahabatan.",
            "Komunitas warga mengadakan kegiatan bersih pantai pada pagi hari Minggu."
        ),
        correctAnswer = "Sekolah mengundang seorang pakar gizi ternama untuk mengadakan seminar kesehatan.",
        audioToSpeak = "学校邀请了一位知名营养专家来举办健康讲座。"
    ),

    Exercise(
        id = "u123_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 按照 计划 逐步 实现 了 阶段性 的 学习 目标",
        targetPinyin = "Wǒmen ànzhào jìhuà zhúbù shíxiàn le jiēduànxìng de xuéxí mùbiāo",
        targetTranslation = "Kami mengikuti rencana dan secara bertahap mewujudkan target belajar per tahap.",
        sentenceWithBlank = "Kami mengikuti rencana dan ________ mewujudkan target belajar per tahap.",
        options = listOf("secara bertahap", "dengan diam", "tanpa suara", "secara mendadak"),
        correctAnswer = "secara bertahap",
        audioToSpeak = "我们按照计划逐步实现了阶段性的学习目标。"
    ),

    Exercise(
        id = "u123_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para pakar lingkungan memberikan banyak masukan berharga bagi proyek ini.",
        targetHanzi = "环保 专家 提出 了 许多 建议",
        targetPinyin = "Huánbǎo zhuānjiā tíchū le xǔduō jiànyì",
        wordChips = listOf("环保:Huánbǎo", "专家:zhuānjiā", "提出:tíchū", "了:le", "许多:xǔduō", "建议:jiànyì"),
        correctAnswer = "环保,专家,提出,了,许多,建议",
        illustrationRes = 0,
        audioToSpeak = "环保专家提出了许多建议。"
    ),

    Exercise(
        id = "u123_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Fasilitas rekreasi di lingkungan kami membaik secara bertahap setiap tahun.",
        targetHanzi = "社区 休闲 设施 正在 逐步 完善",
        targetPinyin = "Shèqū xiūxián shèshī zhèngzài zhúbù wánshàn",
        wordChips = listOf("社区:Shèqū", "休闲:xiūxián", "设施:shèshī", "正在:zhèngzài", "逐步:zhúbù", "完善:wánshàn"),
        correctAnswer = "社区,休闲,设施,正在,逐步,完善",
        audioToSpeak = "社区休闲设施正在逐步完善。"
    )
)
