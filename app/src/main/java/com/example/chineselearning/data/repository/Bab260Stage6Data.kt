package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 6: Mewarisi Genetik, Penerangan & Pusat
 * Kosakata: 遗传 (yíchuán), 照明 (zhàomíng), 中央 (zhōngyāng)
 */

val bab260Stage6Part1Exercises = listOf(
    Exercise(
        id = "u260_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遗传",
        targetPinyin = "yíchuán",
        targetTranslation = "warisan genetik / menurun",
        correctAnswer = "warisan genetik / menurun",
        audioToSpeak = "遗传",
        pictureOptions = listOf(
            PictureOption("u260_s6_p1_p1_1", "warisan genetik / menurun", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s6_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u260_s6_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u260_s6_p1_p1_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u260_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照明",
        targetPinyin = "zhàomíng",
        targetTranslation = "penerangan / lampu",
        correctAnswer = "penerangan / lampu",
        audioToSpeak = "照明",
        pictureOptions = listOf(
            PictureOption("u260_s6_p1_p2_1", "penerangan / lampu", "", R.drawable.art_fam_table, true),
            PictureOption("u260_s6_p1_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u260_s6_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u260_s6_p1_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u260_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s6_p1_q3_1", "遗传", "yíchuán", "warisan genetik / menurun"),
            MatchPairItem("u260_s6_p1_q3_2", "照明", "zhàomíng", "penerangan / lampu"),
            MatchPairItem("u260_s6_p1_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s6_p1_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warisan genetik / menurun",
        sentenceWithBlank = "遗传 (________)",
        targetHanzi = "遗传",
        targetPinyin = "yíchuán",
        correctAnswer = "yichuan",
        keyboardKeys = listOf("y", "i", "c", "h", "u", "a", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "遗传"
    ),
    Exercise(
        id = "u260_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penerangan / lampu",
        sentenceWithBlank = "照明 (________)",
        targetHanzi = "照明",
        targetPinyin = "zhàomíng",
        correctAnswer = "zhaoming",
        keyboardKeys = listOf("z", "h", "a", "o", "m", "i", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "照明"
    ),
    Exercise(
        id = "u260_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "女儿 卷卷的 头发 是 遗传 了 妈妈",
        targetPinyin = "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma",
        targetTranslation = "Rambut keriting putrinya adalah warisan genetik dari ibunya.",
        options = listOf(
            "Rambut keriting putrinya adalah warisan genetik dari ibunya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rambut keriting putrinya adalah warisan genetik dari ibunya.",
        audioToSpeak = "女儿卷卷的头发是遗传了妈妈。"
    ),
    Exercise(
        id = "u260_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走廊 新 换了 感应 照明灯 晚上 很 亮",
        targetPinyin = "Zǒuláng xīn huànle gǎnyìng zhàomíngdēng wǎnshang hěn liàng",
        targetTranslation = "Koridor baru diganti lampu penerangan sensor sehingga malam hari sangat terang.",
        options = listOf(
            "Koridor baru diganti lampu penerangan sensor sehingga malam hari sangat terang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Koridor baru diganti lampu penerangan sensor sehingga malam hari sangat terang.",
        audioToSpeak = "走廊新换了感应照明灯晚上很亮。"
    ),
    Exercise(
        id = "u260_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "女儿 卷卷的 头发 是 遗传 了 妈妈",
        targetPinyin = "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma",
        targetTranslation = "Rambut keriting putrinya adalah warisan genetik dari ibunya.",
        sentenceWithBlank = "Rambut keriting putrinya adalah warisan genetik dari ibunya. (arti 遗传 = ________)",
        options = listOf("warisan genetik", "peradaban", "benda cagar budaya", "situs bersejarah"),
        correctAnswer = "warisan genetik",
        audioToSpeak = "女儿卷卷的头发是遗传了妈妈。"
    ),
    Exercise(
        id = "u260_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rambut keriting putrinya adalah warisan genetik dari ibunya.",
        targetHanzi = "女儿 卷卷的 头发 是 遗传 了 妈妈",
        targetPinyin = "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma",
        wordChips = listOf("女儿:Nǚ'ér", "卷卷的:juǎnjuǎnde", "头发:tóufa", "是:shì", "遗传:yíchuán", "了:le", "妈妈:māma"),
        correctAnswer = "女儿,卷卷的,头发,是,遗传,了,妈妈",
        illustrationRes = 0,
        audioToSpeak = "女儿卷卷的头发是遗传了妈妈。"
    ),
    Exercise(
        id = "u260_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Koridor baru diganti lampu penerangan sensor sehingga malam hari sangat terang.",
        targetHanzi = "走廊 新 换了 感应 照明灯 晚上 很 亮",
        targetPinyin = "Zǒuláng xīn huànle gǎnyìng zhàomíngdēng wǎnshang hěn liàng",
        wordChips = listOf("走廊:Zǒuláng", "新:xīn", "换了:huànle", "感应:gǎnyìng", "照明灯:zhàomíngdēng", "晚上:wǎnshang", "很:hěn", "亮:liàng"),
        correctAnswer = "走廊,新,换了,感应,照明灯,晚上,很,亮",
        audioToSpeak = "走廊新换了感应照明灯晚上很亮。"
    )
)

val bab260Stage6Part2Exercises = listOf(
    Exercise(
        id = "u260_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照明",
        targetPinyin = "zhàomíng",
        targetTranslation = "penerangan / lampu",
        correctAnswer = "penerangan / lampu",
        audioToSpeak = "照明",
        pictureOptions = listOf(
            PictureOption("u260_s6_p2_p1_1", "penerangan / lampu", "", R.drawable.art_fam_table, true),
            PictureOption("u260_s6_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u260_s6_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u260_s6_p2_p1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u260_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中央",
        targetPinyin = "zhōngyāng",
        targetTranslation = "tengah / pusat",
        correctAnswer = "tengah / pusat",
        audioToSpeak = "中央",
        pictureOptions = listOf(
            PictureOption("u260_s6_p2_p2_1", "tengah / pusat", "", R.drawable.art_pos_in, true),
            PictureOption("u260_s6_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u260_s6_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u260_s6_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u260_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s6_p2_q3_1", "照明", "zhàomíng", "penerangan / lampu"),
            MatchPairItem("u260_s6_p2_q3_2", "中央", "zhōngyāng", "tengah / pusat"),
            MatchPairItem("u260_s6_p2_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s6_p2_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penerangan / lampu",
        sentenceWithBlank = "照明 (________)",
        targetHanzi = "照明",
        targetPinyin = "zhàomíng",
        correctAnswer = "zhaoming",
        keyboardKeys = listOf("z", "h", "a", "o", "m", "i", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "照明"
    ),
    Exercise(
        id = "u260_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tengah / pusat",
        sentenceWithBlank = "中央 (________)",
        targetHanzi = "中央",
        targetPinyin = "zhōngyāng",
        correctAnswer = "zhongyang",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "中央"
    ),
    Exercise(
        id = "u260_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "广场 中央 建有 一座 漂亮的 音乐 喷泉",
        targetPinyin = "Guǎngchǎng zhōngyāng jiànyǒu yízuò piàoliangde yīnyuè pēnquán",
        targetTranslation = "Di tengah alun-alun terdapat air mancur musik yang indah.",
        options = listOf(
            "Di tengah alun-alun terdapat air mancur musik yang indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di tengah alun-alun terdapat air mancur musik yang indah.",
        audioToSpeak = "广场中央建有一座漂亮的音乐喷泉。"
    ),
    Exercise(
        id = "u260_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "露营 时 记得 带上 强光 手电筒 用于 照明",
        targetPinyin = "Lùyíng shí jìde dàishàng qiángguāng shǒudiàntǒng yòngyú zhàomíng",
        targetTranslation = "Saat berkemah ingat bawa senter terang untuk penerangan.",
        options = listOf(
            "Saat berkemah ingat bawa senter terang untuk penerangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berkemah ingat bawa senter terang untuk penerangan.",
        audioToSpeak = "露营时记得带上强光手电筒用于照明。"
    ),
    Exercise(
        id = "u260_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "广场 中央 建有 一座 漂亮的 音乐 喷泉",
        targetPinyin = "Guǎngchǎng zhōngyāng jiànyǒu yízuò piàoliangde yīnyuè pēnquán",
        targetTranslation = "Di tengah alun-alun terdapat air mancur musik yang indah.",
        sentenceWithBlank = "Di tengah alun-alun terdapat air mancur musik yang indah. (arti 照明 = ________)",
        options = listOf("penerangan", "peradaban", "benda cagar budaya", "situs bersejarah"),
        correctAnswer = "penerangan",
        audioToSpeak = "广场中央建有一座漂亮的音乐喷泉。"
    ),
    Exercise(
        id = "u260_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tengah alun-alun terdapat air mancur musik yang indah.",
        targetHanzi = "广场 中央 建有 一座 漂亮的 音乐 喷泉",
        targetPinyin = "Guǎngchǎng zhōngyāng jiànyǒu yízuò piàoliangde yīnyuè pēnquán",
        wordChips = listOf("广场:Guǎngchǎng", "中央:zhōngyāng", "建有:jiànyǒu", "一座:yízuò", "漂亮的:piàoliangde", "音乐:yīnyuè", "喷泉:pēnquán"),
        correctAnswer = "广场,中央,建有,一座,漂亮的,音乐,喷泉",
        illustrationRes = 0,
        audioToSpeak = "广场中央建有一座漂亮的音乐喷泉。"
    ),
    Exercise(
        id = "u260_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat berkemah ingat bawa senter terang untuk penerangan.",
        targetHanzi = "露营 时 记得 带上 强光 手电筒 用于 照明",
        targetPinyin = "Lùyíng shí jìde dàishàng qiángguāng shǒudiàntǒng yòngyú zhàomíng",
        wordChips = listOf("露营:Lùyíng", "时:shí", "记得:jìde", "带上:dàishàng", "强光:qiángguāng", "手电筒:shǒudiàntǒng", "用于:yòngyú", "照明:zhàomíng"),
        correctAnswer = "露营,时,记得,带上,强光,手电筒,用于,照明",
        audioToSpeak = "露营时记得带上强光手电筒用于照明。"
    )
)
