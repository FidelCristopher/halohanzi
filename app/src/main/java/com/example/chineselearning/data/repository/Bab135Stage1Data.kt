package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 135 (New HSK 5) — Stage 1: 称, 非洲, 恢复, 捡
val bab135Stage1Part1Exercises = listOf(
    Exercise(
        id = "u135_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称",
        targetPinyin = "chēng",
        targetTranslation = "menimbang / menyebut",
        correctAnswer = "menimbang / menyebut",
        audioToSpeak = "称",
        pictureOptions = listOf(
            PictureOption("u135_s1_p1_q1_o_1", "menimbang / menyebut", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u135_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u135_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u135_s1_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u135_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "非洲",
        targetPinyin = "Fēizhōu",
        targetTranslation = "Afrika",
        correctAnswer = "Afrika",
        audioToSpeak = "非洲",
        pictureOptions = listOf(
            PictureOption("u135_s1_p1_q2_o_1", "Afrika", "", R.drawable.art_tour_travel, true),
            PictureOption("u135_s1_p1_q2_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u135_s1_p1_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s1_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u135_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s1_p1_q3_1", "称", "chēng", "menimbang / menyebut"),
            MatchPairItem("u135_s1_p1_q3_2", "非洲", "Fēizhōu", "Afrika"),
            MatchPairItem("u135_s1_p1_q3_3", "体重", "tǐzhòng", "berat badan"),
            MatchPairItem("u135_s1_p1_q3_4", "草原", "cǎoyuán", "padang rumput")
        )
    ),

    Exercise(
        id = "u135_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menimbang / menyebut",
        sentenceWithBlank = "称 (________)",
        targetHanzi = "称",
        targetPinyin = "chēng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "称"
    ),

    Exercise(
        id = "u135_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Afrika",
        sentenceWithBlank = "非洲 (________)",
        targetHanzi = "非洲",
        targetPinyin = "Fēizhōu",
        correctAnswer = "feizhou",
        keyboardKeys = listOf("f", "e", "i", "z", "h", "o", "u", "a", "b", "d", "g", "j"),
        audioToSpeak = "非洲"
    ),

    Exercise(
        id = "u135_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 称 两 斤 新鲜 的 苹果 和 一 斤 香蕉",
        targetPinyin = "Qǐng bāng wǒ chēng liǎng jīn xīnxiān de píngguǒ hé yì jīn xiāngjiāo",
        targetTranslation = "Tolong timbangkan saya dua kati apel segar dan satu kati pisang.",
        options = listOf(
            "Tolong timbangkan saya dua kati apel segar dan satu kati pisang.",
            "Tolong kirimkan dokumen laporan ini ke ruang rapat sebelum makan siang.",
            "Tolong bukakan jendela kamar agar udara pagi yang segar bisa masuk.",
            "Tolong simpan payung lipat ini di dekat pintu masuk rumah."
        ),
        correctAnswer = "Tolong timbangkan saya dua kati apel segar dan satu kati pisang.",
        audioToSpeak = "请帮我称两斤新鲜的苹果和一斤香蕉。"
    ),

    Exercise(
        id = "u135_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 纪录片 拍摄 了 非洲 大草原 上 壮观 的 动物 迁徙",
        targetPinyin = "Zhè bù jìlùpiàn pāishè le Fēizhōu dàcǎoyuán shàng zhuàngguān de dòngwù qiānxǐ",
        targetTranslation = "Film dokumenter ini merekam migrasi satwa yang megah di padang rumput Afrika.",
        options = listOf(
            "Film dokumenter ini merekam migrasi satwa yang megah di padang rumput Afrika.",
            "Buku panduan ini menjelaskan rute kereta wisata di sepanjang pegunungan utara.",
            "Pameran foto ini menampilkan kehidupan sehari-hari nelayan di desa pesisir.",
            "Konser musik ini menggabungkan alat musik tradisional dengan orkestra modern."
        ),
        correctAnswer = "Film dokumenter ini merekam migrasi satwa yang megah di padang rumput Afrika.",
        audioToSpeak = "这部纪录片拍摄了非洲大草原上壮观的动物迁徙。"
    ),

    Exercise(
        id = "u135_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 都 亲切 地 称 这 位 慈祥 的 退休 老师 为 陈奶奶",
        targetPinyin = "Dàjiā dōu qīnqiè de chēng zhè wèi cíxiáng de tuìxiū lǎoshī wéi Chénnǎinai",
        targetTranslation = "Semua orang dengan akrab menyebut pensiunan guru yang ramah ini Nenek Chen.",
        sentenceWithBlank = "Semua orang dengan akrab ________ pensiunan guru yang ramah ini Nenek Chen.",
        options = listOf("menyebut", "memungut", "mencari", "memulihkan"),
        correctAnswer = "menyebut",
        audioToSpeak = "大家都亲切地称这位慈祥的退休老师为陈奶奶。"
    ),

    Exercise(
        id = "u135_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kopi khas Afrika terkenal memiliki aroma buah yang segar.",
        targetHanzi = "非洲 咖啡 以 独特 的 果香 闻名",
        targetPinyin = "Fēizhōu kāfēi yǐ dútè de guǒxiāng wénmíng",
        wordChips = listOf("非洲:Fēizhōu", "咖啡:kāfēi", "以:yǐ", "独特:dútè", "的:de", "果香:guǒxiāng", "闻名:wénmíng"),
        correctAnswer = "非洲,咖啡,以,独特,的,果香,闻名",
        illustrationRes = 0,
        audioToSpeak = "非洲咖啡以独特的果香闻名。"
    ),

    Exercise(
        id = "u135_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong timbang dulu berat koper ini sebelum naik pesawat.",
        targetHanzi = "登机 前 请 先 称 一下 行李 重量",
        targetPinyin = "Dēngjī qián qǐng xiān chēng yíxià xíngli zhòngliàng",
        wordChips = listOf("登机:Dēngjī", "前:qián", "请:qǐng", "先:xiān", "称:chēng", "一下:yíxià", "行李:xíngli", "重量:zhòngliàng"),
        correctAnswer = "登机,前,请,先,称,一下,行李,重量",
        audioToSpeak = "登机前请先称一下行李重量。"
    )
)

val bab135Stage1Part2Exercises = listOf(
    Exercise(
        id = "u135_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恢复",
        targetPinyin = "huīfù",
        targetTranslation = "pulih / memulihkan",
        correctAnswer = "pulih / memulihkan",
        audioToSpeak = "恢复",
        pictureOptions = listOf(
            PictureOption("u135_s1_p2_q1_o_1", "pulih / memulihkan", "", R.drawable.art_med_healthy, true),
            PictureOption("u135_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u135_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u135_s1_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u135_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捡",
        targetPinyin = "jiǎn",
        targetTranslation = "memungut / mengambil dari lantai",
        correctAnswer = "memungut / mengambil dari lantai",
        audioToSpeak = "捡",
        pictureOptions = listOf(
            PictureOption("u135_s1_p2_q2_o_1", "memungut / mengambil dari lantai", "", R.drawable.art_pos_down, true),
            PictureOption("u135_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s1_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u135_s1_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u135_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s1_p2_q3_1", "恢复", "huīfù", "pulih / memulihkan"),
            MatchPairItem("u135_s1_p2_q3_2", "捡", "jiǎn", "memungut"),
            MatchPairItem("u135_s1_p2_q3_3", "精力", "jīnglì", "energi / semangat"),
            MatchPairItem("u135_s1_p2_q3_4", "钱包", "qiánbāo", "dompet")
        )
    ),

    Exercise(
        id = "u135_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulih / memulihkan",
        sentenceWithBlank = "恢复 (________)",
        targetHanzi = "恢复",
        targetPinyin = "huīfù",
        correctAnswer = "huifu",
        keyboardKeys = listOf("h", "u", "i", "f", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "恢复"
    ),

    Exercise(
        id = "u135_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memungut / mengambil dari lantai",
        sentenceWithBlank = "捡 (________)",
        targetHanzi = "捡",
        targetPinyin = "jiǎn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "捡"
    ),

    Exercise(
        id = "u135_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好好 睡 了 一 觉 之后 我 的 体力 终于 恢复 过来 了",
        targetPinyin = "Hǎohāo shuì le yí jiào zhīhòu wǒ de tǐlì zhōngyú huīfù guòlái le",
        targetTranslation = "Setelah tidur nyenyak semalam, tenagaku akhirnya pulih kembali.",
        options = listOf(
            "Setelah tidur nyenyak semalam, tenagaku akhirnya pulih kembali.",
            "Setelah berbelanja di pasar pagi, ibu langsung menyiapkan bahan sarapan.",
            "Setelah selesai membersihkan kamar, kami duduk santai sambil minum teh.",
            "Setelah kereta berhenti di stasiun, para penumpang turun dengan tertib."
        ),
        correctAnswer = "Setelah tidur nyenyak semalam, tenagaku akhirnya pulih kembali.",
        audioToSpeak = "好好睡了一觉之后我的体力终于恢复过来了。"
    ),

    Exercise(
        id = "u135_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 公园 门口 捡 到 一 个 钱包 立刻 交给 了 保安",
        targetPinyin = "Tā zài gōngyuán ménkǒu jiǎn dào yí gè qiánbāo lìkè jiāogěi le bǎoān",
        targetTranslation = "Ia memungut sebuah dompet di depan gerbang taman dan langsung menyerahkannya ke satpam.",
        options = listOf(
            "Ia memungut sebuah dompet di depan gerbang taman dan langsung menyerahkannya ke satpam.",
            "Ia membeli seikat bunga segar di toko sudut jalan untuk hadiah ulang tahun ibunya.",
            "Ia meminjam dua buku cerita dari perpustakaan daerah untuk dibaca akhir pekan.",
            "Ia memesan tiket kereta cepat secara daring untuk perjalanan dinas minggu depan."
        ),
        correctAnswer = "Ia memungut sebuah dompet di depan gerbang taman dan langsung menyerahkannya ke satpam.",
        audioToSpeak = "他在公园门口捡到一个钱包立刻交给了保安。"
    ),

    Exercise(
        id = "u135_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 一 周 的 休息 和 调养 她 的 身体 已经 恢复 健康",
        targetPinyin = "Jīngguò yì zhōu de xiūxi hé tiáoyǎng tā de shēntǐ yǐjīng huīfù jiànkāng",
        targetTranslation = "Setelah satu minggu beristirahat dan perawatan, tubuhnya sudah pulih sehat kembali.",
        sentenceWithBlank = "Setelah satu minggu beristirahat dan perawatan, tubuhnya sudah ________ sehat kembali.",
        options = listOf("pulih", "misterius", "insomnia", "terburu-buru"),
        correctAnswer = "pulih",
        audioToSpeak = "经过一周的休息和调养她的身体已经恢复健康。"
    ),

    Exercise(
        id = "u135_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong pungut bolpoin yang jatuh di bawah meja itu.",
        targetHanzi = "请 帮 我 捡 一下 地上 的 笔",
        targetPinyin = "Qǐng bāng wǒ jiǎn yíxià dìshàng de bǐ",
        wordChips = listOf("请:Qǐng", "帮:bāng", "我:wǒ", "捡:jiǎn", "一下:yíxià", "地上:dìshàng", "的:de", "笔:bǐ"),
        correctAnswer = "请,帮,我,捡,一下,地上,的,笔",
        illustrationRes = 0,
        audioToSpeak = "请帮我捡一下地上的笔。"
    ),

    Exercise(
        id = "u135_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidur siang sebentar membantu tubuh cepat memulihkan energi.",
        targetHanzi = "午睡 一会儿 能 让 精力 快速 恢复",
        targetPinyin = "Wǔshuì yíhuìr néng ràng jīnglì kuàisù huīfù",
        wordChips = listOf("午睡:Wǔshuì", "一会儿:yíhuìr", "能:néng", "让:ràng", "精力:jīnglì", "快速:kuàisù", "恢复:huīfù"),
        correctAnswer = "午睡,一会儿,能,让,精力,快速,恢复",
        audioToSpeak = "午睡一会儿能让精力快速恢复。"
    )
)
