package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab43Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (邮箱 -> surel inbox)
    Exercise(
        id = "u43_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮箱",
        targetPinyin = "yóuxiāng",
        targetTranslation = "inbox surel",
        correctAnswer = "inbox surel",
        audioToSpeak = "邮箱",
        pictureOptions = listOf(
            PictureOption("u43_s3_p1_opt1", "inbox surel", "", R.drawable.ic_work_office_building, true),
            PictureOption("u43_s3_p1_opt2", "komputer", "", R.drawable.ic_work_computer, false),
            PictureOption("u43_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tuliskan alamat surelmu di formulir.)
    Exercise(
        id = "u43_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tuliskan alamat surel pribadi di formulir.",
        targetHanzi = "请 在 表格 上 写 个人 邮箱 。",
        targetPinyin = "Qǐng zài biǎogé shang xiě gèrén yóuxiāng .",
        wordChips = listOf("请:qǐng", "在:zài", "表格:biǎogé", "上:shang", "写:xiě", "个人:gèrén", "邮箱:yóuxiāng", "。:."),
        correctAnswer = "请,在,表格,上,写,个人,邮箱,。",
        audioToSpeak = "请在表格上写个人邮箱。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Inbox & Menyalakan Gawai)
    Exercise(
        id = "u43_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p1_m1", "邮箱", "yóuxiāng", "inbox surel"),
            MatchPairItem("u43_s3_p1_m2", "开机", "kāijī", "menyalakan gawai"),
            MatchPairItem("u43_s3_p1_m3", "表格", "biǎogé", "formulir tabel"),
            MatchPairItem("u43_s3_p1_m4", "按钮", "ànniǔ", "tombol")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (inbox surel -> yóuxiāng)
    Exercise(
        id = "u43_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "inbox surel",
        sentenceWithBlank = "邮箱 (________)",
        targetHanzi = "邮箱",
        targetPinyin = "yóuxiāng",
        correctAnswer = "youxiang",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "n", "g", "e", "b", "d", "h"),
        audioToSpeak = "邮箱"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tekan tombol tiga detik untuk menyalakan perangkat.",
        targetHanzi = "按 住 电源 键 三 秒钟 即可 开机 。",
        targetPinyin = "Àn zhù diànyuán jiàn sān miǎozhōng jíkě kāijī .",
        wordChips = listOf("按:àn", "住:zhù", "电源:diànyuán", "键:jiàn", "三:sān", "秒钟:miǎozhōng", "即可:jíkě", "开机:kāijī", "。:."),
        correctAnswer = "按,住,电源,键,三,秒钟,即可,开机,。",
        illustrationRes = 0,
        audioToSpeak = "按住右侧这个电源键三秒钟即可顺利开机。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 电子 邮箱 空间 已经 满 了 。",
        targetPinyin = "Wǒ de diànzǐ yóuxiāng kōngjiān yǐjīng mǎn le .",
        targetTranslation = "Kapasitas kotak surel saya sudah penuh.",
        correctAnswer = "Wǒ de diànzǐ yóuxiāng kōngjiān yǐjīng mǎn le .\n我 的 电子 邮箱 空间 已经 满 了 。",
        options = listOf(
            "Wǒ de diànzǐ yóuxiāng kōngjiān yǐjīng mǎn le .\n我 的 电子 邮箱 空间 已经 满 了 。",
            "Tā de shǒujī nèicún kōngjiān yǐjīng mǎn le .\n他 的 手机 内存 空间 已经 满 了 。",
            "Zhè gè yídòng yìngpán róngliàng yǐjīng mǎn le .\n这 个 移动 硬盘 容量 已经 满 了 。"
        ),
        audioToSpeak = "我的电子邮箱空间已经满了。"
    ),

    // 7. Soal 7: Pilihan Gambar (开机 -> menyalakan gawai)
    Exercise(
        id = "u43_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开机",
        targetPinyin = "kāijī",
        targetTranslation = "menyalakan",
        correctAnswer = "menyalakan",
        audioToSpeak = "开机",
        pictureOptions = listOf(
            PictureOption("u43_s3_p1_opt7_1", "menyalakan", "", R.drawable.ic_work_computer, true),
            PictureOption("u43_s3_p1_opt7_2", "telepon", "", R.drawable.ic_comm_phone, false),
            PictureOption("u43_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menyalakan -> kāijī)
    Exercise(
        id = "u43_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalakan perangkat",
        sentenceWithBlank = "开机 (________)",
        targetHanzi = "开机",
        targetPinyin = "kāijī",
        correctAnswer = "kaiji",
        keyboardKeys = listOf("k", "a", "i", "j", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "开机"
    ),

    // 9. Soal 9: Susun Kalimat (Komputer nyala segera periksa email.)
    Exercise(
        id = "u43_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah komputer dinyalakan, segera mengecek email.",
        targetHanzi = "电脑 开机 之后 ， 马上 查看 邮件 。",
        targetPinyin = "Diànnǎo kāijī zhīhòu , mǎshàng chákàn yóujiàn .",
        wordChips = listOf("电脑:diànnǎo", "开机:kāijī", "之后:zhīhòu", "，:,", "马上:mǎshàng", "查看:chákàn", "邮件:yóujiàn", "。:."),
        correctAnswer = "电脑,开机,之后,，,马上,查看,邮件,。",
        audioToSpeak = "电脑开机之后，马上查看邮件。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Inbox & Menyalakan)
    Exercise(
        id = "u43_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p1_m10_1", "邮箱", "yóuxiāng", "inbox surel"),
            MatchPairItem("u43_s3_p1_m10_2", "开机", "kāijī", "menyalakan"),
            MatchPairItem("u43_s3_p1_m3", "电源", "diànyuán", "daya listrik"),
            MatchPairItem("u43_s3_p1_m4", "查看", "chákàn", "mengecek")
        )
    )
)

val bab43Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (关机 -> mematikan perangkat)
    Exercise(
        id = "u43_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关机",
        targetPinyin = "guānjī",
        targetTranslation = "mematikan",
        correctAnswer = "mematikan",
        audioToSpeak = "关机",
        pictureOptions = listOf(
            PictureOption("u43_s3_p2_opt1", "mematikan", "", R.drawable.ic_comm_phone, true),
            PictureOption("u43_s3_p2_opt2", "komputer", "", R.drawable.ic_work_computer, false),
            PictureOption("u43_s3_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sebelum lepas landas penumpang matikan ponsel.)
    Exercise(
        id = "u43_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum lepas landas penumpang mematikan ponsel.",
        targetHanzi = "起飞 前 乘客 把 手机 关机 了 。",
        targetPinyin = "Qǐfēi qián chéngkè bǎ shǒujī guānjī le .",
        wordChips = listOf("起飞:qǐfēi", "前:qián", "乘客:chéngkè", "把:bǎ", "手机:shǒujī", "关机:guānjī", "了:le", "。:."),
        correctAnswer = "起飞,前,乘客,把,手机,关机,了,。",
        audioToSpeak = "飞机起飞前乘务员提醒乘客将手机彻底关机。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Matikan & Nomor)
    Exercise(
        id = "u43_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p2_m1", "关机", "guānjī", "mematikan gawai"),
            MatchPairItem("u43_s3_p2_m2", "号码", "hàomǎ", "nomor telepon"),
            MatchPairItem("u43_s3_p2_m3", "手机", "shǒujī", "ponsel"),
            MatchPairItem("u43_s3_p2_m4", "联系", "liánxì", "menghubungi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mematikan -> guānjī)
    Exercise(
        id = "u43_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mematikan gawai",
        sentenceWithBlank = "关机 (________)",
        targetHanzi = "关机",
        targetPinyin = "guānjī",
        correctAnswer = "guanji",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "i", "e", "o", "b", "d", "h", "l"),
        audioToSpeak = "关机"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tinggalkan nomor teleponmu agar mudah dihubungi.",
        targetHanzi = "请 把 你 的 电话 号码 留给我 。",
        targetPinyin = "Qǐng bǎ nǐ de diànhuà hàomǎ liúgěiwǒ .",
        wordChips = listOf("请:qǐng", "把:bǎ", "你:nǐ", "的:de", "电话:diànhuà", "号码:hàomǎ", "留给我:liúgěiwǒ", "。:."),
        correctAnswer = "请,把,你,的,电话,号码,留给我,。",
        illustrationRes = 0,
        audioToSpeak = "请把你的手机号码留给我，方便我们随时联络。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进入 考场 之前 手机 必须 关机 。",
        targetPinyin = "Jìnrù kǎochǎng zhīqián shǒujī bìxū guānjī .",
        targetTranslation = "Sebelum masuk ruang ujian ponsel harus dimatikan.",
        correctAnswer = "Jìnrù kǎochǎng zhīqián shǒujī bìxū guānjī .\n进入 考场 之前 手机 必须 关机 。",
        options = listOf(
            "Jìnrù kǎochǎng zhīqián shǒujī bìxū guānjī .\n进入 考场 之前 手机 必须 关机 。",
            "Jìnrù yǐngyuàn zhīqián shǒujī bìxū jìngyīn .\n进入 影院 之前 手机 必须 静音 。",
            "Jìnrù cāngkù zhīqián huǒzhǒng bìxū xīmiè .\n进入 仓库 之前 火种 必须 熄灭 。"
        ),
        audioToSpeak = "进入考场之前手机必须关机。"
    ),

    // 7. Soal 7: Pilihan Gambar (号码 -> nomor telepon)
    Exercise(
        id = "u43_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "号码",
        targetPinyin = "hàomǎ",
        targetTranslation = "nomor telepon",
        correctAnswer = "nomor telepon",
        audioToSpeak = "号码",
        pictureOptions = listOf(
            PictureOption("u43_s3_p2_opt7_1", "nomor telepon", "", R.drawable.ic_comm_phone, true),
            PictureOption("u43_s3_p2_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u43_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s3_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (nomor telepon -> hàomǎ)
    Exercise(
        id = "u43_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nomor telepon",
        sentenceWithBlank = "号码 (________)",
        targetHanzi = "号码",
        targetPinyin = "hàomǎ",
        correctAnswer = "haoma",
        keyboardKeys = listOf("h", "a", "o", "m", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "号码"
    ),

    // 9. Soal 9: Susun Kalimat (Berapa nomor telepon darurat perusahaan ini?)
    Exercise(
        id = "u43_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berapakah nomor kontak darurat perusahaan ini?",
        targetHanzi = "这家 公司 的 紧急 联系 号码 是 多少 ？",
        targetPinyin = "Zhèjiā gōngsī de jǐnjí liánxì hàomǎ shì duōshao ?",
        wordChips = listOf("这家:Zhèjiā", "公司:gōngsī", "的:de", "紧急:jǐnjí", "联系:liánxì", "号码:hàomǎ", "是:shì", "多少:duōshao", "？:?"),
        correctAnswer = "这家,公司,的,紧急,联系,号码,是,多少,？",
        audioToSpeak = "这家公司的紧急联系号码是多少？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Matikan & Nomor)
    Exercise(
        id = "u43_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p2_m10_1", "关机", "guānjī", "mematikan gawai"),
            MatchPairItem("u43_s3_p2_m10_2", "号码", "hàomǎ", "nomor"),
            MatchPairItem("u43_s3_p2_m3", "考场", "kǎochǎng", "ruang ujian"),
            MatchPairItem("u43_s3_p2_m4", "紧急", "jǐnjí", "darurat")
        )
    )
)
