package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 116 (New HSK 5) — Stage 5: 住址, 装饰, 装修, 租金
val bab116Stage5Part1Exercises = listOf(
    Exercise(
        id = "u116_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住址",
        targetPinyin = "zhùzhǐ",
        targetTranslation = "alamat tinggal",
        correctAnswer = "alamat tinggal",
        audioToSpeak = "住址",
        pictureOptions = listOf(
            PictureOption("u116_s5_p1_q1_o_1", "alamat tinggal", "", R.drawable.art_tour_passport, true),
            PictureOption("u116_s5_p1_q1_o_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u116_s5_p1_q1_o_3", "piala perayaan", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u116_s5_p1_q1_o_4", "bernyanyi", "", R.drawable.art_digi_music_sing, false)
        )
    ),

    Exercise(
        id = "u116_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装饰",
        targetPinyin = "zhuāngshì",
        targetTranslation = "dekorasi / menghias",
        correctAnswer = "dekorasi / menghias",
        audioToSpeak = "装饰",
        pictureOptions = listOf(
            PictureOption("u116_s5_p1_q2_o_1", "dekorasi / menghias", "", R.drawable.art_rel_wedding, true),
            PictureOption("u116_s5_p1_q2_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u116_s5_p1_q2_o_3", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u116_s5_p1_q2_o_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u116_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s5_p1_q3_1", "住址", "zhùzhǐ", "alamat tinggal"),
            MatchPairItem("u116_s5_p1_q3_2", "装饰", "zhuāngshì", "dekorasi / menghias"),
            MatchPairItem("u116_s5_p1_q3_3", "填写", "tiánxiě", "mengisi formulir"),
            MatchPairItem("u116_s5_p1_q3_4", "温馨", "wēnxīn", "hangat & nyaman")
        )
    ),

    Exercise(
        id = "u116_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alamat tinggal",
        sentenceWithBlank = "住址 (________)",
        targetHanzi = "住址",
        targetPinyin = "zhùzhǐ",
        correctAnswer = "zhuzhi",
        keyboardKeys = listOf("z", "h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "住址"
    ),

    Exercise(
        id = "u116_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dekorasi / menghias",
        sentenceWithBlank = "装饰 (________)",
        targetHanzi = "装饰",
        targetPinyin = "zhuāngshì",
        correctAnswer = "zhuangshi",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "s", "i", "e", "o", "b", "d"),
        audioToSpeak = "装饰"
    ),

    Exercise(
        id = "u116_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 表格 上 清楚 填写 您 的 家庭 住址",
        targetPinyin = "Qǐng zài biǎogé shang qīngchu tiánxiě nín de jiātíng zhùzhǐ",
        targetTranslation = "Silakan tulis dengan jelas alamat tinggal rumah Anda pada formulir.",
        options = listOf(
            "Silakan tulis dengan jelas alamat tinggal rumah Anda pada formulir.",
            "Silakan tanda tangani lembar persetujuan di bagian bawah halaman.",
            "Silakan lampirkan salinan kartu identitas pada berkas pendaftaran.",
            "Silakan periksa kembali jadwal keberangkatan pada tiket elektronik."
        ),
        correctAnswer = "Silakan tulis dengan jelas alamat tinggal rumah Anda pada formulir.",
        audioToSpeak = "请在表格上清楚填写您的家庭住址。"
    ),

    Exercise(
        id = "u116_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "节日 来临 前 大家 用 彩灯 装饰 了 整个 客厅",
        targetPinyin = "Jiérì láilín qián dàjiā yòng cǎidēng zhuāngshì le zhěnggè kètīng",
        targetTranslation = "Menjelang hari raya, semua orang menghias seluruh ruang tamu dengan lampu warna-warni.",
        options = listOf(
            "Menjelang hari raya, semua orang menghias seluruh ruang tamu dengan lampu warna-warni.",
            "Menjelang ujian akhir, para siswa berdiskusi bersama di ruang perpustakaan.",
            "Menjelang musim hujan, warga membersihkan saluran air di sepanjang jalan.",
            "Menjelang keberangkatan, rombongan mengecek kembali seluruh koper perjalanan."
        ),
        correctAnswer = "Menjelang hari raya, semua orang menghias seluruh ruang tamu dengan lampu warna-warni.",
        audioToSpeak = "节日来临前大家用彩灯装饰了整个客厅。"
    ),

    Exercise(
        id = "u116_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "搬家 后 记得 及时 更新 快递 住址",
        targetPinyin = "Bānjiā hòu jìde jíshí gēngxīn kuàidì zhùzhǐ",
        targetTranslation = "Setelah pindah rumah, ingat untuk segera memperbarui alamat pengiriman.",
        sentenceWithBlank = "Setelah pindah rumah, ingat untuk segera memperbarui ________ pengiriman.",
        options = listOf("alamat", "dinding", "balkon", "gudang"),
        correctAnswer = "alamat",
        audioToSpeak = "搬家后记得及时更新快递住址。"
    ),

    Exercise(
        id = "u116_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dekorasi ruang makan ini sederhana namun terasa sangat hangat.",
        targetHanzi = "餐厅 的 装饰 简洁 又 温馨",
        targetPinyin = "Cāntīng de zhuāngshì jiǎnjié yòu wēnxīn",
        wordChips = listOf("餐厅:Cāntīng", "的:de", "装饰:zhuāngshì", "简洁:jiǎnjié", "又:yòu", "温馨:wēnxīn"),
        correctAnswer = "餐厅,的,装饰,简洁,又,温馨",
        illustrationRes = 0,
        audioToSpeak = "餐厅的装饰简洁又温馨。"
    ),

    Exercise(
        id = "u116_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tuliskan alamat tinggal barumu di buku catatan ini.",
        targetHanzi = "请 写下 你 的 新 住址",
        targetPinyin = "Qǐng xiěxià nǐ de xīn zhùzhǐ",
        wordChips = listOf("请:Qǐng", "写下:xiěxià", "你:nǐ", "的:de", "新:xīn", "住址:zhùzhǐ"),
        correctAnswer = "请,写下,你,的,新,住址",
        audioToSpeak = "请写下你的新住址。"
    )
)

val bab116Stage5Part2Exercises = listOf(
    Exercise(
        id = "u116_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装修",
        targetPinyin = "zhuāngxiū",
        targetTranslation = "renovasi interior",
        correctAnswer = "renovasi interior",
        audioToSpeak = "装修",
        pictureOptions = listOf(
            PictureOption("u116_s5_p2_q1_o_1", "renovasi interior", "", R.drawable.art_gram_future, true),
            PictureOption("u116_s5_p2_q1_o_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u116_s5_p2_q1_o_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u116_s5_p2_q1_o_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u116_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "租金",
        targetPinyin = "zūjīn",
        targetTranslation = "uang sewa",
        correctAnswer = "uang sewa",
        audioToSpeak = "租金",
        pictureOptions = listOf(
            PictureOption("u116_s5_p2_q2_o_1", "uang sewa", "", R.drawable.art_yuan_currency, true),
            PictureOption("u116_s5_p2_q2_o_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u116_s5_p2_q2_o_3", "pena", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u116_s5_p2_q2_o_4", "nasi putih", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u116_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s5_p2_q3_1", "装修", "zhuāngxiū", "renovasi interior"),
            MatchPairItem("u116_s5_p2_q3_2", "租金", "zūjīn", "uang sewa"),
            MatchPairItem("u116_s5_p2_q3_3", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u116_s5_p2_q3_4", "合同", "hétong", "kontrak")
        )
    ),

    Exercise(
        id = "u116_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "renovasi interior",
        sentenceWithBlank = "装修 (________)",
        targetHanzi = "装修",
        targetPinyin = "zhuāngxiū",
        correctAnswer = "zhuangxiu",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "x", "i", "e", "o", "b", "d"),
        audioToSpeak = "装修"
    ),

    Exercise(
        id = "u116_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang sewa",
        sentenceWithBlank = "租金 (________)",
        targetHanzi = "租金",
        targetPinyin = "zūjīn",
        correctAnswer = "zujin",
        keyboardKeys = listOf("z", "u", "j", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "租金"
    ),

    Exercise(
        id = "u116_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 房子 装修 时 我们 专门 选用 了 环保 材料",
        targetPinyin = "Xīn fángzi zhuāngxiū shí wǒmen zhuānmén xuǎnyòng le huánbǎo cáiliào",
        targetTranslation = "Saat merenovasi rumah baru, kami khusus memilih bahan ramah lingkungan.",
        options = listOf(
            "Saat merenovasi rumah baru, kami khusus memilih bahan ramah lingkungan.",
            "Saat merancang taman kota, arsitek menanam ratusan pohon peneduh.",
            "Saat memasak makan malam, ibu memilih sayuran organik yang segar.",
            "Saat memilih laptop kerja, ia mempertimbangkan daya tahan baterai."
        ),
        correctAnswer = "Saat merenovasi rumah baru, kami khusus memilih bahan ramah lingkungan.",
        audioToSpeak = "新房子装修时我们专门选用了环保材料。"
    ),

    Exercise(
        id = "u116_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 地铁 附近 公寓 的 每月 租金 很 实惠",
        targetPinyin = "Zhè tào dìtiě fùjìn gōngyù de měiyuè zūjīn hěn shíhuì",
        targetTranslation = "Uang sewa bulanan apartemen di dekat stasiun kereta bawah tanah ini sangat terjangkau.",
        options = listOf(
            "Uang sewa bulanan apartemen di dekat stasiun kereta bawah tanah ini sangat terjangkau.",
            "Jadwal keberangkatan kereta bawah tanah pada pagi hari sangat tepat waktu.",
            "Fasilitas kebugaran di gedung apartemen baru ini dibuka sepanjang hari.",
            "Pemandangan kota dari lantai dua puluh gedung ini sangat memukau."
        ),
        correctAnswer = "Uang sewa bulanan apartemen di dekat stasiun kereta bawah tanah ini sangat terjangkau.",
        audioToSpeak = "这套地铁附近公寓的每月租金很实惠。"
    ),

    Exercise(
        id = "u116_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "租房 合同 上 清楚 写明 了 每月 租金",
        targetPinyin = "Zūfáng hétong shang qīngchu xiěmíng le měiyuè zūjīn",
        targetTranslation = "Pada kontrak sewa rumah tertulis jelas besar uang sewa bulanan.",
        sentenceWithBlank = "Pada kontrak sewa rumah tertulis jelas besar ________ bulanan.",
        options = listOf("uang sewa", "ruang baca", "ambang jendela", "kantor pos"),
        correctAnswer = "uang sewa",
        audioToSpeak = "租房合同上清楚写明了每月租金。"
    ),

    Exercise(
        id = "u116_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan renovasi ruang tamu akan selesai minggu depan.",
        targetHanzi = "客厅 的 装修 下周 就 完成",
        targetPinyin = "Kètīng de zhuāngxiū xiàzhōu jiù wánchéng",
        wordChips = listOf("客厅:Kètīng", "的:de", "装修:zhuāngxiū", "下周:xiàzhōu", "就:jiù", "完成:wánchéng"),
        correctAnswer = "客厅,的,装修,下周,就,完成",
        illustrationRes = 0,
        audioToSpeak = "客厅的装修下周就完成。"
    ),

    Exercise(
        id = "u116_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami membayar uang sewa rumah tepat waktu setiap awal bulan.",
        targetHanzi = "我们 每月 按时 交 房 租金",
        targetPinyin = "Wǒmen měiyuè ànshí jiāo fáng zūjīn",
        wordChips = listOf("我们:Wǒmen", "每月:měiyuè", "按时:ànshí", "交:jiāo", "房:fáng", "租金:zūjīn"),
        correctAnswer = "我们,每月,按时,交,房,租金",
        audioToSpeak = "我们每月按时交房租金。"
    )
)
