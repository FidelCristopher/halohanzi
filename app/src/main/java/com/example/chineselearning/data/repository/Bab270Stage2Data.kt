package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 270 - Stage 2: Hambatan, Masa Lalu & Sebagian Besar
 * Kosakata: 挫折 (cuòzhé), 以往 (yǐwǎng), 大都 (dàdū)
 */

val bab270Stage2Part1Exercises = listOf(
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
            PictureOption("u270_s2_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u270_s2_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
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
            PictureOption("u270_s2_p1_p2_1", "masa lalu / sebelumnya", "", R.drawable.art_time_clock, true),
            PictureOption("u270_s2_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u270_s2_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u270_s2_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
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
        sentenceWithBlank = "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh. (arti 挫折 = ________)",
        options = listOf("kegagalan", "mengoptimalkan", "evolusi", "sangat besar"),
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
        wordChips = listOf("经历:Jīnglì", "过:guò", "挫折:cuòzhé", "后他:hòutā", "变得:biànde", "更加:gèngjiā", "成熟:chéngshú", "坚强:jiānqiáng"),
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
        wordChips = listOf("今年:Jīnnián", "夏天的:xiàtiānde", "气温:qìwēn", "比:bǐ", "以往:yǐwǎng", "稍微:shāowēi", "凉爽:liángshuǎng", "一点:yìdiǎn"),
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
            PictureOption("u270_s2_p2_p1_1", "masa lalu / sebelumnya", "", R.drawable.art_time_clock, true),
            PictureOption("u270_s2_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u270_s2_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u270_s2_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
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
            PictureOption("u270_s2_p2_p2_1", "sebagian besar", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s2_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u270_s2_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u270_s2_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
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
        sentenceWithBlank = "Yang berolahraga di taman akhir pekan sebagian besar warga sekitar. (arti 以往 = ________)",
        options = listOf("masa lalu", "mengoptimalkan", "evolusi", "sangat besar"),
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
        wordChips = listOf("周末来:Zhōumòlái", "公园:gōngyuán", "锻炼:duànliàn", "的:de", "大都:dàdū", "是:shì", "附近:fùjìn", "居民:jūmín"),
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
        wordChips = listOf("别:Bié", "害怕:hàipà", "挫折:cuòzhé", "每一次:měiyícì", "跌倒:diēdǎo", "都是:dōushì", "成长:chéngzhǎng", "机会:jīhuì"),
        correctAnswer = "别,害怕,挫折,每一次,跌倒,都是,成长,机会",
        audioToSpeak = "别害怕挫折每一次跌倒都是成长机会。"
    )
)
