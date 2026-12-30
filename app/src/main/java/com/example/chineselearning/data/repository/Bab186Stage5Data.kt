package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab186Stage5Part1Exercises = listOf(
    Exercise(
        id = "u186_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天和老朋友聊得真痛快",
        targetPinyin = "Jīntiān hé lǎopéngyou liáo de zhēn tòngkuài",
        targetTranslation = "Hari ini mengobrol dengan teman lama sungguh puas.",
        dialogueSpeakerText = "周末我们一起去看喜剧吧",
        dialogueSpeakerPinyin = "Zhōumò wǒmen yìqǐ qù kàn xǐjù ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("得:de", "今天:Jīntiān", "和:hé", "老朋友:lǎopéngyou", "痛快:tòngkuài", "真:zhēn", "聊:liáo"),
        correctAnswer = "今天,和,老朋友,聊,得,真,痛快",
        audioToSpeak = "今天和老朋友聊得真痛快"
    ),
    Exercise(
        id = "u186_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我们一起去看喜剧吧",
        targetPinyin = "Zhōumò wǒmen yìqǐ qù kàn xǐjù ba",
        targetTranslation = "Akhir pekan ayo kita nonton komedi bersama.",
        dialogueSpeakerText = "今天和老朋友聊得真痛快",
        dialogueSpeakerPinyin = "Jīntiān hé lǎopéngyou liáo de zhēn tòngkuài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看:kàn", "我们:wǒmen", "周末:Zhōumò", "吧:ba", "喜剧:xǐjù", "一起:yìqǐ", "去:qù"),
        correctAnswer = "周末,我们,一起,去,看,喜剧,吧",
        audioToSpeak = "周末我们一起去看喜剧吧"
    ),
    Exercise(
        id = "u186_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天和老朋友聊得真痛快",
        targetPinyin = "Jīntiān hé lǎopéngyou liáo de zhēn tòngkuài",
        targetTranslation = "Hari ini mengobrol dengan teman lama sungguh puas.",
        sentenceWithBlank = "____ 和 老朋友 聊 得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "痛快:tòngkuài", "得:de", "和:hé"),
        correctAnswer = "今天,痛快",
        audioToSpeak = "今天和老朋友聊得真痛快"
    ),
    Exercise(
        id = "u186_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我们一起去看喜剧吧",
        targetPinyin = "Zhōumò wǒmen yìqǐ qù kàn xǐjù ba",
        targetTranslation = "Akhir pekan ayo kita nonton komedi bersama.",
        sentenceWithBlank = "____ 我们 一起 去 看 喜剧 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "吧:ba", "看:kàn", "我们:wǒmen"),
        correctAnswer = "周末,吧",
        audioToSpeak = "周末我们一起去看喜剧吧"
    ),
    Exercise(
        id = "u186_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痛快",
        targetPinyin = "tòngkuài",
        targetTranslation = "puas / lega sekali",
        correctAnswer = "puas / lega sekali",
        audioToSpeak = "痛快",
        pictureOptions = listOf(
            PictureOption("u186_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u186_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u186_s5_p1_opt1_1", "puas / lega sekali", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u186_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u186_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜剧",
        targetPinyin = "xǐjù",
        targetTranslation = "komedi",
        correctAnswer = "komedi",
        audioToSpeak = "喜剧",
        pictureOptions = listOf(
            PictureOption("u186_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u186_s5_p1_opt2_1", "komedi", "", R.drawable.art_art_actor, true),
            PictureOption("u186_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u186_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u186_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜事",
        targetPinyin = "xǐshì",
        targetTranslation = "kabar bahagia",
        correctAnswer = "kabar bahagia",
        audioToSpeak = "喜事",
        pictureOptions = listOf(
            PictureOption("u186_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u186_s5_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u186_s5_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u186_s5_p1_q3_pc1_opt4", "kabar bahagia", "", R.drawable.art_trophy_celebration, true)
        )
    ),
    Exercise(
        id = "u186_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s5_p1_m3_1", "痛快", "tòngkuài", "puas / lega sekali"),
            MatchPairItem("u186_s5_p1_m3_2", "喜剧", "xǐjù", "komedi"),
            MatchPairItem("u186_s5_p1_m3_3", "喜事", "xǐshì", "kabar bahagia")
        )
    ),

    Exercise(
        id = "u186_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puas / lega sekali",
        sentenceWithBlank = "痛快 (________)",
        targetHanzi = "痛快",
        targetPinyin = "tòngkuài",
        correctAnswer = "tongkuai",
        keyboardKeys = listOf("t", "o", "n", "g", "k", "u", "a", "i", "e", "h", "s", "l"),
        audioToSpeak = "痛快"
    ),

    Exercise(
        id = "u186_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komedi",
        sentenceWithBlank = "喜剧 (________)",
        targetHanzi = "喜剧",
        targetPinyin = "xǐjù",
        correctAnswer = "xiju",
        keyboardKeys = listOf("x", "i", "j", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "喜剧"
    ),

    Exercise(
        id = "u186_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 和 老朋友 聊 得 真 痛快",
        targetPinyin = "Jīntiān hé lǎopéngyou liáo de zhēn tòngkuài",
        targetTranslation = "Hari ini mengobrol dengan teman lama sungguh puas.",
        correctAnswer = "Hari ini mengobrol dengan teman lama sungguh puas.",
        audioToSpeak = "今天和老朋友聊得真痛快",
        options = listOf(
            "Hari ini mengobrol dengan teman lama sungguh puas.",
            "Tindakannya yang tenang meraih kekaguman semua orang.",
            "Suara ibu saat berbicara selalu sangat lembut.",
            "Melihat anak selelah ini saya sungguh merasa iba."
        )
    ),

    Exercise(
        id = "u186_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我们 一起 去 看 喜剧 吧",
        targetPinyin = "Zhōumò wǒmen yìqǐ qù kàn xǐjù ba",
        targetTranslation = "Akhir pekan ayo kita nonton komedi bersama.",
        correctAnswer = "Akhir pekan ayo kita nonton komedi bersama.",
        illustrationRes = 0,
        audioToSpeak = "周末我们一起去看喜剧吧",
        options = listOf(
            "Akhir pekan ayo kita nonton komedi bersama.",
            "Kudengar keluarga kalian baru-baru ini ada kabar bahagia.",
            "Setelah menonton komedi ini suasana hati jauh lebih lega.",
            "Tekstur kue toko ini sangat lembut."
        )
    ),

    Exercise(
        id = "u186_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini mengobrol dengan teman lama sungguh puas.",
        targetHanzi = "今天 和 老朋友 聊 得 真 痛快",
        targetPinyin = "Jīntiān hé lǎopéngyou liáo de zhēn tòngkuài",
        wordChips = listOf("得:de", "今天:Jīntiān", "和:hé", "老朋友:lǎopéngyou", "痛快:tòngkuài", "真:zhēn", "聊:liáo"),
        correctAnswer = "今天,和,老朋友,聊,得,真,痛快",
        illustrationRes = 0,
        audioToSpeak = "今天和老朋友聊得真痛快"
    ),

    Exercise(
        id = "u186_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ayo kita nonton komedi bersama.",
        targetHanzi = "周末 我们 一起 去 看 喜剧 吧",
        targetPinyin = "Zhōumò wǒmen yìqǐ qù kàn xǐjù ba",
        wordChips = listOf("看:kàn", "我们:wǒmen", "周末:Zhōumò", "吧:ba", "喜剧:xǐjù", "一起:yìqǐ", "去:qù"),
        correctAnswer = "周末,我们,一起,去,看,喜剧,吧",
        audioToSpeak = "周末我们一起去看喜剧吧"
    )
)

val bab186Stage5Part2Exercises = listOf(
    Exercise(
        id = "u186_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜剧",
        targetPinyin = "xǐjù",
        targetTranslation = "komedi",
        correctAnswer = "komedi",
        audioToSpeak = "喜剧",
        pictureOptions = listOf(
            PictureOption("u186_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u186_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u186_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u186_s5_p2_opt1_1", "komedi", "", R.drawable.art_art_actor, true)
        )
    ),

    Exercise(
        id = "u186_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜事",
        targetPinyin = "xǐshì",
        targetTranslation = "kabar bahagia",
        correctAnswer = "kabar bahagia",
        audioToSpeak = "喜事",
        pictureOptions = listOf(
            PictureOption("u186_s5_p2_opt2_1", "kabar bahagia", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u186_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u186_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u186_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u186_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痛快",
        targetPinyin = "tòngkuài",
        targetTranslation = "puas / lega sekali",
        correctAnswer = "puas / lega sekali",
        audioToSpeak = "痛快",
        pictureOptions = listOf(
            PictureOption("u186_s5_p2_q3_pc1_opt3", "puas / lega sekali", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u186_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u186_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u186_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u186_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s5_p2_m3_1", "痛快", "tòngkuài", "puas / lega sekali"),
            MatchPairItem("u186_s5_p2_m3_2", "喜剧", "xǐjù", "komedi"),
            MatchPairItem("u186_s5_p2_m3_3", "喜事", "xǐshì", "kabar bahagia")
        )
    ),

    Exercise(
        id = "u186_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komedi",
        sentenceWithBlank = "喜剧 (________)",
        targetHanzi = "喜剧",
        targetPinyin = "xǐjù",
        correctAnswer = "xiju",
        keyboardKeys = listOf("x", "i", "j", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "喜剧"
    ),

    Exercise(
        id = "u186_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabar bahagia",
        sentenceWithBlank = "喜事 (________)",
        targetHanzi = "喜事",
        targetPinyin = "xǐshì",
        correctAnswer = "xishi",
        keyboardKeys = listOf("x", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "喜事"
    ),

    Exercise(
        id = "u186_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说 你们 家 最近 有 喜事",
        targetPinyin = "Tīngshuō nǐmen jiā zuìjìn yǒu xǐshì",
        targetTranslation = "Kudengar keluarga kalian baru-baru ini ada kabar bahagia.",
        correctAnswer = "Kudengar keluarga kalian baru-baru ini ada kabar bahagia.",
        audioToSpeak = "听说你们家最近有喜事",
        options = listOf(
            "Kudengar keluarga kalian baru-baru ini ada kabar bahagia.",
            "Suara ibu saat berbicara selalu sangat lembut.",
            "Melihat anak selelah ini saya sungguh merasa iba.",
            "Dorongan keluargalah yang menopang saya."
        )
    ),

    Exercise(
        id = "u186_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看 完 这 部 喜剧 心情 痛快 多 了",
        targetPinyin = "Kàn wán zhè bù xǐjù xīnqíng tòngkuài duō le",
        targetTranslation = "Setelah menonton komedi ini suasana hati jauh lebih lega.",
        correctAnswer = "Setelah menonton komedi ini suasana hati jauh lebih lega.",
        illustrationRes = 0,
        audioToSpeak = "看完这部喜剧心情痛快多了",
        options = listOf(
            "Setelah menonton komedi ini suasana hati jauh lebih lega.",
            "Kudengar keluarga kalian baru-baru ini ada kabar bahagia.",
            "Tekstur kue toko ini sangat lembut.",
            "Adik laki-laki sejak kecil suka menonton anime."
        )
    ),

    Exercise(
        id = "u186_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kudengar keluarga kalian baru-baru ini ada kabar bahagia.",
        targetHanzi = "听说 你们 家 最近 有 喜事",
        targetPinyin = "Tīngshuō nǐmen jiā zuìjìn yǒu xǐshì",
        wordChips = listOf("你们:nǐmen", "家:jiā", "最近:zuìjìn", "听说:Tīngshuō", "喜事:xǐshì", "有:yǒu"),
        correctAnswer = "听说,你们,家,最近,有,喜事",
        illustrationRes = 0,
        audioToSpeak = "听说你们家最近有喜事"
    ),

    Exercise(
        id = "u186_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah menonton komedi ini suasana hati jauh lebih lega.",
        targetHanzi = "看 完 这 部 喜剧 心情 痛快 多 了",
        targetPinyin = "Kàn wán zhè bù xǐjù xīnqíng tòngkuài duō le",
        wordChips = listOf("喜剧:xǐjù", "多:duō", "看:Kàn", "完:wán", "心情:xīnqíng", "痛快:tòngkuài", "这:zhè", "了:le", "部:bù"),
        correctAnswer = "看,完,这,部,喜剧,心情,痛快,多,了",
        audioToSpeak = "看完这部喜剧心情痛快多了"
    )
)
