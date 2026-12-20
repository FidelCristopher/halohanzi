package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 75: Investasi, Pendapatan & Pembangunan Ekonomi - STAGE 4
// =========================================================================

val bab75Stage4Part1Exercises = listOf(
    Exercise(
        id = "u75_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内",
        targetPinyin = "nèi",
        targetTranslation = "di dalam / dalam kurun",
        correctAnswer = "di dalam / dalam kurun",
        audioToSpeak = "内",
        pictureOptions = listOf(
            PictureOption("u75_s4_p1_opt1_1", "di dalam / dalam kurun", "", R.drawable.art_pos_in, true),
            PictureOption("u75_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u75_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u75_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u75_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam kurun tiga hari kerja pihak bank akan memproses pengajuan Anda.",
        targetHanzi = "三个 工作日 内 银行 将 办理 好 您 的 申请",
        targetPinyin = "Sānge gōngzuòrì nèi yínháng jiāng bànlǐ hǎo nín de shēnqǐng",
        wordChips = listOf("三个:Sānge", "工作日:gōngzuòrì", "内:nèi", "银行:yínháng", "将:jiāng", "办理:bànlǐ", "好:hǎo", "您:nín", "的:de", "申请:shēnqǐng"),
        correctAnswer = "三个,工作日,内,银行,将,办理,好,您,的,申请",
        audioToSpeak = "三个工作日内，银行将办理好您的申请。"
    ),

    Exercise(
        id = "u75_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s4_p1_m3_1", "内", "nèi", "di dalam / dalam kurun"),
            MatchPairItem("u75_s4_p1_m3_2", "全球", "quánqiú", "seluruh dunia / global"),
            MatchPairItem("u75_s4_p1_m3_3", "范围", "fànwéi", "cakupan / jangkauan"),
            MatchPairItem("u75_s4_p1_m3_4", "合作", "hézuò", "kerja sama")
        )
    ),

    Exercise(
        id = "u75_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di dalam / dalam kurun",
        sentenceWithBlank = "内 (________)",
        targetHanzi = "内",
        targetPinyin = "nèi",
        correctAnswer = "nei",
        keyboardKeys = listOf("n", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "内"
    ),

    Exercise(
        id = "u75_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merek teknologi inovatif ini memiliki jutaan pengguna di seluruh dunia.",
        targetHanzi = "这个 创新 品牌 在 全球 拥有 数百万 用户",
        targetPinyin = "Zhège chuàngxīn pǐnpái zài quánqiú yōngyǒu shùbǎiwàn yònghù",
        wordChips = listOf("这个:Zhège", "创新:chuàngxīn", "品牌:pǐnpái", "在:zài", "全球:quánqiú", "拥有:yōngyǒu", "数百万:shùbǎiwàn", "用户:yònghù"),
        correctAnswer = "这个,创新,品牌,在,全球,拥有,数百万,用户",
        illustrationRes = 0,
        audioToSpeak = "这个创新品牌在全球拥有数百万用户。"
    ),

    Exercise(
        id = "u75_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿色 可持续 发展 已 成为 全球 重要 趋势 。",
        targetPinyin = "Lǜsè kěchíxù fāzhǎn yǐ chéngwéi quánqiú zhòngyào qūshì .",
        targetTranslation = "Ekonomi hijau kini menjadi tren penting di seluruh dunia.",
        correctAnswer = "Lǜsè kěchíxù fāzhǎn yǐ chéngwéi quánqiú zhòngyào qūshì .\n绿色 可持续 发展 已 成为 全球 重要 趋势 。",
        options = listOf(
            "Lǜsè kěchíxù fāzhǎn yǐ chéngwéi quánqiú zhòngyào qūshì .\n绿色 可持续 发展 已 成为 全球 重要 趋势 。",
            "Zhōumò gōngyuán guǎngchǎng zǒngshì jùjí xǔduō kuàilè háizi .\n周末 公园 广场 总是 聚集 许多 快乐 孩子 。",
            "Zhèjiā chuántǒng cháguǎn měitiān jiēdài láizì gèdì yóukè .\n这家 传统 茶馆 每天 接待 来自 各地 游客 。"
        ),
        audioToSpeak = "绿色可持续发展已成为全球重要趋势。"
    ),

    Exercise(
        id = "u75_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全球",
        targetPinyin = "quánqiú",
        targetTranslation = "seluruh dunia / global",
        correctAnswer = "seluruh dunia / global",
        audioToSpeak = "全球",
        pictureOptions = listOf(
            PictureOption("u75_s4_p1_opt7_1", "seluruh dunia / global", "", R.drawable.art_tour_travel, true),
            PictureOption("u75_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u75_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u75_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u75_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seluruh dunia / global",
        sentenceWithBlank = "全球 (________)",
        targetHanzi = "全球",
        targetPinyin = "quánqiú",
        correctAnswer = "quanqiu",
        keyboardKeys = listOf("q", "u", "a", "n", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "全球"
    ),

    Exercise(
        id = "u75_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam lima tahun terakhir kota ini mengalami kemajuan ekonomi pesat.",
        targetHanzi = "过去 五年 内 这座 城市 经济 发展 迅速",
        targetPinyin = "Guòqù wǔnián nèi zhèzuò chéngshì jīngjì fāzhǎn xùnsù",
        wordChips = listOf("过去:Guòqù", "五年:wǔnián", "内:nèi", "这座:zhèzuò", "城市:chéngshì", "经济:jīngjì", "发展:fāzhǎn", "迅速:xùnsù"),
        correctAnswer = "过去,五年,内,这座,城市,经济,发展,迅速",
        audioToSpeak = "过去五年内这座城市经济发展迅速。"
    ),

    Exercise(
        id = "u75_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s4_p1_m10_1", "内", "nèi", "di dalam / dalam kurun"),
            MatchPairItem("u75_s4_p1_m10_2", "全球", "quánqiú", "global / seluruh dunia"),
            MatchPairItem("u75_s4_p1_m10_3", "趋势", "qūshì", "tren / kecenderungan"),
            MatchPairItem("u75_s4_p1_m10_4", "用户", "yònghù", "pengguna")
        )
    )
)

val bab75Stage4Part2Exercises = listOf(
    Exercise(
        id = "u75_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少见",
        targetPinyin = "shǎojiàn",
        targetTranslation = "langka / jarang ditemui",
        correctAnswer = "langka / jarang ditemui",
        audioToSpeak = "少见",
        pictureOptions = listOf(
            PictureOption("u75_s4_p2_opt1_1", "langka / jarang ditemui", "", R.drawable.art_log_question, true),
            PictureOption("u75_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u75_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u75_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u75_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laju pertumbuhan ekonomi secepat ini tergolong jarang ditemui di dunia.",
        targetHanzi = "如此 快速 的 经济 增长 速度 十分 少见",
        targetPinyin = "Rúcǐ kuàisù de jīngjì zēngzhǎng sùdù shífēn shǎojiàn",
        wordChips = listOf("如此:Rúcǐ", "快速:kuàisù", "的:de", "经济:jīngjì", "增长:zēngzhǎng", "速度:sùdù", "十分:shífēn", "少见:shǎojiàn"),
        correctAnswer = "如此,快速,的,经济,增长,速度,十分,少见",
        audioToSpeak = "如此快速的经济增长速度十分少见。"
    ),

    Exercise(
        id = "u75_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s4_p2_m3_1", "少见", "shǎojiàn", "langka / jarang ditemui"),
            MatchPairItem("u75_s4_p2_m3_2", "收入", "shōurù", "pendapatan / pemasukan"),
            MatchPairItem("u75_s4_p2_m3_3", "居民", "jūmín", "penduduk / warga"),
            MatchPairItem("u75_s4_p2_m3_4", "提高", "tígāo", "meningkat")
        )
    ),

    Exercise(
        id = "u75_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langka / jarang ditemui",
        sentenceWithBlank = "少见 (________)",
        targetHanzi = "少见",
        targetPinyin = "shǎojiàn",
        correctAnswer = "shaojian",
        keyboardKeys = listOf("s", "h", "a", "o", "j", "i", "n", "e", "u", "b", "d", "g"),
        audioToSpeak = "少见"
    ),

    Exercise(
        id = "u75_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tahun terakhir pendapatan rata-rata warga meningkat cukup pesat.",
        targetHanzi = "近 几年 居民 的 平均 收入 提高 了 不少",
        targetPinyin = "Jìn jǐnián jūmín de píngjūn shōurù tígāo le bùshǎo",
        wordChips = listOf("近:Jìn", "几年:jǐnián", "居民:jūmín", "的:de", "平均:píngjūn", "收入:shōurù", "提高:tígāo", "了:le", "不少:bùshǎo"),
        correctAnswer = "近,几年,居民,的,平均,收入,提高,了,不少",
        illustrationRes = 0,
        audioToSpeak = "近几年居民的平均收入提高了不少。"
    ),

    Exercise(
        id = "u75_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 公司 的 主要 收入 来自 软件 服务 。",
        targetPinyin = "Zhèjiā gōngsī de zhǔyào shōurù láizì ruǎnjiàn fúwù .",
        targetTranslation = "Pendapatan utama perusahaan ini berasal dari layanan teknologi perangkat lunak.",
        correctAnswer = "Zhèjiā gōngsī de zhǔyào shōurù láizì ruǎnjiàn fúwù .\n这家 公司 的 主要 收入 来自 软件 服务 。",
        options = listOf(
            "Zhèjiā gōngsī de zhǔyào shōurù láizì ruǎnjiàn fúwù .\n这家 公司 的 主要 收入 来自 软件 服务 。",
            "Nàsuǒ xuéxiào de jiànzhù fēnggé rónghé chuántǒng yìshù .\n那所 学校 的 建筑 风格 融合 传统 艺术 。",
            "Zhèwèi zuòjiā de zuìxīn xiǎoshuō jiǎngshù qīngchūn gùshi .\n这位 作家 的 最新 小说 讲述 青春 故事 。"
        ),
        audioToSpeak = "这家公司的主要收入来自软件服务。"
    ),

    Exercise(
        id = "u75_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收入",
        targetPinyin = "shōurù",
        targetTranslation = "pendapatan / pemasukan",
        correctAnswer = "pendapatan / pemasukan",
        audioToSpeak = "收入",
        pictureOptions = listOf(
            PictureOption("u75_s4_p2_opt7_1", "pendapatan / pemasukan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u75_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u75_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u75_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u75_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendapatan / pemasukan",
        sentenceWithBlank = "收入 (________)",
        targetHanzi = "收入",
        targetPinyin = "shōurù",
        correctAnswer = "shouru",
        keyboardKeys = listOf("s", "h", "o", "u", "r", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "收入"
    ),

    Exercise(
        id = "u75_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bakat unggul seperti dia sangat jarang ditemui di bidang ini.",
        targetHanzi = "像 他 这样 全面 的 专业 人才 十分 少见",
        targetPinyin = "Xiàng tā zhèyàng quánmiàn de zhuānyè réncái shífēn shǎojiàn",
        wordChips = listOf("像:Xiàng", "他:tā", "这样:zhèyàng", "全面:quánmiàn", "的:de", "专业:zhuānyè", "人才:réncái", "十分:shífēn", "少见:shǎojiàn"),
        correctAnswer = "像,他,这样,全面,的,专业,人才,十分,少见",
        audioToSpeak = "像他这样全面的专业人才十分少见。"
    ),

    Exercise(
        id = "u75_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s4_p2_m10_1", "内", "nèi", "di dalam"),
            MatchPairItem("u75_s4_p2_m10_2", "全球", "quánqiú", "global"),
            MatchPairItem("u75_s4_p2_m10_3", "少见", "shǎojiàn", "langka / jarang"),
            MatchPairItem("u75_s4_p2_m10_4", "收入", "shōurù", "pendapatan")
        )
    )
)
