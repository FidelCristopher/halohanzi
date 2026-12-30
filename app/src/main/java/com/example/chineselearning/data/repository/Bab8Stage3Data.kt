package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 3: Uang & Satuan Harga
 * Kosakata: 钱 (qián), 块 (kuài), 元 (yuán)
 */

val bab8Stage3Part1Exercises = listOf(
    Exercise(
        id = "u8_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个多少钱",
        targetPinyin = "Zhè gè duōshao qián",
        targetTranslation = "Ini harganya berapa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("个:gè", "这:Zhè", "钱:qián", "多少:duōshao"),
        correctAnswer = "这,个,多少,钱",
        audioToSpeak = "这个多少钱。"
    ),
    Exercise(
        id = "u8_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "一瓶水三块",
        targetPinyin = "Yì píng shuǐ sān kuài",
        targetTranslation = "Sebotol air tiga yuan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("块:kuài", "瓶:píng", "三:sān", "一:Yì", "水:shuǐ"),
        correctAnswer = "一,瓶,水,三,块",
        audioToSpeak = "一瓶水三块。"
    ),
    Exercise(
        id = "u8_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个多少钱",
        targetPinyin = "Zhè gè duōshao qián",
        targetTranslation = "Ini harganya berapa?",
        sentenceWithBlank = "____ 个 多少 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "钱:qián", "个:gè", "多少:duōshao"),
        correctAnswer = "这,钱",
        audioToSpeak = "这个多少钱。"
    ),
    Exercise(
        id = "u8_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "一瓶水三块",
        targetPinyin = "Yì píng shuǐ sān kuài",
        targetTranslation = "Sebotol air tiga yuan.",
        sentenceWithBlank = "____ 瓶 水 三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("一:Yì", "块:kuài", "瓶:píng", "三:sān"),
        correctAnswer = "一,块",
        audioToSpeak = "一瓶水三块。"
    ),
    Exercise(
        id = "u8_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钱",
        targetPinyin = "qián",
        targetTranslation = "uang",
        correctAnswer = "uang",
        audioToSpeak = "钱",
        pictureOptions = listOf(
            PictureOption("u8_s3_p1_p1_1", "uang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u8_s3_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u8_s3_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u8_s3_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u8_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "块",
        targetPinyin = "kuài",
        targetTranslation = "yuan (lisan)",
        correctAnswer = "yuan (lisan)",
        audioToSpeak = "块",
        pictureOptions = listOf(
            PictureOption("u8_s3_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s3_p1_p2_1", "yuan (lisan)", "", R.drawable.art_yuan_currency, true),
            PictureOption("u8_s3_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u8_s3_p1_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u8_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s3_p1_q3_pc1_opt4", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s3_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u8_s3_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u8_s3_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u8_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s3_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u8_s3_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u8_s3_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u8_s3_p1_q3_pc2_opt1", "menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s3_p1_q3_1", "钱", "qián", "uang"),
            MatchPairItem("u8_s3_p1_q3_2", "块", "kuài", "yuan (lisan)"),
            MatchPairItem("u8_s3_p1_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s3_p1_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang",
        sentenceWithBlank = "钱 (________)",
        targetHanzi = "钱",
        targetPinyin = "qián",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "钱"
    ),
    Exercise(
        id = "u8_s3_p1_q5",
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
        id = "u8_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 多少 钱",
        targetPinyin = "Zhè gè duōshao qián",
        targetTranslation = "Ini harganya berapa?",
        options = listOf(
            "Ini harganya berapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini harganya berapa?",
        audioToSpeak = "这个多少钱。"
    ),
    Exercise(
        id = "u8_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 瓶 水 三 块",
        targetPinyin = "Yì píng shuǐ sān kuài",
        targetTranslation = "Sebotol air tiga yuan.",
        options = listOf(
            "Sebotol air tiga yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebotol air tiga yuan.",
        audioToSpeak = "一瓶水三块。"
    ),
    Exercise(
        id = "u8_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 个 多少 钱",
        targetPinyin = "Zhè gè duōshao qián",
        targetTranslation = "Ini harganya berapa?",
        sentenceWithBlank = "Arti dari 「钱」 adalah ________.",
        options = listOf("membeli", "menjual", "uang", "barang"),
        correctAnswer = "uang",
        audioToSpeak = "这个多少钱。"
    ),
    Exercise(
        id = "u8_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini harganya berapa?",
        targetHanzi = "这 个 多少 钱",
        targetPinyin = "Zhè gè duōshao qián",
        wordChips = listOf("个:gè", "这:Zhè", "钱:qián", "多少:duōshao"),
        correctAnswer = "这,个,多少,钱",
        illustrationRes = 0,
        audioToSpeak = "这个多少钱。"
    ),
    Exercise(
        id = "u8_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebotol air tiga yuan.",
        targetHanzi = "一 瓶 水 三 块",
        targetPinyin = "Yì píng shuǐ sān kuài",
        wordChips = listOf("块:kuài", "瓶:píng", "三:sān", "一:Yì", "水:shuǐ"),
        correctAnswer = "一,瓶,水,三,块",
        audioToSpeak = "一瓶水三块。"
    )
)

val bab8Stage3Part2Exercises = listOf(
    Exercise(
        id = "u8_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "块",
        targetPinyin = "kuài",
        targetTranslation = "yuan (lisan)",
        correctAnswer = "yuan (lisan)",
        audioToSpeak = "块",
        pictureOptions = listOf(
            PictureOption("u8_s3_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s3_p2_p1_1", "yuan (lisan)", "", R.drawable.art_yuan_currency, true),
            PictureOption("u8_s3_p2_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u8_s3_p2_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u8_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元",
        targetPinyin = "yuán",
        targetTranslation = "yuan (resmi)",
        correctAnswer = "yuan (resmi)",
        audioToSpeak = "元",
        pictureOptions = listOf(
            PictureOption("u8_s3_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u8_s3_p2_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u8_s3_p2_p2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u8_s3_p2_p2_1", "yuan (resmi)", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u8_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s3_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u8_s3_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u8_s3_p2_q3_pc1_opt1", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s3_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u8_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s3_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u8_s3_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u8_s3_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u8_s3_p2_q3_pc2_opt4", "menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s3_p2_q3_1", "块", "kuài", "yuan (lisan)"),
            MatchPairItem("u8_s3_p2_q3_2", "元", "yuán", "yuan (resmi)"),
            MatchPairItem("u8_s3_p2_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s3_p2_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s3_p2_q4",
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
        id = "u8_s3_p2_q5",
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
        id = "u8_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我忘 带钱了 可以 手机 支付 吗",
        targetPinyin = "Wǒwàng dàiqiánle kěyǐ shǒujī zhīfù ma",
        targetTranslation = "Saya lupa bawa uang tunai, boleh bayar pakai ponsel?",
        options = listOf(
            "Saya lupa bawa uang tunai, boleh bayar pakai ponsel?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya lupa bawa uang tunai, boleh bayar pakai ponsel?",
        audioToSpeak = "我忘带钱了可以手机支付吗。"
    ),
    Exercise(
        id = "u8_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 词典 标价 四十五 元",
        targetPinyin = "Zhè běn cídiǎn biāojià sìshíwǔ yuán",
        targetTranslation = "Kamus ini tertera harga empat puluh lima yuan.",
        options = listOf(
            "Kamus ini tertera harga empat puluh lima yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamus ini tertera harga empat puluh lima yuan.",
        audioToSpeak = "这本词典标价四十五元。"
    ),
    Exercise(
        id = "u8_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我忘 带钱了 可以 手机 支付 吗",
        targetPinyin = "Wǒwàng dàiqiánle kěyǐ shǒujī zhīfù ma",
        targetTranslation = "Saya lupa bawa uang tunai, boleh bayar pakai ponsel?",
        sentenceWithBlank = "Arti dari 「块」 adalah ________.",
        options = listOf("menjual", "membeli", "barang", "yuan (lisan)"),
        correctAnswer = "yuan (lisan)",
        audioToSpeak = "我忘带钱了可以手机支付吗。"
    ),
    Exercise(
        id = "u8_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya lupa bawa uang tunai, boleh bayar pakai ponsel?",
        targetHanzi = "我忘 带钱了 可以 手机 支付 吗",
        targetPinyin = "Wǒwàng dàiqiánle kěyǐ shǒujī zhīfù ma",
        wordChips = listOf("可以:kěyǐ", "支付:zhīfù", "我忘:Wǒwàng", "手机:shǒujī", "带钱了:dàiqiánle", "吗:ma"),
        correctAnswer = "我忘,带钱了,可以,手机,支付,吗",
        illustrationRes = 0,
        audioToSpeak = "我忘带钱了可以手机支付吗。"
    ),
    Exercise(
        id = "u8_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kamus ini tertera harga empat puluh lima yuan.",
        targetHanzi = "这 本 词典 标价 四十五 元",
        targetPinyin = "Zhè běn cídiǎn biāojià sìshíwǔ yuán",
        wordChips = listOf("这:Zhè", "元:yuán", "四十五:sìshíwǔ", "词典:cídiǎn", "标价:biāojià", "本:běn"),
        correctAnswer = "这,本,词典,标价,四十五,元",
        audioToSpeak = "这本词典标价四十五元。"
    )
)
