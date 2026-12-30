package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage5Part1Exercises = listOf(
    Exercise(
        id = "u162_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是短期计划。",
        targetPinyin = "Zhè shì duǎnqī jìhuà.",
        targetTranslation = "Ini adalah rencana jangka pendek.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "计划。:jìhuà.", "短期:duǎnqī", "是:shì"),
        correctAnswer = "这,是,短期,计划。",
        audioToSpeak = "这是短期计划。"
    ),
    Exercise(
        id = "u162_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他从事教育工作。",
        targetPinyin = "Tā cóngshì jiàoyù gōngzuò.",
        targetTranslation = "Dia menekuni bidang pendidikan.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("教育:jiàoyù", "他:Tā", "工作。:gōngzuò.", "从事:cóngshì"),
        correctAnswer = "他,从事,教育,工作。",
        audioToSpeak = "他从事教育工作。"
    ),
    Exercise(
        id = "u162_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是短期计划。",
        targetPinyin = "Zhè shì duǎnqī jìhuà.",
        targetTranslation = "Ini adalah rencana jangka pendek.",
        sentenceWithBlank = "____ 是 短期 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "计划。:jìhuà.", "短期:duǎnqī", "是:shì"),
        correctAnswer = "这,计划。",
        audioToSpeak = "这是短期计划。"
    ),
    Exercise(
        id = "u162_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他从事教育工作。",
        targetPinyin = "Tā cóngshì jiàoyù gōngzuò.",
        targetTranslation = "Dia menekuni bidang pendidikan.",
        sentenceWithBlank = "____ 从事 教育 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "工作。:gōngzuò.", "教育:jiàoyù", "从事:cóngshì"),
        correctAnswer = "他,工作。",
        audioToSpeak = "他从事教育工作。"
    ),
    Exercise(
        id = "u162_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短期",
        targetPinyin = "duǎnqī",
        targetTranslation = "Jangka pendek",
        correctAnswer = "Jangka pendek",
        audioToSpeak = "短期",
        pictureOptions = listOf(
            PictureOption("u162_s5_p1_opt1_1", "Jangka pendek", "", R.drawable.art_calendar_clock, true),
            PictureOption("u162_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u162_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u162_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u162_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长远",
        targetPinyin = "chángyuǎn",
        targetTranslation = "Jangka panjang",
        correctAnswer = "Jangka panjang",
        audioToSpeak = "长远",
        pictureOptions = listOf(
            PictureOption("u162_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u162_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u162_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u162_s5_p1_opt2_1", "Jangka panjang", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u162_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从事",
        targetPinyin = "cóngshì",
        targetTranslation = "Menekuni / bergerak di",
        correctAnswer = "Menekuni / bergerak di",
        audioToSpeak = "从事",
        pictureOptions = listOf(
            PictureOption("u162_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u162_s5_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u162_s5_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u162_s5_p1_q3_pc1_opt1", "Menekuni / bergerak di", "", R.drawable.art_calendar_clock, true)
        )
    ),
    Exercise(
        id = "u162_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s5_p1_m3_1", "短期", "duǎnqī", "Jangka pendek"),
            MatchPairItem("u162_s5_p1_m3_2", "长远", "chángyuǎn", "Jangka panjang"),
            MatchPairItem("u162_s5_p1_m3_3", "从事", "cóngshì", "Menekuni / bergerak di")
        )
    ),

    Exercise(
        id = "u162_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jangka pendek",
        sentenceWithBlank = "短期 (________)",
        targetHanzi = "短期",
        targetPinyin = "duǎnqī",
        correctAnswer = "duanqi",
        keyboardKeys = listOf("d", "u", "a", "n", "q", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "短期"
    ),

    Exercise(
        id = "u162_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jangka panjang",
        sentenceWithBlank = "长远 (________)",
        targetHanzi = "长远",
        targetPinyin = "chángyuǎn",
        correctAnswer = "changyuan",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "y", "u", "e", "i", "o", "s", "t"),
        audioToSpeak = "长远"
    ),

    Exercise(
        id = "u162_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 短期 计划。",
        targetPinyin = "Zhè shì duǎnqī jìhuà.",
        targetTranslation = "Ini adalah rencana jangka pendek.",
        correctAnswer = "Ini adalah rencana jangka pendek.",
        audioToSpeak = "这是短期计划。",
        options = listOf(
            "Ini adalah rencana jangka pendek.",
            "Pergi ke museum itu perlu reservasi terlebih dahulu.",
            "Ayah pergi menghadiri rapat bisnis.",
            "Biaya produk ini sangat rendah."
        )
    ),

    Exercise(
        id = "u162_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 从事 教育 工作。",
        targetPinyin = "Tā cóngshì jiàoyù gōngzuò.",
        targetTranslation = "Dia menekuni bidang pendidikan.",
        correctAnswer = "Dia menekuni bidang pendidikan.",
        illustrationRes = 0,
        audioToSpeak = "他从事教育工作。",
        options = listOf(
            "Dia menekuni bidang pendidikan.",
            "Melakukan sesuatu harus punya rencana jangka panjang.",
            "Kakak perempuan mengikuti kelas pelatihan jangka pendek.",
            "Tolong gambarkan kampung halamanmu."
        )
    ),

    Exercise(
        id = "u162_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah rencana jangka pendek.",
        targetHanzi = "这 是 短期 计划。",
        targetPinyin = "Zhè shì duǎnqī jìhuà.",
        wordChips = listOf("这:Zhè", "计划。:jìhuà.", "短期:duǎnqī", "是:shì"),
        correctAnswer = "这,是,短期,计划。",
        illustrationRes = 0,
        audioToSpeak = "这是短期计划。"
    ),

    Exercise(
        id = "u162_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menekuni bidang pendidikan.",
        targetHanzi = "他 从事 教育 工作。",
        targetPinyin = "Tā cóngshì jiàoyù gōngzuò.",
        wordChips = listOf("教育:jiàoyù", "他:Tā", "工作。:gōngzuò.", "从事:cóngshì"),
        correctAnswer = "他,从事,教育,工作。",
        audioToSpeak = "他从事教育工作。"
    )
)

val bab162Stage5Part2Exercises = listOf(
    Exercise(
        id = "u162_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长远",
        targetPinyin = "chángyuǎn",
        targetTranslation = "Jangka panjang",
        correctAnswer = "Jangka panjang",
        audioToSpeak = "长远",
        pictureOptions = listOf(
            PictureOption("u162_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u162_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u162_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u162_s5_p2_opt1_1", "Jangka panjang", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u162_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从事",
        targetPinyin = "cóngshì",
        targetTranslation = "Menekuni / bergerak di",
        correctAnswer = "Menekuni / bergerak di",
        audioToSpeak = "从事",
        pictureOptions = listOf(
            PictureOption("u162_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u162_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u162_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u162_s5_p2_opt2_1", "Menekuni / bergerak di", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u162_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短期",
        targetPinyin = "duǎnqī",
        targetTranslation = "Jangka pendek",
        correctAnswer = "Jangka pendek",
        audioToSpeak = "短期",
        pictureOptions = listOf(
            PictureOption("u162_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u162_s5_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u162_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u162_s5_p2_q3_pc1_opt1", "Jangka pendek", "", R.drawable.art_calendar_clock, true)
        )
    ),
    Exercise(
        id = "u162_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s5_p2_m3_1", "短期", "duǎnqī", "Jangka pendek"),
            MatchPairItem("u162_s5_p2_m3_2", "长远", "chángyuǎn", "Jangka panjang"),
            MatchPairItem("u162_s5_p2_m3_3", "从事", "cóngshì", "Menekuni / bergerak di")
        )
    ),

    Exercise(
        id = "u162_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jangka panjang",
        sentenceWithBlank = "长远 (________)",
        targetHanzi = "长远",
        targetPinyin = "chángyuǎn",
        correctAnswer = "changyuan",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "y", "u", "e", "i", "o", "s", "t"),
        audioToSpeak = "长远"
    ),

    Exercise(
        id = "u162_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menekuni / bergerak di",
        sentenceWithBlank = "从事 (________)",
        targetHanzi = "从事",
        targetPinyin = "cóngshì",
        correctAnswer = "congshi",
        keyboardKeys = listOf("c", "o", "n", "g", "s", "h", "i", "a", "e", "u", "t", "l"),
        audioToSpeak = "从事"
    ),

    Exercise(
        id = "u162_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 事情 要 有 长远的 打算。",
        targetPinyin = "Zuò shìqing yào yǒu chángyuǎnde dǎsuàn.",
        targetTranslation = "Melakukan sesuatu harus punya rencana jangka panjang.",
        correctAnswer = "Melakukan sesuatu harus punya rencana jangka panjang.",
        audioToSpeak = "做事情要有长远的打算。",
        options = listOf(
            "Melakukan sesuatu harus punya rencana jangka panjang.",
            "Ayah pergi menghadiri rapat bisnis.",
            "Biaya produk ini sangat rendah.",
            "Transaksi ini sangat berhasil."
        )
    ),

    Exercise(
        id = "u162_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 参加 了 一个 短期 培训班。",
        targetPinyin = "Jiějie cānjiā le yígè duǎnqī péixùnbān.",
        targetTranslation = "Kakak perempuan mengikuti kelas pelatihan jangka pendek.",
        correctAnswer = "Kakak perempuan mengikuti kelas pelatihan jangka pendek.",
        illustrationRes = 0,
        audioToSpeak = "姐姐参加了一个短期培训班。",
        options = listOf(
            "Kakak perempuan mengikuti kelas pelatihan jangka pendek.",
            "Melakukan sesuatu harus punya rencana jangka panjang.",
            "Tolong gambarkan kampung halamanmu.",
            "Di sini ada tanda dilarang merokok."
        )
    ),

    Exercise(
        id = "u162_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melakukan sesuatu harus punya rencana jangka panjang.",
        targetHanzi = "做 事情 要 有 长远的 打算。",
        targetPinyin = "Zuò shìqing yào yǒu chángyuǎnde dǎsuàn.",
        wordChips = listOf("长远的:chángyuǎnde", "打算。:dǎsuàn.", "做:Zuò", "有:yǒu", "要:yào", "事情:shìqing"),
        correctAnswer = "做,事情,要,有,长远的,打算。",
        illustrationRes = 0,
        audioToSpeak = "做事情要有长远的打算。"
    ),

    Exercise(
        id = "u162_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan mengikuti kelas pelatihan jangka pendek.",
        targetHanzi = "姐姐 参加 了 一个 短期 培训班。",
        targetPinyin = "Jiějie cānjiā le yígè duǎnqī péixùnbān.",
        wordChips = listOf("一个:yígè", "培训班。:péixùnbān.", "姐姐:Jiějie", "了:le", "参加:cānjiā", "短期:duǎnqī"),
        correctAnswer = "姐姐,参加,了,一个,短期,培训班。",
        audioToSpeak = "姐姐参加了一个短期培训班。"
    )
)
