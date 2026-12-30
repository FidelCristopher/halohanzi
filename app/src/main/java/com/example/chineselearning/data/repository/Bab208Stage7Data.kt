package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab208Stage7Part1Exercises = listOf(
    Exercise(
        id = "u208_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸用温水给宝宝冲了一瓶奶粉",
        targetPinyin = "Bàba yòng wēnshuǐ gěi bǎobao chōng le yì píng nǎifěn",
        targetTranslation = "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi.",
        dialogueSpeakerText = "秋风吹过树叶在空中轻轻飘落",
        dialogueSpeakerPinyin = "Qiūfēng chuī guò shùyè zài kōngzhōng qīngqīng piāo luò",
        dialogueBlankIsFirst = true,
        wordChips = listOf("温水:wēnshuǐ", "给:gěi", "一:yì", "奶粉:nǎifěn", "用:yòng", "爸爸:Bàba", "宝宝:bǎobao", "了:le", "瓶:píng", "冲:chōng"),
        correctAnswer = "爸爸,用,温水,给,宝宝,冲,了,一,瓶,奶粉",
        audioToSpeak = "爸爸用温水给宝宝冲了一瓶奶粉"
    ),
    Exercise(
        id = "u208_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋风吹过树叶在空中轻轻飘落",
        targetPinyin = "Qiūfēng chuī guò shùyè zài kōngzhōng qīngqīng piāo luò",
        targetTranslation = "Angin musim gugur bertiup, daun melayang jatuh perlahan.",
        dialogueSpeakerText = "爸爸用温水给宝宝冲了一瓶奶粉",
        dialogueSpeakerPinyin = "Bàba yòng wēnshuǐ gěi bǎobao chōng le yì píng nǎifěn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吹:chuī", "树叶:shùyè", "飘:piāo", "在:zài", "过:guò", "轻轻:qīngqīng", "秋风:Qiūfēng", "空中:kōngzhōng", "落:luò"),
        correctAnswer = "秋风,吹,过,树叶,在,空中,轻轻,飘,落",
        audioToSpeak = "秋风吹过树叶在空中轻轻飘落"
    ),
    Exercise(
        id = "u208_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸用温水给宝宝冲了一瓶奶粉",
        targetPinyin = "Bàba yòng wēnshuǐ gěi bǎobao chōng le yì píng nǎifěn",
        targetTranslation = "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi.",
        sentenceWithBlank = "____ 用 温水 给 宝宝 冲 了 一 瓶 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "奶粉:nǎifěn", "温水:wēnshuǐ", "给:gěi"),
        correctAnswer = "爸爸,奶粉",
        audioToSpeak = "爸爸用温水给宝宝冲了一瓶奶粉"
    ),
    Exercise(
        id = "u208_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋风吹过树叶在空中轻轻飘落",
        targetPinyin = "Qiūfēng chuī guò shùyè zài kōngzhōng qīngqīng piāo luò",
        targetTranslation = "Angin musim gugur bertiup, daun melayang jatuh perlahan.",
        sentenceWithBlank = "____ 吹 过 树叶 在 空中 轻轻 飘 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋风:Qiūfēng", "落:luò", "吹:chuī", "树叶:shùyè"),
        correctAnswer = "秋风,落",
        audioToSpeak = "秋风吹过树叶在空中轻轻飘落"
    ),
    Exercise(
        id = "u208_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶粉",
        targetPinyin = "nǎifěn",
        targetTranslation = "susu bubuk",
        correctAnswer = "susu bubuk",
        audioToSpeak = "奶粉",
        pictureOptions = listOf(
            PictureOption("u208_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u208_s7_p1_opt1_1", "susu bubuk", "", R.drawable.art_food_noodles, true),
            PictureOption("u208_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u208_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u208_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飘",
        targetPinyin = "piāo",
        targetTranslation = "melayang / berkibar",
        correctAnswer = "melayang / berkibar",
        audioToSpeak = "飘",
        pictureOptions = listOf(
            PictureOption("u208_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u208_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u208_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u208_s7_p1_opt2_1", "melayang / berkibar", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u208_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s7_p1_m3_1", "奶粉", "nǎifěn", "susu bubuk"),
            MatchPairItem("u208_s7_p1_m3_2", "飘", "piāo", "melayang / berkibar")
        )
    ),

    Exercise(
        id = "u208_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "susu bubuk",
        sentenceWithBlank = "奶粉 (________)",
        targetHanzi = "奶粉",
        targetPinyin = "nǎifěn",
        correctAnswer = "naifen",
        keyboardKeys = listOf("n", "a", "i", "f", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "奶粉"
    ),

    Exercise(
        id = "u208_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melayang / berkibar",
        sentenceWithBlank = "飘 (________)",
        targetHanzi = "飘",
        targetPinyin = "piāo",
        correctAnswer = "piao",
        keyboardKeys = listOf("p", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "飘"
    ),

    Exercise(
        id = "u208_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 用 温水 给 宝宝 冲 了 一 瓶 奶粉",
        targetPinyin = "Bàba yòng wēnshuǐ gěi bǎobao chōng le yì píng nǎifěn",
        targetTranslation = "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi.",
        correctAnswer = "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi.",
        audioToSpeak = "爸爸用温水给宝宝冲了一瓶奶粉",
        options = listOf(
            "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi.",
            "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan.",
            "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
            "Menilai seseorang tidak boleh hanya melihat penampilan luar."
        )
    ),

    Exercise(
        id = "u208_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "秋风 吹 过 树叶 在 空中 轻轻 飘 落",
        targetPinyin = "Qiūfēng chuī guò shùyè zài kōngzhōng qīngqīng piāo luò",
        targetTranslation = "Angin musim gugur bertiup, daun melayang jatuh perlahan.",
        correctAnswer = "Angin musim gugur bertiup, daun melayang jatuh perlahan.",
        illustrationRes = 0,
        audioToSpeak = "秋风吹过树叶在空中轻轻飘落",
        options = listOf(
            "Angin musim gugur bertiup, daun melayang jatuh perlahan.",
            "Akhir pekan kafe populer ini menarik banyak orang untuk check-in.",
            "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi.",
            "Dari dapur tercium aroma harum sup ayam yang sedang direbus."
        )
    ),

    Exercise(
        id = "u208_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi.",
        targetHanzi = "爸爸 用 温水 给 宝宝 冲 了 一 瓶 奶粉",
        targetPinyin = "Bàba yòng wēnshuǐ gěi bǎobao chōng le yì píng nǎifěn",
        wordChips = listOf("温水:wēnshuǐ", "给:gěi", "一:yì", "奶粉:nǎifěn", "用:yòng", "爸爸:Bàba", "宝宝:bǎobao", "了:le", "瓶:píng", "冲:chōng"),
        correctAnswer = "爸爸,用,温水,给,宝宝,冲,了,一,瓶,奶粉",
        illustrationRes = 0,
        audioToSpeak = "爸爸用温水给宝宝冲了一瓶奶粉"
    ),

    Exercise(
        id = "u208_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin musim gugur bertiup, daun melayang jatuh perlahan.",
        targetHanzi = "秋风 吹 过 树叶 在 空中 轻轻 飘 落",
        targetPinyin = "Qiūfēng chuī guò shùyè zài kōngzhōng qīngqīng piāo luò",
        wordChips = listOf("吹:chuī", "树叶:shùyè", "飘:piāo", "在:zài", "过:guò", "轻轻:qīngqīng", "秋风:Qiūfēng", "空中:kōngzhōng", "落:luò"),
        correctAnswer = "秋风,吹,过,树叶,在,空中,轻轻,飘,落",
        audioToSpeak = "秋风吹过树叶在空中轻轻飘落"
    )
)

val bab208Stage7Part2Exercises = listOf(
    Exercise(
        id = "u208_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飘",
        targetPinyin = "piāo",
        targetTranslation = "melayang / berkibar",
        correctAnswer = "melayang / berkibar",
        audioToSpeak = "飘",
        pictureOptions = listOf(
            PictureOption("u208_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u208_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u208_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u208_s7_p2_opt1_1", "melayang / berkibar", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u208_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶粉",
        targetPinyin = "nǎifěn",
        targetTranslation = "susu bubuk",
        correctAnswer = "susu bubuk",
        audioToSpeak = "奶粉",
        pictureOptions = listOf(
            PictureOption("u208_s7_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u208_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u208_s7_p2_q2_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u208_s7_p2_q2_pc1_opt2", "susu bubuk", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u208_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s7_p2_m2_1", "奶粉", "nǎifěn", "susu bubuk"),
            MatchPairItem("u208_s7_p2_m2_2", "飘", "piāo", "melayang / berkibar")
        )
    ),

    Exercise(
        id = "u208_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melayang / berkibar",
        sentenceWithBlank = "飘 (________)",
        targetHanzi = "飘",
        targetPinyin = "piāo",
        correctAnswer = "piao",
        keyboardKeys = listOf("p", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "飘"
    ),

    Exercise(
        id = "u208_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "厨房 里 飘 出 了 阵阵 炖 鸡汤 的 香味",
        targetPinyin = "Chúfáng lǐ piāo chū le zhènzhèn dùn jītāng de xiāngwèi",
        targetTranslation = "Dari dapur tercium aroma harum sup ayam yang sedang direbus.",
        correctAnswer = "Dari dapur tercium aroma harum sup ayam yang sedang direbus.",
        audioToSpeak = "厨房里飘出了阵阵炖鸡汤的香味",
        options = listOf(
            "Dari dapur tercium aroma harum sup ayam yang sedang direbus.",
            "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
            "Menilai seseorang tidak boleh hanya melihat penampilan luar.",
            "Musim panas yang terik makan sepotong semangka dingin sungguh segar."
        )
    ),

    Exercise(
        id = "u208_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "给 婴儿 买 奶粉 要 选择 品质 有 保障 的 品牌",
        targetPinyin = "Gěi yīng’ér mǎi nǎifěn yào xuǎnzé pǐnzhì yǒu bǎozhàng de pǐnpái",
        targetTranslation = "Membeli susu bubuk bayi harus memilih merek berkualitas terjamin.",
        correctAnswer = "Membeli susu bubuk bayi harus memilih merek berkualitas terjamin.",
        illustrationRes = 0,
        audioToSpeak = "给婴儿买奶粉要选择品质有保障的品牌",
        options = listOf(
            "Membeli susu bubuk bayi harus memilih merek berkualitas terjamin.",
            "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi.",
            "Angin musim gugur bertiup, daun melayang jatuh perlahan.",
            "Dari dapur tercium aroma harum sup ayam yang sedang direbus."
        )
    ),

    Exercise(
        id = "u208_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari dapur tercium aroma harum sup ayam yang sedang direbus.",
        targetHanzi = "厨房 里 飘 出 了 阵阵 炖 鸡汤 的 香味",
        targetPinyin = "Chúfáng lǐ piāo chū le zhènzhèn dùn jītāng de xiāngwèi",
        wordChips = listOf("出:chū", "香味:xiāngwèi", "的:de", "厨房:Chúfáng", "阵阵:zhènzhèn", "炖:dùn", "了:le", "鸡汤:jītāng", "里:lǐ", "飘:piāo"),
        correctAnswer = "厨房,里,飘,出,了,阵阵,炖,鸡汤,的,香味",
        illustrationRes = 0,
        audioToSpeak = "厨房里飘出了阵阵炖鸡汤的香味"
    ),

    Exercise(
        id = "u208_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membeli susu bubuk bayi harus memilih merek berkualitas terjamin.",
        targetHanzi = "给 婴儿 买 奶粉 要 选择 品质 有 保障 的 品牌",
        targetPinyin = "Gěi yīng’ér mǎi nǎifěn yào xuǎnzé pǐnzhì yǒu bǎozhàng de pǐnpái",
        wordChips = listOf("的:de", "品牌:pǐnpái", "有:yǒu", "婴儿:yīng’ér", "选择:xuǎnzé", "给:Gěi", "奶粉:nǎifěn", "品质:pǐnzhì", "买:mǎi", "要:yào", "保障:bǎozhàng"),
        correctAnswer = "给,婴儿,买,奶粉,要,选择,品质,有,保障,的,品牌",
        audioToSpeak = "给婴儿买奶粉要选择品质有保障的品牌"
    )
)
