package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 251 - Stage 6: Sangat Baik, Menengah & Kelembapan
 * Kosakata: 优异 (yōuyì), 中等 (zhōngděng), 湿度 (shīdù)
 */

val bab251Stage6Part1Exercises = listOf(
    Exercise(
        id = "u251_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优异",
        targetPinyin = "yōuyì",
        targetTranslation = "sangat unggul / cemerlang",
        correctAnswer = "sangat unggul / cemerlang",
        audioToSpeak = "优异",
        pictureOptions = listOf(
            PictureOption("u251_s6_p1_p1_1", "sangat unggul / cemerlang", "", R.drawable.art_tour_travel, true),
            PictureOption("u251_s6_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u251_s6_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u251_s6_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u251_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中等",
        targetPinyin = "zhōngděng",
        targetTranslation = "menengah / sedang",
        correctAnswer = "menengah / sedang",
        audioToSpeak = "中等",
        pictureOptions = listOf(
            PictureOption("u251_s6_p1_p2_1", "menengah / sedang", "", R.drawable.art_two_friends, true),
            PictureOption("u251_s6_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u251_s6_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u251_s6_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u251_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s6_p1_q3_1", "优异", "yōuyì", "sangat unggul / cemerlang"),
            MatchPairItem("u251_s6_p1_q3_2", "中等", "zhōngděng", "menengah / sedang"),
            MatchPairItem("u251_s6_p1_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s6_p1_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat unggul / cemerlang",
        sentenceWithBlank = "优异 (________)",
        targetHanzi = "优异",
        targetPinyin = "yōuyì",
        correctAnswer = "youyi",
        keyboardKeys = listOf("y", "o", "u", "i", "a", "e", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "优异"
    ),
    Exercise(
        id = "u251_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menengah / sedang",
        sentenceWithBlank = "中等 (________)",
        targetHanzi = "中等",
        targetPinyin = "zhōngděng",
        correctAnswer = "zhongdeng",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "e", "a", "i", "u", "b", "j"),
        audioToSpeak = "中等"
    ),
    Exercise(
        id = "u251_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 凭借 优异 的 成绩 获得了 奖学金",
        targetPinyin = "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn",
        targetTranslation = "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.",
        options = listOf(
            "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.",
        audioToSpeak = "他凭借优异的成绩获得了奖学金。"
    ),
    Exercise(
        id = "u251_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 餐厅 的 消费 属于 中等 水平",
        targetPinyin = "Zhèjiā cāntīng de xiāofèi shǔyú zhōngděng shuǐpíng",
        targetTranslation = "Harga makanan di restoran ini termasuk tingkat menengah.",
        options = listOf(
            "Harga makanan di restoran ini termasuk tingkat menengah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harga makanan di restoran ini termasuk tingkat menengah.",
        audioToSpeak = "这家餐厅的消费属于中等水平。"
    ),
    Exercise(
        id = "u251_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 凭借 优异 的 成绩 获得了 奖学金",
        targetPinyin = "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn",
        targetTranslation = "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.",
        sentenceWithBlank = "Dia meraih beasiswa berkat prestasi yang sangat cemerlang. (arti 优异 = ________)",
        options = listOf("sangat unggul", "warga negara", "demokrasi", "setara"),
        correctAnswer = "sangat unggul",
        audioToSpeak = "他凭借优异的成绩获得了奖学金。"
    ),
    Exercise(
        id = "u251_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.",
        targetHanzi = "他 凭借 优异 的 成绩 获得了 奖学金",
        targetPinyin = "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn",
        wordChips = listOf("他:Tā", "凭借:píngjiè", "优异:yōuyì", "的:de", "成绩:chéngjì", "获得了:huòdéle", "奖学金:jiǎngxuéjīn"),
        correctAnswer = "他,凭借,优异,的,成绩,获得了,奖学金",
        illustrationRes = 0,
        audioToSpeak = "他凭借优异的成绩获得了奖学金。"
    ),
    Exercise(
        id = "u251_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Harga makanan di restoran ini termasuk tingkat menengah.",
        targetHanzi = "这家 餐厅 的 消费 属于 中等 水平",
        targetPinyin = "Zhèjiā cāntīng de xiāofèi shǔyú zhōngděng shuǐpíng",
        wordChips = listOf("这家:Zhèjiā", "餐厅:cāntīng", "的:de", "消费:xiāofèi", "属于:shǔyú", "中等:zhōngděng", "水平:shuǐpíng"),
        correctAnswer = "这家,餐厅,的,消费,属于,中等,水平",
        audioToSpeak = "这家餐厅的消费属于中等水平。"
    )
)

val bab251Stage6Part2Exercises = listOf(
    Exercise(
        id = "u251_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中等",
        targetPinyin = "zhōngděng",
        targetTranslation = "menengah / sedang",
        correctAnswer = "menengah / sedang",
        audioToSpeak = "中等",
        pictureOptions = listOf(
            PictureOption("u251_s6_p2_p1_1", "menengah / sedang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u251_s6_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u251_s6_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u251_s6_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u251_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "湿度",
        targetPinyin = "shīdù",
        targetTranslation = "kelembapan udara",
        correctAnswer = "kelembapan udara",
        audioToSpeak = "湿度",
        pictureOptions = listOf(
            PictureOption("u251_s6_p2_p2_1", "kelembapan udara", "", R.drawable.art_work_clipboard, true),
            PictureOption("u251_s6_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u251_s6_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u251_s6_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u251_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s6_p2_q3_1", "中等", "zhōngděng", "menengah / sedang"),
            MatchPairItem("u251_s6_p2_q3_2", "湿度", "shīdù", "kelembapan udara"),
            MatchPairItem("u251_s6_p2_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s6_p2_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menengah / sedang",
        sentenceWithBlank = "中等 (________)",
        targetHanzi = "中等",
        targetPinyin = "zhōngděng",
        correctAnswer = "zhongdeng",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "e", "a", "i", "u", "b", "j"),
        audioToSpeak = "中等"
    ),
    Exercise(
        id = "u251_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelembapan udara",
        sentenceWithBlank = "湿度 (________)",
        targetHanzi = "湿度",
        targetPinyin = "shīdù",
        correctAnswer = "shidu",
        keyboardKeys = listOf("s", "h", "i", "d", "u", "a", "e", "o", "b", "g", "j", "l"),
        audioToSpeak = "湿度"
    ),
    Exercise(
        id = "u251_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "梅雨 季节 空气 湿度 很大 衣服 难干",
        targetPinyin = "Méiyǔ jìjié kōngqì shīdù hěndà yīfu nángān",
        targetTranslation = "Musim hujan kelembapan udara tinggi sehingga baju sulit kering.",
        options = listOf(
            "Musim hujan kelembapan udara tinggi sehingga baju sulit kering.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim hujan kelembapan udara tinggi sehingga baju sulit kering.",
        audioToSpeak = "梅雨季节空气湿度很大衣服难干。"
    ),
    Exercise(
        id = "u251_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他在 这次 英语 比赛 中 表现 非常 优异",
        targetPinyin = "Tāzài zhècì Yīngyǔ bǐsài zhōng biǎoxiàn fēicháng yōuyì",
        targetTranslation = "Dia tampil sangat cemerlang dalam lomba bahasa Inggris kali ini.",
        options = listOf(
            "Dia tampil sangat cemerlang dalam lomba bahasa Inggris kali ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia tampil sangat cemerlang dalam lomba bahasa Inggris kali ini.",
        audioToSpeak = "他在这次英语比赛中表现非常优异。"
    ),
    Exercise(
        id = "u251_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "梅雨 季节 空气 湿度 很大 衣服 难干",
        targetPinyin = "Méiyǔ jìjié kōngqì shīdù hěndà yīfu nángān",
        targetTranslation = "Musim hujan kelembapan udara tinggi sehingga baju sulit kering.",
        sentenceWithBlank = "Musim hujan kelembapan udara tinggi sehingga baju sulit kering. (arti 中等 = ________)",
        options = listOf("menengah", "warga negara", "demokrasi", "setara"),
        correctAnswer = "menengah",
        audioToSpeak = "梅雨季节空气湿度很大衣服难干。"
    ),
    Exercise(
        id = "u251_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim hujan kelembapan udara tinggi sehingga baju sulit kering.",
        targetHanzi = "梅雨 季节 空气 湿度 很大 衣服 难干",
        targetPinyin = "Méiyǔ jìjié kōngqì shīdù hěndà yīfu nángān",
        wordChips = listOf("梅雨:Méiyǔ", "季节:jìjié", "空气:kōngqì", "湿度:shīdù", "很大:hěndà", "衣服:yīfu", "难干:nángān"),
        correctAnswer = "梅雨,季节,空气,湿度,很大,衣服,难干",
        illustrationRes = 0,
        audioToSpeak = "梅雨季节空气湿度很大衣服难干。"
    ),
    Exercise(
        id = "u251_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia tampil sangat cemerlang dalam lomba bahasa Inggris kali ini.",
        targetHanzi = "他在 这次 英语 比赛 中 表现 非常 优异",
        targetPinyin = "Tāzài zhècì Yīngyǔ bǐsài zhōng biǎoxiàn fēicháng yōuyì",
        wordChips = listOf("他在:Tāzài", "这次:zhècì", "英语:Yīngyǔ", "比赛:bǐsài", "中:zhōng", "表现:biǎoxiàn", "非常:fēicháng", "优异:yōuyì"),
        correctAnswer = "他在,这次,英语,比赛,中,表现,非常,优异",
        audioToSpeak = "他在这次英语比赛中表现非常优异。"
    )
)
