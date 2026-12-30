package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 250 - Stage 4: Pasukan, Tentara & Jenderal
 * Kosakata: 部队 (bùduì), 军队 (jūnduì), 将军 (jiāngjūn)
 */

val bab250Stage4Part1Exercises = listOf(
    Exercise(
        id = "u250_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "洪水来临时救援部队第一时间赶到",
        targetPinyin = "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào",
        targetTranslation = "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.",
        dialogueSpeakerText = "这支纪律严明的军队守护着边境安全",
        dialogueSpeakerPinyin = "Zhèzhī jìlǜ yánmíngde jūnduì shǒuhù zhe biānjìng ānquán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("第一时间:dìyīshíjiān", "来临:láilín", "救援:jiùyuán", "部队:bùduì", "赶到:gǎndào", "时:shí", "洪水:Hóngshuǐ"),
        correctAnswer = "洪水,来临,时,救援,部队,第一时间,赶到",
        audioToSpeak = "洪水来临时救援部队第一时间赶到。"
    ),
    Exercise(
        id = "u250_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这支纪律严明的军队守护着边境安全",
        targetPinyin = "Zhèzhī jìlǜ yánmíngde jūnduì shǒuhù zhe biānjìng ānquán",
        targetTranslation = "Tentara yang berdisiplin tinggi ini menjaga keamanan perbatasan.",
        dialogueSpeakerText = "洪水来临时救援部队第一时间赶到",
        dialogueSpeakerPinyin = "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("安全:ānquán", "军队:jūnduì", "这支:Zhèzhī", "边境:biānjìng", "守护:shǒuhù", "纪律:jìlǜ", "严明的:yánmíngde", "着:zhe"),
        correctAnswer = "这支,纪律,严明的,军队,守护,着,边境,安全",
        audioToSpeak = "这支纪律严明的军队守护着边境安全。"
    ),
    Exercise(
        id = "u250_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "洪水来临时救援部队第一时间赶到",
        targetPinyin = "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào",
        targetTranslation = "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.",
        sentenceWithBlank = "____ 来临 时 救援 部队 第一时间 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("洪水:Hóngshuǐ", "赶到:gǎndào", "第一时间:dìyīshíjiān", "来临:láilín"),
        correctAnswer = "洪水,赶到",
        audioToSpeak = "洪水来临时救援部队第一时间赶到。"
    ),
    Exercise(
        id = "u250_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这支纪律严明的军队守护着边境安全",
        targetPinyin = "Zhèzhī jìlǜ yánmíngde jūnduì shǒuhù zhe biānjìng ānquán",
        targetTranslation = "Tentara yang berdisiplin tinggi ini menjaga keamanan perbatasan.",
        sentenceWithBlank = "____ 纪律 严明的 军队 守护 着 边境 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这支:Zhèzhī", "安全:ānquán", "军队:jūnduì", "边境:biānjìng"),
        correctAnswer = "这支,安全",
        audioToSpeak = "这支纪律严明的军队守护着边境安全。"
    ),
    Exercise(
        id = "u250_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部队",
        targetPinyin = "bùduì",
        targetTranslation = "pasukan / kesatuan",
        correctAnswer = "pasukan / kesatuan",
        audioToSpeak = "部队",
        pictureOptions = listOf(
            PictureOption("u250_s4_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u250_s4_p1_p1_1", "pasukan / kesatuan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u250_s4_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u250_s4_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u250_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "军队",
        targetPinyin = "jūnduì",
        targetTranslation = "tentara / militer",
        correctAnswer = "tentara / militer",
        audioToSpeak = "军队",
        pictureOptions = listOf(
            PictureOption("u250_s4_p1_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u250_s4_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u250_s4_p1_p2_1", "tentara / militer", "", R.drawable.art_law_police_station, true),
            PictureOption("u250_s4_p1_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u250_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s4_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u250_s4_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u250_s4_p1_q3_pc1_opt2", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s4_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u250_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s4_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u250_s4_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u250_s4_p1_q3_pc2_opt3", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s4_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u250_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s4_p1_q3_1", "部队", "bùduì", "pasukan / kesatuan"),
            MatchPairItem("u250_s4_p1_q3_2", "军队", "jūnduì", "tentara / militer"),
            MatchPairItem("u250_s4_p1_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s4_p1_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasukan / kesatuan",
        sentenceWithBlank = "部队 (________)",
        targetHanzi = "部队",
        targetPinyin = "bùduì",
        correctAnswer = "budui",
        keyboardKeys = listOf("b", "u", "d", "i", "a", "e", "o", "g", "h", "j", "l", "m"),
        audioToSpeak = "部队"
    ),
    Exercise(
        id = "u250_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentara / militer",
        sentenceWithBlank = "军队 (________)",
        targetHanzi = "军队",
        targetPinyin = "jūnduì",
        correctAnswer = "jundui",
        keyboardKeys = listOf("j", "u", "n", "d", "i", "a", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "军队"
    ),
    Exercise(
        id = "u250_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "洪水 来临 时 救援 部队 第一时间 赶到",
        targetPinyin = "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào",
        targetTranslation = "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.",
        options = listOf(
            "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.",
        audioToSpeak = "洪水来临时救援部队第一时间赶到。"
    ),
    Exercise(
        id = "u250_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这支 纪律 严明的 军队 守护 着 边境 安全",
        targetPinyin = "Zhèzhī jìlǜ yánmíngde jūnduì shǒuhù zhe biānjìng ānquán",
        targetTranslation = "Tentara yang berdisiplin tinggi ini menjaga keamanan perbatasan.",
        options = listOf(
            "Tentara yang berdisiplin tinggi ini menjaga keamanan perbatasan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tentara yang berdisiplin tinggi ini menjaga keamanan perbatasan.",
        audioToSpeak = "这支纪律严明的军队守护着边境安全。"
    ),
    Exercise(
        id = "u250_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "洪水 来临 时 救援 部队 第一时间 赶到",
        targetPinyin = "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào",
        targetTranslation = "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.",
        sentenceWithBlank = "Saat banjir datang, ________ penyelamat segera tiba pertama kali.",
        options = listOf("perdamaian", "lembut", "harmonis", "pasukan"),
        correctAnswer = "pasukan",
        audioToSpeak = "洪水来临时救援部队第一时间赶到。"
    ),
    Exercise(
        id = "u250_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.",
        targetHanzi = "洪水 来临 时 救援 部队 第一时间 赶到",
        targetPinyin = "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào",
        wordChips = listOf("第一时间:dìyīshíjiān", "来临:láilín", "救援:jiùyuán", "部队:bùduì", "赶到:gǎndào", "时:shí", "洪水:Hóngshuǐ"),
        correctAnswer = "洪水,来临,时,救援,部队,第一时间,赶到",
        illustrationRes = 0,
        audioToSpeak = "洪水来临时救援部队第一时间赶到。"
    ),
    Exercise(
        id = "u250_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tentara yang berdisiplin tinggi ini menjaga keamanan perbatasan.",
        targetHanzi = "这支 纪律 严明的 军队 守护 着 边境 安全",
        targetPinyin = "Zhèzhī jìlǜ yánmíngde jūnduì shǒuhù zhe biānjìng ānquán",
        wordChips = listOf("安全:ānquán", "军队:jūnduì", "这支:Zhèzhī", "边境:biānjìng", "守护:shǒuhù", "纪律:jìlǜ", "严明的:yánmíngde", "着:zhe"),
        correctAnswer = "这支,纪律,严明的,军队,守护,着,边境,安全",
        audioToSpeak = "这支纪律严明的军队守护着边境安全。"
    )
)

val bab250Stage4Part2Exercises = listOf(
    Exercise(
        id = "u250_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "军队",
        targetPinyin = "jūnduì",
        targetTranslation = "tentara / militer",
        correctAnswer = "tentara / militer",
        audioToSpeak = "军队",
        pictureOptions = listOf(
            PictureOption("u250_s4_p2_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u250_s4_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u250_s4_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u250_s4_p2_p1_1", "tentara / militer", "", R.drawable.art_law_police_station, true)
        )
    ),
    Exercise(
        id = "u250_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将军",
        targetPinyin = "jiāngjūn",
        targetTranslation = "jenderal",
        correctAnswer = "jenderal",
        audioToSpeak = "将军",
        pictureOptions = listOf(
            PictureOption("u250_s4_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u250_s4_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u250_s4_p2_p2_1", "jenderal", "", R.drawable.art_law_police_station, true),
            PictureOption("u250_s4_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u250_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s4_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u250_s4_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u250_s4_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u250_s4_p2_q3_pc1_opt3", "perdamaian", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u250_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s4_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u250_s4_p2_q3_pc2_opt4", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s4_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u250_s4_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u250_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s4_p2_q3_1", "军队", "jūnduì", "tentara / militer"),
            MatchPairItem("u250_s4_p2_q3_2", "将军", "jiāngjūn", "jenderal"),
            MatchPairItem("u250_s4_p2_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s4_p2_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentara / militer",
        sentenceWithBlank = "军队 (________)",
        targetHanzi = "军队",
        targetPinyin = "jūnduì",
        correctAnswer = "jundui",
        keyboardKeys = listOf("j", "u", "n", "d", "i", "a", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "军队"
    ),
    Exercise(
        id = "u250_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenderal",
        sentenceWithBlank = "将军 (________)",
        targetHanzi = "将军",
        targetPinyin = "jiāngjūn",
        correctAnswer = "jiangjun",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "u", "e", "o", "b", "d", "h", "l"),
        audioToSpeak = "将军"
    ),
    Exercise(
        id = "u250_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "历史书 里记载 了 这位 古代 将军 的 故事",
        targetPinyin = "Lìshǐshū lǐjìzǎi le zhèwèi gǔdài jiāngjūn de gùshi",
        targetTranslation = "Di buku sejarah tercatat kisah jenderal zaman kuno ini.",
        options = listOf(
            "Di buku sejarah tercatat kisah jenderal zaman kuno ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di buku sejarah tercatat kisah jenderal zaman kuno ini.",
        audioToSpeak = "历史书里记载了这位古代将军的故事。"
    ),
    Exercise(
        id = "u250_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 退伍 前在 部队 锻炼 了 两 年",
        targetPinyin = "Gēge tuìwǔ qiánzài bùduì duànliàn le liǎng nián",
        targetTranslation = "Sebelum selesai dinas, kakak berlatih di kesatuan selama dua tahun.",
        options = listOf(
            "Sebelum selesai dinas, kakak berlatih di kesatuan selama dua tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum selesai dinas, kakak berlatih di kesatuan selama dua tahun.",
        audioToSpeak = "哥哥退伍前在部队锻炼了两年。"
    ),
    Exercise(
        id = "u250_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "历史书 里记载 了 这位 古代 将军 的 故事",
        targetPinyin = "Lìshǐshū lǐjìzǎi le zhèwèi gǔdài jiāngjūn de gùshi",
        targetTranslation = "Di buku sejarah tercatat kisah jenderal zaman kuno ini.",
        sentenceWithBlank = "Arti dari 「军队」 adalah ________.",
        options = listOf("harmonis", "tentara", "lembut", "perdamaian"),
        correctAnswer = "tentara",
        audioToSpeak = "历史书里记载了这位古代将军的故事。"
    ),
    Exercise(
        id = "u250_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di buku sejarah tercatat kisah jenderal zaman kuno ini.",
        targetHanzi = "历史书 里记载 了 这位 古代 将军 的 故事",
        targetPinyin = "Lìshǐshū lǐjìzǎi le zhèwèi gǔdài jiāngjūn de gùshi",
        wordChips = listOf("的:de", "历史书:Lìshǐshū", "将军:jiāngjūn", "故事:gùshi", "了:le", "古代:gǔdài", "这位:zhèwèi", "里记载:lǐjìzǎi"),
        correctAnswer = "历史书,里记载,了,这位,古代,将军,的,故事",
        illustrationRes = 0,
        audioToSpeak = "历史书里记载了这位古代将军的故事。"
    ),
    Exercise(
        id = "u250_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum selesai dinas, kakak berlatih di kesatuan selama dua tahun.",
        targetHanzi = "哥哥 退伍 前在 部队 锻炼 了 两 年",
        targetPinyin = "Gēge tuìwǔ qiánzài bùduì duànliàn le liǎng nián",
        wordChips = listOf("锻炼:duànliàn", "前在:qiánzài", "退伍:tuìwǔ", "部队:bùduì", "两:liǎng", "哥哥:Gēge", "了:le", "年:nián"),
        correctAnswer = "哥哥,退伍,前在,部队,锻炼,了,两,年",
        audioToSpeak = "哥哥退伍前在部队锻炼了两年。"
    )
)
