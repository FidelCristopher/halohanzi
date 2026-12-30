package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 5: Buku, Jilid & Toko Buku
 * Kosakata: 书 (shū), 本 (běn), 书店 (shūdiàn)
 */

val bab11Stage5Part1Exercises = listOf(
    Exercise(
        id = "u11_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书很好看",
        targetPinyin = "Zhè běn shū hěn hǎokàn",
        targetTranslation = "Buku ini sangat menarik.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("书:shū", "这:Zhè", "很:hěn", "本:běn", "好看:hǎokàn"),
        correctAnswer = "这,本,书,很,好看",
        audioToSpeak = "这本书很好看。"
    ),
    Exercise(
        id = "u11_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我去书店",
        targetPinyin = "Zhōumò wǒ qù shūdiàn",
        targetTranslation = "Akhir pekan saya pergi ke toko buku.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("书店:shūdiàn", "我:wǒ", "去:qù", "周末:Zhōumò"),
        correctAnswer = "周末,我,去,书店",
        audioToSpeak = "周末我去书店。"
    ),
    Exercise(
        id = "u11_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书很好看",
        targetPinyin = "Zhè běn shū hěn hǎokàn",
        targetTranslation = "Buku ini sangat menarik.",
        sentenceWithBlank = "____ 本 书 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好看:hǎokàn", "书:shū", "很:hěn"),
        correctAnswer = "这,好看",
        audioToSpeak = "这本书很好看。"
    ),
    Exercise(
        id = "u11_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我去书店",
        targetPinyin = "Zhōumò wǒ qù shūdiàn",
        targetTranslation = "Akhir pekan saya pergi ke toko buku.",
        sentenceWithBlank = "____ 我 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "书店:shūdiàn", "我:wǒ", "去:qù"),
        correctAnswer = "周末,书店",
        audioToSpeak = "周末我去书店。"
    ),
    Exercise(
        id = "u11_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书",
        targetPinyin = "shū",
        targetTranslation = "buku",
        correctAnswer = "buku",
        audioToSpeak = "书",
        pictureOptions = listOf(
            PictureOption("u11_s5_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u11_s5_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u11_s5_p1_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u11_s5_p1_p1_1", "buku", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u11_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本",
        targetPinyin = "běn",
        targetTranslation = "jilid / buah (buku)",
        correctAnswer = "jilid / buah (buku)",
        audioToSpeak = "本",
        pictureOptions = listOf(
            PictureOption("u11_s5_p1_p2_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u11_s5_p1_p2_1", "jilid / buah (buku)", "", R.drawable.art_food_tomato, true),
            PictureOption("u11_s5_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u11_s5_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u11_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s5_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u11_s5_p1_q3_pc1_opt1", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s5_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u11_s5_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u11_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s5_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u11_s5_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u11_s5_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u11_s5_p1_q3_pc2_opt2", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s5_p1_q3_1", "书", "shū", "buku"),
            MatchPairItem("u11_s5_p1_q3_2", "本", "běn", "jilid / buah (buku)"),
            MatchPairItem("u11_s5_p1_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s5_p1_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku",
        sentenceWithBlank = "书 (________)",
        targetHanzi = "书",
        targetPinyin = "shū",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "书"
    ),
    Exercise(
        id = "u11_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jilid / buah (buku)",
        sentenceWithBlank = "本 (________)",
        targetHanzi = "本",
        targetPinyin = "běn",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n", "a", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "本"
    ),
    Exercise(
        id = "u11_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 书 很 好看",
        targetPinyin = "Zhè běn shū hěn hǎokàn",
        targetTranslation = "Buku ini sangat menarik.",
        options = listOf(
            "Buku ini sangat menarik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku ini sangat menarik.",
        audioToSpeak = "这本书很好看。"
    ),
    Exercise(
        id = "u11_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 去 书店",
        targetPinyin = "Zhōumò wǒ qù shūdiàn",
        targetTranslation = "Akhir pekan saya pergi ke toko buku.",
        options = listOf(
            "Akhir pekan saya pergi ke toko buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya pergi ke toko buku.",
        audioToSpeak = "周末我去书店。"
    ),
    Exercise(
        id = "u11_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 本 书 很 好看",
        targetPinyin = "Zhè běn shū hěn hǎokàn",
        targetTranslation = "Buku ini sangat menarik.",
        sentenceWithBlank = "________ ini sangat menarik.",
        options = listOf("sekolah", "sekolah menengah", "sekolah dasar (SD)", "buku"),
        correctAnswer = "buku",
        audioToSpeak = "这本书很好看。"
    ),
    Exercise(
        id = "u11_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ini sangat menarik.",
        targetHanzi = "这 本 书 很 好看",
        targetPinyin = "Zhè běn shū hěn hǎokàn",
        wordChips = listOf("书:shū", "这:Zhè", "很:hěn", "本:běn", "好看:hǎokàn"),
        correctAnswer = "这,本,书,很,好看",
        illustrationRes = 0,
        audioToSpeak = "这本书很好看。"
    ),
    Exercise(
        id = "u11_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya pergi ke toko buku.",
        targetHanzi = "周末 我 去 书店",
        targetPinyin = "Zhōumò wǒ qù shūdiàn",
        wordChips = listOf("书店:shūdiàn", "我:wǒ", "去:qù", "周末:Zhōumò"),
        correctAnswer = "周末,我,去,书店",
        audioToSpeak = "周末我去书店。"
    )
)

val bab11Stage5Part2Exercises = listOf(
    Exercise(
        id = "u11_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本",
        targetPinyin = "běn",
        targetTranslation = "jilid / buah (buku)",
        correctAnswer = "jilid / buah (buku)",
        audioToSpeak = "本",
        pictureOptions = listOf(
            PictureOption("u11_s5_p2_p1_1", "jilid / buah (buku)", "", R.drawable.art_food_tomato, true),
            PictureOption("u11_s5_p2_p1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u11_s5_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u11_s5_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u11_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书店",
        targetPinyin = "shūdiàn",
        targetTranslation = "toko buku",
        correctAnswer = "toko buku",
        audioToSpeak = "书店",
        pictureOptions = listOf(
            PictureOption("u11_s5_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u11_s5_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u11_s5_p2_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u11_s5_p2_p2_1", "toko buku", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u11_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s5_p2_q3_pc1_opt2", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s5_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u11_s5_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u11_s5_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u11_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s5_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u11_s5_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u11_s5_p2_q3_pc2_opt4", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s5_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u11_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s5_p2_q3_1", "本", "běn", "jilid / buah (buku)"),
            MatchPairItem("u11_s5_p2_q3_2", "书店", "shūdiàn", "toko buku"),
            MatchPairItem("u11_s5_p2_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s5_p2_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jilid / buah (buku)",
        sentenceWithBlank = "本 (________)",
        targetHanzi = "本",
        targetPinyin = "běn",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n", "a", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "本"
    ),
    Exercise(
        id = "u11_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toko buku",
        sentenceWithBlank = "书店 (________)",
        targetHanzi = "书店",
        targetPinyin = "shūdiàn",
        correctAnswer = "shudian",
        keyboardKeys = listOf("s", "h", "u", "d", "i", "a", "n", "e", "o", "b", "g", "j"),
        audioToSpeak = "书店"
    ),
    Exercise(
        id = "u11_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在 书店 买了 两本 中文 书",
        targetPinyin = "Wǒzài shūdiàn mǎile liǎngběn Zhōngwén shū",
        targetTranslation = "Saya membeli dua buku Mandarin di toko buku.",
        options = listOf(
            "Saya membeli dua buku Mandarin di toko buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli dua buku Mandarin di toko buku.",
        audioToSpeak = "我在书店买了两本中文书。"
    ),
    Exercise(
        id = "u11_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "睡前 看 一会儿 书 很 放松",
        targetPinyin = "Shuìqián kàn yíhuìr shū hěn fàngsōng",
        targetTranslation = "Membaca buku sebentar sebelum tidur sangat menenangkan.",
        options = listOf(
            "Membaca buku sebentar sebelum tidur sangat menenangkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membaca buku sebentar sebelum tidur sangat menenangkan.",
        audioToSpeak = "睡前看一会儿书很放松。"
    ),
    Exercise(
        id = "u11_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我在 书店 买了 两本 中文 书",
        targetPinyin = "Wǒzài shūdiàn mǎile liǎngběn Zhōngwén shū",
        targetTranslation = "Saya membeli dua buku Mandarin di toko buku.",
        sentenceWithBlank = "Arti dari 「本」 adalah ________.",
        options = listOf("sekolah dasar (SD)", "sekolah", "jilid", "sekolah menengah"),
        correctAnswer = "jilid",
        audioToSpeak = "我在书店买了两本中文书。"
    ),
    Exercise(
        id = "u11_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli dua buku Mandarin di toko buku.",
        targetHanzi = "我在 书店 买了 两本 中文 书",
        targetPinyin = "Wǒzài shūdiàn mǎile liǎngběn Zhōngwén shū",
        wordChips = listOf("两本:liǎngběn", "我在:Wǒzài", "中文:Zhōngwén", "书:shū", "买了:mǎile", "书店:shūdiàn"),
        correctAnswer = "我在,书店,买了,两本,中文,书",
        illustrationRes = 0,
        audioToSpeak = "我在书店买了两本中文书。"
    ),
    Exercise(
        id = "u11_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Membaca buku sebentar sebelum tidur sangat menenangkan.",
        targetHanzi = "睡前 看 一会儿 书 很 放松",
        targetPinyin = "Shuìqián kàn yíhuìr shū hěn fàngsōng",
        wordChips = listOf("看:kàn", "放松:fàngsōng", "书:shū", "一会儿:yíhuìr", "很:hěn", "睡前:Shuìqián"),
        correctAnswer = "睡前,看,一会儿,书,很,放松",
        audioToSpeak = "睡前看一会儿书很放松。"
    )
)
