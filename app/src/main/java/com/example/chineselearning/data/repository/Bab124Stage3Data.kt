package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab124Stage3Part1Exercises = listOf(
    Exercise(
        id = "u124_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书赠给你。",
        targetPinyin = "Zhèběn shū zèng gěi nǐ.",
        targetTranslation = "Buku ini saya hadiahkan untukmu.",
        dialogueSpeakerText = "商店赠送精美礼品。",
        dialogueSpeakerPinyin = "Shāngdiàn zèngsòng jīngměi lǐpǐn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这本:Zhèběn", "你。:nǐ.", "书:shū", "给:gěi", "赠:zèng"),
        correctAnswer = "这本,书,赠,给,你。",
        audioToSpeak = "这本书赠给你。"
    ),
    Exercise(
        id = "u124_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "商店赠送精美礼品。",
        targetPinyin = "Shāngdiàn zèngsòng jīngměi lǐpǐn.",
        targetTranslation = "Toko memberikan hadiah yang cantik.",
        dialogueSpeakerText = "这本书赠给你。",
        dialogueSpeakerPinyin = "Zhèběn shū zèng gěi nǐ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("商店:Shāngdiàn", "礼品。:lǐpǐn.", "精美:jīngměi", "赠送:zèngsòng"),
        correctAnswer = "商店,赠送,精美,礼品。",
        audioToSpeak = "商店赠送精美礼品。"
    ),
    Exercise(
        id = "u124_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书赠给你。",
        targetPinyin = "Zhèběn shū zèng gěi nǐ.",
        targetTranslation = "Buku ini saya hadiahkan untukmu.",
        sentenceWithBlank = "____ 书 赠 给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "你。:nǐ.", "书:shū", "给:gěi"),
        correctAnswer = "这本,你。",
        audioToSpeak = "这本书赠给你。"
    ),
    Exercise(
        id = "u124_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "商店赠送精美礼品。",
        targetPinyin = "Shāngdiàn zèngsòng jīngměi lǐpǐn.",
        targetTranslation = "Toko memberikan hadiah yang cantik.",
        sentenceWithBlank = "____ 赠送 精美 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("商店:Shāngdiàn", "礼品。:lǐpǐn.", "精美:jīngměi", "赠送:zèngsòng"),
        correctAnswer = "商店,礼品。",
        audioToSpeak = "商店赠送精美礼品。"
    ),
    Exercise(
        id = "u124_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赠",
        targetPinyin = "zèng",
        targetTranslation = "Menghadiahkan",
        correctAnswer = "Menghadiahkan",
        audioToSpeak = "赠",
        pictureOptions = listOf(
            PictureOption("u124_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u124_s3_p1_opt1_1", "Menghadiahkan", "", R.drawable.art_etq_gift, true),
            PictureOption("u124_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u124_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u124_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赠送",
        targetPinyin = "zèngsòng",
        targetTranslation = "Memberikan sebagai hadiah",
        correctAnswer = "Memberikan sebagai hadiah",
        audioToSpeak = "赠送",
        pictureOptions = listOf(
            PictureOption("u124_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u124_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u124_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u124_s3_p1_opt2_1", "Memberikan sebagai hadiah", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u124_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s3_p1_m3_1", "赠", "zèng", "Menghadiahkan"),
            MatchPairItem("u124_s3_p1_m3_2", "赠送", "zèngsòng", "Memberikan sebagai hadiah")
        )
    ),

    Exercise(
        id = "u124_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghadiahkan",
        sentenceWithBlank = "赠 (________)",
        targetHanzi = "赠",
        targetPinyin = "zèng",
        correctAnswer = "zeng",
        keyboardKeys = listOf("z", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "赠"
    ),

    Exercise(
        id = "u124_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberikan sebagai hadiah",
        sentenceWithBlank = "赠送 (________)",
        targetHanzi = "赠送",
        targetPinyin = "zèngsòng",
        correctAnswer = "zengsong",
        keyboardKeys = listOf("z", "e", "n", "g", "s", "o", "a", "i", "u", "h", "t", "l"),
        audioToSpeak = "赠送"
    ),

    Exercise(
        id = "u124_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 书 赠 给 你。",
        targetPinyin = "Zhèběn shū zèng gěi nǐ.",
        targetTranslation = "Buku ini saya hadiahkan untukmu.",
        correctAnswer = "Buku ini saya hadiahkan untukmu.",
        audioToSpeak = "这本书赠给你。",
        options = listOf(
            "Buku ini saya hadiahkan untukmu.",
            "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
            "Toko memberikan hadiah yang cantik.",
            "Teman menghadiahkan sebuah lukisan kepada saya."
        )
    ),

    Exercise(
        id = "u124_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "商店 赠送 精美 礼品。",
        targetPinyin = "Shāngdiàn zèngsòng jīngměi lǐpǐn.",
        targetTranslation = "Toko memberikan hadiah yang cantik.",
        correctAnswer = "Toko memberikan hadiah yang cantik.",
        illustrationRes = 0,
        audioToSpeak = "商店赠送精美礼品。",
        options = listOf(
            "Toko memberikan hadiah yang cantik.",
            "Saat ini kehidupan semakin baik.",
            "Saya selalu mengingat perkataanmu.",
            "Kakek sering menceritakan kisah masa lalu kepada kami."
        )
    ),

    Exercise(
        id = "u124_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ini saya hadiahkan untukmu.",
        targetHanzi = "这本 书 赠 给 你。",
        targetPinyin = "Zhèběn shū zèng gěi nǐ.",
        wordChips = listOf("这本:Zhèběn", "你。:nǐ.", "书:shū", "给:gěi", "赠:zèng"),
        correctAnswer = "这本,书,赠,给,你。",
        illustrationRes = 0,
        audioToSpeak = "这本书赠给你。"
    ),

    Exercise(
        id = "u124_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko memberikan hadiah yang cantik.",
        targetHanzi = "商店 赠送 精美 礼品。",
        targetPinyin = "Shāngdiàn zèngsòng jīngměi lǐpǐn.",
        wordChips = listOf("商店:Shāngdiàn", "礼品。:lǐpǐn.", "精美:jīngměi", "赠送:zèngsòng"),
        correctAnswer = "商店,赠送,精美,礼品。",
        audioToSpeak = "商店赠送精美礼品。"
    )
)

val bab124Stage3Part2Exercises = listOf(
    Exercise(
        id = "u124_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赠送",
        targetPinyin = "zèngsòng",
        targetTranslation = "Memberikan sebagai hadiah",
        correctAnswer = "Memberikan sebagai hadiah",
        audioToSpeak = "赠送",
        pictureOptions = listOf(
            PictureOption("u124_s3_p2_opt1_1", "Memberikan sebagai hadiah", "", R.drawable.art_etq_gift, true),
            PictureOption("u124_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u124_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u124_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u124_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赠",
        targetPinyin = "zèng",
        targetTranslation = "Menghadiahkan",
        correctAnswer = "Menghadiahkan",
        audioToSpeak = "赠",
        pictureOptions = listOf(
            PictureOption("u124_s3_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u124_s3_p2_q2_pc1_opt1", "Menghadiahkan", "", R.drawable.art_etq_gift, true),
            PictureOption("u124_s3_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u124_s3_p2_q2_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u124_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s3_p2_m2_1", "赠", "zèng", "Menghadiahkan"),
            MatchPairItem("u124_s3_p2_m2_2", "赠送", "zèngsòng", "Memberikan sebagai hadiah")
        )
    ),

    Exercise(
        id = "u124_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberikan sebagai hadiah",
        sentenceWithBlank = "赠送 (________)",
        targetHanzi = "赠送",
        targetPinyin = "zèngsòng",
        correctAnswer = "zengsong",
        keyboardKeys = listOf("z", "e", "n", "g", "s", "o", "a", "i", "u", "h", "t", "l"),
        audioToSpeak = "赠送"
    ),

    Exercise(
        id = "u124_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 赠送 给 我一 幅 画。",
        targetPinyin = "Péngyou zèngsòng gěi wǒyì fú huà.",
        targetTranslation = "Teman menghadiahkan sebuah lukisan kepada saya.",
        correctAnswer = "Teman menghadiahkan sebuah lukisan kepada saya.",
        audioToSpeak = "朋友赠送给我一幅画。",
        options = listOf(
            "Teman menghadiahkan sebuah lukisan kepada saya.",
            "Buku ini saya hadiahkan untukmu.",
            "Toko memberikan hadiah yang cantik.",
            "Hari ini beli kopi gratis hadiah kue kecil."
        )
    ),

    Exercise(
        id = "u124_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 买 咖啡 免费 赠送 小蛋糕。",
        targetPinyin = "Jīntiān mǎi kāfēi miǎnfèi zèngsòng xiǎodàngāo.",
        targetTranslation = "Hari ini beli kopi gratis hadiah kue kecil.",
        correctAnswer = "Hari ini beli kopi gratis hadiah kue kecil.",
        illustrationRes = 0,
        audioToSpeak = "今天买咖啡免费赠送小蛋糕。",
        options = listOf(
            "Hari ini beli kopi gratis hadiah kue kecil.",
            "Saya selalu mengingat perkataanmu.",
            "Kakek sering menceritakan kisah masa lalu kepada kami.",
            "Ini adalah momen paling bahagia dalam hidup saya."
        )
    ),

    Exercise(
        id = "u124_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman menghadiahkan sebuah lukisan kepada saya.",
        targetHanzi = "朋友 赠送 给 我一 幅 画。",
        targetPinyin = "Péngyou zèngsòng gěi wǒyì fú huà.",
        wordChips = listOf("幅:fú", "赠送:zèngsòng", "我一:wǒyì", "朋友:Péngyou", "给:gěi", "画。:huà."),
        correctAnswer = "朋友,赠送,给,我一,幅,画。",
        illustrationRes = 0,
        audioToSpeak = "朋友赠送给我一幅画。"
    ),

    Exercise(
        id = "u124_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini beli kopi gratis hadiah kue kecil.",
        targetHanzi = "今天 买 咖啡 免费 赠送 小蛋糕。",
        targetPinyin = "Jīntiān mǎi kāfēi miǎnfèi zèngsòng xiǎodàngāo.",
        wordChips = listOf("买:mǎi", "赠送:zèngsòng", "小蛋糕。:xiǎodàngāo.", "咖啡:kāfēi", "今天:Jīntiān", "免费:miǎnfèi"),
        correctAnswer = "今天,买,咖啡,免费,赠送,小蛋糕。",
        audioToSpeak = "今天买咖啡免费赠送小蛋糕。"
    )
)
