package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 66: Rekrutmen, Wawancara & Awal Karier - STAGE 1
// =========================================================================

val bab66Stage1Part1Exercises = listOf(
    Exercise(
        id = "u66_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大大",
        targetPinyin = "dàdà",
        targetTranslation = "secara signifikan",
        correctAnswer = "secara signifikan",
        audioToSpeak = "大大",
        pictureOptions = listOf(
            PictureOption("u66_s1_p1_opt1_1", "secara signifikan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u66_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u66_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u66_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u66_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Metode kerja baru ini secara signifikan meningkatkan efisiensi.",
        targetHanzi = "这种 新 方法 大大 提高 了 工作 效率",
        targetPinyin = "Zhèzhǒng xīn fāngfǎ dàdà tígāo le gōngzuò xiàolǜ",
        wordChips = listOf("这种:Zhèzhǒng", "新:xīn", "方法:fāngfǎ", "大大:dàdà", "提高:tígāo", "了:le", "工作:gōngzuò", "效率:xiàolǜ"),
        correctAnswer = "这种,新,方法,大大,提高,了,工作,效率",
        audioToSpeak = "这种新方法大大提高了工作效率。"
    ),

    Exercise(
        id = "u66_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s1_p1_m3_1", "大大", "dàdà", "secara signifikan"),
            MatchPairItem("u66_s1_p1_m3_2", "待", "dāi", "tinggal / berada"),
            MatchPairItem("u66_s1_p1_m3_3", "效率", "xiàolǜ", "efisiensi"),
            MatchPairItem("u66_s1_p1_m3_4", "公司", "gōngsī", "perusahaan")
        )
    ),

    Exercise(
        id = "u66_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara signifikan / sangat",
        sentenceWithBlank = "大大 (________)",
        targetHanzi = "大大",
        targetPinyin = "dàdà",
        correctAnswer = "dada",
        keyboardKeys = listOf("d", "a", "e", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "大大"
    ),

    Exercise(
        id = "u66_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sudah tinggal bekerja di Beijing selama tiga tahun.",
        targetHanzi = "他 在 北京 待 了 整整 三年 时间",
        targetPinyin = "Tā zài Běijīng dāi le zhěngzhěng sānnián shíjiān",
        wordChips = listOf("他:Tā", "在:zài", "北京:Běijīng", "待:dāi", "了:le", "整整:zhěngzhěng", "三年:sānnián", "时间:shíjiān"),
        correctAnswer = "他,在,北京,待,了,整整,三年,时间",
        illustrationRes = 0,
        audioToSpeak = "他在北京待了整整三年时间。"
    ),

    Exercise(
        id = "u66_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 周末 我 想 待 在 家里 安心 看书 。",
        targetPinyin = "Zhège zhōumò wǒ xiǎng dāi zài jiālǐ ānxīn kànshū .",
        targetTranslation = "Akhir pekan ini saya ingin tinggal di rumah membaca buku.",
        correctAnswer = "Zhège zhōumò wǒ xiǎng dāi zài jiālǐ ānxīn kànshū .\n这个 周末 我 想 待 在 家里 安心 看书 。",
        options = listOf(
            "Zhège zhōumò wǒ xiǎng dāi zài jiālǐ ānxīn kànshū .\n这个 周末 我 想 待 在 家里 安心 看书 。",
            "Zhège zhōumò wǒ xiǎng qù gōngyuán yìqǐ tīqiú .\n这个 周末 我 想 去 公园 一起 踢球 。",
            "Zhège zhōumò wǒ xiǎng qù shāngchǎng mǎijiàn wàitào .\n这个 周末 我 想 去 商场 买件 外套 。"
        ),
        audioToSpeak = "这个周末我想待在家里安心看书。"
    ),

    Exercise(
        id = "u66_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "待",
        targetPinyin = "dāi",
        targetTranslation = "tinggal / berada",
        correctAnswer = "tinggal / berada",
        audioToSpeak = "待",
        pictureOptions = listOf(
            PictureOption("u66_s1_p1_opt7_1", "tinggal / berada", "", R.drawable.art_fam_home, true),
            PictureOption("u66_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u66_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u66_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u66_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggal / berada",
        sentenceWithBlank = "待 (________)",
        targetHanzi = "待",
        targetPinyin = "dāi",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "待"
    ),

    Exercise(
        id = "u66_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengalaman magang secara signifikan menambah rasa percaya dirinya.",
        targetHanzi = "实习 经历 大大 增强 了 她 的 信心",
        targetPinyin = "Shíxí jīnglì dàdà zēngqiáng le tā de xìnxīn",
        wordChips = listOf("实习:Shíxí", "经历:jīnglì", "大大:dàdà", "增强:zēngqiáng", "了:le", "她:tā", "的:de", "信心:xìnxīn"),
        correctAnswer = "实习,经历,大大,增强,了,她,的,信心",
        audioToSpeak = "实习经历大大增强了她的信心。"
    ),

    Exercise(
        id = "u66_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s1_p1_m10_1", "大大", "dàdà", "secara signifikan"),
            MatchPairItem("u66_s1_p1_m10_2", "待", "dāi", "tinggal / berada"),
            MatchPairItem("u66_s1_p1_m10_3", "信心", "xìnxīn", "rasa percaya diri"),
            MatchPairItem("u66_s1_p1_m10_4", "实习", "shíxí", "magang")
        )
    )
)

val bab66Stage1Part2Exercises = listOf(
    Exercise(
        id = "u66_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低",
        targetPinyin = "dī",
        targetTranslation = "rendah",
        correctAnswer = "rendah",
        audioToSpeak = "低",
        pictureOptions = listOf(
            PictureOption("u66_s1_p2_opt1_1", "rendah", "", R.drawable.art_pos_down, true),
            PictureOption("u66_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u66_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u66_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u66_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu udara musim dingin di sini sangat rendah.",
        targetHanzi = "这里 冬天 的 气温 非常 低 要 多 穿衣",
        targetPinyin = "Zhèlǐ dōngtiān de qìwēn fēicháng dī yào duō chuānyī",
        wordChips = listOf("这里:Zhèlǐ", "冬天:dōngtiān", "的:de", "气温:qìwēn", "非常:fēicháng", "低:dī", "要:yào", "多:duō", "穿衣:chuānyī"),
        correctAnswer = "这里,冬天,的,气温,非常,低,要,多,穿衣",
        audioToSpeak = "这里冬天的气温非常低，要多穿衣。"
    ),

    Exercise(
        id = "u66_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s1_p2_m3_1", "低", "dī", "rendah"),
            MatchPairItem("u66_s1_p2_m3_2", "赶", "gǎn", "bergegas / mengejar"),
            MatchPairItem("u66_s1_p2_m3_3", "气温", "qìwēn", "suhu udara"),
            MatchPairItem("u66_s1_p2_m3_4", "飞机", "fēijī", "pesawat")
        )
    ),

    Exercise(
        id = "u66_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rendah",
        sentenceWithBlank = "低 (________)",
        targetHanzi = "低",
        targetPinyin = "dī",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "低"
    ),

    Exercise(
        id = "u66_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi-pagi sekali dia berangkat ke bandara mengejar pesawat pertama.",
        targetHanzi = "他 一大早 就 去 机场 赶 早班 飞机",
        targetPinyin = "Tā yídàzǎo jiù qù jīchǎng gǎn zǎobān fēijī",
        wordChips = listOf("他:Tā", "一大早:yídàzǎo", "就:jiù", "去:qù", "机场:jīchǎng", "赶:gǎn", "早班:zǎobān", "飞机:fēijī"),
        correctAnswer = "他,一大早,就,去,机场,赶,早班,飞机",
        illustrationRes = 0,
        audioToSpeak = "他一大早就去机场赶早班飞机。"
    ),

    Exercise(
        id = "u66_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 快 到 了 ， 我们 赶紧 赶 去 面试室 吧 。",
        targetPinyin = "Shíjiān kuài dào le , wǒmen gǎnjǐn gǎn qù miànshìshì ba .",
        targetTranslation = "Waktu hampir habis, mari kita bergegas menuju ruang wawancara.",
        correctAnswer = "Shíjiān kuài dào le , wǒmen gǎnjǐn gǎn qù miànshìshì ba .\n时间 快 到 了 ， 我们 赶紧 赶 去 面试室 吧 。",
        options = listOf(
            "Shíjiān kuài dào le , wǒmen gǎnjǐn gǎn qù miànshìshì ba .\n时间 快 到 了 ， 我们 赶紧 赶 去 面试室 吧 。",
            "Tiānqì tài rè le , wǒmen xiān qù hēbēi bīngchá ba .\n天气 太 热 了 ， 我们 先 去 喝杯 冰茶 吧 。",
            "Diànyǐng gāng yǎnwán , wǒmen mànmàn zǒuhuí sùshè ba .\n电影 刚 演完 ， 我们 慢慢 走回 宿舍 吧 。"
        ),
        audioToSpeak = "时间快到了，我们赶紧赶去面试室吧。"
    ),

    Exercise(
        id = "u66_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶",
        targetPinyin = "gǎn",
        targetTranslation = "bergegas / mengejar",
        correctAnswer = "bergegas / mengejar",
        audioToSpeak = "赶",
        pictureOptions = listOf(
            PictureOption("u66_s1_p2_opt7_1", "bergegas / mengejar", "", R.drawable.art_sport_running, true),
            PictureOption("u66_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u66_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u66_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u66_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergegas / mengejar",
        sentenceWithBlank = "赶 (________)",
        targetHanzi = "赶",
        targetPinyin = "gǎn",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "赶"
    ),

    Exercise(
        id = "u66_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga produk di pameran ini jauh lebih rendah daripada biasanya.",
        targetHanzi = "展会上 这款 产品 的 价格 比 平时 低",
        targetPinyin = "Zhǎnhuìshang zhèkuǎn chǎnpǐn de jiàgé bǐ píngshí dī",
        wordChips = listOf("展会上:Zhǎnhuìshang", "这款:zhèkuǎn", "产品:chǎnpǐn", "的:de", "价格:jiàgé", "比:bǐ", "平时:píngshí", "低:dī"),
        correctAnswer = "展会上,这款,产品,的,价格,比,平时,低",
        audioToSpeak = "展会上这款产品的价格比平时低。"
    ),

    Exercise(
        id = "u66_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s1_p2_m10_1", "大大", "dàdà", "secara signifikan"),
            MatchPairItem("u66_s1_p2_m10_2", "待", "dāi", "tinggal / berada"),
            MatchPairItem("u66_s1_p2_m10_3", "低", "dī", "rendah"),
            MatchPairItem("u66_s1_p2_m10_4", "赶", "gǎn", "bergegas / mengejar")
        )
    )
)
