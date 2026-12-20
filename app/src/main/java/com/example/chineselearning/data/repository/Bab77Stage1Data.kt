package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 77: Perangkat Pintar, Komputer & Data - STAGE 1
// =========================================================================

val bab77Stage1Part1Exercises = listOf(
    Exercise(
        id = "u77_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厕所",
        targetPinyin = "cèsuǒ",
        targetTranslation = "toilet / kamar kecil",
        correctAnswer = "toilet / kamar kecil",
        audioToSpeak = "厕所",
        pictureOptions = listOf(
            PictureOption("u77_s1_p1_opt1_1", "toilet / kamar kecil", "", R.drawable.art_clean_bath, true),
            PictureOption("u77_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u77_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u77_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u77_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permisi, di sebelah mana letak kamar kecil lantai satu ini?",
        targetHanzi = "请问 一楼 的 厕所 在 哪边 方向",
        targetPinyin = "Qǐngwèn yīlóu de cèsuǒ zài nǎbiān fāngxiàng",
        wordChips = listOf("请问:Qǐngwèn", "一楼:yīlóu", "的:de", "厕所:cèsuǒ", "在:zài", "哪边:nǎbiān", "方向:fāngxiàng"),
        correctAnswer = "请问,一楼,的,厕所,在,哪边,方向",
        audioToSpeak = "请问一楼的厕所在哪边方向？"
    ),

    Exercise(
        id = "u77_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s1_p1_m3_1", "厕所", "cèsuǒ", "toilet / kamar kecil"),
            MatchPairItem("u77_s1_p1_m3_2", "超过", "chāoguò", "melampaui / melebihi"),
            MatchPairItem("u77_s1_p1_m3_3", "用户", "yònghù", "pengguna"),
            MatchPairItem("u77_s1_p1_m3_4", "方向", "fāngxiàng", "arah")
        )
    ),

    Exercise(
        id = "u77_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toilet / kamar kecil",
        sentenceWithBlank = "厕所 (________)",
        targetHanzi = "厕所",
        targetPinyin = "cèsuǒ",
        correctAnswer = "cesuo",
        keyboardKeys = listOf("c", "e", "s", "u", "o", "a", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "厕所"
    ),

    Exercise(
        id = "u77_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumlah pengguna aktif aplikasi pintar ini telah melampaui satu juta.",
        targetHanzi = "这款 智能 软件 的 用户 已经 超过 一百万",
        targetPinyin = "Zhèkuǎn zhìnéng ruǎnjiàn de yònghù yǐjīng chāoguò yìbǎiwàn",
        wordChips = listOf("这款:Zhèkuǎn", "智能:zhìnéng", "软件:ruǎnjiàn", "的:de", "用户:yònghù", "已经:yǐjīng", "超过:chāoguò", "一百万:yìbǎiwàn"),
        correctAnswer = "这款,智能,软件,的,用户,已经,超过,一百万",
        illustrationRes = 0,
        audioToSpeak = "这款智能软件的用户已经超过一百万。"
    ),

    Exercise(
        id = "u77_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 视频 文件 大小 超过 了 邮箱 限制 。",
        targetPinyin = "Zhège shìpín wénjiàn dàxiǎo chāoguò le yóuxiāng xiànzhì .",
        targetTranslation = "Ukuran berkas video ini melebihi batas pengiriman surat elektronik.",
        correctAnswer = "Zhège shìpín wénjiàn dàxiǎo chāoguò le yóuxiāng xiànzhì .\n这个 视频 文件 大小 超过 了 邮箱 限制 。",
        options = listOf(
            "Zhège shìpín wénjiàn dàxiǎo chāoguò le yóuxiāng xiànzhì .\n这个 视频 文件 大小 超过 了 邮箱 限制 。",
            "Zhèjiā cāntīng wǔcān wèidào shòudào le dàjiā chēngzàn .\n这家 餐厅 午餐 味道 受到 了 大家 称赞 。",
            "Nàzuò gōngyuán húbiān shùmù zhǎngde fēicháng màoshèng .\n那座 公园 湖边 树木 长得 非常 茂盛 。"
        ),
        audioToSpeak = "这个视频文件大小超过了邮箱限制。"
    ),

    Exercise(
        id = "u77_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超过",
        targetPinyin = "chāoguò",
        targetTranslation = "melampaui / melebihi",
        correctAnswer = "melampaui / melebihi",
        audioToSpeak = "超过",
        pictureOptions = listOf(
            PictureOption("u77_s1_p1_opt7_1", "melampaui / melebihi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u77_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u77_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u77_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u77_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melampaui / melebihi",
        sentenceWithBlank = "超过 (________)",
        targetHanzi = "超过",
        targetPinyin = "chāoguò",
        correctAnswer = "chaoguo",
        keyboardKeys = listOf("c", "h", "a", "o", "g", "u", "e", "i", "b", "d", "j", "l"),
        audioToSpeak = "超过"
    ),

    Exercise(
        id = "u77_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar kecil pintar di bandara ini sangat bersih dan rapi.",
        targetHanzi = "这座 机场 的 智能 厕所 非常 干净 整洁",
        targetPinyin = "Zhèzuò jīchǎng de zhìnéng cèsuǒ fēicháng gānjìng zhěngjié",
        wordChips = listOf("这座:Zhèzuò", "机场:jīchǎng", "的:de", "智能:zhìnéng", "厕所:cèsuǒ", "非常:fēicháng", "干净:gānjìng", "整洁:zhěngjié"),
        correctAnswer = "这座,机场,的,智能,厕所,非常,干净,整洁",
        audioToSpeak = "这座机场的智能厕所非常干净整洁。"
    ),

    Exercise(
        id = "u77_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s1_p1_m10_1", "厕所", "cèsuǒ", "toilet / kamar kecil"),
            MatchPairItem("u77_s1_p1_m10_2", "超过", "chāoguò", "melampaui"),
            MatchPairItem("u77_s1_p1_m10_3", "限制", "xiànzhì", "batas / batasan"),
            MatchPairItem("u77_s1_p1_m10_4", "干净", "gānjìng", "bersih")
        )
    )
)

val bab77Stage1Part2Exercises = listOf(
    Exercise(
        id = "u77_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘坐",
        targetPinyin = "chéngzuò",
        targetTranslation = "naik kendaraan",
        correctAnswer = "naik kendaraan",
        audioToSpeak = "乘坐",
        pictureOptions = listOf(
            PictureOption("u77_s1_p2_opt1_1", "naik kendaraan", "", R.drawable.art_trans_train, true),
            PictureOption("u77_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u77_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u77_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik kereta cepat cukup memindai kode di ponsel tanpa tiket kertas.",
        targetHanzi = "现在 乘坐 高铁 只要 手机 扫码 就 可以",
        targetPinyin = "Xiànzài chéngzuò gāotiě zhǐyào shǒujī sǎomǎ jiù kěyǐ",
        wordChips = listOf("现在:Xiànzài", "乘坐:chéngzuò", "高铁:gāotiě", "只要:zhǐyào", "手机:shǒujī", "扫码:sǎomǎ", "就:jiù", "可以:kěyǐ"),
        correctAnswer = "现在,乘坐,高铁,只要,手机,扫码,就,可以",
        audioToSpeak = "现在乘坐高铁只要手机扫码就可以。"
    ),

    Exercise(
        id = "u77_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s1_p2_m3_1", "乘坐", "chéngzuò", "naik kendaraan"),
            MatchPairItem("u77_s1_p2_m3_2", "重新", "chóngxīn", "kembali / ulang dari awal"),
            MatchPairItem("u77_s1_p2_m3_3", "重启", "chóngqǐ", "menyalakan ulang"),
            MatchPairItem("u77_s1_p2_m3_4", "高铁", "gāotiě", "kereta cepat")
        )
    ),

    Exercise(
        id = "u77_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik kendaraan",
        sentenceWithBlank = "乘坐 (________)",
        targetHanzi = "乘坐",
        targetPinyin = "chéngzuò",
        correctAnswer = "chengzuo",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "u", "o", "a", "i", "b", "d"),
        audioToSpeak = "乘坐"
    ),

    Exercise(
        id = "u77_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komputer mendadak macet, silakan nyalakan ulang sistem dari awal.",
        targetHanzi = "电脑 突然 死机 了 请 重新 启动 系统",
        targetPinyin = "Diànnǎo tūrán sǐjī le qǐng chóngxīn qǐdòng xìtǒng",
        wordChips = listOf("电脑:Diànnǎo", "突然:tūrán", "死机:sǐjī", "了:le", "请:qǐng", "重新:chóngxīn", "启动:qǐdòng", "系统:xìtǒng"),
        correctAnswer = "电脑,突然,死机,了,请,重新,启动,系统",
        illustrationRes = 0,
        audioToSpeak = "电脑突然死机了，请重新启动系统。"
    ),

    Exercise(
        id = "u77_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "软件 更新 之后 ， 请 重新 登录 您 的 账号 。",
        targetPinyin = "Ruǎnjiàn gēngxīn zhīhòu , qǐng chóngxīn dēnglù nín de zhànghào .",
        targetTranslation = "Setelah memperbarui perangkat lunak, harap masuk kembali ke akun Anda.",
        correctAnswer = "Ruǎnjiàn gēngxīn zhīhòu , qǐng chóngxīn dēnglù nín de zhànghào .\n软件 更新 之后 ， 请 重新 登录 您 的 账号 。",
        options = listOf(
            "Ruǎnjiàn gēngxīn zhīhòu , qǐng chóngxīn dēnglù nín de zhànghào .\n软件 更新 之后 ， 请 重新 登录 您 的 账号 。",
            "Diànyǐng jiéshù zhīhòu , wǒmen yìqǐ qù chī xiāoyè .\n电影 结束 之后 ， 我们 一起 去 吃 宵夜 。",
            "Xiàbān huíjiā zhīhòu , bàba xíguàn pàobēi rèchá .\n下班 回家 之后 ， 爸爸 习惯 泡杯 热茶 。"
        ),
        audioToSpeak = "软件更新之后，请重新登录您的账号。"
    ),

    Exercise(
        id = "u77_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重新",
        targetPinyin = "chóngxīn",
        targetTranslation = "kembali / ulang",
        correctAnswer = "kembali / ulang",
        audioToSpeak = "重新",
        pictureOptions = listOf(
            PictureOption("u77_s1_p2_opt7_1", "kembali / ulang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u77_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u77_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u77_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u77_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kembali / ulang dari awal",
        sentenceWithBlank = "重新 (________)",
        targetHanzi = "重新",
        targetPinyin = "chóngxīn",
        correctAnswer = "chongxin",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "x", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "重新"
    ),

    Exercise(
        id = "u77_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok pagi kami naik pesawat menuju pameran teknologi di Shenzhen.",
        targetHanzi = "明天 早上 我们 乘坐 飞机 去 深圳 参加 展会",
        targetPinyin = "Míngtiān zǎoshang wǒmen chéngzuò fēijī qù Shēnzhèn cānjiā zhǎnhuì",
        wordChips = listOf("明天:Míngtiān", "早上:zǎoshang", "我们:wǒmen", "乘坐:chéngzuò", "飞机:fēijī", "去:qù", "深圳:Shēnzhèn", "参加:cānjiā", "展会:zhǎnhuì"),
        correctAnswer = "明天,早上,我们,乘坐,飞机,去,深圳,参加,展会",
        audioToSpeak = "明天早上我们乘坐飞机去深圳参加展会。"
    ),

    Exercise(
        id = "u77_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s1_p2_m10_1", "厕所", "cèsuǒ", "toilet"),
            MatchPairItem("u77_s1_p2_m10_2", "超过", "chāoguò", "melampaui"),
            MatchPairItem("u77_s1_p2_m10_3", "乘坐", "chéngzuò", "naik kendaraan"),
            MatchPairItem("u77_s1_p2_m10_4", "重新", "chóngxīn", "ulang dari awal")
        )
    )
)
