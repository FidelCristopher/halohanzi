package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage2Part1Exercises = listOf(
    Exercise(
        id = "u92_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国籍",
        targetPinyin = "guójí",
        targetTranslation = "kewarganegaraan",
        correctAnswer = "kewarganegaraan",
        audioToSpeak = "国籍",
        pictureOptions = listOf(
            PictureOption("u92_s2_p1_opt1_1", "kewarganegaraan", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u92_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u92_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u92_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u92_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran seni internasional ini mengundang pelukis dari berbagai kewarganegaraan.",
        targetHanzi = "这次 国际 艺术展 邀请 了 不同 国籍 的 画家 。",
        targetPinyin = "Zhècì guójì yìshùzhǎn yāoqǐng le bùtóng guójí de huàjiā .",
        wordChips = listOf("这次:Zhècì", "国际:guójì", "艺术展:yìshùzhǎn", "邀请:yāoqǐng", "了:le", "不同:bùtóng", "国籍:guójí", "的:de", "画家:huàjiā", "。:."),
        correctAnswer = "这次,国际,艺术展,邀请,了,不同,国籍,的,画家,。",
        audioToSpeak = "这次国际艺术展邀请了不同国籍的画家。"
    ),

    Exercise(
        id = "u92_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s2_p1_m3_1", "国籍", "guójí", "kewarganegaraan"),
            MatchPairItem("u92_s2_p1_m3_2", "看法", "kànfǎ", "pandangan / pendapat"),
            MatchPairItem("u92_s2_p1_m3_3", "画家", "huàjiā", "pelukis"),
            MatchPairItem("u92_s2_p1_m3_4", "审美", "shěnměi", "estetika")
        )
    ),

    Exercise(
        id = "u92_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kewarganegaraan",
        sentenceWithBlank = "国籍 (________)",
        targetHanzi = "国籍",
        targetPinyin = "guójí",
        correctAnswer = "guoji",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "n", "b", "d", "h", "s"),
        audioToSpeak = "国籍"
    ),

    Exercise(
        id = "u92_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang memiliki pandangan berbeda terhadap gaya seni rupa modern.",
        targetHanzi = "每个人 对 现代 艺术 风格 都 有 不同 的 看法 。",
        targetPinyin = "Měigèrén duì xiàndài yìshù fēnggé dōu yǒu bùtóng de kànfǎ .",
        wordChips = listOf("每个人:Měigèrén", "对:duì", "现代:xiàndài", "艺术:yìshù", "风格:fēnggé", "都:dōu", "有:yǒu", "不同:bùtóng", "的:de", "看法:kànfǎ", "。:."),
        correctAnswer = "每个人,对,现代,艺术,风格,都,有,不同,的,看法,。",
        illustrationRes = 0,
        audioToSpeak = "每个人对现代艺术风格都有不同的看法。"
    ),

    Exercise(
        id = "u92_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "艺术 没有 国界 ， 不分 国籍 都 能 感受到 美 。",
        targetPinyin = "Yìshù méiyǒu guójiè , bùfēn guójí dōu néng gǎnshòudào měi .",
        targetTranslation = "Seni tidak mengenal batas negara, tanpa memandang kewarganegaraan semua dapat merasakan keindahan.",
        correctAnswer = "Yìshù méiyǒu guójiè , bùfēn guójí dōu néng gǎnshòudào měi .\n艺术 没有 国界 ， 不分 国籍 都 能 感受到 美 。",
        options = listOf(
            "Yìshù méiyǒu guójiè , bùfēn guójí dōu néng gǎnshòudào měi .\n艺术 没有 国界 ， 不分 国籍 都 能 感受到 美 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "艺术没有国界，不分国籍都能感受到美。"
    ),

    Exercise(
        id = "u92_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看法",
        targetPinyin = "kànfǎ",
        targetTranslation = "pandangan / pendapat",
        correctAnswer = "pandangan / pendapat",
        audioToSpeak = "看法",
        pictureOptions = listOf(
            PictureOption("u92_s2_p1_opt7_1", "pandangan / pendapat", "", R.drawable.art_log_question, true),
            PictureOption("u92_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u92_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u92_s2_p1_opt7_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u92_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pandangan / pendapat",
        sentenceWithBlank = "看法 (________)",
        targetHanzi = "看法",
        targetPinyin = "kànfǎ",
        correctAnswer = "kanfa",
        keyboardKeys = listOf("k", "a", "n", "f", "e", "i", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "看法"
    ),

    Exercise(
        id = "u92_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam diskusi sastra, silakan utarakan pandangan Anda dengan bebas.",
        targetHanzi = "在 文学 讨论会 上 ， 请 大家 谈谈 自己 的 看法 。",
        targetPinyin = "Zài wénxué tǎolùnhuì shàng , qǐng dàjiā tántan zìjǐ de kànfǎ .",
        wordChips = listOf("在:Zài", "文学:wénxué", "讨论会:tǎolùnhuì", "上:shàng", "，:,", "请:qǐng", "大家:dàjiā", "谈谈:tántan", "自己:zìjǐ", "的:de", "看法:kànfǎ", "。:."),
        correctAnswer = "在,文学,讨论会,上,，,请,大家,谈谈,自己,的,看法,。",
        audioToSpeak = "在文学讨论会上，请大家谈谈自己的看法。"
    ),

    Exercise(
        id = "u92_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s2_p1_m10_1", "国籍", "guójí", "kebangsaan"),
            MatchPairItem("u92_s2_p1_m10_2", "看法", "kànfǎ", "pendapat / opini"),
            MatchPairItem("u92_s2_p1_m10_3", "文学", "wénxué", "sastra"),
            MatchPairItem("u92_s2_p1_m10_4", "风格", "fēnggé", "gaya seni")
        )
    )
)

val bab92Stage2Part2Exercises = listOf(
    Exercise(
        id = "u92_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拉",
        targetPinyin = "lā",
        targetTranslation = "menarik / menggesek",
        correctAnswer = "menarik / menggesek",
        audioToSpeak = "拉",
        pictureOptions = listOf(
            PictureOption("u92_s2_p2_opt1_1", "menarik / menggesek", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u92_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u92_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u92_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u92_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan sangat mahir menggesek biola di acara pameran seni sekolah.",
        targetHanzi = "妹妹 在 校园 艺术节 上 精彩 地 拉 小提琴 。",
        targetPinyin = "Mèimei zài xiàoyuán yìshùjié shàng jīngcǎi de lā xiǎotíqín .",
        wordChips = listOf("妹妹:Mèimei", "在:zài", "校园:xiàoyuán", "艺术节:yìshùjié", "上:shàng", "精彩:jīngcǎi", "地:de", "拉:lā", "小提琴:xiǎotíqín", "。:."),
        correctAnswer = "妹妹,在,校园,艺术节,上,精彩,地,拉,小提琴,。",
        audioToSpeak = "妹妹在校园艺术节上精彩地拉小提琴。"
    ),

    Exercise(
        id = "u92_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s2_p2_m3_1", "拉", "lā", "menarik / menggesek"),
            MatchPairItem("u92_s2_p2_m3_2", "其中", "qízhōng", "di antaranya"),
            MatchPairItem("u92_s2_p2_m3_3", "小提琴", "xiǎotíqín", "biola"),
            MatchPairItem("u92_s2_p2_m3_4", "雕塑", "diāosù", "patung / seni pahat")
        )
    ),

    Exercise(
        id = "u92_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik / menggesek",
        sentenceWithBlank = "拉 (________)",
        targetHanzi = "拉",
        targetPinyin = "lā",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "拉"
    ),

    Exercise(
        id = "u92_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pameran ini menampilkan lima puluh karya, di antaranya sepuluh berupa patung perunggu.",
        targetHanzi = "展览 展出 五十 件 作品 ， 其中 十 件 是 雕塑 。",
        targetPinyin = "Zhǎnlǎn zhǎnchū wǔshí jiàn zuòpǐn , qízhōng shí jiàn shì diāosù .",
        wordChips = listOf("展览:Zhǎnlǎn", "展出:zhǎnchū", "五十:wǔshí", "件:jiàn", "作品:zuòpǐn", "，:,", "其中:qízhōng", "十:shí", "件:jiàn", "是:shì", "雕塑:diāosù", "。:."),
        correctAnswer = "展览,展出,五十,件,作品,，,其中,十,件,是,雕塑,。",
        illustrationRes = 0,
        audioToSpeak = "展览展出五十件作品，其中十件是雕塑。"
    ),

    Exercise(
        id = "u92_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "拉开 窗帘 后 ， 阳光 照 在 那 幅 油画 上 。",
        targetPinyin = "Lākāi chuānglián hòu , yángguāng zhào zài nà fú yóuhuà shàng .",
        targetTranslation = "Setelah tirai ditarik terbuka, sinar matahari menyinari lukisan cat minyak itu.",
        correctAnswer = "Lākāi chuānglián hòu , yángguāng zhào zài nà fú yóuhuà shàng .\n拉开 窗帘 后 ， 阳光 照 在 那 幅 油画 上 。",
        options = listOf(
            "Lākāi chuānglián hòu , yángguāng zhào zài nà fú yóuhuà shàng .\n拉开 窗帘 后 ， 阳光 照 在 那 幅 油画 上 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "拉开窗帘后，阳光照在那幅油画上。"
    ),

    Exercise(
        id = "u92_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其中",
        targetPinyin = "qízhōng",
        targetTranslation = "di antaranya",
        correctAnswer = "di antaranya",
        audioToSpeak = "其中",
        pictureOptions = listOf(
            PictureOption("u92_s2_p2_opt7_1", "di antaranya", "", R.drawable.art_pos_in, true),
            PictureOption("u92_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u92_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u92_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u92_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di antaranya",
        sentenceWithBlank = "其中 (________)",
        targetHanzi = "其中",
        targetPinyin = "qízhōng",
        correctAnswer = "qizhong",
        keyboardKeys = listOf("q", "i", "z", "h", "o", "n", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "其中"
    ),

    Exercise(
        id = "u92_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak pembaca terpesona oleh keindahan bahasa di dalam buku ini.",
        targetHanzi = "读完 这 本 散文集 ， 我 深深 陶醉 在 其中 。",
        targetPinyin = "Dúwán zhè běn sǎnwénjí , wǒ shēnshēn táozuì zài qízhōng .",
        wordChips = listOf("读完:Dúwán", "这:zhè", "本:běn", "散文集:sǎnwénjí", "，:,", "我:wǒ", "深深:shēnshēn", "陶醉:táozuì", "在:zài", "其中:qízhōng", "。:."),
        correctAnswer = "读完,这,本,散文集,，,我,深深,陶醉,在,其中,。",
        audioToSpeak = "读完这本散文集，我深深陶醉在其中。"
    ),

    Exercise(
        id = "u92_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s2_p2_m10_1", "拉", "lā", "menggesek / menarik"),
            MatchPairItem("u92_s2_p2_m10_2", "其中", "qízhōng", "di dalamnya"),
            MatchPairItem("u92_s2_p2_m10_3", "油画", "yóuhuà", "lukisan cat minyak"),
            MatchPairItem("u92_s2_p2_m10_4", "散文", "sǎnwén", "prosa / esai sastra")
        )
    )
)
