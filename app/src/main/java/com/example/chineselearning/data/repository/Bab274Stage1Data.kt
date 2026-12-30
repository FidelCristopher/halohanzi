package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 274 - Stage 1: Sangat Krusial, Diketahui Umum & Segala Aspek
 * Kosakata: 至关重要 (zhìguānzhòngyào), 众所周知 (zhòngsuǒzhōuzhī), 方方面面 (fāngfāngmiànmiàn)
 */

val bab274Stage1Part1Exercises = listOf(
    Exercise(
        id = "u274_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "团队配合对比赛获胜至关重要",
        targetPinyin = "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào",
        targetTranslation = "Kekompakan tim sangat krusial bagi kemenangan pertandingan.",
        dialogueSpeakerText = "众所周知坚持运动对身体益处多多",
        dialogueSpeakerPinyin = "Zhòngsuǒzhōuzhī jiānchí yùndòng duì shēntǐ yìchù duōduō",
        dialogueBlankIsFirst = true,
        wordChips = listOf("比赛:bǐsài", "对:duì", "获胜:huòshèng", "配合:pèihé", "团队:Tuánduì", "至关重要:zhìguānzhòngyào"),
        correctAnswer = "团队,配合,对,比赛,获胜,至关重要",
        audioToSpeak = "团队配合对比赛获胜至关重要。"
    ),
    Exercise(
        id = "u274_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "众所周知坚持运动对身体益处多多",
        targetPinyin = "Zhòngsuǒzhōuzhī jiānchí yùndòng duì shēntǐ yìchù duōduō",
        targetTranslation = "Sebagaimana diketahui umum, rutin olahraga banyak manfaatnya bagi tubuh.",
        dialogueSpeakerText = "团队配合对比赛获胜至关重要",
        dialogueSpeakerPinyin = "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("多多:duōduō", "对:duì", "身体:shēntǐ", "运动:yùndòng", "坚持:jiānchí", "益处:yìchù", "众所周知:Zhòngsuǒzhōuzhī"),
        correctAnswer = "众所周知,坚持,运动,对,身体,益处,多多",
        audioToSpeak = "众所周知坚持运动对身体益处多多。"
    ),
    Exercise(
        id = "u274_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "团队配合对比赛获胜至关重要",
        targetPinyin = "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào",
        targetTranslation = "Kekompakan tim sangat krusial bagi kemenangan pertandingan.",
        sentenceWithBlank = "____ 配合 对 比赛 获胜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("团队:Tuánduì", "至关重要:zhìguānzhòngyào", "比赛:bǐsài", "对:duì"),
        correctAnswer = "团队,至关重要",
        audioToSpeak = "团队配合对比赛获胜至关重要。"
    ),
    Exercise(
        id = "u274_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "众所周知坚持运动对身体益处多多",
        targetPinyin = "Zhòngsuǒzhōuzhī jiānchí yùndòng duì shēntǐ yìchù duōduō",
        targetTranslation = "Sebagaimana diketahui umum, rutin olahraga banyak manfaatnya bagi tubuh.",
        sentenceWithBlank = "____ 坚持 运动 对 身体 益处 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("众所周知:Zhòngsuǒzhōuzhī", "多多:duōduō", "对:duì", "身体:shēntǐ"),
        correctAnswer = "众所周知,多多",
        audioToSpeak = "众所周知坚持运动对身体益处多多。"
    ),
    Exercise(
        id = "u274_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s1_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u274_s1_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u274_s1_p1_p1_1", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s1_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u274_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s1_p1_p2_1", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s1_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u274_s1_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u274_s1_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u274_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方方面面",
        targetPinyin = "fāngfāngmiànmiàn",
        targetTranslation = "segala aspek / berbagai sisi",
        correctAnswer = "segala aspek / berbagai sisi",
        audioToSpeak = "方方面面",
        pictureOptions = listOf(
            PictureOption("u274_s1_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u274_s1_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u274_s1_p1_q3_pc1_opt3", "segala aspek / berbagai sisi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u274_s1_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u274_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大吃一惊",
        targetPinyin = "dàchīyījīng",
        targetTranslation = "sangat terkejut",
        correctAnswer = "sangat terkejut",
        audioToSpeak = "大吃一惊",
        pictureOptions = listOf(
            PictureOption("u274_s1_p1_q3_pc2_opt4", "sangat terkejut", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u274_s1_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u274_s1_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u274_s1_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u274_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s1_p1_q3_1", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s1_p1_q3_2", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum"),
            MatchPairItem("u274_s1_p1_q3_3", "方方面面", "fāngfāngmiànmiàn", "segala aspek / berbagai sisi"),
            MatchPairItem("u274_s1_p1_q3_4", "大吃一惊", "dàchīyījīng", "sangat terkejut")
        )
    ),
    Exercise(
        id = "u274_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat krusial / amat penting",
        sentenceWithBlank = "至关重要 (________)",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        correctAnswer = "zhiguanzhongyao",
        keyboardKeys = listOf("z", "h", "i", "g", "u", "a", "n", "o", "y", "e", "b", "d"),
        audioToSpeak = "至关重要"
    ),
    Exercise(
        id = "u274_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagaimana diketahui umum",
        sentenceWithBlank = "众所周知 (________)",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        correctAnswer = "zhongsuozhouzhi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "s", "u", "i", "a", "e", "b", "d"),
        audioToSpeak = "众所周知"
    ),
    Exercise(
        id = "u274_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "团队 配合 对 比赛 获胜 至关重要",
        targetPinyin = "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào",
        targetTranslation = "Kekompakan tim sangat krusial bagi kemenangan pertandingan.",
        options = listOf(
            "Kekompakan tim sangat krusial bagi kemenangan pertandingan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kekompakan tim sangat krusial bagi kemenangan pertandingan.",
        audioToSpeak = "团队配合对比赛获胜至关重要。"
    ),
    Exercise(
        id = "u274_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "众所周知 坚持 运动 对 身体 益处 多多",
        targetPinyin = "Zhòngsuǒzhōuzhī jiānchí yùndòng duì shēntǐ yìchù duōduō",
        targetTranslation = "Sebagaimana diketahui umum, rutin olahraga banyak manfaatnya bagi tubuh.",
        options = listOf(
            "Sebagaimana diketahui umum, rutin olahraga banyak manfaatnya bagi tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebagaimana diketahui umum, rutin olahraga banyak manfaatnya bagi tubuh.",
        audioToSpeak = "众所周知坚持运动对身体益处多多。"
    ),
    Exercise(
        id = "u274_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "团队 配合 对 比赛 获胜 至关重要",
        targetPinyin = "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào",
        targetTranslation = "Kekompakan tim sangat krusial bagi kemenangan pertandingan.",
        sentenceWithBlank = "Kekompakan tim ________ bagi kemenangan pertandingan.",
        options = listOf("segala aspek", "sangat krusial", "sangat terkejut", "sebagaimana diketahui umum"),
        correctAnswer = "sangat krusial",
        audioToSpeak = "团队配合对比赛获胜至关重要。"
    ),
    Exercise(
        id = "u274_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kekompakan tim sangat krusial bagi kemenangan pertandingan.",
        targetHanzi = "团队 配合 对 比赛 获胜 至关重要",
        targetPinyin = "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào",
        wordChips = listOf("比赛:bǐsài", "对:duì", "获胜:huòshèng", "配合:pèihé", "团队:Tuánduì", "至关重要:zhìguānzhòngyào"),
        correctAnswer = "团队,配合,对,比赛,获胜,至关重要",
        illustrationRes = 0,
        audioToSpeak = "团队配合对比赛获胜至关重要。"
    ),
    Exercise(
        id = "u274_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebagaimana diketahui umum, rutin olahraga banyak manfaatnya bagi tubuh.",
        targetHanzi = "众所周知 坚持 运动 对 身体 益处 多多",
        targetPinyin = "Zhòngsuǒzhōuzhī jiānchí yùndòng duì shēntǐ yìchù duōduō",
        wordChips = listOf("多多:duōduō", "对:duì", "身体:shēntǐ", "运动:yùndòng", "坚持:jiānchí", "益处:yìchù", "众所周知:Zhòngsuǒzhōuzhī"),
        correctAnswer = "众所周知,坚持,运动,对,身体,益处,多多",
        audioToSpeak = "众所周知坚持运动对身体益处多多。"
    )
)

val bab274Stage1Part2Exercises = listOf(
    Exercise(
        id = "u274_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s1_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u274_s1_p2_p1_1", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s1_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u274_s1_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u274_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方方面面",
        targetPinyin = "fāngfāngmiànmiàn",
        targetTranslation = "segala aspek / berbagai sisi",
        correctAnswer = "segala aspek / berbagai sisi",
        audioToSpeak = "方方面面",
        pictureOptions = listOf(
            PictureOption("u274_s1_p2_p2_1", "segala aspek / berbagai sisi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u274_s1_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u274_s1_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u274_s1_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u274_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s1_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u274_s1_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u274_s1_p2_q3_pc1_opt2", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s1_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u274_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大吃一惊",
        targetPinyin = "dàchīyījīng",
        targetTranslation = "sangat terkejut",
        correctAnswer = "sangat terkejut",
        audioToSpeak = "大吃一惊",
        pictureOptions = listOf(
            PictureOption("u274_s1_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u274_s1_p2_q3_pc2_opt3", "sangat terkejut", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u274_s1_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u274_s1_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u274_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s1_p2_q3_1", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum"),
            MatchPairItem("u274_s1_p2_q3_2", "方方面面", "fāngfāngmiànmiàn", "segala aspek / berbagai sisi"),
            MatchPairItem("u274_s1_p2_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s1_p2_q3_4", "大吃一惊", "dàchīyījīng", "sangat terkejut")
        )
    ),
    Exercise(
        id = "u274_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagaimana diketahui umum",
        sentenceWithBlank = "众所周知 (________)",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        correctAnswer = "zhongsuozhouzhi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "s", "u", "i", "a", "e", "b", "d"),
        audioToSpeak = "众所周知"
    ),
    Exercise(
        id = "u274_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segala aspek / berbagai sisi",
        sentenceWithBlank = "方方面面 (________)",
        targetHanzi = "方方面面",
        targetPinyin = "fāngfāngmiànmiàn",
        correctAnswer = "fangfangmianmian",
        keyboardKeys = listOf("f", "a", "n", "g", "m", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "方方面面"
    ),
    Exercise(
        id = "u274_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "智能手机 已经 深入 我们 生活 的 方方面面",
        targetPinyin = "Zhìnéngshǒujī yǐjīng shēnrù wǒmen shēnghuó de fāngfāngmiànmiàn",
        targetTranslation = "Ponsel pintar sudah merasuk ke segala aspek kehidupan kita.",
        options = listOf(
            "Ponsel pintar sudah merasuk ke segala aspek kehidupan kita.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ponsel pintar sudah merasuk ke segala aspek kehidupan kita.",
        audioToSpeak = "智能手机已经深入我们生活的方方面面。"
    ),
    Exercise(
        id = "u274_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "良好的 第一印象 在 面试 中 至关重要",
        targetPinyin = "Liánghǎode dìyīyìnxiàng zài miànshì zhōng zhìguānzhòngyào",
        targetTranslation = "Kesan pertama yang baik sangat krusial dalam wawancara.",
        options = listOf(
            "Kesan pertama yang baik sangat krusial dalam wawancara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kesan pertama yang baik sangat krusial dalam wawancara.",
        audioToSpeak = "良好的第一印象在面试中至关重要。"
    ),
    Exercise(
        id = "u274_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "智能手机 已经 深入 我们 生活 的 方方面面",
        targetPinyin = "Zhìnéngshǒujī yǐjīng shēnrù wǒmen shēnghuó de fāngfāngmiànmiàn",
        targetTranslation = "Ponsel pintar sudah merasuk ke segala aspek kehidupan kita.",
        sentenceWithBlank = "Arti dari 「众所周知」 adalah ________.",
        options = listOf("sangat krusial", "segala aspek", "sebagaimana diketahui umum", "sangat terkejut"),
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "智能手机已经深入我们生活的方方面面。"
    ),
    Exercise(
        id = "u274_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel pintar sudah merasuk ke segala aspek kehidupan kita.",
        targetHanzi = "智能手机 已经 深入 我们 生活 的 方方面面",
        targetPinyin = "Zhìnéngshǒujī yǐjīng shēnrù wǒmen shēnghuó de fāngfāngmiànmiàn",
        wordChips = listOf("我们:wǒmen", "的:de", "智能手机:Zhìnéngshǒujī", "深入:shēnrù", "生活:shēnghuó", "方方面面:fāngfāngmiànmiàn", "已经:yǐjīng"),
        correctAnswer = "智能手机,已经,深入,我们,生活,的,方方面面",
        illustrationRes = 0,
        audioToSpeak = "智能手机已经深入我们生活的方方面面。"
    ),
    Exercise(
        id = "u274_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kesan pertama yang baik sangat krusial dalam wawancara.",
        targetHanzi = "良好的 第一印象 在 面试 中 至关重要",
        targetPinyin = "Liánghǎode dìyīyìnxiàng zài miànshì zhōng zhìguānzhòngyào",
        wordChips = listOf("在:zài", "至关重要:zhìguānzhòngyào", "中:zhōng", "第一印象:dìyīyìnxiàng", "面试:miànshì", "良好的:Liánghǎode"),
        correctAnswer = "良好的,第一印象,在,面试,中,至关重要",
        audioToSpeak = "良好的第一印象在面试中至关重要。"
    )
)
