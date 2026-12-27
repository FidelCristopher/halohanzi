package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage1Part1Exercises = listOf(
    Exercise(
        id = "u170_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本",
        targetPinyin = "běn",
        targetTranslation = "buku / asal",
        correctAnswer = "buku / asal",
        audioToSpeak = "本",
        pictureOptions = listOf(
            PictureOption("u170_s1_p1_opt1_1", "buku / asal", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u170_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u170_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u170_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超出",
        targetPinyin = "chāochū",
        targetTranslation = "melampaui / melebihi",
        correctAnswer = "melampaui / melebihi",
        audioToSpeak = "超出",
        pictureOptions = listOf(
            PictureOption("u170_s1_p1_opt2_1", "melampaui / melebihi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u170_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u170_s1_p1_opt2_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u170_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u170_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s1_p1_m3_1", "本", "běn", "buku / asal"),
            MatchPairItem("u170_s1_p1_m3_2", "超出", "chāochū", "melampaui / melebihi"),
            MatchPairItem("u170_s1_p1_m3_3", "出版", "chūbǎn", "menerbitkan"),
            MatchPairItem("u170_s1_p1_m3_4", "出席", "chūxí", "menghadiri")
        )
    ),

    Exercise(
        id = "u170_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku / asal",
        sentenceWithBlank = "本 (________)",
        targetHanzi = "本",
        targetPinyin = "běn",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "本"
    ),

    Exercise(
        id = "u170_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melampaui / melebihi",
        sentenceWithBlank = "超出 (________)",
        targetHanzi = "超出",
        targetPinyin = "chāochū",
        correctAnswer = "chaochu",
        keyboardKeys = listOf("c", "h", "a", "o", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "超出"
    ),

    Exercise(
        id = "u170_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 新 杂志 在 书店 里 卖 得 特别 好 。",
        targetPinyin = "Zhè běn xīn zázhì zài shūdiàn lǐ mài de tèbié hǎo .",
        targetTranslation = "Majalah baru ini laris manis di toko buku.",
        correctAnswer = "Majalah baru ini laris manis di toko buku.",
        audioToSpeak = "这本新杂志在书店里卖得特别好。",
        options = listOf(
            "Majalah baru ini laris manis di toko buku.",
            "Jumlah penonton siaran langsung malam ini melebihi perkiraan.",
            "Novel terbarunya akan diterbitkan bulan depan.",
            "Para wartawan menghadiri konferensi pers pagi ini."
        )
    ),

    Exercise(
        id = "u170_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 的 报名 人数 远远 超出 了 我们 的 预期 。",
        targetPinyin = "Jīntiān de bàomíng rénshù yuǎnyuǎn chāochū le wǒmen de yùqī .",
        targetTranslation = "Jumlah pendaftar hari ini jauh melampaui perkiraan kami.",
        correctAnswer = "Jumlah pendaftar hari ini jauh melampaui perkiraan kami.",
        illustrationRes = 0,
        audioToSpeak = "今天的报名人数远远超出了我们的预期。",
        options = listOf(
            "Jumlah pendaftar hari ini jauh melampaui perkiraan kami.",
            "Tolong ambilkan buku catatan di atas meja itu.",
            "Perusahaan penerbitan ini mencetak banyak buku anak.",
            "Ia tidak bisa menghadiri rapat karena sedang sakit."
        )
    ),

    Exercise(
        id = "u170_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya baru saja membeli sebuah buku tentang wawancara berita.",
        targetHanzi = "我 刚 买 了 一 本 关于 新闻 采访 的 书 。",
        targetPinyin = "Wǒ gāng mǎi le yì běn guānyú xīnwén cǎifǎng de shū .",
        wordChips = listOf("我:Wǒ", "刚:gāng", "买:mǎi", "了:le", "一:yì", "本:běn", "关于:guānyú", "新闻:xīnwén", "采访:cǎifǎng", "的:de", "书:shū", "。:."),
        correctAnswer = "我,刚,买,了,一,本,关于,新闻,采访,的,书,。",
        illustrationRes = 0,
        audioToSpeak = "我刚买了一本关于新闻采访的书。"
    ),

    Exercise(
        id = "u170_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biaya proyek ini tidak melampaui anggaran.",
        targetHanzi = "这个 项目 的 花费 没有 超出 预算 。",
        targetPinyin = "Zhège xiàngmù de huāfèi méiyǒu chāochū yùsuàn .",
        wordChips = listOf("这个:Zhège", "项目:xiàngmù", "的:de", "花费:huāfèi", "没有:méiyǒu", "超出:chāochū", "预算:yùsuàn", "。:."),
        correctAnswer = "这个,项目,的,花费,没有,超出,预算,。",
        audioToSpeak = "这个项目的花费没有超出预算。"
    ),

    Exercise(
        id = "u170_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menurutmu sampul buku ini bagus tidak?",
        targetHanzi = "你 觉得 这 本 书 的 封面 好看 吗 ？",
        targetPinyin = "Nǐ juéde zhè běn shū de fēngmiàn hǎokàn ma ?",
        wordChips = listOf("你:Nǐ", "觉得:juéde", "这:zhè", "本:běn", "书:shū", "的:de", "封面:fēngmiàn", "好看:hǎokàn", "吗:ma", "？:?"),
        correctAnswer = "你,觉得,这,本,书,的,封面,好看,吗,？",
        audioToSpeak = "你觉得这本书的封面好看吗？"
    )
)

val bab170Stage1Part2Exercises = listOf(
    Exercise(
        id = "u170_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出版",
        targetPinyin = "chūbǎn",
        targetTranslation = "menerbitkan",
        correctAnswer = "menerbitkan",
        audioToSpeak = "出版",
        pictureOptions = listOf(
            PictureOption("u170_s1_p2_opt1_1", "menerbitkan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u170_s1_p2_opt1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s1_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u170_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u170_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出席",
        targetPinyin = "chūxí",
        targetTranslation = "menghadiri",
        correctAnswer = "menghadiri",
        audioToSpeak = "出席",
        pictureOptions = listOf(
            PictureOption("u170_s1_p2_opt2_1", "menghadiri", "", R.drawable.art_etq_bow, true),
            PictureOption("u170_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u170_s1_p2_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u170_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s1_p2_m3_1", "本", "běn", "buku / asal"),
            MatchPairItem("u170_s1_p2_m3_2", "超出", "chāochū", "melampaui / melebihi"),
            MatchPairItem("u170_s1_p2_m3_3", "出版", "chūbǎn", "menerbitkan"),
            MatchPairItem("u170_s1_p2_m3_4", "出席", "chūxí", "menghadiri")
        )
    ),

    Exercise(
        id = "u170_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerbitkan",
        sentenceWithBlank = "出版 (________)",
        targetHanzi = "出版",
        targetPinyin = "chūbǎn",
        correctAnswer = "chuban",
        keyboardKeys = listOf("c", "h", "u", "b", "a", "n", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "出版"
    ),

    Exercise(
        id = "u170_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadiri",
        sentenceWithBlank = "出席 (________)",
        targetHanzi = "出席",
        targetPinyin = "chūxí",
        correctAnswer = "chuxi",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "出席"
    ),

    Exercise(
        id = "u170_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 作家 的 新 作品 明年 春天 正式 出版 。",
        targetPinyin = "Zhè wèi zuòjiā de xīn zuòpǐn míngnián chūntiān zhèngshì chūbǎn .",
        targetTranslation = "Karya baru penulis ini akan resmi diterbitkan musim semi tahun depan.",
        correctAnswer = "Karya baru penulis ini akan resmi diterbitkan musim semi tahun depan.",
        audioToSpeak = "这位作家的新作品明年春天正式出版。",
        options = listOf(
            "Karya baru penulis ini akan resmi diterbitkan musim semi tahun depan.",
            "Banyak tokoh masyarakat menghadiri acara pembukaan pameran.",
            "Harga buku ini jauh melampaui anggaran belanja saya.",
            "Saya meminjam dua buku sejarah dari perpustakaan."
        )
    ),

    Exercise(
        id = "u170_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "各 家 媒体 的 记者 都 出席 了 这 次 发布会 。",
        targetPinyin = "Gè jiā méitǐ de jìzhě dōu chūxí le zhè cì fābùhuì .",
        targetTranslation = "Wartawan dari berbagai media menghadiri konferensi pers ini.",
        correctAnswer = "Wartawan dari berbagai media menghadiri konferensi pers ini.",
        illustrationRes = 0,
        audioToSpeak = "各家媒体的记者都出席了这次发布会。",
        options = listOf(
            "Wartawan dari berbagai media menghadiri konferensi pers ini.",
            "Buku panduan wisata itu sudah diterbitkan ulang.",
            "Jumlah peserta melebihi kapasitas ruangan ini.",
            "Saya membaca majalah ini sambil minum kopi."
        )
    ),

    Exercise(
        id = "u170_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kabarnya otobiografinya sudah diterbitkan.",
        targetHanzi = "听说 他 的 自传 已经 出版 了 。",
        targetPinyin = "Tīngshuō tā de zìzhuàn yǐjīng chūbǎn le .",
        wordChips = listOf("听说:Tīngshuō", "他:tā", "的:de", "自传:zìzhuàn", "已经:yǐjīng", "出版:chūbǎn", "了:le", "。:."),
        correctAnswer = "听说,他,的,自传,已经,出版,了,。",
        illustrationRes = 0,
        audioToSpeak = "听说他的自传已经出版了。"
    ),

    Exercise(
        id = "u170_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih banyak semuanya sudah meluangkan waktu menghadiri acara hari ini.",
        targetHanzi = "非常 感谢 大家 抽空 出席 今天 的 活动 。",
        targetPinyin = "Fēicháng gǎnxiè dàjiā chōukòng chūxí jīntiān de huódòng .",
        wordChips = listOf("非常:Fēicháng", "感谢:gǎnxiè", "大家:dàjiā", "抽空:chōukòng", "出席:chūxí", "今天:jīntiān", "的:de", "活动:huódòng", "。:."),
        correctAnswer = "非常,感谢,大家,抽空,出席,今天,的,活动,。",
        audioToSpeak = "非常感谢大家抽空出席今天的活动。"
    ),

    Exercise(
        id = "u170_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau lancar, seri buku ini bulan depan sudah bisa terbit.",
        targetHanzi = "如果 顺利 的话 ， 这 套 书 下个月 就 能 出版 。",
        targetPinyin = "Rúguǒ shùnlì dehuà , zhè tào shū xiàgèyuè jiù néng chūbǎn .",
        wordChips = listOf("如果:Rúguǒ", "顺利:shùnlì", "的话:dehuà", "，:,", "这:zhè", "套:tào", "书:shū", "下个月:xiàgèyuè", "就:jiù", "能:néng", "出版:chūbǎn", "。:."),
        correctAnswer = "如果,顺利,的话,，,这,套,书,下个月,就,能,出版,。",
        audioToSpeak = "如果顺利的话，这套书下个月就能出版。"
    )
)
