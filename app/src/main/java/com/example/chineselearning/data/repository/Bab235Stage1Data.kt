package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 235 - Stage 1: Langkah, Awal & Kemajuan
 * Kosakata: 步骤 (bùzhòu), 初步 (chūbù), 进度 (jìndù)
 */

val bab235Stage1Part1Exercises = listOf(
    Exercise(
        id = "u235_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "按照说明书的步骤安装很简单",
        targetPinyin = "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān",
        targetTranslation = "Memasang sesuai langkah di buku petunjuk sangat mudah.",
        dialogueSpeakerText = "我们已经制定了初步的旅行计划",
        dialogueSpeakerPinyin = "Wǒmen yǐjīng zhìdìng le chūbù de lǚxíng jìhuà",
        dialogueBlankIsFirst = true,
        wordChips = listOf("按照:Ànzhào", "简单:jiǎndān", "很:hěn", "的:de", "步骤:bùzhòu", "安装:ānzhuāng", "说明书:shuōmíngshū"),
        correctAnswer = "按照,说明书,的,步骤,安装,很,简单",
        audioToSpeak = "按照说明书的步骤安装很简单。"
    ),
    Exercise(
        id = "u235_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们已经制定了初步的旅行计划",
        targetPinyin = "Wǒmen yǐjīng zhìdìng le chūbù de lǚxíng jìhuà",
        targetTranslation = "Kami sudah menyusun rencana perjalanan awal.",
        dialogueSpeakerText = "按照说明书的步骤安装很简单",
        dialogueSpeakerPinyin = "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("计划:jìhuà", "旅行:lǚxíng", "制定:zhìdìng", "初步:chūbù", "了:le", "我们:Wǒmen", "的:de", "已经:yǐjīng"),
        correctAnswer = "我们,已经,制定,了,初步,的,旅行,计划",
        audioToSpeak = "我们已经制定了初步的旅行计划。"
    ),
    Exercise(
        id = "u235_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "按照说明书的步骤安装很简单",
        targetPinyin = "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān",
        targetTranslation = "Memasang sesuai langkah di buku petunjuk sangat mudah.",
        sentenceWithBlank = "____ 说明书 的 步骤 安装 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("按照:Ànzhào", "简单:jiǎndān", "很:hěn", "的:de"),
        correctAnswer = "按照,简单",
        audioToSpeak = "按照说明书的步骤安装很简单。"
    ),
    Exercise(
        id = "u235_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们已经制定了初步的旅行计划",
        targetPinyin = "Wǒmen yǐjīng zhìdìng le chūbù de lǚxíng jìhuà",
        targetTranslation = "Kami sudah menyusun rencana perjalanan awal.",
        sentenceWithBlank = "____ 已经 制定 了 初步 的 旅行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "计划:jìhuà", "旅行:lǚxíng", "制定:zhìdìng"),
        correctAnswer = "我们,计划",
        audioToSpeak = "我们已经制定了初步的旅行计划。"
    ),
    Exercise(
        id = "u235_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s1_p1_p1_1", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s1_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u235_s1_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u235_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u235_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s1_p1_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u235_s1_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u235_s1_p1_p2_1", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s1_p1_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u235_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进度",
        targetPinyin = "jìndù",
        targetTranslation = "progres / kemajuan",
        correctAnswer = "progres / kemajuan",
        audioToSpeak = "进度",
        pictureOptions = listOf(
            PictureOption("u235_s1_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u235_s1_p1_q3_pc1_opt3", "progres / kemajuan", "", R.drawable.art_gram_future, true),
            PictureOption("u235_s1_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u235_s1_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u235_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进展",
        targetPinyin = "jìnzhǎn",
        targetTranslation = "perkembangan",
        correctAnswer = "perkembangan",
        audioToSpeak = "进展",
        pictureOptions = listOf(
            PictureOption("u235_s1_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u235_s1_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u235_s1_p1_q3_pc2_opt4", "perkembangan", "", R.drawable.art_gram_future, true),
            PictureOption("u235_s1_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u235_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s1_p1_q3_1", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s1_p1_q3_2", "初步", "chūbù", "awal / pendahuluan"),
            MatchPairItem("u235_s1_p1_q3_3", "进度", "jìndù", "progres / kemajuan"),
            MatchPairItem("u235_s1_p1_q3_4", "进展", "jìnzhǎn", "perkembangan")
        )
    ),
    Exercise(
        id = "u235_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langkah / tahapan",
        sentenceWithBlank = "步骤 (________)",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        correctAnswer = "buzhou",
        keyboardKeys = listOf("b", "u", "z", "h", "o", "a", "e", "i", "d", "g", "j", "l"),
        audioToSpeak = "步骤"
    ),
    Exercise(
        id = "u235_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "awal / pendahuluan",
        sentenceWithBlank = "初步 (________)",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        correctAnswer = "chubu",
        keyboardKeys = listOf("c", "h", "u", "b", "a", "e", "i", "o", "d", "g", "j", "l"),
        audioToSpeak = "初步"
    ),
    Exercise(
        id = "u235_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "按照 说明书 的 步骤 安装 很 简单",
        targetPinyin = "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān",
        targetTranslation = "Memasang sesuai langkah di buku petunjuk sangat mudah.",
        options = listOf(
            "Memasang sesuai langkah di buku petunjuk sangat mudah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Memasang sesuai langkah di buku petunjuk sangat mudah.",
        audioToSpeak = "按照说明书的步骤安装很简单。"
    ),
    Exercise(
        id = "u235_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 已经 制定 了 初步 的 旅行 计划",
        targetPinyin = "Wǒmen yǐjīng zhìdìng le chūbù de lǚxíng jìhuà",
        targetTranslation = "Kami sudah menyusun rencana perjalanan awal.",
        options = listOf(
            "Kami sudah menyusun rencana perjalanan awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami sudah menyusun rencana perjalanan awal.",
        audioToSpeak = "我们已经制定了初步的旅行计划。"
    ),
    Exercise(
        id = "u235_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "按照 说明书 的 步骤 安装 很 简单",
        targetPinyin = "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān",
        targetTranslation = "Memasang sesuai langkah di buku petunjuk sangat mudah.",
        sentenceWithBlank = "Memasang sesuai ________ di buku petunjuk sangat mudah.",
        options = listOf("langkah", "perkembangan", "awal", "progres"),
        correctAnswer = "langkah",
        audioToSpeak = "按照说明书的步骤安装很简单。"
    ),
    Exercise(
        id = "u235_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memasang sesuai langkah di buku petunjuk sangat mudah.",
        targetHanzi = "按照 说明书 的 步骤 安装 很 简单",
        targetPinyin = "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān",
        wordChips = listOf("按照:Ànzhào", "简单:jiǎndān", "很:hěn", "的:de", "步骤:bùzhòu", "安装:ānzhuāng", "说明书:shuōmíngshū"),
        correctAnswer = "按照,说明书,的,步骤,安装,很,简单",
        illustrationRes = 0,
        audioToSpeak = "按照说明书的步骤安装很简单。"
    ),
    Exercise(
        id = "u235_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami sudah menyusun rencana perjalanan awal.",
        targetHanzi = "我们 已经 制定 了 初步 的 旅行 计划",
        targetPinyin = "Wǒmen yǐjīng zhìdìng le chūbù de lǚxíng jìhuà",
        wordChips = listOf("计划:jìhuà", "旅行:lǚxíng", "制定:zhìdìng", "初步:chūbù", "了:le", "我们:Wǒmen", "的:de", "已经:yǐjīng"),
        correctAnswer = "我们,已经,制定,了,初步,的,旅行,计划",
        audioToSpeak = "我们已经制定了初步的旅行计划。"
    )
)

val bab235Stage1Part2Exercises = listOf(
    Exercise(
        id = "u235_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s1_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u235_s1_p2_p1_1", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s1_p2_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u235_s1_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u235_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进度",
        targetPinyin = "jìndù",
        targetTranslation = "progres / kemajuan",
        correctAnswer = "progres / kemajuan",
        audioToSpeak = "进度",
        pictureOptions = listOf(
            PictureOption("u235_s1_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u235_s1_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u235_s1_p2_p2_1", "progres / kemajuan", "", R.drawable.art_gram_future, true),
            PictureOption("u235_s1_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u235_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s1_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u235_s1_p2_q3_pc1_opt2", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s1_p2_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u235_s1_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u235_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进展",
        targetPinyin = "jìnzhǎn",
        targetTranslation = "perkembangan",
        correctAnswer = "perkembangan",
        audioToSpeak = "进展",
        pictureOptions = listOf(
            PictureOption("u235_s1_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u235_s1_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u235_s1_p2_q3_pc2_opt1", "perkembangan", "", R.drawable.art_gram_future, true),
            PictureOption("u235_s1_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u235_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s1_p2_q3_1", "初步", "chūbù", "awal / pendahuluan"),
            MatchPairItem("u235_s1_p2_q3_2", "进度", "jìndù", "progres / kemajuan"),
            MatchPairItem("u235_s1_p2_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s1_p2_q3_4", "进展", "jìnzhǎn", "perkembangan")
        )
    ),
    Exercise(
        id = "u235_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "awal / pendahuluan",
        sentenceWithBlank = "初步 (________)",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        correctAnswer = "chubu",
        keyboardKeys = listOf("c", "h", "u", "b", "a", "e", "i", "o", "d", "g", "j", "l"),
        audioToSpeak = "初步"
    ),
    Exercise(
        id = "u235_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "progres / kemajuan",
        sentenceWithBlank = "进度 (________)",
        targetHanzi = "进度",
        targetPinyin = "jìndù",
        correctAnswer = "jindu",
        keyboardKeys = listOf("j", "i", "n", "d", "u", "a", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "进度"
    ),
    Exercise(
        id = "u235_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 项目 的 进度 比 预计 的 快",
        targetPinyin = "Zhège xiàngmù de jìndù bǐ yùjì de kuài",
        targetTranslation = "Progres proyek ini lebih cepat dari yang diperkirakan.",
        options = listOf(
            "Progres proyek ini lebih cepat dari yang diperkirakan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Progres proyek ini lebih cepat dari yang diperkirakan.",
        audioToSpeak = "这个项目的进度比预计的快。"
    ),
    Exercise(
        id = "u235_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 蛋糕 最 重要 的 步骤 是 烤制",
        targetPinyin = "Zuò dàngāo zuì zhòngyào de bùzhòu shì kǎozhì",
        targetTranslation = "Langkah paling penting dalam membuat kue adalah memanggangnya.",
        options = listOf(
            "Langkah paling penting dalam membuat kue adalah memanggangnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Langkah paling penting dalam membuat kue adalah memanggangnya.",
        audioToSpeak = "做蛋糕最重要的步骤是烤制。"
    ),
    Exercise(
        id = "u235_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 项目 的 进度 比 预计 的 快",
        targetPinyin = "Zhège xiàngmù de jìndù bǐ yùjì de kuài",
        targetTranslation = "Progres proyek ini lebih cepat dari yang diperkirakan.",
        sentenceWithBlank = "Arti dari 「初步」 adalah ________.",
        options = listOf("perkembangan", "awal", "progres", "langkah"),
        correctAnswer = "awal",
        audioToSpeak = "这个项目的进度比预计的快。"
    ),
    Exercise(
        id = "u235_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Progres proyek ini lebih cepat dari yang diperkirakan.",
        targetHanzi = "这个 项目 的 进度 比 预计 的 快",
        targetPinyin = "Zhège xiàngmù de jìndù bǐ yùjì de kuài",
        wordChips = listOf("这个:Zhège", "预计:yùjì", "的:de", "的:de", "项目:xiàngmù", "快:kuài", "进度:jìndù", "比:bǐ"),
        correctAnswer = "这个,项目,的,进度,比,预计,的,快",
        illustrationRes = 0,
        audioToSpeak = "这个项目的进度比预计的快。"
    ),
    Exercise(
        id = "u235_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Langkah paling penting dalam membuat kue adalah memanggangnya.",
        targetHanzi = "做 蛋糕 最 重要 的 步骤 是 烤制",
        targetPinyin = "Zuò dàngāo zuì zhòngyào de bùzhòu shì kǎozhì",
        wordChips = listOf("蛋糕:dàngāo", "的:de", "重要:zhòngyào", "步骤:bùzhòu", "最:zuì", "烤制:kǎozhì", "做:Zuò", "是:shì"),
        correctAnswer = "做,蛋糕,最,重要,的,步骤,是,烤制",
        audioToSpeak = "做蛋糕最重要的步骤是烤制。"
    )
)
