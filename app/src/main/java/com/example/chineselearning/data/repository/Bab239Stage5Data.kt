package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 239 - Stage 5: Dari Luar, Pinggiran Kota & Keponakan
 * Kosakata: 外来 (wàilái), 郊外 (jiāowài), 外甥 (wàisheng)
 */

val bab239Stage5Part1Exercises = listOf(
    Exercise(
        id = "u239_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我们开车去郊外露营野餐",
        targetPinyin = "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān",
        targetTranslation = "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.",
        dialogueSpeakerText = "小区规定外来车辆需要登记进入",
        dialogueSpeakerPinyin = "Xiǎoqū guīdìng wàilái chēliàng xūyào dēngjì jìnrù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("露营:lùyíng", "野餐:yěcān", "周末:Zhōumò", "郊外:jiāowài", "我们:wǒmen", "开车:kāichē", "去:qù"),
        correctAnswer = "周末,我们,开车,去,郊外,露营,野餐",
        audioToSpeak = "周末我们开车去郊外露营野餐。"
    ),
    Exercise(
        id = "u239_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小区规定外来车辆需要登记进入",
        targetPinyin = "Xiǎoqū guīdìng wàilái chēliàng xūyào dēngjì jìnrù",
        targetTranslation = "Aturan kompleks mewajibkan kendaraan dari luar mendaftar saat masuk.",
        dialogueSpeakerText = "周末我们开车去郊外露营野餐",
        dialogueSpeakerPinyin = "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("需要:xūyào", "规定:guīdìng", "外来:wàilái", "进入:jìnrù", "小区:Xiǎoqū", "车辆:chēliàng", "登记:dēngjì"),
        correctAnswer = "小区,规定,外来,车辆,需要,登记,进入",
        audioToSpeak = "小区规定外来车辆需要登记进入。"
    ),
    Exercise(
        id = "u239_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我们开车去郊外露营野餐",
        targetPinyin = "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān",
        targetTranslation = "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.",
        sentenceWithBlank = "____ 我们 开车 去 郊外 露营 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "野餐:yěcān", "露营:lùyíng", "郊外:jiāowài"),
        correctAnswer = "周末,野餐",
        audioToSpeak = "周末我们开车去郊外露营野餐。"
    ),
    Exercise(
        id = "u239_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小区规定外来车辆需要登记进入",
        targetPinyin = "Xiǎoqū guīdìng wàilái chēliàng xūyào dēngjì jìnrù",
        targetTranslation = "Aturan kompleks mewajibkan kendaraan dari luar mendaftar saat masuk.",
        sentenceWithBlank = "____ 规定 外来 车辆 需要 登记 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小区:Xiǎoqū", "进入:jìnrù", "需要:xūyào", "规定:guīdìng"),
        correctAnswer = "小区,进入",
        audioToSpeak = "小区规定外来车辆需要登记进入。"
    ),
    Exercise(
        id = "u239_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外来",
        targetPinyin = "wàilái",
        targetTranslation = "dari luar / asing",
        correctAnswer = "dari luar / asing",
        audioToSpeak = "外来",
        pictureOptions = listOf(
            PictureOption("u239_s5_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u239_s5_p1_p1_1", "dari luar / asing", "", R.drawable.art_pos_out, true),
            PictureOption("u239_s5_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u239_s5_p1_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u239_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "郊外",
        targetPinyin = "jiāowài",
        targetTranslation = "pinggiran kota",
        correctAnswer = "pinggiran kota",
        audioToSpeak = "郊外",
        pictureOptions = listOf(
            PictureOption("u239_s5_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u239_s5_p1_p2_1", "pinggiran kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u239_s5_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u239_s5_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u239_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s5_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u239_s5_p1_q3_pc1_opt1", "perdagangan", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s5_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u239_s5_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u239_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s5_p1_q3_pc2_opt2", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s5_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u239_s5_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u239_s5_p1_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u239_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s5_p1_q3_1", "外来", "wàilái", "dari luar / asing"),
            MatchPairItem("u239_s5_p1_q3_2", "郊外", "jiāowài", "pinggiran kota"),
            MatchPairItem("u239_s5_p1_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s5_p1_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dari luar / asing",
        sentenceWithBlank = "外来 (________)",
        targetHanzi = "外来",
        targetPinyin = "wàilái",
        correctAnswer = "wailai",
        keyboardKeys = listOf("w", "a", "i", "l", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "外来"
    ),
    Exercise(
        id = "u239_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinggiran kota",
        sentenceWithBlank = "郊外 (________)",
        targetHanzi = "郊外",
        targetPinyin = "jiāowài",
        correctAnswer = "jiaowai",
        keyboardKeys = listOf("j", "i", "a", "o", "w", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "郊外"
    ),
    Exercise(
        id = "u239_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 开车 去 郊外 露营 野餐",
        targetPinyin = "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān",
        targetTranslation = "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.",
        options = listOf(
            "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.",
        audioToSpeak = "周末我们开车去郊外露营野餐。"
    ),
    Exercise(
        id = "u239_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 规定 外来 车辆 需要 登记 进入",
        targetPinyin = "Xiǎoqū guīdìng wàilái chēliàng xūyào dēngjì jìnrù",
        targetTranslation = "Aturan kompleks mewajibkan kendaraan dari luar mendaftar saat masuk.",
        options = listOf(
            "Aturan kompleks mewajibkan kendaraan dari luar mendaftar saat masuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aturan kompleks mewajibkan kendaraan dari luar mendaftar saat masuk.",
        audioToSpeak = "小区规定外来车辆需要登记进入。"
    ),
    Exercise(
        id = "u239_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我们 开车 去 郊外 露营 野餐",
        targetPinyin = "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān",
        targetTranslation = "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.",
        sentenceWithBlank = "Arti dari 「外来」 adalah ________.",
        options = listOf("dari luar", "merek dagang", "pengeluaran", "perdagangan"),
        correctAnswer = "dari luar",
        audioToSpeak = "周末我们开车去郊外露营野餐。"
    ),
    Exercise(
        id = "u239_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.",
        targetHanzi = "周末 我们 开车 去 郊外 露营 野餐",
        targetPinyin = "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān",
        wordChips = listOf("露营:lùyíng", "野餐:yěcān", "周末:Zhōumò", "郊外:jiāowài", "我们:wǒmen", "开车:kāichē", "去:qù"),
        correctAnswer = "周末,我们,开车,去,郊外,露营,野餐",
        illustrationRes = 0,
        audioToSpeak = "周末我们开车去郊外露营野餐。"
    ),
    Exercise(
        id = "u239_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Aturan kompleks mewajibkan kendaraan dari luar mendaftar saat masuk.",
        targetHanzi = "小区 规定 外来 车辆 需要 登记 进入",
        targetPinyin = "Xiǎoqū guīdìng wàilái chēliàng xūyào dēngjì jìnrù",
        wordChips = listOf("需要:xūyào", "规定:guīdìng", "外来:wàilái", "进入:jìnrù", "小区:Xiǎoqū", "车辆:chēliàng", "登记:dēngjì"),
        correctAnswer = "小区,规定,外来,车辆,需要,登记,进入",
        audioToSpeak = "小区规定外来车辆需要登记进入。"
    )
)

val bab239Stage5Part2Exercises = listOf(
    Exercise(
        id = "u239_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "郊外",
        targetPinyin = "jiāowài",
        targetTranslation = "pinggiran kota",
        correctAnswer = "pinggiran kota",
        audioToSpeak = "郊外",
        pictureOptions = listOf(
            PictureOption("u239_s5_p2_p1_1", "pinggiran kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u239_s5_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u239_s5_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u239_s5_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u239_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外甥",
        targetPinyin = "wàisheng",
        targetTranslation = "keponakan laki-laki",
        correctAnswer = "keponakan laki-laki",
        audioToSpeak = "外甥",
        pictureOptions = listOf(
            PictureOption("u239_s5_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u239_s5_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u239_s5_p2_p2_1", "keponakan laki-laki", "", R.drawable.art_work_gentleman, true),
            PictureOption("u239_s5_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u239_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s5_p2_q3_pc1_opt2", "perdagangan", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s5_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u239_s5_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u239_s5_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u239_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s5_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u239_s5_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u239_s5_p2_q3_pc2_opt4", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s5_p2_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u239_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s5_p2_q3_1", "郊外", "jiāowài", "pinggiran kota"),
            MatchPairItem("u239_s5_p2_q3_2", "外甥", "wàisheng", "keponakan laki-laki"),
            MatchPairItem("u239_s5_p2_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s5_p2_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinggiran kota",
        sentenceWithBlank = "郊外 (________)",
        targetHanzi = "郊外",
        targetPinyin = "jiāowài",
        correctAnswer = "jiaowai",
        keyboardKeys = listOf("j", "i", "a", "o", "w", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "郊外"
    ),
    Exercise(
        id = "u239_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keponakan laki-laki",
        sentenceWithBlank = "外甥 (________)",
        targetHanzi = "外甥",
        targetPinyin = "wàisheng",
        correctAnswer = "waisheng",
        keyboardKeys = listOf("w", "a", "i", "s", "h", "e", "n", "g", "o", "u", "b", "d"),
        audioToSpeak = "外甥"
    ),
    Exercise(
        id = "u239_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 小 外甥 今年 刚 上 小学",
        targetPinyin = "Wǒ de xiǎo wàisheng jīnnián gāng shàng xiǎoxué",
        targetTranslation = "Keponakan laki-laki saya tahun ini baru masuk sekolah dasar.",
        options = listOf(
            "Keponakan laki-laki saya tahun ini baru masuk sekolah dasar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keponakan laki-laki saya tahun ini baru masuk sekolah dasar.",
        audioToSpeak = "我的小外甥今年刚上小学。"
    ),
    Exercise(
        id = "u239_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "郊外 的 空气 比 市中心 清新 多了",
        targetPinyin = "Jiāowài de kōngqì bǐ shìzhōngxīn qīngxīn duōle",
        targetTranslation = "Udara di pinggiran kota jauh lebih segar daripada pusat kota.",
        options = listOf(
            "Udara di pinggiran kota jauh lebih segar daripada pusat kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Udara di pinggiran kota jauh lebih segar daripada pusat kota.",
        audioToSpeak = "郊外的空气比市中心清新多了。"
    ),
    Exercise(
        id = "u239_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 的 小 外甥 今年 刚 上 小学",
        targetPinyin = "Wǒ de xiǎo wàisheng jīnnián gāng shàng xiǎoxué",
        targetTranslation = "Keponakan laki-laki saya tahun ini baru masuk sekolah dasar.",
        sentenceWithBlank = "Arti dari 「郊外」 adalah ________.",
        options = listOf("merek dagang", "perdagangan", "pinggiran kota", "pengeluaran"),
        correctAnswer = "pinggiran kota",
        audioToSpeak = "我的小外甥今年刚上小学。"
    ),
    Exercise(
        id = "u239_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keponakan laki-laki saya tahun ini baru masuk sekolah dasar.",
        targetHanzi = "我 的 小 外甥 今年 刚 上 小学",
        targetPinyin = "Wǒ de xiǎo wàisheng jīnnián gāng shàng xiǎoxué",
        wordChips = listOf("的:de", "小:xiǎo", "刚:gāng", "上:shàng", "小学:xiǎoxué", "我:Wǒ", "今年:jīnnián", "外甥:wàisheng"),
        correctAnswer = "我,的,小,外甥,今年,刚,上,小学",
        illustrationRes = 0,
        audioToSpeak = "我的小外甥今年刚上小学。"
    ),
    Exercise(
        id = "u239_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Udara di pinggiran kota jauh lebih segar daripada pusat kota.",
        targetHanzi = "郊外 的 空气 比 市中心 清新 多了",
        targetPinyin = "Jiāowài de kōngqì bǐ shìzhōngxīn qīngxīn duōle",
        wordChips = listOf("的:de", "比:bǐ", "市中心:shìzhōngxīn", "多了:duōle", "清新:qīngxīn", "空气:kōngqì", "郊外:Jiāowài"),
        correctAnswer = "郊外,的,空气,比,市中心,清新,多了",
        audioToSpeak = "郊外的空气比市中心清新多了。"
    )
)
