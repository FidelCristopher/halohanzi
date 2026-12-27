package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 143 (New HSK 5) — Stage 5: 位于, 位置, 沿, 中心
val bab143Stage5Part1Exercises = listOf(
    Exercise(
        id = "u143_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "位于",
        targetPinyin = "wèiyú",
        targetTranslation = "terletak di",
        correctAnswer = "terletak di",
        audioToSpeak = "位于",
        pictureOptions = listOf(
            PictureOption("u143_s5_p1_q1_o_1", "terletak di", "", R.drawable.art_tour_travel, true),
            PictureOption("u143_s5_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u143_s5_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u143_s5_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u143_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "位置",
        targetPinyin = "wèizhì",
        targetTranslation = "posisi / lokasi",
        correctAnswer = "posisi / lokasi",
        audioToSpeak = "位置",
        pictureOptions = listOf(
            PictureOption("u143_s5_p1_q2_o_1", "posisi / lokasi", "", R.drawable.art_pos_in, true),
            PictureOption("u143_s5_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u143_s5_p1_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u143_s5_p1_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u143_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s5_p1_q3_1", "位于", "wèiyú", "terletak di"),
            MatchPairItem("u143_s5_p1_q3_2", "位置", "wèizhì", "posisi / lokasi"),
            MatchPairItem("u143_s5_p1_q3_3", "地图", "dìtú", "peta"),
            MatchPairItem("u143_s5_p1_q3_4", "共享", "gòngxiǎng", "berbagi")
        )
    ),

    Exercise(
        id = "u143_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terletak di",
        sentenceWithBlank = "位于 (________)",
        targetHanzi = "位于",
        targetPinyin = "wèiyú",
        correctAnswer = "weiyu",
        keyboardKeys = listOf("w", "e", "i", "y", "u", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "位于"
    ),

    Exercise(
        id = "u143_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "posisi / lokasi",
        sentenceWithBlank = "位置 (________)",
        targetHanzi = "位置",
        targetPinyin = "wèizhì",
        correctAnswer = "weizhi",
        keyboardKeys = listOf("w", "e", "i", "z", "h", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "位置"
    ),

    Exercise(
        id = "u143_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 著名 的 国家 森林 公园 位于 城市 的 西北部",
        targetPinyin = "Zhè zuò zhùmíng de guójiā sēnlín gōngyuán wèiyú chéngshì de xīběibù",
        targetTranslation = "Taman hutan nasional yang terkenal ini terletak di bagian barat laut kota.",
        options = listOf(
            "Taman hutan nasional yang terkenal ini terletak di bagian barat laut kota.",
            "Perpustakaan umum yang baru ini menyediakan ribuan buku cerita untuk anak-anak.",
            "Restoran keluarga yang hangat ini selalu ramai pengunjung pada malam akhir pekan.",
            "Kereta cepat yang modern ini melaju sangat tenang tanpa guncangan berarti."
        ),
        correctAnswer = "Taman hutan nasional yang terkenal ini terletak di bagian barat laut kota.",
        audioToSpeak = "这座著名的国家森林公园位于城市的西北部。"
    ),

    Exercise(
        id = "u143_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 你 现在 的 位置 发 给 我 我 马上 开车 去 接 你",
        targetPinyin = "Qǐng bǎ nǐ xiànzài de wèizhì fā gěi wǒ wǒ mǎshàng kāichē qù jiē nǐ",
        targetTranslation = "Tolong kirimkan lokasimu sekarang kepadaku, aku segera menyetir menjemputmu.",
        options = listOf(
            "Tolong kirimkan lokasimu sekarang kepadaku, aku segera menyetir menjemputmu.",
            "Tolong tutup jendela kamar sebelum keluar rumah agar hujan tidak masuk.",
            "Tolong ambilkan dua gelas air hangat untuk tamu yang baru datang di ruang tamu.",
            "Tolong periksa kembali jadwal rapat besok pagi agar tidak ada yang terlewat."
        ),
        correctAnswer = "Tolong kirimkan lokasimu sekarang kepadaku, aku segera menyetir menjemputmu.",
        audioToSpeak = "请把你现在的位置发给我我马上开车去接你。"
    ),

    Exercise(
        id = "u143_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 选 了 一 个 靠 窗 的 位置 方便 欣赏 沿途 的 山景",
        targetPinyin = "Wǒ xuǎn le yí gè kào chuāng de wèizhì fāngbiàn xīnshǎng yántú de shānjǐng",
        targetTranslation = "Saya memilih sebuah posisi di dekat jendela agar mudah menikmati pemandangan gunung sepanjang jalan.",
        sentenceWithBlank = "Saya memilih sebuah ________ di dekat jendela agar mudah menikmati pemandangan gunung sepanjang jalan.",
        options = listOf("posisi", "pusat", "selisih", "geografi"),
        correctAnswer = "posisi",
        audioToSpeak = "我选了一个靠窗的位置方便欣赏沿途的山景。"
    ),

    Exercise(
        id = "u143_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Museum geografi kota terletak tepat di sebelah taman pusat.",
        targetHanzi = "地理 博物馆 位于 中央 公园 旁边",
        targetPinyin = "Dìlǐ bówùguǎn wèiyú zhōngyāng gōngyuán pángbiān",
        wordChips = listOf("地理:Dìlǐ", "博物馆:bówùguǎn", "位于:wèiyú", "中央:zhōngyāng", "公园:gōngyuán", "旁边:pángbiān"),
        correctAnswer = "地理,博物馆,位于,中央,公园,旁边",
        illustrationRes = 0,
        audioToSpeak = "地理博物馆位于中央公园旁边。"
    ),

    Exercise(
        id = "u143_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tandai lokasi tempat berkumpul kita di atas peta.",
        targetHanzi = "请 在 地图 上 标出 集合 位置",
        targetPinyin = "Qǐng zài dìtú shàng biāochū jíhé wèizhì",
        wordChips = listOf("请:Qǐng", "在:zài", "地图:dìtú", "上:shàng", "标出:biāochū", "集合:jíhé", "位置:wèizhì"),
        correctAnswer = "请,在,地图,上,标出,集合,位置",
        audioToSpeak = "请在地图上标出集合位置。"
    )
)

val bab143Stage5Part2Exercises = listOf(
    Exercise(
        id = "u143_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沿",
        targetPinyin = "yán",
        targetTranslation = "menyusuri / sepanjang",
        correctAnswer = "menyusuri / sepanjang",
        audioToSpeak = "沿",
        pictureOptions = listOf(
            PictureOption("u143_s5_p2_q1_o_1", "menyusuri / sepanjang", "", R.drawable.art_pos_front, true),
            PictureOption("u143_s5_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s5_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u143_s5_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u143_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中心",
        targetPinyin = "zhōngxīn",
        targetTranslation = "pusat / tengah",
        correctAnswer = "pusat / tengah",
        audioToSpeak = "中心",
        pictureOptions = listOf(
            PictureOption("u143_s5_p2_q2_o_1", "pusat / tengah", "", R.drawable.art_shop_mall, true),
            PictureOption("u143_s5_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s5_p2_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s5_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u143_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s5_p2_q3_1", "沿", "yán", "menyusuri / sepanjang"),
            MatchPairItem("u143_s5_p2_q3_2", "中心", "zhōngxīn", "pusat / tengah"),
            MatchPairItem("u143_s5_p2_q3_3", "河岸", "héàn", "tepi sungai"),
            MatchPairItem("u143_s5_p2_q3_4", "市区", "shìqū", "area perkotaan")
        )
    ),

    Exercise(
        id = "u143_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyusuri / sepanjang",
        sentenceWithBlank = "沿 (________)",
        targetHanzi = "沿",
        targetPinyin = "yán",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "沿"
    ),

    Exercise(
        id = "u143_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pusat / tengah",
        sentenceWithBlank = "中心 (________)",
        targetHanzi = "中心",
        targetPinyin = "zhōngxīn",
        correctAnswer = "zhongxin",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "x", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "中心"
    ),

    Exercise(
        id = "u143_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 时分 我们 喜欢 沿 着 河岸 绿道 慢慢 散步 聊天",
        targetPinyin = "Bàngwǎn shífēn wǒmen xǐhuan yán zhe héàn lǜdào mànmàn sànbù liáotiān",
        targetTranslation = "Menjelang senja, kami suka berjalan santai dan mengobrol menyusuri jalur hijau tepi sungai.",
        options = listOf(
            "Menjelang senja, kami suka berjalan santai dan mengobrol menyusuri jalur hijau tepi sungai.",
            "Pagi hari buta, para nelayan sudah bersiap menurunkan jaring di perairan tenang.",
            "Siang hari terik, warga lebih nyaman beristirahat di dalam ruangan berpendingin udara.",
            "Malam akhir pekan, keluarga kami sering menonton film bersama di ruang tamu."
        ),
        correctAnswer = "Menjelang senja, kami suka berjalan santai dan mengobrol menyusuri jalur hijau tepi sungai.",
        audioToSpeak = "傍晚时分我们喜欢沿着河岸绿道慢慢散步聊天。"
    ),

    Exercise(
        id = "u143_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 体育 中心 设施 齐全 离 地铁站 只有 五 分钟 路程",
        targetPinyin = "Zhè jiā tǐyù zhōngxīn shèshī qíquán lí dìtiězhàn zhǐyǒu wǔ fēnzhōng lùchéng",
        targetTranslation = "Pusat olahraga ini fasilitasnya lengkap dan jaraknya hanya lima menit dari stasiun MRT.",
        options = listOf(
            "Pusat olahraga ini fasilitasnya lengkap dan jaraknya hanya lima menit dari stasiun MRT.",
            "Pasar buah ini menjual aneka jeruk manis dan mangga segar langsung dari petani.",
            "Kedai teh ini memiliki suasana tenang dengan pemandangan taman bambu di belakangnya.",
            "Buku panduan ini menjelaskan rute wisata pegunungan dengan bahasa yang sangat jelas."
        ),
        correctAnswer = "Pusat olahraga ini fasilitasnya lengkap dan jaraknya hanya lima menit dari stasiun MRT.",
        audioToSpeak = "这家体育中心设施齐全离地铁站只有五分钟路程。"
    ),

    Exercise(
        id = "u143_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "市 中心 的 历史 文化 街区 经过 修缮 后 焕然一新",
        targetPinyin = "Shì zhōngxīn de lìshǐ wénhuà jiēqū jīngguò xiūshàn hòu huànrányìxīn",
        targetTranslation = "Kawasan sejarah dan budaya di pusat kota tampak baru dan segar setelah dipugar.",
        sentenceWithBlank = "Kawasan sejarah dan budaya di ________ kota tampak baru dan segar setelah dipugar.",
        options = listOf("pusat", "permukaan", "selisih", "ruang"),
        correctAnswer = "pusat",
        audioToSpeak = "市中心的历史文化街区经过修缮后焕然一新。"
    ),

    Exercise(
        id = "u143_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan terus menyusuri jalan utama ini sampai persimpangan kedua.",
        targetHanzi = "沿 这 条 大路 一直 往前 走",
        targetPinyin = "Yán zhè tiáo dàlù yìzhí wǎngqián zǒu",
        wordChips = listOf("沿:Yán", "这:zhè", "条:tiáo", "大路:dàlù", "一直:yìzhí", "往前:wǎngqián", "走:zǒu"),
        correctAnswer = "沿,这,条,大路,一直,往前,走",
        illustrationRes = 0,
        audioToSpeak = "沿这条大路一直往前走。"
    ),

    Exercise(
        id = "u143_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pusat kota ini sangat ramai tetapi tetap tertib dan bersih.",
        targetHanzi = "这座 城市 的 市 中心 既 热闹 又 整洁",
        targetPinyin = "Zhèzuò chéngshì de shì zhōngxīn jì rènao yòu zhěngjié",
        wordChips = listOf("这座:Zhèzuò", "城市:chéngshì", "的:de", "市:shì", "中心:zhōngxīn", "既:jì", "热闹:rènao", "又:yòu", "整洁:zhěngjié"),
        correctAnswer = "这座,城市,的,市,中心,既,热闹,又,整洁",
        audioToSpeak = "这座城市的市中心既热闹又整洁。"
    )
)
