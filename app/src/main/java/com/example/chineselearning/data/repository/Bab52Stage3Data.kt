package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 52 - Stage 3: Bertemu Kebetulan, Bangkit & Mengerjakan
 * Kosakata: 遇见 (yùjiàn), 起 (qǐ), 干 (gàn)
 */

val bab52Stage3Part1Exercises = listOf(
    Exercise(
        id = "u52_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在书店巧合遇见老同学",
        targetPinyin = "Zàishūdiàn qiǎohé yùjiàn lǎo tóngxué",
        targetTranslation = "Di toko buku kebetulan bertemu teman lama.",
        dialogueSpeakerText = "周末你在家干什么呢",
        dialogueSpeakerPinyin = "Zhōumò nǐzài jiāgàn shénme ne",
        dialogueBlankIsFirst = true,
        wordChips = listOf("遇见:yùjiàn", "同学:tóngxué", "老:lǎo", "巧合:qiǎohé", "在书店:Zàishūdiàn"),
        correctAnswer = "在书店,巧合,遇见,老,同学",
        audioToSpeak = "在书店巧合遇见老同学。"
    ),
    Exercise(
        id = "u52_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末你在家干什么呢",
        targetPinyin = "Zhōumò nǐzài jiāgàn shénme ne",
        targetTranslation = "Akhir pekan kamu sedang mengerjakan apa di rumah?",
        dialogueSpeakerText = "在书店巧合遇见老同学",
        dialogueSpeakerPinyin = "Zàishūdiàn qiǎohé yùjiàn lǎo tóngxué",
        dialogueBlankIsFirst = false,
        wordChips = listOf("什么:shénme", "周末:Zhōumò", "家干:jiāgàn", "呢:ne", "你在:nǐzài"),
        correctAnswer = "周末,你在,家干,什么,呢",
        audioToSpeak = "周末你在家干什么呢。"
    ),
    Exercise(
        id = "u52_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在书店巧合遇见老同学",
        targetPinyin = "Zàishūdiàn qiǎohé yùjiàn lǎo tóngxué",
        targetTranslation = "Di toko buku kebetulan bertemu teman lama.",
        sentenceWithBlank = "____ 巧合 遇见 老 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在书店:Zàishūdiàn", "同学:tóngxué", "遇见:yùjiàn", "老:lǎo"),
        correctAnswer = "在书店,同学",
        audioToSpeak = "在书店巧合遇见老同学。"
    ),
    Exercise(
        id = "u52_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末你在家干什么呢",
        targetPinyin = "Zhōumò nǐzài jiāgàn shénme ne",
        targetTranslation = "Akhir pekan kamu sedang mengerjakan apa di rumah?",
        sentenceWithBlank = "____ 你在 家干 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "呢:ne", "什么:shénme", "家干:jiāgàn"),
        correctAnswer = "周末,呢",
        audioToSpeak = "周末你在家干什么呢。"
    ),
    Exercise(
        id = "u52_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遇见",
        targetPinyin = "yùjiàn",
        targetTranslation = "bertemu kebetulan",
        correctAnswer = "bertemu kebetulan",
        audioToSpeak = "遇见",
        pictureOptions = listOf(
            PictureOption("u52_s3_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u52_s3_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u52_s3_p1_p1_1", "bertemu kebetulan", "", R.drawable.art_two_friends, true),
            PictureOption("u52_s3_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u52_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起",
        targetPinyin = "qǐ",
        targetTranslation = "bangkit / bangun",
        correctAnswer = "bangkit / bangun",
        audioToSpeak = "起",
        pictureOptions = listOf(
            PictureOption("u52_s3_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u52_s3_p1_p2_1", "bangkit / bangun", "", R.drawable.art_sun_morning, true),
            PictureOption("u52_s3_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u52_s3_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u52_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s3_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u52_s3_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s3_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u52_s3_p1_q3_pc1_opt3", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u52_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s3_p1_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u52_s3_p1_q3_pc2_opt2", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s3_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u52_s3_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u52_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p1_q3_1", "遇见", "yùjiàn", "bertemu kebetulan"),
            MatchPairItem("u52_s3_p1_q3_2", "起", "qǐ", "bangkit / bangun"),
            MatchPairItem("u52_s3_p1_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s3_p1_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu kebetulan",
        sentenceWithBlank = "遇见 (________)",
        targetHanzi = "遇见",
        targetPinyin = "yùjiàn",
        correctAnswer = "yujian",
        keyboardKeys = listOf("y", "u", "j", "i", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "遇见"
    ),
    Exercise(
        id = "u52_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangkit / bangun",
        sentenceWithBlank = "起 (________)",
        targetHanzi = "起",
        targetPinyin = "qǐ",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "起"
    ),
    Exercise(
        id = "u52_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在书店 巧合 遇见 老 同学",
        targetPinyin = "Zàishūdiàn qiǎohé yùjiàn lǎo tóngxué",
        targetTranslation = "Di toko buku kebetulan bertemu teman lama.",
        options = listOf(
            "Di toko buku kebetulan bertemu teman lama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di toko buku kebetulan bertemu teman lama.",
        audioToSpeak = "在书店巧合遇见老同学。"
    ),
    Exercise(
        id = "u52_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 你在 家干 什么 呢",
        targetPinyin = "Zhōumò nǐzài jiāgàn shénme ne",
        targetTranslation = "Akhir pekan kamu sedang mengerjakan apa di rumah?",
        options = listOf(
            "Akhir pekan kamu sedang mengerjakan apa di rumah?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kamu sedang mengerjakan apa di rumah?",
        audioToSpeak = "周末你在家干什么呢。"
    ),
    Exercise(
        id = "u52_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "在书店 巧合 遇见 老 同学",
        targetPinyin = "Zàishūdiàn qiǎohé yùjiàn lǎo tóngxué",
        targetTranslation = "Di toko buku kebetulan bertemu teman lama.",
        sentenceWithBlank = "Arti dari 「遇见」 adalah ________.",
        options = listOf("partikel disposisi bǎ", "berubah menjadi", "bertemu kebetulan", "oleh (penanda pasif)"),
        correctAnswer = "bertemu kebetulan",
        audioToSpeak = "在书店巧合遇见老同学。"
    ),
    Exercise(
        id = "u52_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di toko buku kebetulan bertemu teman lama.",
        targetHanzi = "在书店 巧合 遇见 老 同学",
        targetPinyin = "Zàishūdiàn qiǎohé yùjiàn lǎo tóngxué",
        wordChips = listOf("遇见:yùjiàn", "同学:tóngxué", "老:lǎo", "巧合:qiǎohé", "在书店:Zàishūdiàn"),
        correctAnswer = "在书店,巧合,遇见,老,同学",
        illustrationRes = 0,
        audioToSpeak = "在书店巧合遇见老同学。"
    ),
    Exercise(
        id = "u52_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan kamu sedang mengerjakan apa di rumah?",
        targetHanzi = "周末 你在 家干 什么 呢",
        targetPinyin = "Zhōumò nǐzài jiāgàn shénme ne",
        wordChips = listOf("什么:shénme", "周末:Zhōumò", "家干:jiāgàn", "呢:ne", "你在:nǐzài"),
        correctAnswer = "周末,你在,家干,什么,呢",
        audioToSpeak = "周末你在家干什么呢。"
    )
)

val bab52Stage3Part2Exercises = listOf(
    Exercise(
        id = "u52_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起",
        targetPinyin = "qǐ",
        targetTranslation = "bangkit / bangun",
        correctAnswer = "bangkit / bangun",
        audioToSpeak = "起",
        pictureOptions = listOf(
            PictureOption("u52_s3_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u52_s3_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u52_s3_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u52_s3_p2_p1_1", "bangkit / bangun", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u52_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干",
        targetPinyin = "gàn",
        targetTranslation = "bekerja / mengerjakan",
        correctAnswer = "bekerja / mengerjakan",
        audioToSpeak = "干",
        pictureOptions = listOf(
            PictureOption("u52_s3_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u52_s3_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u52_s3_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u52_s3_p2_p2_1", "bekerja / mengerjakan", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u52_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s3_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u52_s3_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u52_s3_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u52_s3_p2_q3_pc1_opt2", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u52_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s3_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u52_s3_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u52_s3_p2_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u52_s3_p2_q3_pc2_opt4", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u52_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p2_q3_1", "起", "qǐ", "bangkit / bangun"),
            MatchPairItem("u52_s3_p2_q3_2", "干", "gàn", "bekerja / mengerjakan"),
            MatchPairItem("u52_s3_p2_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s3_p2_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangkit / bangun",
        sentenceWithBlank = "起 (________)",
        targetHanzi = "起",
        targetPinyin = "qǐ",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "起"
    ),
    Exercise(
        id = "u52_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja / mengerjakan",
        sentenceWithBlank = "干 (________)",
        targetHanzi = "干",
        targetPinyin = "gàn",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "干"
    ),
    Exercise(
        id = "u52_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天早上买 早餐时 竟然在街角 遇见了 小学 班主任",
        targetPinyin = "Jīntiānzǎoshangmǎi zǎocānshí jìngránzàijiējiǎo yùjiànle xiǎoxué bānzhǔrèn",
        targetTranslation = "Pagi ini saat beli sarapan ternyata bertemu wali kelas SD di sudut jalan.",
        options = listOf(
            "Pagi ini saat beli sarapan ternyata bertemu wali kelas SD di sudut jalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi ini saat beli sarapan ternyata bertemu wali kelas SD di sudut jalan.",
        audioToSpeak = "今天早上买早餐时竟然在街角遇见了小学班主任。"
    ),
    Exercise(
        id = "u52_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从明天 起我打算 每天 提前半 小时起床 晨跑",
        targetPinyin = "Cóngmíngtiān qǐwǒdǎsuàn měitiān tíqiánbàn xiǎoshíqǐchuáng chénpǎo",
        targetTranslation = "Mulai besok saya berencana bangun setengah jam lebih awal untuk lari pagi.",
        options = listOf(
            "Mulai besok saya berencana bangun setengah jam lebih awal untuk lari pagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mulai besok saya berencana bangun setengah jam lebih awal untuk lari pagi.",
        audioToSpeak = "从明天起我打算每天提前半小时起床晨跑。"
    ),
    Exercise(
        id = "u52_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天早上买 早餐时 竟然在街角 遇见了 小学 班主任",
        targetPinyin = "Jīntiānzǎoshangmǎi zǎocānshí jìngránzàijiējiǎo yùjiànle xiǎoxué bānzhǔrèn",
        targetTranslation = "Pagi ini saat beli sarapan ternyata bertemu wali kelas SD di sudut jalan.",
        sentenceWithBlank = "Arti dari 「起」 adalah ________.",
        options = listOf("oleh (penanda pasif)", "berubah menjadi", "bangkit", "partikel disposisi bǎ"),
        correctAnswer = "bangkit",
        audioToSpeak = "今天早上买早餐时竟然在街角遇见了小学班主任。"
    ),
    Exercise(
        id = "u52_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi ini saat beli sarapan ternyata bertemu wali kelas SD di sudut jalan.",
        targetHanzi = "今天早上买 早餐时 竟然在街角 遇见了 小学 班主任",
        targetPinyin = "Jīntiānzǎoshangmǎi zǎocānshí jìngránzàijiējiǎo yùjiànle xiǎoxué bānzhǔrèn",
        wordChips = listOf("早餐时:zǎocānshí", "竟然在街角:jìngránzàijiējiǎo", "遇见了:yùjiànle", "今天早上买:Jīntiānzǎoshangmǎi", "小学:xiǎoxué", "班主任:bānzhǔrèn"),
        correctAnswer = "今天早上买,早餐时,竟然在街角,遇见了,小学,班主任",
        illustrationRes = 0,
        audioToSpeak = "今天早上买早餐时竟然在街角遇见了小学班主任。"
    ),
    Exercise(
        id = "u52_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mulai besok saya berencana bangun setengah jam lebih awal untuk lari pagi.",
        targetHanzi = "从明天 起我打算 每天 提前半 小时起床 晨跑",
        targetPinyin = "Cóngmíngtiān qǐwǒdǎsuàn měitiān tíqiánbàn xiǎoshíqǐchuáng chénpǎo",
        wordChips = listOf("起我打算:qǐwǒdǎsuàn", "晨跑:chénpǎo", "提前半:tíqiánbàn", "从明天:Cóngmíngtiān", "每天:měitiān", "小时起床:xiǎoshíqǐchuáng"),
        correctAnswer = "从明天,起我打算,每天,提前半,小时起床,晨跑",
        audioToSpeak = "从明天起我打算每天提前半小时起床晨跑。"
    )
)
