package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 17 - Stage 1: Kakek & Nenek
 * Kosakata: 爷爷 (yéye), 奶奶 (nǎinai)
 */

val bab17Stage1Part1Exercises = listOf(
    Exercise(
        id = "u17_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷喜欢喝热茶",
        targetPinyin = "Yéye xǐhuan hē rèchá",
        targetTranslation = "Kakek suka minum teh hangat.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喝:hē", "热茶:rèchá", "喜欢:xǐhuan", "爷爷:Yéye"),
        correctAnswer = "爷爷,喜欢,喝,热茶",
        audioToSpeak = "爷爷喜欢喝热茶。"
    ),
    Exercise(
        id = "u17_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶做饭很好吃",
        targetPinyin = "Nǎinai zuòfàn hěn hǎochī",
        targetTranslation = "Masakan nenek sangat enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("做饭:zuòfàn", "很:hěn", "好吃:hǎochī", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,做饭,很,好吃",
        audioToSpeak = "奶奶做饭很好吃。"
    ),
    Exercise(
        id = "u17_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷喜欢喝热茶",
        targetPinyin = "Yéye xǐhuan hē rèchá",
        targetTranslation = "Kakek suka minum teh hangat.",
        sentenceWithBlank = "____ 喜欢 喝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "热茶:rèchá", "喝:hē", "喜欢:xǐhuan"),
        correctAnswer = "爷爷,热茶",
        audioToSpeak = "爷爷喜欢喝热茶。"
    ),
    Exercise(
        id = "u17_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶做饭很好吃",
        targetPinyin = "Nǎinai zuòfàn hěn hǎochī",
        targetTranslation = "Masakan nenek sangat enak.",
        sentenceWithBlank = "____ 做饭 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "好吃:hǎochī", "做饭:zuòfàn", "很:hěn"),
        correctAnswer = "奶奶,好吃",
        audioToSpeak = "奶奶做饭很好吃。"
    ),
    Exercise(
        id = "u17_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s1_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u17_s1_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u17_s1_p1_p1_1", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s1_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u17_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s1_p1_p2_1", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s1_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u17_s1_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u17_s1_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u17_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丈夫",
        targetPinyin = "zhàngfu",
        targetTranslation = "suami",
        correctAnswer = "suami",
        audioToSpeak = "丈夫",
        pictureOptions = listOf(
            PictureOption("u17_s1_p1_q3_pc1_opt4", "suami", "", R.drawable.art_rel_couple, true),
            PictureOption("u17_s1_p1_q3_pc1_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u17_s1_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u17_s1_p1_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u17_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妻子",
        targetPinyin = "qīzi",
        targetTranslation = "istri",
        correctAnswer = "istri",
        audioToSpeak = "妻子",
        pictureOptions = listOf(
            PictureOption("u17_s1_p1_q3_pc2_opt3", "istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u17_s1_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u17_s1_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u17_s1_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u17_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s1_p1_q3_1", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s1_p1_q3_2", "奶奶", "nǎinai", "nenek"),
            MatchPairItem("u17_s1_p1_q3_3", "丈夫", "zhàngfu", "suami"),
            MatchPairItem("u17_s1_p1_q3_4", "妻子", "qīzi", "istri")
        )
    ),
    Exercise(
        id = "u17_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kakek",
        sentenceWithBlank = "爷爷 (________)",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        correctAnswer = "yeye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "爷爷"
    ),
    Exercise(
        id = "u17_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nenek",
        sentenceWithBlank = "奶奶 (________)",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        correctAnswer = "nainai",
        keyboardKeys = listOf("n", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "奶奶"
    ),
    Exercise(
        id = "u17_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 喜欢 喝 热茶",
        targetPinyin = "Yéye xǐhuan hē rèchá",
        targetTranslation = "Kakek suka minum teh hangat.",
        options = listOf(
            "Kakek suka minum teh hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek suka minum teh hangat.",
        audioToSpeak = "爷爷喜欢喝热茶。"
    ),
    Exercise(
        id = "u17_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 做饭 很 好吃",
        targetPinyin = "Nǎinai zuòfàn hěn hǎochī",
        targetTranslation = "Masakan nenek sangat enak.",
        options = listOf(
            "Masakan nenek sangat enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masakan nenek sangat enak.",
        audioToSpeak = "奶奶做饭很好吃。"
    ),
    Exercise(
        id = "u17_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爷爷 喜欢 喝 热茶",
        targetPinyin = "Yéye xǐhuan hē rèchá",
        targetTranslation = "Kakek suka minum teh hangat.",
        sentenceWithBlank = "________ suka minum teh hangat.",
        options = listOf("nenek", "kakek", "suami", "istri"),
        correctAnswer = "kakek",
        audioToSpeak = "爷爷喜欢喝热茶。"
    ),
    Exercise(
        id = "u17_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek suka minum teh hangat.",
        targetHanzi = "爷爷 喜欢 喝 热茶",
        targetPinyin = "Yéye xǐhuan hē rèchá",
        wordChips = listOf("喝:hē", "热茶:rèchá", "喜欢:xǐhuan", "爷爷:Yéye"),
        correctAnswer = "爷爷,喜欢,喝,热茶",
        illustrationRes = 0,
        audioToSpeak = "爷爷喜欢喝热茶。"
    ),
    Exercise(
        id = "u17_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Masakan nenek sangat enak.",
        targetHanzi = "奶奶 做饭 很 好吃",
        targetPinyin = "Nǎinai zuòfàn hěn hǎochī",
        wordChips = listOf("做饭:zuòfàn", "很:hěn", "好吃:hǎochī", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,做饭,很,好吃",
        audioToSpeak = "奶奶做饭很好吃。"
    )
)

val bab17Stage1Part2Exercises = listOf(
    Exercise(
        id = "u17_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s1_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u17_s1_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u17_s1_p2_p1_1", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s1_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u17_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s1_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u17_s1_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u17_s1_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u17_s1_p2_p2_1", "nenek", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u17_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丈夫",
        targetPinyin = "zhàngfu",
        targetTranslation = "suami",
        correctAnswer = "suami",
        audioToSpeak = "丈夫",
        pictureOptions = listOf(
            PictureOption("u17_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u17_s1_p2_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u17_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u17_s1_p2_q3_pc1_opt1", "suami", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u17_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妻子",
        targetPinyin = "qīzi",
        targetTranslation = "istri",
        correctAnswer = "istri",
        audioToSpeak = "妻子",
        pictureOptions = listOf(
            PictureOption("u17_s1_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u17_s1_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u17_s1_p2_q3_pc2_opt3", "istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u17_s1_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u17_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s1_p2_q3_1", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s1_p2_q3_2", "奶奶", "nǎinai", "nenek"),
            MatchPairItem("u17_s1_p2_q3_3", "丈夫", "zhàngfu", "suami"),
            MatchPairItem("u17_s1_p2_q3_4", "妻子", "qīzi", "istri")
        )
    ),
    Exercise(
        id = "u17_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kakek",
        sentenceWithBlank = "爷爷 (________)",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        correctAnswer = "yeye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "爷爷"
    ),
    Exercise(
        id = "u17_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nenek",
        sentenceWithBlank = "奶奶 (________)",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        correctAnswer = "nainai",
        keyboardKeys = listOf("n", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "奶奶"
    ),
    Exercise(
        id = "u17_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 去看 爷爷 和 奶奶",
        targetPinyin = "Zhōumò wǒ qùkàn yéye hé nǎinai",
        targetTranslation = "Akhir pekan saya mengunjungi kakek dan nenek.",
        options = listOf(
            "Akhir pekan saya mengunjungi kakek dan nenek.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya mengunjungi kakek dan nenek.",
        audioToSpeak = "周末我去看爷爷和奶奶。"
    ),
    Exercise(
        id = "u17_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 奶奶 每天 早上 都去 公园",
        targetPinyin = "Yéye nǎinai měitiān zǎoshang dōuqù gōngyuán",
        targetTranslation = "Kakek dan nenek setiap pagi selalu pergi ke taman.",
        options = listOf(
            "Kakek dan nenek setiap pagi selalu pergi ke taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek dan nenek setiap pagi selalu pergi ke taman.",
        audioToSpeak = "爷爷奶奶每天早上都去公园。"
    ),
    Exercise(
        id = "u17_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我 去看 爷爷 和 奶奶",
        targetPinyin = "Zhōumò wǒ qùkàn yéye hé nǎinai",
        targetTranslation = "Akhir pekan saya mengunjungi kakek dan nenek.",
        sentenceWithBlank = "Akhir pekan saya mengunjungi ________ dan nenek.",
        options = listOf("nenek", "kakek", "istri", "suami"),
        correctAnswer = "kakek",
        audioToSpeak = "周末我去看爷爷和奶奶。"
    ),
    Exercise(
        id = "u17_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya mengunjungi kakek dan nenek.",
        targetHanzi = "周末 我 去看 爷爷 和 奶奶",
        targetPinyin = "Zhōumò wǒ qùkàn yéye hé nǎinai",
        wordChips = listOf("去看:qùkàn", "周末:Zhōumò", "我:wǒ", "和:hé", "奶奶:nǎinai", "爷爷:yéye"),
        correctAnswer = "周末,我,去看,爷爷,和,奶奶",
        illustrationRes = 0,
        audioToSpeak = "周末我去看爷爷和奶奶。"
    ),
    Exercise(
        id = "u17_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakek dan nenek setiap pagi selalu pergi ke taman.",
        targetHanzi = "爷爷 奶奶 每天 早上 都去 公园",
        targetPinyin = "Yéye nǎinai měitiān zǎoshang dōuqù gōngyuán",
        wordChips = listOf("奶奶:nǎinai", "公园:gōngyuán", "每天:měitiān", "早上:zǎoshang", "都去:dōuqù", "爷爷:Yéye"),
        correctAnswer = "爷爷,奶奶,每天,早上,都去,公园",
        audioToSpeak = "爷爷奶奶每天早上都去公园。"
    )
)
