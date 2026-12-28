package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 272 - Stage 7: Meluncur & Tertinggal Benda
 * Kosakata: 滑行 (huáxíng), 落 (là)
 */

val bab272Stage7Part1Exercises = listOf(
    Exercise(
        id = "u272_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑行",
        targetPinyin = "huáxíng",
        targetTranslation = "meluncur di landasan/es",
        correctAnswer = "meluncur di landasan/es",
        audioToSpeak = "滑行",
        pictureOptions = listOf(
            PictureOption("u272_s7_p1_p1_1", "meluncur di landasan/es", "", R.drawable.art_sport_running, true),
            PictureOption("u272_s7_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u272_s7_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u272_s7_p1_p1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u272_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "落",
        targetPinyin = "là",
        targetTranslation = "tertinggal / lupa bawa",
        correctAnswer = "tertinggal / lupa bawa",
        audioToSpeak = "落",
        pictureOptions = listOf(
            PictureOption("u272_s7_p1_p2_1", "tertinggal / lupa bawa", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u272_s7_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u272_s7_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u272_s7_p1_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u272_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s7_p1_q3_1", "滑行", "huáxíng", "meluncur di landasan/es"),
            MatchPairItem("u272_s7_p1_q3_2", "落", "là", "tertinggal / lupa bawa"),
            MatchPairItem("u272_s7_p1_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s7_p1_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meluncur di landasan/es",
        sentenceWithBlank = "滑行 (________)",
        targetHanzi = "滑行",
        targetPinyin = "huáxíng",
        correctAnswer = "huaxing",
        keyboardKeys = listOf("h", "u", "a", "x", "i", "n", "g", "e", "o", "b", "d", "j"),
        audioToSpeak = "滑行"
    ),
    Exercise(
        id = "u272_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertinggal / lupa bawa",
        sentenceWithBlank = "落 (________)",
        targetHanzi = "落",
        targetPinyin = "là",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "落"
    ),
    Exercise(
        id = "u272_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞机 正在 跑道 上 缓缓 滑行 准备 起飞",
        targetPinyin = "Fēijī zhèngzài pǎodào shàng huǎnhuǎn huáxíng zhǔnbèi qǐfēi",
        targetTranslation = "Pesawat sedang meluncur pelan di landasan bersiap lepas landas.",
        options = listOf(
            "Pesawat sedang meluncur pelan di landasan bersiap lepas landas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesawat sedang meluncur pelan di landasan bersiap lepas landas.",
        audioToSpeak = "飞机正在跑道上缓缓滑行准备起飞。"
    ),
    Exercise(
        id = "u272_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "糟糕 我把 手机 充电器 落在 酒店 里 了",
        targetPinyin = "Zāogāo wǒbǎ shǒujī chōngdiànqì làzài jiǔdiàn lǐ le",
        targetTranslation = "Waduh, saya kelupaan meninggalkan pengisi daya ponsel di hotel.",
        options = listOf(
            "Waduh, saya kelupaan meninggalkan pengisi daya ponsel di hotel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waduh, saya kelupaan meninggalkan pengisi daya ponsel di hotel.",
        audioToSpeak = "糟糕我把手机充电器落在酒店里了。"
    ),
    Exercise(
        id = "u272_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "飞机 正在 跑道 上 缓缓 滑行 准备 起飞",
        targetPinyin = "Fēijī zhèngzài pǎodào shàng huǎnhuǎn huáxíng zhǔnbèi qǐfēi",
        targetTranslation = "Pesawat sedang meluncur pelan di landasan bersiap lepas landas.",
        sentenceWithBlank = "Pesawat sedang meluncur pelan di landasan bersiap lepas landas. (arti 滑行 = ________)",
        options = listOf("meluncur di landasan", "memulai", "membuka babak baru", "merintis"),
        correctAnswer = "meluncur di landasan",
        audioToSpeak = "飞机正在跑道上缓缓滑行准备起飞。"
    ),
    Exercise(
        id = "u272_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesawat sedang meluncur pelan di landasan bersiap lepas landas.",
        targetHanzi = "飞机 正在 跑道 上 缓缓 滑行 准备 起飞",
        targetPinyin = "Fēijī zhèngzài pǎodào shàng huǎnhuǎn huáxíng zhǔnbèi qǐfēi",
        wordChips = listOf("飞机:Fēijī", "正在:zhèngzài", "跑道:pǎodào", "上:shàng", "缓缓:huǎnhuǎn", "滑行:huáxíng", "准备:zhǔnbèi", "起飞:qǐfēi"),
        correctAnswer = "飞机,正在,跑道,上,缓缓,滑行,准备,起飞",
        illustrationRes = 0,
        audioToSpeak = "飞机正在跑道上缓缓滑行准备起飞。"
    ),
    Exercise(
        id = "u272_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Waduh, saya kelupaan meninggalkan pengisi daya ponsel di hotel.",
        targetHanzi = "糟糕 我把 手机 充电器 落在 酒店 里 了",
        targetPinyin = "Zāogāo wǒbǎ shǒujī chōngdiànqì làzài jiǔdiàn lǐ le",
        wordChips = listOf("糟糕:Zāogāo", "我把:wǒbǎ", "手机:shǒujī", "充电器:chōngdiànqì", "落在:làzài", "酒店:jiǔdiàn", "里:lǐ", "了:le"),
        correctAnswer = "糟糕,我把,手机,充电器,落在,酒店,里,了",
        audioToSpeak = "糟糕我把手机充电器落在酒店里了。"
    )
)

val bab272Stage7Part2Exercises = listOf(
    Exercise(
        id = "u272_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑行",
        targetPinyin = "huáxíng",
        targetTranslation = "meluncur di landasan/es",
        correctAnswer = "meluncur di landasan/es",
        audioToSpeak = "滑行",
        pictureOptions = listOf(
            PictureOption("u272_s7_p2_p1_1", "meluncur di landasan/es", "", R.drawable.art_sport_running, true),
            PictureOption("u272_s7_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u272_s7_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u272_s7_p2_p1_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u272_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "落",
        targetPinyin = "là",
        targetTranslation = "tertinggal / lupa bawa",
        correctAnswer = "tertinggal / lupa bawa",
        audioToSpeak = "落",
        pictureOptions = listOf(
            PictureOption("u272_s7_p2_p2_1", "tertinggal / lupa bawa", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u272_s7_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u272_s7_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u272_s7_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u272_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s7_p2_q3_1", "滑行", "huáxíng", "meluncur di landasan/es"),
            MatchPairItem("u272_s7_p2_q3_2", "落", "là", "tertinggal / lupa bawa"),
            MatchPairItem("u272_s7_p2_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s7_p2_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meluncur di landasan/es",
        sentenceWithBlank = "滑行 (________)",
        targetHanzi = "滑行",
        targetPinyin = "huáxíng",
        correctAnswer = "huaxing",
        keyboardKeys = listOf("h", "u", "a", "x", "i", "n", "g", "e", "o", "b", "d", "j"),
        audioToSpeak = "滑行"
    ),
    Exercise(
        id = "u272_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertinggal / lupa bawa",
        sentenceWithBlank = "落 (________)",
        targetHanzi = "落",
        targetPinyin = "là",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "落"
    ),
    Exercise(
        id = "u272_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下车 前请 检查 座位 别把 东西 落 下",
        targetPinyin = "Xiàchē qiánqǐng jiǎnchá zuòwèi biébǎ dōngxi là xià",
        targetTranslation = "Sebelum turun kendaraan periksa kursi agar tidak ada barang tertinggal.",
        options = listOf(
            "Sebelum turun kendaraan periksa kursi agar tidak ada barang tertinggal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum turun kendaraan periksa kursi agar tidak ada barang tertinggal.",
        audioToSpeak = "下车前请检查座位别把东西落下。"
    ),
    Exercise(
        id = "u272_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他在 雪道 上 轻松 滑行 动作 非常 潇洒",
        targetPinyin = "Tāzài xuědào shàng qīngsōng huáxíng dòngzuò fēicháng xiāosǎ",
        targetTranslation = "Dia meluncur santai di lintasan salju dengan gerakan sangat luwes.",
        options = listOf(
            "Dia meluncur santai di lintasan salju dengan gerakan sangat luwes.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia meluncur santai di lintasan salju dengan gerakan sangat luwes.",
        audioToSpeak = "他在雪道上轻松滑行动作非常潇洒。"
    ),
    Exercise(
        id = "u272_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下车 前请 检查 座位 别把 东西 落 下",
        targetPinyin = "Xiàchē qiánqǐng jiǎnchá zuòwèi biébǎ dōngxi là xià",
        targetTranslation = "Sebelum turun kendaraan periksa kursi agar tidak ada barang tertinggal.",
        sentenceWithBlank = "Sebelum turun kendaraan periksa kursi agar tidak ada barang tertinggal. (arti 滑行 = ________)",
        options = listOf("meluncur di landasan", "memulai", "membuka babak baru", "merintis"),
        correctAnswer = "meluncur di landasan",
        audioToSpeak = "下车前请检查座位别把东西落下。"
    ),
    Exercise(
        id = "u272_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum turun kendaraan periksa kursi agar tidak ada barang tertinggal.",
        targetHanzi = "下车 前请 检查 座位 别把 东西 落 下",
        targetPinyin = "Xiàchē qiánqǐng jiǎnchá zuòwèi biébǎ dōngxi là xià",
        wordChips = listOf("下车:Xiàchē", "前请:qiánqǐng", "检查:jiǎnchá", "座位:zuòwèi", "别把:biébǎ", "东西:dōngxi", "落:là", "下:xià"),
        correctAnswer = "下车,前请,检查,座位,别把,东西,落,下",
        illustrationRes = 0,
        audioToSpeak = "下车前请检查座位别把东西落下。"
    ),
    Exercise(
        id = "u272_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia meluncur santai di lintasan salju dengan gerakan sangat luwes.",
        targetHanzi = "他在 雪道 上 轻松 滑行 动作 非常 潇洒",
        targetPinyin = "Tāzài xuědào shàng qīngsōng huáxíng dòngzuò fēicháng xiāosǎ",
        wordChips = listOf("他在:Tāzài", "雪道:xuědào", "上:shàng", "轻松:qīngsōng", "滑行:huáxíng", "动作:dòngzuò", "非常:fēicháng", "潇洒:xiāosǎ"),
        correctAnswer = "他在,雪道,上,轻松,滑行,动作,非常,潇洒",
        audioToSpeak = "他在雪道上轻松滑行动作非常潇洒。"
    )
)
