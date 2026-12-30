package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 269 - Stage 3: Jeda, Bergiliran & Selama Itu
 * Kosakata: 间隔 (jiàngé), 轮流 (lúnliú), 其间 (qíjiān)
 */

val bab269Stage3Part1Exercises = listOf(
    Exercise(
        id = "u269_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早高峰地铁发车间隔只有两分钟",
        targetPinyin = "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng",
        targetTranslation = "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.",
        dialogueSpeakerText = "长途自驾游我们两个人轮流开车",
        dialogueSpeakerPinyin = "Chángtú zìjià yóu wǒmen liǎnggè rén lúnliú kāichē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("地铁:dìtiě", "只有:zhǐyǒu", "间隔:jiàngé", "两:liǎng", "发车:fāchē", "早高峰:Zǎogāofēng", "分钟:fēnzhōng"),
        correctAnswer = "早高峰,地铁,发车,间隔,只有,两,分钟",
        audioToSpeak = "早高峰地铁发车间隔只有两分钟。"
    ),
    Exercise(
        id = "u269_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "长途自驾游我们两个人轮流开车",
        targetPinyin = "Chángtú zìjià yóu wǒmen liǎnggè rén lúnliú kāichē",
        targetTranslation = "Saat perjalanan darat jarak jauh, kami berdua menyetir bergiliran.",
        dialogueSpeakerText = "早高峰地铁发车间隔只有两分钟",
        dialogueSpeakerPinyin = "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "人:rén", "开车:kāichē", "长途:Chángtú", "游:yóu", "轮流:lúnliú", "自驾:zìjià", "两个:liǎnggè"),
        correctAnswer = "长途,自驾,游,我们,两个,人,轮流,开车",
        audioToSpeak = "长途自驾游我们两个人轮流开车。"
    ),
    Exercise(
        id = "u269_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早高峰地铁发车间隔只有两分钟",
        targetPinyin = "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng",
        targetTranslation = "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.",
        sentenceWithBlank = "____ 地铁 发车 间隔 只有 两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早高峰:Zǎogāofēng", "分钟:fēnzhōng", "地铁:dìtiě", "只有:zhǐyǒu"),
        correctAnswer = "早高峰,分钟",
        audioToSpeak = "早高峰地铁发车间隔只有两分钟。"
    ),
    Exercise(
        id = "u269_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "长途自驾游我们两个人轮流开车",
        targetPinyin = "Chángtú zìjià yóu wǒmen liǎnggè rén lúnliú kāichē",
        targetTranslation = "Saat perjalanan darat jarak jauh, kami berdua menyetir bergiliran.",
        sentenceWithBlank = "____ 自驾 游 我们 两个 人 轮流 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("长途:Chángtú", "开车:kāichē", "我们:wǒmen", "人:rén"),
        correctAnswer = "长途,开车",
        audioToSpeak = "长途自驾游我们两个人轮流开车。"
    ),
    Exercise(
        id = "u269_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "间隔",
        targetPinyin = "jiàngé",
        targetTranslation = "jarak waktu / jeda",
        correctAnswer = "jarak waktu / jeda",
        audioToSpeak = "间隔",
        pictureOptions = listOf(
            PictureOption("u269_s3_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u269_s3_p1_p1_1", "jarak waktu / jeda", "", R.drawable.art_time_clock, true),
            PictureOption("u269_s3_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u269_s3_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u269_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮流",
        targetPinyin = "lúnliú",
        targetTranslation = "bergiliran",
        correctAnswer = "bergiliran",
        audioToSpeak = "轮流",
        pictureOptions = listOf(
            PictureOption("u269_s3_p1_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u269_s3_p1_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u269_s3_p1_p2_1", "bergiliran", "", R.drawable.art_food_water, true),
            PictureOption("u269_s3_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u269_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s3_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u269_s3_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u269_s3_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u269_s3_p1_q3_pc1_opt1", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u269_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s3_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u269_s3_p1_q3_pc2_opt3", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u269_s3_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u269_s3_p1_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u269_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s3_p1_q3_1", "间隔", "jiàngé", "jarak waktu / jeda"),
            MatchPairItem("u269_s3_p1_q3_2", "轮流", "lúnliú", "bergiliran"),
            MatchPairItem("u269_s3_p1_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s3_p1_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarak waktu / jeda",
        sentenceWithBlank = "间隔 (________)",
        targetHanzi = "间隔",
        targetPinyin = "jiàngé",
        correctAnswer = "jiange",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "间隔"
    ),
    Exercise(
        id = "u269_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergiliran",
        sentenceWithBlank = "轮流 (________)",
        targetHanzi = "轮流",
        targetPinyin = "lúnliú",
        correctAnswer = "lunliu",
        keyboardKeys = listOf("l", "u", "n", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "轮流"
    ),
    Exercise(
        id = "u269_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早高峰 地铁 发车 间隔 只有 两 分钟",
        targetPinyin = "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng",
        targetTranslation = "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.",
        options = listOf(
            "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.",
        audioToSpeak = "早高峰地铁发车间隔只有两分钟。"
    ),
    Exercise(
        id = "u269_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长途 自驾 游 我们 两个 人 轮流 开车",
        targetPinyin = "Chángtú zìjià yóu wǒmen liǎnggè rén lúnliú kāichē",
        targetTranslation = "Saat perjalanan darat jarak jauh, kami berdua menyetir bergiliran.",
        options = listOf(
            "Saat perjalanan darat jarak jauh, kami berdua menyetir bergiliran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat perjalanan darat jarak jauh, kami berdua menyetir bergiliran.",
        audioToSpeak = "长途自驾游我们两个人轮流开车。"
    ),
    Exercise(
        id = "u269_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早高峰 地铁 发车 间隔 只有 两 分钟",
        targetPinyin = "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng",
        targetTranslation = "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.",
        sentenceWithBlank = "Arti dari 「间隔」 adalah ________.",
        options = listOf("masa kini", "sepanjang tahun", "jarak waktu", "berlanjut"),
        correctAnswer = "jarak waktu",
        audioToSpeak = "早高峰地铁发车间隔只有两分钟。"
    ),
    Exercise(
        id = "u269_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.",
        targetHanzi = "早高峰 地铁 发车 间隔 只有 两 分钟",
        targetPinyin = "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng",
        wordChips = listOf("地铁:dìtiě", "只有:zhǐyǒu", "间隔:jiàngé", "两:liǎng", "发车:fāchē", "早高峰:Zǎogāofēng", "分钟:fēnzhōng"),
        correctAnswer = "早高峰,地铁,发车,间隔,只有,两,分钟",
        illustrationRes = 0,
        audioToSpeak = "早高峰地铁发车间隔只有两分钟。"
    ),
    Exercise(
        id = "u269_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat perjalanan darat jarak jauh, kami berdua menyetir bergiliran.",
        targetHanzi = "长途 自驾 游 我们 两个 人 轮流 开车",
        targetPinyin = "Chángtú zìjià yóu wǒmen liǎnggè rén lúnliú kāichē",
        wordChips = listOf("我们:wǒmen", "人:rén", "开车:kāichē", "长途:Chángtú", "游:yóu", "轮流:lúnliú", "自驾:zìjià", "两个:liǎnggè"),
        correctAnswer = "长途,自驾,游,我们,两个,人,轮流,开车",
        audioToSpeak = "长途自驾游我们两个人轮流开车。"
    )
)

val bab269Stage3Part2Exercises = listOf(
    Exercise(
        id = "u269_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮流",
        targetPinyin = "lúnliú",
        targetTranslation = "bergiliran",
        correctAnswer = "bergiliran",
        audioToSpeak = "轮流",
        pictureOptions = listOf(
            PictureOption("u269_s3_p2_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u269_s3_p2_p1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u269_s3_p2_p1_1", "bergiliran", "", R.drawable.art_food_water, true),
            PictureOption("u269_s3_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u269_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其间",
        targetPinyin = "qíjiān",
        targetTranslation = "selama waktu itu",
        correctAnswer = "selama waktu itu",
        audioToSpeak = "其间",
        pictureOptions = listOf(
            PictureOption("u269_s3_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u269_s3_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u269_s3_p2_p2_1", "selama waktu itu", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u269_s3_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u269_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s3_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u269_s3_p2_q3_pc1_opt3", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true),
            PictureOption("u269_s3_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u269_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u269_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s3_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u269_s3_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u269_s3_p2_q3_pc2_opt1", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u269_s3_p2_q3_pc2_opt2", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u269_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s3_p2_q3_1", "轮流", "lúnliú", "bergiliran"),
            MatchPairItem("u269_s3_p2_q3_2", "其间", "qíjiān", "selama waktu itu"),
            MatchPairItem("u269_s3_p2_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s3_p2_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergiliran",
        sentenceWithBlank = "轮流 (________)",
        targetHanzi = "轮流",
        targetPinyin = "lúnliú",
        correctAnswer = "lunliu",
        keyboardKeys = listOf("l", "u", "n", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "轮流"
    ),
    Exercise(
        id = "u269_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selama waktu itu",
        sentenceWithBlank = "其间 (________)",
        targetHanzi = "其间",
        targetPinyin = "qíjiān",
        correctAnswer = "qijian",
        keyboardKeys = listOf("q", "i", "j", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "其间"
    ),
    Exercise(
        id = "u269_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他在 上海 住了 三年 其间 结识 很多 好友",
        targetPinyin = "Tāzài Shànghǎi zhùle sānnián qíjiān jiéshí hěnduō hǎoyǒu",
        targetTranslation = "Dia tinggal di Shanghai tiga tahun, selama itu mengenal banyak sahabat.",
        options = listOf(
            "Dia tinggal di Shanghai tiga tahun, selama itu mengenal banyak sahabat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia tinggal di Shanghai tiga tahun, selama itu mengenal banyak sahabat.",
        audioToSpeak = "他在上海住了三年其间结识很多好友。"
    ),
    Exercise(
        id = "u269_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "宿舍 卫生 由 室友们 每周 轮流 打扫",
        targetPinyin = "Sùshè wèishēng yóu shìyǒumen měizhōu lúnliú dǎsǎo",
        targetTranslation = "Kebersihan asrama dibersihkan bergiliran oleh teman sekamar tiap minggu.",
        options = listOf(
            "Kebersihan asrama dibersihkan bergiliran oleh teman sekamar tiap minggu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kebersihan asrama dibersihkan bergiliran oleh teman sekamar tiap minggu.",
        audioToSpeak = "宿舍卫生由室友们每周轮流打扫。"
    ),
    Exercise(
        id = "u269_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他在 上海 住了 三年 其间 结识 很多 好友",
        targetPinyin = "Tāzài Shànghǎi zhùle sānnián qíjiān jiéshí hěnduō hǎoyǒu",
        targetTranslation = "Dia tinggal di Shanghai tiga tahun, selama itu mengenal banyak sahabat.",
        sentenceWithBlank = "Arti dari 「轮流」 adalah ________.",
        options = listOf("masa kini", "bergiliran", "sepanjang tahun", "berlanjut"),
        correctAnswer = "bergiliran",
        audioToSpeak = "他在上海住了三年其间结识很多好友。"
    ),
    Exercise(
        id = "u269_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia tinggal di Shanghai tiga tahun, selama itu mengenal banyak sahabat.",
        targetHanzi = "他在 上海 住了 三年 其间 结识 很多 好友",
        targetPinyin = "Tāzài Shànghǎi zhùle sānnián qíjiān jiéshí hěnduō hǎoyǒu",
        wordChips = listOf("结识:jiéshí", "他在:Tāzài", "其间:qíjiān", "三年:sānnián", "住了:zhùle", "很多:hěnduō", "好友:hǎoyǒu", "上海:Shànghǎi"),
        correctAnswer = "他在,上海,住了,三年,其间,结识,很多,好友",
        illustrationRes = 0,
        audioToSpeak = "他在上海住了三年其间结识很多好友。"
    ),
    Exercise(
        id = "u269_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kebersihan asrama dibersihkan bergiliran oleh teman sekamar tiap minggu.",
        targetHanzi = "宿舍 卫生 由 室友们 每周 轮流 打扫",
        targetPinyin = "Sùshè wèishēng yóu shìyǒumen měizhōu lúnliú dǎsǎo",
        wordChips = listOf("由:yóu", "轮流:lúnliú", "室友们:shìyǒumen", "宿舍:Sùshè", "卫生:wèishēng", "打扫:dǎsǎo", "每周:měizhōu"),
        correctAnswer = "宿舍,卫生,由,室友们,每周,轮流,打扫",
        audioToSpeak = "宿舍卫生由室友们每周轮流打扫。"
    )
)
