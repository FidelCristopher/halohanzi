package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 249 - Stage 7: Menggantung & Memasukkan
 * Kosakata: 吊 (diào), 塞 (sāi)
 */

val bab249Stage7Part1Exercises = listOf(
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
            PictureOption("u249_s7_p1_p1_1", "menggantung", "", R.drawable.art_work_clipboard, true),
            PictureOption("u249_s7_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u249_s7_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u249_s7_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false)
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
            PictureOption("u249_s7_p1_p2_1", "memasukkan / menyumpal", "", R.drawable.art_edu_study, true),
            PictureOption("u249_s7_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u249_s7_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u249_s7_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false)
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
        sentenceWithBlank = "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah. (arti 吊 = ________)",
        options = listOf("menggantung", "diplomasi", "dalam dan luar negeri", "interaksi sosial"),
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
        wordChips = listOf("客厅:Kètīng", "天花板:tiānhuābǎn", "上:shàng", "吊:diào", "着:zhe", "一盏:yìzhǎn", "漂亮的:piàoliangde", "水晶灯:shuǐjīngdēng"),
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
        wordChips = listOf("行李箱:Xínglixiāng", "已经:yǐjīng", "塞:sāi", "满了:mǎnle", "再也:zàiyě", "装不:zhuāngbú", "下:xià", "了:le"),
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
            PictureOption("u249_s7_p2_p1_1", "menggantung", "", R.drawable.art_tour_travel, true),
            PictureOption("u249_s7_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u249_s7_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u249_s7_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false)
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
            PictureOption("u249_s7_p2_p2_1", "memasukkan / menyumpal", "", R.drawable.art_two_friends, true),
            PictureOption("u249_s7_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u249_s7_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u249_s7_p2_p2_4", "hujan", "", R.drawable.art_weather_rain, false)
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
        sentenceWithBlank = "Saat hendak pergi, Nenek memasukkan banyak camilan ke tas saya. (arti 吊 = ________)",
        options = listOf("menggantung", "diplomasi", "dalam dan luar negeri", "interaksi sosial"),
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
        wordChips = listOf("出门:Chūmén", "时:shí", "奶奶:nǎinai", "往我:wǎngwǒ", "包里:bāolǐ", "塞了:sāile", "好多:hǎoduō", "零食:língshí"),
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
        wordChips = listOf("阳台:Yángtái", "上:shàng", "吊:diào", "着:zhe", "几盆:jǐpén", "绿油油:lǜyóuyóu", "的:de", "吊兰:diàolán"),
        correctAnswer = "阳台,上,吊,着,几盆,绿油油,的,吊兰",
        audioToSpeak = "阳台上吊着几盆绿油油的吊兰。"
    )
)
