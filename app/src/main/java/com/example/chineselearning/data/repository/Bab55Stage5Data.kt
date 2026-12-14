package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab55Stage5Part1Exercises = listOf(
    Exercise(
        id = "u55_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留学生",
        targetPinyin = "liúxuéshēng",
        targetTranslation = "mahasiswa asing",
        correctAnswer = "mahasiswa asing",
        audioToSpeak = "留学生",
        pictureOptions = listOf(
            PictureOption("u55_s5_p1_opt1_1", "mahasiswa asing", "", R.drawable.ic_edu_college_student, true),
            PictureOption("u55_s5_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u55_s5_p1_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u55_s5_p1_opt1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u55_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para pelajar internasional berkumpul bersama merayakan Festival Pertengahan Musim Gugur.",
        targetHanzi = "各国 留学生 欢聚一堂 ， 共同 欢度 中秋 佳节 。",
        targetPinyin = "Gèguó liúxuéshēng huānjùyìtáng , gòngtóng huāndù Zhōngqiū jiājié .",
        wordChips = listOf("各国:Gèguó", "留学生:liúxuéshēng", "欢聚一堂:huānjùyìtáng", "，:,", "共同:gòngtóng", "欢度:huāndù", "中秋:Zhōngqiū", "佳节:jiājié", "。:."),
        correctAnswer = "各国,留学生,欢聚一堂,，,共同,欢度,中秋,佳节,。",
        audioToSpeak = "来自五湖四海的国际留学生欢聚一堂，共同欢度浓郁温馨的中秋佳节。"
    ),

    Exercise(
        id = "u55_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s5_p1_m3_1", "留学生", "liúxuéshēng", "pelajar internasional"),
            MatchPairItem("u55_s5_p1_m3_2", "不久", "bùjiǔ", "tidak lama kemudian"),
            MatchPairItem("u55_s5_p1_m3_3", "校园", "xiàoyuán", "lingkungan kampus"),
            MatchPairItem("u55_s5_p1_m3_4", "融入", "róngrù", "berbaur menyatu")
        )
    ),

    Exercise(
        id = "u55_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahasiswa asing / pelajar internasional",
        sentenceWithBlank = "留学生 (________)",
        targetHanzi = "留学生",
        targetPinyin = "liúxuéshēng",
        correctAnswer = "liuxuesheng",
        keyboardKeys = listOf("l", "i", "u", "x", "e", "s", "h", "n", "g", "a", "o", "b"),
        audioToSpeak = "留学生"
    ),

    Exercise(
        id = "u55_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak lama setelah meninggalkan kampung halaman, dia cepat beradaptasi dengan kampus baru.",
        targetHanzi = "离开 故土 不久 ， 他 迅速 融入 了 校园 生活 。",
        targetPinyin = "Líkāi gùtǔ bùjiǔ , tā xùnsù róngrù le xiàoyuán shēnghuó .",
        wordChips = listOf("离开:Líkāi", "故土:gùtǔ", "不久:bùjiǔ", "，:,", "他:tā", "迅速:xùnsù", "融入:róngrù", "了:le", "校园:xiàoyuán", "生活:shēnghuó", "。:."),
        correctAnswer = "离开,故土,不久,，,他,迅速,融入,了,校园,生活,。",
        illustrationRes = 0,
        audioToSpeak = "离开故土不久，他凭借坚韧不拔的毅力迅速融入了全新的校园生活。"
    ),

    Exercise(
        id = "u55_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不久 之后 ， 我们 就 将 完成 全部 三级 课程 。",
        targetPinyin = "Bùjiǔ zhīhòu , wǒmen jiù jiāng wánchéng quánbù sānjí kèchéng .",
        targetTranslation = "Tidak lama lagi kita akan menuntaskan seluruh pelajaran HSK tingkat tiga.",
        correctAnswer = "Bùjiǔ zhīhòu , wǒmen jiù jiāng wánchéng quánbù sānjí kèchéng .\n不久 之后 ， 我们 就 将 完成 全部 三级 课程 。",
        options = listOf(
            "Bùjiǔ zhīhòu , wǒmen jiù jiāng wánchéng quánbù sānjí kèchéng .\n不久 之后 ， 我们 就 将 完成 全部 三级 课程 。",
            "Shànggè zhōumò , dàjiā yìqǐ cānguān le gǔlǎo Chángchéng .\n上个 周末 ， 大家 一起 参观 了 古老 长城 。",
            "Jīntiān zhōngwǔ , shítáng gōngyìng le rèténgténg de jiǎozi .\n今天 中午 ， 食堂 供应 了 热腾腾 的 饺子 。"
        ),
        audioToSpeak = "不久之后，我们就将完成全部三级课程。"
    ),

    Exercise(
        id = "u55_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不久",
        targetPinyin = "bùjiǔ",
        targetTranslation = "sebentar lagi",
        correctAnswer = "sebentar lagi",
        audioToSpeak = "不久",
        pictureOptions = listOf(
            PictureOption("u55_s5_p1_opt7_1", "sebentar lagi", "", R.drawable.ic_hourglass_duration, true),
            PictureOption("u55_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u55_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s5_p1_opt7_4", "cerah", "", R.drawable.ic_weather_sunny_clear, false)
        )
    ),

    Exercise(
        id = "u55_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak lama kemudian / waktu singkat",
        sentenceWithBlank = "不久 (________)",
        targetHanzi = "不久",
        targetPinyin = "bùjiǔ",
        correctAnswer = "bujiu",
        keyboardKeys = listOf("b", "u", "j", "i", "a", "e", "o", "d", "g", "h", "l", "m"),
        audioToSpeak = "不久"
    ),

    Exercise(
        id = "u55_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak pelajar asing dari berbagai negara belajar budaya Tiongkok di sini.",
        targetHanzi = "许多 外国 留学生 在 这里 学习 中国 文化 。",
        targetPinyin = "Xǔduō wàiguó liúxuéshēng zài zhèlǐ xuéxí Zhōngguó wénhuà .",
        wordChips = listOf("许多:Xǔduō", "外国:wàiguó", "留学生:liúxuéshēng", "在:zài", "这里:zhèlǐ", "学习:xuéxí", "中国:Zhōngguó", "文化:wénhuà", "。:."),
        correctAnswer = "许多,外国,留学生,在,这里,学习,中国,文化,。",
        audioToSpeak = "许多外国留学生在这里学习中国文化。"
    ),

    Exercise(
        id = "u55_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s5_p1_m10_1", "留学生", "liúxuéshēng", "mahasiswa asing"),
            MatchPairItem("u55_s5_p1_m10_2", "不久", "bùjiǔ", "tak lama lagi"),
            MatchPairItem("u55_s5_p1_m10_3", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u55_s5_p1_m10_4", "生活", "shēnghuó", "kehidupan")
        )
    )
)

val bab55Stage5Part2Exercises = listOf(
    Exercise(
        id = "u55_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不同",
        targetPinyin = "bùtóng",
        targetTranslation = "berbeda ragam",
        correctAnswer = "berbeda ragam",
        audioToSpeak = "不同",
        pictureOptions = listOf(
            PictureOption("u55_s5_p2_opt1_1", "berbeda ragam", "", R.drawable.ic_log_contrast_switch, true),
            PictureOption("u55_s5_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u55_s5_p2_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u55_s5_p2_opt1_4", "jam", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u55_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghormati perbedaan budaya antar peradaban yang berbeda adalah sikap mulia.",
        targetHanzi = "尊重 不同 文明 的 文化 差异 是 必备 素养 。",
        targetPinyin = "Zūnzhòng bùtóng wénmíng de wénhuà chāyì shì bìbèi sùyǎng .",
        wordChips = listOf("尊重:Zūnzhòng", "不同:bùtóng", "文明:wénmíng", "的:de", "文化:wénhuà", "差异:chāyì", "是:shì", "必备:bìbèi", "素养:sùyǎng", "。:."),
        correctAnswer = "尊重,不同,文明,的,文化,差异,是,必备,素养,。",
        audioToSpeak = "尊重并包容不同文明之间的文化差异是现代公民必备的崇高素养。"
    ),

    Exercise(
        id = "u55_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s5_p2_m3_1", "不同", "bùtóng", "berbeda / beragam"),
            MatchPairItem("u55_s5_p2_m3_2", "别的", "biéde", "yang lain"),
            MatchPairItem("u55_s5_p2_m3_3", "参考书", "cānkǎoshū", "buku referensi"),
            MatchPairItem("u55_s5_p2_m3_4", "尊重", "zūnzhòng", "menghormati")
        )
    ),

    Exercise(
        id = "u55_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbeda / ketidaksamaan",
        sentenceWithBlank = "不同 (________)",
        targetHanzi = "不同",
        targetPinyin = "bù tóng",
        correctAnswer = "butong",
        keyboardKeys = listOf("b", "u", "t", "o", "n", "g", "a", "e", "i", "d", "h", "j"),
        audioToSpeak = "不同"
    ),

    Exercise(
        id = "u55_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selain menyelesaikan tugas kelas, siswa juga boleh membaca buku referensi lain.",
        targetHanzi = "除了 完成 作业 之外 ， 还 可以 阅读 别的 参考书 。",
        targetPinyin = "Chúle wánchéng zuòyè zhīwài , hái kěyǐ yuèdú biéde cānkǎoshū .",
        wordChips = listOf("除了:Chúle", "完成:wánchéng", "作业:zuòyè", "之外:zhīwài", "，:,", "还:hái", "可以:kěyǐ", "阅读:yuèdú", "别的:biéde", "参考书:cānkǎoshū", "。:."),
        correctAnswer = "除了,完成,作业,之外,，,还,可以,阅读,别的,参考书,。",
        illustrationRes = 0,
        audioToSpeak = "除了按时高质量完成课堂作业之外，有余力的同学还可阅读别的参考书。"
    ),

    Exercise(
        id = "u55_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "关于 提高 学习 效率 ， 你 还有 别的 建议 吗 ？",
        targetPinyin = "Guānyú tígāo xuéxí xiàolǜ , nǐ háiyǒu biéde jiànyì ma ?",
        targetTranslation = "Apakah kamu masih punya saran lain untuk meningkatkan efisiensi belajar?",
        correctAnswer = "Guānyú tígāo xuéxí xiàolǜ , nǐ háiyǒu biéde jiànyì ma ?\n关于 提高 学习 效率 ， 你 还有 别的 建议 吗 ？",
        options = listOf(
            "Guānyú tígāo xuéxí xiàolǜ , nǐ háiyǒu biéde jiànyì ma ?\n关于 提高 学习 效率 ， 你 还有 别的 建议 吗 ？",
            "Zuótiān xiàwǔ gōngyuán lǐ kāimǎn le měilì de xiānhuā .\n昨天 下午 公园 里 开满 了 美丽 的 鲜花 。",
            "Zhètàng lièchē yùjì wǎnshang jiǔdiǎn zhǔnshí dǐdá Běijīngzhàn .\n这趟 列车 预计 晚上 九点 准时 抵达 北京站 。"
        ),
        audioToSpeak = "关于提高学习效率，你还有别的建议吗？"
    ),

    Exercise(
        id = "u55_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别的",
        targetPinyin = "biéde",
        targetTranslation = "yang lain",
        correctAnswer = "yang lain",
        audioToSpeak = "别的",
        pictureOptions = listOf(
            PictureOption("u55_s5_p2_opt7_1", "yang lain", "", R.drawable.ic_edu_book_volume, true),
            PictureOption("u55_s5_p2_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u55_s5_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u55_s5_p2_opt7_4", "salju", "", R.drawable.ic_weather_snow, false)
        )
    ),

    Exercise(
        id = "u55_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang lain / hal lain",
        sentenceWithBlank = "别的 (________)",
        targetHanzi = "别的",
        targetPinyin = "biéde",
        correctAnswer = "biede",
        keyboardKeys = listOf("b", "i", "e", "d", "a", "o", "u", "g", "h", "j", "l", "m"),
        audioToSpeak = "别的"
    ),

    Exercise(
        id = "u55_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat! Kamu sudah menuntaskan lima ratus kosakata HSK tiga dengan gemilang.",
        targetHanzi = "祝贺 你 圆满 完成 了 全部 汉语 三级 学习 ！",
        targetPinyin = "Zhùhè nǐ yuánmǎn wánchéng le quánbù Hànyǔ sānjí xuéxí !",
        wordChips = listOf("祝贺:Zhùhè", "你:nǐ", "圆满:yuánmǎn", "完成:wánchéng", "了:le", "全部:quánbù", "汉语:Hànyǔ", "三级:sānjí", "学习:xuéxí", "！:!"),
        correctAnswer = "祝贺,你,圆满,完成,了,全部,汉语,三级,学习,！",
        audioToSpeak = "祝贺你圆满完成了全部汉语三级学习！"
    ),

    Exercise(
        id = "u55_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s5_p2_m10_1", "主要", "zhǔyào", "utama pokok"),
            MatchPairItem("u55_s5_p2_m10_2", "一直", "yìzhí", "terus-menerus"),
            MatchPairItem("u55_s5_p2_m10_3", "不同", "bùtóng", "berbeda"),
            MatchPairItem("u55_s5_p2_m10_4", "别的", "biéde", "yang lain")
        )
    )
)
