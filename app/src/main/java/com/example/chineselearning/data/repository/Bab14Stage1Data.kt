package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 1: Suka & Cinta
 * Kosakata: 喜欢 (xǐhuan), 爱 (ài)
 */

val bab14Stage1Part1Exercises = listOf(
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
            PictureOption("u14_s1_p1_p1_1", "suka", "", R.drawable.art_two_friends, true),
            PictureOption("u14_s1_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u14_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u14_s1_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u14_s1_p1_p2_1", "cinta / gemar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u14_s1_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u14_s1_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u14_s1_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Saya suka minum kopi. (arti 喜欢 = ________)",
        options = listOf("suka", "cinta", "bermain", "seru"),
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
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "喝:hē", "咖啡:kāfēi"),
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
        wordChips = listOf("我:Wǒ", "爱:ài", "我:wǒ", "的:de", "家人:jiārén"),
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
            PictureOption("u14_s1_p2_p1_1", "suka", "", R.drawable.art_work_clipboard, true),
            PictureOption("u14_s1_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u14_s1_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u14_s1_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u14_s1_p2_p2_1", "cinta / gemar", "", R.drawable.art_edu_study, true),
            PictureOption("u14_s1_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u14_s1_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u14_s1_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Akhir pekan saya suka dengar musik dan baca buku di rumah. (arti 喜欢 = ________)",
        options = listOf("suka", "cinta", "bermain", "seru"),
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
        wordChips = listOf("周末我:Zhōumòwǒ", "喜欢:xǐhuan", "在家:zàijiā", "听:tīng", "音乐:yīnyuè", "看书:kànshū"),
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
        wordChips = listOf("爷爷:Yéye", "很爱:hěnài", "喝茶:hēchá", "每天:měitiān", "早上都:zǎoshangdōu", "泡茶:pàochá"),
        correctAnswer = "爷爷,很爱,喝茶,每天,早上都,泡茶",
        audioToSpeak = "爷爷很爱喝茶每天早上都泡茶。"
    )
)
