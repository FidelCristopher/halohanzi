package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab212Stage6Part1Exercises = listOf(
    Exercise(
        id = "u212_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那位奥运冠军是许多青少年的偶像",
        targetPinyin = "Nà wèi Àoyùn guànjūn shì xǔduō qīngshàonián de ǒuxiàng",
        targetTranslation = "Juara Olimpiade itu adalah idola banyak remaja.",
        dialogueSpeakerText = "学汉语一定要把四个声调读准确",
        dialogueSpeakerPinyin = "Xué Hànyǔ yídìng yào bǎ sì gè shēngdiào dú zhǔnquè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("冠军:guànjūn", "是:shì", "位:wèi", "许多:xǔduō", "的:de", "那:Nà", "偶像:ǒuxiàng", "奥运:Àoyùn", "青少年:qīngshàonián"),
        correctAnswer = "那,位,奥运,冠军,是,许多,青少年,的,偶像",
        audioToSpeak = "那位奥运冠军是许多青少年的偶像"
    ),
    Exercise(
        id = "u212_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学汉语一定要把四个声调读准确",
        targetPinyin = "Xué Hànyǔ yídìng yào bǎ sì gè shēngdiào dú zhǔnquè",
        targetTranslation = "Belajar Mandarin harus melafalkan keempat nada dengan tepat.",
        dialogueSpeakerText = "那位奥运冠军是许多青少年的偶像",
        dialogueSpeakerPinyin = "Nà wèi Àoyùn guànjūn shì xǔduō qīngshàonián de ǒuxiàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "学:Xué", "声调:shēngdiào", "准确:zhǔnquè", "个:gè", "一定:yídìng", "把:bǎ", "读:dú", "汉语:Hànyǔ", "四:sì"),
        correctAnswer = "学,汉语,一定,要,把,四,个,声调,读,准确",
        audioToSpeak = "学汉语一定要把四个声调读准确"
    ),
    Exercise(
        id = "u212_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那位奥运冠军是许多青少年的偶像",
        targetPinyin = "Nà wèi Àoyùn guànjūn shì xǔduō qīngshàonián de ǒuxiàng",
        targetTranslation = "Juara Olimpiade itu adalah idola banyak remaja.",
        sentenceWithBlank = "____ 位 奥运 冠军 是 许多 青少年 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "偶像:ǒuxiàng", "冠军:guànjūn", "是:shì"),
        correctAnswer = "那,偶像",
        audioToSpeak = "那位奥运冠军是许多青少年的偶像"
    ),
    Exercise(
        id = "u212_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学汉语一定要把四个声调读准确",
        targetPinyin = "Xué Hànyǔ yídìng yào bǎ sì gè shēngdiào dú zhǔnquè",
        targetTranslation = "Belajar Mandarin harus melafalkan keempat nada dengan tepat.",
        sentenceWithBlank = "____ 汉语 一定 要 把 四 个 声调 读 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学:Xué", "准确:zhǔnquè", "要:yào", "声调:shēngdiào"),
        correctAnswer = "学,准确",
        audioToSpeak = "学汉语一定要把四个声调读准确"
    ),
    Exercise(
        id = "u212_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偶像",
        targetPinyin = "ǒuxiàng",
        targetTranslation = "idola",
        correctAnswer = "idola",
        audioToSpeak = "偶像",
        pictureOptions = listOf(
            PictureOption("u212_s6_p1_opt1_1", "idola", "", R.drawable.art_person_single, true),
            PictureOption("u212_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u212_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u212_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u212_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声调",
        targetPinyin = "shēngdiào",
        targetTranslation = "nada (bahasa Mandarin)",
        correctAnswer = "nada (bahasa Mandarin)",
        audioToSpeak = "声调",
        pictureOptions = listOf(
            PictureOption("u212_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u212_s6_p1_opt2_1", "nada (bahasa Mandarin)", "", R.drawable.art_body_ear, true),
            PictureOption("u212_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u212_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u212_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扑灭",
        targetPinyin = "pūmiè",
        targetTranslation = "memadamkan (api)",
        correctAnswer = "memadamkan (api)",
        audioToSpeak = "扑灭",
        pictureOptions = listOf(
            PictureOption("u212_s6_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u212_s6_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u212_s6_p1_q3_pc1_opt4", "memadamkan (api)", "", R.drawable.art_weather_hot, true),
            PictureOption("u212_s6_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u212_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s6_p1_m3_1", "偶像", "ǒuxiàng", "idola"),
            MatchPairItem("u212_s6_p1_m3_2", "声调", "shēngdiào", "nada (bahasa Mandarin)"),
            MatchPairItem("u212_s6_p1_m3_3", "扑灭", "pūmiè", "memadamkan (api)")
        )
    ),

    Exercise(
        id = "u212_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "idola",
        sentenceWithBlank = "偶像 (________)",
        targetHanzi = "偶像",
        targetPinyin = "ǒuxiàng",
        correctAnswer = "ouxiang",
        keyboardKeys = listOf("o", "u", "x", "i", "a", "n", "g", "e", "h", "s", "t", "l"),
        audioToSpeak = "偶像"
    ),

    Exercise(
        id = "u212_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nada (bahasa Mandarin)",
        sentenceWithBlank = "声调 (________)",
        targetHanzi = "声调",
        targetPinyin = "shēngdiào",
        correctAnswer = "shengdiao",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "d", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "声调"
    ),

    Exercise(
        id = "u212_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 奥运 冠军 是 许多 青少年 的 偶像",
        targetPinyin = "Nà wèi Àoyùn guànjūn shì xǔduō qīngshàonián de ǒuxiàng",
        targetTranslation = "Juara Olimpiade itu adalah idola banyak remaja.",
        correctAnswer = "Juara Olimpiade itu adalah idola banyak remaja.",
        audioToSpeak = "那位奥运冠军是许多青少年的偶像",
        options = listOf(
            "Juara Olimpiade itu adalah idola banyak remaja.",
            "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
            "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit.",
            "Nasihat guru bermanfaat bagiku seumur hidup."
        )
    ),

    Exercise(
        id = "u212_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学 汉语 一定 要 把 四 个 声调 读 准确",
        targetPinyin = "Xué Hànyǔ yídìng yào bǎ sì gè shēngdiào dú zhǔnquè",
        targetTranslation = "Belajar Mandarin harus melafalkan keempat nada dengan tepat.",
        correctAnswer = "Belajar Mandarin harus melafalkan keempat nada dengan tepat.",
        illustrationRes = 0,
        audioToSpeak = "学汉语一定要把四个声调读准确",
        options = listOf(
            "Belajar Mandarin harus melafalkan keempat nada dengan tepat.",
            "Juara Olimpiade itu adalah idola banyak remaja.",
            "Pemadam kebakaran cepat tiba di lokasi dan memadamkan api besar.",
            "Asal nadanya tepat orang lain pasti paham apa yang kamu ucapkan."
        )
    ),

    Exercise(
        id = "u212_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Juara Olimpiade itu adalah idola banyak remaja.",
        targetHanzi = "那 位 奥运 冠军 是 许多 青少年 的 偶像",
        targetPinyin = "Nà wèi Àoyùn guànjūn shì xǔduō qīngshàonián de ǒuxiàng",
        wordChips = listOf("冠军:guànjūn", "是:shì", "位:wèi", "许多:xǔduō", "的:de", "那:Nà", "偶像:ǒuxiàng", "奥运:Àoyùn", "青少年:qīngshàonián"),
        correctAnswer = "那,位,奥运,冠军,是,许多,青少年,的,偶像",
        illustrationRes = 0,
        audioToSpeak = "那位奥运冠军是许多青少年的偶像"
    ),

    Exercise(
        id = "u212_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar Mandarin harus melafalkan keempat nada dengan tepat.",
        targetHanzi = "学 汉语 一定 要 把 四 个 声调 读 准确",
        targetPinyin = "Xué Hànyǔ yídìng yào bǎ sì gè shēngdiào dú zhǔnquè",
        wordChips = listOf("要:yào", "学:Xué", "声调:shēngdiào", "准确:zhǔnquè", "个:gè", "一定:yídìng", "把:bǎ", "读:dú", "汉语:Hànyǔ", "四:sì"),
        correctAnswer = "学,汉语,一定,要,把,四,个,声调,读,准确",
        audioToSpeak = "学汉语一定要把四个声调读准确"
    )
)

val bab212Stage6Part2Exercises = listOf(
    Exercise(
        id = "u212_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声调",
        targetPinyin = "shēngdiào",
        targetTranslation = "nada (bahasa Mandarin)",
        correctAnswer = "nada (bahasa Mandarin)",
        audioToSpeak = "声调",
        pictureOptions = listOf(
            PictureOption("u212_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u212_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u212_s6_p2_opt1_1", "nada (bahasa Mandarin)", "", R.drawable.art_body_ear, true),
            PictureOption("u212_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u212_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扑灭",
        targetPinyin = "pūmiè",
        targetTranslation = "memadamkan (api)",
        correctAnswer = "memadamkan (api)",
        audioToSpeak = "扑灭",
        pictureOptions = listOf(
            PictureOption("u212_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u212_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u212_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u212_s6_p2_opt2_1", "memadamkan (api)", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u212_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偶像",
        targetPinyin = "ǒuxiàng",
        targetTranslation = "idola",
        correctAnswer = "idola",
        audioToSpeak = "偶像",
        pictureOptions = listOf(
            PictureOption("u212_s6_p2_q3_pc1_opt4", "idola", "", R.drawable.art_person_single, true),
            PictureOption("u212_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u212_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u212_s6_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u212_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s6_p2_m3_1", "偶像", "ǒuxiàng", "idola"),
            MatchPairItem("u212_s6_p2_m3_2", "声调", "shēngdiào", "nada (bahasa Mandarin)"),
            MatchPairItem("u212_s6_p2_m3_3", "扑灭", "pūmiè", "memadamkan (api)")
        )
    ),

    Exercise(
        id = "u212_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nada (bahasa Mandarin)",
        sentenceWithBlank = "声调 (________)",
        targetHanzi = "声调",
        targetPinyin = "shēngdiào",
        correctAnswer = "shengdiao",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "d", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "声调"
    ),

    Exercise(
        id = "u212_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memadamkan (api)",
        sentenceWithBlank = "扑灭 (________)",
        targetHanzi = "扑灭",
        targetPinyin = "pūmiè",
        correctAnswer = "pumie",
        keyboardKeys = listOf("p", "u", "m", "i", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "扑灭"
    ),

    Exercise(
        id = "u212_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "消防员 迅速 赶到 现场 扑灭 了 大火",
        targetPinyin = "Xiāofángyuán xùnsù gǎndào xiànchǎng pūmiè le dàhuǒ",
        targetTranslation = "Pemadam kebakaran cepat tiba di lokasi dan memadamkan api besar.",
        correctAnswer = "Pemadam kebakaran cepat tiba di lokasi dan memadamkan api besar.",
        audioToSpeak = "消防员迅速赶到现场扑灭了大火",
        options = listOf(
            "Pemadam kebakaran cepat tiba di lokasi dan memadamkan api besar.",
            "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit.",
            "Nasihat guru bermanfaat bagiku seumur hidup.",
            "Kuitansi sangat penting, harap simpan dengan baik."
        )
    ),

    Exercise(
        id = "u212_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 声调 准 别人 就 能 听懂 你 说 的 话",
        targetPinyin = "Zhǐyào shēngdiào zhǔn biérén jiù néng tīngdǒng nǐ shuō de huà",
        targetTranslation = "Asal nadanya tepat orang lain pasti paham apa yang kamu ucapkan.",
        correctAnswer = "Asal nadanya tepat orang lain pasti paham apa yang kamu ucapkan.",
        illustrationRes = 0,
        audioToSpeak = "只要声调准别人就能听懂你说的话",
        options = listOf(
            "Asal nadanya tepat orang lain pasti paham apa yang kamu ucapkan.",
            "Belajar Mandarin harus melafalkan keempat nada dengan tepat.",
            "Pemadam kebakaran cepat tiba di lokasi dan memadamkan api besar.",
            "Naik sepeda motor wajib memakai helm sesuai aturan."
        )
    ),

    Exercise(
        id = "u212_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemadam kebakaran cepat tiba di lokasi dan memadamkan api besar.",
        targetHanzi = "消防员 迅速 赶到 现场 扑灭 了 大火",
        targetPinyin = "Xiāofángyuán xùnsù gǎndào xiànchǎng pūmiè le dàhuǒ",
        wordChips = listOf("扑灭:pūmiè", "赶到:gǎndào", "迅速:xùnsù", "现场:xiànchǎng", "了:le", "消防员:Xiāofángyuán", "大火:dàhuǒ"),
        correctAnswer = "消防员,迅速,赶到,现场,扑灭,了,大火",
        illustrationRes = 0,
        audioToSpeak = "消防员迅速赶到现场扑灭了大火"
    ),

    Exercise(
        id = "u212_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asal nadanya tepat orang lain pasti paham apa yang kamu ucapkan.",
        targetHanzi = "只要 声调 准 别人 就 能 听懂 你 说 的 话",
        targetPinyin = "Zhǐyào shēngdiào zhǔn biérén jiù néng tīngdǒng nǐ shuō de huà",
        wordChips = listOf("你:nǐ", "准:zhǔn", "就:jiù", "话:huà", "只要:Zhǐyào", "别人:biérén", "听懂:tīngdǒng", "声调:shēngdiào", "的:de", "能:néng", "说:shuō"),
        correctAnswer = "只要,声调,准,别人,就,能,听懂,你,说,的,话",
        audioToSpeak = "只要声调准别人就能听懂你说的话"
    )
)
