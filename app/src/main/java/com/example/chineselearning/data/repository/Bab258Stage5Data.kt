package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 258 - Stage 5: Buku-Buku, Suka Belajar & Saat Ini
 * Kosakata: 书籍 (shūjí), 好学 (hàoxué), 此刻 (cǐkè)
 */

val bab258Stage5Part1Exercises = listOf(
    Exercise(
        id = "u258_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "阅读优秀书籍可以让内心更加充实",
        targetPinyin = "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí",
        targetTranslation = "Membaca buku-buku bermutu dapat membuat batin lebih kaya.",
        dialogueSpeakerText = "弟弟非常好学遇到不懂的总爱提问",
        dialogueSpeakerPinyin = "Dìdi fēicháng hàoxué yùdào bùdǒngde zǒng ài tíwèn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("充实:chōngshí", "可以:kěyǐ", "让:ràng", "内心:nèixīn", "书籍:shūjí", "优秀:yōuxiù", "更加:gèngjiā", "阅读:Yuèdú"),
        correctAnswer = "阅读,优秀,书籍,可以,让,内心,更加,充实",
        audioToSpeak = "阅读优秀书籍可以让内心更加充实。"
    ),
    Exercise(
        id = "u258_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟非常好学遇到不懂的总爱提问",
        targetPinyin = "Dìdi fēicháng hàoxué yùdào bùdǒngde zǒng ài tíwèn",
        targetTranslation = "Adik sangat gemar belajar, kalau tidak paham selalu rajin bertanya.",
        dialogueSpeakerText = "阅读优秀书籍可以让内心更加充实",
        dialogueSpeakerPinyin = "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("弟弟:Dìdi", "总:zǒng", "非常:fēicháng", "不懂的:bùdǒngde", "遇到:yùdào", "好学:hàoxué", "提问:tíwèn", "爱:ài"),
        correctAnswer = "弟弟,非常,好学,遇到,不懂的,总,爱,提问",
        audioToSpeak = "弟弟非常好学遇到不懂的总爱提问。"
    ),
    Exercise(
        id = "u258_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "阅读优秀书籍可以让内心更加充实",
        targetPinyin = "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí",
        targetTranslation = "Membaca buku-buku bermutu dapat membuat batin lebih kaya.",
        sentenceWithBlank = "____ 优秀 书籍 可以 让 内心 更加 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("阅读:Yuèdú", "充实:chōngshí", "可以:kěyǐ", "让:ràng"),
        correctAnswer = "阅读,充实",
        audioToSpeak = "阅读优秀书籍可以让内心更加充实。"
    ),
    Exercise(
        id = "u258_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟非常好学遇到不懂的总爱提问",
        targetPinyin = "Dìdi fēicháng hàoxué yùdào bùdǒngde zǒng ài tíwèn",
        targetTranslation = "Adik sangat gemar belajar, kalau tidak paham selalu rajin bertanya.",
        sentenceWithBlank = "____ 非常 好学 遇到 不懂的 总 爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "提问:tíwèn", "总:zǒng", "非常:fēicháng"),
        correctAnswer = "弟弟,提问",
        audioToSpeak = "弟弟非常好学遇到不懂的总爱提问。"
    ),
    Exercise(
        id = "u258_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书籍",
        targetPinyin = "shūjí",
        targetTranslation = "buku-buku",
        correctAnswer = "buku-buku",
        audioToSpeak = "书籍",
        pictureOptions = listOf(
            PictureOption("u258_s5_p1_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u258_s5_p1_p1_1", "buku-buku", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u258_s5_p1_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u258_s5_p1_p1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u258_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好学",
        targetPinyin = "hàoxué",
        targetTranslation = "gemar belajar",
        correctAnswer = "gemar belajar",
        audioToSpeak = "好学",
        pictureOptions = listOf(
            PictureOption("u258_s5_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u258_s5_p1_p2_1", "gemar belajar", "", R.drawable.art_emotion_like, true),
            PictureOption("u258_s5_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u258_s5_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u258_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s5_p1_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u258_s5_p1_q3_pc1_opt3", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s5_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u258_s5_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u258_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s5_p1_q3_pc2_opt1", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s5_p1_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u258_s5_p1_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u258_s5_p1_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u258_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s5_p1_q3_1", "书籍", "shūjí", "buku-buku"),
            MatchPairItem("u258_s5_p1_q3_2", "好学", "hàoxué", "gemar belajar"),
            MatchPairItem("u258_s5_p1_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s5_p1_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku-buku",
        sentenceWithBlank = "书籍 (________)",
        targetHanzi = "书籍",
        targetPinyin = "shūjí",
        correctAnswer = "shuji",
        keyboardKeys = listOf("s", "h", "u", "j", "i", "a", "e", "o", "b", "d", "g", "l"),
        audioToSpeak = "书籍"
    ),
    Exercise(
        id = "u258_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gemar belajar",
        sentenceWithBlank = "好学 (________)",
        targetHanzi = "好学",
        targetPinyin = "hàoxué",
        correctAnswer = "haoxue",
        keyboardKeys = listOf("h", "a", "o", "x", "u", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "好学"
    ),
    Exercise(
        id = "u258_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阅读 优秀 书籍 可以 让 内心 更加 充实",
        targetPinyin = "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí",
        targetTranslation = "Membaca buku-buku bermutu dapat membuat batin lebih kaya.",
        options = listOf(
            "Membaca buku-buku bermutu dapat membuat batin lebih kaya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membaca buku-buku bermutu dapat membuat batin lebih kaya.",
        audioToSpeak = "阅读优秀书籍可以让内心更加充实。"
    ),
    Exercise(
        id = "u258_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 非常 好学 遇到 不懂的 总 爱 提问",
        targetPinyin = "Dìdi fēicháng hàoxué yùdào bùdǒngde zǒng ài tíwèn",
        targetTranslation = "Adik sangat gemar belajar, kalau tidak paham selalu rajin bertanya.",
        options = listOf(
            "Adik sangat gemar belajar, kalau tidak paham selalu rajin bertanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik sangat gemar belajar, kalau tidak paham selalu rajin bertanya.",
        audioToSpeak = "弟弟非常好学遇到不懂的总爱提问。"
    ),
    Exercise(
        id = "u258_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "阅读 优秀 书籍 可以 让 内心 更加 充实",
        targetPinyin = "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí",
        targetTranslation = "Membaca buku-buku bermutu dapat membuat batin lebih kaya.",
        sentenceWithBlank = "Membaca ________ bermutu dapat membuat batin lebih kaya.",
        options = listOf("seni lukis", "kaligrafi dan lukisan", "komik", "buku-buku"),
        correctAnswer = "buku-buku",
        audioToSpeak = "阅读优秀书籍可以让内心更加充实。"
    ),
    Exercise(
        id = "u258_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca buku-buku bermutu dapat membuat batin lebih kaya.",
        targetHanzi = "阅读 优秀 书籍 可以 让 内心 更加 充实",
        targetPinyin = "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí",
        wordChips = listOf("充实:chōngshí", "可以:kěyǐ", "让:ràng", "内心:nèixīn", "书籍:shūjí", "优秀:yōuxiù", "更加:gèngjiā", "阅读:Yuèdú"),
        correctAnswer = "阅读,优秀,书籍,可以,让,内心,更加,充实",
        illustrationRes = 0,
        audioToSpeak = "阅读优秀书籍可以让内心更加充实。"
    ),
    Exercise(
        id = "u258_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik sangat gemar belajar, kalau tidak paham selalu rajin bertanya.",
        targetHanzi = "弟弟 非常 好学 遇到 不懂的 总 爱 提问",
        targetPinyin = "Dìdi fēicháng hàoxué yùdào bùdǒngde zǒng ài tíwèn",
        wordChips = listOf("弟弟:Dìdi", "总:zǒng", "非常:fēicháng", "不懂的:bùdǒngde", "遇到:yùdào", "好学:hàoxué", "提问:tíwèn", "爱:ài"),
        correctAnswer = "弟弟,非常,好学,遇到,不懂的,总,爱,提问",
        audioToSpeak = "弟弟非常好学遇到不懂的总爱提问。"
    )
)

val bab258Stage5Part2Exercises = listOf(
    Exercise(
        id = "u258_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好学",
        targetPinyin = "hàoxué",
        targetTranslation = "gemar belajar",
        correctAnswer = "gemar belajar",
        audioToSpeak = "好学",
        pictureOptions = listOf(
            PictureOption("u258_s5_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u258_s5_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u258_s5_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u258_s5_p2_p1_1", "gemar belajar", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u258_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此刻",
        targetPinyin = "cǐkè",
        targetTranslation = "saat ini juga",
        correctAnswer = "saat ini juga",
        audioToSpeak = "此刻",
        pictureOptions = listOf(
            PictureOption("u258_s5_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u258_s5_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u258_s5_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u258_s5_p2_p2_1", "saat ini juga", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u258_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s5_p2_q3_pc1_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u258_s5_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u258_s5_p2_q3_pc1_opt3", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s5_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u258_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s5_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u258_s5_p2_q3_pc2_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u258_s5_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u258_s5_p2_q3_pc2_opt1", "komik / kartun", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u258_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s5_p2_q3_1", "好学", "hàoxué", "gemar belajar"),
            MatchPairItem("u258_s5_p2_q3_2", "此刻", "cǐkè", "saat ini juga"),
            MatchPairItem("u258_s5_p2_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s5_p2_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gemar belajar",
        sentenceWithBlank = "好学 (________)",
        targetHanzi = "好学",
        targetPinyin = "hàoxué",
        correctAnswer = "haoxue",
        keyboardKeys = listOf("h", "a", "o", "x", "u", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "好学"
    ),
    Exercise(
        id = "u258_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat ini juga",
        sentenceWithBlank = "此刻 (________)",
        targetHanzi = "此刻",
        targetPinyin = "cǐkè",
        correctAnswer = "cike",
        keyboardKeys = listOf("c", "i", "k", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "此刻"
    ),
    Exercise(
        id = "u258_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "此刻 窗外 下着 小雨 室内 却 格外 温暖",
        targetPinyin = "Cǐkè chuāngwài xiàzhe xiǎoyǔ shìnèi què géwài wēnnuǎn",
        targetTranslation = "Saat ini di luar jendela turun hujan rintik, namun di dalam sangat hangat.",
        options = listOf(
            "Saat ini di luar jendela turun hujan rintik, namun di dalam sangat hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat ini di luar jendela turun hujan rintik, namun di dalam sangat hangat.",
        audioToSpeak = "此刻窗外下着小雨室内却格外温暖。"
    ),
    Exercise(
        id = "u258_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书店 里 分类 摆放 着 各种 专业 书籍",
        targetPinyin = "Shūdiàn lǐ fēnlèi bǎifàng zhe gèzhǒng zhuānyè shūjí",
        targetTranslation = "Di toko buku tertata rapi berbagai kategori buku keahlian.",
        options = listOf(
            "Di toko buku tertata rapi berbagai kategori buku keahlian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di toko buku tertata rapi berbagai kategori buku keahlian.",
        audioToSpeak = "书店里分类摆放着各种专业书籍。"
    ),
    Exercise(
        id = "u258_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "此刻 窗外 下着 小雨 室内 却 格外 温暖",
        targetPinyin = "Cǐkè chuāngwài xiàzhe xiǎoyǔ shìnèi què géwài wēnnuǎn",
        targetTranslation = "Saat ini di luar jendela turun hujan rintik, namun di dalam sangat hangat.",
        sentenceWithBlank = "Arti dari 「好学」 adalah ________.",
        options = listOf("gemar belajar", "komik", "kaligrafi dan lukisan", "seni lukis"),
        correctAnswer = "gemar belajar",
        audioToSpeak = "此刻窗外下着小雨室内却格外温暖。"
    ),
    Exercise(
        id = "u258_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat ini di luar jendela turun hujan rintik, namun di dalam sangat hangat.",
        targetHanzi = "此刻 窗外 下着 小雨 室内 却 格外 温暖",
        targetPinyin = "Cǐkè chuāngwài xiàzhe xiǎoyǔ shìnèi què géwài wēnnuǎn",
        wordChips = listOf("格外:géwài", "室内:shìnèi", "下着:xiàzhe", "却:què", "此刻:Cǐkè", "小雨:xiǎoyǔ", "温暖:wēnnuǎn", "窗外:chuāngwài"),
        correctAnswer = "此刻,窗外,下着,小雨,室内,却,格外,温暖",
        illustrationRes = 0,
        audioToSpeak = "此刻窗外下着小雨室内却格外温暖。"
    ),
    Exercise(
        id = "u258_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di toko buku tertata rapi berbagai kategori buku keahlian.",
        targetHanzi = "书店 里 分类 摆放 着 各种 专业 书籍",
        targetPinyin = "Shūdiàn lǐ fēnlèi bǎifàng zhe gèzhǒng zhuānyè shūjí",
        wordChips = listOf("分类:fēnlèi", "着:zhe", "专业:zhuānyè", "书店:Shūdiàn", "各种:gèzhǒng", "摆放:bǎifàng", "里:lǐ", "书籍:shūjí"),
        correctAnswer = "书店,里,分类,摆放,着,各种,专业,书籍",
        audioToSpeak = "书店里分类摆放着各种专业书籍。"
    )
)
