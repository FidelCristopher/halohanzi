package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 235 - Stage 4: Daerah Asal, Memanfaatkan & Kembali
 * Kosakata: 产地 (chǎndì), 趁 (chèn), 归 (guī)
 */

val bab235Stage4Part1Exercises = listOf(
    Exercise(
        id = "u235_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "买水果时我喜欢看看产地",
        targetPinyin = "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì",
        targetTranslation = "Saat membeli buah, saya suka melihat daerah asal produksinya.",
        dialogueSpeakerText = "趁今天天气好我们去公园散步吧",
        dialogueSpeakerPinyin = "Chèn jīntiān tiānqìhǎo wǒmen qù gōngyuán sànbù ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "水果:shuǐguǒ", "看看:kànkan", "买:Mǎi", "时:shí", "喜欢:xǐhuan", "产地:chǎndì"),
        correctAnswer = "买,水果,时,我,喜欢,看看,产地",
        audioToSpeak = "买水果时我喜欢看看产地。"
    ),
    Exercise(
        id = "u235_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "趁今天天气好我们去公园散步吧",
        targetPinyin = "Chèn jīntiān tiānqìhǎo wǒmen qù gōngyuán sànbù ba",
        targetTranslation = "Mumpung cuaca hari ini cerah, ayo kita jalan santai di taman.",
        dialogueSpeakerText = "买水果时我喜欢看看产地",
        dialogueSpeakerPinyin = "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("天气好:tiānqìhǎo", "今天:jīntiān", "趁:Chèn", "公园:gōngyuán", "散步:sànbù", "去:qù", "吧:ba", "我们:wǒmen"),
        correctAnswer = "趁,今天,天气好,我们,去,公园,散步,吧",
        audioToSpeak = "趁今天天气好我们去公园散步吧。"
    ),
    Exercise(
        id = "u235_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "买水果时我喜欢看看产地",
        targetPinyin = "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì",
        targetTranslation = "Saat membeli buah, saya suka melihat daerah asal produksinya.",
        sentenceWithBlank = "____ 水果 时 我 喜欢 看看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("买:Mǎi", "产地:chǎndì", "我:wǒ", "水果:shuǐguǒ"),
        correctAnswer = "买,产地",
        audioToSpeak = "买水果时我喜欢看看产地。"
    ),
    Exercise(
        id = "u235_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "趁今天天气好我们去公园散步吧",
        targetPinyin = "Chèn jīntiān tiānqìhǎo wǒmen qù gōngyuán sànbù ba",
        targetTranslation = "Mumpung cuaca hari ini cerah, ayo kita jalan santai di taman.",
        sentenceWithBlank = "____ 今天 天气好 我们 去 公园 散步 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("趁:Chèn", "吧:ba", "天气好:tiānqìhǎo", "今天:jīntiān"),
        correctAnswer = "趁,吧",
        audioToSpeak = "趁今天天气好我们去公园散步吧。"
    ),
    Exercise(
        id = "u235_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产地",
        targetPinyin = "chǎndì",
        targetTranslation = "daerah asal produksi",
        correctAnswer = "daerah asal produksi",
        audioToSpeak = "产地",
        pictureOptions = listOf(
            PictureOption("u235_s4_p1_p1_1", "daerah asal produksi", "", R.drawable.art_city_plaza, true),
            PictureOption("u235_s4_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u235_s4_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u235_s4_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u235_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趁",
        targetPinyin = "chèn",
        targetTranslation = "mumpung / memanfaatkan",
        correctAnswer = "mumpung / memanfaatkan",
        audioToSpeak = "趁",
        pictureOptions = listOf(
            PictureOption("u235_s4_p1_p2_1", "mumpung / memanfaatkan", "", R.drawable.art_tour_travel, true),
            PictureOption("u235_s4_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u235_s4_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u235_s4_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u235_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s4_p1_q3_pc1_opt3", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s4_p1_q3_pc1_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u235_s4_p1_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u235_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u235_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s4_p1_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u235_s4_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u235_s4_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u235_s4_p1_q3_pc2_opt3", "awal / pendahuluan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s4_p1_q3_1", "产地", "chǎndì", "daerah asal produksi"),
            MatchPairItem("u235_s4_p1_q3_2", "趁", "chèn", "mumpung / memanfaatkan"),
            MatchPairItem("u235_s4_p1_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s4_p1_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah asal produksi",
        sentenceWithBlank = "产地 (________)",
        targetHanzi = "产地",
        targetPinyin = "chǎndì",
        correctAnswer = "chandi",
        keyboardKeys = listOf("c", "h", "a", "n", "d", "i", "e", "o", "u", "b", "g", "j"),
        audioToSpeak = "产地"
    ),
    Exercise(
        id = "u235_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mumpung / memanfaatkan",
        sentenceWithBlank = "趁 (________)",
        targetHanzi = "趁",
        targetPinyin = "chèn",
        correctAnswer = "chen",
        keyboardKeys = listOf("c", "h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "趁"
    ),
    Exercise(
        id = "u235_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 水果 时 我 喜欢 看看 产地",
        targetPinyin = "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì",
        targetTranslation = "Saat membeli buah, saya suka melihat daerah asal produksinya.",
        options = listOf(
            "Saat membeli buah, saya suka melihat daerah asal produksinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat membeli buah, saya suka melihat daerah asal produksinya.",
        audioToSpeak = "买水果时我喜欢看看产地。"
    ),
    Exercise(
        id = "u235_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "趁 今天 天气好 我们 去 公园 散步 吧",
        targetPinyin = "Chèn jīntiān tiānqìhǎo wǒmen qù gōngyuán sànbù ba",
        targetTranslation = "Mumpung cuaca hari ini cerah, ayo kita jalan santai di taman.",
        options = listOf(
            "Mumpung cuaca hari ini cerah, ayo kita jalan santai di taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mumpung cuaca hari ini cerah, ayo kita jalan santai di taman.",
        audioToSpeak = "趁今天天气好我们去公园散步吧。"
    ),
    Exercise(
        id = "u235_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "买 水果 时 我 喜欢 看看 产地",
        targetPinyin = "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì",
        targetTranslation = "Saat membeli buah, saya suka melihat daerah asal produksinya.",
        sentenceWithBlank = "Saat membeli buah, saya suka melihat ________nya.",
        options = listOf("awal", "progres", "langkah", "daerah asal produksi"),
        correctAnswer = "daerah asal produksi",
        audioToSpeak = "买水果时我喜欢看看产地。"
    ),
    Exercise(
        id = "u235_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat membeli buah, saya suka melihat daerah asal produksinya.",
        targetHanzi = "买 水果 时 我 喜欢 看看 产地",
        targetPinyin = "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì",
        wordChips = listOf("我:wǒ", "水果:shuǐguǒ", "看看:kànkan", "买:Mǎi", "时:shí", "喜欢:xǐhuan", "产地:chǎndì"),
        correctAnswer = "买,水果,时,我,喜欢,看看,产地",
        illustrationRes = 0,
        audioToSpeak = "买水果时我喜欢看看产地。"
    ),
    Exercise(
        id = "u235_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mumpung cuaca hari ini cerah, ayo kita jalan santai di taman.",
        targetHanzi = "趁 今天 天气好 我们 去 公园 散步 吧",
        targetPinyin = "Chèn jīntiān tiānqìhǎo wǒmen qù gōngyuán sànbù ba",
        wordChips = listOf("天气好:tiānqìhǎo", "今天:jīntiān", "趁:Chèn", "公园:gōngyuán", "散步:sànbù", "去:qù", "吧:ba", "我们:wǒmen"),
        correctAnswer = "趁,今天,天气好,我们,去,公园,散步,吧",
        audioToSpeak = "趁今天天气好我们去公园散步吧。"
    )
)

val bab235Stage4Part2Exercises = listOf(
    Exercise(
        id = "u235_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趁",
        targetPinyin = "chèn",
        targetTranslation = "mumpung / memanfaatkan",
        correctAnswer = "mumpung / memanfaatkan",
        audioToSpeak = "趁",
        pictureOptions = listOf(
            PictureOption("u235_s4_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u235_s4_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u235_s4_p2_p1_1", "mumpung / memanfaatkan", "", R.drawable.art_two_friends, true),
            PictureOption("u235_s4_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u235_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "归",
        targetPinyin = "guī",
        targetTranslation = "kembali / menjadi milik",
        correctAnswer = "kembali / menjadi milik",
        audioToSpeak = "归",
        pictureOptions = listOf(
            PictureOption("u235_s4_p2_p2_1", "kembali / menjadi milik", "", R.drawable.art_pos_back, true),
            PictureOption("u235_s4_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u235_s4_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u235_s4_p2_p2_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u235_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u235_s4_p2_q3_pc1_opt3", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s4_p2_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u235_s4_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u235_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s4_p2_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u235_s4_p2_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u235_s4_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u235_s4_p2_q3_pc2_opt1", "awal / pendahuluan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s4_p2_q3_1", "趁", "chèn", "mumpung / memanfaatkan"),
            MatchPairItem("u235_s4_p2_q3_2", "归", "guī", "kembali / menjadi milik"),
            MatchPairItem("u235_s4_p2_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s4_p2_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mumpung / memanfaatkan",
        sentenceWithBlank = "趁 (________)",
        targetHanzi = "趁",
        targetPinyin = "chèn",
        correctAnswer = "chen",
        keyboardKeys = listOf("c", "h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "趁"
    ),
    Exercise(
        id = "u235_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kembali / menjadi milik",
        sentenceWithBlank = "归 (________)",
        targetHanzi = "归",
        targetPinyin = "guī",
        correctAnswer = "gui",
        keyboardKeys = listOf("g", "u", "i", "a", "e", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "归"
    ),
    Exercise(
        id = "u235_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 事情 归 我 负责 请 放心",
        targetPinyin = "Zhè jiàn shìqing guī wǒ fùzé qǐng fàngxīn",
        targetTranslation = "Urusan ini menjadi tanggung jawab saya, silakan tenang saja.",
        options = listOf(
            "Urusan ini menjadi tanggung jawab saya, silakan tenang saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Urusan ini menjadi tanggung jawab saya, silakan tenang saja.",
        audioToSpeak = "这件事情归我负责请放心。"
    ),
    Exercise(
        id = "u235_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "趁 年轻 多 学 几 项 实用 技能",
        targetPinyin = "Chèn niánqīng duō xué jǐ xiàng shíyòng jìnéng",
        targetTranslation = "Mumpung masih muda, pelajari lebih banyak keterampilan praktis.",
        options = listOf(
            "Mumpung masih muda, pelajari lebih banyak keterampilan praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mumpung masih muda, pelajari lebih banyak keterampilan praktis.",
        audioToSpeak = "趁年轻多学几项实用技能。"
    ),
    Exercise(
        id = "u235_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 件 事情 归 我 负责 请 放心",
        targetPinyin = "Zhè jiàn shìqing guī wǒ fùzé qǐng fàngxīn",
        targetTranslation = "Urusan ini menjadi tanggung jawab saya, silakan tenang saja.",
        sentenceWithBlank = "Arti dari 「趁」 adalah ________.",
        options = listOf("awal", "langkah", "mumpung", "progres"),
        correctAnswer = "mumpung",
        audioToSpeak = "这件事情归我负责请放心。"
    ),
    Exercise(
        id = "u235_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Urusan ini menjadi tanggung jawab saya, silakan tenang saja.",
        targetHanzi = "这 件 事情 归 我 负责 请 放心",
        targetPinyin = "Zhè jiàn shìqing guī wǒ fùzé qǐng fàngxīn",
        wordChips = listOf("我:wǒ", "件:jiàn", "请:qǐng", "放心:fàngxīn", "归:guī", "事情:shìqing", "负责:fùzé", "这:Zhè"),
        correctAnswer = "这,件,事情,归,我,负责,请,放心",
        illustrationRes = 0,
        audioToSpeak = "这件事情归我负责请放心。"
    ),
    Exercise(
        id = "u235_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mumpung masih muda, pelajari lebih banyak keterampilan praktis.",
        targetHanzi = "趁 年轻 多 学 几 项 实用 技能",
        targetPinyin = "Chèn niánqīng duō xué jǐ xiàng shíyòng jìnéng",
        wordChips = listOf("学:xué", "技能:jìnéng", "项:xiàng", "实用:shíyòng", "几:jǐ", "年轻:niánqīng", "趁:Chèn", "多:duō"),
        correctAnswer = "趁,年轻,多,学,几,项,实用,技能",
        audioToSpeak = "趁年轻多学几项实用技能。"
    )
)
