package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage3Part1Exercises = listOf(
    Exercise(
        id = "u175_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交往",
        targetPinyin = "jiāowǎng",
        targetTranslation = "bergaul / menjalin hubungan",
        correctAnswer = "bergaul / menjalin hubungan",
        audioToSpeak = "交往",
        pictureOptions = listOf(
            PictureOption("u175_s3_p1_opt1_1", "bergaul / menjalin hubungan", "", R.drawable.art_rel_couple, true),
            PictureOption("u175_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u175_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u175_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u175_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录取",
        targetPinyin = "lùqǔ",
        targetTranslation = "diterima (kuliah/kerja)",
        correctAnswer = "diterima (kuliah/kerja)",
        audioToSpeak = "录取",
        pictureOptions = listOf(
            PictureOption("u175_s3_p1_opt2_1", "diterima (kuliah/kerja)", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u175_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u175_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u175_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u175_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s3_p1_m3_1", "交往", "jiāowǎng", "bergaul / menjalin hubungan"),
            MatchPairItem("u175_s3_p1_m3_2", "录取", "lùqǔ", "diterima (kuliah/kerja)"),
            MatchPairItem("u175_s3_p1_m3_3", "名称", "míngchēng", "nama / sebutan"),
            MatchPairItem("u175_s3_p1_m3_4", "名片", "míngpiàn", "kartu nama")
        )
    ),

    Exercise(
        id = "u175_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergaul / menjalin hubungan",
        sentenceWithBlank = "交往 (________)",
        targetHanzi = "交往",
        targetPinyin = "jiāowǎng",
        correctAnswer = "jiaowang",
        keyboardKeys = listOf("j", "i", "a", "o", "w", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "交往"
    ),

    Exercise(
        id = "u175_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diterima (kuliah/kerja)",
        sentenceWithBlank = "录取 (________)",
        targetHanzi = "录取",
        targetPinyin = "lùqǔ",
        correctAnswer = "luqu",
        keyboardKeys = listOf("l", "u", "q", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "录取"
    ),

    Exercise(
        id = "u175_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 国外 留学 时 ， 我 和 很多 外国 同学 交往 。",
        targetPinyin = "Zài guówài liúxué shí , wǒ hé hěnduō wàiguó tóngxué jiāowǎng .",
        targetTranslation = "Saat kuliah di luar negeri, saya bergaul dengan banyak teman dari luar negeri.",
        correctAnswer = "Saat kuliah di luar negeri, saya bergaul dengan banyak teman dari luar negeri.",
        audioToSpeak = "在国外留学时，我和很多外国同学交往。",
        options = listOf(
            "Saat kuliah di luar negeri, saya bergaul dengan banyak teman dari luar negeri.",
            "Selamat! Ia berhasil diterima di universitas impiannya.",
            "Tolong tulis nama lengkap perusahaan pada formulir ini.",
            "Ia menyerahkan kartu namanya dengan kedua tangan."
        )
    ),

    Exercise(
        id = "u175_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "恭喜 你 被 这 所 著名 大学 录取 了 ！",
        targetPinyin = "Gōngxǐ nǐ bèi zhè suǒ zhùmíng dàxué lùqǔ le !",
        targetTranslation = "Selamat kamu diterima di universitas ternama ini!",
        correctAnswer = "Selamat kamu diterima di universitas ternama ini!",
        illustrationRes = 0,
        audioToSpeak = "恭喜你被这所著名大学录取了！",
        options = listOf(
            "Selamat kamu diterima di universitas ternama ini!",
            "Dalam bergaul dengan orang lain, kejujuran itu paling utama.",
            "Apa nama stasiun kereta terdekat dari hotel ini?",
            "Boleh saya minta kartu nama Anda?"
        )
    ),

    Exercise(
        id = "u175_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bergaul dengan orang dari budaya berbeda memperluas wawasan saya.",
        targetHanzi = "与 不同 文化 的 人 交往 让 我 开阔 了 眼界 。",
        targetPinyin = "Yǔ bùtóng wénhuà de rén jiāowǎng ràng wǒ kāikuò le yǎnjiè .",
        wordChips = listOf("与:Yǔ", "不同:bùtóng", "文化:wénhuà", "的:de", "人:rén", "交往:jiāowǎng", "让:ràng", "我:wǒ", "开阔:kāikuò", "了:le", "眼界:yǎnjiè", "。:."),
        correctAnswer = "与,不同,文化,的,人,交往,让,我,开阔,了,眼界,。",
        illustrationRes = 0,
        audioToSpeak = "与不同文化的人交往让我开阔了眼界。"
    ),

    Exercise(
        id = "u175_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini rasio penerimaan jurusan ini sangat rendah.",
        targetHanzi = "今年 这 个 专业 的 录取 比例 很 低 。",
        targetPinyin = "Jīnnián zhè ge zhuānyè de lùqǔ bǐlì hěn dī .",
        wordChips = listOf("今年:Jīnnián", "这:zhè", "个:ge", "专业:zhuānyè", "的:de", "录取:lùqǔ", "比例:bǐlì", "很:hěn", "低:dī", "。:."),
        correctAnswer = "今年,这,个,专业,的,录取,比例,很,低,。",
        audioToSpeak = "今年这个专业的录取比例很低。"
    ),

    Exercise(
        id = "u175_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia kemarin menerima surat keterangan diterima program pascasarjana.",
        targetHanzi = "他 昨天 收到 了 研究生 录取 通知书 。",
        targetPinyin = "Tā zuótiān shōudào le yánjiūshēng lùqǔ tōngzhīshū .",
        wordChips = listOf("他:Tā", "昨天:zuótiān", "收到:shōudào", "了:le", "研究生:yánjiūshēng", "录取:lùqǔ", "通知书:tōngzhīshū", "。:."),
        correctAnswer = "他,昨天,收到,了,研究生,录取,通知书,。",
        audioToSpeak = "他昨天收到了研究生录取通知书。"
    )
)

val bab175Stage3Part2Exercises = listOf(
    Exercise(
        id = "u175_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名称",
        targetPinyin = "míngchēng",
        targetTranslation = "nama / sebutan",
        correctAnswer = "nama / sebutan",
        audioToSpeak = "名称",
        pictureOptions = listOf(
            PictureOption("u175_s3_p2_opt1_1", "nama / sebutan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u175_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u175_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u175_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u175_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名片",
        targetPinyin = "míngpiàn",
        targetTranslation = "kartu nama",
        correctAnswer = "kartu nama",
        audioToSpeak = "名片",
        pictureOptions = listOf(
            PictureOption("u175_s3_p2_opt2_1", "kartu nama", "", R.drawable.art_etq_bow, true),
            PictureOption("u175_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u175_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u175_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s3_p2_m3_1", "交往", "jiāowǎng", "bergaul / menjalin hubungan"),
            MatchPairItem("u175_s3_p2_m3_2", "录取", "lùqǔ", "diterima (kuliah/kerja)"),
            MatchPairItem("u175_s3_p2_m3_3", "名称", "míngchēng", "nama / sebutan"),
            MatchPairItem("u175_s3_p2_m3_4", "名片", "míngpiàn", "kartu nama")
        )
    ),

    Exercise(
        id = "u175_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nama / sebutan",
        sentenceWithBlank = "名称 (________)",
        targetHanzi = "名称",
        targetPinyin = "míngchēng",
        correctAnswer = "mingcheng",
        keyboardKeys = listOf("m", "i", "n", "g", "c", "h", "e", "a", "o", "u", "s", "t"),
        audioToSpeak = "名称"
    ),

    Exercise(
        id = "u175_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu nama",
        sentenceWithBlank = "名片 (________)",
        targetHanzi = "名片",
        targetPinyin = "míngpiàn",
        correctAnswer = "mingpian",
        keyboardKeys = listOf("m", "i", "n", "g", "p", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "名片"
    ),

    Exercise(
        id = "u175_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 这 道 特色 菜 的 中文 名称 是 什么 ？",
        targetPinyin = "Qǐngwèn zhè dào tèsè cài de Zhōngwén míngchēng shì shénme ?",
        targetTranslation = "Permisi, apa nama bahasa Mandarin hidangan khas ini?",
        correctAnswer = "Permisi, apa nama bahasa Mandarin hidangan khas ini?",
        audioToSpeak = "请问这道特色菜的中文名称是什么？",
        options = listOf(
            "Permisi, apa nama bahasa Mandarin hidangan khas ini?",
            "Ini kartu nama saya, silakan hubungi kapan saja.",
            "Mereka sudah saling mengenal dan bergaul sejak lama.",
            "Ia diterima bekerja di perusahaan internasional."
        )
    ),

    Exercise(
        id = "u175_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "初次 见面 时 ， 双方 通常 会 互换 名片 。",
        targetPinyin = "Chūcì jiànmiàn shí , shuāngfāng tōngcháng huì hùhuàn míngpiàn .",
        targetTranslation = "Saat pertama kali bertemu, kedua pihak biasanya saling bertukar kartu nama.",
        correctAnswer = "Saat pertama kali bertemu, kedua pihak biasanya saling bertukar kartu nama.",
        illustrationRes = 0,
        audioToSpeak = "初次见面时，双方通常会互换名片。",
        options = listOf(
            "Saat pertama kali bertemu, kedua pihak biasanya saling bertukar kartu nama.",
            "Nama tempat wisata ini berasal dari sebuah legenda kuno.",
            "Ia sangat ramah dan mudah bergaul dengan siapa saja.",
            "Hasil penerimaan akan diumumkan minggu depan."
        )
    ),

    Exercise(
        id = "u175_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong isi nama perusahaan yang tepat di dalam formulir.",
        targetHanzi = "请 在 表格 中 填写 准确 的 公司 名称 。",
        targetPinyin = "Qǐng zài biǎogé zhōng tiánxiě zhǔnquè de gōngsī míngchēng .",
        wordChips = listOf("请:Qǐng", "在:zài", "表格:biǎogé", "中:zhōng", "填写:tiánxiě", "准确:zhǔnquè", "的:de", "公司:gōngsī", "名称:míngchēng", "。:."),
        correctAnswer = "请,在,表格,中,填写,准确,的,公司,名称,。",
        illustrationRes = 0,
        audioToSpeak = "请在表格中填写准确的公司名称。"
    ),

    Exercise(
        id = "u175_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini kartu nama saya, di atasnya ada email dan nomor telepon saya.",
        targetHanzi = "这 是 我 的 名片 ， 上面 有 我 的 邮箱 和 电话 。",
        targetPinyin = "Zhè shì wǒ de míngpiàn , shàngmiàn yǒu wǒ de yóuxiāng hé diànhuà .",
        wordChips = listOf("这:Zhè", "是:shì", "我:wǒ", "的:de", "名片:míngpiàn", "，:,", "上面:shàngmiàn", "有:yǒu", "我:wǒ", "的:de", "邮箱:yóuxiāng", "和:hé", "电话:diànhuà", "。:."),
        correctAnswer = "这,是,我,的,名片,，,上面,有,我,的,邮箱,和,电话,。",
        audioToSpeak = "这是我的名片，上面有我的邮箱和电话。"
    ),

    Exercise(
        id = "u175_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya lupa bawa kartu nama, kita saling tambah WeChat saja ya.",
        targetHanzi = "我 忘 带 名片 了 ， 我们 加 个 微信 吧 。",
        targetPinyin = "Wǒ wàng dài míngpiàn le , wǒmen jiā ge Wēixìn ba .",
        wordChips = listOf("我:Wǒ", "忘:wàng", "带:dài", "名片:míngpiàn", "了:le", "，:,", "我们:wǒmen", "加:jiā", "个:ge", "微信:Wēixìn", "吧:ba", "。:."),
        correctAnswer = "我,忘,带,名片,了,，,我们,加,个,微信,吧,。",
        audioToSpeak = "我忘带名片了，我们加个微信吧。"
    )
)
