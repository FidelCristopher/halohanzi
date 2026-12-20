package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage2Part1Exercises = listOf(
    Exercise(
        id = "u96_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法律",
        targetPinyin = "fǎlǜ",
        targetTranslation = "hukum / peraturan",
        correctAnswer = "hukum / peraturan",
        audioToSpeak = "法律",
        pictureOptions = listOf(
            PictureOption("u96_s2_p1_opt1_1", "hukum / peraturan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u96_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u96_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u96_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u96_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di hadapan hukum, semua orang memiliki kedudukan yang setara dan hak yang sama.",
        targetHanzi = "在 法律 面前 ， 每个 人 都 享有 平等 的 权利 。",
        targetPinyin = "Zài fǎlǜ miànqián , měigè rén dōu xiǎngyǒu píngděng de quánlì .",
        wordChips = listOf("在:Zài", "法律:fǎlǜ", "面前:miànqián", "，:,", "每个:měigè", "人:rén", "都:dōu", "享有:xiǎngyǒu", "平等:píngděng", "的:de", "权利:quánlì", "。:."),
        correctAnswer = "在,法律,面前,，,每个,人,都,享有,平等,的,权利,。",
        audioToSpeak = "在法律面前，每个人都享有平等的权利。"
    ),

    Exercise(
        id = "u96_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s2_p1_m3_1", "法律", "fǎlǜ", "hukum / undang-undang"),
            MatchPairItem("u96_s2_p1_m3_2", "交警", "jiāojǐng", "polisi lalu lintas"),
            MatchPairItem("u96_s2_p1_m3_3", "权利", "quánlì", "hak warga"),
            MatchPairItem("u96_s2_p1_m3_4", "义务", "yìwù", "kewajiban")
        )
    ),

    Exercise(
        id = "u96_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hukum / peraturan",
        sentenceWithBlank = "法律 (________)",
        targetHanzi = "法律",
        targetPinyin = "fǎlǜ",
        correctAnswer = "falv",
        keyboardKeys = listOf("f", "a", "l", "v", "u", "e", "i", "o", "n", "g", "b", "d"),
        audioToSpeak = "法律"
    ),

    Exercise(
        id = "u96_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Polisi lalu lintas mengatur arus kendaraan di perempatan demi menjaga ketertiban jalan.",
        targetHanzi = "交警 在 路口 指挥 车辆 ， 维护 交通 秩序 。",
        targetPinyin = "Jiāojǐng zài lùkǒu zhǐhuī chēliàng , wéihù jiāotōng zhìxù .",
        wordChips = listOf("交警:Jiāojǐng", "在:zài", "路口:lùkǒu", "指挥:zhǐhuī", "车辆:chēliàng", "，:,", "维护:wéihù", "交通:jiāotōng", "秩序:zhìxù", "。:."),
        correctAnswer = "交警,在,路口,指挥,车辆,，,维护,交通,秩序,。",
        illustrationRes = 0,
        audioToSpeak = "交警在路口指挥车辆，维护交通秩序。"
    ),

    Exercise(
        id = "u96_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "签署 正式 合同 前 ， 应当 仔细 咨询 法律 顾问 。",
        targetPinyin = "Qiānshǔ zhèngshì hétong qián , yīngdāng zǐxì zīxún fǎlǜ gùwèn .",
        targetTranslation = "Sebelum menandatangani kontrak resmi, sepatutnya berkonsultasi cermat dengan penasihat hukum.",
        correctAnswer = "Qiānshǔ zhèngshì hétong qián , yīngdāng zǐxì zīxún fǎlǜ gùwèn .\n签署 正式 合同 前 ， 应当 仔细 咨询 法律 顾问 。",
        options = listOf(
            "Qiānshǔ zhèngshì hétong qián , yīngdāng zǐxì zīxún fǎlǜ gùwèn .\n签署 正式 合同 前 ， 应当 仔细 咨询 法律 顾问 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "签署正式合同前，应当仔细咨询法律顾问。"
    ),

    Exercise(
        id = "u96_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交警",
        targetPinyin = "jiāojǐng",
        targetTranslation = "polisi lalu lintas",
        correctAnswer = "polisi lalu lintas",
        audioToSpeak = "交警",
        pictureOptions = listOf(
            PictureOption("u96_s2_p1_opt7_1", "polisi lalu lintas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u96_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u96_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u96_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u96_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "polisi lalu lintas",
        sentenceWithBlank = "交警 (________)",
        targetHanzi = "交警",
        targetPinyin = "jiāojǐng",
        correctAnswer = "jiaojing",
        keyboardKeys = listOf("j", "i", "a", "o", "n", "g", "e", "u", "b", "d", "h", "s"),
        audioToSpeak = "交警"
    ),

    Exercise(
        id = "u96_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Polisi lalu lintas mengingatkan semua pengendara agar mematuhi lampu merah.",
        targetHanzi = "交警 提醒 所有 司机 必须 严格 遵守 红绿灯 。",
        targetPinyin = "Jiāojǐng tíxǐng suǒyǒu sījī bìxū yángé zūnshǒu hónglǜdēng .",
        wordChips = listOf("交警:Jiāojǐng", "提醒:tíxǐng", "所有:suǒyǒu", "司机:sījī", "必须:bìxū", "严格:yángé", "遵守:zūnshǒu", "红绿灯:hónglǜdēng", "。:."),
        correctAnswer = "交警,提醒,所有,司机,必须,严格,遵守,红绿灯,。",
        audioToSpeak = "交警提醒所有司机必须严格遵守红绿灯。"
    ),

    Exercise(
        id = "u96_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s2_p1_m10_1", "法律", "fǎlǜ", "aturan hukum"),
            MatchPairItem("u96_s2_p1_m10_2", "交警", "jiāojǐng", "polantas"),
            MatchPairItem("u96_s2_p1_m10_3", "秩序", "zhìxù", "ketertiban"),
            MatchPairItem("u96_s2_p1_m10_4", "平等", "píngděng", "setara / adil")
        )
    )
)

val bab96Stage2Part2Exercises = listOf(
    Exercise(
        id = "u96_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "禁止",
        targetPinyin = "jìnzhǐ",
        targetTranslation = "melarang",
        correctAnswer = "melarang",
        audioToSpeak = "禁止",
        pictureOptions = listOf(
            PictureOption("u96_s2_p2_opt1_1", "melarang", "", R.drawable.art_log_question, true),
            PictureOption("u96_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u96_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u96_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u96_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tempat umum seperti rumah sakit dan perpustakaan melarang keras merokok.",
        targetHanzi = "医院 和 图书馆 等 公共 场所 禁止 吸烟 。",
        targetPinyin = "Yīyuàn hé túshūguǎn děng gōnggòng chǎngsuǒ jìnzhǐ xīyān .",
        wordChips = listOf("医院:Yīyuàn", "和:hé", "图书馆:túshūguǎn", "等:děng", "公共:gōnggòng", "场所:chǎngsuǒ", "禁止:jìnzhǐ", "吸烟:xīyān", "。:."),
        correctAnswer = "医院,和,图书馆,等,公共,场所,禁止,吸烟,。",
        audioToSpeak = "医院和图书馆等公共场所禁止吸烟。"
    ),

    Exercise(
        id = "u96_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s2_p2_m3_1", "禁止", "jìnzhǐ", "melarang"),
            MatchPairItem("u96_s2_p2_m3_2", "俩", "liǎ", "berdua / keduanya"),
            MatchPairItem("u96_s2_p2_m3_3", "停车", "tíngchē", "parkir kendaraan"),
            MatchPairItem("u96_s2_p2_m3_4", "遵守", "zūnshǒu", "mematuhi")
        )
    ),

    Exercise(
        id = "u96_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melarang",
        sentenceWithBlank = "禁止 (________)",
        targetHanzi = "禁止",
        targetPinyin = "jìnzhǐ",
        correctAnswer = "jinzhi",
        keyboardKeys = listOf("j", "i", "n", "z", "h", "a", "e", "o", "u", "g", "b", "d"),
        audioToSpeak = "禁止"
    ),

    Exercise(
        id = "u96_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka berdua saling menghormati dan menyelesaikan perselisihan lewat mediasi yang adil.",
        targetHanzi = "他们 俩 依照 规定 公平 解决 了 纠纷 。",
        targetPinyin = "Tāmen liǎ yīzhào guīdìng gōngpíng jiějué le jiūfēn .",
        wordChips = listOf("他们:Tāmen", "俩:liǎ", "依照:yīzhào", "规定:guīdìng", "公平:gōngpíng", "解决:jiějué", "了:le", "纠纷:jiūfēn", "。:."),
        correctAnswer = "他们,俩,依照,规定,公平,解决,了,纠纷,。",
        illustrationRes = 0,
        audioToSpeak = "他们俩依照规定公平解决了纠纷。"
    ),

    Exercise(
        id = "u96_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "消防 通道 前 严厉 禁止 停放 任何 车辆 。",
        targetPinyin = "Xiāofáng tōngdào qián yánlì jìnzhǐ tíngfàng rènhé chēliàng .",
        targetTranslation = "Di depan jalur pemadam kebakaran dilarang keras memarkir kendaraan apa pun.",
        correctAnswer = "Xiāofáng tōngdào qián yánlì jìnzhǐ tíngfàng rènhé chēliàng .\n消防 通道 前 严厉 禁止 停放 任何 车辆 。",
        options = listOf(
            "Xiāofáng tōngdào qián yánlì jìnzhǐ tíngfàng rènhé chēliàng .\n消防 通道 前 严厉 禁止 停放 任何 车辆 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "消防通道前严厉禁止停放任何车辆。"
    ),

    Exercise(
        id = "u96_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "俩",
        targetPinyin = "liǎ",
        targetTranslation = "berdua / keduanya",
        correctAnswer = "berdua / keduanya",
        audioToSpeak = "俩",
        pictureOptions = listOf(
            PictureOption("u96_s2_p2_opt7_1", "berdua / keduanya", "", R.drawable.art_two_friends, true),
            PictureOption("u96_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u96_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u96_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u96_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdua / keduanya",
        sentenceWithBlank = "俩 (________)",
        targetHanzi = "俩",
        targetPinyin = "liǎ",
        correctAnswer = "lia",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "俩"
    ),

    Exercise(
        id = "u96_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berdua sudah menandatangani surat perjanjian sewa rumah secara sah.",
        targetHanzi = "我们 俩 已经 依法 签好 了 租房 协议 。",
        targetPinyin = "Wǒmen liǎ yǐjīng yīfǎ qiānhǎo le zūfáng xiéyì .",
        wordChips = listOf("我们:Wǒmen", "俩:liǎ", "已经:yǐjīng", "依法:yīfǎ", "签好:qiānhǎo", "了:le", "租房:zūfáng", "协议:xiéyì", "。:."),
        correctAnswer = "我们,俩,已经,依法,签好,了,租房,协议,。",
        audioToSpeak = "我们俩已经依法签好了租房协议。"
    ),

    Exercise(
        id = "u96_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s2_p2_m10_1", "禁止", "jìnzhǐ", "dilarang"),
            MatchPairItem("u96_s2_p2_m10_2", "俩", "liǎ", "dua orang"),
            MatchPairItem("u96_s2_p2_m10_3", "公平", "gōngpíng", "adil"),
            MatchPairItem("u96_s2_p2_m10_4", "协议", "xiéyì", "perjanjian")
        )
    )
)
