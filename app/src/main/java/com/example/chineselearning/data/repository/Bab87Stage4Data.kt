package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage4Part1Exercises = listOf(
    Exercise(
        id = "u87_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "破",
        targetPinyin = "pò",
        targetTranslation = "memecahkan rekor",
        correctAnswer = "memecahkan rekor",
        audioToSpeak = "破",
        pictureOptions = listOf(
            PictureOption("u87_s4_p1_opt1_1", "memecahkan rekor", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u87_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u87_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u87_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u87_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Atlet muda itu berhasil memecahkan rekor lari seratus meter sekolah.",
        targetHanzi = "那 位 选手 成功 破 了 学校 百米 纪录 。",
        targetPinyin = "Nà wèi xuǎnshǒu chénggōng pò le xuéxiào bǎimǐ jìlù .",
        wordChips = listOf("那:Nà", "位:wèi", "选手:xuǎnshǒu", "成功:chénggōng", "破:pò", "了:le", "学校:xuéxiào", "百米:bǎimǐ", "纪录:jìlù", "。:."),
        correctAnswer = "那,位,选手,成功,破,了,学校,百米,纪录,。",
        audioToSpeak = "那位选手成功破了学校百米纪录。"
    ),

    Exercise(
        id = "u87_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s4_p1_m3_1", "破", "pò", "memecahkan / rusak"),
            MatchPairItem("u87_s4_p1_m3_2", "强", "qiáng", "kuat / tangguh"),
            MatchPairItem("u87_s4_p1_m3_3", "纪录", "jìlù", "rekor"),
            MatchPairItem("u87_s4_p1_m3_4", "实力", "shílì", "kekuatan nyata")
        )
    ),

    Exercise(
        id = "u87_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memecahkan / rusak",
        sentenceWithBlank = "破 (________)",
        targetHanzi = "破",
        targetPinyin = "pò",
        correctAnswer = "po",
        keyboardKeys = listOf("p", "o", "a", "e", "i", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "破"
    ),

    Exercise(
        id = "u87_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lawan kali ini sangat tangguh, kita harus bersiap dengan penuh kesungguhan.",
        targetHanzi = "这次 对手 实力 很 强 ， 我们 必须 认真 备战 。",
        targetPinyin = "Zhècì duìshǒu shílì hěn qiáng , wǒmen bìxū rènzhēn bèizhàn .",
        wordChips = listOf("这次:Zhècì", "对手:duìshǒu", "实力:shílì", "很:hěn", "强:qiáng", "，:,", "我们:wǒmen", "必须:bìxū", "认真:rènzhēn", "备战:bèizhàn", "。:."),
        correctAnswer = "这次,对手,实力,很,强,，,我们,必须,认真,备战,。",
        illustrationRes = 0,
        audioToSpeak = "这次对手实力很强，我们必须认真备战。"
    ),

    Exercise(
        id = "u87_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 双 运动鞋 穿 了 三 年 ， 鞋底 已经 破 了 。",
        targetPinyin = "Zhè shuāng yùndòngxié chuān le sān nián , xiédǐ yǐjīng pò le .",
        targetTranslation = "Sepatu olahraga ini sudah dipakai tiga tahun, solnya sudah rusak.",
        correctAnswer = "Zhè shuāng yùndòngxié chuān le sān nián , xiédǐ yǐjīng pò le .\n这 双 运动鞋 穿 了 三 年 ， 鞋底 已经 破 了 。",
        options = listOf(
            "Zhè shuāng yùndòngxié chuān le sān nián , xiédǐ yǐjīng pò le .\n这 双 运动鞋 穿 了 三 年 ， 鞋底 已经 破 了 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn zhǔnshí guānmén .\n学校 的 图书馆 今天 晚上 八点 准时 关门 。"
        ),
        audioToSpeak = "这双运动鞋穿了三年，鞋底已经破了。"
    ),

    Exercise(
        id = "u87_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强",
        targetPinyin = "qiáng",
        targetTranslation = "kuat / tangguh",
        correctAnswer = "kuat / tangguh",
        audioToSpeak = "强",
        pictureOptions = listOf(
            PictureOption("u87_s4_p1_opt7_1", "kuat / tangguh", "", R.drawable.art_med_healthy, true),
            PictureOption("u87_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u87_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u87_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u87_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat / tangguh",
        sentenceWithBlank = "强 (________)",
        targetHanzi = "强",
        targetPinyin = "qiáng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "强"
    ),

    Exercise(
        id = "u87_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kualitas fisik dan tekad mental atlet renang ini sangat kuat.",
        targetHanzi = "这位 游泳 选手 的 身体 素质 非常 强 。",
        targetPinyin = "Zhèwèi yóuyǒng xuǎnshǒu de shēntǐ sùzhì fēicháng qiáng .",
        wordChips = listOf("这位:Zhèwèi", "游泳:yóuyǒng", "选手:xuǎnshǒu", "的:de", "身体:shēntǐ", "素质:sùzhì", "非常:fēicháng", "强:qiáng", "。:."),
        correctAnswer = "这位,游泳,选手,的,身体,素质,非常,强,。",
        audioToSpeak = "这位游泳选手的身体素质非常强。"
    ),

    Exercise(
        id = "u87_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s4_p1_m10_1", "破", "pò", "pecahkan / robek"),
            MatchPairItem("u87_s4_p1_m10_2", "强", "qiáng", "perkasa / kuat"),
            MatchPairItem("u87_s4_p1_m10_3", "备战", "bèizhàn", "persiapan tanding"),
            MatchPairItem("u87_s4_p1_m10_4", "素质", "sùzhì", "kualitas fisik")
        )
    )
)

val bab87Stage4Part2Exercises = listOf(
    Exercise(
        id = "u87_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球队",
        targetPinyin = "qiúduì",
        targetTranslation = "tim bola",
        correctAnswer = "tim bola",
        audioToSpeak = "球队",
        pictureOptions = listOf(
            PictureOption("u87_s4_p2_opt1_1", "tim bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u87_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u87_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u87_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u87_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim sepak bola ini sedang giat berlatih menyambut pertandingan final.",
        targetHanzi = "这 支 足球 球队 正在 积极 准备 决赛 。",
        targetPinyin = "Zhè zhī zúqiú qiúduì zhèngzài jījí zhǔnbèi juésài .",
        wordChips = listOf("这:Zhè", "支:zhī", "足球:zúqiú", "球队:qiúduì", "正在:zhèngzài", "积极:jījí", "准备:zhǔnbèi", "决赛:juésài", "。:."),
        correctAnswer = "这,支,足球,球队,正在,积极,准备,决赛,。",
        audioToSpeak = "这支足球球队正在积极准备决赛。"
    ),

    Exercise(
        id = "u87_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s4_p2_m3_1", "球队", "qiúduì", "tim bola"),
            MatchPairItem("u87_s4_p2_m3_2", "球迷", "qiúmí", "penggemar bola"),
            MatchPairItem("u87_s4_p2_m3_3", "决赛", "juésài", "babak final"),
            MatchPairItem("u87_s4_p2_m3_4", "欢呼", "huānhū", "bersorak gembira")
        )
    ),

    Exercise(
        id = "u87_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tim bola",
        sentenceWithBlank = "球队 (________)",
        targetHanzi = "球队",
        targetPinyin = "qiúduì",
        correctAnswer = "qiudui",
        keyboardKeys = listOf("q", "i", "u", "d", "a", "e", "o", "n", "g", "b", "c", "h"),
        audioToSpeak = "球队"
    ),

    Exercise(
        id = "u87_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para penggemar bola bersorak gembira saat bola berhasil masuk gawang.",
        targetHanzi = "进球 那 一 刻 ， 全场 球迷 激动 地 欢呼 起来 。",
        targetPinyin = "Jìnqiú nà yí kè , quánchǎng qiúmí jīdòng de huānhū qǐlái .",
        wordChips = listOf("进球:Jìnqiú", "那:nà", "一:yí", "刻:kè", "，:,", "全场:quánchǎng", "球迷:qiúmí", "激动:jīdòng", "地:de", "欢呼:huānhū", "起来:qǐlái", "。:."),
        correctAnswer = "进球,那,一,刻,，,全场,球迷,激动,地,欢呼,起来,。",
        illustrationRes = 0,
        audioToSpeak = "进球那一刻，全场球迷激动地欢呼起来。"
    ),

    Exercise(
        id = "u87_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 是 个 忠实 球迷 ， 从 不 错过 精彩 球赛 。",
        targetPinyin = "Bàba shì gè zhōngshí qiúmí , cóng bú cuòguò jīngcǎi qiúsài .",
        targetTranslation = "Ayah adalah penggemar bola setia, tidak pernah melewatkan pertandingan seru.",
        correctAnswer = "Bàba shì gè zhōngshí qiúmí , cóng bú cuòguò jīngcǎi qiúsài .\n爸爸 是 个 忠实 球迷 ， 从 不 错过 精彩 球赛 。",
        options = listOf(
            "Bàba shì gè zhōngshí qiúmí , cóng bú cuòguò jīngcǎi qiúsài .\n爸爸 是 个 忠实 球迷 ， 从 不 错过 精彩 球赛 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié yōuměi mírén .\n这 个 公园 的 秋天 风景 特别 优美 迷人 。"
        ),
        audioToSpeak = "爸爸是个忠实球迷，从不错过精彩球赛。"
    ),

    Exercise(
        id = "u87_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球迷",
        targetPinyin = "qiúmí",
        targetTranslation = "penggemar bola",
        correctAnswer = "penggemar bola",
        audioToSpeak = "球迷",
        pictureOptions = listOf(
            PictureOption("u87_s4_p2_opt7_1", "penggemar bola", "", R.drawable.art_two_friends, true),
            PictureOption("u87_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u87_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u87_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u87_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penggemar bola",
        sentenceWithBlank = "球迷 (________)",
        targetHanzi = "球迷",
        targetPinyin = "qiúmí",
        correctAnswer = "qiumi",
        keyboardKeys = listOf("q", "i", "u", "m", "a", "e", "o", "n", "g", "b", "c", "h"),
        audioToSpeak = "球迷"
    ),

    Exercise(
        id = "u87_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih baru membawa semangat juang yang tinggi bagi tim bola kami.",
        targetHanzi = "新 教练 给 球队 带来 了 很 大 的 信心 。",
        targetPinyin = "Xīn jiàoliàn gěi qiúduì dàilái le hěn dà de xìnxīn .",
        wordChips = listOf("新:Xīn", "教练:jiàoliàn", "给:gěi", "球队:qiúduì", "带来:dàilái", "了:le", "很:hěn", "大:dà", "的:de", "信心:xìnxīn", "。:."),
        correctAnswer = "新,教练,给,球队,带来,了,很,大,的,信心,。",
        audioToSpeak = "新教练给球队带来了很大的信心。"
    ),

    Exercise(
        id = "u87_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s4_p2_m10_1", "球队", "qiúduì", "kesebelasan / tim"),
            MatchPairItem("u87_s4_p2_m10_2", "球迷", "qiúmí", "suporter bola"),
            MatchPairItem("u87_s4_p2_m10_3", "进球", "jìnqiú", "mencetak gol"),
            MatchPairItem("u87_s4_p2_m10_4", "精彩", "jīngcǎi", "seru / memukau")
        )
    )
)
