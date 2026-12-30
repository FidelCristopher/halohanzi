package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab198Stage1Part1Exercises = listOf(
    Exercise(
        id = "u198_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大都市的生活节奏通常比较快",
        targetPinyin = "Dà dūshì de shēnghuó jiézòu tōngcháng bǐjiào kuài",
        targetTranslation = "Ritme hidup kota metropolitan biasanya cukup cepat.",
        dialogueSpeakerText = "近年来城镇交通越来越方便",
        dialogueSpeakerPinyin = "Jìn nián lái chéngzhèn jiāotōng yuèláiyuè fāngbiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("生活:shēnghuó", "节奏:jiézòu", "比较:bǐjiào", "快:kuài", "都市:dūshì", "的:de", "通常:tōngcháng", "大:Dà"),
        correctAnswer = "大,都市,的,生活,节奏,通常,比较,快",
        audioToSpeak = "大都市的生活节奏通常比较快"
    ),
    Exercise(
        id = "u198_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "近年来城镇交通越来越方便",
        targetPinyin = "Jìn nián lái chéngzhèn jiāotōng yuèláiyuè fāngbiàn",
        targetTranslation = "Beberapa tahun ini transportasi kota dan pekan makin mudah.",
        dialogueSpeakerText = "大都市的生活节奏通常比较快",
        dialogueSpeakerPinyin = "Dà dūshì de shēnghuó jiézòu tōngcháng bǐjiào kuài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("年:nián", "越来越:yuèláiyuè", "城镇:chéngzhèn", "交通:jiāotōng", "近:Jìn", "来:lái", "方便:fāngbiàn"),
        correctAnswer = "近,年,来,城镇,交通,越来越,方便",
        audioToSpeak = "近年来城镇交通越来越方便"
    ),
    Exercise(
        id = "u198_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大都市的生活节奏通常比较快",
        targetPinyin = "Dà dūshì de shēnghuó jiézòu tōngcháng bǐjiào kuài",
        targetTranslation = "Ritme hidup kota metropolitan biasanya cukup cepat.",
        sentenceWithBlank = "____ 都市 的 生活 节奏 通常 比较 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大:Dà", "快:kuài", "生活:shēnghuó", "节奏:jiézòu"),
        correctAnswer = "大,快",
        audioToSpeak = "大都市的生活节奏通常比较快"
    ),
    Exercise(
        id = "u198_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "近年来城镇交通越来越方便",
        targetPinyin = "Jìn nián lái chéngzhèn jiāotōng yuèláiyuè fāngbiàn",
        targetTranslation = "Beberapa tahun ini transportasi kota dan pekan makin mudah.",
        sentenceWithBlank = "____ 年 来 城镇 交通 越来越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("近:Jìn", "方便:fāngbiàn", "年:nián", "越来越:yuèláiyuè"),
        correctAnswer = "近,方便",
        audioToSpeak = "近年来城镇交通越来越方便"
    ),
    Exercise(
        id = "u198_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "都市",
        targetPinyin = "dūshì",
        targetTranslation = "kota metropolitan",
        correctAnswer = "kota metropolitan",
        audioToSpeak = "都市",
        pictureOptions = listOf(
            PictureOption("u198_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u198_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u198_s1_p1_opt1_1", "kota metropolitan", "", R.drawable.art_fam_home, true),
            PictureOption("u198_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u198_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城镇",
        targetPinyin = "chéngzhèn",
        targetTranslation = "kota dan pekan",
        correctAnswer = "kota dan pekan",
        audioToSpeak = "城镇",
        pictureOptions = listOf(
            PictureOption("u198_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u198_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u198_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u198_s1_p1_opt2_1", "kota dan pekan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u198_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千家万户",
        targetPinyin = "qiānjiāwànhù",
        targetTranslation = "ribuan rumah tangga",
        correctAnswer = "ribuan rumah tangga",
        audioToSpeak = "千家万户",
        pictureOptions = listOf(
            PictureOption("u198_s1_p1_q3_pc1_opt1", "ribuan rumah tangga", "", R.drawable.art_fam_home, true),
            PictureOption("u198_s1_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u198_s1_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u198_s1_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u198_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s1_p1_m3_1", "都市", "dūshì", "kota metropolitan"),
            MatchPairItem("u198_s1_p1_m3_2", "城镇", "chéngzhèn", "kota dan pekan"),
            MatchPairItem("u198_s1_p1_m3_3", "千家万户", "qiānjiāwànhù", "ribuan rumah tangga")
        )
    ),

    Exercise(
        id = "u198_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota metropolitan",
        sentenceWithBlank = "都市 (________)",
        targetHanzi = "都市",
        targetPinyin = "dūshì",
        correctAnswer = "dushi",
        keyboardKeys = listOf("d", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "都市"
    ),

    Exercise(
        id = "u198_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota dan pekan",
        sentenceWithBlank = "城镇 (________)",
        targetHanzi = "城镇",
        targetPinyin = "chéngzhèn",
        correctAnswer = "chengzhen",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "城镇"
    ),

    Exercise(
        id = "u198_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大 都市 的 生活 节奏 通常 比较 快",
        targetPinyin = "Dà dūshì de shēnghuó jiézòu tōngcháng bǐjiào kuài",
        targetTranslation = "Ritme hidup kota metropolitan biasanya cukup cepat.",
        correctAnswer = "Ritme hidup kota metropolitan biasanya cukup cepat.",
        audioToSpeak = "大都市的生活节奏通常比较快",
        options = listOf(
            "Ritme hidup kota metropolitan biasanya cukup cepat.",
            "Jalanan musim gugur dipenuhi daun gugur keemasan.",
            "Saat jam sibuk pagi gerbong MRT sangat padat.",
            "Kota tua Jiangnan ini pemandangannya bagai lukisan."
        )
    ),

    Exercise(
        id = "u198_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "近 年 来 城镇 交通 越来越 方便",
        targetPinyin = "Jìn nián lái chéngzhèn jiāotōng yuèláiyuè fāngbiàn",
        targetTranslation = "Beberapa tahun ini transportasi kota dan pekan makin mudah.",
        correctAnswer = "Beberapa tahun ini transportasi kota dan pekan makin mudah.",
        illustrationRes = 0,
        audioToSpeak = "近年来城镇交通越来越方便",
        options = listOf(
            "Beberapa tahun ini transportasi kota dan pekan makin mudah.",
            "Kota tua Jiangnan ini pemandangannya bagai lukisan.",
            "Hari libur pintu masuk tempat wisata sering sangat padat.",
            "Barang ini dikirim langsung dari pabrik."
        )
    ),

    Exercise(
        id = "u198_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ritme hidup kota metropolitan biasanya cukup cepat.",
        targetHanzi = "大 都市 的 生活 节奏 通常 比较 快",
        targetPinyin = "Dà dūshì de shēnghuó jiézòu tōngcháng bǐjiào kuài",
        wordChips = listOf("生活:shēnghuó", "节奏:jiézòu", "比较:bǐjiào", "快:kuài", "都市:dūshì", "的:de", "通常:tōngcháng", "大:Dà"),
        correctAnswer = "大,都市,的,生活,节奏,通常,比较,快",
        illustrationRes = 0,
        audioToSpeak = "大都市的生活节奏通常比较快"
    ),

    Exercise(
        id = "u198_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa tahun ini transportasi kota dan pekan makin mudah.",
        targetHanzi = "近 年 来 城镇 交通 越来越 方便",
        targetPinyin = "Jìn nián lái chéngzhèn jiāotōng yuèláiyuè fāngbiàn",
        wordChips = listOf("年:nián", "越来越:yuèláiyuè", "城镇:chéngzhèn", "交通:jiāotōng", "近:Jìn", "来:lái", "方便:fāngbiàn"),
        correctAnswer = "近,年,来,城镇,交通,越来越,方便",
        audioToSpeak = "近年来城镇交通越来越方便"
    )
)

val bab198Stage1Part2Exercises = listOf(
    Exercise(
        id = "u198_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城镇",
        targetPinyin = "chéngzhèn",
        targetTranslation = "kota dan pekan",
        correctAnswer = "kota dan pekan",
        audioToSpeak = "城镇",
        pictureOptions = listOf(
            PictureOption("u198_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u198_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u198_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u198_s1_p2_opt1_1", "kota dan pekan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u198_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千家万户",
        targetPinyin = "qiānjiāwànhù",
        targetTranslation = "ribuan rumah tangga",
        correctAnswer = "ribuan rumah tangga",
        audioToSpeak = "千家万户",
        pictureOptions = listOf(
            PictureOption("u198_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u198_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u198_s1_p2_opt2_1", "ribuan rumah tangga", "", R.drawable.art_fam_home, true),
            PictureOption("u198_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u198_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "都市",
        targetPinyin = "dūshì",
        targetTranslation = "kota metropolitan",
        correctAnswer = "kota metropolitan",
        audioToSpeak = "都市",
        pictureOptions = listOf(
            PictureOption("u198_s1_p2_q3_pc1_opt1", "kota metropolitan", "", R.drawable.art_fam_home, true),
            PictureOption("u198_s1_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u198_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u198_s1_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u198_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s1_p2_m3_1", "都市", "dūshì", "kota metropolitan"),
            MatchPairItem("u198_s1_p2_m3_2", "城镇", "chéngzhèn", "kota dan pekan"),
            MatchPairItem("u198_s1_p2_m3_3", "千家万户", "qiānjiāwànhù", "ribuan rumah tangga")
        )
    ),

    Exercise(
        id = "u198_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota dan pekan",
        sentenceWithBlank = "城镇 (________)",
        targetHanzi = "城镇",
        targetPinyin = "chéngzhèn",
        correctAnswer = "chengzhen",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "城镇"
    ),

    Exercise(
        id = "u198_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ribuan rumah tangga",
        sentenceWithBlank = "千家万户 (________)",
        targetHanzi = "千家万户",
        targetPinyin = "qiānjiāwànhù",
        correctAnswer = "qianjiawanhu",
        keyboardKeys = listOf("q", "i", "a", "n", "j", "w", "h", "u", "e", "o", "g", "s"),
        audioToSpeak = "千家万户"
    ),

    Exercise(
        id = "u198_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "互联网 已经 走进 了 千家万户",
        targetPinyin = "Hùliánwǎng yǐjīng zǒujìn le qiānjiāwànhù",
        targetTranslation = "Internet sudah masuk ke ribuan rumah tangga.",
        correctAnswer = "Internet sudah masuk ke ribuan rumah tangga.",
        audioToSpeak = "互联网已经走进了千家万户",
        options = listOf(
            "Internet sudah masuk ke ribuan rumah tangga.",
            "Saat jam sibuk pagi gerbong MRT sangat padat.",
            "Kota tua Jiangnan ini pemandangannya bagai lukisan.",
            "Hari libur pintu masuk tempat wisata sering sangat padat."
        )
    ),

    Exercise(
        id = "u198_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "除夕 夜 千家万户 都 亮 起 了 灯光",
        targetPinyin = "Chúxī yè qiānjiāwànhù dōu liàng qǐ le dēngguāng",
        targetTranslation = "Malam tahun baru Imlek ribuan rumah menyalakan lampu.",
        correctAnswer = "Malam tahun baru Imlek ribuan rumah menyalakan lampu.",
        illustrationRes = 0,
        audioToSpeak = "除夕夜千家万户都亮起了灯光",
        options = listOf(
            "Malam tahun baru Imlek ribuan rumah menyalakan lampu.",
            "Hari libur pintu masuk tempat wisata sering sangat padat.",
            "Barang ini dikirim langsung dari pabrik.",
            "Perusahaan sangat menghargai kemampuan praktik pelamar."
        )
    ),

    Exercise(
        id = "u198_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Internet sudah masuk ke ribuan rumah tangga.",
        targetHanzi = "互联网 已经 走进 了 千家万户",
        targetPinyin = "Hùliánwǎng yǐjīng zǒujìn le qiānjiāwànhù",
        wordChips = listOf("千家万户:qiānjiāwànhù", "互联网:Hùliánwǎng", "已经:yǐjīng", "走进:zǒujìn", "了:le"),
        correctAnswer = "互联网,已经,走进,了,千家万户",
        illustrationRes = 0,
        audioToSpeak = "互联网已经走进了千家万户"
    ),

    Exercise(
        id = "u198_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam tahun baru Imlek ribuan rumah menyalakan lampu.",
        targetHanzi = "除夕 夜 千家万户 都 亮 起 了 灯光",
        targetPinyin = "Chúxī yè qiānjiāwànhù dōu liàng qǐ le dēngguāng",
        wordChips = listOf("除夕:Chúxī", "灯光:dēngguāng", "起:qǐ", "都:dōu", "亮:liàng", "了:le", "夜:yè", "千家万户:qiānjiāwànhù"),
        correctAnswer = "除夕,夜,千家万户,都,亮,起,了,灯光",
        audioToSpeak = "除夕夜千家万户都亮起了灯光"
    )
)
