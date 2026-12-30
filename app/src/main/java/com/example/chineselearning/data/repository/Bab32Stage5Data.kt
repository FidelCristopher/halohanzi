package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 32 - Stage 5: Suara, Bunyi & Kurang Bagus
 * Kosakata: 声音 (shēngyīn), 声 (shēng), 难看 (nánkàn)
 */

val bab32Stage5Part1Exercises = listOf(
    Exercise(
        id = "u32_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的声音非常温柔",
        targetPinyin = "Tāde shēngyīn fēicháng wēnróu",
        targetTranslation = "Suaranya sangat lembut.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("她的:Tāde", "非常:fēicháng", "温柔:wēnróu", "声音:shēngyīn"),
        correctAnswer = "她的,声音,非常,温柔",
        audioToSpeak = "她的声音非常温柔。"
    ),
    Exercise(
        id = "u32_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件颜色不难看",
        targetPinyin = "Zhè jiàn yánsè bù nánkàn",
        targetTranslation = "Warna baju ini tidak jelek kok.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("件:jiàn", "颜色:yánsè", "不:bù", "这:Zhè", "难看:nánkàn"),
        correctAnswer = "这,件,颜色,不,难看",
        audioToSpeak = "这件颜色不难看。"
    ),
    Exercise(
        id = "u32_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的声音非常温柔",
        targetPinyin = "Tāde shēngyīn fēicháng wēnróu",
        targetTranslation = "Suaranya sangat lembut.",
        sentenceWithBlank = "____ 声音 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她的:Tāde", "温柔:wēnróu", "非常:fēicháng", "声音:shēngyīn"),
        correctAnswer = "她的,温柔",
        audioToSpeak = "她的声音非常温柔。"
    ),
    Exercise(
        id = "u32_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件颜色不难看",
        targetPinyin = "Zhè jiàn yánsè bù nánkàn",
        targetTranslation = "Warna baju ini tidak jelek kok.",
        sentenceWithBlank = "____ 件 颜色 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "难看:nánkàn", "件:jiàn", "颜色:yánsè"),
        correctAnswer = "这,难看",
        audioToSpeak = "这件颜色不难看。"
    ),
    Exercise(
        id = "u32_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声音",
        targetPinyin = "shēngyīn",
        targetTranslation = "suara",
        correctAnswer = "suara",
        audioToSpeak = "声音",
        pictureOptions = listOf(
            PictureOption("u32_s5_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u32_s5_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u32_s5_p1_p1_1", "suara", "", R.drawable.art_action_listen, true),
            PictureOption("u32_s5_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u32_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声",
        targetPinyin = "shēng",
        targetTranslation = "bunyi / nada",
        correctAnswer = "bunyi / nada",
        audioToSpeak = "声",
        pictureOptions = listOf(
            PictureOption("u32_s5_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u32_s5_p1_p2_1", "bunyi / nada", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u32_s5_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u32_s5_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u32_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s5_p1_q3_pc1_opt4", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s5_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u32_s5_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s5_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u32_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s5_p1_q3_pc2_opt4", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s5_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u32_s5_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s5_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u32_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p1_q3_1", "声音", "shēngyīn", "suara"),
            MatchPairItem("u32_s5_p1_q3_2", "声", "shēng", "bunyi / nada"),
            MatchPairItem("u32_s5_p1_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s5_p1_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suara",
        sentenceWithBlank = "声音 (________)",
        targetHanzi = "声音",
        targetPinyin = "shēngyīn",
        correctAnswer = "shengyin",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "y", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "声音"
    ),
    Exercise(
        id = "u32_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunyi / nada",
        sentenceWithBlank = "声 (________)",
        targetHanzi = "声",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "声"
    ),
    Exercise(
        id = "u32_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她的 声音 非常 温柔",
        targetPinyin = "Tāde shēngyīn fēicháng wēnróu",
        targetTranslation = "Suaranya sangat lembut.",
        options = listOf(
            "Suaranya sangat lembut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suaranya sangat lembut.",
        audioToSpeak = "她的声音非常温柔。"
    ),
    Exercise(
        id = "u32_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 颜色 不 难看",
        targetPinyin = "Zhè jiàn yánsè bù nánkàn",
        targetTranslation = "Warna baju ini tidak jelek kok.",
        options = listOf(
            "Warna baju ini tidak jelek kok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Warna baju ini tidak jelek kok.",
        audioToSpeak = "这件颜色不难看。"
    ),
    Exercise(
        id = "u32_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她的 声音 非常 温柔",
        targetPinyin = "Tāde shēngyīn fēicháng wēnróu",
        targetTranslation = "Suaranya sangat lembut.",
        sentenceWithBlank = "________nya sangat lembut.",
        options = listOf("pendek (tinggi)", "kurus", "gemuk", "suara"),
        correctAnswer = "suara",
        audioToSpeak = "她的声音非常温柔。"
    ),
    Exercise(
        id = "u32_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suaranya sangat lembut.",
        targetHanzi = "她的 声音 非常 温柔",
        targetPinyin = "Tāde shēngyīn fēicháng wēnróu",
        wordChips = listOf("她的:Tāde", "非常:fēicháng", "温柔:wēnróu", "声音:shēngyīn"),
        correctAnswer = "她的,声音,非常,温柔",
        illustrationRes = 0,
        audioToSpeak = "她的声音非常温柔。"
    ),
    Exercise(
        id = "u32_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Warna baju ini tidak jelek kok.",
        targetHanzi = "这 件 颜色 不 难看",
        targetPinyin = "Zhè jiàn yánsè bù nánkàn",
        wordChips = listOf("件:jiàn", "颜色:yánsè", "不:bù", "这:Zhè", "难看:nánkàn"),
        correctAnswer = "这,件,颜色,不,难看",
        audioToSpeak = "这件颜色不难看。"
    )
)

val bab32Stage5Part2Exercises = listOf(
    Exercise(
        id = "u32_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声",
        targetPinyin = "shēng",
        targetTranslation = "bunyi / nada",
        correctAnswer = "bunyi / nada",
        audioToSpeak = "声",
        pictureOptions = listOf(
            PictureOption("u32_s5_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u32_s5_p2_p1_1", "bunyi / nada", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u32_s5_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u32_s5_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u32_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难看",
        targetPinyin = "nánkàn",
        targetTranslation = "jelek / tidak enak dipandang",
        correctAnswer = "jelek / tidak enak dipandang",
        audioToSpeak = "难看",
        pictureOptions = listOf(
            PictureOption("u32_s5_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u32_s5_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u32_s5_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u32_s5_p2_p2_1", "jelek / tidak enak dipandang", "", R.drawable.art_food_chinese_cuisine, true)
        )
    ),
    Exercise(
        id = "u32_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s5_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u32_s5_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s5_p2_q3_pc1_opt2", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s5_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u32_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s5_p2_q3_pc2_opt2", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s5_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u32_s5_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u32_s5_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u32_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p2_q3_1", "声", "shēng", "bunyi / nada"),
            MatchPairItem("u32_s5_p2_q3_2", "难看", "nánkàn", "jelek / tidak enak dipandang"),
            MatchPairItem("u32_s5_p2_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s5_p2_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunyi / nada",
        sentenceWithBlank = "声 (________)",
        targetHanzi = "声",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "声"
    ),
    Exercise(
        id = "u32_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelek / tidak enak dipandang",
        sentenceWithBlank = "难看 (________)",
        targetHanzi = "难看",
        targetPinyin = "nánkàn",
        correctAnswer = "nankan",
        keyboardKeys = listOf("n", "a", "k", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "难看"
    ),
    Exercise(
        id = "u32_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汉语 有四 个声调 发音 准确很 重要",
        targetPinyin = "Hànyǔ yǒusì gèshēngdiào fāyīn zhǔnquèhěn zhòngyào",
        targetTranslation = "Bahasa Mandarin punya empat nada, pelafalan tepat sangat penting.",
        options = listOf(
            "Bahasa Mandarin punya empat nada, pelafalan tepat sangat penting.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahasa Mandarin punya empat nada, pelafalan tepat sangat penting.",
        audioToSpeak = "汉语有四个声调发音准确很重要。"
    ),
    Exercise(
        id = "u32_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听音乐 时声音 别开 太大 保护 耳朵",
        targetPinyin = "Tīngyīnyuè shíshēngyīn biékāi tàidà bǎohù ěrduo",
        targetTranslation = "Saat dengar musik jangan besarkan suara terlalu keras demi menjaga telinga.",
        options = listOf(
            "Saat dengar musik jangan besarkan suara terlalu keras demi menjaga telinga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat dengar musik jangan besarkan suara terlalu keras demi menjaga telinga.",
        audioToSpeak = "听音乐时声音别开太大保护耳朵。"
    ),
    Exercise(
        id = "u32_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "汉语 有四 个声调 发音 准确很 重要",
        targetPinyin = "Hànyǔ yǒusì gèshēngdiào fāyīn zhǔnquèhěn zhòngyào",
        targetTranslation = "Bahasa Mandarin punya empat nada, pelafalan tepat sangat penting.",
        sentenceWithBlank = "Arti dari 「声」 adalah ________.",
        options = listOf("kurus", "pendek (tinggi)", "gemuk", "bunyi"),
        correctAnswer = "bunyi",
        audioToSpeak = "汉语有四个声调发音准确很重要。"
    ),
    Exercise(
        id = "u32_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahasa Mandarin punya empat nada, pelafalan tepat sangat penting.",
        targetHanzi = "汉语 有四 个声调 发音 准确很 重要",
        targetPinyin = "Hànyǔ yǒusì gèshēngdiào fāyīn zhǔnquèhěn zhòngyào",
        wordChips = listOf("发音:fāyīn", "准确很:zhǔnquèhěn", "汉语:Hànyǔ", "个声调:gèshēngdiào", "重要:zhòngyào", "有四:yǒusì"),
        correctAnswer = "汉语,有四,个声调,发音,准确很,重要",
        illustrationRes = 0,
        audioToSpeak = "汉语有四个声调发音准确很重要。"
    ),
    Exercise(
        id = "u32_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat dengar musik jangan besarkan suara terlalu keras demi menjaga telinga.",
        targetHanzi = "听音乐 时声音 别开 太大 保护 耳朵",
        targetPinyin = "Tīngyīnyuè shíshēngyīn biékāi tàidà bǎohù ěrduo",
        wordChips = listOf("耳朵:ěrduo", "太大:tàidà", "别开:biékāi", "保护:bǎohù", "时声音:shíshēngyīn", "听音乐:Tīngyīnyuè"),
        correctAnswer = "听音乐,时声音,别开,太大,保护,耳朵",
        audioToSpeak = "听音乐时声音别开太大保护耳朵。"
    )
)
