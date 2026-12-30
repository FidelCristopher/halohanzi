package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 22 - Stage 2: Halte & Stasiun
 * Kosakata: 车站 (chēzhàn), 站 (zhàn)
 */

val bab22Stage2Part1Exercises = listOf(
    Exercise(
        id = "u22_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面就是车站",
        targetPinyin = "Qiánmiàn jiù shì chēzhàn",
        targetTranslation = "Di depan persis adalah halte.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("前面:Qiánmiàn", "就:jiù", "车站:chēzhàn", "是:shì"),
        correctAnswer = "前面,就,是,车站",
        audioToSpeak = "前面就是车站。"
    ),
    Exercise(
        id = "u22_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "还有两站就到了",
        targetPinyin = "Háiyǒu liǎngzhàn jiù dào le",
        targetTranslation = "Tinggal dua stasiun lagi langsung sampai.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("两站:liǎngzhàn", "到:dào", "了:le", "还有:Háiyǒu", "就:jiù"),
        correctAnswer = "还有,两站,就,到,了",
        audioToSpeak = "还有两站就到了。"
    ),
    Exercise(
        id = "u22_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面就是车站",
        targetPinyin = "Qiánmiàn jiù shì chēzhàn",
        targetTranslation = "Di depan persis adalah halte.",
        sentenceWithBlank = "____ 就 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "车站:chēzhàn", "就:jiù", "是:shì"),
        correctAnswer = "前面,车站",
        audioToSpeak = "前面就是车站。"
    ),
    Exercise(
        id = "u22_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "还有两站就到了",
        targetPinyin = "Háiyǒu liǎngzhàn jiù dào le",
        targetTranslation = "Tinggal dua stasiun lagi langsung sampai.",
        sentenceWithBlank = "____ 两站 就 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("还有:Háiyǒu", "了:le", "两站:liǎngzhàn", "到:dào"),
        correctAnswer = "还有,了",
        audioToSpeak = "还有两站就到了。"
    ),
    Exercise(
        id = "u22_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车站",
        targetPinyin = "chēzhàn",
        targetTranslation = "halte / stasiun",
        correctAnswer = "halte / stasiun",
        audioToSpeak = "车站",
        pictureOptions = listOf(
            PictureOption("u22_s2_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u22_s2_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u22_s2_p1_p1_1", "halte / stasiun", "", R.drawable.art_trans_train_station, true),
            PictureOption("u22_s2_p1_p1_4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u22_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        targetTranslation = "stasiun / pemberhentian / berdiri",
        correctAnswer = "stasiun / pemberhentian / berdiri",
        audioToSpeak = "站",
        pictureOptions = listOf(
            PictureOption("u22_s2_p1_p2_1", "stasiun / pemberhentian / berdiri", "", R.drawable.art_trans_train_station, true),
            PictureOption("u22_s2_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u22_s2_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u22_s2_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u22_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s2_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u22_s2_p1_q3_pc1_opt1", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s2_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u22_s2_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u22_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s2_p1_q3_pc2_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u22_s2_p1_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u22_s2_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u22_s2_p1_q3_pc2_opt1", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u22_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s2_p1_q3_1", "车站", "chēzhàn", "halte / stasiun"),
            MatchPairItem("u22_s2_p1_q3_2", "站", "zhàn", "stasiun / pemberhentian / berdiri"),
            MatchPairItem("u22_s2_p1_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s2_p1_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halte / stasiun",
        sentenceWithBlank = "车站 (________)",
        targetHanzi = "车站",
        targetPinyin = "chēzhàn",
        correctAnswer = "chezhan",
        keyboardKeys = listOf("c", "h", "e", "z", "a", "n", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "车站"
    ),
    Exercise(
        id = "u22_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stasiun / pemberhentian / berdiri",
        sentenceWithBlank = "站 (________)",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        correctAnswer = "zhan",
        keyboardKeys = listOf("z", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "站"
    ),
    Exercise(
        id = "u22_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 就 是 车站",
        targetPinyin = "Qiánmiàn jiù shì chēzhàn",
        targetTranslation = "Di depan persis adalah halte.",
        options = listOf(
            "Di depan persis adalah halte.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di depan persis adalah halte.",
        audioToSpeak = "前面就是车站。"
    ),
    Exercise(
        id = "u22_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "还有 两站 就 到 了",
        targetPinyin = "Háiyǒu liǎngzhàn jiù dào le",
        targetTranslation = "Tinggal dua stasiun lagi langsung sampai.",
        options = listOf(
            "Tinggal dua stasiun lagi langsung sampai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tinggal dua stasiun lagi langsung sampai.",
        audioToSpeak = "还有两站就到了。"
    ),
    Exercise(
        id = "u22_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前面 就 是 车站",
        targetPinyin = "Qiánmiàn jiù shì chēzhàn",
        targetTranslation = "Di depan persis adalah halte.",
        sentenceWithBlank = "Di depan persis adalah ________.",
        options = listOf("halte", "kereta bawah tanah", "stasiun", "bus kota"),
        correctAnswer = "halte",
        audioToSpeak = "前面就是车站。"
    ),
    Exercise(
        id = "u22_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan persis adalah halte.",
        targetHanzi = "前面 就 是 车站",
        targetPinyin = "Qiánmiàn jiù shì chēzhàn",
        wordChips = listOf("前面:Qiánmiàn", "就:jiù", "车站:chēzhàn", "是:shì"),
        correctAnswer = "前面,就,是,车站",
        illustrationRes = 0,
        audioToSpeak = "前面就是车站。"
    ),
    Exercise(
        id = "u22_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tinggal dua stasiun lagi langsung sampai.",
        targetHanzi = "还有 两站 就 到 了",
        targetPinyin = "Háiyǒu liǎngzhàn jiù dào le",
        wordChips = listOf("两站:liǎngzhàn", "到:dào", "了:le", "还有:Háiyǒu", "就:jiù"),
        correctAnswer = "还有,两站,就,到,了",
        audioToSpeak = "还有两站就到了。"
    )
)

val bab22Stage2Part2Exercises = listOf(
    Exercise(
        id = "u22_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车站",
        targetPinyin = "chēzhàn",
        targetTranslation = "halte / stasiun",
        correctAnswer = "halte / stasiun",
        audioToSpeak = "车站",
        pictureOptions = listOf(
            PictureOption("u22_s2_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u22_s2_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u22_s2_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u22_s2_p2_p1_1", "halte / stasiun", "", R.drawable.art_trans_train_station, true)
        )
    ),
    Exercise(
        id = "u22_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        targetTranslation = "stasiun / pemberhentian / berdiri",
        correctAnswer = "stasiun / pemberhentian / berdiri",
        audioToSpeak = "站",
        pictureOptions = listOf(
            PictureOption("u22_s2_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u22_s2_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u22_s2_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u22_s2_p2_p2_1", "stasiun / pemberhentian / berdiri", "", R.drawable.art_trans_train_station, true)
        )
    ),
    Exercise(
        id = "u22_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s2_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u22_s2_p2_q3_pc1_opt3", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s2_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u22_s2_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u22_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s2_p2_q3_pc2_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u22_s2_p2_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u22_s2_p2_q3_pc2_opt3", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s2_p2_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u22_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s2_p2_q3_1", "车站", "chēzhàn", "halte / stasiun"),
            MatchPairItem("u22_s2_p2_q3_2", "站", "zhàn", "stasiun / pemberhentian / berdiri"),
            MatchPairItem("u22_s2_p2_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s2_p2_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halte / stasiun",
        sentenceWithBlank = "车站 (________)",
        targetHanzi = "车站",
        targetPinyin = "chēzhàn",
        correctAnswer = "chezhan",
        keyboardKeys = listOf("c", "h", "e", "z", "a", "n", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "车站"
    ),
    Exercise(
        id = "u22_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stasiun / pemberhentian / berdiri",
        sentenceWithBlank = "站 (________)",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        correctAnswer = "zhan",
        keyboardKeys = listOf("z", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "站"
    ),
    Exercise(
        id = "u22_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我家离 公交 车站 只要 走三 分钟",
        targetPinyin = "Wǒjiālí gōngjiāo chēzhàn zhǐyào zǒusān fēnzhōng",
        targetTranslation = "Rumah saya ke halte bus hanya tiga menit jalan kaki.",
        options = listOf(
            "Rumah saya ke halte bus hanya tiga menit jalan kaki.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah saya ke halte bus hanya tiga menit jalan kaki.",
        audioToSpeak = "我家离公交车站只要走三分钟。"
    ),
    Exercise(
        id = "u22_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请在 公园站 下车 别坐 过站 了",
        targetPinyin = "Qǐngzài gōngyuánzhàn xiàchē biézuò guòzhàn le",
        targetTranslation = "Silakan turun di Stasiun Taman, jangan sampai terlewat.",
        options = listOf(
            "Silakan turun di Stasiun Taman, jangan sampai terlewat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan turun di Stasiun Taman, jangan sampai terlewat.",
        audioToSpeak = "请在公园站下车别坐过站了。"
    ),
    Exercise(
        id = "u22_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我家离 公交 车站 只要 走三 分钟",
        targetPinyin = "Wǒjiālí gōngjiāo chēzhàn zhǐyào zǒusān fēnzhōng",
        targetTranslation = "Rumah saya ke halte bus hanya tiga menit jalan kaki.",
        sentenceWithBlank = "Rumah saya ke ________ bus hanya tiga menit jalan kaki.",
        options = listOf("kereta bawah tanah", "stasiun", "halte", "bus kota"),
        correctAnswer = "halte",
        audioToSpeak = "我家离公交车站只要走三分钟。"
    ),
    Exercise(
        id = "u22_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah saya ke halte bus hanya tiga menit jalan kaki.",
        targetHanzi = "我家离 公交 车站 只要 走三 分钟",
        targetPinyin = "Wǒjiālí gōngjiāo chēzhàn zhǐyào zǒusān fēnzhōng",
        wordChips = listOf("车站:chēzhàn", "只要:zhǐyào", "分钟:fēnzhōng", "公交:gōngjiāo", "我家离:Wǒjiālí", "走三:zǒusān"),
        correctAnswer = "我家离,公交,车站,只要,走三,分钟",
        illustrationRes = 0,
        audioToSpeak = "我家离公交车站只要走三分钟。"
    ),
    Exercise(
        id = "u22_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan turun di Stasiun Taman, jangan sampai terlewat.",
        targetHanzi = "请在 公园站 下车 别坐 过站 了",
        targetPinyin = "Qǐngzài gōngyuánzhàn xiàchē biézuò guòzhàn le",
        wordChips = listOf("公园站:gōngyuánzhàn", "过站:guòzhàn", "别坐:biézuò", "请在:Qǐngzài", "了:le", "下车:xiàchē"),
        correctAnswer = "请在,公园站,下车,别坐,过站,了",
        audioToSpeak = "请在公园站下车别坐过站了。"
    )
)
