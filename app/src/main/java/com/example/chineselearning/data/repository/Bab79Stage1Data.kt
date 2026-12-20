package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 79: Sains, Eksperimen & Inovasi Teknologi - STAGE 1
// =========================================================================

val bab79Stage1Part1Exercises = listOf(
    Exercise(
        id = "u79_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棒",
        targetPinyin = "bàng",
        targetTranslation = "hebat / luar biasa",
        correctAnswer = "hebat / luar biasa",
        audioToSpeak = "棒",
        pictureOptions = listOf(
            PictureOption("u79_s1_p1_opt1_1", "hebat / luar biasa", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u79_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u79_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u79_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u79_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gagasan eksperimen ilmiah yang diajukan tim kalian luar biasa sekali.",
        targetHanzi = "你们 团队 提出 的 实验 创意 真是 太 棒 了",
        targetPinyin = "Nǐmen tuánduì tíchū de shíyàn chuàngyì zhēnshì tài bàng le",
        wordChips = listOf("你们:Nǐmen", "团队:tuánduì", "提出:tíchū", "的:de", "实验:shíyàn", "创意:chuàngyì", "真是:zhēnshì", "太:tài", "棒:bàng", "了:le"),
        correctAnswer = "你们,团队,提出,的,实验,创意,真是,太,棒,了",
        audioToSpeak = "你们团队提出的实验创意真是太棒了。"
    ),

    Exercise(
        id = "u79_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s1_p1_m3_1", "棒", "bàng", "hebat / luar biasa"),
            MatchPairItem("u79_s1_p1_m3_2", "吃惊", "chījīng", "terkejut"),
            MatchPairItem("u79_s1_p1_m3_3", "实验", "shíyàn", "eksperimen"),
            MatchPairItem("u79_s1_p1_m3_4", "发现", "fāxiàn", "penemuan / menemukan")
        )
    ),

    Exercise(
        id = "u79_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hebat / luar biasa",
        sentenceWithBlank = "棒 (________)",
        targetHanzi = "棒",
        targetPinyin = "bàng",
        correctAnswer = "bang",
        keyboardKeys = listOf("b", "a", "n", "g", "e", "i", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "棒"
    ),

    Exercise(
        id = "u79_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hasil eksperimen yang tak terduga ini membuat semua peneliti terkejut.",
        targetHanzi = "这个 出乎意料 的 实验 结果 让 大家 十分 吃惊",
        targetPinyin = "Zhège chūhūyìliào de shíyàn jiéguǒ ràng dàjiā shífēn chījīng",
        wordChips = listOf("这个:Zhège", "出乎意料:chūhūyìliào", "的:de", "实验:shíyàn", "结果:jiéguǒ", "让:ràng", "大家:dàjiā", "十分:shífēn", "吃惊:chījīng"),
        correctAnswer = "这个,出乎意料,的,实验,结果,让,大家,十分,吃惊",
        illustrationRes = 0,
        audioToSpeak = "这个出乎意料的实验结果让大家十分吃惊。"
    ),

    Exercise(
        id = "u79_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 科技 突破 的 消息 ， 他 既 吃惊 又 高兴 。",
        targetPinyin = "Tīngdào kējì tūpò de xiāoxi , tā jì chījīng yòu gāoxìng .",
        targetTranslation = "Mendengar berita terobosan teknologi baru itu dia terkejut sekaligus gembira.",
        correctAnswer = "Tīngdào kējì tūpò de xiāoxi , tā jì chījīng yòu gāoxìng .\n听到 科技 突破 的 消息 ， 他 既 吃惊 又 高兴 。",
        options = listOf(
            "Tīngdào kējì tūpò de xiāoxi , tā jì chījīng yòu gāoxìng .\n听到 科技 突破 的 消息 ， 他 既 吃惊 又 高兴 。",
            "Láidào hǎibiān dùjià de jiǔdiàn , tā juéde kuānchǎng yòu shūshì .\n来到 海边 度假 的 酒店 ， 她 觉得 宽敞 又 舒适 。",
            "Pǐncháng cāntīng tèsè de tāngmiàn , dàjiā gǎndào xiānměi yòu nuǎnhuo .\n品尝 餐厅 特色 的 汤面 ， 大家 感到 鲜美 又 暖和 。"
        ),
        audioToSpeak = "听到科技突破的消息，他既吃惊又高兴。"
    ),

    Exercise(
        id = "u79_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃惊",
        targetPinyin = "chījīng",
        targetTranslation = "terkejut",
        correctAnswer = "terkejut",
        audioToSpeak = "吃惊",
        pictureOptions = listOf(
            PictureOption("u79_s1_p1_opt7_1", "terkejut", "", R.drawable.art_body_face, true),
            PictureOption("u79_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u79_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u79_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkejut",
        sentenceWithBlank = "吃惊 (________)",
        targetHanzi = "吃惊",
        targetPinyin = "chījīng",
        correctAnswer = "chijing",
        keyboardKeys = listOf("c", "h", "i", "j", "n", "g", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "吃惊"
    ),

    Exercise(
        id = "u79_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desain robot penyelamat buatan mahasiswa itu sungguh luar biasa.",
        targetHanzi = "大学生 发明 的 救援 机器人 设计 得 真 棒",
        targetPinyin = "Dàxuéshēng fāmíng de jiùyuán jīqìrén shèjì de zhēn bàng",
        wordChips = listOf("大学生:Dàxuéshēng", "发明:fāmíng", "的:de", "救援:jiùyuán", "机器人:jīqìrén", "设计:shèjì", "得:de", "真:zhēn", "棒:bàng"),
        correctAnswer = "大学生,发明,的,救援,机器人,设计,得,真,棒",
        audioToSpeak = "大学生发明的救援机器人设计得真棒。"
    ),

    Exercise(
        id = "u79_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s1_p1_m10_1", "棒", "bàng", "hebat / luar biasa"),
            MatchPairItem("u79_s1_p1_m10_2", "吃惊", "chījīng", "terkejut"),
            MatchPairItem("u79_s1_p1_m10_3", "发明", "fāmíng", "menemukan / ciptakan"),
            MatchPairItem("u79_s1_p1_m10_4", "突破", "tūpò", "terobosan")
        )
    )
)

val bab79Stage1Part2Exercises = listOf(
    Exercise(
        id = "u79_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地球",
        targetPinyin = "dìqiú",
        targetTranslation = "bumi",
        correctAnswer = "bumi",
        audioToSpeak = "地球",
        pictureOptions = listOf(
            PictureOption("u79_s1_p2_opt1_1", "bumi", "", R.drawable.art_tour_travel, true),
            PictureOption("u79_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u79_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u79_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u79_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi lingkungan bumi adalah tanggung jawab bersama seluruh umat manusia.",
        targetHanzi = "保护 地球 生态 环境 是 全人类 共同 的 责任",
        targetPinyin = "Bǎohù dìqiú shēngtài huánjìng shì quánrénlèi gòngtóng de zérèn",
        wordChips = listOf("保护:Bǎohù", "地球:dìqiú", "生态:shēngtài", "环境:huánjìng", "是:shì", "全人类:quánrénlèi", "共同:gòngtóng", "的:de", "责任:zérèn"),
        correctAnswer = "保护,地球,生态,环境,是,全人类,共同,的,责任",
        audioToSpeak = "保护地球生态环境是全人类共同的责任。"
    ),

    Exercise(
        id = "u79_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s1_p2_m3_1", "地球", "dìqiú", "bumi"),
            MatchPairItem("u79_s1_p2_m3_2", "反对", "fǎnduì", "menentang"),
            MatchPairItem("u79_s1_p2_m3_3", "太阳", "tàiyáng", "matahari"),
            MatchPairItem("u79_s1_p2_m3_4", "赞成", "zànchéng", "menyetujui")
        )
    ),

    Exercise(
        id = "u79_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bumi",
        sentenceWithBlank = "地球 (________)",
        targetHanzi = "地球",
        targetPinyin = "dìqiú",
        correctAnswer = "diqiu",
        keyboardKeys = listOf("d", "i", "q", "u", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "地球"
    ),

    Exercise(
        id = "u79_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para ilmuwan menentang keras proyek yang dapat merusak keseimbangan alam.",
        targetHanzi = "科学家 们 坚决 反对 破坏 自然 生态 的 行为",
        targetPinyin = "Kēxuéjiā men jiānjué fǎnduì pòhuài zìrán shēngtài de xíngwéi",
        wordChips = listOf("科学家:Kēxuéjiā", "们:men", "坚决:jiānjué", "反对:fǎnduì", "破坏:pòhuài", "自然:zìrán", "生态:shēngtài", "的:de", "行为:xíngwéi"),
        correctAnswer = "科学家,们,坚决,反对,破坏,自然,生态,的,行为",
        illustrationRes = 0,
        audioToSpeak = "科学家们坚决反对破坏自然生态的行为。"
    ),

    Exercise(
        id = "u79_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 清洁 能源 方案 大家 都 赞成 ， 没有 人 反对 。",
        targetPinyin = "Zhèxiàng qīngjié néngyuán fāng'àn dàjiā dōu zànchéng , méiyǒu rén fǎnduì .",
        targetTranslation = "Usulan riset energi bersih ini disetujui semua dan tidak ada yang menentang.",
        correctAnswer = "Zhèxiàng qīngjié néngyuán fāng'àn dàjiā dōu zànchéng , méiyǒu rén fǎnduì .\n这项 清洁 能源 方案 大家 都 赞成 ， 没有 人 反对 。",
        options = listOf(
            "Zhèxiàng qīngjié néngyuán fāng'àn dàjiā dōu zànchéng , méiyǒu rén fǎnduì .\n这项 清洁 能源 方案 大家 都 赞成 ， 没有 人 反对 。",
            "Zhèjiā chuántǒng shūdiàn huánjìng fēicháng ānjìng , shìhé ānxīn yuèdú .\n这家 传统 书店 环境 非常 安静 ， 适合 安心 阅读 。",
            "Míngtiān shàngwǔ huǒchē bādiǎn zhǔnshí fāchē , dàjiā tíqián dàozhàn .\n明天 上午 火车 八点 准时 发车 ， 大家 提前 到站 。"
        ),
        audioToSpeak = "这项清洁能源方案大家都赞成，没有人反对。"
    ),

    Exercise(
        id = "u79_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反对",
        targetPinyin = "fǎnduì",
        targetTranslation = "menentang",
        correctAnswer = "menentang",
        audioToSpeak = "反对",
        pictureOptions = listOf(
            PictureOption("u79_s1_p2_opt7_1", "menentang", "", R.drawable.art_log_question, true),
            PictureOption("u79_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u79_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u79_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u79_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menentang",
        sentenceWithBlank = "反对 (________)",
        targetHanzi = "反对",
        targetPinyin = "fǎnduì",
        correctAnswer = "fandui",
        keyboardKeys = listOf("f", "a", "n", "d", "u", "i", "e", "o", "b", "g", "h", "j"),
        audioToSpeak = "反对"
    ),

    Exercise(
        id = "u79_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bumi mengelilingi matahari satu putaran penuh memerlukan waktu satu tahun.",
        targetHanzi = "地球 围绕 太阳 转 一圈 需要 一年 时间",
        targetPinyin = "Dìqiú wéirào tàiyáng zhuàn yìquān xūyào yìnián shíjiān",
        wordChips = listOf("地球:Dìqiú", "围绕:wéirào", "太阳:tàiyáng", "转:zhuàn", "一圈:yìquān", "需要:xūyào", "一年:yìnián", "时间:shíjiān"),
        correctAnswer = "地球,围绕,太阳,转,一圈,需要,一年,时间",
        audioToSpeak = "地球围绕太阳转一圈需要一年时间。"
    ),

    Exercise(
        id = "u79_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s1_p2_m10_1", "棒", "bàng", "hebat"),
            MatchPairItem("u79_s1_p2_m10_2", "吃惊", "chījīng", "terkejut"),
            MatchPairItem("u79_s1_p2_m10_3", "地球", "dìqiú", "bumi"),
            MatchPairItem("u79_s1_p2_m10_4", "反对", "fǎnduì", "menentang")
        )
    )
)
