package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 235 - Stage 5: Poli Anak, Penyakit Dalam & Takaran
 * Kosakata: 儿科 (érkē), 内科 (nèikē), 毫升 (háoshēng)
 */

val bab235Stage5Part1Exercises = listOf(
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
            PictureOption("u235_s5_p1_p1_1", "poli anak / pediatri", "", R.drawable.art_two_friends, true),
            PictureOption("u235_s5_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u235_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u235_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u235_s5_p1_p2_1", "penyakit dalam", "", R.drawable.art_person_dokter, true),
            PictureOption("u235_s5_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u235_s5_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u235_s5_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak. (arti 儿科 = ________)",
        options = listOf("poli anak", "langkah", "awal", "progres"),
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
        wordChips = listOf("妈妈:Māma", "带:dài", "发烧的:fāshāode", "宝宝:bǎobao", "去:qù", "医院:yīyuàn", "挂:guà", "儿科:érkē"),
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
        wordChips = listOf("感冒:Gǎnmào", "咳嗽:késou", "一般:yìbān", "需要:xūyào", "去:qù", "看:kàn", "内科:nèikē"),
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
            PictureOption("u235_s5_p2_p1_1", "penyakit dalam", "", R.drawable.art_person_dokter, true),
            PictureOption("u235_s5_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u235_s5_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u235_s5_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u235_s5_p2_p2_1", "mililiter", "", R.drawable.art_food_noodles, true),
            PictureOption("u235_s5_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u235_s5_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u235_s5_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Kapasitas sebotol air mineral ini adalah lima ratus mililiter. (arti 内科 = ________)",
        options = listOf("penyakit dalam", "langkah", "awal", "progres"),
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
        wordChips = listOf("这:Zhè", "瓶:píng", "矿泉水:kuàngquánshuǐ", "的:de", "容量:róngliàng", "是:shì", "五百:wǔbǎi", "毫升:háoshēng"),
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
        wordChips = listOf("儿科:Érkē", "医生:yīshēng", "对:duì", "小朋友:xiǎopéngyou", "特别:tèbié", "有:yǒu", "耐心:nàixīn"),
        correctAnswer = "儿科,医生,对,小朋友,特别,有,耐心",
        audioToSpeak = "儿科医生对小朋友特别有耐心。"
    )
)
