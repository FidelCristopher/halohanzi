package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 145 (New HSK 5) — Stage 1: 暗, 白, 彩色, 藏
val bab145Stage1Part1Exercises = listOf(
    Exercise(
        id = "u145_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暗",
        targetPinyin = "àn",
        targetTranslation = "gelap / redup",
        correctAnswer = "gelap / redup",
        audioToSpeak = "暗",
        pictureOptions = listOf(
            PictureOption("u145_s1_p1_q1_o_1", "gelap / redup", "", R.drawable.art_weather_cold, true),
            PictureOption("u145_s1_p1_q1_o_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u145_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u145_s1_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u145_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白",
        targetPinyin = "bái",
        targetTranslation = "putih / sia-sia",
        correctAnswer = "putih / sia-sia",
        audioToSpeak = "白",
        pictureOptions = listOf(
            PictureOption("u145_s1_p1_q2_o_1", "putih / sia-sia", "", R.drawable.art_weather_snow, true),
            PictureOption("u145_s1_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u145_s1_p1_q2_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u145_s1_p1_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u145_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s1_p1_q3_1", "暗", "àn", "gelap / redup"),
            MatchPairItem("u145_s1_p1_q3_2", "白", "bái", "putih"),
            MatchPairItem("u145_s1_p1_q3_3", "光线", "guāngxiàn", "cahaya"),
            MatchPairItem("u145_s1_p1_q3_4", "雪白", "xuěbái", "putih salju")
        )
    ),

    Exercise(
        id = "u145_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelap / redup",
        sentenceWithBlank = "暗 (________)",
        targetHanzi = "暗",
        targetPinyin = "àn",
        correctAnswer = "an",
        keyboardKeys = listOf("a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "暗"
    ),

    Exercise(
        id = "u145_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putih / sia-sia",
        sentenceWithBlank = "白 (________)",
        targetHanzi = "白",
        targetPinyin = "bái",
        correctAnswer = "bai",
        keyboardKeys = listOf("b", "a", "i", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "白"
    ),

    Exercise(
        id = "u145_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "屋里 光线 太 暗 了 读书 时 记得 打开 台灯 保护 眼睛",
        targetPinyin = "Wūlǐ guāngxiàn tài àn le dúshū shí jìde dǎkāi táidēng bǎohù yǎnjing",
        targetTranslation = "Cahaya di dalam ruangan terlalu redup, ingat nyalakan lampu meja saat membaca demi menjaga mata.",
        options = listOf(
            "Cahaya di dalam ruangan terlalu redup, ingat nyalakan lampu meja saat membaca demi menjaga mata.",
            "Udara di luar sangat segar, mari kita berjalan santai di taman kota pagi ini.",
            "Air di teko sudah mendidih, silakan seduh teh hijau hangat untuk para tamu.",
            "Kereta di peron dua akan segera berangkat, harap penumpang segera naik ke gerbong."
        ),
        correctAnswer = "Cahaya di dalam ruangan terlalu redup, ingat nyalakan lampu meja saat membaca demi menjaga mata.",
        audioToSpeak = "屋里光线太暗了读书时记得打开台灯保护眼睛。"
    ),

    Exercise(
        id = "u145_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下 了 一 夜 大雪 早上 推开 窗户 满眼 都 是 洁 白 的 世界",
        targetPinyin = "Xià le yí yè dàxuě zǎoshang tuīkāi chuānghu mǎnyǎn dōu shì jié bái de shìjiè",
        targetTranslation = "Salju lebat turun semalaman, pagi ini saat membuka jendela seluruh pemandangan putih bersih.",
        options = listOf(
            "Salju lebat turun semalaman, pagi ini saat membuka jendela seluruh pemandangan putih bersih.",
            "Hujan gerimis turun sore tadi, jalanan di sekitar stasiun kini sudah mulai kering.",
            "Konser musik klasik digelar semalam, seluruh penonton bertepuk tangan sangat meriah.",
            "Rapat tahunan perusahaan berlangsung lancar, semua rencana kerja telah disepakati bersama."
        ),
        correctAnswer = "Salju lebat turun semalaman, pagi ini saat membuka jendela seluruh pemandangan putih bersih.",
        audioToSpeak = "下了一夜大雪早上推开窗户满眼都是洁白的世界。"
    ),

    Exercise(
        id = "u145_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天色 渐渐 暗 了 下来 街边 的 路灯 陆续 亮 了 起来",
        targetPinyin = "Tiānsè jiànjiàn àn le xiàlái jiēbiān de lùdēng lùxù liàng le qǐlái",
        targetTranslation = "Langit perlahan menjadi gelap, lampu-lampu di pinggir jalan mulai menyala satu per satu.",
        sentenceWithBlank = "Langit perlahan menjadi ________, lampu-lampu di pinggir jalan mulai menyala satu per satu.",
        options = listOf("gelap", "ungu", "berwarna-warni", "berisik"),
        correctAnswer = "gelap",
        audioToSpeak = "天色渐渐暗了下来街边的路灯陆续亮了起来。"
    ),

    Exercise(
        id = "u145_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Awan putih melayang tenang di atas puncak gunung hijau.",
        targetHanzi = "洁 白 的 云朵 飘 在 青山 上空",
        targetPinyin = "Jié bái de yúnduǒ piāo zài qīngshān shàngkōng",
        wordChips = listOf("洁:Jié", "白:bái", "的:de", "云朵:yúnduǒ", "飘:piāo", "在:zài", "青山:qīngshān", "上空:shàngkōng"),
        correctAnswer = "洁,白,的,云朵,飘,在,青山,上空",
        illustrationRes = 0,
        audioToSpeak = "洁白的云朵飘在青山上空。"
    ),

    Exercise(
        id = "u145_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam terowongan agak gelap, nyalakan lampu depan mobil.",
        targetHanzi = "隧道 里 比较 暗 请 打开 车灯",
        targetPinyin = "Suìdào lǐ bǐjiào àn qǐng dǎkāi chēdēng",
        wordChips = listOf("隧道:Suìdào", "里:lǐ", "比较:bǐjiào", "暗:àn", "请:qǐng", "打开:dǎkāi", "车灯:chēdēng"),
        correctAnswer = "隧道,里,比较,暗,请,打开,车灯",
        audioToSpeak = "隧道里比较暗请打开车灯。"
    )
)

val bab145Stage1Part2Exercises = listOf(
    Exercise(
        id = "u145_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彩色",
        targetPinyin = "cǎisè",
        targetTranslation = "berwarna-warni",
        correctAnswer = "berwarna-warni",
        audioToSpeak = "彩色",
        pictureOptions = listOf(
            PictureOption("u145_s1_p2_q1_o_1", "berwarna-warni", "", R.drawable.art_hobby_painting, true),
            PictureOption("u145_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u145_s1_p2_q1_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u145_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "藏",
        targetPinyin = "cáng",
        targetTranslation = "bersembunyi / menyimpan",
        correctAnswer = "bersembunyi / menyimpan",
        audioToSpeak = "藏",
        pictureOptions = listOf(
            PictureOption("u145_s1_p2_q2_o_1", "bersembunyi / menyimpan", "", R.drawable.art_pos_in, true),
            PictureOption("u145_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s1_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s1_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u145_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s1_p2_q3_1", "彩色", "cǎisè", "berwarna-warni"),
            MatchPairItem("u145_s1_p2_q3_2", "藏", "cáng", "bersembunyi / menyimpan"),
            MatchPairItem("u145_s1_p2_q3_3", "彩虹", "cǎihóng", "pelangi"),
            MatchPairItem("u145_s1_p2_q3_4", "画笔", "huàbǐ", "kuas / pensil warna")
        )
    ),

    Exercise(
        id = "u145_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwarna-warni",
        sentenceWithBlank = "彩色 (________)",
        targetHanzi = "彩色",
        targetPinyin = "cǎisè",
        correctAnswer = "caise",
        keyboardKeys = listOf("c", "a", "i", "s", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "彩色"
    ),

    Exercise(
        id = "u145_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersembunyi / menyimpan",
        sentenceWithBlank = "藏 (________)",
        targetHanzi = "藏",
        targetPinyin = "cáng",
        correctAnswer = "cang",
        keyboardKeys = listOf("c", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "藏"
    ),

    Exercise(
        id = "u145_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 画家 用 彩色 画笔 在 画纸 上 描绘 出 美丽 的 春天",
        targetPinyin = "Xiǎo huàjiā yòng cǎisè huàbǐ zài huàzhǐ shàng miáohuì chū měilì de chūntiān",
        targetTranslation = "Pelukis cilik itu menggunakan pensil warna-warni melukis musim semi yang indah di atas kertas.",
        options = listOf(
            "Pelukis cilik itu menggunakan pensil warna-warni melukis musim semi yang indah di atas kertas.",
            "Koki muda itu menggunakan wajan besi untuk menumis sayuran hijau segar di dapur.",
            "Pemandu wisata itu menggunakan pengeras suara kecil agar seluruh rombongan mendengar jelas.",
            "Petugas taman itu menggunakan gunting khusus untuk merapikan pagar tanaman di gerbang."
        ),
        correctAnswer = "Pelukis cilik itu menggunakan pensil warna-warni melukis musim semi yang indah di atas kertas.",
        audioToSpeak = "小画家用彩色画笔在画纸上描绘出美丽的春天。"
    ),

    Exercise(
        id = "u145_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "茂密 的 森林 深处 藏 着 一 处 鲜为人知 的 清澈 瀑布",
        targetPinyin = "Màomì de sēnlín shēnchù cáng zhe yí chù xiǎnwéirénzhī de qīngchè pùbù",
        targetTranslation = "Di kedalaman hutan lebat tersembunyi sebuah air terjun jernih yang jarang diketahui orang.",
        options = listOf(
            "Di kedalaman hutan lebat tersembunyi sebuah air terjun jernih yang jarang diketahui orang.",
            "Di pusat perbelanjaan kota dibuka sebuah toko buku baru dengan ruang baca nyaman.",
            "Di lapangan olahraga sekolah diadakan pertandingan persahabatan sepak bola antar kelas.",
            "Di tepi danau tenang itu dibangun jalur kayu baru untuk pejalan kaki dan pelari."
        ),
        correctAnswer = "Di kedalaman hutan lebat tersembunyi sebuah air terjun jernih yang jarang diketahui orang.",
        audioToSpeak = "茂密的森林深处藏着一处鲜为人知的清澈瀑布。"
    ),

    Exercise(
        id = "u145_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 本 自然科学 图鉴 印 着 许多 高清 的 彩色 植物 照片",
        targetPinyin = "Zhè běn zìránkēxué tújiàn yìn zhe xǔduō gāoqīng de cǎisè zhíwù zhàopiàn",
        targetTranslation = "Buku panduan ilmu alam ini memuat banyak foto tumbuhan berwarna beresolusi tinggi.",
        sentenceWithBlank = "Buku panduan ilmu alam ini memuat banyak foto tumbuhan ________ beresolusi tinggi.",
        options = listOf("berwarna", "redup", "abu-abu", "berisik"),
        correctAnswer = "berwarna",
        audioToSpeak = "这本自然科学图鉴印着许多高清的彩色植物照片。"
    ),

    Exercise(
        id = "u145_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak bermain petak umpet, adik bersembunyi di balik pohon.",
        targetHanzi = "弟弟 调皮 地 藏 在 了 大树 后面",
        targetPinyin = "Dìdi tiáopí de cáng zài le dàshù hòumiàn",
        wordChips = listOf("弟弟:Dìdi", "调皮:tiáopí", "地:de", "藏:cáng", "在:zài", "了:le", "大树:dàshù", "后面:hòumiàn"),
        correctAnswer = "弟弟,调皮,地,藏,在,了,大树,后面",
        illustrationRes = 0,
        audioToSpeak = "弟弟调皮地藏在了大树后面。"
    ),

    Exercise(
        id = "u145_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Foto berwarna ini merekam indahnya pemandangan musim gugur.",
        targetHanzi = "这 张 彩色 照片 拍 得 真 美",
        targetPinyin = "Zhè zhāng cǎisè zhàopiàn pāi de zhēn měi",
        wordChips = listOf("这:Zhè", "张:zhāng", "彩色:cǎisè", "照片:zhàopiàn", "拍:pāi", "得:de", "真:zhēn", "美:měi"),
        correctAnswer = "这,张,彩色,照片,拍,得,真,美",
        audioToSpeak = "这张彩色照片拍得真美。"
    )
)
