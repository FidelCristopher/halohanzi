package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 126 (New HSK 5) — Stage 4: 傻, 石头, 手指, 头
val bab126Stage4Part1Exercises = listOf(
    Exercise(
        id = "u126_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "傻",
        targetPinyin = "shǎ",
        targetTranslation = "polos / konyol",
        correctAnswer = "polos / konyol",
        audioToSpeak = "傻",
        pictureOptions = listOf(
            PictureOption("u126_s4_p1_q1_o_1", "polos / konyol", "", R.drawable.art_child_boy, true),
            PictureOption("u126_s4_p1_q1_o_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u126_s4_p1_q1_o_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u126_s4_p1_q1_o_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u126_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "石头",
        targetPinyin = "shítou",
        targetTranslation = "batu",
        correctAnswer = "batu",
        audioToSpeak = "石头",
        pictureOptions = listOf(
            PictureOption("u126_s4_p1_q2_o_1", "batu", "", R.drawable.art_weather_cold, true),
            PictureOption("u126_s4_p1_q2_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u126_s4_p1_q2_o_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u126_s4_p1_q2_o_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u126_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s4_p1_q3_1", "傻", "shǎ", "polos / konyol"),
            MatchPairItem("u126_s4_p1_q3_2", "石头", "shítou", "batu"),
            MatchPairItem("u126_s4_p1_q3_3", "天真", "tiānzhēn", "polos / lugu"),
            MatchPairItem("u126_s4_p1_q3_4", "鹅卵石", "éluǎnshí", "batu kali")
        )
    ),

    Exercise(
        id = "u126_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "polos / konyol",
        sentenceWithBlank = "傻 (________)",
        targetHanzi = "傻",
        targetPinyin = "shǎ",
        correctAnswer = "sha",
        keyboardKeys = listOf("s", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "傻"
    ),

    Exercise(
        id = "u126_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batu",
        sentenceWithBlank = "石头 (________)",
        targetHanzi = "石头",
        targetPinyin = "shítou",
        correctAnswer = "shitou",
        keyboardKeys = listOf("s", "h", "i", "t", "o", "u", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "石头"
    ),

    Exercise(
        id = "u126_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 站在 雨 里 傻 等 了 快 进 屋 喝 杯 热茶 吧",
        targetPinyin = "Bié zhànzài yǔ lǐ shǎ děng le kuài jìn wū hē bēi rèchá ba",
        targetTranslation = "Jangan berdiri menunggu konyol di tengah hujan, cepat masuk rumah minum teh hangat!",
        options = listOf(
            "Jangan berdiri menunggu konyol di tengah hujan, cepat masuk rumah minum teh hangat!",
            "Jangan lupa membawa jaket tebal saat mendaki gunung di akhir pekan!",
            "Jangan terburu-buru keluar rumah sebelum sarapan pagi selesai dimakan!",
            "Jangan menaruh gelas panas langsung di atas permukaan meja kayu baru!"
        ),
        correctAnswer = "Jangan berdiri menunggu konyol di tengah hujan, cepat masuk rumah minum teh hangat!",
        audioToSpeak = "别站在雨里傻等了快进屋喝杯热茶吧。"
    ),

    Exercise(
        id = "u126_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小溪 边 的 石头 被 流水 冲刷 得 又 圆 又 光滑",
        targetPinyin = "Xiǎoxī biān de shítou bèi liúshuǐ chōngshuā de yòu yuán yòu guānghuá",
        targetTranslation = "Batu-batu di tepi sungai kecil terkikis aliran air hingga bulat dan halus.",
        options = listOf(
            "Batu-batu di tepi sungai kecil terkikis aliran air hingga bulat dan halus.",
            "Pepohonan di lereng bukit tumbuh subur setelah diguyur hujan musim semi.",
            "Jalan setapak di taman kota diterangi lampu taman yang hangat di malam hari.",
            "Jembatan kayu di atas danau menjadi tempat favorit pengunjung berfoto."
        ),
        correctAnswer = "Batu-batu di tepi sungai kecil terkikis aliran air hingga bulat dan halus.",
        audioToSpeak = "小溪边的石头被流水冲刷得又圆又光滑。"
    ),

    Exercise(
        id = "u126_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "山路 上 散落 着 大小 不一 的 石头 走路 要 小心",
        targetPinyin = "Shānlù shang sànluò zhe dàxiǎo bùyī de shítou zǒulù yào xiǎoxīn",
        targetTranslation = "Di jalan pegunungan tersebar batu berbagai ukuran, berjalanlah dengan hati-hati.",
        sentenceWithBlank = "Di jalan pegunungan tersebar ________ berbagai ukuran, berjalanlah dengan hati-hati.",
        options = listOf("batu", "gigi", "otak", "jari"),
        correctAnswer = "batu",
        audioToSpeak = "山路上散落着大小不一的石头走路要小心。"
    ),

    Exercise(
        id = "u126_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia tertawa polos sambil menggaruk kepala karena lupa membawa kunci.",
        targetHanzi = "他 不好意思 地 傻 笑 了 起来",
        targetPinyin = "Tā bùhǎoyìsi de shǎ xiào le qǐlái",
        wordChips = listOf("他:Tā", "不好意思:bùhǎoyìsi", "地:de", "傻:shǎ", "笑:xiào", "了:le", "起来:qǐlái"),
        correctAnswer = "他,不好意思,地,傻,笑,了,起来",
        illustrationRes = 0,
        audioToSpeak = "他不好意思地傻笑了起来。"
    ),

    Exercise(
        id = "u126_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak kecil itu memungut sebuah batu bulat cantik di tepi pantai.",
        targetHanzi = "孩子 在 海边 捡 了 块 石头",
        targetPinyin = "Háizi zài hǎibiān jiǎn le kuài shítou",
        wordChips = listOf("孩子:Háizi", "在:zài", "海边:hǎibiān", "捡:jiǎn", "了:le", "块:kuài", "石头:shítou"),
        correctAnswer = "孩子,在,海边,捡,了,块,石头",
        audioToSpeak = "孩子在海边捡了块石头。"
    )
)

val bab126Stage4Part2Exercises = listOf(
    Exercise(
        id = "u126_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手指",
        targetPinyin = "shǒuzhǐ",
        targetTranslation = "jari tangan",
        correctAnswer = "jari tangan",
        audioToSpeak = "手指",
        pictureOptions = listOf(
            PictureOption("u126_s4_p2_q1_o_1", "jari tangan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u126_s4_p2_q1_o_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u126_s4_p2_q1_o_3", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u126_s4_p2_q1_o_4", "mulut", "", R.drawable.art_body_mouth, false)
        )
    ),

    Exercise(
        id = "u126_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tou",
        targetTranslation = "akhiran benda",
        correctAnswer = "akhiran benda",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u126_s4_p2_q2_o_1", "akhiran benda", "", R.drawable.art_fam_table, true),
            PictureOption("u126_s4_p2_q2_o_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u126_s4_p2_q2_o_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u126_s4_p2_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u126_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s4_p2_q3_1", "手指", "shǒuzhǐ", "jari tangan"),
            MatchPairItem("u126_s4_p2_q3_2", "头", "tou", "akhiran benda (木头/石头)"),
            MatchPairItem("u126_s4_p2_q3_3", "灵活", "línghuó", "lincah / lentur"),
            MatchPairItem("u126_s4_p2_q3_4", "木头", "mùtou", "kayu")
        )
    ),

    Exercise(
        id = "u126_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jari tangan",
        sentenceWithBlank = "手指 (________)",
        targetHanzi = "手指",
        targetPinyin = "shǒuzhǐ",
        correctAnswer = "shouzhi",
        keyboardKeys = listOf("s", "h", "o", "u", "z", "i", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "手指"
    ),

    Exercise(
        id = "u126_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran benda",
        sentenceWithBlank = "头 (________)",
        targetHanzi = "头",
        targetPinyin = "tou",
        correctAnswer = "tou",
        keyboardKeys = listOf("t", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "头"
    ),

    Exercise(
        id = "u126_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弹 钢琴 需要 十 根 手指 保持 高度 灵活 与 协调",
        targetPinyin = "Tán gāngqín xūyào shí gēn shǒuzhǐ bǎochí gāodù línghuó yǔ xiétiáo",
        targetTranslation = "Bermain piano membutuhkan sepuluh jari tangan yang sangat lentur dan terkoordinasi.",
        options = listOf(
            "Bermain piano membutuhkan sepuluh jari tangan yang sangat lentur dan terkoordinasi.",
            "Menulis kaligrafi membutuhkan ketenangan batin dan pengaturan napas yang stabil.",
            "Berlari maraton membutuhkan daya tahan fisik dan jadwal latihan bertahap.",
            "Memasak sup herbal membutuhkan kesabaran agar sari rempah meresap sempurna."
        ),
        correctAnswer = "Bermain piano membutuhkan sepuluh jari tangan yang sangat lentur dan terkoordinasi.",
        audioToSpeak = "弹钢琴需要十根手指保持高度灵活与协调。"
    ),

    Exercise(
        id = "u126_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 张 实木 餐桌 是 用 坚固 耐用 的 木 头 做 的",
        targetPinyin = "Zhè zhāng shímù cānzhuō shì yòng jiāngù nàiyòng de mù tou zuò de",
        targetTranslation = "Meja makan kayu solid ini dibuat dari bahan kayu yang kokoh dan tahan lama.",
        options = listOf(
            "Meja makan kayu solid ini dibuat dari bahan kayu yang kokoh dan tahan lama.",
            "Jaket musim dingin ini dibuat dari serat kain hangat yang tahan angin.",
            "Botol minum olahraga ini dibuat dari bahan aman yang bebas bau.",
            "Seprai kamar tidur ini dibuat dari katun alami yang lembut di kulit."
        ),
        correctAnswer = "Meja makan kayu solid ini dibuat dari bahan kayu yang kokoh dan tahan lama.",
        audioToSpeak = "这张实木餐桌是用坚固耐用的木头做的。"
    ),

    Exercise(
        id = "u126_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "切菜 时 注意 保护 好 手指 千万 不要 切伤",
        targetPinyin = "Qiēcài shí zhùyì bǎohù hǎo shǒuzhǐ qiānwàn búyào qiēshāng",
        targetTranslation = "Saat memotong sayur perhatikan keamanan jari tangan, jangan sampai teriris.",
        sentenceWithBlank = "Saat memotong sayur perhatikan keamanan ________, jangan sampai teriris.",
        options = listOf("jari tangan", "lambung", "pinggang", "otak"),
        correctAnswer = "jari tangan",
        audioToSpeak = "切菜时注意保护好手指千万不要切伤。"
    ),

    Exercise(
        id = "u126_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kata benda seperti kayu dan batu memakai akhiran nada ringan.",
        targetHanzi = "木 头 和 石 头 都 读 轻声",
        targetPinyin = "Mù tou hé shí tou dōu dú qīngshēng",
        wordChips = listOf("木:Mù", "头:tou", "和:hé", "石:shí", "头:tou", "都:dōu", "读:dú", "轻声:qīngshēng"),
        correctAnswer = "木,头,和,石,头,都,读,轻声",
        illustrationRes = 0,
        audioToSpeak = "木头和石头都读轻声。"
    ),

    Exercise(
        id = "u126_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menggerakkan jari tangan secara rutin membantu melancarkan peredaran darah.",
        targetHanzi = "经常 活动 手指 有益 身体 健康",
        targetPinyin = "Jīngcháng huódòng shǒuzhǐ yǒuyì shēntǐ jiànkāng",
        wordChips = listOf("经常:Jīngcháng", "活动:huódòng", "手指:shǒuzhǐ", "有益:yǒuyì", "身体:shēntǐ", "健康:jiànkāng"),
        correctAnswer = "经常,活动,手指,有益,身体,健康",
        audioToSpeak = "经常活动手指有益身体健康。"
    )
)
