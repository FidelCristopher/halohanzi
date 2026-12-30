package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 2: Ruang Kelas & Tahun Ajaran Baru
 * Kosakata: 教室 (jiàoshì), 开学 (kāixué)
 */

val bab24Stage2Part1Exercises = listOf(
    Exercise(
        id = "u24_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教室里非常明亮",
        targetPinyin = "Jiàoshì lǐ fēicháng míngliàng",
        targetTranslation = "Di dalam ruang kelas sangat terang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "明亮:míngliàng", "教室:Jiàoshì", "里:lǐ"),
        correctAnswer = "教室,里,非常,明亮",
        audioToSpeak = "教室里非常明亮。"
    ),
    Exercise(
        id = "u24_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "九月一号开学",
        targetPinyin = "Jiǔ yuè yī hào kāixué",
        targetTranslation = "Tanggal satu September masuk sekolah.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("九:Jiǔ", "号:hào", "月:yuè", "一:yī", "开学:kāixué"),
        correctAnswer = "九,月,一,号,开学",
        audioToSpeak = "九月一号开学。"
    ),
    Exercise(
        id = "u24_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教室里非常明亮",
        targetPinyin = "Jiàoshì lǐ fēicháng míngliàng",
        targetTranslation = "Di dalam ruang kelas sangat terang.",
        sentenceWithBlank = "____ 里 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教室:Jiàoshì", "明亮:míngliàng", "非常:fēicháng", "里:lǐ"),
        correctAnswer = "教室,明亮",
        audioToSpeak = "教室里非常明亮。"
    ),
    Exercise(
        id = "u24_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "九月一号开学",
        targetPinyin = "Jiǔ yuè yī hào kāixué",
        targetTranslation = "Tanggal satu September masuk sekolah.",
        sentenceWithBlank = "____ 月 一 号 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("九:Jiǔ", "开学:kāixué", "号:hào", "月:yuè"),
        correctAnswer = "九,开学",
        audioToSpeak = "九月一号开学。"
    ),
    Exercise(
        id = "u24_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教室",
        targetPinyin = "jiàoshì",
        targetTranslation = "ruang kelas",
        correctAnswer = "ruang kelas",
        audioToSpeak = "教室",
        pictureOptions = listOf(
            PictureOption("u24_s2_p1_p1_1", "ruang kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s2_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u24_s2_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u24_s2_p1_p1_3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u24_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开学",
        targetPinyin = "kāixué",
        targetTranslation = "masuk sekolah / awal semester",
        correctAnswer = "masuk sekolah / awal semester",
        audioToSpeak = "开学",
        pictureOptions = listOf(
            PictureOption("u24_s2_p1_p2_1", "masuk sekolah / awal semester", "", R.drawable.art_edu_school, true),
            PictureOption("u24_s2_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u24_s2_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u24_s2_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u24_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s2_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u24_s2_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u24_s2_p1_q3_pc1_opt1", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s2_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u24_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s2_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u24_s2_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u24_s2_p1_q3_pc2_opt4", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s2_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u24_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s2_p1_q3_1", "教室", "jiàoshì", "ruang kelas"),
            MatchPairItem("u24_s2_p1_q3_2", "开学", "kāixué", "masuk sekolah / awal semester"),
            MatchPairItem("u24_s2_p1_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s2_p1_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang kelas",
        sentenceWithBlank = "教室 (________)",
        targetHanzi = "教室",
        targetPinyin = "jiàoshì",
        correctAnswer = "jiaoshi",
        keyboardKeys = listOf("j", "i", "a", "o", "s", "h", "e", "u", "b", "d", "g", "l"),
        audioToSpeak = "教室"
    ),
    Exercise(
        id = "u24_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk sekolah / awal semester",
        sentenceWithBlank = "开学 (________)",
        targetHanzi = "开学",
        targetPinyin = "kāixué",
        correctAnswer = "kaixue",
        keyboardKeys = listOf("k", "a", "i", "x", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "开学"
    ),
    Exercise(
        id = "u24_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教室 里 非常 明亮",
        targetPinyin = "Jiàoshì lǐ fēicháng míngliàng",
        targetTranslation = "Di dalam ruang kelas sangat terang.",
        options = listOf(
            "Di dalam ruang kelas sangat terang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam ruang kelas sangat terang.",
        audioToSpeak = "教室里非常明亮。"
    ),
    Exercise(
        id = "u24_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "九 月 一 号 开学",
        targetPinyin = "Jiǔ yuè yī hào kāixué",
        targetTranslation = "Tanggal satu September masuk sekolah.",
        options = listOf(
            "Tanggal satu September masuk sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tanggal satu September masuk sekolah.",
        audioToSpeak = "九月一号开学。"
    ),
    Exercise(
        id = "u24_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "教室 里 非常 明亮",
        targetPinyin = "Jiàoshì lǐ fēicháng míngliàng",
        targetTranslation = "Di dalam ruang kelas sangat terang.",
        sentenceWithBlank = "Di dalam ________ sangat terang.",
        options = listOf("kelas", "SMA", "ruang kelas", "masuk sekolah"),
        correctAnswer = "ruang kelas",
        audioToSpeak = "教室里非常明亮。"
    ),
    Exercise(
        id = "u24_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam ruang kelas sangat terang.",
        targetHanzi = "教室 里 非常 明亮",
        targetPinyin = "Jiàoshì lǐ fēicháng míngliàng",
        wordChips = listOf("非常:fēicháng", "明亮:míngliàng", "教室:Jiàoshì", "里:lǐ"),
        correctAnswer = "教室,里,非常,明亮",
        illustrationRes = 0,
        audioToSpeak = "教室里非常明亮。"
    ),
    Exercise(
        id = "u24_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tanggal satu September masuk sekolah.",
        targetHanzi = "九 月 一 号 开学",
        targetPinyin = "Jiǔ yuè yī hào kāixué",
        wordChips = listOf("九:Jiǔ", "号:hào", "月:yuè", "一:yī", "开学:kāixué"),
        correctAnswer = "九,月,一,号,开学",
        audioToSpeak = "九月一号开学。"
    )
)

val bab24Stage2Part2Exercises = listOf(
    Exercise(
        id = "u24_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教室",
        targetPinyin = "jiàoshì",
        targetTranslation = "ruang kelas",
        correctAnswer = "ruang kelas",
        audioToSpeak = "教室",
        pictureOptions = listOf(
            PictureOption("u24_s2_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u24_s2_p2_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u24_s2_p2_p1_1", "ruang kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s2_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u24_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开学",
        targetPinyin = "kāixué",
        targetTranslation = "masuk sekolah / awal semester",
        correctAnswer = "masuk sekolah / awal semester",
        audioToSpeak = "开学",
        pictureOptions = listOf(
            PictureOption("u24_s2_p2_p2_1", "masuk sekolah / awal semester", "", R.drawable.art_edu_school, true),
            PictureOption("u24_s2_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u24_s2_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u24_s2_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u24_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s2_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u24_s2_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u24_s2_p2_q3_pc1_opt1", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s2_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u24_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s2_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u24_s2_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u24_s2_p2_q3_pc2_opt4", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s2_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u24_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s2_p2_q3_1", "教室", "jiàoshì", "ruang kelas"),
            MatchPairItem("u24_s2_p2_q3_2", "开学", "kāixué", "masuk sekolah / awal semester"),
            MatchPairItem("u24_s2_p2_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s2_p2_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang kelas",
        sentenceWithBlank = "教室 (________)",
        targetHanzi = "教室",
        targetPinyin = "jiàoshì",
        correctAnswer = "jiaoshi",
        keyboardKeys = listOf("j", "i", "a", "o", "s", "h", "e", "u", "b", "d", "g", "l"),
        audioToSpeak = "教室"
    ),
    Exercise(
        id = "u24_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk sekolah / awal semester",
        sentenceWithBlank = "开学 (________)",
        targetHanzi = "开学",
        targetPinyin = "kāixué",
        correctAnswer = "kaixue",
        keyboardKeys = listOf("k", "a", "i", "x", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "开学"
    ),
    Exercise(
        id = "u24_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下课 后请 把 教室 的灯 关掉",
        targetPinyin = "Xiàkè hòuqǐng bǎ jiàoshì dedēng guāndiào",
        targetTranslation = "Setelah kelas selesai harap matikan lampu ruang kelas.",
        options = listOf(
            "Setelah kelas selesai harap matikan lampu ruang kelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kelas selesai harap matikan lampu ruang kelas.",
        audioToSpeak = "下课后请把教室的灯关掉。"
    ),
    Exercise(
        id = "u24_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快开学 了我 买了 几本 新 笔记本",
        targetPinyin = "Kuàikāixué lewǒ mǎile jǐběn xīn bǐjìběn",
        targetTranslation = "Sebentar lagi masuk sekolah, saya beli beberapa buku catatan baru.",
        options = listOf(
            "Sebentar lagi masuk sekolah, saya beli beberapa buku catatan baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebentar lagi masuk sekolah, saya beli beberapa buku catatan baru.",
        audioToSpeak = "快开学了我买了几本新笔记本。"
    ),
    Exercise(
        id = "u24_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下课 后请 把 教室 的灯 关掉",
        targetPinyin = "Xiàkè hòuqǐng bǎ jiàoshì dedēng guāndiào",
        targetTranslation = "Setelah kelas selesai harap matikan lampu ruang kelas.",
        sentenceWithBlank = "Setelah kelas selesai harap matikan lampu ________.",
        options = listOf("SMA", "ruang kelas", "masuk sekolah", "kelas"),
        correctAnswer = "ruang kelas",
        audioToSpeak = "下课后请把教室的灯关掉。"
    ),
    Exercise(
        id = "u24_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah kelas selesai harap matikan lampu ruang kelas.",
        targetHanzi = "下课 后请 把 教室 的灯 关掉",
        targetPinyin = "Xiàkè hòuqǐng bǎ jiàoshì dedēng guāndiào",
        wordChips = listOf("关掉:guāndiào", "后请:hòuqǐng", "的灯:dedēng", "下课:Xiàkè", "教室:jiàoshì", "把:bǎ"),
        correctAnswer = "下课,后请,把,教室,的灯,关掉",
        illustrationRes = 0,
        audioToSpeak = "下课后请把教室的灯关掉。"
    ),
    Exercise(
        id = "u24_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebentar lagi masuk sekolah, saya beli beberapa buku catatan baru.",
        targetHanzi = "快开学 了我 买了 几本 新 笔记本",
        targetPinyin = "Kuàikāixué lewǒ mǎile jǐběn xīn bǐjìběn",
        wordChips = listOf("笔记本:bǐjìběn", "几本:jǐběn", "了我:lewǒ", "买了:mǎile", "新:xīn", "快开学:Kuàikāixué"),
        correctAnswer = "快开学,了我,买了,几本,新,笔记本",
        audioToSpeak = "快开学了我买了几本新笔记本。"
    )
)
