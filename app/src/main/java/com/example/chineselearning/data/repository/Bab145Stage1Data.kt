package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab145Stage1Part1Exercises = listOf(
    Exercise(
        id = "u145_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "房间里光线很好。",
        targetPinyin = "Fángjiān lǐ guāngxiàn hěn hǎo.",
        targetTranslation = "Cahaya di dalam kamar sangat bagus.",
        dialogueSpeakerText = "未来一片光明。",
        dialogueSpeakerPinyin = "Wèilái yīpiàn guāngmíng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("光线:guāngxiàn", "房间:Fángjiān", "好。:hǎo.", "很:hěn", "里:lǐ"),
        correctAnswer = "房间,里,光线,很,好。",
        audioToSpeak = "房间里光线很好。"
    ),
    Exercise(
        id = "u145_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "未来一片光明。",
        targetPinyin = "Wèilái yīpiàn guāngmíng.",
        targetTranslation = "Masa depan sangat cerah.",
        dialogueSpeakerText = "房间里光线很好。",
        dialogueSpeakerPinyin = "Fángjiān lǐ guāngxiàn hěn hǎo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("光明。:guāngmíng.", "未来:Wèilái", "一片:yīpiàn"),
        correctAnswer = "未来,一片,光明。",
        audioToSpeak = "未来一片光明。"
    ),
    Exercise(
        id = "u145_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "房间里光线很好。",
        targetPinyin = "Fángjiān lǐ guāngxiàn hěn hǎo.",
        targetTranslation = "Cahaya di dalam kamar sangat bagus.",
        sentenceWithBlank = "____ 里 光线 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("房间:Fángjiān", "好。:hǎo.", "光线:guāngxiàn", "很:hěn"),
        correctAnswer = "房间,好。",
        audioToSpeak = "房间里光线很好。"
    ),
    Exercise(
        id = "u145_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "未来一片光明。",
        targetPinyin = "Wèilái yīpiàn guāngmíng.",
        targetTranslation = "Masa depan sangat cerah.",
        sentenceWithBlank = "____ 一片 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("未来:Wèilái", "光明。:guāngmíng.", "一片:yīpiàn", "光线:guāngxiàn"),
        correctAnswer = "未来,光明。",
        audioToSpeak = "未来一片光明。"
    ),
    Exercise(
        id = "u145_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光线",
        targetPinyin = "guāngxiàn",
        targetTranslation = "cahaya, sinar",
        correctAnswer = "cahaya, sinar",
        audioToSpeak = "光线",
        pictureOptions = listOf(
            PictureOption("u145_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s1_p1_opt1_1", "cahaya, sinar", "", R.drawable.art_sun_morning, true),
            PictureOption("u145_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u145_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u145_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灯光",
        targetPinyin = "dēngguāng",
        targetTranslation = "cahaya lampu",
        correctAnswer = "cahaya lampu",
        audioToSpeak = "灯光",
        pictureOptions = listOf(
            PictureOption("u145_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s1_p1_opt2_1", "cahaya lampu", "", R.drawable.art_sun_morning, true),
            PictureOption("u145_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u145_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光明",
        targetPinyin = "guāngmíng",
        targetTranslation = "terang, cerah",
        correctAnswer = "terang, cerah",
        audioToSpeak = "光明",
        pictureOptions = listOf(
            PictureOption("u145_s1_p1_q3_pc1_opt4", "terang, cerah", "", R.drawable.art_sun_morning, true),
            PictureOption("u145_s1_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u145_s1_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u145_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s1_p1_m3_1", "光线", "guāngxiàn", "cahaya, sinar"),
            MatchPairItem("u145_s1_p1_m3_2", "灯光", "dēngguāng", "cahaya lampu"),
            MatchPairItem("u145_s1_p1_m3_3", "光明", "guāngmíng", "terang, cerah")
        )
    ),

    Exercise(
        id = "u145_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cahaya, sinar",
        sentenceWithBlank = "光线 (________)",
        targetHanzi = "光线",
        targetPinyin = "guāngxiàn",
        correctAnswer = "guangxian",
        keyboardKeys = listOf("g", "u", "a", "n", "x", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "光线"
    ),

    Exercise(
        id = "u145_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cahaya lampu",
        sentenceWithBlank = "灯光 (________)",
        targetHanzi = "灯光",
        targetPinyin = "dēngguāng",
        correctAnswer = "dengguang",
        keyboardKeys = listOf("d", "e", "n", "g", "u", "a", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "灯光"
    ),

    Exercise(
        id = "u145_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房间 里 光线 很 好。",
        targetPinyin = "Fángjiān lǐ guāngxiàn hěn hǎo.",
        targetTranslation = "Cahaya di dalam kamar sangat bagus.",
        correctAnswer = "Cahaya di dalam kamar sangat bagus.",
        audioToSpeak = "房间里光线很好。",
        options = listOf(
            "Cahaya di dalam kamar sangat bagus.",
            "Di dalam ruangan agak gelap.",
            "Langit sudah gelap.",
            "Dia memakai sehelai kemeja putih."
        )
    ),

    Exercise(
        id = "u145_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "未来 一片 光明。",
        targetPinyin = "Wèilái yīpiàn guāngmíng.",
        targetTranslation = "Masa depan sangat cerah.",
        correctAnswer = "Masa depan sangat cerah.",
        illustrationRes = 0,
        audioToSpeak = "未来一片光明。",
        options = listOf(
            "Masa depan sangat cerah.",
            "Dia memakai sehelai kemeja putih.",
            "Hari sudah gelap, tolong nyalakan lampu.",
            "Apel merah sangat manis."
        )
    ),

    Exercise(
        id = "u145_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cahaya di dalam kamar sangat bagus.",
        targetHanzi = "房间 里 光线 很 好。",
        targetPinyin = "Fángjiān lǐ guāngxiàn hěn hǎo.",
        wordChips = listOf("光线:guāngxiàn", "房间:Fángjiān", "好。:hǎo.", "很:hěn", "里:lǐ"),
        correctAnswer = "房间,里,光线,很,好。",
        illustrationRes = 0,
        audioToSpeak = "房间里光线很好。"
    ),

    Exercise(
        id = "u145_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masa depan sangat cerah.",
        targetHanzi = "未来 一片 光明。",
        targetPinyin = "Wèilái yīpiàn guāngmíng.",
        wordChips = listOf("光明。:guāngmíng.", "未来:Wèilái", "一片:yīpiàn"),
        correctAnswer = "未来,一片,光明。",
        audioToSpeak = "未来一片光明。"
    )
)

val bab145Stage1Part2Exercises = listOf(
    Exercise(
        id = "u145_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灯光",
        targetPinyin = "dēngguāng",
        targetTranslation = "cahaya lampu",
        correctAnswer = "cahaya lampu",
        audioToSpeak = "灯光",
        pictureOptions = listOf(
            PictureOption("u145_s1_p2_opt1_1", "cahaya lampu", "", R.drawable.art_sun_morning, true),
            PictureOption("u145_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u145_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u145_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光明",
        targetPinyin = "guāngmíng",
        targetTranslation = "terang, cerah",
        correctAnswer = "terang, cerah",
        audioToSpeak = "光明",
        pictureOptions = listOf(
            PictureOption("u145_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s1_p2_opt2_1", "terang, cerah", "", R.drawable.art_sun_morning, true),
            PictureOption("u145_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u145_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u145_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光线",
        targetPinyin = "guāngxiàn",
        targetTranslation = "cahaya, sinar",
        correctAnswer = "cahaya, sinar",
        audioToSpeak = "光线",
        pictureOptions = listOf(
            PictureOption("u145_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s1_p2_q3_pc1_opt2", "cahaya, sinar", "", R.drawable.art_sun_morning, true),
            PictureOption("u145_s1_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u145_s1_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u145_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s1_p2_m3_1", "光线", "guāngxiàn", "cahaya, sinar"),
            MatchPairItem("u145_s1_p2_m3_2", "灯光", "dēngguāng", "cahaya lampu"),
            MatchPairItem("u145_s1_p2_m3_3", "光明", "guāngmíng", "terang, cerah")
        )
    ),

    Exercise(
        id = "u145_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cahaya lampu",
        sentenceWithBlank = "灯光 (________)",
        targetHanzi = "灯光",
        targetPinyin = "dēngguāng",
        correctAnswer = "dengguang",
        keyboardKeys = listOf("d", "e", "n", "g", "u", "a", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "灯光"
    ),

    Exercise(
        id = "u145_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terang, cerah",
        sentenceWithBlank = "光明 (________)",
        targetHanzi = "光明",
        targetPinyin = "guāngmíng",
        correctAnswer = "guangming",
        keyboardKeys = listOf("g", "u", "a", "n", "m", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "光明"
    ),

    Exercise(
        id = "u145_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 城市 的 灯光 真 美丽。",
        targetPinyin = "Wǎnshang chéngshì de dēngguāng zhēn měilì.",
        targetTranslation = "Cahaya lampu kota pada malam hari sungguh indah.",
        correctAnswer = "Cahaya lampu kota pada malam hari sungguh indah.",
        audioToSpeak = "晚上城市的灯光真美丽。",
        options = listOf(
            "Cahaya lampu kota pada malam hari sungguh indah.",
            "Langit sudah gelap.",
            "Dia memakai sehelai kemeja putih.",
            "Hari sudah gelap, tolong nyalakan lampu."
        )
    ),

    Exercise(
        id = "u145_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "光线 太 暗 不要 看 书。",
        targetPinyin = "Guāngxiàn tài àn bùyào kàn shū.",
        targetTranslation = "Cahaya terlalu redup, jangan membaca buku.",
        correctAnswer = "Cahaya terlalu redup, jangan membaca buku.",
        illustrationRes = 0,
        audioToSpeak = "光线太暗不要看书。",
        options = listOf(
            "Cahaya terlalu redup, jangan membaca buku.",
            "Hari sudah gelap, tolong nyalakan lampu.",
            "Apel merah sangat manis.",
            "Ibu membeli timun."
        )
    ),

    Exercise(
        id = "u145_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cahaya lampu kota pada malam hari sungguh indah.",
        targetHanzi = "晚上 城市 的 灯光 真 美丽。",
        targetPinyin = "Wǎnshang chéngshì de dēngguāng zhēn měilì.",
        wordChips = listOf("的:de", "真:zhēn", "美丽。:měilì.", "城市:chéngshì", "灯光:dēngguāng", "晚上:Wǎnshang"),
        correctAnswer = "晚上,城市,的,灯光,真,美丽。",
        illustrationRes = 0,
        audioToSpeak = "晚上城市的灯光真美丽。"
    ),

    Exercise(
        id = "u145_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cahaya terlalu redup, jangan membaca buku.",
        targetHanzi = "光线 太 暗 不要 看 书。",
        targetPinyin = "Guāngxiàn tài àn bùyào kàn shū.",
        wordChips = listOf("暗:àn", "不要:bùyào", "看:kàn", "书。:shū.", "太:tài", "光线:Guāngxiàn"),
        correctAnswer = "光线,太,暗,不要,看,书。",
        audioToSpeak = "光线太暗不要看书。"
    )
)
