package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 36 - Stage 4: Lokasi, Taman & Kebun Bunga
 * Kosakata: 地点 (dìdiǎn), 园 (yuán), 花园 (huāyuán)
 */

val bab36Stage4Part1Exercises = listOf(
    Exercise(
        id = "u36_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地点",
        targetPinyin = "dìdiǎn",
        targetTranslation = "lokasi / titik tempat",
        correctAnswer = "lokasi / titik tempat",
        audioToSpeak = "地点",
        pictureOptions = listOf(
            PictureOption("u36_s4_p1_p1_1", "lokasi / titik tempat", "", R.drawable.art_city_plaza, true),
            PictureOption("u36_s4_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u36_s4_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u36_s4_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u36_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "园",
        targetPinyin = "yuán",
        targetTranslation = "taman / kebun",
        correctAnswer = "taman / kebun",
        audioToSpeak = "园",
        pictureOptions = listOf(
            PictureOption("u36_s4_p1_p2_1", "taman / kebun", "", R.drawable.art_city_plaza, true),
            PictureOption("u36_s4_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u36_s4_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u36_s4_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u36_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p1_q3_1", "地点", "dìdiǎn", "lokasi / titik tempat"),
            MatchPairItem("u36_s4_p1_q3_2", "园", "yuán", "taman / kebun"),
            MatchPairItem("u36_s4_p1_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s4_p1_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lokasi / titik tempat",
        sentenceWithBlank = "地点 (________)",
        targetHanzi = "地点",
        targetPinyin = "dìdiǎn",
        correctAnswer = "didian",
        keyboardKeys = listOf("d", "i", "a", "n", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "地点"
    ),
    Exercise(
        id = "u36_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman / kebun",
        sentenceWithBlank = "园 (________)",
        targetHanzi = "园",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "园"
    ),
    Exercise(
        id = "u36_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "集合 地点 在 校门口",
        targetPinyin = "Jíhé dìdiǎn zài xiàoménkǒu",
        targetTranslation = "Titik kumpul ada di depan gerbang sekolah.",
        options = listOf(
            "Titik kumpul ada di depan gerbang sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Titik kumpul ada di depan gerbang sekolah.",
        audioToSpeak = "集合地点在校门口。"
    ),
    Exercise(
        id = "u36_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 中心 有 个 花园",
        targetPinyin = "Xiǎoqū zhōngxīn yǒu gè huāyuán",
        targetTranslation = "Di tengah kompleks ada sebuah taman bunga.",
        options = listOf(
            "Di tengah kompleks ada sebuah taman bunga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di tengah kompleks ada sebuah taman bunga.",
        audioToSpeak = "小区中心有个花园。"
    ),
    Exercise(
        id = "u36_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "集合 地点 在 校门口",
        targetPinyin = "Jíhé dìdiǎn zài xiàoménkǒu",
        targetTranslation = "Titik kumpul ada di depan gerbang sekolah.",
        sentenceWithBlank = "Titik kumpul ada di depan gerbang sekolah. (arti 地点 = ________)",
        options = listOf("lokasi", "di sekitar", "kompleks perumahan", "tangga"),
        correctAnswer = "lokasi",
        audioToSpeak = "集合地点在校门口。"
    ),
    Exercise(
        id = "u36_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Titik kumpul ada di depan gerbang sekolah.",
        targetHanzi = "集合 地点 在 校门口",
        targetPinyin = "Jíhé dìdiǎn zài xiàoménkǒu",
        wordChips = listOf("集合:Jíhé", "地点:dìdiǎn", "在:zài", "校门口:xiàoménkǒu"),
        correctAnswer = "集合,地点,在,校门口",
        illustrationRes = 0,
        audioToSpeak = "集合地点在校门口。"
    ),
    Exercise(
        id = "u36_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di tengah kompleks ada sebuah taman bunga.",
        targetHanzi = "小区 中心 有 个 花园",
        targetPinyin = "Xiǎoqū zhōngxīn yǒu gè huāyuán",
        wordChips = listOf("小区:Xiǎoqū", "中心:zhōngxīn", "有:yǒu", "个:gè", "花园:huāyuán"),
        correctAnswer = "小区,中心,有,个,花园",
        audioToSpeak = "小区中心有个花园。"
    )
)

val bab36Stage4Part2Exercises = listOf(
    Exercise(
        id = "u36_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "园",
        targetPinyin = "yuán",
        targetTranslation = "taman / kebun",
        correctAnswer = "taman / kebun",
        audioToSpeak = "园",
        pictureOptions = listOf(
            PictureOption("u36_s4_p2_p1_1", "taman / kebun", "", R.drawable.art_city_plaza, true),
            PictureOption("u36_s4_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u36_s4_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u36_s4_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u36_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花园",
        targetPinyin = "huāyuán",
        targetTranslation = "taman bunga",
        correctAnswer = "taman bunga",
        audioToSpeak = "花园",
        pictureOptions = listOf(
            PictureOption("u36_s4_p2_p2_1", "taman bunga", "", R.drawable.art_city_plaza, true),
            PictureOption("u36_s4_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u36_s4_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u36_s4_p2_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u36_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p2_q3_1", "园", "yuán", "taman / kebun"),
            MatchPairItem("u36_s4_p2_q3_2", "花园", "huāyuán", "taman bunga"),
            MatchPairItem("u36_s4_p2_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s4_p2_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman / kebun",
        sentenceWithBlank = "园 (________)",
        targetHanzi = "园",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "园"
    ),
    Exercise(
        id = "u36_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman bunga",
        sentenceWithBlank = "花园 (________)",
        targetHanzi = "花园",
        targetPinyin = "huāyuán",
        correctAnswer = "huayuan",
        keyboardKeys = listOf("h", "u", "a", "y", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "花园"
    ),
    Exercise(
        id = "u36_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 活动的 时间和 地点已经 发在 群里了",
        targetPinyin = "Míngtiān huódòngde shíjiānhé dìdiǎnyǐjīng fāzài qúnlǐle",
        targetTranslation = "Waktu dan lokasi acara besok sudah dikirim di grup.",
        options = listOf(
            "Waktu dan lokasi acara besok sudah dikirim di grup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu dan lokasi acara besok sudah dikirim di grup.",
        audioToSpeak = "明天活动的时间和地点已经发在群里了。"
    ),
    Exercise(
        id = "u36_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天到了 植物 园和 花园里 百花 盛开",
        targetPinyin = "Chūntiāndàole zhíwù yuánhé huāyuánlǐ bǎihuā shèngkāi",
        targetTranslation = "Musim semi tiba, di kebun raya dan taman bunga bermekaran indah.",
        options = listOf(
            "Musim semi tiba, di kebun raya dan taman bunga bermekaran indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi tiba, di kebun raya dan taman bunga bermekaran indah.",
        audioToSpeak = "春天到了植物园和花园里百花盛开。"
    ),
    Exercise(
        id = "u36_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 活动的 时间和 地点已经 发在 群里了",
        targetPinyin = "Míngtiān huódòngde shíjiānhé dìdiǎnyǐjīng fāzài qúnlǐle",
        targetTranslation = "Waktu dan lokasi acara besok sudah dikirim di grup.",
        sentenceWithBlank = "Waktu dan lokasi acara besok sudah dikirim di grup. (arti 园 = ________)",
        options = listOf("taman", "di sekitar", "kompleks perumahan", "tangga"),
        correctAnswer = "taman",
        audioToSpeak = "明天活动的时间和地点已经发在群里了。"
    ),
    Exercise(
        id = "u36_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktu dan lokasi acara besok sudah dikirim di grup.",
        targetHanzi = "明天 活动的 时间和 地点已经 发在 群里了",
        targetPinyin = "Míngtiān huódòngde shíjiānhé dìdiǎnyǐjīng fāzài qúnlǐle",
        wordChips = listOf("明天:Míngtiān", "活动的:huódòngde", "时间和:shíjiānhé", "地点已经:dìdiǎnyǐjīng", "发在:fāzài", "群里了:qúnlǐle"),
        correctAnswer = "明天,活动的,时间和,地点已经,发在,群里了",
        illustrationRes = 0,
        audioToSpeak = "明天活动的时间和地点已经发在群里了。"
    ),
    Exercise(
        id = "u36_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim semi tiba, di kebun raya dan taman bunga bermekaran indah.",
        targetHanzi = "春天到了 植物 园和 花园里 百花 盛开",
        targetPinyin = "Chūntiāndàole zhíwù yuánhé huāyuánlǐ bǎihuā shèngkāi",
        wordChips = listOf("春天到了:Chūntiāndàole", "植物:zhíwù", "园和:yuánhé", "花园里:huāyuánlǐ", "百花:bǎihuā", "盛开:shèngkāi"),
        correctAnswer = "春天到了,植物,园和,花园里,百花,盛开",
        audioToSpeak = "春天到了植物园和花园里百花盛开。"
    )
)
