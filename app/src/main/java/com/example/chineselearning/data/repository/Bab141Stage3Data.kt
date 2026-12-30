package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab141Stage3Part1Exercises = listOf(
    Exercise(
        id = "u141_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机需要充电了。",
        targetPinyin = "Shǒujī xūyào chōngdiàn le.",
        targetTranslation = "Ponsel perlu diisi dayanya.",
        dialogueSpeakerText = "车厢里很干净。",
        dialogueSpeakerPinyin = "Chēxiāng lǐ hěn gānjìng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "充电:chōngdiàn", "手机:Shǒujī", "需要:xūyào"),
        correctAnswer = "手机,需要,充电,了。",
        audioToSpeak = "手机需要充电了。"
    ),
    Exercise(
        id = "u141_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "车厢里很干净。",
        targetPinyin = "Chēxiāng lǐ hěn gānjìng.",
        targetTranslation = "Di dalam gerbong kereta sangat bersih.",
        dialogueSpeakerText = "手机需要充电了。",
        dialogueSpeakerPinyin = "Shǒujī xūyào chōngdiàn le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "车厢:Chēxiāng", "里:lǐ", "干净。:gānjìng."),
        correctAnswer = "车厢,里,很,干净。",
        audioToSpeak = "车厢里很干净。"
    ),
    Exercise(
        id = "u141_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机需要充电了。",
        targetPinyin = "Shǒujī xūyào chōngdiàn le.",
        targetTranslation = "Ponsel perlu diisi dayanya.",
        sentenceWithBlank = "____ 需要 充电 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "了。:le.", "充电:chōngdiàn", "需要:xūyào"),
        correctAnswer = "手机,了。",
        audioToSpeak = "手机需要充电了。"
    ),
    Exercise(
        id = "u141_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "车厢里很干净。",
        targetPinyin = "Chēxiāng lǐ hěn gānjìng.",
        targetTranslation = "Di dalam gerbong kereta sangat bersih.",
        sentenceWithBlank = "____ 里 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("车厢:Chēxiāng", "干净。:gānjìng.", "很:hěn", "里:lǐ"),
        correctAnswer = "车厢,干净。",
        audioToSpeak = "车厢里很干净。"
    ),
    Exercise(
        id = "u141_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电动",
        targetPinyin = "diàndòng",
        targetTranslation = "bertenaga listrik",
        correctAnswer = "bertenaga listrik",
        audioToSpeak = "电动",
        pictureOptions = listOf(
            PictureOption("u141_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u141_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u141_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s3_p1_opt1_1", "bertenaga listrik", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u141_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充电",
        targetPinyin = "chōngdiàn",
        targetTranslation = "mengisi daya",
        correctAnswer = "mengisi daya",
        audioToSpeak = "充电",
        pictureOptions = listOf(
            PictureOption("u141_s3_p1_opt2_1", "mengisi daya", "", R.drawable.art_weather_sunny, true),
            PictureOption("u141_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u141_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u141_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u141_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车厢",
        targetPinyin = "chēxiāng",
        targetTranslation = "gerbong kereta",
        correctAnswer = "gerbong kereta",
        audioToSpeak = "车厢",
        pictureOptions = listOf(
            PictureOption("u141_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u141_s3_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s3_p1_q3_pc1_opt1", "gerbong kereta", "", R.drawable.art_trans_car, true),
            PictureOption("u141_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u141_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s3_p1_m3_1", "电动", "diàndòng", "bertenaga listrik"),
            MatchPairItem("u141_s3_p1_m3_2", "充电", "chōngdiàn", "mengisi daya"),
            MatchPairItem("u141_s3_p1_m3_3", "车厢", "chēxiāng", "gerbong kereta")
        )
    ),

    Exercise(
        id = "u141_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertenaga listrik",
        sentenceWithBlank = "电动 (________)",
        targetHanzi = "电动",
        targetPinyin = "diàndòng",
        correctAnswer = "diandong",
        keyboardKeys = listOf("d", "i", "a", "n", "o", "g", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "电动"
    ),

    Exercise(
        id = "u141_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengisi daya",
        sentenceWithBlank = "充电 (________)",
        targetHanzi = "充电",
        targetPinyin = "chōngdiàn",
        correctAnswer = "chongdian",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "d", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "充电"
    ),

    Exercise(
        id = "u141_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 需要 充电 了。",
        targetPinyin = "Shǒujī xūyào chōngdiàn le.",
        targetTranslation = "Ponsel perlu diisi dayanya.",
        correctAnswer = "Ponsel perlu diisi dayanya.",
        audioToSpeak = "手机需要充电了。",
        options = listOf(
            "Ponsel perlu diisi dayanya.",
            "Kita harus memanfaatkan waktu setiap hari dengan baik.",
            "Di dalam gerbong kereta sangat bersih.",
            "Ayah membeli sebuah sepeda listrik."
        )
    ),

    Exercise(
        id = "u141_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "车厢 里 很 干净。",
        targetPinyin = "Chēxiāng lǐ hěn gānjìng.",
        targetTranslation = "Di dalam gerbong kereta sangat bersih.",
        correctAnswer = "Di dalam gerbong kereta sangat bersih.",
        illustrationRes = 0,
        audioToSpeak = "车厢里很干净。",
        options = listOf(
            "Di dalam gerbong kereta sangat bersih.",
            "Silakan minum segelas air matang.",
            "Menyewa rumah perlu membayar uang jaminan.",
            "Cincin emas ini sangat berharga."
        )
    ),

    Exercise(
        id = "u141_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel perlu diisi dayanya.",
        targetHanzi = "手机 需要 充电 了。",
        targetPinyin = "Shǒujī xūyào chōngdiàn le.",
        wordChips = listOf("了。:le.", "充电:chōngdiàn", "手机:Shǒujī", "需要:xūyào"),
        correctAnswer = "手机,需要,充电,了。",
        illustrationRes = 0,
        audioToSpeak = "手机需要充电了。"
    ),

    Exercise(
        id = "u141_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam gerbong kereta sangat bersih.",
        targetHanzi = "车厢 里 很 干净。",
        targetPinyin = "Chēxiāng lǐ hěn gānjìng.",
        wordChips = listOf("很:hěn", "车厢:Chēxiāng", "里:lǐ", "干净。:gānjìng."),
        correctAnswer = "车厢,里,很,干净。",
        audioToSpeak = "车厢里很干净。"
    )
)

val bab141Stage3Part2Exercises = listOf(
    Exercise(
        id = "u141_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充电",
        targetPinyin = "chōngdiàn",
        targetTranslation = "mengisi daya",
        correctAnswer = "mengisi daya",
        audioToSpeak = "充电",
        pictureOptions = listOf(
            PictureOption("u141_s3_p2_opt1_1", "mengisi daya", "", R.drawable.art_weather_sunny, true),
            PictureOption("u141_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u141_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车厢",
        targetPinyin = "chēxiāng",
        targetTranslation = "gerbong kereta",
        correctAnswer = "gerbong kereta",
        audioToSpeak = "车厢",
        pictureOptions = listOf(
            PictureOption("u141_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u141_s3_p2_opt2_1", "gerbong kereta", "", R.drawable.art_trans_car, true),
            PictureOption("u141_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u141_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电动",
        targetPinyin = "diàndòng",
        targetTranslation = "bertenaga listrik",
        correctAnswer = "bertenaga listrik",
        audioToSpeak = "电动",
        pictureOptions = listOf(
            PictureOption("u141_s3_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u141_s3_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s3_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u141_s3_p2_q3_pc1_opt3", "bertenaga listrik", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u141_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s3_p2_m3_1", "电动", "diàndòng", "bertenaga listrik"),
            MatchPairItem("u141_s3_p2_m3_2", "充电", "chōngdiàn", "mengisi daya"),
            MatchPairItem("u141_s3_p2_m3_3", "车厢", "chēxiāng", "gerbong kereta")
        )
    ),

    Exercise(
        id = "u141_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengisi daya",
        sentenceWithBlank = "充电 (________)",
        targetHanzi = "充电",
        targetPinyin = "chōngdiàn",
        correctAnswer = "chongdian",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "d", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "充电"
    ),

    Exercise(
        id = "u141_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gerbong kereta",
        sentenceWithBlank = "车厢 (________)",
        targetHanzi = "车厢",
        targetPinyin = "chēxiāng",
        correctAnswer = "chexiang",
        keyboardKeys = listOf("c", "h", "e", "x", "i", "a", "n", "g", "o", "u", "s", "t"),
        audioToSpeak = "车厢"
    ),

    Exercise(
        id = "u141_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 买 了 一辆 电动 自行车。",
        targetPinyin = "Bàba mǎi le yīliàng diàndòng zìxíngchē.",
        targetTranslation = "Ayah membeli sebuah sepeda listrik.",
        correctAnswer = "Ayah membeli sebuah sepeda listrik.",
        audioToSpeak = "爸爸买了一辆电动自行车。",
        options = listOf(
            "Ayah membeli sebuah sepeda listrik.",
            "Ponsel perlu diisi dayanya.",
            "Di dalam gerbong kereta sangat bersih.",
            "Gerbong kereta penuh dengan penumpang."
        )
    ),

    Exercise(
        id = "u141_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "火车 车厢 里 坐满 了 乘客。",
        targetPinyin = "Huǒchē chēxiāng lǐ zuòmǎn le chéngkè.",
        targetTranslation = "Gerbong kereta penuh dengan penumpang.",
        correctAnswer = "Gerbong kereta penuh dengan penumpang.",
        illustrationRes = 0,
        audioToSpeak = "火车车厢里坐满了乘客。",
        options = listOf(
            "Gerbong kereta penuh dengan penumpang.",
            "Menyewa rumah perlu membayar uang jaminan.",
            "Cincin emas ini sangat berharga.",
            "Air matang di dalam gelas masih sangat panas."
        )
    ),

    Exercise(
        id = "u141_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah membeli sebuah sepeda listrik.",
        targetHanzi = "爸爸 买 了 一辆 电动 自行车。",
        targetPinyin = "Bàba mǎi le yīliàng diàndòng zìxíngchē.",
        wordChips = listOf("自行车。:zìxíngchē.", "一辆:yīliàng", "了:le", "爸爸:Bàba", "买:mǎi", "电动:diàndòng"),
        correctAnswer = "爸爸,买,了,一辆,电动,自行车。",
        illustrationRes = 0,
        audioToSpeak = "爸爸买了一辆电动自行车。"
    ),

    Exercise(
        id = "u141_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gerbong kereta penuh dengan penumpang.",
        targetHanzi = "火车 车厢 里 坐满 了 乘客。",
        targetPinyin = "Huǒchē chēxiāng lǐ zuòmǎn le chéngkè.",
        wordChips = listOf("了:le", "坐满:zuòmǎn", "车厢:chēxiāng", "里:lǐ", "火车:Huǒchē", "乘客。:chéngkè."),
        correctAnswer = "火车,车厢,里,坐满,了,乘客。",
        audioToSpeak = "火车车厢里坐满了乘客。"
    )
)
