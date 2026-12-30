package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 268 - Stage 4: Keterbatasan, Tenggat Waktu & Lengkap
 * Kosakata: 局限 (júxiàn), 期限 (qīxiàn), 齐全 (qíquán)
 */

val bab268Stage4Part1Exercises = listOf(
    Exercise(
        id = "u268_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要把自己局限在舒适圈里多去尝试",
        targetPinyin = "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì",
        targetTranslation = "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.",
        dialogueSpeakerText = "这笔借款的还款期限是三年",
        dialogueSpeakerPinyin = "Zhèbǐ jièkuǎn de huánkuǎn qīxiàn shì sān nián",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "局限:júxiàn", "多去:duōqù", "不要把:Búyàobǎ", "里:lǐ", "自己:zìjǐ", "舒适圈:shūshìquān", "尝试:chángshì"),
        correctAnswer = "不要把,自己,局限,在,舒适圈,里,多去,尝试",
        audioToSpeak = "不要把自己局限在舒适圈里多去尝试。"
    ),
    Exercise(
        id = "u268_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这笔借款的还款期限是三年",
        targetPinyin = "Zhèbǐ jièkuǎn de huánkuǎn qīxiàn shì sān nián",
        targetTranslation = "Batas waktu pelunasan pinjaman ini adalah tiga tahun.",
        dialogueSpeakerText = "不要把自己局限在舒适圈里多去尝试",
        dialogueSpeakerPinyin = "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("年:nián", "这笔:Zhèbǐ", "期限:qīxiàn", "的:de", "三:sān", "借款:jièkuǎn", "是:shì", "还款:huánkuǎn"),
        correctAnswer = "这笔,借款,的,还款,期限,是,三,年",
        audioToSpeak = "这笔借款的还款期限是三年。"
    ),
    Exercise(
        id = "u268_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要把自己局限在舒适圈里多去尝试",
        targetPinyin = "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì",
        targetTranslation = "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.",
        sentenceWithBlank = "____ 自己 局限 在 舒适圈 里 多去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要把:Búyàobǎ", "尝试:chángshì", "在:zài", "局限:júxiàn"),
        correctAnswer = "不要把,尝试",
        audioToSpeak = "不要把自己局限在舒适圈里多去尝试。"
    ),
    Exercise(
        id = "u268_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这笔借款的还款期限是三年",
        targetPinyin = "Zhèbǐ jièkuǎn de huánkuǎn qīxiàn shì sān nián",
        targetTranslation = "Batas waktu pelunasan pinjaman ini adalah tiga tahun.",
        sentenceWithBlank = "____ 借款 的 还款 期限 是 三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这笔:Zhèbǐ", "年:nián", "期限:qīxiàn", "的:de"),
        correctAnswer = "这笔,年",
        audioToSpeak = "这笔借款的还款期限是三年。"
    ),
    Exercise(
        id = "u268_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "局限",
        targetPinyin = "júxiàn",
        targetTranslation = "keterbatasan / terbatas",
        correctAnswer = "keterbatasan / terbatas",
        audioToSpeak = "局限",
        pictureOptions = listOf(
            PictureOption("u268_s4_p1_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u268_s4_p1_p1_1", "keterbatasan / terbatas", "", R.drawable.art_pos_up, true),
            PictureOption("u268_s4_p1_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u268_s4_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u268_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期限",
        targetPinyin = "qīxiàn",
        targetTranslation = "batas waktu / tenggat",
        correctAnswer = "batas waktu / tenggat",
        audioToSpeak = "期限",
        pictureOptions = listOf(
            PictureOption("u268_s4_p1_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u268_s4_p1_p2_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u268_s4_p1_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u268_s4_p1_p2_1", "batas waktu / tenggat", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u268_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s4_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u268_s4_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u268_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u268_s4_p1_q3_pc1_opt3", "sangat amat", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u268_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s4_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u268_s4_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u268_s4_p1_q3_pc2_opt3", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s4_p1_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u268_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s4_p1_q3_1", "局限", "júxiàn", "keterbatasan / terbatas"),
            MatchPairItem("u268_s4_p1_q3_2", "期限", "qīxiàn", "batas waktu / tenggat"),
            MatchPairItem("u268_s4_p1_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s4_p1_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keterbatasan / terbatas",
        sentenceWithBlank = "局限 (________)",
        targetHanzi = "局限",
        targetPinyin = "júxiàn",
        correctAnswer = "juxian",
        keyboardKeys = listOf("j", "u", "x", "i", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "局限"
    ),
    Exercise(
        id = "u268_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batas waktu / tenggat",
        sentenceWithBlank = "期限 (________)",
        targetHanzi = "期限",
        targetPinyin = "qīxiàn",
        correctAnswer = "qixian",
        keyboardKeys = listOf("q", "i", "x", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "期限"
    ),
    Exercise(
        id = "u268_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要把 自己 局限 在 舒适圈 里 多去 尝试",
        targetPinyin = "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì",
        targetTranslation = "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.",
        options = listOf(
            "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.",
        audioToSpeak = "不要把自己局限在舒适圈里多去尝试。"
    ),
    Exercise(
        id = "u268_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这笔 借款 的 还款 期限 是 三 年",
        targetPinyin = "Zhèbǐ jièkuǎn de huánkuǎn qīxiàn shì sān nián",
        targetTranslation = "Batas waktu pelunasan pinjaman ini adalah tiga tahun.",
        options = listOf(
            "Batas waktu pelunasan pinjaman ini adalah tiga tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Batas waktu pelunasan pinjaman ini adalah tiga tahun.",
        audioToSpeak = "这笔借款的还款期限是三年。"
    ),
    Exercise(
        id = "u268_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "不要把 自己 局限 在 舒适圈 里 多去 尝试",
        targetPinyin = "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì",
        targetTranslation = "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.",
        sentenceWithBlank = "Arti dari 「局限」 adalah ________.",
        options = listOf("keterbatasan", "ekstrem", "sangat amat", "hebat"),
        correctAnswer = "keterbatasan",
        audioToSpeak = "不要把自己局限在舒适圈里多去尝试。"
    ),
    Exercise(
        id = "u268_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.",
        targetHanzi = "不要把 自己 局限 在 舒适圈 里 多去 尝试",
        targetPinyin = "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì",
        wordChips = listOf("在:zài", "局限:júxiàn", "多去:duōqù", "不要把:Búyàobǎ", "里:lǐ", "自己:zìjǐ", "舒适圈:shūshìquān", "尝试:chángshì"),
        correctAnswer = "不要把,自己,局限,在,舒适圈,里,多去,尝试",
        illustrationRes = 0,
        audioToSpeak = "不要把自己局限在舒适圈里多去尝试。"
    ),
    Exercise(
        id = "u268_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Batas waktu pelunasan pinjaman ini adalah tiga tahun.",
        targetHanzi = "这笔 借款 的 还款 期限 是 三 年",
        targetPinyin = "Zhèbǐ jièkuǎn de huánkuǎn qīxiàn shì sān nián",
        wordChips = listOf("年:nián", "这笔:Zhèbǐ", "期限:qīxiàn", "的:de", "三:sān", "借款:jièkuǎn", "是:shì", "还款:huánkuǎn"),
        correctAnswer = "这笔,借款,的,还款,期限,是,三,年",
        audioToSpeak = "这笔借款的还款期限是三年。"
    )
)

val bab268Stage4Part2Exercises = listOf(
    Exercise(
        id = "u268_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期限",
        targetPinyin = "qīxiàn",
        targetTranslation = "batas waktu / tenggat",
        correctAnswer = "batas waktu / tenggat",
        audioToSpeak = "期限",
        pictureOptions = listOf(
            PictureOption("u268_s4_p2_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u268_s4_p2_p1_1", "batas waktu / tenggat", "", R.drawable.art_time_clock, true),
            PictureOption("u268_s4_p2_p1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u268_s4_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u268_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "齐全",
        targetPinyin = "qíquán",
        targetTranslation = "lengkap serba ada",
        correctAnswer = "lengkap serba ada",
        audioToSpeak = "齐全",
        pictureOptions = listOf(
            PictureOption("u268_s4_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u268_s4_p2_p2_1", "lengkap serba ada", "", R.drawable.art_work_clipboard, true),
            PictureOption("u268_s4_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u268_s4_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u268_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s4_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u268_s4_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u268_s4_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u268_s4_p2_q3_pc1_opt2", "sangat amat", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u268_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s4_p2_q3_pc2_opt2", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s4_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u268_s4_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u268_s4_p2_q3_pc2_opt4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u268_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s4_p2_q3_1", "期限", "qīxiàn", "batas waktu / tenggat"),
            MatchPairItem("u268_s4_p2_q3_2", "齐全", "qíquán", "lengkap serba ada"),
            MatchPairItem("u268_s4_p2_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s4_p2_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batas waktu / tenggat",
        sentenceWithBlank = "期限 (________)",
        targetHanzi = "期限",
        targetPinyin = "qīxiàn",
        correctAnswer = "qixian",
        keyboardKeys = listOf("q", "i", "x", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "期限"
    ),
    Exercise(
        id = "u268_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lengkap serba ada",
        sentenceWithBlank = "齐全 (________)",
        targetHanzi = "齐全",
        targetPinyin = "qíquán",
        correctAnswer = "qiquan",
        keyboardKeys = listOf("q", "i", "u", "a", "n", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "齐全"
    ),
    Exercise(
        id = "u268_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 超市 商品 齐全 几乎 什么 都能 买到",
        targetPinyin = "Zhèjiā chāoshì shāngpǐn qíquán jīhū shénme dōunéng mǎidào",
        targetTranslation = "Supermarket ini barangnya lengkap, hampir semua bisa dibeli.",
        options = listOf(
            "Supermarket ini barangnya lengkap, hampir semua bisa dibeli.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Supermarket ini barangnya lengkap, hampir semua bisa dibeli.",
        audioToSpeak = "这家超市商品齐全几乎什么都能买到。"
    ),
    Exercise(
        id = "u268_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 规定 期限 内 完成 网上 注册",
        targetPinyin = "Qǐng zài guīdìng qīxiàn nèi wánchéng wǎngshàng zhùcè",
        targetTranslation = "Mohon selesaikan pendaftaran daring dalam batas waktu yang ditentukan.",
        options = listOf(
            "Mohon selesaikan pendaftaran daring dalam batas waktu yang ditentukan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon selesaikan pendaftaran daring dalam batas waktu yang ditentukan.",
        audioToSpeak = "请在规定期限内完成网上注册。"
    ),
    Exercise(
        id = "u268_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 超市 商品 齐全 几乎 什么 都能 买到",
        targetPinyin = "Zhèjiā chāoshì shāngpǐn qíquán jīhū shénme dōunéng mǎidào",
        targetTranslation = "Supermarket ini barangnya lengkap, hampir semua bisa dibeli.",
        sentenceWithBlank = "Arti dari 「期限」 adalah ________.",
        options = listOf("sangat amat", "hebat", "ekstrem", "batas waktu"),
        correctAnswer = "batas waktu",
        audioToSpeak = "这家超市商品齐全几乎什么都能买到。"
    ),
    Exercise(
        id = "u268_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Supermarket ini barangnya lengkap, hampir semua bisa dibeli.",
        targetHanzi = "这家 超市 商品 齐全 几乎 什么 都能 买到",
        targetPinyin = "Zhèjiā chāoshì shāngpǐn qíquán jīhū shénme dōunéng mǎidào",
        wordChips = listOf("这家:Zhèjiā", "超市:chāoshì", "买到:mǎidào", "齐全:qíquán", "几乎:jīhū", "商品:shāngpǐn", "什么:shénme", "都能:dōunéng"),
        correctAnswer = "这家,超市,商品,齐全,几乎,什么,都能,买到",
        illustrationRes = 0,
        audioToSpeak = "这家超市商品齐全几乎什么都能买到。"
    ),
    Exercise(
        id = "u268_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mohon selesaikan pendaftaran daring dalam batas waktu yang ditentukan.",
        targetHanzi = "请 在 规定 期限 内 完成 网上 注册",
        targetPinyin = "Qǐng zài guīdìng qīxiàn nèi wánchéng wǎngshàng zhùcè",
        wordChips = listOf("内:nèi", "在:zài", "期限:qīxiàn", "请:Qǐng", "完成:wánchéng", "注册:zhùcè", "规定:guīdìng", "网上:wǎngshàng"),
        correctAnswer = "请,在,规定,期限,内,完成,网上,注册",
        audioToSpeak = "请在规定期限内完成网上注册。"
    )
)
