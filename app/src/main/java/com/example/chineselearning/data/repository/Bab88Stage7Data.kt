package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage7Part1Exercises = listOf(
    Exercise(
        id = "u88_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "杯子里水满了。",
        targetPinyin = "Bēizi lǐ shuǐ mǎn le.",
        targetTranslation = "Air di dalam gelas sudah penuh.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "里:lǐ", "杯子:Bēizi", "水:shuǐ", "满:mǎn"),
        correctAnswer = "杯子,里,水,满,了。",
        audioToSpeak = "杯子里水满了。"
    ),
    Exercise(
        id = "u88_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个菜油太多。",
        targetPinyin = "Zhège cài yóu tài duō.",
        targetTranslation = "Masakan ini minyaknya terlalu banyak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("菜:cài", "太:tài", "油:yóu", "多。:duō.", "这个:Zhège"),
        correctAnswer = "这个,菜,油,太,多。",
        audioToSpeak = "这个菜油太多。"
    ),
    Exercise(
        id = "u88_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "杯子里水满了。",
        targetPinyin = "Bēizi lǐ shuǐ mǎn le.",
        targetTranslation = "Air di dalam gelas sudah penuh.",
        sentenceWithBlank = "____ 里 水 满 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("杯子:Bēizi", "了。:le.", "里:lǐ", "水:shuǐ"),
        correctAnswer = "杯子,了。",
        audioToSpeak = "杯子里水满了。"
    ),
    Exercise(
        id = "u88_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个菜油太多。",
        targetPinyin = "Zhège cài yóu tài duō.",
        targetTranslation = "Masakan ini minyaknya terlalu banyak.",
        sentenceWithBlank = "____ 菜 油 太 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "多。:duō.", "菜:cài", "太:tài"),
        correctAnswer = "这个,多。",
        audioToSpeak = "这个菜油太多。"
    ),
    Exercise(
        id = "u88_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "油",
        targetPinyin = "yóu",
        targetTranslation = "Minyak",
        correctAnswer = "Minyak",
        audioToSpeak = "油",
        pictureOptions = listOf(
            PictureOption("u88_s7_p1_opt1_1", "Minyak", "", R.drawable.art_food_noodles, true),
            PictureOption("u88_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u88_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u88_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满",
        targetPinyin = "mǎn",
        targetTranslation = "Penuh / terisi",
        correctAnswer = "Penuh / terisi",
        audioToSpeak = "满",
        pictureOptions = listOf(
            PictureOption("u88_s7_p1_opt2_1", "Penuh / terisi", "", R.drawable.art_pos_in, true),
            PictureOption("u88_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u88_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u88_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u88_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s7_p1_m3_1", "油", "yóu", "Minyak"),
            MatchPairItem("u88_s7_p1_m3_2", "满", "mǎn", "Penuh / terisi")
        )
    ),

    Exercise(
        id = "u88_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Minyak",
        sentenceWithBlank = "油 (________)",
        targetHanzi = "油",
        targetPinyin = "yóu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "油"
    ),

    Exercise(
        id = "u88_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penuh / terisi",
        sentenceWithBlank = "满 (________)",
        targetHanzi = "满",
        targetPinyin = "mǎn",
        correctAnswer = "man",
        keyboardKeys = listOf("m", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "满"
    ),

    Exercise(
        id = "u88_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "杯子 里 水 满 了。",
        targetPinyin = "Bēizi lǐ shuǐ mǎn le.",
        targetTranslation = "Air di dalam gelas sudah penuh.",
        correctAnswer = "Air di dalam gelas sudah penuh.",
        audioToSpeak = "杯子里水满了。",
        options = listOf(
            "Air di dalam gelas sudah penuh.",
            "Dari dapur tercium aroma harum.",
            "Masakan ini terlalu pedas.",
            "Secangkir kopi ini agak pahit."
        )
    ),

    Exercise(
        id = "u88_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 菜 油 太 多。",
        targetPinyin = "Zhège cài yóu tài duō.",
        targetTranslation = "Masakan ini minyaknya terlalu banyak.",
        correctAnswer = "Masakan ini minyaknya terlalu banyak.",
        illustrationRes = 0,
        audioToSpeak = "这个菜油太多。",
        options = listOf(
            "Masakan ini minyaknya terlalu banyak.",
            "Saat memasak taruh sedikit garam saja.",
            "Air di dalam gelas sudah penuh.",
            "Hari ini restoran penuh dengan orang."
        )
    ),

    Exercise(
        id = "u88_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air di dalam gelas sudah penuh.",
        targetHanzi = "杯子 里 水 满 了。",
        targetPinyin = "Bēizi lǐ shuǐ mǎn le.",
        wordChips = listOf("了。:le.", "里:lǐ", "杯子:Bēizi", "水:shuǐ", "满:mǎn"),
        correctAnswer = "杯子,里,水,满,了。",
        illustrationRes = 0,
        audioToSpeak = "杯子里水满了。"
    ),

    Exercise(
        id = "u88_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan ini minyaknya terlalu banyak.",
        targetHanzi = "这个 菜 油 太 多。",
        targetPinyin = "Zhège cài yóu tài duō.",
        wordChips = listOf("菜:cài", "太:tài", "油:yóu", "多。:duō.", "这个:Zhège"),
        correctAnswer = "这个,菜,油,太,多。",
        audioToSpeak = "这个菜油太多。"
    )
)

val bab88Stage7Part2Exercises = listOf(
    Exercise(
        id = "u88_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满",
        targetPinyin = "mǎn",
        targetTranslation = "Penuh / terisi",
        correctAnswer = "Penuh / terisi",
        audioToSpeak = "满",
        pictureOptions = listOf(
            PictureOption("u88_s7_p2_opt1_1", "Penuh / terisi", "", R.drawable.art_pos_in, true),
            PictureOption("u88_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u88_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u88_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u88_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "油",
        targetPinyin = "yóu",
        targetTranslation = "Minyak",
        correctAnswer = "Minyak",
        audioToSpeak = "油",
        pictureOptions = listOf(
            PictureOption("u88_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u88_s7_p2_q2_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s7_p2_q2_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u88_s7_p2_q2_pc1_opt1", "Minyak", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u88_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s7_p2_m2_1", "油", "yóu", "Minyak"),
            MatchPairItem("u88_s7_p2_m2_2", "满", "mǎn", "Penuh / terisi")
        )
    ),

    Exercise(
        id = "u88_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penuh / terisi",
        sentenceWithBlank = "满 (________)",
        targetHanzi = "满",
        targetPinyin = "mǎn",
        correctAnswer = "man",
        keyboardKeys = listOf("m", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "满"
    ),

    Exercise(
        id = "u88_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 餐厅 坐 满 了 人。",
        targetPinyin = "Jīntiān cāntīng zuò mǎn le rén.",
        targetTranslation = "Hari ini restoran penuh dengan orang.",
        correctAnswer = "Hari ini restoran penuh dengan orang.",
        audioToSpeak = "今天餐厅坐满了人。",
        options = listOf(
            "Hari ini restoran penuh dengan orang.",
            "Masakan ini terlalu pedas.",
            "Secangkir kopi ini agak pahit.",
            "Jeruk ini asam sekaligus manis."
        )
    ),

    Exercise(
        id = "u88_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "家里 没 油 了， 去 买。",
        targetPinyin = "Jiālǐ méi yóu le, qù mǎi.",
        targetTranslation = "Di rumah minyak sudah habis, ayo beli.",
        correctAnswer = "Di rumah minyak sudah habis, ayo beli.",
        illustrationRes = 0,
        audioToSpeak = "家里没油了，去买。",
        options = listOf(
            "Di rumah minyak sudah habis, ayo beli.",
            "Air di dalam gelas sudah penuh.",
            "Masakan ini minyaknya terlalu banyak.",
            "Hari ini restoran penuh dengan orang."
        )
    ),

    Exercise(
        id = "u88_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini restoran penuh dengan orang.",
        targetHanzi = "今天 餐厅 坐 满 了 人。",
        targetPinyin = "Jīntiān cāntīng zuò mǎn le rén.",
        wordChips = listOf("坐:zuò", "满:mǎn", "了:le", "餐厅:cāntīng", "今天:Jīntiān", "人。:rén."),
        correctAnswer = "今天,餐厅,坐,满,了,人。",
        illustrationRes = 0,
        audioToSpeak = "今天餐厅坐满了人。"
    ),

    Exercise(
        id = "u88_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di rumah minyak sudah habis, ayo beli.",
        targetHanzi = "家里 没 油 了， 去 买。",
        targetPinyin = "Jiālǐ méi yóu le, qù mǎi.",
        wordChips = listOf("没:méi", "家里:Jiālǐ", "了，:le,", "去:qù", "买。:mǎi.", "油:yóu"),
        correctAnswer = "家里,没,油,了，,去,买。",
        audioToSpeak = "家里没油了，去买。"
    )
)
