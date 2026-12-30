package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 21 - Stage 5: Naik ke Sana & Turun ke Sini
 * Kosakata: 上去 (shàngqù), 下来 (xiàlái)
 */

val bab21Stage5Part1Exercises = listOf(
    Exercise(
        id = "u21_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们坐电梯上去吧",
        targetPinyin = "Wǒmen zuò diàntī shàngqù ba",
        targetTranslation = "Kita naik lift ke atas yuk.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上去:shàngqù", "吧:ba", "坐:zuò", "我们:Wǒmen", "电梯:diàntī"),
        correctAnswer = "我们,坐,电梯,上去,吧",
        audioToSpeak = "我们坐电梯上去吧。"
    ),
    Exercise(
        id = "u21_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快下来吃早饭了",
        targetPinyin = "Kuài xiàlái chī zǎofàn le",
        targetTranslation = "Cepat turun ke sini sarapan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早饭:zǎofàn", "了:le", "吃:chī", "快:Kuài", "下来:xiàlái"),
        correctAnswer = "快,下来,吃,早饭,了",
        audioToSpeak = "快下来吃早饭了。"
    ),
    Exercise(
        id = "u21_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们坐电梯上去吧",
        targetPinyin = "Wǒmen zuò diàntī shàngqù ba",
        targetTranslation = "Kita naik lift ke atas yuk.",
        sentenceWithBlank = "____ 坐 电梯 上去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吧:ba", "上去:shàngqù", "坐:zuò"),
        correctAnswer = "我们,吧",
        audioToSpeak = "我们坐电梯上去吧。"
    ),
    Exercise(
        id = "u21_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快下来吃早饭了",
        targetPinyin = "Kuài xiàlái chī zǎofàn le",
        targetTranslation = "Cepat turun ke sini sarapan.",
        sentenceWithBlank = "____ 下来 吃 早饭 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "了:le", "早饭:zǎofàn", "吃:chī"),
        correctAnswer = "快,了",
        audioToSpeak = "快下来吃早饭了。"
    ),
    Exercise(
        id = "u21_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上去",
        targetPinyin = "shàngqù",
        targetTranslation = "naik ke sana",
        correctAnswer = "naik ke sana",
        audioToSpeak = "上去",
        pictureOptions = listOf(
            PictureOption("u21_s5_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u21_s5_p1_p1_1", "naik ke sana", "", R.drawable.art_pos_up, true),
            PictureOption("u21_s5_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u21_s5_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u21_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下来",
        targetPinyin = "xiàlái",
        targetTranslation = "turun ke sini",
        correctAnswer = "turun ke sini",
        audioToSpeak = "下来",
        pictureOptions = listOf(
            PictureOption("u21_s5_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u21_s5_p1_p2_1", "turun ke sini", "", R.drawable.art_pos_down, true),
            PictureOption("u21_s5_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u21_s5_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u21_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s5_p1_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u21_s5_p1_q3_pc1_opt2", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s5_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u21_s5_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u21_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s5_p1_q3_pc2_opt2", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s5_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u21_s5_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u21_s5_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u21_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s5_p1_q3_1", "上去", "shàngqù", "naik ke sana"),
            MatchPairItem("u21_s5_p1_q3_2", "下来", "xiàlái", "turun ke sini"),
            MatchPairItem("u21_s5_p1_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s5_p1_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik ke sana",
        sentenceWithBlank = "上去 (________)",
        targetHanzi = "上去",
        targetPinyin = "shàngqù",
        correctAnswer = "shangqu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "q", "u", "e", "i", "o", "b", "d"),
        audioToSpeak = "上去"
    ),
    Exercise(
        id = "u21_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun ke sini",
        sentenceWithBlank = "下来 (________)",
        targetHanzi = "下来",
        targetPinyin = "xiàlái",
        correctAnswer = "xialai",
        keyboardKeys = listOf("x", "i", "a", "l", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "下来"
    ),
    Exercise(
        id = "u21_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 坐 电梯 上去 吧",
        targetPinyin = "Wǒmen zuò diàntī shàngqù ba",
        targetTranslation = "Kita naik lift ke atas yuk.",
        options = listOf(
            "Kita naik lift ke atas yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita naik lift ke atas yuk.",
        audioToSpeak = "我们坐电梯上去吧。"
    ),
    Exercise(
        id = "u21_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 下来 吃 早饭 了",
        targetPinyin = "Kuài xiàlái chī zǎofàn le",
        targetTranslation = "Cepat turun ke sini sarapan.",
        options = listOf(
            "Cepat turun ke sini sarapan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cepat turun ke sini sarapan.",
        audioToSpeak = "快下来吃早饭了。"
    ),
    Exercise(
        id = "u21_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 坐 电梯 上去 吧",
        targetPinyin = "Wǒmen zuò diàntī shàngqù ba",
        targetTranslation = "Kita naik lift ke atas yuk.",
        sentenceWithBlank = "Arti dari 「上去」 adalah ________.",
        options = listOf("masuk ke sana", "masuk", "masuk ke sini", "naik ke sana"),
        correctAnswer = "naik ke sana",
        audioToSpeak = "我们坐电梯上去吧。"
    ),
    Exercise(
        id = "u21_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita naik lift ke atas yuk.",
        targetHanzi = "我们 坐 电梯 上去 吧",
        targetPinyin = "Wǒmen zuò diàntī shàngqù ba",
        wordChips = listOf("上去:shàngqù", "吧:ba", "坐:zuò", "我们:Wǒmen", "电梯:diàntī"),
        correctAnswer = "我们,坐,电梯,上去,吧",
        illustrationRes = 0,
        audioToSpeak = "我们坐电梯上去吧。"
    ),
    Exercise(
        id = "u21_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cepat turun ke sini sarapan.",
        targetHanzi = "快 下来 吃 早饭 了",
        targetPinyin = "Kuài xiàlái chī zǎofàn le",
        wordChips = listOf("早饭:zǎofàn", "了:le", "吃:chī", "快:Kuài", "下来:xiàlái"),
        correctAnswer = "快,下来,吃,早饭,了",
        audioToSpeak = "快下来吃早饭了。"
    )
)

val bab21Stage5Part2Exercises = listOf(
    Exercise(
        id = "u21_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上去",
        targetPinyin = "shàngqù",
        targetTranslation = "naik ke sana",
        correctAnswer = "naik ke sana",
        audioToSpeak = "上去",
        pictureOptions = listOf(
            PictureOption("u21_s5_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u21_s5_p2_p1_1", "naik ke sana", "", R.drawable.art_pos_up, true),
            PictureOption("u21_s5_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u21_s5_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u21_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下来",
        targetPinyin = "xiàlái",
        targetTranslation = "turun ke sini",
        correctAnswer = "turun ke sini",
        audioToSpeak = "下来",
        pictureOptions = listOf(
            PictureOption("u21_s5_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u21_s5_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u21_s5_p2_p2_1", "turun ke sini", "", R.drawable.art_pos_down, true),
            PictureOption("u21_s5_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u21_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s5_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u21_s5_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u21_s5_p2_q3_pc1_opt4", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s5_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u21_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s5_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u21_s5_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u21_s5_p2_q3_pc2_opt2", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s5_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u21_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s5_p2_q3_1", "上去", "shàngqù", "naik ke sana"),
            MatchPairItem("u21_s5_p2_q3_2", "下来", "xiàlái", "turun ke sini"),
            MatchPairItem("u21_s5_p2_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s5_p2_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik ke sana",
        sentenceWithBlank = "上去 (________)",
        targetHanzi = "上去",
        targetPinyin = "shàngqù",
        correctAnswer = "shangqu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "q", "u", "e", "i", "o", "b", "d"),
        audioToSpeak = "上去"
    ),
    Exercise(
        id = "u21_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun ke sini",
        sentenceWithBlank = "下来 (________)",
        targetHanzi = "下来",
        targetPinyin = "xiàlái",
        correctAnswer = "xialai",
        keyboardKeys = listOf("x", "i", "a", "l", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "下来"
    ),
    Exercise(
        id = "u21_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山顶 风景 很美 咱们 一起爬 上去",
        targetPinyin = "Shāndǐng fēngjǐng hěnměi zánmen yìqǐpá shàngqù",
        targetTranslation = "Pemandangan puncak sangat indah, yuk kita mendaki ke atas.",
        options = listOf(
            "Pemandangan puncak sangat indah, yuk kita mendaki ke atas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemandangan puncak sangat indah, yuk kita mendaki ke atas.",
        audioToSpeak = "山顶风景很美咱们一起爬上去。"
    ),
    Exercise(
        id = "u21_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小猫 爬到 树上 不敢 自己 下来了",
        targetPinyin = "Xiǎomāo pádào shùshàng bùgǎn zìjǐ xiàláile",
        targetTranslation = "Kucing kecil memanjat pohon lalu tak berani turun sendiri.",
        options = listOf(
            "Kucing kecil memanjat pohon lalu tak berani turun sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kucing kecil memanjat pohon lalu tak berani turun sendiri.",
        audioToSpeak = "小猫爬到树上不敢自己下来了。"
    ),
    Exercise(
        id = "u21_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "山顶 风景 很美 咱们 一起爬 上去",
        targetPinyin = "Shāndǐng fēngjǐng hěnměi zánmen yìqǐpá shàngqù",
        targetTranslation = "Pemandangan puncak sangat indah, yuk kita mendaki ke atas.",
        sentenceWithBlank = "Arti dari 「上去」 adalah ________.",
        options = listOf("naik ke sana", "masuk", "masuk ke sana", "masuk ke sini"),
        correctAnswer = "naik ke sana",
        audioToSpeak = "山顶风景很美咱们一起爬上去。"
    ),
    Exercise(
        id = "u21_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan puncak sangat indah, yuk kita mendaki ke atas.",
        targetHanzi = "山顶 风景 很美 咱们 一起爬 上去",
        targetPinyin = "Shāndǐng fēngjǐng hěnměi zánmen yìqǐpá shàngqù",
        wordChips = listOf("很美:hěnměi", "一起爬:yìqǐpá", "上去:shàngqù", "咱们:zánmen", "山顶:Shāndǐng", "风景:fēngjǐng"),
        correctAnswer = "山顶,风景,很美,咱们,一起爬,上去",
        illustrationRes = 0,
        audioToSpeak = "山顶风景很美咱们一起爬上去。"
    ),
    Exercise(
        id = "u21_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kucing kecil memanjat pohon lalu tak berani turun sendiri.",
        targetHanzi = "小猫 爬到 树上 不敢 自己 下来了",
        targetPinyin = "Xiǎomāo pádào shùshàng bùgǎn zìjǐ xiàláile",
        wordChips = listOf("爬到:pádào", "不敢:bùgǎn", "自己:zìjǐ", "小猫:Xiǎomāo", "树上:shùshàng", "下来了:xiàláile"),
        correctAnswer = "小猫,爬到,树上,不敢,自己,下来了",
        audioToSpeak = "小猫爬到树上不敢自己下来了。"
    )
)
