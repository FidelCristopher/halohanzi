package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 1: Atas & Bawah
 * Kosakata: 上 (shàng), 下 (xià)
 */

val bab9Stage1Part1Exercises = listOf(
    Exercise(
        id = "u9_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "书在桌子上",
        targetPinyin = "Shū zài zhuōzi shàng",
        targetTranslation = "Buku ada di atas meja.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上:shàng", "桌子:zhuōzi", "书:Shū", "在:zài"),
        correctAnswer = "书,在,桌子,上",
        audioToSpeak = "书在桌子上。"
    ),
    Exercise(
        id = "u9_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "猫在椅子下",
        targetPinyin = "Māo zài yǐzi xià",
        targetTranslation = "Kucing ada di bawah kursi.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下:xià", "在:zài", "椅子:yǐzi", "猫:Māo"),
        correctAnswer = "猫,在,椅子,下",
        audioToSpeak = "猫在椅子下。"
    ),
    Exercise(
        id = "u9_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "书在桌子上",
        targetPinyin = "Shū zài zhuōzi shàng",
        targetTranslation = "Buku ada di atas meja.",
        sentenceWithBlank = "____ 在 桌子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("书:Shū", "上:shàng", "桌子:zhuōzi", "在:zài"),
        correctAnswer = "书,上",
        audioToSpeak = "书在桌子上。"
    ),
    Exercise(
        id = "u9_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "猫在椅子下",
        targetPinyin = "Māo zài yǐzi xià",
        targetTranslation = "Kucing ada di bawah kursi.",
        sentenceWithBlank = "____ 在 椅子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("猫:Māo", "下:xià", "在:zài", "椅子:yǐzi"),
        correctAnswer = "猫,下",
        audioToSpeak = "猫在椅子下。"
    ),
    Exercise(
        id = "u9_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s1_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u9_s1_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u9_s1_p1_p1_1", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s1_p1_p1_3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u9_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s1_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u9_s1_p1_p2_1", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s1_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s1_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u9_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里",
        targetPinyin = "lǐ",
        targetTranslation = "dalam",
        correctAnswer = "dalam",
        audioToSpeak = "里",
        pictureOptions = listOf(
            PictureOption("u9_s1_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u9_s1_p1_q3_pc1_opt1", "dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u9_s1_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u9_s1_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u9_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外边",
        targetPinyin = "wàibian",
        targetTranslation = "luar",
        correctAnswer = "luar",
        audioToSpeak = "外边",
        pictureOptions = listOf(
            PictureOption("u9_s1_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u9_s1_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u9_s1_p1_q3_pc2_opt3", "luar", "", R.drawable.art_pos_out, true),
            PictureOption("u9_s1_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u9_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s1_p1_q3_1", "上", "shàng", "atas"),
            MatchPairItem("u9_s1_p1_q3_2", "下", "xià", "bawah"),
            MatchPairItem("u9_s1_p1_q3_3", "里", "lǐ", "dalam"),
            MatchPairItem("u9_s1_p1_q3_4", "外边", "wàibian", "luar")
        )
    ),
    Exercise(
        id = "u9_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atas",
        sentenceWithBlank = "上 (________)",
        targetHanzi = "上",
        targetPinyin = "shàng",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "上"
    ),
    Exercise(
        id = "u9_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bawah",
        sentenceWithBlank = "下 (________)",
        targetHanzi = "下",
        targetPinyin = "xià",
        correctAnswer = "xia",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "下"
    ),
    Exercise(
        id = "u9_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书 在 桌子 上",
        targetPinyin = "Shū zài zhuōzi shàng",
        targetTranslation = "Buku ada di atas meja.",
        options = listOf(
            "Buku ada di atas meja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku ada di atas meja.",
        audioToSpeak = "书在桌子上。"
    ),
    Exercise(
        id = "u9_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "猫 在 椅子 下",
        targetPinyin = "Māo zài yǐzi xià",
        targetTranslation = "Kucing ada di bawah kursi.",
        options = listOf(
            "Kucing ada di bawah kursi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kucing ada di bawah kursi.",
        audioToSpeak = "猫在椅子下。"
    ),
    Exercise(
        id = "u9_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "书 在 桌子 上",
        targetPinyin = "Shū zài zhuōzi shàng",
        targetTranslation = "Buku ada di atas meja.",
        sentenceWithBlank = "Buku ada di ________ meja.",
        options = listOf("atas", "dalam", "luar", "bawah"),
        correctAnswer = "atas",
        audioToSpeak = "书在桌子上。"
    ),
    Exercise(
        id = "u9_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ada di atas meja.",
        targetHanzi = "书 在 桌子 上",
        targetPinyin = "Shū zài zhuōzi shàng",
        wordChips = listOf("上:shàng", "桌子:zhuōzi", "书:Shū", "在:zài"),
        correctAnswer = "书,在,桌子,上",
        illustrationRes = 0,
        audioToSpeak = "书在桌子上。"
    ),
    Exercise(
        id = "u9_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kucing ada di bawah kursi.",
        targetHanzi = "猫 在 椅子 下",
        targetPinyin = "Māo zài yǐzi xià",
        wordChips = listOf("下:xià", "在:zài", "椅子:yǐzi", "猫:Māo"),
        correctAnswer = "猫,在,椅子,下",
        audioToSpeak = "猫在椅子下。"
    )
)

val bab9Stage1Part2Exercises = listOf(
    Exercise(
        id = "u9_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s1_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u9_s1_p2_p1_1", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s1_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u9_s1_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u9_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s1_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u9_s1_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u9_s1_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u9_s1_p2_p2_1", "bawah", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u9_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里",
        targetPinyin = "lǐ",
        targetTranslation = "dalam",
        correctAnswer = "dalam",
        audioToSpeak = "里",
        pictureOptions = listOf(
            PictureOption("u9_s1_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u9_s1_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u9_s1_p2_q3_pc1_opt3", "dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u9_s1_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u9_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外边",
        targetPinyin = "wàibian",
        targetTranslation = "luar",
        correctAnswer = "luar",
        audioToSpeak = "外边",
        pictureOptions = listOf(
            PictureOption("u9_s1_p2_q3_pc2_opt2", "luar", "", R.drawable.art_pos_out, true),
            PictureOption("u9_s1_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u9_s1_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u9_s1_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u9_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s1_p2_q3_1", "上", "shàng", "atas"),
            MatchPairItem("u9_s1_p2_q3_2", "下", "xià", "bawah"),
            MatchPairItem("u9_s1_p2_q3_3", "里", "lǐ", "dalam"),
            MatchPairItem("u9_s1_p2_q3_4", "外边", "wàibian", "luar")
        )
    ),
    Exercise(
        id = "u9_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atas",
        sentenceWithBlank = "上 (________)",
        targetHanzi = "上",
        targetPinyin = "shàng",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "上"
    ),
    Exercise(
        id = "u9_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bawah",
        sentenceWithBlank = "下 (________)",
        targetHanzi = "下",
        targetPinyin = "xià",
        correctAnswer = "xia",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "下"
    ),
    Exercise(
        id = "u9_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 手机 放 在 桌子 上",
        targetPinyin = "Qǐngbǎ shǒujī fàng zài zhuōzi shàng",
        targetTranslation = "Tolong letakkan ponsel di atas meja.",
        options = listOf(
            "Tolong letakkan ponsel di atas meja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong letakkan ponsel di atas meja.",
        audioToSpeak = "请把手机放在桌子上。"
    ),
    Exercise(
        id = "u9_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 在 大树 下 乘凉 聊天",
        targetPinyin = "Dàjiā zài dàshù xià chéngliáng liáotiān",
        targetTranslation = "Semua orang berteduh dan mengobrol di bawah pohon besar.",
        options = listOf(
            "Semua orang berteduh dan mengobrol di bawah pohon besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang berteduh dan mengobrol di bawah pohon besar.",
        audioToSpeak = "大家在大树下乘凉聊天。"
    ),
    Exercise(
        id = "u9_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请把 手机 放 在 桌子 上",
        targetPinyin = "Qǐngbǎ shǒujī fàng zài zhuōzi shàng",
        targetTranslation = "Tolong letakkan ponsel di atas meja.",
        sentenceWithBlank = "Tolong letakkan ponsel di ________ meja.",
        options = listOf("dalam", "luar", "bawah", "atas"),
        correctAnswer = "atas",
        audioToSpeak = "请把手机放在桌子上。"
    ),
    Exercise(
        id = "u9_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong letakkan ponsel di atas meja.",
        targetHanzi = "请把 手机 放 在 桌子 上",
        targetPinyin = "Qǐngbǎ shǒujī fàng zài zhuōzi shàng",
        wordChips = listOf("上:shàng", "请把:Qǐngbǎ", "在:zài", "放:fàng", "桌子:zhuōzi", "手机:shǒujī"),
        correctAnswer = "请把,手机,放,在,桌子,上",
        illustrationRes = 0,
        audioToSpeak = "请把手机放在桌子上。"
    ),
    Exercise(
        id = "u9_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua orang berteduh dan mengobrol di bawah pohon besar.",
        targetHanzi = "大家 在 大树 下 乘凉 聊天",
        targetPinyin = "Dàjiā zài dàshù xià chéngliáng liáotiān",
        wordChips = listOf("下:xià", "大家:Dàjiā", "聊天:liáotiān", "乘凉:chéngliáng", "大树:dàshù", "在:zài"),
        correctAnswer = "大家,在,大树,下,乘凉,聊天",
        audioToSpeak = "大家在大树下乘凉聊天。"
    )
)
