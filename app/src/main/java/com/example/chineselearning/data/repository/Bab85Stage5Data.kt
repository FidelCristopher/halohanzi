package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage5Part1Exercises = listOf(
    Exercise(
        id = "u85_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "农村非常安静。",
        targetPinyin = "Nóngcūn fēicháng ānjìng.",
        targetTranslation = "Pedesaan sangat tenang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("农村:Nóngcūn", "安静。:ānjìng.", "非常:fēicháng"),
        correctAnswer = "农村,非常,安静。",
        audioToSpeak = "农村非常安静。"
    ),
    Exercise(
        id = "u85_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请看这张图。",
        targetPinyin = "Qǐng kàn zhèzhāng tú.",
        targetTranslation = "Silakan lihat gambar ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看:kàn", "图。:tú.", "请:Qǐng", "这张:zhèzhāng"),
        correctAnswer = "请,看,这张,图。",
        audioToSpeak = "请看这张图。"
    ),
    Exercise(
        id = "u85_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "农村非常安静。",
        targetPinyin = "Nóngcūn fēicháng ānjìng.",
        targetTranslation = "Pedesaan sangat tenang.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("农村:Nóngcūn", "安静。:ānjìng.", "非常:fēicháng", "看:kàn"),
        correctAnswer = "农村,安静。",
        audioToSpeak = "农村非常安静。"
    ),
    Exercise(
        id = "u85_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请看这张图。",
        targetPinyin = "Qǐng kàn zhèzhāng tú.",
        targetTranslation = "Silakan lihat gambar ini.",
        sentenceWithBlank = "____ 看 这张 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "图。:tú.", "看:kàn", "这张:zhèzhāng"),
        correctAnswer = "请,图。",
        audioToSpeak = "请看这张图。"
    ),
    Exercise(
        id = "u85_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农村",
        targetPinyin = "nóngcūn",
        targetTranslation = "Pedesaan",
        correctAnswer = "Pedesaan",
        audioToSpeak = "农村",
        pictureOptions = listOf(
            PictureOption("u85_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u85_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u85_s5_p1_opt1_1", "Pedesaan", "", R.drawable.art_fam_home, true),
            PictureOption("u85_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u85_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图",
        targetPinyin = "tú",
        targetTranslation = "Peta / gambar",
        correctAnswer = "Peta / gambar",
        audioToSpeak = "图",
        pictureOptions = listOf(
            PictureOption("u85_s5_p1_opt2_1", "Peta / gambar", "", R.drawable.art_digi_camera, true),
            PictureOption("u85_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u85_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u85_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u85_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s5_p1_m3_1", "农村", "nóngcūn", "Pedesaan"),
            MatchPairItem("u85_s5_p1_m3_2", "图", "tú", "Peta / gambar")
        )
    ),

    Exercise(
        id = "u85_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pedesaan",
        sentenceWithBlank = "农村 (________)",
        targetHanzi = "农村",
        targetPinyin = "nóngcūn",
        correctAnswer = "nongcun",
        keyboardKeys = listOf("n", "o", "g", "c", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "农村"
    ),

    Exercise(
        id = "u85_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peta / gambar",
        sentenceWithBlank = "图 (________)",
        targetHanzi = "图",
        targetPinyin = "tú",
        correctAnswer = "tu",
        keyboardKeys = listOf("t", "u", "a", "e", "i", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "图"
    ),

    Exercise(
        id = "u85_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农村 非常 安静。",
        targetPinyin = "Nóngcūn fēicháng ānjìng.",
        targetTranslation = "Pedesaan sangat tenang.",
        correctAnswer = "Pedesaan sangat tenang.",
        audioToSpeak = "农村非常安静。",
        options = listOf(
            "Pedesaan sangat tenang.",
            "Pemandangan provinsi ini sangat mempesona.",
            "Samudra sangat luas.",
            "Di dalam hutan ada banyak pohon."
        )
    ),

    Exercise(
        id = "u85_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 看 这张 图。",
        targetPinyin = "Qǐng kàn zhèzhāng tú.",
        targetTranslation = "Silakan lihat gambar ini.",
        correctAnswer = "Silakan lihat gambar ini.",
        illustrationRes = 0,
        audioToSpeak = "请看这张图。",
        options = listOf(
            "Silakan lihat gambar ini.",
            "Kakek dan nenek selalu tinggal di pedesaan.",
            "Gambar di buku ini digambar dengan sangat jelas.",
            "Di seberang sekolah adalah taman."
        )
    ),

    Exercise(
        id = "u85_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pedesaan sangat tenang.",
        targetHanzi = "农村 非常 安静。",
        targetPinyin = "Nóngcūn fēicháng ānjìng.",
        wordChips = listOf("农村:Nóngcūn", "安静。:ānjìng.", "非常:fēicháng"),
        correctAnswer = "农村,非常,安静。",
        illustrationRes = 0,
        audioToSpeak = "农村非常安静。"
    ),

    Exercise(
        id = "u85_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan lihat gambar ini.",
        targetHanzi = "请 看 这张 图。",
        targetPinyin = "Qǐng kàn zhèzhāng tú.",
        wordChips = listOf("看:kàn", "图。:tú.", "请:Qǐng", "这张:zhèzhāng"),
        correctAnswer = "请,看,这张,图。",
        audioToSpeak = "请看这张图。"
    )
)

val bab85Stage5Part2Exercises = listOf(
    Exercise(
        id = "u85_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图",
        targetPinyin = "tú",
        targetTranslation = "Peta / gambar",
        correctAnswer = "Peta / gambar",
        audioToSpeak = "图",
        pictureOptions = listOf(
            PictureOption("u85_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u85_s5_p2_opt1_1", "Peta / gambar", "", R.drawable.art_digi_camera, true),
            PictureOption("u85_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u85_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u85_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农村",
        targetPinyin = "nóngcūn",
        targetTranslation = "Pedesaan",
        correctAnswer = "Pedesaan",
        audioToSpeak = "农村",
        pictureOptions = listOf(
            PictureOption("u85_s5_p2_q2_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u85_s5_p2_q2_pc1_opt1", "Pedesaan", "", R.drawable.art_fam_home, true),
            PictureOption("u85_s5_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u85_s5_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u85_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s5_p2_m2_1", "农村", "nóngcūn", "Pedesaan"),
            MatchPairItem("u85_s5_p2_m2_2", "图", "tú", "Peta / gambar")
        )
    ),

    Exercise(
        id = "u85_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peta / gambar",
        sentenceWithBlank = "图 (________)",
        targetHanzi = "图",
        targetPinyin = "tú",
        correctAnswer = "tu",
        keyboardKeys = listOf("t", "u", "a", "e", "i", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "图"
    ),

    Exercise(
        id = "u85_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 奶奶 一直 住 在 农村。",
        targetPinyin = "Yéye nǎinai yìzhí zhù zài nóngcūn.",
        targetTranslation = "Kakek dan nenek selalu tinggal di pedesaan.",
        correctAnswer = "Kakek dan nenek selalu tinggal di pedesaan.",
        audioToSpeak = "爷爷奶奶一直住在农村。",
        options = listOf(
            "Kakek dan nenek selalu tinggal di pedesaan.",
            "Samudra sangat luas.",
            "Di dalam hutan ada banyak pohon.",
            "Air sungai besar ini sangat jernih."
        )
    ),

    Exercise(
        id = "u85_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "书上 这张 图 画得 很 清楚。",
        targetPinyin = "Shūshang zhèzhāng tú huàde hěn qīngchu.",
        targetTranslation = "Gambar di buku ini digambar dengan sangat jelas.",
        correctAnswer = "Gambar di buku ini digambar dengan sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "书上这张图画得很清楚。",
        options = listOf(
            "Gambar di buku ini digambar dengan sangat jelas.",
            "Kakek dan nenek selalu tinggal di pedesaan.",
            "Di seberang sekolah adalah taman.",
            "Harap perhatikan kendaraan di depan."
        )
    ),

    Exercise(
        id = "u85_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek dan nenek selalu tinggal di pedesaan.",
        targetHanzi = "爷爷 奶奶 一直 住 在 农村。",
        targetPinyin = "Yéye nǎinai yìzhí zhù zài nóngcūn.",
        wordChips = listOf("爷爷:Yéye", "一直:yìzhí", "住:zhù", "奶奶:nǎinai", "农村。:nóngcūn.", "在:zài"),
        correctAnswer = "爷爷,奶奶,一直,住,在,农村。",
        illustrationRes = 0,
        audioToSpeak = "爷爷奶奶一直住在农村。"
    ),

    Exercise(
        id = "u85_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gambar di buku ini digambar dengan sangat jelas.",
        targetHanzi = "书上 这张 图 画得 很 清楚。",
        targetPinyin = "Shūshang zhèzhāng tú huàde hěn qīngchu.",
        wordChips = listOf("很:hěn", "画得:huàde", "书上:Shūshang", "清楚。:qīngchu.", "这张:zhèzhāng", "图:tú"),
        correctAnswer = "书上,这张,图,画得,很,清楚。",
        audioToSpeak = "书上这张图画得很清楚。"
    )
)
