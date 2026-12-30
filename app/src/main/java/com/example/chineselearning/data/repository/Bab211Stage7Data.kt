package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab211Stage7Part1Exercises = listOf(
    Exercise(
        id = "u211_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷年轻时曾在部队当过兵",
        targetPinyin = "Yéye niánqīng shí céng zài bùduì dāng guo bīng",
        targetTranslation = "Kakek waktu muda pernah menjadi prajurit di tentara.",
        dialogueSpeakerText = "小狗看到主人回家高兴地扑了上来",
        dialogueSpeakerPinyin = "Xiǎogǒu kàndào zhǔrén huíjiā gāoxìng de pū le shànglái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "当:dāng", "时:shí", "部队:bùduì", "曾:céng", "年轻:niánqīng", "过:guo", "兵:bīng", "爷爷:Yéye"),
        correctAnswer = "爷爷,年轻,时,曾,在,部队,当,过,兵",
        audioToSpeak = "爷爷年轻时曾在部队当过兵"
    ),
    Exercise(
        id = "u211_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小狗看到主人回家高兴地扑了上来",
        targetPinyin = "Xiǎogǒu kàndào zhǔrén huíjiā gāoxìng de pū le shànglái",
        targetTranslation = "Anak anjing melihat pemilik pulang langsung menghambur gembira.",
        dialogueSpeakerText = "爷爷年轻时曾在部队当过兵",
        dialogueSpeakerPinyin = "Yéye niánqīng shí céng zài bùduì dāng guo bīng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看到:kàndào", "地:de", "高兴:gāoxìng", "小狗:Xiǎogǒu", "主人:zhǔrén", "回家:huíjiā", "上来:shànglái", "扑:pū", "了:le"),
        correctAnswer = "小狗,看到,主人,回家,高兴,地,扑,了,上来",
        audioToSpeak = "小狗看到主人回家高兴地扑了上来"
    ),
    Exercise(
        id = "u211_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷年轻时曾在部队当过兵",
        targetPinyin = "Yéye niánqīng shí céng zài bùduì dāng guo bīng",
        targetTranslation = "Kakek waktu muda pernah menjadi prajurit di tentara.",
        sentenceWithBlank = "____ 年轻 时 曾 在 部队 当 过 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "兵:bīng", "在:zài", "当:dāng"),
        correctAnswer = "爷爷,兵",
        audioToSpeak = "爷爷年轻时曾在部队当过兵"
    ),
    Exercise(
        id = "u211_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小狗看到主人回家高兴地扑了上来",
        targetPinyin = "Xiǎogǒu kàndào zhǔrén huíjiā gāoxìng de pū le shànglái",
        targetTranslation = "Anak anjing melihat pemilik pulang langsung menghambur gembira.",
        sentenceWithBlank = "____ 看到 主人 回家 高兴 地 扑 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小狗:Xiǎogǒu", "上来:shànglái", "看到:kàndào", "地:de"),
        correctAnswer = "小狗,上来",
        audioToSpeak = "小狗看到主人回家高兴地扑了上来"
    ),
    Exercise(
        id = "u211_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兵",
        targetPinyin = "bīng",
        targetTranslation = "prajurit / tentara",
        correctAnswer = "prajurit / tentara",
        audioToSpeak = "兵",
        pictureOptions = listOf(
            PictureOption("u211_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u211_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u211_s7_p1_opt1_1", "prajurit / tentara", "", R.drawable.art_person_single, true),
            PictureOption("u211_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u211_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扑",
        targetPinyin = "pū",
        targetTranslation = "menghambur / menerjang",
        correctAnswer = "menghambur / menerjang",
        audioToSpeak = "扑",
        pictureOptions = listOf(
            PictureOption("u211_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u211_s7_p1_opt2_1", "menghambur / menerjang", "", R.drawable.art_hobby_painting, true),
            PictureOption("u211_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u211_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u211_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s7_p1_m3_1", "兵", "bīng", "prajurit / tentara"),
            MatchPairItem("u211_s7_p1_m3_2", "扑", "pū", "menghambur / menerjang")
        )
    ),

    Exercise(
        id = "u211_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prajurit / tentara",
        sentenceWithBlank = "兵 (________)",
        targetHanzi = "兵",
        targetPinyin = "bīng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "兵"
    ),

    Exercise(
        id = "u211_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghambur / menerjang",
        sentenceWithBlank = "扑 (________)",
        targetHanzi = "扑",
        targetPinyin = "pū",
        correctAnswer = "pu",
        keyboardKeys = listOf("p", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "扑"
    ),

    Exercise(
        id = "u211_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 年轻 时 曾 在 部队 当 过 兵",
        targetPinyin = "Yéye niánqīng shí céng zài bùduì dāng guo bīng",
        targetTranslation = "Kakek waktu muda pernah menjadi prajurit di tentara.",
        correctAnswer = "Kakek waktu muda pernah menjadi prajurit di tentara.",
        audioToSpeak = "爷爷年轻时曾在部队当过兵",
        options = listOf(
            "Kakek waktu muda pernah menjadi prajurit di tentara.",
            "Cara guru mengajar penuh keseruan, semua murid suka menyimak.",
            "Mendengarkan musik adalah cara bagus mengatur emosi.",
            "Sistem jaminan kesehatan kota ini sangat lengkap."
        )
    ),

    Exercise(
        id = "u211_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小狗 看到 主人 回家 高兴 地 扑 了 上来",
        targetPinyin = "Xiǎogǒu kàndào zhǔrén huíjiā gāoxìng de pū le shànglái",
        targetTranslation = "Anak anjing melihat pemilik pulang langsung menghambur gembira.",
        correctAnswer = "Anak anjing melihat pemilik pulang langsung menghambur gembira.",
        illustrationRes = 0,
        audioToSpeak = "小狗看到主人回家高兴地扑了上来",
        options = listOf(
            "Anak anjing melihat pemilik pulang langsung menghambur gembira.",
            "Belakangan pasokan sayur melimpah, harganya turun cukup banyak.",
            "Kakek waktu muda pernah menjadi prajurit di tentara.",
            "Membuka pintu, hawa hangat langsung menerpa wajah."
        )
    ),

    Exercise(
        id = "u211_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek waktu muda pernah menjadi prajurit di tentara.",
        targetHanzi = "爷爷 年轻 时 曾 在 部队 当 过 兵",
        targetPinyin = "Yéye niánqīng shí céng zài bùduì dāng guo bīng",
        wordChips = listOf("在:zài", "当:dāng", "时:shí", "部队:bùduì", "曾:céng", "年轻:niánqīng", "过:guo", "兵:bīng", "爷爷:Yéye"),
        correctAnswer = "爷爷,年轻,时,曾,在,部队,当,过,兵",
        illustrationRes = 0,
        audioToSpeak = "爷爷年轻时曾在部队当过兵"
    ),

    Exercise(
        id = "u211_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak anjing melihat pemilik pulang langsung menghambur gembira.",
        targetHanzi = "小狗 看到 主人 回家 高兴 地 扑 了 上来",
        targetPinyin = "Xiǎogǒu kàndào zhǔrén huíjiā gāoxìng de pū le shànglái",
        wordChips = listOf("看到:kàndào", "地:de", "高兴:gāoxìng", "小狗:Xiǎogǒu", "主人:zhǔrén", "回家:huíjiā", "上来:shànglái", "扑:pū", "了:le"),
        correctAnswer = "小狗,看到,主人,回家,高兴,地,扑,了,上来",
        audioToSpeak = "小狗看到主人回家高兴地扑了上来"
    )
)

val bab211Stage7Part2Exercises = listOf(
    Exercise(
        id = "u211_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扑",
        targetPinyin = "pū",
        targetTranslation = "menghambur / menerjang",
        correctAnswer = "menghambur / menerjang",
        audioToSpeak = "扑",
        pictureOptions = listOf(
            PictureOption("u211_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u211_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u211_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u211_s7_p2_opt1_1", "menghambur / menerjang", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u211_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兵",
        targetPinyin = "bīng",
        targetTranslation = "prajurit / tentara",
        correctAnswer = "prajurit / tentara",
        audioToSpeak = "兵",
        pictureOptions = listOf(
            PictureOption("u211_s7_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u211_s7_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u211_s7_p2_q2_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u211_s7_p2_q2_pc1_opt2", "prajurit / tentara", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u211_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s7_p2_m2_1", "兵", "bīng", "prajurit / tentara"),
            MatchPairItem("u211_s7_p2_m2_2", "扑", "pū", "menghambur / menerjang")
        )
    ),

    Exercise(
        id = "u211_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghambur / menerjang",
        sentenceWithBlank = "扑 (________)",
        targetHanzi = "扑",
        targetPinyin = "pū",
        correctAnswer = "pu",
        keyboardKeys = listOf("p", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "扑"
    ),

    Exercise(
        id = "u211_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "打开 门 一 股 暖气 扑 面 而 来",
        targetPinyin = "Dǎkāi mén yì gǔ nuǎnqì pū miàn ér lái",
        targetTranslation = "Membuka pintu, hawa hangat langsung menerpa wajah.",
        correctAnswer = "Membuka pintu, hawa hangat langsung menerpa wajah.",
        audioToSpeak = "打开门一股暖气扑面而来",
        options = listOf(
            "Membuka pintu, hawa hangat langsung menerpa wajah.",
            "Mendengarkan musik adalah cara bagus mengatur emosi.",
            "Sistem jaminan kesehatan kota ini sangat lengkap.",
            "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat."
        )
    ),

    Exercise(
        id = "u211_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "表哥 大学 毕业 后 报名 参军 当 兵 了",
        targetPinyin = "Biǎogē dàxué bìyè hòu bàomíng cānjūn dāng bīng le",
        targetTranslation = "Sepupu laki-laki setelah lulus kuliah mendaftar jadi tentara.",
        correctAnswer = "Sepupu laki-laki setelah lulus kuliah mendaftar jadi tentara.",
        illustrationRes = 0,
        audioToSpeak = "表哥大学毕业后报名参军当兵了",
        options = listOf(
            "Sepupu laki-laki setelah lulus kuliah mendaftar jadi tentara.",
            "Kakek waktu muda pernah menjadi prajurit di tentara.",
            "Anak anjing melihat pemilik pulang langsung menghambur gembira.",
            "Membuka pintu, hawa hangat langsung menerpa wajah."
        )
    ),

    Exercise(
        id = "u211_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membuka pintu, hawa hangat langsung menerpa wajah.",
        targetHanzi = "打开 门 一 股 暖气 扑 面 而 来",
        targetPinyin = "Dǎkāi mén yì gǔ nuǎnqì pū miàn ér lái",
        wordChips = listOf("一:yì", "打开:Dǎkāi", "面:miàn", "而:ér", "股:gǔ", "扑:pū", "暖气:nuǎnqì", "门:mén", "来:lái"),
        correctAnswer = "打开,门,一,股,暖气,扑,面,而,来",
        illustrationRes = 0,
        audioToSpeak = "打开门一股暖气扑面而来"
    ),

    Exercise(
        id = "u211_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepupu laki-laki setelah lulus kuliah mendaftar jadi tentara.",
        targetHanzi = "表哥 大学 毕业 后 报名 参军 当 兵 了",
        targetPinyin = "Biǎogē dàxué bìyè hòu bàomíng cānjūn dāng bīng le",
        wordChips = listOf("兵:bīng", "当:dāng", "后:hòu", "报名:bàomíng", "参军:cānjūn", "表哥:Biǎogē", "了:le", "毕业:bìyè", "大学:dàxué"),
        correctAnswer = "表哥,大学,毕业,后,报名,参军,当,兵,了",
        audioToSpeak = "表哥大学毕业后报名参军当兵了"
    )
)
