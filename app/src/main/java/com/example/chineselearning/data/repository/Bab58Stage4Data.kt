package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage4Part1Exercises = listOf(
    Exercise(
        id = "u58_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤心",
        targetPinyin = "shāngxīn",
        targetTranslation = "sedih",
        correctAnswer = "sedih",
        audioToSpeak = "伤心",
        pictureOptions = listOf(
            PictureOption("u58_s4_p1_opt1_1", "sedih", "", R.drawable.art_weather_rain, true),
            PictureOption("u58_s4_p1_opt1_2", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u58_s4_p1_opt1_3", "belajar", "", R.drawable.art_edu_study, false),
            PictureOption("u58_s4_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u58_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar berita sedih itu, dia menangis dengan sangat pilu.",
        targetHanzi = "听到 坏 消息 她 伤心 地 哭 了",
        targetPinyin = "Tīngdào huài xiāoxi tā shāngxīn de kū le",
        wordChips = listOf("听到:Tīngdào", "坏:huài", "消息:xiāoxi", "她:tā", "伤心:shāngxīn", "地:de", "哭:kū", "了:le"),
        correctAnswer = "听到,坏,消息,她,伤心,地,哭,了",
        audioToSpeak = "听到坏消息，她伤心地哭了。"
    ),

    Exercise(
        id = "u58_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s4_p1_m3_1", "伤心", "shāngxīn", "sedih / patah hati"),
            MatchPairItem("u58_s4_p1_m3_2", "失去", "shīqù", "kehilangan"),
            MatchPairItem("u58_s4_p1_m3_3", "信心", "xìnxīn", "rasa percaya diri"),
            MatchPairItem("u58_s4_p1_m3_4", "安慰", "ānwèi", "menghibur")
        )
    ),

    Exercise(
        id = "u58_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedih / patah hati",
        sentenceWithBlank = "伤心 (________)",
        targetHanzi = "伤心",
        targetPinyin = "shāngxīn",
        correctAnswer = "shangxin",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "x", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "伤心"
    ),

    Exercise(
        id = "u58_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun sekali gagal, jangan sampai kehilangan rasa percaya diri.",
        targetHanzi = "即使 失败 了 也 不要 失去 信心",
        targetPinyin = "Jíshǐ shībài le yě búyào shīqù xìnxīn",
        wordChips = listOf("即使:Jíshǐ", "失败:shībài", "了:le", "也:yě", "不要:búyào", "失去:shīqù", "信心:xìnxīn"),
        correctAnswer = "即使,失败,了,也,不要,失去,信心",
        illustrationRes = 0,
        audioToSpeak = "即使失败了，也不要失去信心。"
    ),

    Exercise(
        id = "u58_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 再 伤心 了 我们 都 陪 着 你",
        targetPinyin = "Bié zài shāngxīn le wǒmen dōu péi zhe nǐ",
        targetTranslation = "Jangan bersedih lagi, kami semua selalu ada menemanimu.",
        correctAnswer = "Bié zài shāngxīn le wǒmen dōu péi zhe nǐ\n别 再 伤心 了 我们 都 陪 着 你",
        options = listOf(
            "Bié zài shāngxīn le wǒmen dōu péi zhe nǐ\n别 再 伤心 了 我们 都 陪 着 你",
            "Kuài lái chīfàn ba fàncài dōu fàng zài zhuō\n快 来 吃饭 吧 饭菜 都 放 在 桌",
            "Zǎo diǎn shuìjiào ba míngtiān hái yào qù páshān\n早 点 睡觉 吧 明天 还 要 去 爬山"
        ),
        audioToSpeak = "别再伤心了，我们都陪着你。"
    ),

    Exercise(
        id = "u58_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失去",
        targetPinyin = "shīqù",
        targetTranslation = "kehilangan",
        correctAnswer = "kehilangan",
        audioToSpeak = "失去",
        pictureOptions = listOf(
            PictureOption("u58_s4_p1_opt7_1", "kehilangan", "", R.drawable.art_pos_out, true),
            PictureOption("u58_s4_p1_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u58_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u58_s4_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u58_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehilangan",
        sentenceWithBlank = "失去 (________)",
        targetHanzi = "失去",
        targetPinyin = "shīqù",
        correctAnswer = "shiqu",
        keyboardKeys = listOf("s", "h", "i", "q", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "失去"
    ),

    Exercise(
        id = "u58_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak orang baru menghargai waktu setelah kehilangannya.",
        targetHanzi = "失去 之后 才 懂得 珍惜 时间",
        targetPinyin = "Shīqù zhīhòu cái dǒngde zhēnxī shíjiān",
        wordChips = listOf("失去:Shīqù", "之后:zhīhòu", "才:cái", "懂得:dǒngde", "珍惜:zhēnxī", "时间:shíjiān"),
        correctAnswer = "失去,之后,才,懂得,珍惜,时间",
        audioToSpeak = "失去之后才懂得珍惜时间。"
    ),

    Exercise(
        id = "u58_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s4_p1_m10_1", "伤心", "shāngxīn", "sedih pilu"),
            MatchPairItem("u58_s4_p1_m10_2", "失去", "shīqù", "kehilangan"),
            MatchPairItem("u58_s4_p1_m10_3", "失败", "shībài", "gagal"),
            MatchPairItem("u58_s4_p1_m10_4", "珍惜", "zhēnxī", "menghargai")
        )
    )
)

val bab58Stage4Part2Exercises = listOf(
    Exercise(
        id = "u58_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头痛",
        targetPinyin = "tóutòng",
        targetTranslation = "sakit kepala",
        correctAnswer = "sakit kepala",
        audioToSpeak = "头痛",
        pictureOptions = listOf(
            PictureOption("u58_s4_p2_opt1_1", "sakit kepala", "", R.drawable.art_person_dokter, true),
            PictureOption("u58_s4_p2_opt1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u58_s4_p2_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u58_s4_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u58_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tadi malam begadang sehingga pagi ini kepala saya agak sakit.",
        targetHanzi = "昨晚 没 睡好 今天 有点 头痛",
        targetPinyin = "Zuówǎn méi shuìhǎo jīntiān yǒudiǎn tóutòng",
        wordChips = listOf("昨晚:Zuówǎn", "没:méi", "睡好:shuìhǎo", "今天:jīntiān", "有点:yǒudiǎn", "头痛:tóutòng"),
        correctAnswer = "昨晚,没,睡好,今天,有点,头痛",
        audioToSpeak = "昨晚没睡好，今天有点头痛。"
    ),

    Exercise(
        id = "u58_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s4_p2_m3_1", "头痛", "tóutòng", "sakit kepala"),
            MatchPairItem("u58_s4_p2_m3_2", "羡慕", "xiànmù", "iri / mengagumi"),
            MatchPairItem("u58_s4_p2_m3_3", "休息", "xiūxi", "beristirahat"),
            MatchPairItem("u58_s4_p2_m3_4", "流利", "liúlì", "lancar fasih")
        )
    ),

    Exercise(
        id = "u58_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sakit kepala",
        sentenceWithBlank = "头痛 (________)",
        targetHanzi = "头痛",
        targetPinyin = "tóutòng",
        correctAnswer = "toutong",
        keyboardKeys = listOf("t", "o", "u", "n", "g", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "头痛"
    ),

    Exercise(
        id = "u58_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat mengagumi kemampuan bahasa Mandarinnya yang begitu fasih.",
        targetHanzi = "我 很 羡慕 他 流利 的 汉语 水平",
        targetPinyin = "Wǒ hěn xiànmù tā liúlì de Hànyǔ shuǐpíng",
        wordChips = listOf("我:Wǒ", "很:hěn", "羡慕:xiànmù", "他:tā", "流利:liúlì", "的:de", "汉语:Hànyǔ", "水平:shuǐpíng"),
        correctAnswer = "我,很,羡慕,他,流利,的,汉语,水平",
        illustrationRes = 0,
        audioToSpeak = "我很羡慕他流利的汉语水平。"
    ),

    Exercise(
        id = "u58_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 复杂 的 问题 真 让 我 头痛",
        targetPinyin = "Zhège fùzá de wèntí zhēn ràng wǒ tóutòng",
        targetTranslation = "Masalah rumit ini benar-benar membuat saya sakit kepala.",
        correctAnswer = "Zhège fùzá de wèntí zhēn ràng wǒ tóutòng\n这个 复杂 的 问题 真 让 我 头痛",
        options = listOf(
            "Zhège fùzá de wèntí zhēn ràng wǒ tóutòng\n这个 复杂 的 问题 真 让 我 头痛",
            "Zhèzuò gǔlǎo de chéngshì zhēn ràng wǒ xǐài\n这座 古老 的 城市 真 让 我 喜爱",
            "Zhèchǎng jīngcǎi de yǎnchū zhēn ràng rén nánwàng\n这场 精彩 的 演出 真 让 人 难忘"
        ),
        audioToSpeak = "这个复杂的问题真让我头痛。"
    ),

    Exercise(
        id = "u58_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羡慕",
        targetPinyin = "xiànmù",
        targetTranslation = "mengagumi",
        correctAnswer = "mengagumi",
        audioToSpeak = "羡慕",
        pictureOptions = listOf(
            PictureOption("u58_s4_p2_opt7_1", "mengagumi", "", R.drawable.art_two_friends, true),
            PictureOption("u58_s4_p2_opt7_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u58_s4_p2_opt7_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u58_s4_p2_opt7_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u58_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "iri / mengagumi",
        sentenceWithBlank = "羡慕 (________)",
        targetHanzi = "羡慕",
        targetPinyin = "xiànmù",
        correctAnswer = "xianmu",
        keyboardKeys = listOf("x", "i", "a", "n", "m", "u", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "羡慕"
    ),

    Exercise(
        id = "u58_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang mengagumi keluarga mereka yang begitu harmonis.",
        targetHanzi = "大家 都 很 羡慕 她们 幸福 的 家庭",
        targetPinyin = "Dàjiā dōu hěn xiànmù tāmen xìngfú de jiātíng",
        wordChips = listOf("大家:Dàjiā", "都:dōu", "很:hěn", "羡慕:xiànmù", "她们:tāmen", "幸福:xìngfú", "的:de", "家庭:jiātíng"),
        correctAnswer = "大家,都,很,羡慕,她们,幸福,的,家庭",
        audioToSpeak = "大家都很羡慕她们幸福的家庭。"
    ),

    Exercise(
        id = "u58_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s4_p2_m10_1", "伤心", "shāngxīn", "sedih"),
            MatchPairItem("u58_s4_p2_m10_2", "失去", "shīqù", "kehilangan"),
            MatchPairItem("u58_s4_p2_m10_3", "头痛", "tóutòng", "sakit kepala"),
            MatchPairItem("u58_s4_p2_m10_4", "羡慕", "xiànmù", "mengagumi")
        )
    )
)
