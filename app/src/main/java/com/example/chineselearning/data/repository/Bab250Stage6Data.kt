package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 250 - Stage 6: Berdebat, Kontroversi & Mengabaikan
 * Kosakata: 争论 (zhēnglùn), 争议 (zhēngyì), 忽略 (hūlüè)
 */

val bab250Stage6Part1Exercises = listOf(
    Exercise(
        id = "u250_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家就这个方案展开了激烈的争论",
        targetPinyin = "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn",
        targetTranslation = "Semua orang berdebat hangat mengenai rencana ini.",
        dialogueSpeakerText = "这部新电影上映后引起了不少争议",
        dialogueSpeakerPinyin = "Zhèbùxīn diànyǐng shàngyìng hòu yǐnqǐ le bùshǎo zhēngyì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:zhège", "方案:fāng'àn", "就:jiù", "展开:zhǎnkāi", "激烈的:jīliède", "了:le", "争论:zhēnglùn", "大家:Dàjiā"),
        correctAnswer = "大家,就,这个,方案,展开,了,激烈的,争论",
        audioToSpeak = "大家就这个方案展开了激烈的争论。"
    ),
    Exercise(
        id = "u250_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部新电影上映后引起了不少争议",
        targetPinyin = "Zhèbùxīn diànyǐng shàngyìng hòu yǐnqǐ le bùshǎo zhēngyì",
        targetTranslation = "Film baru ini menimbulkan cukup banyak kontroversi setelah tayang.",
        dialogueSpeakerText = "大家就这个方案展开了激烈的争论",
        dialogueSpeakerPinyin = "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("争议:zhēngyì", "电影:diànyǐng", "后:hòu", "引起:yǐnqǐ", "上映:shàngyìng", "这部新:Zhèbùxīn", "不少:bùshǎo", "了:le"),
        correctAnswer = "这部新,电影,上映,后,引起,了,不少,争议",
        audioToSpeak = "这部新电影上映后引起了不少争议。"
    ),
    Exercise(
        id = "u250_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家就这个方案展开了激烈的争论",
        targetPinyin = "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn",
        targetTranslation = "Semua orang berdebat hangat mengenai rencana ini.",
        sentenceWithBlank = "____ 就 这个 方案 展开 了 激烈的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "争论:zhēnglùn", "这个:zhège", "方案:fāng'àn"),
        correctAnswer = "大家,争论",
        audioToSpeak = "大家就这个方案展开了激烈的争论。"
    ),
    Exercise(
        id = "u250_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部新电影上映后引起了不少争议",
        targetPinyin = "Zhèbùxīn diànyǐng shàngyìng hòu yǐnqǐ le bùshǎo zhēngyì",
        targetTranslation = "Film baru ini menimbulkan cukup banyak kontroversi setelah tayang.",
        sentenceWithBlank = "____ 电影 上映 后 引起 了 不少 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部新:Zhèbùxīn", "争议:zhēngyì", "电影:diànyǐng", "后:hòu"),
        correctAnswer = "这部新,争议",
        audioToSpeak = "这部新电影上映后引起了不少争议。"
    ),
    Exercise(
        id = "u250_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争论",
        targetPinyin = "zhēnglùn",
        targetTranslation = "berdebat",
        correctAnswer = "berdebat",
        audioToSpeak = "争论",
        pictureOptions = listOf(
            PictureOption("u250_s6_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u250_s6_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u250_s6_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u250_s6_p1_p1_1", "berdebat", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u250_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争议",
        targetPinyin = "zhēngyì",
        targetTranslation = "kontroversi / perselisihan",
        correctAnswer = "kontroversi / perselisihan",
        audioToSpeak = "争议",
        pictureOptions = listOf(
            PictureOption("u250_s6_p1_p2_1", "kontroversi / perselisihan", "", R.drawable.art_edu_study, true),
            PictureOption("u250_s6_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u250_s6_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u250_s6_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u250_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s6_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u250_s6_p1_q3_pc1_opt2", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s6_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u250_s6_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u250_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s6_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u250_s6_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u250_s6_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u250_s6_p1_q3_pc2_opt1", "harmonis", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u250_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s6_p1_q3_1", "争论", "zhēnglùn", "berdebat"),
            MatchPairItem("u250_s6_p1_q3_2", "争议", "zhēngyì", "kontroversi / perselisihan"),
            MatchPairItem("u250_s6_p1_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s6_p1_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdebat",
        sentenceWithBlank = "争论 (________)",
        targetHanzi = "争论",
        targetPinyin = "zhēnglùn",
        correctAnswer = "zhenglun",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "l", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "争论"
    ),
    Exercise(
        id = "u250_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kontroversi / perselisihan",
        sentenceWithBlank = "争议 (________)",
        targetHanzi = "争议",
        targetPinyin = "zhēngyì",
        correctAnswer = "zhengyi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "y", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "争议"
    ),
    Exercise(
        id = "u250_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 就 这个 方案 展开 了 激烈的 争论",
        targetPinyin = "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn",
        targetTranslation = "Semua orang berdebat hangat mengenai rencana ini.",
        options = listOf(
            "Semua orang berdebat hangat mengenai rencana ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang berdebat hangat mengenai rencana ini.",
        audioToSpeak = "大家就这个方案展开了激烈的争论。"
    ),
    Exercise(
        id = "u250_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部新 电影 上映 后 引起 了 不少 争议",
        targetPinyin = "Zhèbùxīn diànyǐng shàngyìng hòu yǐnqǐ le bùshǎo zhēngyì",
        targetTranslation = "Film baru ini menimbulkan cukup banyak kontroversi setelah tayang.",
        options = listOf(
            "Film baru ini menimbulkan cukup banyak kontroversi setelah tayang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film baru ini menimbulkan cukup banyak kontroversi setelah tayang.",
        audioToSpeak = "这部新电影上映后引起了不少争议。"
    ),
    Exercise(
        id = "u250_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 就 这个 方案 展开 了 激烈的 争论",
        targetPinyin = "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn",
        targetTranslation = "Semua orang berdebat hangat mengenai rencana ini.",
        sentenceWithBlank = "Semua orang ________ hangat mengenai rencana ini.",
        options = listOf("berdebat", "lembut", "perdamaian", "harmonis"),
        correctAnswer = "berdebat",
        audioToSpeak = "大家就这个方案展开了激烈的争论。"
    ),
    Exercise(
        id = "u250_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang berdebat hangat mengenai rencana ini.",
        targetHanzi = "大家 就 这个 方案 展开 了 激烈的 争论",
        targetPinyin = "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn",
        wordChips = listOf("这个:zhège", "方案:fāng'àn", "就:jiù", "展开:zhǎnkāi", "激烈的:jīliède", "了:le", "争论:zhēnglùn", "大家:Dàjiā"),
        correctAnswer = "大家,就,这个,方案,展开,了,激烈的,争论",
        illustrationRes = 0,
        audioToSpeak = "大家就这个方案展开了激烈的争论。"
    ),
    Exercise(
        id = "u250_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Film baru ini menimbulkan cukup banyak kontroversi setelah tayang.",
        targetHanzi = "这部新 电影 上映 后 引起 了 不少 争议",
        targetPinyin = "Zhèbùxīn diànyǐng shàngyìng hòu yǐnqǐ le bùshǎo zhēngyì",
        wordChips = listOf("争议:zhēngyì", "电影:diànyǐng", "后:hòu", "引起:yǐnqǐ", "上映:shàngyìng", "这部新:Zhèbùxīn", "不少:bùshǎo", "了:le"),
        correctAnswer = "这部新,电影,上映,后,引起,了,不少,争议",
        audioToSpeak = "这部新电影上映后引起了不少争议。"
    )
)

val bab250Stage6Part2Exercises = listOf(
    Exercise(
        id = "u250_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争议",
        targetPinyin = "zhēngyì",
        targetTranslation = "kontroversi / perselisihan",
        correctAnswer = "kontroversi / perselisihan",
        audioToSpeak = "争议",
        pictureOptions = listOf(
            PictureOption("u250_s6_p2_p1_1", "kontroversi / perselisihan", "", R.drawable.art_tour_travel, true),
            PictureOption("u250_s6_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u250_s6_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u250_s6_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u250_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忽略",
        targetPinyin = "hūlüè",
        targetTranslation = "mengabaikan / melewatkan",
        correctAnswer = "mengabaikan / melewatkan",
        audioToSpeak = "忽略",
        pictureOptions = listOf(
            PictureOption("u250_s6_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u250_s6_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u250_s6_p2_p2_1", "mengabaikan / melewatkan", "", R.drawable.art_two_friends, true),
            PictureOption("u250_s6_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u250_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s6_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u250_s6_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u250_s6_p2_q3_pc1_opt4", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s6_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u250_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s6_p2_q3_pc2_opt3", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s6_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u250_s6_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u250_s6_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u250_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s6_p2_q3_1", "争议", "zhēngyì", "kontroversi / perselisihan"),
            MatchPairItem("u250_s6_p2_q3_2", "忽略", "hūlüè", "mengabaikan / melewatkan"),
            MatchPairItem("u250_s6_p2_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s6_p2_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kontroversi / perselisihan",
        sentenceWithBlank = "争议 (________)",
        targetHanzi = "争议",
        targetPinyin = "zhēngyì",
        correctAnswer = "zhengyi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "y", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "争议"
    ),
    Exercise(
        id = "u250_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengabaikan / melewatkan",
        sentenceWithBlank = "忽略 (________)",
        targetHanzi = "忽略",
        targetPinyin = "hūlüè",
        correctAnswer = "hule",
        keyboardKeys = listOf("h", "u", "l", "e", "a", "i", "o", "b", "d", "g", "j", "m"),
        audioToSpeak = "忽略"
    ),
    Exercise(
        id = "u250_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 再忙 也 不要 忽略 自己 的 身体健康",
        targetPinyin = "Gōngzuò zàimáng yě búyào hūlüè zìjǐ de shēntǐjiànkāng",
        targetTranslation = "Sesibuk apa pun bekerja, jangan abaikan kesehatan tubuh sendiri.",
        options = listOf(
            "Sesibuk apa pun bekerja, jangan abaikan kesehatan tubuh sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sesibuk apa pun bekerja, jangan abaikan kesehatan tubuh sendiri.",
        audioToSpeak = "工作再忙也不要忽略自己的身体健康。"
    ),
    Exercise(
        id = "u250_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "检查 作业 时别 忽略 这些 容易 错的 细节",
        targetPinyin = "Jiǎnchá zuòyè shíbié hūlüè zhèxiē róngyì cuòde xìjié",
        targetTranslation = "Saat memeriksa tugas, jangan lewatkan detail yang mudah salah ini.",
        options = listOf(
            "Saat memeriksa tugas, jangan lewatkan detail yang mudah salah ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat memeriksa tugas, jangan lewatkan detail yang mudah salah ini.",
        audioToSpeak = "检查作业时别忽略这些容易错的细节。"
    ),
    Exercise(
        id = "u250_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "工作 再忙 也 不要 忽略 自己 的 身体健康",
        targetPinyin = "Gōngzuò zàimáng yě búyào hūlüè zìjǐ de shēntǐjiànkāng",
        targetTranslation = "Sesibuk apa pun bekerja, jangan abaikan kesehatan tubuh sendiri.",
        sentenceWithBlank = "Arti dari 「争议」 adalah ________.",
        options = listOf("harmonis", "lembut", "kontroversi", "perdamaian"),
        correctAnswer = "kontroversi",
        audioToSpeak = "工作再忙也不要忽略自己的身体健康。"
    ),
    Exercise(
        id = "u250_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sesibuk apa pun bekerja, jangan abaikan kesehatan tubuh sendiri.",
        targetHanzi = "工作 再忙 也 不要 忽略 自己 的 身体健康",
        targetPinyin = "Gōngzuò zàimáng yě búyào hūlüè zìjǐ de shēntǐjiànkāng",
        wordChips = listOf("也:yě", "的:de", "工作:Gōngzuò", "身体健康:shēntǐjiànkāng", "忽略:hūlüè", "再忙:zàimáng", "不要:búyào", "自己:zìjǐ"),
        correctAnswer = "工作,再忙,也,不要,忽略,自己,的,身体健康",
        illustrationRes = 0,
        audioToSpeak = "工作再忙也不要忽略自己的身体健康。"
    ),
    Exercise(
        id = "u250_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat memeriksa tugas, jangan lewatkan detail yang mudah salah ini.",
        targetHanzi = "检查 作业 时别 忽略 这些 容易 错的 细节",
        targetPinyin = "Jiǎnchá zuòyè shíbié hūlüè zhèxiē róngyì cuòde xìjié",
        wordChips = listOf("错的:cuòde", "作业:zuòyè", "检查:Jiǎnchá", "细节:xìjié", "这些:zhèxiē", "忽略:hūlüè", "时别:shíbié", "容易:róngyì"),
        correctAnswer = "检查,作业,时别,忽略,这些,容易,错的,细节",
        audioToSpeak = "检查作业时别忽略这些容易错的细节。"
    )
)
