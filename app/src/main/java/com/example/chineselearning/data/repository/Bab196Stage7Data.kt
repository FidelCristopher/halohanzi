package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab196Stage7Part1Exercises = listOf(
    Exercise(
        id = "u196_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "行李箱的轮子坏了得去修一下",
        targetPinyin = "Xínglixiāng de lúnzi huài le děi qù xiū yíxià",
        targetTranslation = "Roda koper rusak, harus segera diperbaiki.",
        dialogueSpeakerText = "下完棋请把棋子收进盒子里",
        dialogueSpeakerPinyin = "Xià wán qí qǐng bǎ qízǐ shōu jìn hézi lǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("坏:huài", "一下:yíxià", "的:de", "修:xiū", "轮子:lúnzi", "行李箱:Xínglixiāng", "去:qù", "了:le", "得:děi"),
        correctAnswer = "行李箱,的,轮子,坏,了,得,去,修,一下",
        audioToSpeak = "行李箱的轮子坏了得去修一下"
    ),
    Exercise(
        id = "u196_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下完棋请把棋子收进盒子里",
        targetPinyin = "Xià wán qí qǐng bǎ qízǐ shōu jìn hézi lǐ",
        targetTranslation = "Selesai main catur tolong simpan bidak ke dalam kotak.",
        dialogueSpeakerText = "行李箱的轮子坏了得去修一下",
        dialogueSpeakerPinyin = "Xínglixiāng de lúnzi huài le děi qù xiū yíxià",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下:Xià", "请:qǐng", "完:wán", "把:bǎ", "进:jìn", "棋:qí", "棋子:qízǐ", "盒子:hézi", "里:lǐ", "收:shōu"),
        correctAnswer = "下,完,棋,请,把,棋子,收,进,盒子,里",
        audioToSpeak = "下完棋请把棋子收进盒子里"
    ),
    Exercise(
        id = "u196_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "行李箱的轮子坏了得去修一下",
        targetPinyin = "Xínglixiāng de lúnzi huài le děi qù xiū yíxià",
        targetTranslation = "Roda koper rusak, harus segera diperbaiki.",
        sentenceWithBlank = "____ 的 轮子 坏 了 得 去 修 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("行李箱:Xínglixiāng", "一下:yíxià", "坏:huài", "的:de"),
        correctAnswer = "行李箱,一下",
        audioToSpeak = "行李箱的轮子坏了得去修一下"
    ),
    Exercise(
        id = "u196_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下完棋请把棋子收进盒子里",
        targetPinyin = "Xià wán qí qǐng bǎ qízǐ shōu jìn hézi lǐ",
        targetTranslation = "Selesai main catur tolong simpan bidak ke dalam kotak.",
        sentenceWithBlank = "____ 完 棋 请 把 棋子 收 进 盒子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下:Xià", "里:lǐ", "请:qǐng", "完:wán"),
        correctAnswer = "下,里",
        audioToSpeak = "下完棋请把棋子收进盒子里"
    ),
    Exercise(
        id = "u196_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮子",
        targetPinyin = "lúnzi",
        targetTranslation = "roda",
        correctAnswer = "roda",
        audioToSpeak = "轮子",
        pictureOptions = listOf(
            PictureOption("u196_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u196_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u196_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u196_s7_p1_opt1_1", "roda", "", R.drawable.art_trans_car, true)
        )
    ),

    Exercise(
        id = "u196_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棋子",
        targetPinyin = "qízǐ",
        targetTranslation = "bidak catur",
        correctAnswer = "bidak catur",
        audioToSpeak = "棋子",
        pictureOptions = listOf(
            PictureOption("u196_s7_p1_opt2_1", "bidak catur", "", R.drawable.art_child_boy, true),
            PictureOption("u196_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u196_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u196_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u196_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s7_p1_m3_1", "轮子", "lúnzi", "roda"),
            MatchPairItem("u196_s7_p1_m3_2", "棋子", "qízǐ", "bidak catur")
        )
    ),

    Exercise(
        id = "u196_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "roda",
        sentenceWithBlank = "轮子 (________)",
        targetHanzi = "轮子",
        targetPinyin = "lúnzi",
        correctAnswer = "lunzi",
        keyboardKeys = listOf("l", "u", "n", "z", "i", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "轮子"
    ),

    Exercise(
        id = "u196_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bidak catur",
        sentenceWithBlank = "棋子 (________)",
        targetHanzi = "棋子",
        targetPinyin = "qízǐ",
        correctAnswer = "qizi",
        keyboardKeys = listOf("q", "i", "z", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "棋子"
    ),

    Exercise(
        id = "u196_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "行李箱 的 轮子 坏 了 得 去 修 一下",
        targetPinyin = "Xínglixiāng de lúnzi huài le děi qù xiū yíxià",
        targetTranslation = "Roda koper rusak, harus segera diperbaiki.",
        correctAnswer = "Roda koper rusak, harus segera diperbaiki.",
        audioToSpeak = "行李箱的轮子坏了得去修一下",
        options = listOf(
            "Roda koper rusak, harus segera diperbaiki.",
            "Sabtu saya mau mengajak keponakan ke toko buku anak.",
            "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
            "Kemarin terlalu banyak bernyanyi hari ini suara serak."
        )
    ),

    Exercise(
        id = "u196_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下 完 棋 请 把 棋子 收 进 盒子 里",
        targetPinyin = "Xià wán qí qǐng bǎ qízǐ shōu jìn hézi lǐ",
        targetTranslation = "Selesai main catur tolong simpan bidak ke dalam kotak.",
        correctAnswer = "Selesai main catur tolong simpan bidak ke dalam kotak.",
        illustrationRes = 0,
        audioToSpeak = "下完棋请把棋子收进盒子里",
        options = listOf(
            "Selesai main catur tolong simpan bidak ke dalam kotak.",
            "Demi mewujudkan mimpi dia membayar harga yang besar.",
            "Roda koper rusak, harus segera diperbaiki.",
            "Roda sepeda ini berputar sangat mulus."
        )
    ),

    Exercise(
        id = "u196_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Roda koper rusak, harus segera diperbaiki.",
        targetHanzi = "行李箱 的 轮子 坏 了 得 去 修 一下",
        targetPinyin = "Xínglixiāng de lúnzi huài le děi qù xiū yíxià",
        wordChips = listOf("坏:huài", "一下:yíxià", "的:de", "修:xiū", "轮子:lúnzi", "行李箱:Xínglixiāng", "去:qù", "了:le", "得:děi"),
        correctAnswer = "行李箱,的,轮子,坏,了,得,去,修,一下",
        illustrationRes = 0,
        audioToSpeak = "行李箱的轮子坏了得去修一下"
    ),

    Exercise(
        id = "u196_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selesai main catur tolong simpan bidak ke dalam kotak.",
        targetHanzi = "下 完 棋 请 把 棋子 收 进 盒子 里",
        targetPinyin = "Xià wán qí qǐng bǎ qízǐ shōu jìn hézi lǐ",
        wordChips = listOf("下:Xià", "请:qǐng", "完:wán", "把:bǎ", "进:jìn", "棋:qí", "棋子:qízǐ", "盒子:hézi", "里:lǐ", "收:shōu"),
        correctAnswer = "下,完,棋,请,把,棋子,收,进,盒子,里",
        audioToSpeak = "下完棋请把棋子收进盒子里"
    )
)

val bab196Stage7Part2Exercises = listOf(
    Exercise(
        id = "u196_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棋子",
        targetPinyin = "qízǐ",
        targetTranslation = "bidak catur",
        correctAnswer = "bidak catur",
        audioToSpeak = "棋子",
        pictureOptions = listOf(
            PictureOption("u196_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u196_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u196_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u196_s7_p2_opt1_1", "bidak catur", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u196_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮子",
        targetPinyin = "lúnzi",
        targetTranslation = "roda",
        correctAnswer = "roda",
        audioToSpeak = "轮子",
        pictureOptions = listOf(
            PictureOption("u196_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u196_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u196_s7_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u196_s7_p2_q2_pc1_opt4", "roda", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u196_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s7_p2_m2_1", "轮子", "lúnzi", "roda"),
            MatchPairItem("u196_s7_p2_m2_2", "棋子", "qízǐ", "bidak catur")
        )
    ),

    Exercise(
        id = "u196_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bidak catur",
        sentenceWithBlank = "棋子 (________)",
        targetHanzi = "棋子",
        targetPinyin = "qízǐ",
        correctAnswer = "qizi",
        keyboardKeys = listOf("q", "i", "z", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "棋子"
    ),

    Exercise(
        id = "u196_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 辆 自行车 的 轮子 转 得 很 顺畅",
        targetPinyin = "Zhè liàng zìxíngchē de lúnzi zhuàn de hěn shùnchàng",
        targetTranslation = "Roda sepeda ini berputar sangat mulus.",
        correctAnswer = "Roda sepeda ini berputar sangat mulus.",
        audioToSpeak = "这辆自行车的轮子转得很顺畅",
        options = listOf(
            "Roda sepeda ini berputar sangat mulus.",
            "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
            "Kemarin terlalu banyak bernyanyi hari ini suara serak.",
            "Ayah setiap pagi selalu mencukur jenggot."
        )
    ),

    Exercise(
        id = "u196_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 拿 起 一 颗 棋子 思考 了 很 久",
        targetPinyin = "Yéye ná qǐ yì kē qízǐ sīkǎo le hěn jiǔ",
        targetTranslation = "Kakek mengangkat sebuah bidak catur dan berpikir lama.",
        correctAnswer = "Kakek mengangkat sebuah bidak catur dan berpikir lama.",
        illustrationRes = 0,
        audioToSpeak = "爷爷拿起一颗棋子思考了很久",
        options = listOf(
            "Kakek mengangkat sebuah bidak catur dan berpikir lama.",
            "Roda koper rusak, harus segera diperbaiki.",
            "Selesai main catur tolong simpan bidak ke dalam kotak.",
            "Roda sepeda ini berputar sangat mulus."
        )
    ),

    Exercise(
        id = "u196_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Roda sepeda ini berputar sangat mulus.",
        targetHanzi = "这 辆 自行车 的 轮子 转 得 很 顺畅",
        targetPinyin = "Zhè liàng zìxíngchē de lúnzi zhuàn de hěn shùnchàng",
        wordChips = listOf("顺畅:shùnchàng", "辆:liàng", "轮子:lúnzi", "的:de", "自行车:zìxíngchē", "这:Zhè", "很:hěn", "得:de", "转:zhuàn"),
        correctAnswer = "这,辆,自行车,的,轮子,转,得,很,顺畅",
        illustrationRes = 0,
        audioToSpeak = "这辆自行车的轮子转得很顺畅"
    ),

    Exercise(
        id = "u196_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek mengangkat sebuah bidak catur dan berpikir lama.",
        targetHanzi = "爷爷 拿 起 一 颗 棋子 思考 了 很 久",
        targetPinyin = "Yéye ná qǐ yì kē qízǐ sīkǎo le hěn jiǔ",
        wordChips = listOf("爷爷:Yéye", "很:hěn", "拿:ná", "了:le", "久:jiǔ", "思考:sīkǎo", "棋子:qízǐ", "颗:kē", "一:yì", "起:qǐ"),
        correctAnswer = "爷爷,拿,起,一,颗,棋子,思考,了,很,久",
        audioToSpeak = "爷爷拿起一颗棋子思考了很久"
    )
)
