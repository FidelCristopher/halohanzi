package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab54Stage2Part1Exercises = listOf(
    Exercise(
        id = "u54_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当然",
        targetPinyin = "dāngrán",
        targetTranslation = "tentu saja",
        correctAnswer = "tentu saja",
        audioToSpeak = "当然",
        pictureOptions = listOf(
            PictureOption("u54_s2_p1_opt1_1", "tentu saja", "", R.drawable.ic_mod_allow, true),
            PictureOption("u54_s2_p1_opt1_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u54_s2_p1_opt1_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u54_s2_p1_opt1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u54_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berbakti kepada orang tua tentu saja hal yang sangat wajar.",
        targetHanzi = "孝敬 父母 当然 是 应该 的 。",
        targetPinyin = "Xiàojìng fùmǔ dāngrán shì yīnggāi de .",
        wordChips = listOf("孝敬:Xiàojìng", "父母:fùmǔ", "当然:dāngrán", "是:shì", "应该:yīnggāi", "的:de", "。:."),
        correctAnswer = "孝敬,父母,当然,是,应该,的,。",
        audioToSpeak = "父母付出了辛勤的汗水抚育我们长大，孝敬长辈当然是天经地义的。"
    ),

    Exercise(
        id = "u54_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s2_p1_m3_1", "当然", "dāngrán", "tentu saja"),
            MatchPairItem("u54_s2_p1_m3_2", "大概", "dàgài", "kira-kira"),
            MatchPairItem("u54_s2_p1_m3_3", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u54_s2_p1_m3_4", "小时", "xiǎoshí", "jam durasi")
        )
    ),

    Exercise(
        id = "u54_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentu saja / sudah barang tentu",
        sentenceWithBlank = "当然 (________)",
        targetHanzi = "当然",
        targetPinyin = "dāngrán",
        correctAnswer = "dangran",
        keyboardKeys = listOf("d", "a", "n", "g", "r", "e", "i", "o", "u", "b", "h", "j"),
        audioToSpeak = "当然"
    ),

    Exercise(
        id = "u54_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik kereta cepat ke ibu kota provinsi kira-kira perlu satu jam.",
        targetHanzi = "坐 高铁 去 省城 ， 大概 需要 一个 小时 。",
        targetPinyin = "Zuò gāotiě qù shěngchéng , dàgài xūyào yígè xiǎoshí .",
        wordChips = listOf("坐:Zuò", "高铁:gāotiě", "去:qù", "省城:shěngchéng", "，:,", "大概:dàgài", "需要:xūyào", "一个:yígè", "小时:xiǎoshí", "。:."),
        correctAnswer = "坐,高铁,去,省城,，,大概,需要,一个,小时,。",
        illustrationRes = 0,
        audioToSpeak = "从这所大学乘坐高速铁路线路前往省城，大概需要花费一个小时。"
    ),

    Exercise(
        id = "u54_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 会议室 大概 能 坐 五十 个人 。",
        targetPinyin = "Zhège huìyìshì dàgài néng zuò wǔshí gèrén .",
        targetTranslation = "Ruang rapat ini kira-kira dapat menampung lima puluh orang.",
        correctAnswer = "Zhège huìyìshì dàgài néng zuò wǔshí gèrén .\n这个 会议室 大概 能 坐 五十 个人 。",
        options = listOf(
            "Zhège huìyìshì dàgài néng zuò wǔshí gèrén .\n这个 会议室 大概 能 坐 五十 个人 。",
            "Zhèjiān túshūguǎn měitiān zǎoshang bādiǎn zhǔnshí kāimén .\n这间 图书馆 每天 早上 八点 准时 开门 。",
            "Nàwèi jīnglǐ gānggāng jiéshù diànhuà lìkè chūfā .\n那位 经理 刚刚 结束 电话 立刻 出发 。"
        ),
        audioToSpeak = "这个会议室大概能坐五十个人。"
    ),

    Exercise(
        id = "u54_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大概",
        targetPinyin = "dàgài",
        targetTranslation = "kira-kira",
        correctAnswer = "kira-kira",
        audioToSpeak = "大概",
        pictureOptions = listOf(
            PictureOption("u54_s2_p1_opt7_1", "kira-kira", "", R.drawable.ic_gram_compare_scale, true),
            PictureOption("u54_s2_p1_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u54_s2_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u54_s2_p1_opt7_4", "hujan", "", R.drawable.ic_weather_raining, false)
        )
    ),

    Exercise(
        id = "u54_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kira-kira / kemungkinan besar",
        sentenceWithBlank = "大概 (________)",
        targetHanzi = "大概",
        targetPinyin = "dàgài",
        correctAnswer = "dagai",
        keyboardKeys = listOf("d", "a", "g", "i", "e", "o", "u", "b", "h", "j", "l", "m"),
        audioToSpeak = "大概"
    ),

    Exercise(
        id = "u54_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tentu saja saya bersedia membantu kamu menyelesaikan tugas ini.",
        targetHanzi = "我 当然 愿意 帮助 你 完成 任务 。",
        targetPinyin = "Wǒ dāngrán yuànyì bāngzhù nǐ wánchéng rènwu .",
        wordChips = listOf("我:Wǒ", "当然:dāngrán", "愿意:yuànyì", "帮助:bāngzhù", "你:nǐ", "完成:wánchéng", "任务:rènwu", "。:."),
        correctAnswer = "我,当然,愿意,帮助,你,完成,任务,。",
        audioToSpeak = "我当然愿意帮助你完成任务。"
    ),

    Exercise(
        id = "u54_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s2_p1_m10_1", "当然", "dāngrán", "sudah tentu"),
            MatchPairItem("u54_s2_p1_m10_2", "大概", "dàgài", "perkiraan"),
            MatchPairItem("u54_s2_p1_m10_3", "愿意", "yuànyì", "bersedia"),
            MatchPairItem("u54_s2_p1_m10_4", "任务", "rènwu", "tugas misi")
        )
    )
)

val bab54Stage2Part2Exercises = listOf(
    Exercise(
        id = "u54_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "几乎",
        targetPinyin = "jīhū",
        targetTranslation = "hampir saja",
        correctAnswer = "hampir saja",
        audioToSpeak = "几乎",
        pictureOptions = listOf(
            PictureOption("u54_s2_p2_opt1_1", "hampir saja", "", R.drawable.ic_gram_degree_speedometer, true),
            PictureOption("u54_s2_p2_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u54_s2_p2_opt1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u54_s2_p2_opt1_4", "pasangan", "", R.drawable.art_rel_couple, false)
        )
    ),

    Exercise(
        id = "u54_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berjalan kaki seharian, mereka lelah hingga hampir tak sanggup melangkah.",
        targetHanzi = "走 了 一整天 ， 大家 累 得 几乎 走不动 了 。",
        targetPinyin = "Zǒu le yìzhěngtiān , dàjiā lèi de jīhū zǒubudòng le .",
        wordChips = listOf("走:Zǒu", "了:le", "一整天:yìzhěngtiān", "，:,", "大家:dàjiā", "累:lèi", "得:de", "几乎:jīhū", "走不动:zǒubudòng", "了:le", "。:."),
        correctAnswer = "走,了,一整天,，,大家,累,得,几乎,走不动,了,。",
        audioToSpeak = "经过一整天马不停蹄的徒步拉练，全连战士累得几乎走不动路了。"
    ),

    Exercise(
        id = "u54_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s2_p2_m3_1", "几乎", "jīhū", "hampir / nyaris"),
            MatchPairItem("u54_s2_p2_m3_2", "一定", "yídìng", "pasti / tentu"),
            MatchPairItem("u54_s2_p2_m3_3", "目标", "mùbiāo", "tujuan target"),
            MatchPairItem("u54_s2_p2_m3_4", "实现", "shíxiàn", "terwujud")
        )
    ),

    Exercise(
        id = "u54_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hampir / nyaris saja",
        sentenceWithBlank = "几乎 (________)",
        targetHanzi = "几乎",
        targetPinyin = "jīhū",
        correctAnswer = "jihu",
        keyboardKeys = listOf("j", "i", "h", "u", "a", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "几乎"
    ),

    Exercise(
        id = "u54_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asalkan kita bersatu maju bersama, harapan kita pasti terwujud.",
        targetHanzi = "只要 大家 团结 前进 ， 愿望 就 一定 能 实现 。",
        targetPinyin = "Zhǐyào dàjiā tuánjié qiánjìn , yuànwàng jiù yídìng néng shíxiàn .",
        wordChips = listOf("只要:Zhǐyào", "大家:dàjiā", "团结:tuánjié", "前进:qiánjìn", "，:,", "愿望:yuànwàng", "就:jiù", "一定:yídìng", "能:néng", "实现:shíxiàn", "。:."),
        correctAnswer = "只要,大家,团结,前进,，,愿望,就,一定,能,实现,。",
        illustrationRes = 0,
        audioToSpeak = "只要大家紧密团结奔着共同目标前进，我们的愿望就一定能实现。"
    ),

    Exercise(
        id = "u54_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 一定 能 通过 这次 汉语 考试 。",
        targetPinyin = "Nǐ yídìng néng tōngguò zhècì Hànyǔ kǎoshì .",
        targetTranslation = "Kamu pasti bisa lulus ujian bahasa Mandarin kali ini.",
        correctAnswer = "Nǐ yídìng néng tōngguò zhècì Hànyǔ kǎoshì .\n你 一定 能 通过 这次 汉语 考试 。",
        options = listOf(
            "Nǐ yídìng néng tōngguò zhècì Hànyǔ kǎoshì .\n你 一定 能 通过 这次 汉语 考试 。",
            "Wǒ zuótiān zài shūdiàn mǎi le liǎngběn cídiǎn .\n我 昨天 在 书店 买 了 两本 词典 。",
            "Tā měitiān xiàwǔ liànxí gāngqín yígè xiǎoshí .\n她 每天 下午 练习 钢琴 一个 小时 。"
        ),
        audioToSpeak = "你一定能通过这次汉语考试。"
    ),

    Exercise(
        id = "u54_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一定",
        targetPinyin = "yídìng",
        targetTranslation = "pasti",
        correctAnswer = "pasti",
        audioToSpeak = "一定",
        pictureOptions = listOf(
            PictureOption("u54_s2_p2_opt7_1", "pasti", "", R.drawable.ic_eval_mastery_trophy, true),
            PictureOption("u54_s2_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u54_s2_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u54_s2_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    Exercise(
        id = "u54_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti / tentu / tertentu",
        sentenceWithBlank = "一定 (________)",
        targetHanzi = "一定",
        targetPinyin = "yídìng",
        correctAnswer = "yiding",
        keyboardKeys = listOf("y", "i", "d", "n", "g", "a", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "一定"
    ),

    Exercise(
        id = "u54_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hampir semua murid di kelas kami suka mendengarkan cerita.",
        targetHanzi = "我们 班 几乎 所有 同学 都 喜欢 听 故事 。",
        targetPinyin = "Wǒmen bān jīhū suǒyǒu tóngxué dōu xǐhuan tīng gùshi .",
        wordChips = listOf("我们:Wǒmen", "班:bān", "几乎:jīhū", "所有:suǒyǒu", "同学:tóngxué", "都:dōu", "喜欢:xǐhuan", "听:tīng", "故事:gùshi", "。:."),
        correctAnswer = "我们,班,几乎,所有,同学,都,喜欢,听,故事,。",
        audioToSpeak = "我们班几乎所有同学都喜欢听故事。"
    ),

    Exercise(
        id = "u54_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s2_p2_m10_1", "当然", "dāngrán", "tentu saja"),
            MatchPairItem("u54_s2_p2_m10_2", "大概", "dàgài", "kira-kira"),
            MatchPairItem("u54_s2_p2_m10_3", "几乎", "jīhū", "hampir saja"),
            MatchPairItem("u54_s2_p2_m10_4", "一定", "yídìng", "pasti tentu")
        )
    )
)
