package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage6Part1Exercises = listOf(
    Exercise(
        id = "u81_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸下周去出差。",
        targetPinyin = "Bàba xiàzhōu qù chūchāi.",
        targetTranslation = "Ayah minggu depan pergi dinas.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爸爸:Bàba", "下周:xiàzhōu", "出差。:chūchāi.", "去:qù"),
        correctAnswer = "爸爸,下周,去,出差。",
        audioToSpeak = "爸爸下周去出差。"
    ),
    Exercise(
        id = "u81_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "欢迎你的到来！",
        targetPinyin = "Huānyíng nǐde dàolái!",
        targetTranslation = "Selamat datang atas kedatanganmu!",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("欢迎:Huānyíng", "到来！:dàolái!", "你的:nǐde"),
        correctAnswer = "欢迎,你的,到来！",
        audioToSpeak = "欢迎你的到来！"
    ),
    Exercise(
        id = "u81_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸下周去出差。",
        targetPinyin = "Bàba xiàzhōu qù chūchāi.",
        targetTranslation = "Ayah minggu depan pergi dinas.",
        sentenceWithBlank = "____ 下周 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "出差。:chūchāi.", "下周:xiàzhōu", "去:qù"),
        correctAnswer = "爸爸,出差。",
        audioToSpeak = "爸爸下周去出差。"
    ),
    Exercise(
        id = "u81_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "欢迎你的到来！",
        targetPinyin = "Huānyíng nǐde dàolái!",
        targetTranslation = "Selamat datang atas kedatanganmu!",
        sentenceWithBlank = "____ 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("欢迎:Huānyíng", "到来！:dàolái!", "你的:nǐde", "爸爸:Bàba"),
        correctAnswer = "欢迎,到来！",
        audioToSpeak = "欢迎你的到来！"
    ),
    Exercise(
        id = "u81_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出差",
        targetPinyin = "chūchāi",
        targetTranslation = "Perjalanan bisnis",
        correctAnswer = "Perjalanan bisnis",
        audioToSpeak = "出差",
        pictureOptions = listOf(
            PictureOption("u81_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u81_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u81_s6_p1_opt1_1", "Perjalanan bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u81_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u81_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入住",
        targetPinyin = "rùzhù",
        targetTranslation = "Check-in hotel",
        correctAnswer = "Check-in hotel",
        audioToSpeak = "入住",
        pictureOptions = listOf(
            PictureOption("u81_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u81_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u81_s6_p1_opt2_1", "Check-in hotel", "", R.drawable.art_tour_hotel, true),
            PictureOption("u81_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u81_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到来",
        targetPinyin = "dàolái",
        targetTranslation = "Tiba / kedatangan",
        correctAnswer = "Tiba / kedatangan",
        audioToSpeak = "到来",
        pictureOptions = listOf(
            PictureOption("u81_s6_p1_q3_pc1_opt2", "Tiba / kedatangan", "", R.drawable.art_rel_care, true),
            PictureOption("u81_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u81_s6_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u81_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u81_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s6_p1_m3_1", "出差", "chūchāi", "Perjalanan bisnis"),
            MatchPairItem("u81_s6_p1_m3_2", "入住", "rùzhù", "Check-in hotel"),
            MatchPairItem("u81_s6_p1_m3_3", "到来", "dàolái", "Tiba / kedatangan")
        )
    ),

    Exercise(
        id = "u81_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perjalanan bisnis",
        sentenceWithBlank = "出差 (________)",
        targetHanzi = "出差",
        targetPinyin = "chūchāi",
        correctAnswer = "chuchai",
        keyboardKeys = listOf("c", "h", "u", "a", "i", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "出差"
    ),

    Exercise(
        id = "u81_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Check-in hotel",
        sentenceWithBlank = "入住 (________)",
        targetHanzi = "入住",
        targetPinyin = "rùzhù",
        correctAnswer = "ruzhu",
        keyboardKeys = listOf("r", "u", "z", "h", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "入住"
    ),

    Exercise(
        id = "u81_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 下周 去 出差。",
        targetPinyin = "Bàba xiàzhōu qù chūchāi.",
        targetTranslation = "Ayah minggu depan pergi dinas.",
        correctAnswer = "Ayah minggu depan pergi dinas.",
        audioToSpeak = "爸爸下周去出差。",
        options = listOf(
            "Ayah minggu depan pergi dinas.",
            "Saya perlu transit pesawat di Hong Kong.",
            "Permisi, penerbangan ini lepas landas jam berapa?",
            "Penerbangan kita akan mendarat sepuluh menit lagi."
        )
    ),

    Exercise(
        id = "u81_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "欢迎 你的 到来！",
        targetPinyin = "Huānyíng nǐde dàolái!",
        targetTranslation = "Selamat datang atas kedatanganmu!",
        correctAnswer = "Selamat datang atas kedatanganmu!",
        illustrationRes = 0,
        audioToSpeak = "欢迎你的到来！",
        options = listOf(
            "Selamat datang atas kedatanganmu!",
            "Ayah minggu depan pergi dinas.",
            "Kita bisa check-in hotel jam dua siang.",
            "Kedatangan musim semi membuat semua orang sangat senang."
        )
    ),

    Exercise(
        id = "u81_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah minggu depan pergi dinas.",
        targetHanzi = "爸爸 下周 去 出差。",
        targetPinyin = "Bàba xiàzhōu qù chūchāi.",
        wordChips = listOf("爸爸:Bàba", "下周:xiàzhōu", "出差。:chūchāi.", "去:qù"),
        correctAnswer = "爸爸,下周,去,出差。",
        illustrationRes = 0,
        audioToSpeak = "爸爸下周去出差。"
    ),

    Exercise(
        id = "u81_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat datang atas kedatanganmu!",
        targetHanzi = "欢迎 你的 到来！",
        targetPinyin = "Huānyíng nǐde dàolái!",
        wordChips = listOf("欢迎:Huānyíng", "到来！:dàolái!", "你的:nǐde"),
        correctAnswer = "欢迎,你的,到来！",
        audioToSpeak = "欢迎你的到来！"
    )
)

val bab81Stage6Part2Exercises = listOf(
    Exercise(
        id = "u81_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入住",
        targetPinyin = "rùzhù",
        targetTranslation = "Check-in hotel",
        correctAnswer = "Check-in hotel",
        audioToSpeak = "入住",
        pictureOptions = listOf(
            PictureOption("u81_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u81_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u81_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u81_s6_p2_opt1_1", "Check-in hotel", "", R.drawable.art_tour_hotel, true)
        )
    ),

    Exercise(
        id = "u81_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到来",
        targetPinyin = "dàolái",
        targetTranslation = "Tiba / kedatangan",
        correctAnswer = "Tiba / kedatangan",
        audioToSpeak = "到来",
        pictureOptions = listOf(
            PictureOption("u81_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u81_s6_p2_opt2_1", "Tiba / kedatangan", "", R.drawable.art_rel_care, true),
            PictureOption("u81_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u81_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u81_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出差",
        targetPinyin = "chūchāi",
        targetTranslation = "Perjalanan bisnis",
        correctAnswer = "Perjalanan bisnis",
        audioToSpeak = "出差",
        pictureOptions = listOf(
            PictureOption("u81_s6_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u81_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u81_s6_p2_q3_pc1_opt4", "Perjalanan bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u81_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u81_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s6_p2_m3_1", "出差", "chūchāi", "Perjalanan bisnis"),
            MatchPairItem("u81_s6_p2_m3_2", "入住", "rùzhù", "Check-in hotel"),
            MatchPairItem("u81_s6_p2_m3_3", "到来", "dàolái", "Tiba / kedatangan")
        )
    ),

    Exercise(
        id = "u81_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Check-in hotel",
        sentenceWithBlank = "入住 (________)",
        targetHanzi = "入住",
        targetPinyin = "rùzhù",
        correctAnswer = "ruzhu",
        keyboardKeys = listOf("r", "u", "z", "h", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "入住"
    ),

    Exercise(
        id = "u81_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tiba / kedatangan",
        sentenceWithBlank = "到来 (________)",
        targetHanzi = "到来",
        targetPinyin = "dàolái",
        correctAnswer = "daolai",
        keyboardKeys = listOf("d", "a", "o", "l", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "到来"
    ),

    Exercise(
        id = "u81_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 下午 两点 可以 入住 酒店。",
        targetPinyin = "Wǒmen xiàwǔ liǎngdiǎn kěyǐ rùzhù jiǔdiàn.",
        targetTranslation = "Kita bisa check-in hotel jam dua siang.",
        correctAnswer = "Kita bisa check-in hotel jam dua siang.",
        audioToSpeak = "我们下午两点可以入住酒店。",
        options = listOf(
            "Kita bisa check-in hotel jam dua siang.",
            "Permisi, penerbangan ini lepas landas jam berapa?",
            "Penerbangan kita akan mendarat sepuluh menit lagi.",
            "Rapat ditunda satu jam."
        )
    ),

    Exercise(
        id = "u81_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 的 到来 让 大家 很开心。",
        targetPinyin = "Chūntiān de dàolái ràng dàjiā hěnkāixīn.",
        targetTranslation = "Kedatangan musim semi membuat semua orang sangat senang.",
        correctAnswer = "Kedatangan musim semi membuat semua orang sangat senang.",
        illustrationRes = 0,
        audioToSpeak = "春天的到来让大家很开心。",
        options = listOf(
            "Kedatangan musim semi membuat semua orang sangat senang.",
            "Selamat datang atas kedatanganmu!",
            "Kita bisa check-in hotel jam dua siang.",
            "Saya pergi mengambil bagasi."
        )
    ),

    Exercise(
        id = "u81_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita bisa check-in hotel jam dua siang.",
        targetHanzi = "我们 下午 两点 可以 入住 酒店。",
        targetPinyin = "Wǒmen xiàwǔ liǎngdiǎn kěyǐ rùzhù jiǔdiàn.",
        wordChips = listOf("入住:rùzhù", "我们:Wǒmen", "两点:liǎngdiǎn", "下午:xiàwǔ", "酒店。:jiǔdiàn.", "可以:kěyǐ"),
        correctAnswer = "我们,下午,两点,可以,入住,酒店。",
        illustrationRes = 0,
        audioToSpeak = "我们下午两点可以入住酒店。"
    ),

    Exercise(
        id = "u81_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedatangan musim semi membuat semua orang sangat senang.",
        targetHanzi = "春天 的 到来 让 大家 很开心。",
        targetPinyin = "Chūntiān de dàolái ràng dàjiā hěnkāixīn.",
        wordChips = listOf("大家:dàjiā", "很开心。:hěnkāixīn.", "让:ràng", "春天:Chūntiān", "到来:dàolái", "的:de"),
        correctAnswer = "春天,的,到来,让,大家,很开心。",
        audioToSpeak = "春天的到来让大家很开心。"
    )
)
