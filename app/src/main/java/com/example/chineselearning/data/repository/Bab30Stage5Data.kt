package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 30 - Stage 5: Saat & Keadaan Berlangsung
 * Kosakata: 时 (shí), 着 (zhe)
 */

val bab30Stage5Part1Exercises = listOf(
    Exercise(
        id = "u30_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "门开着呢请进",
        targetPinyin = "Ménkāi zhe ne qǐng jìn",
        targetTranslation = "Pintunya terbuka, silakan masuk.",
        dialogueSpeakerText = "下雨时走路小心滑",
        dialogueSpeakerPinyin = "Xiàyǔ shí zǒulù xiǎoxīn huá",
        dialogueBlankIsFirst = true,
        wordChips = listOf("门开:Ménkāi", "呢:ne", "进:jìn", "请:qǐng", "着:zhe"),
        correctAnswer = "门开,着,呢,请,进",
        audioToSpeak = "门开着呢请进。"
    ),
    Exercise(
        id = "u30_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下雨时走路小心滑",
        targetPinyin = "Xiàyǔ shí zǒulù xiǎoxīn huá",
        targetTranslation = "Saat hujan berjalanlah hati-hati licin.",
        dialogueSpeakerText = "门开着呢请进",
        dialogueSpeakerPinyin = "Ménkāi zhe ne qǐng jìn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走路:zǒulù", "滑:huá", "小心:xiǎoxīn", "下雨:Xiàyǔ", "时:shí"),
        correctAnswer = "下雨,时,走路,小心,滑",
        audioToSpeak = "下雨时走路小心滑。"
    ),
    Exercise(
        id = "u30_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "门开着呢请进",
        targetPinyin = "Ménkāi zhe ne qǐng jìn",
        targetTranslation = "Pintunya terbuka, silakan masuk.",
        sentenceWithBlank = "____ 着 呢 请 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("门开:Ménkāi", "进:jìn", "呢:ne", "请:qǐng"),
        correctAnswer = "门开,进",
        audioToSpeak = "门开着呢请进。"
    ),
    Exercise(
        id = "u30_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下雨时走路小心滑",
        targetPinyin = "Xiàyǔ shí zǒulù xiǎoxīn huá",
        targetTranslation = "Saat hujan berjalanlah hati-hati licin.",
        sentenceWithBlank = "____ 时 走路 小心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下雨:Xiàyǔ", "滑:huá", "走路:zǒulù", "小心:xiǎoxīn"),
        correctAnswer = "下雨,滑",
        audioToSpeak = "下雨时走路小心滑。"
    ),
    Exercise(
        id = "u30_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时",
        targetPinyin = "shí",
        targetTranslation = "saat / ketika",
        correctAnswer = "saat / ketika",
        audioToSpeak = "时",
        pictureOptions = listOf(
            PictureOption("u30_s5_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u30_s5_p1_p1_1", "saat / ketika", "", R.drawable.art_time_clock, true),
            PictureOption("u30_s5_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u30_s5_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u30_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着",
        targetPinyin = "zhe",
        targetTranslation = "sedang (keadaan berlangsung)",
        correctAnswer = "sedang (keadaan berlangsung)",
        audioToSpeak = "着",
        pictureOptions = listOf(
            PictureOption("u30_s5_p1_p2_1", "sedang (keadaan berlangsung)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u30_s5_p1_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u30_s5_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u30_s5_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u30_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s5_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u30_s5_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u30_s5_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u30_s5_p1_q3_pc1_opt3", "sepuluh ribu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u30_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s5_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u30_s5_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u30_s5_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u30_s5_p1_q3_pc2_opt2", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u30_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s5_p1_q3_1", "时", "shí", "saat / ketika"),
            MatchPairItem("u30_s5_p1_q3_2", "着", "zhe", "sedang (keadaan berlangsung)"),
            MatchPairItem("u30_s5_p1_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s5_p1_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat / ketika",
        sentenceWithBlank = "时 (________)",
        targetHanzi = "时",
        targetPinyin = "shí",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "时"
    ),
    Exercise(
        id = "u30_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang (keadaan berlangsung)",
        sentenceWithBlank = "着 (________)",
        targetHanzi = "着",
        targetPinyin = "zhe",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "着"
    ),
    Exercise(
        id = "u30_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "门开 着 呢 请 进",
        targetPinyin = "Ménkāi zhe ne qǐng jìn",
        targetTranslation = "Pintunya terbuka, silakan masuk.",
        options = listOf(
            "Pintunya terbuka, silakan masuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pintunya terbuka, silakan masuk.",
        audioToSpeak = "门开着呢请进。"
    ),
    Exercise(
        id = "u30_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雨 时 走路 小心 滑",
        targetPinyin = "Xiàyǔ shí zǒulù xiǎoxīn huá",
        targetTranslation = "Saat hujan berjalanlah hati-hati licin.",
        options = listOf(
            "Saat hujan berjalanlah hati-hati licin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat hujan berjalanlah hati-hati licin.",
        audioToSpeak = "下雨时走路小心滑。"
    ),
    Exercise(
        id = "u30_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "门开 着 呢 请 进",
        targetPinyin = "Ménkāi zhe ne qǐng jìn",
        targetTranslation = "Pintunya terbuka, silakan masuk.",
        sentenceWithBlank = "Arti dari 「时」 adalah ________.",
        options = listOf("pekan", "mal", "saat", "sepuluh ribu"),
        correctAnswer = "saat",
        audioToSpeak = "门开着呢请进。"
    ),
    Exercise(
        id = "u30_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pintunya terbuka, silakan masuk.",
        targetHanzi = "门开 着 呢 请 进",
        targetPinyin = "Ménkāi zhe ne qǐng jìn",
        wordChips = listOf("门开:Ménkāi", "呢:ne", "进:jìn", "请:qǐng", "着:zhe"),
        correctAnswer = "门开,着,呢,请,进",
        illustrationRes = 0,
        audioToSpeak = "门开着呢请进。"
    ),
    Exercise(
        id = "u30_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat hujan berjalanlah hati-hati licin.",
        targetHanzi = "下雨 时 走路 小心 滑",
        targetPinyin = "Xiàyǔ shí zǒulù xiǎoxīn huá",
        wordChips = listOf("走路:zǒulù", "滑:huá", "小心:xiǎoxīn", "下雨:Xiàyǔ", "时:shí"),
        correctAnswer = "下雨,时,走路,小心,滑",
        audioToSpeak = "下雨时走路小心滑。"
    )
)

val bab30Stage5Part2Exercises = listOf(
    Exercise(
        id = "u30_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时",
        targetPinyin = "shí",
        targetTranslation = "saat / ketika",
        correctAnswer = "saat / ketika",
        audioToSpeak = "时",
        pictureOptions = listOf(
            PictureOption("u30_s5_p2_p1_1", "saat / ketika", "", R.drawable.art_time_clock, true),
            PictureOption("u30_s5_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u30_s5_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u30_s5_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u30_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着",
        targetPinyin = "zhe",
        targetTranslation = "sedang (keadaan berlangsung)",
        correctAnswer = "sedang (keadaan berlangsung)",
        audioToSpeak = "着",
        pictureOptions = listOf(
            PictureOption("u30_s5_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u30_s5_p2_p2_1", "sedang (keadaan berlangsung)", "", R.drawable.art_edu_study, true),
            PictureOption("u30_s5_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u30_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u30_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s5_p2_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u30_s5_p2_q3_pc1_opt1", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s5_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u30_s5_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u30_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s5_p2_q3_pc2_opt4", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s5_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u30_s5_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u30_s5_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u30_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s5_p2_q3_1", "时", "shí", "saat / ketika"),
            MatchPairItem("u30_s5_p2_q3_2", "着", "zhe", "sedang (keadaan berlangsung)"),
            MatchPairItem("u30_s5_p2_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s5_p2_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat / ketika",
        sentenceWithBlank = "时 (________)",
        targetHanzi = "时",
        targetPinyin = "shí",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "时"
    ),
    Exercise(
        id = "u30_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang (keadaan berlangsung)",
        sentenceWithBlank = "着 (________)",
        targetHanzi = "着",
        targetPinyin = "zhe",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "着"
    ),
    Exercise(
        id = "u30_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 看书时 记得 打开 书桌 台灯",
        targetPinyin = "Wǎnshang kànshūshí jìde dǎkāi shūzhuō táidēng",
        targetTranslation = "Saat membaca malam ingat nyalakan lampu meja belajar.",
        options = listOf(
            "Saat membaca malam ingat nyalakan lampu meja belajar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat membaca malam ingat nyalakan lampu meja belajar.",
        audioToSpeak = "晚上看书时记得打开书桌台灯。"
    ),
    Exercise(
        id = "u30_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她微笑 着欢迎 远道 而来 的 朋友",
        targetPinyin = "Tāwēixiào zhehuānyíng yuǎndào érlái de péngyou",
        targetTranslation = "Ia tersenyum menyambut teman yang datang dari jauh.",
        options = listOf(
            "Ia tersenyum menyambut teman yang datang dari jauh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia tersenyum menyambut teman yang datang dari jauh.",
        audioToSpeak = "她微笑着欢迎远道而来的朋友。"
    ),
    Exercise(
        id = "u30_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚上 看书时 记得 打开 书桌 台灯",
        targetPinyin = "Wǎnshang kànshūshí jìde dǎkāi shūzhuō táidēng",
        targetTranslation = "Saat membaca malam ingat nyalakan lampu meja belajar.",
        sentenceWithBlank = "________ membaca malam ingat nyalakan lampu meja belajar.",
        options = listOf("saat", "sepuluh ribu", "pekan", "mal"),
        correctAnswer = "saat",
        audioToSpeak = "晚上看书时记得打开书桌台灯。"
    ),
    Exercise(
        id = "u30_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat membaca malam ingat nyalakan lampu meja belajar.",
        targetHanzi = "晚上 看书时 记得 打开 书桌 台灯",
        targetPinyin = "Wǎnshang kànshūshí jìde dǎkāi shūzhuō táidēng",
        wordChips = listOf("晚上:Wǎnshang", "记得:jìde", "书桌:shūzhuō", "打开:dǎkāi", "台灯:táidēng", "看书时:kànshūshí"),
        correctAnswer = "晚上,看书时,记得,打开,书桌,台灯",
        illustrationRes = 0,
        audioToSpeak = "晚上看书时记得打开书桌台灯。"
    ),
    Exercise(
        id = "u30_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ia tersenyum menyambut teman yang datang dari jauh.",
        targetHanzi = "她微笑 着欢迎 远道 而来 的 朋友",
        targetPinyin = "Tāwēixiào zhehuānyíng yuǎndào érlái de péngyou",
        wordChips = listOf("而来:érlái", "的:de", "她微笑:Tāwēixiào", "远道:yuǎndào", "着欢迎:zhehuānyíng", "朋友:péngyou"),
        correctAnswer = "她微笑,着欢迎,远道,而来,的,朋友",
        audioToSpeak = "她微笑着欢迎远道而来的朋友。"
    )
)
