package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage4Part1Exercises = listOf(
    Exercise(
        id = "u178_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "似的",
        targetPinyin = "shìde",
        targetTranslation = "seperti / bagaikan",
        correctAnswer = "seperti / bagaikan",
        audioToSpeak = "似的",
        pictureOptions = listOf(
            PictureOption("u178_s4_p1_opt1_1", "seperti / bagaikan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u178_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u178_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u178_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u178_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事件",
        targetPinyin = "shìjiàn",
        targetTranslation = "peristiwa / kejadian",
        correctAnswer = "peristiwa / kejadian",
        audioToSpeak = "事件",
        pictureOptions = listOf(
            PictureOption("u178_s4_p1_opt2_1", "peristiwa / kejadian", "", R.drawable.art_cal_today, true),
            PictureOption("u178_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u178_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u178_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s4_p1_m3_1", "似的", "shìde", "seperti / bagaikan"),
            MatchPairItem("u178_s4_p1_m3_2", "事件", "shìjiàn", "peristiwa / kejadian"),
            MatchPairItem("u178_s4_p1_m3_3", "题目", "tímù", "judul / soal"),
            MatchPairItem("u178_s4_p1_m3_4", "一致", "yízhì", "serempak / sependapat")
        )
    ),

    Exercise(
        id = "u178_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperti / bagaikan",
        sentenceWithBlank = "似的 (________)",
        targetHanzi = "似的",
        targetPinyin = "shìde",
        correctAnswer = "shide",
        keyboardKeys = listOf("s", "h", "i", "d", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "似的"
    ),

    Exercise(
        id = "u178_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peristiwa / kejadian",
        sentenceWithBlank = "事件 (________)",
        targetHanzi = "事件",
        targetPinyin = "shìjiàn",
        correctAnswer = "shijian",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "事件"
    ),

    Exercise(
        id = "u178_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 跑 得 像 风 似的 ， 一转眼 就 不见 了 。",
        targetPinyin = "Tā pǎo de xiàng fēng shìde , yìzhuǎnyǎn jiù bújiàn le .",
        targetTranslation = "Ia berlari bagaikan angin, sekejap mata sudah tidak terlihat.",
        correctAnswer = "Ia berlari bagaikan angin, sekejap mata sudah tidak terlihat.",
        audioToSpeak = "他跑得像风似的，一转眼就不见了。",
        options = listOf(
            "Ia berlari bagaikan angin, sekejap mata sudah tidak terlihat.",
            "Peristiwa itu menjadi perbincangan hangat di media sosial.",
            "Soal ujian matematika hari ini cukup menantang.",
            "Semua anggota rapat sepakat menyetujui rencana baru."
        )
    ),

    Exercise(
        id = "u178_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 起 突发 事件 引起 了 大家 的 广泛 关注 。",
        targetPinyin = "Zhè qǐ tūfā shìjiàn yǐnqǐ le dàjiā de guǎngfàn guānzhù .",
        targetTranslation = "Peristiwa mendadak ini menarik perhatian luas dari masyarakat.",
        correctAnswer = "Peristiwa mendadak ini menarik perhatian luas dari masyarakat.",
        illustrationRes = 0,
        audioToSpeak = "这起突发事件引起了大家的广泛关注。",
        options = listOf(
            "Peristiwa mendadak ini menarik perhatian luas dari masyarakat.",
            "Wajahnya memerah seperti apel matang.",
            "Tolong baca soal dengan teliti sebelum menjawab.",
            "Pendapat kami berdua kali ini sangat sejalan."
        )
    ),

    Exercise(
        id = "u178_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan tersenyum bagaikan sekuntum bunga.",
        targetHanzi = "妹妹 笑 得 像 一 朵 花 似的 。",
        targetPinyin = "Mèimei xiào de xiàng yì duǒ huā shìde .",
        wordChips = listOf("妹妹:Mèimei", "笑:xiào", "得:de", "像:xiàng", "一:yì", "朵:duǒ", "花:huā", "似的:shìde", "。:."),
        correctAnswer = "妹妹,笑,得,像,一,朵,花,似的,。",
        illustrationRes = 0,
        audioToSpeak = "妹妹笑得像一朵花似的。"
    ),

    Exercise(
        id = "u178_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Media segera melaporkan perkembangan peristiwa penting ini.",
        targetHanzi = "媒体 及时 报道 了 这 次 重要 事件 的 进展 。",
        targetPinyin = "Méitǐ jíshí bàodào le zhè cì zhòngyào shìjiàn de jìnzhǎn .",
        wordChips = listOf("媒体:Méitǐ", "及时:jíshí", "报道:bàodào", "了:le", "这:zhè", "次:cì", "重要:zhòngyào", "事件:shìjiàn", "的:de", "进展:jìnzhǎn", "。:."),
        correctAnswer = "媒体,及时,报道,了,这,次,重要,事件,的,进展,。",
        audioToSpeak = "媒体及时报道了这次重要事件的进展。"
    ),

    Exercise(
        id = "u178_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini panasnya seperti di dalam kukusan.",
        targetHanzi = "今天 热 得 像 蒸笼 似的 。",
        targetPinyin = "Jīntiān rè de xiàng zhēnglóng shìde .",
        wordChips = listOf("今天:Jīntiān", "热:rè", "得:de", "像:xiàng", "蒸笼:zhēnglóng", "似的:shìde", "。:."),
        correctAnswer = "今天,热,得,像,蒸笼,似的,。",
        audioToSpeak = "今天热得像蒸笼似的。"
    )
)

val bab178Stage4Part2Exercises = listOf(
    Exercise(
        id = "u178_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "题目",
        targetPinyin = "tímù",
        targetTranslation = "judul / soal",
        correctAnswer = "judul / soal",
        audioToSpeak = "题目",
        pictureOptions = listOf(
            PictureOption("u178_s4_p2_opt1_1", "judul / soal", "", R.drawable.art_edu_notebook, true),
            PictureOption("u178_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u178_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u178_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u178_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一致",
        targetPinyin = "yízhì",
        targetTranslation = "serempak / sependapat",
        correctAnswer = "serempak / sependapat",
        audioToSpeak = "一致",
        pictureOptions = listOf(
            PictureOption("u178_s4_p2_opt2_1", "serempak / sependapat", "", R.drawable.art_etq_bow, true),
            PictureOption("u178_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u178_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s4_p2_m3_1", "似的", "shìde", "seperti / bagaikan"),
            MatchPairItem("u178_s4_p2_m3_2", "事件", "shìjiàn", "peristiwa / kejadian"),
            MatchPairItem("u178_s4_p2_m3_3", "题目", "tímù", "judul / soal"),
            MatchPairItem("u178_s4_p2_m3_4", "一致", "yízhì", "serempak / sependapat")
        )
    ),

    Exercise(
        id = "u178_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "judul / soal",
        sentenceWithBlank = "题目 (________)",
        targetHanzi = "题目",
        targetPinyin = "tímù",
        correctAnswer = "timu",
        keyboardKeys = listOf("t", "i", "m", "u", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "题目"
    ),

    Exercise(
        id = "u178_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serempak / sependapat",
        sentenceWithBlank = "一致 (________)",
        targetHanzi = "一致",
        targetPinyin = "yízhì",
        correctAnswer = "yizhi",
        keyboardKeys = listOf("y", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "一致"
    ),

    Exercise(
        id = "u178_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 道 思考 题目 很有趣 ， 我 琢磨 了 半天 。",
        targetPinyin = "Zhè dào sīkǎo tímù hěnyǒuqù , wǒ zuómo le bàntiān .",
        targetTranslation = "Soal berpikir ini sangat menarik, saya memikirkannya lama sekali.",
        correctAnswer = "Soal berpikir ini sangat menarik, saya memikirkannya lama sekali.",
        audioToSpeak = "这道思考题目很有趣，我琢磨了半天。",
        options = listOf(
            "Soal berpikir ini sangat menarik, saya memikirkannya lama sekali.",
            "Semua juri sepakat memberikan nilai tertinggi untuk tim ini.",
            "Ia terlihat sangat akrab seperti teman lama.",
            "Peristiwa sejarah ini tercatat jelas di buku pelajaran."
        )
    ),

    Exercise(
        id = "u178_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 讨论 ， 大家 的 意见 终于 达成 一致 了 。",
        targetPinyin = "Jīngguò tǎolùn , dàjiā de yìjiàn zhōngyú dáchéng yízhì le .",
        targetTranslation = "Setelah berdiskusi, pendapat semua orang akhirnya mencapai kesepakatan.",
        correctAnswer = "Setelah berdiskusi, pendapat semua orang akhirnya mencapai kesepakatan.",
        illustrationRes = 0,
        audioToSpeak = "经过讨论，大家的意见终于达成一致了。",
        options = listOf(
            "Setelah berdiskusi, pendapat semua orang akhirnya mencapai kesepakatan.",
            "Judul esai yang kamu pilih sangat menarik perhatian.",
            "Pemandangan di sini indah bagaikan lukisan.",
            "Polisi sedang menyelidiki penyebab kejadian tersebut."
        )
    ),

    Exercise(
        id = "u178_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong baca dulu syarat soal dengan teliti baru mulai menulis.",
        targetHanzi = "请 先 仔细 看 清楚 题目 要求 再 动笔 。",
        targetPinyin = "Qǐng xiān zǐxì kàn qīngchu tímù yāoqiú zài dòngbǐ .",
        wordChips = listOf("请:Qǐng", "先:xiān", "仔细:zǐxì", "看:kàn", "清楚:qīngchu", "题目:tímù", "要求:yāoqiú", "再:zài", "动笔:dòngbǐ", "。:."),
        correctAnswer = "请,先,仔细,看,清楚,题目,要求,再,动笔,。",
        illustrationRes = 0,
        audioToSpeak = "请先仔细看清楚题目要求再动笔。"
    ),

    Exercise(
        id = "u178_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film ini meraih pujian serempak dari para penonton.",
        targetHanzi = "这 部 电影 获得 了 观众 的 一致 好评 。",
        targetPinyin = "Zhè bù diànyǐng huòdé le guānzhòng de yízhì hǎopíng .",
        wordChips = listOf("这:Zhè", "部:bù", "电影:diànyǐng", "获得:huòdé", "了:le", "观众:guānzhòng", "的:de", "一致:yízhì", "好评:hǎopíng", "。:."),
        correctAnswer = "这,部,电影,获得,了,观众,的,一致,好评,。",
        audioToSpeak = "这部电影获得了观众的一致好评。"
    ),

    Exercise(
        id = "u178_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menjaga langkah tetap seirama agar bisa selesai dengan lancar.",
        targetHanzi = "我们 必须 保持 步调 一致 才 能 顺利 完成 。",
        targetPinyin = "Wǒmen bìxū bǎochí bùdiào yízhì cái néng shùnlì wánchéng .",
        wordChips = listOf("我们:Wǒmen", "必须:bìxū", "保持:bǎochí", "步调:bùdiào", "一致:yízhì", "才:cái", "能:néng", "顺利:shùnlì", "完成:wánchéng", "。:."),
        correctAnswer = "我们,必须,保持,步调,一致,才,能,顺利,完成,。",
        audioToSpeak = "我们必须保持步调一致才能顺利完成。"
    )
)
