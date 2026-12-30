package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 52 - Stage 2: Memisahkan, Selesai & Menjumpai Kendala
 * Kosakata: 分开 (fēnkāi), 结束 (jiéshù), 遇到 (yùdào)
 */

val bab52Stage2Part1Exercises = listOf(
    Exercise(
        id = "u52_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "垃圾要分类分开投放",
        targetPinyin = "Lājī yào fēnlèi fēnkāi tóufàng",
        targetTranslation = "Sampah harus dipilah dan dibuang terpisah.",
        dialogueSpeakerText = "会议五点准时结束了",
        dialogueSpeakerPinyin = "Huìyì wǔdiǎn zhǔnshí jiéshù le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:yào", "分类:fēnlèi", "垃圾:Lājī", "分开:fēnkāi", "投放:tóufàng"),
        correctAnswer = "垃圾,要,分类,分开,投放",
        audioToSpeak = "垃圾要分类分开投放。"
    ),
    Exercise(
        id = "u52_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "会议五点准时结束了",
        targetPinyin = "Huìyì wǔdiǎn zhǔnshí jiéshù le",
        targetTranslation = "Rapat berakhir tepat pukul lima.",
        dialogueSpeakerText = "垃圾要分类分开投放",
        dialogueSpeakerPinyin = "Lājī yào fēnlèi fēnkāi tóufàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("准时:zhǔnshí", "五点:wǔdiǎn", "会议:Huìyì", "了:le", "结束:jiéshù"),
        correctAnswer = "会议,五点,准时,结束,了",
        audioToSpeak = "会议五点准时结束了。"
    ),
    Exercise(
        id = "u52_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "垃圾要分类分开投放",
        targetPinyin = "Lājī yào fēnlèi fēnkāi tóufàng",
        targetTranslation = "Sampah harus dipilah dan dibuang terpisah.",
        sentenceWithBlank = "____ 要 分类 分开 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("垃圾:Lājī", "投放:tóufàng", "要:yào", "分类:fēnlèi"),
        correctAnswer = "垃圾,投放",
        audioToSpeak = "垃圾要分类分开投放。"
    ),
    Exercise(
        id = "u52_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "会议五点准时结束了",
        targetPinyin = "Huìyì wǔdiǎn zhǔnshí jiéshù le",
        targetTranslation = "Rapat berakhir tepat pukul lima.",
        sentenceWithBlank = "____ 五点 准时 结束 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("会议:Huìyì", "了:le", "准时:zhǔnshí", "五点:wǔdiǎn"),
        correctAnswer = "会议,了",
        audioToSpeak = "会议五点准时结束了。"
    ),
    Exercise(
        id = "u52_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分开",
        targetPinyin = "fēnkāi",
        targetTranslation = "memisahkan / berpisah",
        correctAnswer = "memisahkan / berpisah",
        audioToSpeak = "分开",
        pictureOptions = listOf(
            PictureOption("u52_s2_p1_p1_1", "memisahkan / berpisah", "", R.drawable.art_nature_flower, true),
            PictureOption("u52_s2_p1_p1_4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u52_s2_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u52_s2_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u52_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结束",
        targetPinyin = "jiéshù",
        targetTranslation = "selesai / berakhir",
        correctAnswer = "selesai / berakhir",
        audioToSpeak = "结束",
        pictureOptions = listOf(
            PictureOption("u52_s2_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u52_s2_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u52_s2_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u52_s2_p1_p2_1", "selesai / berakhir", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u52_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s2_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u52_s2_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u52_s2_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u52_s2_p1_q3_pc1_opt4", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u52_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s2_p1_q3_pc2_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u52_s2_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u52_s2_p1_q3_pc2_opt1", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s2_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u52_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p1_q3_1", "分开", "fēnkāi", "memisahkan / berpisah"),
            MatchPairItem("u52_s2_p1_q3_2", "结束", "jiéshù", "selesai / berakhir"),
            MatchPairItem("u52_s2_p1_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s2_p1_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memisahkan / berpisah",
        sentenceWithBlank = "分开 (________)",
        targetHanzi = "分开",
        targetPinyin = "fēnkāi",
        correctAnswer = "fenkai",
        keyboardKeys = listOf("f", "e", "n", "k", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "分开"
    ),
    Exercise(
        id = "u52_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selesai / berakhir",
        sentenceWithBlank = "结束 (________)",
        targetHanzi = "结束",
        targetPinyin = "jiéshù",
        correctAnswer = "jieshu",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "u", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "结束"
    ),
    Exercise(
        id = "u52_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "垃圾 要 分类 分开 投放",
        targetPinyin = "Lājī yào fēnlèi fēnkāi tóufàng",
        targetTranslation = "Sampah harus dipilah dan dibuang terpisah.",
        options = listOf(
            "Sampah harus dipilah dan dibuang terpisah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sampah harus dipilah dan dibuang terpisah.",
        audioToSpeak = "垃圾要分类分开投放。"
    ),
    Exercise(
        id = "u52_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 五点 准时 结束 了",
        targetPinyin = "Huìyì wǔdiǎn zhǔnshí jiéshù le",
        targetTranslation = "Rapat berakhir tepat pukul lima.",
        options = listOf(
            "Rapat berakhir tepat pukul lima.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rapat berakhir tepat pukul lima.",
        audioToSpeak = "会议五点准时结束了。"
    ),
    Exercise(
        id = "u52_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "垃圾 要 分类 分开 投放",
        targetPinyin = "Lājī yào fēnlèi fēnkāi tóufàng",
        targetTranslation = "Sampah harus dipilah dan dibuang terpisah.",
        sentenceWithBlank = "Arti dari 「分开」 adalah ________.",
        options = listOf("memisahkan", "berubah menjadi", "partikel disposisi bǎ", "oleh (penanda pasif)"),
        correctAnswer = "memisahkan",
        audioToSpeak = "垃圾要分类分开投放。"
    ),
    Exercise(
        id = "u52_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sampah harus dipilah dan dibuang terpisah.",
        targetHanzi = "垃圾 要 分类 分开 投放",
        targetPinyin = "Lājī yào fēnlèi fēnkāi tóufàng",
        wordChips = listOf("要:yào", "分类:fēnlèi", "垃圾:Lājī", "分开:fēnkāi", "投放:tóufàng"),
        correctAnswer = "垃圾,要,分类,分开,投放",
        illustrationRes = 0,
        audioToSpeak = "垃圾要分类分开投放。"
    ),
    Exercise(
        id = "u52_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rapat berakhir tepat pukul lima.",
        targetHanzi = "会议 五点 准时 结束 了",
        targetPinyin = "Huìyì wǔdiǎn zhǔnshí jiéshù le",
        wordChips = listOf("准时:zhǔnshí", "五点:wǔdiǎn", "会议:Huìyì", "了:le", "结束:jiéshù"),
        correctAnswer = "会议,五点,准时,结束,了",
        audioToSpeak = "会议五点准时结束了。"
    )
)

val bab52Stage2Part2Exercises = listOf(
    Exercise(
        id = "u52_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结束",
        targetPinyin = "jiéshù",
        targetTranslation = "selesai / berakhir",
        correctAnswer = "selesai / berakhir",
        audioToSpeak = "结束",
        pictureOptions = listOf(
            PictureOption("u52_s2_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u52_s2_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u52_s2_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u52_s2_p2_p1_1", "selesai / berakhir", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u52_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遇到",
        targetPinyin = "yùdào",
        targetTranslation = "menjumpai / menghadapi",
        correctAnswer = "menjumpai / menghadapi",
        audioToSpeak = "遇到",
        pictureOptions = listOf(
            PictureOption("u52_s2_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u52_s2_p2_p2_1", "menjumpai / menghadapi", "", R.drawable.art_pos_front, true),
            PictureOption("u52_s2_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u52_s2_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u52_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s2_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u52_s2_p2_q3_pc1_opt2", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s2_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s2_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u52_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s2_p2_q3_pc2_opt3", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s2_p2_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u52_s2_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u52_s2_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u52_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p2_q3_1", "结束", "jiéshù", "selesai / berakhir"),
            MatchPairItem("u52_s2_p2_q3_2", "遇到", "yùdào", "menjumpai / menghadapi"),
            MatchPairItem("u52_s2_p2_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s2_p2_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selesai / berakhir",
        sentenceWithBlank = "结束 (________)",
        targetHanzi = "结束",
        targetPinyin = "jiéshù",
        correctAnswer = "jieshu",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "u", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "结束"
    ),
    Exercise(
        id = "u52_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjumpai / menghadapi",
        sentenceWithBlank = "遇到 (________)",
        targetHanzi = "遇到",
        targetPinyin = "yùdào",
        correctAnswer = "yudao",
        keyboardKeys = listOf("y", "u", "d", "a", "o", "e", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "遇到"
    ),
    Exercise(
        id = "u52_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "洗衣服 时深色 和浅色 衣物最好 分开洗 以免串色",
        targetPinyin = "Xǐyīfu shíshēnsè héqiǎnsè yīwùzuìhǎo fēnkāixǐ yǐmiǎnchuànsè",
        targetTranslation = "Saat mencuci pakaian, warna gelap dan terang sebaiknya dipisahkan agar tidak luntur.",
        options = listOf(
            "Saat mencuci pakaian, warna gelap dan terang sebaiknya dipisahkan agar tidak luntur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mencuci pakaian, warna gelap dan terang sebaiknya dipisahkan agar tidak luntur.",
        audioToSpeak = "洗衣服时深色和浅色衣物最好分开洗以免串色。"
    ),
    Exercise(
        id = "u52_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论遇到 多大的 挑战我们 都要保持 信心积极 面对",
        targetPinyin = "Wúlùnyùdào duōdàde tiǎozhànwǒmen dōuyàobǎochí xìnxīnjījí miànduì",
        targetTranslation = "Sebesar apa pun tantangan yang ditemui, kita harus tetap percaya diri menghadapinya.",
        options = listOf(
            "Sebesar apa pun tantangan yang ditemui, kita harus tetap percaya diri menghadapinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebesar apa pun tantangan yang ditemui, kita harus tetap percaya diri menghadapinya.",
        audioToSpeak = "无论遇到多大的挑战我们都要保持信心积极面对。"
    ),
    Exercise(
        id = "u52_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "洗衣服 时深色 和浅色 衣物最好 分开洗 以免串色",
        targetPinyin = "Xǐyīfu shíshēnsè héqiǎnsè yīwùzuìhǎo fēnkāixǐ yǐmiǎnchuànsè",
        targetTranslation = "Saat mencuci pakaian, warna gelap dan terang sebaiknya dipisahkan agar tidak luntur.",
        sentenceWithBlank = "Arti dari 「结束」 adalah ________.",
        options = listOf("oleh (penanda pasif)", "berubah menjadi", "selesai", "partikel disposisi bǎ"),
        correctAnswer = "selesai",
        audioToSpeak = "洗衣服时深色和浅色衣物最好分开洗以免串色。"
    ),
    Exercise(
        id = "u52_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mencuci pakaian, warna gelap dan terang sebaiknya dipisahkan agar tidak luntur.",
        targetHanzi = "洗衣服 时深色 和浅色 衣物最好 分开洗 以免串色",
        targetPinyin = "Xǐyīfu shíshēnsè héqiǎnsè yīwùzuìhǎo fēnkāixǐ yǐmiǎnchuànsè",
        wordChips = listOf("以免串色:yǐmiǎnchuànsè", "衣物最好:yīwùzuìhǎo", "洗衣服:Xǐyīfu", "和浅色:héqiǎnsè", "时深色:shíshēnsè", "分开洗:fēnkāixǐ"),
        correctAnswer = "洗衣服,时深色,和浅色,衣物最好,分开洗,以免串色",
        illustrationRes = 0,
        audioToSpeak = "洗衣服时深色和浅色衣物最好分开洗以免串色。"
    ),
    Exercise(
        id = "u52_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebesar apa pun tantangan yang ditemui, kita harus tetap percaya diri menghadapinya.",
        targetHanzi = "无论遇到 多大的 挑战我们 都要保持 信心积极 面对",
        targetPinyin = "Wúlùnyùdào duōdàde tiǎozhànwǒmen dōuyàobǎochí xìnxīnjījí miànduì",
        wordChips = listOf("无论遇到:Wúlùnyùdào", "多大的:duōdàde", "挑战我们:tiǎozhànwǒmen", "信心积极:xìnxīnjījí", "面对:miànduì", "都要保持:dōuyàobǎochí"),
        correctAnswer = "无论遇到,多大的,挑战我们,都要保持,信心积极,面对",
        audioToSpeak = "无论遇到多大的挑战我们都要保持信心积极面对。"
    )
)
