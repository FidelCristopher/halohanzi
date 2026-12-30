package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 2: Dalam & Luar
 * Kosakata: 里 (lǐ), 外边 (wàibian)
 */

val bab9Stage2Part1Exercises = listOf(
    Exercise(
        id = "u9_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水在杯子里",
        targetPinyin = "Shuǐ zài bēizi lǐ",
        targetTranslation = "Air ada di dalam gelas.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("水:Shuǐ", "在:zài", "杯子:bēizi", "里:lǐ"),
        correctAnswer = "水,在,杯子,里",
        audioToSpeak = "水在杯子里。"
    ),
    Exercise(
        id = "u9_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外边正在下雨呢",
        targetPinyin = "Wàibian zhèngzài xiàyǔ ne",
        targetTranslation = "Di luar sedang turun hujan.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("呢:ne", "外边:Wàibian", "正在:zhèngzài", "下雨:xiàyǔ"),
        correctAnswer = "外边,正在,下雨,呢",
        audioToSpeak = "外边正在下雨呢。"
    ),
    Exercise(
        id = "u9_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水在杯子里",
        targetPinyin = "Shuǐ zài bēizi lǐ",
        targetTranslation = "Air ada di dalam gelas.",
        sentenceWithBlank = "____ 在 杯子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水:Shuǐ", "里:lǐ", "在:zài", "杯子:bēizi"),
        correctAnswer = "水,里",
        audioToSpeak = "水在杯子里。"
    ),
    Exercise(
        id = "u9_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外边正在下雨呢",
        targetPinyin = "Wàibian zhèngzài xiàyǔ ne",
        targetTranslation = "Di luar sedang turun hujan.",
        sentenceWithBlank = "____ 正在 下雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外边:Wàibian", "呢:ne", "正在:zhèngzài", "下雨:xiàyǔ"),
        correctAnswer = "外边,呢",
        audioToSpeak = "外边正在下雨呢。"
    ),
    Exercise(
        id = "u9_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里",
        targetPinyin = "lǐ",
        targetTranslation = "dalam",
        correctAnswer = "dalam",
        audioToSpeak = "里",
        pictureOptions = listOf(
            PictureOption("u9_s2_p1_p1_1", "dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u9_s2_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u9_s2_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s2_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u9_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外边",
        targetPinyin = "wàibian",
        targetTranslation = "luar",
        correctAnswer = "luar",
        audioToSpeak = "外边",
        pictureOptions = listOf(
            PictureOption("u9_s2_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u9_s2_p1_p2_1", "luar", "", R.drawable.art_pos_out, true),
            PictureOption("u9_s2_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u9_s2_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u9_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u9_s2_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u9_s2_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s2_p1_q3_pc1_opt4", "atas", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u9_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s2_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u9_s2_p1_q3_pc2_opt4", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s2_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u9_s2_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u9_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s2_p1_q3_1", "里", "lǐ", "dalam"),
            MatchPairItem("u9_s2_p1_q3_2", "外边", "wàibian", "luar"),
            MatchPairItem("u9_s2_p1_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s2_p1_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam",
        sentenceWithBlank = "里 (________)",
        targetHanzi = "里",
        targetPinyin = "lǐ",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "里"
    ),
    Exercise(
        id = "u9_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar",
        sentenceWithBlank = "外边 (________)",
        targetHanzi = "外边",
        targetPinyin = "wàibian",
        correctAnswer = "waibian",
        keyboardKeys = listOf("w", "a", "i", "b", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "外边"
    ),
    Exercise(
        id = "u9_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水 在 杯子 里",
        targetPinyin = "Shuǐ zài bēizi lǐ",
        targetTranslation = "Air ada di dalam gelas.",
        options = listOf(
            "Air ada di dalam gelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Air ada di dalam gelas.",
        audioToSpeak = "水在杯子里。"
    ),
    Exercise(
        id = "u9_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外边 正在 下雨 呢",
        targetPinyin = "Wàibian zhèngzài xiàyǔ ne",
        targetTranslation = "Di luar sedang turun hujan.",
        options = listOf(
            "Di luar sedang turun hujan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar sedang turun hujan.",
        audioToSpeak = "外边正在下雨呢。"
    ),
    Exercise(
        id = "u9_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "水 在 杯子 里",
        targetPinyin = "Shuǐ zài bēizi lǐ",
        targetTranslation = "Air ada di dalam gelas.",
        sentenceWithBlank = "Air ada di ________ gelas.",
        options = listOf("luar", "bawah", "atas", "dalam"),
        correctAnswer = "dalam",
        audioToSpeak = "水在杯子里。"
    ),
    Exercise(
        id = "u9_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air ada di dalam gelas.",
        targetHanzi = "水 在 杯子 里",
        targetPinyin = "Shuǐ zài bēizi lǐ",
        wordChips = listOf("水:Shuǐ", "在:zài", "杯子:bēizi", "里:lǐ"),
        correctAnswer = "水,在,杯子,里",
        illustrationRes = 0,
        audioToSpeak = "水在杯子里。"
    ),
    Exercise(
        id = "u9_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar sedang turun hujan.",
        targetHanzi = "外边 正在 下雨 呢",
        targetPinyin = "Wàibian zhèngzài xiàyǔ ne",
        wordChips = listOf("呢:ne", "外边:Wàibian", "正在:zhèngzài", "下雨:xiàyǔ"),
        correctAnswer = "外边,正在,下雨,呢",
        audioToSpeak = "外边正在下雨呢。"
    )
)

val bab9Stage2Part2Exercises = listOf(
    Exercise(
        id = "u9_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里",
        targetPinyin = "lǐ",
        targetTranslation = "dalam",
        correctAnswer = "dalam",
        audioToSpeak = "里",
        pictureOptions = listOf(
            PictureOption("u9_s2_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u9_s2_p2_p1_1", "dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u9_s2_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u9_s2_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u9_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外边",
        targetPinyin = "wàibian",
        targetTranslation = "luar",
        correctAnswer = "luar",
        audioToSpeak = "外边",
        pictureOptions = listOf(
            PictureOption("u9_s2_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u9_s2_p2_p2_1", "luar", "", R.drawable.art_pos_out, true),
            PictureOption("u9_s2_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u9_s2_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u9_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s2_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u9_s2_p2_q3_pc1_opt4", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s2_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u9_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u9_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s2_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u9_s2_p2_q3_pc2_opt4", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s2_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u9_s2_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u9_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s2_p2_q3_1", "里", "lǐ", "dalam"),
            MatchPairItem("u9_s2_p2_q3_2", "外边", "wàibian", "luar"),
            MatchPairItem("u9_s2_p2_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s2_p2_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam",
        sentenceWithBlank = "里 (________)",
        targetHanzi = "里",
        targetPinyin = "lǐ",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "里"
    ),
    Exercise(
        id = "u9_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar",
        sentenceWithBlank = "外边 (________)",
        targetHanzi = "外边",
        targetPinyin = "wàibian",
        correctAnswer = "waibian",
        keyboardKeys = listOf("w", "a", "i", "b", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "外边"
    ),
    Exercise(
        id = "u9_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书包 里有 两 本 汉语 书",
        targetPinyin = "Shūbāo lǐyǒu liǎng běn Hànyǔ shū",
        targetTranslation = "Di dalam tas ada dua buku bahasa Mandarin.",
        options = listOf(
            "Di dalam tas ada dua buku bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam tas ada dua buku bahasa Mandarin.",
        audioToSpeak = "书包里有两本汉语书。"
    ),
    Exercise(
        id = "u9_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外边 风大 快进 屋 里 吧",
        targetPinyin = "Wàibian fēngdà kuàijìn wū lǐ ba",
        targetTranslation = "Di luar angin kencang, cepat masuk ke dalam rumah ya.",
        options = listOf(
            "Di luar angin kencang, cepat masuk ke dalam rumah ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar angin kencang, cepat masuk ke dalam rumah ya.",
        audioToSpeak = "外边风大快进屋里吧。"
    ),
    Exercise(
        id = "u9_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "书包 里有 两 本 汉语 书",
        targetPinyin = "Shūbāo lǐyǒu liǎng běn Hànyǔ shū",
        targetTranslation = "Di dalam tas ada dua buku bahasa Mandarin.",
        sentenceWithBlank = "Di ________ tas ada dua buku bahasa Mandarin.",
        options = listOf("luar", "bawah", "atas", "dalam"),
        correctAnswer = "dalam",
        audioToSpeak = "书包里有两本汉语书。"
    ),
    Exercise(
        id = "u9_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam tas ada dua buku bahasa Mandarin.",
        targetHanzi = "书包 里有 两 本 汉语 书",
        targetPinyin = "Shūbāo lǐyǒu liǎng běn Hànyǔ shū",
        wordChips = listOf("书:shū", "两:liǎng", "里有:lǐyǒu", "汉语:Hànyǔ", "书包:Shūbāo", "本:běn"),
        correctAnswer = "书包,里有,两,本,汉语,书",
        illustrationRes = 0,
        audioToSpeak = "书包里有两本汉语书。"
    ),
    Exercise(
        id = "u9_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar angin kencang, cepat masuk ke dalam rumah ya.",
        targetHanzi = "外边 风大 快进 屋 里 吧",
        targetPinyin = "Wàibian fēngdà kuàijìn wū lǐ ba",
        wordChips = listOf("快进:kuàijìn", "里:lǐ", "外边:Wàibian", "屋:wū", "吧:ba", "风大:fēngdà"),
        correctAnswer = "外边,风大,快进,屋,里,吧",
        audioToSpeak = "外边风大快进屋里吧。"
    )
)
