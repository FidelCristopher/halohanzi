package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 53 - Stage 6: Hingga, Selain & Mengira Keliru
 * Kosakata: 直到 (zhídào), 除了 (chúle), 以为 (yǐwéi)
 */

val bab53Stage6Part1Exercises = listOf(
    Exercise(
        id = "u53_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我以为今天是星期五呢",
        targetPinyin = "Wǒyǐwéi jīntiān shì xīngqīwǔ ne",
        targetTranslation = "Saya mengira hari ini hari Jumat lho.",
        dialogueSpeakerText = "除了下雨我每天都跑步",
        dialogueSpeakerPinyin = "Chúle xiàyǔwǒ měitiān dōu pǎobù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我以为:Wǒyǐwéi", "星期五:xīngqīwǔ", "是:shì", "呢:ne", "今天:jīntiān"),
        correctAnswer = "我以为,今天,是,星期五,呢",
        audioToSpeak = "我以为今天是星期五呢。"
    ),
    Exercise(
        id = "u53_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "除了下雨我每天都跑步",
        targetPinyin = "Chúle xiàyǔwǒ měitiān dōu pǎobù",
        targetTranslation = "Selain saat hujan saya lari setiap hari.",
        dialogueSpeakerText = "我以为今天是星期五呢",
        dialogueSpeakerPinyin = "Wǒyǐwéi jīntiān shì xīngqīwǔ ne",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下雨我:xiàyǔwǒ", "除了:Chúle", "每天:měitiān", "跑步:pǎobù", "都:dōu"),
        correctAnswer = "除了,下雨我,每天,都,跑步",
        audioToSpeak = "除了下雨我每天都跑步。"
    ),
    Exercise(
        id = "u53_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我以为今天是星期五呢",
        targetPinyin = "Wǒyǐwéi jīntiān shì xīngqīwǔ ne",
        targetTranslation = "Saya mengira hari ini hari Jumat lho.",
        sentenceWithBlank = "____ 今天 是 星期五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我以为:Wǒyǐwéi", "呢:ne", "星期五:xīngqīwǔ", "是:shì"),
        correctAnswer = "我以为,呢",
        audioToSpeak = "我以为今天是星期五呢。"
    ),
    Exercise(
        id = "u53_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "除了下雨我每天都跑步",
        targetPinyin = "Chúle xiàyǔwǒ měitiān dōu pǎobù",
        targetTranslation = "Selain saat hujan saya lari setiap hari.",
        sentenceWithBlank = "____ 下雨我 每天 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("除了:Chúle", "跑步:pǎobù", "下雨我:xiàyǔwǒ", "每天:měitiān"),
        correctAnswer = "除了,跑步",
        audioToSpeak = "除了下雨我每天都跑步。"
    ),
    Exercise(
        id = "u53_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直到",
        targetPinyin = "zhídào",
        targetTranslation = "hingga / sampai",
        correctAnswer = "hingga / sampai",
        audioToSpeak = "直到",
        pictureOptions = listOf(
            PictureOption("u53_s6_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u53_s6_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u53_s6_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u53_s6_p1_p1_1", "hingga / sampai", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u53_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除了",
        targetPinyin = "chúle",
        targetTranslation = "selain",
        correctAnswer = "selain",
        audioToSpeak = "除了",
        pictureOptions = listOf(
            PictureOption("u53_s6_p1_p2_1", "selain", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s6_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u53_s6_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u53_s6_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u53_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s6_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u53_s6_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u53_s6_p1_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u53_s6_p1_q3_pc1_opt3", "makin bertambah", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u53_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s6_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u53_s6_p1_q3_pc2_opt4", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s6_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u53_s6_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u53_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s6_p1_q3_1", "直到", "zhídào", "hingga / sampai"),
            MatchPairItem("u53_s6_p1_q3_2", "除了", "chúle", "selain"),
            MatchPairItem("u53_s6_p1_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s6_p1_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga / sampai",
        sentenceWithBlank = "直到 (________)",
        targetHanzi = "直到",
        targetPinyin = "zhídào",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "直到"
    ),
    Exercise(
        id = "u53_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain",
        sentenceWithBlank = "除了 (________)",
        targetHanzi = "除了",
        targetPinyin = "chúle",
        correctAnswer = "chule",
        keyboardKeys = listOf("c", "h", "u", "l", "e", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "除了"
    ),
    Exercise(
        id = "u53_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我以为 今天 是 星期五 呢",
        targetPinyin = "Wǒyǐwéi jīntiān shì xīngqīwǔ ne",
        targetTranslation = "Saya mengira hari ini hari Jumat lho.",
        options = listOf(
            "Saya mengira hari ini hari Jumat lho.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya mengira hari ini hari Jumat lho.",
        audioToSpeak = "我以为今天是星期五呢。"
    ),
    Exercise(
        id = "u53_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除了 下雨我 每天 都 跑步",
        targetPinyin = "Chúle xiàyǔwǒ měitiān dōu pǎobù",
        targetTranslation = "Selain saat hujan saya lari setiap hari.",
        options = listOf(
            "Selain saat hujan saya lari setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selain saat hujan saya lari setiap hari.",
        audioToSpeak = "除了下雨我每天都跑步。"
    ),
    Exercise(
        id = "u53_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我以为 今天 是 星期五 呢",
        targetPinyin = "Wǒyǐwéi jīntiān shì xīngqīwǔ ne",
        targetTranslation = "Saya mengira hari ini hari Jumat lho.",
        sentenceWithBlank = "Arti dari 「直到」 adalah ________.",
        options = listOf("bahkan", "tidak hanya", "makin bertambah", "hingga"),
        correctAnswer = "hingga",
        audioToSpeak = "我以为今天是星期五呢。"
    ),
    Exercise(
        id = "u53_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mengira hari ini hari Jumat lho.",
        targetHanzi = "我以为 今天 是 星期五 呢",
        targetPinyin = "Wǒyǐwéi jīntiān shì xīngqīwǔ ne",
        wordChips = listOf("我以为:Wǒyǐwéi", "星期五:xīngqīwǔ", "是:shì", "呢:ne", "今天:jīntiān"),
        correctAnswer = "我以为,今天,是,星期五,呢",
        illustrationRes = 0,
        audioToSpeak = "我以为今天是星期五呢。"
    ),
    Exercise(
        id = "u53_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selain saat hujan saya lari setiap hari.",
        targetHanzi = "除了 下雨我 每天 都 跑步",
        targetPinyin = "Chúle xiàyǔwǒ měitiān dōu pǎobù",
        wordChips = listOf("下雨我:xiàyǔwǒ", "除了:Chúle", "每天:měitiān", "跑步:pǎobù", "都:dōu"),
        correctAnswer = "除了,下雨我,每天,都,跑步",
        audioToSpeak = "除了下雨我每天都跑步。"
    )
)

val bab53Stage6Part2Exercises = listOf(
    Exercise(
        id = "u53_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除了",
        targetPinyin = "chúle",
        targetTranslation = "selain",
        correctAnswer = "selain",
        audioToSpeak = "除了",
        pictureOptions = listOf(
            PictureOption("u53_s6_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u53_s6_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u53_s6_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u53_s6_p2_p1_1", "selain", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u53_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以为",
        targetPinyin = "yǐwéi",
        targetTranslation = "mengira (keliru)",
        correctAnswer = "mengira (keliru)",
        audioToSpeak = "以为",
        pictureOptions = listOf(
            PictureOption("u53_s6_p2_p2_1", "mengira (keliru)", "", R.drawable.art_mod_wrong, true),
            PictureOption("u53_s6_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u53_s6_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u53_s6_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u53_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s6_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u53_s6_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u53_s6_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u53_s6_p2_q3_pc1_opt1", "makin bertambah", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u53_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s6_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u53_s6_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u53_s6_p2_q3_pc2_opt2", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s6_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u53_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s6_p2_q3_1", "除了", "chúle", "selain"),
            MatchPairItem("u53_s6_p2_q3_2", "以为", "yǐwéi", "mengira (keliru)"),
            MatchPairItem("u53_s6_p2_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s6_p2_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain",
        sentenceWithBlank = "除了 (________)",
        targetHanzi = "除了",
        targetPinyin = "chúle",
        correctAnswer = "chule",
        keyboardKeys = listOf("c", "h", "u", "l", "e", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "除了"
    ),
    Exercise(
        id = "u53_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengira (keliru)",
        sentenceWithBlank = "以为 (________)",
        targetHanzi = "以为",
        targetPinyin = "yǐwéi",
        correctAnswer = "yiwei",
        keyboardKeys = listOf("y", "i", "w", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以为"
    ),
    Exercise(
        id = "u53_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚她 一直忙到 深夜直到把 演讲稿 修改满意 才去睡觉",
        targetPinyin = "Zuówǎntā yìzhímángdào shēnyèzhídàobǎ yǎnjiǎnggǎo xiūgǎimǎnyì cáiqùshuìjiào",
        targetTranslation = "Semalam ia terus sibuk sampai larut hingga naskah pidatonya rampung baru tidur.",
        options = listOf(
            "Semalam ia terus sibuk sampai larut hingga naskah pidatonya rampung baru tidur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semalam ia terus sibuk sampai larut hingga naskah pidatonya rampung baru tidur.",
        audioToSpeak = "昨晚她一直忙到深夜直到把演讲稿修改满意才去睡觉。"
    ),
    Exercise(
        id = "u53_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除了本职 工作之外他 周末还 经常去 社区当环保 志愿者",
        targetPinyin = "Chúleběnzhí gōngzuòzhīwàitā zhōumòhái jīngchángqù shèqūdānghuánbǎo zhìyuànzhě",
        targetTranslation = "Selain pekerjaan utama, akhir pekan ia sering menjadi relawan lingkungan di warga.",
        options = listOf(
            "Selain pekerjaan utama, akhir pekan ia sering menjadi relawan lingkungan di warga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selain pekerjaan utama, akhir pekan ia sering menjadi relawan lingkungan di warga.",
        audioToSpeak = "除了本职工作之外他周末还经常去社区当环保志愿者。"
    ),
    Exercise(
        id = "u53_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨晚她 一直忙到 深夜直到把 演讲稿 修改满意 才去睡觉",
        targetPinyin = "Zuówǎntā yìzhímángdào shēnyèzhídàobǎ yǎnjiǎnggǎo xiūgǎimǎnyì cáiqùshuìjiào",
        targetTranslation = "Semalam ia terus sibuk sampai larut hingga naskah pidatonya rampung baru tidur.",
        sentenceWithBlank = "Arti dari 「除了」 adalah ________.",
        options = listOf("makin bertambah", "selain", "bahkan", "tidak hanya"),
        correctAnswer = "selain",
        audioToSpeak = "昨晚她一直忙到深夜直到把演讲稿修改满意才去睡觉。"
    ),
    Exercise(
        id = "u53_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semalam ia terus sibuk sampai larut hingga naskah pidatonya rampung baru tidur.",
        targetHanzi = "昨晚她 一直忙到 深夜直到把 演讲稿 修改满意 才去睡觉",
        targetPinyin = "Zuówǎntā yìzhímángdào shēnyèzhídàobǎ yǎnjiǎnggǎo xiūgǎimǎnyì cáiqùshuìjiào",
        wordChips = listOf("修改满意:xiūgǎimǎnyì", "演讲稿:yǎnjiǎnggǎo", "才去睡觉:cáiqùshuìjiào", "一直忙到:yìzhímángdào", "深夜直到把:shēnyèzhídàobǎ", "昨晚她:Zuówǎntā"),
        correctAnswer = "昨晚她,一直忙到,深夜直到把,演讲稿,修改满意,才去睡觉",
        illustrationRes = 0,
        audioToSpeak = "昨晚她一直忙到深夜直到把演讲稿修改满意才去睡觉。"
    ),
    Exercise(
        id = "u53_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selain pekerjaan utama, akhir pekan ia sering menjadi relawan lingkungan di warga.",
        targetHanzi = "除了本职 工作之外他 周末还 经常去 社区当环保 志愿者",
        targetPinyin = "Chúleběnzhí gōngzuòzhīwàitā zhōumòhái jīngchángqù shèqūdānghuánbǎo zhìyuànzhě",
        wordChips = listOf("工作之外他:gōngzuòzhīwàitā", "周末还:zhōumòhái", "经常去:jīngchángqù", "志愿者:zhìyuànzhě", "社区当环保:shèqūdānghuánbǎo", "除了本职:Chúleběnzhí"),
        correctAnswer = "除了本职,工作之外他,周末还,经常去,社区当环保,志愿者",
        audioToSpeak = "除了本职工作之外他周末还经常去社区当环保志愿者。"
    )
)
