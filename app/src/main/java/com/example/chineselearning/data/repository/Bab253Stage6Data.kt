package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 253 - Stage 6: Horizontal, Vertikal & Penggaris
 * Kosakata: 横 (héng), 竖 (shù), 尺 (chǐ)
 */

val bab253Stage6Part1Exercises = listOf(
    Exercise(
        id = "u253_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "写汉字时通常先写横再写竖",
        targetPinyin = "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù",
        targetTranslation = "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.",
        dialogueSpeakerText = "请借我一把尺画一条直线",
        dialogueSpeakerPinyin = "Qǐng jiè wǒ yìbǎ chǐ huà yìtiáo zhíxiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("写:Xiě", "横再:héngzài", "竖:shù", "汉字:Hànzì", "写:xiě", "时:shí", "先写:xiānxiě", "通常:tōngcháng"),
        correctAnswer = "写,汉字,时,通常,先写,横再,写,竖",
        audioToSpeak = "写汉字时通常先写横再写竖。"
    ),
    Exercise(
        id = "u253_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请借我一把尺画一条直线",
        targetPinyin = "Qǐng jiè wǒ yìbǎ chǐ huà yìtiáo zhíxiàn",
        targetTranslation = "Tolong pinjami saya sebuah penggaris untuk menggambar garis lurus.",
        dialogueSpeakerText = "写汉字时通常先写横再写竖",
        dialogueSpeakerPinyin = "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("尺:chǐ", "一把:yìbǎ", "画:huà", "请:Qǐng", "直线:zhíxiàn", "借:jiè", "一条:yìtiáo", "我:wǒ"),
        correctAnswer = "请,借,我,一把,尺,画,一条,直线",
        audioToSpeak = "请借我一把尺画一条直线。"
    ),
    Exercise(
        id = "u253_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "写汉字时通常先写横再写竖",
        targetPinyin = "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù",
        targetTranslation = "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.",
        sentenceWithBlank = "____ 汉字 时 通常 先写 横再 写 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("写:Xiě", "竖:shù", "横再:héngzài", "汉字:Hànzì"),
        correctAnswer = "写,竖",
        audioToSpeak = "写汉字时通常先写横再写竖。"
    ),
    Exercise(
        id = "u253_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请借我一把尺画一条直线",
        targetPinyin = "Qǐng jiè wǒ yìbǎ chǐ huà yìtiáo zhíxiàn",
        targetTranslation = "Tolong pinjami saya sebuah penggaris untuk menggambar garis lurus.",
        sentenceWithBlank = "____ 借 我 一把 尺 画 一条 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "直线:zhíxiàn", "尺:chǐ", "一把:yìbǎ"),
        correctAnswer = "请,直线",
        audioToSpeak = "请借我一把尺画一条直线。"
    ),
    Exercise(
        id = "u253_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "横",
        targetPinyin = "héng",
        targetTranslation = "horizontal / mendatar",
        correctAnswer = "horizontal / mendatar",
        audioToSpeak = "横",
        pictureOptions = listOf(
            PictureOption("u253_s6_p1_p1_1", "horizontal / mendatar", "", R.drawable.art_edu_study, true),
            PictureOption("u253_s6_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u253_s6_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u253_s6_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u253_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竖",
        targetPinyin = "shù",
        targetTranslation = "vertikal / tegak",
        correctAnswer = "vertikal / tegak",
        audioToSpeak = "竖",
        pictureOptions = listOf(
            PictureOption("u253_s6_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u253_s6_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u253_s6_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u253_s6_p1_p2_1", "vertikal / tegak", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u253_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s6_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u253_s6_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u253_s6_p1_q3_pc1_opt3", "lokal / dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s6_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u253_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s6_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u253_s6_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u253_s6_p1_q3_pc2_opt4", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s6_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u253_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s6_p1_q3_1", "横", "héng", "horizontal / mendatar"),
            MatchPairItem("u253_s6_p1_q3_2", "竖", "shù", "vertikal / tegak"),
            MatchPairItem("u253_s6_p1_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s6_p1_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "horizontal / mendatar",
        sentenceWithBlank = "横 (________)",
        targetHanzi = "横",
        targetPinyin = "héng",
        correctAnswer = "heng",
        keyboardKeys = listOf("h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j", "l"),
        audioToSpeak = "横"
    ),
    Exercise(
        id = "u253_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "vertikal / tegak",
        sentenceWithBlank = "竖 (________)",
        targetHanzi = "竖",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "竖"
    ),
    Exercise(
        id = "u253_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写 汉字 时 通常 先写 横再 写 竖",
        targetPinyin = "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù",
        targetTranslation = "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.",
        options = listOf(
            "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.",
        audioToSpeak = "写汉字时通常先写横再写竖。"
    ),
    Exercise(
        id = "u253_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 借 我 一把 尺 画 一条 直线",
        targetPinyin = "Qǐng jiè wǒ yìbǎ chǐ huà yìtiáo zhíxiàn",
        targetTranslation = "Tolong pinjami saya sebuah penggaris untuk menggambar garis lurus.",
        options = listOf(
            "Tolong pinjami saya sebuah penggaris untuk menggambar garis lurus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong pinjami saya sebuah penggaris untuk menggambar garis lurus.",
        audioToSpeak = "请借我一把尺画一条直线。"
    ),
    Exercise(
        id = "u253_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "写 汉字 时 通常 先写 横再 写 竖",
        targetPinyin = "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù",
        targetTranslation = "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.",
        sentenceWithBlank = "Arti dari 「横」 adalah ________.",
        options = listOf("wilayah perairan laut", "horizontal", "lokal", "wilayah"),
        correctAnswer = "horizontal",
        audioToSpeak = "写汉字时通常先写横再写竖。"
    ),
    Exercise(
        id = "u253_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.",
        targetHanzi = "写 汉字 时 通常 先写 横再 写 竖",
        targetPinyin = "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù",
        wordChips = listOf("写:Xiě", "横再:héngzài", "竖:shù", "汉字:Hànzì", "写:xiě", "时:shí", "先写:xiānxiě", "通常:tōngcháng"),
        correctAnswer = "写,汉字,时,通常,先写,横再,写,竖",
        illustrationRes = 0,
        audioToSpeak = "写汉字时通常先写横再写竖。"
    ),
    Exercise(
        id = "u253_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong pinjami saya sebuah penggaris untuk menggambar garis lurus.",
        targetHanzi = "请 借 我 一把 尺 画 一条 直线",
        targetPinyin = "Qǐng jiè wǒ yìbǎ chǐ huà yìtiáo zhíxiàn",
        wordChips = listOf("尺:chǐ", "一把:yìbǎ", "画:huà", "请:Qǐng", "直线:zhíxiàn", "借:jiè", "一条:yìtiáo", "我:wǒ"),
        correctAnswer = "请,借,我,一把,尺,画,一条,直线",
        audioToSpeak = "请借我一把尺画一条直线。"
    )
)

val bab253Stage6Part2Exercises = listOf(
    Exercise(
        id = "u253_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竖",
        targetPinyin = "shù",
        targetTranslation = "vertikal / tegak",
        correctAnswer = "vertikal / tegak",
        audioToSpeak = "竖",
        pictureOptions = listOf(
            PictureOption("u253_s6_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u253_s6_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u253_s6_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u253_s6_p2_p1_1", "vertikal / tegak", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u253_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尺",
        targetPinyin = "chǐ",
        targetTranslation = "penggaris / satuan kaki",
        correctAnswer = "penggaris / satuan kaki",
        audioToSpeak = "尺",
        pictureOptions = listOf(
            PictureOption("u253_s6_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u253_s6_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u253_s6_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u253_s6_p2_p2_1", "penggaris / satuan kaki", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u253_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s6_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u253_s6_p2_q3_pc1_opt1", "lokal / dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s6_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u253_s6_p2_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u253_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s6_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u253_s6_p2_q3_pc2_opt3", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s6_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u253_s6_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u253_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s6_p2_q3_1", "竖", "shù", "vertikal / tegak"),
            MatchPairItem("u253_s6_p2_q3_2", "尺", "chǐ", "penggaris / satuan kaki"),
            MatchPairItem("u253_s6_p2_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s6_p2_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "vertikal / tegak",
        sentenceWithBlank = "竖 (________)",
        targetHanzi = "竖",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "竖"
    ),
    Exercise(
        id = "u253_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penggaris / satuan kaki",
        sentenceWithBlank = "尺 (________)",
        targetHanzi = "尺",
        targetPinyin = "chǐ",
        correctAnswer = "chi",
        keyboardKeys = listOf("c", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "尺"
    ),
    Exercise(
        id = "u253_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看 视频 时把 手机 横 过来 画面 更大",
        targetPinyin = "Kàn shìpín shíbǎ shǒujī héng guòlái huàmiàn gèngdà",
        targetTranslation = "Saat menonton video, miringkan ponsel mendatar agar layar lebih besar.",
        options = listOf(
            "Saat menonton video, miringkan ponsel mendatar agar layar lebih besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menonton video, miringkan ponsel mendatar agar layar lebih besar.",
        audioToSpeak = "看视频时把手机横过来画面更大。"
    ),
    Exercise(
        id = "u253_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 衬衫 是细 竖 条纹 显得 很 精神",
        targetPinyin = "Zhèjiàn chènshān shìxì shù tiáowén xiǎnde hěn jīngshen",
        targetTranslation = "Kemeja ini bergaris vertikal tipis sehingga terlihat sangat rapi.",
        options = listOf(
            "Kemeja ini bergaris vertikal tipis sehingga terlihat sangat rapi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemeja ini bergaris vertikal tipis sehingga terlihat sangat rapi.",
        audioToSpeak = "这件衬衫是细竖条纹显得很精神。"
    ),
    Exercise(
        id = "u253_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看 视频 时把 手机 横 过来 画面 更大",
        targetPinyin = "Kàn shìpín shíbǎ shǒujī héng guòlái huàmiàn gèngdà",
        targetTranslation = "Saat menonton video, miringkan ponsel mendatar agar layar lebih besar.",
        sentenceWithBlank = "Arti dari 「竖」 adalah ________.",
        options = listOf("wilayah", "lokal", "wilayah perairan laut", "vertikal"),
        correctAnswer = "vertikal",
        audioToSpeak = "看视频时把手机横过来画面更大。"
    ),
    Exercise(
        id = "u253_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menonton video, miringkan ponsel mendatar agar layar lebih besar.",
        targetHanzi = "看 视频 时把 手机 横 过来 画面 更大",
        targetPinyin = "Kàn shìpín shíbǎ shǒujī héng guòlái huàmiàn gèngdà",
        wordChips = listOf("手机:shǒujī", "更大:gèngdà", "画面:huàmiàn", "看:Kàn", "过来:guòlái", "视频:shìpín", "时把:shíbǎ", "横:héng"),
        correctAnswer = "看,视频,时把,手机,横,过来,画面,更大",
        illustrationRes = 0,
        audioToSpeak = "看视频时把手机横过来画面更大。"
    ),
    Exercise(
        id = "u253_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kemeja ini bergaris vertikal tipis sehingga terlihat sangat rapi.",
        targetHanzi = "这件 衬衫 是细 竖 条纹 显得 很 精神",
        targetPinyin = "Zhèjiàn chènshān shìxì shù tiáowén xiǎnde hěn jīngshen",
        wordChips = listOf("显得:xiǎnde", "这件:Zhèjiàn", "精神:jīngshen", "条纹:tiáowén", "衬衫:chènshān", "很:hěn", "竖:shù", "是细:shìxì"),
        correctAnswer = "这件,衬衫,是细,竖,条纹,显得,很,精神",
        audioToSpeak = "这件衬衫是细竖条纹显得很精神。"
    )
)
