package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab111Stage4Part1Exercises = listOf(
    Exercise(
        id = "u111_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "父母很爱儿女。",
        targetPinyin = "Fùmǔ hěn ài érnǚ.",
        targetTranslation = "Orang tua sangat menyayangi putra-putrinya.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爱:ài", "父母:Fùmǔ", "儿女。:érnǚ.", "很:hěn"),
        correctAnswer = "父母,很,爱,儿女。",
        audioToSpeak = "父母很爱儿女。"
    ),
    Exercise(
        id = "u111_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "子女要照顾父母。",
        targetPinyin = "Zǐnǚ yào zhàogu fùmǔ.",
        targetTranslation = "Anak-anak harus merawat orang tua.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "子女:Zǐnǚ", "父母。:fùmǔ.", "照顾:zhàogu"),
        correctAnswer = "子女,要,照顾,父母。",
        audioToSpeak = "子女要照顾父母。"
    ),
    Exercise(
        id = "u111_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "父母很爱儿女。",
        targetPinyin = "Fùmǔ hěn ài érnǚ.",
        targetTranslation = "Orang tua sangat menyayangi putra-putrinya.",
        sentenceWithBlank = "____ 很 爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("父母:Fùmǔ", "儿女。:érnǚ.", "爱:ài", "很:hěn"),
        correctAnswer = "父母,儿女。",
        audioToSpeak = "父母很爱儿女。"
    ),
    Exercise(
        id = "u111_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "子女要照顾父母。",
        targetPinyin = "Zǐnǚ yào zhàogu fùmǔ.",
        targetTranslation = "Anak-anak harus merawat orang tua.",
        sentenceWithBlank = "____ 要 照顾 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("子女:Zǐnǚ", "父母。:fùmǔ.", "要:yào", "照顾:zhàogu"),
        correctAnswer = "子女,父母。",
        audioToSpeak = "子女要照顾父母。"
    ),
    Exercise(
        id = "u111_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿女",
        targetPinyin = "érnǚ",
        targetTranslation = "Putra dan putri",
        correctAnswer = "Putra dan putri",
        audioToSpeak = "儿女",
        pictureOptions = listOf(
            PictureOption("u111_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u111_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u111_s4_p1_opt1_1", "Putra dan putri", "", R.drawable.art_person_murid, true),
            PictureOption("u111_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u111_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "子女",
        targetPinyin = "zǐnǚ",
        targetTranslation = "Putra-putri / anak",
        correctAnswer = "Putra-putri / anak",
        audioToSpeak = "子女",
        pictureOptions = listOf(
            PictureOption("u111_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u111_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u111_s4_p1_opt2_1", "Putra-putri / anak", "", R.drawable.art_child_boy, true),
            PictureOption("u111_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u111_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s4_p1_m3_1", "儿女", "érnǚ", "Putra dan putri"),
            MatchPairItem("u111_s4_p1_m3_2", "子女", "zǐnǚ", "Putra-putri / anak")
        )
    ),

    Exercise(
        id = "u111_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Putra dan putri",
        sentenceWithBlank = "儿女 (________)",
        targetHanzi = "儿女",
        targetPinyin = "érnǚ",
        correctAnswer = "ernu",
        keyboardKeys = listOf("e", "r", "n", "u", "a", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "儿女"
    ),

    Exercise(
        id = "u111_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Putra-putri / anak",
        sentenceWithBlank = "子女 (________)",
        targetHanzi = "子女",
        targetPinyin = "zǐnǚ",
        correctAnswer = "zinu",
        keyboardKeys = listOf("z", "i", "n", "u", "a", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "子女"
    ),

    Exercise(
        id = "u111_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母 很 爱 儿女。",
        targetPinyin = "Fùmǔ hěn ài érnǚ.",
        targetTranslation = "Orang tua sangat menyayangi putra-putrinya.",
        correctAnswer = "Orang tua sangat menyayangi putra-putrinya.",
        audioToSpeak = "父母很爱儿女。",
        options = listOf(
            "Orang tua sangat menyayangi putra-putrinya.",
            "Ibu tersayang, terima kasih!",
            "Kasih sayang keluarga adalah yang paling hangat di dunia.",
            "Sepulang kerja dia membelikan istrinya bunga."
        )
    ),

    Exercise(
        id = "u111_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "子女 要 照顾 父母。",
        targetPinyin = "Zǐnǚ yào zhàogu fùmǔ.",
        targetTranslation = "Anak-anak harus merawat orang tua.",
        correctAnswer = "Anak-anak harus merawat orang tua.",
        illustrationRes = 0,
        audioToSpeak = "子女要照顾父母。",
        options = listOf(
            "Anak-anak harus merawat orang tua.",
            "Setiap orang tua berharap anak-anaknya bahagia.",
            "Halo, Bibi!",
            "Kakek suka minum teh."
        )
    ),

    Exercise(
        id = "u111_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang tua sangat menyayangi putra-putrinya.",
        targetHanzi = "父母 很 爱 儿女。",
        targetPinyin = "Fùmǔ hěn ài érnǚ.",
        wordChips = listOf("爱:ài", "父母:Fùmǔ", "儿女。:érnǚ.", "很:hěn"),
        correctAnswer = "父母,很,爱,儿女。",
        illustrationRes = 0,
        audioToSpeak = "父母很爱儿女。"
    ),

    Exercise(
        id = "u111_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak harus merawat orang tua.",
        targetHanzi = "子女 要 照顾 父母。",
        targetPinyin = "Zǐnǚ yào zhàogu fùmǔ.",
        wordChips = listOf("要:yào", "子女:Zǐnǚ", "父母。:fùmǔ.", "照顾:zhàogu"),
        correctAnswer = "子女,要,照顾,父母。",
        audioToSpeak = "子女要照顾父母。"
    )
)

val bab111Stage4Part2Exercises = listOf(
    Exercise(
        id = "u111_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "子女",
        targetPinyin = "zǐnǚ",
        targetTranslation = "Putra-putri / anak",
        correctAnswer = "Putra-putri / anak",
        audioToSpeak = "子女",
        pictureOptions = listOf(
            PictureOption("u111_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u111_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u111_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s4_p2_opt1_1", "Putra-putri / anak", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u111_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿女",
        targetPinyin = "érnǚ",
        targetTranslation = "Putra dan putri",
        correctAnswer = "Putra dan putri",
        audioToSpeak = "儿女",
        pictureOptions = listOf(
            PictureOption("u111_s4_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u111_s4_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u111_s4_p2_q2_pc1_opt1", "Putra dan putri", "", R.drawable.art_person_murid, true),
            PictureOption("u111_s4_p2_q2_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u111_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s4_p2_m2_1", "儿女", "érnǚ", "Putra dan putri"),
            MatchPairItem("u111_s4_p2_m2_2", "子女", "zǐnǚ", "Putra-putri / anak")
        )
    ),

    Exercise(
        id = "u111_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Putra-putri / anak",
        sentenceWithBlank = "子女 (________)",
        targetHanzi = "子女",
        targetPinyin = "zǐnǚ",
        correctAnswer = "zinu",
        keyboardKeys = listOf("z", "i", "n", "u", "a", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "子女"
    ),

    Exercise(
        id = "u111_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 的 儿女 在 大城市 工作。",
        targetPinyin = "Nǎinai de érnǚ zài dàchéngshì gōngzuò.",
        targetTranslation = "Putra-putri nenek bekerja di kota besar.",
        correctAnswer = "Putra-putri nenek bekerja di kota besar.",
        audioToSpeak = "奶奶的儿女在大城市工作。",
        options = listOf(
            "Putra-putri nenek bekerja di kota besar.",
            "Kasih sayang keluarga adalah yang paling hangat di dunia.",
            "Sepulang kerja dia membelikan istrinya bunga.",
            "Orang tua sangat menyayangi putra-putrinya."
        )
    ),

    Exercise(
        id = "u111_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个 父母 都 希望 子女 快乐。",
        targetPinyin = "Měige fùmǔ dōu xīwàng zǐnǚ kuàilè.",
        targetTranslation = "Setiap orang tua berharap anak-anaknya bahagia.",
        correctAnswer = "Setiap orang tua berharap anak-anaknya bahagia.",
        illustrationRes = 0,
        audioToSpeak = "每个父母都希望子女快乐。",
        options = listOf(
            "Setiap orang tua berharap anak-anaknya bahagia.",
            "Halo, Bibi!",
            "Kakek suka minum teh.",
            "Paman berjalan santai di taman setiap pagi."
        )
    ),

    Exercise(
        id = "u111_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Putra-putri nenek bekerja di kota besar.",
        targetHanzi = "奶奶 的 儿女 在 大城市 工作。",
        targetPinyin = "Nǎinai de érnǚ zài dàchéngshì gōngzuò.",
        wordChips = listOf("的:de", "工作。:gōngzuò.", "大城市:dàchéngshì", "在:zài", "儿女:érnǚ", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,的,儿女,在,大城市,工作。",
        illustrationRes = 0,
        audioToSpeak = "奶奶的儿女在大城市工作。"
    ),

    Exercise(
        id = "u111_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang tua berharap anak-anaknya bahagia.",
        targetHanzi = "每个 父母 都 希望 子女 快乐。",
        targetPinyin = "Měige fùmǔ dōu xīwàng zǐnǚ kuàilè.",
        wordChips = listOf("父母:fùmǔ", "希望:xīwàng", "都:dōu", "子女:zǐnǚ", "快乐。:kuàilè.", "每个:Měige"),
        correctAnswer = "每个,父母,都,希望,子女,快乐。",
        audioToSpeak = "每个父母都希望子女快乐。"
    )
)
