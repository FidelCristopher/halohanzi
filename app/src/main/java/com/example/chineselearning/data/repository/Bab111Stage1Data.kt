package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 111 (NEW HSK 5) - STAGE 1: Percintaan, Pernikahan & Dinamika Keluarga
// =========================================================================

val bab111Stage1Part1Exercises = listOf(
    Exercise(
        id = "u111_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大妈",
        targetPinyin = "dàmā",
        targetTranslation = "bibi / ibu paruh baya",
        correctAnswer = "bibi / ibu paruh baya",
        audioToSpeak = "大妈",
        pictureOptions = listOf(
            PictureOption("u111_s1_p1_o1_1", "bibi / ibu paruh baya", "", R.drawable.art_rel_aunt, true),
            PictureOption("u111_s1_p1_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u111_s1_p1_o1_3", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u111_s1_p1_o1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u111_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap malam ibu-ibu di perumahan menari senam bersama di lapangan.",
        targetHanzi = "每天 晚上 小区 的 大妈 们 在 广场 跳舞",
        targetPinyin = "Měitiān wǎnshang xiǎoqū de dàmā men zài guǎngchǎng tiàowǔ",
        wordChips = listOf("每天:Měitiān", "晚上:wǎnshang", "小区:xiǎoqū", "的:de", "大妈:dàmā", "们:men", "在:zài", "广场:guǎngchǎng", "跳舞:tiàowǔ"),
        correctAnswer = "每天,晚上,小区,的,大妈,们,在,广场,跳舞",
        audioToSpeak = "每天晚上，小区的大妈们在广场跳舞。"
    ),

    Exercise(
        id = "u111_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s1_p1_m1_1", "大妈", "dàmā", "bibi / ibu paruh baya"),
            MatchPairItem("u111_s1_p1_m1_2", "大爷", "dàye", "paman / kakek"),
            MatchPairItem("u111_s1_p1_m1_3", "广场", "guǎngchǎng", "lapangan / alun-alun"),
            MatchPairItem("u111_s1_p1_m1_4", "下棋", "xiàqí", "bermain catur")
        )
    ),

    Exercise(
        id = "u111_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bibi / ibu paruh baya",
        sentenceWithBlank = "大妈 (________)",
        targetHanzi = "大妈",
        targetPinyin = "dàmā",
        correctAnswer = "dama",
        keyboardKeys = listOf("d", "a", "m", "e", "i", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大妈"
    ),

    Exercise(
        id = "u111_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di bawah pohon taman, beberapa paman tua sedang bermain catur.",
        targetHanzi = "公园 大树 下 几 位 大爷 正在 下棋",
        targetPinyin = "Gōngyuán dàshù xià jǐ wèi dàye zhèngzài xiàqí",
        wordChips = listOf("公园:Gōngyuán", "大树:dàshù", "下:xià", "几:jǐ", "位:wèi", "大爷:dàye", "正在:zhèngzài", "下棋:xiàqí"),
        correctAnswer = "公园,大树,下,几,位,大爷,正在,下棋",
        illustrationRes = 0,
        audioToSpeak = "公园大树下，几位大爷正在下棋。"
    ),

    Exercise(
        id = "u111_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 大爷 去 火车站 应该 怎么 走",
        targetPinyin = "Qǐngwèn dàye qù huǒchēzhàn yīnggāi zěnme zǒu",
        targetTranslation = "Permisi paman, boleh tanya arah menuju stasiun kereta?",
        correctAnswer = "Qǐngwèn dàye qù huǒchēzhàn yīnggāi zěnme zǒu\n请问 大爷 去 火车站 应该 怎么 走",
        options = listOf(
            "Qǐngwèn dàye qù huǒchēzhàn yīnggāi zěnme zǒu\n请问 大爷 去 火车站 应该 怎么 走",
            "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng\n小 朋友 昨天 下午 去 公园 放 风筝",
            "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo\n今天 早上 妈妈 做 了 一 锅 热 面条"
        ),
        audioToSpeak = "请问大爷，去火车站应该怎么走？"
    ),

    Exercise(
        id = "u111_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大爷",
        targetPinyin = "dàye",
        targetTranslation = "paman / kakek",
        correctAnswer = "paman / kakek",
        audioToSpeak = "大爷",
        pictureOptions = listOf(
            PictureOption("u111_s1_p1_o7_1", "paman / kakek", "", R.drawable.art_rel_uncle, true),
            PictureOption("u111_s1_p1_o7_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u111_s1_p1_o7_3", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u111_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u111_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paman / kakek",
        sentenceWithBlank = "大爷 (________)",
        targetHanzi = "大爷",
        targetPinyin = "dàye",
        correctAnswer = "daye",
        keyboardKeys = listOf("d", "a", "y", "e", "i", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大爷"
    ),

    Exercise(
        id = "u111_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bibi tetangga sangat ramah dan sering berbagi kue buatan rumah.",
        targetHanzi = "邻居 大妈 很 热心 常 送 自制 点心",
        targetPinyin = "Línjū dàmā hěn rèxīn cháng sòng zìzhì diǎnxin",
        wordChips = listOf("邻居:Línjū", "大妈:dàmā", "很:hěn", "热心:rèxīn", "常:cháng", "送:sòng", "自制:zìzhì", "点心:diǎnxin"),
        correctAnswer = "邻居,大妈,很,热心,常,送,自制,点心",
        audioToSpeak = "邻居大妈很热心，常送自制点心。"
    ),

    Exercise(
        id = "u111_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s1_p1_m2_1", "大妈", "dàmā", "ibu / bibi"),
            MatchPairItem("u111_s1_p1_m2_2", "大爷", "dàye", "paman / kakek"),
            MatchPairItem("u111_s1_p1_m2_3", "邻居", "línjū", "tetangga"),
            MatchPairItem("u111_s1_p1_m2_4", "点心", "diǎnxin", "kue / camilan")
        )
    )
)

val bab111Stage1Part2Exercises = listOf(
    Exercise(
        id = "u111_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿女",
        targetPinyin = "érnǚ",
        targetTranslation = "putra dan putri",
        correctAnswer = "putra dan putri",
        audioToSpeak = "儿女",
        pictureOptions = listOf(
            PictureOption("u111_s1_p2_o1_1", "putra dan putri", "", R.drawable.art_child_girl, true),
            PictureOption("u111_s1_p2_o1_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u111_s1_p2_o1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u111_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u111_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua selalu mendoakan kesehatan dan kebahagiaan putra-putri mereka.",
        targetHanzi = "父母 总是 希望 儿女 健康 平安 幸福",
        targetPinyin = "Fùmǔ zǒngshì xīwàng érnǚ jiànkāng píng'ān xìngfú",
        wordChips = listOf("父母:Fùmǔ", "总是:zǒngshì", "希望:xīwàng", "儿女:érnǚ", "健康:jiànkāng", "平安:píng'ān", "幸福:xìngfú"),
        correctAnswer = "父母,总是,希望,儿女,健康,平安,幸福",
        audioToSpeak = "父母总是希望儿女健康平安幸福。"
    ),

    Exercise(
        id = "u111_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s1_p2_m1_1", "儿女", "érnǚ", "putra dan putri"),
            MatchPairItem("u111_s1_p2_m1_2", "夫妇", "fūfù", "pasangan suami istri"),
            MatchPairItem("u111_s1_p2_m1_3", "幸福", "xìngfú", "bahagia"),
            MatchPairItem("u111_s1_p2_m1_4", "恩爱", "ēn'ài", "harmonis saling cinta")
        )
    ),

    Exercise(
        id = "u111_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putra dan putri",
        sentenceWithBlank = "儿女 (________)",
        targetHanzi = "儿女",
        targetPinyin = "érnǚ",
        correctAnswer = "ernu",
        keyboardKeys = listOf("e", "r", "n", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "儿女"
    ),

    Exercise(
        id = "u111_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pasangan suami istri muda itu baru saja pindah ke rumah baru.",
        targetHanzi = "这对 年轻 夫妇 刚刚 搬 进 了 新家",
        targetPinyin = "Zhèduì niánqīng fūfù gānggāng bān jìn le xīnjiā",
        wordChips = listOf("这对:Zhèduì", "年轻:niánqīng", "夫妇:fūfù", "刚刚:gānggāng", "搬:bān", "进:jìn", "了:le", "新家:xīnjiā"),
        correctAnswer = "这对,年轻,夫妇,刚刚,搬,进,了,新家",
        illustrationRes = 0,
        audioToSpeak = "这对年轻夫妇刚刚搬进了新家。"
    ),

    Exercise(
        id = "u111_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 对 老 夫妇 经常 一起 在 公园 散步",
        targetPinyin = "Nà duì lǎo fūfù jīngcháng yìqǐ zài gōngyuán sànbù",
        targetTranslation = "Pasangan suami istri lansia itu sering berjalan bersama di taman.",
        correctAnswer = "Nà duì lǎo fūfù jīngcháng yìqǐ zài gōngyuán sànbù\n那 对 老 夫妇 经常 一起 在 公园 散步",
        options = listOf(
            "Nà duì lǎo fūfù jīngcháng yìqǐ zài gōngyuán sànbù\n那 对 老 夫妇 经常 一起 在 公园 散步",
            "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ\n明天 下午 大家 一起 去 超市 买 水果",
            "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě\n昨天 晚上 天气 寒冷 外面 下 了 雪"
        ),
        audioToSpeak = "那对老夫妇经常一起在公园散步。"
    ),

    Exercise(
        id = "u111_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妇",
        targetPinyin = "fūfù",
        targetTranslation = "suami dan istri",
        correctAnswer = "suami dan istri",
        audioToSpeak = "夫妇",
        pictureOptions = listOf(
            PictureOption("u111_s1_p2_o7_1", "suami dan istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u111_s1_p2_o7_2", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u111_s1_p2_o7_3", "roti pagi", "", R.drawable.art_food_bread, false),
            PictureOption("u111_s1_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u111_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suami dan istri",
        sentenceWithBlank = "夫妇 (________)",
        targetHanzi = "夫妇",
        targetPinyin = "fūfù",
        correctAnswer = "fufu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "夫妇"
    ),

    Exercise(
        id = "u111_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebagai anak, kita patut berbakti dan merawat kedua orang tua.",
        targetHanzi = "作为 儿女 我们 应该 孝顺 照顾 父母",
        targetPinyin = "Zuòwéi érnǚ wǒmen yīnggāi xiàoshùn zhàogù fùmǔ",
        wordChips = listOf("作为:Zuòwéi", "儿女:érnǚ", "我们:wǒmen", "应该:yīnggāi", "孝顺:xiàoshùn", "照顾:zhàogù", "父母:fùmǔ"),
        correctAnswer = "作为,儿女,我们,应该,孝顺,照顾,父母",
        audioToSpeak = "作为儿女，我们应该孝顺照顾父母。"
    ),

    Exercise(
        id = "u111_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s1_p2_m2_1", "大妈", "dàmā", "bibi / ibu"),
            MatchPairItem("u111_s1_p2_m2_2", "大爷", "dàye", "paman / kakek"),
            MatchPairItem("u111_s1_p2_m2_3", "儿女", "érnǚ", "putra-putri"),
            MatchPairItem("u111_s1_p2_m2_4", "夫妇", "fūfù", "suami istri")
        )
    )
)
