package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab38Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (检票 -> periksa tiket)
    Exercise(
        id = "u38_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检票",
        targetPinyin = "jiǎnpiào",
        targetTranslation = "periksa tiket",
        correctAnswer = "periksa tiket",
        audioToSpeak = "检票",
        pictureOptions = listOf(
            PictureOption("u38_s5_p1_opt1", "periksa tiket", "", R.drawable.art_trans_train_station, true),
            PictureOption("u38_s5_p1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u38_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u38_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tolong antre ke gerbang tiket untuk periksa tiket.)
    Exercise(
        id = "u38_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong antre ke pintu tiket untuk memeriksa tiket.",
        targetHanzi = "请 大家 排队 到 检票口 检票 。",
        targetPinyin = "Qǐng dàjiā páiduì dào jiǎnpiàokǒu jiǎnpiào .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "排队:páiduì", "到:dào", "检票口:jiǎnpiàokǒu", "检票:jiǎnpiào", "。:."),
        correctAnswer = "请,大家,排队,到,检票口,检票,。",
        audioToSpeak = "请前往一号检票口排队刷身份证检票进站。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Periksa Tiket & Delay)
    Exercise(
        id = "u38_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p1_m1", "检票", "jiǎnpiào", "memeriksa tiket"),
            MatchPairItem("u38_s5_p1_m2", "晚点", "wǎndiǎn", "delay / terlambat"),
            MatchPairItem("u38_s5_p1_m3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u38_s5_p1_m4", "排队", "páiduì", "mengantre")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (periksa tiket -> jiǎnpiào)
    Exercise(
        id = "u38_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa tiket",
        sentenceWithBlank = "检票 (________)",
        targetHanzi = "检票",
        targetPinyin = "jiǎnpiào",
        correctAnswer = "jianpiao",
        keyboardKeys = listOf("j", "i", "a", "n", "p", "o", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "检票"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena alasan cuaca, kereta mengalami delay.",
        targetHanzi = "因为 天气 原因 ， 列车 晚点 了 。",
        targetPinyin = "Yīnwèi tiānqì yuányīn , lièchē wǎndiǎn le .",
        wordChips = listOf("因为:yīnwèi", "天气:tiānqì", "原因:yuányīn", "，:,", "列车:lièchē", "晚点:wǎndiǎn", "了:le", "。:."),
        correctAnswer = "因为,天气,原因,，,列车,晚点,了,。",
        illustrationRes = 0,
        audioToSpeak = "因为天气原因，列车晚点了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 火车 准时 ， 没有 晚点 。",
        targetPinyin = "Wǒmen de huǒchē zhǔnshí , méiyǒu wǎndiǎn .",
        targetTranslation = "Kereta api kami tepat waktu, tidak delay.",
        correctAnswer = "Wǒmen de huǒchē zhǔnshí , méiyǒu wǎndiǎn .\n我们 的 火车 准时 ， 没有 晚点 。",
        options = listOf(
            "Wǒmen de huǒchē zhǔnshí , méiyǒu wǎndiǎn .\n我们 的 火车 准时 ， 没有 晚点 。",
            "Wǒmen de hángbān zhǔnshí , méiyǒu yánwù .\n我们 的 航班 准时 ， 没有 延误 。",
            "Wǒmen de kèchē zhǔndiǎn , méiyǒu chíyán .\n我们 的 客车 准点 ， 没有 迟延 。"
        ),
        audioToSpeak = "我们的火车准时，没有晚点。"
    ),

    // 7. Soal 7: Pilihan Gambar (晚点 -> delay)
    Exercise(
        id = "u38_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚点",
        targetPinyin = "wǎndiǎn",
        targetTranslation = "delay / terlambat",
        correctAnswer = "delay / terlambat",
        audioToSpeak = "晚点",
        pictureOptions = listOf(
            PictureOption("u38_s5_p1_opt7_1", "delay / terlambat", "", R.drawable.art_trans_train, true),
            PictureOption("u38_s5_p1_opt7_2", "pesawat", "", R.drawable.ic_tour_airplane_fly, false),
            PictureOption("u38_s5_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s5_p1_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (delay -> wǎndiǎn)
    Exercise(
        id = "u38_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "delay / terlambat",
        sentenceWithBlank = "晚点 (________)",
        targetHanzi = "晚点",
        targetPinyin = "wǎndiǎn",
        correctAnswer = "wandian",
        keyboardKeys = listOf("w", "a", "n", "d", "i", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "晚点"
    ),

    // 9. Soal 9: Susun Kalimat (Pengumuman beri tahu kereta mulai cek tiket.)
    Exercise(
        id = "u38_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siaran pengumuman memberi tahu kereta mulai memeriksa tiket.",
        targetHanzi = "广播 提示 这 趟 车 开始 检票 。",
        targetPinyin = "Guǎngbō tísì zhè tàng chē kāishǐ jiǎnpiào .",
        wordChips = listOf("广播:guǎngbō", "提示:tísì", "这:zhè", "趟:tàng", "车:chē", "开始:kāishǐ", "检票:jiǎnpiào", "。:."),
        correctAnswer = "广播,提示,这,趟,车,开始,检票,。",
        audioToSpeak = "广播提示这趟车开始检票。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tiket & Keterlambatan)
    Exercise(
        id = "u38_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p1_m10_1", "检票", "jiǎnpiào", "periksa tiket"),
            MatchPairItem("u38_s5_p1_m10_2", "晚点", "wǎndiǎn", "delay"),
            MatchPairItem("u38_s5_p1_m3", "准时", "zhǔnshí", "tepat waktu"),
            MatchPairItem("u38_s5_p1_m4", "广播", "guǎngbō", "pengumuman")
        )
    )
)

val bab38Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (方向 -> arah / haluan)
    Exercise(
        id = "u38_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方向",
        targetPinyin = "fāngxiàng",
        targetTranslation = "arah / haluan",
        correctAnswer = "arah / haluan",
        audioToSpeak = "方向",
        pictureOptions = listOf(
            PictureOption("u38_s5_p2_opt1", "arah / haluan", "", R.drawable.art_pos_front, true),
            PictureOption("u38_s2_p2_opt2", "belok", "", R.drawable.ic_pos_arrive, false),
            PictureOption("u38_s5_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u38_s5_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Keluar stasiun MRT terus jalan ke depan.)
    Exercise(
        id = "u38_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluar dari pintu MRT terus berjalan ke arah depan.",
        targetHanzi = "出 地铁口 一直 向 前 走 。",
        targetPinyin = "Chū dìtiěkǒu yìzhí xiàng qián zǒu .",
        wordChips = listOf("出:chū", "地铁口:dìtiěkǒu", "一直:yìzhí", "向:xiàng", "前:qián", "走:zǒu", "。:."),
        correctAnswer = "出,地铁口,一直,向,前,走,。",
        audioToSpeak = "出了地铁出口一直向前走。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Arah & Ke Depan)
    Exercise(
        id = "u38_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p2_m1", "方向", "fāngxiàng", "arah / haluan"),
            MatchPairItem("u38_s5_p2_m2", "向", "xiàng", "menuju / ke arah"),
            MatchPairItem("u38_s5_p2_m3", "向前", "xiàngqián", "maju ke depan"),
            MatchPairItem("u38_s5_p2_m4", "向右", "xiàngyòu", "ke arah kanan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (arah -> fāngxiàng)
    Exercise(
        id = "u38_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah / haluan",
        sentenceWithBlank = "方向 (________)",
        targetHanzi = "方向",
        targetPinyin = "fāngxiàng",
        correctAnswer = "fangxiang",
        keyboardKeys = listOf("f", "a", "n", "g", "x", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "方向"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam hutan kehilangan arah untuk maju.",
        targetHanzi = "在 森林 里 迷失 了 前进 方向 。",
        targetPinyin = "Zài sēnlín lǐ míshī le qiánjìn fāngxiàng .",
        wordChips = listOf("在:zài", "森林:sēnlín", "里:lǐ", "迷失:míshī", "了:le", "前进:qiánjìn", "方向:fāngxiàng", "。:."),
        correctAnswer = "在,森林,里,迷失,了,前进,方向,。",
        illustrationRes = 0,
        audioToSpeak = "我们在森林里迷失了前进的方向。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 前面 的 路口 向 右 转 。",
        targetPinyin = "Zài qiánmiàn de lùkǒu xiàng yòu zhuǎn .",
        targetTranslation = "Di persimpangan depan beloklah ke arah kanan.",
        correctAnswer = "Zài qiánmiàn de lùkǒu xiàng yòu zhuǎn .\n在 前面 的 路口 向 右 转 。",
        options = listOf(
            "Zài qiánmiàn de lùkǒu xiàng yòu zhuǎn .\n在 前面 的 路口 向 右 转 。",
            "Zài qiánmiàn de hóng-lǜdēng xiàng zuǒ zhuǎn .\n在 前面 的 红绿灯 向 左 转 。",
            "Zài qiánmiàn de shízìlùkǒu wǎng qián zǒu .\n在 前面 的 十字路口 往 前 走 。"
        ),
        audioToSpeak = "在前面的路口向右转。"
    ),

    // 7. Soal 7: Pilihan Gambar (向 -> menuju / ke arah)
    Exercise(
        id = "u38_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向",
        targetPinyin = "xiàng",
        targetTranslation = "menuju / ke arah",
        correctAnswer = "menuju / ke arah",
        audioToSpeak = "向",
        pictureOptions = listOf(
            PictureOption("u38_s5_p2_opt7_1", "menuju / ke arah", "", R.drawable.art_pos_front, true),
            PictureOption("u38_s5_p2_opt7_2", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s5_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u38_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (ke arah -> xiàng)
    Exercise(
        id = "u38_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke arah / menuju",
        sentenceWithBlank = "向 (________)",
        targetHanzi = "向",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "向"
    ),

    // 9. Soal 9: Susun Kalimat (Mobil itu melaju ke arah timur.)
    Exercise(
        id = "u38_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil itu melaju ke arah timur.",
        targetHanzi = "那 辆 汽车 向 东 边 开去 。",
        targetPinyin = "Nà liàng qìchē xiàng dōng bian kāiqù .",
        wordChips = listOf("那:nà", "辆:liàng", "汽车:qìchē", "向:xiàng", "东:dōng", "边:bian", "开去:kāiqù", "。:."),
        correctAnswer = "那,辆,汽车,向,东,边,开去,。",
        audioToSpeak = "那辆汽车向东边开去。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Transportasi Bab 38)
    Exercise(
        id = "u38_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p2_m10_1", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s5_p2_m10_2", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u38_s5_p2_m3", "红绿灯", "hóng-lǜdēng", "lampu lalu lintas"),
            MatchPairItem("u38_s5_p2_m4", "方向", "fāngxiàng", "arah")
        )
    )
)
