package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 30 - Stage 4: Langsung & Dari
 * Kosakata: 就 (jiù), 从 (cóng)
 */

val bab30Stage4Part1Exercises = listOf(
    Exercise(
        id = "u30_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我马上就过去",
        targetPinyin = "Wǒ mǎshàng jiù guòqù",
        targetTranslation = "Saya segera langsung ke sana.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "就:jiù", "过去:guòqù", "马上:mǎshàng"),
        correctAnswer = "我,马上,就,过去",
        audioToSpeak = "我马上就过去。"
    ),
    Exercise(
        id = "u30_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我从雅加达来",
        targetPinyin = "Wǒ cóng Yǎjiādá lái",
        targetTranslation = "Saya datang dari Jakarta.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("从:cóng", "我:Wǒ", "雅加达:Yǎjiādá", "来:lái"),
        correctAnswer = "我,从,雅加达,来",
        audioToSpeak = "我从雅加达来。"
    ),
    Exercise(
        id = "u30_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我马上就过去",
        targetPinyin = "Wǒ mǎshàng jiù guòqù",
        targetTranslation = "Saya segera langsung ke sana.",
        sentenceWithBlank = "____ 马上 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "过去:guòqù", "就:jiù", "马上:mǎshàng"),
        correctAnswer = "我,过去",
        audioToSpeak = "我马上就过去。"
    ),
    Exercise(
        id = "u30_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我从雅加达来",
        targetPinyin = "Wǒ cóng Yǎjiādá lái",
        targetTranslation = "Saya datang dari Jakarta.",
        sentenceWithBlank = "____ 从 雅加达 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "来:lái", "从:cóng", "雅加达:Yǎjiādá"),
        correctAnswer = "我,来",
        audioToSpeak = "我从雅加达来。"
    ),
    Exercise(
        id = "u30_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就",
        targetPinyin = "jiù",
        targetTranslation = "langsung / segera / tepat",
        correctAnswer = "langsung / segera / tepat",
        audioToSpeak = "就",
        pictureOptions = listOf(
            PictureOption("u30_s4_p1_p1_1", "langsung / segera / tepat", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u30_s4_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u30_s4_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u30_s4_p1_p1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u30_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从",
        targetPinyin = "cóng",
        targetTranslation = "dari",
        correctAnswer = "dari",
        audioToSpeak = "从",
        pictureOptions = listOf(
            PictureOption("u30_s4_p1_p2_1", "dari", "", R.drawable.art_tour_travel, true),
            PictureOption("u30_s4_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u30_s4_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u30_s4_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u30_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s4_p1_q3_pc1_opt1", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u30_s4_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u30_s4_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u30_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s4_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u30_s4_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u30_s4_p1_q3_pc2_opt1", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s4_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u30_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s4_p1_q3_1", "就", "jiù", "langsung / segera / tepat"),
            MatchPairItem("u30_s4_p1_q3_2", "从", "cóng", "dari"),
            MatchPairItem("u30_s4_p1_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s4_p1_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langsung / segera / tepat",
        sentenceWithBlank = "就 (________)",
        targetHanzi = "就",
        targetPinyin = "jiù",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "就"
    ),
    Exercise(
        id = "u30_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dari",
        sentenceWithBlank = "从 (________)",
        targetHanzi = "从",
        targetPinyin = "cóng",
        correctAnswer = "cong",
        keyboardKeys = listOf("c", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "从"
    ),
    Exercise(
        id = "u30_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 马上 就 过去",
        targetPinyin = "Wǒ mǎshàng jiù guòqù",
        targetTranslation = "Saya segera langsung ke sana.",
        options = listOf(
            "Saya segera langsung ke sana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya segera langsung ke sana.",
        audioToSpeak = "我马上就过去。"
    ),
    Exercise(
        id = "u30_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 从 雅加达 来",
        targetPinyin = "Wǒ cóng Yǎjiādá lái",
        targetTranslation = "Saya datang dari Jakarta.",
        options = listOf(
            "Saya datang dari Jakarta.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya datang dari Jakarta.",
        audioToSpeak = "我从雅加达来。"
    ),
    Exercise(
        id = "u30_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 马上 就 过去",
        targetPinyin = "Wǒ mǎshàng jiù guòqù",
        targetTranslation = "Saya segera langsung ke sana.",
        sentenceWithBlank = "Saya segera ________ ke sana.",
        options = listOf("sepuluh ribu", "mal", "langsung", "pekan"),
        correctAnswer = "langsung",
        audioToSpeak = "我马上就过去。"
    ),
    Exercise(
        id = "u30_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya segera langsung ke sana.",
        targetHanzi = "我 马上 就 过去",
        targetPinyin = "Wǒ mǎshàng jiù guòqù",
        wordChips = listOf("我:Wǒ", "就:jiù", "过去:guòqù", "马上:mǎshàng"),
        correctAnswer = "我,马上,就,过去",
        illustrationRes = 0,
        audioToSpeak = "我马上就过去。"
    ),
    Exercise(
        id = "u30_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya datang dari Jakarta.",
        targetHanzi = "我 从 雅加达 来",
        targetPinyin = "Wǒ cóng Yǎjiādá lái",
        wordChips = listOf("从:cóng", "我:Wǒ", "雅加达:Yǎjiādá", "来:lái"),
        correctAnswer = "我,从,雅加达,来",
        audioToSpeak = "我从雅加达来。"
    )
)

val bab30Stage4Part2Exercises = listOf(
    Exercise(
        id = "u30_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就",
        targetPinyin = "jiù",
        targetTranslation = "langsung / segera / tepat",
        correctAnswer = "langsung / segera / tepat",
        audioToSpeak = "就",
        pictureOptions = listOf(
            PictureOption("u30_s4_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u30_s4_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u30_s4_p2_p1_1", "langsung / segera / tepat", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u30_s4_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u30_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从",
        targetPinyin = "cóng",
        targetTranslation = "dari",
        correctAnswer = "dari",
        audioToSpeak = "从",
        pictureOptions = listOf(
            PictureOption("u30_s4_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u30_s4_p2_p2_1", "dari", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u30_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u30_s4_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u30_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s4_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u30_s4_p2_q3_pc1_opt4", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s4_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u30_s4_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u30_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s4_p2_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u30_s4_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u30_s4_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u30_s4_p2_q3_pc2_opt2", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u30_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s4_p2_q3_1", "就", "jiù", "langsung / segera / tepat"),
            MatchPairItem("u30_s4_p2_q3_2", "从", "cóng", "dari"),
            MatchPairItem("u30_s4_p2_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s4_p2_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langsung / segera / tepat",
        sentenceWithBlank = "就 (________)",
        targetHanzi = "就",
        targetPinyin = "jiù",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "就"
    ),
    Exercise(
        id = "u30_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dari",
        sentenceWithBlank = "从 (________)",
        targetHanzi = "从",
        targetPinyin = "cóng",
        correctAnswer = "cong",
        keyboardKeys = listOf("c", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "从"
    ),
    Exercise(
        id = "u30_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从我家 到学校 坐地铁 十五 分钟 就到",
        targetPinyin = "Cóngwǒjiā dàoxuéxiào zuòdìtiě shíwǔ fēnzhōng jiùdào",
        targetTranslation = "Dari rumah ke sekolah naik MRT lima belas menit langsung sampai.",
        options = listOf(
            "Dari rumah ke sekolah naik MRT lima belas menit langsung sampai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dari rumah ke sekolah naik MRT lima belas menit langsung sampai.",
        audioToSpeak = "从我家到学校坐地铁十五分钟就到。"
    ),
    Exercise(
        id = "u30_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃完 早饭 我就 出门去 公园 跑步",
        targetPinyin = "Chīwán zǎofàn wǒjiù chūménqù gōngyuán pǎobù",
        targetTranslation = "Selesai sarapan saya langsung keluar pergi joging di taman.",
        options = listOf(
            "Selesai sarapan saya langsung keluar pergi joging di taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selesai sarapan saya langsung keluar pergi joging di taman.",
        audioToSpeak = "吃完早饭我就出门去公园跑步。"
    ),
    Exercise(
        id = "u30_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "从我家 到学校 坐地铁 十五 分钟 就到",
        targetPinyin = "Cóngwǒjiā dàoxuéxiào zuòdìtiě shíwǔ fēnzhōng jiùdào",
        targetTranslation = "Dari rumah ke sekolah naik MRT lima belas menit langsung sampai.",
        sentenceWithBlank = "Dari rumah ke sekolah naik MRT lima belas menit ________ sampai.",
        options = listOf("sepuluh ribu", "mal", "langsung", "pekan"),
        correctAnswer = "langsung",
        audioToSpeak = "从我家到学校坐地铁十五分钟就到。"
    ),
    Exercise(
        id = "u30_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari rumah ke sekolah naik MRT lima belas menit langsung sampai.",
        targetHanzi = "从我家 到学校 坐地铁 十五 分钟 就到",
        targetPinyin = "Cóngwǒjiā dàoxuéxiào zuòdìtiě shíwǔ fēnzhōng jiùdào",
        wordChips = listOf("到学校:dàoxuéxiào", "坐地铁:zuòdìtiě", "就到:jiùdào", "从我家:Cóngwǒjiā", "十五:shíwǔ", "分钟:fēnzhōng"),
        correctAnswer = "从我家,到学校,坐地铁,十五,分钟,就到",
        illustrationRes = 0,
        audioToSpeak = "从我家到学校坐地铁十五分钟就到。"
    ),
    Exercise(
        id = "u30_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selesai sarapan saya langsung keluar pergi joging di taman.",
        targetHanzi = "吃完 早饭 我就 出门去 公园 跑步",
        targetPinyin = "Chīwán zǎofàn wǒjiù chūménqù gōngyuán pǎobù",
        wordChips = listOf("吃完:Chīwán", "出门去:chūménqù", "跑步:pǎobù", "公园:gōngyuán", "早饭:zǎofàn", "我就:wǒjiù"),
        correctAnswer = "吃完,早饭,我就,出门去,公园,跑步",
        audioToSpeak = "吃完早饭我就出门去公园跑步。"
    )
)
