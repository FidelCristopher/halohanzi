package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 124 (New HSK 5) — Stage 2: 告别, 恭喜, 国庆, 巨大
val bab124Stage2Part1Exercises = listOf(
    Exercise(
        id = "u124_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "告别",
        targetPinyin = "gàobié",
        targetTranslation = "berpamitan",
        correctAnswer = "berpamitan",
        audioToSpeak = "告别",
        pictureOptions = listOf(
            PictureOption("u124_s2_p1_q1_o_1", "berpamitan", "", R.drawable.art_tour_airport, true),
            PictureOption("u124_s2_p1_q1_o_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u124_s2_p1_q1_o_3", "belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u124_s2_p1_q1_o_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u124_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恭喜",
        targetPinyin = "gōngxǐ",
        targetTranslation = "mengucapkan selamat",
        correctAnswer = "mengucapkan selamat",
        audioToSpeak = "恭喜",
        pictureOptions = listOf(
            PictureOption("u124_s2_p1_q2_o_1", "mengucapkan selamat", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u124_s2_p1_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u124_s2_p1_q2_o_3", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u124_s2_p1_q2_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u124_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s2_p1_q3_1", "告别", "gàobié", "berpamitan"),
            MatchPairItem("u124_s2_p1_q3_2", "恭喜", "gōngxǐ", "mengucapkan selamat"),
            MatchPairItem("u124_s2_p1_q3_3", "依依不舍", "yīyībùshě", "berat hati berpisah"),
            MatchPairItem("u124_s2_p1_q3_4", "获奖", "huòjiǎng", "meraih penghargaan")
        )
    ),

    Exercise(
        id = "u124_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpamitan",
        sentenceWithBlank = "告别 (________)",
        targetHanzi = "告别",
        targetPinyin = "gàobié",
        correctAnswer = "gaobie",
        keyboardKeys = listOf("g", "a", "o", "b", "i", "e", "u", "d", "h", "j", "l", "m"),
        audioToSpeak = "告别"
    ),

    Exercise(
        id = "u124_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengucapkan selamat",
        sentenceWithBlank = "恭喜 (________)",
        targetHanzi = "恭喜",
        targetPinyin = "gōngxǐ",
        correctAnswer = "gongxi",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "恭喜"
    ),

    Exercise(
        id = "u124_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 机场 分别 时 我们 拥抱 着 向 好友 挥手 告别",
        targetPinyin = "Zài jīchǎng fēnbié shí wǒmen yōngbào zhe xiàng hǎoyǒu huīshǒu gàobié",
        targetTranslation = "Saat berpisah di bandara, kami berpelukan dan melambaikan tangan berpamitan kepada sahabat.",
        options = listOf(
            "Saat berpisah di bandara, kami berpelukan dan melambaikan tangan berpamitan kepada sahabat.",
            "Saat tiba di stasiun, kami langsung menuju pintu keluar mencari taksi.",
            "Saat membuka pesta, tuan rumah menyapa seluruh tamu dengan hangat.",
            "Saat selesai konser, penonton berdiri memberikan tepuk tangan panjang."
        ),
        correctAnswer = "Saat berpisah di bandara, kami berpelukan dan melambaikan tangan berpamitan kepada sahabat.",
        audioToSpeak = "在机场分别时我们拥抱着向好友挥手告别。"
    ),

    Exercise(
        id = "u124_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "恭喜 你 顺利 通过 了 汉语 水平 五级 考试",
        targetPinyin = "Gōngxǐ nǐ shùnlì tōngguò le Hànyǔ shuǐpíng wǔjí kǎoshì",
        targetTranslation = "Selamat atas keberhasilanmu lulus ujian kemampuan bahasa Mandarin tingkat lima!",
        options = listOf(
            "Selamat atas keberhasilanmu lulus ujian kemampuan bahasa Mandarin tingkat lima!",
            "Terima kasih atas bantuanmu menyiapkan ruang pameran sejak pagi tadi!",
            "Sampai jumpa kembali pada liburan musim panas tahun depan di kota ini!",
            "Silakan nikmati hidangan khas daerah yang sudah disiapkan di meja utama!"
        ),
        correctAnswer = "Selamat atas keberhasilanmu lulus ujian kemampuan bahasa Mandarin tingkat lima!",
        audioToSpeak = "恭喜你顺利通过了汉语水平五级考试。"
    ),

    Exercise(
        id = "u124_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听说 她 荣获 演讲 比赛 冠军 大家 纷纷 道 恭喜",
        targetPinyin = "Tīngshuō tā rónghuò yǎnjiǎng bǐsài guànjūn dàjiā fēnfēn dào gōngxǐ",
        targetTranslation = "Mendengar ia meraih juara lomba pidato, semua orang berbondong-bondong mengucapkan selamat.",
        sentenceWithBlank = "Mendengar ia meraih juara lomba pidato, semua orang berbondong-bondong mengucapkan ________.",
        options = listOf("selamat", "detail", "isi ulang", "miring"),
        correctAnswer = "selamat",
        audioToSpeak = "听说她荣获演讲比赛冠军大家纷纷道恭喜。"
    ),

    Exercise(
        id = "u124_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita ucapkan selamat tinggal pada tahun lama dan sambut tahun baru.",
        targetHanzi = "让我们 告别 过去 迎接 未来",
        targetPinyin = "Ràngwǒmen gàobié guòqù yíngjiē wèilái",
        wordChips = listOf("让我们:Ràngwǒmen", "告别:gàobié", "过去:guòqù", "迎接:yíngjiē", "未来:wèilái"),
        correctAnswer = "让我们,告别,过去,迎接,未来",
        illustrationRes = 0,
        audioToSpeak = "让我们告别过去迎接未来。"
    ),

    Exercise(
        id = "u124_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat atas pembukaan cabang baru perusahaan kalian hari ini!",
        targetHanzi = "恭喜 你们 新店 顺利 开业",
        targetPinyin = "Gōngxǐ nǐmen xīndiàn shùnlì kāiyè",
        wordChips = listOf("恭喜:Gōngxǐ", "你们:nǐmen", "新店:xīndiàn", "顺利:shùnlì", "开业:kāiyè"),
        correctAnswer = "恭喜,你们,新店,顺利,开业",
        audioToSpeak = "恭喜你们新店顺利开业。"
    )
)

val bab124Stage2Part2Exercises = listOf(
    Exercise(
        id = "u124_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国庆",
        targetPinyin = "guóqìng",
        targetTranslation = "Hari Nasional",
        correctAnswer = "Hari Nasional",
        audioToSpeak = "国庆",
        pictureOptions = listOf(
            PictureOption("u124_s2_p2_q1_o_1", "Hari Nasional", "", R.drawable.art_eval_trophy, true),
            PictureOption("u124_s2_p2_q1_o_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u124_s2_p2_q1_o_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u124_s2_p2_q1_o_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u124_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巨大",
        targetPinyin = "jùdà",
        targetTranslation = "sangat besar",
        correctAnswer = "sangat besar",
        audioToSpeak = "巨大",
        pictureOptions = listOf(
            PictureOption("u124_s2_p2_q2_o_1", "sangat besar", "", R.drawable.art_gram_future, true),
            PictureOption("u124_s2_p2_q2_o_2", "kamar mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u124_s2_p2_q2_o_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u124_s2_p2_q2_o_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u124_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s2_p2_q3_1", "国庆", "guóqìng", "Hari Nasional"),
            MatchPairItem("u124_s2_p2_q3_2", "巨大", "jùdà", "sangat besar"),
            MatchPairItem("u124_s2_p2_q3_3", "假期", "jiàqī", "masa liburan"),
            MatchPairItem("u124_s2_p2_q3_4", "变化", "biànhuà", "perubahan")
        )
    ),

    Exercise(
        id = "u124_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hari Nasional",
        sentenceWithBlank = "国庆 (________)",
        targetHanzi = "国庆",
        targetPinyin = "guóqìng",
        correctAnswer = "guoqing",
        keyboardKeys = listOf("g", "u", "o", "q", "i", "n", "a", "e", "b", "d", "h", "j"),
        audioToSpeak = "国庆"
    ),

    Exercise(
        id = "u124_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat besar",
        sentenceWithBlank = "巨大 (________)",
        targetHanzi = "巨大",
        targetPinyin = "jùdà",
        correctAnswer = "juda",
        keyboardKeys = listOf("j", "u", "d", "a", "e", "i", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "巨大"
    ),

    Exercise(
        id = "u124_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "国庆 黄金周 期间 许多 家庭 选择 外出 旅游 度假",
        targetPinyin = "Guóqìng huángjīnzhōu qījiān xǔduō jiātíng xuǎnzé wàichū lǚyóu dùjià",
        targetTranslation = "Selama pekan libur Hari Nasional, banyak keluarga memilih bepergian wisata.",
        options = listOf(
            "Selama pekan libur Hari Nasional, banyak keluarga memilih bepergian wisata.",
            "Selama musim ujian akhir, banyak mahasiswa belajar hingga sore di perpustakaan.",
            "Selama musim panen padi, para petani bekerja sama sejak matahari terbit.",
            "Selama pekan olahraga sekolah, para siswa bersemangat mengikuti berbagai lomba."
        ),
        correctAnswer = "Selama pekan libur Hari Nasional, banyak keluarga memilih bepergian wisata.",
        audioToSpeak = "国庆黄金周期间许多家庭选择外出旅游度假。"
    ),

    Exercise(
        id = "u124_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近 十 年 来 这 座 城市 的 交通 发生 了 巨大 变化",
        targetPinyin = "Jìn shí nián lái zhè zuò chéngshì de jiāotōng fāshēng le jùdà biànhuà",
        targetTranslation = "Dalam sepuluh tahun terakhir, transportasi kota ini mengalami perubahan sangat besar.",
        options = listOf(
            "Dalam sepuluh tahun terakhir, transportasi kota ini mengalami perubahan sangat besar.",
            "Dalam beberapa hari terakhir, cuaca di wilayah utara terasa semakin sejuk.",
            "Dalam rapat koordinasi kemarin, panitia menetapkan jadwal upacara pembukaan.",
            "Dalam latihan pagi ini, pelatih memperkenalkan strategi permainan baru."
        ),
        correctAnswer = "Dalam sepuluh tahun terakhir, transportasi kota ini mengalami perubahan sangat besar.",
        audioToSpeak = "近十年来这座城市的交通发生了巨大变化。"
    ),

    Exercise(
        id = "u124_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 项 科技 突破 给 人们 的 生活 带来 了 巨大 便利",
        targetPinyin = "Zhè xiàng kējì tūpò gěi rénmen de shēnghuó dàilái le jùdà biànlì",
        targetTranslation = "Terobosan teknologi ini membawa kemudahan yang sangat besar bagi kehidupan masyarakat.",
        sentenceWithBlank = "Terobosan teknologi ini membawa kemudahan yang ________ bagi kehidupan masyarakat.",
        options = listOf("sangat besar", "sangat dangkal", "sangat miring", "sangat sunyi"),
        correctAnswer = "sangat besar",
        audioToSpeak = "这项科技突破给人们的生活带来了巨大便利。"
    ),

    Exercise(
        id = "u124_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalanan dihiasi lentera merah meriah menyambut Hari Nasional.",
        targetHanzi = "街头 挂满 红灯笼 庆祝 国庆",
        targetPinyin = "Jiētóu guàmǎn hóngdēnglong qìngzhù guóqìng",
        wordChips = listOf("街头:Jiētóu", "挂满:guàmǎn", "红灯笼:hóngdēnglong", "庆祝:qìngzhù", "国庆:guóqìng"),
        correctAnswer = "街头,挂满,红灯笼,庆祝,国庆",
        illustrationRes = 0,
        audioToSpeak = "街头挂满红灯笼庆祝国庆。"
    ),

    Exercise(
        id = "u124_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dukungan keluarga memberi saya semangat yang sangat besar.",
        targetHanzi = "家人 的 鼓励 给 我 巨大 力量",
        targetPinyin = "Jiārén de gǔlì gěi wǒ jùdà lìliàng",
        wordChips = listOf("家人:Jiārén", "的:de", "鼓励:gǔlì", "给:gěi", "我:wǒ", "巨大:jùdà", "力量:lìliàng"),
        correctAnswer = "家人,的,鼓励,给,我,巨大,力量",
        audioToSpeak = "家人的鼓励给我巨大力量。"
    )
)
