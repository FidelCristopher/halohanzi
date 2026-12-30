package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab204Stage1Part1Exercises = listOf(
    Exercise(
        id = "u204_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座博物馆展示了丰富的地方民俗",
        targetPinyin = "Zhè zuò bówùguǎn zhǎnshì le fēngfù de dìfāng mínsú",
        targetTranslation = "Museum ini memamerkan adat rakyat daerah yang kaya.",
        dialogueSpeakerText = "剪纸是中国历史悠久的民间艺术",
        dialogueSpeakerPinyin = "Jiǎnzhǐ shì Zhōngguó lìshǐ yōujiǔ de mínjiān yìshù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "座:zuò", "展示:zhǎnshì", "地方:dìfāng", "丰富:fēngfù", "民俗:mínsú", "的:de", "了:le", "博物馆:bówùguǎn"),
        correctAnswer = "这,座,博物馆,展示,了,丰富,的,地方,民俗",
        audioToSpeak = "这座博物馆展示了丰富的地方民俗"
    ),
    Exercise(
        id = "u204_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "剪纸是中国历史悠久的民间艺术",
        targetPinyin = "Jiǎnzhǐ shì Zhōngguó lìshǐ yōujiǔ de mínjiān yìshù",
        targetTranslation = "Seni gunting kertas adalah seni rakyat Tiongkok yang bersejarah panjang.",
        dialogueSpeakerText = "这座博物馆展示了丰富的地方民俗",
        dialogueSpeakerPinyin = "Zhè zuò bówùguǎn zhǎnshì le fēngfù de dìfāng mínsú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("中国:Zhōngguó", "民间:mínjiān", "艺术:yìshù", "历史:lìshǐ", "是:shì", "悠久:yōujiǔ", "剪纸:Jiǎnzhǐ", "的:de"),
        correctAnswer = "剪纸,是,中国,历史,悠久,的,民间,艺术",
        audioToSpeak = "剪纸是中国历史悠久的民间艺术"
    ),
    Exercise(
        id = "u204_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座博物馆展示了丰富的地方民俗",
        targetPinyin = "Zhè zuò bówùguǎn zhǎnshì le fēngfù de dìfāng mínsú",
        targetTranslation = "Museum ini memamerkan adat rakyat daerah yang kaya.",
        sentenceWithBlank = "____ 座 博物馆 展示 了 丰富 的 地方 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "民俗:mínsú", "座:zuò", "展示:zhǎnshì"),
        correctAnswer = "这,民俗",
        audioToSpeak = "这座博物馆展示了丰富的地方民俗"
    ),
    Exercise(
        id = "u204_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "剪纸是中国历史悠久的民间艺术",
        targetPinyin = "Jiǎnzhǐ shì Zhōngguó lìshǐ yōujiǔ de mínjiān yìshù",
        targetTranslation = "Seni gunting kertas adalah seni rakyat Tiongkok yang bersejarah panjang.",
        sentenceWithBlank = "____ 是 中国 历史 悠久 的 民间 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("剪纸:Jiǎnzhǐ", "艺术:yìshù", "中国:Zhōngguó", "民间:mínjiān"),
        correctAnswer = "剪纸,艺术",
        audioToSpeak = "剪纸是中国历史悠久的民间艺术"
    ),
    Exercise(
        id = "u204_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民俗",
        targetPinyin = "mínsú",
        targetTranslation = "adat istiadat rakyat",
        correctAnswer = "adat istiadat rakyat",
        audioToSpeak = "民俗",
        pictureOptions = listOf(
            PictureOption("u204_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u204_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u204_s1_p1_opt1_1", "adat istiadat rakyat", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u204_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民间",
        targetPinyin = "mínjiān",
        targetTranslation = "di kalangan rakyat",
        correctAnswer = "di kalangan rakyat",
        audioToSpeak = "民间",
        pictureOptions = listOf(
            PictureOption("u204_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u204_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u204_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u204_s1_p1_opt2_1", "di kalangan rakyat", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u204_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民歌",
        targetPinyin = "míngē",
        targetTranslation = "lagu daerah / lagu rakyat",
        correctAnswer = "lagu daerah / lagu rakyat",
        audioToSpeak = "民歌",
        pictureOptions = listOf(
            PictureOption("u204_s1_p1_q3_pc1_opt4", "lagu daerah / lagu rakyat", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u204_s1_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u204_s1_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u204_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u204_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s1_p1_m3_1", "民俗", "mínsú", "adat istiadat rakyat"),
            MatchPairItem("u204_s1_p1_m3_2", "民间", "mínjiān", "di kalangan rakyat"),
            MatchPairItem("u204_s1_p1_m3_3", "民歌", "míngē", "lagu daerah / lagu rakyat")
        )
    ),

    Exercise(
        id = "u204_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adat istiadat rakyat",
        sentenceWithBlank = "民俗 (________)",
        targetHanzi = "民俗",
        targetPinyin = "mínsú",
        correctAnswer = "minsu",
        keyboardKeys = listOf("m", "i", "n", "s", "u", "a", "e", "o", "g", "h", "t", "l"),
        audioToSpeak = "民俗"
    ),

    Exercise(
        id = "u204_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di kalangan rakyat",
        sentenceWithBlank = "民间 (________)",
        targetHanzi = "民间",
        targetPinyin = "mínjiān",
        correctAnswer = "minjian",
        keyboardKeys = listOf("m", "i", "n", "j", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "民间"
    ),

    Exercise(
        id = "u204_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 博物馆 展示 了 丰富 的 地方 民俗",
        targetPinyin = "Zhè zuò bówùguǎn zhǎnshì le fēngfù de dìfāng mínsú",
        targetTranslation = "Museum ini memamerkan adat rakyat daerah yang kaya.",
        correctAnswer = "Museum ini memamerkan adat rakyat daerah yang kaya.",
        audioToSpeak = "这座博物馆展示了丰富的地方民俗",
        options = listOf(
            "Museum ini memamerkan adat rakyat daerah yang kaya.",
            "Upacara pembukaan akan diadakan besok pukul sembilan pagi.",
            "Orang tua khusus datang menghadiri upacara wisuda saya.",
            "Warna merah dalam budaya Tionghoa melambangkan keberuntungan."
        )
    ),

    Exercise(
        id = "u204_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "剪纸 是 中国 历史 悠久 的 民间 艺术",
        targetPinyin = "Jiǎnzhǐ shì Zhōngguó lìshǐ yōujiǔ de mínjiān yìshù",
        targetTranslation = "Seni gunting kertas adalah seni rakyat Tiongkok yang bersejarah panjang.",
        correctAnswer = "Seni gunting kertas adalah seni rakyat Tiongkok yang bersejarah panjang.",
        illustrationRes = 0,
        audioToSpeak = "剪纸是中国历史悠久的民间艺术",
        options = listOf(
            "Seni gunting kertas adalah seni rakyat Tiongkok yang bersejarah panjang.",
            "Warna merah dalam budaya Tionghoa melambangkan keberuntungan.",
            "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
            "Menulis karangan harus menggunakan tanda baca dengan benar."
        )
    ),

    Exercise(
        id = "u204_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Museum ini memamerkan adat rakyat daerah yang kaya.",
        targetHanzi = "这 座 博物馆 展示 了 丰富 的 地方 民俗",
        targetPinyin = "Zhè zuò bówùguǎn zhǎnshì le fēngfù de dìfāng mínsú",
        wordChips = listOf("这:Zhè", "座:zuò", "展示:zhǎnshì", "地方:dìfāng", "丰富:fēngfù", "民俗:mínsú", "的:de", "了:le", "博物馆:bówùguǎn"),
        correctAnswer = "这,座,博物馆,展示,了,丰富,的,地方,民俗",
        illustrationRes = 0,
        audioToSpeak = "这座博物馆展示了丰富的地方民俗"
    ),

    Exercise(
        id = "u204_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seni gunting kertas adalah seni rakyat Tiongkok yang bersejarah panjang.",
        targetHanzi = "剪纸 是 中国 历史 悠久 的 民间 艺术",
        targetPinyin = "Jiǎnzhǐ shì Zhōngguó lìshǐ yōujiǔ de mínjiān yìshù",
        wordChips = listOf("中国:Zhōngguó", "民间:mínjiān", "艺术:yìshù", "历史:lìshǐ", "是:shì", "悠久:yōujiǔ", "剪纸:Jiǎnzhǐ", "的:de"),
        correctAnswer = "剪纸,是,中国,历史,悠久,的,民间,艺术",
        audioToSpeak = "剪纸是中国历史悠久的民间艺术"
    )
)

val bab204Stage1Part2Exercises = listOf(
    Exercise(
        id = "u204_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民间",
        targetPinyin = "mínjiān",
        targetTranslation = "di kalangan rakyat",
        correctAnswer = "di kalangan rakyat",
        audioToSpeak = "民间",
        pictureOptions = listOf(
            PictureOption("u204_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u204_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u204_s1_p2_opt1_1", "di kalangan rakyat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u204_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u204_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民歌",
        targetPinyin = "míngē",
        targetTranslation = "lagu daerah / lagu rakyat",
        correctAnswer = "lagu daerah / lagu rakyat",
        audioToSpeak = "民歌",
        pictureOptions = listOf(
            PictureOption("u204_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u204_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u204_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u204_s1_p2_opt2_1", "lagu daerah / lagu rakyat", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u204_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民俗",
        targetPinyin = "mínsú",
        targetTranslation = "adat istiadat rakyat",
        correctAnswer = "adat istiadat rakyat",
        audioToSpeak = "民俗",
        pictureOptions = listOf(
            PictureOption("u204_s1_p2_q3_pc1_opt3", "adat istiadat rakyat", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s1_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u204_s1_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u204_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u204_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s1_p2_m3_1", "民俗", "mínsú", "adat istiadat rakyat"),
            MatchPairItem("u204_s1_p2_m3_2", "民间", "mínjiān", "di kalangan rakyat"),
            MatchPairItem("u204_s1_p2_m3_3", "民歌", "míngē", "lagu daerah / lagu rakyat")
        )
    ),

    Exercise(
        id = "u204_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di kalangan rakyat",
        sentenceWithBlank = "民间 (________)",
        targetHanzi = "民间",
        targetPinyin = "mínjiān",
        correctAnswer = "minjian",
        keyboardKeys = listOf("m", "i", "n", "j", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "民间"
    ),

    Exercise(
        id = "u204_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu daerah / lagu rakyat",
        sentenceWithBlank = "民歌 (________)",
        targetHanzi = "民歌",
        targetPinyin = "míngē",
        correctAnswer = "minge",
        keyboardKeys = listOf("m", "i", "n", "g", "e", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "民歌"
    ),

    Exercise(
        id = "u204_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 唱 的 这 首 民歌 旋律 非常 优美",
        targetPinyin = "Tā chàng de zhè shǒu míngē xuánlǜ fēicháng yōuměi",
        targetTranslation = "Melodi lagu daerah yang dinyanyikannya sangat merdu.",
        correctAnswer = "Melodi lagu daerah yang dinyanyikannya sangat merdu.",
        audioToSpeak = "她唱的这首民歌旋律非常优美",
        options = listOf(
            "Melodi lagu daerah yang dinyanyikannya sangat merdu.",
            "Orang tua khusus datang menghadiri upacara wisuda saya.",
            "Warna merah dalam budaya Tionghoa melambangkan keberuntungan.",
            "Hidup membutuhkan sedikit nuansa seremonial yang hangat."
        )
    ),

    Exercise(
        id = "u204_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "体验 当地 民俗 是 旅行 中 最 有趣 的 部分",
        targetPinyin = "Tǐyàn dāngdì mínsú shì lǚxíng zhōng zuì yǒuqù de bùfen",
        targetTranslation = "Merasakan adat setempat adalah bagian paling menarik dari wisata.",
        correctAnswer = "Merasakan adat setempat adalah bagian paling menarik dari wisata.",
        illustrationRes = 0,
        audioToSpeak = "体验当地民俗是旅行中最有趣的部分",
        options = listOf(
            "Merasakan adat setempat adalah bagian paling menarik dari wisata.",
            "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
            "Menulis karangan harus menggunakan tanda baca dengan benar.",
            "Dia meraih gelar kehormatan guru teladan."
        )
    ),

    Exercise(
        id = "u204_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melodi lagu daerah yang dinyanyikannya sangat merdu.",
        targetHanzi = "她 唱 的 这 首 民歌 旋律 非常 优美",
        targetPinyin = "Tā chàng de zhè shǒu míngē xuánlǜ fēicháng yōuměi",
        wordChips = listOf("优美:yōuměi", "民歌:míngē", "非常:fēicháng", "的:de", "她:Tā", "这:zhè", "首:shǒu", "旋律:xuánlǜ", "唱:chàng"),
        correctAnswer = "她,唱,的,这,首,民歌,旋律,非常,优美",
        illustrationRes = 0,
        audioToSpeak = "她唱的这首民歌旋律非常优美"
    ),

    Exercise(
        id = "u204_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Merasakan adat setempat adalah bagian paling menarik dari wisata.",
        targetHanzi = "体验 当地 民俗 是 旅行 中 最 有趣 的 部分",
        targetPinyin = "Tǐyàn dāngdì mínsú shì lǚxíng zhōng zuì yǒuqù de bùfen",
        wordChips = listOf("旅行:lǚxíng", "体验:Tǐyàn", "部分:bùfen", "是:shì", "民俗:mínsú", "当地:dāngdì", "最:zuì", "有趣:yǒuqù", "的:de", "中:zhōng"),
        correctAnswer = "体验,当地,民俗,是,旅行,中,最,有趣,的,部分",
        audioToSpeak = "体验当地民俗是旅行中最有趣的部分"
    )
)
