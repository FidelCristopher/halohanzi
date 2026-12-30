package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 264 - Stage 2: Dongeng, Turun-Temurun & Dewa/Luar Biasa
 * Kosakata: 童话 (tónghuà), 相传 (xiāngchuán), 神 (shén)
 */

val bab264Stage2Part1Exercises = listOf(
    Exercise(
        id = "u264_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下雪后的小镇美得像童话世界一样",
        targetPinyin = "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng",
        targetTranslation = "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.",
        dialogueSpeakerText = "相传这棵千年古树是当地居民种下的",
        dialogueSpeakerPinyin = "Xiāngchuán zhèkē qiānnián gǔshù shì dāngdì jūmín zhòngxiàde",
        dialogueBlankIsFirst = true,
        wordChips = listOf("小镇:xiǎozhèn", "后的:hòude", "世界:shìjiè", "像:xiàng", "童话:tónghuà", "一样:yíyàng", "下雪:Xiàxuě", "美得:měide"),
        correctAnswer = "下雪,后的,小镇,美得,像,童话,世界,一样",
        audioToSpeak = "下雪后的小镇美得像童话世界一样。"
    ),
    Exercise(
        id = "u264_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "相传这棵千年古树是当地居民种下的",
        targetPinyin = "Xiāngchuán zhèkē qiānnián gǔshù shì dāngdì jūmín zhòngxiàde",
        targetTranslation = "Menurut cerita turun-temurun, pohon kuno ini ditanam warga setempat.",
        dialogueSpeakerText = "下雪后的小镇美得像童话世界一样",
        dialogueSpeakerPinyin = "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("当地:dāngdì", "种下的:zhòngxiàde", "这棵:zhèkē", "古树:gǔshù", "相传:Xiāngchuán", "居民:jūmín", "是:shì", "千年:qiānnián"),
        correctAnswer = "相传,这棵,千年,古树,是,当地,居民,种下的",
        audioToSpeak = "相传这棵千年古树是当地居民种下的。"
    ),
    Exercise(
        id = "u264_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下雪后的小镇美得像童话世界一样",
        targetPinyin = "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng",
        targetTranslation = "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.",
        sentenceWithBlank = "____ 后的 小镇 美得 像 童话 世界 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下雪:Xiàxuě", "一样:yíyàng", "小镇:xiǎozhèn", "后的:hòude"),
        correctAnswer = "下雪,一样",
        audioToSpeak = "下雪后的小镇美得像童话世界一样。"
    ),
    Exercise(
        id = "u264_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "相传这棵千年古树是当地居民种下的",
        targetPinyin = "Xiāngchuán zhèkē qiānnián gǔshù shì dāngdì jūmín zhòngxiàde",
        targetTranslation = "Menurut cerita turun-temurun, pohon kuno ini ditanam warga setempat.",
        sentenceWithBlank = "____ 这棵 千年 古树 是 当地 居民 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("相传:Xiāngchuán", "种下的:zhòngxiàde", "当地:dāngdì", "这棵:zhèkē"),
        correctAnswer = "相传,种下的",
        audioToSpeak = "相传这棵千年古树是当地居民种下的。"
    ),
    Exercise(
        id = "u264_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "童话",
        targetPinyin = "tónghuà",
        targetTranslation = "cerita dongeng",
        correctAnswer = "cerita dongeng",
        audioToSpeak = "童话",
        pictureOptions = listOf(
            PictureOption("u264_s2_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u264_s2_p1_p1_1", "cerita dongeng", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u264_s2_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u264_s2_p1_p1_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u264_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相传",
        targetPinyin = "xiāngchuán",
        targetTranslation = "menurut legenda turun-temurun",
        correctAnswer = "menurut legenda turun-temurun",
        audioToSpeak = "相传",
        pictureOptions = listOf(
            PictureOption("u264_s2_p1_p2_1", "menurut legenda turun-temurun", "", R.drawable.art_action_search, true),
            PictureOption("u264_s2_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u264_s2_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u264_s2_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u264_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s2_p1_q3_pc1_opt3", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s2_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u264_s2_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u264_s2_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u264_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s2_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u264_s2_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u264_s2_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u264_s2_p1_q3_pc2_opt1", "keyakinan teguh", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u264_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s2_p1_q3_1", "童话", "tónghuà", "cerita dongeng"),
            MatchPairItem("u264_s2_p1_q3_2", "相传", "xiāngchuán", "menurut legenda turun-temurun"),
            MatchPairItem("u264_s2_p1_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s2_p1_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerita dongeng",
        sentenceWithBlank = "童话 (________)",
        targetHanzi = "童话",
        targetPinyin = "tónghuà",
        correctAnswer = "tonghua",
        keyboardKeys = listOf("t", "o", "n", "g", "h", "u", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "童话"
    ),
    Exercise(
        id = "u264_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menurut legenda turun-temurun",
        sentenceWithBlank = "相传 (________)",
        targetHanzi = "相传",
        targetPinyin = "xiāngchuán",
        correctAnswer = "xiangchuan",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "h", "u", "e", "o", "b", "d"),
        audioToSpeak = "相传"
    ),
    Exercise(
        id = "u264_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雪 后的 小镇 美得 像 童话 世界 一样",
        targetPinyin = "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng",
        targetTranslation = "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.",
        options = listOf(
            "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.",
        audioToSpeak = "下雪后的小镇美得像童话世界一样。"
    ),
    Exercise(
        id = "u264_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "相传 这棵 千年 古树 是 当地 居民 种下的",
        targetPinyin = "Xiāngchuán zhèkē qiānnián gǔshù shì dāngdì jūmín zhòngxiàde",
        targetTranslation = "Menurut cerita turun-temurun, pohon kuno ini ditanam warga setempat.",
        options = listOf(
            "Menurut cerita turun-temurun, pohon kuno ini ditanam warga setempat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menurut cerita turun-temurun, pohon kuno ini ditanam warga setempat.",
        audioToSpeak = "相传这棵千年古树是当地居民种下的。"
    ),
    Exercise(
        id = "u264_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下雪 后的 小镇 美得 像 童话 世界 一样",
        targetPinyin = "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng",
        targetTranslation = "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.",
        sentenceWithBlank = "Arti dari 「童话」 adalah ________.",
        options = listOf("cerita dongeng", "keyakinan teguh", "ajaib", "jiwa"),
        correctAnswer = "cerita dongeng",
        audioToSpeak = "下雪后的小镇美得像童话世界一样。"
    ),
    Exercise(
        id = "u264_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.",
        targetHanzi = "下雪 后的 小镇 美得 像 童话 世界 一样",
        targetPinyin = "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng",
        wordChips = listOf("小镇:xiǎozhèn", "后的:hòude", "世界:shìjiè", "像:xiàng", "童话:tónghuà", "一样:yíyàng", "下雪:Xiàxuě", "美得:měide"),
        correctAnswer = "下雪,后的,小镇,美得,像,童话,世界,一样",
        illustrationRes = 0,
        audioToSpeak = "下雪后的小镇美得像童话世界一样。"
    ),
    Exercise(
        id = "u264_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menurut cerita turun-temurun, pohon kuno ini ditanam warga setempat.",
        targetHanzi = "相传 这棵 千年 古树 是 当地 居民 种下的",
        targetPinyin = "Xiāngchuán zhèkē qiānnián gǔshù shì dāngdì jūmín zhòngxiàde",
        wordChips = listOf("当地:dāngdì", "种下的:zhòngxiàde", "这棵:zhèkē", "古树:gǔshù", "相传:Xiāngchuán", "居民:jūmín", "是:shì", "千年:qiānnián"),
        correctAnswer = "相传,这棵,千年,古树,是,当地,居民,种下的",
        audioToSpeak = "相传这棵千年古树是当地居民种下的。"
    )
)

val bab264Stage2Part2Exercises = listOf(
    Exercise(
        id = "u264_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相传",
        targetPinyin = "xiāngchuán",
        targetTranslation = "menurut legenda turun-temurun",
        correctAnswer = "menurut legenda turun-temurun",
        audioToSpeak = "相传",
        pictureOptions = listOf(
            PictureOption("u264_s2_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u264_s2_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u264_s2_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u264_s2_p2_p1_1", "menurut legenda turun-temurun", "", R.drawable.art_action_search, true)
        )
    ),
    Exercise(
        id = "u264_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神",
        targetPinyin = "shén",
        targetTranslation = "dewa / semangat / luar biasa",
        correctAnswer = "dewa / semangat / luar biasa",
        audioToSpeak = "神",
        pictureOptions = listOf(
            PictureOption("u264_s2_p2_p2_1", "dewa / semangat / luar biasa", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u264_s2_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u264_s2_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u264_s2_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u264_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s2_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u264_s2_p2_q3_pc1_opt4", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s2_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u264_s2_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u264_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s2_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u264_s2_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u264_s2_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u264_s2_p2_q3_pc2_opt2", "keyakinan teguh", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u264_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s2_p2_q3_1", "相传", "xiāngchuán", "menurut legenda turun-temurun"),
            MatchPairItem("u264_s2_p2_q3_2", "神", "shén", "dewa / semangat / luar biasa"),
            MatchPairItem("u264_s2_p2_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s2_p2_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menurut legenda turun-temurun",
        sentenceWithBlank = "相传 (________)",
        targetHanzi = "相传",
        targetPinyin = "xiāngchuán",
        correctAnswer = "xiangchuan",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "h", "u", "e", "o", "b", "d"),
        audioToSpeak = "相传"
    ),
    Exercise(
        id = "u264_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dewa / semangat / luar biasa",
        sentenceWithBlank = "神 (________)",
        targetHanzi = "神",
        targetPinyin = "shén",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "神"
    ),
    Exercise(
        id = "u264_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 古代 神 话 故事 充满了 丰富 想象力",
        targetPinyin = "Zhōngguó gǔdài shén huà gùshi chōngmǎnle fēngfù xiǎngxiànglì",
        targetTranslation = "Kisah mitologi kuno Tiongkok penuh dengan imajinasi yang kaya.",
        options = listOf(
            "Kisah mitologi kuno Tiongkok penuh dengan imajinasi yang kaya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kisah mitologi kuno Tiongkok penuh dengan imajinasi yang kaya.",
        audioToSpeak = "中国古代神话故事充满了丰富想象力。"
    ),
    Exercise(
        id = "u264_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 每天 晚上 都给 孩子 讲 童话 故事",
        targetPinyin = "Bàba měitiān wǎnshang dōugěi háizi jiǎng tónghuà gùshi",
        targetTranslation = "Ayah setiap malam membacakan cerita dongeng untuk anak.",
        options = listOf(
            "Ayah setiap malam membacakan cerita dongeng untuk anak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah setiap malam membacakan cerita dongeng untuk anak.",
        audioToSpeak = "爸爸每天晚上都给孩子讲童话故事。"
    ),
    Exercise(
        id = "u264_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "中国 古代 神 话 故事 充满了 丰富 想象力",
        targetPinyin = "Zhōngguó gǔdài shén huà gùshi chōngmǎnle fēngfù xiǎngxiànglì",
        targetTranslation = "Kisah mitologi kuno Tiongkok penuh dengan imajinasi yang kaya.",
        sentenceWithBlank = "Arti dari 「相传」 adalah ________.",
        options = listOf("ajaib", "jiwa", "keyakinan teguh", "menurut legenda turun-temurun"),
        correctAnswer = "menurut legenda turun-temurun",
        audioToSpeak = "中国古代神话故事充满了丰富想象力。"
    ),
    Exercise(
        id = "u264_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kisah mitologi kuno Tiongkok penuh dengan imajinasi yang kaya.",
        targetHanzi = "中国 古代 神 话 故事 充满了 丰富 想象力",
        targetPinyin = "Zhōngguó gǔdài shén huà gùshi chōngmǎnle fēngfù xiǎngxiànglì",
        wordChips = listOf("充满了:chōngmǎnle", "古代:gǔdài", "想象力:xiǎngxiànglì", "神:shén", "话:huà", "丰富:fēngfù", "中国:Zhōngguó", "故事:gùshi"),
        correctAnswer = "中国,古代,神,话,故事,充满了,丰富,想象力",
        illustrationRes = 0,
        audioToSpeak = "中国古代神话故事充满了丰富想象力。"
    ),
    Exercise(
        id = "u264_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayah setiap malam membacakan cerita dongeng untuk anak.",
        targetHanzi = "爸爸 每天 晚上 都给 孩子 讲 童话 故事",
        targetPinyin = "Bàba měitiān wǎnshang dōugěi háizi jiǎng tónghuà gùshi",
        wordChips = listOf("孩子:háizi", "童话:tónghuà", "每天:měitiān", "晚上:wǎnshang", "故事:gùshi", "都给:dōugěi", "讲:jiǎng", "爸爸:Bàba"),
        correctAnswer = "爸爸,每天,晚上,都给,孩子,讲,童话,故事",
        audioToSpeak = "爸爸每天晚上都给孩子讲童话故事。"
    )
)
