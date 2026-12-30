package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 8: Ekor (Satuan) & Cantik
 * Kosakata: 只 (zhī), 漂亮 (piàoliang)
 */

val bab14Stage8Part1Exercises = listOf(
    Exercise(
        id = "u14_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "树上有两只小鸟",
        targetPinyin = "Shùshàng yǒu liǎng zhī xiǎoniǎo",
        targetTranslation = "Di atas pohon ada dua ekor burung kecil.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "两:liǎng", "小鸟:xiǎoniǎo", "树上:Shùshàng", "只:zhī"),
        correctAnswer = "树上,有,两,只,小鸟",
        audioToSpeak = "树上有两只小鸟。"
    ),
    Exercise(
        id = "u14_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这朵花真漂亮",
        targetPinyin = "Zhè duǒ huā zhēn piàoliang",
        targetTranslation = "Bunga ini benar-benar indah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "花:huā", "真:zhēn", "朵:duǒ", "漂亮:piàoliang"),
        correctAnswer = "这,朵,花,真,漂亮",
        audioToSpeak = "这朵花真漂亮。"
    ),
    Exercise(
        id = "u14_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "树上有两只小鸟",
        targetPinyin = "Shùshàng yǒu liǎng zhī xiǎoniǎo",
        targetTranslation = "Di atas pohon ada dua ekor burung kecil.",
        sentenceWithBlank = "____ 有 两 只 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("树上:Shùshàng", "小鸟:xiǎoniǎo", "有:yǒu", "两:liǎng"),
        correctAnswer = "树上,小鸟",
        audioToSpeak = "树上有两只小鸟。"
    ),
    Exercise(
        id = "u14_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这朵花真漂亮",
        targetPinyin = "Zhè duǒ huā zhēn piàoliang",
        targetTranslation = "Bunga ini benar-benar indah.",
        sentenceWithBlank = "____ 朵 花 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "漂亮:piàoliang", "花:huā", "真:zhēn"),
        correctAnswer = "这,漂亮",
        audioToSpeak = "这朵花真漂亮。"
    ),
    Exercise(
        id = "u14_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只",
        targetPinyin = "zhī",
        targetTranslation = "ekor (kata satuan hewan)",
        correctAnswer = "ekor (kata satuan hewan)",
        audioToSpeak = "只",
        pictureOptions = listOf(
            PictureOption("u14_s8_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s8_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u14_s8_p1_p1_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u14_s8_p1_p1_1", "ekor (kata satuan hewan)", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u14_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漂亮",
        targetPinyin = "piàoliang",
        targetTranslation = "cantik / indah",
        correctAnswer = "cantik / indah",
        audioToSpeak = "漂亮",
        pictureOptions = listOf(
            PictureOption("u14_s8_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s8_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u14_s8_p1_p2_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u14_s8_p1_p2_1", "cantik / indah", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u14_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s8_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u14_s8_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s8_p1_q3_pc1_opt1", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s8_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u14_s8_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s8_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u14_s8_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u14_s8_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u14_s8_p1_q3_pc2_opt1", "cinta / gemar", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u14_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s8_p1_q3_1", "只", "zhī", "ekor (kata satuan hewan)"),
            MatchPairItem("u14_s8_p1_q3_2", "漂亮", "piàoliang", "cantik / indah"),
            MatchPairItem("u14_s8_p1_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s8_p1_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekor (kata satuan hewan)",
        sentenceWithBlank = "只 (________)",
        targetHanzi = "只",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "只"
    ),
    Exercise(
        id = "u14_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cantik / indah",
        sentenceWithBlank = "漂亮 (________)",
        targetHanzi = "漂亮",
        targetPinyin = "piàoliang",
        correctAnswer = "piaoliang",
        keyboardKeys = listOf("p", "i", "a", "o", "l", "n", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "漂亮"
    ),
    Exercise(
        id = "u14_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "树上 有 两 只 小鸟",
        targetPinyin = "Shùshàng yǒu liǎng zhī xiǎoniǎo",
        targetTranslation = "Di atas pohon ada dua ekor burung kecil.",
        options = listOf(
            "Di atas pohon ada dua ekor burung kecil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas pohon ada dua ekor burung kecil.",
        audioToSpeak = "树上有两只小鸟。"
    ),
    Exercise(
        id = "u14_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 朵 花 真 漂亮",
        targetPinyin = "Zhè duǒ huā zhēn piàoliang",
        targetTranslation = "Bunga ini benar-benar indah.",
        options = listOf(
            "Bunga ini benar-benar indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bunga ini benar-benar indah.",
        audioToSpeak = "这朵花真漂亮。"
    ),
    Exercise(
        id = "u14_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "树上 有 两 只 小鸟",
        targetPinyin = "Shùshàng yǒu liǎng zhī xiǎoniǎo",
        targetTranslation = "Di atas pohon ada dua ekor burung kecil.",
        sentenceWithBlank = "Di atas pohon ada dua ________ burung kecil.",
        options = listOf("cinta", "bermain", "suka", "ekor (kata satuan hewan)"),
        correctAnswer = "ekor (kata satuan hewan)",
        audioToSpeak = "树上有两只小鸟。"
    ),
    Exercise(
        id = "u14_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas pohon ada dua ekor burung kecil.",
        targetHanzi = "树上 有 两 只 小鸟",
        targetPinyin = "Shùshàng yǒu liǎng zhī xiǎoniǎo",
        wordChips = listOf("有:yǒu", "两:liǎng", "小鸟:xiǎoniǎo", "树上:Shùshàng", "只:zhī"),
        correctAnswer = "树上,有,两,只,小鸟",
        illustrationRes = 0,
        audioToSpeak = "树上有两只小鸟。"
    ),
    Exercise(
        id = "u14_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bunga ini benar-benar indah.",
        targetHanzi = "这 朵 花 真 漂亮",
        targetPinyin = "Zhè duǒ huā zhēn piàoliang",
        wordChips = listOf("这:Zhè", "花:huā", "真:zhēn", "朵:duǒ", "漂亮:piàoliang"),
        correctAnswer = "这,朵,花,真,漂亮",
        audioToSpeak = "这朵花真漂亮。"
    )
)

val bab14Stage8Part2Exercises = listOf(
    Exercise(
        id = "u14_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只",
        targetPinyin = "zhī",
        targetTranslation = "ekor (kata satuan hewan)",
        correctAnswer = "ekor (kata satuan hewan)",
        audioToSpeak = "只",
        pictureOptions = listOf(
            PictureOption("u14_s8_p2_p1_1", "ekor (kata satuan hewan)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u14_s8_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u14_s8_p2_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u14_s8_p2_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u14_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漂亮",
        targetPinyin = "piàoliang",
        targetTranslation = "cantik / indah",
        correctAnswer = "cantik / indah",
        audioToSpeak = "漂亮",
        pictureOptions = listOf(
            PictureOption("u14_s8_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u14_s8_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u14_s8_p2_p2_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u14_s8_p2_p2_1", "cantik / indah", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u14_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s8_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u14_s8_p2_q3_pc1_opt4", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s8_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u14_s8_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u14_s8_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s8_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u14_s8_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u14_s8_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u14_s8_p2_q3_pc2_opt1", "cinta / gemar", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u14_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s8_p2_q3_1", "只", "zhī", "ekor (kata satuan hewan)"),
            MatchPairItem("u14_s8_p2_q3_2", "漂亮", "piàoliang", "cantik / indah"),
            MatchPairItem("u14_s8_p2_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s8_p2_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekor (kata satuan hewan)",
        sentenceWithBlank = "只 (________)",
        targetHanzi = "只",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "只"
    ),
    Exercise(
        id = "u14_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cantik / indah",
        sentenceWithBlank = "漂亮 (________)",
        targetHanzi = "漂亮",
        targetPinyin = "piàoliang",
        correctAnswer = "piaoliang",
        keyboardKeys = listOf("p", "i", "a", "o", "l", "n", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "漂亮"
    ),
    Exercise(
        id = "u14_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "邻居 家养 了一只 聪明 的 小狗",
        targetPinyin = "Línjū jiāyǎng leyìzhī cōngming de xiǎogǒu",
        targetTranslation = "Tetangga memelihara seekor anak anjing yang pintar.",
        options = listOf(
            "Tetangga memelihara seekor anak anjing yang pintar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tetangga memelihara seekor anak anjing yang pintar.",
        audioToSpeak = "邻居家养了一只聪明的小狗。"
    ),
    Exercise(
        id = "u14_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园里的 湖面 晚上 灯光 非常 漂亮",
        targetPinyin = "Gōngyuánlǐde húmiàn wǎnshang dēngguāng fēicháng piàoliang",
        targetTranslation = "Permukaan danau di taman sangat indah dengan lampu malam.",
        options = listOf(
            "Permukaan danau di taman sangat indah dengan lampu malam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permukaan danau di taman sangat indah dengan lampu malam.",
        audioToSpeak = "公园里的湖面晚上灯光非常漂亮。"
    ),
    Exercise(
        id = "u14_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "邻居 家养 了一只 聪明 的 小狗",
        targetPinyin = "Línjū jiāyǎng leyìzhī cōngming de xiǎogǒu",
        targetTranslation = "Tetangga memelihara seekor anak anjing yang pintar.",
        sentenceWithBlank = "Tetangga memelihara se________ anak anjing yang pintar.",
        options = listOf("suka", "ekor (kata satuan hewan)", "cinta", "bermain"),
        correctAnswer = "ekor (kata satuan hewan)",
        audioToSpeak = "邻居家养了一只聪明的小狗。"
    ),
    Exercise(
        id = "u14_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tetangga memelihara seekor anak anjing yang pintar.",
        targetHanzi = "邻居 家养 了一只 聪明 的 小狗",
        targetPinyin = "Línjū jiāyǎng leyìzhī cōngming de xiǎogǒu",
        wordChips = listOf("邻居:Línjū", "小狗:xiǎogǒu", "的:de", "了一只:leyìzhī", "家养:jiāyǎng", "聪明:cōngming"),
        correctAnswer = "邻居,家养,了一只,聪明,的,小狗",
        illustrationRes = 0,
        audioToSpeak = "邻居家养了一只聪明的小狗。"
    ),
    Exercise(
        id = "u14_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permukaan danau di taman sangat indah dengan lampu malam.",
        targetHanzi = "公园里的 湖面 晚上 灯光 非常 漂亮",
        targetPinyin = "Gōngyuánlǐde húmiàn wǎnshang dēngguāng fēicháng piàoliang",
        wordChips = listOf("漂亮:piàoliang", "公园里的:Gōngyuánlǐde", "灯光:dēngguāng", "晚上:wǎnshang", "湖面:húmiàn", "非常:fēicháng"),
        correctAnswer = "公园里的,湖面,晚上,灯光,非常,漂亮",
        audioToSpeak = "公园里的湖面晚上灯光非常漂亮。"
    )
)
