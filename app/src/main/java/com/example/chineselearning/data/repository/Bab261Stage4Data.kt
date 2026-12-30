package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 261 - Stage 4: Perhimpunan, Peserta & Kegunaan
 * Kosakata: 学会 (xuéhuì), 学员 (xuéyuán), 用处 (yòngchù)
 */

val bab261Stage4Part1Exercises = listOf(
    Exercise(
        id = "u261_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "培训班的学员们都在认真练习口语",
        targetPinyin = "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ",
        targetTranslation = "Para peserta kursus semuanya serius berlatih berbicara.",
        dialogueSpeakerText = "这本实用工具书对我的工作很有用处",
        dialogueSpeakerPinyin = "Zhèběn shíyòng gōngjùshū duìwǒ de gōngzuò hěnyǒu yòngchù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("培训班:Péixùnbān", "都:dōu", "的:de", "口语:kǒuyǔ", "学员们:xuéyuánmen", "练习:liànxí", "在:zài", "认真:rènzhēn"),
        correctAnswer = "培训班,的,学员们,都,在,认真,练习,口语",
        audioToSpeak = "培训班的学员们都在认真练习口语。"
    ),
    Exercise(
        id = "u261_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本实用工具书对我的工作很有用处",
        targetPinyin = "Zhèběn shíyòng gōngjùshū duìwǒ de gōngzuò hěnyǒu yòngchù",
        targetTranslation = "Buku panduan praktis ini sangat berguna bagi pekerjaan saya.",
        dialogueSpeakerText = "培训班的学员们都在认真练习口语",
        dialogueSpeakerPinyin = "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("实用:shíyòng", "对我:duìwǒ", "工具书:gōngjùshū", "这本:Zhèběn", "用处:yòngchù", "工作:gōngzuò", "的:de", "很有:hěnyǒu"),
        correctAnswer = "这本,实用,工具书,对我,的,工作,很有,用处",
        audioToSpeak = "这本实用工具书对我的工作很有用处。"
    ),
    Exercise(
        id = "u261_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "培训班的学员们都在认真练习口语",
        targetPinyin = "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ",
        targetTranslation = "Para peserta kursus semuanya serius berlatih berbicara.",
        sentenceWithBlank = "____ 的 学员们 都 在 认真 练习 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("培训班:Péixùnbān", "口语:kǒuyǔ", "都:dōu", "的:de"),
        correctAnswer = "培训班,口语",
        audioToSpeak = "培训班的学员们都在认真练习口语。"
    ),
    Exercise(
        id = "u261_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本实用工具书对我的工作很有用处",
        targetPinyin = "Zhèběn shíyòng gōngjùshū duìwǒ de gōngzuò hěnyǒu yòngchù",
        targetTranslation = "Buku panduan praktis ini sangat berguna bagi pekerjaan saya.",
        sentenceWithBlank = "____ 实用 工具书 对我 的 工作 很有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "用处:yòngchù", "实用:shíyòng", "对我:duìwǒ"),
        correctAnswer = "这本,用处",
        audioToSpeak = "这本实用工具书对我的工作很有用处。"
    ),
    Exercise(
        id = "u261_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学会",
        targetPinyin = "xuéhuì",
        targetTranslation = "himpunan ilmiah / menguasai",
        correctAnswer = "himpunan ilmiah / menguasai",
        audioToSpeak = "学会",
        pictureOptions = listOf(
            PictureOption("u261_s4_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u261_s4_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u261_s4_p1_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u261_s4_p1_p1_1", "himpunan ilmiah / menguasai", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u261_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学员",
        targetPinyin = "xuéyuán",
        targetTranslation = "peserta pelatihan",
        correctAnswer = "peserta pelatihan",
        audioToSpeak = "学员",
        pictureOptions = listOf(
            PictureOption("u261_s4_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u261_s4_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u261_s4_p1_p2_1", "peserta pelatihan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u261_s4_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u261_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s4_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u261_s4_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u261_s4_p1_q3_pc1_opt1", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s4_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u261_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s4_p1_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u261_s4_p1_q3_pc2_opt3", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s4_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u261_s4_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u261_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s4_p1_q3_1", "学会", "xuéhuì", "himpunan ilmiah / menguasai"),
            MatchPairItem("u261_s4_p1_q3_2", "学员", "xuéyuán", "peserta pelatihan"),
            MatchPairItem("u261_s4_p1_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s4_p1_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "himpunan ilmiah / menguasai",
        sentenceWithBlank = "学会 (________)",
        targetHanzi = "学会",
        targetPinyin = "xuéhuì",
        correctAnswer = "xuehui",
        keyboardKeys = listOf("x", "u", "e", "h", "i", "a", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "学会"
    ),
    Exercise(
        id = "u261_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peserta pelatihan",
        sentenceWithBlank = "学员 (________)",
        targetHanzi = "学员",
        targetPinyin = "xuéyuán",
        correctAnswer = "xueyuan",
        keyboardKeys = listOf("x", "u", "e", "y", "a", "n", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "学员"
    ),
    Exercise(
        id = "u261_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "培训班 的 学员们 都 在 认真 练习 口语",
        targetPinyin = "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ",
        targetTranslation = "Para peserta kursus semuanya serius berlatih berbicara.",
        options = listOf(
            "Para peserta kursus semuanya serius berlatih berbicara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Para peserta kursus semuanya serius berlatih berbicara.",
        audioToSpeak = "培训班的学员们都在认真练习口语。"
    ),
    Exercise(
        id = "u261_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 实用 工具书 对我 的 工作 很有 用处",
        targetPinyin = "Zhèběn shíyòng gōngjùshū duìwǒ de gōngzuò hěnyǒu yòngchù",
        targetTranslation = "Buku panduan praktis ini sangat berguna bagi pekerjaan saya.",
        options = listOf(
            "Buku panduan praktis ini sangat berguna bagi pekerjaan saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku panduan praktis ini sangat berguna bagi pekerjaan saya.",
        audioToSpeak = "这本实用工具书对我的工作很有用处。"
    ),
    Exercise(
        id = "u261_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "培训班 的 学员们 都 在 认真 练习 口语",
        targetPinyin = "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ",
        targetTranslation = "Para peserta kursus semuanya serius berlatih berbicara.",
        sentenceWithBlank = "Arti dari 「学会」 adalah ________.",
        options = listOf("himpunan ilmiah", "konsep", "membayangkan", "alur pemikiran"),
        correctAnswer = "himpunan ilmiah",
        audioToSpeak = "培训班的学员们都在认真练习口语。"
    ),
    Exercise(
        id = "u261_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para peserta kursus semuanya serius berlatih berbicara.",
        targetHanzi = "培训班 的 学员们 都 在 认真 练习 口语",
        targetPinyin = "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ",
        wordChips = listOf("培训班:Péixùnbān", "都:dōu", "的:de", "口语:kǒuyǔ", "学员们:xuéyuánmen", "练习:liànxí", "在:zài", "认真:rènzhēn"),
        correctAnswer = "培训班,的,学员们,都,在,认真,练习,口语",
        illustrationRes = 0,
        audioToSpeak = "培训班的学员们都在认真练习口语。"
    ),
    Exercise(
        id = "u261_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buku panduan praktis ini sangat berguna bagi pekerjaan saya.",
        targetHanzi = "这本 实用 工具书 对我 的 工作 很有 用处",
        targetPinyin = "Zhèběn shíyòng gōngjùshū duìwǒ de gōngzuò hěnyǒu yòngchù",
        wordChips = listOf("实用:shíyòng", "对我:duìwǒ", "工具书:gōngjùshū", "这本:Zhèběn", "用处:yòngchù", "工作:gōngzuò", "的:de", "很有:hěnyǒu"),
        correctAnswer = "这本,实用,工具书,对我,的,工作,很有,用处",
        audioToSpeak = "这本实用工具书对我的工作很有用处。"
    )
)

val bab261Stage4Part2Exercises = listOf(
    Exercise(
        id = "u261_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学员",
        targetPinyin = "xuéyuán",
        targetTranslation = "peserta pelatihan",
        correctAnswer = "peserta pelatihan",
        audioToSpeak = "学员",
        pictureOptions = listOf(
            PictureOption("u261_s4_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u261_s4_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u261_s4_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u261_s4_p2_p1_1", "peserta pelatihan", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u261_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用处",
        targetPinyin = "yòngchù",
        targetTranslation = "kegunaan / manfaat",
        correctAnswer = "kegunaan / manfaat",
        audioToSpeak = "用处",
        pictureOptions = listOf(
            PictureOption("u261_s4_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u261_s4_p2_p2_1", "kegunaan / manfaat", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s4_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u261_s4_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u261_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s4_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u261_s4_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u261_s4_p2_q3_pc1_opt1", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s4_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u261_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s4_p2_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u261_s4_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u261_s4_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u261_s4_p2_q3_pc2_opt1", "alur pemikiran", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u261_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s4_p2_q3_1", "学员", "xuéyuán", "peserta pelatihan"),
            MatchPairItem("u261_s4_p2_q3_2", "用处", "yòngchù", "kegunaan / manfaat"),
            MatchPairItem("u261_s4_p2_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s4_p2_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peserta pelatihan",
        sentenceWithBlank = "学员 (________)",
        targetHanzi = "学员",
        targetPinyin = "xuéyuán",
        correctAnswer = "xueyuan",
        keyboardKeys = listOf("x", "u", "e", "y", "a", "n", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "学员"
    ),
    Exercise(
        id = "u261_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kegunaan / manfaat",
        sentenceWithBlank = "用处 (________)",
        targetHanzi = "用处",
        targetPinyin = "yòngchù",
        correctAnswer = "yongchu",
        keyboardKeys = listOf("y", "o", "n", "g", "c", "h", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "用处"
    ),
    Exercise(
        id = "u261_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 受邀 加入了 全国 计算机 学会",
        targetPinyin = "Tā shòuyāo jiārùle quánguó jìsuànjī xuéhuì",
        targetTranslation = "Dia diundang bergabung ke himpunan ilmu komputer nasional.",
        options = listOf(
            "Dia diundang bergabung ke himpunan ilmu komputer nasional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia diundang bergabung ke himpunan ilmu komputer nasional.",
        audioToSpeak = "他受邀加入了全国计算机学会。"
    ),
    Exercise(
        id = "u261_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多学 一门 外语 在 职场 上 用处 很大",
        targetPinyin = "Duōxué yìmén wàiyǔ zài zhíchǎng shàng yòngchù hěndà",
        targetTranslation = "Menguasai satu bahasa asing lagi sangat berguna di dunia kerja.",
        options = listOf(
            "Menguasai satu bahasa asing lagi sangat berguna di dunia kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menguasai satu bahasa asing lagi sangat berguna di dunia kerja.",
        audioToSpeak = "多学一门外语在职场上用处很大。"
    ),
    Exercise(
        id = "u261_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 受邀 加入了 全国 计算机 学会",
        targetPinyin = "Tā shòuyāo jiārùle quánguó jìsuànjī xuéhuì",
        targetTranslation = "Dia diundang bergabung ke himpunan ilmu komputer nasional.",
        sentenceWithBlank = "Arti dari 「学员」 adalah ________.",
        options = listOf("konsep", "peserta pelatihan", "membayangkan", "alur pemikiran"),
        correctAnswer = "peserta pelatihan",
        audioToSpeak = "他受邀加入了全国计算机学会。"
    ),
    Exercise(
        id = "u261_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia diundang bergabung ke himpunan ilmu komputer nasional.",
        targetHanzi = "他 受邀 加入了 全国 计算机 学会",
        targetPinyin = "Tā shòuyāo jiārùle quánguó jìsuànjī xuéhuì",
        wordChips = listOf("加入了:jiārùle", "全国:quánguó", "学会:xuéhuì", "他:Tā", "计算机:jìsuànjī", "受邀:shòuyāo"),
        correctAnswer = "他,受邀,加入了,全国,计算机,学会",
        illustrationRes = 0,
        audioToSpeak = "他受邀加入了全国计算机学会。"
    ),
    Exercise(
        id = "u261_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menguasai satu bahasa asing lagi sangat berguna di dunia kerja.",
        targetHanzi = "多学 一门 外语 在 职场 上 用处 很大",
        targetPinyin = "Duōxué yìmén wàiyǔ zài zhíchǎng shàng yòngchù hěndà",
        wordChips = listOf("职场:zhíchǎng", "上:shàng", "很大:hěndà", "在:zài", "外语:wàiyǔ", "一门:yìmén", "用处:yòngchù", "多学:Duōxué"),
        correctAnswer = "多学,一门,外语,在,职场,上,用处,很大",
        audioToSpeak = "多学一门外语在职场上用处很大。"
    )
)
