package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab216Stage6Part1Exercises = listOf(
    Exercise(
        id = "u216_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个环保新举措引起了网友们的热议",
        targetPinyin = "Zhège huánbǎo xīn jǔcuò yǐnqǐ le wǎngyǒu men de rèyì",
        targetTranslation = "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet.",
        dialogueSpeakerText = "面对别人的质疑他用事实证明了自己",
        dialogueSpeakerPinyin = "Miànduì biérén de zhìyí tā yòng shìshí zhèngmíng le zìjǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "举措:jǔcuò", "环保:huánbǎo", "们:men", "新:xīn", "的:de", "网友:wǎngyǒu", "热议:rèyì", "这个:Zhège", "引起:yǐnqǐ"),
        correctAnswer = "这个,环保,新,举措,引起,了,网友,们,的,热议",
        audioToSpeak = "这个环保新举措引起了网友们的热议"
    ),
    Exercise(
        id = "u216_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "面对别人的质疑他用事实证明了自己",
        targetPinyin = "Miànduì biérén de zhìyí tā yòng shìshí zhèngmíng le zìjǐ",
        targetTranslation = "Menghadapi keraguan orang lain dia membuktikan diri dengan fakta.",
        dialogueSpeakerText = "这个环保新举措引起了网友们的热议",
        dialogueSpeakerPinyin = "Zhège huánbǎo xīn jǔcuò yǐnqǐ le wǎngyǒu men de rèyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "事实:shìshí", "他:tā", "证明:zhèngmíng", "自己:zìjǐ", "别人:biérén", "质疑:zhìyí", "面对:Miànduì", "的:de", "用:yòng"),
        correctAnswer = "面对,别人,的,质疑,他,用,事实,证明,了,自己",
        audioToSpeak = "面对别人的质疑他用事实证明了自己"
    ),
    Exercise(
        id = "u216_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个环保新举措引起了网友们的热议",
        targetPinyin = "Zhège huánbǎo xīn jǔcuò yǐnqǐ le wǎngyǒu men de rèyì",
        targetTranslation = "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet.",
        sentenceWithBlank = "____ 环保 新 举措 引起 了 网友 们 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "热议:rèyì", "了:le", "举措:jǔcuò"),
        correctAnswer = "这个,热议",
        audioToSpeak = "这个环保新举措引起了网友们的热议"
    ),
    Exercise(
        id = "u216_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "面对别人的质疑他用事实证明了自己",
        targetPinyin = "Miànduì biérén de zhìyí tā yòng shìshí zhèngmíng le zìjǐ",
        targetTranslation = "Menghadapi keraguan orang lain dia membuktikan diri dengan fakta.",
        sentenceWithBlank = "____ 别人 的 质疑 他 用 事实 证明 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("面对:Miànduì", "自己:zìjǐ", "了:le", "事实:shìshí"),
        correctAnswer = "面对,自己",
        audioToSpeak = "面对别人的质疑他用事实证明了自己"
    ),
    Exercise(
        id = "u216_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热议",
        targetPinyin = "rèyì",
        targetTranslation = "diperbincangkan hangat",
        correctAnswer = "diperbincangkan hangat",
        audioToSpeak = "热议",
        pictureOptions = listOf(
            PictureOption("u216_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u216_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u216_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u216_s6_p1_opt1_1", "diperbincangkan hangat", "", R.drawable.art_social_discussion, true)
        )
    ),

    Exercise(
        id = "u216_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "质疑",
        targetPinyin = "zhìyí",
        targetTranslation = "mempertanyakan / meragukan",
        correctAnswer = "mempertanyakan / meragukan",
        audioToSpeak = "质疑",
        pictureOptions = listOf(
            PictureOption("u216_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u216_s6_p1_opt2_1", "mempertanyakan / meragukan", "", R.drawable.art_log_question, true),
            PictureOption("u216_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u216_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u216_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "两岸",
        targetPinyin = "liǎng’àn",
        targetTranslation = "kedua tepi sungai / selat",
        correctAnswer = "kedua tepi sungai / selat",
        audioToSpeak = "两岸",
        pictureOptions = listOf(
            PictureOption("u216_s6_p1_q3_pc1_opt3", "kedua tepi sungai / selat", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s6_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u216_s6_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u216_s6_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u216_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s6_p1_m3_1", "热议", "rèyì", "diperbincangkan hangat"),
            MatchPairItem("u216_s6_p1_m3_2", "质疑", "zhìyí", "mempertanyakan / meragukan"),
            MatchPairItem("u216_s6_p1_m3_3", "两岸", "liǎng’àn", "kedua tepi sungai / selat")
        )
    ),

    Exercise(
        id = "u216_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diperbincangkan hangat",
        sentenceWithBlank = "热议 (________)",
        targetHanzi = "热议",
        targetPinyin = "rèyì",
        correctAnswer = "reyi",
        keyboardKeys = listOf("r", "e", "y", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "热议"
    ),

    Exercise(
        id = "u216_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempertanyakan / meragukan",
        sentenceWithBlank = "质疑 (________)",
        targetHanzi = "质疑",
        targetPinyin = "zhìyí",
        correctAnswer = "zhiyi",
        keyboardKeys = listOf("z", "h", "i", "y", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "质疑"
    ),

    Exercise(
        id = "u216_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 环保 新 举措 引起 了 网友 们 的 热议",
        targetPinyin = "Zhège huánbǎo xīn jǔcuò yǐnqǐ le wǎngyǒu men de rèyì",
        targetTranslation = "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet.",
        correctAnswer = "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet.",
        audioToSpeak = "这个环保新举措引起了网友们的热议",
        options = listOf(
            "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet.",
            "Awan di langit bentuknya bermacam-macam sangat indah.",
            "Rutin membaca membuatnya memiliki pembawaan yang anggun.",
            "Ilmuwan mempelajari fosil untuk memahami makhluk purba."
        )
    ),

    Exercise(
        id = "u216_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "面对 别人 的 质疑 他 用 事实 证明 了 自己",
        targetPinyin = "Miànduì biérén de zhìyí tā yòng shìshí zhèngmíng le zìjǐ",
        targetTranslation = "Menghadapi keraguan orang lain dia membuktikan diri dengan fakta.",
        correctAnswer = "Menghadapi keraguan orang lain dia membuktikan diri dengan fakta.",
        illustrationRes = 0,
        audioToSpeak = "面对别人的质疑他用事实证明了自己",
        options = listOf(
            "Menghadapi keraguan orang lain dia membuktikan diri dengan fakta.",
            "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet.",
            "Malam hari lampu menyala, kedua tepi Sungai Mutiara mempesona.",
            "Kemajuan sains sering bermula dari keberanian mempertanyakan."
        )
    ),

    Exercise(
        id = "u216_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet.",
        targetHanzi = "这个 环保 新 举措 引起 了 网友 们 的 热议",
        targetPinyin = "Zhège huánbǎo xīn jǔcuò yǐnqǐ le wǎngyǒu men de rèyì",
        wordChips = listOf("了:le", "举措:jǔcuò", "环保:huánbǎo", "们:men", "新:xīn", "的:de", "网友:wǎngyǒu", "热议:rèyì", "这个:Zhège", "引起:yǐnqǐ"),
        correctAnswer = "这个,环保,新,举措,引起,了,网友,们,的,热议",
        illustrationRes = 0,
        audioToSpeak = "这个环保新举措引起了网友们的热议"
    ),

    Exercise(
        id = "u216_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghadapi keraguan orang lain dia membuktikan diri dengan fakta.",
        targetHanzi = "面对 别人 的 质疑 他 用 事实 证明 了 自己",
        targetPinyin = "Miànduì biérén de zhìyí tā yòng shìshí zhèngmíng le zìjǐ",
        wordChips = listOf("了:le", "事实:shìshí", "他:tā", "证明:zhèngmíng", "自己:zìjǐ", "别人:biérén", "质疑:zhìyí", "面对:Miànduì", "的:de", "用:yòng"),
        correctAnswer = "面对,别人,的,质疑,他,用,事实,证明,了,自己",
        audioToSpeak = "面对别人的质疑他用事实证明了自己"
    )
)

val bab216Stage6Part2Exercises = listOf(
    Exercise(
        id = "u216_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "质疑",
        targetPinyin = "zhìyí",
        targetTranslation = "mempertanyakan / meragukan",
        correctAnswer = "mempertanyakan / meragukan",
        audioToSpeak = "质疑",
        pictureOptions = listOf(
            PictureOption("u216_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u216_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u216_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u216_s6_p2_opt1_1", "mempertanyakan / meragukan", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u216_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "两岸",
        targetPinyin = "liǎng’àn",
        targetTranslation = "kedua tepi sungai / selat",
        correctAnswer = "kedua tepi sungai / selat",
        audioToSpeak = "两岸",
        pictureOptions = listOf(
            PictureOption("u216_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u216_s6_p2_opt2_1", "kedua tepi sungai / selat", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u216_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u216_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热议",
        targetPinyin = "rèyì",
        targetTranslation = "diperbincangkan hangat",
        correctAnswer = "diperbincangkan hangat",
        audioToSpeak = "热议",
        pictureOptions = listOf(
            PictureOption("u216_s6_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u216_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u216_s6_p2_q3_pc1_opt2", "diperbincangkan hangat", "", R.drawable.art_social_discussion, true),
            PictureOption("u216_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u216_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s6_p2_m3_1", "热议", "rèyì", "diperbincangkan hangat"),
            MatchPairItem("u216_s6_p2_m3_2", "质疑", "zhìyí", "mempertanyakan / meragukan"),
            MatchPairItem("u216_s6_p2_m3_3", "两岸", "liǎng’àn", "kedua tepi sungai / selat")
        )
    ),

    Exercise(
        id = "u216_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempertanyakan / meragukan",
        sentenceWithBlank = "质疑 (________)",
        targetHanzi = "质疑",
        targetPinyin = "zhìyí",
        correctAnswer = "zhiyi",
        keyboardKeys = listOf("z", "h", "i", "y", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "质疑"
    ),

    Exercise(
        id = "u216_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedua tepi sungai / selat",
        sentenceWithBlank = "两岸 (________)",
        targetHanzi = "两岸",
        targetPinyin = "liǎng’àn",
        correctAnswer = "liangan",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "两岸"
    ),

    Exercise(
        id = "u216_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜晚 灯光 亮起 珠江 两岸 景色 迷人",
        targetPinyin = "Yèwǎn dēngguāng liàngqǐ Zhūjiāng liǎng’àn jǐngsè mírén",
        targetTranslation = "Malam hari lampu menyala, kedua tepi Sungai Mutiara mempesona.",
        correctAnswer = "Malam hari lampu menyala, kedua tepi Sungai Mutiara mempesona.",
        audioToSpeak = "夜晚灯光亮起珠江两岸景色迷人",
        options = listOf(
            "Malam hari lampu menyala, kedua tepi Sungai Mutiara mempesona.",
            "Rutin membaca membuatnya memiliki pembawaan yang anggun.",
            "Ilmuwan mempelajari fosil untuk memahami makhluk purba.",
            "Kami semula berencana mendaki hari Sabtu ternyata hujan."
        )
    ),

    Exercise(
        id = "u216_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "科学 进步 往往 始于 敢于 质疑",
        targetPinyin = "Kēxué jìnbù wǎngwǎng shǐyú gǎnyú zhìyí",
        targetTranslation = "Kemajuan sains sering bermula dari keberanian mempertanyakan.",
        correctAnswer = "Kemajuan sains sering bermula dari keberanian mempertanyakan.",
        illustrationRes = 0,
        audioToSpeak = "科学进步往往始于敢于质疑",
        options = listOf(
            "Kemajuan sains sering bermula dari keberanian mempertanyakan.",
            "Menghadapi keraguan orang lain dia membuktikan diri dengan fakta.",
            "Malam hari lampu menyala, kedua tepi Sungai Mutiara mempesona.",
            "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan."
        )
    ),

    Exercise(
        id = "u216_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam hari lampu menyala, kedua tepi Sungai Mutiara mempesona.",
        targetHanzi = "夜晚 灯光 亮起 珠江 两岸 景色 迷人",
        targetPinyin = "Yèwǎn dēngguāng liàngqǐ Zhūjiāng liǎng’àn jǐngsè mírén",
        wordChips = listOf("两岸:liǎng’àn", "迷人:mírén", "珠江:Zhūjiāng", "灯光:dēngguāng", "景色:jǐngsè", "亮起:liàngqǐ", "夜晚:Yèwǎn"),
        correctAnswer = "夜晚,灯光,亮起,珠江,两岸,景色,迷人",
        illustrationRes = 0,
        audioToSpeak = "夜晚灯光亮起珠江两岸景色迷人"
    ),

    Exercise(
        id = "u216_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemajuan sains sering bermula dari keberanian mempertanyakan.",
        targetHanzi = "科学 进步 往往 始于 敢于 质疑",
        targetPinyin = "Kēxué jìnbù wǎngwǎng shǐyú gǎnyú zhìyí",
        wordChips = listOf("往往:wǎngwǎng", "敢于:gǎnyú", "始于:shǐyú", "科学:Kēxué", "质疑:zhìyí", "进步:jìnbù"),
        correctAnswer = "科学,进步,往往,始于,敢于,质疑",
        audioToSpeak = "科学进步往往始于敢于质疑"
    )
)
