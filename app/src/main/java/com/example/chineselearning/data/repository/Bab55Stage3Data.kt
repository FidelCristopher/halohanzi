package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 55 - Stage 3: Bersama-sama, Selalu & Selalu (Ganda)
 * Kosakata: 一块儿 (yíkuàir), 总 (zǒng), 总是 (zǒngshì)
 */

val bab55Stage3Part1Exercises = listOf(
    Exercise(
        id = "u55_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下班后咱们一块儿吃晚饭",
        targetPinyin = "Xiàbānhòu zánmen yíkuàir chī wǎnfàn",
        targetTranslation = "Sepulang kerja kita makan malam bersama-sama yuk.",
        dialogueSpeakerText = "她总是面带微笑非常亲切",
        dialogueSpeakerPinyin = "Tāzǒngshì miàndài wēixiào fēicháng qīnqiè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("下班后:Xiàbānhòu", "晚饭:wǎnfàn", "咱们:zánmen", "吃:chī", "一块儿:yíkuàir"),
        correctAnswer = "下班后,咱们,一块儿,吃,晚饭",
        audioToSpeak = "下班后咱们一块儿吃晚饭。"
    ),
    Exercise(
        id = "u55_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她总是面带微笑非常亲切",
        targetPinyin = "Tāzǒngshì miàndài wēixiào fēicháng qīnqiè",
        targetTranslation = "Ia selalu tersenyum dan sangat ramah.",
        dialogueSpeakerText = "下班后咱们一块儿吃晚饭",
        dialogueSpeakerPinyin = "Xiàbānhòu zánmen yíkuàir chī wǎnfàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("她总是:Tāzǒngshì", "非常:fēicháng", "微笑:wēixiào", "面带:miàndài", "亲切:qīnqiè"),
        correctAnswer = "她总是,面带,微笑,非常,亲切",
        audioToSpeak = "她总是面带微笑非常亲切。"
    ),
    Exercise(
        id = "u55_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下班后咱们一块儿吃晚饭",
        targetPinyin = "Xiàbānhòu zánmen yíkuàir chī wǎnfàn",
        targetTranslation = "Sepulang kerja kita makan malam bersama-sama yuk.",
        sentenceWithBlank = "____ 咱们 一块儿 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下班后:Xiàbānhòu", "晚饭:wǎnfàn", "咱们:zánmen", "吃:chī"),
        correctAnswer = "下班后,晚饭",
        audioToSpeak = "下班后咱们一块儿吃晚饭。"
    ),
    Exercise(
        id = "u55_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她总是面带微笑非常亲切",
        targetPinyin = "Tāzǒngshì miàndài wēixiào fēicháng qīnqiè",
        targetTranslation = "Ia selalu tersenyum dan sangat ramah.",
        sentenceWithBlank = "____ 面带 微笑 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她总是:Tāzǒngshì", "亲切:qīnqiè", "非常:fēicháng", "微笑:wēixiào"),
        correctAnswer = "她总是,亲切",
        audioToSpeak = "她总是面带微笑非常亲切。"
    ),
    Exercise(
        id = "u55_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一块儿",
        targetPinyin = "yíkuàir",
        targetTranslation = "bersama-sama",
        correctAnswer = "bersama-sama",
        audioToSpeak = "一块儿",
        pictureOptions = listOf(
            PictureOption("u55_s3_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u55_s3_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u55_s3_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u55_s3_p1_p1_1", "bersama-sama", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u55_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总",
        targetPinyin = "zǒng",
        targetTranslation = "selalu / pasti",
        correctAnswer = "selalu / pasti",
        audioToSpeak = "总",
        pictureOptions = listOf(
            PictureOption("u55_s3_p1_p2_1", "selalu / pasti", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s3_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u55_s3_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u55_s3_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u55_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s3_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u55_s3_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u55_s3_p1_q3_pc1_opt2", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s3_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u55_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s3_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u55_s3_p1_q3_pc2_opt1", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s3_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u55_s3_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u55_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s3_p1_q3_1", "一块儿", "yíkuàir", "bersama-sama"),
            MatchPairItem("u55_s3_p1_q3_2", "总", "zǒng", "selalu / pasti"),
            MatchPairItem("u55_s3_p1_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s3_p1_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersama-sama",
        sentenceWithBlank = "一块儿 (________)",
        targetHanzi = "一块儿",
        targetPinyin = "yíkuàir",
        correctAnswer = "yikuair",
        keyboardKeys = listOf("y", "i", "k", "u", "a", "r", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "一块儿"
    ),
    Exercise(
        id = "u55_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selalu / pasti",
        sentenceWithBlank = "总 (________)",
        targetHanzi = "总",
        targetPinyin = "zǒng",
        correctAnswer = "zong",
        keyboardKeys = listOf("z", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "总"
    ),
    Exercise(
        id = "u55_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下班后 咱们 一块儿 吃 晚饭",
        targetPinyin = "Xiàbānhòu zánmen yíkuàir chī wǎnfàn",
        targetTranslation = "Sepulang kerja kita makan malam bersama-sama yuk.",
        options = listOf(
            "Sepulang kerja kita makan malam bersama-sama yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepulang kerja kita makan malam bersama-sama yuk.",
        audioToSpeak = "下班后咱们一块儿吃晚饭。"
    ),
    Exercise(
        id = "u55_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她总是 面带 微笑 非常 亲切",
        targetPinyin = "Tāzǒngshì miàndài wēixiào fēicháng qīnqiè",
        targetTranslation = "Ia selalu tersenyum dan sangat ramah.",
        options = listOf(
            "Ia selalu tersenyum dan sangat ramah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia selalu tersenyum dan sangat ramah.",
        audioToSpeak = "她总是面带微笑非常亲切。"
    ),
    Exercise(
        id = "u55_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下班后 咱们 一块儿 吃 晚饭",
        targetPinyin = "Xiàbānhòu zánmen yíkuàir chī wǎnfàn",
        targetTranslation = "Sepulang kerja kita makan malam bersama-sama yuk.",
        sentenceWithBlank = "Sepulang kerja kita makan malam ________ yuk.",
        options = listOf("terus-menerus", "bersama-sama", "utama", "umumnya"),
        correctAnswer = "bersama-sama",
        audioToSpeak = "下班后咱们一块儿吃晚饭。"
    ),
    Exercise(
        id = "u55_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepulang kerja kita makan malam bersama-sama yuk.",
        targetHanzi = "下班后 咱们 一块儿 吃 晚饭",
        targetPinyin = "Xiàbānhòu zánmen yíkuàir chī wǎnfàn",
        wordChips = listOf("下班后:Xiàbānhòu", "晚饭:wǎnfàn", "咱们:zánmen", "吃:chī", "一块儿:yíkuàir"),
        correctAnswer = "下班后,咱们,一块儿,吃,晚饭",
        illustrationRes = 0,
        audioToSpeak = "下班后咱们一块儿吃晚饭。"
    ),
    Exercise(
        id = "u55_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ia selalu tersenyum dan sangat ramah.",
        targetHanzi = "她总是 面带 微笑 非常 亲切",
        targetPinyin = "Tāzǒngshì miàndài wēixiào fēicháng qīnqiè",
        wordChips = listOf("她总是:Tāzǒngshì", "非常:fēicháng", "微笑:wēixiào", "面带:miàndài", "亲切:qīnqiè"),
        correctAnswer = "她总是,面带,微笑,非常,亲切",
        audioToSpeak = "她总是面带微笑非常亲切。"
    )
)

val bab55Stage3Part2Exercises = listOf(
    Exercise(
        id = "u55_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总",
        targetPinyin = "zǒng",
        targetTranslation = "selalu / pasti",
        correctAnswer = "selalu / pasti",
        audioToSpeak = "总",
        pictureOptions = listOf(
            PictureOption("u55_s3_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u55_s3_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u55_s3_p2_p1_1", "selalu / pasti", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s3_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u55_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总是",
        targetPinyin = "zǒngshì",
        targetTranslation = "selalu",
        correctAnswer = "selalu",
        audioToSpeak = "总是",
        pictureOptions = listOf(
            PictureOption("u55_s3_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u55_s3_p2_p2_1", "selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u55_s3_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u55_s3_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u55_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s3_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u55_s3_p2_q3_pc1_opt4", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s3_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u55_s3_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u55_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s3_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u55_s3_p2_q3_pc2_opt1", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s3_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u55_s3_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u55_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s3_p2_q3_1", "总", "zǒng", "selalu / pasti"),
            MatchPairItem("u55_s3_p2_q3_2", "总是", "zǒngshì", "selalu"),
            MatchPairItem("u55_s3_p2_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s3_p2_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selalu / pasti",
        sentenceWithBlank = "总 (________)",
        targetHanzi = "总",
        targetPinyin = "zǒng",
        correctAnswer = "zong",
        keyboardKeys = listOf("z", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "总"
    ),
    Exercise(
        id = "u55_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selalu",
        sentenceWithBlank = "总是 (________)",
        targetHanzi = "总是",
        targetPinyin = "zǒngshì",
        correctAnswer = "zongshi",
        keyboardKeys = listOf("z", "o", "n", "g", "s", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "总是"
    ),
    Exercise(
        id = "u55_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要方向 对了肯下 功夫努力 总会看到 满意的 成果",
        targetPinyin = "Zhǐyàofāngxiàng duìlekěnxià gōngfunǔlì zǒnghuìkàndào mǎnyìde chéngguǒ",
        targetTranslation = "Asalkan arahnya tepat dan mau berusaha keras, pasti akan terlihat hasil memuaskan.",
        options = listOf(
            "Asalkan arahnya tepat dan mau berusaha keras, pasti akan terlihat hasil memuaskan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asalkan arahnya tepat dan mau berusaha keras, pasti akan terlihat hasil memuaskan.",
        audioToSpeak = "只要方向对了肯下功夫努力总会看到满意的成果。"
    ),
    Exercise(
        id = "u55_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末约上 三五好友 一块儿 爬山拍照 真是特别 放松",
        targetPinyin = "Zhōumòyuēshàng sānwǔhǎoyǒu yíkuàir páshānpāizhào zhēnshìtèbié fàngsōng",
        targetTranslation = "Akhir pekan mengajak beberapa sahabat mendaki dan berfoto bersama sungguh menenangkan.",
        options = listOf(
            "Akhir pekan mengajak beberapa sahabat mendaki dan berfoto bersama sungguh menenangkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan mengajak beberapa sahabat mendaki dan berfoto bersama sungguh menenangkan.",
        audioToSpeak = "周末约上三五好友一块儿爬山拍照真是特别放松。"
    ),
    Exercise(
        id = "u55_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只要方向 对了肯下 功夫努力 总会看到 满意的 成果",
        targetPinyin = "Zhǐyàofāngxiàng duìlekěnxià gōngfunǔlì zǒnghuìkàndào mǎnyìde chéngguǒ",
        targetTranslation = "Asalkan arahnya tepat dan mau berusaha keras, pasti akan terlihat hasil memuaskan.",
        sentenceWithBlank = "Arti dari 「总」 adalah ________.",
        options = listOf("terus-menerus", "umumnya", "selalu", "utama"),
        correctAnswer = "selalu",
        audioToSpeak = "只要方向对了肯下功夫努力总会看到满意的成果。"
    ),
    Exercise(
        id = "u55_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asalkan arahnya tepat dan mau berusaha keras, pasti akan terlihat hasil memuaskan.",
        targetHanzi = "只要方向 对了肯下 功夫努力 总会看到 满意的 成果",
        targetPinyin = "Zhǐyàofāngxiàng duìlekěnxià gōngfunǔlì zǒnghuìkàndào mǎnyìde chéngguǒ",
        wordChips = listOf("对了肯下:duìlekěnxià", "功夫努力:gōngfunǔlì", "成果:chéngguǒ", "满意的:mǎnyìde", "总会看到:zǒnghuìkàndào", "只要方向:Zhǐyàofāngxiàng"),
        correctAnswer = "只要方向,对了肯下,功夫努力,总会看到,满意的,成果",
        illustrationRes = 0,
        audioToSpeak = "只要方向对了肯下功夫努力总会看到满意的成果。"
    ),
    Exercise(
        id = "u55_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan mengajak beberapa sahabat mendaki dan berfoto bersama sungguh menenangkan.",
        targetHanzi = "周末约上 三五好友 一块儿 爬山拍照 真是特别 放松",
        targetPinyin = "Zhōumòyuēshàng sānwǔhǎoyǒu yíkuàir páshānpāizhào zhēnshìtèbié fàngsōng",
        wordChips = listOf("真是特别:zhēnshìtèbié", "周末约上:Zhōumòyuēshàng", "三五好友:sānwǔhǎoyǒu", "爬山拍照:páshānpāizhào", "一块儿:yíkuàir", "放松:fàngsōng"),
        correctAnswer = "周末约上,三五好友,一块儿,爬山拍照,真是特别,放松",
        audioToSpeak = "周末约上三五好友一块儿爬山拍照真是特别放松。"
    )
)
