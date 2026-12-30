package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 22 - Stage 7: Cepat, Lambat & Menuju
 * Kosakata: 快 (kuài), 慢 (màn), 往 (wǎng)
 */

val bab22Stage7Part1Exercises = listOf(
    Exercise(
        id = "u22_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "高铁跑得非常快",
        targetPinyin = "Gāotiě pǎode fēicháng kuài",
        targetTranslation = "Kereta cepat melaju sangat kencang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "高铁:Gāotiě", "跑得:pǎode", "快:kuài"),
        correctAnswer = "高铁,跑得,非常,快",
        audioToSpeak = "高铁跑得非常快。"
    ),
    Exercise(
        id = "u22_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请慢一点儿开车",
        targetPinyin = "Qǐng màn yìdiǎnr kāichē",
        targetTranslation = "Tolong menyetir lebih pelan sedikit.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一点儿:yìdiǎnr", "慢:màn", "开车:kāichē", "请:Qǐng"),
        correctAnswer = "请,慢,一点儿,开车",
        audioToSpeak = "请慢一点儿开车。"
    ),
    Exercise(
        id = "u22_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "高铁跑得非常快",
        targetPinyin = "Gāotiě pǎode fēicháng kuài",
        targetTranslation = "Kereta cepat melaju sangat kencang.",
        sentenceWithBlank = "____ 跑得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("高铁:Gāotiě", "快:kuài", "非常:fēicháng", "跑得:pǎode"),
        correctAnswer = "高铁,快",
        audioToSpeak = "高铁跑得非常快。"
    ),
    Exercise(
        id = "u22_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请慢一点儿开车",
        targetPinyin = "Qǐng màn yìdiǎnr kāichē",
        targetTranslation = "Tolong menyetir lebih pelan sedikit.",
        sentenceWithBlank = "____ 慢 一点儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "开车:kāichē", "一点儿:yìdiǎnr", "慢:màn"),
        correctAnswer = "请,开车",
        audioToSpeak = "请慢一点儿开车。"
    ),
    Exercise(
        id = "u22_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快",
        targetPinyin = "kuài",
        targetTranslation = "cepat",
        correctAnswer = "cepat",
        audioToSpeak = "快",
        pictureOptions = listOf(
            PictureOption("u22_s7_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u22_s7_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u22_s7_p1_p1_1", "cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u22_s7_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u22_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "慢",
        targetPinyin = "màn",
        targetTranslation = "lambat / pelan",
        correctAnswer = "lambat / pelan",
        audioToSpeak = "慢",
        pictureOptions = listOf(
            PictureOption("u22_s7_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u22_s7_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u22_s7_p1_p2_1", "lambat / pelan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u22_s7_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u22_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s7_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u22_s7_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u22_s7_p1_q3_pc1_opt2", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s7_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u22_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s7_p1_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u22_s7_p1_q3_pc2_opt4", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s7_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u22_s7_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u22_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s7_p1_q3_1", "快", "kuài", "cepat"),
            MatchPairItem("u22_s7_p1_q3_2", "慢", "màn", "lambat / pelan"),
            MatchPairItem("u22_s7_p1_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s7_p1_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cepat",
        sentenceWithBlank = "快 (________)",
        targetHanzi = "快",
        targetPinyin = "kuài",
        correctAnswer = "kuai",
        keyboardKeys = listOf("k", "u", "a", "i", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "快"
    ),
    Exercise(
        id = "u22_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lambat / pelan",
        sentenceWithBlank = "慢 (________)",
        targetHanzi = "慢",
        targetPinyin = "màn",
        correctAnswer = "man",
        keyboardKeys = listOf("m", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "慢"
    ),
    Exercise(
        id = "u22_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高铁 跑得 非常 快",
        targetPinyin = "Gāotiě pǎode fēicháng kuài",
        targetTranslation = "Kereta cepat melaju sangat kencang.",
        options = listOf(
            "Kereta cepat melaju sangat kencang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kereta cepat melaju sangat kencang.",
        audioToSpeak = "高铁跑得非常快。"
    ),
    Exercise(
        id = "u22_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 慢 一点儿 开车",
        targetPinyin = "Qǐng màn yìdiǎnr kāichē",
        targetTranslation = "Tolong menyetir lebih pelan sedikit.",
        options = listOf(
            "Tolong menyetir lebih pelan sedikit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong menyetir lebih pelan sedikit.",
        audioToSpeak = "请慢一点儿开车。"
    ),
    Exercise(
        id = "u22_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "高铁 跑得 非常 快",
        targetPinyin = "Gāotiě pǎode fēicháng kuài",
        targetTranslation = "Kereta cepat melaju sangat kencang.",
        sentenceWithBlank = "Kereta ________ melaju sangat kencang.",
        options = listOf("cepat", "halte", "bus kota", "kereta bawah tanah"),
        correctAnswer = "cepat",
        audioToSpeak = "高铁跑得非常快。"
    ),
    Exercise(
        id = "u22_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta cepat melaju sangat kencang.",
        targetHanzi = "高铁 跑得 非常 快",
        targetPinyin = "Gāotiě pǎode fēicháng kuài",
        wordChips = listOf("非常:fēicháng", "高铁:Gāotiě", "跑得:pǎode", "快:kuài"),
        correctAnswer = "高铁,跑得,非常,快",
        illustrationRes = 0,
        audioToSpeak = "高铁跑得非常快。"
    ),
    Exercise(
        id = "u22_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong menyetir lebih pelan sedikit.",
        targetHanzi = "请 慢 一点儿 开车",
        targetPinyin = "Qǐng màn yìdiǎnr kāichē",
        wordChips = listOf("一点儿:yìdiǎnr", "慢:màn", "开车:kāichē", "请:Qǐng"),
        correctAnswer = "请,慢,一点儿,开车",
        audioToSpeak = "请慢一点儿开车。"
    )
)

val bab22Stage7Part2Exercises = listOf(
    Exercise(
        id = "u22_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "慢",
        targetPinyin = "màn",
        targetTranslation = "lambat / pelan",
        correctAnswer = "lambat / pelan",
        audioToSpeak = "慢",
        pictureOptions = listOf(
            PictureOption("u22_s7_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u22_s7_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u22_s7_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u22_s7_p2_p1_1", "lambat / pelan", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u22_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往",
        targetPinyin = "wǎng",
        targetTranslation = "menuju / ke arah",
        correctAnswer = "menuju / ke arah",
        audioToSpeak = "往",
        pictureOptions = listOf(
            PictureOption("u22_s7_p2_p2_1", "menuju / ke arah", "", R.drawable.art_gram_future, true),
            PictureOption("u22_s7_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u22_s7_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u22_s7_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u22_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s7_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u22_s7_p2_q3_pc1_opt1", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s7_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u22_s7_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u22_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s7_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u22_s7_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u22_s7_p2_q3_pc2_opt3", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s7_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u22_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s7_p2_q3_1", "慢", "màn", "lambat / pelan"),
            MatchPairItem("u22_s7_p2_q3_2", "往", "wǎng", "menuju / ke arah"),
            MatchPairItem("u22_s7_p2_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s7_p2_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lambat / pelan",
        sentenceWithBlank = "慢 (________)",
        targetHanzi = "慢",
        targetPinyin = "màn",
        correctAnswer = "man",
        keyboardKeys = listOf("m", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "慢"
    ),
    Exercise(
        id = "u22_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menuju / ke arah",
        sentenceWithBlank = "往 (________)",
        targetHanzi = "往",
        targetPinyin = "wǎng",
        correctAnswer = "wang",
        keyboardKeys = listOf("w", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "往"
    ),
    Exercise(
        id = "u22_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请往 前走 看到 红绿灯 再往 左拐",
        targetPinyin = "Qǐngwǎng qiánzǒu kàndào hónglǜdēng zàiwǎng zuǒguǎi",
        targetTranslation = "Jalan lurus ke depan, setelah lampu merah belok kiri.",
        options = listOf(
            "Jalan lurus ke depan, setelah lampu merah belok kiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan lurus ke depan, setelah lampu merah belok kiri.",
        audioToSpeak = "请往前走看到红绿灯再往左拐。"
    ),
    Exercise(
        id = "u22_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 过得 真快 转眼 就到 周末了",
        targetPinyin = "Shíjiān guòde zhēnkuài zhuǎnyǎn jiùdào zhōumòle",
        targetTranslation = "Waktu berlalu cepat sekali, sekejap sudah akhir pekan.",
        options = listOf(
            "Waktu berlalu cepat sekali, sekejap sudah akhir pekan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu berlalu cepat sekali, sekejap sudah akhir pekan.",
        audioToSpeak = "时间过得真快转眼就到周末了。"
    ),
    Exercise(
        id = "u22_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请往 前走 看到 红绿灯 再往 左拐",
        targetPinyin = "Qǐngwǎng qiánzǒu kàndào hónglǜdēng zàiwǎng zuǒguǎi",
        targetTranslation = "Jalan lurus ke depan, setelah lampu merah belok kiri.",
        sentenceWithBlank = "Arti dari 「慢」 adalah ________.",
        options = listOf("bus kota", "lambat", "kereta bawah tanah", "halte"),
        correctAnswer = "lambat",
        audioToSpeak = "请往前走看到红绿灯再往左拐。"
    ),
    Exercise(
        id = "u22_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan lurus ke depan, setelah lampu merah belok kiri.",
        targetHanzi = "请往 前走 看到 红绿灯 再往 左拐",
        targetPinyin = "Qǐngwǎng qiánzǒu kàndào hónglǜdēng zàiwǎng zuǒguǎi",
        wordChips = listOf("红绿灯:hónglǜdēng", "看到:kàndào", "请往:Qǐngwǎng", "再往:zàiwǎng", "前走:qiánzǒu", "左拐:zuǒguǎi"),
        correctAnswer = "请往,前走,看到,红绿灯,再往,左拐",
        illustrationRes = 0,
        audioToSpeak = "请往前走看到红绿灯再往左拐。"
    ),
    Exercise(
        id = "u22_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Waktu berlalu cepat sekali, sekejap sudah akhir pekan.",
        targetHanzi = "时间 过得 真快 转眼 就到 周末了",
        targetPinyin = "Shíjiān guòde zhēnkuài zhuǎnyǎn jiùdào zhōumòle",
        wordChips = listOf("就到:jiùdào", "时间:Shíjiān", "周末了:zhōumòle", "真快:zhēnkuài", "过得:guòde", "转眼:zhuǎnyǎn"),
        correctAnswer = "时间,过得,真快,转眼,就到,周末了",
        audioToSpeak = "时间过得真快转眼就到周末了。"
    )
)
