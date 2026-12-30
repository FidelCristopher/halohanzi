package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 6: Mewarisi Genetik, Penerangan & Pusat
 * Kosakata: 遗传 (yíchuán), 照明 (zhàomíng), 中央 (zhōngyāng)
 */

val bab260Stage6Part1Exercises = listOf(
    Exercise(
        id = "u260_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "女儿卷卷的头发是遗传了妈妈",
        targetPinyin = "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma",
        targetTranslation = "Rambut keriting putrinya adalah warisan genetik dari ibunya.",
        dialogueSpeakerText = "走廊新换了感应照明灯晚上很亮",
        dialogueSpeakerPinyin = "Zǒuláng xīn huànle gǎnyìng zhàomíngdēng wǎnshang hěn liàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("卷卷的:juǎnjuǎnde", "女儿:Nǚ'ér", "头发:tóufa", "了:le", "是:shì", "妈妈:māma", "遗传:yíchuán"),
        correctAnswer = "女儿,卷卷的,头发,是,遗传,了,妈妈",
        audioToSpeak = "女儿卷卷的头发是遗传了妈妈。"
    ),
    Exercise(
        id = "u260_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "走廊新换了感应照明灯晚上很亮",
        targetPinyin = "Zǒuláng xīn huànle gǎnyìng zhàomíngdēng wǎnshang hěn liàng",
        targetTranslation = "Koridor baru diganti lampu penerangan sensor sehingga malam hari sangat terang.",
        dialogueSpeakerText = "女儿卷卷的头发是遗传了妈妈",
        dialogueSpeakerPinyin = "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走廊:Zǒuláng", "照明灯:zhàomíngdēng", "感应:gǎnyìng", "换了:huànle", "新:xīn", "很:hěn", "亮:liàng", "晚上:wǎnshang"),
        correctAnswer = "走廊,新,换了,感应,照明灯,晚上,很,亮",
        audioToSpeak = "走廊新换了感应照明灯晚上很亮。"
    ),
    Exercise(
        id = "u260_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "女儿卷卷的头发是遗传了妈妈",
        targetPinyin = "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma",
        targetTranslation = "Rambut keriting putrinya adalah warisan genetik dari ibunya.",
        sentenceWithBlank = "____ 卷卷的 头发 是 遗传 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("女儿:Nǚ'ér", "妈妈:māma", "卷卷的:juǎnjuǎnde", "头发:tóufa"),
        correctAnswer = "女儿,妈妈",
        audioToSpeak = "女儿卷卷的头发是遗传了妈妈。"
    ),
    Exercise(
        id = "u260_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "走廊新换了感应照明灯晚上很亮",
        targetPinyin = "Zǒuláng xīn huànle gǎnyìng zhàomíngdēng wǎnshang hěn liàng",
        targetTranslation = "Koridor baru diganti lampu penerangan sensor sehingga malam hari sangat terang.",
        sentenceWithBlank = "____ 新 换了 感应 照明灯 晚上 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("走廊:Zǒuláng", "亮:liàng", "照明灯:zhàomíngdēng", "感应:gǎnyìng"),
        correctAnswer = "走廊,亮",
        audioToSpeak = "走廊新换了感应照明灯晚上很亮。"
    ),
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
            PictureOption("u260_s6_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u260_s6_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u260_s6_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false)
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
        id = "u260_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s6_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u260_s6_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u260_s6_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u260_s6_p1_q3_pc1_opt3", "peradaban / beradab", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u260_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s6_p1_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u260_s6_p1_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u260_s6_p1_q3_pc2_opt2", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s6_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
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
        sentenceWithBlank = "Rambut keriting putrinya adalah ________ dari ibunya.",
        options = listOf("situs bersejarah", "warisan genetik", "benda cagar budaya", "peradaban"),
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
        wordChips = listOf("卷卷的:juǎnjuǎnde", "女儿:Nǚ'ér", "头发:tóufa", "了:le", "是:shì", "妈妈:māma", "遗传:yíchuán"),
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
        wordChips = listOf("走廊:Zǒuláng", "照明灯:zhàomíngdēng", "感应:gǎnyìng", "换了:huànle", "新:xīn", "很:hěn", "亮:liàng", "晚上:wǎnshang"),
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
            PictureOption("u260_s6_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u260_s6_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u260_s6_p2_p1_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u260_s6_p2_p1_1", "penerangan / lampu", "", R.drawable.art_fam_table, true)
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
            PictureOption("u260_s6_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u260_s6_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u260_s6_p2_p2_1", "tengah / pusat", "", R.drawable.art_pos_in, true),
            PictureOption("u260_s6_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u260_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s6_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u260_s6_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u260_s6_p2_q3_pc1_opt4", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s6_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u260_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s6_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u260_s6_p2_q3_pc2_opt2", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s6_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u260_s6_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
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
        sentenceWithBlank = "Arti dari 「照明」 adalah ________.",
        options = listOf("peradaban", "situs bersejarah", "benda cagar budaya", "penerangan"),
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
        wordChips = listOf("喷泉:pēnquán", "漂亮的:piàoliangde", "建有:jiànyǒu", "音乐:yīnyuè", "中央:zhōngyāng", "一座:yízuò", "广场:Guǎngchǎng"),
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
        wordChips = listOf("露营:Lùyíng", "用于:yòngyú", "手电筒:shǒudiàntǒng", "照明:zhàomíng", "带上:dàishàng", "记得:jìde", "时:shí", "强光:qiángguāng"),
        correctAnswer = "露营,时,记得,带上,强光,手电筒,用于,照明",
        audioToSpeak = "露营时记得带上强光手电筒用于照明。"
    )
)
