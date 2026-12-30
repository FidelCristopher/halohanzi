package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab225Stage3Part1Exercises = listOf(
    Exercise(
        id = "u225_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "苏州的古典园林设计得精巧雅致",
        targetPinyin = "Sūzhōu de gǔdiǎn yuánlín shèjì de jīngqiǎo yǎzhì",
        targetTranslation = "Taman klasik Suzhou dirancang sangat halus dan elegan.",
        dialogueSpeakerText = "这个依山傍水的小村庄非常宁静",
        dialogueSpeakerPinyin = "Zhège yīshānbàngshuǐ de xiǎo cūnzhuāng fēicháng níngjìng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("雅致:yǎzhì", "的:de", "苏州:Sūzhōu", "古典:gǔdiǎn", "得:de", "园林:yuánlín", "精巧:jīngqiǎo", "设计:shèjì"),
        correctAnswer = "苏州,的,古典,园林,设计,得,精巧,雅致",
        audioToSpeak = "苏州的古典园林设计得精巧雅致"
    ),
    Exercise(
        id = "u225_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个依山傍水的小村庄非常宁静",
        targetPinyin = "Zhège yīshānbàngshuǐ de xiǎo cūnzhuāng fēicháng níngjìng",
        targetTranslation = "Desa kecil di kaki gunung tepi air ini sangat tenang.",
        dialogueSpeakerText = "苏州的古典园林设计得精巧雅致",
        dialogueSpeakerPinyin = "Sūzhōu de gǔdiǎn yuánlín shèjì de jīngqiǎo yǎzhì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "非常:fēicháng", "宁静:níngjìng", "小:xiǎo", "村庄:cūnzhuāng", "这个:Zhège", "依山傍水:yīshānbàngshuǐ"),
        correctAnswer = "这个,依山傍水,的,小,村庄,非常,宁静",
        audioToSpeak = "这个依山傍水的小村庄非常宁静"
    ),
    Exercise(
        id = "u225_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "苏州的古典园林设计得精巧雅致",
        targetPinyin = "Sūzhōu de gǔdiǎn yuánlín shèjì de jīngqiǎo yǎzhì",
        targetTranslation = "Taman klasik Suzhou dirancang sangat halus dan elegan.",
        sentenceWithBlank = "____ 的 古典 园林 设计 得 精巧 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("苏州:Sūzhōu", "雅致:yǎzhì", "的:de", "古典:gǔdiǎn"),
        correctAnswer = "苏州,雅致",
        audioToSpeak = "苏州的古典园林设计得精巧雅致"
    ),
    Exercise(
        id = "u225_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个依山傍水的小村庄非常宁静",
        targetPinyin = "Zhège yīshānbàngshuǐ de xiǎo cūnzhuāng fēicháng níngjìng",
        targetTranslation = "Desa kecil di kaki gunung tepi air ini sangat tenang.",
        sentenceWithBlank = "____ 依山傍水 的 小 村庄 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "宁静:níngjìng", "的:de", "非常:fēicháng"),
        correctAnswer = "这个,宁静",
        audioToSpeak = "这个依山傍水的小村庄非常宁静"
    ),
    Exercise(
        id = "u225_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "园林",
        targetPinyin = "yuánlín",
        targetTranslation = "taman klasik",
        correctAnswer = "taman klasik",
        audioToSpeak = "园林",
        pictureOptions = listOf(
            PictureOption("u225_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u225_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u225_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u225_s3_p1_opt1_1", "taman klasik", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u225_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "村庄",
        targetPinyin = "cūnzhuāng",
        targetTranslation = "desa / perkampungan",
        correctAnswer = "desa / perkampungan",
        audioToSpeak = "村庄",
        pictureOptions = listOf(
            PictureOption("u225_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u225_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u225_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u225_s3_p1_opt2_1", "desa / perkampungan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u225_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塔",
        targetPinyin = "tǎ",
        targetTranslation = "pagoda / menara",
        correctAnswer = "pagoda / menara",
        audioToSpeak = "塔",
        pictureOptions = listOf(
            PictureOption("u225_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u225_s3_p1_q3_pc1_opt3", "pagoda / menara", "", R.drawable.art_fam_home, true),
            PictureOption("u225_s3_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u225_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u225_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s3_p1_m3_1", "园林", "yuánlín", "taman klasik"),
            MatchPairItem("u225_s3_p1_m3_2", "村庄", "cūnzhuāng", "desa / perkampungan"),
            MatchPairItem("u225_s3_p1_m3_3", "塔", "tǎ", "pagoda / menara")
        )
    ),

    Exercise(
        id = "u225_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman klasik",
        sentenceWithBlank = "园林 (________)",
        targetHanzi = "园林",
        targetPinyin = "yuánlín",
        correctAnswer = "yuanlin",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "园林"
    ),

    Exercise(
        id = "u225_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "desa / perkampungan",
        sentenceWithBlank = "村庄 (________)",
        targetHanzi = "村庄",
        targetPinyin = "cūnzhuāng",
        correctAnswer = "cunzhuang",
        keyboardKeys = listOf("c", "u", "n", "z", "h", "a", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "村庄"
    ),

    Exercise(
        id = "u225_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "苏州 的 古典 园林 设计 得 精巧 雅致",
        targetPinyin = "Sūzhōu de gǔdiǎn yuánlín shèjì de jīngqiǎo yǎzhì",
        targetTranslation = "Taman klasik Suzhou dirancang sangat halus dan elegan.",
        correctAnswer = "Taman klasik Suzhou dirancang sangat halus dan elegan.",
        audioToSpeak = "苏州的古典园林设计得精巧雅致",
        options = listOf(
            "Taman klasik Suzhou dirancang sangat halus dan elegan.",
            "Musim semi di halaman tercium aroma osmanthus yang memikat.",
            "Desa kecil di kaki gunung tepi air ini sangat tenang.",
            "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota."
        )
    ),

    Exercise(
        id = "u225_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 依山傍水 的 小 村庄 非常 宁静",
        targetPinyin = "Zhège yīshānbàngshuǐ de xiǎo cūnzhuāng fēicháng níngjìng",
        targetTranslation = "Desa kecil di kaki gunung tepi air ini sangat tenang.",
        correctAnswer = "Desa kecil di kaki gunung tepi air ini sangat tenang.",
        illustrationRes = 0,
        audioToSpeak = "这个依山傍水的小村庄非常宁静",
        options = listOf(
            "Desa kecil di kaki gunung tepi air ini sangat tenang.",
            "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
            "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
            "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat."
        )
    ),

    Exercise(
        id = "u225_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taman klasik Suzhou dirancang sangat halus dan elegan.",
        targetHanzi = "苏州 的 古典 园林 设计 得 精巧 雅致",
        targetPinyin = "Sūzhōu de gǔdiǎn yuánlín shèjì de jīngqiǎo yǎzhì",
        wordChips = listOf("雅致:yǎzhì", "的:de", "苏州:Sūzhōu", "古典:gǔdiǎn", "得:de", "园林:yuánlín", "精巧:jīngqiǎo", "设计:shèjì"),
        correctAnswer = "苏州,的,古典,园林,设计,得,精巧,雅致",
        illustrationRes = 0,
        audioToSpeak = "苏州的古典园林设计得精巧雅致"
    ),

    Exercise(
        id = "u225_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desa kecil di kaki gunung tepi air ini sangat tenang.",
        targetHanzi = "这个 依山傍水 的 小 村庄 非常 宁静",
        targetPinyin = "Zhège yīshānbàngshuǐ de xiǎo cūnzhuāng fēicháng níngjìng",
        wordChips = listOf("的:de", "非常:fēicháng", "宁静:níngjìng", "小:xiǎo", "村庄:cūnzhuāng", "这个:Zhège", "依山傍水:yīshānbàngshuǐ"),
        correctAnswer = "这个,依山傍水,的,小,村庄,非常,宁静",
        audioToSpeak = "这个依山傍水的小村庄非常宁静"
    )
)

val bab225Stage3Part2Exercises = listOf(
    Exercise(
        id = "u225_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "村庄",
        targetPinyin = "cūnzhuāng",
        targetTranslation = "desa / perkampungan",
        correctAnswer = "desa / perkampungan",
        audioToSpeak = "村庄",
        pictureOptions = listOf(
            PictureOption("u225_s3_p2_opt1_1", "desa / perkampungan", "", R.drawable.art_fam_home, true),
            PictureOption("u225_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u225_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u225_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u225_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塔",
        targetPinyin = "tǎ",
        targetTranslation = "pagoda / menara",
        correctAnswer = "pagoda / menara",
        audioToSpeak = "塔",
        pictureOptions = listOf(
            PictureOption("u225_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u225_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u225_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u225_s3_p2_opt2_1", "pagoda / menara", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u225_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "园林",
        targetPinyin = "yuánlín",
        targetTranslation = "taman klasik",
        correctAnswer = "taman klasik",
        audioToSpeak = "园林",
        pictureOptions = listOf(
            PictureOption("u225_s3_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u225_s3_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u225_s3_p2_q3_pc1_opt1", "taman klasik", "", R.drawable.art_nature_flower, true),
            PictureOption("u225_s3_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u225_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s3_p2_m3_1", "园林", "yuánlín", "taman klasik"),
            MatchPairItem("u225_s3_p2_m3_2", "村庄", "cūnzhuāng", "desa / perkampungan"),
            MatchPairItem("u225_s3_p2_m3_3", "塔", "tǎ", "pagoda / menara")
        )
    ),

    Exercise(
        id = "u225_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "desa / perkampungan",
        sentenceWithBlank = "村庄 (________)",
        targetHanzi = "村庄",
        targetPinyin = "cūnzhuāng",
        correctAnswer = "cunzhuang",
        keyboardKeys = listOf("c", "u", "n", "z", "h", "a", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "村庄"
    ),

    Exercise(
        id = "u225_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagoda / menara",
        sentenceWithBlank = "塔 (________)",
        targetHanzi = "塔",
        targetPinyin = "tǎ",
        correctAnswer = "ta",
        keyboardKeys = listOf("t", "a", "e", "i", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "塔"
    ),

    Exercise(
        id = "u225_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "站 在 电视 塔 顶层 可以 俯瞰 全城 夜景",
        targetPinyin = "Zhàn zài diànshì tǎ dǐngcéng kěyǐ fǔkàn quánchéng yèjǐng",
        targetTranslation = "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.",
        correctAnswer = "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.",
        audioToSpeak = "站在电视塔顶层可以俯瞰全城夜景",
        options = listOf(
            "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.",
            "Taman klasik Suzhou dirancang sangat halus dan elegan.",
            "Desa kecil di kaki gunung tepi air ini sangat tenang.",
            "Akhir pekan saya suka pulang ke desa menghirup udara segar."
        )
    ),

    Exercise(
        id = "u225_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 喜欢 回 乡下 村庄 呼吸 新鲜 空气",
        targetPinyin = "Zhōumò wǒ xǐhuan huí xiāngxià cūnzhuāng hūxī xīnxiān kōngqì",
        targetTranslation = "Akhir pekan saya suka pulang ke desa menghirup udara segar.",
        correctAnswer = "Akhir pekan saya suka pulang ke desa menghirup udara segar.",
        illustrationRes = 0,
        audioToSpeak = "周末我喜欢回乡下村庄呼吸新鲜空气",
        options = listOf(
            "Akhir pekan saya suka pulang ke desa menghirup udara segar.",
            "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
            "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat.",
            "Hargailah setiap masa indah berkumpul bersama keluarga."
        )
    ),

    Exercise(
        id = "u225_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.",
        targetHanzi = "站 在 电视 塔 顶层 可以 俯瞰 全城 夜景",
        targetPinyin = "Zhàn zài diànshì tǎ dǐngcéng kěyǐ fǔkàn quánchéng yèjǐng",
        wordChips = listOf("全城:quánchéng", "顶层:dǐngcéng", "站:Zhàn", "夜景:yèjǐng", "可以:kěyǐ", "电视:diànshì", "塔:tǎ", "在:zài", "俯瞰:fǔkàn"),
        correctAnswer = "站,在,电视,塔,顶层,可以,俯瞰,全城,夜景",
        illustrationRes = 0,
        audioToSpeak = "站在电视塔顶层可以俯瞰全城夜景"
    ),

    Exercise(
        id = "u225_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya suka pulang ke desa menghirup udara segar.",
        targetHanzi = "周末 我 喜欢 回 乡下 村庄 呼吸 新鲜 空气",
        targetPinyin = "Zhōumò wǒ xǐhuan huí xiāngxià cūnzhuāng hūxī xīnxiān kōngqì",
        wordChips = listOf("周末:Zhōumò", "呼吸:hūxī", "回:huí", "我:wǒ", "空气:kōngqì", "村庄:cūnzhuāng", "喜欢:xǐhuan", "乡下:xiāngxià", "新鲜:xīnxiān"),
        correctAnswer = "周末,我,喜欢,回,乡下,村庄,呼吸,新鲜,空气",
        audioToSpeak = "周末我喜欢回乡下村庄呼吸新鲜空气"
    )
)
