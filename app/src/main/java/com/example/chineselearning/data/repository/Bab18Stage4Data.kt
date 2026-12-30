package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 18 - Stage 4: Satuan Panjang & Tas
 * Kosakata: 条 (tiáo), 包 (bāo)
 */

val bab18Stage4Part1Exercises = listOf(
    Exercise(
        id = "u18_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条街很热闹",
        targetPinyin = "Zhè tiáo jiē hěn rènao",
        targetTranslation = "Jalan ini sangat ramai.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("热闹:rènao", "条:tiáo", "这:Zhè", "很:hěn", "街:jiē"),
        correctAnswer = "这,条,街,很,热闹",
        audioToSpeak = "这条街很热闹。"
    ),
    Exercise(
        id = "u18_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的包很轻",
        targetPinyin = "Wǒ de bāo hěn qīng",
        targetTranslation = "Tas saya sangat ringan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("包:bāo", "轻:qīng", "我:Wǒ", "的:de", "很:hěn"),
        correctAnswer = "我,的,包,很,轻",
        audioToSpeak = "我的包很轻。"
    ),
    Exercise(
        id = "u18_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条街很热闹",
        targetPinyin = "Zhè tiáo jiē hěn rènao",
        targetTranslation = "Jalan ini sangat ramai.",
        sentenceWithBlank = "____ 条 街 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "热闹:rènao", "条:tiáo", "很:hěn"),
        correctAnswer = "这,热闹",
        audioToSpeak = "这条街很热闹。"
    ),
    Exercise(
        id = "u18_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的包很轻",
        targetPinyin = "Wǒ de bāo hěn qīng",
        targetTranslation = "Tas saya sangat ringan.",
        sentenceWithBlank = "____ 的 包 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "轻:qīng", "包:bāo", "的:de"),
        correctAnswer = "我,轻",
        audioToSpeak = "我的包很轻。"
    ),
    Exercise(
        id = "u18_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "条",
        targetPinyin = "tiáo",
        targetTranslation = "helai / batang (benda panjang)",
        correctAnswer = "helai / batang (benda panjang)",
        audioToSpeak = "条",
        pictureOptions = listOf(
            PictureOption("u18_s4_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u18_s4_p1_p1_1", "helai / batang (benda panjang)", "", R.drawable.art_tour_travel, true),
            PictureOption("u18_s4_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u18_s4_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u18_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包",
        targetPinyin = "bāo",
        targetTranslation = "tas",
        correctAnswer = "tas",
        audioToSpeak = "包",
        pictureOptions = listOf(
            PictureOption("u18_s4_p1_p2_1", "tas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u18_s4_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u18_s4_p1_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u18_s4_p1_p2_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u18_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s4_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u18_s4_p1_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u18_s4_p1_q3_pc1_opt4", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s4_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u18_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s4_p1_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u18_s4_p1_q3_pc2_opt2", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s4_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u18_s4_p1_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u18_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s4_p1_q3_1", "条", "tiáo", "helai / batang (benda panjang)"),
            MatchPairItem("u18_s4_p1_q3_2", "包", "bāo", "tas"),
            MatchPairItem("u18_s4_p1_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s4_p1_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "helai / batang (benda panjang)",
        sentenceWithBlank = "条 (________)",
        targetHanzi = "条",
        targetPinyin = "tiáo",
        correctAnswer = "tiao",
        keyboardKeys = listOf("t", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "条"
    ),
    Exercise(
        id = "u18_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tas",
        sentenceWithBlank = "包 (________)",
        targetHanzi = "包",
        targetPinyin = "bāo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "包"
    ),
    Exercise(
        id = "u18_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 街 很 热闹",
        targetPinyin = "Zhè tiáo jiē hěn rènao",
        targetTranslation = "Jalan ini sangat ramai.",
        options = listOf(
            "Jalan ini sangat ramai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan ini sangat ramai.",
        audioToSpeak = "这条街很热闹。"
    ),
    Exercise(
        id = "u18_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 包 很 轻",
        targetPinyin = "Wǒ de bāo hěn qīng",
        targetTranslation = "Tas saya sangat ringan.",
        options = listOf(
            "Tas saya sangat ringan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tas saya sangat ringan.",
        audioToSpeak = "我的包很轻。"
    ),
    Exercise(
        id = "u18_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 条 街 很 热闹",
        targetPinyin = "Zhè tiáo jiē hěn rènao",
        targetTranslation = "Jalan ini sangat ramai.",
        sentenceWithBlank = "Arti dari 「条」 adalah ________.",
        options = listOf("warna merah", "warna", "warna putih", "helai"),
        correctAnswer = "helai",
        audioToSpeak = "这条街很热闹。"
    ),
    Exercise(
        id = "u18_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan ini sangat ramai.",
        targetHanzi = "这 条 街 很 热闹",
        targetPinyin = "Zhè tiáo jiē hěn rènao",
        wordChips = listOf("热闹:rènao", "条:tiáo", "这:Zhè", "很:hěn", "街:jiē"),
        correctAnswer = "这,条,街,很,热闹",
        illustrationRes = 0,
        audioToSpeak = "这条街很热闹。"
    ),
    Exercise(
        id = "u18_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tas saya sangat ringan.",
        targetHanzi = "我 的 包 很 轻",
        targetPinyin = "Wǒ de bāo hěn qīng",
        wordChips = listOf("包:bāo", "轻:qīng", "我:Wǒ", "的:de", "很:hěn"),
        correctAnswer = "我,的,包,很,轻",
        audioToSpeak = "我的包很轻。"
    )
)

val bab18Stage4Part2Exercises = listOf(
    Exercise(
        id = "u18_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "条",
        targetPinyin = "tiáo",
        targetTranslation = "helai / batang (benda panjang)",
        correctAnswer = "helai / batang (benda panjang)",
        audioToSpeak = "条",
        pictureOptions = listOf(
            PictureOption("u18_s4_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u18_s4_p2_p1_1", "helai / batang (benda panjang)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u18_s4_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u18_s4_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u18_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包",
        targetPinyin = "bāo",
        targetTranslation = "tas",
        correctAnswer = "tas",
        audioToSpeak = "包",
        pictureOptions = listOf(
            PictureOption("u18_s4_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u18_s4_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u18_s4_p2_p2_1", "tas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u18_s4_p2_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u18_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s4_p2_q3_pc1_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u18_s4_p2_q3_pc1_opt1", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s4_p2_q3_pc1_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u18_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u18_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s4_p2_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u18_s4_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u18_s4_p2_q3_pc2_opt1", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s4_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u18_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s4_p2_q3_1", "条", "tiáo", "helai / batang (benda panjang)"),
            MatchPairItem("u18_s4_p2_q3_2", "包", "bāo", "tas"),
            MatchPairItem("u18_s4_p2_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s4_p2_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "helai / batang (benda panjang)",
        sentenceWithBlank = "条 (________)",
        targetHanzi = "条",
        targetPinyin = "tiáo",
        correctAnswer = "tiao",
        keyboardKeys = listOf("t", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "条"
    ),
    Exercise(
        id = "u18_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tas",
        sentenceWithBlank = "包 (________)",
        targetHanzi = "包",
        targetPinyin = "bāo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "包"
    ),
    Exercise(
        id = "u18_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 给我 织了 一条 暖和 围巾",
        targetPinyin = "Māma gěiwǒ zhīle yìtiáo nuǎnhuo wéijīn",
        targetTranslation = "Ibu merajutkan saya sehelai syal yang hangat.",
        options = listOf(
            "Ibu merajutkan saya sehelai syal yang hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu merajutkan saya sehelai syal yang hangat.",
        audioToSpeak = "妈妈给我织了一条暖和围巾。"
    ),
    Exercise(
        id = "u18_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 前请 检查 手机在 包里 吗",
        targetPinyin = "Chūmén qiánqǐng jiǎnchá shǒujīzài bāolǐ ma",
        targetTranslation = "Sebelum keluar cek dulu apakah ponsel ada di dalam tas.",
        options = listOf(
            "Sebelum keluar cek dulu apakah ponsel ada di dalam tas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum keluar cek dulu apakah ponsel ada di dalam tas.",
        audioToSpeak = "出门前请检查手机在包里吗。"
    ),
    Exercise(
        id = "u18_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 给我 织了 一条 暖和 围巾",
        targetPinyin = "Māma gěiwǒ zhīle yìtiáo nuǎnhuo wéijīn",
        targetTranslation = "Ibu merajutkan saya sehelai syal yang hangat.",
        sentenceWithBlank = "Ibu merajutkan saya se________ syal yang hangat.",
        options = listOf("warna putih", "warna", "helai", "warna merah"),
        correctAnswer = "helai",
        audioToSpeak = "妈妈给我织了一条暖和围巾。"
    ),
    Exercise(
        id = "u18_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu merajutkan saya sehelai syal yang hangat.",
        targetHanzi = "妈妈 给我 织了 一条 暖和 围巾",
        targetPinyin = "Māma gěiwǒ zhīle yìtiáo nuǎnhuo wéijīn",
        wordChips = listOf("暖和:nuǎnhuo", "给我:gěiwǒ", "织了:zhīle", "一条:yìtiáo", "妈妈:Māma", "围巾:wéijīn"),
        correctAnswer = "妈妈,给我,织了,一条,暖和,围巾",
        illustrationRes = 0,
        audioToSpeak = "妈妈给我织了一条暖和围巾。"
    ),
    Exercise(
        id = "u18_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum keluar cek dulu apakah ponsel ada di dalam tas.",
        targetHanzi = "出门 前请 检查 手机在 包里 吗",
        targetPinyin = "Chūmén qiánqǐng jiǎnchá shǒujīzài bāolǐ ma",
        wordChips = listOf("前请:qiánqǐng", "检查:jiǎnchá", "吗:ma", "手机在:shǒujīzài", "出门:Chūmén", "包里:bāolǐ"),
        correctAnswer = "出门,前请,检查,手机在,包里,吗",
        audioToSpeak = "出门前请检查手机在包里吗。"
    )
)
