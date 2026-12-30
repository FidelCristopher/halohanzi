package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 1: Suka & Cinta
 * Kosakata: 喜欢 (xǐhuan), 爱 (ài)
 */

val bab14Stage1Part1Exercises = listOf(
    Exercise(
        id = "u14_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢喝咖啡",
        targetPinyin = "Wǒ xǐhuan hē kāfēi",
        targetTranslation = "Saya suka minum kopi.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "喝:hē", "咖啡:kāfēi", "我:Wǒ"),
        correctAnswer = "我,喜欢,喝,咖啡",
        audioToSpeak = "我喜欢喝咖啡。"
    ),
    Exercise(
        id = "u14_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我爱我的家人",
        targetPinyin = "Wǒ ài wǒ de jiārén",
        targetTranslation = "Saya menyayangi keluarga saya.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("家人:jiārén", "我:wǒ", "爱:ài", "的:de", "我:Wǒ"),
        correctAnswer = "我,爱,我,的,家人",
        audioToSpeak = "我爱我的家人。"
    ),
    Exercise(
        id = "u14_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢喝咖啡",
        targetPinyin = "Wǒ xǐhuan hē kāfēi",
        targetTranslation = "Saya suka minum kopi.",
        sentenceWithBlank = "____ 喜欢 喝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "咖啡:kāfēi", "喜欢:xǐhuan", "喝:hē"),
        correctAnswer = "我,咖啡",
        audioToSpeak = "我喜欢喝咖啡。"
    ),
    Exercise(
        id = "u14_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我爱我的家人",
        targetPinyin = "Wǒ ài wǒ de jiārén",
        targetTranslation = "Saya menyayangi keluarga saya.",
        sentenceWithBlank = "____ 爱 我 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:wǒ", "家人:jiārén", "爱:ài", "的:de"),
        correctAnswer = "我,家人",
        audioToSpeak = "我爱我的家人。"
    ),
    Exercise(
        id = "u14_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s1_p1_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u14_s1_p1_p1_1", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s1_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u14_s1_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u14_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s1_p1_p2_1", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s1_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u14_s1_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u14_s1_p1_p2_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u14_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玩",
        targetPinyin = "wán",
        targetTranslation = "bermain / jalan-jalan",
        correctAnswer = "bermain / jalan-jalan",
        audioToSpeak = "玩",
        pictureOptions = listOf(
            PictureOption("u14_s1_p1_q3_pc1_opt4", "bermain / jalan-jalan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u14_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u14_s1_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u14_s1_p1_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u14_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好玩儿",
        targetPinyin = "hǎowánr",
        targetTranslation = "seru / menyenangkan",
        correctAnswer = "seru / menyenangkan",
        audioToSpeak = "好玩儿",
        pictureOptions = listOf(
            PictureOption("u14_s1_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u14_s1_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u14_s1_p1_q3_pc2_opt1", "seru / menyenangkan", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u14_s1_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u14_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s1_p1_q3_1", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s1_p1_q3_2", "爱", "ài", "cinta / gemar"),
            MatchPairItem("u14_s1_p1_q3_3", "玩", "wán", "bermain / jalan-jalan"),
            MatchPairItem("u14_s1_p1_q3_4", "好玩儿", "hǎowánr", "seru / menyenangkan")
        )
    ),
    Exercise(
        id = "u14_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suka",
        sentenceWithBlank = "喜欢 (________)",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        correctAnswer = "xihuan",
        keyboardKeys = listOf("x", "i", "h", "u", "a", "n", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "喜欢"
    ),
    Exercise(
        id = "u14_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cinta / gemar",
        sentenceWithBlank = "爱 (________)",
        targetHanzi = "爱",
        targetPinyin = "ài",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "爱"
    ),
    Exercise(
        id = "u14_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 喝 咖啡",
        targetPinyin = "Wǒ xǐhuan hē kāfēi",
        targetTranslation = "Saya suka minum kopi.",
        options = listOf(
            "Saya suka minum kopi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya suka minum kopi.",
        audioToSpeak = "我喜欢喝咖啡。"
    ),
    Exercise(
        id = "u14_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 爱 我 的 家人",
        targetPinyin = "Wǒ ài wǒ de jiārén",
        targetTranslation = "Saya menyayangi keluarga saya.",
        options = listOf(
            "Saya menyayangi keluarga saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menyayangi keluarga saya.",
        audioToSpeak = "我爱我的家人。"
    ),
    Exercise(
        id = "u14_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 喜欢 喝 咖啡",
        targetPinyin = "Wǒ xǐhuan hē kāfēi",
        targetTranslation = "Saya suka minum kopi.",
        sentenceWithBlank = "Saya ________ minum kopi.",
        options = listOf("suka", "bermain", "seru", "cinta"),
        correctAnswer = "suka",
        audioToSpeak = "我喜欢喝咖啡。"
    ),
    Exercise(
        id = "u14_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka minum kopi.",
        targetHanzi = "我 喜欢 喝 咖啡",
        targetPinyin = "Wǒ xǐhuan hē kāfēi",
        wordChips = listOf("喜欢:xǐhuan", "喝:hē", "咖啡:kāfēi", "我:Wǒ"),
        correctAnswer = "我,喜欢,喝,咖啡",
        illustrationRes = 0,
        audioToSpeak = "我喜欢喝咖啡。"
    ),
    Exercise(
        id = "u14_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya menyayangi keluarga saya.",
        targetHanzi = "我 爱 我 的 家人",
        targetPinyin = "Wǒ ài wǒ de jiārén",
        wordChips = listOf("家人:jiārén", "我:wǒ", "爱:ài", "的:de", "我:Wǒ"),
        correctAnswer = "我,爱,我,的,家人",
        audioToSpeak = "我爱我的家人。"
    )
)

val bab14Stage1Part2Exercises = listOf(
    Exercise(
        id = "u14_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s1_p2_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u14_s1_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u14_s1_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u14_s1_p2_p1_1", "suka", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u14_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s1_p2_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u14_s1_p2_p2_1", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s1_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u14_s1_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u14_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玩",
        targetPinyin = "wán",
        targetTranslation = "bermain / jalan-jalan",
        correctAnswer = "bermain / jalan-jalan",
        audioToSpeak = "玩",
        pictureOptions = listOf(
            PictureOption("u14_s1_p2_q3_pc1_opt2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u14_s1_p2_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u14_s1_p2_q3_pc1_opt1", "bermain / jalan-jalan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u14_s1_p2_q3_pc1_opt4", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u14_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好玩儿",
        targetPinyin = "hǎowánr",
        targetTranslation = "seru / menyenangkan",
        correctAnswer = "seru / menyenangkan",
        audioToSpeak = "好玩儿",
        pictureOptions = listOf(
            PictureOption("u14_s1_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u14_s1_p2_q3_pc2_opt2", "seru / menyenangkan", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u14_s1_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u14_s1_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u14_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s1_p2_q3_1", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s1_p2_q3_2", "爱", "ài", "cinta / gemar"),
            MatchPairItem("u14_s1_p2_q3_3", "玩", "wán", "bermain / jalan-jalan"),
            MatchPairItem("u14_s1_p2_q3_4", "好玩儿", "hǎowánr", "seru / menyenangkan")
        )
    ),
    Exercise(
        id = "u14_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suka",
        sentenceWithBlank = "喜欢 (________)",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        correctAnswer = "xihuan",
        keyboardKeys = listOf("x", "i", "h", "u", "a", "n", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "喜欢"
    ),
    Exercise(
        id = "u14_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cinta / gemar",
        sentenceWithBlank = "爱 (________)",
        targetHanzi = "爱",
        targetPinyin = "ài",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "爱"
    ),
    Exercise(
        id = "u14_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末我 喜欢 在家 听 音乐 看书",
        targetPinyin = "Zhōumòwǒ xǐhuan zàijiā tīng yīnyuè kànshū",
        targetTranslation = "Akhir pekan saya suka dengar musik dan baca buku di rumah.",
        options = listOf(
            "Akhir pekan saya suka dengar musik dan baca buku di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya suka dengar musik dan baca buku di rumah.",
        audioToSpeak = "周末我喜欢在家听音乐看书。"
    ),
    Exercise(
        id = "u14_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 很爱 喝茶 每天 早上都 泡茶",
        targetPinyin = "Yéye hěnài hēchá měitiān zǎoshangdōu pàochá",
        targetTranslation = "Kakek sangat gemar minum teh, setiap pagi selalu menyeduh teh.",
        options = listOf(
            "Kakek sangat gemar minum teh, setiap pagi selalu menyeduh teh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek sangat gemar minum teh, setiap pagi selalu menyeduh teh.",
        audioToSpeak = "爷爷很爱喝茶每天早上都泡茶。"
    ),
    Exercise(
        id = "u14_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末我 喜欢 在家 听 音乐 看书",
        targetPinyin = "Zhōumòwǒ xǐhuan zàijiā tīng yīnyuè kànshū",
        targetTranslation = "Akhir pekan saya suka dengar musik dan baca buku di rumah.",
        sentenceWithBlank = "Akhir pekan saya ________ dengar musik dan baca buku di rumah.",
        options = listOf("seru", "cinta", "suka", "bermain"),
        correctAnswer = "suka",
        audioToSpeak = "周末我喜欢在家听音乐看书。"
    ),
    Exercise(
        id = "u14_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya suka dengar musik dan baca buku di rumah.",
        targetHanzi = "周末我 喜欢 在家 听 音乐 看书",
        targetPinyin = "Zhōumòwǒ xǐhuan zàijiā tīng yīnyuè kànshū",
        wordChips = listOf("听:tīng", "看书:kànshū", "喜欢:xǐhuan", "在家:zàijiā", "周末我:Zhōumòwǒ", "音乐:yīnyuè"),
        correctAnswer = "周末我,喜欢,在家,听,音乐,看书",
        illustrationRes = 0,
        audioToSpeak = "周末我喜欢在家听音乐看书。"
    ),
    Exercise(
        id = "u14_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakek sangat gemar minum teh, setiap pagi selalu menyeduh teh.",
        targetHanzi = "爷爷 很爱 喝茶 每天 早上都 泡茶",
        targetPinyin = "Yéye hěnài hēchá měitiān zǎoshangdōu pàochá",
        wordChips = listOf("很爱:hěnài", "泡茶:pàochá", "每天:měitiān", "喝茶:hēchá", "早上都:zǎoshangdōu", "爷爷:Yéye"),
        correctAnswer = "爷爷,很爱,喝茶,每天,早上都,泡茶",
        audioToSpeak = "爷爷很爱喝茶每天早上都泡茶。"
    )
)
