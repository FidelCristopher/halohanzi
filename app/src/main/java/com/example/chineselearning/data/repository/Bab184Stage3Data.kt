package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage3Part1Exercises = listOf(
    Exercise(
        id = "u184_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价值",
        targetPinyin = "jiàzhí",
        targetTranslation = "nilai / manfaat",
        correctAnswer = "nilai / manfaat",
        audioToSpeak = "价值",
        pictureOptions = listOf(
            PictureOption("u184_s3_p1_opt1_1", "nilai / manfaat", "", R.drawable.art_etq_gift, true),
            PictureOption("u184_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u184_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角度",
        targetPinyin = "jiǎodù",
        targetTranslation = "sudut pandang / sudut",
        correctAnswer = "sudut pandang / sudut",
        audioToSpeak = "角度",
        pictureOptions = listOf(
            PictureOption("u184_s3_p1_opt2_1", "sudut pandang / sudut", "", R.drawable.art_digi_camera, true),
            PictureOption("u184_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u184_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u184_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u184_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s3_p1_m3_1", "价值", "jiàzhí", "nilai / manfaat"),
            MatchPairItem("u184_s3_p1_m3_2", "角度", "jiǎodù", "sudut pandang / sudut"),
            MatchPairItem("u184_s3_p1_m3_3", "批", "pī", "memeriksa / mengkritik"),
            MatchPairItem("u184_s3_p1_m3_4", "批准", "pīzhǔn", "menyetujui / mengizinkan")
        )
    ),

    Exercise(
        id = "u184_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nilai / manfaat",
        sentenceWithBlank = "价值 (________)",
        targetHanzi = "价值",
        targetPinyin = "jiàzhí",
        correctAnswer = "jiazhi",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "价值"
    ),

    Exercise(
        id = "u184_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudut pandang / sudut",
        sentenceWithBlank = "角度 (________)",
        targetHanzi = "角度",
        targetPinyin = "jiǎodù",
        correctAnswer = "jiaodu",
        keyboardKeys = listOf("j", "i", "a", "o", "d", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "角度"
    ),

    Exercise(
        id = "u184_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 珍贵 的 古籍 具有 很 高 的 历史 价值 。",
        targetPinyin = "Zhè běn zhēnguì de gǔjí jùyǒu hěn gāo de lìshǐ jiàzhí .",
        targetTranslation = "Buku kuno berharga ini memiliki nilai sejarah yang sangat tinggi.",
        correctAnswer = "Buku kuno berharga ini memiliki nilai sejarah yang sangat tinggi.",
        audioToSpeak = "这本珍贵的古籍具有很高的历史价值。",
        options = listOf(
            "Buku kuno berharga ini memiliki nilai sejarah yang sangat tinggi.",
            "Cobalah melihat masalah ini dari sudut pandang pelanggan.",
            "Guru sedang memeriksa tugas karangan siswa di kantor.",
            "Permohonan cuti saya sudah disetujui oleh manajer."
        )
    ),

    Exercise(
        id = "u184_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "从 这 个 角度 拍照 ， 夕阳 看 起来 格外 迷人 。",
        targetPinyin = "Cóng zhè ge jiǎodù pāizhào , xīyáng kàn qǐlái géwài mírén .",
        targetTranslation = "Memotret dari sudut ini, matahari terbenam terlihat luar biasa menawan.",
        correctAnswer = "Memotret dari sudut ini, matahari terbenam terlihat luar biasa menawan.",
        illustrationRes = 0,
        audioToSpeak = "从这个角度拍照，夕阳看起来格外迷人。",
        options = listOf(
            "Memotret dari sudut ini, matahari terbenam terlihat luar biasa menawan.",
            "Pengalaman sukarelawan ini memberi nilai hidup yang tak ternilai.",
            "Ia sedang memeriksa pengajuan anggaran proyek.",
            "Rencana pembangunan taman kota sudah resmi disetujui."
        )
    ),

    Exercise(
        id = "u184_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persahabatan sejati tidak bisa diukur nilainya dengan uang.",
        targetHanzi = "真正 的 友谊 无法 用 金钱 来 衡量 价值 。",
        targetPinyin = "Zhēnzhèng de yǒuyì wúfǎ yòng jīnqián lái héngliáng jiàzhí .",
        wordChips = listOf("真正:Zhēnzhèng", "的:de", "友谊:yǒuyì", "无法:wúfǎ", "用:yòng", "金钱:jīnqián", "来:lái", "衡量:héngliáng", "价值:jiàzhí", "。:."),
        correctAnswer = "真正,的,友谊,无法,用,金钱,来,衡量,价值,。",
        illustrationRes = 0,
        audioToSpeak = "真正的友谊无法用金钱来衡量价值。"
    ),

    Exercise(
        id = "u184_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memikirkan masalah dari sudut pandang lain, hati akan jauh lebih lega.",
        targetHanzi = "换 一 个 角度 想 问题 ， 心情 会 轻松 很多 。",
        targetPinyin = "Huàn yí ge jiǎodù xiǎng wèntí , xīnqíng huì qīngsōng hěnduō .",
        wordChips = listOf("换:Huàn", "一:yí", "个:ge", "角度:jiǎodù", "想:xiǎng", "问题:wèntí", "，:,", "心情:xīnqíng", "会:huì", "轻松:qīngsōng", "很多:hěnduō", "。:."),
        correctAnswer = "换,一,个,角度,想,问题,，,心情,会,轻松,很多,。",
        audioToSpeak = "换一个角度想问题，心情会轻松很多。"
    ),

    Exercise(
        id = "u184_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan survei ini memiliki nilai referensi yang tinggi bagi kami.",
        targetHanzi = "这 份 调研 报告 对 我们 很 有 参考 价值 。",
        targetPinyin = "Zhè fèn diàoyán bàogào duì wǒmen hěn yǒu cānkǎo jiàzhí .",
        wordChips = listOf("这:Zhè", "份:fèn", "调研:diàoyán", "报告:bàogào", "对:duì", "我们:wǒmen", "很:hěn", "有:yǒu", "参考:cānkǎo", "价值:jiàzhí", "。:."),
        correctAnswer = "这,份,调研,报告,对,我们,很,有,参考,价值,。",
        audioToSpeak = "这份调研报告对我们很有参考价值。"
    )
)

val bab184Stage3Part2Exercises = listOf(
    Exercise(
        id = "u184_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批",
        targetPinyin = "pī",
        targetTranslation = "memeriksa / mengkritik",
        correctAnswer = "memeriksa / mengkritik",
        audioToSpeak = "批",
        pictureOptions = listOf(
            PictureOption("u184_s3_p2_opt1_1", "memeriksa / mengkritik", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u184_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u184_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u184_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批准",
        targetPinyin = "pīzhǔn",
        targetTranslation = "menyetujui / mengizinkan",
        correctAnswer = "menyetujui / mengizinkan",
        audioToSpeak = "批准",
        pictureOptions = listOf(
            PictureOption("u184_s3_p2_opt2_1", "menyetujui / mengizinkan", "", R.drawable.art_etq_bow, true),
            PictureOption("u184_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u184_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u184_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s3_p2_m3_1", "价值", "jiàzhí", "nilai / manfaat"),
            MatchPairItem("u184_s3_p2_m3_2", "角度", "jiǎodù", "sudut pandang / sudut"),
            MatchPairItem("u184_s3_p2_m3_3", "批", "pī", "memeriksa / mengkritik"),
            MatchPairItem("u184_s3_p2_m3_4", "批准", "pīzhǔn", "menyetujui / mengizinkan")
        )
    ),

    Exercise(
        id = "u184_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa / mengkritik",
        sentenceWithBlank = "批 (________)",
        targetHanzi = "批",
        targetPinyin = "pī",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "批"
    ),

    Exercise(
        id = "u184_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetujui / mengizinkan",
        sentenceWithBlank = "批准 (________)",
        targetHanzi = "批准",
        targetPinyin = "pīzhǔn",
        correctAnswer = "pizhun",
        keyboardKeys = listOf("p", "i", "z", "h", "u", "n", "a", "e", "o", "g", "s", "t"),
        audioToSpeak = "批准"
    ),

    Exercise(
        id = "u184_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 昨晚 批改 完 了 全班 的 期末 试卷 。",
        targetPinyin = "Lǎoshī zuówǎn pīgǎi wán le quánbān de qīmò shìjuàn .",
        targetTranslation = "Guru semalam selesai memeriksa lembar ujian akhir seluruh kelas.",
        correctAnswer = "Guru semalam selesai memeriksa lembar ujian akhir seluruh kelas.",
        audioToSpeak = "老师昨晚批改完了全班的期末试卷。",
        options = listOf(
            "Guru semalam selesai memeriksa lembar ujian akhir seluruh kelas.",
            "Usulan kegiatan komunitas kami baru saja disetujui.",
            "Karya seni ini memiliki nilai budaya yang mendalam.",
            "Foto gedung itu tampak megah dari sudut bawah."
        )
    ),

    Exercise(
        id = "u184_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 的 请假 申请 已经 得到 部门 经理 批准 了 。",
        targetPinyin = "Wǒ de qǐngjià shēnqǐng yǐjīng dédào bùmén jīnglǐ pīzhǔn le .",
        targetTranslation = "Permohonan cuti saya sudah disetujui oleh manajer departemen.",
        correctAnswer = "Permohonan cuti saya sudah disetujui oleh manajer departemen.",
        illustrationRes = 0,
        audioToSpeak = "我的请假申请已经得到部门经理批准了。",
        options = listOf(
            "Permohonan cuti saya sudah disetujui oleh manajer departemen.",
            "Atasan sedang memeriksa dokumen pengajuan dari cabang.",
            "Waktu adalah hal yang paling bernilai dalam hidup.",
            "Kita perlu menganalisis isu ini dari berbagai sudut pandang."
        )
    ),

    Exercise(
        id = "u184_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pimpinan sudah menyetujui dan menandatangani pengajuan pembelian ini.",
        targetHanzi = "领导 已经 批 了 这 份 采购 申请 。",
        targetPinyin = "Lǐngdǎo yǐjīng pī le zhè fèn cǎigòu shēnqǐng .",
        wordChips = listOf("领导:Lǐngdǎo", "已经:yǐjīng", "批:pī", "了:le", "这:zhè", "份:fèn", "采购:cǎigòu", "申请:shēnqǐng", "。:."),
        correctAnswer = "领导,已经,批,了,这,份,采购,申请,。",
        illustrationRes = 0,
        audioToSpeak = "领导已经批了这份采购申请。"
    ),

    Exercise(
        id = "u184_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana baru harus disetujui komite dulu baru bisa dilaksanakan.",
        targetHanzi = "新 方案 必须 经过 委员会 批准 才 能 实施 。",
        targetPinyin = "Xīn fāng'àn bìxū jīngguò wěiyuánhuì pīzhǔn cái néng shíshī .",
        wordChips = listOf("新:Xīn", "方案:fāng'àn", "必须:bìxū", "经过:jīngguò", "委员会:wěiyuánhuì", "批准:pīzhǔn", "才:cái", "能:néng", "实施:shíshī", "。:."),
        correctAnswer = "新,方案,必须,经过,委员会,批准,才,能,实施,。",
        audioToSpeak = "新方案必须经过委员会批准才能实施。"
    ),

    Exercise(
        id = "u184_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau permohonan disetujui, minggu depan kita langsung mulai bekerja.",
        targetHanzi = "如果 申请 获得 批准 ， 我们 下周 就 动工 。",
        targetPinyin = "Rúguǒ shēnqǐng huòdé pīzhǔn , wǒmen xiàzhōu jiù dònggōng .",
        wordChips = listOf("如果:Rúguǒ", "申请:shēnqǐng", "获得:huòdé", "批准:pīzhǔn", "，:,", "我们:wǒmen", "下周:xiàzhōu", "就:jiù", "动工:dònggōng", "。:."),
        correctAnswer = "如果,申请,获得,批准,，,我们,下周,就,动工,。",
        audioToSpeak = "如果申请获得批准，我们下周就动工。"
    )
)
