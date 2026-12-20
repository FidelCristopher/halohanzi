package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage4Part1Exercises = listOf(
    Exercise(
        id = "u101_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜",
        targetPinyin = "yè",
        targetTranslation = "malam",
        correctAnswer = "malam",
        audioToSpeak = "夜",
        pictureOptions = listOf(
            PictureOption("u101_s4_p1_opt1_1", "malam", "", R.drawable.art_action_sleep, true),
            PictureOption("u101_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u101_s4_p1_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u101_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u101_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan deras turun sepanjang malam hingga menjelang subuh barulah mereda perlahan.",
        targetHanzi = "大雨 下 了 一 整 夜 ， 直到 黎明 才 渐渐 停歇 。",
        targetPinyin = "Dàyǔ xià le yì zhěng yè , zhídào límíng cái jiànjiàn tíngxiē .",
        wordChips = listOf("大雨:Dàyǔ", "下:xià", "了:le", "一:yì", "整:zhěng", "夜:yè", "，:,", "直到:zhídào", "黎明:límíng", "才:cái", "渐渐:jiànjiàn", "停歇:tíngxiē", "。:."),
        correctAnswer = "大雨,下,了,一,整,夜,，,直到,黎明,才,渐渐,停歇,。",
        audioToSpeak = "大雨下了一整夜，直到黎明才渐渐停歇。"
    ),

    Exercise(
        id = "u101_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s4_p1_m3_1", "夜", "yè", "malam"),
            MatchPairItem("u101_s4_p1_m3_2", "已", "yǐ", "sudah / telah"),
            MatchPairItem("u101_s4_p1_m3_3", "直到", "zhídào", "sampai / hingga"),
            MatchPairItem("u101_s4_p1_m3_4", "黎明", "límíng", "fajar / subuh")
        )
    ),

    Exercise(
        id = "u101_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malam",
        sentenceWithBlank = "夜 (________)",
        targetHanzi = "夜",
        targetPinyin = "yè",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "夜"
    ),

    Exercise(
        id = "u101_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh tahap persiapan pameran telah rampung dan siap dibuka esok pagi.",
        targetHanzi = "展厅 的 各项 筹备 工作 已 全部 准备 就绪 。",
        targetPinyin = "Zhǎntīng de gèxiàng chóubèi gōngzuò yǐ quánbù zhǔnbèi jiùxù .",
        wordChips = listOf("展厅:Zhǎntīng", "的:de", "各项:gèxiàng", "筹备:chóubèi", "工作:gōngzuò", "已:yǐ", "全部:quánbù", "准备:zhǔnbèi", "就绪:jiùxù", "。:."),
        correctAnswer = "展厅,的,各项,筹备,工作,已,全部,准备,就绪,。",
        illustrationRes = 0,
        audioToSpeak = "展厅的各项筹备工作已全部准备就绪。"
    ),

    Exercise(
        id = "u101_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜晚 城市 的 霓虹灯 照亮 了 繁华 的 街道 。",
        targetPinyin = "Yèwǎn chéngshì de níhóngdēng zhàoliàng le fánhuá de jiēdào .",
        targetTranslation = "Pada malam hari lampu neon kota menerangi jalanan yang ramai.",
        correctAnswer = "Yèwǎn chéngshì de níhóngdēng zhàoliàng le fánhuá de jiēdào .\n夜晚 城市 的 霓虹灯 照亮 了 繁华 的 街道 。",
        options = listOf(
            "Yèwǎn chéngshì de níhóngdēng zhàoliàng le fánhuá de jiēdào .\n夜晚 城市 的 霓虹灯 照亮 了 繁华 的 街道 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "夜晚城市的霓虹灯照亮了繁华的街道。"
    ),

    Exercise(
        id = "u101_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "已",
        targetPinyin = "yǐ",
        targetTranslation = "sudah / telah",
        correctAnswer = "sudah / telah",
        audioToSpeak = "已",
        pictureOptions = listOf(
            PictureOption("u101_s4_p1_opt7_1", "sudah / telah", "", R.drawable.art_eval_trophy, true),
            PictureOption("u101_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u101_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u101_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u101_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah / telah",
        sentenceWithBlank = "已 (________)",
        targetHanzi = "已",
        targetPinyin = "yǐ",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "已"
    ),

    Exercise(
        id = "u101_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak tahun lalu, jalur kereta baru itu telah melayani lebih dari sejuta penumpang.",
        targetHanzi = "自从 去年 开通 以来 ， 新线 已 服务 百万 旅客 。",
        targetPinyin = "Zìcóng qùnián kāitōng yǐlái , xīnxiàn yǐ fúwù bǎiwàn lǚkè .",
        wordChips = listOf("自从:Zìcóng", "去年:qùnián", "开通:kāitōng", "以来:yǐlái", "，:,", "新线:xīnxiàn", "已:yǐ", "服务:fúwù", "百万:bǎiwàn", "旅客:lǚkè", "。:."),
        correctAnswer = "自从,去年,开通,以来,，,新线,已,服务,百万,旅客,。",
        audioToSpeak = "自从去年开通以来，新线已服务百万旅客。"
    ),

    Exercise(
        id = "u101_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s4_p1_m10_1", "夜", "yè", "malam hari"),
            MatchPairItem("u101_s4_p1_m10_2", "已", "yǐ", "telah selesai"),
            MatchPairItem("u101_s4_p1_m10_3", "筹备", "chóubèi", "mempersiapkan"),
            MatchPairItem("u101_s4_p1_m10_4", "开通", "kāitōng", "resmi dibuka")
        )
    )
)

val bab101Stage4Part2Exercises = listOf(
    Exercise(
        id = "u101_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "永远",
        targetPinyin = "yǒngyuǎn",
        targetTranslation = "selamanya / abadi",
        correctAnswer = "selamanya / abadi",
        audioToSpeak = "永远",
        pictureOptions = listOf(
            PictureOption("u101_s4_p2_opt1_1", "selamanya / abadi", "", R.drawable.art_rel_care, true),
            PictureOption("u101_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u101_s4_p2_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u101_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u101_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu terus mengalir maju dan kesempatan yang terlewat tidak akan pernah kembali selamanya.",
        targetHanzi = "时间 不断 流逝 ， 错过 的 青春 永远 不会 重来 。",
        targetPinyin = "Shíjiān búduàn liúshì , cuòguò de qīngchūn yǒngyuǎn búhuì chónglái .",
        wordChips = listOf("时间:Shíjiān", "不断:búduàn", "流逝:liúshì", "，:,", "错过:cuòguò", "的:de", "青春:qīngchūn", "永远:yǒngyuǎn", "不会:búhuì", "重来:chónglái", "。:."),
        correctAnswer = "时间,不断,流逝,，,错过,的,青春,永远,不会,重来,。",
        audioToSpeak = "时间不断流逝，错过的青春永远不会重来。"
    ),

    Exercise(
        id = "u101_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s4_p2_m3_1", "永远", "yǒngyuǎn", "selamanya"),
            MatchPairItem("u101_s4_p2_m3_2", "再说", "zàishuō", "lagi pula / bahas nanti"),
            MatchPairItem("u101_s4_p2_m3_3", "流逝", "liúshì", "berlalu cepat"),
            MatchPairItem("u101_s4_p2_m3_4", "珍惜", "zhēnxī", "menghargai waktu")
        )
    ),

    Exercise(
        id = "u101_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selamanya / abadi",
        sentenceWithBlank = "永远 (________)",
        targetHanzi = "永远",
        targetPinyin = "yǒngyuǎn",
        correctAnswer = "yongyuan",
        keyboardKeys = listOf("y", "o", "n", "g", "u", "a", "e", "i", "b", "d", "h", "s"),
        audioToSpeak = "永远"
    ),

    Exercise(
        id = "u101_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita selesaikan dulu pekerjaan inti hari ini, urusan rincian lainnya kita bahas nanti.",
        targetHanzi = "今天 先 完成 核心 任务 ， 其他 细节 明天 再说 。",
        targetPinyin = "Jīntiān xiān wánchéng héxīn rènwu , qítā xìjié míngtiān zàishuō .",
        wordChips = listOf("今天:Jīntiān", "先:xiān", "完成:wánchéng", "核心:héxīn", "任务:rènwu", "，:,", "其他:qítā", "细节:xìjié", "明天:míngtiān", "再说:zàishuō", "。:."),
        correctAnswer = "今天,先,完成,核心,任务,，,其他,细节,明天,再说,。",
        illustrationRes = 0,
        audioToSpeak = "今天先完成核心任务，其他细节明天再说。"
    ),

    Exercise(
        id = "u101_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 段 并肩 奋斗 的 珍贵 时光 我 永远 不会 忘记 。",
        targetPinyin = "Nà duàn bìngjiān fèndòu de zhēnguì shíguāng wǒ yǒngyuǎn búhuì wàngjì .",
        targetTranslation = "Masa berharga berjuang bahu-membahu itu tidak akan pernah saya lupakan selamanya.",
        correctAnswer = "Nà duàn bìngjiān fèndòu de zhēnguì shíguāng wǒ yǒngyuǎn búhuì wàngjì .\n那 段 并肩 奋斗 的 珍贵 时光 我 永远 不会 忘记 。",
        options = listOf(
            "Nà duàn bìngjiān fèndòu de zhēnguì shíguāng wǒ yǒngyuǎn búhuì wàngjì .\n那 段 并肩 奋斗 的 珍贵 时光 我 永远 不会 忘记 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "那段并肩奋斗的珍贵时光我永远不会忘记。"
    ),

    Exercise(
        id = "u101_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再说",
        targetPinyin = "zàishuō",
        targetTranslation = "lagi pula / bahas nanti",
        correctAnswer = "lagi pula / bahas nanti",
        audioToSpeak = "再说",
        pictureOptions = listOf(
            PictureOption("u101_s4_p2_opt7_1", "lagi pula / bahas nanti", "", R.drawable.art_log_question, true),
            PictureOption("u101_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u101_s4_p2_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u101_s4_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u101_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagi pula / bahas nanti",
        sentenceWithBlank = "再说 (________)",
        targetHanzi = "再说",
        targetPinyin = "zàishuō",
        correctAnswer = "zaishuo",
        keyboardKeys = listOf("z", "a", "i", "s", "h", "u", "o", "e", "n", "g", "b", "d"),
        audioToSpeak = "再说"
    ),

    Exercise(
        id = "u101_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini sudah terlalu malam, lagi pula hujan deras, lebih baik berangkat besok pagi.",
        targetHanzi = "现在 太 晚 了 ， 再说 外面 下 雨 ， 明天 去 吧 。",
        targetPinyin = "Xiànzài tài wǎn le , zàishuō wàimiàn xià yǔ , míngtiān qù ba .",
        wordChips = listOf("现在:Xiànzài", "太:tài", "晚:wǎn", "了:le", "，:,", "再说:zàishuō", "外面:wàimiàn", "下:xià", "雨:yǔ", "，:,", "明天:míngtiān", "去:qù", "吧:ba", "。:."),
        correctAnswer = "现在,太,晚,了,，,再说,外面,下,雨,，,明天,去,吧,。",
        audioToSpeak = "现在太晚了，再说外面下雨，明天去吧。"
    ),

    Exercise(
        id = "u101_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s4_p2_m10_1", "永远", "yǒngyuǎn", "sepanjang masa"),
            MatchPairItem("u101_s4_p2_m10_2", "再说", "zàishuō", "terlebih lagi"),
            MatchPairItem("u101_s4_p2_m10_3", "时光", "shíguāng", "waktu / kenangan"),
            MatchPairItem("u101_s4_p2_m10_4", "奋斗", "fèndòu", "berjuang keras")
        )
    )
)
