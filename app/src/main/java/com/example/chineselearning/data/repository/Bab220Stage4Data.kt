package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab220Stage4Part1Exercises = listOf(
    Exercise(
        id = "u220_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他幽默的开场白引得全场笑声不断",
        targetPinyin = "Tā yōumò de kāichǎngbái yǐn de quánchǎng xiàoshēng búduàn",
        targetTranslation = "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
        dialogueSpeakerText = "侦探从现场找到了关键的破案线索",
        dialogueSpeakerPinyin = "Zhēntàn cóng xiànchǎng zhǎodào le guānjiàn de pò’àn xiànsuǒ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("笑声:xiàoshēng", "得:de", "引:yǐn", "的:de", "不断:búduàn", "他:Tā", "开场白:kāichǎngbái", "幽默:yōumò", "全场:quánchǎng"),
        correctAnswer = "他,幽默,的,开场白,引,得,全场,笑声,不断",
        audioToSpeak = "他幽默的开场白引得全场笑声不断"
    ),
    Exercise(
        id = "u220_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "侦探从现场找到了关键的破案线索",
        targetPinyin = "Zhēntàn cóng xiànchǎng zhǎodào le guānjiàn de pò’àn xiànsuǒ",
        targetTranslation = "Detektif menemukan petunjuk kunci kasus dari lokasi.",
        dialogueSpeakerText = "他幽默的开场白引得全场笑声不断",
        dialogueSpeakerPinyin = "Tā yōumò de kāichǎngbái yǐn de quánchǎng xiàoshēng búduàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "线索:xiànsuǒ", "了:le", "找到:zhǎodào", "破案:pò’àn", "侦探:Zhēntàn", "关键:guānjiàn", "现场:xiànchǎng", "从:cóng"),
        correctAnswer = "侦探,从,现场,找到,了,关键,的,破案,线索",
        audioToSpeak = "侦探从现场找到了关键的破案线索"
    ),
    Exercise(
        id = "u220_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他幽默的开场白引得全场笑声不断",
        targetPinyin = "Tā yōumò de kāichǎngbái yǐn de quánchǎng xiàoshēng búduàn",
        targetTranslation = "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
        sentenceWithBlank = "____ 幽默 的 开场白 引 得 全场 笑声 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "不断:búduàn", "笑声:xiàoshēng", "得:de"),
        correctAnswer = "他,不断",
        audioToSpeak = "他幽默的开场白引得全场笑声不断"
    ),
    Exercise(
        id = "u220_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "侦探从现场找到了关键的破案线索",
        targetPinyin = "Zhēntàn cóng xiànchǎng zhǎodào le guānjiàn de pò’àn xiànsuǒ",
        targetTranslation = "Detektif menemukan petunjuk kunci kasus dari lokasi.",
        sentenceWithBlank = "____ 从 现场 找到 了 关键 的 破案 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("侦探:Zhēntàn", "线索:xiànsuǒ", "的:de", "了:le"),
        correctAnswer = "侦探,线索",
        audioToSpeak = "侦探从现场找到了关键的破案线索"
    ),
    Exercise(
        id = "u220_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引",
        targetPinyin = "yǐn",
        targetTranslation = "menarik",
        correctAnswer = "menarik",
        audioToSpeak = "引",
        pictureOptions = listOf(
            PictureOption("u220_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u220_s4_p1_opt1_1", "menarik", "", R.drawable.art_trans_go, true),
            PictureOption("u220_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u220_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u220_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线索",
        targetPinyin = "xiànsuǒ",
        targetTranslation = "petunjuk / jejak",
        correctAnswer = "petunjuk / jejak",
        audioToSpeak = "线索",
        pictureOptions = listOf(
            PictureOption("u220_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u220_s4_p1_opt2_1", "petunjuk / jejak", "", R.drawable.art_search_magnifier, true),
            PictureOption("u220_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u220_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u220_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一道",
        targetPinyin = "yídào",
        targetTranslation = "bersama-sama",
        correctAnswer = "bersama-sama",
        audioToSpeak = "一道",
        pictureOptions = listOf(
            PictureOption("u220_s4_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u220_s4_p1_q3_pc1_opt4", "bersama-sama", "", R.drawable.art_two_friends, true),
            PictureOption("u220_s4_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u220_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u220_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s4_p1_m3_1", "引", "yǐn", "menarik"),
            MatchPairItem("u220_s4_p1_m3_2", "线索", "xiànsuǒ", "petunjuk / jejak"),
            MatchPairItem("u220_s4_p1_m3_3", "一道", "yídào", "bersama-sama")
        )
    ),

    Exercise(
        id = "u220_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik",
        sentenceWithBlank = "引 (________)",
        targetHanzi = "引",
        targetPinyin = "yǐn",
        correctAnswer = "yin",
        keyboardKeys = listOf("y", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "引"
    ),

    Exercise(
        id = "u220_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "petunjuk / jejak",
        sentenceWithBlank = "线索 (________)",
        targetHanzi = "线索",
        targetPinyin = "xiànsuǒ",
        correctAnswer = "xiansuo",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "u", "o", "e", "g", "h", "t", "l"),
        audioToSpeak = "线索"
    ),

    Exercise(
        id = "u220_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 幽默 的 开场白 引 得 全场 笑声 不断",
        targetPinyin = "Tā yōumò de kāichǎngbái yǐn de quánchǎng xiàoshēng búduàn",
        targetTranslation = "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
        correctAnswer = "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
        audioToSpeak = "他幽默的开场白引得全场笑声不断",
        options = listOf(
            "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
            "Setelah tayang dokumenter ini memicu diskusi luas.",
            "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.",
            "Di pintu masuk ada relawan mengarahkan penonton ke kursi."
        )
    ),

    Exercise(
        id = "u220_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "侦探 从 现场 找到 了 关键 的 破案 线索",
        targetPinyin = "Zhēntàn cóng xiànchǎng zhǎodào le guānjiàn de pò’àn xiànsuǒ",
        targetTranslation = "Detektif menemukan petunjuk kunci kasus dari lokasi.",
        correctAnswer = "Detektif menemukan petunjuk kunci kasus dari lokasi.",
        illustrationRes = 0,
        audioToSpeak = "侦探从现场找到了关键的破案线索",
        options = listOf(
            "Detektif menemukan petunjuk kunci kasus dari lokasi.",
            "Petunjuk ini sangat membantu memecahkan teka-teki.",
            "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
            "Asal ada waktu luang saya suka membaca beberapa halaman buku."
        )
    ),

    Exercise(
        id = "u220_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
        targetHanzi = "他 幽默 的 开场白 引 得 全场 笑声 不断",
        targetPinyin = "Tā yōumò de kāichǎngbái yǐn de quánchǎng xiàoshēng búduàn",
        wordChips = listOf("笑声:xiàoshēng", "得:de", "引:yǐn", "的:de", "不断:búduàn", "他:Tā", "开场白:kāichǎngbái", "幽默:yōumò", "全场:quánchǎng"),
        correctAnswer = "他,幽默,的,开场白,引,得,全场,笑声,不断",
        illustrationRes = 0,
        audioToSpeak = "他幽默的开场白引得全场笑声不断"
    ),

    Exercise(
        id = "u220_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Detektif menemukan petunjuk kunci kasus dari lokasi.",
        targetHanzi = "侦探 从 现场 找到 了 关键 的 破案 线索",
        targetPinyin = "Zhēntàn cóng xiànchǎng zhǎodào le guānjiàn de pò’àn xiànsuǒ",
        wordChips = listOf("的:de", "线索:xiànsuǒ", "了:le", "找到:zhǎodào", "破案:pò’àn", "侦探:Zhēntàn", "关键:guānjiàn", "现场:xiànchǎng", "从:cóng"),
        correctAnswer = "侦探,从,现场,找到,了,关键,的,破案,线索",
        audioToSpeak = "侦探从现场找到了关键的破案线索"
    )
)

val bab220Stage4Part2Exercises = listOf(
    Exercise(
        id = "u220_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线索",
        targetPinyin = "xiànsuǒ",
        targetTranslation = "petunjuk / jejak",
        correctAnswer = "petunjuk / jejak",
        audioToSpeak = "线索",
        pictureOptions = listOf(
            PictureOption("u220_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u220_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u220_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u220_s4_p2_opt1_1", "petunjuk / jejak", "", R.drawable.art_search_magnifier, true)
        )
    ),

    Exercise(
        id = "u220_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一道",
        targetPinyin = "yídào",
        targetTranslation = "bersama-sama",
        correctAnswer = "bersama-sama",
        audioToSpeak = "一道",
        pictureOptions = listOf(
            PictureOption("u220_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u220_s4_p2_opt2_1", "bersama-sama", "", R.drawable.art_two_friends, true),
            PictureOption("u220_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u220_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u220_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引",
        targetPinyin = "yǐn",
        targetTranslation = "menarik",
        correctAnswer = "menarik",
        audioToSpeak = "引",
        pictureOptions = listOf(
            PictureOption("u220_s4_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u220_s4_p2_q3_pc1_opt2", "menarik", "", R.drawable.art_trans_go, true),
            PictureOption("u220_s4_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u220_s4_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u220_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s4_p2_m3_1", "引", "yǐn", "menarik"),
            MatchPairItem("u220_s4_p2_m3_2", "线索", "xiànsuǒ", "petunjuk / jejak"),
            MatchPairItem("u220_s4_p2_m3_3", "一道", "yídào", "bersama-sama")
        )
    ),

    Exercise(
        id = "u220_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "petunjuk / jejak",
        sentenceWithBlank = "线索 (________)",
        targetHanzi = "线索",
        targetPinyin = "xiànsuǒ",
        correctAnswer = "xiansuo",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "u", "o", "e", "g", "h", "t", "l"),
        audioToSpeak = "线索"
    ),

    Exercise(
        id = "u220_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersama-sama",
        sentenceWithBlank = "一道 (________)",
        targetHanzi = "一道",
        targetPinyin = "yídào",
        correctAnswer = "yidao",
        keyboardKeys = listOf("y", "i", "d", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "一道"
    ),

    Exercise(
        id = "u220_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下班 后 我们 一道 去 附近 的 书店 逛逛",
        targetPinyin = "Xiàbān hòu wǒmen yídào qù fùjìn de shūdiàn guàngguang",
        targetTranslation = "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini.",
        correctAnswer = "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini.",
        audioToSpeak = "下班后我们一道去附近的书店逛逛",
        options = listOf(
            "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini.",
            "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.",
            "Di pintu masuk ada relawan mengarahkan penonton ke kursi.",
            "Pembukaannya yang jenaka memancing tawa seluruh hadirin."
        )
    ),

    Exercise(
        id = "u220_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这条 线索 对 解开 谜题 非常 有 帮助",
        targetPinyin = "Zhètiáo xiànsuǒ duì jiěkāi mítí fēicháng yǒu bāngzhù",
        targetTranslation = "Petunjuk ini sangat membantu memecahkan teka-teki.",
        correctAnswer = "Petunjuk ini sangat membantu memecahkan teka-teki.",
        illustrationRes = 0,
        audioToSpeak = "这条线索对解开谜题非常有帮助",
        options = listOf(
            "Petunjuk ini sangat membantu memecahkan teka-teki.",
            "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
            "Asal ada waktu luang saya suka membaca beberapa halaman buku.",
            "Paket yang dipesan pagi hari tiba sore itu juga."
        )
    ),

    Exercise(
        id = "u220_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini.",
        targetHanzi = "下班 后 我们 一道 去 附近 的 书店 逛逛",
        targetPinyin = "Xiàbān hòu wǒmen yídào qù fùjìn de shūdiàn guàngguang",
        wordChips = listOf("后:hòu", "我们:wǒmen", "一道:yídào", "下班:Xiàbān", "去:qù", "书店:shūdiàn", "附近:fùjìn", "逛逛:guàngguang", "的:de"),
        correctAnswer = "下班,后,我们,一道,去,附近,的,书店,逛逛",
        illustrationRes = 0,
        audioToSpeak = "下班后我们一道去附近的书店逛逛"
    ),

    Exercise(
        id = "u220_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Petunjuk ini sangat membantu memecahkan teka-teki.",
        targetHanzi = "这条 线索 对 解开 谜题 非常 有 帮助",
        targetPinyin = "Zhètiáo xiànsuǒ duì jiěkāi mítí fēicháng yǒu bāngzhù",
        wordChips = listOf("谜题:mítí", "非常:fēicháng", "有:yǒu", "帮助:bāngzhù", "线索:xiànsuǒ", "这条:Zhètiáo", "对:duì", "解开:jiěkāi"),
        correctAnswer = "这条,线索,对,解开,谜题,非常,有,帮助",
        audioToSpeak = "这条线索对解开谜题非常有帮助"
    )
)
