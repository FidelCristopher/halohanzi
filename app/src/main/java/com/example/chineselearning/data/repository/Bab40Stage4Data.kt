package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 40 - Stage 4: Catatan, Buku Catatan & Pensil
 * Kosakata: 笔记 (bǐjì), 笔记本 (bǐjìběn), 铅笔 (qiānbǐ)
 */

val bab40Stage4Part1Exercises = listOf(
    Exercise(
        id = "u40_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "上课要认真记笔记",
        targetPinyin = "Shàngkè yào rènzhēn jì bǐjì",
        targetTranslation = "Saat pelajaran harus tekun mencatat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上课:Shàngkè", "认真:rènzhēn", "要:yào", "记:jì", "笔记:bǐjì"),
        correctAnswer = "上课,要,认真,记,笔记",
        audioToSpeak = "上课要认真记笔记。"
    ),
    Exercise(
        id = "u40_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了新笔记本",
        targetPinyin = "Wǒ mǎi le xīn bǐjìběn",
        targetTranslation = "Saya membeli buku catatan baru.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("笔记本:bǐjìběn", "新:xīn", "我:Wǒ", "了:le", "买:mǎi"),
        correctAnswer = "我,买,了,新,笔记本",
        audioToSpeak = "我买了新笔记本。"
    ),
    Exercise(
        id = "u40_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "上课要认真记笔记",
        targetPinyin = "Shàngkè yào rènzhēn jì bǐjì",
        targetTranslation = "Saat pelajaran harus tekun mencatat.",
        sentenceWithBlank = "____ 要 认真 记 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("上课:Shàngkè", "笔记:bǐjì", "认真:rènzhēn", "要:yào"),
        correctAnswer = "上课,笔记",
        audioToSpeak = "上课要认真记笔记。"
    ),
    Exercise(
        id = "u40_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了新笔记本",
        targetPinyin = "Wǒ mǎi le xīn bǐjìběn",
        targetTranslation = "Saya membeli buku catatan baru.",
        sentenceWithBlank = "____ 买 了 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "笔记本:bǐjìběn", "新:xīn", "了:le"),
        correctAnswer = "我,笔记本",
        audioToSpeak = "我买了新笔记本。"
    ),
    Exercise(
        id = "u40_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔记",
        targetPinyin = "bǐjì",
        targetTranslation = "catatan ringkas",
        correctAnswer = "catatan ringkas",
        audioToSpeak = "笔记",
        pictureOptions = listOf(
            PictureOption("u40_s4_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u40_s4_p1_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u40_s4_p1_p1_1", "catatan ringkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u40_s4_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u40_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔记本",
        targetPinyin = "bǐjìběn",
        targetTranslation = "buku catatan",
        correctAnswer = "buku catatan",
        audioToSpeak = "笔记本",
        pictureOptions = listOf(
            PictureOption("u40_s4_p1_p2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u40_s4_p1_p2_1", "buku catatan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u40_s4_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u40_s4_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u40_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s4_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u40_s4_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u40_s4_p1_q3_pc1_opt2", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s4_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u40_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s4_p1_q3_pc2_opt2", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s4_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u40_s4_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u40_s4_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u40_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p1_q3_1", "笔记", "bǐjì", "catatan ringkas"),
            MatchPairItem("u40_s4_p1_q3_2", "笔记本", "bǐjìběn", "buku catatan"),
            MatchPairItem("u40_s4_p1_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s4_p1_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "catatan ringkas",
        sentenceWithBlank = "笔记 (________)",
        targetHanzi = "笔记",
        targetPinyin = "bǐjì",
        correctAnswer = "biji",
        keyboardKeys = listOf("b", "i", "j", "a", "e", "o", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "笔记"
    ),
    Exercise(
        id = "u40_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku catatan",
        sentenceWithBlank = "笔记本 (________)",
        targetHanzi = "笔记本",
        targetPinyin = "bǐjìběn",
        correctAnswer = "bijiben",
        keyboardKeys = listOf("b", "i", "j", "e", "n", "a", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "笔记本"
    ),
    Exercise(
        id = "u40_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上课 要 认真 记 笔记",
        targetPinyin = "Shàngkè yào rènzhēn jì bǐjì",
        targetTranslation = "Saat pelajaran harus tekun mencatat.",
        options = listOf(
            "Saat pelajaran harus tekun mencatat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat pelajaran harus tekun mencatat.",
        audioToSpeak = "上课要认真记笔记。"
    ),
    Exercise(
        id = "u40_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买 了 新 笔记本",
        targetPinyin = "Wǒ mǎi le xīn bǐjìběn",
        targetTranslation = "Saya membeli buku catatan baru.",
        options = listOf(
            "Saya membeli buku catatan baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli buku catatan baru.",
        audioToSpeak = "我买了新笔记本。"
    ),
    Exercise(
        id = "u40_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "上课 要 认真 记 笔记",
        targetPinyin = "Shàngkè yào rènzhēn jì bǐjì",
        targetTranslation = "Saat pelajaran harus tekun mencatat.",
        sentenceWithBlank = "Arti dari 「笔记」 adalah ________.",
        options = listOf("rombongan belajar", "tingkat kelas", "SMP", "catatan ringkas"),
        correctAnswer = "catatan ringkas",
        audioToSpeak = "上课要认真记笔记。"
    ),
    Exercise(
        id = "u40_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat pelajaran harus tekun mencatat.",
        targetHanzi = "上课 要 认真 记 笔记",
        targetPinyin = "Shàngkè yào rènzhēn jì bǐjì",
        wordChips = listOf("上课:Shàngkè", "认真:rènzhēn", "要:yào", "记:jì", "笔记:bǐjì"),
        correctAnswer = "上课,要,认真,记,笔记",
        illustrationRes = 0,
        audioToSpeak = "上课要认真记笔记。"
    ),
    Exercise(
        id = "u40_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya membeli buku catatan baru.",
        targetHanzi = "我 买 了 新 笔记本",
        targetPinyin = "Wǒ mǎi le xīn bǐjìběn",
        wordChips = listOf("笔记本:bǐjìběn", "新:xīn", "我:Wǒ", "了:le", "买:mǎi"),
        correctAnswer = "我,买,了,新,笔记本",
        audioToSpeak = "我买了新笔记本。"
    )
)

val bab40Stage4Part2Exercises = listOf(
    Exercise(
        id = "u40_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔记本",
        targetPinyin = "bǐjìběn",
        targetTranslation = "buku catatan",
        correctAnswer = "buku catatan",
        audioToSpeak = "笔记本",
        pictureOptions = listOf(
            PictureOption("u40_s4_p2_p1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u40_s4_p2_p1_1", "buku catatan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u40_s4_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u40_s4_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u40_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铅笔",
        targetPinyin = "qiānbǐ",
        targetTranslation = "pensil",
        correctAnswer = "pensil",
        audioToSpeak = "铅笔",
        pictureOptions = listOf(
            PictureOption("u40_s4_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u40_s4_p2_p2_1", "pensil", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u40_s4_p2_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u40_s4_p2_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u40_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s4_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u40_s4_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u40_s4_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u40_s4_p2_q3_pc1_opt3", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u40_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s4_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s4_p2_q3_pc2_opt3", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s4_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u40_s4_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u40_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p2_q3_1", "笔记本", "bǐjìběn", "buku catatan"),
            MatchPairItem("u40_s4_p2_q3_2", "铅笔", "qiānbǐ", "pensil"),
            MatchPairItem("u40_s4_p2_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s4_p2_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku catatan",
        sentenceWithBlank = "笔记本 (________)",
        targetHanzi = "笔记本",
        targetPinyin = "bǐjìběn",
        correctAnswer = "bijiben",
        keyboardKeys = listOf("b", "i", "j", "e", "n", "a", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "笔记本"
    ),
    Exercise(
        id = "u40_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pensil",
        sentenceWithBlank = "铅笔 (________)",
        targetHanzi = "铅笔",
        targetPinyin = "qiānbǐ",
        correctAnswer = "qianbi",
        keyboardKeys = listOf("q", "i", "a", "n", "b", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "铅笔"
    ),
    Exercise(
        id = "u40_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "画几何 图形时用 铅笔 写错了 方便 擦掉",
        targetPinyin = "Huàjǐhé túxíngshíyòng qiānbǐ xiěcuòle fāngbiàn cādiào",
        targetTranslation = "Saat menggambar bangun geometri pakai pensil, kalau salah mudah dihapus.",
        options = listOf(
            "Saat menggambar bangun geometri pakai pensil, kalau salah mudah dihapus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menggambar bangun geometri pakai pensil, kalau salah mudah dihapus.",
        audioToSpeak = "画几何图形时用铅笔写错了方便擦掉。"
    ),
    Exercise(
        id = "u40_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她的课堂 笔记 整理得 非常清楚 考试前 特别有用",
        targetPinyin = "Tādekètáng bǐjì zhěnglǐde fēichángqīngchu kǎoshìqián tèbiéyǒuyòng",
        targetTranslation = "Catatan kelasnya tersusun sangat rapi, sangat berguna sebelum ujian.",
        options = listOf(
            "Catatan kelasnya tersusun sangat rapi, sangat berguna sebelum ujian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Catatan kelasnya tersusun sangat rapi, sangat berguna sebelum ujian.",
        audioToSpeak = "她的课堂笔记整理得非常清楚考试前特别有用。"
    ),
    Exercise(
        id = "u40_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "画几何 图形时用 铅笔 写错了 方便 擦掉",
        targetPinyin = "Huàjǐhé túxíngshíyòng qiānbǐ xiěcuòle fāngbiàn cādiào",
        targetTranslation = "Saat menggambar bangun geometri pakai pensil, kalau salah mudah dihapus.",
        sentenceWithBlank = "Arti dari 「笔记本」 adalah ________.",
        options = listOf("rombongan belajar", "tingkat kelas", "buku catatan", "SMP"),
        correctAnswer = "buku catatan",
        audioToSpeak = "画几何图形时用铅笔写错了方便擦掉。"
    ),
    Exercise(
        id = "u40_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menggambar bangun geometri pakai pensil, kalau salah mudah dihapus.",
        targetHanzi = "画几何 图形时用 铅笔 写错了 方便 擦掉",
        targetPinyin = "Huàjǐhé túxíngshíyòng qiānbǐ xiěcuòle fāngbiàn cādiào",
        wordChips = listOf("方便:fāngbiàn", "铅笔:qiānbǐ", "擦掉:cādiào", "画几何:Huàjǐhé", "写错了:xiěcuòle", "图形时用:túxíngshíyòng"),
        correctAnswer = "画几何,图形时用,铅笔,写错了,方便,擦掉",
        illustrationRes = 0,
        audioToSpeak = "画几何图形时用铅笔写错了方便擦掉。"
    ),
    Exercise(
        id = "u40_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Catatan kelasnya tersusun sangat rapi, sangat berguna sebelum ujian.",
        targetHanzi = "她的课堂 笔记 整理得 非常清楚 考试前 特别有用",
        targetPinyin = "Tādekètáng bǐjì zhěnglǐde fēichángqīngchu kǎoshìqián tèbiéyǒuyòng",
        wordChips = listOf("特别有用:tèbiéyǒuyòng", "笔记:bǐjì", "非常清楚:fēichángqīngchu", "整理得:zhěnglǐde", "她的课堂:Tādekètáng", "考试前:kǎoshìqián"),
        correctAnswer = "她的课堂,笔记,整理得,非常清楚,考试前,特别有用",
        audioToSpeak = "她的课堂笔记整理得非常清楚考试前特别有用。"
    )
)
