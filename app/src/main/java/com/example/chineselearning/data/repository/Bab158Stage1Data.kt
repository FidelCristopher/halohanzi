package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage1Part1Exercises = listOf(
    Exercise(
        id = "u158_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老板今天很忙。",
        targetPinyin = "Lǎobǎn jīntiān hěn máng.",
        targetTranslation = "Bos hari ini sangat sibuk.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("忙。:máng.", "老板:Lǎobǎn", "很:hěn", "今天:jīntiān"),
        correctAnswer = "老板,今天,很,忙。",
        audioToSpeak = "老板今天很忙。"
    ),
    Exercise(
        id = "u158_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是新员工。",
        targetPinyin = "Tā shì xīn yuángōng.",
        targetTranslation = "Dia adalah karyawan baru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("员工。:yuángōng.", "是:shì", "他:Tā", "新:xīn"),
        correctAnswer = "他,是,新,员工。",
        audioToSpeak = "他是新员工。"
    ),
    Exercise(
        id = "u158_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老板今天很忙。",
        targetPinyin = "Lǎobǎn jīntiān hěn máng.",
        targetTranslation = "Bos hari ini sangat sibuk.",
        sentenceWithBlank = "____ 今天 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老板:Lǎobǎn", "忙。:máng.", "很:hěn", "今天:jīntiān"),
        correctAnswer = "老板,忙。",
        audioToSpeak = "老板今天很忙。"
    ),
    Exercise(
        id = "u158_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是新员工。",
        targetPinyin = "Tā shì xīn yuángōng.",
        targetTranslation = "Dia adalah karyawan baru.",
        sentenceWithBlank = "____ 是 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "员工。:yuángōng.", "是:shì", "新:xīn"),
        correctAnswer = "他,员工。",
        audioToSpeak = "他是新员工。"
    ),
    Exercise(
        id = "u158_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        targetTranslation = "Bos / pemilik usaha",
        correctAnswer = "Bos / pemilik usaha",
        audioToSpeak = "老板",
        pictureOptions = listOf(
            PictureOption("u158_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u158_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u158_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u158_s1_p1_opt1_1", "Bos / pemilik usaha", "", R.drawable.art_fam_grandfather, true)
        )
    ),

    Exercise(
        id = "u158_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主任",
        targetPinyin = "zhǔrèn",
        targetTranslation = "Kepala bagian / direktur",
        correctAnswer = "Kepala bagian / direktur",
        audioToSpeak = "主任",
        pictureOptions = listOf(
            PictureOption("u158_s1_p1_opt2_1", "Kepala bagian / direktur", "", R.drawable.art_work_gentleman, true),
            PictureOption("u158_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u158_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u158_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u158_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "员工",
        targetPinyin = "yuángōng",
        targetTranslation = "Karyawan / staf",
        correctAnswer = "Karyawan / staf",
        audioToSpeak = "员工",
        pictureOptions = listOf(
            PictureOption("u158_s1_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u158_s1_p1_q3_pc1_opt1", "Karyawan / staf", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u158_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u158_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u158_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s1_p1_m3_1", "老板", "lǎobǎn", "Bos / pemilik usaha"),
            MatchPairItem("u158_s1_p1_m3_2", "主任", "zhǔrèn", "Kepala bagian / direktur"),
            MatchPairItem("u158_s1_p1_m3_3", "员工", "yuángōng", "Karyawan / staf")
        )
    ),

    Exercise(
        id = "u158_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bos / pemilik usaha",
        sentenceWithBlank = "老板 (________)",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        correctAnswer = "laoban",
        keyboardKeys = listOf("l", "a", "o", "b", "n", "e", "i", "u", "g", "h", "s", "t"),
        audioToSpeak = "老板"
    ),

    Exercise(
        id = "u158_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kepala bagian / direktur",
        sentenceWithBlank = "主任 (________)",
        targetHanzi = "主任",
        targetPinyin = "zhǔrèn",
        correctAnswer = "zhuren",
        keyboardKeys = listOf("z", "h", "u", "r", "e", "n", "a", "i", "o", "g", "s", "t"),
        audioToSpeak = "主任"
    ),

    Exercise(
        id = "u158_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老板 今天 很 忙。",
        targetPinyin = "Lǎobǎn jīntiān hěn máng.",
        targetTranslation = "Bos hari ini sangat sibuk.",
        correctAnswer = "Bos hari ini sangat sibuk.",
        audioToSpeak = "老板今天很忙。",
        options = listOf(
            "Bos hari ini sangat sibuk.",
            "Guru membimbing kami belajar.",
            "Dia adalah sutradara terkenal.",
            "Pemimpin kami sangat baik kepada semua orang."
        )
    ),

    Exercise(
        id = "u158_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 新 员工。",
        targetPinyin = "Tā shì xīn yuángōng.",
        targetTranslation = "Dia adalah karyawan baru.",
        correctAnswer = "Dia adalah karyawan baru.",
        illustrationRes = 0,
        audioToSpeak = "他是新员工。",
        options = listOf(
            "Dia adalah karyawan baru.",
            "Pemimpin kami sangat baik kepada semua orang.",
            "Terima kasih atas bimbingan pemimpin kepada saya.",
            "Sekolah mengorganisasi sebuah acara."
        )
    ),

    Exercise(
        id = "u158_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bos hari ini sangat sibuk.",
        targetHanzi = "老板 今天 很 忙。",
        targetPinyin = "Lǎobǎn jīntiān hěn máng.",
        wordChips = listOf("忙。:máng.", "老板:Lǎobǎn", "很:hěn", "今天:jīntiān"),
        correctAnswer = "老板,今天,很,忙。",
        illustrationRes = 0,
        audioToSpeak = "老板今天很忙。"
    ),

    Exercise(
        id = "u158_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah karyawan baru.",
        targetHanzi = "他 是 新 员工。",
        targetPinyin = "Tā shì xīn yuángōng.",
        wordChips = listOf("员工。:yuángōng.", "是:shì", "他:Tā", "新:xīn"),
        correctAnswer = "他,是,新,员工。",
        audioToSpeak = "他是新员工。"
    )
)

val bab158Stage1Part2Exercises = listOf(
    Exercise(
        id = "u158_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主任",
        targetPinyin = "zhǔrèn",
        targetTranslation = "Kepala bagian / direktur",
        correctAnswer = "Kepala bagian / direktur",
        audioToSpeak = "主任",
        pictureOptions = listOf(
            PictureOption("u158_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u158_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u158_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u158_s1_p2_opt1_1", "Kepala bagian / direktur", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u158_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "员工",
        targetPinyin = "yuángōng",
        targetTranslation = "Karyawan / staf",
        correctAnswer = "Karyawan / staf",
        audioToSpeak = "员工",
        pictureOptions = listOf(
            PictureOption("u158_s1_p2_opt2_1", "Karyawan / staf", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u158_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u158_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u158_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u158_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        targetTranslation = "Bos / pemilik usaha",
        correctAnswer = "Bos / pemilik usaha",
        audioToSpeak = "老板",
        pictureOptions = listOf(
            PictureOption("u158_s1_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u158_s1_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u158_s1_p2_q3_pc1_opt4", "Bos / pemilik usaha", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u158_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u158_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s1_p2_m3_1", "老板", "lǎobǎn", "Bos / pemilik usaha"),
            MatchPairItem("u158_s1_p2_m3_2", "主任", "zhǔrèn", "Kepala bagian / direktur"),
            MatchPairItem("u158_s1_p2_m3_3", "员工", "yuángōng", "Karyawan / staf")
        )
    ),

    Exercise(
        id = "u158_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kepala bagian / direktur",
        sentenceWithBlank = "主任 (________)",
        targetHanzi = "主任",
        targetPinyin = "zhǔrèn",
        correctAnswer = "zhuren",
        keyboardKeys = listOf("z", "h", "u", "r", "e", "n", "a", "i", "o", "g", "s", "t"),
        audioToSpeak = "主任"
    ),

    Exercise(
        id = "u158_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Karyawan / staf",
        sentenceWithBlank = "员工 (________)",
        targetHanzi = "员工",
        targetPinyin = "yuángōng",
        correctAnswer = "yuangong",
        keyboardKeys = listOf("y", "u", "a", "n", "g", "o", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "员工"
    ),

    Exercise(
        id = "u158_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王 主任 正在 办公室 里 工作。",
        targetPinyin = "Wáng zhǔrèn zhèngzài bàngōngshì lǐ gōngzuò.",
        targetTranslation = "Kepala Bagian Wang sedang bekerja di kantor.",
        correctAnswer = "Kepala Bagian Wang sedang bekerja di kantor.",
        audioToSpeak = "王主任正在办公室里工作。",
        options = listOf(
            "Kepala Bagian Wang sedang bekerja di kantor.",
            "Dia adalah sutradara terkenal.",
            "Pemimpin kami sangat baik kepada semua orang.",
            "Terima kasih atas bimbingan pemimpin kepada saya."
        )
    ),

    Exercise(
        id = "u158_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 的 员工 都 很 努力。",
        targetPinyin = "Gōngsī de yuángōng dōu hěn nǔlì.",
        targetTranslation = "Semua karyawan perusahaan sangat giat bekerja.",
        correctAnswer = "Semua karyawan perusahaan sangat giat bekerja.",
        illustrationRes = 0,
        audioToSpeak = "公司的员工都很努力。",
        options = listOf(
            "Semua karyawan perusahaan sangat giat bekerja.",
            "Terima kasih atas bimbingan pemimpin kepada saya.",
            "Sekolah mengorganisasi sebuah acara.",
            "Tolong pilah sampahnya."
        )
    ),

    Exercise(
        id = "u158_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kepala Bagian Wang sedang bekerja di kantor.",
        targetHanzi = "王 主任 正在 办公室 里 工作。",
        targetPinyin = "Wáng zhǔrèn zhèngzài bàngōngshì lǐ gōngzuò.",
        wordChips = listOf("正在:zhèngzài", "里:lǐ", "办公室:bàngōngshì", "主任:zhǔrèn", "工作。:gōngzuò.", "王:Wáng"),
        correctAnswer = "王,主任,正在,办公室,里,工作。",
        illustrationRes = 0,
        audioToSpeak = "王主任正在办公室里工作。"
    ),

    Exercise(
        id = "u158_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua karyawan perusahaan sangat giat bekerja.",
        targetHanzi = "公司 的 员工 都 很 努力。",
        targetPinyin = "Gōngsī de yuángōng dōu hěn nǔlì.",
        wordChips = listOf("都:dōu", "的:de", "努力。:nǔlì.", "公司:Gōngsī", "很:hěn", "员工:yuángōng"),
        correctAnswer = "公司,的,员工,都,很,努力。",
        audioToSpeak = "公司的员工都很努力。"
    )
)
