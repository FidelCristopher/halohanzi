package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 138 (New HSK 5) — Stage 1: 熬夜, 刺激, 根本, 捐
val bab138Stage1Part1Exercises = listOf(
    Exercise(
        id = "u138_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熬夜",
        targetPinyin = "áoyè",
        targetTranslation = "begadang",
        correctAnswer = "begadang",
        audioToSpeak = "熬夜",
        pictureOptions = listOf(
            PictureOption("u138_s1_p1_q1_o_1", "begadang", "", R.drawable.art_med_headache, true),
            PictureOption("u138_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u138_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s1_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u138_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刺激",
        targetPinyin = "cìjī",
        targetTranslation = "merangsang / mendebarkan",
        correctAnswer = "merangsang / mendebarkan",
        audioToSpeak = "刺激",
        pictureOptions = listOf(
            PictureOption("u138_s1_p1_q2_o_1", "merangsang / mendebarkan", "", R.drawable.art_sport_running, true),
            PictureOption("u138_s1_p1_q2_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u138_s1_p1_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u138_s1_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u138_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s1_p1_q3_1", "熬夜", "áoyè", "begadang"),
            MatchPairItem("u138_s1_p1_q3_2", "刺激", "cìjī", "mendebarkan / merangsang"),
            MatchPairItem("u138_s1_p1_q3_3", "健康", "jiànkāng", "kesehatan"),
            MatchPairItem("u138_s1_p1_q3_4", "运动", "yùndòng", "olahraga")
        )
    ),

    Exercise(
        id = "u138_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "begadang",
        sentenceWithBlank = "熬夜 (________)",
        targetHanzi = "熬夜",
        targetPinyin = "áoyè",
        correctAnswer = "aoye",
        keyboardKeys = listOf("a", "o", "y", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "熬夜"
    ),

    Exercise(
        id = "u138_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merangsang / mendebarkan",
        sentenceWithBlank = "刺激 (________)",
        targetHanzi = "刺激",
        targetPinyin = "cìjī",
        correctAnswer = "ciji",
        keyboardKeys = listOf("c", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "刺激"
    ),

    Exercise(
        id = "u138_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 还要 早起 去 果园 采摘 今晚 千万 别 熬夜 了",
        targetPinyin = "Míngtiān háiyào zǎoqǐ qù guǒyuán cǎizhāi jīnwǎn qiānwàn bié áoyè le",
        targetTranslation = "Besok masih harus bangun pagi pergi memetik buah di kebun, malam ini jangan sampai begadang.",
        options = listOf(
            "Besok masih harus bangun pagi pergi memetik buah di kebun, malam ini jangan sampai begadang.",
            "Minggu depan sekolah akan mengadakan pameran lukisan bertema alam di aula utama.",
            "Sore ini cuaca sangat cerah sehingga banyak anak bermain layang-layang di lapangan.",
            "Pagi tadi ibu membeli sayuran hijau segar dan buah persik manis di pasar tradisional."
        ),
        correctAnswer = "Besok masih harus bangun pagi pergi memetik buah di kebun, malam ini jangan sampai begadang.",
        audioToSpeak = "明天还要早起去果园采摘今晚千万别熬夜了。"
    ),

    Exercise(
        id = "u138_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 过山车 虽然 很 刺激 但 心脏 不好 的 人 不宜 尝试",
        targetPinyin = "Zuò guòshānchē suīrán hěn cìjī dàn xīnzàng bùhǎo de rén bùyí chángshì",
        targetTranslation = "Naik roller coaster memang sangat mendebarkan, tetapi orang yang lemah jantung sebaiknya tidak mencoba.",
        options = listOf(
            "Naik roller coaster memang sangat mendebarkan, tetapi orang yang lemah jantung sebaiknya tidak mencoba.",
            "Minum teh melati hangat di sore hari sangat membantu menenangkan pikiran setelah bekerja.",
            "Berjalan santai di bawah pepohonan rindang membuat suasana hati terasa jauh lebih nyaman.",
            "Menanam bunga matahari di teras depan membuat rumah tampak lebih cerah dan asri."
        ),
        correctAnswer = "Naik roller coaster memang sangat mendebarkan, tetapi orang yang lemah jantung sebaiknya tidak mencoba.",
        audioToSpeak = "坐过山车虽然很刺激但心脏不好的人不宜尝试。"
    ),

    Exercise(
        id = "u138_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经常 熬夜 加班 会 让 人 白天 精神 萎靡 效率 下降",
        targetPinyin = "Jīngcháng áoyè jiābān huì ràng rén báitiān jīngshén wěimǐ xiàolǜ xiàjiàng",
        targetTranslation = "Sering begadang lembur membuat seseorang lesu di siang hari dan efisiensinya menurun.",
        sentenceWithBlank = "Sering ________ lembur membuat seseorang lesu di siang hari dan efisiensinya menurun.",
        options = listOf("begadang", "menanam", "memeluk", "menyumbang"),
        correctAnswer = "begadang",
        audioToSpeak = "经常熬夜加班会让人白天精神萎靡效率下降。"
    ),

    Exercise(
        id = "u138_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga arung jeram di sungai pegunungan terasa sangat mendebarkan.",
        targetHanzi = "山区 漂流 运动 既 好玩 又 刺激",
        targetPinyin = "Shānqū piāoliú yùndòng jì hǎowán yòu cìjī",
        wordChips = listOf("山区:Shānqū", "漂流:piāoliú", "运动:yùndòng", "既:jì", "好玩:hǎowán", "又:yòu", "刺激:cìjī"),
        correctAnswer = "山区,漂流,运动,既,好玩,又,刺激",
        illustrationRes = 0,
        audioToSpeak = "山区漂流运动既好玩又刺激。"
    ),

    Exercise(
        id = "u138_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi menjaga kesehatan, usahakan jangan sering begadang.",
        targetHanzi = "为了 身体 健康 尽量 少 熬夜",
        targetPinyin = "Wèile shēntǐ jiànkāng jǐnliàng shǎo áoyè",
        wordChips = listOf("为了:Wèile", "身体:shēntǐ", "健康:jiànkāng", "尽量:jǐnliàng", "少:shǎo", "熬夜:áoyè"),
        correctAnswer = "为了,身体,健康,尽量,少,熬夜",
        audioToSpeak = "为了身体健康尽量少熬夜。"
    )
)

val bab138Stage1Part2Exercises = listOf(
    Exercise(
        id = "u138_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根本",
        targetPinyin = "gēnběn",
        targetTranslation = "mendasar / sama sekali",
        correctAnswer = "mendasar / sama sekali",
        audioToSpeak = "根本",
        pictureOptions = listOf(
            PictureOption("u138_s1_p2_q1_o_1", "mendasar / sama sekali", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u138_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u138_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s1_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u138_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捐",
        targetPinyin = "juān",
        targetTranslation = "menyumbang / mendonasikan",
        correctAnswer = "menyumbang / mendonasikan",
        audioToSpeak = "捐",
        pictureOptions = listOf(
            PictureOption("u138_s1_p2_q2_o_1", "menyumbang / mendonasikan", "", R.drawable.art_etq_gift, true),
            PictureOption("u138_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u138_s1_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u138_s1_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u138_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s1_p2_q3_1", "根本", "gēnběn", "mendasar / sama sekali"),
            MatchPairItem("u138_s1_p2_q3_2", "捐", "juān", "menyumbang"),
            MatchPairItem("u138_s1_p2_q3_3", "树苗", "shùmiáo", "bibit pohon"),
            MatchPairItem("u138_s1_p2_q3_4", "原因", "yuányīn", "penyebab")
        )
    ),

    Exercise(
        id = "u138_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendasar / sama sekali",
        sentenceWithBlank = "根本 (________)",
        targetHanzi = "根本",
        targetPinyin = "gēnběn",
        correctAnswer = "genben",
        keyboardKeys = listOf("g", "e", "n", "b", "a", "i", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "根本"
    ),

    Exercise(
        id = "u138_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyumbang / mendonasikan",
        sentenceWithBlank = "捐 (________)",
        targetHanzi = "捐",
        targetPinyin = "juān",
        correctAnswer = "juan",
        keyboardKeys = listOf("j", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "捐"
    ),

    Exercise(
        id = "u138_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 森林 植被 是 改善 当地 生态 的 根本 办法",
        targetPinyin = "Bǎohù sēnlín zhíbèi shì gǎishàn dāngdì shēngtài de gēnběn bànfǎ",
        targetTranslation = "Melindungi vegetasi hutan adalah cara mendasar untuk memperbaiki ekologi setempat.",
        options = listOf(
            "Melindungi vegetasi hutan adalah cara mendasar untuk memperbaiki ekologi setempat.",
            "Membeli tiket kereta secara daring jauh lebih praktis daripada antre di loket.",
            "Menyimpan bahan makanan segar di kulkas membantu menjaga rasanya tetap enak.",
            "Mengikuti kelas olahraga sore membantu menjaga kebugaran tubuh setiap pekan."
        ),
        correctAnswer = "Melindungi vegetasi hutan adalah cara mendasar untuk memperbaiki ekologi setempat.",
        audioToSpeak = "保护森林植被是改善当地生态的根本办法。"
    ),

    Exercise(
        id = "u138_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 爱心 人士 为 偏远 山区 捐 了 几 千 棵 树苗",
        targetPinyin = "Hěnduō àixīn rénshì wèi piānyuǎn shānqū juān le jǐ qiān kē shùmiáo",
        targetTranslation = "Banyak dermawan menyumbangkan beberapa ribu bibit pohon untuk daerah pegunungan terpencil.",
        options = listOf(
            "Banyak dermawan menyumbangkan beberapa ribu bibit pohon untuk daerah pegunungan terpencil.",
            "Banyak wisatawan mengambil foto matahari terbit dari puncak bukit pagi tadi.",
            "Banyak pelajar berkumpul di perpustakaan daerah untuk mempersiapkan ujian akhir.",
            "Banyak keluarga memilih piknik santai di tepi danau saat hari libur nasional."
        ),
        correctAnswer = "Banyak dermawan menyumbangkan beberapa ribu bibit pohon untuk daerah pegunungan terpencil.",
        audioToSpeak = "很多爱心人士为偏远山区捐了几千棵树苗。"
    ),

    Exercise(
        id = "u138_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 种 植物 很 怕 晒 根本 不能 放 在 烈日 下",
        targetPinyin = "Zhè zhǒng zhíwù hěn pà shài gēnběn bùnéng fàng zài lièrì xià",
        targetTranslation = "Tanaman ini sangat tidak tahan panas, sama sekali tidak boleh ditaruh di bawah terik matahari.",
        sentenceWithBlank = "Tanaman ini sangat tidak tahan panas, ________ tidak boleh ditaruh di bawah terik matahari.",
        options = listOf("sama sekali", "kemudian", "begitu", "asing"),
        correctAnswer = "sama sekali",
        audioToSpeak = "这种植物很怕晒根本不能放在烈日下。"
    ),

    Exercise(
        id = "u138_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia menyumbangkan seluruh buku cerita lamanya ke perpustakaan desa.",
        targetHanzi = "她 把 旧 书 捐 给 了 乡村 图书馆",
        targetPinyin = "Tā bǎ jiù shū juān gěi le xiāngcūn túshūguǎn",
        wordChips = listOf("她:Tā", "把:bǎ", "旧:jiù", "书:shū", "捐:juān", "给:gěi", "了:le", "乡村:xiāngcūn", "图书馆:túshūguǎn"),
        correctAnswer = "她,把,旧,书,捐,给,了,乡村,图书馆",
        illustrationRes = 0,
        audioToSpeak = "她把旧书捐给了乡村图书馆。"
    ),

    Exercise(
        id = "u138_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah ini harus diselesaikan secara mendasar dari akarnya.",
        targetHanzi = "这 个 问题 要 从 根本 上 解决",
        targetPinyin = "Zhè gè wèntí yào cóng gēnběn shàng jiějué",
        wordChips = listOf("这:Zhè", "个:gè", "问题:wèntí", "要:yào", "从:cóng", "根本:gēnběn", "上:shàng", "解决:jiějué"),
        correctAnswer = "这,个,问题,要,从,根本,上,解决",
        audioToSpeak = "这个问题要从根本上解决。"
    )
)
