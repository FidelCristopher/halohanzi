package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab208Stage5Part1Exercises = listOf(
    Exercise(
        id = "u208_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐周末去理发店染了棕色头发",
        targetPinyin = "Jiějie zhōumò qù lǐfàdiàn rǎn le zōngsè tóufa",
        targetTranslation = "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
        dialogueSpeakerText = "评价一个人不能只看外表",
        dialogueSpeakerPinyin = "Píngjià yígè rén bùnéng zhǐ kàn wàibiǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("周末:zhōumò", "棕色:zōngsè", "姐姐:Jiějie", "染:rǎn", "了:le", "理发店:lǐfàdiàn", "去:qù", "头发:tóufa"),
        correctAnswer = "姐姐,周末,去,理发店,染,了,棕色,头发",
        audioToSpeak = "姐姐周末去理发店染了棕色头发"
    ),
    Exercise(
        id = "u208_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "评价一个人不能只看外表",
        targetPinyin = "Píngjià yígè rén bùnéng zhǐ kàn wàibiǎo",
        targetTranslation = "Menilai seseorang tidak boleh hanya melihat penampilan luar.",
        dialogueSpeakerText = "姐姐周末去理发店染了棕色头发",
        dialogueSpeakerPinyin = "Jiějie zhōumò qù lǐfàdiàn rǎn le zōngsè tóufa",
        dialogueBlankIsFirst = false,
        wordChips = listOf("评价:Píngjià", "人:rén", "看:kàn", "只:zhǐ", "外表:wàibiǎo", "不能:bùnéng", "一个:yígè"),
        correctAnswer = "评价,一个,人,不能,只,看,外表",
        audioToSpeak = "评价一个人不能只看外表"
    ),
    Exercise(
        id = "u208_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐周末去理发店染了棕色头发",
        targetPinyin = "Jiějie zhōumò qù lǐfàdiàn rǎn le zōngsè tóufa",
        targetTranslation = "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
        sentenceWithBlank = "____ 周末 去 理发店 染 了 棕色 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "头发:tóufa", "周末:zhōumò", "棕色:zōngsè"),
        correctAnswer = "姐姐,头发",
        audioToSpeak = "姐姐周末去理发店染了棕色头发"
    ),
    Exercise(
        id = "u208_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "评价一个人不能只看外表",
        targetPinyin = "Píngjià yígè rén bùnéng zhǐ kàn wàibiǎo",
        targetTranslation = "Menilai seseorang tidak boleh hanya melihat penampilan luar.",
        sentenceWithBlank = "____ 一个 人 不能 只 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("评价:Píngjià", "外表:wàibiǎo", "人:rén", "看:kàn"),
        correctAnswer = "评价,外表",
        audioToSpeak = "评价一个人不能只看外表"
    ),
    Exercise(
        id = "u208_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "染",
        targetPinyin = "rǎn",
        targetTranslation = "mewarnai / terpapar",
        correctAnswer = "mewarnai / terpapar",
        audioToSpeak = "染",
        pictureOptions = listOf(
            PictureOption("u208_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u208_s5_p1_opt1_1", "mewarnai / terpapar", "", R.drawable.art_body_hair, true),
            PictureOption("u208_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u208_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u208_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外表",
        targetPinyin = "wàibiǎo",
        targetTranslation = "penampilan luar",
        correctAnswer = "penampilan luar",
        audioToSpeak = "外表",
        pictureOptions = listOf(
            PictureOption("u208_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u208_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u208_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u208_s5_p1_opt2_1", "penampilan luar", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u208_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炎热",
        targetPinyin = "yánrè",
        targetTranslation = "panas terik",
        correctAnswer = "panas terik",
        audioToSpeak = "炎热",
        pictureOptions = listOf(
            PictureOption("u208_s5_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u208_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u208_s5_p1_q3_pc1_opt1", "panas terik", "", R.drawable.art_weather_hot, true),
            PictureOption("u208_s5_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u208_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s5_p1_m3_1", "染", "rǎn", "mewarnai / terpapar"),
            MatchPairItem("u208_s5_p1_m3_2", "外表", "wàibiǎo", "penampilan luar"),
            MatchPairItem("u208_s5_p1_m3_3", "炎热", "yánrè", "panas terik")
        )
    ),

    Exercise(
        id = "u208_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewarnai / terpapar",
        sentenceWithBlank = "染 (________)",
        targetHanzi = "染",
        targetPinyin = "rǎn",
        correctAnswer = "ran",
        keyboardKeys = listOf("r", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "染"
    ),

    Exercise(
        id = "u208_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penampilan luar",
        sentenceWithBlank = "外表 (________)",
        targetHanzi = "外表",
        targetPinyin = "wàibiǎo",
        correctAnswer = "waibiao",
        keyboardKeys = listOf("w", "a", "i", "b", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "外表"
    ),

    Exercise(
        id = "u208_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 周末 去 理发店 染 了 棕色 头发",
        targetPinyin = "Jiějie zhōumò qù lǐfàdiàn rǎn le zōngsè tóufa",
        targetTranslation = "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
        correctAnswer = "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
        audioToSpeak = "姐姐周末去理发店染了棕色头发",
        options = listOf(
            "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
            "Saat gusi meradang kurangi makan makanan pedas.",
            "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
            "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas."
        )
    ),

    Exercise(
        id = "u208_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "评价 一个 人 不能 只 看 外表",
        targetPinyin = "Píngjià yígè rén bùnéng zhǐ kàn wàibiǎo",
        targetTranslation = "Menilai seseorang tidak boleh hanya melihat penampilan luar.",
        correctAnswer = "Menilai seseorang tidak boleh hanya melihat penampilan luar.",
        illustrationRes = 0,
        audioToSpeak = "评价一个人不能只看外表",
        options = listOf(
            "Menilai seseorang tidak boleh hanya melihat penampilan luar.",
            "Musim panas yang terik makan sepotong semangka dingin sungguh segar.",
            "Meski penampilan luarnya serius sebenarnya hatinya sangat lembut.",
            "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa."
        )
    ),

    Exercise(
        id = "u208_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
        targetHanzi = "姐姐 周末 去 理发店 染 了 棕色 头发",
        targetPinyin = "Jiějie zhōumò qù lǐfàdiàn rǎn le zōngsè tóufa",
        wordChips = listOf("周末:zhōumò", "棕色:zōngsè", "姐姐:Jiějie", "染:rǎn", "了:le", "理发店:lǐfàdiàn", "去:qù", "头发:tóufa"),
        correctAnswer = "姐姐,周末,去,理发店,染,了,棕色,头发",
        illustrationRes = 0,
        audioToSpeak = "姐姐周末去理发店染了棕色头发"
    ),

    Exercise(
        id = "u208_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menilai seseorang tidak boleh hanya melihat penampilan luar.",
        targetHanzi = "评价 一个 人 不能 只 看 外表",
        targetPinyin = "Píngjià yígè rén bùnéng zhǐ kàn wàibiǎo",
        wordChips = listOf("评价:Píngjià", "人:rén", "看:kàn", "只:zhǐ", "外表:wàibiǎo", "不能:bùnéng", "一个:yígè"),
        correctAnswer = "评价,一个,人,不能,只,看,外表",
        audioToSpeak = "评价一个人不能只看外表"
    )
)

val bab208Stage5Part2Exercises = listOf(
    Exercise(
        id = "u208_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外表",
        targetPinyin = "wàibiǎo",
        targetTranslation = "penampilan luar",
        correctAnswer = "penampilan luar",
        audioToSpeak = "外表",
        pictureOptions = listOf(
            PictureOption("u208_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u208_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u208_s5_p2_opt1_1", "penampilan luar", "", R.drawable.art_body_face, true),
            PictureOption("u208_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u208_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炎热",
        targetPinyin = "yánrè",
        targetTranslation = "panas terik",
        correctAnswer = "panas terik",
        audioToSpeak = "炎热",
        pictureOptions = listOf(
            PictureOption("u208_s5_p2_opt2_1", "panas terik", "", R.drawable.art_weather_hot, true),
            PictureOption("u208_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u208_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u208_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u208_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "染",
        targetPinyin = "rǎn",
        targetTranslation = "mewarnai / terpapar",
        correctAnswer = "mewarnai / terpapar",
        audioToSpeak = "染",
        pictureOptions = listOf(
            PictureOption("u208_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u208_s5_p2_q3_pc1_opt3", "mewarnai / terpapar", "", R.drawable.art_body_hair, true),
            PictureOption("u208_s5_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u208_s5_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u208_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s5_p2_m3_1", "染", "rǎn", "mewarnai / terpapar"),
            MatchPairItem("u208_s5_p2_m3_2", "外表", "wàibiǎo", "penampilan luar"),
            MatchPairItem("u208_s5_p2_m3_3", "炎热", "yánrè", "panas terik")
        )
    ),

    Exercise(
        id = "u208_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penampilan luar",
        sentenceWithBlank = "外表 (________)",
        targetHanzi = "外表",
        targetPinyin = "wàibiǎo",
        correctAnswer = "waibiao",
        keyboardKeys = listOf("w", "a", "i", "b", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "外表"
    ),

    Exercise(
        id = "u208_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panas terik",
        sentenceWithBlank = "炎热 (________)",
        targetHanzi = "炎热",
        targetPinyin = "yánrè",
        correctAnswer = "yanre",
        keyboardKeys = listOf("y", "a", "n", "r", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "炎热"
    ),

    Exercise(
        id = "u208_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "炎热 的 夏天 来 一 块 冰 西瓜 真 舒服",
        targetPinyin = "Yánrè de xiàtiān lái yí kuài bīng xīguā zhēn shūfu",
        targetTranslation = "Musim panas yang terik makan sepotong semangka dingin sungguh segar.",
        correctAnswer = "Musim panas yang terik makan sepotong semangka dingin sungguh segar.",
        audioToSpeak = "炎热的夏天来一块冰西瓜真舒服",
        options = listOf(
            "Musim panas yang terik makan sepotong semangka dingin sungguh segar.",
            "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
            "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
            "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik."
        )
    ),

    Exercise(
        id = "u208_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 他 外表 严肃 其实 内心 很 温柔",
        targetPinyin = "Suīrán tā wàibiǎo yánsù qíshí nèixīn hěn wēnróu",
        targetTranslation = "Meski penampilan luarnya serius sebenarnya hatinya sangat lembut.",
        correctAnswer = "Meski penampilan luarnya serius sebenarnya hatinya sangat lembut.",
        illustrationRes = 0,
        audioToSpeak = "虽然他外表严肃其实内心很温柔",
        options = listOf(
            "Meski penampilan luarnya serius sebenarnya hatinya sangat lembut.",
            "Musim panas yang terik makan sepotong semangka dingin sungguh segar.",
            "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa.",
            "Memakai grafik menampilkan data membuat laporan lebih jelas."
        )
    ),

    Exercise(
        id = "u208_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas yang terik makan sepotong semangka dingin sungguh segar.",
        targetHanzi = "炎热 的 夏天 来 一 块 冰 西瓜 真 舒服",
        targetPinyin = "Yánrè de xiàtiān lái yí kuài bīng xīguā zhēn shūfu",
        wordChips = listOf("来:lái", "舒服:shūfu", "真:zhēn", "冰:bīng", "的:de", "炎热:Yánrè", "一:yí", "西瓜:xīguā", "夏天:xiàtiān", "块:kuài"),
        correctAnswer = "炎热,的,夏天,来,一,块,冰,西瓜,真,舒服",
        illustrationRes = 0,
        audioToSpeak = "炎热的夏天来一块冰西瓜真舒服"
    ),

    Exercise(
        id = "u208_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski penampilan luarnya serius sebenarnya hatinya sangat lembut.",
        targetHanzi = "虽然 他 外表 严肃 其实 内心 很 温柔",
        targetPinyin = "Suīrán tā wàibiǎo yánsù qíshí nèixīn hěn wēnróu",
        wordChips = listOf("外表:wàibiǎo", "温柔:wēnróu", "很:hěn", "内心:nèixīn", "虽然:Suīrán", "严肃:yánsù", "其实:qíshí", "他:tā"),
        correctAnswer = "虽然,他,外表,严肃,其实,内心,很,温柔",
        audioToSpeak = "虽然他外表严肃其实内心很温柔"
    )
)
