package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage2Part1Exercises = listOf(
    Exercise(
        id = "u84_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厨房",
        targetPinyin = "chúfáng",
        targetTranslation = "dapur",
        correctAnswer = "dapur",
        audioToSpeak = "厨房",
        pictureOptions = listOf(
            PictureOption("u84_s2_p1_opt1_1", "dapur", "", R.drawable.art_action_eat, true),
            PictureOption("u84_s2_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u84_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u84_s2_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u84_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dapur rumah baru ini sangat luas dan peralatannya lengkap.",
        targetHanzi = "新家 的 厨房 很 宽敞 ， 设备 也 很 齐全 。",
        targetPinyin = "Xīnjiā de chúfáng hěn kuānchǎng , shèbèi yě hěn qíquán .",
        wordChips = listOf("新家:Xīnjiā", "的:de", "厨房:chúfáng", "很:hěn", "宽敞:kuānchǎng", "，:,", "设备:shèbèi", "也:yě", "很:hěn", "齐全:qíquán", "。:."),
        correctAnswer = "新家,的,厨房,很,宽敞,，,设备,也,很,齐全,。",
        audioToSpeak = "新家的厨房很宽敞，设备也很齐全。"
    ),

    Exercise(
        id = "u84_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s2_p1_m3_1", "厨房", "chúfáng", "dapur"),
            MatchPairItem("u84_s2_p1_m3_2", "窗", "chuāng", "jendela"),
            MatchPairItem("u84_s2_p1_m3_3", "装修", "zhuāngxiū", "renovasi / dekorasi"),
            MatchPairItem("u84_s2_p1_m3_4", "阳光", "yángguāng", "sinar matahari")
        )
    ),

    Exercise(
        id = "u84_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dapur",
        sentenceWithBlank = "厨房 (________)",
        targetHanzi = "厨房",
        targetPinyin = "chúfáng",
        correctAnswer = "chufang",
        keyboardKeys = listOf("c", "h", "u", "f", "a", "n", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "厨房"
    ),

    Exercise(
        id = "u84_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dekat jendela ruang belajar diletakkan sebuah meja tulis kayu.",
        targetHanzi = "书房 窗 边 放 着 一 张 木头 书桌 。",
        targetPinyin = "Shūfáng chuāng biān fàng zhe yì zhāng mùtou shūzhuō .",
        wordChips = listOf("书房:Shūfáng", "窗:chuāng", "边:biān", "放:fàng", "着:zhe", "一:yì", "张:zhāng", "木头:mùtou", "书桌:shūzhuō", "。:."),
        correctAnswer = "书房,窗,边,放,着,一,张,木头,书桌,。",
        illustrationRes = 0,
        audioToSpeak = "书房窗边放着一张木头书桌。"
    ),

    Exercise(
        id = "u84_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早晨 阳光 透过 玻璃 窗 照 进 了 房间 。",
        targetPinyin = "Zǎochén yángguāng tòuguò bōli chuāng zhào jìn le fángjiān .",
        targetTranslation = "Sinar matahari pagi menembus jendela kaca dan menyinari kamar.",
        correctAnswer = "Zǎochén yángguāng tòuguò bōli chuāng zhào jìn le fángjiān .\n早晨 阳光 透过 玻璃 窗 照 进 了 房间 。",
        options = listOf(
            "Zǎochén yángguāng tòuguò bōli chuāng zhào jìn le fángjiān .\n早晨 阳光 透过 玻璃 窗 照 进 了 房间 。",
            "Zhè jiā cāntīng de miàntiáo wèidao tèbié xiāngtián kěkǒu .\n这 家 餐厅 的 面条 味道 特别 香甜 可口 。",
            "Wǒ zài túshūguǎn jiè le sān běn lìshǐ gùshi shū .\n我 在 图书馆 借 了 三 本 历史 故事 书 。"
        ),
        audioToSpeak = "早晨阳光透过玻璃窗照进了房间。"
    ),

    Exercise(
        id = "u84_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗",
        targetPinyin = "chuāng",
        targetTranslation = "jendela",
        correctAnswer = "jendela",
        audioToSpeak = "窗",
        pictureOptions = listOf(
            PictureOption("u84_s2_p1_opt7_1", "jendela", "", R.drawable.art_fam_room, true),
            PictureOption("u84_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u84_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u84_s2_p1_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u84_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jendela",
        sentenceWithBlank = "窗 (________)",
        targetHanzi = "窗",
        targetPinyin = "chuāng",
        correctAnswer = "chuang",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "k"),
        audioToSpeak = "窗"
    ),

    Exercise(
        id = "u84_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu sedang menyiapkan makan malam lezat di dalam dapur.",
        targetHanzi = "妈妈 正在 厨房 里 准备 丰盛 的 晚餐 。",
        targetPinyin = "Māma zhèngzài chúfáng lǐ zhǔnbèi fēngshèng de wǎncān .",
        wordChips = listOf("妈妈:Māma", "正在:zhèngzài", "厨房:chúfáng", "里:lǐ", "准备:zhǔnbèi", "丰盛:fēngshèng", "的:de", "晚餐:wǎncān", "。:."),
        correctAnswer = "妈妈,正在,厨房,里,准备,丰盛,的,晚餐,。",
        audioToSpeak = "妈妈正在厨房里准备丰盛的晚餐。"
    ),

    Exercise(
        id = "u84_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s2_p1_m10_1", "厨房", "chúfáng", "ruang dapur"),
            MatchPairItem("u84_s2_p1_m10_2", "窗", "chuāng", "jendela"),
            MatchPairItem("u84_s2_p1_m10_3", "书房", "shūfáng", "ruang belajar"),
            MatchPairItem("u84_s2_p1_m10_4", "玻璃", "bōli", "kaca")
        )
    )
)

val bab84Stage2Part2Exercises = listOf(
    Exercise(
        id = "u84_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗户",
        targetPinyin = "chuānghu",
        targetTranslation = "jendela rumah",
        correctAnswer = "jendela rumah",
        audioToSpeak = "窗户",
        pictureOptions = listOf(
            PictureOption("u84_s2_p2_opt1_1", "jendela rumah", "", R.drawable.art_fam_room, true),
            PictureOption("u84_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u84_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u84_s2_p2_opt1_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u84_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum keluar rumah jangan lupa menutup jendela dengan rapat.",
        targetHanzi = "出门 之前 别 忘 了 把 窗户 关 好 。",
        targetPinyin = "Chūmén zhīqián bié wàng le bǎ chuānghu guān hǎo .",
        wordChips = listOf("出门:Chūmén", "之前:zhīqián", "别:bié", "忘:wàng", "了:le", "把:bǎ", "窗户:chuānghu", "关:guān", "好:hǎo", "。:."),
        correctAnswer = "出门,之前,别,忘,了,把,窗户,关,好,。",
        audioToSpeak = "出门之前别忘了把窗户关好。"
    ),

    Exercise(
        id = "u84_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s2_p2_m3_1", "窗户", "chuānghu", "jendela"),
            MatchPairItem("u84_s2_p2_m3_2", "村", "cūn", "desa / kampung"),
            MatchPairItem("u84_s2_p2_m3_3", "通风", "tōngfēng", "ventilasi udara"),
            MatchPairItem("u84_s2_p2_m3_4", "安静", "ānjìng", "tenang / hening")
        )
    ),

    Exercise(
        id = "u84_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jendela",
        sentenceWithBlank = "窗户 (________)",
        targetHanzi = "窗户",
        targetPinyin = "chuānghu",
        correctAnswer = "chuanghu",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "k"),
        audioToSpeak = "窗户"
    ),

    Exercise(
        id = "u84_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desa kecil ini udaranya segar dan lingkungannya sangat tenang.",
        targetHanzi = "这个 小 村 空气 清新 ， 环境 十分 安静 。",
        targetPinyin = "Zhège xiǎo cūn kōngqì qīngxīn , huánjìng shífēn ānjìng .",
        wordChips = listOf("这个:Zhège", "小:xiǎo", "村:cūn", "空气:kōngqì", "清新:qīngxīn", "，:,", "环境:huánjìng", "十分:shífēn", "安静:ānjìng", "。:."),
        correctAnswer = "这个,小,村,空气,清新,，,环境,十分,安静,。",
        illustrationRes = 0,
        audioToSpeak = "这个小村空气清新，环境十分安静。"
    ),

    Exercise(
        id = "u84_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 早上 打开 窗户 通风 对 健康 很 有 帮助 。",
        targetPinyin = "Měitiān zǎoshang dǎkāi chuānghu tōngfēng duì jiànkāng hěn yǒu bāngzhù .",
        targetTranslation = "Membuka jendela setiap pagi untuk sirkulasi udara sangat baik bagi kesehatan.",
        correctAnswer = "Měitiān zǎoshang dǎkāi chuānghu tōngfēng duì jiànkāng hěn yǒu bāngzhù .\n每天 早上 打开 窗户 通风 对 健康 很 有 帮助 。",
        options = listOf(
            "Měitiān zǎoshang dǎkāi chuānghu tōngfēng duì jiànkāng hěn yǒu bāngzhù .\n每天 早上 打开 窗户 通风 对 健康 很 有 帮助 。",
            "Zhè běn xiǎoshuō de gùshi qíngjié fēicháng gǎnrén dòngtīng .\n这 本 小说 的 故事 情节 非常 感人 动听 。",
            "Míngtiān xiàwǔ wǒmen qù tǐyùguǎn dǎ lánqiú hé pīngpāngqiú .\n明天 下午 我们 去 体育馆 打 篮球 和 乒乓球 。"
        ),
        audioToSpeak = "每天早上打开窗户通风对健康很有帮助。"
    ),

    Exercise(
        id = "u84_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "村",
        targetPinyin = "cūn",
        targetTranslation = "desa",
        correctAnswer = "desa",
        audioToSpeak = "村",
        pictureOptions = listOf(
            PictureOption("u84_s2_p2_opt7_1", "desa", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u84_s2_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u84_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u84_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "desa",
        sentenceWithBlank = "村 (________)",
        targetHanzi = "村",
        targetPinyin = "cūn",
        correctAnswer = "cun",
        keyboardKeys = listOf("c", "u", "n", "a", "e", "i", "o", "g", "b", "d", "h", "k"),
        audioToSpeak = "村"
    ),

    Exercise(
        id = "u84_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan di desa kami sekarang sudah dibangun semakin lebar dan rata.",
        targetHanzi = "我们 村 的 道路 现在 修 得 又 宽 又 平 。",
        targetPinyin = "Wǒmen cūn de dàolù xiànzài xiū de yòu kuān yòu píng .",
        wordChips = listOf("我们:Wǒmen", "村:cūn", "的:de", "道路:dàolù", "现在:xiànzài", "修:xiū", "得:de", "又:yòu", "宽:kuān", "又:yòu", "平:píng", "。:."),
        correctAnswer = "我们,村,的,道路,现在,修,得,又,宽,又,平,。",
        audioToSpeak = "我们村的道路现在修得又宽又平。"
    ),

    Exercise(
        id = "u84_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s2_p2_m10_1", "窗户", "chuānghu", "jendela"),
            MatchPairItem("u84_s2_p2_m10_2", "村", "cūn", "kampung / desa"),
            MatchPairItem("u84_s2_p2_m10_3", "清新", "qīngxīn", "segar"),
            MatchPairItem("u84_s2_p2_m10_4", "修", "xiū", "membangun / perbaiki")
        )
    )
)
