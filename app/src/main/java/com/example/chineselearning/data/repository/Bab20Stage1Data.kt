package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 20 - Stage 1: Kiri & Sebelah Kiri
 * Kosakata: 左 (zuǒ), 左边 (zuǒbian)
 */

val bab20Stage1Part1Exercises = listOf(
    Exercise(
        id = "u20_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面路口往左拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng zuǒ guǎi",
        targetTranslation = "Di persimpangan depan belok kiri.",
        dialogueSpeakerText = "书店在银行左边",
        dialogueSpeakerPinyin = "Shūdiàn zài yínháng zuǒbian",
        dialogueBlankIsFirst = true,
        wordChips = listOf("路口:lùkǒu", "左:zuǒ", "往:wǎng", "前面:Qiánmiàn", "拐:guǎi"),
        correctAnswer = "前面,路口,往,左,拐",
        audioToSpeak = "前面路口往左拐。"
    ),
    Exercise(
        id = "u20_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "书店在银行左边",
        targetPinyin = "Shūdiàn zài yínháng zuǒbian",
        targetTranslation = "Toko buku ada di sebelah kiri bank.",
        dialogueSpeakerText = "前面路口往左拐",
        dialogueSpeakerPinyin = "Qiánmiàn lùkǒu wǎng zuǒ guǎi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("左边:zuǒbian", "银行:yínháng", "书店:Shūdiàn", "在:zài"),
        correctAnswer = "书店,在,银行,左边",
        audioToSpeak = "书店在银行左边。"
    ),
    Exercise(
        id = "u20_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面路口往左拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng zuǒ guǎi",
        targetTranslation = "Di persimpangan depan belok kiri.",
        sentenceWithBlank = "____ 路口 往 左 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "拐:guǎi", "路口:lùkǒu", "左:zuǒ"),
        correctAnswer = "前面,拐",
        audioToSpeak = "前面路口往左拐。"
    ),
    Exercise(
        id = "u20_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "书店在银行左边",
        targetPinyin = "Shūdiàn zài yínháng zuǒbian",
        targetTranslation = "Toko buku ada di sebelah kiri bank.",
        sentenceWithBlank = "____ 在 银行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("书店:Shūdiàn", "左边:zuǒbian", "银行:yínháng", "在:zài"),
        correctAnswer = "书店,左边",
        audioToSpeak = "书店在银行左边。"
    ),
    Exercise(
        id = "u20_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s1_p1_p1_4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u20_s1_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u20_s1_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u20_s1_p1_p1_1", "kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s1_p1_p2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u20_s1_p1_p2_1", "sebelah kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s1_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u20_s1_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u20_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "右",
        targetPinyin = "yòu",
        targetTranslation = "kanan",
        correctAnswer = "kanan",
        audioToSpeak = "右",
        pictureOptions = listOf(
            PictureOption("u20_s1_p1_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u20_s1_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u20_s1_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u20_s1_p1_q3_pc1_opt4", "kanan", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u20_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "右边",
        targetPinyin = "yòubian",
        targetTranslation = "sebelah kanan",
        correctAnswer = "sebelah kanan",
        audioToSpeak = "右边",
        pictureOptions = listOf(
            PictureOption("u20_s1_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u20_s1_p1_q3_pc2_opt3", "sebelah kanan", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s1_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u20_s1_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u20_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s1_p1_q3_1", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s1_p1_q3_2", "左边", "zuǒbian", "sebelah kiri"),
            MatchPairItem("u20_s1_p1_q3_3", "右", "yòu", "kanan"),
            MatchPairItem("u20_s1_p1_q3_4", "右边", "yòubian", "sebelah kanan")
        )
    ),
    Exercise(
        id = "u20_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kiri",
        sentenceWithBlank = "左 (________)",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "左"
    ),
    Exercise(
        id = "u20_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelah kiri",
        sentenceWithBlank = "左边 (________)",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        correctAnswer = "zuobian",
        keyboardKeys = listOf("z", "u", "o", "b", "i", "a", "n", "e", "d", "g", "h", "j"),
        audioToSpeak = "左边"
    ),
    Exercise(
        id = "u20_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 路口 往 左 拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng zuǒ guǎi",
        targetTranslation = "Di persimpangan depan belok kiri.",
        options = listOf(
            "Di persimpangan depan belok kiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di persimpangan depan belok kiri.",
        audioToSpeak = "前面路口往左拐。"
    ),
    Exercise(
        id = "u20_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书店 在 银行 左边",
        targetPinyin = "Shūdiàn zài yínháng zuǒbian",
        targetTranslation = "Toko buku ada di sebelah kiri bank.",
        options = listOf(
            "Toko buku ada di sebelah kiri bank.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko buku ada di sebelah kiri bank.",
        audioToSpeak = "书店在银行左边。"
    ),
    Exercise(
        id = "u20_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前面 路口 往 左 拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng zuǒ guǎi",
        targetTranslation = "Di persimpangan depan belok kiri.",
        sentenceWithBlank = "Di persimpangan depan belok ________.",
        options = listOf("kanan", "kiri", "sebelah kanan", "sebelah kiri"),
        correctAnswer = "kiri",
        audioToSpeak = "前面路口往左拐。"
    ),
    Exercise(
        id = "u20_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di persimpangan depan belok kiri.",
        targetHanzi = "前面 路口 往 左 拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng zuǒ guǎi",
        wordChips = listOf("路口:lùkǒu", "左:zuǒ", "往:wǎng", "前面:Qiánmiàn", "拐:guǎi"),
        correctAnswer = "前面,路口,往,左,拐",
        illustrationRes = 0,
        audioToSpeak = "前面路口往左拐。"
    ),
    Exercise(
        id = "u20_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toko buku ada di sebelah kiri bank.",
        targetHanzi = "书店 在 银行 左边",
        targetPinyin = "Shūdiàn zài yínháng zuǒbian",
        wordChips = listOf("左边:zuǒbian", "银行:yínháng", "书店:Shūdiàn", "在:zài"),
        correctAnswer = "书店,在,银行,左边",
        audioToSpeak = "书店在银行左边。"
    )
)

val bab20Stage1Part2Exercises = listOf(
    Exercise(
        id = "u20_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s1_p2_p1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u20_s1_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u20_s1_p2_p1_1", "kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s1_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u20_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s1_p2_p2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u20_s1_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u20_s1_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u20_s1_p2_p2_1", "sebelah kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "右",
        targetPinyin = "yòu",
        targetTranslation = "kanan",
        correctAnswer = "kanan",
        audioToSpeak = "右",
        pictureOptions = listOf(
            PictureOption("u20_s1_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u20_s1_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u20_s1_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u20_s1_p2_q3_pc1_opt4", "kanan", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u20_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "右边",
        targetPinyin = "yòubian",
        targetTranslation = "sebelah kanan",
        correctAnswer = "sebelah kanan",
        audioToSpeak = "右边",
        pictureOptions = listOf(
            PictureOption("u20_s1_p2_q3_pc2_opt1", "sebelah kanan", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s1_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u20_s1_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u20_s1_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u20_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s1_p2_q3_1", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s1_p2_q3_2", "左边", "zuǒbian", "sebelah kiri"),
            MatchPairItem("u20_s1_p2_q3_3", "右", "yòu", "kanan"),
            MatchPairItem("u20_s1_p2_q3_4", "右边", "yòubian", "sebelah kanan")
        )
    ),
    Exercise(
        id = "u20_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kiri",
        sentenceWithBlank = "左 (________)",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "左"
    ),
    Exercise(
        id = "u20_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelah kiri",
        sentenceWithBlank = "左边 (________)",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        correctAnswer = "zuobian",
        keyboardKeys = listOf("z", "u", "o", "b", "i", "a", "n", "e", "d", "g", "h", "j"),
        audioToSpeak = "左边"
    ),
    Exercise(
        id = "u20_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走路 时请 靠右 别走 左 边",
        targetPinyin = "Zǒulù shíqǐng kàoyòu biézǒu zuǒ biān",
        targetTranslation = "Saat berjalan harap ambil kanan, jangan sisi kiri.",
        options = listOf(
            "Saat berjalan harap ambil kanan, jangan sisi kiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berjalan harap ambil kanan, jangan sisi kiri.",
        audioToSpeak = "走路时请靠右别走左边。"
    ),
    Exercise(
        id = "u20_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我座位 左边 坐着 一位 印尼 同学",
        targetPinyin = "Wǒzuòwèi zuǒbian zuòzhe yíwèi Yìnní tóngxué",
        targetTranslation = "Di sebelah kiri kursi saya duduk teman dari Indonesia.",
        options = listOf(
            "Di sebelah kiri kursi saya duduk teman dari Indonesia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sebelah kiri kursi saya duduk teman dari Indonesia.",
        audioToSpeak = "我座位左边坐着一位印尼同学。"
    ),
    Exercise(
        id = "u20_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "走路 时请 靠右 别走 左 边",
        targetPinyin = "Zǒulù shíqǐng kàoyòu biézǒu zuǒ biān",
        targetTranslation = "Saat berjalan harap ambil kanan, jangan sisi kiri.",
        sentenceWithBlank = "Saat berjalan harap ambil kanan, jangan sisi ________.",
        options = listOf("kiri", "kanan", "sebelah kanan", "sebelah kiri"),
        correctAnswer = "kiri",
        audioToSpeak = "走路时请靠右别走左边。"
    ),
    Exercise(
        id = "u20_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berjalan harap ambil kanan, jangan sisi kiri.",
        targetHanzi = "走路 时请 靠右 别走 左 边",
        targetPinyin = "Zǒulù shíqǐng kàoyòu biézǒu zuǒ biān",
        wordChips = listOf("左:zuǒ", "边:biān", "别走:biézǒu", "靠右:kàoyòu", "走路:Zǒulù", "时请:shíqǐng"),
        correctAnswer = "走路,时请,靠右,别走,左,边",
        illustrationRes = 0,
        audioToSpeak = "走路时请靠右别走左边。"
    ),
    Exercise(
        id = "u20_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di sebelah kiri kursi saya duduk teman dari Indonesia.",
        targetHanzi = "我座位 左边 坐着 一位 印尼 同学",
        targetPinyin = "Wǒzuòwèi zuǒbian zuòzhe yíwèi Yìnní tóngxué",
        wordChips = listOf("我座位:Wǒzuòwèi", "印尼:Yìnní", "同学:tóngxué", "一位:yíwèi", "坐着:zuòzhe", "左边:zuǒbian"),
        correctAnswer = "我座位,左边,坐着,一位,印尼,同学",
        audioToSpeak = "我座位左边坐着一位印尼同学。"
    )
)
