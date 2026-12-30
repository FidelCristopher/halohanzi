package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 35 - Stage 1: Rumah, Ruangan & Kamar Mandi
 * Kosakata: 房子 (fángzi), 屋子 (wūzi), 卫生间 (wèishēngjiān)
 */

val bab35Stage1Part1Exercises = listOf(
    Exercise(
        id = "u35_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这套房子采光很好",
        targetPinyin = "Zhè tào fángzi cǎiguāng hěnhǎo",
        targetTranslation = "Rumah ini pencahayaannya sangat baik.",
        dialogueSpeakerText = "卫生间在走廊尽头",
        dialogueSpeakerPinyin = "Wèishēngjiān zài zǒuláng jìntóu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很好:hěnhǎo", "套:tào", "房子:fángzi", "这:Zhè", "采光:cǎiguāng"),
        correctAnswer = "这,套,房子,采光,很好",
        audioToSpeak = "这套房子采光很好。"
    ),
    Exercise(
        id = "u35_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "卫生间在走廊尽头",
        targetPinyin = "Wèishēngjiān zài zǒuláng jìntóu",
        targetTranslation = "Kamar mandi ada di ujung koridor.",
        dialogueSpeakerText = "这套房子采光很好",
        dialogueSpeakerPinyin = "Zhè tào fángzi cǎiguāng hěnhǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走廊:zǒuláng", "在:zài", "卫生间:Wèishēngjiān", "尽头:jìntóu"),
        correctAnswer = "卫生间,在,走廊,尽头",
        audioToSpeak = "卫生间在走廊尽头。"
    ),
    Exercise(
        id = "u35_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这套房子采光很好",
        targetPinyin = "Zhè tào fángzi cǎiguāng hěnhǎo",
        targetTranslation = "Rumah ini pencahayaannya sangat baik.",
        sentenceWithBlank = "____ 套 房子 采光 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "很好:hěnhǎo", "套:tào", "房子:fángzi"),
        correctAnswer = "这,很好",
        audioToSpeak = "这套房子采光很好。"
    ),
    Exercise(
        id = "u35_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "卫生间在走廊尽头",
        targetPinyin = "Wèishēngjiān zài zǒuláng jìntóu",
        targetTranslation = "Kamar mandi ada di ujung koridor.",
        sentenceWithBlank = "____ 在 走廊 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("卫生间:Wèishēngjiān", "尽头:jìntóu", "走廊:zǒuláng", "在:zài"),
        correctAnswer = "卫生间,尽头",
        audioToSpeak = "卫生间在走廊尽头。"
    ),
    Exercise(
        id = "u35_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s1_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u35_s1_p1_p1_1", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s1_p1_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u35_s1_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u35_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s1_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u35_s1_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u35_s1_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u35_s1_p1_p2_1", "ruangan / kamar", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u35_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卫生间",
        targetPinyin = "wèishēngjiān",
        targetTranslation = "kamar mandi / toilet",
        correctAnswer = "kamar mandi / toilet",
        audioToSpeak = "卫生间",
        pictureOptions = listOf(
            PictureOption("u35_s1_p1_q3_pc1_opt2", "kamar mandi / toilet", "", R.drawable.art_clean_bath, true),
            PictureOption("u35_s1_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u35_s1_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u35_s1_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u35_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "室",
        targetPinyin = "shì",
        targetTranslation = "ruang (kantor/kelas/tidur)",
        correctAnswer = "ruang (kantor/kelas/tidur)",
        audioToSpeak = "室",
        pictureOptions = listOf(
            PictureOption("u35_s1_p1_q3_pc2_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u35_s1_p1_q3_pc2_opt3", "ruang (kantor/kelas/tidur)", "", R.drawable.art_action_sleep, true),
            PictureOption("u35_s1_p1_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u35_s1_p1_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u35_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p1_q3_1", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s1_p1_q3_2", "屋子", "wūzi", "ruangan / kamar"),
            MatchPairItem("u35_s1_p1_q3_3", "卫生间", "wèishēngjiān", "kamar mandi / toilet"),
            MatchPairItem("u35_s1_p1_q3_4", "室", "shì", "ruang (kantor/kelas/tidur)")
        )
    ),
    Exercise(
        id = "u35_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah / bangunan",
        sentenceWithBlank = "房子 (________)",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        correctAnswer = "fangzi",
        keyboardKeys = listOf("f", "a", "n", "g", "z", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "房子"
    ),
    Exercise(
        id = "u35_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruangan / kamar",
        sentenceWithBlank = "屋子 (________)",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        correctAnswer = "wuzi",
        keyboardKeys = listOf("w", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "屋子"
    ),
    Exercise(
        id = "u35_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 房子 采光 很好",
        targetPinyin = "Zhè tào fángzi cǎiguāng hěnhǎo",
        targetTranslation = "Rumah ini pencahayaannya sangat baik.",
        options = listOf(
            "Rumah ini pencahayaannya sangat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah ini pencahayaannya sangat baik.",
        audioToSpeak = "这套房子采光很好。"
    ),
    Exercise(
        id = "u35_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "卫生间 在 走廊 尽头",
        targetPinyin = "Wèishēngjiān zài zǒuláng jìntóu",
        targetTranslation = "Kamar mandi ada di ujung koridor.",
        options = listOf(
            "Kamar mandi ada di ujung koridor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamar mandi ada di ujung koridor.",
        audioToSpeak = "卫生间在走廊尽头。"
    ),
    Exercise(
        id = "u35_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 套 房子 采光 很好",
        targetPinyin = "Zhè tào fángzi cǎiguāng hěnhǎo",
        targetTranslation = "Rumah ini pencahayaannya sangat baik.",
        sentenceWithBlank = "________ ini pencahayaannya sangat baik.",
        options = listOf("kamar mandi", "ruang (kantor", "rumah", "ruangan"),
        correctAnswer = "rumah",
        audioToSpeak = "这套房子采光很好。"
    ),
    Exercise(
        id = "u35_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah ini pencahayaannya sangat baik.",
        targetHanzi = "这 套 房子 采光 很好",
        targetPinyin = "Zhè tào fángzi cǎiguāng hěnhǎo",
        wordChips = listOf("很好:hěnhǎo", "套:tào", "房子:fángzi", "这:Zhè", "采光:cǎiguāng"),
        correctAnswer = "这,套,房子,采光,很好",
        illustrationRes = 0,
        audioToSpeak = "这套房子采光很好。"
    ),
    Exercise(
        id = "u35_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kamar mandi ada di ujung koridor.",
        targetHanzi = "卫生间 在 走廊 尽头",
        targetPinyin = "Wèishēngjiān zài zǒuláng jìntóu",
        wordChips = listOf("走廊:zǒuláng", "在:zài", "卫生间:Wèishēngjiān", "尽头:jìntóu"),
        correctAnswer = "卫生间,在,走廊,尽头",
        audioToSpeak = "卫生间在走廊尽头。"
    )
)

val bab35Stage1Part2Exercises = listOf(
    Exercise(
        id = "u35_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s1_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u35_s1_p2_p1_1", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s1_p2_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u35_s1_p2_p1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u35_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卫生间",
        targetPinyin = "wèishēngjiān",
        targetTranslation = "kamar mandi / toilet",
        correctAnswer = "kamar mandi / toilet",
        audioToSpeak = "卫生间",
        pictureOptions = listOf(
            PictureOption("u35_s1_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u35_s1_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u35_s1_p2_p2_1", "kamar mandi / toilet", "", R.drawable.art_clean_bath, true),
            PictureOption("u35_s1_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u35_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s1_p2_q3_pc1_opt3", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s1_p2_q3_pc1_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u35_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u35_s1_p2_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u35_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "室",
        targetPinyin = "shì",
        targetTranslation = "ruang (kantor/kelas/tidur)",
        correctAnswer = "ruang (kantor/kelas/tidur)",
        audioToSpeak = "室",
        pictureOptions = listOf(
            PictureOption("u35_s1_p2_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u35_s1_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u35_s1_p2_q3_pc2_opt4", "ruang (kantor/kelas/tidur)", "", R.drawable.art_action_sleep, true),
            PictureOption("u35_s1_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u35_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p2_q3_1", "屋子", "wūzi", "ruangan / kamar"),
            MatchPairItem("u35_s1_p2_q3_2", "卫生间", "wèishēngjiān", "kamar mandi / toilet"),
            MatchPairItem("u35_s1_p2_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s1_p2_q3_4", "室", "shì", "ruang (kantor/kelas/tidur)")
        )
    ),
    Exercise(
        id = "u35_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruangan / kamar",
        sentenceWithBlank = "屋子 (________)",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        correctAnswer = "wuzi",
        keyboardKeys = listOf("w", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "屋子"
    ),
    Exercise(
        id = "u35_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar mandi / toilet",
        sentenceWithBlank = "卫生间 (________)",
        targetHanzi = "卫生间",
        targetPinyin = "wèishēngjiān",
        correctAnswer = "weishengjian",
        keyboardKeys = listOf("w", "e", "i", "s", "h", "n", "g", "j", "a", "o", "u", "b"),
        audioToSpeak = "卫生间"
    ),
    Exercise(
        id = "u35_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "屋子里 整理得 井井有条 看着 非常 舒心",
        targetPinyin = "Wūzilǐ zhěnglǐde jǐngjǐngyǒutiáo kànzhe fēicháng shūxīn",
        targetTranslation = "Di dalam ruangan tertata sangat rapi, dilihatnya sangat nyaman.",
        options = listOf(
            "Di dalam ruangan tertata sangat rapi, dilihatnya sangat nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam ruangan tertata sangat rapi, dilihatnya sangat nyaman.",
        audioToSpeak = "屋子里整理得井井有条看着非常舒心。"
    ),
    Exercise(
        id = "u35_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们在 公园附近 租了 一套 温馨的 房子",
        targetPinyin = "Tāmenzài gōngyuánfùjìn zūle yítào wēnxīnde fángzi",
        targetTranslation = "Mereka menyewa sebuah rumah yang hangat di dekat taman.",
        options = listOf(
            "Mereka menyewa sebuah rumah yang hangat di dekat taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mereka menyewa sebuah rumah yang hangat di dekat taman.",
        audioToSpeak = "他们在公园附近租了一套温馨的房子。"
    ),
    Exercise(
        id = "u35_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "屋子里 整理得 井井有条 看着 非常 舒心",
        targetPinyin = "Wūzilǐ zhěnglǐde jǐngjǐngyǒutiáo kànzhe fēicháng shūxīn",
        targetTranslation = "Di dalam ruangan tertata sangat rapi, dilihatnya sangat nyaman.",
        sentenceWithBlank = "Di dalam ________ tertata sangat rapi, dilihatnya sangat nyaman.",
        options = listOf("ruangan", "kamar mandi", "rumah", "ruang (kantor"),
        correctAnswer = "ruangan",
        audioToSpeak = "屋子里整理得井井有条看着非常舒心。"
    ),
    Exercise(
        id = "u35_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam ruangan tertata sangat rapi, dilihatnya sangat nyaman.",
        targetHanzi = "屋子里 整理得 井井有条 看着 非常 舒心",
        targetPinyin = "Wūzilǐ zhěnglǐde jǐngjǐngyǒutiáo kànzhe fēicháng shūxīn",
        wordChips = listOf("看着:kànzhe", "舒心:shūxīn", "整理得:zhěnglǐde", "屋子里:Wūzilǐ", "井井有条:jǐngjǐngyǒutiáo", "非常:fēicháng"),
        correctAnswer = "屋子里,整理得,井井有条,看着,非常,舒心",
        illustrationRes = 0,
        audioToSpeak = "屋子里整理得井井有条看着非常舒心。"
    ),
    Exercise(
        id = "u35_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mereka menyewa sebuah rumah yang hangat di dekat taman.",
        targetHanzi = "他们在 公园附近 租了 一套 温馨的 房子",
        targetPinyin = "Tāmenzài gōngyuánfùjìn zūle yítào wēnxīnde fángzi",
        wordChips = listOf("租了:zūle", "他们在:Tāmenzài", "房子:fángzi", "公园附近:gōngyuánfùjìn", "一套:yítào", "温馨的:wēnxīnde"),
        correctAnswer = "他们在,公园附近,租了,一套,温馨的,房子",
        audioToSpeak = "他们在公园附近租了一套温馨的房子。"
    )
)
