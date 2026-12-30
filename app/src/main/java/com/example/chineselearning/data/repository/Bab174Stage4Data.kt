package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage4Part1Exercises = listOf(
    Exercise(
        id = "u174_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶正在喝中药。",
        targetPinyin = "Nǎinai zhèngzài hē zhōngyào.",
        targetTranslation = "Nenek sedang minum obat tradisional Tiongkok.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("奶奶:Nǎinai", "喝:hē", "中药。:zhōngyào.", "正在:zhèngzài"),
        correctAnswer = "奶奶,正在,喝,中药。",
        audioToSpeak = "奶奶正在喝中药。"
    ),
    Exercise(
        id = "u174_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷是老中医。",
        targetPinyin = "Yéye shì lǎo zhōngyī.",
        targetTranslation = "Kakek adalah dokter pengobatan tradisional Tiongkok.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("爷爷:Yéye", "老:lǎo", "是:shì", "中医。:zhōngyī."),
        correctAnswer = "爷爷,是,老,中医。",
        audioToSpeak = "爷爷是老中医。"
    ),
    Exercise(
        id = "u174_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶正在喝中药。",
        targetPinyin = "Nǎinai zhèngzài hē zhōngyào.",
        targetTranslation = "Nenek sedang minum obat tradisional Tiongkok.",
        sentenceWithBlank = "____ 正在 喝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "中药。:zhōngyào.", "喝:hē", "正在:zhèngzài"),
        correctAnswer = "奶奶,中药。",
        audioToSpeak = "奶奶正在喝中药。"
    ),
    Exercise(
        id = "u174_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷是老中医。",
        targetPinyin = "Yéye shì lǎo zhōngyī.",
        targetTranslation = "Kakek adalah dokter pengobatan tradisional Tiongkok.",
        sentenceWithBlank = "____ 是 老 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "中医。:zhōngyī.", "老:lǎo", "是:shì"),
        correctAnswer = "爷爷,中医。",
        audioToSpeak = "爷爷是老中医。"
    ),
    Exercise(
        id = "u174_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中医",
        targetPinyin = "zhōngyī",
        targetTranslation = "Pengobatan",
        correctAnswer = "Pengobatan",
        audioToSpeak = "中医",
        pictureOptions = listOf(
            PictureOption("u174_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u174_s4_p1_opt1_1", "Pengobatan", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u174_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u174_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u174_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中药",
        targetPinyin = "zhōngyào",
        targetTranslation = "Obat tradisional Tiongkok",
        correctAnswer = "Obat tradisional Tiongkok",
        audioToSpeak = "中药",
        pictureOptions = listOf(
            PictureOption("u174_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u174_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s4_p1_opt2_1", "Obat tradisional Tiongkok", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u174_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u174_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s4_p1_m3_1", "中医", "zhōngyī", "Pengobatan"),
            MatchPairItem("u174_s4_p1_m3_2", "中药", "zhōngyào", "Obat tradisional Tiongkok")
        )
    ),

    Exercise(
        id = "u174_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengobatan",
        sentenceWithBlank = "中医 (________)",
        targetHanzi = "中医",
        targetPinyin = "zhōngyī",
        correctAnswer = "zhongyi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中医"
    ),

    Exercise(
        id = "u174_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Obat tradisional Tiongkok",
        sentenceWithBlank = "中药 (________)",
        targetHanzi = "中药",
        targetPinyin = "zhōngyào",
        correctAnswer = "zhongyao",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "中药"
    ),

    Exercise(
        id = "u174_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 正在 喝 中药。",
        targetPinyin = "Nǎinai zhèngzài hē zhōngyào.",
        targetTranslation = "Nenek sedang minum obat tradisional Tiongkok.",
        correctAnswer = "Nenek sedang minum obat tradisional Tiongkok.",
        audioToSpeak = "奶奶正在喝中药。",
        options = listOf(
            "Nenek sedang minum obat tradisional Tiongkok.",
            "Saya suka pakaian suku Han.",
            "Bangsa Tionghoa memiliki sejarah yang sangat panjang.",
            "Di sini ada banyak teman dari berbagai suku."
        )
    ),

    Exercise(
        id = "u174_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 是 老 中医。",
        targetPinyin = "Yéye shì lǎo zhōngyī.",
        targetTranslation = "Kakek adalah dokter pengobatan tradisional Tiongkok.",
        correctAnswer = "Kakek adalah dokter pengobatan tradisional Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "爷爷是老中医。",
        options = listOf(
            "Kakek adalah dokter pengobatan tradisional Tiongkok.",
            "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM.",
            "Di sini ada banyak produk khas daerah.",
            "Silakan bayar menggunakan Renminbi."
        )
    ),

    Exercise(
        id = "u174_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek sedang minum obat tradisional Tiongkok.",
        targetHanzi = "奶奶 正在 喝 中药。",
        targetPinyin = "Nǎinai zhèngzài hē zhōngyào.",
        wordChips = listOf("奶奶:Nǎinai", "喝:hē", "中药。:zhōngyào.", "正在:zhèngzài"),
        correctAnswer = "奶奶,正在,喝,中药。",
        illustrationRes = 0,
        audioToSpeak = "奶奶正在喝中药。"
    ),

    Exercise(
        id = "u174_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek adalah dokter pengobatan tradisional Tiongkok.",
        targetHanzi = "爷爷 是 老 中医。",
        targetPinyin = "Yéye shì lǎo zhōngyī.",
        wordChips = listOf("爷爷:Yéye", "老:lǎo", "是:shì", "中医。:zhōngyī."),
        correctAnswer = "爷爷,是,老,中医。",
        audioToSpeak = "爷爷是老中医。"
    )
)

val bab174Stage4Part2Exercises = listOf(
    Exercise(
        id = "u174_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中药",
        targetPinyin = "zhōngyào",
        targetTranslation = "Obat tradisional Tiongkok",
        correctAnswer = "Obat tradisional Tiongkok",
        audioToSpeak = "中药",
        pictureOptions = listOf(
            PictureOption("u174_s4_p2_opt1_1", "Obat tradisional Tiongkok", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u174_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u174_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中医",
        targetPinyin = "zhōngyī",
        targetTranslation = "Pengobatan",
        correctAnswer = "Pengobatan",
        audioToSpeak = "中医",
        pictureOptions = listOf(
            PictureOption("u174_s4_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u174_s4_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u174_s4_p2_q2_pc1_opt3", "Pengobatan", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u174_s4_p2_q2_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u174_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s4_p2_m2_1", "中医", "zhōngyī", "Pengobatan"),
            MatchPairItem("u174_s4_p2_m2_2", "中药", "zhōngyào", "Obat tradisional Tiongkok")
        )
    ),

    Exercise(
        id = "u174_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Obat tradisional Tiongkok",
        sentenceWithBlank = "中药 (________)",
        targetHanzi = "中药",
        targetPinyin = "zhōngyào",
        correctAnswer = "zhongyao",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "中药"
    ),

    Exercise(
        id = "u174_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 中药 虽然 苦 但是 有效。",
        targetPinyin = "Zhèzhǒng zhōngyào suīrán kǔ dànshì yǒuxiào.",
        targetTranslation = "Obat tradisional ini walaupun pahit tetapi manjur.",
        correctAnswer = "Obat tradisional ini walaupun pahit tetapi manjur.",
        audioToSpeak = "这种中药虽然苦但是有效。",
        options = listOf(
            "Obat tradisional ini walaupun pahit tetapi manjur.",
            "Bangsa Tionghoa memiliki sejarah yang sangat panjang.",
            "Di sini ada banyak teman dari berbagai suku.",
            "Nenek sedang minum obat tradisional Tiongkok."
        )
    ),

    Exercise(
        id = "u174_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 昨天 去 看了 一位 中医。",
        targetPinyin = "Wǒ zuótiān qù kànle yíwèi zhōngyī.",
        targetTranslation = "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM.",
        correctAnswer = "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM.",
        illustrationRes = 0,
        audioToSpeak = "我昨天去看了一位中医。",
        options = listOf(
            "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM.",
            "Di sini ada banyak produk khas daerah.",
            "Silakan bayar menggunakan Renminbi.",
            "Sekolah kami memakai seragam sekolah yang seragam."
        )
    ),

    Exercise(
        id = "u174_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Obat tradisional ini walaupun pahit tetapi manjur.",
        targetHanzi = "这种 中药 虽然 苦 但是 有效。",
        targetPinyin = "Zhèzhǒng zhōngyào suīrán kǔ dànshì yǒuxiào.",
        wordChips = listOf("但是:dànshì", "虽然:suīrán", "苦:kǔ", "中药:zhōngyào", "有效。:yǒuxiào.", "这种:Zhèzhǒng"),
        correctAnswer = "这种,中药,虽然,苦,但是,有效。",
        illustrationRes = 0,
        audioToSpeak = "这种中药虽然苦但是有效。"
    ),

    Exercise(
        id = "u174_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM.",
        targetHanzi = "我 昨天 去 看了 一位 中医。",
        targetPinyin = "Wǒ zuótiān qù kànle yíwèi zhōngyī.",
        wordChips = listOf("看了:kànle", "去:qù", "我:Wǒ", "昨天:zuótiān", "一位:yíwèi", "中医。:zhōngyī."),
        correctAnswer = "我,昨天,去,看了,一位,中医。",
        audioToSpeak = "我昨天去看了一位中医。"
    )
)
