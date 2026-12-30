package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 235 - Stage 7: Di Masa Depan & Pada
 * Kosakata: 日后 (rìhòu), 于 (yú)
 */

val bab235Stage7Part1Exercises = listOf(
    Exercise(
        id = "u235_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天的积累日后一定会派上用场",
        targetPinyin = "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng",
        targetTranslation = "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.",
        dialogueSpeakerText = "这座博物馆建于一九九零年",
        dialogueSpeakerPinyin = "Zhè zuò bówùguǎn jiàn yú yījiǔjiǔlíng nián",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "的:de", "日后:rìhòu", "一定:yídìng", "派上用场:pàishàngyòngchǎng", "会:huì", "积累:jīlěi"),
        correctAnswer = "今天,的,积累,日后,一定,会,派上用场",
        audioToSpeak = "今天的积累日后一定会派上用场。"
    ),
    Exercise(
        id = "u235_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座博物馆建于一九九零年",
        targetPinyin = "Zhè zuò bówùguǎn jiàn yú yījiǔjiǔlíng nián",
        targetTranslation = "Museum ini dibangun pada tahun seribu sembilan ratus sembilan puluh.",
        dialogueSpeakerText = "今天的积累日后一定会派上用场",
        dialogueSpeakerPinyin = "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("于:yú", "建:jiàn", "座:zuò", "博物馆:bówùguǎn", "这:Zhè", "年:nián", "一九九零:yījiǔjiǔlíng"),
        correctAnswer = "这,座,博物馆,建,于,一九九零,年",
        audioToSpeak = "这座博物馆建于一九九零年。"
    ),
    Exercise(
        id = "u235_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天的积累日后一定会派上用场",
        targetPinyin = "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng",
        targetTranslation = "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.",
        sentenceWithBlank = "____ 的 积累 日后 一定 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "派上用场:pàishàngyòngchǎng", "的:de", "日后:rìhòu"),
        correctAnswer = "今天,派上用场",
        audioToSpeak = "今天的积累日后一定会派上用场。"
    ),
    Exercise(
        id = "u235_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座博物馆建于一九九零年",
        targetPinyin = "Zhè zuò bówùguǎn jiàn yú yījiǔjiǔlíng nián",
        targetTranslation = "Museum ini dibangun pada tahun seribu sembilan ratus sembilan puluh.",
        sentenceWithBlank = "____ 座 博物馆 建 于 一九九零 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "年:nián", "于:yú", "建:jiàn"),
        correctAnswer = "这,年",
        audioToSpeak = "这座博物馆建于一九九零年。"
    ),
    Exercise(
        id = "u235_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日后",
        targetPinyin = "rìhòu",
        targetTranslation = "di masa depan / kelak",
        correctAnswer = "di masa depan / kelak",
        audioToSpeak = "日后",
        pictureOptions = listOf(
            PictureOption("u235_s7_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u235_s7_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u235_s7_p1_p1_1", "di masa depan / kelak", "", R.drawable.art_pos_front, true),
            PictureOption("u235_s7_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u235_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "于",
        targetPinyin = "yú",
        targetTranslation = "pada / di",
        correctAnswer = "pada / di",
        audioToSpeak = "于",
        pictureOptions = listOf(
            PictureOption("u235_s7_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u235_s7_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u235_s7_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u235_s7_p1_p2_1", "pada / di", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u235_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s7_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u235_s7_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u235_s7_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u235_s7_p1_q3_pc1_opt3", "langkah / tahapan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s7_p1_q3_pc2_opt3", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s7_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u235_s7_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u235_s7_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u235_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s7_p1_q3_1", "日后", "rìhòu", "di masa depan / kelak"),
            MatchPairItem("u235_s7_p1_q3_2", "于", "yú", "pada / di"),
            MatchPairItem("u235_s7_p1_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s7_p1_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di masa depan / kelak",
        sentenceWithBlank = "日后 (________)",
        targetHanzi = "日后",
        targetPinyin = "rìhòu",
        correctAnswer = "rihou",
        keyboardKeys = listOf("r", "i", "h", "o", "u", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "日后"
    ),
    Exercise(
        id = "u235_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada / di",
        sentenceWithBlank = "于 (________)",
        targetHanzi = "于",
        targetPinyin = "yú",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "于"
    ),
    Exercise(
        id = "u235_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 积累 日后 一定 会 派上用场",
        targetPinyin = "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng",
        targetTranslation = "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.",
        options = listOf(
            "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.",
        audioToSpeak = "今天的积累日后一定会派上用场。"
    ),
    Exercise(
        id = "u235_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 博物馆 建 于 一九九零 年",
        targetPinyin = "Zhè zuò bówùguǎn jiàn yú yījiǔjiǔlíng nián",
        targetTranslation = "Museum ini dibangun pada tahun seribu sembilan ratus sembilan puluh.",
        options = listOf(
            "Museum ini dibangun pada tahun seribu sembilan ratus sembilan puluh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Museum ini dibangun pada tahun seribu sembilan ratus sembilan puluh.",
        audioToSpeak = "这座博物馆建于一九九零年。"
    ),
    Exercise(
        id = "u235_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 的 积累 日后 一定 会 派上用场",
        targetPinyin = "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng",
        targetTranslation = "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.",
        sentenceWithBlank = "Arti dari 「日后」 adalah ________.",
        options = listOf("progres", "awal", "di masa depan", "langkah"),
        correctAnswer = "di masa depan",
        audioToSpeak = "今天的积累日后一定会派上用场。"
    ),
    Exercise(
        id = "u235_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.",
        targetHanzi = "今天 的 积累 日后 一定 会 派上用场",
        targetPinyin = "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng",
        wordChips = listOf("今天:Jīntiān", "的:de", "日后:rìhòu", "一定:yídìng", "派上用场:pàishàngyòngchǎng", "会:huì", "积累:jīlěi"),
        correctAnswer = "今天,的,积累,日后,一定,会,派上用场",
        illustrationRes = 0,
        audioToSpeak = "今天的积累日后一定会派上用场。"
    ),
    Exercise(
        id = "u235_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Museum ini dibangun pada tahun seribu sembilan ratus sembilan puluh.",
        targetHanzi = "这 座 博物馆 建 于 一九九零 年",
        targetPinyin = "Zhè zuò bówùguǎn jiàn yú yījiǔjiǔlíng nián",
        wordChips = listOf("于:yú", "建:jiàn", "座:zuò", "博物馆:bówùguǎn", "这:Zhè", "年:nián", "一九九零:yījiǔjiǔlíng"),
        correctAnswer = "这,座,博物馆,建,于,一九九零,年",
        audioToSpeak = "这座博物馆建于一九九零年。"
    )
)

val bab235Stage7Part2Exercises = listOf(
    Exercise(
        id = "u235_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日后",
        targetPinyin = "rìhòu",
        targetTranslation = "di masa depan / kelak",
        correctAnswer = "di masa depan / kelak",
        audioToSpeak = "日后",
        pictureOptions = listOf(
            PictureOption("u235_s7_p2_p1_1", "di masa depan / kelak", "", R.drawable.art_pos_front, true),
            PictureOption("u235_s7_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u235_s7_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u235_s7_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u235_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "于",
        targetPinyin = "yú",
        targetTranslation = "pada / di",
        correctAnswer = "pada / di",
        audioToSpeak = "于",
        pictureOptions = listOf(
            PictureOption("u235_s7_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u235_s7_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u235_s7_p2_p2_1", "pada / di", "", R.drawable.art_work_clipboard, true),
            PictureOption("u235_s7_p2_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u235_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s7_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u235_s7_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u235_s7_p2_q3_pc1_opt4", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s7_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u235_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s7_p2_q3_pc2_opt2", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s7_p2_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u235_s7_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u235_s7_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u235_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s7_p2_q3_1", "日后", "rìhòu", "di masa depan / kelak"),
            MatchPairItem("u235_s7_p2_q3_2", "于", "yú", "pada / di"),
            MatchPairItem("u235_s7_p2_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s7_p2_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di masa depan / kelak",
        sentenceWithBlank = "日后 (________)",
        targetHanzi = "日后",
        targetPinyin = "rìhòu",
        correctAnswer = "rihou",
        keyboardKeys = listOf("r", "i", "h", "o", "u", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "日后"
    ),
    Exercise(
        id = "u235_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada / di",
        sentenceWithBlank = "于 (________)",
        targetHanzi = "于",
        targetPinyin = "yú",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "于"
    ),
    Exercise(
        id = "u235_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "希望 日后 我们 还 有 机会 再 合作",
        targetPinyin = "Xīwàng rìhòu wǒmen hái yǒu jīhuì zài hézuò",
        targetTranslation = "Semoga kelak kita masih punya kesempatan bekerja sama lagi.",
        options = listOf(
            "Semoga kelak kita masih punya kesempatan bekerja sama lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semoga kelak kita masih punya kesempatan bekerja sama lagi.",
        audioToSpeak = "希望日后我们还有机会再合作。"
    ),
    Exercise(
        id = "u235_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 出生 于 一个 美丽 的 海滨 城市",
        targetPinyin = "Tā chūshēng yú yígè měilì de hǎibīn chéngshì",
        targetTranslation = "Dia lahir di sebuah kota pesisir yang indah.",
        options = listOf(
            "Dia lahir di sebuah kota pesisir yang indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia lahir di sebuah kota pesisir yang indah.",
        audioToSpeak = "他出生于一个美丽的海滨城市。"
    ),
    Exercise(
        id = "u235_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "希望 日后 我们 还 有 机会 再 合作",
        targetPinyin = "Xīwàng rìhòu wǒmen hái yǒu jīhuì zài hézuò",
        targetTranslation = "Semoga kelak kita masih punya kesempatan bekerja sama lagi.",
        sentenceWithBlank = "Arti dari 「日后」 adalah ________.",
        options = listOf("langkah", "awal", "di masa depan", "progres"),
        correctAnswer = "di masa depan",
        audioToSpeak = "希望日后我们还有机会再合作。"
    ),
    Exercise(
        id = "u235_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga kelak kita masih punya kesempatan bekerja sama lagi.",
        targetHanzi = "希望 日后 我们 还 有 机会 再 合作",
        targetPinyin = "Xīwàng rìhòu wǒmen hái yǒu jīhuì zài hézuò",
        wordChips = listOf("我们:wǒmen", "还:hái", "合作:hézuò", "机会:jīhuì", "再:zài", "日后:rìhòu", "有:yǒu", "希望:Xīwàng"),
        correctAnswer = "希望,日后,我们,还,有,机会,再,合作",
        illustrationRes = 0,
        audioToSpeak = "希望日后我们还有机会再合作。"
    ),
    Exercise(
        id = "u235_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia lahir di sebuah kota pesisir yang indah.",
        targetHanzi = "他 出生 于 一个 美丽 的 海滨 城市",
        targetPinyin = "Tā chūshēng yú yígè měilì de hǎibīn chéngshì",
        wordChips = listOf("出生:chūshēng", "美丽:měilì", "海滨:hǎibīn", "一个:yígè", "的:de", "城市:chéngshì", "他:Tā", "于:yú"),
        correctAnswer = "他,出生,于,一个,美丽,的,海滨,城市",
        audioToSpeak = "他出生于一个美丽的海滨城市。"
    )
)
