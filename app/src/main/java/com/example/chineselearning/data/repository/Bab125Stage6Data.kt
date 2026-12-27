package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab125Stage6Part1Exercises = listOf(
    Exercise(
        id = "u125_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包含",
        targetPinyin = "bāohán",
        targetTranslation = "Mengandung / mencakup",
        correctAnswer = "Mengandung / mencakup",
        audioToSpeak = "包含",
        pictureOptions = listOf(
            PictureOption("u125_s6_p1_opt1_1", "Mengandung / mencakup", "", R.drawable.art_calendar_clock, true),
            PictureOption("u125_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u125_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u125_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u125_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包括",
        targetPinyin = "bāokuò",
        targetTranslation = "Termasuk / meliputi",
        correctAnswer = "Termasuk / meliputi",
        audioToSpeak = "包括",
        pictureOptions = listOf(
            PictureOption("u125_s6_p1_opt2_1", "Termasuk / meliputi", "", R.drawable.art_rel_care, true),
            PictureOption("u125_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u125_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u125_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u125_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s6_p1_m3_1", "包含", "bāohán", "Mengandung / mencakup"),
            MatchPairItem("u125_s6_p1_m3_2", "包括", "bāokuò", "Termasuk / meliputi"),
            MatchPairItem("u125_s6_p1_m3_3", "补充", "bǔchōng", "Melengkapi / menambah")
        )
    ),

    Exercise(
        id = "u125_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengandung / mencakup",
        sentenceWithBlank = "包含 (________)",
        targetHanzi = "包含",
        targetPinyin = "bāohán",
        correctAnswer = "baohan",
        keyboardKeys = listOf("b", "a", "o", "h", "n", "e", "i", "u", "g", "s", "t", "l"),
        audioToSpeak = "包含"
    ),

    Exercise(
        id = "u125_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Termasuk / meliputi",
        sentenceWithBlank = "包括 (________)",
        targetHanzi = "包括",
        targetPinyin = "bāokuò",
        correctAnswer = "baokuo",
        keyboardKeys = listOf("b", "a", "o", "k", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "包括"
    ),

    Exercise(
        id = "u125_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "费用 包括 早饭 吗？",
        targetPinyin = "Fèiyòng bāokuò zǎofàn ma?",
        targetTranslation = "Apakah biayanya termasuk sarapan?",
        correctAnswer = "Apakah biayanya termasuk sarapan?",
        audioToSpeak = "费用包括早饭吗？",
        options = listOf(
            "Apakah biayanya termasuk sarapan?",
            "Kemasan hadiah ini sangat indah.",
            "Sore ini saya pergi mengirim paket ini lewat pos.",
            "Pegawai toko mengemas kue dengan sangat teliti."
        )
    ),

    Exercise(
        id = "u125_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我想 补充 一 句 话。",
        targetPinyin = "Wǒxiǎng bǔchōng yí jù huà.",
        targetTranslation = "Saya ingin menambahkan satu kalimat.",
        correctAnswer = "Saya ingin menambahkan satu kalimat.",
        illustrationRes = 0,
        audioToSpeak = "我想补充一句话。",
        options = listOf(
            "Saya ingin menambahkan satu kalimat.",
            "Apakah biayanya termasuk sarapan?",
            "Buku ini memuat banyak cerita menarik.",
            "Setelah berolahraga harus segera menambah asupan cairan."
        )
    ),

    Exercise(
        id = "u125_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah biayanya termasuk sarapan?",
        targetHanzi = "费用 包括 早饭 吗？",
        targetPinyin = "Fèiyòng bāokuò zǎofàn ma?",
        wordChips = listOf("费用:Fèiyòng", "包括:bāokuò", "早饭:zǎofàn", "吗？:ma?"),
        correctAnswer = "费用,包括,早饭,吗？",
        illustrationRes = 0,
        audioToSpeak = "费用包括早饭吗？"
    ),

    Exercise(
        id = "u125_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin menambahkan satu kalimat.",
        targetHanzi = "我想 补充 一 句 话。",
        targetPinyin = "Wǒxiǎng bǔchōng yí jù huà.",
        wordChips = listOf("我想:Wǒxiǎng", "补充:bǔchōng", "一:yí", "句:jù", "话。:huà."),
        correctAnswer = "我想,补充,一,句,话。",
        audioToSpeak = "我想补充一句话。"
    )
)

val bab125Stage6Part2Exercises = listOf(
    Exercise(
        id = "u125_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包括",
        targetPinyin = "bāokuò",
        targetTranslation = "Termasuk / meliputi",
        correctAnswer = "Termasuk / meliputi",
        audioToSpeak = "包括",
        pictureOptions = listOf(
            PictureOption("u125_s6_p2_opt1_1", "Termasuk / meliputi", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u125_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u125_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u125_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u125_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补充",
        targetPinyin = "bǔchōng",
        targetTranslation = "Melengkapi / menambah",
        correctAnswer = "Melengkapi / menambah",
        audioToSpeak = "补充",
        pictureOptions = listOf(
            PictureOption("u125_s6_p2_opt2_1", "Melengkapi / menambah", "", R.drawable.art_med_healthy, true),
            PictureOption("u125_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u125_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u125_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u125_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s6_p2_m3_1", "包含", "bāohán", "Mengandung / mencakup"),
            MatchPairItem("u125_s6_p2_m3_2", "包括", "bāokuò", "Termasuk / meliputi"),
            MatchPairItem("u125_s6_p2_m3_3", "补充", "bǔchōng", "Melengkapi / menambah")
        )
    ),

    Exercise(
        id = "u125_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Termasuk / meliputi",
        sentenceWithBlank = "包括 (________)",
        targetHanzi = "包括",
        targetPinyin = "bāokuò",
        correctAnswer = "baokuo",
        keyboardKeys = listOf("b", "a", "o", "k", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "包括"
    ),

    Exercise(
        id = "u125_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melengkapi / menambah",
        sentenceWithBlank = "补充 (________)",
        targetHanzi = "补充",
        targetPinyin = "bǔchōng",
        correctAnswer = "buchong",
        keyboardKeys = listOf("b", "u", "c", "h", "o", "n", "g", "a", "e", "i", "s", "t"),
        audioToSpeak = "补充"
    ),

    Exercise(
        id = "u125_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 书 包含了 很多 有趣 故事。",
        targetPinyin = "Zhèběn shū bāohánle hěnduō yǒuqù gùshi.",
        targetTranslation = "Buku ini memuat banyak cerita menarik.",
        correctAnswer = "Buku ini memuat banyak cerita menarik.",
        audioToSpeak = "这本书包含了很多有趣故事。",
        options = listOf(
            "Buku ini memuat banyak cerita menarik.",
            "Sore ini saya pergi mengirim paket ini lewat pos.",
            "Pegawai toko mengemas kue dengan sangat teliti.",
            "Silakan pindai kode QR ini."
        )
    ),

    Exercise(
        id = "u125_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "运动 后 要 及时 补充 水分。",
        targetPinyin = "Yùndòng hòu yào jíshí bǔchōng shuǐfèn.",
        targetTranslation = "Setelah berolahraga harus segera menambah asupan cairan.",
        correctAnswer = "Setelah berolahraga harus segera menambah asupan cairan.",
        illustrationRes = 0,
        audioToSpeak = "运动后要及时补充水分。",
        options = listOf(
            "Setelah berolahraga harus segera menambah asupan cairan.",
            "Saya ingin menambahkan satu kalimat.",
            "Buku ini memuat banyak cerita menarik.",
            "Dia memiliki keluarga yang bahagia."
        )
    ),

    Exercise(
        id = "u125_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ini memuat banyak cerita menarik.",
        targetHanzi = "这本 书 包含了 很多 有趣 故事。",
        targetPinyin = "Zhèběn shū bāohánle hěnduō yǒuqù gùshi.",
        wordChips = listOf("这本:Zhèběn", "书:shū", "包含了:bāohánle", "很多:hěnduō", "有趣:yǒuqù", "故事。:gùshi."),
        correctAnswer = "这本,书,包含了,很多,有趣,故事。",
        illustrationRes = 0,
        audioToSpeak = "这本书包含了很多有趣故事。"
    ),

    Exercise(
        id = "u125_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berolahraga harus segera menambah asupan cairan.",
        targetHanzi = "运动 后 要 及时 补充 水分。",
        targetPinyin = "Yùndòng hòu yào jíshí bǔchōng shuǐfèn.",
        wordChips = listOf("运动:Yùndòng", "后:hòu", "要:yào", "及时:jíshí", "补充:bǔchōng", "水分。:shuǐfèn."),
        correctAnswer = "运动,后,要,及时,补充,水分。",
        audioToSpeak = "运动后要及时补充水分。"
    )
)
