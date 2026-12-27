package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage5Part1Exercises = listOf(
    Exercise(
        id = "u183_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维持",
        targetPinyin = "wéichí",
        targetTranslation = "mempertahankan / menjaga",
        correctAnswer = "mempertahankan / menjaga",
        audioToSpeak = "维持",
        pictureOptions = listOf(
            PictureOption("u183_s5_p1_opt1_1", "mempertahankan / menjaga", "", R.drawable.art_med_healthy, true),
            PictureOption("u183_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u183_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相处",
        targetPinyin = "xiāngchǔ",
        targetTranslation = "bergaul / hidup berdampingan",
        correctAnswer = "bergaul / hidup berdampingan",
        audioToSpeak = "相处",
        pictureOptions = listOf(
            PictureOption("u183_s5_p1_opt2_1", "bergaul / hidup berdampingan", "", R.drawable.art_rel_couple, true),
            PictureOption("u183_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u183_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u183_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s5_p1_m3_1", "维持", "wéichí", "mempertahankan / menjaga"),
            MatchPairItem("u183_s5_p1_m3_2", "相处", "xiāngchǔ", "bergaul / hidup berdampingan"),
            MatchPairItem("u183_s5_p1_m3_3", "行动", "xíngdòng", "bertindak / tindakan"),
            MatchPairItem("u183_s5_p1_m3_4", "应对", "yìngduì", "menghadapi / menyikapi")
        )
    ),

    Exercise(
        id = "u183_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempertahankan / menjaga",
        sentenceWithBlank = "维持 (________)",
        targetHanzi = "维持",
        targetPinyin = "wéichí",
        correctAnswer = "weichi",
        keyboardKeys = listOf("w", "e", "i", "c", "h", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "维持"
    ),

    Exercise(
        id = "u183_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergaul / hidup berdampingan",
        sentenceWithBlank = "相处 (________)",
        targetHanzi = "相处",
        targetPinyin = "xiāngchǔ",
        correctAnswer = "xiangchu",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "h", "u", "e", "o", "s", "t"),
        audioToSpeak = "相处"
    ),

    Exercise(
        id = "u183_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "志愿者 们 在 现场 耐心 地 维持 着 排队 秩序 。",
        targetPinyin = "Zhìyuànzhě men zài xiànchǎng nàixīn de wéichí zhe páiduì zhìxù .",
        targetTranslation = "Para sukarelawan dengan sabar menjaga ketertiban antrean di lokasi.",
        correctAnswer = "Para sukarelawan dengan sabar menjaga ketertiban antrean di lokasi.",
        audioToSpeak = "志愿者们在现场耐心地维持着排队秩序。",
        options = listOf(
            "Para sukarelawan dengan sabar menjaga ketertiban antrean di lokasi.",
            "Kami sekelas selalu bergaul dengan rukun dan akrab.",
            "Daripada hanya berencana, lebih baik segera bertindak.",
            "Dengan persiapan matang, ia tenang menghadapi wawancara."
        )
    ),

    Exercise(
        id = "u183_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "同事 之间 互相 尊重 ， 才 能 融洽 相处 。",
        targetPinyin = "Tóngshì zhījiān hùxiāng zūnzhòng , cái néng róngqià xiāngchǔ .",
        targetTranslation = "Antar rekan kerja saling menghormati baru bisa bergaul dengan harmonis.",
        correctAnswer = "Antar rekan kerja saling menghormati baru bisa bergaul dengan harmonis.",
        illustrationRes = 0,
        audioToSpeak = "同事之间互相尊重，才能融洽相处。",
        options = listOf(
            "Antar rekan kerja saling menghormati baru bisa bergaul dengan harmonis.",
            "Suhu ruangan ini dipertahankan tetap sejuk sepanjang hari.",
            "Tindakan nyata jauh lebih bermakna daripada janji.",
            "Tim kami siap menyikapi perubahan pasar yang cepat."
        )
    ),

    Exercise(
        id = "u183_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi menjaga bentuk tubuh, ia setiap hari konsisten makan teratur.",
        targetHanzi = "为了 维持 身材 ， 她 每天 坚持 合理 饮食 。",
        targetPinyin = "Wèile wéichí shēncái , tā měitiān jiānchí hélǐ yǐnshí .",
        wordChips = listOf("为了:Wèile", "维持:wéichí", "身材:shēncái", "，:,", "她:tā", "每天:měitiān", "坚持:jiānchí", "合理:hélǐ", "饮食:yǐnshí", "。:."),
        correctAnswer = "为了,维持,身材,，,她,每天,坚持,合理,饮食,。",
        illustrationRes = 0,
        audioToSpeak = "为了维持身材，她每天坚持合理饮食。"
    ),

    Exercise(
        id = "u183_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya dan teman sekamar baru bergaul dengan sangat menyenangkan.",
        targetHanzi = "我 和 新 室友 相处 得 非常 愉快 。",
        targetPinyin = "Wǒ hé xīn shìyǒu xiāngchǔ de fēicháng yúkuài .",
        wordChips = listOf("我:Wǒ", "和:hé", "新:xīn", "室友:shìyǒu", "相处:xiāngchǔ", "得:de", "非常:fēicháng", "愉快:yúkuài", "。:."),
        correctAnswer = "我,和,新,室友,相处,得,非常,愉快,。",
        audioToSpeak = "我和新室友相处得非常愉快。"
    ),

    Exercise(
        id = "u183_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manusia dan alam seharusnya hidup berdampingan secara harmonis.",
        targetHanzi = "人与自然 应该 和谐 相处 。",
        targetPinyin = "Rényǔzìrán yīnggāi héxié xiāngchǔ .",
        wordChips = listOf("人与自然:Rényǔzìrán", "应该:yīnggāi", "和谐:héxié", "相处:xiāngchǔ", "。:."),
        correctAnswer = "人与自然,应该,和谐,相处,。",
        audioToSpeak = "人与自然应该和谐相处。"
    )
)

val bab183Stage5Part2Exercises = listOf(
    Exercise(
        id = "u183_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行动",
        targetPinyin = "xíngdòng",
        targetTranslation = "bertindak / tindakan",
        correctAnswer = "bertindak / tindakan",
        audioToSpeak = "行动",
        pictureOptions = listOf(
            PictureOption("u183_s5_p2_opt1_1", "bertindak / tindakan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u183_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u183_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u183_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应对",
        targetPinyin = "yìngduì",
        targetTranslation = "menghadapi / menyikapi",
        correctAnswer = "menghadapi / menyikapi",
        audioToSpeak = "应对",
        pictureOptions = listOf(
            PictureOption("u183_s5_p2_opt2_1", "menghadapi / menyikapi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u183_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u183_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s5_p2_m3_1", "维持", "wéichí", "mempertahankan / menjaga"),
            MatchPairItem("u183_s5_p2_m3_2", "相处", "xiāngchǔ", "bergaul / hidup berdampingan"),
            MatchPairItem("u183_s5_p2_m3_3", "行动", "xíngdòng", "bertindak / tindakan"),
            MatchPairItem("u183_s5_p2_m3_4", "应对", "yìngduì", "menghadapi / menyikapi")
        )
    ),

    Exercise(
        id = "u183_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertindak / tindakan",
        sentenceWithBlank = "行动 (________)",
        targetHanzi = "行动",
        targetPinyin = "xíngdòng",
        correctAnswer = "xingdong",
        keyboardKeys = listOf("x", "i", "n", "g", "d", "o", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "行动"
    ),

    Exercise(
        id = "u183_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadapi / menyikapi",
        sentenceWithBlank = "应对 (________)",
        targetHanzi = "应对",
        targetPinyin = "yìngduì",
        correctAnswer = "yingdui",
        keyboardKeys = listOf("y", "i", "n", "g", "d", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "应对"
    ),

    Exercise(
        id = "u183_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "想到 好 主意 就 立刻 付诸 行动 吧 ！",
        targetPinyin = "Xiǎngdào hǎo zhǔyi jiù lìkè fùzhū xíngdòng ba !",
        targetTranslation = "Begitu terpikir ide bagus, langsung wujudkan dalam tindakan!",
        correctAnswer = "Begitu terpikir ide bagus, langsung wujudkan dalam tindakan!",
        audioToSpeak = "想到好主意就立刻付诸行动吧！",
        options = listOf(
            "Begitu terpikir ide bagus, langsung wujudkan dalam tindakan!",
            "Kita perlu menyiapkan rencana cadangan untuk menghadapi hujan.",
            "Petugas keamanan menjaga ketertiban di pintu masuk.",
            "Ia sangat mudah bergaul dengan orang dari berbagai usia."
        )
    ),

    Exercise(
        id = "u183_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "面对 突发 的 变化 ， 团队 沉着 冷静 地 应对 。",
        targetPinyin = "Miànduì tūfā de biànhuà , tuánduì chénzhuó lěngjìng de yìngduì .",
        targetTranslation = "Menghadapi perubahan mendadak, tim menyikapinya dengan tenang dan mantap.",
        correctAnswer = "Menghadapi perubahan mendadak, tim menyikapinya dengan tenang dan mantap.",
        illustrationRes = 0,
        audioToSpeak = "面对突发的变化，团队沉着冷静地应对。",
        options = listOf(
            "Menghadapi perubahan mendadak, tim menyikapinya dengan tenang dan mantap.",
            "Tindakan kecil seperti menghemat air sangat berarti bagi bumi.",
            "Hubungan baik perlu dipertahankan dengan komunikasi rutin.",
            "Mereka sudah bergaul bersama selama lebih dari sepuluh tahun."
        )
    ),

    Exercise(
        id = "u183_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia membuktikan kemampuannya dengan tindakan nyata.",
        targetHanzi = "他 用 实际 行动 证明 了 自己 的 能力 。",
        targetPinyin = "Tā yòng shíjì xíngdòng zhèngmíng le zìjǐ de nénglì .",
        wordChips = listOf("他:Tā", "用:yòng", "实际:shíjì", "行动:xíngdòng", "证明:zhèngmíng", "了:le", "自己:zìjǐ", "的:de", "能力:nénglì", "。:."),
        correctAnswer = "他,用,实际,行动,证明,了,自己,的,能力,。",
        illustrationRes = 0,
        audioToSpeak = "他用实际行动证明了自己的能力。"
    ),

    Exercise(
        id = "u183_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asal persiapannya matang, kamu pasti bisa menghadapi ujian dengan santai.",
        targetHanzi = "只要 准备 充分 ， 你 一定 能 轻松 应对 考试 。",
        targetPinyin = "Zhǐyào zhǔnbèi chōngfèn , nǐ yídìng néng qīngsōng yìngduì kǎoshì .",
        wordChips = listOf("只要:Zhǐyào", "准备:zhǔnbèi", "充分:chōngfèn", "，:,", "你:nǐ", "一定:yídìng", "能:néng", "轻松:qīngsōng", "应对:yìngduì", "考试:kǎoshì", "。:."),
        correctAnswer = "只要,准备,充分,，,你,一定,能,轻松,应对,考试,。",
        audioToSpeak = "只要准备充分，你一定能轻松应对考试。"
    ),

    Exercise(
        id = "u183_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga lingkungan membutuhkan kita semua segera bertindak.",
        targetHanzi = "保护 环境 需要 我们 每个人 立即 行动 起来 。",
        targetPinyin = "Bǎohù huánjìng xūyào wǒmen měigèrén lìjí xíngdòng qǐlái .",
        wordChips = listOf("保护:Bǎohù", "环境:huánjìng", "需要:xūyào", "我们:wǒmen", "每个人:měigèrén", "立即:lìjí", "行动:xíngdòng", "起来:qǐlái", "。:."),
        correctAnswer = "保护,环境,需要,我们,每个人,立即,行动,起来,。",
        audioToSpeak = "保护环境需要我们每个人立即行动起来。"
    )
)
