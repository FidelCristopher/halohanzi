package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab190Stage3Part1Exercises = listOf(
    Exercise(
        id = "u190_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他对朋友一向非常大方",
        targetPinyin = "Tā duì péngyou yíxiàng fēicháng dàfang",
        targetTranslation = "Dia terhadap teman selalu sangat dermawan.",
        dialogueSpeakerText = "弟弟非常崇拜那位科学家",
        dialogueSpeakerPinyin = "Dìdi fēicháng chóngbài nà wèi kēxuéjiā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("对:duì", "朋友:péngyou", "非常:fēicháng", "他:Tā", "一向:yíxiàng", "大方:dàfang"),
        correctAnswer = "他,对,朋友,一向,非常,大方",
        audioToSpeak = "他对朋友一向非常大方"
    ),
    Exercise(
        id = "u190_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟非常崇拜那位科学家",
        targetPinyin = "Dìdi fēicháng chóngbài nà wèi kēxuéjiā",
        targetTranslation = "Adik laki-laki sangat mengidolakan ilmuwan itu.",
        dialogueSpeakerText = "他对朋友一向非常大方",
        dialogueSpeakerPinyin = "Tā duì péngyou yíxiàng fēicháng dàfang",
        dialogueBlankIsFirst = false,
        wordChips = listOf("位:wèi", "崇拜:chóngbài", "那:nà", "科学家:kēxuéjiā", "弟弟:Dìdi", "非常:fēicháng"),
        correctAnswer = "弟弟,非常,崇拜,那,位,科学家",
        audioToSpeak = "弟弟非常崇拜那位科学家"
    ),
    Exercise(
        id = "u190_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他对朋友一向非常大方",
        targetPinyin = "Tā duì péngyou yíxiàng fēicháng dàfang",
        targetTranslation = "Dia terhadap teman selalu sangat dermawan.",
        sentenceWithBlank = "____ 对 朋友 一向 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "大方:dàfang", "对:duì", "朋友:péngyou"),
        correctAnswer = "他,大方",
        audioToSpeak = "他对朋友一向非常大方"
    ),
    Exercise(
        id = "u190_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟非常崇拜那位科学家",
        targetPinyin = "Dìdi fēicháng chóngbài nà wèi kēxuéjiā",
        targetTranslation = "Adik laki-laki sangat mengidolakan ilmuwan itu.",
        sentenceWithBlank = "____ 非常 崇拜 那 位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "科学家:kēxuéjiā", "位:wèi", "崇拜:chóngbài"),
        correctAnswer = "弟弟,科学家",
        audioToSpeak = "弟弟非常崇拜那位科学家"
    ),
    Exercise(
        id = "u190_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大方",
        targetPinyin = "dàfang",
        targetTranslation = "dermawan / luwes",
        correctAnswer = "dermawan / luwes",
        audioToSpeak = "大方",
        pictureOptions = listOf(
            PictureOption("u190_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u190_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u190_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u190_s3_p1_opt1_1", "dermawan / luwes", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u190_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "崇拜",
        targetPinyin = "chóngbài",
        targetTranslation = "mengidolakan / memuja",
        correctAnswer = "mengidolakan / memuja",
        audioToSpeak = "崇拜",
        pictureOptions = listOf(
            PictureOption("u190_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u190_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u190_s3_p1_opt2_1", "mengidolakan / memuja", "", R.drawable.art_person_single, true),
            PictureOption("u190_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u190_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高超",
        targetPinyin = "gāochāo",
        targetTranslation = "piawai / sangat mahir",
        correctAnswer = "piawai / sangat mahir",
        audioToSpeak = "高超",
        pictureOptions = listOf(
            PictureOption("u190_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u190_s3_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u190_s3_p1_q3_pc1_opt4", "piawai / sangat mahir", "", R.drawable.art_body_height, true),
            PictureOption("u190_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u190_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s3_p1_m3_1", "大方", "dàfang", "dermawan / luwes"),
            MatchPairItem("u190_s3_p1_m3_2", "崇拜", "chóngbài", "mengidolakan / memuja"),
            MatchPairItem("u190_s3_p1_m3_3", "高超", "gāochāo", "piawai / sangat mahir")
        )
    ),

    Exercise(
        id = "u190_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dermawan / luwes",
        sentenceWithBlank = "大方 (________)",
        targetHanzi = "大方",
        targetPinyin = "dàfang",
        correctAnswer = "dafang",
        keyboardKeys = listOf("d", "a", "f", "n", "g", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "大方"
    ),

    Exercise(
        id = "u190_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengidolakan / memuja",
        sentenceWithBlank = "崇拜 (________)",
        targetHanzi = "崇拜",
        targetPinyin = "chóngbài",
        correctAnswer = "chongbai",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "b", "a", "i", "e", "u", "s", "t"),
        audioToSpeak = "崇拜"
    ),

    Exercise(
        id = "u190_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 对 朋友 一向 非常 大方",
        targetPinyin = "Tā duì péngyou yíxiàng fēicháng dàfang",
        targetTranslation = "Dia terhadap teman selalu sangat dermawan.",
        correctAnswer = "Dia terhadap teman selalu sangat dermawan.",
        audioToSpeak = "他对朋友一向非常大方",
        options = listOf(
            "Dia terhadap teman selalu sangat dermawan.",
            "Persahabatan di antara mereka sangat tulus dan sederhana.",
            "Adik laki-laki sangat mengidolakan ilmuwan itu.",
            "Keahlian medis dokter ini sangat piawai."
        )
    ),

    Exercise(
        id = "u190_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 非常 崇拜 那 位 科学家",
        targetPinyin = "Dìdi fēicháng chóngbài nà wèi kēxuéjiā",
        targetTranslation = "Adik laki-laki sangat mengidolakan ilmuwan itu.",
        correctAnswer = "Adik laki-laki sangat mengidolakan ilmuwan itu.",
        illustrationRes = 0,
        audioToSpeak = "弟弟非常崇拜那位科学家",
        options = listOf(
            "Adik laki-laki sangat mengidolakan ilmuwan itu.",
            "Dia dengan hati-hati mengelap gitar kesayangannya.",
            "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
            "Sebentar lagi mau hujan, ayo cepat pulang."
        )
    ),

    Exercise(
        id = "u190_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia terhadap teman selalu sangat dermawan.",
        targetHanzi = "他 对 朋友 一向 非常 大方",
        targetPinyin = "Tā duì péngyou yíxiàng fēicháng dàfang",
        wordChips = listOf("对:duì", "朋友:péngyou", "非常:fēicháng", "他:Tā", "一向:yíxiàng", "大方:dàfang"),
        correctAnswer = "他,对,朋友,一向,非常,大方",
        illustrationRes = 0,
        audioToSpeak = "他对朋友一向非常大方"
    ),

    Exercise(
        id = "u190_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki sangat mengidolakan ilmuwan itu.",
        targetHanzi = "弟弟 非常 崇拜 那 位 科学家",
        targetPinyin = "Dìdi fēicháng chóngbài nà wèi kēxuéjiā",
        wordChips = listOf("位:wèi", "崇拜:chóngbài", "那:nà", "科学家:kēxuéjiā", "弟弟:Dìdi", "非常:fēicháng"),
        correctAnswer = "弟弟,非常,崇拜,那,位,科学家",
        audioToSpeak = "弟弟非常崇拜那位科学家"
    )
)

val bab190Stage3Part2Exercises = listOf(
    Exercise(
        id = "u190_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "崇拜",
        targetPinyin = "chóngbài",
        targetTranslation = "mengidolakan / memuja",
        correctAnswer = "mengidolakan / memuja",
        audioToSpeak = "崇拜",
        pictureOptions = listOf(
            PictureOption("u190_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u190_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u190_s3_p2_opt1_1", "mengidolakan / memuja", "", R.drawable.art_person_single, true),
            PictureOption("u190_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u190_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高超",
        targetPinyin = "gāochāo",
        targetTranslation = "piawai / sangat mahir",
        correctAnswer = "piawai / sangat mahir",
        audioToSpeak = "高超",
        pictureOptions = listOf(
            PictureOption("u190_s3_p2_opt2_1", "piawai / sangat mahir", "", R.drawable.art_body_height, true),
            PictureOption("u190_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u190_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u190_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u190_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大方",
        targetPinyin = "dàfang",
        targetTranslation = "dermawan / luwes",
        correctAnswer = "dermawan / luwes",
        audioToSpeak = "大方",
        pictureOptions = listOf(
            PictureOption("u190_s3_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u190_s3_p2_q3_pc1_opt2", "dermawan / luwes", "", R.drawable.art_work_gentleman, true),
            PictureOption("u190_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u190_s3_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u190_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s3_p2_m3_1", "大方", "dàfang", "dermawan / luwes"),
            MatchPairItem("u190_s3_p2_m3_2", "崇拜", "chóngbài", "mengidolakan / memuja"),
            MatchPairItem("u190_s3_p2_m3_3", "高超", "gāochāo", "piawai / sangat mahir")
        )
    ),

    Exercise(
        id = "u190_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengidolakan / memuja",
        sentenceWithBlank = "崇拜 (________)",
        targetHanzi = "崇拜",
        targetPinyin = "chóngbài",
        correctAnswer = "chongbai",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "b", "a", "i", "e", "u", "s", "t"),
        audioToSpeak = "崇拜"
    ),

    Exercise(
        id = "u190_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "piawai / sangat mahir",
        sentenceWithBlank = "高超 (________)",
        targetHanzi = "高超",
        targetPinyin = "gāochāo",
        correctAnswer = "gaochao",
        keyboardKeys = listOf("g", "a", "o", "c", "h", "e", "i", "u", "n", "s", "t", "l"),
        audioToSpeak = "高超"
    ),

    Exercise(
        id = "u190_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 医生 的 医术 十分 高超",
        targetPinyin = "Zhè wèi yīshēng de yīshù shífēn gāochāo",
        targetTranslation = "Keahlian medis dokter ini sangat piawai.",
        correctAnswer = "Keahlian medis dokter ini sangat piawai.",
        audioToSpeak = "这位医生的医术十分高超",
        options = listOf(
            "Keahlian medis dokter ini sangat piawai.",
            "Dia terhadap teman selalu sangat dermawan.",
            "Adik laki-laki sangat mengidolakan ilmuwan itu.",
            "Cara bicara dan sikapnya sangat luwes."
        )
    ),

    Exercise(
        id = "u190_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 说话 举止 落落 大方",
        targetPinyin = "Tā shuōhuà jǔzhǐ luòluò dàfang",
        targetTranslation = "Cara bicara dan sikapnya sangat luwes.",
        correctAnswer = "Cara bicara dan sikapnya sangat luwes.",
        illustrationRes = 0,
        audioToSpeak = "她说话举止落落大方",
        options = listOf(
            "Cara bicara dan sikapnya sangat luwes.",
            "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
            "Sebentar lagi mau hujan, ayo cepat pulang.",
            "Dia meminjamkan buku kesayangannya kepadaku."
        )
    ),

    Exercise(
        id = "u190_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keahlian medis dokter ini sangat piawai.",
        targetHanzi = "这 位 医生 的 医术 十分 高超",
        targetPinyin = "Zhè wèi yīshēng de yīshù shífēn gāochāo",
        wordChips = listOf("位:wèi", "十分:shífēn", "高超:gāochāo", "这:Zhè", "医生:yīshēng", "的:de", "医术:yīshù"),
        correctAnswer = "这,位,医生,的,医术,十分,高超",
        illustrationRes = 0,
        audioToSpeak = "这位医生的医术十分高超"
    ),

    Exercise(
        id = "u190_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cara bicara dan sikapnya sangat luwes.",
        targetHanzi = "她 说话 举止 落落 大方",
        targetPinyin = "Tā shuōhuà jǔzhǐ luòluò dàfang",
        wordChips = listOf("举止:jǔzhǐ", "她:Tā", "说话:shuōhuà", "落落:luòluò", "大方:dàfang"),
        correctAnswer = "她,说话,举止,落落,大方",
        audioToSpeak = "她说话举止落落大方"
    )
)
