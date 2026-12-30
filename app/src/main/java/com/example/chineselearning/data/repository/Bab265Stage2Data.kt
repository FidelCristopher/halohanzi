package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 265 - Stage 2: Beragam, Berpadu & Membaur
 * Kosakata: 多元 (duōyuán), 融合 (rónghé), 融入 (róngrù)
 */

val bab265Stage2Part1Exercises = listOf(
    Exercise(
        id = "u265_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座国际化都市拥有非常多元的饮食文化",
        targetPinyin = "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà",
        targetTranslation = "Kota internasional ini memiliki budaya kuliner yang sangat beragam.",
        dialogueSpeakerText = "这首音乐巧妙融合了传统民乐和流行元素",
        dialogueSpeakerPinyin = "Zhèshǒu yīnyuè qiǎomiào rónghéle chuántǒng mínyuèhé liúxíng yuánsù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "拥有:yōngyǒu", "多元的:duōyuánde", "文化:wénhuà", "都市:dūshì", "这座:Zhèzuò", "饮食:yǐnshí", "国际化:guójìhuà"),
        correctAnswer = "这座,国际化,都市,拥有,非常,多元的,饮食,文化",
        audioToSpeak = "这座国际化都市拥有非常多元的饮食文化。"
    ),
    Exercise(
        id = "u265_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首音乐巧妙融合了传统民乐和流行元素",
        targetPinyin = "Zhèshǒu yīnyuè qiǎomiào rónghéle chuántǒng mínyuèhé liúxíng yuánsù",
        targetTranslation = "Musik ini memadukan musik rakyat tradisional dan unsur pop dengan apik.",
        dialogueSpeakerText = "这座国际化都市拥有非常多元的饮食文化",
        dialogueSpeakerPinyin = "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("流行:liúxíng", "民乐和:mínyuèhé", "融合了:rónghéle", "元素:yuánsù", "巧妙:qiǎomiào", "传统:chuántǒng", "这首:Zhèshǒu", "音乐:yīnyuè"),
        correctAnswer = "这首,音乐,巧妙,融合了,传统,民乐和,流行,元素",
        audioToSpeak = "这首音乐巧妙融合了传统民乐和流行元素。"
    ),
    Exercise(
        id = "u265_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座国际化都市拥有非常多元的饮食文化",
        targetPinyin = "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà",
        targetTranslation = "Kota internasional ini memiliki budaya kuliner yang sangat beragam.",
        sentenceWithBlank = "____ 国际化 都市 拥有 非常 多元的 饮食 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "文化:wénhuà", "非常:fēicháng", "拥有:yōngyǒu"),
        correctAnswer = "这座,文化",
        audioToSpeak = "这座国际化都市拥有非常多元的饮食文化。"
    ),
    Exercise(
        id = "u265_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首音乐巧妙融合了传统民乐和流行元素",
        targetPinyin = "Zhèshǒu yīnyuè qiǎomiào rónghéle chuántǒng mínyuèhé liúxíng yuánsù",
        targetTranslation = "Musik ini memadukan musik rakyat tradisional dan unsur pop dengan apik.",
        sentenceWithBlank = "____ 音乐 巧妙 融合了 传统 民乐和 流行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这首:Zhèshǒu", "元素:yuánsù", "流行:liúxíng", "民乐和:mínyuèhé"),
        correctAnswer = "这首,元素",
        audioToSpeak = "这首音乐巧妙融合了传统民乐和流行元素。"
    ),
    Exercise(
        id = "u265_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多元",
        targetPinyin = "duōyuán",
        targetTranslation = "beragam / multikultural",
        correctAnswer = "beragam / multikultural",
        audioToSpeak = "多元",
        pictureOptions = listOf(
            PictureOption("u265_s2_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u265_s2_p1_p1_1", "beragam / multikultural", "", R.drawable.art_yuan_currency, true),
            PictureOption("u265_s2_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u265_s2_p1_p1_3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u265_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "融合",
        targetPinyin = "rónghé",
        targetTranslation = "berpadu / melebur",
        correctAnswer = "berpadu / melebur",
        audioToSpeak = "融合",
        pictureOptions = listOf(
            PictureOption("u265_s2_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u265_s2_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u265_s2_p1_p2_1", "berpadu / melebur", "", R.drawable.art_two_friends, true),
            PictureOption("u265_s2_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u265_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s2_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u265_s2_p1_q3_pc1_opt3", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s2_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u265_s2_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u265_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s2_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u265_s2_p1_q3_pc2_opt3", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s2_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u265_s2_p1_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u265_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s2_p1_q3_1", "多元", "duōyuán", "beragam / multikultural"),
            MatchPairItem("u265_s2_p1_q3_2", "融合", "rónghé", "berpadu / melebur"),
            MatchPairItem("u265_s2_p1_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s2_p1_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beragam / multikultural",
        sentenceWithBlank = "多元 (________)",
        targetHanzi = "多元",
        targetPinyin = "duōyuán",
        correctAnswer = "duoyuan",
        keyboardKeys = listOf("d", "u", "o", "y", "a", "n", "e", "i", "b", "g", "h", "j"),
        audioToSpeak = "多元"
    ),
    Exercise(
        id = "u265_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpadu / melebur",
        sentenceWithBlank = "融合 (________)",
        targetHanzi = "融合",
        targetPinyin = "rónghé",
        correctAnswer = "ronghe",
        keyboardKeys = listOf("r", "o", "n", "g", "h", "e", "a", "i", "u", "b", "d", "j"),
        audioToSpeak = "融合"
    ),
    Exercise(
        id = "u265_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 国际化 都市 拥有 非常 多元的 饮食 文化",
        targetPinyin = "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà",
        targetTranslation = "Kota internasional ini memiliki budaya kuliner yang sangat beragam.",
        options = listOf(
            "Kota internasional ini memiliki budaya kuliner yang sangat beragam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota internasional ini memiliki budaya kuliner yang sangat beragam.",
        audioToSpeak = "这座国际化都市拥有非常多元的饮食文化。"
    ),
    Exercise(
        id = "u265_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这首 音乐 巧妙 融合了 传统 民乐和 流行 元素",
        targetPinyin = "Zhèshǒu yīnyuè qiǎomiào rónghéle chuántǒng mínyuèhé liúxíng yuánsù",
        targetTranslation = "Musik ini memadukan musik rakyat tradisional dan unsur pop dengan apik.",
        options = listOf(
            "Musik ini memadukan musik rakyat tradisional dan unsur pop dengan apik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musik ini memadukan musik rakyat tradisional dan unsur pop dengan apik.",
        audioToSpeak = "这首音乐巧妙融合了传统民乐和流行元素。"
    ),
    Exercise(
        id = "u265_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这座 国际化 都市 拥有 非常 多元的 饮食 文化",
        targetPinyin = "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà",
        targetTranslation = "Kota internasional ini memiliki budaya kuliner yang sangat beragam.",
        sentenceWithBlank = "Kota internasional ini memiliki budaya kuliner yang sangat ________.",
        options = listOf("melestarikan & meneruskan", "belajar dari pengalaman lain", "mewarisi", "beragam"),
        correctAnswer = "beragam",
        audioToSpeak = "这座国际化都市拥有非常多元的饮食文化。"
    ),
    Exercise(
        id = "u265_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota internasional ini memiliki budaya kuliner yang sangat beragam.",
        targetHanzi = "这座 国际化 都市 拥有 非常 多元的 饮食 文化",
        targetPinyin = "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà",
        wordChips = listOf("非常:fēicháng", "拥有:yōngyǒu", "多元的:duōyuánde", "文化:wénhuà", "都市:dūshì", "这座:Zhèzuò", "饮食:yǐnshí", "国际化:guójìhuà"),
        correctAnswer = "这座,国际化,都市,拥有,非常,多元的,饮食,文化",
        illustrationRes = 0,
        audioToSpeak = "这座国际化都市拥有非常多元的饮食文化。"
    ),
    Exercise(
        id = "u265_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musik ini memadukan musik rakyat tradisional dan unsur pop dengan apik.",
        targetHanzi = "这首 音乐 巧妙 融合了 传统 民乐和 流行 元素",
        targetPinyin = "Zhèshǒu yīnyuè qiǎomiào rónghéle chuántǒng mínyuèhé liúxíng yuánsù",
        wordChips = listOf("流行:liúxíng", "民乐和:mínyuèhé", "融合了:rónghéle", "元素:yuánsù", "巧妙:qiǎomiào", "传统:chuántǒng", "这首:Zhèshǒu", "音乐:yīnyuè"),
        correctAnswer = "这首,音乐,巧妙,融合了,传统,民乐和,流行,元素",
        audioToSpeak = "这首音乐巧妙融合了传统民乐和流行元素。"
    )
)

val bab265Stage2Part2Exercises = listOf(
    Exercise(
        id = "u265_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "融合",
        targetPinyin = "rónghé",
        targetTranslation = "berpadu / melebur",
        correctAnswer = "berpadu / melebur",
        audioToSpeak = "融合",
        pictureOptions = listOf(
            PictureOption("u265_s2_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u265_s2_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u265_s2_p2_p1_1", "berpadu / melebur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u265_s2_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u265_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "融入",
        targetPinyin = "róngrù",
        targetTranslation = "berbaur / menyatu dengan",
        correctAnswer = "berbaur / menyatu dengan",
        audioToSpeak = "融入",
        pictureOptions = listOf(
            PictureOption("u265_s2_p2_p2_1", "berbaur / menyatu dengan", "", R.drawable.art_pos_in, true),
            PictureOption("u265_s2_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u265_s2_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u265_s2_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u265_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s2_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u265_s2_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u265_s2_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u265_s2_p2_q3_pc1_opt1", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u265_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s2_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u265_s2_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u265_s2_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u265_s2_p2_q3_pc2_opt2", "mewarisi", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u265_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s2_p2_q3_1", "融合", "rónghé", "berpadu / melebur"),
            MatchPairItem("u265_s2_p2_q3_2", "融入", "róngrù", "berbaur / menyatu dengan"),
            MatchPairItem("u265_s2_p2_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s2_p2_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpadu / melebur",
        sentenceWithBlank = "融合 (________)",
        targetHanzi = "融合",
        targetPinyin = "rónghé",
        correctAnswer = "ronghe",
        keyboardKeys = listOf("r", "o", "n", "g", "h", "e", "a", "i", "u", "b", "d", "j"),
        audioToSpeak = "融合"
    ),
    Exercise(
        id = "u265_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbaur / menyatu dengan",
        sentenceWithBlank = "融入 (________)",
        targetHanzi = "融入",
        targetPinyin = "róngrù",
        correctAnswer = "rongru",
        keyboardKeys = listOf("r", "o", "n", "g", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "融入"
    ),
    Exercise(
        id = "u265_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 性格 热情 很快就 融入 了 新 集体",
        targetPinyin = "Tā xìnggé rèqíng hěnkuàijiù róngrù le xīn jítǐ",
        targetTranslation = "Dia berkepribadian hangat sehingga cepat berbaur dengan tim baru.",
        options = listOf(
            "Dia berkepribadian hangat sehingga cepat berbaur dengan tim baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia berkepribadian hangat sehingga cepat berbaur dengan tim baru.",
        audioToSpeak = "他性格热情很快就融入了新集体。"
    ),
    Exercise(
        id = "u265_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国 留学时 积极 参加 社团 能 更快 融入",
        targetPinyin = "Chūguó liúxuéshí jījí cānjiā shètuán néng gèngkuài róngrù",
        targetTranslation = "Saat kuliah di luar negeri, aktif di klub membantu lebih cepat berbaur.",
        options = listOf(
            "Saat kuliah di luar negeri, aktif di klub membantu lebih cepat berbaur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat kuliah di luar negeri, aktif di klub membantu lebih cepat berbaur.",
        audioToSpeak = "出国留学时积极参加社团能更快融入。"
    ),
    Exercise(
        id = "u265_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 性格 热情 很快就 融入 了 新 集体",
        targetPinyin = "Tā xìnggé rèqíng hěnkuàijiù róngrù le xīn jítǐ",
        targetTranslation = "Dia berkepribadian hangat sehingga cepat berbaur dengan tim baru.",
        sentenceWithBlank = "Arti dari 「融合」 adalah ________.",
        options = listOf("belajar dari pengalaman lain", "mewarisi", "melestarikan & meneruskan", "berpadu"),
        correctAnswer = "berpadu",
        audioToSpeak = "他性格热情很快就融入了新集体。"
    ),
    Exercise(
        id = "u265_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berkepribadian hangat sehingga cepat berbaur dengan tim baru.",
        targetHanzi = "他 性格 热情 很快就 融入 了 新 集体",
        targetPinyin = "Tā xìnggé rèqíng hěnkuàijiù róngrù le xīn jítǐ",
        wordChips = listOf("了:le", "新:xīn", "热情:rèqíng", "很快就:hěnkuàijiù", "集体:jítǐ", "性格:xìnggé", "他:Tā", "融入:róngrù"),
        correctAnswer = "他,性格,热情,很快就,融入,了,新,集体",
        illustrationRes = 0,
        audioToSpeak = "他性格热情很快就融入了新集体。"
    ),
    Exercise(
        id = "u265_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat kuliah di luar negeri, aktif di klub membantu lebih cepat berbaur.",
        targetHanzi = "出国 留学时 积极 参加 社团 能 更快 融入",
        targetPinyin = "Chūguó liúxuéshí jījí cānjiā shètuán néng gèngkuài róngrù",
        wordChips = listOf("参加:cānjiā", "融入:róngrù", "出国:Chūguó", "能:néng", "更快:gèngkuài", "社团:shètuán", "积极:jījí", "留学时:liúxuéshí"),
        correctAnswer = "出国,留学时,积极,参加,社团,能,更快,融入",
        audioToSpeak = "出国留学时积极参加社团能更快融入。"
    )
)
