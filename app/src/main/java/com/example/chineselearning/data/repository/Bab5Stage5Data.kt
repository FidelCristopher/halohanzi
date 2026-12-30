package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 5: Tidur & Beristirahat
 * Kosakata: 睡觉 (shuìjiào), 睡 (shuì), 休息 (xiūxi)
 */

val bab5Stage5Part1Exercises = listOf(
    Exercise(
        id = "u5_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "太晚了快睡觉",
        targetPinyin = "Tài wǎn le kuài shuìjiào",
        targetTranslation = "Sudah malam sekali, cepat tidur.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("睡觉:shuìjiào", "快:kuài", "晚:wǎn", "太:Tài", "了:le"),
        correctAnswer = "太,晚,了,快,睡觉",
        audioToSpeak = "太晚了快睡觉。"
    ),
    Exercise(
        id = "u5_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "累了就休息吧",
        targetPinyin = "Lèi le jiù xiūxi ba",
        targetTranslation = "Kalau lelah istirahat saja ya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("累:Lèi", "休息:xiūxi", "了:le", "吧:ba", "就:jiù"),
        correctAnswer = "累,了,就,休息,吧",
        audioToSpeak = "累了就休息吧。"
    ),
    Exercise(
        id = "u5_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "太晚了快睡觉",
        targetPinyin = "Tài wǎn le kuài shuìjiào",
        targetTranslation = "Sudah malam sekali, cepat tidur.",
        sentenceWithBlank = "____ 晚 了 快 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("太:Tài", "睡觉:shuìjiào", "快:kuài", "晚:wǎn"),
        correctAnswer = "太,睡觉",
        audioToSpeak = "太晚了快睡觉。"
    ),
    Exercise(
        id = "u5_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "累了就休息吧",
        targetPinyin = "Lèi le jiù xiūxi ba",
        targetTranslation = "Kalau lelah istirahat saja ya.",
        sentenceWithBlank = "____ 了 就 休息 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("累:Lèi", "吧:ba", "休息:xiūxi", "了:le"),
        correctAnswer = "累,吧",
        audioToSpeak = "累了就休息吧。"
    ),
    Exercise(
        id = "u5_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "睡觉",
        targetPinyin = "shuìjiào",
        targetTranslation = "tidur",
        correctAnswer = "tidur",
        audioToSpeak = "睡觉",
        pictureOptions = listOf(
            PictureOption("u5_s5_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u5_s5_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u5_s5_p1_p1_1", "tidur", "", R.drawable.art_action_sleep, true),
            PictureOption("u5_s5_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u5_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "睡",
        targetPinyin = "shuì",
        targetTranslation = "tidur (singkat)",
        correctAnswer = "tidur (singkat)",
        audioToSpeak = "睡",
        pictureOptions = listOf(
            PictureOption("u5_s5_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u5_s5_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u5_s5_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u5_s5_p1_p2_1", "tidur (singkat)", "", R.drawable.art_action_sleep, true)
        )
    ),
    Exercise(
        id = "u5_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s5_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u5_s5_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u5_s5_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u5_s5_p1_q3_pc1_opt4", "pagi hari", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s5_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u5_s5_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u5_s5_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u5_s5_p1_q3_pc2_opt3", "pagi / awal", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s5_p1_q3_1", "睡觉", "shuìjiào", "tidur"),
            MatchPairItem("u5_s5_p1_q3_2", "睡", "shuì", "tidur (singkat)"),
            MatchPairItem("u5_s5_p1_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s5_p1_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidur",
        sentenceWithBlank = "睡觉 (________)",
        targetHanzi = "睡觉",
        targetPinyin = "shuìjiào",
        correctAnswer = "shuijiao",
        keyboardKeys = listOf("s", "h", "u", "i", "j", "a", "o", "e", "b", "d", "g", "l"),
        audioToSpeak = "睡觉"
    ),
    Exercise(
        id = "u5_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidur (singkat)",
        sentenceWithBlank = "睡 (________)",
        targetHanzi = "睡",
        targetPinyin = "shuì",
        correctAnswer = "shui",
        keyboardKeys = listOf("s", "h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "睡"
    ),
    Exercise(
        id = "u5_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太 晚 了 快 睡觉",
        targetPinyin = "Tài wǎn le kuài shuìjiào",
        targetTranslation = "Sudah malam sekali, cepat tidur.",
        options = listOf(
            "Sudah malam sekali, cepat tidur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah malam sekali, cepat tidur.",
        audioToSpeak = "太晚了快睡觉。"
    ),
    Exercise(
        id = "u5_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "累 了 就 休息 吧",
        targetPinyin = "Lèi le jiù xiūxi ba",
        targetTranslation = "Kalau lelah istirahat saja ya.",
        options = listOf(
            "Kalau lelah istirahat saja ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau lelah istirahat saja ya.",
        audioToSpeak = "累了就休息吧。"
    ),
    Exercise(
        id = "u5_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "太 晚 了 快 睡觉",
        targetPinyin = "Tài wǎn le kuài shuìjiào",
        targetTranslation = "Sudah malam sekali, cepat tidur.",
        sentenceWithBlank = "Sudah malam sekali, cepat ________.",
        options = listOf("pagi hari", "pagi menjelang siang", "pagi", "tidur"),
        correctAnswer = "tidur",
        audioToSpeak = "太晚了快睡觉。"
    ),
    Exercise(
        id = "u5_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah malam sekali, cepat tidur.",
        targetHanzi = "太 晚 了 快 睡觉",
        targetPinyin = "Tài wǎn le kuài shuìjiào",
        wordChips = listOf("睡觉:shuìjiào", "快:kuài", "晚:wǎn", "太:Tài", "了:le"),
        correctAnswer = "太,晚,了,快,睡觉",
        illustrationRes = 0,
        audioToSpeak = "太晚了快睡觉。"
    ),
    Exercise(
        id = "u5_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalau lelah istirahat saja ya.",
        targetHanzi = "累 了 就 休息 吧",
        targetPinyin = "Lèi le jiù xiūxi ba",
        wordChips = listOf("累:Lèi", "休息:xiūxi", "了:le", "吧:ba", "就:jiù"),
        correctAnswer = "累,了,就,休息,吧",
        audioToSpeak = "累了就休息吧。"
    )
)

val bab5Stage5Part2Exercises = listOf(
    Exercise(
        id = "u5_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "睡",
        targetPinyin = "shuì",
        targetTranslation = "tidur (singkat)",
        correctAnswer = "tidur (singkat)",
        audioToSpeak = "睡",
        pictureOptions = listOf(
            PictureOption("u5_s5_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u5_s5_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u5_s5_p2_p1_1", "tidur (singkat)", "", R.drawable.art_action_sleep, true),
            PictureOption("u5_s5_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u5_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "休息",
        targetPinyin = "xiūxi",
        targetTranslation = "istirahat",
        correctAnswer = "istirahat",
        audioToSpeak = "休息",
        pictureOptions = listOf(
            PictureOption("u5_s5_p2_p2_1", "istirahat", "", R.drawable.art_action_sleep, true),
            PictureOption("u5_s5_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u5_s5_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u5_s5_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u5_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s5_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u5_s5_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u5_s5_p2_q3_pc1_opt3", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s5_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u5_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s5_p2_q3_pc2_opt3", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s5_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u5_s5_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u5_s5_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u5_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s5_p2_q3_1", "睡", "shuì", "tidur (singkat)"),
            MatchPairItem("u5_s5_p2_q3_2", "休息", "xiūxi", "istirahat"),
            MatchPairItem("u5_s5_p2_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s5_p2_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidur (singkat)",
        sentenceWithBlank = "睡 (________)",
        targetHanzi = "睡",
        targetPinyin = "shuì",
        correctAnswer = "shui",
        keyboardKeys = listOf("s", "h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "睡"
    ),
    Exercise(
        id = "u5_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "istirahat",
        sentenceWithBlank = "休息 (________)",
        targetHanzi = "休息",
        targetPinyin = "xiūxi",
        correctAnswer = "xiuxi",
        keyboardKeys = listOf("x", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "休息"
    ),
    Exercise(
        id = "u5_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 我睡 了 八 个 小时",
        targetPinyin = "Zuówǎn wǒshuì le bā gè xiǎoshí",
        targetTranslation = "Semalam saya tidur delapan jam.",
        options = listOf(
            "Semalam saya tidur delapan jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semalam saya tidur delapan jam.",
        audioToSpeak = "昨晚我睡了八个小时。"
    ),
    Exercise(
        id = "u5_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作一 上午 了 休息 一会儿 吧",
        targetPinyin = "Gōngzuòyí shàngwǔ le xiūxi yíhuìr ba",
        targetTranslation = "Sudah bekerja sepanjang pagi, istirahat sebentar yuk.",
        options = listOf(
            "Sudah bekerja sepanjang pagi, istirahat sebentar yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah bekerja sepanjang pagi, istirahat sebentar yuk.",
        audioToSpeak = "工作一上午了休息一会儿吧。"
    ),
    Exercise(
        id = "u5_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨晚 我睡 了 八 个 小时",
        targetPinyin = "Zuówǎn wǒshuì le bā gè xiǎoshí",
        targetTranslation = "Semalam saya tidur delapan jam.",
        sentenceWithBlank = "Semalam saya ________ delapan jam.",
        options = listOf("tidur (singkat)", "pagi hari", "pagi menjelang siang", "pagi"),
        correctAnswer = "tidur (singkat)",
        audioToSpeak = "昨晚我睡了八个小时。"
    ),
    Exercise(
        id = "u5_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semalam saya tidur delapan jam.",
        targetHanzi = "昨晚 我睡 了 八 个 小时",
        targetPinyin = "Zuówǎn wǒshuì le bā gè xiǎoshí",
        wordChips = listOf("了:le", "八:bā", "我睡:wǒshuì", "昨晚:Zuówǎn", "个:gè", "小时:xiǎoshí"),
        correctAnswer = "昨晚,我睡,了,八,个,小时",
        illustrationRes = 0,
        audioToSpeak = "昨晚我睡了八个小时。"
    ),
    Exercise(
        id = "u5_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sudah bekerja sepanjang pagi, istirahat sebentar yuk.",
        targetHanzi = "工作一 上午 了 休息 一会儿 吧",
        targetPinyin = "Gōngzuòyí shàngwǔ le xiūxi yíhuìr ba",
        wordChips = listOf("休息:xiūxi", "了:le", "工作一:Gōngzuòyí", "上午:shàngwǔ", "吧:ba", "一会儿:yíhuìr"),
        correctAnswer = "工作一,上午,了,休息,一会儿,吧",
        audioToSpeak = "工作一上午了休息一会儿吧。"
    )
)
