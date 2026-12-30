package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab196Stage5Part1Exercises = listOf(
    Exercise(
        id = "u196_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "低头看手机太久脖子很酸",
        targetPinyin = "Dītóu kàn shǒujī tài jiǔ bózi hěn suān",
        targetTranslation = "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
        dialogueSpeakerText = "昨天唱歌太多今天嗓子哑了",
        dialogueSpeakerPinyin = "Zuótiān chàng gē tài duō jīntiān sǎngzi yǎ le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "久:jiǔ", "手机:shǒujī", "太:tài", "低头:Dītóu", "看:kàn", "酸:suān", "脖子:bózi"),
        correctAnswer = "低头,看,手机,太,久,脖子,很,酸",
        audioToSpeak = "低头看手机太久脖子很酸"
    ),
    Exercise(
        id = "u196_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "昨天唱歌太多今天嗓子哑了",
        targetPinyin = "Zuótiān chàng gē tài duō jīntiān sǎngzi yǎ le",
        targetTranslation = "Kemarin terlalu banyak bernyanyi hari ini suara serak.",
        dialogueSpeakerText = "低头看手机太久脖子很酸",
        dialogueSpeakerPinyin = "Dītóu kàn shǒujī tài jiǔ bózi hěn suān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("唱:chàng", "嗓子:sǎngzi", "太:tài", "多:duō", "今天:jīntiān", "了:le", "昨天:Zuótiān", "哑:yǎ", "歌:gē"),
        correctAnswer = "昨天,唱,歌,太,多,今天,嗓子,哑,了",
        audioToSpeak = "昨天唱歌太多今天嗓子哑了"
    ),
    Exercise(
        id = "u196_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "低头看手机太久脖子很酸",
        targetPinyin = "Dītóu kàn shǒujī tài jiǔ bózi hěn suān",
        targetTranslation = "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
        sentenceWithBlank = "____ 看 手机 太 久 脖子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("低头:Dītóu", "酸:suān", "很:hěn", "久:jiǔ"),
        correctAnswer = "低头,酸",
        audioToSpeak = "低头看手机太久脖子很酸"
    ),
    Exercise(
        id = "u196_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "昨天唱歌太多今天嗓子哑了",
        targetPinyin = "Zuótiān chàng gē tài duō jīntiān sǎngzi yǎ le",
        targetTranslation = "Kemarin terlalu banyak bernyanyi hari ini suara serak.",
        sentenceWithBlank = "____ 唱 歌 太 多 今天 嗓子 哑 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("昨天:Zuótiān", "了:le", "唱:chàng", "嗓子:sǎngzi"),
        correctAnswer = "昨天,了",
        audioToSpeak = "昨天唱歌太多今天嗓子哑了"
    ),
    Exercise(
        id = "u196_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脖子",
        targetPinyin = "bózi",
        targetTranslation = "leher",
        correctAnswer = "leher",
        audioToSpeak = "脖子",
        pictureOptions = listOf(
            PictureOption("u196_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u196_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u196_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u196_s5_p1_opt1_1", "leher", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u196_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嗓子",
        targetPinyin = "sǎngzi",
        targetTranslation = "tenggorokan / suara",
        correctAnswer = "tenggorokan / suara",
        audioToSpeak = "嗓子",
        pictureOptions = listOf(
            PictureOption("u196_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u196_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u196_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u196_s5_p1_opt2_1", "tenggorokan / suara", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u196_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胡子",
        targetPinyin = "húzi",
        targetTranslation = "jenggot / kumis",
        correctAnswer = "jenggot / kumis",
        audioToSpeak = "胡子",
        pictureOptions = listOf(
            PictureOption("u196_s5_p1_q3_pc1_opt2", "jenggot / kumis", "", R.drawable.art_body_face, true),
            PictureOption("u196_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u196_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u196_s5_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u196_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s5_p1_m3_1", "脖子", "bózi", "leher"),
            MatchPairItem("u196_s5_p1_m3_2", "嗓子", "sǎngzi", "tenggorokan / suara"),
            MatchPairItem("u196_s5_p1_m3_3", "胡子", "húzi", "jenggot / kumis")
        )
    ),

    Exercise(
        id = "u196_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "leher",
        sentenceWithBlank = "脖子 (________)",
        targetHanzi = "脖子",
        targetPinyin = "bózi",
        correctAnswer = "bozi",
        keyboardKeys = listOf("b", "o", "z", "i", "a", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "脖子"
    ),

    Exercise(
        id = "u196_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenggorokan / suara",
        sentenceWithBlank = "嗓子 (________)",
        targetHanzi = "嗓子",
        targetPinyin = "sǎngzi",
        correctAnswer = "sangzi",
        keyboardKeys = listOf("s", "a", "n", "g", "z", "i", "e", "o", "u", "h", "t", "l"),
        audioToSpeak = "嗓子"
    ),

    Exercise(
        id = "u196_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "低头 看 手机 太 久 脖子 很 酸",
        targetPinyin = "Dītóu kàn shǒujī tài jiǔ bózi hěn suān",
        targetTranslation = "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
        correctAnswer = "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
        audioToSpeak = "低头看手机太久脖子很酸",
        options = listOf(
            "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
            "Kita harus bersama menjaga kampung halaman yang indah.",
            "Sekolah berkomitmen membina talenta unggul.",
            "Lantai dua perpustakaan menyediakan ruang baca anak-anak."
        )
    ),

    Exercise(
        id = "u196_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "昨天 唱 歌 太 多 今天 嗓子 哑 了",
        targetPinyin = "Zuótiān chàng gē tài duō jīntiān sǎngzi yǎ le",
        targetTranslation = "Kemarin terlalu banyak bernyanyi hari ini suara serak.",
        correctAnswer = "Kemarin terlalu banyak bernyanyi hari ini suara serak.",
        illustrationRes = 0,
        audioToSpeak = "昨天唱歌太多今天嗓子哑了",
        options = listOf(
            "Kemarin terlalu banyak bernyanyi hari ini suara serak.",
            "Ayah setiap pagi selalu mencukur jenggot.",
            "Banyak minum air hangat baik untuk menjaga tenggorokan.",
            "Kota ini sukses menyelenggarakan pesta olahraga internasional."
        )
    ),

    Exercise(
        id = "u196_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
        targetHanzi = "低头 看 手机 太 久 脖子 很 酸",
        targetPinyin = "Dītóu kàn shǒujī tài jiǔ bózi hěn suān",
        wordChips = listOf("很:hěn", "久:jiǔ", "手机:shǒujī", "太:tài", "低头:Dītóu", "看:kàn", "酸:suān", "脖子:bózi"),
        correctAnswer = "低头,看,手机,太,久,脖子,很,酸",
        illustrationRes = 0,
        audioToSpeak = "低头看手机太久脖子很酸"
    ),

    Exercise(
        id = "u196_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemarin terlalu banyak bernyanyi hari ini suara serak.",
        targetHanzi = "昨天 唱 歌 太 多 今天 嗓子 哑 了",
        targetPinyin = "Zuótiān chàng gē tài duō jīntiān sǎngzi yǎ le",
        wordChips = listOf("唱:chàng", "嗓子:sǎngzi", "太:tài", "多:duō", "今天:jīntiān", "了:le", "昨天:Zuótiān", "哑:yǎ", "歌:gē"),
        correctAnswer = "昨天,唱,歌,太,多,今天,嗓子,哑,了",
        audioToSpeak = "昨天唱歌太多今天嗓子哑了"
    )
)

val bab196Stage5Part2Exercises = listOf(
    Exercise(
        id = "u196_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嗓子",
        targetPinyin = "sǎngzi",
        targetTranslation = "tenggorokan / suara",
        correctAnswer = "tenggorokan / suara",
        audioToSpeak = "嗓子",
        pictureOptions = listOf(
            PictureOption("u196_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u196_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u196_s5_p2_opt1_1", "tenggorokan / suara", "", R.drawable.art_body_mouth, true),
            PictureOption("u196_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u196_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胡子",
        targetPinyin = "húzi",
        targetTranslation = "jenggot / kumis",
        correctAnswer = "jenggot / kumis",
        audioToSpeak = "胡子",
        pictureOptions = listOf(
            PictureOption("u196_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u196_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u196_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u196_s5_p2_opt2_1", "jenggot / kumis", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u196_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脖子",
        targetPinyin = "bózi",
        targetTranslation = "leher",
        correctAnswer = "leher",
        audioToSpeak = "脖子",
        pictureOptions = listOf(
            PictureOption("u196_s5_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u196_s5_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u196_s5_p2_q3_pc1_opt3", "leher", "", R.drawable.art_child_boy, true),
            PictureOption("u196_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u196_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s5_p2_m3_1", "脖子", "bózi", "leher"),
            MatchPairItem("u196_s5_p2_m3_2", "嗓子", "sǎngzi", "tenggorokan / suara"),
            MatchPairItem("u196_s5_p2_m3_3", "胡子", "húzi", "jenggot / kumis")
        )
    ),

    Exercise(
        id = "u196_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenggorokan / suara",
        sentenceWithBlank = "嗓子 (________)",
        targetHanzi = "嗓子",
        targetPinyin = "sǎngzi",
        correctAnswer = "sangzi",
        keyboardKeys = listOf("s", "a", "n", "g", "z", "i", "e", "o", "u", "h", "t", "l"),
        audioToSpeak = "嗓子"
    ),

    Exercise(
        id = "u196_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenggot / kumis",
        sentenceWithBlank = "胡子 (________)",
        targetHanzi = "胡子",
        targetPinyin = "húzi",
        correctAnswer = "huzi",
        keyboardKeys = listOf("h", "u", "z", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "胡子"
    ),

    Exercise(
        id = "u196_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 每天 早上 都 会 刮 胡子",
        targetPinyin = "Bàba měitiān zǎoshang dōu huì guā húzi",
        targetTranslation = "Ayah setiap pagi selalu mencukur jenggot.",
        correctAnswer = "Ayah setiap pagi selalu mencukur jenggot.",
        audioToSpeak = "爸爸每天早上都会刮胡子",
        options = listOf(
            "Ayah setiap pagi selalu mencukur jenggot.",
            "Sekolah berkomitmen membina talenta unggul.",
            "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
            "Keponakan laki-laki saya tahun ini masuk kelas satu SD."
        )
    ),

    Exercise(
        id = "u196_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 喝 温水 对 保护 嗓子 有 好处",
        targetPinyin = "Duō hē wēnshuǐ duì bǎohù sǎngzi yǒu hǎochù",
        targetTranslation = "Banyak minum air hangat baik untuk menjaga tenggorokan.",
        correctAnswer = "Banyak minum air hangat baik untuk menjaga tenggorokan.",
        illustrationRes = 0,
        audioToSpeak = "多喝温水对保护嗓子有好处",
        options = listOf(
            "Banyak minum air hangat baik untuk menjaga tenggorokan.",
            "Ayah setiap pagi selalu mencukur jenggot.",
            "Kota ini sukses menyelenggarakan pesta olahraga internasional.",
            "Kecerobohan apa pun bisa berujung pengorbanan berat."
        )
    ),

    Exercise(
        id = "u196_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah setiap pagi selalu mencukur jenggot.",
        targetHanzi = "爸爸 每天 早上 都 会 刮 胡子",
        targetPinyin = "Bàba měitiān zǎoshang dōu huì guā húzi",
        wordChips = listOf("会:huì", "爸爸:Bàba", "早上:zǎoshang", "都:dōu", "刮:guā", "每天:měitiān", "胡子:húzi"),
        correctAnswer = "爸爸,每天,早上,都,会,刮,胡子",
        illustrationRes = 0,
        audioToSpeak = "爸爸每天早上都会刮胡子"
    ),

    Exercise(
        id = "u196_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak minum air hangat baik untuk menjaga tenggorokan.",
        targetHanzi = "多 喝 温水 对 保护 嗓子 有 好处",
        targetPinyin = "Duō hē wēnshuǐ duì bǎohù sǎngzi yǒu hǎochù",
        wordChips = listOf("多:Duō", "保护:bǎohù", "温水:wēnshuǐ", "对:duì", "嗓子:sǎngzi", "喝:hē", "好处:hǎochù", "有:yǒu"),
        correctAnswer = "多,喝,温水,对,保护,嗓子,有,好处",
        audioToSpeak = "多喝温水对保护嗓子有好处"
    )
)
