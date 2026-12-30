package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab210Stage4Part1Exercises = listOf(
    Exercise(
        id = "u210_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "楼道里的消防通道严禁堆放杂物",
        targetPinyin = "Lóudào lǐ de xiāofáng tōngdào yánjìn duīfàng záwù",
        targetTranslation = "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
        dialogueSpeakerText = "消费满一百元可以免运费",
        dialogueSpeakerPinyin = "Xiāofèi mǎn yìbǎi yuán kěyǐ miǎn yùnfèi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "里:lǐ", "杂物:záwù", "通道:tōngdào", "楼道:Lóudào", "堆放:duīfàng", "严禁:yánjìn", "消防:xiāofáng"),
        correctAnswer = "楼道,里,的,消防,通道,严禁,堆放,杂物",
        audioToSpeak = "楼道里的消防通道严禁堆放杂物"
    ),
    Exercise(
        id = "u210_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "消费满一百元可以免运费",
        targetPinyin = "Xiāofèi mǎn yìbǎi yuán kěyǐ miǎn yùnfèi",
        targetTranslation = "Belanja mencapai seratus yuan bebas ongkos kirim.",
        dialogueSpeakerText = "楼道里的消防通道严禁堆放杂物",
        dialogueSpeakerPinyin = "Lóudào lǐ de xiāofáng tōngdào yánjìn duīfàng záwù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("消费:Xiāofèi", "运费:yùnfèi", "免:miǎn", "一百:yìbǎi", "元:yuán", "可以:kěyǐ", "满:mǎn"),
        correctAnswer = "消费,满,一百,元,可以,免,运费",
        audioToSpeak = "消费满一百元可以免运费"
    ),
    Exercise(
        id = "u210_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "楼道里的消防通道严禁堆放杂物",
        targetPinyin = "Lóudào lǐ de xiāofáng tōngdào yánjìn duīfàng záwù",
        targetTranslation = "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
        sentenceWithBlank = "____ 里 的 消防 通道 严禁 堆放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("楼道:Lóudào", "杂物:záwù", "的:de", "里:lǐ"),
        correctAnswer = "楼道,杂物",
        audioToSpeak = "楼道里的消防通道严禁堆放杂物"
    ),
    Exercise(
        id = "u210_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "消费满一百元可以免运费",
        targetPinyin = "Xiāofèi mǎn yìbǎi yuán kěyǐ miǎn yùnfèi",
        targetTranslation = "Belanja mencapai seratus yuan bebas ongkos kirim.",
        sentenceWithBlank = "____ 满 一百 元 可以 免 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("消费:Xiāofèi", "运费:yùnfèi", "免:miǎn", "一百:yìbǎi"),
        correctAnswer = "消费,运费",
        audioToSpeak = "消费满一百元可以免运费"
    ),
    Exercise(
        id = "u210_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消防",
        targetPinyin = "xiāofáng",
        targetTranslation = "pemadam kebakaran",
        correctAnswer = "pemadam kebakaran",
        audioToSpeak = "消防",
        pictureOptions = listOf(
            PictureOption("u210_s4_p1_opt1_1", "pemadam kebakaran", "", R.drawable.art_weather_hot, true),
            PictureOption("u210_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u210_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u210_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u210_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "免",
        targetPinyin = "miǎn",
        targetTranslation = "bebas / menghindari",
        correctAnswer = "bebas / menghindari",
        audioToSpeak = "免",
        pictureOptions = listOf(
            PictureOption("u210_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u210_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u210_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u210_s4_p1_opt2_1", "bebas / menghindari", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u210_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难免",
        targetPinyin = "nánmiǎn",
        targetTranslation = "tak terhindarkan",
        correctAnswer = "tak terhindarkan",
        audioToSpeak = "难免",
        pictureOptions = listOf(
            PictureOption("u210_s4_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u210_s4_p1_q3_pc1_opt1", "tak terhindarkan", "", R.drawable.art_med_healthy, true),
            PictureOption("u210_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u210_s4_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u210_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s4_p1_m3_1", "消防", "xiāofáng", "pemadam kebakaran"),
            MatchPairItem("u210_s4_p1_m3_2", "免", "miǎn", "bebas / menghindari"),
            MatchPairItem("u210_s4_p1_m3_3", "难免", "nánmiǎn", "tak terhindarkan")
        )
    ),

    Exercise(
        id = "u210_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemadam kebakaran",
        sentenceWithBlank = "消防 (________)",
        targetHanzi = "消防",
        targetPinyin = "xiāofáng",
        correctAnswer = "xiaofang",
        keyboardKeys = listOf("x", "i", "a", "o", "f", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "消防"
    ),

    Exercise(
        id = "u210_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bebas / menghindari",
        sentenceWithBlank = "免 (________)",
        targetHanzi = "免",
        targetPinyin = "miǎn",
        correctAnswer = "mian",
        keyboardKeys = listOf("m", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "免"
    ),

    Exercise(
        id = "u210_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "楼道 里 的 消防 通道 严禁 堆放 杂物",
        targetPinyin = "Lóudào lǐ de xiāofáng tōngdào yánjìn duīfàng záwù",
        targetTranslation = "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
        correctAnswer = "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
        audioToSpeak = "楼道里的消防通道严禁堆放杂物",
        options = listOf(
            "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
            "Berenang setengah jam bisa membakar banyak kalori.",
            "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.",
            "Berendam air hangat sangat efektif menghilangkan lelah seharian."
        )
    ),

    Exercise(
        id = "u210_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "消费 满 一百 元 可以 免 运费",
        targetPinyin = "Xiāofèi mǎn yìbǎi yuán kěyǐ miǎn yùnfèi",
        targetTranslation = "Belanja mencapai seratus yuan bebas ongkos kirim.",
        correctAnswer = "Belanja mencapai seratus yuan bebas ongkos kirim.",
        illustrationRes = 0,
        audioToSpeak = "消费满一百元可以免运费",
        options = listOf(
            "Belanja mencapai seratus yuan bebas ongkos kirim.",
            "Sekolah setiap semester mengadakan latihan pemadam kebakaran.",
            "Saya sudah memesan restoran untuk besok pukul enam sore.",
            "Hasil pertandingan benar-benar di luar dugaan semua orang."
        )
    ),

    Exercise(
        id = "u210_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalur pemadam kebakaran di lorong dilarang ditaruh barang.",
        targetHanzi = "楼道 里 的 消防 通道 严禁 堆放 杂物",
        targetPinyin = "Lóudào lǐ de xiāofáng tōngdào yánjìn duīfàng záwù",
        wordChips = listOf("的:de", "里:lǐ", "杂物:záwù", "通道:tōngdào", "楼道:Lóudào", "堆放:duīfàng", "严禁:yánjìn", "消防:xiāofáng"),
        correctAnswer = "楼道,里,的,消防,通道,严禁,堆放,杂物",
        illustrationRes = 0,
        audioToSpeak = "楼道里的消防通道严禁堆放杂物"
    ),

    Exercise(
        id = "u210_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belanja mencapai seratus yuan bebas ongkos kirim.",
        targetHanzi = "消费 满 一百 元 可以 免 运费",
        targetPinyin = "Xiāofèi mǎn yìbǎi yuán kěyǐ miǎn yùnfèi",
        wordChips = listOf("消费:Xiāofèi", "运费:yùnfèi", "免:miǎn", "一百:yìbǎi", "元:yuán", "可以:kěyǐ", "满:mǎn"),
        correctAnswer = "消费,满,一百,元,可以,免,运费",
        audioToSpeak = "消费满一百元可以免运费"
    )
)

val bab210Stage4Part2Exercises = listOf(
    Exercise(
        id = "u210_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "免",
        targetPinyin = "miǎn",
        targetTranslation = "bebas / menghindari",
        correctAnswer = "bebas / menghindari",
        audioToSpeak = "免",
        pictureOptions = listOf(
            PictureOption("u210_s4_p2_opt1_1", "bebas / menghindari", "", R.drawable.art_med_healthy, true),
            PictureOption("u210_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u210_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u210_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u210_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难免",
        targetPinyin = "nánmiǎn",
        targetTranslation = "tak terhindarkan",
        correctAnswer = "tak terhindarkan",
        audioToSpeak = "难免",
        pictureOptions = listOf(
            PictureOption("u210_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u210_s4_p2_opt2_1", "tak terhindarkan", "", R.drawable.art_med_healthy, true),
            PictureOption("u210_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u210_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u210_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消防",
        targetPinyin = "xiāofáng",
        targetTranslation = "pemadam kebakaran",
        correctAnswer = "pemadam kebakaran",
        audioToSpeak = "消防",
        pictureOptions = listOf(
            PictureOption("u210_s4_p2_q3_pc1_opt2", "pemadam kebakaran", "", R.drawable.art_weather_hot, true),
            PictureOption("u210_s4_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u210_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u210_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u210_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s4_p2_m3_1", "消防", "xiāofáng", "pemadam kebakaran"),
            MatchPairItem("u210_s4_p2_m3_2", "免", "miǎn", "bebas / menghindari"),
            MatchPairItem("u210_s4_p2_m3_3", "难免", "nánmiǎn", "tak terhindarkan")
        )
    ),

    Exercise(
        id = "u210_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bebas / menghindari",
        sentenceWithBlank = "免 (________)",
        targetHanzi = "免",
        targetPinyin = "miǎn",
        correctAnswer = "mian",
        keyboardKeys = listOf("m", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "免"
    ),

    Exercise(
        id = "u210_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak terhindarkan",
        sentenceWithBlank = "难免 (________)",
        targetHanzi = "难免",
        targetPinyin = "nánmiǎn",
        correctAnswer = "nanmian",
        keyboardKeys = listOf("n", "a", "m", "i", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "难免"
    ),

    Exercise(
        id = "u210_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "第一次 做 演讲 难免 会 有点 紧张",
        targetPinyin = "Dìyīcì zuò yǎnjiǎng nánmiǎn huì yǒudiǎn jǐnzhāng",
        targetTranslation = "Pertama kali berpidato wajar saja sedikit gugup.",
        correctAnswer = "Pertama kali berpidato wajar saja sedikit gugup.",
        audioToSpeak = "第一次做演讲难免会有点紧张",
        options = listOf(
            "Pertama kali berpidato wajar saja sedikit gugup.",
            "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.",
            "Berendam air hangat sangat efektif menghilangkan lelah seharian.",
            "Jalur pemadam kebakaran di lorong dilarang ditaruh barang."
        )
    ),

    Exercise(
        id = "u210_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 每 学期 都 会 组织 一 次 消防 演练",
        targetPinyin = "Xuéxiào měi xuéqī dōu huì zǔzhī yí cì xiāofáng yǎnliàn",
        targetTranslation = "Sekolah setiap semester mengadakan latihan pemadam kebakaran.",
        correctAnswer = "Sekolah setiap semester mengadakan latihan pemadam kebakaran.",
        illustrationRes = 0,
        audioToSpeak = "学校每学期都会组织一次消防演练",
        options = listOf(
            "Sekolah setiap semester mengadakan latihan pemadam kebakaran.",
            "Saya sudah memesan restoran untuk besok pukul enam sore.",
            "Hasil pertandingan benar-benar di luar dugaan semua orang.",
            "Penjualan produk baru kali ini mencapai target yang diharapkan."
        )
    ),

    Exercise(
        id = "u210_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertama kali berpidato wajar saja sedikit gugup.",
        targetHanzi = "第一次 做 演讲 难免 会 有点 紧张",
        targetPinyin = "Dìyīcì zuò yǎnjiǎng nánmiǎn huì yǒudiǎn jǐnzhāng",
        wordChips = listOf("演讲:yǎnjiǎng", "有点:yǒudiǎn", "难免:nánmiǎn", "紧张:jǐnzhāng", "会:huì", "做:zuò", "第一次:Dìyīcì"),
        correctAnswer = "第一次,做,演讲,难免,会,有点,紧张",
        illustrationRes = 0,
        audioToSpeak = "第一次做演讲难免会有点紧张"
    ),

    Exercise(
        id = "u210_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah setiap semester mengadakan latihan pemadam kebakaran.",
        targetHanzi = "学校 每 学期 都 会 组织 一 次 消防 演练",
        targetPinyin = "Xuéxiào měi xuéqī dōu huì zǔzhī yí cì xiāofáng yǎnliàn",
        wordChips = listOf("次:cì", "每:měi", "学校:Xuéxiào", "会:huì", "组织:zǔzhī", "演练:yǎnliàn", "学期:xuéqī", "都:dōu", "一:yí", "消防:xiāofáng"),
        correctAnswer = "学校,每,学期,都,会,组织,一,次,消防,演练",
        audioToSpeak = "学校每学期都会组织一次消防演练"
    )
)
