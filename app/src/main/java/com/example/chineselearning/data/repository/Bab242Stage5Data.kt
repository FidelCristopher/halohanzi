package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 242 - Stage 5: Menyertai, Manfaat & Hambatan
 * Kosakata: 伴随 (bànsuí), 益处 (yìchù), 障碍 (zhàng'ài)
 */

val bab242Stage5Part1Exercises = listOf(
    Exercise(
        id = "u242_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "优美的音乐伴随我们度过愉快夜晚",
        targetPinyin = "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn",
        targetTranslation = "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.",
        dialogueSpeakerText = "每天坚持晨跑对身体很有益处",
        dialogueSpeakerPinyin = "Měitiān jiānchí chénpǎo duì shēntǐ hěnyǒu yìchù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("度过:dùguò", "愉快:yúkuài", "伴随:bànsuí", "音乐:yīnyuè", "夜晚:yèwǎn", "我们:wǒmen", "优美的:Yōuměide"),
        correctAnswer = "优美的,音乐,伴随,我们,度过,愉快,夜晚",
        audioToSpeak = "优美的音乐伴随我们度过愉快夜晚。"
    ),
    Exercise(
        id = "u242_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每天坚持晨跑对身体很有益处",
        targetPinyin = "Měitiān jiānchí chénpǎo duì shēntǐ hěnyǒu yìchù",
        targetTranslation = "Rutin lari pagi setiap hari sangat bermanfaat bagi tubuh.",
        dialogueSpeakerText = "优美的音乐伴随我们度过愉快夜晚",
        dialogueSpeakerPinyin = "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("益处:yìchù", "对:duì", "身体:shēntǐ", "晨跑:chénpǎo", "很有:hěnyǒu", "每天:Měitiān", "坚持:jiānchí"),
        correctAnswer = "每天,坚持,晨跑,对,身体,很有,益处",
        audioToSpeak = "每天坚持晨跑对身体很有益处。"
    ),
    Exercise(
        id = "u242_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "优美的音乐伴随我们度过愉快夜晚",
        targetPinyin = "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn",
        targetTranslation = "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.",
        sentenceWithBlank = "____ 音乐 伴随 我们 度过 愉快 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("优美的:Yōuměide", "夜晚:yèwǎn", "度过:dùguò", "愉快:yúkuài"),
        correctAnswer = "优美的,夜晚",
        audioToSpeak = "优美的音乐伴随我们度过愉快夜晚。"
    ),
    Exercise(
        id = "u242_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每天坚持晨跑对身体很有益处",
        targetPinyin = "Měitiān jiānchí chénpǎo duì shēntǐ hěnyǒu yìchù",
        targetTranslation = "Rutin lari pagi setiap hari sangat bermanfaat bagi tubuh.",
        sentenceWithBlank = "____ 坚持 晨跑 对 身体 很有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每天:Měitiān", "益处:yìchù", "对:duì", "身体:shēntǐ"),
        correctAnswer = "每天,益处",
        audioToSpeak = "每天坚持晨跑对身体很有益处。"
    ),
    Exercise(
        id = "u242_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伴随",
        targetPinyin = "bànsuí",
        targetTranslation = "menyertai / mengiringi",
        correctAnswer = "menyertai / mengiringi",
        audioToSpeak = "伴随",
        pictureOptions = listOf(
            PictureOption("u242_s5_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u242_s5_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u242_s5_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u242_s5_p1_p1_1", "menyertai / mengiringi", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u242_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "益处",
        targetPinyin = "yìchù",
        targetTranslation = "manfaat / kegunaan",
        correctAnswer = "manfaat / kegunaan",
        audioToSpeak = "益处",
        pictureOptions = listOf(
            PictureOption("u242_s5_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u242_s5_p1_p2_1", "manfaat / kegunaan", "", R.drawable.art_two_friends, true),
            PictureOption("u242_s5_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u242_s5_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u242_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s5_p1_q3_pc1_opt4", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s5_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u242_s5_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u242_s5_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u242_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s5_p1_q3_pc2_opt4", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s5_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u242_s5_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u242_s5_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u242_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s5_p1_q3_1", "伴随", "bànsuí", "menyertai / mengiringi"),
            MatchPairItem("u242_s5_p1_q3_2", "益处", "yìchù", "manfaat / kegunaan"),
            MatchPairItem("u242_s5_p1_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s5_p1_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyertai / mengiringi",
        sentenceWithBlank = "伴随 (________)",
        targetHanzi = "伴随",
        targetPinyin = "bànsuí",
        correctAnswer = "bansui",
        keyboardKeys = listOf("b", "a", "n", "s", "u", "i", "e", "o", "d", "g", "h", "j"),
        audioToSpeak = "伴随"
    ),
    Exercise(
        id = "u242_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manfaat / kegunaan",
        sentenceWithBlank = "益处 (________)",
        targetHanzi = "益处",
        targetPinyin = "yìchù",
        correctAnswer = "yichu",
        keyboardKeys = listOf("y", "i", "c", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "益处"
    ),
    Exercise(
        id = "u242_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "优美的 音乐 伴随 我们 度过 愉快 夜晚",
        targetPinyin = "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn",
        targetTranslation = "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.",
        options = listOf(
            "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.",
        audioToSpeak = "优美的音乐伴随我们度过愉快夜晚。"
    ),
    Exercise(
        id = "u242_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 坚持 晨跑 对 身体 很有 益处",
        targetPinyin = "Měitiān jiānchí chénpǎo duì shēntǐ hěnyǒu yìchù",
        targetTranslation = "Rutin lari pagi setiap hari sangat bermanfaat bagi tubuh.",
        options = listOf(
            "Rutin lari pagi setiap hari sangat bermanfaat bagi tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin lari pagi setiap hari sangat bermanfaat bagi tubuh.",
        audioToSpeak = "每天坚持晨跑对身体很有益处。"
    ),
    Exercise(
        id = "u242_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "优美的 音乐 伴随 我们 度过 愉快 夜晚",
        targetPinyin = "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn",
        targetTranslation = "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.",
        sentenceWithBlank = "Arti dari 「伴随」 adalah ________.",
        options = listOf("menyertai", "membicarakan", "bernegosiasi", "wawancara"),
        correctAnswer = "menyertai",
        audioToSpeak = "优美的音乐伴随我们度过愉快夜晚。"
    ),
    Exercise(
        id = "u242_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.",
        targetHanzi = "优美的 音乐 伴随 我们 度过 愉快 夜晚",
        targetPinyin = "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn",
        wordChips = listOf("度过:dùguò", "愉快:yúkuài", "伴随:bànsuí", "音乐:yīnyuè", "夜晚:yèwǎn", "我们:wǒmen", "优美的:Yōuměide"),
        correctAnswer = "优美的,音乐,伴随,我们,度过,愉快,夜晚",
        illustrationRes = 0,
        audioToSpeak = "优美的音乐伴随我们度过愉快夜晚。"
    ),
    Exercise(
        id = "u242_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rutin lari pagi setiap hari sangat bermanfaat bagi tubuh.",
        targetHanzi = "每天 坚持 晨跑 对 身体 很有 益处",
        targetPinyin = "Měitiān jiānchí chénpǎo duì shēntǐ hěnyǒu yìchù",
        wordChips = listOf("益处:yìchù", "对:duì", "身体:shēntǐ", "晨跑:chénpǎo", "很有:hěnyǒu", "每天:Měitiān", "坚持:jiānchí"),
        correctAnswer = "每天,坚持,晨跑,对,身体,很有,益处",
        audioToSpeak = "每天坚持晨跑对身体很有益处。"
    )
)

val bab242Stage5Part2Exercises = listOf(
    Exercise(
        id = "u242_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "益处",
        targetPinyin = "yìchù",
        targetTranslation = "manfaat / kegunaan",
        correctAnswer = "manfaat / kegunaan",
        audioToSpeak = "益处",
        pictureOptions = listOf(
            PictureOption("u242_s5_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u242_s5_p2_p1_1", "manfaat / kegunaan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u242_s5_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u242_s5_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u242_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "障碍",
        targetPinyin = "zhàng'ài",
        targetTranslation = "hambatan / rintangan",
        correctAnswer = "hambatan / rintangan",
        audioToSpeak = "障碍",
        pictureOptions = listOf(
            PictureOption("u242_s5_p2_p2_1", "hambatan / rintangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u242_s5_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u242_s5_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u242_s5_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u242_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s5_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u242_s5_p2_q3_pc1_opt1", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s5_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u242_s5_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u242_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s5_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u242_s5_p2_q3_pc2_opt2", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s5_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u242_s5_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u242_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s5_p2_q3_1", "益处", "yìchù", "manfaat / kegunaan"),
            MatchPairItem("u242_s5_p2_q3_2", "障碍", "zhàng'ài", "hambatan / rintangan"),
            MatchPairItem("u242_s5_p2_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s5_p2_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manfaat / kegunaan",
        sentenceWithBlank = "益处 (________)",
        targetHanzi = "益处",
        targetPinyin = "yìchù",
        correctAnswer = "yichu",
        keyboardKeys = listOf("y", "i", "c", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "益处"
    ),
    Exercise(
        id = "u242_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hambatan / rintangan",
        sentenceWithBlank = "障碍 (________)",
        targetHanzi = "障碍",
        targetPinyin = "zhàng'ài",
        correctAnswer = "zhangai",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "i", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "障碍"
    ),
    Exercise(
        id = "u242_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学好 外语 可以 消除 沟通 上 的 障碍",
        targetPinyin = "Xuéhǎo wàiyǔ kěyǐ xiāochú gōutōng shàng de zhàng'ài",
        targetTranslation = "Menguasai bahasa asing dapat menghilangkan hambatan komunikasi.",
        options = listOf(
            "Menguasai bahasa asing dapat menghilangkan hambatan komunikasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menguasai bahasa asing dapat menghilangkan hambatan komunikasi.",
        audioToSpeak = "学好外语可以消除沟通上的障碍。"
    ),
    Exercise(
        id = "u242_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成长 的 过程 总是 伴随 各种 挑战",
        targetPinyin = "Chéngzhǎng de guòchéng zǒngshì bànsuí gèzhǒng tiǎozhàn",
        targetTranslation = "Proses bertumbuh selalu disertai berbagai tantangan.",
        options = listOf(
            "Proses bertumbuh selalu disertai berbagai tantangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Proses bertumbuh selalu disertai berbagai tantangan.",
        audioToSpeak = "成长的过程总是伴随各种挑战。"
    ),
    Exercise(
        id = "u242_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学好 外语 可以 消除 沟通 上 的 障碍",
        targetPinyin = "Xuéhǎo wàiyǔ kěyǐ xiāochú gōutōng shàng de zhàng'ài",
        targetTranslation = "Menguasai bahasa asing dapat menghilangkan hambatan komunikasi.",
        sentenceWithBlank = "Arti dari 「益处」 adalah ________.",
        options = listOf("wawancara", "manfaat", "membicarakan", "bernegosiasi"),
        correctAnswer = "manfaat",
        audioToSpeak = "学好外语可以消除沟通上的障碍。"
    ),
    Exercise(
        id = "u242_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menguasai bahasa asing dapat menghilangkan hambatan komunikasi.",
        targetHanzi = "学好 外语 可以 消除 沟通 上 的 障碍",
        targetPinyin = "Xuéhǎo wàiyǔ kěyǐ xiāochú gōutōng shàng de zhàng'ài",
        wordChips = listOf("障碍:zhàng'ài", "消除:xiāochú", "外语:wàiyǔ", "的:de", "沟通:gōutōng", "学好:Xuéhǎo", "上:shàng", "可以:kěyǐ"),
        correctAnswer = "学好,外语,可以,消除,沟通,上,的,障碍",
        illustrationRes = 0,
        audioToSpeak = "学好外语可以消除沟通上的障碍。"
    ),
    Exercise(
        id = "u242_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Proses bertumbuh selalu disertai berbagai tantangan.",
        targetHanzi = "成长 的 过程 总是 伴随 各种 挑战",
        targetPinyin = "Chéngzhǎng de guòchéng zǒngshì bànsuí gèzhǒng tiǎozhàn",
        wordChips = listOf("总是:zǒngshì", "挑战:tiǎozhàn", "各种:gèzhǒng", "的:de", "成长:Chéngzhǎng", "伴随:bànsuí", "过程:guòchéng"),
        correctAnswer = "成长,的,过程,总是,伴随,各种,挑战",
        audioToSpeak = "成长的过程总是伴随各种挑战。"
    )
)
