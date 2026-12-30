package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 239 - Stage 2: Hasil Produksi, Menunjukkan & Laporan
 * Kosakata: 产出 (chǎnchū), 出示 (chūshì), 汇报 (huìbào)
 */

val bab239Stage2Part1Exercises = listOf(
    Exercise(
        id = "u239_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "进站时请主动出示您的身份证",
        targetPinyin = "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng",
        targetTranslation = "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.",
        dialogueSpeakerText = "周五下午我要向经理汇报进度",
        dialogueSpeakerPinyin = "Zhōuwǔ xiàwǔ wǒ yào xiàng jīnglǐ huìbào jìndù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时:shí", "请:qǐng", "身份证:shēnfènzhèng", "进站:Jìnzhàn", "出示:chūshì", "主动:zhǔdòng", "您的:nínde"),
        correctAnswer = "进站,时,请,主动,出示,您的,身份证",
        audioToSpeak = "进站时请主动出示您的身份证。"
    ),
    Exercise(
        id = "u239_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周五下午我要向经理汇报进度",
        targetPinyin = "Zhōuwǔ xiàwǔ wǒ yào xiàng jīnglǐ huìbào jìndù",
        targetTranslation = "Jumat sore saya harus melaporkan progres kepada manajer.",
        dialogueSpeakerText = "进站时请主动出示您的身份证",
        dialogueSpeakerPinyin = "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("周五:Zhōuwǔ", "下午:xiàwǔ", "进度:jìndù", "经理:jīnglǐ", "汇报:huìbào", "向:xiàng", "要:yào", "我:wǒ"),
        correctAnswer = "周五,下午,我,要,向,经理,汇报,进度",
        audioToSpeak = "周五下午我要向经理汇报进度。"
    ),
    Exercise(
        id = "u239_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "进站时请主动出示您的身份证",
        targetPinyin = "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng",
        targetTranslation = "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.",
        sentenceWithBlank = "____ 时 请 主动 出示 您的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("进站:Jìnzhàn", "身份证:shēnfènzhèng", "时:shí", "请:qǐng"),
        correctAnswer = "进站,身份证",
        audioToSpeak = "进站时请主动出示您的身份证。"
    ),
    Exercise(
        id = "u239_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周五下午我要向经理汇报进度",
        targetPinyin = "Zhōuwǔ xiàwǔ wǒ yào xiàng jīnglǐ huìbào jìndù",
        targetTranslation = "Jumat sore saya harus melaporkan progres kepada manajer.",
        sentenceWithBlank = "____ 下午 我 要 向 经理 汇报 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周五:Zhōuwǔ", "进度:jìndù", "下午:xiàwǔ", "经理:jīnglǐ"),
        correctAnswer = "周五,进度",
        audioToSpeak = "周五下午我要向经理汇报进度。"
    ),
    Exercise(
        id = "u239_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产出",
        targetPinyin = "chǎnchū",
        targetTranslation = "hasil produksi / output",
        correctAnswer = "hasil produksi / output",
        audioToSpeak = "产出",
        pictureOptions = listOf(
            PictureOption("u239_s2_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u239_s2_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u239_s2_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u239_s2_p1_p1_1", "hasil produksi / output", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u239_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出示",
        targetPinyin = "chūshì",
        targetTranslation = "menunjukkan",
        correctAnswer = "menunjukkan",
        audioToSpeak = "出示",
        pictureOptions = listOf(
            PictureOption("u239_s2_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u239_s2_p1_p2_1", "menunjukkan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u239_s2_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u239_s2_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u239_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s2_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u239_s2_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u239_s2_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u239_s2_p1_q3_pc1_opt2", "perdagangan", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u239_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s2_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u239_s2_p1_q3_pc2_opt3", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s2_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u239_s2_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u239_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s2_p1_q3_1", "产出", "chǎnchū", "hasil produksi / output"),
            MatchPairItem("u239_s2_p1_q3_2", "出示", "chūshì", "menunjukkan"),
            MatchPairItem("u239_s2_p1_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s2_p1_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hasil produksi / output",
        sentenceWithBlank = "产出 (________)",
        targetHanzi = "产出",
        targetPinyin = "chǎnchū",
        correctAnswer = "chanchu",
        keyboardKeys = listOf("c", "h", "a", "n", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "产出"
    ),
    Exercise(
        id = "u239_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunjukkan",
        sentenceWithBlank = "出示 (________)",
        targetHanzi = "出示",
        targetPinyin = "chūshì",
        correctAnswer = "chushi",
        keyboardKeys = listOf("c", "h", "u", "s", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "出示"
    ),
    Exercise(
        id = "u239_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进站 时 请 主动 出示 您的 身份证",
        targetPinyin = "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng",
        targetTranslation = "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.",
        options = listOf(
            "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.",
        audioToSpeak = "进站时请主动出示您的身份证。"
    ),
    Exercise(
        id = "u239_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周五 下午 我 要 向 经理 汇报 进度",
        targetPinyin = "Zhōuwǔ xiàwǔ wǒ yào xiàng jīnglǐ huìbào jìndù",
        targetTranslation = "Jumat sore saya harus melaporkan progres kepada manajer.",
        options = listOf(
            "Jumat sore saya harus melaporkan progres kepada manajer.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jumat sore saya harus melaporkan progres kepada manajer.",
        audioToSpeak = "周五下午我要向经理汇报进度。"
    ),
    Exercise(
        id = "u239_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "进站 时 请 主动 出示 您的 身份证",
        targetPinyin = "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng",
        targetTranslation = "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.",
        sentenceWithBlank = "Arti dari 「产出」 adalah ________.",
        options = listOf("hasil produksi", "pengeluaran", "merek dagang", "perdagangan"),
        correctAnswer = "hasil produksi",
        audioToSpeak = "进站时请主动出示您的身份证。"
    ),
    Exercise(
        id = "u239_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.",
        targetHanzi = "进站 时 请 主动 出示 您的 身份证",
        targetPinyin = "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng",
        wordChips = listOf("时:shí", "请:qǐng", "身份证:shēnfènzhèng", "进站:Jìnzhàn", "出示:chūshì", "主动:zhǔdòng", "您的:nínde"),
        correctAnswer = "进站,时,请,主动,出示,您的,身份证",
        illustrationRes = 0,
        audioToSpeak = "进站时请主动出示您的身份证。"
    ),
    Exercise(
        id = "u239_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jumat sore saya harus melaporkan progres kepada manajer.",
        targetHanzi = "周五 下午 我 要 向 经理 汇报 进度",
        targetPinyin = "Zhōuwǔ xiàwǔ wǒ yào xiàng jīnglǐ huìbào jìndù",
        wordChips = listOf("周五:Zhōuwǔ", "下午:xiàwǔ", "进度:jìndù", "经理:jīnglǐ", "汇报:huìbào", "向:xiàng", "要:yào", "我:wǒ"),
        correctAnswer = "周五,下午,我,要,向,经理,汇报,进度",
        audioToSpeak = "周五下午我要向经理汇报进度。"
    )
)

val bab239Stage2Part2Exercises = listOf(
    Exercise(
        id = "u239_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出示",
        targetPinyin = "chūshì",
        targetTranslation = "menunjukkan",
        correctAnswer = "menunjukkan",
        audioToSpeak = "出示",
        pictureOptions = listOf(
            PictureOption("u239_s2_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u239_s2_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u239_s2_p2_p1_1", "menunjukkan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u239_s2_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u239_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汇报",
        targetPinyin = "huìbào",
        targetTranslation = "melaporkan",
        correctAnswer = "melaporkan",
        audioToSpeak = "汇报",
        pictureOptions = listOf(
            PictureOption("u239_s2_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u239_s2_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u239_s2_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u239_s2_p2_p2_1", "melaporkan", "", R.drawable.art_gram_podium, true)
        )
    ),
    Exercise(
        id = "u239_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s2_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u239_s2_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u239_s2_p2_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u239_s2_p2_q3_pc1_opt4", "perdagangan", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u239_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s2_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u239_s2_p2_q3_pc2_opt3", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s2_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u239_s2_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u239_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s2_p2_q3_1", "出示", "chūshì", "menunjukkan"),
            MatchPairItem("u239_s2_p2_q3_2", "汇报", "huìbào", "melaporkan"),
            MatchPairItem("u239_s2_p2_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s2_p2_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunjukkan",
        sentenceWithBlank = "出示 (________)",
        targetHanzi = "出示",
        targetPinyin = "chūshì",
        correctAnswer = "chushi",
        keyboardKeys = listOf("c", "h", "u", "s", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "出示"
    ),
    Exercise(
        id = "u239_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melaporkan",
        sentenceWithBlank = "汇报 (________)",
        targetHanzi = "汇报",
        targetPinyin = "huìbào",
        correctAnswer = "huibao",
        keyboardKeys = listOf("h", "u", "i", "b", "a", "o", "e", "d", "g", "j", "l", "m"),
        audioToSpeak = "汇报"
    ),
    Exercise(
        id = "u239_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "提高 效率 后 工厂 的 产出 增加了",
        targetPinyin = "Tígāo xiàolǜ hòu gōngchǎng de chǎnchū zēngjiāle",
        targetTranslation = "Setelah efisiensi meningkat, hasil produksi pabrik bertambah.",
        options = listOf(
            "Setelah efisiensi meningkat, hasil produksi pabrik bertambah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah efisiensi meningkat, hasil produksi pabrik bertambah.",
        audioToSpeak = "提高效率后工厂的产出增加了。"
    ),
    Exercise(
        id = "u239_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "结账 时 请 出示 会员卡 积分",
        targetPinyin = "Jiézhàng shí qǐng chūshì huìyuánkǎ jīfēn",
        targetTranslation = "Saat membayar di kasir, silakan tunjukkan kartu anggota untuk poin.",
        options = listOf(
            "Saat membayar di kasir, silakan tunjukkan kartu anggota untuk poin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat membayar di kasir, silakan tunjukkan kartu anggota untuk poin.",
        audioToSpeak = "结账时请出示会员卡积分。"
    ),
    Exercise(
        id = "u239_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "提高 效率 后 工厂 的 产出 增加了",
        targetPinyin = "Tígāo xiàolǜ hòu gōngchǎng de chǎnchū zēngjiāle",
        targetTranslation = "Setelah efisiensi meningkat, hasil produksi pabrik bertambah.",
        sentenceWithBlank = "Arti dari 「出示」 adalah ________.",
        options = listOf("menunjukkan", "pengeluaran", "merek dagang", "perdagangan"),
        correctAnswer = "menunjukkan",
        audioToSpeak = "提高效率后工厂的产出增加了。"
    ),
    Exercise(
        id = "u239_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah efisiensi meningkat, hasil produksi pabrik bertambah.",
        targetHanzi = "提高 效率 后 工厂 的 产出 增加了",
        targetPinyin = "Tígāo xiàolǜ hòu gōngchǎng de chǎnchū zēngjiāle",
        wordChips = listOf("产出:chǎnchū", "后:hòu", "提高:Tígāo", "效率:xiàolǜ", "工厂:gōngchǎng", "增加了:zēngjiāle", "的:de"),
        correctAnswer = "提高,效率,后,工厂,的,产出,增加了",
        illustrationRes = 0,
        audioToSpeak = "提高效率后工厂的产出增加了。"
    ),
    Exercise(
        id = "u239_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat membayar di kasir, silakan tunjukkan kartu anggota untuk poin.",
        targetHanzi = "结账 时 请 出示 会员卡 积分",
        targetPinyin = "Jiézhàng shí qǐng chūshì huìyuánkǎ jīfēn",
        wordChips = listOf("结账:Jiézhàng", "时:shí", "积分:jīfēn", "会员卡:huìyuánkǎ", "请:qǐng", "出示:chūshì"),
        correctAnswer = "结账,时,请,出示,会员卡,积分",
        audioToSpeak = "结账时请出示会员卡积分。"
    )
)
