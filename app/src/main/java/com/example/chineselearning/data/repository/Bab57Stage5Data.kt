package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage5Part1Exercises = listOf(
    Exercise(
        id = "u57_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往往",
        targetPinyin = "wǎngwǎng",
        targetTranslation = "sering kali",
        correctAnswer = "sering kali",
        audioToSpeak = "往往",
        pictureOptions = listOf(
            PictureOption("u57_s5_p1_opt1_1", "sering kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u57_s5_p1_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u57_s5_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u57_s5_p1_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u57_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang yang sopan sering kali lebih mudah mendapatkan kepercayaan.",
        targetHanzi = "有 礼貌 的 人 往往 容易 获得 信任",
        targetPinyin = "Yǒu lǐmào de rén wǎngwǎng róngyì huòdé xìnrèn",
        wordChips = listOf("有:Yǒu", "礼貌:lǐmào", "的:de", "人:rén", "往往:wǎngwǎng", "容易:róngyì", "获得:huòdé", "信任:xìnrèn"),
        correctAnswer = "有,礼貌,的,人,往往,容易,获得,信任",
        audioToSpeak = "有礼貌的人往往容易获得信任。"
    ),

    Exercise(
        id = "u57_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s5_p1_m3_1", "往往", "wǎngwǎng", "sering kali / kerap"),
            MatchPairItem("u57_s5_p1_m3_2", "邀请", "yāoqǐng", "mengundang"),
            MatchPairItem("u57_s5_p1_m3_3", "信任", "xìnrèn", "kepercayaan"),
            MatchPairItem("u57_s5_p1_m3_4", "做客", "zuòkè", "bertamu")
        )
    ),

    Exercise(
        id = "u57_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering kali / kerap",
        sentenceWithBlank = "往往 (________)",
        targetHanzi = "往往",
        targetPinyin = "wǎngwǎng",
        correctAnswer = "wangwang",
        keyboardKeys = listOf("w", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "往往"
    ),

    Exercise(
        id = "u57_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dengan ramah mengundang kami bertamu ke rumahnya akhir pekan ini.",
        targetHanzi = "她 热情 地 邀请 我们 周末 去 做客",
        targetPinyin = "Tā rèqíng de yāoqǐng wǒmen zhōumò qù zuòkè",
        wordChips = listOf("她:Tā", "热情:rèqíng", "地:de", "邀请:yāoqǐng", "我们:wǒmen", "周末:zhōumò", "去:qù", "做客:zuòkè"),
        correctAnswer = "她,热情,地,邀请,我们,周末,去,做客",
        illustrationRes = 0,
        audioToSpeak = "她热情地邀请我们周末去做客。"
    ),

    Exercise(
        id = "u57_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "非常 感谢 您 邀请 我 参加 晚宴",
        targetPinyin = "Fēicháng gǎnxiè nín yāoqǐng wǒ cānjiā wǎnyàn",
        targetTranslation = "Terima kasih atas undangan hangat Anda pada jamuan makan malam ini.",
        correctAnswer = "Fēicháng gǎnxiè nín yāoqǐng wǒ cānjiā wǎnyàn\n非常 感谢 您 邀请 我 参加 晚宴",
        options = listOf(
            "Fēicháng gǎnxiè nín yāoqǐng wǒ cānjiā wǎnyàn\n非常 感谢 您 邀请 我 参加 晚宴",
            "Jīntiān xiàwǔ wǒmen zhǔnbèi qiánwǎng chēzhàn mǎipiào\n今天 下午 我们 准备 前往 车站 买票",
            "Zhōumò wǎnshang dàjiā xǐhuan zàijiā guānkàn qiúsài\n周末 晚上 大家 喜欢 在家 观看 球赛"
        ),
        audioToSpeak = "非常感谢您邀请我参加晚宴。"
    ),

    Exercise(
        id = "u57_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邀请",
        targetPinyin = "yāoqǐng",
        targetTranslation = "mengundang",
        correctAnswer = "mengundang",
        audioToSpeak = "邀请",
        pictureOptions = listOf(
            PictureOption("u57_s5_p1_opt7_1", "mengundang", "", R.drawable.art_two_friends, true),
            PictureOption("u57_s5_p1_opt7_2", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u57_s5_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u57_s5_p1_opt7_4", "jam", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u57_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengundang",
        sentenceWithBlank = "邀请 (________)",
        targetHanzi = "邀请",
        targetPinyin = "yāoqǐng",
        correctAnswer = "yaoqing",
        keyboardKeys = listOf("y", "a", "o", "q", "i", "n", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "邀请"
    ),

    Exercise(
        id = "u57_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berhasilnya sebuah rencana sering kali membutuhkan kerja sama tim.",
        targetHanzi = "成功 往往 需要 整个 团队 的 合作",
        targetPinyin = "Chénggōng wǎngwǎng xūyào zhěnggè tuánduì de hézuò",
        wordChips = listOf("成功:Chénggōng", "往往:wǎngwǎng", "需要:xūyào", "整个:zhěnggè", "团队:tuánduì", "的:de", "合作:hézuò"),
        correctAnswer = "成功,往往,需要,整个,团队,的,合作",
        audioToSpeak = "成功往往需要整个团队的合作。"
    ),

    Exercise(
        id = "u57_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s5_p1_m10_1", "往往", "wǎngwǎng", "sering kali"),
            MatchPairItem("u57_s5_p1_m10_2", "邀请", "yāoqǐng", "mengundang"),
            MatchPairItem("u57_s5_p1_m10_3", "合作", "hézuò", "kerja sama"),
            MatchPairItem("u57_s5_p1_m10_4", "热情", "rèqíng", "hangat ramah")
        )
    )
)

val bab57Stage5Part2Exercises = listOf(
    Exercise(
        id = "u57_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印象",
        targetPinyin = "yìnxiàng",
        targetTranslation = "kesan",
        correctAnswer = "kesan",
        audioToSpeak = "印象",
        pictureOptions = listOf(
            PictureOption("u57_s5_p2_opt1_1", "kesan", "", R.drawable.art_body_face, true),
            PictureOption("u57_s5_p2_opt1_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u57_s5_p2_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u57_s5_p2_opt1_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u57_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota yang indah ini meninggalkan kesan mendalam bagi kami.",
        targetHanzi = "这座 美丽 的 城市 给 我们 留下 深刻 印象",
        targetPinyin = "Zhèzuò měilì de chéngshì gěi wǒmen liúxià shēnkè yìnxiàng",
        wordChips = listOf("这座:Zhèzuò", "美丽:měilì", "的:de", "城市:chéngshì", "给:gěi", "我们:wǒmen", "留下:liúxià", "深刻:shēnkè", "印象:yìnxiàng"),
        correctAnswer = "这座,美丽,的,城市,给,我们,留下,深刻,印象",
        audioToSpeak = "这座美丽的城市给我们留下深刻印象。"
    ),

    Exercise(
        id = "u57_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s5_p2_m3_1", "印象", "yìnxiàng", "kesan"),
            MatchPairItem("u57_s5_p2_m3_2", "尊重", "zūnzhòng", "menghormati"),
            MatchPairItem("u57_s5_p2_m3_3", "深刻", "shēnkè", "mendalam"),
            MatchPairItem("u57_s5_p2_m3_4", "习惯", "xíguàn", "kebiasaan adat")
        )
    ),

    Exercise(
        id = "u57_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesan",
        sentenceWithBlank = "印象 (________)",
        targetHanzi = "印象",
        targetPinyin = "yìnxiàng",
        correctAnswer = "yinxiang",
        keyboardKeys = listOf("y", "i", "n", "x", "a", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "印象"
    ),

    Exercise(
        id = "u57_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita seharusnya menghormati budaya dan kebiasaan setiap orang.",
        targetHanzi = "我们 应该 尊重 每个人 的 文化 习惯",
        targetPinyin = "Wǒmen yīnggāi zūnzhòng měigèrén de wénhuà xíguàn",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "尊重:zūnzhòng", "每个人:měigèrén", "的:de", "文化:wénhuà", "习惯:xíguàn"),
        correctAnswer = "我们,应该,尊重,每个人,的,文化,习惯",
        illustrationRes = 0,
        audioToSpeak = "我们应该尊重每个人的文化习惯。"
    ),

    Exercise(
        id = "u57_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "互相 尊重 是 友好 交往 的 重要 基础",
        targetPinyin = "Hùxiāng zūnzhòng shì yǒuhǎo jiāowǎng de zhòngyào jīchǔ",
        targetTranslation = "Saling menghormati adalah fondasi utama dalam pergaulan yang harmonis.",
        correctAnswer = "Hùxiāng zūnzhòng shì yǒuhǎo jiāowǎng de zhòngyào jīchǔ\n互相 尊重 是 友好 交往 的 重要 基础",
        options = listOf(
            "Hùxiāng zūnzhòng shì yǒuhǎo jiāowǎng de zhòngyào jīchǔ\n互相 尊重 是 友好 交往 的 重要 基础",
            "Měitiān duànliàn shì bǎochí jiànkāng de yǒuxiào fāngfǎ\n每天 锻炼 是 保持 健康 的 有效 方法",
            "Rènzhēn yùxí shì tígāo chéngjì de guānjiàn bùzhòu\n认真 预习 是 提高 成绩 的 关键 步骤"
        ),
        audioToSpeak = "互相尊重是友好交往的重要基础。"
    ),

    Exercise(
        id = "u57_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尊重",
        targetPinyin = "zūnzhòng",
        targetTranslation = "menghormati",
        correctAnswer = "menghormati",
        audioToSpeak = "尊重",
        pictureOptions = listOf(
            PictureOption("u57_s5_p2_opt7_1", "menghormati", "", R.drawable.art_rel_care, true),
            PictureOption("u57_s5_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u57_s5_p2_opt7_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u57_s5_p2_opt7_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u57_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghormati / menghargai",
        sentenceWithBlank = "尊重 (________)",
        targetHanzi = "尊重",
        targetPinyin = "zūnzhòng",
        correctAnswer = "zunzhong",
        keyboardKeys = listOf("z", "u", "n", "h", "o", "g", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "尊重"
    ),

    Exercise(
        id = "u57_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Senyum ramahnya meninggalkan kesan pertama yang sangat baik.",
        targetHanzi = "她的 微笑 留下 了 很 好 的 第一 印象",
        targetPinyin = "Tāde wēixiào liúxià le hěn hǎo de dìyī yìnxiàng",
        wordChips = listOf("她的:Tāde", "微笑:wēixiào", "留下:liúxià", "了:le", "很:hěn", "好:hǎo", "的:de", "第一:dìyī", "印象:yìnxiàng"),
        correctAnswer = "她的,微笑,留下,了,很,好,的,第一,印象",
        audioToSpeak = "她的微笑留下了很好的第一印象。"
    ),

    Exercise(
        id = "u57_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s5_p2_m10_1", "礼貌", "lǐmào", "kesopanan"),
            MatchPairItem("u57_s5_p2_m10_2", "邀请", "yāoqǐng", "mengundang"),
            MatchPairItem("u57_s5_p2_m10_3", "印象", "yìnxiàng", "kesan"),
            MatchPairItem("u57_s5_p2_m10_4", "尊重", "zūnzhòng", "menghormati")
        )
    )
)
