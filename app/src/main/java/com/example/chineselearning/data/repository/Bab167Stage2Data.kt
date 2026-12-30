package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage2Part1Exercises = listOf(
    Exercise(
        id = "u167_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "路上车辆很多。",
        targetPinyin = "Lùshang chēliàng hěn duō.",
        targetTranslation = "Di jalan kendaraannya sangat banyak.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "车辆:chēliàng", "路上:Lùshang", "多。:duō."),
        correctAnswer = "路上,车辆,很,多。",
        audioToSpeak = "路上车辆很多。"
    ),
    Exercise(
        id = "u167_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他会驾驶汽车。",
        targetPinyin = "Tā huì jiàshǐ qìchē.",
        targetTranslation = "Dia bisa mengemudi mobil.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("会:huì", "他:Tā", "汽车。:qìchē.", "驾驶:jiàshǐ"),
        correctAnswer = "他,会,驾驶,汽车。",
        audioToSpeak = "他会驾驶汽车。"
    ),
    Exercise(
        id = "u167_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "路上车辆很多。",
        targetPinyin = "Lùshang chēliàng hěn duō.",
        targetTranslation = "Di jalan kendaraannya sangat banyak.",
        sentenceWithBlank = "____ 车辆 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("路上:Lùshang", "多。:duō.", "很:hěn", "车辆:chēliàng"),
        correctAnswer = "路上,多。",
        audioToSpeak = "路上车辆很多。"
    ),
    Exercise(
        id = "u167_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他会驾驶汽车。",
        targetPinyin = "Tā huì jiàshǐ qìchē.",
        targetTranslation = "Dia bisa mengemudi mobil.",
        sentenceWithBlank = "____ 会 驾驶 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "汽车。:qìchē.", "会:huì", "驾驶:jiàshǐ"),
        correctAnswer = "他,汽车。",
        audioToSpeak = "他会驾驶汽车。"
    ),
    Exercise(
        id = "u167_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车辆",
        targetPinyin = "chēliàng",
        targetTranslation = "Kendaraan",
        correctAnswer = "Kendaraan",
        audioToSpeak = "车辆",
        pictureOptions = listOf(
            PictureOption("u167_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u167_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u167_s2_p1_opt1_1", "Kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u167_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车主",
        targetPinyin = "chēzhǔ",
        targetTranslation = "Pemilik kendaraan",
        correctAnswer = "Pemilik kendaraan",
        audioToSpeak = "车主",
        pictureOptions = listOf(
            PictureOption("u167_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u167_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u167_s2_p1_opt2_1", "Pemilik kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u167_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "驾驶",
        targetPinyin = "jiàshǐ",
        targetTranslation = "Mengemudi",
        correctAnswer = "Mengemudi",
        audioToSpeak = "驾驶",
        pictureOptions = listOf(
            PictureOption("u167_s2_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u167_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u167_s2_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u167_s2_p1_q3_pc1_opt4", "Mengemudi", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u167_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s2_p1_m3_1", "车辆", "chēliàng", "Kendaraan"),
            MatchPairItem("u167_s2_p1_m3_2", "车主", "chēzhǔ", "Pemilik kendaraan"),
            MatchPairItem("u167_s2_p1_m3_3", "驾驶", "jiàshǐ", "Mengemudi")
        )
    ),

    Exercise(
        id = "u167_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kendaraan",
        sentenceWithBlank = "车辆 (________)",
        targetHanzi = "车辆",
        targetPinyin = "chēliàng",
        correctAnswer = "cheliang",
        keyboardKeys = listOf("c", "h", "e", "l", "i", "a", "n", "g", "o", "u", "s", "t"),
        audioToSpeak = "车辆"
    ),

    Exercise(
        id = "u167_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemilik kendaraan",
        sentenceWithBlank = "车主 (________)",
        targetHanzi = "车主",
        targetPinyin = "chēzhǔ",
        correctAnswer = "chezhu",
        keyboardKeys = listOf("c", "h", "e", "z", "u", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "车主"
    ),

    Exercise(
        id = "u167_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路上 车辆 很 多。",
        targetPinyin = "Lùshang chēliàng hěn duō.",
        targetTranslation = "Di jalan kendaraannya sangat banyak.",
        correctAnswer = "Di jalan kendaraannya sangat banyak.",
        audioToSpeak = "路上车辆很多。",
        options = listOf(
            "Di jalan kendaraannya sangat banyak.",
            "Dimohon pemilik kendaraan ini datang kemari.",
            "Ayah sangat berhati-hati saat mengemudi.",
            "Kereta api akan segera berangkat."
        )
    ),

    Exercise(
        id = "u167_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 会 驾驶 汽车。",
        targetPinyin = "Tā huì jiàshǐ qìchē.",
        targetTranslation = "Dia bisa mengemudi mobil.",
        correctAnswer = "Dia bisa mengemudi mobil.",
        illustrationRes = 0,
        audioToSpeak = "他会驾驶汽车。",
        options = listOf(
            "Dia bisa mengemudi mobil.",
            "Di sini telah dibangun rel kereta api.",
            "Mobil melaju perlahan di jalan raya.",
            "Kereta api ini melaju sangat cepat."
        )
    ),

    Exercise(
        id = "u167_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di jalan kendaraannya sangat banyak.",
        targetHanzi = "路上 车辆 很 多。",
        targetPinyin = "Lùshang chēliàng hěn duō.",
        wordChips = listOf("很:hěn", "车辆:chēliàng", "路上:Lùshang", "多。:duō."),
        correctAnswer = "路上,车辆,很,多。",
        illustrationRes = 0,
        audioToSpeak = "路上车辆很多。"
    ),

    Exercise(
        id = "u167_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bisa mengemudi mobil.",
        targetHanzi = "他 会 驾驶 汽车。",
        targetPinyin = "Tā huì jiàshǐ qìchē.",
        wordChips = listOf("会:huì", "他:Tā", "汽车。:qìchē.", "驾驶:jiàshǐ"),
        correctAnswer = "他,会,驾驶,汽车。",
        audioToSpeak = "他会驾驶汽车。"
    )
)

val bab167Stage2Part2Exercises = listOf(
    Exercise(
        id = "u167_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车主",
        targetPinyin = "chēzhǔ",
        targetTranslation = "Pemilik kendaraan",
        correctAnswer = "Pemilik kendaraan",
        audioToSpeak = "车主",
        pictureOptions = listOf(
            PictureOption("u167_s2_p2_opt1_1", "Pemilik kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u167_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u167_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u167_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "驾驶",
        targetPinyin = "jiàshǐ",
        targetTranslation = "Mengemudi",
        correctAnswer = "Mengemudi",
        audioToSpeak = "驾驶",
        pictureOptions = listOf(
            PictureOption("u167_s2_p2_opt2_1", "Mengemudi", "", R.drawable.art_med_healthy, true),
            PictureOption("u167_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u167_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u167_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u167_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车辆",
        targetPinyin = "chēliàng",
        targetTranslation = "Kendaraan",
        correctAnswer = "Kendaraan",
        audioToSpeak = "车辆",
        pictureOptions = listOf(
            PictureOption("u167_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u167_s2_p2_q3_pc1_opt3", "Kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u167_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u167_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s2_p2_m3_1", "车辆", "chēliàng", "Kendaraan"),
            MatchPairItem("u167_s2_p2_m3_2", "车主", "chēzhǔ", "Pemilik kendaraan"),
            MatchPairItem("u167_s2_p2_m3_3", "驾驶", "jiàshǐ", "Mengemudi")
        )
    ),

    Exercise(
        id = "u167_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemilik kendaraan",
        sentenceWithBlank = "车主 (________)",
        targetHanzi = "车主",
        targetPinyin = "chēzhǔ",
        correctAnswer = "chezhu",
        keyboardKeys = listOf("c", "h", "e", "z", "u", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "车主"
    ),

    Exercise(
        id = "u167_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengemudi",
        sentenceWithBlank = "驾驶 (________)",
        targetHanzi = "驾驶",
        targetPinyin = "jiàshǐ",
        correctAnswer = "jiashi",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "驾驶"
    ),

    Exercise(
        id = "u167_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 这辆 车 的 车主 过来。",
        targetPinyin = "Qǐng zhèliàng chē de chēzhǔ guòlái.",
        targetTranslation = "Dimohon pemilik kendaraan ini datang kemari.",
        correctAnswer = "Dimohon pemilik kendaraan ini datang kemari.",
        audioToSpeak = "请这辆车的车主过来。",
        options = listOf(
            "Dimohon pemilik kendaraan ini datang kemari.",
            "Ayah sangat berhati-hati saat mengemudi.",
            "Kereta api akan segera berangkat.",
            "Di sini telah dibangun rel kereta api."
        )
    ),

    Exercise(
        id = "u167_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 驾驶 的 时候 很 小心。",
        targetPinyin = "Bàba jiàshǐ de shíhou hěn xiǎoxīn.",
        targetTranslation = "Ayah sangat berhati-hati saat mengemudi.",
        correctAnswer = "Ayah sangat berhati-hati saat mengemudi.",
        illustrationRes = 0,
        audioToSpeak = "爸爸驾驶的时候很小心。",
        options = listOf(
            "Ayah sangat berhati-hati saat mengemudi.",
            "Mobil melaju perlahan di jalan raya.",
            "Kereta api ini melaju sangat cepat.",
            "Kakak laki-laki adalah seorang pilot."
        )
    ),

    Exercise(
        id = "u167_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dimohon pemilik kendaraan ini datang kemari.",
        targetHanzi = "请 这辆 车 的 车主 过来。",
        targetPinyin = "Qǐng zhèliàng chē de chēzhǔ guòlái.",
        wordChips = listOf("的:de", "过来。:guòlái.", "这辆:zhèliàng", "车:chē", "车主:chēzhǔ", "请:Qǐng"),
        correctAnswer = "请,这辆,车,的,车主,过来。",
        illustrationRes = 0,
        audioToSpeak = "请这辆车的车主过来。"
    ),

    Exercise(
        id = "u167_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah sangat berhati-hati saat mengemudi.",
        targetHanzi = "爸爸 驾驶 的 时候 很 小心。",
        targetPinyin = "Bàba jiàshǐ de shíhou hěn xiǎoxīn.",
        wordChips = listOf("驾驶:jiàshǐ", "时候:shíhou", "的:de", "很:hěn", "爸爸:Bàba", "小心。:xiǎoxīn."),
        correctAnswer = "爸爸,驾驶,的,时候,很,小心。",
        audioToSpeak = "爸爸驾驶的时候很小心。"
    )
)
