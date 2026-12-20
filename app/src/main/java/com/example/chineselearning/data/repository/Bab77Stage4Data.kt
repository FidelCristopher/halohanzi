package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 77: Perangkat Pintar, Komputer & Data - STAGE 4
// =========================================================================

val bab77Stage4Part1Exercises = listOf(
    Exercise(
        id = "u77_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "馒头",
        targetPinyin = "mántou",
        targetTranslation = "roti kukus / mantou",
        correctAnswer = "roti kukus / mantou",
        audioToSpeak = "馒头",
        pictureOptions = listOf(
            PictureOption("u77_s4_p1_opt1_1", "roti kukus / mantou", "", R.drawable.art_food_bread, true),
            PictureOption("u77_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u77_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u77_s4_p1_opt1_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u77_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di Tiongkok utara banyak orang menyukai mantou hangat sebagai makanan pokok.",
        targetHanzi = "在 北方 许多 人 喜欢 吃 热乎 的 白 馒头",
        targetPinyin = "Zài běifāng xǔduō rén xǐhuan chī rèhu de bái mántou",
        wordChips = listOf("在:Zài", "北方:běifāng", "许多:xǔduō", "人:rén", "喜欢:xǐhuan", "吃:chī", "热乎:rèhu", "的:de", "白:bái", "馒头:mántou"),
        correctAnswer = "在,北方,许多,人,喜欢,吃,热乎,的,白,馒头",
        audioToSpeak = "在北方许多人喜欢吃热乎的白馒头。"
    ),

    Exercise(
        id = "u77_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s4_p1_m3_1", "馒头", "mántou", "roti kukus / mantou"),
            MatchPairItem("u77_s4_p1_m3_2", "讨厌", "tǎoyàn", "tidak suka / menyebalkan"),
            MatchPairItem("u77_s4_p1_m3_3", "弹窗", "tánchuāng", "jendela pop-up"),
            MatchPairItem("u77_s4_p1_m3_4", "北方", "běifāng", "wilayah utara")
        )
    ),

    Exercise(
        id = "u77_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "roti kukus / mantou",
        sentenceWithBlank = "馒头 (________)",
        targetHanzi = "馒头",
        targetPinyin = "mántou",
        correctAnswer = "mantou",
        keyboardKeys = listOf("m", "a", "n", "t", "o", "u", "e", "i", "b", "d", "g", "h"),
        audioToSpeak = "馒头"
    ),

    Exercise(
        id = "u77_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat browsing di komputer saya paling tidak suka iklan pop-up mendadak.",
        targetHanzi = "上网 时 我 最 讨厌 突然 弹出 的 广告 窗口",
        targetPinyin = "Shàngwǎng shí wǒ zuì tǎoyàn tūrán tánchū de guǎnggào chuāngkǒu",
        wordChips = listOf("上网:Shàngwǎng", "时:shí", "我:wǒ", "最:zuì", "讨厌:tǎoyàn", "突然:tūrán", "弹出:tánchū", "的:de", "广告:guǎnggào", "窗口:chuāngkǒu"),
        correctAnswer = "上网,时,我,最,讨厌,突然,弹出,的,广告,窗口",
        illustrationRes = 0,
        audioToSpeak = "上网时我最讨厌突然弹出的广告窗口。"
    ),

    Exercise(
        id = "u77_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 时 手机 突然 没电 真是 太 讨厌 了 。",
        targetPinyin = "Gōngzuò shí shǒujī tūrán méidiàn zhēnshì tài tǎoyàn le .",
        targetTranslation = "Ponsel yang tiba-tiba kehabisan baterai saat bekerja sungguh menyebalkan.",
        correctAnswer = "Gōngzuò shí shǒujī tūrán méidiàn zhēnshì tài tǎoyàn le .\n工作 时 手机 突然 没电 真是 太 讨厌 了 。",
        options = listOf(
            "Gōngzuò shí shǒujī tūrán méidiàn zhēnshì tài tǎoyàn le .\n工作 时 手机 突然 没电 真是 太 讨厌 了 。",
            "Fàngjià shí quánjiā yìqǐ lǚyóu zhēnshì tài kāixīn le .\n放假 时 全家 一起 旅游 真是 太 开心 了 。",
            "Xiàyǔ hòu gōngyuán kōngqì qīngxīn zhēnshì tài shūfu le .\n下雨 后 公园 空气 清新 真是 太 舒服 了 。"
        ),
        audioToSpeak = "工作时手机突然没电真是太讨厌了。"
    ),

    Exercise(
        id = "u77_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讨厌",
        targetPinyin = "tǎoyàn",
        targetTranslation = "tidak suka / menyebalkan",
        correctAnswer = "tidak suka / menyebalkan",
        audioToSpeak = "讨厌",
        pictureOptions = listOf(
            PictureOption("u77_s4_p1_opt7_1", "tidak suka / menyebalkan", "", R.drawable.art_weather_rain, true),
            PictureOption("u77_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u77_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u77_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u77_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak suka / menyebalkan",
        sentenceWithBlank = "讨厌 (________)",
        targetHanzi = "讨厌",
        targetPinyin = "tǎoyàn",
        correctAnswer = "taoyan",
        keyboardKeys = listOf("t", "a", "o", "y", "n", "e", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "讨厌"
    ),

    Exercise(
        id = "u77_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi ini ibu mengukus mantou lembut dan memasak bubur hangat.",
        targetHanzi = "今天 早上 妈妈 蒸 了 柔软 的 馒头 配 热粥",
        targetPinyin = "Jīntiān zǎoshang māma zhēng le róuruǎn de mántou pèi rèzhōu",
        wordChips = listOf("今天:Jīntiān", "早上:zǎoshang", "妈妈:māma", "蒸:zhēng", "了:le", "柔软:róuruǎn", "的:de", "馒头:mántou", "配:pèi", "热粥:rèzhōu"),
        correctAnswer = "今天,早上,妈妈,蒸,了,柔软,的,馒头,配,热粥",
        audioToSpeak = "今天早上妈妈蒸了柔软的馒头配热粥。"
    ),

    Exercise(
        id = "u77_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s4_p1_m10_1", "馒头", "mántou", "roti kukus / mantou"),
            MatchPairItem("u77_s4_p1_m10_2", "讨厌", "tǎoyàn", "tidak suka / menyebalkan"),
            MatchPairItem("u77_s4_p1_m10_3", "没电", "méidiàn", "habis baterai"),
            MatchPairItem("u77_s4_p1_m10_4", "窗口", "chuāngkǒu", "jendela layar")
        )
    )
)

val bab77Stage4Part2Exercises = listOf(
    Exercise(
        id = "u77_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "童年",
        targetPinyin = "tóngnián",
        targetTranslation = "masa kecil",
        correctAnswer = "masa kecil",
        audioToSpeak = "童年",
        pictureOptions = listOf(
            PictureOption("u77_s4_p2_opt1_1", "masa kecil", "", R.drawable.art_child_boy, true),
            PictureOption("u77_s4_p2_opt1_2", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u77_s4_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s4_p2_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u77_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Album foto digital ini menyimpan banyak kenangan indah masa kecil saya.",
        targetHanzi = "这个 电子 相册 保存 了 许多 美好 童年 回忆",
        targetPinyin = "Zhège diànzǐ xiàngcè bǎocún le xǔduō měihǎo tóngnián huíyì",
        wordChips = listOf("这个:Zhège", "电子:diànzǐ", "相册:xiàngcè", "保存:bǎocún", "了:le", "许多:xǔduō", "美好:měihǎo", "童年:tóngnián", "回忆:huíyì"),
        correctAnswer = "这个,电子,相册,保存,了,许多,美好,童年,回忆",
        audioToSpeak = "这个电子相册保存了许多美好童年回忆。"
    ),

    Exercise(
        id = "u77_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s4_p2_m3_1", "童年", "tóngnián", "masa kecil"),
            MatchPairItem("u77_s4_p2_m3_2", "一切", "yíqiè", "segala sesuatu / semuanya"),
            MatchPairItem("u77_s4_p2_m3_3", "相册", "xiàngcè", "album foto"),
            MatchPairItem("u77_s4_p2_m3_4", "正常", "zhèngcháng", "normal / lancar")
        )
    ),

    Exercise(
        id = "u77_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa kecil",
        sentenceWithBlank = "童年 (________)",
        targetHanzi = "童年",
        targetPinyin = "tóngnián",
        correctAnswer = "tongnian",
        keyboardKeys = listOf("t", "o", "n", "g", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "童年"
    ),

    Exercise(
        id = "u77_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah sistem diperbaiki, semua fungsi komputer kembali berjalan normal.",
        targetHanzi = "系统 修复 以后 电脑 的 一切 功能 恢复 正常",
        targetPinyin = "Xìtǒng xiūfù yǐhòu diànnǎo de yíqiè gōngnéng huīfù zhèngcháng",
        wordChips = listOf("系统:Xìtǒng", "修复:xiūfù", "以后:yǐhòu", "电脑:diànnǎo", "的:de", "一切:yíqiè", "功能:gōngnéng", "恢复:huīfù", "正常:zhèngcháng"),
        correctAnswer = "系统,修复,以后,电脑,的,一切,功能,恢复,正常",
        illustrationRes = 0,
        audioToSpeak = "系统修复以后，电脑的一切功能恢复正常。"
    ),

    Exercise(
        id = "u77_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 科技 会议 的 一切 准备 工作 都 就绪 了 。",
        targetPinyin = "Míngtiān kējì huìyì de yíqiè zhǔnbèi gōngzuò dōu jiùxù le .",
        targetTranslation = "Segala persiapan untuk konferensi teknologi besok sudah beres.",
        correctAnswer = "Míngtiān kējì huìyì de yíqiè zhǔnbèi gōngzuò dōu jiùxù le .\n明天 科技 会议 的 一切 准备 工作 都 就绪 了 。",
        options = listOf(
            "Míngtiān kējì huìyì de yíqiè zhǔnbèi gōngzuò dōu jiùxù le .\n明天 科技 会议 的 一切 准备 工作 都 就绪 了 。",
            "Zuótiān xiàwǔ zúqiú bǐsài de zuìzhōng bǐfēn yǐjīng gōngbù le .\n昨天 下午 足球 比赛 的 最终 比分 已经 公布 了 。",
            "Qiūtiān gōngyuán húbiān xiǎolù de jǐngsè biànde fēicháng mírén le .\n秋天 公园 湖边 小路 的 景色 变得 非常 迷人 了 。"
        ),
        audioToSpeak = "明天科技会议的一切准备工作都就绪了。"
    ),

    Exercise(
        id = "u77_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一切",
        targetPinyin = "yíqiè",
        targetTranslation = "semuanya / segala sesuatu",
        correctAnswer = "semuanya / segala sesuatu",
        audioToSpeak = "一切",
        pictureOptions = listOf(
            PictureOption("u77_s4_p2_opt7_1", "semuanya / segala sesuatu", "", R.drawable.art_tour_travel, true),
            PictureOption("u77_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u77_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u77_s4_p2_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u77_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semuanya / segala sesuatu",
        sentenceWithBlank = "一切 (________)",
        targetHanzi = "一切",
        targetPinyin = "yíqiè",
        correctAnswer = "yiqie",
        keyboardKeys = listOf("y", "i", "q", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "一切"
    ),

    Exercise(
        id = "u77_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga segala urusan pekerjaan dan studimu di tahun baru berjalan lancar.",
        targetHanzi = "祝 你 新 的 一年 里 工作 学习 一切 顺利",
        targetPinyin = "Zhù nǐ xīn de yìnián li gōngzuò xuéxí yíqiè shùnlì",
        wordChips = listOf("祝:Zhù", "你:nǐ", "新:xīn", "的:de", "一年:yìnián", "里:li", "工作:gōngzuò", "学习:xuéxí", "一切:yíqiè", "顺利:shùnlì"),
        correctAnswer = "祝,你,新,的,一年,里,工作,学习,一切,顺利",
        audioToSpeak = "祝你新的一年里工作学习一切顺利。"
    ),

    Exercise(
        id = "u77_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s4_p2_m10_1", "馒头", "mántou", "roti kukus"),
            MatchPairItem("u77_s4_p2_m10_2", "讨厌", "tǎoyàn", "tidak suka"),
            MatchPairItem("u77_s4_p2_m10_3", "童年", "tóngnián", "masa kecil"),
            MatchPairItem("u77_s4_p2_m10_4", "一切", "yíqiè", "semuanya")
        )
    )
)
