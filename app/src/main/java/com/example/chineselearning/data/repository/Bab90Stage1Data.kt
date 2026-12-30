package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage1Part1Exercises = listOf(
    Exercise(
        id = "u90_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面冷，穿外套吧。",
        targetPinyin = "Wàimiàn lěng, chuān wàitào ba.",
        targetTranslation = "Di luar dingin, pakailah jaket.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("冷，:lěng,", "穿:chuān", "吧。:ba.", "外面:Wàimiàn", "外套:wàitào"),
        correctAnswer = "外面,冷，,穿,外套,吧。",
        audioToSpeak = "外面冷，穿外套吧。"
    ),
    Exercise(
        id = "u90_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件毛衣很暖和。",
        targetPinyin = "Zhè jiàn máoyī hěn nuǎnhuo.",
        targetTranslation = "Sweter wol ini sangat hangat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("件:jiàn", "这:Zhè", "很:hěn", "毛衣:máoyī", "暖和。:nuǎnhuo."),
        correctAnswer = "这,件,毛衣,很,暖和。",
        audioToSpeak = "这件毛衣很暖和。"
    ),
    Exercise(
        id = "u90_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面冷，穿外套吧。",
        targetPinyin = "Wàimiàn lěng, chuān wàitào ba.",
        targetTranslation = "Di luar dingin, pakailah jaket.",
        sentenceWithBlank = "____ 冷， 穿 外套 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "吧。:ba.", "冷，:lěng,", "穿:chuān"),
        correctAnswer = "外面,吧。",
        audioToSpeak = "外面冷，穿外套吧。"
    ),
    Exercise(
        id = "u90_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件毛衣很暖和。",
        targetPinyin = "Zhè jiàn máoyī hěn nuǎnhuo.",
        targetTranslation = "Sweter wol ini sangat hangat.",
        sentenceWithBlank = "____ 件 毛衣 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "暖和。:nuǎnhuo.", "件:jiàn", "很:hěn"),
        correctAnswer = "这,暖和。",
        audioToSpeak = "这件毛衣很暖和。"
    ),
    Exercise(
        id = "u90_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛衣",
        targetPinyin = "máoyī",
        targetTranslation = "Sweter wol",
        correctAnswer = "Sweter wol",
        audioToSpeak = "毛衣",
        pictureOptions = listOf(
            PictureOption("u90_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u90_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u90_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u90_s1_p1_opt1_1", "Sweter wol", "", R.drawable.art_cloth_shirt, true)
        )
    ),

    Exercise(
        id = "u90_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外套",
        targetPinyin = "wàitào",
        targetTranslation = "Jaket / mantel",
        correctAnswer = "Jaket / mantel",
        audioToSpeak = "外套",
        pictureOptions = listOf(
            PictureOption("u90_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u90_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u90_s1_p1_opt2_1", "Jaket / mantel", "", R.drawable.art_cloth_coat, true),
            PictureOption("u90_s1_p1_opt2_4", "jaket", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u90_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "袜子",
        targetPinyin = "wàzi",
        targetTranslation = "Kaus kaki",
        correctAnswer = "Kaus kaki",
        audioToSpeak = "袜子",
        pictureOptions = listOf(
            PictureOption("u90_s1_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u90_s1_p1_q3_pc1_opt1", "Kaus kaki", "", R.drawable.art_child_boy, true),
            PictureOption("u90_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u90_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u90_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s1_p1_m3_1", "毛衣", "máoyī", "Sweter wol"),
            MatchPairItem("u90_s1_p1_m3_2", "外套", "wàitào", "Jaket / mantel"),
            MatchPairItem("u90_s1_p1_m3_3", "袜子", "wàzi", "Kaus kaki")
        )
    ),

    Exercise(
        id = "u90_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sweter wol",
        sentenceWithBlank = "毛衣 (________)",
        targetHanzi = "毛衣",
        targetPinyin = "máoyī",
        correctAnswer = "maoyi",
        keyboardKeys = listOf("m", "a", "o", "y", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "毛衣"
    ),

    Exercise(
        id = "u90_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jaket / mantel",
        sentenceWithBlank = "外套 (________)",
        targetHanzi = "外套",
        targetPinyin = "wàitào",
        correctAnswer = "waitao",
        keyboardKeys = listOf("w", "a", "i", "t", "o", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "外套"
    ),

    Exercise(
        id = "u90_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 冷， 穿 外套 吧。",
        targetPinyin = "Wàimiàn lěng, chuān wàitào ba.",
        targetTranslation = "Di luar dingin, pakailah jaket.",
        correctAnswer = "Di luar dingin, pakailah jaket.",
        audioToSpeak = "外面冷，穿外套吧。",
        options = listOf(
            "Di luar dingin, pakailah jaket.",
            "Dia setiap hari memakai kacamata.",
            "Topimu sungguh bagus.",
            "Matahari sangat terik, pakailah topi."
        )
    ),

    Exercise(
        id = "u90_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 毛衣 很 暖和。",
        targetPinyin = "Zhè jiàn máoyī hěn nuǎnhuo.",
        targetTranslation = "Sweter wol ini sangat hangat.",
        correctAnswer = "Sweter wol ini sangat hangat.",
        illustrationRes = 0,
        audioToSpeak = "这件毛衣很暖和。",
        options = listOf(
            "Sweter wol ini sangat hangat.",
            "Matahari sangat terik, pakailah topi.",
            "Saya lupa memakai kacamata saat keluar rumah.",
            "Pemandangan di sini sungguh indah!"
        )
    ),

    Exercise(
        id = "u90_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar dingin, pakailah jaket.",
        targetHanzi = "外面 冷， 穿 外套 吧。",
        targetPinyin = "Wàimiàn lěng, chuān wàitào ba.",
        wordChips = listOf("冷，:lěng,", "穿:chuān", "吧。:ba.", "外面:Wàimiàn", "外套:wàitào"),
        correctAnswer = "外面,冷，,穿,外套,吧。",
        illustrationRes = 0,
        audioToSpeak = "外面冷，穿外套吧。"
    ),

    Exercise(
        id = "u90_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sweter wol ini sangat hangat.",
        targetHanzi = "这 件 毛衣 很 暖和。",
        targetPinyin = "Zhè jiàn máoyī hěn nuǎnhuo.",
        wordChips = listOf("件:jiàn", "这:Zhè", "很:hěn", "毛衣:máoyī", "暖和。:nuǎnhuo."),
        correctAnswer = "这,件,毛衣,很,暖和。",
        audioToSpeak = "这件毛衣很暖和。"
    )
)

val bab90Stage1Part2Exercises = listOf(
    Exercise(
        id = "u90_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外套",
        targetPinyin = "wàitào",
        targetTranslation = "Jaket / mantel",
        correctAnswer = "Jaket / mantel",
        audioToSpeak = "外套",
        pictureOptions = listOf(
            PictureOption("u90_s1_p2_opt1_1", "Jaket / mantel", "", R.drawable.art_cloth_coat, true),
            PictureOption("u90_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u90_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u90_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u90_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "袜子",
        targetPinyin = "wàzi",
        targetTranslation = "Kaus kaki",
        correctAnswer = "Kaus kaki",
        audioToSpeak = "袜子",
        pictureOptions = listOf(
            PictureOption("u90_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u90_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u90_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u90_s1_p2_opt2_1", "Kaus kaki", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u90_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛衣",
        targetPinyin = "máoyī",
        targetTranslation = "Sweter wol",
        correctAnswer = "Sweter wol",
        audioToSpeak = "毛衣",
        pictureOptions = listOf(
            PictureOption("u90_s1_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u90_s1_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u90_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u90_s1_p2_q3_pc1_opt4", "Sweter wol", "", R.drawable.art_cloth_shirt, true)
        )
    ),
    Exercise(
        id = "u90_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s1_p2_m3_1", "毛衣", "máoyī", "Sweter wol"),
            MatchPairItem("u90_s1_p2_m3_2", "外套", "wàitào", "Jaket / mantel"),
            MatchPairItem("u90_s1_p2_m3_3", "袜子", "wàzi", "Kaus kaki")
        )
    ),

    Exercise(
        id = "u90_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jaket / mantel",
        sentenceWithBlank = "外套 (________)",
        targetHanzi = "外套",
        targetPinyin = "wàitào",
        correctAnswer = "waitao",
        keyboardKeys = listOf("w", "a", "i", "t", "o", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "外套"
    ),

    Exercise(
        id = "u90_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kaus kaki",
        sentenceWithBlank = "袜子 (________)",
        targetHanzi = "袜子",
        targetPinyin = "wàzi",
        correctAnswer = "wazi",
        keyboardKeys = listOf("w", "a", "z", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "袜子"
    ),

    Exercise(
        id = "u90_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 找不到 另 一 只 袜子。",
        targetPinyin = "Wǒ zhǎobudào lìng yì zhī wàzi.",
        targetTranslation = "Saya tidak bisa menemukan kaus kaki yang satunya.",
        correctAnswer = "Saya tidak bisa menemukan kaus kaki yang satunya.",
        audioToSpeak = "我找不到另一只袜子。",
        options = listOf(
            "Saya tidak bisa menemukan kaus kaki yang satunya.",
            "Topimu sungguh bagus.",
            "Matahari sangat terik, pakailah topi.",
            "Saya lupa memakai kacamata saat keluar rumah."
        )
    ),

    Exercise(
        id = "u90_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 给 我 买 新 外套。",
        targetPinyin = "Māma gěi wǒ mǎi xīn wàitào.",
        targetTranslation = "Ibu membelikan saya jaket baru.",
        correctAnswer = "Ibu membelikan saya jaket baru.",
        illustrationRes = 0,
        audioToSpeak = "妈妈给我买新外套。",
        options = listOf(
            "Ibu membelikan saya jaket baru.",
            "Saya lupa memakai kacamata saat keluar rumah.",
            "Pemandangan di sini sungguh indah!",
            "Dia adalah gadis yang cantik."
        )
    ),

    Exercise(
        id = "u90_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tidak bisa menemukan kaus kaki yang satunya.",
        targetHanzi = "我 找不到 另 一 只 袜子。",
        targetPinyin = "Wǒ zhǎobudào lìng yì zhī wàzi.",
        wordChips = listOf("另:lìng", "只:zhī", "一:yì", "找不到:zhǎobudào", "我:Wǒ", "袜子。:wàzi."),
        correctAnswer = "我,找不到,另,一,只,袜子。",
        illustrationRes = 0,
        audioToSpeak = "我找不到另一只袜子。"
    ),

    Exercise(
        id = "u90_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membelikan saya jaket baru.",
        targetHanzi = "妈妈 给 我 买 新 外套。",
        targetPinyin = "Māma gěi wǒ mǎi xīn wàitào.",
        wordChips = listOf("买:mǎi", "我:wǒ", "妈妈:Māma", "新:xīn", "给:gěi", "外套。:wàitào."),
        correctAnswer = "妈妈,给,我,买,新,外套。",
        audioToSpeak = "妈妈给我买新外套。"
    )
)
