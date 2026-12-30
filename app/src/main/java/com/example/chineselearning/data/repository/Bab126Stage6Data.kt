package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab126Stage6Part1Exercises = listOf(
    Exercise(
        id = "u126_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地上有很多石头。",
        targetPinyin = "Dìshàng yǒu hěnduō shítou.",
        targetTranslation = "Di tanah ada banyak batu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "很多:hěnduō", "石头。:shítou.", "地上:Dìshàng"),
        correctAnswer = "地上,有,很多,石头。",
        audioToSpeak = "地上有很多石头。"
    ),
    Exercise(
        id = "u126_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你别说傻话。",
        targetPinyin = "Nǐ bié shuō shǎ huà.",
        targetTranslation = "Kamu jangan bicara hal bodoh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("别:bié", "你:Nǐ", "傻:shǎ", "话。:huà.", "说:shuō"),
        correctAnswer = "你,别,说,傻,话。",
        audioToSpeak = "你别说傻话。"
    ),
    Exercise(
        id = "u126_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地上有很多石头。",
        targetPinyin = "Dìshàng yǒu hěnduō shítou.",
        targetTranslation = "Di tanah ada banyak batu.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地上:Dìshàng", "石头。:shítou.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "地上,石头。",
        audioToSpeak = "地上有很多石头。"
    ),
    Exercise(
        id = "u126_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你别说傻话。",
        targetPinyin = "Nǐ bié shuō shǎ huà.",
        targetTranslation = "Kamu jangan bicara hal bodoh.",
        sentenceWithBlank = "____ 别 说 傻 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "话。:huà.", "别:bié", "傻:shǎ"),
        correctAnswer = "你,话。",
        audioToSpeak = "你别说傻话。"
    ),
    Exercise(
        id = "u126_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建造",
        targetPinyin = "jiànzào",
        targetTranslation = "membangun",
        correctAnswer = "membangun",
        audioToSpeak = "建造",
        pictureOptions = listOf(
            PictureOption("u126_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u126_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u126_s6_p1_opt1_1", "membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u126_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u126_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "石头",
        targetPinyin = "shítou",
        targetTranslation = "batu",
        correctAnswer = "batu",
        audioToSpeak = "石头",
        pictureOptions = listOf(
            PictureOption("u126_s6_p1_opt2_1", "batu", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u126_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u126_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u126_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u126_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "傻",
        targetPinyin = "shǎ",
        targetTranslation = "bodoh, polos",
        correctAnswer = "bodoh, polos",
        audioToSpeak = "傻",
        pictureOptions = listOf(
            PictureOption("u126_s6_p1_q3_pc1_opt2", "bodoh, polos", "", R.drawable.art_child_girl, true),
            PictureOption("u126_s6_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u126_s6_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u126_s6_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u126_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s6_p1_m3_1", "建造", "jiànzào", "membangun"),
            MatchPairItem("u126_s6_p1_m3_2", "石头", "shítou", "batu"),
            MatchPairItem("u126_s6_p1_m3_3", "傻", "shǎ", "bodoh, polos")
        )
    ),

    Exercise(
        id = "u126_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun",
        sentenceWithBlank = "建造 (________)",
        targetHanzi = "建造",
        targetPinyin = "jiànzào",
        correctAnswer = "jianzao",
        keyboardKeys = listOf("j", "i", "a", "n", "z", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "建造"
    ),

    Exercise(
        id = "u126_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batu",
        sentenceWithBlank = "石头 (________)",
        targetHanzi = "石头",
        targetPinyin = "shítou",
        correctAnswer = "shitou",
        keyboardKeys = listOf("s", "h", "i", "t", "o", "u", "a", "e", "n", "g", "l", "m"),
        audioToSpeak = "石头"
    ),

    Exercise(
        id = "u126_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地上 有 很多 石头。",
        targetPinyin = "Dìshàng yǒu hěnduō shítou.",
        targetTranslation = "Di tanah ada banyak batu.",
        correctAnswer = "Di tanah ada banyak batu.",
        audioToSpeak = "地上有很多石头。",
        options = listOf(
            "Di tanah ada banyak batu.",
            "Dia berdiri di belakang.",
            "Jangan membicarakan keburukan orang di belakangnya.",
            "Kayu ini ditaruh di dalam ruangan."
        )
    ),

    Exercise(
        id = "u126_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 别 说 傻 话。",
        targetPinyin = "Nǐ bié shuō shǎ huà.",
        targetTranslation = "Kamu jangan bicara hal bodoh.",
        correctAnswer = "Kamu jangan bicara hal bodoh.",
        illustrationRes = 0,
        audioToSpeak = "你别说傻话。",
        options = listOf(
            "Kamu jangan bicara hal bodoh.",
            "Di tanah ada banyak batu.",
            "Para pekerja memakai batu untuk membangun jembatan ini.",
            "Dia meski agak polos, tapi sangat baik hati."
        )
    ),

    Exercise(
        id = "u126_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tanah ada banyak batu.",
        targetHanzi = "地上 有 很多 石头。",
        targetPinyin = "Dìshàng yǒu hěnduō shítou.",
        wordChips = listOf("有:yǒu", "很多:hěnduō", "石头。:shítou.", "地上:Dìshàng"),
        correctAnswer = "地上,有,很多,石头。",
        illustrationRes = 0,
        audioToSpeak = "地上有很多石头。"
    ),

    Exercise(
        id = "u126_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu jangan bicara hal bodoh.",
        targetHanzi = "你 别 说 傻 话。",
        targetPinyin = "Nǐ bié shuō shǎ huà.",
        wordChips = listOf("别:bié", "你:Nǐ", "傻:shǎ", "话。:huà.", "说:shuō"),
        correctAnswer = "你,别,说,傻,话。",
        audioToSpeak = "你别说傻话。"
    )
)

val bab126Stage6Part2Exercises = listOf(
    Exercise(
        id = "u126_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "石头",
        targetPinyin = "shítou",
        targetTranslation = "batu",
        correctAnswer = "batu",
        audioToSpeak = "石头",
        pictureOptions = listOf(
            PictureOption("u126_s6_p2_opt1_1", "batu", "", R.drawable.art_edu_study, true),
            PictureOption("u126_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u126_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u126_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u126_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "傻",
        targetPinyin = "shǎ",
        targetTranslation = "bodoh, polos",
        correctAnswer = "bodoh, polos",
        audioToSpeak = "傻",
        pictureOptions = listOf(
            PictureOption("u126_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u126_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u126_s6_p2_opt2_1", "bodoh, polos", "", R.drawable.art_child_girl, true),
            PictureOption("u126_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u126_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建造",
        targetPinyin = "jiànzào",
        targetTranslation = "membangun",
        correctAnswer = "membangun",
        audioToSpeak = "建造",
        pictureOptions = listOf(
            PictureOption("u126_s6_p2_q3_pc1_opt1", "membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u126_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u126_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u126_s6_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u126_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s6_p2_m3_1", "建造", "jiànzào", "membangun"),
            MatchPairItem("u126_s6_p2_m3_2", "石头", "shítou", "batu"),
            MatchPairItem("u126_s6_p2_m3_3", "傻", "shǎ", "bodoh, polos")
        )
    ),

    Exercise(
        id = "u126_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batu",
        sentenceWithBlank = "石头 (________)",
        targetHanzi = "石头",
        targetPinyin = "shítou",
        correctAnswer = "shitou",
        keyboardKeys = listOf("s", "h", "i", "t", "o", "u", "a", "e", "n", "g", "l", "m"),
        audioToSpeak = "石头"
    ),

    Exercise(
        id = "u126_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bodoh, polos",
        sentenceWithBlank = "傻 (________)",
        targetHanzi = "傻",
        targetPinyin = "shǎ",
        correctAnswer = "sha",
        keyboardKeys = listOf("s", "h", "a", "e", "i", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "傻"
    ),

    Exercise(
        id = "u126_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工人们 用 石头 建造 这座 桥。",
        targetPinyin = "Gōngrénmen yòng shítou jiànzào zhèzuò qiáo.",
        targetTranslation = "Para pekerja memakai batu untuk membangun jembatan ini.",
        correctAnswer = "Para pekerja memakai batu untuk membangun jembatan ini.",
        audioToSpeak = "工人们用石头建造这座桥。",
        options = listOf(
            "Para pekerja memakai batu untuk membangun jembatan ini.",
            "Jangan membicarakan keburukan orang di belakangnya.",
            "Kayu ini ditaruh di dalam ruangan.",
            "Robot bisa menyapu lantai."
        )
    ),

    Exercise(
        id = "u126_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 虽然 有点 傻， 但很 善良。",
        targetPinyin = "Tā suīrán yǒudiǎn shǎ, dànhěn shànliáng.",
        targetTranslation = "Dia meski agak polos, tapi sangat baik hati.",
        correctAnswer = "Dia meski agak polos, tapi sangat baik hati.",
        illustrationRes = 0,
        audioToSpeak = "他虽然有点傻，但很善良。",
        options = listOf(
            "Dia meski agak polos, tapi sangat baik hati.",
            "Kamu jangan bicara hal bodoh.",
            "Para pekerja memakai batu untuk membangun jembatan ini.",
            "Kami besok menuju ke Beijing."
        )
    ),

    Exercise(
        id = "u126_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para pekerja memakai batu untuk membangun jembatan ini.",
        targetHanzi = "工人们 用 石头 建造 这座 桥。",
        targetPinyin = "Gōngrénmen yòng shítou jiànzào zhèzuò qiáo.",
        wordChips = listOf("工人们:Gōngrénmen", "桥。:qiáo.", "石头:shítou", "这座:zhèzuò", "用:yòng", "建造:jiànzào"),
        correctAnswer = "工人们,用,石头,建造,这座,桥。",
        illustrationRes = 0,
        audioToSpeak = "工人们用石头建造这座桥。"
    ),

    Exercise(
        id = "u126_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meski agak polos, tapi sangat baik hati.",
        targetHanzi = "他 虽然 有点 傻， 但很 善良。",
        targetPinyin = "Tā suīrán yǒudiǎn shǎ, dànhěn shànliáng.",
        wordChips = listOf("但很:dànhěn", "虽然:suīrán", "他:Tā", "傻，:shǎ,", "善良。:shànliáng.", "有点:yǒudiǎn"),
        correctAnswer = "他,虽然,有点,傻，,但很,善良。",
        audioToSpeak = "他虽然有点傻，但很善良。"
    )
)
