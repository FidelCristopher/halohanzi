package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 254 - Stage 4: Menjelaskan, Menafsirkan & Menilai
 * Kosakata: 讲解 (jiǎngjiě), 解读 (jiědú), 鉴定 (jiàndìng)
 */

val bab254Stage4Part1Exercises = listOf(
    Exercise(
        id = "u254_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "博物馆的讲解员生动地讲解文物历史",
        targetPinyin = "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ",
        targetTranslation = "Pemandu museum menjelaskan sejarah artefak dengan hidup.",
        dialogueSpeakerText = "专家为大家详细解读了最新的政策",
        dialogueSpeakerPinyin = "Zhuānjiā wèi dàjiā xiángxì jiědú le zuìxīnde zhèngcè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("博物馆:Bówùguǎn", "生动地:shēngdòngde", "的:de", "历史:lìshǐ", "讲解:jiǎngjiě", "文物:wénwù", "讲解员:jiǎngjiěyuán"),
        correctAnswer = "博物馆,的,讲解员,生动地,讲解,文物,历史",
        audioToSpeak = "博物馆的讲解员生动地讲解文物历史。"
    ),
    Exercise(
        id = "u254_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "专家为大家详细解读了最新的政策",
        targetPinyin = "Zhuānjiā wèi dàjiā xiángxì jiědú le zuìxīnde zhèngcè",
        targetTranslation = "Pakar membedah kebijakan terbaru secara rinci untuk semua orang.",
        dialogueSpeakerText = "博物馆的讲解员生动地讲解文物历史",
        dialogueSpeakerPinyin = "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大家:dàjiā", "了:le", "详细:xiángxì", "专家:Zhuānjiā", "政策:zhèngcè", "为:wèi", "解读:jiědú", "最新的:zuìxīnde"),
        correctAnswer = "专家,为,大家,详细,解读,了,最新的,政策",
        audioToSpeak = "专家为大家详细解读了最新的政策。"
    ),
    Exercise(
        id = "u254_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "博物馆的讲解员生动地讲解文物历史",
        targetPinyin = "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ",
        targetTranslation = "Pemandu museum menjelaskan sejarah artefak dengan hidup.",
        sentenceWithBlank = "____ 的 讲解员 生动地 讲解 文物 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("博物馆:Bówùguǎn", "历史:lìshǐ", "生动地:shēngdòngde", "的:de"),
        correctAnswer = "博物馆,历史",
        audioToSpeak = "博物馆的讲解员生动地讲解文物历史。"
    ),
    Exercise(
        id = "u254_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "专家为大家详细解读了最新的政策",
        targetPinyin = "Zhuānjiā wèi dàjiā xiángxì jiědú le zuìxīnde zhèngcè",
        targetTranslation = "Pakar membedah kebijakan terbaru secara rinci untuk semua orang.",
        sentenceWithBlank = "____ 为 大家 详细 解读 了 最新的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("专家:Zhuānjiā", "政策:zhèngcè", "大家:dàjiā", "了:le"),
        correctAnswer = "专家,政策",
        audioToSpeak = "专家为大家详细解读了最新的政策。"
    ),
    Exercise(
        id = "u254_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲解",
        targetPinyin = "jiǎngjiě",
        targetTranslation = "menjelaskan / memandu",
        correctAnswer = "menjelaskan / memandu",
        audioToSpeak = "讲解",
        pictureOptions = listOf(
            PictureOption("u254_s4_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u254_s4_p1_p1_1", "menjelaskan / memandu", "", R.drawable.art_gram_podium, true),
            PictureOption("u254_s4_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u254_s4_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u254_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解读",
        targetPinyin = "jiědú",
        targetTranslation = "menafsirkan / membedah",
        correctAnswer = "menafsirkan / membedah",
        audioToSpeak = "解读",
        pictureOptions = listOf(
            PictureOption("u254_s4_p1_p2_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u254_s4_p1_p2_1", "menafsirkan / membedah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u254_s4_p1_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u254_s4_p1_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u254_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s4_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u254_s4_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u254_s4_p1_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u254_s4_p1_q3_pc1_opt3", "krisis", "", R.drawable.art_med_emergency, true)
        )
    ),
    Exercise(
        id = "u254_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s4_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u254_s4_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u254_s4_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u254_s4_p1_q3_pc2_opt2", "salah paham", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u254_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s4_p1_q3_1", "讲解", "jiǎngjiě", "menjelaskan / memandu"),
            MatchPairItem("u254_s4_p1_q3_2", "解读", "jiědú", "menafsirkan / membedah"),
            MatchPairItem("u254_s4_p1_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s4_p1_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjelaskan / memandu",
        sentenceWithBlank = "讲解 (________)",
        targetHanzi = "讲解",
        targetPinyin = "jiǎngjiě",
        correctAnswer = "jiangjie",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "讲解"
    ),
    Exercise(
        id = "u254_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menafsirkan / membedah",
        sentenceWithBlank = "解读 (________)",
        targetHanzi = "解读",
        targetPinyin = "jiědú",
        correctAnswer = "jiedu",
        keyboardKeys = listOf("j", "i", "e", "d", "u", "a", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "解读"
    ),
    Exercise(
        id = "u254_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 的 讲解员 生动地 讲解 文物 历史",
        targetPinyin = "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ",
        targetTranslation = "Pemandu museum menjelaskan sejarah artefak dengan hidup.",
        options = listOf(
            "Pemandu museum menjelaskan sejarah artefak dengan hidup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemandu museum menjelaskan sejarah artefak dengan hidup.",
        audioToSpeak = "博物馆的讲解员生动地讲解文物历史。"
    ),
    Exercise(
        id = "u254_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "专家 为 大家 详细 解读 了 最新的 政策",
        targetPinyin = "Zhuānjiā wèi dàjiā xiángxì jiědú le zuìxīnde zhèngcè",
        targetTranslation = "Pakar membedah kebijakan terbaru secara rinci untuk semua orang.",
        options = listOf(
            "Pakar membedah kebijakan terbaru secara rinci untuk semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pakar membedah kebijakan terbaru secara rinci untuk semua orang.",
        audioToSpeak = "专家为大家详细解读了最新的政策。"
    ),
    Exercise(
        id = "u254_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "博物馆 的 讲解员 生动地 讲解 文物 历史",
        targetPinyin = "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ",
        targetTranslation = "Pemandu museum menjelaskan sejarah artefak dengan hidup.",
        sentenceWithBlank = "Pemandu museum ________ sejarah artefak dengan hidup.",
        options = listOf("menjelaskan", "krisis", "sukses sempurna", "salah paham"),
        correctAnswer = "menjelaskan",
        audioToSpeak = "博物馆的讲解员生动地讲解文物历史。"
    ),
    Exercise(
        id = "u254_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandu museum menjelaskan sejarah artefak dengan hidup.",
        targetHanzi = "博物馆 的 讲解员 生动地 讲解 文物 历史",
        targetPinyin = "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ",
        wordChips = listOf("博物馆:Bówùguǎn", "生动地:shēngdòngde", "的:de", "历史:lìshǐ", "讲解:jiǎngjiě", "文物:wénwù", "讲解员:jiǎngjiěyuán"),
        correctAnswer = "博物馆,的,讲解员,生动地,讲解,文物,历史",
        illustrationRes = 0,
        audioToSpeak = "博物馆的讲解员生动地讲解文物历史。"
    ),
    Exercise(
        id = "u254_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pakar membedah kebijakan terbaru secara rinci untuk semua orang.",
        targetHanzi = "专家 为 大家 详细 解读 了 最新的 政策",
        targetPinyin = "Zhuānjiā wèi dàjiā xiángxì jiědú le zuìxīnde zhèngcè",
        wordChips = listOf("大家:dàjiā", "了:le", "详细:xiángxì", "专家:Zhuānjiā", "政策:zhèngcè", "为:wèi", "解读:jiědú", "最新的:zuìxīnde"),
        correctAnswer = "专家,为,大家,详细,解读,了,最新的,政策",
        audioToSpeak = "专家为大家详细解读了最新的政策。"
    )
)

val bab254Stage4Part2Exercises = listOf(
    Exercise(
        id = "u254_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解读",
        targetPinyin = "jiědú",
        targetTranslation = "menafsirkan / membedah",
        correctAnswer = "menafsirkan / membedah",
        audioToSpeak = "解读",
        pictureOptions = listOf(
            PictureOption("u254_s4_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u254_s4_p2_p1_1", "menafsirkan / membedah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u254_s4_p2_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u254_s4_p2_p1_3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u254_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鉴定",
        targetPinyin = "jiàndìng",
        targetTranslation = "menilai keaslian / identifikasi",
        correctAnswer = "menilai keaslian / identifikasi",
        audioToSpeak = "鉴定",
        pictureOptions = listOf(
            PictureOption("u254_s4_p2_p2_1", "menilai keaslian / identifikasi", "", R.drawable.art_tour_travel, true),
            PictureOption("u254_s4_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u254_s4_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u254_s4_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u254_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s4_p2_q3_pc1_opt1", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s4_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u254_s4_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u254_s4_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u254_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s4_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u254_s4_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u254_s4_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u254_s4_p2_q3_pc2_opt4", "salah paham", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u254_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s4_p2_q3_1", "解读", "jiědú", "menafsirkan / membedah"),
            MatchPairItem("u254_s4_p2_q3_2", "鉴定", "jiàndìng", "menilai keaslian / identifikasi"),
            MatchPairItem("u254_s4_p2_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s4_p2_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menafsirkan / membedah",
        sentenceWithBlank = "解读 (________)",
        targetHanzi = "解读",
        targetPinyin = "jiědú",
        correctAnswer = "jiedu",
        keyboardKeys = listOf("j", "i", "e", "d", "u", "a", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "解读"
    ),
    Exercise(
        id = "u254_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menilai keaslian / identifikasi",
        sentenceWithBlank = "鉴定 (________)",
        targetHanzi = "鉴定",
        targetPinyin = "jiàndìng",
        correctAnswer = "jianding",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "g", "e", "o", "u", "b", "h", "l"),
        audioToSpeak = "鉴定"
    ),
    Exercise(
        id = "u254_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这幅 古画 需要 请 专业 机构 鉴定 真伪",
        targetPinyin = "Zhèfú gǔhuà xūyào qǐng zhuānyè jīgòu jiàndìng zhēnwěi",
        targetTranslation = "Lukisan kuno ini perlu dinilai keasliannya oleh lembaga profesional.",
        options = listOf(
            "Lukisan kuno ini perlu dinilai keasliannya oleh lembaga profesional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lukisan kuno ini perlu dinilai keasliannya oleh lembaga profesional.",
        audioToSpeak = "这幅古画需要请专业机构鉴定真伪。"
    ),
    Exercise(
        id = "u254_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 把 这道 难题 讲解 得 非常 清楚",
        targetPinyin = "Lǎoshī bǎ zhèdào nántí jiǎngjiě de fēicháng qīngchu",
        targetTranslation = "Guru menjelaskan soal sulit ini dengan sangat jelas.",
        options = listOf(
            "Guru menjelaskan soal sulit ini dengan sangat jelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru menjelaskan soal sulit ini dengan sangat jelas.",
        audioToSpeak = "老师把这道难题讲解得非常清楚。"
    ),
    Exercise(
        id = "u254_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这幅 古画 需要 请 专业 机构 鉴定 真伪",
        targetPinyin = "Zhèfú gǔhuà xūyào qǐng zhuānyè jīgòu jiàndìng zhēnwěi",
        targetTranslation = "Lukisan kuno ini perlu dinilai keasliannya oleh lembaga profesional.",
        sentenceWithBlank = "Arti dari 「解读」 adalah ________.",
        options = listOf("krisis", "sukses sempurna", "menafsirkan", "salah paham"),
        correctAnswer = "menafsirkan",
        audioToSpeak = "这幅古画需要请专业机构鉴定真伪。"
    ),
    Exercise(
        id = "u254_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lukisan kuno ini perlu dinilai keasliannya oleh lembaga profesional.",
        targetHanzi = "这幅 古画 需要 请 专业 机构 鉴定 真伪",
        targetPinyin = "Zhèfú gǔhuà xūyào qǐng zhuānyè jīgòu jiàndìng zhēnwěi",
        wordChips = listOf("请:qǐng", "需要:xūyào", "鉴定:jiàndìng", "专业:zhuānyè", "真伪:zhēnwěi", "古画:gǔhuà", "机构:jīgòu", "这幅:Zhèfú"),
        correctAnswer = "这幅,古画,需要,请,专业,机构,鉴定,真伪",
        illustrationRes = 0,
        audioToSpeak = "这幅古画需要请专业机构鉴定真伪。"
    ),
    Exercise(
        id = "u254_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru menjelaskan soal sulit ini dengan sangat jelas.",
        targetHanzi = "老师 把 这道 难题 讲解 得 非常 清楚",
        targetPinyin = "Lǎoshī bǎ zhèdào nántí jiǎngjiě de fēicháng qīngchu",
        wordChips = listOf("得:de", "这道:zhèdào", "清楚:qīngchu", "难题:nántí", "把:bǎ", "老师:Lǎoshī", "讲解:jiǎngjiě", "非常:fēicháng"),
        correctAnswer = "老师,把,这道,难题,讲解,得,非常,清楚",
        audioToSpeak = "老师把这道难题讲解得非常清楚。"
    )
)
