package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab212Stage5Part1Exercises = listOf(
    Exercise(
        id = "u212_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "发票很重要请一定妥善保管",
        targetPinyin = "Fāpiào hěn zhòngyào qǐng yídìng tuǒshàn bǎoguǎn",
        targetTranslation = "Kuitansi sangat penting, harap simpan dengan baik.",
        dialogueSpeakerText = "复习时要重点补强自己的薄弱环节",
        dialogueSpeakerPinyin = "Fùxí shí yào zhòngdiǎn bǔqiáng zìjǐ de bóruò huánjié",
        dialogueBlankIsFirst = true,
        wordChips = listOf("重要:zhòngyào", "很:hěn", "保管:bǎoguǎn", "请:qǐng", "一定:yídìng", "发票:Fāpiào", "妥善:tuǒshàn"),
        correctAnswer = "发票,很,重要,请,一定,妥善,保管",
        audioToSpeak = "发票很重要请一定妥善保管"
    ),
    Exercise(
        id = "u212_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "复习时要重点补强自己的薄弱环节",
        targetPinyin = "Fùxí shí yào zhòngdiǎn bǔqiáng zìjǐ de bóruò huánjié",
        targetTranslation = "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah.",
        dialogueSpeakerText = "发票很重要请一定妥善保管",
        dialogueSpeakerPinyin = "Fāpiào hěn zhòngyào qǐng yídìng tuǒshàn bǎoguǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "自己:zìjǐ", "重点:zhòngdiǎn", "复习:Fùxí", "薄弱:bóruò", "环节:huánjié", "补强:bǔqiáng", "时:shí", "的:de"),
        correctAnswer = "复习,时,要,重点,补强,自己,的,薄弱,环节",
        audioToSpeak = "复习时要重点补强自己的薄弱环节"
    ),
    Exercise(
        id = "u212_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "发票很重要请一定妥善保管",
        targetPinyin = "Fāpiào hěn zhòngyào qǐng yídìng tuǒshàn bǎoguǎn",
        targetTranslation = "Kuitansi sangat penting, harap simpan dengan baik.",
        sentenceWithBlank = "____ 很 重要 请 一定 妥善 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("发票:Fāpiào", "保管:bǎoguǎn", "重要:zhòngyào", "很:hěn"),
        correctAnswer = "发票,保管",
        audioToSpeak = "发票很重要请一定妥善保管"
    ),
    Exercise(
        id = "u212_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "复习时要重点补强自己的薄弱环节",
        targetPinyin = "Fùxí shí yào zhòngdiǎn bǔqiáng zìjǐ de bóruò huánjié",
        targetTranslation = "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah.",
        sentenceWithBlank = "____ 时 要 重点 补强 自己 的 薄弱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("复习:Fùxí", "环节:huánjié", "要:yào", "自己:zìjǐ"),
        correctAnswer = "复习,环节",
        audioToSpeak = "复习时要重点补强自己的薄弱环节"
    ),
    Exercise(
        id = "u212_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保管",
        targetPinyin = "bǎoguǎn",
        targetTranslation = "menyimpan",
        correctAnswer = "menyimpan",
        audioToSpeak = "保管",
        pictureOptions = listOf(
            PictureOption("u212_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u212_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u212_s5_p1_opt1_1", "menyimpan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u212_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u212_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薄弱",
        targetPinyin = "bóruò",
        targetTranslation = "lemah / rentan",
        correctAnswer = "lemah / rentan",
        audioToSpeak = "薄弱",
        pictureOptions = listOf(
            PictureOption("u212_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u212_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u212_s5_p1_opt2_1", "lemah / rentan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u212_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u212_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恶心",
        targetPinyin = "ěxin",
        targetTranslation = "mual / menjijikkan",
        correctAnswer = "mual / menjijikkan",
        audioToSpeak = "恶心",
        pictureOptions = listOf(
            PictureOption("u212_s5_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u212_s5_p1_q3_pc1_opt1", "mual / menjijikkan", "", R.drawable.art_med_headache, true),
            PictureOption("u212_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u212_s5_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u212_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s5_p1_m3_1", "保管", "bǎoguǎn", "menyimpan"),
            MatchPairItem("u212_s5_p1_m3_2", "薄弱", "bóruò", "lemah / rentan"),
            MatchPairItem("u212_s5_p1_m3_3", "恶心", "ěxin", "mual / menjijikkan")
        )
    ),

    Exercise(
        id = "u212_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan",
        sentenceWithBlank = "保管 (________)",
        targetHanzi = "保管",
        targetPinyin = "bǎoguǎn",
        correctAnswer = "baoguan",
        keyboardKeys = listOf("b", "a", "o", "g", "u", "n", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "保管"
    ),

    Exercise(
        id = "u212_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lemah / rentan",
        sentenceWithBlank = "薄弱 (________)",
        targetHanzi = "薄弱",
        targetPinyin = "bóruò",
        correctAnswer = "boruo",
        keyboardKeys = listOf("b", "o", "r", "u", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "薄弱"
    ),

    Exercise(
        id = "u212_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发票 很 重要 请 一定 妥善 保管",
        targetPinyin = "Fāpiào hěn zhòngyào qǐng yídìng tuǒshàn bǎoguǎn",
        targetTranslation = "Kuitansi sangat penting, harap simpan dengan baik.",
        correctAnswer = "Kuitansi sangat penting, harap simpan dengan baik.",
        audioToSpeak = "发票很重要请一定妥善保管",
        options = listOf(
            "Kuitansi sangat penting, harap simpan dengan baik.",
            "Semoga harapan ulang tahunmu segera terwujud.",
            "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
            "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali."
        )
    ),

    Exercise(
        id = "u212_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "复习 时 要 重点 补强 自己 的 薄弱 环节",
        targetPinyin = "Fùxí shí yào zhòngdiǎn bǔqiáng zìjǐ de bóruò huánjié",
        targetTranslation = "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah.",
        correctAnswer = "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah.",
        illustrationRes = 0,
        audioToSpeak = "复习时要重点补强自己的薄弱环节",
        options = listOf(
            "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah.",
            "Setelah mabuk kendaraan dia merasa pusing dan agak mual.",
            "Di depan perpustakaan tersedia loker penyimpanan barang gratis.",
            "Juara Olimpiade itu adalah idola banyak remaja."
        )
    ),

    Exercise(
        id = "u212_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kuitansi sangat penting, harap simpan dengan baik.",
        targetHanzi = "发票 很 重要 请 一定 妥善 保管",
        targetPinyin = "Fāpiào hěn zhòngyào qǐng yídìng tuǒshàn bǎoguǎn",
        wordChips = listOf("重要:zhòngyào", "很:hěn", "保管:bǎoguǎn", "请:qǐng", "一定:yídìng", "发票:Fāpiào", "妥善:tuǒshàn"),
        correctAnswer = "发票,很,重要,请,一定,妥善,保管",
        illustrationRes = 0,
        audioToSpeak = "发票很重要请一定妥善保管"
    ),

    Exercise(
        id = "u212_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah.",
        targetHanzi = "复习 时 要 重点 补强 自己 的 薄弱 环节",
        targetPinyin = "Fùxí shí yào zhòngdiǎn bǔqiáng zìjǐ de bóruò huánjié",
        wordChips = listOf("要:yào", "自己:zìjǐ", "重点:zhòngdiǎn", "复习:Fùxí", "薄弱:bóruò", "环节:huánjié", "补强:bǔqiáng", "时:shí", "的:de"),
        correctAnswer = "复习,时,要,重点,补强,自己,的,薄弱,环节",
        audioToSpeak = "复习时要重点补强自己的薄弱环节"
    )
)

val bab212Stage5Part2Exercises = listOf(
    Exercise(
        id = "u212_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薄弱",
        targetPinyin = "bóruò",
        targetTranslation = "lemah / rentan",
        correctAnswer = "lemah / rentan",
        audioToSpeak = "薄弱",
        pictureOptions = listOf(
            PictureOption("u212_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u212_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u212_s5_p2_opt1_1", "lemah / rentan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u212_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u212_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恶心",
        targetPinyin = "ěxin",
        targetTranslation = "mual / menjijikkan",
        correctAnswer = "mual / menjijikkan",
        audioToSpeak = "恶心",
        pictureOptions = listOf(
            PictureOption("u212_s5_p2_opt2_1", "mual / menjijikkan", "", R.drawable.art_med_headache, true),
            PictureOption("u212_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u212_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u212_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u212_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保管",
        targetPinyin = "bǎoguǎn",
        targetTranslation = "menyimpan",
        correctAnswer = "menyimpan",
        audioToSpeak = "保管",
        pictureOptions = listOf(
            PictureOption("u212_s5_p2_q3_pc1_opt4", "menyimpan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u212_s5_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u212_s5_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u212_s5_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u212_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s5_p2_m3_1", "保管", "bǎoguǎn", "menyimpan"),
            MatchPairItem("u212_s5_p2_m3_2", "薄弱", "bóruò", "lemah / rentan"),
            MatchPairItem("u212_s5_p2_m3_3", "恶心", "ěxin", "mual / menjijikkan")
        )
    ),

    Exercise(
        id = "u212_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lemah / rentan",
        sentenceWithBlank = "薄弱 (________)",
        targetHanzi = "薄弱",
        targetPinyin = "bóruò",
        correctAnswer = "boruo",
        keyboardKeys = listOf("b", "o", "r", "u", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "薄弱"
    ),

    Exercise(
        id = "u212_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mual / menjijikkan",
        sentenceWithBlank = "恶心 (________)",
        targetHanzi = "恶心",
        targetPinyin = "ěxin",
        correctAnswer = "exin",
        keyboardKeys = listOf("e", "x", "i", "n", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "恶心"
    ),

    Exercise(
        id = "u212_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 晕车 之后 觉得 头晕 有点 恶心",
        targetPinyin = "Tā yūnchē zhīhòu juéde tóuyūn yǒudiǎn ěxin",
        targetTranslation = "Setelah mabuk kendaraan dia merasa pusing dan agak mual.",
        correctAnswer = "Setelah mabuk kendaraan dia merasa pusing dan agak mual.",
        audioToSpeak = "他晕车之后觉得头晕有点恶心",
        options = listOf(
            "Setelah mabuk kendaraan dia merasa pusing dan agak mual.",
            "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
            "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
            "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit."
        )
    ),

    Exercise(
        id = "u212_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "图书馆 门口 设有 免费 的 物品 保管 柜",
        targetPinyin = "Túshūguǎn ménkǒu shèyǒu miǎnfèi de wùpǐn bǎoguǎn guì",
        targetTranslation = "Di depan perpustakaan tersedia loker penyimpanan barang gratis.",
        correctAnswer = "Di depan perpustakaan tersedia loker penyimpanan barang gratis.",
        illustrationRes = 0,
        audioToSpeak = "图书馆门口设有免费的物品保管柜",
        options = listOf(
            "Di depan perpustakaan tersedia loker penyimpanan barang gratis.",
            "Setelah mabuk kendaraan dia merasa pusing dan agak mual.",
            "Juara Olimpiade itu adalah idola banyak remaja.",
            "Belajar Mandarin harus melafalkan keempat nada dengan tepat."
        )
    ),

    Exercise(
        id = "u212_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mabuk kendaraan dia merasa pusing dan agak mual.",
        targetHanzi = "他 晕车 之后 觉得 头晕 有点 恶心",
        targetPinyin = "Tā yūnchē zhīhòu juéde tóuyūn yǒudiǎn ěxin",
        wordChips = listOf("恶心:ěxin", "有点:yǒudiǎn", "头晕:tóuyūn", "之后:zhīhòu", "觉得:juéde", "晕车:yūnchē", "他:Tā"),
        correctAnswer = "他,晕车,之后,觉得,头晕,有点,恶心",
        illustrationRes = 0,
        audioToSpeak = "他晕车之后觉得头晕有点恶心"
    ),

    Exercise(
        id = "u212_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan perpustakaan tersedia loker penyimpanan barang gratis.",
        targetHanzi = "图书馆 门口 设有 免费 的 物品 保管 柜",
        targetPinyin = "Túshūguǎn ménkǒu shèyǒu miǎnfèi de wùpǐn bǎoguǎn guì",
        wordChips = listOf("门口:ménkǒu", "的:de", "柜:guì", "图书馆:Túshūguǎn", "保管:bǎoguǎn", "免费:miǎnfèi", "设有:shèyǒu", "物品:wùpǐn"),
        correctAnswer = "图书馆,门口,设有,免费,的,物品,保管,柜",
        audioToSpeak = "图书馆门口设有免费的物品保管柜"
    )
)
