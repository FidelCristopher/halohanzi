package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 242 - Stage 7: Menderita Penyakit & Golongan Darah
 * Kosakata: 患 (huàn), 血型 (xuèxíng)
 */

val bab242Stage7Part1Exercises = listOf(
    Exercise(
        id = "u242_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "换季时注意保暖防止患感冒",
        targetPinyin = "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào",
        targetTranslation = "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.",
        dialogueSpeakerText = "体检报告上写着我的血型",
        dialogueSpeakerPinyin = "Tǐjiǎn bàogào shàng xiězhe wǒ de xuèxíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("患:huàn", "注意:zhùyì", "时:shí", "保暖:bǎonuǎn", "换季:Huànjì", "感冒:gǎnmào", "防止:fángzhǐ"),
        correctAnswer = "换季,时,注意,保暖,防止,患,感冒",
        audioToSpeak = "换季时注意保暖防止患感冒。"
    ),
    Exercise(
        id = "u242_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "体检报告上写着我的血型",
        targetPinyin = "Tǐjiǎn bàogào shàng xiězhe wǒ de xuèxíng",
        targetTranslation = "Di laporan pemeriksaan kesehatan tertulis golongan darah saya.",
        dialogueSpeakerText = "换季时注意保暖防止患感冒",
        dialogueSpeakerPinyin = "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("血型:xuèxíng", "我:wǒ", "上:shàng", "体检:Tǐjiǎn", "报告:bàogào", "写着:xiězhe", "的:de"),
        correctAnswer = "体检,报告,上,写着,我,的,血型",
        audioToSpeak = "体检报告上写着我的血型。"
    ),
    Exercise(
        id = "u242_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "换季时注意保暖防止患感冒",
        targetPinyin = "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào",
        targetTranslation = "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.",
        sentenceWithBlank = "____ 时 注意 保暖 防止 患 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("换季:Huànjì", "感冒:gǎnmào", "患:huàn", "注意:zhùyì"),
        correctAnswer = "换季,感冒",
        audioToSpeak = "换季时注意保暖防止患感冒。"
    ),
    Exercise(
        id = "u242_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "体检报告上写着我的血型",
        targetPinyin = "Tǐjiǎn bàogào shàng xiězhe wǒ de xuèxíng",
        targetTranslation = "Di laporan pemeriksaan kesehatan tertulis golongan darah saya.",
        sentenceWithBlank = "____ 报告 上 写着 我 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("体检:Tǐjiǎn", "血型:xuèxíng", "我:wǒ", "上:shàng"),
        correctAnswer = "体检,血型",
        audioToSpeak = "体检报告上写着我的血型。"
    ),
    Exercise(
        id = "u242_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "患",
        targetPinyin = "huàn",
        targetTranslation = "menderita (penyakit)",
        correctAnswer = "menderita (penyakit)",
        audioToSpeak = "患",
        pictureOptions = listOf(
            PictureOption("u242_s7_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u242_s7_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u242_s7_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u242_s7_p1_p1_1", "menderita (penyakit)", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u242_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血型",
        targetPinyin = "xuèxíng",
        targetTranslation = "golongan darah",
        correctAnswer = "golongan darah",
        audioToSpeak = "血型",
        pictureOptions = listOf(
            PictureOption("u242_s7_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u242_s7_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u242_s7_p1_p2_1", "golongan darah", "", R.drawable.art_med_emergency, true),
            PictureOption("u242_s7_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u242_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s7_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u242_s7_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u242_s7_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u242_s7_p1_q3_pc1_opt4", "bernegosiasi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u242_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s7_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u242_s7_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u242_s7_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u242_s7_p1_q3_pc2_opt2", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u242_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s7_p1_q3_1", "患", "huàn", "menderita (penyakit)"),
            MatchPairItem("u242_s7_p1_q3_2", "血型", "xuèxíng", "golongan darah"),
            MatchPairItem("u242_s7_p1_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s7_p1_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menderita (penyakit)",
        sentenceWithBlank = "患 (________)",
        targetHanzi = "患",
        targetPinyin = "huàn",
        correctAnswer = "huan",
        keyboardKeys = listOf("h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "患"
    ),
    Exercise(
        id = "u242_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "golongan darah",
        sentenceWithBlank = "血型 (________)",
        targetHanzi = "血型",
        targetPinyin = "xuèxíng",
        correctAnswer = "xuexing",
        keyboardKeys = listOf("x", "u", "e", "i", "n", "g", "a", "o", "b", "d", "h", "j"),
        audioToSpeak = "血型"
    ),
    Exercise(
        id = "u242_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "换季 时 注意 保暖 防止 患 感冒",
        targetPinyin = "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào",
        targetTranslation = "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.",
        options = listOf(
            "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.",
        audioToSpeak = "换季时注意保暖防止患感冒。"
    ),
    Exercise(
        id = "u242_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "体检 报告 上 写着 我 的 血型",
        targetPinyin = "Tǐjiǎn bàogào shàng xiězhe wǒ de xuèxíng",
        targetTranslation = "Di laporan pemeriksaan kesehatan tertulis golongan darah saya.",
        options = listOf(
            "Di laporan pemeriksaan kesehatan tertulis golongan darah saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di laporan pemeriksaan kesehatan tertulis golongan darah saya.",
        audioToSpeak = "体检报告上写着我的血型。"
    ),
    Exercise(
        id = "u242_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "换季 时 注意 保暖 防止 患 感冒",
        targetPinyin = "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào",
        targetTranslation = "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.",
        sentenceWithBlank = "Arti dari 「患」 adalah ________.",
        options = listOf("menderita (penyakit)", "bernegosiasi", "membicarakan", "wawancara"),
        correctAnswer = "menderita (penyakit)",
        audioToSpeak = "换季时注意保暖防止患感冒。"
    ),
    Exercise(
        id = "u242_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.",
        targetHanzi = "换季 时 注意 保暖 防止 患 感冒",
        targetPinyin = "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào",
        wordChips = listOf("患:huàn", "注意:zhùyì", "时:shí", "保暖:bǎonuǎn", "换季:Huànjì", "感冒:gǎnmào", "防止:fángzhǐ"),
        correctAnswer = "换季,时,注意,保暖,防止,患,感冒",
        illustrationRes = 0,
        audioToSpeak = "换季时注意保暖防止患感冒。"
    ),
    Exercise(
        id = "u242_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di laporan pemeriksaan kesehatan tertulis golongan darah saya.",
        targetHanzi = "体检 报告 上 写着 我 的 血型",
        targetPinyin = "Tǐjiǎn bàogào shàng xiězhe wǒ de xuèxíng",
        wordChips = listOf("血型:xuèxíng", "我:wǒ", "上:shàng", "体检:Tǐjiǎn", "报告:bàogào", "写着:xiězhe", "的:de"),
        correctAnswer = "体检,报告,上,写着,我,的,血型",
        audioToSpeak = "体检报告上写着我的血型。"
    )
)

val bab242Stage7Part2Exercises = listOf(
    Exercise(
        id = "u242_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "患",
        targetPinyin = "huàn",
        targetTranslation = "menderita (penyakit)",
        correctAnswer = "menderita (penyakit)",
        audioToSpeak = "患",
        pictureOptions = listOf(
            PictureOption("u242_s7_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u242_s7_p2_p1_1", "menderita (penyakit)", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u242_s7_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u242_s7_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u242_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血型",
        targetPinyin = "xuèxíng",
        targetTranslation = "golongan darah",
        correctAnswer = "golongan darah",
        audioToSpeak = "血型",
        pictureOptions = listOf(
            PictureOption("u242_s7_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u242_s7_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u242_s7_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u242_s7_p2_p2_1", "golongan darah", "", R.drawable.art_med_emergency, true)
        )
    ),
    Exercise(
        id = "u242_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s7_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u242_s7_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u242_s7_p2_q3_pc1_opt4", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s7_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u242_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s7_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u242_s7_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u242_s7_p2_q3_pc2_opt3", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s7_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u242_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s7_p2_q3_1", "患", "huàn", "menderita (penyakit)"),
            MatchPairItem("u242_s7_p2_q3_2", "血型", "xuèxíng", "golongan darah"),
            MatchPairItem("u242_s7_p2_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s7_p2_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menderita (penyakit)",
        sentenceWithBlank = "患 (________)",
        targetHanzi = "患",
        targetPinyin = "huàn",
        correctAnswer = "huan",
        keyboardKeys = listOf("h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "患"
    ),
    Exercise(
        id = "u242_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "golongan darah",
        sentenceWithBlank = "血型 (________)",
        targetHanzi = "血型",
        targetPinyin = "xuèxíng",
        correctAnswer = "xuexing",
        keyboardKeys = listOf("x", "u", "e", "i", "n", "g", "a", "o", "b", "d", "h", "j"),
        audioToSpeak = "血型"
    ),
    Exercise(
        id = "u242_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 知道 自己 是 什么 血型 吗",
        targetPinyin = "Nǐ zhīdào zìjǐ shì shénme xuèxíng ma",
        targetTranslation = "Apakah kamu tahu apa golongan darahmu?",
        options = listOf(
            "Apakah kamu tahu apa golongan darahmu?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu tahu apa golongan darahmu?",
        audioToSpeak = "你知道自己是什么血型吗。"
    ),
    Exercise(
        id = "u242_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 患 高血压 多年 饮食 一直 很 清淡",
        targetPinyin = "Yéye huàn gāoxuèyā duōnián yǐnshí yìzhí hěn qīngdàn",
        targetTranslation = "Kakek sudah bertahun-tahun menderita hipertensi sehingga makannya selalu rendah garam.",
        options = listOf(
            "Kakek sudah bertahun-tahun menderita hipertensi sehingga makannya selalu rendah garam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek sudah bertahun-tahun menderita hipertensi sehingga makannya selalu rendah garam.",
        audioToSpeak = "爷爷患高血压多年饮食一直很清淡。"
    ),
    Exercise(
        id = "u242_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 知道 自己 是 什么 血型 吗",
        targetPinyin = "Nǐ zhīdào zìjǐ shì shénme xuèxíng ma",
        targetTranslation = "Apakah kamu tahu apa golongan darahmu?",
        sentenceWithBlank = "Arti dari 「患」 adalah ________.",
        options = listOf("menderita (penyakit)", "bernegosiasi", "membicarakan", "wawancara"),
        correctAnswer = "menderita (penyakit)",
        audioToSpeak = "你知道自己是什么血型吗。"
    ),
    Exercise(
        id = "u242_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu tahu apa golongan darahmu?",
        targetHanzi = "你 知道 自己 是 什么 血型 吗",
        targetPinyin = "Nǐ zhīdào zìjǐ shì shénme xuèxíng ma",
        wordChips = listOf("血型:xuèxíng", "是:shì", "知道:zhīdào", "什么:shénme", "你:Nǐ", "自己:zìjǐ", "吗:ma"),
        correctAnswer = "你,知道,自己,是,什么,血型,吗",
        illustrationRes = 0,
        audioToSpeak = "你知道自己是什么血型吗。"
    ),
    Exercise(
        id = "u242_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakek sudah bertahun-tahun menderita hipertensi sehingga makannya selalu rendah garam.",
        targetHanzi = "爷爷 患 高血压 多年 饮食 一直 很 清淡",
        targetPinyin = "Yéye huàn gāoxuèyā duōnián yǐnshí yìzhí hěn qīngdàn",
        wordChips = listOf("很:hěn", "爷爷:Yéye", "饮食:yǐnshí", "一直:yìzhí", "多年:duōnián", "患:huàn", "清淡:qīngdàn", "高血压:gāoxuèyā"),
        correctAnswer = "爷爷,患,高血压,多年,饮食,一直,很,清淡",
        audioToSpeak = "爷爷患高血压多年饮食一直很清淡。"
    )
)
