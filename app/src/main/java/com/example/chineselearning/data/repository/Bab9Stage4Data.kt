package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 4: Belakang & Di Belakang
 * Kosakata: 后 (hòu), 后面 (hòumiàn)
 */

val bab9Stage4Part1Exercises = listOf(
    Exercise(
        id = "u9_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "饭后去散步",
        targetPinyin = "Fàn hòu qù sànbù",
        targetTranslation = "Setelah makan pergi jalan santai.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("后:hòu", "散步:sànbù", "饭:Fàn", "去:qù"),
        correctAnswer = "饭,后,去,散步",
        audioToSpeak = "饭后去散步。"
    ),
    Exercise(
        id = "u9_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "后面是图书馆",
        targetPinyin = "Hòumiàn shì túshūguǎn",
        targetTranslation = "Di belakang adalah perpustakaan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("图书馆:túshūguǎn", "是:shì", "后面:Hòumiàn"),
        correctAnswer = "后面,是,图书馆",
        audioToSpeak = "后面是图书馆。"
    ),
    Exercise(
        id = "u9_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "饭后去散步",
        targetPinyin = "Fàn hòu qù sànbù",
        targetTranslation = "Setelah makan pergi jalan santai.",
        sentenceWithBlank = "____ 后 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("饭:Fàn", "散步:sànbù", "后:hòu", "去:qù"),
        correctAnswer = "饭,散步",
        audioToSpeak = "饭后去散步。"
    ),
    Exercise(
        id = "u9_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "后面是图书馆",
        targetPinyin = "Hòumiàn shì túshūguǎn",
        targetTranslation = "Di belakang adalah perpustakaan.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("后面:Hòumiàn", "图书馆:túshūguǎn", "是:shì", "后:hòu"),
        correctAnswer = "后面,图书馆",
        audioToSpeak = "后面是图书馆。"
    ),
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
            PictureOption("u9_s4_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u9_s4_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u9_s4_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u9_s4_p1_p1_1", "belakang / sesudah", "", R.drawable.art_pos_back, true)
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
            PictureOption("u9_s4_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u9_s4_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u9_s4_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u9_s4_p1_p2_1", "di belakang", "", R.drawable.art_pos_back, true)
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
            PictureOption("u9_s4_p1_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u9_s4_p1_q3_pc1_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u9_s4_p1_q3_pc1_opt3", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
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
            PictureOption("u9_s4_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u9_s4_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u9_s4_p1_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u9_s4_p1_q3_pc2_opt3", "bawah", "", R.drawable.art_pos_down, true)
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
        sentenceWithBlank = "Arti dari 「后」 adalah ________.",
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
            PictureOption("u9_s4_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u9_s4_p2_p1_1", "belakang / sesudah", "", R.drawable.art_pos_back, true),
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
            PictureOption("u9_s4_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u9_s4_p2_p2_1", "di belakang", "", R.drawable.art_pos_back, true),
            PictureOption("u9_s4_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u9_s4_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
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
            PictureOption("u9_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u9_s4_p2_q3_pc1_opt2", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s4_p2_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u9_s4_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false)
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
            PictureOption("u9_s4_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u9_s4_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u9_s4_p2_q3_pc2_opt3", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s4_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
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
        sentenceWithBlank = "Arti dari 「后」 adalah ________.",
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
