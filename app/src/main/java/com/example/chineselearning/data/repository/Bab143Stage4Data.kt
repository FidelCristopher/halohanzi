package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 143 (New HSK 5) — Stage 4: 空间, 空中, 面, 深远
val bab143Stage4Part1Exercises = listOf(
    Exercise(
        id = "u143_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空间",
        targetPinyin = "kōngjiān",
        targetTranslation = "ruang / angkasa",
        correctAnswer = "ruang / angkasa",
        audioToSpeak = "空间",
        pictureOptions = listOf(
            PictureOption("u143_s4_p1_q1_o_1", "ruang / angkasa", "", R.drawable.art_fam_room, true),
            PictureOption("u143_s4_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s4_p1_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s4_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u143_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空中",
        targetPinyin = "kōngzhōng",
        targetTranslation = "di udara / di angkasa",
        correctAnswer = "di udara / di angkasa",
        audioToSpeak = "空中",
        pictureOptions = listOf(
            PictureOption("u143_s4_p1_q2_o_1", "di udara / di angkasa", "", R.drawable.art_nature_bird, true),
            PictureOption("u143_s4_p1_q2_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u143_s4_p1_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u143_s4_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u143_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s4_p1_q3_1", "空间", "kōngjiān", "ruang"),
            MatchPairItem("u143_s4_p1_q3_2", "空中", "kōngzhōng", "di udara"),
            MatchPairItem("u143_s4_p1_q3_3", "宽敞", "kuānchǎng", "luas / lega"),
            MatchPairItem("u143_s4_p1_q3_4", "风筝", "fēngzheng", "layang-layang")
        )
    ),

    Exercise(
        id = "u143_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang / angkasa",
        sentenceWithBlank = "空间 (________)",
        targetHanzi = "空间",
        targetPinyin = "kōngjiān",
        correctAnswer = "kongjian",
        keyboardKeys = listOf("k", "o", "n", "g", "j", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "空间"
    ),

    Exercise(
        id = "u143_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di udara / di angkasa",
        sentenceWithBlank = "空中 (________)",
        targetHanzi = "空中",
        targetPinyin = "kōngzhōng",
        correctAnswer = "kongzhong",
        keyboardKeys = listOf("k", "o", "n", "g", "z", "h", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "空中"
    ),

    Exercise(
        id = "u143_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "合理 整理 家具 后 这 间 小 卧室 的 活动 空间 变 大 了 许多",
        targetPinyin = "Hélǐ zhěnglǐ jiājù hòu zhè jiān xiǎo wòshì de huódòng kōngjiān biàn dà le xǔduō",
        targetTranslation = "Setelah menata perabotan dengan rapi, ruang gerak di kamar tidur kecil ini menjadi jauh lebih luas.",
        options = listOf(
            "Setelah menata perabotan dengan rapi, ruang gerak di kamar tidur kecil ini menjadi jauh lebih luas.",
            "Setelah hujan turun sepanjang pagi, suhu udara di luar terasa jauh lebih sejuk.",
            "Setelah membaca peta dengan teliti, kami menemukan jalan pintas menuju stasiun kereta.",
            "Setelah berlatih rutin selama sebulan, kemampuan berenangnya meningkat sangat pesat."
        ),
        correctAnswer = "Setelah menata perabotan dengan rapi, ruang gerak di kamar tidur kecil ini menjadi jauh lebih luas.",
        audioToSpeak = "合理整理家具后这间小卧室的活动空间变大了许多。"
    ),

    Exercise(
        id = "u143_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晴朗 的 周末 许多 色彩 鲜艳 的 风筝 在 空中 自由 飞舞",
        targetPinyin = "Qínglǎng de zhōumò xǔduō sècǎi xiānyàn de fēngzheng zài kōngzhōng zìyóu fēiwǔ",
        targetTranslation = "Pada akhir pekan yang cerah, banyak layang-layang berwarna cerah menari bebas di udara.",
        options = listOf(
            "Pada akhir pekan yang cerah, banyak layang-layang berwarna cerah menari bebas di udara.",
            "Pada pagi hari yang tenang, banyak warga bersepeda menyusuri tepi danau kota.",
            "Pada malam hari yang hangat, banyak keluarga menikmati makan malam di teras rumah.",
            "Pada awal semester baru, banyak mahasiswa meminjam buku panduan di perpustakaan."
        ),
        correctAnswer = "Pada akhir pekan yang cerah, banyak layang-layang berwarna cerah menari bebas di udara.",
        audioToSpeak = "晴朗的周末许多色彩鲜艳的风筝在空中自由飞舞。"
    ),

    Exercise(
        id = "u143_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "城市 公园 为 繁忙 的 都市 居民 提供 了 宝贵 的 绿色 空间",
        targetPinyin = "Chéngshì gōngyuán wèi fánmáng de dūshì jūmín tígōng le bǎoguì de lǜsè kōngjiān",
        targetTranslation = "Taman kota menyediakan ruang hijau yang berharga bagi penduduk kota yang sibuk.",
        sentenceWithBlank = "Taman kota menyediakan ________ hijau yang berharga bagi penduduk kota yang sibuk.",
        options = listOf("ruang", "status", "selisih", "geografi"),
        correctAnswer = "ruang",
        audioToSpeak = "城市公园为繁忙的都市居民提供了宝贵的绿色空间。"
    ),

    Exercise(
        id = "u143_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari udara kita bisa melihat sungai berkelok-kelok seperti pita.",
        targetHanzi = "从 空中 俯瞰 河流 宛如 一 条 丝带",
        targetPinyin = "Cóng kōngzhōng fǔkàn héliú wǎnrú yì tiáo sīdài",
        wordChips = listOf("从:Cóng", "空中:kōngzhōng", "俯瞰:fǔkàn", "河流:héliú", "宛如:wǎnrú", "一:yì", "条:tiáo", "丝带:sīdài"),
        correctAnswer = "从,空中,俯瞰,河流,宛如,一,条,丝带",
        illustrationRes = 0,
        audioToSpeak = "从空中俯瞰河流宛如一条丝带。"
    ),

    Exercise(
        id = "u143_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taman hijau ini memberikan ruang bermain yang aman bagi anak-anak.",
        targetHanzi = "公园 为 孩子 提供 了 宽敞 空间",
        targetPinyin = "Gōngyuán wèi háizi tígōng le kuānchǎng kōngjiān",
        wordChips = listOf("公园:Gōngyuán", "为:wèi", "孩子:háizi", "提供:tígōng", "了:le", "宽敞:kuānchǎng", "空间:kōngjiān"),
        correctAnswer = "公园,为,孩子,提供,了,宽敞,空间",
        audioToSpeak = "公园为孩子提供了宽敞空间。"
    )
)

val bab143Stage4Part2Exercises = listOf(
    Exercise(
        id = "u143_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面",
        targetPinyin = "miàn",
        targetTranslation = "sisi / bidang / permukaan",
        correctAnswer = "sisi / bidang / permukaan",
        audioToSpeak = "面",
        pictureOptions = listOf(
            PictureOption("u143_s4_p2_q1_o_1", "sisi / bidang / permukaan", "", R.drawable.art_pos_front, true),
            PictureOption("u143_s4_p2_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s4_p2_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u143_s4_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u143_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深远",
        targetPinyin = "shēnyuǎn",
        targetTranslation = "mendalam dan jauh (pengaruh)",
        correctAnswer = "mendalam dan jauh (pengaruh)",
        audioToSpeak = "深远",
        pictureOptions = listOf(
            PictureOption("u143_s4_p2_q2_o_1", "mendalam dan jauh (pengaruh)", "", R.drawable.art_gram_future, true),
            PictureOption("u143_s4_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u143_s4_p2_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s4_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u143_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s4_p2_q3_1", "面", "miàn", "sisi / permukaan"),
            MatchPairItem("u143_s4_p2_q3_2", "深远", "shēnyuǎn", "mendalam / berjangka panjang"),
            MatchPairItem("u143_s4_p2_q3_3", "影响", "yǐngxiǎng", "pengaruh"),
            MatchPairItem("u143_s4_p2_q3_4", "湖面", "húmiàn", "permukaan danau")
        )
    ),

    Exercise(
        id = "u143_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sisi / bidang / permukaan",
        sentenceWithBlank = "面 (________)",
        targetHanzi = "面",
        targetPinyin = "miàn",
        correctAnswer = "mian",
        keyboardKeys = listOf("m", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "面"
    ),

    Exercise(
        id = "u143_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendalam dan jauh (pengaruh)",
        sentenceWithBlank = "深远 (________)",
        targetHanzi = "深远",
        targetPinyin = "shēnyuǎn",
        correctAnswer = "shenyuan",
        keyboardKeys = listOf("s", "h", "e", "n", "y", "u", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "深远"
    ),

    Exercise(
        id = "u143_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 栋 房子 三 面 环 山 一 面 临 水 风景 极佳",
        targetPinyin = "Zhè dòng fángzi sān miàn huán shān yí miàn lín shuǐ fēngjǐng jíjiā",
        targetTranslation = "Rumah ini tiga sisinya dikelilingi gunung dan satu sisinya menghadap air, pemandangannya luar biasa.",
        options = listOf(
            "Rumah ini tiga sisinya dikelilingi gunung dan satu sisinya menghadap air, pemandangannya luar biasa.",
            "Perpustakaan ini buka setiap hari pukul delapan pagi hingga sembilan malam tanpa libur.",
            "Restoran ini terkenal dengan hidangan sup ikan segar dan sayuran tumis khas daerah.",
            "Kereta ini berhenti di tiga stasiun utama sebelum tiba di terminal bandara internasional."
        ),
        correctAnswer = "Rumah ini tiga sisinya dikelilingi gunung dan satu sisinya menghadap air, pemandangannya luar biasa.",
        audioToSpeak = "这栋房子三面环山一面临水风景极佳。"
    ),

    Exercise(
        id = "u143_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 种 下 的 每 一 棵 树 都 将 对 后代 产生 深远 影响",
        targetPinyin = "Jīntiān zhòng xià de měi yì kē shù dōu jiāng duì hòudài chǎnshēng shēnyuǎn yǐngxiǎng",
        targetTranslation = "Setiap pohon yang ditanam hari ini akan membawa pengaruh mendalam bagi generasi mendatang.",
        options = listOf(
            "Setiap pohon yang ditanam hari ini akan membawa pengaruh mendalam bagi generasi mendatang.",
            "Setiap pagi ibu menyeduh teh hangat dan menyiapkan buah segar di meja makan.",
            "Setiap akhir pekan taman kota ramai oleh warga yang berolahraga bersama keluarga.",
            "Setiap siswa diminta membawa buku catatan dan pensil saat kunjungan ke museum."
        ),
        correctAnswer = "Setiap pohon yang ditanam hari ini akan membawa pengaruh mendalam bagi generasi mendatang.",
        audioToSpeak = "今天种下的每一棵树都将对后代产生深远影响。"
    ),

    Exercise(
        id = "u143_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 项 绿色 发展 规划 具有 非常 深远 的 历史 意义",
        targetPinyin = "Zhè xiàng lǜsè fāzhǎn guīhuà jùyǒu fēicháng shēnyuǎn de lìshǐ yìyì",
        targetTranslation = "Rencana pembangunan hijau ini memiliki makna sejarah yang sangat mendalam.",
        sentenceWithBlank = "Rencana pembangunan hijau ini memiliki makna sejarah yang sangat ________.",
        options = listOf("mendalam", "jarak jauh", "tuntas", "persegi"),
        correctAnswer = "mendalam",
        audioToSpeak = "这项绿色发展规划具有非常深远的历史意义。"
    ),

    Exercise(
        id = "u143_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jendela sisi selatan menerima sinar matahari pagi yang hangat.",
        targetHanzi = "南 面 的 窗户 采光 特别 好",
        targetPinyin = "Nán miàn de chuānghu cǎiguāng tèbié hǎo",
        wordChips = listOf("南:Nán", "面:miàn", "的:de", "窗户:chuānghu", "采光:cǎiguāng", "特别:tèbié", "好:hǎo"),
        correctAnswer = "南,面,的,窗户,采光,特别,好",
        illustrationRes = 0,
        audioToSpeak = "南面的窗户采光特别好。"
    ),

    Exercise(
        id = "u143_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keputusan bijak ini membawa pengaruh mendalam bagi lingkungan.",
        targetHanzi = "这 项 决定 对 环境 影响 深远",
        targetPinyin = "Zhè xiàng juédìng duì huánjìng yǐngxiǎng shēnyuǎn",
        wordChips = listOf("这:Zhè", "项:xiàng", "决定:juédìng", "对:duì", "环境:huánjìng", "影响:yǐngxiǎng", "深远:shēnyuǎn"),
        correctAnswer = "这,项,决定,对,环境,影响,深远",
        audioToSpeak = "这项决定对环境影响深远。"
    )
)
