package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 118 (New HSK 5) — Stage 1: 大米, 豆腐, 豆浆, 纷纷
val bab118Stage1Part1Exercises = listOf(
    Exercise(
        id = "u118_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大米",
        targetPinyin = "dàmǐ",
        targetTranslation = "beras",
        correctAnswer = "beras",
        audioToSpeak = "大米",
        pictureOptions = listOf(
            PictureOption("u118_s1_p1_q1_o_1", "beras", "", R.drawable.art_food_rice, true),
            PictureOption("u118_s1_p1_q1_o_2", "mi hangat", "", R.drawable.art_food_noodles, false),
            PictureOption("u118_s1_p1_q1_o_3", "roti tawar", "", R.drawable.art_food_bread, false),
            PictureOption("u118_s1_p1_q1_o_4", "kue manis", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u118_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "豆腐",
        targetPinyin = "dòufu",
        targetTranslation = "tahu",
        correctAnswer = "tahu",
        audioToSpeak = "豆腐",
        pictureOptions = listOf(
            PictureOption("u118_s1_p1_q2_o_1", "tahu", "", R.drawable.art_food_restaurant, true),
            PictureOption("u118_s1_p1_q2_o_2", "teh hijau", "", R.drawable.art_food_tea, false),
            PictureOption("u118_s1_p1_q2_o_3", "air putih", "", R.drawable.art_food_water, false),
            PictureOption("u118_s1_p1_q2_o_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u118_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s1_p1_q3_1", "大米", "dàmǐ", "beras"),
            MatchPairItem("u118_s1_p1_q3_2", "豆腐", "dòufu", "tahu"),
            MatchPairItem("u118_s1_p1_q3_3", "新鲜", "xīnxiān", "segar"),
            MatchPairItem("u118_s1_p1_q3_4", "营养", "yíngyǎng", "bergizi")
        )
    ),

    Exercise(
        id = "u118_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beras",
        sentenceWithBlank = "大米 (________)",
        targetHanzi = "大米",
        targetPinyin = "dàmǐ",
        correctAnswer = "dami",
        keyboardKeys = listOf("d", "a", "m", "i", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大米"
    ),

    Exercise(
        id = "u118_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahu",
        sentenceWithBlank = "豆腐 (________)",
        targetHanzi = "豆腐",
        targetPinyin = "dòufu",
        correctAnswer = "doufu",
        keyboardKeys = listOf("d", "o", "u", "f", "a", "e", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "豆腐"
    ),

    Exercise(
        id = "u118_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 秋天 收获 的 新 大米 煮 出来 特别 香",
        targetPinyin = "Jīnnián qiūtiān shōuhuò de xīn dàmǐ zhǔ chūlái tèbié xiāng",
        targetTranslation = "Beras baru panen musim gugur tahun ini terasa sangat harum saat dimasak.",
        options = listOf(
            "Beras baru panen musim gugur tahun ini terasa sangat harum saat dimasak.",
            "Teh hijau panen musim semi tahun ini terasa sangat segar saat diseduh.",
            "Kopi panggang daerah pegunungan ini terasa sangat nikmat saat pagi hari.",
            "Buah jeruk manis kebun nenek terasa sangat berair saat dimakan dingin."
        ),
        correctAnswer = "Beras baru panen musim gugur tahun ini terasa sangat harum saat dimasak.",
        audioToSpeak = "今年秋天收获的新大米煮出来特别香。"
    ),

    Exercise(
        id = "u118_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "嫩滑 的 豆腐 既 美味 又 富含 植物 蛋白",
        targetPinyin = "Nènhuá de dòufu jì měiwèi yòu fùhán zhíwù dànbái",
        targetTranslation = "Tahu yang lembut tidak hanya lezat tetapi juga kaya protein nabati.",
        options = listOf(
            "Tahu yang lembut tidak hanya lezat tetapi juga kaya protein nabati.",
            "Sup sayuran hijau tidak hanya hangat tetapi juga sangat mudah dibuat.",
            "Roti gandum utuh tidak hanya mengenyangkan tetapi juga baik untuk pencernaan.",
            "Jus buah segar tidak hanya manis tetapi juga kaya vitamin alami."
        ),
        correctAnswer = "Tahu yang lembut tidak hanya lezat tetapi juga kaya protein nabati.",
        audioToSpeak = "嫩滑的豆腐既美味又富含植物蛋白。"
    ),

    Exercise(
        id = "u118_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 在 超市 买 了 一 袋 东北 优质 大米",
        targetPinyin = "Māma zài chāoshì mǎi le yí dài Dōngběi yōuzhì dàmǐ",
        targetTranslation = "Ibu membeli sekantong beras berkualitas dari Timur Laut di supermarket.",
        sentenceWithBlank = "Ibu membeli sekantong ________ berkualitas dari Timur Laut di supermarket.",
        options = listOf("beras", "bensin", "bahan ajar", "selimut"),
        correctAnswer = "beras",
        audioToSpeak = "妈妈在超市买了一袋东北优质大米。"
    ),

    Exercise(
        id = "u118_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sup tahu hangat ini sangat cocok disantap saat cuaca dingin.",
        targetHanzi = "这 碗 豆腐 汤 很 鲜美",
        targetPinyin = "Zhè wǎn dòufu tāng hěn xiānměi",
        wordChips = listOf("这:Zhè", "碗:wǎn", "豆腐:dòufu", "汤:tāng", "很:hěn", "鲜美:xiānměi"),
        correctAnswer = "这,碗,豆腐,汤,很,鲜美",
        illustrationRes = 0,
        audioToSpeak = "这碗豆腐汤很鲜美。"
    ),

    Exercise(
        id = "u118_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beras adalah salah satu bahan pangan paling penting di Asia.",
        targetHanzi = "大米 是 重要 的 粮食 作物",
        targetPinyin = "Dàmǐ shì zhòngyào de liángshi zuòwù",
        wordChips = listOf("大米:Dàmǐ", "是:shì", "重要:zhòngyào", "的:de", "粮食:liángshi", "作物:zuòwù"),
        correctAnswer = "大米,是,重要,的,粮食,作物",
        audioToSpeak = "大米是重要的粮食作物。"
    )
)

val bab118Stage1Part2Exercises = listOf(
    Exercise(
        id = "u118_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "豆浆",
        targetPinyin = "dòujiāng",
        targetTranslation = "susu kedelai",
        correctAnswer = "susu kedelai",
        audioToSpeak = "豆浆",
        pictureOptions = listOf(
            PictureOption("u118_s1_p2_q1_o_1", "susu kedelai", "", R.drawable.art_action_drink, true),
            PictureOption("u118_s1_p2_q1_o_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u118_s1_p2_q1_o_3", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u118_s1_p2_q1_o_4", "mandi pagi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u118_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纷纷",
        targetPinyin = "fēnfēn",
        targetTranslation = "berduyun-duyun / satu per satu",
        correctAnswer = "berduyun-duyun / satu per satu",
        audioToSpeak = "纷纷",
        pictureOptions = listOf(
            PictureOption("u118_s1_p2_q2_o_1", "berduyun-duyun / satu per satu", "", R.drawable.art_two_friends, true),
            PictureOption("u118_s1_p2_q2_o_2", "cuaca bersalju", "", R.drawable.art_weather_snow, false),
            PictureOption("u118_s1_p2_q2_o_3", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u118_s1_p2_q2_o_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u118_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s1_p2_q3_1", "豆浆", "dòujiāng", "susu kedelai"),
            MatchPairItem("u118_s1_p2_q3_2", "纷纷", "fēnfēn", "berduyun-duyun"),
            MatchPairItem("u118_s1_p2_q3_3", "早餐", "zǎocān", "sarapan"),
            MatchPairItem("u118_s1_p2_q3_4", "称赞", "chēngzàn", "memuji")
        )
    ),

    Exercise(
        id = "u118_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "susu kedelai",
        sentenceWithBlank = "豆浆 (________)",
        targetHanzi = "豆浆",
        targetPinyin = "dòujiāng",
        correctAnswer = "doujiang",
        keyboardKeys = listOf("d", "o", "u", "j", "i", "a", "n", "g", "e", "b", "h", "l"),
        audioToSpeak = "豆浆"
    ),

    Exercise(
        id = "u118_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berduyun-duyun / satu per satu",
        sentenceWithBlank = "纷纷 (________)",
        targetHanzi = "纷纷",
        targetPinyin = "fēnfēn",
        correctAnswer = "fenfen",
        keyboardKeys = listOf("f", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "纷纷"
    ),

    Exercise(
        id = "u118_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 早上 喝 一 杯 热 豆浆 既 暖胃 又 健康",
        targetPinyin = "Měitiān zǎoshang hē yì bēi rè dòujiāng jì nuǎnwèi yòu jiànkāng",
        targetTranslation = "Setiap pagi minum segelas susu kedelai hangat menyehatkan sekaligus menghangatkan perut.",
        options = listOf(
            "Setiap pagi minum segelas susu kedelai hangat menyehatkan sekaligus menghangatkan perut.",
            "Setiap sore berlari santai di taman kota menyegarkan pikiran sekaligus tubuh.",
            "Setiap malam membaca buku sejarah memperluas wawasan sekaligus menenangkan hati.",
            "Setiap akhir pekan memasak bersama keluarga mempererat kehangatan rumah tangga."
        ),
        correctAnswer = "Setiap pagi minum segelas susu kedelai hangat menyehatkan sekaligus menghangatkan perut.",
        audioToSpeak = "每天早上喝一杯热豆浆既暖胃又健康。"
    ),

    Exercise(
        id = "u118_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "品尝 完 这 道 新菜 后 大家 纷纷 竖起 大拇指",
        targetPinyin = "Pǐncháng wán zhè dào xīncài hòu dàjiā fēnfēn shùqǐ dàmǔzhǐ",
        targetTranslation = "Setelah mencicipi hidangan baru ini, semua orang satu per satu mengacungkan jempol.",
        options = listOf(
            "Setelah mencicipi hidangan baru ini, semua orang satu per satu mengacungkan jempol.",
            "Setelah menyelesaikan ujian akhir, para siswa bergegas pulang ke rumah.",
            "Setelah menonton pertunjukan musik, penonton bertepuk tangan sangat meriah.",
            "Setelah mendengarkan penjelasan guru, murid mencatat poin penting di buku."
        ),
        correctAnswer = "Setelah mencicipi hidangan baru ini, semua orang satu per satu mengacungkan jempol.",
        audioToSpeak = "品尝完这道新菜后大家纷纷竖起大拇指。"
    ),

    Exercise(
        id = "u118_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早餐 店 现磨 的 豆浆 散发 着 浓郁 香味",
        targetPinyin = "Zǎocān diàn xiànmó de dòujiāng sànfā zhe nóngyù xiāngwèi",
        targetTranslation = "Susu kedelai giling segar di kedai sarapan mengeluarkan aroma harum yang pekat.",
        sentenceWithBlank = "________ giling segar di kedai sarapan mengeluarkan aroma harum yang pekat.",
        options = listOf("Susu kedelai", "Kentang", "Jagung", "Bensin"),
        correctAnswer = "Susu kedelai",
        audioToSpeak = "早餐店现磨的豆浆散发着浓郁香味。"
    ),

    Exercise(
        id = "u118_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Begitu berita baik diumumkan, teman-teman berbondong-bondong memberi selamat.",
        targetHanzi = "大家 纷纷 表示 热烈 祝贺",
        targetPinyin = "Dàjiā fēnfēn biǎoshì rèliè zhùhè",
        wordChips = listOf("大家:Dàjiā", "纷纷:fēnfēn", "表示:biǎoshì", "热烈:rèliè", "祝贺:zhùhè"),
        correctAnswer = "大家,纷纷,表示,热烈,祝贺",
        illustrationRes = 0,
        audioToSpeak = "大家纷纷表示热烈祝贺。"
    ),

    Exercise(
        id = "u118_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka sarapan segelas susu kedelai hangat dan roti.",
        targetHanzi = "我 喜欢 喝 热 豆浆 配 面包",
        targetPinyin = "Wǒ xǐhuan hē rè dòujiāng pèi miànbāo",
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "喝:hē", "热:rè", "豆浆:dòujiāng", "配:pèi", "面包:miànbāo"),
        correctAnswer = "我,喜欢,喝,热,豆浆,配,面包",
        audioToSpeak = "我喜欢喝热豆浆配面包。"
    )
)
