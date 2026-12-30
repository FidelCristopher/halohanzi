package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 270 - Stage 2: Hambatan, Masa Lalu & Sebagian Besar
 * Kosakata: 挫折 (cuòzhé), 以往 (yǐwǎng), 大都 (dàdū)
 */

val bab270Stage2Part1Exercises = listOf(
    Exercise(
        id = "u270_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经历过挫折后他变得更加成熟坚强",
        targetPinyin = "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng",
        targetTranslation = "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.",
        dialogueSpeakerText = "今年夏天的气温比以往稍微凉爽一点",
        dialogueSpeakerPinyin = "Jīnnián xiàtiānde qìwēn bǐ yǐwǎng shāowēi liángshuǎng yìdiǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("挫折:cuòzhé", "后他:hòutā", "更加:gèngjiā", "过:guò", "变得:biànde", "坚强:jiānqiáng", "经历:Jīnglì", "成熟:chéngshú"),
        correctAnswer = "经历,过,挫折,后他,变得,更加,成熟,坚强",
        audioToSpeak = "经历过挫折后他变得更加成熟坚强。"
    ),
    Exercise(
        id = "u270_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年夏天的气温比以往稍微凉爽一点",
        targetPinyin = "Jīnnián xiàtiānde qìwēn bǐ yǐwǎng shāowēi liángshuǎng yìdiǎn",
        targetTranslation = "Suhu musim panas tahun ini sedikit lebih sejuk dibanding sebelumnya.",
        dialogueSpeakerText = "经历过挫折后他变得更加成熟坚强",
        dialogueSpeakerPinyin = "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("夏天的:xiàtiānde", "稍微:shāowēi", "凉爽:liángshuǎng", "比:bǐ", "以往:yǐwǎng", "气温:qìwēn", "一点:yìdiǎn", "今年:Jīnnián"),
        correctAnswer = "今年,夏天的,气温,比,以往,稍微,凉爽,一点",
        audioToSpeak = "今年夏天的气温比以往稍微凉爽一点。"
    ),
    Exercise(
        id = "u270_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经历过挫折后他变得更加成熟坚强",
        targetPinyin = "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng",
        targetTranslation = "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.",
        sentenceWithBlank = "____ 过 挫折 后他 变得 更加 成熟 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经历:Jīnglì", "坚强:jiānqiáng", "挫折:cuòzhé", "后他:hòutā"),
        correctAnswer = "经历,坚强",
        audioToSpeak = "经历过挫折后他变得更加成熟坚强。"
    ),
    Exercise(
        id = "u270_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年夏天的气温比以往稍微凉爽一点",
        targetPinyin = "Jīnnián xiàtiānde qìwēn bǐ yǐwǎng shāowēi liángshuǎng yìdiǎn",
        targetTranslation = "Suhu musim panas tahun ini sedikit lebih sejuk dibanding sebelumnya.",
        sentenceWithBlank = "____ 夏天的 气温 比 以往 稍微 凉爽 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "一点:yìdiǎn", "夏天的:xiàtiānde", "稍微:shāowēi"),
        correctAnswer = "今年,一点",
        audioToSpeak = "今年夏天的气温比以往稍微凉爽一点。"
    ),
    Exercise(
        id = "u270_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挫折",
        targetPinyin = "cuòzhé",
        targetTranslation = "kegagalan / rintangan",
        correctAnswer = "kegagalan / rintangan",
        audioToSpeak = "挫折",
        pictureOptions = listOf(
            PictureOption("u270_s2_p1_p1_1", "kegagalan / rintangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u270_s2_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u270_s2_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u270_s2_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u270_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以往",
        targetPinyin = "yǐwǎng",
        targetTranslation = "masa lalu / sebelumnya",
        correctAnswer = "masa lalu / sebelumnya",
        audioToSpeak = "以往",
        pictureOptions = listOf(
            PictureOption("u270_s2_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u270_s2_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u270_s2_p1_p2_1", "masa lalu / sebelumnya", "", R.drawable.art_time_clock, true),
            PictureOption("u270_s2_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u270_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s2_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u270_s2_p1_q3_pc1_opt4", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s2_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u270_s2_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u270_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s2_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u270_s2_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u270_s2_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u270_s2_p1_q3_pc2_opt2", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u270_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s2_p1_q3_1", "挫折", "cuòzhé", "kegagalan / rintangan"),
            MatchPairItem("u270_s2_p1_q3_2", "以往", "yǐwǎng", "masa lalu / sebelumnya"),
            MatchPairItem("u270_s2_p1_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s2_p1_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kegagalan / rintangan",
        sentenceWithBlank = "挫折 (________)",
        targetHanzi = "挫折",
        targetPinyin = "cuòzhé",
        correctAnswer = "cuozhe",
        keyboardKeys = listOf("c", "u", "o", "z", "h", "e", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "挫折"
    ),
    Exercise(
        id = "u270_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa lalu / sebelumnya",
        sentenceWithBlank = "以往 (________)",
        targetHanzi = "以往",
        targetPinyin = "yǐwǎng",
        correctAnswer = "yiwang",
        keyboardKeys = listOf("y", "i", "w", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "以往"
    ),
    Exercise(
        id = "u270_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经历 过 挫折 后他 变得 更加 成熟 坚强",
        targetPinyin = "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng",
        targetTranslation = "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.",
        options = listOf(
            "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.",
        audioToSpeak = "经历过挫折后他变得更加成熟坚强。"
    ),
    Exercise(
        id = "u270_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 夏天的 气温 比 以往 稍微 凉爽 一点",
        targetPinyin = "Jīnnián xiàtiānde qìwēn bǐ yǐwǎng shāowēi liángshuǎng yìdiǎn",
        targetTranslation = "Suhu musim panas tahun ini sedikit lebih sejuk dibanding sebelumnya.",
        options = listOf(
            "Suhu musim panas tahun ini sedikit lebih sejuk dibanding sebelumnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suhu musim panas tahun ini sedikit lebih sejuk dibanding sebelumnya.",
        audioToSpeak = "今年夏天的气温比以往稍微凉爽一点。"
    ),
    Exercise(
        id = "u270_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经历 过 挫折 后他 变得 更加 成熟 坚强",
        targetPinyin = "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng",
        targetTranslation = "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.",
        sentenceWithBlank = "Arti dari 「挫折」 adalah ________.",
        options = listOf("mengoptimalkan", "sangat besar", "kegagalan", "evolusi"),
        correctAnswer = "kegagalan",
        audioToSpeak = "经历过挫折后他变得更加成熟坚强。"
    ),
    Exercise(
        id = "u270_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.",
        targetHanzi = "经历 过 挫折 后他 变得 更加 成熟 坚强",
        targetPinyin = "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng",
        wordChips = listOf("挫折:cuòzhé", "后他:hòutā", "更加:gèngjiā", "过:guò", "变得:biànde", "坚强:jiānqiáng", "经历:Jīnglì", "成熟:chéngshú"),
        correctAnswer = "经历,过,挫折,后他,变得,更加,成熟,坚强",
        illustrationRes = 0,
        audioToSpeak = "经历过挫折后他变得更加成熟坚强。"
    ),
    Exercise(
        id = "u270_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Suhu musim panas tahun ini sedikit lebih sejuk dibanding sebelumnya.",
        targetHanzi = "今年 夏天的 气温 比 以往 稍微 凉爽 一点",
        targetPinyin = "Jīnnián xiàtiānde qìwēn bǐ yǐwǎng shāowēi liángshuǎng yìdiǎn",
        wordChips = listOf("夏天的:xiàtiānde", "稍微:shāowēi", "凉爽:liángshuǎng", "比:bǐ", "以往:yǐwǎng", "气温:qìwēn", "一点:yìdiǎn", "今年:Jīnnián"),
        correctAnswer = "今年,夏天的,气温,比,以往,稍微,凉爽,一点",
        audioToSpeak = "今年夏天的气温比以往稍微凉爽一点。"
    )
)

val bab270Stage2Part2Exercises = listOf(
    Exercise(
        id = "u270_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以往",
        targetPinyin = "yǐwǎng",
        targetTranslation = "masa lalu / sebelumnya",
        correctAnswer = "masa lalu / sebelumnya",
        audioToSpeak = "以往",
        pictureOptions = listOf(
            PictureOption("u270_s2_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u270_s2_p2_p1_1", "masa lalu / sebelumnya", "", R.drawable.art_time_clock, true),
            PictureOption("u270_s2_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u270_s2_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u270_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大都",
        targetPinyin = "dàdū",
        targetTranslation = "sebagian besar",
        correctAnswer = "sebagian besar",
        audioToSpeak = "大都",
        pictureOptions = listOf(
            PictureOption("u270_s2_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u270_s2_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u270_s2_p2_p2_1", "sebagian besar", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s2_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u270_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s2_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u270_s2_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u270_s2_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u270_s2_p2_q3_pc1_opt1", "mengoptimalkan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u270_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s2_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u270_s2_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u270_s2_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u270_s2_p2_q3_pc2_opt2", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u270_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s2_p2_q3_1", "以往", "yǐwǎng", "masa lalu / sebelumnya"),
            MatchPairItem("u270_s2_p2_q3_2", "大都", "dàdū", "sebagian besar"),
            MatchPairItem("u270_s2_p2_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s2_p2_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa lalu / sebelumnya",
        sentenceWithBlank = "以往 (________)",
        targetHanzi = "以往",
        targetPinyin = "yǐwǎng",
        correctAnswer = "yiwang",
        keyboardKeys = listOf("y", "i", "w", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "以往"
    ),
    Exercise(
        id = "u270_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagian besar",
        sentenceWithBlank = "大都 (________)",
        targetHanzi = "大都",
        targetPinyin = "dàdū",
        correctAnswer = "dadu",
        keyboardKeys = listOf("d", "a", "u", "e", "i", "o", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "大都"
    ),
    Exercise(
        id = "u270_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末来 公园 锻炼 的 大都 是 附近 居民",
        targetPinyin = "Zhōumòlái gōngyuán duànliàn de dàdū shì fùjìn jūmín",
        targetTranslation = "Yang berolahraga di taman akhir pekan sebagian besar warga sekitar.",
        options = listOf(
            "Yang berolahraga di taman akhir pekan sebagian besar warga sekitar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Yang berolahraga di taman akhir pekan sebagian besar warga sekitar.",
        audioToSpeak = "周末来公园锻炼的大都是附近居民。"
    ),
    Exercise(
        id = "u270_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 害怕 挫折 每一次 跌倒 都是 成长 机会",
        targetPinyin = "Bié hàipà cuòzhé měiyícì diēdǎo dōushì chéngzhǎng jīhuì",
        targetTranslation = "Jangan takut kegagalan, setiap jatuh adalah kesempatan bertumbuh.",
        options = listOf(
            "Jangan takut kegagalan, setiap jatuh adalah kesempatan bertumbuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan takut kegagalan, setiap jatuh adalah kesempatan bertumbuh.",
        audioToSpeak = "别害怕挫折每一次跌倒都是成长机会。"
    ),
    Exercise(
        id = "u270_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末来 公园 锻炼 的 大都 是 附近 居民",
        targetPinyin = "Zhōumòlái gōngyuán duànliàn de dàdū shì fùjìn jūmín",
        targetTranslation = "Yang berolahraga di taman akhir pekan sebagian besar warga sekitar.",
        sentenceWithBlank = "Arti dari 「以往」 adalah ________.",
        options = listOf("masa lalu", "evolusi", "sangat besar", "mengoptimalkan"),
        correctAnswer = "masa lalu",
        audioToSpeak = "周末来公园锻炼的大都是附近居民。"
    ),
    Exercise(
        id = "u270_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Yang berolahraga di taman akhir pekan sebagian besar warga sekitar.",
        targetHanzi = "周末来 公园 锻炼 的 大都 是 附近 居民",
        targetPinyin = "Zhōumòlái gōngyuán duànliàn de dàdū shì fùjìn jūmín",
        wordChips = listOf("是:shì", "锻炼:duànliàn", "的:de", "居民:jūmín", "公园:gōngyuán", "大都:dàdū", "附近:fùjìn", "周末来:Zhōumòlái"),
        correctAnswer = "周末来,公园,锻炼,的,大都,是,附近,居民",
        illustrationRes = 0,
        audioToSpeak = "周末来公园锻炼的大都是附近居民。"
    ),
    Exercise(
        id = "u270_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan takut kegagalan, setiap jatuh adalah kesempatan bertumbuh.",
        targetHanzi = "别 害怕 挫折 每一次 跌倒 都是 成长 机会",
        targetPinyin = "Bié hàipà cuòzhé měiyícì diēdǎo dōushì chéngzhǎng jīhuì",
        wordChips = listOf("害怕:hàipà", "成长:chéngzhǎng", "挫折:cuòzhé", "跌倒:diēdǎo", "机会:jīhuì", "别:Bié", "都是:dōushì", "每一次:měiyícì"),
        correctAnswer = "别,害怕,挫折,每一次,跌倒,都是,成长,机会",
        audioToSpeak = "别害怕挫折每一次跌倒都是成长机会。"
    )
)
