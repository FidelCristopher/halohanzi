package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 3: Per Kapita, SDM & Sudut Pandang
 * Kosakata: 人均 (rénjūn), 人事 (rénshì), 立场 (lìchǎng)
 */

val bab236Stage3Part1Exercises = listOf(
    Exercise(
        id = "u236_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家餐厅人均消费大概八十元",
        targetPinyin = "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán",
        targetTranslation = "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.",
        dialogueSpeakerText = "明天上午人事部门会安排面试",
        dialogueSpeakerPinyin = "Míngtiān shàngwǔ rénshì bùmén huì ānpái miànshì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("八十:bāshí", "人均:rénjūn", "消费:xiāofèi", "这家:Zhèjiā", "元:yuán", "大概:dàgài", "餐厅:cāntīng"),
        correctAnswer = "这家,餐厅,人均,消费,大概,八十,元",
        audioToSpeak = "这家餐厅人均消费大概八十元。"
    ),
    Exercise(
        id = "u236_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天上午人事部门会安排面试",
        targetPinyin = "Míngtiān shàngwǔ rénshì bùmén huì ānpái miànshì",
        targetTranslation = "Besok pagi departemen SDM akan menjadwalkan wawancara.",
        dialogueSpeakerText = "这家餐厅人均消费大概八十元",
        dialogueSpeakerPinyin = "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("部门:bùmén", "上午:shàngwǔ", "人事:rénshì", "面试:miànshì", "明天:Míngtiān", "安排:ānpái", "会:huì"),
        correctAnswer = "明天,上午,人事,部门,会,安排,面试",
        audioToSpeak = "明天上午人事部门会安排面试。"
    ),
    Exercise(
        id = "u236_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家餐厅人均消费大概八十元",
        targetPinyin = "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán",
        targetTranslation = "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.",
        sentenceWithBlank = "____ 餐厅 人均 消费 大概 八十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "元:yuán", "八十:bāshí", "人均:rénjūn"),
        correctAnswer = "这家,元",
        audioToSpeak = "这家餐厅人均消费大概八十元。"
    ),
    Exercise(
        id = "u236_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天上午人事部门会安排面试",
        targetPinyin = "Míngtiān shàngwǔ rénshì bùmén huì ānpái miànshì",
        targetTranslation = "Besok pagi departemen SDM akan menjadwalkan wawancara.",
        sentenceWithBlank = "____ 上午 人事 部门 会 安排 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "面试:miànshì", "部门:bùmén", "上午:shàngwǔ"),
        correctAnswer = "明天,面试",
        audioToSpeak = "明天上午人事部门会安排面试。"
    ),
    Exercise(
        id = "u236_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人均",
        targetPinyin = "rénjūn",
        targetTranslation = "per kapita / rata-rata",
        correctAnswer = "per kapita / rata-rata",
        audioToSpeak = "人均",
        pictureOptions = listOf(
            PictureOption("u236_s3_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u236_s3_p1_p1_1", "per kapita / rata-rata", "", R.drawable.art_person_single, true),
            PictureOption("u236_s3_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u236_s3_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u236_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人事",
        targetPinyin = "rénshì",
        targetTranslation = "sumber daya manusia (HR)",
        correctAnswer = "sumber daya manusia (HR)",
        audioToSpeak = "人事",
        pictureOptions = listOf(
            PictureOption("u236_s3_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u236_s3_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u236_s3_p1_p2_1", "sumber daya manusia (HR)", "", R.drawable.art_person_single, true),
            PictureOption("u236_s3_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u236_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s3_p1_q3_pc1_opt2", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s3_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u236_s3_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u236_s3_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u236_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s3_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u236_s3_p1_q3_pc2_opt3", "suasana / adegan", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s3_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u236_s3_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u236_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s3_p1_q3_1", "人均", "rénjūn", "per kapita / rata-rata"),
            MatchPairItem("u236_s3_p1_q3_2", "人事", "rénshì", "sumber daya manusia (HR)"),
            MatchPairItem("u236_s3_p1_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s3_p1_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "per kapita / rata-rata",
        sentenceWithBlank = "人均 (________)",
        targetHanzi = "人均",
        targetPinyin = "rénjūn",
        correctAnswer = "renjun",
        keyboardKeys = listOf("r", "e", "n", "j", "u", "a", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "人均"
    ),
    Exercise(
        id = "u236_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber daya manusia (HR)",
        sentenceWithBlank = "人事 (________)",
        targetHanzi = "人事",
        targetPinyin = "rénshì",
        correctAnswer = "renshi",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "人事"
    ),
    Exercise(
        id = "u236_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 餐厅 人均 消费 大概 八十 元",
        targetPinyin = "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán",
        targetTranslation = "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.",
        options = listOf(
            "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.",
        audioToSpeak = "这家餐厅人均消费大概八十元。"
    ),
    Exercise(
        id = "u236_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 上午 人事 部门 会 安排 面试",
        targetPinyin = "Míngtiān shàngwǔ rénshì bùmén huì ānpái miànshì",
        targetTranslation = "Besok pagi departemen SDM akan menjadwalkan wawancara.",
        options = listOf(
            "Besok pagi departemen SDM akan menjadwalkan wawancara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok pagi departemen SDM akan menjadwalkan wawancara.",
        audioToSpeak = "明天上午人事部门会安排面试。"
    ),
    Exercise(
        id = "u236_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 餐厅 人均 消费 大概 八十 元",
        targetPinyin = "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán",
        targetTranslation = "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.",
        sentenceWithBlank = "Arti dari 「人均」 adalah ________.",
        options = listOf("suasana", "menikmati pemandangan", "per kapita", "jumlah sesi"),
        correctAnswer = "per kapita",
        audioToSpeak = "这家餐厅人均消费大概八十元。"
    ),
    Exercise(
        id = "u236_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.",
        targetHanzi = "这家 餐厅 人均 消费 大概 八十 元",
        targetPinyin = "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán",
        wordChips = listOf("八十:bāshí", "人均:rénjūn", "消费:xiāofèi", "这家:Zhèjiā", "元:yuán", "大概:dàgài", "餐厅:cāntīng"),
        correctAnswer = "这家,餐厅,人均,消费,大概,八十,元",
        illustrationRes = 0,
        audioToSpeak = "这家餐厅人均消费大概八十元。"
    ),
    Exercise(
        id = "u236_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok pagi departemen SDM akan menjadwalkan wawancara.",
        targetHanzi = "明天 上午 人事 部门 会 安排 面试",
        targetPinyin = "Míngtiān shàngwǔ rénshì bùmén huì ānpái miànshì",
        wordChips = listOf("部门:bùmén", "上午:shàngwǔ", "人事:rénshì", "面试:miànshì", "明天:Míngtiān", "安排:ānpái", "会:huì"),
        correctAnswer = "明天,上午,人事,部门,会,安排,面试",
        audioToSpeak = "明天上午人事部门会安排面试。"
    )
)

val bab236Stage3Part2Exercises = listOf(
    Exercise(
        id = "u236_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人事",
        targetPinyin = "rénshì",
        targetTranslation = "sumber daya manusia (HR)",
        correctAnswer = "sumber daya manusia (HR)",
        audioToSpeak = "人事",
        pictureOptions = listOf(
            PictureOption("u236_s3_p2_p1_1", "sumber daya manusia (HR)", "", R.drawable.art_person_single, true),
            PictureOption("u236_s3_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u236_s3_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u236_s3_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u236_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立场",
        targetPinyin = "lìchǎng",
        targetTranslation = "pendirian / sudut pandang",
        correctAnswer = "pendirian / sudut pandang",
        audioToSpeak = "立场",
        pictureOptions = listOf(
            PictureOption("u236_s3_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u236_s3_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u236_s3_p2_p2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u236_s3_p2_p2_1", "pendirian / sudut pandang", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u236_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s3_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u236_s3_p2_q3_pc1_opt2", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s3_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u236_s3_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u236_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s3_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u236_s3_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u236_s3_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u236_s3_p2_q3_pc2_opt1", "suasana / adegan", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u236_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s3_p2_q3_1", "人事", "rénshì", "sumber daya manusia (HR)"),
            MatchPairItem("u236_s3_p2_q3_2", "立场", "lìchǎng", "pendirian / sudut pandang"),
            MatchPairItem("u236_s3_p2_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s3_p2_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber daya manusia (HR)",
        sentenceWithBlank = "人事 (________)",
        targetHanzi = "人事",
        targetPinyin = "rénshì",
        correctAnswer = "renshi",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "人事"
    ),
    Exercise(
        id = "u236_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendirian / sudut pandang",
        sentenceWithBlank = "立场 (________)",
        targetHanzi = "立场",
        targetPinyin = "lìchǎng",
        correctAnswer = "lichang",
        keyboardKeys = listOf("l", "i", "c", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "立场"
    ),
    Exercise(
        id = "u236_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "讨论 问题 时 要 尊重 别人的 立场",
        targetPinyin = "Tǎolùn wèntí shí yào zūnzhòng biérénde lìchǎng",
        targetTranslation = "Saat berdiskusi, kita harus menghormati sudut pandang orang lain.",
        options = listOf(
            "Saat berdiskusi, kita harus menghormati sudut pandang orang lain.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berdiskusi, kita harus menghormati sudut pandang orang lain.",
        audioToSpeak = "讨论问题时要尊重别人的立场。"
    ),
    Exercise(
        id = "u236_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这几年 大家 的 人均 收入 提高 了",
        targetPinyin = "Zhèjǐnián dàjiā de rénjūn shōurù tígāo le",
        targetTranslation = "Beberapa tahun ini pendapatan rata-rata per kapita meningkat.",
        options = listOf(
            "Beberapa tahun ini pendapatan rata-rata per kapita meningkat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa tahun ini pendapatan rata-rata per kapita meningkat.",
        audioToSpeak = "这几年大家的人均收入提高了。"
    ),
    Exercise(
        id = "u236_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "讨论 问题 时 要 尊重 别人的 立场",
        targetPinyin = "Tǎolùn wèntí shí yào zūnzhòng biérénde lìchǎng",
        targetTranslation = "Saat berdiskusi, kita harus menghormati sudut pandang orang lain.",
        sentenceWithBlank = "Arti dari 「人事」 adalah ________.",
        options = listOf("sumber daya manusia (HR)", "jumlah sesi", "suasana", "menikmati pemandangan"),
        correctAnswer = "sumber daya manusia (HR)",
        audioToSpeak = "讨论问题时要尊重别人的立场。"
    ),
    Exercise(
        id = "u236_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berdiskusi, kita harus menghormati sudut pandang orang lain.",
        targetHanzi = "讨论 问题 时 要 尊重 别人的 立场",
        targetPinyin = "Tǎolùn wèntí shí yào zūnzhòng biérénde lìchǎng",
        wordChips = listOf("尊重:zūnzhòng", "时:shí", "要:yào", "别人的:biérénde", "问题:wèntí", "立场:lìchǎng", "讨论:Tǎolùn"),
        correctAnswer = "讨论,问题,时,要,尊重,别人的,立场",
        illustrationRes = 0,
        audioToSpeak = "讨论问题时要尊重别人的立场。"
    ),
    Exercise(
        id = "u236_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Beberapa tahun ini pendapatan rata-rata per kapita meningkat.",
        targetHanzi = "这几年 大家 的 人均 收入 提高 了",
        targetPinyin = "Zhèjǐnián dàjiā de rénjūn shōurù tígāo le",
        wordChips = listOf("人均:rénjūn", "提高:tígāo", "了:le", "这几年:Zhèjǐnián", "收入:shōurù", "的:de", "大家:dàjiā"),
        correctAnswer = "这几年,大家,的,人均,收入,提高,了",
        audioToSpeak = "这几年大家的人均收入提高了。"
    )
)
