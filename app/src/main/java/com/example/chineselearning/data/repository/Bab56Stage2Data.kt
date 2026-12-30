package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage2Part1Exercises = listOf(
    Exercise(
        id = "u56_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我爱父亲。",
        targetPinyin = "Wǒ ài fùqīn.",
        targetTranslation = "Saya menyayangi ayah.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("父亲。:fùqīn.", "我:Wǒ", "爱:ài"),
        correctAnswer = "我,爱,父亲。",
        audioToSpeak = "我爱父亲。"
    ),
    Exercise(
        id = "u56_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们是父子。",
        targetPinyin = "Tāmen shì fùzǐ.",
        targetTranslation = "Mereka adalah ayah dan putra.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "父子。:fùzǐ.", "他们:Tāmen"),
        correctAnswer = "他们,是,父子。",
        audioToSpeak = "他们是父子。"
    ),
    Exercise(
        id = "u56_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我爱父亲。",
        targetPinyin = "Wǒ ài fùqīn.",
        targetTranslation = "Saya menyayangi ayah.",
        sentenceWithBlank = "____ 爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "父亲。:fùqīn.", "爱:ài", "是:shì"),
        correctAnswer = "我,父亲。",
        audioToSpeak = "我爱父亲。"
    ),
    Exercise(
        id = "u56_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们是父子。",
        targetPinyin = "Tāmen shì fùzǐ.",
        targetTranslation = "Mereka adalah ayah dan putra.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "父子。:fùzǐ.", "是:shì", "父亲。:fùqīn."),
        correctAnswer = "他们,父子。",
        audioToSpeak = "他们是父子。"
    ),
    Exercise(
        id = "u56_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父亲",
        targetPinyin = "fùqīn",
        targetTranslation = "Ayah",
        correctAnswer = "Ayah",
        audioToSpeak = "父亲",
        pictureOptions = listOf(
            PictureOption("u56_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u56_s2_p1_opt1_1", "Ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u56_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u56_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u56_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父子",
        targetPinyin = "fùzǐ",
        targetTranslation = "Ayah dan putra",
        correctAnswer = "Ayah dan putra",
        audioToSpeak = "父子",
        pictureOptions = listOf(
            PictureOption("u56_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u56_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u56_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u56_s2_p1_opt2_1", "Ayah dan putra", "", R.drawable.art_fam_father, true)
        )
    ),

    Exercise(
        id = "u56_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父女",
        targetPinyin = "fùnǚ",
        targetTranslation = "Ayah dan putri",
        correctAnswer = "Ayah dan putri",
        audioToSpeak = "父女",
        pictureOptions = listOf(
            PictureOption("u56_s2_p1_q3_pc1_opt2", "Ayah dan putri", "", R.drawable.art_fam_father, true),
            PictureOption("u56_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u56_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u56_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u56_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s2_p1_m3_1", "父亲", "fùqīn", "Ayah"),
            MatchPairItem("u56_s2_p1_m3_2", "父子", "fùzǐ", "Ayah dan putra"),
            MatchPairItem("u56_s2_p1_m3_3", "父女", "fùnǚ", "Ayah dan putri")
        )
    ),

    Exercise(
        id = "u56_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ayah",
        sentenceWithBlank = "父亲 (________)",
        targetHanzi = "父亲",
        targetPinyin = "fùqīn",
        correctAnswer = "fuqin",
        keyboardKeys = listOf("f", "u", "q", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "父亲"
    ),

    Exercise(
        id = "u56_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ayah dan putra",
        sentenceWithBlank = "父子 (________)",
        targetHanzi = "父子",
        targetPinyin = "fùzǐ",
        correctAnswer = "fuzi",
        keyboardKeys = listOf("f", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "父子"
    ),

    Exercise(
        id = "u56_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 爱 父亲。",
        targetPinyin = "Wǒ ài fùqīn.",
        targetTranslation = "Saya menyayangi ayah.",
        correctAnswer = "Saya menyayangi ayah.",
        audioToSpeak = "我爱父亲。",
        options = listOf(
            "Saya menyayangi ayah.",
            "Ayah dan putri ini sangat senang.",
            "Ayah setiap hari menemani putranya mengobrol.",
            "Ibu sangat sibuk."
        )
    ),

    Exercise(
        id = "u56_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 是 父子。",
        targetPinyin = "Tāmen shì fùzǐ.",
        targetTranslation = "Mereka adalah ayah dan putra.",
        correctAnswer = "Mereka adalah ayah dan putra.",
        illustrationRes = 0,
        audioToSpeak = "他们是父子。",
        options = listOf(
            "Mereka adalah ayah dan putra.",
            "Mereka adalah ibu dan putri.",
            "Ibu dan putra itu pulang bersama.",
            "Saya sangat menyayangi ibu saya."
        )
    ),

    Exercise(
        id = "u56_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menyayangi ayah.",
        targetHanzi = "我 爱 父亲。",
        targetPinyin = "Wǒ ài fùqīn.",
        wordChips = listOf("父亲。:fùqīn.", "我:Wǒ", "爱:ài"),
        correctAnswer = "我,爱,父亲。",
        illustrationRes = 0,
        audioToSpeak = "我爱父亲。"
    ),

    Exercise(
        id = "u56_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka adalah ayah dan putra.",
        targetHanzi = "他们 是 父子。",
        targetPinyin = "Tāmen shì fùzǐ.",
        wordChips = listOf("是:shì", "父子。:fùzǐ.", "他们:Tāmen"),
        correctAnswer = "他们,是,父子。",
        audioToSpeak = "他们是父子。"
    )
)

val bab56Stage2Part2Exercises = listOf(
    Exercise(
        id = "u56_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父子",
        targetPinyin = "fùzǐ",
        targetTranslation = "Ayah dan putra",
        correctAnswer = "Ayah dan putra",
        audioToSpeak = "父子",
        pictureOptions = listOf(
            PictureOption("u56_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u56_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u56_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u56_s2_p2_opt1_1", "Ayah dan putra", "", R.drawable.art_fam_father, true)
        )
    ),

    Exercise(
        id = "u56_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父女",
        targetPinyin = "fùnǚ",
        targetTranslation = "Ayah dan putri",
        correctAnswer = "Ayah dan putri",
        audioToSpeak = "父女",
        pictureOptions = listOf(
            PictureOption("u56_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u56_s2_p2_opt2_1", "Ayah dan putri", "", R.drawable.art_fam_father, true),
            PictureOption("u56_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u56_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u56_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父亲",
        targetPinyin = "fùqīn",
        targetTranslation = "Ayah",
        correctAnswer = "Ayah",
        audioToSpeak = "父亲",
        pictureOptions = listOf(
            PictureOption("u56_s2_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u56_s2_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u56_s2_p2_q3_pc1_opt4", "Ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u56_s2_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u56_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s2_p2_m3_1", "父亲", "fùqīn", "Ayah"),
            MatchPairItem("u56_s2_p2_m3_2", "父子", "fùzǐ", "Ayah dan putra"),
            MatchPairItem("u56_s2_p2_m3_3", "父女", "fùnǚ", "Ayah dan putri")
        )
    ),

    Exercise(
        id = "u56_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ayah dan putra",
        sentenceWithBlank = "父子 (________)",
        targetHanzi = "父子",
        targetPinyin = "fùzǐ",
        correctAnswer = "fuzi",
        keyboardKeys = listOf("f", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "父子"
    ),

    Exercise(
        id = "u56_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ayah dan putri",
        sentenceWithBlank = "父女 (________)",
        targetHanzi = "父女",
        targetPinyin = "fùnǚ",
        correctAnswer = "funu",
        keyboardKeys = listOf("f", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "父女"
    ),

    Exercise(
        id = "u56_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 对 父女 很 高兴。",
        targetPinyin = "Zhè duì fùnǚ hěn gāoxìng.",
        targetTranslation = "Ayah dan putri ini sangat senang.",
        correctAnswer = "Ayah dan putri ini sangat senang.",
        audioToSpeak = "这对父女很高兴。",
        options = listOf(
            "Ayah dan putri ini sangat senang.",
            "Ayah setiap hari menemani putranya mengobrol.",
            "Ibu sangat sibuk.",
            "Mereka adalah ibu dan putri."
        )
    ),

    Exercise(
        id = "u56_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "父亲 每天 陪 儿子 说话。",
        targetPinyin = "Fùqīn měitiān péi érzi shuōhuà.",
        targetTranslation = "Ayah setiap hari menemani putranya mengobrol.",
        correctAnswer = "Ayah setiap hari menemani putranya mengobrol.",
        illustrationRes = 0,
        audioToSpeak = "父亲每天陪儿子说话。",
        options = listOf(
            "Ayah setiap hari menemani putranya mengobrol.",
            "Ibu dan putra itu pulang bersama.",
            "Saya sangat menyayangi ibu saya.",
            "Gadis itu sangat baik."
        )
    ),

    Exercise(
        id = "u56_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah dan putri ini sangat senang.",
        targetHanzi = "这 对 父女 很 高兴。",
        targetPinyin = "Zhè duì fùnǚ hěn gāoxìng.",
        wordChips = listOf("很:hěn", "这:Zhè", "高兴。:gāoxìng.", "对:duì", "父女:fùnǚ"),
        correctAnswer = "这,对,父女,很,高兴。",
        illustrationRes = 0,
        audioToSpeak = "这对父女很高兴。"
    ),

    Exercise(
        id = "u56_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah setiap hari menemani putranya mengobrol.",
        targetHanzi = "父亲 每天 陪 儿子 说话。",
        targetPinyin = "Fùqīn měitiān péi érzi shuōhuà.",
        wordChips = listOf("陪:péi", "儿子:érzi", "说话。:shuōhuà.", "每天:měitiān", "父亲:Fùqīn"),
        correctAnswer = "父亲,每天,陪,儿子,说话。",
        audioToSpeak = "父亲每天陪儿子说话。"
    )
)
