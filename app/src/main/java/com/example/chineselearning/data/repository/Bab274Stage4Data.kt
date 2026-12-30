package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 274 - Stage 4: Menghargai, Menebus & Adapun
 * Kosakata: 看重 (kànzhòng), 弥补 (míbǔ), 至于 (zhìyú)
 */

val bab274Stage4Part1Exercises = listOf(
    Exercise(
        id = "u274_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司招聘时非常看重候选人的团队精神",
        targetPinyin = "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén",
        targetTranslation = "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.",
        dialogueSpeakerText = "他用加倍努力弥补了之前的失误",
        dialogueSpeakerPinyin = "Tāyòng jiābèi nǔlì míbǔ le zhīqián de shīwù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("团队:tuánduì", "的:de", "招聘时:zhāopìnshí", "看重:kànzhòng", "非常:fēicháng", "公司:Gōngsī", "精神:jīngshén", "候选人:hòuxuǎnrén"),
        correctAnswer = "公司,招聘时,非常,看重,候选人,的,团队,精神",
        audioToSpeak = "公司招聘时非常看重候选人的团队精神。"
    ),
    Exercise(
        id = "u274_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他用加倍努力弥补了之前的失误",
        targetPinyin = "Tāyòng jiābèi nǔlì míbǔ le zhīqián de shīwù",
        targetTranslation = "Dia menebus kesalahan sebelumnya dengan usaha berlipat ganda.",
        dialogueSpeakerText = "公司招聘时非常看重候选人的团队精神",
        dialogueSpeakerPinyin = "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "努力:nǔlì", "的:de", "加倍:jiābèi", "弥补:míbǔ", "失误:shīwù", "之前:zhīqián", "他用:Tāyòng"),
        correctAnswer = "他用,加倍,努力,弥补,了,之前,的,失误",
        audioToSpeak = "他用加倍努力弥补了之前的失误。"
    ),
    Exercise(
        id = "u274_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司招聘时非常看重候选人的团队精神",
        targetPinyin = "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén",
        targetTranslation = "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.",
        sentenceWithBlank = "____ 招聘时 非常 看重 候选人 的 团队 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "精神:jīngshén", "团队:tuánduì", "的:de"),
        correctAnswer = "公司,精神",
        audioToSpeak = "公司招聘时非常看重候选人的团队精神。"
    ),
    Exercise(
        id = "u274_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他用加倍努力弥补了之前的失误",
        targetPinyin = "Tāyòng jiābèi nǔlì míbǔ le zhīqián de shīwù",
        targetTranslation = "Dia menebus kesalahan sebelumnya dengan usaha berlipat ganda.",
        sentenceWithBlank = "____ 加倍 努力 弥补 了 之前 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他用:Tāyòng", "失误:shīwù", "了:le", "努力:nǔlì"),
        correctAnswer = "他用,失误",
        audioToSpeak = "他用加倍努力弥补了之前的失误。"
    ),
    Exercise(
        id = "u274_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看重",
        targetPinyin = "kànzhòng",
        targetTranslation = "sangat menghargai / mementingkan",
        correctAnswer = "sangat menghargai / mementingkan",
        audioToSpeak = "看重",
        pictureOptions = listOf(
            PictureOption("u274_s4_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u274_s4_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u274_s4_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u274_s4_p1_p1_1", "sangat menghargai / mementingkan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u274_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弥补",
        targetPinyin = "míbǔ",
        targetTranslation = "menebus / menutupi kekurangan",
        correctAnswer = "menebus / menutupi kekurangan",
        audioToSpeak = "弥补",
        pictureOptions = listOf(
            PictureOption("u274_s4_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u274_s4_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u274_s4_p1_p2_1", "menebus / menutupi kekurangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u274_s4_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u274_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s4_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u274_s4_p1_q3_pc1_opt1", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s4_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u274_s4_p1_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u274_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s4_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u274_s4_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u274_s4_p1_q3_pc2_opt1", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s4_p1_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u274_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s4_p1_q3_1", "看重", "kànzhòng", "sangat menghargai / mementingkan"),
            MatchPairItem("u274_s4_p1_q3_2", "弥补", "míbǔ", "menebus / menutupi kekurangan"),
            MatchPairItem("u274_s4_p1_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s4_p1_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat menghargai / mementingkan",
        sentenceWithBlank = "看重 (________)",
        targetHanzi = "看重",
        targetPinyin = "kànzhòng",
        correctAnswer = "kanzhong",
        keyboardKeys = listOf("k", "a", "n", "z", "h", "o", "g", "e", "i", "u", "b", "d"),
        audioToSpeak = "看重"
    ),
    Exercise(
        id = "u274_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menebus / menutupi kekurangan",
        sentenceWithBlank = "弥补 (________)",
        targetHanzi = "弥补",
        targetPinyin = "míbǔ",
        correctAnswer = "mibu",
        keyboardKeys = listOf("m", "i", "b", "u", "a", "e", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "弥补"
    ),
    Exercise(
        id = "u274_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 招聘时 非常 看重 候选人 的 团队 精神",
        targetPinyin = "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén",
        targetTranslation = "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.",
        options = listOf(
            "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.",
        audioToSpeak = "公司招聘时非常看重候选人的团队精神。"
    ),
    Exercise(
        id = "u274_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他用 加倍 努力 弥补 了 之前 的 失误",
        targetPinyin = "Tāyòng jiābèi nǔlì míbǔ le zhīqián de shīwù",
        targetTranslation = "Dia menebus kesalahan sebelumnya dengan usaha berlipat ganda.",
        options = listOf(
            "Dia menebus kesalahan sebelumnya dengan usaha berlipat ganda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia menebus kesalahan sebelumnya dengan usaha berlipat ganda.",
        audioToSpeak = "他用加倍努力弥补了之前的失误。"
    ),
    Exercise(
        id = "u274_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公司 招聘时 非常 看重 候选人 的 团队 精神",
        targetPinyin = "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén",
        targetTranslation = "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.",
        sentenceWithBlank = "Saat merekrut, perusahaan ________ semangat kerja sama kandidat.",
        options = listOf("sangat menghargai", "sangat krusial", "segala aspek", "sebagaimana diketahui umum"),
        correctAnswer = "sangat menghargai",
        audioToSpeak = "公司招聘时非常看重候选人的团队精神。"
    ),
    Exercise(
        id = "u274_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.",
        targetHanzi = "公司 招聘时 非常 看重 候选人 的 团队 精神",
        targetPinyin = "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén",
        wordChips = listOf("团队:tuánduì", "的:de", "招聘时:zhāopìnshí", "看重:kànzhòng", "非常:fēicháng", "公司:Gōngsī", "精神:jīngshén", "候选人:hòuxuǎnrén"),
        correctAnswer = "公司,招聘时,非常,看重,候选人,的,团队,精神",
        illustrationRes = 0,
        audioToSpeak = "公司招聘时非常看重候选人的团队精神。"
    ),
    Exercise(
        id = "u274_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia menebus kesalahan sebelumnya dengan usaha berlipat ganda.",
        targetHanzi = "他用 加倍 努力 弥补 了 之前 的 失误",
        targetPinyin = "Tāyòng jiābèi nǔlì míbǔ le zhīqián de shīwù",
        wordChips = listOf("了:le", "努力:nǔlì", "的:de", "加倍:jiābèi", "弥补:míbǔ", "失误:shīwù", "之前:zhīqián", "他用:Tāyòng"),
        correctAnswer = "他用,加倍,努力,弥补,了,之前,的,失误",
        audioToSpeak = "他用加倍努力弥补了之前的失误。"
    )
)

val bab274Stage4Part2Exercises = listOf(
    Exercise(
        id = "u274_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弥补",
        targetPinyin = "míbǔ",
        targetTranslation = "menebus / menutupi kekurangan",
        correctAnswer = "menebus / menutupi kekurangan",
        audioToSpeak = "弥补",
        pictureOptions = listOf(
            PictureOption("u274_s4_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u274_s4_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u274_s4_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u274_s4_p2_p1_1", "menebus / menutupi kekurangan", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u274_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至于",
        targetPinyin = "zhìyú",
        targetTranslation = "adapun / mengenai",
        correctAnswer = "adapun / mengenai",
        audioToSpeak = "至于",
        pictureOptions = listOf(
            PictureOption("u274_s4_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u274_s4_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u274_s4_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u274_s4_p2_p2_1", "adapun / mengenai", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u274_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s4_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u274_s4_p2_q3_pc1_opt2", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s4_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u274_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u274_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s4_p2_q3_pc2_opt4", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s4_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u274_s4_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u274_s4_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u274_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s4_p2_q3_1", "弥补", "míbǔ", "menebus / menutupi kekurangan"),
            MatchPairItem("u274_s4_p2_q3_2", "至于", "zhìyú", "adapun / mengenai"),
            MatchPairItem("u274_s4_p2_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s4_p2_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menebus / menutupi kekurangan",
        sentenceWithBlank = "弥补 (________)",
        targetHanzi = "弥补",
        targetPinyin = "míbǔ",
        correctAnswer = "mibu",
        keyboardKeys = listOf("m", "i", "b", "u", "a", "e", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "弥补"
    ),
    Exercise(
        id = "u274_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adapun / mengenai",
        sentenceWithBlank = "至于 (________)",
        targetHanzi = "至于",
        targetPinyin = "zhìyú",
        correctAnswer = "zhiyu",
        keyboardKeys = listOf("z", "h", "i", "y", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "至于"
    ),
    Exercise(
        id = "u274_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 爬山 至于 游泳 我还 不太 擅长",
        targetPinyin = "Wǒ xǐhuan páshān zhìyú yóuyǒng wǒhái bútài shàncháng",
        targetTranslation = "Saya suka mendaki gunung, adapun berenang saya masih belum mahir.",
        options = listOf(
            "Saya suka mendaki gunung, adapun berenang saya masih belum mahir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya suka mendaki gunung, adapun berenang saya masih belum mahir.",
        audioToSpeak = "我喜欢爬山至于游泳我还不太擅长。"
    ),
    Exercise(
        id = "u274_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "相比 价格 我买 东西 更 看重 实用 品质",
        targetPinyin = "Xiāngbǐ jiàgé wǒmǎi dōngxi gèng kànzhòng shíyòng pǐnzhì",
        targetTranslation = "Dibanding harga, saat belanja saya lebih mementingkan kualitas praktis.",
        options = listOf(
            "Dibanding harga, saat belanja saya lebih mementingkan kualitas praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dibanding harga, saat belanja saya lebih mementingkan kualitas praktis.",
        audioToSpeak = "相比价格我买东西更看重实用品质。"
    ),
    Exercise(
        id = "u274_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 喜欢 爬山 至于 游泳 我还 不太 擅长",
        targetPinyin = "Wǒ xǐhuan páshān zhìyú yóuyǒng wǒhái bútài shàncháng",
        targetTranslation = "Saya suka mendaki gunung, adapun berenang saya masih belum mahir.",
        sentenceWithBlank = "Arti dari 「弥补」 adalah ________.",
        options = listOf("sebagaimana diketahui umum", "sangat krusial", "menebus", "segala aspek"),
        correctAnswer = "menebus",
        audioToSpeak = "我喜欢爬山至于游泳我还不太擅长。"
    ),
    Exercise(
        id = "u274_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka mendaki gunung, adapun berenang saya masih belum mahir.",
        targetHanzi = "我 喜欢 爬山 至于 游泳 我还 不太 擅长",
        targetPinyin = "Wǒ xǐhuan páshān zhìyú yóuyǒng wǒhái bútài shàncháng",
        wordChips = listOf("喜欢:xǐhuan", "至于:zhìyú", "擅长:shàncháng", "爬山:páshān", "不太:bútài", "游泳:yóuyǒng", "我:Wǒ", "我还:wǒhái"),
        correctAnswer = "我,喜欢,爬山,至于,游泳,我还,不太,擅长",
        illustrationRes = 0,
        audioToSpeak = "我喜欢爬山至于游泳我还不太擅长。"
    ),
    Exercise(
        id = "u274_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dibanding harga, saat belanja saya lebih mementingkan kualitas praktis.",
        targetHanzi = "相比 价格 我买 东西 更 看重 实用 品质",
        targetPinyin = "Xiāngbǐ jiàgé wǒmǎi dōngxi gèng kànzhòng shíyòng pǐnzhì",
        wordChips = listOf("品质:pǐnzhì", "更:gèng", "实用:shíyòng", "相比:Xiāngbǐ", "东西:dōngxi", "看重:kànzhòng", "价格:jiàgé", "我买:wǒmǎi"),
        correctAnswer = "相比,价格,我买,东西,更,看重,实用,品质",
        audioToSpeak = "相比价格我买东西更看重实用品质。"
    )
)
