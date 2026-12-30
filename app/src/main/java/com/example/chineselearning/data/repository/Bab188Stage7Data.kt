package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab188Stage7Part1Exercises = listOf(
    Exercise(
        id = "u188_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "纯棉的内衣穿起来更透气",
        targetPinyin = "Chúnmián de nèiyī chuān qǐlái gèng tòuqì",
        targetTranslation = "Pakaian dalam katun murni lebih sejuk dipakai.",
        dialogueSpeakerText = "小心玫瑰花枝上的刺扎手",
        dialogueSpeakerPinyin = "Xiǎoxīn méigui huā zhī shàng de cì zhā shǒu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("穿:chuān", "更:gèng", "起来:qǐlái", "透气:tòuqì", "内衣:nèiyī", "的:de", "纯棉:Chúnmián"),
        correctAnswer = "纯棉,的,内衣,穿,起来,更,透气",
        audioToSpeak = "纯棉的内衣穿起来更透气"
    ),
    Exercise(
        id = "u188_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小心玫瑰花枝上的刺扎手",
        targetPinyin = "Xiǎoxīn méigui huā zhī shàng de cì zhā shǒu",
        targetTranslation = "Hati-hati duri di tangkai mawar menusuk tangan.",
        dialogueSpeakerText = "纯棉的内衣穿起来更透气",
        dialogueSpeakerPinyin = "Chúnmián de nèiyī chuān qǐlái gèng tòuqì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小心:Xiǎoxīn", "刺:cì", "玫瑰:méigui", "上:shàng", "手:shǒu", "扎:zhā", "的:de", "枝:zhī", "花:huā"),
        correctAnswer = "小心,玫瑰,花,枝,上,的,刺,扎,手",
        audioToSpeak = "小心玫瑰花枝上的刺扎手"
    ),
    Exercise(
        id = "u188_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "纯棉的内衣穿起来更透气",
        targetPinyin = "Chúnmián de nèiyī chuān qǐlái gèng tòuqì",
        targetTranslation = "Pakaian dalam katun murni lebih sejuk dipakai.",
        sentenceWithBlank = "____ 的 内衣 穿 起来 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("纯棉:Chúnmián", "透气:tòuqì", "穿:chuān", "更:gèng"),
        correctAnswer = "纯棉,透气",
        audioToSpeak = "纯棉的内衣穿起来更透气"
    ),
    Exercise(
        id = "u188_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小心玫瑰花枝上的刺扎手",
        targetPinyin = "Xiǎoxīn méigui huā zhī shàng de cì zhā shǒu",
        targetTranslation = "Hati-hati duri di tangkai mawar menusuk tangan.",
        sentenceWithBlank = "____ 玫瑰 花 枝 上 的 刺 扎 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小心:Xiǎoxīn", "手:shǒu", "刺:cì", "玫瑰:méigui"),
        correctAnswer = "小心,手",
        audioToSpeak = "小心玫瑰花枝上的刺扎手"
    ),
    Exercise(
        id = "u188_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内衣",
        targetPinyin = "nèiyī",
        targetTranslation = "pakaian dalam",
        correctAnswer = "pakaian dalam",
        audioToSpeak = "内衣",
        pictureOptions = listOf(
            PictureOption("u188_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u188_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u188_s7_p1_opt1_1", "pakaian dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u188_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u188_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扎",
        targetPinyin = "zhā",
        targetTranslation = "menusuk / mengikat (rambut)",
        correctAnswer = "menusuk / mengikat (rambut)",
        audioToSpeak = "扎",
        pictureOptions = listOf(
            PictureOption("u188_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u188_s7_p1_opt2_1", "menusuk / mengikat (rambut)", "", R.drawable.art_body_hair, true),
            PictureOption("u188_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u188_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u188_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s7_p1_m3_1", "内衣", "nèiyī", "pakaian dalam"),
            MatchPairItem("u188_s7_p1_m3_2", "扎", "zhā", "menusuk / mengikat (rambut)")
        )
    ),

    Exercise(
        id = "u188_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pakaian dalam",
        sentenceWithBlank = "内衣 (________)",
        targetHanzi = "内衣",
        targetPinyin = "nèiyī",
        correctAnswer = "neiyi",
        keyboardKeys = listOf("n", "e", "i", "y", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "内衣"
    ),

    Exercise(
        id = "u188_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menusuk / mengikat (rambut)",
        sentenceWithBlank = "扎 (________)",
        targetHanzi = "扎",
        targetPinyin = "zhā",
        correctAnswer = "zha",
        keyboardKeys = listOf("z", "h", "a", "e", "i", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "扎"
    ),

    Exercise(
        id = "u188_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "纯棉 的 内衣 穿 起来 更 透气",
        targetPinyin = "Chúnmián de nèiyī chuān qǐlái gèng tòuqì",
        targetTranslation = "Pakaian dalam katun murni lebih sejuk dipakai.",
        correctAnswer = "Pakaian dalam katun murni lebih sejuk dipakai.",
        audioToSpeak = "纯棉的内衣穿起来更透气",
        options = listOf(
            "Pakaian dalam katun murni lebih sejuk dipakai.",
            "Dia menatapku dengan wajah penuh kebingungan.",
            "Jangan kehilangan percaya diri hanya karena rintangan.",
            "Pelestarian lingkungan menjadi fokus perhatian semua orang."
        )
    ),

    Exercise(
        id = "u188_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小心 玫瑰 花 枝 上 的 刺 扎 手",
        targetPinyin = "Xiǎoxīn méigui huā zhī shàng de cì zhā shǒu",
        targetTranslation = "Hati-hati duri di tangkai mawar menusuk tangan.",
        correctAnswer = "Hati-hati duri di tangkai mawar menusuk tangan.",
        illustrationRes = 0,
        audioToSpeak = "小心玫瑰花枝上的刺扎手",
        options = listOf(
            "Hati-hati duri di tangkai mawar menusuk tangan.",
            "Pola makan ringan membantu mengontrol tekanan darah.",
            "Pakaian dalam katun murni lebih sejuk dipakai.",
            "Kakak perempuan suka mengikat rambut panjangnya."
        )
    ),

    Exercise(
        id = "u188_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pakaian dalam katun murni lebih sejuk dipakai.",
        targetHanzi = "纯棉 的 内衣 穿 起来 更 透气",
        targetPinyin = "Chúnmián de nèiyī chuān qǐlái gèng tòuqì",
        wordChips = listOf("穿:chuān", "更:gèng", "起来:qǐlái", "透气:tòuqì", "内衣:nèiyī", "的:de", "纯棉:Chúnmián"),
        correctAnswer = "纯棉,的,内衣,穿,起来,更,透气",
        illustrationRes = 0,
        audioToSpeak = "纯棉的内衣穿起来更透气"
    ),

    Exercise(
        id = "u188_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati-hati duri di tangkai mawar menusuk tangan.",
        targetHanzi = "小心 玫瑰 花 枝 上 的 刺 扎 手",
        targetPinyin = "Xiǎoxīn méigui huā zhī shàng de cì zhā shǒu",
        wordChips = listOf("小心:Xiǎoxīn", "刺:cì", "玫瑰:méigui", "上:shàng", "手:shǒu", "扎:zhā", "的:de", "枝:zhī", "花:huā"),
        correctAnswer = "小心,玫瑰,花,枝,上,的,刺,扎,手",
        audioToSpeak = "小心玫瑰花枝上的刺扎手"
    )
)

val bab188Stage7Part2Exercises = listOf(
    Exercise(
        id = "u188_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扎",
        targetPinyin = "zhā",
        targetTranslation = "menusuk / mengikat (rambut)",
        correctAnswer = "menusuk / mengikat (rambut)",
        audioToSpeak = "扎",
        pictureOptions = listOf(
            PictureOption("u188_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u188_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u188_s7_p2_opt1_1", "menusuk / mengikat (rambut)", "", R.drawable.art_body_hair, true),
            PictureOption("u188_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u188_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内衣",
        targetPinyin = "nèiyī",
        targetTranslation = "pakaian dalam",
        correctAnswer = "pakaian dalam",
        audioToSpeak = "内衣",
        pictureOptions = listOf(
            PictureOption("u188_s7_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u188_s7_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u188_s7_p2_q2_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u188_s7_p2_q2_pc1_opt3", "pakaian dalam", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u188_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s7_p2_m2_1", "内衣", "nèiyī", "pakaian dalam"),
            MatchPairItem("u188_s7_p2_m2_2", "扎", "zhā", "menusuk / mengikat (rambut)")
        )
    ),

    Exercise(
        id = "u188_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menusuk / mengikat (rambut)",
        sentenceWithBlank = "扎 (________)",
        targetHanzi = "扎",
        targetPinyin = "zhā",
        correctAnswer = "zha",
        keyboardKeys = listOf("z", "h", "a", "e", "i", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "扎"
    ),

    Exercise(
        id = "u188_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 喜欢 把 长发 扎 起来",
        targetPinyin = "Jiějie xǐhuan bǎ chángfà zhā qǐlái",
        targetTranslation = "Kakak perempuan suka mengikat rambut panjangnya.",
        correctAnswer = "Kakak perempuan suka mengikat rambut panjangnya.",
        audioToSpeak = "姐姐喜欢把长发扎起来",
        options = listOf(
            "Kakak perempuan suka mengikat rambut panjangnya.",
            "Jangan kehilangan percaya diri hanya karena rintangan.",
            "Pelestarian lingkungan menjadi fokus perhatian semua orang.",
            "Mendengarkan musik ringan adalah cara bagus mengurangi stres."
        )
    ),

    Exercise(
        id = "u188_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "买 内衣 要 注意 尺码 是否 合适",
        targetPinyin = "Mǎi nèiyī yào zhùyì chǐmǎ shìfǒu héshì",
        targetTranslation = "Membeli pakaian dalam harus perhatikan ukuran pas atau tidak.",
        correctAnswer = "Membeli pakaian dalam harus perhatikan ukuran pas atau tidak.",
        illustrationRes = 0,
        audioToSpeak = "买内衣要注意尺码是否合适",
        options = listOf(
            "Membeli pakaian dalam harus perhatikan ukuran pas atau tidak.",
            "Pakaian dalam katun murni lebih sejuk dipakai.",
            "Hati-hati duri di tangkai mawar menusuk tangan.",
            "Kakak perempuan suka mengikat rambut panjangnya."
        )
    ),

    Exercise(
        id = "u188_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan suka mengikat rambut panjangnya.",
        targetHanzi = "姐姐 喜欢 把 长发 扎 起来",
        targetPinyin = "Jiějie xǐhuan bǎ chángfà zhā qǐlái",
        wordChips = listOf("扎:zhā", "起来:qǐlái", "长发:chángfà", "把:bǎ", "姐姐:Jiějie", "喜欢:xǐhuan"),
        correctAnswer = "姐姐,喜欢,把,长发,扎,起来",
        illustrationRes = 0,
        audioToSpeak = "姐姐喜欢把长发扎起来"
    ),

    Exercise(
        id = "u188_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membeli pakaian dalam harus perhatikan ukuran pas atau tidak.",
        targetHanzi = "买 内衣 要 注意 尺码 是否 合适",
        targetPinyin = "Mǎi nèiyī yào zhùyì chǐmǎ shìfǒu héshì",
        wordChips = listOf("要:yào", "尺码:chǐmǎ", "内衣:nèiyī", "注意:zhùyì", "是否:shìfǒu", "买:Mǎi", "合适:héshì"),
        correctAnswer = "买,内衣,要,注意,尺码,是否,合适",
        audioToSpeak = "买内衣要注意尺码是否合适"
    )
)
