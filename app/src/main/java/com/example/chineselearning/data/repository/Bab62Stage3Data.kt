package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage3Part1Exercises = listOf(
    Exercise(
        id = "u62_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高考",
        targetPinyin = "gāokǎo",
        targetTranslation = "ujian masuk univ",
        correctAnswer = "ujian masuk univ",
        audioToSpeak = "高考",
        pictureOptions = listOf(
            PictureOption("u62_s3_p1_opt1_1", "ujian masuk univ", "", R.drawable.art_edu_school, true),
            PictureOption("u62_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u62_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u62_s3_p1_opt1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u62_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para siswa kelas tiga SMA sedang giat mempersiapkan ujian masuk universitas.",
        targetHanzi = "高三 学生 正在 认真 准备 高考",
        targetPinyin = "Gāosān xuésheng zhèngzài rènzhēn zhǔnbèi gāokǎo",
        wordChips = listOf("高三:Gāosān", "学生:xuésheng", "正在:zhèngzài", "认真:rènzhēn", "准备:zhǔnbèi", "高考:gāokǎo"),
        correctAnswer = "高三,学生,正在,认真,准备,高考",
        audioToSpeak = "高三学生正在认真准备高考。"
    ),

    Exercise(
        id = "u62_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s3_p1_m3_1", "高考", "gāokǎo", "ujian masuk universitas"),
            MatchPairItem("u62_s3_p1_m3_2", "路过", "lùguò", "melewati / lewat"),
            MatchPairItem("u62_s3_p1_m3_3", "书店", "shūdiàn", "toko buku"),
            MatchPairItem("u62_s3_p1_m3_4", "理想", "lǐxiǎng", "impian ideal")
        )
    ),

    Exercise(
        id = "u62_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ujian masuk perguruan tinggi",
        sentenceWithBlank = "高考 (________)",
        targetHanzi = "高考",
        targetPinyin = "gāokǎo",
        correctAnswer = "gaokao",
        keyboardKeys = listOf("g", "a", "o", "k", "e", "i", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "高考"
    ),

    Exercise(
        id = "u62_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepulang sekolah saya melewati toko buku dan membeli kamus baru.",
        targetHanzi = "放学 路过 书店 时 我 买了 新 词典",
        targetPinyin = "Fàngxué lùguò shūdiàn shí wǒ mǎile xīn cídiǎn",
        wordChips = listOf("放学:Fàngxué", "路过:lùguò", "书店:shūdiàn", "时:shí", "我:wǒ", "买了:mǎile", "新:xīn", "词典:cídiǎn"),
        correctAnswer = "放学,路过,书店,时,我,买了,新,词典",
        illustrationRes = 0,
        audioToSpeak = "放学路过书店时，我买了新词典。"
    ),

    Exercise(
        id = "u62_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每年 六月 许多 中国 学生 参加 高考",
        targetPinyin = "Měinián liùyuè xǔduō Zhōngguó xuésheng cānjiā gāokǎo",
        targetTranslation = "Setiap bulan Juni jutaan pelajar Tiongkok mengikuti ujian Gaokao.",
        correctAnswer = "Měinián liùyuè xǔduō Zhōngguó xuésheng cānjiā gāokǎo\n每年 六月 许多 中国 学生 参加 高考",
        options = listOf(
            "Měinián liùyuè xǔduō Zhōngguó xuésheng cānjiā gāokǎo\n每年 六月 许多 中国 学生 参加 高考",
            "Měinián qiūtiān xǔduō yóukè qiánwǎng Xiāngshān kàn hóngyè\n每年 秋天 许多 游客 前往 香山 看 红叶",
            "Měitiān zǎochen xǔduō shìmín láidào gōngyuán liàn pǎobù\n每天 早晨 许多 市民 来到 公园 练 跑步"
        ),
        audioToSpeak = "每年六月许多中国学生参加高考。"
    ),

    Exercise(
        id = "u62_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路过",
        targetPinyin = "lùguò",
        targetTranslation = "melewati",
        correctAnswer = "melewati",
        audioToSpeak = "路过",
        pictureOptions = listOf(
            PictureOption("u62_s3_p1_opt7_1", "melewati", "", R.drawable.art_sport_running, true),
            PictureOption("u62_s3_p1_opt7_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u62_s3_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u62_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u62_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lewat / melewati",
        sentenceWithBlank = "路过 (________)",
        targetHanzi = "路过",
        targetPinyin = "lùguò",
        correctAnswer = "luguo",
        keyboardKeys = listOf("l", "u", "g", "o", "a", "e", "i", "b", "d", "h", "j", "m"),
        audioToSpeak = "路过"
    ),

    Exercise(
        id = "u62_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bus ini melewati gerbang utama perpustakaan kota.",
        targetHanzi = "这路 公交车 路过 市 图书馆 门口",
        targetPinyin = "Zhèlù gōngjiāochē lùguò shì túshūguǎn ménkǒu",
        wordChips = listOf("这路:Zhèlù", "公交车:gōngjiāochē", "路过:lùguò", "市:shì", "图书馆:túshūguǎn", "门口:ménkǒu"),
        correctAnswer = "这路,公交车,路过,市,图书馆,门口",
        audioToSpeak = "这路公交车路过市图书馆门口。"
    ),

    Exercise(
        id = "u62_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s3_p1_m10_1", "高考", "gāokǎo", "ujian masuk univ"),
            MatchPairItem("u62_s3_p1_m10_2", "路过", "lùguò", "melewati"),
            MatchPairItem("u62_s3_p1_m10_3", "词典", "cídiǎn", "kamus"),
            MatchPairItem("u62_s3_p1_m10_4", "图书馆", "túshūguǎn", "perpustakaan")
        )
    )
)

val bab62Stage3Part2Exercises = listOf(
    Exercise(
        id = "u62_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试题",
        targetPinyin = "shìtí",
        targetTranslation = "soal ujian",
        correctAnswer = "soal ujian",
        audioToSpeak = "试题",
        pictureOptions = listOf(
            PictureOption("u62_s3_p2_opt1_1", "soal ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s3_p2_opt1_2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u62_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u62_s3_p2_opt1_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u62_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal ujian kali ini tingkat kesulitannya sangat proporsional.",
        targetHanzi = "这次 考试 的 试题 难度 非常 合适",
        targetPinyin = "Zhècì kǎoshì de shìtí nándù fēicháng héshì",
        wordChips = listOf("这次:Zhècì", "考试:kǎoshì", "的:de", "试题:shìtí", "难度:nándù", "非常:fēicháng", "合适:héshì"),
        correctAnswer = "这次,考试,的,试题,难度,非常,合适",
        audioToSpeak = "这次考试的试题难度非常合适。"
    ),

    Exercise(
        id = "u62_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s3_p2_m3_1", "试题", "shìtí", "soal ujian"),
            MatchPairItem("u62_s3_p2_m3_2", "顺便", "shùnbiàn", "sekalian / sambil lalu"),
            MatchPairItem("u62_s3_p2_m3_3", "难度", "nándù", "tingkat kesulitan"),
            MatchPairItem("u62_s3_p2_m3_4", "邮局", "yóujú", "kantor pos")
        )
    ),

    Exercise(
        id = "u62_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "soal ujian",
        sentenceWithBlank = "试题 (________)",
        targetHanzi = "试题",
        targetPinyin = "shìtí",
        correctAnswer = "shiti",
        keyboardKeys = listOf("s", "h", "i", "t", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "试题"
    ),

    Exercise(
        id = "u62_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau kamu pergi ke perpustakaan, tolong sekalian kembalikan buku ini.",
        targetHanzi = "你 去 图书馆 时 顺便 帮 我 还 书",
        targetPinyin = "Nǐ qù túshūguǎn shí shùnbiàn bāng wǒ huán shū",
        wordChips = listOf("你:Nǐ", "去:qù", "图书馆:túshūguǎn", "时:shí", "顺便:shùnbiàn", "帮:bāng", "我:wǒ", "还:huán", "书:shū"),
        correctAnswer = "你,去,图书馆,时,顺便,帮,我,还,书",
        illustrationRes = 0,
        audioToSpeak = "你去图书馆时顺便帮我还书。"
    ),

    Exercise(
        id = "u62_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下班 回家 路上 她 顺便 买了 新鲜 水果",
        targetPinyin = "Xiàbān huíjiā lùshang tā shùnbiàn mǎile xīnxiān shuǐguǒ",
        targetTranslation = "Menjelang pulang kerja dia sekalian membeli buah segar di pasar.",
        correctAnswer = "Xiàbān huíjiā lùshang tā shùnbiàn mǎile xīnxiān shuǐguǒ\n下班 回家 路上 她 顺便 买了 新鲜 水果",
        options = listOf(
            "Xiàbān huíjiā lùshang tā shùnbiàn mǎile xīnxiān shuǐguǒ\n下班 回家 路上 她 顺便 买了 新鲜 水果",
            "Zhōumò fàngjià qījiān wǒmen yìqǐ qùle měilì hǎibiān\n周末 放假 期间 我们 一起 去了 美丽 海边",
            "Jīntiān zǎochen jiàoshì lǐ dàjiā rènzhēn lǎngdú kèwén\n今天 早晨 教室 里 大家 认真 朗读 课文"
        ),
        audioToSpeak = "下班回家路上，她顺便买了新鲜水果。"
    ),

    Exercise(
        id = "u62_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺便",
        targetPinyin = "shùnbiàn",
        targetTranslation = "sekalian",
        correctAnswer = "sekalian",
        audioToSpeak = "顺便",
        pictureOptions = listOf(
            PictureOption("u62_s3_p2_opt7_1", "sekalian", "", R.drawable.art_two_friends, true),
            PictureOption("u62_s3_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u62_s3_p2_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u62_s3_p2_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u62_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekalian / sambil lalu",
        sentenceWithBlank = "顺便 (________)",
        targetHanzi = "顺便",
        targetPinyin = "shùnbiàn",
        correctAnswer = "shunbian",
        keyboardKeys = listOf("s", "h", "u", "n", "b", "i", "a", "e", "o", "d", "g", "j"),
        audioToSpeak = "顺便"
    ),

    Exercise(
        id = "u62_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berlatih mengerjakan soal ujian tahun lalu membantu memahami pola ujian.",
        targetHanzi = "练习 历年 试题 有助于 熟悉 考试 规律",
        targetPinyin = "Liànxí lìnián shìtí yǒuzhùyú shúxi kǎoshì guīlǜ",
        wordChips = listOf("练习:Liànxí", "历年:lìnián", "试题:shìtí", "有助于:yǒuzhùyú", "熟悉:shúxi", "考试:kǎoshì", "规律:guīlǜ"),
        correctAnswer = "练习,历年,试题,有助于,熟悉,考试,规律",
        audioToSpeak = "练习历年试题有助于熟悉考试规律。"
    ),

    Exercise(
        id = "u62_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s3_p2_m10_1", "高考", "gāokǎo", "ujian masuk univ"),
            MatchPairItem("u62_s3_p2_m10_2", "路过", "lùguò", "melewati"),
            MatchPairItem("u62_s3_p2_m10_3", "试题", "shìtí", "soal ujian"),
            MatchPairItem("u62_s3_p2_m10_4", "顺便", "shùnbiàn", "sekalian")
        )
    )
)
