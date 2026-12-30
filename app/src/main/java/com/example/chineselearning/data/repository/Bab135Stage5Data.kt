package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab135Stage5Part1Exercises = listOf(
    Exercise(
        id = "u135_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他连忙站起来。",
        targetPinyin = "Tā liánmáng zhàn qǐlái.",
        targetTranslation = "Dia buru-buru berdiri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("连忙:liánmáng", "起来。:qǐlái.", "他:Tā", "站:zhàn"),
        correctAnswer = "他,连忙,站,起来。",
        audioToSpeak = "他连忙站起来。"
    ),
    Exercise(
        id = "u135_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮忙称一下苹果。",
        targetPinyin = "Qǐng bāngmáng chēng yíxià píngguǒ.",
        targetTranslation = "Tolong bantu timbang apelnya sebentar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("苹果。:píngguǒ.", "称:chēng", "请:Qǐng", "一下:yíxià", "帮忙:bāngmáng"),
        correctAnswer = "请,帮忙,称,一下,苹果。",
        audioToSpeak = "请帮忙称一下苹果。"
    ),
    Exercise(
        id = "u135_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他连忙站起来。",
        targetPinyin = "Tā liánmáng zhàn qǐlái.",
        targetTranslation = "Dia buru-buru berdiri.",
        sentenceWithBlank = "____ 连忙 站 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "起来。:qǐlái.", "连忙:liánmáng", "站:zhàn"),
        correctAnswer = "他,起来。",
        audioToSpeak = "他连忙站起来。"
    ),
    Exercise(
        id = "u135_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮忙称一下苹果。",
        targetPinyin = "Qǐng bāngmáng chēng yíxià píngguǒ.",
        targetTranslation = "Tolong bantu timbang apelnya sebentar.",
        sentenceWithBlank = "____ 帮忙 称 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "苹果。:píngguǒ.", "称:chēng", "一下:yíxià"),
        correctAnswer = "请,苹果。",
        audioToSpeak = "请帮忙称一下苹果。"
    ),
    Exercise(
        id = "u135_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连忙",
        targetPinyin = "liánmáng",
        targetTranslation = "buru-buru, segera",
        correctAnswer = "buru-buru, segera",
        audioToSpeak = "连忙",
        pictureOptions = listOf(
            PictureOption("u135_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u135_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u135_s5_p1_opt1_1", "buru-buru, segera", "", R.drawable.art_etq_bow, true),
            PictureOption("u135_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u135_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捡",
        targetPinyin = "jiǎn",
        targetTranslation = "memungut, mengambil",
        correctAnswer = "memungut, mengambil",
        audioToSpeak = "捡",
        pictureOptions = listOf(
            PictureOption("u135_s5_p1_opt2_1", "memungut, mengambil", "", R.drawable.art_etq_gift, true),
            PictureOption("u135_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u135_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u135_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称",
        targetPinyin = "chēng",
        targetTranslation = "menimbang",
        correctAnswer = "menimbang",
        audioToSpeak = "称",
        pictureOptions = listOf(
            PictureOption("u135_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u135_s5_p1_q3_pc1_opt3", "menimbang", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u135_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u135_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s5_p1_m3_1", "连忙", "liánmáng", "buru-buru, segera"),
            MatchPairItem("u135_s5_p1_m3_2", "捡", "jiǎn", "memungut, mengambil"),
            MatchPairItem("u135_s5_p1_m3_3", "称", "chēng", "menimbang")
        )
    ),

    Exercise(
        id = "u135_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buru-buru, segera",
        sentenceWithBlank = "连忙 (________)",
        targetHanzi = "连忙",
        targetPinyin = "liánmáng",
        correctAnswer = "lianmang",
        keyboardKeys = listOf("l", "i", "a", "n", "m", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "连忙"
    ),

    Exercise(
        id = "u135_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memungut, mengambil",
        sentenceWithBlank = "捡 (________)",
        targetHanzi = "捡",
        targetPinyin = "jiǎn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "捡"
    ),

    Exercise(
        id = "u135_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 连忙 站 起来。",
        targetPinyin = "Tā liánmáng zhàn qǐlái.",
        targetTranslation = "Dia buru-buru berdiri.",
        correctAnswer = "Dia buru-buru berdiri.",
        audioToSpeak = "他连忙站起来。",
        options = listOf(
            "Dia buru-buru berdiri.",
            "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan.",
            "Dia sedang mencari kunci.",
            "Tolong jelaskan lebih spesifik."
        )
    ),

    Exercise(
        id = "u135_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 帮忙 称 一下 苹果。",
        targetPinyin = "Qǐng bāngmáng chēng yíxià píngguǒ.",
        targetTranslation = "Tolong bantu timbang apelnya sebentar.",
        correctAnswer = "Tolong bantu timbang apelnya sebentar.",
        illustrationRes = 0,
        audioToSpeak = "请帮忙称一下苹果。",
        options = listOf(
            "Tolong bantu timbang apelnya sebentar.",
            "Dompet jatuh ke tanah, dia segera memungutnya.",
            "Saat beli buah, penjual membantu saya menimbang beratnya.",
            "Anjing kecil menggoyangkan ekornya."
        )
    ),

    Exercise(
        id = "u135_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia buru-buru berdiri.",
        targetHanzi = "他 连忙 站 起来。",
        targetPinyin = "Tā liánmáng zhàn qǐlái.",
        wordChips = listOf("连忙:liánmáng", "起来。:qǐlái.", "他:Tā", "站:zhàn"),
        correctAnswer = "他,连忙,站,起来。",
        illustrationRes = 0,
        audioToSpeak = "他连忙站起来。"
    ),

    Exercise(
        id = "u135_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bantu timbang apelnya sebentar.",
        targetHanzi = "请 帮忙 称 一下 苹果。",
        targetPinyin = "Qǐng bāngmáng chēng yíxià píngguǒ.",
        wordChips = listOf("苹果。:píngguǒ.", "称:chēng", "请:Qǐng", "一下:yíxià", "帮忙:bāngmáng"),
        correctAnswer = "请,帮忙,称,一下,苹果。",
        audioToSpeak = "请帮忙称一下苹果。"
    )
)

val bab135Stage5Part2Exercises = listOf(
    Exercise(
        id = "u135_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捡",
        targetPinyin = "jiǎn",
        targetTranslation = "memungut, mengambil",
        correctAnswer = "memungut, mengambil",
        audioToSpeak = "捡",
        pictureOptions = listOf(
            PictureOption("u135_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u135_s5_p2_opt1_1", "memungut, mengambil", "", R.drawable.art_gram_future, true),
            PictureOption("u135_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u135_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u135_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称",
        targetPinyin = "chēng",
        targetTranslation = "menimbang",
        correctAnswer = "menimbang",
        audioToSpeak = "称",
        pictureOptions = listOf(
            PictureOption("u135_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u135_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s5_p2_opt2_1", "menimbang", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u135_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u135_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连忙",
        targetPinyin = "liánmáng",
        targetTranslation = "buru-buru, segera",
        correctAnswer = "buru-buru, segera",
        audioToSpeak = "连忙",
        pictureOptions = listOf(
            PictureOption("u135_s5_p2_q3_pc1_opt1", "buru-buru, segera", "", R.drawable.art_etq_bow, true),
            PictureOption("u135_s5_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u135_s5_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u135_s5_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u135_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s5_p2_m3_1", "连忙", "liánmáng", "buru-buru, segera"),
            MatchPairItem("u135_s5_p2_m3_2", "捡", "jiǎn", "memungut, mengambil"),
            MatchPairItem("u135_s5_p2_m3_3", "称", "chēng", "menimbang")
        )
    ),

    Exercise(
        id = "u135_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memungut, mengambil",
        sentenceWithBlank = "捡 (________)",
        targetHanzi = "捡",
        targetPinyin = "jiǎn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "捡"
    ),

    Exercise(
        id = "u135_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menimbang",
        sentenceWithBlank = "称 (________)",
        targetHanzi = "称",
        targetPinyin = "chēng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "称"
    ),

    Exercise(
        id = "u135_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "钱包掉 地上了， 她 连忙 捡 起来。",
        targetPinyin = "Qiánbāodiào dìshàngle, tā liánmáng jiǎn qǐlái.",
        targetTranslation = "Dompet jatuh ke tanah, dia segera memungutnya.",
        correctAnswer = "Dompet jatuh ke tanah, dia segera memungutnya.",
        audioToSpeak = "钱包掉地上了，她连忙捡起来。",
        options = listOf(
            "Dompet jatuh ke tanah, dia segera memungutnya.",
            "Dia sedang mencari kunci.",
            "Tolong jelaskan lebih spesifik.",
            "Kunci kesuksesan terletak pada ketekunan berusaha setiap hari."
        )
    ),

    Exercise(
        id = "u135_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "买水果 时 老板 帮我 称了 重量。",
        targetPinyin = "Mǎishuǐguǒ shí lǎobǎn bāngwǒ chēngle zhòngliàng.",
        targetTranslation = "Saat beli buah, penjual membantu saya menimbang beratnya.",
        correctAnswer = "Saat beli buah, penjual membantu saya menimbang beratnya.",
        illustrationRes = 0,
        audioToSpeak = "买水果时老板帮我称了重量。",
        options = listOf(
            "Saat beli buah, penjual membantu saya menimbang beratnya.",
            "Dompet jatuh ke tanah, dia segera memungutnya.",
            "Anjing kecil menggoyangkan ekornya.",
            "Tempat ini sangat misterius."
        )
    ),

    Exercise(
        id = "u135_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dompet jatuh ke tanah, dia segera memungutnya.",
        targetHanzi = "钱包掉 地上了， 她 连忙 捡 起来。",
        targetPinyin = "Qiánbāodiào dìshàngle, tā liánmáng jiǎn qǐlái.",
        wordChips = listOf("她:tā", "起来。:qǐlái.", "连忙:liánmáng", "钱包掉:Qiánbāodiào", "捡:jiǎn", "地上了，:dìshàngle,"),
        correctAnswer = "钱包掉,地上了，,她,连忙,捡,起来。",
        illustrationRes = 0,
        audioToSpeak = "钱包掉地上了，她连忙捡起来。"
    ),

    Exercise(
        id = "u135_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat beli buah, penjual membantu saya menimbang beratnya.",
        targetHanzi = "买水果 时 老板 帮我 称了 重量。",
        targetPinyin = "Mǎishuǐguǒ shí lǎobǎn bāngwǒ chēngle zhòngliàng.",
        wordChips = listOf("重量。:zhòngliàng.", "帮我:bāngwǒ", "买水果:Mǎishuǐguǒ", "时:shí", "称了:chēngle", "老板:lǎobǎn"),
        correctAnswer = "买水果,时,老板,帮我,称了,重量。",
        audioToSpeak = "买水果时老板帮我称了重量。"
    )
)
