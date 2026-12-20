package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage5Part1Exercises = listOf(
    Exercise(
        id = "u102_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趟",
        targetPinyin = "tàng",
        targetTranslation = "satuan perjalanan",
        correctAnswer = "satuan perjalanan",
        audioToSpeak = "趟",
        pictureOptions = listOf(
            PictureOption("u102_s5_p1_opt1_1", "satuan perjalanan", "", R.drawable.art_tour_travel, true),
            PictureOption("u102_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u102_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u102_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u102_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minggu lalu dia melakukan dua kali perjalanan dinas ke cabang selatan untuk audit data.",
        targetHanzi = "上周 他 为了 核对 数据 专程 去 了 两 趟 分公司 。",
        targetPinyin = "Shàngzhōu tā wèile héduì shùjù zhuānchéng qù le liǎng tàng fēngōngsī .",
        wordChips = listOf("上周:Shàngzhōu", "他:tā", "为了:wèile", "核对:héduì", "数据:shùjù", "专程:zhuānchéng", "去:qù", "了:le", "两:liǎng", "趟:tàng", "分公司:fēngōngsī", "。:."),
        correctAnswer = "上周,他,为了,核对,数据,专程,去,了,两,趟,分公司,。",
        audioToSpeak = "上周他为了核对数据专程去了两趟分公司。"
    ),

    Exercise(
        id = "u102_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s5_p1_m3_1", "趟", "tàng", "satuan perjalanan"),
            MatchPairItem("u102_s5_p1_m3_2", "约", "yuē", "kira-kira / berjanji"),
            MatchPairItem("u102_s5_p1_m3_3", "专程", "zhuānchéng", "perjalanan khusus"),
            MatchPairItem("u102_s5_p1_m3_4", "面积", "miànjī", "luas wilayah")
        )
    ),

    Exercise(
        id = "u102_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan perjalanan",
        sentenceWithBlank = "趟 (________)",
        targetHanzi = "趟",
        targetPinyin = "tàng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "趟"
    ),

    Exercise(
        id = "u102_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Luas taman kota baru ini kira-kira lima puluh hektare dan ditanami ribuan pohon.",
        targetHanzi = "这 座 城市 公园 占地 面积 约 为 五十 公顷 。",
        targetPinyin = "Zhè zuò chéngshì gōngyuán zhàndì miànjī yuē wéi wǔshí gōngqǐng .",
        wordChips = listOf("这:Zhè", "座:zuò", "城市:chéngshì", "公园:gōngyuán", "占地:zhàndì", "面积:miànjī", "约:yuē", "为:wéi", "五十:wǔshí", "公顷:gōngqǐng", "。:."),
        correctAnswer = "这,座,城市,公园,占地,面积,约,为,五十,公顷,。",
        illustrationRes = 0,
        audioToSpeak = "这座城市公园占地面积约为五十公顷。"
    ),

    Exercise(
        id = "u102_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 趟 沿海 观光 列车 沿途 风景 十分 迷人 。",
        targetPinyin = "Zhè tàng yánhǎi guānguāng lièchē yántú fēngjǐng shífēn mírén .",
        targetTranslation = "Kereta wisata pesisir ini memiliki pemandangan sepanjang jalur yang sangat memesona.",
        correctAnswer = "Zhè tàng yánhǎi guānguāng lièchē yántú fēngjǐng shífēn mírén .\n这 趟 沿海 观光 列车 沿途 风景 十分 迷人 。",
        options = listOf(
            "Zhè tàng yánhǎi guānguāng lièchē yántú fēngjǐng shífēn mírén .\n这 趟 沿海 观光 列车 沿途 风景 十分 迷人 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "这趟沿海观光列车沿途风景十分迷人。"
    ),

    Exercise(
        id = "u102_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约",
        targetPinyin = "yuē",
        targetTranslation = "kira-kira / berjanji",
        correctAnswer = "kira-kira / berjanji",
        audioToSpeak = "约",
        pictureOptions = listOf(
            PictureOption("u102_s5_p1_opt7_1", "kira-kira / berjanji", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u102_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u102_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u102_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u102_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kira-kira / berjanji",
        sentenceWithBlank = "约 (________)",
        targetHanzi = "约",
        targetPinyin = "yuē",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "约"
    ),

    Exercise(
        id = "u102_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perjalanan naik kereta cepat ke kota sebelah memakan waktu kira-kira empat puluh menit.",
        targetHanzi = "坐 高铁 去 隔壁 城市 车程 约 需 四十 分钟 。",
        targetPinyin = "Zuò gāotiě qù gébì chéngshì chēchéng yuē xū sìshí fēnzhōng .",
        wordChips = listOf("坐:Zuò", "高铁:gāotiě", "去:qù", "隔壁:gébì", "城市:chéngshì", "车程:chēchéng", "约:yuē", "需:xū", "四十:sìshí", "分钟:fēnzhōng", "。:."),
        correctAnswer = "坐,高铁,去,隔壁,城市,车程,约,需,四十,分钟,。",
        audioToSpeak = "坐高铁去隔壁城市车程约需四十分钟。"
    ),

    Exercise(
        id = "u102_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s5_p1_m10_1", "趟", "tàng", "kali pergi-pulang"),
            MatchPairItem("u102_s5_p1_m10_2", "约", "yuē", "sekitar / kurang lebih"),
            MatchPairItem("u102_s5_p1_m10_3", "公顷", "gōngqǐng", "hektare"),
            MatchPairItem("u102_s5_p1_m10_4", "车程", "chēchéng", "waktu tempuh")
        )
    )
)

val bab102Stage5Part2Exercises = listOf(
    Exercise(
        id = "u102_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整个",
        targetPinyin = "zhěnggè",
        targetTranslation = "keseluruhan / seluruh",
        correctAnswer = "keseluruhan / seluruh",
        audioToSpeak = "整个",
        pictureOptions = listOf(
            PictureOption("u102_s5_p2_opt1_1", "keseluruhan / seluruh", "", R.drawable.art_edu_school, true),
            PictureOption("u102_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u102_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u102_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u102_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh tim menghabiskan satu bulan penuh untuk merampungkan sensus data kota.",
        targetHanzi = "整个 团队 花 了 整整 一个月 完成 数据 普查 。",
        targetPinyin = "Zhěnggè tuánduì huā le zhěngzhěng yígeyuè wánchéng shùjù pǔchá .",
        wordChips = listOf("整个:Zhěnggè", "团队:tuánduì", "花:huā", "了:le", "整整:zhěngzhěng", "一个月:yígeyuè", "完成:wánchéng", "数据:shùjù", "普查:pǔchá", "。:."),
        correctAnswer = "整个,团队,花,了,整整,一个月,完成,数据,普查,。",
        audioToSpeak = "整个团队花了整整一个月完成数据普查。"
    ),

    Exercise(
        id = "u102_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s5_p2_m3_1", "整个", "zhěnggè", "seluruh / keseluruhan"),
            MatchPairItem("u102_s5_p2_m3_2", "座", "zuò", "satuan gedung/jembatan"),
            MatchPairItem("u102_s5_p2_m3_3", "大桥", "dàqiáo", "jembatan besar"),
            MatchPairItem("u102_s5_p2_m3_4", "普查", "pǔchá", "sensus menyeluruh")
        )
    ),

    Exercise(
        id = "u102_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keseluruhan / seluruh",
        sentenceWithBlank = "整个 (________)",
        targetHanzi = "整个",
        targetPinyin = "zhěnggè",
        correctAnswer = "zhengge",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "s"),
        audioToSpeak = "整个"
    ),

    Exercise(
        id = "u102_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jembatan lintas laut yang baru dibangun ini memiliki panjang total dua puluh kilometer.",
        targetHanzi = "这 座 新建 跨海 大桥 全长 约 二十 公里 。",
        targetPinyin = "Zhè zuò xīnjiàn kuàhǎi dàqiáo quáncháng yuē èrshí gōnglǐ .",
        wordChips = listOf("这:Zhè", "座:zuò", "新建:xīnjiàn", "跨海:kuàhǎi", "大桥:dàqiáo", "全长:quáncháng", "约:yuē", "二十:èrshí", "公里:gōnglǐ", "。:."),
        correctAnswer = "这,座,新建,跨海,大桥,全长,约,二十,公里,。",
        illustrationRes = 0,
        audioToSpeak = "这座新建跨海大桥全长约二十公里。"
    ),

    Exercise(
        id = "u102_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "整个 街区 绿树 成荫 ， 绿化率 超过 百分之四十 。",
        targetPinyin = "Zhěnggè jiēqū lǜshù chéngyīn , lǜhuàlǜ chāoguò bǎifēnzhīsìshí .",
        targetTranslation = "Seluruh kawasan rindang oleh pepohonan hijau dengan rasio penghijauan di atas empat puluh persen.",
        correctAnswer = "Zhěnggè jiēqū lǜshù chéngyīn , lǜhuàlǜ chāoguò bǎifēnzhīsìshí .\n整个 街区 绿树 成荫 ， 绿化率 超过 百分之四十 。",
        options = listOf(
            "Zhěnggè jiēqū lǜshù chéngyīn , lǜhuàlǜ chāoguò bǎifēnzhīsìshí .\n整个 街区 绿树 成荫 ， 绿化率 超过 百分之四十 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "整个街区绿树成荫，绿化率超过百分之四十。"
    ),

    Exercise(
        id = "u102_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "座",
        targetPinyin = "zuò",
        targetTranslation = "satuan gedung / gunung / jembatan",
        correctAnswer = "satuan gedung / gunung / jembatan",
        audioToSpeak = "座",
        pictureOptions = listOf(
            PictureOption("u102_s5_p2_opt7_1", "satuan gedung / gunung / jembatan", "", R.drawable.art_tour_hotel, true),
            PictureOption("u102_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u102_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u102_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u102_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan gedung / gunung / jembatan",
        sentenceWithBlank = "座 (________)",
        targetHanzi = "座",
        targetPinyin = "zuò",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o", "a", "e", "i", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "座"
    ),

    Exercise(
        id = "u102_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pusat kota berdiri sebuah perpustakaan modern yang mampu menampung tiga ribu pembaca.",
        targetHanzi = "市中心 矗立 着 一 座 现代 化 大型 图书馆 。",
        targetPinyin = "Shìzhōngxīn chùlì zhe yí zuò xiàndài huà dàxíng túshūguǎn .",
        wordChips = listOf("市中心:Shìzhōngxīn", "矗立:chùlì", "着:zhe", "一:yí", "座:zuò", "现代:xiàndài", "化:huà", "大型:dàxíng", "图书馆:túshūguǎn", "。:."),
        correctAnswer = "市中心,矗立,着,一,座,现代,化,大型,图书馆,。",
        audioToSpeak = "市中心矗立着一座现代化大型图书馆。"
    ),

    Exercise(
        id = "u102_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s5_p2_m10_1", "整个", "zhěnggè", "seutuhnya"),
            MatchPairItem("u102_s5_p2_m10_2", "座", "zuò", "satuan bangunan"),
            MatchPairItem("u102_s5_p2_m10_3", "全长", "quáncháng", "panjang total"),
            MatchPairItem("u102_s5_p2_m10_4", "绿化率", "lǜhuàlǜ", "rasio ruang hijau")
        )
    )
)
