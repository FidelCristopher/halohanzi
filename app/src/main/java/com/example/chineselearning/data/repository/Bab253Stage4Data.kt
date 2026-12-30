package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 253 - Stage 4: Situasi, Babak Permainan & Tokoh Utama
 * Kosakata: 局面 (júmiàn), 局 (jú), 主角 (zhǔjué)
 */

val bab253Stage4Part1Exercises = listOf(
    Exercise(
        id = "u253_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经过大家努力终于打开了新局面",
        targetPinyin = "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn",
        targetTranslation = "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.",
        dialogueSpeakerText = "晚饭后爸爸和我下了两局象棋",
        dialogueSpeakerPinyin = "Wǎnfàn hòu bàba héwǒ xiàle liǎng jú xiàngqí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新:xīn", "大家:dàjiā", "了:le", "经过:Jīngguò", "局面:júmiàn", "终于:zhōngyú", "努力:nǔlì", "打开:dǎkāi"),
        correctAnswer = "经过,大家,努力,终于,打开,了,新,局面",
        audioToSpeak = "经过大家努力终于打开了新局面。"
    ),
    Exercise(
        id = "u253_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚饭后爸爸和我下了两局象棋",
        targetPinyin = "Wǎnfàn hòu bàba héwǒ xiàle liǎng jú xiàngqí",
        targetTranslation = "Setelah makan malam, Ayah dan saya bermain dua babak catur Tiongkok.",
        dialogueSpeakerText = "经过大家努力终于打开了新局面",
        dialogueSpeakerPinyin = "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("晚饭:Wǎnfàn", "爸爸:bàba", "象棋:xiàngqí", "下了:xiàle", "两:liǎng", "和我:héwǒ", "局:jú", "后:hòu"),
        correctAnswer = "晚饭,后,爸爸,和我,下了,两,局,象棋",
        audioToSpeak = "晚饭后爸爸和我下了两局象棋。"
    ),
    Exercise(
        id = "u253_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经过大家努力终于打开了新局面",
        targetPinyin = "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn",
        targetTranslation = "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.",
        sentenceWithBlank = "____ 大家 努力 终于 打开 了 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经过:Jīngguò", "局面:júmiàn", "新:xīn", "大家:dàjiā"),
        correctAnswer = "经过,局面",
        audioToSpeak = "经过大家努力终于打开了新局面。"
    ),
    Exercise(
        id = "u253_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚饭后爸爸和我下了两局象棋",
        targetPinyin = "Wǎnfàn hòu bàba héwǒ xiàle liǎng jú xiàngqí",
        targetTranslation = "Setelah makan malam, Ayah dan saya bermain dua babak catur Tiongkok.",
        sentenceWithBlank = "____ 后 爸爸 和我 下了 两 局 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚饭:Wǎnfàn", "象棋:xiàngqí", "爸爸:bàba", "下了:xiàle"),
        correctAnswer = "晚饭,象棋",
        audioToSpeak = "晚饭后爸爸和我下了两局象棋。"
    ),
    Exercise(
        id = "u253_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "局面",
        targetPinyin = "júmiàn",
        targetTranslation = "situasi / keadaan",
        correctAnswer = "situasi / keadaan",
        audioToSpeak = "局面",
        pictureOptions = listOf(
            PictureOption("u253_s4_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u253_s4_p1_p1_1", "situasi / keadaan", "", R.drawable.art_tour_travel, true),
            PictureOption("u253_s4_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u253_s4_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u253_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "局",
        targetPinyin = "jú",
        targetTranslation = "babak / biro",
        correctAnswer = "babak / biro",
        audioToSpeak = "局",
        pictureOptions = listOf(
            PictureOption("u253_s4_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u253_s4_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u253_s4_p1_p2_1", "babak / biro", "", R.drawable.art_two_friends, true),
            PictureOption("u253_s4_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u253_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s4_p1_q3_pc1_opt2", "lokal / dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s4_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u253_s4_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u253_s4_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u253_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s4_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u253_s4_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u253_s4_p1_q3_pc2_opt4", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s4_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u253_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s4_p1_q3_1", "局面", "júmiàn", "situasi / keadaan"),
            MatchPairItem("u253_s4_p1_q3_2", "局", "jú", "babak / biro"),
            MatchPairItem("u253_s4_p1_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s4_p1_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situasi / keadaan",
        sentenceWithBlank = "局面 (________)",
        targetHanzi = "局面",
        targetPinyin = "júmiàn",
        correctAnswer = "jumian",
        keyboardKeys = listOf("j", "u", "m", "i", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "局面"
    ),
    Exercise(
        id = "u253_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "babak / biro",
        sentenceWithBlank = "局 (________)",
        targetHanzi = "局",
        targetPinyin = "jú",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "局"
    ),
    Exercise(
        id = "u253_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 大家 努力 终于 打开 了 新 局面",
        targetPinyin = "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn",
        targetTranslation = "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.",
        options = listOf(
            "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.",
        audioToSpeak = "经过大家努力终于打开了新局面。"
    ),
    Exercise(
        id = "u253_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭 后 爸爸 和我 下了 两 局 象棋",
        targetPinyin = "Wǎnfàn hòu bàba héwǒ xiàle liǎng jú xiàngqí",
        targetTranslation = "Setelah makan malam, Ayah dan saya bermain dua babak catur Tiongkok.",
        options = listOf(
            "Setelah makan malam, Ayah dan saya bermain dua babak catur Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah makan malam, Ayah dan saya bermain dua babak catur Tiongkok.",
        audioToSpeak = "晚饭后爸爸和我下了两局象棋。"
    ),
    Exercise(
        id = "u253_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 大家 努力 终于 打开 了 新 局面",
        targetPinyin = "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn",
        targetTranslation = "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.",
        sentenceWithBlank = "Berkat usaha semua orang, akhirnya terbuka ________ baru yang cerah.",
        options = listOf("wilayah perairan laut", "situasi", "wilayah", "lokal"),
        correctAnswer = "situasi",
        audioToSpeak = "经过大家努力终于打开了新局面。"
    ),
    Exercise(
        id = "u253_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.",
        targetHanzi = "经过 大家 努力 终于 打开 了 新 局面",
        targetPinyin = "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn",
        wordChips = listOf("新:xīn", "大家:dàjiā", "了:le", "经过:Jīngguò", "局面:júmiàn", "终于:zhōngyú", "努力:nǔlì", "打开:dǎkāi"),
        correctAnswer = "经过,大家,努力,终于,打开,了,新,局面",
        illustrationRes = 0,
        audioToSpeak = "经过大家努力终于打开了新局面。"
    ),
    Exercise(
        id = "u253_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah makan malam, Ayah dan saya bermain dua babak catur Tiongkok.",
        targetHanzi = "晚饭 后 爸爸 和我 下了 两 局 象棋",
        targetPinyin = "Wǎnfàn hòu bàba héwǒ xiàle liǎng jú xiàngqí",
        wordChips = listOf("晚饭:Wǎnfàn", "爸爸:bàba", "象棋:xiàngqí", "下了:xiàle", "两:liǎng", "和我:héwǒ", "局:jú", "后:hòu"),
        correctAnswer = "晚饭,后,爸爸,和我,下了,两,局,象棋",
        audioToSpeak = "晚饭后爸爸和我下了两局象棋。"
    )
)

val bab253Stage4Part2Exercises = listOf(
    Exercise(
        id = "u253_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "局",
        targetPinyin = "jú",
        targetTranslation = "babak / biro",
        correctAnswer = "babak / biro",
        audioToSpeak = "局",
        pictureOptions = listOf(
            PictureOption("u253_s4_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u253_s4_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u253_s4_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u253_s4_p2_p1_1", "babak / biro", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u253_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主角",
        targetPinyin = "zhǔjué",
        targetTranslation = "tokoh utama",
        correctAnswer = "tokoh utama",
        audioToSpeak = "主角",
        pictureOptions = listOf(
            PictureOption("u253_s4_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u253_s4_p2_p2_1", "tokoh utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u253_s4_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u253_s4_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u253_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s4_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u253_s4_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u253_s4_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u253_s4_p2_q3_pc1_opt1", "lokal / dalam negeri", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u253_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s4_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u253_s4_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u253_s4_p2_q3_pc2_opt1", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s4_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u253_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s4_p2_q3_1", "局", "jú", "babak / biro"),
            MatchPairItem("u253_s4_p2_q3_2", "主角", "zhǔjué", "tokoh utama"),
            MatchPairItem("u253_s4_p2_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s4_p2_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "babak / biro",
        sentenceWithBlank = "局 (________)",
        targetHanzi = "局",
        targetPinyin = "jú",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "局"
    ),
    Exercise(
        id = "u253_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tokoh utama",
        sentenceWithBlank = "主角 (________)",
        targetHanzi = "主角",
        targetPinyin = "zhǔjué",
        correctAnswer = "zhujue",
        keyboardKeys = listOf("z", "h", "u", "j", "e", "a", "i", "o", "b", "d", "g", "l"),
        audioToSpeak = "主角"
    ),
    Exercise(
        id = "u253_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 电影 的 主角 演技 非常 自然 感人",
        targetPinyin = "Zhèbù diànyǐng de zhǔjué yǎnjì fēicháng zìrán gǎnrén",
        targetTranslation = "Akting tokoh utama film ini sangat alami dan menyentuh.",
        options = listOf(
            "Akting tokoh utama film ini sangat alami dan menyentuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akting tokoh utama film ini sangat alami dan menyentuh.",
        audioToSpeak = "这部电影的主角演技非常自然感人。"
    ),
    Exercise(
        id = "u253_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 是你 生日 你 就是 派对 的 主角",
        targetPinyin = "Jīntiān shìnǐ shēngrì nǐ jiùshì pàiduì de zhǔjué",
        targetTranslation = "Hari ini ulang tahunmu, kamulah bintang utama pestanya.",
        options = listOf(
            "Hari ini ulang tahunmu, kamulah bintang utama pestanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini ulang tahunmu, kamulah bintang utama pestanya.",
        audioToSpeak = "今天是你生日你就是派对的主角。"
    ),
    Exercise(
        id = "u253_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这部 电影 的 主角 演技 非常 自然 感人",
        targetPinyin = "Zhèbù diànyǐng de zhǔjué yǎnjì fēicháng zìrán gǎnrén",
        targetTranslation = "Akting tokoh utama film ini sangat alami dan menyentuh.",
        sentenceWithBlank = "Arti dari 「局」 adalah ________.",
        options = listOf("babak", "wilayah", "lokal", "wilayah perairan laut"),
        correctAnswer = "babak",
        audioToSpeak = "这部电影的主角演技非常自然感人。"
    ),
    Exercise(
        id = "u253_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akting tokoh utama film ini sangat alami dan menyentuh.",
        targetHanzi = "这部 电影 的 主角 演技 非常 自然 感人",
        targetPinyin = "Zhèbù diànyǐng de zhǔjué yǎnjì fēicháng zìrán gǎnrén",
        wordChips = listOf("主角:zhǔjué", "演技:yǎnjì", "非常:fēicháng", "的:de", "感人:gǎnrén", "自然:zìrán", "电影:diànyǐng", "这部:Zhèbù"),
        correctAnswer = "这部,电影,的,主角,演技,非常,自然,感人",
        illustrationRes = 0,
        audioToSpeak = "这部电影的主角演技非常自然感人。"
    ),
    Exercise(
        id = "u253_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini ulang tahunmu, kamulah bintang utama pestanya.",
        targetHanzi = "今天 是你 生日 你 就是 派对 的 主角",
        targetPinyin = "Jīntiān shìnǐ shēngrì nǐ jiùshì pàiduì de zhǔjué",
        wordChips = listOf("主角:zhǔjué", "是你:shìnǐ", "就是:jiùshì", "的:de", "派对:pàiduì", "生日:shēngrì", "你:nǐ", "今天:Jīntiān"),
        correctAnswer = "今天,是你,生日,你,就是,派对,的,主角",
        audioToSpeak = "今天是你生日你就是派对的主角。"
    )
)
