package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 6: Sarapan, Makan Siang & Malam
 * Kosakata: 早饭 (zǎofàn), 午饭 (wǔfàn), 晚饭 (wǎnfàn)
 */

val bab5Stage6Part1Exercises = listOf(
    Exercise(
        id = "u5_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你吃早饭了吗",
        targetPinyin = "Nǐ chī zǎofàn le ma",
        targetTranslation = "Kamu sudah sarapan?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "吗:ma", "早饭:zǎofàn", "吃:chī", "了:le"),
        correctAnswer = "你,吃,早饭,了,吗",
        audioToSpeak = "你吃早饭了吗。"
    ),
    Exercise(
        id = "u5_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚饭我在家吃",
        targetPinyin = "Wǎnfàn wǒ zài jiā chī",
        targetTranslation = "Makan malam saya makan di rumah.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:chī", "我:wǒ", "在:zài", "晚饭:Wǎnfàn", "家:jiā"),
        correctAnswer = "晚饭,我,在,家,吃",
        audioToSpeak = "晚饭我在家吃。"
    ),
    Exercise(
        id = "u5_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你吃早饭了吗",
        targetPinyin = "Nǐ chī zǎofàn le ma",
        targetTranslation = "Kamu sudah sarapan?",
        sentenceWithBlank = "____ 吃 早饭 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吗:ma", "早饭:zǎofàn", "吃:chī"),
        correctAnswer = "你,吗",
        audioToSpeak = "你吃早饭了吗。"
    ),
    Exercise(
        id = "u5_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚饭我在家吃",
        targetPinyin = "Wǎnfàn wǒ zài jiā chī",
        targetTranslation = "Makan malam saya makan di rumah.",
        sentenceWithBlank = "____ 我 在 家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚饭:Wǎnfàn", "吃:chī", "我:wǒ", "在:zài"),
        correctAnswer = "晚饭,吃",
        audioToSpeak = "晚饭我在家吃。"
    ),
    Exercise(
        id = "u5_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早饭",
        targetPinyin = "zǎofàn",
        targetTranslation = "sarapan",
        correctAnswer = "sarapan",
        audioToSpeak = "早饭",
        pictureOptions = listOf(
            PictureOption("u5_s6_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u5_s6_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u5_s6_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u5_s6_p1_p1_1", "sarapan", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u5_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "午饭",
        targetPinyin = "wǔfàn",
        targetTranslation = "makan siang",
        correctAnswer = "makan siang",
        audioToSpeak = "午饭",
        pictureOptions = listOf(
            PictureOption("u5_s6_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u5_s6_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u5_s6_p1_p2_1", "makan siang", "", R.drawable.art_action_eat, true),
            PictureOption("u5_s6_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u5_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s6_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u5_s6_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u5_s6_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u5_s6_p1_q3_pc1_opt2", "pagi hari", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s6_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u5_s6_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u5_s6_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u5_s6_p1_q3_pc2_opt3", "pagi / awal", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s6_p1_q3_1", "早饭", "zǎofàn", "sarapan"),
            MatchPairItem("u5_s6_p1_q3_2", "午饭", "wǔfàn", "makan siang"),
            MatchPairItem("u5_s6_p1_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s6_p1_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sarapan",
        sentenceWithBlank = "早饭 (________)",
        targetHanzi = "早饭",
        targetPinyin = "zǎofàn",
        correctAnswer = "zaofan",
        keyboardKeys = listOf("z", "a", "o", "f", "n", "e", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "早饭"
    ),
    Exercise(
        id = "u5_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makan siang",
        sentenceWithBlank = "午饭 (________)",
        targetHanzi = "午饭",
        targetPinyin = "wǔfàn",
        correctAnswer = "wufan",
        keyboardKeys = listOf("w", "u", "f", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "午饭"
    ),
    Exercise(
        id = "u5_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 吃 早饭 了 吗",
        targetPinyin = "Nǐ chī zǎofàn le ma",
        targetTranslation = "Kamu sudah sarapan?",
        options = listOf(
            "Kamu sudah sarapan?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu sudah sarapan?",
        audioToSpeak = "你吃早饭了吗。"
    ),
    Exercise(
        id = "u5_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭 我 在 家 吃",
        targetPinyin = "Wǎnfàn wǒ zài jiā chī",
        targetTranslation = "Makan malam saya makan di rumah.",
        options = listOf(
            "Makan malam saya makan di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Makan malam saya makan di rumah.",
        audioToSpeak = "晚饭我在家吃。"
    ),
    Exercise(
        id = "u5_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 吃 早饭 了 吗",
        targetPinyin = "Nǐ chī zǎofàn le ma",
        targetTranslation = "Kamu sudah sarapan?",
        sentenceWithBlank = "Kamu sudah ________?",
        options = listOf("pagi hari", "sarapan", "pagi menjelang siang", "pagi"),
        correctAnswer = "sarapan",
        audioToSpeak = "你吃早饭了吗。"
    ),
    Exercise(
        id = "u5_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu sudah sarapan?",
        targetHanzi = "你 吃 早饭 了 吗",
        targetPinyin = "Nǐ chī zǎofàn le ma",
        wordChips = listOf("你:Nǐ", "吗:ma", "早饭:zǎofàn", "吃:chī", "了:le"),
        correctAnswer = "你,吃,早饭,了,吗",
        illustrationRes = 0,
        audioToSpeak = "你吃早饭了吗。"
    ),
    Exercise(
        id = "u5_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Makan malam saya makan di rumah.",
        targetHanzi = "晚饭 我 在 家 吃",
        targetPinyin = "Wǎnfàn wǒ zài jiā chī",
        wordChips = listOf("吃:chī", "我:wǒ", "在:zài", "晚饭:Wǎnfàn", "家:jiā"),
        correctAnswer = "晚饭,我,在,家,吃",
        audioToSpeak = "晚饭我在家吃。"
    )
)

val bab5Stage6Part2Exercises = listOf(
    Exercise(
        id = "u5_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "午饭",
        targetPinyin = "wǔfàn",
        targetTranslation = "makan siang",
        correctAnswer = "makan siang",
        audioToSpeak = "午饭",
        pictureOptions = listOf(
            PictureOption("u5_s6_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u5_s6_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u5_s6_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u5_s6_p2_p1_1", "makan siang", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u5_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚饭",
        targetPinyin = "wǎnfàn",
        targetTranslation = "makan malam",
        correctAnswer = "makan malam",
        audioToSpeak = "晚饭",
        pictureOptions = listOf(
            PictureOption("u5_s6_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u5_s6_p2_p2_1", "makan malam", "", R.drawable.art_action_eat, true),
            PictureOption("u5_s6_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u5_s6_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u5_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s6_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u5_s6_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u5_s6_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u5_s6_p2_q3_pc1_opt3", "pagi hari", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s6_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u5_s6_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u5_s6_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u5_s6_p2_q3_pc2_opt2", "pagi / awal", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s6_p2_q3_1", "午饭", "wǔfàn", "makan siang"),
            MatchPairItem("u5_s6_p2_q3_2", "晚饭", "wǎnfàn", "makan malam"),
            MatchPairItem("u5_s6_p2_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s6_p2_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makan siang",
        sentenceWithBlank = "午饭 (________)",
        targetHanzi = "午饭",
        targetPinyin = "wǔfàn",
        correctAnswer = "wufan",
        keyboardKeys = listOf("w", "u", "f", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "午饭"
    ),
    Exercise(
        id = "u5_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makan malam",
        sentenceWithBlank = "晚饭 (________)",
        targetHanzi = "晚饭",
        targetPinyin = "wǎnfàn",
        correctAnswer = "wanfan",
        keyboardKeys = listOf("w", "a", "n", "f", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "晚饭"
    ),
    Exercise(
        id = "u5_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中午 我和 同学 一起 吃 午饭",
        targetPinyin = "Zhōngwǔ wǒhé tóngxué yìqǐ chī wǔfàn",
        targetTranslation = "Siang ini saya makan siang bersama teman sekelas.",
        options = listOf(
            "Siang ini saya makan siang bersama teman sekelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siang ini saya makan siang bersama teman sekelas.",
        audioToSpeak = "中午我和同学一起吃午饭。"
    ),
    Exercise(
        id = "u5_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早饭吃 面包 喝 牛奶 很 方便",
        targetPinyin = "Zǎofànchī miànbāo hē niúnǎi hěn fāngbiàn",
        targetTranslation = "Sarapan makan roti dan minum susu sangat praktis.",
        options = listOf(
            "Sarapan makan roti dan minum susu sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sarapan makan roti dan minum susu sangat praktis.",
        audioToSpeak = "早饭吃面包喝牛奶很方便。"
    ),
    Exercise(
        id = "u5_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "中午 我和 同学 一起 吃 午饭",
        targetPinyin = "Zhōngwǔ wǒhé tóngxué yìqǐ chī wǔfàn",
        targetTranslation = "Siang ini saya makan siang bersama teman sekelas.",
        sentenceWithBlank = "Siang ini saya ________ bersama teman sekelas.",
        options = listOf("pagi hari", "makan siang", "pagi", "pagi menjelang siang"),
        correctAnswer = "makan siang",
        audioToSpeak = "中午我和同学一起吃午饭。"
    ),
    Exercise(
        id = "u5_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siang ini saya makan siang bersama teman sekelas.",
        targetHanzi = "中午 我和 同学 一起 吃 午饭",
        targetPinyin = "Zhōngwǔ wǒhé tóngxué yìqǐ chī wǔfàn",
        wordChips = listOf("中午:Zhōngwǔ", "同学:tóngxué", "吃:chī", "午饭:wǔfàn", "我和:wǒhé", "一起:yìqǐ"),
        correctAnswer = "中午,我和,同学,一起,吃,午饭",
        illustrationRes = 0,
        audioToSpeak = "中午我和同学一起吃午饭。"
    ),
    Exercise(
        id = "u5_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sarapan makan roti dan minum susu sangat praktis.",
        targetHanzi = "早饭吃 面包 喝 牛奶 很 方便",
        targetPinyin = "Zǎofànchī miànbāo hē niúnǎi hěn fāngbiàn",
        wordChips = listOf("喝:hē", "很:hěn", "早饭吃:Zǎofànchī", "方便:fāngbiàn", "牛奶:niúnǎi", "面包:miànbāo"),
        correctAnswer = "早饭吃,面包,喝,牛奶,很,方便",
        audioToSpeak = "早饭吃面包喝牛奶很方便。"
    )
)
