package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage5Part1Exercises = listOf(
    Exercise(
        id = "u181_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疑问",
        targetPinyin = "yíwèn",
        targetTranslation = "keraguan / pertanyaan",
        correctAnswer = "keraguan / pertanyaan",
        audioToSpeak = "疑问",
        pictureOptions = listOf(
            PictureOption("u181_s5_p1_opt1_1", "keraguan / pertanyaan", "", R.drawable.art_log_question, true),
            PictureOption("u181_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u181_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u181_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u181_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预测",
        targetPinyin = "yùcè",
        targetTranslation = "memprediksi / meramalkan",
        correctAnswer = "memprediksi / meramalkan",
        audioToSpeak = "预测",
        pictureOptions = listOf(
            PictureOption("u181_s5_p1_opt2_1", "memprediksi / meramalkan", "", R.drawable.art_gram_future, true),
            PictureOption("u181_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u181_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s5_p1_m3_1", "疑问", "yíwèn", "keraguan / pertanyaan"),
            MatchPairItem("u181_s5_p1_m3_2", "预测", "yùcè", "memprediksi / meramalkan"),
            MatchPairItem("u181_s5_p1_m3_3", "预计", "yùjì", "memperkirakan"),
            MatchPairItem("u181_s5_p1_m3_4", "制定", "zhìdìng", "merumuskan / menyusun")
        )
    ),

    Exercise(
        id = "u181_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keraguan / pertanyaan",
        sentenceWithBlank = "疑问 (________)",
        targetHanzi = "疑问",
        targetPinyin = "yíwèn",
        correctAnswer = "yiwen",
        keyboardKeys = listOf("y", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "疑问"
    ),

    Exercise(
        id = "u181_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memprediksi / meramalkan",
        sentenceWithBlank = "预测 (________)",
        targetHanzi = "预测",
        targetPinyin = "yùcè",
        correctAnswer = "yuce",
        keyboardKeys = listOf("y", "u", "c", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "预测"
    ),

    Exercise(
        id = "u181_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 对 合同 条款 有 任何 疑问 ， 请 随时 提问 。",
        targetPinyin = "Rúguǒ duì hétong tiáokuǎn yǒu rènhé yíwèn , qǐng suíshí tíwèn .",
        targetTranslation = "Jika ada keraguan apa pun tentang isi kontrak, silakan bertanya kapan saja.",
        correctAnswer = "Jika ada keraguan apa pun tentang isi kontrak, silakan bertanya kapan saja.",
        audioToSpeak = "如果对合同条款有任何疑问，请随时提问。",
        options = listOf(
            "Jika ada keraguan apa pun tentang isi kontrak, silakan bertanya kapan saja.",
            "Para ahli memprediksi teknologi hijau akan berkembang pesat.",
            "Kereta diperkirakan tiba di stasiun tepat pukul tujuh malam.",
            "Sebelum mulai belajar, mari kita susun jadwal harian."
        )
    ),

    Exercise(
        id = "u181_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "专家 预测 今年 旅游 市场 将 迎来 新 一 轮 增长 。",
        targetPinyin = "Zhuānjiā yùcè jīnnián lǚyóu shìchǎng jiāng yínglái xīn yì lún zēngzhǎng .",
        targetTranslation = "Para ahli memprediksi pasar pariwisata tahun ini akan mengalami gelombang pertumbuhan baru.",
        correctAnswer = "Para ahli memprediksi pasar pariwisata tahun ini akan mengalami gelombang pertumbuhan baru.",
        illustrationRes = 0,
        audioToSpeak = "专家预测今年旅游市场将迎来新一轮增长。",
        options = listOf(
            "Para ahli memprediksi pasar pariwisata tahun ini akan mengalami gelombang pertumbuhan baru.",
            "Penjelasan guru langsung menjawab semua pertanyaan saya.",
            "Pekerjaan renovasi diperkirakan selesai akhir bulan ini.",
            "Perusahaan merumuskan aturan baru tentang kerja jarak jauh."
        )
    ),

    Exercise(
        id = "u181_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mendengar penjelasannya, keraguan di hati saya hilang sepenuhnya.",
        targetHanzi = "听 完 他 的 解释 ， 我 心里 的 疑问 彻底 消除 了 。",
        targetPinyin = "Tīng wán tā de jiěshì , wǒ xīnlǐ de yíwèn chèdǐ xiāochú le .",
        wordChips = listOf("听:Tīng", "完:wán", "他:tā", "的:de", "解释:jiěshì", "，:,", "我:wǒ", "心里:xīnlǐ", "的:de", "疑问:yíwèn", "彻底:chèdǐ", "消除:xiāochú", "了:le", "。:."),
        correctAnswer = "听,完,他,的,解释,，,我,心里,的,疑问,彻底,消除,了,。",
        illustrationRes = 0,
        audioToSpeak = "听完他的解释，我心里的疑问彻底消除了。"
    ),

    Exercise(
        id = "u181_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sulit memprediksi perubahan cuaca bulan depan secara akurat.",
        targetHanzi = "很难 准确 预测 下个月 的 天气 变化 。",
        targetPinyin = "Hěnnán zhǔnquè yùcè xiàgèyuè de tiānqì biànhuà .",
        wordChips = listOf("很难:Hěnnán", "准确:zhǔnquè", "预测:yùcè", "下个月:xiàgèyuè", "的:de", "天气:tiānqì", "变化:biànhuà", "。:."),
        correctAnswer = "很难,准确,预测,下个月,的,天气,变化,。",
        audioToSpeak = "很难准确预测下个月的天气变化。"
    ),

    Exercise(
        id = "u181_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada pertanyaan silakan angkat tangan untuk berbicara.",
        targetHanzi = "大家 有 什么 疑问 可以 举手 发言 。",
        targetPinyin = "Dàjiā yǒu shénme yíwèn kěyǐ jǔshǒu fāyán .",
        wordChips = listOf("大家:Dàjiā", "有:yǒu", "什么:shénme", "疑问:yíwèn", "可以:kěyǐ", "举手:jǔshǒu", "发言:fāyán", "。:."),
        correctAnswer = "大家,有,什么,疑问,可以,举手,发言,。",
        audioToSpeak = "大家有什么疑问可以举手发言。"
    )
)

val bab181Stage5Part2Exercises = listOf(
    Exercise(
        id = "u181_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预计",
        targetPinyin = "yùjì",
        targetTranslation = "memperkirakan",
        correctAnswer = "memperkirakan",
        audioToSpeak = "预计",
        pictureOptions = listOf(
            PictureOption("u181_s5_p2_opt1_1", "memperkirakan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u181_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u181_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u181_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u181_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制定",
        targetPinyin = "zhìdìng",
        targetTranslation = "merumuskan / menyusun",
        correctAnswer = "merumuskan / menyusun",
        audioToSpeak = "制定",
        pictureOptions = listOf(
            PictureOption("u181_s5_p2_opt2_1", "merumuskan / menyusun", "", R.drawable.art_edu_notebook, true),
            PictureOption("u181_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u181_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s5_p2_m3_1", "疑问", "yíwèn", "keraguan / pertanyaan"),
            MatchPairItem("u181_s5_p2_m3_2", "预测", "yùcè", "memprediksi / meramalkan"),
            MatchPairItem("u181_s5_p2_m3_3", "预计", "yùjì", "memperkirakan"),
            MatchPairItem("u181_s5_p2_m3_4", "制定", "zhìdìng", "merumuskan / menyusun")
        )
    ),

    Exercise(
        id = "u181_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan",
        sentenceWithBlank = "预计 (________)",
        targetHanzi = "预计",
        targetPinyin = "yùjì",
        correctAnswer = "yuji",
        keyboardKeys = listOf("y", "u", "j", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "预计"
    ),

    Exercise(
        id = "u181_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merumuskan / menyusun",
        sentenceWithBlank = "制定 (________)",
        targetHanzi = "制定",
        targetPinyin = "zhìdìng",
        correctAnswer = "zhiding",
        keyboardKeys = listOf("z", "h", "i", "d", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "制定"
    ),

    Exercise(
        id = "u181_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 航班 预计 在 晚上 九点 抵达 机场 。",
        targetPinyin = "Zhè cì hángbān yùjì zài wǎnshang jiǔdiǎn dǐdá jīchǎng .",
        targetTranslation = "Penerbangan ini diperkirakan tiba di bandara pukul sembilan malam.",
        correctAnswer = "Penerbangan ini diperkirakan tiba di bandara pukul sembilan malam.",
        audioToSpeak = "这次航班预计在晚上九点抵达机场。",
        options = listOf(
            "Penerbangan ini diperkirakan tiba di bandara pukul sembilan malam.",
            "Kami sedang menyusun rencana perjalanan untuk liburan panjang.",
            "Tidak ada keraguan lagi bahwa tim mereka yang terbaik.",
            "Sulit memprediksi hasil akhir pertandingan ketat ini."
        )
    ),

    Exercise(
        id = "u181_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 学期 开始 了 ， 我 为 自己 制定 了 学习 计划 。",
        targetPinyin = "Xīn xuéqī kāishǐ le , wǒ wèi zìjǐ zhìdìng le xuéxí jìhuà .",
        targetTranslation = "Semester baru sudah mulai, saya menyusun rencana belajar untuk diri sendiri.",
        correctAnswer = "Semester baru sudah mulai, saya menyusun rencana belajar untuk diri sendiri.",
        illustrationRes = 0,
        audioToSpeak = "新学期开始了，我为自己制定了学习计划。",
        options = listOf(
            "Semester baru sudah mulai, saya menyusun rencana belajar untuk diri sendiri.",
            "Proyek jembatan baru ini diperkirakan rampung tahun depan.",
            "Jika masih ada keraguan, mari kita cek datanya bersama.",
            "Laporan cuaca memprediksi suhu akan naik besok."
        )
    ),

    Exercise(
        id = "u181_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Diperkirakan jumlah peserta yang ikut acara besok melebihi dua ratus orang.",
        targetHanzi = "预计 明天 参加 活动 的 人数 会 超过 两百 人 。",
        targetPinyin = "Yùjì míngtiān cānjiā huódòng de rénshù huì chāoguò liǎngbǎi rén .",
        wordChips = listOf("预计:Yùjì", "明天:míngtiān", "参加:cānjiā", "活动:huódòng", "的:de", "人数:rénshù", "会:huì", "超过:chāoguò", "两百:liǎngbǎi", "人:rén", "。:."),
        correctAnswer = "预计,明天,参加,活动,的,人数,会,超过,两百,人,。",
        illustrationRes = 0,
        audioToSpeak = "预计明天参加活动的人数会超过两百人。"
    ),

    Exercise(
        id = "u181_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim bersama-sama merumuskan alur kerja yang jelas.",
        targetHanzi = "团队 共同 制定 了 清晰 的 工作 流程 。",
        targetPinyin = "Tuánduì gòngtóng zhìdìng le qīngxī de gōngzuò liúchéng .",
        wordChips = listOf("团队:Tuánduì", "共同:gòngtóng", "制定:zhìdìng", "了:le", "清晰:qīngxī", "的:de", "工作:gōngzuò", "流程:liúchéng", "。:."),
        correctAnswer = "团队,共同,制定,了,清晰,的,工作,流程,。",
        audioToSpeak = "团队共同制定了清晰的工作流程。"
    ),

    Exercise(
        id = "u181_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyusun anggaran secara wajar bisa membantu kita menghemat cukup banyak uang.",
        targetHanzi = "合理 制定 预算 能 帮 我们 省下 不少 钱 。",
        targetPinyin = "Hélǐ zhìdìng yùsuàn néng bāng wǒmen shěngxià bùshǎo qián .",
        wordChips = listOf("合理:Hélǐ", "制定:zhìdìng", "预算:yùsuàn", "能:néng", "帮:bāng", "我们:wǒmen", "省下:shěngxià", "不少:bùshǎo", "钱:qián", "。:."),
        correctAnswer = "合理,制定,预算,能,帮,我们,省下,不少,钱,。",
        audioToSpeak = "合理制定预算能帮我们省下不少钱。"
    )
)
