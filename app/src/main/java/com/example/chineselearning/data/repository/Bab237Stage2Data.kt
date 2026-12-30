package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 237 - Stage 2: Kelompok, Berkumpul & Magang
 * Kosakata: 团体 (tuántǐ), 团圆 (tuányuán), 徒弟 (túdì)
 */

val bab237Stage2Part1Exercises = listOf(
    Exercise(
        id = "u237_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "买团体门票可以享受八折优惠",
        targetPinyin = "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì",
        targetTranslation = "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.",
        dialogueSpeakerText = "中秋节是全家人团圆的好日子",
        dialogueSpeakerPinyin = "Zhōngqiūjié shì quánjiārén tuányuán de hǎo rìzi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("可以:kěyǐ", "八折:bāzhé", "买:Mǎi", "团体:tuántǐ", "优惠:yōuhuì", "享受:xiǎngshòu", "门票:ménpiào"),
        correctAnswer = "买,团体,门票,可以,享受,八折,优惠",
        audioToSpeak = "买团体门票可以享受八折优惠。"
    ),
    Exercise(
        id = "u237_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中秋节是全家人团圆的好日子",
        targetPinyin = "Zhōngqiūjié shì quánjiārén tuányuán de hǎo rìzi",
        targetTranslation = "Festival Pertengahan Musim Gugur adalah hari baik berkumpulnya seluruh keluarga.",
        dialogueSpeakerText = "买团体门票可以享受八折优惠",
        dialogueSpeakerPinyin = "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("团圆:tuányuán", "中秋节:Zhōngqiūjié", "是:shì", "全家人:quánjiārén", "日子:rìzi", "的:de", "好:hǎo"),
        correctAnswer = "中秋节,是,全家人,团圆,的,好,日子",
        audioToSpeak = "中秋节是全家人团圆的好日子。"
    ),
    Exercise(
        id = "u237_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "买团体门票可以享受八折优惠",
        targetPinyin = "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì",
        targetTranslation = "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.",
        sentenceWithBlank = "____ 团体 门票 可以 享受 八折 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("买:Mǎi", "优惠:yōuhuì", "可以:kěyǐ", "八折:bāzhé"),
        correctAnswer = "买,优惠",
        audioToSpeak = "买团体门票可以享受八折优惠。"
    ),
    Exercise(
        id = "u237_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中秋节是全家人团圆的好日子",
        targetPinyin = "Zhōngqiūjié shì quánjiārén tuányuán de hǎo rìzi",
        targetTranslation = "Festival Pertengahan Musim Gugur adalah hari baik berkumpulnya seluruh keluarga.",
        sentenceWithBlank = "____ 是 全家人 团圆 的 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中秋节:Zhōngqiūjié", "日子:rìzi", "团圆:tuányuán", "是:shì"),
        correctAnswer = "中秋节,日子",
        audioToSpeak = "中秋节是全家人团圆的好日子。"
    ),
    Exercise(
        id = "u237_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团体",
        targetPinyin = "tuántǐ",
        targetTranslation = "kelompok / rombongan",
        correctAnswer = "kelompok / rombongan",
        audioToSpeak = "团体",
        pictureOptions = listOf(
            PictureOption("u237_s2_p1_p1_1", "kelompok / rombongan", "", R.drawable.art_edu_study, true),
            PictureOption("u237_s2_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u237_s2_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u237_s2_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u237_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团圆",
        targetPinyin = "tuányuán",
        targetTranslation = "berkumpul kembali",
        correctAnswer = "berkumpul kembali",
        audioToSpeak = "团圆",
        pictureOptions = listOf(
            PictureOption("u237_s2_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u237_s2_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u237_s2_p1_p2_1", "berkumpul kembali", "", R.drawable.art_pos_back, true),
            PictureOption("u237_s2_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u237_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s2_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u237_s2_p1_q3_pc1_opt4", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s2_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u237_s2_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u237_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s2_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u237_s2_p1_q3_pc2_opt3", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s2_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u237_s2_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u237_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s2_p1_q3_1", "团体", "tuántǐ", "kelompok / rombongan"),
            MatchPairItem("u237_s2_p1_q3_2", "团圆", "tuányuán", "berkumpul kembali"),
            MatchPairItem("u237_s2_p1_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s2_p1_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelompok / rombongan",
        sentenceWithBlank = "团体 (________)",
        targetHanzi = "团体",
        targetPinyin = "tuántǐ",
        correctAnswer = "tuanti",
        keyboardKeys = listOf("t", "u", "a", "n", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "团体"
    ),
    Exercise(
        id = "u237_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkumpul kembali",
        sentenceWithBlank = "团圆 (________)",
        targetHanzi = "团圆",
        targetPinyin = "tuányuán",
        correctAnswer = "tuanyuan",
        keyboardKeys = listOf("t", "u", "a", "n", "y", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "团圆"
    ),
    Exercise(
        id = "u237_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 团体 门票 可以 享受 八折 优惠",
        targetPinyin = "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì",
        targetTranslation = "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.",
        options = listOf(
            "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.",
        audioToSpeak = "买团体门票可以享受八折优惠。"
    ),
    Exercise(
        id = "u237_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中秋节 是 全家人 团圆 的 好 日子",
        targetPinyin = "Zhōngqiūjié shì quánjiārén tuányuán de hǎo rìzi",
        targetTranslation = "Festival Pertengahan Musim Gugur adalah hari baik berkumpulnya seluruh keluarga.",
        options = listOf(
            "Festival Pertengahan Musim Gugur adalah hari baik berkumpulnya seluruh keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Festival Pertengahan Musim Gugur adalah hari baik berkumpulnya seluruh keluarga.",
        audioToSpeak = "中秋节是全家人团圆的好日子。"
    ),
    Exercise(
        id = "u237_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "买 团体 门票 可以 享受 八折 优惠",
        targetPinyin = "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì",
        targetTranslation = "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.",
        sentenceWithBlank = "Arti dari 「团体」 adalah ________.",
        options = listOf("menggabungkan", "mengelola", "kelompok", "grup perusahaan"),
        correctAnswer = "kelompok",
        audioToSpeak = "买团体门票可以享受八折优惠。"
    ),
    Exercise(
        id = "u237_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.",
        targetHanzi = "买 团体 门票 可以 享受 八折 优惠",
        targetPinyin = "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì",
        wordChips = listOf("可以:kěyǐ", "八折:bāzhé", "买:Mǎi", "团体:tuántǐ", "优惠:yōuhuì", "享受:xiǎngshòu", "门票:ménpiào"),
        correctAnswer = "买,团体,门票,可以,享受,八折,优惠",
        illustrationRes = 0,
        audioToSpeak = "买团体门票可以享受八折优惠。"
    ),
    Exercise(
        id = "u237_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Festival Pertengahan Musim Gugur adalah hari baik berkumpulnya seluruh keluarga.",
        targetHanzi = "中秋节 是 全家人 团圆 的 好 日子",
        targetPinyin = "Zhōngqiūjié shì quánjiārén tuányuán de hǎo rìzi",
        wordChips = listOf("团圆:tuányuán", "中秋节:Zhōngqiūjié", "是:shì", "全家人:quánjiārén", "日子:rìzi", "的:de", "好:hǎo"),
        correctAnswer = "中秋节,是,全家人,团圆,的,好,日子",
        audioToSpeak = "中秋节是全家人团圆的好日子。"
    )
)

val bab237Stage2Part2Exercises = listOf(
    Exercise(
        id = "u237_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团圆",
        targetPinyin = "tuányuán",
        targetTranslation = "berkumpul kembali",
        correctAnswer = "berkumpul kembali",
        audioToSpeak = "团圆",
        pictureOptions = listOf(
            PictureOption("u237_s2_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u237_s2_p2_p1_1", "berkumpul kembali", "", R.drawable.art_pos_back, true),
            PictureOption("u237_s2_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u237_s2_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u237_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "徒弟",
        targetPinyin = "túdì",
        targetTranslation = "murid magang / anak didik",
        correctAnswer = "murid magang / anak didik",
        audioToSpeak = "徒弟",
        pictureOptions = listOf(
            PictureOption("u237_s2_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u237_s2_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u237_s2_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u237_s2_p2_p2_1", "murid magang / anak didik", "", R.drawable.art_person_murid, true)
        )
    ),
    Exercise(
        id = "u237_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s2_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u237_s2_p2_q3_pc1_opt2", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s2_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u237_s2_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u237_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s2_p2_q3_pc2_opt1", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s2_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u237_s2_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u237_s2_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u237_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s2_p2_q3_1", "团圆", "tuányuán", "berkumpul kembali"),
            MatchPairItem("u237_s2_p2_q3_2", "徒弟", "túdì", "murid magang / anak didik"),
            MatchPairItem("u237_s2_p2_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s2_p2_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkumpul kembali",
        sentenceWithBlank = "团圆 (________)",
        targetHanzi = "团圆",
        targetPinyin = "tuányuán",
        correctAnswer = "tuanyuan",
        keyboardKeys = listOf("t", "u", "a", "n", "y", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "团圆"
    ),
    Exercise(
        id = "u237_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "murid magang / anak didik",
        sentenceWithBlank = "徒弟 (________)",
        targetHanzi = "徒弟",
        targetPinyin = "túdì",
        correctAnswer = "tudi",
        keyboardKeys = listOf("t", "u", "d", "i", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "徒弟"
    ),
    Exercise(
        id = "u237_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 师傅 耐心地 教 徒弟 做 木工",
        targetPinyin = "Lǎo shīfu nàixīnde jiāo túdì zuò mùgōng",
        targetTranslation = "Pengrajin senior dengan sabar mengajari muridnya bertukang kayu.",
        options = listOf(
            "Pengrajin senior dengan sabar mengajari muridnya bertukang kayu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pengrajin senior dengan sabar mengajari muridnya bertukang kayu.",
        audioToSpeak = "老师傅耐心地教徒弟做木工。"
    ),
    Exercise(
        id = "u237_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 时 大家 都 盼望 回家 团圆",
        targetPinyin = "Chūnjié shí dàjiā dōu pànwàng huíjiā tuányuán",
        targetTranslation = "Saat Tahun Baru Imlek, semua orang berharap pulang berkumpul bersama keluarga.",
        options = listOf(
            "Saat Tahun Baru Imlek, semua orang berharap pulang berkumpul bersama keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat Tahun Baru Imlek, semua orang berharap pulang berkumpul bersama keluarga.",
        audioToSpeak = "春节时大家都盼望回家团圆。"
    ),
    Exercise(
        id = "u237_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老 师傅 耐心地 教 徒弟 做 木工",
        targetPinyin = "Lǎo shīfu nàixīnde jiāo túdì zuò mùgōng",
        targetTranslation = "Pengrajin senior dengan sabar mengajari muridnya bertukang kayu.",
        sentenceWithBlank = "Arti dari 「团圆」 adalah ________.",
        options = listOf("mengelola", "menggabungkan", "berkumpul kembali", "grup perusahaan"),
        correctAnswer = "berkumpul kembali",
        audioToSpeak = "老师傅耐心地教徒弟做木工。"
    ),
    Exercise(
        id = "u237_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengrajin senior dengan sabar mengajari muridnya bertukang kayu.",
        targetHanzi = "老 师傅 耐心地 教 徒弟 做 木工",
        targetPinyin = "Lǎo shīfu nàixīnde jiāo túdì zuò mùgōng",
        wordChips = listOf("木工:mùgōng", "徒弟:túdì", "耐心地:nàixīnde", "老:Lǎo", "教:jiāo", "师傅:shīfu", "做:zuò"),
        correctAnswer = "老,师傅,耐心地,教,徒弟,做,木工",
        illustrationRes = 0,
        audioToSpeak = "老师傅耐心地教徒弟做木工。"
    ),
    Exercise(
        id = "u237_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat Tahun Baru Imlek, semua orang berharap pulang berkumpul bersama keluarga.",
        targetHanzi = "春节 时 大家 都 盼望 回家 团圆",
        targetPinyin = "Chūnjié shí dàjiā dōu pànwàng huíjiā tuányuán",
        wordChips = listOf("盼望:pànwàng", "大家:dàjiā", "春节:Chūnjié", "团圆:tuányuán", "回家:huíjiā", "都:dōu", "时:shí"),
        correctAnswer = "春节,时,大家,都,盼望,回家,团圆",
        audioToSpeak = "春节时大家都盼望回家团圆。"
    )
)
