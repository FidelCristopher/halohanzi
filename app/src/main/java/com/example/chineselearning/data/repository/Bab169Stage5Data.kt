package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage5Part1Exercises = listOf(
    Exercise(
        id = "u169_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市民",
        targetPinyin = "shìmín",
        targetTranslation = "warga kota",
        correctAnswer = "warga kota",
        audioToSpeak = "市民",
        pictureOptions = listOf(
            PictureOption("u169_s5_p1_opt1_1", "warga kota", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u169_s5_p1_opt1_2", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u169_s5_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u169_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u169_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修改",
        targetPinyin = "xiūgǎi",
        targetTranslation = "mengubah / merevisi",
        correctAnswer = "mengubah / merevisi",
        audioToSpeak = "修改",
        pictureOptions = listOf(
            PictureOption("u169_s5_p1_opt2_1", "mengubah / merevisi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u169_s5_p1_opt2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u169_s5_p1_opt2_3", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u169_s5_p1_opt2_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u169_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s5_p1_m3_1", "市民", "shìmín", "warga kota"),
            MatchPairItem("u169_s5_p1_m3_2", "修改", "xiūgǎi", "mengubah / merevisi"),
            MatchPairItem("u169_s5_p1_m3_3", "政府", "zhèngfǔ", "pemerintah"),
            MatchPairItem("u169_s5_p1_m3_4", "政治", "zhèngzhì", "politik")
        )
    ),

    Exercise(
        id = "u169_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warga kota",
        sentenceWithBlank = "市民 (________)",
        targetHanzi = "市民",
        targetPinyin = "shìmín",
        correctAnswer = "shimin",
        keyboardKeys = listOf("s", "h", "i", "m", "n", "x", "u", "g", "a", "z", "e", "f"),
        audioToSpeak = "市民"
    ),

    Exercise(
        id = "u169_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengubah / merevisi",
        sentenceWithBlank = "修改 (________)",
        targetHanzi = "修改",
        targetPinyin = "xiūgǎi",
        correctAnswer = "xiugai",
        keyboardKeys = listOf("x", "i", "u", "g", "a", "s", "h", "m", "n", "z", "e", "f"),
        audioToSpeak = "修改"
    ),

    Exercise(
        id = "u169_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每逢 假日 ， 许多 市民 都 会 来 湖边 休闲 散步 。",
        targetPinyin = "Měiféng jiàrì , xǔduō shìmín dōu huì lái húbiān xiūxián sànbù .",
        targetTranslation = "Setiap hari libur, banyak warga kota datang ke tepi danau untuk bersantai dan berjalan-jalan.",
        correctAnswer = "Setiap hari libur, banyak warga kota datang ke tepi danau untuk bersantai dan berjalan-jalan.",
        audioToSpeak = "每逢假日，许多市民都会来湖边休闲散步。",
        options = listOf(
            "Setiap hari libur, banyak warga kota datang ke tepi danau untuk bersantai dan berjalan-jalan.",
            "Rancangan peraturan daerah tersebut telah direvisi sebanyak tiga kali.",
            "Pemerintah menyediakan jalur hijau khusus bagi pesepeda.",
            "Mata kuliah politik dan ekonomi internasional sangat diminati mahasiswa."
        )
    ),

    Exercise(
        id = "u169_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 反复 讨论 ， 我们 对 这 份 方案 做 了 修改 。",
        targetPinyin = "Jīngguò fǎnfù tǎolùn , wǒmen duì zhè fèn fāng'àn zuò le xiūgǎi .",
        targetTranslation = "Setelah diskusi berulang kali, kami melakukan revisi terhadap rencana ini.",
        correctAnswer = "Setelah diskusi berulang kali, kami melakukan revisi terhadap rencana ini.",
        illustrationRes = 0,
        audioToSpeak = "经过反复讨论，我们对这份方案做了修改。",
        options = listOf(
            "Setelah diskusi berulang kali, kami melakukan revisi terhadap rencana ini.",
            "Warga kota aktif menyampaikan usulan melalui saluran pengaduan resmi.",
            "Pemerintah terus memperluas layanan kesehatan di tingkat kecamatan.",
            "Stabilitas politik sangat penting bagi pertumbuhan ekonomi jangka panjang."
        )
    ),

    Exercise(
        id = "u169_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kartu warga kota memudahkan pembayaran bus, perpustakaan, dan taman umum.",
        targetHanzi = "市民 卡 方便 了 公交 、 图书馆 和 公园 的 使用 。",
        targetPinyin = "Shìmín kǎ fāngbiàn le gōngjiāo 、 túshūguǎn hé gōngyuán de shǐyòng .",
        wordChips = listOf("市民:Shìmín", "卡:kǎ", "方便:fāngbiàn", "了:le", "公交:gōngjiāo", "、:、", "图书馆:túshūguǎn", "和:hé", "公园:gōngyuán", "的:de", "使用:shǐyòng", "。:."),
        correctAnswer = "市民,卡,方便,了,公交,、,图书馆,和,公园,的,使用,。",
        illustrationRes = 0,
        audioToSpeak = "市民卡方便了公交、图书馆和公园的使用。"
    ),

    Exercise(
        id = "u169_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong periksa dan revisi kalimat yang kurang tepat dalam naskah pidato ini.",
        targetHanzi = "请 检查 并 修改 演讲稿 中 不 恰当 的 句子 。",
        targetPinyin = "Qǐng jiǎnchá bìng xiūgǎi yǎnjiǎnggǎo zhōng bù qiàdàng de jùzi .",
        wordChips = listOf("请:Qǐng", "检查:jiǎnchá", "并:bìng", "修改:xiūgǎi", "演讲稿:yǎnjiǎnggǎo", "中:zhōng", "不:bù", "恰当:qiàdàng", "的:de", "句子:jùzi", "。:."),
        correctAnswer = "请,检查,并,修改,演讲稿,中,不,恰当,的,句子,。",
        audioToSpeak = "请检查并修改演讲稿中不恰当的句子。"
    ),

    Exercise(
        id = "u169_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua warga kota berhak menyampaikan saran untuk perbaikan tata kelola kota.",
        targetHanzi = "所有 市民 都 可以 为 城市 管理 提出 建议 。",
        targetPinyin = "Suǒyǒu shìmín dōu kěyǐ wèi chéngshì guǎnlǐ tíchū jiànyì .",
        wordChips = listOf("所有:Suǒyǒu", "市民:shìmín", "都:dōu", "可以:kěyǐ", "为:wèi", "城市:chéngshì", "管理:guǎnlǐ", "提出:tíchū", "建议:jiànyì", "。:."),
        correctAnswer = "所有,市民,都,可以,为,城市,管理,提出,建议,。",
        audioToSpeak = "所有市民都可以为城市管理提出建议。"
    )
)

val bab169Stage5Part2Exercises = listOf(
    Exercise(
        id = "u169_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政府",
        targetPinyin = "zhèngfǔ",
        targetTranslation = "pemerintah",
        correctAnswer = "pemerintah",
        audioToSpeak = "政府",
        pictureOptions = listOf(
            PictureOption("u169_s5_p2_opt1_1", "pemerintah", "", R.drawable.art_work_office, true),
            PictureOption("u169_s5_p2_opt1_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u169_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u169_s5_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u169_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政治",
        targetPinyin = "zhèngzhì",
        targetTranslation = "politik",
        correctAnswer = "politik",
        audioToSpeak = "政治",
        pictureOptions = listOf(
            PictureOption("u169_s5_p2_opt2_1", "politik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u169_s5_p2_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u169_s5_p2_opt2_3", "cuaca cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u169_s5_p2_opt2_4", "cuaca dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u169_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s5_p2_m3_1", "政府", "zhèngfǔ", "pemerintah"),
            MatchPairItem("u169_s5_p2_m3_2", "政治", "zhèngzhì", "politik"),
            MatchPairItem("u169_s5_p2_m3_3", "市民", "shìmín", "warga kota"),
            MatchPairItem("u169_s5_p2_m3_4", "修改", "xiūgǎi", "mengubah / merevisi")
        )
    ),

    Exercise(
        id = "u169_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemerintah",
        sentenceWithBlank = "政府 (________)",
        targetHanzi = "政府",
        targetPinyin = "zhèngfǔ",
        correctAnswer = "zhengfu",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "f", "u", "i", "s", "m", "x", "a"),
        audioToSpeak = "政府"
    ),

    Exercise(
        id = "u169_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "politik",
        sentenceWithBlank = "政治 (________)",
        targetHanzi = "政治",
        targetPinyin = "zhèngzhì",
        correctAnswer = "zhengzhi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "i", "f", "u", "s", "m", "x", "a"),
        audioToSpeak = "政治"
    ),

    Exercise(
        id = "u169_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当地 政府 加大 了 对 公共 教育 和 医疗 的 投入 。",
        targetPinyin = "Dāngdì zhèngfǔ jiādà le duì gōnggòng jiàoyù hé yīliáo de tóurù .",
        targetTranslation = "Pemerintah daerah meningkatkan anggaran untuk pendidikan dan kesehatan publik.",
        correctAnswer = "Pemerintah daerah meningkatkan anggaran untuk pendidikan dan kesehatan publik.",
        audioToSpeak = "当地政府加大了对公共教育和医疗的投入。",
        options = listOf(
            "Pemerintah daerah meningkatkan anggaran untuk pendidikan dan kesehatan publik.",
            "Berita hari ini membahas perkembangan politik dan ekonomi dunia.",
            "Warga kota mengapresiasi kebersihan taman yang semakin terjaga.",
            "Kami sudah merevisi jadwal acara sesuai masukan peserta."
        )
    ),

    Exercise(
        id = "u169_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 城市 是 该 国 重要 的 政治 和 文化 中心 。",
        targetPinyin = "Zhè zuò chéngshì shì gāi guó zhòngyào de zhèngzhì hé wénhuà zhōngxīn .",
        targetTranslation = "Kota ini adalah pusat politik dan budaya yang penting di negara tersebut.",
        correctAnswer = "Kota ini adalah pusat politik dan budaya yang penting di negara tersebut.",
        illustrationRes = 0,
        audioToSpeak = "这座城市是该国重要的政治和文化中心。",
        options = listOf(
            "Kota ini adalah pusat politik dan budaya yang penting di negara tersebut.",
            "Pemerintah membuka layanan konsultasi gratis bagi pengusaha kecil.",
            "Seluruh warga kota diimbau menjaga ketertiban selama festival.",
            "Dokumen kebijakan ini tidak boleh diubah tanpa persetujuan resmi."
        )
    ),

    Exercise(
        id = "u169_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemerintah meluncurkan kebijakan baru untuk mendukung perlindungan lingkungan.",
        targetHanzi = "政府 出台 了 新 政策 以 支持 环境 保护 。",
        targetPinyin = "Zhèngfǔ chūtái le xīn zhèngcè yǐ zhīchí huánjìng bǎohù .",
        wordChips = listOf("政府:Zhèngfǔ", "出台:chūtái", "了:le", "新:xīn", "政策:zhèngcè", "以:yǐ", "支持:zhīchí", "环境:huánjìng", "保护:bǎohù", "。:."),
        correctAnswer = "政府,出台,了,新,政策,以,支持,环境,保护,。",
        illustrationRes = 0,
        audioToSpeak = "政府出台了新政策以支持环境保护。"
    ),

    Exercise(
        id = "u169_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mengambil jurusan ilmu politik dan hubungan internasional di universitas.",
        targetHanzi = "他 在 大学 主修 政治 学 和 国际 关系 。",
        targetPinyin = "Tā zài dàxué zhǔxiū zhèngzhì xué hé guójì guānxì .",
        wordChips = listOf("他:Tā", "在:zài", "大学:dàxué", "主修:zhǔxiū", "政治:zhèngzhì", "学:xué", "和:hé", "国际:guójì", "关系:guānxì", "。:."),
        correctAnswer = "他,在,大学,主修,政治,学,和,国际,关系,。",
        audioToSpeak = "他在大学主修政治学和国际关系。"
    ),

    Exercise(
        id = "u169_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah yang transparan dan efisien membangun kepercayaan kuat dari masyarakat.",
        targetHanzi = "透明 高效 的 政府 能 赢得 群众 的 信任 。",
        targetPinyin = "Tòumíng gāoxiào de zhèngfǔ néng yíngdé qúnzhòng de xìnrèn .",
        wordChips = listOf("透明:Tòumíng", "高效:gāoxiào", "的:de", "政府:zhèngfǔ", "能:néng", "赢得:yíngdé", "群众:qúnzhòng", "的:de", "信任:xìnrèn", "。:."),
        correctAnswer = "透明,高效,的,政府,能,赢得,群众,的,信任,。",
        audioToSpeak = "透明高效的政府能赢得群众的信任。"
    )
)
