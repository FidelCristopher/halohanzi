package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage5Part1Exercises = listOf(
    Exercise(
        id = "u171_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信封",
        targetPinyin = "xìnfēng",
        targetTranslation = "amplop",
        correctAnswer = "amplop",
        audioToSpeak = "信封",
        pictureOptions = listOf(
            PictureOption("u171_s5_p1_opt1_1", "amplop", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u171_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u171_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u171_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硬件",
        targetPinyin = "yìngjiàn",
        targetTranslation = "perangkat keras",
        correctAnswer = "perangkat keras",
        audioToSpeak = "硬件",
        pictureOptions = listOf(
            PictureOption("u171_s5_p1_opt2_1", "perangkat keras", "", R.drawable.art_digi_camera, true),
            PictureOption("u171_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u171_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u171_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u171_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s5_p1_m3_1", "信封", "xìnfēng", "amplop"),
            MatchPairItem("u171_s5_p1_m3_2", "硬件", "yìngjiàn", "perangkat keras"),
            MatchPairItem("u171_s5_p1_m3_3", "职工", "zhígōng", "karyawan / pegawai"),
            MatchPairItem("u171_s5_p1_m3_4", "智能", "zhìnéng", "pintar / cerdas")
        )
    ),

    Exercise(
        id = "u171_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "amplop",
        sentenceWithBlank = "信封 (________)",
        targetHanzi = "信封",
        targetPinyin = "xìnfēng",
        correctAnswer = "xinfeng",
        keyboardKeys = listOf("x", "i", "n", "f", "e", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "信封"
    ),

    Exercise(
        id = "u171_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perangkat keras",
        sentenceWithBlank = "硬件 (________)",
        targetHanzi = "硬件",
        targetPinyin = "yìngjiàn",
        correctAnswer = "yingjian",
        keyboardKeys = listOf("y", "i", "n", "g", "j", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "硬件"
    ),

    Exercise(
        id = "u171_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 信封 上 写 清楚 收件人 的 地址 。",
        targetPinyin = "Qǐng zài xìnfēng shàng xiě qīngchu shōujiànrén de dìzhǐ .",
        targetTranslation = "Tolong tulis alamat penerima dengan jelas di atas amplop.",
        correctAnswer = "Tolong tulis alamat penerima dengan jelas di atas amplop.",
        audioToSpeak = "请在信封上写清楚收件人的地址。",
        options = listOf(
            "Tolong tulis alamat penerima dengan jelas di atas amplop.",
            "Perangkat keras komputer ini sudah cukup tua dan perlu diganti.",
            "Perusahaan menyediakan pelatihan digital bagi seluruh karyawan.",
            "Ponsel pintar sekarang hampir bisa melakukan segalanya."
        )
    ),

    Exercise(
        id = "u171_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 台 电脑 的 硬件 配置 非常 高 。",
        targetPinyin = "Zhè tái diànnǎo de yìngjiàn pèizhì fēicháng gāo .",
        targetTranslation = "Spesifikasi perangkat keras komputer ini sangat tinggi.",
        correctAnswer = "Spesifikasi perangkat keras komputer ini sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "这台电脑的硬件配置非常高。",
        options = listOf(
            "Spesifikasi perangkat keras komputer ini sangat tinggi.",
            "Ia memasukkan surat undangan itu ke dalam amplop putih.",
            "Para karyawan sedang berkumpul di aula kantor.",
            "Rumah pintar membuat kita bisa mengatur lampu dari ponsel."
        )
    ),

    Exercise(
        id = "u171_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menemukan beberapa amplop kosong di dalam laci.",
        targetHanzi = "我 在 抽屉 里 找到 了 几 个 空白 信封 。",
        targetPinyin = "Wǒ zài chōuti lǐ zhǎodào le jǐ ge kòngbái xìnfēng .",
        wordChips = listOf("我:Wǒ", "在:zài", "抽屉:chōuti", "里:lǐ", "找到:zhǎodào", "了:le", "几:jǐ", "个:ge", "空白:kòngbái", "信封:xìnfēng", "。:."),
        correctAnswer = "我,在,抽屉,里,找到,了,几,个,空白,信封,。",
        illustrationRes = 0,
        audioToSpeak = "我在抽屉里找到了几个空白信封。"
    ),

    Exercise(
        id = "u171_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain perangkat lunak, perawatan perangkat keras komputer juga penting.",
        targetHanzi = "除了 软件 ， 电脑 的 硬件 维护 也 很 重要 。",
        targetPinyin = "Chúle ruǎnjiàn , diànnǎo de yìngjiàn wéihù yě hěn zhòngyào .",
        wordChips = listOf("除了:Chúle", "软件:ruǎnjiàn", "，:,", "电脑:diànnǎo", "的:de", "硬件:yìngjiàn", "维护:wéihù", "也:yě", "很:hěn", "重要:zhòngyào", "。:."),
        correctAnswer = "除了,软件,，,电脑,的,硬件,维护,也,很,重要,。",
        audioToSpeak = "除了软件，电脑的硬件维护也很重要。"
    ),

    Exercise(
        id = "u171_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat mengirim dokumen penting sebaiknya pakai amplop yang agak tebal.",
        targetHanzi = "寄 重要 文件 时 最好 用 厚 一点 的 信封 。",
        targetPinyin = "Jì zhòngyào wénjiàn shí zuìhǎo yòng hòu yìdiǎn de xìnfēng .",
        wordChips = listOf("寄:Jì", "重要:zhòngyào", "文件:wénjiàn", "时:shí", "最好:zuìhǎo", "用:yòng", "厚:hòu", "一点:yìdiǎn", "的:de", "信封:xìnfēng", "。:."),
        correctAnswer = "寄,重要,文件,时,最好,用,厚,一点,的,信封,。",
        audioToSpeak = "寄重要文件时最好用厚一点的信封。"
    )
)

val bab171Stage5Part2Exercises = listOf(
    Exercise(
        id = "u171_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职工",
        targetPinyin = "zhígōng",
        targetTranslation = "karyawan / pegawai",
        correctAnswer = "karyawan / pegawai",
        audioToSpeak = "职工",
        pictureOptions = listOf(
            PictureOption("u171_s5_p2_opt1_1", "karyawan / pegawai", "", R.drawable.art_person_guru, true),
            PictureOption("u171_s5_p2_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u171_s5_p2_opt1_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u171_s5_p2_opt1_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u171_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "智能",
        targetPinyin = "zhìnéng",
        targetTranslation = "pintar / cerdas",
        correctAnswer = "pintar / cerdas",
        audioToSpeak = "智能",
        pictureOptions = listOf(
            PictureOption("u171_s5_p2_opt2_1", "pintar / cerdas", "", R.drawable.art_gram_future, true),
            PictureOption("u171_s5_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s5_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u171_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u171_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s5_p2_m3_1", "信封", "xìnfēng", "amplop"),
            MatchPairItem("u171_s5_p2_m3_2", "硬件", "yìngjiàn", "perangkat keras"),
            MatchPairItem("u171_s5_p2_m3_3", "职工", "zhígōng", "karyawan / pegawai"),
            MatchPairItem("u171_s5_p2_m3_4", "智能", "zhìnéng", "pintar / cerdas")
        )
    ),

    Exercise(
        id = "u171_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karyawan / pegawai",
        sentenceWithBlank = "职工 (________)",
        targetHanzi = "职工",
        targetPinyin = "zhígōng",
        correctAnswer = "zhigong",
        keyboardKeys = listOf("z", "h", "i", "g", "o", "n", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "职工"
    ),

    Exercise(
        id = "u171_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pintar / cerdas",
        sentenceWithBlank = "智能 (________)",
        targetHanzi = "智能",
        targetPinyin = "zhìnéng",
        correctAnswer = "zhineng",
        keyboardKeys = listOf("z", "h", "i", "n", "e", "g", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "智能"
    ),

    Exercise(
        id = "u171_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 非常 关心 每 一 位 职工 的 健康 。",
        targetPinyin = "Gōngsī fēicháng guānxīn měi yí wèi zhígōng de jiànkāng .",
        targetTranslation = "Perusahaan sangat peduli terhadap kesehatan setiap karyawan.",
        correctAnswer = "Perusahaan sangat peduli terhadap kesehatan setiap karyawan.",
        audioToSpeak = "公司非常关心每一位职工的健康。",
        options = listOf(
            "Perusahaan sangat peduli terhadap kesehatan setiap karyawan.",
            "Jam tangan pintar ini bisa mencatat langkah kaki harian.",
            "Amplop berisi surat itu sudah dikirim lewat pos.",
            "Perangkat keras server baru saja ditingkatkan."
        )
    ),

    Exercise(
        id = "u171_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 很 多 家庭 都 开始 使用 智能 家电 。",
        targetPinyin = "Xiànzài hěn duō jiātíng dōu kāishǐ shǐyòng zhìnéng jiādiàn .",
        targetTranslation = "Sekarang banyak keluarga mulai menggunakan peralatan rumah tangga pintar.",
        correctAnswer = "Sekarang banyak keluarga mulai menggunakan peralatan rumah tangga pintar.",
        illustrationRes = 0,
        audioToSpeak = "现在很多家庭都开始使用智能家电。",
        options = listOf(
            "Sekarang banyak keluarga mulai menggunakan peralatan rumah tangga pintar.",
            "Seluruh karyawan mendapat libur tambahan akhir pekan ini.",
            "Jangan lupa menempelkan prangko di sudut amplop.",
            "Masalah ini disebabkan oleh kerusakan perangkat keras."
        )
    ),

    Exercise(
        id = "u171_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh karyawan mengikuti pelatihan keterampilan ini.",
        targetHanzi = "全体 职工 都 参加 了 这 次 技能 培训 。",
        targetPinyin = "Quántǐ zhígōng dōu cānjiā le zhè cì jìnéng péixùn .",
        wordChips = listOf("全体:Quántǐ", "职工:zhígōng", "都:dōu", "参加:cānjiā", "了:le", "这:zhè", "次:cì", "技能:jìnéng", "培训:péixùn", "。:."),
        correctAnswer = "全体,职工,都,参加,了,这,次,技能,培训,。",
        illustrationRes = 0,
        audioToSpeak = "全体职工都参加了这次技能培训。"
    ),

    Exercise(
        id = "u171_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel pintar sudah menjadi alat yang tak terpisahkan dari manusia.",
        targetHanzi = "智能 手机 已经 成 了 人们 离 不 开 的 工具 。",
        targetPinyin = "Zhìnéng shǒujī yǐjīng chéng le rénmen lí bù kāi de gōngjù .",
        wordChips = listOf("智能:Zhìnéng", "手机:shǒujī", "已经:yǐjīng", "成:chéng", "了:le", "人们:rénmen", "离:lí", "不:bù", "开:kāi", "的:de", "工具:gōngjù", "。:."),
        correctAnswer = "智能,手机,已经,成,了,人们,离,不,开,的,工具,。",
        audioToSpeak = "智能手机已经成了人们离不开的工具。"
    ),

    Exercise(
        id = "u171_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Speaker pintar ini bisa membantumu mengecek cuaca dan memutar musik.",
        targetHanzi = "这 款 智能 音箱 可以 帮 你 查 天气 和 放 音乐 。",
        targetPinyin = "Zhè kuǎn zhìnéng yīnxiāng kěyǐ bāng nǐ chá tiānqì hé fàng yīnyuè .",
        wordChips = listOf("这:Zhè", "款:kuǎn", "智能:zhìnéng", "音箱:yīnxiāng", "可以:kěyǐ", "帮:bāng", "你:nǐ", "查:chá", "天气:tiānqì", "和:hé", "放:fàng", "音乐:yīnyuè", "。:."),
        correctAnswer = "这,款,智能,音箱,可以,帮,你,查,天气,和,放,音乐,。",
        audioToSpeak = "这款智能音箱可以帮你查天气和放音乐。"
    )
)
