package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 125 (New HSK 5) — Stage 3: 工具, 家务, 开通, 漏
val bab125Stage3Part1Exercises = listOf(
    Exercise(
        id = "u125_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工具",
        targetPinyin = "gōngjù",
        targetTranslation = "perkakas / alat",
        correctAnswer = "perkakas / alat",
        audioToSpeak = "工具",
        pictureOptions = listOf(
            PictureOption("u125_s3_p1_q1_o_1", "perkakas / alat", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u125_s3_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u125_s3_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u125_s3_p1_q1_o_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u125_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家务",
        targetPinyin = "jiāwù",
        targetTranslation = "pekerjaan rumah tangga",
        correctAnswer = "pekerjaan rumah tangga",
        audioToSpeak = "家务",
        pictureOptions = listOf(
            PictureOption("u125_s3_p1_q2_o_1", "pekerjaan rumah tangga", "", R.drawable.art_fam_home, true),
            PictureOption("u125_s3_p1_q2_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u125_s3_p1_q2_o_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u125_s3_p1_q2_o_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u125_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s3_p1_q3_1", "工具", "gōngjù", "perkakas / alat"),
            MatchPairItem("u125_s3_p1_q3_2", "家务", "jiāwù", "pekerjaan rumah"),
            MatchPairItem("u125_s3_p1_q3_3", "工具箱", "gōngjùxiāng", "kotak perkakas"),
            MatchPairItem("u125_s3_p1_q3_4", "分担", "fēndān", "berbagi tugas")
        )
    ),

    Exercise(
        id = "u125_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perkakas / alat",
        sentenceWithBlank = "工具 (________)",
        targetHanzi = "工具",
        targetPinyin = "gōngjù",
        correctAnswer = "gongju",
        keyboardKeys = listOf("g", "o", "n", "j", "u", "a", "e", "i", "b", "d", "h", "l"),
        audioToSpeak = "工具"
    ),

    Exercise(
        id = "u125_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekerjaan rumah tangga",
        sentenceWithBlank = "家务 (________)",
        targetHanzi = "家务",
        targetPinyin = "jiāwù",
        correctAnswer = "jiawu",
        keyboardKeys = listOf("j", "i", "a", "w", "u", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "家务"
    ),

    Exercise(
        id = "u125_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家里 常备 一 套 实用 维修 工具 能 解决 不少 小 问题",
        targetPinyin = "Jiālǐ chángbèi yí tào shíyòng wéixiū gōngjù néng jiějué bùshǎo xiǎo wèntí",
        targetTranslation = "Menyediakan seperangkat perkakas perbaikan praktis di rumah bisa mengatasi banyak masalah kecil.",
        options = listOf(
            "Menyediakan seperangkat perkakas perbaikan praktis di rumah bisa mengatasi banyak masalah kecil.",
            "Menanam beberapa pot tanaman hias di balkon bisa membuat udara terasa segar.",
            "Menyusun daftar belanja mingguan bisa membantu mengatur anggaran rumah tangga.",
            "Membaca buku cerita sebelum tidur bisa membantu anak beristirahat lebih nyenyak."
        ),
        correctAnswer = "Menyediakan seperangkat perkakas perbaikan praktis di rumah bisa mengatasi banyak masalah kecil.",
        audioToSpeak = "家里常备一套实用维修工具能解决不少小问题。"
    ),

    Exercise(
        id = "u125_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全家 人 一起 分担 家务 既 轻松 又 充满 温馨",
        targetPinyin = "Quánjiā rén yìqǐ fēndān jiāwù jì qīngsōng yòu chōngmǎn wēnxīn",
        targetTranslation = "Seluruh anggota keluarga berbagi pekerjaan rumah tangga terasa ringan sekaligus penuh kehangatan.",
        options = listOf(
            "Seluruh anggota keluarga berbagi pekerjaan rumah tangga terasa ringan sekaligus penuh kehangatan.",
            "Seluruh siswa kelas bekerja sama menghias aula terasa cepat sekaligus seru.",
            "Seluruh rekan kantor makan siang bersama terasa akrab sekaligus menyenangkan.",
            "Seluruh tetangga merawat taman depan terasa indah sekaligus mempererat persaudaraan."
        ),
        correctAnswer = "Seluruh anggota keluarga berbagi pekerjaan rumah tangga terasa ringan sekaligus penuh kehangatan.",
        audioToSpeak = "全家人一起分担家务既轻松又充满温馨。"
    ),

    Exercise(
        id = "u125_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我 主动 帮 父母 打扫 房间 分担 家务",
        targetPinyin = "Zhōumò wǒ zhǔdòng bāng fùmǔ dǎsǎo fángjiān fēndān jiāwù",
        targetTranslation = "Akhir pekan saya berinisiatif membantu orang tua membersihkan rumah dan berbagi pekerjaan rumah.",
        sentenceWithBlank = "Akhir pekan saya berinisiatif membantu orang tua membersihkan rumah dan berbagi ________.",
        options = listOf("pekerjaan rumah", "kode QR", "sabuk pengaman", "paket pos"),
        correctAnswer = "pekerjaan rumah",
        audioToSpeak = "周末我主动帮父母打扫房间分担家务。"
    ),

    Exercise(
        id = "u125_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamus elektronik adalah alat bantu belajar bahasa yang sangat praktis.",
        targetHanzi = "词典 是 学习 语言 的 好 工具",
        targetPinyin = "Cídiǎn shì xuéxí yǔyán de hǎo gōngjù",
        wordChips = listOf("词典:Cídiǎn", "是:shì", "学习:xuéxí", "语言:yǔyán", "的:de", "好:hǎo", "工具:gōngjù"),
        correctAnswer = "词典,是,学习,语言,的,好,工具",
        illustrationRes = 0,
        audioToSpeak = "词典是学习语言的好工具。"
    ),

    Exercise(
        id = "u125_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah mengambil perkakas dari kotak untuk memperbaiki kursi yang longgar.",
        targetHanzi = "爸爸 拿 工具 修 好 了 椅子",
        targetPinyin = "Bàba ná gōngjù xiū hǎo le yǐzi",
        wordChips = listOf("爸爸:Bàba", "拿:ná", "工具:gōngjù", "修:xiū", "好:hǎo", "了:le", "椅子:yǐzi"),
        correctAnswer = "爸爸,拿,工具,修,好,了,椅子",
        audioToSpeak = "爸爸拿工具修好了椅子。"
    )
)

val bab125Stage3Part2Exercises = listOf(
    Exercise(
        id = "u125_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开通",
        targetPinyin = "kāitōng",
        targetTranslation = "membuka layanan / jalur",
        correctAnswer = "membuka layanan / jalur",
        audioToSpeak = "开通",
        pictureOptions = listOf(
            PictureOption("u125_s3_p2_q1_o_1", "membuka layanan / jalur", "", R.drawable.art_trans_train, true),
            PictureOption("u125_s3_p2_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u125_s3_p2_q1_o_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u125_s3_p2_q1_o_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u125_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漏",
        targetPinyin = "lòu",
        targetTranslation = "bocor",
        correctAnswer = "bocor",
        audioToSpeak = "漏",
        pictureOptions = listOf(
            PictureOption("u125_s3_p2_q2_o_1", "bocor", "", R.drawable.art_food_water, true),
            PictureOption("u125_s3_p2_q2_o_2", "matahari", "", R.drawable.art_sun_morning, false),
            PictureOption("u125_s3_p2_q2_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u125_s3_p2_q2_o_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u125_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s3_p2_q3_1", "开通", "kāitōng", "membuka layanan / jalur"),
            MatchPairItem("u125_s3_p2_q3_2", "漏", "lòu", "bocor"),
            MatchPairItem("u125_s3_p2_q3_3", "地铁线", "dìtiěxiàn", "jalur metro"),
            MatchPairItem("u125_s3_p2_q3_4", "水管", "shuǐguǎn", "pipa air")
        )
    ),

    Exercise(
        id = "u125_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka layanan / jalur",
        sentenceWithBlank = "开通 (________)",
        targetHanzi = "开通",
        targetPinyin = "kāitōng",
        correctAnswer = "kaitong",
        keyboardKeys = listOf("k", "a", "i", "t", "o", "n", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "开通"
    ),

    Exercise(
        id = "u125_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bocor",
        sentenceWithBlank = "漏 (________)",
        targetHanzi = "漏",
        targetPinyin = "lòu",
        correctAnswer = "lou",
        keyboardKeys = listOf("l", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "漏"
    ),

    Exercise(
        id = "u125_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家 门口 新 开通 的 地铁 线路 让 通勤 快 了 一半",
        targetPinyin = "Jiā ménkǒu xīn kāitōng de dìtiě xiànlù ràng tōngqín kuài le yíbàn",
        targetTranslation = "Jalur kereta bawah tanah yang baru dibuka di dekat rumah mempercepat perjalanan kerja separuhnya.",
        options = listOf(
            "Jalur kereta bawah tanah yang baru dibuka di dekat rumah mempercepat perjalanan kerja separuhnya.",
            "Perpustakaan umum yang baru direnovasi di pusat kota menambah ratusan kursi baca.",
            "Pasar pagi yang baru dipindahkan ke tepi sungai kini tampak lebih bersih dan teratur.",
            "Layanan kesehatan daring yang baru diluncurkan memudahkan warga berkonsultasi dari rumah."
        ),
        correctAnswer = "Jalur kereta bawah tanah yang baru dibuka di dekat rumah mempercepat perjalanan kerja separuhnya.",
        audioToSpeak = "家门口新开通的地铁线路让通勤快了一半。"
    ),

    Exercise(
        id = "u125_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "厨房 水龙头 有点 漏 水 请 尽快 联系 师傅 修理",
        targetPinyin = "Chúfáng shuǐlóngtóu yǒudiǎn lòu shuǐ qǐng jǐnkuài liánxì shīfu xiūlǐ",
        targetTranslation = "Keran air dapur agak bocor, tolong segera hubungi teknisi untuk memperbaikinya.",
        options = listOf(
            "Keran air dapur agak bocor, tolong segera hubungi teknisi untuk memperbaikinya.",
            "Lampu ruang tamu agak berkedip, tolong ganti dengan lampu hemat energi baru.",
            "Pintu lemari agak seret, tolong bersihkan rel bawahnya terlebih dahulu.",
            "Jendela kamar tidur agak berdebu, mari kita lap bersama di pagi hari."
        ),
        correctAnswer = "Keran air dapur agak bocor, tolong segera hubungi teknisi untuk memperbaikinya.",
        audioToSpeak = "厨房水龙头有点漏水请尽快联系师傅修理。"
    ),

    Exercise(
        id = "u125_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 仔细 核对 清单 不要 漏 掉 任何 一 项 资料",
        targetPinyin = "Qǐng zǐxì héduì qīngdān búyào lòu diào rènhé yí xiàng zīliào",
        targetTranslation = "Harap periksa daftar dengan teliti agar tidak terlewat satu berkas pun.",
        sentenceWithBlank = "Harap periksa daftar dengan teliti agar tidak ________ satu berkas pun.",
        options = listOf("terlewat", "terkunci", "terkirim", "terkemas"),
        correctAnswer = "terlewat",
        audioToSpeak = "请仔细核对清单不要漏掉任何一项资料。"
    ),

    Exercise(
        id = "u125_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan kami baru saja membuka layanan pengaduan pelanggan sepanjang hari.",
        targetHanzi = "公司 新 开通 了 客服 专线",
        targetPinyin = "Gōngsī xīn kāitōng le kèfú zhuānxiàn",
        wordChips = listOf("公司:Gōngsī", "新:xīn", "开通:kāitōng", "了:le", "客服:kèfú", "专线:zhuānxiàn"),
        correctAnswer = "公司,新,开通,了,客服,专线",
        illustrationRes = 0,
        audioToSpeak = "公司新开通了客服专线。"
    ),

    Exercise(
        id = "u125_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Atap gudang kecil ini bocor saat hujan deras kemarin malam.",
        targetHanzi = "昨晚 下 雨 屋顶 有点 漏 水",
        targetPinyin = "Zuówǎn xià yǔ wūdǐng yǒudiǎn lòu shuǐ",
        wordChips = listOf("昨晚:Zuówǎn", "下:xià", "雨:yǔ", "屋顶:wūdǐng", "有点:yǒudiǎn", "漏:lòu", "水:shuǐ"),
        correctAnswer = "昨晚,下,雨,屋顶,有点,漏,水",
        audioToSpeak = "昨晚下雨屋顶有点漏水。"
    )
)
