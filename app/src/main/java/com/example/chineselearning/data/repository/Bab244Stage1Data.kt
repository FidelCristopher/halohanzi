package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 244 - Stage 1: Pabrikan, Mendirikan & Memperluas
 * Kosakata: 厂商 (chǎngshāng), 创办 (chuàngbàn), 扩展 (kuòzhǎn)
 */

val bab244Stage1Part1Exercises = listOf(
    Exercise(
        id = "u244_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "很多手机厂商今年推出了折叠屏手机",
        targetPinyin = "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī",
        targetTranslation = "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.",
        dialogueSpeakerText = "大学毕业后他和朋友创办了工作室",
        dialogueSpeakerPinyin = "Dàxuébìyè hòu tā hé péngyou chuàngbàn le gōngzuòshì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今年:jīnnián", "很多:Hěnduō", "手机:shǒujī", "推出了:tuīchūle", "厂商:chǎngshāng", "折叠屏:zhédiépíng", "手机:shǒujī"),
        correctAnswer = "很多,手机,厂商,今年,推出了,折叠屏,手机",
        audioToSpeak = "很多手机厂商今年推出了折叠屏手机。"
    ),
    Exercise(
        id = "u244_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大学毕业后他和朋友创办了工作室",
        targetPinyin = "Dàxuébìyè hòu tā hé péngyou chuàngbàn le gōngzuòshì",
        targetTranslation = "Setelah lulus kuliah, dia mendirikan studio bersama temannya.",
        dialogueSpeakerText = "很多手机厂商今年推出了折叠屏手机",
        dialogueSpeakerPinyin = "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "后:hòu", "他:tā", "和:hé", "朋友:péngyou", "大学毕业:Dàxuébìyè", "创办:chuàngbàn", "工作室:gōngzuòshì"),
        correctAnswer = "大学毕业,后,他,和,朋友,创办,了,工作室",
        audioToSpeak = "大学毕业后他和朋友创办了工作室。"
    ),
    Exercise(
        id = "u244_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "很多手机厂商今年推出了折叠屏手机",
        targetPinyin = "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī",
        targetTranslation = "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.",
        sentenceWithBlank = "____ 手机 厂商 今年 推出了 折叠屏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("很多:Hěnduō", "手机:shǒujī", "今年:jīnnián", "推出了:tuīchūle"),
        correctAnswer = "很多,手机",
        audioToSpeak = "很多手机厂商今年推出了折叠屏手机。"
    ),
    Exercise(
        id = "u244_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大学毕业后他和朋友创办了工作室",
        targetPinyin = "Dàxuébìyè hòu tā hé péngyou chuàngbàn le gōngzuòshì",
        targetTranslation = "Setelah lulus kuliah, dia mendirikan studio bersama temannya.",
        sentenceWithBlank = "____ 后 他 和 朋友 创办 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大学毕业:Dàxuébìyè", "工作室:gōngzuòshì", "了:le", "后:hòu"),
        correctAnswer = "大学毕业,工作室",
        audioToSpeak = "大学毕业后他和朋友创办了工作室。"
    ),
    Exercise(
        id = "u244_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s1_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u244_s1_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u244_s1_p1_p1_1", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s1_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u244_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s1_p1_p2_1", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s1_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u244_s1_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u244_s1_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u244_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扩展",
        targetPinyin = "kuòzhǎn",
        targetTranslation = "memperluas / ekspansi",
        correctAnswer = "memperluas / ekspansi",
        audioToSpeak = "扩展",
        pictureOptions = listOf(
            PictureOption("u244_s1_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u244_s1_p1_q3_pc1_opt2", "memperluas / ekspansi", "", R.drawable.art_edu_study, true),
            PictureOption("u244_s1_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u244_s1_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u244_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亏损",
        targetPinyin = "kuīsǔn",
        targetTranslation = "mengalami kerugian",
        correctAnswer = "mengalami kerugian",
        audioToSpeak = "亏损",
        pictureOptions = listOf(
            PictureOption("u244_s1_p1_q3_pc2_opt4", "mengalami kerugian", "", R.drawable.art_mod_wrong, true),
            PictureOption("u244_s1_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u244_s1_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u244_s1_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u244_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s1_p1_q3_1", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s1_p1_q3_2", "创办", "chuàngbàn", "mendirikan usaha"),
            MatchPairItem("u244_s1_p1_q3_3", "扩展", "kuòzhǎn", "memperluas / ekspansi"),
            MatchPairItem("u244_s1_p1_q3_4", "亏损", "kuīsǔn", "mengalami kerugian")
        )
    ),
    Exercise(
        id = "u244_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pabrikan / produsen",
        sentenceWithBlank = "厂商 (________)",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        correctAnswer = "changshang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "厂商"
    ),
    Exercise(
        id = "u244_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendirikan usaha",
        sentenceWithBlank = "创办 (________)",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        correctAnswer = "chuangban",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "b", "e", "i", "o", "d", "j"),
        audioToSpeak = "创办"
    ),
    Exercise(
        id = "u244_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 手机 厂商 今年 推出了 折叠屏 手机",
        targetPinyin = "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī",
        targetTranslation = "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.",
        options = listOf(
            "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.",
        audioToSpeak = "很多手机厂商今年推出了折叠屏手机。"
    ),
    Exercise(
        id = "u244_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学毕业 后 他 和 朋友 创办 了 工作室",
        targetPinyin = "Dàxuébìyè hòu tā hé péngyou chuàngbàn le gōngzuòshì",
        targetTranslation = "Setelah lulus kuliah, dia mendirikan studio bersama temannya.",
        options = listOf(
            "Setelah lulus kuliah, dia mendirikan studio bersama temannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah lulus kuliah, dia mendirikan studio bersama temannya.",
        audioToSpeak = "大学毕业后他和朋友创办了工作室。"
    ),
    Exercise(
        id = "u244_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "很多 手机 厂商 今年 推出了 折叠屏 手机",
        targetPinyin = "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī",
        targetTranslation = "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.",
        sentenceWithBlank = "Arti dari 「厂商」 adalah ________.",
        options = listOf("mengalami kerugian", "memperluas", "mendirikan usaha", "pabrikan"),
        correctAnswer = "pabrikan",
        audioToSpeak = "很多手机厂商今年推出了折叠屏手机。"
    ),
    Exercise(
        id = "u244_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.",
        targetHanzi = "很多 手机 厂商 今年 推出了 折叠屏 手机",
        targetPinyin = "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī",
        wordChips = listOf("今年:jīnnián", "很多:Hěnduō", "手机:shǒujī", "推出了:tuīchūle", "厂商:chǎngshāng", "折叠屏:zhédiépíng", "手机:shǒujī"),
        correctAnswer = "很多,手机,厂商,今年,推出了,折叠屏,手机",
        illustrationRes = 0,
        audioToSpeak = "很多手机厂商今年推出了折叠屏手机。"
    ),
    Exercise(
        id = "u244_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah lulus kuliah, dia mendirikan studio bersama temannya.",
        targetHanzi = "大学毕业 后 他 和 朋友 创办 了 工作室",
        targetPinyin = "Dàxuébìyè hòu tā hé péngyou chuàngbàn le gōngzuòshì",
        wordChips = listOf("了:le", "后:hòu", "他:tā", "和:hé", "朋友:péngyou", "大学毕业:Dàxuébìyè", "创办:chuàngbàn", "工作室:gōngzuòshì"),
        correctAnswer = "大学毕业,后,他,和,朋友,创办,了,工作室",
        audioToSpeak = "大学毕业后他和朋友创办了工作室。"
    )
)

val bab244Stage1Part2Exercises = listOf(
    Exercise(
        id = "u244_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s1_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u244_s1_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u244_s1_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u244_s1_p2_p1_1", "mendirikan usaha", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u244_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扩展",
        targetPinyin = "kuòzhǎn",
        targetTranslation = "memperluas / ekspansi",
        correctAnswer = "memperluas / ekspansi",
        audioToSpeak = "扩展",
        pictureOptions = listOf(
            PictureOption("u244_s1_p2_p2_1", "memperluas / ekspansi", "", R.drawable.art_edu_study, true),
            PictureOption("u244_s1_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u244_s1_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u244_s1_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u244_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s1_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u244_s1_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u244_s1_p2_q3_pc1_opt4", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s1_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u244_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亏损",
        targetPinyin = "kuīsǔn",
        targetTranslation = "mengalami kerugian",
        correctAnswer = "mengalami kerugian",
        audioToSpeak = "亏损",
        pictureOptions = listOf(
            PictureOption("u244_s1_p2_q3_pc2_opt4", "mengalami kerugian", "", R.drawable.art_mod_wrong, true),
            PictureOption("u244_s1_p2_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u244_s1_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u244_s1_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u244_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s1_p2_q3_1", "创办", "chuàngbàn", "mendirikan usaha"),
            MatchPairItem("u244_s1_p2_q3_2", "扩展", "kuòzhǎn", "memperluas / ekspansi"),
            MatchPairItem("u244_s1_p2_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s1_p2_q3_4", "亏损", "kuīsǔn", "mengalami kerugian")
        )
    ),
    Exercise(
        id = "u244_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendirikan usaha",
        sentenceWithBlank = "创办 (________)",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        correctAnswer = "chuangban",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "b", "e", "i", "o", "d", "j"),
        audioToSpeak = "创办"
    ),
    Exercise(
        id = "u244_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperluas / ekspansi",
        sentenceWithBlank = "扩展 (________)",
        targetHanzi = "扩展",
        targetPinyin = "kuòzhǎn",
        correctAnswer = "kuozhan",
        keyboardKeys = listOf("k", "u", "o", "z", "h", "a", "n", "e", "i", "b", "d", "g"),
        audioToSpeak = "扩展"
    ),
    Exercise(
        id = "u244_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 计划 明年 把 业务 扩展 到 东南亚",
        targetPinyin = "Gōngsī jìhuà míngnián bǎ yèwù kuòzhǎn dào Dōngnányà",
        targetTranslation = "Perusahaan berencana memperluas bisnis ke Asia Tenggara tahun depan.",
        options = listOf(
            "Perusahaan berencana memperluas bisnis ke Asia Tenggara tahun depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perusahaan berencana memperluas bisnis ke Asia Tenggara tahun depan.",
        audioToSpeak = "公司计划明年把业务扩展到东南亚。"
    ),
    Exercise(
        id = "u244_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 读书 可以 不断 扩展 我们 的 视野",
        targetPinyin = "Duō dúshū kěyǐ búduàn kuòzhǎn wǒmen de shìyě",
        targetTranslation = "Banyak membaca dapat terus memperluas wawasan kita.",
        options = listOf(
            "Banyak membaca dapat terus memperluas wawasan kita.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak membaca dapat terus memperluas wawasan kita.",
        audioToSpeak = "多读书可以不断扩展我们的视野。"
    ),
    Exercise(
        id = "u244_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公司 计划 明年 把 业务 扩展 到 东南亚",
        targetPinyin = "Gōngsī jìhuà míngnián bǎ yèwù kuòzhǎn dào Dōngnányà",
        targetTranslation = "Perusahaan berencana memperluas bisnis ke Asia Tenggara tahun depan.",
        sentenceWithBlank = "Arti dari 「创办」 adalah ________.",
        options = listOf("mendirikan usaha", "mengalami kerugian", "memperluas", "pabrikan"),
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "公司计划明年把业务扩展到东南亚。"
    ),
    Exercise(
        id = "u244_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan berencana memperluas bisnis ke Asia Tenggara tahun depan.",
        targetHanzi = "公司 计划 明年 把 业务 扩展 到 东南亚",
        targetPinyin = "Gōngsī jìhuà míngnián bǎ yèwù kuòzhǎn dào Dōngnányà",
        wordChips = listOf("东南亚:Dōngnányà", "计划:jìhuà", "扩展:kuòzhǎn", "业务:yèwù", "明年:míngnián", "公司:Gōngsī", "把:bǎ", "到:dào"),
        correctAnswer = "公司,计划,明年,把,业务,扩展,到,东南亚",
        illustrationRes = 0,
        audioToSpeak = "公司计划明年把业务扩展到东南亚。"
    ),
    Exercise(
        id = "u244_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Banyak membaca dapat terus memperluas wawasan kita.",
        targetHanzi = "多 读书 可以 不断 扩展 我们 的 视野",
        targetPinyin = "Duō dúshū kěyǐ búduàn kuòzhǎn wǒmen de shìyě",
        wordChips = listOf("读书:dúshū", "我们:wǒmen", "的:de", "可以:kěyǐ", "扩展:kuòzhǎn", "多:Duō", "视野:shìyě", "不断:búduàn"),
        correctAnswer = "多,读书,可以,不断,扩展,我们,的,视野",
        audioToSpeak = "多读书可以不断扩展我们的视野。"
    )
)
