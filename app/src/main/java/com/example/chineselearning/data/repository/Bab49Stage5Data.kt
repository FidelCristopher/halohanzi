package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 49 - Stage 5: Hampir Sama, Perubahan & Berubah
 * Kosakata: 差不多 (chàbuduō), 变化 (biànhuà), 变 (biàn)
 */

val bab49Stage5Part1Exercises = listOf(
    Exercise(
        id = "u49_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "两边气温差不多",
        targetPinyin = "Liǎng biān qìwēn chàbuduō",
        targetTranslation = "Suhu di kedua tempat hampir sama.",
        dialogueSpeakerText = "天气变化真快呀",
        dialogueSpeakerPinyin = "Tiānqì biànhuà zhēn kuài ya",
        dialogueBlankIsFirst = true,
        wordChips = listOf("边:biān", "差不多:chàbuduō", "两:Liǎng", "气温:qìwēn"),
        correctAnswer = "两,边,气温,差不多",
        audioToSpeak = "两边气温差不多。"
    ),
    Exercise(
        id = "u49_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气变化真快呀",
        targetPinyin = "Tiānqì biànhuà zhēn kuài ya",
        targetTranslation = "Perubahan cuaca sungguh cepat ya.",
        dialogueSpeakerText = "两边气温差不多",
        dialogueSpeakerPinyin = "Liǎng biān qìwēn chàbuduō",
        dialogueBlankIsFirst = false,
        wordChips = listOf("变化:biànhuà", "呀:ya", "快:kuài", "真:zhēn", "天气:Tiānqì"),
        correctAnswer = "天气,变化,真,快,呀",
        audioToSpeak = "天气变化真快呀。"
    ),
    Exercise(
        id = "u49_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "两边气温差不多",
        targetPinyin = "Liǎng biān qìwēn chàbuduō",
        targetTranslation = "Suhu di kedua tempat hampir sama.",
        sentenceWithBlank = "____ 边 气温 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("两:Liǎng", "差不多:chàbuduō", "边:biān", "气温:qìwēn"),
        correctAnswer = "两,差不多",
        audioToSpeak = "两边气温差不多。"
    ),
    Exercise(
        id = "u49_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气变化真快呀",
        targetPinyin = "Tiānqì biànhuà zhēn kuài ya",
        targetTranslation = "Perubahan cuaca sungguh cepat ya.",
        sentenceWithBlank = "____ 变化 真 快 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "呀:ya", "变化:biànhuà", "快:kuài"),
        correctAnswer = "天气,呀",
        audioToSpeak = "天气变化真快呀。"
    ),
    Exercise(
        id = "u49_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差不多",
        targetPinyin = "chàbuduō",
        targetTranslation = "hampir sama / mirip",
        correctAnswer = "hampir sama / mirip",
        audioToSpeak = "差不多",
        pictureOptions = listOf(
            PictureOption("u49_s5_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u49_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u49_s5_p1_p1_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u49_s5_p1_p1_1", "hampir sama / mirip", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u49_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变化",
        targetPinyin = "biànhuà",
        targetTranslation = "perubahan",
        correctAnswer = "perubahan",
        audioToSpeak = "变化",
        pictureOptions = listOf(
            PictureOption("u49_s5_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u49_s5_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u49_s5_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u49_s5_p1_p2_1", "perubahan", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u49_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s5_p1_q3_pc1_opt4", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s5_p1_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u49_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u49_s5_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u49_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s5_p1_q3_pc2_opt1", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s5_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u49_s5_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u49_s5_p1_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u49_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p1_q3_1", "差不多", "chàbuduō", "hampir sama / mirip"),
            MatchPairItem("u49_s5_p1_q3_2", "变化", "biànhuà", "perubahan"),
            MatchPairItem("u49_s5_p1_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s5_p1_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hampir sama / mirip",
        sentenceWithBlank = "差不多 (________)",
        targetHanzi = "差不多",
        targetPinyin = "chàbuduō",
        correctAnswer = "chabuduo",
        keyboardKeys = listOf("c", "h", "a", "b", "u", "d", "o", "e", "i", "g", "j", "l"),
        audioToSpeak = "差不多"
    ),
    Exercise(
        id = "u49_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perubahan",
        sentenceWithBlank = "变化 (________)",
        targetHanzi = "变化",
        targetPinyin = "biànhuà",
        correctAnswer = "bianhua",
        keyboardKeys = listOf("b", "i", "a", "n", "h", "u", "e", "o", "d", "g", "j", "l"),
        audioToSpeak = "变化"
    ),
    Exercise(
        id = "u49_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 边 气温 差不多",
        targetPinyin = "Liǎng biān qìwēn chàbuduō",
        targetTranslation = "Suhu di kedua tempat hampir sama.",
        options = listOf(
            "Suhu di kedua tempat hampir sama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suhu di kedua tempat hampir sama.",
        audioToSpeak = "两边气温差不多。"
    ),
    Exercise(
        id = "u49_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 变化 真 快 呀",
        targetPinyin = "Tiānqì biànhuà zhēn kuài ya",
        targetTranslation = "Perubahan cuaca sungguh cepat ya.",
        options = listOf(
            "Perubahan cuaca sungguh cepat ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perubahan cuaca sungguh cepat ya.",
        audioToSpeak = "天气变化真快呀。"
    ),
    Exercise(
        id = "u49_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "两 边 气温 差不多",
        targetPinyin = "Liǎng biān qìwēn chàbuduō",
        targetTranslation = "Suhu di kedua tempat hampir sama.",
        sentenceWithBlank = "Suhu di kedua tempat ________.",
        options = listOf("hampir sama", "angin", "sejuk", "bertiup kencang"),
        correctAnswer = "hampir sama",
        audioToSpeak = "两边气温差不多。"
    ),
    Exercise(
        id = "u49_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu di kedua tempat hampir sama.",
        targetHanzi = "两 边 气温 差不多",
        targetPinyin = "Liǎng biān qìwēn chàbuduō",
        wordChips = listOf("边:biān", "差不多:chàbuduō", "两:Liǎng", "气温:qìwēn"),
        correctAnswer = "两,边,气温,差不多",
        illustrationRes = 0,
        audioToSpeak = "两边气温差不多。"
    ),
    Exercise(
        id = "u49_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perubahan cuaca sungguh cepat ya.",
        targetHanzi = "天气 变化 真 快 呀",
        targetPinyin = "Tiānqì biànhuà zhēn kuài ya",
        wordChips = listOf("变化:biànhuà", "呀:ya", "快:kuài", "真:zhēn", "天气:Tiānqì"),
        correctAnswer = "天气,变化,真,快,呀",
        audioToSpeak = "天气变化真快呀。"
    )
)

val bab49Stage5Part2Exercises = listOf(
    Exercise(
        id = "u49_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变化",
        targetPinyin = "biànhuà",
        targetTranslation = "perubahan",
        correctAnswer = "perubahan",
        audioToSpeak = "变化",
        pictureOptions = listOf(
            PictureOption("u49_s5_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u49_s5_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u49_s5_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u49_s5_p2_p1_1", "perubahan", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u49_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变",
        targetPinyin = "biàn",
        targetTranslation = "berubah menjadi",
        correctAnswer = "berubah menjadi",
        audioToSpeak = "变",
        pictureOptions = listOf(
            PictureOption("u49_s5_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u49_s5_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u49_s5_p2_p2_1", "berubah menjadi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s5_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u49_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s5_p2_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u49_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u49_s5_p2_q3_pc1_opt4", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s5_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u49_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s5_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u49_s5_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u49_s5_p2_q3_pc2_opt3", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s5_p2_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u49_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p2_q3_1", "变化", "biànhuà", "perubahan"),
            MatchPairItem("u49_s5_p2_q3_2", "变", "biàn", "berubah menjadi"),
            MatchPairItem("u49_s5_p2_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s5_p2_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perubahan",
        sentenceWithBlank = "变化 (________)",
        targetHanzi = "变化",
        targetPinyin = "biànhuà",
        correctAnswer = "bianhua",
        keyboardKeys = listOf("b", "i", "a", "n", "h", "u", "e", "o", "d", "g", "j", "l"),
        audioToSpeak = "变化"
    ),
    Exercise(
        id = "u49_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah menjadi",
        sentenceWithBlank = "变 (________)",
        targetHanzi = "变",
        targetPinyin = "biàn",
        correctAnswer = "bian",
        keyboardKeys = listOf("b", "i", "a", "n", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "变"
    ),
    Exercise(
        id = "u49_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天气温 变化很大 早晚温差 常常 超过 十度",
        targetPinyin = "Chūntiānqìwēn biànhuàhěndà zǎowǎnwēnchā chángcháng chāoguò shídù",
        targetTranslation = "Suhu musim semi berubah drastis, selisih pagi dan malam sering melebihi sepuluh derajat.",
        options = listOf(
            "Suhu musim semi berubah drastis, selisih pagi dan malam sering melebihi sepuluh derajat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suhu musim semi berubah drastis, selisih pagi dan malam sering melebihi sepuluh derajat.",
        audioToSpeak = "春天气温变化很大早晚温差常常超过十度。"
    ),
    Exercise(
        id = "u49_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳下山 以后天空 渐渐变暗 路灯也 陆续亮了 起来",
        targetPinyin = "Tàiyángxiàshān yǐhòutiānkōng jiànjiànbiànàn lùdēngyě lùxùliàngle qǐlái",
        targetTranslation = "Setelah matahari terbenam langit perlahan gelap dan lampu jalan mulai menyala.",
        options = listOf(
            "Setelah matahari terbenam langit perlahan gelap dan lampu jalan mulai menyala.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah matahari terbenam langit perlahan gelap dan lampu jalan mulai menyala.",
        audioToSpeak = "太阳下山以后天空渐渐变暗路灯也陆续亮了起来。"
    ),
    Exercise(
        id = "u49_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天气温 变化很大 早晚温差 常常 超过 十度",
        targetPinyin = "Chūntiānqìwēn biànhuàhěndà zǎowǎnwēnchā chángcháng chāoguò shídù",
        targetTranslation = "Suhu musim semi berubah drastis, selisih pagi dan malam sering melebihi sepuluh derajat.",
        sentenceWithBlank = "Arti dari 「变化」 adalah ________.",
        options = listOf("angin", "bertiup kencang", "perubahan", "sejuk"),
        correctAnswer = "perubahan",
        audioToSpeak = "春天气温变化很大早晚温差常常超过十度。"
    ),
    Exercise(
        id = "u49_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu musim semi berubah drastis, selisih pagi dan malam sering melebihi sepuluh derajat.",
        targetHanzi = "春天气温 变化很大 早晚温差 常常 超过 十度",
        targetPinyin = "Chūntiānqìwēn biànhuàhěndà zǎowǎnwēnchā chángcháng chāoguò shídù",
        wordChips = listOf("十度:shídù", "常常:chángcháng", "春天气温:Chūntiānqìwēn", "超过:chāoguò", "变化很大:biànhuàhěndà", "早晚温差:zǎowǎnwēnchā"),
        correctAnswer = "春天气温,变化很大,早晚温差,常常,超过,十度",
        illustrationRes = 0,
        audioToSpeak = "春天气温变化很大早晚温差常常超过十度。"
    ),
    Exercise(
        id = "u49_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah matahari terbenam langit perlahan gelap dan lampu jalan mulai menyala.",
        targetHanzi = "太阳下山 以后天空 渐渐变暗 路灯也 陆续亮了 起来",
        targetPinyin = "Tàiyángxiàshān yǐhòutiānkōng jiànjiànbiànàn lùdēngyě lùxùliàngle qǐlái",
        wordChips = listOf("太阳下山:Tàiyángxiàshān", "路灯也:lùdēngyě", "渐渐变暗:jiànjiànbiànàn", "陆续亮了:lùxùliàngle", "以后天空:yǐhòutiānkōng", "起来:qǐlái"),
        correctAnswer = "太阳下山,以后天空,渐渐变暗,路灯也,陆续亮了,起来",
        audioToSpeak = "太阳下山以后天空渐渐变暗路灯也陆续亮了起来。"
    )
)
