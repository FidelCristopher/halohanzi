package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage7Part1Exercises = listOf(
    Exercise(
        id = "u85_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你到底想去哪儿？",
        targetPinyin = "Nǐ dàodǐ xiǎng qù nǎr?",
        targetTranslation = "Kamu sebenarnya ingin pergi ke mana?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("想:xiǎng", "到底:dàodǐ", "去:qù", "哪儿？:nǎr?", "你:Nǐ"),
        correctAnswer = "你,到底,想,去,哪儿？",
        audioToSpeak = "你到底想去哪儿？"
    ),
    Exercise(
        id = "u85_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他这方面很强。",
        targetPinyin = "Tā zhè fāngmiàn hěn qiáng.",
        targetTranslation = "Dia sangat kuat di aspek ini.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "强。:qiáng.", "方面:fāngmiàn", "这:zhè", "很:hěn"),
        correctAnswer = "他,这,方面,很,强。",
        audioToSpeak = "他这方面很强。"
    ),
    Exercise(
        id = "u85_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你到底想去哪儿？",
        targetPinyin = "Nǐ dàodǐ xiǎng qù nǎr?",
        targetTranslation = "Kamu sebenarnya ingin pergi ke mana?",
        sentenceWithBlank = "____ 到底 想 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "哪儿？:nǎr?", "想:xiǎng", "到底:dàodǐ"),
        correctAnswer = "你,哪儿？",
        audioToSpeak = "你到底想去哪儿？"
    ),
    Exercise(
        id = "u85_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他这方面很强。",
        targetPinyin = "Tā zhè fāngmiàn hěn qiáng.",
        targetTranslation = "Dia sangat kuat di aspek ini.",
        sentenceWithBlank = "____ 这 方面 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "强。:qiáng.", "方面:fāngmiàn", "这:zhè"),
        correctAnswer = "他,强。",
        audioToSpeak = "他这方面很强。"
    ),
    Exercise(
        id = "u85_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方面",
        targetPinyin = "fāngmiàn",
        targetTranslation = "Aspek / sisi",
        correctAnswer = "Aspek / sisi",
        audioToSpeak = "方面",
        pictureOptions = listOf(
            PictureOption("u85_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u85_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u85_s7_p1_opt1_1", "Aspek / sisi", "", R.drawable.art_food_noodles, true),
            PictureOption("u85_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u85_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从中",
        targetPinyin = "cóngzhōng",
        targetTranslation = "Dari antaranya",
        correctAnswer = "Dari antaranya",
        audioToSpeak = "从中",
        pictureOptions = listOf(
            PictureOption("u85_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u85_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u85_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u85_s7_p1_opt2_1", "Dari antaranya", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u85_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到底",
        targetPinyin = "dàodǐ",
        targetTranslation = "Sebenarnya / sampai akhir",
        correctAnswer = "Sebenarnya / sampai akhir",
        audioToSpeak = "到底",
        pictureOptions = listOf(
            PictureOption("u85_s7_p1_q3_pc1_opt2", "Sebenarnya / sampai akhir", "", R.drawable.art_pos_in, true),
            PictureOption("u85_s7_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u85_s7_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u85_s7_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u85_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s7_p1_m3_1", "方面", "fāngmiàn", "Aspek / sisi"),
            MatchPairItem("u85_s7_p1_m3_2", "从中", "cóngzhōng", "Dari antaranya"),
            MatchPairItem("u85_s7_p1_m3_3", "到底", "dàodǐ", "Sebenarnya / sampai akhir")
        )
    ),

    Exercise(
        id = "u85_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Aspek / sisi",
        sentenceWithBlank = "方面 (________)",
        targetHanzi = "方面",
        targetPinyin = "fāngmiàn",
        correctAnswer = "fangmian",
        keyboardKeys = listOf("f", "a", "n", "g", "m", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "方面"
    ),

    Exercise(
        id = "u85_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dari antaranya",
        sentenceWithBlank = "从中 (________)",
        targetHanzi = "从中",
        targetPinyin = "cóngzhōng",
        correctAnswer = "congzhong",
        keyboardKeys = listOf("c", "o", "n", "g", "z", "h", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "从中"
    ),

    Exercise(
        id = "u85_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 到底 想 去 哪儿？",
        targetPinyin = "Nǐ dàodǐ xiǎng qù nǎr?",
        targetTranslation = "Kamu sebenarnya ingin pergi ke mana?",
        correctAnswer = "Kamu sebenarnya ingin pergi ke mana?",
        audioToSpeak = "你到底想去哪儿？",
        options = listOf(
            "Kamu sebenarnya ingin pergi ke mana?",
            "Kita harus melindungi lautan dan hutan.",
            "Pedesaan sangat tenang.",
            "Silakan lihat gambar ini."
        )
    ),

    Exercise(
        id = "u85_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 这 方面 很 强。",
        targetPinyin = "Tā zhè fāngmiàn hěn qiáng.",
        targetTranslation = "Dia sangat kuat di aspek ini.",
        correctAnswer = "Dia sangat kuat di aspek ini.",
        illustrationRes = 0,
        audioToSpeak = "他这方面很强。",
        options = listOf(
            "Dia sangat kuat di aspek ini.",
            "Bank berada tepat di seberang supermarket.",
            "Kamu sebenarnya ingin pergi ke mana?",
            "Saya belajar banyak hal baru dari situ."
        )
    ),

    Exercise(
        id = "u85_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu sebenarnya ingin pergi ke mana?",
        targetHanzi = "你 到底 想 去 哪儿？",
        targetPinyin = "Nǐ dàodǐ xiǎng qù nǎr?",
        wordChips = listOf("想:xiǎng", "到底:dàodǐ", "去:qù", "哪儿？:nǎr?", "你:Nǐ"),
        correctAnswer = "你,到底,想,去,哪儿？",
        illustrationRes = 0,
        audioToSpeak = "你到底想去哪儿？"
    ),

    Exercise(
        id = "u85_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat kuat di aspek ini.",
        targetHanzi = "他 这 方面 很 强。",
        targetPinyin = "Tā zhè fāngmiàn hěn qiáng.",
        wordChips = listOf("他:Tā", "强。:qiáng.", "方面:fāngmiàn", "这:zhè", "很:hěn"),
        correctAnswer = "他,这,方面,很,强。",
        audioToSpeak = "他这方面很强。"
    )
)

val bab85Stage7Part2Exercises = listOf(
    Exercise(
        id = "u85_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从中",
        targetPinyin = "cóngzhōng",
        targetTranslation = "Dari antaranya",
        correctAnswer = "Dari antaranya",
        audioToSpeak = "从中",
        pictureOptions = listOf(
            PictureOption("u85_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u85_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u85_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u85_s7_p2_opt1_1", "Dari antaranya", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u85_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到底",
        targetPinyin = "dàodǐ",
        targetTranslation = "Sebenarnya / sampai akhir",
        correctAnswer = "Sebenarnya / sampai akhir",
        audioToSpeak = "到底",
        pictureOptions = listOf(
            PictureOption("u85_s7_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u85_s7_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u85_s7_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u85_s7_p2_opt2_1", "Sebenarnya / sampai akhir", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u85_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方面",
        targetPinyin = "fāngmiàn",
        targetTranslation = "Aspek / sisi",
        correctAnswer = "Aspek / sisi",
        audioToSpeak = "方面",
        pictureOptions = listOf(
            PictureOption("u85_s7_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u85_s7_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u85_s7_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u85_s7_p2_q3_pc1_opt4", "Aspek / sisi", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u85_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s7_p2_m3_1", "方面", "fāngmiàn", "Aspek / sisi"),
            MatchPairItem("u85_s7_p2_m3_2", "从中", "cóngzhōng", "Dari antaranya"),
            MatchPairItem("u85_s7_p2_m3_3", "到底", "dàodǐ", "Sebenarnya / sampai akhir")
        )
    ),

    Exercise(
        id = "u85_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dari antaranya",
        sentenceWithBlank = "从中 (________)",
        targetHanzi = "从中",
        targetPinyin = "cóngzhōng",
        correctAnswer = "congzhong",
        keyboardKeys = listOf("c", "o", "n", "g", "z", "h", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "从中"
    ),

    Exercise(
        id = "u85_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebenarnya / sampai akhir",
        sentenceWithBlank = "到底 (________)",
        targetHanzi = "到底",
        targetPinyin = "dàodǐ",
        correctAnswer = "daodi",
        keyboardKeys = listOf("d", "a", "o", "i", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "到底"
    ),

    Exercise(
        id = "u85_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 从中 学到了 很多 新 东西。",
        targetPinyin = "Wǒ cóngzhōng xuédàole hěnduō xīn dōngxi.",
        targetTranslation = "Saya belajar banyak hal baru dari situ.",
        correctAnswer = "Saya belajar banyak hal baru dari situ.",
        audioToSpeak = "我从中学到了很多新东西。",
        options = listOf(
            "Saya belajar banyak hal baru dari situ.",
            "Pedesaan sangat tenang.",
            "Silakan lihat gambar ini.",
            "Kakek dan nenek selalu tinggal di pedesaan."
        )
    ),

    Exercise(
        id = "u85_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学习 汉语 要 坚持 到底。",
        targetPinyin = "Xuéxí Hànyǔ yào jiānchí dàodǐ.",
        targetTranslation = "Belajar bahasa Mandarin harus tekun sampai akhir.",
        correctAnswer = "Belajar bahasa Mandarin harus tekun sampai akhir.",
        illustrationRes = 0,
        audioToSpeak = "学习汉语要坚持到底。",
        options = listOf(
            "Belajar bahasa Mandarin harus tekun sampai akhir.",
            "Kamu sebenarnya ingin pergi ke mana?",
            "Dia sangat kuat di aspek ini.",
            "Saya belajar banyak hal baru dari situ."
        )
    ),

    Exercise(
        id = "u85_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya belajar banyak hal baru dari situ.",
        targetHanzi = "我 从中 学到了 很多 新 东西。",
        targetPinyin = "Wǒ cóngzhōng xuédàole hěnduō xīn dōngxi.",
        wordChips = listOf("很多:hěnduō", "东西。:dōngxi.", "我:Wǒ", "学到了:xuédàole", "新:xīn", "从中:cóngzhōng"),
        correctAnswer = "我,从中,学到了,很多,新,东西。",
        illustrationRes = 0,
        audioToSpeak = "我从中学到了很多新东西。"
    ),

    Exercise(
        id = "u85_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar bahasa Mandarin harus tekun sampai akhir.",
        targetHanzi = "学习 汉语 要 坚持 到底。",
        targetPinyin = "Xuéxí Hànyǔ yào jiānchí dàodǐ.",
        wordChips = listOf("坚持:jiānchí", "到底。:dàodǐ.", "学习:Xuéxí", "要:yào", "汉语:Hànyǔ"),
        correctAnswer = "学习,汉语,要,坚持,到底。",
        audioToSpeak = "学习汉语要坚持到底。"
    )
)
