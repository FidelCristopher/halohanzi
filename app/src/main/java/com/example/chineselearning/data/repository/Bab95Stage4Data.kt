package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage4Part1Exercises = listOf(
    Exercise(
        id = "u95_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "躺",
        targetPinyin = "tǎng",
        targetTranslation = "berbaring",
        correctAnswer = "berbaring",
        audioToSpeak = "躺",
        pictureOptions = listOf(
            PictureOption("u95_s4_p1_opt1_1", "berbaring", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u95_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u95_s4_p1_opt1_3", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u95_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u95_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seekor panda kecil berbaring santai di atas rumput hijau menikmati sinar matahari.",
        targetHanzi = "一 只 小熊猫 悠闲 地 躺 在 草地 上 晒 太阳 。",
        targetPinyin = "Yì zhī xiǎoxióngmāo yōuxián de tǎng zài cǎodì shàng shài tàiyáng .",
        wordChips = listOf("一:Yì", "只:zhī", "小熊猫:xiǎoxióngmāo", "悠闲:yōuxián", "地:de", "躺:tǎng", "在:zài", "草地:cǎodì", "上:shàng", "晒:shài", "太阳:tàiyáng", "。:."),
        correctAnswer = "一,只,小熊猫,悠闲,地,躺,在,草地,上,晒,太阳,。",
        audioToSpeak = "一只小熊猫悠闲地躺在草地上晒太阳。"
    ),

    Exercise(
        id = "u95_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s4_p1_m3_1", "躺", "tǎng", "berbaring"),
            MatchPairItem("u95_s4_p1_m3_2", "卫生", "wèishēng", "kebersihan / sanitasi"),
            MatchPairItem("u95_s4_p1_m3_3", "草地", "cǎodì", "padang rumput"),
            MatchPairItem("u95_s4_p1_m3_4", "整洁", "zhěngjié", "rapi dan bersih")
        )
    ),

    Exercise(
        id = "u95_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbaring",
        sentenceWithBlank = "躺 (________)",
        targetHanzi = "躺",
        targetPinyin = "tǎng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "躺"
    ),

    Exercise(
        id = "u95_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga kebersihan lingkungan umum membuat kota kita menjadi lebih bersih dan indah.",
        targetHanzi = "爱护 公共 卫生 能 让 城市 变得 更加 整洁 美丽 。",
        targetPinyin = "Àihù gōnggòng wèishēng néng ràng chéngshì biànde gèngjiā zhěngjié měilì .",
        wordChips = listOf("爱护:Àihù", "公共:gōnggòng", "卫生:wèishēng", "能:néng", "让:ràng", "城市:chéngshì", "变得:biànde", "更加:gèngjiā", "整洁:zhěngjié", "美丽:měilì", "。:."),
        correctAnswer = "爱护,公共,卫生,能,让,城市,变得,更加,整洁,美丽,。",
        illustrationRes = 0,
        audioToSpeak = "爱护公共卫生能让城市变得更加整洁美丽。"
    ),

    Exercise(
        id = "u95_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "几 头 鹿 静静 躺 在 树荫 下 休息 避暑 。",
        targetPinyin = "Jǐ tóu lù jìngjìng tǎng zài shùyīn xià xiūxi bìshǔ .",
        targetTranslation = "Beberapa ekor rusa berbaring tenang di bawah keteduhan pohon menghindari terik.",
        correctAnswer = "Jǐ tóu lù jìngjìng tǎng zài shùyīn xià xiūxi bìshǔ .\n几 头 鹿 静静 躺 在 树荫 下 休息 避暑 。",
        options = listOf(
            "Jǐ tóu lù jìngjìng tǎng zài shùyīn xià xiūxi bìshǔ .\n几 头 鹿 静静 躺 在 树荫 下 休息 避暑 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "几头鹿静静躺在树荫下休息避暑。"
    ),

    Exercise(
        id = "u95_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卫生",
        targetPinyin = "wèishēng",
        targetTranslation = "kebersihan / sanitasi",
        correctAnswer = "kebersihan / sanitasi",
        audioToSpeak = "卫生",
        pictureOptions = listOf(
            PictureOption("u95_s4_p1_opt7_1", "kebersihan / sanitasi", "", R.drawable.art_clean_bath, true),
            PictureOption("u95_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u95_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u95_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u95_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebersihan / sanitasi",
        sentenceWithBlank = "卫生 (________)",
        targetHanzi = "卫生",
        targetPinyin = "wèishēng",
        correctAnswer = "weisheng",
        keyboardKeys = listOf("w", "e", "i", "s", "h", "n", "g", "a", "o", "u", "b", "d"),
        audioToSpeak = "卫生"
    ),

    Exercise(
        id = "u95_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warga kompleks secara rutin membersihkan kebersihan tepi sungai bersama-sama.",
        targetHanzi = "社区 居民 定期 一起 清理 河岸 环境 卫生 。",
        targetPinyin = "Shèqū jūmín dìngqī yìqǐ qīnglǐ héàn huánjìng wèishēng .",
        wordChips = listOf("社区:Shèqū", "居民:jūmín", "定期:dìngqī", "一起:yìqǐ", "清理:qīnglǐ", "河岸:héàn", "环境:huánjìng", "卫生:wèishēng", "。:."),
        correctAnswer = "社区,居民,定期,一起,清理,河岸,环境,卫生,。",
        audioToSpeak = "社区居民定期一起清理河岸环境卫生。"
    ),

    Exercise(
        id = "u95_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s4_p1_m10_1", "躺", "tǎng", "tiduran / rebahan"),
            MatchPairItem("u95_s4_p1_m10_2", "卫生", "wèishēng", "kebersihan lingkungan"),
            MatchPairItem("u95_s4_p1_m10_3", "树荫", "shùyīn", "keteduhan pohon"),
            MatchPairItem("u95_s4_p1_m10_4", "清理", "qīnglǐ", "membersihkan")
        )
    )
)

val bab95Stage4Part2Exercises = listOf(
    Exercise(
        id = "u95_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜花",
        targetPinyin = "xiānhuā",
        targetTranslation = "bunga segar",
        correctAnswer = "bunga segar",
        audioToSpeak = "鲜花",
        pictureOptions = listOf(
            PictureOption("u95_s4_p2_opt1_1", "bunga segar", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u95_s4_p2_opt1_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u95_s4_p2_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u95_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taman botani di musim semi dipenuhi bunga segar yang indah dan mengundang kupu-kupu.",
        targetHanzi = "春天 的 植物园 里 盛开 着 一 朵朵 鲜花 。",
        targetPinyin = "Chūntiān de zhíwùyuán lǐ shèngkāi zhe yì duǒduǒ xiānhuā .",
        wordChips = listOf("春天:Chūntiān", "的:de", "植物园:zhíwùyuán", "里:lǐ", "盛开:shèngkāi", "着:zhe", "一:yì", "朵朵:duǒduǒ", "鲜花:xiānhuā", "。:."),
        correctAnswer = "春天,的,植物园,里,盛开,着,一,朵朵,鲜花,。",
        audioToSpeak = "春天的植物园里盛开着一朵朵鲜花。"
    ),

    Exercise(
        id = "u95_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s4_p2_m3_1", "鲜花", "xiānhuā", "bunga segar"),
            MatchPairItem("u95_s4_p2_m3_2", "熊", "xióng", "beruang"),
            MatchPairItem("u95_s4_p2_m3_3", "北极熊", "běijíxióng", "beruang kutub"),
            MatchPairItem("u95_s4_p2_m3_4", "蜜蜂", "mìfēng", "lebah madu")
        )
    ),

    Exercise(
        id = "u95_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga segar",
        sentenceWithBlank = "鲜花 (________)",
        targetHanzi = "鲜花",
        targetPinyin = "xiānhuā",
        correctAnswer = "xianhua",
        keyboardKeys = listOf("x", "i", "a", "n", "h", "u", "e", "o", "g", "b", "d", "s"),
        audioToSpeak = "鲜花"
    ),

    Exercise(
        id = "u95_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mencairnya es laut di Kutub Utara sangat memengaruhi kelangsungan hidup beruang kutub.",
        targetHanzi = "海冰 融化 严重 影响 了 北极 熊 的 生存 。",
        targetPinyin = "Hǎibīng rónghuà yánzhòng yǐngxiǎng le běijí xióng de shēngcún .",
        wordChips = listOf("海冰:Hǎibīng", "融化:rónghuà", "严重:yánzhòng", "影响:yǐngxiǎng", "了:le", "北极:běijí", "熊:xióng", "的:de", "生存:shēngcún", "。:."),
        correctAnswer = "海冰,融化,严重,影响,了,北极,熊,的,生存,。",
        illustrationRes = 0,
        audioToSpeak = "海冰融化严重影响了北极熊的生存。"
    ),

    Exercise(
        id = "u95_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 里 的 鲜花 只 供 欣赏 ， 请 不要 随意 采摘 。",
        targetPinyin = "Gōngyuán lǐ de xiānhuā zhǐ gōng xīnshǎng , qǐng búyào suíyì cǎizhāi .",
        targetTranslation = "Bunga segar di taman hanya untuk dinikmati, mohon jangan dipetik sembarangan.",
        correctAnswer = "Gōngyuán lǐ de xiānhuā zhǐ gōng xīnshǎng , qǐng búyào suíyì cǎizhāi .\n公园 里 的 鲜花 只 供 欣赏 ， 请 不要 随意 采摘 。",
        options = listOf(
            "Gōngyuán lǐ de xiānhuā zhǐ gōng xīnshǎng , qǐng búyào suíyì cǎizhāi .\n公园 里 的 鲜花 只 供 欣赏 ， 请 不要 随意 采摘 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "公园里的鲜花只供欣赏，请不要随意采摘。"
    ),

    Exercise(
        id = "u95_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熊",
        targetPinyin = "xióng",
        targetTranslation = "beruang",
        correctAnswer = "beruang",
        audioToSpeak = "熊",
        pictureOptions = listOf(
            PictureOption("u95_s4_p2_opt7_1", "beruang", "", R.drawable.art_weather_snow, true),
            PictureOption("u95_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u95_s4_p2_opt7_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u95_s4_p2_opt7_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u95_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beruang",
        sentenceWithBlank = "熊 (________)",
        targetHanzi = "熊",
        targetPinyin = "xióng",
        correctAnswer = "xiong",
        keyboardKeys = listOf("x", "i", "o", "n", "g", "a", "e", "u", "b", "d", "h", "s"),
        audioToSpeak = "熊"
    ),

    Exercise(
        id = "u95_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seekor beruang cokelat sedang menangkap ikan segar di tepi sungai gunung.",
        targetHanzi = "一 头 棕 熊 正在 河边 捕捞 新鲜 的 河鱼 。",
        targetPinyin = "Yì tóu zōng xióng zhèngzài hébiān bǔlāo xīnxiān de héyú .",
        wordChips = listOf("一:Yì", "头:tóu", "棕:zōng", "熊:xióng", "正在:zhèngzài", "河边:hébiān", "捕捞:bǔlāo", "新鲜:xīnxiān", "的:de", "河鱼:héyú", "。:."),
        correctAnswer = "一,头,棕,熊,正在,河边,捕捞,新鲜,的,河鱼,。",
        audioToSpeak = "一头棕熊正在河边捕捞新鲜的河鱼。"
    ),

    Exercise(
        id = "u95_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s4_p2_m10_1", "鲜花", "xiānhuā", "bunga mekar"),
            MatchPairItem("u95_s4_p2_m10_2", "熊", "xióng", "satwa beruang"),
            MatchPairItem("u95_s4_p2_m10_3", "海冰", "hǎibīng", "es laut"),
            MatchPairItem("u95_s4_p2_m10_4", "植物园", "zhíwùyuán", "kebun raya")
        )
    )
)
