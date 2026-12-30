package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 235 - Stage 5: Poli Anak, Penyakit Dalam & Takaran
 * Kosakata: 儿科 (érkē), 内科 (nèikē), 毫升 (háoshēng)
 */

val bab235Stage5Part1Exercises = listOf(
    Exercise(
        id = "u235_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈带发烧的宝宝去医院挂儿科",
        targetPinyin = "Māma dài fāshāode bǎobao qù yīyuàn guà érkē",
        targetTranslation = "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.",
        dialogueSpeakerText = "感冒咳嗽一般需要去看内科",
        dialogueSpeakerPinyin = "Gǎnmào késou yìbān xūyào qù kàn nèikē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妈妈:Māma", "发烧的:fāshāode", "去:qù", "宝宝:bǎobao", "挂:guà", "儿科:érkē", "带:dài", "医院:yīyuàn"),
        correctAnswer = "妈妈,带,发烧的,宝宝,去,医院,挂,儿科",
        audioToSpeak = "妈妈带发烧的宝宝去医院挂儿科。"
    ),
    Exercise(
        id = "u235_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "感冒咳嗽一般需要去看内科",
        targetPinyin = "Gǎnmào késou yìbān xūyào qù kàn nèikē",
        targetTranslation = "Flu dan batuk biasanya perlu diperiksa ke poli penyakit dalam.",
        dialogueSpeakerText = "妈妈带发烧的宝宝去医院挂儿科",
        dialogueSpeakerPinyin = "Māma dài fāshāode bǎobao qù yīyuàn guà érkē",
        dialogueBlankIsFirst = false,
        wordChips = listOf("内科:nèikē", "去:qù", "需要:xūyào", "咳嗽:késou", "一般:yìbān", "感冒:Gǎnmào", "看:kàn"),
        correctAnswer = "感冒,咳嗽,一般,需要,去,看,内科",
        audioToSpeak = "感冒咳嗽一般需要去看内科。"
    ),
    Exercise(
        id = "u235_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈带发烧的宝宝去医院挂儿科",
        targetPinyin = "Māma dài fāshāode bǎobao qù yīyuàn guà érkē",
        targetTranslation = "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.",
        sentenceWithBlank = "____ 带 发烧的 宝宝 去 医院 挂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "儿科:érkē", "发烧的:fāshāode", "去:qù"),
        correctAnswer = "妈妈,儿科",
        audioToSpeak = "妈妈带发烧的宝宝去医院挂儿科。"
    ),
    Exercise(
        id = "u235_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "感冒咳嗽一般需要去看内科",
        targetPinyin = "Gǎnmào késou yìbān xūyào qù kàn nèikē",
        targetTranslation = "Flu dan batuk biasanya perlu diperiksa ke poli penyakit dalam.",
        sentenceWithBlank = "____ 咳嗽 一般 需要 去 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("感冒:Gǎnmào", "内科:nèikē", "去:qù", "需要:xūyào"),
        correctAnswer = "感冒,内科",
        audioToSpeak = "感冒咳嗽一般需要去看内科。"
    ),
    Exercise(
        id = "u235_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿科",
        targetPinyin = "érkē",
        targetTranslation = "poli anak / pediatri",
        correctAnswer = "poli anak / pediatri",
        audioToSpeak = "儿科",
        pictureOptions = listOf(
            PictureOption("u235_s5_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u235_s5_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u235_s5_p1_p1_1", "poli anak / pediatri", "", R.drawable.art_two_friends, true),
            PictureOption("u235_s5_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u235_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内科",
        targetPinyin = "nèikē",
        targetTranslation = "penyakit dalam",
        correctAnswer = "penyakit dalam",
        audioToSpeak = "内科",
        pictureOptions = listOf(
            PictureOption("u235_s5_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u235_s5_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u235_s5_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u235_s5_p1_p2_1", "penyakit dalam", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u235_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s5_p1_q3_pc1_opt2", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s5_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u235_s5_p1_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u235_s5_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u235_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s5_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u235_s5_p1_q3_pc2_opt4", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s5_p1_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u235_s5_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u235_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s5_p1_q3_1", "儿科", "érkē", "poli anak / pediatri"),
            MatchPairItem("u235_s5_p1_q3_2", "内科", "nèikē", "penyakit dalam"),
            MatchPairItem("u235_s5_p1_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s5_p1_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "poli anak / pediatri",
        sentenceWithBlank = "儿科 (________)",
        targetHanzi = "儿科",
        targetPinyin = "érkē",
        correctAnswer = "erke",
        keyboardKeys = listOf("e", "r", "k", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "儿科"
    ),
    Exercise(
        id = "u235_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyakit dalam",
        sentenceWithBlank = "内科 (________)",
        targetHanzi = "内科",
        targetPinyin = "nèikē",
        correctAnswer = "neike",
        keyboardKeys = listOf("n", "e", "i", "k", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "内科"
    ),
    Exercise(
        id = "u235_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 带 发烧的 宝宝 去 医院 挂 儿科",
        targetPinyin = "Māma dài fāshāode bǎobao qù yīyuàn guà érkē",
        targetTranslation = "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.",
        options = listOf(
            "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.",
        audioToSpeak = "妈妈带发烧的宝宝去医院挂儿科。"
    ),
    Exercise(
        id = "u235_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感冒 咳嗽 一般 需要 去 看 内科",
        targetPinyin = "Gǎnmào késou yìbān xūyào qù kàn nèikē",
        targetTranslation = "Flu dan batuk biasanya perlu diperiksa ke poli penyakit dalam.",
        options = listOf(
            "Flu dan batuk biasanya perlu diperiksa ke poli penyakit dalam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Flu dan batuk biasanya perlu diperiksa ke poli penyakit dalam.",
        audioToSpeak = "感冒咳嗽一般需要去看内科。"
    ),
    Exercise(
        id = "u235_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 带 发烧的 宝宝 去 医院 挂 儿科",
        targetPinyin = "Māma dài fāshāode bǎobao qù yīyuàn guà érkē",
        targetTranslation = "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.",
        sentenceWithBlank = "Ibu membawa bayi yang demam ke rumah sakit mendaftar di ________.",
        options = listOf("langkah", "awal", "progres", "poli anak"),
        correctAnswer = "poli anak",
        audioToSpeak = "妈妈带发烧的宝宝去医院挂儿科。"
    ),
    Exercise(
        id = "u235_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.",
        targetHanzi = "妈妈 带 发烧的 宝宝 去 医院 挂 儿科",
        targetPinyin = "Māma dài fāshāode bǎobao qù yīyuàn guà érkē",
        wordChips = listOf("妈妈:Māma", "发烧的:fāshāode", "去:qù", "宝宝:bǎobao", "挂:guà", "儿科:érkē", "带:dài", "医院:yīyuàn"),
        correctAnswer = "妈妈,带,发烧的,宝宝,去,医院,挂,儿科",
        illustrationRes = 0,
        audioToSpeak = "妈妈带发烧的宝宝去医院挂儿科。"
    ),
    Exercise(
        id = "u235_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Flu dan batuk biasanya perlu diperiksa ke poli penyakit dalam.",
        targetHanzi = "感冒 咳嗽 一般 需要 去 看 内科",
        targetPinyin = "Gǎnmào késou yìbān xūyào qù kàn nèikē",
        wordChips = listOf("内科:nèikē", "去:qù", "需要:xūyào", "咳嗽:késou", "一般:yìbān", "感冒:Gǎnmào", "看:kàn"),
        correctAnswer = "感冒,咳嗽,一般,需要,去,看,内科",
        audioToSpeak = "感冒咳嗽一般需要去看内科。"
    )
)

val bab235Stage5Part2Exercises = listOf(
    Exercise(
        id = "u235_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内科",
        targetPinyin = "nèikē",
        targetTranslation = "penyakit dalam",
        correctAnswer = "penyakit dalam",
        audioToSpeak = "内科",
        pictureOptions = listOf(
            PictureOption("u235_s5_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u235_s5_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u235_s5_p2_p1_1", "penyakit dalam", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u235_s5_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u235_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毫升",
        targetPinyin = "háoshēng",
        targetTranslation = "mililiter",
        correctAnswer = "mililiter",
        audioToSpeak = "毫升",
        pictureOptions = listOf(
            PictureOption("u235_s5_p2_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u235_s5_p2_p2_1", "mililiter", "", R.drawable.art_pos_up, true),
            PictureOption("u235_s5_p2_p2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u235_s5_p2_p2_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u235_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s5_p2_q3_pc1_opt3", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s5_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u235_s5_p2_q3_pc1_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u235_s5_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u235_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s5_p2_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u235_s5_p2_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u235_s5_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u235_s5_p2_q3_pc2_opt4", "awal / pendahuluan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s5_p2_q3_1", "内科", "nèikē", "penyakit dalam"),
            MatchPairItem("u235_s5_p2_q3_2", "毫升", "háoshēng", "mililiter"),
            MatchPairItem("u235_s5_p2_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s5_p2_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyakit dalam",
        sentenceWithBlank = "内科 (________)",
        targetHanzi = "内科",
        targetPinyin = "nèikē",
        correctAnswer = "neike",
        keyboardKeys = listOf("n", "e", "i", "k", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "内科"
    ),
    Exercise(
        id = "u235_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mililiter",
        sentenceWithBlank = "毫升 (________)",
        targetHanzi = "毫升",
        targetPinyin = "háoshēng",
        correctAnswer = "haosheng",
        keyboardKeys = listOf("h", "a", "o", "s", "e", "n", "g", "i", "u", "b", "d", "j"),
        audioToSpeak = "毫升"
    ),
    Exercise(
        id = "u235_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 瓶 矿泉水 的 容量 是 五百 毫升",
        targetPinyin = "Zhè píng kuàngquánshuǐ de róngliàng shì wǔbǎi háoshēng",
        targetTranslation = "Kapasitas sebotol air mineral ini adalah lima ratus mililiter.",
        options = listOf(
            "Kapasitas sebotol air mineral ini adalah lima ratus mililiter.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kapasitas sebotol air mineral ini adalah lima ratus mililiter.",
        audioToSpeak = "这瓶矿泉水的容量是五百毫升。"
    ),
    Exercise(
        id = "u235_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "儿科 医生 对 小朋友 特别 有 耐心",
        targetPinyin = "Érkē yīshēng duì xiǎopéngyou tèbié yǒu nàixīn",
        targetTranslation = "Dokter poli anak sangat sabar terhadap anak-anak.",
        options = listOf(
            "Dokter poli anak sangat sabar terhadap anak-anak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dokter poli anak sangat sabar terhadap anak-anak.",
        audioToSpeak = "儿科医生对小朋友特别有耐心。"
    ),
    Exercise(
        id = "u235_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 瓶 矿泉水 的 容量 是 五百 毫升",
        targetPinyin = "Zhè píng kuàngquánshuǐ de róngliàng shì wǔbǎi háoshēng",
        targetTranslation = "Kapasitas sebotol air mineral ini adalah lima ratus mililiter.",
        sentenceWithBlank = "Arti dari 「内科」 adalah ________.",
        options = listOf("progres", "awal", "penyakit dalam", "langkah"),
        correctAnswer = "penyakit dalam",
        audioToSpeak = "这瓶矿泉水的容量是五百毫升。"
    ),
    Exercise(
        id = "u235_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kapasitas sebotol air mineral ini adalah lima ratus mililiter.",
        targetHanzi = "这 瓶 矿泉水 的 容量 是 五百 毫升",
        targetPinyin = "Zhè píng kuàngquánshuǐ de róngliàng shì wǔbǎi háoshēng",
        wordChips = listOf("是:shì", "容量:róngliàng", "五百:wǔbǎi", "这:Zhè", "毫升:háoshēng", "瓶:píng", "的:de", "矿泉水:kuàngquánshuǐ"),
        correctAnswer = "这,瓶,矿泉水,的,容量,是,五百,毫升",
        illustrationRes = 0,
        audioToSpeak = "这瓶矿泉水的容量是五百毫升。"
    ),
    Exercise(
        id = "u235_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dokter poli anak sangat sabar terhadap anak-anak.",
        targetHanzi = "儿科 医生 对 小朋友 特别 有 耐心",
        targetPinyin = "Érkē yīshēng duì xiǎopéngyou tèbié yǒu nàixīn",
        wordChips = listOf("医生:yīshēng", "儿科:Érkē", "小朋友:xiǎopéngyou", "特别:tèbié", "对:duì", "耐心:nàixīn", "有:yǒu"),
        correctAnswer = "儿科,医生,对,小朋友,特别,有,耐心",
        audioToSpeak = "儿科医生对小朋友特别有耐心。"
    )
)
