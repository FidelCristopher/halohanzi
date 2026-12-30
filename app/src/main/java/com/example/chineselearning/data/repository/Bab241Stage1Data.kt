package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 241 - Stage 1: Pembagian Kerja, Koordinasi & Pengawas
 * Kosakata: 分工 (fēngōng), 协调 (xiétiáo), 主管 (zhǔguǎn)
 */

val bab241Stage1Part1Exercises = listOf(
    Exercise(
        id = "u241_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家分工明确工作效率提高很多",
        targetPinyin = "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō",
        targetTranslation = "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.",
        dialogueSpeakerText = "我们需要提前协调好会议时间",
        dialogueSpeakerPinyin = "Wǒmen xūyào tíqián xiétiáo hǎo huìyì shíjiān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工作:gōngzuò", "明确:míngquè", "大家:Dàjiā", "提高:tígāo", "分工:fēngōng", "效率:xiàolǜ", "很多:hěnduō"),
        correctAnswer = "大家,分工,明确,工作,效率,提高,很多",
        audioToSpeak = "大家分工明确工作效率提高很多。"
    ),
    Exercise(
        id = "u241_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们需要提前协调好会议时间",
        targetPinyin = "Wǒmen xūyào tíqián xiétiáo hǎo huìyì shíjiān",
        targetTranslation = "Kita perlu mengoordinasikan waktu rapat lebih awal.",
        dialogueSpeakerText = "大家分工明确工作效率提高很多",
        dialogueSpeakerPinyin = "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō",
        dialogueBlankIsFirst = false,
        wordChips = listOf("提前:tíqián", "需要:xūyào", "会议:huìyì", "好:hǎo", "我们:Wǒmen", "时间:shíjiān", "协调:xiétiáo"),
        correctAnswer = "我们,需要,提前,协调,好,会议,时间",
        audioToSpeak = "我们需要提前协调好会议时间。"
    ),
    Exercise(
        id = "u241_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家分工明确工作效率提高很多",
        targetPinyin = "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō",
        targetTranslation = "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.",
        sentenceWithBlank = "____ 分工 明确 工作 效率 提高 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "很多:hěnduō", "工作:gōngzuò", "明确:míngquè"),
        correctAnswer = "大家,很多",
        audioToSpeak = "大家分工明确工作效率提高很多。"
    ),
    Exercise(
        id = "u241_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们需要提前协调好会议时间",
        targetPinyin = "Wǒmen xūyào tíqián xiétiáo hǎo huìyì shíjiān",
        targetTranslation = "Kita perlu mengoordinasikan waktu rapat lebih awal.",
        sentenceWithBlank = "____ 需要 提前 协调 好 会议 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "时间:shíjiān", "提前:tíqián", "需要:xūyào"),
        correctAnswer = "我们,时间",
        audioToSpeak = "我们需要提前协调好会议时间。"
    ),
    Exercise(
        id = "u241_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s1_p1_p1_1", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s1_p1_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u241_s1_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u241_s1_p1_p1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u241_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s1_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u241_s1_p1_p2_1", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s1_p1_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u241_s1_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u241_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主管",
        targetPinyin = "zhǔguǎn",
        targetTranslation = "pengawas / kepala bagian",
        correctAnswer = "pengawas / kepala bagian",
        audioToSpeak = "主管",
        pictureOptions = listOf(
            PictureOption("u241_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u241_s1_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u241_s1_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u241_s1_p1_q3_pc1_opt3", "pengawas / kepala bagian", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u241_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考察",
        targetPinyin = "kǎochá",
        targetTranslation = "meninjau / survei",
        correctAnswer = "meninjau / survei",
        audioToSpeak = "考察",
        pictureOptions = listOf(
            PictureOption("u241_s1_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u241_s1_p1_q3_pc2_opt4", "meninjau / survei", "", R.drawable.art_search_magnifier, true),
            PictureOption("u241_s1_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u241_s1_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u241_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s1_p1_q3_1", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s1_p1_q3_2", "协调", "xiétiáo", "berkoordinasi"),
            MatchPairItem("u241_s1_p1_q3_3", "主管", "zhǔguǎn", "pengawas / kepala bagian"),
            MatchPairItem("u241_s1_p1_q3_4", "考察", "kǎochá", "meninjau / survei")
        )
    ),
    Exercise(
        id = "u241_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pembagian kerja",
        sentenceWithBlank = "分工 (________)",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        correctAnswer = "fengong",
        keyboardKeys = listOf("f", "e", "n", "g", "o", "a", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "分工"
    ),
    Exercise(
        id = "u241_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkoordinasi",
        sentenceWithBlank = "协调 (________)",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        correctAnswer = "xietiao",
        keyboardKeys = listOf("x", "i", "e", "t", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "协调"
    ),
    Exercise(
        id = "u241_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 分工 明确 工作 效率 提高 很多",
        targetPinyin = "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō",
        targetTranslation = "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.",
        options = listOf(
            "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.",
        audioToSpeak = "大家分工明确工作效率提高很多。"
    ),
    Exercise(
        id = "u241_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 需要 提前 协调 好 会议 时间",
        targetPinyin = "Wǒmen xūyào tíqián xiétiáo hǎo huìyì shíjiān",
        targetTranslation = "Kita perlu mengoordinasikan waktu rapat lebih awal.",
        options = listOf(
            "Kita perlu mengoordinasikan waktu rapat lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita perlu mengoordinasikan waktu rapat lebih awal.",
        audioToSpeak = "我们需要提前协调好会议时间。"
    ),
    Exercise(
        id = "u241_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 分工 明确 工作 效率 提高 很多",
        targetPinyin = "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō",
        targetTranslation = "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.",
        sentenceWithBlank = "________ semua orang jelas sehingga efisiensi meningkat pesat.",
        options = listOf("berkoordinasi", "pembagian kerja", "pengawas", "meninjau"),
        correctAnswer = "pembagian kerja",
        audioToSpeak = "大家分工明确工作效率提高很多。"
    ),
    Exercise(
        id = "u241_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.",
        targetHanzi = "大家 分工 明确 工作 效率 提高 很多",
        targetPinyin = "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō",
        wordChips = listOf("工作:gōngzuò", "明确:míngquè", "大家:Dàjiā", "提高:tígāo", "分工:fēngōng", "效率:xiàolǜ", "很多:hěnduō"),
        correctAnswer = "大家,分工,明确,工作,效率,提高,很多",
        illustrationRes = 0,
        audioToSpeak = "大家分工明确工作效率提高很多。"
    ),
    Exercise(
        id = "u241_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kita perlu mengoordinasikan waktu rapat lebih awal.",
        targetHanzi = "我们 需要 提前 协调 好 会议 时间",
        targetPinyin = "Wǒmen xūyào tíqián xiétiáo hǎo huìyì shíjiān",
        wordChips = listOf("提前:tíqián", "需要:xūyào", "会议:huìyì", "好:hǎo", "我们:Wǒmen", "时间:shíjiān", "协调:xiétiáo"),
        correctAnswer = "我们,需要,提前,协调,好,会议,时间",
        audioToSpeak = "我们需要提前协调好会议时间。"
    )
)

val bab241Stage1Part2Exercises = listOf(
    Exercise(
        id = "u241_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s1_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u241_s1_p2_p1_1", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s1_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u241_s1_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u241_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主管",
        targetPinyin = "zhǔguǎn",
        targetTranslation = "pengawas / kepala bagian",
        correctAnswer = "pengawas / kepala bagian",
        audioToSpeak = "主管",
        pictureOptions = listOf(
            PictureOption("u241_s1_p2_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u241_s1_p2_p2_1", "pengawas / kepala bagian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u241_s1_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u241_s1_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u241_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s1_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u241_s1_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u241_s1_p2_q3_pc1_opt3", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s1_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u241_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考察",
        targetPinyin = "kǎochá",
        targetTranslation = "meninjau / survei",
        correctAnswer = "meninjau / survei",
        audioToSpeak = "考察",
        pictureOptions = listOf(
            PictureOption("u241_s1_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u241_s1_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u241_s1_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u241_s1_p2_q3_pc2_opt2", "meninjau / survei", "", R.drawable.art_search_magnifier, true)
        )
    ),
    Exercise(
        id = "u241_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s1_p2_q3_1", "协调", "xiétiáo", "berkoordinasi"),
            MatchPairItem("u241_s1_p2_q3_2", "主管", "zhǔguǎn", "pengawas / kepala bagian"),
            MatchPairItem("u241_s1_p2_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s1_p2_q3_4", "考察", "kǎochá", "meninjau / survei")
        )
    ),
    Exercise(
        id = "u241_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkoordinasi",
        sentenceWithBlank = "协调 (________)",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        correctAnswer = "xietiao",
        keyboardKeys = listOf("x", "i", "e", "t", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "协调"
    ),
    Exercise(
        id = "u241_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengawas / kepala bagian",
        sentenceWithBlank = "主管 (________)",
        targetHanzi = "主管",
        targetPinyin = "zhǔguǎn",
        correctAnswer = "zhuguan",
        keyboardKeys = listOf("z", "h", "u", "g", "a", "n", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "主管"
    ),
    Exercise(
        id = "u241_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请假 前 要 先 告诉 部门 主管",
        targetPinyin = "Qǐngjià qián yào xiān gàosu bùmén zhǔguǎn",
        targetTranslation = "Sebelum izin cuti, harus memberi tahu kepala bagian dulu.",
        options = listOf(
            "Sebelum izin cuti, harus memberi tahu kepala bagian dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum izin cuti, harus memberi tahu kepala bagian dulu.",
        audioToSpeak = "请假前要先告诉部门主管。"
    ),
    Exercise(
        id = "u241_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "团队 之间 协调 顺畅 任务 才能 完成",
        targetPinyin = "Tuánduì zhījiān xiétiáo shùnchàng rènwu cáinéng wánchéng",
        targetTranslation = "Koordinasi antartim harus lancar agar tugas dapat selesai.",
        options = listOf(
            "Koordinasi antartim harus lancar agar tugas dapat selesai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Koordinasi antartim harus lancar agar tugas dapat selesai.",
        audioToSpeak = "团队之间协调顺畅任务才能完成。"
    ),
    Exercise(
        id = "u241_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请假 前 要 先 告诉 部门 主管",
        targetPinyin = "Qǐngjià qián yào xiān gàosu bùmén zhǔguǎn",
        targetTranslation = "Sebelum izin cuti, harus memberi tahu kepala bagian dulu.",
        sentenceWithBlank = "Arti dari 「协调」 adalah ________.",
        options = listOf("pengawas", "pembagian kerja", "berkoordinasi", "meninjau"),
        correctAnswer = "berkoordinasi",
        audioToSpeak = "请假前要先告诉部门主管。"
    ),
    Exercise(
        id = "u241_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum izin cuti, harus memberi tahu kepala bagian dulu.",
        targetHanzi = "请假 前 要 先 告诉 部门 主管",
        targetPinyin = "Qǐngjià qián yào xiān gàosu bùmén zhǔguǎn",
        wordChips = listOf("请假:Qǐngjià", "先:xiān", "前:qián", "部门:bùmén", "告诉:gàosu", "主管:zhǔguǎn", "要:yào"),
        correctAnswer = "请假,前,要,先,告诉,部门,主管",
        illustrationRes = 0,
        audioToSpeak = "请假前要先告诉部门主管。"
    ),
    Exercise(
        id = "u241_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Koordinasi antartim harus lancar agar tugas dapat selesai.",
        targetHanzi = "团队 之间 协调 顺畅 任务 才能 完成",
        targetPinyin = "Tuánduì zhījiān xiétiáo shùnchàng rènwu cáinéng wánchéng",
        wordChips = listOf("团队:Tuánduì", "完成:wánchéng", "才能:cáinéng", "之间:zhījiān", "顺畅:shùnchàng", "任务:rènwu", "协调:xiétiáo"),
        correctAnswer = "团队,之间,协调,顺畅,任务,才能,完成",
        audioToSpeak = "团队之间协调顺畅任务才能完成。"
    )
)
