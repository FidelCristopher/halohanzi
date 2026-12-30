package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 35 - Stage 5: Memindahkan, Pindah Rumah & Meletakkan
 * Kosakata: 搬 (bān), 搬家 (bānjiā), 放 (fàng)
 */

val bab35Stage5Part1Exercises = listOf(
    Exercise(
        id = "u35_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我帮你搬箱子",
        targetPinyin = "Wǒ bāng nǐ bān xiāngzi",
        targetTranslation = "Saya bantu kamu mengangkat kotak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "箱子:xiāngzi", "帮:bāng", "搬:bān", "你:nǐ"),
        correctAnswer = "我,帮,你,搬,箱子",
        audioToSpeak = "我帮你搬箱子。"
    ),
    Exercise(
        id = "u35_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "钥匙放在桌子上",
        targetPinyin = "Yàoshi fàng zài zhuōzi shàng",
        targetTranslation = "Kunci ditaruh di atas meja.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("上:shàng", "放:fàng", "桌子:zhuōzi", "在:zài", "钥匙:Yàoshi"),
        correctAnswer = "钥匙,放,在,桌子,上",
        audioToSpeak = "钥匙放在桌子上。"
    ),
    Exercise(
        id = "u35_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我帮你搬箱子",
        targetPinyin = "Wǒ bāng nǐ bān xiāngzi",
        targetTranslation = "Saya bantu kamu mengangkat kotak.",
        sentenceWithBlank = "____ 帮 你 搬 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "箱子:xiāngzi", "帮:bāng", "搬:bān"),
        correctAnswer = "我,箱子",
        audioToSpeak = "我帮你搬箱子。"
    ),
    Exercise(
        id = "u35_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "钥匙放在桌子上",
        targetPinyin = "Yàoshi fàng zài zhuōzi shàng",
        targetTranslation = "Kunci ditaruh di atas meja.",
        sentenceWithBlank = "____ 放 在 桌子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("钥匙:Yàoshi", "上:shàng", "放:fàng", "桌子:zhuōzi"),
        correctAnswer = "钥匙,上",
        audioToSpeak = "钥匙放在桌子上。"
    ),
    Exercise(
        id = "u35_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搬",
        targetPinyin = "bān",
        targetTranslation = "memindahkan / mengangkat",
        correctAnswer = "memindahkan / mengangkat",
        audioToSpeak = "搬",
        pictureOptions = listOf(
            PictureOption("u35_s5_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u35_s5_p1_p1_1", "memindahkan / mengangkat", "", R.drawable.art_pos_up, true),
            PictureOption("u35_s5_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u35_s5_p1_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u35_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搬家",
        targetPinyin = "bānjiā",
        targetTranslation = "pindah rumah",
        correctAnswer = "pindah rumah",
        audioToSpeak = "搬家",
        pictureOptions = listOf(
            PictureOption("u35_s5_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u35_s5_p1_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u35_s5_p1_p2_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u35_s5_p1_p2_1", "pindah rumah", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u35_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s5_p1_q3_pc1_opt2", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s5_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u35_s5_p1_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u35_s5_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u35_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s5_p1_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u35_s5_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u35_s5_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u35_s5_p1_q3_pc2_opt3", "ruangan / kamar", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u35_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p1_q3_1", "搬", "bān", "memindahkan / mengangkat"),
            MatchPairItem("u35_s5_p1_q3_2", "搬家", "bānjiā", "pindah rumah"),
            MatchPairItem("u35_s5_p1_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s5_p1_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindahkan / mengangkat",
        sentenceWithBlank = "搬 (________)",
        targetHanzi = "搬",
        targetPinyin = "bān",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "搬"
    ),
    Exercise(
        id = "u35_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pindah rumah",
        sentenceWithBlank = "搬家 (________)",
        targetHanzi = "搬家",
        targetPinyin = "bānjiā",
        correctAnswer = "banjia",
        keyboardKeys = listOf("b", "a", "n", "j", "i", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "搬家"
    ),
    Exercise(
        id = "u35_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 帮 你 搬 箱子",
        targetPinyin = "Wǒ bāng nǐ bān xiāngzi",
        targetTranslation = "Saya bantu kamu mengangkat kotak.",
        options = listOf(
            "Saya bantu kamu mengangkat kotak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya bantu kamu mengangkat kotak.",
        audioToSpeak = "我帮你搬箱子。"
    ),
    Exercise(
        id = "u35_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "钥匙 放 在 桌子 上",
        targetPinyin = "Yàoshi fàng zài zhuōzi shàng",
        targetTranslation = "Kunci ditaruh di atas meja.",
        options = listOf(
            "Kunci ditaruh di atas meja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kunci ditaruh di atas meja.",
        audioToSpeak = "钥匙放在桌子上。"
    ),
    Exercise(
        id = "u35_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 帮 你 搬 箱子",
        targetPinyin = "Wǒ bāng nǐ bān xiāngzi",
        targetTranslation = "Saya bantu kamu mengangkat kotak.",
        sentenceWithBlank = "Arti dari 「搬」 adalah ________.",
        options = listOf("kamar mandi", "rumah", "memindahkan", "ruangan"),
        correctAnswer = "memindahkan",
        audioToSpeak = "我帮你搬箱子。"
    ),
    Exercise(
        id = "u35_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bantu kamu mengangkat kotak.",
        targetHanzi = "我 帮 你 搬 箱子",
        targetPinyin = "Wǒ bāng nǐ bān xiāngzi",
        wordChips = listOf("我:Wǒ", "箱子:xiāngzi", "帮:bāng", "搬:bān", "你:nǐ"),
        correctAnswer = "我,帮,你,搬,箱子",
        illustrationRes = 0,
        audioToSpeak = "我帮你搬箱子。"
    ),
    Exercise(
        id = "u35_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kunci ditaruh di atas meja.",
        targetHanzi = "钥匙 放 在 桌子 上",
        targetPinyin = "Yàoshi fàng zài zhuōzi shàng",
        wordChips = listOf("上:shàng", "放:fàng", "桌子:zhuōzi", "在:zài", "钥匙:Yàoshi"),
        correctAnswer = "钥匙,放,在,桌子,上",
        audioToSpeak = "钥匙放在桌子上。"
    )
)

val bab35Stage5Part2Exercises = listOf(
    Exercise(
        id = "u35_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搬家",
        targetPinyin = "bānjiā",
        targetTranslation = "pindah rumah",
        correctAnswer = "pindah rumah",
        audioToSpeak = "搬家",
        pictureOptions = listOf(
            PictureOption("u35_s5_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u35_s5_p2_p1_1", "pindah rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s5_p2_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u35_s5_p2_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u35_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放",
        targetPinyin = "fàng",
        targetTranslation = "meletakkan / menaruh",
        correctAnswer = "meletakkan / menaruh",
        audioToSpeak = "放",
        pictureOptions = listOf(
            PictureOption("u35_s5_p2_p2_1", "meletakkan / menaruh", "", R.drawable.art_edu_study, true),
            PictureOption("u35_s5_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u35_s5_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s5_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u35_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s5_p2_q3_pc1_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u35_s5_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u35_s5_p2_q3_pc1_opt4", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s5_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u35_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s5_p2_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u35_s5_p2_q3_pc2_opt3", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s5_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u35_s5_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u35_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p2_q3_1", "搬家", "bānjiā", "pindah rumah"),
            MatchPairItem("u35_s5_p2_q3_2", "放", "fàng", "meletakkan / menaruh"),
            MatchPairItem("u35_s5_p2_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s5_p2_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pindah rumah",
        sentenceWithBlank = "搬家 (________)",
        targetHanzi = "搬家",
        targetPinyin = "bānjiā",
        correctAnswer = "banjia",
        keyboardKeys = listOf("b", "a", "n", "j", "i", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "搬家"
    ),
    Exercise(
        id = "u35_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meletakkan / menaruh",
        sentenceWithBlank = "放 (________)",
        targetHanzi = "放",
        targetPinyin = "fàng",
        correctAnswer = "fang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "放"
    ),
    Exercise(
        id = "u35_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下个周末 我们要 搬家到离 公司 更近的 小区",
        targetPinyin = "Xiàgèzhōumò wǒmenyào bānjiādàolí gōngsī gèngjìnde xiǎoqū",
        targetTranslation = "Akhir pekan depan kami pindah rumah ke kompleks yang lebih dekat kantor.",
        options = listOf(
            "Akhir pekan depan kami pindah rumah ke kompleks yang lebih dekat kantor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan depan kami pindah rumah ke kompleks yang lebih dekat kantor.",
        audioToSpeak = "下个周末我们要搬家到离公司更近的小区。"
    ),
    Exercise(
        id = "u35_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 刚买的 鲜花 放在 客厅 窗台上",
        targetPinyin = "Qǐngbǎ gāngmǎide xiānhuā fàngzài kètīng chuāngtáishàng",
        targetTranslation = "Tolong taruh bunga segar yang baru dibeli di ambang jendela ruang tamu.",
        options = listOf(
            "Tolong taruh bunga segar yang baru dibeli di ambang jendela ruang tamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong taruh bunga segar yang baru dibeli di ambang jendela ruang tamu.",
        audioToSpeak = "请把刚买的鲜花放在客厅窗台上。"
    ),
    Exercise(
        id = "u35_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下个周末 我们要 搬家到离 公司 更近的 小区",
        targetPinyin = "Xiàgèzhōumò wǒmenyào bānjiādàolí gōngsī gèngjìnde xiǎoqū",
        targetTranslation = "Akhir pekan depan kami pindah rumah ke kompleks yang lebih dekat kantor.",
        sentenceWithBlank = "Akhir pekan depan kami ________ ke kompleks yang lebih dekat kantor.",
        options = listOf("ruangan", "kamar mandi", "rumah", "pindah rumah"),
        correctAnswer = "pindah rumah",
        audioToSpeak = "下个周末我们要搬家到离公司更近的小区。"
    ),
    Exercise(
        id = "u35_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan depan kami pindah rumah ke kompleks yang lebih dekat kantor.",
        targetHanzi = "下个周末 我们要 搬家到离 公司 更近的 小区",
        targetPinyin = "Xiàgèzhōumò wǒmenyào bānjiādàolí gōngsī gèngjìnde xiǎoqū",
        wordChips = listOf("搬家到离:bānjiādàolí", "我们要:wǒmenyào", "小区:xiǎoqū", "公司:gōngsī", "更近的:gèngjìnde", "下个周末:Xiàgèzhōumò"),
        correctAnswer = "下个周末,我们要,搬家到离,公司,更近的,小区",
        illustrationRes = 0,
        audioToSpeak = "下个周末我们要搬家到离公司更近的小区。"
    ),
    Exercise(
        id = "u35_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong taruh bunga segar yang baru dibeli di ambang jendela ruang tamu.",
        targetHanzi = "请把 刚买的 鲜花 放在 客厅 窗台上",
        targetPinyin = "Qǐngbǎ gāngmǎide xiānhuā fàngzài kètīng chuāngtáishàng",
        wordChips = listOf("客厅:kètīng", "刚买的:gāngmǎide", "鲜花:xiānhuā", "放在:fàngzài", "窗台上:chuāngtáishàng", "请把:Qǐngbǎ"),
        correctAnswer = "请把,刚买的,鲜花,放在,客厅,窗台上",
        audioToSpeak = "请把刚买的鲜花放在客厅窗台上。"
    )
)
