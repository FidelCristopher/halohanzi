package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 21 - Stage 1: Masuk & Masuk ke Sini
 * Kosakata: 进 (jìn), 进来 (jìnlái)
 */

val bab21Stage1Part1Exercises = listOf(
    Exercise(
        id = "u21_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请进别客气",
        targetPinyin = "Qǐng jìn bié kèqi",
        targetTranslation = "Silakan masuk, jangan sungkan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("别:bié", "客气:kèqi", "请:Qǐng", "进:jìn"),
        correctAnswer = "请,进,别,客气",
        audioToSpeak = "请进别客气。"
    ),
    Exercise(
        id = "u21_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面冷快进来吧",
        targetPinyin = "Wàimiàn lěng kuài jìnlái ba",
        targetTranslation = "Di luar dingin, cepat masuk ke sini.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("快:kuài", "进来:jìnlái", "外面:Wàimiàn", "吧:ba", "冷:lěng"),
        correctAnswer = "外面,冷,快,进来,吧",
        audioToSpeak = "外面冷快进来吧。"
    ),
    Exercise(
        id = "u21_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请进别客气",
        targetPinyin = "Qǐng jìn bié kèqi",
        targetTranslation = "Silakan masuk, jangan sungkan.",
        sentenceWithBlank = "____ 进 别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "客气:kèqi", "别:bié", "进:jìn"),
        correctAnswer = "请,客气",
        audioToSpeak = "请进别客气。"
    ),
    Exercise(
        id = "u21_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面冷快进来吧",
        targetPinyin = "Wàimiàn lěng kuài jìnlái ba",
        targetTranslation = "Di luar dingin, cepat masuk ke sini.",
        sentenceWithBlank = "____ 冷 快 进来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "吧:ba", "快:kuài", "进来:jìnlái"),
        correctAnswer = "外面,吧",
        audioToSpeak = "外面冷快进来吧。"
    ),
    Exercise(
        id = "u21_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s1_p1_p1_4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u21_s1_p1_p1_1", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s1_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u21_s1_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u21_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s1_p1_p2_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u21_s1_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u21_s1_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u21_s1_p1_p2_1", "masuk ke sini", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u21_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进去",
        targetPinyin = "jìnqù",
        targetTranslation = "masuk ke sana",
        correctAnswer = "masuk ke sana",
        audioToSpeak = "进去",
        pictureOptions = listOf(
            PictureOption("u21_s1_p1_q3_pc1_opt1", "masuk ke sana", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s1_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u21_s1_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u21_s1_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u21_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出",
        targetPinyin = "chū",
        targetTranslation = "keluar",
        correctAnswer = "keluar",
        audioToSpeak = "出",
        pictureOptions = listOf(
            PictureOption("u21_s1_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u21_s1_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u21_s1_p1_q3_pc2_opt2", "keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u21_s1_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u21_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s1_p1_q3_1", "进", "jìn", "masuk"),
            MatchPairItem("u21_s1_p1_q3_2", "进来", "jìnlái", "masuk ke sini"),
            MatchPairItem("u21_s1_p1_q3_3", "进去", "jìnqù", "masuk ke sana"),
            MatchPairItem("u21_s1_p1_q3_4", "出", "chū", "keluar")
        )
    ),
    Exercise(
        id = "u21_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk",
        sentenceWithBlank = "进 (________)",
        targetHanzi = "进",
        targetPinyin = "jìn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "进"
    ),
    Exercise(
        id = "u21_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk ke sini",
        sentenceWithBlank = "进来 (________)",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        correctAnswer = "jinlai",
        keyboardKeys = listOf("j", "i", "n", "l", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "进来"
    ),
    Exercise(
        id = "u21_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 进 别 客气",
        targetPinyin = "Qǐng jìn bié kèqi",
        targetTranslation = "Silakan masuk, jangan sungkan.",
        options = listOf(
            "Silakan masuk, jangan sungkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan masuk, jangan sungkan.",
        audioToSpeak = "请进别客气。"
    ),
    Exercise(
        id = "u21_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 冷 快 进来 吧",
        targetPinyin = "Wàimiàn lěng kuài jìnlái ba",
        targetTranslation = "Di luar dingin, cepat masuk ke sini.",
        options = listOf(
            "Di luar dingin, cepat masuk ke sini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar dingin, cepat masuk ke sini.",
        audioToSpeak = "外面冷快进来吧。"
    ),
    Exercise(
        id = "u21_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 进 别 客气",
        targetPinyin = "Qǐng jìn bié kèqi",
        targetTranslation = "Silakan masuk, jangan sungkan.",
        sentenceWithBlank = "Silakan ________, jangan sungkan.",
        options = listOf("masuk", "masuk ke sini", "keluar", "masuk ke sana"),
        correctAnswer = "masuk",
        audioToSpeak = "请进别客气。"
    ),
    Exercise(
        id = "u21_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan masuk, jangan sungkan.",
        targetHanzi = "请 进 别 客气",
        targetPinyin = "Qǐng jìn bié kèqi",
        wordChips = listOf("别:bié", "客气:kèqi", "请:Qǐng", "进:jìn"),
        correctAnswer = "请,进,别,客气",
        illustrationRes = 0,
        audioToSpeak = "请进别客气。"
    ),
    Exercise(
        id = "u21_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar dingin, cepat masuk ke sini.",
        targetHanzi = "外面 冷 快 进来 吧",
        targetPinyin = "Wàimiàn lěng kuài jìnlái ba",
        wordChips = listOf("快:kuài", "进来:jìnlái", "外面:Wàimiàn", "吧:ba", "冷:lěng"),
        correctAnswer = "外面,冷,快,进来,吧",
        audioToSpeak = "外面冷快进来吧。"
    )
)

val bab21Stage1Part2Exercises = listOf(
    Exercise(
        id = "u21_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s1_p2_p1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u21_s1_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u21_s1_p2_p1_1", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s1_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u21_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s1_p2_p2_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u21_s1_p2_p2_1", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s1_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u21_s1_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u21_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进去",
        targetPinyin = "jìnqù",
        targetTranslation = "masuk ke sana",
        correctAnswer = "masuk ke sana",
        audioToSpeak = "进去",
        pictureOptions = listOf(
            PictureOption("u21_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u21_s1_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u21_s1_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u21_s1_p2_q3_pc1_opt1", "masuk ke sana", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u21_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出",
        targetPinyin = "chū",
        targetTranslation = "keluar",
        correctAnswer = "keluar",
        audioToSpeak = "出",
        pictureOptions = listOf(
            PictureOption("u21_s1_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u21_s1_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u21_s1_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u21_s1_p2_q3_pc2_opt1", "keluar", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u21_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s1_p2_q3_1", "进", "jìn", "masuk"),
            MatchPairItem("u21_s1_p2_q3_2", "进来", "jìnlái", "masuk ke sini"),
            MatchPairItem("u21_s1_p2_q3_3", "进去", "jìnqù", "masuk ke sana"),
            MatchPairItem("u21_s1_p2_q3_4", "出", "chū", "keluar")
        )
    ),
    Exercise(
        id = "u21_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk",
        sentenceWithBlank = "进 (________)",
        targetHanzi = "进",
        targetPinyin = "jìn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "进"
    ),
    Exercise(
        id = "u21_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk ke sini",
        sentenceWithBlank = "进来 (________)",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        correctAnswer = "jinlai",
        keyboardKeys = listOf("j", "i", "n", "l", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "进来"
    ),
    Exercise(
        id = "u21_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进门 前请 先 敲 一下 门",
        targetPinyin = "Jìnmén qiánqǐng xiān qiāo yíxià mén",
        targetTranslation = "Sebelum masuk pintu harap ketuk pintu terlebih dahulu.",
        options = listOf(
            "Sebelum masuk pintu harap ketuk pintu terlebih dahulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum masuk pintu harap ketuk pintu terlebih dahulu.",
        audioToSpeak = "进门前请先敲一下门。"
    ),
    Exercise(
        id = "u21_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "门没 锁你 直接 推门 进来 就行",
        targetPinyin = "Ménméi suǒnǐ zhíjiē tuīmén jìnlái jiùxíng",
        targetTranslation = "Pintunya tidak dikunci, langsung dorong masuk saja.",
        options = listOf(
            "Pintunya tidak dikunci, langsung dorong masuk saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pintunya tidak dikunci, langsung dorong masuk saja.",
        audioToSpeak = "门没锁你直接推门进来就行。"
    ),
    Exercise(
        id = "u21_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "进门 前请 先 敲 一下 门",
        targetPinyin = "Jìnmén qiánqǐng xiān qiāo yíxià mén",
        targetTranslation = "Sebelum masuk pintu harap ketuk pintu terlebih dahulu.",
        sentenceWithBlank = "Sebelum ________ pintu harap ketuk pintu terlebih dahulu.",
        options = listOf("keluar", "masuk ke sini", "masuk ke sana", "masuk"),
        correctAnswer = "masuk",
        audioToSpeak = "进门前请先敲一下门。"
    ),
    Exercise(
        id = "u21_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum masuk pintu harap ketuk pintu terlebih dahulu.",
        targetHanzi = "进门 前请 先 敲 一下 门",
        targetPinyin = "Jìnmén qiánqǐng xiān qiāo yíxià mén",
        wordChips = listOf("门:mén", "敲:qiāo", "前请:qiánqǐng", "进门:Jìnmén", "一下:yíxià", "先:xiān"),
        correctAnswer = "进门,前请,先,敲,一下,门",
        illustrationRes = 0,
        audioToSpeak = "进门前请先敲一下门。"
    ),
    Exercise(
        id = "u21_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pintunya tidak dikunci, langsung dorong masuk saja.",
        targetHanzi = "门没 锁你 直接 推门 进来 就行",
        targetPinyin = "Ménméi suǒnǐ zhíjiē tuīmén jìnlái jiùxíng",
        wordChips = listOf("直接:zhíjiē", "就行:jiùxíng", "锁你:suǒnǐ", "进来:jìnlái", "门没:Ménméi", "推门:tuīmén"),
        correctAnswer = "门没,锁你,直接,推门,进来,就行",
        audioToSpeak = "门没锁你直接推门进来就行。"
    )
)
