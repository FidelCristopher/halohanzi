package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 130 (New HSK 5) — Stage 5: 消化, 营养, 涨, 总之
val bab130Stage5Part1Exercises = listOf(
    Exercise(
        id = "u130_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消化",
        targetPinyin = "xiāohuà",
        targetTranslation = "mencerna",
        correctAnswer = "mencerna",
        audioToSpeak = "消化",
        pictureOptions = listOf(
            PictureOption("u130_s5_p1_q1_o_1", "mencerna", "", R.drawable.art_action_eat, true),
            PictureOption("u130_s5_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u130_s5_p1_q1_o_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u130_s5_p1_q1_o_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),

    Exercise(
        id = "u130_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "营养",
        targetPinyin = "yíngyǎng",
        targetTranslation = "nutrisi / gizi",
        correctAnswer = "nutrisi / gizi",
        audioToSpeak = "营养",
        pictureOptions = listOf(
            PictureOption("u130_s5_p1_q2_o_1", "nutrisi / gizi", "", R.drawable.art_food_restaurant, true),
            PictureOption("u130_s5_p1_q2_o_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u130_s5_p1_q2_o_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u130_s5_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u130_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s5_p1_q3_1", "消化", "xiāohuà", "mencerna"),
            MatchPairItem("u130_s5_p1_q3_2", "营养", "yíngyǎng", "nutrisi / gizi"),
            MatchPairItem("u130_s5_p1_q3_3", "细嚼慢咽", "xìjiáomànyàn", "mengunyah perlahan"),
            MatchPairItem("u130_s5_p1_q3_4", "均衡", "jūnhéng", "seimbang")
        )
    ),

    Exercise(
        id = "u130_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencerna",
        sentenceWithBlank = "消化 (________)",
        targetHanzi = "消化",
        targetPinyin = "xiāohuà",
        correctAnswer = "xiaohua",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "u", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "消化"
    ),

    Exercise(
        id = "u130_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nutrisi / gizi",
        sentenceWithBlank = "营养 (________)",
        targetHanzi = "营养",
        targetPinyin = "yíngyǎng",
        correctAnswer = "yingyang",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "营养"
    ),

    Exercise(
        id = "u130_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃饭 时 细嚼慢咽 不仅 更有 味道 还 非常 利于 消化",
        targetPinyin = "Chīfàn shí xìjiáomànyàn bùjǐn gèngyǒu wèidào hái fēicháng lìyú xiāohuà",
        targetTranslation = "Mengunyah perlahan saat makan tidak hanya lebih nikmat tetapi juga sangat baik untuk mencerna.",
        options = listOf(
            "Mengunyah perlahan saat makan tidak hanya lebih nikmat tetapi juga sangat baik untuk mencerna.",
            "Berjalan kaki santai di sore hari tidak hanya menyegarkan tetapi juga melatih jantung.",
            "Membaca artikel singkat setiap pagi tidak hanya menambah ilmu tetapi juga melatih fokus.",
            "Menata meja belajar sebelum tidur tidak hanya rapi tetapi juga menghemat waktu esok."
        ),
        correctAnswer = "Mengunyah perlahan saat makan tidak hanya lebih nikmat tetapi juga sangat baik untuk mencerna.",
        audioToSpeak = "吃饭时细嚼慢咽不仅更有味道还非常利于消化。"
    ),

    Exercise(
        id = "u130_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 份 营养 均衡 的 早餐 能 给 我们 满满 的 活力",
        targetPinyin = "Yí fèn yíngyǎng jūnhéng de zǎocān néng gěi wǒmen mǎnmǎn de huólì",
        targetTranslation = "Seporsi sarapan bernutrisi seimbang dapat memberi kita energi penuh sepanjang pagi.",
        options = listOf(
            "Seporsi sarapan bernutrisi seimbang dapat memberi kita energi penuh sepanjang pagi.",
            "Sebuah kamar tidur yang rapi dan sejuk dapat membantu tidur lebih lelap.",
            "Seorang pembimbing yang sabar dapat mempercepat kemajuan belajar mahasiswa.",
            "Sebuah rencana perjalanan yang matang dapat membuat liburan jauh lebih santai."
        ),
        correctAnswer = "Seporsi sarapan bernutrisi seimbang dapat memberi kita energi penuh sepanjang pagi.",
        audioToSpeak = "一份营养均衡的早餐能给我们满满的活力。"
    ),

    Exercise(
        id = "u130_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "饭后 散步 十几 分钟 能 有效 帮助 肠胃 消化",
        targetPinyin = "Fànhòu sànbù shíjǐ fēnzhōng néng yǒuxiào bāngzhù chángwèi xiāohuà",
        targetTranslation = "Berjalan santai belasan menit setelah makan sangat efektif membantu pencernaan.",
        sentenceWithBlank = "Berjalan santai belasan menit setelah makan sangat efektif membantu ________.",
        options = listOf("pencernaan", "identitas", "asrama", "lintasan"),
        correctAnswer = "pencernaan",
        audioToSpeak = "饭后散步十几分钟能有效帮助肠胃消化。"
    ),

    Exercise(
        id = "u130_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sayuran segar, buah, dan kacang-kacangan kaya akan nutrisi penting.",
        targetHanzi = "蔬菜 水果 富含 多种 营养",
        targetPinyin = "Shūcài shuǐguǒ fùhán duōzhǒng yíngyǎng",
        wordChips = listOf("蔬菜:Shūcài", "水果:shuǐguǒ", "富含:fùhán", "多种:duōzhǒng", "营养:yíngyǎng"),
        correctAnswer = "蔬菜,水果,富含,多种,营养",
        illustrationRes = 0,
        audioToSpeak = "蔬菜水果富含多种营养。"
    ),

    Exercise(
        id = "u130_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bubur hangat ini lembut dan sangat mudah dicerna oleh tubuh.",
        targetHanzi = "这 碗 热粥 非常 容易 消化",
        targetPinyin = "Zhè wǎn rèzhōu fēicháng róngyì xiāohuà",
        wordChips = listOf("这:Zhè", "碗:wǎn", "热粥:rèzhōu", "非常:fēicháng", "容易:róngyì", "消化:xiāohuà"),
        correctAnswer = "这,碗,热粥,非常,容易,消化",
        audioToSpeak = "这碗热粥非常容易消化。"
    )
)

val bab130Stage5Part2Exercises = listOf(
    Exercise(
        id = "u130_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涨",
        targetPinyin = "zhǎng",
        targetTranslation = "naik / meningkat",
        correctAnswer = "naik / meningkat",
        audioToSpeak = "涨",
        pictureOptions = listOf(
            PictureOption("u130_s5_p2_q1_o_1", "naik / meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u130_s5_p2_q1_o_2", "ke bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u130_s5_p2_q1_o_3", "ke kiri", "", R.drawable.art_pos_left, false),
            PictureOption("u130_s5_p2_q1_o_4", "ke kanan", "", R.drawable.art_pos_right, false)
        )
    ),

    Exercise(
        id = "u130_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总之",
        targetPinyin = "zǒngzhī",
        targetTranslation = "singkatnya / intinya",
        correctAnswer = "singkatnya / intinya",
        audioToSpeak = "总之",
        pictureOptions = listOf(
            PictureOption("u130_s5_p2_q2_o_1", "singkatnya / intinya", "", R.drawable.art_work_clipboard, true),
            PictureOption("u130_s5_p2_q2_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u130_s5_p2_q2_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u130_s5_p2_q2_o_4", "bernyanyi", "", R.drawable.art_digi_music_sing, false)
        )
    ),

    Exercise(
        id = "u130_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s5_p2_q3_1", "涨", "zhǎng", "naik / meningkat"),
            MatchPairItem("u130_s5_p2_q3_2", "总之", "zǒngzhī", "singkatnya / intinya"),
            MatchPairItem("u130_s5_p2_q3_3", "河水", "héshuǐ", "air sungai"),
            MatchPairItem("u130_s5_p2_q3_4", "坚持", "jiānchí", "konsisten / tekun")
        )
    ),

    Exercise(
        id = "u130_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik / meningkat",
        sentenceWithBlank = "涨 (________)",
        targetHanzi = "涨",
        targetPinyin = "zhǎng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "涨"
    ),

    Exercise(
        id = "u130_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "singkatnya / intinya",
        sentenceWithBlank = "总之 (________)",
        targetHanzi = "总之",
        targetPinyin = "zǒngzhī",
        correctAnswer = "zongzhi",
        keyboardKeys = listOf("z", "o", "n", "g", "h", "i", "a", "e", "u", "b", "d", "j"),
        audioToSpeak = "总之"
    ),

    Exercise(
        id = "u130_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "连日 大雨 之后 河水 明显 涨 了 许多 请 远离 河岸",
        targetPinyin = "Liánrì dàyǔ zhīhòu héshuǐ míngxiǎn zhǎng le xǔduō qǐng yuǎnlí hé'àn",
        targetTranslation = "Setelah hujan deras berhari-hari, air sungai jelas naik tinggi, harap jauhi tepi sungai.",
        options = listOf(
            "Setelah hujan deras berhari-hari, air sungai jelas naik tinggi, harap jauhi tepi sungai.",
            "Setelah musim semi tiba, bunga sakura di taman kota bermekaran indah sekali.",
            "Setelah ujian selesai, seluruh mahasiswa merayakan dengan makan bersama di kantin.",
            "Setelah renovasi rampung, gedung perpustakaan dibuka kembali bagi masyarakat umum."
        ),
        correctAnswer = "Setelah hujan deras berhari-hari, air sungai jelas naik tinggi, harap jauhi tepi sungai.",
        audioToSpeak = "连日大雨之后河水明显涨了许多请远离河岸。"
    ),

    Exercise(
        id = "u130_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "总之 合理 饮食 加上 规律 锻炼 就是 最好 的 养生 之道",
        targetPinyin = "Zǒngzhī hélǐ yǐnshí jiāshang guīlǜ duànliàn jiùshì zuìhǎo de yǎngshēng zhīdào",
        targetTranslation = "Singkatnya, pola makan seimbang ditambah olahraga teratur adalah cara hidup sehat terbaik.",
        options = listOf(
            "Singkatnya, pola makan seimbang ditambah olahraga teratur adalah cara hidup sehat terbaik.",
            "Awalnya, kami hanya berencana berjalan kaki setengah jam mengelilingi danau.",
            "Sebaliknya, cuaca di wilayah pegunungan terasa jauh lebih sejuk daripada di kota.",
            "Selain itu, fasilitas kolam renang di pusat olahraga ini buka hingga pukul sembilan malam."
        ),
        correctAnswer = "Singkatnya, pola makan seimbang ditambah olahraga teratur adalah cara hidup sehat terbaik.",
        audioToSpeak = "总之合理饮食加上规律锻炼就是最好的养生之道。"
    ),

    Exercise(
        id = "u130_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "总之 健康 是 一切 幸福 生活 最 重要 的 基石",
        targetPinyin = "Zǒngzhī jiànkāng shì yíqiè xìngfú shēnghuó zuì zhòngyào de jīshí",
        targetTranslation = "Singkatnya, kesehatan adalah fondasi terpenting dari segala kehidupan yang bahagia.",
        sentenceWithBlank = "________, kesehatan adalah fondasi terpenting dari segala kehidupan yang bahagia.",
        options = listOf("Singkatnya", "Padatnya", "Pekatnya", "Tangguhnya"),
        correctAnswer = "Singkatnya",
        audioToSpeak = "总之健康是一切幸福生活最重要的基石。"
    ),

    Exercise(
        id = "u130_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berkat latihan teratur, stamina dan semangatnya meningkat pesat.",
        targetHanzi = "坚持 锻炼 后 精神 明显 涨 了",
        targetPinyin = "Jiānchí duànliàn hòu jīngshen míngxiǎn zhǎng le",
        wordChips = listOf("坚持:Jiānchí", "锻炼:duànliàn", "后:hòu", "精神:jīngshen", "明显:míngxiǎn", "涨:zhǎng", "了:le"),
        correctAnswer = "坚持,锻炼,后,精神,明显,涨,了",
        illustrationRes = 0,
        audioToSpeak = "坚持锻炼后精神明显涨了。"
    ),

    Exercise(
        id = "u130_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Intinya, menjaga kebiasaan baik setiap hari sangat bermanfaat bagi tubuh.",
        targetHanzi = "总之 坚持 好 习惯 最 重要",
        targetPinyin = "Zǒngzhī jiānchí hǎo xíguàn zuì zhòngyào",
        wordChips = listOf("总之:Zǒngzhī", "坚持:jiānchí", "好:hǎo", "习惯:xíguàn", "最:zuì", "重要:zhòngyào"),
        correctAnswer = "总之,坚持,好,习惯,最,重要",
        audioToSpeak = "总之坚持好习惯最重要。"
    )
)
