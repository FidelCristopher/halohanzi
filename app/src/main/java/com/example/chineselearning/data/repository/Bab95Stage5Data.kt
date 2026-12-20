package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage5Part1Exercises = listOf(
    Exercise(
        id = "u95_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叶子",
        targetPinyin = "yèzi",
        targetTranslation = "daun",
        correctAnswer = "daun",
        audioToSpeak = "叶子",
        pictureOptions = listOf(
            PictureOption("u95_s5_p1_opt1_1", "daun", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u95_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u95_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u95_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daun hijau pohon mampu menyerap karbon dioksida dan melepaskan oksigen segar.",
        targetHanzi = "绿色 的 叶子 能 吸收 二氧化碳 并 释放 氧气 。",
        targetPinyin = "Lǜsè de yèzi néng xīshōu èryǎnghuàtàn bìng shìfàng yǎngqì .",
        wordChips = listOf("绿色:Lǜsè", "的:de", "叶子:yèzi", "能:néng", "吸收:xīshōu", "二氧化碳:èryǎnghuàtàn", "并:bìng", "释放:shìfàng", "氧气:yǎngqì", "。:."),
        correctAnswer = "绿色,的,叶子,能,吸收,二氧化碳,并,释放,氧气,。",
        audioToSpeak = "绿色的叶子能吸收二氧化碳并释放氧气。"
    ),

    Exercise(
        id = "u95_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s5_p1_m3_1", "叶子", "yèzi", "daun"),
            MatchPairItem("u95_s5_p1_m3_2", "一生", "yìshēng", "seumur hidup"),
            MatchPairItem("u95_s5_p1_m3_3", "氧气", "yǎngqì", "oksigen"),
            MatchPairItem("u95_s5_p1_m3_4", "贡献", "gòngxiàn", "kontribusi")
        )
    ),

    Exercise(
        id = "u95_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daun",
        sentenceWithBlank = "叶子 (________)",
        targetHanzi = "叶子",
        targetPinyin = "yèzi",
        correctAnswer = "yezi",
        keyboardKeys = listOf("y", "e", "z", "i", "a", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "叶子"
    ),

    Exercise(
        id = "u95_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ahli botani senior itu mendedikasikan seumur hidupnya untuk penelitian konservasi hutan.",
        targetHanzi = "这位 植物学家 把 一生 都 奉献 给 了 环保 事业 。",
        targetPinyin = "Zhèwèi zhíwùxuéjiā bǎ yìshēng dōu fèngxiàn gěi le huánbǎo shìyè .",
        wordChips = listOf("这位:Zhèwèi", "植物学家:zhíwùxuéjiā", "把:bǎ", "一生:yìshēng", "都:dōu", "奉献:fèngxiàn", "给:gěi", "了:le", "环保:huánbǎo", "事业:shìyè", "。:."),
        correctAnswer = "这位,植物学家,把,一生,都,奉献,给,了,环保,事业,。",
        illustrationRes = 0,
        audioToSpeak = "这位植物学家把一生都奉献给了环保事业。"
    ),

    Exercise(
        id = "u95_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 到 了 ， 银杏树 的 叶子 变成 了 金黄色 。",
        targetPinyin = "Qiūtiān dào le , yínxìngshù de yèzi biànchéng le jīnhuángsè .",
        targetTranslation = "Musim gugur tiba, daun pohon ginkgo berubah menjadi warna kuning keemasan.",
        correctAnswer = "Qiūtiān dào le , yínxìngshù de yèzi biànchéng le jīnhuángsè .\n秋天 到 了 ， 银杏树 的 叶子 变成 了 金黄色 。",
        options = listOf(
            "Qiūtiān dào le , yínxìngshù de yèzi biànchéng le jīnhuángsè .\n秋天 到 了 ， 银杏树 的 叶子 变成 了 金黄色 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "秋天到了，银杏树的叶子变成了金黄色。"
    ),

    Exercise(
        id = "u95_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一生",
        targetPinyin = "yìshēng",
        targetTranslation = "seumur hidup",
        correctAnswer = "seumur hidup",
        audioToSpeak = "一生",
        pictureOptions = listOf(
            PictureOption("u95_s5_p1_opt7_1", "seumur hidup", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u95_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u95_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u95_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u95_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seumur hidup",
        sentenceWithBlank = "一生 (________)",
        targetHanzi = "一生",
        targetPinyin = "yìshēng",
        correctAnswer = "yisheng",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "g", "a", "o", "u", "b", "d"),
        audioToSpeak = "一生"
    ),

    Exercise(
        id = "u95_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepanjang hidupnya, kakek menanam ribuan batang pohon di lereng gunung gersang.",
        targetHanzi = "爷爷 一生 在 荒山 上 亲手 栽下 了 上千 棵 树 。",
        targetPinyin = "Yéye yìshēng zài huāngshān shàng qīnshǒu zāixià le shàngqiān kē shù .",
        wordChips = listOf("爷爷:Yéye", "一生:yìshēng", "在:zài", "荒山:huāngshān", "上:shàng", "亲手:qīnshǒu", "栽下:zāixià", "了:le", "上千:shàngqiān", "棵:kē", "树:shù", "。:."),
        correctAnswer = "爷爷,一生,在,荒山,上,亲手,栽下,了,上千,棵,树,。",
        audioToSpeak = "爷爷一生在荒山上亲手栽下了上千棵树。"
    ),

    Exercise(
        id = "u95_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s5_p1_m10_1", "叶子", "yèzi", "helai daun"),
            MatchPairItem("u95_s5_p1_m10_2", "一生", "yìshēng", "sepanjang hidup"),
            MatchPairItem("u95_s5_p1_m10_3", "奉献", "fèngxiàn", "mendedikasikan"),
            MatchPairItem("u95_s5_p1_m10_4", "吸收", "xīshōu", "menyerap")
        )
    )
)

val bab95Stage5Part2Exercises = listOf(
    Exercise(
        id = "u95_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "植物",
        targetPinyin = "zhíwù",
        targetTranslation = "tumbuhan / tanaman",
        correctAnswer = "tumbuhan / tanaman",
        audioToSpeak = "植物",
        pictureOptions = listOf(
            PictureOption("u95_s5_p2_opt1_1", "tumbuhan / tanaman", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u95_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u95_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u95_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hutan hujan tropis menyimpan ribuan jenis tumbuhan langka yang sangat berharga.",
        targetHanzi = "热带 雨林 里 生长 着 数千 种 珍贵 植物 。",
        targetPinyin = "Rèdài yǔlín lǐ shēngzhǎng zhe shùqiān zhǒng zhēnguì zhíwù .",
        wordChips = listOf("热带:Rèdài", "雨林:yǔlín", "里:lǐ", "生长:shēngzhǎng", "着:zhe", "数千:shùqiān", "种:zhǒng", "珍贵:zhēnguì", "植物:zhíwù", "。:."),
        correctAnswer = "热带,雨林,里,生长,着,数千,种,珍贵,植物,。",
        audioToSpeak = "热带雨林里生长着数千种珍贵植物。"
    ),

    Exercise(
        id = "u95_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s5_p2_m3_1", "植物", "zhíwù", "tumbuhan / tanaman"),
            MatchPairItem("u95_s5_p2_m3_2", "种", "zhòng", "menanam"),
            MatchPairItem("u95_s5_p2_m3_3", "雨林", "yǔlín", "hutan hujan"),
            MatchPairItem("u95_s5_p2_m3_4", "树苗", "shùmiáo", "bibit pohon")
        )
    ),

    Exercise(
        id = "u95_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuhan / tanaman",
        sentenceWithBlank = "植物 (________)",
        targetHanzi = "植物",
        targetPinyin = "zhíwù",
        correctAnswer = "zhiwu",
        keyboardKeys = listOf("z", "h", "i", "w", "u", "a", "e", "o", "n", "g", "b", "d"),
        audioToSpeak = "植物"
    ),

    Exercise(
        id = "u95_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada Hari Menanam Pohon, para murid menanam banyak bibit pohon di bukit.",
        targetHanzi = "植树节 那天 ， 同学们 在 山坡 上 种 了 许多 树苗 。",
        targetPinyin = "Zhíshùjié nàtiān , tóngxuémen zài shānpō shàng zhòng le xǔduō shùmiáo .",
        wordChips = listOf("植树节:Zhíshùjié", "那天:nàtiān", "，:,", "同学们:tóngxuémen", "在:zài", "山坡:shānpō", "上:shàng", "种:zhòng", "了:le", "许多:xǔduō", "树苗:shùmiáo", "。:."),
        correctAnswer = "植树节,那天,，,同学们,在,山坡,上,种,了,许多,树苗,。",
        illustrationRes = 0,
        audioToSpeak = "植树节那天，同学们在山坡上种了许多树苗。"
    ),

    Exercise(
        id = "u95_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿色 植物 不仅 美化 环境 ， 还 能 净化 空气 。",
        targetPinyin = "Lǜsè zhíwù bùjǐn měihuà huánjìng , hái néng jìnghuà kōngqì .",
        targetTranslation = "Tumbuhan hijau tidak hanya memperindah lingkungan, tetapi juga menjernihkan udara.",
        correctAnswer = "Lǜsè zhíwù bùjǐn měihuà huánjìng , hái néng jìnghuà kōngqì .\n绿色 植物 不仅 美化 环境 ， 还 能 净化 空气 。",
        options = listOf(
            "Lǜsè zhíwù bùjǐn měihuà huánjìng , hái néng jìnghuà kōngqì .\n绿色 植物 不仅 美化 环境 ， 还 能 净化 空气 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "绿色植物不仅美化环境，还能净化空气。"
    ),

    Exercise(
        id = "u95_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种",
        targetPinyin = "zhòng",
        targetTranslation = "menanam",
        correctAnswer = "menanam",
        audioToSpeak = "种",
        pictureOptions = listOf(
            PictureOption("u95_s5_p2_opt7_1", "menanam", "", R.drawable.art_hobby_painting, true),
            PictureOption("u95_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u95_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u95_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u95_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menanam",
        sentenceWithBlank = "种 (________)",
        targetHanzi = "种",
        targetPinyin = "zhòng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "s"),
        audioToSpeak = "种"
    ),

    Exercise(
        id = "u95_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menanam lebih banyak pohon dan bunga membuat bumi kita semakin hijau dan lestari.",
        targetHanzi = "多 种 树 和 花草 ， 让 我们 的 地球 更加 绿色 。",
        targetPinyin = "Duō zhòng shù hé huācǎo , ràng wǒmen de dìqiú gèngjiā lǜsè .",
        wordChips = listOf("多:Duō", "种:zhòng", "树:shù", "和:hé", "花草:huācǎo", "，:,", "让:ràng", "我们:wǒmen", "的:de", "地球:dìqiú", "更加:gèngjiā", "绿色:lǜsè", "。:."),
        correctAnswer = "多,种,树,和,花草,，,让,我们,的,地球,更加,绿色,。",
        audioToSpeak = "多种树和花草，让我们的地球更加绿色。"
    ),

    Exercise(
        id = "u95_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s5_p2_m10_1", "植物", "zhíwù", "flora / tanaman"),
            MatchPairItem("u95_s5_p2_m10_2", "种树", "zhòngshù", "menanam pohon"),
            MatchPairItem("u95_s5_p2_m10_3", "净化", "jìnghuà", "menjernihkan"),
            MatchPairItem("u95_s5_p2_m10_4", "地球", "dìqiú", "bumi")
        )
    )
)
