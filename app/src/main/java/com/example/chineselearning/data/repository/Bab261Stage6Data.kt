package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 261 - Stage 6: Harga Rumah, Main Ski & Meledak
 * Kosakata: 房价 (fángjià), 滑雪 (huáxuě), 爆炸 (bàozhà)
 */

val bab261Stage6Part1Exercises = listOf(
    Exercise(
        id = "u261_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房价",
        targetPinyin = "fángjià",
        targetTranslation = "harga properti / rumah",
        correctAnswer = "harga properti / rumah",
        audioToSpeak = "房价",
        pictureOptions = listOf(
            PictureOption("u261_s6_p1_p1_1", "harga properti / rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u261_s6_p1_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u261_s6_p1_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u261_s6_p1_p1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u261_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑雪",
        targetPinyin = "huáxuě",
        targetTranslation = "bermain ski",
        correctAnswer = "bermain ski",
        audioToSpeak = "滑雪",
        pictureOptions = listOf(
            PictureOption("u261_s6_p1_p2_1", "bermain ski", "", R.drawable.art_sport_soccer, true),
            PictureOption("u261_s6_p1_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u261_s6_p1_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u261_s6_p1_p2_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u261_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s6_p1_q3_1", "房价", "fángjià", "harga properti / rumah"),
            MatchPairItem("u261_s6_p1_q3_2", "滑雪", "huáxuě", "bermain ski"),
            MatchPairItem("u261_s6_p1_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s6_p1_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga properti / rumah",
        sentenceWithBlank = "房价 (________)",
        targetHanzi = "房价",
        targetPinyin = "fángjià",
        correctAnswer = "fangjia",
        keyboardKeys = listOf("f", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "房价"
    ),
    Exercise(
        id = "u261_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain ski",
        sentenceWithBlank = "滑雪 (________)",
        targetHanzi = "滑雪",
        targetPinyin = "huáxuě",
        correctAnswer = "huaxue",
        keyboardKeys = listOf("h", "u", "a", "x", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "滑雪"
    ),
    Exercise(
        id = "u261_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 市区 的 房价 趋于 平稳 没怎么 涨",
        targetPinyin = "Zuìjìn shìqū de fángjià qūyú píngwěn méizěnme zhǎng",
        targetTranslation = "Belakangan harga rumah di pusat kota cenderung stabil.",
        options = listOf(
            "Belakangan harga rumah di pusat kota cenderung stabil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belakangan harga rumah di pusat kota cenderung stabil.",
        audioToSpeak = "最近市区的房价趋于平稳没怎么涨。"
    ),
    Exercise(
        id = "u261_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天我 计划 和 朋友 去 东北 滑雪 度假",
        targetPinyin = "Dōngtiānwǒ jìhuà hé péngyou qù Dōngběi huáxuě dùjià",
        targetTranslation = "Musim dingin saya berencana liburan main ski ke timur laut bersama teman.",
        options = listOf(
            "Musim dingin saya berencana liburan main ski ke timur laut bersama teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin saya berencana liburan main ski ke timur laut bersama teman.",
        audioToSpeak = "冬天我计划和朋友去东北滑雪度假。"
    ),
    Exercise(
        id = "u261_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "最近 市区 的 房价 趋于 平稳 没怎么 涨",
        targetPinyin = "Zuìjìn shìqū de fángjià qūyú píngwěn méizěnme zhǎng",
        targetTranslation = "Belakangan harga rumah di pusat kota cenderung stabil.",
        sentenceWithBlank = "Belakangan harga rumah di pusat kota cenderung stabil. (arti 房价 = ________)",
        options = listOf("harga properti", "konsep", "alur pemikiran", "membayangkan"),
        correctAnswer = "harga properti",
        audioToSpeak = "最近市区的房价趋于平稳没怎么涨。"
    ),
    Exercise(
        id = "u261_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belakangan harga rumah di pusat kota cenderung stabil.",
        targetHanzi = "最近 市区 的 房价 趋于 平稳 没怎么 涨",
        targetPinyin = "Zuìjìn shìqū de fángjià qūyú píngwěn méizěnme zhǎng",
        wordChips = listOf("最近:Zuìjìn", "市区:shìqū", "的:de", "房价:fángjià", "趋于:qūyú", "平稳:píngwěn", "没怎么:méizěnme", "涨:zhǎng"),
        correctAnswer = "最近,市区,的,房价,趋于,平稳,没怎么,涨",
        illustrationRes = 0,
        audioToSpeak = "最近市区的房价趋于平稳没怎么涨。"
    ),
    Exercise(
        id = "u261_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim dingin saya berencana liburan main ski ke timur laut bersama teman.",
        targetHanzi = "冬天我 计划 和 朋友 去 东北 滑雪 度假",
        targetPinyin = "Dōngtiānwǒ jìhuà hé péngyou qù Dōngběi huáxuě dùjià",
        wordChips = listOf("冬天我:Dōngtiānwǒ", "计划:jìhuà", "和:hé", "朋友:péngyou", "去:qù", "东北:Dōngběi", "滑雪:huáxuě", "度假:dùjià"),
        correctAnswer = "冬天我,计划,和,朋友,去,东北,滑雪,度假",
        audioToSpeak = "冬天我计划和朋友去东北滑雪度假。"
    )
)

val bab261Stage6Part2Exercises = listOf(
    Exercise(
        id = "u261_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑雪",
        targetPinyin = "huáxuě",
        targetTranslation = "bermain ski",
        correctAnswer = "bermain ski",
        audioToSpeak = "滑雪",
        pictureOptions = listOf(
            PictureOption("u261_s6_p2_p1_1", "bermain ski", "", R.drawable.art_sport_soccer, true),
            PictureOption("u261_s6_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u261_s6_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u261_s6_p2_p1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u261_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爆炸",
        targetPinyin = "bàozhà",
        targetTranslation = "meledak / ledakan",
        correctAnswer = "meledak / ledakan",
        audioToSpeak = "爆炸",
        pictureOptions = listOf(
            PictureOption("u261_s6_p2_p2_1", "meledak / ledakan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u261_s6_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u261_s6_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u261_s6_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u261_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s6_p2_q3_1", "滑雪", "huáxuě", "bermain ski"),
            MatchPairItem("u261_s6_p2_q3_2", "爆炸", "bàozhà", "meledak / ledakan"),
            MatchPairItem("u261_s6_p2_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s6_p2_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain ski",
        sentenceWithBlank = "滑雪 (________)",
        targetHanzi = "滑雪",
        targetPinyin = "huáxuě",
        correctAnswer = "huaxue",
        keyboardKeys = listOf("h", "u", "a", "x", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "滑雪"
    ),
    Exercise(
        id = "u261_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meledak / ledakan",
        sentenceWithBlank = "爆炸 (________)",
        targetHanzi = "爆炸",
        targetPinyin = "bàozhà",
        correctAnswer = "baozha",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "e", "i", "u", "d", "g", "j", "l"),
        audioToSpeak = "爆炸"
    ),
    Exercise(
        id = "u261_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "信息 爆炸的 时代 我们 要 学会 辨别 真假",
        targetPinyin = "Xìnxī bàozhàde shídài wǒmen yào xuéhuì biànbié zhēnjiǎ",
        targetTranslation = "Di era ledakan informasi, kita harus pintar memilah benar dan salah.",
        options = listOf(
            "Di era ledakan informasi, kita harus pintar memilah benar dan salah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di era ledakan informasi, kita harus pintar memilah benar dan salah.",
        audioToSpeak = "信息爆炸的时代我们要学会辨别真假。"
    ),
    Exercise(
        id = "u261_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "第一次 滑雪 虽然 摔了几跤 但 非常 开心",
        targetPinyin = "Dìyīcì huáxuě suīrán shuāilejǐjiāo dàn fēicháng kāixīn",
        targetTranslation = "Pertama kali main ski meski jatuh beberapa kali tapi sangat seru.",
        options = listOf(
            "Pertama kali main ski meski jatuh beberapa kali tapi sangat seru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertama kali main ski meski jatuh beberapa kali tapi sangat seru.",
        audioToSpeak = "第一次滑雪虽然摔了几跤但非常开心。"
    ),
    Exercise(
        id = "u261_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "信息 爆炸的 时代 我们 要 学会 辨别 真假",
        targetPinyin = "Xìnxī bàozhàde shídài wǒmen yào xuéhuì biànbié zhēnjiǎ",
        targetTranslation = "Di era ledakan informasi, kita harus pintar memilah benar dan salah.",
        sentenceWithBlank = "Di era ledakan informasi, kita harus pintar memilah benar dan salah. (arti 滑雪 = ________)",
        options = listOf("bermain ski", "konsep", "alur pemikiran", "membayangkan"),
        correctAnswer = "bermain ski",
        audioToSpeak = "信息爆炸的时代我们要学会辨别真假。"
    ),
    Exercise(
        id = "u261_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di era ledakan informasi, kita harus pintar memilah benar dan salah.",
        targetHanzi = "信息 爆炸的 时代 我们 要 学会 辨别 真假",
        targetPinyin = "Xìnxī bàozhàde shídài wǒmen yào xuéhuì biànbié zhēnjiǎ",
        wordChips = listOf("信息:Xìnxī", "爆炸的:bàozhàde", "时代:shídài", "我们:wǒmen", "要:yào", "学会:xuéhuì", "辨别:biànbié", "真假:zhēnjiǎ"),
        correctAnswer = "信息,爆炸的,时代,我们,要,学会,辨别,真假",
        illustrationRes = 0,
        audioToSpeak = "信息爆炸的时代我们要学会辨别真假。"
    ),
    Exercise(
        id = "u261_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pertama kali main ski meski jatuh beberapa kali tapi sangat seru.",
        targetHanzi = "第一次 滑雪 虽然 摔了几跤 但 非常 开心",
        targetPinyin = "Dìyīcì huáxuě suīrán shuāilejǐjiāo dàn fēicháng kāixīn",
        wordChips = listOf("第一次:Dìyīcì", "滑雪:huáxuě", "虽然:suīrán", "摔了几跤:shuāilejǐjiāo", "但:dàn", "非常:fēicháng", "开心:kāixīn"),
        correctAnswer = "第一次,滑雪,虽然,摔了几跤,但,非常,开心",
        audioToSpeak = "第一次滑雪虽然摔了几跤但非常开心。"
    )
)
