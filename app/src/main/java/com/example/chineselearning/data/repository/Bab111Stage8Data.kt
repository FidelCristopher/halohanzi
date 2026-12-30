package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab111Stage8Part1Exercises = listOf(
    Exercise(
        id = "u111_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢集邮票。",
        targetPinyin = "Wǒ xǐhuan jí yóupiào.",
        targetTranslation = "Aku suka mengoleksi perangko.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("集:jí", "邮票。:yóupiào.", "喜欢:xǐhuan", "我:Wǒ"),
        correctAnswer = "我,喜欢,集,邮票。",
        audioToSpeak = "我喜欢集邮票。"
    ),
    Exercise(
        id = "u111_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请写这个字母。",
        targetPinyin = "Qǐng xiě zhè ge zìmǔ.",
        targetTranslation = "Tolong tulis huruf ini.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("字母。:zìmǔ.", "请:Qǐng", "个:ge", "写:xiě", "这:zhè"),
        correctAnswer = "请,写,这,个,字母。",
        audioToSpeak = "请写这个字母。"
    ),
    Exercise(
        id = "u111_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢集邮票。",
        targetPinyin = "Wǒ xǐhuan jí yóupiào.",
        targetTranslation = "Aku suka mengoleksi perangko.",
        sentenceWithBlank = "____ 喜欢 集 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "邮票。:yóupiào.", "集:jí", "喜欢:xǐhuan"),
        correctAnswer = "我,邮票。",
        audioToSpeak = "我喜欢集邮票。"
    ),
    Exercise(
        id = "u111_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请写这个字母。",
        targetPinyin = "Qǐng xiě zhè ge zìmǔ.",
        targetTranslation = "Tolong tulis huruf ini.",
        sentenceWithBlank = "____ 写 这 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "字母。:zìmǔ.", "个:ge", "写:xiě"),
        correctAnswer = "请,字母。",
        audioToSpeak = "请写这个字母。"
    ),
    Exercise(
        id = "u111_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮票",
        targetPinyin = "yóupiào",
        targetTranslation = "Perangko",
        correctAnswer = "Perangko",
        audioToSpeak = "邮票",
        pictureOptions = listOf(
            PictureOption("u111_s8_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u111_s8_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u111_s8_p1_opt1_1", "Perangko", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u111_s8_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u111_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "字母",
        targetPinyin = "zìmǔ",
        targetTranslation = "Huruf alfabet",
        correctAnswer = "Huruf alfabet",
        audioToSpeak = "字母",
        pictureOptions = listOf(
            PictureOption("u111_s8_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u111_s8_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u111_s8_p1_opt2_1", "Huruf alfabet", "", R.drawable.art_rel_aunt, true),
            PictureOption("u111_s8_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u111_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s8_p1_m3_1", "邮票", "yóupiào", "Perangko"),
            MatchPairItem("u111_s8_p1_m3_2", "字母", "zìmǔ", "Huruf alfabet")
        )
    ),

    Exercise(
        id = "u111_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perangko",
        sentenceWithBlank = "邮票 (________)",
        targetHanzi = "邮票",
        targetPinyin = "yóupiào",
        correctAnswer = "youpiao",
        keyboardKeys = listOf("y", "o", "u", "p", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "邮票"
    ),

    Exercise(
        id = "u111_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Huruf alfabet",
        sentenceWithBlank = "字母 (________)",
        targetHanzi = "字母",
        targetPinyin = "zìmǔ",
        correctAnswer = "zimu",
        keyboardKeys = listOf("z", "i", "m", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "字母"
    ),

    Exercise(
        id = "u111_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 集 邮票。",
        targetPinyin = "Wǒ xǐhuan jí yóupiào.",
        targetTranslation = "Aku suka mengoleksi perangko.",
        correctAnswer = "Aku suka mengoleksi perangko.",
        audioToSpeak = "我喜欢集邮票。",
        options = listOf(
            "Aku suka mengoleksi perangko.",
            "Kakek suka minum teh.",
            "Paman berjalan santai di taman setiap pagi.",
            "Akhir pekan kami menjenguk kakek dan nenek."
        )
    ),

    Exercise(
        id = "u111_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 写 这 个 字母。",
        targetPinyin = "Qǐng xiě zhè ge zìmǔ.",
        targetTranslation = "Tolong tulis huruf ini.",
        correctAnswer = "Tolong tulis huruf ini.",
        illustrationRes = 0,
        audioToSpeak = "请写这个字母。",
        options = listOf(
            "Tolong tulis huruf ini.",
            "Kemeja putih dipadukan celana hitam sangat bagus.",
            "Barang yang dibeli online akan diantar besok.",
            "Aku suka mengoleksi perangko."
        )
    ),

    Exercise(
        id = "u111_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku suka mengoleksi perangko.",
        targetHanzi = "我 喜欢 集 邮票。",
        targetPinyin = "Wǒ xǐhuan jí yóupiào.",
        wordChips = listOf("集:jí", "邮票。:yóupiào.", "喜欢:xǐhuan", "我:Wǒ"),
        correctAnswer = "我,喜欢,集,邮票。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢集邮票。"
    ),

    Exercise(
        id = "u111_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tulis huruf ini.",
        targetHanzi = "请 写 这 个 字母。",
        targetPinyin = "Qǐng xiě zhè ge zìmǔ.",
        wordChips = listOf("字母。:zìmǔ.", "请:Qǐng", "个:ge", "写:xiě", "这:zhè"),
        correctAnswer = "请,写,这,个,字母。",
        audioToSpeak = "请写这个字母。"
    )
)

val bab111Stage8Part2Exercises = listOf(
    Exercise(
        id = "u111_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "字母",
        targetPinyin = "zìmǔ",
        targetTranslation = "Huruf alfabet",
        correctAnswer = "Huruf alfabet",
        audioToSpeak = "字母",
        pictureOptions = listOf(
            PictureOption("u111_s8_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u111_s8_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u111_s8_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u111_s8_p2_opt1_1", "Huruf alfabet", "", R.drawable.art_rel_aunt, true)
        )
    ),

    Exercise(
        id = "u111_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮票",
        targetPinyin = "yóupiào",
        targetTranslation = "Perangko",
        correctAnswer = "Perangko",
        audioToSpeak = "邮票",
        pictureOptions = listOf(
            PictureOption("u111_s8_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u111_s8_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u111_s8_p2_q2_pc1_opt1", "Perangko", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u111_s8_p2_q2_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u111_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s8_p2_m2_1", "邮票", "yóupiào", "Perangko"),
            MatchPairItem("u111_s8_p2_m2_2", "字母", "zìmǔ", "Huruf alfabet")
        )
    ),

    Exercise(
        id = "u111_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Huruf alfabet",
        sentenceWithBlank = "字母 (________)",
        targetHanzi = "字母",
        targetPinyin = "zìmǔ",
        correctAnswer = "zimu",
        keyboardKeys = listOf("z", "i", "m", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "字母"
    ),

    Exercise(
        id = "u111_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 收集 了 很多 漂亮 邮票。",
        targetPinyin = "Yéye shōují le hěnduō piàoliang yóupiào.",
        targetTranslation = "Kakek mengoleksi banyak perangko yang indah.",
        correctAnswer = "Kakek mengoleksi banyak perangko yang indah.",
        audioToSpeak = "爷爷收集了很多漂亮邮票。",
        options = listOf(
            "Kakek mengoleksi banyak perangko yang indah.",
            "Paman berjalan santai di taman setiap pagi.",
            "Akhir pekan kami menjenguk kakek dan nenek.",
            "Hari ini adalah Hari Perempuan."
        )
    ),

    Exercise(
        id = "u111_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "英文 一共 有 二十六 个 字母。",
        targetPinyin = "Yīngwén yīgòng yǒu èrshíliù ge zìmǔ.",
        targetTranslation = "Bahasa Inggris seluruhnya memiliki dua puluh enam huruf.",
        correctAnswer = "Bahasa Inggris seluruhnya memiliki dua puluh enam huruf.",
        illustrationRes = 0,
        audioToSpeak = "英文一共有二十六个字母。",
        options = listOf(
            "Bahasa Inggris seluruhnya memiliki dua puluh enam huruf.",
            "Barang yang dibeli online akan diantar besok.",
            "Aku suka mengoleksi perangko.",
            "Tolong tulis huruf ini."
        )
    ),

    Exercise(
        id = "u111_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek mengoleksi banyak perangko yang indah.",
        targetHanzi = "爷爷 收集 了 很多 漂亮 邮票。",
        targetPinyin = "Yéye shōují le hěnduō piàoliang yóupiào.",
        wordChips = listOf("收集:shōují", "邮票。:yóupiào.", "爷爷:Yéye", "漂亮:piàoliang", "了:le", "很多:hěnduō"),
        correctAnswer = "爷爷,收集,了,很多,漂亮,邮票。",
        illustrationRes = 0,
        audioToSpeak = "爷爷收集了很多漂亮邮票。"
    ),

    Exercise(
        id = "u111_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa Inggris seluruhnya memiliki dua puluh enam huruf.",
        targetHanzi = "英文 一共 有 二十六 个 字母。",
        targetPinyin = "Yīngwén yīgòng yǒu èrshíliù ge zìmǔ.",
        wordChips = listOf("英文:Yīngwén", "字母。:zìmǔ.", "一共:yīgòng", "有:yǒu", "个:ge", "二十六:èrshíliù"),
        correctAnswer = "英文,一共,有,二十六,个,字母。",
        audioToSpeak = "英文一共有二十六个字母。"
    )
)
