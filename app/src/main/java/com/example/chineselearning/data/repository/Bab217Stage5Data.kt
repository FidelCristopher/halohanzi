package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab217Stage5Part1Exercises = listOf(
    Exercise(
        id = "u217_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听说放假他脸上露出了开心的笑容",
        targetPinyin = "Tīngshuō fàngjià tā liǎnshàng lòu chū le kāixīn de xiàoróng",
        targetTranslation = "Mendengar libur wajahnya menampakkan senyum gembira.",
        dialogueSpeakerText = "清晨树叶上挂着晶莹的露珠",
        dialogueSpeakerPinyin = "Qīngchén shùyè shàng guàzhe jīngyíng de lù zhū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("脸上:liǎnshàng", "他:tā", "笑容:xiàoróng", "出:chū", "的:de", "放假:fàngjià", "听说:Tīngshuō", "了:le", "露:lòu", "开心:kāixīn"),
        correctAnswer = "听说,放假,他,脸上,露,出,了,开心,的,笑容",
        audioToSpeak = "听说放假他脸上露出了开心的笑容"
    ),
    Exercise(
        id = "u217_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清晨树叶上挂着晶莹的露珠",
        targetPinyin = "Qīngchén shùyè shàng guàzhe jīngyíng de lù zhū",
        targetTranslation = "Pagi buta di atas daun bergantung tetesan embun bening.",
        dialogueSpeakerText = "听说放假他脸上露出了开心的笑容",
        dialogueSpeakerPinyin = "Tīngshuō fàngjià tā liǎnshàng lòu chū le kāixīn de xiàoróng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("树叶:shùyè", "露:lù", "挂着:guàzhe", "上:shàng", "的:de", "清晨:Qīngchén", "珠:zhū", "晶莹:jīngyíng"),
        correctAnswer = "清晨,树叶,上,挂着,晶莹,的,露,珠",
        audioToSpeak = "清晨树叶上挂着晶莹的露珠"
    ),
    Exercise(
        id = "u217_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听说放假他脸上露出了开心的笑容",
        targetPinyin = "Tīngshuō fàngjià tā liǎnshàng lòu chū le kāixīn de xiàoróng",
        targetTranslation = "Mendengar libur wajahnya menampakkan senyum gembira.",
        sentenceWithBlank = "____ 放假 他 脸上 露 出 了 开心 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听说:Tīngshuō", "笑容:xiàoróng", "脸上:liǎnshàng", "他:tā"),
        correctAnswer = "听说,笑容",
        audioToSpeak = "听说放假他脸上露出了开心的笑容"
    ),
    Exercise(
        id = "u217_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清晨树叶上挂着晶莹的露珠",
        targetPinyin = "Qīngchén shùyè shàng guàzhe jīngyíng de lù zhū",
        targetTranslation = "Pagi buta di atas daun bergantung tetesan embun bening.",
        sentenceWithBlank = "____ 树叶 上 挂着 晶莹 的 露 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清晨:Qīngchén", "珠:zhū", "树叶:shùyè", "露:lù"),
        correctAnswer = "清晨,珠",
        audioToSpeak = "清晨树叶上挂着晶莹的露珠"
    ),
    Exercise(
        id = "u217_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "露",
        targetPinyin = "lòu",
        targetTranslation = "terlihat / menampakkan",
        correctAnswer = "terlihat / menampakkan",
        audioToSpeak = "露",
        pictureOptions = listOf(
            PictureOption("u217_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u217_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u217_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u217_s5_p1_opt1_1", "terlihat / menampakkan", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u217_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "露",
        targetPinyin = "lù",
        targetTranslation = "embun / menampakkan (formal)",
        correctAnswer = "embun / menampakkan (formal)",
        audioToSpeak = "露",
        pictureOptions = listOf(
            PictureOption("u217_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u217_s5_p1_opt2_1", "embun / menampakkan (formal)", "", R.drawable.art_pos_out, true),
            PictureOption("u217_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u217_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u217_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泡",
        targetPinyin = "pào",
        targetTranslation = "menyeduh / merendam",
        correctAnswer = "menyeduh / merendam",
        audioToSpeak = "泡",
        pictureOptions = listOf(
            PictureOption("u217_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u217_s5_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_cake, false),
            PictureOption("u217_s5_p1_q3_pc1_opt4", "menyeduh / merendam", "", R.drawable.art_food_tea, true),
            PictureOption("u217_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u217_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s5_p1_m3_1", "露", "lòu", "terlihat / menampakkan"),
            MatchPairItem("u217_s5_p1_m3_2", "露", "lù", "embun / menampakkan (formal)"),
            MatchPairItem("u217_s5_p1_m3_3", "泡", "pào", "menyeduh / merendam")
        )
    ),

    Exercise(
        id = "u217_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlihat / menampakkan",
        sentenceWithBlank = "露 (________)",
        targetHanzi = "露",
        targetPinyin = "lòu",
        correctAnswer = "lou",
        keyboardKeys = listOf("l", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "露"
    ),

    Exercise(
        id = "u217_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "embun / menampakkan (formal)",
        sentenceWithBlank = "露 (________)",
        targetHanzi = "露",
        targetPinyin = "lù",
        correctAnswer = "lu",
        keyboardKeys = listOf("l", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "露"
    ),

    Exercise(
        id = "u217_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说 放假 他 脸上 露 出 了 开心 的 笑容",
        targetPinyin = "Tīngshuō fàngjià tā liǎnshàng lòu chū le kāixīn de xiàoróng",
        targetTranslation = "Mendengar libur wajahnya menampakkan senyum gembira.",
        correctAnswer = "Mendengar libur wajahnya menampakkan senyum gembira.",
        audioToSpeak = "听说放假他脸上露出了开心的笑容",
        options = listOf(
            "Mendengar libur wajahnya menampakkan senyum gembira.",
            "Udara puncak gunung tipis, kadar oksigen lebih rendah.",
            "Suasana membaca di kafe ini sangat tenang dan nyaman.",
            "Begitu musik berbunyi suasana pesta langsung meriah."
        )
    ),

    Exercise(
        id = "u217_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "清晨 树叶 上 挂着 晶莹 的 露 珠",
        targetPinyin = "Qīngchén shùyè shàng guàzhe jīngyíng de lù zhū",
        targetTranslation = "Pagi buta di atas daun bergantung tetesan embun bening.",
        correctAnswer = "Pagi buta di atas daun bergantung tetesan embun bening.",
        illustrationRes = 0,
        audioToSpeak = "清晨树叶上挂着晶莹的露珠",
        options = listOf(
            "Pagi buta di atas daun bergantung tetesan embun bening.",
            "Silakan duduk sebentar saya seduhkan seteko teh hijau.",
            "Malam musim dingin merendam kaki di air hangat sangat menghilangkan lelah.",
            "Beras sudah dicuci dan dimasukkan ke rice cooker untuk dimasak."
        )
    ),

    Exercise(
        id = "u217_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar libur wajahnya menampakkan senyum gembira.",
        targetHanzi = "听说 放假 他 脸上 露 出 了 开心 的 笑容",
        targetPinyin = "Tīngshuō fàngjià tā liǎnshàng lòu chū le kāixīn de xiàoróng",
        wordChips = listOf("脸上:liǎnshàng", "他:tā", "笑容:xiàoróng", "出:chū", "的:de", "放假:fàngjià", "听说:Tīngshuō", "了:le", "露:lòu", "开心:kāixīn"),
        correctAnswer = "听说,放假,他,脸上,露,出,了,开心,的,笑容",
        illustrationRes = 0,
        audioToSpeak = "听说放假他脸上露出了开心的笑容"
    ),

    Exercise(
        id = "u217_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi buta di atas daun bergantung tetesan embun bening.",
        targetHanzi = "清晨 树叶 上 挂着 晶莹 的 露 珠",
        targetPinyin = "Qīngchén shùyè shàng guàzhe jīngyíng de lù zhū",
        wordChips = listOf("树叶:shùyè", "露:lù", "挂着:guàzhe", "上:shàng", "的:de", "清晨:Qīngchén", "珠:zhū", "晶莹:jīngyíng"),
        correctAnswer = "清晨,树叶,上,挂着,晶莹,的,露,珠",
        audioToSpeak = "清晨树叶上挂着晶莹的露珠"
    )
)

val bab217Stage5Part2Exercises = listOf(
    Exercise(
        id = "u217_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "露",
        targetPinyin = "lù",
        targetTranslation = "embun / menampakkan (formal)",
        correctAnswer = "embun / menampakkan (formal)",
        audioToSpeak = "露",
        pictureOptions = listOf(
            PictureOption("u217_s5_p2_opt1_1", "embun / menampakkan (formal)", "", R.drawable.art_pos_out, true),
            PictureOption("u217_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u217_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u217_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u217_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泡",
        targetPinyin = "pào",
        targetTranslation = "menyeduh / merendam",
        correctAnswer = "menyeduh / merendam",
        audioToSpeak = "泡",
        pictureOptions = listOf(
            PictureOption("u217_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u217_s5_p2_opt2_1", "menyeduh / merendam", "", R.drawable.art_food_tea, true),
            PictureOption("u217_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u217_s5_p2_opt2_2", "teh", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u217_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s5_p2_m3_1", "露", "lòu", "terlihat / menampakkan"),
            MatchPairItem("u217_s5_p2_m3_2", "露", "lù", "embun / menampakkan (formal)"),
            MatchPairItem("u217_s5_p2_m3_3", "泡", "pào", "menyeduh / merendam")
        )
    ),

    Exercise(
        id = "u217_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "embun / menampakkan (formal)",
        sentenceWithBlank = "露 (________)",
        targetHanzi = "露",
        targetPinyin = "lù",
        correctAnswer = "lu",
        keyboardKeys = listOf("l", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "露"
    ),

    Exercise(
        id = "u217_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeduh / merendam",
        sentenceWithBlank = "泡 (________)",
        targetHanzi = "泡",
        targetPinyin = "pào",
        correctAnswer = "pao",
        keyboardKeys = listOf("p", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "泡"
    ),

    Exercise(
        id = "u217_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 坐 一下 我 去 给 您 泡 一 壶 绿茶",
        targetPinyin = "Qǐng zuò yíxià wǒ qù gěi nín pào yì hú lǜchá",
        targetTranslation = "Silakan duduk sebentar saya seduhkan seteko teh hijau.",
        correctAnswer = "Silakan duduk sebentar saya seduhkan seteko teh hijau.",
        audioToSpeak = "请坐一下我去给您泡一壶绿茶",
        options = listOf(
            "Silakan duduk sebentar saya seduhkan seteko teh hijau.",
            "Suasana membaca di kafe ini sangat tenang dan nyaman.",
            "Begitu musik berbunyi suasana pesta langsung meriah.",
            "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak."
        )
    ),

    Exercise(
        id = "u217_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "冬天 晚上 用 热水 泡 脚 特别 解乏",
        targetPinyin = "Dōngtiān wǎnshang yòng rèshuǐ pào jiǎo tèbié jiěfá",
        targetTranslation = "Malam musim dingin merendam kaki di air hangat sangat menghilangkan lelah.",
        correctAnswer = "Malam musim dingin merendam kaki di air hangat sangat menghilangkan lelah.",
        illustrationRes = 0,
        audioToSpeak = "冬天晚上用热水泡脚特别解乏",
        options = listOf(
            "Malam musim dingin merendam kaki di air hangat sangat menghilangkan lelah.",
            "Silakan duduk sebentar saya seduhkan seteko teh hijau.",
            "Beras sudah dicuci dan dimasukkan ke rice cooker untuk dimasak.",
            "Di bawah pohon taman dua orang tua sedang bermain catur Tiongkok."
        )
    ),

    Exercise(
        id = "u217_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan duduk sebentar saya seduhkan seteko teh hijau.",
        targetHanzi = "请 坐 一下 我 去 给 您 泡 一 壶 绿茶",
        targetPinyin = "Qǐng zuò yíxià wǒ qù gěi nín pào yì hú lǜchá",
        wordChips = listOf("一:yì", "您:nín", "给:gěi", "绿茶:lǜchá", "壶:hú", "泡:pào", "请:Qǐng", "去:qù", "坐:zuò", "我:wǒ", "一下:yíxià"),
        correctAnswer = "请,坐,一下,我,去,给,您,泡,一,壶,绿茶",
        illustrationRes = 0,
        audioToSpeak = "请坐一下我去给您泡一壶绿茶"
    ),

    Exercise(
        id = "u217_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam musim dingin merendam kaki di air hangat sangat menghilangkan lelah.",
        targetHanzi = "冬天 晚上 用 热水 泡 脚 特别 解乏",
        targetPinyin = "Dōngtiān wǎnshang yòng rèshuǐ pào jiǎo tèbié jiěfá",
        wordChips = listOf("冬天:Dōngtiān", "解乏:jiěfá", "脚:jiǎo", "热水:rèshuǐ", "特别:tèbié", "用:yòng", "晚上:wǎnshang", "泡:pào"),
        correctAnswer = "冬天,晚上,用,热水,泡,脚,特别,解乏",
        audioToSpeak = "冬天晚上用热水泡脚特别解乏"
    )
)
