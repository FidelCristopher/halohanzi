package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage3Part1Exercises = listOf(
    Exercise(
        id = "u96_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剩",
        targetPinyin = "shèng",
        targetTranslation = "tersisa",
        correctAnswer = "tersisa",
        audioToSpeak = "剩",
        pictureOptions = listOf(
            PictureOption("u96_s3_p1_opt1_1", "tersisa", "", R.drawable.art_time_clock, true),
            PictureOption("u96_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u96_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u96_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u96_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu pelaporan pajak tinggal tersisa tiga hari, harap segera selesaikan sesuai aturan.",
        targetHanzi = "申报 截止 时间 只 剩 三天 ， 请 及时 办理 。",
        targetPinyin = "Shēnbào jiézhǐ shíjiān zhǐ shèng sāntiān , qǐng jíshí bànlǐ .",
        wordChips = listOf("申报:Shēnbào", "截止:jiézhǐ", "时间:shíjiān", "只:zhǐ", "剩:shèng", "三天:sāntiān", "，:,", "请:qǐng", "及时:jíshí", "办理:bànlǐ", "。:."),
        correctAnswer = "申报,截止,时间,只,剩,三天,，,请,及时,办理,。",
        audioToSpeak = "申报截止时间只剩三天，请及时办理。"
    ),

    Exercise(
        id = "u96_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s3_p1_m3_1", "剩", "shèng", "tersisa"),
            MatchPairItem("u96_s3_p1_m3_2", "世纪", "shìjì", "abad"),
            MatchPairItem("u96_s3_p1_m3_3", "截止", "jiézhǐ", "batas waktu"),
            MatchPairItem("u96_s3_p1_m3_4", "制度", "zhìdù", "sistem / aturan")
        )
    ),

    Exercise(
        id = "u96_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersisa",
        sentenceWithBlank = "剩 (________)",
        targetHanzi = "剩",
        targetPinyin = "shèng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "t"),
        audioToSpeak = "剩"
    ),

    Exercise(
        id = "u96_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memasuki abad ke-21, peraturan perlindungan data pribadi semakin disempurnakan.",
        targetHanzi = "二十一 世纪 以来 ， 信息 保护 制度 日益 完善 。",
        targetPinyin = "Èrshíyī shìjì yǐlái , xìnxī bǎohù zhìdù rìyì wánshàn .",
        wordChips = listOf("二十一:Èrshíyī", "世纪:shìjì", "以来:yǐlái", "，:,", "信息:xìnxī", "保护:bǎohù", "制度:zhìdù", "日益:rìyì", "完善:wánshàn", "。:."),
        correctAnswer = "二十一,世纪,以来,，,信息,保护,制度,日益,完善,。",
        illustrationRes = 0,
        audioToSpeak = "二十一世纪以来，信息保护制度日益完善。"
    ),

    Exercise(
        id = "u96_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "还 剩 两 项 条款 需要 双方 代表 共同 确认 。",
        targetPinyin = "Hái shèng liǎng xiàng tiáokuǎn xūyào shuāngfāng dàibiǎo gòngtóng quèrèn .",
        targetTranslation = "Masih tersisa dua pasal yang perlu dikonfirmasi bersama oleh wakil kedua pihak.",
        correctAnswer = "Hái shèng liǎng xiàng tiáokuǎn xūyào shuāngfāng dàibiǎo gòngtóng quèrèn .\n还 剩 两 项 条款 需要 双方 代表 共同 确认 。",
        options = listOf(
            "Hái shèng liǎng xiàng tiáokuǎn xūyào shuāngfāng dàibiǎo gòngtóng quèrèn .\n还 剩 两 项 条款 需要 双方 代表 共同 确认 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "还剩两项条款需要双方代表共同确认。"
    ),

    Exercise(
        id = "u96_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "世纪",
        targetPinyin = "shìjì",
        targetTranslation = "abad",
        correctAnswer = "abad",
        audioToSpeak = "世纪",
        pictureOptions = listOf(
            PictureOption("u96_s3_p1_opt7_1", "abad", "", R.drawable.art_calendar_clock, true),
            PictureOption("u96_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u96_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u96_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u96_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "abad",
        sentenceWithBlank = "世纪 (________)",
        targetHanzi = "世纪",
        targetPinyin = "shìjì",
        correctAnswer = "shiji",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "e", "o", "u", "n", "g", "b", "d"),
        audioToSpeak = "世纪"
    ),

    Exercise(
        id = "u96_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Prinsip keadilan hukum telah berkembang selama berabad-abad di seluruh dunia.",
        targetHanzi = "现代 法治 精神 经过 了 几 个 世纪 的 发展 。",
        targetPinyin = "Xiàndài fǎzhì jīngshén jīngguò le jǐ ge shìjì de fāzhǎn .",
        wordChips = listOf("现代:Xiàndài", "法治:fǎzhì", "精神:jīngshén", "经过:jīngguò", "了:le", "几:jǐ", "个:ge", "世纪:shìjì", "的:de", "发展:fāzhǎn", "。:."),
        correctAnswer = "现代,法治,精神,经过,了,几,个,世纪,的,发展,。",
        audioToSpeak = "现代法治精神经过了几个世纪的发展。"
    ),

    Exercise(
        id = "u96_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s3_p1_m10_1", "剩", "shèng", "masih tersisa"),
            MatchPairItem("u96_s3_p1_m10_2", "世纪", "shìjì", "kurun seratus tahun"),
            MatchPairItem("u96_s3_p1_m10_3", "条款", "tiáokuǎn", "pasal / klausul"),
            MatchPairItem("u96_s3_p1_m10_4", "法治", "fǎzhì", "supremasi hukum")
        )
    )
)

val bab96Stage3Part2Exercises = listOf(
    Exercise(
        id = "u96_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺序",
        targetPinyin = "shùnxù",
        targetTranslation = "urutan / antrean",
        correctAnswer = "urutan / antrean",
        audioToSpeak = "顺序",
        pictureOptions = listOf(
            PictureOption("u96_s3_p2_opt1_1", "urutan / antrean", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u96_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u96_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u96_s3_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u96_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap seluruh pengunjung berbaris rapi sesuai urutan dan jangan menyerobot antrean.",
        targetHanzi = "请 大家 按照 先后 顺序 排队 ， 不要 插队 。",
        targetPinyin = "Qǐng dàjiā ànzhào xiānhòu shùnxù páiduì , búyào chāduì .",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "按照:ànzhào", "先后:xiānhòu", "顺序:shùnxù", "排队:páiduì", "，:,", "不要:búyào", "插队:chāduì", "。:."),
        correctAnswer = "请,大家,按照,先后,顺序,排队,，,不要,插队,。",
        audioToSpeak = "请大家按照先后顺序排队，不要插队。"
    ),

    Exercise(
        id = "u96_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s3_p2_m3_1", "顺序", "shùnxù", "urutan / tertib"),
            MatchPairItem("u96_s3_p2_m3_2", "死", "sǐ", "kaku / mati / sangat"),
            MatchPairItem("u96_s3_p2_m3_3", "排队", "páiduì", "mengantre"),
            MatchPairItem("u96_s3_p2_m3_4", "原则", "yuánzé", "prinsip")
        )
    ),

    Exercise(
        id = "u96_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urutan / antrean",
        sentenceWithBlank = "顺序 (________)",
        targetHanzi = "顺序",
        targetPinyin = "shùnxù",
        correctAnswer = "shunxu",
        keyboardKeys = listOf("s", "h", "u", "n", "x", "a", "e", "i", "o", "g", "b", "d"),
        audioToSpeak = "顺序"
    ),

    Exercise(
        id = "u96_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aturan memang harus ditegakkan, tetapi cara penerapannya tidak boleh terlalu kaku.",
        targetHanzi = "规则 必须 遵守 ， 但 执行 方法 不能 太 死 。",
        targetPinyin = "Guīzé bìxū zūnshǒu , dàn zhíxíng fāngfǎ bùnéng tài sǐ .",
        wordChips = listOf("规则:Guīzé", "必须:bìxū", "遵守:zūnshǒu", "，:,", "但:dàn", "执行:zhíxíng", "方法:fāngfǎ", "不能:bùnéng", "太:tài", "死:sǐ", "。:."),
        correctAnswer = "规则,必须,遵守,，,但,执行,方法,不能,太,死,。",
        illustrationRes = 0,
        audioToSpeak = "规则必须遵守，但执行方法不能太死。"
    ),

    Exercise(
        id = "u96_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办理 业务 时 请 依照 取号 顺序 前往 窗口 。",
        targetPinyin = "Bànlǐ yèwù shí qǐng yīzhào qǔhào shùnxù qiánwǎng chuāngkǒu .",
        targetTranslation = "Saat mengurus layanan, harap menuju loket sesuai urutan nomor antrean.",
        correctAnswer = "Bànlǐ yèwù shí qǐng yīzhào qǔhào shùnxù qiánwǎng chuāngkǒu .\n办理 业务 时 请 依照 取号 顺序 前往 窗口 。",
        options = listOf(
            "Bànlǐ yèwù shí qǐng yīzhào qǔhào shùnxù qiánwǎng chuāngkǒu .\n办理 业务 时 请 依照 取号 顺序 前往 窗口 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "办理业务时请依照取号顺序前往窗口。"
    ),

    Exercise(
        id = "u96_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "死",
        targetPinyin = "sǐ",
        targetTranslation = "kaku / mati",
        correctAnswer = "kaku / mati",
        audioToSpeak = "死",
        pictureOptions = listOf(
            PictureOption("u96_s3_p2_opt7_1", "kaku / mati", "", R.drawable.art_log_question, true),
            PictureOption("u96_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u96_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u96_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u96_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaku / mati",
        sentenceWithBlank = "死 (________)",
        targetHanzi = "死",
        targetPinyin = "sǐ",
        correctAnswer = "si",
        keyboardKeys = listOf("s", "i", "a", "e", "o", "u", "n", "g", "b", "d", "h", "t"),
        audioToSpeak = "死"
    ),

    Exercise(
        id = "u96_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memahami hukum tidak cukup hanya menghafal kaku, melainkan mengerti maknanya.",
        targetHanzi = "学 法律 不能 死记硬背 ， 而 要 理解 精神 。",
        targetPinyin = "Xué fǎlǜ bùnéng sǐjìyìngbèi , ér yào lǐjiě jīngshén .",
        wordChips = listOf("学:Xué", "法律:fǎlǜ", "不能:bùnéng", "死记硬背:sǐjìyìngbèi", "，:,", "而:ér", "要:yào", "理解:lǐjiě", "精神:jīngshén", "。:."),
        correctAnswer = "学,法律,不能,死记硬背,，,而,要,理解,精神,。",
        audioToSpeak = "学法律不能死记硬背，而要理解精神。"
    ),

    Exercise(
        id = "u96_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s3_p2_m10_1", "顺序", "shùnxù", "susunan berurutan"),
            MatchPairItem("u96_s3_p2_m10_2", "死", "sǐ", "tidak luwes / mati"),
            MatchPairItem("u96_s3_p2_m10_3", "规则", "guīzé", "peraturan"),
            MatchPairItem("u96_s3_p2_m10_4", "窗口", "chuāngkǒu", "loket pelayanan")
        )
    )
)
