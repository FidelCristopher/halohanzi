package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 2: Saudara, Bibi & Paman
 * Kosakata: 姐妹 (jiěmèi), 阿姨 (āyí), 叔叔 (shūshu)
 */

val bab31Stage2Part1Exercises = listOf(
    Exercise(
        id = "u31_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐妹",
        targetPinyin = "jiěmèi",
        targetTranslation = "saudara perempuan",
        correctAnswer = "saudara perempuan",
        audioToSpeak = "姐妹",
        pictureOptions = listOf(
            PictureOption("u31_s2_p1_p1_1", "saudara perempuan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u31_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u31_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u31_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u31_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阿姨",
        targetPinyin = "āyí",
        targetTranslation = "bibi / tante",
        correctAnswer = "bibi / tante",
        audioToSpeak = "阿姨",
        pictureOptions = listOf(
            PictureOption("u31_s2_p1_p2_1", "bibi / tante", "", R.drawable.art_work_clipboard, true),
            PictureOption("u31_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u31_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u31_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u31_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p1_q3_1", "姐妹", "jiěmèi", "saudara perempuan"),
            MatchPairItem("u31_s2_p1_q3_2", "阿姨", "āyí", "bibi / tante"),
            MatchPairItem("u31_s2_p1_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s2_p1_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saudara perempuan",
        sentenceWithBlank = "姐妹 (________)",
        targetHanzi = "姐妹",
        targetPinyin = "jiěmèi",
        correctAnswer = "jiemei",
        keyboardKeys = listOf("j", "i", "e", "m", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "姐妹"
    ),
    Exercise(
        id = "u31_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bibi / tante",
        sentenceWithBlank = "阿姨 (________)",
        targetHanzi = "阿姨",
        targetPinyin = "āyí",
        correctAnswer = "ayi",
        keyboardKeys = listOf("a", "y", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "阿姨"
    ),
    Exercise(
        id = "u31_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她们 是 亲 姐妹",
        targetPinyin = "Tāmen shì qīn jiěmèi",
        targetTranslation = "Mereka adalah kakak beradik kandung.",
        options = listOf(
            "Mereka adalah kakak beradik kandung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mereka adalah kakak beradik kandung.",
        audioToSpeak = "她们是亲姐妹。"
    ),
    Exercise(
        id = "u31_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "李 阿姨 非常 热情",
        targetPinyin = "Lǐ āyí fēicháng rèqíng",
        targetTranslation = "Tante Li sangat ramah.",
        options = listOf(
            "Tante Li sangat ramah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tante Li sangat ramah.",
        audioToSpeak = "李阿姨非常热情。"
    ),
    Exercise(
        id = "u31_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她们 是 亲 姐妹",
        targetPinyin = "Tāmen shì qīn jiěmèi",
        targetTranslation = "Mereka adalah kakak beradik kandung.",
        sentenceWithBlank = "Mereka adalah kakak beradik kandung. (arti 姐妹 = ________)",
        options = listOf("saudara perempuan", "pasangan hidup", "suami istri", "menikah"),
        correctAnswer = "saudara perempuan",
        audioToSpeak = "她们是亲姐妹。"
    ),
    Exercise(
        id = "u31_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka adalah kakak beradik kandung.",
        targetHanzi = "她们 是 亲 姐妹",
        targetPinyin = "Tāmen shì qīn jiěmèi",
        wordChips = listOf("她们:Tāmen", "是:shì", "亲:qīn", "姐妹:jiěmèi"),
        correctAnswer = "她们,是,亲,姐妹",
        illustrationRes = 0,
        audioToSpeak = "她们是亲姐妹。"
    ),
    Exercise(
        id = "u31_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tante Li sangat ramah.",
        targetHanzi = "李 阿姨 非常 热情",
        targetPinyin = "Lǐ āyí fēicháng rèqíng",
        wordChips = listOf("李:Lǐ", "阿姨:āyí", "非常:fēicháng", "热情:rèqíng"),
        correctAnswer = "李,阿姨,非常,热情",
        audioToSpeak = "李阿姨非常热情。"
    )
)

val bab31Stage2Part2Exercises = listOf(
    Exercise(
        id = "u31_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阿姨",
        targetPinyin = "āyí",
        targetTranslation = "bibi / tante",
        correctAnswer = "bibi / tante",
        audioToSpeak = "阿姨",
        pictureOptions = listOf(
            PictureOption("u31_s2_p2_p1_1", "bibi / tante", "", R.drawable.art_edu_study, true),
            PictureOption("u31_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u31_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u31_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u31_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叔叔",
        targetPinyin = "shūshu",
        targetTranslation = "paman / om",
        correctAnswer = "paman / om",
        audioToSpeak = "叔叔",
        pictureOptions = listOf(
            PictureOption("u31_s2_p2_p2_1", "paman / om", "", R.drawable.art_tour_travel, true),
            PictureOption("u31_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u31_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u31_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u31_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p2_q3_1", "阿姨", "āyí", "bibi / tante"),
            MatchPairItem("u31_s2_p2_q3_2", "叔叔", "shūshu", "paman / om"),
            MatchPairItem("u31_s2_p2_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s2_p2_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bibi / tante",
        sentenceWithBlank = "阿姨 (________)",
        targetHanzi = "阿姨",
        targetPinyin = "āyí",
        correctAnswer = "ayi",
        keyboardKeys = listOf("a", "y", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "阿姨"
    ),
    Exercise(
        id = "u31_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paman / om",
        sentenceWithBlank = "叔叔 (________)",
        targetHanzi = "叔叔",
        targetPinyin = "shūshu",
        correctAnswer = "shushu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "叔叔"
    ),
    Exercise(
        id = "u31_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王叔叔 每天 早上 都去 公园打 太极拳",
        targetPinyin = "Wángshūshu měitiān zǎoshang dōuqù gōngyuándǎ tàijíquán",
        targetTranslation = "Paman Wang setiap pagi selalu ke taman berlatih taichi.",
        options = listOf(
            "Paman Wang setiap pagi selalu ke taman berlatih taichi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Paman Wang setiap pagi selalu ke taman berlatih taichi.",
        audioToSpeak = "王叔叔每天早上都去公园打太极拳。"
    ),
    Exercise(
        id = "u31_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她们两 姐妹 性格 很像都 喜欢 旅游",
        targetPinyin = "Tāmenliǎng jiěmèi xìnggé hěnxiàngdōu xǐhuan lǚyóu",
        targetTranslation = "Kedua saudara perempuan itu sifatnya mirip, sama-sama suka wisata.",
        options = listOf(
            "Kedua saudara perempuan itu sifatnya mirip, sama-sama suka wisata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedua saudara perempuan itu sifatnya mirip, sama-sama suka wisata.",
        audioToSpeak = "她们两姐妹性格很像都喜欢旅游。"
    ),
    Exercise(
        id = "u31_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "王叔叔 每天 早上 都去 公园打 太极拳",
        targetPinyin = "Wángshūshu měitiān zǎoshang dōuqù gōngyuándǎ tàijíquán",
        targetTranslation = "Paman Wang setiap pagi selalu ke taman berlatih taichi.",
        sentenceWithBlank = "Paman Wang setiap pagi selalu ke taman berlatih taichi. (arti 阿姨 = ________)",
        options = listOf("bibi", "pasangan hidup", "suami istri", "menikah"),
        correctAnswer = "bibi",
        audioToSpeak = "王叔叔每天早上都去公园打太极拳。"
    ),
    Exercise(
        id = "u31_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paman Wang setiap pagi selalu ke taman berlatih taichi.",
        targetHanzi = "王叔叔 每天 早上 都去 公园打 太极拳",
        targetPinyin = "Wángshūshu měitiān zǎoshang dōuqù gōngyuándǎ tàijíquán",
        wordChips = listOf("王叔叔:Wángshūshu", "每天:měitiān", "早上:zǎoshang", "都去:dōuqù", "公园打:gōngyuándǎ", "太极拳:tàijíquán"),
        correctAnswer = "王叔叔,每天,早上,都去,公园打,太极拳",
        illustrationRes = 0,
        audioToSpeak = "王叔叔每天早上都去公园打太极拳。"
    ),
    Exercise(
        id = "u31_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kedua saudara perempuan itu sifatnya mirip, sama-sama suka wisata.",
        targetHanzi = "她们两 姐妹 性格 很像都 喜欢 旅游",
        targetPinyin = "Tāmenliǎng jiěmèi xìnggé hěnxiàngdōu xǐhuan lǚyóu",
        wordChips = listOf("她们两:Tāmenliǎng", "姐妹:jiěmèi", "性格:xìnggé", "很像都:hěnxiàngdōu", "喜欢:xǐhuan", "旅游:lǚyóu"),
        correctAnswer = "她们两,姐妹,性格,很像都,喜欢,旅游",
        audioToSpeak = "她们两姐妹性格很像都喜欢旅游。"
    )
)
