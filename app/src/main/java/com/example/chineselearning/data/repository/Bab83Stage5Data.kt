package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage5Part1Exercises = listOf(
    Exercise(
        id = "u83_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍",
        targetPinyin = "pāi",
        targetTranslation = "memotret / foto",
        correctAnswer = "memotret / foto",
        audioToSpeak = "拍",
        pictureOptions = listOf(
            PictureOption("u83_s5_p1_opt1_1", "memotret / foto", "", R.drawable.art_hobby_painting, true),
            PictureOption("u83_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u83_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u83_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u83_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berwisata kami memotret sangat banyak foto pemandangan yang indah.",
        targetHanzi = "旅游 时 我们 拍 了 很多 漂亮 的 照片 。",
        targetPinyin = "Lǚyóu shí wǒmen pāi le hěnduō piàoliang de zhàopiàn .",
        wordChips = listOf("旅游:Lǚyóu", "时:shí", "我们:wǒmen", "拍:pāi", "了:le", "很多:hěnduō", "漂亮:piàoliang", "的:de", "照片:zhàopiàn", "。:."),
        correctAnswer = "旅游,时,我们,拍,了,很多,漂亮,的,照片,。",
        audioToSpeak = "旅游时我们拍了很多漂亮的照片。"
    ),

    Exercise(
        id = "u83_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s5_p1_m3_1", "拍", "pāi", "memotret / menepuk"),
            MatchPairItem("u83_s5_p1_m3_2", "暑假", "shǔjià", "libur musim panas"),
            MatchPairItem("u83_s5_p1_m3_3", "合影", "héyǐng", "foto bersama"),
            MatchPairItem("u83_s5_p1_m3_4", "相机", "xiàngjī", "kamera")
        )
    ),

    Exercise(
        id = "u83_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotret",
        sentenceWithBlank = "拍 (________)",
        targetHanzi = "拍",
        targetPinyin = "pāi",
        correctAnswer = "pai",
        keyboardKeys = listOf("p", "a", "i", "e", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "拍"
    ),

    Exercise(
        id = "u83_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada liburan musim panas kali ini saya ingin ikut perkemahan musim panas.",
        targetHanzi = "今年 暑假 我 想 参加 国际 夏令营 。",
        targetPinyin = "Jīnnián shǔjià wǒ xiǎng cānjiā guójì xiàlìngyíng .",
        wordChips = listOf("今年:Jīnnián", "暑假:shǔjià", "我:wǒ", "想:xiǎng", "参加:cānjiā", "国际:guójì", "夏令营:xiàlìngyíng", "。:."),
        correctAnswer = "今年,暑假,我,想,参加,国际,夏令营,。",
        illustrationRes = 0,
        audioToSpeak = "今年暑假我想参加国际夏令营。"
    ),

    Exercise(
        id = "u83_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "麻烦 你 帮 我们 在 大门 前 拍 一 张 合影 。",
        targetPinyin = "Máfan nǐ bāng wǒmen zài dàmén qián pāi yì zhāng héyǐng .",
        targetTranslation = "Tolong bantu kami mengambil satu foto bersama di depan gerbang utama.",
        correctAnswer = "Máfan nǐ bāng wǒmen zài dàmén qián pāi yì zhāng héyǐng .\n麻烦 你 帮 我们 在 大门 前 拍 一 张 合影 。",
        options = listOf(
            "Máfan nǐ bāng wǒmen zài dàmén qián pāi yì zhāng héyǐng .\n麻烦 你 帮 我们 在 大门 前 拍 一 张 合影 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de chǎofàn hé yú tāng dōu hěn xiāng .\n这 家 餐厅 的 炒饭 和 鱼 汤 都 很 香 。"
        ),
        audioToSpeak = "麻烦你帮我们在大门前拍一张合影。"
    ),

    Exercise(
        id = "u83_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暑假",
        targetPinyin = "shǔjià",
        targetTranslation = "liburan musim panas",
        correctAnswer = "liburan musim panas",
        audioToSpeak = "暑假",
        pictureOptions = listOf(
            PictureOption("u83_s5_p1_opt7_1", "liburan musim panas", "", R.drawable.art_weather_hot, true),
            PictureOption("u83_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u83_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u83_s5_p1_opt7_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u83_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "liburan musim panas",
        sentenceWithBlank = "暑假 (________)",
        targetHanzi = "暑假",
        targetPinyin = "shǔjià",
        correctAnswer = "shujia",
        keyboardKeys = listOf("s", "h", "u", "j", "i", "a", "e", "o", "n", "g", "b", "d"),
        audioToSpeak = "暑假"
    ),

    Exercise(
        id = "u83_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama liburan musim panas, dia pergi ke Chengdu mengunjungi panda.",
        targetHanzi = "暑假 期间 ， 她 去 成都 看 过 大熊猫 。",
        targetPinyin = "Shǔjià qījiān , tā qù Chéngdū kàn guo dàxióngmāo .",
        wordChips = listOf("暑假:Shǔjià", "期间:qījiān", "，:,", "她:tā", "去:qù", "成都:Chéngdū", "看:kàn", "过:guo", "大熊猫:dàxióngmāo", "。:."),
        correctAnswer = "暑假,期间,，,她,去,成都,看,过,大熊猫,。",
        audioToSpeak = "暑假期间，她去成都看过大熊猫。"
    ),

    Exercise(
        id = "u83_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s5_p1_m10_1", "拍", "pāi", "ambil foto"),
            MatchPairItem("u83_s5_p1_m10_2", "暑假", "shǔjià", "libur panas"),
            MatchPairItem("u83_s5_p1_m10_3", "夏令营", "xiàlìngyíng", "perkemahan musim panas"),
            MatchPairItem("u83_s5_p1_m10_4", "大熊猫", "dàxióngmāo", "panda raksasa")
        )
    )
)

val bab83Stage5Part2Exercises = listOf(
    Exercise(
        id = "u83_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图片",
        targetPinyin = "túpiàn",
        targetTranslation = "gambar / foto",
        correctAnswer = "gambar / foto",
        audioToSpeak = "图片",
        pictureOptions = listOf(
            PictureOption("u83_s5_p2_opt1_1", "gambar / foto", "", R.drawable.art_hobby_painting, true),
            PictureOption("u83_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u83_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u83_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gambar-gambar pemandangan pada buku panduan wisata ini sangat jernih.",
        targetHanzi = "这 本 旅游 指南 上 的 图片 很 清晰 。",
        targetPinyin = "Zhè běn lǚyóu zhǐnán shàng de túpiàn hěn qīngxī .",
        wordChips = listOf("这:Zhè", "本:běn", "旅游:lǚyóu", "指南:zhǐnán", "上:shàng", "的:de", "图片:túpiàn", "很:hěn", "清晰:qīngxī", "。:."),
        correctAnswer = "这,本,旅游,指南,上,的,图片,很,清晰,。",
        audioToSpeak = "这本旅游指南上的图片很清晰。"
    ),

    Exercise(
        id = "u83_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s5_p2_m3_1", "图片", "túpiàn", "gambar / foto"),
            MatchPairItem("u83_s5_p2_m3_2", "著名", "zhùmíng", "terkenal / tersohor"),
            MatchPairItem("u83_s5_p2_m3_3", "清晰", "qīngxī", "jelas / jernih"),
            MatchPairItem("u83_s5_p2_m3_4", "长城", "Chángchéng", "Tembok Besar")
        )
    ),

    Exercise(
        id = "u83_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gambar / foto",
        sentenceWithBlank = "图片 (________)",
        targetHanzi = "图片",
        targetPinyin = "túpiàn",
        correctAnswer = "tupian",
        keyboardKeys = listOf("t", "u", "p", "i", "a", "n", "e", "o", "g", "b", "d", "h"),
        audioToSpeak = "图片"
    ),

    Exercise(
        id = "u83_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tembok Besar adalah situs bersejarah terkenal di dunia yang sangat layak dikunjungi.",
        targetHanzi = "长城 是 世界 著名 的 历史 古迹 。",
        targetPinyin = "Chángchéng shì shìjiè zhùmíng de lìshǐ gǔjì .",
        wordChips = listOf("长城:Chángchéng", "是:shì", "世界:shìjiè", "著名:zhùmíng", "的:de", "历史:lìshǐ", "古迹:gǔjì", "。:."),
        correctAnswer = "长城,是,世界,著名,的,历史,古迹,。",
        illustrationRes = 0,
        audioToSpeak = "长城是世界著名的历史古迹。"
    ),

    Exercise(
        id = "u83_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 旅行 中 拍 的 美景 图片 发给 了 朋友 。",
        targetPinyin = "Wǒ bǎ lǚxíng zhōng pāi de měijǐng túpiàn fāgěi le péngyou .",
        targetTranslation = "Saya mengirimkan foto pemandangan indah yang dipotret saat berwisata kepada teman.",
        correctAnswer = "Wǒ bǎ lǚxíng zhōng pāi de měijǐng túpiàn fāgěi le péngyou .\n我 把 旅行 中 拍 的 美景 图片 发给 了 朋友 。",
        options = listOf(
            "Wǒ bǎ lǚxíng zhōng pāi de měijǐng túpiàn fāgěi le péngyou .\n我 把 旅行 中 拍 的 美景 图片 发给 了 朋友 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng dǎ pīngpāngqiú .\n弟弟 每天 放学 后 都 在 操场 打 乒乓球 。"
        ),
        audioToSpeak = "我把旅行中拍的美景图片发给了朋友。"
    ),

    Exercise(
        id = "u83_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "著名",
        targetPinyin = "zhùmíng",
        targetTranslation = "terkenal",
        correctAnswer = "terkenal",
        audioToSpeak = "著名",
        pictureOptions = listOf(
            PictureOption("u83_s5_p2_opt7_1", "terkenal", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u83_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u83_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u83_s5_p2_opt7_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u83_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkenal / tersohor",
        sentenceWithBlank = "著名 (________)",
        targetHanzi = "著名",
        targetPinyin = "zhùmíng",
        correctAnswer = "zhuming",
        keyboardKeys = listOf("z", "h", "u", "m", "i", "n", "g", "a", "e", "o", "b", "d"),
        audioToSpeak = "著名"
    ),

    Exercise(
        id = "u83_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota kuno ini sangat terkenal dengan pemandangan alam dan kuliner lokalnya.",
        targetHanzi = "这座 古城 以 独特 的 风景 而 著名 。",
        targetPinyin = "Zhèzuò gǔchéng yǐ dútè de fēngjǐng ér zhùmíng .",
        wordChips = listOf("这座:Zhèzuò", "古城:gǔchéng", "以:yǐ", "独特:dútè", "的:de", "风景:fēngjǐng", "而:ér", "著名:zhùmíng", "。:."),
        correctAnswer = "这座,古城,以,独特,的,风景,而,著名,。",
        audioToSpeak = "这座古城以独特的风景而著名。"
    ),

    Exercise(
        id = "u83_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s5_p2_m10_1", "图片", "túpiàn", "ilustrasi / foto"),
            MatchPairItem("u83_s5_p2_m10_2", "著名", "zhùmíng", "tersohor"),
            MatchPairItem("u83_s5_p2_m10_3", "古迹", "gǔjì", "situs bersejarah"),
            MatchPairItem("u83_s5_p2_m10_4", "指南", "zhǐnán", "buku panduan")
        )
    )
)
