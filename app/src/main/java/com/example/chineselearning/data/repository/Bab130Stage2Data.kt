package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 130 (New HSK 5) — Stage 2: 经营, 浓, 跑道, 培养
val bab130Stage2Part1Exercises = listOf(
    Exercise(
        id = "u130_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经营",
        targetPinyin = "jīngyíng",
        targetTranslation = "mengelola usaha",
        correctAnswer = "mengelola usaha",
        audioToSpeak = "经营",
        pictureOptions = listOf(
            PictureOption("u130_s2_p1_q1_o_1", "mengelola usaha", "", R.drawable.art_shop_mall, true),
            PictureOption("u130_s2_p1_q1_o_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u130_s2_p1_q1_o_3", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u130_s2_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u130_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浓",
        targetPinyin = "nóng",
        targetTranslation = "pekat / kental",
        correctAnswer = "pekat / kental",
        audioToSpeak = "浓",
        pictureOptions = listOf(
            PictureOption("u130_s2_p1_q2_o_1", "pekat / kental", "", R.drawable.art_food_tea, true),
            PictureOption("u130_s2_p1_q2_o_2", "air putih", "", R.drawable.art_food_water, false),
            PictureOption("u130_s2_p1_q2_o_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u130_s2_p1_q2_o_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u130_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s2_p1_q3_1", "经营", "jīngyíng", "mengelola usaha"),
            MatchPairItem("u130_s2_p1_q3_2", "浓", "nóng", "pekat / kental"),
            MatchPairItem("u130_s2_p1_q3_3", "健康餐", "jiànkāngcān", "makanan sehat"),
            MatchPairItem("u130_s2_p1_q3_4", "茶香", "cháxiāng", "aroma teh")
        )
    ),

    Exercise(
        id = "u130_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelola usaha",
        sentenceWithBlank = "经营 (________)",
        targetHanzi = "经营",
        targetPinyin = "jīngyíng",
        correctAnswer = "jingying",
        keyboardKeys = listOf("j", "i", "n", "g", "y", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "经营"
    ),

    Exercise(
        id = "u130_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekat / kental",
        sentenceWithBlank = "浓 (________)",
        targetHanzi = "浓",
        targetPinyin = "nóng",
        correctAnswer = "nong",
        keyboardKeys = listOf("n", "o", "g", "a", "e", "i", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "浓"
    ),

    Exercise(
        id = "u130_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 对 年轻 夫妻 用心 经营 着 一 家 有机 轻食 店",
        targetPinyin = "Zhè duì niánqīng fūqī yòngxīn jīngyíng zhe yì jiā yǒujī qīngshí diàn",
        targetTranslation = "Pasangan muda ini dengan sepenuh hati mengelola sebuah kedai makanan sehat organik.",
        options = listOf(
            "Pasangan muda ini dengan sepenuh hati mengelola sebuah kedai makanan sehat organik.",
            "Tim peneliti ini sedang menguji kualitas air sungai di wilayah pegunungan.",
            "Kelompok pelajar ini sedang berlatih paduan suara untuk acara kelulusan.",
            "Keluarga besar ini sedang merencanakan liburan musim panas ke pulau selatan."
        ),
        correctAnswer = "Pasangan muda ini dengan sepenuh hati mengelola sebuah kedai makanan sehat organik.",
        audioToSpeak = "这对年轻夫妻用心经营着一家有机轻食店。"
    ),

    Exercise(
        id = "u130_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 睡觉 前 最好 不要 喝 太 浓 的 咖啡 或 绿茶",
        targetPinyin = "Wǎnshang shuìjiào qián zuìhǎo búyào hē tài nóng de kāfēi huò lǜchá",
        targetTranslation = "Sebelum tidur malam sebaiknya jangan minum kopi atau teh hijau yang terlalu pekat.",
        options = listOf(
            "Sebelum tidur malam sebaiknya jangan minum kopi atau teh hijau yang terlalu pekat.",
            "Sebelum berangkat kerja sebaiknya cek kembali isi tas dan jadwal pertemuan.",
            "Sebelum mulai berlari sebaiknya lakukan peregangan kaki selama sepuluh menit.",
            "Sebelum makan siang sebaiknya cuci tangan bersih menggunakan sabun dan air mengalir."
        ),
        correctAnswer = "Sebelum tidur malam sebaiknya jangan minum kopi atau teh hijau yang terlalu pekat.",
        audioToSpeak = "晚上睡觉前最好不要喝太浓的咖啡或绿茶。"
    ),

    Exercise(
        id = "u130_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "秋天 清晨 山谷 里 的 雾气 很 浓 能见度 比较 低",
        targetPinyin = "Qiūtiān qīngchén shāngǔ lǐ de wùqì hěn nóng néngjiàndù bǐjiào dī",
        targetTranslation = "Pada pagi musim gugur kabut di lembah sangat pekat sehingga jarak pandang cukup rendah.",
        sentenceWithBlank = "Pada pagi musim gugur kabut di lembah sangat ________ sehingga jarak pandang cukup rendah.",
        options = listOf("pekat", "kuat", "tangguh", "segar"),
        correctAnswer = "pekat",
        audioToSpeak = "秋天清晨山谷里的雾气很浓能见度比较低。"
    ),

    Exercise(
        id = "u130_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluarga mereka mengelola kebun teh hijau ini selama tiga puluh tahun.",
        targetHanzi = "他们 用心 经营 着 这 片 茶园",
        targetPinyin = "Tāmen yòngxīn jīngyíng zhe zhè piàn cháyuán",
        wordChips = listOf("他们:Tāmen", "用心:yòngxīn", "经营:jīngyíng", "着:zhe", "这:zhè", "片:piàn", "茶园:cháyuán"),
        correctAnswer = "他们,用心,经营,着,这,片,茶园",
        illustrationRes = 0,
        audioToSpeak = "他们用心经营着这片茶园。"
    ),

    Exercise(
        id = "u130_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aroma kaldu ayam yang direbus perlahan ini terasa sangat pekat dan harum.",
        targetHanzi = "这 锅 鸡汤 的 香味 非常 浓",
        targetPinyin = "Zhè guō jītāng de xiāngwèi fēicháng nóng",
        wordChips = listOf("这:Zhè", "锅:guō", "鸡汤:jītāng", "的:de", "香味:xiāngwèi", "非常:fēicháng", "浓:nóng"),
        correctAnswer = "这,锅,鸡汤,的,香味,非常,浓",
        audioToSpeak = "这锅鸡汤的香味非常浓。"
    )
)

val bab130Stage2Part2Exercises = listOf(
    Exercise(
        id = "u130_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑道",
        targetPinyin = "pǎodào",
        targetTranslation = "lintasan lari",
        correctAnswer = "lintasan lari",
        audioToSpeak = "跑道",
        pictureOptions = listOf(
            PictureOption("u130_s2_p2_q1_o_1", "lintasan lari", "", R.drawable.art_sport_running, true),
            PictureOption("u130_s2_p2_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u130_s2_p2_q1_o_3", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u130_s2_p2_q1_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u130_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "培养",
        targetPinyin = "péiyǎng",
        targetTranslation = "membina / menumbuhkan",
        correctAnswer = "membina / menumbuhkan",
        audioToSpeak = "培养",
        pictureOptions = listOf(
            PictureOption("u130_s2_p2_q2_o_1", "membina / menumbuhkan", "", R.drawable.art_edu_study, true),
            PictureOption("u130_s2_p2_q2_o_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u130_s2_p2_q2_o_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u130_s2_p2_q2_o_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),

    Exercise(
        id = "u130_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s2_p2_q3_1", "跑道", "pǎodào", "lintasan lari"),
            MatchPairItem("u130_s2_p2_q3_2", "培养", "péiyǎng", "membina / menumbuhkan"),
            MatchPairItem("u130_s2_p2_q3_3", "塑胶", "sùjiāo", "sintetis / karet"),
            MatchPairItem("u130_s2_p2_q3_4", "习惯", "xíguàn", "kebiasaan")
        )
    ),

    Exercise(
        id = "u130_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lintasan lari",
        sentenceWithBlank = "跑道 (________)",
        targetHanzi = "跑道",
        targetPinyin = "pǎodào",
        correctAnswer = "paodao",
        keyboardKeys = listOf("p", "a", "o", "d", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "跑道"
    ),

    Exercise(
        id = "u130_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membina / menumbuhkan",
        sentenceWithBlank = "培养 (________)",
        targetHanzi = "培养",
        targetPinyin = "péiyǎng",
        correctAnswer = "peiyang",
        keyboardKeys = listOf("p", "e", "i", "y", "a", "n", "g", "o", "u", "b", "d", "h"),
        audioToSpeak = "培养"
    ),

    Exercise(
        id = "u130_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 时分 校园 的 塑胶 跑道 上 有 许多 同学 在 慢跑",
        targetPinyin = "Bàngwǎn shífēn xiàoyuán de sùjiāo pǎodào shang yǒu xǔduō tóngxué zài mànpǎo",
        targetTranslation = "Menjelang senja di lintasan lari sintetis kampus ada banyak mahasiswa yang joging.",
        options = listOf(
            "Menjelang senja di lintasan lari sintetis kampus ada banyak mahasiswa yang joging.",
            "Menjelang siang di ruang baca perpustakaan ada banyak siswa yang mencari referensi.",
            "Menjelang malam di alun-alun kota ada banyak keluarga yang menikmati angin sore.",
            "Menjelang akhir pekan di pasar buah ada banyak warga yang membeli jeruk segar."
        ),
        correctAnswer = "Menjelang senja di lintasan lari sintetis kampus ada banyak mahasiswa yang joging.",
        audioToSpeak = "傍晚时分校园的塑胶跑道上有许多同学在慢跑。"
    ),

    Exercise(
        id = "u130_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从小 培养 孩子 爱 吃 蔬菜 和 爱 运动 的 好习惯",
        targetPinyin = "Cóngxiǎo péiyǎng háizi ài chī shūcài hé ài yùndòng de hǎoxíguàn",
        targetTranslation = "Sejak kecil tumbuhkan kebiasaan baik pada anak untuk gemar makan sayur dan berolahraga.",
        options = listOf(
            "Sejak kecil tumbuhkan kebiasaan baik pada anak untuk gemar makan sayur dan berolahraga.",
            "Setiap awal bulan susunlah daftar anggaran belanja keluarga dengan cermat.",
            "Setiap selesai bekerja rapikan seluruh berkas dan matikan komputer kantor.",
            "Setiap musim dingin siapkan selimut hangat dan pakaian tebal di lemari kamar."
        ),
        correctAnswer = "Sejak kecil tumbuhkan kebiasaan baik pada anak untuk gemar makan sayur dan berolahraga.",
        audioToSpeak = "从小培养孩子爱吃蔬菜和爱运动的好习惯。"
    ),

    Exercise(
        id = "u130_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 坚持 晨读 能 培养 良好 的 语言 语感",
        targetPinyin = "Měitiān jiānchí chéndú néng péiyǎng liánghǎo de yǔyán yǔgǎn",
        targetTranslation = "Tekun membaca pagi setiap hari dapat menumbuhkan kepekaan bahasa yang baik.",
        sentenceWithBlank = "Tekun membaca pagi setiap hari dapat ________ kepekaan bahasa yang baik.",
        options = listOf("menumbuhkan", "mencerna", "menyerap", "memeras"),
        correctAnswer = "menumbuhkan",
        audioToSpeak = "每天坚持晨读能培养良好的语言语感。"
    ),

    Exercise(
        id = "u130_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesawat melaju mulus di sepanjang landasan pacu sebelum lepas landas.",
        targetHanzi = "飞机 在 跑道 上 准备 起飞",
        targetPinyin = "Fēijī zài pǎodào shang zhǔnbèi qǐfēi",
        wordChips = listOf("飞机:Fēijī", "在:zài", "跑道:pǎodào", "上:shang", "准备:zhǔnbèi", "起飞:qǐfēi"),
        correctAnswer = "飞机,在,跑道,上,准备,起飞",
        illustrationRes = 0,
        audioToSpeak = "飞机在跑道上准备起飞。"
    ),

    Exercise(
        id = "u130_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita tumbuhkan kebiasaan minum air putih setiap pagi.",
        targetHanzi = "我们 要 培养 健康 的 饮食 习惯",
        targetPinyin = "Wǒmen yào péiyǎng jiànkāng de yǐnshí xíguàn",
        wordChips = listOf("我们:Wǒmen", "要:yào", "培养:péiyǎng", "健康:jiànkāng", "的:de", "饮食:yǐnshí", "习惯:xíguàn"),
        correctAnswer = "我们,要,培养,健康,的,饮食,习惯",
        audioToSpeak = "我们要培养健康的饮食习惯。"
    )
)
