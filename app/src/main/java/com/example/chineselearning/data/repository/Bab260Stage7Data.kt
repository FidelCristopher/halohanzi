package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 7: Rasa Lapar & Beristirahat
 * Kosakata: 饥饿 (jī'è), 歇 (xiē)
 */

val bab260Stage7Part1Exercises = listOf(
    Exercise(
        id = "u260_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爬了半天山大家又累又感到饥饿",
        targetPinyin = "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è",
        targetTranslation = "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.",
        dialogueSpeakerText = "走了这么远我们找把长椅歇一会儿吧",
        dialogueSpeakerPinyin = "Zǒule zhèmeyuǎn wǒmen zhǎobǎ chángyǐ xiē yíhuìr ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("半天:bàntiān", "爬了:Pále", "山:shān", "又:yòu", "饥饿:jī'è", "又累:yòulèi", "大家:dàjiā", "感到:gǎndào"),
        correctAnswer = "爬了,半天,山,大家,又累,又,感到,饥饿",
        audioToSpeak = "爬了半天山大家又累又感到饥饿。"
    ),
    Exercise(
        id = "u260_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "走了这么远我们找把长椅歇一会儿吧",
        targetPinyin = "Zǒule zhèmeyuǎn wǒmen zhǎobǎ chángyǐ xiē yíhuìr ba",
        targetTranslation = "Sudah jalan sejauh ini, ayo cari bangku panjang istirahat sebentar.",
        dialogueSpeakerText = "爬了半天山大家又累又感到饥饿",
        dialogueSpeakerPinyin = "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è",
        dialogueBlankIsFirst = false,
        wordChips = listOf("长椅:chángyǐ", "我们:wǒmen", "吧:ba", "一会儿:yíhuìr", "找把:zhǎobǎ", "走了:Zǒule", "歇:xiē", "这么远:zhèmeyuǎn"),
        correctAnswer = "走了,这么远,我们,找把,长椅,歇,一会儿,吧",
        audioToSpeak = "走了这么远我们找把长椅歇一会儿吧。"
    ),
    Exercise(
        id = "u260_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爬了半天山大家又累又感到饥饿",
        targetPinyin = "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è",
        targetTranslation = "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.",
        sentenceWithBlank = "____ 半天 山 大家 又累 又 感到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爬了:Pále", "饥饿:jī'è", "半天:bàntiān", "山:shān"),
        correctAnswer = "爬了,饥饿",
        audioToSpeak = "爬了半天山大家又累又感到饥饿。"
    ),
    Exercise(
        id = "u260_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "走了这么远我们找把长椅歇一会儿吧",
        targetPinyin = "Zǒule zhèmeyuǎn wǒmen zhǎobǎ chángyǐ xiē yíhuìr ba",
        targetTranslation = "Sudah jalan sejauh ini, ayo cari bangku panjang istirahat sebentar.",
        sentenceWithBlank = "____ 这么远 我们 找把 长椅 歇 一会儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("走了:Zǒule", "吧:ba", "长椅:chángyǐ", "我们:wǒmen"),
        correctAnswer = "走了,吧",
        audioToSpeak = "走了这么远我们找把长椅歇一会儿吧。"
    ),
    Exercise(
        id = "u260_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饥饿",
        targetPinyin = "jī'è",
        targetTranslation = "rasa lapar",
        correctAnswer = "rasa lapar",
        audioToSpeak = "饥饿",
        pictureOptions = listOf(
            PictureOption("u260_s7_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u260_s7_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u260_s7_p1_p1_1", "rasa lapar", "", R.drawable.art_action_eat, true),
            PictureOption("u260_s7_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u260_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歇",
        targetPinyin = "xiē",
        targetTranslation = "beristirahat sejenak",
        correctAnswer = "beristirahat sejenak",
        audioToSpeak = "歇",
        pictureOptions = listOf(
            PictureOption("u260_s7_p1_p2_1", "beristirahat sejenak", "", R.drawable.art_action_eat, true),
            PictureOption("u260_s7_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u260_s7_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u260_s7_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u260_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s7_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u260_s7_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u260_s7_p1_q3_pc1_opt2", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s7_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u260_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s7_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u260_s7_p1_q3_pc2_opt2", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s7_p1_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u260_s7_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u260_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s7_p1_q3_1", "饥饿", "jī'è", "rasa lapar"),
            MatchPairItem("u260_s7_p1_q3_2", "歇", "xiē", "beristirahat sejenak"),
            MatchPairItem("u260_s7_p1_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s7_p1_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rasa lapar",
        sentenceWithBlank = "饥饿 (________)",
        targetHanzi = "饥饿",
        targetPinyin = "jī'è",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "饥饿"
    ),
    Exercise(
        id = "u260_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beristirahat sejenak",
        sentenceWithBlank = "歇 (________)",
        targetHanzi = "歇",
        targetPinyin = "xiē",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "歇"
    ),
    Exercise(
        id = "u260_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爬了 半天 山 大家 又累 又 感到 饥饿",
        targetPinyin = "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è",
        targetTranslation = "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.",
        options = listOf(
            "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.",
        audioToSpeak = "爬了半天山大家又累又感到饥饿。"
    ),
    Exercise(
        id = "u260_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走了 这么远 我们 找把 长椅 歇 一会儿 吧",
        targetPinyin = "Zǒule zhèmeyuǎn wǒmen zhǎobǎ chángyǐ xiē yíhuìr ba",
        targetTranslation = "Sudah jalan sejauh ini, ayo cari bangku panjang istirahat sebentar.",
        options = listOf(
            "Sudah jalan sejauh ini, ayo cari bangku panjang istirahat sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah jalan sejauh ini, ayo cari bangku panjang istirahat sebentar.",
        audioToSpeak = "走了这么远我们找把长椅歇一会儿吧。"
    ),
    Exercise(
        id = "u260_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爬了 半天 山 大家 又累 又 感到 饥饿",
        targetPinyin = "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è",
        targetTranslation = "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.",
        sentenceWithBlank = "Mendaki gunung setengah hari, semua orang lelah dan me________.",
        options = listOf("benda cagar budaya", "situs bersejarah", "peradaban", "rasa lapar"),
        correctAnswer = "rasa lapar",
        audioToSpeak = "爬了半天山大家又累又感到饥饿。"
    ),
    Exercise(
        id = "u260_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.",
        targetHanzi = "爬了 半天 山 大家 又累 又 感到 饥饿",
        targetPinyin = "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è",
        wordChips = listOf("半天:bàntiān", "爬了:Pále", "山:shān", "又:yòu", "饥饿:jī'è", "又累:yòulèi", "大家:dàjiā", "感到:gǎndào"),
        correctAnswer = "爬了,半天,山,大家,又累,又,感到,饥饿",
        illustrationRes = 0,
        audioToSpeak = "爬了半天山大家又累又感到饥饿。"
    ),
    Exercise(
        id = "u260_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sudah jalan sejauh ini, ayo cari bangku panjang istirahat sebentar.",
        targetHanzi = "走了 这么远 我们 找把 长椅 歇 一会儿 吧",
        targetPinyin = "Zǒule zhèmeyuǎn wǒmen zhǎobǎ chángyǐ xiē yíhuìr ba",
        wordChips = listOf("长椅:chángyǐ", "我们:wǒmen", "吧:ba", "一会儿:yíhuìr", "找把:zhǎobǎ", "走了:Zǒule", "歇:xiē", "这么远:zhèmeyuǎn"),
        correctAnswer = "走了,这么远,我们,找把,长椅,歇,一会儿,吧",
        audioToSpeak = "走了这么远我们找把长椅歇一会儿吧。"
    )
)

val bab260Stage7Part2Exercises = listOf(
    Exercise(
        id = "u260_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饥饿",
        targetPinyin = "jī'è",
        targetTranslation = "rasa lapar",
        correctAnswer = "rasa lapar",
        audioToSpeak = "饥饿",
        pictureOptions = listOf(
            PictureOption("u260_s7_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u260_s7_p2_p1_1", "rasa lapar", "", R.drawable.art_action_eat, true),
            PictureOption("u260_s7_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u260_s7_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u260_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歇",
        targetPinyin = "xiē",
        targetTranslation = "beristirahat sejenak",
        correctAnswer = "beristirahat sejenak",
        audioToSpeak = "歇",
        pictureOptions = listOf(
            PictureOption("u260_s7_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u260_s7_p2_p2_1", "beristirahat sejenak", "", R.drawable.art_action_eat, true),
            PictureOption("u260_s7_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u260_s7_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u260_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s7_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u260_s7_p2_q3_pc1_opt4", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s7_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u260_s7_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u260_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s7_p2_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u260_s7_p2_q3_pc2_opt3", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s7_p2_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u260_s7_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u260_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s7_p2_q3_1", "饥饿", "jī'è", "rasa lapar"),
            MatchPairItem("u260_s7_p2_q3_2", "歇", "xiē", "beristirahat sejenak"),
            MatchPairItem("u260_s7_p2_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s7_p2_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rasa lapar",
        sentenceWithBlank = "饥饿 (________)",
        targetHanzi = "饥饿",
        targetPinyin = "jī'è",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "饥饿"
    ),
    Exercise(
        id = "u260_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beristirahat sejenak",
        sentenceWithBlank = "歇 (________)",
        targetHanzi = "歇",
        targetPinyin = "xiē",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "歇"
    ),
    Exercise(
        id = "u260_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 等到 极度 饥饿 时才 想起 吃 午饭",
        targetPinyin = "Bié děngdào jídù jī'è shícái xiǎngqǐ chī wǔfàn",
        targetTranslation = "Jangan menunggu sangat lapar baru ingat makan siang.",
        options = listOf(
            "Jangan menunggu sangat lapar baru ingat makan siang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan menunggu sangat lapar baru ingat makan siang.",
        audioToSpeak = "别等到极度饥饿时才想起吃午饭。"
    ),
    Exercise(
        id = "u260_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "累了 就 停下来 歇 一歇 喝口 温水",
        targetPinyin = "Lèile jiù tíngxiàlái xiē yìxiē hēkǒu wēnshuǐ",
        targetTranslation = "Kalau lelah berhenti istirahat sejenak dan minum air hangat.",
        options = listOf(
            "Kalau lelah berhenti istirahat sejenak dan minum air hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau lelah berhenti istirahat sejenak dan minum air hangat.",
        audioToSpeak = "累了就停下来歇一歇喝口温水。"
    ),
    Exercise(
        id = "u260_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "别 等到 极度 饥饿 时才 想起 吃 午饭",
        targetPinyin = "Bié děngdào jídù jī'è shícái xiǎngqǐ chī wǔfàn",
        targetTranslation = "Jangan menunggu sangat lapar baru ingat makan siang.",
        sentenceWithBlank = "Arti dari 「饥饿」 adalah ________.",
        options = listOf("rasa lapar", "peradaban", "situs bersejarah", "benda cagar budaya"),
        correctAnswer = "rasa lapar",
        audioToSpeak = "别等到极度饥饿时才想起吃午饭。"
    ),
    Exercise(
        id = "u260_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan menunggu sangat lapar baru ingat makan siang.",
        targetHanzi = "别 等到 极度 饥饿 时才 想起 吃 午饭",
        targetPinyin = "Bié děngdào jídù jī'è shícái xiǎngqǐ chī wǔfàn",
        wordChips = listOf("极度:jídù", "想起:xiǎngqǐ", "吃:chī", "饥饿:jī'è", "时才:shícái", "等到:děngdào", "别:Bié", "午饭:wǔfàn"),
        correctAnswer = "别,等到,极度,饥饿,时才,想起,吃,午饭",
        illustrationRes = 0,
        audioToSpeak = "别等到极度饥饿时才想起吃午饭。"
    ),
    Exercise(
        id = "u260_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalau lelah berhenti istirahat sejenak dan minum air hangat.",
        targetHanzi = "累了 就 停下来 歇 一歇 喝口 温水",
        targetPinyin = "Lèile jiù tíngxiàlái xiē yìxiē hēkǒu wēnshuǐ",
        wordChips = listOf("温水:wēnshuǐ", "喝口:hēkǒu", "歇:xiē", "一歇:yìxiē", "停下来:tíngxiàlái", "就:jiù", "累了:Lèile"),
        correctAnswer = "累了,就,停下来,歇,一歇,喝口,温水",
        audioToSpeak = "累了就停下来歇一歇喝口温水。"
    )
)
