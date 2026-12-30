package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 249 - Stage 4: Menyalin, Naik Kendaraan & Melangkah
 * Kosakata: 抄 (chāo), 乘 (chéng), 迈 (mài)
 */

val bab249Stage4Part1Exercises = listOf(
    Exercise(
        id = "u249_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我把老师写的重点句子抄在笔记本上",
        targetPinyin = "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng",
        targetTranslation = "Saya menyalin kalimat penting dari guru ke buku catatan.",
        dialogueSpeakerText = "明天早上我乘高铁去上海出差",
        dialogueSpeakerPinyin = "Míngtiān zǎoshang wǒ chéng gāotiě qù Shànghǎi chūchāi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("笔记本:bǐjìběn", "重点:zhòngdiǎn", "句子:jùzi", "我把:Wǒbǎ", "上:shàng", "抄在:chāozài", "写的:xiěde", "老师:lǎoshī"),
        correctAnswer = "我把,老师,写的,重点,句子,抄在,笔记本,上",
        audioToSpeak = "我把老师写的重点句子抄在笔记本上。"
    ),
    Exercise(
        id = "u249_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天早上我乘高铁去上海出差",
        targetPinyin = "Míngtiān zǎoshang wǒ chéng gāotiě qù Shànghǎi chūchāi",
        targetTranslation = "Besok pagi saya naik kereta cepat ke Shanghai untuk dinas.",
        dialogueSpeakerText = "我把老师写的重点句子抄在笔记本上",
        dialogueSpeakerPinyin = "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "乘:chéng", "明天:Míngtiān", "我:wǒ", "上海:Shànghǎi", "出差:chūchāi", "早上:zǎoshang", "高铁:gāotiě"),
        correctAnswer = "明天,早上,我,乘,高铁,去,上海,出差",
        audioToSpeak = "明天早上我乘高铁去上海出差。"
    ),
    Exercise(
        id = "u249_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我把老师写的重点句子抄在笔记本上",
        targetPinyin = "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng",
        targetTranslation = "Saya menyalin kalimat penting dari guru ke buku catatan.",
        sentenceWithBlank = "____ 老师 写的 重点 句子 抄在 笔记本 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我把:Wǒbǎ", "上:shàng", "笔记本:bǐjìběn", "重点:zhòngdiǎn"),
        correctAnswer = "我把,上",
        audioToSpeak = "我把老师写的重点句子抄在笔记本上。"
    ),
    Exercise(
        id = "u249_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天早上我乘高铁去上海出差",
        targetPinyin = "Míngtiān zǎoshang wǒ chéng gāotiě qù Shànghǎi chūchāi",
        targetTranslation = "Besok pagi saya naik kereta cepat ke Shanghai untuk dinas.",
        sentenceWithBlank = "____ 早上 我 乘 高铁 去 上海 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "出差:chūchāi", "去:qù", "乘:chéng"),
        correctAnswer = "明天,出差",
        audioToSpeak = "明天早上我乘高铁去上海出差。"
    ),
    Exercise(
        id = "u249_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抄",
        targetPinyin = "chāo",
        targetTranslation = "menyalin catatan",
        correctAnswer = "menyalin catatan",
        audioToSpeak = "抄",
        pictureOptions = listOf(
            PictureOption("u249_s4_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u249_s4_p1_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u249_s4_p1_p1_1", "menyalin catatan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u249_s4_p1_p1_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u249_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        targetTranslation = "naik kendaraan",
        correctAnswer = "naik kendaraan",
        audioToSpeak = "乘",
        pictureOptions = listOf(
            PictureOption("u249_s4_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u249_s4_p1_p2_1", "naik kendaraan", "", R.drawable.art_pos_up, true),
            PictureOption("u249_s4_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u249_s4_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u249_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s4_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u249_s4_p1_q3_pc1_opt3", "diplomasi", "", R.drawable.art_pos_out, true),
            PictureOption("u249_s4_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u249_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u249_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s4_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u249_s4_p1_q3_pc2_opt4", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s4_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u249_s4_p1_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u249_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s4_p1_q3_1", "抄", "chāo", "menyalin catatan"),
            MatchPairItem("u249_s4_p1_q3_2", "乘", "chéng", "naik kendaraan"),
            MatchPairItem("u249_s4_p1_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s4_p1_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalin catatan",
        sentenceWithBlank = "抄 (________)",
        targetHanzi = "抄",
        targetPinyin = "chāo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "抄"
    ),
    Exercise(
        id = "u249_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik kendaraan",
        sentenceWithBlank = "乘 (________)",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "乘"
    ),
    Exercise(
        id = "u249_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我把 老师 写的 重点 句子 抄在 笔记本 上",
        targetPinyin = "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng",
        targetTranslation = "Saya menyalin kalimat penting dari guru ke buku catatan.",
        options = listOf(
            "Saya menyalin kalimat penting dari guru ke buku catatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menyalin kalimat penting dari guru ke buku catatan.",
        audioToSpeak = "我把老师写的重点句子抄在笔记本上。"
    ),
    Exercise(
        id = "u249_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 早上 我 乘 高铁 去 上海 出差",
        targetPinyin = "Míngtiān zǎoshang wǒ chéng gāotiě qù Shànghǎi chūchāi",
        targetTranslation = "Besok pagi saya naik kereta cepat ke Shanghai untuk dinas.",
        options = listOf(
            "Besok pagi saya naik kereta cepat ke Shanghai untuk dinas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok pagi saya naik kereta cepat ke Shanghai untuk dinas.",
        audioToSpeak = "明天早上我乘高铁去上海出差。"
    ),
    Exercise(
        id = "u249_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我把 老师 写的 重点 句子 抄在 笔记本 上",
        targetPinyin = "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng",
        targetTranslation = "Saya menyalin kalimat penting dari guru ke buku catatan.",
        sentenceWithBlank = "Arti dari 「抄」 adalah ________.",
        options = listOf("menyalin catatan", "interaksi sosial", "diplomasi", "dalam dan luar negeri"),
        correctAnswer = "menyalin catatan",
        audioToSpeak = "我把老师写的重点句子抄在笔记本上。"
    ),
    Exercise(
        id = "u249_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menyalin kalimat penting dari guru ke buku catatan.",
        targetHanzi = "我把 老师 写的 重点 句子 抄在 笔记本 上",
        targetPinyin = "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng",
        wordChips = listOf("笔记本:bǐjìběn", "重点:zhòngdiǎn", "句子:jùzi", "我把:Wǒbǎ", "上:shàng", "抄在:chāozài", "写的:xiěde", "老师:lǎoshī"),
        correctAnswer = "我把,老师,写的,重点,句子,抄在,笔记本,上",
        illustrationRes = 0,
        audioToSpeak = "我把老师写的重点句子抄在笔记本上。"
    ),
    Exercise(
        id = "u249_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok pagi saya naik kereta cepat ke Shanghai untuk dinas.",
        targetHanzi = "明天 早上 我 乘 高铁 去 上海 出差",
        targetPinyin = "Míngtiān zǎoshang wǒ chéng gāotiě qù Shànghǎi chūchāi",
        wordChips = listOf("去:qù", "乘:chéng", "明天:Míngtiān", "我:wǒ", "上海:Shànghǎi", "出差:chūchāi", "早上:zǎoshang", "高铁:gāotiě"),
        correctAnswer = "明天,早上,我,乘,高铁,去,上海,出差",
        audioToSpeak = "明天早上我乘高铁去上海出差。"
    )
)

val bab249Stage4Part2Exercises = listOf(
    Exercise(
        id = "u249_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        targetTranslation = "naik kendaraan",
        correctAnswer = "naik kendaraan",
        audioToSpeak = "乘",
        pictureOptions = listOf(
            PictureOption("u249_s4_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u249_s4_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u249_s4_p2_p1_1", "naik kendaraan", "", R.drawable.art_pos_up, true),
            PictureOption("u249_s4_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u249_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迈",
        targetPinyin = "mài",
        targetTranslation = "melangkah",
        correctAnswer = "melangkah",
        audioToSpeak = "迈",
        pictureOptions = listOf(
            PictureOption("u249_s4_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u249_s4_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u249_s4_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u249_s4_p2_p2_1", "melangkah", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u249_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s4_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u249_s4_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u249_s4_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u249_s4_p2_q3_pc1_opt4", "diplomasi", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u249_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s4_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u249_s4_p2_q3_pc2_opt4", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s4_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u249_s4_p2_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u249_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s4_p2_q3_1", "乘", "chéng", "naik kendaraan"),
            MatchPairItem("u249_s4_p2_q3_2", "迈", "mài", "melangkah"),
            MatchPairItem("u249_s4_p2_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s4_p2_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik kendaraan",
        sentenceWithBlank = "乘 (________)",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "乘"
    ),
    Exercise(
        id = "u249_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melangkah",
        sentenceWithBlank = "迈 (________)",
        targetHanzi = "迈",
        targetPinyin = "mài",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "迈"
    ),
    Exercise(
        id = "u249_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 勇敢地 迈 出了 创业 的 第一步",
        targetPinyin = "Tā yǒnggǎnde mài chūle chuàngyè de dìyībù",
        targetTranslation = "Dia dengan berani melangkahkan langkah pertama berwirausaha.",
        options = listOf(
            "Dia dengan berani melangkahkan langkah pertama berwirausaha.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia dengan berani melangkahkan langkah pertama berwirausaha.",
        audioToSpeak = "他勇敢地迈出了创业的第一步。"
    ),
    Exercise(
        id = "u249_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下班 高峰期 乘 地铁 比 开车 更 省时间",
        targetPinyin = "Xiàbān gāofēngqī chéng dìtiě bǐ kāichē gèng shěngshíjiān",
        targetTranslation = "Saat jam pulang kerja, naik MRT lebih hemat waktu daripada menyetir.",
        options = listOf(
            "Saat jam pulang kerja, naik MRT lebih hemat waktu daripada menyetir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat jam pulang kerja, naik MRT lebih hemat waktu daripada menyetir.",
        audioToSpeak = "下班高峰期乘地铁比开车更省时间。"
    ),
    Exercise(
        id = "u249_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 勇敢地 迈 出了 创业 的 第一步",
        targetPinyin = "Tā yǒnggǎnde mài chūle chuàngyè de dìyībù",
        targetTranslation = "Dia dengan berani melangkahkan langkah pertama berwirausaha.",
        sentenceWithBlank = "Arti dari 「乘」 adalah ________.",
        options = listOf("diplomasi", "dalam dan luar negeri", "naik kendaraan", "interaksi sosial"),
        correctAnswer = "naik kendaraan",
        audioToSpeak = "他勇敢地迈出了创业的第一步。"
    ),
    Exercise(
        id = "u249_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dengan berani melangkahkan langkah pertama berwirausaha.",
        targetHanzi = "他 勇敢地 迈 出了 创业 的 第一步",
        targetPinyin = "Tā yǒnggǎnde mài chūle chuàngyè de dìyībù",
        wordChips = listOf("创业:chuàngyè", "他:Tā", "迈:mài", "勇敢地:yǒnggǎnde", "的:de", "第一步:dìyībù", "出了:chūle"),
        correctAnswer = "他,勇敢地,迈,出了,创业,的,第一步",
        illustrationRes = 0,
        audioToSpeak = "他勇敢地迈出了创业的第一步。"
    ),
    Exercise(
        id = "u249_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat jam pulang kerja, naik MRT lebih hemat waktu daripada menyetir.",
        targetHanzi = "下班 高峰期 乘 地铁 比 开车 更 省时间",
        targetPinyin = "Xiàbān gāofēngqī chéng dìtiě bǐ kāichē gèng shěngshíjiān",
        wordChips = listOf("下班:Xiàbān", "乘:chéng", "地铁:dìtiě", "高峰期:gāofēngqī", "省时间:shěngshíjiān", "更:gèng", "开车:kāichē", "比:bǐ"),
        correctAnswer = "下班,高峰期,乘,地铁,比,开车,更,省时间",
        audioToSpeak = "下班高峰期乘地铁比开车更省时间。"
    )
)
