package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 145 (New HSK 5) — Stage 3: 黑, 红, 黄瓜, 灰
val bab145Stage3Part1Exercises = listOf(
    Exercise(
        id = "u145_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑",
        targetPinyin = "hēi",
        targetTranslation = "hitam / gelap",
        correctAnswer = "hitam / gelap",
        audioToSpeak = "黑",
        pictureOptions = listOf(
            PictureOption("u145_s3_p1_q1_o_1", "hitam / gelap", "", R.drawable.art_cloth_coat, true),
            PictureOption("u145_s3_p1_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u145_s3_p1_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s3_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u145_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红",
        targetPinyin = "hóng",
        targetTranslation = "merah",
        correctAnswer = "merah",
        audioToSpeak = "红",
        pictureOptions = listOf(
            PictureOption("u145_s3_p1_q2_o_1", "merah", "", R.drawable.art_nature_flower, true),
            PictureOption("u145_s3_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u145_s3_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u145_s3_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u145_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s3_p1_q3_1", "黑", "hēi", "hitam / gelap"),
            MatchPairItem("u145_s3_p1_q3_2", "红", "hóng", "merah"),
            MatchPairItem("u145_s3_p1_q3_3", "枫叶", "fēngyè", "daun maple"),
            MatchPairItem("u145_s3_p1_q3_4", "夜晚", "yèwǎn", "malam hari")
        )
    ),

    Exercise(
        id = "u145_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hitam / gelap",
        sentenceWithBlank = "黑 (________)",
        targetHanzi = "黑",
        targetPinyin = "hēi",
        correctAnswer = "hei",
        keyboardKeys = listOf("h", "e", "i", "a", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "黑"
    ),

    Exercise(
        id = "u145_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merah",
        sentenceWithBlank = "红 (________)",
        targetHanzi = "红",
        targetPinyin = "hóng",
        correctAnswer = "hong",
        keyboardKeys = listOf("h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "j", "l"),
        audioToSpeak = "红"
    ),

    Exercise(
        id = "u145_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 天 黑 得 早 下午 五点 半 街灯 就 全 亮 了",
        targetPinyin = "Dōngtiān tiān hēi de zǎo xiàwǔ wǔdiǎn bàn jiēdēng jiù quán liàng le",
        targetTranslation = "Di musim dingin hari cepat gelap, pukul setengah enam sore lampu jalan sudah menyala semua.",
        options = listOf(
            "Di musim dingin hari cepat gelap, pukul setengah enam sore lampu jalan sudah menyala semua.",
            "Di musim semi bunga cepat mekar, taman kota penuh warna-warni setiap akhir pekan.",
            "Di musim panas buah sangat melimpah, semangka segar dijual di setiap sudut pasar.",
            "Di musim gugur udara terasa sejuk, banyak keluarga pergi mendaki bukit bersama."
        ),
        correctAnswer = "Di musim dingin hari cepat gelap, pukul setengah enam sore lampu jalan sudah menyala semua.",
        audioToSpeak = "冬天天黑得早下午五点半街灯就全亮了。"
    ),

    Exercise(
        id = "u145_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "深秋 时节 漫山 遍野 的 枫叶 红 得 像 燃烧 的 晚霞",
        targetPinyin = "Shēnqiū shíjié mànshān biànyě de fēngyè hóng de xiàng ránshāo de wǎnxiá",
        targetTranslation = "Di penghujung musim gugur, daun maple di seluruh bukit memerah bagaikan cahaya senja.",
        options = listOf(
            "Di penghujung musim gugur, daun maple di seluruh bukit memerah bagaikan cahaya senja.",
            "Di awal pagi hari, jalanan di sekitar taman dipenuhi warga yang sedang joging.",
            "Di ruang baca kampus, para mahasiswa sibuk menyiapkan presentasi proyek akhir.",
            "Di kedai teh tradisional, aroma daun teh melati tercium sangat harum dan menenangkan."
        ),
        correctAnswer = "Di penghujung musim gugur, daun maple di seluruh bukit memerah bagaikan cahaya senja.",
        audioToSpeak = "深秋时节漫山遍野的枫叶红得像燃烧的晚霞。"
    ),

    Exercise(
        id = "u145_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 摘 下 一 朵 鲜 红 的 玫瑰 插 进 了 透明 的 花瓶 里",
        targetPinyin = "Tā zhāi xià yì duǒ xiān hóng de méiguī chā jìn le tòumíng de huāpíng lǐ",
        targetTranslation = "Ia memetik sekuntum mawar merah segar lalu menaruhnya ke dalam vas bening.",
        sentenceWithBlank = "Ia memetik sekuntum mawar ________ segar lalu menaruhnya ke dalam vas bening.",
        options = listOf("merah", "abu-abu", "gelap", "ungu"),
        correctAnswer = "merah",
        audioToSpeak = "她摘下一朵鲜红的玫瑰插进了透明的花瓶里。"
    ),

    Exercise(
        id = "u145_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit malam yang hitam pekat bertaburan bintang yang berkilau.",
        targetHanzi = "漆 黑 的 夜空 闪烁 着 繁星",
        targetPinyin = "Qī hēi de yèkōng shǎnshuò zhe fánxīng",
        wordChips = listOf("漆:Qī", "黑:hēi", "的:de", "夜空:yèkōng", "闪烁:shǎnshuò", "着:zhe", "繁星:fánxīng"),
        correctAnswer = "漆,黑,的,夜空,闪烁,着,繁星",
        illustrationRes = 0,
        audioToSpeak = "漆黑的夜空闪烁着繁星。"
    ),

    Exercise(
        id = "u145_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lampion merah menghiasi seluruh jalanan menjelang Tahun Baru Imlek.",
        targetHanzi = "红 灯笼 挂 满 了 整 条 街道",
        targetPinyin = "Hóng dēnglong guà mǎn le zhěng tiáo jiēdào",
        wordChips = listOf("红:Hóng", "灯笼:dēnglong", "挂:guà", "满:mǎn", "了:le", "整:zhěng", "条:tiáo", "街道:jiēdào"),
        correctAnswer = "红,灯笼,挂,满,了,整,条,街道",
        audioToSpeak = "红灯笼挂满了整条街道。"
    )
)

val bab145Stage3Part2Exercises = listOf(
    Exercise(
        id = "u145_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄瓜",
        targetPinyin = "huángguā",
        targetTranslation = "mentimun",
        correctAnswer = "mentimun",
        audioToSpeak = "黄瓜",
        pictureOptions = listOf(
            PictureOption("u145_s3_p2_q1_o_1", "mentimun", "", R.drawable.art_action_eat, true),
            PictureOption("u145_s3_p2_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s3_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s3_p2_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u145_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰",
        targetPinyin = "huī",
        targetTranslation = "abu / debu / abu-abu",
        correctAnswer = "abu / debu / abu-abu",
        audioToSpeak = "灰",
        pictureOptions = listOf(
            PictureOption("u145_s3_p2_q2_o_1", "abu / debu / abu-abu", "", R.drawable.art_weather_cold, true),
            PictureOption("u145_s3_p2_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u145_s3_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u145_s3_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u145_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s3_p2_q3_1", "黄瓜", "huángguā", "mentimun"),
            MatchPairItem("u145_s3_p2_q3_2", "灰", "huī", "debu / abu"),
            MatchPairItem("u145_s3_p2_q3_3", "爽口", "shuǎngkǒu", "segar renyah"),
            MatchPairItem("u145_s3_p2_q3_4", "擦拭", "cāshì", "mengelap")
        )
    ),

    Exercise(
        id = "u145_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mentimun",
        sentenceWithBlank = "黄瓜 (________)",
        targetHanzi = "黄瓜",
        targetPinyin = "huángguā",
        correctAnswer = "huanggua",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j", "l"),
        audioToSpeak = "黄瓜"
    ),

    Exercise(
        id = "u145_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "abu / debu / abu-abu",
        sentenceWithBlank = "灰 (________)",
        targetHanzi = "灰",
        targetPinyin = "huī",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "灰"
    ),

    Exercise(
        id = "u145_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 凉拌 一 盘 清脆 爽口 的 拍 黄瓜 既 开胃 又 解暑",
        targetPinyin = "Xiàtiān liángbàn yì pán qīngcuì shuǎngkǒu de pāi huángguā jì kāiwèi yòu jiěshǔ",
        targetTranslation = "Di musim panas, sepiring salad mentimun renyah segar menggugah selera sekaligus menyegarkan.",
        options = listOf(
            "Di musim panas, sepiring salad mentimun renyah segar menggugah selera sekaligus menyegarkan.",
            "Di musim dingin, secangkir teh jahe hangat membantu menghangatkan tubuh sepulang kerja.",
            "Di akhir pekan, berjalan santai di tepi danau membuat pikiran jauh lebih rileks.",
            "Di pagi hari, membaca berita terbaru sambil sarapan adalah kebiasaan ayah setiap hari."
        ),
        correctAnswer = "Di musim panas, sepiring salad mentimun renyah segar menggugah selera sekaligus menyegarkan.",
        audioToSpeak = "夏天凉拌一盘清脆爽口的拍黄瓜既开胃又解暑。"
    ),

    Exercise(
        id = "u145_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 排 书架 好久 没 擦 了 上面 落 了 细细 一 层 灰",
        targetPinyin = "Zhè pái shūjià hǎojiǔ méi cā le shàngmiàn luò le xìxì yì céng huī",
        targetTranslation = "Deretan rak buku ini sudah lama tidak dilap, di atasnya tertutupi selapis debu halus.",
        options = listOf(
            "Deretan rak buku ini sudah lama tidak dilap, di atasnya tertutupi selapis debu halus.",
            "Deretan pohon bunga di tepi jalan ini mulai bermekaran menyambut datangnya musim semi.",
            "Deretan kursi di ruang tunggu stasiun ini baru saja diganti dengan yang lebih nyaman.",
            "Deretan kios buah di pasar pagi ini menjual aneka buah lokal segar setiap hari."
        ),
        correctAnswer = "Deretan rak buku ini sudah lama tidak dilap, di atasnya tertutupi selapis debu halus.",
        audioToSpeak = "这排书架好久没擦了上面落了细细一层灰。"
    ),

    Exercise(
        id = "u145_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "奶奶 在 菜园 里 摘 了 几 根 带着 露珠 的 新鲜 黄瓜",
        targetPinyin = "Nǎinai zài càiyuán lǐ zhāi le jǐ gēn dàizhe lùzhū de xīnxiān huángguā",
        targetTranslation = "Nenek memetik beberapa batang mentimun segar yang masih berembun di kebun sayur.",
        sentenceWithBlank = "Nenek memetik beberapa batang ________ segar yang masih berembun di kebun sayur.",
        options = listOf("mentimun", "debu", "cahaya", "volume"),
        correctAnswer = "mentimun",
        audioToSpeak = "奶奶在菜园里摘了几根带着露珠的新鲜黄瓜。"
    ),

    Exercise(
        id = "u145_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong lap debu di atas meja dengan kain basah yang bersih.",
        targetHanzi = "请 用 湿布 擦 掉 桌上 的 灰",
        targetPinyin = "Qǐng yòng shībù cā diào zhuōshàng de huī",
        wordChips = listOf("请:Qǐng", "用:yòng", "湿布:shībù", "擦:cā", "掉:diào", "桌上:zhuōshàng", "的:de", "灰:huī"),
        correctAnswer = "请,用,湿布,擦,掉,桌上,的,灰",
        illustrationRes = 0,
        audioToSpeak = "请用湿布擦掉桌上的灰。"
    ),

    Exercise(
        id = "u145_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mentimun yang baru dipetik dari kebun sangat renyah dan segar.",
        targetHanzi = "刚 摘 的 黄瓜 又 脆 又 爽口",
        targetPinyin = "Gāng zhāi de huángguā yòu cuì yòu shuǎngkǒu",
        wordChips = listOf("刚:Gāng", "摘:zhāi", "的:de", "黄瓜:huángguā", "又:yòu", "脆:cuì", "又:yòu", "爽口:shuǎngkǒu"),
        correctAnswer = "刚,摘,的,黄瓜,又,脆,又,爽口",
        audioToSpeak = "刚摘的黄瓜又脆又爽口。"
    )
)
