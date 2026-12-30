package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 48 - Stage 6: Membawa, Di Hadapan & Berasal Dari
 * Kosakata: 带 (dài), 面前 (miànqián), 来自 (láizì)
 */

val bab48Stage6Part1Exercises = listOf(
    Exercise(
        id = "u48_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门郊游记得带水壶",
        targetPinyin = "Chūmén jiāoyóu jìde dài shuǐhú",
        targetTranslation = "Saat piknik ke luar kota ingat bawa botol air.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("记得:jìde", "带:dài", "水壶:shuǐhú", "出门:Chūmén", "郊游:jiāoyóu"),
        correctAnswer = "出门,郊游,记得,带,水壶",
        audioToSpeak = "出门郊游记得带水壶。"
    ),
    Exercise(
        id = "u48_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这些茶叶来自福建山区",
        targetPinyin = "Zhèxiē cháyè láizì Fújiàn shānqū",
        targetTranslation = "Daun teh ini berasal dari pegunungan Fujian.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("来自:láizì", "茶叶:cháyè", "福建:Fújiàn", "山区:shānqū", "这些:Zhèxiē"),
        correctAnswer = "这些,茶叶,来自,福建,山区",
        audioToSpeak = "这些茶叶来自福建山区。"
    ),
    Exercise(
        id = "u48_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门郊游记得带水壶",
        targetPinyin = "Chūmén jiāoyóu jìde dài shuǐhú",
        targetTranslation = "Saat piknik ke luar kota ingat bawa botol air.",
        sentenceWithBlank = "____ 郊游 记得 带 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "水壶:shuǐhú", "记得:jìde", "带:dài"),
        correctAnswer = "出门,水壶",
        audioToSpeak = "出门郊游记得带水壶。"
    ),
    Exercise(
        id = "u48_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这些茶叶来自福建山区",
        targetPinyin = "Zhèxiē cháyè láizì Fújiàn shānqū",
        targetTranslation = "Daun teh ini berasal dari pegunungan Fujian.",
        sentenceWithBlank = "____ 茶叶 来自 福建 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这些:Zhèxiē", "山区:shānqū", "来自:láizì", "茶叶:cháyè"),
        correctAnswer = "这些,山区",
        audioToSpeak = "这些茶叶来自福建山区。"
    ),
    Exercise(
        id = "u48_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "带",
        targetPinyin = "dài",
        targetTranslation = "membawa / menuntun",
        correctAnswer = "membawa / menuntun",
        audioToSpeak = "带",
        pictureOptions = listOf(
            PictureOption("u48_s6_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u48_s6_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u48_s6_p1_p1_1", "membawa / menuntun", "", R.drawable.art_trans_go, true),
            PictureOption("u48_s6_p1_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u48_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面前",
        targetPinyin = "miànqián",
        targetTranslation = "di hadapan / depan",
        correctAnswer = "di hadapan / depan",
        audioToSpeak = "面前",
        pictureOptions = listOf(
            PictureOption("u48_s6_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u48_s6_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u48_s6_p1_p2_1", "di hadapan / depan", "", R.drawable.art_pos_front, true),
            PictureOption("u48_s6_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u48_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s6_p1_q3_pc1_opt2", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s6_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u48_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u48_s6_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u48_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s6_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u48_s6_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u48_s6_p1_q3_pc2_opt4", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s6_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u48_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s6_p1_q3_1", "带", "dài", "membawa / menuntun"),
            MatchPairItem("u48_s6_p1_q3_2", "面前", "miànqián", "di hadapan / depan"),
            MatchPairItem("u48_s6_p1_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s6_p1_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membawa / menuntun",
        sentenceWithBlank = "带 (________)",
        targetHanzi = "带",
        targetPinyin = "dài",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "带"
    ),
    Exercise(
        id = "u48_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di hadapan / depan",
        sentenceWithBlank = "面前 (________)",
        targetHanzi = "面前",
        targetPinyin = "miànqián",
        correctAnswer = "mianqian",
        keyboardKeys = listOf("m", "i", "a", "n", "q", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "面前"
    ),
    Exercise(
        id = "u48_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 郊游 记得 带 水壶",
        targetPinyin = "Chūmén jiāoyóu jìde dài shuǐhú",
        targetTranslation = "Saat piknik ke luar kota ingat bawa botol air.",
        options = listOf(
            "Saat piknik ke luar kota ingat bawa botol air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat piknik ke luar kota ingat bawa botol air.",
        audioToSpeak = "出门郊游记得带水壶。"
    ),
    Exercise(
        id = "u48_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 茶叶 来自 福建 山区",
        targetPinyin = "Zhèxiē cháyè láizì Fújiàn shānqū",
        targetTranslation = "Daun teh ini berasal dari pegunungan Fujian.",
        options = listOf(
            "Daun teh ini berasal dari pegunungan Fujian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Daun teh ini berasal dari pegunungan Fujian.",
        audioToSpeak = "这些茶叶来自福建山区。"
    ),
    Exercise(
        id = "u48_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 郊游 记得 带 水壶",
        targetPinyin = "Chūmén jiāoyóu jìde dài shuǐhú",
        targetTranslation = "Saat piknik ke luar kota ingat bawa botol air.",
        sentenceWithBlank = "Arti dari 「带」 adalah ________.",
        options = listOf("panda raksasa", "membawa", "hewan", "kebun binatang"),
        correctAnswer = "membawa",
        audioToSpeak = "出门郊游记得带水壶。"
    ),
    Exercise(
        id = "u48_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat piknik ke luar kota ingat bawa botol air.",
        targetHanzi = "出门 郊游 记得 带 水壶",
        targetPinyin = "Chūmén jiāoyóu jìde dài shuǐhú",
        wordChips = listOf("记得:jìde", "带:dài", "水壶:shuǐhú", "出门:Chūmén", "郊游:jiāoyóu"),
        correctAnswer = "出门,郊游,记得,带,水壶",
        illustrationRes = 0,
        audioToSpeak = "出门郊游记得带水壶。"
    ),
    Exercise(
        id = "u48_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Daun teh ini berasal dari pegunungan Fujian.",
        targetHanzi = "这些 茶叶 来自 福建 山区",
        targetPinyin = "Zhèxiē cháyè láizì Fújiàn shānqū",
        wordChips = listOf("来自:láizì", "茶叶:cháyè", "福建:Fújiàn", "山区:shānqū", "这些:Zhèxiē"),
        correctAnswer = "这些,茶叶,来自,福建,山区",
        audioToSpeak = "这些茶叶来自福建山区。"
    )
)

val bab48Stage6Part2Exercises = listOf(
    Exercise(
        id = "u48_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面前",
        targetPinyin = "miànqián",
        targetTranslation = "di hadapan / depan",
        correctAnswer = "di hadapan / depan",
        audioToSpeak = "面前",
        pictureOptions = listOf(
            PictureOption("u48_s6_p2_p1_1", "di hadapan / depan", "", R.drawable.art_pos_front, true),
            PictureOption("u48_s6_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u48_s6_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u48_s6_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u48_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来自",
        targetPinyin = "láizì",
        targetTranslation = "berasal dari",
        correctAnswer = "berasal dari",
        audioToSpeak = "来自",
        pictureOptions = listOf(
            PictureOption("u48_s6_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u48_s6_p2_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u48_s6_p2_p2_1", "berasal dari", "", R.drawable.art_food_rice, true),
            PictureOption("u48_s6_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u48_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s6_p2_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u48_s6_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u48_s6_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u48_s6_p2_q3_pc1_opt3", "hewan / satwa", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u48_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s6_p2_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u48_s6_p2_q3_pc2_opt4", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s6_p2_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u48_s6_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u48_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s6_p2_q3_1", "面前", "miànqián", "di hadapan / depan"),
            MatchPairItem("u48_s6_p2_q3_2", "来自", "láizì", "berasal dari"),
            MatchPairItem("u48_s6_p2_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s6_p2_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di hadapan / depan",
        sentenceWithBlank = "面前 (________)",
        targetHanzi = "面前",
        targetPinyin = "miànqián",
        correctAnswer = "mianqian",
        keyboardKeys = listOf("m", "i", "a", "n", "q", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "面前"
    ),
    Exercise(
        id = "u48_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berasal dari",
        sentenceWithBlank = "来自 (________)",
        targetHanzi = "来自",
        targetPinyin = "láizì",
        correctAnswer = "laizi",
        keyboardKeys = listOf("l", "a", "i", "z", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "来自"
    ),
    Exercise(
        id = "u48_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "站在壮丽的 瀑布面前 大家都被 大自然 的力量 震撼了",
        targetPinyin = "Zhànzàizhuànglìde pùbùmiànqián dàjiādōubèi dàzìrán delìliàng zhènhànle",
        targetTranslation = "Berdiri di hadapan air terjun yang megah semua terpesona oleh kekuatan alam.",
        options = listOf(
            "Berdiri di hadapan air terjun yang megah semua terpesona oleh kekuatan alam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berdiri di hadapan air terjun yang megah semua terpesona oleh kekuatan alam.",
        audioToSpeak = "站在壮丽的瀑布面前大家都被大自然的力量震撼了。"
    ),
    Exercise(
        id = "u48_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "导游带着 来自 世界各地 的游客 参观了自然 保护区",
        targetPinyin = "Dǎoyóudàizhe láizì shìjiègèdì deyóukè cānguānlezìrán bǎohùqū",
        targetTranslation = "Pemandu menuntun wisatawan dari seluruh dunia mengunjungi cagar alam.",
        options = listOf(
            "Pemandu menuntun wisatawan dari seluruh dunia mengunjungi cagar alam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemandu menuntun wisatawan dari seluruh dunia mengunjungi cagar alam.",
        audioToSpeak = "导游带着来自世界各地的游客参观了自然保护区。"
    ),
    Exercise(
        id = "u48_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "站在壮丽的 瀑布面前 大家都被 大自然 的力量 震撼了",
        targetPinyin = "Zhànzàizhuànglìde pùbùmiànqián dàjiādōubèi dàzìrán delìliàng zhènhànle",
        targetTranslation = "Berdiri di hadapan air terjun yang megah semua terpesona oleh kekuatan alam.",
        sentenceWithBlank = "Berdiri ________ air terjun yang megah semua terpesona oleh kekuatan alam.",
        options = listOf("hewan", "panda raksasa", "kebun binatang", "di hadapan"),
        correctAnswer = "di hadapan",
        audioToSpeak = "站在壮丽的瀑布面前大家都被大自然的力量震撼了。"
    ),
    Exercise(
        id = "u48_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berdiri di hadapan air terjun yang megah semua terpesona oleh kekuatan alam.",
        targetHanzi = "站在壮丽的 瀑布面前 大家都被 大自然 的力量 震撼了",
        targetPinyin = "Zhànzàizhuànglìde pùbùmiànqián dàjiādōubèi dàzìrán delìliàng zhènhànle",
        wordChips = listOf("震撼了:zhènhànle", "站在壮丽的:Zhànzàizhuànglìde", "瀑布面前:pùbùmiànqián", "的力量:delìliàng", "大家都被:dàjiādōubèi", "大自然:dàzìrán"),
        correctAnswer = "站在壮丽的,瀑布面前,大家都被,大自然,的力量,震撼了",
        illustrationRes = 0,
        audioToSpeak = "站在壮丽的瀑布面前大家都被大自然的力量震撼了。"
    ),
    Exercise(
        id = "u48_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pemandu menuntun wisatawan dari seluruh dunia mengunjungi cagar alam.",
        targetHanzi = "导游带着 来自 世界各地 的游客 参观了自然 保护区",
        targetPinyin = "Dǎoyóudàizhe láizì shìjiègèdì deyóukè cānguānlezìrán bǎohùqū",
        wordChips = listOf("来自:láizì", "参观了自然:cānguānlezìrán", "导游带着:Dǎoyóudàizhe", "保护区:bǎohùqū", "世界各地:shìjiègèdì", "的游客:deyóukè"),
        correctAnswer = "导游带着,来自,世界各地,的游客,参观了自然,保护区",
        audioToSpeak = "导游带着来自世界各地的游客参观了自然保护区。"
    )
)
