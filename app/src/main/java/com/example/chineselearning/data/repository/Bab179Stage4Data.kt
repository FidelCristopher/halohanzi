package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage4Part1Exercises = listOf(
    Exercise(
        id = "u179_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其",
        targetPinyin = "qí",
        targetTranslation = "itu / -nya (formal)",
        correctAnswer = "itu / -nya (formal)",
        audioToSpeak = "其",
        pictureOptions = listOf(
            PictureOption("u179_s4_p1_opt1_1", "itu / -nya (formal)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u179_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u179_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u179_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u179_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其余",
        targetPinyin = "qíyú",
        targetTranslation = "sisanya / yang lain",
        correctAnswer = "sisanya / yang lain",
        audioToSpeak = "其余",
        pictureOptions = listOf(
            PictureOption("u179_s4_p1_opt2_1", "sisanya / yang lain", "", R.drawable.art_pos_out, true),
            PictureOption("u179_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u179_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u179_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u179_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s4_p1_m3_1", "其", "qí", "itu / -nya (formal)"),
            MatchPairItem("u179_s4_p1_m3_2", "其余", "qíyú", "sisanya / yang lain"),
            MatchPairItem("u179_s4_p1_m3_3", "强度", "qiángdù", "intensitas / kekuatan"),
            MatchPairItem("u179_s4_p1_m3_4", "强烈", "qiángliè", "kuat / hebat / tajam")
        )
    ),

    Exercise(
        id = "u179_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "itu / -nya (formal)",
        sentenceWithBlank = "其 (________)",
        targetHanzi = "其",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "其"
    ),

    Exercise(
        id = "u179_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sisanya / yang lain",
        sentenceWithBlank = "其余 (________)",
        targetHanzi = "其余",
        targetPinyin = "qíyú",
        correctAnswer = "qiyu",
        keyboardKeys = listOf("q", "i", "y", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "其余"
    ),

    Exercise(
        id = "u179_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 园林 景色 优美 ， 其 设计 十分 巧妙 。",
        targetPinyin = "Zhè zuò yuánlín jǐngsè yōuměi , qí shèjì shífēn qiǎomiào .",
        targetTranslation = "Taman ini pemandangannya indah, desainnya amat cerdik.",
        correctAnswer = "Taman ini pemandangannya indah, desainnya amat cerdik.",
        audioToSpeak = "这座园林景色优美，其设计十分巧妙。",
        options = listOf(
            "Taman ini pemandangannya indah, desainnya amat cerdik.",
            "Selain dua orang yang izin, sisanya semua hadir tepat waktu.",
            "Intensitas latihan hari ini cukup tinggi, ingat minum air.",
            "Sinar matahari siang ini sangat terik dan kuat."
        )
    ),

    Exercise(
        id = "u179_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "除了 我 和 小李 ， 其余 的 同学 都 去 看 电影 了 。",
        targetPinyin = "Chúle wǒ hé Xiǎolǐ , qíyú de tóngxué dōu qù kàn diànyǐng le .",
        targetTranslation = "Selain saya dan Xiao Li, teman-teman lainnya semua pergi menonton film.",
        correctAnswer = "Selain saya dan Xiao Li, teman-teman lainnya semua pergi menonton film.",
        illustrationRes = 0,
        audioToSpeak = "除了我和小李，其余的同学都去看电影了。",
        options = listOf(
            "Selain saya dan Xiao Li, teman-teman lainnya semua pergi menonton film.",
            "Buku ini ringkas namun isinya sangat kaya.",
            "Kita perlu mengatur intensitas kerja agar tidak cepat lelah.",
            "Ia memiliki keinginan kuat untuk belajar di luar negeri."
        )
    ),

    Exercise(
        id = "u179_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak wisatawan datang karena ketenarannya, terutama ingin menikmati pemandangan malamnya.",
        targetHanzi = "许多 游客 慕名而来 ， 尤其是 想 欣赏 其 夜景 。",
        targetPinyin = "Xǔduō yóukè mùmíng'érlái , yóuqíshì xiǎng xīnshǎng qí yèjǐng .",
        wordChips = listOf("许多:Xǔduō", "游客:yóukè", "慕名而来:mùmíng'érlái", "，:,", "尤其是:yóuqíshì", "想:xiǎng", "欣赏:xīnshǎng", "其:qí", "夜景:yèjǐng", "。:."),
        correctAnswer = "许多,游客,慕名而来,，,尤其是,想,欣赏,其,夜景,。",
        illustrationRes = 0,
        audioToSpeak = "许多游客慕名而来，尤其是想欣赏其夜景。"
    ),

    Exercise(
        id = "u179_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa buku ini saya simpan, sisanya semua disumbangkan ke perpustakaan.",
        targetHanzi = "这 几 本 书 我 留下 ， 其余 的 都 捐 给 图书馆 。",
        targetPinyin = "Zhè jǐ běn shū wǒ liúxià , qíyú de dōu juān gěi túshūguǎn .",
        wordChips = listOf("这:Zhè", "几:jǐ", "本:běn", "书:shū", "我:wǒ", "留下:liúxià", "，:,", "其余:qíyú", "的:de", "都:dōu", "捐:juān", "给:gěi", "图书馆:túshūguǎn", "。:."),
        correctAnswer = "这,几,本,书,我,留下,，,其余,的,都,捐,给,图书馆,。",
        audioToSpeak = "这几本书我留下，其余的都捐给图书馆。"
    ),

    Exercise(
        id = "u179_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal pertama sangat mudah, beberapa soal sisanya perlu dipikirkan lebih dalam.",
        targetHanzi = "第一 题 很 简单 ， 其余 几 题 需要 多 想想 。",
        targetPinyin = "Dìyī tí hěn jiǎndān , qíyú jǐ tí xūyào duō xiǎngxiang .",
        wordChips = listOf("第一:Dìyī", "题:tí", "很:hěn", "简单:jiǎndān", "，:,", "其余:qíyú", "几:jǐ", "题:tí", "需要:xūyào", "多:duō", "想想:xiǎngxiang", "。:."),
        correctAnswer = "第一,题,很,简单,，,其余,几,题,需要,多,想想,。",
        audioToSpeak = "第一题很简单，其余几题需要多想想。"
    )
)

val bab179Stage4Part2Exercises = listOf(
    Exercise(
        id = "u179_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强度",
        targetPinyin = "qiángdù",
        targetTranslation = "intensitas / kekuatan",
        correctAnswer = "intensitas / kekuatan",
        audioToSpeak = "强度",
        pictureOptions = listOf(
            PictureOption("u179_s4_p2_opt1_1", "intensitas / kekuatan", "", R.drawable.art_med_healthy, true),
            PictureOption("u179_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u179_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u179_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u179_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强烈",
        targetPinyin = "qiángliè",
        targetTranslation = "kuat / hebat / tajam",
        correctAnswer = "kuat / hebat / tajam",
        audioToSpeak = "强烈",
        pictureOptions = listOf(
            PictureOption("u179_s4_p2_opt2_1", "kuat / hebat / tajam", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u179_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u179_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u179_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s4_p2_m3_1", "其", "qí", "itu / -nya (formal)"),
            MatchPairItem("u179_s4_p2_m3_2", "其余", "qíyú", "sisanya / yang lain"),
            MatchPairItem("u179_s4_p2_m3_3", "强度", "qiángdù", "intensitas / kekuatan"),
            MatchPairItem("u179_s4_p2_m3_4", "强烈", "qiángliè", "kuat / hebat / tajam")
        )
    ),

    Exercise(
        id = "u179_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "intensitas / kekuatan",
        sentenceWithBlank = "强度 (________)",
        targetHanzi = "强度",
        targetPinyin = "qiángdù",
        correctAnswer = "qiangdu",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "d", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "强度"
    ),

    Exercise(
        id = "u179_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat / hebat / tajam",
        sentenceWithBlank = "强烈 (________)",
        targetHanzi = "强烈",
        targetPinyin = "qiángliè",
        correctAnswer = "qianglie",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "l", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "强烈"
    ),

    Exercise(
        id = "u179_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚开始 健身 时 ， 不要 把 运动 强度 调 得 太 高 。",
        targetPinyin = "Gāngkāishǐ jiànshēn shí , búyào bǎ yùndòng qiángdù tiáo de tài gāo .",
        targetTranslation = "Saat baru mulai fitnes, jangan atur intensitas olahraga terlalu tinggi.",
        correctAnswer = "Saat baru mulai fitnes, jangan atur intensitas olahraga terlalu tinggi.",
        audioToSpeak = "刚开始健身时，不要把运动强度调得太高。",
        options = listOf(
            "Saat baru mulai fitnes, jangan atur intensitas olahraga terlalu tinggi.",
            "Film ini meninggalkan kesan emosional yang sangat kuat.",
            "Selain satu kotak apel, sisanya adalah jeruk segar.",
            "Hasil karyanya terkenal karena gaya bahasanya yang unik."
        )
    ),

    Exercise(
        id = "u179_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中午 阳光 很 强烈 ， 出门 最好 戴 太阳镜 。",
        targetPinyin = "Zhōngwǔ yángguāng hěn qiángliè , chūmén zuìhǎo dài tàiyángjìng .",
        targetTranslation = "Siang hari sinar matahari sangat terik, sebaiknya pakai kacamata hitam saat keluar.",
        correctAnswer = "Siang hari sinar matahari sangat terik, sebaiknya pakai kacamata hitam saat keluar.",
        illustrationRes = 0,
        audioToSpeak = "中午阳光很强烈，出门最好戴太阳镜。",
        options = listOf(
            "Siang hari sinar matahari sangat terik, sebaiknya pakai kacamata hitam saat keluar.",
            "Intensitas kerja minggu ini jauh lebih santai.",
            "Sisanya boleh kamu bawa pulang untuk keluarga.",
            "Kualitasnya sudah diakui oleh banyak pengguna."
        )
    ),

    Exercise(
        id = "u179_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Latihan berintensitas tinggi membuat para pemain berkembang sangat cepat.",
        targetHanzi = "高 强度 的 训练 让 队员 们 提升 很 快 。",
        targetPinyin = "Gāo qiángdù de xùnliàn ràng duìyuán men tíshēng hěn kuài .",
        wordChips = listOf("高:Gāo", "强度:qiángdù", "的:de", "训练:xùnliàn", "让:ràng", "队员:duìyuán", "们:men", "提升:tíshēng", "很:hěn", "快:kuài", "。:."),
        correctAnswer = "高,强度,的,训练,让,队员,们,提升,很,快,。",
        illustrationRes = 0,
        audioToSpeak = "高强度的训练让队员们提升很快。"
    ),

    Exercise(
        id = "u179_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia memiliki rasa ingin tahu yang kuat terhadap eksplorasi sains.",
        targetHanzi = "他 对 科学 探索 有 着 强烈 的 好奇心 。",
        targetPinyin = "Tā duì kēxué tànsuǒ yǒu zhe qiángliè de hàoqíxīn .",
        wordChips = listOf("他:Tā", "对:duì", "科学:kēxué", "探索:tànsuǒ", "有:yǒu", "着:zhe", "强烈:qiángliè", "的:de", "好奇心:hàoqíxīn", "。:."),
        correctAnswer = "他,对,科学,探索,有,着,强烈,的,好奇心,。",
        audioToSpeak = "他对科学探索有着强烈的好奇心。"
    ),

    Exercise(
        id = "u179_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sangat merekomendasikan semuanya mencoba mi tarik di kedai ini.",
        targetHanzi = "我 强烈 推荐 大家 去 尝尝 这 家 店 的 拉面 。",
        targetPinyin = "Wǒ qiángliè tuījiàn dàjiā qù chángchang zhè jiā diàn de lāmiàn .",
        wordChips = listOf("我:Wǒ", "强烈:qiángliè", "推荐:tuījiàn", "大家:dàjiā", "去:qù", "尝尝:chángchang", "这:zhè", "家:jiā", "店:diàn", "的:de", "拉面:lāmiàn", "。:."),
        correctAnswer = "我,强烈,推荐,大家,去,尝尝,这,家,店,的,拉面,。",
        audioToSpeak = "我强烈推荐大家去尝尝这家店的拉面。"
    )
)
