package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 253 - Stage 1: Lokal, Wilayah & Perairan
 * Kosakata: 本土 (běntǔ), 地域 (dìyù), 海域 (hǎiyù)
 */

val bab253Stage1Part1Exercises = listOf(
    Exercise(
        id = "u253_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这几年本土咖啡品牌发展得很快",
        targetPinyin = "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài",
        targetTranslation = "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.",
        dialogueSpeakerText = "不同地域的饮食习惯各有特色",
        dialogueSpeakerPinyin = "Bùtóng dìyù de yǐnshí xíguàn gè yǒu tèsè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("快:kuài", "发展:fāzhǎn", "品牌:pǐnpái", "本土:běntǔ", "这几年:Zhèjǐnián", "咖啡:kāfēi", "得:de", "很:hěn"),
        correctAnswer = "这几年,本土,咖啡,品牌,发展,得,很,快",
        audioToSpeak = "这几年本土咖啡品牌发展得很快。"
    ),
    Exercise(
        id = "u253_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不同地域的饮食习惯各有特色",
        targetPinyin = "Bùtóng dìyù de yǐnshí xíguàn gè yǒu tèsè",
        targetTranslation = "Kebiasaan makan di setiap wilayah memiliki ciri khas masing-masing.",
        dialogueSpeakerText = "这几年本土咖啡品牌发展得很快",
        dialogueSpeakerPinyin = "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("特色:tèsè", "有:yǒu", "不同:Bùtóng", "地域:dìyù", "习惯:xíguàn", "的:de", "各:gè", "饮食:yǐnshí"),
        correctAnswer = "不同,地域,的,饮食,习惯,各,有,特色",
        audioToSpeak = "不同地域的饮食习惯各有特色。"
    ),
    Exercise(
        id = "u253_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这几年本土咖啡品牌发展得很快",
        targetPinyin = "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài",
        targetTranslation = "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.",
        sentenceWithBlank = "____ 本土 咖啡 品牌 发展 得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这几年:Zhèjǐnián", "快:kuài", "发展:fāzhǎn", "品牌:pǐnpái"),
        correctAnswer = "这几年,快",
        audioToSpeak = "这几年本土咖啡品牌发展得很快。"
    ),
    Exercise(
        id = "u253_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不同地域的饮食习惯各有特色",
        targetPinyin = "Bùtóng dìyù de yǐnshí xíguàn gè yǒu tèsè",
        targetTranslation = "Kebiasaan makan di setiap wilayah memiliki ciri khas masing-masing.",
        sentenceWithBlank = "____ 地域 的 饮食 习惯 各 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不同:Bùtóng", "特色:tèsè", "有:yǒu", "地域:dìyù"),
        correctAnswer = "不同,特色",
        audioToSpeak = "不同地域的饮食习惯各有特色。"
    ),
    Exercise(
        id = "u253_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s1_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u253_s1_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u253_s1_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u253_s1_p1_p1_1", "lokal / dalam negeri", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u253_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s1_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u253_s1_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u253_s1_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u253_s1_p1_p2_1", "wilayah / kawasan", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u253_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海域",
        targetPinyin = "hǎiyù",
        targetTranslation = "wilayah perairan laut",
        correctAnswer = "wilayah perairan laut",
        audioToSpeak = "海域",
        pictureOptions = listOf(
            PictureOption("u253_s1_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u253_s1_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u253_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u253_s1_p1_q3_pc1_opt2", "wilayah perairan laut", "", R.drawable.art_food_water, true)
        )
    ),
    Exercise(
        id = "u253_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出境",
        targetPinyin = "chūjìng",
        targetTranslation = "keluar negeri / imigrasi keluar",
        correctAnswer = "keluar negeri / imigrasi keluar",
        audioToSpeak = "出境",
        pictureOptions = listOf(
            PictureOption("u253_s1_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u253_s1_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u253_s1_p1_q3_pc2_opt2", "keluar negeri / imigrasi keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u253_s1_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u253_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s1_p1_q3_1", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s1_p1_q3_2", "地域", "dìyù", "wilayah / kawasan"),
            MatchPairItem("u253_s1_p1_q3_3", "海域", "hǎiyù", "wilayah perairan laut"),
            MatchPairItem("u253_s1_p1_q3_4", "出境", "chūjìng", "keluar negeri / imigrasi keluar")
        )
    ),
    Exercise(
        id = "u253_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lokal / dalam negeri",
        sentenceWithBlank = "本土 (________)",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        correctAnswer = "bentu",
        keyboardKeys = listOf("b", "e", "n", "t", "u", "a", "i", "o", "d", "g", "h", "j"),
        audioToSpeak = "本土"
    ),
    Exercise(
        id = "u253_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wilayah / kawasan",
        sentenceWithBlank = "地域 (________)",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        correctAnswer = "diyu",
        keyboardKeys = listOf("d", "i", "y", "u", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "地域"
    ),
    Exercise(
        id = "u253_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这几年 本土 咖啡 品牌 发展 得 很 快",
        targetPinyin = "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài",
        targetTranslation = "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.",
        options = listOf(
            "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.",
        audioToSpeak = "这几年本土咖啡品牌发展得很快。"
    ),
    Exercise(
        id = "u253_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不同 地域 的 饮食 习惯 各 有 特色",
        targetPinyin = "Bùtóng dìyù de yǐnshí xíguàn gè yǒu tèsè",
        targetTranslation = "Kebiasaan makan di setiap wilayah memiliki ciri khas masing-masing.",
        options = listOf(
            "Kebiasaan makan di setiap wilayah memiliki ciri khas masing-masing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kebiasaan makan di setiap wilayah memiliki ciri khas masing-masing.",
        audioToSpeak = "不同地域的饮食习惯各有特色。"
    ),
    Exercise(
        id = "u253_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这几年 本土 咖啡 品牌 发展 得 很 快",
        targetPinyin = "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài",
        targetTranslation = "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.",
        sentenceWithBlank = "Beberapa tahun ini merek kopi ________ berkembang sangat cepat.",
        options = listOf("keluar negeri", "lokal", "wilayah", "wilayah perairan laut"),
        correctAnswer = "lokal",
        audioToSpeak = "这几年本土咖啡品牌发展得很快。"
    ),
    Exercise(
        id = "u253_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.",
        targetHanzi = "这几年 本土 咖啡 品牌 发展 得 很 快",
        targetPinyin = "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài",
        wordChips = listOf("快:kuài", "发展:fāzhǎn", "品牌:pǐnpái", "本土:běntǔ", "这几年:Zhèjǐnián", "咖啡:kāfēi", "得:de", "很:hěn"),
        correctAnswer = "这几年,本土,咖啡,品牌,发展,得,很,快",
        illustrationRes = 0,
        audioToSpeak = "这几年本土咖啡品牌发展得很快。"
    ),
    Exercise(
        id = "u253_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kebiasaan makan di setiap wilayah memiliki ciri khas masing-masing.",
        targetHanzi = "不同 地域 的 饮食 习惯 各 有 特色",
        targetPinyin = "Bùtóng dìyù de yǐnshí xíguàn gè yǒu tèsè",
        wordChips = listOf("特色:tèsè", "有:yǒu", "不同:Bùtóng", "地域:dìyù", "习惯:xíguàn", "的:de", "各:gè", "饮食:yǐnshí"),
        correctAnswer = "不同,地域,的,饮食,习惯,各,有,特色",
        audioToSpeak = "不同地域的饮食习惯各有特色。"
    )
)

val bab253Stage1Part2Exercises = listOf(
    Exercise(
        id = "u253_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s1_p2_p1_1", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s1_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u253_s1_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u253_s1_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u253_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海域",
        targetPinyin = "hǎiyù",
        targetTranslation = "wilayah perairan laut",
        correctAnswer = "wilayah perairan laut",
        audioToSpeak = "海域",
        pictureOptions = listOf(
            PictureOption("u253_s1_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u253_s1_p2_p2_1", "wilayah perairan laut", "", R.drawable.art_food_water, true),
            PictureOption("u253_s1_p2_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u253_s1_p2_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u253_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s1_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u253_s1_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u253_s1_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u253_s1_p2_q3_pc1_opt1", "lokal / dalam negeri", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u253_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出境",
        targetPinyin = "chūjìng",
        targetTranslation = "keluar negeri / imigrasi keluar",
        correctAnswer = "keluar negeri / imigrasi keluar",
        audioToSpeak = "出境",
        pictureOptions = listOf(
            PictureOption("u253_s1_p2_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u253_s1_p2_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u253_s1_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u253_s1_p2_q3_pc2_opt2", "keluar negeri / imigrasi keluar", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u253_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s1_p2_q3_1", "地域", "dìyù", "wilayah / kawasan"),
            MatchPairItem("u253_s1_p2_q3_2", "海域", "hǎiyù", "wilayah perairan laut"),
            MatchPairItem("u253_s1_p2_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s1_p2_q3_4", "出境", "chūjìng", "keluar negeri / imigrasi keluar")
        )
    ),
    Exercise(
        id = "u253_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wilayah / kawasan",
        sentenceWithBlank = "地域 (________)",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        correctAnswer = "diyu",
        keyboardKeys = listOf("d", "i", "y", "u", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "地域"
    ),
    Exercise(
        id = "u253_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wilayah perairan laut",
        sentenceWithBlank = "海域 (________)",
        targetHanzi = "海域",
        targetPinyin = "hǎiyù",
        correctAnswer = "haiyu",
        keyboardKeys = listOf("h", "a", "i", "y", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "海域"
    ),
    Exercise(
        id = "u253_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这片 海域 水质 清澈 很 适合 潜水",
        targetPinyin = "Zhèpiàn hǎiyù shuǐzhì qīngchè hěn shìhé qiánshuǐ",
        targetTranslation = "Perairan laut ini airnya jernih, sangat cocok untuk menyelam.",
        options = listOf(
            "Perairan laut ini airnya jernih, sangat cocok untuk menyelam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perairan laut ini airnya jernih, sangat cocok untuk menyelam.",
        audioToSpeak = "这片海域水质清澈很适合潜水。"
    ),
    Exercise(
        id = "u253_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "互联网 打破 了 人们 交流 的 地域 限制",
        targetPinyin = "Hùliánwǎng dǎpò le rénmen jiāoliú de dìyù xiànzhì",
        targetTranslation = "Internet menembus batasan wilayah dalam komunikasi manusia.",
        options = listOf(
            "Internet menembus batasan wilayah dalam komunikasi manusia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Internet menembus batasan wilayah dalam komunikasi manusia.",
        audioToSpeak = "互联网打破了人们交流的地域限制。"
    ),
    Exercise(
        id = "u253_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这片 海域 水质 清澈 很 适合 潜水",
        targetPinyin = "Zhèpiàn hǎiyù shuǐzhì qīngchè hěn shìhé qiánshuǐ",
        targetTranslation = "Perairan laut ini airnya jernih, sangat cocok untuk menyelam.",
        sentenceWithBlank = "Arti dari 「地域」 adalah ________.",
        options = listOf("wilayah", "wilayah perairan laut", "lokal", "keluar negeri"),
        correctAnswer = "wilayah",
        audioToSpeak = "这片海域水质清澈很适合潜水。"
    ),
    Exercise(
        id = "u253_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perairan laut ini airnya jernih, sangat cocok untuk menyelam.",
        targetHanzi = "这片 海域 水质 清澈 很 适合 潜水",
        targetPinyin = "Zhèpiàn hǎiyù shuǐzhì qīngchè hěn shìhé qiánshuǐ",
        wordChips = listOf("清澈:qīngchè", "这片:Zhèpiàn", "海域:hǎiyù", "水质:shuǐzhì", "潜水:qiánshuǐ", "适合:shìhé", "很:hěn"),
        correctAnswer = "这片,海域,水质,清澈,很,适合,潜水",
        illustrationRes = 0,
        audioToSpeak = "这片海域水质清澈很适合潜水。"
    ),
    Exercise(
        id = "u253_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Internet menembus batasan wilayah dalam komunikasi manusia.",
        targetHanzi = "互联网 打破 了 人们 交流 的 地域 限制",
        targetPinyin = "Hùliánwǎng dǎpò le rénmen jiāoliú de dìyù xiànzhì",
        wordChips = listOf("人们:rénmen", "地域:dìyù", "了:le", "打破:dǎpò", "互联网:Hùliánwǎng", "限制:xiànzhì", "交流:jiāoliú", "的:de"),
        correctAnswer = "互联网,打破,了,人们,交流,的,地域,限制",
        audioToSpeak = "互联网打破了人们交流的地域限制。"
    )
)
