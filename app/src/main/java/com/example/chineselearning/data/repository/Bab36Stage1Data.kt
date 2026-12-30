package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 36 - Stage 1: Sekitar, Kompleks & Tangga
 * Kosakata: 附近 (fùjìn), 小区 (xiǎoqū), 楼梯 (lóutī)
 */

val bab36Stage1Part1Exercises = listOf(
    Exercise(
        id = "u36_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "附近有家好吃的面馆",
        targetPinyin = "Fùjìn yǒujiā hǎochī de miànguǎn",
        targetTranslation = "Di sekitar sini ada kedai mi yang enak.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("附近:Fùjìn", "面馆:miànguǎn", "有家:yǒujiā", "的:de", "好吃:hǎochī"),
        correctAnswer = "附近,有家,好吃,的,面馆",
        audioToSpeak = "附近有家好吃的面馆。"
    ),
    Exercise(
        id = "u36_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们小区绿化很好",
        targetPinyin = "Wǒmen xiǎoqū lǜhuà hěn hǎo",
        targetTranslation = "Kompleks perumahan kami penghijauannya sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "好:hǎo", "小区:xiǎoqū", "绿化:lǜhuà", "我们:Wǒmen"),
        correctAnswer = "我们,小区,绿化,很,好",
        audioToSpeak = "我们小区绿化很好。"
    ),
    Exercise(
        id = "u36_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "附近有家好吃的面馆",
        targetPinyin = "Fùjìn yǒujiā hǎochī de miànguǎn",
        targetTranslation = "Di sekitar sini ada kedai mi yang enak.",
        sentenceWithBlank = "____ 有家 好吃 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("附近:Fùjìn", "面馆:miànguǎn", "有家:yǒujiā", "的:de"),
        correctAnswer = "附近,面馆",
        audioToSpeak = "附近有家好吃的面馆。"
    ),
    Exercise(
        id = "u36_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们小区绿化很好",
        targetPinyin = "Wǒmen xiǎoqū lǜhuà hěn hǎo",
        targetTranslation = "Kompleks perumahan kami penghijauannya sangat bagus.",
        sentenceWithBlank = "____ 小区 绿化 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "好:hǎo", "很:hěn", "小区:xiǎoqū"),
        correctAnswer = "我们,好",
        audioToSpeak = "我们小区绿化很好。"
    ),
    Exercise(
        id = "u36_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s1_p1_p1_1", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s1_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u36_s1_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u36_s1_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u36_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s1_p1_p2_1", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s1_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s1_p1_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u36_s1_p1_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u36_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "楼梯",
        targetPinyin = "lóutī",
        targetTranslation = "tangga",
        correctAnswer = "tangga",
        audioToSpeak = "楼梯",
        pictureOptions = listOf(
            PictureOption("u36_s1_p1_q3_pc1_opt4", "tangga", "", R.drawable.art_fam_room, true),
            PictureOption("u36_s1_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u36_s1_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s1_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u36_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电梯",
        targetPinyin = "diàntī",
        targetTranslation = "lift / elevator",
        correctAnswer = "lift / elevator",
        audioToSpeak = "电梯",
        pictureOptions = listOf(
            PictureOption("u36_s1_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u36_s1_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s1_p1_q3_pc2_opt1", "lift / elevator", "", R.drawable.art_fam_room, true),
            PictureOption("u36_s1_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u36_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p1_q3_1", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s1_p1_q3_2", "小区", "xiǎoqū", "kompleks perumahan"),
            MatchPairItem("u36_s1_p1_q3_3", "楼梯", "lóutī", "tangga"),
            MatchPairItem("u36_s1_p1_q3_4", "电梯", "diàntī", "lift / elevator")
        )
    ),
    Exercise(
        id = "u36_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sekitar / dekat",
        sentenceWithBlank = "附近 (________)",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        correctAnswer = "fujin",
        keyboardKeys = listOf("f", "u", "j", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "附近"
    ),
    Exercise(
        id = "u36_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kompleks perumahan",
        sentenceWithBlank = "小区 (________)",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        correctAnswer = "xiaoqu",
        keyboardKeys = listOf("x", "i", "a", "o", "q", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "小区"
    ),
    Exercise(
        id = "u36_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "附近 有家 好吃 的 面馆",
        targetPinyin = "Fùjìn yǒujiā hǎochī de miànguǎn",
        targetTranslation = "Di sekitar sini ada kedai mi yang enak.",
        options = listOf(
            "Di sekitar sini ada kedai mi yang enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sekitar sini ada kedai mi yang enak.",
        audioToSpeak = "附近有家好吃的面馆。"
    ),
    Exercise(
        id = "u36_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 小区 绿化 很 好",
        targetPinyin = "Wǒmen xiǎoqū lǜhuà hěn hǎo",
        targetTranslation = "Kompleks perumahan kami penghijauannya sangat bagus.",
        options = listOf(
            "Kompleks perumahan kami penghijauannya sangat bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kompleks perumahan kami penghijauannya sangat bagus.",
        audioToSpeak = "我们小区绿化很好。"
    ),
    Exercise(
        id = "u36_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "附近 有家 好吃 的 面馆",
        targetPinyin = "Fùjìn yǒujiā hǎochī de miànguǎn",
        targetTranslation = "Di sekitar sini ada kedai mi yang enak.",
        sentenceWithBlank = "________ sini ada kedai mi yang enak.",
        options = listOf("tangga", "kompleks perumahan", "di sekitar", "lift"),
        correctAnswer = "di sekitar",
        audioToSpeak = "附近有家好吃的面馆。"
    ),
    Exercise(
        id = "u36_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sekitar sini ada kedai mi yang enak.",
        targetHanzi = "附近 有家 好吃 的 面馆",
        targetPinyin = "Fùjìn yǒujiā hǎochī de miànguǎn",
        wordChips = listOf("附近:Fùjìn", "面馆:miànguǎn", "有家:yǒujiā", "的:de", "好吃:hǎochī"),
        correctAnswer = "附近,有家,好吃,的,面馆",
        illustrationRes = 0,
        audioToSpeak = "附近有家好吃的面馆。"
    ),
    Exercise(
        id = "u36_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kompleks perumahan kami penghijauannya sangat bagus.",
        targetHanzi = "我们 小区 绿化 很 好",
        targetPinyin = "Wǒmen xiǎoqū lǜhuà hěn hǎo",
        wordChips = listOf("很:hěn", "好:hǎo", "小区:xiǎoqū", "绿化:lǜhuà", "我们:Wǒmen"),
        correctAnswer = "我们,小区,绿化,很,好",
        audioToSpeak = "我们小区绿化很好。"
    )
)

val bab36Stage1Part2Exercises = listOf(
    Exercise(
        id = "u36_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s1_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s1_p2_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u36_s1_p2_p1_1", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s1_p2_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u36_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "楼梯",
        targetPinyin = "lóutī",
        targetTranslation = "tangga",
        correctAnswer = "tangga",
        audioToSpeak = "楼梯",
        pictureOptions = listOf(
            PictureOption("u36_s1_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u36_s1_p2_p2_1", "tangga", "", R.drawable.art_fam_room, true),
            PictureOption("u36_s1_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u36_s1_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u36_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s1_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u36_s1_p2_q3_pc1_opt3", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s1_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s1_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u36_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电梯",
        targetPinyin = "diàntī",
        targetTranslation = "lift / elevator",
        correctAnswer = "lift / elevator",
        audioToSpeak = "电梯",
        pictureOptions = listOf(
            PictureOption("u36_s1_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u36_s1_p2_q3_pc2_opt4", "lift / elevator", "", R.drawable.art_fam_room, true),
            PictureOption("u36_s1_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u36_s1_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u36_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p2_q3_1", "小区", "xiǎoqū", "kompleks perumahan"),
            MatchPairItem("u36_s1_p2_q3_2", "楼梯", "lóutī", "tangga"),
            MatchPairItem("u36_s1_p2_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s1_p2_q3_4", "电梯", "diàntī", "lift / elevator")
        )
    ),
    Exercise(
        id = "u36_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kompleks perumahan",
        sentenceWithBlank = "小区 (________)",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        correctAnswer = "xiaoqu",
        keyboardKeys = listOf("x", "i", "a", "o", "q", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "小区"
    ),
    Exercise(
        id = "u36_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tangga",
        sentenceWithBlank = "楼梯 (________)",
        targetHanzi = "楼梯",
        targetPinyin = "lóutī",
        correctAnswer = "louti",
        keyboardKeys = listOf("l", "o", "u", "t", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "楼梯"
    ),
    Exercise(
        id = "u36_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "住在二楼 平时走 楼梯既 方便又 锻炼 身体",
        targetPinyin = "Zhùzàièrlóu píngshízǒu lóutījì fāngbiànyòu duànliàn shēntǐ",
        targetTranslation = "Tinggal di lantai dua, naik tangga praktis sekaligus olahraga.",
        options = listOf(
            "Tinggal di lantai dua, naik tangga praktis sekaligus olahraga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tinggal di lantai dua, naik tangga praktis sekaligus olahraga.",
        audioToSpeak = "住在二楼平时走楼梯既方便又锻炼身体。"
    ),
    Exercise(
        id = "u36_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 小区 附近有 超市 公园和 地铁站",
        targetPinyin = "Zhège xiǎoqū fùjìnyǒu chāoshì gōngyuánhé dìtiězhàn",
        targetTranslation = "Di dekat kompleks ini ada supermarket, taman, dan stasiun MRT.",
        options = listOf(
            "Di dekat kompleks ini ada supermarket, taman, dan stasiun MRT.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dekat kompleks ini ada supermarket, taman, dan stasiun MRT.",
        audioToSpeak = "这个小区附近有超市公园和地铁站。"
    ),
    Exercise(
        id = "u36_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "住在二楼 平时走 楼梯既 方便又 锻炼 身体",
        targetPinyin = "Zhùzàièrlóu píngshízǒu lóutījì fāngbiànyòu duànliàn shēntǐ",
        targetTranslation = "Tinggal di lantai dua, naik tangga praktis sekaligus olahraga.",
        sentenceWithBlank = "Arti dari 「小区」 adalah ________.",
        options = listOf("lift", "kompleks perumahan", "tangga", "di sekitar"),
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "住在二楼平时走楼梯既方便又锻炼身体。"
    ),
    Exercise(
        id = "u36_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tinggal di lantai dua, naik tangga praktis sekaligus olahraga.",
        targetHanzi = "住在二楼 平时走 楼梯既 方便又 锻炼 身体",
        targetPinyin = "Zhùzàièrlóu píngshízǒu lóutījì fāngbiànyòu duànliàn shēntǐ",
        wordChips = listOf("锻炼:duànliàn", "身体:shēntǐ", "楼梯既:lóutījì", "平时走:píngshízǒu", "方便又:fāngbiànyòu", "住在二楼:Zhùzàièrlóu"),
        correctAnswer = "住在二楼,平时走,楼梯既,方便又,锻炼,身体",
        illustrationRes = 0,
        audioToSpeak = "住在二楼平时走楼梯既方便又锻炼身体。"
    ),
    Exercise(
        id = "u36_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dekat kompleks ini ada supermarket, taman, dan stasiun MRT.",
        targetHanzi = "这个 小区 附近有 超市 公园和 地铁站",
        targetPinyin = "Zhège xiǎoqū fùjìnyǒu chāoshì gōngyuánhé dìtiězhàn",
        wordChips = listOf("地铁站:dìtiězhàn", "附近有:fùjìnyǒu", "超市:chāoshì", "公园和:gōngyuánhé", "这个:Zhège", "小区:xiǎoqū"),
        correctAnswer = "这个,小区,附近有,超市,公园和,地铁站",
        audioToSpeak = "这个小区附近有超市公园和地铁站。"
    )
)
