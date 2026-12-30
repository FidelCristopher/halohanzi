package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 233 - Stage 6: Kata Bantu: Gedung, Kali & Putaran
 * Kosakata: 栋 (dòng), 番 (fān), 轮 (lún)
 */

val bab233Stage6Part1Exercises = listOf(
    Exercise(
        id = "u233_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "校园里新盖了一栋教学楼",
        targetPinyin = "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu",
        targetTranslation = "Di dalam kampus baru dibangun satu gedung perkuliahan.",
        dialogueSpeakerText = "经过一番努力他终于成功了",
        dialogueSpeakerPinyin = "Jīngguò yì fān nǔlì tā zhōngyú chénggōng le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("里:lǐ", "校园:Xiàoyuán", "了:le", "教学楼:jiàoxuélóu", "栋:dòng", "一:yí", "新:xīn", "盖:gài"),
        correctAnswer = "校园,里,新,盖,了,一,栋,教学楼",
        audioToSpeak = "校园里新盖了一栋教学楼。"
    ),
    Exercise(
        id = "u233_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经过一番努力他终于成功了",
        targetPinyin = "Jīngguò yì fān nǔlì tā zhōngyú chénggōng le",
        targetTranslation = "Setelah melalui satu babak usaha keras, dia akhirnya berhasil.",
        dialogueSpeakerText = "校园里新盖了一栋教学楼",
        dialogueSpeakerPinyin = "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("终于:zhōngyú", "他:tā", "经过:Jīngguò", "一:yì", "成功:chénggōng", "番:fān", "了:le", "努力:nǔlì"),
        correctAnswer = "经过,一,番,努力,他,终于,成功,了",
        audioToSpeak = "经过一番努力他终于成功了。"
    ),
    Exercise(
        id = "u233_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "校园里新盖了一栋教学楼",
        targetPinyin = "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu",
        targetTranslation = "Di dalam kampus baru dibangun satu gedung perkuliahan.",
        sentenceWithBlank = "____ 里 新 盖 了 一 栋 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("校园:Xiàoyuán", "教学楼:jiàoxuélóu", "里:lǐ", "了:le"),
        correctAnswer = "校园,教学楼",
        audioToSpeak = "校园里新盖了一栋教学楼。"
    ),
    Exercise(
        id = "u233_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经过一番努力他终于成功了",
        targetPinyin = "Jīngguò yì fān nǔlì tā zhōngyú chénggōng le",
        targetTranslation = "Setelah melalui satu babak usaha keras, dia akhirnya berhasil.",
        sentenceWithBlank = "____ 一 番 努力 他 终于 成功 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经过:Jīngguò", "了:le", "终于:zhōngyú", "他:tā"),
        correctAnswer = "经过,了",
        audioToSpeak = "经过一番努力他终于成功了。"
    ),
    Exercise(
        id = "u233_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "栋",
        targetPinyin = "dòng",
        targetTranslation = "gedung (satuan)",
        correctAnswer = "gedung (satuan)",
        audioToSpeak = "栋",
        pictureOptions = listOf(
            PictureOption("u233_s6_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u233_s6_p1_p1_1", "gedung (satuan)", "", R.drawable.art_city_construction, true),
            PictureOption("u233_s6_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u233_s6_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u233_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "番",
        targetPinyin = "fān",
        targetTranslation = "kali / babak",
        correctAnswer = "kali / babak",
        audioToSpeak = "番",
        pictureOptions = listOf(
            PictureOption("u233_s6_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u233_s6_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u233_s6_p1_p2_1", "kali / babak", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s6_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u233_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s6_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u233_s6_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u233_s6_p1_q3_pc1_opt2", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s6_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u233_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s6_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u233_s6_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u233_s6_p1_q3_pc2_opt2", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s6_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u233_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s6_p1_q3_1", "栋", "dòng", "gedung (satuan)"),
            MatchPairItem("u233_s6_p1_q3_2", "番", "fān", "kali / babak"),
            MatchPairItem("u233_s6_p1_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s6_p1_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung (satuan)",
        sentenceWithBlank = "栋 (________)",
        targetHanzi = "栋",
        targetPinyin = "dòng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "栋"
    ),
    Exercise(
        id = "u233_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali / babak",
        sentenceWithBlank = "番 (________)",
        targetHanzi = "番",
        targetPinyin = "fān",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "番"
    ),
    Exercise(
        id = "u233_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校园 里 新 盖 了 一 栋 教学楼",
        targetPinyin = "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu",
        targetTranslation = "Di dalam kampus baru dibangun satu gedung perkuliahan.",
        options = listOf(
            "Di dalam kampus baru dibangun satu gedung perkuliahan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam kampus baru dibangun satu gedung perkuliahan.",
        audioToSpeak = "校园里新盖了一栋教学楼。"
    ),
    Exercise(
        id = "u233_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 一 番 努力 他 终于 成功 了",
        targetPinyin = "Jīngguò yì fān nǔlì tā zhōngyú chénggōng le",
        targetTranslation = "Setelah melalui satu babak usaha keras, dia akhirnya berhasil.",
        options = listOf(
            "Setelah melalui satu babak usaha keras, dia akhirnya berhasil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah melalui satu babak usaha keras, dia akhirnya berhasil.",
        audioToSpeak = "经过一番努力他终于成功了。"
    ),
    Exercise(
        id = "u233_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "校园 里 新 盖 了 一 栋 教学楼",
        targetPinyin = "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu",
        targetTranslation = "Di dalam kampus baru dibangun satu gedung perkuliahan.",
        sentenceWithBlank = "Di dalam kampus baru dibangun satu ________ perkuliahan.",
        options = listOf("gedung (satuan)", "mengukur", "menguji", "akurat dan tepat"),
        correctAnswer = "gedung (satuan)",
        audioToSpeak = "校园里新盖了一栋教学楼。"
    ),
    Exercise(
        id = "u233_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kampus baru dibangun satu gedung perkuliahan.",
        targetHanzi = "校园 里 新 盖 了 一 栋 教学楼",
        targetPinyin = "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu",
        wordChips = listOf("里:lǐ", "校园:Xiàoyuán", "了:le", "教学楼:jiàoxuélóu", "栋:dòng", "一:yí", "新:xīn", "盖:gài"),
        correctAnswer = "校园,里,新,盖,了,一,栋,教学楼",
        illustrationRes = 0,
        audioToSpeak = "校园里新盖了一栋教学楼。"
    ),
    Exercise(
        id = "u233_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah melalui satu babak usaha keras, dia akhirnya berhasil.",
        targetHanzi = "经过 一 番 努力 他 终于 成功 了",
        targetPinyin = "Jīngguò yì fān nǔlì tā zhōngyú chénggōng le",
        wordChips = listOf("终于:zhōngyú", "他:tā", "经过:Jīngguò", "一:yì", "成功:chénggōng", "番:fān", "了:le", "努力:nǔlì"),
        correctAnswer = "经过,一,番,努力,他,终于,成功,了",
        audioToSpeak = "经过一番努力他终于成功了。"
    )
)

val bab233Stage6Part2Exercises = listOf(
    Exercise(
        id = "u233_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "番",
        targetPinyin = "fān",
        targetTranslation = "kali / babak",
        correctAnswer = "kali / babak",
        audioToSpeak = "番",
        pictureOptions = listOf(
            PictureOption("u233_s6_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u233_s6_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u233_s6_p2_p1_1", "kali / babak", "", R.drawable.art_two_friends, true),
            PictureOption("u233_s6_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u233_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮",
        targetPinyin = "lún",
        targetTranslation = "putaran / giliran",
        correctAnswer = "putaran / giliran",
        audioToSpeak = "轮",
        pictureOptions = listOf(
            PictureOption("u233_s6_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u233_s6_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u233_s6_p2_p2_1", "putaran / giliran", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u233_s6_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u233_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s6_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u233_s6_p2_q3_pc1_opt4", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s6_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u233_s6_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u233_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s6_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u233_s6_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u233_s6_p2_q3_pc2_opt1", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s6_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u233_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s6_p2_q3_1", "番", "fān", "kali / babak"),
            MatchPairItem("u233_s6_p2_q3_2", "轮", "lún", "putaran / giliran"),
            MatchPairItem("u233_s6_p2_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s6_p2_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali / babak",
        sentenceWithBlank = "番 (________)",
        targetHanzi = "番",
        targetPinyin = "fān",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "番"
    ),
    Exercise(
        id = "u233_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putaran / giliran",
        sentenceWithBlank = "轮 (________)",
        targetHanzi = "轮",
        targetPinyin = "lún",
        correctAnswer = "lun",
        keyboardKeys = listOf("l", "u", "n", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "轮"
    ),
    Exercise(
        id = "u233_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "比赛 已经 进行 到 最后 一 轮 了",
        targetPinyin = "Bǐsài yǐjīng jìnxíng dào zuìhòu yì lún le",
        targetTranslation = "Pertandingan sudah memasuki putaran terakhir.",
        options = listOf(
            "Pertandingan sudah memasuki putaran terakhir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertandingan sudah memasuki putaran terakhir.",
        audioToSpeak = "比赛已经进行到最后一轮了。"
    ),
    Exercise(
        id = "u233_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 栋 大楼 是 市中心 的 图书馆",
        targetPinyin = "Nà dòng dàlóu shì shìzhōngxīn de túshūguǎn",
        targetTranslation = "Gedung tinggi itu adalah perpustakaan pusat kota.",
        options = listOf(
            "Gedung tinggi itu adalah perpustakaan pusat kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gedung tinggi itu adalah perpustakaan pusat kota.",
        audioToSpeak = "那栋大楼是市中心的图书馆。"
    ),
    Exercise(
        id = "u233_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "比赛 已经 进行 到 最后 一 轮 了",
        targetPinyin = "Bǐsài yǐjīng jìnxíng dào zuìhòu yì lún le",
        targetTranslation = "Pertandingan sudah memasuki putaran terakhir.",
        sentenceWithBlank = "Arti dari 「番」 adalah ________.",
        options = listOf("kali", "akurat dan tepat", "mengukur", "menguji"),
        correctAnswer = "kali",
        audioToSpeak = "比赛已经进行到最后一轮了。"
    ),
    Exercise(
        id = "u233_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertandingan sudah memasuki putaran terakhir.",
        targetHanzi = "比赛 已经 进行 到 最后 一 轮 了",
        targetPinyin = "Bǐsài yǐjīng jìnxíng dào zuìhòu yì lún le",
        wordChips = listOf("轮:lún", "到:dào", "了:le", "最后:zuìhòu", "一:yì", "比赛:Bǐsài", "进行:jìnxíng", "已经:yǐjīng"),
        correctAnswer = "比赛,已经,进行,到,最后,一,轮,了",
        illustrationRes = 0,
        audioToSpeak = "比赛已经进行到最后一轮了。"
    ),
    Exercise(
        id = "u233_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Gedung tinggi itu adalah perpustakaan pusat kota.",
        targetHanzi = "那 栋 大楼 是 市中心 的 图书馆",
        targetPinyin = "Nà dòng dàlóu shì shìzhōngxīn de túshūguǎn",
        wordChips = listOf("是:shì", "那:Nà", "栋:dòng", "的:de", "图书馆:túshūguǎn", "市中心:shìzhōngxīn", "大楼:dàlóu"),
        correctAnswer = "那,栋,大楼,是,市中心,的,图书馆",
        audioToSpeak = "那栋大楼是市中心的图书馆。"
    )
)
