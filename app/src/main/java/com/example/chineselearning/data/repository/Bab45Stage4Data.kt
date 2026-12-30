package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 45 - Stage 4: Tua, Muda & Sangat/Khusus
 * Kosakata: 老 (lǎo), 年轻 (niánqīng), 特别 (tèbié)
 */

val bab45Stage4Part1Exercises = listOf(
    Exercise(
        id = "u45_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶心态依然很年轻",
        targetPinyin = "Nǎinai xīntài yīrán hěn niánqīng",
        targetTranslation = "Semangat nenek tetap sangat muda.",
        dialogueSpeakerText = "今天天气特别凉爽舒服",
        dialogueSpeakerPinyin = "Jīntiān tiānqì tèbié liángshuǎng shūfu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("奶奶:Nǎinai", "年轻:niánqīng", "很:hěn", "依然:yīrán", "心态:xīntài"),
        correctAnswer = "奶奶,心态,依然,很,年轻",
        audioToSpeak = "奶奶心态依然很年轻。"
    ),
    Exercise(
        id = "u45_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气特别凉爽舒服",
        targetPinyin = "Jīntiān tiānqì tèbié liángshuǎng shūfu",
        targetTranslation = "Cuaca hari ini sangat sejuk dan nyaman.",
        dialogueSpeakerText = "奶奶心态依然很年轻",
        dialogueSpeakerPinyin = "Nǎinai xīntài yīrán hěn niánqīng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("天气:tiānqì", "今天:Jīntiān", "特别:tèbié", "舒服:shūfu", "凉爽:liángshuǎng"),
        correctAnswer = "今天,天气,特别,凉爽,舒服",
        audioToSpeak = "今天天气特别凉爽舒服。"
    ),
    Exercise(
        id = "u45_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶心态依然很年轻",
        targetPinyin = "Nǎinai xīntài yīrán hěn niánqīng",
        targetTranslation = "Semangat nenek tetap sangat muda.",
        sentenceWithBlank = "____ 心态 依然 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "年轻:niánqīng", "很:hěn", "依然:yīrán"),
        correctAnswer = "奶奶,年轻",
        audioToSpeak = "奶奶心态依然很年轻。"
    ),
    Exercise(
        id = "u45_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气特别凉爽舒服",
        targetPinyin = "Jīntiān tiānqì tèbié liángshuǎng shūfu",
        targetTranslation = "Cuaca hari ini sangat sejuk dan nyaman.",
        sentenceWithBlank = "____ 天气 特别 凉爽 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "舒服:shūfu", "天气:tiānqì", "特别:tèbié"),
        correctAnswer = "今天,舒服",
        audioToSpeak = "今天天气特别凉爽舒服。"
    ),
    Exercise(
        id = "u45_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老",
        targetPinyin = "lǎo",
        targetTranslation = "tua / lanjut usia",
        correctAnswer = "tua / lanjut usia",
        audioToSpeak = "老",
        pictureOptions = listOf(
            PictureOption("u45_s4_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u45_s4_p1_p1_1", "tua / lanjut usia", "", R.drawable.art_gram_future, true),
            PictureOption("u45_s4_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u45_s4_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u45_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年轻",
        targetPinyin = "niánqīng",
        targetTranslation = "muda / belia",
        correctAnswer = "muda / belia",
        audioToSpeak = "年轻",
        pictureOptions = listOf(
            PictureOption("u45_s4_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u45_s4_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u45_s4_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u45_s4_p1_p2_1", "muda / belia", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u45_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s4_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u45_s4_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u45_s4_p1_q3_pc1_opt1", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s4_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u45_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s4_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u45_s4_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u45_s4_p1_q3_pc2_opt2", "rawat inap", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s4_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u45_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p1_q3_1", "老", "lǎo", "tua / lanjut usia"),
            MatchPairItem("u45_s4_p1_q3_2", "年轻", "niánqīng", "muda / belia"),
            MatchPairItem("u45_s4_p1_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s4_p1_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tua / lanjut usia",
        sentenceWithBlank = "老 (________)",
        targetHanzi = "老",
        targetPinyin = "lǎo",
        correctAnswer = "lao",
        keyboardKeys = listOf("l", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "老"
    ),
    Exercise(
        id = "u45_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "muda / belia",
        sentenceWithBlank = "年轻 (________)",
        targetHanzi = "年轻",
        targetPinyin = "niánqīng",
        correctAnswer = "nianqing",
        keyboardKeys = listOf("n", "i", "a", "q", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "年轻"
    ),
    Exercise(
        id = "u45_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 心态 依然 很 年轻",
        targetPinyin = "Nǎinai xīntài yīrán hěn niánqīng",
        targetTranslation = "Semangat nenek tetap sangat muda.",
        options = listOf(
            "Semangat nenek tetap sangat muda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semangat nenek tetap sangat muda.",
        audioToSpeak = "奶奶心态依然很年轻。"
    ),
    Exercise(
        id = "u45_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 特别 凉爽 舒服",
        targetPinyin = "Jīntiān tiānqì tèbié liángshuǎng shūfu",
        targetTranslation = "Cuaca hari ini sangat sejuk dan nyaman.",
        options = listOf(
            "Cuaca hari ini sangat sejuk dan nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini sangat sejuk dan nyaman.",
        audioToSpeak = "今天天气特别凉爽舒服。"
    ),
    Exercise(
        id = "u45_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "奶奶 心态 依然 很 年轻",
        targetPinyin = "Nǎinai xīntài yīrán hěn niánqīng",
        targetTranslation = "Semangat nenek tetap sangat muda.",
        sentenceWithBlank = "Arti dari 「老」 adalah ________.",
        options = listOf("tua", "rawat inap", "pasien", "keluar RS (sembuh)"),
        correctAnswer = "tua",
        audioToSpeak = "奶奶心态依然很年轻。"
    ),
    Exercise(
        id = "u45_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semangat nenek tetap sangat muda.",
        targetHanzi = "奶奶 心态 依然 很 年轻",
        targetPinyin = "Nǎinai xīntài yīrán hěn niánqīng",
        wordChips = listOf("奶奶:Nǎinai", "年轻:niánqīng", "很:hěn", "依然:yīrán", "心态:xīntài"),
        correctAnswer = "奶奶,心态,依然,很,年轻",
        illustrationRes = 0,
        audioToSpeak = "奶奶心态依然很年轻。"
    ),
    Exercise(
        id = "u45_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cuaca hari ini sangat sejuk dan nyaman.",
        targetHanzi = "今天 天气 特别 凉爽 舒服",
        targetPinyin = "Jīntiān tiānqì tèbié liángshuǎng shūfu",
        wordChips = listOf("天气:tiānqì", "今天:Jīntiān", "特别:tèbié", "舒服:shūfu", "凉爽:liángshuǎng"),
        correctAnswer = "今天,天气,特别,凉爽,舒服",
        audioToSpeak = "今天天气特别凉爽舒服。"
    )
)

val bab45Stage4Part2Exercises = listOf(
    Exercise(
        id = "u45_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年轻",
        targetPinyin = "niánqīng",
        targetTranslation = "muda / belia",
        correctAnswer = "muda / belia",
        audioToSpeak = "年轻",
        pictureOptions = listOf(
            PictureOption("u45_s4_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u45_s4_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u45_s4_p2_p1_1", "muda / belia", "", R.drawable.art_shop_mall, true),
            PictureOption("u45_s4_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u45_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特别",
        targetPinyin = "tèbié",
        targetTranslation = "khusus / sangat",
        correctAnswer = "khusus / sangat",
        audioToSpeak = "特别",
        pictureOptions = listOf(
            PictureOption("u45_s4_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u45_s4_p2_p2_1", "khusus / sangat", "", R.drawable.art_mod_wrong, true),
            PictureOption("u45_s4_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u45_s4_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u45_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s4_p2_q3_pc1_opt3", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s4_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u45_s4_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u45_s4_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u45_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s4_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u45_s4_p2_q3_pc2_opt3", "rawat inap", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s4_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u45_s4_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u45_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p2_q3_1", "年轻", "niánqīng", "muda / belia"),
            MatchPairItem("u45_s4_p2_q3_2", "特别", "tèbié", "khusus / sangat"),
            MatchPairItem("u45_s4_p2_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s4_p2_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "muda / belia",
        sentenceWithBlank = "年轻 (________)",
        targetHanzi = "年轻",
        targetPinyin = "niánqīng",
        correctAnswer = "nianqing",
        keyboardKeys = listOf("n", "i", "a", "q", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "年轻"
    ),
    Exercise(
        id = "u45_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khusus / sangat",
        sentenceWithBlank = "特别 (________)",
        targetHanzi = "特别",
        targetPinyin = "tèbié",
        correctAnswer = "tebie",
        keyboardKeys = listOf("t", "e", "b", "i", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "特别"
    ),
    Exercise(
        id = "u45_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论年轻 还是 年老都 应该养成 每天散步 的好习惯",
        targetPinyin = "Wúlùnniánqīng háishì niánlǎodōu yīnggāiyǎngchéng měitiānsànbù dehǎoxíguàn",
        targetTranslation = "Baik muda maupun tua seharusnya membiasakan jalan santai setiap hari.",
        options = listOf(
            "Baik muda maupun tua seharusnya membiasakan jalan santai setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Baik muda maupun tua seharusnya membiasakan jalan santai setiap hari.",
        audioToSpeak = "无论年轻还是年老都应该养成每天散步的好习惯。"
    ),
    Exercise(
        id = "u45_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这道药膳 鸡汤味道 特别鲜美很 适合 术后补 身体",
        targetPinyin = "Zhèdàoyàoshàn jītāngwèidào tèbiéxiānměihěn shìhé shùhòubǔ shēntǐ",
        targetTranslation = "Sup ayam herbal ini rasanya sangat lezat, cocok memulihkan tubuh pasca operasi.",
        options = listOf(
            "Sup ayam herbal ini rasanya sangat lezat, cocok memulihkan tubuh pasca operasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sup ayam herbal ini rasanya sangat lezat, cocok memulihkan tubuh pasca operasi.",
        audioToSpeak = "这道药膳鸡汤味道特别鲜美很适合术后补身体。"
    ),
    Exercise(
        id = "u45_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "无论年轻 还是 年老都 应该养成 每天散步 的好习惯",
        targetPinyin = "Wúlùnniánqīng háishì niánlǎodōu yīnggāiyǎngchéng měitiānsànbù dehǎoxíguàn",
        targetTranslation = "Baik muda maupun tua seharusnya membiasakan jalan santai setiap hari.",
        sentenceWithBlank = "Baik ________ maupun tua seharusnya membiasakan jalan santai setiap hari.",
        options = listOf("pasien", "keluar RS (sembuh)", "rawat inap", "muda"),
        correctAnswer = "muda",
        audioToSpeak = "无论年轻还是年老都应该养成每天散步的好习惯。"
    ),
    Exercise(
        id = "u45_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baik muda maupun tua seharusnya membiasakan jalan santai setiap hari.",
        targetHanzi = "无论年轻 还是 年老都 应该养成 每天散步 的好习惯",
        targetPinyin = "Wúlùnniánqīng háishì niánlǎodōu yīnggāiyǎngchéng měitiānsànbù dehǎoxíguàn",
        wordChips = listOf("还是:háishì", "每天散步:měitiānsànbù", "无论年轻:Wúlùnniánqīng", "的好习惯:dehǎoxíguàn", "应该养成:yīnggāiyǎngchéng", "年老都:niánlǎodōu"),
        correctAnswer = "无论年轻,还是,年老都,应该养成,每天散步,的好习惯",
        illustrationRes = 0,
        audioToSpeak = "无论年轻还是年老都应该养成每天散步的好习惯。"
    ),
    Exercise(
        id = "u45_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sup ayam herbal ini rasanya sangat lezat, cocok memulihkan tubuh pasca operasi.",
        targetHanzi = "这道药膳 鸡汤味道 特别鲜美很 适合 术后补 身体",
        targetPinyin = "Zhèdàoyàoshàn jītāngwèidào tèbiéxiānměihěn shìhé shùhòubǔ shēntǐ",
        wordChips = listOf("身体:shēntǐ", "适合:shìhé", "特别鲜美很:tèbiéxiānměihěn", "这道药膳:Zhèdàoyàoshàn", "术后补:shùhòubǔ", "鸡汤味道:jītāngwèidào"),
        correctAnswer = "这道药膳,鸡汤味道,特别鲜美很,适合,术后补,身体",
        audioToSpeak = "这道药膳鸡汤味道特别鲜美很适合术后补身体。"
    )
)
