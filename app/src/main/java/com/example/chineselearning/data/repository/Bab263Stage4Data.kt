package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 263 - Stage 4: Menyederhanakan, Memperkuat & Mencari
 * Kosakata: 简化 (jiǎnhuà), 强化 (qiánghuà), 寻求 (xúnqiú)
 */

val bab263Stage4Part1Exercises = listOf(
    Exercise(
        id = "u263_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "办事流程简化以后群众省了很多时间",
        targetPinyin = "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān",
        targetTranslation = "Setelah prosedur disederhanakan, warga menghemat banyak waktu.",
        dialogueSpeakerText = "考前这两周我打算重点强化听力训练",
        dialogueSpeakerPinyin = "Kǎoqián zhèliǎngzhōu wǒ dǎsuàn zhòngdiǎn qiánghuà tīnglì xùnliàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("群众:qúnzhòng", "时间:shíjiān", "以后:yǐhòu", "简化:jiǎnhuà", "流程:liúchéng", "办事:Bànshì", "省了:shěngle", "很多:hěnduō"),
        correctAnswer = "办事,流程,简化,以后,群众,省了,很多,时间",
        audioToSpeak = "办事流程简化以后群众省了很多时间。"
    ),
    Exercise(
        id = "u263_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "考前这两周我打算重点强化听力训练",
        targetPinyin = "Kǎoqián zhèliǎngzhōu wǒ dǎsuàn zhòngdiǎn qiánghuà tīnglì xùnliàn",
        targetTranslation = "Dua minggu sebelum ujian saya ingin memperkuat latihan mendengar.",
        dialogueSpeakerText = "办事流程简化以后群众省了很多时间",
        dialogueSpeakerPinyin = "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("训练:xùnliàn", "考前:Kǎoqián", "这两周:zhèliǎngzhōu", "重点:zhòngdiǎn", "我:wǒ", "听力:tīnglì", "强化:qiánghuà", "打算:dǎsuàn"),
        correctAnswer = "考前,这两周,我,打算,重点,强化,听力,训练",
        audioToSpeak = "考前这两周我打算重点强化听力训练。"
    ),
    Exercise(
        id = "u263_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "办事流程简化以后群众省了很多时间",
        targetPinyin = "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān",
        targetTranslation = "Setelah prosedur disederhanakan, warga menghemat banyak waktu.",
        sentenceWithBlank = "____ 流程 简化 以后 群众 省了 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("办事:Bànshì", "时间:shíjiān", "群众:qúnzhòng", "以后:yǐhòu"),
        correctAnswer = "办事,时间",
        audioToSpeak = "办事流程简化以后群众省了很多时间。"
    ),
    Exercise(
        id = "u263_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "考前这两周我打算重点强化听力训练",
        targetPinyin = "Kǎoqián zhèliǎngzhōu wǒ dǎsuàn zhòngdiǎn qiánghuà tīnglì xùnliàn",
        targetTranslation = "Dua minggu sebelum ujian saya ingin memperkuat latihan mendengar.",
        sentenceWithBlank = "____ 这两周 我 打算 重点 强化 听力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("考前:Kǎoqián", "训练:xùnliàn", "这两周:zhèliǎngzhōu", "重点:zhòngdiǎn"),
        correctAnswer = "考前,训练",
        audioToSpeak = "考前这两周我打算重点强化听力训练。"
    ),
    Exercise(
        id = "u263_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简化",
        targetPinyin = "jiǎnhuà",
        targetTranslation = "menyederhanakan",
        correctAnswer = "menyederhanakan",
        audioToSpeak = "简化",
        pictureOptions = listOf(
            PictureOption("u263_s4_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u263_s4_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u263_s4_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u263_s4_p1_p1_1", "menyederhanakan", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u263_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强化",
        targetPinyin = "qiánghuà",
        targetTranslation = "memperkuat / mengintensifkan",
        correctAnswer = "memperkuat / mengintensifkan",
        audioToSpeak = "强化",
        pictureOptions = listOf(
            PictureOption("u263_s4_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u263_s4_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u263_s4_p1_p2_1", "memperkuat / mengintensifkan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u263_s4_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u263_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s4_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u263_s4_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u263_s4_p1_q3_pc1_opt3", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s4_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u263_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s4_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u263_s4_p1_q3_pc2_opt4", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s4_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u263_s4_p1_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u263_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s4_p1_q3_1", "简化", "jiǎnhuà", "menyederhanakan"),
            MatchPairItem("u263_s4_p1_q3_2", "强化", "qiánghuà", "memperkuat / mengintensifkan"),
            MatchPairItem("u263_s4_p1_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s4_p1_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyederhanakan",
        sentenceWithBlank = "简化 (________)",
        targetHanzi = "简化",
        targetPinyin = "jiǎnhuà",
        correctAnswer = "jianhua",
        keyboardKeys = listOf("j", "i", "a", "n", "h", "u", "e", "o", "b", "d", "g", "l"),
        audioToSpeak = "简化"
    ),
    Exercise(
        id = "u263_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkuat / mengintensifkan",
        sentenceWithBlank = "强化 (________)",
        targetHanzi = "强化",
        targetPinyin = "qiánghuà",
        correctAnswer = "qianghua",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "h", "u", "e", "o", "b", "d", "j"),
        audioToSpeak = "强化"
    ),
    Exercise(
        id = "u263_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办事 流程 简化 以后 群众 省了 很多 时间",
        targetPinyin = "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān",
        targetTranslation = "Setelah prosedur disederhanakan, warga menghemat banyak waktu.",
        options = listOf(
            "Setelah prosedur disederhanakan, warga menghemat banyak waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah prosedur disederhanakan, warga menghemat banyak waktu.",
        audioToSpeak = "办事流程简化以后群众省了很多时间。"
    ),
    Exercise(
        id = "u263_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "考前 这两周 我 打算 重点 强化 听力 训练",
        targetPinyin = "Kǎoqián zhèliǎngzhōu wǒ dǎsuàn zhòngdiǎn qiánghuà tīnglì xùnliàn",
        targetTranslation = "Dua minggu sebelum ujian saya ingin memperkuat latihan mendengar.",
        options = listOf(
            "Dua minggu sebelum ujian saya ingin memperkuat latihan mendengar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dua minggu sebelum ujian saya ingin memperkuat latihan mendengar.",
        audioToSpeak = "考前这两周我打算重点强化听力训练。"
    ),
    Exercise(
        id = "u263_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "办事 流程 简化 以后 群众 省了 很多 时间",
        targetPinyin = "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān",
        targetTranslation = "Setelah prosedur disederhanakan, warga menghemat banyak waktu.",
        sentenceWithBlank = "Arti dari 「简化」 adalah ________.",
        options = listOf("klasik", "warisan budaya", "istana", "menyederhanakan"),
        correctAnswer = "menyederhanakan",
        audioToSpeak = "办事流程简化以后群众省了很多时间。"
    ),
    Exercise(
        id = "u263_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah prosedur disederhanakan, warga menghemat banyak waktu.",
        targetHanzi = "办事 流程 简化 以后 群众 省了 很多 时间",
        targetPinyin = "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān",
        wordChips = listOf("群众:qúnzhòng", "时间:shíjiān", "以后:yǐhòu", "简化:jiǎnhuà", "流程:liúchéng", "办事:Bànshì", "省了:shěngle", "很多:hěnduō"),
        correctAnswer = "办事,流程,简化,以后,群众,省了,很多,时间",
        illustrationRes = 0,
        audioToSpeak = "办事流程简化以后群众省了很多时间。"
    ),
    Exercise(
        id = "u263_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dua minggu sebelum ujian saya ingin memperkuat latihan mendengar.",
        targetHanzi = "考前 这两周 我 打算 重点 强化 听力 训练",
        targetPinyin = "Kǎoqián zhèliǎngzhōu wǒ dǎsuàn zhòngdiǎn qiánghuà tīnglì xùnliàn",
        wordChips = listOf("训练:xùnliàn", "考前:Kǎoqián", "这两周:zhèliǎngzhōu", "重点:zhòngdiǎn", "我:wǒ", "听力:tīnglì", "强化:qiánghuà", "打算:dǎsuàn"),
        correctAnswer = "考前,这两周,我,打算,重点,强化,听力,训练",
        audioToSpeak = "考前这两周我打算重点强化听力训练。"
    )
)

val bab263Stage4Part2Exercises = listOf(
    Exercise(
        id = "u263_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强化",
        targetPinyin = "qiánghuà",
        targetTranslation = "memperkuat / mengintensifkan",
        correctAnswer = "memperkuat / mengintensifkan",
        audioToSpeak = "强化",
        pictureOptions = listOf(
            PictureOption("u263_s4_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u263_s4_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u263_s4_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u263_s4_p2_p1_1", "memperkuat / mengintensifkan", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u263_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寻求",
        targetPinyin = "xúnqiú",
        targetTranslation = "mencari (solusi/bantuan)",
        correctAnswer = "mencari (solusi/bantuan)",
        audioToSpeak = "寻求",
        pictureOptions = listOf(
            PictureOption("u263_s4_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u263_s4_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u263_s4_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u263_s4_p2_p2_1", "mencari (solusi/bantuan)", "", R.drawable.art_action_search, true)
        )
    ),
    Exercise(
        id = "u263_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s4_p2_q3_pc1_opt1", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s4_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u263_s4_p2_q3_pc1_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u263_s4_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u263_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s4_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u263_s4_p2_q3_pc2_opt1", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s4_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u263_s4_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u263_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s4_p2_q3_1", "强化", "qiánghuà", "memperkuat / mengintensifkan"),
            MatchPairItem("u263_s4_p2_q3_2", "寻求", "xúnqiú", "mencari (solusi/bantuan)"),
            MatchPairItem("u263_s4_p2_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s4_p2_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkuat / mengintensifkan",
        sentenceWithBlank = "强化 (________)",
        targetHanzi = "强化",
        targetPinyin = "qiánghuà",
        correctAnswer = "qianghua",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "h", "u", "e", "o", "b", "d", "j"),
        audioToSpeak = "强化"
    ),
    Exercise(
        id = "u263_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari (solusi/bantuan)",
        sentenceWithBlank = "寻求 (________)",
        targetHanzi = "寻求",
        targetPinyin = "xúnqiú",
        correctAnswer = "xunqiu",
        keyboardKeys = listOf("x", "u", "n", "q", "i", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "寻求"
    ),
    Exercise(
        id = "u263_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 解决 不了的 难题 及时 寻求 团队 帮助",
        targetPinyin = "Yùdào jiějué bùliǎode nántí jíshí xúnqiú tuánduì bāngzhù",
        targetTranslation = "Saat menemui masalah sulit, segera cari bantuan tim.",
        options = listOf(
            "Saat menemui masalah sulit, segera cari bantuan tim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menemui masalah sulit, segera cari bantuan tim.",
        audioToSpeak = "遇到解决不了的难题及时寻求团队帮助。"
    ),
    Exercise(
        id = "u263_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "日常 锻炼 可以 强化 心肺 功能 增强 体质",
        targetPinyin = "Rìcháng duànliàn kěyǐ qiánghuà xīnfèi gōngnéng zēngqiáng tǐzhì",
        targetTranslation = "Olahraga rutin dapat memperkuat fungsi jantung paru dan kebugaran.",
        options = listOf(
            "Olahraga rutin dapat memperkuat fungsi jantung paru dan kebugaran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Olahraga rutin dapat memperkuat fungsi jantung paru dan kebugaran.",
        audioToSpeak = "日常锻炼可以强化心肺功能增强体质。"
    ),
    Exercise(
        id = "u263_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到 解决 不了的 难题 及时 寻求 团队 帮助",
        targetPinyin = "Yùdào jiějué bùliǎode nántí jíshí xúnqiú tuánduì bāngzhù",
        targetTranslation = "Saat menemui masalah sulit, segera cari bantuan tim.",
        sentenceWithBlank = "Arti dari 「强化」 adalah ________.",
        options = listOf("klasik", "memperkuat", "warisan budaya", "istana"),
        correctAnswer = "memperkuat",
        audioToSpeak = "遇到解决不了的难题及时寻求团队帮助。"
    ),
    Exercise(
        id = "u263_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menemui masalah sulit, segera cari bantuan tim.",
        targetHanzi = "遇到 解决 不了的 难题 及时 寻求 团队 帮助",
        targetPinyin = "Yùdào jiějué bùliǎode nántí jíshí xúnqiú tuánduì bāngzhù",
        wordChips = listOf("帮助:bāngzhù", "解决:jiějué", "难题:nántí", "团队:tuánduì", "不了的:bùliǎode", "寻求:xúnqiú", "及时:jíshí", "遇到:Yùdào"),
        correctAnswer = "遇到,解决,不了的,难题,及时,寻求,团队,帮助",
        illustrationRes = 0,
        audioToSpeak = "遇到解决不了的难题及时寻求团队帮助。"
    ),
    Exercise(
        id = "u263_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Olahraga rutin dapat memperkuat fungsi jantung paru dan kebugaran.",
        targetHanzi = "日常 锻炼 可以 强化 心肺 功能 增强 体质",
        targetPinyin = "Rìcháng duànliàn kěyǐ qiánghuà xīnfèi gōngnéng zēngqiáng tǐzhì",
        wordChips = listOf("强化:qiánghuà", "日常:Rìcháng", "功能:gōngnéng", "增强:zēngqiáng", "心肺:xīnfèi", "锻炼:duànliàn", "可以:kěyǐ", "体质:tǐzhì"),
        correctAnswer = "日常,锻炼,可以,强化,心肺,功能,增强,体质",
        audioToSpeak = "日常锻炼可以强化心肺功能增强体质。"
    )
)
