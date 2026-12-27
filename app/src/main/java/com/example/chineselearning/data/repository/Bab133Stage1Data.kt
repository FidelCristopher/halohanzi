package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 133 (New HSK 5) — Stage 1: 保险, 车祸, 防, 防止
val bab133Stage1Part1Exercises = listOf(
    Exercise(
        id = "u133_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保险",
        targetPinyin = "bǎoxiǎn",
        targetTranslation = "asuransi / aman",
        correctAnswer = "asuransi / aman",
        audioToSpeak = "保险",
        pictureOptions = listOf(
            PictureOption("u133_s1_p1_q1_o_1", "asuransi / aman", "", R.drawable.art_work_clipboard, true),
            PictureOption("u133_s1_p1_q1_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u133_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u133_s1_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u133_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车祸",
        targetPinyin = "chēhuò",
        targetTranslation = "kecelakaan lalu lintas",
        correctAnswer = "kecelakaan lalu lintas",
        audioToSpeak = "车祸",
        pictureOptions = listOf(
            PictureOption("u133_s1_p1_q2_o_1", "kecelakaan lalu lintas", "", R.drawable.art_trans_car, true),
            PictureOption("u133_s1_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u133_s1_p1_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u133_s1_p1_q2_o_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u133_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s1_p1_q3_1", "保险", "bǎoxiǎn", "asuransi"),
            MatchPairItem("u133_s1_p1_q3_2", "车祸", "chēhuò", "kecelakaan mobil"),
            MatchPairItem("u133_s1_p1_q3_3", "安全", "ānquán", "keselamatan"),
            MatchPairItem("u133_s1_p1_q3_4", "交通", "jiāotōng", "lalu lintas")
        )
    ),

    Exercise(
        id = "u133_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asuransi / aman",
        sentenceWithBlank = "保险 (________)",
        targetHanzi = "保险",
        targetPinyin = "bǎoxiǎn",
        correctAnswer = "baoxian",
        keyboardKeys = listOf("b", "a", "o", "x", "i", "n", "e", "u", "d", "g", "h", "j"),
        audioToSpeak = "保险"
    ),

    Exercise(
        id = "u133_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecelakaan lalu lintas",
        sentenceWithBlank = "车祸 (________)",
        targetHanzi = "车祸",
        targetPinyin = "chēhuò",
        correctAnswer = "chehuo",
        keyboardKeys = listOf("c", "h", "e", "u", "o", "a", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "车祸"
    ),

    Exercise(
        id = "u133_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国 旅游 前 最好 提前 买 一 份 医疗 保险",
        targetPinyin = "Chūguó lǚyóu qián zuìhǎo tíqián mǎi yí fèn yīliáo bǎoxiǎn",
        targetTranslation = "Sebelum berwisata ke luar negeri, sebaiknya beli satu polis asuransi kesehatan terlebih dahulu.",
        options = listOf(
            "Sebelum berwisata ke luar negeri, sebaiknya beli satu polis asuransi kesehatan terlebih dahulu.",
            "Sebelum berangkat ke kantor, sebaiknya periksa dulu jadwal rapat pagi di ponsel.",
            "Sebelum mulai memasak, sebaiknya cuci semua sayuran segar hingga benar-benar bersih.",
            "Sebelum tidur malam, sebaiknya matikan lampu utama agar istirahat lebih nyenyak."
        ),
        correctAnswer = "Sebelum berwisata ke luar negeri, sebaiknya beli satu polis asuransi kesehatan terlebih dahulu.",
        audioToSpeak = "出国旅游前最好提前买一份医疗保险。"
    ),

    Exercise(
        id = "u133_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 起 车祸 幸好 没有 造成 人员 重伤 大家 都 松了口气",
        targetPinyin = "Nà qǐ chēhuò xìnghǎo méiyǒu zàochéng rényuán zhòngshāng dàjiā dōu sōnglekǒuqì",
        targetTranslation = "Kecelakaan lalu lintas itu untungnya tidak menimbulkan luka berat, semua orang merasa lega.",
        options = listOf(
            "Kecelakaan lalu lintas itu untungnya tidak menimbulkan luka berat, semua orang merasa lega.",
            "Pertandingan persahabatan itu berlangsung sangat seru hingga menit terakhir babak kedua.",
            "Pameran fotografi kota itu berhasil menarik ribuan pengunjung selama akhir pekan.",
            "Kereta malam menuju selatan itu tiba tepat waktu meski sempat turun hujan gerimis."
        ),
        correctAnswer = "Kecelakaan lalu lintas itu untungnya tidak menimbulkan luka berat, semua orang merasa lega.",
        audioToSpeak = "那起车祸幸好没有造成人员重伤大家都松了口气。"
    ),

    Exercise(
        id = "u133_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遵守 交通 规则 是 减少 车祸 发生 的 关键",
        targetPinyin = "Zūnshǒu jiāotōng guīzé shì jiǎnshǎo chēhuò fāshēng de guānjiàn",
        targetTranslation = "Mematuhi aturan lalu lintas adalah kunci untuk mengurangi terjadinya kecelakaan.",
        sentenceWithBlank = "Mematuhi aturan lalu lintas adalah kunci untuk mengurangi terjadinya ________.",
        options = listOf("kecelakaan", "asuransi", "syal", "luka"),
        correctAnswer = "kecelakaan",
        audioToSpeak = "遵守交通规则是减少车祸发生的关键。"
    ),

    Exercise(
        id = "u133_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi berjaga-jaga, lebih baik kita membawa payung lipat.",
        targetHanzi = "为了 保险 起见 我们 还是 带 把 伞 吧",
        targetPinyin = "Wèile bǎoxiǎn qǐjiàn wǒmen háishì dài bǎ sǎn ba",
        wordChips = listOf("为了:Wèile", "保险:bǎoxiǎn", "起见:qǐjiàn", "我们:wǒmen", "还是:háishì", "带:dài", "把:bǎ", "伞:sǎn", "吧:ba"),
        correctAnswer = "为了,保险,起见,我们,还是,带,把,伞,吧",
        illustrationRes = 0,
        audioToSpeak = "为了保险起见我们还是带把伞吧。"
    ),

    Exercise(
        id = "u133_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan bermain ponsel saat menyetir agar tidak terjadi kecelakaan.",
        targetHanzi = "开车 别 看 手机 以免 发生 车祸",
        targetPinyin = "Kāichē bié kàn shǒujī yǐmiǎn fāshēng chēhuò",
        wordChips = listOf("开车:Kāichē", "别:bié", "看:kàn", "手机:shǒujī", "以免:yǐmiǎn", "发生:fāshēng", "车祸:chēhuò"),
        correctAnswer = "开车,别,看,手机,以免,发生,车祸",
        audioToSpeak = "开车别看手机以免发生车祸。"
    )
)

val bab133Stage1Part2Exercises = listOf(
    Exercise(
        id = "u133_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "防",
        targetPinyin = "fáng",
        targetTranslation = "menjaga / menangkal",
        correctAnswer = "menjaga / menangkal",
        audioToSpeak = "防",
        pictureOptions = listOf(
            PictureOption("u133_s1_p2_q1_o_1", "menjaga / menangkal", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u133_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u133_s1_p2_q1_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u133_s1_p2_q1_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u133_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "防止",
        targetPinyin = "fángzhǐ",
        targetTranslation = "mencegah",
        correctAnswer = "mencegah",
        audioToSpeak = "防止",
        pictureOptions = listOf(
            PictureOption("u133_s1_p2_q2_o_1", "mencegah", "", R.drawable.art_med_healthy, true),
            PictureOption("u133_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s1_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u133_s1_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u133_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s1_p2_q3_1", "防", "fáng", "menangkal"),
            MatchPairItem("u133_s1_p2_q3_2", "防止", "fángzhǐ", "mencegah"),
            MatchPairItem("u133_s1_p2_q3_3", "措施", "cuòshī", "langkah / tindakan"),
            MatchPairItem("u133_s1_p2_q3_4", "保护", "bǎohù", "melindungi")
        )
    ),

    Exercise(
        id = "u133_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjaga / menangkal",
        sentenceWithBlank = "防 (________)",
        targetHanzi = "防",
        targetPinyin = "fáng",
        correctAnswer = "fang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "防"
    ),

    Exercise(
        id = "u133_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencegah",
        sentenceWithBlank = "防止 (________)",
        targetHanzi = "防止",
        targetPinyin = "fángzhǐ",
        correctAnswer = "fangzhi",
        keyboardKeys = listOf("f", "a", "n", "g", "z", "h", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "防止"
    ),

    Exercise(
        id = "u133_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 去 海边 玩 一定 要 涂 防晒霜 防 晒伤",
        targetPinyin = "Xiàtiān qù hǎibiān wán yídìng yào tú fángshàishuāng fáng shàishāng",
        targetTranslation = "Saat berlibur ke pantai di musim panas, wajib memakai tabir surya untuk menangkal kulit terbakar.",
        options = listOf(
            "Saat berlibur ke pantai di musim panas, wajib memakai tabir surya untuk menangkal kulit terbakar.",
            "Saat berkunjung ke museum sejarah, pengunjung dilarang menyentuh benda koleksi kuno.",
            "Saat memasak sup ayam hangat, tambahkan sedikit jahe agar aromanya semakin harum.",
            "Saat naik kereta cepat jarak jauh, jangan lupa membawa kartu identitas dan tiket."
        ),
        correctAnswer = "Saat berlibur ke pantai di musim panas, wajib memakai tabir surya untuk menangkal kulit terbakar.",
        audioToSpeak = "夏天去海边玩一定要涂防晒霜防晒伤。"
    ),

    Exercise(
        id = "u133_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨天 地面 很 滑 走路 要 小心 防止 摔倒",
        targetPinyin = "Yǔtiān dìmiàn hěn huá zǒulù yào xiǎoxīn fángzhǐ shuāidǎo",
        targetTranslation = "Saat hujan lantai sangat licin, berjalanlah dengan hati-hati untuk mencegah terpeleset.",
        options = listOf(
            "Saat hujan lantai sangat licin, berjalanlah dengan hati-hati untuk mencegah terpeleset.",
            "Saat musim semi tiba, bunga sakura di sepanjang jalan taman mulai bermekaran indah.",
            "Saat libur panjang sekolah, banyak keluarga memilih pulang kampung menemui kakek nenek.",
            "Saat rapat berlangsung, semua peserta diminta mematikan nada dering ponsel masing-masing."
        ),
        correctAnswer = "Saat hujan lantai sangat licin, berjalanlah dengan hati-hati untuk mencegah terpeleset.",
        audioToSpeak = "雨天地面很滑走路要小心防止摔倒。"
    ),

    Exercise(
        id = "u133_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 前 请 检查 门窗 和 燃气 防止 发生 意外",
        targetPinyin = "Chūmén qián qǐng jiǎnchá ménchuāng hé ránqì fángzhǐ fāshēng yìwài",
        targetTranslation = "Sebelum keluar rumah, harap periksa pintu, jendela, dan gas untuk mencegah kejadian tak terduga.",
        sentenceWithBlank = "Sebelum keluar rumah, harap periksa pintu, jendela, dan gas untuk ________ kejadian tak terduga.",
        options = listOf("mencegah", "menyelamatkan", "melukai", "membeli"),
        correctAnswer = "mencegah",
        audioToSpeak = "出门前请检查门窗和燃气防止发生意外。"
    ),

    Exercise(
        id = "u133_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pintu rumah ini dipasang kunci pengaman untuk mencegah pencurian.",
        targetHanzi = "这 扇 门 装 了 防盗 锁",
        targetPinyin = "Zhè shàn mén zhuāng le fángdào suǒ",
        wordChips = listOf("这:Zhè", "扇:shàn", "门:mén", "装:zhuāng", "了:le", "防盗:fángdào", "锁:suǒ"),
        correctAnswer = "这,扇,门,装,了,防盗,锁",
        illustrationRes = 0,
        audioToSpeak = "这扇门装了防盗锁。"
    ),

    Exercise(
        id = "u133_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus rajin mencuci tangan untuk mencegah penularan kuman.",
        targetHanzi = "勤 洗手 可以 有效 防止 细菌 传播",
        targetPinyin = "Qín xǐshǒu kěyǐ yǒuxiào fángzhǐ xìjūn chuánbō",
        wordChips = listOf("勤:Qín", "洗手:xǐshǒu", "可以:kěyǐ", "有效:yǒuxiào", "防止:fángzhǐ", "细菌:xìjūn", "传播:chuánbō"),
        correctAnswer = "勤,洗手,可以,有效,防止,细菌,传播",
        audioToSpeak = "勤洗手可以有效防止细菌传播。"
    )
)
