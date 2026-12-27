package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 136 (New HSK 5) — Stage 2: 好奇, 河流, 湖, 剪
val bab136Stage2Part1Exercises = listOf(
    Exercise(
        id = "u136_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好奇",
        targetPinyin = "hàoqí",
        targetTranslation = "penasaran / ingin tahu",
        correctAnswer = "penasaran / ingin tahu",
        audioToSpeak = "好奇",
        pictureOptions = listOf(
            PictureOption("u136_s2_p1_q1_o_1", "penasaran / ingin tahu", "", R.drawable.art_log_question, true),
            PictureOption("u136_s2_p1_q1_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u136_s2_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u136_s2_p1_q1_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u136_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "河流",
        targetPinyin = "héliú",
        targetTranslation = "sungai / aliran sungai",
        correctAnswer = "sungai / aliran sungai",
        audioToSpeak = "河流",
        pictureOptions = listOf(
            PictureOption("u136_s2_p1_q2_o_1", "sungai / aliran sungai", "", R.drawable.art_food_water, true),
            PictureOption("u136_s2_p1_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u136_s2_p1_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u136_s2_p1_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u136_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s2_p1_q3_1", "好奇", "hàoqí", "penasaran"),
            MatchPairItem("u136_s2_p1_q3_2", "河流", "héliú", "aliran sungai"),
            MatchPairItem("u136_s2_p1_q3_3", "自然", "zìrán", "alam"),
            MatchPairItem("u136_s2_p1_q3_4", "清澈", "qīngchè", "jernih")
        )
    ),

    Exercise(
        id = "u136_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penasaran / ingin tahu",
        sentenceWithBlank = "好奇 (________)",
        targetHanzi = "好奇",
        targetPinyin = "hàoqí",
        correctAnswer = "haoqi",
        keyboardKeys = listOf("h", "a", "o", "q", "i", "e", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "好奇"
    ),

    Exercise(
        id = "u136_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungai / aliran sungai",
        sentenceWithBlank = "河流 (________)",
        targetHanzi = "河流",
        targetPinyin = "héliú",
        correctAnswer = "heliu",
        keyboardKeys = listOf("h", "e", "l", "i", "u", "a", "o", "b", "d", "g", "j", "m"),
        audioToSpeak = "河流"
    ),

    Exercise(
        id = "u136_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 们 对 大自然 的 一切 现象 都 充满 了 好奇",
        targetPinyin = "Háizi men duì dàzìrán de yíqiè xiànxiàng dōu chōngmǎn le hàoqí",
        targetTranslation = "Anak-anak selalu penuh rasa ingin tahu terhadap segala fenomena alam.",
        options = listOf(
            "Anak-anak selalu penuh rasa ingin tahu terhadap segala fenomena alam.",
            "Para petani mulai memanen padi di sawah sejak matahari belum tinggi.",
            "Warga kompleks bekerja bakti membersihkan taman bermain setiap bulan.",
            "Penumpang pesawat diminta mengenakan sabuk pengaman sebelum lepas landas."
        ),
        correctAnswer = "Anak-anak selalu penuh rasa ingin tahu terhadap segala fenomena alam.",
        audioToSpeak = "孩子们对大自然的一切现象都充满了好奇。"
    ),

    Exercise(
        id = "u136_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 绵长 的 河流 滋养 了 两岸 肥沃 的 农田",
        targetPinyin = "Zhè tiáo miáncháng de héliú zīyǎng le liǎngàn féiwò de nóngtián",
        targetTranslation = "Aliran sungai yang panjang ini mengairi lahan pertanian subur di kedua sisinya.",
        options = listOf(
            "Aliran sungai yang panjang ini mengairi lahan pertanian subur di kedua sisinya.",
            "Jalur kereta cepat ini menghubungkan pelabuhan selatan dengan pusat industri.",
            "Gedung olahraga baru ini mampu menampung ribuan penonton saat final.",
            "Perpustakaan universitas ini buka hingga pukul sepuluh malam setiap hari."
        ),
        correctAnswer = "Aliran sungai yang panjang ini mengairi lahan pertanian subur di kedua sisinya.",
        audioToSpeak = "这条绵长的河流滋养了两岸肥沃的农田。"
    ),

    Exercise(
        id = "u136_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "保护 河流 水源 免受 污染 是 每 个 公民 的 责任",
        targetPinyin = "Bǎohù héliú shuǐyuán miǎnshòu wūrǎn shì měi gè gōngmín de zérèn",
        targetTranslation = "Melindungi sumber air sungai dari pencemaran adalah tanggung jawab setiap warga.",
        sentenceWithBlank = "Melindungi sumber air ________ dari pencemaran adalah tanggung jawab setiap warga.",
        options = listOf("sungai", "gurun", "bea cukai", "gua"),
        correctAnswer = "sungai",
        audioToSpeak = "保护河流水源免受污染是每个公民的责任。"
    ),

    Exercise(
        id = "u136_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rasa ingin tahu sering kali mendorong lahirnya penemuan baru.",
        targetHanzi = "好奇心 常常 推动 科学 不断 进步",
        targetPinyin = "Hàoqíxīn chángcháng tuīdòng kēxué búduàn jìnbù",
        wordChips = listOf("好奇心:Hàoqíxīn", "常常:chángcháng", "推动:tuīdòng", "科学:kēxué", "不断:búduàn", "进步:jìnbù"),
        correctAnswer = "好奇心,常常,推动,科学,不断,进步",
        illustrationRes = 0,
        audioToSpeak = "好奇心常常推动科学不断进步。"
    ),

    Exercise(
        id = "u136_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air sungai di desa pegunungan ini sangat jernih dan sejuk.",
        targetHanzi = "山村 里 的 河流 清澈 又 凉爽",
        targetPinyin = "Shāncūn lǐ de héliú qīngchè yòu liángshuǎng",
        wordChips = listOf("山村:Shāncūn", "里:lǐ", "的:de", "河流:héliú", "清澈:qīngchè", "又:yòu", "凉爽:liángshuǎng"),
        correctAnswer = "山村,里,的,河流,清澈,又,凉爽",
        audioToSpeak = "山村里的河流清澈又凉爽。"
    )
)

val bab136Stage2Part2Exercises = listOf(
    Exercise(
        id = "u136_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "湖",
        targetPinyin = "hú",
        targetTranslation = "danau",
        correctAnswer = "danau",
        audioToSpeak = "湖",
        pictureOptions = listOf(
            PictureOption("u136_s2_p2_q1_o_1", "danau", "", R.drawable.art_tour_travel, true),
            PictureOption("u136_s2_p2_q1_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s2_p2_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u136_s2_p2_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u136_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剪",
        targetPinyin = "jiǎn",
        targetTranslation = "menggunting / memotong",
        correctAnswer = "menggunting / memotong",
        audioToSpeak = "剪",
        pictureOptions = listOf(
            PictureOption("u136_s2_p2_q2_o_1", "menggunting / memotong", "", R.drawable.art_hobby_painting, true),
            PictureOption("u136_s2_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u136_s2_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s2_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u136_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s2_p2_q3_1", "湖", "hú", "danau"),
            MatchPairItem("u136_s2_p2_q3_2", "剪", "jiǎn", "menggunting"),
            MatchPairItem("u136_s2_p2_q3_3", "风景", "fēngjǐng", "pemandangan"),
            MatchPairItem("u136_s2_p2_q3_4", "头发", "tóufa", "rambut")
        )
    ),

    Exercise(
        id = "u136_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "danau",
        sentenceWithBlank = "湖 (________)",
        targetHanzi = "湖",
        targetPinyin = "hú",
        correctAnswer = "hu",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "湖"
    ),

    Exercise(
        id = "u136_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggunting / memotong",
        sentenceWithBlank = "剪 (________)",
        targetHanzi = "剪",
        targetPinyin = "jiǎn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "剪"
    ),

    Exercise(
        id = "u136_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "微风 吹 过 平静 的 湖 面 泛起 一 层 层 细小 的 波纹",
        targetPinyin = "Wēifēng chuī guò píngjìng de hú miàn fànqǐ yì céng céng xìxiǎo de bōwén",
        targetTranslation = "Angin sepoi-sepoi bertiup melintasi permukaan danau yang tenang dan menimbulkan riak kecil.",
        options = listOf(
            "Angin sepoi-sepoi bertiup melintasi permukaan danau yang tenang dan menimbulkan riak kecil.",
            "Hujan deras turun sepanjang malam sehingga halaman rumah menjadi becek pagi ini.",
            "Aroma kopi hangat tercium harum dari dapur saat ibu menyiapkan sarapan.",
            "Suara musik lembut terdengar dari ruang tamu saat nenek sedang merajut syal."
        ),
        correctAnswer = "Angin sepoi-sepoi bertiup melintasi permukaan danau yang tenang dan menimbulkan riak kecil.",
        audioToSpeak = "微风吹过平静的湖面泛起一层层细小的波纹。"
    ),

    Exercise(
        id = "u136_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 打算 去 附近 理发店 剪 一 个 清爽 的 短发",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù fùjìn lǐfàdiàn jiǎn yí gè qīngshuǎng de duǎnfà",
        targetTranslation = "Akhir pekan ini saya berencana pergi ke salon dekat rumah untuk memotong rambut pendek yang rapi.",
        options = listOf(
            "Akhir pekan ini saya berencana pergi ke salon dekat rumah untuk memotong rambut pendek yang rapi.",
            "Minggu depan kami berencana mengunjungi pameran foto alam di gedung kesenian.",
            "Besok pagi ayah berencana mengantar adik mendaftar les berenang di stadion.",
            "Sore nanti ibu berencana memasak sup jagung manis kesukaan seluruh keluarga."
        ),
        correctAnswer = "Akhir pekan ini saya berencana pergi ke salon dekat rumah untuk memotong rambut pendek yang rapi.",
        audioToSpeak = "周末我打算去附近理发店剪一个清爽的短发。"
    ),

    Exercise(
        id = "u136_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "傍晚 时分 很多 市民 喜欢 沿着 湖 边 散步 赏景",
        targetPinyin = "Bàngwǎn shífēn hěnduō shìmín xǐhuan yánzhe hú biān sànbù shǎngjǐng",
        targetTranslation = "Menjelang senja, banyak warga suka berjalan santai di tepi danau sambil menikmati pemandangan.",
        sentenceWithBlank = "Menjelang senja, banyak warga suka berjalan santai di tepi ________ sambil menikmati pemandangan.",
        options = listOf("danau", "gua", "gurun", "bea cukai"),
        correctAnswer = "danau",
        audioToSpeak = "傍晚时分很多市民喜欢沿着湖边散步赏景。"
    ),

    Exercise(
        id = "u136_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek sedang memangkas ranting kering tanaman di halaman.",
        targetHanzi = "爷爷 正在 剪 院子 里 的 枯枝",
        targetPinyin = "Yéye zhèngzài jiǎn yuànzi lǐ de kūzhī",
        wordChips = listOf("爷爷:Yéye", "正在:zhèngzài", "剪:jiǎn", "院子:yuànzi", "里:lǐ", "的:de", "枯枝:kūzhī"),
        correctAnswer = "爷爷,正在,剪,院子,里,的,枯枝",
        illustrationRes = 0,
        audioToSpeak = "爷爷正在剪院子里的枯枝。"
    ),

    Exercise(
        id = "u136_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan matahari terbenam di tepi danau ini sungguh indah.",
        targetHanzi = "湖 边 的 日落 风景 美极了",
        targetPinyin = "Hú biān de rìluò fēngjǐng měijíle",
        wordChips = listOf("湖:Hú", "边:biān", "的:de", "日落:rìluò", "风景:fēngjǐng", "美极了:měijíle"),
        correctAnswer = "湖,边,的,日落,风景,美极了",
        audioToSpeak = "湖边的日落风景美极了。"
    )
)
