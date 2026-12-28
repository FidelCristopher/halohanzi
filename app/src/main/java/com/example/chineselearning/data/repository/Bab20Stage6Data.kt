package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 20 - Stage 6: Di Atas & Di Bawah
 * Kosakata: 上面 (shàngmiàn), 下面 (xiàmiàn)
 */

val bab20Stage6Part1Exercises = listOf(
    Exercise(
        id = "u20_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上面",
        targetPinyin = "shàngmiàn",
        targetTranslation = "di atas",
        correctAnswer = "di atas",
        audioToSpeak = "上面",
        pictureOptions = listOf(
            PictureOption("u20_s6_p1_p1_1", "di atas", "", R.drawable.art_pos_up, true),
            PictureOption("u20_s6_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u20_s6_p1_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u20_s6_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u20_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下面",
        targetPinyin = "xiàmiàn",
        targetTranslation = "di bawah",
        correctAnswer = "di bawah",
        audioToSpeak = "下面",
        pictureOptions = listOf(
            PictureOption("u20_s6_p1_p2_1", "di bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u20_s6_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u20_s6_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u20_s6_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u20_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s6_p1_q3_1", "上面", "shàngmiàn", "di atas"),
            MatchPairItem("u20_s6_p1_q3_2", "下面", "xiàmiàn", "di bawah"),
            MatchPairItem("u20_s6_p1_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s6_p1_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di atas",
        sentenceWithBlank = "上面 (________)",
        targetHanzi = "上面",
        targetPinyin = "shàngmiàn",
        correctAnswer = "shangmian",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "m", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上面"
    ),
    Exercise(
        id = "u20_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di bawah",
        sentenceWithBlank = "下面 (________)",
        targetHanzi = "下面",
        targetPinyin = "xiàmiàn",
        correctAnswer = "xiamian",
        keyboardKeys = listOf("x", "i", "a", "m", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "下面"
    ),
    Exercise(
        id = "u20_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书架 上面 放着 词典",
        targetPinyin = "Shūjià shàngmiàn fàngzhe cídiǎn",
        targetTranslation = "Di atas rak buku ada kamus.",
        options = listOf(
            "Di atas rak buku ada kamus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas rak buku ada kamus.",
        audioToSpeak = "书架上面放着词典。"
    ),
    Exercise(
        id = "u20_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 下面 有 双 鞋",
        targetPinyin = "Zhuōzi xiàmiàn yǒu shuāng xié",
        targetTranslation = "Di bawah meja ada sepasang sepatu.",
        options = listOf(
            "Di bawah meja ada sepasang sepatu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di bawah meja ada sepasang sepatu.",
        audioToSpeak = "桌子下面有双鞋。"
    ),
    Exercise(
        id = "u20_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "书架 上面 放着 词典",
        targetPinyin = "Shūjià shàngmiàn fàngzhe cídiǎn",
        targetTranslation = "Di atas rak buku ada kamus.",
        sentenceWithBlank = "Di atas rak buku ada kamus. (arti 上面 = ________)",
        options = listOf("di atas", "kiri", "sebelah kiri", "kanan"),
        correctAnswer = "di atas",
        audioToSpeak = "书架上面放着词典。"
    ),
    Exercise(
        id = "u20_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas rak buku ada kamus.",
        targetHanzi = "书架 上面 放着 词典",
        targetPinyin = "Shūjià shàngmiàn fàngzhe cídiǎn",
        wordChips = listOf("书架:Shūjià", "上面:shàngmiàn", "放着:fàngzhe", "词典:cídiǎn"),
        correctAnswer = "书架,上面,放着,词典",
        illustrationRes = 0,
        audioToSpeak = "书架上面放着词典。"
    ),
    Exercise(
        id = "u20_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di bawah meja ada sepasang sepatu.",
        targetHanzi = "桌子 下面 有 双 鞋",
        targetPinyin = "Zhuōzi xiàmiàn yǒu shuāng xié",
        wordChips = listOf("桌子:Zhuōzi", "下面:xiàmiàn", "有:yǒu", "双:shuāng", "鞋:xié"),
        correctAnswer = "桌子,下面,有,双,鞋",
        audioToSpeak = "桌子下面有双鞋。"
    )
)

val bab20Stage6Part2Exercises = listOf(
    Exercise(
        id = "u20_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上面",
        targetPinyin = "shàngmiàn",
        targetTranslation = "di atas",
        correctAnswer = "di atas",
        audioToSpeak = "上面",
        pictureOptions = listOf(
            PictureOption("u20_s6_p2_p1_1", "di atas", "", R.drawable.art_pos_up, true),
            PictureOption("u20_s6_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u20_s6_p2_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u20_s6_p2_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u20_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下面",
        targetPinyin = "xiàmiàn",
        targetTranslation = "di bawah",
        correctAnswer = "di bawah",
        audioToSpeak = "下面",
        pictureOptions = listOf(
            PictureOption("u20_s6_p2_p2_1", "di bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u20_s6_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u20_s6_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u20_s6_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u20_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s6_p2_q3_1", "上面", "shàngmiàn", "di atas"),
            MatchPairItem("u20_s6_p2_q3_2", "下面", "xiàmiàn", "di bawah"),
            MatchPairItem("u20_s6_p2_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s6_p2_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di atas",
        sentenceWithBlank = "上面 (________)",
        targetHanzi = "上面",
        targetPinyin = "shàngmiàn",
        correctAnswer = "shangmian",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "m", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上面"
    ),
    Exercise(
        id = "u20_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di bawah",
        sentenceWithBlank = "下面 (________)",
        targetHanzi = "下面",
        targetPinyin = "xiàmiàn",
        correctAnswer = "xiamian",
        keyboardKeys = listOf("x", "i", "a", "m", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "下面"
    ),
    Exercise(
        id = "u20_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快递单 上面 写着 收件人 的 地址",
        targetPinyin = "Kuàidìdān shàngmiàn xiězhe shōujiànrén de dìzhǐ",
        targetTranslation = "Di atas resi paket tertulis alamat penerima.",
        options = listOf(
            "Di atas resi paket tertulis alamat penerima.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas resi paket tertulis alamat penerima.",
        audioToSpeak = "快递单上面写着收件人的地址。"
    ),
    Exercise(
        id = "u20_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大树 下面很 凉快 大家坐 那儿 休息",
        targetPinyin = "Dàshù xiàmiànhěn liángkuai dàjiāzuò nàr xiūxi",
        targetTranslation = "Di bawah pohon besar sangat sejuk, semua istirahat di sana.",
        options = listOf(
            "Di bawah pohon besar sangat sejuk, semua istirahat di sana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di bawah pohon besar sangat sejuk, semua istirahat di sana.",
        audioToSpeak = "大树下面很凉快大家坐那儿休息。"
    ),
    Exercise(
        id = "u20_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "快递单 上面 写着 收件人 的 地址",
        targetPinyin = "Kuàidìdān shàngmiàn xiězhe shōujiànrén de dìzhǐ",
        targetTranslation = "Di atas resi paket tertulis alamat penerima.",
        sentenceWithBlank = "Di atas resi paket tertulis alamat penerima. (arti 上面 = ________)",
        options = listOf("di atas", "kiri", "sebelah kiri", "kanan"),
        correctAnswer = "di atas",
        audioToSpeak = "快递单上面写着收件人的地址。"
    ),
    Exercise(
        id = "u20_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas resi paket tertulis alamat penerima.",
        targetHanzi = "快递单 上面 写着 收件人 的 地址",
        targetPinyin = "Kuàidìdān shàngmiàn xiězhe shōujiànrén de dìzhǐ",
        wordChips = listOf("快递单:Kuàidìdān", "上面:shàngmiàn", "写着:xiězhe", "收件人:shōujiànrén", "的:de", "地址:dìzhǐ"),
        correctAnswer = "快递单,上面,写着,收件人,的,地址",
        illustrationRes = 0,
        audioToSpeak = "快递单上面写着收件人的地址。"
    ),
    Exercise(
        id = "u20_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di bawah pohon besar sangat sejuk, semua istirahat di sana.",
        targetHanzi = "大树 下面很 凉快 大家坐 那儿 休息",
        targetPinyin = "Dàshù xiàmiànhěn liángkuai dàjiāzuò nàr xiūxi",
        wordChips = listOf("大树:Dàshù", "下面很:xiàmiànhěn", "凉快:liángkuai", "大家坐:dàjiāzuò", "那儿:nàr", "休息:xiūxi"),
        correctAnswer = "大树,下面很,凉快,大家坐,那儿,休息",
        audioToSpeak = "大树下面很凉快大家坐那儿休息。"
    )
)
