package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage2Part1Exercises = listOf(
    Exercise(
        id = "u86_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胳膊",
        targetPinyin = "gēbo",
        targetTranslation = "lengan",
        correctAnswer = "lengan",
        audioToSpeak = "胳膊",
        pictureOptions = listOf(
            PictureOption("u86_s2_p1_opt1_1", "lengan", "", R.drawable.art_body_height, true),
            PictureOption("u86_s2_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u86_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u86_s2_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u86_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berolahraga kemarin dia tidak sengaja melukai lengan kanannya.",
        targetHanzi = "他 昨天 运动 时 不小心 碰伤 了 右 胳膊 。",
        targetPinyin = "Tā zuótiān yùndòng shí bùxiǎoxīn pèngshāng le yòu gēbo .",
        wordChips = listOf("他:Tā", "昨天:zuótiān", "运动:yùndòng", "时:shí", "不小心:bùxiǎoxīn", "碰伤:pèngshāng", "了:le", "右:yòu", "胳膊:gēbo", "。:."),
        correctAnswer = "他,昨天,运动,时,不小心,碰伤,了,右,胳膊,。",
        audioToSpeak = "他昨天运动时不小心碰伤了右胳膊。"
    ),

    Exercise(
        id = "u86_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s2_p1_m3_1", "胳膊", "gēbo", "lengan"),
            MatchPairItem("u86_s2_p1_m3_2", "护士", "hùshi", "perawat"),
            MatchPairItem("u86_s2_p1_m3_3", "照顾", "zhàogu", "merawat"),
            MatchPairItem("u86_s2_p1_m3_4", "病人", "bìngrén", "pasien")
        )
    ),

    Exercise(
        id = "u86_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lengan",
        sentenceWithBlank = "胳膊 (________)",
        targetHanzi = "胳膊",
        targetPinyin = "gēbo",
        correctAnswer = "gebo",
        keyboardKeys = listOf("g", "e", "b", "o", "a", "i", "u", "n", "c", "d", "h", "k"),
        audioToSpeak = "胳膊"
    ),

    Exercise(
        id = "u86_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perawat di rumah sakit ini sangat sabar merawat setiap pasien.",
        targetHanzi = "这家 医院 的 护士 非常 耐心 地 照顾 病人 。",
        targetPinyin = "Zhèjiā yīyuàn de hùshi fēicháng nàixīn de zhàogu bìngrén .",
        wordChips = listOf("这家:Zhèjiā", "医院:yīyuàn", "的:de", "护士:hùshi", "非常:fēicháng", "耐心:nàixīn", "地:de", "照顾:zhàogu", "病人:bìngrén", "。:."),
        correctAnswer = "这家,医院,的,护士,非常,耐心,地,照顾,病人,。",
        illustrationRes = 0,
        audioToSpeak = "这家医院的护士非常耐心地照顾病人。"
    ),

    Exercise(
        id = "u86_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "护士 温柔 地 帮 我 在 胳膊 上 涂 了 药膏 。",
        targetPinyin = "Hùshi wēnróu de bāng wǒ zài gēbo shàng tú le yàogāo .",
        targetTranslation = "Perawat dengan lembut membantu mengoleskan salep pada lengan saya.",
        correctAnswer = "Hùshi wēnróu de bāng wǒ zài gēbo shàng tú le yàogāo .\n护士 温柔 地 帮 我 在 胳膊 上 涂 了 药膏 。",
        options = listOf(
            "Hùshi wēnróu de bāng wǒ zài gēbo shàng tú le yàogāo .\n护士 温柔 地 帮 我 在 胳膊 上 涂 了 药膏 。",
            "Zhè jiā cāntīng de miàntiáo wèidao tèbié xiāngtián kěkǒu .\n这 家 餐厅 的 面条 味道 特别 香甜 可口 。",
            "Wǒ zài túshūguǎn jiè le sān běn lìshǐ gùshi shū .\n我 在 图书馆 借 了 三 本 历史 故事 书 。"
        ),
        audioToSpeak = "护士温柔地帮我在胳膊上涂了药膏。"
    ),

    Exercise(
        id = "u86_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护士",
        targetPinyin = "hùshi",
        targetTranslation = "perawat",
        correctAnswer = "perawat",
        audioToSpeak = "护士",
        pictureOptions = listOf(
            PictureOption("u86_s2_p1_opt7_1", "perawat", "", R.drawable.art_person_dokter, true),
            PictureOption("u86_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u86_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u86_s2_p1_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u86_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perawat",
        sentenceWithBlank = "护士 (________)",
        targetHanzi = "护士",
        targetPinyin = "hùshi",
        correctAnswer = "hushi",
        keyboardKeys = listOf("h", "u", "s", "i", "a", "e", "o", "n", "g", "b", "c", "d"),
        audioToSpeak = "护士"
    ),

    Exercise(
        id = "u86_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah angkat beban kemarin, kedua lengan saya terasa agak pegal.",
        targetHanzi = "昨天 健身 之后 ， 我 的 两 条 胳膊 有点 酸 。",
        targetPinyin = "Zuótiān jiànshēn zhīhòu , wǒ de liǎng tiáo gēbo yǒudiǎn suān .",
        wordChips = listOf("昨天:Zuótiān", "健身:jiànshēn", "之后:zhīhòu", "，:,", "我:wǒ", "的:de", "两:liǎng", "条:tiáo", "胳膊:gēbo", "有点:yǒudiǎn", "酸:suān", "。:."),
        correctAnswer = "昨天,健身,之后,，,我,的,两,条,胳膊,有点,酸,。",
        audioToSpeak = "昨天健身之后，我的两条胳膊有点酸。"
    ),

    Exercise(
        id = "u86_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s2_p1_m10_1", "胳膊", "gēbo", "lengan"),
            MatchPairItem("u86_s2_p1_m10_2", "护士", "hùshi", "perawat medis"),
            MatchPairItem("u86_s2_p1_m10_3", "耐心", "nàixīn", "sabar"),
            MatchPairItem("u86_s2_p1_m10_4", "药膏", "yàogāo", "salep obat")
        )
    )
)

val bab86Stage2Part2Exercises = listOf(
    Exercise(
        id = "u86_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咳",
        targetPinyin = "ké",
        targetTranslation = "batuk",
        correctAnswer = "batuk",
        audioToSpeak = "咳",
        pictureOptions = listOf(
            PictureOption("u86_s2_p2_opt1_1", "batuk", "", R.drawable.art_body_mouth, true),
            PictureOption("u86_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u86_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u86_s2_p2_opt1_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u86_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semalam dia batuk sangat parah hingga hampir tidak bisa tidur.",
        targetHanzi = "昨晚 他 咳 得 很 厉害 ， 几乎 没 睡好 。",
        targetPinyin = "Zuówǎn tā ké de hěn lìhai , jīhū méi shuìhǎo .",
        wordChips = listOf("昨晚:Zuówǎn", "他:tā", "咳:ké", "得:de", "很:hěn", "厉害:lìhai", "，:,", "几乎:jīhū", "没:méi", "睡好:shuìhǎo", "。:."),
        correctAnswer = "昨晚,他,咳,得,很,厉害,，,几乎,没,睡好,。",
        audioToSpeak = "昨晚他咳得很厉害，几乎没睡好。"
    ),

    Exercise(
        id = "u86_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s2_p2_m3_1", "咳", "ké", "batuk"),
            MatchPairItem("u86_s2_p2_m3_2", "咳嗽", "késou", "batuk-batuk"),
            MatchPairItem("u86_s2_p2_m3_3", "喉咙", "hóulóng", "tenggorokan"),
            MatchPairItem("u86_s2_p2_m3_4", "温水", "wēnshuǐ", "air hangat")
        )
    ),

    Exercise(
        id = "u86_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batuk",
        sentenceWithBlank = "咳 (________)",
        targetHanzi = "咳",
        targetPinyin = "ké",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "咳"
    ),

    Exercise(
        id = "u86_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat batuk sebaiknya banyak minum air hangat dan kurangi minuman dingin.",
        targetHanzi = "咳嗽 时 要 多 喝 温水 ， 尽量少 喝 冰 饮料 。",
        targetPinyin = "Késou shí yào duō hē wēnshuǐ , jǐnliàngshǎo hē bīng yǐnliào .",
        wordChips = listOf("咳嗽:Késou", "时:shí", "要:yào", "多:duō", "喝:hē", "温水:wēnshuǐ", "，:,", "尽量少:jǐnliàngshǎo", "喝:hē", "冰:bīng", "饮料:yǐnliào", "。:."),
        correctAnswer = "咳嗽,时,要,多,喝,温水,，,尽量少,喝,冰,饮料,。",
        illustrationRes = 0,
        audioToSpeak = "咳嗽时要多喝温水，尽量少喝冰饮料。"
    ),

    Exercise(
        id = "u86_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 突然 变 冷 ， 很 容易 引起 感冒 和 咳嗽 。",
        targetPinyin = "Tiānqì tūrán biàn lěng , hěn róngyì yǐnqǐ gǎnmào hé késou .",
        targetTranslation = "Cuaca mendadak berubah dingin sehingga sangat mudah memicu flu dan batuk.",
        correctAnswer = "Tiānqì tūrán biàn lěng , hěn róngyì yǐnqǐ gǎnmào hé késou .\n天气 突然 变 冷 ， 很 容易 引起 感冒 和 咳嗽 。",
        options = listOf(
            "Tiānqì tūrán biàn lěng , hěn róngyì yǐnqǐ gǎnmào hé késou .\n天气 突然 变 冷 ， 很 容易 引起 感冒 和 咳嗽 。",
            "Zhè běn xiǎoshuō de gùshi qíngjié fēicháng gǎnrén dòngtīng .\n这 本 小说 的 故事 情节 非常 感人 动听 。",
            "Míngtiān xiàwǔ wǒmen qù tǐyùguǎn dǎ lánqiú hé pīngpāngqiú .\n明天 下午 我们 去 体育馆 打 篮球 和 乒乓球 。"
        ),
        audioToSpeak = "天气突然变冷，很容易引起感冒和咳嗽。"
    ),

    Exercise(
        id = "u86_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咳嗽",
        targetPinyin = "késou",
        targetTranslation = "batuk-batuk",
        correctAnswer = "batuk-batuk",
        audioToSpeak = "咳嗽",
        pictureOptions = listOf(
            PictureOption("u86_s2_p2_opt7_1", "batuk-batuk", "", R.drawable.art_weather_cold, true),
            PictureOption("u86_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u86_s2_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u86_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u86_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batuk-batuk",
        sentenceWithBlank = "咳嗽 (________)",
        targetHanzi = "咳嗽",
        targetPinyin = "késou",
        correctAnswer = "kesou",
        keyboardKeys = listOf("k", "e", "s", "o", "u", "a", "i", "n", "g", "b", "c", "h"),
        audioToSpeak = "咳嗽"
    ),

    Exercise(
        id = "u86_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah minum obat batuk tiga hari, tenggorokan saya sudah jauh membaik.",
        targetHanzi = "吃 了 三 天 咳嗽 药 ， 喉咙 好 多 了 。",
        targetPinyin = "Chī le sān tiān késou yào , hóulóng hǎo duō le .",
        wordChips = listOf("吃:Chī", "了:le", "三:sān", "天:tiān", "咳嗽:késou", "药:yào", "，:,", "喉咙:hóulóng", "好:hǎo", "多:duō", "了:le", "。:."),
        correctAnswer = "吃,了,三,天,咳嗽,药,，,喉咙,好,多,了,。",
        audioToSpeak = "吃了三天咳嗽药，喉咙好多了。"
    ),

    Exercise(
        id = "u86_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s2_p2_m10_1", "咳", "ké", "batuk"),
            MatchPairItem("u86_s2_p2_m10_2", "咳嗽", "késou", "gejala batuk"),
            MatchPairItem("u86_s2_p2_m10_3", "引起", "yǐnqǐ", "memicu / sebabkan"),
            MatchPairItem("u86_s2_p2_m10_4", "尽量少", "jǐnliàngshǎo", "sebisa mungkin kurangi")
        )
    )
)
