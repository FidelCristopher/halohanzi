package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 4: Belakang & Di Belakang
 * Kosakata: 后 (hòu), 后面 (hòumiàn)
 */

val bab9Stage4Part1Exercises = listOf(
    Exercise(
        id = "u9_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后",
        targetPinyin = "hòu",
        targetTranslation = "belakang / sesudah",
        correctAnswer = "belakang / sesudah",
        audioToSpeak = "后",
        pictureOptions = listOf(
            PictureOption("u9_s4_p1_p1_1", "belakang / sesudah", "", R.drawable.art_pos_back, true),
            PictureOption("u9_s4_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u9_s4_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u9_s4_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u9_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后面",
        targetPinyin = "hòumiàn",
        targetTranslation = "di belakang",
        correctAnswer = "di belakang",
        audioToSpeak = "后面",
        pictureOptions = listOf(
            PictureOption("u9_s4_p1_p2_1", "di belakang", "", R.drawable.art_pos_back, true),
            PictureOption("u9_s4_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u9_s4_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u9_s4_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u9_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s4_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u9_s4_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u9_s4_p1_q3_pc1_opt3", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s4_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u9_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s4_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u9_s4_p1_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s4_p1_q3_pc2_opt3", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s4_p1_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u9_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s4_p1_q3_1", "后", "hòu", "belakang / sesudah"),
            MatchPairItem("u9_s4_p1_q3_2", "后面", "hòumiàn", "di belakang"),
            MatchPairItem("u9_s4_p1_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s4_p1_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belakang / sesudah",
        sentenceWithBlank = "后 (________)",
        targetHanzi = "后",
        targetPinyin = "hòu",
        correctAnswer = "hou",
        keyboardKeys = listOf("h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "后"
    ),
    Exercise(
        id = "u9_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di belakang",
        sentenceWithBlank = "后面 (________)",
        targetHanzi = "后面",
        targetPinyin = "hòumiàn",
        correctAnswer = "houmian",
        keyboardKeys = listOf("h", "o", "u", "m", "i", "a", "n", "e", "b", "d", "g", "j"),
        audioToSpeak = "后面"
    ),
    Exercise(
        id = "u9_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭 后 去 散步",
        targetPinyin = "Fàn hòu qù sànbù",
        targetTranslation = "Setelah makan pergi jalan santai.",
        options = listOf(
            "Setelah makan pergi jalan santai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah makan pergi jalan santai.",
        audioToSpeak = "饭后去散步。"
    ),
    Exercise(
        id = "u9_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "后面 是 图书馆",
        targetPinyin = "Hòumiàn shì túshūguǎn",
        targetTranslation = "Di belakang adalah perpustakaan.",
        options = listOf(
            "Di belakang adalah perpustakaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di belakang adalah perpustakaan.",
        audioToSpeak = "后面是图书馆。"
    ),
    Exercise(
        id = "u9_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "饭 后 去 散步",
        targetPinyin = "Fàn hòu qù sànbù",
        targetTranslation = "Setelah makan pergi jalan santai.",
        sentenceWithBlank = "Setelah makan pergi jalan santai. (arti 后 = ________)",
        options = listOf("belakang", "bawah", "dalam", "atas"),
        correctAnswer = "belakang",
        audioToSpeak = "饭后去散步。"
    ),
    Exercise(
        id = "u9_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan pergi jalan santai.",
        targetHanzi = "饭 后 去 散步",
        targetPinyin = "Fàn hòu qù sànbù",
        wordChips = listOf("后:hòu", "散步:sànbù", "饭:Fàn", "去:qù"),
        correctAnswer = "饭,后,去,散步",
        illustrationRes = 0,
        audioToSpeak = "饭后去散步。"
    ),
    Exercise(
        id = "u9_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di belakang adalah perpustakaan.",
        targetHanzi = "后面 是 图书馆",
        targetPinyin = "Hòumiàn shì túshūguǎn",
        wordChips = listOf("图书馆:túshūguǎn", "是:shì", "后面:Hòumiàn"),
        correctAnswer = "后面,是,图书馆",
        audioToSpeak = "后面是图书馆。"
    )
)

val bab9Stage4Part2Exercises = listOf(
    Exercise(
        id = "u9_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后",
        targetPinyin = "hòu",
        targetTranslation = "belakang / sesudah",
        correctAnswer = "belakang / sesudah",
        audioToSpeak = "后",
        pictureOptions = listOf(
            PictureOption("u9_s4_p2_p1_1", "belakang / sesudah", "", R.drawable.art_pos_back, true),
            PictureOption("u9_s4_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u9_s4_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u9_s4_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u9_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后面",
        targetPinyin = "hòumiàn",
        targetTranslation = "di belakang",
        correctAnswer = "di belakang",
        audioToSpeak = "后面",
        pictureOptions = listOf(
            PictureOption("u9_s4_p2_p2_1", "di belakang", "", R.drawable.art_pos_back, true),
            PictureOption("u9_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u9_s4_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u9_s4_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u9_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s4_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u9_s4_p2_q3_pc1_opt2", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s4_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u9_s4_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u9_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s4_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u9_s4_p2_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s4_p2_q3_pc2_opt3", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s4_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u9_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s4_p2_q3_1", "后", "hòu", "belakang / sesudah"),
            MatchPairItem("u9_s4_p2_q3_2", "后面", "hòumiàn", "di belakang"),
            MatchPairItem("u9_s4_p2_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s4_p2_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belakang / sesudah",
        sentenceWithBlank = "后 (________)",
        targetHanzi = "后",
        targetPinyin = "hòu",
        correctAnswer = "hou",
        keyboardKeys = listOf("h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "后"
    ),
    Exercise(
        id = "u9_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di belakang",
        sentenceWithBlank = "后面 (________)",
        targetHanzi = "后面",
        targetPinyin = "hòumiàn",
        correctAnswer = "houmian",
        keyboardKeys = listOf("h", "o", "u", "m", "i", "a", "n", "e", "b", "d", "g", "j"),
        audioToSpeak = "后面"
    ),
    Exercise(
        id = "u9_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下课后 我们 一起 去 食堂 吃饭",
        targetPinyin = "Xiàkèhòu wǒmen yìqǐ qù shítáng chīfàn",
        targetTranslation = "Setelah kelas selesai kita makan bersama di kantin.",
        options = listOf(
            "Setelah kelas selesai kita makan bersama di kantin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kelas selesai kita makan bersama di kantin.",
        audioToSpeak = "下课后我们一起去食堂吃饭。"
    ),
    Exercise(
        id = "u9_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房子 后面 有一 个 小 花园",
        targetPinyin = "Fángzi hòumiàn yǒuyí gè xiǎo huāyuán",
        targetTranslation = "Di belakang rumah ada sebuah taman bunga kecil.",
        options = listOf(
            "Di belakang rumah ada sebuah taman bunga kecil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di belakang rumah ada sebuah taman bunga kecil.",
        audioToSpeak = "房子后面有一个小花园。"
    ),
    Exercise(
        id = "u9_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下课后 我们 一起 去 食堂 吃饭",
        targetPinyin = "Xiàkèhòu wǒmen yìqǐ qù shítáng chīfàn",
        targetTranslation = "Setelah kelas selesai kita makan bersama di kantin.",
        sentenceWithBlank = "Setelah kelas selesai kita makan bersama di kantin. (arti 后 = ________)",
        options = listOf("bawah", "atas", "dalam", "belakang"),
        correctAnswer = "belakang",
        audioToSpeak = "下课后我们一起去食堂吃饭。"
    ),
    Exercise(
        id = "u9_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah kelas selesai kita makan bersama di kantin.",
        targetHanzi = "下课后 我们 一起 去 食堂 吃饭",
        targetPinyin = "Xiàkèhòu wǒmen yìqǐ qù shítáng chīfàn",
        wordChips = listOf("一起:yìqǐ", "吃饭:chīfàn", "我们:wǒmen", "食堂:shítáng", "下课后:Xiàkèhòu", "去:qù"),
        correctAnswer = "下课后,我们,一起,去,食堂,吃饭",
        illustrationRes = 0,
        audioToSpeak = "下课后我们一起去食堂吃饭。"
    ),
    Exercise(
        id = "u9_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di belakang rumah ada sebuah taman bunga kecil.",
        targetHanzi = "房子 后面 有一 个 小 花园",
        targetPinyin = "Fángzi hòumiàn yǒuyí gè xiǎo huāyuán",
        wordChips = listOf("小:xiǎo", "房子:Fángzi", "花园:huāyuán", "后面:hòumiàn", "有一:yǒuyí", "个:gè"),
        correctAnswer = "房子,后面,有一,个,小,花园",
        audioToSpeak = "房子后面有一个小花园。"
    )
)
