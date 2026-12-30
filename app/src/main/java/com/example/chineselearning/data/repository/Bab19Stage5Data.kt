package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 19 - Stage 5: Lumayan Bagus & Menarik
 * Kosakata: 不错 (búcuò), 有意思 (yǒuyìsi)
 */

val bab19Stage5Part1Exercises = listOf(
    Exercise(
        id = "u19_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店味道不错",
        targetPinyin = "Zhè jiā diàn wèidào búcuò",
        targetTranslation = "Rasa di kedai ini lumayan enak.",
        dialogueSpeakerText = "这本书真有意思",
        dialogueSpeakerPinyin = "Zhè běn shū zhēn yǒuyìsi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "店:diàn", "味道:wèidào", "不错:búcuò", "家:jiā"),
        correctAnswer = "这,家,店,味道,不错",
        audioToSpeak = "这家店味道不错。"
    ),
    Exercise(
        id = "u19_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书真有意思",
        targetPinyin = "Zhè běn shū zhēn yǒuyìsi",
        targetTranslation = "Buku ini benar-benar menarik.",
        dialogueSpeakerText = "这家店味道不错",
        dialogueSpeakerPinyin = "Zhè jiā diàn wèidào búcuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有意思:yǒuyìsi", "本:běn", "真:zhēn", "书:shū", "这:Zhè"),
        correctAnswer = "这,本,书,真,有意思",
        audioToSpeak = "这本书真有意思。"
    ),
    Exercise(
        id = "u19_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店味道不错",
        targetPinyin = "Zhè jiā diàn wèidào búcuò",
        targetTranslation = "Rasa di kedai ini lumayan enak.",
        sentenceWithBlank = "____ 家 店 味道 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "不错:búcuò", "店:diàn", "味道:wèidào"),
        correctAnswer = "这,不错",
        audioToSpeak = "这家店味道不错。"
    ),
    Exercise(
        id = "u19_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书真有意思",
        targetPinyin = "Zhè běn shū zhēn yǒuyìsi",
        targetTranslation = "Buku ini benar-benar menarik.",
        sentenceWithBlank = "____ 本 书 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "有意思:yǒuyìsi", "本:běn", "真:zhēn"),
        correctAnswer = "这,有意思",
        audioToSpeak = "这本书真有意思。"
    ),
    Exercise(
        id = "u19_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不错",
        targetPinyin = "búcuò",
        targetTranslation = "lumayan / bagus sekali",
        correctAnswer = "lumayan / bagus sekali",
        audioToSpeak = "不错",
        pictureOptions = listOf(
            PictureOption("u19_s5_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u19_s5_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u19_s5_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u19_s5_p1_p1_1", "lumayan / bagus sekali", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u19_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有意思",
        targetPinyin = "yǒuyìsi",
        targetTranslation = "menarik / seru",
        correctAnswer = "menarik / seru",
        audioToSpeak = "有意思",
        pictureOptions = listOf(
            PictureOption("u19_s5_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u19_s5_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u19_s5_p1_p2_1", "menarik / seru", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u19_s5_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u19_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s5_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u19_s5_p1_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u19_s5_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u19_s5_p1_q3_pc1_opt2", "rumah makan / restoran", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u19_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s5_p1_q3_pc2_opt3", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s5_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u19_s5_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u19_s5_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u19_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s5_p1_q3_1", "不错", "búcuò", "lumayan / bagus sekali"),
            MatchPairItem("u19_s5_p1_q3_2", "有意思", "yǒuyìsi", "menarik / seru"),
            MatchPairItem("u19_s5_p1_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s5_p1_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lumayan / bagus sekali",
        sentenceWithBlank = "不错 (________)",
        targetHanzi = "不错",
        targetPinyin = "búcuò",
        correctAnswer = "bucuo",
        keyboardKeys = listOf("b", "u", "c", "o", "a", "e", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "不错"
    ),
    Exercise(
        id = "u19_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik / seru",
        sentenceWithBlank = "有意思 (________)",
        targetHanzi = "有意思",
        targetPinyin = "yǒuyìsi",
        correctAnswer = "youyisi",
        keyboardKeys = listOf("y", "o", "u", "i", "s", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "有意思"
    ),
    Exercise(
        id = "u19_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 店 味道 不错",
        targetPinyin = "Zhè jiā diàn wèidào búcuò",
        targetTranslation = "Rasa di kedai ini lumayan enak.",
        options = listOf(
            "Rasa di kedai ini lumayan enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rasa di kedai ini lumayan enak.",
        audioToSpeak = "这家店味道不错。"
    ),
    Exercise(
        id = "u19_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 书 真 有意思",
        targetPinyin = "Zhè běn shū zhēn yǒuyìsi",
        targetTranslation = "Buku ini benar-benar menarik.",
        options = listOf(
            "Buku ini benar-benar menarik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku ini benar-benar menarik.",
        audioToSpeak = "这本书真有意思。"
    ),
    Exercise(
        id = "u19_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 店 味道 不错",
        targetPinyin = "Zhè jiā diàn wèidào búcuò",
        targetTranslation = "Rasa di kedai ini lumayan enak.",
        sentenceWithBlank = "Rasa di kedai ini ________ enak.",
        options = listOf("rumah makan", "memesan (makanan)", "lumayan", "daging"),
        correctAnswer = "lumayan",
        audioToSpeak = "这家店味道不错。"
    ),
    Exercise(
        id = "u19_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rasa di kedai ini lumayan enak.",
        targetHanzi = "这 家 店 味道 不错",
        targetPinyin = "Zhè jiā diàn wèidào búcuò",
        wordChips = listOf("这:Zhè", "店:diàn", "味道:wèidào", "不错:búcuò", "家:jiā"),
        correctAnswer = "这,家,店,味道,不错",
        illustrationRes = 0,
        audioToSpeak = "这家店味道不错。"
    ),
    Exercise(
        id = "u19_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buku ini benar-benar menarik.",
        targetHanzi = "这 本 书 真 有意思",
        targetPinyin = "Zhè běn shū zhēn yǒuyìsi",
        wordChips = listOf("有意思:yǒuyìsi", "本:běn", "真:zhēn", "书:shū", "这:Zhè"),
        correctAnswer = "这,本,书,真,有意思",
        audioToSpeak = "这本书真有意思。"
    )
)

val bab19Stage5Part2Exercises = listOf(
    Exercise(
        id = "u19_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不错",
        targetPinyin = "búcuò",
        targetTranslation = "lumayan / bagus sekali",
        correctAnswer = "lumayan / bagus sekali",
        audioToSpeak = "不错",
        pictureOptions = listOf(
            PictureOption("u19_s5_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u19_s5_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u19_s5_p2_p1_1", "lumayan / bagus sekali", "", R.drawable.art_mod_wrong, true),
            PictureOption("u19_s5_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u19_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有意思",
        targetPinyin = "yǒuyìsi",
        targetTranslation = "menarik / seru",
        correctAnswer = "menarik / seru",
        audioToSpeak = "有意思",
        pictureOptions = listOf(
            PictureOption("u19_s5_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u19_s5_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u19_s5_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u19_s5_p2_p2_1", "menarik / seru", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u19_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饭馆",
        targetPinyin = "fànguǎn",
        targetTranslation = "rumah makan / restoran",
        correctAnswer = "rumah makan / restoran",
        audioToSpeak = "饭馆",
        pictureOptions = listOf(
            PictureOption("u19_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u19_s5_p2_q3_pc1_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u19_s5_p2_q3_pc1_opt1", "rumah makan / restoran", "", R.drawable.art_action_eat, true),
            PictureOption("u19_s5_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u19_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点",
        targetPinyin = "diǎn",
        targetTranslation = "memesan (makanan)",
        correctAnswer = "memesan (makanan)",
        audioToSpeak = "点",
        pictureOptions = listOf(
            PictureOption("u19_s5_p2_q3_pc2_opt3", "memesan (makanan)", "", R.drawable.art_time_clock, true),
            PictureOption("u19_s5_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u19_s5_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u19_s5_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u19_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u19_s5_p2_q3_1", "不错", "búcuò", "lumayan / bagus sekali"),
            MatchPairItem("u19_s5_p2_q3_2", "有意思", "yǒuyìsi", "menarik / seru"),
            MatchPairItem("u19_s5_p2_q3_3", "饭馆", "fànguǎn", "rumah makan / restoran"),
            MatchPairItem("u19_s5_p2_q3_4", "点", "diǎn", "memesan (makanan)")
        )
    ),
    Exercise(
        id = "u19_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lumayan / bagus sekali",
        sentenceWithBlank = "不错 (________)",
        targetHanzi = "不错",
        targetPinyin = "búcuò",
        correctAnswer = "bucuo",
        keyboardKeys = listOf("b", "u", "c", "o", "a", "e", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "不错"
    ),
    Exercise(
        id = "u19_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik / seru",
        sentenceWithBlank = "有意思 (________)",
        targetHanzi = "有意思",
        targetPinyin = "yǒuyìsi",
        correctAnswer = "youyisi",
        keyboardKeys = listOf("y", "o", "u", "i", "s", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "有意思"
    ),
    Exercise(
        id = "u19_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气真 不错 咱们去 公园 吧",
        targetPinyin = "Jīntiān tiānqìzhēn búcuò zánmenqù gōngyuán ba",
        targetTranslation = "Cuaca hari ini bagus sekali, yuk kita ke taman.",
        options = listOf(
            "Cuaca hari ini bagus sekali, yuk kita ke taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini bagus sekali, yuk kita ke taman.",
        audioToSpeak = "今天天气真不错咱们去公园吧。"
    ),
    Exercise(
        id = "u19_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "和大家 一起 学 中文 非常 有意思",
        targetPinyin = "Hédàjiā yìqǐ xué Zhōngwén fēicháng yǒuyìsi",
        targetTranslation = "Belajar bahasa Mandarin bersama-sama sangat menyenangkan.",
        options = listOf(
            "Belajar bahasa Mandarin bersama-sama sangat menyenangkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belajar bahasa Mandarin bersama-sama sangat menyenangkan.",
        audioToSpeak = "和大家一起学中文非常有意思。"
    ),
    Exercise(
        id = "u19_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天气真 不错 咱们去 公园 吧",
        targetPinyin = "Jīntiān tiānqìzhēn búcuò zánmenqù gōngyuán ba",
        targetTranslation = "Cuaca hari ini bagus sekali, yuk kita ke taman.",
        sentenceWithBlank = "Arti dari 「不错」 adalah ________.",
        options = listOf("daging", "rumah makan", "lumayan", "memesan (makanan)"),
        correctAnswer = "lumayan",
        audioToSpeak = "今天天气真不错咱们去公园吧。"
    ),
    Exercise(
        id = "u19_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini bagus sekali, yuk kita ke taman.",
        targetHanzi = "今天 天气真 不错 咱们去 公园 吧",
        targetPinyin = "Jīntiān tiānqìzhēn búcuò zánmenqù gōngyuán ba",
        wordChips = listOf("咱们去:zánmenqù", "不错:búcuò", "吧:ba", "天气真:tiānqìzhēn", "今天:Jīntiān", "公园:gōngyuán"),
        correctAnswer = "今天,天气真,不错,咱们去,公园,吧",
        illustrationRes = 0,
        audioToSpeak = "今天天气真不错咱们去公园吧。"
    ),
    Exercise(
        id = "u19_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Belajar bahasa Mandarin bersama-sama sangat menyenangkan.",
        targetHanzi = "和大家 一起 学 中文 非常 有意思",
        targetPinyin = "Hédàjiā yìqǐ xué Zhōngwén fēicháng yǒuyìsi",
        wordChips = listOf("非常:fēicháng", "有意思:yǒuyìsi", "中文:Zhōngwén", "学:xué", "一起:yìqǐ", "和大家:Hédàjiā"),
        correctAnswer = "和大家,一起,学,中文,非常,有意思",
        audioToSpeak = "和大家一起学中文非常有意思。"
    )
)
