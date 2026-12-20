package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage1Part1Exercises = listOf(
    Exercise(
        id = "u103_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按",
        targetPinyin = "àn",
        targetTranslation = "menurut / sesuai",
        correctAnswer = "menurut / sesuai",
        audioToSpeak = "按",
        pictureOptions = listOf(
            PictureOption("u103_s1_p1_opt1_1", "menurut / sesuai", "", R.drawable.art_edu_notebook, true),
            PictureOption("u103_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u103_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u103_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u103_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap susun seluruh berkas sesuai urutan abjad agar mudah dicari kembali.",
        targetHanzi = "请 按 字母 顺序 整理 档案 ， 以免 查找 困难 。",
        targetPinyin = "Qǐng àn zìmǔ shùnxù zhěnglǐ dàngàn , yǐmiǎn cházhǎo kùnnan .",
        wordChips = listOf("请:Qǐng", "按:àn", "字母:zìmǔ", "顺序:shùnxù", "整理:zhěnglǐ", "档案:dàngàn", "，:,", "以免:yǐmiǎn", "查找:cházhǎo", "困难:kùnnan", "。:."),
        correctAnswer = "请,按,字母,顺序,整理,档案,，,以免,查找,困难,。",
        audioToSpeak = "请按字母顺序整理档案，以免查找困难。"
    ),

    Exercise(
        id = "u103_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s1_p1_m3_1", "按", "àn", "menurut / sesuai"),
            MatchPairItem("u103_s1_p1_m3_2", "并且", "bìngqiě", "dan juga / serta"),
            MatchPairItem("u103_s1_p1_m3_3", "以免", "yǐmiǎn", "agar tidak"),
            MatchPairItem("u103_s1_p1_m3_4", "逻辑", "luójí", "logika")
        )
    ),

    Exercise(
        id = "u103_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menurut / sesuai",
        sentenceWithBlank = "按 (________)",
        targetHanzi = "按",
        targetPinyin = "àn",
        correctAnswer = "an",
        keyboardKeys = listOf("a", "n", "e", "i", "o", "u", "g", "b", "d", "h", "s", "t"),
        audioToSpeak = "按"
    ),

    Exercise(
        id = "u103_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Usulan ini masuk akal secara logika dan juga sangat hemat biaya pelaksanaan.",
        targetHanzi = "这个 建议 逻辑 严密 ， 并且 执行 成本 很 低 。",
        targetPinyin = "Zhège jiànyì luójí yánmì , bìngqiě zhíxíng chéngběn hěn dī .",
        wordChips = listOf("这个:Zhège", "建议:jiànyì", "逻辑:luójí", "严密:yánmì", "，:,", "并且:bìngqiě", "执行:zhíxíng", "成本:chéngběn", "很:hěn", "低:dī", "。:."),
        correctAnswer = "这个,建议,逻辑,严密,，,并且,执行,成本,很,低,。",
        illustrationRes = 0,
        audioToSpeak = "这个建议逻辑严密，并且执行成本很低。"
    ),

    Exercise(
        id = "u103_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "按 合同 规定 ， 双方 均 需 提前 十天 通知 对方 。",
        targetPinyin = "Àn hétong guīdìng , shuāngfāng jūn xū tíqián shítiān tōngzhī duìfāng .",
        targetTranslation = "Menurut ketentuan kontrak, kedua pihak sama-sama wajib memberi tahu sepuluh hari sebelumnya.",
        correctAnswer = "Àn hétong guīdìng , shuāngfāng jūn xū tíqián shítiān tōngzhī duìfāng .\n按 合同 规定 ， 双方 均 需 提前 十天 通知 对方 。",
        options = listOf(
            "Àn hétong guīdìng , shuāngfāng jūn xū tíqián shítiān tōngzhī duìfāng .\n按 合同 规定 ， 双方 均 需 提前 十天 通知 对方 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "按合同规定，双方均需提前十天通知对方。"
    ),

    Exercise(
        id = "u103_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "并且",
        targetPinyin = "bìngqiě",
        targetTranslation = "dan juga / serta",
        correctAnswer = "dan juga / serta",
        audioToSpeak = "并且",
        pictureOptions = listOf(
            PictureOption("u103_s1_p1_opt7_1", "dan juga / serta", "", R.drawable.art_two_friends, true),
            PictureOption("u103_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u103_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u103_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u103_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dan juga / serta",
        sentenceWithBlank = "并且 (________)",
        targetHanzi = "并且",
        targetPinyin = "bìngqiě",
        correctAnswer = "bingqie",
        keyboardKeys = listOf("b", "i", "n", "g", "q", "e", "a", "o", "u", "d", "h", "s"),
        audioToSpeak = "并且"
    ),

    Exercise(
        id = "u103_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memahami teori dengan baik dan juga mampu menerapkannya dalam praktik nyata.",
        targetHanzi = "他 精通 理论 知识 ， 并且 善于 联系 实际 。",
        targetPinyin = "Tā jīngtōng lǐlùn zhīshi , bìngqiě shànyú liánxì shíjì .",
        wordChips = listOf("他:Tā", "精通:jīngtōng", "理论:lǐlùn", "知识:zhīshi", "，:,", "并且:bìngqiě", "善于:shànyú", "联系:liánxì", "实际:shíjì", "。:."),
        correctAnswer = "他,精通,理论,知识,，,并且,善于,联系,实际,。",
        audioToSpeak = "他精通理论知识，并且善于联系实际。"
    ),

    Exercise(
        id = "u103_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s1_p1_m10_1", "按", "àn", "berdasarkan"),
            MatchPairItem("u103_s1_p1_m10_2", "并且", "bìngqiě", "sekaligus / lebih jauh"),
            MatchPairItem("u103_s1_p1_m10_3", "档案", "dàngàn", "berkas arsip"),
            MatchPairItem("u103_s1_p1_m10_4", "实际", "shíjì", "praktik nyata")
        )
    )
)

val bab103Stage1Part2Exercises = listOf(
    Exercise(
        id = "u103_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不过",
        targetPinyin = "búguò",
        targetTranslation = "namun / hanya saja",
        correctAnswer = "namun / hanya saja",
        audioToSpeak = "不过",
        pictureOptions = listOf(
            PictureOption("u103_s1_p2_opt1_1", "namun / hanya saja", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u103_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u103_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u103_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u103_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana ini sangat menarik, hanya saja kita masih perlu waktu untuk memverifikasi detailnya.",
        targetHanzi = "这个 想法 很 棒 ， 不过 我们 还 需 核实 细节 。",
        targetPinyin = "Zhège xiǎngfǎ hěn bàng , búguò wǒmen hái xū héshí xìjié .",
        wordChips = listOf("这个:Zhège", "想法:xiǎngfǎ", "很:hěn", "棒:bàng", "，:,", "不过:búguò", "我们:wǒmen", "还:hái", "需:xū", "核实:héshí", "细节:xìjié", "。:."),
        correctAnswer = "这个,想法,很,棒,，,不过,我们,还,需,核实,细节,。",
        audioToSpeak = "这个想法很棒，不过我们还需核实细节。"
    ),

    Exercise(
        id = "u103_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s1_p2_m3_1", "不过", "búguò", "namun / hanya saja"),
            MatchPairItem("u103_s1_p2_m3_2", "不管", "bùguǎn", "bagaimanapun juga"),
            MatchPairItem("u103_s1_p2_m3_3", "核实", "héshí", "memverifikasi"),
            MatchPairItem("u103_s1_p2_m3_4", "条件", "tiáojiàn", "syarat / kondisi")
        )
    ),

    Exercise(
        id = "u103_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "namun / hanya saja",
        sentenceWithBlank = "不过 (________)",
        targetHanzi = "不过",
        targetPinyin = "búguò",
        correctAnswer = "buguo",
        keyboardKeys = listOf("b", "u", "g", "o", "a", "e", "i", "n", "d", "h", "s", "t"),
        audioToSpeak = "不过"
    ),

    Exercise(
        id = "u103_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagaimanapun kondisinya berubah, kita semua tetap harus berpegang pada prinsip keadilan.",
        targetHanzi = "不管 外部 条件 怎么 变 ， 我们 都 要 坚持 原则 。",
        targetPinyin = "Bùguǎn wàibù tiáojiàn zěnme biàn , wǒmen dōu yào jiānchí yuánzé .",
        wordChips = listOf("不管:Bùguǎn", "外部:wàibù", "条件:tiáojiàn", "怎么:zěnme", "变:biàn", "，:,", "我们:wǒmen", "都:dōu", "要:yào", "坚持:jiānchí", "原则:yuánzé", "。:."),
        correctAnswer = "不管,外部,条件,怎么,变,，,我们,都,要,坚持,原则,。",
        illustrationRes = 0,
        audioToSpeak = "不管外部条件怎么变，我们都要坚持原则。"
    ),

    Exercise(
        id = "u103_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任务 虽然 繁重 ， 不过 大家 齐心协力 很快 完成 了 。",
        targetPinyin = "Rènwu suīrán fánzhòng , búguò dàjiā qíxīnxiélì hěnkuài wánchéng le .",
        targetTranslation = "Tugas memang berat, namun semua bekerja sama sehingga cepat selesai.",
        correctAnswer = "Rènwu suīrán fánzhòng , búguò dàjiā qíxīnxiélì hěnkuài wánchéng le .\n任务 虽然 繁重 ， 不过 大家 齐心协力 很快 完成 了 。",
        options = listOf(
            "Rènwu suīrán fánzhòng , búguò dàjiā qíxīnxiélì hěnkuài wánchéng le .\n任务 虽然 繁重 ， 不过 大家 齐心协力 很快 完成 了 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "任务虽然繁重，不过大家齐心协力很快完成了。"
    ),

    Exercise(
        id = "u103_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不管",
        targetPinyin = "bùguǎn",
        targetTranslation = "bagaimanapun / tak peduli",
        correctAnswer = "bagaimanapun / tak peduli",
        audioToSpeak = "不管",
        pictureOptions = listOf(
            PictureOption("u103_s1_p2_opt7_1", "bagaimanapun / tak peduli", "", R.drawable.art_log_question, true),
            PictureOption("u103_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u103_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u103_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u103_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimanapun / tak peduli",
        sentenceWithBlank = "不管 (________)",
        targetHanzi = "不管",
        targetPinyin = "bùguǎn",
        correctAnswer = "buguan",
        keyboardKeys = listOf("b", "u", "g", "a", "n", "e", "i", "o", "d", "h", "s", "t"),
        audioToSpeak = "不管"
    ),

    Exercise(
        id = "u103_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak peduli seberapa sulit tantangan di depan, kita tidak boleh menyerah di tengah jalan.",
        targetHanzi = "不管 前方 遇到 多大 挑战 ， 都 不能 半途而废 。",
        targetPinyin = "Bùguǎn qiánfāng yùdào duōdà tiǎozhàn , dōu bùnéng bàntúérfèi .",
        wordChips = listOf("不管:Bùguǎn", "前方:qiánfāng", "遇到:yùdào", "多大:duōdà", "挑战:tiǎozhàn", "，:,", "都:dōu", "不能:bùnéng", "半途而废:bàntúérfèi", "。:."),
        correctAnswer = "不管,前方,遇到,多大,挑战,，,都,不能,半途而废,。",
        audioToSpeak = "不管前方遇到多大挑战，都不能半途而废。"
    ),

    Exercise(
        id = "u103_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s1_p2_m10_1", "不过", "búguò", "tetapi / cuma"),
            MatchPairItem("u103_s1_p2_m10_2", "不管", "bùguǎn", "terlepas dari"),
            MatchPairItem("u103_s1_p2_m10_3", "繁重", "fánzhòng", "berat / padat"),
            MatchPairItem("u103_s1_p2_m10_4", "半途而废", "bàntúérfèi", "berhenti di tengah jalan")
        )
    )
)
