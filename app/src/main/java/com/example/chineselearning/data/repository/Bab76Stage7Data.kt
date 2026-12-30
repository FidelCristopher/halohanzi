package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab76Stage7Part1Exercises = listOf(
    Exercise(
        id = "u76_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师开始点名了。",
        targetPinyin = "Lǎoshī kāishǐ diǎnmíng le.",
        targetTranslation = "Guru mulai memanggil absen.",
        dialogueSpeakerText = "我专门来看你。",
        dialogueSpeakerPinyin = "Wǒ zhuānmén lái kàn nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("老师:Lǎoshī", "开始:kāishǐ", "了。:le.", "点名:diǎnmíng"),
        correctAnswer = "老师,开始,点名,了。",
        audioToSpeak = "老师开始点名了。"
    ),
    Exercise(
        id = "u76_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我专门来看你。",
        targetPinyin = "Wǒ zhuānmén lái kàn nǐ.",
        targetTranslation = "Saya datang khusus untuk menemuimu.",
        dialogueSpeakerText = "老师开始点名了。",
        dialogueSpeakerPinyin = "Lǎoshī kāishǐ diǎnmíng le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("来:lái", "我:Wǒ", "专门:zhuānmén", "看:kàn", "你。:nǐ."),
        correctAnswer = "我,专门,来,看,你。",
        audioToSpeak = "我专门来看你。"
    ),
    Exercise(
        id = "u76_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师开始点名了。",
        targetPinyin = "Lǎoshī kāishǐ diǎnmíng le.",
        targetTranslation = "Guru mulai memanggil absen.",
        sentenceWithBlank = "____ 开始 点名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "了。:le.", "开始:kāishǐ", "点名:diǎnmíng"),
        correctAnswer = "老师,了。",
        audioToSpeak = "老师开始点名了。"
    ),
    Exercise(
        id = "u76_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我专门来看你。",
        targetPinyin = "Wǒ zhuānmén lái kàn nǐ.",
        targetTranslation = "Saya datang khusus untuk menemuimu.",
        sentenceWithBlank = "____ 专门 来 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "来:lái", "专门:zhuānmén"),
        correctAnswer = "我,你。",
        audioToSpeak = "我专门来看你。"
    ),
    Exercise(
        id = "u76_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点名",
        targetPinyin = "diǎnmíng",
        targetTranslation = "Memanggil absen",
        correctAnswer = "Memanggil absen",
        audioToSpeak = "点名",
        pictureOptions = listOf(
            PictureOption("u76_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u76_s7_p1_opt1_1", "Memanggil absen", "", R.drawable.art_time_clock, true),
            PictureOption("u76_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u76_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u76_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专门",
        targetPinyin = "zhuānmén",
        targetTranslation = "Secara khusus",
        correctAnswer = "Secara khusus",
        audioToSpeak = "专门",
        pictureOptions = listOf(
            PictureOption("u76_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u76_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u76_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u76_s7_p1_opt2_1", "Secara khusus", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u76_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s7_p1_m3_1", "点名", "diǎnmíng", "Memanggil absen"),
            MatchPairItem("u76_s7_p1_m3_2", "专门", "zhuānmén", "Secara khusus")
        )
    ),

    Exercise(
        id = "u76_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memanggil absen",
        sentenceWithBlank = "点名 (________)",
        targetHanzi = "点名",
        targetPinyin = "diǎnmíng",
        correctAnswer = "dianming",
        keyboardKeys = listOf("d", "i", "a", "n", "m", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "点名"
    ),

    Exercise(
        id = "u76_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Secara khusus",
        sentenceWithBlank = "专门 (________)",
        targetHanzi = "专门",
        targetPinyin = "zhuānmén",
        correctAnswer = "zhuanmen",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "m", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "专门"
    ),

    Exercise(
        id = "u76_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 开始 点名 了。",
        targetPinyin = "Lǎoshī kāishǐ diǎnmíng le.",
        targetTranslation = "Guru mulai memanggil absen.",
        correctAnswer = "Guru mulai memanggil absen.",
        audioToSpeak = "老师开始点名了。",
        options = listOf(
            "Guru mulai memanggil absen.",
            "Sinyal ponsel di tempat ini kurang bagus.",
            "Saya lupa kata sandi.",
            "Angka ini sangat besar."
        )
    ),

    Exercise(
        id = "u76_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 专门 来 看 你。",
        targetPinyin = "Wǒ zhuānmén lái kàn nǐ.",
        targetTranslation = "Saya datang khusus untuk menemuimu.",
        correctAnswer = "Saya datang khusus untuk menemuimu.",
        illustrationRes = 0,
        audioToSpeak = "我专门来看你。",
        options = listOf(
            "Saya datang khusus untuk menemuimu.",
            "Setelah selesai makan, kami lanjut berjalan-jalan.",
            "Guru mulai memanggil absen.",
            "Setiap hari sebelum kelas, guru selalu memanggil absen."
        )
    ),

    Exercise(
        id = "u76_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru mulai memanggil absen.",
        targetHanzi = "老师 开始 点名 了。",
        targetPinyin = "Lǎoshī kāishǐ diǎnmíng le.",
        wordChips = listOf("老师:Lǎoshī", "开始:kāishǐ", "了。:le.", "点名:diǎnmíng"),
        correctAnswer = "老师,开始,点名,了。",
        illustrationRes = 0,
        audioToSpeak = "老师开始点名了。"
    ),

    Exercise(
        id = "u76_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya datang khusus untuk menemuimu.",
        targetHanzi = "我 专门 来 看 你。",
        targetPinyin = "Wǒ zhuānmén lái kàn nǐ.",
        wordChips = listOf("来:lái", "我:Wǒ", "专门:zhuānmén", "看:kàn", "你。:nǐ."),
        correctAnswer = "我,专门,来,看,你。",
        audioToSpeak = "我专门来看你。"
    )
)

val bab76Stage7Part2Exercises = listOf(
    Exercise(
        id = "u76_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专门",
        targetPinyin = "zhuānmén",
        targetTranslation = "Secara khusus",
        correctAnswer = "Secara khusus",
        audioToSpeak = "专门",
        pictureOptions = listOf(
            PictureOption("u76_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u76_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u76_s7_p2_opt1_1", "Secara khusus", "", R.drawable.art_edu_study, true),
            PictureOption("u76_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u76_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点名",
        targetPinyin = "diǎnmíng",
        targetTranslation = "Memanggil absen",
        correctAnswer = "Memanggil absen",
        audioToSpeak = "点名",
        pictureOptions = listOf(
            PictureOption("u76_s7_p2_q2_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u76_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u76_s7_p2_q2_pc1_opt1", "Memanggil absen", "", R.drawable.art_time_clock, true),
            PictureOption("u76_s7_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u76_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s7_p2_m2_1", "点名", "diǎnmíng", "Memanggil absen"),
            MatchPairItem("u76_s7_p2_m2_2", "专门", "zhuānmén", "Secara khusus")
        )
    ),

    Exercise(
        id = "u76_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Secara khusus",
        sentenceWithBlank = "专门 (________)",
        targetHanzi = "专门",
        targetPinyin = "zhuānmén",
        correctAnswer = "zhuanmen",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "m", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "专门"
    ),

    Exercise(
        id = "u76_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 上课 前 老师 都 点名。",
        targetPinyin = "Měitiān shàngkè qián lǎoshī dōu diǎnmíng.",
        targetTranslation = "Setiap hari sebelum kelas, guru selalu memanggil absen.",
        correctAnswer = "Setiap hari sebelum kelas, guru selalu memanggil absen.",
        audioToSpeak = "每天上课前老师都点名。",
        options = listOf(
            "Setiap hari sebelum kelas, guru selalu memanggil absen.",
            "Saya lupa kata sandi.",
            "Angka ini sangat besar.",
            "Kata sandi memerlukan enam angka."
        )
    ),

    Exercise(
        id = "u76_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 店 专门 卖 中国 茶。",
        targetPinyin = "Zhèjiā diàn zhuānmén mài Zhōngguó chá.",
        targetTranslation = "Toko ini khusus menjual teh Tiongkok.",
        correctAnswer = "Toko ini khusus menjual teh Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "这家店专门卖中国茶。",
        options = listOf(
            "Toko ini khusus menjual teh Tiongkok.",
            "Guru mulai memanggil absen.",
            "Saya datang khusus untuk menemuimu.",
            "Setiap hari sebelum kelas, guru selalu memanggil absen."
        )
    ),

    Exercise(
        id = "u76_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap hari sebelum kelas, guru selalu memanggil absen.",
        targetHanzi = "每天 上课 前 老师 都 点名。",
        targetPinyin = "Měitiān shàngkè qián lǎoshī dōu diǎnmíng.",
        wordChips = listOf("老师:lǎoshī", "点名。:diǎnmíng.", "都:dōu", "上课:shàngkè", "前:qián", "每天:Měitiān"),
        correctAnswer = "每天,上课,前,老师,都,点名。",
        illustrationRes = 0,
        audioToSpeak = "每天上课前老师都点名。"
    ),

    Exercise(
        id = "u76_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko ini khusus menjual teh Tiongkok.",
        targetHanzi = "这家 店 专门 卖 中国 茶。",
        targetPinyin = "Zhèjiā diàn zhuānmén mài Zhōngguó chá.",
        wordChips = listOf("这家:Zhèjiā", "店:diàn", "卖:mài", "中国:Zhōngguó", "茶。:chá.", "专门:zhuānmén"),
        correctAnswer = "这家,店,专门,卖,中国,茶。",
        audioToSpeak = "这家店专门卖中国茶。"
    )
)
