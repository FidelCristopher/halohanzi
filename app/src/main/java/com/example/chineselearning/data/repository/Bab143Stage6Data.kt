package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab143Stage6Part1Exercises = listOf(
    Exercise(
        id = "u143_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个故事很久远。",
        targetPinyin = "Zhège gùshi hěn jiǔyuǎn.",
        targetTranslation = "Kisah ini sudah sangat kuno.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("久远。:jiǔyuǎn.", "故事:gùshi", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,故事,很,久远。",
        audioToSpeak = "这个故事很久远。"
    ),
    Exercise(
        id = "u143_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "房间彻底干净了。",
        targetPinyin = "Fángjiān chèdǐ gānjìng le.",
        targetTranslation = "Kamar sudah bersih menyeluruh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("房间:Fángjiān", "干净:gānjìng", "彻底:chèdǐ", "了。:le."),
        correctAnswer = "房间,彻底,干净,了。",
        audioToSpeak = "房间彻底干净了。"
    ),
    Exercise(
        id = "u143_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个故事很久远。",
        targetPinyin = "Zhège gùshi hěn jiǔyuǎn.",
        targetTranslation = "Kisah ini sudah sangat kuno.",
        sentenceWithBlank = "____ 故事 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "久远。:jiǔyuǎn.", "故事:gùshi", "很:hěn"),
        correctAnswer = "这个,久远。",
        audioToSpeak = "这个故事很久远。"
    ),
    Exercise(
        id = "u143_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "房间彻底干净了。",
        targetPinyin = "Fángjiān chèdǐ gānjìng le.",
        targetTranslation = "Kamar sudah bersih menyeluruh.",
        sentenceWithBlank = "____ 彻底 干净 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("房间:Fángjiān", "了。:le.", "干净:gānjìng", "彻底:chèdǐ"),
        correctAnswer = "房间,了。",
        audioToSpeak = "房间彻底干净了。"
    ),
    Exercise(
        id = "u143_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "久远",
        targetPinyin = "jiǔyuǎn",
        targetTranslation = "sangat lama, kuno",
        correctAnswer = "sangat lama, kuno",
        audioToSpeak = "久远",
        pictureOptions = listOf(
            PictureOption("u143_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u143_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u143_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u143_s6_p1_opt1_1", "sangat lama, kuno", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u143_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深远",
        targetPinyin = "shēnyuǎn",
        targetTranslation = "mendalam, berdampak luas",
        correctAnswer = "mendalam, berdampak luas",
        audioToSpeak = "深远",
        pictureOptions = listOf(
            PictureOption("u143_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s6_p1_opt2_1", "mendalam, berdampak luas", "", R.drawable.art_pos_in, true),
            PictureOption("u143_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u143_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u143_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彻底",
        targetPinyin = "chèdǐ",
        targetTranslation = "menyeluruh, tuntas",
        correctAnswer = "menyeluruh, tuntas",
        audioToSpeak = "彻底",
        pictureOptions = listOf(
            PictureOption("u143_s6_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u143_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s6_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s6_p1_q3_pc1_opt3", "menyeluruh, tuntas", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u143_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s6_p1_m3_1", "久远", "jiǔyuǎn", "sangat lama, kuno"),
            MatchPairItem("u143_s6_p1_m3_2", "深远", "shēnyuǎn", "mendalam, berdampak luas"),
            MatchPairItem("u143_s6_p1_m3_3", "彻底", "chèdǐ", "menyeluruh, tuntas")
        )
    ),

    Exercise(
        id = "u143_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat lama, kuno",
        sentenceWithBlank = "久远 (________)",
        targetHanzi = "久远",
        targetPinyin = "jiǔyuǎn",
        correctAnswer = "jiuyuan",
        keyboardKeys = listOf("j", "i", "u", "y", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "久远"
    ),

    Exercise(
        id = "u143_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendalam, berdampak luas",
        sentenceWithBlank = "深远 (________)",
        targetHanzi = "深远",
        targetPinyin = "shēnyuǎn",
        correctAnswer = "shenyuan",
        keyboardKeys = listOf("s", "h", "e", "n", "y", "u", "a", "i", "o", "g", "t", "l"),
        audioToSpeak = "深远"
    ),

    Exercise(
        id = "u143_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 故事 很 久远。",
        targetPinyin = "Zhège gùshi hěn jiǔyuǎn.",
        targetTranslation = "Kisah ini sudah sangat kuno.",
        correctAnswer = "Kisah ini sudah sangat kuno.",
        audioToSpeak = "这个故事很久远。",
        options = listOf(
            "Kisah ini sudah sangat kuno.",
            "Silakan berjalan menyusuri jalan ini.",
            "Lihat masalah dari sisi yang berbeda.",
            "Semua orang berjalan santai menyusuri tepi sungai."
        )
    ),

    Exercise(
        id = "u143_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "房间 彻底 干净 了。",
        targetPinyin = "Fángjiān chèdǐ gānjìng le.",
        targetTranslation = "Kamar sudah bersih menyeluruh.",
        correctAnswer = "Kamar sudah bersih menyeluruh.",
        illustrationRes = 0,
        audioToSpeak = "房间彻底干净了。",
        options = listOf(
            "Kamar sudah bersih menyeluruh.",
            "Kisah ini sudah sangat kuno.",
            "Perkataan guru berdampak mendalam bagi saya.",
            "Hari ini kita harus membersihkan kelas secara menyeluruh."
        )
    ),

    Exercise(
        id = "u143_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kisah ini sudah sangat kuno.",
        targetHanzi = "这个 故事 很 久远。",
        targetPinyin = "Zhège gùshi hěn jiǔyuǎn.",
        wordChips = listOf("久远。:jiǔyuǎn.", "故事:gùshi", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,故事,很,久远。",
        illustrationRes = 0,
        audioToSpeak = "这个故事很久远。"
    ),

    Exercise(
        id = "u143_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar sudah bersih menyeluruh.",
        targetHanzi = "房间 彻底 干净 了。",
        targetPinyin = "Fángjiān chèdǐ gānjìng le.",
        wordChips = listOf("房间:Fángjiān", "干净:gānjìng", "彻底:chèdǐ", "了。:le."),
        correctAnswer = "房间,彻底,干净,了。",
        audioToSpeak = "房间彻底干净了。"
    )
)

val bab143Stage6Part2Exercises = listOf(
    Exercise(
        id = "u143_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深远",
        targetPinyin = "shēnyuǎn",
        targetTranslation = "mendalam, berdampak luas",
        correctAnswer = "mendalam, berdampak luas",
        audioToSpeak = "深远",
        pictureOptions = listOf(
            PictureOption("u143_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u143_s6_p2_opt1_1", "mendalam, berdampak luas", "", R.drawable.art_pos_in, true),
            PictureOption("u143_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u143_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u143_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彻底",
        targetPinyin = "chèdǐ",
        targetTranslation = "menyeluruh, tuntas",
        correctAnswer = "menyeluruh, tuntas",
        audioToSpeak = "彻底",
        pictureOptions = listOf(
            PictureOption("u143_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u143_s6_p2_opt2_1", "menyeluruh, tuntas", "", R.drawable.art_pos_in, true),
            PictureOption("u143_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u143_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "久远",
        targetPinyin = "jiǔyuǎn",
        targetTranslation = "sangat lama, kuno",
        correctAnswer = "sangat lama, kuno",
        audioToSpeak = "久远",
        pictureOptions = listOf(
            PictureOption("u143_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u143_s6_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u143_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u143_s6_p2_q3_pc1_opt4", "sangat lama, kuno", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u143_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s6_p2_m3_1", "久远", "jiǔyuǎn", "sangat lama, kuno"),
            MatchPairItem("u143_s6_p2_m3_2", "深远", "shēnyuǎn", "mendalam, berdampak luas"),
            MatchPairItem("u143_s6_p2_m3_3", "彻底", "chèdǐ", "menyeluruh, tuntas")
        )
    ),

    Exercise(
        id = "u143_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendalam, berdampak luas",
        sentenceWithBlank = "深远 (________)",
        targetHanzi = "深远",
        targetPinyin = "shēnyuǎn",
        correctAnswer = "shenyuan",
        keyboardKeys = listOf("s", "h", "e", "n", "y", "u", "a", "i", "o", "g", "t", "l"),
        audioToSpeak = "深远"
    ),

    Exercise(
        id = "u143_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeluruh, tuntas",
        sentenceWithBlank = "彻底 (________)",
        targetHanzi = "彻底",
        targetPinyin = "chèdǐ",
        correctAnswer = "chedi",
        keyboardKeys = listOf("c", "h", "e", "d", "i", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "彻底"
    ),

    Exercise(
        id = "u143_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师的 话 对 我 影响 深远。",
        targetPinyin = "Lǎoshīde huà duì wǒ yǐngxiǎng shēnyuǎn.",
        targetTranslation = "Perkataan guru berdampak mendalam bagi saya.",
        correctAnswer = "Perkataan guru berdampak mendalam bagi saya.",
        audioToSpeak = "老师的话对我影响深远。",
        options = listOf(
            "Perkataan guru berdampak mendalam bagi saya.",
            "Lihat masalah dari sisi yang berbeda.",
            "Semua orang berjalan santai menyusuri tepi sungai.",
            "Sekolah berjarak sangat dekat dari sini."
        )
    ),

    Exercise(
        id = "u143_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 今天 要 彻底 打扫 教室。",
        targetPinyin = "Wǒmen jīntiān yào chèdǐ dǎsǎo jiàoshì.",
        targetTranslation = "Hari ini kita harus membersihkan kelas secara menyeluruh.",
        correctAnswer = "Hari ini kita harus membersihkan kelas secara menyeluruh.",
        illustrationRes = 0,
        audioToSpeak = "我们今天要彻底打扫教室。",
        options = listOf(
            "Hari ini kita harus membersihkan kelas secara menyeluruh.",
            "Kamar sudah bersih menyeluruh.",
            "Perkataan guru berdampak mendalam bagi saya.",
            "Mengemudi jangan pernah mengebut."
        )
    ),

    Exercise(
        id = "u143_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perkataan guru berdampak mendalam bagi saya.",
        targetHanzi = "老师的 话 对 我 影响 深远。",
        targetPinyin = "Lǎoshīde huà duì wǒ yǐngxiǎng shēnyuǎn.",
        wordChips = listOf("深远。:shēnyuǎn.", "话:huà", "我:wǒ", "影响:yǐngxiǎng", "对:duì", "老师的:Lǎoshīde"),
        correctAnswer = "老师的,话,对,我,影响,深远。",
        illustrationRes = 0,
        audioToSpeak = "老师的话对我影响深远。"
    ),

    Exercise(
        id = "u143_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini kita harus membersihkan kelas secara menyeluruh.",
        targetHanzi = "我们 今天 要 彻底 打扫 教室。",
        targetPinyin = "Wǒmen jīntiān yào chèdǐ dǎsǎo jiàoshì.",
        wordChips = listOf("要:yào", "教室。:jiàoshì.", "彻底:chèdǐ", "打扫:dǎsǎo", "今天:jīntiān", "我们:Wǒmen"),
        correctAnswer = "我们,今天,要,彻底,打扫,教室。",
        audioToSpeak = "我们今天要彻底打扫教室。"
    )
)
