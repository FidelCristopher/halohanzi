package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 258 - Stage 1: Melukis, Komik & Kaligrafi
 * Kosakata: 绘画 (huìhuà), 漫画 (mànhuà), 书画 (shūhuà)
 */

val bab258Stage1Part1Exercises = listOf(
    Exercise(
        id = "u258_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹从小就展现出极高的绘画天赋",
        targetPinyin = "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù",
        targetTranslation = "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.",
        dialogueSpeakerText = "我书架上收藏了很多经典漫画书",
        dialogueSpeakerPinyin = "Wǒshūjià shàng shōucáng le hěnduō jīngdiǎn mànhuà shū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妹妹:Mèimei", "就:jiù", "极高的:jígāode", "出:chū", "从小:cóngxiǎo", "天赋:tiānfù", "展现:zhǎnxiàn", "绘画:huìhuà"),
        correctAnswer = "妹妹,从小,就,展现,出,极高的,绘画,天赋",
        audioToSpeak = "妹妹从小就展现出极高的绘画天赋。"
    ),
    Exercise(
        id = "u258_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我书架上收藏了很多经典漫画书",
        targetPinyin = "Wǒshūjià shàng shōucáng le hěnduō jīngdiǎn mànhuà shū",
        targetTranslation = "Di rak buku saya tersimpan banyak koleksi buku komik klasik.",
        dialogueSpeakerText = "妹妹从小就展现出极高的绘画天赋",
        dialogueSpeakerPinyin = "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("收藏:shōucáng", "书:shū", "上:shàng", "很多:hěnduō", "经典:jīngdiǎn", "了:le", "漫画:mànhuà", "我书架:Wǒshūjià"),
        correctAnswer = "我书架,上,收藏,了,很多,经典,漫画,书",
        audioToSpeak = "我书架上收藏了很多经典漫画书。"
    ),
    Exercise(
        id = "u258_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹从小就展现出极高的绘画天赋",
        targetPinyin = "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù",
        targetTranslation = "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.",
        sentenceWithBlank = "____ 从小 就 展现 出 极高的 绘画 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "天赋:tiānfù", "就:jiù", "极高的:jígāode"),
        correctAnswer = "妹妹,天赋",
        audioToSpeak = "妹妹从小就展现出极高的绘画天赋。"
    ),
    Exercise(
        id = "u258_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我书架上收藏了很多经典漫画书",
        targetPinyin = "Wǒshūjià shàng shōucáng le hěnduō jīngdiǎn mànhuà shū",
        targetTranslation = "Di rak buku saya tersimpan banyak koleksi buku komik klasik.",
        sentenceWithBlank = "____ 上 收藏 了 很多 经典 漫画 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我书架:Wǒshūjià", "书:shū", "收藏:shōucáng", "上:shàng"),
        correctAnswer = "我书架,书",
        audioToSpeak = "我书架上收藏了很多经典漫画书。"
    ),
    Exercise(
        id = "u258_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s1_p1_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u258_s1_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u258_s1_p1_p1_4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u258_s1_p1_p1_1", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u258_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s1_p1_p2_1", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s1_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u258_s1_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s1_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u258_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书画",
        targetPinyin = "shūhuà",
        targetTranslation = "kaligrafi dan lukisan",
        correctAnswer = "kaligrafi dan lukisan",
        audioToSpeak = "书画",
        pictureOptions = listOf(
            PictureOption("u258_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u258_s1_p1_q3_pc1_opt4", "kaligrafi dan lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s1_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u258_s1_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u258_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创意",
        targetPinyin = "chuàngyì",
        targetTranslation = "kreativitas / ide kreatif",
        correctAnswer = "kreativitas / ide kreatif",
        audioToSpeak = "创意",
        pictureOptions = listOf(
            PictureOption("u258_s1_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u258_s1_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u258_s1_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u258_s1_p1_q3_pc2_opt4", "kreativitas / ide kreatif", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u258_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s1_p1_q3_1", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s1_p1_q3_2", "漫画", "mànhuà", "komik / kartun"),
            MatchPairItem("u258_s1_p1_q3_3", "书画", "shūhuà", "kaligrafi dan lukisan"),
            MatchPairItem("u258_s1_p1_q3_4", "创意", "chuàngyì", "kreativitas / ide kreatif")
        )
    ),
    Exercise(
        id = "u258_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seni lukis / melukis",
        sentenceWithBlank = "绘画 (________)",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        correctAnswer = "huihua",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "绘画"
    ),
    Exercise(
        id = "u258_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komik / kartun",
        sentenceWithBlank = "漫画 (________)",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        correctAnswer = "manhua",
        keyboardKeys = listOf("m", "a", "n", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "漫画"
    ),
    Exercise(
        id = "u258_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 从小 就 展现 出 极高的 绘画 天赋",
        targetPinyin = "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù",
        targetTranslation = "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.",
        options = listOf(
            "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.",
        audioToSpeak = "妹妹从小就展现出极高的绘画天赋。"
    ),
    Exercise(
        id = "u258_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我书架 上 收藏 了 很多 经典 漫画 书",
        targetPinyin = "Wǒshūjià shàng shōucáng le hěnduō jīngdiǎn mànhuà shū",
        targetTranslation = "Di rak buku saya tersimpan banyak koleksi buku komik klasik.",
        options = listOf(
            "Di rak buku saya tersimpan banyak koleksi buku komik klasik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di rak buku saya tersimpan banyak koleksi buku komik klasik.",
        audioToSpeak = "我书架上收藏了很多经典漫画书。"
    ),
    Exercise(
        id = "u258_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹 从小 就 展现 出 极高的 绘画 天赋",
        targetPinyin = "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù",
        targetTranslation = "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.",
        sentenceWithBlank = "Arti dari 「绘画」 adalah ________.",
        options = listOf("kreativitas", "komik", "seni lukis", "kaligrafi dan lukisan"),
        correctAnswer = "seni lukis",
        audioToSpeak = "妹妹从小就展现出极高的绘画天赋。"
    ),
    Exercise(
        id = "u258_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.",
        targetHanzi = "妹妹 从小 就 展现 出 极高的 绘画 天赋",
        targetPinyin = "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù",
        wordChips = listOf("妹妹:Mèimei", "就:jiù", "极高的:jígāode", "出:chū", "从小:cóngxiǎo", "天赋:tiānfù", "展现:zhǎnxiàn", "绘画:huìhuà"),
        correctAnswer = "妹妹,从小,就,展现,出,极高的,绘画,天赋",
        illustrationRes = 0,
        audioToSpeak = "妹妹从小就展现出极高的绘画天赋。"
    ),
    Exercise(
        id = "u258_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di rak buku saya tersimpan banyak koleksi buku komik klasik.",
        targetHanzi = "我书架 上 收藏 了 很多 经典 漫画 书",
        targetPinyin = "Wǒshūjià shàng shōucáng le hěnduō jīngdiǎn mànhuà shū",
        wordChips = listOf("收藏:shōucáng", "书:shū", "上:shàng", "很多:hěnduō", "经典:jīngdiǎn", "了:le", "漫画:mànhuà", "我书架:Wǒshūjià"),
        correctAnswer = "我书架,上,收藏,了,很多,经典,漫画,书",
        audioToSpeak = "我书架上收藏了很多经典漫画书。"
    )
)

val bab258Stage1Part2Exercises = listOf(
    Exercise(
        id = "u258_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s1_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u258_s1_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s1_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u258_s1_p2_p1_1", "komik / kartun", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u258_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书画",
        targetPinyin = "shūhuà",
        targetTranslation = "kaligrafi dan lukisan",
        correctAnswer = "kaligrafi dan lukisan",
        audioToSpeak = "书画",
        pictureOptions = listOf(
            PictureOption("u258_s1_p2_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u258_s1_p2_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u258_s1_p2_p2_1", "kaligrafi dan lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s1_p2_p2_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u258_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u258_s1_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u258_s1_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u258_s1_p2_q3_pc1_opt2", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u258_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创意",
        targetPinyin = "chuàngyì",
        targetTranslation = "kreativitas / ide kreatif",
        correctAnswer = "kreativitas / ide kreatif",
        audioToSpeak = "创意",
        pictureOptions = listOf(
            PictureOption("u258_s1_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u258_s1_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s1_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u258_s1_p2_q3_pc2_opt2", "kreativitas / ide kreatif", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u258_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s1_p2_q3_1", "漫画", "mànhuà", "komik / kartun"),
            MatchPairItem("u258_s1_p2_q3_2", "书画", "shūhuà", "kaligrafi dan lukisan"),
            MatchPairItem("u258_s1_p2_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s1_p2_q3_4", "创意", "chuàngyì", "kreativitas / ide kreatif")
        )
    ),
    Exercise(
        id = "u258_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komik / kartun",
        sentenceWithBlank = "漫画 (________)",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        correctAnswer = "manhua",
        keyboardKeys = listOf("m", "a", "n", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "漫画"
    ),
    Exercise(
        id = "u258_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaligrafi dan lukisan",
        sentenceWithBlank = "书画 (________)",
        targetHanzi = "书画",
        targetPinyin = "shūhuà",
        correctAnswer = "shuhua",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "书画"
    ),
    Exercise(
        id = "u258_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 博物馆 举办 了 传统 书画 艺术展",
        targetPinyin = "Zhōumò bówùguǎn jǔbàn le chuántǒng shūhuà yìshùzhǎn",
        targetTranslation = "Akhir pekan museum mengadakan pameran seni kaligrafi dan lukisan tradisional.",
        options = listOf(
            "Akhir pekan museum mengadakan pameran seni kaligrafi dan lukisan tradisional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan museum mengadakan pameran seni kaligrafi dan lukisan tradisional.",
        audioToSpeak = "周末博物馆举办了传统书画艺术展。"
    ),
    Exercise(
        id = "u258_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 报了 一个 零基础 油画 绘画班",
        targetPinyin = "Zhōumò wǒ bàole yígè língjīchǔ yóuhuà huìhuàbān",
        targetTranslation = "Akhir pekan saya mendaftar kelas melukis cat minyak untuk pemula.",
        options = listOf(
            "Akhir pekan saya mendaftar kelas melukis cat minyak untuk pemula.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya mendaftar kelas melukis cat minyak untuk pemula.",
        audioToSpeak = "周末我报了一个零基础油画绘画班。"
    ),
    Exercise(
        id = "u258_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 博物馆 举办 了 传统 书画 艺术展",
        targetPinyin = "Zhōumò bówùguǎn jǔbàn le chuántǒng shūhuà yìshùzhǎn",
        targetTranslation = "Akhir pekan museum mengadakan pameran seni kaligrafi dan lukisan tradisional.",
        sentenceWithBlank = "Arti dari 「漫画」 adalah ________.",
        options = listOf("komik", "kaligrafi dan lukisan", "kreativitas", "seni lukis"),
        correctAnswer = "komik",
        audioToSpeak = "周末博物馆举办了传统书画艺术展。"
    ),
    Exercise(
        id = "u258_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan museum mengadakan pameran seni kaligrafi dan lukisan tradisional.",
        targetHanzi = "周末 博物馆 举办 了 传统 书画 艺术展",
        targetPinyin = "Zhōumò bówùguǎn jǔbàn le chuántǒng shūhuà yìshùzhǎn",
        wordChips = listOf("书画:shūhuà", "博物馆:bówùguǎn", "周末:Zhōumò", "了:le", "传统:chuántǒng", "艺术展:yìshùzhǎn", "举办:jǔbàn"),
        correctAnswer = "周末,博物馆,举办,了,传统,书画,艺术展",
        illustrationRes = 0,
        audioToSpeak = "周末博物馆举办了传统书画艺术展。"
    ),
    Exercise(
        id = "u258_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya mendaftar kelas melukis cat minyak untuk pemula.",
        targetHanzi = "周末 我 报了 一个 零基础 油画 绘画班",
        targetPinyin = "Zhōumò wǒ bàole yígè língjīchǔ yóuhuà huìhuàbān",
        wordChips = listOf("周末:Zhōumò", "油画:yóuhuà", "零基础:língjīchǔ", "我:wǒ", "报了:bàole", "绘画班:huìhuàbān", "一个:yígè"),
        correctAnswer = "周末,我,报了,一个,零基础,油画,绘画班",
        audioToSpeak = "周末我报了一个零基础油画绘画班。"
    )
)
