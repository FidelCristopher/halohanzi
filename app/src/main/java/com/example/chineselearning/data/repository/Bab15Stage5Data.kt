package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 5: Terima Kasih & Sama-sama
 * Kosakata: 谢谢 (xièxie), 不客气 (bú kèqi)
 */

val bab15Stage5Part1Exercises = listOf(
    Exercise(
        id = "u15_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你帮我忙",
        targetPinyin = "Xièxie nǐ bāng wǒ máng",
        targetTranslation = "Terima kasih sudah membantu saya.",
        dialogueSpeakerText = "不客气这是应该的",
        dialogueSpeakerPinyin = "Búkèqi zhè shì yīnggāi de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("谢谢:Xièxie", "你:nǐ", "我:wǒ", "忙:máng", "帮:bāng"),
        correctAnswer = "谢谢,你,帮,我,忙",
        audioToSpeak = "谢谢你帮我忙。"
    ),
    Exercise(
        id = "u15_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不客气这是应该的",
        targetPinyin = "Búkèqi zhè shì yīnggāi de",
        targetTranslation = "Sama-sama, sudah semestinya.",
        dialogueSpeakerText = "谢谢你帮我忙",
        dialogueSpeakerPinyin = "Xièxie nǐ bāng wǒ máng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:zhè", "的:de", "不客气:Búkèqi", "应该:yīnggāi", "是:shì"),
        correctAnswer = "不客气,这,是,应该,的",
        audioToSpeak = "不客气这是应该的。"
    ),
    Exercise(
        id = "u15_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你帮我忙",
        targetPinyin = "Xièxie nǐ bāng wǒ máng",
        targetTranslation = "Terima kasih sudah membantu saya.",
        sentenceWithBlank = "____ 你 帮 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢:Xièxie", "忙:máng", "你:nǐ", "我:wǒ"),
        correctAnswer = "谢谢,忙",
        audioToSpeak = "谢谢你帮我忙。"
    ),
    Exercise(
        id = "u15_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不客气这是应该的",
        targetPinyin = "Búkèqi zhè shì yīnggāi de",
        targetTranslation = "Sama-sama, sudah semestinya.",
        sentenceWithBlank = "____ 这 是 应该 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不客气:Búkèqi", "的:de", "这:zhè", "应该:yīnggāi"),
        correctAnswer = "不客气,的",
        audioToSpeak = "不客气这是应该的。"
    ),
    Exercise(
        id = "u15_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谢谢",
        targetPinyin = "xièxie",
        targetTranslation = "terima kasih",
        correctAnswer = "terima kasih",
        audioToSpeak = "谢谢",
        pictureOptions = listOf(
            PictureOption("u15_s5_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u15_s5_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u15_s5_p1_p1_1", "terima kasih", "", R.drawable.art_etq_bow, true),
            PictureOption("u15_s5_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u15_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不客气",
        targetPinyin = "bú kèqi",
        targetTranslation = "sama-sama",
        correctAnswer = "sama-sama",
        audioToSpeak = "不客气",
        pictureOptions = listOf(
            PictureOption("u15_s5_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u15_s5_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u15_s5_p1_p2_1", "sama-sama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u15_s5_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u15_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s5_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u15_s5_p1_q3_pc1_opt1", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s5_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u15_s5_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u15_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s5_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u15_s5_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u15_s5_p1_q3_pc2_opt4", "ponsel / HP", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s5_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u15_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s5_p1_q3_1", "谢谢", "xièxie", "terima kasih"),
            MatchPairItem("u15_s5_p1_q3_2", "不客气", "bú kèqi", "sama-sama"),
            MatchPairItem("u15_s5_p1_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s5_p1_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terima kasih",
        sentenceWithBlank = "谢谢 (________)",
        targetHanzi = "谢谢",
        targetPinyin = "xièxie",
        correctAnswer = "xiexie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "谢谢"
    ),
    Exercise(
        id = "u15_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama-sama",
        sentenceWithBlank = "不客气 (________)",
        targetHanzi = "不客气",
        targetPinyin = "bú kèqi",
        correctAnswer = "bukeqi",
        keyboardKeys = listOf("b", "u", "k", "e", "q", "i", "a", "o", "d", "g", "h", "j"),
        audioToSpeak = "不客气"
    ),
    Exercise(
        id = "u15_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 帮 我 忙",
        targetPinyin = "Xièxie nǐ bāng wǒ máng",
        targetTranslation = "Terima kasih sudah membantu saya.",
        options = listOf(
            "Terima kasih sudah membantu saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih sudah membantu saya.",
        audioToSpeak = "谢谢你帮我忙。"
    ),
    Exercise(
        id = "u15_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不客气 这 是 应该 的",
        targetPinyin = "Búkèqi zhè shì yīnggāi de",
        targetTranslation = "Sama-sama, sudah semestinya.",
        options = listOf(
            "Sama-sama, sudah semestinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sama-sama, sudah semestinya.",
        audioToSpeak = "不客气这是应该的。"
    ),
    Exercise(
        id = "u15_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "谢谢 你 帮 我 忙",
        targetPinyin = "Xièxie nǐ bāng wǒ máng",
        targetTranslation = "Terima kasih sudah membantu saya.",
        sentenceWithBlank = "________ sudah membantu saya.",
        options = listOf("ponsel", "telepon", "terima kasih", "halo (saat menelepon)"),
        correctAnswer = "terima kasih",
        audioToSpeak = "谢谢你帮我忙。"
    ),
    Exercise(
        id = "u15_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih sudah membantu saya.",
        targetHanzi = "谢谢 你 帮 我 忙",
        targetPinyin = "Xièxie nǐ bāng wǒ máng",
        wordChips = listOf("谢谢:Xièxie", "你:nǐ", "我:wǒ", "忙:máng", "帮:bāng"),
        correctAnswer = "谢谢,你,帮,我,忙",
        illustrationRes = 0,
        audioToSpeak = "谢谢你帮我忙。"
    ),
    Exercise(
        id = "u15_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sama-sama, sudah semestinya.",
        targetHanzi = "不客气 这 是 应该 的",
        targetPinyin = "Búkèqi zhè shì yīnggāi de",
        wordChips = listOf("这:zhè", "的:de", "不客气:Búkèqi", "应该:yīnggāi", "是:shì"),
        correctAnswer = "不客气,这,是,应该,的",
        audioToSpeak = "不客气这是应该的。"
    )
)

val bab15Stage5Part2Exercises = listOf(
    Exercise(
        id = "u15_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谢谢",
        targetPinyin = "xièxie",
        targetTranslation = "terima kasih",
        correctAnswer = "terima kasih",
        audioToSpeak = "谢谢",
        pictureOptions = listOf(
            PictureOption("u15_s5_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u15_s5_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u15_s5_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u15_s5_p2_p1_1", "terima kasih", "", R.drawable.art_etq_bow, true)
        )
    ),
    Exercise(
        id = "u15_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不客气",
        targetPinyin = "bú kèqi",
        targetTranslation = "sama-sama",
        correctAnswer = "sama-sama",
        audioToSpeak = "不客气",
        pictureOptions = listOf(
            PictureOption("u15_s5_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u15_s5_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u15_s5_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u15_s5_p2_p2_1", "sama-sama", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u15_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s5_p2_q3_pc1_opt3", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s5_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u15_s5_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u15_s5_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u15_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s5_p2_q3_pc2_opt3", "ponsel / HP", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s5_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u15_s5_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u15_s5_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u15_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s5_p2_q3_1", "谢谢", "xièxie", "terima kasih"),
            MatchPairItem("u15_s5_p2_q3_2", "不客气", "bú kèqi", "sama-sama"),
            MatchPairItem("u15_s5_p2_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s5_p2_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terima kasih",
        sentenceWithBlank = "谢谢 (________)",
        targetHanzi = "谢谢",
        targetPinyin = "xièxie",
        correctAnswer = "xiexie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "谢谢"
    ),
    Exercise(
        id = "u15_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama-sama",
        sentenceWithBlank = "不客气 (________)",
        targetHanzi = "不客气",
        targetPinyin = "bú kèqi",
        correctAnswer = "bukeqi",
        keyboardKeys = listOf("b", "u", "k", "e", "q", "i", "a", "o", "d", "g", "h", "j"),
        audioToSpeak = "不客气"
    ),
    Exercise(
        id = "u15_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你教我 这么 多 实用 中文",
        targetPinyin = "Xièxie nǐjiāowǒ zhème duō shíyòng Zhōngwén",
        targetTranslation = "Terima kasih sudah mengajari saya banyak Mandarin praktis.",
        options = listOf(
            "Terima kasih sudah mengajari saya banyak Mandarin praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih sudah mengajari saya banyak Mandarin praktis.",
        audioToSpeak = "谢谢你教我这么多实用中文。"
    ),
    Exercise(
        id = "u15_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不客气 有 需要 随时 告诉 我",
        targetPinyin = "Búkèqi yǒu xūyào suíshí gàosu wǒ",
        targetTranslation = "Sama-sama, kalau butuh apa-apa kabari saya kapan saja.",
        options = listOf(
            "Sama-sama, kalau butuh apa-apa kabari saya kapan saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sama-sama, kalau butuh apa-apa kabari saya kapan saja.",
        audioToSpeak = "不客气有需要随时告诉我。"
    ),
    Exercise(
        id = "u15_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "谢谢 你教我 这么 多 实用 中文",
        targetPinyin = "Xièxie nǐjiāowǒ zhème duō shíyòng Zhōngwén",
        targetTranslation = "Terima kasih sudah mengajari saya banyak Mandarin praktis.",
        sentenceWithBlank = "________ sudah mengajari saya banyak Mandarin praktis.",
        options = listOf("halo (saat menelepon)", "ponsel", "telepon", "terima kasih"),
        correctAnswer = "terima kasih",
        audioToSpeak = "谢谢你教我这么多实用中文。"
    ),
    Exercise(
        id = "u15_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih sudah mengajari saya banyak Mandarin praktis.",
        targetHanzi = "谢谢 你教我 这么 多 实用 中文",
        targetPinyin = "Xièxie nǐjiāowǒ zhème duō shíyòng Zhōngwén",
        wordChips = listOf("中文:Zhōngwén", "实用:shíyòng", "多:duō", "这么:zhème", "你教我:nǐjiāowǒ", "谢谢:Xièxie"),
        correctAnswer = "谢谢,你教我,这么,多,实用,中文",
        illustrationRes = 0,
        audioToSpeak = "谢谢你教我这么多实用中文。"
    ),
    Exercise(
        id = "u15_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sama-sama, kalau butuh apa-apa kabari saya kapan saja.",
        targetHanzi = "不客气 有 需要 随时 告诉 我",
        targetPinyin = "Búkèqi yǒu xūyào suíshí gàosu wǒ",
        wordChips = listOf("有:yǒu", "随时:suíshí", "告诉:gàosu", "不客气:Búkèqi", "我:wǒ", "需要:xūyào"),
        correctAnswer = "不客气,有,需要,随时,告诉,我",
        audioToSpeak = "不客气有需要随时告诉我。"
    )
)
