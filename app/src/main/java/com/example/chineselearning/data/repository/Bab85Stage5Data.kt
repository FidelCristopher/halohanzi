package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage5Part1Exercises = listOf(
    Exercise(
        id = "u85_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首都",
        targetPinyin = "shǒudū",
        targetTranslation = "ibu kota",
        correctAnswer = "ibu kota",
        audioToSpeak = "首都",
        pictureOptions = listOf(
            PictureOption("u85_s5_p1_opt1_1", "ibu kota", "", R.drawable.art_work_office, true),
            PictureOption("u85_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u85_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u85_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u85_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beijing adalah ibu kota Tiongkok yang memiliki sejarah ribuan tahun.",
        targetHanzi = "北京 是 中国 的 首都 ， 历史 非常 悠久 。",
        targetPinyin = "Běijīng shì Zhōngguó de shǒudū , lìshǐ fēicháng yōujiǔ .",
        wordChips = listOf("北京:Běijīng", "是:shì", "中国:Zhōngguó", "的:de", "首都:shǒudū", "，:,", "历史:lìshǐ", "非常:fēicháng", "悠久:yōujiǔ", "。:."),
        correctAnswer = "北京,是,中国,的,首都,，,历史,非常,悠久,。",
        audioToSpeak = "北京是中国的首都，历史非常悠久。"
    ),

    Exercise(
        id = "u85_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s5_p1_m3_1", "首都", "shǒudū", "ibu kota"),
            MatchPairItem("u85_s5_p1_m3_2", "图", "tú", "peta / gambar"),
            MatchPairItem("u85_s5_p1_m3_3", "悠久", "yōujiǔ", "bersejarah panjang"),
            MatchPairItem("u85_s5_p1_m3_4", "路线图", "lùxiàntú", "peta rute")
        )
    ),

    Exercise(
        id = "u85_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ibu kota",
        sentenceWithBlank = "首都 (________)",
        targetHanzi = "首都",
        targetPinyin = "shǒudū",
        correctAnswer = "shoudu",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "e", "i", "n", "g", "b", "c"),
        audioToSpeak = "首都"
    ),

    Exercise(
        id = "u85_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lihatlah peta rute MRT ini, kita turun di stasiun depan.",
        targetHanzi = "看 这 张 地铁 路线 图 ， 我们 在 下 站 下车 。",
        targetPinyin = "Kàn zhè zhāng dìtiě lùxiàn tú , wǒmen zài xià zhàn xiàchē .",
        wordChips = listOf("看:Kàn", "这:zhè", "张:zhāng", "地铁:dìtiě", "路线:lùxiàn", "图:tú", "，:,", "我们:wǒmen", "在:zài", "下:xià", "站:zhàn", "下车:xiàchē", "。:."),
        correctAnswer = "看,这,张,地铁,路线,图,，,我们,在,下,站,下车,。",
        illustrationRes = 0,
        audioToSpeak = "看这张地铁路线图，我们在下站下车。"
    ),

    Exercise(
        id = "u85_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雅加达 是 印度尼西亚 充满 活力 的 首都 城市 。",
        targetPinyin = "Yǎjiādá shì Yìndùníxīyà chōngmǎn huólì de shǒudū chéngshì .",
        targetTranslation = "Jakarta adalah kota ibu kota Indonesia yang penuh semangat.",
        correctAnswer = "Yǎjiādá shì Yìndùníxīyà chōngmǎn huólì de shǒudū chéngshì .\n雅加达 是 印度尼西亚 充满 活力 的 首都 城市 。",
        options = listOf(
            "Yǎjiādá shì Yìndùníxīyà chōngmǎn huólì de shǒudū chéngshì .\n雅加达 是 印度尼西亚 充满 活力 的 首都 城市 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 餐厅 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "雅加达是印度尼西亚充满活力的首都城市。"
    ),

    Exercise(
        id = "u85_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图",
        targetPinyin = "tú",
        targetTranslation = "peta / gambar",
        correctAnswer = "peta / gambar",
        audioToSpeak = "图",
        pictureOptions = listOf(
            PictureOption("u85_s5_p1_opt7_1", "peta / gambar", "", R.drawable.art_hobby_painting, true),
            PictureOption("u85_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u85_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u85_s5_p1_opt7_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u85_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peta / gambar",
        sentenceWithBlank = "图 (________)",
        targetHanzi = "图",
        targetPinyin = "tú",
        correctAnswer = "tu",
        keyboardKeys = listOf("t", "u", "a", "e", "i", "o", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "图"
    ),

    Exercise(
        id = "u85_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dinding ruang kelas tergantung sebuah peta topografi Tiongkok.",
        targetHanzi = "教室 墙 上 挂 着 一 张 中国 地形 图 。",
        targetPinyin = "Jiàoshì qiáng shàng guà zhe yì zhāng Zhōngguó dìxíng tú .",
        wordChips = listOf("教室:Jiàoshì", "墙:qiáng", "上:shàng", "挂:guà", "着:zhe", "一:yì", "张:zhāng", "中国:Zhōngguó", "地形:dìxíng", "图:tú", "。:."),
        correctAnswer = "教室,墙,上,挂,着,一,张,中国,地形,图,。",
        audioToSpeak = "教室墙上挂着一张中国地形图。"
    ),

    Exercise(
        id = "u85_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s5_p1_m10_1", "首都", "shǒudū", "ibu kota negara"),
            MatchPairItem("u85_s5_p1_m10_2", "图", "tú", "diagram / gambar"),
            MatchPairItem("u85_s5_p1_m10_3", "活力", "huólì", "semangat / vitalitas"),
            MatchPairItem("u85_s5_p1_m10_4", "世界", "shìjiè", "dunia")
        )
    )
)

val bab85Stage5Part2Exercises = listOf(
    Exercise(
        id = "u85_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西部",
        targetPinyin = "xībù",
        targetTranslation = "bagian barat",
        correctAnswer = "bagian barat",
        audioToSpeak = "西部",
        pictureOptions = listOf(
            PictureOption("u85_s5_p2_opt1_1", "bagian barat", "", R.drawable.art_weather_hot, true),
            PictureOption("u85_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u85_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u85_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u85_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wilayah bagian barat memiliki pegunungan tinggi dan pemandangan gurun yang megah.",
        targetHanzi = "西部 地区 有 壮观 的 高山 和 沙漠 风景 。",
        targetPinyin = "Xībù dìqū yǒu zhuàngguān de gāoshān hé shāmò fēngjǐng .",
        wordChips = listOf("西部:Xībù", "地区:dìqū", "有:yǒu", "壮观:zhuàngguān", "的:de", "高山:gāoshān", "和:hé", "沙漠:shāmò", "风景:fēngjǐng", "。:."),
        correctAnswer = "西部,地区,有,壮观,的,高山,和,沙漠,风景,。",
        audioToSpeak = "西部地区有壮观的高山和沙漠风景。"
    ),

    Exercise(
        id = "u85_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s5_p2_m3_1", "西部", "xībù", "bagian barat"),
            MatchPairItem("u85_s5_p2_m3_2", "中年", "zhōngnián", "usia paruh baya"),
            MatchPairItem("u85_s5_p2_m3_3", "沙漠", "shāmò", "gurun pasir"),
            MatchPairItem("u85_s5_p2_m3_4", "高山", "gāoshān", "gunung tinggi")
        )
    ),

    Exercise(
        id = "u85_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian barat",
        sentenceWithBlank = "西部 (________)",
        targetHanzi = "西部",
        targetPinyin = "xībù",
        correctAnswer = "xibu",
        keyboardKeys = listOf("x", "i", "b", "u", "a", "e", "o", "n", "g", "c", "d", "h"),
        audioToSpeak = "西部"
    ),

    Exercise(
        id = "u85_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak orang usia paruh baya gemar mendaki gunung untuk menjaga kesehatan.",
        targetHanzi = "很多 中年 人 喜欢 周末 爬山 保持 健康 。",
        targetPinyin = "Hěnduō zhōngnián rén xǐhuan zhōumò páshān bǎochí jiànkāng .",
        wordChips = listOf("很多:Hěnduō", "中年:zhōngnián", "人:rén", "喜欢:xǐhuan", "周末:zhōumò", "爬山:páshān", "保持:bǎochí", "健康:jiànkāng", "。:."),
        correctAnswer = "很多,中年,人,喜欢,周末,爬山,保持,健康,。",
        illustrationRes = 0,
        audioToSpeak = "很多中年人喜欢周末爬山保持健康。"
    ),

    Exercise(
        id = "u85_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "国家 正 大力 支持 西部 地区 的 经济 建设 。",
        targetPinyin = "Guójiā zhèng dàlì zhīchí xībù dìqū de jīngjì jiànshè .",
        targetTranslation = "Negara sedang giat mendukung pembangunan ekonomi wilayah bagian barat.",
        correctAnswer = "Guójiā zhèng dàlì zhīchí xībù dìqū de jīngjì jiànshè .\n国家 正 大力 支持 西部 地区 的 经济 建设 。",
        options = listOf(
            "Guójiā zhèng dàlì zhīchí xībù dìqū de jīngjì jiànshè .\n国家 正 大力 支持 西部 地区 的 经济 建设 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "国家正大力支持西部地区的经济建设。"
    ),

    Exercise(
        id = "u85_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中年",
        targetPinyin = "zhōngnián",
        targetTranslation = "paruh baya",
        correctAnswer = "paruh baya",
        audioToSpeak = "中年",
        pictureOptions = listOf(
            PictureOption("u85_s5_p2_opt7_1", "paruh baya", "", R.drawable.art_work_gentleman, true),
            PictureOption("u85_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u85_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u85_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u85_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "usia paruh baya",
        sentenceWithBlank = "中年 (________)",
        targetHanzi = "中年",
        targetPinyin = "zhōngnián",
        correctAnswer = "zhongnian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "i", "a", "e", "u", "b", "c", "d"),
        audioToSpeak = "中年"
    ),

    Exercise(
        id = "u85_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun sudah paruh baya, paman masih penuh semangat menjelajahi pegunungan.",
        targetHanzi = "虽然 已 到 中年 ， 叔叔 依然 热爱 户外 探索 。",
        targetPinyin = "Suīrán yǐ dào zhōngnián , shūshu yīrán rè’ài hùwài tànsuǒ .",
        wordChips = listOf("虽然:Suīrán", "已:yǐ", "到:dào", "中年:zhōngnián", "，:,", "叔叔:shūshu", "依然:yīrán", "热爱:rè’ài", "户外:hùwài", "探索:tànsuǒ", "。:."),
        correctAnswer = "虽然,已,到,中年,，,叔叔,依然,热爱,户外,探索,。",
        audioToSpeak = "虽然已到中年，叔叔依然热爱户外探索。"
    ),

    Exercise(
        id = "u85_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s5_p2_m10_1", "西部", "xībù", "wilayah barat"),
            MatchPairItem("u85_s5_p2_m10_2", "中年", "zhōngnián", "paruh baya"),
            MatchPairItem("u85_s5_p2_m10_3", "建设", "jiànshè", "pembangunan"),
            MatchPairItem("u85_s5_p2_m10_4", "探索", "tànsuǒ", "menjelajahi")
        )
    )
)
