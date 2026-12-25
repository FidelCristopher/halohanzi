package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 116 (New HSK 5) — Stage 1: 病房, 窗台, 房屋, 居住
val bab116Stage1Part1Exercises = listOf(
    Exercise(
        id = "u116_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病房",
        targetPinyin = "bìngfáng",
        targetTranslation = "ruang rawat",
        correctAnswer = "ruang rawat",
        audioToSpeak = "病房",
        pictureOptions = listOf(
            PictureOption("u116_s1_p1_q1_o_1", "ruang rawat", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u116_s1_p1_q1_o_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u116_s1_p1_q1_o_3", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u116_s1_p1_q1_o_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u116_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗台",
        targetPinyin = "chuāngtái",
        targetTranslation = "ambang jendela",
        correctAnswer = "ambang jendela",
        audioToSpeak = "窗台",
        pictureOptions = listOf(
            PictureOption("u116_s1_p1_q2_o_1", "ambang jendela", "", R.drawable.art_nature_flower, true),
            PictureOption("u116_s1_p1_q2_o_2", "meja makan", "", R.drawable.art_fam_table, false),
            PictureOption("u116_s1_p1_q2_o_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u116_s1_p1_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u116_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s1_p1_q3_1", "病房", "bìngfáng", "ruang rawat"),
            MatchPairItem("u116_s1_p1_q3_2", "窗台", "chuāngtái", "ambang jendela"),
            MatchPairItem("u116_s1_p1_q3_3", "安静", "ānjìng", "tenang"),
            MatchPairItem("u116_s1_p1_q3_4", "鲜花", "xiānhuā", "bunga segar")
        )
    ),

    Exercise(
        id = "u116_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang rawat",
        sentenceWithBlank = "病房 (________)",
        targetHanzi = "病房",
        targetPinyin = "bìngfáng",
        correctAnswer = "bingfang",
        keyboardKeys = listOf("b", "i", "n", "g", "f", "a", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "病房"
    ),

    Exercise(
        id = "u116_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ambang jendela",
        sentenceWithBlank = "窗台 (________)",
        targetHanzi = "窗台",
        targetPinyin = "chuāngtái",
        correctAnswer = "chuangtai",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "t", "i", "e", "o", "b", "d"),
        audioToSpeak = "窗台"
    ),

    Exercise(
        id = "u116_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医院 的 病房 里 非常 安静 整洁",
        targetPinyin = "Yīyuàn de bìngfáng lǐ fēicháng ānjìng zhěngjié",
        targetTranslation = "Di dalam ruang rawat rumah sakit sangat tenang dan rapi.",
        options = listOf(
            "Di dalam ruang rawat rumah sakit sangat tenang dan rapi.",
            "Di dalam ruang tamu rumah nenek sangat hangat dan nyaman.",
            "Di dalam ruang rapat perusahaan sedang berlangsung diskusi penting.",
            "Di dalam ruang baca perpustakaan tersedia ratusan buku baru."
        ),
        correctAnswer = "Di dalam ruang rawat rumah sakit sangat tenang dan rapi.",
        audioToSpeak = "医院的病房里非常安静整洁。"
    ),

    Exercise(
        id = "u116_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 在 窗台 上 摆 了 几 盆 鲜花",
        targetPinyin = "Māma zài chuāngtái shang bǎi le jǐ pén xiānhuā",
        targetTranslation = "Ibu meletakkan beberapa pot bunga segar di atas ambang jendela.",
        options = listOf(
            "Ibu meletakkan beberapa pot bunga segar di atas ambang jendela.",
            "Ayah menggantung dua lukisan pemandangan di dinding ruang tamu.",
            "Kakak merapikan koleksi buku sejarah di rak kayu kamar tidur.",
            "Adik menata mainan kecilnya di samping meja belajar baru."
        ),
        correctAnswer = "Ibu meletakkan beberapa pot bunga segar di atas ambang jendela.",
        audioToSpeak = "妈妈在窗台上摆了几盆鲜花。"
    ),

    Exercise(
        id = "u116_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "探望 病人 时 病房 里 请 保持 安静",
        targetPinyin = "Tànwàng bìngrén shí bìngfáng lǐ qǐng bǎochí ānjìng",
        targetTranslation = "Saat menjenguk pasien, harap jaga ketenangan di ruang rawat.",
        sentenceWithBlank = "Saat menjenguk pasien, harap jaga ketenangan di ________.",
        options = listOf("ruang rawat", "ruang makan", "kantor pos", "taman kota"),
        correctAnswer = "ruang rawat",
        audioToSpeak = "探望病人时病房里请保持安静。"
    ),

    Exercise(
        id = "u116_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sinar matahari pagi masuk menerangi ambang jendela kamar.",
        targetHanzi = "阳光 照 在 明亮 的 窗台 上",
        targetPinyin = "Yángguāng zhào zài míngliàng de chuāngtái shang",
        wordChips = listOf("阳光:Yángguāng", "照:zhào", "在:zài", "明亮:míngliàng", "的:de", "窗台:chuāngtái", "上:shang"),
        correctAnswer = "阳光,照,在,明亮,的,窗台,上",
        illustrationRes = 0,
        audioToSpeak = "阳光照在明亮的窗台上。"
    ),

    Exercise(
        id = "u116_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter masuk ke ruang rawat untuk memeriksa kondisi pasien.",
        targetHanzi = "医生 走进 病房 检查 病人",
        targetPinyin = "Yīshēng zǒujìn bìngfáng jiǎnchá bìngrén",
        wordChips = listOf("医生:Yīshēng", "走进:zǒujìn", "病房:bìngfáng", "检查:jiǎnchá", "病人:bìngrén"),
        correctAnswer = "医生,走进,病房,检查,病人",
        audioToSpeak = "医生走进病房检查病人。"
    )
)

val bab116Stage1Part2Exercises = listOf(
    Exercise(
        id = "u116_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房屋",
        targetPinyin = "fángwū",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房屋",
        pictureOptions = listOf(
            PictureOption("u116_s1_p2_q1_o_1", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u116_s1_p2_q1_o_2", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u116_s1_p2_q1_o_3", "sepatu olahraga", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u116_s1_p2_q1_o_4", "cangkir teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u116_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居住",
        targetPinyin = "jūzhù",
        targetTranslation = "tinggal / bermukim",
        correctAnswer = "tinggal / bermukim",
        audioToSpeak = "居住",
        pictureOptions = listOf(
            PictureOption("u116_s1_p2_q2_o_1", "tinggal / bermukim", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u116_s1_p2_q2_o_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u116_s1_p2_q2_o_3", "berbelanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u116_s1_p2_q2_o_4", "ujian sekolah", "", R.drawable.art_edu_exam_test, false)
        )
    ),

    Exercise(
        id = "u116_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s1_p2_q3_1", "房屋", "fángwū", "rumah / bangunan"),
            MatchPairItem("u116_s1_p2_q3_2", "居住", "jūzhù", "tinggal / bermukim"),
            MatchPairItem("u116_s1_p2_q3_3", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u116_s1_p2_q3_4", "舒适", "shūshì", "nyaman")
        )
    ),

    Exercise(
        id = "u116_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah / bangunan",
        sentenceWithBlank = "房屋 (________)",
        targetHanzi = "房屋",
        targetPinyin = "fángwū",
        correctAnswer = "fangwu",
        keyboardKeys = listOf("f", "a", "n", "g", "w", "u", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "房屋"
    ),

    Exercise(
        id = "u116_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggal / bermukim",
        sentenceWithBlank = "居住 (________)",
        targetHanzi = "居住",
        targetPinyin = "jūzhù",
        correctAnswer = "juzhu",
        keyboardKeys = listOf("j", "u", "z", "h", "a", "e", "i", "o", "b", "d", "g", "l"),
        audioToSpeak = "居住"
    ),

    Exercise(
        id = "u116_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 社区 的 房屋 设计 既 实用 又 美观",
        targetPinyin = "Zhè piàn shèqū de fángwū shèjì jì shíyòng yòu měiguān",
        targetTranslation = "Desain bangunan rumah di kawasan ini fungsional sekaligus indah.",
        options = listOf(
            "Desain bangunan rumah di kawasan ini fungsional sekaligus indah.",
            "Layanan transportasi di pusat kota ini cepat sekaligus murah.",
            "Menu makanan di restoran baru ini lezat sekaligus sehat.",
            "Fasilitas olahraga di kampus ini lengkap sekaligus modern."
        ),
        correctAnswer = "Desain bangunan rumah di kawasan ini fungsional sekaligus indah.",
        audioToSpeak = "这片社区的房屋设计既实用又美观。"
    ),

    Exercise(
        id = "u116_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 一家 在 这 座 海滨 城市 居住 了 十 年",
        targetPinyin = "Tāmen yìjiā zài zhè zuò hǎibīn chéngshì jūzhù le shí nián",
        targetTranslation = "Keluarga mereka telah bermukim di kota pesisir ini selama sepuluh tahun.",
        options = listOf(
            "Keluarga mereka telah bermukim di kota pesisir ini selama sepuluh tahun.",
            "Tim peneliti itu telah bekerja di laboratorium ini selama lima bulan.",
            "Para mahasiswa itu telah belajar di universitas ini sejak tahun lalu.",
            "Rombongan wisata itu telah berkeliling pulau selama satu pekan."
        ),
        correctAnswer = "Keluarga mereka telah bermukim di kota pesisir ini selama sepuluh tahun.",
        audioToSpeak = "他们一家在这座海滨城市居住了十年。"
    ),

    Exercise(
        id = "u116_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这里 空气 清新 非常 适合 长期 居住",
        targetPinyin = "Zhèlǐ kōngqì qīngxīn fēicháng shìhé chángqī jūzhù",
        targetTranslation = "Udara di sini segar, sangat cocok untuk bermukim jangka panjang.",
        sentenceWithBlank = "Udara di sini segar, sangat cocok untuk ________ jangka panjang.",
        options = listOf("bermukim", "berlari", "menyetir", "menjual"),
        correctAnswer = "bermukim",
        audioToSpeak = "这里空气清新非常适合长期居住。"
    ),

    Exercise(
        id = "u116_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bangunan tua ini telah direnovasi menjadi museum budaya.",
        targetHanzi = "这座 老 房屋 改成 了 博物馆",
        targetPinyin = "Zhèzuò lǎo fángwū gǎichéng le bówùguǎn",
        wordChips = listOf("这座:Zhèzuò", "老:lǎo", "房屋:fángwū", "改成:gǎichéng", "了:le", "博物馆:bówùguǎn"),
        correctAnswer = "这座,老,房屋,改成,了,博物馆",
        illustrationRes = 0,
        audioToSpeak = "这座老房屋改成了博物馆。"
    ),

    Exercise(
        id = "u116_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lingkungan hunian di dekat taman kota sangat tenang dan nyaman.",
        targetHanzi = "公园 附近 的 居住 环境 很 舒适",
        targetPinyin = "Gōngyuán fùjìn de jūzhù huánjìng hěn shūshì",
        wordChips = listOf("公园:Gōngyuán", "附近:fùjìn", "的:de", "居住:jūzhù", "环境:huánjìng", "很:hěn", "舒适:shūshì"),
        correctAnswer = "公园,附近,的,居住,环境,很,舒适",
        audioToSpeak = "公园附近的居住环境很舒适。"
    )
)
