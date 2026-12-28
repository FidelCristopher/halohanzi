package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 262 - Stage 5: Perumpamaan, Memanjang & Proporsi
 * Kosakata: 比方 (bǐfang), 延伸 (yánshēn), 占比 (zhànbǐ)
 */

val bab262Stage5Part1Exercises = listOf(
    Exercise(
        id = "u262_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比方",
        targetPinyin = "bǐfang",
        targetTranslation = "perumpamaan / contoh",
        correctAnswer = "perumpamaan / contoh",
        audioToSpeak = "比方",
        pictureOptions = listOf(
            PictureOption("u262_s5_p1_p1_1", "perumpamaan / contoh", "", R.drawable.art_tour_travel, true),
            PictureOption("u262_s5_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u262_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u262_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u262_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "延伸",
        targetPinyin = "yánshēn",
        targetTranslation = "memanjang / meluas",
        correctAnswer = "memanjang / meluas",
        audioToSpeak = "延伸",
        pictureOptions = listOf(
            PictureOption("u262_s5_p1_p2_1", "memanjang / meluas", "", R.drawable.art_two_friends, true),
            PictureOption("u262_s5_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u262_s5_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u262_s5_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u262_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s5_p1_q3_1", "比方", "bǐfang", "perumpamaan / contoh"),
            MatchPairItem("u262_s5_p1_q3_2", "延伸", "yánshēn", "memanjang / meluas"),
            MatchPairItem("u262_s5_p1_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s5_p1_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perumpamaan / contoh",
        sentenceWithBlank = "比方 (________)",
        targetHanzi = "比方",
        targetPinyin = "bǐfang",
        correctAnswer = "bifang",
        keyboardKeys = listOf("b", "i", "f", "a", "n", "g", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "比方"
    ),
    Exercise(
        id = "u262_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanjang / meluas",
        sentenceWithBlank = "延伸 (________)",
        targetHanzi = "延伸",
        targetPinyin = "yánshēn",
        correctAnswer = "yanshen",
        keyboardKeys = listOf("y", "a", "n", "s", "h", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "延伸"
    ),
    Exercise(
        id = "u262_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 打了 一个 生动的 比方 解释 这个 原理",
        targetPinyin = "Lǎoshī dǎle yígè shēngdòngde bǐfang jiěshì zhège yuánlǐ",
        targetTranslation = "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini.",
        options = listOf(
            "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini.",
        audioToSpeak = "老师打了一个生动的比方解释这个原理。"
    ),
    Exercise(
        id = "u262_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 滨海 步道 一直 延伸 到 灯塔 脚下",
        targetPinyin = "Zhètiáo bīnhǎi bùdào yìzhí yánshēn dào dēngtǎ jiǎoxià",
        targetTranslation = "Jalur pejalan kaki tepi pantai ini memanjang hingga kaki mercusuar.",
        options = listOf(
            "Jalur pejalan kaki tepi pantai ini memanjang hingga kaki mercusuar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalur pejalan kaki tepi pantai ini memanjang hingga kaki mercusuar.",
        audioToSpeak = "这条滨海步道一直延伸到灯塔脚下。"
    ),
    Exercise(
        id = "u262_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老师 打了 一个 生动的 比方 解释 这个 原理",
        targetPinyin = "Lǎoshī dǎle yígè shēngdòngde bǐfang jiěshì zhège yuánlǐ",
        targetTranslation = "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini.",
        sentenceWithBlank = "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini. (arti 比方 = ________)",
        options = listOf("perumpamaan", "bahasa ibu", "tertulis", "profil singkat"),
        correctAnswer = "perumpamaan",
        audioToSpeak = "老师打了一个生动的比方解释这个原理。"
    ),
    Exercise(
        id = "u262_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini.",
        targetHanzi = "老师 打了 一个 生动的 比方 解释 这个 原理",
        targetPinyin = "Lǎoshī dǎle yígè shēngdòngde bǐfang jiěshì zhège yuánlǐ",
        wordChips = listOf("老师:Lǎoshī", "打了:dǎle", "一个:yígè", "生动的:shēngdòngde", "比方:bǐfang", "解释:jiěshì", "这个:zhège", "原理:yuánlǐ"),
        correctAnswer = "老师,打了,一个,生动的,比方,解释,这个,原理",
        illustrationRes = 0,
        audioToSpeak = "老师打了一个生动的比方解释这个原理。"
    ),
    Exercise(
        id = "u262_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jalur pejalan kaki tepi pantai ini memanjang hingga kaki mercusuar.",
        targetHanzi = "这条 滨海 步道 一直 延伸 到 灯塔 脚下",
        targetPinyin = "Zhètiáo bīnhǎi bùdào yìzhí yánshēn dào dēngtǎ jiǎoxià",
        wordChips = listOf("这条:Zhètiáo", "滨海:bīnhǎi", "步道:bùdào", "一直:yìzhí", "延伸:yánshēn", "到:dào", "灯塔:dēngtǎ", "脚下:jiǎoxià"),
        correctAnswer = "这条,滨海,步道,一直,延伸,到,灯塔,脚下",
        audioToSpeak = "这条滨海步道一直延伸到灯塔脚下。"
    )
)

val bab262Stage5Part2Exercises = listOf(
    Exercise(
        id = "u262_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "延伸",
        targetPinyin = "yánshēn",
        targetTranslation = "memanjang / meluas",
        correctAnswer = "memanjang / meluas",
        audioToSpeak = "延伸",
        pictureOptions = listOf(
            PictureOption("u262_s5_p2_p1_1", "memanjang / meluas", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u262_s5_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u262_s5_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u262_s5_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u262_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占比",
        targetPinyin = "zhànbǐ",
        targetTranslation = "persentase / proporsi",
        correctAnswer = "persentase / proporsi",
        audioToSpeak = "占比",
        pictureOptions = listOf(
            PictureOption("u262_s5_p2_p2_1", "persentase / proporsi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u262_s5_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u262_s5_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u262_s5_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u262_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s5_p2_q3_1", "延伸", "yánshēn", "memanjang / meluas"),
            MatchPairItem("u262_s5_p2_q3_2", "占比", "zhànbǐ", "persentase / proporsi"),
            MatchPairItem("u262_s5_p2_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s5_p2_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanjang / meluas",
        sentenceWithBlank = "延伸 (________)",
        targetHanzi = "延伸",
        targetPinyin = "yánshēn",
        correctAnswer = "yanshen",
        keyboardKeys = listOf("y", "a", "n", "s", "h", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "延伸"
    ),
    Exercise(
        id = "u262_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persentase / proporsi",
        sentenceWithBlank = "占比 (________)",
        targetHanzi = "占比",
        targetPinyin = "zhànbǐ",
        correctAnswer = "zhanbi",
        keyboardKeys = listOf("z", "h", "a", "n", "b", "i", "e", "o", "u", "d", "g", "j"),
        audioToSpeak = "占比"
    ),
    Exercise(
        id = "u262_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清洁 能源 在 城市 用电 中的 占比 越来越高",
        targetPinyin = "Qīngjié néngyuán zài chéngshì yòngdiàn zhōngde zhànbǐ yuèláiyuègāo",
        targetTranslation = "Persentase energi bersih dalam listrik kota semakin tinggi.",
        options = listOf(
            "Persentase energi bersih dalam listrik kota semakin tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Persentase energi bersih dalam listrik kota semakin tinggi.",
        audioToSpeak = "清洁能源在城市用电中的占比越来越高。"
    ),
    Exercise(
        id = "u262_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地铁 三号线 明年 将向 北 延伸 五 站",
        targetPinyin = "Dìtiě sānhàoxiàn míngnián jiāngxiàng běi yánshēn wǔ zhàn",
        targetTranslation = "MRT jalur tiga tahun depan akan diperpanjang lima stasiun ke utara.",
        options = listOf(
            "MRT jalur tiga tahun depan akan diperpanjang lima stasiun ke utara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "MRT jalur tiga tahun depan akan diperpanjang lima stasiun ke utara.",
        audioToSpeak = "地铁三号线明年将向北延伸五站。"
    ),
    Exercise(
        id = "u262_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "清洁 能源 在 城市 用电 中的 占比 越来越高",
        targetPinyin = "Qīngjié néngyuán zài chéngshì yòngdiàn zhōngde zhànbǐ yuèláiyuègāo",
        targetTranslation = "Persentase energi bersih dalam listrik kota semakin tinggi.",
        sentenceWithBlank = "Persentase energi bersih dalam listrik kota semakin tinggi. (arti 延伸 = ________)",
        options = listOf("memanjang", "bahasa ibu", "tertulis", "profil singkat"),
        correctAnswer = "memanjang",
        audioToSpeak = "清洁能源在城市用电中的占比越来越高。"
    ),
    Exercise(
        id = "u262_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persentase energi bersih dalam listrik kota semakin tinggi.",
        targetHanzi = "清洁 能源 在 城市 用电 中的 占比 越来越高",
        targetPinyin = "Qīngjié néngyuán zài chéngshì yòngdiàn zhōngde zhànbǐ yuèláiyuègāo",
        wordChips = listOf("清洁:Qīngjié", "能源:néngyuán", "在:zài", "城市:chéngshì", "用电:yòngdiàn", "中的:zhōngde", "占比:zhànbǐ", "越来越高:yuèláiyuègāo"),
        correctAnswer = "清洁,能源,在,城市,用电,中的,占比,越来越高",
        illustrationRes = 0,
        audioToSpeak = "清洁能源在城市用电中的占比越来越高。"
    ),
    Exercise(
        id = "u262_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "MRT jalur tiga tahun depan akan diperpanjang lima stasiun ke utara.",
        targetHanzi = "地铁 三号线 明年 将向 北 延伸 五 站",
        targetPinyin = "Dìtiě sānhàoxiàn míngnián jiāngxiàng běi yánshēn wǔ zhàn",
        wordChips = listOf("地铁:Dìtiě", "三号线:sānhàoxiàn", "明年:míngnián", "将向:jiāngxiàng", "北:běi", "延伸:yánshēn", "五:wǔ", "站:zhàn"),
        correctAnswer = "地铁,三号线,明年,将向,北,延伸,五,站",
        audioToSpeak = "地铁三号线明年将向北延伸五站。"
    )
)
