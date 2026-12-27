package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 133 (New HSK 5) — Stage 4: 伤害, 事故, 首次, 危害
val bab133Stage4Part1Exercises = listOf(
    Exercise(
        id = "u133_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤害",
        targetPinyin = "shānghài",
        targetTranslation = "melukai / menyakiti",
        correctAnswer = "melukai / menyakiti",
        audioToSpeak = "伤害",
        pictureOptions = listOf(
            PictureOption("u133_s4_p1_q1_o_1", "melukai / menyakiti", "", R.drawable.art_med_headache, true),
            PictureOption("u133_s4_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u133_s4_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u133_s4_p1_q1_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u133_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事故",
        targetPinyin = "shìgù",
        targetTranslation = "insiden / kecelakaan",
        correctAnswer = "insiden / kecelakaan",
        audioToSpeak = "事故",
        pictureOptions = listOf(
            PictureOption("u133_s4_p1_q2_o_1", "insiden / kecelakaan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u133_s4_p1_q2_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s4_p1_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u133_s4_p1_q2_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u133_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s4_p1_q3_1", "伤害", "shānghài", "melukai / menyakiti"),
            MatchPairItem("u133_s4_p1_q3_2", "事故", "shìgù", "insiden / kecelakaan"),
            MatchPairItem("u133_s4_p1_q3_3", "身体", "shēntǐ", "tubuh"),
            MatchPairItem("u133_s4_p1_q3_4", "调查", "diàochá", "menyelidiki")
        )
    ),

    Exercise(
        id = "u133_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melukai / menyakiti",
        sentenceWithBlank = "伤害 (________)",
        targetHanzi = "伤害",
        targetPinyin = "shānghài",
        correctAnswer = "shanghai",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "i", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "伤害"
    ),

    Exercise(
        id = "u133_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "insiden / kecelakaan",
        sentenceWithBlank = "事故 (________)",
        targetHanzi = "事故",
        targetPinyin = "shìgù",
        correctAnswer = "shigu",
        keyboardKeys = listOf("s", "h", "i", "g", "u", "a", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "事故"
    ),

    Exercise(
        id = "u133_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长期 熬夜 不仅 降低 效率 还 会 严重 伤害 身体 健康",
        targetPinyin = "Chángqī áoyè bùjǐn jiàngdī xiàolǜ hái huì yánzhòng shānghài shēntǐ jiànkāng",
        targetTranslation = "Begadang dalam jangka panjang tidak hanya menurunkan efisiensi, tetapi juga merusak kesehatan tubuh.",
        options = listOf(
            "Begadang dalam jangka panjang tidak hanya menurunkan efisiensi, tetapi juga merusak kesehatan tubuh.",
            "Berjalan kaki setiap pagi tidak hanya menyegarkan pikiran, tetapi juga melatih daya tahan.",
            "Membaca buku setiap malam tidak hanya menambah wawasan, tetapi juga menenangkan suasana hati.",
            "Memasak sendiri di rumah tidak hanya lebih hemat biaya, tetapi juga lebih terjamin gizinya."
        ),
        correctAnswer = "Begadang dalam jangka panjang tidak hanya menurunkan efisiensi, tetapi juga merusak kesehatan tubuh.",
        audioToSpeak = "长期熬夜不仅降低效率还会严重伤害身体健康。"
    ),

    Exercise(
        id = "u133_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "交警 正在 现场 仔细 调查 这 起 交通 事故 的 原因",
        targetPinyin = "Jiāojǐng zhèngzài xiànchǎng zǐxì diàochá zhè qǐ jiāotōng shìgù de yuányīn",
        targetTranslation = "Polisi lalu lintas sedang menyelidiki penyebab kecelakaan lalu lintas ini di lokasi.",
        options = listOf(
            "Polisi lalu lintas sedang menyelidiki penyebab kecelakaan lalu lintas ini di lokasi.",
            "Guru seni sedang membimbing para siswa melukis pemandangan alam di halaman sekolah.",
            "Teknisi sedang memperbaiki jaringan internet di ruang kerja lantai tiga.",
            "Relawan sedang membagikan paket makanan hangat kepada warga di posko sementara."
        ),
        correctAnswer = "Polisi lalu lintas sedang menyelidiki penyebab kecelakaan lalu lintas ini di lokasi.",
        audioToSpeak = "交警正在现场仔细调查这起交通事故的原因。"
    ),

    Exercise(
        id = "u133_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "说话 要 注意 分寸 尽量 不要 伤害 别人 的 自尊心",
        targetPinyin = "Shuōhuà yào zhùyì fēncùn jǐnliàng búyào shānghài biérén de zìzūnxīn",
        targetTranslation = "Saat berbicara perlu menjaga batas, usahakan jangan menyakiti harga diri orang lain.",
        sentenceWithBlank = "Saat berbicara perlu menjaga batas, usahakan jangan ________ harga diri orang lain.",
        options = listOf("menyakiti", "menyelamatkan", "mencegah", "memakai"),
        correctAnswer = "menyakiti",
        audioToSpeak = "说话要注意分寸尽量不要伤害别人的自尊心。"
    ),

    Exercise(
        id = "u133_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pabrik itu mengadakan latihan rutin agar bebas dari kecelakaan kerja.",
        targetHanzi = "工厂 定期 演练 避免 发生 安全 事故",
        targetPinyin = "Gōngchǎng dìngqī yǎnliàn bìmiǎn fāshēng ānquán shìgù",
        wordChips = listOf("工厂:Gōngchǎng", "定期:dìngqī", "演练:yǎnliàn", "避免:bìmiǎn", "发生:fāshēng", "安全:ānquán", "事故:shìgù"),
        correctAnswer = "工厂,定期,演练,避免,发生,安全,事故",
        illustrationRes = 0,
        audioToSpeak = "工厂定期演练避免发生安全事故。"
    ),

    Exercise(
        id = "u133_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cahaya layar terlalu terang di malam hari dapat merusak mata.",
        targetHanzi = "关灯 玩 手机 很 容易 伤害 眼睛",
        targetPinyin = "Guāndēng wán shǒujī hěn róngyì shānghài yǎnjing",
        wordChips = listOf("关灯:Guāndēng", "玩:wán", "手机:shǒujī", "很:hěn", "容易:róngyì", "伤害:shānghài", "眼睛:yǎnjing"),
        correctAnswer = "关灯,玩,手机,很,容易,伤害,眼睛",
        audioToSpeak = "关灯玩手机很容易伤害眼睛。"
    )
)

val bab133Stage4Part2Exercises = listOf(
    Exercise(
        id = "u133_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首次",
        targetPinyin = "shǒucì",
        targetTranslation = "pertama kalinya",
        correctAnswer = "pertama kalinya",
        audioToSpeak = "首次",
        pictureOptions = listOf(
            PictureOption("u133_s4_p2_q1_o_1", "pertama kalinya", "", R.drawable.art_cal_today, true),
            PictureOption("u133_s4_p2_q1_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u133_s4_p2_q1_o_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u133_s4_p2_q1_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u133_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危害",
        targetPinyin = "wēihài",
        targetTranslation = "membahayakan / bahaya",
        correctAnswer = "membahayakan / bahaya",
        audioToSpeak = "危害",
        pictureOptions = listOf(
            PictureOption("u133_s4_p2_q2_o_1", "membahayakan / bahaya", "", R.drawable.art_mod_wrong, true),
            PictureOption("u133_s4_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s4_p2_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u133_s4_p2_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u133_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s4_p2_q3_1", "首次", "shǒucì", "pertama kalinya"),
            MatchPairItem("u133_s4_p2_q3_2", "危害", "wēihài", "membahayakan"),
            MatchPairItem("u133_s4_p2_q3_3", "健康", "jiànkāng", "kesehatan"),
            MatchPairItem("u133_s4_p2_q3_4", "尝试", "chángshì", "mencoba")
        )
    ),

    Exercise(
        id = "u133_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertama kalinya",
        sentenceWithBlank = "首次 (________)",
        targetHanzi = "首次",
        targetPinyin = "shǒucì",
        correctAnswer = "shouci",
        keyboardKeys = listOf("s", "h", "o", "u", "c", "i", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "首次"
    ),

    Exercise(
        id = "u133_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membahayakan / bahaya",
        sentenceWithBlank = "危害 (________)",
        targetHanzi = "危害",
        targetPinyin = "wēihài",
        correctAnswer = "weihai",
        keyboardKeys = listOf("w", "e", "i", "h", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "危害"
    ),

    Exercise(
        id = "u133_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 我们 社区 首次 举办 急救 知识 免费 培训班",
        targetPinyin = "Zhè shì wǒmen shèqū shǒucì jǔbàn jíjiù zhīshi miǎnfèi péixùnbān",
        targetTranslation = "Ini adalah pertama kalinya komunitas kami mengadakan kelas pelatihan pertolongan pertama gratis.",
        options = listOf(
            "Ini adalah pertama kalinya komunitas kami mengadakan kelas pelatihan pertolongan pertama gratis.",
            "Ini adalah restoran lokal yang terkenal dengan menu mi tarik buatan tangan.",
            "Ini adalah perpustakaan daerah yang baru saja direnovasi dengan desain modern.",
            "Ini adalah jalur sepeda baru yang membentang di sepanjang tepi sungai kota."
        ),
        correctAnswer = "Ini adalah pertama kalinya komunitas kami mengadakan kelas pelatihan pertolongan pertama gratis.",
        audioToSpeak = "这是我们社区首次举办急救知识免费培训班。"
    ),

    Exercise(
        id = "u133_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吸烟 对 肺部 和 心血管 的 危害 已经 得到 医学 证实",
        targetPinyin = "Xīyān duì fèibù hé xīnxuèguǎn de wēihài yǐjīng dédào yīxué zhèngshí",
        targetTranslation = "Bahaya merokok bagi paru-paru dan pembuluh darah telah terbukti secara medis.",
        options = listOf(
            "Bahaya merokok bagi paru-paru dan pembuluh darah telah terbukti secara medis.",
            "Manfaat membaca buku sebelum tidur telah dirasakan oleh banyak pelajar.",
            "Keindahan pemandangan musim gugur di lembah itu menarik banyak fotografer.",
            "Kemudahan pembayaran digital membuat transaksi belanja harian jauh lebih praktis."
        ),
        correctAnswer = "Bahaya merokok bagi paru-paru dan pembuluh darah telah terbukti secara medis.",
        audioToSpeak = "吸烟对肺部和心血管的危害已经得到医学证实。"
    ),

    Exercise(
        id = "u133_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 都 应该 充分 认识 到 疲劳 驾驶 的 严重 危害",
        targetPinyin = "Dàjiā dōu yīnggāi chōngfèn rènshi dào píláo jiàshǐ de yánzhòng wēihài",
        targetTranslation = "Semua orang harus menyadari sepenuhnya bahaya serius dari mengemudi dalam keadaan lelah.",
        sentenceWithBlank = "Semua orang harus menyadari sepenuhnya ________ serius dari mengemudi dalam keadaan lelah.",
        options = listOf("bahaya", "asuransi", "syal", "pertolongan"),
        correctAnswer = "bahaya",
        audioToSpeak = "大家都应该充分认识到疲劳驾驶的严重危害。"
    ),

    Exercise(
        id = "u133_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini pertama kalinya saya mengikuti kursus pertolongan pertama.",
        targetHanzi = "这 是 我 首次 参加 急救 培训",
        targetPinyin = "Zhè shì wǒ shǒucì cānjiā jíjiù péixùn",
        wordChips = listOf("这:Zhè", "是:shì", "我:wǒ", "首次:shǒucì", "参加:cānjiā", "急救:jíjiù", "培训:péixùn"),
        correctAnswer = "这,是,我,首次,参加,急救,培训",
        illustrationRes = 0,
        audioToSpeak = "这是我首次参加急救培训。"
    ),

    Exercise(
        id = "u133_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Polusi udara sangat membahayakan kesehatan warga sekitar.",
        targetHanzi = "空气 污染 会 严重 危害 居民 健康",
        targetPinyin = "Kōngqì wūrǎn huì yánzhòng wēihài jūmín jiànkāng",
        wordChips = listOf("空气:Kōngqì", "污染:wūrǎn", "会:huì", "严重:yánzhòng", "危害:wēihài", "居民:jūmín", "健康:jiànkāng"),
        correctAnswer = "空气,污染,会,严重,危害,居民,健康",
        audioToSpeak = "空气污染会严重危害居民健康。"
    )
)
