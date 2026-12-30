package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab214Stage6Part1Exercises = listOf(
    Exercise(
        id = "u214_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "遇到困难不能逃要勇敢面对",
        targetPinyin = "Yùdào kùnnan bùnéng táo yào yǒnggǎn miànduì",
        targetTranslation = "Menghadapi kesulitan tidak boleh lari, harus berani hadapi.",
        dialogueSpeakerText = "小偷刚想逃跑就被保安拦住了",
        dialogueSpeakerPinyin = "Xiǎotōu gāng xiǎng táopǎo jiù bèi bǎo’ān lánzhù le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("勇敢:yǒnggǎn", "不能:bùnéng", "逃:táo", "遇到:Yùdào", "要:yào", "困难:kùnnan", "面对:miànduì"),
        correctAnswer = "遇到,困难,不能,逃,要,勇敢,面对",
        audioToSpeak = "遇到困难不能逃要勇敢面对"
    ),
    Exercise(
        id = "u214_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小偷刚想逃跑就被保安拦住了",
        targetPinyin = "Xiǎotōu gāng xiǎng táopǎo jiù bèi bǎo’ān lánzhù le",
        targetTranslation = "Pencuri baru hendak kabur langsung dihadang satpam.",
        dialogueSpeakerText = "遇到困难不能逃要勇敢面对",
        dialogueSpeakerPinyin = "Yùdào kùnnan bùnéng táo yào yǒnggǎn miànduì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "想:xiǎng", "被:bèi", "刚:gāng", "保安:bǎo’ān", "拦住:lánzhù", "逃跑:táopǎo", "就:jiù", "小偷:Xiǎotōu"),
        correctAnswer = "小偷,刚,想,逃跑,就,被,保安,拦住,了",
        audioToSpeak = "小偷刚想逃跑就被保安拦住了"
    ),
    Exercise(
        id = "u214_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "遇到困难不能逃要勇敢面对",
        targetPinyin = "Yùdào kùnnan bùnéng táo yào yǒnggǎn miànduì",
        targetTranslation = "Menghadapi kesulitan tidak boleh lari, harus berani hadapi.",
        sentenceWithBlank = "____ 困难 不能 逃 要 勇敢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("遇到:Yùdào", "面对:miànduì", "勇敢:yǒnggǎn", "不能:bùnéng"),
        correctAnswer = "遇到,面对",
        audioToSpeak = "遇到困难不能逃要勇敢面对"
    ),
    Exercise(
        id = "u214_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小偷刚想逃跑就被保安拦住了",
        targetPinyin = "Xiǎotōu gāng xiǎng táopǎo jiù bèi bǎo’ān lánzhù le",
        targetTranslation = "Pencuri baru hendak kabur langsung dihadang satpam.",
        sentenceWithBlank = "____ 刚 想 逃跑 就 被 保安 拦住 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小偷:Xiǎotōu", "了:le", "想:xiǎng", "被:bèi"),
        correctAnswer = "小偷,了",
        audioToSpeak = "小偷刚想逃跑就被保安拦住了"
    ),
    Exercise(
        id = "u214_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逃",
        targetPinyin = "táo",
        targetTranslation = "melarikan diri / menghindari",
        correctAnswer = "melarikan diri / menghindari",
        audioToSpeak = "逃",
        pictureOptions = listOf(
            PictureOption("u214_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u214_s6_p1_opt1_1", "melarikan diri / menghindari", "", R.drawable.art_trans_go, true),
            PictureOption("u214_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u214_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u214_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逃跑",
        targetPinyin = "táopǎo",
        targetTranslation = "kabur / melarikan diri",
        correctAnswer = "kabur / melarikan diri",
        audioToSpeak = "逃跑",
        pictureOptions = listOf(
            PictureOption("u214_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u214_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u214_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u214_s6_p1_opt2_1", "kabur / melarikan diri", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u214_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "插座",
        targetPinyin = "chāzuò",
        targetTranslation = "stopkontak / colokan listrik",
        correctAnswer = "stopkontak / colokan listrik",
        audioToSpeak = "插座",
        pictureOptions = listOf(
            PictureOption("u214_s6_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u214_s6_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u214_s6_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u214_s6_p1_q3_pc1_opt1", "stopkontak / colokan listrik", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u214_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s6_p1_m3_1", "逃", "táo", "melarikan diri / menghindari"),
            MatchPairItem("u214_s6_p1_m3_2", "逃跑", "táopǎo", "kabur / melarikan diri"),
            MatchPairItem("u214_s6_p1_m3_3", "插座", "chāzuò", "stopkontak / colokan listrik")
        )
    ),

    Exercise(
        id = "u214_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melarikan diri / menghindari",
        sentenceWithBlank = "逃 (________)",
        targetHanzi = "逃",
        targetPinyin = "táo",
        correctAnswer = "tao",
        keyboardKeys = listOf("t", "a", "o", "e", "i", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "逃"
    ),

    Exercise(
        id = "u214_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabur / melarikan diri",
        sentenceWithBlank = "逃跑 (________)",
        targetHanzi = "逃跑",
        targetPinyin = "táopǎo",
        correctAnswer = "taopao",
        keyboardKeys = listOf("t", "a", "o", "p", "e", "i", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "逃跑"
    ),

    Exercise(
        id = "u214_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 困难 不能 逃 要 勇敢 面对",
        targetPinyin = "Yùdào kùnnan bùnéng táo yào yǒnggǎn miànduì",
        targetTranslation = "Menghadapi kesulitan tidak boleh lari, harus berani hadapi.",
        correctAnswer = "Menghadapi kesulitan tidak boleh lari, harus berani hadapi.",
        audioToSpeak = "遇到困难不能逃要勇敢面对",
        options = listOf(
            "Menghadapi kesulitan tidak boleh lari, harus berani hadapi.",
            "Dalam kerja tim harus mematuhi pengaturan bersama.",
            "Obat flu ini harap diminum dengan air hangat setelah makan.",
            "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis."
        )
    ),

    Exercise(
        id = "u214_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小偷 刚 想 逃跑 就 被 保安 拦住 了",
        targetPinyin = "Xiǎotōu gāng xiǎng táopǎo jiù bèi bǎo’ān lánzhù le",
        targetTranslation = "Pencuri baru hendak kabur langsung dihadang satpam.",
        correctAnswer = "Pencuri baru hendak kabur langsung dihadang satpam.",
        illustrationRes = 0,
        audioToSpeak = "小偷刚想逃跑就被保安拦住了",
        options = listOf(
            "Pencuri baru hendak kabur langsung dihadang satpam.",
            "Menghadapi kesulitan tidak boleh lari, harus berani hadapi.",
            "Di samping kepala tempat tidur ada stopkontak untuk mengisi daya.",
            "Saat tangan basah jangan sekali-kali menyentuh stopkontak listrik."
        )
    ),

    Exercise(
        id = "u214_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi kesulitan tidak boleh lari, harus berani hadapi.",
        targetHanzi = "遇到 困难 不能 逃 要 勇敢 面对",
        targetPinyin = "Yùdào kùnnan bùnéng táo yào yǒnggǎn miànduì",
        wordChips = listOf("勇敢:yǒnggǎn", "不能:bùnéng", "逃:táo", "遇到:Yùdào", "要:yào", "困难:kùnnan", "面对:miànduì"),
        correctAnswer = "遇到,困难,不能,逃,要,勇敢,面对",
        illustrationRes = 0,
        audioToSpeak = "遇到困难不能逃要勇敢面对"
    ),

    Exercise(
        id = "u214_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pencuri baru hendak kabur langsung dihadang satpam.",
        targetHanzi = "小偷 刚 想 逃跑 就 被 保安 拦住 了",
        targetPinyin = "Xiǎotōu gāng xiǎng táopǎo jiù bèi bǎo’ān lánzhù le",
        wordChips = listOf("了:le", "想:xiǎng", "被:bèi", "刚:gāng", "保安:bǎo’ān", "拦住:lánzhù", "逃跑:táopǎo", "就:jiù", "小偷:Xiǎotōu"),
        correctAnswer = "小偷,刚,想,逃跑,就,被,保安,拦住,了",
        audioToSpeak = "小偷刚想逃跑就被保安拦住了"
    )
)

val bab214Stage6Part2Exercises = listOf(
    Exercise(
        id = "u214_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逃跑",
        targetPinyin = "táopǎo",
        targetTranslation = "kabur / melarikan diri",
        correctAnswer = "kabur / melarikan diri",
        audioToSpeak = "逃跑",
        pictureOptions = listOf(
            PictureOption("u214_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u214_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u214_s6_p2_opt1_1", "kabur / melarikan diri", "", R.drawable.art_trans_go, true),
            PictureOption("u214_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u214_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "插座",
        targetPinyin = "chāzuò",
        targetTranslation = "stopkontak / colokan listrik",
        correctAnswer = "stopkontak / colokan listrik",
        audioToSpeak = "插座",
        pictureOptions = listOf(
            PictureOption("u214_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u214_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u214_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u214_s6_p2_opt2_1", "stopkontak / colokan listrik", "", R.drawable.art_fam_room, true)
        )
    ),

    Exercise(
        id = "u214_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逃",
        targetPinyin = "táo",
        targetTranslation = "melarikan diri / menghindari",
        correctAnswer = "melarikan diri / menghindari",
        audioToSpeak = "逃",
        pictureOptions = listOf(
            PictureOption("u214_s6_p2_q3_pc1_opt2", "melarikan diri / menghindari", "", R.drawable.art_trans_go, true),
            PictureOption("u214_s6_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u214_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u214_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u214_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s6_p2_m3_1", "逃", "táo", "melarikan diri / menghindari"),
            MatchPairItem("u214_s6_p2_m3_2", "逃跑", "táopǎo", "kabur / melarikan diri"),
            MatchPairItem("u214_s6_p2_m3_3", "插座", "chāzuò", "stopkontak / colokan listrik")
        )
    ),

    Exercise(
        id = "u214_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabur / melarikan diri",
        sentenceWithBlank = "逃跑 (________)",
        targetHanzi = "逃跑",
        targetPinyin = "táopǎo",
        correctAnswer = "taopao",
        keyboardKeys = listOf("t", "a", "o", "p", "e", "i", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "逃跑"
    ),

    Exercise(
        id = "u214_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stopkontak / colokan listrik",
        sentenceWithBlank = "插座 (________)",
        targetHanzi = "插座",
        targetPinyin = "chāzuò",
        correctAnswer = "chazuo",
        keyboardKeys = listOf("c", "h", "a", "z", "u", "o", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "插座"
    ),

    Exercise(
        id = "u214_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "床头 旁边 有 一 个 可以 充电 的 插座",
        targetPinyin = "Chuángtóu pángbiān yǒu yí gè kěyǐ chōngdiàn de chāzuò",
        targetTranslation = "Di samping kepala tempat tidur ada stopkontak untuk mengisi daya.",
        correctAnswer = "Di samping kepala tempat tidur ada stopkontak untuk mengisi daya.",
        audioToSpeak = "床头旁边有一个可以充电的插座",
        options = listOf(
            "Di samping kepala tempat tidur ada stopkontak untuk mengisi daya.",
            "Obat flu ini harap diminum dengan air hangat setelah makan.",
            "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis.",
            "Bepergian wisata, keselamatan adalah faktor utama."
        )
    ),

    Exercise(
        id = "u214_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "手 湿 的 时候 千万 不要 碰 电源 插座",
        targetPinyin = "Shǒu shī de shíhou qiānwàn búyào pèng diànyuán chāzuò",
        targetTranslation = "Saat tangan basah jangan sekali-kali menyentuh stopkontak listrik.",
        correctAnswer = "Saat tangan basah jangan sekali-kali menyentuh stopkontak listrik.",
        illustrationRes = 0,
        audioToSpeak = "手湿的时候千万不要碰电源插座",
        options = listOf(
            "Saat tangan basah jangan sekali-kali menyentuh stopkontak listrik.",
            "Pencuri baru hendak kabur langsung dihadang satpam.",
            "Di samping kepala tempat tidur ada stopkontak untuk mengisi daya.",
            "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara."
        )
    ),

    Exercise(
        id = "u214_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di samping kepala tempat tidur ada stopkontak untuk mengisi daya.",
        targetHanzi = "床头 旁边 有 一 个 可以 充电 的 插座",
        targetPinyin = "Chuángtóu pángbiān yǒu yí gè kěyǐ chōngdiàn de chāzuò",
        wordChips = listOf("的:de", "旁边:pángbiān", "充电:chōngdiàn", "一:yí", "插座:chāzuò", "可以:kěyǐ", "有:yǒu", "个:gè", "床头:Chuángtóu"),
        correctAnswer = "床头,旁边,有,一,个,可以,充电,的,插座",
        illustrationRes = 0,
        audioToSpeak = "床头旁边有一个可以充电的插座"
    ),

    Exercise(
        id = "u214_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat tangan basah jangan sekali-kali menyentuh stopkontak listrik.",
        targetHanzi = "手 湿 的 时候 千万 不要 碰 电源 插座",
        targetPinyin = "Shǒu shī de shíhou qiānwàn búyào pèng diànyuán chāzuò",
        wordChips = listOf("湿:shī", "插座:chāzuò", "的:de", "电源:diànyuán", "手:Shǒu", "碰:pèng", "不要:búyào", "时候:shíhou", "千万:qiānwàn"),
        correctAnswer = "手,湿,的,时候,千万,不要,碰,电源,插座",
        audioToSpeak = "手湿的时候千万不要碰电源插座"
    )
)
