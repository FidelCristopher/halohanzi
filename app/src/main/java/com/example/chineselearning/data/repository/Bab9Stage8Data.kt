package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 8: Yang Mana & Tiba
 * Kosakata: 哪个 (nǎge), 到 (dào)
 */

val bab9Stage8Part1Exercises = listOf(
    Exercise(
        id = "u9_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你喜欢哪个颜色",
        targetPinyin = "Nǐ xǐhuan nǎge yánsè",
        targetTranslation = "Kamu suka warna yang mana?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "颜色:yánsè", "哪个:nǎge", "喜欢:xǐhuan"),
        correctAnswer = "你,喜欢,哪个,颜色",
        audioToSpeak = "你喜欢哪个颜色。"
    ),
    Exercise(
        id = "u9_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经到家了",
        targetPinyin = "Wǒ yǐjīng dào jiā le",
        targetTranslation = "Saya sudah sampai di rumah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("到:dào", "我:Wǒ", "家:jiā", "已经:yǐjīng", "了:le"),
        correctAnswer = "我,已经,到,家,了",
        audioToSpeak = "我已经到家了。"
    ),
    Exercise(
        id = "u9_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你喜欢哪个颜色",
        targetPinyin = "Nǐ xǐhuan nǎge yánsè",
        targetTranslation = "Kamu suka warna yang mana?",
        sentenceWithBlank = "____ 喜欢 哪个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "颜色:yánsè", "哪个:nǎge", "喜欢:xǐhuan"),
        correctAnswer = "你,颜色",
        audioToSpeak = "你喜欢哪个颜色。"
    ),
    Exercise(
        id = "u9_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经到家了",
        targetPinyin = "Wǒ yǐjīng dào jiā le",
        targetTranslation = "Saya sudah sampai di rumah.",
        sentenceWithBlank = "____ 已经 到 家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "到:dào", "家:jiā"),
        correctAnswer = "我,了",
        audioToSpeak = "我已经到家了。"
    ),
    Exercise(
        id = "u9_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哪个",
        targetPinyin = "nǎge",
        targetTranslation = "yang mana",
        correctAnswer = "yang mana",
        audioToSpeak = "哪个",
        pictureOptions = listOf(
            PictureOption("u9_s8_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u9_s8_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u9_s8_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u9_s8_p1_p1_1", "yang mana", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u9_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到",
        targetPinyin = "dào",
        targetTranslation = "tiba / sampai",
        correctAnswer = "tiba / sampai",
        audioToSpeak = "到",
        pictureOptions = listOf(
            PictureOption("u9_s8_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s8_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u9_s8_p1_p2_1", "tiba / sampai", "", R.drawable.art_time_clock, true),
            PictureOption("u9_s8_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u9_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s8_p1_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u9_s8_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u9_s8_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u9_s8_p1_q3_pc1_opt2", "atas", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u9_s8_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s8_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u9_s8_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u9_s8_p1_q3_pc2_opt1", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s8_p1_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u9_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s8_p1_q3_1", "哪个", "nǎge", "yang mana"),
            MatchPairItem("u9_s8_p1_q3_2", "到", "dào", "tiba / sampai"),
            MatchPairItem("u9_s8_p1_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s8_p1_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang mana",
        sentenceWithBlank = "哪个 (________)",
        targetHanzi = "哪个",
        targetPinyin = "nǎge",
        correctAnswer = "nage",
        keyboardKeys = listOf("n", "a", "g", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "哪个"
    ),
    Exercise(
        id = "u9_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba / sampai",
        sentenceWithBlank = "到 (________)",
        targetHanzi = "到",
        targetPinyin = "dào",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "到"
    ),
    Exercise(
        id = "u9_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 喜欢 哪个 颜色",
        targetPinyin = "Nǐ xǐhuan nǎge yánsè",
        targetTranslation = "Kamu suka warna yang mana?",
        options = listOf(
            "Kamu suka warna yang mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu suka warna yang mana?",
        audioToSpeak = "你喜欢哪个颜色。"
    ),
    Exercise(
        id = "u9_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 到 家 了",
        targetPinyin = "Wǒ yǐjīng dào jiā le",
        targetTranslation = "Saya sudah sampai di rumah.",
        options = listOf(
            "Saya sudah sampai di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah sampai di rumah.",
        audioToSpeak = "我已经到家了。"
    ),
    Exercise(
        id = "u9_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 喜欢 哪个 颜色",
        targetPinyin = "Nǐ xǐhuan nǎge yánsè",
        targetTranslation = "Kamu suka warna yang mana?",
        sentenceWithBlank = "Kamu suka warna ________?",
        options = listOf("dalam", "atas", "bawah", "yang mana"),
        correctAnswer = "yang mana",
        audioToSpeak = "你喜欢哪个颜色。"
    ),
    Exercise(
        id = "u9_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu suka warna yang mana?",
        targetHanzi = "你 喜欢 哪个 颜色",
        targetPinyin = "Nǐ xǐhuan nǎge yánsè",
        wordChips = listOf("你:Nǐ", "颜色:yánsè", "哪个:nǎge", "喜欢:xǐhuan"),
        correctAnswer = "你,喜欢,哪个,颜色",
        illustrationRes = 0,
        audioToSpeak = "你喜欢哪个颜色。"
    ),
    Exercise(
        id = "u9_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sudah sampai di rumah.",
        targetHanzi = "我 已经 到 家 了",
        targetPinyin = "Wǒ yǐjīng dào jiā le",
        wordChips = listOf("到:dào", "我:Wǒ", "家:jiā", "已经:yǐjīng", "了:le"),
        correctAnswer = "我,已经,到,家,了",
        audioToSpeak = "我已经到家了。"
    )
)

val bab9Stage8Part2Exercises = listOf(
    Exercise(
        id = "u9_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哪个",
        targetPinyin = "nǎge",
        targetTranslation = "yang mana",
        correctAnswer = "yang mana",
        audioToSpeak = "哪个",
        pictureOptions = listOf(
            PictureOption("u9_s8_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s8_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u9_s8_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u9_s8_p2_p1_1", "yang mana", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u9_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到",
        targetPinyin = "dào",
        targetTranslation = "tiba / sampai",
        correctAnswer = "tiba / sampai",
        audioToSpeak = "到",
        pictureOptions = listOf(
            PictureOption("u9_s8_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u9_s8_p2_p2_1", "tiba / sampai", "", R.drawable.art_time_clock, true),
            PictureOption("u9_s8_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u9_s8_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u9_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s8_p2_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u9_s8_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s8_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u9_s8_p2_q3_pc1_opt2", "atas", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u9_s8_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s8_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u9_s8_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u9_s8_p2_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u9_s8_p2_q3_pc2_opt3", "bawah", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u9_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s8_p2_q3_1", "哪个", "nǎge", "yang mana"),
            MatchPairItem("u9_s8_p2_q3_2", "到", "dào", "tiba / sampai"),
            MatchPairItem("u9_s8_p2_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s8_p2_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang mana",
        sentenceWithBlank = "哪个 (________)",
        targetHanzi = "哪个",
        targetPinyin = "nǎge",
        correctAnswer = "nage",
        keyboardKeys = listOf("n", "a", "g", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "哪个"
    ),
    Exercise(
        id = "u9_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba / sampai",
        sentenceWithBlank = "到 (________)",
        targetHanzi = "到",
        targetPinyin = "dào",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "到"
    ),
    Exercise(
        id = "u9_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这两 个包 你 觉得 哪个 好看",
        targetPinyin = "Zhèliǎng gèbāo nǐ juéde nǎge hǎokàn",
        targetTranslation = "Dari kedua tas ini menurutmu mana yang bagus?",
        options = listOf(
            "Dari kedua tas ini menurutmu mana yang bagus?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dari kedua tas ini menurutmu mana yang bagus?",
        audioToSpeak = "这两个包你觉得哪个好看。"
    ),
    Exercise(
        id = "u9_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐地铁 半 小时 就到 公司 了",
        targetPinyin = "Zuòdìtiě bàn xiǎoshí jiùdào gōngsī le",
        targetTranslation = "Naik MRT setengah jam langsung sampai di kantor.",
        options = listOf(
            "Naik MRT setengah jam langsung sampai di kantor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik MRT setengah jam langsung sampai di kantor.",
        audioToSpeak = "坐地铁半小时就到公司了。"
    ),
    Exercise(
        id = "u9_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这两 个包 你 觉得 哪个 好看",
        targetPinyin = "Zhèliǎng gèbāo nǐ juéde nǎge hǎokàn",
        targetTranslation = "Dari kedua tas ini menurutmu mana yang bagus?",
        sentenceWithBlank = "Arti dari 「哪个」 adalah ________.",
        options = listOf("atas", "bawah", "dalam", "yang mana"),
        correctAnswer = "yang mana",
        audioToSpeak = "这两个包你觉得哪个好看。"
    ),
    Exercise(
        id = "u9_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari kedua tas ini menurutmu mana yang bagus?",
        targetHanzi = "这两 个包 你 觉得 哪个 好看",
        targetPinyin = "Zhèliǎng gèbāo nǐ juéde nǎge hǎokàn",
        wordChips = listOf("你:nǐ", "个包:gèbāo", "觉得:juéde", "这两:Zhèliǎng", "哪个:nǎge", "好看:hǎokàn"),
        correctAnswer = "这两,个包,你,觉得,哪个,好看",
        illustrationRes = 0,
        audioToSpeak = "这两个包你觉得哪个好看。"
    ),
    Exercise(
        id = "u9_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Naik MRT setengah jam langsung sampai di kantor.",
        targetHanzi = "坐地铁 半 小时 就到 公司 了",
        targetPinyin = "Zuòdìtiě bàn xiǎoshí jiùdào gōngsī le",
        wordChips = listOf("坐地铁:Zuòdìtiě", "公司:gōngsī", "小时:xiǎoshí", "就到:jiùdào", "半:bàn", "了:le"),
        correctAnswer = "坐地铁,半,小时,就到,公司,了",
        audioToSpeak = "坐地铁半小时就到公司了。"
    )
)
