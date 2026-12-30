package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 249 - Stage 7: Menggantung & Memasukkan
 * Kosakata: 吊 (diào), 塞 (sāi)
 */

val bab249Stage7Part1Exercises = listOf(
    Exercise(
        id = "u249_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "客厅天花板上吊着一盏漂亮的水晶灯",
        targetPinyin = "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng",
        targetTranslation = "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.",
        dialogueSpeakerText = "行李箱已经塞满了再也装不下了",
        dialogueSpeakerPinyin = "Xínglixiāng yǐjīng sāi mǎnle zàiyě zhuāngbú xià le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("漂亮的:piàoliangde", "天花板:tiānhuābǎn", "客厅:Kètīng", "吊:diào", "水晶灯:shuǐjīngdēng", "上:shàng", "一盏:yìzhǎn", "着:zhe"),
        correctAnswer = "客厅,天花板,上,吊,着,一盏,漂亮的,水晶灯",
        audioToSpeak = "客厅天花板上吊着一盏漂亮的水晶灯。"
    ),
    Exercise(
        id = "u249_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "行李箱已经塞满了再也装不下了",
        targetPinyin = "Xínglixiāng yǐjīng sāi mǎnle zàiyě zhuāngbú xià le",
        targetTranslation = "Koper sudah terisi penuh sesak, tidak muat lagi.",
        dialogueSpeakerText = "客厅天花板上吊着一盏漂亮的水晶灯",
        dialogueSpeakerPinyin = "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("再也:zàiyě", "已经:yǐjīng", "装不:zhuāngbú", "了:le", "行李箱:Xínglixiāng", "满了:mǎnle", "塞:sāi", "下:xià"),
        correctAnswer = "行李箱,已经,塞,满了,再也,装不,下,了",
        audioToSpeak = "行李箱已经塞满了再也装不下了。"
    ),
    Exercise(
        id = "u249_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "客厅天花板上吊着一盏漂亮的水晶灯",
        targetPinyin = "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng",
        targetTranslation = "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.",
        sentenceWithBlank = "____ 天花板 上 吊 着 一盏 漂亮的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("客厅:Kètīng", "水晶灯:shuǐjīngdēng", "漂亮的:piàoliangde", "天花板:tiānhuābǎn"),
        correctAnswer = "客厅,水晶灯",
        audioToSpeak = "客厅天花板上吊着一盏漂亮的水晶灯。"
    ),
    Exercise(
        id = "u249_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "行李箱已经塞满了再也装不下了",
        targetPinyin = "Xínglixiāng yǐjīng sāi mǎnle zàiyě zhuāngbú xià le",
        targetTranslation = "Koper sudah terisi penuh sesak, tidak muat lagi.",
        sentenceWithBlank = "____ 已经 塞 满了 再也 装不 下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("行李箱:Xínglixiāng", "了:le", "再也:zàiyě", "已经:yǐjīng"),
        correctAnswer = "行李箱,了",
        audioToSpeak = "行李箱已经塞满了再也装不下了。"
    ),
    Exercise(
        id = "u249_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吊",
        targetPinyin = "diào",
        targetTranslation = "menggantung",
        correctAnswer = "menggantung",
        audioToSpeak = "吊",
        pictureOptions = listOf(
            PictureOption("u249_s7_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u249_s7_p1_p1_1", "menggantung", "", R.drawable.art_work_clipboard, true),
            PictureOption("u249_s7_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u249_s7_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u249_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塞",
        targetPinyin = "sāi",
        targetTranslation = "memasukkan / menyumpal",
        correctAnswer = "memasukkan / menyumpal",
        audioToSpeak = "塞",
        pictureOptions = listOf(
            PictureOption("u249_s7_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u249_s7_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u249_s7_p1_p2_1", "memasukkan / menyumpal", "", R.drawable.art_edu_study, true),
            PictureOption("u249_s7_p1_p2_2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u249_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s7_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u249_s7_p1_q3_pc1_opt1", "diplomasi", "", R.drawable.art_pos_out, true),
            PictureOption("u249_s7_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u249_s7_p1_q3_pc1_opt2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u249_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s7_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u249_s7_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u249_s7_p1_q3_pc2_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u249_s7_p1_q3_pc2_opt2", "dalam dan luar negeri", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u249_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s7_p1_q3_1", "吊", "diào", "menggantung"),
            MatchPairItem("u249_s7_p1_q3_2", "塞", "sāi", "memasukkan / menyumpal"),
            MatchPairItem("u249_s7_p1_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s7_p1_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggantung",
        sentenceWithBlank = "吊 (________)",
        targetHanzi = "吊",
        targetPinyin = "diào",
        correctAnswer = "diao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "吊"
    ),
    Exercise(
        id = "u249_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasukkan / menyumpal",
        sentenceWithBlank = "塞 (________)",
        targetHanzi = "塞",
        targetPinyin = "sāi",
        correctAnswer = "sai",
        keyboardKeys = listOf("s", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "塞"
    ),
    Exercise(
        id = "u249_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 天花板 上 吊 着 一盏 漂亮的 水晶灯",
        targetPinyin = "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng",
        targetTranslation = "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.",
        options = listOf(
            "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.",
        audioToSpeak = "客厅天花板上吊着一盏漂亮的水晶灯。"
    ),
    Exercise(
        id = "u249_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "行李箱 已经 塞 满了 再也 装不 下 了",
        targetPinyin = "Xínglixiāng yǐjīng sāi mǎnle zàiyě zhuāngbú xià le",
        targetTranslation = "Koper sudah terisi penuh sesak, tidak muat lagi.",
        options = listOf(
            "Koper sudah terisi penuh sesak, tidak muat lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Koper sudah terisi penuh sesak, tidak muat lagi.",
        audioToSpeak = "行李箱已经塞满了再也装不下了。"
    ),
    Exercise(
        id = "u249_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "客厅 天花板 上 吊 着 一盏 漂亮的 水晶灯",
        targetPinyin = "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng",
        targetTranslation = "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.",
        sentenceWithBlank = "Arti dari 「吊」 adalah ________.",
        options = listOf("diplomasi", "menggantung", "interaksi sosial", "dalam dan luar negeri"),
        correctAnswer = "menggantung",
        audioToSpeak = "客厅天花板上吊着一盏漂亮的水晶灯。"
    ),
    Exercise(
        id = "u249_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.",
        targetHanzi = "客厅 天花板 上 吊 着 一盏 漂亮的 水晶灯",
        targetPinyin = "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng",
        wordChips = listOf("漂亮的:piàoliangde", "天花板:tiānhuābǎn", "客厅:Kètīng", "吊:diào", "水晶灯:shuǐjīngdēng", "上:shàng", "一盏:yìzhǎn", "着:zhe"),
        correctAnswer = "客厅,天花板,上,吊,着,一盏,漂亮的,水晶灯",
        illustrationRes = 0,
        audioToSpeak = "客厅天花板上吊着一盏漂亮的水晶灯。"
    ),
    Exercise(
        id = "u249_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Koper sudah terisi penuh sesak, tidak muat lagi.",
        targetHanzi = "行李箱 已经 塞 满了 再也 装不 下 了",
        targetPinyin = "Xínglixiāng yǐjīng sāi mǎnle zàiyě zhuāngbú xià le",
        wordChips = listOf("再也:zàiyě", "已经:yǐjīng", "装不:zhuāngbú", "了:le", "行李箱:Xínglixiāng", "满了:mǎnle", "塞:sāi", "下:xià"),
        correctAnswer = "行李箱,已经,塞,满了,再也,装不,下,了",
        audioToSpeak = "行李箱已经塞满了再也装不下了。"
    )
)

val bab249Stage7Part2Exercises = listOf(
    Exercise(
        id = "u249_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吊",
        targetPinyin = "diào",
        targetTranslation = "menggantung",
        correctAnswer = "menggantung",
        audioToSpeak = "吊",
        pictureOptions = listOf(
            PictureOption("u249_s7_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u249_s7_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u249_s7_p2_p1_1", "menggantung", "", R.drawable.art_tour_travel, true),
            PictureOption("u249_s7_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u249_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塞",
        targetPinyin = "sāi",
        targetTranslation = "memasukkan / menyumpal",
        correctAnswer = "memasukkan / menyumpal",
        audioToSpeak = "塞",
        pictureOptions = listOf(
            PictureOption("u249_s7_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u249_s7_p2_p2_1", "memasukkan / menyumpal", "", R.drawable.art_two_friends, true),
            PictureOption("u249_s7_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u249_s7_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u249_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s7_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u249_s7_p2_q3_pc1_opt4", "diplomasi", "", R.drawable.art_pos_out, true),
            PictureOption("u249_s7_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u249_s7_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u249_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s7_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u249_s7_p2_q3_pc2_opt3", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s7_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u249_s7_p2_q3_pc2_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u249_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s7_p2_q3_1", "吊", "diào", "menggantung"),
            MatchPairItem("u249_s7_p2_q3_2", "塞", "sāi", "memasukkan / menyumpal"),
            MatchPairItem("u249_s7_p2_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s7_p2_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggantung",
        sentenceWithBlank = "吊 (________)",
        targetHanzi = "吊",
        targetPinyin = "diào",
        correctAnswer = "diao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "吊"
    ),
    Exercise(
        id = "u249_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasukkan / menyumpal",
        sentenceWithBlank = "塞 (________)",
        targetHanzi = "塞",
        targetPinyin = "sāi",
        correctAnswer = "sai",
        keyboardKeys = listOf("s", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "塞"
    ),
    Exercise(
        id = "u249_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 时 奶奶 往我 包里 塞了 好多 零食",
        targetPinyin = "Chūmén shí nǎinai wǎngwǒ bāolǐ sāile hǎoduō língshí",
        targetTranslation = "Saat hendak pergi, Nenek memasukkan banyak camilan ke tas saya.",
        options = listOf(
            "Saat hendak pergi, Nenek memasukkan banyak camilan ke tas saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat hendak pergi, Nenek memasukkan banyak camilan ke tas saya.",
        audioToSpeak = "出门时奶奶往我包里塞了好多零食。"
    ),
    Exercise(
        id = "u249_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阳台 上 吊 着 几盆 绿油油 的 吊兰",
        targetPinyin = "Yángtái shàng diào zhe jǐpén lǜyóuyóu de diàolán",
        targetTranslation = "Di balkon tergantung beberapa pot tanaman hijau segar.",
        options = listOf(
            "Di balkon tergantung beberapa pot tanaman hijau segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di balkon tergantung beberapa pot tanaman hijau segar.",
        audioToSpeak = "阳台上吊着几盆绿油油的吊兰。"
    ),
    Exercise(
        id = "u249_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 时 奶奶 往我 包里 塞了 好多 零食",
        targetPinyin = "Chūmén shí nǎinai wǎngwǒ bāolǐ sāile hǎoduō língshí",
        targetTranslation = "Saat hendak pergi, Nenek memasukkan banyak camilan ke tas saya.",
        sentenceWithBlank = "Arti dari 「吊」 adalah ________.",
        options = listOf("dalam dan luar negeri", "diplomasi", "menggantung", "interaksi sosial"),
        correctAnswer = "menggantung",
        audioToSpeak = "出门时奶奶往我包里塞了好多零食。"
    ),
    Exercise(
        id = "u249_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat hendak pergi, Nenek memasukkan banyak camilan ke tas saya.",
        targetHanzi = "出门 时 奶奶 往我 包里 塞了 好多 零食",
        targetPinyin = "Chūmén shí nǎinai wǎngwǒ bāolǐ sāile hǎoduō língshí",
        wordChips = listOf("塞了:sāile", "往我:wǎngwǒ", "出门:Chūmén", "包里:bāolǐ", "好多:hǎoduō", "奶奶:nǎinai", "时:shí", "零食:língshí"),
        correctAnswer = "出门,时,奶奶,往我,包里,塞了,好多,零食",
        illustrationRes = 0,
        audioToSpeak = "出门时奶奶往我包里塞了好多零食。"
    ),
    Exercise(
        id = "u249_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di balkon tergantung beberapa pot tanaman hijau segar.",
        targetHanzi = "阳台 上 吊 着 几盆 绿油油 的 吊兰",
        targetPinyin = "Yángtái shàng diào zhe jǐpén lǜyóuyóu de diàolán",
        wordChips = listOf("吊兰:diàolán", "绿油油:lǜyóuyóu", "阳台:Yángtái", "吊:diào", "的:de", "上:shàng", "几盆:jǐpén", "着:zhe"),
        correctAnswer = "阳台,上,吊,着,几盆,绿油油,的,吊兰",
        audioToSpeak = "阳台上吊着几盆绿油油的吊兰。"
    )
)
