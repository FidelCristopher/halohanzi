package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 23 - Stage 5: Hotel & Pernah / Merayakan
 * Kosakata: 酒店 (jiǔdiàn), 过 (guò)
 */

val bab23Stage5Part1Exercises = listOf(
    Exercise(
        id = "u23_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家酒店很干净",
        targetPinyin = "Zhè jiā jiǔdiàn hěn gānjìng",
        targetTranslation = "Hotel ini sangat bersih.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "酒店:jiǔdiàn", "家:jiā", "干净:gānjìng", "这:Zhè"),
        correctAnswer = "这,家,酒店,很,干净",
        audioToSpeak = "这家酒店很干净。"
    ),
    Exercise(
        id = "u23_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你去过中国吗",
        targetPinyin = "Nǐ qù guò Zhōngguó ma",
        targetTranslation = "Apakah kamu pernah pergi ke Tiongkok?",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("中国:Zhōngguó", "你:Nǐ", "过:guò", "吗:ma", "去:qù"),
        correctAnswer = "你,去,过,中国,吗",
        audioToSpeak = "你去过中国吗。"
    ),
    Exercise(
        id = "u23_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家酒店很干净",
        targetPinyin = "Zhè jiā jiǔdiàn hěn gānjìng",
        targetTranslation = "Hotel ini sangat bersih.",
        sentenceWithBlank = "____ 家 酒店 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "干净:gānjìng", "很:hěn", "酒店:jiǔdiàn"),
        correctAnswer = "这,干净",
        audioToSpeak = "这家酒店很干净。"
    ),
    Exercise(
        id = "u23_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你去过中国吗",
        targetPinyin = "Nǐ qù guò Zhōngguó ma",
        targetTranslation = "Apakah kamu pernah pergi ke Tiongkok?",
        sentenceWithBlank = "____ 去 过 中国 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吗:ma", "中国:Zhōngguó", "过:guò"),
        correctAnswer = "你,吗",
        audioToSpeak = "你去过中国吗。"
    ),
    Exercise(
        id = "u23_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒店",
        targetPinyin = "jiǔdiàn",
        targetTranslation = "hotel",
        correctAnswer = "hotel",
        audioToSpeak = "酒店",
        pictureOptions = listOf(
            PictureOption("u23_s5_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u23_s5_p1_p1_1", "hotel", "", R.drawable.art_tour_hotel, true),
            PictureOption("u23_s5_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u23_s5_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u23_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过",
        targetPinyin = "guò",
        targetTranslation = "pernah / merayakan / melewati",
        correctAnswer = "pernah / merayakan / melewati",
        audioToSpeak = "过",
        pictureOptions = listOf(
            PictureOption("u23_s5_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u23_s5_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u23_s5_p1_p2_1", "pernah / merayakan / melewati", "", R.drawable.art_social_party, true),
            PictureOption("u23_s5_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u23_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s5_p1_q3_pc1_opt4", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s5_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u23_s5_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u23_s5_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u23_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s5_p1_q3_pc2_opt4", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s5_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u23_s5_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u23_s5_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u23_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s5_p1_q3_1", "酒店", "jiǔdiàn", "hotel"),
            MatchPairItem("u23_s5_p1_q3_2", "过", "guò", "pernah / merayakan / melewati"),
            MatchPairItem("u23_s5_p1_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s5_p1_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hotel",
        sentenceWithBlank = "酒店 (________)",
        targetHanzi = "酒店",
        targetPinyin = "jiǔdiàn",
        correctAnswer = "jiudian",
        keyboardKeys = listOf("j", "i", "u", "d", "a", "n", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "酒店"
    ),
    Exercise(
        id = "u23_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pernah / merayakan / melewati",
        sentenceWithBlank = "过 (________)",
        targetHanzi = "过",
        targetPinyin = "guò",
        correctAnswer = "guo",
        keyboardKeys = listOf("g", "u", "o", "a", "e", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "过"
    ),
    Exercise(
        id = "u23_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 酒店 很 干净",
        targetPinyin = "Zhè jiā jiǔdiàn hěn gānjìng",
        targetTranslation = "Hotel ini sangat bersih.",
        options = listOf(
            "Hotel ini sangat bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hotel ini sangat bersih.",
        audioToSpeak = "这家酒店很干净。"
    ),
    Exercise(
        id = "u23_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 去 过 中国 吗",
        targetPinyin = "Nǐ qù guò Zhōngguó ma",
        targetTranslation = "Apakah kamu pernah pergi ke Tiongkok?",
        options = listOf(
            "Apakah kamu pernah pergi ke Tiongkok?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu pernah pergi ke Tiongkok?",
        audioToSpeak = "你去过中国吗。"
    ),
    Exercise(
        id = "u23_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 酒店 很 干净",
        targetPinyin = "Zhè jiā jiǔdiàn hěn gānjìng",
        targetTranslation = "Hotel ini sangat bersih.",
        sentenceWithBlank = "________ ini sangat bersih.",
        options = listOf("luar negeri", "hotel", "pergi ke luar negeri", "berwisata"),
        correctAnswer = "hotel",
        audioToSpeak = "这家酒店很干净。"
    ),
    Exercise(
        id = "u23_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hotel ini sangat bersih.",
        targetHanzi = "这 家 酒店 很 干净",
        targetPinyin = "Zhè jiā jiǔdiàn hěn gānjìng",
        wordChips = listOf("很:hěn", "酒店:jiǔdiàn", "家:jiā", "干净:gānjìng", "这:Zhè"),
        correctAnswer = "这,家,酒店,很,干净",
        illustrationRes = 0,
        audioToSpeak = "这家酒店很干净。"
    ),
    Exercise(
        id = "u23_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apakah kamu pernah pergi ke Tiongkok?",
        targetHanzi = "你 去 过 中国 吗",
        targetPinyin = "Nǐ qù guò Zhōngguó ma",
        wordChips = listOf("中国:Zhōngguó", "你:Nǐ", "过:guò", "吗:ma", "去:qù"),
        correctAnswer = "你,去,过,中国,吗",
        audioToSpeak = "你去过中国吗。"
    )
)

val bab23Stage5Part2Exercises = listOf(
    Exercise(
        id = "u23_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒店",
        targetPinyin = "jiǔdiàn",
        targetTranslation = "hotel",
        correctAnswer = "hotel",
        audioToSpeak = "酒店",
        pictureOptions = listOf(
            PictureOption("u23_s5_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u23_s5_p2_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u23_s5_p2_p1_1", "hotel", "", R.drawable.art_tour_hotel, true),
            PictureOption("u23_s5_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u23_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过",
        targetPinyin = "guò",
        targetTranslation = "pernah / merayakan / melewati",
        correctAnswer = "pernah / merayakan / melewati",
        audioToSpeak = "过",
        pictureOptions = listOf(
            PictureOption("u23_s5_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u23_s5_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u23_s5_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u23_s5_p2_p2_1", "pernah / merayakan / melewati", "", R.drawable.art_social_party, true)
        )
    ),
    Exercise(
        id = "u23_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s5_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u23_s5_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u23_s5_p2_q3_pc1_opt1", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s5_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u23_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s5_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u23_s5_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u23_s5_p2_q3_pc2_opt1", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s5_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u23_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s5_p2_q3_1", "酒店", "jiǔdiàn", "hotel"),
            MatchPairItem("u23_s5_p2_q3_2", "过", "guò", "pernah / merayakan / melewati"),
            MatchPairItem("u23_s5_p2_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s5_p2_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hotel",
        sentenceWithBlank = "酒店 (________)",
        targetHanzi = "酒店",
        targetPinyin = "jiǔdiàn",
        correctAnswer = "jiudian",
        keyboardKeys = listOf("j", "i", "u", "d", "a", "n", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "酒店"
    ),
    Exercise(
        id = "u23_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pernah / merayakan / melewati",
        sentenceWithBlank = "过 (________)",
        targetHanzi = "过",
        targetPinyin = "guò",
        correctAnswer = "guo",
        keyboardKeys = listOf("g", "u", "o", "a", "e", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "过"
    ),
    Exercise(
        id = "u23_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们订的 海景 酒店 早餐 非常 丰富",
        targetPinyin = "Wǒmendìngde hǎijǐng jiǔdiàn zǎocān fēicháng fēngfù",
        targetTranslation = "Hotel pemandangan laut yang kami pesan sarapannya sangat lengkap.",
        options = listOf(
            "Hotel pemandangan laut yang kami pesan sarapannya sangat lengkap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hotel pemandangan laut yang kami pesan sarapannya sangat lengkap.",
        audioToSpeak = "我们订的海景酒店早餐非常丰富。"
    ),
    Exercise(
        id = "u23_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我吃过 北京 烤鸭 味道 真 难忘",
        targetPinyin = "Wǒchīguò Běijīng kǎoyā wèidào zhēn nánwàng",
        targetTranslation = "Saya pernah makan bebek panggang Beijing, rasanya tak terlupakan.",
        options = listOf(
            "Saya pernah makan bebek panggang Beijing, rasanya tak terlupakan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya pernah makan bebek panggang Beijing, rasanya tak terlupakan.",
        audioToSpeak = "我吃过北京烤鸭味道真难忘。"
    ),
    Exercise(
        id = "u23_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们订的 海景 酒店 早餐 非常 丰富",
        targetPinyin = "Wǒmendìngde hǎijǐng jiǔdiàn zǎocān fēicháng fēngfù",
        targetTranslation = "Hotel pemandangan laut yang kami pesan sarapannya sangat lengkap.",
        sentenceWithBlank = "________ pemandangan laut yang kami pesan sarapannya sangat lengkap.",
        options = listOf("luar negeri", "pergi ke luar negeri", "berwisata", "hotel"),
        correctAnswer = "hotel",
        audioToSpeak = "我们订的海景酒店早餐非常丰富。"
    ),
    Exercise(
        id = "u23_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hotel pemandangan laut yang kami pesan sarapannya sangat lengkap.",
        targetHanzi = "我们订的 海景 酒店 早餐 非常 丰富",
        targetPinyin = "Wǒmendìngde hǎijǐng jiǔdiàn zǎocān fēicháng fēngfù",
        wordChips = listOf("我们订的:Wǒmendìngde", "丰富:fēngfù", "酒店:jiǔdiàn", "非常:fēicháng", "早餐:zǎocān", "海景:hǎijǐng"),
        correctAnswer = "我们订的,海景,酒店,早餐,非常,丰富",
        illustrationRes = 0,
        audioToSpeak = "我们订的海景酒店早餐非常丰富。"
    ),
    Exercise(
        id = "u23_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya pernah makan bebek panggang Beijing, rasanya tak terlupakan.",
        targetHanzi = "我吃过 北京 烤鸭 味道 真 难忘",
        targetPinyin = "Wǒchīguò Běijīng kǎoyā wèidào zhēn nánwàng",
        wordChips = listOf("难忘:nánwàng", "味道:wèidào", "烤鸭:kǎoyā", "我吃过:Wǒchīguò", "真:zhēn", "北京:Běijīng"),
        correctAnswer = "我吃过,北京,烤鸭,味道,真,难忘",
        audioToSpeak = "我吃过北京烤鸭味道真难忘。"
    )
)
