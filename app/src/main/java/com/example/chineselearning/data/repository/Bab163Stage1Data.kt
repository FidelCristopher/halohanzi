package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage1Part1Exercises = listOf(
    Exercise(
        id = "u163_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新店今天开业。",
        targetPinyin = "Xīn diàn jīntiān kāiyè.",
        targetTranslation = "Toko baru buka hari ini.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("开业。:kāiyè.", "店:diàn", "今天:jīntiān", "新:Xīn"),
        correctAnswer = "新,店,今天,开业。",
        audioToSpeak = "新店今天开业。"
    ),
    Exercise(
        id = "u163_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥准备自己创业。",
        targetPinyin = "Gēge zhǔnbèi zìjǐ chuàngyè.",
        targetTranslation = "Kakak laki-laki bersiap merintis usaha sendiri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("准备:zhǔnbèi", "哥哥:Gēge", "创业。:chuàngyè.", "自己:zìjǐ"),
        correctAnswer = "哥哥,准备,自己,创业。",
        audioToSpeak = "哥哥准备自己创业。"
    ),
    Exercise(
        id = "u163_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新店今天开业。",
        targetPinyin = "Xīn diàn jīntiān kāiyè.",
        targetTranslation = "Toko baru buka hari ini.",
        sentenceWithBlank = "____ 店 今天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "开业。:kāiyè.", "店:diàn", "今天:jīntiān"),
        correctAnswer = "新,开业。",
        audioToSpeak = "新店今天开业。"
    ),
    Exercise(
        id = "u163_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥准备自己创业。",
        targetPinyin = "Gēge zhǔnbèi zìjǐ chuàngyè.",
        targetTranslation = "Kakak laki-laki bersiap merintis usaha sendiri.",
        sentenceWithBlank = "____ 准备 自己 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "创业。:chuàngyè.", "准备:zhǔnbèi", "自己:zìjǐ"),
        correctAnswer = "哥哥,创业。",
        audioToSpeak = "哥哥准备自己创业。"
    ),
    Exercise(
        id = "u163_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创业",
        targetPinyin = "chuàngyè",
        targetTranslation = "Merintis usaha",
        correctAnswer = "Merintis usaha",
        audioToSpeak = "创业",
        pictureOptions = listOf(
            PictureOption("u163_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u163_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u163_s1_p1_opt1_1", "Merintis usaha", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u163_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u163_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开业",
        targetPinyin = "kāiyè",
        targetTranslation = "Membuka usaha",
        correctAnswer = "Membuka usaha",
        audioToSpeak = "开业",
        pictureOptions = listOf(
            PictureOption("u163_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u163_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u163_s1_p1_opt2_1", "Membuka usaha", "", R.drawable.art_pos_out, true),
            PictureOption("u163_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u163_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事业",
        targetPinyin = "shìyè",
        targetTranslation = "Karier / usaha",
        correctAnswer = "Karier / usaha",
        audioToSpeak = "事业",
        pictureOptions = listOf(
            PictureOption("u163_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u163_s1_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u163_s1_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u163_s1_p1_q3_pc1_opt3", "Karier / usaha", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u163_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s1_p1_m3_1", "创业", "chuàngyè", "Merintis usaha"),
            MatchPairItem("u163_s1_p1_m3_2", "开业", "kāiyè", "Membuka usaha"),
            MatchPairItem("u163_s1_p1_m3_3", "事业", "shìyè", "Karier / usaha")
        )
    ),

    Exercise(
        id = "u163_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merintis usaha",
        sentenceWithBlank = "创业 (________)",
        targetHanzi = "创业",
        targetPinyin = "chuàngyè",
        correctAnswer = "chuangye",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "y", "e", "i", "o", "s", "t"),
        audioToSpeak = "创业"
    ),

    Exercise(
        id = "u163_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membuka usaha",
        sentenceWithBlank = "开业 (________)",
        targetHanzi = "开业",
        targetPinyin = "kāiyè",
        correctAnswer = "kaiye",
        keyboardKeys = listOf("k", "a", "i", "y", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "开业"
    ),

    Exercise(
        id = "u163_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 店 今天 开业。",
        targetPinyin = "Xīn diàn jīntiān kāiyè.",
        targetTranslation = "Toko baru buka hari ini.",
        correctAnswer = "Toko baru buka hari ini.",
        audioToSpeak = "新店今天开业。",
        options = listOf(
            "Toko baru buka hari ini.",
            "Aplikasi ponsel perlu diperbarui.",
            "Kita harus terus berinovasi.",
            "Perusahaan ini memutuskan memperluas skala usaha."
        )
    ),

    Exercise(
        id = "u163_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 准备 自己 创业。",
        targetPinyin = "Gēge zhǔnbèi zìjǐ chuàngyè.",
        targetTranslation = "Kakak laki-laki bersiap merintis usaha sendiri.",
        correctAnswer = "Kakak laki-laki bersiap merintis usaha sendiri.",
        illustrationRes = 0,
        audioToSpeak = "哥哥准备自己创业。",
        options = listOf(
            "Kakak laki-laki bersiap merintis usaha sendiri.",
            "Perusahaan ini memutuskan memperluas skala usaha.",
            "Situs web ini selalu diperbarui setiap hari.",
            "Dia adalah lawan yang sangat kuat."
        )
    ),

    Exercise(
        id = "u163_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko baru buka hari ini.",
        targetHanzi = "新 店 今天 开业。",
        targetPinyin = "Xīn diàn jīntiān kāiyè.",
        wordChips = listOf("开业。:kāiyè.", "店:diàn", "今天:jīntiān", "新:Xīn"),
        correctAnswer = "新,店,今天,开业。",
        illustrationRes = 0,
        audioToSpeak = "新店今天开业。"
    ),

    Exercise(
        id = "u163_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki bersiap merintis usaha sendiri.",
        targetHanzi = "哥哥 准备 自己 创业。",
        targetPinyin = "Gēge zhǔnbèi zìjǐ chuàngyè.",
        wordChips = listOf("准备:zhǔnbèi", "哥哥:Gēge", "创业。:chuàngyè.", "自己:zìjǐ"),
        correctAnswer = "哥哥,准备,自己,创业。",
        audioToSpeak = "哥哥准备自己创业。"
    )
)

val bab163Stage1Part2Exercises = listOf(
    Exercise(
        id = "u163_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开业",
        targetPinyin = "kāiyè",
        targetTranslation = "Membuka usaha",
        correctAnswer = "Membuka usaha",
        audioToSpeak = "开业",
        pictureOptions = listOf(
            PictureOption("u163_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u163_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u163_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u163_s1_p2_opt1_1", "Membuka usaha", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u163_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事业",
        targetPinyin = "shìyè",
        targetTranslation = "Karier / usaha",
        correctAnswer = "Karier / usaha",
        audioToSpeak = "事业",
        pictureOptions = listOf(
            PictureOption("u163_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u163_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u163_s1_p2_opt2_1", "Karier / usaha", "", R.drawable.art_work_office, true),
            PictureOption("u163_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u163_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创业",
        targetPinyin = "chuàngyè",
        targetTranslation = "Merintis usaha",
        correctAnswer = "Merintis usaha",
        audioToSpeak = "创业",
        pictureOptions = listOf(
            PictureOption("u163_s1_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u163_s1_p2_q3_pc1_opt1", "Merintis usaha", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u163_s1_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u163_s1_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u163_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s1_p2_m3_1", "创业", "chuàngyè", "Merintis usaha"),
            MatchPairItem("u163_s1_p2_m3_2", "开业", "kāiyè", "Membuka usaha"),
            MatchPairItem("u163_s1_p2_m3_3", "事业", "shìyè", "Karier / usaha")
        )
    ),

    Exercise(
        id = "u163_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membuka usaha",
        sentenceWithBlank = "开业 (________)",
        targetHanzi = "开业",
        targetPinyin = "kāiyè",
        correctAnswer = "kaiye",
        keyboardKeys = listOf("k", "a", "i", "y", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "开业"
    ),

    Exercise(
        id = "u163_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Karier / usaha",
        sentenceWithBlank = "事业 (________)",
        targetHanzi = "事业",
        targetPinyin = "shìyè",
        correctAnswer = "shiye",
        keyboardKeys = listOf("s", "h", "i", "y", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "事业"
    ),

    Exercise(
        id = "u163_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 的 事业 越来越 成功！",
        targetPinyin = "Zhù nǐ de shìyè yuèláiyuè chénggōng!",
        targetTranslation = "Semoga kariermu semakin sukses!",
        correctAnswer = "Semoga kariermu semakin sukses!",
        audioToSpeak = "祝你的事业越来越成功！",
        options = listOf(
            "Semoga kariermu semakin sukses!",
            "Kita harus terus berinovasi.",
            "Perusahaan ini memutuskan memperluas skala usaha.",
            "Situs web ini selalu diperbarui setiap hari."
        )
    ),

    Exercise(
        id = "u163_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "朋友 的 咖啡店 明天 正式 开业。",
        targetPinyin = "Péngyou de kāfēidiàn míngtiān zhèngshì kāiyè.",
        targetTranslation = "Kedai kopi teman saya resmi buka besok.",
        correctAnswer = "Kedai kopi teman saya resmi buka besok.",
        illustrationRes = 0,
        audioToSpeak = "朋友的咖啡店明天正式开业。",
        options = listOf(
            "Kedai kopi teman saya resmi buka besok.",
            "Situs web ini selalu diperbarui setiap hari.",
            "Dia adalah lawan yang sangat kuat.",
            "Kami memiliki banyak keunggulan."
        )
    ),

    Exercise(
        id = "u163_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga kariermu semakin sukses!",
        targetHanzi = "祝 你 的 事业 越来越 成功！",
        targetPinyin = "Zhù nǐ de shìyè yuèláiyuè chénggōng!",
        wordChips = listOf("你:nǐ", "成功！:chénggōng!", "越来越:yuèláiyuè", "的:de", "祝:Zhù", "事业:shìyè"),
        correctAnswer = "祝,你,的,事业,越来越,成功！",
        illustrationRes = 0,
        audioToSpeak = "祝你的事业越来越成功！"
    ),

    Exercise(
        id = "u163_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedai kopi teman saya resmi buka besok.",
        targetHanzi = "朋友 的 咖啡店 明天 正式 开业。",
        targetPinyin = "Péngyou de kāfēidiàn míngtiān zhèngshì kāiyè.",
        wordChips = listOf("正式:zhèngshì", "的:de", "朋友:Péngyou", "开业。:kāiyè.", "咖啡店:kāfēidiàn", "明天:míngtiān"),
        correctAnswer = "朋友,的,咖啡店,明天,正式,开业。",
        audioToSpeak = "朋友的咖啡店明天正式开业。"
    )
)
