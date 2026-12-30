package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab141Stage5Part1Exercises = listOf(
    Exercise(
        id = "u141_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "比赛明天开幕。",
        targetPinyin = "Bǐsài míngtiān kāimù.",
        targetTranslation = "Pertandingan dibuka besok.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("明天:míngtiān", "比赛:Bǐsài", "开幕。:kāimù."),
        correctAnswer = "比赛,明天,开幕。",
        audioToSpeak = "比赛明天开幕。"
    ),
    Exercise(
        id = "u141_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "开幕式很精彩。",
        targetPinyin = "Kāimùshì hěn jīngcǎi.",
        targetTranslation = "Upacara pembukaannya sangat meriah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开幕式:Kāimùshì", "精彩。:jīngcǎi.", "很:hěn"),
        correctAnswer = "开幕式,很,精彩。",
        audioToSpeak = "开幕式很精彩。"
    ),
    Exercise(
        id = "u141_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "比赛明天开幕。",
        targetPinyin = "Bǐsài míngtiān kāimù.",
        targetTranslation = "Pertandingan dibuka besok.",
        sentenceWithBlank = "____ 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("比赛:Bǐsài", "开幕。:kāimù.", "明天:míngtiān", "开幕式:Kāimùshì"),
        correctAnswer = "比赛,开幕。",
        audioToSpeak = "比赛明天开幕。"
    ),
    Exercise(
        id = "u141_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "开幕式很精彩。",
        targetPinyin = "Kāimùshì hěn jīngcǎi.",
        targetTranslation = "Upacara pembukaannya sangat meriah.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("开幕式:Kāimùshì", "精彩。:jīngcǎi.", "很:hěn", "明天:míngtiān"),
        correctAnswer = "开幕式,精彩。",
        audioToSpeak = "开幕式很精彩。"
    ),
    Exercise(
        id = "u141_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开幕",
        targetPinyin = "kāimù",
        targetTranslation = "dibuka, peresmian",
        correctAnswer = "dibuka, peresmian",
        audioToSpeak = "开幕",
        pictureOptions = listOf(
            PictureOption("u141_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u141_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u141_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u141_s5_p1_opt1_1", "dibuka, peresmian", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u141_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开幕式",
        targetPinyin = "kāimùshì",
        targetTranslation = "upacara pembukaan",
        correctAnswer = "upacara pembukaan",
        audioToSpeak = "开幕式",
        pictureOptions = listOf(
            PictureOption("u141_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s5_p1_opt2_1", "upacara pembukaan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u141_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u141_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "召开",
        targetPinyin = "zhàokāi",
        targetTranslation = "mengadakan, menyelenggarakan",
        correctAnswer = "mengadakan, menyelenggarakan",
        audioToSpeak = "召开",
        pictureOptions = listOf(
            PictureOption("u141_s5_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u141_s5_p1_q3_pc1_opt1", "mengadakan, menyelenggarakan", "", R.drawable.art_pos_out, true),
            PictureOption("u141_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u141_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u141_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s5_p1_m3_1", "开幕", "kāimù", "dibuka, peresmian"),
            MatchPairItem("u141_s5_p1_m3_2", "开幕式", "kāimùshì", "upacara pembukaan"),
            MatchPairItem("u141_s5_p1_m3_3", "召开", "zhàokāi", "mengadakan, menyelenggarakan")
        )
    ),

    Exercise(
        id = "u141_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibuka, peresmian",
        sentenceWithBlank = "开幕 (________)",
        targetHanzi = "开幕",
        targetPinyin = "kāimù",
        correctAnswer = "kaimu",
        keyboardKeys = listOf("k", "a", "i", "m", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "开幕"
    ),

    Exercise(
        id = "u141_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "upacara pembukaan",
        sentenceWithBlank = "开幕式 (________)",
        targetHanzi = "开幕式",
        targetPinyin = "kāimùshì",
        correctAnswer = "kaimushi",
        keyboardKeys = listOf("k", "a", "i", "m", "u", "s", "h", "e", "o", "n", "g", "t"),
        audioToSpeak = "开幕式"
    ),

    Exercise(
        id = "u141_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "比赛 明天 开幕。",
        targetPinyin = "Bǐsài míngtiān kāimù.",
        targetTranslation = "Pertandingan dibuka besok.",
        correctAnswer = "Pertandingan dibuka besok.",
        audioToSpeak = "比赛明天开幕。",
        options = listOf(
            "Pertandingan dibuka besok.",
            "Gerbong kereta penuh dengan penumpang.",
            "Silakan minum segelas air matang.",
            "Menyewa rumah perlu membayar uang jaminan."
        )
    ),

    Exercise(
        id = "u141_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "开幕式 很 精彩。",
        targetPinyin = "Kāimùshì hěn jīngcǎi.",
        targetTranslation = "Upacara pembukaannya sangat meriah.",
        correctAnswer = "Upacara pembukaannya sangat meriah.",
        illustrationRes = 0,
        audioToSpeak = "开幕式很精彩。",
        options = listOf(
            "Upacara pembukaannya sangat meriah.",
            "Sekolah mengadakan rapat penting besok.",
            "Semua orang menonton upacara pembukaan pekan olahraga bersama.",
            "Silakan semua orang aktif berbicara."
        )
    ),

    Exercise(
        id = "u141_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertandingan dibuka besok.",
        targetHanzi = "比赛 明天 开幕。",
        targetPinyin = "Bǐsài míngtiān kāimù.",
        wordChips = listOf("明天:míngtiān", "比赛:Bǐsài", "开幕。:kāimù."),
        correctAnswer = "比赛,明天,开幕。",
        illustrationRes = 0,
        audioToSpeak = "比赛明天开幕。"
    ),

    Exercise(
        id = "u141_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Upacara pembukaannya sangat meriah.",
        targetHanzi = "开幕式 很 精彩。",
        targetPinyin = "Kāimùshì hěn jīngcǎi.",
        wordChips = listOf("开幕式:Kāimùshì", "精彩。:jīngcǎi.", "很:hěn"),
        correctAnswer = "开幕式,很,精彩。",
        audioToSpeak = "开幕式很精彩。"
    )
)

val bab141Stage5Part2Exercises = listOf(
    Exercise(
        id = "u141_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开幕式",
        targetPinyin = "kāimùshì",
        targetTranslation = "upacara pembukaan",
        correctAnswer = "upacara pembukaan",
        audioToSpeak = "开幕式",
        pictureOptions = listOf(
            PictureOption("u141_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s5_p2_opt1_1", "upacara pembukaan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u141_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u141_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u141_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "召开",
        targetPinyin = "zhàokāi",
        targetTranslation = "mengadakan, menyelenggarakan",
        correctAnswer = "mengadakan, menyelenggarakan",
        audioToSpeak = "召开",
        pictureOptions = listOf(
            PictureOption("u141_s5_p2_opt2_1", "mengadakan, menyelenggarakan", "", R.drawable.art_pos_out, true),
            PictureOption("u141_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u141_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u141_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开幕",
        targetPinyin = "kāimù",
        targetTranslation = "dibuka, peresmian",
        correctAnswer = "dibuka, peresmian",
        audioToSpeak = "开幕",
        pictureOptions = listOf(
            PictureOption("u141_s5_p2_q3_pc1_opt1", "dibuka, peresmian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u141_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u141_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u141_s5_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u141_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s5_p2_m3_1", "开幕", "kāimù", "dibuka, peresmian"),
            MatchPairItem("u141_s5_p2_m3_2", "开幕式", "kāimùshì", "upacara pembukaan"),
            MatchPairItem("u141_s5_p2_m3_3", "召开", "zhàokāi", "mengadakan, menyelenggarakan")
        )
    ),

    Exercise(
        id = "u141_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "upacara pembukaan",
        sentenceWithBlank = "开幕式 (________)",
        targetHanzi = "开幕式",
        targetPinyin = "kāimùshì",
        correctAnswer = "kaimushi",
        keyboardKeys = listOf("k", "a", "i", "m", "u", "s", "h", "e", "o", "n", "g", "t"),
        audioToSpeak = "开幕式"
    ),

    Exercise(
        id = "u141_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengadakan, menyelenggarakan",
        sentenceWithBlank = "召开 (________)",
        targetHanzi = "召开",
        targetPinyin = "zhàokāi",
        correctAnswer = "zhaokai",
        keyboardKeys = listOf("z", "h", "a", "o", "k", "i", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "召开"
    ),

    Exercise(
        id = "u141_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 明天 召开 重要 会议。",
        targetPinyin = "Xuéxiào míngtiān zhàokāi zhòngyào huìyì.",
        targetTranslation = "Sekolah mengadakan rapat penting besok.",
        correctAnswer = "Sekolah mengadakan rapat penting besok.",
        audioToSpeak = "学校明天召开重要会议。",
        options = listOf(
            "Sekolah mengadakan rapat penting besok.",
            "Silakan minum segelas air matang.",
            "Menyewa rumah perlu membayar uang jaminan.",
            "Cincin emas ini sangat berharga."
        )
    ),

    Exercise(
        id = "u141_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 一起 观看 了 运动会 开幕式。",
        targetPinyin = "Dàjiā yīqǐ guānkàn le yùndònghuì kāimùshì.",
        targetTranslation = "Semua orang menonton upacara pembukaan pekan olahraga bersama.",
        correctAnswer = "Semua orang menonton upacara pembukaan pekan olahraga bersama.",
        illustrationRes = 0,
        audioToSpeak = "大家一起观看了运动会开幕式。",
        options = listOf(
            "Semua orang menonton upacara pembukaan pekan olahraga bersama.",
            "Sekolah mengadakan rapat penting besok.",
            "Silakan semua orang aktif berbicara.",
            "Rapat memulai diskusi."
        )
    ),

    Exercise(
        id = "u141_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah mengadakan rapat penting besok.",
        targetHanzi = "学校 明天 召开 重要 会议。",
        targetPinyin = "Xuéxiào míngtiān zhàokāi zhòngyào huìyì.",
        wordChips = listOf("会议。:huìyì.", "明天:míngtiān", "召开:zhàokāi", "重要:zhòngyào", "学校:Xuéxiào"),
        correctAnswer = "学校,明天,召开,重要,会议。",
        illustrationRes = 0,
        audioToSpeak = "学校明天召开重要会议。"
    ),

    Exercise(
        id = "u141_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menonton upacara pembukaan pekan olahraga bersama.",
        targetHanzi = "大家 一起 观看 了 运动会 开幕式。",
        targetPinyin = "Dàjiā yīqǐ guānkàn le yùndònghuì kāimùshì.",
        wordChips = listOf("开幕式。:kāimùshì.", "运动会:yùndònghuì", "大家:Dàjiā", "了:le", "一起:yīqǐ", "观看:guānkàn"),
        correctAnswer = "大家,一起,观看,了,运动会,开幕式。",
        audioToSpeak = "大家一起观看了运动会开幕式。"
    )
)
