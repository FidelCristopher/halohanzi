package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 39 - Stage 7: Merayakan Festival & Hari Raya
 * Kosakata: 过节 (guòjié), 节日 (jiérì)
 */

val bab39Stage7Part1Exercises = listOf(
    Exercise(
        id = "u39_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝大家节日快乐",
        targetPinyin = "Zhù dàjiā jiérì kuàilè",
        targetTranslation = "Selamat hari raya untuk semuanya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("节日:jiérì", "祝:Zhù", "大家:dàjiā", "快乐:kuàilè"),
        correctAnswer = "祝,大家,节日,快乐",
        audioToSpeak = "祝大家节日快乐。"
    ),
    Exercise(
        id = "u39_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "过节时全家团聚最开心",
        targetPinyin = "Guòjiéshí quánjiā tuánjù zuì kāixīn",
        targetTranslation = "Saat hari raya berkumpul sekeluarga paling membahagiakan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("全家:quánjiā", "团聚:tuánjù", "最:zuì", "过节时:Guòjiéshí", "开心:kāixīn"),
        correctAnswer = "过节时,全家,团聚,最,开心",
        audioToSpeak = "过节时全家团聚最开心。"
    ),
    Exercise(
        id = "u39_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝大家节日快乐",
        targetPinyin = "Zhù dàjiā jiérì kuàilè",
        targetTranslation = "Selamat hari raya untuk semuanya.",
        sentenceWithBlank = "____ 大家 节日 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "快乐:kuàilè", "节日:jiérì", "大家:dàjiā"),
        correctAnswer = "祝,快乐",
        audioToSpeak = "祝大家节日快乐。"
    ),
    Exercise(
        id = "u39_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "过节时全家团聚最开心",
        targetPinyin = "Guòjiéshí quánjiā tuánjù zuì kāixīn",
        targetTranslation = "Saat hari raya berkumpul sekeluarga paling membahagiakan.",
        sentenceWithBlank = "____ 全家 团聚 最 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("过节时:Guòjiéshí", "开心:kāixīn", "全家:quánjiā", "团聚:tuánjù"),
        correctAnswer = "过节时,开心",
        audioToSpeak = "过节时全家团聚最开心。"
    ),
    Exercise(
        id = "u39_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过节",
        targetPinyin = "guòjié",
        targetTranslation = "merayakan festival",
        correctAnswer = "merayakan festival",
        audioToSpeak = "过节",
        pictureOptions = listOf(
            PictureOption("u39_s7_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u39_s7_p1_p1_1", "merayakan festival", "", R.drawable.art_social_party, true),
            PictureOption("u39_s7_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u39_s7_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u39_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节日",
        targetPinyin = "jiérì",
        targetTranslation = "hari raya / festival",
        correctAnswer = "hari raya / festival",
        audioToSpeak = "节日",
        pictureOptions = listOf(
            PictureOption("u39_s7_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u39_s7_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u39_s7_p1_p2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u39_s7_p1_p2_1", "hari raya / festival", "", R.drawable.art_cul_hongbao, true)
        )
    ),
    Exercise(
        id = "u39_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s7_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u39_s7_p1_q3_pc1_opt3", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s7_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u39_s7_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u39_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s7_p1_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u39_s7_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u39_s7_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s7_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u39_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s7_p1_q3_1", "过节", "guòjié", "merayakan festival"),
            MatchPairItem("u39_s7_p1_q3_2", "节日", "jiérì", "hari raya / festival"),
            MatchPairItem("u39_s7_p1_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s7_p1_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merayakan festival",
        sentenceWithBlank = "过节 (________)",
        targetHanzi = "过节",
        targetPinyin = "guòjié",
        correctAnswer = "guojie",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "e", "a", "b", "d", "h", "l", "m"),
        audioToSpeak = "过节"
    ),
    Exercise(
        id = "u39_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari raya / festival",
        sentenceWithBlank = "节日 (________)",
        targetHanzi = "节日",
        targetPinyin = "jiérì",
        correctAnswer = "jieri",
        keyboardKeys = listOf("j", "i", "e", "r", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "节日"
    ),
    Exercise(
        id = "u39_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 大家 节日 快乐",
        targetPinyin = "Zhù dàjiā jiérì kuàilè",
        targetTranslation = "Selamat hari raya untuk semuanya.",
        options = listOf(
            "Selamat hari raya untuk semuanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat hari raya untuk semuanya.",
        audioToSpeak = "祝大家节日快乐。"
    ),
    Exercise(
        id = "u39_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过节时 全家 团聚 最 开心",
        targetPinyin = "Guòjiéshí quánjiā tuánjù zuì kāixīn",
        targetTranslation = "Saat hari raya berkumpul sekeluarga paling membahagiakan.",
        options = listOf(
            "Saat hari raya berkumpul sekeluarga paling membahagiakan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat hari raya berkumpul sekeluarga paling membahagiakan.",
        audioToSpeak = "过节时全家团聚最开心。"
    ),
    Exercise(
        id = "u39_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "祝 大家 节日 快乐",
        targetPinyin = "Zhù dàjiā jiérì kuàilè",
        targetTranslation = "Selamat hari raya untuk semuanya.",
        sentenceWithBlank = "Arti dari 「过节」 adalah ________.",
        options = listOf("merayakan festival", "paspor", "wisatawan", "hotel"),
        correctAnswer = "merayakan festival",
        audioToSpeak = "祝大家节日快乐。"
    ),
    Exercise(
        id = "u39_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat hari raya untuk semuanya.",
        targetHanzi = "祝 大家 节日 快乐",
        targetPinyin = "Zhù dàjiā jiérì kuàilè",
        wordChips = listOf("节日:jiérì", "祝:Zhù", "大家:dàjiā", "快乐:kuàilè"),
        correctAnswer = "祝,大家,节日,快乐",
        illustrationRes = 0,
        audioToSpeak = "祝大家节日快乐。"
    ),
    Exercise(
        id = "u39_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat hari raya berkumpul sekeluarga paling membahagiakan.",
        targetHanzi = "过节时 全家 团聚 最 开心",
        targetPinyin = "Guòjiéshí quánjiā tuánjù zuì kāixīn",
        wordChips = listOf("全家:quánjiā", "团聚:tuánjù", "最:zuì", "过节时:Guòjiéshí", "开心:kāixīn"),
        correctAnswer = "过节时,全家,团聚,最,开心",
        audioToSpeak = "过节时全家团聚最开心。"
    )
)

val bab39Stage7Part2Exercises = listOf(
    Exercise(
        id = "u39_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过节",
        targetPinyin = "guòjié",
        targetTranslation = "merayakan festival",
        correctAnswer = "merayakan festival",
        audioToSpeak = "过节",
        pictureOptions = listOf(
            PictureOption("u39_s7_p2_p1_1", "merayakan festival", "", R.drawable.art_social_party, true),
            PictureOption("u39_s7_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u39_s7_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u39_s7_p2_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u39_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节日",
        targetPinyin = "jiérì",
        targetTranslation = "hari raya / festival",
        correctAnswer = "hari raya / festival",
        audioToSpeak = "节日",
        pictureOptions = listOf(
            PictureOption("u39_s7_p2_p2_1", "hari raya / festival", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u39_s7_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u39_s7_p2_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u39_s7_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u39_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s7_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u39_s7_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u39_s7_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u39_s7_p2_q3_pc1_opt2", "hotel / wisma", "", R.drawable.art_tour_hotel, true)
        )
    ),
    Exercise(
        id = "u39_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s7_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u39_s7_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u39_s7_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u39_s7_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u39_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s7_p2_q3_1", "过节", "guòjié", "merayakan festival"),
            MatchPairItem("u39_s7_p2_q3_2", "节日", "jiérì", "hari raya / festival"),
            MatchPairItem("u39_s7_p2_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s7_p2_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merayakan festival",
        sentenceWithBlank = "过节 (________)",
        targetHanzi = "过节",
        targetPinyin = "guòjié",
        correctAnswer = "guojie",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "e", "a", "b", "d", "h", "l", "m"),
        audioToSpeak = "过节"
    ),
    Exercise(
        id = "u39_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari raya / festival",
        sentenceWithBlank = "节日 (________)",
        targetHanzi = "节日",
        targetPinyin = "jiérì",
        correctAnswer = "jieri",
        keyboardKeys = listOf("j", "i", "e", "r", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "节日"
    ),
    Exercise(
        id = "u39_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每逢传统 节日 街头巷尾 都挂满了 喜庆的红 灯笼",
        targetPinyin = "Měiféngchuántǒng jiérì jiētóuxiàngwěi dōuguàmǎnle xǐqìngdehóng dēnglong",
        targetTranslation = "Setiap hari raya tradisional sepanjang jalan dihiasi lampion merah meriah.",
        options = listOf(
            "Setiap hari raya tradisional sepanjang jalan dihiasi lampion merah meriah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap hari raya tradisional sepanjang jalan dihiasi lampion merah meriah.",
        audioToSpeak = "每逢传统节日街头巷尾都挂满了喜庆的红灯笼。"
    ),
    Exercise(
        id = "u39_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论工作 多忙过节 总要抽出 时间 陪陪 父母",
        targetPinyin = "Wúlùngōngzuò duōmángguòjié zǒngyàochōuchū shíjiān péipei fùmǔ",
        targetTranslation = "Sesibuk apa pun bekerja, saat hari raya tetap sempatkan waktu menemani orang tua.",
        options = listOf(
            "Sesibuk apa pun bekerja, saat hari raya tetap sempatkan waktu menemani orang tua.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sesibuk apa pun bekerja, saat hari raya tetap sempatkan waktu menemani orang tua.",
        audioToSpeak = "无论工作多忙过节总要抽出时间陪陪父母。"
    ),
    Exercise(
        id = "u39_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每逢传统 节日 街头巷尾 都挂满了 喜庆的红 灯笼",
        targetPinyin = "Měiféngchuántǒng jiérì jiētóuxiàngwěi dōuguàmǎnle xǐqìngdehóng dēnglong",
        targetTranslation = "Setiap hari raya tradisional sepanjang jalan dihiasi lampion merah meriah.",
        sentenceWithBlank = "Arti dari 「过节」 adalah ________.",
        options = listOf("hotel", "paspor", "merayakan festival", "wisatawan"),
        correctAnswer = "merayakan festival",
        audioToSpeak = "每逢传统节日街头巷尾都挂满了喜庆的红灯笼。"
    ),
    Exercise(
        id = "u39_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap hari raya tradisional sepanjang jalan dihiasi lampion merah meriah.",
        targetHanzi = "每逢传统 节日 街头巷尾 都挂满了 喜庆的红 灯笼",
        targetPinyin = "Měiféngchuántǒng jiérì jiētóuxiàngwěi dōuguàmǎnle xǐqìngdehóng dēnglong",
        wordChips = listOf("喜庆的红:xǐqìngdehóng", "灯笼:dēnglong", "每逢传统:Měiféngchuántǒng", "节日:jiérì", "街头巷尾:jiētóuxiàngwěi", "都挂满了:dōuguàmǎnle"),
        correctAnswer = "每逢传统,节日,街头巷尾,都挂满了,喜庆的红,灯笼",
        illustrationRes = 0,
        audioToSpeak = "每逢传统节日街头巷尾都挂满了喜庆的红灯笼。"
    ),
    Exercise(
        id = "u39_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sesibuk apa pun bekerja, saat hari raya tetap sempatkan waktu menemani orang tua.",
        targetHanzi = "无论工作 多忙过节 总要抽出 时间 陪陪 父母",
        targetPinyin = "Wúlùngōngzuò duōmángguòjié zǒngyàochōuchū shíjiān péipei fùmǔ",
        wordChips = listOf("时间:shíjiān", "无论工作:Wúlùngōngzuò", "父母:fùmǔ", "总要抽出:zǒngyàochōuchū", "多忙过节:duōmángguòjié", "陪陪:péipei"),
        correctAnswer = "无论工作,多忙过节,总要抽出,时间,陪陪,父母",
        audioToSpeak = "无论工作多忙过节总要抽出时间陪陪父母。"
    )
)
