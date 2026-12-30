package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 233 - Stage 1: Mengukur, Menguji & Akurat
 * Kosakata: 测量 (cèliáng), 检测 (jiǎncè), 精确 (jīngquè)
 */

val bab233Stage1Part1Exercises = listOf(
    Exercise(
        id = "u233_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工人正在用尺子测量房间宽度",
        targetPinyin = "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù",
        targetTranslation = "Pekerja sedang mengukur lebar ruangan dengan penggaris.",
        dialogueSpeakerText = "这台仪器可以精确检测水质",
        dialogueSpeakerPinyin = "Zhè tái yíqì kěyǐ jīngquè jiǎncè shuǐzhì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("尺子:chǐzi", "测量:cèliáng", "用:yòng", "工人:Gōngrén", "房间:fángjiān", "宽度:kuāndù", "正在:zhèngzài"),
        correctAnswer = "工人,正在,用,尺子,测量,房间,宽度",
        audioToSpeak = "工人正在用尺子测量房间宽度。"
    ),
    Exercise(
        id = "u233_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这台仪器可以精确检测水质",
        targetPinyin = "Zhè tái yíqì kěyǐ jīngquè jiǎncè shuǐzhì",
        targetTranslation = "Alat ini dapat menguji kualitas air secara akurat.",
        dialogueSpeakerText = "工人正在用尺子测量房间宽度",
        dialogueSpeakerPinyin = "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("精确:jīngquè", "仪器:yíqì", "可以:kěyǐ", "检测:jiǎncè", "台:tái", "水质:shuǐzhì", "这:Zhè"),
        correctAnswer = "这,台,仪器,可以,精确,检测,水质",
        audioToSpeak = "这台仪器可以精确检测水质。"
    ),
    Exercise(
        id = "u233_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工人正在用尺子测量房间宽度",
        targetPinyin = "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù",
        targetTranslation = "Pekerja sedang mengukur lebar ruangan dengan penggaris.",
        sentenceWithBlank = "____ 正在 用 尺子 测量 房间 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工人:Gōngrén", "宽度:kuāndù", "尺子:chǐzi", "测量:cèliáng"),
        correctAnswer = "工人,宽度",
        audioToSpeak = "工人正在用尺子测量房间宽度。"
    ),
    Exercise(
        id = "u233_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这台仪器可以精确检测水质",
        targetPinyin = "Zhè tái yíqì kěyǐ jīngquè jiǎncè shuǐzhì",
        targetTranslation = "Alat ini dapat menguji kualitas air secara akurat.",
        sentenceWithBlank = "____ 台 仪器 可以 精确 检测 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "水质:shuǐzhì", "精确:jīngquè", "仪器:yíqì"),
        correctAnswer = "这,水质",
        audioToSpeak = "这台仪器可以精确检测水质。"
    ),
    Exercise(
        id = "u233_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s1_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u233_s1_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u233_s1_p1_p1_1", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s1_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u233_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s1_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u233_s1_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u233_s1_p1_p2_1", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s1_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u233_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精确",
        targetPinyin = "jīngquè",
        targetTranslation = "akurat dan tepat",
        correctAnswer = "akurat dan tepat",
        audioToSpeak = "精确",
        pictureOptions = listOf(
            PictureOption("u233_s1_p1_q3_pc1_opt2", "akurat dan tepat", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u233_s1_p1_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u233_s1_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u233_s1_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u233_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检验",
        targetPinyin = "jiǎnyàn",
        targetTranslation = "memeriksa / menguji",
        correctAnswer = "memeriksa / menguji",
        audioToSpeak = "检验",
        pictureOptions = listOf(
            PictureOption("u233_s1_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u233_s1_p1_q3_pc2_opt4", "memeriksa / menguji", "", R.drawable.art_work_clipboard, true),
            PictureOption("u233_s1_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u233_s1_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u233_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s1_p1_q3_1", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s1_p1_q3_2", "检测", "jiǎncè", "menguji / mendeteksi"),
            MatchPairItem("u233_s1_p1_q3_3", "精确", "jīngquè", "akurat dan tepat"),
            MatchPairItem("u233_s1_p1_q3_4", "检验", "jiǎnyàn", "memeriksa / menguji")
        )
    ),
    Exercise(
        id = "u233_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengukur",
        sentenceWithBlank = "测量 (________)",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        correctAnswer = "celiang",
        keyboardKeys = listOf("c", "e", "l", "i", "a", "n", "g", "o", "u", "b", "d", "h"),
        audioToSpeak = "测量"
    ),
    Exercise(
        id = "u233_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menguji / mendeteksi",
        sentenceWithBlank = "检测 (________)",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        correctAnswer = "jiance",
        keyboardKeys = listOf("j", "i", "a", "n", "c", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "检测"
    ),
    Exercise(
        id = "u233_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工人 正在 用 尺子 测量 房间 宽度",
        targetPinyin = "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù",
        targetTranslation = "Pekerja sedang mengukur lebar ruangan dengan penggaris.",
        options = listOf(
            "Pekerja sedang mengukur lebar ruangan dengan penggaris.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pekerja sedang mengukur lebar ruangan dengan penggaris.",
        audioToSpeak = "工人正在用尺子测量房间宽度。"
    ),
    Exercise(
        id = "u233_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 仪器 可以 精确 检测 水质",
        targetPinyin = "Zhè tái yíqì kěyǐ jīngquè jiǎncè shuǐzhì",
        targetTranslation = "Alat ini dapat menguji kualitas air secara akurat.",
        options = listOf(
            "Alat ini dapat menguji kualitas air secara akurat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Alat ini dapat menguji kualitas air secara akurat.",
        audioToSpeak = "这台仪器可以精确检测水质。"
    ),
    Exercise(
        id = "u233_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "工人 正在 用 尺子 测量 房间 宽度",
        targetPinyin = "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù",
        targetTranslation = "Pekerja sedang mengukur lebar ruangan dengan penggaris.",
        sentenceWithBlank = "Pekerja sedang ________ lebar ruangan dengan penggaris.",
        options = listOf("akurat dan tepat", "mengukur", "menguji", "memeriksa"),
        correctAnswer = "mengukur",
        audioToSpeak = "工人正在用尺子测量房间宽度。"
    ),
    Exercise(
        id = "u233_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerja sedang mengukur lebar ruangan dengan penggaris.",
        targetHanzi = "工人 正在 用 尺子 测量 房间 宽度",
        targetPinyin = "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù",
        wordChips = listOf("尺子:chǐzi", "测量:cèliáng", "用:yòng", "工人:Gōngrén", "房间:fángjiān", "宽度:kuāndù", "正在:zhèngzài"),
        correctAnswer = "工人,正在,用,尺子,测量,房间,宽度",
        illustrationRes = 0,
        audioToSpeak = "工人正在用尺子测量房间宽度。"
    ),
    Exercise(
        id = "u233_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Alat ini dapat menguji kualitas air secara akurat.",
        targetHanzi = "这 台 仪器 可以 精确 检测 水质",
        targetPinyin = "Zhè tái yíqì kěyǐ jīngquè jiǎncè shuǐzhì",
        wordChips = listOf("精确:jīngquè", "仪器:yíqì", "可以:kěyǐ", "检测:jiǎncè", "台:tái", "水质:shuǐzhì", "这:Zhè"),
        correctAnswer = "这,台,仪器,可以,精确,检测,水质",
        audioToSpeak = "这台仪器可以精确检测水质。"
    )
)

val bab233Stage1Part2Exercises = listOf(
    Exercise(
        id = "u233_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s1_p2_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u233_s1_p2_p1_1", "menguji / mendeteksi", "", R.drawable.art_two_friends, true),
            PictureOption("u233_s1_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u233_s1_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u233_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精确",
        targetPinyin = "jīngquè",
        targetTranslation = "akurat dan tepat",
        correctAnswer = "akurat dan tepat",
        audioToSpeak = "精确",
        pictureOptions = listOf(
            PictureOption("u233_s1_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u233_s1_p2_p2_1", "akurat dan tepat", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u233_s1_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u233_s1_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u233_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s1_p2_q3_pc1_opt3", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s1_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u233_s1_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u233_s1_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u233_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检验",
        targetPinyin = "jiǎnyàn",
        targetTranslation = "memeriksa / menguji",
        correctAnswer = "memeriksa / menguji",
        audioToSpeak = "检验",
        pictureOptions = listOf(
            PictureOption("u233_s1_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u233_s1_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u233_s1_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u233_s1_p2_q3_pc2_opt1", "memeriksa / menguji", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u233_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s1_p2_q3_1", "检测", "jiǎncè", "menguji / mendeteksi"),
            MatchPairItem("u233_s1_p2_q3_2", "精确", "jīngquè", "akurat dan tepat"),
            MatchPairItem("u233_s1_p2_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s1_p2_q3_4", "检验", "jiǎnyàn", "memeriksa / menguji")
        )
    ),
    Exercise(
        id = "u233_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menguji / mendeteksi",
        sentenceWithBlank = "检测 (________)",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        correctAnswer = "jiance",
        keyboardKeys = listOf("j", "i", "a", "n", "c", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "检测"
    ),
    Exercise(
        id = "u233_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akurat dan tepat",
        sentenceWithBlank = "精确 (________)",
        targetHanzi = "精确",
        targetPinyin = "jīngquè",
        correctAnswer = "jingque",
        keyboardKeys = listOf("j", "i", "n", "g", "q", "u", "e", "a", "o", "b", "d", "h"),
        audioToSpeak = "精确"
    ),
    Exercise(
        id = "u233_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "实验 数据 必须 非常 精确",
        targetPinyin = "Shíyàn shùjù bìxū fēicháng jīngquè",
        targetTranslation = "Data eksperimen harus sangat akurat.",
        options = listOf(
            "Data eksperimen harus sangat akurat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Data eksperimen harus sangat akurat.",
        audioToSpeak = "实验数据必须非常精确。"
    ),
    Exercise(
        id = "u233_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进站 前 需要 检测 体温 和 行李",
        targetPinyin = "Jìnzhàn qián xūyào jiǎncè tǐwēn hé xíngli",
        targetTranslation = "Sebelum masuk stasiun, perlu pemeriksaan suhu tubuh dan bagasi.",
        options = listOf(
            "Sebelum masuk stasiun, perlu pemeriksaan suhu tubuh dan bagasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum masuk stasiun, perlu pemeriksaan suhu tubuh dan bagasi.",
        audioToSpeak = "进站前需要检测体温和行李。"
    ),
    Exercise(
        id = "u233_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "实验 数据 必须 非常 精确",
        targetPinyin = "Shíyàn shùjù bìxū fēicháng jīngquè",
        targetTranslation = "Data eksperimen harus sangat akurat.",
        sentenceWithBlank = "Arti dari 「检测」 adalah ________.",
        options = listOf("akurat dan tepat", "memeriksa", "mengukur", "menguji"),
        correctAnswer = "menguji",
        audioToSpeak = "实验数据必须非常精确。"
    ),
    Exercise(
        id = "u233_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Data eksperimen harus sangat akurat.",
        targetHanzi = "实验 数据 必须 非常 精确",
        targetPinyin = "Shíyàn shùjù bìxū fēicháng jīngquè",
        wordChips = listOf("数据:shùjù", "精确:jīngquè", "必须:bìxū", "实验:Shíyàn", "非常:fēicháng"),
        correctAnswer = "实验,数据,必须,非常,精确",
        illustrationRes = 0,
        audioToSpeak = "实验数据必须非常精确。"
    ),
    Exercise(
        id = "u233_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum masuk stasiun, perlu pemeriksaan suhu tubuh dan bagasi.",
        targetHanzi = "进站 前 需要 检测 体温 和 行李",
        targetPinyin = "Jìnzhàn qián xūyào jiǎncè tǐwēn hé xíngli",
        wordChips = listOf("体温:tǐwēn", "需要:xūyào", "检测:jiǎncè", "进站:Jìnzhàn", "行李:xíngli", "和:hé", "前:qián"),
        correctAnswer = "进站,前,需要,检测,体温,和,行李",
        audioToSpeak = "进站前需要检测体温和行李。"
    )
)
