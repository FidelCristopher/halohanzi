package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab110Stage4Part1Exercises = listOf(
    Exercise(
        id = "u110_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "欢迎大家前来参观。",
        targetPinyin = "Huānyíng dàjiā qiánlái cānguān.",
        targetTranslation = "Selamat datang semuanya untuk berkunjung.",
        dialogueSpeakerText = "孩子们围坐在一起。",
        dialogueSpeakerPinyin = "Háizimen wéi zuò zài yīqǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("参观。:cānguān.", "欢迎:Huānyíng", "前来:qiánlái", "大家:dàjiā"),
        correctAnswer = "欢迎,大家,前来,参观。",
        audioToSpeak = "欢迎大家前来参观。"
    ),
    Exercise(
        id = "u110_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子们围坐在一起。",
        targetPinyin = "Háizimen wéi zuò zài yīqǐ.",
        targetTranslation = "Anak-anak duduk melingkar bersama.",
        dialogueSpeakerText = "欢迎大家前来参观。",
        dialogueSpeakerPinyin = "Huānyíng dàjiā qiánlái cānguān.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坐:zuò", "在:zài", "一起。:yīqǐ.", "围:wéi", "孩子们:Háizimen"),
        correctAnswer = "孩子们,围,坐,在,一起。",
        audioToSpeak = "孩子们围坐在一起。"
    ),
    Exercise(
        id = "u110_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "欢迎大家前来参观。",
        targetPinyin = "Huānyíng dàjiā qiánlái cānguān.",
        targetTranslation = "Selamat datang semuanya untuk berkunjung.",
        sentenceWithBlank = "____ 大家 前来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("欢迎:Huānyíng", "参观。:cānguān.", "前来:qiánlái", "大家:dàjiā"),
        correctAnswer = "欢迎,参观。",
        audioToSpeak = "欢迎大家前来参观。"
    ),
    Exercise(
        id = "u110_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子们围坐在一起。",
        targetPinyin = "Háizimen wéi zuò zài yīqǐ.",
        targetTranslation = "Anak-anak duduk melingkar bersama.",
        sentenceWithBlank = "____ 围 坐 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子们:Háizimen", "一起。:yīqǐ.", "坐:zuò", "在:zài"),
        correctAnswer = "孩子们,一起。",
        audioToSpeak = "孩子们围坐在一起。"
    ),
    Exercise(
        id = "u110_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前来",
        targetPinyin = "qiánlái",
        targetTranslation = "Datang berkunjung",
        correctAnswer = "Datang berkunjung",
        audioToSpeak = "前来",
        pictureOptions = listOf(
            PictureOption("u110_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u110_s4_p1_opt1_1", "Datang berkunjung", "", R.drawable.art_pos_front, true),
            PictureOption("u110_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u110_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u110_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围",
        targetPinyin = "wéi",
        targetTranslation = "Mengelilingi / melingkar",
        correctAnswer = "Mengelilingi / melingkar",
        audioToSpeak = "围",
        pictureOptions = listOf(
            PictureOption("u110_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u110_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u110_s4_p1_opt2_1", "Mengelilingi / melingkar", "", R.drawable.art_eval_trophy, true),
            PictureOption("u110_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u110_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s4_p1_m3_1", "前来", "qiánlái", "Datang berkunjung"),
            MatchPairItem("u110_s4_p1_m3_2", "围", "wéi", "Mengelilingi / melingkar")
        )
    ),

    Exercise(
        id = "u110_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Datang berkunjung",
        sentenceWithBlank = "前来 (________)",
        targetHanzi = "前来",
        targetPinyin = "qiánlái",
        correctAnswer = "qianlai",
        keyboardKeys = listOf("q", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "前来"
    ),

    Exercise(
        id = "u110_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelilingi / melingkar",
        sentenceWithBlank = "围 (________)",
        targetHanzi = "围",
        targetPinyin = "wéi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "围"
    ),

    Exercise(
        id = "u110_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 大家 前来 参观。",
        targetPinyin = "Huānyíng dàjiā qiánlái cānguān.",
        targetTranslation = "Selamat datang semuanya untuk berkunjung.",
        correctAnswer = "Selamat datang semuanya untuk berkunjung.",
        audioToSpeak = "欢迎大家前来参观。",
        options = listOf(
            "Selamat datang semuanya untuk berkunjung.",
            "Aku memapah kakek berjalan.",
            "Rumahku dekat dengan sekolah, sangat praktis.",
            "Dia memapah nenek naik tangga pelan-pelan."
        )
    ),

    Exercise(
        id = "u110_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孩子们 围 坐 在 一起。",
        targetPinyin = "Háizimen wéi zuò zài yīqǐ.",
        targetTranslation = "Anak-anak duduk melingkar bersama.",
        correctAnswer = "Anak-anak duduk melingkar bersama.",
        illustrationRes = 0,
        audioToSpeak = "孩子们围坐在一起。",
        options = listOf(
            "Anak-anak duduk melingkar bersama.",
            "Semua orang duduk mengelilingi meja makan malam.",
            "Semoga kamu beruntung!",
            "Kebiasaan ini sangat baik."
        )
    ),

    Exercise(
        id = "u110_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat datang semuanya untuk berkunjung.",
        targetHanzi = "欢迎 大家 前来 参观。",
        targetPinyin = "Huānyíng dàjiā qiánlái cānguān.",
        wordChips = listOf("参观。:cānguān.", "欢迎:Huānyíng", "前来:qiánlái", "大家:dàjiā"),
        correctAnswer = "欢迎,大家,前来,参观。",
        illustrationRes = 0,
        audioToSpeak = "欢迎大家前来参观。"
    ),

    Exercise(
        id = "u110_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak duduk melingkar bersama.",
        targetHanzi = "孩子们 围 坐 在 一起。",
        targetPinyin = "Háizimen wéi zuò zài yīqǐ.",
        wordChips = listOf("坐:zuò", "在:zài", "一起。:yīqǐ.", "围:wéi", "孩子们:Háizimen"),
        correctAnswer = "孩子们,围,坐,在,一起。",
        audioToSpeak = "孩子们围坐在一起。"
    )
)

val bab110Stage4Part2Exercises = listOf(
    Exercise(
        id = "u110_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围",
        targetPinyin = "wéi",
        targetTranslation = "Mengelilingi / melingkar",
        correctAnswer = "Mengelilingi / melingkar",
        audioToSpeak = "围",
        pictureOptions = listOf(
            PictureOption("u110_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u110_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u110_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u110_s4_p2_opt1_1", "Mengelilingi / melingkar", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u110_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前来",
        targetPinyin = "qiánlái",
        targetTranslation = "Datang berkunjung",
        correctAnswer = "Datang berkunjung",
        audioToSpeak = "前来",
        pictureOptions = listOf(
            PictureOption("u110_s4_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u110_s4_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u110_s4_p2_q2_pc1_opt2", "Datang berkunjung", "", R.drawable.art_pos_front, true),
            PictureOption("u110_s4_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u110_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s4_p2_m2_1", "前来", "qiánlái", "Datang berkunjung"),
            MatchPairItem("u110_s4_p2_m2_2", "围", "wéi", "Mengelilingi / melingkar")
        )
    ),

    Exercise(
        id = "u110_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelilingi / melingkar",
        sentenceWithBlank = "围 (________)",
        targetHanzi = "围",
        targetPinyin = "wéi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "围"
    ),

    Exercise(
        id = "u110_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 朋友 前来 祝贺 他的 生日。",
        targetPinyin = "Hěnduō péngyou qiánlái zhùhè tāde shēngrì.",
        targetTranslation = "Banyak teman datang memberi selamat ulang tahun kepadanya.",
        correctAnswer = "Banyak teman datang memberi selamat ulang tahun kepadanya.",
        audioToSpeak = "很多朋友前来祝贺他的生日。",
        options = listOf(
            "Banyak teman datang memberi selamat ulang tahun kepadanya.",
            "Rumahku dekat dengan sekolah, sangat praktis.",
            "Dia memapah nenek naik tangga pelan-pelan.",
            "Selamat datang semuanya untuk berkunjung."
        )
    ),

    Exercise(
        id = "u110_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 围 在 桌旁 吃 晚饭。",
        targetPinyin = "Dàjiā wéi zài zhuōpáng chī wǎnfàn.",
        targetTranslation = "Semua orang duduk mengelilingi meja makan malam.",
        correctAnswer = "Semua orang duduk mengelilingi meja makan malam.",
        illustrationRes = 0,
        audioToSpeak = "大家围在桌旁吃晚饭。",
        options = listOf(
            "Semua orang duduk mengelilingi meja makan malam.",
            "Semoga kamu beruntung!",
            "Kebiasaan ini sangat baik.",
            "Berlari setiap hari bermanfaat bagi kesehatan tubuh."
        )
    ),

    Exercise(
        id = "u110_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak teman datang memberi selamat ulang tahun kepadanya.",
        targetHanzi = "很多 朋友 前来 祝贺 他的 生日。",
        targetPinyin = "Hěnduō péngyou qiánlái zhùhè tāde shēngrì.",
        wordChips = listOf("生日。:shēngrì.", "前来:qiánlái", "祝贺:zhùhè", "朋友:péngyou", "很多:Hěnduō", "他的:tāde"),
        correctAnswer = "很多,朋友,前来,祝贺,他的,生日。",
        illustrationRes = 0,
        audioToSpeak = "很多朋友前来祝贺他的生日。"
    ),

    Exercise(
        id = "u110_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang duduk mengelilingi meja makan malam.",
        targetHanzi = "大家 围 在 桌旁 吃 晚饭。",
        targetPinyin = "Dàjiā wéi zài zhuōpáng chī wǎnfàn.",
        wordChips = listOf("晚饭。:wǎnfàn.", "在:zài", "围:wéi", "吃:chī", "桌旁:zhuōpáng", "大家:Dàjiā"),
        correctAnswer = "大家,围,在,桌旁,吃,晚饭。",
        audioToSpeak = "大家围在桌旁吃晚饭。"
    )
)
