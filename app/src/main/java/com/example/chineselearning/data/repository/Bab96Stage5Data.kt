package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage5Part1Exercises = listOf(
    Exercise(
        id = "u96_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸在家办公。",
        targetPinyin = "Bàba zài jiā bàngōng.",
        targetTranslation = "Ayah bekerja dari rumah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "办公。:bàngōng.", "爸爸:Bàba", "家:jiā"),
        correctAnswer = "爸爸,在,家,办公。",
        audioToSpeak = "爸爸在家办公。"
    ),
    Exercise(
        id = "u96_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我吃早餐了。",
        targetPinyin = "Wǒ chī zǎocān le.",
        targetTranslation = "Aku sudah makan sarapan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "吃:chī", "我:Wǒ", "早餐:zǎocān"),
        correctAnswer = "我,吃,早餐,了。",
        audioToSpeak = "我吃早餐了。"
    ),
    Exercise(
        id = "u96_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸在家办公。",
        targetPinyin = "Bàba zài jiā bàngōng.",
        targetTranslation = "Ayah bekerja dari rumah.",
        sentenceWithBlank = "____ 在 家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "办公。:bàngōng.", "在:zài", "家:jiā"),
        correctAnswer = "爸爸,办公。",
        audioToSpeak = "爸爸在家办公。"
    ),
    Exercise(
        id = "u96_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我吃早餐了。",
        targetPinyin = "Wǒ chī zǎocān le.",
        targetTranslation = "Aku sudah makan sarapan.",
        sentenceWithBlank = "____ 吃 早餐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "吃:chī", "早餐:zǎocān"),
        correctAnswer = "我,了。",
        audioToSpeak = "我吃早餐了。"
    ),
    Exercise(
        id = "u96_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公",
        targetPinyin = "bàngōng",
        targetTranslation = "Bekerja di kantor",
        correctAnswer = "Bekerja di kantor",
        audioToSpeak = "办公",
        pictureOptions = listOf(
            PictureOption("u96_s5_p1_opt1_1", "Bekerja di kantor", "", R.drawable.art_work_office, true),
            PictureOption("u96_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u96_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u96_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u96_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早餐",
        targetPinyin = "zǎocān",
        targetTranslation = "Sarapan",
        correctAnswer = "Sarapan",
        audioToSpeak = "早餐",
        pictureOptions = listOf(
            PictureOption("u96_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u96_s5_p1_opt2_1", "Sarapan", "", R.drawable.art_time_clock, true),
            PictureOption("u96_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u96_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u96_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剩",
        targetPinyin = "shèng",
        targetTranslation = "Tersisa",
        correctAnswer = "Tersisa",
        audioToSpeak = "剩",
        pictureOptions = listOf(
            PictureOption("u96_s5_p1_q3_pc1_opt1", "Tersisa", "", R.drawable.art_edu_study, true),
            PictureOption("u96_s5_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u96_s5_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u96_s5_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u96_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s5_p1_m3_1", "办公", "bàngōng", "Bekerja di kantor"),
            MatchPairItem("u96_s5_p1_m3_2", "早餐", "zǎocān", "Sarapan"),
            MatchPairItem("u96_s5_p1_m3_3", "剩", "shèng", "Tersisa")
        )
    ),

    Exercise(
        id = "u96_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bekerja di kantor",
        sentenceWithBlank = "办公 (________)",
        targetHanzi = "办公",
        targetPinyin = "bàngōng",
        correctAnswer = "bangong",
        keyboardKeys = listOf("b", "a", "n", "g", "o", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "办公"
    ),

    Exercise(
        id = "u96_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sarapan",
        sentenceWithBlank = "早餐 (________)",
        targetHanzi = "早餐",
        targetPinyin = "zǎocān",
        correctAnswer = "zaocan",
        keyboardKeys = listOf("z", "a", "o", "c", "n", "e", "i", "u", "g", "h", "s", "t"),
        audioToSpeak = "早餐"
    ),

    Exercise(
        id = "u96_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 在 家 办公。",
        targetPinyin = "Bàba zài jiā bàngōng.",
        targetTranslation = "Ayah bekerja dari rumah.",
        correctAnswer = "Ayah bekerja dari rumah.",
        audioToSpeak = "爸爸在家办公。",
        options = listOf(
            "Ayah bekerja dari rumah.",
            "Jawaban ini sangat tepat, tidak ada masalah.",
            "Kamu datang tepat sekali!",
            "Sampai jumpa sekitar pukul delapan."
        )
    ),

    Exercise(
        id = "u96_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 吃 早餐 了。",
        targetPinyin = "Wǒ chī zǎocān le.",
        targetTranslation = "Aku sudah makan sarapan.",
        correctAnswer = "Aku sudah makan sarapan.",
        illustrationRes = 0,
        audioToSpeak = "我吃早餐了。",
        options = listOf(
            "Aku sudah makan sarapan.",
            "Di atas meja hanya tersisa satu buah apel.",
            "Setelah selesai sarapan aku pergi bekerja.",
            "Di sini ada banyak sekali orang."
        )
    ),

    Exercise(
        id = "u96_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah bekerja dari rumah.",
        targetHanzi = "爸爸 在 家 办公。",
        targetPinyin = "Bàba zài jiā bàngōng.",
        wordChips = listOf("在:zài", "办公。:bàngōng.", "爸爸:Bàba", "家:jiā"),
        correctAnswer = "爸爸,在,家,办公。",
        illustrationRes = 0,
        audioToSpeak = "爸爸在家办公。"
    ),

    Exercise(
        id = "u96_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sudah makan sarapan.",
        targetHanzi = "我 吃 早餐 了。",
        targetPinyin = "Wǒ chī zǎocān le.",
        wordChips = listOf("了。:le.", "吃:chī", "我:Wǒ", "早餐:zǎocān"),
        correctAnswer = "我,吃,早餐,了。",
        audioToSpeak = "我吃早餐了。"
    )
)

val bab96Stage5Part2Exercises = listOf(
    Exercise(
        id = "u96_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早餐",
        targetPinyin = "zǎocān",
        targetTranslation = "Sarapan",
        correctAnswer = "Sarapan",
        audioToSpeak = "早餐",
        pictureOptions = listOf(
            PictureOption("u96_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u96_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u96_s5_p2_opt1_1", "Sarapan", "", R.drawable.art_time_clock, true),
            PictureOption("u96_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u96_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剩",
        targetPinyin = "shèng",
        targetTranslation = "Tersisa",
        correctAnswer = "Tersisa",
        audioToSpeak = "剩",
        pictureOptions = listOf(
            PictureOption("u96_s5_p2_opt2_1", "Tersisa", "", R.drawable.art_edu_study, true),
            PictureOption("u96_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u96_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u96_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u96_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公",
        targetPinyin = "bàngōng",
        targetTranslation = "Bekerja di kantor",
        correctAnswer = "Bekerja di kantor",
        audioToSpeak = "办公",
        pictureOptions = listOf(
            PictureOption("u96_s5_p2_q3_pc1_opt1", "Bekerja di kantor", "", R.drawable.art_work_office, true),
            PictureOption("u96_s5_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u96_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u96_s5_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u96_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s5_p2_m3_1", "办公", "bàngōng", "Bekerja di kantor"),
            MatchPairItem("u96_s5_p2_m3_2", "早餐", "zǎocān", "Sarapan"),
            MatchPairItem("u96_s5_p2_m3_3", "剩", "shèng", "Tersisa")
        )
    ),

    Exercise(
        id = "u96_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sarapan",
        sentenceWithBlank = "早餐 (________)",
        targetHanzi = "早餐",
        targetPinyin = "zǎocān",
        correctAnswer = "zaocan",
        keyboardKeys = listOf("z", "a", "o", "c", "n", "e", "i", "u", "g", "h", "s", "t"),
        audioToSpeak = "早餐"
    ),

    Exercise(
        id = "u96_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tersisa",
        sentenceWithBlank = "剩 (________)",
        targetHanzi = "剩",
        targetPinyin = "shèng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "剩"
    ),

    Exercise(
        id = "u96_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 上 只 剩 一个 苹果。",
        targetPinyin = "Zhuōzi shàng zhǐ shèng yígè píngguǒ.",
        targetTranslation = "Di atas meja hanya tersisa satu buah apel.",
        correctAnswer = "Di atas meja hanya tersisa satu buah apel.",
        audioToSpeak = "桌子上只剩一个苹果。",
        options = listOf(
            "Di atas meja hanya tersisa satu buah apel.",
            "Kamu datang tepat sekali!",
            "Sampai jumpa sekitar pukul delapan.",
            "Sekarang sudah abad ke-21."
        )
    ),

    Exercise(
        id = "u96_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃 完 早餐 我 去 办公。",
        targetPinyin = "Chī wán zǎocān wǒ qù bàngōng.",
        targetTranslation = "Setelah selesai sarapan aku pergi bekerja.",
        correctAnswer = "Setelah selesai sarapan aku pergi bekerja.",
        illustrationRes = 0,
        audioToSpeak = "吃完早餐我去办公。",
        options = listOf(
            "Setelah selesai sarapan aku pergi bekerja.",
            "Di atas meja hanya tersisa satu buah apel.",
            "Di sini ada banyak sekali orang.",
            "Kami berdua adalah teman."
        )
    ),

    Exercise(
        id = "u96_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas meja hanya tersisa satu buah apel.",
        targetHanzi = "桌子 上 只 剩 一个 苹果。",
        targetPinyin = "Zhuōzi shàng zhǐ shèng yígè píngguǒ.",
        wordChips = listOf("一个:yígè", "桌子:Zhuōzi", "苹果。:píngguǒ.", "只:zhǐ", "剩:shèng", "上:shàng"),
        correctAnswer = "桌子,上,只,剩,一个,苹果。",
        illustrationRes = 0,
        audioToSpeak = "桌子上只剩一个苹果。"
    ),

    Exercise(
        id = "u96_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah selesai sarapan aku pergi bekerja.",
        targetHanzi = "吃 完 早餐 我 去 办公。",
        targetPinyin = "Chī wán zǎocān wǒ qù bàngōng.",
        wordChips = listOf("去:qù", "办公。:bàngōng.", "我:wǒ", "早餐:zǎocān", "完:wán", "吃:Chī"),
        correctAnswer = "吃,完,早餐,我,去,办公。",
        audioToSpeak = "吃完早餐我去办公。"
    )
)
