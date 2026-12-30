package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage3Part1Exercises = listOf(
    Exercise(
        id = "u58_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很羡慕你。",
        targetPinyin = "Wǒ hěn xiànmù nǐ.",
        targetTranslation = "Saya sangat mengagumimu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "你。:nǐ.", "我:Wǒ", "羡慕:xiànmù"),
        correctAnswer = "我,很,羡慕,你。",
        audioToSpeak = "我很羡慕你。"
    ),
    Exercise(
        id = "u58_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要太骄傲。",
        targetPinyin = "Búyào tài jiāo'ào.",
        targetTranslation = "Jangan terlalu sombong.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不要:Búyào", "太:tài", "骄傲。:jiāo'ào."),
        correctAnswer = "不要,太,骄傲。",
        audioToSpeak = "不要太骄傲。"
    ),
    Exercise(
        id = "u58_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很羡慕你。",
        targetPinyin = "Wǒ hěn xiànmù nǐ.",
        targetTranslation = "Saya sangat mengagumimu.",
        sentenceWithBlank = "____ 很 羡慕 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "很:hěn", "羡慕:xiànmù"),
        correctAnswer = "我,你。",
        audioToSpeak = "我很羡慕你。"
    ),
    Exercise(
        id = "u58_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要太骄傲。",
        targetPinyin = "Búyào tài jiāo'ào.",
        targetTranslation = "Jangan terlalu sombong.",
        sentenceWithBlank = "____ 太 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Búyào", "骄傲。:jiāo'ào.", "太:tài", "很:hěn"),
        correctAnswer = "不要,骄傲。",
        audioToSpeak = "不要太骄傲。"
    ),
    Exercise(
        id = "u58_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骄傲",
        targetPinyin = "jiāo'ào",
        targetTranslation = "Bangga / sombong",
        correctAnswer = "Bangga / sombong",
        audioToSpeak = "骄傲",
        pictureOptions = listOf(
            PictureOption("u58_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u58_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u58_s3_p1_opt1_1", "Bangga / sombong", "", R.drawable.art_eval_trophy, true),
            PictureOption("u58_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u58_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羡慕",
        targetPinyin = "xiànmù",
        targetTranslation = "Mengagumi / iri",
        correctAnswer = "Mengagumi / iri",
        audioToSpeak = "羡慕",
        pictureOptions = listOf(
            PictureOption("u58_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u58_s3_p1_opt2_1", "Mengagumi / iri", "", R.drawable.art_food_noodles, true),
            PictureOption("u58_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u58_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u58_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今后",
        targetPinyin = "jīnhòu",
        targetTranslation = "Mulai sekarang",
        correctAnswer = "Mulai sekarang",
        audioToSpeak = "今后",
        pictureOptions = listOf(
            PictureOption("u58_s3_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u58_s3_p1_q3_pc1_opt2", "Mulai sekarang", "", R.drawable.art_digi_internet, true),
            PictureOption("u58_s3_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u58_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s3_p1_m3_1", "骄傲", "jiāo'ào", "Bangga / sombong"),
            MatchPairItem("u58_s3_p1_m3_2", "羡慕", "xiànmù", "Mengagumi / iri"),
            MatchPairItem("u58_s3_p1_m3_3", "今后", "jīnhòu", "Mulai sekarang")
        )
    ),

    Exercise(
        id = "u58_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bangga / sombong",
        sentenceWithBlank = "骄傲 (________)",
        targetHanzi = "骄傲",
        targetPinyin = "jiāo'ào",
        correctAnswer = "jiaoao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "骄傲"
    ),

    Exercise(
        id = "u58_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengagumi / iri",
        sentenceWithBlank = "羡慕 (________)",
        targetHanzi = "羡慕",
        targetPinyin = "xiànmù",
        correctAnswer = "xianmu",
        keyboardKeys = listOf("x", "i", "a", "n", "m", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "羡慕"
    ),

    Exercise(
        id = "u58_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 羡慕 你。",
        targetPinyin = "Wǒ hěn xiànmù nǐ.",
        targetTranslation = "Saya sangat mengagumimu.",
        correctAnswer = "Saya sangat mengagumimu.",
        audioToSpeak = "我很羡慕你。",
        options = listOf(
            "Saya sangat mengagumimu.",
            "Melihat teman lama, saya sangat terharu.",
            "Jangan terlalu sombong.",
            "Mulai sekarang saya akan belajar lebih giat."
        )
    ),

    Exercise(
        id = "u58_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 太 骄傲。",
        targetPinyin = "Búyào tài jiāo'ào.",
        targetTranslation = "Jangan terlalu sombong.",
        correctAnswer = "Jangan terlalu sombong.",
        illustrationRes = 0,
        audioToSpeak = "不要太骄傲。",
        options = listOf(
            "Jangan terlalu sombong.",
            "Tolong tenanglah sebentar.",
            "Jangan gugup, rileks saja.",
            "Besok ada ujian, saya sedikit gugup."
        )
    ),

    Exercise(
        id = "u58_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat mengagumimu.",
        targetHanzi = "我 很 羡慕 你。",
        targetPinyin = "Wǒ hěn xiànmù nǐ.",
        wordChips = listOf("很:hěn", "你。:nǐ.", "我:Wǒ", "羡慕:xiànmù"),
        correctAnswer = "我,很,羡慕,你。",
        illustrationRes = 0,
        audioToSpeak = "我很羡慕你。"
    ),

    Exercise(
        id = "u58_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan terlalu sombong.",
        targetHanzi = "不要 太 骄傲。",
        targetPinyin = "Búyào tài jiāo'ào.",
        wordChips = listOf("不要:Búyào", "太:tài", "骄傲。:jiāo'ào."),
        correctAnswer = "不要,太,骄傲。",
        audioToSpeak = "不要太骄傲。"
    )
)

val bab58Stage3Part2Exercises = listOf(
    Exercise(
        id = "u58_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羡慕",
        targetPinyin = "xiànmù",
        targetTranslation = "Mengagumi / iri",
        correctAnswer = "Mengagumi / iri",
        audioToSpeak = "羡慕",
        pictureOptions = listOf(
            PictureOption("u58_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u58_s3_p2_opt1_1", "Mengagumi / iri", "", R.drawable.art_food_noodles, true),
            PictureOption("u58_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u58_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u58_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今后",
        targetPinyin = "jīnhòu",
        targetTranslation = "Mulai sekarang",
        correctAnswer = "Mulai sekarang",
        audioToSpeak = "今后",
        pictureOptions = listOf(
            PictureOption("u58_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u58_s3_p2_opt2_1", "Mulai sekarang", "", R.drawable.art_digi_internet, true),
            PictureOption("u58_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u58_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骄傲",
        targetPinyin = "jiāo'ào",
        targetTranslation = "Bangga / sombong",
        correctAnswer = "Bangga / sombong",
        audioToSpeak = "骄傲",
        pictureOptions = listOf(
            PictureOption("u58_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u58_s3_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u58_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u58_s3_p2_q3_pc1_opt4", "Bangga / sombong", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u58_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s3_p2_m3_1", "骄傲", "jiāo'ào", "Bangga / sombong"),
            MatchPairItem("u58_s3_p2_m3_2", "羡慕", "xiànmù", "Mengagumi / iri"),
            MatchPairItem("u58_s3_p2_m3_3", "今后", "jīnhòu", "Mulai sekarang")
        )
    ),

    Exercise(
        id = "u58_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengagumi / iri",
        sentenceWithBlank = "羡慕 (________)",
        targetHanzi = "羡慕",
        targetPinyin = "xiànmù",
        correctAnswer = "xianmu",
        keyboardKeys = listOf("x", "i", "a", "n", "m", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "羡慕"
    ),

    Exercise(
        id = "u58_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mulai sekarang",
        sentenceWithBlank = "今后 (________)",
        targetHanzi = "今后",
        targetPinyin = "jīnhòu",
        correctAnswer = "jinhou",
        keyboardKeys = listOf("j", "i", "n", "h", "o", "u", "a", "e", "g", "s", "t", "l"),
        audioToSpeak = "今后"
    ),

    Exercise(
        id = "u58_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今后 我 会 更加 努力 学习。",
        targetPinyin = "Jīnhòu wǒ huì gèngjiā nǔlì xuéxí.",
        targetTranslation = "Mulai sekarang saya akan belajar lebih giat.",
        correctAnswer = "Mulai sekarang saya akan belajar lebih giat.",
        audioToSpeak = "今后我会更加努力学习。",
        options = listOf(
            "Mulai sekarang saya akan belajar lebih giat.",
            "Saya sangat mengagumimu.",
            "Jangan terlalu sombong.",
            "Ayah dan ibu merasa bangga padaku."
        )
    ),

    Exercise(
        id = "u58_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 妈妈 为 我 感到 骄傲。",
        targetPinyin = "Bàba māma wèi wǒ gǎndào jiāo'ào.",
        targetTranslation = "Ayah dan ibu merasa bangga padaku.",
        correctAnswer = "Ayah dan ibu merasa bangga padaku.",
        illustrationRes = 0,
        audioToSpeak = "爸爸妈妈为我感到骄傲。",
        options = listOf(
            "Ayah dan ibu merasa bangga padaku.",
            "Jangan gugup, rileks saja.",
            "Besok ada ujian, saya sedikit gugup.",
            "Akhir pekan saya ingin bersantai di rumah."
        )
    ),

    Exercise(
        id = "u58_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mulai sekarang saya akan belajar lebih giat.",
        targetHanzi = "今后 我 会 更加 努力 学习。",
        targetPinyin = "Jīnhòu wǒ huì gèngjiā nǔlì xuéxí.",
        wordChips = listOf("学习。:xuéxí.", "努力:nǔlì", "更加:gèngjiā", "今后:Jīnhòu", "会:huì", "我:wǒ"),
        correctAnswer = "今后,我,会,更加,努力,学习。",
        illustrationRes = 0,
        audioToSpeak = "今后我会更加努力学习。"
    ),

    Exercise(
        id = "u58_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah dan ibu merasa bangga padaku.",
        targetHanzi = "爸爸 妈妈 为 我 感到 骄傲。",
        targetPinyin = "Bàba māma wèi wǒ gǎndào jiāo'ào.",
        wordChips = listOf("感到:gǎndào", "爸爸:Bàba", "为:wèi", "骄傲。:jiāo'ào.", "妈妈:māma", "我:wǒ"),
        correctAnswer = "爸爸,妈妈,为,我,感到,骄傲。",
        audioToSpeak = "爸爸妈妈为我感到骄傲。"
    )
)
