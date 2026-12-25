package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 116 (New HSK 5) — Stage 3: 卧室, 西装, 阳台, 夜间
val bab116Stage3Part1Exercises = listOf(
    Exercise(
        id = "u116_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卧室",
        targetPinyin = "wòshì",
        targetTranslation = "kamar tidur",
        correctAnswer = "kamar tidur",
        audioToSpeak = "卧室",
        pictureOptions = listOf(
            PictureOption("u116_s3_p1_q1_o_1", "kamar tidur", "", R.drawable.art_fam_room, true),
            PictureOption("u116_s3_p1_q1_o_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u116_s3_p1_q1_o_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u116_s3_p1_q1_o_4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),

    Exercise(
        id = "u116_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西装",
        targetPinyin = "xīzhuāng",
        targetTranslation = "setelan jas",
        correctAnswer = "setelan jas",
        audioToSpeak = "西装",
        pictureOptions = listOf(
            PictureOption("u116_s3_p1_q2_o_1", "setelan jas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u116_s3_p1_q2_o_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u116_s3_p1_q2_o_3", "celana santai", "", R.drawable.art_cloth_pants, false),
            PictureOption("u116_s3_p1_q2_o_4", "mantel hujan", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u116_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s3_p1_q3_1", "卧室", "wòshì", "kamar tidur"),
            MatchPairItem("u116_s3_p1_q3_2", "西装", "xīzhuāng", "setelan jas"),
            MatchPairItem("u116_s3_p1_q3_3", "衣柜", "yīguì", "lemari pakaian"),
            MatchPairItem("u116_s3_p1_q3_4", "正式", "zhèngshì", "formal")
        )
    ),

    Exercise(
        id = "u116_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar tidur",
        sentenceWithBlank = "卧室 (________)",
        targetHanzi = "卧室",
        targetPinyin = "wòshì",
        correctAnswer = "woshi",
        keyboardKeys = listOf("w", "o", "s", "h", "i", "a", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "卧室"
    ),

    Exercise(
        id = "u116_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelan jas",
        sentenceWithBlank = "西装 (________)",
        targetHanzi = "西装",
        targetPinyin = "xīzhuāng",
        correctAnswer = "xizhuang",
        keyboardKeys = listOf("x", "i", "z", "h", "u", "a", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "西装"
    ),

    Exercise(
        id = "u116_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 卧室 朝南 每天 早上 都 充满 阳光",
        targetPinyin = "Zhè jiān wòshì cháonán měitiān zǎoshang dōu chōngmǎn yángguāng",
        targetTranslation = "Kamar tidur ini menghadap selatan, setiap pagi dipenuhi sinar matahari.",
        options = listOf(
            "Kamar tidur ini menghadap selatan, setiap pagi dipenuhi sinar matahari.",
            "Dapur rumah ini dilengkapi peralatan masak modern yang lengkap.",
            "Teras depan rumah ini ditanami berbagai jenis bunga mawar.",
            "Kantor cabang ini berlokasi tepat di samping stasiun kereta."
        ),
        correctAnswer = "Kamar tidur ini menghadap selatan, setiap pagi dipenuhi sinar matahari.",
        audioToSpeak = "这间卧室朝南每天早上都充满阳光。"
    ),

    Exercise(
        id = "u116_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出席 正式 会议 时 他 总是 穿着 笔挺 的 西装",
        targetPinyin = "Chūxí zhèngshì huìyì shí tā zǒngshì chuānzhe bǐtǐng de xīzhuāng",
        targetTranslation = "Saat menghadiri rapat formal, ia selalu mengenakan setelan jas yang rapi.",
        options = listOf(
            "Saat menghadiri rapat formal, ia selalu mengenakan setelan jas yang rapi.",
            "Saat pergi mendaki gunung, ia selalu membawa jaket tebal dan air minum.",
            "Saat menghadiri pesta kebun, ia memilih kemeja linen yang sejuk.",
            "Saat berolahraga pagi, ia memakai sepatu lari yang ringan."
        ),
        correctAnswer = "Saat menghadiri rapat formal, ia selalu mengenakan setelan jas yang rapi.",
        audioToSpeak = "出席正式会议时他总是穿着笔挺的西装。"
    ),

    Exercise(
        id = "u116_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "为了 明天 的 面试 他 特地 熨 好 了 西装",
        targetPinyin = "Wèile míngtiān de miànshì tā tèdì yùn hǎo le xīzhuāng",
        targetTranslation = "Demi wawancara besok, ia khusus menyetrika setelan jasnya dengan rapi.",
        sentenceWithBlank = "Demi wawancara besok, ia khusus menyetrika ________ dengan rapi.",
        options = listOf("setelan jas", "kamar tidur", "buku catatan", "paspor"),
        correctAnswer = "setelan jas",
        audioToSpeak = "为了明天的面试他特地熨好了西装。"
    ),

    Exercise(
        id = "u116_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamar tidur anak-anak ditata dengan warna yang hangat dan ceria.",
        targetHanzi = "这 间 卧室 布置 得 很 温馨",
        targetPinyin = "Zhè jiān wòshì bùzhì de hěn wēnxīn",
        wordChips = listOf("这:Zhè", "间:jiān", "卧室:wòshì", "布置:bùzhì", "得:de", "很:hěn", "温馨:wēnxīn"),
        correctAnswer = "这,间,卧室,布置,得,很,温馨",
        illustrationRes = 0,
        audioToSpeak = "这间卧室布置得很温馨。"
    ),

    Exercise(
        id = "u116_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mengenakan setelan jas biru tua saat menghadiri acara peresmian.",
        targetHanzi = "他 穿着 一 套 深蓝色 西装",
        targetPinyin = "Tā chuānzhe yí tào shēnlánsè xīzhuāng",
        wordChips = listOf("他:Tā", "穿着:chuānzhe", "一:yí", "套:tào", "深蓝色:shēnlánsè", "西装:xīzhuāng"),
        correctAnswer = "他,穿着,一,套,深蓝色,西装",
        audioToSpeak = "他穿着一套深蓝色西装。"
    )
)

val bab116Stage3Part2Exercises = listOf(
    Exercise(
        id = "u116_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阳台",
        targetPinyin = "yángtái",
        targetTranslation = "balkon",
        correctAnswer = "balkon",
        audioToSpeak = "阳台",
        pictureOptions = listOf(
            PictureOption("u116_s3_p2_q1_o_1", "balkon", "", R.drawable.art_sun_morning, true),
            PictureOption("u116_s3_p2_q1_o_2", "hujan lebat", "", R.drawable.art_weather_rain, false),
            PictureOption("u116_s3_p2_q1_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u116_s3_p2_q1_o_4", "cuaca dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u116_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜间",
        targetPinyin = "yèjiān",
        targetTranslation = "malam hari",
        correctAnswer = "malam hari",
        audioToSpeak = "夜间",
        pictureOptions = listOf(
            PictureOption("u116_s3_p2_q2_o_1", "malam hari", "", R.drawable.art_action_sleep, true),
            PictureOption("u116_s3_p2_q2_o_2", "olahraga lari", "", R.drawable.art_sport_running, false),
            PictureOption("u116_s3_p2_q2_o_3", "sarapan roti", "", R.drawable.art_food_bread, false),
            PictureOption("u116_s3_p2_q2_o_4", "minum air", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u116_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s3_p2_q3_1", "阳台", "yángtái", "balkon"),
            MatchPairItem("u116_s3_p2_q3_2", "夜间", "yèjiān", "malam hari"),
            MatchPairItem("u116_s3_p2_q3_3", "凉爽", "liángshuǎng", "sejuk"),
            MatchPairItem("u116_s3_p2_q3_4", "照明", "zhàomíng", "penerangan")
        )
    ),

    Exercise(
        id = "u116_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "balkon",
        sentenceWithBlank = "阳台 (________)",
        targetHanzi = "阳台",
        targetPinyin = "yángtái",
        correctAnswer = "yangtai",
        keyboardKeys = listOf("y", "a", "n", "g", "t", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "阳台"
    ),

    Exercise(
        id = "u116_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malam hari",
        sentenceWithBlank = "夜间 (________)",
        targetHanzi = "夜间",
        targetPinyin = "yèjiān",
        correctAnswer = "yejian",
        keyboardKeys = listOf("y", "e", "j", "i", "a", "n", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "夜间"
    ),

    Exercise(
        id = "u116_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 早晨 我 喜欢 在 阳台 上 喝茶 看 风景",
        targetPinyin = "Zhōumò zǎochén wǒ xǐhuan zài yángtái shang hēchá kàn fēngjǐng",
        targetTranslation = "Pagi akhir pekan saya suka minum teh dan melihat pemandangan di balkon.",
        options = listOf(
            "Pagi akhir pekan saya suka minum teh dan melihat pemandangan di balkon.",
            "Sore hari kerja saya biasa berlari santai mengelilingi taman kota.",
            "Malam akhir pekan kami sering menonton film dokumenter bersama keluarga.",
            "Siang hari libur kami mengunjungi pameran seni di pusat kota."
        ),
        correctAnswer = "Pagi akhir pekan saya suka minum teh dan melihat pemandangan di balkon.",
        audioToSpeak = "周末早晨我喜欢在阳台上喝茶看风景。"
    ),

    Exercise(
        id = "u116_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜间 行车 请 注意 安全 并 打开 车灯",
        targetPinyin = "Yèjiān xíngchē qǐng zhùyì ānquán bìng dǎkāi chēdēng",
        targetTranslation = "Saat berkendara pada malam hari, harap perhatikan keselamatan dan nyalakan lampu mobil.",
        options = listOf(
            "Saat berkendara pada malam hari, harap perhatikan keselamatan dan nyalakan lampu mobil.",
            "Saat hujan turun deras, harap kurangi kecepatan di tikungan jalan.",
            "Saat menyeberang jalan raya, harap gunakan jembatan penyeberangan pejalan kaki.",
            "Saat parkir di mal, harap simpan karcis masuk di tempat aman."
        ),
        correctAnswer = "Saat berkendara pada malam hari, harap perhatikan keselamatan dan nyalakan lampu mobil.",
        audioToSpeak = "夜间行车请注意安全并打开车灯。"
    ),

    Exercise(
        id = "u116_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 在 宽敞 的 阳台 上 种 了 许多 绿植",
        targetPinyin = "Tā zài kuānchǎng de yángtái shang zhòng le xǔduō lǜzhí",
        targetTranslation = "Ia menanam banyak tanaman hijau di balkon yang luas.",
        sentenceWithBlank = "Ia menanam banyak tanaman hijau di ________ yang luas.",
        options = listOf("balkon", "gudang", "kantor pos", "dinding"),
        correctAnswer = "balkon",
        audioToSpeak = "她在宽敞的阳台上种了许多绿植。"
    ),

    Exercise(
        id = "u116_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu udara pada malam hari di pegunungan terasa cukup sejuk.",
        targetHanzi = "山区 夜间 的 气温 比较 低",
        targetPinyin = "Shānqū yèjiān de qìwēn bǐjiào dī",
        wordChips = listOf("山区:Shānqū", "夜间:yèjiān", "的:de", "气温:qìwēn", "比较:bǐjiào", "低:dī"),
        correctAnswer = "山区,夜间,的,气温,比较,低",
        illustrationRes = 0,
        audioToSpeak = "山区夜间的气温比较低。"
    ),

    Exercise(
        id = "u116_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami duduk mengobrol santai di balkon sambil menikmati angin sore.",
        targetHanzi = "我们 坐 在 阳台 上 聊天",
        targetPinyin = "Wǒmen zuò zài yángtái shang liáotiān",
        wordChips = listOf("我们:Wǒmen", "坐:zuò", "在:zài", "阳台:yángtái", "上:shang", "聊天:liáotiān"),
        correctAnswer = "我们,坐,在,阳台,上,聊天",
        audioToSpeak = "我们坐在阳台上聊天。"
    )
)
