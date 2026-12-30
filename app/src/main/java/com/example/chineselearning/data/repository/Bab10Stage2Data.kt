package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 10 - Stage 2: Taksi & Menyetir
 * Kosakata: 出租车 (chūzūchē), 开 (kāi)
 */

val bab10Stage2Part1Exercises = listOf(
    Exercise(
        id = "u10_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们打出租车去",
        targetPinyin = "Wǒmen dǎ chūzūchē qù",
        targetTranslation = "Kita naik taksi ke sana.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("出租车:chūzūchē", "打:dǎ", "我们:Wǒmen", "去:qù"),
        correctAnswer = "我们,打,出租车,去",
        audioToSpeak = "我们打出租车去。"
    ),
    Exercise(
        id = "u10_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸会开汽车",
        targetPinyin = "Bàba huì kāi qìchē",
        targetTranslation = "Ayah bisa menyetir mobil.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("爸爸:Bàba", "汽车:qìchē", "开:kāi", "会:huì"),
        correctAnswer = "爸爸,会,开,汽车",
        audioToSpeak = "爸爸会开汽车。"
    ),
    Exercise(
        id = "u10_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们打出租车去",
        targetPinyin = "Wǒmen dǎ chūzūchē qù",
        targetTranslation = "Kita naik taksi ke sana.",
        sentenceWithBlank = "____ 打 出租车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "去:qù", "出租车:chūzūchē", "打:dǎ"),
        correctAnswer = "我们,去",
        audioToSpeak = "我们打出租车去。"
    ),
    Exercise(
        id = "u10_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸会开汽车",
        targetPinyin = "Bàba huì kāi qìchē",
        targetTranslation = "Ayah bisa menyetir mobil.",
        sentenceWithBlank = "____ 会 开 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "汽车:qìchē", "开:kāi", "会:huì"),
        correctAnswer = "爸爸,汽车",
        audioToSpeak = "爸爸会开汽车。"
    ),
    Exercise(
        id = "u10_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出租车",
        targetPinyin = "chūzūchē",
        targetTranslation = "taksi",
        correctAnswer = "taksi",
        audioToSpeak = "出租车",
        pictureOptions = listOf(
            PictureOption("u10_s2_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u10_s2_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u10_s2_p1_p1_1", "taksi", "", R.drawable.art_trans_taxi, true),
            PictureOption("u10_s2_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u10_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开",
        targetPinyin = "kāi",
        targetTranslation = "menyetir / membuka",
        correctAnswer = "menyetir / membuka",
        audioToSpeak = "开",
        pictureOptions = listOf(
            PictureOption("u10_s2_p1_p2_4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u10_s2_p1_p2_1", "menyetir / membuka", "", R.drawable.art_gram_future, true),
            PictureOption("u10_s2_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u10_s2_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u10_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u10_s2_p1_q3_pc1_opt4", "kendaraan / mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u10_s2_p1_q3_pc1_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u10_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u10_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s2_p1_q3_pc2_opt4", "naik / duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u10_s2_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u10_s2_p1_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u10_s2_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u10_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s2_p1_q3_1", "出租车", "chūzūchē", "taksi"),
            MatchPairItem("u10_s2_p1_q3_2", "开", "kāi", "menyetir / membuka"),
            MatchPairItem("u10_s2_p1_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s2_p1_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taksi",
        sentenceWithBlank = "出租车 (________)",
        targetHanzi = "出租车",
        targetPinyin = "chūzūchē",
        correctAnswer = "chuzuche",
        keyboardKeys = listOf("c", "h", "u", "z", "e", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出租车"
    ),
    Exercise(
        id = "u10_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetir / membuka",
        sentenceWithBlank = "开 (________)",
        targetHanzi = "开",
        targetPinyin = "kāi",
        correctAnswer = "kai",
        keyboardKeys = listOf("k", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "开"
    ),
    Exercise(
        id = "u10_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 打 出租车 去",
        targetPinyin = "Wǒmen dǎ chūzūchē qù",
        targetTranslation = "Kita naik taksi ke sana.",
        options = listOf(
            "Kita naik taksi ke sana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita naik taksi ke sana.",
        audioToSpeak = "我们打出租车去。"
    ),
    Exercise(
        id = "u10_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 会 开 汽车",
        targetPinyin = "Bàba huì kāi qìchē",
        targetTranslation = "Ayah bisa menyetir mobil.",
        options = listOf(
            "Ayah bisa menyetir mobil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah bisa menyetir mobil.",
        audioToSpeak = "爸爸会开汽车。"
    ),
    Exercise(
        id = "u10_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 打 出租车 去",
        targetPinyin = "Wǒmen dǎ chūzūchē qù",
        targetTranslation = "Kita naik taksi ke sana.",
        sentenceWithBlank = "Kita naik ________ ke sana.",
        options = listOf("menyetir", "naik", "kendaraan", "taksi"),
        correctAnswer = "taksi",
        audioToSpeak = "我们打出租车去。"
    ),
    Exercise(
        id = "u10_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita naik taksi ke sana.",
        targetHanzi = "我们 打 出租车 去",
        targetPinyin = "Wǒmen dǎ chūzūchē qù",
        wordChips = listOf("出租车:chūzūchē", "打:dǎ", "我们:Wǒmen", "去:qù"),
        correctAnswer = "我们,打,出租车,去",
        illustrationRes = 0,
        audioToSpeak = "我们打出租车去。"
    ),
    Exercise(
        id = "u10_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayah bisa menyetir mobil.",
        targetHanzi = "爸爸 会 开 汽车",
        targetPinyin = "Bàba huì kāi qìchē",
        wordChips = listOf("爸爸:Bàba", "汽车:qìchē", "开:kāi", "会:huì"),
        correctAnswer = "爸爸,会,开,汽车",
        audioToSpeak = "爸爸会开汽车。"
    )
)

val bab10Stage2Part2Exercises = listOf(
    Exercise(
        id = "u10_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出租车",
        targetPinyin = "chūzūchē",
        targetTranslation = "taksi",
        correctAnswer = "taksi",
        audioToSpeak = "出租车",
        pictureOptions = listOf(
            PictureOption("u10_s2_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u10_s2_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u10_s2_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u10_s2_p2_p1_1", "taksi", "", R.drawable.art_trans_taxi, true)
        )
    ),
    Exercise(
        id = "u10_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开",
        targetPinyin = "kāi",
        targetTranslation = "menyetir / membuka",
        correctAnswer = "menyetir / membuka",
        audioToSpeak = "开",
        pictureOptions = listOf(
            PictureOption("u10_s2_p2_p2_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u10_s2_p2_p2_1", "menyetir / membuka", "", R.drawable.art_gram_future, true),
            PictureOption("u10_s2_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u10_s2_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u10_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车",
        targetPinyin = "chē",
        targetTranslation = "kendaraan / mobil",
        correctAnswer = "kendaraan / mobil",
        audioToSpeak = "车",
        pictureOptions = listOf(
            PictureOption("u10_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u10_s2_p2_q3_pc1_opt2", "kendaraan / mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u10_s2_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u10_s2_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u10_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坐",
        targetPinyin = "zuò",
        targetTranslation = "naik / duduk",
        correctAnswer = "naik / duduk",
        audioToSpeak = "坐",
        pictureOptions = listOf(
            PictureOption("u10_s2_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u10_s2_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u10_s2_p2_q3_pc2_opt4", "naik / duduk", "", R.drawable.art_fam_chair, true),
            PictureOption("u10_s2_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u10_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u10_s2_p2_q3_1", "出租车", "chūzūchē", "taksi"),
            MatchPairItem("u10_s2_p2_q3_2", "开", "kāi", "menyetir / membuka"),
            MatchPairItem("u10_s2_p2_q3_3", "车", "chē", "kendaraan / mobil"),
            MatchPairItem("u10_s2_p2_q3_4", "坐", "zuò", "naik / duduk")
        )
    ),
    Exercise(
        id = "u10_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taksi",
        sentenceWithBlank = "出租车 (________)",
        targetHanzi = "出租车",
        targetPinyin = "chūzūchē",
        correctAnswer = "chuzuche",
        keyboardKeys = listOf("c", "h", "u", "z", "e", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出租车"
    ),
    Exercise(
        id = "u10_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetir / membuka",
        sentenceWithBlank = "开 (________)",
        targetHanzi = "开",
        targetPinyin = "kāi",
        correctAnswer = "kai",
        keyboardKeys = listOf("k", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "开"
    ),
    Exercise(
        id = "u10_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 下大雨 了咱们 坐 出租车 吧",
        targetPinyin = "Wàimiàn xiàdàyǔ lezánmen zuò chūzūchē ba",
        targetTranslation = "Di luar hujan deras, kita naik taksi saja ya.",
        options = listOf(
            "Di luar hujan deras, kita naik taksi saja ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar hujan deras, kita naik taksi saja ya.",
        audioToSpeak = "外面下大雨了咱们坐出租车吧。"
    ),
    Exercise(
        id = "u10_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请帮 我 开 一下 窗户 透气",
        targetPinyin = "Qǐngbāng wǒ kāi yíxià chuānghu tòuqì",
        targetTranslation = "Tolong bukakan jendela sebentar agar udara masuk.",
        options = listOf(
            "Tolong bukakan jendela sebentar agar udara masuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bukakan jendela sebentar agar udara masuk.",
        audioToSpeak = "请帮我开一下窗户透气。"
    ),
    Exercise(
        id = "u10_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外面 下大雨 了咱们 坐 出租车 吧",
        targetPinyin = "Wàimiàn xiàdàyǔ lezánmen zuò chūzūchē ba",
        targetTranslation = "Di luar hujan deras, kita naik taksi saja ya.",
        sentenceWithBlank = "Di luar hujan deras, kita naik ________ saja ya.",
        options = listOf("kendaraan", "naik", "menyetir", "taksi"),
        correctAnswer = "taksi",
        audioToSpeak = "外面下大雨了咱们坐出租车吧。"
    ),
    Exercise(
        id = "u10_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar hujan deras, kita naik taksi saja ya.",
        targetHanzi = "外面 下大雨 了咱们 坐 出租车 吧",
        targetPinyin = "Wàimiàn xiàdàyǔ lezánmen zuò chūzūchē ba",
        wordChips = listOf("外面:Wàimiàn", "坐:zuò", "吧:ba", "出租车:chūzūchē", "下大雨:xiàdàyǔ", "了咱们:lezánmen"),
        correctAnswer = "外面,下大雨,了咱们,坐,出租车,吧",
        illustrationRes = 0,
        audioToSpeak = "外面下大雨了咱们坐出租车吧。"
    ),
    Exercise(
        id = "u10_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong bukakan jendela sebentar agar udara masuk.",
        targetHanzi = "请帮 我 开 一下 窗户 透气",
        targetPinyin = "Qǐngbāng wǒ kāi yíxià chuānghu tòuqì",
        wordChips = listOf("窗户:chuānghu", "我:wǒ", "请帮:Qǐngbāng", "透气:tòuqì", "一下:yíxià", "开:kāi"),
        correctAnswer = "请帮,我,开,一下,窗户,透气",
        audioToSpeak = "请帮我开一下窗户透气。"
    )
)
