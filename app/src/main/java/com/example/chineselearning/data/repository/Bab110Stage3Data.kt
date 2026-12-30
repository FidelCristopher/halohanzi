package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab110Stage3Part1Exercises = listOf(
    Exercise(
        id = "u110_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们靠自己努力。",
        targetPinyin = "Wǒmen kào zìjǐ nǔlì.",
        targetTranslation = "Kita mengandalkan usaha sendiri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "努力。:nǔlì.", "靠:kào", "自己:zìjǐ"),
        correctAnswer = "我们,靠,自己,努力。",
        audioToSpeak = "我们靠自己努力。"
    ),
    Exercise(
        id = "u110_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我扶爷爷走路。",
        targetPinyin = "Wǒ fú yéye zǒulù.",
        targetTranslation = "Aku memapah kakek berjalan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走路。:zǒulù.", "扶:fú", "我:Wǒ", "爷爷:yéye"),
        correctAnswer = "我,扶,爷爷,走路。",
        audioToSpeak = "我扶爷爷走路。"
    ),
    Exercise(
        id = "u110_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们靠自己努力。",
        targetPinyin = "Wǒmen kào zìjǐ nǔlì.",
        targetTranslation = "Kita mengandalkan usaha sendiri.",
        sentenceWithBlank = "____ 靠 自己 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "努力。:nǔlì.", "靠:kào", "自己:zìjǐ"),
        correctAnswer = "我们,努力。",
        audioToSpeak = "我们靠自己努力。"
    ),
    Exercise(
        id = "u110_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我扶爷爷走路。",
        targetPinyin = "Wǒ fú yéye zǒulù.",
        targetTranslation = "Aku memapah kakek berjalan.",
        sentenceWithBlank = "____ 扶 爷爷 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "走路。:zǒulù.", "扶:fú", "爷爷:yéye"),
        correctAnswer = "我,走路。",
        audioToSpeak = "我扶爷爷走路。"
    ),
    Exercise(
        id = "u110_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "靠",
        targetPinyin = "kào",
        targetTranslation = "Bersandar / mengandalkan",
        correctAnswer = "Bersandar / mengandalkan",
        audioToSpeak = "靠",
        pictureOptions = listOf(
            PictureOption("u110_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u110_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u110_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u110_s3_p1_opt1_1", "Bersandar / mengandalkan", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u110_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "靠近",
        targetPinyin = "kàojìn",
        targetTranslation = "Mendekati / dekat dengan",
        correctAnswer = "Mendekati / dekat dengan",
        audioToSpeak = "靠近",
        pictureOptions = listOf(
            PictureOption("u110_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u110_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u110_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u110_s3_p1_opt2_1", "Mendekati / dekat dengan", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u110_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扶",
        targetPinyin = "fú",
        targetTranslation = "Memapah / menopang",
        correctAnswer = "Memapah / menopang",
        audioToSpeak = "扶",
        pictureOptions = listOf(
            PictureOption("u110_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u110_s3_p1_q3_pc1_opt3", "Memapah / menopang", "", R.drawable.art_rel_care, true),
            PictureOption("u110_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u110_s3_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u110_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s3_p1_m3_1", "靠", "kào", "Bersandar / mengandalkan"),
            MatchPairItem("u110_s3_p1_m3_2", "靠近", "kàojìn", "Mendekati / dekat dengan"),
            MatchPairItem("u110_s3_p1_m3_3", "扶", "fú", "Memapah / menopang")
        )
    ),

    Exercise(
        id = "u110_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersandar / mengandalkan",
        sentenceWithBlank = "靠 (________)",
        targetHanzi = "靠",
        targetPinyin = "kào",
        correctAnswer = "kao",
        keyboardKeys = listOf("k", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "靠"
    ),

    Exercise(
        id = "u110_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendekati / dekat dengan",
        sentenceWithBlank = "靠近 (________)",
        targetHanzi = "靠近",
        targetPinyin = "kàojìn",
        correctAnswer = "kaojin",
        keyboardKeys = listOf("k", "a", "o", "j", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "靠近"
    ),

    Exercise(
        id = "u110_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 靠 自己 努力。",
        targetPinyin = "Wǒmen kào zìjǐ nǔlì.",
        targetTranslation = "Kita mengandalkan usaha sendiri.",
        correctAnswer = "Kita mengandalkan usaha sendiri.",
        audioToSpeak = "我们靠自己努力。",
        options = listOf(
            "Kita mengandalkan usaha sendiri.",
            "Akhir pekan aku menemani orang tua di rumah.",
            "Aku memapah kakek berjalan.",
            "Rumahku dekat dengan sekolah, sangat praktis."
        )
    ),

    Exercise(
        id = "u110_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 扶 爷爷 走路。",
        targetPinyin = "Wǒ fú yéye zǒulù.",
        targetTranslation = "Aku memapah kakek berjalan.",
        correctAnswer = "Aku memapah kakek berjalan.",
        illustrationRes = 0,
        audioToSpeak = "我扶爷爷走路。",
        options = listOf(
            "Aku memapah kakek berjalan.",
            "Selamat datang semuanya untuk berkunjung.",
            "Anak-anak duduk melingkar bersama.",
            "Banyak teman datang memberi selamat ulang tahun kepadanya."
        )
    ),

    Exercise(
        id = "u110_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita mengandalkan usaha sendiri.",
        targetHanzi = "我们 靠 自己 努力。",
        targetPinyin = "Wǒmen kào zìjǐ nǔlì.",
        wordChips = listOf("我们:Wǒmen", "努力。:nǔlì.", "靠:kào", "自己:zìjǐ"),
        correctAnswer = "我们,靠,自己,努力。",
        illustrationRes = 0,
        audioToSpeak = "我们靠自己努力。"
    ),

    Exercise(
        id = "u110_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku memapah kakek berjalan.",
        targetHanzi = "我 扶 爷爷 走路。",
        targetPinyin = "Wǒ fú yéye zǒulù.",
        wordChips = listOf("走路。:zǒulù.", "扶:fú", "我:Wǒ", "爷爷:yéye"),
        correctAnswer = "我,扶,爷爷,走路。",
        audioToSpeak = "我扶爷爷走路。"
    )
)

val bab110Stage3Part2Exercises = listOf(
    Exercise(
        id = "u110_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "靠近",
        targetPinyin = "kàojìn",
        targetTranslation = "Mendekati / dekat dengan",
        correctAnswer = "Mendekati / dekat dengan",
        audioToSpeak = "靠近",
        pictureOptions = listOf(
            PictureOption("u110_s3_p2_opt1_1", "Mendekati / dekat dengan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u110_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u110_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u110_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u110_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扶",
        targetPinyin = "fú",
        targetTranslation = "Memapah / menopang",
        correctAnswer = "Memapah / menopang",
        audioToSpeak = "扶",
        pictureOptions = listOf(
            PictureOption("u110_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u110_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u110_s3_p2_opt2_1", "Memapah / menopang", "", R.drawable.art_rel_care, true),
            PictureOption("u110_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u110_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "靠",
        targetPinyin = "kào",
        targetTranslation = "Bersandar / mengandalkan",
        correctAnswer = "Bersandar / mengandalkan",
        audioToSpeak = "靠",
        pictureOptions = listOf(
            PictureOption("u110_s3_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u110_s3_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u110_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u110_s3_p2_q3_pc1_opt2", "Bersandar / mengandalkan", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u110_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s3_p2_m3_1", "靠", "kào", "Bersandar / mengandalkan"),
            MatchPairItem("u110_s3_p2_m3_2", "靠近", "kàojìn", "Mendekati / dekat dengan"),
            MatchPairItem("u110_s3_p2_m3_3", "扶", "fú", "Memapah / menopang")
        )
    ),

    Exercise(
        id = "u110_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendekati / dekat dengan",
        sentenceWithBlank = "靠近 (________)",
        targetHanzi = "靠近",
        targetPinyin = "kàojìn",
        correctAnswer = "kaojin",
        keyboardKeys = listOf("k", "a", "o", "j", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "靠近"
    ),

    Exercise(
        id = "u110_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memapah / menopang",
        sentenceWithBlank = "扶 (________)",
        targetHanzi = "扶",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "扶"
    ),

    Exercise(
        id = "u110_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 家 靠近 学校， 很 方便。",
        targetPinyin = "Wǒ jiā kàojìn xuéxiào, hěn fāngbiàn.",
        targetTranslation = "Rumahku dekat dengan sekolah, sangat praktis.",
        correctAnswer = "Rumahku dekat dengan sekolah, sangat praktis.",
        audioToSpeak = "我家靠近学校，很方便。",
        options = listOf(
            "Rumahku dekat dengan sekolah, sangat praktis.",
            "Kita mengandalkan usaha sendiri.",
            "Aku memapah kakek berjalan.",
            "Dia memapah nenek naik tangga pelan-pelan."
        )
    ),

    Exercise(
        id = "u110_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 扶 着 奶奶 慢慢 上楼。",
        targetPinyin = "Tā fú zhe nǎinai mànmàn shànglóu.",
        targetTranslation = "Dia memapah nenek naik tangga pelan-pelan.",
        correctAnswer = "Dia memapah nenek naik tangga pelan-pelan.",
        illustrationRes = 0,
        audioToSpeak = "他扶着奶奶慢慢上楼。",
        options = listOf(
            "Dia memapah nenek naik tangga pelan-pelan.",
            "Anak-anak duduk melingkar bersama.",
            "Banyak teman datang memberi selamat ulang tahun kepadanya.",
            "Semua orang duduk mengelilingi meja makan malam."
        )
    ),

    Exercise(
        id = "u110_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumahku dekat dengan sekolah, sangat praktis.",
        targetHanzi = "我 家 靠近 学校， 很 方便。",
        targetPinyin = "Wǒ jiā kàojìn xuéxiào, hěn fāngbiàn.",
        wordChips = listOf("很:hěn", "学校，:xuéxiào,", "家:jiā", "靠近:kàojìn", "我:Wǒ", "方便。:fāngbiàn."),
        correctAnswer = "我,家,靠近,学校，,很,方便。",
        illustrationRes = 0,
        audioToSpeak = "我家靠近学校，很方便。"
    ),

    Exercise(
        id = "u110_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memapah nenek naik tangga pelan-pelan.",
        targetHanzi = "他 扶 着 奶奶 慢慢 上楼。",
        targetPinyin = "Tā fú zhe nǎinai mànmàn shànglóu.",
        wordChips = listOf("他:Tā", "慢慢:mànmàn", "上楼。:shànglóu.", "扶:fú", "着:zhe", "奶奶:nǎinai"),
        correctAnswer = "他,扶,着,奶奶,慢慢,上楼。",
        audioToSpeak = "他扶着奶奶慢慢上楼。"
    )
)
