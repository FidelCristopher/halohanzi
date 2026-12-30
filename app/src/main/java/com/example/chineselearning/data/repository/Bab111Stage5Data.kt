package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab111Stage5Part1Exercises = listOf(
    Exercise(
        id = "u111_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大妈，您好！",
        targetPinyin = "Dàmā, nín hǎo!",
        targetTranslation = "Halo, Bibi!",
        dialogueSpeakerText = "你好！很高兴见到你。",
        dialogueSpeakerPinyin = "Nǐ hǎo! Hěn gāoxìng jiàndào nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大妈，:Dàmā,", "好！:hǎo!", "您:nín"),
        correctAnswer = "大妈，,您,好！",
        audioToSpeak = "大妈，您好！"
    ),
    Exercise(
        id = "u111_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姥爷喜欢喝茶。",
        targetPinyin = "Lǎoye xǐhuan hē chá.",
        targetTranslation = "Kakek suka minum teh.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("茶。:chá.", "喝:hē", "喜欢:xǐhuan", "姥爷:Lǎoye"),
        correctAnswer = "姥爷,喜欢,喝,茶。",
        audioToSpeak = "姥爷喜欢喝茶。"
    ),
    Exercise(
        id = "u111_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大妈，您好！",
        targetPinyin = "Dàmā, nín hǎo!",
        targetTranslation = "Halo, Bibi!",
        sentenceWithBlank = "____ 您 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大妈，:Dàmā,", "好！:hǎo!", "您:nín", "茶。:chá."),
        correctAnswer = "大妈，,好！",
        audioToSpeak = "大妈，您好！"
    ),
    Exercise(
        id = "u111_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姥爷喜欢喝茶。",
        targetPinyin = "Lǎoye xǐhuan hē chá.",
        targetTranslation = "Kakek suka minum teh.",
        sentenceWithBlank = "____ 喜欢 喝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姥爷:Lǎoye", "茶。:chá.", "喝:hē", "喜欢:xǐhuan"),
        correctAnswer = "姥爷,茶。",
        audioToSpeak = "姥爷喜欢喝茶。"
    ),
    Exercise(
        id = "u111_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大妈",
        targetPinyin = "dàmā",
        targetTranslation = "Bibi / ibu paruh baya",
        correctAnswer = "Bibi / ibu paruh baya",
        audioToSpeak = "大妈",
        pictureOptions = listOf(
            PictureOption("u111_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u111_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u111_s5_p1_opt1_1", "Bibi / ibu paruh baya", "", R.drawable.art_rel_aunt, true),
            PictureOption("u111_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u111_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大爷",
        targetPinyin = "dàye",
        targetTranslation = "Paman / kakek",
        correctAnswer = "Paman / kakek",
        audioToSpeak = "大爷",
        pictureOptions = listOf(
            PictureOption("u111_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u111_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u111_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u111_s5_p1_opt2_1", "Paman / kakek", "", R.drawable.art_fam_grandfather, true)
        )
    ),

    Exercise(
        id = "u111_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姥爷",
        targetPinyin = "lǎoye",
        targetTranslation = "Kakek (pihak ibu)",
        correctAnswer = "Kakek (pihak ibu)",
        audioToSpeak = "姥爷",
        pictureOptions = listOf(
            PictureOption("u111_s5_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u111_s5_p1_q3_pc1_opt4", "Kakek (pihak ibu)", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u111_s5_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u111_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u111_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s5_p1_m3_1", "大妈", "dàmā", "Bibi / ibu paruh baya"),
            MatchPairItem("u111_s5_p1_m3_2", "大爷", "dàye", "Paman / kakek"),
            MatchPairItem("u111_s5_p1_m3_3", "姥爷", "lǎoye", "Kakek (pihak ibu)")
        )
    ),

    Exercise(
        id = "u111_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bibi / ibu paruh baya",
        sentenceWithBlank = "大妈 (________)",
        targetHanzi = "大妈",
        targetPinyin = "dàmā",
        correctAnswer = "dama",
        keyboardKeys = listOf("d", "a", "m", "e", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大妈"
    ),

    Exercise(
        id = "u111_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Paman / kakek",
        sentenceWithBlank = "大爷 (________)",
        targetHanzi = "大爷",
        targetPinyin = "dàye",
        correctAnswer = "daye",
        keyboardKeys = listOf("d", "a", "y", "e", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大爷"
    ),

    Exercise(
        id = "u111_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大妈， 您 好！",
        targetPinyin = "Dàmā, nín hǎo!",
        targetTranslation = "Halo, Bibi!",
        correctAnswer = "Halo, Bibi!",
        audioToSpeak = "大妈，您好！",
        options = listOf(
            "Halo, Bibi!",
            "Sepulang kerja dia membelikan istrinya bunga.",
            "Orang tua sangat menyayangi putra-putrinya.",
            "Anak-anak harus merawat orang tua."
        )
    ),

    Exercise(
        id = "u111_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姥爷 喜欢 喝 茶。",
        targetPinyin = "Lǎoye xǐhuan hē chá.",
        targetTranslation = "Kakek suka minum teh.",
        correctAnswer = "Kakek suka minum teh.",
        illustrationRes = 0,
        audioToSpeak = "姥爷喜欢喝茶。",
        options = listOf(
            "Kakek suka minum teh.",
            "Paman berjalan santai di taman setiap pagi.",
            "Akhir pekan kami menjenguk kakek dan nenek.",
            "Hari ini adalah Hari Perempuan."
        )
    ),

    Exercise(
        id = "u111_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Halo, Bibi!",
        targetHanzi = "大妈， 您 好！",
        targetPinyin = "Dàmā, nín hǎo!",
        wordChips = listOf("大妈，:Dàmā,", "好！:hǎo!", "您:nín"),
        correctAnswer = "大妈，,您,好！",
        illustrationRes = 0,
        audioToSpeak = "大妈，您好！"
    ),

    Exercise(
        id = "u111_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek suka minum teh.",
        targetHanzi = "姥爷 喜欢 喝 茶。",
        targetPinyin = "Lǎoye xǐhuan hē chá.",
        wordChips = listOf("茶。:chá.", "喝:hē", "喜欢:xǐhuan", "姥爷:Lǎoye"),
        correctAnswer = "姥爷,喜欢,喝,茶。",
        audioToSpeak = "姥爷喜欢喝茶。"
    )
)

val bab111Stage5Part2Exercises = listOf(
    Exercise(
        id = "u111_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大爷",
        targetPinyin = "dàye",
        targetTranslation = "Paman / kakek",
        correctAnswer = "Paman / kakek",
        audioToSpeak = "大爷",
        pictureOptions = listOf(
            PictureOption("u111_s5_p2_opt1_1", "Paman / kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u111_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u111_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u111_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u111_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姥爷",
        targetPinyin = "lǎoye",
        targetTranslation = "Kakek (pihak ibu)",
        correctAnswer = "Kakek (pihak ibu)",
        audioToSpeak = "姥爷",
        pictureOptions = listOf(
            PictureOption("u111_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u111_s5_p2_opt2_1", "Kakek (pihak ibu)", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u111_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u111_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u111_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大妈",
        targetPinyin = "dàmā",
        targetTranslation = "Bibi / ibu paruh baya",
        correctAnswer = "Bibi / ibu paruh baya",
        audioToSpeak = "大妈",
        pictureOptions = listOf(
            PictureOption("u111_s5_p2_q3_pc1_opt3", "Bibi / ibu paruh baya", "", R.drawable.art_rel_aunt, true),
            PictureOption("u111_s5_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u111_s5_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u111_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u111_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s5_p2_m3_1", "大妈", "dàmā", "Bibi / ibu paruh baya"),
            MatchPairItem("u111_s5_p2_m3_2", "大爷", "dàye", "Paman / kakek"),
            MatchPairItem("u111_s5_p2_m3_3", "姥爷", "lǎoye", "Kakek (pihak ibu)")
        )
    ),

    Exercise(
        id = "u111_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Paman / kakek",
        sentenceWithBlank = "大爷 (________)",
        targetHanzi = "大爷",
        targetPinyin = "dàye",
        correctAnswer = "daye",
        keyboardKeys = listOf("d", "a", "y", "e", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大爷"
    ),

    Exercise(
        id = "u111_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kakek (pihak ibu)",
        sentenceWithBlank = "姥爷 (________)",
        targetHanzi = "姥爷",
        targetPinyin = "lǎoye",
        correctAnswer = "laoye",
        keyboardKeys = listOf("l", "a", "o", "y", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "姥爷"
    ),

    Exercise(
        id = "u111_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大爷 每天 早上 在 公园 散步。",
        targetPinyin = "Dàye měitiān zǎoshang zài gōngyuán sànbù.",
        targetTranslation = "Paman berjalan santai di taman setiap pagi.",
        correctAnswer = "Paman berjalan santai di taman setiap pagi.",
        audioToSpeak = "大爷每天早上在公园散步。",
        options = listOf(
            "Paman berjalan santai di taman setiap pagi.",
            "Orang tua sangat menyayangi putra-putrinya.",
            "Anak-anak harus merawat orang tua.",
            "Putra-putri nenek bekerja di kota besar."
        )
    ),

    Exercise(
        id = "u111_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我们 看望 姥爷 和 姥姥。",
        targetPinyin = "Zhōumò wǒmen kànwàng lǎoye hé lǎolao.",
        targetTranslation = "Akhir pekan kami menjenguk kakek dan nenek.",
        correctAnswer = "Akhir pekan kami menjenguk kakek dan nenek.",
        illustrationRes = 0,
        audioToSpeak = "周末我们看望姥爷和姥姥。",
        options = listOf(
            "Akhir pekan kami menjenguk kakek dan nenek.",
            "Paman berjalan santai di taman setiap pagi.",
            "Hari ini adalah Hari Perempuan.",
            "Dia adalah anggota tim renang putri."
        )
    ),

    Exercise(
        id = "u111_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paman berjalan santai di taman setiap pagi.",
        targetHanzi = "大爷 每天 早上 在 公园 散步。",
        targetPinyin = "Dàye měitiān zǎoshang zài gōngyuán sànbù.",
        wordChips = listOf("大爷:Dàye", "在:zài", "早上:zǎoshang", "公园:gōngyuán", "散步。:sànbù.", "每天:měitiān"),
        correctAnswer = "大爷,每天,早上,在,公园,散步。",
        illustrationRes = 0,
        audioToSpeak = "大爷每天早上在公园散步。"
    ),

    Exercise(
        id = "u111_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami menjenguk kakek dan nenek.",
        targetHanzi = "周末 我们 看望 姥爷 和 姥姥。",
        targetPinyin = "Zhōumò wǒmen kànwàng lǎoye hé lǎolao.",
        wordChips = listOf("周末:Zhōumò", "姥姥。:lǎolao.", "和:hé", "姥爷:lǎoye", "看望:kànwàng", "我们:wǒmen"),
        correctAnswer = "周末,我们,看望,姥爷,和,姥姥。",
        audioToSpeak = "周末我们看望姥爷和姥姥。"
    )
)
