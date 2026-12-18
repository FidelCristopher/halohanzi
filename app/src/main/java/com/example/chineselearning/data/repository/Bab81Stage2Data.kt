package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage2Part1Exercises = listOf(
    Exercise(
        id = "u81_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到来",
        targetPinyin = "dàolái",
        targetTranslation = "tiba / kedatangan",
        correctAnswer = "tiba / kedatangan",
        audioToSpeak = "到来",
        pictureOptions = listOf(
            PictureOption("u81_s2_p1_opt1_1", "tiba / kedatangan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u81_s2_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u81_s2_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u81_s2_p1_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u81_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami dengan hangat menyambut kedatangan para tamu.",
        targetHanzi = "我们 热烈 欢迎 客人 的 到来 。",
        targetPinyin = "Wǒmen rèliè huānyíng kèrén de dàolái .",
        wordChips = listOf("我们:Wǒmen", "热烈:rèliè", "欢迎:huānyíng", "客人:kèrén", "的:de", "到来:dàolái", "。:."),
        correctAnswer = "我们,热烈,欢迎,客人,的,到来,。",
        audioToSpeak = "我们热烈欢迎客人的到来。"
    ),

    Exercise(
        id = "u81_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s2_p1_m3_1", "到来", "dàolái", "tiba / kedatangan"),
            MatchPairItem("u81_s2_p1_m3_2", "登机", "dēngjī", "naik pesawat"),
            MatchPairItem("u81_s2_p1_m3_3", "登机口", "dēngjīkǒu", "gerbang boarding"),
            MatchPairItem("u81_s2_p1_m3_4", "登机牌", "dēngjīpái", "boarding pass")
        )
    ),

    Exercise(
        id = "u81_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba / kedatangan",
        sentenceWithBlank = "到来 (________)",
        targetHanzi = "到来",
        targetPinyin = "dàolái",
        correctAnswer = "daolai",
        keyboardKeys = listOf("d", "a", "o", "l", "i", "e", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "到来"
    ),

    Exercise(
        id = "u81_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan menuju gerbang lima untuk naik pesawat.",
        targetHanzi = "请 大家 前往 五号 登机口 登机 。",
        targetPinyin = "Qǐng dàjiā qiánwǎng wǔhào dēngjīkǒu dēngjī .",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "前往:qiánwǎng", "五号:wǔhào", "登机口:dēngjīkǒu", "登机:dēngjī", "。:."),
        correctAnswer = "请,大家,前往,五号,登机口,登机,。",
        illustrationRes = 0,
        audioToSpeak = "请大家前往五号登机口登机。"
    ),

    Exercise(
        id = "u81_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 提前 四十 分钟 办理 登机 手续 。",
        targetPinyin = "Qǐng tíqián sìshí fēnzhōng bànlǐ dēngjī shǒuxù .",
        targetTranslation = "Harap mengurus prosedur check-in pesawat empat puluh menit lebih awal.",
        correctAnswer = "Qǐng tíqián sìshí fēnzhōng bànlǐ dēngjī shǒuxù .\n请 提前 四十 分钟 办理 登机 手续 。",
        options = listOf(
            "Qǐng tíqián sìshí fēnzhōng bànlǐ dēngjī shǒuxù .\n请 提前 四十 分钟 办理 登机 手续 。",
            "Zhè jiā cāntīng de miàntiáo wèidao fēicháng hǎochī .\n这 家 餐厅 的 面条 味道 非常 好吃 。",
            "Wǒ zài túshūguǎn jiè le sān běn zhōngwén xiǎoshuō .\n我 在 图书馆 借 了 三 本 中文 小说 。"
        ),
        audioToSpeak = "请提前四十分钟办理登机手续。"
    ),

    Exercise(
        id = "u81_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登机",
        targetPinyin = "dēngjī",
        targetTranslation = "naik pesawat",
        correctAnswer = "naik pesawat",
        audioToSpeak = "登机",
        pictureOptions = listOf(
            PictureOption("u81_s2_p1_opt7_1", "naik pesawat", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u81_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u81_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u81_s2_p1_opt7_4", "makan", "", R.drawable.art_action_eat, false)
        )
    ),

    Exercise(
        id = "u81_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik pesawat",
        sentenceWithBlank = "登机 (________)",
        targetHanzi = "登机",
        targetPinyin = "dēngjī",
        correctAnswer = "dengji",
        keyboardKeys = listOf("d", "e", "n", "g", "j", "i", "a", "o", "u", "b", "c", "h"),
        audioToSpeak = "登机"
    ),

    Exercise(
        id = "u81_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim liburan segera tiba, tiket pesawat sangat laris.",
        targetHanzi = "假期 即将 到来 ， 机票 非常 紧张 。",
        targetPinyin = "Jiàqī jíjiāng dàolái , jīpiào fēicháng jǐnzhāng .",
        wordChips = listOf("假期:Jiàqī", "即将:jíjiāng", "到来:dàolái", "，:,", "机票:jīpiào", "非常:fēicháng", "紧张:jǐnzhāng", "。:."),
        correctAnswer = "假期,即将,到来,，,机票,非常,紧张,。",
        audioToSpeak = "假期即将到来，机票非常紧张。"
    ),

    Exercise(
        id = "u81_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s2_p1_m10_1", "到来", "dàolái", "kedatangan"),
            MatchPairItem("u81_s2_p1_m10_2", "登机", "dēngjī", "boarding pesawat"),
            MatchPairItem("u81_s2_p1_m10_3", "手续", "shǒuxù", "prosedur"),
            MatchPairItem("u81_s2_p1_m10_4", "机票", "jīpiào", "tiket pesawat")
        )
    )
)

val bab81Stage2Part2Exercises = listOf(
    Exercise(
        id = "u81_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "订",
        targetPinyin = "dìng",
        targetTranslation = "memesan",
        correctAnswer = "memesan",
        audioToSpeak = "订",
        pictureOptions = listOf(
            PictureOption("u81_s2_p2_opt1_1", "memesan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u81_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u81_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u81_s2_p2_opt1_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u81_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah memesan tiket pesawat dan hotel di internet.",
        targetHanzi = "我 在 网上 订 好 了 机票 和 酒店 。",
        targetPinyin = "Wǒ zài wǎngshàng dìng hǎo le jīpiào hé jiǔdiàn .",
        wordChips = listOf("我:Wǒ", "在:zài", "网上:wǎngshàng", "订:dìng", "好:hǎo", "了:le", "机票:jīpiào", "和:hé", "酒店:jiǔdiàn", "。:."),
        correctAnswer = "我,在,网上,订,好,了,机票,和,酒店,。",
        audioToSpeak = "我在网上订好了机票和酒店。"
    ),

    Exercise(
        id = "u81_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s2_p2_m3_1", "订", "dìng", "memesan"),
            MatchPairItem("u81_s2_p2_m3_2", "航班", "hángbān", "penerbangan"),
            MatchPairItem("u81_s2_p2_m3_3", "延误", "yánwù", "terlambat / delay"),
            MatchPairItem("u81_s2_p2_m3_4", "酒店", "jiǔdiàn", "hotel")
        )
    ),

    Exercise(
        id = "u81_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memesan",
        sentenceWithBlank = "订 (________)",
        targetHanzi = "订",
        targetPinyin = "dìng",
        correctAnswer = "ding",
        keyboardKeys = listOf("d", "i", "n", "g", "a", "e", "o", "u", "b", "h", "j", "k"),
        audioToSpeak = "订"
    ),

    Exercise(
        id = "u81_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena alasan cuaca, penerbangan hari ini mengalami penundaan.",
        targetHanzi = "由于 天气 原因 ， 今天 的 航班 延误 了 。",
        targetPinyin = "Yóuyú tiānqì yuányīn , jīntiān de hángbān yánwù le .",
        wordChips = listOf("由于:Yóuyú", "天气:tiānqì", "原因:yuányīn", "，:,", "今天:jīntiān", "的:de", "航班:hángbān", "延误:yánwù", "了:le", "。:."),
        correctAnswer = "由于,天气,原因,，,今天,的,航班,延误,了,。",
        illustrationRes = 0,
        audioToSpeak = "由于天气原因，今天的航班延误了。"
    ),

    Exercise(
        id = "u81_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 订 的 那个 航班 几点 起飞 ？",
        targetPinyin = "Nǐ dìng de nàge hángbān jǐdiǎn qǐfēi ?",
        targetTranslation = "Penerbangan yang kamu pesan lepas landas pukul berapa?",
        correctAnswer = "Nǐ dìng de nàge hángbān jǐdiǎn qǐfēi ?\n你 订 的 那个 航班 几点 起飞 ？",
        options = listOf(
            "Nǐ dìng de nàge hángbān jǐdiǎn qǐfēi ?\n你 订 的 那个 航班 几点 起飞 ？",
            "Zhè běn cídiǎn duì xuéxí hànyǔ hěn yǒu bāngzhù .\n这 本 词典 对 学习 汉语 很 有 帮助 。",
            "Míngtiān xiàwǔ wǒmen qù tǐyùguǎn dǎ lánqiú ba .\n明天 下午 我们 去 体育馆 打 篮球 吧 。"
        ),
        audioToSpeak = "你订的那个航班几点起飞？"
    ),

    Exercise(
        id = "u81_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航班",
        targetPinyin = "hángbān",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航班",
        pictureOptions = listOf(
            PictureOption("u81_s2_p2_opt7_1", "penerbangan", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u81_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u81_s2_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u81_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u81_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penerbangan",
        sentenceWithBlank = "航班 (________)",
        targetHanzi = "航班",
        targetPinyin = "hángbān",
        correctAnswer = "hangban",
        keyboardKeys = listOf("h", "a", "n", "g", "b", "e", "i", "o", "u", "d", "j", "k"),
        audioToSpeak = "航班"
    ),

    Exercise(
        id = "u81_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penerbangan ke Jakarta baru saja mulai boarding.",
        targetHanzi = "飞往 雅加达 的 航班 刚刚 开始 登机 。",
        targetPinyin = "Fēiwǎng Yǎjiādá de hángbān gānggāng kāishǐ dēngjī .",
        wordChips = listOf("飞往:Fēiwǎng", "雅加达:Yǎjiādá", "的:de", "航班:hángbān", "刚刚:gānggāng", "开始:kāishǐ", "登机:dēngjī", "。:."),
        correctAnswer = "飞往,雅加达,的,航班,刚刚,开始,登机,。",
        audioToSpeak = "飞往雅加达的航班刚刚开始登机。"
    ),

    Exercise(
        id = "u81_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s2_p2_m10_1", "订", "dìng", "booking / pesan"),
            MatchPairItem("u81_s2_p2_m10_2", "航班", "hángbān", "jadwal terbang"),
            MatchPairItem("u81_s2_p2_m10_3", "起飞", "qǐfēi", "lepas landas"),
            MatchPairItem("u81_s2_p2_m10_4", "由于", "yóuyú", "dikarenakan")
        )
    )
)
