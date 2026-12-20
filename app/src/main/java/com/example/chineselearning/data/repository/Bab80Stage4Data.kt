package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 80: Energi, Mesin & Infrastruktur Modern - STAGE 4
// =========================================================================

val bab80Stage4Part1Exercises = listOf(
    Exercise(
        id = "u80_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气",
        targetPinyin = "qì",
        targetTranslation = "udara / gas / napas",
        correctAnswer = "udara / gas / napas",
        audioToSpeak = "气",
        pictureOptions = listOf(
            PictureOption("u80_s4_p1_opt1_1", "udara / gas / napas", "", R.drawable.art_weather_cold, true),
            PictureOption("u80_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u80_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u80_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u80_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ban sepeda kurang angin, mari kita pompa dulu di bengkel depan.",
        targetHanzi = "自行车 轮胎 没 气 了 我们 去 前面 打气",
        targetPinyin = "Zìxíngchē lúntāi méi qì le wǒmen qù qiánmiàn dǎqì",
        wordChips = listOf("自行车:Zìxíngchē", "轮胎:lúntāi", "没:méi", "气:qì", "了:le", "我们:wǒmen", "去:qù", "前面:qiánmiàn", "打气:dǎqì"),
        correctAnswer = "自行车,轮胎,没,气,了,我们,去,前面,打气",
        audioToSpeak = "自行车轮胎没气了，我们去前面打气。"
    ),

    Exercise(
        id = "u80_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s4_p1_m3_1", "气", "qì", "udara / gas / napas"),
            MatchPairItem("u80_s4_p1_m3_2", "桥", "qiáo", "jembatan"),
            MatchPairItem("u80_s4_p1_m3_3", "轮胎", "lúntāi", "ban kendaraan"),
            MatchPairItem("u80_s4_p1_m3_4", "连接", "liánjiē", "menghubungkan")
        )
    ),

    Exercise(
        id = "u80_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "udara / gas / napas",
        sentenceWithBlank = "气 (________)",
        targetHanzi = "气",
        targetPinyin = "qì",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "气"
    ),

    Exercise(
        id = "u80_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jembatan modern ini menghubungkan kedua sisi sungai dengan sangat kokoh.",
        targetHanzi = "这座 现代 大 桥 牢固 地 连接 了 河岸 两边",
        targetPinyin = "Zhèzuò xiàndài dà qiáo láogù de liánjiē le hé'àn liǎngbiān",
        wordChips = listOf("这座:Zhèzuò", "现代:xiàndài", "大:dà", "桥:qiáo", "牢固:láogù", "地:de", "连接:liánjiē", "了:le", "河岸:hé'àn", "两边:liǎngbiān"),
        correctAnswer = "这座,现代,大,桥,牢固,地,连接,了,河岸,两边",
        illustrationRes = 0,
        audioToSpeak = "这座现代大桥牢固地连接了河岸两边。"
    ),

    Exercise(
        id = "u80_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "站在 这座 古石 桥 上 可以 欣赏 美丽 江景 。",
        targetPinyin = "Zhànzài zhèzuò gǔshí qiáo shang kěyǐ xīnshǎng měilì jiāngjǐng .",
        targetTranslation = "Di atas jembatan batu kuno ini kita bisa menikmati pemandangan sungai.",
        correctAnswer = "Zhànzài zhèzuò gǔshí qiáo shang kěyǐ xīnshǎng měilì jiāngjǐng .\n站在 这座 古石 桥 上 可以 欣赏 美丽 江景 。",
        options = listOf(
            "Zhànzài zhèzuò gǔshí qiáo shang kěyǐ xīnshǎng měilì jiāngjǐng .\n站在 这座 古石 桥 上 可以 欣赏 美丽 江景 。",
            "Zuòzài nàjiān kāfēi diàn li kěyǐ tīngzhe qīngróu yīnyuè .\n坐在 那间 咖啡 店 里 可以 听着 轻柔 音乐 。",
            "Zǒuzài zhètiáo shāngyè jiē shang kěyǐ tiāoxuǎn gèzhǒng tèchǎn .\n走在 这条 商业 街 上 可以 挑选 各种 特产 。"
        ),
        audioToSpeak = "站在这座古石桥上可以欣赏美丽江景。"
    ),

    Exercise(
        id = "u80_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桥",
        targetPinyin = "qiáo",
        targetTranslation = "jembatan",
        correctAnswer = "jembatan",
        audioToSpeak = "桥",
        pictureOptions = listOf(
            PictureOption("u80_s4_p1_opt7_1", "jembatan", "", R.drawable.art_tour_travel, true),
            PictureOption("u80_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u80_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u80_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u80_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jembatan",
        sentenceWithBlank = "桥 (________)",
        targetHanzi = "桥",
        targetPinyin = "qiáo",
        correctAnswer = "qiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "桥"
    ),

    Exercise(
        id = "u80_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah selesai menaiki tangga tinggi dia berhenti sejenak mengatur napas.",
        targetHanzi = "爬上 楼梯 后 他 停下来 歇 了 一口 气",
        targetPinyin = "Páshàng lóutī hòu tā tíngxiàlái xiē le yìkǒu qì",
        wordChips = listOf("爬上:Páshàng", "楼梯:lóutī", "后:hòu", "他:tā", "停下来:tíngxiàlái", "歇:xiē", "了:le", "一口:yìkǒu", "气:qì"),
        correctAnswer = "爬上,楼梯,后,他,停下来,歇,了,一口,气",
        audioToSpeak = "爬上楼梯后他停下来歇了一口气。"
    ),

    Exercise(
        id = "u80_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s4_p1_m10_1", "气", "qì", "udara / gas / napas"),
            MatchPairItem("u80_s4_p1_m10_2", "桥", "qiáo", "jembatan"),
            MatchPairItem("u80_s4_p1_m10_3", "牢固", "láogù", "kokoh / kuat"),
            MatchPairItem("u80_s4_p1_m10_4", "江景", "jiāngjǐng", "pemandangan sungai")
        )
    )
)

val bab80Stage4Part2Exercises = listOf(
    Exercise(
        id = "u80_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受不了",
        targetPinyin = "shòubuliǎo",
        targetTranslation = "tak tahan",
        correctAnswer = "tak tahan",
        audioToSpeak = "受不了",
        pictureOptions = listOf(
            PictureOption("u80_s4_p2_opt1_1", "tak tahan", "", R.drawable.art_weather_hot, true),
            PictureOption("u80_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u80_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u80_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u80_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suara bising konstruksi di luar membuat orang tidak tahan bekerja tenang.",
        targetHanzi = "外面 噪音 太大 实在 让 人 有点 受不了",
        targetPinyin = "Wàimiàn zàoyīn tàidà shízài ràng rén yǒudiǎn shòubuliǎo",
        wordChips = listOf("外面:Wàimiàn", "噪音:zàoyīn", "太大:tàidà", "实在:shízài", "让:ràng", "人:rén", "有点:yǒudiǎn", "受不了:shòubuliǎo"),
        correctAnswer = "外面,噪音,太大,实在,让,人,有点,受不了",
        audioToSpeak = "外面噪音太大，实在让人有点受不了。"
    ),

    Exercise(
        id = "u80_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s4_p2_m3_1", "受不了", "shòubuliǎo", "tak tahan"),
            MatchPairItem("u80_s4_p2_m3_2", "污染", "wūrǎn", "polusi / mencemari"),
            MatchPairItem("u80_s4_p2_m3_3", "噪音", "zàoyīn", "kebisingan"),
            MatchPairItem("u80_s4_p2_m3_4", "治理", "zhìlǐ", "menanggulangi")
        )
    ),

    Exercise(
        id = "u80_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak tahan",
        sentenceWithBlank = "受不了 (________)",
        targetHanzi = "受不了",
        targetPinyin = "shòubuliǎo",
        correctAnswer = "shoubuliao",
        keyboardKeys = listOf("s", "h", "o", "u", "b", "l", "i", "a", "e", "d", "g", "j"),
        audioToSpeak = "受不了"
    ),

    Exercise(
        id = "u80_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pabrik baru ini dilengkapi teknologi canggih untuk mencegah polusi lingkungan.",
        targetHanzi = "新 工厂 安装 环保 设备 防止 环境 污染",
        targetPinyin = "Xīn gōngchǎng ānzhuāng huánbǎo shèbèi fángzhǐ huánjìng wūrǎn",
        wordChips = listOf("新:Xīn", "工厂:gōngchǎng", "安装:ānzhuāng", "环保:huánbǎo", "设备:shèbèi", "防止:fángzhǐ", "环境:huánjìng", "污染:wūrǎn"),
        correctAnswer = "新,工厂,安装,环保,设备,防止,环境,污染",
        illustrationRes = 0,
        audioToSpeak = "新工厂安装环保设备，防止环境污染。"
    ),

    Exercise(
        id = "u80_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "减少 使用 塑料袋 能 有效 避免 海洋 污染 。",
        targetPinyin = "Jiǎnshǎo shǐyòng sùliàodài néng yǒuxiào bìmiǎn hǎiyáng wūrǎn .",
        targetTranslation = "Mengurangi penggunaan plastik sekali pakai membantu mencegah polusi laut.",
        correctAnswer = "Jiǎnshǎo shǐyòng sùliàodài néng yǒuxiào bìmiǎn hǎiyáng wūrǎn .\n减少 使用 塑料袋 能 有效 避免 海洋 污染 。",
        options = listOf(
            "Jiǎnshǎo shǐyòng sùliàodài néng yǒuxiào bìmiǎn hǎiyáng wūrǎn .\n减少 使用 塑料袋 能 有效 避免 海洋 污染 。",
            "Jiānchí měitiān zǎochen pǎobù néng míngxiǎn zēngqiáng shēntǐ sùzhì .\n坚持 每天 早晨 跑步 能 明显 增强 身体 素质 。",
            "Tíqián yùdìng jiǔdiàn fángjiān néng xiǎngshòu gèng dī yōuhuì jiàgé .\n提前 预订 酒店 房间 能 享受 更 低 优惠 价格 。"
        ),
        audioToSpeak = "减少使用塑料袋能有效避免海洋污染。"
    ),

    Exercise(
        id = "u80_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "污染",
        targetPinyin = "wūrǎn",
        targetTranslation = "polusi / mencemari",
        correctAnswer = "polusi / mencemari",
        audioToSpeak = "污染",
        pictureOptions = listOf(
            PictureOption("u80_s4_p2_opt7_1", "polusi / mencemari", "", R.drawable.art_weather_rain, true),
            PictureOption("u80_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u80_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u80_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u80_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "polusi / mencemari",
        sentenceWithBlank = "污染 (________)",
        targetHanzi = "污染",
        targetPinyin = "wūrǎn",
        correctAnswer = "wuran",
        keyboardKeys = listOf("w", "u", "r", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "污染"
    ),

    Exercise(
        id = "u80_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca siang hari terlalu panas, rasanya hampir tidak tahan keluar rumah.",
        targetHanzi = "今天 中午 天气 太 热 我 简直 受不了 了",
        targetPinyin = "Jīntiān zhōngwǔ tiānqì tài rè wǒ jiǎnzhí shòubuliǎo le",
        wordChips = listOf("今天:Jīntiān", "中午:zhōngwǔ", "天气:tiānqì", "太:tài", "热:rè", "我:wǒ", "简直:jiǎnzhí", "受不了:shòubuliǎo", "了:le"),
        correctAnswer = "今天,中午,天气,太,热,我,简直,受不了,了",
        audioToSpeak = "今天中午天气太热，我简直受不了了。"
    ),

    Exercise(
        id = "u80_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s4_p2_m10_1", "气", "qì", "udara / gas"),
            MatchPairItem("u80_s4_p2_m10_2", "桥", "qiáo", "jembatan"),
            MatchPairItem("u80_s4_p2_m10_3", "受不了", "shòubuliǎo", "tak tahan"),
            MatchPairItem("u80_s4_p2_m10_4", "污染", "wūrǎn", "polusi / mencemari")
        )
    )
)
