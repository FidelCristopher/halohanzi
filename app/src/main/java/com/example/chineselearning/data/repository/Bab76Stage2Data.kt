package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 76: Internet, Aplikasi & Komunikasi Digital - STAGE 2
// =========================================================================

val bab76Stage2Part1Exercises = listOf(
    Exercise(
        id = "u76_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连",
        targetPinyin = "lián",
        targetTranslation = "bahkan / menghubungkan",
        correctAnswer = "bahkan / menghubungkan",
        audioToSpeak = "连",
        pictureOptions = listOf(
            PictureOption("u76_s2_p1_opt1_1", "bahkan / menghubungkan", "", R.drawable.art_two_friends, true),
            PictureOption("u76_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u76_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u76_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u76_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aplikasi ini sangat mudah digunakan bahkan kakek pun cepat paham.",
        targetHanzi = "这个 软件 很 好用 连 爷爷 都 很快 学会 了",
        targetPinyin = "Zhège ruǎnjiàn hěn hǎoyòng lián yéye dōu hěnkuài xuéhuì le",
        wordChips = listOf("这个:Zhège", "软件:ruǎnjiàn", "很:hěn", "好用:hǎoyòng", "连:lián", "爷爷:yéye", "都:dōu", "很快:hěnkuài", "学会:xuéhuì", "了:le"),
        correctAnswer = "这个,软件,很,好用,连,爷爷,都,很快,学会,了",
        audioToSpeak = "这个软件很好用，连爷爷都很快学会了。"
    ),

    Exercise(
        id = "u76_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s2_p1_m3_1", "连", "lián", "bahkan / menghubungkan"),
            MatchPairItem("u76_s2_p1_m3_2", "密码", "mìmǎ", "kata sandi / password"),
            MatchPairItem("u76_s2_p1_m3_3", "账号", "zhànghào", "akun"),
            MatchPairItem("u76_s2_p1_m3_4", "安全", "ānquán", "keamanan")
        )
    ),

    Exercise(
        id = "u76_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahkan / menghubungkan",
        sentenceWithBlank = "连 (________)",
        targetHanzi = "连",
        targetPinyin = "lián",
        correctAnswer = "lian",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "连"
    ),

    Exercise(
        id = "u76_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi keamanan akun jangan pernah memberitahukan kata sandi kepada orang lain.",
        targetHanzi = "为了 账号 安全 千万 不要 告诉 别人 密码",
        targetPinyin = "Wèile zhànghào ānquán qiānwàn búyào gàosu biérén mìmǎ",
        wordChips = listOf("为了:Wèile", "账号:zhànghào", "安全:ānquán", "千万:qiānwàn", "不要:búyào", "告诉:gàosu", "别人:biérén", "密码:mìmǎ"),
        correctAnswer = "为了,账号,安全,千万,不要,告诉,别人,密码",
        illustrationRes = 0,
        audioToSpeak = "为了账号安全，千万不要告诉别人密码。"
    ),

    Exercise(
        id = "u76_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 输入 您 的 账号 密码 再 点击 登录 。",
        targetPinyin = "Qǐng shūrù nín de zhànghào mìmǎ zài diǎnjī dēnglù .",
        targetTranslation = "Harap masukkan kata sandi akun Anda lalu klik tombol masuk.",
        correctAnswer = "Qǐng shūrù nín de zhànghào mìmǎ zài diǎnjī dēnglù .\n请 输入 您 的 账号 密码 再 点击 登录 。",
        options = listOf(
            "Qǐng shūrù nín de zhànghào mìmǎ zài diǎnjī dēnglù .\n请 输入 您 的 账号 密码 再 点击 登录 。",
            "Qǐng shōushi hǎo nín de suíshēn xíngli zhǔnbèi xiàchē .\n请 收拾 好 您 的 随身 行李 准备 下车 。",
            "Qǐng dǎkāi kètīng chuānghu ràng shìnèi bǎochí tōngfēng .\n请 打开 客厅 窗户 让 室内 保持 通风 。"
        ),
        audioToSpeak = "请输入您的账号密码再点击登录。"
    ),

    Exercise(
        id = "u76_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密码",
        targetPinyin = "mìmǎ",
        targetTranslation = "kata sandi",
        correctAnswer = "kata sandi",
        audioToSpeak = "密码",
        pictureOptions = listOf(
            PictureOption("u76_s2_p1_opt7_1", "kata sandi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u76_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u76_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u76_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u76_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata sandi / password",
        sentenceWithBlank = "密码 (________)",
        targetHanzi = "密码",
        targetPinyin = "mìmǎ",
        correctAnswer = "mima",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "密码"
    ),

    Exercise(
        id = "u76_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah menghubungkan komputer ke jaringan nirkabel kantor.",
        targetHanzi = "我 已经 把 电脑 连 上 公司 网络 了",
        targetPinyin = "Wǒ yǐjīng bǎ diànnǎo lián shàng gōngsī wǎngluò le",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "把:bǎ", "电脑:diànnǎo", "连:lián", "上:shàng", "公司:gōngsī", "网络:wǎngluò", "了:le"),
        correctAnswer = "我,已经,把,电脑,连,上,公司,网络,了",
        audioToSpeak = "我已经把电脑连上公司网络了。"
    ),

    Exercise(
        id = "u76_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s2_p1_m10_1", "连", "lián", "bahkan / menghubungkan"),
            MatchPairItem("u76_s2_p1_m10_2", "密码", "mìmǎ", "kata sandi"),
            MatchPairItem("u76_s2_p1_m10_3", "输入", "shūrù", "memasukkan / mengetik"),
            MatchPairItem("u76_s2_p1_m10_4", "登录", "dēnglù", "masuk / login")
        )
    )
)

val bab76Stage2Part2Exercises = listOf(
    Exercise(
        id = "u76_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视频",
        targetPinyin = "shìpín",
        targetTranslation = "video / klip video",
        correctAnswer = "video / klip video",
        audioToSpeak = "视频",
        pictureOptions = listOf(
            PictureOption("u76_s2_p2_opt1_1", "video / klip video", "", R.drawable.art_digi_camera, true),
            PictureOption("u76_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u76_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u76_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u76_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Video pembelajaran bahasa Mandarin ini penjelasannya jelas dan menarik.",
        targetHanzi = "这段 汉语 教学 视频 讲解 得 清楚 又 有趣",
        targetPinyin = "Zhèduàn Hànyǔ jiàoxué shìpín jiǎngjiě de qīngchu yòu yǒuqù",
        wordChips = listOf("这段:Zhèduàn", "汉语:Hànyǔ", "教学:jiàoxué", "视频:shìpín", "讲解:jiǎngjiě", "得:de", "清楚:qīngchu", "又:yòu", "有趣:yǒuqù"),
        correctAnswer = "这段,汉语,教学,视频,讲解,得,清楚,又,有趣",
        audioToSpeak = "这段汉语教学视频讲解得清楚又有趣。"
    ),

    Exercise(
        id = "u76_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s2_p2_m3_1", "视频", "shìpín", "video / klip video"),
            MatchPairItem("u76_s2_p2_m3_2", "数字", "shùzì", "angka / digital"),
            MatchPairItem("u76_s2_p2_m3_3", "通话", "tōnghuà", "panggilan"),
            MatchPairItem("u76_s2_p2_m3_4", "时代", "shídài", "zaman / era")
        )
    ),

    Exercise(
        id = "u76_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "video / klip video",
        sentenceWithBlank = "视频 (________)",
        targetHanzi = "视频",
        targetPinyin = "shìpín",
        correctAnswer = "shipin",
        keyboardKeys = listOf("s", "h", "i", "p", "n", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "视频"
    ),

    Exercise(
        id = "u76_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di era digital, teknologi komputer hadir di setiap bidang kehidupan.",
        targetHanzi = "在 数字 时代 电脑 技术 深入 生活 各个 领域",
        targetPinyin = "Zài shùzì shídài diànnǎo jìshù shēnrù shēnghuó gègè lǐngyù",
        wordChips = listOf("在:Zài", "数字:shùzì", "时代:shídài", "电脑:diànnǎo", "技术:jìshù", "深入:shēnrù", "生活:shēnghuó", "各个:gègè", "领域:lǐngyù"),
        correctAnswer = "在,数字,时代,电脑,技术,深入,生活,各个,领域",
        illustrationRes = 0,
        audioToSpeak = "在数字时代，电脑技术深入生活各个领域。"
    ),

    Exercise(
        id = "u76_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每到 周末 我 都 会 跟 父母 视频 通话 。",
        targetPinyin = "Měidào zhōumò wǒ dōu huì gēn fùmǔ shìpín tōnghuà .",
        targetTranslation = "Setiap akhir pekan saya melakukan panggilan video dengan orang tua.",
        correctAnswer = "Měidào zhōumò wǒ dōu huì gēn fùmǔ shìpín tōnghuà .\n每到 周末 我 都 会 跟 父母 视频 通话 。",
        options = listOf(
            "Měidào zhōumò wǒ dōu huì gēn fùmǔ shìpín tōnghuà .\n每到 周末 我 都 会 跟 父母 视频 通话 。",
            "Měidào xiàtiān wǒ dōu huì qù hǎibiān yóuyǒng fàngsōng .\n每到 夏天 我 都 会 去 海边 游泳 放松 。",
            "Měidào zǎochen wǒ dōu huì hēbēi niúnǎi chī miànbāo .\n每到 早晨 我 都 会 喝杯 牛奶 吃 面包 。"
        ),
        audioToSpeak = "每到周末我都会跟父母视频通话。"
    ),

    Exercise(
        id = "u76_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数字",
        targetPinyin = "shùzì",
        targetTranslation = "angka / digital",
        correctAnswer = "angka / digital",
        audioToSpeak = "数字",
        pictureOptions = listOf(
            PictureOption("u76_s2_p2_opt7_1", "angka / digital", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u76_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u76_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u76_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u76_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angka / digital",
        sentenceWithBlank = "数字 (________)",
        targetHanzi = "数字",
        targetPinyin = "shùzì",
        correctAnswer = "shuzi",
        keyboardKeys = listOf("s", "h", "u", "z", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "数字"
    ),

    Exercise(
        id = "u76_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kata sandi yang kuat sebaiknya menggabungkan huruf dan angka.",
        targetHanzi = "安全 的 密码 最好 由 字母 和 数字 组成",
        targetPinyin = "Ānquán de mìmǎ zuìhǎo yóu zìmǔ hé shùzì zǔchéng",
        wordChips = listOf("安全:Ānquán", "的:de", "密码:mìmǎ", "最好:zuìhǎo", "由:yóu", "字母:zìmǔ", "和:hé", "数字:shùzì", "组成:zǔchéng"),
        correctAnswer = "安全,的,密码,最好,由,字母,和,数字,组成",
        audioToSpeak = "安全的密码最好由字母和数字组成。"
    ),

    Exercise(
        id = "u76_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s2_p2_m10_1", "连", "lián", "bahkan / hubungkan"),
            MatchPairItem("u76_s2_p2_m10_2", "密码", "mìmǎ", "kata sandi"),
            MatchPairItem("u76_s2_p2_m10_3", "视频", "shìpín", "video"),
            MatchPairItem("u76_s2_p2_m10_4", "数字", "shùzì", "angka / digital")
        )
    )
)
