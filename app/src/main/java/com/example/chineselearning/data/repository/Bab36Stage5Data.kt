package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 36 - Stage 5: Taman Kota, Rumput & Padang Rumput
 * Kosakata: 公园 (gōngyuán), 草 (cǎo), 草地 (cǎodì)
 */

val bab36Stage5Part1Exercises = listOf(
    Exercise(
        id = "u36_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末去公园散散步",
        targetPinyin = "Zhōumò qù gōngyuán sànsanbù",
        targetTranslation = "Akhir pekan jalan santai di taman kota.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("周末:Zhōumò", "散散步:sànsanbù", "去:qù", "公园:gōngyuán"),
        correctAnswer = "周末,去,公园,散散步",
        audioToSpeak = "周末去公园散散步。"
    ),
    Exercise(
        id = "u36_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "绿油油的草地真舒服",
        targetPinyin = "Lǜyóuyóu de cǎodì zhēn shūfu",
        targetTranslation = "Padang rumput hijau ini sungguh nyaman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "舒服:shūfu", "的:de", "绿油油:Lǜyóuyóu", "草地:cǎodì"),
        correctAnswer = "绿油油,的,草地,真,舒服",
        audioToSpeak = "绿油油的草地真舒服。"
    ),
    Exercise(
        id = "u36_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末去公园散散步",
        targetPinyin = "Zhōumò qù gōngyuán sànsanbù",
        targetTranslation = "Akhir pekan jalan santai di taman kota.",
        sentenceWithBlank = "____ 去 公园 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "散散步:sànsanbù", "去:qù", "公园:gōngyuán"),
        correctAnswer = "周末,散散步",
        audioToSpeak = "周末去公园散散步。"
    ),
    Exercise(
        id = "u36_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "绿油油的草地真舒服",
        targetPinyin = "Lǜyóuyóu de cǎodì zhēn shūfu",
        targetTranslation = "Padang rumput hijau ini sungguh nyaman.",
        sentenceWithBlank = "____ 的 草地 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("绿油油:Lǜyóuyóu", "舒服:shūfu", "真:zhēn", "的:de"),
        correctAnswer = "绿油油,舒服",
        audioToSpeak = "绿油油的草地真舒服。"
    ),
    Exercise(
        id = "u36_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公园",
        targetPinyin = "gōngyuán",
        targetTranslation = "taman kota",
        correctAnswer = "taman kota",
        audioToSpeak = "公园",
        pictureOptions = listOf(
            PictureOption("u36_s5_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u36_s5_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u36_s5_p1_p1_1", "taman kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u36_s5_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u36_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草",
        targetPinyin = "cǎo",
        targetTranslation = "rumput",
        correctAnswer = "rumput",
        audioToSpeak = "草",
        pictureOptions = listOf(
            PictureOption("u36_s5_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u36_s5_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s5_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u36_s5_p1_p2_1", "rumput", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u36_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s5_p1_q3_pc1_opt2", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s5_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u36_s5_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u36_s5_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u36_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s5_p1_q3_pc2_opt1", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s5_p1_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u36_s5_p1_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u36_s5_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u36_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p1_q3_1", "公园", "gōngyuán", "taman kota"),
            MatchPairItem("u36_s5_p1_q3_2", "草", "cǎo", "rumput"),
            MatchPairItem("u36_s5_p1_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s5_p1_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman kota",
        sentenceWithBlank = "公园 (________)",
        targetHanzi = "公园",
        targetPinyin = "gōngyuán",
        correctAnswer = "gongyuan",
        keyboardKeys = listOf("g", "o", "n", "y", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "公园"
    ),
    Exercise(
        id = "u36_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumput",
        sentenceWithBlank = "草 (________)",
        targetHanzi = "草",
        targetPinyin = "cǎo",
        correctAnswer = "cao",
        keyboardKeys = listOf("c", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "草"
    ),
    Exercise(
        id = "u36_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 去 公园 散散步",
        targetPinyin = "Zhōumò qù gōngyuán sànsanbù",
        targetTranslation = "Akhir pekan jalan santai di taman kota.",
        options = listOf(
            "Akhir pekan jalan santai di taman kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan jalan santai di taman kota.",
        audioToSpeak = "周末去公园散散步。"
    ),
    Exercise(
        id = "u36_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿油油 的 草地 真 舒服",
        targetPinyin = "Lǜyóuyóu de cǎodì zhēn shūfu",
        targetTranslation = "Padang rumput hijau ini sungguh nyaman.",
        options = listOf(
            "Padang rumput hijau ini sungguh nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Padang rumput hijau ini sungguh nyaman.",
        audioToSpeak = "绿油油的草地真舒服。"
    ),
    Exercise(
        id = "u36_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 去 公园 散散步",
        targetPinyin = "Zhōumò qù gōngyuán sànsanbù",
        targetTranslation = "Akhir pekan jalan santai di taman kota.",
        sentenceWithBlank = "Akhir pekan jalan santai di ________.",
        options = listOf("di sekitar", "tangga", "kompleks perumahan", "taman kota"),
        correctAnswer = "taman kota",
        audioToSpeak = "周末去公园散散步。"
    ),
    Exercise(
        id = "u36_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan jalan santai di taman kota.",
        targetHanzi = "周末 去 公园 散散步",
        targetPinyin = "Zhōumò qù gōngyuán sànsanbù",
        wordChips = listOf("周末:Zhōumò", "散散步:sànsanbù", "去:qù", "公园:gōngyuán"),
        correctAnswer = "周末,去,公园,散散步",
        illustrationRes = 0,
        audioToSpeak = "周末去公园散散步。"
    ),
    Exercise(
        id = "u36_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Padang rumput hijau ini sungguh nyaman.",
        targetHanzi = "绿油油 的 草地 真 舒服",
        targetPinyin = "Lǜyóuyóu de cǎodì zhēn shūfu",
        wordChips = listOf("真:zhēn", "舒服:shūfu", "的:de", "绿油油:Lǜyóuyóu", "草地:cǎodì"),
        correctAnswer = "绿油油,的,草地,真,舒服",
        audioToSpeak = "绿油油的草地真舒服。"
    )
)

val bab36Stage5Part2Exercises = listOf(
    Exercise(
        id = "u36_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草",
        targetPinyin = "cǎo",
        targetTranslation = "rumput",
        correctAnswer = "rumput",
        audioToSpeak = "草",
        pictureOptions = listOf(
            PictureOption("u36_s5_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u36_s5_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s5_p2_p1_1", "rumput", "", R.drawable.art_city_village, true),
            PictureOption("u36_s5_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u36_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草地",
        targetPinyin = "cǎodì",
        targetTranslation = "padang rumput",
        correctAnswer = "padang rumput",
        audioToSpeak = "草地",
        pictureOptions = listOf(
            PictureOption("u36_s5_p2_p2_1", "padang rumput", "", R.drawable.art_city_village, true),
            PictureOption("u36_s5_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u36_s5_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u36_s5_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u36_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s5_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u36_s5_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u36_s5_p2_q3_pc1_opt4", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s5_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u36_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s5_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u36_s5_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u36_s5_p2_q3_pc2_opt1", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s5_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u36_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p2_q3_1", "草", "cǎo", "rumput"),
            MatchPairItem("u36_s5_p2_q3_2", "草地", "cǎodì", "padang rumput"),
            MatchPairItem("u36_s5_p2_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s5_p2_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumput",
        sentenceWithBlank = "草 (________)",
        targetHanzi = "草",
        targetPinyin = "cǎo",
        correctAnswer = "cao",
        keyboardKeys = listOf("c", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "草"
    ),
    Exercise(
        id = "u36_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padang rumput",
        sentenceWithBlank = "草地 (________)",
        targetHanzi = "草地",
        targetPinyin = "cǎodì",
        correctAnswer = "caodi",
        keyboardKeys = listOf("c", "a", "o", "d", "i", "e", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "草地"
    ),
    Exercise(
        id = "u36_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晴天时 很多 家庭在 公园草地 上铺垫子 野餐",
        targetPinyin = "Qíngtiānshí hěnduō jiātíngzài gōngyuáncǎodì shàngpūdiànzi yěcān",
        targetTranslation = "Saat cerah banyak keluarga menggelar tikar piknik di rumput taman.",
        options = listOf(
            "Saat cerah banyak keluarga menggelar tikar piknik di rumput taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat cerah banyak keluarga menggelar tikar piknik di rumput taman.",
        audioToSpeak = "晴天时很多家庭在公园草地上铺垫子野餐。"
    ),
    Exercise(
        id = "u36_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨后小草 显得格外 翠绿 空气也 特别 清新",
        targetPinyin = "Yǔhòuxiǎocǎo xiǎndegéwài cuìlǜ kōngqìyě tèbié qīngxīn",
        targetTranslation = "Setelah hujan rumput tampak sangat hijau dan udara terasa segar.",
        options = listOf(
            "Setelah hujan rumput tampak sangat hijau dan udara terasa segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah hujan rumput tampak sangat hijau dan udara terasa segar.",
        audioToSpeak = "雨后小草显得格外翠绿空气也特别清新。"
    ),
    Exercise(
        id = "u36_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晴天时 很多 家庭在 公园草地 上铺垫子 野餐",
        targetPinyin = "Qíngtiānshí hěnduō jiātíngzài gōngyuáncǎodì shàngpūdiànzi yěcān",
        targetTranslation = "Saat cerah banyak keluarga menggelar tikar piknik di rumput taman.",
        sentenceWithBlank = "Saat cerah banyak keluarga menggelar tikar piknik di ________ taman.",
        options = listOf("tangga", "kompleks perumahan", "di sekitar", "rumput"),
        correctAnswer = "rumput",
        audioToSpeak = "晴天时很多家庭在公园草地上铺垫子野餐。"
    ),
    Exercise(
        id = "u36_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat cerah banyak keluarga menggelar tikar piknik di rumput taman.",
        targetHanzi = "晴天时 很多 家庭在 公园草地 上铺垫子 野餐",
        targetPinyin = "Qíngtiānshí hěnduō jiātíngzài gōngyuáncǎodì shàngpūdiànzi yěcān",
        wordChips = listOf("家庭在:jiātíngzài", "晴天时:Qíngtiānshí", "野餐:yěcān", "公园草地:gōngyuáncǎodì", "很多:hěnduō", "上铺垫子:shàngpūdiànzi"),
        correctAnswer = "晴天时,很多,家庭在,公园草地,上铺垫子,野餐",
        illustrationRes = 0,
        audioToSpeak = "晴天时很多家庭在公园草地上铺垫子野餐。"
    ),
    Exercise(
        id = "u36_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah hujan rumput tampak sangat hijau dan udara terasa segar.",
        targetHanzi = "雨后小草 显得格外 翠绿 空气也 特别 清新",
        targetPinyin = "Yǔhòuxiǎocǎo xiǎndegéwài cuìlǜ kōngqìyě tèbié qīngxīn",
        wordChips = listOf("空气也:kōngqìyě", "清新:qīngxīn", "雨后小草:Yǔhòuxiǎocǎo", "特别:tèbié", "显得格外:xiǎndegéwài", "翠绿:cuìlǜ"),
        correctAnswer = "雨后小草,显得格外,翠绿,空气也,特别,清新",
        audioToSpeak = "雨后小草显得格外翠绿空气也特别清新。"
    )
)
