package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage4Part1Exercises = listOf(
    Exercise(
        id = "u176_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "旅行期间我很开心。",
        targetPinyin = "Lǚxíng qījiān wǒ hěn kāixīn.",
        targetTranslation = "Selama perjalanan saya sangat senang.",
        dialogueSpeakerText = "早晚天气比较凉。",
        dialogueSpeakerPinyin = "Zǎowǎn tiānqì bǐjiào liáng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "开心。:kāixīn.", "旅行:Lǚxíng", "很:hěn", "期间:qījiān"),
        correctAnswer = "旅行,期间,我,很,开心。",
        audioToSpeak = "旅行期间我很开心。"
    ),
    Exercise(
        id = "u176_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早晚天气比较凉。",
        targetPinyin = "Zǎowǎn tiānqì bǐjiào liáng.",
        targetTranslation = "Pagi dan malam cuacanya cukup sejuk.",
        dialogueSpeakerText = "旅行期间我很开心。",
        dialogueSpeakerPinyin = "Lǚxíng qījiān wǒ hěn kāixīn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("比较:bǐjiào", "凉。:liáng.", "天气:tiānqì", "早晚:Zǎowǎn"),
        correctAnswer = "早晚,天气,比较,凉。",
        audioToSpeak = "早晚天气比较凉。"
    ),
    Exercise(
        id = "u176_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "旅行期间我很开心。",
        targetPinyin = "Lǚxíng qījiān wǒ hěn kāixīn.",
        targetTranslation = "Selama perjalanan saya sangat senang.",
        sentenceWithBlank = "____ 期间 我 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("旅行:Lǚxíng", "开心。:kāixīn.", "我:wǒ", "很:hěn"),
        correctAnswer = "旅行,开心。",
        audioToSpeak = "旅行期间我很开心。"
    ),
    Exercise(
        id = "u176_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早晚天气比较凉。",
        targetPinyin = "Zǎowǎn tiānqì bǐjiào liáng.",
        targetTranslation = "Pagi dan malam cuacanya cukup sejuk.",
        sentenceWithBlank = "____ 天气 比较 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早晚:Zǎowǎn", "凉。:liáng.", "比较:bǐjiào", "天气:tiānqì"),
        correctAnswer = "早晚,凉。",
        audioToSpeak = "早晚天气比较凉。"
    ),
    Exercise(
        id = "u176_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期间",
        targetPinyin = "qījiān",
        targetTranslation = "selama, periode",
        correctAnswer = "selama, periode",
        audioToSpeak = "期间",
        pictureOptions = listOf(
            PictureOption("u176_s4_p1_opt1_1", "selama, periode", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u176_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u176_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u176_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时差",
        targetPinyin = "shíchā",
        targetTranslation = "perbedaan waktu, jet lag",
        correctAnswer = "perbedaan waktu, jet lag",
        audioToSpeak = "时差",
        pictureOptions = listOf(
            PictureOption("u176_s4_p1_opt2_1", "perbedaan waktu, jet lag", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u176_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u176_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u176_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早晚",
        targetPinyin = "zǎowǎn",
        targetTranslation = "pagi dan malam",
        correctAnswer = "pagi dan malam",
        audioToSpeak = "早晚",
        pictureOptions = listOf(
            PictureOption("u176_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u176_s4_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u176_s4_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u176_s4_p1_q3_pc1_opt2", "pagi dan malam", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u176_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s4_p1_m3_1", "期间", "qījiān", "selama, periode"),
            MatchPairItem("u176_s4_p1_m3_2", "时差", "shíchā", "perbedaan waktu, jet lag"),
            MatchPairItem("u176_s4_p1_m3_3", "早晚", "zǎowǎn", "pagi dan malam")
        )
    ),

    Exercise(
        id = "u176_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selama, periode",
        sentenceWithBlank = "期间 (________)",
        targetHanzi = "期间",
        targetPinyin = "qījiān",
        correctAnswer = "qijian",
        keyboardKeys = listOf("q", "i", "j", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "期间"
    ),

    Exercise(
        id = "u176_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perbedaan waktu, jet lag",
        sentenceWithBlank = "时差 (________)",
        targetHanzi = "时差",
        targetPinyin = "shíchā",
        correctAnswer = "shicha",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时差"
    ),

    Exercise(
        id = "u176_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "旅行 期间 我 很 开心。",
        targetPinyin = "Lǚxíng qījiān wǒ hěn kāixīn.",
        targetTranslation = "Selama perjalanan saya sangat senang.",
        correctAnswer = "Selama perjalanan saya sangat senang.",
        audioToSpeak = "旅行期间我很开心。",
        options = listOf(
            "Selama perjalanan saya sangat senang.",
            "Ia tinggal di Beijing dalam jangka panjang.",
            "Pada masa itu semua orang sangat giat berusaha.",
            "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus."
        )
    ),

    Exercise(
        id = "u176_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早晚 天气 比较 凉。",
        targetPinyin = "Zǎowǎn tiānqì bǐjiào liáng.",
        targetTranslation = "Pagi dan malam cuacanya cukup sejuk.",
        correctAnswer = "Pagi dan malam cuacanya cukup sejuk.",
        illustrationRes = 0,
        audioToSpeak = "早晚天气比较凉。",
        options = listOf(
            "Pagi dan malam cuacanya cukup sejuk.",
            "Cepat atau lambat kamu akan mengerti hal ini.",
            "Saya mendadak ada urusan.",
            "Kamu boleh datang kapan saja."
        )
    ),

    Exercise(
        id = "u176_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama perjalanan saya sangat senang.",
        targetHanzi = "旅行 期间 我 很 开心。",
        targetPinyin = "Lǚxíng qījiān wǒ hěn kāixīn.",
        wordChips = listOf("我:wǒ", "开心。:kāixīn.", "旅行:Lǚxíng", "很:hěn", "期间:qījiān"),
        correctAnswer = "旅行,期间,我,很,开心。",
        illustrationRes = 0,
        audioToSpeak = "旅行期间我很开心。"
    ),

    Exercise(
        id = "u176_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi dan malam cuacanya cukup sejuk.",
        targetHanzi = "早晚 天气 比较 凉。",
        targetPinyin = "Zǎowǎn tiānqì bǐjiào liáng.",
        wordChips = listOf("比较:bǐjiào", "凉。:liáng.", "天气:tiānqì", "早晚:Zǎowǎn"),
        correctAnswer = "早晚,天气,比较,凉。",
        audioToSpeak = "早晚天气比较凉。"
    )
)

val bab176Stage4Part2Exercises = listOf(
    Exercise(
        id = "u176_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时差",
        targetPinyin = "shíchā",
        targetTranslation = "perbedaan waktu, jet lag",
        correctAnswer = "perbedaan waktu, jet lag",
        audioToSpeak = "时差",
        pictureOptions = listOf(
            PictureOption("u176_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u176_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u176_s4_p2_opt1_1", "perbedaan waktu, jet lag", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u176_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早晚",
        targetPinyin = "zǎowǎn",
        targetTranslation = "pagi dan malam",
        correctAnswer = "pagi dan malam",
        audioToSpeak = "早晚",
        pictureOptions = listOf(
            PictureOption("u176_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u176_s4_p2_opt2_1", "pagi dan malam", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u176_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u176_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期间",
        targetPinyin = "qījiān",
        targetTranslation = "selama, periode",
        correctAnswer = "selama, periode",
        audioToSpeak = "期间",
        pictureOptions = listOf(
            PictureOption("u176_s4_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u176_s4_p2_q3_pc1_opt1", "selama, periode", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s4_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u176_s4_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u176_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s4_p2_m3_1", "期间", "qījiān", "selama, periode"),
            MatchPairItem("u176_s4_p2_m3_2", "时差", "shíchā", "perbedaan waktu, jet lag"),
            MatchPairItem("u176_s4_p2_m3_3", "早晚", "zǎowǎn", "pagi dan malam")
        )
    ),

    Exercise(
        id = "u176_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perbedaan waktu, jet lag",
        sentenceWithBlank = "时差 (________)",
        targetHanzi = "时差",
        targetPinyin = "shíchā",
        correctAnswer = "shicha",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时差"
    ),

    Exercise(
        id = "u176_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi dan malam",
        sentenceWithBlank = "早晚 (________)",
        targetHanzi = "早晚",
        targetPinyin = "zǎowǎn",
        correctAnswer = "zaowan",
        keyboardKeys = listOf("z", "a", "o", "w", "n", "e", "i", "u", "g", "h", "s", "t"),
        audioToSpeak = "早晚"
    ),

    Exercise(
        id = "u176_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两 个 国家 有 时差。",
        targetPinyin = "Zhè liǎng gè guójiā yǒu shíchā.",
        targetTranslation = "Kedua negara ini memiliki perbedaan waktu.",
        correctAnswer = "Kedua negara ini memiliki perbedaan waktu.",
        audioToSpeak = "这两个国家有时差。",
        options = listOf(
            "Kedua negara ini memiliki perbedaan waktu.",
            "Pada masa itu semua orang sangat giat berusaha.",
            "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus.",
            "Selama perjalanan saya sangat senang."
        )
    ),

    Exercise(
        id = "u176_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 早晚 会 明白 这件 事。",
        targetPinyin = "Nǐ zǎowǎn huì míngbai zhèjiàn shì.",
        targetTranslation = "Cepat atau lambat kamu akan mengerti hal ini.",
        correctAnswer = "Cepat atau lambat kamu akan mengerti hal ini.",
        illustrationRes = 0,
        audioToSpeak = "你早晚会明白这件事。",
        options = listOf(
            "Cepat atau lambat kamu akan mengerti hal ini.",
            "Saya mendadak ada urusan.",
            "Kamu boleh datang kapan saja.",
            "Sebelum datang, tolong beri tahu saya sebelumnya."
        )
    ),

    Exercise(
        id = "u176_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua negara ini memiliki perbedaan waktu.",
        targetHanzi = "这 两 个 国家 有 时差。",
        targetPinyin = "Zhè liǎng gè guójiā yǒu shíchā.",
        wordChips = listOf("两:liǎng", "这:Zhè", "个:gè", "时差。:shíchā.", "有:yǒu", "国家:guójiā"),
        correctAnswer = "这,两,个,国家,有,时差。",
        illustrationRes = 0,
        audioToSpeak = "这两个国家有时差。"
    ),

    Exercise(
        id = "u176_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cepat atau lambat kamu akan mengerti hal ini.",
        targetHanzi = "你 早晚 会 明白 这件 事。",
        targetPinyin = "Nǐ zǎowǎn huì míngbai zhèjiàn shì.",
        wordChips = listOf("会:huì", "早晚:zǎowǎn", "这件:zhèjiàn", "事。:shì.", "明白:míngbai", "你:Nǐ"),
        correctAnswer = "你,早晚,会,明白,这件,事。",
        audioToSpeak = "你早晚会明白这件事。"
    )
)
