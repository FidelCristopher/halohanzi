package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab41Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (练 -> melatih)
    Exercise(
        id = "u41_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "练",
        targetPinyin = "liàn",
        targetTranslation = "melatih",
        correctAnswer = "melatih",
        audioToSpeak = "练",
        pictureOptions = listOf(
            PictureOption("u41_s5_p1_opt1", "melatih", "", R.drawable.art_child_boy, true),
            PictureOption("u41_s5_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s5_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kakek tiap pagi di taman melatih taiji.)
    Exercise(
        id = "u41_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek setiap pagi di taman berlatih taiji.",
        targetHanzi = "爷爷 每天 早晨 在 公园 里 练 太极拳 。",
        targetPinyin = "Yéye měitiān zǎochen zài gōngyuán lǐ liàn tàijíquán .",
        wordChips = listOf("爷爷:yéye", "每天:měitiān", "早晨:zǎochen", "在:zài", "公园:gōngyuán", "里:lǐ", "练:liàn", "太极拳:tàijíquán", "。:."),
        correctAnswer = "爷爷,每天,早晨,在,公园,里,练,太极拳,。",
        audioToSpeak = "每天清晨爷爷都会在小公园里练太极拳。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Melatih & Lembar Latihan)
    Exercise(
        id = "u41_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p1_m1", "练", "liàn", "melatih"),
            MatchPairItem("u41_s5_p1_m2", "练习", "liànxí", "lembar latihan"),
            MatchPairItem("u41_s5_p1_m3", "巩固", "gǒnggù", "memperkuat"),
            MatchPairItem("u41_s5_p1_m4", "太极拳", "tàijíquán", "senam taiji")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (melatih -> liàn)
    Exercise(
        id = "u41_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melatih",
        sentenceWithBlank = "练 (________)",
        targetHanzi = "练",
        targetPinyin = "liàn",
        correctAnswer = "lian",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "练"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengerjakan latihan menguatkan apa yang dipelajari.",
        targetHanzi = "做完 练习 题 能 巩固 课堂 所 学 。",
        targetPinyin = "Zuòwán liànxí tí néng gǒnggù kètáng suǒ xué .",
        wordChips = listOf("做完:zuòwán", "练习:liànxí", "题:tí", "能:néng", "巩固:gǒnggù", "课堂:kètáng", "所:suǒ", "学:xué", "。:."),
        correctAnswer = "做完,练习,题,能,巩固,课堂,所,学,。",
        illustrationRes = 0,
        audioToSpeak = "做完书后的练习题有助于巩固课堂所学。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 发音 练习 对 初学者 很 关键 。",
        targetPinyin = "Zhège fāyīn liànxí duì chūxuézhě hěn guānjiàn .",
        targetTranslation = "Latihan pelafalan ini sangat krusial bagi pemula.",
        correctAnswer = "Zhège fāyīn liànxí duì chūxuézhě hěn guānjiàn .\n这个 发音 练习 对 初学者 很 关键 。",
        options = listOf(
            "Zhège fāyīn liànxí duì chūxuézhě hěn guānjiàn .\n这个 发音 练习 对 初学者 很 关键 。",
            "Nàfèn yǔfǎ shìtí duì fùxízhě hěn zhòngyào .\n那份 语法 试题 对 复习者 很 重要 。",
            "Zhèzhǒng tīngshuō xùnliàn duì liúxuéshēng hěn shíyòng .\n这种 听说 训练 对 留学生 很 实用 。"
        ),
        audioToSpeak = "这个发音练习对初学者很关键。"
    ),

    // 7. Soal 7: Pilihan Gambar (练习 -> latihan)
    Exercise(
        id = "u41_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "练习",
        targetPinyin = "liànxí",
        targetTranslation = "latihan",
        correctAnswer = "latihan",
        audioToSpeak = "练习",
        pictureOptions = listOf(
            PictureOption("u41_s5_p1_opt7_1", "latihan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u41_s5_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u41_s5_p1_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (latihan -> liànxí)
    Exercise(
        id = "u41_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "latihan",
        sentenceWithBlank = "练习 (________)",
        targetHanzi = "练习",
        targetPinyin = "liànxí",
        correctAnswer = "lianxi",
        keyboardKeys = listOf("l", "i", "a", "n", "x", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "练习"
    ),

    // 9. Soal 9: Susun Kalimat (Dia rajin berlatih menulis hanzi setiap malam.)
    Exercise(
        id = "u41_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia rajin berlatih menulis hanzi setiap malam.",
        targetHanzi = "他 每天 晚上 认真 练习 写 汉字 。",
        targetPinyin = "Tā měitiān wǎnshang rènzhēn liànxí xiě Hànzì .",
        wordChips = listOf("他:tā", "每天:měitiān", "晚上:wǎnshang", "认真:rènzhēn", "练习:liànxí", "写:xiě", "汉字:Hànzì", "。:."),
        correctAnswer = "他,每天,晚上,认真,练习,写,汉字,。",
        audioToSpeak = "他每天晚上认真练习写汉字。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Latihan)
    Exercise(
        id = "u41_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p1_m10_1", "练", "liàn", "melatih"),
            MatchPairItem("u41_s5_p1_m10_2", "练习", "liànxí", "berlatih"),
            MatchPairItem("u41_s5_p1_m3", "发音", "fāyīn", "pelafalan"),
            MatchPairItem("u41_s5_p1_m4", "初学者", "chūxuézhě", "pemula")
        )
    )
)

val bab41Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (外语 -> bahasa asing)
    Exercise(
        id = "u41_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外语",
        targetPinyin = "wàiyǔ",
        targetTranslation = "bahasa asing",
        correctAnswer = "bahasa asing",
        audioToSpeak = "外语",
        pictureOptions = listOf(
            PictureOption("u41_s5_p2_opt1", "bahasa asing", "", R.drawable.ic_comm_speak, true),
            PictureOption("u41_s2_p2_opt2", "kamus", "", R.drawable.art_edu_notebook, false),
            PictureOption("u41_s5_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u41_s5_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Ketemu kata baru cari artinya di internet.)
    Exercise(
        id = "u41_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menemui kata baru bisa mencari artinya di internet.",
        targetHanzi = "遇到 生词 可以 上网 查 其 意思 。",
        targetPinyin = "Yùdào shēngcí kěyǐ shàngwǎng chá qí yìsi .",
        wordChips = listOf("遇到:yùdào", "生词:shēngcí", "可以:kěyǐ", "上网:shàngwǎng", "查:chá", "其:qí", "意思:yìsi", "。:."),
        correctAnswer = "遇到,生词,可以,上网,查,其,意思,。",
        audioToSpeak = "遇到不理解的生词可以上网查一查其确切释义。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mencari Data & Bahasa Asing)
    Exercise(
        id = "u41_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p2_m1", "查", "chá", "memeriksa / mencari"),
            MatchPairItem("u41_s5_p2_m2", "外语", "wàiyǔ", "bahasa asing"),
            MatchPairItem("u41_s5_p2_m3", "生词", "shēngcí", "kosakata baru"),
            MatchPairItem("u41_s5_p2_m4", "帮助", "bāngzhù", "bantuan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mencari data -> chá)
    Exercise(
        id = "u41_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa / mencari",
        sentenceWithBlank = "查 (________)",
        targetHanzi = "查",
        targetPinyin = "chá",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "查"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menguasai bahasa asing sangat membantu untuk mencari kerja.",
        targetHanzi = "掌握 一 门 外语 对 求职 很有 帮助 。",
        targetPinyin = "Zhǎngwò yì mén wàiyǔ duì qiúzhí hěnyǒu bāngzhù .",
        wordChips = listOf("掌握:zhǎngwò", "一:yì", "门:mén", "外语:wàiyǔ", "对:duì", "求职:qiúzhí", "很有:hěnyǒu", "帮助:bāngzhù", "。:."),
        correctAnswer = "掌握,一,门,外语,对,求职,很有,帮助,。",
        illustrationRes = 0,
        audioToSpeak = "多掌握一门实用的外语对未来求职非常有帮助。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 年轻人 能 流利 讲 两 门 外语 。",
        targetPinyin = "Hěnduō niánqīngrén néng liúlì jiǎng liǎng mén wàiyǔ .",
        targetTranslation = "Banyak pemuda lancar berbicara dua bahasa asing.",
        correctAnswer = "Hěnduō niánqīngrén néng liúlì jiǎng liǎng mén wàiyǔ .\n很多 年轻人 能 流利 讲 两 门 外语 。",
        options = listOf(
            "Hěnduō niánqīngrén néng liúlì jiǎng liǎng mén wàiyǔ .\n很多 年轻人 能 流利 讲 两 门 外语 。",
            "Hěnduō dàxuéshēng néng shúliàn dú liǎng bù míngzhù .\n很多 大学生 能 熟练 读 两 部 名著 。",
            "Hěnduō yánjiūyuán néng zìrú xiě liǎng piān lùnwén .\n很多 研究员 能 自如 写 两 篇 论文 。"
        ),
        audioToSpeak = "很多年轻人能流利讲两门外语。"
    ),

    // 7. Soal 7: Pilihan Gambar (查 -> memeriksa kamus)
    Exercise(
        id = "u41_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查",
        targetPinyin = "chá",
        targetTranslation = "memeriksa",
        correctAnswer = "memeriksa",
        audioToSpeak = "查",
        pictureOptions = listOf(
            PictureOption("u41_s5_p2_opt7_1", "memeriksa", "", R.drawable.art_edu_notebook, true),
            PictureOption("u41_s5_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (bahasa asing -> wàiyǔ)
    Exercise(
        id = "u41_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa asing",
        sentenceWithBlank = "外语 (________)",
        targetHanzi = "外语",
        targetPinyin = "wàiyǔ",
        correctAnswer = "waiyu",
        keyboardKeys = listOf("w", "a", "i", "y", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "外语"
    ),

    // 9. Soal 9: Susun Kalimat (Buka kamus ini cek lafal katanya.)
    Exercise(
        id = "u41_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buka kamus ini untuk memeriksa pelafalan kata tersebut.",
        targetHanzi = "翻开 这 本 字典 查 这个 读音 。",
        targetPinyin = "Fānkāi zhè běn zìdiǎn chá zhège dúyīn .",
        wordChips = listOf("翻开:fānkāi", "这:zhè", "本:běn", "字典:zìdiǎn", "查:chá", "这个:zhège", "读音:dúyīn", "。:."),
        correctAnswer = "翻开,这,本,字典,查,这个,读音,。",
        audioToSpeak = "翻开这本字典查这个读音。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bahasa Asing & Kemahiran Bab 41)
    Exercise(
        id = "u41_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p2_m10_1", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s5_p2_m10_2", "句子", "jùzi", "kalimat"),
            MatchPairItem("u41_s5_p2_m3", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u41_s5_p2_m4", "外语", "wàiyǔ", "bahasa asing")
        )
    )
)
