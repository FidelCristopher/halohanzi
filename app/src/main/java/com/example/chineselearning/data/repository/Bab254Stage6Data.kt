package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 254 - Stage 6: Berlebihan, Berbelok & Sekitar
 * Kosakata: 多余 (duōyú), 拐弯 (guǎiwān), 周边 (zhōubiān)
 */

val bab254Stage6Part1Exercises = listOf(
    Exercise(
        id = "u254_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我这里有一张多余的电影票你去吗",
        targetPinyin = "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma",
        targetTranslation = "Saya punya satu tiket bioskop lebih, kamu mau ikut?",
        dialogueSpeakerText = "前面路口向右拐弯就是邮局了",
        dialogueSpeakerPinyin = "Qiánmiàn lùkǒu xiàngyòu guǎiwān jiùshì yóujú le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你去吗:nǐqùma", "我:Wǒ", "多余:duōyú", "的:de", "有:yǒu", "这里:zhèlǐ", "一张:yìzhāng", "电影票:diànyǐngpiào"),
        correctAnswer = "我,这里,有,一张,多余,的,电影票,你去吗",
        audioToSpeak = "我这里有一张多余的电影票你去吗。"
    ),
    Exercise(
        id = "u254_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面路口向右拐弯就是邮局了",
        targetPinyin = "Qiánmiàn lùkǒu xiàngyòu guǎiwān jiùshì yóujú le",
        targetTranslation = "Di persimpangan depan belok kanan, langsung sampai kantor pos.",
        dialogueSpeakerText = "我这里有一张多余的电影票你去吗",
        dialogueSpeakerPinyin = "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma",
        dialogueBlankIsFirst = false,
        wordChips = listOf("邮局:yóujú", "拐弯:guǎiwān", "了:le", "向右:xiàngyòu", "路口:lùkǒu", "前面:Qiánmiàn", "就是:jiùshì"),
        correctAnswer = "前面,路口,向右,拐弯,就是,邮局,了",
        audioToSpeak = "前面路口向右拐弯就是邮局了。"
    ),
    Exercise(
        id = "u254_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我这里有一张多余的电影票你去吗",
        targetPinyin = "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma",
        targetTranslation = "Saya punya satu tiket bioskop lebih, kamu mau ikut?",
        sentenceWithBlank = "____ 这里 有 一张 多余 的 电影票 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你去吗:nǐqùma", "多余:duōyú", "的:de"),
        correctAnswer = "我,你去吗",
        audioToSpeak = "我这里有一张多余的电影票你去吗。"
    ),
    Exercise(
        id = "u254_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面路口向右拐弯就是邮局了",
        targetPinyin = "Qiánmiàn lùkǒu xiàngyòu guǎiwān jiùshì yóujú le",
        targetTranslation = "Di persimpangan depan belok kanan, langsung sampai kantor pos.",
        sentenceWithBlank = "____ 路口 向右 拐弯 就是 邮局 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "了:le", "邮局:yóujú", "拐弯:guǎiwān"),
        correctAnswer = "前面,了",
        audioToSpeak = "前面路口向右拐弯就是邮局了。"
    ),
    Exercise(
        id = "u254_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多余",
        targetPinyin = "duōyú",
        targetTranslation = "berlebihan / tidak perlu",
        correctAnswer = "berlebihan / tidak perlu",
        audioToSpeak = "多余",
        pictureOptions = listOf(
            PictureOption("u254_s6_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u254_s6_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u254_s6_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u254_s6_p1_p1_1", "berlebihan / tidak perlu", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u254_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拐弯",
        targetPinyin = "guǎiwān",
        targetTranslation = "berbelok",
        correctAnswer = "berbelok",
        audioToSpeak = "拐弯",
        pictureOptions = listOf(
            PictureOption("u254_s6_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u254_s6_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u254_s6_p1_p2_1", "berbelok", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u254_s6_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u254_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s6_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u254_s6_p1_q3_pc1_opt3", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s6_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u254_s6_p1_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u254_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s6_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u254_s6_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u254_s6_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s6_p1_q3_pc2_opt3", "salah paham", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u254_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s6_p1_q3_1", "多余", "duōyú", "berlebihan / tidak perlu"),
            MatchPairItem("u254_s6_p1_q3_2", "拐弯", "guǎiwān", "berbelok"),
            MatchPairItem("u254_s6_p1_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s6_p1_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlebihan / tidak perlu",
        sentenceWithBlank = "多余 (________)",
        targetHanzi = "多余",
        targetPinyin = "duōyú",
        correctAnswer = "duoyu",
        keyboardKeys = listOf("d", "u", "o", "y", "a", "e", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "多余"
    ),
    Exercise(
        id = "u254_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbelok",
        sentenceWithBlank = "拐弯 (________)",
        targetHanzi = "拐弯",
        targetPinyin = "guǎiwān",
        correctAnswer = "guaiwan",
        keyboardKeys = listOf("g", "u", "a", "i", "w", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "拐弯"
    ),
    Exercise(
        id = "u254_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 这里 有 一张 多余 的 电影票 你去吗",
        targetPinyin = "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma",
        targetTranslation = "Saya punya satu tiket bioskop lebih, kamu mau ikut?",
        options = listOf(
            "Saya punya satu tiket bioskop lebih, kamu mau ikut?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya punya satu tiket bioskop lebih, kamu mau ikut?",
        audioToSpeak = "我这里有一张多余的电影票你去吗。"
    ),
    Exercise(
        id = "u254_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 路口 向右 拐弯 就是 邮局 了",
        targetPinyin = "Qiánmiàn lùkǒu xiàngyòu guǎiwān jiùshì yóujú le",
        targetTranslation = "Di persimpangan depan belok kanan, langsung sampai kantor pos.",
        options = listOf(
            "Di persimpangan depan belok kanan, langsung sampai kantor pos.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di persimpangan depan belok kanan, langsung sampai kantor pos.",
        audioToSpeak = "前面路口向右拐弯就是邮局了。"
    ),
    Exercise(
        id = "u254_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 这里 有 一张 多余 的 电影票 你去吗",
        targetPinyin = "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma",
        targetTranslation = "Saya punya satu tiket bioskop lebih, kamu mau ikut?",
        sentenceWithBlank = "Arti dari 「多余」 adalah ________.",
        options = listOf("sukses sempurna", "salah paham", "berlebihan", "krisis"),
        correctAnswer = "berlebihan",
        audioToSpeak = "我这里有一张多余的电影票你去吗。"
    ),
    Exercise(
        id = "u254_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya punya satu tiket bioskop lebih, kamu mau ikut?",
        targetHanzi = "我 这里 有 一张 多余 的 电影票 你去吗",
        targetPinyin = "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma",
        wordChips = listOf("你去吗:nǐqùma", "我:Wǒ", "多余:duōyú", "的:de", "有:yǒu", "这里:zhèlǐ", "一张:yìzhāng", "电影票:diànyǐngpiào"),
        correctAnswer = "我,这里,有,一张,多余,的,电影票,你去吗",
        illustrationRes = 0,
        audioToSpeak = "我这里有一张多余的电影票你去吗。"
    ),
    Exercise(
        id = "u254_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di persimpangan depan belok kanan, langsung sampai kantor pos.",
        targetHanzi = "前面 路口 向右 拐弯 就是 邮局 了",
        targetPinyin = "Qiánmiàn lùkǒu xiàngyòu guǎiwān jiùshì yóujú le",
        wordChips = listOf("邮局:yóujú", "拐弯:guǎiwān", "了:le", "向右:xiàngyòu", "路口:lùkǒu", "前面:Qiánmiàn", "就是:jiùshì"),
        correctAnswer = "前面,路口,向右,拐弯,就是,邮局,了",
        audioToSpeak = "前面路口向右拐弯就是邮局了。"
    )
)

val bab254Stage6Part2Exercises = listOf(
    Exercise(
        id = "u254_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拐弯",
        targetPinyin = "guǎiwān",
        targetTranslation = "berbelok",
        correctAnswer = "berbelok",
        audioToSpeak = "拐弯",
        pictureOptions = listOf(
            PictureOption("u254_s6_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u254_s6_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u254_s6_p2_p1_1", "berbelok", "", R.drawable.art_work_clipboard, true),
            PictureOption("u254_s6_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u254_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周边",
        targetPinyin = "zhōubiān",
        targetTranslation = "daerah sekitar / suvenir",
        correctAnswer = "daerah sekitar / suvenir",
        audioToSpeak = "周边",
        pictureOptions = listOf(
            PictureOption("u254_s6_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u254_s6_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u254_s6_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u254_s6_p2_p2_1", "daerah sekitar / suvenir", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u254_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s6_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u254_s6_p2_q3_pc1_opt2", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s6_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u254_s6_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u254_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s6_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u254_s6_p2_q3_pc2_opt3", "salah paham", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s6_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u254_s6_p2_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u254_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s6_p2_q3_1", "拐弯", "guǎiwān", "berbelok"),
            MatchPairItem("u254_s6_p2_q3_2", "周边", "zhōubiān", "daerah sekitar / suvenir"),
            MatchPairItem("u254_s6_p2_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s6_p2_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbelok",
        sentenceWithBlank = "拐弯 (________)",
        targetHanzi = "拐弯",
        targetPinyin = "guǎiwān",
        correctAnswer = "guaiwan",
        keyboardKeys = listOf("g", "u", "a", "i", "w", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "拐弯"
    ),
    Exercise(
        id = "u254_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah sekitar / suvenir",
        sentenceWithBlank = "周边 (________)",
        targetHanzi = "周边",
        targetPinyin = "zhōubiān",
        correctAnswer = "zhoubian",
        keyboardKeys = listOf("z", "h", "o", "u", "b", "i", "a", "n", "e", "d", "g", "j"),
        audioToSpeak = "周边"
    ),
    Exercise(
        id = "u254_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地铁站 周边 开了 很多 便利店 和 咖啡馆",
        targetPinyin = "Dìtiězhàn zhōubiān kāile hěnduō biànlìdiàn hé kāfēiguǎn",
        targetTranslation = "Di sekitar stasiun MRT buka banyak minimarket dan kafe.",
        options = listOf(
            "Di sekitar stasiun MRT buka banyak minimarket dan kafe.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sekitar stasiun MRT buka banyak minimarket dan kafe.",
        audioToSpeak = "地铁站周边开了很多便利店和咖啡馆。"
    ),
    Exercise(
        id = "u254_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开车 拐弯 时 请 提前 减速 观察 行人",
        targetPinyin = "Kāichē guǎiwān shí qǐng tíqián jiǎnsù guānchá xíngrén",
        targetTranslation = "Saat berbelok menyetir, kurangi kecepatan dan perhatikan pejalan kaki.",
        options = listOf(
            "Saat berbelok menyetir, kurangi kecepatan dan perhatikan pejalan kaki.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berbelok menyetir, kurangi kecepatan dan perhatikan pejalan kaki.",
        audioToSpeak = "开车拐弯时请提前减速观察行人。"
    ),
    Exercise(
        id = "u254_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "地铁站 周边 开了 很多 便利店 和 咖啡馆",
        targetPinyin = "Dìtiězhàn zhōubiān kāile hěnduō biànlìdiàn hé kāfēiguǎn",
        targetTranslation = "Di sekitar stasiun MRT buka banyak minimarket dan kafe.",
        sentenceWithBlank = "Arti dari 「拐弯」 adalah ________.",
        options = listOf("krisis", "salah paham", "sukses sempurna", "berbelok"),
        correctAnswer = "berbelok",
        audioToSpeak = "地铁站周边开了很多便利店和咖啡馆。"
    ),
    Exercise(
        id = "u254_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sekitar stasiun MRT buka banyak minimarket dan kafe.",
        targetHanzi = "地铁站 周边 开了 很多 便利店 和 咖啡馆",
        targetPinyin = "Dìtiězhàn zhōubiān kāile hěnduō biànlìdiàn hé kāfēiguǎn",
        wordChips = listOf("便利店:biànlìdiàn", "地铁站:Dìtiězhàn", "周边:zhōubiān", "很多:hěnduō", "咖啡馆:kāfēiguǎn", "和:hé", "开了:kāile"),
        correctAnswer = "地铁站,周边,开了,很多,便利店,和,咖啡馆",
        illustrationRes = 0,
        audioToSpeak = "地铁站周边开了很多便利店和咖啡馆。"
    ),
    Exercise(
        id = "u254_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat berbelok menyetir, kurangi kecepatan dan perhatikan pejalan kaki.",
        targetHanzi = "开车 拐弯 时 请 提前 减速 观察 行人",
        targetPinyin = "Kāichē guǎiwān shí qǐng tíqián jiǎnsù guānchá xíngrén",
        wordChips = listOf("拐弯:guǎiwān", "时:shí", "减速:jiǎnsù", "观察:guānchá", "请:qǐng", "开车:Kāichē", "行人:xíngrén", "提前:tíqián"),
        correctAnswer = "开车,拐弯,时,请,提前,减速,观察,行人",
        audioToSpeak = "开车拐弯时请提前减速观察行人。"
    )
)
