package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab221Stage3Part1Exercises = listOf(
    Exercise(
        id = "u221_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学习语言需要持久的耐心和坚持",
        targetPinyin = "Xuéxí yǔyán xūyào chíjiǔ de nàixīn hé jiānchí",
        targetTranslation = "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
        dialogueSpeakerText = "持有学生证参观博物馆可以买半价票",
        dialogueSpeakerPinyin = "Chíyǒu xuéshengzhèng cānguān bówùguǎn kěyǐ mǎi bànjiàpiào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("语言:yǔyán", "学习:Xuéxí", "耐心:nàixīn", "持久:chíjiǔ", "坚持:jiānchí", "和:hé", "的:de", "需要:xūyào"),
        correctAnswer = "学习,语言,需要,持久,的,耐心,和,坚持",
        audioToSpeak = "学习语言需要持久的耐心和坚持"
    ),
    Exercise(
        id = "u221_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "持有学生证参观博物馆可以买半价票",
        targetPinyin = "Chíyǒu xuéshengzhèng cānguān bówùguǎn kěyǐ mǎi bànjiàpiào",
        targetTranslation = "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
        dialogueSpeakerText = "学习语言需要持久的耐心和坚持",
        dialogueSpeakerPinyin = "Xuéxí yǔyán xūyào chíjiǔ de nàixīn hé jiānchí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("买:mǎi", "参观:cānguān", "学生证:xuéshengzhèng", "半价票:bànjiàpiào", "可以:kěyǐ", "博物馆:bówùguǎn", "持有:Chíyǒu"),
        correctAnswer = "持有,学生证,参观,博物馆,可以,买,半价票",
        audioToSpeak = "持有学生证参观博物馆可以买半价票"
    ),
    Exercise(
        id = "u221_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学习语言需要持久的耐心和坚持",
        targetPinyin = "Xuéxí yǔyán xūyào chíjiǔ de nàixīn hé jiānchí",
        targetTranslation = "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
        sentenceWithBlank = "____ 语言 需要 持久 的 耐心 和 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学习:Xuéxí", "坚持:jiānchí", "语言:yǔyán", "耐心:nàixīn"),
        correctAnswer = "学习,坚持",
        audioToSpeak = "学习语言需要持久的耐心和坚持"
    ),
    Exercise(
        id = "u221_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "持有学生证参观博物馆可以买半价票",
        targetPinyin = "Chíyǒu xuéshengzhèng cānguān bówùguǎn kěyǐ mǎi bànjiàpiào",
        targetTranslation = "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
        sentenceWithBlank = "____ 学生证 参观 博物馆 可以 买 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("持有:Chíyǒu", "半价票:bànjiàpiào", "买:mǎi", "参观:cānguān"),
        correctAnswer = "持有,半价票",
        audioToSpeak = "持有学生证参观博物馆可以买半价票"
    ),
    Exercise(
        id = "u221_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "持久",
        targetPinyin = "chíjiǔ",
        targetTranslation = "tahan lama / berkelanjutan",
        correctAnswer = "tahan lama / berkelanjutan",
        audioToSpeak = "持久",
        pictureOptions = listOf(
            PictureOption("u221_s3_p1_opt1_1", "tahan lama / berkelanjutan", "", R.drawable.art_tour_passport, true),
            PictureOption("u221_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u221_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u221_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u221_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "持有",
        targetPinyin = "chíyǒu",
        targetTranslation = "memegang",
        correctAnswer = "memegang",
        audioToSpeak = "持有",
        pictureOptions = listOf(
            PictureOption("u221_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u221_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u221_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u221_s3_p1_opt2_1", "memegang", "", R.drawable.art_tour_passport, true)
        )
    ),

    Exercise(
        id = "u221_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摆放",
        targetPinyin = "bǎifàng",
        targetTranslation = "menata / meletakkan rapi",
        correctAnswer = "menata / meletakkan rapi",
        audioToSpeak = "摆放",
        pictureOptions = listOf(
            PictureOption("u221_s3_p1_q3_pc1_opt1", "meja", "", R.drawable.art_food_cake, false),
            PictureOption("u221_s3_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u221_s3_p1_q3_pc1_opt3", "menata / meletakkan rapi", "", R.drawable.art_fam_table, true),
            PictureOption("u221_s3_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u221_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s3_p1_m3_1", "持久", "chíjiǔ", "tahan lama / berkelanjutan"),
            MatchPairItem("u221_s3_p1_m3_2", "持有", "chíyǒu", "memegang"),
            MatchPairItem("u221_s3_p1_m3_3", "摆放", "bǎifàng", "menata / meletakkan rapi")
        )
    ),

    Exercise(
        id = "u221_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahan lama / berkelanjutan",
        sentenceWithBlank = "持久 (________)",
        targetHanzi = "持久",
        targetPinyin = "chíjiǔ",
        correctAnswer = "chijiu",
        keyboardKeys = listOf("c", "h", "i", "j", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "持久"
    ),

    Exercise(
        id = "u221_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memegang",
        sentenceWithBlank = "持有 (________)",
        targetHanzi = "持有",
        targetPinyin = "chíyǒu",
        correctAnswer = "chiyou",
        keyboardKeys = listOf("c", "h", "i", "y", "o", "u", "a", "e", "n", "g", "s", "t"),
        audioToSpeak = "持有"
    ),

    Exercise(
        id = "u221_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 语言 需要 持久 的 耐心 和 坚持",
        targetPinyin = "Xuéxí yǔyán xūyào chíjiǔ de nàixīn hé jiānchí",
        targetTranslation = "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
        correctAnswer = "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
        audioToSpeak = "学习语言需要持久的耐心和坚持",
        options = listOf(
            "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
            "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
            "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
            "Buku-buku di rak tertata sangat rapi."
        )
    ),

    Exercise(
        id = "u221_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "持有 学生证 参观 博物馆 可以 买 半价票",
        targetPinyin = "Chíyǒu xuéshengzhèng cānguān bówùguǎn kěyǐ mǎi bànjiàpiào",
        targetTranslation = "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
        correctAnswer = "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
        illustrationRes = 0,
        audioToSpeak = "持有学生证参观博物馆可以买半价票",
        options = listOf(
            "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
            "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
            "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
            "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu."
        )
    ),

    Exercise(
        id = "u221_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
        targetHanzi = "学习 语言 需要 持久 的 耐心 和 坚持",
        targetPinyin = "Xuéxí yǔyán xūyào chíjiǔ de nàixīn hé jiānchí",
        wordChips = listOf("语言:yǔyán", "学习:Xuéxí", "耐心:nàixīn", "持久:chíjiǔ", "坚持:jiānchí", "和:hé", "的:de", "需要:xūyào"),
        correctAnswer = "学习,语言,需要,持久,的,耐心,和,坚持",
        illustrationRes = 0,
        audioToSpeak = "学习语言需要持久的耐心和坚持"
    ),

    Exercise(
        id = "u221_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
        targetHanzi = "持有 学生证 参观 博物馆 可以 买 半价票",
        targetPinyin = "Chíyǒu xuéshengzhèng cānguān bówùguǎn kěyǐ mǎi bànjiàpiào",
        wordChips = listOf("买:mǎi", "参观:cānguān", "学生证:xuéshengzhèng", "半价票:bànjiàpiào", "可以:kěyǐ", "博物馆:bówùguǎn", "持有:Chíyǒu"),
        correctAnswer = "持有,学生证,参观,博物馆,可以,买,半价票",
        audioToSpeak = "持有学生证参观博物馆可以买半价票"
    )
)

val bab221Stage3Part2Exercises = listOf(
    Exercise(
        id = "u221_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "持有",
        targetPinyin = "chíyǒu",
        targetTranslation = "memegang",
        correctAnswer = "memegang",
        audioToSpeak = "持有",
        pictureOptions = listOf(
            PictureOption("u221_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u221_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u221_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u221_s3_p2_opt1_1", "memegang", "", R.drawable.art_tour_passport, true)
        )
    ),

    Exercise(
        id = "u221_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摆放",
        targetPinyin = "bǎifàng",
        targetTranslation = "menata / meletakkan rapi",
        correctAnswer = "menata / meletakkan rapi",
        audioToSpeak = "摆放",
        pictureOptions = listOf(
            PictureOption("u221_s3_p2_opt2_3", "meja", "", R.drawable.art_food_cake, false),
            PictureOption("u221_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u221_s3_p2_opt2_1", "menata / meletakkan rapi", "", R.drawable.art_fam_table, true),
            PictureOption("u221_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u221_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "持久",
        targetPinyin = "chíjiǔ",
        targetTranslation = "tahan lama / berkelanjutan",
        correctAnswer = "tahan lama / berkelanjutan",
        audioToSpeak = "持久",
        pictureOptions = listOf(
            PictureOption("u221_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u221_s3_p2_q3_pc1_opt1", "tahan lama / berkelanjutan", "", R.drawable.art_tour_passport, true),
            PictureOption("u221_s3_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u221_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u221_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s3_p2_m3_1", "持久", "chíjiǔ", "tahan lama / berkelanjutan"),
            MatchPairItem("u221_s3_p2_m3_2", "持有", "chíyǒu", "memegang"),
            MatchPairItem("u221_s3_p2_m3_3", "摆放", "bǎifàng", "menata / meletakkan rapi")
        )
    ),

    Exercise(
        id = "u221_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memegang",
        sentenceWithBlank = "持有 (________)",
        targetHanzi = "持有",
        targetPinyin = "chíyǒu",
        correctAnswer = "chiyou",
        keyboardKeys = listOf("c", "h", "i", "y", "o", "u", "a", "e", "n", "g", "s", "t"),
        audioToSpeak = "持有"
    ),

    Exercise(
        id = "u221_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menata / meletakkan rapi",
        sentenceWithBlank = "摆放 (________)",
        targetHanzi = "摆放",
        targetPinyin = "bǎifàng",
        correctAnswer = "baifang",
        keyboardKeys = listOf("b", "a", "i", "f", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "摆放"
    ),

    Exercise(
        id = "u221_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书架 上 的 书 摆放 得 整整齐齐",
        targetPinyin = "Shūjià shàng de shū bǎifàng de zhěngzhěngqíqí",
        targetTranslation = "Buku-buku di rak tertata sangat rapi.",
        correctAnswer = "Buku-buku di rak tertata sangat rapi.",
        audioToSpeak = "书架上的书摆放得整整齐齐",
        options = listOf(
            "Buku-buku di rak tertata sangat rapi.",
            "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
            "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
            "Daya tahan baterai ini sangat awet."
        )
    ),

    Exercise(
        id = "u221_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这款 电池 的 续航 能力 非常 持久",
        targetPinyin = "Zhèkuǎn diànchí de xùháng nénglì fēicháng chíjiǔ",
        targetTranslation = "Daya tahan baterai ini sangat awet.",
        correctAnswer = "Daya tahan baterai ini sangat awet.",
        illustrationRes = 0,
        audioToSpeak = "这款电池的续航能力非常持久",
        options = listOf(
            "Daya tahan baterai ini sangat awet.",
            "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
            "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu.",
            "Jangan membesar-besarkan kekurangan kecil orang lain."
        )
    ),

    Exercise(
        id = "u221_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku-buku di rak tertata sangat rapi.",
        targetHanzi = "书架 上 的 书 摆放 得 整整齐齐",
        targetPinyin = "Shūjià shàng de shū bǎifàng de zhěngzhěngqíqí",
        wordChips = listOf("上:shàng", "整整齐齐:zhěngzhěngqíqí", "书架:Shūjià", "得:de", "摆放:bǎifàng", "书:shū", "的:de"),
        correctAnswer = "书架,上,的,书,摆放,得,整整齐齐",
        illustrationRes = 0,
        audioToSpeak = "书架上的书摆放得整整齐齐"
    ),

    Exercise(
        id = "u221_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daya tahan baterai ini sangat awet.",
        targetHanzi = "这款 电池 的 续航 能力 非常 持久",
        targetPinyin = "Zhèkuǎn diànchí de xùháng nénglì fēicháng chíjiǔ",
        wordChips = listOf("能力:nénglì", "这款:Zhèkuǎn", "电池:diànchí", "续航:xùháng", "持久:chíjiǔ", "非常:fēicháng", "的:de"),
        correctAnswer = "这款,电池,的,续航,能力,非常,持久",
        audioToSpeak = "这款电池的续航能力非常持久"
    )
)
