package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 267 - Stage 3: Daripada, Entah...Atau & Agar Tidak
 * Kosakata: 与其 (yǔqí), 要么 (yàome), 以免 (yǐmiǎn)
 */

val bab267Stage3Part1Exercises = listOf(
    Exercise(
        id = "u267_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "与其在家焦虑不如立刻行动起来",
        targetPinyin = "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái",
        targetTranslation = "Daripada cemas di rumah, lebih baik segera mulai bertindak.",
        dialogueSpeakerText = "周末要么去爬山要么去图书馆看书",
        dialogueSpeakerPinyin = "Zhōumò yàome qù páshān yàome qù túshūguǎn kànshū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在家:zàijiā", "行动:xíngdòng", "立刻:lìkè", "起来:qǐlái", "与其:Yǔqí", "不如:bùrú", "焦虑:jiāolǜ"),
        correctAnswer = "与其,在家,焦虑,不如,立刻,行动,起来",
        audioToSpeak = "与其在家焦虑不如立刻行动起来。"
    ),
    Exercise(
        id = "u267_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末要么去爬山要么去图书馆看书",
        targetPinyin = "Zhōumò yàome qù páshān yàome qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan entah mendaki gunung atau membaca buku di perpustakaan.",
        dialogueSpeakerText = "与其在家焦虑不如立刻行动起来",
        dialogueSpeakerPinyin = "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要么:yàome", "周末:Zhōumò", "爬山:páshān", "看书:kànshū", "图书馆:túshūguǎn", "去:qù", "要么:yàome", "去:qù"),
        correctAnswer = "周末,要么,去,爬山,要么,去,图书馆,看书",
        audioToSpeak = "周末要么去爬山要么去图书馆看书。"
    ),
    Exercise(
        id = "u267_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "与其在家焦虑不如立刻行动起来",
        targetPinyin = "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái",
        targetTranslation = "Daripada cemas di rumah, lebih baik segera mulai bertindak.",
        sentenceWithBlank = "____ 在家 焦虑 不如 立刻 行动 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("与其:Yǔqí", "起来:qǐlái", "在家:zàijiā", "行动:xíngdòng"),
        correctAnswer = "与其,起来",
        audioToSpeak = "与其在家焦虑不如立刻行动起来。"
    ),
    Exercise(
        id = "u267_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末要么去爬山要么去图书馆看书",
        targetPinyin = "Zhōumò yàome qù páshān yàome qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan entah mendaki gunung atau membaca buku di perpustakaan.",
        sentenceWithBlank = "____ 要么 去 爬山 要么 去 图书馆 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "看书:kànshū", "要么:yàome", "爬山:páshān"),
        correctAnswer = "周末,看书",
        audioToSpeak = "周末要么去爬山要么去图书馆看书。"
    ),
    Exercise(
        id = "u267_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "与其",
        targetPinyin = "yǔqí",
        targetTranslation = "daripada",
        correctAnswer = "daripada",
        audioToSpeak = "与其",
        pictureOptions = listOf(
            PictureOption("u267_s3_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u267_s3_p1_p1_1", "daripada", "", R.drawable.art_two_friends, true),
            PictureOption("u267_s3_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u267_s3_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u267_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要么",
        targetPinyin = "yàome",
        targetTranslation = "entah... atau...",
        correctAnswer = "entah... atau...",
        audioToSpeak = "要么",
        pictureOptions = listOf(
            PictureOption("u267_s3_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u267_s3_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u267_s3_p1_p2_1", "entah... atau...", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s3_p1_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u267_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s3_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u267_s3_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u267_s3_p1_q3_pc1_opt3", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u267_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s3_p1_q3_pc2_opt2", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s3_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u267_s3_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u267_s3_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u267_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s3_p1_q3_1", "与其", "yǔqí", "daripada"),
            MatchPairItem("u267_s3_p1_q3_2", "要么", "yàome", "entah... atau..."),
            MatchPairItem("u267_s3_p1_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s3_p1_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daripada",
        sentenceWithBlank = "与其 (________)",
        targetHanzi = "与其",
        targetPinyin = "yǔqí",
        correctAnswer = "yuqi",
        keyboardKeys = listOf("y", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "与其"
    ),
    Exercise(
        id = "u267_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "entah... atau...",
        sentenceWithBlank = "要么 (________)",
        targetHanzi = "要么",
        targetPinyin = "yàome",
        correctAnswer = "yaome",
        keyboardKeys = listOf("y", "a", "o", "m", "e", "i", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "要么"
    ),
    Exercise(
        id = "u267_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "与其 在家 焦虑 不如 立刻 行动 起来",
        targetPinyin = "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái",
        targetTranslation = "Daripada cemas di rumah, lebih baik segera mulai bertindak.",
        options = listOf(
            "Daripada cemas di rumah, lebih baik segera mulai bertindak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Daripada cemas di rumah, lebih baik segera mulai bertindak.",
        audioToSpeak = "与其在家焦虑不如立刻行动起来。"
    ),
    Exercise(
        id = "u267_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 要么 去 爬山 要么 去 图书馆 看书",
        targetPinyin = "Zhōumò yàome qù páshān yàome qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan entah mendaki gunung atau membaca buku di perpustakaan.",
        options = listOf(
            "Akhir pekan entah mendaki gunung atau membaca buku di perpustakaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan entah mendaki gunung atau membaca buku di perpustakaan.",
        audioToSpeak = "周末要么去爬山要么去图书馆看书。"
    ),
    Exercise(
        id = "u267_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "与其 在家 焦虑 不如 立刻 行动 起来",
        targetPinyin = "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái",
        targetTranslation = "Daripada cemas di rumah, lebih baik segera mulai bertindak.",
        sentenceWithBlank = "________ cemas di rumah, lebih baik segera mulai bertindak.",
        options = listOf("meskipun", "kalaupun", "walaupun", "daripada"),
        correctAnswer = "daripada",
        audioToSpeak = "与其在家焦虑不如立刻行动起来。"
    ),
    Exercise(
        id = "u267_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daripada cemas di rumah, lebih baik segera mulai bertindak.",
        targetHanzi = "与其 在家 焦虑 不如 立刻 行动 起来",
        targetPinyin = "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái",
        wordChips = listOf("在家:zàijiā", "行动:xíngdòng", "立刻:lìkè", "起来:qǐlái", "与其:Yǔqí", "不如:bùrú", "焦虑:jiāolǜ"),
        correctAnswer = "与其,在家,焦虑,不如,立刻,行动,起来",
        illustrationRes = 0,
        audioToSpeak = "与其在家焦虑不如立刻行动起来。"
    ),
    Exercise(
        id = "u267_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan entah mendaki gunung atau membaca buku di perpustakaan.",
        targetHanzi = "周末 要么 去 爬山 要么 去 图书馆 看书",
        targetPinyin = "Zhōumò yàome qù páshān yàome qù túshūguǎn kànshū",
        wordChips = listOf("要么:yàome", "周末:Zhōumò", "爬山:páshān", "看书:kànshū", "图书馆:túshūguǎn", "去:qù", "要么:yàome", "去:qù"),
        correctAnswer = "周末,要么,去,爬山,要么,去,图书馆,看书",
        audioToSpeak = "周末要么去爬山要么去图书馆看书。"
    )
)

val bab267Stage3Part2Exercises = listOf(
    Exercise(
        id = "u267_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要么",
        targetPinyin = "yàome",
        targetTranslation = "entah... atau...",
        correctAnswer = "entah... atau...",
        audioToSpeak = "要么",
        pictureOptions = listOf(
            PictureOption("u267_s3_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u267_s3_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u267_s3_p2_p1_1", "entah... atau...", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s3_p2_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u267_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以免",
        targetPinyin = "yǐmiǎn",
        targetTranslation = "agar tidak / supaya jangan",
        correctAnswer = "agar tidak / supaya jangan",
        audioToSpeak = "以免",
        pictureOptions = listOf(
            PictureOption("u267_s3_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u267_s3_p2_p2_1", "agar tidak / supaya jangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u267_s3_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u267_s3_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u267_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s3_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u267_s3_p2_q3_pc1_opt2", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s3_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u267_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u267_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s3_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u267_s3_p2_q3_pc2_opt2", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s3_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u267_s3_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u267_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s3_p2_q3_1", "要么", "yàome", "entah... atau..."),
            MatchPairItem("u267_s3_p2_q3_2", "以免", "yǐmiǎn", "agar tidak / supaya jangan"),
            MatchPairItem("u267_s3_p2_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s3_p2_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "entah... atau...",
        sentenceWithBlank = "要么 (________)",
        targetHanzi = "要么",
        targetPinyin = "yàome",
        correctAnswer = "yaome",
        keyboardKeys = listOf("y", "a", "o", "m", "e", "i", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "要么"
    ),
    Exercise(
        id = "u267_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agar tidak / supaya jangan",
        sentenceWithBlank = "以免 (________)",
        targetHanzi = "以免",
        targetPinyin = "yǐmiǎn",
        correctAnswer = "yimian",
        keyboardKeys = listOf("y", "i", "m", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "以免"
    ),
    Exercise(
        id = "u267_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 带把 雨伞 以免 下午 突然 下雨 淋湿",
        targetPinyin = "Chūmén dàibǎ yǔsǎn yǐmiǎn xiàwǔ tūrán xiàyǔ línshī",
        targetTranslation = "Bawa payung saat keluar agar tidak kehujanan jika sore tiba-tiba hujan.",
        options = listOf(
            "Bawa payung saat keluar agar tidak kehujanan jika sore tiba-tiba hujan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bawa payung saat keluar agar tidak kehujanan jika sore tiba-tiba hujan.",
        audioToSpeak = "出门带把雨伞以免下午突然下雨淋湿。"
    ),
    Exercise(
        id = "u267_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 提前 备份 文件 以免 电脑 故障 丢失",
        targetPinyin = "Qǐng tíqián bèifèn wénjiàn yǐmiǎn diànnǎo gùzhàng diūshī",
        targetTranslation = "Mohon cadangkan berkas lebih awal agar tidak hilang bila komputer rusak.",
        options = listOf(
            "Mohon cadangkan berkas lebih awal agar tidak hilang bila komputer rusak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon cadangkan berkas lebih awal agar tidak hilang bila komputer rusak.",
        audioToSpeak = "请提前备份文件以免电脑故障丢失。"
    ),
    Exercise(
        id = "u267_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 带把 雨伞 以免 下午 突然 下雨 淋湿",
        targetPinyin = "Chūmén dàibǎ yǔsǎn yǐmiǎn xiàwǔ tūrán xiàyǔ línshī",
        targetTranslation = "Bawa payung saat keluar agar tidak kehujanan jika sore tiba-tiba hujan.",
        sentenceWithBlank = "Arti dari 「要么」 adalah ________.",
        options = listOf("meskipun", "kalaupun", "entah... atau...", "walaupun"),
        correctAnswer = "entah... atau...",
        audioToSpeak = "出门带把雨伞以免下午突然下雨淋湿。"
    ),
    Exercise(
        id = "u267_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bawa payung saat keluar agar tidak kehujanan jika sore tiba-tiba hujan.",
        targetHanzi = "出门 带把 雨伞 以免 下午 突然 下雨 淋湿",
        targetPinyin = "Chūmén dàibǎ yǔsǎn yǐmiǎn xiàwǔ tūrán xiàyǔ línshī",
        wordChips = listOf("下午:xiàwǔ", "淋湿:línshī", "带把:dàibǎ", "雨伞:yǔsǎn", "下雨:xiàyǔ", "以免:yǐmiǎn", "出门:Chūmén", "突然:tūrán"),
        correctAnswer = "出门,带把,雨伞,以免,下午,突然,下雨,淋湿",
        illustrationRes = 0,
        audioToSpeak = "出门带把雨伞以免下午突然下雨淋湿。"
    ),
    Exercise(
        id = "u267_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mohon cadangkan berkas lebih awal agar tidak hilang bila komputer rusak.",
        targetHanzi = "请 提前 备份 文件 以免 电脑 故障 丢失",
        targetPinyin = "Qǐng tíqián bèifèn wénjiàn yǐmiǎn diànnǎo gùzhàng diūshī",
        wordChips = listOf("以免:yǐmiǎn", "丢失:diūshī", "提前:tíqián", "备份:bèifèn", "请:Qǐng", "文件:wénjiàn", "故障:gùzhàng", "电脑:diànnǎo"),
        correctAnswer = "请,提前,备份,文件,以免,电脑,故障,丢失",
        audioToSpeak = "请提前备份文件以免电脑故障丢失。"
    )
)
