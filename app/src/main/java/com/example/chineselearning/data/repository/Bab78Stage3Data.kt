package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 78: Media Massa, Berita & Iklan - STAGE 3
// =========================================================================

val bab78Stage3Part1Exercises = listOf(
    Exercise(
        id = "u78_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观众",
        targetPinyin = "guānzhòng",
        targetTranslation = "penonton / hadirin",
        correctAnswer = "penonton / hadirin",
        audioToSpeak = "观众",
        pictureOptions = listOf(
            PictureOption("u78_s3_p1_opt1_1", "penonton / hadirin", "", R.drawable.art_two_friends, true),
            PictureOption("u78_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u78_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u78_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u78_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penampilan panggung malam ini memukau seluruh penonton di gedung teater.",
        targetHanzi = "今晚 的 演出 精彩 极了 观众 纷纷 鼓掌",
        targetPinyin = "Jīnwǎn de yǎnchū jīngcǎi jíle guānzhòng fēnfēn gǔzhǎng",
        wordChips = listOf("今晚:Jīnwǎn", "的:de", "演出:yǎnchū", "精彩:jīngcǎi", "极了:jíle", "观众:guānzhòng", "纷纷:fēnfēn", "鼓掌:gǔzhǎng"),
        correctAnswer = "今晚,的,演出,精彩,极了,观众,纷纷,鼓掌",
        audioToSpeak = "今晚的演出精彩极了，观众纷纷鼓掌。"
    ),

    Exercise(
        id = "u78_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s3_p1_m3_1", "观众", "guānzhòng", "penonton / hadirin"),
            MatchPairItem("u78_s3_p1_m3_2", "广播", "guǎngbō", "siaran radio"),
            MatchPairItem("u78_s3_p1_m3_3", "剧场", "jùchǎng", "gedung teater"),
            MatchPairItem("u78_s3_p1_m3_4", "电台", "diàntái", "stasiun radio")
        )
    ),

    Exercise(
        id = "u78_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penonton / hadirin",
        sentenceWithBlank = "观众 (________)",
        targetHanzi = "观众",
        targetPinyin = "guānzhòng",
        correctAnswer = "guanzhong",
        keyboardKeys = listOf("g", "u", "a", "n", "z", "h", "o", "e", "i", "b", "d", "j"),
        audioToSpeak = "观众"
    ),

    Exercise(
        id = "u78_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi saat mengemudi dia mendengarkan siaran berita lalu lintas.",
        targetHanzi = "每天 早上 开车 时 他 都 收听 交通 广播",
        targetPinyin = "Měitiān zǎoshang kāichē shí tā dōu shōutīng jiāotōng guǎngbō",
        wordChips = listOf("每天:Měitiān", "早上:zǎoshang", "开车:kāichē", "时:shí", "他:tā", "都:dōu", "收听:shōutīng", "交通:jiāotōng", "广播:guǎngbō"),
        correctAnswer = "每天,早上,开车,时,他,都,收听,交通,广播",
        illustrationRes = 0,
        audioToSpeak = "每天早上开车时他都收听交通广播。"
    ),

    Exercise(
        id = "u78_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "车站 广播 正在 提醒 旅客 尽快 检票 上车 。",
        targetPinyin = "Chēzhàn guǎngbō zhèngzài tíxǐng lǚkè jǐnkuài jiǎnpiào shàngchē .",
        targetTranslation = "Pengumuman siaran stasiun mengingatkan penumpang segera naik kereta.",
        correctAnswer = "Chēzhàn guǎngbō zhèngzài tíxǐng lǚkè jǐnkuài jiǎnpiào shàngchē .\n车站 广播 正在 提醒 旅客 尽快 检票 上车 。",
        options = listOf(
            "Chēzhàn guǎngbō zhèngzài tíxǐng lǚkè jǐnkuài jiǎnpiào shàngchē .\n车站 广播 正在 提醒 旅客 尽快 检票 上车 。",
            "Xuéxiào shítáng zhèngzài zhǔnbèi wǔcān gōngyìng měiwèi fàncài .\n学校 食堂 正在 准备 午餐 供应 美味 饭菜 。",
            "Gōngyuán huājiàng zhèngzài xiūjiǎn cǎopíng jiāoguàn xīnzāi huāmù .\n公园 花匠 正在 修剪 草坪 浇灌 新栽 花木 。"
        ),
        audioToSpeak = "车站广播正在提醒旅客尽快检票上车。"
    ),

    Exercise(
        id = "u78_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广播",
        targetPinyin = "guǎngbō",
        targetTranslation = "siaran radio",
        correctAnswer = "siaran radio",
        audioToSpeak = "广播",
        pictureOptions = listOf(
            PictureOption("u78_s3_p1_opt7_1", "siaran radio", "", R.drawable.art_body_ear, true),
            PictureOption("u78_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u78_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u78_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u78_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siaran radio",
        sentenceWithBlank = "广播 (________)",
        targetHanzi = "广播",
        targetPinyin = "guǎngbō",
        correctAnswer = "guangbo",
        keyboardKeys = listOf("g", "u", "a", "n", "b", "o", "e", "i", "d", "h", "j", "l"),
        audioToSpeak = "广播"
    ),

    Exercise(
        id = "u78_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Acara debat televisi ini menarik perhatian jutaan penonton setia.",
        targetHanzi = "这档 电视 节目 吸引 了 众多 忠实 观众",
        targetPinyin = "Zhèdàng diànshì jiémù xīyǐn le zhòngduō zhōngshí guānzhòng",
        wordChips = listOf("这档:Zhèdàng", "电视:diànshì", "节目:jiémù", "吸引:xīyǐn", "了:le", "众多:zhòngduō", "忠实:zhōngshí", "观众:guānzhòng"),
        correctAnswer = "这档,电视,节目,吸引,了,众多,忠实,观众",
        audioToSpeak = "这档电视节目吸引了众多忠实观众。"
    ),

    Exercise(
        id = "u78_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s3_p1_m10_1", "观众", "guānzhòng", "penonton / hadirin"),
            MatchPairItem("u78_s3_p1_m10_2", "广播", "guǎngbō", "siaran radio"),
            MatchPairItem("u78_s3_p1_m10_3", "忠实", "zhōngshí", "setia"),
            MatchPairItem("u78_s3_p1_m10_4", "检票", "jiǎnpiào", "periksa tiket")
        )
    )
)

val bab78Stage3Part2Exercises = listOf(
    Exercise(
        id = "u78_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流行",
        targetPinyin = "liúxíng",
        targetTranslation = "populer / tren",
        correctAnswer = "populer / tren",
        audioToSpeak = "流行",
        pictureOptions = listOf(
            PictureOption("u78_s3_p2_opt1_1", "populer / tren", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u78_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u78_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u78_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u78_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lagu pop terbaru ini sedang sangat populer di kalangan anak muda.",
        targetHanzi = "这首 新歌 最近 在 年轻人 中 非常 流行",
        targetPinyin = "Zhèshǒu xīngē zuìjìn zài niánqīngrén zhōng fēicháng liúxíng",
        wordChips = listOf("这首:Zhèshǒu", "新歌:xīngē", "最近:zuìjìn", "在:zài", "年轻人:niánqīngrén", "中:zhōng", "非常:fēicháng", "流行:liúxíng"),
        correctAnswer = "这首,新歌,最近,在,年轻人,中,非常,流行",
        audioToSpeak = "这首新歌最近在年轻人中非常流行。"
    ),

    Exercise(
        id = "u78_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s3_p2_m3_1", "流行", "liúxíng", "populer / tren"),
            MatchPairItem("u78_s3_p2_m3_2", "目的地", "mùdìdì", "destinasi / tujuan"),
            MatchPairItem("u78_s3_p2_m3_3", "报道", "bàodào", "liputan / berita"),
            MatchPairItem("u78_s3_p2_m3_4", "热门", "rèmén", "populer / favorit")
        )
    ),

    Exercise(
        id = "u78_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "populer / tren",
        sentenceWithBlank = "流行 (________)",
        targetHanzi = "流行",
        targetPinyin = "liúxíng",
        correctAnswer = "liuxing",
        keyboardKeys = listOf("l", "i", "u", "x", "n", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "流行"
    ),

    Exercise(
        id = "u78_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menurut laporan majalah wisata, kota kuno ini menjadi destinasi favorit.",
        targetHanzi = "据 旅游 杂志 报道 这座 古城 是 热门 目的地",
        targetPinyin = "Jù lǚyóu zázhì bàodào zhèzuò gǔchéng shì rèmén mùdìdì",
        wordChips = listOf("据:Jù", "旅游:lǚyóu", "杂志:zázhì", "报道:bàodào", "这座:zhèzuò", "古城:gǔchéng", "是:shì", "热门:rèmén", "目的地:mùdìdì"),
        correctAnswer = "据,旅游,杂志,报道,这座,古城,是,热门,目的地",
        illustrationRes = 0,
        audioToSpeak = "据旅游杂志报道，这座古城是热门目的地。"
    ),

    Exercise(
        id = "u78_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞行 三个 小时 后 我们 顺利 到达 目的地 。",
        targetPinyin = "Fēixíng sānge xiǎoshí hòu wǒmen shùnlì dàodá mùdìdì .",
        targetTranslation = "Setelah penerbangan tiga jam kami akhirnya tiba di kota tujuan.",
        correctAnswer = "Fēixíng sānge xiǎoshí hòu wǒmen shùnlì dàodá mùdìdì .\n飞行 三个 小时 后 我们 顺利 到达 目的地 。",
        options = listOf(
            "Fēixíng sānge xiǎoshí hòu wǒmen shùnlì dàodá mùdìdì .\n飞行 三个 小时 后 我们 顺利 到达 目的地 。",
            "Xuéxí sānge xīngqī hòu wǒmen jīběn zhǎngwò yǔfǎdiǎn .\n学习 三个 星期 后 我们 基本 掌握 语法点 。",
            "Děngdài shífēn zhōng hòu wǒmen zhōngyú děngdào gōngjiāochē .\n等待 十分 钟 后 我们 终于 等到 公交车 。"
        ),
        audioToSpeak = "飞行三个小时后我们顺利到达目的地。"
    ),

    Exercise(
        id = "u78_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目的地",
        targetPinyin = "mùdìdì",
        targetTranslation = "destinasi / tujuan",
        correctAnswer = "destinasi / tujuan",
        audioToSpeak = "目的地",
        pictureOptions = listOf(
            PictureOption("u78_s3_p2_opt7_1", "destinasi / tujuan", "", R.drawable.art_tour_airport, true),
            PictureOption("u78_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u78_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u78_s3_p2_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u78_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "destinasi / tujuan",
        sentenceWithBlank = "目的地 (________)",
        targetHanzi = "目的地",
        targetPinyin = "mùdìdì",
        correctAnswer = "mudidi",
        keyboardKeys = listOf("m", "u", "d", "i", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "目的地"
    ),

    Exercise(
        id = "u78_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Video pendek berita kini menjadi cara populer bagi warga mengikuti kabar.",
        targetHanzi = "短视频 如今 已 成为 很 流行 的 传播 方式",
        targetPinyin = "Duǎnshìpín rújīn yǐ chéngwéi hěn liúxíng de chuánbō fāngshì",
        wordChips = listOf("短视频:Duǎnshìpín", "如今:rújīn", "已:yǐ", "成为:chéngwéi", "很:hěn", "流行:liúxíng", "的:de", "传播:chuánbō", "方式:fāngshì"),
        correctAnswer = "短视频,如今,已,成为,很,流行,的,传播,方式",
        audioToSpeak = "短视频如今已成为很流行的传播方式。"
    ),

    Exercise(
        id = "u78_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s3_p2_m10_1", "观众", "guānzhòng", "penonton"),
            MatchPairItem("u78_s3_p2_m10_2", "广播", "guǎngbō", "siaran radio"),
            MatchPairItem("u78_s3_p2_m10_3", "流行", "liúxíng", "populer / tren"),
            MatchPairItem("u78_s3_p2_m10_4", "目的地", "mùdìdì", "destinasi / tujuan")
        )
    )
)
