package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab124Stage6Part1Exercises = listOf(
    Exercise(
        id = "u124_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条河水很浅。",
        targetPinyin = "Zhètiáo hé shuǐ hěn qiǎn.",
        targetTranslation = "Air sungai ini sangat dangkal.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这条:Zhètiáo", "河:hé", "浅。:qiǎn.", "很:hěn", "水:shuǐ"),
        correctAnswer = "这条,河,水,很,浅。",
        audioToSpeak = "这条河水很浅。"
    ),
    Exercise(
        id = "u124_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请注意每个细节。",
        targetPinyin = "Qǐng zhùyì měigè xìjié.",
        targetTranslation = "Harap perhatikan setiap detail.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "细节。:xìjié.", "注意:zhùyì", "每个:měigè"),
        correctAnswer = "请,注意,每个,细节。",
        audioToSpeak = "请注意每个细节。"
    ),
    Exercise(
        id = "u124_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条河水很浅。",
        targetPinyin = "Zhètiáo hé shuǐ hěn qiǎn.",
        targetTranslation = "Air sungai ini sangat dangkal.",
        sentenceWithBlank = "____ 河 水 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "浅。:qiǎn.", "河:hé", "很:hěn"),
        correctAnswer = "这条,浅。",
        audioToSpeak = "这条河水很浅。"
    ),
    Exercise(
        id = "u124_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请注意每个细节。",
        targetPinyin = "Qǐng zhùyì měigè xìjié.",
        targetTranslation = "Harap perhatikan setiap detail.",
        sentenceWithBlank = "____ 注意 每个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "细节。:xìjié.", "注意:zhùyì", "每个:měigè"),
        correctAnswer = "请,细节。",
        audioToSpeak = "请注意每个细节。"
    ),
    Exercise(
        id = "u124_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深刻",
        targetPinyin = "shēnkè",
        targetTranslation = "Mendalam",
        correctAnswer = "Mendalam",
        audioToSpeak = "深刻",
        pictureOptions = listOf(
            PictureOption("u124_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u124_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u124_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u124_s6_p1_opt1_1", "Mendalam", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u124_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浅",
        targetPinyin = "qiǎn",
        targetTranslation = "Dangkal / tipis",
        correctAnswer = "Dangkal / tipis",
        audioToSpeak = "浅",
        pictureOptions = listOf(
            PictureOption("u124_s6_p1_opt2_1", "Dangkal / tipis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u124_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u124_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u124_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u124_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细节",
        targetPinyin = "xìjié",
        targetTranslation = "Detail / rincian",
        correctAnswer = "Detail / rincian",
        audioToSpeak = "细节",
        pictureOptions = listOf(
            PictureOption("u124_s6_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u124_s6_p1_q3_pc1_opt1", "Detail / rincian", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u124_s6_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u124_s6_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u124_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s6_p1_m3_1", "深刻", "shēnkè", "Mendalam"),
            MatchPairItem("u124_s6_p1_m3_2", "浅", "qiǎn", "Dangkal / tipis"),
            MatchPairItem("u124_s6_p1_m3_3", "细节", "xìjié", "Detail / rincian")
        )
    ),

    Exercise(
        id = "u124_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendalam",
        sentenceWithBlank = "深刻 (________)",
        targetHanzi = "深刻",
        targetPinyin = "shēnkè",
        correctAnswer = "shenke",
        keyboardKeys = listOf("s", "h", "e", "n", "k", "a", "i", "o", "u", "g", "t", "l"),
        audioToSpeak = "深刻"
    ),

    Exercise(
        id = "u124_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dangkal / tipis",
        sentenceWithBlank = "浅 (________)",
        targetHanzi = "浅",
        targetPinyin = "qiǎn",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "浅"
    ),

    Exercise(
        id = "u124_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 河 水 很 浅。",
        targetPinyin = "Zhètiáo hé shuǐ hěn qiǎn.",
        targetTranslation = "Air sungai ini sangat dangkal.",
        correctAnswer = "Air sungai ini sangat dangkal.",
        audioToSpeak = "这条河水很浅。",
        options = listOf(
            "Air sungai ini sangat dangkal.",
            "Saya selalu mengingat perkataanmu.",
            "Kakek sering menceritakan kisah masa lalu kepada kami.",
            "Ini adalah momen paling bahagia dalam hidup saya."
        )
    ),

    Exercise(
        id = "u124_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 注意 每个 细节。",
        targetPinyin = "Qǐng zhùyì měigè xìjié.",
        targetTranslation = "Harap perhatikan setiap detail.",
        correctAnswer = "Harap perhatikan setiap detail.",
        illustrationRes = 0,
        audioToSpeak = "请注意每个细节。",
        options = listOf(
            "Harap perhatikan setiap detail.",
            "Air sungai ini sangat dangkal.",
            "Film ini meninggalkan kesan yang mendalam bagi saya.",
            "Saya suka memakai baju berwarna agak cerah."
        )
    ),

    Exercise(
        id = "u124_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air sungai ini sangat dangkal.",
        targetHanzi = "这条 河 水 很 浅。",
        targetPinyin = "Zhètiáo hé shuǐ hěn qiǎn.",
        wordChips = listOf("这条:Zhètiáo", "河:hé", "浅。:qiǎn.", "很:hěn", "水:shuǐ"),
        correctAnswer = "这条,河,水,很,浅。",
        illustrationRes = 0,
        audioToSpeak = "这条河水很浅。"
    ),

    Exercise(
        id = "u124_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap perhatikan setiap detail.",
        targetHanzi = "请 注意 每个 细节。",
        targetPinyin = "Qǐng zhùyì měigè xìjié.",
        wordChips = listOf("请:Qǐng", "细节。:xìjié.", "注意:zhùyì", "每个:měigè"),
        correctAnswer = "请,注意,每个,细节。",
        audioToSpeak = "请注意每个细节。"
    )
)

val bab124Stage6Part2Exercises = listOf(
    Exercise(
        id = "u124_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浅",
        targetPinyin = "qiǎn",
        targetTranslation = "Dangkal / tipis",
        correctAnswer = "Dangkal / tipis",
        audioToSpeak = "浅",
        pictureOptions = listOf(
            PictureOption("u124_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u124_s6_p2_opt1_1", "Dangkal / tipis", "", R.drawable.art_cal_today, true),
            PictureOption("u124_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u124_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u124_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细节",
        targetPinyin = "xìjié",
        targetTranslation = "Detail / rincian",
        correctAnswer = "Detail / rincian",
        audioToSpeak = "细节",
        pictureOptions = listOf(
            PictureOption("u124_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u124_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u124_s6_p2_opt2_1", "Detail / rincian", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u124_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u124_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深刻",
        targetPinyin = "shēnkè",
        targetTranslation = "Mendalam",
        correctAnswer = "Mendalam",
        audioToSpeak = "深刻",
        pictureOptions = listOf(
            PictureOption("u124_s6_p2_q3_pc1_opt1", "Mendalam", "", R.drawable.art_time_clock, true),
            PictureOption("u124_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u124_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u124_s6_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u124_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s6_p2_m3_1", "深刻", "shēnkè", "Mendalam"),
            MatchPairItem("u124_s6_p2_m3_2", "浅", "qiǎn", "Dangkal / tipis"),
            MatchPairItem("u124_s6_p2_m3_3", "细节", "xìjié", "Detail / rincian")
        )
    ),

    Exercise(
        id = "u124_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dangkal / tipis",
        sentenceWithBlank = "浅 (________)",
        targetHanzi = "浅",
        targetPinyin = "qiǎn",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "浅"
    ),

    Exercise(
        id = "u124_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Detail / rincian",
        sentenceWithBlank = "细节 (________)",
        targetHanzi = "细节",
        targetPinyin = "xìjié",
        correctAnswer = "xijie",
        keyboardKeys = listOf("x", "i", "j", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "细节"
    ),

    Exercise(
        id = "u124_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 电影 给 我留下 深刻 印象。",
        targetPinyin = "Zhèbù diànyǐng gěi wǒliúxià shēnkè yìnxiàng.",
        targetTranslation = "Film ini meninggalkan kesan yang mendalam bagi saya.",
        correctAnswer = "Film ini meninggalkan kesan yang mendalam bagi saya.",
        audioToSpeak = "这部电影给我留下深刻印象。",
        options = listOf(
            "Film ini meninggalkan kesan yang mendalam bagi saya.",
            "Kakek sering menceritakan kisah masa lalu kepada kami.",
            "Ini adalah momen paling bahagia dalam hidup saya.",
            "Di sini ada supermarket berskala besar."
        )
    ),

    Exercise(
        id = "u124_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我喜欢 穿 颜色 比较 浅的 衣服。",
        targetPinyin = "Wǒxǐhuan chuān yánsè bǐjiào qiǎnde yīfu.",
        targetTranslation = "Saya suka memakai baju berwarna agak cerah.",
        correctAnswer = "Saya suka memakai baju berwarna agak cerah.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢穿颜色比较浅的衣服。",
        options = listOf(
            "Saya suka memakai baju berwarna agak cerah.",
            "Harap perhatikan setiap detail.",
            "Film ini meninggalkan kesan yang mendalam bagi saya.",
            "Saya akan segera kembali."
        )
    ),

    Exercise(
        id = "u124_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini meninggalkan kesan yang mendalam bagi saya.",
        targetHanzi = "这部 电影 给 我留下 深刻 印象。",
        targetPinyin = "Zhèbù diànyǐng gěi wǒliúxià shēnkè yìnxiàng.",
        wordChips = listOf("给:gěi", "电影:diànyǐng", "我留下:wǒliúxià", "深刻:shēnkè", "这部:Zhèbù", "印象。:yìnxiàng."),
        correctAnswer = "这部,电影,给,我留下,深刻,印象。",
        illustrationRes = 0,
        audioToSpeak = "这部电影给我留下深刻印象。"
    ),

    Exercise(
        id = "u124_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka memakai baju berwarna agak cerah.",
        targetHanzi = "我喜欢 穿 颜色 比较 浅的 衣服。",
        targetPinyin = "Wǒxǐhuan chuān yánsè bǐjiào qiǎnde yīfu.",
        wordChips = listOf("颜色:yánsè", "浅的:qiǎnde", "衣服。:yīfu.", "穿:chuān", "比较:bǐjiào", "我喜欢:Wǒxǐhuan"),
        correctAnswer = "我喜欢,穿,颜色,比较,浅的,衣服。",
        audioToSpeak = "我喜欢穿颜色比较浅的衣服。"
    )
)
