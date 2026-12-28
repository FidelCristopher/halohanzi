package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 256 - Stage 7: Kuntum Bunga & Menggali
 * Kosakata: 花朵 (huāduǒ), 挖 (wā)
 */

val bab256Stage7Part1Exercises = listOf(
    Exercise(
        id = "u256_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花朵",
        targetPinyin = "huāduǒ",
        targetTranslation = "kuntum bunga",
        correctAnswer = "kuntum bunga",
        audioToSpeak = "花朵",
        pictureOptions = listOf(
            PictureOption("u256_s7_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u256_s7_p1_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u256_s7_p1_p1_1", "kuntum bunga", "", R.drawable.art_nature_flower, true),
            PictureOption("u256_s7_p1_p1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u256_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挖",
        targetPinyin = "wā",
        targetTranslation = "menggali",
        correctAnswer = "menggali",
        audioToSpeak = "挖",
        pictureOptions = listOf(
            PictureOption("u256_s7_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u256_s7_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u256_s7_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u256_s7_p1_p2_1", "menggali", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u256_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s7_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u256_s7_p1_q3_pc1_opt4", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s7_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u256_s7_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u256_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s7_p1_q3_pc2_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u256_s7_p1_q3_pc2_opt4", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s7_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u256_s7_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u256_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s7_p1_q3_1", "花朵", "huāduǒ", "kuntum bunga"),
            MatchPairItem("u256_s7_p1_q3_2", "挖", "wā", "menggali"),
            MatchPairItem("u256_s7_p1_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s7_p1_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuntum bunga",
        sentenceWithBlank = "花朵 (________)",
        targetHanzi = "花朵",
        targetPinyin = "huāduǒ",
        correctAnswer = "huaduo",
        keyboardKeys = listOf("h", "u", "a", "d", "o", "e", "i", "b", "g", "j", "l", "m"),
        audioToSpeak = "花朵"
    ),
    Exercise(
        id = "u256_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggali",
        sentenceWithBlank = "挖 (________)",
        targetHanzi = "挖",
        targetPinyin = "wā",
        correctAnswer = "wa",
        keyboardKeys = listOf("w", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "挖"
    ),
    Exercise(
        id = "u256_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 来了 公园 里 盛开 着 五颜六色的 花朵",
        targetPinyin = "Chūntiān láile gōngyuán lǐ shèngkāi zhe wǔyánliùsède huāduǒ",
        targetTranslation = "Musim semi tiba, di taman bermekaran bunga warna-warni.",
        options = listOf(
            "Musim semi tiba, di taman bermekaran bunga warna-warni.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi tiba, di taman bermekaran bunga warna-warni.",
        audioToSpeak = "春天来了公园里盛开着五颜六色的花朵。"
    ),
    Exercise(
        id = "u256_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子们 在 沙滩 上 开心地 挖 沙堡",
        targetPinyin = "Háizimen zài shātān shàng kāixīnde wā shābǎo",
        targetTranslation = "Anak-anak dengan gembira menggali pasir membuat istana di pantai.",
        options = listOf(
            "Anak-anak dengan gembira menggali pasir membuat istana di pantai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak-anak dengan gembira menggali pasir membuat istana di pantai.",
        audioToSpeak = "孩子们在沙滩上开心地挖沙堡。"
    ),
    Exercise(
        id = "u256_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 来了 公园 里 盛开 着 五颜六色的 花朵",
        targetPinyin = "Chūntiān láile gōngyuán lǐ shèngkāi zhe wǔyánliùsède huāduǒ",
        targetTranslation = "Musim semi tiba, di taman bermekaran bunga warna-warni.",
        sentenceWithBlank = "Musim semi tiba, di taman bermekaran bunga warna-warni. (arti 花朵 = ________)",
        options = listOf("melanjutkan studi", "kuntum bunga", "gelar akademik", "dosen pembimbing"),
        correctAnswer = "kuntum bunga",
        audioToSpeak = "春天来了公园里盛开着五颜六色的花朵。"
    ),
    Exercise(
        id = "u256_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, di taman bermekaran bunga warna-warni.",
        targetHanzi = "春天 来了 公园 里 盛开 着 五颜六色的 花朵",
        targetPinyin = "Chūntiān láile gōngyuán lǐ shèngkāi zhe wǔyánliùsède huāduǒ",
        wordChips = listOf("盛开:shèngkāi", "来了:láile", "着:zhe", "里:lǐ", "花朵:huāduǒ", "五颜六色的:wǔyánliùsède", "春天:Chūntiān", "公园:gōngyuán"),
        correctAnswer = "春天,来了,公园,里,盛开,着,五颜六色的,花朵",
        illustrationRes = 0,
        audioToSpeak = "春天来了公园里盛开着五颜六色的花朵。"
    ),
    Exercise(
        id = "u256_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak-anak dengan gembira menggali pasir membuat istana di pantai.",
        targetHanzi = "孩子们 在 沙滩 上 开心地 挖 沙堡",
        targetPinyin = "Háizimen zài shātān shàng kāixīnde wā shābǎo",
        wordChips = listOf("沙滩:shātān", "在:zài", "孩子们:Háizimen", "上:shàng", "沙堡:shābǎo", "挖:wā", "开心地:kāixīnde"),
        correctAnswer = "孩子们,在,沙滩,上,开心地,挖,沙堡",
        audioToSpeak = "孩子们在沙滩上开心地挖沙堡。"
    )
)

val bab256Stage7Part2Exercises = listOf(
    Exercise(
        id = "u256_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花朵",
        targetPinyin = "huāduǒ",
        targetTranslation = "kuntum bunga",
        correctAnswer = "kuntum bunga",
        audioToSpeak = "花朵",
        pictureOptions = listOf(
            PictureOption("u256_s7_p2_p1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u256_s7_p2_p1_1", "kuntum bunga", "", R.drawable.art_nature_flower, true),
            PictureOption("u256_s7_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u256_s7_p2_p1_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u256_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挖",
        targetPinyin = "wā",
        targetTranslation = "menggali",
        correctAnswer = "menggali",
        audioToSpeak = "挖",
        pictureOptions = listOf(
            PictureOption("u256_s7_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u256_s7_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u256_s7_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u256_s7_p2_p2_1", "menggali", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u256_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s7_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u256_s7_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u256_s7_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u256_s7_p2_q3_pc1_opt2", "gelar akademik", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u256_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s7_p2_q3_pc2_opt4", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s7_p2_q3_pc2_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u256_s7_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u256_s7_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u256_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s7_p2_q3_1", "花朵", "huāduǒ", "kuntum bunga"),
            MatchPairItem("u256_s7_p2_q3_2", "挖", "wā", "menggali"),
            MatchPairItem("u256_s7_p2_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s7_p2_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuntum bunga",
        sentenceWithBlank = "花朵 (________)",
        targetHanzi = "花朵",
        targetPinyin = "huāduǒ",
        correctAnswer = "huaduo",
        keyboardKeys = listOf("h", "u", "a", "d", "o", "e", "i", "b", "g", "j", "l", "m"),
        audioToSpeak = "花朵"
    ),
    Exercise(
        id = "u256_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggali",
        sentenceWithBlank = "挖 (________)",
        targetHanzi = "挖",
        targetPinyin = "wā",
        correctAnswer = "wa",
        keyboardKeys = listOf("w", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "挖"
    ),
    Exercise(
        id = "u256_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 露珠 挂在 娇嫩的 花朵 上 格外 美丽",
        targetPinyin = "Qīngchén lùzhū guàzài jiāonènde huāduǒ shàng géwài měilì",
        targetTranslation = "Embun pagi menempel di kuntum bunga yang lembut terlihat sangat indah.",
        options = listOf(
            "Embun pagi menempel di kuntum bunga yang lembut terlihat sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Embun pagi menempel di kuntum bunga yang lembut terlihat sangat indah.",
        audioToSpeak = "清晨露珠挂在娇嫩的花朵上格外美丽。"
    ),
    Exercise(
        id = "u256_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工人 正在 路边 挖坑 准备 种 新 树苗",
        targetPinyin = "Gōngrén zhèngzài lùbiān wākēng zhǔnbèi zhòng xīn shùmiáo",
        targetTranslation = "Pekerja sedang menggali lubang di tepi jalan untuk menanam bibit pohon baru.",
        options = listOf(
            "Pekerja sedang menggali lubang di tepi jalan untuk menanam bibit pohon baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pekerja sedang menggali lubang di tepi jalan untuk menanam bibit pohon baru.",
        audioToSpeak = "工人正在路边挖坑准备种新树苗。"
    ),
    Exercise(
        id = "u256_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "清晨 露珠 挂在 娇嫩的 花朵 上 格外 美丽",
        targetPinyin = "Qīngchén lùzhū guàzài jiāonènde huāduǒ shàng géwài měilì",
        targetTranslation = "Embun pagi menempel di kuntum bunga yang lembut terlihat sangat indah.",
        sentenceWithBlank = "Embun pagi menempel di kuntum bunga yang lembut terlihat sangat indah. (arti 花朵 = ________)",
        options = listOf("kuntum bunga", "melanjutkan studi", "gelar akademik", "dosen pembimbing"),
        correctAnswer = "kuntum bunga",
        audioToSpeak = "清晨露珠挂在娇嫩的花朵上格外美丽。"
    ),
    Exercise(
        id = "u256_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Embun pagi menempel di kuntum bunga yang lembut terlihat sangat indah.",
        targetHanzi = "清晨 露珠 挂在 娇嫩的 花朵 上 格外 美丽",
        targetPinyin = "Qīngchén lùzhū guàzài jiāonènde huāduǒ shàng géwài měilì",
        wordChips = listOf("清晨:Qīngchén", "上:shàng", "露珠:lùzhū", "美丽:měilì", "娇嫩的:jiāonènde", "格外:géwài", "挂在:guàzài", "花朵:huāduǒ"),
        correctAnswer = "清晨,露珠,挂在,娇嫩的,花朵,上,格外,美丽",
        illustrationRes = 0,
        audioToSpeak = "清晨露珠挂在娇嫩的花朵上格外美丽。"
    ),
    Exercise(
        id = "u256_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pekerja sedang menggali lubang di tepi jalan untuk menanam bibit pohon baru.",
        targetHanzi = "工人 正在 路边 挖坑 准备 种 新 树苗",
        targetPinyin = "Gōngrén zhèngzài lùbiān wākēng zhǔnbèi zhòng xīn shùmiáo",
        wordChips = listOf("路边:lùbiān", "工人:Gōngrén", "新:xīn", "树苗:shùmiáo", "挖坑:wākēng", "种:zhòng", "准备:zhǔnbèi", "正在:zhèngzài"),
        correctAnswer = "工人,正在,路边,挖坑,准备,种,新,树苗",
        audioToSpeak = "工人正在路边挖坑准备种新树苗。"
    )
)
