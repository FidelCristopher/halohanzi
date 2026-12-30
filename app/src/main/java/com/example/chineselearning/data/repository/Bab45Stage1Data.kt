package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 45 - Stage 1: Pasien, Rawat Inap & Keluar RS
 * Kosakata: 病人 (bìngrén), 住院 (zhùyuàn), 出院 (chūyuàn)
 */

val bab45Stage1Part1Exercises = listOf(
    Exercise(
        id = "u45_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "护士细心照顾每位病人",
        targetPinyin = "Hùshi xìxīn zhàogù měiwèi bìngrén",
        targetTranslation = "Perawat merawat setiap pasien dengan teliti.",
        dialogueSpeakerText = "爷爷康复后明天就能出院",
        dialogueSpeakerPinyin = "Yéye kāngfùhòu míngtiān jiùnéng chūyuàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("病人:bìngrén", "细心:xìxīn", "每位:měiwèi", "护士:Hùshi", "照顾:zhàogù"),
        correctAnswer = "护士,细心,照顾,每位,病人",
        audioToSpeak = "护士细心照顾每位病人。"
    ),
    Exercise(
        id = "u45_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷康复后明天就能出院",
        targetPinyin = "Yéye kāngfùhòu míngtiān jiùnéng chūyuàn",
        targetTranslation = "Setelah pulih kakek besok sudah bisa keluar rumah sakit.",
        dialogueSpeakerText = "护士细心照顾每位病人",
        dialogueSpeakerPinyin = "Hùshi xìxīn zhàogù měiwèi bìngrén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("爷爷:Yéye", "出院:chūyuàn", "明天:míngtiān", "康复后:kāngfùhòu", "就能:jiùnéng"),
        correctAnswer = "爷爷,康复后,明天,就能,出院",
        audioToSpeak = "爷爷康复后明天就能出院。"
    ),
    Exercise(
        id = "u45_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "护士细心照顾每位病人",
        targetPinyin = "Hùshi xìxīn zhàogù měiwèi bìngrén",
        targetTranslation = "Perawat merawat setiap pasien dengan teliti.",
        sentenceWithBlank = "____ 细心 照顾 每位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("护士:Hùshi", "病人:bìngrén", "细心:xìxīn", "每位:měiwèi"),
        correctAnswer = "护士,病人",
        audioToSpeak = "护士细心照顾每位病人。"
    ),
    Exercise(
        id = "u45_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷康复后明天就能出院",
        targetPinyin = "Yéye kāngfùhòu míngtiān jiùnéng chūyuàn",
        targetTranslation = "Setelah pulih kakek besok sudah bisa keluar rumah sakit.",
        sentenceWithBlank = "____ 康复后 明天 就能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "出院:chūyuàn", "明天:míngtiān", "康复后:kāngfùhòu"),
        correctAnswer = "爷爷,出院",
        audioToSpeak = "爷爷康复后明天就能出院。"
    ),
    Exercise(
        id = "u45_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s1_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u45_s1_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u45_s1_p1_p1_1", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s1_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u45_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s1_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u45_s1_p1_p2_1", "rawat inap", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s1_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u45_s1_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u45_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出院",
        targetPinyin = "chūyuàn",
        targetTranslation = "keluar RS (sembuh)",
        correctAnswer = "keluar RS (sembuh)",
        audioToSpeak = "出院",
        pictureOptions = listOf(
            PictureOption("u45_s1_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u45_s1_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s1_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u45_s1_p1_q3_pc1_opt3", "keluar RS (sembuh)", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u45_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健康",
        targetPinyin = "jiànkāng",
        targetTranslation = "sehat / kesehatan",
        correctAnswer = "sehat / kesehatan",
        audioToSpeak = "健康",
        pictureOptions = listOf(
            PictureOption("u45_s1_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u45_s1_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s1_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u45_s1_p1_q3_pc2_opt3", "sehat / kesehatan", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u45_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p1_q3_1", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s1_p1_q3_2", "住院", "zhùyuàn", "rawat inap"),
            MatchPairItem("u45_s1_p1_q3_3", "出院", "chūyuàn", "keluar RS (sembuh)"),
            MatchPairItem("u45_s1_p1_q3_4", "健康", "jiànkāng", "sehat / kesehatan")
        )
    ),
    Exercise(
        id = "u45_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasien / orang sakit",
        sentenceWithBlank = "病人 (________)",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        correctAnswer = "bingren",
        keyboardKeys = listOf("b", "i", "n", "g", "r", "e", "a", "o", "u", "d", "h", "j"),
        audioToSpeak = "病人"
    ),
    Exercise(
        id = "u45_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rawat inap",
        sentenceWithBlank = "住院 (________)",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        correctAnswer = "zhuyuan",
        keyboardKeys = listOf("z", "h", "u", "y", "a", "n", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "住院"
    ),
    Exercise(
        id = "u45_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "护士 细心 照顾 每位 病人",
        targetPinyin = "Hùshi xìxīn zhàogù měiwèi bìngrén",
        targetTranslation = "Perawat merawat setiap pasien dengan teliti.",
        options = listOf(
            "Perawat merawat setiap pasien dengan teliti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perawat merawat setiap pasien dengan teliti.",
        audioToSpeak = "护士细心照顾每位病人。"
    ),
    Exercise(
        id = "u45_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 康复后 明天 就能 出院",
        targetPinyin = "Yéye kāngfùhòu míngtiān jiùnéng chūyuàn",
        targetTranslation = "Setelah pulih kakek besok sudah bisa keluar rumah sakit.",
        options = listOf(
            "Setelah pulih kakek besok sudah bisa keluar rumah sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah pulih kakek besok sudah bisa keluar rumah sakit.",
        audioToSpeak = "爷爷康复后明天就能出院。"
    ),
    Exercise(
        id = "u45_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "护士 细心 照顾 每位 病人",
        targetPinyin = "Hùshi xìxīn zhàogù měiwèi bìngrén",
        targetTranslation = "Perawat merawat setiap pasien dengan teliti.",
        sentenceWithBlank = "Perawat merawat setiap ________ dengan teliti.",
        options = listOf("sehat", "pasien", "keluar RS (sembuh)", "rawat inap"),
        correctAnswer = "pasien",
        audioToSpeak = "护士细心照顾每位病人。"
    ),
    Exercise(
        id = "u45_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perawat merawat setiap pasien dengan teliti.",
        targetHanzi = "护士 细心 照顾 每位 病人",
        targetPinyin = "Hùshi xìxīn zhàogù měiwèi bìngrén",
        wordChips = listOf("病人:bìngrén", "细心:xìxīn", "每位:měiwèi", "护士:Hùshi", "照顾:zhàogù"),
        correctAnswer = "护士,细心,照顾,每位,病人",
        illustrationRes = 0,
        audioToSpeak = "护士细心照顾每位病人。"
    ),
    Exercise(
        id = "u45_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah pulih kakek besok sudah bisa keluar rumah sakit.",
        targetHanzi = "爷爷 康复后 明天 就能 出院",
        targetPinyin = "Yéye kāngfùhòu míngtiān jiùnéng chūyuàn",
        wordChips = listOf("爷爷:Yéye", "出院:chūyuàn", "明天:míngtiān", "康复后:kāngfùhòu", "就能:jiùnéng"),
        correctAnswer = "爷爷,康复后,明天,就能,出院",
        audioToSpeak = "爷爷康复后明天就能出院。"
    )
)

val bab45Stage1Part2Exercises = listOf(
    Exercise(
        id = "u45_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s1_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u45_s1_p2_p1_1", "rawat inap", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s1_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u45_s1_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u45_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出院",
        targetPinyin = "chūyuàn",
        targetTranslation = "keluar RS (sembuh)",
        correctAnswer = "keluar RS (sembuh)",
        audioToSpeak = "出院",
        pictureOptions = listOf(
            PictureOption("u45_s1_p2_p2_1", "keluar RS (sembuh)", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s1_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u45_s1_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u45_s1_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u45_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s1_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u45_s1_p2_q3_pc1_opt1", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s1_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s1_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u45_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健康",
        targetPinyin = "jiànkāng",
        targetTranslation = "sehat / kesehatan",
        correctAnswer = "sehat / kesehatan",
        audioToSpeak = "健康",
        pictureOptions = listOf(
            PictureOption("u45_s1_p2_q3_pc2_opt1", "sehat / kesehatan", "", R.drawable.art_med_healthy, true),
            PictureOption("u45_s1_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u45_s1_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u45_s1_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u45_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p2_q3_1", "住院", "zhùyuàn", "rawat inap"),
            MatchPairItem("u45_s1_p2_q3_2", "出院", "chūyuàn", "keluar RS (sembuh)"),
            MatchPairItem("u45_s1_p2_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s1_p2_q3_4", "健康", "jiànkāng", "sehat / kesehatan")
        )
    ),
    Exercise(
        id = "u45_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rawat inap",
        sentenceWithBlank = "住院 (________)",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        correctAnswer = "zhuyuan",
        keyboardKeys = listOf("z", "h", "u", "y", "a", "n", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "住院"
    ),
    Exercise(
        id = "u45_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar RS (sembuh)",
        sentenceWithBlank = "出院 (________)",
        targetHanzi = "出院",
        targetPinyin = "chūyuàn",
        correctAnswer = "chuyuan",
        keyboardKeys = listOf("c", "h", "u", "y", "a", "n", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "出院"
    ),
    Exercise(
        id = "u45_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "叔叔住院 期间 亲友们 轮流去 医院探望 陪伴他",
        targetPinyin = "Shūshuzhùyuàn qījiān qīnyǒumen lúnliúqù yīyuàntànwàng péibàntā",
        targetTranslation = "Selama paman dirawat inap, kerabat bergantian menjenguk dan menemani di rumah sakit.",
        options = listOf(
            "Selama paman dirawat inap, kerabat bergantian menjenguk dan menemani di rumah sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selama paman dirawat inap, kerabat bergantian menjenguk dan menemani di rumah sakit.",
        audioToSpeak = "叔叔住院期间亲友们轮流去医院探望陪伴他。"
    ),
    Exercise(
        id = "u45_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办理出院 手续前 医生再次 叮嘱了 回家后的饮食 注意事项",
        targetPinyin = "Bànlǐchūyuàn shǒuxùqián yīshēngzàicì dīngzhǔle huíjiāhòudeyǐnshí zhùyìshìxiàng",
        targetTranslation = "Sebelum mengurus keluar RS, dokter kembali berpesan soal pantangan makan di rumah.",
        options = listOf(
            "Sebelum mengurus keluar RS, dokter kembali berpesan soal pantangan makan di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum mengurus keluar RS, dokter kembali berpesan soal pantangan makan di rumah.",
        audioToSpeak = "办理出院手续前医生再次叮嘱了回家后的饮食注意事项。"
    ),
    Exercise(
        id = "u45_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "叔叔住院 期间 亲友们 轮流去 医院探望 陪伴他",
        targetPinyin = "Shūshuzhùyuàn qījiān qīnyǒumen lúnliúqù yīyuàntànwàng péibàntā",
        targetTranslation = "Selama paman dirawat inap, kerabat bergantian menjenguk dan menemani di rumah sakit.",
        sentenceWithBlank = "Selama paman di________, kerabat bergantian menjenguk dan menemani di rumah sakit.",
        options = listOf("rawat inap", "sehat", "pasien", "keluar RS (sembuh)"),
        correctAnswer = "rawat inap",
        audioToSpeak = "叔叔住院期间亲友们轮流去医院探望陪伴他。"
    ),
    Exercise(
        id = "u45_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama paman dirawat inap, kerabat bergantian menjenguk dan menemani di rumah sakit.",
        targetHanzi = "叔叔住院 期间 亲友们 轮流去 医院探望 陪伴他",
        targetPinyin = "Shūshuzhùyuàn qījiān qīnyǒumen lúnliúqù yīyuàntànwàng péibàntā",
        wordChips = listOf("医院探望:yīyuàntànwàng", "叔叔住院:Shūshuzhùyuàn", "陪伴他:péibàntā", "亲友们:qīnyǒumen", "期间:qījiān", "轮流去:lúnliúqù"),
        correctAnswer = "叔叔住院,期间,亲友们,轮流去,医院探望,陪伴他",
        illustrationRes = 0,
        audioToSpeak = "叔叔住院期间亲友们轮流去医院探望陪伴他。"
    ),
    Exercise(
        id = "u45_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum mengurus keluar RS, dokter kembali berpesan soal pantangan makan di rumah.",
        targetHanzi = "办理出院 手续前 医生再次 叮嘱了 回家后的饮食 注意事项",
        targetPinyin = "Bànlǐchūyuàn shǒuxùqián yīshēngzàicì dīngzhǔle huíjiāhòudeyǐnshí zhùyìshìxiàng",
        wordChips = listOf("叮嘱了:dīngzhǔle", "办理出院:Bànlǐchūyuàn", "医生再次:yīshēngzàicì", "手续前:shǒuxùqián", "注意事项:zhùyìshìxiàng", "回家后的饮食:huíjiāhòudeyǐnshí"),
        correctAnswer = "办理出院,手续前,医生再次,叮嘱了,回家后的饮食,注意事项",
        audioToSpeak = "办理出院手续前医生再次叮嘱了回家后的饮食注意事项。"
    )
)
