package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 251 - Stage 6: Sangat Baik, Menengah & Kelembapan
 * Kosakata: 优异 (yōuyì), 中等 (zhōngděng), 湿度 (shīdù)
 */

val bab251Stage6Part1Exercises = listOf(
    Exercise(
        id = "u251_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他凭借优异的成绩获得了奖学金",
        targetPinyin = "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn",
        targetTranslation = "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.",
        dialogueSpeakerText = "这家餐厅的消费属于中等水平",
        dialogueSpeakerPinyin = "Zhèjiā cāntīng de xiāofèi shǔyú zhōngděng shuǐpíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("优异:yōuyì", "凭借:píngjiè", "的:de", "他:Tā", "获得了:huòdéle", "奖学金:jiǎngxuéjīn", "成绩:chéngjì"),
        correctAnswer = "他,凭借,优异,的,成绩,获得了,奖学金",
        audioToSpeak = "他凭借优异的成绩获得了奖学金。"
    ),
    Exercise(
        id = "u251_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家餐厅的消费属于中等水平",
        targetPinyin = "Zhèjiā cāntīng de xiāofèi shǔyú zhōngděng shuǐpíng",
        targetTranslation = "Harga makanan di restoran ini termasuk tingkat menengah.",
        dialogueSpeakerText = "他凭借优异的成绩获得了奖学金",
        dialogueSpeakerPinyin = "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这家:Zhèjiā", "中等:zhōngděng", "的:de", "属于:shǔyú", "餐厅:cāntīng", "水平:shuǐpíng", "消费:xiāofèi"),
        correctAnswer = "这家,餐厅,的,消费,属于,中等,水平",
        audioToSpeak = "这家餐厅的消费属于中等水平。"
    ),
    Exercise(
        id = "u251_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他凭借优异的成绩获得了奖学金",
        targetPinyin = "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn",
        targetTranslation = "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.",
        sentenceWithBlank = "____ 凭借 优异 的 成绩 获得了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "奖学金:jiǎngxuéjīn", "优异:yōuyì", "凭借:píngjiè"),
        correctAnswer = "他,奖学金",
        audioToSpeak = "他凭借优异的成绩获得了奖学金。"
    ),
    Exercise(
        id = "u251_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家餐厅的消费属于中等水平",
        targetPinyin = "Zhèjiā cāntīng de xiāofèi shǔyú zhōngděng shuǐpíng",
        targetTranslation = "Harga makanan di restoran ini termasuk tingkat menengah.",
        sentenceWithBlank = "____ 餐厅 的 消费 属于 中等 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "水平:shuǐpíng", "中等:zhōngděng", "的:de"),
        correctAnswer = "这家,水平",
        audioToSpeak = "这家餐厅的消费属于中等水平。"
    ),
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
            PictureOption("u251_s6_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u251_s6_p1_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u251_s6_p1_p1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u251_s6_p1_p1_1", "sangat unggul / cemerlang", "", R.drawable.art_eval_trophy, true)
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
            PictureOption("u251_s6_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u251_s6_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u251_s6_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u251_s6_p1_p2_1", "menengah / sedang", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u251_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s6_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u251_s6_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u251_s6_p1_q3_pc1_opt1", "warga negara", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u251_s6_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u251_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s6_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u251_s6_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u251_s6_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u251_s6_p1_q3_pc2_opt4", "demokrasi", "", R.drawable.art_law_court, true)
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
        sentenceWithBlank = "Arti dari 「优异」 adalah ________.",
        options = listOf("demokrasi", "warga negara", "setara", "sangat unggul"),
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
        wordChips = listOf("优异:yōuyì", "凭借:píngjiè", "的:de", "他:Tā", "获得了:huòdéle", "奖学金:jiǎngxuéjīn", "成绩:chéngjì"),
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
        wordChips = listOf("这家:Zhèjiā", "中等:zhōngděng", "的:de", "属于:shǔyú", "餐厅:cāntīng", "水平:shuǐpíng", "消费:xiāofèi"),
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
            PictureOption("u251_s6_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u251_s6_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u251_s6_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u251_s6_p2_p1_1", "menengah / sedang", "", R.drawable.art_pos_in, true)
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
            PictureOption("u251_s6_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u251_s6_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u251_s6_p2_p2_1", "kelembapan udara", "", R.drawable.art_weather_rain, true),
            PictureOption("u251_s6_p2_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u251_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s6_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u251_s6_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u251_s6_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u251_s6_p2_q3_pc1_opt3", "warga negara", "", R.drawable.art_rel_neighbor, true)
        )
    ),
    Exercise(
        id = "u251_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s6_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u251_s6_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u251_s6_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u251_s6_p2_q3_pc2_opt3", "demokrasi", "", R.drawable.art_law_court, true)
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
        sentenceWithBlank = "Arti dari 「中等」 adalah ________.",
        options = listOf("demokrasi", "warga negara", "menengah", "setara"),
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
        wordChips = listOf("空气:kōngqì", "季节:jìjié", "衣服:yīfu", "湿度:shīdù", "梅雨:Méiyǔ", "很大:hěndà", "难干:nángān"),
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
        wordChips = listOf("优异:yōuyì", "中:zhōng", "这次:zhècì", "他在:Tāzài", "比赛:bǐsài", "非常:fēicháng", "表现:biǎoxiàn", "英语:Yīngyǔ"),
        correctAnswer = "他在,这次,英语,比赛,中,表现,非常,优异",
        audioToSpeak = "他在这次英语比赛中表现非常优异。"
    )
)
