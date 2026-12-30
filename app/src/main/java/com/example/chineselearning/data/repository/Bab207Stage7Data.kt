package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab207Stage7Part1Exercises = listOf(
    Exercise(
        id = "u207_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这只母猫刚生了三只小猫",
        targetPinyin = "Zhè zhī mǔ māo gāng shēng le sān zhī xiǎomāo",
        targetTranslation = "Kucing betina ini baru melahirkan tiga anak kucing.",
        dialogueSpeakerText = "桌上摆着一盘洗好的草莓",
        dialogueSpeakerPinyin = "Zhuō shàng bǎi zhe yì pán xǐhǎo de cǎoméi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("母:mǔ", "只:zhī", "了:le", "刚:gāng", "生:shēng", "猫:māo", "只:zhī", "小猫:xiǎomāo", "三:sān", "这:Zhè"),
        correctAnswer = "这,只,母,猫,刚,生,了,三,只,小猫",
        audioToSpeak = "这只母猫刚生了三只小猫"
    ),
    Exercise(
        id = "u207_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌上摆着一盘洗好的草莓",
        targetPinyin = "Zhuō shàng bǎi zhe yì pán xǐhǎo de cǎoméi",
        targetTranslation = "Di atas meja tersaji sepiring stroberi yang sudah dicuci.",
        dialogueSpeakerText = "这只母猫刚生了三只小猫",
        dialogueSpeakerPinyin = "Zhè zhī mǔ māo gāng shēng le sān zhī xiǎomāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("着:zhe", "桌:Zhuō", "洗好:xǐhǎo", "上:shàng", "一:yì", "盘:pán", "摆:bǎi", "的:de", "草莓:cǎoméi"),
        correctAnswer = "桌,上,摆,着,一,盘,洗好,的,草莓",
        audioToSpeak = "桌上摆着一盘洗好的草莓"
    ),
    Exercise(
        id = "u207_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这只母猫刚生了三只小猫",
        targetPinyin = "Zhè zhī mǔ māo gāng shēng le sān zhī xiǎomāo",
        targetTranslation = "Kucing betina ini baru melahirkan tiga anak kucing.",
        sentenceWithBlank = "____ 只 母 猫 刚 生 了 三 只 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "小猫:xiǎomāo", "母:mǔ", "只:zhī"),
        correctAnswer = "这,小猫",
        audioToSpeak = "这只母猫刚生了三只小猫"
    ),
    Exercise(
        id = "u207_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌上摆着一盘洗好的草莓",
        targetPinyin = "Zhuō shàng bǎi zhe yì pán xǐhǎo de cǎoméi",
        targetTranslation = "Di atas meja tersaji sepiring stroberi yang sudah dicuci.",
        sentenceWithBlank = "____ 上 摆 着 一 盘 洗好 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌:Zhuō", "草莓:cǎoméi", "着:zhe", "洗好:xǐhǎo"),
        correctAnswer = "桌,草莓",
        audioToSpeak = "桌上摆着一盘洗好的草莓"
    ),
    Exercise(
        id = "u207_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母",
        targetPinyin = "mǔ",
        targetTranslation = "ibu / betina / induk",
        correctAnswer = "ibu / betina / induk",
        audioToSpeak = "母",
        pictureOptions = listOf(
            PictureOption("u207_s7_p1_opt1_1", "ibu / betina / induk", "", R.drawable.art_rel_aunt, true),
            PictureOption("u207_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u207_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u207_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u207_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盘",
        targetPinyin = "pán",
        targetTranslation = "piring / nampan / menggulung",
        correctAnswer = "piring / nampan / menggulung",
        audioToSpeak = "盘",
        pictureOptions = listOf(
            PictureOption("u207_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u207_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u207_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u207_s7_p1_opt2_1", "piring / nampan / menggulung", "", R.drawable.art_food_cup, true)
        )
    ),

    Exercise(
        id = "u207_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s7_p1_m3_1", "母", "mǔ", "ibu / betina / induk"),
            MatchPairItem("u207_s7_p1_m3_2", "盘", "pán", "piring / nampan / menggulung")
        )
    ),

    Exercise(
        id = "u207_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ibu / betina / induk",
        sentenceWithBlank = "母 (________)",
        targetHanzi = "母",
        targetPinyin = "mǔ",
        correctAnswer = "mu",
        keyboardKeys = listOf("m", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "母"
    ),

    Exercise(
        id = "u207_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "piring / nampan / menggulung",
        sentenceWithBlank = "盘 (________)",
        targetHanzi = "盘",
        targetPinyin = "pán",
        correctAnswer = "pan",
        keyboardKeys = listOf("p", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "盘"
    ),

    Exercise(
        id = "u207_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 只 母 猫 刚 生 了 三 只 小猫",
        targetPinyin = "Zhè zhī mǔ māo gāng shēng le sān zhī xiǎomāo",
        targetTranslation = "Kucing betina ini baru melahirkan tiga anak kucing.",
        correctAnswer = "Kucing betina ini baru melahirkan tiga anak kucing.",
        audioToSpeak = "这只母猫刚生了三只小猫",
        options = listOf(
            "Kucing betina ini baru melahirkan tiga anak kucing.",
            "Jangan meludah sembarangan, jagalah kebersihan umum.",
            "Kegagalan kali ini pukulan yang tidak kecil baginya.",
            "Teknologi baru meningkatkan efisiensi produksi secara drastis."
        )
    ),

    Exercise(
        id = "u207_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌 上 摆 着 一 盘 洗好 的 草莓",
        targetPinyin = "Zhuō shàng bǎi zhe yì pán xǐhǎo de cǎoméi",
        targetTranslation = "Di atas meja tersaji sepiring stroberi yang sudah dicuci.",
        correctAnswer = "Di atas meja tersaji sepiring stroberi yang sudah dicuci.",
        illustrationRes = 0,
        audioToSpeak = "桌上摆着一盘洗好的草莓",
        options = listOf(
            "Di atas meja tersaji sepiring stroberi yang sudah dicuci.",
            "Sekecil apa pun kemajuan tetap layak diapresiasi.",
            "Kucing betina ini baru melahirkan tiga anak kucing.",
            "Dia menggelung rambut panjangnya sehingga tampak sangat segar."
        )
    ),

    Exercise(
        id = "u207_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kucing betina ini baru melahirkan tiga anak kucing.",
        targetHanzi = "这 只 母 猫 刚 生 了 三 只 小猫",
        targetPinyin = "Zhè zhī mǔ māo gāng shēng le sān zhī xiǎomāo",
        wordChips = listOf("母:mǔ", "只:zhī", "了:le", "刚:gāng", "生:shēng", "猫:māo", "只:zhī", "小猫:xiǎomāo", "三:sān", "这:Zhè"),
        correctAnswer = "这,只,母,猫,刚,生,了,三,只,小猫",
        illustrationRes = 0,
        audioToSpeak = "这只母猫刚生了三只小猫"
    ),

    Exercise(
        id = "u207_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja tersaji sepiring stroberi yang sudah dicuci.",
        targetHanzi = "桌 上 摆 着 一 盘 洗好 的 草莓",
        targetPinyin = "Zhuō shàng bǎi zhe yì pán xǐhǎo de cǎoméi",
        wordChips = listOf("着:zhe", "桌:Zhuō", "洗好:xǐhǎo", "上:shàng", "一:yì", "盘:pán", "摆:bǎi", "的:de", "草莓:cǎoméi"),
        correctAnswer = "桌,上,摆,着,一,盘,洗好,的,草莓",
        audioToSpeak = "桌上摆着一盘洗好的草莓"
    )
)

val bab207Stage7Part2Exercises = listOf(
    Exercise(
        id = "u207_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盘",
        targetPinyin = "pán",
        targetTranslation = "piring / nampan / menggulung",
        correctAnswer = "piring / nampan / menggulung",
        audioToSpeak = "盘",
        pictureOptions = listOf(
            PictureOption("u207_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u207_s7_p2_opt1_1", "piring / nampan / menggulung", "", R.drawable.art_food_cup, true),
            PictureOption("u207_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u207_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u207_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母",
        targetPinyin = "mǔ",
        targetTranslation = "ibu / betina / induk",
        correctAnswer = "ibu / betina / induk",
        audioToSpeak = "母",
        pictureOptions = listOf(
            PictureOption("u207_s7_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u207_s7_p2_q2_pc1_opt4", "ibu / betina / induk", "", R.drawable.art_rel_aunt, true),
            PictureOption("u207_s7_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u207_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u207_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s7_p2_m2_1", "母", "mǔ", "ibu / betina / induk"),
            MatchPairItem("u207_s7_p2_m2_2", "盘", "pán", "piring / nampan / menggulung")
        )
    ),

    Exercise(
        id = "u207_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "piring / nampan / menggulung",
        sentenceWithBlank = "盘 (________)",
        targetHanzi = "盘",
        targetPinyin = "pán",
        correctAnswer = "pan",
        keyboardKeys = listOf("p", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "盘"
    ),

    Exercise(
        id = "u207_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 把 长发 盘 起来 显得 特别 精神",
        targetPinyin = "Tā bǎ chángfà pán qǐlái xiǎnde tèbié jīngshen",
        targetTranslation = "Dia menggelung rambut panjangnya sehingga tampak sangat segar.",
        correctAnswer = "Dia menggelung rambut panjangnya sehingga tampak sangat segar.",
        audioToSpeak = "她把长发盘起来显得特别精神",
        options = listOf(
            "Dia menggelung rambut panjangnya sehingga tampak sangat segar.",
            "Kegagalan kali ini pukulan yang tidak kecil baginya.",
            "Teknologi baru meningkatkan efisiensi produksi secara drastis.",
            "Kenyataannya justru berlawanan dengan dugaan semua orang."
        )
    ),

    Exercise(
        id = "u207_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "母 爱 是 世界上 最 无私 的 爱",
        targetPinyin = "Mǔ ài shì shìjièshàng zuì wúsī de ài",
        targetTranslation = "Kasih ibu adalah cinta paling tulus di dunia.",
        correctAnswer = "Kasih ibu adalah cinta paling tulus di dunia.",
        illustrationRes = 0,
        audioToSpeak = "母爱是世界上最无私的爱",
        options = listOf(
            "Kasih ibu adalah cinta paling tulus di dunia.",
            "Kucing betina ini baru melahirkan tiga anak kucing.",
            "Di atas meja tersaji sepiring stroberi yang sudah dicuci.",
            "Dia menggelung rambut panjangnya sehingga tampak sangat segar."
        )
    ),

    Exercise(
        id = "u207_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menggelung rambut panjangnya sehingga tampak sangat segar.",
        targetHanzi = "她 把 长发 盘 起来 显得 特别 精神",
        targetPinyin = "Tā bǎ chángfà pán qǐlái xiǎnde tèbié jīngshen",
        wordChips = listOf("特别:tèbié", "显得:xiǎnde", "她:Tā", "精神:jīngshen", "起来:qǐlái", "把:bǎ", "盘:pán", "长发:chángfà"),
        correctAnswer = "她,把,长发,盘,起来,显得,特别,精神",
        illustrationRes = 0,
        audioToSpeak = "她把长发盘起来显得特别精神"
    ),

    Exercise(
        id = "u207_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kasih ibu adalah cinta paling tulus di dunia.",
        targetHanzi = "母 爱 是 世界上 最 无私 的 爱",
        targetPinyin = "Mǔ ài shì shìjièshàng zuì wúsī de ài",
        wordChips = listOf("是:shì", "爱:ài", "的:de", "无私:wúsī", "世界上:shìjièshàng", "母:Mǔ", "最:zuì", "爱:ài"),
        correctAnswer = "母,爱,是,世界上,最,无私,的,爱",
        audioToSpeak = "母爱是世界上最无私的爱"
    )
)
