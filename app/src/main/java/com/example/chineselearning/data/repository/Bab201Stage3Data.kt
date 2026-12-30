package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab201Stage3Part1Exercises = listOf(
    Exercise(
        id = "u201_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "邻里之间团结互助让社区更温暖",
        targetPinyin = "Línlǐ zhījiān tuánjié hùzhù ràng shèqū gèng wēnnuǎn",
        targetTranslation = "Gotong royong antartetangga membuat komunitas lebih hangat.",
        dialogueSpeakerText = "志愿者救助了一只受伤的流浪猫",
        dialogueSpeakerPinyin = "Zhìyuànzhě jiùzhù le yì zhī shòushāng de liúlàngmāo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("让:ràng", "之间:zhījiān", "互助:hùzhù", "温暖:wēnnuǎn", "更:gèng", "邻里:Línlǐ", "社区:shèqū", "团结:tuánjié"),
        correctAnswer = "邻里,之间,团结,互助,让,社区,更,温暖",
        audioToSpeak = "邻里之间团结互助让社区更温暖"
    ),
    Exercise(
        id = "u201_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "志愿者救助了一只受伤的流浪猫",
        targetPinyin = "Zhìyuànzhě jiùzhù le yì zhī shòushāng de liúlàngmāo",
        targetTranslation = "Relawan menolong seekor kucing liar yang terluka.",
        dialogueSpeakerText = "邻里之间团结互助让社区更温暖",
        dialogueSpeakerPinyin = "Línlǐ zhījiān tuánjié hùzhù ràng shèqū gèng wēnnuǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("只:zhī", "受伤:shòushāng", "志愿者:Zhìyuànzhě", "救助:jiùzhù", "了:le", "流浪猫:liúlàngmāo", "的:de", "一:yì"),
        correctAnswer = "志愿者,救助,了,一,只,受伤,的,流浪猫",
        audioToSpeak = "志愿者救助了一只受伤的流浪猫"
    ),
    Exercise(
        id = "u201_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "邻里之间团结互助让社区更温暖",
        targetPinyin = "Línlǐ zhījiān tuánjié hùzhù ràng shèqū gèng wēnnuǎn",
        targetTranslation = "Gotong royong antartetangga membuat komunitas lebih hangat.",
        sentenceWithBlank = "____ 之间 团结 互助 让 社区 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("邻里:Línlǐ", "温暖:wēnnuǎn", "让:ràng", "之间:zhījiān"),
        correctAnswer = "邻里,温暖",
        audioToSpeak = "邻里之间团结互助让社区更温暖"
    ),
    Exercise(
        id = "u201_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "志愿者救助了一只受伤的流浪猫",
        targetPinyin = "Zhìyuànzhě jiùzhù le yì zhī shòushāng de liúlàngmāo",
        targetTranslation = "Relawan menolong seekor kucing liar yang terluka.",
        sentenceWithBlank = "____ 救助 了 一 只 受伤 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("志愿者:Zhìyuànzhě", "流浪猫:liúlàngmāo", "只:zhī", "受伤:shòushāng"),
        correctAnswer = "志愿者,流浪猫",
        audioToSpeak = "志愿者救助了一只受伤的流浪猫"
    ),
    Exercise(
        id = "u201_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互助",
        targetPinyin = "hùzhù",
        targetTranslation = "saling membantu",
        correctAnswer = "saling membantu",
        audioToSpeak = "互助",
        pictureOptions = listOf(
            PictureOption("u201_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u201_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u201_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u201_s3_p1_opt1_1", "saling membantu", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u201_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救助",
        targetPinyin = "jiùzhù",
        targetTranslation = "menolong / menyelamatkan",
        correctAnswer = "menolong / menyelamatkan",
        audioToSpeak = "救助",
        pictureOptions = listOf(
            PictureOption("u201_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u201_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u201_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u201_s3_p1_opt2_1", "menolong / menyelamatkan", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u201_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急救",
        targetPinyin = "jíjiù",
        targetTranslation = "pertolongan pertama (P3K)",
        correctAnswer = "pertolongan pertama (P3K)",
        audioToSpeak = "急救",
        pictureOptions = listOf(
            PictureOption("u201_s3_p1_q3_pc1_opt4", "pertolongan pertama (P3K)", "", R.drawable.art_person_dokter, true),
            PictureOption("u201_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u201_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u201_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u201_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s3_p1_m3_1", "互助", "hùzhù", "saling membantu"),
            MatchPairItem("u201_s3_p1_m3_2", "救助", "jiùzhù", "menolong / menyelamatkan"),
            MatchPairItem("u201_s3_p1_m3_3", "急救", "jíjiù", "pertolongan pertama (P3K)")
        )
    ),

    Exercise(
        id = "u201_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saling membantu",
        sentenceWithBlank = "互助 (________)",
        targetHanzi = "互助",
        targetPinyin = "hùzhù",
        correctAnswer = "huzhu",
        keyboardKeys = listOf("h", "u", "z", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "互助"
    ),

    Exercise(
        id = "u201_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menolong / menyelamatkan",
        sentenceWithBlank = "救助 (________)",
        targetHanzi = "救助",
        targetPinyin = "jiùzhù",
        correctAnswer = "jiuzhu",
        keyboardKeys = listOf("j", "i", "u", "z", "h", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "救助"
    ),

    Exercise(
        id = "u201_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "邻里 之间 团结 互助 让 社区 更 温暖",
        targetPinyin = "Línlǐ zhījiān tuánjié hùzhù ràng shèqū gèng wēnnuǎn",
        targetTranslation = "Gotong royong antartetangga membuat komunitas lebih hangat.",
        correctAnswer = "Gotong royong antartetangga membuat komunitas lebih hangat.",
        audioToSpeak = "邻里之间团结互助让社区更温暖",
        options = listOf(
            "Gotong royong antartetangga membuat komunitas lebih hangat.",
            "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
            "Relawan menolong seekor kucing liar yang terluka.",
            "Mempelajari pengetahuan P3K dasar sangat berguna."
        )
    ),

    Exercise(
        id = "u201_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "志愿者 救助 了 一 只 受伤 的 流浪猫",
        targetPinyin = "Zhìyuànzhě jiùzhù le yì zhī shòushāng de liúlàngmāo",
        targetTranslation = "Relawan menolong seekor kucing liar yang terluka.",
        correctAnswer = "Relawan menolong seekor kucing liar yang terluka.",
        illustrationRes = 0,
        audioToSpeak = "志愿者救助了一只受伤的流浪猫",
        options = listOf(
            "Relawan menolong seekor kucing liar yang terluka.",
            "Terima kasih telah membantuku menyelesaikan acara ini.",
            "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
            "Pengenalan suara adalah alat bantu belajar yang bagus."
        )
    ),

    Exercise(
        id = "u201_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gotong royong antartetangga membuat komunitas lebih hangat.",
        targetHanzi = "邻里 之间 团结 互助 让 社区 更 温暖",
        targetPinyin = "Línlǐ zhījiān tuánjié hùzhù ràng shèqū gèng wēnnuǎn",
        wordChips = listOf("让:ràng", "之间:zhījiān", "互助:hùzhù", "温暖:wēnnuǎn", "更:gèng", "邻里:Línlǐ", "社区:shèqū", "团结:tuánjié"),
        correctAnswer = "邻里,之间,团结,互助,让,社区,更,温暖",
        illustrationRes = 0,
        audioToSpeak = "邻里之间团结互助让社区更温暖"
    ),

    Exercise(
        id = "u201_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Relawan menolong seekor kucing liar yang terluka.",
        targetHanzi = "志愿者 救助 了 一 只 受伤 的 流浪猫",
        targetPinyin = "Zhìyuànzhě jiùzhù le yì zhī shòushāng de liúlàngmāo",
        wordChips = listOf("只:zhī", "受伤:shòushāng", "志愿者:Zhìyuànzhě", "救助:jiùzhù", "了:le", "流浪猫:liúlàngmāo", "的:de", "一:yì"),
        correctAnswer = "志愿者,救助,了,一,只,受伤,的,流浪猫",
        audioToSpeak = "志愿者救助了一只受伤的流浪猫"
    )
)

val bab201Stage3Part2Exercises = listOf(
    Exercise(
        id = "u201_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救助",
        targetPinyin = "jiùzhù",
        targetTranslation = "menolong / menyelamatkan",
        correctAnswer = "menolong / menyelamatkan",
        audioToSpeak = "救助",
        pictureOptions = listOf(
            PictureOption("u201_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u201_s3_p2_opt1_1", "menolong / menyelamatkan", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u201_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u201_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急救",
        targetPinyin = "jíjiù",
        targetTranslation = "pertolongan pertama (P3K)",
        correctAnswer = "pertolongan pertama (P3K)",
        audioToSpeak = "急救",
        pictureOptions = listOf(
            PictureOption("u201_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u201_s3_p2_opt2_1", "pertolongan pertama (P3K)", "", R.drawable.art_person_dokter, true),
            PictureOption("u201_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u201_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u201_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互助",
        targetPinyin = "hùzhù",
        targetTranslation = "saling membantu",
        correctAnswer = "saling membantu",
        audioToSpeak = "互助",
        pictureOptions = listOf(
            PictureOption("u201_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u201_s3_p2_q3_pc1_opt2", "saling membantu", "", R.drawable.art_two_friends, true),
            PictureOption("u201_s3_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u201_s3_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u201_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s3_p2_m3_1", "互助", "hùzhù", "saling membantu"),
            MatchPairItem("u201_s3_p2_m3_2", "救助", "jiùzhù", "menolong / menyelamatkan"),
            MatchPairItem("u201_s3_p2_m3_3", "急救", "jíjiù", "pertolongan pertama (P3K)")
        )
    ),

    Exercise(
        id = "u201_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menolong / menyelamatkan",
        sentenceWithBlank = "救助 (________)",
        targetHanzi = "救助",
        targetPinyin = "jiùzhù",
        correctAnswer = "jiuzhu",
        keyboardKeys = listOf("j", "i", "u", "z", "h", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "救助"
    ),

    Exercise(
        id = "u201_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertolongan pertama (P3K)",
        sentenceWithBlank = "急救 (________)",
        targetHanzi = "急救",
        targetPinyin = "jíjiù",
        correctAnswer = "jijiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "急救"
    ),

    Exercise(
        id = "u201_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 基本 的 急救 知识 非常 有用",
        targetPinyin = "Xuéxí jīběn de jíjiù zhīshi fēicháng yǒuyòng",
        targetTranslation = "Mempelajari pengetahuan P3K dasar sangat berguna.",
        correctAnswer = "Mempelajari pengetahuan P3K dasar sangat berguna.",
        audioToSpeak = "学习基本的急救知识非常有用",
        options = listOf(
            "Mempelajari pengetahuan P3K dasar sangat berguna.",
            "Gotong royong antartetangga membuat komunitas lebih hangat.",
            "Relawan menolong seekor kucing liar yang terluka.",
            "Pos pertolongan ini membantu banyak orang yang membutuhkan."
        )
    ),

    Exercise(
        id = "u201_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 救助 站 帮助 了 很多 需要 援助 的 人",
        targetPinyin = "Zhège jiùzhù zhàn bāngzhù le hěnduō xūyào yuánzhù de rén",
        targetTranslation = "Pos pertolongan ini membantu banyak orang yang membutuhkan.",
        correctAnswer = "Pos pertolongan ini membantu banyak orang yang membutuhkan.",
        illustrationRes = 0,
        audioToSpeak = "这个救助站帮助了很多需要援助的人",
        options = listOf(
            "Pos pertolongan ini membantu banyak orang yang membutuhkan.",
            "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
            "Pengenalan suara adalah alat bantu belajar yang bagus.",
            "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri."
        )
    ),

    Exercise(
        id = "u201_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mempelajari pengetahuan P3K dasar sangat berguna.",
        targetHanzi = "学习 基本 的 急救 知识 非常 有用",
        targetPinyin = "Xuéxí jīběn de jíjiù zhīshi fēicháng yǒuyòng",
        wordChips = listOf("知识:zhīshi", "非常:fēicháng", "基本:jīběn", "急救:jíjiù", "学习:Xuéxí", "的:de", "有用:yǒuyòng"),
        correctAnswer = "学习,基本,的,急救,知识,非常,有用",
        illustrationRes = 0,
        audioToSpeak = "学习基本的急救知识非常有用"
    ),

    Exercise(
        id = "u201_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pos pertolongan ini membantu banyak orang yang membutuhkan.",
        targetHanzi = "这个 救助 站 帮助 了 很多 需要 援助 的 人",
        targetPinyin = "Zhège jiùzhù zhàn bāngzhù le hěnduō xūyào yuánzhù de rén",
        wordChips = listOf("站:zhàn", "了:le", "这个:Zhège", "很多:hěnduō", "需要:xūyào", "的:de", "帮助:bāngzhù", "救助:jiùzhù", "援助:yuánzhù", "人:rén"),
        correctAnswer = "这个,救助,站,帮助,了,很多,需要,援助,的,人",
        audioToSpeak = "这个救助站帮助了很多需要援助的人"
    )
)
