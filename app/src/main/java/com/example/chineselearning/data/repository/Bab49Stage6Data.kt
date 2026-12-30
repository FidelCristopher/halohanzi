package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 49 - Stage 6: Amat Sangat, Cukup & Makin
 * Kosakata: 极 (jí), 挺 (tǐng), 更 (gèng)
 */

val bab49Stage6Part1Exercises = listOf(
    Exercise(
        id = "u49_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天的晚霞美极了",
        targetPinyin = "Jīntiān de wǎnxiá měijí le",
        targetTranslation = "Awan senja hari ini amat sangat indah.",
        dialogueSpeakerText = "这件外套穿起来挺暖和",
        dialogueSpeakerPinyin = "Zhèjiàn wàitàochuān qǐlái tǐng nuǎnhuo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("美极:měijí", "今天:Jīntiān", "的:de", "了:le", "晚霞:wǎnxiá"),
        correctAnswer = "今天,的,晚霞,美极,了",
        audioToSpeak = "今天的晚霞美极了。"
    ),
    Exercise(
        id = "u49_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件外套穿起来挺暖和",
        targetPinyin = "Zhèjiàn wàitàochuān qǐlái tǐng nuǎnhuo",
        targetTranslation = "Jaket ini dipakai terasa cukup hangat.",
        dialogueSpeakerText = "今天的晚霞美极了",
        dialogueSpeakerPinyin = "Jīntiān de wǎnxiá měijí le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("暖和:nuǎnhuo", "挺:tǐng", "这件:Zhèjiàn", "起来:qǐlái", "外套穿:wàitàochuān"),
        correctAnswer = "这件,外套穿,起来,挺,暖和",
        audioToSpeak = "这件外套穿起来挺暖和。"
    ),
    Exercise(
        id = "u49_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天的晚霞美极了",
        targetPinyin = "Jīntiān de wǎnxiá měijí le",
        targetTranslation = "Awan senja hari ini amat sangat indah.",
        sentenceWithBlank = "____ 的 晚霞 美极 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "了:le", "美极:měijí", "的:de"),
        correctAnswer = "今天,了",
        audioToSpeak = "今天的晚霞美极了。"
    ),
    Exercise(
        id = "u49_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件外套穿起来挺暖和",
        targetPinyin = "Zhèjiàn wàitàochuān qǐlái tǐng nuǎnhuo",
        targetTranslation = "Jaket ini dipakai terasa cukup hangat.",
        sentenceWithBlank = "____ 外套穿 起来 挺 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件:Zhèjiàn", "暖和:nuǎnhuo", "挺:tǐng", "起来:qǐlái"),
        correctAnswer = "这件,暖和",
        audioToSpeak = "这件外套穿起来挺暖和。"
    ),
    Exercise(
        id = "u49_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极",
        targetPinyin = "jí",
        targetTranslation = "amat sangat",
        correctAnswer = "amat sangat",
        audioToSpeak = "极",
        pictureOptions = listOf(
            PictureOption("u49_s6_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u49_s6_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u49_s6_p1_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u49_s6_p1_p1_1", "amat sangat", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u49_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挺",
        targetPinyin = "tǐng",
        targetTranslation = "cukup / lumayan",
        correctAnswer = "cukup / lumayan",
        audioToSpeak = "挺",
        pictureOptions = listOf(
            PictureOption("u49_s6_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u49_s6_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u49_s6_p1_p2_1", "cukup / lumayan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s6_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u49_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s6_p1_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u49_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u49_s6_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u49_s6_p1_q3_pc1_opt4", "angin", "", R.drawable.art_weather_rain, true)
        )
    ),
    Exercise(
        id = "u49_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s6_p1_q3_pc2_opt1", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s6_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u49_s6_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u49_s6_p1_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u49_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s6_p1_q3_1", "极", "jí", "amat sangat"),
            MatchPairItem("u49_s6_p1_q3_2", "挺", "tǐng", "cukup / lumayan"),
            MatchPairItem("u49_s6_p1_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s6_p1_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "amat sangat",
        sentenceWithBlank = "极 (________)",
        targetHanzi = "极",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "极"
    ),
    Exercise(
        id = "u49_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / lumayan",
        sentenceWithBlank = "挺 (________)",
        targetHanzi = "挺",
        targetPinyin = "tǐng",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "挺"
    ),
    Exercise(
        id = "u49_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 晚霞 美极 了",
        targetPinyin = "Jīntiān de wǎnxiá měijí le",
        targetTranslation = "Awan senja hari ini amat sangat indah.",
        options = listOf(
            "Awan senja hari ini amat sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Awan senja hari ini amat sangat indah.",
        audioToSpeak = "今天的晚霞美极了。"
    ),
    Exercise(
        id = "u49_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 外套穿 起来 挺 暖和",
        targetPinyin = "Zhèjiàn wàitàochuān qǐlái tǐng nuǎnhuo",
        targetTranslation = "Jaket ini dipakai terasa cukup hangat.",
        options = listOf(
            "Jaket ini dipakai terasa cukup hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jaket ini dipakai terasa cukup hangat.",
        audioToSpeak = "这件外套穿起来挺暖和。"
    ),
    Exercise(
        id = "u49_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 的 晚霞 美极 了",
        targetPinyin = "Jīntiān de wǎnxiá měijí le",
        targetTranslation = "Awan senja hari ini amat sangat indah.",
        sentenceWithBlank = "Awan senja hari ini ________ indah.",
        options = listOf("angin", "sejuk", "amat sangat", "bertiup kencang"),
        correctAnswer = "amat sangat",
        audioToSpeak = "今天的晚霞美极了。"
    ),
    Exercise(
        id = "u49_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Awan senja hari ini amat sangat indah.",
        targetHanzi = "今天 的 晚霞 美极 了",
        targetPinyin = "Jīntiān de wǎnxiá měijí le",
        wordChips = listOf("美极:měijí", "今天:Jīntiān", "的:de", "了:le", "晚霞:wǎnxiá"),
        correctAnswer = "今天,的,晚霞,美极,了",
        illustrationRes = 0,
        audioToSpeak = "今天的晚霞美极了。"
    ),
    Exercise(
        id = "u49_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jaket ini dipakai terasa cukup hangat.",
        targetHanzi = "这件 外套穿 起来 挺 暖和",
        targetPinyin = "Zhèjiàn wàitàochuān qǐlái tǐng nuǎnhuo",
        wordChips = listOf("暖和:nuǎnhuo", "挺:tǐng", "这件:Zhèjiàn", "起来:qǐlái", "外套穿:wàitàochuān"),
        correctAnswer = "这件,外套穿,起来,挺,暖和",
        audioToSpeak = "这件外套穿起来挺暖和。"
    )
)

val bab49Stage6Part2Exercises = listOf(
    Exercise(
        id = "u49_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挺",
        targetPinyin = "tǐng",
        targetTranslation = "cukup / lumayan",
        correctAnswer = "cukup / lumayan",
        audioToSpeak = "挺",
        pictureOptions = listOf(
            PictureOption("u49_s6_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u49_s6_p2_p1_1", "cukup / lumayan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u49_s6_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u49_s6_p2_p1_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u49_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更",
        targetPinyin = "gèng",
        targetTranslation = "makin / lebih",
        correctAnswer = "makin / lebih",
        audioToSpeak = "更",
        pictureOptions = listOf(
            PictureOption("u49_s6_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u49_s6_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u49_s6_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u49_s6_p2_p2_1", "makin / lebih", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u49_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s6_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u49_s6_p2_q3_pc1_opt1", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u49_s6_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u49_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s6_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u49_s6_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u49_s6_p2_q3_pc2_opt2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u49_s6_p2_q3_pc2_opt1", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u49_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s6_p2_q3_1", "挺", "tǐng", "cukup / lumayan"),
            MatchPairItem("u49_s6_p2_q3_2", "更", "gèng", "makin / lebih"),
            MatchPairItem("u49_s6_p2_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s6_p2_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / lumayan",
        sentenceWithBlank = "挺 (________)",
        targetHanzi = "挺",
        targetPinyin = "tǐng",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "挺"
    ),
    Exercise(
        id = "u49_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makin / lebih",
        sentenceWithBlank = "更 (________)",
        targetHanzi = "更",
        targetPinyin = "gèng",
        correctAnswer = "geng",
        keyboardKeys = listOf("g", "e", "n", "a", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "更"
    ),
    Exercise(
        id = "u49_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨后的空气 变得更 清新了 远处的 山峰清晰 极了",
        targetPinyin = "Yǔhòudekōngqì biàndegèng qīngxīnle yuǎnchùde shānfēngqīngxī jíle",
        targetTranslation = "Udara seusai hujan menjadi makin segar, puncak gunung di kejauhan sangat jelas.",
        options = listOf(
            "Udara seusai hujan menjadi makin segar, puncak gunung di kejauhan sangat jelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Udara seusai hujan menjadi makin segar, puncak gunung di kejauhan sangat jelas.",
        audioToSpeak = "雨后的空气变得更清新了远处的山峰清晰极了。"
    ),
    Exercise(
        id = "u49_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然今天 挺冷但 屋里开了 暖气待着 还是很 舒服的",
        targetPinyin = "Suīránjīntiān tǐnglěngdàn wūlǐkāile nuǎnqìdāizhe háishìhěn shūfude",
        targetTranslation = "Meskipun hari ini cukup dingin, di dalam rumah ada pemanas jadi tetap nyaman.",
        options = listOf(
            "Meskipun hari ini cukup dingin, di dalam rumah ada pemanas jadi tetap nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meskipun hari ini cukup dingin, di dalam rumah ada pemanas jadi tetap nyaman.",
        audioToSpeak = "虽然今天挺冷但屋里开了暖气待着还是很舒服的。"
    ),
    Exercise(
        id = "u49_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "雨后的空气 变得更 清新了 远处的 山峰清晰 极了",
        targetPinyin = "Yǔhòudekōngqì biàndegèng qīngxīnle yuǎnchùde shānfēngqīngxī jíle",
        targetTranslation = "Udara seusai hujan menjadi makin segar, puncak gunung di kejauhan sangat jelas.",
        sentenceWithBlank = "Arti dari 「挺」 adalah ________.",
        options = listOf("angin", "sejuk", "bertiup kencang", "cukup"),
        correctAnswer = "cukup",
        audioToSpeak = "雨后的空气变得更清新了远处的山峰清晰极了。"
    ),
    Exercise(
        id = "u49_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Udara seusai hujan menjadi makin segar, puncak gunung di kejauhan sangat jelas.",
        targetHanzi = "雨后的空气 变得更 清新了 远处的 山峰清晰 极了",
        targetPinyin = "Yǔhòudekōngqì biàndegèng qīngxīnle yuǎnchùde shānfēngqīngxī jíle",
        wordChips = listOf("山峰清晰:shānfēngqīngxī", "清新了:qīngxīnle", "极了:jíle", "雨后的空气:Yǔhòudekōngqì", "变得更:biàndegèng", "远处的:yuǎnchùde"),
        correctAnswer = "雨后的空气,变得更,清新了,远处的,山峰清晰,极了",
        illustrationRes = 0,
        audioToSpeak = "雨后的空气变得更清新了远处的山峰清晰极了。"
    ),
    Exercise(
        id = "u49_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meskipun hari ini cukup dingin, di dalam rumah ada pemanas jadi tetap nyaman.",
        targetHanzi = "虽然今天 挺冷但 屋里开了 暖气待着 还是很 舒服的",
        targetPinyin = "Suīránjīntiān tǐnglěngdàn wūlǐkāile nuǎnqìdāizhe háishìhěn shūfude",
        wordChips = listOf("舒服的:shūfude", "暖气待着:nuǎnqìdāizhe", "屋里开了:wūlǐkāile", "挺冷但:tǐnglěngdàn", "虽然今天:Suīránjīntiān", "还是很:háishìhěn"),
        correctAnswer = "虽然今天,挺冷但,屋里开了,暖气待着,还是很,舒服的",
        audioToSpeak = "虽然今天挺冷但屋里开了暖气待着还是很舒服的。"
    )
)
