package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 234 - Stage 7: Memotong & Satuan Pintu
 * Kosakata: 割 (gē), 扇 (shàn)
 */

val bab234Stage7Part1Exercises = listOf(
    Exercise(
        id = "u234_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "切菜时小心别割伤手指",
        targetPinyin = "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ",
        targetTranslation = "Saat memotong sayur, hati-hati jangan sampai jari teriris.",
        dialogueSpeakerText = "房间里有一扇朝南的大窗户",
        dialogueSpeakerPinyin = "Fángjiānlǐ yǒu yíshàn cháonán de dà chuānghu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时:shí", "切菜:Qiēcài", "割:gē", "伤:shāng", "别:bié", "小心:xiǎoxīn", "手指:shǒuzhǐ"),
        correctAnswer = "切菜,时,小心,别,割,伤,手指",
        audioToSpeak = "切菜时小心别割伤手指。"
    ),
    Exercise(
        id = "u234_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "房间里有一扇朝南的大窗户",
        targetPinyin = "Fángjiānlǐ yǒu yíshàn cháonán de dà chuānghu",
        targetTranslation = "Di dalam kamar ada sebuah jendela besar yang menghadap ke selatan.",
        dialogueSpeakerText = "切菜时小心别割伤手指",
        dialogueSpeakerPinyin = "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("房间里:Fángjiānlǐ", "朝南:cháonán", "一扇:yíshàn", "的:de", "窗户:chuānghu", "有:yǒu", "大:dà"),
        correctAnswer = "房间里,有,一扇,朝南,的,大,窗户",
        audioToSpeak = "房间里有一扇朝南的大窗户。"
    ),
    Exercise(
        id = "u234_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "切菜时小心别割伤手指",
        targetPinyin = "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ",
        targetTranslation = "Saat memotong sayur, hati-hati jangan sampai jari teriris.",
        sentenceWithBlank = "____ 时 小心 别 割 伤 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("切菜:Qiēcài", "手指:shǒuzhǐ", "时:shí", "割:gē"),
        correctAnswer = "切菜,手指",
        audioToSpeak = "切菜时小心别割伤手指。"
    ),
    Exercise(
        id = "u234_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "房间里有一扇朝南的大窗户",
        targetPinyin = "Fángjiānlǐ yǒu yíshàn cháonán de dà chuānghu",
        targetTranslation = "Di dalam kamar ada sebuah jendela besar yang menghadap ke selatan.",
        sentenceWithBlank = "____ 有 一扇 朝南 的 大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("房间里:Fángjiānlǐ", "窗户:chuānghu", "朝南:cháonán", "一扇:yíshàn"),
        correctAnswer = "房间里,窗户",
        audioToSpeak = "房间里有一扇朝南的大窗户。"
    ),
    Exercise(
        id = "u234_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "割",
        targetPinyin = "gē",
        targetTranslation = "memotong / menyabit",
        correctAnswer = "memotong / menyabit",
        audioToSpeak = "割",
        pictureOptions = listOf(
            PictureOption("u234_s7_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u234_s7_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u234_s7_p1_p1_1", "memotong / menyabit", "", R.drawable.art_work_clipboard, true),
            PictureOption("u234_s7_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u234_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扇",
        targetPinyin = "shàn",
        targetTranslation = "daun (pintu/jendela)",
        correctAnswer = "daun (pintu/jendela)",
        audioToSpeak = "扇",
        pictureOptions = listOf(
            PictureOption("u234_s7_p1_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u234_s7_p1_p2_1", "daun (pintu/jendela)", "", R.drawable.art_fam_table, true),
            PictureOption("u234_s7_p1_p2_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u234_s7_p1_p2_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u234_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s7_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u234_s7_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u234_s7_p1_q3_pc1_opt4", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s7_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u234_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s7_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u234_s7_p1_q3_pc2_opt3", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s7_p1_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u234_s7_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u234_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s7_p1_q3_1", "割", "gē", "memotong / menyabit"),
            MatchPairItem("u234_s7_p1_q3_2", "扇", "shàn", "daun (pintu/jendela)"),
            MatchPairItem("u234_s7_p1_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s7_p1_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotong / menyabit",
        sentenceWithBlank = "割 (________)",
        targetHanzi = "割",
        targetPinyin = "gē",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "割"
    ),
    Exercise(
        id = "u234_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daun (pintu/jendela)",
        sentenceWithBlank = "扇 (________)",
        targetHanzi = "扇",
        targetPinyin = "shàn",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "扇"
    ),
    Exercise(
        id = "u234_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "切菜 时 小心 别 割 伤 手指",
        targetPinyin = "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ",
        targetTranslation = "Saat memotong sayur, hati-hati jangan sampai jari teriris.",
        options = listOf(
            "Saat memotong sayur, hati-hati jangan sampai jari teriris.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat memotong sayur, hati-hati jangan sampai jari teriris.",
        audioToSpeak = "切菜时小心别割伤手指。"
    ),
    Exercise(
        id = "u234_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房间里 有 一扇 朝南 的 大 窗户",
        targetPinyin = "Fángjiānlǐ yǒu yíshàn cháonán de dà chuānghu",
        targetTranslation = "Di dalam kamar ada sebuah jendela besar yang menghadap ke selatan.",
        options = listOf(
            "Di dalam kamar ada sebuah jendela besar yang menghadap ke selatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam kamar ada sebuah jendela besar yang menghadap ke selatan.",
        audioToSpeak = "房间里有一扇朝南的大窗户。"
    ),
    Exercise(
        id = "u234_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "切菜 时 小心 别 割 伤 手指",
        targetPinyin = "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ",
        targetTranslation = "Saat memotong sayur, hati-hati jangan sampai jari teriris.",
        sentenceWithBlank = "Saat ________ sayur, hati-hati jangan sampai jari teriris.",
        options = listOf("komunikasi", "mengirimkan", "menyampaikan", "memotong"),
        correctAnswer = "memotong",
        audioToSpeak = "切菜时小心别割伤手指。"
    ),
    Exercise(
        id = "u234_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat memotong sayur, hati-hati jangan sampai jari teriris.",
        targetHanzi = "切菜 时 小心 别 割 伤 手指",
        targetPinyin = "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ",
        wordChips = listOf("时:shí", "切菜:Qiēcài", "割:gē", "伤:shāng", "别:bié", "小心:xiǎoxīn", "手指:shǒuzhǐ"),
        correctAnswer = "切菜,时,小心,别,割,伤,手指",
        illustrationRes = 0,
        audioToSpeak = "切菜时小心别割伤手指。"
    ),
    Exercise(
        id = "u234_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dalam kamar ada sebuah jendela besar yang menghadap ke selatan.",
        targetHanzi = "房间里 有 一扇 朝南 的 大 窗户",
        targetPinyin = "Fángjiānlǐ yǒu yíshàn cháonán de dà chuānghu",
        wordChips = listOf("房间里:Fángjiānlǐ", "朝南:cháonán", "一扇:yíshàn", "的:de", "窗户:chuānghu", "有:yǒu", "大:dà"),
        correctAnswer = "房间里,有,一扇,朝南,的,大,窗户",
        audioToSpeak = "房间里有一扇朝南的大窗户。"
    )
)

val bab234Stage7Part2Exercises = listOf(
    Exercise(
        id = "u234_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "割",
        targetPinyin = "gē",
        targetTranslation = "memotong / menyabit",
        correctAnswer = "memotong / menyabit",
        audioToSpeak = "割",
        pictureOptions = listOf(
            PictureOption("u234_s7_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u234_s7_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u234_s7_p2_p1_1", "memotong / menyabit", "", R.drawable.art_tour_travel, true),
            PictureOption("u234_s7_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u234_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扇",
        targetPinyin = "shàn",
        targetTranslation = "daun (pintu/jendela)",
        correctAnswer = "daun (pintu/jendela)",
        audioToSpeak = "扇",
        pictureOptions = listOf(
            PictureOption("u234_s7_p2_p2_1", "daun (pintu/jendela)", "", R.drawable.art_fam_table, true),
            PictureOption("u234_s7_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u234_s7_p2_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u234_s7_p2_p2_2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u234_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s7_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u234_s7_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u234_s7_p2_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u234_s7_p2_q3_pc1_opt4", "menyampaikan", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s7_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u234_s7_p2_q3_pc2_opt4", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s7_p2_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u234_s7_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u234_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s7_p2_q3_1", "割", "gē", "memotong / menyabit"),
            MatchPairItem("u234_s7_p2_q3_2", "扇", "shàn", "daun (pintu/jendela)"),
            MatchPairItem("u234_s7_p2_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s7_p2_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotong / menyabit",
        sentenceWithBlank = "割 (________)",
        targetHanzi = "割",
        targetPinyin = "gē",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "割"
    ),
    Exercise(
        id = "u234_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daun (pintu/jendela)",
        sentenceWithBlank = "扇 (________)",
        targetHanzi = "扇",
        targetPinyin = "shàn",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "扇"
    ),
    Exercise(
        id = "u234_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农民 伯伯 正在 田里 割 稻子",
        targetPinyin = "Nóngmín bóbo zhèngzài tiánlǐ gē dàozi",
        targetTranslation = "Paman petani sedang menyabit padi di sawah.",
        options = listOf(
            "Paman petani sedang menyabit padi di sawah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Paman petani sedang menyabit padi di sawah.",
        audioToSpeak = "农民伯伯正在田里割稻子。"
    ),
    Exercise(
        id = "u234_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮忙 关 上 那 扇 玻璃门",
        targetPinyin = "Qǐng bāngmáng guān shàng nà shàn bōlimén",
        targetTranslation = "Tolong bantu tutup pintu kaca itu.",
        options = listOf(
            "Tolong bantu tutup pintu kaca itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bantu tutup pintu kaca itu.",
        audioToSpeak = "请帮忙关上那扇玻璃门。"
    ),
    Exercise(
        id = "u234_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "农民 伯伯 正在 田里 割 稻子",
        targetPinyin = "Nóngmín bóbo zhèngzài tiánlǐ gē dàozi",
        targetTranslation = "Paman petani sedang menyabit padi di sawah.",
        sentenceWithBlank = "Arti dari 「割」 adalah ________.",
        options = listOf("menyampaikan", "mengirimkan", "komunikasi", "memotong"),
        correctAnswer = "memotong",
        audioToSpeak = "农民伯伯正在田里割稻子。"
    ),
    Exercise(
        id = "u234_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paman petani sedang menyabit padi di sawah.",
        targetHanzi = "农民 伯伯 正在 田里 割 稻子",
        targetPinyin = "Nóngmín bóbo zhèngzài tiánlǐ gē dàozi",
        wordChips = listOf("伯伯:bóbo", "正在:zhèngzài", "稻子:dàozi", "割:gē", "农民:Nóngmín", "田里:tiánlǐ"),
        correctAnswer = "农民,伯伯,正在,田里,割,稻子",
        illustrationRes = 0,
        audioToSpeak = "农民伯伯正在田里割稻子。"
    ),
    Exercise(
        id = "u234_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong bantu tutup pintu kaca itu.",
        targetHanzi = "请 帮忙 关 上 那 扇 玻璃门",
        targetPinyin = "Qǐng bāngmáng guān shàng nà shàn bōlimén",
        wordChips = listOf("玻璃门:bōlimén", "关:guān", "扇:shàn", "那:nà", "帮忙:bāngmáng", "上:shàng", "请:Qǐng"),
        correctAnswer = "请,帮忙,关,上,那,扇,玻璃门",
        audioToSpeak = "请帮忙关上那扇玻璃门。"
    )
)
