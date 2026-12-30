package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 238 - Stage 7: Lotere & Sosis
 * Kosakata: 彩票 (cǎipiào), 香肠 (xiāngcháng)
 */

val bab238Stage7Part1Exercises = listOf(
    Exercise(
        id = "u238_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他偶尔买一张彩票碰碰运气",
        targetPinyin = "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì",
        targetTranslation = "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.",
        dialogueSpeakerText = "早餐我喜欢吃煎蛋配烤香肠",
        dialogueSpeakerPinyin = "Zǎocān wǒ xǐhuan chī jiāndàn pèi kǎo xiāngcháng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("碰碰:pèngpeng", "运气:yùnqì", "他:Tā", "一张:yìzhāng", "买:mǎi", "偶尔:ǒu'ěr", "彩票:cǎipiào"),
        correctAnswer = "他,偶尔,买,一张,彩票,碰碰,运气",
        audioToSpeak = "他偶尔买一张彩票碰碰运气。"
    ),
    Exercise(
        id = "u238_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早餐我喜欢吃煎蛋配烤香肠",
        targetPinyin = "Zǎocān wǒ xǐhuan chī jiāndàn pèi kǎo xiāngcháng",
        targetTranslation = "Untuk sarapan, saya suka makan telur goreng dengan sosis panggang.",
        dialogueSpeakerText = "他偶尔买一张彩票碰碰运气",
        dialogueSpeakerPinyin = "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("烤:kǎo", "吃:chī", "喜欢:xǐhuan", "配:pèi", "早餐:Zǎocān", "煎蛋:jiāndàn", "我:wǒ", "香肠:xiāngcháng"),
        correctAnswer = "早餐,我,喜欢,吃,煎蛋,配,烤,香肠",
        audioToSpeak = "早餐我喜欢吃煎蛋配烤香肠。"
    ),
    Exercise(
        id = "u238_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他偶尔买一张彩票碰碰运气",
        targetPinyin = "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì",
        targetTranslation = "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.",
        sentenceWithBlank = "____ 偶尔 买 一张 彩票 碰碰 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "运气:yùnqì", "碰碰:pèngpeng", "一张:yìzhāng"),
        correctAnswer = "他,运气",
        audioToSpeak = "他偶尔买一张彩票碰碰运气。"
    ),
    Exercise(
        id = "u238_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早餐我喜欢吃煎蛋配烤香肠",
        targetPinyin = "Zǎocān wǒ xǐhuan chī jiāndàn pèi kǎo xiāngcháng",
        targetTranslation = "Untuk sarapan, saya suka makan telur goreng dengan sosis panggang.",
        sentenceWithBlank = "____ 我 喜欢 吃 煎蛋 配 烤 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早餐:Zǎocān", "香肠:xiāngcháng", "烤:kǎo", "吃:chī"),
        correctAnswer = "早餐,香肠",
        audioToSpeak = "早餐我喜欢吃煎蛋配烤香肠。"
    ),
    Exercise(
        id = "u238_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彩票",
        targetPinyin = "cǎipiào",
        targetTranslation = "tiket lotere",
        correctAnswer = "tiket lotere",
        audioToSpeak = "彩票",
        pictureOptions = listOf(
            PictureOption("u238_s7_p1_p1_1", "tiket lotere", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u238_s7_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u238_s7_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u238_s7_p1_p1_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u238_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香肠",
        targetPinyin = "xiāngcháng",
        targetTranslation = "sosis",
        correctAnswer = "sosis",
        audioToSpeak = "香肠",
        pictureOptions = listOf(
            PictureOption("u238_s7_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u238_s7_p1_p2_1", "sosis", "", R.drawable.art_body_nose, true),
            PictureOption("u238_s7_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u238_s7_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u238_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s7_p1_q3_pc1_opt4", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s7_p1_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u238_s7_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u238_s7_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u238_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s7_p1_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u238_s7_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u238_s7_p1_q3_pc2_opt4", "harta / properti", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s7_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u238_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s7_p1_q3_1", "彩票", "cǎipiào", "tiket lotere"),
            MatchPairItem("u238_s7_p1_q3_2", "香肠", "xiāngcháng", "sosis"),
            MatchPairItem("u238_s7_p1_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s7_p1_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiket lotere",
        sentenceWithBlank = "彩票 (________)",
        targetHanzi = "彩票",
        targetPinyin = "cǎipiào",
        correctAnswer = "caipiao",
        keyboardKeys = listOf("c", "a", "i", "p", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "彩票"
    ),
    Exercise(
        id = "u238_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sosis",
        sentenceWithBlank = "香肠 (________)",
        targetHanzi = "香肠",
        targetPinyin = "xiāngcháng",
        correctAnswer = "xiangchang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "h", "e", "o", "u", "b", "d"),
        audioToSpeak = "香肠"
    ),
    Exercise(
        id = "u238_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 偶尔 买 一张 彩票 碰碰 运气",
        targetPinyin = "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì",
        targetTranslation = "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.",
        options = listOf(
            "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.",
        audioToSpeak = "他偶尔买一张彩票碰碰运气。"
    ),
    Exercise(
        id = "u238_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早餐 我 喜欢 吃 煎蛋 配 烤 香肠",
        targetPinyin = "Zǎocān wǒ xǐhuan chī jiāndàn pèi kǎo xiāngcháng",
        targetTranslation = "Untuk sarapan, saya suka makan telur goreng dengan sosis panggang.",
        options = listOf(
            "Untuk sarapan, saya suka makan telur goreng dengan sosis panggang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Untuk sarapan, saya suka makan telur goreng dengan sosis panggang.",
        audioToSpeak = "早餐我喜欢吃煎蛋配烤香肠。"
    ),
    Exercise(
        id = "u238_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 偶尔 买 一张 彩票 碰碰 运气",
        targetPinyin = "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì",
        targetTranslation = "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.",
        sentenceWithBlank = "Dia sesekali membeli selembar ________ untuk mengadu peruntungan.",
        options = listOf("tiket lotere", "keuangan", "kekayaan", "harta"),
        correctAnswer = "tiket lotere",
        audioToSpeak = "他偶尔买一张彩票碰碰运气。"
    ),
    Exercise(
        id = "u238_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.",
        targetHanzi = "他 偶尔 买 一张 彩票 碰碰 运气",
        targetPinyin = "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì",
        wordChips = listOf("碰碰:pèngpeng", "运气:yùnqì", "他:Tā", "一张:yìzhāng", "买:mǎi", "偶尔:ǒu'ěr", "彩票:cǎipiào"),
        correctAnswer = "他,偶尔,买,一张,彩票,碰碰,运气",
        illustrationRes = 0,
        audioToSpeak = "他偶尔买一张彩票碰碰运气。"
    ),
    Exercise(
        id = "u238_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Untuk sarapan, saya suka makan telur goreng dengan sosis panggang.",
        targetHanzi = "早餐 我 喜欢 吃 煎蛋 配 烤 香肠",
        targetPinyin = "Zǎocān wǒ xǐhuan chī jiāndàn pèi kǎo xiāngcháng",
        wordChips = listOf("烤:kǎo", "吃:chī", "喜欢:xǐhuan", "配:pèi", "早餐:Zǎocān", "煎蛋:jiāndàn", "我:wǒ", "香肠:xiāngcháng"),
        correctAnswer = "早餐,我,喜欢,吃,煎蛋,配,烤,香肠",
        audioToSpeak = "早餐我喜欢吃煎蛋配烤香肠。"
    )
)

val bab238Stage7Part2Exercises = listOf(
    Exercise(
        id = "u238_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彩票",
        targetPinyin = "cǎipiào",
        targetTranslation = "tiket lotere",
        correctAnswer = "tiket lotere",
        audioToSpeak = "彩票",
        pictureOptions = listOf(
            PictureOption("u238_s7_p2_p1_1", "tiket lotere", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u238_s7_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u238_s7_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u238_s7_p2_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u238_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香肠",
        targetPinyin = "xiāngcháng",
        targetTranslation = "sosis",
        correctAnswer = "sosis",
        audioToSpeak = "香肠",
        pictureOptions = listOf(
            PictureOption("u238_s7_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u238_s7_p2_p2_1", "sosis", "", R.drawable.art_body_nose, true),
            PictureOption("u238_s7_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u238_s7_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u238_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s7_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u238_s7_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u238_s7_p2_q3_pc1_opt1", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s7_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u238_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s7_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u238_s7_p2_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u238_s7_p2_q3_pc2_opt3", "harta / properti", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s7_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u238_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s7_p2_q3_1", "彩票", "cǎipiào", "tiket lotere"),
            MatchPairItem("u238_s7_p2_q3_2", "香肠", "xiāngcháng", "sosis"),
            MatchPairItem("u238_s7_p2_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s7_p2_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiket lotere",
        sentenceWithBlank = "彩票 (________)",
        targetHanzi = "彩票",
        targetPinyin = "cǎipiào",
        correctAnswer = "caipiao",
        keyboardKeys = listOf("c", "a", "i", "p", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "彩票"
    ),
    Exercise(
        id = "u238_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sosis",
        sentenceWithBlank = "香肠 (________)",
        targetHanzi = "香肠",
        targetPinyin = "xiāngcháng",
        correctAnswer = "xiangchang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "h", "e", "o", "u", "b", "d"),
        audioToSpeak = "香肠"
    ),
    Exercise(
        id = "u238_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冰箱 里 还 剩下 两根 广式 香肠",
        targetPinyin = "Bīngxiāng lǐ hái shèngxià liǎnggēn Guǎngshì xiāngcháng",
        targetTranslation = "Di dalam kulkas masih tersisa dua batang sosis gaya Kanton.",
        options = listOf(
            "Di dalam kulkas masih tersisa dua batang sosis gaya Kanton.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam kulkas masih tersisa dua batang sosis gaya Kanton.",
        audioToSpeak = "冰箱里还剩下两根广式香肠。"
    ),
    Exercise(
        id = "u238_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中 彩票 的 概率 其实 非常 低",
        targetPinyin = "Zhòng cǎipiào de gàilǜ qíshí fēicháng dī",
        targetTranslation = "Kemungkinan memenangkan lotere sebenarnya sangat rendah.",
        options = listOf(
            "Kemungkinan memenangkan lotere sebenarnya sangat rendah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemungkinan memenangkan lotere sebenarnya sangat rendah.",
        audioToSpeak = "中彩票的概率其实非常低。"
    ),
    Exercise(
        id = "u238_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "冰箱 里 还 剩下 两根 广式 香肠",
        targetPinyin = "Bīngxiāng lǐ hái shèngxià liǎnggēn Guǎngshì xiāngcháng",
        targetTranslation = "Di dalam kulkas masih tersisa dua batang sosis gaya Kanton.",
        sentenceWithBlank = "Arti dari 「彩票」 adalah ________.",
        options = listOf("harta", "keuangan", "kekayaan", "tiket lotere"),
        correctAnswer = "tiket lotere",
        audioToSpeak = "冰箱里还剩下两根广式香肠。"
    ),
    Exercise(
        id = "u238_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kulkas masih tersisa dua batang sosis gaya Kanton.",
        targetHanzi = "冰箱 里 还 剩下 两根 广式 香肠",
        targetPinyin = "Bīngxiāng lǐ hái shèngxià liǎnggēn Guǎngshì xiāngcháng",
        wordChips = listOf("广式:Guǎngshì", "里:lǐ", "还:hái", "剩下:shèngxià", "冰箱:Bīngxiāng", "香肠:xiāngcháng", "两根:liǎnggēn"),
        correctAnswer = "冰箱,里,还,剩下,两根,广式,香肠",
        illustrationRes = 0,
        audioToSpeak = "冰箱里还剩下两根广式香肠。"
    ),
    Exercise(
        id = "u238_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kemungkinan memenangkan lotere sebenarnya sangat rendah.",
        targetHanzi = "中 彩票 的 概率 其实 非常 低",
        targetPinyin = "Zhòng cǎipiào de gàilǜ qíshí fēicháng dī",
        wordChips = listOf("彩票:cǎipiào", "非常:fēicháng", "的:de", "概率:gàilǜ", "中:Zhòng", "低:dī", "其实:qíshí"),
        correctAnswer = "中,彩票,的,概率,其实,非常,低",
        audioToSpeak = "中彩票的概率其实非常低。"
    )
)
