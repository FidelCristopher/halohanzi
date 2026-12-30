package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab112Stage1Part1Exercises = listOf(
    Exercise(
        id = "u112_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "欢迎光临我们店！",
        targetPinyin = "Huānyíng guānglín wǒmen diàn!",
        targetTranslation = "Selamat datang di toko kami!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("光临:guānglín", "欢迎:Huānyíng", "店！:diàn!", "我们:wǒmen"),
        correctAnswer = "欢迎,光临,我们,店！",
        audioToSpeak = "欢迎光临我们店！"
    ),
    Exercise(
        id = "u112_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是这里的主人。",
        targetPinyin = "Tā shì zhèlǐ de zhǔrén.",
        targetTranslation = "Dia adalah tuan rumah di sini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这里:zhèlǐ", "的:de", "主人。:zhǔrén.", "是:shì", "他:Tā"),
        correctAnswer = "他,是,这里,的,主人。",
        audioToSpeak = "他是这里的主人。"
    ),
    Exercise(
        id = "u112_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "欢迎光临我们店！",
        targetPinyin = "Huānyíng guānglín wǒmen diàn!",
        targetTranslation = "Selamat datang di toko kami!",
        sentenceWithBlank = "____ 光临 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("欢迎:Huānyíng", "店！:diàn!", "光临:guānglín", "我们:wǒmen"),
        correctAnswer = "欢迎,店！",
        audioToSpeak = "欢迎光临我们店！"
    ),
    Exercise(
        id = "u112_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是这里的主人。",
        targetPinyin = "Tā shì zhèlǐ de zhǔrén.",
        targetTranslation = "Dia adalah tuan rumah di sini.",
        sentenceWithBlank = "____ 是 这里 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "主人。:zhǔrén.", "这里:zhèlǐ", "的:de"),
        correctAnswer = "他,主人。",
        audioToSpeak = "他是这里的主人。"
    ),
    Exercise(
        id = "u112_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光临",
        targetPinyin = "guānglín",
        targetTranslation = "Berkenan hadir",
        correctAnswer = "Berkenan hadir",
        audioToSpeak = "光临",
        pictureOptions = listOf(
            PictureOption("u112_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u112_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u112_s1_p1_opt1_1", "Berkenan hadir", "", R.drawable.art_sun_morning, true),
            PictureOption("u112_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u112_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘉宾",
        targetPinyin = "jiābīn",
        targetTranslation = "Tamu kehormatan",
        correctAnswer = "Tamu kehormatan",
        audioToSpeak = "嘉宾",
        pictureOptions = listOf(
            PictureOption("u112_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u112_s1_p1_opt2_1", "Tamu kehormatan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u112_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u112_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u112_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主人",
        targetPinyin = "zhǔrén",
        targetTranslation = "Tuan rumah / pemilik",
        correctAnswer = "Tuan rumah / pemilik",
        audioToSpeak = "主人",
        pictureOptions = listOf(
            PictureOption("u112_s1_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u112_s1_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u112_s1_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u112_s1_p1_q3_pc1_opt4", "Tuan rumah / pemilik", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u112_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s1_p1_m3_1", "光临", "guānglín", "Berkenan hadir"),
            MatchPairItem("u112_s1_p1_m3_2", "嘉宾", "jiābīn", "Tamu kehormatan"),
            MatchPairItem("u112_s1_p1_m3_3", "主人", "zhǔrén", "Tuan rumah / pemilik")
        )
    ),

    Exercise(
        id = "u112_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkenan hadir",
        sentenceWithBlank = "光临 (________)",
        targetHanzi = "光临",
        targetPinyin = "guānglín",
        correctAnswer = "guanglin",
        keyboardKeys = listOf("g", "u", "a", "n", "l", "i", "e", "o", "h", "s", "t", "m"),
        audioToSpeak = "光临"
    ),

    Exercise(
        id = "u112_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tamu kehormatan",
        sentenceWithBlank = "嘉宾 (________)",
        targetHanzi = "嘉宾",
        targetPinyin = "jiābīn",
        correctAnswer = "jiabin",
        keyboardKeys = listOf("j", "i", "a", "b", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "嘉宾"
    ),

    Exercise(
        id = "u112_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 光临 我们 店！",
        targetPinyin = "Huānyíng guānglín wǒmen diàn!",
        targetTranslation = "Selamat datang di toko kami!",
        correctAnswer = "Selamat datang di toko kami!",
        audioToSpeak = "欢迎光临我们店！",
        options = listOf(
            "Selamat datang di toko kami!",
            "Kami pergi menyambut tamu.",
            "Dia menjamu semua orang dengan hangat.",
            "Semua orang bersama-sama menyambut tahun baru."
        )
    ),

    Exercise(
        id = "u112_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 这里 的 主人。",
        targetPinyin = "Tā shì zhèlǐ de zhǔrén.",
        targetTranslation = "Dia adalah tuan rumah di sini.",
        correctAnswer = "Dia adalah tuan rumah di sini.",
        illustrationRes = 0,
        audioToSpeak = "他是这里的主人。",
        options = listOf(
            "Dia adalah tuan rumah di sini.",
            "Semua orang bersama-sama menyambut tahun baru.",
            "Kami berjalan pelan menghadap matahari.",
            "Permisi, siapa marga Anda?"
        )
    ),

    Exercise(
        id = "u112_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat datang di toko kami!",
        targetHanzi = "欢迎 光临 我们 店！",
        targetPinyin = "Huānyíng guānglín wǒmen diàn!",
        wordChips = listOf("光临:guānglín", "欢迎:Huānyíng", "店！:diàn!", "我们:wǒmen"),
        correctAnswer = "欢迎,光临,我们,店！",
        illustrationRes = 0,
        audioToSpeak = "欢迎光临我们店！"
    ),

    Exercise(
        id = "u112_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah tuan rumah di sini.",
        targetHanzi = "他 是 这里 的 主人。",
        targetPinyin = "Tā shì zhèlǐ de zhǔrén.",
        wordChips = listOf("这里:zhèlǐ", "的:de", "主人。:zhǔrén.", "是:shì", "他:Tā"),
        correctAnswer = "他,是,这里,的,主人。",
        audioToSpeak = "他是这里的主人。"
    )
)

val bab112Stage1Part2Exercises = listOf(
    Exercise(
        id = "u112_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘉宾",
        targetPinyin = "jiābīn",
        targetTranslation = "Tamu kehormatan",
        correctAnswer = "Tamu kehormatan",
        audioToSpeak = "嘉宾",
        pictureOptions = listOf(
            PictureOption("u112_s1_p2_opt1_1", "Tamu kehormatan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u112_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u112_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u112_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u112_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主人",
        targetPinyin = "zhǔrén",
        targetTranslation = "Tuan rumah / pemilik",
        correctAnswer = "Tuan rumah / pemilik",
        audioToSpeak = "主人",
        pictureOptions = listOf(
            PictureOption("u112_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u112_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u112_s1_p2_opt2_1", "Tuan rumah / pemilik", "", R.drawable.art_fam_home, true),
            PictureOption("u112_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u112_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光临",
        targetPinyin = "guānglín",
        targetTranslation = "Berkenan hadir",
        correctAnswer = "Berkenan hadir",
        audioToSpeak = "光临",
        pictureOptions = listOf(
            PictureOption("u112_s1_p2_q3_pc1_opt1", "Berkenan hadir", "", R.drawable.art_sun_morning, true),
            PictureOption("u112_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u112_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u112_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u112_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s1_p2_m3_1", "光临", "guānglín", "Berkenan hadir"),
            MatchPairItem("u112_s1_p2_m3_2", "嘉宾", "jiābīn", "Tamu kehormatan"),
            MatchPairItem("u112_s1_p2_m3_3", "主人", "zhǔrén", "Tuan rumah / pemilik")
        )
    ),

    Exercise(
        id = "u112_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tamu kehormatan",
        sentenceWithBlank = "嘉宾 (________)",
        targetHanzi = "嘉宾",
        targetPinyin = "jiābīn",
        correctAnswer = "jiabin",
        keyboardKeys = listOf("j", "i", "a", "b", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "嘉宾"
    ),

    Exercise(
        id = "u112_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tuan rumah / pemilik",
        sentenceWithBlank = "主人 (________)",
        targetHanzi = "主人",
        targetPinyin = "zhǔrén",
        correctAnswer = "zhuren",
        keyboardKeys = listOf("z", "h", "u", "r", "e", "n", "a", "i", "o", "g", "s", "t"),
        audioToSpeak = "主人"
    ),

    Exercise(
        id = "u112_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 来 了 很多 重要 嘉宾。",
        targetPinyin = "Jīntiān lái le hěnduō zhòngyào jiābīn.",
        targetTranslation = "Hari ini datang banyak tamu kehormatan penting.",
        correctAnswer = "Hari ini datang banyak tamu kehormatan penting.",
        audioToSpeak = "今天来了很多重要嘉宾。",
        options = listOf(
            "Hari ini datang banyak tamu kehormatan penting.",
            "Dia menjamu semua orang dengan hangat.",
            "Semua orang bersama-sama menyambut tahun baru.",
            "Kami berjalan pelan menghadap matahari."
        )
    ),

    Exercise(
        id = "u112_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小狗 看 到 主人 非常 开心。",
        targetPinyin = "Xiǎogǒu kàn dào zhǔrén fēicháng kāixīn.",
        targetTranslation = "Anak anjing sangat senang melihat pemiliknya.",
        correctAnswer = "Anak anjing sangat senang melihat pemiliknya.",
        illustrationRes = 0,
        audioToSpeak = "小狗看到主人非常开心。",
        options = listOf(
            "Anak anjing sangat senang melihat pemiliknya.",
            "Kami berjalan pelan menghadap matahari.",
            "Permisi, siapa marga Anda?",
            "Kami sangat menghormati guru."
        )
    ),

    Exercise(
        id = "u112_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini datang banyak tamu kehormatan penting.",
        targetHanzi = "今天 来 了 很多 重要 嘉宾。",
        targetPinyin = "Jīntiān lái le hěnduō zhòngyào jiābīn.",
        wordChips = listOf("很多:hěnduō", "了:le", "嘉宾。:jiābīn.", "来:lái", "今天:Jīntiān", "重要:zhòngyào"),
        correctAnswer = "今天,来,了,很多,重要,嘉宾。",
        illustrationRes = 0,
        audioToSpeak = "今天来了很多重要嘉宾。"
    ),

    Exercise(
        id = "u112_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak anjing sangat senang melihat pemiliknya.",
        targetHanzi = "小狗 看 到 主人 非常 开心。",
        targetPinyin = "Xiǎogǒu kàn dào zhǔrén fēicháng kāixīn.",
        wordChips = listOf("看:kàn", "小狗:Xiǎogǒu", "开心。:kāixīn.", "主人:zhǔrén", "非常:fēicháng", "到:dào"),
        correctAnswer = "小狗,看,到,主人,非常,开心。",
        audioToSpeak = "小狗看到主人非常开心。"
    )
)
