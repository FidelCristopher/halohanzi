package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab73Stage3Part1Exercises = listOf(
    Exercise(
        id = "u73_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "酒店提供免费早餐。",
        targetPinyin = "Jiǔdiàn tígōng miǎnfèi zǎocān.",
        targetTranslation = "Hotel menyediakan sarapan gratis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("免费:miǎnfèi", "酒店:Jiǔdiàn", "早餐。:zǎocān.", "提供:tígōng"),
        correctAnswer = "酒店,提供,免费,早餐。",
        audioToSpeak = "酒店提供免费早餐。"
    ),
    Exercise(
        id = "u73_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的菜很多样。",
        targetPinyin = "Zhèlǐ de cài hěn duōyàng.",
        targetTranslation = "Makanan di sini sangat beragam.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "很:hěn", "菜:cài", "多样。:duōyàng.", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,菜,很,多样。",
        audioToSpeak = "这里的菜很多样。"
    ),
    Exercise(
        id = "u73_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "酒店提供免费早餐。",
        targetPinyin = "Jiǔdiàn tígōng miǎnfèi zǎocān.",
        targetTranslation = "Hotel menyediakan sarapan gratis.",
        sentenceWithBlank = "____ 提供 免费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("酒店:Jiǔdiàn", "早餐。:zǎocān.", "免费:miǎnfèi", "提供:tígōng"),
        correctAnswer = "酒店,早餐。",
        audioToSpeak = "酒店提供免费早餐。"
    ),
    Exercise(
        id = "u73_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的菜很多样。",
        targetPinyin = "Zhèlǐ de cài hěn duōyàng.",
        targetTranslation = "Makanan di sini sangat beragam.",
        sentenceWithBlank = "____ 的 菜 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "多样。:duōyàng.", "的:de", "很:hěn"),
        correctAnswer = "这里,多样。",
        audioToSpeak = "这里的菜很多样。"
    ),
    Exercise(
        id = "u73_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提供",
        targetPinyin = "tígōng",
        targetTranslation = "Menyediakan / menawarkan",
        correctAnswer = "Menyediakan / menawarkan",
        audioToSpeak = "提供",
        pictureOptions = listOf(
            PictureOption("u73_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u73_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u73_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u73_s3_p1_opt1_1", "Menyediakan / menawarkan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u73_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获得",
        targetPinyin = "huòdé",
        targetTranslation = "Memperoleh / meraih",
        correctAnswer = "Memperoleh / meraih",
        audioToSpeak = "获得",
        pictureOptions = listOf(
            PictureOption("u73_s3_p1_opt2_1", "Memperoleh / meraih", "", R.drawable.art_digi_internet, true),
            PictureOption("u73_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u73_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u73_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u73_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多样",
        targetPinyin = "duōyàng",
        targetTranslation = "Beragam / bervariasi",
        correctAnswer = "Beragam / bervariasi",
        audioToSpeak = "多样",
        pictureOptions = listOf(
            PictureOption("u73_s3_p1_q3_pc1_opt1", "Beragam / bervariasi", "", R.drawable.art_edu_school, true),
            PictureOption("u73_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u73_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u73_s3_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u73_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s3_p1_m3_1", "提供", "tígōng", "Menyediakan / menawarkan"),
            MatchPairItem("u73_s3_p1_m3_2", "获得", "huòdé", "Memperoleh / meraih"),
            MatchPairItem("u73_s3_p1_m3_3", "多样", "duōyàng", "Beragam / bervariasi")
        )
    ),

    Exercise(
        id = "u73_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyediakan / menawarkan",
        sentenceWithBlank = "提供 (________)",
        targetHanzi = "提供",
        targetPinyin = "tígōng",
        correctAnswer = "tigong",
        keyboardKeys = listOf("t", "i", "g", "o", "n", "a", "e", "u", "h", "s", "l", "m"),
        audioToSpeak = "提供"
    ),

    Exercise(
        id = "u73_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperoleh / meraih",
        sentenceWithBlank = "获得 (________)",
        targetHanzi = "获得",
        targetPinyin = "huòdé",
        correctAnswer = "huode",
        keyboardKeys = listOf("h", "u", "o", "d", "e", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "获得"
    ),

    Exercise(
        id = "u73_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "酒店 提供 免费 早餐。",
        targetPinyin = "Jiǔdiàn tígōng miǎnfèi zǎocān.",
        targetTranslation = "Hotel menyediakan sarapan gratis.",
        correctAnswer = "Hotel menyediakan sarapan gratis.",
        audioToSpeak = "酒店提供免费早餐。",
        options = listOf(
            "Hotel menyediakan sarapan gratis.",
            "Perusahaan memasang iklan di televisi.",
            "Makanan di sini sangat beragam.",
            "Dia berusaha keras memperoleh pengakuan semua orang."
        )
    ),

    Exercise(
        id = "u73_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 的 菜 很 多样。",
        targetPinyin = "Zhèlǐ de cài hěn duōyàng.",
        targetTranslation = "Makanan di sini sangat beragam.",
        correctAnswer = "Makanan di sini sangat beragam.",
        illustrationRes = 0,
        audioToSpeak = "这里的菜很多样。",
        options = listOf(
            "Makanan di sini sangat beragam.",
            "Jangan pernah menyerah!",
            "Akhirnya kita berhasil.",
            "Suhu udara hari ini lebih rendah dari nol derajat."
        )
    ),

    Exercise(
        id = "u73_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hotel menyediakan sarapan gratis.",
        targetHanzi = "酒店 提供 免费 早餐。",
        targetPinyin = "Jiǔdiàn tígōng miǎnfèi zǎocān.",
        wordChips = listOf("免费:miǎnfèi", "酒店:Jiǔdiàn", "早餐。:zǎocān.", "提供:tígōng"),
        correctAnswer = "酒店,提供,免费,早餐。",
        illustrationRes = 0,
        audioToSpeak = "酒店提供免费早餐。"
    ),

    Exercise(
        id = "u73_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan di sini sangat beragam.",
        targetHanzi = "这里 的 菜 很 多样。",
        targetPinyin = "Zhèlǐ de cài hěn duōyàng.",
        wordChips = listOf("的:de", "很:hěn", "菜:cài", "多样。:duōyàng.", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,菜,很,多样。",
        audioToSpeak = "这里的菜很多样。"
    )
)

val bab73Stage3Part2Exercises = listOf(
    Exercise(
        id = "u73_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获得",
        targetPinyin = "huòdé",
        targetTranslation = "Memperoleh / meraih",
        correctAnswer = "Memperoleh / meraih",
        audioToSpeak = "获得",
        pictureOptions = listOf(
            PictureOption("u73_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u73_s3_p2_opt1_1", "Memperoleh / meraih", "", R.drawable.art_digi_internet, true),
            PictureOption("u73_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u73_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u73_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多样",
        targetPinyin = "duōyàng",
        targetTranslation = "Beragam / bervariasi",
        correctAnswer = "Beragam / bervariasi",
        audioToSpeak = "多样",
        pictureOptions = listOf(
            PictureOption("u73_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u73_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u73_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u73_s3_p2_opt2_1", "Beragam / bervariasi", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u73_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提供",
        targetPinyin = "tígōng",
        targetTranslation = "Menyediakan / menawarkan",
        correctAnswer = "Menyediakan / menawarkan",
        audioToSpeak = "提供",
        pictureOptions = listOf(
            PictureOption("u73_s3_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u73_s3_p2_q3_pc1_opt1", "Menyediakan / menawarkan", "", R.drawable.art_fam_home, true),
            PictureOption("u73_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u73_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u73_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s3_p2_m3_1", "提供", "tígōng", "Menyediakan / menawarkan"),
            MatchPairItem("u73_s3_p2_m3_2", "获得", "huòdé", "Memperoleh / meraih"),
            MatchPairItem("u73_s3_p2_m3_3", "多样", "duōyàng", "Beragam / bervariasi")
        )
    ),

    Exercise(
        id = "u73_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperoleh / meraih",
        sentenceWithBlank = "获得 (________)",
        targetHanzi = "获得",
        targetPinyin = "huòdé",
        correctAnswer = "huode",
        keyboardKeys = listOf("h", "u", "o", "d", "e", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "获得"
    ),

    Exercise(
        id = "u73_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beragam / bervariasi",
        sentenceWithBlank = "多样 (________)",
        targetHanzi = "多样",
        targetPinyin = "duōyàng",
        correctAnswer = "duoyang",
        keyboardKeys = listOf("d", "u", "o", "y", "a", "n", "g", "e", "i", "h", "s", "t"),
        audioToSpeak = "多样"
    ),

    Exercise(
        id = "u73_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 努力 获得 了 大家的 认可。",
        targetPinyin = "Tā nǔlì huòdé le dàjiāde rènkě.",
        targetTranslation = "Dia berusaha keras memperoleh pengakuan semua orang.",
        correctAnswer = "Dia berusaha keras memperoleh pengakuan semua orang.",
        audioToSpeak = "他努力获得了大家的认可。",
        options = listOf(
            "Dia berusaha keras memperoleh pengakuan semua orang.",
            "Hotel menyediakan sarapan gratis.",
            "Makanan di sini sangat beragam.",
            "Perusahaan menyediakan banyak kesempatan bagi karyawan."
        )
    ),

    Exercise(
        id = "u73_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 为 员工 提供 很多 机会。",
        targetPinyin = "Gōngsī wèi yuángōng tígōng hěnduō jīhuì.",
        targetTranslation = "Perusahaan menyediakan banyak kesempatan bagi karyawan.",
        correctAnswer = "Perusahaan menyediakan banyak kesempatan bagi karyawan.",
        illustrationRes = 0,
        audioToSpeak = "公司为员工提供很多机会。",
        options = listOf(
            "Perusahaan menyediakan banyak kesempatan bagi karyawan.",
            "Akhirnya kita berhasil.",
            "Suhu udara hari ini lebih rendah dari nol derajat.",
            "Jika tidak menyerah, akhirnya pasti berhasil."
        )
    ),

    Exercise(
        id = "u73_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berusaha keras memperoleh pengakuan semua orang.",
        targetHanzi = "他 努力 获得 了 大家的 认可。",
        targetPinyin = "Tā nǔlì huòdé le dàjiāde rènkě.",
        wordChips = listOf("认可。:rènkě.", "努力:nǔlì", "获得:huòdé", "了:le", "他:Tā", "大家的:dàjiāde"),
        correctAnswer = "他,努力,获得,了,大家的,认可。",
        illustrationRes = 0,
        audioToSpeak = "他努力获得了大家的认可。"
    ),

    Exercise(
        id = "u73_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan menyediakan banyak kesempatan bagi karyawan.",
        targetHanzi = "公司 为 员工 提供 很多 机会。",
        targetPinyin = "Gōngsī wèi yuángōng tígōng hěnduō jīhuì.",
        wordChips = listOf("为:wèi", "机会。:jīhuì.", "员工:yuángōng", "提供:tígōng", "很多:hěnduō", "公司:Gōngsī"),
        correctAnswer = "公司,为,员工,提供,很多,机会。",
        audioToSpeak = "公司为员工提供很多机会。"
    )
)
