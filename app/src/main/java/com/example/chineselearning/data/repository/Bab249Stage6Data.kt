package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 249 - Stage 6: Mengancingkan, Memutar & Menuntun
 * Kosakata: 扣 (kòu), 扭 (niǔ), 牵 (qiān)
 */

val bab249Stage6Part1Exercises = listOf(
    Exercise(
        id = "u249_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面起风了快把外套扣子扣好",
        targetPinyin = "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo",
        targetTranslation = "Di luar berangin, cepat kancingkan jaketmu dengan baik.",
        dialogueSpeakerText = "打球时不小心把脚踝扭伤了",
        dialogueSpeakerPinyin = "Dǎqiú shí bùxiǎoxīn bǎ jiǎohuái niǔ shāng le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("外套:wàitào", "起风:qǐfēng", "把:bǎ", "外面:Wàimiàn", "扣子:kòuzi", "了快:lekuài", "扣:kòu", "好:hǎo"),
        correctAnswer = "外面,起风,了快,把,外套,扣子,扣,好",
        audioToSpeak = "外面起风了快把外套扣子扣好。"
    ),
    Exercise(
        id = "u249_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "打球时不小心把脚踝扭伤了",
        targetPinyin = "Dǎqiú shí bùxiǎoxīn bǎ jiǎohuái niǔ shāng le",
        targetTranslation = "Saat bermain bola tidak sengaja pergelangan kaki terkilir.",
        dialogueSpeakerText = "外面起风了快把外套扣子扣好",
        dialogueSpeakerPinyin = "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("脚踝:jiǎohuái", "了:le", "打球:Dǎqiú", "扭:niǔ", "不小心:bùxiǎoxīn", "时:shí", "伤:shāng", "把:bǎ"),
        correctAnswer = "打球,时,不小心,把,脚踝,扭,伤,了",
        audioToSpeak = "打球时不小心把脚踝扭伤了。"
    ),
    Exercise(
        id = "u249_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面起风了快把外套扣子扣好",
        targetPinyin = "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo",
        targetTranslation = "Di luar berangin, cepat kancingkan jaketmu dengan baik.",
        sentenceWithBlank = "____ 起风 了快 把 外套 扣子 扣 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "好:hǎo", "外套:wàitào", "起风:qǐfēng"),
        correctAnswer = "外面,好",
        audioToSpeak = "外面起风了快把外套扣子扣好。"
    ),
    Exercise(
        id = "u249_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "打球时不小心把脚踝扭伤了",
        targetPinyin = "Dǎqiú shí bùxiǎoxīn bǎ jiǎohuái niǔ shāng le",
        targetTranslation = "Saat bermain bola tidak sengaja pergelangan kaki terkilir.",
        sentenceWithBlank = "____ 时 不小心 把 脚踝 扭 伤 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("打球:Dǎqiú", "了:le", "脚踝:jiǎohuái", "扭:niǔ"),
        correctAnswer = "打球,了",
        audioToSpeak = "打球时不小心把脚踝扭伤了。"
    ),
    Exercise(
        id = "u249_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扣",
        targetPinyin = "kòu",
        targetTranslation = "mengancingkan / memotong",
        correctAnswer = "mengancingkan / memotong",
        audioToSpeak = "扣",
        pictureOptions = listOf(
            PictureOption("u249_s6_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u249_s6_p1_p1_1", "mengancingkan / memotong", "", R.drawable.art_two_friends, true),
            PictureOption("u249_s6_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u249_s6_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u249_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扭",
        targetPinyin = "niǔ",
        targetTranslation = "memutar / terkilir",
        correctAnswer = "memutar / terkilir",
        audioToSpeak = "扭",
        pictureOptions = listOf(
            PictureOption("u249_s6_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u249_s6_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u249_s6_p1_p2_1", "memutar / terkilir", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u249_s6_p1_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u249_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s6_p1_q3_pc1_opt4", "diplomasi", "", R.drawable.art_pos_out, true),
            PictureOption("u249_s6_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u249_s6_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u249_s6_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u249_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s6_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u249_s6_p1_q3_pc2_opt4", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s6_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u249_s6_p1_q3_pc2_opt1", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u249_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s6_p1_q3_1", "扣", "kòu", "mengancingkan / memotong"),
            MatchPairItem("u249_s6_p1_q3_2", "扭", "niǔ", "memutar / terkilir"),
            MatchPairItem("u249_s6_p1_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s6_p1_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengancingkan / memotong",
        sentenceWithBlank = "扣 (________)",
        targetHanzi = "扣",
        targetPinyin = "kòu",
        correctAnswer = "kou",
        keyboardKeys = listOf("k", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "扣"
    ),
    Exercise(
        id = "u249_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memutar / terkilir",
        sentenceWithBlank = "扭 (________)",
        targetHanzi = "扭",
        targetPinyin = "niǔ",
        correctAnswer = "niu",
        keyboardKeys = listOf("n", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "扭"
    ),
    Exercise(
        id = "u249_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 起风 了快 把 外套 扣子 扣 好",
        targetPinyin = "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo",
        targetTranslation = "Di luar berangin, cepat kancingkan jaketmu dengan baik.",
        options = listOf(
            "Di luar berangin, cepat kancingkan jaketmu dengan baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar berangin, cepat kancingkan jaketmu dengan baik.",
        audioToSpeak = "外面起风了快把外套扣子扣好。"
    ),
    Exercise(
        id = "u249_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "打球 时 不小心 把 脚踝 扭 伤 了",
        targetPinyin = "Dǎqiú shí bùxiǎoxīn bǎ jiǎohuái niǔ shāng le",
        targetTranslation = "Saat bermain bola tidak sengaja pergelangan kaki terkilir.",
        options = listOf(
            "Saat bermain bola tidak sengaja pergelangan kaki terkilir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat bermain bola tidak sengaja pergelangan kaki terkilir.",
        audioToSpeak = "打球时不小心把脚踝扭伤了。"
    ),
    Exercise(
        id = "u249_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外面 起风 了快 把 外套 扣子 扣 好",
        targetPinyin = "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo",
        targetTranslation = "Di luar berangin, cepat kancingkan jaketmu dengan baik.",
        sentenceWithBlank = "Arti dari 「扣」 adalah ________.",
        options = listOf("interaksi sosial", "diplomasi", "dalam dan luar negeri", "mengancingkan"),
        correctAnswer = "mengancingkan",
        audioToSpeak = "外面起风了快把外套扣子扣好。"
    ),
    Exercise(
        id = "u249_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar berangin, cepat kancingkan jaketmu dengan baik.",
        targetHanzi = "外面 起风 了快 把 外套 扣子 扣 好",
        targetPinyin = "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo",
        wordChips = listOf("外套:wàitào", "起风:qǐfēng", "把:bǎ", "外面:Wàimiàn", "扣子:kòuzi", "了快:lekuài", "扣:kòu", "好:hǎo"),
        correctAnswer = "外面,起风,了快,把,外套,扣子,扣,好",
        illustrationRes = 0,
        audioToSpeak = "外面起风了快把外套扣子扣好。"
    ),
    Exercise(
        id = "u249_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat bermain bola tidak sengaja pergelangan kaki terkilir.",
        targetHanzi = "打球 时 不小心 把 脚踝 扭 伤 了",
        targetPinyin = "Dǎqiú shí bùxiǎoxīn bǎ jiǎohuái niǔ shāng le",
        wordChips = listOf("脚踝:jiǎohuái", "了:le", "打球:Dǎqiú", "扭:niǔ", "不小心:bùxiǎoxīn", "时:shí", "伤:shāng", "把:bǎ"),
        correctAnswer = "打球,时,不小心,把,脚踝,扭,伤,了",
        audioToSpeak = "打球时不小心把脚踝扭伤了。"
    )
)

val bab249Stage6Part2Exercises = listOf(
    Exercise(
        id = "u249_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扭",
        targetPinyin = "niǔ",
        targetTranslation = "memutar / terkilir",
        correctAnswer = "memutar / terkilir",
        audioToSpeak = "扭",
        pictureOptions = listOf(
            PictureOption("u249_s6_p2_p1_1", "memutar / terkilir", "", R.drawable.art_work_clipboard, true),
            PictureOption("u249_s6_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u249_s6_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u249_s6_p2_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u249_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牵",
        targetPinyin = "qiān",
        targetTranslation = "menggandeng / menuntun",
        correctAnswer = "menggandeng / menuntun",
        audioToSpeak = "牵",
        pictureOptions = listOf(
            PictureOption("u249_s6_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u249_s6_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u249_s6_p2_p2_1", "menggandeng / menuntun", "", R.drawable.art_food_restaurant, true),
            PictureOption("u249_s6_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u249_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s6_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u249_s6_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u249_s6_p2_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u249_s6_p2_q3_pc1_opt2", "diplomasi", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u249_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s6_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u249_s6_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u249_s6_p2_q3_pc2_opt1", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s6_p2_q3_pc2_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u249_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s6_p2_q3_1", "扭", "niǔ", "memutar / terkilir"),
            MatchPairItem("u249_s6_p2_q3_2", "牵", "qiān", "menggandeng / menuntun"),
            MatchPairItem("u249_s6_p2_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s6_p2_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memutar / terkilir",
        sentenceWithBlank = "扭 (________)",
        targetHanzi = "扭",
        targetPinyin = "niǔ",
        correctAnswer = "niu",
        keyboardKeys = listOf("n", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "扭"
    ),
    Exercise(
        id = "u249_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggandeng / menuntun",
        sentenceWithBlank = "牵 (________)",
        targetHanzi = "牵",
        targetPinyin = "qiān",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "牵"
    ),
    Exercise(
        id = "u249_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 牵 着 孩子 的 小手 过 马路",
        targetPinyin = "Māma qiān zhe háizi de xiǎoshǒu guò mǎlù",
        targetTranslation = "Ibu menggandeng tangan kecil anaknya menyeberang jalan.",
        options = listOf(
            "Ibu menggandeng tangan kecil anaknya menyeberang jalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu menggandeng tangan kecil anaknya menyeberang jalan.",
        audioToSpeak = "妈妈牵着孩子的小手过马路。"
    ),
    Exercise(
        id = "u249_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 轻轻 扭 开 瓶盖 别 用力 过猛",
        targetPinyin = "Qǐng qīngqīng niǔ kāi pínggài bié yònglì guòměng",
        targetTranslation = "Tolong putar buka tutup botol pelan-pelan, jangan terlalu keras.",
        options = listOf(
            "Tolong putar buka tutup botol pelan-pelan, jangan terlalu keras.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong putar buka tutup botol pelan-pelan, jangan terlalu keras.",
        audioToSpeak = "请轻轻扭开瓶盖别用力过猛。"
    ),
    Exercise(
        id = "u249_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 牵 着 孩子 的 小手 过 马路",
        targetPinyin = "Māma qiān zhe háizi de xiǎoshǒu guò mǎlù",
        targetTranslation = "Ibu menggandeng tangan kecil anaknya menyeberang jalan.",
        sentenceWithBlank = "Arti dari 「扭」 adalah ________.",
        options = listOf("diplomasi", "interaksi sosial", "memutar", "dalam dan luar negeri"),
        correctAnswer = "memutar",
        audioToSpeak = "妈妈牵着孩子的小手过马路。"
    ),
    Exercise(
        id = "u249_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu menggandeng tangan kecil anaknya menyeberang jalan.",
        targetHanzi = "妈妈 牵 着 孩子 的 小手 过 马路",
        targetPinyin = "Māma qiān zhe háizi de xiǎoshǒu guò mǎlù",
        wordChips = listOf("着:zhe", "妈妈:Māma", "过:guò", "牵:qiān", "的:de", "小手:xiǎoshǒu", "马路:mǎlù", "孩子:háizi"),
        correctAnswer = "妈妈,牵,着,孩子,的,小手,过,马路",
        illustrationRes = 0,
        audioToSpeak = "妈妈牵着孩子的小手过马路。"
    ),
    Exercise(
        id = "u249_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong putar buka tutup botol pelan-pelan, jangan terlalu keras.",
        targetHanzi = "请 轻轻 扭 开 瓶盖 别 用力 过猛",
        targetPinyin = "Qǐng qīngqīng niǔ kāi pínggài bié yònglì guòměng",
        wordChips = listOf("轻轻:qīngqīng", "用力:yònglì", "别:bié", "请:Qǐng", "扭:niǔ", "瓶盖:pínggài", "过猛:guòměng", "开:kāi"),
        correctAnswer = "请,轻轻,扭,开,瓶盖,别,用力,过猛",
        audioToSpeak = "请轻轻扭开瓶盖别用力过猛。"
    )
)
