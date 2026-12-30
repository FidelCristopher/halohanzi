package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab192Stage7Part1Exercises = listOf(
    Exercise(
        id = "u192_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冰箱里的苹果放太久烂了",
        targetPinyin = "Bīngxiāng lǐ de píngguǒ fàng tài jiǔ làn le",
        targetTranslation = "Apel di kulkas disimpan terlalu lama jadi busuk.",
        dialogueSpeakerText = "小时候我喜欢在公园捉蝴蝶",
        dialogueSpeakerPinyin = "Xiǎoshíhou wǒ xǐhuan zài gōngyuán zhuō húdié",
        dialogueBlankIsFirst = true,
        wordChips = listOf("烂:làn", "了:le", "里:lǐ", "久:jiǔ", "冰箱:Bīngxiāng", "放:fàng", "苹果:píngguǒ", "太:tài", "的:de"),
        correctAnswer = "冰箱,里,的,苹果,放,太,久,烂,了",
        audioToSpeak = "冰箱里的苹果放太久烂了"
    ),
    Exercise(
        id = "u192_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小时候我喜欢在公园捉蝴蝶",
        targetPinyin = "Xiǎoshíhou wǒ xǐhuan zài gōngyuán zhuō húdié",
        targetTranslation = "Waktu kecil saya suka menangkap kupu-kupu di taman.",
        dialogueSpeakerText = "冰箱里的苹果放太久烂了",
        dialogueSpeakerPinyin = "Bīngxiāng lǐ de píngguǒ fàng tài jiǔ làn le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小时候:Xiǎoshíhou", "我:wǒ", "捉:zhuō", "公园:gōngyuán", "在:zài", "喜欢:xǐhuan", "蝴蝶:húdié"),
        correctAnswer = "小时候,我,喜欢,在,公园,捉,蝴蝶",
        audioToSpeak = "小时候我喜欢在公园捉蝴蝶"
    ),
    Exercise(
        id = "u192_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冰箱里的苹果放太久烂了",
        targetPinyin = "Bīngxiāng lǐ de píngguǒ fàng tài jiǔ làn le",
        targetTranslation = "Apel di kulkas disimpan terlalu lama jadi busuk.",
        sentenceWithBlank = "____ 里 的 苹果 放 太 久 烂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冰箱:Bīngxiāng", "了:le", "烂:làn", "里:lǐ"),
        correctAnswer = "冰箱,了",
        audioToSpeak = "冰箱里的苹果放太久烂了"
    ),
    Exercise(
        id = "u192_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小时候我喜欢在公园捉蝴蝶",
        targetPinyin = "Xiǎoshíhou wǒ xǐhuan zài gōngyuán zhuō húdié",
        targetTranslation = "Waktu kecil saya suka menangkap kupu-kupu di taman.",
        sentenceWithBlank = "____ 我 喜欢 在 公园 捉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小时候:Xiǎoshíhou", "蝴蝶:húdié", "我:wǒ", "捉:zhuō"),
        correctAnswer = "小时候,蝴蝶",
        audioToSpeak = "小时候我喜欢在公园捉蝴蝶"
    ),
    Exercise(
        id = "u192_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烂",
        targetPinyin = "làn",
        targetTranslation = "busuk / empuk sekali / rusak",
        correctAnswer = "busuk / empuk sekali / rusak",
        audioToSpeak = "烂",
        pictureOptions = listOf(
            PictureOption("u192_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u192_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u192_s7_p1_opt1_1", "busuk / empuk sekali / rusak", "", R.drawable.art_mod_wrong, true),
            PictureOption("u192_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u192_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捉",
        targetPinyin = "zhuō",
        targetTranslation = "menangkap",
        correctAnswer = "menangkap",
        audioToSpeak = "捉",
        pictureOptions = listOf(
            PictureOption("u192_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u192_s7_p1_opt2_1", "menangkap", "", R.drawable.art_eval_trophy, true),
            PictureOption("u192_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u192_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u192_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s7_p1_m3_1", "烂", "làn", "busuk / empuk sekali / rusak"),
            MatchPairItem("u192_s7_p1_m3_2", "捉", "zhuō", "menangkap")
        )
    ),

    Exercise(
        id = "u192_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "busuk / empuk sekali / rusak",
        sentenceWithBlank = "烂 (________)",
        targetHanzi = "烂",
        targetPinyin = "làn",
        correctAnswer = "lan",
        keyboardKeys = listOf("l", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "烂"
    ),

    Exercise(
        id = "u192_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangkap",
        sentenceWithBlank = "捉 (________)",
        targetHanzi = "捉",
        targetPinyin = "zhuō",
        correctAnswer = "zhuo",
        keyboardKeys = listOf("z", "h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "捉"
    ),

    Exercise(
        id = "u192_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冰箱 里 的 苹果 放 太 久 烂 了",
        targetPinyin = "Bīngxiāng lǐ de píngguǒ fàng tài jiǔ làn le",
        targetTranslation = "Apel di kulkas disimpan terlalu lama jadi busuk.",
        correctAnswer = "Apel di kulkas disimpan terlalu lama jadi busuk.",
        audioToSpeak = "冰箱里的苹果放太久烂了",
        options = listOf(
            "Apel di kulkas disimpan terlalu lama jadi busuk.",
            "Di sini ada sumber air panas alami berpemandangan indah.",
            "Kondisi iklim tahun ini relatif sejuk.",
            "Rencana ini menghadapi berbagai tantangan."
        )
    ),

    Exercise(
        id = "u192_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小时候 我 喜欢 在 公园 捉 蝴蝶",
        targetPinyin = "Xiǎoshíhou wǒ xǐhuan zài gōngyuán zhuō húdié",
        targetTranslation = "Waktu kecil saya suka menangkap kupu-kupu di taman.",
        correctAnswer = "Waktu kecil saya suka menangkap kupu-kupu di taman.",
        illustrationRes = 0,
        audioToSpeak = "小时候我喜欢在公园捉蝴蝶",
        options = listOf(
            "Waktu kecil saya suka menangkap kupu-kupu di taman.",
            "Permintaan ini membuatku merasa serba salah.",
            "Apel di kulkas disimpan terlalu lama jadi busuk.",
            "Daging sapi sepanci ini direbus sangat empuk."
        )
    ),

    Exercise(
        id = "u192_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apel di kulkas disimpan terlalu lama jadi busuk.",
        targetHanzi = "冰箱 里 的 苹果 放 太 久 烂 了",
        targetPinyin = "Bīngxiāng lǐ de píngguǒ fàng tài jiǔ làn le",
        wordChips = listOf("烂:làn", "了:le", "里:lǐ", "久:jiǔ", "冰箱:Bīngxiāng", "放:fàng", "苹果:píngguǒ", "太:tài", "的:de"),
        correctAnswer = "冰箱,里,的,苹果,放,太,久,烂,了",
        illustrationRes = 0,
        audioToSpeak = "冰箱里的苹果放太久烂了"
    ),

    Exercise(
        id = "u192_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu kecil saya suka menangkap kupu-kupu di taman.",
        targetHanzi = "小时候 我 喜欢 在 公园 捉 蝴蝶",
        targetPinyin = "Xiǎoshíhou wǒ xǐhuan zài gōngyuán zhuō húdié",
        wordChips = listOf("小时候:Xiǎoshíhou", "我:wǒ", "捉:zhuō", "公园:gōngyuán", "在:zài", "喜欢:xǐhuan", "蝴蝶:húdié"),
        correctAnswer = "小时候,我,喜欢,在,公园,捉,蝴蝶",
        audioToSpeak = "小时候我喜欢在公园捉蝴蝶"
    )
)

val bab192Stage7Part2Exercises = listOf(
    Exercise(
        id = "u192_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捉",
        targetPinyin = "zhuō",
        targetTranslation = "menangkap",
        correctAnswer = "menangkap",
        audioToSpeak = "捉",
        pictureOptions = listOf(
            PictureOption("u192_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u192_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u192_s7_p2_opt1_1", "menangkap", "", R.drawable.art_eval_trophy, true),
            PictureOption("u192_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u192_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烂",
        targetPinyin = "làn",
        targetTranslation = "busuk / empuk sekali / rusak",
        correctAnswer = "busuk / empuk sekali / rusak",
        audioToSpeak = "烂",
        pictureOptions = listOf(
            PictureOption("u192_s7_p2_q2_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u192_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u192_s7_p2_q2_pc1_opt3", "busuk / empuk sekali / rusak", "", R.drawable.art_mod_wrong, true),
            PictureOption("u192_s7_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u192_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s7_p2_m2_1", "烂", "làn", "busuk / empuk sekali / rusak"),
            MatchPairItem("u192_s7_p2_m2_2", "捉", "zhuō", "menangkap")
        )
    ),

    Exercise(
        id = "u192_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangkap",
        sentenceWithBlank = "捉 (________)",
        targetHanzi = "捉",
        targetPinyin = "zhuō",
        correctAnswer = "zhuo",
        keyboardKeys = listOf("z", "h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "捉"
    ),

    Exercise(
        id = "u192_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 锅 牛肉 炖 得 非常 烂",
        targetPinyin = "Zhè guō niúròu dùn de fēicháng làn",
        targetTranslation = "Daging sapi sepanci ini direbus sangat empuk.",
        correctAnswer = "Daging sapi sepanci ini direbus sangat empuk.",
        audioToSpeak = "这锅牛肉炖得非常烂",
        options = listOf(
            "Daging sapi sepanci ini direbus sangat empuk.",
            "Kondisi iklim tahun ini relatif sejuk.",
            "Rencana ini menghadapi berbagai tantangan.",
            "Mengapa kamu tiba-tiba mengubah keputusan?"
        )
    ),

    Exercise(
        id = "u192_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孩子 们 在 院子 里 玩 捉 迷藏",
        targetPinyin = "Háizi men zài yuànzi lǐ wán zhuō mícáng",
        targetTranslation = "Anak-anak bermain petak umpet di halaman.",
        correctAnswer = "Anak-anak bermain petak umpet di halaman.",
        illustrationRes = 0,
        audioToSpeak = "孩子们在院子里玩捉迷藏",
        options = listOf(
            "Anak-anak bermain petak umpet di halaman.",
            "Apel di kulkas disimpan terlalu lama jadi busuk.",
            "Waktu kecil saya suka menangkap kupu-kupu di taman.",
            "Daging sapi sepanci ini direbus sangat empuk."
        )
    ),

    Exercise(
        id = "u192_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daging sapi sepanci ini direbus sangat empuk.",
        targetHanzi = "这 锅 牛肉 炖 得 非常 烂",
        targetPinyin = "Zhè guō niúròu dùn de fēicháng làn",
        wordChips = listOf("非常:fēicháng", "牛肉:niúròu", "炖:dùn", "锅:guō", "得:de", "这:Zhè", "烂:làn"),
        correctAnswer = "这,锅,牛肉,炖,得,非常,烂",
        illustrationRes = 0,
        audioToSpeak = "这锅牛肉炖得非常烂"
    ),

    Exercise(
        id = "u192_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak bermain petak umpet di halaman.",
        targetHanzi = "孩子 们 在 院子 里 玩 捉 迷藏",
        targetPinyin = "Háizi men zài yuànzi lǐ wán zhuō mícáng",
        wordChips = listOf("孩子:Háizi", "捉:zhuō", "玩:wán", "里:lǐ", "迷藏:mícáng", "院子:yuànzi", "们:men", "在:zài"),
        correctAnswer = "孩子,们,在,院子,里,玩,捉,迷藏",
        audioToSpeak = "孩子们在院子里玩捉迷藏"
    )
)
