package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 45 - Stage 3: Memeriksa, Merasa & Lahir
 * Kosakata: 检查 (jiǎnchá), 感到 (gǎndào), 出生 (chūshēng)
 */

val bab45Stage3Part1Exercises = listOf(
    Exercise(
        id = "u45_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每年最好做一次体检检查",
        targetPinyin = "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá",
        targetTranslation = "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.",
        dialogueSpeakerText = "听完好消息我感到很开心",
        dialogueSpeakerPinyin = "Tīngwán hǎoxiāoxi wǒgǎndào hěn kāixīn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("体检:tǐjiǎn", "检查:jiǎnchá", "每年:Měinián", "最好做:zuìhǎozuò", "一次:yícì"),
        correctAnswer = "每年,最好做,一次,体检,检查",
        audioToSpeak = "每年最好做一次体检检查。"
    ),
    Exercise(
        id = "u45_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听完好消息我感到很开心",
        targetPinyin = "Tīngwán hǎoxiāoxi wǒgǎndào hěn kāixīn",
        targetTranslation = "Mendengar kabar baik itu saya merasa sangat gembira.",
        dialogueSpeakerText = "每年最好做一次体检检查",
        dialogueSpeakerPinyin = "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "开心:kāixīn", "听完:Tīngwán", "好消息:hǎoxiāoxi", "我感到:wǒgǎndào"),
        correctAnswer = "听完,好消息,我感到,很,开心",
        audioToSpeak = "听完好消息我感到很开心。"
    ),
    Exercise(
        id = "u45_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每年最好做一次体检检查",
        targetPinyin = "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá",
        targetTranslation = "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.",
        sentenceWithBlank = "____ 最好做 一次 体检 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每年:Měinián", "检查:jiǎnchá", "体检:tǐjiǎn", "最好做:zuìhǎozuò"),
        correctAnswer = "每年,检查",
        audioToSpeak = "每年最好做一次体检检查。"
    ),
    Exercise(
        id = "u45_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听完好消息我感到很开心",
        targetPinyin = "Tīngwán hǎoxiāoxi wǒgǎndào hěn kāixīn",
        targetTranslation = "Mendengar kabar baik itu saya merasa sangat gembira.",
        sentenceWithBlank = "____ 好消息 我感到 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听完:Tīngwán", "开心:kāixīn", "很:hěn", "好消息:hǎoxiāoxi"),
        correctAnswer = "听完,开心",
        audioToSpeak = "听完好消息我感到很开心。"
    ),
    Exercise(
        id = "u45_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检查",
        targetPinyin = "jiǎnchá",
        targetTranslation = "memeriksa / check-up",
        correctAnswer = "memeriksa / check-up",
        audioToSpeak = "检查",
        pictureOptions = listOf(
            PictureOption("u45_s3_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u45_s3_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u45_s3_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u45_s3_p1_p1_1", "memeriksa / check-up", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u45_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感到",
        targetPinyin = "gǎndào",
        targetTranslation = "merasa / merasakan",
        correctAnswer = "merasa / merasakan",
        audioToSpeak = "感到",
        pictureOptions = listOf(
            PictureOption("u45_s3_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u45_s3_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u45_s3_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u45_s3_p1_p2_1", "merasa / merasakan", "", R.drawable.art_expr_hmm_think, true)
        )
    ),
    Exercise(
        id = "u45_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s3_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u45_s3_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u45_s3_p1_q3_pc1_opt2", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s3_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u45_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s3_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u45_s3_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u45_s3_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u45_s3_p1_q3_pc2_opt1", "rawat inap", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u45_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p1_q3_1", "检查", "jiǎnchá", "memeriksa / check-up"),
            MatchPairItem("u45_s3_p1_q3_2", "感到", "gǎndào", "merasa / merasakan"),
            MatchPairItem("u45_s3_p1_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s3_p1_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa / check-up",
        sentenceWithBlank = "检查 (________)",
        targetHanzi = "检查",
        targetPinyin = "jiǎnchá",
        correctAnswer = "jiancha",
        keyboardKeys = listOf("j", "i", "a", "n", "c", "h", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "检查"
    ),
    Exercise(
        id = "u45_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa / merasakan",
        sentenceWithBlank = "感到 (________)",
        targetHanzi = "感到",
        targetPinyin = "gǎndào",
        correctAnswer = "gandao",
        keyboardKeys = listOf("g", "a", "n", "d", "o", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "感到"
    ),
    Exercise(
        id = "u45_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每年 最好做 一次 体检 检查",
        targetPinyin = "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá",
        targetTranslation = "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.",
        options = listOf(
            "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.",
        audioToSpeak = "每年最好做一次体检检查。"
    ),
    Exercise(
        id = "u45_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听完 好消息 我感到 很 开心",
        targetPinyin = "Tīngwán hǎoxiāoxi wǒgǎndào hěn kāixīn",
        targetTranslation = "Mendengar kabar baik itu saya merasa sangat gembira.",
        options = listOf(
            "Mendengar kabar baik itu saya merasa sangat gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengar kabar baik itu saya merasa sangat gembira.",
        audioToSpeak = "听完好消息我感到很开心。"
    ),
    Exercise(
        id = "u45_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每年 最好做 一次 体检 检查",
        targetPinyin = "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá",
        targetTranslation = "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.",
        sentenceWithBlank = "Arti dari 「检查」 adalah ________.",
        options = listOf("keluar RS (sembuh)", "memeriksa", "rawat inap", "pasien"),
        correctAnswer = "memeriksa",
        audioToSpeak = "每年最好做一次体检检查。"
    ),
    Exercise(
        id = "u45_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.",
        targetHanzi = "每年 最好做 一次 体检 检查",
        targetPinyin = "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá",
        wordChips = listOf("体检:tǐjiǎn", "检查:jiǎnchá", "每年:Měinián", "最好做:zuìhǎozuò", "一次:yícì"),
        correctAnswer = "每年,最好做,一次,体检,检查",
        illustrationRes = 0,
        audioToSpeak = "每年最好做一次体检检查。"
    ),
    Exercise(
        id = "u45_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mendengar kabar baik itu saya merasa sangat gembira.",
        targetHanzi = "听完 好消息 我感到 很 开心",
        targetPinyin = "Tīngwán hǎoxiāoxi wǒgǎndào hěn kāixīn",
        wordChips = listOf("很:hěn", "开心:kāixīn", "听完:Tīngwán", "好消息:hǎoxiāoxi", "我感到:wǒgǎndào"),
        correctAnswer = "听完,好消息,我感到,很,开心",
        audioToSpeak = "听完好消息我感到很开心。"
    )
)

val bab45Stage3Part2Exercises = listOf(
    Exercise(
        id = "u45_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感到",
        targetPinyin = "gǎndào",
        targetTranslation = "merasa / merasakan",
        correctAnswer = "merasa / merasakan",
        audioToSpeak = "感到",
        pictureOptions = listOf(
            PictureOption("u45_s3_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u45_s3_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u45_s3_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u45_s3_p2_p1_1", "merasa / merasakan", "", R.drawable.art_expr_hmm_think, true)
        )
    ),
    Exercise(
        id = "u45_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出生",
        targetPinyin = "chūshēng",
        targetTranslation = "lahir",
        correctAnswer = "lahir",
        audioToSpeak = "出生",
        pictureOptions = listOf(
            PictureOption("u45_s3_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u45_s3_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u45_s3_p2_p2_1", "lahir", "", R.drawable.art_pos_out, true),
            PictureOption("u45_s3_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u45_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s3_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u45_s3_p2_q3_pc1_opt1", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s3_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u45_s3_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u45_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s3_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u45_s3_p2_q3_pc2_opt4", "rawat inap", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s3_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u45_s3_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u45_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p2_q3_1", "感到", "gǎndào", "merasa / merasakan"),
            MatchPairItem("u45_s3_p2_q3_2", "出生", "chūshēng", "lahir"),
            MatchPairItem("u45_s3_p2_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s3_p2_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa / merasakan",
        sentenceWithBlank = "感到 (________)",
        targetHanzi = "感到",
        targetPinyin = "gǎndào",
        correctAnswer = "gandao",
        keyboardKeys = listOf("g", "a", "n", "d", "o", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "感到"
    ),
    Exercise(
        id = "u45_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lahir",
        sentenceWithBlank = "出生 (________)",
        targetHanzi = "出生",
        targetPinyin = "chūshēng",
        correctAnswer = "chusheng",
        keyboardKeys = listOf("c", "h", "u", "s", "e", "n", "g", "a", "i", "o", "b", "d"),
        audioToSpeak = "出生"
    ),
    Exercise(
        id = "u45_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个可爱的 小宝宝 是去年 春天在 北京 出生的",
        targetPinyin = "Zhègèkěàide xiǎobǎobao shìqùnián chūntiānzài Běijīng chūshēngde",
        targetTranslation = "Bayi mungil lucu ini lahir musim semi tahun lalu di Beijing.",
        options = listOf(
            "Bayi mungil lucu ini lahir musim semi tahun lalu di Beijing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bayi mungil lucu ini lahir musim semi tahun lalu di Beijing.",
        audioToSpeak = "这个可爱的小宝宝是去年春天在北京出生的。"
    ),
    Exercise(
        id = "u45_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生仔细 检查后说 只是轻微 受凉休息 两天 就好了",
        targetPinyin = "Yīshēngzǐxì jiǎncháhòushuō zhǐshìqīngwēi shòuliángxiūxi liǎngtiān jiùhǎole",
        targetTranslation = "Setelah dokter memeriksa teliti, katanya hanya masuk angin ringan, istirahat dua hari sembuh.",
        options = listOf(
            "Setelah dokter memeriksa teliti, katanya hanya masuk angin ringan, istirahat dua hari sembuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah dokter memeriksa teliti, katanya hanya masuk angin ringan, istirahat dua hari sembuh.",
        audioToSpeak = "医生仔细检查后说只是轻微受凉休息两天就好了。"
    ),
    Exercise(
        id = "u45_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个可爱的 小宝宝 是去年 春天在 北京 出生的",
        targetPinyin = "Zhègèkěàide xiǎobǎobao shìqùnián chūntiānzài Běijīng chūshēngde",
        targetTranslation = "Bayi mungil lucu ini lahir musim semi tahun lalu di Beijing.",
        sentenceWithBlank = "Arti dari 「感到」 adalah ________.",
        options = listOf("keluar RS (sembuh)", "pasien", "rawat inap", "merasa"),
        correctAnswer = "merasa",
        audioToSpeak = "这个可爱的小宝宝是去年春天在北京出生的。"
    ),
    Exercise(
        id = "u45_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bayi mungil lucu ini lahir musim semi tahun lalu di Beijing.",
        targetHanzi = "这个可爱的 小宝宝 是去年 春天在 北京 出生的",
        targetPinyin = "Zhègèkěàide xiǎobǎobao shìqùnián chūntiānzài Běijīng chūshēngde",
        wordChips = listOf("是去年:shìqùnián", "小宝宝:xiǎobǎobao", "春天在:chūntiānzài", "这个可爱的:Zhègèkěàide", "出生的:chūshēngde", "北京:Běijīng"),
        correctAnswer = "这个可爱的,小宝宝,是去年,春天在,北京,出生的",
        illustrationRes = 0,
        audioToSpeak = "这个可爱的小宝宝是去年春天在北京出生的。"
    ),
    Exercise(
        id = "u45_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah dokter memeriksa teliti, katanya hanya masuk angin ringan, istirahat dua hari sembuh.",
        targetHanzi = "医生仔细 检查后说 只是轻微 受凉休息 两天 就好了",
        targetPinyin = "Yīshēngzǐxì jiǎncháhòushuō zhǐshìqīngwēi shòuliángxiūxi liǎngtiān jiùhǎole",
        wordChips = listOf("医生仔细:Yīshēngzǐxì", "检查后说:jiǎncháhòushuō", "就好了:jiùhǎole", "两天:liǎngtiān", "只是轻微:zhǐshìqīngwēi", "受凉休息:shòuliángxiūxi"),
        correctAnswer = "医生仔细,检查后说,只是轻微,受凉休息,两天,就好了",
        audioToSpeak = "医生仔细检查后说只是轻微受凉休息两天就好了。"
    )
)
