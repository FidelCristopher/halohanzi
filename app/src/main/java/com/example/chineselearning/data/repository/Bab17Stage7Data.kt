package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 17 - Stage 7: Nama & Diri Sendiri
 * Kosakata: 名 (míng), 自己 (zìjǐ)
 */

val bab17Stage7Part1Exercises = listOf(
    Exercise(
        id = "u17_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我是一名学生",
        targetPinyin = "Wǒ shì yì míng xuéshēng",
        targetTranslation = "Saya adalah seorang pelajar.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学生:xuéshēng", "名:míng", "是:shì", "我:Wǒ", "一:yì"),
        correctAnswer = "我,是,一,名,学生",
        audioToSpeak = "我是一名学生。"
    ),
    Exercise(
        id = "u17_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我自己做的",
        targetPinyin = "Zhèshì wǒ zìjǐ zuò de",
        targetTranslation = "Ini saya buat sendiri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("自己:zìjǐ", "做:zuò", "这是:Zhèshì", "我:wǒ", "的:de"),
        correctAnswer = "这是,我,自己,做,的",
        audioToSpeak = "这是我自己做的。"
    ),
    Exercise(
        id = "u17_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我是一名学生",
        targetPinyin = "Wǒ shì yì míng xuéshēng",
        targetTranslation = "Saya adalah seorang pelajar.",
        sentenceWithBlank = "____ 是 一 名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "学生:xuéshēng", "名:míng", "是:shì"),
        correctAnswer = "我,学生",
        audioToSpeak = "我是一名学生。"
    ),
    Exercise(
        id = "u17_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我自己做的",
        targetPinyin = "Zhèshì wǒ zìjǐ zuò de",
        targetTranslation = "Ini saya buat sendiri.",
        sentenceWithBlank = "____ 我 自己 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "的:de", "自己:zìjǐ", "做:zuò"),
        correctAnswer = "这是,的",
        audioToSpeak = "这是我自己做的。"
    ),
    Exercise(
        id = "u17_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名",
        targetPinyin = "míng",
        targetTranslation = "nama / orang (satuan)",
        correctAnswer = "nama / orang (satuan)",
        audioToSpeak = "名",
        pictureOptions = listOf(
            PictureOption("u17_s7_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u17_s7_p1_p1_1", "nama / orang (satuan)", "", R.drawable.art_person_single, true),
            PictureOption("u17_s7_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u17_s7_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u17_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自己",
        targetPinyin = "zìjǐ",
        targetTranslation = "diri sendiri",
        correctAnswer = "diri sendiri",
        audioToSpeak = "自己",
        pictureOptions = listOf(
            PictureOption("u17_s7_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u17_s7_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u17_s7_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u17_s7_p1_p2_1", "diri sendiri", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u17_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s7_p1_q3_pc1_opt4", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s7_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u17_s7_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u17_s7_p1_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u17_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s7_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u17_s7_p1_q3_pc2_opt2", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s7_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u17_s7_p1_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u17_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s7_p1_q3_1", "名", "míng", "nama / orang (satuan)"),
            MatchPairItem("u17_s7_p1_q3_2", "自己", "zìjǐ", "diri sendiri"),
            MatchPairItem("u17_s7_p1_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s7_p1_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nama / orang (satuan)",
        sentenceWithBlank = "名 (________)",
        targetHanzi = "名",
        targetPinyin = "míng",
        correctAnswer = "ming",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "名"
    ),
    Exercise(
        id = "u17_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diri sendiri",
        sentenceWithBlank = "自己 (________)",
        targetHanzi = "自己",
        targetPinyin = "zìjǐ",
        correctAnswer = "ziji",
        keyboardKeys = listOf("z", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "自己"
    ),
    Exercise(
        id = "u17_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 是 一 名 学生",
        targetPinyin = "Wǒ shì yì míng xuéshēng",
        targetTranslation = "Saya adalah seorang pelajar.",
        options = listOf(
            "Saya adalah seorang pelajar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya adalah seorang pelajar.",
        audioToSpeak = "我是一名学生。"
    ),
    Exercise(
        id = "u17_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是 我 自己 做 的",
        targetPinyin = "Zhèshì wǒ zìjǐ zuò de",
        targetTranslation = "Ini saya buat sendiri.",
        options = listOf(
            "Ini saya buat sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini saya buat sendiri.",
        audioToSpeak = "这是我自己做的。"
    ),
    Exercise(
        id = "u17_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 是 一 名 学生",
        targetPinyin = "Wǒ shì yì míng xuéshēng",
        targetTranslation = "Saya adalah seorang pelajar.",
        sentenceWithBlank = "Arti dari 「名」 adalah ________.",
        options = listOf("nenek", "suami", "kakek", "nama"),
        correctAnswer = "nama",
        audioToSpeak = "我是一名学生。"
    ),
    Exercise(
        id = "u17_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya adalah seorang pelajar.",
        targetHanzi = "我 是 一 名 学生",
        targetPinyin = "Wǒ shì yì míng xuéshēng",
        wordChips = listOf("学生:xuéshēng", "名:míng", "是:shì", "我:Wǒ", "一:yì"),
        correctAnswer = "我,是,一,名,学生",
        illustrationRes = 0,
        audioToSpeak = "我是一名学生。"
    ),
    Exercise(
        id = "u17_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ini saya buat sendiri.",
        targetHanzi = "这是 我 自己 做 的",
        targetPinyin = "Zhèshì wǒ zìjǐ zuò de",
        wordChips = listOf("自己:zìjǐ", "做:zuò", "这是:Zhèshì", "我:wǒ", "的:de"),
        correctAnswer = "这是,我,自己,做,的",
        audioToSpeak = "这是我自己做的。"
    )
)

val bab17Stage7Part2Exercises = listOf(
    Exercise(
        id = "u17_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名",
        targetPinyin = "míng",
        targetTranslation = "nama / orang (satuan)",
        correctAnswer = "nama / orang (satuan)",
        audioToSpeak = "名",
        pictureOptions = listOf(
            PictureOption("u17_s7_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u17_s7_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u17_s7_p2_p1_1", "nama / orang (satuan)", "", R.drawable.art_person_single, true),
            PictureOption("u17_s7_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u17_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自己",
        targetPinyin = "zìjǐ",
        targetTranslation = "diri sendiri",
        correctAnswer = "diri sendiri",
        audioToSpeak = "自己",
        pictureOptions = listOf(
            PictureOption("u17_s7_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u17_s7_p2_p2_1", "diri sendiri", "", R.drawable.art_person_single, true),
            PictureOption("u17_s7_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u17_s7_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u17_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s7_p2_q3_pc1_opt3", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s7_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u17_s7_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u17_s7_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u17_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s7_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u17_s7_p2_q3_pc2_opt2", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s7_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u17_s7_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u17_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s7_p2_q3_1", "名", "míng", "nama / orang (satuan)"),
            MatchPairItem("u17_s7_p2_q3_2", "自己", "zìjǐ", "diri sendiri"),
            MatchPairItem("u17_s7_p2_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s7_p2_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nama / orang (satuan)",
        sentenceWithBlank = "名 (________)",
        targetHanzi = "名",
        targetPinyin = "míng",
        correctAnswer = "ming",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "名"
    ),
    Exercise(
        id = "u17_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diri sendiri",
        sentenceWithBlank = "自己 (________)",
        targetHanzi = "自己",
        targetPinyin = "zìjǐ",
        correctAnswer = "ziji",
        keyboardKeys = listOf("z", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "自己"
    ),
    Exercise(
        id = "u17_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班有 二十名 热爱 中文的 学生",
        targetPinyin = "Wǒmen bānyǒu èrshímíng rèài Zhōngwénde xuéshēng",
        targetTranslation = "Kelas kami punya dua puluh siswa pecinta Mandarin.",
        options = listOf(
            "Kelas kami punya dua puluh siswa pecinta Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kelas kami punya dua puluh siswa pecinta Mandarin.",
        audioToSpeak = "我们班有二十名热爱中文的学生。"
    ),
    Exercise(
        id = "u17_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末我 经常 自己在 厨房 做 晚饭",
        targetPinyin = "Zhōumòwǒ jīngcháng zìjǐzài chúfáng zuò wǎnfàn",
        targetTranslation = "Akhir pekan saya sering memasak makan malam sendiri di dapur.",
        options = listOf(
            "Akhir pekan saya sering memasak makan malam sendiri di dapur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya sering memasak makan malam sendiri di dapur.",
        audioToSpeak = "周末我经常自己在厨房做晚饭。"
    ),
    Exercise(
        id = "u17_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 班有 二十名 热爱 中文的 学生",
        targetPinyin = "Wǒmen bānyǒu èrshímíng rèài Zhōngwénde xuéshēng",
        targetTranslation = "Kelas kami punya dua puluh siswa pecinta Mandarin.",
        sentenceWithBlank = "Arti dari 「名」 adalah ________.",
        options = listOf("kakek", "nama", "suami", "nenek"),
        correctAnswer = "nama",
        audioToSpeak = "我们班有二十名热爱中文的学生。"
    ),
    Exercise(
        id = "u17_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelas kami punya dua puluh siswa pecinta Mandarin.",
        targetHanzi = "我们 班有 二十名 热爱 中文的 学生",
        targetPinyin = "Wǒmen bānyǒu èrshímíng rèài Zhōngwénde xuéshēng",
        wordChips = listOf("学生:xuéshēng", "班有:bānyǒu", "我们:Wǒmen", "热爱:rèài", "二十名:èrshímíng", "中文的:Zhōngwénde"),
        correctAnswer = "我们,班有,二十名,热爱,中文的,学生",
        illustrationRes = 0,
        audioToSpeak = "我们班有二十名热爱中文的学生。"
    ),
    Exercise(
        id = "u17_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya sering memasak makan malam sendiri di dapur.",
        targetHanzi = "周末我 经常 自己在 厨房 做 晚饭",
        targetPinyin = "Zhōumòwǒ jīngcháng zìjǐzài chúfáng zuò wǎnfàn",
        wordChips = listOf("周末我:Zhōumòwǒ", "自己在:zìjǐzài", "经常:jīngcháng", "厨房:chúfáng", "做:zuò", "晚饭:wǎnfàn"),
        correctAnswer = "周末我,经常,自己在,厨房,做,晚饭",
        audioToSpeak = "周末我经常自己在厨房做晚饭。"
    )
)
