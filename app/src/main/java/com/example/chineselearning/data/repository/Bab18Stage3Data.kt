package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 18 - Stage 3: Hijau & Celana
 * Kosakata: 绿色 (lǜsè), 裤子 (kùzi)
 */

val bab18Stage3Part1Exercises = listOf(
    Exercise(
        id = "u18_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天到处是绿色",
        targetPinyin = "Chūntiān dàochù shì lǜsè",
        targetTranslation = "Musim semi di mana-mana berwarna hijau.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("春天:Chūntiān", "是:shì", "绿色:lǜsè", "到处:dàochù"),
        correctAnswer = "春天,到处,是,绿色",
        audioToSpeak = "春天到处是绿色。"
    ),
    Exercise(
        id = "u18_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条裤子很舒服",
        targetPinyin = "Zhè tiáo kùzi hěn shūfu",
        targetTranslation = "Celana ini sangat nyaman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "舒服:shūfu", "裤子:kùzi", "这:Zhè", "条:tiáo"),
        correctAnswer = "这,条,裤子,很,舒服",
        audioToSpeak = "这条裤子很舒服。"
    ),
    Exercise(
        id = "u18_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天到处是绿色",
        targetPinyin = "Chūntiān dàochù shì lǜsè",
        targetTranslation = "Musim semi di mana-mana berwarna hijau.",
        sentenceWithBlank = "____ 到处 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "绿色:lǜsè", "是:shì", "到处:dàochù"),
        correctAnswer = "春天,绿色",
        audioToSpeak = "春天到处是绿色。"
    ),
    Exercise(
        id = "u18_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条裤子很舒服",
        targetPinyin = "Zhè tiáo kùzi hěn shūfu",
        targetTranslation = "Celana ini sangat nyaman.",
        sentenceWithBlank = "____ 条 裤子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "舒服:shūfu", "很:hěn", "裤子:kùzi"),
        correctAnswer = "这,舒服",
        audioToSpeak = "这条裤子很舒服。"
    ),
    Exercise(
        id = "u18_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绿色",
        targetPinyin = "lǜsè",
        targetTranslation = "warna hijau",
        correctAnswer = "warna hijau",
        audioToSpeak = "绿色",
        pictureOptions = listOf(
            PictureOption("u18_s3_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u18_s3_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u18_s3_p1_p1_1", "warna hijau", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s3_p1_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u18_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裤子",
        targetPinyin = "kùzi",
        targetTranslation = "celana",
        correctAnswer = "celana",
        audioToSpeak = "裤子",
        pictureOptions = listOf(
            PictureOption("u18_s3_p1_p2_1", "celana", "", R.drawable.art_cloth_pants, true),
            PictureOption("u18_s3_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u18_s3_p1_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u18_s3_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u18_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s3_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u18_s3_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u18_s3_p1_q3_pc1_opt4", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u18_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s3_p1_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u18_s3_p1_q3_pc2_opt3", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s3_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u18_s3_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u18_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s3_p1_q3_1", "绿色", "lǜsè", "warna hijau"),
            MatchPairItem("u18_s3_p1_q3_2", "裤子", "kùzi", "celana"),
            MatchPairItem("u18_s3_p1_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s3_p1_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna hijau",
        sentenceWithBlank = "绿色 (________)",
        targetHanzi = "绿色",
        targetPinyin = "lǜsè",
        correctAnswer = "lvse",
        keyboardKeys = listOf("l", "v", "s", "e", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "绿色"
    ),
    Exercise(
        id = "u18_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celana",
        sentenceWithBlank = "裤子 (________)",
        targetHanzi = "裤子",
        targetPinyin = "kùzi",
        correctAnswer = "kuzi",
        keyboardKeys = listOf("k", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "裤子"
    ),
    Exercise(
        id = "u18_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 到处 是 绿色",
        targetPinyin = "Chūntiān dàochù shì lǜsè",
        targetTranslation = "Musim semi di mana-mana berwarna hijau.",
        options = listOf(
            "Musim semi di mana-mana berwarna hijau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi di mana-mana berwarna hijau.",
        audioToSpeak = "春天到处是绿色。"
    ),
    Exercise(
        id = "u18_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 裤子 很 舒服",
        targetPinyin = "Zhè tiáo kùzi hěn shūfu",
        targetTranslation = "Celana ini sangat nyaman.",
        options = listOf(
            "Celana ini sangat nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Celana ini sangat nyaman.",
        audioToSpeak = "这条裤子很舒服。"
    ),
    Exercise(
        id = "u18_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 到处 是 绿色",
        targetPinyin = "Chūntiān dàochù shì lǜsè",
        targetTranslation = "Musim semi di mana-mana berwarna hijau.",
        sentenceWithBlank = "Musim semi di mana-mana ber________.",
        options = listOf("warna merah", "warna hijau", "warna", "warna putih"),
        correctAnswer = "warna hijau",
        audioToSpeak = "春天到处是绿色。"
    ),
    Exercise(
        id = "u18_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi di mana-mana berwarna hijau.",
        targetHanzi = "春天 到处 是 绿色",
        targetPinyin = "Chūntiān dàochù shì lǜsè",
        wordChips = listOf("春天:Chūntiān", "是:shì", "绿色:lǜsè", "到处:dàochù"),
        correctAnswer = "春天,到处,是,绿色",
        illustrationRes = 0,
        audioToSpeak = "春天到处是绿色。"
    ),
    Exercise(
        id = "u18_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Celana ini sangat nyaman.",
        targetHanzi = "这 条 裤子 很 舒服",
        targetPinyin = "Zhè tiáo kùzi hěn shūfu",
        wordChips = listOf("很:hěn", "舒服:shūfu", "裤子:kùzi", "这:Zhè", "条:tiáo"),
        correctAnswer = "这,条,裤子,很,舒服",
        audioToSpeak = "这条裤子很舒服。"
    )
)

val bab18Stage3Part2Exercises = listOf(
    Exercise(
        id = "u18_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绿色",
        targetPinyin = "lǜsè",
        targetTranslation = "warna hijau",
        correctAnswer = "warna hijau",
        audioToSpeak = "绿色",
        pictureOptions = listOf(
            PictureOption("u18_s3_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u18_s3_p2_p1_1", "warna hijau", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s3_p2_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u18_s3_p2_p1_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u18_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裤子",
        targetPinyin = "kùzi",
        targetTranslation = "celana",
        correctAnswer = "celana",
        audioToSpeak = "裤子",
        pictureOptions = listOf(
            PictureOption("u18_s3_p2_p2_1", "celana", "", R.drawable.art_cloth_pants, true),
            PictureOption("u18_s3_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u18_s3_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u18_s3_p2_p2_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u18_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s3_p2_q3_pc1_opt4", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s3_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u18_s3_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u18_s3_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u18_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s3_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u18_s3_p2_q3_pc2_opt2", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s3_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u18_s3_p2_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u18_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s3_p2_q3_1", "绿色", "lǜsè", "warna hijau"),
            MatchPairItem("u18_s3_p2_q3_2", "裤子", "kùzi", "celana"),
            MatchPairItem("u18_s3_p2_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s3_p2_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna hijau",
        sentenceWithBlank = "绿色 (________)",
        targetHanzi = "绿色",
        targetPinyin = "lǜsè",
        correctAnswer = "lvse",
        keyboardKeys = listOf("l", "v", "s", "e", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "绿色"
    ),
    Exercise(
        id = "u18_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celana",
        sentenceWithBlank = "裤子 (________)",
        targetHanzi = "裤子",
        targetPinyin = "kùzi",
        correctAnswer = "kuzi",
        keyboardKeys = listOf("k", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "裤子"
    ),
    Exercise(
        id = "u18_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多看 绿色 植物 对 眼睛 很好",
        targetPinyin = "Duōkàn lǜsè zhíwù duì yǎnjing hěnhǎo",
        targetTranslation = "Sering melihat tanaman hijau sangat baik bagi mata.",
        options = listOf(
            "Sering melihat tanaman hijau sangat baik bagi mata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sering melihat tanaman hijau sangat baik bagi mata.",
        audioToSpeak = "多看绿色植物对眼睛很好。"
    ),
    Exercise(
        id = "u18_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我想 买一条 宽松 的 运动 裤子",
        targetPinyin = "Wǒxiǎng mǎiyìtiáo kuānsōng de yùndòng kùzi",
        targetTranslation = "Saya ingin membeli sepotong celana olahraga yang longgar.",
        options = listOf(
            "Saya ingin membeli sepotong celana olahraga yang longgar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya ingin membeli sepotong celana olahraga yang longgar.",
        audioToSpeak = "我想买一条宽松的运动裤子。"
    ),
    Exercise(
        id = "u18_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "多看 绿色 植物 对 眼睛 很好",
        targetPinyin = "Duōkàn lǜsè zhíwù duì yǎnjing hěnhǎo",
        targetTranslation = "Sering melihat tanaman hijau sangat baik bagi mata.",
        sentenceWithBlank = "Arti dari 「绿色」 adalah ________.",
        options = listOf("warna putih", "warna merah", "warna hijau", "warna"),
        correctAnswer = "warna hijau",
        audioToSpeak = "多看绿色植物对眼睛很好。"
    ),
    Exercise(
        id = "u18_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sering melihat tanaman hijau sangat baik bagi mata.",
        targetHanzi = "多看 绿色 植物 对 眼睛 很好",
        targetPinyin = "Duōkàn lǜsè zhíwù duì yǎnjing hěnhǎo",
        wordChips = listOf("对:duì", "植物:zhíwù", "多看:Duōkàn", "很好:hěnhǎo", "眼睛:yǎnjing", "绿色:lǜsè"),
        correctAnswer = "多看,绿色,植物,对,眼睛,很好",
        illustrationRes = 0,
        audioToSpeak = "多看绿色植物对眼睛很好。"
    ),
    Exercise(
        id = "u18_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya ingin membeli sepotong celana olahraga yang longgar.",
        targetHanzi = "我想 买一条 宽松 的 运动 裤子",
        targetPinyin = "Wǒxiǎng mǎiyìtiáo kuānsōng de yùndòng kùzi",
        wordChips = listOf("宽松:kuānsōng", "买一条:mǎiyìtiáo", "运动:yùndòng", "我想:Wǒxiǎng", "裤子:kùzi", "的:de"),
        correctAnswer = "我想,买一条,宽松,的,运动,裤子",
        audioToSpeak = "我想买一条宽松的运动裤子。"
    )
)
