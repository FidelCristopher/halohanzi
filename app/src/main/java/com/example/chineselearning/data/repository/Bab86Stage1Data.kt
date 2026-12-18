package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage1Part1Exercises = listOf(
    Exercise(
        id = "u86_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼻子",
        targetPinyin = "bízi",
        targetTranslation = "hidung",
        correctAnswer = "hidung",
        audioToSpeak = "鼻子",
        pictureOptions = listOf(
            PictureOption("u86_s1_p1_opt1_1", "hidung", "", R.drawable.art_body_nose, true),
            PictureOption("u86_s1_p1_opt1_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u86_s1_p1_opt1_3", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u86_s1_p1_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u86_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini saya masuk angin sehingga hidung terasa sangat tersumbat.",
        targetHanzi = "今天 我 感冒 了 ， 鼻子 非常 不 舒服 。",
        targetPinyin = "Jīntiān wǒ gǎnmào le , bízi fēicháng bù shūfu .",
        wordChips = listOf("今天:Jīntiān", "我:wǒ", "感冒:gǎnmào", "了:le", "，:,", "鼻子:bízi", "非常:fēicháng", "不:bù", "舒服:shūfu", "。:."),
        correctAnswer = "今天,我,感冒,了,，,鼻子,非常,不,舒服,。",
        audioToSpeak = "今天我感冒了，鼻子非常不舒服。"
    ),

    Exercise(
        id = "u86_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s1_p1_m3_1", "鼻子", "bízi", "hidung"),
            MatchPairItem("u86_s1_p1_m3_2", "打针", "dǎzhēn", "disuntik / suntikan"),
            MatchPairItem("u86_s1_p1_m3_3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u86_s1_p1_m3_4", "预防", "yùfáng", "mencegah")
        )
    ),

    Exercise(
        id = "u86_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hidung",
        sentenceWithBlank = "鼻子 (________)",
        targetHanzi = "鼻子",
        targetPinyin = "bízi",
        correctAnswer = "bizi",
        keyboardKeys = listOf("b", "i", "z", "a", "e", "o", "u", "n", "g", "c", "d", "h"),
        audioToSpeak = "鼻子"
    ),

    Exercise(
        id = "u86_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter bilang tidak perlu disuntik, cukup minum obat tepat waktu dan banyak istirahat.",
        targetHanzi = "医生 说 不用 打针 ， 按时 吃药 多 休息 就 行 。",
        targetPinyin = "Yīshēng shuō búyòng dǎzhēn , ànshí chīyào duō xiūxi jiù xíng .",
        wordChips = listOf("医生:Yīshēng", "说:shuō", "不用:búyòng", "打针:dǎzhēn", "，:,", "按时:ànshí", "吃药:chīyào", "多:duō", "休息:xiūxi", "就:jiù", "行:xíng", "。:."),
        correctAnswer = "医生,说,不用,打针,，,按时,吃药,多,休息,就,行,。",
        illustrationRes = 0,
        audioToSpeak = "医生说不用打针，按时吃药多休息就行。"
    ),

    Exercise(
        id = "u86_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 预防 流感 ， 很多 人 每年 去 医院 打针 。",
        targetPinyin = "Wèile yùfáng liúgǎn , hěnduō rén měinián qù yīyuàn dǎzhēn .",
        targetTranslation = "Untuk mencegah flu, banyak orang pergi ke rumah sakit disuntik vaksin setiap tahun.",
        correctAnswer = "Wèile yùfáng liúgǎn , hěnduō rén měinián qù yīyuàn dǎzhēn .\n为了 预防 流感 ， 很多 人 每年 去 医院 打针 。",
        options = listOf(
            "Wèile yùfáng liúgǎn , hěnduō rén měinián qù yīyuàn dǎzhēn .\n为了 预防 流感 ， 很多 人 每年 去 医院 打针 。",
            "Jīntiān wǎnshang wǒmen quánjiā zài jiā chī jiǎozi .\n今天 晚上 我们 全家 在 家 吃 饺子 。",
            "Tā měitiān zǎoshang dōu qù gōngyuán liànxí pǎobù .\n他 每天 早上 都 去 公园 练习 跑步 。"
        ),
        audioToSpeak = "为了预防流感，很多人每年去医院打针。"
    ),

    Exercise(
        id = "u86_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打针",
        targetPinyin = "dǎzhēn",
        targetTranslation = "disuntik / vaksin",
        correctAnswer = "disuntik / vaksin",
        audioToSpeak = "打针",
        pictureOptions = listOf(
            PictureOption("u86_s1_p1_opt7_1", "disuntik / vaksin", "", R.drawable.art_person_dokter, true),
            PictureOption("u86_s1_p1_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u86_s1_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u86_s1_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u86_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disuntik / suntikan",
        sentenceWithBlank = "打针 (________)",
        targetHanzi = "打针",
        targetPinyin = "dǎzhēn",
        correctAnswer = "dazhen",
        keyboardKeys = listOf("d", "a", "z", "h", "e", "n", "i", "o", "u", "g", "b", "c"),
        audioToSpeak = "打针"
    ),

    Exercise(
        id = "u86_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik sangat berani dan sama sekali tidak takut disuntik.",
        targetHanzi = "弟弟 非常 勇敢 ， 一点儿 也 不 怕 打针 。",
        targetPinyin = "Dìdi fēicháng yǒnggǎn , yìdiǎnr yě bú pà dǎzhēn .",
        wordChips = listOf("弟弟:Dìdi", "非常:fēicháng", "勇敢:yǒnggǎn", "，:,", "一点儿:yìdiǎnr", "也:yě", "不:bú", "怕:pà", "打针:dǎzhēn", "。:."),
        correctAnswer = "弟弟,非常,勇敢,，,一点儿,也,不,怕,打针,。",
        audioToSpeak = "弟弟非常勇敢，一点儿也不怕打针。"
    ),

    Exercise(
        id = "u86_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s1_p1_m10_1", "鼻子", "bízi", "hidung"),
            MatchPairItem("u86_s1_p1_m10_2", "打针", "dǎzhēn", "suntik medis"),
            MatchPairItem("u86_s1_p1_m10_3", "流感", "liúgǎn", "flu musiman"),
            MatchPairItem("u86_s1_p1_m10_4", "吃药", "chīyào", "minum obat")
        )
    )
)

val bab86Stage1Part2Exercises = listOf(
    Exercise(
        id = "u86_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肚子",
        targetPinyin = "dùzi",
        targetTranslation = "perut",
        correctAnswer = "perut",
        audioToSpeak = "肚子",
        pictureOptions = listOf(
            PictureOption("u86_s1_p2_opt1_1", "perut", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u86_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u86_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u86_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sakit perutnya sangat parah, sebaiknya segera pergi ke rumah sakit diperiksa.",
        targetHanzi = "我 肚子 疼 得 很 厉害 ， 最好 去 医院 检查 。",
        targetPinyin = "Wǒ dùzi téng de hěn lìhai , zuìhǎo qù yīyuàn jiǎnchá .",
        wordChips = listOf("我:Wǒ", "肚子:dùzi", "疼:téng", "得:de", "很:hěn", "厉害:lìhai", "，:,", "最好:zuìhǎo", "去:qù", "医院:yīyuàn", "检查:jiǎnchá", "。:."),
        correctAnswer = "我,肚子,疼,得,很,厉害,，,最好,去,医院,检查,。",
        audioToSpeak = "我肚子疼得很厉害，最好去医院检查。"
    ),

    Exercise(
        id = "u86_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s1_p2_m3_1", "肚子", "dùzi", "perut"),
            MatchPairItem("u86_s1_p2_m3_2", "感", "gǎn", "rasa / perasaan"),
            MatchPairItem("u86_s1_p2_m3_3", "千万别", "qiānwànbié", "jangan sekali-kali"),
            MatchPairItem("u86_s1_p2_m3_4", "厉害", "lìhai", "parah / hebat")
        )
    ),

    Exercise(
        id = "u86_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perut",
        sentenceWithBlank = "肚子 (________)",
        targetHanzi = "肚子",
        targetPinyin = "dùzi",
        correctAnswer = "duzi",
        keyboardKeys = listOf("d", "u", "z", "i", "a", "e", "o", "n", "g", "b", "c", "h"),
        audioToSpeak = "肚子"
    ),

    Exercise(
        id = "u86_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga rutin dapat memberi rasa segar dan meningkatkan daya tahan tubuh.",
        targetHanzi = "坚持 锻炼 能 带来 轻松 感 并 增强 免疫力 。",
        targetPinyin = "Jiānchí duànliàn néng dàilái qīngsōng gǎn bìng zēngqiáng miǎnyìlì .",
        wordChips = listOf("坚持:Jiānchí", "锻炼:duànliàn", "能:néng", "带来:dàilái", "轻松:qīngsōng", "感:gǎn", "并:bìng", "增强:zēngqiáng", "免疫力:miǎnyìlì", "。:."),
        correctAnswer = "坚持,锻炼,能,带来,轻松,感,并,增强,免疫力,。",
        illustrationRes = 0,
        audioToSpeak = "坚持锻炼能带来轻松感并增强免疫力。"
    ),

    Exercise(
        id = "u86_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "肚子 不 舒服 时 ， 千万别 吃 生冷 和 辛辣 食物 。",
        targetPinyin = "Dùzi bù shūfu shí , qiānwànbié chī shēnglěng hé xīnlà shíwù .",
        targetTranslation = "Saat perut tidak nyaman, jangan sekali-kali makan makanan dingin dan pedas.",
        correctAnswer = "Dùzi bù shūfu shí , qiānwànbié chī shēnglěng hé xīnlà shíwù .\n肚子 不 舒服 时 ， 千万别 吃 生冷 和 辛辣 食物 。",
        options = listOf(
            "Dùzi bù shūfu shí , qiānwànbié chī shēnglěng hé xīnlà shíwù .\n肚子 不 舒服 时 ， 千万别 吃 生冷 和 辛辣 食物 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 。",
            "Wǒmen bān míngtiān xiàwǔ yào qù cānguān kējìguǎn .\n我们 班 明天 下午 要 去 参观 科技馆 。"
        ),
        audioToSpeak = "肚子不舒服时，千万别吃生冷和辛辣食物。"
    ),

    Exercise(
        id = "u86_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感",
        targetPinyin = "gǎn",
        targetTranslation = "rasa / sensasi",
        correctAnswer = "rasa / sensasi",
        audioToSpeak = "感",
        pictureOptions = listOf(
            PictureOption("u86_s1_p2_opt7_1", "rasa / sensasi", "", R.drawable.art_rel_care, true),
            PictureOption("u86_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u86_s1_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u86_s1_p2_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u86_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rasa / perasaan",
        sentenceWithBlank = "感 (________)",
        targetHanzi = "感",
        targetPinyin = "gǎn",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "c", "d", "h", "k"),
        audioToSpeak = "感"
    ),

    Exercise(
        id = "u86_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga yang hangat memberi setiap anggota rasa aman yang kuat.",
        targetHanzi = "温暖 的 家庭 给 人 很 强 的 安全 感 。",
        targetPinyin = "Wēnnuǎn de jiātíng gěi rén hěn qiáng de ānquán gǎn .",
        wordChips = listOf("温暖:Wēnnuǎn", "的:de", "家庭:jiātíng", "给:gěi", "人:rén", "很:hěn", "强:qiáng", "的:de", "安全:ānquán", "感:gǎn", "。:."),
        correctAnswer = "温暖,的,家庭,给,人,很,强,的,安全,感,。",
        audioToSpeak = "温暖的家庭给人很强的安全感。"
    ),

    Exercise(
        id = "u86_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s1_p2_m10_1", "肚子", "dùzi", "perut"),
            MatchPairItem("u86_s1_p2_m10_2", "感", "gǎn", "nuansa / rasa"),
            MatchPairItem("u86_s1_p2_m10_3", "免疫力", "miǎnyìlì", "daya tahan tubuh"),
            MatchPairItem("u86_s1_p2_m10_4", "检查", "jiǎnchá", "memeriksa")
        )
    )
)
