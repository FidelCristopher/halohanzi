package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 264 - Stage 1: Jiwa, Keyakinan & Ajaib
 * Kosakata: 心灵 (xīnlíng), 信念 (xìnniàn), 神奇 (shénqí)
 */

val bab264Stage1Part1Exercises = listOf(
    Exercise(
        id = "u264_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "阅读好书能够滋养心灵带来内心平静",
        targetPinyin = "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng",
        targetTranslation = "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.",
        dialogueSpeakerText = "正是坚定的信念支撑他走过艰难岁月",
        dialogueSpeakerPinyin = "Zhèngshì jiāndìngde xìnniàn zhīchēng tā zǒuguò jiānnán suìyuè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("带来:dàilái", "阅读:Yuèdú", "好书:hǎoshū", "能够:nénggòu", "滋养:zīyǎng", "平静:píngjìng", "内心:nèixīn", "心灵:xīnlíng"),
        correctAnswer = "阅读,好书,能够,滋养,心灵,带来,内心,平静",
        audioToSpeak = "阅读好书能够滋养心灵带来内心平静。"
    ),
    Exercise(
        id = "u264_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "正是坚定的信念支撑他走过艰难岁月",
        targetPinyin = "Zhèngshì jiāndìngde xìnniàn zhīchēng tā zǒuguò jiānnán suìyuè",
        targetTranslation = "Keyakinan teguhlah yang menopangnya melewati masa-masa sulit.",
        dialogueSpeakerText = "阅读好书能够滋养心灵带来内心平静",
        dialogueSpeakerPinyin = "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:tā", "岁月:suìyuè", "艰难:jiānnán", "正是:Zhèngshì", "坚定的:jiāndìngde", "走过:zǒuguò", "信念:xìnniàn", "支撑:zhīchēng"),
        correctAnswer = "正是,坚定的,信念,支撑,他,走过,艰难,岁月",
        audioToSpeak = "正是坚定的信念支撑他走过艰难岁月。"
    ),
    Exercise(
        id = "u264_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "阅读好书能够滋养心灵带来内心平静",
        targetPinyin = "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng",
        targetTranslation = "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.",
        sentenceWithBlank = "____ 好书 能够 滋养 心灵 带来 内心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("阅读:Yuèdú", "平静:píngjìng", "带来:dàilái", "好书:hǎoshū"),
        correctAnswer = "阅读,平静",
        audioToSpeak = "阅读好书能够滋养心灵带来内心平静。"
    ),
    Exercise(
        id = "u264_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "正是坚定的信念支撑他走过艰难岁月",
        targetPinyin = "Zhèngshì jiāndìngde xìnniàn zhīchēng tā zǒuguò jiānnán suìyuè",
        targetTranslation = "Keyakinan teguhlah yang menopangnya melewati masa-masa sulit.",
        sentenceWithBlank = "____ 坚定的 信念 支撑 他 走过 艰难 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("正是:Zhèngshì", "岁月:suìyuè", "他:tā", "艰难:jiānnán"),
        correctAnswer = "正是,岁月",
        audioToSpeak = "正是坚定的信念支撑他走过艰难岁月。"
    ),
    Exercise(
        id = "u264_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s1_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u264_s1_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u264_s1_p1_p1_1", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s1_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u264_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s1_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u264_s1_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u264_s1_p1_p2_1", "keyakinan teguh", "", R.drawable.art_action_think, true),
            PictureOption("u264_s1_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u264_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神奇",
        targetPinyin = "shénqí",
        targetTranslation = "ajaib / menakjubkan",
        correctAnswer = "ajaib / menakjubkan",
        audioToSpeak = "神奇",
        pictureOptions = listOf(
            PictureOption("u264_s1_p1_q3_pc1_opt4", "ajaib / menakjubkan", "", R.drawable.art_expr_wow, true),
            PictureOption("u264_s1_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u264_s1_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u264_s1_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u264_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "童话",
        targetPinyin = "tónghuà",
        targetTranslation = "cerita dongeng",
        correctAnswer = "cerita dongeng",
        audioToSpeak = "童话",
        pictureOptions = listOf(
            PictureOption("u264_s1_p1_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u264_s1_p1_q3_pc2_opt3", "cerita dongeng", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u264_s1_p1_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u264_s1_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u264_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s1_p1_q3_1", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s1_p1_q3_2", "信念", "xìnniàn", "keyakinan teguh"),
            MatchPairItem("u264_s1_p1_q3_3", "神奇", "shénqí", "ajaib / menakjubkan"),
            MatchPairItem("u264_s1_p1_q3_4", "童话", "tónghuà", "cerita dongeng")
        )
    ),
    Exercise(
        id = "u264_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jiwa / batin",
        sentenceWithBlank = "心灵 (________)",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        correctAnswer = "xinling",
        keyboardKeys = listOf("x", "i", "n", "l", "g", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "心灵"
    ),
    Exercise(
        id = "u264_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keyakinan teguh",
        sentenceWithBlank = "信念 (________)",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        correctAnswer = "xinnian",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "信念"
    ),
    Exercise(
        id = "u264_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阅读 好书 能够 滋养 心灵 带来 内心 平静",
        targetPinyin = "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng",
        targetTranslation = "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.",
        options = listOf(
            "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.",
        audioToSpeak = "阅读好书能够滋养心灵带来内心平静。"
    ),
    Exercise(
        id = "u264_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "正是 坚定的 信念 支撑 他 走过 艰难 岁月",
        targetPinyin = "Zhèngshì jiāndìngde xìnniàn zhīchēng tā zǒuguò jiānnán suìyuè",
        targetTranslation = "Keyakinan teguhlah yang menopangnya melewati masa-masa sulit.",
        options = listOf(
            "Keyakinan teguhlah yang menopangnya melewati masa-masa sulit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keyakinan teguhlah yang menopangnya melewati masa-masa sulit.",
        audioToSpeak = "正是坚定的信念支撑他走过艰难岁月。"
    ),
    Exercise(
        id = "u264_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "阅读 好书 能够 滋养 心灵 带来 内心 平静",
        targetPinyin = "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng",
        targetTranslation = "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.",
        sentenceWithBlank = "Membaca buku bermutu dapat menyegarkan ________ dan memberi ketenangan.",
        options = listOf("ajaib", "jiwa", "cerita dongeng", "keyakinan teguh"),
        correctAnswer = "jiwa",
        audioToSpeak = "阅读好书能够滋养心灵带来内心平静。"
    ),
    Exercise(
        id = "u264_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.",
        targetHanzi = "阅读 好书 能够 滋养 心灵 带来 内心 平静",
        targetPinyin = "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng",
        wordChips = listOf("带来:dàilái", "阅读:Yuèdú", "好书:hǎoshū", "能够:nénggòu", "滋养:zīyǎng", "平静:píngjìng", "内心:nèixīn", "心灵:xīnlíng"),
        correctAnswer = "阅读,好书,能够,滋养,心灵,带来,内心,平静",
        illustrationRes = 0,
        audioToSpeak = "阅读好书能够滋养心灵带来内心平静。"
    ),
    Exercise(
        id = "u264_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Keyakinan teguhlah yang menopangnya melewati masa-masa sulit.",
        targetHanzi = "正是 坚定的 信念 支撑 他 走过 艰难 岁月",
        targetPinyin = "Zhèngshì jiāndìngde xìnniàn zhīchēng tā zǒuguò jiānnán suìyuè",
        wordChips = listOf("他:tā", "岁月:suìyuè", "艰难:jiānnán", "正是:Zhèngshì", "坚定的:jiāndìngde", "走过:zǒuguò", "信念:xìnniàn", "支撑:zhīchēng"),
        correctAnswer = "正是,坚定的,信念,支撑,他,走过,艰难,岁月",
        audioToSpeak = "正是坚定的信念支撑他走过艰难岁月。"
    )
)

val bab264Stage1Part2Exercises = listOf(
    Exercise(
        id = "u264_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s1_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u264_s1_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u264_s1_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u264_s1_p2_p1_1", "keyakinan teguh", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u264_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神奇",
        targetPinyin = "shénqí",
        targetTranslation = "ajaib / menakjubkan",
        correctAnswer = "ajaib / menakjubkan",
        audioToSpeak = "神奇",
        pictureOptions = listOf(
            PictureOption("u264_s1_p2_p2_1", "ajaib / menakjubkan", "", R.drawable.art_expr_wow, true),
            PictureOption("u264_s1_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u264_s1_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u264_s1_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u264_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s1_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u264_s1_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u264_s1_p2_q3_pc1_opt3", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s1_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u264_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "童话",
        targetPinyin = "tónghuà",
        targetTranslation = "cerita dongeng",
        correctAnswer = "cerita dongeng",
        audioToSpeak = "童话",
        pictureOptions = listOf(
            PictureOption("u264_s1_p2_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u264_s1_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u264_s1_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u264_s1_p2_q3_pc2_opt4", "cerita dongeng", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u264_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s1_p2_q3_1", "信念", "xìnniàn", "keyakinan teguh"),
            MatchPairItem("u264_s1_p2_q3_2", "神奇", "shénqí", "ajaib / menakjubkan"),
            MatchPairItem("u264_s1_p2_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s1_p2_q3_4", "童话", "tónghuà", "cerita dongeng")
        )
    ),
    Exercise(
        id = "u264_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keyakinan teguh",
        sentenceWithBlank = "信念 (________)",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        correctAnswer = "xinnian",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "信念"
    ),
    Exercise(
        id = "u264_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ajaib / menakjubkan",
        sentenceWithBlank = "神奇 (________)",
        targetHanzi = "神奇",
        targetPinyin = "shénqí",
        correctAnswer = "shenqi",
        keyboardKeys = listOf("s", "h", "e", "n", "q", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "神奇"
    ),
    Exercise(
        id = "u264_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大自然的 变化 真是 既 美丽 又 神奇",
        targetPinyin = "Dàzìránde biànhuà zhēnshì jì měilì yòu shénqí",
        targetTranslation = "Keajaiban alam sungguh indah sekaligus menakjubkan.",
        options = listOf(
            "Keajaiban alam sungguh indah sekaligus menakjubkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keajaiban alam sungguh indah sekaligus menakjubkan.",
        audioToSpeak = "大自然的变化真是既美丽又神奇。"
    ),
    Exercise(
        id = "u264_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 心里 有 信念 再大的 困难 也能 克服",
        targetPinyin = "Zhǐyào xīnlǐ yǒu xìnniàn zàidàde kùnnan yěnéng kèfú",
        targetTranslation = "Asal ada keyakinan di hati, kesulitan sebesar apa pun bisa diatasi.",
        options = listOf(
            "Asal ada keyakinan di hati, kesulitan sebesar apa pun bisa diatasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asal ada keyakinan di hati, kesulitan sebesar apa pun bisa diatasi.",
        audioToSpeak = "只要心里有信念再大的困难也能克服。"
    ),
    Exercise(
        id = "u264_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大自然的 变化 真是 既 美丽 又 神奇",
        targetPinyin = "Dàzìránde biànhuà zhēnshì jì měilì yòu shénqí",
        targetTranslation = "Keajaiban alam sungguh indah sekaligus menakjubkan.",
        sentenceWithBlank = "Arti dari 「信念」 adalah ________.",
        options = listOf("ajaib", "cerita dongeng", "jiwa", "keyakinan teguh"),
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "大自然的变化真是既美丽又神奇。"
    ),
    Exercise(
        id = "u264_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keajaiban alam sungguh indah sekaligus menakjubkan.",
        targetHanzi = "大自然的 变化 真是 既 美丽 又 神奇",
        targetPinyin = "Dàzìránde biànhuà zhēnshì jì měilì yòu shénqí",
        wordChips = listOf("又:yòu", "既:jì", "美丽:měilì", "真是:zhēnshì", "大自然的:Dàzìránde", "神奇:shénqí", "变化:biànhuà"),
        correctAnswer = "大自然的,变化,真是,既,美丽,又,神奇",
        illustrationRes = 0,
        audioToSpeak = "大自然的变化真是既美丽又神奇。"
    ),
    Exercise(
        id = "u264_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Asal ada keyakinan di hati, kesulitan sebesar apa pun bisa diatasi.",
        targetHanzi = "只要 心里 有 信念 再大的 困难 也能 克服",
        targetPinyin = "Zhǐyào xīnlǐ yǒu xìnniàn zàidàde kùnnan yěnéng kèfú",
        wordChips = listOf("克服:kèfú", "信念:xìnniàn", "心里:xīnlǐ", "有:yǒu", "只要:Zhǐyào", "也能:yěnéng", "再大的:zàidàde", "困难:kùnnan"),
        correctAnswer = "只要,心里,有,信念,再大的,困难,也能,克服",
        audioToSpeak = "只要心里有信念再大的困难也能克服。"
    )
)
