package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 7: Satuan Mata Uang
 * Kosakata: 块 (kuài), 元 (yuán)
 */

val bab3Stage7Part1Exercises = listOf(
    Exercise(
        id = "u3_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这杯茶十块",
        targetPinyin = "Zhè bēi chá shí kuài",
        targetTranslation = "Secangkir teh ini sepuluh yuan.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("杯:bēi", "这:Zhè", "茶:chá", "十:shí", "块:kuài"),
        correctAnswer = "这,杯,茶,十,块",
        audioToSpeak = "这杯茶十块。"
    ),
    Exercise(
        id = "u3_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "门票五十元一张",
        targetPinyin = "Ménpiào wǔshí yuán yìzhāng",
        targetTranslation = "Tiket masuk lima puluh yuan per lembar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一张:yìzhāng", "门票:Ménpiào", "五十:wǔshí", "元:yuán"),
        correctAnswer = "门票,五十,元,一张",
        audioToSpeak = "门票五十元一张。"
    ),
    Exercise(
        id = "u3_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这杯茶十块",
        targetPinyin = "Zhè bēi chá shí kuài",
        targetTranslation = "Secangkir teh ini sepuluh yuan.",
        sentenceWithBlank = "____ 杯 茶 十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "块:kuài", "杯:bēi", "茶:chá"),
        correctAnswer = "这,块",
        audioToSpeak = "这杯茶十块。"
    ),
    Exercise(
        id = "u3_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "门票五十元一张",
        targetPinyin = "Ménpiào wǔshí yuán yìzhāng",
        targetTranslation = "Tiket masuk lima puluh yuan per lembar.",
        sentenceWithBlank = "____ 五十 元 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("门票:Ménpiào", "一张:yìzhāng", "五十:wǔshí", "元:yuán"),
        correctAnswer = "门票,一张",
        audioToSpeak = "门票五十元一张。"
    ),
    Exercise(
        id = "u3_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "块",
        targetPinyin = "kuài",
        targetTranslation = "yuan (lisan)",
        correctAnswer = "yuan (lisan)",
        audioToSpeak = "块",
        pictureOptions = listOf(
            PictureOption("u3_s7_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u3_s7_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u3_s7_p1_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u3_s7_p1_p1_1", "yuan (lisan)", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u3_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元",
        targetPinyin = "yuán",
        targetTranslation = "yuan (resmi)",
        correctAnswer = "yuan (resmi)",
        audioToSpeak = "元",
        pictureOptions = listOf(
            PictureOption("u3_s7_p1_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u3_s7_p1_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u3_s7_p1_p2_1", "yuan (resmi)", "", R.drawable.art_law_court, true),
            PictureOption("u3_s7_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u3_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s7_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u3_s7_p1_q3_pc1_opt2", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s7_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u3_s7_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u3_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s7_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u3_s7_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u3_s7_p1_q3_pc2_opt4", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s7_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u3_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s7_p1_q3_1", "块", "kuài", "yuan (lisan)"),
            MatchPairItem("u3_s7_p1_q3_2", "元", "yuán", "yuan (resmi)"),
            MatchPairItem("u3_s7_p1_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s7_p1_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yuan (lisan)",
        sentenceWithBlank = "块 (________)",
        targetHanzi = "块",
        targetPinyin = "kuài",
        correctAnswer = "kuai",
        keyboardKeys = listOf("k", "u", "a", "i", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "块"
    ),
    Exercise(
        id = "u3_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yuan (resmi)",
        sentenceWithBlank = "元 (________)",
        targetHanzi = "元",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "元"
    ),
    Exercise(
        id = "u3_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 杯 茶 十 块",
        targetPinyin = "Zhè bēi chá shí kuài",
        targetTranslation = "Secangkir teh ini sepuluh yuan.",
        options = listOf(
            "Secangkir teh ini sepuluh yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Secangkir teh ini sepuluh yuan.",
        audioToSpeak = "这杯茶十块。"
    ),
    Exercise(
        id = "u3_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "门票 五十 元 一张",
        targetPinyin = "Ménpiào wǔshí yuán yìzhāng",
        targetTranslation = "Tiket masuk lima puluh yuan per lembar.",
        options = listOf(
            "Tiket masuk lima puluh yuan per lembar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tiket masuk lima puluh yuan per lembar.",
        audioToSpeak = "门票五十元一张。"
    ),
    Exercise(
        id = "u3_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 杯 茶 十 块",
        targetPinyin = "Zhè bēi chá shí kuài",
        targetTranslation = "Secangkir teh ini sepuluh yuan.",
        sentenceWithBlank = "Secangkir teh ini sepuluh ________.",
        options = listOf("satu", "tiga", "dua", "yuan (lisan)"),
        correctAnswer = "yuan (lisan)",
        audioToSpeak = "这杯茶十块。"
    ),
    Exercise(
        id = "u3_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Secangkir teh ini sepuluh yuan.",
        targetHanzi = "这 杯 茶 十 块",
        targetPinyin = "Zhè bēi chá shí kuài",
        wordChips = listOf("杯:bēi", "这:Zhè", "茶:chá", "十:shí", "块:kuài"),
        correctAnswer = "这,杯,茶,十,块",
        illustrationRes = 0,
        audioToSpeak = "这杯茶十块。"
    ),
    Exercise(
        id = "u3_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tiket masuk lima puluh yuan per lembar.",
        targetHanzi = "门票 五十 元 一张",
        targetPinyin = "Ménpiào wǔshí yuán yìzhāng",
        wordChips = listOf("一张:yìzhāng", "门票:Ménpiào", "五十:wǔshí", "元:yuán"),
        correctAnswer = "门票,五十,元,一张",
        audioToSpeak = "门票五十元一张。"
    )
)

val bab3Stage7Part2Exercises = listOf(
    Exercise(
        id = "u3_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "块",
        targetPinyin = "kuài",
        targetTranslation = "yuan (lisan)",
        correctAnswer = "yuan (lisan)",
        audioToSpeak = "块",
        pictureOptions = listOf(
            PictureOption("u3_s7_p2_p1_1", "yuan (lisan)", "", R.drawable.art_yuan_currency, true),
            PictureOption("u3_s7_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u3_s7_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u3_s7_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u3_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元",
        targetPinyin = "yuán",
        targetTranslation = "yuan (resmi)",
        correctAnswer = "yuan (resmi)",
        audioToSpeak = "元",
        pictureOptions = listOf(
            PictureOption("u3_s7_p2_p2_1", "yuan (resmi)", "", R.drawable.art_law_court, true),
            PictureOption("u3_s7_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u3_s7_p2_p2_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u3_s7_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u3_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s7_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u3_s7_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u3_s7_p2_q3_pc1_opt3", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s7_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u3_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s7_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u3_s7_p2_q3_pc2_opt2", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s7_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u3_s7_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u3_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s7_p2_q3_1", "块", "kuài", "yuan (lisan)"),
            MatchPairItem("u3_s7_p2_q3_2", "元", "yuán", "yuan (resmi)"),
            MatchPairItem("u3_s7_p2_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s7_p2_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yuan (lisan)",
        sentenceWithBlank = "块 (________)",
        targetHanzi = "块",
        targetPinyin = "kuài",
        correctAnswer = "kuai",
        keyboardKeys = listOf("k", "u", "a", "i", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "块"
    ),
    Exercise(
        id = "u3_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yuan (resmi)",
        sentenceWithBlank = "元 (________)",
        targetHanzi = "元",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "元"
    ),
    Exercise(
        id = "u3_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这碗 牛肉面 一共 二十 块 钱",
        targetPinyin = "Zhèwǎn niúròumiàn yígòng èrshí kuài qián",
        targetTranslation = "Semangkuk mi daging sapi ini total dua puluh yuan.",
        options = listOf(
            "Semangkuk mi daging sapi ini total dua puluh yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semangkuk mi daging sapi ini total dua puluh yuan.",
        audioToSpeak = "这碗牛肉面一共二十块钱。"
    ),
    Exercise(
        id = "u3_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 扫码 支付 三十五 元 谢谢",
        targetPinyin = "Qǐng sǎomǎ zhīfù sānshíwǔ yuán xièxie",
        targetTranslation = "Silakan pindai kode untuk membayar tiga puluh lima yuan, terima kasih.",
        options = listOf(
            "Silakan pindai kode untuk membayar tiga puluh lima yuan, terima kasih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan pindai kode untuk membayar tiga puluh lima yuan, terima kasih.",
        audioToSpeak = "请扫码支付三十五元谢谢。"
    ),
    Exercise(
        id = "u3_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这碗 牛肉面 一共 二十 块 钱",
        targetPinyin = "Zhèwǎn niúròumiàn yígòng èrshí kuài qián",
        targetTranslation = "Semangkuk mi daging sapi ini total dua puluh yuan.",
        sentenceWithBlank = "Semangkuk mi daging sapi ini total dua puluh ________.",
        options = listOf("yuan (lisan)", "satu", "tiga", "dua"),
        correctAnswer = "yuan (lisan)",
        audioToSpeak = "这碗牛肉面一共二十块钱。"
    ),
    Exercise(
        id = "u3_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semangkuk mi daging sapi ini total dua puluh yuan.",
        targetHanzi = "这碗 牛肉面 一共 二十 块 钱",
        targetPinyin = "Zhèwǎn niúròumiàn yígòng èrshí kuài qián",
        wordChips = listOf("牛肉面:niúròumiàn", "一共:yígòng", "这碗:Zhèwǎn", "钱:qián", "块:kuài", "二十:èrshí"),
        correctAnswer = "这碗,牛肉面,一共,二十,块,钱",
        illustrationRes = 0,
        audioToSpeak = "这碗牛肉面一共二十块钱。"
    ),
    Exercise(
        id = "u3_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan pindai kode untuk membayar tiga puluh lima yuan, terima kasih.",
        targetHanzi = "请 扫码 支付 三十五 元 谢谢",
        targetPinyin = "Qǐng sǎomǎ zhīfù sānshíwǔ yuán xièxie",
        wordChips = listOf("谢谢:xièxie", "三十五:sānshíwǔ", "扫码:sǎomǎ", "支付:zhīfù", "请:Qǐng", "元:yuán"),
        correctAnswer = "请,扫码,支付,三十五,元,谢谢",
        audioToSpeak = "请扫码支付三十五元谢谢。"
    )
)
