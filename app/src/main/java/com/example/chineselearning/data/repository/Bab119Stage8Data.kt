package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab119Stage8Part1Exercises = listOf(
    Exercise(
        id = "u119_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "当时生活很艰苦。",
        targetPinyin = "Dāngshí shēnghuó hěn jiānkǔ.",
        targetTranslation = "Hidup pada waktu itu sangat sulit.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "当时:Dāngshí", "艰苦。:jiānkǔ.", "生活:shēnghuó"),
        correctAnswer = "当时,生活,很,艰苦。",
        audioToSpeak = "当时生活很艰苦。"
    ),
    Exercise(
        id = "u119_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是会议主席。",
        targetPinyin = "Tā shì huìyì zhǔxí.",
        targetTranslation = "Dia adalah ketua rapat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("主席。:zhǔxí.", "他:Tā", "是:shì", "会议:huìyì"),
        correctAnswer = "他,是,会议,主席。",
        audioToSpeak = "他是会议主席。"
    ),
    Exercise(
        id = "u119_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "当时生活很艰苦。",
        targetPinyin = "Dāngshí shēnghuó hěn jiānkǔ.",
        targetTranslation = "Hidup pada waktu itu sangat sulit.",
        sentenceWithBlank = "____ 生活 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("当时:Dāngshí", "艰苦。:jiānkǔ.", "很:hěn", "生活:shēnghuó"),
        correctAnswer = "当时,艰苦。",
        audioToSpeak = "当时生活很艰苦。"
    ),
    Exercise(
        id = "u119_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是会议主席。",
        targetPinyin = "Tā shì huìyì zhǔxí.",
        targetTranslation = "Dia adalah ketua rapat.",
        sentenceWithBlank = "____ 是 会议 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "主席。:zhǔxí.", "是:shì", "会议:huìyì"),
        correctAnswer = "他,主席。",
        audioToSpeak = "他是会议主席。"
    ),
    Exercise(
        id = "u119_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艰苦",
        targetPinyin = "jiānkǔ",
        targetTranslation = "Sulit / penuh perjuangan",
        correctAnswer = "Sulit / penuh perjuangan",
        audioToSpeak = "艰苦",
        pictureOptions = listOf(
            PictureOption("u119_s8_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u119_s8_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u119_s8_p1_opt1_1", "Sulit / penuh perjuangan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u119_s8_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u119_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主席",
        targetPinyin = "zhǔxí",
        targetTranslation = "Ketua",
        correctAnswer = "Ketua",
        audioToSpeak = "主席",
        pictureOptions = listOf(
            PictureOption("u119_s8_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u119_s8_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u119_s8_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u119_s8_p1_opt2_1", "Ketua", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u119_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s8_p1_m3_1", "艰苦", "jiānkǔ", "Sulit / penuh perjuangan"),
            MatchPairItem("u119_s8_p1_m3_2", "主席", "zhǔxí", "Ketua")
        )
    ),

    Exercise(
        id = "u119_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sulit / penuh perjuangan",
        sentenceWithBlank = "艰苦 (________)",
        targetHanzi = "艰苦",
        targetPinyin = "jiānkǔ",
        correctAnswer = "jianku",
        keyboardKeys = listOf("j", "i", "a", "n", "k", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "艰苦"
    ),

    Exercise(
        id = "u119_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ketua",
        sentenceWithBlank = "主席 (________)",
        targetHanzi = "主席",
        targetPinyin = "zhǔxí",
        correctAnswer = "zhuxi",
        keyboardKeys = listOf("z", "h", "u", "x", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "主席"
    ),

    Exercise(
        id = "u119_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当时 生活 很 艰苦。",
        targetPinyin = "Dāngshí shēnghuó hěn jiānkǔ.",
        targetTranslation = "Hidup pada waktu itu sangat sulit.",
        correctAnswer = "Hidup pada waktu itu sangat sulit.",
        audioToSpeak = "当时生活很艰苦。",
        options = listOf(
            "Hidup pada waktu itu sangat sulit.",
            "Di atas meja ada beberapa camilan.",
            "Akhir pekan ini mari kita makan makanan Barat bersama.",
            "Makan camilan saat minum teh sangat menyenangkan."
        )
    ),

    Exercise(
        id = "u119_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 会议 主席。",
        targetPinyin = "Tā shì huìyì zhǔxí.",
        targetTranslation = "Dia adalah ketua rapat.",
        correctAnswer = "Dia adalah ketua rapat.",
        illustrationRes = 0,
        audioToSpeak = "他是会议主席。",
        options = listOf(
            "Dia adalah ketua rapat.",
            "Memakai baju putih terlihat sangat bersih.",
            "Ayah membelikan ibu seikat bunga mawar.",
            "Hidup pada waktu itu sangat sulit."
        )
    ),

    Exercise(
        id = "u119_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hidup pada waktu itu sangat sulit.",
        targetHanzi = "当时 生活 很 艰苦。",
        targetPinyin = "Dāngshí shēnghuó hěn jiānkǔ.",
        wordChips = listOf("很:hěn", "当时:Dāngshí", "艰苦。:jiānkǔ.", "生活:shēnghuó"),
        correctAnswer = "当时,生活,很,艰苦。",
        illustrationRes = 0,
        audioToSpeak = "当时生活很艰苦。"
    ),

    Exercise(
        id = "u119_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah ketua rapat.",
        targetHanzi = "他 是 会议 主席。",
        targetPinyin = "Tā shì huìyì zhǔxí.",
        wordChips = listOf("主席。:zhǔxí.", "他:Tā", "是:shì", "会议:huìyì"),
        correctAnswer = "他,是,会议,主席。",
        audioToSpeak = "他是会议主席。"
    )
)

val bab119Stage8Part2Exercises = listOf(
    Exercise(
        id = "u119_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主席",
        targetPinyin = "zhǔxí",
        targetTranslation = "Ketua",
        correctAnswer = "Ketua",
        audioToSpeak = "主席",
        pictureOptions = listOf(
            PictureOption("u119_s8_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u119_s8_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u119_s8_p2_opt1_1", "Ketua", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u119_s8_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u119_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艰苦",
        targetPinyin = "jiānkǔ",
        targetTranslation = "Sulit / penuh perjuangan",
        correctAnswer = "Sulit / penuh perjuangan",
        audioToSpeak = "艰苦",
        pictureOptions = listOf(
            PictureOption("u119_s8_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u119_s8_p2_q2_pc1_opt2", "Sulit / penuh perjuangan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u119_s8_p2_q2_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u119_s8_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u119_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s8_p2_m2_1", "艰苦", "jiānkǔ", "Sulit / penuh perjuangan"),
            MatchPairItem("u119_s8_p2_m2_2", "主席", "zhǔxí", "Ketua")
        )
    ),

    Exercise(
        id = "u119_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ketua",
        sentenceWithBlank = "主席 (________)",
        targetHanzi = "主席",
        targetPinyin = "zhǔxí",
        correctAnswer = "zhuxi",
        keyboardKeys = listOf("z", "h", "u", "x", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "主席"
    ),

    Exercise(
        id = "u119_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 艰苦 的 努力 他 成功了。",
        targetPinyin = "Jīngguò jiānkǔ de nǔlì tā chénggōngle.",
        targetTranslation = "Setelah usaha yang keras, dia pun berhasil.",
        correctAnswer = "Setelah usaha yang keras, dia pun berhasil.",
        audioToSpeak = "经过艰苦的努力他成功了。",
        options = listOf(
            "Setelah usaha yang keras, dia pun berhasil.",
            "Akhir pekan ini mari kita makan makanan Barat bersama.",
            "Makan camilan saat minum teh sangat menyenangkan.",
            "Kuliner di sini sangat praktis."
        )
    ),

    Exercise(
        id = "u119_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "主席 在 会上 说了 几句 话。",
        targetPinyin = "Zhǔxí zài huìshàng shuōle jǐjù huà.",
        targetTranslation = "Ketua menyampaikan beberapa patah kata dalam rapat.",
        correctAnswer = "Ketua menyampaikan beberapa patah kata dalam rapat.",
        illustrationRes = 0,
        audioToSpeak = "主席在会上说了几句话。",
        options = listOf(
            "Ketua menyampaikan beberapa patah kata dalam rapat.",
            "Ayah membelikan ibu seikat bunga mawar.",
            "Hidup pada waktu itu sangat sulit.",
            "Dia adalah ketua rapat."
        )
    ),

    Exercise(
        id = "u119_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah usaha yang keras, dia pun berhasil.",
        targetHanzi = "经过 艰苦 的 努力 他 成功了。",
        targetPinyin = "Jīngguò jiānkǔ de nǔlì tā chénggōngle.",
        wordChips = listOf("经过:Jīngguò", "成功了。:chénggōngle.", "他:tā", "努力:nǔlì", "的:de", "艰苦:jiānkǔ"),
        correctAnswer = "经过,艰苦,的,努力,他,成功了。",
        illustrationRes = 0,
        audioToSpeak = "经过艰苦的努力他成功了。"
    ),

    Exercise(
        id = "u119_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketua menyampaikan beberapa patah kata dalam rapat.",
        targetHanzi = "主席 在 会上 说了 几句 话。",
        targetPinyin = "Zhǔxí zài huìshàng shuōle jǐjù huà.",
        wordChips = listOf("话。:huà.", "几句:jǐjù", "在:zài", "会上:huìshàng", "主席:Zhǔxí", "说了:shuōle"),
        correctAnswer = "主席,在,会上,说了,几句,话。",
        audioToSpeak = "主席在会上说了几句话。"
    )
)
