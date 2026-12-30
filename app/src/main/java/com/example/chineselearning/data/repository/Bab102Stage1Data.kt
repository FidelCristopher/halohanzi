package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage1Part1Exercises = listOf(
    Exercise(
        id = "u102_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我跑了三公里。",
        targetPinyin = "Wǒ pǎo le sān gōnglǐ.",
        targetTranslation = "Aku berlari tiga kilometer.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "三:sān", "公里。:gōnglǐ.", "跑:pǎo", "我:Wǒ"),
        correctAnswer = "我,跑,了,三,公里。",
        audioToSpeak = "我跑了三公里。"
    ),
    Exercise(
        id = "u102_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这袋米五千克。",
        targetPinyin = "Zhè dài mǐ wǔ qiānkè.",
        targetTranslation = "Sekarung beras ini lima kilogram.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("袋:dài", "米:mǐ", "五:wǔ", "这:Zhè", "千克。:qiānkè."),
        correctAnswer = "这,袋,米,五,千克。",
        audioToSpeak = "这袋米五千克。"
    ),
    Exercise(
        id = "u102_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我跑了三公里。",
        targetPinyin = "Wǒ pǎo le sān gōnglǐ.",
        targetTranslation = "Aku berlari tiga kilometer.",
        sentenceWithBlank = "____ 跑 了 三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "公里。:gōnglǐ.", "了:le", "三:sān"),
        correctAnswer = "我,公里。",
        audioToSpeak = "我跑了三公里。"
    ),
    Exercise(
        id = "u102_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这袋米五千克。",
        targetPinyin = "Zhè dài mǐ wǔ qiānkè.",
        targetTranslation = "Sekarung beras ini lima kilogram.",
        sentenceWithBlank = "____ 袋 米 五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "千克。:qiānkè.", "袋:dài", "米:mǐ"),
        correctAnswer = "这,千克。",
        audioToSpeak = "这袋米五千克。"
    ),
    Exercise(
        id = "u102_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "克",
        targetPinyin = "kè",
        targetTranslation = "Gram",
        correctAnswer = "Gram",
        audioToSpeak = "克",
        pictureOptions = listOf(
            PictureOption("u102_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u102_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u102_s1_p1_opt1_1", "Gram", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u102_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u102_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千克",
        targetPinyin = "qiānkè",
        targetTranslation = "Kilogram",
        correctAnswer = "Kilogram",
        audioToSpeak = "千克",
        pictureOptions = listOf(
            PictureOption("u102_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u102_s1_p1_opt2_1", "Kilogram", "", R.drawable.art_edu_notebook, true),
            PictureOption("u102_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u102_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u102_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公里",
        targetPinyin = "gōnglǐ",
        targetTranslation = "Kilometer",
        correctAnswer = "Kilometer",
        audioToSpeak = "公里",
        pictureOptions = listOf(
            PictureOption("u102_s1_p1_q3_pc1_opt2", "Kilometer", "", R.drawable.art_rel_care, true),
            PictureOption("u102_s1_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u102_s1_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u102_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u102_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s1_p1_m3_1", "克", "kè", "Gram"),
            MatchPairItem("u102_s1_p1_m3_2", "千克", "qiānkè", "Kilogram"),
            MatchPairItem("u102_s1_p1_m3_3", "公里", "gōnglǐ", "Kilometer")
        )
    ),

    Exercise(
        id = "u102_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gram",
        sentenceWithBlank = "克 (________)",
        targetHanzi = "克",
        targetPinyin = "kè",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "克"
    ),

    Exercise(
        id = "u102_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kilogram",
        sentenceWithBlank = "千克 (________)",
        targetHanzi = "千克",
        targetPinyin = "qiānkè",
        correctAnswer = "qianke",
        keyboardKeys = listOf("q", "i", "a", "n", "k", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "千克"
    ),

    Exercise(
        id = "u102_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 跑 了 三 公里。",
        targetPinyin = "Wǒ pǎo le sān gōnglǐ.",
        targetTranslation = "Aku berlari tiga kilometer.",
        correctAnswer = "Aku berlari tiga kilometer.",
        audioToSpeak = "我跑了三公里。",
        options = listOf(
            "Aku berlari tiga kilometer.",
            "Film ini sangat bagus ditonton.",
            "Lagu ini sangat enak didengar.",
            "Aku menulis sebuah karangan pendek."
        )
    ),

    Exercise(
        id = "u102_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 袋 米 五 千克。",
        targetPinyin = "Zhè dài mǐ wǔ qiānkè.",
        targetTranslation = "Sekarung beras ini lima kilogram.",
        correctAnswer = "Sekarung beras ini lima kilogram.",
        illustrationRes = 0,
        audioToSpeak = "这袋米五千克。",
        options = listOf(
            "Sekarung beras ini lima kilogram.",
            "Aku menulis sebuah karangan pendek.",
            "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
            "Besok ada satu pertandingan."
        )
    ),

    Exercise(
        id = "u102_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku berlari tiga kilometer.",
        targetHanzi = "我 跑 了 三 公里。",
        targetPinyin = "Wǒ pǎo le sān gōnglǐ.",
        wordChips = listOf("了:le", "三:sān", "公里。:gōnglǐ.", "跑:pǎo", "我:Wǒ"),
        correctAnswer = "我,跑,了,三,公里。",
        illustrationRes = 0,
        audioToSpeak = "我跑了三公里。"
    ),

    Exercise(
        id = "u102_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarung beras ini lima kilogram.",
        targetHanzi = "这 袋 米 五 千克。",
        targetPinyin = "Zhè dài mǐ wǔ qiānkè.",
        wordChips = listOf("袋:dài", "米:mǐ", "五:wǔ", "这:Zhè", "千克。:qiānkè."),
        correctAnswer = "这,袋,米,五,千克。",
        audioToSpeak = "这袋米五千克。"
    )
)

val bab102Stage1Part2Exercises = listOf(
    Exercise(
        id = "u102_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千克",
        targetPinyin = "qiānkè",
        targetTranslation = "Kilogram",
        correctAnswer = "Kilogram",
        audioToSpeak = "千克",
        pictureOptions = listOf(
            PictureOption("u102_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u102_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u102_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u102_s1_p2_opt1_1", "Kilogram", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u102_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公里",
        targetPinyin = "gōnglǐ",
        targetTranslation = "Kilometer",
        correctAnswer = "Kilometer",
        audioToSpeak = "公里",
        pictureOptions = listOf(
            PictureOption("u102_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u102_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u102_s1_p2_opt2_1", "Kilometer", "", R.drawable.art_rel_care, true),
            PictureOption("u102_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u102_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "克",
        targetPinyin = "kè",
        targetTranslation = "Gram",
        correctAnswer = "Gram",
        audioToSpeak = "克",
        pictureOptions = listOf(
            PictureOption("u102_s1_p2_q3_pc1_opt4", "Gram", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u102_s1_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u102_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u102_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u102_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s1_p2_m3_1", "克", "kè", "Gram"),
            MatchPairItem("u102_s1_p2_m3_2", "千克", "qiānkè", "Kilogram"),
            MatchPairItem("u102_s1_p2_m3_3", "公里", "gōnglǐ", "Kilometer")
        )
    ),

    Exercise(
        id = "u102_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kilogram",
        sentenceWithBlank = "千克 (________)",
        targetHanzi = "千克",
        targetPinyin = "qiānkè",
        correctAnswer = "qianke",
        keyboardKeys = listOf("q", "i", "a", "n", "k", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "千克"
    ),

    Exercise(
        id = "u102_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kilometer",
        sentenceWithBlank = "公里 (________)",
        targetHanzi = "公里",
        targetPinyin = "gōnglǐ",
        correctAnswer = "gongli",
        keyboardKeys = listOf("g", "o", "n", "l", "i", "a", "e", "u", "h", "s", "t", "m"),
        audioToSpeak = "公里"
    ),

    Exercise(
        id = "u102_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 买 两百 克 绿 茶。",
        targetPinyin = "Qǐng mǎi liǎngbǎi kè lǜ chá.",
        targetTranslation = "Tolong beli dua ratus gram teh hijau.",
        correctAnswer = "Tolong beli dua ratus gram teh hijau.",
        audioToSpeak = "请买两百克绿茶。",
        options = listOf(
            "Tolong beli dua ratus gram teh hijau.",
            "Lagu ini sangat enak didengar.",
            "Aku menulis sebuah karangan pendek.",
            "Kakak perempuan bisa menyanyikan dua lagu Mandarin."
        )
    ),

    Exercise(
        id = "u102_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "从 家 到 公司 十 公里。",
        targetPinyin = "Cóng jiā dào gōngsī shí gōnglǐ.",
        targetTranslation = "Dari rumah ke kantor sepuluh kilometer.",
        correctAnswer = "Dari rumah ke kantor sepuluh kilometer.",
        illustrationRes = 0,
        audioToSpeak = "从家到公司十公里。",
        options = listOf(
            "Dari rumah ke kantor sepuluh kilometer.",
            "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
            "Besok ada satu pertandingan.",
            "Aku pergi ke bank sekali."
        )
    ),

    Exercise(
        id = "u102_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong beli dua ratus gram teh hijau.",
        targetHanzi = "请 买 两百 克 绿 茶。",
        targetPinyin = "Qǐng mǎi liǎngbǎi kè lǜ chá.",
        wordChips = listOf("茶。:chá.", "绿:lǜ", "买:mǎi", "克:kè", "两百:liǎngbǎi", "请:Qǐng"),
        correctAnswer = "请,买,两百,克,绿,茶。",
        illustrationRes = 0,
        audioToSpeak = "请买两百克绿茶。"
    ),

    Exercise(
        id = "u102_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari rumah ke kantor sepuluh kilometer.",
        targetHanzi = "从 家 到 公司 十 公里。",
        targetPinyin = "Cóng jiā dào gōngsī shí gōnglǐ.",
        wordChips = listOf("公里。:gōnglǐ.", "十:shí", "从:Cóng", "家:jiā", "公司:gōngsī", "到:dào"),
        correctAnswer = "从,家,到,公司,十,公里。",
        audioToSpeak = "从家到公司十公里。"
    )
)
