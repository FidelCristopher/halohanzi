package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 268 - Stage 7: Bantal & Lidah
 * Kosakata: 枕头 (zhěntou), 舌头 (shétou)
 */

val bab268Stage7Part1Exercises = listOf(
    Exercise(
        id = "u268_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "换了一个记忆棉枕头昨晚睡得特别香",
        targetPinyin = "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng",
        targetTranslation = "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.",
        dialogueSpeakerText = "汤太烫喝得太急不小心烫到舌头了",
        dialogueSpeakerPinyin = "Tāng tàitàng hēde tàijí bùxiǎoxīn tàngdào shétou le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("香:xiāng", "特别:tèbié", "枕头:zhěntou", "记忆棉:jìyìmián", "一个:yígè", "换了:Huànle", "睡得:shuìde", "昨晚:zuówǎn"),
        correctAnswer = "换了,一个,记忆棉,枕头,昨晚,睡得,特别,香",
        audioToSpeak = "换了一个记忆棉枕头昨晚睡得特别香。"
    ),
    Exercise(
        id = "u268_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "汤太烫喝得太急不小心烫到舌头了",
        targetPinyin = "Tāng tàitàng hēde tàijí bùxiǎoxīn tàngdào shétou le",
        targetTranslation = "Supnya terlalu panas, diminum terburu-buru jadi lidah kepanasan.",
        dialogueSpeakerText = "换了一个记忆棉枕头昨晚睡得特别香",
        dialogueSpeakerPinyin = "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不小心:bùxiǎoxīn", "舌头:shétou", "汤:Tāng", "太急:tàijí", "喝得:hēde", "烫到:tàngdào", "太烫:tàitàng", "了:le"),
        correctAnswer = "汤,太烫,喝得,太急,不小心,烫到,舌头,了",
        audioToSpeak = "汤太烫喝得太急不小心烫到舌头了。"
    ),
    Exercise(
        id = "u268_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "换了一个记忆棉枕头昨晚睡得特别香",
        targetPinyin = "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng",
        targetTranslation = "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.",
        sentenceWithBlank = "____ 一个 记忆棉 枕头 昨晚 睡得 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("换了:Huànle", "香:xiāng", "特别:tèbié", "枕头:zhěntou"),
        correctAnswer = "换了,香",
        audioToSpeak = "换了一个记忆棉枕头昨晚睡得特别香。"
    ),
    Exercise(
        id = "u268_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "汤太烫喝得太急不小心烫到舌头了",
        targetPinyin = "Tāng tàitàng hēde tàijí bùxiǎoxīn tàngdào shétou le",
        targetTranslation = "Supnya terlalu panas, diminum terburu-buru jadi lidah kepanasan.",
        sentenceWithBlank = "____ 太烫 喝得 太急 不小心 烫到 舌头 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("汤:Tāng", "了:le", "不小心:bùxiǎoxīn", "舌头:shétou"),
        correctAnswer = "汤,了",
        audioToSpeak = "汤太烫喝得太急不小心烫到舌头了。"
    ),
    Exercise(
        id = "u268_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "枕头",
        targetPinyin = "zhěntou",
        targetTranslation = "bantal",
        correctAnswer = "bantal",
        audioToSpeak = "枕头",
        pictureOptions = listOf(
            PictureOption("u268_s7_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u268_s7_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u268_s7_p1_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u268_s7_p1_p1_1", "bantal", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u268_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舌头",
        targetPinyin = "shétou",
        targetTranslation = "lidah",
        correctAnswer = "lidah",
        audioToSpeak = "舌头",
        pictureOptions = listOf(
            PictureOption("u268_s7_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u268_s7_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u268_s7_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u268_s7_p1_p2_1", "lidah", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u268_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s7_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u268_s7_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u268_s7_p1_q3_pc1_opt3", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s7_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u268_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s7_p1_q3_pc2_opt2", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s7_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u268_s7_p1_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u268_s7_p1_q3_pc2_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u268_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s7_p1_q3_1", "枕头", "zhěntou", "bantal"),
            MatchPairItem("u268_s7_p1_q3_2", "舌头", "shétou", "lidah"),
            MatchPairItem("u268_s7_p1_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s7_p1_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bantal",
        sentenceWithBlank = "枕头 (________)",
        targetHanzi = "枕头",
        targetPinyin = "zhěntou",
        correctAnswer = "zhentou",
        keyboardKeys = listOf("z", "h", "e", "n", "t", "o", "u", "a", "i", "b", "d", "g"),
        audioToSpeak = "枕头"
    ),
    Exercise(
        id = "u268_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lidah",
        sentenceWithBlank = "舌头 (________)",
        targetHanzi = "舌头",
        targetPinyin = "shétou",
        correctAnswer = "shetou",
        keyboardKeys = listOf("s", "h", "e", "t", "o", "u", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "舌头"
    ),
    Exercise(
        id = "u268_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "换了 一个 记忆棉 枕头 昨晚 睡得 特别 香",
        targetPinyin = "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng",
        targetTranslation = "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.",
        options = listOf(
            "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.",
        audioToSpeak = "换了一个记忆棉枕头昨晚睡得特别香。"
    ),
    Exercise(
        id = "u268_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汤 太烫 喝得 太急 不小心 烫到 舌头 了",
        targetPinyin = "Tāng tàitàng hēde tàijí bùxiǎoxīn tàngdào shétou le",
        targetTranslation = "Supnya terlalu panas, diminum terburu-buru jadi lidah kepanasan.",
        options = listOf(
            "Supnya terlalu panas, diminum terburu-buru jadi lidah kepanasan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Supnya terlalu panas, diminum terburu-buru jadi lidah kepanasan.",
        audioToSpeak = "汤太烫喝得太急不小心烫到舌头了。"
    ),
    Exercise(
        id = "u268_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "换了 一个 记忆棉 枕头 昨晚 睡得 特别 香",
        targetPinyin = "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng",
        targetTranslation = "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.",
        sentenceWithBlank = "Mengganti ________ busa memori membuat tidur semalam sangat nyenyak.",
        options = listOf("ekstrem", "sangat amat", "bantal", "hebat"),
        correctAnswer = "bantal",
        audioToSpeak = "换了一个记忆棉枕头昨晚睡得特别香。"
    ),
    Exercise(
        id = "u268_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.",
        targetHanzi = "换了 一个 记忆棉 枕头 昨晚 睡得 特别 香",
        targetPinyin = "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng",
        wordChips = listOf("香:xiāng", "特别:tèbié", "枕头:zhěntou", "记忆棉:jìyìmián", "一个:yígè", "换了:Huànle", "睡得:shuìde", "昨晚:zuówǎn"),
        correctAnswer = "换了,一个,记忆棉,枕头,昨晚,睡得,特别,香",
        illustrationRes = 0,
        audioToSpeak = "换了一个记忆棉枕头昨晚睡得特别香。"
    ),
    Exercise(
        id = "u268_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Supnya terlalu panas, diminum terburu-buru jadi lidah kepanasan.",
        targetHanzi = "汤 太烫 喝得 太急 不小心 烫到 舌头 了",
        targetPinyin = "Tāng tàitàng hēde tàijí bùxiǎoxīn tàngdào shétou le",
        wordChips = listOf("不小心:bùxiǎoxīn", "舌头:shétou", "汤:Tāng", "太急:tàijí", "喝得:hēde", "烫到:tàngdào", "太烫:tàitàng", "了:le"),
        correctAnswer = "汤,太烫,喝得,太急,不小心,烫到,舌头,了",
        audioToSpeak = "汤太烫喝得太急不小心烫到舌头了。"
    )
)

val bab268Stage7Part2Exercises = listOf(
    Exercise(
        id = "u268_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "枕头",
        targetPinyin = "zhěntou",
        targetTranslation = "bantal",
        correctAnswer = "bantal",
        audioToSpeak = "枕头",
        pictureOptions = listOf(
            PictureOption("u268_s7_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u268_s7_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u268_s7_p2_p1_1", "bantal", "", R.drawable.art_work_clipboard, true),
            PictureOption("u268_s7_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u268_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舌头",
        targetPinyin = "shétou",
        targetTranslation = "lidah",
        correctAnswer = "lidah",
        audioToSpeak = "舌头",
        pictureOptions = listOf(
            PictureOption("u268_s7_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u268_s7_p2_p2_1", "lidah", "", R.drawable.art_body_mouth, true),
            PictureOption("u268_s7_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u268_s7_p2_p2_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u268_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s7_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u268_s7_p2_q3_pc1_opt1", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s7_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u268_s7_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u268_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s7_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u268_s7_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u268_s7_p2_q3_pc2_opt3", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s7_p2_q3_pc2_opt2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u268_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s7_p2_q3_1", "枕头", "zhěntou", "bantal"),
            MatchPairItem("u268_s7_p2_q3_2", "舌头", "shétou", "lidah"),
            MatchPairItem("u268_s7_p2_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s7_p2_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bantal",
        sentenceWithBlank = "枕头 (________)",
        targetHanzi = "枕头",
        targetPinyin = "zhěntou",
        correctAnswer = "zhentou",
        keyboardKeys = listOf("z", "h", "e", "n", "t", "o", "u", "a", "i", "b", "d", "g"),
        audioToSpeak = "枕头"
    ),
    Exercise(
        id = "u268_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lidah",
        sentenceWithBlank = "舌头 (________)",
        targetHanzi = "舌头",
        targetPinyin = "shétou",
        correctAnswer = "shetou",
        keyboardKeys = listOf("s", "h", "e", "t", "o", "u", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "舌头"
    ),
    Exercise(
        id = "u268_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 天气 好把 被子 和 枕头 拿出去 晒晒",
        targetPinyin = "Zhōumò tiānqì hǎobǎ bèizi hé zhěntou náchūqù shàishai",
        targetTranslation = "Akhir pekan cuaca cerah, jemur selimut dan bantal di luar.",
        options = listOf(
            "Akhir pekan cuaca cerah, jemur selimut dan bantal di luar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan cuaca cerah, jemur selimut dan bantal di luar.",
        audioToSpeak = "周末天气好把被子和枕头拿出去晒晒。"
    ),
    Exercise(
        id = "u268_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看中医 时 医生 常常 让 病人 伸出 舌头",
        targetPinyin = "KànZhōngyī shí yīshēng chángcháng ràng bìngrén shēnchū shétou",
        targetTranslation = "Saat berobat ke tabib Tiongkok, dokter sering meminta pasien menjulurkan lidah.",
        options = listOf(
            "Saat berobat ke tabib Tiongkok, dokter sering meminta pasien menjulurkan lidah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berobat ke tabib Tiongkok, dokter sering meminta pasien menjulurkan lidah.",
        audioToSpeak = "看中医时医生常常让病人伸出舌头。"
    ),
    Exercise(
        id = "u268_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 天气 好把 被子 和 枕头 拿出去 晒晒",
        targetPinyin = "Zhōumò tiānqì hǎobǎ bèizi hé zhěntou náchūqù shàishai",
        targetTranslation = "Akhir pekan cuaca cerah, jemur selimut dan bantal di luar.",
        sentenceWithBlank = "Akhir pekan cuaca cerah, jemur selimut dan ________ di luar.",
        options = listOf("hebat", "ekstrem", "sangat amat", "bantal"),
        correctAnswer = "bantal",
        audioToSpeak = "周末天气好把被子和枕头拿出去晒晒。"
    ),
    Exercise(
        id = "u268_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan cuaca cerah, jemur selimut dan bantal di luar.",
        targetHanzi = "周末 天气 好把 被子 和 枕头 拿出去 晒晒",
        targetPinyin = "Zhōumò tiānqì hǎobǎ bèizi hé zhěntou náchūqù shàishai",
        wordChips = listOf("被子:bèizi", "晒晒:shàishai", "拿出去:náchūqù", "好把:hǎobǎ", "枕头:zhěntou", "周末:Zhōumò", "和:hé", "天气:tiānqì"),
        correctAnswer = "周末,天气,好把,被子,和,枕头,拿出去,晒晒",
        illustrationRes = 0,
        audioToSpeak = "周末天气好把被子和枕头拿出去晒晒。"
    ),
    Exercise(
        id = "u268_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat berobat ke tabib Tiongkok, dokter sering meminta pasien menjulurkan lidah.",
        targetHanzi = "看中医 时 医生 常常 让 病人 伸出 舌头",
        targetPinyin = "KànZhōngyī shí yīshēng chángcháng ràng bìngrén shēnchū shétou",
        wordChips = listOf("看中医:KànZhōngyī", "伸出:shēnchū", "时:shí", "常常:chángcháng", "医生:yīshēng", "舌头:shétou", "病人:bìngrén", "让:ràng"),
        correctAnswer = "看中医,时,医生,常常,让,病人,伸出,舌头",
        audioToSpeak = "看中医时医生常常让病人伸出舌头。"
    )
)
