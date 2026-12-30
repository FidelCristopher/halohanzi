package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 6: Ini Semua & Itu Semua
 * Kosakata: 这些 (zhèxiē), 那些 (nàxiē)
 */

val bab16Stage6Part1Exercises = listOf(
    Exercise(
        id = "u16_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这些水果很新鲜",
        targetPinyin = "Zhèxiē shuǐguǒ hěn xīnxiān",
        targetTranslation = "Buah-buahan ini semua sangat segar.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "水果:shuǐguǒ", "这些:Zhèxiē", "新鲜:xīnxiān"),
        correctAnswer = "这些,水果,很,新鲜",
        audioToSpeak = "这些水果很新鲜。"
    ),
    Exercise(
        id = "u16_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那些书都是我的",
        targetPinyin = "Nàxiē shūdōu shì wǒ de",
        targetTranslation = "Buku-buku itu semua milik saya.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("那些:Nàxiē", "的:de", "我:wǒ", "书都:shūdōu", "是:shì"),
        correctAnswer = "那些,书都,是,我,的",
        audioToSpeak = "那些书都是我的。"
    ),
    Exercise(
        id = "u16_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这些水果很新鲜",
        targetPinyin = "Zhèxiē shuǐguǒ hěn xīnxiān",
        targetTranslation = "Buah-buahan ini semua sangat segar.",
        sentenceWithBlank = "____ 水果 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这些:Zhèxiē", "新鲜:xīnxiān", "很:hěn", "水果:shuǐguǒ"),
        correctAnswer = "这些,新鲜",
        audioToSpeak = "这些水果很新鲜。"
    ),
    Exercise(
        id = "u16_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那些书都是我的",
        targetPinyin = "Nàxiē shūdōu shì wǒ de",
        targetTranslation = "Buku-buku itu semua milik saya.",
        sentenceWithBlank = "____ 书都 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那些:Nàxiē", "的:de", "我:wǒ", "书都:shūdōu"),
        correctAnswer = "那些,的",
        audioToSpeak = "那些书都是我的。"
    ),
    Exercise(
        id = "u16_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这些",
        targetPinyin = "zhèxiē",
        targetTranslation = "ini semua",
        correctAnswer = "ini semua",
        audioToSpeak = "这些",
        pictureOptions = listOf(
            PictureOption("u16_s6_p1_p1_1", "ini semua", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u16_s6_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u16_s6_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u16_s6_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u16_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那些",
        targetPinyin = "nàxiē",
        targetTranslation = "itu semua",
        correctAnswer = "itu semua",
        audioToSpeak = "那些",
        pictureOptions = listOf(
            PictureOption("u16_s6_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u16_s6_p1_p2_1", "itu semua", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u16_s6_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u16_s6_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u16_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s6_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u16_s6_p1_q3_pc1_opt1", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s6_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u16_s6_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u16_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s6_p1_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u16_s6_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u16_s6_p1_q3_pc2_opt3", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s6_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u16_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s6_p1_q3_1", "这些", "zhèxiē", "ini semua"),
            MatchPairItem("u16_s6_p1_q3_2", "那些", "nàxiē", "itu semua"),
            MatchPairItem("u16_s6_p1_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s6_p1_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ini semua",
        sentenceWithBlank = "这些 (________)",
        targetHanzi = "这些",
        targetPinyin = "zhèxiē",
        correctAnswer = "zhexie",
        keyboardKeys = listOf("z", "h", "e", "x", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "这些"
    ),
    Exercise(
        id = "u16_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "itu semua",
        sentenceWithBlank = "那些 (________)",
        targetHanzi = "那些",
        targetPinyin = "nàxiē",
        correctAnswer = "naxie",
        keyboardKeys = listOf("n", "a", "x", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "那些"
    ),
    Exercise(
        id = "u16_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 水果 很 新鲜",
        targetPinyin = "Zhèxiē shuǐguǒ hěn xīnxiān",
        targetTranslation = "Buah-buahan ini semua sangat segar.",
        options = listOf(
            "Buah-buahan ini semua sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buah-buahan ini semua sangat segar.",
        audioToSpeak = "这些水果很新鲜。"
    ),
    Exercise(
        id = "u16_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那些 书都 是 我 的",
        targetPinyin = "Nàxiē shūdōu shì wǒ de",
        targetTranslation = "Buku-buku itu semua milik saya.",
        options = listOf(
            "Buku-buku itu semua milik saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku-buku itu semua milik saya.",
        audioToSpeak = "那些书都是我的。"
    ),
    Exercise(
        id = "u16_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这些 水果 很 新鲜",
        targetPinyin = "Zhèxiē shuǐguǒ hěn xīnxiān",
        targetTranslation = "Buah-buahan ini semua sangat segar.",
        sentenceWithBlank = "Buah-buahan ________ sangat segar.",
        options = listOf("ini semua", "berobat", "rumah sakit", "sakit"),
        correctAnswer = "ini semua",
        audioToSpeak = "这些水果很新鲜。"
    ),
    Exercise(
        id = "u16_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buah-buahan ini semua sangat segar.",
        targetHanzi = "这些 水果 很 新鲜",
        targetPinyin = "Zhèxiē shuǐguǒ hěn xīnxiān",
        wordChips = listOf("很:hěn", "水果:shuǐguǒ", "这些:Zhèxiē", "新鲜:xīnxiān"),
        correctAnswer = "这些,水果,很,新鲜",
        illustrationRes = 0,
        audioToSpeak = "这些水果很新鲜。"
    ),
    Exercise(
        id = "u16_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buku-buku itu semua milik saya.",
        targetHanzi = "那些 书都 是 我 的",
        targetPinyin = "Nàxiē shūdōu shì wǒ de",
        wordChips = listOf("那些:Nàxiē", "的:de", "我:wǒ", "书都:shūdōu", "是:shì"),
        correctAnswer = "那些,书都,是,我,的",
        audioToSpeak = "那些书都是我的。"
    )
)

val bab16Stage6Part2Exercises = listOf(
    Exercise(
        id = "u16_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这些",
        targetPinyin = "zhèxiē",
        targetTranslation = "ini semua",
        correctAnswer = "ini semua",
        audioToSpeak = "这些",
        pictureOptions = listOf(
            PictureOption("u16_s6_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u16_s6_p2_p1_1", "ini semua", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u16_s6_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u16_s6_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u16_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那些",
        targetPinyin = "nàxiē",
        targetTranslation = "itu semua",
        correctAnswer = "itu semua",
        audioToSpeak = "那些",
        pictureOptions = listOf(
            PictureOption("u16_s6_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u16_s6_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u16_s6_p2_p2_1", "itu semua", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u16_s6_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u16_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s6_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u16_s6_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u16_s6_p2_q3_pc1_opt3", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s6_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u16_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s6_p2_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u16_s6_p2_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u16_s6_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u16_s6_p2_q3_pc2_opt4", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u16_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s6_p2_q3_1", "这些", "zhèxiē", "ini semua"),
            MatchPairItem("u16_s6_p2_q3_2", "那些", "nàxiē", "itu semua"),
            MatchPairItem("u16_s6_p2_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s6_p2_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ini semua",
        sentenceWithBlank = "这些 (________)",
        targetHanzi = "这些",
        targetPinyin = "zhèxiē",
        correctAnswer = "zhexie",
        keyboardKeys = listOf("z", "h", "e", "x", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "这些"
    ),
    Exercise(
        id = "u16_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "itu semua",
        sentenceWithBlank = "那些 (________)",
        targetHanzi = "那些",
        targetPinyin = "nàxiē",
        correctAnswer = "naxie",
        keyboardKeys = listOf("n", "a", "x", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "那些"
    ),
    Exercise(
        id = "u16_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 照片 是我去 旅游 时拍 的",
        targetPinyin = "Zhèxiē zhàopiàn shìwǒqù lǚyóu shípāi de",
        targetTranslation = "Foto-foto ini saya ambil saat pergi berwisata.",
        options = listOf(
            "Foto-foto ini saya ambil saat pergi berwisata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Foto-foto ini saya ambil saat pergi berwisata.",
        audioToSpeak = "这些照片是我去旅游时拍的。"
    ),
    Exercise(
        id = "u16_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 那些 椅子 搬到 教室 里",
        targetPinyin = "Qǐngbǎ nàxiē yǐzi bāndào jiàoshì lǐ",
        targetTranslation = "Tolong pindahkan kursi-kursi itu ke dalam kelas.",
        options = listOf(
            "Tolong pindahkan kursi-kursi itu ke dalam kelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong pindahkan kursi-kursi itu ke dalam kelas.",
        audioToSpeak = "请把那些椅子搬到教室里。"
    ),
    Exercise(
        id = "u16_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这些 照片 是我去 旅游 时拍 的",
        targetPinyin = "Zhèxiē zhàopiàn shìwǒqù lǚyóu shípāi de",
        targetTranslation = "Foto-foto ini saya ambil saat pergi berwisata.",
        sentenceWithBlank = "Arti dari 「这些」 adalah ________.",
        options = listOf("rumah sakit", "berobat", "sakit", "ini semua"),
        correctAnswer = "ini semua",
        audioToSpeak = "这些照片是我去旅游时拍的。"
    ),
    Exercise(
        id = "u16_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Foto-foto ini saya ambil saat pergi berwisata.",
        targetHanzi = "这些 照片 是我去 旅游 时拍 的",
        targetPinyin = "Zhèxiē zhàopiàn shìwǒqù lǚyóu shípāi de",
        wordChips = listOf("旅游:lǚyóu", "这些:Zhèxiē", "的:de", "照片:zhàopiàn", "是我去:shìwǒqù", "时拍:shípāi"),
        correctAnswer = "这些,照片,是我去,旅游,时拍,的",
        illustrationRes = 0,
        audioToSpeak = "这些照片是我去旅游时拍的。"
    ),
    Exercise(
        id = "u16_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong pindahkan kursi-kursi itu ke dalam kelas.",
        targetHanzi = "请把 那些 椅子 搬到 教室 里",
        targetPinyin = "Qǐngbǎ nàxiē yǐzi bāndào jiàoshì lǐ",
        wordChips = listOf("请把:Qǐngbǎ", "教室:jiàoshì", "椅子:yǐzi", "搬到:bāndào", "里:lǐ", "那些:nàxiē"),
        correctAnswer = "请把,那些,椅子,搬到,教室,里",
        audioToSpeak = "请把那些椅子搬到教室里。"
    )
)
