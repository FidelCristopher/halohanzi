package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 2: Saudara, Bibi & Paman
 * Kosakata: 姐妹 (jiěmèi), 阿姨 (āyí), 叔叔 (shūshu)
 */

val bab31Stage2Part1Exercises = listOf(
    Exercise(
        id = "u31_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她们是亲姐妹",
        targetPinyin = "Tāmen shì qīn jiěmèi",
        targetTranslation = "Mereka adalah kakak beradik kandung.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("亲:qīn", "她们:Tāmen", "是:shì", "姐妹:jiěmèi"),
        correctAnswer = "她们,是,亲,姐妹",
        audioToSpeak = "她们是亲姐妹。"
    ),
    Exercise(
        id = "u31_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "李阿姨非常热情",
        targetPinyin = "Lǐ āyí fēicháng rèqíng",
        targetTranslation = "Tante Li sangat ramah.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("阿姨:āyí", "李:Lǐ", "热情:rèqíng", "非常:fēicháng"),
        correctAnswer = "李,阿姨,非常,热情",
        audioToSpeak = "李阿姨非常热情。"
    ),
    Exercise(
        id = "u31_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她们是亲姐妹",
        targetPinyin = "Tāmen shì qīn jiěmèi",
        targetTranslation = "Mereka adalah kakak beradik kandung.",
        sentenceWithBlank = "____ 是 亲 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她们:Tāmen", "姐妹:jiěmèi", "亲:qīn", "是:shì"),
        correctAnswer = "她们,姐妹",
        audioToSpeak = "她们是亲姐妹。"
    ),
    Exercise(
        id = "u31_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "李阿姨非常热情",
        targetPinyin = "Lǐ āyí fēicháng rèqíng",
        targetTranslation = "Tante Li sangat ramah.",
        sentenceWithBlank = "____ 阿姨 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("李:Lǐ", "热情:rèqíng", "阿姨:āyí", "非常:fēicháng"),
        correctAnswer = "李,热情",
        audioToSpeak = "李阿姨非常热情。"
    ),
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
            PictureOption("u31_s2_p1_p1_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u31_s2_p1_p1_1", "saudara perempuan", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u31_s2_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u31_s2_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false)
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
            PictureOption("u31_s2_p1_p2_1", "bibi / tante", "", R.drawable.art_rel_aunt, true),
            PictureOption("u31_s2_p1_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u31_s2_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u31_s2_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u31_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s2_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u31_s2_p1_q3_pc1_opt2", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s2_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u31_s2_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u31_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s2_p1_q3_pc2_opt4", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s2_p1_q3_pc2_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u31_s2_p1_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u31_s2_p1_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false)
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
        sentenceWithBlank = "Arti dari 「姐妹」 adalah ________.",
        options = listOf("suami istri", "saudara perempuan", "pasangan hidup", "menikah"),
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
        wordChips = listOf("亲:qīn", "她们:Tāmen", "是:shì", "姐妹:jiěmèi"),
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
        wordChips = listOf("阿姨:āyí", "李:Lǐ", "热情:rèqíng", "非常:fēicháng"),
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
            PictureOption("u31_s2_p2_p1_1", "bibi / tante", "", R.drawable.art_rel_aunt, true),
            PictureOption("u31_s2_p2_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u31_s2_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u31_s2_p2_p1_2", "meja", "", R.drawable.art_fam_table, false)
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
            PictureOption("u31_s2_p2_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u31_s2_p2_p2_1", "paman / om", "", R.drawable.art_rel_uncle, true),
            PictureOption("u31_s2_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u31_s2_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u31_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s2_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u31_s2_p2_q3_pc1_opt1", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s2_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u31_s2_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u31_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s2_p2_q3_pc2_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u31_s2_p2_q3_pc2_opt1", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s2_p2_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u31_s2_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false)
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
        sentenceWithBlank = "Arti dari 「阿姨」 adalah ________.",
        options = listOf("suami istri", "pasangan hidup", "menikah", "bibi"),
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
        wordChips = listOf("太极拳:tàijíquán", "每天:měitiān", "公园打:gōngyuándǎ", "王叔叔:Wángshūshu", "都去:dōuqù", "早上:zǎoshang"),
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
        wordChips = listOf("她们两:Tāmenliǎng", "喜欢:xǐhuan", "姐妹:jiěmèi", "旅游:lǚyóu", "很像都:hěnxiàngdōu", "性格:xìnggé"),
        correctAnswer = "她们两,姐妹,性格,很像都,喜欢,旅游",
        audioToSpeak = "她们两姐妹性格很像都喜欢旅游。"
    )
)
