package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 241 - Stage 4: Memadukan, Melengkapi & Satu Paket
 * Kosakata: 搭配 (dāpèi), 配备 (pèibèi), 配套 (pèitào)
 */

val bab241Stage4Part1Exercises = listOf(
    Exercise(
        id = "u241_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件衬衫搭配牛仔裤非常好看",
        targetPinyin = "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn",
        targetTranslation = "Kemeja ini dipadukan dengan celana jins sangat bagus.",
        dialogueSpeakerText = "每间教室都配备了投影仪和空调",
        dialogueSpeakerPinyin = "Měijiān jiàoshì dōu pèibèi le tóuyǐngyí hé kōngtiáo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("搭配:dāpèi", "这件:Zhèjiàn", "非常:fēicháng", "衬衫:chènshān", "牛仔裤:niúzǎikù", "好看:hǎokàn"),
        correctAnswer = "这件,衬衫,搭配,牛仔裤,非常,好看",
        audioToSpeak = "这件衬衫搭配牛仔裤非常好看。"
    ),
    Exercise(
        id = "u241_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每间教室都配备了投影仪和空调",
        targetPinyin = "Měijiān jiàoshì dōu pèibèi le tóuyǐngyí hé kōngtiáo",
        targetTranslation = "Setiap ruang kelas dilengkapi proyektor dan pendingin udara.",
        dialogueSpeakerText = "这件衬衫搭配牛仔裤非常好看",
        dialogueSpeakerPinyin = "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("都:dōu", "空调:kōngtiáo", "了:le", "投影仪:tóuyǐngyí", "配备:pèibèi", "每间:Měijiān", "教室:jiàoshì", "和:hé"),
        correctAnswer = "每间,教室,都,配备,了,投影仪,和,空调",
        audioToSpeak = "每间教室都配备了投影仪和空调。"
    ),
    Exercise(
        id = "u241_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件衬衫搭配牛仔裤非常好看",
        targetPinyin = "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn",
        targetTranslation = "Kemeja ini dipadukan dengan celana jins sangat bagus.",
        sentenceWithBlank = "____ 衬衫 搭配 牛仔裤 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件:Zhèjiàn", "好看:hǎokàn", "搭配:dāpèi", "非常:fēicháng"),
        correctAnswer = "这件,好看",
        audioToSpeak = "这件衬衫搭配牛仔裤非常好看。"
    ),
    Exercise(
        id = "u241_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每间教室都配备了投影仪和空调",
        targetPinyin = "Měijiān jiàoshì dōu pèibèi le tóuyǐngyí hé kōngtiáo",
        targetTranslation = "Setiap ruang kelas dilengkapi proyektor dan pendingin udara.",
        sentenceWithBlank = "____ 教室 都 配备 了 投影仪 和 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每间:Měijiān", "空调:kōngtiáo", "都:dōu", "了:le"),
        correctAnswer = "每间,空调",
        audioToSpeak = "每间教室都配备了投影仪和空调。"
    ),
    Exercise(
        id = "u241_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搭配",
        targetPinyin = "dāpèi",
        targetTranslation = "memadukan / kombinasi",
        correctAnswer = "memadukan / kombinasi",
        audioToSpeak = "搭配",
        pictureOptions = listOf(
            PictureOption("u241_s4_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u241_s4_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u241_s4_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u241_s4_p1_p1_1", "memadukan / kombinasi", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u241_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配备",
        targetPinyin = "pèibèi",
        targetTranslation = "melengkapi fasilitas",
        correctAnswer = "melengkapi fasilitas",
        audioToSpeak = "配备",
        pictureOptions = listOf(
            PictureOption("u241_s4_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u241_s4_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u241_s4_p1_p2_1", "melengkapi fasilitas", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u241_s4_p1_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u241_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s4_p1_q3_pc1_opt1", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s4_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u241_s4_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u241_s4_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u241_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s4_p1_q3_pc2_opt1", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s4_p1_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u241_s4_p1_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u241_s4_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u241_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s4_p1_q3_1", "搭配", "dāpèi", "memadukan / kombinasi"),
            MatchPairItem("u241_s4_p1_q3_2", "配备", "pèibèi", "melengkapi fasilitas"),
            MatchPairItem("u241_s4_p1_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s4_p1_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memadukan / kombinasi",
        sentenceWithBlank = "搭配 (________)",
        targetHanzi = "搭配",
        targetPinyin = "dāpèi",
        correctAnswer = "dapei",
        keyboardKeys = listOf("d", "a", "p", "e", "i", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "搭配"
    ),
    Exercise(
        id = "u241_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melengkapi fasilitas",
        sentenceWithBlank = "配备 (________)",
        targetHanzi = "配备",
        targetPinyin = "pèibèi",
        correctAnswer = "peibei",
        keyboardKeys = listOf("p", "e", "i", "b", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "配备"
    ),
    Exercise(
        id = "u241_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 衬衫 搭配 牛仔裤 非常 好看",
        targetPinyin = "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn",
        targetTranslation = "Kemeja ini dipadukan dengan celana jins sangat bagus.",
        options = listOf(
            "Kemeja ini dipadukan dengan celana jins sangat bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemeja ini dipadukan dengan celana jins sangat bagus.",
        audioToSpeak = "这件衬衫搭配牛仔裤非常好看。"
    ),
    Exercise(
        id = "u241_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每间 教室 都 配备 了 投影仪 和 空调",
        targetPinyin = "Měijiān jiàoshì dōu pèibèi le tóuyǐngyí hé kōngtiáo",
        targetTranslation = "Setiap ruang kelas dilengkapi proyektor dan pendingin udara.",
        options = listOf(
            "Setiap ruang kelas dilengkapi proyektor dan pendingin udara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap ruang kelas dilengkapi proyektor dan pendingin udara.",
        audioToSpeak = "每间教室都配备了投影仪和空调。"
    ),
    Exercise(
        id = "u241_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这件 衬衫 搭配 牛仔裤 非常 好看",
        targetPinyin = "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn",
        targetTranslation = "Kemeja ini dipadukan dengan celana jins sangat bagus.",
        sentenceWithBlank = "Arti dari 「搭配」 adalah ________.",
        options = listOf("pengawas", "memadukan", "pembagian kerja", "berkoordinasi"),
        correctAnswer = "memadukan",
        audioToSpeak = "这件衬衫搭配牛仔裤非常好看。"
    ),
    Exercise(
        id = "u241_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemeja ini dipadukan dengan celana jins sangat bagus.",
        targetHanzi = "这件 衬衫 搭配 牛仔裤 非常 好看",
        targetPinyin = "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn",
        wordChips = listOf("搭配:dāpèi", "这件:Zhèjiàn", "非常:fēicháng", "衬衫:chènshān", "牛仔裤:niúzǎikù", "好看:hǎokàn"),
        correctAnswer = "这件,衬衫,搭配,牛仔裤,非常,好看",
        illustrationRes = 0,
        audioToSpeak = "这件衬衫搭配牛仔裤非常好看。"
    ),
    Exercise(
        id = "u241_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap ruang kelas dilengkapi proyektor dan pendingin udara.",
        targetHanzi = "每间 教室 都 配备 了 投影仪 和 空调",
        targetPinyin = "Měijiān jiàoshì dōu pèibèi le tóuyǐngyí hé kōngtiáo",
        wordChips = listOf("都:dōu", "空调:kōngtiáo", "了:le", "投影仪:tóuyǐngyí", "配备:pèibèi", "每间:Měijiān", "教室:jiàoshì", "和:hé"),
        correctAnswer = "每间,教室,都,配备,了,投影仪,和,空调",
        audioToSpeak = "每间教室都配备了投影仪和空调。"
    )
)

val bab241Stage4Part2Exercises = listOf(
    Exercise(
        id = "u241_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配备",
        targetPinyin = "pèibèi",
        targetTranslation = "melengkapi fasilitas",
        correctAnswer = "melengkapi fasilitas",
        audioToSpeak = "配备",
        pictureOptions = listOf(
            PictureOption("u241_s4_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u241_s4_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u241_s4_p2_p1_1", "melengkapi fasilitas", "", R.drawable.art_work_clipboard, true),
            PictureOption("u241_s4_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u241_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配套",
        targetPinyin = "pèitào",
        targetTranslation = "fasilitas pendukung",
        correctAnswer = "fasilitas pendukung",
        audioToSpeak = "配套",
        pictureOptions = listOf(
            PictureOption("u241_s4_p2_p2_1", "fasilitas pendukung", "", R.drawable.art_edu_study, true),
            PictureOption("u241_s4_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u241_s4_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u241_s4_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u241_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s4_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u241_s4_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u241_s4_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u241_s4_p2_q3_pc1_opt3", "pembagian kerja", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u241_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s4_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u241_s4_p2_q3_pc2_opt3", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s4_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u241_s4_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u241_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s4_p2_q3_1", "配备", "pèibèi", "melengkapi fasilitas"),
            MatchPairItem("u241_s4_p2_q3_2", "配套", "pèitào", "fasilitas pendukung"),
            MatchPairItem("u241_s4_p2_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s4_p2_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melengkapi fasilitas",
        sentenceWithBlank = "配备 (________)",
        targetHanzi = "配备",
        targetPinyin = "pèibèi",
        correctAnswer = "peibei",
        keyboardKeys = listOf("p", "e", "i", "b", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "配备"
    ),
    Exercise(
        id = "u241_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fasilitas pendukung",
        sentenceWithBlank = "配套 (________)",
        targetHanzi = "配套",
        targetPinyin = "pèitào",
        correctAnswer = "peitao",
        keyboardKeys = listOf("p", "e", "i", "t", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "配套"
    ),
    Exercise(
        id = "u241_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 新小区 周边 的 配套 设施 很 全",
        targetPinyin = "Zhège xīnxiǎoqū zhōubiān de pèitào shèshī hěn quán",
        targetTranslation = "Fasilitas pendukung di sekitar kompleks baru ini sangat lengkap.",
        options = listOf(
            "Fasilitas pendukung di sekitar kompleks baru ini sangat lengkap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Fasilitas pendukung di sekitar kompleks baru ini sangat lengkap.",
        audioToSpeak = "这个新小区周边的配套设施很全。"
    ),
    Exercise(
        id = "u241_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饮食 要 注意 荤素 搭配 才 更 健康",
        targetPinyin = "Yǐnshí yào zhùyì hūnsù dāpèi cái gèng jiànkāng",
        targetTranslation = "Pola makan harus memadukan sayur dan daging agar lebih sehat.",
        options = listOf(
            "Pola makan harus memadukan sayur dan daging agar lebih sehat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pola makan harus memadukan sayur dan daging agar lebih sehat.",
        audioToSpeak = "饮食要注意荤素搭配才更健康。"
    ),
    Exercise(
        id = "u241_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 新小区 周边 的 配套 设施 很 全",
        targetPinyin = "Zhège xīnxiǎoqū zhōubiān de pèitào shèshī hěn quán",
        targetTranslation = "Fasilitas pendukung di sekitar kompleks baru ini sangat lengkap.",
        sentenceWithBlank = "Arti dari 「配备」 adalah ________.",
        options = listOf("berkoordinasi", "melengkapi fasilitas", "pembagian kerja", "pengawas"),
        correctAnswer = "melengkapi fasilitas",
        audioToSpeak = "这个新小区周边的配套设施很全。"
    ),
    Exercise(
        id = "u241_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fasilitas pendukung di sekitar kompleks baru ini sangat lengkap.",
        targetHanzi = "这个 新小区 周边 的 配套 设施 很 全",
        targetPinyin = "Zhège xīnxiǎoqū zhōubiān de pèitào shèshī hěn quán",
        wordChips = listOf("配套:pèitào", "全:quán", "设施:shèshī", "这个:Zhège", "周边:zhōubiān", "很:hěn", "的:de", "新小区:xīnxiǎoqū"),
        correctAnswer = "这个,新小区,周边,的,配套,设施,很,全",
        illustrationRes = 0,
        audioToSpeak = "这个新小区周边的配套设施很全。"
    ),
    Exercise(
        id = "u241_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pola makan harus memadukan sayur dan daging agar lebih sehat.",
        targetHanzi = "饮食 要 注意 荤素 搭配 才 更 健康",
        targetPinyin = "Yǐnshí yào zhùyì hūnsù dāpèi cái gèng jiànkāng",
        wordChips = listOf("搭配:dāpèi", "饮食:Yǐnshí", "才:cái", "要:yào", "更:gèng", "荤素:hūnsù", "注意:zhùyì", "健康:jiànkāng"),
        correctAnswer = "饮食,要,注意,荤素,搭配,才,更,健康",
        audioToSpeak = "饮食要注意荤素搭配才更健康。"
    )
)
