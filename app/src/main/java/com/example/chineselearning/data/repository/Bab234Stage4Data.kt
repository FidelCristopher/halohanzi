package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 234 - Stage 4: Probabilitas, Laju & Output
 * Kosakata: 概率 (gàilǜ), 率 (lǜ), 输出 (shūchū)
 */

val bab234Stage4Part1Exercises = listOf(
    Exercise(
        id = "u234_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气预报说明天下雨的概率很高",
        targetPinyin = "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo",
        targetTranslation = "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.",
        dialogueSpeakerText = "大家一起努力让成功率大大提高",
        dialogueSpeakerPinyin = "Dàjiā yìqǐ nǔlì ràng chénggōng lǜ dàdà tígāo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "概率:gàilǜ", "明天:míngtiān", "天气预报:Tiānqìyùbào", "的:de", "下雨:xiàyǔ", "高:gāo", "说:shuō"),
        correctAnswer = "天气预报,说,明天,下雨,的,概率,很,高",
        audioToSpeak = "天气预报说明天下雨的概率很高。"
    ),
    Exercise(
        id = "u234_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家一起努力让成功率大大提高",
        targetPinyin = "Dàjiā yìqǐ nǔlì ràng chénggōng lǜ dàdà tígāo",
        targetTranslation = "Semua bekerja keras bersama sehingga rasio keberhasilan meningkat drastis.",
        dialogueSpeakerText = "天气预报说明天下雨的概率很高",
        dialogueSpeakerPinyin = "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("努力:nǔlì", "提高:tígāo", "大家:Dàjiā", "让:ràng", "率:lǜ", "大大:dàdà", "一起:yìqǐ", "成功:chénggōng"),
        correctAnswer = "大家,一起,努力,让,成功,率,大大,提高",
        audioToSpeak = "大家一起努力让成功率大大提高。"
    ),
    Exercise(
        id = "u234_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气预报说明天下雨的概率很高",
        targetPinyin = "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo",
        targetTranslation = "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.",
        sentenceWithBlank = "____ 说 明天 下雨 的 概率 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气预报:Tiānqìyùbào", "高:gāo", "很:hěn", "概率:gàilǜ"),
        correctAnswer = "天气预报,高",
        audioToSpeak = "天气预报说明天下雨的概率很高。"
    ),
    Exercise(
        id = "u234_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家一起努力让成功率大大提高",
        targetPinyin = "Dàjiā yìqǐ nǔlì ràng chénggōng lǜ dàdà tígāo",
        targetTranslation = "Semua bekerja keras bersama sehingga rasio keberhasilan meningkat drastis.",
        sentenceWithBlank = "____ 一起 努力 让 成功 率 大大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "提高:tígāo", "努力:nǔlì", "让:ràng"),
        correctAnswer = "大家,提高",
        audioToSpeak = "大家一起努力让成功率大大提高。"
    ),
    Exercise(
        id = "u234_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "概率",
        targetPinyin = "gàilǜ",
        targetTranslation = "kemungkinan / probabilitas",
        correctAnswer = "kemungkinan / probabilitas",
        audioToSpeak = "概率",
        pictureOptions = listOf(
            PictureOption("u234_s4_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u234_s4_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u234_s4_p1_p1_1", "kemungkinan / probabilitas", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u234_s4_p1_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u234_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "率",
        targetPinyin = "lǜ",
        targetTranslation = "laju / rasio",
        correctAnswer = "laju / rasio",
        audioToSpeak = "率",
        pictureOptions = listOf(
            PictureOption("u234_s4_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u234_s4_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u234_s4_p1_p2_1", "laju / rasio", "", R.drawable.art_work_clipboard, true),
            PictureOption("u234_s4_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u234_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s4_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u234_s4_p1_q3_pc1_opt1", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s4_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u234_s4_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u234_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s4_p1_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u234_s4_p1_q3_pc2_opt2", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s4_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u234_s4_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u234_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s4_p1_q3_1", "概率", "gàilǜ", "kemungkinan / probabilitas"),
            MatchPairItem("u234_s4_p1_q3_2", "率", "lǜ", "laju / rasio"),
            MatchPairItem("u234_s4_p1_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s4_p1_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemungkinan / probabilitas",
        sentenceWithBlank = "概率 (________)",
        targetHanzi = "概率",
        targetPinyin = "gàilǜ",
        correctAnswer = "gailv",
        keyboardKeys = listOf("g", "a", "i", "l", "v", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "概率"
    ),
    Exercise(
        id = "u234_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laju / rasio",
        sentenceWithBlank = "率 (________)",
        targetHanzi = "率",
        targetPinyin = "lǜ",
        correctAnswer = "lv",
        keyboardKeys = listOf("l", "v", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "率"
    ),
    Exercise(
        id = "u234_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气预报 说 明天 下雨 的 概率 很 高",
        targetPinyin = "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo",
        targetTranslation = "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.",
        options = listOf(
            "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.",
        audioToSpeak = "天气预报说明天下雨的概率很高。"
    ),
    Exercise(
        id = "u234_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 一起 努力 让 成功 率 大大 提高",
        targetPinyin = "Dàjiā yìqǐ nǔlì ràng chénggōng lǜ dàdà tígāo",
        targetTranslation = "Semua bekerja keras bersama sehingga rasio keberhasilan meningkat drastis.",
        options = listOf(
            "Semua bekerja keras bersama sehingga rasio keberhasilan meningkat drastis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua bekerja keras bersama sehingga rasio keberhasilan meningkat drastis.",
        audioToSpeak = "大家一起努力让成功率大大提高。"
    ),
    Exercise(
        id = "u234_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天气预报 说 明天 下雨 的 概率 很 高",
        targetPinyin = "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo",
        targetTranslation = "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.",
        sentenceWithBlank = "Prakiraan cuaca mengatakan ________ hujan besok sangat tinggi.",
        options = listOf("komunikasi", "kemungkinan", "mengirimkan", "menyampaikan"),
        correctAnswer = "kemungkinan",
        audioToSpeak = "天气预报说明天下雨的概率很高。"
    ),
    Exercise(
        id = "u234_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.",
        targetHanzi = "天气预报 说 明天 下雨 的 概率 很 高",
        targetPinyin = "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo",
        wordChips = listOf("很:hěn", "概率:gàilǜ", "明天:míngtiān", "天气预报:Tiānqìyùbào", "的:de", "下雨:xiàyǔ", "高:gāo", "说:shuō"),
        correctAnswer = "天气预报,说,明天,下雨,的,概率,很,高",
        illustrationRes = 0,
        audioToSpeak = "天气预报说明天下雨的概率很高。"
    ),
    Exercise(
        id = "u234_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua bekerja keras bersama sehingga rasio keberhasilan meningkat drastis.",
        targetHanzi = "大家 一起 努力 让 成功 率 大大 提高",
        targetPinyin = "Dàjiā yìqǐ nǔlì ràng chénggōng lǜ dàdà tígāo",
        wordChips = listOf("努力:nǔlì", "提高:tígāo", "大家:Dàjiā", "让:ràng", "率:lǜ", "大大:dàdà", "一起:yìqǐ", "成功:chénggōng"),
        correctAnswer = "大家,一起,努力,让,成功,率,大大,提高",
        audioToSpeak = "大家一起努力让成功率大大提高。"
    )
)

val bab234Stage4Part2Exercises = listOf(
    Exercise(
        id = "u234_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "率",
        targetPinyin = "lǜ",
        targetTranslation = "laju / rasio",
        correctAnswer = "laju / rasio",
        audioToSpeak = "率",
        pictureOptions = listOf(
            PictureOption("u234_s4_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u234_s4_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u234_s4_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u234_s4_p2_p1_1", "laju / rasio", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u234_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "输出",
        targetPinyin = "shūchū",
        targetTranslation = "mengeluarkan / output",
        correctAnswer = "mengeluarkan / output",
        audioToSpeak = "输出",
        pictureOptions = listOf(
            PictureOption("u234_s4_p2_p2_1", "mengeluarkan / output", "", R.drawable.art_pos_out, true),
            PictureOption("u234_s4_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u234_s4_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u234_s4_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u234_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s4_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u234_s4_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u234_s4_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u234_s4_p2_q3_pc1_opt4", "menyampaikan", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s4_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u234_s4_p2_q3_pc2_opt2", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s4_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u234_s4_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u234_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s4_p2_q3_1", "率", "lǜ", "laju / rasio"),
            MatchPairItem("u234_s4_p2_q3_2", "输出", "shūchū", "mengeluarkan / output"),
            MatchPairItem("u234_s4_p2_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s4_p2_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laju / rasio",
        sentenceWithBlank = "率 (________)",
        targetHanzi = "率",
        targetPinyin = "lǜ",
        correctAnswer = "lv",
        keyboardKeys = listOf("l", "v", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "率"
    ),
    Exercise(
        id = "u234_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengeluarkan / output",
        sentenceWithBlank = "输出 (________)",
        targetHanzi = "输出",
        targetPinyin = "shūchū",
        correctAnswer = "shuchu",
        keyboardKeys = listOf("s", "h", "u", "c", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "输出"
    ),
    Exercise(
        id = "u234_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 音响 的 声音 输出 很 清晰",
        targetPinyin = "Zhè tái yīnxiǎng de shēngyīn shūchū hěn qīngxī",
        targetTranslation = "Keluaran suara pengeras suara ini sangat jernih.",
        options = listOf(
            "Keluaran suara pengeras suara ini sangat jernih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keluaran suara pengeras suara ini sangat jernih.",
        audioToSpeak = "这台音响的声音输出很清晰。"
    ),
    Exercise(
        id = "u234_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 锻炼 可以 降低 生病 的 概率",
        targetPinyin = "Jiānchí duànliàn kěyǐ jiàngdī shēngbìng de gàilǜ",
        targetTranslation = "Rutin berolahraga dapat menurunkan kemungkinan sakit.",
        options = listOf(
            "Rutin berolahraga dapat menurunkan kemungkinan sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin berolahraga dapat menurunkan kemungkinan sakit.",
        audioToSpeak = "坚持锻炼可以降低生病的概率。"
    ),
    Exercise(
        id = "u234_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 台 音响 的 声音 输出 很 清晰",
        targetPinyin = "Zhè tái yīnxiǎng de shēngyīn shūchū hěn qīngxī",
        targetTranslation = "Keluaran suara pengeras suara ini sangat jernih.",
        sentenceWithBlank = "Arti dari 「率」 adalah ________.",
        options = listOf("mengirimkan", "menyampaikan", "komunikasi", "laju"),
        correctAnswer = "laju",
        audioToSpeak = "这台音响的声音输出很清晰。"
    ),
    Exercise(
        id = "u234_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluaran suara pengeras suara ini sangat jernih.",
        targetHanzi = "这 台 音响 的 声音 输出 很 清晰",
        targetPinyin = "Zhè tái yīnxiǎng de shēngyīn shūchū hěn qīngxī",
        wordChips = listOf("音响:yīnxiǎng", "输出:shūchū", "清晰:qīngxī", "很:hěn", "台:tái", "声音:shēngyīn", "的:de", "这:Zhè"),
        correctAnswer = "这,台,音响,的,声音,输出,很,清晰",
        illustrationRes = 0,
        audioToSpeak = "这台音响的声音输出很清晰。"
    ),
    Exercise(
        id = "u234_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rutin berolahraga dapat menurunkan kemungkinan sakit.",
        targetHanzi = "坚持 锻炼 可以 降低 生病 的 概率",
        targetPinyin = "Jiānchí duànliàn kěyǐ jiàngdī shēngbìng de gàilǜ",
        wordChips = listOf("可以:kěyǐ", "的:de", "生病:shēngbìng", "概率:gàilǜ", "降低:jiàngdī", "坚持:Jiānchí", "锻炼:duànliàn"),
        correctAnswer = "坚持,锻炼,可以,降低,生病,的,概率",
        audioToSpeak = "坚持锻炼可以降低生病的概率。"
    )
)
