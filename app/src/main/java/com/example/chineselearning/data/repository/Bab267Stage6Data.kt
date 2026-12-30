package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 267 - Stage 6: Umpan Balik, Memperkokoh & Menerapkan
 * Kosakata: 反馈 (fǎnkuì), 巩固 (gǒnggù), 加以 (jiāyǐ)
 */

val bab267Stage6Part1Exercises = listOf(
    Exercise(
        id = "u267_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "欢迎大家积极提出使用体验和反馈",
        targetPinyin = "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì",
        targetTranslation = "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.",
        dialogueSpeakerText = "学完新单词及时复习能巩固记忆",
        dialogueSpeakerPinyin = "Xuéwán xīn dāncí jíshí fùxí néng gǒnggù jìyì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("和:hé", "使用:shǐyòng", "体验:tǐyàn", "欢迎:Huānyíng", "提出:tíchū", "反馈:fǎnkuì", "积极:jījí", "大家:dàjiā"),
        correctAnswer = "欢迎,大家,积极,提出,使用,体验,和,反馈",
        audioToSpeak = "欢迎大家积极提出使用体验和反馈。"
    ),
    Exercise(
        id = "u267_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学完新单词及时复习能巩固记忆",
        targetPinyin = "Xuéwán xīn dāncí jíshí fùxí néng gǒnggù jìyì",
        targetTranslation = "Segera mengulang setelah belajar kosakata baru dapat memantapkan ingatan.",
        dialogueSpeakerText = "欢迎大家积极提出使用体验和反馈",
        dialogueSpeakerPinyin = "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("单词:dāncí", "记忆:jìyì", "巩固:gǒnggù", "及时:jíshí", "学完:Xuéwán", "新:xīn", "复习:fùxí", "能:néng"),
        correctAnswer = "学完,新,单词,及时,复习,能,巩固,记忆",
        audioToSpeak = "学完新单词及时复习能巩固记忆。"
    ),
    Exercise(
        id = "u267_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "欢迎大家积极提出使用体验和反馈",
        targetPinyin = "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì",
        targetTranslation = "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.",
        sentenceWithBlank = "____ 大家 积极 提出 使用 体验 和 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("欢迎:Huānyíng", "反馈:fǎnkuì", "和:hé", "使用:shǐyòng"),
        correctAnswer = "欢迎,反馈",
        audioToSpeak = "欢迎大家积极提出使用体验和反馈。"
    ),
    Exercise(
        id = "u267_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学完新单词及时复习能巩固记忆",
        targetPinyin = "Xuéwán xīn dāncí jíshí fùxí néng gǒnggù jìyì",
        targetTranslation = "Segera mengulang setelah belajar kosakata baru dapat memantapkan ingatan.",
        sentenceWithBlank = "____ 新 单词 及时 复习 能 巩固 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学完:Xuéwán", "记忆:jìyì", "单词:dāncí", "巩固:gǒnggù"),
        correctAnswer = "学完,记忆",
        audioToSpeak = "学完新单词及时复习能巩固记忆。"
    ),
    Exercise(
        id = "u267_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反馈",
        targetPinyin = "fǎnkuì",
        targetTranslation = "umpan balik / masukan",
        correctAnswer = "umpan balik / masukan",
        audioToSpeak = "反馈",
        pictureOptions = listOf(
            PictureOption("u267_s6_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u267_s6_p1_p1_1", "umpan balik / masukan", "", R.drawable.art_pos_in, true),
            PictureOption("u267_s6_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u267_s6_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u267_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巩固",
        targetPinyin = "gǒnggù",
        targetTranslation = "memperkuat / memantapkan",
        correctAnswer = "memperkuat / memantapkan",
        audioToSpeak = "巩固",
        pictureOptions = listOf(
            PictureOption("u267_s6_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u267_s6_p1_p2_1", "memperkuat / memantapkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s6_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u267_s6_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u267_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s6_p1_q3_pc1_opt1", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s6_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u267_s6_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u267_s6_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u267_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s6_p1_q3_pc2_opt4", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s6_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u267_s6_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u267_s6_p1_q3_pc2_opt2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u267_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s6_p1_q3_1", "反馈", "fǎnkuì", "umpan balik / masukan"),
            MatchPairItem("u267_s6_p1_q3_2", "巩固", "gǒnggù", "memperkuat / memantapkan"),
            MatchPairItem("u267_s6_p1_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s6_p1_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "umpan balik / masukan",
        sentenceWithBlank = "反馈 (________)",
        targetHanzi = "反馈",
        targetPinyin = "fǎnkuì",
        correctAnswer = "fankui",
        keyboardKeys = listOf("f", "a", "n", "k", "u", "i", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "反馈"
    ),
    Exercise(
        id = "u267_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkuat / memantapkan",
        sentenceWithBlank = "巩固 (________)",
        targetHanzi = "巩固",
        targetPinyin = "gǒnggù",
        correctAnswer = "gonggu",
        keyboardKeys = listOf("g", "o", "n", "u", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "巩固"
    ),
    Exercise(
        id = "u267_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 大家 积极 提出 使用 体验 和 反馈",
        targetPinyin = "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì",
        targetTranslation = "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.",
        options = listOf(
            "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.",
        audioToSpeak = "欢迎大家积极提出使用体验和反馈。"
    ),
    Exercise(
        id = "u267_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学完 新 单词 及时 复习 能 巩固 记忆",
        targetPinyin = "Xuéwán xīn dāncí jíshí fùxí néng gǒnggù jìyì",
        targetTranslation = "Segera mengulang setelah belajar kosakata baru dapat memantapkan ingatan.",
        options = listOf(
            "Segera mengulang setelah belajar kosakata baru dapat memantapkan ingatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Segera mengulang setelah belajar kosakata baru dapat memantapkan ingatan.",
        audioToSpeak = "学完新单词及时复习能巩固记忆。"
    ),
    Exercise(
        id = "u267_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "欢迎 大家 积极 提出 使用 体验 和 反馈",
        targetPinyin = "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì",
        targetTranslation = "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.",
        sentenceWithBlank = "Kami menyambut masukan dan ________ pengalaman penggunaan dari semua.",
        options = listOf("umpan balik", "walaupun", "meskipun", "kalaupun"),
        correctAnswer = "umpan balik",
        audioToSpeak = "欢迎大家积极提出使用体验和反馈。"
    ),
    Exercise(
        id = "u267_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.",
        targetHanzi = "欢迎 大家 积极 提出 使用 体验 和 反馈",
        targetPinyin = "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì",
        wordChips = listOf("和:hé", "使用:shǐyòng", "体验:tǐyàn", "欢迎:Huānyíng", "提出:tíchū", "反馈:fǎnkuì", "积极:jījí", "大家:dàjiā"),
        correctAnswer = "欢迎,大家,积极,提出,使用,体验,和,反馈",
        illustrationRes = 0,
        audioToSpeak = "欢迎大家积极提出使用体验和反馈。"
    ),
    Exercise(
        id = "u267_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Segera mengulang setelah belajar kosakata baru dapat memantapkan ingatan.",
        targetHanzi = "学完 新 单词 及时 复习 能 巩固 记忆",
        targetPinyin = "Xuéwán xīn dāncí jíshí fùxí néng gǒnggù jìyì",
        wordChips = listOf("单词:dāncí", "记忆:jìyì", "巩固:gǒnggù", "及时:jíshí", "学完:Xuéwán", "新:xīn", "复习:fùxí", "能:néng"),
        correctAnswer = "学完,新,单词,及时,复习,能,巩固,记忆",
        audioToSpeak = "学完新单词及时复习能巩固记忆。"
    )
)

val bab267Stage6Part2Exercises = listOf(
    Exercise(
        id = "u267_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巩固",
        targetPinyin = "gǒnggù",
        targetTranslation = "memperkuat / memantapkan",
        correctAnswer = "memperkuat / memantapkan",
        audioToSpeak = "巩固",
        pictureOptions = listOf(
            PictureOption("u267_s6_p2_p1_1", "memperkuat / memantapkan", "", R.drawable.art_edu_study, true),
            PictureOption("u267_s6_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u267_s6_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u267_s6_p2_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u267_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加以",
        targetPinyin = "jiāyǐ",
        targetTranslation = "melakukan / menerapkan",
        correctAnswer = "melakukan / menerapkan",
        audioToSpeak = "加以",
        pictureOptions = listOf(
            PictureOption("u267_s6_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u267_s6_p2_p2_1", "melakukan / menerapkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s6_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u267_s6_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u267_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s6_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u267_s6_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u267_s6_p2_q3_pc1_opt2", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s6_p2_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u267_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s6_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u267_s6_p2_q3_pc2_opt1", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s6_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u267_s6_p2_q3_pc2_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u267_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s6_p2_q3_1", "巩固", "gǒnggù", "memperkuat / memantapkan"),
            MatchPairItem("u267_s6_p2_q3_2", "加以", "jiāyǐ", "melakukan / menerapkan"),
            MatchPairItem("u267_s6_p2_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s6_p2_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkuat / memantapkan",
        sentenceWithBlank = "巩固 (________)",
        targetHanzi = "巩固",
        targetPinyin = "gǒnggù",
        correctAnswer = "gonggu",
        keyboardKeys = listOf("g", "o", "n", "u", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "巩固"
    ),
    Exercise(
        id = "u267_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melakukan / menerapkan",
        sentenceWithBlank = "加以 (________)",
        targetHanzi = "加以",
        targetPinyin = "jiāyǐ",
        correctAnswer = "jiayi",
        keyboardKeys = listOf("j", "i", "a", "y", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "加以"
    ),
    Exercise(
        id = "u267_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对于 发现的 问题 我们 会 及时 加以 改进",
        targetPinyin = "Duìyú fāxiànde wèntí wǒmen huì jíshí jiāyǐ gǎijìn",
        targetTranslation = "Terhadap masalah yang ditemukan, kami akan segera melakukan perbaikan.",
        options = listOf(
            "Terhadap masalah yang ditemukan, kami akan segera melakukan perbaikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terhadap masalah yang ditemukan, kami akan segera melakukan perbaikan.",
        audioToSpeak = "对于发现的问题我们会及时加以改进。"
    ),
    Exercise(
        id = "u267_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客户对 这款 新 服务 的 反馈 非常 正面",
        targetPinyin = "Kèhùduì zhèkuǎn xīn fúwù de fǎnkuì fēicháng zhèngmiàn",
        targetTranslation = "Umpan balik pelanggan terhadap layanan baru ini sangat positif.",
        options = listOf(
            "Umpan balik pelanggan terhadap layanan baru ini sangat positif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Umpan balik pelanggan terhadap layanan baru ini sangat positif.",
        audioToSpeak = "客户对这款新服务的反馈非常正面。"
    ),
    Exercise(
        id = "u267_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "对于 发现的 问题 我们 会 及时 加以 改进",
        targetPinyin = "Duìyú fāxiànde wèntí wǒmen huì jíshí jiāyǐ gǎijìn",
        targetTranslation = "Terhadap masalah yang ditemukan, kami akan segera melakukan perbaikan.",
        sentenceWithBlank = "Arti dari 「巩固」 adalah ________.",
        options = listOf("walaupun", "memperkuat", "meskipun", "kalaupun"),
        correctAnswer = "memperkuat",
        audioToSpeak = "对于发现的问题我们会及时加以改进。"
    ),
    Exercise(
        id = "u267_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terhadap masalah yang ditemukan, kami akan segera melakukan perbaikan.",
        targetHanzi = "对于 发现的 问题 我们 会 及时 加以 改进",
        targetPinyin = "Duìyú fāxiànde wèntí wǒmen huì jíshí jiāyǐ gǎijìn",
        wordChips = listOf("发现的:fāxiànde", "对于:Duìyú", "会:huì", "及时:jíshí", "问题:wèntí", "我们:wǒmen", "加以:jiāyǐ", "改进:gǎijìn"),
        correctAnswer = "对于,发现的,问题,我们,会,及时,加以,改进",
        illustrationRes = 0,
        audioToSpeak = "对于发现的问题我们会及时加以改进。"
    ),
    Exercise(
        id = "u267_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Umpan balik pelanggan terhadap layanan baru ini sangat positif.",
        targetHanzi = "客户对 这款 新 服务 的 反馈 非常 正面",
        targetPinyin = "Kèhùduì zhèkuǎn xīn fúwù de fǎnkuì fēicháng zhèngmiàn",
        wordChips = listOf("客户对:Kèhùduì", "新:xīn", "反馈:fǎnkuì", "的:de", "正面:zhèngmiàn", "非常:fēicháng", "这款:zhèkuǎn", "服务:fúwù"),
        correctAnswer = "客户对,这款,新,服务,的,反馈,非常,正面",
        audioToSpeak = "客户对这款新服务的反馈非常正面。"
    )
)
