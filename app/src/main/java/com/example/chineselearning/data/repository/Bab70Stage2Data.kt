package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 70: Profesi, Industri & Layanan Publik - STAGE 2
// =========================================================================

val bab70Stage2Part1Exercises = listOf(
    Exercise(
        id = "u70_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工人",
        targetPinyin = "gōngrén",
        targetTranslation = "pekerja / buruh",
        correctAnswer = "pekerja / buruh",
        audioToSpeak = "工人",
        pictureOptions = listOf(
            PictureOption("u70_s2_p1_opt1_1", "pekerja / buruh", "", R.drawable.art_work_gentleman, true),
            PictureOption("u70_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u70_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u70_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u70_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para pekerja konstruksi bekerja keras membangun jembatan baru.",
        targetHanzi = "建筑 工人 们 正在 辛勤 建设 这座 新桥",
        targetPinyin = "Jiànzhù gōngrén men zhèngzài xīnqín jiànshè zhèzuò xīnqiáo",
        wordChips = listOf("建筑:Jiànzhù", "工人:gōngrén", "们:men", "正在:zhèngzài", "辛勤:xīnqín", "建设:jiànshè", "这座:zhèzuò", "新桥:xīnqiáo"),
        correctAnswer = "建筑,工人,们,正在,辛勤,建设,这座,新桥",
        audioToSpeak = "建筑工人们正在辛勤建设这座新桥。"
    ),

    Exercise(
        id = "u70_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s2_p1_m3_1", "工人", "gōngrén", "pekerja / buruh"),
            MatchPairItem("u70_s2_p1_m3_2", "顾客", "gùkè", "pelanggan"),
            MatchPairItem("u70_s2_p1_m3_3", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u70_s2_p1_m3_4", "热情", "rèqíng", "ramah / antusias")
        )
    ),

    Exercise(
        id = "u70_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekerja / buruh",
        sentenceWithBlank = "工人 (________)",
        targetHanzi = "工人",
        targetPinyin = "gōngrén",
        correctAnswer = "gongren",
        keyboardKeys = listOf("g", "o", "n", "r", "e", "a", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "工人"
    ),

    Exercise(
        id = "u70_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini selalu menyambut setiap pelanggan dengan pelayanan ramah.",
        targetHanzi = "这家 商店 总是 热情 地 为 每位 顾客 服务",
        targetPinyin = "Zhèjiā shāngdiàn zǒngshì rèqíng de wèi měiwèi gùkè fúwù",
        wordChips = listOf("这家:Zhèjiā", "商店:shāngdiàn", "总是:zǒngshì", "热情:rèqíng", "地:de", "为:wèi", "每位:měiwèi", "顾客:gùkè", "服务:fúwù"),
        correctAnswer = "这家,商店,总是,热情,地,为,每位,顾客,服务",
        illustrationRes = 0,
        audioToSpeak = "这家商店总是热情地为每位顾客服务。"
    ),

    Exercise(
        id = "u70_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 不断 提高 质量 以 满足 顾客 需求 。",
        targetPinyin = "Wǒmen búduàn tígāo zhìliàng yǐ mǎnzú gùkè xūqiú .",
        targetTranslation = "Kami terus meningkatkan mutu produk demi memenuhi kebutuhan pelanggan.",
        correctAnswer = "Wǒmen búduàn tígāo zhìliàng yǐ mǎnzú gùkè xūqiú .\n我们 不断 提高 质量 以 满足 顾客 需求 。",
        options = listOf(
            "Wǒmen búduàn tígāo zhìliàng yǐ mǎnzú gùkè xūqiú .\n我们 不断 提高 质量 以 满足 顾客 需求 。",
            "Wǒmen juédìng zhōumò yìqǐ qù jiāowài páshān pāizhào .\n我们 决定 周末 一起 去 郊外 爬山 拍照 。",
            "Wǒmen měitiān zǎochen jiānchí zài cāochǎng pǎobù duànliàn .\n我们 每天 早晨 坚持 在 操场 跑步 锻炼 。"
        ),
        audioToSpeak = "我们不断提高质量以满足顾客需求。"
    ),

    Exercise(
        id = "u70_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顾客",
        targetPinyin = "gùkè",
        targetTranslation = "pelanggan",
        correctAnswer = "pelanggan",
        audioToSpeak = "顾客",
        pictureOptions = listOf(
            PictureOption("u70_s2_p1_opt7_1", "pelanggan", "", R.drawable.art_shop_mall, true),
            PictureOption("u70_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u70_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u70_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u70_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelanggan",
        sentenceWithBlank = "顾客 (________)",
        targetHanzi = "顾客",
        targetPinyin = "gùkè",
        correctAnswer = "guke",
        keyboardKeys = listOf("g", "u", "k", "e", "a", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "顾客"
    ),

    Exercise(
        id = "u70_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap pekerja di pabrik ini mengikuti pelatihan keselamatan rutin.",
        targetHanzi = "工厂 每位 工人 都 参加 定期 安全 培训",
        targetPinyin = "Gōngchǎng měiwèi gōngrén dōu cānjiā dìngqī ānquán péixùn",
        wordChips = listOf("工厂:Gōngchǎng", "每位:měiwèi", "工人:gōngrén", "都:dōu", "参加:cānjiā", "定期:dìngqī", "安全:ānquán", "培训:péixùn"),
        correctAnswer = "工厂,每位,工人,都,参加,定期,安全,培训",
        audioToSpeak = "工厂每位工人都参加定期安全培训。"
    ),

    Exercise(
        id = "u70_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s2_p1_m10_1", "工人", "gōngrén", "pekerja / buruh"),
            MatchPairItem("u70_s2_p1_m10_2", "顾客", "gùkè", "pelanggan"),
            MatchPairItem("u70_s2_p1_m10_3", "需求", "xūqiú", "kebutuhan"),
            MatchPairItem("u70_s2_p1_m10_4", "满足", "mǎnzú", "memenuhi")
        )
    )
)

val bab70Stage2Part2Exercises = listOf(
    Exercise(
        id = "u70_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会员",
        targetPinyin = "huìyuán",
        targetTranslation = "anggota / member",
        correctAnswer = "anggota / member",
        audioToSpeak = "会员",
        pictureOptions = listOf(
            PictureOption("u70_s2_p2_opt1_1", "anggota / member", "", R.drawable.art_person_single, true),
            PictureOption("u70_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u70_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u70_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u70_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjadi anggota toko buku ini mendapat potongan harga khusus.",
        targetHanzi = "成为 这家 书店 的 会员 可以 享受 优惠",
        targetPinyin = "Chéngwéi zhèjiā shūdiàn de huìyuán kěyǐ xiǎngshòu yōuhuì",
        wordChips = listOf("成为:Chéngwéi", "这家:zhèjiā", "书店:shūdiàn", "的:de", "会员:huìyuán", "可以:kěyǐ", "享受:xiǎngshòu", "优惠:yōuhuì"),
        correctAnswer = "成为,这家,书店,的,会员,可以,享受,优惠",
        audioToSpeak = "成为这家书店的会员可以享受优惠。"
    ),

    Exercise(
        id = "u70_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s2_p2_m3_1", "会员", "huìyuán", "anggota / member"),
            MatchPairItem("u70_s2_p2_m3_2", "记者", "jìzhě", "wartawan / reporter"),
            MatchPairItem("u70_s2_p2_m3_3", "采访", "cǎifǎng", "mewawancarai (pers)"),
            MatchPairItem("u70_s2_p2_m3_4", "优惠", "yōuhuì", "diskon / potongan")
        )
    ),

    Exercise(
        id = "u70_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggota / member",
        sentenceWithBlank = "会员 (________)",
        targetHanzi = "会员",
        targetPinyin = "huìyuán",
        correctAnswer = "huiyuan",
        keyboardKeys = listOf("h", "u", "i", "y", "a", "n", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "会员"
    ),

    Exercise(
        id = "u70_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seorang wartawan televisi sedang mewawancarai pemenang lomba sains.",
        targetHanzi = "一位 电视台 记者 正在 采访 获奖 选手",
        targetPinyin = "Yíwèi diànshìtái jìzhě zhèngzài cǎifǎng huòjiǎng xuǎnshǒu",
        wordChips = listOf("一位:Yíwèi", "电视台:diànshìtái", "记者:jìzhě", "正在:zhèngzài", "采访:cǎifǎng", "获奖:huòjiǎng", "选手:xuǎnshǒu"),
        correctAnswer = "一位,电视台,记者,正在,采访,获奖,选手",
        illustrationRes = 0,
        audioToSpeak = "一位电视台记者正在采访获奖选手。"
    ),

    Exercise(
        id = "u70_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "记者 在 发布 会上 飞快 地 记录 要点 。",
        targetPinyin = "Jìzhě zài fābù huìshàng fēikuài de jìlù yàodiǎn .",
        targetTranslation = "Wartawan mencatat poin penting konferensi pers dengan sangat cepat.",
        correctAnswer = "Jìzhě zài fābù huìshàng fēikuài de jìlù yàodiǎn .\n记者 在 发布 会上 飞快 地 记录 要点 。",
        options = listOf(
            "Jìzhě zài fābù huìshàng fēikuài de jìlù yàodiǎn .\n记者 在 发布 会上 飞快 地 记录 要点 。",
            "Chúshī zài chúfáng lǐmiàn shúliàn de qiēzhe shūcài .\n厨师 在 厨房 里面 熟练 地 切着 蔬菜 。",
            "Sījī zài chēzhàn ménkǒu nàixīn de děngdài lǚkè .\n司机 在 车站 门口 耐心 地 等待 旅客 。"
        ),
        audioToSpeak = "记者在发布会上飞快地记录要点。"
    ),

    Exercise(
        id = "u70_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记者",
        targetPinyin = "jìzhě",
        targetTranslation = "wartawan / reporter",
        correctAnswer = "wartawan / reporter",
        audioToSpeak = "记者",
        pictureOptions = listOf(
            PictureOption("u70_s2_p2_opt7_1", "wartawan / reporter", "", R.drawable.art_digi_camera, true),
            PictureOption("u70_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u70_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u70_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u70_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wartawan / reporter",
        sentenceWithBlank = "记者 (________)",
        targetHanzi = "记者",
        targetPinyin = "jìzhě",
        correctAnswer = "jizhe",
        keyboardKeys = listOf("j", "i", "z", "h", "e", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "记者"
    ),

    Exercise(
        id = "u70_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu sudah mendaftar menjadi anggota pusat kebugaran ini?",
        targetHanzi = "你 已经 办理 这家 健身房 的 会员卡 了 吗",
        targetPinyin = "Nǐ yǐjīng bànlǐ zhèjiā jiànshēnfáng de huìyuánkǎ le ma",
        wordChips = listOf("你:Nǐ", "已经:yǐjīng", "办理:bànlǐ", "这家:zhèjiā", "健身房:jiànshēnfáng", "的:de", "会员卡:huìyuánkǎ", "了:le", "吗:ma"),
        correctAnswer = "你,已经,办理,这家,健身房,的,会员卡,了,吗",
        audioToSpeak = "你已经办理这家健身房的会员卡了吗？"
    ),

    Exercise(
        id = "u70_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s2_p2_m10_1", "工人", "gōngrén", "pekerja"),
            MatchPairItem("u70_s2_p2_m10_2", "顾客", "gùkè", "pelanggan"),
            MatchPairItem("u70_s2_p2_m10_3", "会员", "huìyuán", "anggota / member"),
            MatchPairItem("u70_s2_p2_m10_4", "记者", "jìzhě", "wartawan")
        )
    )
)
