package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 136 (New HSK 5) — Stage 3: 流传, 陆地, 陆续, 奇迹
val bab136Stage3Part1Exercises = listOf(
    Exercise(
        id = "u136_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流传",
        targetPinyin = "liúchuán",
        targetTranslation = "tersebar turun-temurun",
        correctAnswer = "tersebar turun-temurun",
        audioToSpeak = "流传",
        pictureOptions = listOf(
            PictureOption("u136_s3_p1_q1_o_1", "tersebar turun-temurun", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u136_s3_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s3_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u136_s3_p1_q1_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u136_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陆地",
        targetPinyin = "lùdì",
        targetTranslation = "daratan",
        correctAnswer = "daratan",
        audioToSpeak = "陆地",
        pictureOptions = listOf(
            PictureOption("u136_s3_p1_q2_o_1", "daratan", "", R.drawable.art_tour_travel, true),
            PictureOption("u136_s3_p1_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u136_s3_p1_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s3_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u136_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s3_p1_q3_1", "流传", "liúchuán", "turun-temurun"),
            MatchPairItem("u136_s3_p1_q3_2", "陆地", "lùdì", "daratan"),
            MatchPairItem("u136_s3_p1_q3_3", "海洋", "hǎiyáng", "samudra"),
            MatchPairItem("u136_s3_p1_q3_4", "民间", "mínjiān", "rakyat / tradisional")
        )
    ),

    Exercise(
        id = "u136_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersebar turun-temurun",
        sentenceWithBlank = "流传 (________)",
        targetHanzi = "流传",
        targetPinyin = "liúchuán",
        correctAnswer = "liuchuan",
        keyboardKeys = listOf("l", "i", "u", "c", "h", "a", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "流传"
    ),

    Exercise(
        id = "u136_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daratan",
        sentenceWithBlank = "陆地 (________)",
        targetHanzi = "陆地",
        targetPinyin = "lùdì",
        correctAnswer = "ludi",
        keyboardKeys = listOf("l", "u", "d", "i", "a", "e", "o", "b", "g", "h", "j", "m"),
        audioToSpeak = "陆地"
    ),

    Exercise(
        id = "u136_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 动人 的 民间 传说 在 当地 流传 了 几 百 年",
        targetPinyin = "Zhè gè dòngrén de mínjiān chuánshuō zài dāngdì liúchuán le jǐ bǎi nián",
        targetTranslation = "Legenda rakyat yang menyentuh ini telah tersebar turun-temurun di daerah setempat selama ratusan tahun.",
        options = listOf(
            "Legenda rakyat yang menyentuh ini telah tersebar turun-temurun di daerah setempat selama ratusan tahun.",
            "Jembatan gantung di atas lembah ini baru saja selesai dibangun tahun lalu.",
            "Pasar tradisional di dekat pelabuhan ini buka setiap pagi mulai pukul lima.",
            "Sekolah dasar di desa pegunungan ini baru saja menerima sumbangan ratusan buku."
        ),
        correctAnswer = "Legenda rakyat yang menyentuh ini telah tersebar turun-temurun di daerah setempat selama ratusan tahun.",
        audioToSpeak = "这个动人的民间传说在当地流传了几百年。"
    ),

    Exercise(
        id = "u136_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地球 表面 海洋 面积 远 大于 陆地 面积",
        targetPinyin = "Dìqiú biǎomiàn hǎiyáng miànjī yuǎn dàyú lùdì miànjī",
        targetTranslation = "Luas lautan di permukaan bumi jauh lebih besar daripada luas daratan.",
        options = listOf(
            "Luas lautan di permukaan bumi jauh lebih besar daripada luas daratan.",
            "Jumlah pengunjung museum di akhir pekan jauh lebih ramai daripada hari biasa.",
            "Suhu udara di puncak gunung jauh lebih dingin daripada di pusat kota.",
            "Harga buah lokal di musim panen jauh lebih murah daripada bulan lalu."
        ),
        correctAnswer = "Luas lautan di permukaan bumi jauh lebih besar daripada luas daratan.",
        audioToSpeak = "地球表面海洋面积远大于陆地面积。"
    ),

    Exercise(
        id = "u136_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "轮船 航行 三 天 后 船员 们 终于 看到 了 远处 的 陆地",
        targetPinyin = "Lúnchuán hángxíng sān tiān hòu chuányuán men zhōngyú kàndào le yuǎnchù de lùdì",
        targetTranslation = "Setelah kapal berlayar tiga hari, para awak akhirnya melihat daratan di kejauhan.",
        sentenceWithBlank = "Setelah kapal berlayar tiga hari, para awak akhirnya melihat ________ di kejauhan.",
        options = listOf("daratan", "pasir", "makanan laut", "gua"),
        correctAnswer = "daratan",
        audioToSpeak = "轮船航行三天后船员们终于看到了远处的陆地。"
    ),

    Exercise(
        id = "u136_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pepatah bijak ini masih tersebar luas hingga zaman sekarang.",
        targetHanzi = "这 句 谚语 一直 流传 到 今天",
        targetPinyin = "Zhè jù yànyǔ yìzhí liúchuán dào jīntiān",
        wordChips = listOf("这:Zhè", "句:jù", "谚语:yànyǔ", "一直:yìzhí", "流传:liúchuán", "到:dào", "今天:jīntiān"),
        correctAnswer = "这,句,谚语,一直,流传,到,今天",
        illustrationRes = 0,
        audioToSpeak = "这句谚语一直流传到今天。"
    ),

    Exercise(
        id = "u136_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hewan ini dapat hidup baik di air maupun di daratan.",
        targetHanzi = "这 种 动物 既 能 下水 也 能 上 陆地",
        targetPinyin = "Zhè zhǒng dòngwù jì néng xiàshuǐ yě néng shàng lùdì",
        wordChips = listOf("这:Zhè", "种:zhǒng", "动物:dòngwù", "既:jì", "能:néng", "下水:xiàshuǐ", "也:yě", "能:néng", "上:shàng", "陆地:lùdì"),
        correctAnswer = "这,种,动物,既,能,下水,也,能,上,陆地",
        audioToSpeak = "这种动物既能下水也能上陆地。"
    )
)

val bab136Stage3Part2Exercises = listOf(
    Exercise(
        id = "u136_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陆续",
        targetPinyin = "lùxù",
        targetTranslation = "satu per satu / bertahap",
        correctAnswer = "satu per satu / bertahap",
        audioToSpeak = "陆续",
        pictureOptions = listOf(
            PictureOption("u136_s3_p2_q1_o_1", "satu per satu / bertahap", "", R.drawable.art_two_friends, true),
            PictureOption("u136_s3_p2_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u136_s3_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s3_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u136_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奇迹",
        targetPinyin = "qíjì",
        targetTranslation = "keajaiban",
        correctAnswer = "keajaiban",
        audioToSpeak = "奇迹",
        pictureOptions = listOf(
            PictureOption("u136_s3_p2_q2_o_1", "keajaiban", "", R.drawable.art_eval_trophy, true),
            PictureOption("u136_s3_p2_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u136_s3_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u136_s3_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u136_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s3_p2_q3_1", "陆续", "lùxù", "satu per satu"),
            MatchPairItem("u136_s3_p2_q3_2", "奇迹", "qíjì", "keajaiban"),
            MatchPairItem("u136_s3_p2_q3_3", "到达", "dàodá", "tiba"),
            MatchPairItem("u136_s3_p2_q3_4", "创造", "chuàngzào", "menciptakan")
        )
    ),

    Exercise(
        id = "u136_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu per satu / bertahap",
        sentenceWithBlank = "陆续 (________)",
        targetHanzi = "陆续",
        targetPinyin = "lùxù",
        correctAnswer = "luxu",
        keyboardKeys = listOf("l", "u", "x", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "陆续"
    ),

    Exercise(
        id = "u136_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keajaiban",
        sentenceWithBlank = "奇迹 (________)",
        targetHanzi = "奇迹",
        targetPinyin = "qíjì",
        correctAnswer = "qiji",
        keyboardKeys = listOf("q", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "奇迹"
    ),

    Exercise(
        id = "u136_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "八点 半 左右 参加 会议 的 代表 们 陆续 走进 会场",
        targetPinyin = "Bādiǎn bàn zuǒyòu cānjiā huìyì de dàibiǎo men lùxù zǒujìn huìchǎng",
        targetTranslation = "Sekitar pukul setengah sembilan, para delegasi rapat masuk ke aula satu per satu.",
        options = listOf(
            "Sekitar pukul setengah sembilan, para delegasi rapat masuk ke aula satu per satu.",
            "Sekitar pukul lima sore, langit di atas pelabuhan berubah jingga keemasan.",
            "Sekitar dua jam perjalanan, bus wisata akhirnya tiba di kaki gunung.",
            "Sekitar seminggu sebelum liburan, tiket kereta cepat sudah hampir habis terjual."
        ),
        correctAnswer = "Sekitar pukul setengah sembilan, para delegasi rapat masuk ke aula satu per satu.",
        audioToSpeak = "八点半左右参加会议的代表们陆续走进会场。"
    ),

    Exercise(
        id = "u136_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 干旱 的 沙漠 里 种 出 成片 绿洲 真是 了不起 的 奇迹",
        targetPinyin = "Zài gānhàn de shāmò lǐ zhòng chū chéngpiàn lǜzhōu zhēnshì liǎobuqǐ de qíjì",
        targetTranslation = "Menanam hamparan oasis hijau di tengah gurun kering sungguh sebuah keajaiban luar biasa.",
        options = listOf(
            "Menanam hamparan oasis hijau di tengah gurun kering sungguh sebuah keajaiban luar biasa.",
            "Menikmati teh hangat di beranda rumah saat sore hari terasa sangat menenangkan.",
            "Membaca buku sejarah di perpustakaan kota menambah banyak wawasan baru.",
            "Berolahraga ringan setiap pagi membantu tubuh tetap bugar sepanjang hari."
        ),
        correctAnswer = "Menanam hamparan oasis hijau di tengah gurun kering sungguh sebuah keajaiban luar biasa.",
        audioToSpeak = "在干旱的沙漠里种出成片绿洲真是了不起的奇迹。"
    ),

    Exercise(
        id = "u136_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 来 了 公园 里 的 各种 鲜花 陆续 开放 了",
        targetPinyin = "Chūntiān lái le gōngyuán lǐ de gèzhǒng xiānhuā lùxù kāifàng le",
        targetTranslation = "Musim semi telah tiba, berbagai bunga segar di taman bermekaran satu per satu.",
        sentenceWithBlank = "Musim semi telah tiba, berbagai bunga segar di taman bermekaran ________.",
        options = listOf("satu per satu", "dengan hebat", "dengan penasaran", "dengan jernih"),
        correctAnswer = "satu per satu",
        audioToSpeak = "春天来了公园里的各种鲜花陆续开放了。"
    ),

    Exercise(
        id = "u136_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tembok Besar adalah salah satu keajaiban arsitektur dunia.",
        targetHanzi = "长城 是 世界 建筑 史 上 的 奇迹",
        targetPinyin = "Chángchéng shì shìjiè jiànzhù shǐ shàng de qíjì",
        wordChips = listOf("长城:Chángchéng", "是:shì", "世界:shìjiè", "建筑:jiànzhù", "史:shǐ", "上:shàng", "的:de", "奇迹:qíjì"),
        correctAnswer = "长城,是,世界,建筑,史,上,的,奇迹",
        illustrationRes = 0,
        audioToSpeak = "长城是世界建筑史上的奇迹。"
    ),

    Exercise(
        id = "u136_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah hujan reda, orang-orang mulai keluar rumah satu per satu.",
        targetHanzi = "雨 停 后 大家 陆续 走出 家门",
        targetPinyin = "Yǔ tíng hòu dàjiā lùxù zǒuchū jiāmén",
        wordChips = listOf("雨:Yǔ", "停:tíng", "后:hòu", "大家:dàjiā", "陆续:lùxù", "走出:zǒuchū", "家门:jiāmén"),
        correctAnswer = "雨,停,后,大家,陆续,走出,家门",
        audioToSpeak = "雨停后大家陆续走出家门。"
    )
)
