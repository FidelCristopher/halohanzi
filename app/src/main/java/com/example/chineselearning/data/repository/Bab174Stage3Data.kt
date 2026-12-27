package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage3Part1Exercises = listOf(
    Exercise(
        id = "u174_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古老",
        targetPinyin = "gǔlǎo",
        targetTranslation = "tua / kuno sekali",
        correctAnswer = "tua / kuno sekali",
        audioToSpeak = "古老",
        pictureOptions = listOf(
            PictureOption("u174_s3_p1_opt1_1", "tua / kuno sekali", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u174_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u174_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u174_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悄悄",
        targetPinyin = "qiāoqiāo",
        targetTranslation = "diam-diam / pelan-pelan",
        correctAnswer = "diam-diam / pelan-pelan",
        audioToSpeak = "悄悄",
        pictureOptions = listOf(
            PictureOption("u174_s3_p1_opt2_1", "diam-diam / pelan-pelan", "", R.drawable.art_action_sleep, true),
            PictureOption("u174_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u174_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u174_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u174_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s3_p1_m3_1", "古老", "gǔlǎo", "tua / kuno sekali"),
            MatchPairItem("u174_s3_p1_m3_2", "悄悄", "qiāoqiāo", "diam-diam / pelan-pelan"),
            MatchPairItem("u174_s3_p1_m3_3", "人民币", "rénmínbì", "mata uang RMB / Yuan"),
            MatchPairItem("u174_s3_p1_m3_4", "特产", "tèchǎn", "produk khas daerah")
        )
    ),

    Exercise(
        id = "u174_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tua / kuno sekali",
        sentenceWithBlank = "古老 (________)",
        targetHanzi = "古老",
        targetPinyin = "gǔlǎo",
        correctAnswer = "gulao",
        keyboardKeys = listOf("g", "u", "l", "a", "o", "e", "i", "n", "h", "s", "t", "m"),
        audioToSpeak = "古老"
    ),

    Exercise(
        id = "u174_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diam-diam / pelan-pelan",
        sentenceWithBlank = "悄悄 (________)",
        targetHanzi = "悄悄",
        targetPinyin = "qiāoqiāo",
        correctAnswer = "qiaoqiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "悄悄"
    ),

    Exercise(
        id = "u174_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 古老 的 寺庙 已经 有 一千 多 年 历史 了 。",
        targetPinyin = "Zhè zuò gǔlǎo de sìmiào yǐjīng yǒu yìqiān duō nián lìshǐ le .",
        targetTranslation = "Kuil kuno ini sudah memiliki sejarah lebih dari seribu tahun.",
        correctAnswer = "Kuil kuno ini sudah memiliki sejarah lebih dari seribu tahun.",
        audioToSpeak = "这座古老的寺庙已经有一千多年历史了。",
        options = listOf(
            "Kuil kuno ini sudah memiliki sejarah lebih dari seribu tahun.",
            "Ia diam-diam meninggalkan ruang rapat agar tidak mengganggu.",
            "Di toko ini Anda bisa membayar memakai mata uang RMB.",
            "Teh hijau adalah produk khas terkenal dari daerah ini."
        )
    ),

    Exercise(
        id = "u174_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孩子 睡着 了 ， 妈妈 悄悄 地 关 上 了 门 。",
        targetPinyin = "Háizi shuìzháo le , māma qiāoqiāo de guān shàng le mén .",
        targetTranslation = "Anaknya sudah tertidur, ibu pelan-pelan menutup pintu.",
        correctAnswer = "Anaknya sudah tertidur, ibu pelan-pelan menutup pintu.",
        illustrationRes = 0,
        audioToSpeak = "孩子睡着了，妈妈悄悄地关上了门。",
        options = listOf(
            "Anaknya sudah tertidur, ibu pelan-pelan menutup pintu.",
            "Kota tua ini memiliki tembok batu yang sangat kuno.",
            "Harga tiket masuk museum ini lima puluh RMB.",
            "Saya membeli beberapa oleh-oleh produk khas untuk keluarga."
        )
    ),

    Exercise(
        id = "u174_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiongkok adalah negeri kuno dengan sejarah yang panjang.",
        targetHanzi = "中国 是 一 个 历史 悠久 的 古老 国度 。",
        targetPinyin = "Zhōngguó shì yí ge lìshǐ yōujiǔ de gǔlǎo guódù .",
        wordChips = listOf("中国:Zhōngguó", "是:shì", "一:yí", "个:ge", "历史:lìshǐ", "悠久:yōujiǔ", "的:de", "古老:gǔlǎo", "国度:guódù", "。:."),
        correctAnswer = "中国,是,一,个,历史,悠久,的,古老,国度,。",
        illustrationRes = 0,
        audioToSpeak = "中国是一个历史悠久的古老国度。"
    ),

    Exercise(
        id = "u174_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi datang diam-diam tanpa terasa.",
        targetHanzi = "春天 在 不知不觉 中 悄悄 来 了 。",
        targetPinyin = "Chūntiān zài bùzhībùjué zhōng qiāoqiāo lái le .",
        wordChips = listOf("春天:Chūntiān", "在:zài", "不知不觉:bùzhībùjué", "中:zhōng", "悄悄:qiāoqiāo", "来:lái", "了:le", "。:."),
        correctAnswer = "春天,在,不知不觉,中,悄悄,来,了,。",
        audioToSpeak = "春天在不知不觉中悄悄来了。"
    ),

    Exercise(
        id = "u174_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia diam-diam memberi tahu saya sebuah rencana kejutan.",
        targetHanzi = "她 悄悄 告诉 我 一 个 惊喜 计划 。",
        targetPinyin = "Tā qiāoqiāo gàosu wǒ yí ge jīngxǐ jìhuà .",
        wordChips = listOf("她:Tā", "悄悄:qiāoqiāo", "告诉:gàosu", "我:wǒ", "一:yí", "个:ge", "惊喜:jīngxǐ", "计划:jìhuà", "。:."),
        correctAnswer = "她,悄悄,告诉,我,一,个,惊喜,计划,。",
        audioToSpeak = "她悄悄告诉我一个惊喜计划。"
    )
)

val bab174Stage3Part2Exercises = listOf(
    Exercise(
        id = "u174_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人民币",
        targetPinyin = "rénmínbì",
        targetTranslation = "mata uang RMB / Yuan",
        correctAnswer = "mata uang RMB / Yuan",
        audioToSpeak = "人民币",
        pictureOptions = listOf(
            PictureOption("u174_s3_p2_opt1_1", "mata uang RMB / Yuan", "", R.drawable.art_etq_gift, true),
            PictureOption("u174_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u174_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u174_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特产",
        targetPinyin = "tèchǎn",
        targetTranslation = "produk khas daerah",
        correctAnswer = "produk khas daerah",
        audioToSpeak = "特产",
        pictureOptions = listOf(
            PictureOption("u174_s3_p2_opt2_1", "produk khas daerah", "", R.drawable.art_food_tea, true),
            PictureOption("u174_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u174_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u174_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s3_p2_m3_1", "古老", "gǔlǎo", "tua / kuno sekali"),
            MatchPairItem("u174_s3_p2_m3_2", "悄悄", "qiāoqiāo", "diam-diam / pelan-pelan"),
            MatchPairItem("u174_s3_p2_m3_3", "人民币", "rénmínbì", "mata uang RMB / Yuan"),
            MatchPairItem("u174_s3_p2_m3_4", "特产", "tèchǎn", "produk khas daerah")
        )
    ),

    Exercise(
        id = "u174_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mata uang RMB / Yuan",
        sentenceWithBlank = "人民币 (________)",
        targetHanzi = "人民币",
        targetPinyin = "rénmínbì",
        correctAnswer = "renminbi",
        keyboardKeys = listOf("r", "e", "n", "m", "i", "b", "a", "o", "u", "g", "h", "s"),
        audioToSpeak = "人民币"
    ),

    Exercise(
        id = "u174_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "produk khas daerah",
        sentenceWithBlank = "特产 (________)",
        targetHanzi = "特产",
        targetPinyin = "tèchǎn",
        correctAnswer = "techan",
        keyboardKeys = listOf("t", "e", "c", "h", "a", "n", "i", "o", "u", "g", "s", "l"),
        audioToSpeak = "特产"
    ),

    Exercise(
        id = "u174_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 纪念品 卖 八十 元 人民币 。",
        targetPinyin = "Zhè jiàn jìniànpǐn mài bāshí yuán rénmínbì .",
        targetTranslation = "Suvenir ini dijual seharga delapan puluh yuan RMB.",
        correctAnswer = "Suvenir ini dijual seharga delapan puluh yuan RMB.",
        audioToSpeak = "这件纪念品卖八十元人民币。",
        options = listOf(
            "Suvenir ini dijual seharga delapan puluh yuan RMB.",
            "Setiap pulang kampung saya selalu membawa produk khas.",
            "Lagu rakyat kuno ini masih dinyanyikan sampai sekarang.",
            "Ia berjalan pelan-pelan masuk ke perpustakaan."
        )
    ),

    Exercise(
        id = "u174_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "去 旅游 时 ， 我 喜欢 品尝 当地 的 特产 。",
        targetPinyin = "Qù lǚyóu shí , wǒ xǐhuan pǐncháng dāngdì de tèchǎn .",
        targetTranslation = "Saat berwisata, saya suka mencicipi produk khas setempat.",
        correctAnswer = "Saat berwisata, saya suka mencicipi produk khas setempat.",
        illustrationRes = 0,
        audioToSpeak = "去旅游时，我喜欢品尝当地的特产。",
        options = listOf(
            "Saat berwisata, saya suka mencicipi produk khas setempat.",
            "Saya ingin menukar dolar ke mata uang RMB di bank.",
            "Desa kuno ini terletak di kaki pegunungan.",
            "Salju turun diam-diam sepanjang malam."
        )
    ),

    Exercise(
        id = "u174_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ke luar negeri saya menukar sedikit RMB di bank.",
        targetHanzi = "出国 前 我 在 银行 换 了 一些 人民币 。",
        targetPinyin = "Chūguó qián wǒ zài yínháng huàn le yìxiē rénmínbì .",
        wordChips = listOf("出国:Chūguó", "前:qián", "我:wǒ", "在:zài", "银行:yínháng", "换:huàn", "了:le", "一些:yìxiē", "人民币:rénmínbì", "。:."),
        correctAnswer = "出国,前,我,在,银行,换,了,一些,人民币,。",
        illustrationRes = 0,
        audioToSpeak = "出国前我在银行换了一些人民币。"
    ),

    Exercise(
        id = "u174_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teh jenis ini adalah produk khas paling terkenal dari kampung halaman kami.",
        targetHanzi = "这 种 茶叶 是 我们 家乡 最 有名 的 特产 。",
        targetPinyin = "Zhè zhǒng cháyè shì wǒmen jiāxiāng zuì yǒumíng de tèchǎn .",
        wordChips = listOf("这:Zhè", "种:zhǒng", "茶叶:cháyè", "是:shì", "我们:wǒmen", "家乡:jiāxiāng", "最:zuì", "有名:yǒumíng", "的:de", "特产:tèchǎn", "。:."),
        correctAnswer = "这,种,茶叶,是,我们,家乡,最,有名,的,特产,。",
        audioToSpeak = "这种茶叶是我们家乡最有名的特产。"
    ),

    Exercise(
        id = "u174_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman mengirimkan saya satu kotak produk khas Yunnan.",
        targetHanzi = "朋友 给 我 寄 来 了 一 箱 云南 特产 。",
        targetPinyin = "Péngyou gěi wǒ jì lái le yì xiāng Yúnnán tèchǎn .",
        wordChips = listOf("朋友:Péngyou", "给:gěi", "我:wǒ", "寄:jì", "来:lái", "了:le", "一:yì", "箱:xiāng", "云南:Yúnnán", "特产:tèchǎn", "。:."),
        correctAnswer = "朋友,给,我,寄,来,了,一,箱,云南,特产,。",
        audioToSpeak = "朋友给我寄来了一箱云南特产。"
    )
)
