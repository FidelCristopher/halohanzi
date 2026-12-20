package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage2Part1Exercises = listOf(
    Exercise(
        id = "u90_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亮",
        targetPinyin = "liàng",
        targetTranslation = "cerah / terang",
        correctAnswer = "cerah / terang",
        audioToSpeak = "亮",
        pictureOptions = listOf(
            PictureOption("u90_s2_p1_opt1_1", "cerah / terang", "", R.drawable.art_weather_sunny, true),
            PictureOption("u90_s2_p1_opt1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u90_s2_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u90_s2_p1_opt1_4", "renang", "", R.drawable.art_sport_swim, false)
        )
    ),

    Exercise(
        id = "u90_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warna baju ini cerah sekali dan sangat cocok dipadukan dengan celana putih.",
        targetHanzi = "这 件 衣服 颜色 很 亮 ， 搭配 白 裤子 很 好看 。",
        targetPinyin = "Zhè jiàn yīfu yánsè hěn liàng , dāpèi bái kùzi hěn hǎokàn .",
        wordChips = listOf("这:Zhè", "件:jiàn", "衣服:yīfu", "颜色:yánsè", "很:hěn", "亮:liàng", "，:,", "搭配:dāpèi", "白:bái", "裤子:kùzi", "很:hěn", "好看:hǎokàn", "。:."),
        correctAnswer = "这,件,衣服,颜色,很,亮,，,搭配,白,裤子,很,好看,。",
        audioToSpeak = "这件衣服颜色很亮，搭配白裤子很好看。"
    ),

    Exercise(
        id = "u90_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s2_p1_m3_1", "亮", "liàng", "cerah / bersinar"),
            MatchPairItem("u90_s2_p1_m3_2", "毛衣", "máoyī", "sweter wol"),
            MatchPairItem("u90_s2_p1_m3_3", "大小", "dàxiǎo", "ukuran"),
            MatchPairItem("u90_s2_p1_m3_4", "正好", "zhènghǎo", "pas sekali")
        )
    ),

    Exercise(
        id = "u90_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerah / terang",
        sentenceWithBlank = "亮 (________)",
        targetHanzi = "亮",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "亮"
    ),

    Exercise(
        id = "u90_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sweter wol yang dirajut ibu ini ukurannya pas sekali dan hangat.",
        targetHanzi = "妈妈 织 的 这 件 毛衣 大小 正好 ， 很 暖和 。",
        targetPinyin = "Māma zhī de zhè jiàn máoyī dàxiǎo zhènghǎo , hěn nuǎnhuo .",
        wordChips = listOf("妈妈:Māma", "织:zhī", "的:de", "这:zhè", "件:jiàn", "毛衣:máoyī", "大小:dàxiǎo", "正好:zhènghǎo", "，:,", "很:hěn", "暖和:nuǎnhuo", "。:."),
        correctAnswer = "妈妈,织,的,这,件,毛衣,大小,正好,，,很,暖和,。",
        illustrationRes = 0,
        audioToSpeak = "妈妈织的这件毛衣大小正好，很暖和。"
    ),

    Exercise(
        id = "u90_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 天 刚 亮 ， 爷爷 就 起床 去 公园 散步 了 。",
        targetPinyin = "Zǎoshang tiān gāng liàng , yéye jiù qǐchuáng qù gōngyuán sànbù le .",
        targetTranslation = "Pagi hari begitu langit mulai terang, kakek langsung bangun pergi jalan santai di taman.",
        correctAnswer = "Zǎoshang tiān gāng liàng , yéye jiù qǐchuáng qù gōngyuán sànbù le .\n早上 天 刚 亮 ， 爷爷 就 起床 去 公园 散步 了 。",
        options = listOf(
            "Zǎoshang tiān gāng liàng , yéye jiù qǐchuáng qù gōngyuán sànbù le .\n早上 天 刚 亮 ， 爷爷 就 起床 去 公园 散步 了 。",
            "Zhè běn lìshǐ shū jièshào le gǔdài de jiànzhù yìshù .\n这 本 历史 书 介绍 了 古代 的 建筑 艺术 。",
            "Wǒ zài túshūguǎn jiè le sān běn hànyǔ yuèdú kèběn .\n我 在 图书馆 借 了 三 本 汉语 阅读 课本 。"
        ),
        audioToSpeak = "早上天刚亮，爷爷就起床去公园散步了。"
    ),

    Exercise(
        id = "u90_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛衣",
        targetPinyin = "máoyī",
        targetTranslation = "sweter wol",
        correctAnswer = "sweter wol",
        audioToSpeak = "毛衣",
        pictureOptions = listOf(
            PictureOption("u90_s2_p1_opt7_1", "sweter wol", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u90_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u90_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u90_s2_p1_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u90_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sweter wol",
        sentenceWithBlank = "毛衣 (________)",
        targetHanzi = "毛衣",
        targetPinyin = "máoyī",
        correctAnswer = "maoyi",
        keyboardKeys = listOf("m", "a", "o", "y", "i", "e", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "毛衣"
    ),

    Exercise(
        id = "u90_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca mulai mendingin, kenakan sweter hangat di dalam jaket.",
        targetHanzi = "天气 变 冷 了 ， 记得 在 外套 里面 穿 毛衣 。",
        targetPinyin = "Tiānqì biàn lěng le , jìde zài wàitào lǐmiàn chuān máoyī .",
        wordChips = listOf("天气:Tiānqì", "变:biàn", "冷:lěng", "了:le", "，:,", "记得:jìde", "在:zài", "外套:wàitào", "里面:lǐmiàn", "穿:chuān", "毛衣:máoyī", "。:."),
        correctAnswer = "天气,变,冷,了,，,记得,在,外套,里面,穿,毛衣,。",
        audioToSpeak = "天气变冷了，记得在外套里面穿毛衣。"
    ),

    Exercise(
        id = "u90_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s2_p1_m10_1", "亮", "liàng", "terang benderang"),
            MatchPairItem("u90_s2_p1_m10_2", "毛衣", "máoyī", "baju hangat wol"),
            MatchPairItem("u90_s2_p1_m10_3", "穿", "chuān", "memakai pakaian"),
            MatchPairItem("u90_s2_p1_m10_4", "暖和", "nuǎnhuo", "hangat")
        )
    )
)

val bab90Stage2Part2Exercises = listOf(
    Exercise(
        id = "u90_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帽子",
        targetPinyin = "màozi",
        targetTranslation = "topi",
        correctAnswer = "topi",
        audioToSpeak = "帽子",
        pictureOptions = listOf(
            PictureOption("u90_s2_p2_opt1_1", "topi", "", R.drawable.art_cloth_coat, true),
            PictureOption("u90_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u90_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u90_s2_p2_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u90_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Topi putih ini warnanya sangat serasi dengan mantel biru milikmu.",
        targetHanzi = "这 顶 白 帽子 和 你 的 蓝 外套 很 搭配 。",
        targetPinyin = "Zhè dǐng bái màozi hé nǐ de lán wàitào hěn dāpèi .",
        wordChips = listOf("这:Zhè", "顶:dǐng", "白:bái", "帽子:màozi", "和:hé", "你:nǐ", "的:de", "蓝:lán", "外套:wàitào", "很:hěn", "搭配:dāpèi", "。:."),
        correctAnswer = "这,顶,白,帽子,和,你,的,蓝,外套,很,搭配,。",
        audioToSpeak = "这顶白帽子和你的蓝外套很搭配。"
    ),

    Exercise(
        id = "u90_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s2_p2_m3_1", "帽子", "màozi", "topi"),
            MatchPairItem("u90_s2_p2_m3_2", "美", "měi", "cantik / indah"),
            MatchPairItem("u90_s2_p2_m3_3", "顶", "dǐng", "satuan topi"),
            MatchPairItem("u90_s2_p2_m3_4", "裙子", "qúnzi", "rok / gaun")
        )
    ),

    Exercise(
        id = "u90_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "topi",
        sentenceWithBlank = "帽子 (________)",
        targetHanzi = "帽子",
        targetPinyin = "màozi",
        correctAnswer = "maozi",
        keyboardKeys = listOf("m", "a", "o", "z", "i", "e", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "帽子"
    ),

    Exercise(
        id = "u90_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gaun bunga yang dikenakan kakak hari ini terlihat sangat cantik.",
        targetHanzi = "姐姐 今天 穿 这 条 花 裙子 显得 真 美 。",
        targetPinyin = "Jiějie jīntiān chuān zhè tiáo huā qúnzi xiǎnde zhēn měi .",
        wordChips = listOf("姐姐:Jiějie", "今天:jīntiān", "穿:chuān", "这:zhè", "条:tiáo", "花:huā", "裙子:qúnzi", "显得:xiǎnde", "真:zhēn", "美:měi", "。:."),
        correctAnswer = "姐姐,今天,穿,这,条,花,裙子,显得,真,美,。",
        illustrationRes = 0,
        audioToSpeak = "姐姐今天穿这条花裙子显得真美。"
    ),

    Exercise(
        id = "u90_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 太阳 晒 ， 出门 戴 顶 帽子 可以 防晒 。",
        targetPinyin = "Xiàtiān tàiyáng shài , chūmén dài dǐng màozi kěyǐ fángshài .",
        targetTranslation = "Musim panas matahari terik, memakai topi saat keluar dapat melindungi dari sinar matahari.",
        correctAnswer = "Xiàtiān tàiyáng shài , chūmén dài dǐng màozi kěyǐ fángshài .\n夏天 太阳 晒 ， 出门 戴 顶 帽子 可以 防晒 。",
        options = listOf(
            "Xiàtiān tàiyáng shài , chūmén dài dǐng màozi kěyǐ fángshài .\n夏天 太阳 晒 ， 出门 戴 顶 帽子 可以 防晒 。",
            "Zhè běn xiǎoshuō de gùshi qíngjié fēicháng gǎnrén dòngtīng .\n这 本 小说 的 故事 情节 非常 感人 动听 。",
            "Míngtiān xiàwǔ wǒmen qù shāngchǎng mǎi xīn zhuōzi hé yǐzi .\n明天 下午 我们 去 商场 买 新 桌子 和 椅子 。"
        ),
        audioToSpeak = "夏天太阳晒，出门戴顶帽子可以防晒。"
    ),

    Exercise(
        id = "u90_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美",
        targetPinyin = "měi",
        targetTranslation = "cantik / indah",
        correctAnswer = "cantik / indah",
        audioToSpeak = "美",
        pictureOptions = listOf(
            PictureOption("u90_s2_p2_opt7_1", "cantik / indah", "", R.drawable.art_cloth_skirt, true),
            PictureOption("u90_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u90_s2_p2_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u90_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u90_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cantik / indah",
        sentenceWithBlank = "美 (________)",
        targetHanzi = "美",
        targetPinyin = "měi",
        correctAnswer = "mei",
        keyboardKeys = listOf("m", "e", "i", "a", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "美"
    ),

    Exercise(
        id = "u90_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keindahan sejati tidak hanya pada penampilan luar, melainkan juga ketulusan hati.",
        targetHanzi = "真正 的 美 不仅 在 外表 ， 更 在于 内心 。",
        targetPinyin = "Zhēnzhèng de měi bùjǐn zài wàibiǎo , gèng zàiyú nèixīn .",
        wordChips = listOf("真正:Zhēnzhèng", "的:de", "美:měi", "不仅:bùjǐn", "在:zài", "外表:wàibiǎo", "，:,", "更:gèng", "在于:zàiyú", "内心:nèixīn", "。:."),
        correctAnswer = "真正,的,美,不仅,在,外表,，,更,在于,内心,。",
        audioToSpeak = "真正的美不仅在外表，更在于内心。"
    ),

    Exercise(
        id = "u90_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s2_p2_m10_1", "帽子", "màozi", "topi kepala"),
            MatchPairItem("u90_s2_p2_m10_2", "美", "měi", "elok / cantik"),
            MatchPairItem("u90_s2_p2_m10_3", "外表", "wàibiǎo", "penampilan luar"),
            MatchPairItem("u90_s2_p2_m10_4", "防晒", "fángshài", "pelindung matahari")
        )
    )
)
