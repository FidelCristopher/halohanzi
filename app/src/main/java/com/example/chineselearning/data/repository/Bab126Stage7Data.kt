package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab126Stage7Part1Exercises = listOf(
    Exercise(
        id = "u126_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们明天前往北京。",
        targetPinyin = "Wǒmen míngtiān qiánwǎng Běijīng.",
        targetTranslation = "Kami besok menuju ke Beijing.",
        dialogueSpeakerText = "我买了往返机票。",
        dialogueSpeakerPinyin = "Wǒ mǎile wǎngfǎn jīpiào.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "明天:míngtiān", "北京。:Běijīng.", "前往:qiánwǎng"),
        correctAnswer = "我们,明天,前往,北京。",
        audioToSpeak = "我们明天前往北京。"
    ),
    Exercise(
        id = "u126_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了往返机票。",
        targetPinyin = "Wǒ mǎile wǎngfǎn jīpiào.",
        targetTranslation = "Saya membeli tiket pesawat pulang-pergi.",
        dialogueSpeakerText = "我们明天前往北京。",
        dialogueSpeakerPinyin = "Wǒmen míngtiān qiánwǎng Běijīng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("机票。:jīpiào.", "买了:mǎile", "我:Wǒ", "往返:wǎngfǎn"),
        correctAnswer = "我,买了,往返,机票。",
        audioToSpeak = "我买了往返机票。"
    ),
    Exercise(
        id = "u126_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们明天前往北京。",
        targetPinyin = "Wǒmen míngtiān qiánwǎng Běijīng.",
        targetTranslation = "Kami besok menuju ke Beijing.",
        sentenceWithBlank = "____ 明天 前往 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "北京。:Běijīng.", "明天:míngtiān", "前往:qiánwǎng"),
        correctAnswer = "我们,北京。",
        audioToSpeak = "我们明天前往北京。"
    ),
    Exercise(
        id = "u126_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了往返机票。",
        targetPinyin = "Wǒ mǎile wǎngfǎn jīpiào.",
        targetTranslation = "Saya membeli tiket pesawat pulang-pergi.",
        sentenceWithBlank = "____ 买了 往返 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "机票。:jīpiào.", "买了:mǎile", "往返:wǎngfǎn"),
        correctAnswer = "我,机票。",
        audioToSpeak = "我买了往返机票。"
    ),
    Exercise(
        id = "u126_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前往",
        targetPinyin = "qiánwǎng",
        targetTranslation = "menuju ke",
        correctAnswer = "menuju ke",
        audioToSpeak = "前往",
        pictureOptions = listOf(
            PictureOption("u126_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u126_s7_p1_opt1_1", "menuju ke", "", R.drawable.art_pos_front, true),
            PictureOption("u126_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u126_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u126_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往返",
        targetPinyin = "wǎngfǎn",
        targetTranslation = "bolak-balik",
        correctAnswer = "bolak-balik",
        audioToSpeak = "往返",
        pictureOptions = listOf(
            PictureOption("u126_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u126_s7_p1_opt2_1", "bolak-balik", "", R.drawable.art_digi_internet, true),
            PictureOption("u126_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u126_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u126_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s7_p1_m3_1", "前往", "qiánwǎng", "menuju ke"),
            MatchPairItem("u126_s7_p1_m3_2", "往返", "wǎngfǎn", "bolak-balik")
        )
    ),

    Exercise(
        id = "u126_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menuju ke",
        sentenceWithBlank = "前往 (________)",
        targetHanzi = "前往",
        targetPinyin = "qiánwǎng",
        correctAnswer = "qianwang",
        keyboardKeys = listOf("q", "i", "a", "n", "w", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "前往"
    ),

    Exercise(
        id = "u126_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bolak-balik",
        sentenceWithBlank = "往返 (________)",
        targetHanzi = "往返",
        targetPinyin = "wǎngfǎn",
        correctAnswer = "wangfan",
        keyboardKeys = listOf("w", "a", "n", "g", "f", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "往返"
    ),

    Exercise(
        id = "u126_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 明天 前往 北京。",
        targetPinyin = "Wǒmen míngtiān qiánwǎng Běijīng.",
        targetTranslation = "Kami besok menuju ke Beijing.",
        correctAnswer = "Kami besok menuju ke Beijing.",
        audioToSpeak = "我们明天前往北京。",
        options = listOf(
            "Kami besok menuju ke Beijing.",
            "Kayu ini ditaruh di dalam ruangan.",
            "Robot bisa menyapu lantai.",
            "Ini adalah lembaga penelitian."
        )
    ),

    Exercise(
        id = "u126_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 买了 往返 机票。",
        targetPinyin = "Wǒ mǎile wǎngfǎn jīpiào.",
        targetTranslation = "Saya membeli tiket pesawat pulang-pergi.",
        correctAnswer = "Saya membeli tiket pesawat pulang-pergi.",
        illustrationRes = 0,
        audioToSpeak = "我买了往返机票。",
        options = listOf(
            "Saya membeli tiket pesawat pulang-pergi.",
            "Dia meski agak polos, tapi sangat baik hati.",
            "Kami besok menuju ke Beijing.",
            "Dia setiap hari bolak-balik antara rumah dan kantor."
        )
    ),

    Exercise(
        id = "u126_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami besok menuju ke Beijing.",
        targetHanzi = "我们 明天 前往 北京。",
        targetPinyin = "Wǒmen míngtiān qiánwǎng Běijīng.",
        wordChips = listOf("我们:Wǒmen", "明天:míngtiān", "北京。:Běijīng.", "前往:qiánwǎng"),
        correctAnswer = "我们,明天,前往,北京。",
        illustrationRes = 0,
        audioToSpeak = "我们明天前往北京。"
    ),

    Exercise(
        id = "u126_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membeli tiket pesawat pulang-pergi.",
        targetHanzi = "我 买了 往返 机票。",
        targetPinyin = "Wǒ mǎile wǎngfǎn jīpiào.",
        wordChips = listOf("机票。:jīpiào.", "买了:mǎile", "我:Wǒ", "往返:wǎngfǎn"),
        correctAnswer = "我,买了,往返,机票。",
        audioToSpeak = "我买了往返机票。"
    )
)

val bab126Stage7Part2Exercises = listOf(
    Exercise(
        id = "u126_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往返",
        targetPinyin = "wǎngfǎn",
        targetTranslation = "bolak-balik",
        correctAnswer = "bolak-balik",
        audioToSpeak = "往返",
        pictureOptions = listOf(
            PictureOption("u126_s7_p2_opt1_1", "bolak-balik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u126_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u126_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u126_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u126_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前往",
        targetPinyin = "qiánwǎng",
        targetTranslation = "menuju ke",
        correctAnswer = "menuju ke",
        audioToSpeak = "前往",
        pictureOptions = listOf(
            PictureOption("u126_s7_p2_q2_pc1_opt2", "menuju ke", "", R.drawable.art_pos_front, true),
            PictureOption("u126_s7_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u126_s7_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u126_s7_p2_q2_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u126_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s7_p2_m2_1", "前往", "qiánwǎng", "menuju ke"),
            MatchPairItem("u126_s7_p2_m2_2", "往返", "wǎngfǎn", "bolak-balik")
        )
    ),

    Exercise(
        id = "u126_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bolak-balik",
        sentenceWithBlank = "往返 (________)",
        targetHanzi = "往返",
        targetPinyin = "wǎngfǎn",
        correctAnswer = "wangfan",
        keyboardKeys = listOf("w", "a", "n", "g", "f", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "往返"
    ),

    Exercise(
        id = "u126_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 往返 于家 和 公司。",
        targetPinyin = "Tā měitiān wǎngfǎn yújiā hé gōngsī.",
        targetTranslation = "Dia setiap hari bolak-balik antara rumah dan kantor.",
        correctAnswer = "Dia setiap hari bolak-balik antara rumah dan kantor.",
        audioToSpeak = "他每天往返于家和公司。",
        options = listOf(
            "Dia setiap hari bolak-balik antara rumah dan kantor.",
            "Robot bisa menyapu lantai.",
            "Ini adalah lembaga penelitian.",
            "Teknologi membawa banyak kemudahan bagi manusia."
        )
    ),

    Exercise(
        id = "u126_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 准备 一起 前往 机场。",
        targetPinyin = "Dàjiā zhǔnbèi yìqǐ qiánwǎng jīchǎng.",
        targetTranslation = "Semua orang bersiap menuju bandara bersama.",
        correctAnswer = "Semua orang bersiap menuju bandara bersama.",
        illustrationRes = 0,
        audioToSpeak = "大家准备一起前往机场。",
        options = listOf(
            "Semua orang bersiap menuju bandara bersama.",
            "Kami besok menuju ke Beijing.",
            "Saya membeli tiket pesawat pulang-pergi.",
            "Dia setiap hari bolak-balik antara rumah dan kantor."
        )
    ),

    Exercise(
        id = "u126_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia setiap hari bolak-balik antara rumah dan kantor.",
        targetHanzi = "他 每天 往返 于家 和 公司。",
        targetPinyin = "Tā měitiān wǎngfǎn yújiā hé gōngsī.",
        wordChips = listOf("和:hé", "公司。:gōngsī.", "他:Tā", "于家:yújiā", "每天:měitiān", "往返:wǎngfǎn"),
        correctAnswer = "他,每天,往返,于家,和,公司。",
        illustrationRes = 0,
        audioToSpeak = "他每天往返于家和公司。"
    ),

    Exercise(
        id = "u126_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang bersiap menuju bandara bersama.",
        targetHanzi = "大家 准备 一起 前往 机场。",
        targetPinyin = "Dàjiā zhǔnbèi yìqǐ qiánwǎng jīchǎng.",
        wordChips = listOf("一起:yìqǐ", "机场。:jīchǎng.", "准备:zhǔnbèi", "前往:qiánwǎng", "大家:Dàjiā"),
        correctAnswer = "大家,准备,一起,前往,机场。",
        audioToSpeak = "大家准备一起前往机场。"
    )
)
