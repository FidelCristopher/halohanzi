package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 6: Bioskop & Bagus Ditonton
 * Kosakata: 电影院 (diànyǐngyuàn), 好看 (hǎokàn)
 */

val bab14Stage6Part1Exercises = listOf(
    Exercise(
        id = "u14_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "商场楼上有电影院",
        targetPinyin = "Shāngchǎng lóushàng yǒu diànyǐngyuàn",
        targetTranslation = "Di lantai atas mal ada bioskop.",
        dialogueSpeakerText = "这部电影很好看",
        dialogueSpeakerPinyin = "Zhè bù diànyǐng hěn hǎokàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("商场:Shāngchǎng", "楼上:lóushàng", "有:yǒu", "电影院:diànyǐngyuàn"),
        correctAnswer = "商场,楼上,有,电影院",
        audioToSpeak = "商场楼上有电影院。"
    ),
    Exercise(
        id = "u14_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部电影很好看",
        targetPinyin = "Zhè bù diànyǐng hěn hǎokàn",
        targetTranslation = "Film ini sangat bagus.",
        dialogueSpeakerText = "商场楼上有电影院",
        dialogueSpeakerPinyin = "Shāngchǎng lóushàng yǒu diànyǐngyuàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("电影:diànyǐng", "部:bù", "很:hěn", "这:Zhè", "好看:hǎokàn"),
        correctAnswer = "这,部,电影,很,好看",
        audioToSpeak = "这部电影很好看。"
    ),
    Exercise(
        id = "u14_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "商场楼上有电影院",
        targetPinyin = "Shāngchǎng lóushàng yǒu diànyǐngyuàn",
        targetTranslation = "Di lantai atas mal ada bioskop.",
        sentenceWithBlank = "____ 楼上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("商场:Shāngchǎng", "电影院:diànyǐngyuàn", "楼上:lóushàng", "有:yǒu"),
        correctAnswer = "商场,电影院",
        audioToSpeak = "商场楼上有电影院。"
    ),
    Exercise(
        id = "u14_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部电影很好看",
        targetPinyin = "Zhè bù diànyǐng hěn hǎokàn",
        targetTranslation = "Film ini sangat bagus.",
        sentenceWithBlank = "____ 部 电影 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好看:hǎokàn", "电影:diànyǐng", "部:bù"),
        correctAnswer = "这,好看",
        audioToSpeak = "这部电影很好看。"
    ),
    Exercise(
        id = "u14_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电影院",
        targetPinyin = "diànyǐngyuàn",
        targetTranslation = "bioskop",
        correctAnswer = "bioskop",
        audioToSpeak = "电影院",
        pictureOptions = listOf(
            PictureOption("u14_s6_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u14_s6_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u14_s6_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u14_s6_p1_p1_1", "bioskop", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u14_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好看",
        targetPinyin = "hǎokàn",
        targetTranslation = "bagus / menarik (dilihat)",
        correctAnswer = "bagus / menarik (dilihat)",
        audioToSpeak = "好看",
        pictureOptions = listOf(
            PictureOption("u14_s6_p1_p2_1", "bagus / menarik (dilihat)", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u14_s6_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u14_s6_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u14_s6_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u14_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s6_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u14_s6_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u14_s6_p1_q3_pc1_opt1", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s6_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u14_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s6_p1_q3_pc2_opt2", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s6_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u14_s6_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u14_s6_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u14_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s6_p1_q3_1", "电影院", "diànyǐngyuàn", "bioskop"),
            MatchPairItem("u14_s6_p1_q3_2", "好看", "hǎokàn", "bagus / menarik (dilihat)"),
            MatchPairItem("u14_s6_p1_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s6_p1_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bioskop",
        sentenceWithBlank = "电影院 (________)",
        targetHanzi = "电影院",
        targetPinyin = "diànyǐngyuàn",
        correctAnswer = "dianyingyuan",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "g", "u", "e", "o", "b", "h", "j"),
        audioToSpeak = "电影院"
    ),
    Exercise(
        id = "u14_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagus / menarik (dilihat)",
        sentenceWithBlank = "好看 (________)",
        targetHanzi = "好看",
        targetPinyin = "hǎokàn",
        correctAnswer = "haokan",
        keyboardKeys = listOf("h", "a", "o", "k", "n", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "好看"
    ),
    Exercise(
        id = "u14_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商场 楼上 有 电影院",
        targetPinyin = "Shāngchǎng lóushàng yǒu diànyǐngyuàn",
        targetTranslation = "Di lantai atas mal ada bioskop.",
        options = listOf(
            "Di lantai atas mal ada bioskop.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di lantai atas mal ada bioskop.",
        audioToSpeak = "商场楼上有电影院。"
    ),
    Exercise(
        id = "u14_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 电影 很 好看",
        targetPinyin = "Zhè bù diànyǐng hěn hǎokàn",
        targetTranslation = "Film ini sangat bagus.",
        options = listOf(
            "Film ini sangat bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film ini sangat bagus.",
        audioToSpeak = "这部电影很好看。"
    ),
    Exercise(
        id = "u14_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "商场 楼上 有 电影院",
        targetPinyin = "Shāngchǎng lóushàng yǒu diànyǐngyuàn",
        targetTranslation = "Di lantai atas mal ada bioskop.",
        sentenceWithBlank = "Di lantai atas mal ada ________.",
        options = listOf("suka", "bermain", "cinta", "bioskop"),
        correctAnswer = "bioskop",
        audioToSpeak = "商场楼上有电影院。"
    ),
    Exercise(
        id = "u14_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di lantai atas mal ada bioskop.",
        targetHanzi = "商场 楼上 有 电影院",
        targetPinyin = "Shāngchǎng lóushàng yǒu diànyǐngyuàn",
        wordChips = listOf("商场:Shāngchǎng", "楼上:lóushàng", "有:yǒu", "电影院:diànyǐngyuàn"),
        correctAnswer = "商场,楼上,有,电影院",
        illustrationRes = 0,
        audioToSpeak = "商场楼上有电影院。"
    ),
    Exercise(
        id = "u14_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Film ini sangat bagus.",
        targetHanzi = "这 部 电影 很 好看",
        targetPinyin = "Zhè bù diànyǐng hěn hǎokàn",
        wordChips = listOf("电影:diànyǐng", "部:bù", "很:hěn", "这:Zhè", "好看:hǎokàn"),
        correctAnswer = "这,部,电影,很,好看",
        audioToSpeak = "这部电影很好看。"
    )
)

val bab14Stage6Part2Exercises = listOf(
    Exercise(
        id = "u14_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电影院",
        targetPinyin = "diànyǐngyuàn",
        targetTranslation = "bioskop",
        correctAnswer = "bioskop",
        audioToSpeak = "电影院",
        pictureOptions = listOf(
            PictureOption("u14_s6_p2_p1_1", "bioskop", "", R.drawable.art_digi_camera, true),
            PictureOption("u14_s6_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u14_s6_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u14_s6_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u14_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好看",
        targetPinyin = "hǎokàn",
        targetTranslation = "bagus / menarik (dilihat)",
        correctAnswer = "bagus / menarik (dilihat)",
        audioToSpeak = "好看",
        pictureOptions = listOf(
            PictureOption("u14_s6_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u14_s6_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u14_s6_p2_p2_1", "bagus / menarik (dilihat)", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u14_s6_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u14_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s6_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u14_s6_p2_q3_pc1_opt4", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s6_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u14_s6_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u14_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s6_p2_q3_pc2_opt2", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s6_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u14_s6_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s6_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u14_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s6_p2_q3_1", "电影院", "diànyǐngyuàn", "bioskop"),
            MatchPairItem("u14_s6_p2_q3_2", "好看", "hǎokàn", "bagus / menarik (dilihat)"),
            MatchPairItem("u14_s6_p2_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s6_p2_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bioskop",
        sentenceWithBlank = "电影院 (________)",
        targetHanzi = "电影院",
        targetPinyin = "diànyǐngyuàn",
        correctAnswer = "dianyingyuan",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "g", "u", "e", "o", "b", "h", "j"),
        audioToSpeak = "电影院"
    ),
    Exercise(
        id = "u14_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagus / menarik (dilihat)",
        sentenceWithBlank = "好看 (________)",
        targetHanzi = "好看",
        targetPinyin = "hǎokàn",
        correctAnswer = "haokan",
        keyboardKeys = listOf("h", "a", "o", "k", "n", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "好看"
    ),
    Exercise(
        id = "u14_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我和 朋友去 电影院 看 电影",
        targetPinyin = "Zhōumò wǒhé péngyouqù diànyǐngyuàn kàn diànyǐng",
        targetTranslation = "Akhir pekan saya dan teman pergi ke bioskop menonton film.",
        options = listOf(
            "Akhir pekan saya dan teman pergi ke bioskop menonton film.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya dan teman pergi ke bioskop menonton film.",
        audioToSpeak = "周末我和朋友去电影院看电影。"
    ),
    Exercise(
        id = "u14_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你今天 穿的 这件 衣服 真 好看",
        targetPinyin = "Nǐjīntiān chuānde zhèjiàn yīfu zhēn hǎokàn",
        targetTranslation = "Baju yang kamu pakai hari ini bagus sekali.",
        options = listOf(
            "Baju yang kamu pakai hari ini bagus sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Baju yang kamu pakai hari ini bagus sekali.",
        audioToSpeak = "你今天穿的这件衣服真好看。"
    ),
    Exercise(
        id = "u14_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我和 朋友去 电影院 看 电影",
        targetPinyin = "Zhōumò wǒhé péngyouqù diànyǐngyuàn kàn diànyǐng",
        targetTranslation = "Akhir pekan saya dan teman pergi ke bioskop menonton film.",
        sentenceWithBlank = "Akhir pekan saya dan teman pergi ke ________ menonton film.",
        options = listOf("cinta", "bermain", "suka", "bioskop"),
        correctAnswer = "bioskop",
        audioToSpeak = "周末我和朋友去电影院看电影。"
    ),
    Exercise(
        id = "u14_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya dan teman pergi ke bioskop menonton film.",
        targetHanzi = "周末 我和 朋友去 电影院 看 电影",
        targetPinyin = "Zhōumò wǒhé péngyouqù diànyǐngyuàn kàn diànyǐng",
        wordChips = listOf("看:kàn", "电影院:diànyǐngyuàn", "周末:Zhōumò", "我和:wǒhé", "朋友去:péngyouqù", "电影:diànyǐng"),
        correctAnswer = "周末,我和,朋友去,电影院,看,电影",
        illustrationRes = 0,
        audioToSpeak = "周末我和朋友去电影院看电影。"
    ),
    Exercise(
        id = "u14_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Baju yang kamu pakai hari ini bagus sekali.",
        targetHanzi = "你今天 穿的 这件 衣服 真 好看",
        targetPinyin = "Nǐjīntiān chuānde zhèjiàn yīfu zhēn hǎokàn",
        wordChips = listOf("真:zhēn", "这件:zhèjiàn", "好看:hǎokàn", "衣服:yīfu", "你今天:Nǐjīntiān", "穿的:chuānde"),
        correctAnswer = "你今天,穿的,这件,衣服,真,好看",
        audioToSpeak = "你今天穿的这件衣服真好看。"
    )
)
