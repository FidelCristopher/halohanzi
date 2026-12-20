package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 70: Profesi, Industri & Layanan Publik - STAGE 1
// =========================================================================

val bab70Stage1Part1Exercises = listOf(
    Exercise(
        id = "u70_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厨师",
        targetPinyin = "chúshī",
        targetTranslation = "koki / juru masak",
        correctAnswer = "koki / juru masak",
        audioToSpeak = "厨师",
        pictureOptions = listOf(
            PictureOption("u70_s1_p1_opt1_1", "koki / juru masak", "", R.drawable.art_action_eat, true),
            PictureOption("u70_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u70_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u70_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u70_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koki di restoran ini memasak hidangan yang sangat lezat.",
        targetHanzi = "这家 餐厅 的 厨师 做 的 菜 非常 美味",
        targetPinyin = "Zhèjiā cāntīng de chúshī zuò de cài fēicháng měiwèi",
        wordChips = listOf("这家:Zhèjiā", "餐厅:cāntīng", "的:de", "厨师:chúshī", "做:zuò", "的:de", "菜:cài", "非常:fēicháng", "美味:měiwèi"),
        correctAnswer = "这家,餐厅,的,厨师,做,的,菜,非常,美味",
        audioToSpeak = "这家餐厅的厨师做的菜非常美味。"
    ),

    Exercise(
        id = "u70_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s1_p1_m3_1", "厨师", "chúshī", "koki / juru masak"),
            MatchPairItem("u70_s1_p1_m3_2", "大巴", "dàbā", "bus besar"),
            MatchPairItem("u70_s1_p1_m3_3", "美味", "měiwèi", "lezat"),
            MatchPairItem("u70_s1_p1_m3_4", "景区", "jǐngqū", "kawasan wisata")
        )
    ),

    Exercise(
        id = "u70_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koki / juru masak",
        sentenceWithBlank = "厨师 (________)",
        targetHanzi = "厨师",
        targetPinyin = "chúshī",
        correctAnswer = "chushi",
        keyboardKeys = listOf("c", "h", "u", "s", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "厨师"
    ),

    Exercise(
        id = "u70_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami semua naik bus besar perusahaan menuju lokasi pelatihan.",
        targetHanzi = "我们 一起 坐 公司 大巴 去 培训 基地",
        targetPinyin = "Wǒmen yìqǐ zuò gōngsī dàbā qù péixùn jīdì",
        wordChips = listOf("我们:Wǒmen", "一起:yìqǐ", "坐:zuò", "公司:gōngsī", "大巴:dàbā", "去:qù", "培训:péixùn", "基地:jīdì"),
        correctAnswer = "我们,一起,坐,公司,大巴,去,培训,基地",
        illustrationRes = 0,
        audioToSpeak = "我们一起坐公司大巴去培训基地。"
    ),

    Exercise(
        id = "u70_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这辆 旅游 大巴 早上 八点 准时 发车 。",
        targetPinyin = "Zhèliàng lǚyóu dàbā zǎoshang bādiǎn zhǔnshí fāchē .",
        targetTranslation = "Bus besar wisata ini berangkat tepat pukul delapan pagi.",
        correctAnswer = "Zhèliàng lǚyóu dàbā zǎoshang bādiǎn zhǔnshí fāchē .\n这辆 旅游 大巴 早上 八点 准时 发车 。",
        options = listOf(
            "Zhèliàng lǚyóu dàbā zǎoshang bādiǎn zhǔnshí fāchē .\n这辆 旅游 大巴 早上 八点 准时 发车 。",
            "Zhèjiā shèqū yīyuàn zhōumò quántiān zhàocháng kāimén .\n这家 社区 医院 周末 全天 照常 开门 。",
            "Zhèběn Zhōngwén cídiǎn nèiróng fēngfù fēicháng shíyòng .\n这本 中文 词典 内容 丰富 非常 实用 。"
        ),
        audioToSpeak = "这辆旅游大巴早上八点准时发车。"
    ),

    Exercise(
        id = "u70_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大巴",
        targetPinyin = "dàbā",
        targetTranslation = "bus besar",
        correctAnswer = "bus besar",
        audioToSpeak = "大巴",
        pictureOptions = listOf(
            PictureOption("u70_s1_p1_opt7_1", "bus besar", "", R.drawable.art_trans_car, true),
            PictureOption("u70_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u70_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u70_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u70_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bus besar",
        sentenceWithBlank = "大巴 (________)",
        targetHanzi = "大巴",
        targetPinyin = "dàbā",
        correctAnswer = "daba",
        keyboardKeys = listOf("d", "a", "b", "e", "i", "o", "u", "g", "h", "j", "l", "m"),
        audioToSpeak = "大巴"
    ),

    Exercise(
        id = "u70_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koki senior itu sudah bekerja di hotel berbintang dua puluh tahun.",
        targetHanzi = "那位 老 厨师 在 酒店 工作 了 二十年",
        targetPinyin = "Nàwèi lǎo chúshī zài jiǔdiàn gōngzuò le èrshínián",
        wordChips = listOf("那位:Nàwèi", "老:lǎo", "厨师:chúshī", "在:zài", "酒店:jiǔdiàn", "工作:gōngzuò", "了:le", "二十年:èrshínián"),
        correctAnswer = "那位,老,厨师,在,酒店,工作,了,二十年",
        audioToSpeak = "那位老厨师在酒店工作了二十年。"
    ),

    Exercise(
        id = "u70_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s1_p1_m10_1", "厨师", "chúshī", "koki / juru masak"),
            MatchPairItem("u70_s1_p1_m10_2", "大巴", "dàbā", "bus besar"),
            MatchPairItem("u70_s1_p1_m10_3", "准时", "zhǔnshí", "tepat waktu"),
            MatchPairItem("u70_s1_p1_m10_4", "酒店", "jiǔdiàn", "hotel")
        )
    )
)

val bab70Stage1Part2Exercises = listOf(
    Exercise(
        id = "u70_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感人",
        targetPinyin = "gǎnrén",
        targetTranslation = "menyentuh hati",
        correctAnswer = "menyentuh hati",
        audioToSpeak = "感人",
        pictureOptions = listOf(
            PictureOption("u70_s1_p2_opt1_1", "menyentuh hati", "", R.drawable.art_rel_care, true),
            PictureOption("u70_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u70_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u70_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u70_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kisah pengabdian guru desa itu sungguh sangat menyentuh hati.",
        targetHanzi = "那位 乡村 老师 的 故事 十分 感人",
        targetPinyin = "Nàwèi xiāngcūn lǎoshī de gùshi shífēn gǎnrén",
        wordChips = listOf("那位:Nàwèi", "乡村:xiāngcūn", "老师:lǎoshī", "的:de", "故事:gùshi", "十分:shífēn", "感人:gǎnrén"),
        correctAnswer = "那位,乡村,老师,的,故事,十分,感人",
        audioToSpeak = "那位乡村老师的故事十分感人。"
    ),

    Exercise(
        id = "u70_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s1_p2_m3_1", "感人", "gǎnrén", "menyentuh hati"),
            MatchPairItem("u70_s1_p2_m3_2", "歌手", "gēshǒu", "penyanyi"),
            MatchPairItem("u70_s1_p2_m3_3", "歌声", "gēshēng", "suara nyanyian"),
            MatchPairItem("u70_s1_p2_m3_4", "观众", "guānzhòng", "penonton")
        )
    ),

    Exercise(
        id = "u70_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyentuh hati",
        sentenceWithBlank = "感人 (________)",
        targetHanzi = "感人",
        targetPinyin = "gǎnrén",
        correctAnswer = "ganren",
        keyboardKeys = listOf("g", "a", "n", "r", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "感人"
    ),

    Exercise(
        id = "u70_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyanyi muda ini membawakan lagu baru di atas panggung dengan merdu.",
        targetHanzi = "这位 年轻 歌手 在 舞台 上 演唱 新歌",
        targetPinyin = "Zhèwèi niánqīng gēshǒu zài wǔtái shang yǎnchàng xīngē",
        wordChips = listOf("这位:Zhèwèi", "年轻:niánqīng", "歌手:gēshǒu", "在:zài", "舞台:wǔtái", "上:shang", "演唱:yǎnchàng", "新歌:xīngē"),
        correctAnswer = "这位,年轻,歌手,在,舞台,上,演唱,新歌",
        illustrationRes = 0,
        audioToSpeak = "这位年轻歌手在舞台上演唱新歌。"
    ),

    Exercise(
        id = "u70_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 著名 歌手 的 歌声 动听 又 感人 。",
        targetPinyin = "Zhèwèi zhùmíng gēshǒu de gēshēng dòngtīng yòu gǎnrén .",
        targetTranslation = "Suara penyanyi terkenal itu merdu sekali dan menyentuh penonton.",
        correctAnswer = "Zhèwèi zhùmíng gēshǒu de gēshēng dòngtīng yòu gǎnrén .\n这位 著名 歌手 的 歌声 动听 又 感人 。",
        options = listOf(
            "Zhèwèi zhùmíng gēshǒu de gēshēng dòngtīng yòu gǎnrén .\n这位 著名 歌手 的 歌声 动听 又 感人 。",
            "Zhèzuò xiàndài jīchǎng de huánjìng kuānchǎng yòu míngliàng .\n这座 现代 机场 的 环境 宽敞 又 明亮 。",
            "Zhètái quánxīn diànnǎo de xìngnéng wěndìng yòu kuàijié .\n这台 全新 电脑 的 性能 稳定 又 快捷 。"
        ),
        audioToSpeak = "这位著名歌手的歌声动听又感人。"
    ),

    Exercise(
        id = "u70_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌手",
        targetPinyin = "gēshǒu",
        targetTranslation = "penyanyi",
        correctAnswer = "penyanyi",
        audioToSpeak = "歌手",
        pictureOptions = listOf(
            PictureOption("u70_s1_p2_opt7_1", "penyanyi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u70_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u70_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u70_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u70_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyanyi",
        sentenceWithBlank = "歌手 (________)",
        targetHanzi = "歌手",
        targetPinyin = "gēshǒu",
        correctAnswer = "geshou",
        keyboardKeys = listOf("g", "e", "s", "h", "o", "u", "a", "i", "b", "d", "j", "l"),
        audioToSpeak = "歌手"
    ),

    Exercise(
        id = "u70_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film dokumenter tentang para relawan ini sungguh menyentuh.",
        targetHanzi = "这部 关于 志愿者 的 纪录片 非常 感人",
        targetPinyin = "Zhèbù guānyú zhìyuànzhě de jìlùpiàn fēicháng gǎnrén",
        wordChips = listOf("这部:Zhèbù", "关于:guānyú", "志愿者:zhìyuànzhě", "的:de", "纪录片:jìlùpiàn", "非常:fēicháng", "感人:gǎnrén"),
        correctAnswer = "这部,关于,志愿者,的,纪录片,非常,感人",
        audioToSpeak = "这部关于志愿者的纪录片非常感人。"
    ),

    Exercise(
        id = "u70_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s1_p2_m10_1", "厨师", "chúshī", "koki"),
            MatchPairItem("u70_s1_p2_m10_2", "大巴", "dàbā", "bus besar"),
            MatchPairItem("u70_s1_p2_m10_3", "感人", "gǎnrén", "menyentuh hati"),
            MatchPairItem("u70_s1_p2_m10_4", "歌手", "gēshǒu", "penyanyi")
        )
    )
)
