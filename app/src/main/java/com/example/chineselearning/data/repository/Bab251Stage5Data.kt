package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 251 - Stage 5: Khas, Kebetulan & Sama Besar
 * Kosakata: 典型 (diǎnxíng), 恰好 (qiàhǎo), 相等 (xiāngděng)
 */

val bab251Stage5Part1Exercises = listOf(
    Exercise(
        id = "u251_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是一道非常典型的四川家常菜",
        targetPinyin = "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài",
        targetTranslation = "Ini adalah hidangan rumahan yang sangat khas Sichuan.",
        dialogueSpeakerText = "我刚到车站公交车就恰好来了",
        dialogueSpeakerPinyin = "Wǒ gāng dào chēzhàn gōngjiāochē jiù qiàhǎo láile",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "一道:yídào", "四川:Sìchuān", "家常菜:jiāchángcài", "典型:diǎnxíng", "这是:Zhèshì", "的:de"),
        correctAnswer = "这是,一道,非常,典型,的,四川,家常菜",
        audioToSpeak = "这是一道非常典型的四川家常菜。"
    ),
    Exercise(
        id = "u251_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我刚到车站公交车就恰好来了",
        targetPinyin = "Wǒ gāng dào chēzhàn gōngjiāochē jiù qiàhǎo láile",
        targetTranslation = "Saya baru tiba di halte, busnya pas sekali datang.",
        dialogueSpeakerText = "这是一道非常典型的四川家常菜",
        dialogueSpeakerPinyin = "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("就:jiù", "到:dào", "来了:láile", "恰好:qiàhǎo", "刚:gāng", "公交车:gōngjiāochē", "车站:chēzhàn", "我:Wǒ"),
        correctAnswer = "我,刚,到,车站,公交车,就,恰好,来了",
        audioToSpeak = "我刚到车站公交车就恰好来了。"
    ),
    Exercise(
        id = "u251_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是一道非常典型的四川家常菜",
        targetPinyin = "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài",
        targetTranslation = "Ini adalah hidangan rumahan yang sangat khas Sichuan.",
        sentenceWithBlank = "____ 一道 非常 典型 的 四川 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "家常菜:jiāchángcài", "非常:fēicháng", "一道:yídào"),
        correctAnswer = "这是,家常菜",
        audioToSpeak = "这是一道非常典型的四川家常菜。"
    ),
    Exercise(
        id = "u251_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我刚到车站公交车就恰好来了",
        targetPinyin = "Wǒ gāng dào chēzhàn gōngjiāochē jiù qiàhǎo láile",
        targetTranslation = "Saya baru tiba di halte, busnya pas sekali datang.",
        sentenceWithBlank = "____ 刚 到 车站 公交车 就 恰好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "来了:láile", "就:jiù", "到:dào"),
        correctAnswer = "我,来了",
        audioToSpeak = "我刚到车站公交车就恰好来了。"
    ),
    Exercise(
        id = "u251_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "典型",
        targetPinyin = "diǎnxíng",
        targetTranslation = "khas / tipikal",
        correctAnswer = "khas / tipikal",
        audioToSpeak = "典型",
        pictureOptions = listOf(
            PictureOption("u251_s5_p1_p1_1", "khas / tipikal", "", R.drawable.art_work_clipboard, true),
            PictureOption("u251_s5_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u251_s5_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u251_s5_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u251_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恰好",
        targetPinyin = "qiàhǎo",
        targetTranslation = "kebetulan / pas",
        correctAnswer = "kebetulan / pas",
        audioToSpeak = "恰好",
        pictureOptions = listOf(
            PictureOption("u251_s5_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u251_s5_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u251_s5_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u251_s5_p1_p2_1", "kebetulan / pas", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u251_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s5_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u251_s5_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u251_s5_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u251_s5_p1_q3_pc1_opt4", "warga negara", "", R.drawable.art_rel_neighbor, true)
        )
    ),
    Exercise(
        id = "u251_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s5_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u251_s5_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u251_s5_p1_q3_pc2_opt1", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s5_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u251_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s5_p1_q3_1", "典型", "diǎnxíng", "khas / tipikal"),
            MatchPairItem("u251_s5_p1_q3_2", "恰好", "qiàhǎo", "kebetulan / pas"),
            MatchPairItem("u251_s5_p1_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s5_p1_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khas / tipikal",
        sentenceWithBlank = "典型 (________)",
        targetHanzi = "典型",
        targetPinyin = "diǎnxíng",
        correctAnswer = "dianxing",
        keyboardKeys = listOf("d", "i", "a", "n", "x", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "典型"
    ),
    Exercise(
        id = "u251_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebetulan / pas",
        sentenceWithBlank = "恰好 (________)",
        targetHanzi = "恰好",
        targetPinyin = "qiàhǎo",
        correctAnswer = "qiahao",
        keyboardKeys = listOf("q", "i", "a", "h", "o", "e", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "恰好"
    ),
    Exercise(
        id = "u251_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是 一道 非常 典型 的 四川 家常菜",
        targetPinyin = "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài",
        targetTranslation = "Ini adalah hidangan rumahan yang sangat khas Sichuan.",
        options = listOf(
            "Ini adalah hidangan rumahan yang sangat khas Sichuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini adalah hidangan rumahan yang sangat khas Sichuan.",
        audioToSpeak = "这是一道非常典型的四川家常菜。"
    ),
    Exercise(
        id = "u251_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 刚 到 车站 公交车 就 恰好 来了",
        targetPinyin = "Wǒ gāng dào chēzhàn gōngjiāochē jiù qiàhǎo láile",
        targetTranslation = "Saya baru tiba di halte, busnya pas sekali datang.",
        options = listOf(
            "Saya baru tiba di halte, busnya pas sekali datang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya baru tiba di halte, busnya pas sekali datang.",
        audioToSpeak = "我刚到车站公交车就恰好来了。"
    ),
    Exercise(
        id = "u251_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这是 一道 非常 典型 的 四川 家常菜",
        targetPinyin = "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài",
        targetTranslation = "Ini adalah hidangan rumahan yang sangat khas Sichuan.",
        sentenceWithBlank = "Ini adalah hidangan rumahan yang sangat ________ Sichuan.",
        options = listOf("demokrasi", "setara", "warga negara", "khas"),
        correctAnswer = "khas",
        audioToSpeak = "这是一道非常典型的四川家常菜。"
    ),
    Exercise(
        id = "u251_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah hidangan rumahan yang sangat khas Sichuan.",
        targetHanzi = "这是 一道 非常 典型 的 四川 家常菜",
        targetPinyin = "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài",
        wordChips = listOf("非常:fēicháng", "一道:yídào", "四川:Sìchuān", "家常菜:jiāchángcài", "典型:diǎnxíng", "这是:Zhèshì", "的:de"),
        correctAnswer = "这是,一道,非常,典型,的,四川,家常菜",
        illustrationRes = 0,
        audioToSpeak = "这是一道非常典型的四川家常菜。"
    ),
    Exercise(
        id = "u251_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya baru tiba di halte, busnya pas sekali datang.",
        targetHanzi = "我 刚 到 车站 公交车 就 恰好 来了",
        targetPinyin = "Wǒ gāng dào chēzhàn gōngjiāochē jiù qiàhǎo láile",
        wordChips = listOf("就:jiù", "到:dào", "来了:láile", "恰好:qiàhǎo", "刚:gāng", "公交车:gōngjiāochē", "车站:chēzhàn", "我:Wǒ"),
        correctAnswer = "我,刚,到,车站,公交车,就,恰好,来了",
        audioToSpeak = "我刚到车站公交车就恰好来了。"
    )
)

val bab251Stage5Part2Exercises = listOf(
    Exercise(
        id = "u251_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恰好",
        targetPinyin = "qiàhǎo",
        targetTranslation = "kebetulan / pas",
        correctAnswer = "kebetulan / pas",
        audioToSpeak = "恰好",
        pictureOptions = listOf(
            PictureOption("u251_s5_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u251_s5_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u251_s5_p2_p1_1", "kebetulan / pas", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u251_s5_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u251_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相等",
        targetPinyin = "xiāngděng",
        targetTranslation = "sama besar / setara",
        correctAnswer = "sama besar / setara",
        audioToSpeak = "相等",
        pictureOptions = listOf(
            PictureOption("u251_s5_p2_p2_1", "sama besar / setara", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u251_s5_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u251_s5_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u251_s5_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u251_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s5_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u251_s5_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u251_s5_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u251_s5_p2_q3_pc1_opt4", "warga negara", "", R.drawable.art_rel_neighbor, true)
        )
    ),
    Exercise(
        id = "u251_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s5_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u251_s5_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u251_s5_p2_q3_pc2_opt1", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s5_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u251_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s5_p2_q3_1", "恰好", "qiàhǎo", "kebetulan / pas"),
            MatchPairItem("u251_s5_p2_q3_2", "相等", "xiāngděng", "sama besar / setara"),
            MatchPairItem("u251_s5_p2_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s5_p2_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebetulan / pas",
        sentenceWithBlank = "恰好 (________)",
        targetHanzi = "恰好",
        targetPinyin = "qiàhǎo",
        correctAnswer = "qiahao",
        keyboardKeys = listOf("q", "i", "a", "h", "o", "e", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "恰好"
    ),
    Exercise(
        id = "u251_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama besar / setara",
        sentenceWithBlank = "相等 (________)",
        targetHanzi = "相等",
        targetPinyin = "xiāngděng",
        correctAnswer = "xiangdeng",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "d", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "相等"
    ),
    Exercise(
        id = "u251_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "正方形 的 四条 边 长度 完全 相等",
        targetPinyin = "Zhèngfāngxíng de sìtiáo biān chángdù wánquán xiāngděng",
        targetTranslation = "Keempat sisi persegi memiliki panjang yang sama persis.",
        options = listOf(
            "Keempat sisi persegi memiliki panjang yang sama persis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keempat sisi persegi memiliki panjang yang sama persis.",
        audioToSpeak = "正方形的四条边长度完全相等。"
    ),
    Exercise(
        id = "u251_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 外套 尺码 恰好 非常 合身",
        targetPinyin = "Zhèjiàn wàitào chǐmǎ qiàhǎo fēicháng héshēn",
        targetTranslation = "Ukuran jaket ini pas sekali di badan.",
        options = listOf(
            "Ukuran jaket ini pas sekali di badan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ukuran jaket ini pas sekali di badan.",
        audioToSpeak = "这件外套尺码恰好非常合身。"
    ),
    Exercise(
        id = "u251_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "正方形 的 四条 边 长度 完全 相等",
        targetPinyin = "Zhèngfāngxíng de sìtiáo biān chángdù wánquán xiāngděng",
        targetTranslation = "Keempat sisi persegi memiliki panjang yang sama persis.",
        sentenceWithBlank = "Arti dari 「恰好」 adalah ________.",
        options = listOf("demokrasi", "warga negara", "setara", "kebetulan"),
        correctAnswer = "kebetulan",
        audioToSpeak = "正方形的四条边长度完全相等。"
    ),
    Exercise(
        id = "u251_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keempat sisi persegi memiliki panjang yang sama persis.",
        targetHanzi = "正方形 的 四条 边 长度 完全 相等",
        targetPinyin = "Zhèngfāngxíng de sìtiáo biān chángdù wánquán xiāngděng",
        wordChips = listOf("长度:chángdù", "正方形:Zhèngfāngxíng", "完全:wánquán", "的:de", "相等:xiāngděng", "四条:sìtiáo", "边:biān"),
        correctAnswer = "正方形,的,四条,边,长度,完全,相等",
        illustrationRes = 0,
        audioToSpeak = "正方形的四条边长度完全相等。"
    ),
    Exercise(
        id = "u251_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ukuran jaket ini pas sekali di badan.",
        targetHanzi = "这件 外套 尺码 恰好 非常 合身",
        targetPinyin = "Zhèjiàn wàitào chǐmǎ qiàhǎo fēicháng héshēn",
        wordChips = listOf("非常:fēicháng", "外套:wàitào", "恰好:qiàhǎo", "尺码:chǐmǎ", "这件:Zhèjiàn", "合身:héshēn"),
        correctAnswer = "这件,外套,尺码,恰好,非常,合身",
        audioToSpeak = "这件外套尺码恰好非常合身。"
    )
)
