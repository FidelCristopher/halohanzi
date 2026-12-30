package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab217Stage2Part1Exercises = listOf(
    Exercise(
        id = "u217_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "刚才那声响雷吓了小猫一跳",
        targetPinyin = "Gāngcái nà shēng xiǎng léi xià le xiǎomāo yí tiào",
        targetTranslation = "Suara guntur keras barusan mengejutkan anak kucing.",
        dialogueSpeakerText = "无论遇到多大风雨我们都一起面对",
        dialogueSpeakerPinyin = "Wúlùn yùdào duō dà fēngyǔ wǒmen dōu yìqǐ miànduì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("声:shēng", "那:nà", "了:le", "吓:xià", "刚才:Gāngcái", "一:yí", "响:xiǎng", "雷:léi", "小猫:xiǎomāo", "跳:tiào"),
        correctAnswer = "刚才,那,声,响,雷,吓,了,小猫,一,跳",
        audioToSpeak = "刚才那声响雷吓了小猫一跳"
    ),
    Exercise(
        id = "u217_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "无论遇到多大风雨我们都一起面对",
        targetPinyin = "Wúlùn yùdào duō dà fēngyǔ wǒmen dōu yìqǐ miànduì",
        targetTranslation = "Sebesar apa pun cobaan kita hadapi bersama.",
        dialogueSpeakerText = "刚才那声响雷吓了小猫一跳",
        dialogueSpeakerPinyin = "Gāngcái nà shēng xiǎng léi xià le xiǎomāo yí tiào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("都:dōu", "面对:miànduì", "大:dà", "无论:Wúlùn", "一起:yìqǐ", "我们:wǒmen", "多:duō", "风雨:fēngyǔ", "遇到:yùdào"),
        correctAnswer = "无论,遇到,多,大,风雨,我们,都,一起,面对",
        audioToSpeak = "无论遇到多大风雨我们都一起面对"
    ),
    Exercise(
        id = "u217_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "刚才那声响雷吓了小猫一跳",
        targetPinyin = "Gāngcái nà shēng xiǎng léi xià le xiǎomāo yí tiào",
        targetTranslation = "Suara guntur keras barusan mengejutkan anak kucing.",
        sentenceWithBlank = "____ 那 声 响 雷 吓 了 小猫 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("刚才:Gāngcái", "跳:tiào", "声:shēng", "那:nà"),
        correctAnswer = "刚才,跳",
        audioToSpeak = "刚才那声响雷吓了小猫一跳"
    ),
    Exercise(
        id = "u217_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "无论遇到多大风雨我们都一起面对",
        targetPinyin = "Wúlùn yùdào duō dà fēngyǔ wǒmen dōu yìqǐ miànduì",
        targetTranslation = "Sebesar apa pun cobaan kita hadapi bersama.",
        sentenceWithBlank = "____ 遇到 多 大 风雨 我们 都 一起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("无论:Wúlùn", "面对:miànduì", "都:dōu", "大:dà"),
        correctAnswer = "无论,面对",
        audioToSpeak = "无论遇到多大风雨我们都一起面对"
    ),
    Exercise(
        id = "u217_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雷",
        targetPinyin = "léi",
        targetTranslation = "guntur / petir",
        correctAnswer = "guntur / petir",
        audioToSpeak = "雷",
        pictureOptions = listOf(
            PictureOption("u217_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u217_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u217_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u217_s2_p1_opt1_1", "guntur / petir", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u217_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风雨",
        targetPinyin = "fēngyǔ",
        targetTranslation = "angin dan hujan / cobaan",
        correctAnswer = "angin dan hujan / cobaan",
        audioToSpeak = "风雨",
        pictureOptions = listOf(
            PictureOption("u217_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u217_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u217_s2_p1_opt2_1", "angin dan hujan / cobaan", "", R.drawable.art_weather_rain, true),
            PictureOption("u217_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u217_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干旱",
        targetPinyin = "gānhàn",
        targetTranslation = "kering / kemarau",
        correctAnswer = "kering / kemarau",
        audioToSpeak = "干旱",
        pictureOptions = listOf(
            PictureOption("u217_s2_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u217_s2_p1_q3_pc1_opt3", "kering / kemarau", "", R.drawable.art_weather_hot, true),
            PictureOption("u217_s2_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u217_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u217_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s2_p1_m3_1", "雷", "léi", "guntur / petir"),
            MatchPairItem("u217_s2_p1_m3_2", "风雨", "fēngyǔ", "angin dan hujan / cobaan"),
            MatchPairItem("u217_s2_p1_m3_3", "干旱", "gānhàn", "kering / kemarau")
        )
    ),

    Exercise(
        id = "u217_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "guntur / petir",
        sentenceWithBlank = "雷 (________)",
        targetHanzi = "雷",
        targetPinyin = "léi",
        correctAnswer = "lei",
        keyboardKeys = listOf("l", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "雷"
    ),

    Exercise(
        id = "u217_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angin dan hujan / cobaan",
        sentenceWithBlank = "风雨 (________)",
        targetHanzi = "风雨",
        targetPinyin = "fēngyǔ",
        correctAnswer = "fengyu",
        keyboardKeys = listOf("f", "e", "n", "g", "y", "u", "a", "i", "o", "h", "s", "t"),
        audioToSpeak = "风雨"
    ),

    Exercise(
        id = "u217_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 那 声 响 雷 吓 了 小猫 一 跳",
        targetPinyin = "Gāngcái nà shēng xiǎng léi xià le xiǎomāo yí tiào",
        targetTranslation = "Suara guntur keras barusan mengejutkan anak kucing.",
        correctAnswer = "Suara guntur keras barusan mengejutkan anak kucing.",
        audioToSpeak = "刚才那声响雷吓了小猫一跳",
        options = listOf(
            "Suara guntur keras barusan mengejutkan anak kucing.",
            "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit.",
            "Setelah melewati badai bersama hubungan semua makin erat.",
            "Membangun waduk efektif meredakan dampak bencana kekeringan."
        )
    ),

    Exercise(
        id = "u217_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "无论 遇到 多 大 风雨 我们 都 一起 面对",
        targetPinyin = "Wúlùn yùdào duō dà fēngyǔ wǒmen dōu yìqǐ miànduì",
        targetTranslation = "Sebesar apa pun cobaan kita hadapi bersama.",
        correctAnswer = "Sebesar apa pun cobaan kita hadapi bersama.",
        illustrationRes = 0,
        audioToSpeak = "无论遇到多大风雨我们都一起面对",
        options = listOf(
            "Sebesar apa pun cobaan kita hadapi bersama.",
            "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
            "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.",
            "Udara puncak gunung tipis, kadar oksigen lebih rendah."
        )
    ),

    Exercise(
        id = "u217_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suara guntur keras barusan mengejutkan anak kucing.",
        targetHanzi = "刚才 那 声 响 雷 吓 了 小猫 一 跳",
        targetPinyin = "Gāngcái nà shēng xiǎng léi xià le xiǎomāo yí tiào",
        wordChips = listOf("声:shēng", "那:nà", "了:le", "吓:xià", "刚才:Gāngcái", "一:yí", "响:xiǎng", "雷:léi", "小猫:xiǎomāo", "跳:tiào"),
        correctAnswer = "刚才,那,声,响,雷,吓,了,小猫,一,跳",
        illustrationRes = 0,
        audioToSpeak = "刚才那声响雷吓了小猫一跳"
    ),

    Exercise(
        id = "u217_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebesar apa pun cobaan kita hadapi bersama.",
        targetHanzi = "无论 遇到 多 大 风雨 我们 都 一起 面对",
        targetPinyin = "Wúlùn yùdào duō dà fēngyǔ wǒmen dōu yìqǐ miànduì",
        wordChips = listOf("都:dōu", "面对:miànduì", "大:dà", "无论:Wúlùn", "一起:yìqǐ", "我们:wǒmen", "多:duō", "风雨:fēngyǔ", "遇到:yùdào"),
        correctAnswer = "无论,遇到,多,大,风雨,我们,都,一起,面对",
        audioToSpeak = "无论遇到多大风雨我们都一起面对"
    )
)

val bab217Stage2Part2Exercises = listOf(
    Exercise(
        id = "u217_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风雨",
        targetPinyin = "fēngyǔ",
        targetTranslation = "angin dan hujan / cobaan",
        correctAnswer = "angin dan hujan / cobaan",
        audioToSpeak = "风雨",
        pictureOptions = listOf(
            PictureOption("u217_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u217_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u217_s2_p2_opt1_1", "angin dan hujan / cobaan", "", R.drawable.art_weather_rain, true),
            PictureOption("u217_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u217_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干旱",
        targetPinyin = "gānhàn",
        targetTranslation = "kering / kemarau",
        correctAnswer = "kering / kemarau",
        audioToSpeak = "干旱",
        pictureOptions = listOf(
            PictureOption("u217_s2_p2_opt2_1", "kering / kemarau", "", R.drawable.art_weather_hot, true),
            PictureOption("u217_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u217_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u217_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u217_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雷",
        targetPinyin = "léi",
        targetTranslation = "guntur / petir",
        correctAnswer = "guntur / petir",
        audioToSpeak = "雷",
        pictureOptions = listOf(
            PictureOption("u217_s2_p2_q3_pc1_opt2", "guntur / petir", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u217_s2_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u217_s2_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u217_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s2_p2_m3_1", "雷", "léi", "guntur / petir"),
            MatchPairItem("u217_s2_p2_m3_2", "风雨", "fēngyǔ", "angin dan hujan / cobaan"),
            MatchPairItem("u217_s2_p2_m3_3", "干旱", "gānhàn", "kering / kemarau")
        )
    ),

    Exercise(
        id = "u217_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angin dan hujan / cobaan",
        sentenceWithBlank = "风雨 (________)",
        targetHanzi = "风雨",
        targetPinyin = "fēngyǔ",
        correctAnswer = "fengyu",
        keyboardKeys = listOf("f", "e", "n", "g", "y", "u", "a", "i", "o", "h", "s", "t"),
        audioToSpeak = "风雨"
    ),

    Exercise(
        id = "u217_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kering / kemarau",
        sentenceWithBlank = "干旱 (________)",
        targetHanzi = "干旱",
        targetPinyin = "gānhàn",
        correctAnswer = "ganhan",
        keyboardKeys = listOf("g", "a", "n", "h", "e", "i", "o", "u", "s", "t", "l", "m"),
        audioToSpeak = "干旱"
    ),

    Exercise(
        id = "u217_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 地区 气候 干旱 年 降水量 很少",
        targetPinyin = "Zhè piàn dìqū qìhòu gānhàn nián jiàngshuǐliàng hěnshǎo",
        targetTranslation = "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit.",
        correctAnswer = "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit.",
        audioToSpeak = "这片地区气候干旱年降水量很少",
        options = listOf(
            "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit.",
            "Setelah melewati badai bersama hubungan semua makin erat.",
            "Membangun waduk efektif meredakan dampak bencana kekeringan.",
            "Fotosintesis tumbuhan hijau melepaskan banyak oksigen."
        )
    ),

    Exercise(
        id = "u217_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经历 过 风雨 后 大家 的 感情 更 深 了",
        targetPinyin = "Jīnglì guo fēngyǔ hòu dàjiā de gǎnqíng gèng shēn le",
        targetTranslation = "Setelah melewati badai bersama hubungan semua makin erat.",
        correctAnswer = "Setelah melewati badai bersama hubungan semua makin erat.",
        illustrationRes = 0,
        audioToSpeak = "经历过风雨后大家的感情更深了",
        options = listOf(
            "Setelah melewati badai bersama hubungan semua makin erat.",
            "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.",
            "Udara puncak gunung tipis, kadar oksigen lebih rendah.",
            "Suasana membaca di kafe ini sangat tenang dan nyaman."
        )
    ),

    Exercise(
        id = "u217_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit.",
        targetHanzi = "这 片 地区 气候 干旱 年 降水量 很少",
        targetPinyin = "Zhè piàn dìqū qìhòu gānhàn nián jiàngshuǐliàng hěnshǎo",
        wordChips = listOf("很少:hěnshǎo", "年:nián", "片:piàn", "这:Zhè", "气候:qìhòu", "干旱:gānhàn", "降水量:jiàngshuǐliàng", "地区:dìqū"),
        correctAnswer = "这,片,地区,气候,干旱,年,降水量,很少",
        illustrationRes = 0,
        audioToSpeak = "这片地区气候干旱年降水量很少"
    ),

    Exercise(
        id = "u217_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah melewati badai bersama hubungan semua makin erat.",
        targetHanzi = "经历 过 风雨 后 大家 的 感情 更 深 了",
        targetPinyin = "Jīnglì guo fēngyǔ hòu dàjiā de gǎnqíng gèng shēn le",
        wordChips = listOf("风雨:fēngyǔ", "了:le", "深:shēn", "后:hòu", "大家:dàjiā", "经历:Jīnglì", "过:guo", "的:de", "感情:gǎnqíng", "更:gèng"),
        correctAnswer = "经历,过,风雨,后,大家,的,感情,更,深,了",
        audioToSpeak = "经历过风雨后大家的感情更深了"
    )
)
