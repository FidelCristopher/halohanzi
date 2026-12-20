package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage4Part1Exercises = listOf(
    Exercise(
        id = "u100_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相比",
        targetPinyin = "xiāngbǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "相比",
        pictureOptions = listOf(
            PictureOption("u100_s4_p1_opt1_1", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u100_s4_p1_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u100_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u100_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dibandingkan versi lama, perangkat lunak baru ini bekerja jauh lebih cepat dan stabil.",
        targetHanzi = "与 旧版 软件 相比 ， 新版 运行 速度 提升 显着 。",
        targetPinyin = "Yǔ jiùbǎn ruǎnjiàn xiāngbǐ , xīnbǎn yùnxíng sùdù tíshēng xiǎnzhù .",
        wordChips = listOf("与:Yǔ", "旧版:jiùbǎn", "软件:ruǎnjiàn", "相比:xiāngbǐ", "，:,", "新版:xīnbǎn", "运行:yùnxíng", "速度:sùdù", "提升:tíshēng", "显着:xiǎnzhù", "。:."),
        correctAnswer = "与,旧版,软件,相比,，,新版,运行,速度,提升,显着,。",
        audioToSpeak = "与旧版软件相比，新版运行速度提升显着。"
    ),

    Exercise(
        id = "u100_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s4_p1_m3_1", "相比", "xiāngbǐ", "dibandingkan dengan"),
            MatchPairItem("u100_s4_p1_m3_2", "相同", "xiāngtóng", "sama / identik"),
            MatchPairItem("u100_s4_p1_m3_3", "显着", "xiǎnzhù", "signifikan / nyata"),
            MatchPairItem("u100_s4_p1_m3_4", "相对", "xiāngduì", "relatif")
        )
    ),

    Exercise(
        id = "u100_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibandingkan dengan",
        sentenceWithBlank = "相比 (________)",
        targetHanzi = "相比",
        targetPinyin = "xiāngbǐ",
        correctAnswer = "xiangbi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "b", "e", "o", "u", "d", "h", "s"),
        audioToSpeak = "相比"
    ),

    Exercise(
        id = "u100_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun keduanya memakai bahan baku yang sama, detail pengerjaannya menunjukkan perbedaan besar.",
        targetHanzi = "虽然 原料 相同 ， 但 精细 工艺 决定 了 最终 品质 。",
        targetPinyin = "Suīrán yuánliào xiāngtóng , dàn jīngxì gōngyì juédìng le zuìzhōng pǐnzhì .",
        wordChips = listOf("虽然:Suīrán", "原料:yuánliào", "相同:xiāngtóng", "，:,", "但:dàn", "精细:jīngxì", "工艺:gōngyì", "决定:juédìng", "了:le", "最终:zuìzhōng", "品质:pǐnzhì", "。:."),
        correctAnswer = "虽然,原料,相同,，,但,精细,工艺,决定,了,最终,品质,。",
        illustrationRes = 0,
        audioToSpeak = "虽然原料相同，但精细工艺决定了最终品质。"
    ),

    Exercise(
        id = "u100_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "相比 之下 ， 第二 套 方案 相对 而言 更加 实用 。",
        targetPinyin = "Xiāngbǐ zhīxià , dìèr tào fāngàn xiāngduì éryán gèngjiā shíyòng .",
        targetTranslation = "Sebagai perbandingan, rencana kedua relatif lebih praktis digunakan.",
        correctAnswer = "Xiāngbǐ zhīxià , dìèr tào fāngàn xiāngduì éryán gèngjiā shíyòng .\n相比 之下 ， 第二 套 方案 相对 而言 更加 实用 。",
        options = listOf(
            "Xiāngbǐ zhīxià , dìèr tào fāngàn xiāngduì éryán gèngjiā shíyòng .\n相比 之下 ， 第二 套 方案 相对 而言 更加 实用 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "相比之下，第二套方案相对而言更加实用。"
    ),

    Exercise(
        id = "u100_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相同",
        targetPinyin = "xiāngtóng",
        targetTranslation = "sama / identik",
        correctAnswer = "sama / identik",
        audioToSpeak = "相同",
        pictureOptions = listOf(
            PictureOption("u100_s4_p1_opt7_1", "sama / identik", "", R.drawable.art_two_friends, true),
            PictureOption("u100_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u100_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u100_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u100_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama / identik",
        sentenceWithBlank = "相同 (________)",
        targetHanzi = "相同",
        targetPinyin = "xiāngtóng",
        correctAnswer = "xiangtong",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "t", "o", "e", "u", "b", "d", "s"),
        audioToSpeak = "相同"
    ),

    Exercise(
        id = "u100_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua penguji memberikan skor yang hampir sama terhadap kualitas presentasi tim kami.",
        targetHanzi = "两 位 考官 给出 的 评分 结果 几乎 完全 相同 。",
        targetPinyin = "Liǎng wèi kǎoguān gěichū de píngfēn jiéguǒ jīhū wánquán xiāngtóng .",
        wordChips = listOf("两:Liǎng", "位:wèi", "考官:kǎoguān", "给出:gěichū", "的:de", "评分:píngfēn", "结果:jiéguǒ", "几乎:jīhū", "完全:wánquán", "相同:xiāngtóng", "。:."),
        correctAnswer = "两,位,考官,给出,的,评分,结果,几乎,完全,相同,。",
        audioToSpeak = "两位考官给出的评分结果几乎完全相同。"
    ),

    Exercise(
        id = "u100_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s4_p1_m10_1", "相比", "xiāngbǐ", "membandingkan"),
            MatchPairItem("u100_s4_p1_m10_2", "相同", "xiāngtóng", "persis sama"),
            MatchPairItem("u100_s4_p1_m10_3", "实用", "shíyòng", "praktis digunakan"),
            MatchPairItem("u100_s4_p1_m10_4", "原料", "yuánliào", "bahan baku")
        )
    )
)

val bab100Stage4Part2Exercises = listOf(
    Exercise(
        id = "u100_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优点",
        targetPinyin = "yōudiǎn",
        targetTranslation = "kelebihan / keunggulan",
        correctAnswer = "kelebihan / keunggulan",
        audioToSpeak = "优点",
        pictureOptions = listOf(
            PictureOption("u100_s4_p2_opt1_1", "kelebihan / keunggulan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u100_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u100_s4_p2_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u100_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap sistem memiliki kelebihan sekaligus kekurangan sehingga perlu dinilai secara seimbang.",
        targetHanzi = "任何 系统 都 既有 优点 ， 也 有 不足 ， 要 客观看待 。",
        targetPinyin = "Rènhé xìtǒng dōu jìyǒu yōudiǎn , yě yǒu bùzú , yào kèguānkàndài .",
        wordChips = listOf("任何:Rènhé", "系统:xìtǒng", "都:dōu", "既有:jìyǒu", "优点:yōudiǎn", "，:,", "也:yě", "有:yǒu", "不足:bùzú", "，:,", "要:yào", "客观看待:kèguānkàndài", "。:."),
        correctAnswer = "任何,系统,都,既有,优点,，,也,有,不足,，,要,客观看待,。",
        audioToSpeak = "任何系统都既有优点，也有不足，要客观看待。"
    ),

    Exercise(
        id = "u100_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s4_p2_m3_1", "优点", "yōudiǎn", "kelebihan / keunggulan"),
            MatchPairItem("u100_s4_p2_m3_2", "优秀", "yōuxiù", "unggul / luar biasa"),
            MatchPairItem("u100_s4_p2_m3_3", "不足", "bùzú", "kekurangan"),
            MatchPairItem("u100_s4_p2_m3_4", "利弊", "lìbì", "untung rugi")
        )
    ),

    Exercise(
        id = "u100_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelebihan / keunggulan",
        sentenceWithBlank = "优点 (________)",
        targetHanzi = "优点",
        targetPinyin = "yōudiǎn",
        correctAnswer = "youdian",
        keyboardKeys = listOf("y", "o", "u", "d", "i", "a", "n", "e", "g", "b", "h", "s"),
        audioToSpeak = "优点"
    ),

    Exercise(
        id = "u100_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk desain yang unggul tidak hanya indah dipandang, tetapi juga nyaman digunakan sehari-hari.",
        targetHanzi = "优秀 的 产品 不仅 外观 精美 ， 而且 体验 极佳 。",
        targetPinyin = "Yōuxiù de chǎnpǐn bùjǐn wàiguān jīngměi , érqiě tǐyàn jíjiā .",
        wordChips = listOf("优秀:Yōuxiù", "的:de", "产品:chǎnpǐn", "不仅:bùjǐn", "外观:wàiguān", "精美:jīngměi", "，:,", "而且:érqiě", "体验:tǐyàn", "极佳:jíjiā", "。:."),
        correctAnswer = "优秀,的,产品,不仅,外观,精美,，,而且,体验,极佳,。",
        illustrationRes = 0,
        audioToSpeak = "优秀的产品不仅外观精美，而且体验极佳。"
    ),

    Exercise(
        id = "u100_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "善于 发现 他人 的 优点 是 团队 进步 的 关键 。",
        targetPinyin = "Shànyú fāxiàn tārén de yōudiǎn shì tuánduì jìnbù de guānjiàn .",
        targetTranslation = "Pandai melihat kelebihan orang lain adalah kunci kemajuan sebuah tim.",
        correctAnswer = "Shànyú fāxiàn tārén de yōudiǎn shì tuánduì jìnbù de guānjiàn .\n善于 发现 他人 的 优点 是 团队 进步 的 关键 。",
        options = listOf(
            "Shànyú fāxiàn tārén de yōudiǎn shì tuánduì jìnbù de guānjiàn .\n善于 发现 他人 的 优点 是 团队 进步 的 关键 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "善于发现他人的优点是团队进步的关键。"
    ),

    Exercise(
        id = "u100_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优秀",
        targetPinyin = "yōuxiù",
        targetTranslation = "unggul / luar biasa",
        correctAnswer = "unggul / luar biasa",
        audioToSpeak = "优秀",
        pictureOptions = listOf(
            PictureOption("u100_s4_p2_opt7_1", "unggul / luar biasa", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u100_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u100_s4_p2_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u100_s4_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u100_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unggul / luar biasa",
        sentenceWithBlank = "优秀 (________)",
        targetHanzi = "优秀",
        targetPinyin = "yōuxiù",
        correctAnswer = "youxiu",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "e", "n", "g", "b", "d", "s"),
        audioToSpeak = "优秀"
    ),

    Exercise(
        id = "u100_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena kualitas layanan sangat unggul, hotel ini memperoleh peringkat tertinggi dari tamu.",
        targetHanzi = "凭借 优秀 的 服务 质量 ， 这家 酒店 获得 最高 评价 。",
        targetPinyin = "Píngjiè yōuxiù de fúwù zhìliàng , zhèjiā jiǔdiàn huòdé zuìgāo píngjià .",
        wordChips = listOf("凭借:Píngjiè", "优秀:yōuxiù", "的:de", "服务:fúwù", "质量:zhìliàng", "，:,", "这家:zhèjiā", "酒店:jiǔdiàn", "获得:huòdé", "最高:zuìgāo", "评价:píngjià", "。:."),
        correctAnswer = "凭借,优秀,的,服务,质量,，,这家,酒店,获得,最高,评价,。",
        audioToSpeak = "凭借优秀的服务质量，这家酒店获得最高评价。"
    ),

    Exercise(
        id = "u100_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s4_p2_m10_1", "优点", "yōudiǎn", "nilai lebih"),
            MatchPairItem("u100_s4_p2_m10_2", "优秀", "yōuxiù", "berprestasi / prima"),
            MatchPairItem("u100_s4_p2_m10_3", "体验", "tǐyàn", "pengalaman pakai"),
            MatchPairItem("u100_s4_p2_m10_4", "最高", "zuìgāo", "tertinggi")
        )
    )
)
