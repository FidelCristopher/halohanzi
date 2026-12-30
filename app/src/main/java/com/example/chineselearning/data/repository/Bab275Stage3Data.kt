package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 275 - Stage 3: Kutub Utara, Antartika & Dua Kutub
 * Kosakata: 北极 (běijí), 南极洲 (Nánjízhōu), 两极 (liǎngjí)
 */

val bab275Stage3Part1Exercises = listOf(
    Exercise(
        id = "u275_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "去北极亲眼看一次极光是我的梦想",
        targetPinyin = "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng",
        targetTranslation = "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.",
        dialogueSpeakerText = "南极洲终年冰雪覆盖生活着可爱的企鹅",
        dialogueSpeakerPinyin = "Nánjízhōu zhōngnián bīngxuě fùgài shēnghuó zhe kě'àide qǐ'é",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去北极:Qùběijí", "极光:jíguāng", "一次:yícì", "是我:shìwǒ", "看:kàn", "梦想:mèngxiǎng", "的:de", "亲眼:qīnyǎn"),
        correctAnswer = "去北极,亲眼,看,一次,极光,是我,的,梦想",
        audioToSpeak = "去北极亲眼看一次极光是我的梦想。"
    ),
    Exercise(
        id = "u275_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "南极洲终年冰雪覆盖生活着可爱的企鹅",
        targetPinyin = "Nánjízhōu zhōngnián bīngxuě fùgài shēnghuó zhe kě'àide qǐ'é",
        targetTranslation = "Antartika sepanjang tahun tertutup es dan dihuni penguin yang lucu.",
        dialogueSpeakerText = "去北极亲眼看一次极光是我的梦想",
        dialogueSpeakerPinyin = "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("覆盖:fùgài", "生活:shēnghuó", "企鹅:qǐ'é", "冰雪:bīngxuě", "可爱的:kě'àide", "南极洲:Nánjízhōu", "终年:zhōngnián", "着:zhe"),
        correctAnswer = "南极洲,终年,冰雪,覆盖,生活,着,可爱的,企鹅",
        audioToSpeak = "南极洲终年冰雪覆盖生活着可爱的企鹅。"
    ),
    Exercise(
        id = "u275_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "去北极亲眼看一次极光是我的梦想",
        targetPinyin = "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng",
        targetTranslation = "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.",
        sentenceWithBlank = "____ 亲眼 看 一次 极光 是我 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("去北极:Qùběijí", "梦想:mèngxiǎng", "极光:jíguāng", "一次:yícì"),
        correctAnswer = "去北极,梦想",
        audioToSpeak = "去北极亲眼看一次极光是我的梦想。"
    ),
    Exercise(
        id = "u275_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "南极洲终年冰雪覆盖生活着可爱的企鹅",
        targetPinyin = "Nánjízhōu zhōngnián bīngxuě fùgài shēnghuó zhe kě'àide qǐ'é",
        targetTranslation = "Antartika sepanjang tahun tertutup es dan dihuni penguin yang lucu.",
        sentenceWithBlank = "____ 终年 冰雪 覆盖 生活 着 可爱的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("南极洲:Nánjízhōu", "企鹅:qǐ'é", "覆盖:fùgài", "生活:shēnghuó"),
        correctAnswer = "南极洲,企鹅",
        audioToSpeak = "南极洲终年冰雪覆盖生活着可爱的企鹅。"
    ),
    Exercise(
        id = "u275_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北极",
        targetPinyin = "běijí",
        targetTranslation = "Kutub Utara",
        correctAnswer = "Kutub Utara",
        audioToSpeak = "北极",
        pictureOptions = listOf(
            PictureOption("u275_s3_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u275_s3_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u275_s3_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u275_s3_p1_p1_1", "Kutub Utara", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u275_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南极洲",
        targetPinyin = "Nánjízhōu",
        targetTranslation = "Benua Antartika",
        correctAnswer = "Benua Antartika",
        audioToSpeak = "南极洲",
        pictureOptions = listOf(
            PictureOption("u275_s3_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u275_s3_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u275_s3_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u275_s3_p1_p2_1", "Benua Antartika", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u275_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s3_p1_q3_pc1_opt2", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s3_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u275_s3_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u275_s3_p1_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u275_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s3_p1_q3_pc2_opt3", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s3_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u275_s3_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u275_s3_p1_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u275_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s3_p1_q3_1", "北极", "běijí", "Kutub Utara"),
            MatchPairItem("u275_s3_p1_q3_2", "南极洲", "Nánjízhōu", "Benua Antartika"),
            MatchPairItem("u275_s3_p1_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s3_p1_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kutub Utara",
        sentenceWithBlank = "北极 (________)",
        targetHanzi = "北极",
        targetPinyin = "běijí",
        correctAnswer = "beiji",
        keyboardKeys = listOf("b", "e", "i", "j", "a", "o", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "北极"
    ),
    Exercise(
        id = "u275_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Benua Antartika",
        sentenceWithBlank = "南极洲 (________)",
        targetHanzi = "南极洲",
        targetPinyin = "Nánjízhōu",
        correctAnswer = "nanjizhou",
        keyboardKeys = listOf("n", "a", "j", "i", "z", "h", "o", "u", "e", "b", "d", "g"),
        audioToSpeak = "南极洲"
    ),
    Exercise(
        id = "u275_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去北极 亲眼 看 一次 极光 是我 的 梦想",
        targetPinyin = "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng",
        targetTranslation = "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.",
        options = listOf(
            "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.",
        audioToSpeak = "去北极亲眼看一次极光是我的梦想。"
    ),
    Exercise(
        id = "u275_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "南极洲 终年 冰雪 覆盖 生活 着 可爱的 企鹅",
        targetPinyin = "Nánjízhōu zhōngnián bīngxuě fùgài shēnghuó zhe kě'àide qǐ'é",
        targetTranslation = "Antartika sepanjang tahun tertutup es dan dihuni penguin yang lucu.",
        options = listOf(
            "Antartika sepanjang tahun tertutup es dan dihuni penguin yang lucu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Antartika sepanjang tahun tertutup es dan dihuni penguin yang lucu.",
        audioToSpeak = "南极洲终年冰雪覆盖生活着可爱的企鹅。"
    ),
    Exercise(
        id = "u275_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "去北极 亲眼 看 一次 极光 是我 的 梦想",
        targetPinyin = "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng",
        targetTranslation = "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.",
        sentenceWithBlank = "Pergi ke ________ melihat aurora langsung adalah impian saya.",
        options = listOf("menguasai dengan mahir", "Kutub Utara", "tingkatan", "konsisten"),
        correctAnswer = "Kutub Utara",
        audioToSpeak = "去北极亲眼看一次极光是我的梦想。"
    ),
    Exercise(
        id = "u275_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.",
        targetHanzi = "去北极 亲眼 看 一次 极光 是我 的 梦想",
        targetPinyin = "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng",
        wordChips = listOf("去北极:Qùběijí", "极光:jíguāng", "一次:yícì", "是我:shìwǒ", "看:kàn", "梦想:mèngxiǎng", "的:de", "亲眼:qīnyǎn"),
        correctAnswer = "去北极,亲眼,看,一次,极光,是我,的,梦想",
        illustrationRes = 0,
        audioToSpeak = "去北极亲眼看一次极光是我的梦想。"
    ),
    Exercise(
        id = "u275_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Antartika sepanjang tahun tertutup es dan dihuni penguin yang lucu.",
        targetHanzi = "南极洲 终年 冰雪 覆盖 生活 着 可爱的 企鹅",
        targetPinyin = "Nánjízhōu zhōngnián bīngxuě fùgài shēnghuó zhe kě'àide qǐ'é",
        wordChips = listOf("覆盖:fùgài", "生活:shēnghuó", "企鹅:qǐ'é", "冰雪:bīngxuě", "可爱的:kě'àide", "南极洲:Nánjízhōu", "终年:zhōngnián", "着:zhe"),
        correctAnswer = "南极洲,终年,冰雪,覆盖,生活,着,可爱的,企鹅",
        audioToSpeak = "南极洲终年冰雪覆盖生活着可爱的企鹅。"
    )
)

val bab275Stage3Part2Exercises = listOf(
    Exercise(
        id = "u275_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南极洲",
        targetPinyin = "Nánjízhōu",
        targetTranslation = "Benua Antartika",
        correctAnswer = "Benua Antartika",
        audioToSpeak = "南极洲",
        pictureOptions = listOf(
            PictureOption("u275_s3_p2_p1_1", "Benua Antartika", "", R.drawable.art_city_village, true),
            PictureOption("u275_s3_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u275_s3_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u275_s3_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u275_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "两极",
        targetPinyin = "liǎngjí",
        targetTranslation = "kedua kutub bumi",
        correctAnswer = "kedua kutub bumi",
        audioToSpeak = "两极",
        pictureOptions = listOf(
            PictureOption("u275_s3_p2_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u275_s3_p2_p2_1", "kedua kutub bumi", "", R.drawable.art_city_village, true),
            PictureOption("u275_s3_p2_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u275_s3_p2_p2_3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u275_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s3_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u275_s3_p2_q3_pc1_opt4", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s3_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u275_s3_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u275_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s3_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u275_s3_p2_q3_pc2_opt2", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s3_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u275_s3_p2_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u275_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s3_p2_q3_1", "南极洲", "Nánjízhōu", "Benua Antartika"),
            MatchPairItem("u275_s3_p2_q3_2", "两极", "liǎngjí", "kedua kutub bumi"),
            MatchPairItem("u275_s3_p2_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s3_p2_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Benua Antartika",
        sentenceWithBlank = "南极洲 (________)",
        targetHanzi = "南极洲",
        targetPinyin = "Nánjízhōu",
        correctAnswer = "nanjizhou",
        keyboardKeys = listOf("n", "a", "j", "i", "z", "h", "o", "u", "e", "b", "d", "g"),
        audioToSpeak = "南极洲"
    ),
    Exercise(
        id = "u275_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedua kutub bumi",
        sentenceWithBlank = "两极 (________)",
        targetHanzi = "两极",
        targetPinyin = "liǎngjí",
        correctAnswer = "liangji",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "j", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "两极"
    ),
    Exercise(
        id = "u275_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全球 变暖 导致 地球 两极的 冰川 逐渐 融化",
        targetPinyin = "Quánqiú biànnuǎn dǎozhì dìqiú liǎngjíde bīngchuān zhújiàn rónghuà",
        targetTranslation = "Pemanasan global menyebabkan gletser di kedua kutub perlahan mencair.",
        options = listOf(
            "Pemanasan global menyebabkan gletser di kedua kutub perlahan mencair.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemanasan global menyebabkan gletser di kedua kutub perlahan mencair.",
        audioToSpeak = "全球变暖导致地球两极的冰川逐渐融化。"
    ),
    Exercise(
        id = "u275_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "纪录片 拍摄 了 北极 熊在 冰面 上 奔跑",
        targetPinyin = "Jìlùpiàn pāishè le běijí xióngzài bīngmiàn shàng bēnpǎo",
        targetTranslation = "Dokumenter itu merekam beruang kutub berlari di atas es.",
        options = listOf(
            "Dokumenter itu merekam beruang kutub berlari di atas es.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dokumenter itu merekam beruang kutub berlari di atas es.",
        audioToSpeak = "纪录片拍摄了北极熊在冰面上奔跑。"
    ),
    Exercise(
        id = "u275_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "全球 变暖 导致 地球 两极的 冰川 逐渐 融化",
        targetPinyin = "Quánqiú biànnuǎn dǎozhì dìqiú liǎngjíde bīngchuān zhújiàn rónghuà",
        targetTranslation = "Pemanasan global menyebabkan gletser di kedua kutub perlahan mencair.",
        sentenceWithBlank = "Arti dari 「南极洲」 adalah ________.",
        options = listOf("Benua Antartika", "konsisten", "tingkatan", "menguasai dengan mahir"),
        correctAnswer = "Benua Antartika",
        audioToSpeak = "全球变暖导致地球两极的冰川逐渐融化。"
    ),
    Exercise(
        id = "u275_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemanasan global menyebabkan gletser di kedua kutub perlahan mencair.",
        targetHanzi = "全球 变暖 导致 地球 两极的 冰川 逐渐 融化",
        targetPinyin = "Quánqiú biànnuǎn dǎozhì dìqiú liǎngjíde bīngchuān zhújiàn rónghuà",
        wordChips = listOf("地球:dìqiú", "逐渐:zhújiàn", "变暖:biànnuǎn", "全球:Quánqiú", "导致:dǎozhì", "融化:rónghuà", "冰川:bīngchuān", "两极的:liǎngjíde"),
        correctAnswer = "全球,变暖,导致,地球,两极的,冰川,逐渐,融化",
        illustrationRes = 0,
        audioToSpeak = "全球变暖导致地球两极的冰川逐渐融化。"
    ),
    Exercise(
        id = "u275_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dokumenter itu merekam beruang kutub berlari di atas es.",
        targetHanzi = "纪录片 拍摄 了 北极 熊在 冰面 上 奔跑",
        targetPinyin = "Jìlùpiàn pāishè le běijí xióngzài bīngmiàn shàng bēnpǎo",
        wordChips = listOf("熊在:xióngzài", "冰面:bīngmiàn", "拍摄:pāishè", "了:le", "奔跑:bēnpǎo", "北极:běijí", "上:shàng", "纪录片:Jìlùpiàn"),
        correctAnswer = "纪录片,拍摄,了,北极,熊在,冰面,上,奔跑",
        audioToSpeak = "纪录片拍摄了北极熊在冰面上奔跑。"
    )
)
