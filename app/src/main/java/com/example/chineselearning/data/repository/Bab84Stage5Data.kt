package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage5Part1Exercises = listOf(
    Exercise(
        id = "u84_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我租了一套房子。",
        targetPinyin = "Wǒ zū le yítào fángzi.",
        targetTranslation = "Saya menyewa sebuah rumah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一套:yítào", "我:Wǒ", "了:le", "房子。:fángzi.", "租:zū"),
        correctAnswer = "我,租,了,一套,房子。",
        audioToSpeak = "我租了一套房子。"
    ),
    Exercise(
        id = "u84_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "房东对我们很好。",
        targetPinyin = "Fángdōng duì wǒmen hěn hǎo.",
        targetTranslation = "Pemilik rumah sangat baik kepada kami.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "对:duì", "好。:hǎo.", "房东:Fángdōng", "很:hěn"),
        correctAnswer = "房东,对,我们,很,好。",
        audioToSpeak = "房东对我们很好。"
    ),
    Exercise(
        id = "u84_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我租了一套房子。",
        targetPinyin = "Wǒ zū le yítào fángzi.",
        targetTranslation = "Saya menyewa sebuah rumah.",
        sentenceWithBlank = "____ 租 了 一套 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "房子。:fángzi.", "一套:yítào", "了:le"),
        correctAnswer = "我,房子。",
        audioToSpeak = "我租了一套房子。"
    ),
    Exercise(
        id = "u84_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "房东对我们很好。",
        targetPinyin = "Fángdōng duì wǒmen hěn hǎo.",
        targetTranslation = "Pemilik rumah sangat baik kepada kami.",
        sentenceWithBlank = "____ 对 我们 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("房东:Fángdōng", "好。:hǎo.", "我们:wǒmen", "对:duì"),
        correctAnswer = "房东,好。",
        audioToSpeak = "房东对我们很好。"
    ),
    Exercise(
        id = "u84_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "租",
        targetPinyin = "zū",
        targetTranslation = "Menyewa",
        correctAnswer = "Menyewa",
        audioToSpeak = "租",
        pictureOptions = listOf(
            PictureOption("u84_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u84_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u84_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u84_s5_p1_opt1_1", "Menyewa", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u84_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出租",
        targetPinyin = "chūzū",
        targetTranslation = "Menyewakan",
        correctAnswer = "Menyewakan",
        audioToSpeak = "出租",
        pictureOptions = listOf(
            PictureOption("u84_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u84_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u84_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u84_s5_p1_opt2_1", "Menyewakan", "", R.drawable.art_trans_taxi, true)
        )
    ),

    Exercise(
        id = "u84_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房东",
        targetPinyin = "fángdōng",
        targetTranslation = "Pemilik rumah",
        correctAnswer = "Pemilik rumah",
        audioToSpeak = "房东",
        pictureOptions = listOf(
            PictureOption("u84_s5_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u84_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u84_s5_p1_q3_pc1_opt4", "Pemilik rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s5_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u84_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s5_p1_m3_1", "租", "zū", "Menyewa"),
            MatchPairItem("u84_s5_p1_m3_2", "出租", "chūzū", "Menyewakan"),
            MatchPairItem("u84_s5_p1_m3_3", "房东", "fángdōng", "Pemilik rumah")
        )
    ),

    Exercise(
        id = "u84_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyewa",
        sentenceWithBlank = "租 (________)",
        targetHanzi = "租",
        targetPinyin = "zū",
        correctAnswer = "zu",
        keyboardKeys = listOf("z", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "租"
    ),

    Exercise(
        id = "u84_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyewakan",
        sentenceWithBlank = "出租 (________)",
        targetHanzi = "出租",
        targetPinyin = "chūzū",
        correctAnswer = "chuzu",
        keyboardKeys = listOf("c", "h", "u", "z", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "出租"
    ),

    Exercise(
        id = "u84_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 租 了 一套 房子。",
        targetPinyin = "Wǒ zū le yítào fángzi.",
        targetTranslation = "Saya menyewa sebuah rumah.",
        correctAnswer = "Saya menyewa sebuah rumah.",
        audioToSpeak = "我租了一套房子。",
        options = listOf(
            "Saya menyewa sebuah rumah.",
            "Silakan berjalan keluar dari pintu keluar sebelah kiri.",
            "Pintu masuk taman ada di sana.",
            "Silakan masuk ke dalam dari sini."
        )
    ),

    Exercise(
        id = "u84_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "房东 对 我们 很 好。",
        targetPinyin = "Fángdōng duì wǒmen hěn hǎo.",
        targetTranslation = "Pemilik rumah sangat baik kepada kami.",
        correctAnswer = "Pemilik rumah sangat baik kepada kami.",
        illustrationRes = 0,
        audioToSpeak = "房东对我们很好。",
        options = listOf(
            "Pemilik rumah sangat baik kepada kami.",
            "Dia punya sebuah kamar rumah yang akan disewakan.",
            "Saya ingin menyewa rumah di dekat sekolah.",
            "Uang sewa rumah di sini tidak mahal."
        )
    ),

    Exercise(
        id = "u84_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menyewa sebuah rumah.",
        targetHanzi = "我 租 了 一套 房子。",
        targetPinyin = "Wǒ zū le yítào fángzi.",
        wordChips = listOf("一套:yítào", "我:Wǒ", "了:le", "房子。:fángzi.", "租:zū"),
        correctAnswer = "我,租,了,一套,房子。",
        illustrationRes = 0,
        audioToSpeak = "我租了一套房子。"
    ),

    Exercise(
        id = "u84_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemilik rumah sangat baik kepada kami.",
        targetHanzi = "房东 对 我们 很 好。",
        targetPinyin = "Fángdōng duì wǒmen hěn hǎo.",
        wordChips = listOf("我们:wǒmen", "对:duì", "好。:hǎo.", "房东:Fángdōng", "很:hěn"),
        correctAnswer = "房东,对,我们,很,好。",
        audioToSpeak = "房东对我们很好。"
    )
)

val bab84Stage5Part2Exercises = listOf(
    Exercise(
        id = "u84_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出租",
        targetPinyin = "chūzū",
        targetTranslation = "Menyewakan",
        correctAnswer = "Menyewakan",
        audioToSpeak = "出租",
        pictureOptions = listOf(
            PictureOption("u84_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u84_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u84_s5_p2_opt1_1", "Menyewakan", "", R.drawable.art_trans_taxi, true),
            PictureOption("u84_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u84_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房东",
        targetPinyin = "fángdōng",
        targetTranslation = "Pemilik rumah",
        correctAnswer = "Pemilik rumah",
        audioToSpeak = "房东",
        pictureOptions = listOf(
            PictureOption("u84_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u84_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u84_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u84_s5_p2_opt2_1", "Pemilik rumah", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u84_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "租",
        targetPinyin = "zū",
        targetTranslation = "Menyewa",
        correctAnswer = "Menyewa",
        audioToSpeak = "租",
        pictureOptions = listOf(
            PictureOption("u84_s5_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u84_s5_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u84_s5_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u84_s5_p2_q3_pc1_opt1", "Menyewa", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u84_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s5_p2_m3_1", "租", "zū", "Menyewa"),
            MatchPairItem("u84_s5_p2_m3_2", "出租", "chūzū", "Menyewakan"),
            MatchPairItem("u84_s5_p2_m3_3", "房东", "fángdōng", "Pemilik rumah")
        )
    ),

    Exercise(
        id = "u84_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyewakan",
        sentenceWithBlank = "出租 (________)",
        targetHanzi = "出租",
        targetPinyin = "chūzū",
        correctAnswer = "chuzu",
        keyboardKeys = listOf("c", "h", "u", "z", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "出租"
    ),

    Exercise(
        id = "u84_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemilik rumah",
        sentenceWithBlank = "房东 (________)",
        targetHanzi = "房东",
        targetPinyin = "fángdōng",
        correctAnswer = "fangdong",
        keyboardKeys = listOf("f", "a", "n", "g", "d", "o", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "房东"
    ),

    Exercise(
        id = "u84_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 有 一间 房子 要 出租。",
        targetPinyin = "Tā yǒu yìjiān fángzi yào chūzū.",
        targetTranslation = "Dia punya sebuah kamar rumah yang akan disewakan.",
        correctAnswer = "Dia punya sebuah kamar rumah yang akan disewakan.",
        audioToSpeak = "他有一间房子要出租。",
        options = listOf(
            "Dia punya sebuah kamar rumah yang akan disewakan.",
            "Pintu masuk taman ada di sana.",
            "Silakan masuk ke dalam dari sini.",
            "Toko ini bisa datang ke rumah untuk memperbaiki komputer."
        )
    ),

    Exercise(
        id = "u84_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 想在 学校 附近 租 房子。",
        targetPinyin = "Wǒ xiǎngzài xuéxiào fùjìn zū fángzi.",
        targetTranslation = "Saya ingin menyewa rumah di dekat sekolah.",
        correctAnswer = "Saya ingin menyewa rumah di dekat sekolah.",
        illustrationRes = 0,
        audioToSpeak = "我想在学校附近租房子。",
        options = listOf(
            "Saya ingin menyewa rumah di dekat sekolah.",
            "Dia punya sebuah kamar rumah yang akan disewakan.",
            "Uang sewa rumah di sini tidak mahal.",
            "Silakan masuk, duduklah dengan santai!"
        )
    ),

    Exercise(
        id = "u84_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia punya sebuah kamar rumah yang akan disewakan.",
        targetHanzi = "他 有 一间 房子 要 出租。",
        targetPinyin = "Tā yǒu yìjiān fángzi yào chūzū.",
        wordChips = listOf("他:Tā", "要:yào", "一间:yìjiān", "有:yǒu", "房子:fángzi", "出租。:chūzū."),
        correctAnswer = "他,有,一间,房子,要,出租。",
        illustrationRes = 0,
        audioToSpeak = "他有一间房子要出租。"
    ),

    Exercise(
        id = "u84_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin menyewa rumah di dekat sekolah.",
        targetHanzi = "我 想在 学校 附近 租 房子。",
        targetPinyin = "Wǒ xiǎngzài xuéxiào fùjìn zū fángzi.",
        wordChips = listOf("房子。:fángzi.", "租:zū", "想在:xiǎngzài", "附近:fùjìn", "学校:xuéxiào", "我:Wǒ"),
        correctAnswer = "我,想在,学校,附近,租,房子。",
        audioToSpeak = "我想在学校附近租房子。"
    )
)
