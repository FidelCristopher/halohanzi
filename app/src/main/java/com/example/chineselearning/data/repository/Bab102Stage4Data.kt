package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage4Part1Exercises = listOf(
    Exercise(
        id = "u102_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请来两份面条。",
        targetPinyin = "Qǐng lái liǎng fèn miàntiáo.",
        targetTranslation = "Tolong pesan dua porsi mi.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "来:lái", "面条。:miàntiáo.", "份:fèn", "两:liǎng"),
        correctAnswer = "请,来,两,份,面条。",
        audioToSpeak = "请来两份面条。"
    ),
    Exercise(
        id = "u102_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我吃了两片面包。",
        targetPinyin = "Wǒ chīle liǎng piàn miànbāo.",
        targetTranslation = "Aku makan dua iris roti.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃了:chīle", "两:liǎng", "面包。:miànbāo.", "片:piàn", "我:Wǒ"),
        correctAnswer = "我,吃了,两,片,面包。",
        audioToSpeak = "我吃了两片面包。"
    ),
    Exercise(
        id = "u102_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请来两份面条。",
        targetPinyin = "Qǐng lái liǎng fèn miàntiáo.",
        targetTranslation = "Tolong pesan dua porsi mi.",
        sentenceWithBlank = "____ 来 两 份 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "面条。:miàntiáo.", "来:lái", "份:fèn"),
        correctAnswer = "请,面条。",
        audioToSpeak = "请来两份面条。"
    ),
    Exercise(
        id = "u102_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我吃了两片面包。",
        targetPinyin = "Wǒ chīle liǎng piàn miànbāo.",
        targetTranslation = "Aku makan dua iris roti.",
        sentenceWithBlank = "____ 吃了 两 片 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "面包。:miànbāo.", "吃了:chīle", "两:liǎng"),
        correctAnswer = "我,面包。",
        audioToSpeak = "我吃了两片面包。"
    ),
    Exercise(
        id = "u102_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "份",
        targetPinyin = "fèn",
        targetTranslation = "Satuan salinan / porsi",
        correctAnswer = "Satuan salinan / porsi",
        audioToSpeak = "份",
        pictureOptions = listOf(
            PictureOption("u102_s4_p1_opt1_1", "Satuan salinan / porsi", "", R.drawable.art_rel_care, true),
            PictureOption("u102_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u102_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u102_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u102_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "片",
        targetPinyin = "piàn",
        targetTranslation = "Irisan / hamparan",
        correctAnswer = "Irisan / hamparan",
        audioToSpeak = "片",
        pictureOptions = listOf(
            PictureOption("u102_s4_p1_opt2_1", "Irisan / hamparan", "", R.drawable.art_rel_couple, true),
            PictureOption("u102_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u102_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u102_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u102_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "座",
        targetPinyin = "zuò",
        targetTranslation = "Satuan gedung",
        correctAnswer = "Satuan gedung",
        audioToSpeak = "座",
        pictureOptions = listOf(
            PictureOption("u102_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u102_s4_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u102_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u102_s4_p1_q3_pc1_opt4", "Satuan gedung", "", R.drawable.art_fam_chair, true)
        )
    ),
    Exercise(
        id = "u102_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s4_p1_m3_1", "份", "fèn", "Satuan salinan / porsi"),
            MatchPairItem("u102_s4_p1_m3_2", "片", "piàn", "Irisan / hamparan"),
            MatchPairItem("u102_s4_p1_m3_3", "座", "zuò", "Satuan gedung")
        )
    ),

    Exercise(
        id = "u102_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan salinan / porsi",
        sentenceWithBlank = "份 (________)",
        targetHanzi = "份",
        targetPinyin = "fèn",
        correctAnswer = "fen",
        keyboardKeys = listOf("f", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "份"
    ),

    Exercise(
        id = "u102_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Irisan / hamparan",
        sentenceWithBlank = "片 (________)",
        targetHanzi = "片",
        targetPinyin = "piàn",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "片"
    ),

    Exercise(
        id = "u102_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 来 两 份 面条。",
        targetPinyin = "Qǐng lái liǎng fèn miàntiáo.",
        targetTranslation = "Tolong pesan dua porsi mi.",
        correctAnswer = "Tolong pesan dua porsi mi.",
        audioToSpeak = "请来两份面条。",
        options = listOf(
            "Tolong pesan dua porsi mi.",
            "Aku pergi ke bank sekali.",
            "Ayo kita makan malam bersama.",
            "Malam ini aku mampir ke supermarket sebentar."
        )
    ),

    Exercise(
        id = "u102_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 吃了 两 片 面包。",
        targetPinyin = "Wǒ chīle liǎng piàn miànbāo.",
        targetTranslation = "Aku makan dua iris roti.",
        correctAnswer = "Aku makan dua iris roti.",
        illustrationRes = 0,
        audioToSpeak = "我吃了两片面包。",
        options = listOf(
            "Aku makan dua iris roti.",
            "Ayah setiap hari membaca selembar koran.",
            "Aku duduk di baris ketiga.",
            "Serangkaian kereta api baru saja lewat."
        )
    ),

    Exercise(
        id = "u102_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong pesan dua porsi mi.",
        targetHanzi = "请 来 两 份 面条。",
        targetPinyin = "Qǐng lái liǎng fèn miàntiáo.",
        wordChips = listOf("请:Qǐng", "来:lái", "面条。:miàntiáo.", "份:fèn", "两:liǎng"),
        correctAnswer = "请,来,两,份,面条。",
        illustrationRes = 0,
        audioToSpeak = "请来两份面条。"
    ),

    Exercise(
        id = "u102_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku makan dua iris roti.",
        targetHanzi = "我 吃了 两 片 面包。",
        targetPinyin = "Wǒ chīle liǎng piàn miànbāo.",
        wordChips = listOf("吃了:chīle", "两:liǎng", "面包。:miànbāo.", "片:piàn", "我:Wǒ"),
        correctAnswer = "我,吃了,两,片,面包。",
        audioToSpeak = "我吃了两片面包。"
    )
)

val bab102Stage4Part2Exercises = listOf(
    Exercise(
        id = "u102_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "片",
        targetPinyin = "piàn",
        targetTranslation = "Irisan / hamparan",
        correctAnswer = "Irisan / hamparan",
        audioToSpeak = "片",
        pictureOptions = listOf(
            PictureOption("u102_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u102_s4_p2_opt1_1", "Irisan / hamparan", "", R.drawable.art_med_healthy, true),
            PictureOption("u102_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u102_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u102_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "座",
        targetPinyin = "zuò",
        targetTranslation = "Satuan gedung",
        correctAnswer = "Satuan gedung",
        audioToSpeak = "座",
        pictureOptions = listOf(
            PictureOption("u102_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u102_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u102_s4_p2_opt2_1", "Satuan gedung", "", R.drawable.art_fam_chair, true),
            PictureOption("u102_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u102_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "份",
        targetPinyin = "fèn",
        targetTranslation = "Satuan salinan / porsi",
        correctAnswer = "Satuan salinan / porsi",
        audioToSpeak = "份",
        pictureOptions = listOf(
            PictureOption("u102_s4_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u102_s4_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u102_s4_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u102_s4_p2_q3_pc1_opt1", "Satuan salinan / porsi", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u102_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s4_p2_m3_1", "份", "fèn", "Satuan salinan / porsi"),
            MatchPairItem("u102_s4_p2_m3_2", "片", "piàn", "Irisan / hamparan"),
            MatchPairItem("u102_s4_p2_m3_3", "座", "zuò", "Satuan gedung")
        )
    ),

    Exercise(
        id = "u102_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Irisan / hamparan",
        sentenceWithBlank = "片 (________)",
        targetHanzi = "片",
        targetPinyin = "piàn",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "片"
    ),

    Exercise(
        id = "u102_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan gedung",
        sentenceWithBlank = "座 (________)",
        targetHanzi = "座",
        targetPinyin = "zuò",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "座"
    ),

    Exercise(
        id = "u102_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 有 一 座 高 山。",
        targetPinyin = "Qiánmiàn yǒu yí zuò gāo shān.",
        targetTranslation = "Di depan ada sebuah gunung yang tinggi.",
        correctAnswer = "Di depan ada sebuah gunung yang tinggi.",
        audioToSpeak = "前面有一座高山。",
        options = listOf(
            "Di depan ada sebuah gunung yang tinggi.",
            "Ayo kita makan malam bersama.",
            "Malam ini aku mampir ke supermarket sebentar.",
            "Tolong pesan dua porsi mi."
        )
    ),

    Exercise(
        id = "u102_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 每天 看 一 份 报纸。",
        targetPinyin = "Bàba měitiān kàn yí fèn bàozhǐ.",
        targetTranslation = "Ayah setiap hari membaca selembar koran.",
        correctAnswer = "Ayah setiap hari membaca selembar koran.",
        illustrationRes = 0,
        audioToSpeak = "爸爸每天看一份报纸。",
        options = listOf(
            "Ayah setiap hari membaca selembar koran.",
            "Aku duduk di baris ketiga.",
            "Serangkaian kereta api baru saja lewat.",
            "Seluruh ruangan sangat bersih."
        )
    ),

    Exercise(
        id = "u102_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan ada sebuah gunung yang tinggi.",
        targetHanzi = "前面 有 一 座 高 山。",
        targetPinyin = "Qiánmiàn yǒu yí zuò gāo shān.",
        wordChips = listOf("前面:Qiánmiàn", "高:gāo", "一:yí", "有:yǒu", "座:zuò", "山。:shān."),
        correctAnswer = "前面,有,一,座,高,山。",
        illustrationRes = 0,
        audioToSpeak = "前面有一座高山。"
    ),

    Exercise(
        id = "u102_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah setiap hari membaca selembar koran.",
        targetHanzi = "爸爸 每天 看 一 份 报纸。",
        targetPinyin = "Bàba měitiān kàn yí fèn bàozhǐ.",
        wordChips = listOf("一:yí", "每天:měitiān", "爸爸:Bàba", "份:fèn", "报纸。:bàozhǐ.", "看:kàn"),
        correctAnswer = "爸爸,每天,看,一,份,报纸。",
        audioToSpeak = "爸爸每天看一份报纸。"
    )
)
