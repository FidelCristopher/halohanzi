package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage1Part1Exercises = listOf(
    Exercise(
        id = "u175_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背景",
        targetPinyin = "bèijǐng",
        targetTranslation = "latar belakang",
        correctAnswer = "latar belakang",
        audioToSpeak = "背景",
        pictureOptions = listOf(
            PictureOption("u175_s1_p1_opt1_1", "latar belakang", "", R.drawable.art_hobby_painting, true),
            PictureOption("u175_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u175_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u175_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高档",
        targetPinyin = "gāodàng",
        targetTranslation = "mewah / kelas atas",
        correctAnswer = "mewah / kelas atas",
        audioToSpeak = "高档",
        pictureOptions = listOf(
            PictureOption("u175_s1_p1_opt2_1", "mewah / kelas atas", "", R.drawable.art_food_restaurant, true),
            PictureOption("u175_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u175_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u175_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u175_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s1_p1_m3_1", "背景", "bèijǐng", "latar belakang"),
            MatchPairItem("u175_s1_p1_m3_2", "高档", "gāodàng", "mewah / kelas atas"),
            MatchPairItem("u175_s1_p1_m3_3", "格外", "géwài", "sangat / luar biasa"),
            MatchPairItem("u175_s1_p1_m3_4", "海外", "hǎiwài", "luar negeri / seberang laut")
        )
    ),

    Exercise(
        id = "u175_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "latar belakang",
        sentenceWithBlank = "背景 (________)",
        targetHanzi = "背景",
        targetPinyin = "bèijǐng",
        correctAnswer = "beijing",
        keyboardKeys = listOf("b", "e", "i", "j", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "背景"
    ),

    Exercise(
        id = "u175_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewah / kelas atas",
        sentenceWithBlank = "高档 (________)",
        targetHanzi = "高档",
        targetPinyin = "gāodàng",
        correctAnswer = "gaodang",
        keyboardKeys = listOf("g", "a", "o", "d", "n", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "高档"
    ),

    Exercise(
        id = "u175_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "了解 历史 背景 能 帮 你 更 好 地 理解 这 座 城 。",
        targetPinyin = "Liǎojiě lìshǐ bèijǐng néng bāng nǐ gèng hǎo de lǐjiě zhè zuò chéng .",
        targetTranslation = "Memahami latar belakang sejarah bisa membantumu lebih mengenal kota ini.",
        correctAnswer = "Memahami latar belakang sejarah bisa membantumu lebih mengenal kota ini.",
        audioToSpeak = "了解历史背景能帮你更好地理解这座城。",
        options = listOf(
            "Memahami latar belakang sejarah bisa membantumu lebih mengenal kota ini.",
            "Restoran mewah di tepi sungai itu pemandangannya indah.",
            "Udara di pegunungan pagi ini terasa luar biasa segar.",
            "Banyak mahasiswa melanjutkan studi ke luar negeri."
        )
    ),

    Exercise(
        id = "u175_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 条 商业街 上 有 不少 高档 酒店 和 餐厅 。",
        targetPinyin = "Zhè tiáo shāngyèjiē shàng yǒu bùshǎo gāodàng jiǔdiàn hé cāntīng .",
        targetTranslation = "Di jalan komersial ini terdapat cukup banyak hotel dan restoran kelas atas.",
        correctAnswer = "Di jalan komersial ini terdapat cukup banyak hotel dan restoran kelas atas.",
        illustrationRes = 0,
        audioToSpeak = "这条商业街上有不少高档酒店和餐厅。",
        options = listOf(
            "Di jalan komersial ini terdapat cukup banyak hotel dan restoran kelas atas.",
            "Foto ini latar belakangnya adalah pantai saat matahari terbenam.",
            "Malam ini bulan purnama tampak luar biasa terang.",
            "Produk buatan lokal ini juga laris di pasar luar negeri."
        )
    ),

    Exercise(
        id = "u175_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anggota tim berasal dari latar belakang budaya yang berbeda-beda.",
        targetHanzi = "团队 成员 来自 不同 的 文化 背景 。",
        targetPinyin = "Tuánduì chéngyuán láizì bùtóng de wénhuà bèijǐng .",
        wordChips = listOf("团队:Tuánduì", "成员:chéngyuán", "来自:láizì", "不同:bùtóng", "的:de", "文化:wénhuà", "背景:bèijǐng", "。:."),
        correctAnswer = "团队,成员,来自,不同,的,文化,背景,。",
        illustrationRes = 0,
        audioToSpeak = "团队成员来自不同的文化背景。"
    ),

    Exercise(
        id = "u175_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mal ini terutama menjual pakaian kelas atas.",
        targetHanzi = "这 家 商场 主要 卖 高档 服装 。",
        targetPinyin = "Zhè jiā shāngchǎng zhǔyào mài gāodàng fúzhuāng .",
        wordChips = listOf("这:Zhè", "家:jiā", "商场:shāngchǎng", "主要:zhǔyào", "卖:mài", "高档:gāodàng", "服装:fúzhuāng", "。:."),
        correctAnswer = "这,家,商场,主要,卖,高档,服装,。",
        audioToSpeak = "这家商场主要卖高档服装。"
    ),

    Exercise(
        id = "u175_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berfoto bersama dengan latar belakang gunung bersalju.",
        targetHanzi = "我们 以 雪山 为 背景 拍 了 一 张 合影 。",
        targetPinyin = "Wǒmen yǐ xuěshān wéi bèijǐng pāi le yì zhāng héyǐng .",
        wordChips = listOf("我们:Wǒmen", "以:yǐ", "雪山:xuěshān", "为:wéi", "背景:bèijǐng", "拍:pāi", "了:le", "一:yì", "张:zhāng", "合影:héyǐng", "。:."),
        correctAnswer = "我们,以,雪山,为,背景,拍,了,一,张,合影,。",
        audioToSpeak = "我们以雪山为背景拍了一张合影。"
    )
)

val bab175Stage1Part2Exercises = listOf(
    Exercise(
        id = "u175_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "格外",
        targetPinyin = "géwài",
        targetTranslation = "sangat / luar biasa",
        correctAnswer = "sangat / luar biasa",
        audioToSpeak = "格外",
        pictureOptions = listOf(
            PictureOption("u175_s1_p2_opt1_1", "sangat / luar biasa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u175_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u175_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u175_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u175_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海外",
        targetPinyin = "hǎiwài",
        targetTranslation = "luar negeri / seberang laut",
        correctAnswer = "luar negeri / seberang laut",
        audioToSpeak = "海外",
        pictureOptions = listOf(
            PictureOption("u175_s1_p2_opt2_1", "luar negeri / seberang laut", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u175_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u175_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u175_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s1_p2_m3_1", "背景", "bèijǐng", "latar belakang"),
            MatchPairItem("u175_s1_p2_m3_2", "高档", "gāodàng", "mewah / kelas atas"),
            MatchPairItem("u175_s1_p2_m3_3", "格外", "géwài", "sangat / luar biasa"),
            MatchPairItem("u175_s1_p2_m3_4", "海外", "hǎiwài", "luar negeri / seberang laut")
        )
    ),

    Exercise(
        id = "u175_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat / luar biasa",
        sentenceWithBlank = "格外 (________)",
        targetHanzi = "格外",
        targetPinyin = "géwài",
        correctAnswer = "gewai",
        keyboardKeys = listOf("g", "e", "w", "a", "i", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "格外"
    ),

    Exercise(
        id = "u175_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar negeri / seberang laut",
        sentenceWithBlank = "海外 (________)",
        targetHanzi = "海外",
        targetPinyin = "hǎiwài",
        correctAnswer = "haiwai",
        keyboardKeys = listOf("h", "a", "i", "w", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "海外"
    ),

    Exercise(
        id = "u175_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨后 的 空气 显得 格外 清新 。",
        targetPinyin = "Yǔhòu de kōngqì xiǎnde géwài qīngxīn .",
        targetTranslation = "Udara setelah hujan terasa luar biasa segar.",
        correctAnswer = "Udara setelah hujan terasa luar biasa segar.",
        audioToSpeak = "雨后的空气显得格外清新。",
        options = listOf(
            "Udara setelah hujan terasa luar biasa segar.",
            "Perusahaan ini sedang memperluas pasar ke luar negeri.",
            "Latar belakang cerita film ini sangat menarik.",
            "Hadiah ini dikemas dengan sangat mewah."
        )
    ),

    Exercise(
        id = "u175_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 毕业 后 决定 去 海外 工作 两 年 。",
        targetPinyin = "Tā bìyè hòu juédìng qù hǎiwài gōngzuò liǎng nián .",
        targetTranslation = "Setelah lulus ia memutuskan pergi bekerja di luar negeri selama dua tahun.",
        correctAnswer = "Setelah lulus ia memutuskan pergi bekerja di luar negeri selama dua tahun.",
        illustrationRes = 0,
        audioToSpeak = "她毕业后决定去海外工作两年。",
        options = listOf(
            "Setelah lulus ia memutuskan pergi bekerja di luar negeri selama dua tahun.",
            "Hari ini jalanan tampak luar biasa ramai menjelang liburan.",
            "Kami berasal dari latar belakang pendidikan yang sama.",
            "Hotel kelas atas ini menyediakan layanan antar-jemput bandara."
        )
    ),

    Exercise(
        id = "u175_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini bertemu teman lama, hati saya luar biasa senang.",
        targetHanzi = "今天 见到 老 朋友 ， 我 心里 格外 高兴 。",
        targetPinyin = "Jīntiān jiàndào lǎo péngyou , wǒ xīnlǐ géwài gāoxìng .",
        wordChips = listOf("今天:Jīntiān", "见到:jiàndào", "老:lǎo", "朋友:péngyou", "，:,", "我:wǒ", "心里:xīnlǐ", "格外:géwài", "高兴:gāoxìng", "。:."),
        correctAnswer = "今天,见到,老,朋友,，,我,心里,格外,高兴,。",
        illustrationRes = 0,
        audioToSpeak = "今天见到老朋友，我心里格外高兴。"
    ),

    Exercise(
        id = "u175_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin banyak wisatawan luar negeri suka datang berwisata ke sini.",
        targetHanzi = "越来越 多 的 海外 游客 喜欢 来 这里 旅游 。",
        targetPinyin = "Yuèláiyuè duō de hǎiwài yóukè xǐhuan lái zhèlǐ lǚyóu .",
        wordChips = listOf("越来越:Yuèláiyuè", "多:duō", "的:de", "海外:hǎiwài", "游客:yóukè", "喜欢:xǐhuan", "来:lái", "这里:zhèlǐ", "旅游:lǚyóu", "。:."),
        correctAnswer = "越来越,多,的,海外,游客,喜欢,来,这里,旅游,。",
        audioToSpeak = "越来越多的海外游客喜欢来这里旅游。"
    ),

    Exercise(
        id = "u175_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Acara kali ini menarik banyak perantau Tionghoa di luar negeri untuk ikut serta.",
        targetHanzi = "这 次 活动 吸引 了 许多 海外 华人 参加 。",
        targetPinyin = "Zhè cì huódòng xīyǐn le xǔduō hǎiwài huárén cānjiā .",
        wordChips = listOf("这:Zhè", "次:cì", "活动:huódòng", "吸引:xīyǐn", "了:le", "许多:xǔduō", "海外:hǎiwài", "华人:huárén", "参加:cānjiā", "。:."),
        correctAnswer = "这,次,活动,吸引,了,许多,海外,华人,参加,。",
        audioToSpeak = "这次活动吸引了许多海外华人参加。"
    )
)
