package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage6Part1Exercises = listOf(
    Exercise(
        id = "u152_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我尽量早点到。",
        targetPinyin = "Wǒ jǐnliàng zǎodiǎn dào.",
        targetTranslation = "Saya usahakan datang lebih awal.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("尽量:jǐnliàng", "早点:zǎodiǎn", "我:Wǒ", "到。:dào."),
        correctAnswer = "我,尽量,早点,到。",
        audioToSpeak = "我尽量早点到。"
    ),
    Exercise(
        id = "u152_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "最初我也不懂。",
        targetPinyin = "Zuìchū wǒ yě bù dǒng.",
        targetTranslation = "Pada awalnya saya juga tidak mengerti.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("最初:Zuìchū", "我:wǒ", "懂。:dǒng.", "不:bù", "也:yě"),
        correctAnswer = "最初,我,也,不,懂。",
        audioToSpeak = "最初我也不懂。"
    ),
    Exercise(
        id = "u152_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我尽量早点到。",
        targetPinyin = "Wǒ jǐnliàng zǎodiǎn dào.",
        targetTranslation = "Saya usahakan datang lebih awal.",
        sentenceWithBlank = "____ 尽量 早点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "到。:dào.", "尽量:jǐnliàng", "早点:zǎodiǎn"),
        correctAnswer = "我,到。",
        audioToSpeak = "我尽量早点到。"
    ),
    Exercise(
        id = "u152_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "最初我也不懂。",
        targetPinyin = "Zuìchū wǒ yě bù dǒng.",
        targetTranslation = "Pada awalnya saya juga tidak mengerti.",
        sentenceWithBlank = "____ 我 也 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("最初:Zuìchū", "懂。:dǒng.", "我:wǒ", "不:bù"),
        correctAnswer = "最初,懂。",
        audioToSpeak = "最初我也不懂。"
    ),
    Exercise(
        id = "u152_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "据",
        targetPinyin = "jù",
        targetTranslation = "Menurut / berdasarkan",
        correctAnswer = "Menurut / berdasarkan",
        audioToSpeak = "据",
        pictureOptions = listOf(
            PictureOption("u152_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u152_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u152_s6_p1_opt1_1", "Menurut / berdasarkan", "", R.drawable.art_fam_home, true),
            PictureOption("u152_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u152_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽量",
        targetPinyin = "jǐnliàng",
        targetTranslation = "Semaksimal mungkin",
        correctAnswer = "Semaksimal mungkin",
        audioToSpeak = "尽量",
        pictureOptions = listOf(
            PictureOption("u152_s6_p1_opt2_1", "Semaksimal mungkin", "", R.drawable.art_body_height, true),
            PictureOption("u152_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u152_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最初",
        targetPinyin = "zuìchū",
        targetTranslation = "Pada awalnya",
        correctAnswer = "Pada awalnya",
        audioToSpeak = "最初",
        pictureOptions = listOf(
            PictureOption("u152_s6_p1_q3_pc1_opt2", "Pada awalnya", "", R.drawable.art_pos_front, true),
            PictureOption("u152_s6_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u152_s6_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u152_s6_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u152_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s6_p1_m3_1", "据", "jù", "Menurut / berdasarkan"),
            MatchPairItem("u152_s6_p1_m3_2", "尽量", "jǐnliàng", "Semaksimal mungkin"),
            MatchPairItem("u152_s6_p1_m3_3", "最初", "zuìchū", "Pada awalnya")
        )
    ),

    Exercise(
        id = "u152_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menurut / berdasarkan",
        sentenceWithBlank = "据 (________)",
        targetHanzi = "据",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "据"
    ),

    Exercise(
        id = "u152_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semaksimal mungkin",
        sentenceWithBlank = "尽量 (________)",
        targetHanzi = "尽量",
        targetPinyin = "jǐnliàng",
        correctAnswer = "jinliang",
        keyboardKeys = listOf("j", "i", "n", "l", "a", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "尽量"
    ),

    Exercise(
        id = "u152_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 尽量 早点 到。",
        targetPinyin = "Wǒ jǐnliàng zǎodiǎn dào.",
        targetTranslation = "Saya usahakan datang lebih awal.",
        correctAnswer = "Saya usahakan datang lebih awal.",
        audioToSpeak = "我尽量早点到。",
        options = listOf(
            "Saya usahakan datang lebih awal.",
            "Wartawan segera tiba di lokasi kejadian.",
            "Kita harus mengubah kondisi saat ini.",
            "Suasana langsung di konser luar biasa."
        )
    ),

    Exercise(
        id = "u152_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "最初 我 也 不 懂。",
        targetPinyin = "Zuìchū wǒ yě bù dǒng.",
        targetTranslation = "Pada awalnya saya juga tidak mengerti.",
        correctAnswer = "Pada awalnya saya juga tidak mengerti.",
        illustrationRes = 0,
        audioToSpeak = "最初我也不懂。",
        options = listOf(
            "Pada awalnya saya juga tidak mengerti.",
            "Saya usahakan datang lebih awal.",
            "Katanya besok akan turun salju lebat.",
            "Tolong semuanya sebisa mungkin tetap berhubungan."
        )
    ),

    Exercise(
        id = "u152_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya usahakan datang lebih awal.",
        targetHanzi = "我 尽量 早点 到。",
        targetPinyin = "Wǒ jǐnliàng zǎodiǎn dào.",
        wordChips = listOf("尽量:jǐnliàng", "早点:zǎodiǎn", "我:Wǒ", "到。:dào."),
        correctAnswer = "我,尽量,早点,到。",
        illustrationRes = 0,
        audioToSpeak = "我尽量早点到。"
    ),

    Exercise(
        id = "u152_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada awalnya saya juga tidak mengerti.",
        targetHanzi = "最初 我 也 不 懂。",
        targetPinyin = "Zuìchū wǒ yě bù dǒng.",
        wordChips = listOf("最初:Zuìchū", "我:wǒ", "懂。:dǒng.", "不:bù", "也:yě"),
        correctAnswer = "最初,我,也,不,懂。",
        audioToSpeak = "最初我也不懂。"
    )
)

val bab152Stage6Part2Exercises = listOf(
    Exercise(
        id = "u152_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽量",
        targetPinyin = "jǐnliàng",
        targetTranslation = "Semaksimal mungkin",
        correctAnswer = "Semaksimal mungkin",
        audioToSpeak = "尽量",
        pictureOptions = listOf(
            PictureOption("u152_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s6_p2_opt1_1", "Semaksimal mungkin", "", R.drawable.art_body_height, true),
            PictureOption("u152_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u152_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最初",
        targetPinyin = "zuìchū",
        targetTranslation = "Pada awalnya",
        correctAnswer = "Pada awalnya",
        audioToSpeak = "最初",
        pictureOptions = listOf(
            PictureOption("u152_s6_p2_opt2_1", "Pada awalnya", "", R.drawable.art_pos_front, true),
            PictureOption("u152_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u152_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u152_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u152_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "据",
        targetPinyin = "jù",
        targetTranslation = "Menurut / berdasarkan",
        correctAnswer = "Menurut / berdasarkan",
        audioToSpeak = "据",
        pictureOptions = listOf(
            PictureOption("u152_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u152_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u152_s6_p2_q3_pc1_opt1", "Menurut / berdasarkan", "", R.drawable.art_fam_home, true),
            PictureOption("u152_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u152_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s6_p2_m3_1", "据", "jù", "Menurut / berdasarkan"),
            MatchPairItem("u152_s6_p2_m3_2", "尽量", "jǐnliàng", "Semaksimal mungkin"),
            MatchPairItem("u152_s6_p2_m3_3", "最初", "zuìchū", "Pada awalnya")
        )
    ),

    Exercise(
        id = "u152_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semaksimal mungkin",
        sentenceWithBlank = "尽量 (________)",
        targetHanzi = "尽量",
        targetPinyin = "jǐnliàng",
        correctAnswer = "jinliang",
        keyboardKeys = listOf("j", "i", "n", "l", "a", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "尽量"
    ),

    Exercise(
        id = "u152_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pada awalnya",
        sentenceWithBlank = "最初 (________)",
        targetHanzi = "最初",
        targetPinyin = "zuìchū",
        correctAnswer = "zuichu",
        keyboardKeys = listOf("z", "u", "i", "c", "h", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "最初"
    ),

    Exercise(
        id = "u152_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "据 说明天 会 下 大雪。",
        targetPinyin = "Jù shuōmíngtiān huì xià dàxuě.",
        targetTranslation = "Katanya besok akan turun salju lebat.",
        correctAnswer = "Katanya besok akan turun salju lebat.",
        audioToSpeak = "据说明天会下大雪。",
        options = listOf(
            "Katanya besok akan turun salju lebat.",
            "Kita harus mengubah kondisi saat ini.",
            "Suasana langsung di konser luar biasa.",
            "Saya mencari bahan di internet."
        )
    ),

    Exercise(
        id = "u152_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 大家 尽量 保持 联系。",
        targetPinyin = "Qǐng dàjiā jǐnliàng bǎochí liánxì.",
        targetTranslation = "Tolong semuanya sebisa mungkin tetap berhubungan.",
        correctAnswer = "Tolong semuanya sebisa mungkin tetap berhubungan.",
        illustrationRes = 0,
        audioToSpeak = "请大家尽量保持联系。",
        options = listOf(
            "Tolong semuanya sebisa mungkin tetap berhubungan.",
            "Pada awalnya saya juga tidak mengerti.",
            "Katanya besok akan turun salju lebat.",
            "Pekerjaan ini mementingkan latar pendidikan."
        )
    ),

    Exercise(
        id = "u152_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Katanya besok akan turun salju lebat.",
        targetHanzi = "据 说明天 会 下 大雪。",
        targetPinyin = "Jù shuōmíngtiān huì xià dàxuě.",
        wordChips = listOf("说明天:shuōmíngtiān", "下:xià", "大雪。:dàxuě.", "据:Jù", "会:huì"),
        correctAnswer = "据,说明天,会,下,大雪。",
        illustrationRes = 0,
        audioToSpeak = "据说明天会下大雪。"
    ),

    Exercise(
        id = "u152_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong semuanya sebisa mungkin tetap berhubungan.",
        targetHanzi = "请 大家 尽量 保持 联系。",
        targetPinyin = "Qǐng dàjiā jǐnliàng bǎochí liánxì.",
        wordChips = listOf("大家:dàjiā", "保持:bǎochí", "请:Qǐng", "尽量:jǐnliàng", "联系。:liánxì."),
        correctAnswer = "请,大家,尽量,保持,联系。",
        audioToSpeak = "请大家尽量保持联系。"
    )
)
