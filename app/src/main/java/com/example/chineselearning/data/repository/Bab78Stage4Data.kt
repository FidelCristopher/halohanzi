package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 78: Media Massa, Berita & Iklan - STAGE 4
// =========================================================================

val bab78Stage4Part1Exercises = listOf(
    Exercise(
        id = "u78_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难道",
        targetPinyin = "nándào",
        targetTranslation = "mungkinkah / masakan",
        correctAnswer = "mungkinkah / masakan",
        audioToSpeak = "难道",
        pictureOptions = listOf(
            PictureOption("u78_s4_p1_opt1_1", "mungkinkah / masakan", "", R.drawable.art_log_question, true),
            PictureOption("u78_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u78_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u78_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u78_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mungkinkah kamu belum melihat berita besar di koran pagi ini?",
        targetHanzi = "难道 你 还 没 看到 今天 的 头条 新闻 吗",
        targetPinyin = "Nándào nǐ hái méi kàndào jīntiān de tóutiáo xīnwén ma",
        wordChips = listOf("难道:Nándào", "你:nǐ", "还:hái", "没:méi", "看到:kàndào", "今天:jīntiān", "的:de", "头条:tóutiáo", "新闻:xīnwén", "吗:ma"),
        correctAnswer = "难道,你,还,没,看到,今天,的,头条,新闻,吗",
        audioToSpeak = "难道你还没看到今天的头条新闻吗？"
    ),

    Exercise(
        id = "u78_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s4_p1_m3_1", "难道", "nándào", "mungkinkah / masakan"),
            MatchPairItem("u78_s4_p1_m3_2", "男士", "nánshì", "pria / tuan"),
            MatchPairItem("u78_s4_p1_m3_3", "头条", "tóutiáo", "berita utama"),
            MatchPairItem("u78_s4_p1_m3_4", "女士", "nǚshì", "wanita / nyonya")
        )
    ),

    Exercise(
        id = "u78_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mungkinkah / masakan",
        sentenceWithBlank = "难道 (________)",
        targetHanzi = "难道",
        targetPinyin = "nándào",
        correctAnswer = "nandao",
        keyboardKeys = listOf("n", "a", "d", "o", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "难道"
    ),

    Exercise(
        id = "u78_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat malam hadirin sekalian, selamat datang di acara siaran langsung.",
        targetHanzi = "各位 女士 各位 男士 晚上好 欢迎 收看 直播",
        targetPinyin = "Gèwèi nǚshì gèwèi nánshì wǎnshanghǎo huānyíng shōukàn zhíbō",
        wordChips = listOf("各位:Gèwèi", "女士:nǚshì", "各位:gèwèi", "男士:nánshì", "晚上好:wǎnshanghǎo", "欢迎:huānyíng", "收看:shōukàn", "直播:zhíbō"),
        correctAnswer = "各位,女士,各位,男士,晚上好,欢迎,收看,直播",
        illustrationRes = 0,
        audioToSpeak = "各位女士，各位男士，晚上好，欢迎收看直播。"
    ),

    Exercise(
        id = "u78_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那位 穿 蓝色 西装 的 男士 是 新闻 主播 。",
        targetPinyin = "Nàwèi chuān lánsè xīzhuāng de nánshì shì xīnwén zhǔbō .",
        targetTranslation = "Tuan yang mengenakan jas biru itu adalah pembawa acara berita malam.",
        correctAnswer = "Nàwèi chuān lánsè xīzhuāng de nánshì shì xīnwén zhǔbō .\n那位 穿 蓝色 西装 的 男士 是 新闻 主播 。",
        options = listOf(
            "Nàwèi chuān lánsè xīzhuāng de nánshì shì xīnwén zhǔbō .\n那位 穿 蓝色 西装 的 男士 是 新闻 主播 。",
            "Nàwèi chuān báisè zhìfú de yīshēng shì nèikē zhuānjiā .\n那位 穿 白色 制服 的 医生 是 内科 专家 。",
            "Nàwèi ná hóngsè huàbǐ de tóngxué shì měishù wěiyuán .\n那位 拿 红色 画笔 的 同学 是 美术 委员 。"
        ),
        audioToSpeak = "那位穿蓝色西装的男士是新闻主播。"
    ),

    Exercise(
        id = "u78_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男士",
        targetPinyin = "nánshì",
        targetTranslation = "pria / tuan",
        correctAnswer = "pria / tuan",
        audioToSpeak = "男士",
        pictureOptions = listOf(
            PictureOption("u78_s4_p1_opt7_1", "pria / tuan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u78_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u78_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u78_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u78_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pria / tuan",
        sentenceWithBlank = "男士 (________)",
        targetHanzi = "男士",
        targetPinyin = "nánshì",
        correctAnswer = "nanshi",
        keyboardKeys = listOf("n", "a", "s", "h", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "男士"
    ),

    Exercise(
        id = "u78_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan kamu lupa jadwal wawancara televisi sore ini?",
        targetHanzi = "难道 你 忘记 今天 下午 的 采访 安排 了 吗",
        targetPinyin = "Nándào nǐ wàngjì jīntiān xiàwǔ de cǎifǎng ānpái le ma",
        wordChips = listOf("难道:Nándào", "你:nǐ", "忘记:wàngjì", "今天:jīntiān", "下午:xiàwǔ", "的:de", "采访:cǎifǎng", "安排:ānpái", "了:le", "吗:ma"),
        correctAnswer = "难道,你,忘记,今天,下午,的,采访,安排,了,吗",
        audioToSpeak = "难道你忘记今天下午的采访安排了吗？"
    ),

    Exercise(
        id = "u78_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s4_p1_m10_1", "难道", "nándào", "mungkinkah"),
            MatchPairItem("u78_s4_p1_m10_2", "男士", "nánshì", "pria / tuan"),
            MatchPairItem("u78_s4_p1_m10_3", "直播", "zhíbō", "siaran langsung"),
            MatchPairItem("u78_s4_p1_m10_4", "主播", "zhǔbō", "pembawa acara")
        )
    )
)

val bab78Stage4Part2Exercises = listOf(
    Exercise(
        id = "u78_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热闹",
        targetPinyin = "rènao",
        targetTranslation = "ramai / meriah",
        correctAnswer = "ramai / meriah",
        audioToSpeak = "热闹",
        pictureOptions = listOf(
            PictureOption("u78_s4_p2_opt1_1", "ramai / meriah", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u78_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u78_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u78_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u78_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana festival budaya di jalan utama malam ini sangat meriah.",
        targetHanzi = "今晚 文化节 的 商业街 显得 格外 热闹",
        targetPinyin = "Jīnwǎn wénhuàjié de shāngyèjiē xiǎnde géwài rènao",
        wordChips = listOf("今晚:Jīnwǎn", "文化节:wénhuàjié", "的:de", "商业街:shāngyèjiē", "显得:xiǎnde", "格外:géwài", "热闹:rènao"),
        correctAnswer = "今晚,文化节,的,商业街,显得,格外,热闹",
        audioToSpeak = "今晚文化节的商业街显得格外热闹。"
    ),

    Exercise(
        id = "u78_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s4_p2_m3_1", "热闹", "rènao", "ramai / meriah"),
            MatchPairItem("u78_s4_p2_m3_2", "听众", "tīngzhòng", "pendengar"),
            MatchPairItem("u78_s4_p2_m3_3", "互动", "hùdòng", "interaksi"),
            MatchPairItem("u78_s4_p2_m3_4", "音乐", "yīnyuè", "musik")
        )
    ),

    Exercise(
        id = "u78_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramai / meriah",
        sentenceWithBlank = "热闹 (________)",
        targetHanzi = "热闹",
        targetPinyin = "rènao",
        correctAnswer = "renao",
        keyboardKeys = listOf("r", "e", "n", "a", "o", "i", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "热闹"
    ),

    Exercise(
        id = "u78_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyiar radio menyambut panggilan telepon interaksi dari para pendengar.",
        targetHanzi = "电台 主持人 热情 接听 听众 的 互动 电话",
        targetPinyin = "Diàntái zhǔchírén rèqíng jiētīng tīngzhòng de hùdòng diànhuà",
        wordChips = listOf("电台:Diàntái", "主持人:zhǔchírén", "热情:rèqíng", "接听:jiētīng", "听众:tīngzhòng", "的:de", "互动:hùdòng", "电话:diànhuà"),
        correctAnswer = "电台,主持人,热情,接听,听众,的,互动,电话",
        illustrationRes = 0,
        audioToSpeak = "电台主持人热情接听听众的互动电话。"
    ),

    Exercise(
        id = "u78_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这档 夜间 音乐 广播 深受 广大 听众 喜爱 。",
        targetPinyin = "Zhèdàng yèjiān yīnyuè guǎngbō shēnshòu guǎngdà tīngzhòng xǐ'ài .",
        targetTranslation = "Program musik malam ini sangat dicintai oleh banyak pendengar setia.",
        correctAnswer = "Zhèdàng yèjiān yīnyuè guǎngbō shēnshòu guǎngdà tīngzhòng xǐ'ài .\n这档 夜间 音乐 广播 深受 广大 听众 喜爱 。",
        options = listOf(
            "Zhèdàng yèjiān yīnyuè guǎngbō shēnshòu guǎngdà tīngzhòng xǐ'ài .\n这档 夜间 音乐 广播 深受 广大 听众 喜爱 。",
            "Zhèjiā shèqū shūdiàn ménkǒu bǎizhe liǎngpái lǜsè pénzāi .\n这家 社区 书店 门口 摆着 两排 绿色 盆栽 。",
            "Zhèliàng xīnxíng gōngjiāo qìchē chēxiāng kuānchǎng shífēn shūshì .\n这辆 新型 公交 汽车 车厢 宽敞 十分 舒适 。"
        ),
        audioToSpeak = "这档夜间音乐广播深受广大听众喜爱。"
    ),

    Exercise(
        id = "u78_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听众",
        targetPinyin = "tīngzhòng",
        targetTranslation = "pendengar",
        correctAnswer = "pendengar",
        audioToSpeak = "听众",
        pictureOptions = listOf(
            PictureOption("u78_s4_p2_opt7_1", "pendengar", "", R.drawable.art_body_ear, true),
            PictureOption("u78_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u78_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u78_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u78_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendengar",
        sentenceWithBlank = "听众 (________)",
        targetHanzi = "听众",
        targetPinyin = "tīngzhòng",
        correctAnswer = "tingzhong",
        keyboardKeys = listOf("t", "i", "n", "g", "z", "h", "o", "a", "e", "u", "b", "d"),
        audioToSpeak = "听众"
    ),

    Exercise(
        id = "u78_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran buku tahunan di gedung pameran penuh pengunjung dan sangat ramai.",
        targetHanzi = "国际 书展 现场 人来人往 气氛 十分 热闹",
        targetPinyin = "Guójì shūzhǎn xiànchǎng rénláirénwǎng qìfēn shífēn rènao",
        wordChips = listOf("国际:Guójì", "书展:shūzhǎn", "现场:xiànchǎng", "人来人往:rénláirénwǎng", "气氛:qìfēn", "十分:shífēn", "热闹:rènao"),
        correctAnswer = "国际,书展,现场,人来人往,气氛,十分,热闹",
        audioToSpeak = "国际书展现场人来人往，气氛十分热闹。"
    ),

    Exercise(
        id = "u78_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s4_p2_m10_1", "难道", "nándào", "mungkinkah"),
            MatchPairItem("u78_s4_p2_m10_2", "男士", "nánshì", "pria / tuan"),
            MatchPairItem("u78_s4_p2_m10_3", "热闹", "rènao", "ramai / meriah"),
            MatchPairItem("u78_s4_p2_m10_4", "听众", "tīngzhòng", "pendengar")
        )
    )
)
