package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 6: Membaca & Belajar Membaca
 * Kosakata: 读 (dú), 读书 (dúshū)
 */

val bab11Stage6Part1Exercises = listOf(
    Exercise(
        id = "u11_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请跟我一起读",
        targetPinyin = "Qǐng gēn wǒ yìqǐ dú",
        targetTranslation = "Silakan baca bersama saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("读:dú", "一起:yìqǐ", "请:Qǐng", "我:wǒ", "跟:gēn"),
        correctAnswer = "请,跟,我,一起,读",
        audioToSpeak = "请跟我一起读。"
    ),
    Exercise(
        id = "u11_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她很喜欢读书",
        targetPinyin = "Tā hěn xǐhuan dúshū",
        targetTranslation = "Dia sangat suka membaca buku.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喜欢:xǐhuan", "很:hěn", "读书:dúshū", "她:Tā"),
        correctAnswer = "她,很,喜欢,读书",
        audioToSpeak = "她很喜欢读书。"
    ),
    Exercise(
        id = "u11_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请跟我一起读",
        targetPinyin = "Qǐng gēn wǒ yìqǐ dú",
        targetTranslation = "Silakan baca bersama saya.",
        sentenceWithBlank = "____ 跟 我 一起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "读:dú", "一起:yìqǐ", "我:wǒ"),
        correctAnswer = "请,读",
        audioToSpeak = "请跟我一起读。"
    ),
    Exercise(
        id = "u11_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她很喜欢读书",
        targetPinyin = "Tā hěn xǐhuan dúshū",
        targetTranslation = "Dia sangat suka membaca buku.",
        sentenceWithBlank = "____ 很 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "读书:dúshū", "喜欢:xǐhuan", "很:hěn"),
        correctAnswer = "她,读书",
        audioToSpeak = "她很喜欢读书。"
    ),
    Exercise(
        id = "u11_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读",
        targetPinyin = "dú",
        targetTranslation = "membaca nyaring",
        correctAnswer = "membaca nyaring",
        audioToSpeak = "读",
        pictureOptions = listOf(
            PictureOption("u11_s6_p1_p1_1", "membaca nyaring", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u11_s6_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u11_s6_p1_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u11_s6_p1_p1_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u11_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读书",
        targetPinyin = "dúshū",
        targetTranslation = "membaca buku / bersekolah",
        correctAnswer = "membaca buku / bersekolah",
        audioToSpeak = "读书",
        pictureOptions = listOf(
            PictureOption("u11_s6_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u11_s6_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u11_s6_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u11_s6_p1_p2_1", "membaca buku / bersekolah", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u11_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s6_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u11_s6_p1_q3_pc1_opt3", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s6_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u11_s6_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u11_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s6_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u11_s6_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u11_s6_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u11_s6_p1_q3_pc2_opt2", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s6_p1_q3_1", "读", "dú", "membaca nyaring"),
            MatchPairItem("u11_s6_p1_q3_2", "读书", "dúshū", "membaca buku / bersekolah"),
            MatchPairItem("u11_s6_p1_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s6_p1_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaca nyaring",
        sentenceWithBlank = "读 (________)",
        targetHanzi = "读",
        targetPinyin = "dú",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "读"
    ),
    Exercise(
        id = "u11_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaca buku / bersekolah",
        sentenceWithBlank = "读书 (________)",
        targetHanzi = "读书",
        targetPinyin = "dúshū",
        correctAnswer = "dushu",
        keyboardKeys = listOf("d", "u", "s", "h", "a", "e", "i", "o", "b", "g", "j", "l"),
        audioToSpeak = "读书"
    ),
    Exercise(
        id = "u11_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 跟 我 一起 读",
        targetPinyin = "Qǐng gēn wǒ yìqǐ dú",
        targetTranslation = "Silakan baca bersama saya.",
        options = listOf(
            "Silakan baca bersama saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan baca bersama saya.",
        audioToSpeak = "请跟我一起读。"
    ),
    Exercise(
        id = "u11_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 很 喜欢 读书",
        targetPinyin = "Tā hěn xǐhuan dúshū",
        targetTranslation = "Dia sangat suka membaca buku.",
        options = listOf(
            "Dia sangat suka membaca buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia sangat suka membaca buku.",
        audioToSpeak = "她很喜欢读书。"
    ),
    Exercise(
        id = "u11_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 跟 我 一起 读",
        targetPinyin = "Qǐng gēn wǒ yìqǐ dú",
        targetTranslation = "Silakan baca bersama saya.",
        sentenceWithBlank = "Arti dari 「读」 adalah ________.",
        options = listOf("sekolah", "sekolah menengah", "membaca nyaring", "sekolah dasar (SD)"),
        correctAnswer = "membaca nyaring",
        audioToSpeak = "请跟我一起读。"
    ),
    Exercise(
        id = "u11_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan baca bersama saya.",
        targetHanzi = "请 跟 我 一起 读",
        targetPinyin = "Qǐng gēn wǒ yìqǐ dú",
        wordChips = listOf("读:dú", "一起:yìqǐ", "请:Qǐng", "我:wǒ", "跟:gēn"),
        correctAnswer = "请,跟,我,一起,读",
        illustrationRes = 0,
        audioToSpeak = "请跟我一起读。"
    ),
    Exercise(
        id = "u11_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia sangat suka membaca buku.",
        targetHanzi = "她 很 喜欢 读书",
        targetPinyin = "Tā hěn xǐhuan dúshū",
        wordChips = listOf("喜欢:xǐhuan", "很:hěn", "读书:dúshū", "她:Tā"),
        correctAnswer = "她,很,喜欢,读书",
        audioToSpeak = "她很喜欢读书。"
    )
)

val bab11Stage6Part2Exercises = listOf(
    Exercise(
        id = "u11_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读",
        targetPinyin = "dú",
        targetTranslation = "membaca nyaring",
        correctAnswer = "membaca nyaring",
        audioToSpeak = "读",
        pictureOptions = listOf(
            PictureOption("u11_s6_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u11_s6_p2_p1_1", "membaca nyaring", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u11_s6_p2_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u11_s6_p2_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u11_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读书",
        targetPinyin = "dúshū",
        targetTranslation = "membaca buku / bersekolah",
        correctAnswer = "membaca buku / bersekolah",
        audioToSpeak = "读书",
        pictureOptions = listOf(
            PictureOption("u11_s6_p2_p2_1", "membaca buku / bersekolah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u11_s6_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u11_s6_p2_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u11_s6_p2_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u11_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s6_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u11_s6_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u11_s6_p2_q3_pc1_opt3", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s6_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u11_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s6_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u11_s6_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u11_s6_p2_q3_pc2_opt1", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s6_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u11_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s6_p2_q3_1", "读", "dú", "membaca nyaring"),
            MatchPairItem("u11_s6_p2_q3_2", "读书", "dúshū", "membaca buku / bersekolah"),
            MatchPairItem("u11_s6_p2_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s6_p2_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaca nyaring",
        sentenceWithBlank = "读 (________)",
        targetHanzi = "读",
        targetPinyin = "dú",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "读"
    ),
    Exercise(
        id = "u11_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaca buku / bersekolah",
        sentenceWithBlank = "读书 (________)",
        targetHanzi = "读书",
        targetPinyin = "dúshū",
        correctAnswer = "dushu",
        keyboardKeys = listOf("d", "u", "s", "h", "a", "e", "i", "o", "b", "g", "j", "l"),
        audioToSpeak = "读书"
    ),
    Exercise(
        id = "u11_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 生词 请你 再 读 一遍",
        targetPinyin = "Zhège shēngcí qǐngnǐ zài dú yíbiàn",
        targetTranslation = "Kosakata baru ini tolong kamu baca sekali lagi.",
        options = listOf(
            "Kosakata baru ini tolong kamu baca sekali lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kosakata baru ini tolong kamu baca sekali lagi.",
        audioToSpeak = "这个生词请你再读一遍。"
    ),
    Exercise(
        id = "u11_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 哥哥 以前 在 上海 读书",
        targetPinyin = "Wǒ gēge yǐqián zài Shànghǎi dúshū",
        targetTranslation = "Kakak saya dulu pernah kuliah di Shanghai.",
        options = listOf(
            "Kakak saya dulu pernah kuliah di Shanghai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak saya dulu pernah kuliah di Shanghai.",
        audioToSpeak = "我哥哥以前在上海读书。"
    ),
    Exercise(
        id = "u11_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 生词 请你 再 读 一遍",
        targetPinyin = "Zhège shēngcí qǐngnǐ zài dú yíbiàn",
        targetTranslation = "Kosakata baru ini tolong kamu baca sekali lagi.",
        sentenceWithBlank = "Arti dari 「读」 adalah ________.",
        options = listOf("sekolah", "sekolah dasar (SD)", "membaca nyaring", "sekolah menengah"),
        correctAnswer = "membaca nyaring",
        audioToSpeak = "这个生词请你再读一遍。"
    ),
    Exercise(
        id = "u11_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kosakata baru ini tolong kamu baca sekali lagi.",
        targetHanzi = "这个 生词 请你 再 读 一遍",
        targetPinyin = "Zhège shēngcí qǐngnǐ zài dú yíbiàn",
        wordChips = listOf("生词:shēngcí", "请你:qǐngnǐ", "读:dú", "这个:Zhège", "一遍:yíbiàn", "再:zài"),
        correctAnswer = "这个,生词,请你,再,读,一遍",
        illustrationRes = 0,
        audioToSpeak = "这个生词请你再读一遍。"
    ),
    Exercise(
        id = "u11_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakak saya dulu pernah kuliah di Shanghai.",
        targetHanzi = "我 哥哥 以前 在 上海 读书",
        targetPinyin = "Wǒ gēge yǐqián zài Shànghǎi dúshū",
        wordChips = listOf("哥哥:gēge", "读书:dúshū", "上海:Shànghǎi", "在:zài", "以前:yǐqián", "我:Wǒ"),
        correctAnswer = "我,哥哥,以前,在,上海,读书",
        audioToSpeak = "我哥哥以前在上海读书。"
    )
)
