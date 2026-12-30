package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab125Stage6Part1Exercises = listOf(
    Exercise(
        id = "u125_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "费用包括早饭吗？",
        targetPinyin = "Fèiyòng bāokuò zǎofàn ma?",
        targetTranslation = "Apakah biayanya termasuk sarapan?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("吗？:ma?", "包括:bāokuò", "早饭:zǎofàn", "费用:Fèiyòng"),
        correctAnswer = "费用,包括,早饭,吗？",
        audioToSpeak = "费用包括早饭吗？"
    ),
    Exercise(
        id = "u125_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想补充一句话。",
        targetPinyin = "Wǒxiǎng bǔchōng yí jù huà.",
        targetTranslation = "Saya ingin menambahkan satu kalimat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("句:jù", "我想:Wǒxiǎng", "一:yí", "补充:bǔchōng", "话。:huà."),
        correctAnswer = "我想,补充,一,句,话。",
        audioToSpeak = "我想补充一句话。"
    ),
    Exercise(
        id = "u125_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "费用包括早饭吗？",
        targetPinyin = "Fèiyòng bāokuò zǎofàn ma?",
        targetTranslation = "Apakah biayanya termasuk sarapan?",
        sentenceWithBlank = "____ 包括 早饭 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("费用:Fèiyòng", "吗？:ma?", "包括:bāokuò", "早饭:zǎofàn"),
        correctAnswer = "费用,吗？",
        audioToSpeak = "费用包括早饭吗？"
    ),
    Exercise(
        id = "u125_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想补充一句话。",
        targetPinyin = "Wǒxiǎng bǔchōng yí jù huà.",
        targetTranslation = "Saya ingin menambahkan satu kalimat.",
        sentenceWithBlank = "____ 补充 一 句 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我想:Wǒxiǎng", "话。:huà.", "句:jù", "一:yí"),
        correctAnswer = "我想,话。",
        audioToSpeak = "我想补充一句话。"
    ),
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
            PictureOption("u125_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u125_s6_p1_opt1_1", "Mengandung / mencakup", "", R.drawable.art_cloth_bag, true),
            PictureOption("u125_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u125_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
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
            PictureOption("u125_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u125_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u125_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u125_s6_p1_opt2_1", "Termasuk / meliputi", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u125_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补充",
        targetPinyin = "bǔchōng",
        targetTranslation = "Melengkapi / menambah",
        correctAnswer = "Melengkapi / menambah",
        audioToSpeak = "补充",
        pictureOptions = listOf(
            PictureOption("u125_s6_p1_q3_pc1_opt1", "Melengkapi / menambah", "", R.drawable.art_work_clipboard, true),
            PictureOption("u125_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u125_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u125_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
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
        wordChips = listOf("吗？:ma?", "包括:bāokuò", "早饭:zǎofàn", "费用:Fèiyòng"),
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
        wordChips = listOf("句:jù", "我想:Wǒxiǎng", "一:yí", "补充:bǔchōng", "话。:huà."),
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
            PictureOption("u125_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u125_s6_p2_opt1_1", "Termasuk / meliputi", "", R.drawable.art_cloth_bag, true),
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
            PictureOption("u125_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u125_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u125_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u125_s6_p2_opt2_1", "Melengkapi / menambah", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u125_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包含",
        targetPinyin = "bāohán",
        targetTranslation = "Mengandung / mencakup",
        correctAnswer = "Mengandung / mencakup",
        audioToSpeak = "包含",
        pictureOptions = listOf(
            PictureOption("u125_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u125_s6_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u125_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u125_s6_p2_q3_pc1_opt4", "Mengandung / mencakup", "", R.drawable.art_cloth_bag, true)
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
        wordChips = listOf("有趣:yǒuqù", "书:shū", "很多:hěnduō", "故事。:gùshi.", "这本:Zhèběn", "包含了:bāohánle"),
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
        wordChips = listOf("水分。:shuǐfèn.", "补充:bǔchōng", "及时:jíshí", "要:yào", "后:hòu", "运动:Yùndòng"),
        correctAnswer = "运动,后,要,及时,补充,水分。",
        audioToSpeak = "运动后要及时补充水分。"
    )
)
