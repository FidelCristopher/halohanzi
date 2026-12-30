package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 258 - Stage 7: Cuci Muka/Gosok Gigi & Lemak
 * Kosakata: 洗漱 (xǐshù), 脂肪 (zhīfáng)
 */

val bab258Stage7Part1Exercises = listOf(
    Exercise(
        id = "u258_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天早上七点起床洗漱吃早饭",
        targetPinyin = "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn",
        targetTranslation = "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.",
        dialogueSpeakerText = "坚持有氧运动可以有效燃烧多余脂肪",
        dialogueSpeakerPinyin = "Jiānchí yǒuyǎng yùndòng kěyǐ yǒuxiào ránshāo duōyú zhīfáng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("早上:zǎoshang", "每天:měitiān", "起床:qǐchuáng", "洗漱:xǐshù", "我:Wǒ", "早饭:zǎofàn", "吃:chī", "七点:qīdiǎn"),
        correctAnswer = "我,每天,早上,七点,起床,洗漱,吃,早饭",
        audioToSpeak = "我每天早上七点起床洗漱吃早饭。"
    ),
    Exercise(
        id = "u258_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坚持有氧运动可以有效燃烧多余脂肪",
        targetPinyin = "Jiānchí yǒuyǎng yùndòng kěyǐ yǒuxiào ránshāo duōyú zhīfáng",
        targetTranslation = "Rutin olahraga aerobik dapat membakar lemak berlebih secara efektif.",
        dialogueSpeakerText = "我每天早上七点起床洗漱吃早饭",
        dialogueSpeakerPinyin = "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("燃烧:ránshāo", "运动:yùndòng", "可以:kěyǐ", "坚持:Jiānchí", "有氧:yǒuyǎng", "多余:duōyú", "有效:yǒuxiào", "脂肪:zhīfáng"),
        correctAnswer = "坚持,有氧,运动,可以,有效,燃烧,多余,脂肪",
        audioToSpeak = "坚持有氧运动可以有效燃烧多余脂肪。"
    ),
    Exercise(
        id = "u258_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天早上七点起床洗漱吃早饭",
        targetPinyin = "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn",
        targetTranslation = "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.",
        sentenceWithBlank = "____ 每天 早上 七点 起床 洗漱 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "早饭:zǎofàn", "早上:zǎoshang", "每天:měitiān"),
        correctAnswer = "我,早饭",
        audioToSpeak = "我每天早上七点起床洗漱吃早饭。"
    ),
    Exercise(
        id = "u258_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坚持有氧运动可以有效燃烧多余脂肪",
        targetPinyin = "Jiānchí yǒuyǎng yùndòng kěyǐ yǒuxiào ránshāo duōyú zhīfáng",
        targetTranslation = "Rutin olahraga aerobik dapat membakar lemak berlebih secara efektif.",
        sentenceWithBlank = "____ 有氧 运动 可以 有效 燃烧 多余 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坚持:Jiānchí", "脂肪:zhīfáng", "燃烧:ránshāo", "运动:yùndòng"),
        correctAnswer = "坚持,脂肪",
        audioToSpeak = "坚持有氧运动可以有效燃烧多余脂肪。"
    ),
    Exercise(
        id = "u258_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗漱",
        targetPinyin = "xǐshù",
        targetTranslation = "cuci muka dan gosok gigi",
        correctAnswer = "cuci muka dan gosok gigi",
        audioToSpeak = "洗漱",
        pictureOptions = listOf(
            PictureOption("u258_s7_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u258_s7_p1_p1_1", "cuci muka dan gosok gigi", "", R.drawable.art_body_face, true),
            PictureOption("u258_s7_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u258_s7_p1_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u258_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脂肪",
        targetPinyin = "zhīfáng",
        targetTranslation = "lemak",
        correctAnswer = "lemak",
        audioToSpeak = "脂肪",
        pictureOptions = listOf(
            PictureOption("u258_s7_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u258_s7_p1_p2_1", "lemak", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u258_s7_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u258_s7_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u258_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s7_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u258_s7_p1_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u258_s7_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u258_s7_p1_q3_pc1_opt4", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u258_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s7_p1_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u258_s7_p1_q3_pc2_opt3", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s7_p1_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u258_s7_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u258_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s7_p1_q3_1", "洗漱", "xǐshù", "cuci muka dan gosok gigi"),
            MatchPairItem("u258_s7_p1_q3_2", "脂肪", "zhīfáng", "lemak"),
            MatchPairItem("u258_s7_p1_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s7_p1_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cuci muka dan gosok gigi",
        sentenceWithBlank = "洗漱 (________)",
        targetHanzi = "洗漱",
        targetPinyin = "xǐshù",
        correctAnswer = "xishu",
        keyboardKeys = listOf("x", "i", "s", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "洗漱"
    ),
    Exercise(
        id = "u258_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lemak",
        sentenceWithBlank = "脂肪 (________)",
        targetHanzi = "脂肪",
        targetPinyin = "zhīfáng",
        correctAnswer = "zhifang",
        keyboardKeys = listOf("z", "h", "i", "f", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "脂肪"
    ),
    Exercise(
        id = "u258_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 早上 七点 起床 洗漱 吃 早饭",
        targetPinyin = "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn",
        targetTranslation = "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.",
        options = listOf(
            "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.",
        audioToSpeak = "我每天早上七点起床洗漱吃早饭。"
    ),
    Exercise(
        id = "u258_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 有氧 运动 可以 有效 燃烧 多余 脂肪",
        targetPinyin = "Jiānchí yǒuyǎng yùndòng kěyǐ yǒuxiào ránshāo duōyú zhīfáng",
        targetTranslation = "Rutin olahraga aerobik dapat membakar lemak berlebih secara efektif.",
        options = listOf(
            "Rutin olahraga aerobik dapat membakar lemak berlebih secara efektif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin olahraga aerobik dapat membakar lemak berlebih secara efektif.",
        audioToSpeak = "坚持有氧运动可以有效燃烧多余脂肪。"
    ),
    Exercise(
        id = "u258_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 每天 早上 七点 起床 洗漱 吃 早饭",
        targetPinyin = "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn",
        targetTranslation = "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.",
        sentenceWithBlank = "Arti dari 「洗漱」 adalah ________.",
        options = listOf("seni lukis", "kaligrafi dan lukisan", "cuci muka dan gosok gigi", "komik"),
        correctAnswer = "cuci muka dan gosok gigi",
        audioToSpeak = "我每天早上七点起床洗漱吃早饭。"
    ),
    Exercise(
        id = "u258_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.",
        targetHanzi = "我 每天 早上 七点 起床 洗漱 吃 早饭",
        targetPinyin = "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn",
        wordChips = listOf("早上:zǎoshang", "每天:měitiān", "起床:qǐchuáng", "洗漱:xǐshù", "我:Wǒ", "早饭:zǎofàn", "吃:chī", "七点:qīdiǎn"),
        correctAnswer = "我,每天,早上,七点,起床,洗漱,吃,早饭",
        illustrationRes = 0,
        audioToSpeak = "我每天早上七点起床洗漱吃早饭。"
    ),
    Exercise(
        id = "u258_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rutin olahraga aerobik dapat membakar lemak berlebih secara efektif.",
        targetHanzi = "坚持 有氧 运动 可以 有效 燃烧 多余 脂肪",
        targetPinyin = "Jiānchí yǒuyǎng yùndòng kěyǐ yǒuxiào ránshāo duōyú zhīfáng",
        wordChips = listOf("燃烧:ránshāo", "运动:yùndòng", "可以:kěyǐ", "坚持:Jiānchí", "有氧:yǒuyǎng", "多余:duōyú", "有效:yǒuxiào", "脂肪:zhīfáng"),
        correctAnswer = "坚持,有氧,运动,可以,有效,燃烧,多余,脂肪",
        audioToSpeak = "坚持有氧运动可以有效燃烧多余脂肪。"
    )
)

val bab258Stage7Part2Exercises = listOf(
    Exercise(
        id = "u258_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗漱",
        targetPinyin = "xǐshù",
        targetTranslation = "cuci muka dan gosok gigi",
        correctAnswer = "cuci muka dan gosok gigi",
        audioToSpeak = "洗漱",
        pictureOptions = listOf(
            PictureOption("u258_s7_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u258_s7_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u258_s7_p2_p1_1", "cuci muka dan gosok gigi", "", R.drawable.art_body_face, true),
            PictureOption("u258_s7_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u258_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脂肪",
        targetPinyin = "zhīfáng",
        targetTranslation = "lemak",
        correctAnswer = "lemak",
        audioToSpeak = "脂肪",
        pictureOptions = listOf(
            PictureOption("u258_s7_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u258_s7_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u258_s7_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u258_s7_p2_p2_1", "lemak", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u258_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s7_p2_q3_pc1_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u258_s7_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u258_s7_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u258_s7_p2_q3_pc1_opt1", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u258_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s7_p2_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u258_s7_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u258_s7_p2_q3_pc2_opt2", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s7_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u258_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s7_p2_q3_1", "洗漱", "xǐshù", "cuci muka dan gosok gigi"),
            MatchPairItem("u258_s7_p2_q3_2", "脂肪", "zhīfáng", "lemak"),
            MatchPairItem("u258_s7_p2_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s7_p2_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cuci muka dan gosok gigi",
        sentenceWithBlank = "洗漱 (________)",
        targetHanzi = "洗漱",
        targetPinyin = "xǐshù",
        correctAnswer = "xishu",
        keyboardKeys = listOf("x", "i", "s", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "洗漱"
    ),
    Exercise(
        id = "u258_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lemak",
        sentenceWithBlank = "脂肪 (________)",
        targetHanzi = "脂肪",
        targetPinyin = "zhīfáng",
        correctAnswer = "zhifang",
        keyboardKeys = listOf("z", "h", "i", "f", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "脂肪"
    ),
    Exercise(
        id = "u258_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出差前 记得 带上 牙刷 毛巾 等 洗漱 用品",
        targetPinyin = "Chūchāiqián jìde dàishàng yáshuā máojīn děng xǐshù yòngpǐn",
        targetTranslation = "Sebelum dinas, ingat bawa perlengkapan mandi seperti sikat gigi dan handuk.",
        options = listOf(
            "Sebelum dinas, ingat bawa perlengkapan mandi seperti sikat gigi dan handuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum dinas, ingat bawa perlengkapan mandi seperti sikat gigi dan handuk.",
        audioToSpeak = "出差前记得带上牙刷毛巾等洗漱用品。"
    ),
    Exercise(
        id = "u258_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这瓶 牛奶 标注 着低 脂肪 很 适合 减脂期",
        targetPinyin = "Zhèpíng niúnǎi biāozhù zhedī zhīfáng hěn shìhé jiǎnzhīqī",
        targetTranslation = "Susu botol ini berlabel rendah lemak, sangat cocok saat diet.",
        options = listOf(
            "Susu botol ini berlabel rendah lemak, sangat cocok saat diet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Susu botol ini berlabel rendah lemak, sangat cocok saat diet.",
        audioToSpeak = "这瓶牛奶标注着低脂肪很适合减脂期。"
    ),
    Exercise(
        id = "u258_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出差前 记得 带上 牙刷 毛巾 等 洗漱 用品",
        targetPinyin = "Chūchāiqián jìde dàishàng yáshuā máojīn děng xǐshù yòngpǐn",
        targetTranslation = "Sebelum dinas, ingat bawa perlengkapan mandi seperti sikat gigi dan handuk.",
        sentenceWithBlank = "Arti dari 「洗漱」 adalah ________.",
        options = listOf("seni lukis", "komik", "cuci muka dan gosok gigi", "kaligrafi dan lukisan"),
        correctAnswer = "cuci muka dan gosok gigi",
        audioToSpeak = "出差前记得带上牙刷毛巾等洗漱用品。"
    ),
    Exercise(
        id = "u258_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum dinas, ingat bawa perlengkapan mandi seperti sikat gigi dan handuk.",
        targetHanzi = "出差前 记得 带上 牙刷 毛巾 等 洗漱 用品",
        targetPinyin = "Chūchāiqián jìde dàishàng yáshuā máojīn děng xǐshù yòngpǐn",
        wordChips = listOf("毛巾:máojīn", "出差前:Chūchāiqián", "洗漱:xǐshù", "牙刷:yáshuā", "用品:yòngpǐn", "等:děng", "带上:dàishàng", "记得:jìde"),
        correctAnswer = "出差前,记得,带上,牙刷,毛巾,等,洗漱,用品",
        illustrationRes = 0,
        audioToSpeak = "出差前记得带上牙刷毛巾等洗漱用品。"
    ),
    Exercise(
        id = "u258_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Susu botol ini berlabel rendah lemak, sangat cocok saat diet.",
        targetHanzi = "这瓶 牛奶 标注 着低 脂肪 很 适合 减脂期",
        targetPinyin = "Zhèpíng niúnǎi biāozhù zhedī zhīfáng hěn shìhé jiǎnzhīqī",
        wordChips = listOf("脂肪:zhīfáng", "减脂期:jiǎnzhīqī", "牛奶:niúnǎi", "标注:biāozhù", "很:hěn", "着低:zhedī", "这瓶:Zhèpíng", "适合:shìhé"),
        correctAnswer = "这瓶,牛奶,标注,着低,脂肪,很,适合,减脂期",
        audioToSpeak = "这瓶牛奶标注着低脂肪很适合减脂期。"
    )
)
