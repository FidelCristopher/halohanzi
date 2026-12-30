package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 27 - Stage 3: Internetan & Di Internet
 * Kosakata: 上网 (shàngwǎng), 网上 (wǎngshang)
 */

val bab27Stage3Part1Exercises = listOf(
    Exercise(
        id = "u27_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢上网查资料",
        targetPinyin = "Wǒ xǐhuan shàngwǎng chá zīliào",
        targetTranslation = "Saya suka mencari materi di internet.",
        dialogueSpeakerText = "网上买东西很方便",
        dialogueSpeakerPinyin = "Wǎngshang mǎi dōngxi hěn fāngbiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "资料:zīliào", "查:chá", "上网:shàngwǎng", "我:Wǒ"),
        correctAnswer = "我,喜欢,上网,查,资料",
        audioToSpeak = "我喜欢上网查资料。"
    ),
    Exercise(
        id = "u27_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "网上买东西很方便",
        targetPinyin = "Wǎngshang mǎi dōngxi hěn fāngbiàn",
        targetTranslation = "Belanja online sangat praktis.",
        dialogueSpeakerText = "我喜欢上网查资料",
        dialogueSpeakerPinyin = "Wǒ xǐhuan shàngwǎng chá zīliào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("方便:fāngbiàn", "买:mǎi", "东西:dōngxi", "网上:Wǎngshang", "很:hěn"),
        correctAnswer = "网上,买,东西,很,方便",
        audioToSpeak = "网上买东西很方便。"
    ),
    Exercise(
        id = "u27_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢上网查资料",
        targetPinyin = "Wǒ xǐhuan shàngwǎng chá zīliào",
        targetTranslation = "Saya suka mencari materi di internet.",
        sentenceWithBlank = "____ 喜欢 上网 查 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "资料:zīliào", "喜欢:xǐhuan", "查:chá"),
        correctAnswer = "我,资料",
        audioToSpeak = "我喜欢上网查资料。"
    ),
    Exercise(
        id = "u27_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "网上买东西很方便",
        targetPinyin = "Wǎngshang mǎi dōngxi hěn fāngbiàn",
        targetTranslation = "Belanja online sangat praktis.",
        sentenceWithBlank = "____ 买 东西 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("网上:Wǎngshang", "方便:fāngbiàn", "买:mǎi", "东西:dōngxi"),
        correctAnswer = "网上,方便",
        audioToSpeak = "网上买东西很方便。"
    ),
    Exercise(
        id = "u27_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上网",
        targetPinyin = "shàngwǎng",
        targetTranslation = "berselancar internet",
        correctAnswer = "berselancar internet",
        audioToSpeak = "上网",
        pictureOptions = listOf(
            PictureOption("u27_s3_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u27_s3_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u27_s3_p1_p1_1", "berselancar internet", "", R.drawable.art_digi_internet, true),
            PictureOption("u27_s3_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u27_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网上",
        targetPinyin = "wǎngshang",
        targetTranslation = "di internet / daring",
        correctAnswer = "di internet / daring",
        audioToSpeak = "网上",
        pictureOptions = listOf(
            PictureOption("u27_s3_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u27_s3_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u27_s3_p1_p2_1", "di internet / daring", "", R.drawable.art_digi_internet, true),
            PictureOption("u27_s3_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u27_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s3_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u27_s3_p1_q3_pc1_opt3", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s3_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u27_s3_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u27_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s3_p1_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u27_s3_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u27_s3_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u27_s3_p1_q3_pc2_opt1", "melukis / lukisan", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u27_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s3_p1_q3_1", "上网", "shàngwǎng", "berselancar internet"),
            MatchPairItem("u27_s3_p1_q3_2", "网上", "wǎngshang", "di internet / daring"),
            MatchPairItem("u27_s3_p1_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s3_p1_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berselancar internet",
        sentenceWithBlank = "上网 (________)",
        targetHanzi = "上网",
        targetPinyin = "shàngwǎng",
        correctAnswer = "shangwang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "上网"
    ),
    Exercise(
        id = "u27_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di internet / daring",
        sentenceWithBlank = "网上 (________)",
        targetHanzi = "网上",
        targetPinyin = "wǎngshang",
        correctAnswer = "wangshang",
        keyboardKeys = listOf("w", "a", "n", "g", "s", "h", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "网上"
    ),
    Exercise(
        id = "u27_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 上网 查 资料",
        targetPinyin = "Wǒ xǐhuan shàngwǎng chá zīliào",
        targetTranslation = "Saya suka mencari materi di internet.",
        options = listOf(
            "Saya suka mencari materi di internet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya suka mencari materi di internet.",
        audioToSpeak = "我喜欢上网查资料。"
    ),
    Exercise(
        id = "u27_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "网上 买 东西 很 方便",
        targetPinyin = "Wǎngshang mǎi dōngxi hěn fāngbiàn",
        targetTranslation = "Belanja online sangat praktis.",
        options = listOf(
            "Belanja online sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belanja online sangat praktis.",
        audioToSpeak = "网上买东西很方便。"
    ),
    Exercise(
        id = "u27_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 喜欢 上网 查 资料",
        targetPinyin = "Wǒ xǐhuan shàngwǎng chá zīliào",
        targetTranslation = "Saya suka mencari materi di internet.",
        sentenceWithBlank = "Arti dari 「上网」 adalah ________.",
        options = listOf("melukis", "hobi", "bunga", "berselancar internet"),
        correctAnswer = "berselancar internet",
        audioToSpeak = "我喜欢上网查资料。"
    ),
    Exercise(
        id = "u27_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka mencari materi di internet.",
        targetHanzi = "我 喜欢 上网 查 资料",
        targetPinyin = "Wǒ xǐhuan shàngwǎng chá zīliào",
        wordChips = listOf("喜欢:xǐhuan", "资料:zīliào", "查:chá", "上网:shàngwǎng", "我:Wǒ"),
        correctAnswer = "我,喜欢,上网,查,资料",
        illustrationRes = 0,
        audioToSpeak = "我喜欢上网查资料。"
    ),
    Exercise(
        id = "u27_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Belanja online sangat praktis.",
        targetHanzi = "网上 买 东西 很 方便",
        targetPinyin = "Wǎngshang mǎi dōngxi hěn fāngbiàn",
        wordChips = listOf("方便:fāngbiàn", "买:mǎi", "东西:dōngxi", "网上:Wǎngshang", "很:hěn"),
        correctAnswer = "网上,买,东西,很,方便",
        audioToSpeak = "网上买东西很方便。"
    )
)

val bab27Stage3Part2Exercises = listOf(
    Exercise(
        id = "u27_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上网",
        targetPinyin = "shàngwǎng",
        targetTranslation = "berselancar internet",
        correctAnswer = "berselancar internet",
        audioToSpeak = "上网",
        pictureOptions = listOf(
            PictureOption("u27_s3_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u27_s3_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u27_s3_p2_p1_1", "berselancar internet", "", R.drawable.art_digi_internet, true),
            PictureOption("u27_s3_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u27_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网上",
        targetPinyin = "wǎngshang",
        targetTranslation = "di internet / daring",
        correctAnswer = "di internet / daring",
        audioToSpeak = "网上",
        pictureOptions = listOf(
            PictureOption("u27_s3_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u27_s3_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u27_s3_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u27_s3_p2_p2_1", "di internet / daring", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u27_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s3_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u27_s3_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u27_s3_p2_q3_pc1_opt1", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s3_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u27_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s3_p2_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u27_s3_p2_q3_pc2_opt4", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s3_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u27_s3_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u27_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s3_p2_q3_1", "上网", "shàngwǎng", "berselancar internet"),
            MatchPairItem("u27_s3_p2_q3_2", "网上", "wǎngshang", "di internet / daring"),
            MatchPairItem("u27_s3_p2_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s3_p2_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berselancar internet",
        sentenceWithBlank = "上网 (________)",
        targetHanzi = "上网",
        targetPinyin = "shàngwǎng",
        correctAnswer = "shangwang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "上网"
    ),
    Exercise(
        id = "u27_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di internet / daring",
        sentenceWithBlank = "网上 (________)",
        targetHanzi = "网上",
        targetPinyin = "wǎngshang",
        correctAnswer = "wangshang",
        keyboardKeys = listOf("w", "a", "n", "g", "s", "h", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "网上"
    ),
    Exercise(
        id = "u27_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上上网 时间 别太长 注意 保护 视力",
        targetPinyin = "Wǎnshangshàngwǎng shíjiān biétàicháng zhùyì bǎohù shìlì",
        targetTranslation = "Malam hari jangan terlalu lama internetan, jaga kesehatan mata.",
        options = listOf(
            "Malam hari jangan terlalu lama internetan, jaga kesehatan mata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam hari jangan terlalu lama internetan, jaga kesehatan mata.",
        audioToSpeak = "晚上上网时间别太长注意保护视力。"
    ),
    Exercise(
        id = "u27_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在 网上 订了 两张 周末的 电影票",
        targetPinyin = "Wǒzài wǎngshang dìngle liǎngzhāng zhōumòde diànyǐngpiào",
        targetTranslation = "Saya memesan dua tiket bioskop akhir pekan secara online.",
        options = listOf(
            "Saya memesan dua tiket bioskop akhir pekan secara online.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya memesan dua tiket bioskop akhir pekan secara online.",
        audioToSpeak = "我在网上订了两张周末的电影票。"
    ),
    Exercise(
        id = "u27_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚上上网 时间 别太长 注意 保护 视力",
        targetPinyin = "Wǎnshangshàngwǎng shíjiān biétàicháng zhùyì bǎohù shìlì",
        targetTranslation = "Malam hari jangan terlalu lama internetan, jaga kesehatan mata.",
        sentenceWithBlank = "Arti dari 「上网」 adalah ________.",
        options = listOf("bunga", "hobi", "melukis", "berselancar internet"),
        correctAnswer = "berselancar internet",
        audioToSpeak = "晚上上网时间别太长注意保护视力。"
    ),
    Exercise(
        id = "u27_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam hari jangan terlalu lama internetan, jaga kesehatan mata.",
        targetHanzi = "晚上上网 时间 别太长 注意 保护 视力",
        targetPinyin = "Wǎnshangshàngwǎng shíjiān biétàicháng zhùyì bǎohù shìlì",
        wordChips = listOf("注意:zhùyì", "别太长:biétàicháng", "晚上上网:Wǎnshangshàngwǎng", "视力:shìlì", "保护:bǎohù", "时间:shíjiān"),
        correctAnswer = "晚上上网,时间,别太长,注意,保护,视力",
        illustrationRes = 0,
        audioToSpeak = "晚上上网时间别太长注意保护视力。"
    ),
    Exercise(
        id = "u27_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya memesan dua tiket bioskop akhir pekan secara online.",
        targetHanzi = "我在 网上 订了 两张 周末的 电影票",
        targetPinyin = "Wǒzài wǎngshang dìngle liǎngzhāng zhōumòde diànyǐngpiào",
        wordChips = listOf("网上:wǎngshang", "两张:liǎngzhāng", "订了:dìngle", "周末的:zhōumòde", "电影票:diànyǐngpiào", "我在:Wǒzài"),
        correctAnswer = "我在,网上,订了,两张,周末的,电影票",
        audioToSpeak = "我在网上订了两张周末的电影票。"
    )
)
