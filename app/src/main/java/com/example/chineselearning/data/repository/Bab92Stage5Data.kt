package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage5Part1Exercises = listOf(
    Exercise(
        id = "u92_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们有三个小组。",
        targetPinyin = "Wǒmen yǒu sān ge xiǎozǔ.",
        targetTranslation = "Kami memiliki tiga kelompok kecil.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "小组。:xiǎozǔ.", "有:yǒu", "个:ge", "三:sān"),
        correctAnswer = "我们,有,三,个,小组。",
        audioToSpeak = "我们有三个小组。"
    ),
    Exercise(
        id = "u92_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是什么国籍？",
        targetPinyin = "Tā shì shénme guójí?",
        targetTranslation = "Apa kewarganegaraannya?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "国籍？:guójí?", "是:shì", "什么:shénme"),
        correctAnswer = "他,是,什么,国籍？",
        audioToSpeak = "他是什么国籍？"
    ),
    Exercise(
        id = "u92_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们有三个小组。",
        targetPinyin = "Wǒmen yǒu sān ge xiǎozǔ.",
        targetTranslation = "Kami memiliki tiga kelompok kecil.",
        sentenceWithBlank = "____ 有 三 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "小组。:xiǎozǔ.", "有:yǒu", "个:ge"),
        correctAnswer = "我们,小组。",
        audioToSpeak = "我们有三个小组。"
    ),
    Exercise(
        id = "u92_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是什么国籍？",
        targetPinyin = "Tā shì shénme guójí?",
        targetTranslation = "Apa kewarganegaraannya?",
        sentenceWithBlank = "____ 是 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "国籍？:guójí?", "是:shì", "什么:shénme"),
        correctAnswer = "他,国籍？",
        audioToSpeak = "他是什么国籍？"
    ),
    Exercise(
        id = "u92_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小组",
        targetPinyin = "xiǎozǔ",
        targetTranslation = "Kelompok kecil / tim",
        correctAnswer = "Kelompok kecil / tim",
        audioToSpeak = "小组",
        pictureOptions = listOf(
            PictureOption("u92_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u92_s5_p1_opt1_1", "Kelompok kecil / tim", "", R.drawable.art_sport_soccer, true),
            PictureOption("u92_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u92_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u92_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国籍",
        targetPinyin = "guójí",
        targetTranslation = "Kewarganegaraan",
        correctAnswer = "Kewarganegaraan",
        audioToSpeak = "国籍",
        pictureOptions = listOf(
            PictureOption("u92_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u92_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u92_s5_p1_opt2_1", "Kewarganegaraan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u92_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u92_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s5_p1_m3_1", "小组", "xiǎozǔ", "Kelompok kecil / tim"),
            MatchPairItem("u92_s5_p1_m3_2", "国籍", "guójí", "Kewarganegaraan")
        )
    ),

    Exercise(
        id = "u92_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kelompok kecil / tim",
        sentenceWithBlank = "小组 (________)",
        targetHanzi = "小组",
        targetPinyin = "xiǎozǔ",
        correctAnswer = "xiaozu",
        keyboardKeys = listOf("x", "i", "a", "o", "z", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "小组"
    ),

    Exercise(
        id = "u92_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kewarganegaraan",
        sentenceWithBlank = "国籍 (________)",
        targetHanzi = "国籍",
        targetPinyin = "guójí",
        correctAnswer = "guoji",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "国籍"
    ),

    Exercise(
        id = "u92_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 有 三 个 小组。",
        targetPinyin = "Wǒmen yǒu sān ge xiǎozǔ.",
        targetTranslation = "Kami memiliki tiga kelompok kecil.",
        correctAnswer = "Kami memiliki tiga kelompok kecil.",
        audioToSpeak = "我们有三个小组。",
        options = listOf(
            "Kami memiliki tiga kelompok kecil.",
            "Tolong bantu saya menarik pintu hingga terbuka.",
            "Kakak laki-laki pergi bekerja paruh waktu di akhir pekan.",
            "Ayah setiap hari bekerja sangat keras."
        )
    ),

    Exercise(
        id = "u92_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 什么 国籍？",
        targetPinyin = "Tā shì shénme guójí?",
        targetTranslation = "Apa kewarganegaraannya?",
        correctAnswer = "Apa kewarganegaraannya?",
        illustrationRes = 0,
        audioToSpeak = "他是什么国籍？",
        options = listOf(
            "Apa kewarganegaraannya?",
            "Kelompok kami memiliki lima teman sekelas.",
            "Silakan tuliskan kewarganegaraanmu.",
            "Saya semula ingin pergi."
        )
    ),

    Exercise(
        id = "u92_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami memiliki tiga kelompok kecil.",
        targetHanzi = "我们 有 三 个 小组。",
        targetPinyin = "Wǒmen yǒu sān ge xiǎozǔ.",
        wordChips = listOf("我们:Wǒmen", "小组。:xiǎozǔ.", "有:yǒu", "个:ge", "三:sān"),
        correctAnswer = "我们,有,三,个,小组。",
        illustrationRes = 0,
        audioToSpeak = "我们有三个小组。"
    ),

    Exercise(
        id = "u92_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apa kewarganegaraannya?",
        targetHanzi = "他 是 什么 国籍？",
        targetPinyin = "Tā shì shénme guójí?",
        wordChips = listOf("他:Tā", "国籍？:guójí?", "是:shì", "什么:shénme"),
        correctAnswer = "他,是,什么,国籍？",
        audioToSpeak = "他是什么国籍？"
    )
)

val bab92Stage5Part2Exercises = listOf(
    Exercise(
        id = "u92_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国籍",
        targetPinyin = "guójí",
        targetTranslation = "Kewarganegaraan",
        correctAnswer = "Kewarganegaraan",
        audioToSpeak = "国籍",
        pictureOptions = listOf(
            PictureOption("u92_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u92_s5_p2_opt1_1", "Kewarganegaraan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u92_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u92_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u92_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小组",
        targetPinyin = "xiǎozǔ",
        targetTranslation = "Kelompok kecil / tim",
        correctAnswer = "Kelompok kecil / tim",
        audioToSpeak = "小组",
        pictureOptions = listOf(
            PictureOption("u92_s5_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u92_s5_p2_q2_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u92_s5_p2_q2_pc1_opt2", "Kelompok kecil / tim", "", R.drawable.art_sport_soccer, true),
            PictureOption("u92_s5_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u92_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s5_p2_m2_1", "小组", "xiǎozǔ", "Kelompok kecil / tim"),
            MatchPairItem("u92_s5_p2_m2_2", "国籍", "guójí", "Kewarganegaraan")
        )
    ),

    Exercise(
        id = "u92_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kewarganegaraan",
        sentenceWithBlank = "国籍 (________)",
        targetHanzi = "国籍",
        targetPinyin = "guójí",
        correctAnswer = "guoji",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "国籍"
    ),

    Exercise(
        id = "u92_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 小组 有 五 个 同学。",
        targetPinyin = "Wǒmen xiǎozǔ yǒu wǔ ge tóngxué.",
        targetTranslation = "Kelompok kami memiliki lima teman sekelas.",
        correctAnswer = "Kelompok kami memiliki lima teman sekelas.",
        audioToSpeak = "我们小组有五个同学。",
        options = listOf(
            "Kelompok kami memiliki lima teman sekelas.",
            "Kakak laki-laki pergi bekerja paruh waktu di akhir pekan.",
            "Ayah setiap hari bekerja sangat keras.",
            "Semua orang sedang bekerja dengan sungguh-sungguh."
        )
    ),

    Exercise(
        id = "u92_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 写 下 你 的 国籍。",
        targetPinyin = "Qǐng xiě xià nǐ de guójí.",
        targetTranslation = "Silakan tuliskan kewarganegaraanmu.",
        correctAnswer = "Silakan tuliskan kewarganegaraanmu.",
        illustrationRes = 0,
        audioToSpeak = "请写下你的国籍。",
        options = listOf(
            "Silakan tuliskan kewarganegaraanmu.",
            "Kelompok kami memiliki lima teman sekelas.",
            "Saya semula ingin pergi.",
            "Ternyata kamu toh!"
        )
    ),

    Exercise(
        id = "u92_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelompok kami memiliki lima teman sekelas.",
        targetHanzi = "我们 小组 有 五 个 同学。",
        targetPinyin = "Wǒmen xiǎozǔ yǒu wǔ ge tóngxué.",
        wordChips = listOf("小组:xiǎozǔ", "五:wǔ", "同学。:tóngxué.", "我们:Wǒmen", "个:ge", "有:yǒu"),
        correctAnswer = "我们,小组,有,五,个,同学。",
        illustrationRes = 0,
        audioToSpeak = "我们小组有五个同学。"
    ),

    Exercise(
        id = "u92_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan tuliskan kewarganegaraanmu.",
        targetHanzi = "请 写 下 你 的 国籍。",
        targetPinyin = "Qǐng xiě xià nǐ de guójí.",
        wordChips = listOf("的:de", "请:Qǐng", "写:xiě", "国籍。:guójí.", "你:nǐ", "下:xià"),
        correctAnswer = "请,写,下,你,的,国籍。",
        audioToSpeak = "请写下你的国籍。"
    )
)
