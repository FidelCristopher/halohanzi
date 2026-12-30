package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 232 - Stage 5: Menutupi, Berlipat Ganda & Asli
 * Kosakata: 覆盖 (fùgài), 加倍 (jiābèi), 原始 (yuánshǐ)
 */

val bab232Stage5Part1Exercises = listOf(
    Exercise(
        id = "u232_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "白雪覆盖了整个小村庄",
        targetPinyin = "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng",
        targetTranslation = "Salju putih menutupi seluruh desa kecil itu.",
        dialogueSpeakerText = "快考试了他加倍努力复习",
        dialogueSpeakerPinyin = "Kuài kǎoshì le tā jiābèi nǔlì fùxí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "整个:zhěnggè", "小:xiǎo", "村庄:cūnzhuāng", "白雪:Báixuě", "覆盖:fùgài"),
        correctAnswer = "白雪,覆盖,了,整个,小,村庄",
        audioToSpeak = "白雪覆盖了整个小村庄。"
    ),
    Exercise(
        id = "u232_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快考试了他加倍努力复习",
        targetPinyin = "Kuài kǎoshì le tā jiābèi nǔlì fùxí",
        targetTranslation = "Ujian sudah dekat, dia belajar lebih giat berlipat ganda.",
        dialogueSpeakerText = "白雪覆盖了整个小村庄",
        dialogueSpeakerPinyin = "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "复习:fùxí", "加倍:jiābèi", "他:tā", "努力:nǔlì", "快:Kuài", "考试:kǎoshì"),
        correctAnswer = "快,考试,了,他,加倍,努力,复习",
        audioToSpeak = "快考试了他加倍努力复习。"
    ),
    Exercise(
        id = "u232_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "白雪覆盖了整个小村庄",
        targetPinyin = "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng",
        targetTranslation = "Salju putih menutupi seluruh desa kecil itu.",
        sentenceWithBlank = "____ 覆盖 了 整个 小 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("白雪:Báixuě", "村庄:cūnzhuāng", "了:le", "整个:zhěnggè"),
        correctAnswer = "白雪,村庄",
        audioToSpeak = "白雪覆盖了整个小村庄。"
    ),
    Exercise(
        id = "u232_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快考试了他加倍努力复习",
        targetPinyin = "Kuài kǎoshì le tā jiābèi nǔlì fùxí",
        targetTranslation = "Ujian sudah dekat, dia belajar lebih giat berlipat ganda.",
        sentenceWithBlank = "____ 考试 了 他 加倍 努力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "复习:fùxí", "了:le", "加倍:jiābèi"),
        correctAnswer = "快,复习",
        audioToSpeak = "快考试了他加倍努力复习。"
    ),
    Exercise(
        id = "u232_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "覆盖",
        targetPinyin = "fùgài",
        targetTranslation = "menutupi",
        correctAnswer = "menutupi",
        audioToSpeak = "覆盖",
        pictureOptions = listOf(
            PictureOption("u232_s5_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u232_s5_p1_p1_1", "menutupi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u232_s5_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u232_s5_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u232_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加倍",
        targetPinyin = "jiābèi",
        targetTranslation = "berlipat ganda",
        correctAnswer = "berlipat ganda",
        audioToSpeak = "加倍",
        pictureOptions = listOf(
            PictureOption("u232_s5_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u232_s5_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u232_s5_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u232_s5_p1_p2_1", "berlipat ganda", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u232_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s5_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u232_s5_p1_q3_pc1_opt3", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s5_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u232_s5_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u232_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s5_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u232_s5_p1_q3_pc2_opt2", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s5_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u232_s5_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u232_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s5_p1_q3_1", "覆盖", "fùgài", "menutupi"),
            MatchPairItem("u232_s5_p1_q3_2", "加倍", "jiābèi", "berlipat ganda"),
            MatchPairItem("u232_s5_p1_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s5_p1_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menutupi",
        sentenceWithBlank = "覆盖 (________)",
        targetHanzi = "覆盖",
        targetPinyin = "fùgài",
        correctAnswer = "fugai",
        keyboardKeys = listOf("f", "u", "g", "a", "i", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "覆盖"
    ),
    Exercise(
        id = "u232_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlipat ganda",
        sentenceWithBlank = "加倍 (________)",
        targetHanzi = "加倍",
        targetPinyin = "jiābèi",
        correctAnswer = "jiabei",
        keyboardKeys = listOf("j", "i", "a", "b", "e", "o", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "加倍"
    ),
    Exercise(
        id = "u232_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "白雪 覆盖 了 整个 小 村庄",
        targetPinyin = "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng",
        targetTranslation = "Salju putih menutupi seluruh desa kecil itu.",
        options = listOf(
            "Salju putih menutupi seluruh desa kecil itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Salju putih menutupi seluruh desa kecil itu.",
        audioToSpeak = "白雪覆盖了整个小村庄。"
    ),
    Exercise(
        id = "u232_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 考试 了 他 加倍 努力 复习",
        targetPinyin = "Kuài kǎoshì le tā jiābèi nǔlì fùxí",
        targetTranslation = "Ujian sudah dekat, dia belajar lebih giat berlipat ganda.",
        options = listOf(
            "Ujian sudah dekat, dia belajar lebih giat berlipat ganda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ujian sudah dekat, dia belajar lebih giat berlipat ganda.",
        audioToSpeak = "快考试了他加倍努力复习。"
    ),
    Exercise(
        id = "u232_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "白雪 覆盖 了 整个 小 村庄",
        targetPinyin = "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng",
        targetTranslation = "Salju putih menutupi seluruh desa kecil itu.",
        sentenceWithBlank = "Salju putih ________ seluruh desa kecil itu.",
        options = listOf("menutupi", "bahan dan tekstur", "bahan baku", "bahan mentah"),
        correctAnswer = "menutupi",
        audioToSpeak = "白雪覆盖了整个小村庄。"
    ),
    Exercise(
        id = "u232_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Salju putih menutupi seluruh desa kecil itu.",
        targetHanzi = "白雪 覆盖 了 整个 小 村庄",
        targetPinyin = "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng",
        wordChips = listOf("了:le", "整个:zhěnggè", "小:xiǎo", "村庄:cūnzhuāng", "白雪:Báixuě", "覆盖:fùgài"),
        correctAnswer = "白雪,覆盖,了,整个,小,村庄",
        illustrationRes = 0,
        audioToSpeak = "白雪覆盖了整个小村庄。"
    ),
    Exercise(
        id = "u232_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ujian sudah dekat, dia belajar lebih giat berlipat ganda.",
        targetHanzi = "快 考试 了 他 加倍 努力 复习",
        targetPinyin = "Kuài kǎoshì le tā jiābèi nǔlì fùxí",
        wordChips = listOf("了:le", "复习:fùxí", "加倍:jiābèi", "他:tā", "努力:nǔlì", "快:Kuài", "考试:kǎoshì"),
        correctAnswer = "快,考试,了,他,加倍,努力,复习",
        audioToSpeak = "快考试了他加倍努力复习。"
    )
)

val bab232Stage5Part2Exercises = listOf(
    Exercise(
        id = "u232_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加倍",
        targetPinyin = "jiābèi",
        targetTranslation = "berlipat ganda",
        correctAnswer = "berlipat ganda",
        audioToSpeak = "加倍",
        pictureOptions = listOf(
            PictureOption("u232_s5_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u232_s5_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u232_s5_p2_p1_1", "berlipat ganda", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u232_s5_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u232_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原始",
        targetPinyin = "yuánshǐ",
        targetTranslation = "asli / awal",
        correctAnswer = "asli / awal",
        audioToSpeak = "原始",
        pictureOptions = listOf(
            PictureOption("u232_s5_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u232_s5_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u232_s5_p2_p2_1", "asli / awal", "", R.drawable.art_work_clipboard, true),
            PictureOption("u232_s5_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u232_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s5_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u232_s5_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u232_s5_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u232_s5_p2_q3_pc1_opt1", "bahan dan tekstur", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u232_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s5_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u232_s5_p2_q3_pc2_opt3", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s5_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u232_s5_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u232_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s5_p2_q3_1", "加倍", "jiābèi", "berlipat ganda"),
            MatchPairItem("u232_s5_p2_q3_2", "原始", "yuánshǐ", "asli / awal"),
            MatchPairItem("u232_s5_p2_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s5_p2_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlipat ganda",
        sentenceWithBlank = "加倍 (________)",
        targetHanzi = "加倍",
        targetPinyin = "jiābèi",
        correctAnswer = "jiabei",
        keyboardKeys = listOf("j", "i", "a", "b", "e", "o", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "加倍"
    ),
    Exercise(
        id = "u232_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asli / awal",
        sentenceWithBlank = "原始 (________)",
        targetHanzi = "原始",
        targetPinyin = "yuánshǐ",
        correctAnswer = "yuanshi",
        keyboardKeys = listOf("y", "u", "a", "n", "s", "h", "i", "e", "o", "b", "d", "g"),
        audioToSpeak = "原始"
    ),
    Exercise(
        id = "u232_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 保存 好 这 份 原始 数据",
        targetPinyin = "Qǐng bǎocún hǎo zhè fèn yuánshǐ shùjù",
        targetTranslation = "Mohon simpan data asli ini dengan baik.",
        options = listOf(
            "Mohon simpan data asli ini dengan baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon simpan data asli ini dengan baik.",
        audioToSpeak = "请保存好这份原始数据。"
    ),
    Exercise(
        id = "u232_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无线 网络 已经 覆盖 了 整 栋 楼",
        targetPinyin = "Wúxiàn wǎngluò yǐjīng fùgài le zhěng dòng lóu",
        targetTranslation = "Jaringan nirkabel sudah mencakup seluruh gedung.",
        options = listOf(
            "Jaringan nirkabel sudah mencakup seluruh gedung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jaringan nirkabel sudah mencakup seluruh gedung.",
        audioToSpeak = "无线网络已经覆盖了整栋楼。"
    ),
    Exercise(
        id = "u232_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 保存 好 这 份 原始 数据",
        targetPinyin = "Qǐng bǎocún hǎo zhè fèn yuánshǐ shùjù",
        targetTranslation = "Mohon simpan data asli ini dengan baik.",
        sentenceWithBlank = "Arti dari 「加倍」 adalah ________.",
        options = listOf("berlipat ganda", "bahan dan tekstur", "bahan baku", "bahan mentah"),
        correctAnswer = "berlipat ganda",
        audioToSpeak = "请保存好这份原始数据。"
    ),
    Exercise(
        id = "u232_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon simpan data asli ini dengan baik.",
        targetHanzi = "请 保存 好 这 份 原始 数据",
        targetPinyin = "Qǐng bǎocún hǎo zhè fèn yuánshǐ shùjù",
        wordChips = listOf("原始:yuánshǐ", "保存:bǎocún", "请:Qǐng", "这:zhè", "份:fèn", "数据:shùjù", "好:hǎo"),
        correctAnswer = "请,保存,好,这,份,原始,数据",
        illustrationRes = 0,
        audioToSpeak = "请保存好这份原始数据。"
    ),
    Exercise(
        id = "u232_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jaringan nirkabel sudah mencakup seluruh gedung.",
        targetHanzi = "无线 网络 已经 覆盖 了 整 栋 楼",
        targetPinyin = "Wúxiàn wǎngluò yǐjīng fùgài le zhěng dòng lóu",
        wordChips = listOf("整:zhěng", "楼:lóu", "已经:yǐjīng", "网络:wǎngluò", "覆盖:fùgài", "无线:Wúxiàn", "栋:dòng", "了:le"),
        correctAnswer = "无线,网络,已经,覆盖,了,整,栋,楼",
        audioToSpeak = "无线网络已经覆盖了整栋楼。"
    )
)
