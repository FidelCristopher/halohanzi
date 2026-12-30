package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 240 - Stage 4: Berjuang, Menghadapi & Berlawanan
 * Kosakata: 斗争 (dòuzhēng), 对抗 (duìkàng), 对立 (duìlì)
 */

val bab240Stage4Part1Exercises = listOf(
    Exercise(
        id = "u240_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他勇敢地与病魔斗争终于康复了",
        targetPinyin = "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le",
        targetTranslation = "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.",
        dialogueSpeakerText = "这场篮球对抗赛打得十分精彩",
        dialogueSpeakerPinyin = "Zhè chǎng lánqiú duìkàng sài dǎde shífēn jīngcǎi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "他:Tā", "病魔:bìngmó", "斗争:dòuzhēng", "勇敢地:yǒnggǎnde", "终于:zhōngyú", "与:yǔ", "康复:kāngfù"),
        correctAnswer = "他,勇敢地,与,病魔,斗争,终于,康复,了",
        audioToSpeak = "他勇敢地与病魔斗争终于康复了。"
    ),
    Exercise(
        id = "u240_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这场篮球对抗赛打得十分精彩",
        targetPinyin = "Zhè chǎng lánqiú duìkàng sài dǎde shífēn jīngcǎi",
        targetTranslation = "Pertandingan basket saling berhadapan ini berlangsung sangat seru.",
        dialogueSpeakerText = "他勇敢地与病魔斗争终于康复了",
        dialogueSpeakerPinyin = "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("对抗:duìkàng", "这:Zhè", "场:chǎng", "精彩:jīngcǎi", "篮球:lánqiú", "赛:sài", "十分:shífēn", "打得:dǎde"),
        correctAnswer = "这,场,篮球,对抗,赛,打得,十分,精彩",
        audioToSpeak = "这场篮球对抗赛打得十分精彩。"
    ),
    Exercise(
        id = "u240_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他勇敢地与病魔斗争终于康复了",
        targetPinyin = "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le",
        targetTranslation = "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.",
        sentenceWithBlank = "____ 勇敢地 与 病魔 斗争 终于 康复 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了:le", "病魔:bìngmó", "斗争:dòuzhēng"),
        correctAnswer = "他,了",
        audioToSpeak = "他勇敢地与病魔斗争终于康复了。"
    ),
    Exercise(
        id = "u240_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这场篮球对抗赛打得十分精彩",
        targetPinyin = "Zhè chǎng lánqiú duìkàng sài dǎde shífēn jīngcǎi",
        targetTranslation = "Pertandingan basket saling berhadapan ini berlangsung sangat seru.",
        sentenceWithBlank = "____ 场 篮球 对抗 赛 打得 十分 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "精彩:jīngcǎi", "对抗:duìkàng", "场:chǎng"),
        correctAnswer = "这,精彩",
        audioToSpeak = "这场篮球对抗赛打得十分精彩。"
    ),
    Exercise(
        id = "u240_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "斗争",
        targetPinyin = "dòuzhēng",
        targetTranslation = "berjuang / perjuangan",
        correctAnswer = "berjuang / perjuangan",
        audioToSpeak = "斗争",
        pictureOptions = listOf(
            PictureOption("u240_s4_p1_p1_1", "berjuang / perjuangan", "", R.drawable.art_action_fight, true),
            PictureOption("u240_s4_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u240_s4_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u240_s4_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u240_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对抗",
        targetPinyin = "duìkàng",
        targetTranslation = "menghadapi / melawan",
        correctAnswer = "menghadapi / melawan",
        audioToSpeak = "对抗",
        pictureOptions = listOf(
            PictureOption("u240_s4_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u240_s4_p1_p2_1", "menghadapi / melawan", "", R.drawable.art_action_fight, true),
            PictureOption("u240_s4_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u240_s4_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u240_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s4_p1_q3_pc1_opt3", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u240_s4_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u240_s4_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u240_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s4_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u240_s4_p1_q3_pc2_opt1", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s4_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u240_s4_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u240_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s4_p1_q3_1", "斗争", "dòuzhēng", "berjuang / perjuangan"),
            MatchPairItem("u240_s4_p1_q3_2", "对抗", "duìkàng", "menghadapi / melawan"),
            MatchPairItem("u240_s4_p1_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s4_p1_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjuang / perjuangan",
        sentenceWithBlank = "斗争 (________)",
        targetHanzi = "斗争",
        targetPinyin = "dòuzhēng",
        correctAnswer = "douzheng",
        keyboardKeys = listOf("d", "o", "u", "z", "h", "e", "n", "g", "a", "i", "b", "j"),
        audioToSpeak = "斗争"
    ),
    Exercise(
        id = "u240_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadapi / melawan",
        sentenceWithBlank = "对抗 (________)",
        targetHanzi = "对抗",
        targetPinyin = "duìkàng",
        correctAnswer = "duikang",
        keyboardKeys = listOf("d", "u", "i", "k", "a", "n", "g", "e", "o", "b", "h", "j"),
        audioToSpeak = "对抗"
    ),
    Exercise(
        id = "u240_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 勇敢地 与 病魔 斗争 终于 康复 了",
        targetPinyin = "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le",
        targetTranslation = "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.",
        options = listOf(
            "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.",
        audioToSpeak = "他勇敢地与病魔斗争终于康复了。"
    ),
    Exercise(
        id = "u240_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 场 篮球 对抗 赛 打得 十分 精彩",
        targetPinyin = "Zhè chǎng lánqiú duìkàng sài dǎde shífēn jīngcǎi",
        targetTranslation = "Pertandingan basket saling berhadapan ini berlangsung sangat seru.",
        options = listOf(
            "Pertandingan basket saling berhadapan ini berlangsung sangat seru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertandingan basket saling berhadapan ini berlangsung sangat seru.",
        audioToSpeak = "这场篮球对抗赛打得十分精彩。"
    ),
    Exercise(
        id = "u240_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 勇敢地 与 病魔 斗争 终于 康复 了",
        targetPinyin = "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le",
        targetTranslation = "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.",
        sentenceWithBlank = "Dia ________ dengan berani melawan penyakit hingga akhirnya sembuh.",
        options = listOf("laris manis", "mempromosikan", "produk olahan", "berjuang"),
        correctAnswer = "berjuang",
        audioToSpeak = "他勇敢地与病魔斗争终于康复了。"
    ),
    Exercise(
        id = "u240_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.",
        targetHanzi = "他 勇敢地 与 病魔 斗争 终于 康复 了",
        targetPinyin = "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le",
        wordChips = listOf("了:le", "他:Tā", "病魔:bìngmó", "斗争:dòuzhēng", "勇敢地:yǒnggǎnde", "终于:zhōngyú", "与:yǔ", "康复:kāngfù"),
        correctAnswer = "他,勇敢地,与,病魔,斗争,终于,康复,了",
        illustrationRes = 0,
        audioToSpeak = "他勇敢地与病魔斗争终于康复了。"
    ),
    Exercise(
        id = "u240_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pertandingan basket saling berhadapan ini berlangsung sangat seru.",
        targetHanzi = "这 场 篮球 对抗 赛 打得 十分 精彩",
        targetPinyin = "Zhè chǎng lánqiú duìkàng sài dǎde shífēn jīngcǎi",
        wordChips = listOf("对抗:duìkàng", "这:Zhè", "场:chǎng", "精彩:jīngcǎi", "篮球:lánqiú", "赛:sài", "十分:shífēn", "打得:dǎde"),
        correctAnswer = "这,场,篮球,对抗,赛,打得,十分,精彩",
        audioToSpeak = "这场篮球对抗赛打得十分精彩。"
    )
)

val bab240Stage4Part2Exercises = listOf(
    Exercise(
        id = "u240_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对抗",
        targetPinyin = "duìkàng",
        targetTranslation = "menghadapi / melawan",
        correctAnswer = "menghadapi / melawan",
        audioToSpeak = "对抗",
        pictureOptions = listOf(
            PictureOption("u240_s4_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u240_s4_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u240_s4_p2_p1_1", "menghadapi / melawan", "", R.drawable.art_action_fight, true),
            PictureOption("u240_s4_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u240_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对立",
        targetPinyin = "duìlì",
        targetTranslation = "berlawanan / bertentangan",
        correctAnswer = "berlawanan / bertentangan",
        audioToSpeak = "对立",
        pictureOptions = listOf(
            PictureOption("u240_s4_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u240_s4_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u240_s4_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u240_s4_p2_p2_1", "berlawanan / bertentangan", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u240_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s4_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u240_s4_p2_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u240_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u240_s4_p2_q3_pc1_opt1", "laris manis", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u240_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s4_p2_q3_pc2_opt4", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s4_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u240_s4_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u240_s4_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u240_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s4_p2_q3_1", "对抗", "duìkàng", "menghadapi / melawan"),
            MatchPairItem("u240_s4_p2_q3_2", "对立", "duìlì", "berlawanan / bertentangan"),
            MatchPairItem("u240_s4_p2_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s4_p2_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadapi / melawan",
        sentenceWithBlank = "对抗 (________)",
        targetHanzi = "对抗",
        targetPinyin = "duìkàng",
        correctAnswer = "duikang",
        keyboardKeys = listOf("d", "u", "i", "k", "a", "n", "g", "e", "o", "b", "h", "j"),
        audioToSpeak = "对抗"
    ),
    Exercise(
        id = "u240_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlawanan / bertentangan",
        sentenceWithBlank = "对立 (________)",
        targetHanzi = "对立",
        targetPinyin = "duìlì",
        correctAnswer = "duili",
        keyboardKeys = listOf("d", "u", "i", "l", "a", "e", "o", "b", "g", "h", "j", "m"),
        audioToSpeak = "对立"
    ),
    Exercise(
        id = "u240_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "其实 我们 的 观点 并不 完全 对立",
        targetPinyin = "Qíshí wǒmen de guāndiǎn bìngbù wánquán duìlì",
        targetTranslation = "Sebenarnya pandangan kita tidak sepenuhnya bertentangan.",
        options = listOf(
            "Sebenarnya pandangan kita tidak sepenuhnya bertentangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebenarnya pandangan kita tidak sepenuhnya bertentangan.",
        audioToSpeak = "其实我们的观点并不完全对立。"
    ),
    Exercise(
        id = "u240_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "规律 作息 能 帮助 身体 对抗 疲劳",
        targetPinyin = "Guīlǜ zuòxī néng bāngzhù shēntǐ duìkàng píláo",
        targetTranslation = "Pola istirahat teratur membantu tubuh melawan kelelahan.",
        options = listOf(
            "Pola istirahat teratur membantu tubuh melawan kelelahan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pola istirahat teratur membantu tubuh melawan kelelahan.",
        audioToSpeak = "规律作息能帮助身体对抗疲劳。"
    ),
    Exercise(
        id = "u240_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "其实 我们 的 观点 并不 完全 对立",
        targetPinyin = "Qíshí wǒmen de guāndiǎn bìngbù wánquán duìlì",
        targetTranslation = "Sebenarnya pandangan kita tidak sepenuhnya bertentangan.",
        sentenceWithBlank = "Arti dari 「对抗」 adalah ________.",
        options = listOf("menghadapi", "mempromosikan", "laris manis", "produk olahan"),
        correctAnswer = "menghadapi",
        audioToSpeak = "其实我们的观点并不完全对立。"
    ),
    Exercise(
        id = "u240_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebenarnya pandangan kita tidak sepenuhnya bertentangan.",
        targetHanzi = "其实 我们 的 观点 并不 完全 对立",
        targetPinyin = "Qíshí wǒmen de guāndiǎn bìngbù wánquán duìlì",
        wordChips = listOf("其实:Qíshí", "并不:bìngbù", "对立:duìlì", "观点:guāndiǎn", "完全:wánquán", "的:de", "我们:wǒmen"),
        correctAnswer = "其实,我们,的,观点,并不,完全,对立",
        illustrationRes = 0,
        audioToSpeak = "其实我们的观点并不完全对立。"
    ),
    Exercise(
        id = "u240_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pola istirahat teratur membantu tubuh melawan kelelahan.",
        targetHanzi = "规律 作息 能 帮助 身体 对抗 疲劳",
        targetPinyin = "Guīlǜ zuòxī néng bāngzhù shēntǐ duìkàng píláo",
        wordChips = listOf("作息:zuòxī", "帮助:bāngzhù", "身体:shēntǐ", "能:néng", "疲劳:píláo", "规律:Guīlǜ", "对抗:duìkàng"),
        correctAnswer = "规律,作息,能,帮助,身体,对抗,疲劳",
        audioToSpeak = "规律作息能帮助身体对抗疲劳。"
    )
)
