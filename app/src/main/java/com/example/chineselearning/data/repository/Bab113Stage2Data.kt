package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 113 (NEW HSK 5) - STAGE 2: Konflik, Kesalahpahaman & Rekonsiliasi
// =========================================================================

val bab113Stage2Part1Exercises = listOf(
    Exercise(
        id = "u113_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此前",
        targetPinyin = "cǐqián",
        targetTranslation = "sebelum ini",
        correctAnswer = "sebelum ini",
        audioToSpeak = "此前",
        pictureOptions = listOf(
            PictureOption("u113_s2_p1_o1_1", "sebelum ini", "", R.drawable.art_calendar_clock, true),
            PictureOption("u113_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u113_s2_p1_o1_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u113_s2_p1_o1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u113_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum ini saya belum pernah mengunjungi kota pesisir ini.",
        targetHanzi = "此前 我 从未 来 过 这 座 海滨 城市",
        targetPinyin = "Cǐqián wǒ cóngwèi lái guo zhè zuò hǎibīn chéngshì",
        wordChips = listOf("此前:Cǐqián", "我:wǒ", "从未:cóngwèi", "来:lái", "过:guo", "这:zhè", "座:zuò", "海滨:hǎibīn", "城市:chéngshì"),
        correctAnswer = "此前,我,从未,来,过,这,座,海滨,城市",
        audioToSpeak = "此前我从未去过这座海滨城市。"
    ),

    Exercise(
        id = "u113_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s2_p1_m1_1", "此前", "cǐqián", "sebelum ini"),
            MatchPairItem("u113_s2_p1_m1_2", "大事", "dàshì", "hal penting"),
            MatchPairItem("u113_s2_p1_m1_3", "商量", "shāngliang", "berdiskusi"),
            MatchPairItem("u113_s2_p1_m1_4", "从未", "cóngwèi", "belum pernah")
        )
    ),

    Exercise(
        id = "u113_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelum ini",
        sentenceWithBlank = "此前 (________)",
        targetHanzi = "此前",
        targetPinyin = "cǐqián",
        correctAnswer = "ciqian",
        keyboardKeys = listOf("c", "i", "q", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "此前"
    ),

    Exercise(
        id = "u113_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memilih jurusan kuliah adalah hal penting dalam hidup kita.",
        targetHanzi = "选择 大学 专业 是 人生 中 的 一 件 大事",
        targetPinyin = "Xuǎnzé dàxué zhuānyè shì rénshēng zhōng de yí jiàn dàshì",
        wordChips = listOf("选择:Xuǎnzé", "大学:dàxué", "专业:zhuānyè", "是:shì", "人生:rénshēng", "中:zhōng", "的:de", "一:yí", "件:jiàn", "大事:dàshì"),
        correctAnswer = "选择,大学,专业,是,人生,中,的,一,件,大事",
        illustrationRes = 0,
        audioToSpeak = "选择大学专业是人生中的一件大事。"
    ),

    Exercise(
        id = "u113_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 家里 的 大事 大家 总是 一起 商量",
        targetPinyin = "Yùdào jiālǐ de dàshì dàjiā zǒngshì yìqǐ shāngliang",
        targetTranslation = "Menghadapi urusan penting, seluruh keluarga selalu berdiskusi bersama.",
        correctAnswer = "Yùdào jiālǐ de dàshì dàjiā zǒngshì yìqǐ shāngliang\n遇到 家里 的 大事 大家 总是 一起 商量",
        options = listOf(
            "Yùdào jiālǐ de dàshì dàjiā zǒngshì yìqǐ shāngliang\n遇到 家里 的 大事 大家 总是 一起 商量",
            "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng\n每 到 周末 她 都 去 游泳馆 练习 游泳",
            "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù\n今天 早上 天气 凉爽 适合 户外 跑步"
        ),
        audioToSpeak = "遇到家里的大事，大家总是一起商量。"
    ),

    Exercise(
        id = "u113_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大事",
        targetPinyin = "dàshì",
        targetTranslation = "hal penting / utama",
        correctAnswer = "hal penting / utama",
        audioToSpeak = "大事",
        pictureOptions = listOf(
            PictureOption("u113_s2_p1_o7_1", "hal penting / utama", "", R.drawable.art_work_clipboard, true),
            PictureOption("u113_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u113_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u113_s2_p1_o7_4", "meja makan", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u113_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hal penting",
        sentenceWithBlank = "大事 (________)",
        targetHanzi = "大事",
        targetPinyin = "dàshì",
        correctAnswer = "dashi",
        keyboardKeys = listOf("d", "a", "s", "h", "i", "e", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "大事"
    ),

    Exercise(
        id = "u113_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum ini kedua tim sudah pernah bertanding dua kali.",
        targetHanzi = "此前 两 支 球队 已经 交手 过 两 次",
        targetPinyin = "Cǐqián liǎng zhī qiúduì yǐjīng jiāoshǒu guo liǎng cì",
        wordChips = listOf("此前:Cǐqián", "两:liǎng", "支:zhī", "球队:qiúduì", "已经:yǐjīng", "交手:jiāoshǒu", "过:guo", "两:liǎng", "次:cì"),
        correctAnswer = "此前,两,支,球队,已经,交手,过,两,次",
        audioToSpeak = "此前两支球队已经交手过两次。"
    ),

    Exercise(
        id = "u113_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s2_p1_m2_1", "此前", "cǐqián", "sebelumnya"),
            MatchPairItem("u113_s2_p1_m2_2", "大事", "dàshì", "urusan besar"),
            MatchPairItem("u113_s2_p1_m2_3", "专业", "zhuānyè", "jurusan"),
            MatchPairItem("u113_s2_p1_m2_4", "人生", "rénshēng", "kehidupan")
        )
    )
)

val bab113Stage2Part2Exercises = listOf(
    Exercise(
        id = "u113_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搞",
        targetPinyin = "gǎo",
        targetTranslation = "mengerjakan proyek",
        correctAnswer = "mengerjakan proyek",
        audioToSpeak = "搞",
        pictureOptions = listOf(
            PictureOption("u113_s2_p2_o1_1", "mengerjakan proyek", "", R.drawable.art_work_office, true),
            PictureOption("u113_s2_p2_o1_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u113_s2_p2_o1_3", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u113_s2_p2_o1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u113_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus memahami akar masalahnya terlebih dahulu sebelum bertindak.",
        targetHanzi = "行动 之前 要 先 搞 清楚 问题 的 原因",
        targetPinyin = "Xíngdòng zhīqián yào xiān gǎo qīngchu wèntí de yuányīn",
        wordChips = listOf("行动:Xíngdòng", "之前:zhīqián", "要:yào", "先:xiān", "搞:gǎo", "清楚:qīngchu", "问题:wèntí", "的:de", "原因:yuányīn"),
        correctAnswer = "行动,之前,要,先,搞,清楚,问题,的,原因",
        audioToSpeak = "行动之前要先搞清楚问题的原因。"
    ),

    Exercise(
        id = "u113_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s2_p2_m1_1", "搞", "gǎo", "mengurus / melakukan"),
            MatchPairItem("u113_s2_p2_m1_2", "怪", "guài", "menyalahkan / aneh"),
            MatchPairItem("u113_s2_p2_m1_3", "清楚", "qīngchu", "jelas"),
            MatchPairItem("u113_s2_p2_m1_4", "误会", "wùhuì", "salah paham")
        )
    ),

    Exercise(
        id = "u113_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus / melakukan",
        sentenceWithBlank = "搞 (________)",
        targetHanzi = "搞",
        targetPinyin = "gǎo",
        correctAnswer = "gao",
        keyboardKeys = listOf("g", "a", "o", "e", "i", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "搞"
    ),

    Exercise(
        id = "u113_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kejadian ini sepenuhnya salahku, jangan menyalahkan dia.",
        targetHanzi = "这 件 事 都 怪 我 别 怪 他 了",
        targetPinyin = "Zhè jiàn shì dōu guài wǒ bié guài tā le",
        wordChips = listOf("这:Zhè", "件:jiàn", "事:shì", "都:dōu", "怪:guài", "我:wǒ", "别:bié", "怪:guài", "他:tā", "了:le"),
        correctAnswer = "这,件,事,都,怪,我,别,怪,他,了",
        illustrationRes = 0,
        audioToSpeak = "这件事都怪我，别怪他了。"
    ),

    Exercise(
        id = "u113_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出现 失误 时 别 互相 责 怪 一起 解决",
        targetPinyin = "Chūxiàn shīwù shí bié hùxiāng zé guài yìqǐ jiějué",
        targetTranslation = "Saat terjadi kekeliruan, jangan saling menyalahkan, mari perbaiki bersama.",
        correctAnswer = "Chūxiàn shīwù shí bié hùxiāng zé guài yìqǐ jiějué\n出现 失误 时 别 互相 责 怪 一起 解决",
        options = listOf(
            "Chūxiàn shīwù shí bié hùxiāng zé guài yìqǐ jiějué\n出现 失误 时 别 互相 责 怪 一起 解决",
            "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui\n春天 的 花园 里 开 满 了 红色 玫瑰",
            "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi\n明天 下午 我们 打算 去 超市 买 牛奶"
        ),
        audioToSpeak = "出现失误时别互相责怪，一起解决。"
    ),

    Exercise(
        id = "u113_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怪",
        targetPinyin = "guài",
        targetTranslation = "aneh / heran",
        correctAnswer = "aneh / heran",
        audioToSpeak = "怪",
        pictureOptions = listOf(
            PictureOption("u113_s2_p2_o7_1", "aneh / heran", "", R.drawable.art_log_question, true),
            PictureOption("u113_s2_p2_o7_2", "burung berkicau", "", R.drawable.art_nature_bird, false),
            PictureOption("u113_s2_p2_o7_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u113_s2_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u113_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalahkan / aneh",
        sentenceWithBlank = "怪 (________)",
        targetHanzi = "怪",
        targetPinyin = "guài",
        correctAnswer = "guai",
        keyboardKeys = listOf("g", "u", "a", "i", "e", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "怪"
    ),

    Exercise(
        id = "u113_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Maaf saya salah paham dan keliru memahami maksud perkataanmu.",
        targetHanzi = "对不起 我 刚才 搞 错 了 你 的 意思",
        targetPinyin = "Duìbuqǐ wǒ gāngcái gǎo cuò le nǐ de yìsi",
        wordChips = listOf("对不起:Duìbuqǐ", "我:wǒ", "刚才:gāngcái", "搞:gǎo", "错:cuò", "了:le", "你:nǐ", "的:de", "意思:yìsi"),
        correctAnswer = "对不起,我,刚才,搞,错,了,你,的,意思",
        audioToSpeak = "对不起，我刚才搞错了你的意思。"
    ),

    Exercise(
        id = "u113_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s2_p2_m2_1", "此前", "cǐqián", "sebelum ini"),
            MatchPairItem("u113_s2_p2_m2_2", "大事", "dàshì", "hal penting"),
            MatchPairItem("u113_s2_p2_m2_3", "搞错", "gǎocuò", "keliru / salah paham"),
            MatchPairItem("u113_s2_p2_m2_4", "怪", "guài", "menyalahkan")
        )
    )
)
