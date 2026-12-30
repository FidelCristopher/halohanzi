package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 267 - Stage 5: Tak Disangka, Nanti & Sepenuh Hati
 * Kosakata: 不料 (búliào), 回头 (huítóu), 尽 (jìn)
 */

val bab267Stage5Part1Exercises = listOf(
    Exercise(
        id = "u267_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上还是大晴天不料下午突然下雨了",
        targetPinyin = "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le",
        targetTranslation = "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.",
        dialogueSpeakerText = "我现在有点忙回头再给你回电话",
        dialogueSpeakerPinyin = "Wǒ xiànzài yǒudiǎn máng huítóu zàigěi nǐ huídiànhuà",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大晴天:dàqíngtiān", "早上:Zǎoshang", "突然:tūrán", "下午:xiàwǔ", "了:le", "不料:búliào", "下雨:xiàyǔ", "还是:háishì"),
        correctAnswer = "早上,还是,大晴天,不料,下午,突然,下雨,了",
        audioToSpeak = "早上还是大晴天不料下午突然下雨了。"
    ),
    Exercise(
        id = "u267_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我现在有点忙回头再给你回电话",
        targetPinyin = "Wǒ xiànzài yǒudiǎn máng huítóu zàigěi nǐ huídiànhuà",
        targetTranslation = "Saya sekarang agak sibuk, nanti saya telepon balik ya.",
        dialogueSpeakerText = "早上还是大晴天不料下午突然下雨了",
        dialogueSpeakerPinyin = "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:nǐ", "有点:yǒudiǎn", "现在:xiànzài", "回头:huítóu", "再给:zàigěi", "回电话:huídiànhuà", "忙:máng", "我:Wǒ"),
        correctAnswer = "我,现在,有点,忙,回头,再给,你,回电话",
        audioToSpeak = "我现在有点忙回头再给你回电话。"
    ),
    Exercise(
        id = "u267_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上还是大晴天不料下午突然下雨了",
        targetPinyin = "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le",
        targetTranslation = "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.",
        sentenceWithBlank = "____ 还是 大晴天 不料 下午 突然 下雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "了:le", "大晴天:dàqíngtiān", "突然:tūrán"),
        correctAnswer = "早上,了",
        audioToSpeak = "早上还是大晴天不料下午突然下雨了。"
    ),
    Exercise(
        id = "u267_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我现在有点忙回头再给你回电话",
        targetPinyin = "Wǒ xiànzài yǒudiǎn máng huítóu zàigěi nǐ huídiànhuà",
        targetTranslation = "Saya sekarang agak sibuk, nanti saya telepon balik ya.",
        sentenceWithBlank = "____ 现在 有点 忙 回头 再给 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "回电话:huídiànhuà", "你:nǐ", "有点:yǒudiǎn"),
        correctAnswer = "我,回电话",
        audioToSpeak = "我现在有点忙回头再给你回电话。"
    ),
    Exercise(
        id = "u267_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不料",
        targetPinyin = "búliào",
        targetTranslation = "tak disangka",
        correctAnswer = "tak disangka",
        audioToSpeak = "不料",
        pictureOptions = listOf(
            PictureOption("u267_s5_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u267_s5_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u267_s5_p1_p1_1", "tak disangka", "", R.drawable.art_mod_wrong, true),
            PictureOption("u267_s5_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u267_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回头",
        targetPinyin = "huítóu",
        targetTranslation = "nanti / menoleh",
        correctAnswer = "nanti / menoleh",
        audioToSpeak = "回头",
        pictureOptions = listOf(
            PictureOption("u267_s5_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u267_s5_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u267_s5_p1_p2_1", "nanti / menoleh", "", R.drawable.art_pos_back, true),
            PictureOption("u267_s5_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u267_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s5_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u267_s5_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u267_s5_p1_q3_pc1_opt2", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s5_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u267_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s5_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u267_s5_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u267_s5_p1_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u267_s5_p1_q3_pc2_opt1", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u267_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s5_p1_q3_1", "不料", "búliào", "tak disangka"),
            MatchPairItem("u267_s5_p1_q3_2", "回头", "huítóu", "nanti / menoleh"),
            MatchPairItem("u267_s5_p1_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s5_p1_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak disangka",
        sentenceWithBlank = "不料 (________)",
        targetHanzi = "不料",
        targetPinyin = "búliào",
        correctAnswer = "buliao",
        keyboardKeys = listOf("b", "u", "l", "i", "a", "o", "e", "d", "g", "h", "j", "m"),
        audioToSpeak = "不料"
    ),
    Exercise(
        id = "u267_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nanti / menoleh",
        sentenceWithBlank = "回头 (________)",
        targetHanzi = "回头",
        targetPinyin = "huítóu",
        correctAnswer = "huitou",
        keyboardKeys = listOf("h", "u", "i", "t", "o", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "回头"
    ),
    Exercise(
        id = "u267_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 还是 大晴天 不料 下午 突然 下雨 了",
        targetPinyin = "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le",
        targetTranslation = "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.",
        options = listOf(
            "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.",
        audioToSpeak = "早上还是大晴天不料下午突然下雨了。"
    ),
    Exercise(
        id = "u267_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 现在 有点 忙 回头 再给 你 回电话",
        targetPinyin = "Wǒ xiànzài yǒudiǎn máng huítóu zàigěi nǐ huídiànhuà",
        targetTranslation = "Saya sekarang agak sibuk, nanti saya telepon balik ya.",
        options = listOf(
            "Saya sekarang agak sibuk, nanti saya telepon balik ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sekarang agak sibuk, nanti saya telepon balik ya.",
        audioToSpeak = "我现在有点忙回头再给你回电话。"
    ),
    Exercise(
        id = "u267_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早上 还是 大晴天 不料 下午 突然 下雨 了",
        targetPinyin = "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le",
        targetTranslation = "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.",
        sentenceWithBlank = "Pagi masih cerah, ________ sore tiba-tiba turun hujan.",
        options = listOf("tak disangka", "kalaupun", "meskipun", "walaupun"),
        correctAnswer = "tak disangka",
        audioToSpeak = "早上还是大晴天不料下午突然下雨了。"
    ),
    Exercise(
        id = "u267_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.",
        targetHanzi = "早上 还是 大晴天 不料 下午 突然 下雨 了",
        targetPinyin = "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le",
        wordChips = listOf("大晴天:dàqíngtiān", "早上:Zǎoshang", "突然:tūrán", "下午:xiàwǔ", "了:le", "不料:búliào", "下雨:xiàyǔ", "还是:háishì"),
        correctAnswer = "早上,还是,大晴天,不料,下午,突然,下雨,了",
        illustrationRes = 0,
        audioToSpeak = "早上还是大晴天不料下午突然下雨了。"
    ),
    Exercise(
        id = "u267_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sekarang agak sibuk, nanti saya telepon balik ya.",
        targetHanzi = "我 现在 有点 忙 回头 再给 你 回电话",
        targetPinyin = "Wǒ xiànzài yǒudiǎn máng huítóu zàigěi nǐ huídiànhuà",
        wordChips = listOf("你:nǐ", "有点:yǒudiǎn", "现在:xiànzài", "回头:huítóu", "再给:zàigěi", "回电话:huídiànhuà", "忙:máng", "我:Wǒ"),
        correctAnswer = "我,现在,有点,忙,回头,再给,你,回电话",
        audioToSpeak = "我现在有点忙回头再给你回电话。"
    )
)

val bab267Stage5Part2Exercises = listOf(
    Exercise(
        id = "u267_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回头",
        targetPinyin = "huítóu",
        targetTranslation = "nanti / menoleh",
        correctAnswer = "nanti / menoleh",
        audioToSpeak = "回头",
        pictureOptions = listOf(
            PictureOption("u267_s5_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u267_s5_p2_p1_1", "nanti / menoleh", "", R.drawable.art_pos_back, true),
            PictureOption("u267_s5_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u267_s5_p2_p1_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u267_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽",
        targetPinyin = "jìn",
        targetTranslation = "sepenuhnya / berusaha maksimal",
        correctAnswer = "sepenuhnya / berusaha maksimal",
        audioToSpeak = "尽",
        pictureOptions = listOf(
            PictureOption("u267_s5_p2_p2_1", "sepenuhnya / berusaha maksimal", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s5_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u267_s5_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u267_s5_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u267_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s5_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u267_s5_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u267_s5_p2_q3_pc1_opt4", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s5_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u267_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s5_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u267_s5_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u267_s5_p2_q3_pc2_opt1", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u267_s5_p2_q3_pc2_opt3", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u267_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s5_p2_q3_1", "回头", "huítóu", "nanti / menoleh"),
            MatchPairItem("u267_s5_p2_q3_2", "尽", "jìn", "sepenuhnya / berusaha maksimal"),
            MatchPairItem("u267_s5_p2_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s5_p2_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nanti / menoleh",
        sentenceWithBlank = "回头 (________)",
        targetHanzi = "回头",
        targetPinyin = "huítóu",
        correctAnswer = "huitou",
        keyboardKeys = listOf("h", "u", "i", "t", "o", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "回头"
    ),
    Exercise(
        id = "u267_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepenuhnya / berusaha maksimal",
        sentenceWithBlank = "尽 (________)",
        targetHanzi = "尽",
        targetPinyin = "jìn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "尽"
    ),
    Exercise(
        id = "u267_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 尽了 最大 努力 就 不会 留下 遗憾",
        targetPinyin = "Zhǐyào jìnle zuìdà nǔlì jiù búhuì liúxià yíhàn",
        targetTranslation = "Asal sudah berusaha semaksimal mungkin, tidak akan ada penyesalan.",
        options = listOf(
            "Asal sudah berusaha semaksimal mungkin, tidak akan ada penyesalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asal sudah berusaha semaksimal mungkin, tidak akan ada penyesalan.",
        audioToSpeak = "只要尽了最大努力就不会留下遗憾。"
    ),
    Exercise(
        id = "u267_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 资料 你先 看看 回头 我们 再 讨论",
        targetPinyin = "Zhèfèn zīliào nǐxiān kànkan huítóu wǒmen zài tǎolùn",
        targetTranslation = "Materi ini kamu lihat dulu, nanti kita diskusikan lagi.",
        options = listOf(
            "Materi ini kamu lihat dulu, nanti kita diskusikan lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Materi ini kamu lihat dulu, nanti kita diskusikan lagi.",
        audioToSpeak = "这份资料你先看看回头我们再讨论。"
    ),
    Exercise(
        id = "u267_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只要 尽了 最大 努力 就 不会 留下 遗憾",
        targetPinyin = "Zhǐyào jìnle zuìdà nǔlì jiù búhuì liúxià yíhàn",
        targetTranslation = "Asal sudah berusaha semaksimal mungkin, tidak akan ada penyesalan.",
        sentenceWithBlank = "Arti dari 「回头」 adalah ________.",
        options = listOf("walaupun", "meskipun", "nanti", "kalaupun"),
        correctAnswer = "nanti",
        audioToSpeak = "只要尽了最大努力就不会留下遗憾。"
    ),
    Exercise(
        id = "u267_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asal sudah berusaha semaksimal mungkin, tidak akan ada penyesalan.",
        targetHanzi = "只要 尽了 最大 努力 就 不会 留下 遗憾",
        targetPinyin = "Zhǐyào jìnle zuìdà nǔlì jiù búhuì liúxià yíhàn",
        wordChips = listOf("遗憾:yíhàn", "不会:búhuì", "尽了:jìnle", "就:jiù", "最大:zuìdà", "留下:liúxià", "只要:Zhǐyào", "努力:nǔlì"),
        correctAnswer = "只要,尽了,最大,努力,就,不会,留下,遗憾",
        illustrationRes = 0,
        audioToSpeak = "只要尽了最大努力就不会留下遗憾。"
    ),
    Exercise(
        id = "u267_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Materi ini kamu lihat dulu, nanti kita diskusikan lagi.",
        targetHanzi = "这份 资料 你先 看看 回头 我们 再 讨论",
        targetPinyin = "Zhèfèn zīliào nǐxiān kànkan huítóu wǒmen zài tǎolùn",
        wordChips = listOf("讨论:tǎolùn", "回头:huítóu", "我们:wǒmen", "这份:Zhèfèn", "你先:nǐxiān", "看看:kànkan", "再:zài", "资料:zīliào"),
        correctAnswer = "这份,资料,你先,看看,回头,我们,再,讨论",
        audioToSpeak = "这份资料你先看看回头我们再讨论。"
    )
)
