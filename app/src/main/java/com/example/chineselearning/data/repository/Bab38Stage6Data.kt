package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 38 - Stage 6: Lampu Lalu Lintas, Periksa Tiket & Delay
 * Kosakata: 红绿灯 (hónglǜdēng), 检票 (jiǎnpiào), 晚点 (wǎndiǎn)
 */

val bab38Stage6Part1Exercises = listOf(
    Exercise(
        id = "u38_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "火车已经开始检票了",
        targetPinyin = "Huǒchē yǐjīng kāishǐ jiǎnpiào le",
        targetTranslation = "Kereta sudah mulai pemeriksaan tiket.",
        dialogueSpeakerText = "因为下大雨航班晚点了",
        dialogueSpeakerPinyin = "Yīnwèi xiàdàyǔ hángbān wǎndiǎn le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("火车:Huǒchē", "开始:kāishǐ", "检票:jiǎnpiào", "了:le", "已经:yǐjīng"),
        correctAnswer = "火车,已经,开始,检票,了",
        audioToSpeak = "火车已经开始检票了。"
    ),
    Exercise(
        id = "u38_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "因为下大雨航班晚点了",
        targetPinyin = "Yīnwèi xiàdàyǔ hángbān wǎndiǎn le",
        targetTranslation = "Karena hujan deras penerbangan mengalami delay.",
        dialogueSpeakerText = "火车已经开始检票了",
        dialogueSpeakerPinyin = "Huǒchē yǐjīng kāishǐ jiǎnpiào le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("晚点:wǎndiǎn", "了:le", "下大雨:xiàdàyǔ", "航班:hángbān", "因为:Yīnwèi"),
        correctAnswer = "因为,下大雨,航班,晚点,了",
        audioToSpeak = "因为下大雨航班晚点了。"
    ),
    Exercise(
        id = "u38_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "火车已经开始检票了",
        targetPinyin = "Huǒchē yǐjīng kāishǐ jiǎnpiào le",
        targetTranslation = "Kereta sudah mulai pemeriksaan tiket.",
        sentenceWithBlank = "____ 已经 开始 检票 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("火车:Huǒchē", "了:le", "开始:kāishǐ", "检票:jiǎnpiào"),
        correctAnswer = "火车,了",
        audioToSpeak = "火车已经开始检票了。"
    ),
    Exercise(
        id = "u38_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "因为下大雨航班晚点了",
        targetPinyin = "Yīnwèi xiàdàyǔ hángbān wǎndiǎn le",
        targetTranslation = "Karena hujan deras penerbangan mengalami delay.",
        sentenceWithBlank = "____ 下大雨 航班 晚点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("因为:Yīnwèi", "了:le", "晚点:wǎndiǎn", "下大雨:xiàdàyǔ"),
        correctAnswer = "因为,了",
        audioToSpeak = "因为下大雨航班晚点了。"
    ),
    Exercise(
        id = "u38_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红绿灯",
        targetPinyin = "hónglǜdēng",
        targetTranslation = "lampu lalu lintas",
        correctAnswer = "lampu lalu lintas",
        audioToSpeak = "红绿灯",
        pictureOptions = listOf(
            PictureOption("u38_s6_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u38_s6_p1_p1_1", "lampu lalu lintas", "", R.drawable.art_fam_table, true),
            PictureOption("u38_s6_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u38_s6_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u38_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检票",
        targetPinyin = "jiǎnpiào",
        targetTranslation = "periksa tiket",
        correctAnswer = "periksa tiket",
        audioToSpeak = "检票",
        pictureOptions = listOf(
            PictureOption("u38_s6_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u38_s6_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u38_s6_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u38_s6_p1_p2_1", "periksa tiket", "", R.drawable.art_med_diagnosis, true)
        )
    ),
    Exercise(
        id = "u38_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s6_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s6_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u38_s6_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u38_s6_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u38_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s6_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u38_s6_p1_q3_pc2_opt3", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s6_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u38_s6_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u38_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s6_p1_q3_1", "红绿灯", "hónglǜdēng", "lampu lalu lintas"),
            MatchPairItem("u38_s6_p1_q3_2", "检票", "jiǎnpiào", "periksa tiket"),
            MatchPairItem("u38_s6_p1_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s6_p1_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampu lalu lintas",
        sentenceWithBlank = "红绿灯 (________)",
        targetHanzi = "红绿灯",
        targetPinyin = "hónglǜdēng",
        correctAnswer = "honglvdeng",
        keyboardKeys = listOf("h", "o", "n", "g", "l", "v", "d", "e", "a", "i", "u", "b"),
        audioToSpeak = "红绿灯"
    ),
    Exercise(
        id = "u38_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "periksa tiket",
        sentenceWithBlank = "检票 (________)",
        targetHanzi = "检票",
        targetPinyin = "jiǎnpiào",
        correctAnswer = "jianpiao",
        keyboardKeys = listOf("j", "i", "a", "n", "p", "o", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "检票"
    ),
    Exercise(
        id = "u38_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "火车 已经 开始 检票 了",
        targetPinyin = "Huǒchē yǐjīng kāishǐ jiǎnpiào le",
        targetTranslation = "Kereta sudah mulai pemeriksaan tiket.",
        options = listOf(
            "Kereta sudah mulai pemeriksaan tiket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kereta sudah mulai pemeriksaan tiket.",
        audioToSpeak = "火车已经开始检票了。"
    ),
    Exercise(
        id = "u38_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 下大雨 航班 晚点 了",
        targetPinyin = "Yīnwèi xiàdàyǔ hángbān wǎndiǎn le",
        targetTranslation = "Karena hujan deras penerbangan mengalami delay.",
        options = listOf(
            "Karena hujan deras penerbangan mengalami delay.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena hujan deras penerbangan mengalami delay.",
        audioToSpeak = "因为下大雨航班晚点了。"
    ),
    Exercise(
        id = "u38_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "火车 已经 开始 检票 了",
        targetPinyin = "Huǒchē yǐjīng kāishǐ jiǎnpiào le",
        targetTranslation = "Kereta sudah mulai pemeriksaan tiket.",
        sentenceWithBlank = "Arti dari 「红绿灯」 adalah ________.",
        options = listOf("mobil", "lampu lalu lintas", "sepeda", "kereta cepat"),
        correctAnswer = "lampu lalu lintas",
        audioToSpeak = "火车已经开始检票了。"
    ),
    Exercise(
        id = "u38_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta sudah mulai pemeriksaan tiket.",
        targetHanzi = "火车 已经 开始 检票 了",
        targetPinyin = "Huǒchē yǐjīng kāishǐ jiǎnpiào le",
        wordChips = listOf("火车:Huǒchē", "开始:kāishǐ", "检票:jiǎnpiào", "了:le", "已经:yǐjīng"),
        correctAnswer = "火车,已经,开始,检票,了",
        illustrationRes = 0,
        audioToSpeak = "火车已经开始检票了。"
    ),
    Exercise(
        id = "u38_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Karena hujan deras penerbangan mengalami delay.",
        targetHanzi = "因为 下大雨 航班 晚点 了",
        targetPinyin = "Yīnwèi xiàdàyǔ hángbān wǎndiǎn le",
        wordChips = listOf("晚点:wǎndiǎn", "了:le", "下大雨:xiàdàyǔ", "航班:hángbān", "因为:Yīnwèi"),
        correctAnswer = "因为,下大雨,航班,晚点,了",
        audioToSpeak = "因为下大雨航班晚点了。"
    )
)

val bab38Stage6Part2Exercises = listOf(
    Exercise(
        id = "u38_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检票",
        targetPinyin = "jiǎnpiào",
        targetTranslation = "periksa tiket",
        correctAnswer = "periksa tiket",
        audioToSpeak = "检票",
        pictureOptions = listOf(
            PictureOption("u38_s6_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u38_s6_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u38_s6_p2_p1_1", "periksa tiket", "", R.drawable.art_med_diagnosis, true),
            PictureOption("u38_s6_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u38_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚点",
        targetPinyin = "wǎndiǎn",
        targetTranslation = "delay / telat jadwal",
        correctAnswer = "delay / telat jadwal",
        audioToSpeak = "晚点",
        pictureOptions = listOf(
            PictureOption("u38_s6_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u38_s6_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u38_s6_p2_p2_1", "delay / telat jadwal", "", R.drawable.art_cal_today, true),
            PictureOption("u38_s6_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u38_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s6_p2_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s6_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u38_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u38_s6_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u38_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s6_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u38_s6_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u38_s6_p2_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u38_s6_p2_q3_pc2_opt1", "sepeda", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u38_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s6_p2_q3_1", "检票", "jiǎnpiào", "periksa tiket"),
            MatchPairItem("u38_s6_p2_q3_2", "晚点", "wǎndiǎn", "delay / telat jadwal"),
            MatchPairItem("u38_s6_p2_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s6_p2_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "periksa tiket",
        sentenceWithBlank = "检票 (________)",
        targetHanzi = "检票",
        targetPinyin = "jiǎnpiào",
        correctAnswer = "jianpiao",
        keyboardKeys = listOf("j", "i", "a", "n", "p", "o", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "检票"
    ),
    Exercise(
        id = "u38_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "delay / telat jadwal",
        sentenceWithBlank = "晚点 (________)",
        targetHanzi = "晚点",
        targetPinyin = "wǎndiǎn",
        correctAnswer = "wandian",
        keyboardKeys = listOf("w", "a", "n", "d", "i", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "晚点"
    ),
    Exercise(
        id = "u38_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开车经过 红绿灯 路口时 一定要 减速 慢行",
        targetPinyin = "Kāichējīngguò hónglǜdēng lùkǒushí yídìngyào jiǎnsù mànxíng",
        targetTranslation = "Saat menyetir melewati persimpangan lampu lalu lintas wajib kurangi kecepatan.",
        options = listOf(
            "Saat menyetir melewati persimpangan lampu lalu lintas wajib kurangi kecepatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menyetir melewati persimpangan lampu lalu lintas wajib kurangi kecepatan.",
        audioToSpeak = "开车经过红绿灯路口时一定要减速慢行。"
    ),
    Exercise(
        id = "u38_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请旅客 们提前 准备好 身份证 排队检票 进站",
        targetPinyin = "Qǐnglǚkè mentíqián zhǔnbèihǎo shēnfènzhèng páiduìjiǎnpiào jìnzhàn",
        targetTranslation = "Para penumpang harap siapkan KTP lebih awal dan antre periksa tiket.",
        options = listOf(
            "Para penumpang harap siapkan KTP lebih awal dan antre periksa tiket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Para penumpang harap siapkan KTP lebih awal dan antre periksa tiket.",
        audioToSpeak = "请旅客们提前准备好身份证排队检票进站。"
    ),
    Exercise(
        id = "u38_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "开车经过 红绿灯 路口时 一定要 减速 慢行",
        targetPinyin = "Kāichējīngguò hónglǜdēng lùkǒushí yídìngyào jiǎnsù mànxíng",
        targetTranslation = "Saat menyetir melewati persimpangan lampu lalu lintas wajib kurangi kecepatan.",
        sentenceWithBlank = "Arti dari 「检票」 adalah ________.",
        options = listOf("periksa tiket", "sepeda", "kereta cepat", "mobil"),
        correctAnswer = "periksa tiket",
        audioToSpeak = "开车经过红绿灯路口时一定要减速慢行。"
    ),
    Exercise(
        id = "u38_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menyetir melewati persimpangan lampu lalu lintas wajib kurangi kecepatan.",
        targetHanzi = "开车经过 红绿灯 路口时 一定要 减速 慢行",
        targetPinyin = "Kāichējīngguò hónglǜdēng lùkǒushí yídìngyào jiǎnsù mànxíng",
        wordChips = listOf("开车经过:Kāichējīngguò", "减速:jiǎnsù", "一定要:yídìngyào", "路口时:lùkǒushí", "慢行:mànxíng", "红绿灯:hónglǜdēng"),
        correctAnswer = "开车经过,红绿灯,路口时,一定要,减速,慢行",
        illustrationRes = 0,
        audioToSpeak = "开车经过红绿灯路口时一定要减速慢行。"
    ),
    Exercise(
        id = "u38_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Para penumpang harap siapkan KTP lebih awal dan antre periksa tiket.",
        targetHanzi = "请旅客 们提前 准备好 身份证 排队检票 进站",
        targetPinyin = "Qǐnglǚkè mentíqián zhǔnbèihǎo shēnfènzhèng páiduìjiǎnpiào jìnzhàn",
        wordChips = listOf("身份证:shēnfènzhèng", "进站:jìnzhàn", "排队检票:páiduìjiǎnpiào", "们提前:mentíqián", "请旅客:Qǐnglǚkè", "准备好:zhǔnbèihǎo"),
        correctAnswer = "请旅客,们提前,准备好,身份证,排队检票,进站",
        audioToSpeak = "请旅客们提前准备好身份证排队检票进站。"
    )
)
