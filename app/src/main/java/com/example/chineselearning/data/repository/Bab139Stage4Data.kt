package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 139 (New HSK 5) — Stage 4: 忍, 蛇, 生动, 现象
val bab139Stage4Part1Exercises = listOf(
    Exercise(
        id = "u139_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忍",
        targetPinyin = "rěn",
        targetTranslation = "menahan / bersabar",
        correctAnswer = "menahan / bersabar",
        audioToSpeak = "忍",
        pictureOptions = listOf(
            PictureOption("u139_s4_p1_q1_o_1", "menahan / bersabar", "", R.drawable.art_med_headache, true),
            PictureOption("u139_s4_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u139_s4_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u139_s4_p1_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u139_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛇",
        targetPinyin = "shé",
        targetTranslation = "ular",
        correctAnswer = "ular",
        audioToSpeak = "蛇",
        pictureOptions = listOf(
            PictureOption("u139_s4_p1_q2_o_1", "ular", "", R.drawable.art_nature_flower, true),
            PictureOption("u139_s4_p1_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u139_s4_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u139_s4_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u139_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s4_p1_q3_1", "忍", "rěn", "menahan / bersabar"),
            MatchPairItem("u139_s4_p1_q3_2", "蛇", "shé", "ular"),
            MatchPairItem("u139_s4_p1_q3_3", "笑声", "xiàoshēng", "tawa"),
            MatchPairItem("u139_s4_p1_q3_4", "草丛", "cǎocóng", "semak rumput")
        )
    ),

    Exercise(
        id = "u139_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menahan / bersabar",
        sentenceWithBlank = "忍 (________)",
        targetHanzi = "忍",
        targetPinyin = "rěn",
        correctAnswer = "ren",
        keyboardKeys = listOf("r", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "忍"
    ),

    Exercise(
        id = "u139_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ular",
        sentenceWithBlank = "蛇 (________)",
        targetHanzi = "蛇",
        targetPinyin = "shé",
        correctAnswer = "she",
        keyboardKeys = listOf("s", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "蛇"
    ),

    Exercise(
        id = "u139_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看到 小猫 追 着 自己 尾巴 转圈 大家 都 忍 不住 笑 了 起来",
        targetPinyin = "Kàndào xiǎomāo zhuī zhe zìjǐ wěiba zhuànquān dàjiā dōu rěn búzhù xiào le qǐlái",
        targetTranslation = "Melihat anak kucing mengejar ekornya sendiri berputar-putar, semua orang tak tahan lalu tertawa.",
        options = listOf(
            "Melihat anak kucing mengejar ekornya sendiri berputar-putar, semua orang tak tahan lalu tertawa.",
            "Mendengar bunyi alarm pagi berbunyi, ia segera bangun dan merapikan tempat tidur.",
            "Membaca peta jalur kereta dengan teliti, kami menemukan peron keberangkatan tanpa tersesat.",
            "Mencium aroma sup hangat dari dapur, adik langsung mencuci tangan sebelum makan."
        ),
        correctAnswer = "Melihat anak kucing mengejar ekornya sendiri berputar-putar, semua orang tak tahan lalu tertawa.",
        audioToSpeak = "看到小猫追着自己尾巴转圈大家都忍不住笑了起来。"
    ),

    Exercise(
        id = "u139_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 野外 茂密 的 草丛 中 行走 要 留神 脚下 小心 遇到 蛇",
        targetPinyin = "Zài yěwài màomì de cǎocóng zhōng xíngzǒu yào liúshén jiǎoxià xiǎoxīn yùdào shé",
        targetTranslation = "Saat berjalan di semak rumput lebat di alam liar, perhatikan langkah dan waspada jika bertemu ular.",
        options = listOf(
            "Saat berjalan di semak rumput lebat di alam liar, perhatikan langkah dan waspada jika bertemu ular.",
            "Saat berkunjung ke perpustakaan daerah, kembalikan buku tepat waktu agar tidak terkena denda.",
            "Saat memasak nasi goreng di rumah, gunakan api sedang agar bumbunya meresap merata.",
            "Saat menonton pertunjukan musik di aula, matikan lampu kilat kamera agar tidak mengganggu."
        ),
        correctAnswer = "Saat berjalan di semak rumput lebat di alam liar, perhatikan langkah dan waspada jika bertemu ular.",
        audioToSpeak = "在野外茂密的草丛中行走要留神脚下小心遇到蛇。"
    ),

    Exercise(
        id = "u139_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听完 这 个 搞笑 的 故事 全班 同学 都 忍 不住 鼓掌 大笑",
        targetPinyin = "Tīngwán zhè gè gǎoxiào de gùshi quánbān tóngxué dōu rěn búzhù gǔzhǎng dàxiào",
        targetTranslation = "Usai mendengar cerita lucu itu, seluruh siswa di kelas tak tahan lalu bertepuk tangan dan tertawa.",
        sentenceWithBlank = "Usai mendengar cerita lucu itu, seluruh siswa di kelas tak ________ lalu bertepuk tangan dan tertawa.",
        options = listOf("tahan", "hindar", "ada", "rela"),
        correctAnswer = "tahan",
        audioToSpeak = "听完这个搞笑的故事全班同学都忍不住鼓掌大笑。"
    ),

    Exercise(
        id = "u139_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebagian besar jenis ular akan segera menghindar jika mendengar langkah manusia.",
        targetHanzi = "大多数 蛇 听到 脚步声 会 主动 躲开",
        targetPinyin = "Dàduōshù shé tīngdào jiǎobùshēng huì zhǔdòng duǒkāi",
        wordChips = listOf("大多数:Dàduōshù", "蛇:shé", "听到:tīngdào", "脚步声:jiǎobùshēng", "会:huì", "主动:zhǔdòng", "躲开:duǒkāi"),
        correctAnswer = "大多数,蛇,听到,脚步声,会,主动,躲开",
        illustrationRes = 0,
        audioToSpeak = "大多数蛇听到脚步声会主动躲开。"
    ),

    Exercise(
        id = "u139_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat cuaca dingin, ia menahan kantuk demi menyelesaikan laporan.",
        targetHanzi = "他 忍 着 困意 完成 了 这 份 报告",
        targetPinyin = "Tā rěn zhe kùnyì wánchéng le zhè fèn bàogào",
        wordChips = listOf("他:Tā", "忍:rěn", "着:zhe", "困意:kùnyì", "完成:wánchéng", "了:le", "这:zhè", "份:fèn", "报告:bàogào"),
        correctAnswer = "他,忍,着,困意,完成,了,这,份,报告",
        audioToSpeak = "他忍着困意完成了这份报告。"
    )
)

val bab139Stage4Part2Exercises = listOf(
    Exercise(
        id = "u139_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生动",
        targetPinyin = "shēngdòng",
        targetTranslation = "hidup / ekspresif / menarik",
        correctAnswer = "hidup / ekspresif / menarik",
        audioToSpeak = "生动",
        pictureOptions = listOf(
            PictureOption("u139_s4_p2_q1_o_1", "hidup / ekspresif / menarik", "", R.drawable.art_hobby_painting, true),
            PictureOption("u139_s4_p2_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u139_s4_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u139_s4_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u139_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现象",
        targetPinyin = "xiànxiàng",
        targetTranslation = "fenomena / gejala",
        correctAnswer = "fenomena / gejala",
        audioToSpeak = "现象",
        pictureOptions = listOf(
            PictureOption("u139_s4_p2_q2_o_1", "fenomena / gejala", "", R.drawable.art_weather_sunny, true),
            PictureOption("u139_s4_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s4_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u139_s4_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u139_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s4_p2_q3_1", "生动", "shēngdòng", "hidup / menarik"),
            MatchPairItem("u139_s4_p2_q3_2", "现象", "xiànxiàng", "fenomena"),
            MatchPairItem("u139_s4_p2_q3_3", "自然", "zìrán", "alam"),
            MatchPairItem("u139_s4_p2_q3_4", "描写", "miáoxiě", "menggambarkan")
        )
    ),

    Exercise(
        id = "u139_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hidup / ekspresif / menarik",
        sentenceWithBlank = "生动 (________)",
        targetHanzi = "生动",
        targetPinyin = "shēngdòng",
        correctAnswer = "shengdong",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "d", "o", "a", "i", "u", "b", "j"),
        audioToSpeak = "生动"
    ),

    Exercise(
        id = "u139_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fenomena / gejala",
        sentenceWithBlank = "现象 (________)",
        targetHanzi = "现象",
        targetPinyin = "xiànxiàng",
        correctAnswer = "xianxiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "现象"
    ),

    Exercise(
        id = "u139_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自然 老师 用 许多 生动 的 例子 讲解 了 动物 迁徙 的 秘密",
        targetPinyin = "Zìrán lǎoshī yòng xǔduō shēngdòng de lìzi jiǎngjiě le dòngwù qiānxǐ de mìmì",
        targetTranslation = "Guru IPA menggunakan banyak contoh yang hidup untuk menjelaskan rahasia migrasi satwa.",
        options = listOf(
            "Guru IPA menggunakan banyak contoh yang hidup untuk menjelaskan rahasia migrasi satwa.",
            "Koki restoran menggunakan rempah lokal pilihan untuk memasak sup ayam hangat.",
            "Petugas taman menggunakan selang air untuk menyiram bunga di sepanjang jalan.",
            "Sopir bus menggunakan jalur alternatif untuk menghindari kemacetan di pusat kota."
        ),
        correctAnswer = "Guru IPA menggunakan banyak contoh yang hidup untuk menjelaskan rahasia migrasi satwa.",
        audioToSpeak = "自然老师用许多生动的例子讲解了动物迁徙的秘密。"
    ),

    Exercise(
        id = "u139_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "候鸟 每年 随 季节 南北 迁徙 是 非常 神奇 的 自然 现象",
        targetPinyin = "Hòuniǎo měinián suí jìjié nánběi qiānxǐ shì fēicháng shénqí de zìrán xiànxiàng",
        targetTranslation = "Burung migran yang berpindah utara-selatan setiap musim adalah fenomena alam yang sangat menakjubkan.",
        options = listOf(
            "Burung migran yang berpindah utara-selatan setiap musim adalah fenomena alam yang sangat menakjubkan.",
            "Pasar malam yang buka setiap akhir pekan adalah tempat favorit warga mencari kuliner.",
            "Kereta listrik yang melintas di pusat kota adalah sarana transportasi yang bebas polusi.",
            "Buku kamus yang dilengkapi ilustrasi warna adalah panduan belajar yang ramah bagi pemula."
        ),
        correctAnswer = "Burung migran yang berpindah utara-selatan setiap musim adalah fenomena alam yang sangat menakjubkan.",
        audioToSpeak = "候鸟每年随季节南北迁徙是非常神奇的自然现象。"
    ),

    Exercise(
        id = "u139_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 部 动物 纪录片 的 旁白 幽默 生动 孩子 们 看得 很 入迷",
        targetPinyin = "Zhè bù dòngwù jìlùpiàn de pángbái yōumò shēngdòng háizi men kànde hěn rùmí",
        targetTranslation = "Narasi film dokumenter satwa ini jenaka dan hidup sehingga anak-anak menontonnya dengan sangat asyik.",
        sentenceWithBlank = "Narasi film dokumenter satwa ini jenaka dan ________ sehingga anak-anak menontonnya dengan sangat asyik.",
        options = listOf("hidup", "lebar", "asing", "mendasar"),
        correctAnswer = "hidup",
        audioToSpeak = "这部动物纪录片的旁白幽默生动孩子们看得很入迷。"
    ),

    Exercise(
        id = "u139_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelangi setelah hujan adalah fenomena alam yang sangat umum.",
        targetHanzi = "雨后 彩虹 是 很 常见 的 自然 现象",
        targetPinyin = "Yǔhòu cǎihóng shì hěn chángjiàn de zìrán xiànxiàng",
        wordChips = listOf("雨后:Yǔhòu", "彩虹:cǎihóng", "是:shì", "很:hěn", "常见:chángjiàn", "的:de", "自然:zìrán", "现象:xiànxiàng"),
        correctAnswer = "雨后,彩虹,是,很,常见,的,自然,现象",
        illustrationRes = 0,
        audioToSpeak = "雨后彩虹是很常见的自然现象。"
    ),

    Exercise(
        id = "u139_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia menggambar burung kecil itu tampak begitu hidup dan nyata.",
        targetHanzi = "她 把 小鸟 画得 非常 生动 逼真",
        targetPinyin = "Tā bǎ xiǎoniǎo huàde fēicháng shēngdòng bīzhēn",
        wordChips = listOf("她:Tā", "把:bǎ", "小鸟:xiǎoniǎo", "画得:huàde", "非常:fēicháng", "生动:shēngdòng", "逼真:bīzhēn"),
        correctAnswer = "她,把,小鸟,画得,非常,生动,逼真",
        audioToSpeak = "她把小鸟画得非常生动逼真。"
    )
)
