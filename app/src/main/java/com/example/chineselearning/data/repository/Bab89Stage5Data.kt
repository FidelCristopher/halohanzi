package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage5Part1Exercises = listOf(
    Exercise(
        id = "u89_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙膏",
        targetPinyin = "yágāo",
        targetTranslation = "pasta gigi",
        correctAnswer = "pasta gigi",
        audioToSpeak = "牙膏",
        pictureOptions = listOf(
            PictureOption("u89_s5_p1_opt1_1", "pasta gigi", "", R.drawable.art_clean_bath, true),
            PictureOption("u89_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u89_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u89_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u89_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasta gigi di kamar mandi hampir habis, ingat beli satu tube saat ke supermarket.",
        targetHanzi = "洗手间 的 牙膏 快 用完 了 ， 记得 去 买 一 支 。",
        targetPinyin = "Xǐshǒujiān de yágāo kuài yòngwán le , jìde qù mǎi yì zhī .",
        wordChips = listOf("洗手间:Xǐshǒujiān", "的:de", "牙膏:yágāo", "快:kuài", "用完:yòngwán", "了:le", "，:,", "记得:jìde", "去:qù", "买:mǎi", "一:yì", "支:zhī", "。:."),
        correctAnswer = "洗手间,的,牙膏,快,用完,了,，,记得,去,买,一,支,。",
        audioToSpeak = "洗手间的牙膏快用完了，记得去买一支。"
    ),

    Exercise(
        id = "u89_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s5_p1_m3_1", "牙膏", "yágāo", "pasta gigi"),
            MatchPairItem("u89_s5_p1_m3_2", "钥匙", "yàoshi", "kunci"),
            MatchPairItem("u89_s5_p1_m3_3", "牙刷", "yáshuā", "sikat gigi"),
            MatchPairItem("u89_s5_p1_m3_4", "把", "bǎ", "satuan kunci")
        )
    ),

    Exercise(
        id = "u89_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasta gigi",
        sentenceWithBlank = "牙膏 (________)",
        targetHanzi = "牙膏",
        targetPinyin = "yágāo",
        correctAnswer = "yagao",
        keyboardKeys = listOf("y", "a", "g", "o", "e", "i", "u", "n", "b", "c", "d", "h"),
        audioToSpeak = "牙膏"
    ),

    Exercise(
        id = "u89_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum keluar rumah periksa apakah kunci rumah dan ponsel sudah dibawa.",
        targetHanzi = "出门 前 检查 一下 家 门 钥匙 带 了 没 。",
        targetPinyin = "Chūmén qián jiǎnchá yíxià jiā mén yàoshi dài le méi .",
        wordChips = listOf("出门:Chūmén", "前:qián", "检查:jiǎnchá", "一下:yíxià", "家:jiā", "门:mén", "钥匙:yàoshi", "带:dài", "了:le", "没:méi", "。:."),
        correctAnswer = "出门,前,检查,一下,家,门,钥匙,带,了,没,。",
        illustrationRes = 0,
        audioToSpeak = "出门前检查一下家门钥匙带了没。"
    ),

    Exercise(
        id = "u89_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 备用 钥匙 放 在 了 玄关 抽屉 的 盒子 里 。",
        targetPinyin = "Wǒ bǎ bèiyòng yàoshi fàng zài le xuánguān chōuti de hézi lǐ .",
        targetTranslation = "Saya menyimpan kunci cadangan di dalam kotak laci dekat pintu masuk.",
        correctAnswer = "Wǒ bǎ bèiyòng yàoshi fàng zài le xuánguān chōuti de hézi lǐ .\n我 把 备用 钥匙 放 在 了 玄关 抽屉 的 盒子 里 。",
        options = listOf(
            "Wǒ bǎ bèiyòng yàoshi fàng zài le xuánguān chōuti de hézi lǐ .\n我 把 备用 钥匙 放 在 了 玄关 抽屉 的 盒子 里 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 餐厅 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "我把备用钥匙放在了玄关抽屉的盒子里。"
    ),

    Exercise(
        id = "u89_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钥匙",
        targetPinyin = "yàoshi",
        targetTranslation = "kunci",
        correctAnswer = "kunci",
        audioToSpeak = "钥匙",
        pictureOptions = listOf(
            PictureOption("u89_s5_p1_opt7_1", "kunci", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u89_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u89_s5_p1_opt7_4", "mal", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u89_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kunci",
        sentenceWithBlank = "钥匙 (________)",
        targetHanzi = "钥匙",
        targetPinyin = "yàoshi",
        correctAnswer = "yaoshi",
        keyboardKeys = listOf("y", "a", "o", "s", "h", "i", "e", "u", "n", "g", "b", "d"),
        audioToSpeak = "钥匙"
    ),

    Exercise(
        id = "u89_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasta gigi rasa mint ini membuat mulut terasa segar setiap pagi.",
        targetHanzi = "这 支 薄荷 味 牙膏 刷 完 非常 清新 。",
        targetPinyin = "Zhè zhī bòhe wèi yágāo shuā wán fēicháng qīngxīn .",
        wordChips = listOf("这:Zhè", "支:zhī", "薄荷:bòhe", "味:wèi", "牙膏:yágāo", "刷:shuā", "完:wán", "非常:fēicháng", "清新:qīngxīn", "。:."),
        correctAnswer = "这,支,薄荷,味,牙膏,刷,完,非常,清新,。",
        audioToSpeak = "这支薄荷味牙膏刷完非常清新。"
    ),

    Exercise(
        id = "u89_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s5_p1_m10_1", "牙膏", "yágāo", "odol / pasta gigi"),
            MatchPairItem("u89_s5_p1_m10_2", "钥匙", "yàoshi", "anak kunci"),
            MatchPairItem("u89_s5_p1_m10_3", "备用", "bèiyòng", "cadangan"),
            MatchPairItem("u89_s5_p1_m10_4", "抽屉", "chōuti", "laci meja")
        )
    )
)

val bab89Stage5Part2Exercises = listOf(
    Exercise(
        id = "u89_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整理",
        targetPinyin = "zhěnglǐ",
        targetTranslation = "menata / merapikan",
        correctAnswer = "menata / merapikan",
        audioToSpeak = "整理",
        pictureOptions = listOf(
            PictureOption("u89_s5_p2_opt1_1", "menata / merapikan", "", R.drawable.art_fam_table, true),
            PictureOption("u89_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u89_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u89_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u89_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap akhir minggu saya merapikan buku-buku di rak dan pakaian di lemari.",
        targetHanzi = "每到 周末 我 都 把 书架 和 衣柜 整理 干净 。",
        targetPinyin = "Měidào zhōumò wǒ dōu bǎ shūjià hé yīguì zhěnglǐ gānjìng .",
        wordChips = listOf("每到:Měidào", "周末:zhōumò", "我:wǒ", "都:dōu", "把:bǎ", "书架:shūjià", "和:hé", "衣柜:yīguì", "整理:zhěnglǐ", "干净:gānjìng", "。:."),
        correctAnswer = "每到,周末,我,都,把,书架,和,衣柜,整理,干净,。",
        audioToSpeak = "每到周末我都把书架和衣柜整理干净。"
    ),

    Exercise(
        id = "u89_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s5_p2_m3_1", "整理", "zhěnglǐ", "menata / merapikan"),
            MatchPairItem("u89_s5_p2_m3_2", "转发", "zhuǎnfā", "meneruskan pesan"),
            MatchPairItem("u89_s5_p2_m3_3", "衣柜", "yīguì", "lemari pakaian"),
            MatchPairItem("u89_s5_p2_m3_4", "技巧", "jìqiǎo", "tips / teknik")
        )
    ),

    Exercise(
        id = "u89_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menata / merapikan",
        sentenceWithBlank = "整理 (________)",
        targetHanzi = "整理",
        targetPinyin = "zhěnglǐ",
        correctAnswer = "zhengli",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "l", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "整理"
    ),

    Exercise(
        id = "u89_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya meneruskan artikel tips merapikan rumah ini ke grup keluarga.",
        targetHanzi = "我 把 这 篇 收纳 技巧 文章 转发 到 家庭 群 。",
        targetPinyin = "Wǒ bǎ zhè piān shōunà jìqiǎo wénzhāng zhuǎnfā dào jiātíng qún .",
        wordChips = listOf("我:Wǒ", "把:bǎ", "这:zhè", "篇:piān", "收纳:shōunà", "技巧:jìqiǎo", "文章:wénzhāng", "转发:zhuǎnfā", "到:dào", "家庭:jiātíng", "群:qún", "。:."),
        correctAnswer = "我,把,这,篇,收纳,技巧,文章,转发,到,家庭,群,。",
        illustrationRes = 0,
        audioToSpeak = "我把这篇收纳技巧文章转发到家庭群。"
    ),

    Exercise(
        id = "u89_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把 家里 整理 得 井井有条 ， 住 起来 心情 特别 舒畅 。",
        targetPinyin = "Bǎ jiālǐ zhěnglǐ de jǐngjǐngyǒutiáo , zhù qǐlái xīnqíng tèbié shūchàng .",
        targetTranslation = "Menata rumah dengan sangat teratur membuat suasana hati terasa lega saat tinggal.",
        correctAnswer = "Bǎ jiālǐ zhěnglǐ de jǐngjǐngyǒutiáo , zhù qǐlái xīnqíng tèbié shūchàng .\n把 家里 整理 得 井井有条 ， 住 起来 心情 特别 舒畅 。",
        options = listOf(
            "Bǎ jiālǐ zhěnglǐ de jǐngjǐngyǒutiáo , zhù qǐlái xīnqíng tèbié shūchàng .\n把 家里 整理 得 井井有条 ， 住 起来 心情 特别 舒畅 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "把家里整理得井井有条，住起来心情特别舒畅。"
    ),

    Exercise(
        id = "u89_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转发",
        targetPinyin = "zhuǎnfā",
        targetTranslation = "meneruskan pesan",
        correctAnswer = "meneruskan pesan",
        audioToSpeak = "转发",
        pictureOptions = listOf(
            PictureOption("u89_s5_p2_opt7_1", "meneruskan pesan", "", R.drawable.art_two_friends, true),
            PictureOption("u89_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u89_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u89_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u89_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meneruskan pesan",
        sentenceWithBlank = "转发 (________)",
        targetHanzi = "转发",
        targetPinyin = "zhuǎnfā",
        correctAnswer = "zhuanfa",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "f", "e", "i", "o", "g", "b", "d"),
        audioToSpeak = "转发"
    ),

    Exercise(
        id = "u89_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong teruskan pemberitahuan jadwal pemadaman air ini kepada tetangga.",
        targetHanzi = "麻烦 你 把 这 条 停水 通知 转发 给 邻居 。",
        targetPinyin = "Máfan nǐ bǎ zhè tiáo tíngshuǐ tōngzhī zhuǎnfā gěi línjū .",
        wordChips = listOf("麻烦:Máfan", "你:nǐ", "把:bǎ", "这:zhè", "条:tiáo", "停水:tíngshuǐ", "通知:tōngzhī", "转发:zhuǎnfā", "给:gěi", "邻居:línjū", "。:."),
        correctAnswer = "麻烦,你,把,这,条,停水,通知,转发,给,邻居,。",
        audioToSpeak = "麻烦你把这条停水通知转发给邻居。"
    ),

    Exercise(
        id = "u89_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s5_p2_m10_1", "整理", "zhěnglǐ", "membereskan"),
            MatchPairItem("u89_s5_p2_m10_2", "转发", "zhuǎnfā", "teruskan pesan"),
            MatchPairItem("u89_s5_p2_m10_3", "书架", "shūjià", "rak buku"),
            MatchPairItem("u89_s5_p2_m10_4", "舒畅", "shūchàng", "lega / nyaman")
        )
    )
)
