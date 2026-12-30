package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab132Stage6Part1Exercises = listOf(
    Exercise(
        id = "u132_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想向您请教。",
        targetPinyin = "Wǒxiǎng xiàngnín qǐngjiào.",
        targetTranslation = "Saya ingin meminta nasihat Anda.",
        dialogueSpeakerText = "孩子喜欢看动画。",
        dialogueSpeakerPinyin = "Háizi xǐhuan kàn dònghuà.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我想:Wǒxiǎng", "向您:xiàngnín", "请教。:qǐngjiào."),
        correctAnswer = "我想,向您,请教。",
        audioToSpeak = "我想向您请教。"
    ),
    Exercise(
        id = "u132_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子喜欢看动画。",
        targetPinyin = "Háizi xǐhuan kàn dònghuà.",
        targetTranslation = "Anak-anak suka menonton kartun.",
        dialogueSpeakerText = "我想向您请教。",
        dialogueSpeakerPinyin = "Wǒxiǎng xiàngnín qǐngjiào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("孩子:Háizi", "看:kàn", "喜欢:xǐhuan", "动画。:dònghuà."),
        correctAnswer = "孩子,喜欢,看,动画。",
        audioToSpeak = "孩子喜欢看动画。"
    ),
    Exercise(
        id = "u132_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想向您请教。",
        targetPinyin = "Wǒxiǎng xiàngnín qǐngjiào.",
        targetTranslation = "Saya ingin meminta nasihat Anda.",
        sentenceWithBlank = "____ 向您 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我想:Wǒxiǎng", "请教。:qǐngjiào.", "向您:xiàngnín", "孩子:Háizi"),
        correctAnswer = "我想,请教。",
        audioToSpeak = "我想向您请教。"
    ),
    Exercise(
        id = "u132_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子喜欢看动画。",
        targetPinyin = "Háizi xǐhuan kàn dònghuà.",
        targetTranslation = "Anak-anak suka menonton kartun.",
        sentenceWithBlank = "____ 喜欢 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子:Háizi", "动画。:dònghuà.", "看:kàn", "喜欢:xǐhuan"),
        correctAnswer = "孩子,动画。",
        audioToSpeak = "孩子喜欢看动画。"
    ),
    Exercise(
        id = "u132_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请教",
        targetPinyin = "qǐngjiào",
        targetTranslation = "meminta nasihat, bertanya",
        correctAnswer = "meminta nasihat, bertanya",
        audioToSpeak = "请教",
        pictureOptions = listOf(
            PictureOption("u132_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u132_s6_p1_opt1_1", "meminta nasihat, bertanya", "", R.drawable.art_edu_classroom, true),
            PictureOption("u132_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u132_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u132_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拼音",
        targetPinyin = "pīnyīn",
        targetTranslation = "pinyin, ejaan",
        correctAnswer = "pinyin, ejaan",
        audioToSpeak = "拼音",
        pictureOptions = listOf(
            PictureOption("u132_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u132_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u132_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u132_s6_p1_opt2_1", "pinyin, ejaan", "", R.drawable.art_body_ear, true)
        )
    ),

    Exercise(
        id = "u132_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动画",
        targetPinyin = "dònghuà",
        targetTranslation = "animasi, kartun",
        correctAnswer = "animasi, kartun",
        audioToSpeak = "动画",
        pictureOptions = listOf(
            PictureOption("u132_s6_p1_q3_pc1_opt2", "animasi, kartun", "", R.drawable.art_hobby_painting, true),
            PictureOption("u132_s6_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u132_s6_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u132_s6_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u132_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s6_p1_m3_1", "请教", "qǐngjiào", "meminta nasihat, bertanya"),
            MatchPairItem("u132_s6_p1_m3_2", "拼音", "pīnyīn", "pinyin, ejaan"),
            MatchPairItem("u132_s6_p1_m3_3", "动画", "dònghuà", "animasi, kartun")
        )
    ),

    Exercise(
        id = "u132_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta nasihat, bertanya",
        sentenceWithBlank = "请教 (________)",
        targetHanzi = "请教",
        targetPinyin = "qǐngjiào",
        correctAnswer = "qingjiao",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "a", "o", "e", "u", "h", "s", "t"),
        audioToSpeak = "请教"
    ),

    Exercise(
        id = "u132_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinyin, ejaan",
        sentenceWithBlank = "拼音 (________)",
        targetHanzi = "拼音",
        targetPinyin = "pīnyīn",
        correctAnswer = "pinyin",
        keyboardKeys = listOf("p", "i", "n", "y", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "拼音"
    ),

    Exercise(
        id = "u132_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我想 向您 请教。",
        targetPinyin = "Wǒxiǎng xiàngnín qǐngjiào.",
        targetTranslation = "Saya ingin meminta nasihat Anda.",
        correctAnswer = "Saya ingin meminta nasihat Anda.",
        audioToSpeak = "我想向您请教。",
        options = listOf(
            "Saya ingin meminta nasihat Anda.",
            "Dia bekerja sangat keras.",
            "Menyelesaikan tugas ini membutuhkan usaha bersama.",
            "Kamu ikuti saja jalan ini lurus ke depan."
        )
    ),

    Exercise(
        id = "u132_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孩子 喜欢 看 动画。",
        targetPinyin = "Háizi xǐhuan kàn dònghuà.",
        targetTranslation = "Anak-anak suka menonton kartun.",
        correctAnswer = "Anak-anak suka menonton kartun.",
        illustrationRes = 0,
        audioToSpeak = "孩子喜欢看动画。",
        options = listOf(
            "Anak-anak suka menonton kartun.",
            "Saya ingin meminta nasihat Anda.",
            "Belajar bahasa Mandarin biasanya dimulai dari pinyin.",
            "Jika ada yang tidak paham bisa bertanya pada guru."
        )
    ),

    Exercise(
        id = "u132_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin meminta nasihat Anda.",
        targetHanzi = "我想 向您 请教。",
        targetPinyin = "Wǒxiǎng xiàngnín qǐngjiào.",
        wordChips = listOf("我想:Wǒxiǎng", "向您:xiàngnín", "请教。:qǐngjiào."),
        correctAnswer = "我想,向您,请教。",
        illustrationRes = 0,
        audioToSpeak = "我想向您请教。"
    ),

    Exercise(
        id = "u132_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak suka menonton kartun.",
        targetHanzi = "孩子 喜欢 看 动画。",
        targetPinyin = "Háizi xǐhuan kàn dònghuà.",
        wordChips = listOf("孩子:Háizi", "看:kàn", "喜欢:xǐhuan", "动画。:dònghuà."),
        correctAnswer = "孩子,喜欢,看,动画。",
        audioToSpeak = "孩子喜欢看动画。"
    )
)

val bab132Stage6Part2Exercises = listOf(
    Exercise(
        id = "u132_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拼音",
        targetPinyin = "pīnyīn",
        targetTranslation = "pinyin, ejaan",
        correctAnswer = "pinyin, ejaan",
        audioToSpeak = "拼音",
        pictureOptions = listOf(
            PictureOption("u132_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u132_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u132_s6_p2_opt1_1", "pinyin, ejaan", "", R.drawable.art_body_ear, true),
            PictureOption("u132_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u132_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动画",
        targetPinyin = "dònghuà",
        targetTranslation = "animasi, kartun",
        correctAnswer = "animasi, kartun",
        audioToSpeak = "动画",
        pictureOptions = listOf(
            PictureOption("u132_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u132_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u132_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u132_s6_p2_opt2_1", "animasi, kartun", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u132_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请教",
        targetPinyin = "qǐngjiào",
        targetTranslation = "meminta nasihat, bertanya",
        correctAnswer = "meminta nasihat, bertanya",
        audioToSpeak = "请教",
        pictureOptions = listOf(
            PictureOption("u132_s6_p2_q3_pc1_opt3", "meminta nasihat, bertanya", "", R.drawable.art_edu_classroom, true),
            PictureOption("u132_s6_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u132_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u132_s6_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u132_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s6_p2_m3_1", "请教", "qǐngjiào", "meminta nasihat, bertanya"),
            MatchPairItem("u132_s6_p2_m3_2", "拼音", "pīnyīn", "pinyin, ejaan"),
            MatchPairItem("u132_s6_p2_m3_3", "动画", "dònghuà", "animasi, kartun")
        )
    ),

    Exercise(
        id = "u132_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinyin, ejaan",
        sentenceWithBlank = "拼音 (________)",
        targetHanzi = "拼音",
        targetPinyin = "pīnyīn",
        correctAnswer = "pinyin",
        keyboardKeys = listOf("p", "i", "n", "y", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "拼音"
    ),

    Exercise(
        id = "u132_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "animasi, kartun",
        sentenceWithBlank = "动画 (________)",
        targetHanzi = "动画",
        targetPinyin = "dònghuà",
        correctAnswer = "donghua",
        keyboardKeys = listOf("d", "o", "n", "g", "h", "u", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "动画"
    ),

    Exercise(
        id = "u132_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学中文 通常 从 拼音 开始 学起。",
        targetPinyin = "Xuézhōngwén tōngcháng cóng pīnyīn kāishǐ xuéqǐ.",
        targetTranslation = "Belajar bahasa Mandarin biasanya dimulai dari pinyin.",
        correctAnswer = "Belajar bahasa Mandarin biasanya dimulai dari pinyin.",
        audioToSpeak = "学中文通常从拼音开始学起。",
        options = listOf(
            "Belajar bahasa Mandarin biasanya dimulai dari pinyin.",
            "Menyelesaikan tugas ini membutuhkan usaha bersama.",
            "Kamu ikuti saja jalan ini lurus ke depan.",
            "Di tempat umum dilarang merokok."
        )
    ),

    Exercise(
        id = "u132_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有不懂 的 问题 可以 请教 老师。",
        targetPinyin = "Yǒubùdǒng de wèntí kěyǐ qǐngjiào lǎoshī.",
        targetTranslation = "Jika ada yang tidak paham bisa bertanya pada guru.",
        correctAnswer = "Jika ada yang tidak paham bisa bertanya pada guru.",
        illustrationRes = 0,
        audioToSpeak = "有不懂的问题可以请教老师。",
        options = listOf(
            "Jika ada yang tidak paham bisa bertanya pada guru.",
            "Anak-anak suka menonton kartun.",
            "Belajar bahasa Mandarin biasanya dimulai dari pinyin.",
            "Saya hari ini sungguh beruntung."
        )
    ),

    Exercise(
        id = "u132_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar bahasa Mandarin biasanya dimulai dari pinyin.",
        targetHanzi = "学中文 通常 从 拼音 开始 学起。",
        targetPinyin = "Xuézhōngwén tōngcháng cóng pīnyīn kāishǐ xuéqǐ.",
        wordChips = listOf("学中文:Xuézhōngwén", "通常:tōngcháng", "从:cóng", "拼音:pīnyīn", "开始:kāishǐ", "学起。:xuéqǐ."),
        correctAnswer = "学中文,通常,从,拼音,开始,学起。",
        illustrationRes = 0,
        audioToSpeak = "学中文通常从拼音开始学起。"
    ),

    Exercise(
        id = "u132_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada yang tidak paham bisa bertanya pada guru.",
        targetHanzi = "有不懂 的 问题 可以 请教 老师。",
        targetPinyin = "Yǒubùdǒng de wèntí kěyǐ qǐngjiào lǎoshī.",
        wordChips = listOf("问题:wèntí", "请教:qǐngjiào", "的:de", "可以:kěyǐ", "有不懂:Yǒubùdǒng", "老师。:lǎoshī."),
        correctAnswer = "有不懂,的,问题,可以,请教,老师。",
        audioToSpeak = "有不懂的问题可以请教老师。"
    )
)
