package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage1Part1Exercises = listOf(
    Exercise(
        id = "u83_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白酒",
        targetPinyin = "báijiǔ",
        targetTranslation = "arak putih tradisional",
        correctAnswer = "arak putih tradisional",
        audioToSpeak = "白酒",
        pictureOptions = listOf(
            PictureOption("u83_s1_p1_opt1_1", "arak putih tradisional", "", R.drawable.art_food_cup, true),
            PictureOption("u83_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u83_s1_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u83_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u83_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat makan malam perayaan, kakek mencicipi sedikit arak putih khas lokal.",
        targetHanzi = "晚宴 上 ， 爷爷 品尝 了 一点 当地 白酒 。",
        targetPinyin = "Wǎnyàn shàng , yéye pǐncháng le yìdiǎn dāngdì báijiǔ .",
        wordChips = listOf("晚宴:Wǎnyàn", "上:shàng", "，:,", "爷爷:yéye", "品尝:pǐncháng", "了:le", "一点:yìdiǎn", "当地:dāngdì", "白酒:báijiǔ", "。:."),
        correctAnswer = "晚宴,上,，,爷爷,品尝,了,一点,当地,白酒,。",
        audioToSpeak = "晚宴上，爷爷品尝了一点当地白酒。"
    ),

    Exercise(
        id = "u83_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s1_p1_m3_1", "白酒", "báijiǔ", "arak putih tradisional"),
            MatchPairItem("u83_s1_p1_m3_2", "参观", "cānguān", "mengunjungi / tur"),
            MatchPairItem("u83_s1_p1_m3_3", "博物馆", "bówùguǎn", "museum"),
            MatchPairItem("u83_s1_p1_m3_4", "值得", "zhídé", "layak / pantas")
        )
    ),

    Exercise(
        id = "u83_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arak putih tradisional",
        sentenceWithBlank = "白酒 (________)",
        targetHanzi = "白酒",
        targetPinyin = "báijiǔ",
        correctAnswer = "baijiu",
        keyboardKeys = listOf("b", "a", "i", "j", "u", "e", "o", "n", "g", "c", "d", "h"),
        audioToSpeak = "白酒"
    ),

    Exercise(
        id = "u83_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Museum sejarah ini sangat layak untuk dikunjungi.",
        targetHanzi = "这座 历史 博物馆 非常 值得 一 去 参观 。",
        targetPinyin = "Zhèzuò lìshǐ bówùguǎn fēicháng zhídé yí qù cānguān .",
        wordChips = listOf("这座:Zhèzuò", "历史:lìshǐ", "博物馆:bówùguǎn", "非常:fēicháng", "值得:zhídé", "一:yí", "去:qù", "参观:cānguān", "。:."),
        correctAnswer = "这座,历史,博物馆,非常,值得,一,去,参观,。",
        illustrationRes = 0,
        audioToSpeak = "这座历史博物馆非常值得一去参观。"
    ),

    Exercise(
        id = "u83_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去年 去 北京 参观 过 古老 的 故宫 。",
        targetPinyin = "Wǒ qùnián qù Běijīng cānguān guo gǔlǎo de Gùgōng .",
        targetTranslation = "Tahun lalu saya pernah pergi ke Beijing mengunjungi Kota Terlarang yang kuno.",
        correctAnswer = "Wǒ qùnián qù Běijīng cānguān guo gǔlǎo de Gùgōng .\n我 去年 去 北京 参观 过 古老 的 故宫 。",
        options = listOf(
            "Wǒ qùnián qù Běijīng cānguān guo gǔlǎo de Gùgōng .\n我 去年 去 北京 参观 过 古老 的 故宫 。",
            "Jīntiān wǎnshang wǒmen zài jiā yìqǐ kàn diànshì .\n今天 晚上 我们 在 家 一起 看 电视 。",
            "Tā měitiān zǎoshang dōu qù gōngyuán liànxí tàijíquán .\n他 每天 早上 都 去 公园 练习 太极拳 。"
        ),
        audioToSpeak = "我去年去北京参观过古老的故宫。"
    ),

    Exercise(
        id = "u83_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参观",
        targetPinyin = "cānguān",
        targetTranslation = "mengunjungi / tur",
        correctAnswer = "mengunjungi / tur",
        audioToSpeak = "参观",
        pictureOptions = listOf(
            PictureOption("u83_s1_p1_opt7_1", "mengunjungi / tur", "", R.drawable.art_edu_school, true),
            PictureOption("u83_s1_p1_opt7_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u83_s1_p1_opt7_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u83_s1_p1_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u83_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengunjungi / tur",
        sentenceWithBlank = "参观 (________)",
        targetHanzi = "参观",
        targetPinyin = "cānguān",
        correctAnswer = "canguan",
        keyboardKeys = listOf("c", "a", "n", "g", "u", "e", "i", "o", "b", "d", "h", "k"),
        audioToSpeak = "参观"
    ),

    Exercise(
        id = "u83_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah membeli dua botol arak putih terkenal sebagai oleh-oleh.",
        targetHanzi = "爸爸 买 了 两 瓶 当地 著名 的 白酒 。",
        targetPinyin = "Bàba mǎi le liǎng píng dāngdì zhùmíng de báijiǔ .",
        wordChips = listOf("爸爸:Bàba", "买:mǎi", "了:le", "两:liǎng", "瓶:píng", "当地:dāngdì", "著名:zhùmíng", "的:de", "白酒:báijiǔ", "。:."),
        correctAnswer = "爸爸,买,了,两,瓶,当地,著名,的,白酒,。",
        audioToSpeak = "爸爸买了两瓶当地著名的白酒。"
    ),

    Exercise(
        id = "u83_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s1_p1_m10_1", "白酒", "báijiǔ", "arak putih"),
            MatchPairItem("u83_s1_p1_m10_2", "参观", "cānguān", "berkunjung / tur"),
            MatchPairItem("u83_s1_p1_m10_3", "古老", "gǔlǎo", "kuno / bersejarah"),
            MatchPairItem("u83_s1_p1_m10_4", "当地", "dāngdì", "setempat / lokal")
        )
    )
)

val bab83Stage1Part2Exercises = listOf(
    Exercise(
        id = "u83_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大厅",
        targetPinyin = "dàtīng",
        targetTranslation = "lobi / aula",
        correctAnswer = "lobi / aula",
        audioToSpeak = "大厅",
        pictureOptions = listOf(
            PictureOption("u83_s1_p2_opt1_1", "lobi / aula", "", R.drawable.art_tour_hotel, true),
            PictureOption("u83_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u83_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u83_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u83_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berkumpul di lobi hotel pada pukul delapan pagi.",
        targetHanzi = "我们 早上 八点 在 酒店 大厅 集合 。",
        targetPinyin = "Wǒmen zǎoshang bādiǎn zài jiǔdiàn dàtīng jíhé .",
        wordChips = listOf("我们:Wǒmen", "早上:zǎoshang", "八点:bādiǎn", "在:zài", "酒店:jiǔdiàn", "大厅:dàtīng", "集合:jíhé", "。:."),
        correctAnswer = "我们,早上,八点,在,酒店,大厅,集合,。",
        audioToSpeak = "我们早上八点在酒店大厅集合。"
    ),

    Exercise(
        id = "u83_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s1_p2_m3_1", "大厅", "dàtīng", "lobi / aula"),
            MatchPairItem("u83_s1_p2_m3_2", "导游", "dǎoyóu", "pemandu wisata"),
            MatchPairItem("u83_s1_p2_m3_3", "集合", "jíhé", "berkumpul"),
            MatchPairItem("u83_s1_p2_m3_4", "讲解", "jiǎngjiě", "menjelaskan")
        )
    ),

    Exercise(
        id = "u83_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lobi / aula",
        sentenceWithBlank = "大厅 (________)",
        targetHanzi = "大厅",
        targetPinyin = "dàtīng",
        correctAnswer = "dating",
        keyboardKeys = listOf("d", "a", "t", "i", "n", "g", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "大厅"
    ),

    Exercise(
        id = "u83_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandu wisata dengan ramah menjelaskan sejarah kota kuno ini kepada kami.",
        targetHanzi = "导游 热情 地 给 我们 讲解 古城 历史 。",
        targetPinyin = "Dǎoyóu rèqíng de gěi wǒmen jiǎngjiě gǔchéng lìshǐ .",
        wordChips = listOf("导游:Dǎoyóu", "热情:rèqíng", "地:de", "给:gěi", "我们:wǒmen", "讲解:jiǎngjiě", "古城:gǔchéng", "历史:lìshǐ", "。:."),
        correctAnswer = "导游,热情,地,给,我们,讲解,古城,历史,。",
        illustrationRes = 0,
        audioToSpeak = "导游热情地给我们讲解古城历史。"
    ),

    Exercise(
        id = "u83_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 跟着 导游 参观 这 座 宫殿 。",
        targetPinyin = "Qǐng dàjiā gēnzhe dǎoyóu cānguān zhè zuò gōngdiàn .",
        targetTranslation = "Harap semuanya mengikuti pemandu wisata berkeliling istana ini.",
        correctAnswer = "Qǐng dàjiā gēnzhe dǎoyóu cānguān zhè zuò gōngdiàn .\n请 大家 跟着 导游 参观 这 座 宫殿 。",
        options = listOf(
            "Qǐng dàjiā gēnzhe dǎoyóu cānguān zhè zuò gōngdiàn .\n请 大家 跟着 导游 参观 这 座 宫殿 。",
            "Mèimei xǐhuan zài shūfáng lǐ liànxí máobǐ shūfǎ .\n妹妹 喜欢 在 书房 里 练习 毛笔 书法 。",
            "Wǒmen bān míngtiān shàngwǔ yǒu yì jié tǐyù kè .\n我们 班 明天 上午 有 一 节 体育 课 。"
        ),
        audioToSpeak = "请大家跟着导游参观这座宫殿。"
    ),

    Exercise(
        id = "u83_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导游",
        targetPinyin = "dǎoyóu",
        targetTranslation = "pemandu wisata",
        correctAnswer = "pemandu wisata",
        audioToSpeak = "导游",
        pictureOptions = listOf(
            PictureOption("u83_s1_p2_opt7_1", "pemandu wisata", "", R.drawable.art_work_gentleman, true),
            PictureOption("u83_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u83_s1_p2_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s1_p2_opt7_4", "anak perempuan", "", R.drawable.art_child_girl, false)
        )
    ),

    Exercise(
        id = "u83_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemandu wisata",
        sentenceWithBlank = "导游 (________)",
        targetHanzi = "导游",
        targetPinyin = "dǎoyóu",
        correctAnswer = "daoyou",
        keyboardKeys = listOf("d", "a", "o", "y", "u", "e", "i", "n", "g", "b", "c", "h"),
        audioToSpeak = "导游"
    ),

    Exercise(
        id = "u83_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lobi hotel bintang lima ini sangat luas dan terang.",
        targetHanzi = "这家 酒店 的 大厅 装修 得 非常 宽敞 明亮 。",
        targetPinyin = "Zhèjiā jiǔdiàn de dàtīng zhuāngxiū de fēicháng kuānchǎng míngliàng .",
        wordChips = listOf("这家:Zhèjiā", "酒店:jiǔdiàn", "的:de", "大厅:dàtīng", "装修:zhuāngxiū", "得:de", "非常:fēicháng", "宽敞:kuānchǎng", "明亮:míngliàng", "。:."),
        correctAnswer = "这家,酒店,的,大厅,装修,得,非常,宽敞,明亮,。",
        audioToSpeak = "这家酒店的大厅装修得非常宽敞明亮。"
    ),

    Exercise(
        id = "u83_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s1_p2_m10_1", "大厅", "dàtīng", "aula utama"),
            MatchPairItem("u83_s1_p2_m10_2", "导游", "dǎoyóu", "tour guide"),
            MatchPairItem("u83_s1_p2_m10_3", "宽敞", "kuānchǎng", "luas / lapang"),
            MatchPairItem("u83_s1_p2_m10_4", "古城", "gǔchéng", "kota kuno")
        )
    )
)
