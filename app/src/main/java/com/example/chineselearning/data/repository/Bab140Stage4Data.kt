package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab140Stage4Part1Exercises = listOf(
    Exercise(
        id = "u140_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天果然下雨了。",
        targetPinyin = "Jīntiān guǒrán xiàyǔ le.",
        targetTranslation = "Hari ini memang turun hujan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "今天:Jīntiān", "下雨:xiàyǔ", "果然:guǒrán"),
        correctAnswer = "今天,果然,下雨,了。",
        audioToSpeak = "今天果然下雨了。"
    ),
    Exercise(
        id = "u140_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这只是偶然。",
        targetPinyin = "Zhè zhǐ shì ǒurán.",
        targetTranslation = "Ini hanyalah kebetulan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "偶然。:ǒurán.", "是:shì", "只:zhǐ"),
        correctAnswer = "这,只,是,偶然。",
        audioToSpeak = "这只是偶然。"
    ),
    Exercise(
        id = "u140_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天果然下雨了。",
        targetPinyin = "Jīntiān guǒrán xiàyǔ le.",
        targetTranslation = "Hari ini memang turun hujan.",
        sentenceWithBlank = "____ 果然 下雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "了。:le.", "下雨:xiàyǔ", "果然:guǒrán"),
        correctAnswer = "今天,了。",
        audioToSpeak = "今天果然下雨了。"
    ),
    Exercise(
        id = "u140_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这只是偶然。",
        targetPinyin = "Zhè zhǐ shì ǒurán.",
        targetTranslation = "Ini hanyalah kebetulan.",
        sentenceWithBlank = "____ 只 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "偶然。:ǒurán.", "是:shì", "只:zhǐ"),
        correctAnswer = "这,偶然。",
        audioToSpeak = "这只是偶然。"
    ),
    Exercise(
        id = "u140_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果然",
        targetPinyin = "guǒrán",
        targetTranslation = "memang, sesuai dugaan",
        correctAnswer = "memang, sesuai dugaan",
        audioToSpeak = "果然",
        pictureOptions = listOf(
            PictureOption("u140_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u140_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u140_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s4_p1_opt1_1", "memang, sesuai dugaan", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u140_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居然",
        targetPinyin = "jūrán",
        targetTranslation = "ternyata, di luar dugaan",
        correctAnswer = "ternyata, di luar dugaan",
        audioToSpeak = "居然",
        pictureOptions = listOf(
            PictureOption("u140_s4_p1_opt2_1", "ternyata, di luar dugaan", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u140_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u140_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u140_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u140_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偶然",
        targetPinyin = "ǒurán",
        targetTranslation = "kebetulan",
        correctAnswer = "kebetulan",
        audioToSpeak = "偶然",
        pictureOptions = listOf(
            PictureOption("u140_s4_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s4_p1_q3_pc1_opt2", "kebetulan", "", R.drawable.art_person_single, true),
            PictureOption("u140_s4_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u140_s4_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u140_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s4_p1_m3_1", "果然", "guǒrán", "memang, sesuai dugaan"),
            MatchPairItem("u140_s4_p1_m3_2", "居然", "jūrán", "ternyata, di luar dugaan"),
            MatchPairItem("u140_s4_p1_m3_3", "偶然", "ǒurán", "kebetulan")
        )
    ),

    Exercise(
        id = "u140_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memang, sesuai dugaan",
        sentenceWithBlank = "果然 (________)",
        targetHanzi = "果然",
        targetPinyin = "guǒrán",
        correctAnswer = "guoran",
        keyboardKeys = listOf("g", "u", "o", "r", "a", "n", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "果然"
    ),

    Exercise(
        id = "u140_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ternyata, di luar dugaan",
        sentenceWithBlank = "居然 (________)",
        targetHanzi = "居然",
        targetPinyin = "jūrán",
        correctAnswer = "juran",
        keyboardKeys = listOf("j", "u", "r", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "居然"
    ),

    Exercise(
        id = "u140_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 果然 下雨 了。",
        targetPinyin = "Jīntiān guǒrán xiàyǔ le.",
        targetTranslation = "Hari ini memang turun hujan.",
        correctAnswer = "Hari ini memang turun hujan.",
        audioToSpeak = "今天果然下雨了。",
        options = listOf(
            "Hari ini memang turun hujan.",
            "Mobil ada di dalam garasi.",
            "Kami menunggu kereta di atas peron.",
            "Ayah memarkir mobil ke dalam garasi."
        )
    ),

    Exercise(
        id = "u140_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 只 是 偶然。",
        targetPinyin = "Zhè zhǐ shì ǒurán.",
        targetTranslation = "Ini hanyalah kebetulan.",
        correctAnswer = "Ini hanyalah kebetulan.",
        illustrationRes = 0,
        audioToSpeak = "这只是偶然。",
        options = listOf(
            "Ini hanyalah kebetulan.",
            "Saya secara kebetulan bertemu dengannya di jalan.",
            "Dia masih tetap bekerja.",
            "Jangan punya pikiran negatif."
        )
    ),

    Exercise(
        id = "u140_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini memang turun hujan.",
        targetHanzi = "今天 果然 下雨 了。",
        targetPinyin = "Jīntiān guǒrán xiàyǔ le.",
        wordChips = listOf("了。:le.", "今天:Jīntiān", "下雨:xiàyǔ", "果然:guǒrán"),
        correctAnswer = "今天,果然,下雨,了。",
        illustrationRes = 0,
        audioToSpeak = "今天果然下雨了。"
    ),

    Exercise(
        id = "u140_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini hanyalah kebetulan.",
        targetHanzi = "这 只 是 偶然。",
        targetPinyin = "Zhè zhǐ shì ǒurán.",
        wordChips = listOf("这:Zhè", "偶然。:ǒurán.", "是:shì", "只:zhǐ"),
        correctAnswer = "这,只,是,偶然。",
        audioToSpeak = "这只是偶然。"
    )
)

val bab140Stage4Part2Exercises = listOf(
    Exercise(
        id = "u140_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居然",
        targetPinyin = "jūrán",
        targetTranslation = "ternyata, di luar dugaan",
        correctAnswer = "ternyata, di luar dugaan",
        audioToSpeak = "居然",
        pictureOptions = listOf(
            PictureOption("u140_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u140_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u140_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s4_p2_opt1_1", "ternyata, di luar dugaan", "", R.drawable.art_emotion_surprise, true)
        )
    ),

    Exercise(
        id = "u140_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偶然",
        targetPinyin = "ǒurán",
        targetTranslation = "kebetulan",
        correctAnswer = "kebetulan",
        audioToSpeak = "偶然",
        pictureOptions = listOf(
            PictureOption("u140_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u140_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u140_s4_p2_opt2_1", "kebetulan", "", R.drawable.art_person_single, true)
        )
    ),

    Exercise(
        id = "u140_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果然",
        targetPinyin = "guǒrán",
        targetTranslation = "memang, sesuai dugaan",
        correctAnswer = "memang, sesuai dugaan",
        audioToSpeak = "果然",
        pictureOptions = listOf(
            PictureOption("u140_s4_p2_q3_pc1_opt3", "memang, sesuai dugaan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u140_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u140_s4_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u140_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s4_p2_m3_1", "果然", "guǒrán", "memang, sesuai dugaan"),
            MatchPairItem("u140_s4_p2_m3_2", "居然", "jūrán", "ternyata, di luar dugaan"),
            MatchPairItem("u140_s4_p2_m3_3", "偶然", "ǒurán", "kebetulan")
        )
    ),

    Exercise(
        id = "u140_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ternyata, di luar dugaan",
        sentenceWithBlank = "居然 (________)",
        targetHanzi = "居然",
        targetPinyin = "jūrán",
        correctAnswer = "juran",
        keyboardKeys = listOf("j", "u", "r", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "居然"
    ),

    Exercise(
        id = "u140_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebetulan",
        sentenceWithBlank = "偶然 (________)",
        targetHanzi = "偶然",
        targetPinyin = "ǒurán",
        correctAnswer = "ouran",
        keyboardKeys = listOf("o", "u", "r", "a", "n", "e", "i", "g", "h", "s", "t", "l"),
        audioToSpeak = "偶然"
    ),

    Exercise(
        id = "u140_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 居然 忘记 了 我的 名字。",
        targetPinyin = "Tā jūrán wàngjì le wǒde míngzi.",
        targetTranslation = "Dia ternyata melupakan nama saya.",
        correctAnswer = "Dia ternyata melupakan nama saya.",
        audioToSpeak = "他居然忘记了我的名字。",
        options = listOf(
            "Dia ternyata melupakan nama saya.",
            "Kami menunggu kereta di atas peron.",
            "Ayah memarkir mobil ke dalam garasi.",
            "Hari ini memang turun hujan."
        )
    ),

    Exercise(
        id = "u140_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 路上 偶然 遇见 她。",
        targetPinyin = "Wǒ zài lùshàng ǒurán yùjiàn tā.",
        targetTranslation = "Saya secara kebetulan bertemu dengannya di jalan.",
        correctAnswer = "Saya secara kebetulan bertemu dengannya di jalan.",
        illustrationRes = 0,
        audioToSpeak = "我在路上偶然遇见她。",
        options = listOf(
            "Saya secara kebetulan bertemu dengannya di jalan.",
            "Dia masih tetap bekerja.",
            "Jangan punya pikiran negatif.",
            "Jelas dia sudah mengetahui hal ini."
        )
    ),

    Exercise(
        id = "u140_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia ternyata melupakan nama saya.",
        targetHanzi = "他 居然 忘记 了 我的 名字。",
        targetPinyin = "Tā jūrán wàngjì le wǒde míngzi.",
        wordChips = listOf("他:Tā", "了:le", "我的:wǒde", "居然:jūrán", "忘记:wàngjì", "名字。:míngzi."),
        correctAnswer = "他,居然,忘记,了,我的,名字。",
        illustrationRes = 0,
        audioToSpeak = "他居然忘记了我的名字。"
    ),

    Exercise(
        id = "u140_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya secara kebetulan bertemu dengannya di jalan.",
        targetHanzi = "我 在 路上 偶然 遇见 她。",
        targetPinyin = "Wǒ zài lùshàng ǒurán yùjiàn tā.",
        wordChips = listOf("在:zài", "遇见:yùjiàn", "偶然:ǒurán", "我:Wǒ", "路上:lùshàng", "她。:tā."),
        correctAnswer = "我,在,路上,偶然,遇见,她。",
        audioToSpeak = "我在路上偶然遇见她。"
    )
)
