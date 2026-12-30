package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 238 - Stage 6: Bebas Pajak, Restitusi & Memilih
 * Kosakata: 免税 (miǎnshuì), 退税 (tuìshuì), 投票 (tóupiào)
 */

val bab238Stage6Part1Exercises = listOf(
    Exercise(
        id = "u238_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "朋友托我在机场免税店买香水",
        targetPinyin = "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ",
        targetTranslation = "Teman menitip saya membeli parfum di toko bebas bea bandara.",
        dialogueSpeakerText = "在机场办理退税需要出示发票",
        dialogueSpeakerPinyin = "Zài jīchǎng bànlǐ tuìshuì xūyào chūshì fāpiào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "机场:jīchǎng", "香水:xiāngshuǐ", "朋友:Péngyou", "买:mǎi", "免税店:miǎnshuìdiàn", "托我:tuōwǒ"),
        correctAnswer = "朋友,托我,在,机场,免税店,买,香水",
        audioToSpeak = "朋友托我在机场免税店买香水。"
    ),
    Exercise(
        id = "u238_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在机场办理退税需要出示发票",
        targetPinyin = "Zài jīchǎng bànlǐ tuìshuì xūyào chūshì fāpiào",
        targetTranslation = "Mengurus pengembalian pajak di bandara perlu menunjukkan struk.",
        dialogueSpeakerText = "朋友托我在机场免税店买香水",
        dialogueSpeakerPinyin = "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("退税:tuìshuì", "需要:xūyào", "机场:jīchǎng", "办理:bànlǐ", "发票:fāpiào", "在:Zài", "出示:chūshì"),
        correctAnswer = "在,机场,办理,退税,需要,出示,发票",
        audioToSpeak = "在机场办理退税需要出示发票。"
    ),
    Exercise(
        id = "u238_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "朋友托我在机场免税店买香水",
        targetPinyin = "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ",
        targetTranslation = "Teman menitip saya membeli parfum di toko bebas bea bandara.",
        sentenceWithBlank = "____ 托我 在 机场 免税店 买 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("朋友:Péngyou", "香水:xiāngshuǐ", "在:zài", "机场:jīchǎng"),
        correctAnswer = "朋友,香水",
        audioToSpeak = "朋友托我在机场免税店买香水。"
    ),
    Exercise(
        id = "u238_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在机场办理退税需要出示发票",
        targetPinyin = "Zài jīchǎng bànlǐ tuìshuì xūyào chūshì fāpiào",
        targetTranslation = "Mengurus pengembalian pajak di bandara perlu menunjukkan struk.",
        sentenceWithBlank = "____ 机场 办理 退税 需要 出示 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "发票:fāpiào", "退税:tuìshuì", "需要:xūyào"),
        correctAnswer = "在,发票",
        audioToSpeak = "在机场办理退税需要出示发票。"
    ),
    Exercise(
        id = "u238_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "免税",
        targetPinyin = "miǎnshuì",
        targetTranslation = "bebas bea / bebas pajak",
        correctAnswer = "bebas bea / bebas pajak",
        audioToSpeak = "免税",
        pictureOptions = listOf(
            PictureOption("u238_s6_p1_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u238_s6_p1_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u238_s6_p1_p1_1", "bebas bea / bebas pajak", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s6_p1_p1_3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u238_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退税",
        targetPinyin = "tuìshuì",
        targetTranslation = "pengembalian pajak",
        correctAnswer = "pengembalian pajak",
        audioToSpeak = "退税",
        pictureOptions = listOf(
            PictureOption("u238_s6_p1_p2_1", "pengembalian pajak", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s6_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u238_s6_p1_p2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u238_s6_p1_p2_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u238_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s6_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u238_s6_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u238_s6_p1_q3_pc1_opt2", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s6_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u238_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s6_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u238_s6_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u238_s6_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u238_s6_p1_q3_pc2_opt4", "harta / properti", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s6_p1_q3_1", "免税", "miǎnshuì", "bebas bea / bebas pajak"),
            MatchPairItem("u238_s6_p1_q3_2", "退税", "tuìshuì", "pengembalian pajak"),
            MatchPairItem("u238_s6_p1_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s6_p1_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bebas bea / bebas pajak",
        sentenceWithBlank = "免税 (________)",
        targetHanzi = "免税",
        targetPinyin = "miǎnshuì",
        correctAnswer = "mianshui",
        keyboardKeys = listOf("m", "i", "a", "n", "s", "h", "u", "e", "o", "b", "d", "g"),
        audioToSpeak = "免税"
    ),
    Exercise(
        id = "u238_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengembalian pajak",
        sentenceWithBlank = "退税 (________)",
        targetHanzi = "退税",
        targetPinyin = "tuìshuì",
        correctAnswer = "tuishui",
        keyboardKeys = listOf("t", "u", "i", "s", "h", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "退税"
    ),
    Exercise(
        id = "u238_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 托我 在 机场 免税店 买 香水",
        targetPinyin = "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ",
        targetTranslation = "Teman menitip saya membeli parfum di toko bebas bea bandara.",
        options = listOf(
            "Teman menitip saya membeli parfum di toko bebas bea bandara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman menitip saya membeli parfum di toko bebas bea bandara.",
        audioToSpeak = "朋友托我在机场免税店买香水。"
    ),
    Exercise(
        id = "u238_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 机场 办理 退税 需要 出示 发票",
        targetPinyin = "Zài jīchǎng bànlǐ tuìshuì xūyào chūshì fāpiào",
        targetTranslation = "Mengurus pengembalian pajak di bandara perlu menunjukkan struk.",
        options = listOf(
            "Mengurus pengembalian pajak di bandara perlu menunjukkan struk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengurus pengembalian pajak di bandara perlu menunjukkan struk.",
        audioToSpeak = "在机场办理退税需要出示发票。"
    ),
    Exercise(
        id = "u238_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "朋友 托我 在 机场 免税店 买 香水",
        targetPinyin = "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ",
        targetTranslation = "Teman menitip saya membeli parfum di toko bebas bea bandara.",
        sentenceWithBlank = "Teman menitip saya membeli parfum di toko ________ bandara.",
        options = listOf("harta", "kekayaan", "keuangan", "bebas bea"),
        correctAnswer = "bebas bea",
        audioToSpeak = "朋友托我在机场免税店买香水。"
    ),
    Exercise(
        id = "u238_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman menitip saya membeli parfum di toko bebas bea bandara.",
        targetHanzi = "朋友 托我 在 机场 免税店 买 香水",
        targetPinyin = "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ",
        wordChips = listOf("在:zài", "机场:jīchǎng", "香水:xiāngshuǐ", "朋友:Péngyou", "买:mǎi", "免税店:miǎnshuìdiàn", "托我:tuōwǒ"),
        correctAnswer = "朋友,托我,在,机场,免税店,买,香水",
        illustrationRes = 0,
        audioToSpeak = "朋友托我在机场免税店买香水。"
    ),
    Exercise(
        id = "u238_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mengurus pengembalian pajak di bandara perlu menunjukkan struk.",
        targetHanzi = "在 机场 办理 退税 需要 出示 发票",
        targetPinyin = "Zài jīchǎng bànlǐ tuìshuì xūyào chūshì fāpiào",
        wordChips = listOf("退税:tuìshuì", "需要:xūyào", "机场:jīchǎng", "办理:bànlǐ", "发票:fāpiào", "在:Zài", "出示:chūshì"),
        correctAnswer = "在,机场,办理,退税,需要,出示,发票",
        audioToSpeak = "在机场办理退税需要出示发票。"
    )
)

val bab238Stage6Part2Exercises = listOf(
    Exercise(
        id = "u238_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退税",
        targetPinyin = "tuìshuì",
        targetTranslation = "pengembalian pajak",
        correctAnswer = "pengembalian pajak",
        audioToSpeak = "退税",
        pictureOptions = listOf(
            PictureOption("u238_s6_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u238_s6_p2_p1_1", "pengembalian pajak", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s6_p2_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u238_s6_p2_p1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u238_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投票",
        targetPinyin = "tóupiào",
        targetTranslation = "memberikan suara / voting",
        correctAnswer = "memberikan suara / voting",
        audioToSpeak = "投票",
        pictureOptions = listOf(
            PictureOption("u238_s6_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u238_s6_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u238_s6_p2_p2_1", "memberikan suara / voting", "", R.drawable.art_action_listen, true),
            PictureOption("u238_s6_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u238_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s6_p2_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u238_s6_p2_q3_pc1_opt3", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u238_s6_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u238_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s6_p2_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u238_s6_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u238_s6_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u238_s6_p2_q3_pc2_opt3", "harta / properti", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s6_p2_q3_1", "退税", "tuìshuì", "pengembalian pajak"),
            MatchPairItem("u238_s6_p2_q3_2", "投票", "tóupiào", "memberikan suara / voting"),
            MatchPairItem("u238_s6_p2_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s6_p2_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengembalian pajak",
        sentenceWithBlank = "退税 (________)",
        targetHanzi = "退税",
        targetPinyin = "tuìshuì",
        correctAnswer = "tuishui",
        keyboardKeys = listOf("t", "u", "i", "s", "h", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "退税"
    ),
    Exercise(
        id = "u238_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberikan suara / voting",
        sentenceWithBlank = "投票 (________)",
        targetHanzi = "投票",
        targetPinyin = "tóupiào",
        correctAnswer = "toupiao",
        keyboardKeys = listOf("t", "o", "u", "p", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "投票"
    ),
    Exercise(
        id = "u238_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 正在 投票 决定 团建 地点",
        targetPinyin = "Dàjiā zhèngzài tóupiào juédìng tuánjiàn dìdiǎn",
        targetTranslation = "Semua orang sedang voting menentukan lokasi acara kebersamaan tim.",
        options = listOf(
            "Semua orang sedang voting menentukan lokasi acara kebersamaan tim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang sedang voting menentukan lokasi acara kebersamaan tim.",
        audioToSpeak = "大家正在投票决定团建地点。"
    ),
    Exercise(
        id = "u238_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离境 前 记得 留出 时间 去 退税",
        targetPinyin = "Líjìng qián jìde liúchū shíjiān qù tuìshuì",
        targetTranslation = "Sebelum keberangkatan, ingat sisakan waktu untuk mengurus pengembalian pajak.",
        options = listOf(
            "Sebelum keberangkatan, ingat sisakan waktu untuk mengurus pengembalian pajak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum keberangkatan, ingat sisakan waktu untuk mengurus pengembalian pajak.",
        audioToSpeak = "离境前记得留出时间去退税。"
    ),
    Exercise(
        id = "u238_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 正在 投票 决定 团建 地点",
        targetPinyin = "Dàjiā zhèngzài tóupiào juédìng tuánjiàn dìdiǎn",
        targetTranslation = "Semua orang sedang voting menentukan lokasi acara kebersamaan tim.",
        sentenceWithBlank = "Arti dari 「退税」 adalah ________.",
        options = listOf("harta", "keuangan", "pengembalian pajak", "kekayaan"),
        correctAnswer = "pengembalian pajak",
        audioToSpeak = "大家正在投票决定团建地点。"
    ),
    Exercise(
        id = "u238_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang sedang voting menentukan lokasi acara kebersamaan tim.",
        targetHanzi = "大家 正在 投票 决定 团建 地点",
        targetPinyin = "Dàjiā zhèngzài tóupiào juédìng tuánjiàn dìdiǎn",
        wordChips = listOf("团建:tuánjiàn", "地点:dìdiǎn", "大家:Dàjiā", "投票:tóupiào", "正在:zhèngzài", "决定:juédìng"),
        correctAnswer = "大家,正在,投票,决定,团建,地点",
        illustrationRes = 0,
        audioToSpeak = "大家正在投票决定团建地点。"
    ),
    Exercise(
        id = "u238_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum keberangkatan, ingat sisakan waktu untuk mengurus pengembalian pajak.",
        targetHanzi = "离境 前 记得 留出 时间 去 退税",
        targetPinyin = "Líjìng qián jìde liúchū shíjiān qù tuìshuì",
        wordChips = listOf("前:qián", "离境:Líjìng", "时间:shíjiān", "记得:jìde", "留出:liúchū", "退税:tuìshuì", "去:qù"),
        correctAnswer = "离境,前,记得,留出,时间,去,退税",
        audioToSpeak = "离境前记得留出时间去退税。"
    )
)
