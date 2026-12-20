package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage5Part1Exercises = listOf(
    Exercise(
        id = "u90_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外套",
        targetPinyin = "wàitào",
        targetTranslation = "jaket / mantel",
        correctAnswer = "jaket / mantel",
        audioToSpeak = "外套",
        pictureOptions = listOf(
            PictureOption("u90_s5_p1_opt1_1", "jaket / mantel", "", R.drawable.art_cloth_coat, true),
            PictureOption("u90_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u90_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u90_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u90_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari suhu agak dingin, ingat membawa satu jaket tipis saat keluar.",
        targetHanzi = "晚上 有点 凉 ， 出门 记得 带 一 件 薄 外套 。",
        targetPinyin = "Wǎnshang yǒudiǎn liáng , chūmén jìde dài yí jiàn báo wàitào .",
        wordChips = listOf("晚上:Wǎnshang", "有点:yǒudiǎn", "凉:liáng", "，:,", "出门:chūmén", "记得:jìde", "带:dài", "一:yí", "件:jiàn", "薄:báo", "外套:wàitào", "。:."),
        correctAnswer = "晚上,有点,凉,，,出门,记得,带,一,件,薄,外套,。",
        audioToSpeak = "晚上有点凉，出门记得带一件薄外套。"
    ),

    Exercise(
        id = "u90_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s5_p1_m3_1", "外套", "wàitào", "jaket / mantel"),
            MatchPairItem("u90_s5_p1_m3_2", "眼镜", "yǎnjìng", "kacamata"),
            MatchPairItem("u90_s5_p1_m3_3", "副", "fù", "satuan kacamata"),
            MatchPairItem("u90_s5_p1_m3_4", "墨镜", "mòjìng", "kacamata hitam")
        )
    ),

    Exercise(
        id = "u90_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jaket / mantel",
        sentenceWithBlank = "外套 (________)",
        targetHanzi = "外套",
        targetPinyin = "wàitào",
        correctAnswer = "waitao",
        keyboardKeys = listOf("w", "a", "i", "t", "o", "e", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "外套"
    ),

    Exercise(
        id = "u90_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah memakai kacamata berbingkai tipis ini, dia terlihat sangat tenang dan cerdas.",
        targetHanzi = "戴 上 这 副 眼镜 后 ， 他 显得 非常 斯文 。",
        targetPinyin = "Dài shàng zhè fù yǎnjìng hòu , tā xiǎnde fēicháng sīwén .",
        wordChips = listOf("戴:Dài", "上:shàng", "这:zhè", "副:fù", "眼镜:yǎnjìng", "后:hòu", "，:,", "他:tā", "显得:xiǎnde", "非常:fēicháng", "斯文:sīwén", "。:."),
        correctAnswer = "戴,上,这,副,眼镜,后,，,他,显得,非常,斯文,。",
        illustrationRes = 0,
        audioToSpeak = "戴上这副眼镜后，他显得非常斯文。"
    ),

    Exercise(
        id = "u90_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 棕色 外套 大小 正好 ， 颜色 也 很 百搭 。",
        targetPinyin = "Zhè jiàn zōngsè wàitào dàxiǎo zhènghǎo , yánsè yě hěn bǎidā .",
        targetTranslation = "Jaket cokelat ini ukurannya pas sekali dan warnanya mudah dipadukan.",
        correctAnswer = "Zhè jiàn zōngsè wàitào dàxiǎo zhènghǎo , yánsè yě hěn bǎidā .\n这 件 棕色 外套 大小 正好 ， 颜色 也 很 百搭 。",
        options = listOf(
            "Zhè jiàn zōngsè wàitào dàxiǎo zhènghǎo , yánsè yě hěn bǎidā .\n这 件 棕色 外套 大小 正好 ， 颜色 也 很 百搭 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 餐厅 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "这件棕色外套大小正好，颜色也很百搭。"
    ),

    Exercise(
        id = "u90_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼镜",
        targetPinyin = "yǎnjìng",
        targetTranslation = "kacamata",
        correctAnswer = "kacamata",
        audioToSpeak = "眼镜",
        pictureOptions = listOf(
            PictureOption("u90_s5_p1_opt7_1", "kacamata", "", R.drawable.art_body_face, true),
            PictureOption("u90_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u90_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u90_s5_p1_opt7_4", "mal", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u90_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kacamata",
        sentenceWithBlank = "眼镜 (________)",
        targetHanzi = "眼镜",
        targetPinyin = "yǎnjìng",
        correctAnswer = "yanjing",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "g", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "眼镜"
    ),

    Exercise(
        id = "u90_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong lap lensa kacamata hingga bersih agar pandangan lebih jelas.",
        targetHanzi = "请 用 软布 把 眼镜 擦 干净 再 戴 。",
        targetPinyin = "Qǐng yòng ruǎnbù bǎ yǎnjìng cā gānjìng zài dài .",
        wordChips = listOf("请:Qǐng", "用:yòng", "软布:ruǎnbù", "把:bǎ", "眼镜:yǎnjìng", "擦:cā", "干净:gānjìng", "再:zài", "戴:dài", "。:."),
        correctAnswer = "请,用,软布,把,眼镜,擦,干净,再,戴,。",
        audioToSpeak = "请用软布把眼镜擦干净再戴。"
    ),

    Exercise(
        id = "u90_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s5_p1_m10_1", "外套", "wàitào", "luaran / jaket"),
            MatchPairItem("u90_s5_p1_m10_2", "眼镜", "yǎnjìng", "kacamata"),
            MatchPairItem("u90_s5_p1_m10_3", "百搭", "bǎidā", "mudah dipadukan"),
            MatchPairItem("u90_s5_p1_m10_4", "斯文", "sīwén", "santun / rapi")
        )
    )
)

val bab90Stage5Part2Exercises = listOf(
    Exercise(
        id = "u90_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼前",
        targetPinyin = "yǎnqián",
        targetTranslation = "di depan mata",
        correctAnswer = "di depan mata",
        audioToSpeak = "眼前",
        pictureOptions = listOf(
            PictureOption("u90_s5_p2_opt1_1", "di depan mata", "", R.drawable.art_pos_front, true),
            PictureOption("u90_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u90_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u90_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u90_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menghargai kebahagiaan dan kesempatan yang ada di depan mata.",
        targetHanzi = "我们 应该 珍惜 眼前 的 幸福 和 机会 。",
        targetPinyin = "Wǒmen yīnggāi zhēnxī yǎnqián de xìngfú hé jīhuì .",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "珍惜:zhēnxī", "眼前:yǎnqián", "的:de", "幸福:xìngfú", "和:hé", "机会:jīhuì", "。:."),
        correctAnswer = "我们,应该,珍惜,眼前,的,幸福,和,机会,。",
        audioToSpeak = "我们应该珍惜眼前的幸福和机会。"
    ),

    Exercise(
        id = "u90_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s5_p2_m3_1", "眼前", "yǎnqián", "di depan mata"),
            MatchPairItem("u90_s5_p2_m3_2", "样子", "yàngzi", "penampilan / rupa"),
            MatchPairItem("u90_s5_p2_m3_3", "珍惜", "zhēnxī", "menghargai"),
            MatchPairItem("u90_s5_p2_m3_4", "形象", "xíngxiàng", "citra diri")
        )
    ),

    Exercise(
        id = "u90_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di depan mata",
        sentenceWithBlank = "眼前 (________)",
        targetHanzi = "眼前",
        targetPinyin = "yǎnqián",
        correctAnswer = "yanqian",
        keyboardKeys = listOf("y", "a", "n", "q", "i", "e", "o", "u", "g", "b", "c", "h"),
        audioToSpeak = "眼前"
    ),

    Exercise(
        id = "u90_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat penampilannya yang rajin dan ceria, semua orang merasa sangat senang.",
        targetHanzi = "看到 她 认真 快乐 的 样子 ， 大家 都 很 开心 。",
        targetPinyin = "Kàndào tā rènzhēn kuàilè de yàngzi , dàjiā dōu hěn kāixīn .",
        wordChips = listOf("看到:Kàndào", "她:tā", "认真:rènzhēn", "快乐:kuàilè", "的:de", "样子:yàngzi", "，:,", "大家:dàjiā", "都:dōu", "很:hěn", "开心:kāixīn", "。:."),
        correctAnswer = "看到,她,认真,快乐,的,样子,，,大家,都,很,开心,。",
        illustrationRes = 0,
        audioToSpeak = "看到她认真快乐的样子，大家都很开心。"
    ),

    Exercise(
        id = "u90_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 双 新 鞋子 样子 时尚 ， 穿 起来 也 非常 舒服 。",
        targetPinyin = "Zhè shuāng xīn xiézi yàngzi shíshàng , chuān qǐlái yě fēicháng shūfu .",
        targetTranslation = "Sepatu baru ini modelnya trendi dan saat dipakai juga sangat nyaman.",
        correctAnswer = "Zhè shuāng xīn xiézi yàngzi shíshàng , chuān qǐlái yě fēicháng shūfu .\n这 双 新 鞋子 样子 时尚 ， 穿 起来 也 非常 舒服 。",
        options = listOf(
            "Zhè shuāng xīn xiézi yàngzi shíshàng , chuān qǐlái yě fēicháng shūfu .\n这 双 新 鞋子 样子 时尚 ， 穿 起来 也 非常 舒服 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "这双新鞋子样子时尚，穿起来也非常舒服。"
    ),

    Exercise(
        id = "u90_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "样子",
        targetPinyin = "yàngzi",
        targetTranslation = "penampilan / model",
        correctAnswer = "penampilan / model",
        audioToSpeak = "样子",
        pictureOptions = listOf(
            PictureOption("u90_s5_p2_opt7_1", "penampilan / model", "", R.drawable.art_person_single, true),
            PictureOption("u90_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u90_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u90_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u90_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penampilan / rupa",
        sentenceWithBlank = "样子 (________)",
        targetHanzi = "样子",
        targetPinyin = "yàngzi",
        correctAnswer = "yangzi",
        keyboardKeys = listOf("y", "a", "n", "g", "z", "i", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "样子"
    ),

    Exercise(
        id = "u90_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membuka tirai pagi hari, sinar matahari cerah langsung terpampang di depan mata.",
        targetHanzi = "拉开 窗帘 ， 明亮 的 阳光 立刻 出现 在 眼前 。",
        targetPinyin = "Lākāi chuānglián , míngliàng de yángguāng lìkè chūxiàn zài yǎnqián .",
        wordChips = listOf("拉开:Lākāi", "窗帘:chuānglián", "，:,", "明亮:míngliàng", "的:de", "阳光:yángguāng", "立刻:lìkè", "出现:chūxiàn", "在:zài", "眼前:yǎnqián", "。:."),
        correctAnswer = "拉开,窗帘,，,明亮,的,阳光,立刻,出现,在,眼前,。",
        audioToSpeak = "拉开窗帘，明亮的阳光立刻出现在眼前。"
    ),

    Exercise(
        id = "u90_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s5_p2_m10_1", "眼前", "yǎnqián", "saat ini / di depan"),
            MatchPairItem("u90_s5_p2_m10_2", "样子", "yàngzi", "bentuk / gaya"),
            MatchPairItem("u90_s5_p2_m10_3", "时尚", "shíshàng", "trendi / modis"),
            MatchPairItem("u90_s5_p2_m10_4", "窗帘", "chuānglián", "tirai jendela")
        )
    )
)
