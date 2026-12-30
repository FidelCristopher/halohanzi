package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage2Part1Exercises = listOf(
    Exercise(
        id = "u172_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "电话一直占线。",
        targetPinyin = "Diànhuà yìzhí zhànxiàn.",
        targetTranslation = "Teleponnya terus-menerus sibuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电话:Diànhuà", "占线。:zhànxiàn.", "一直:yìzhí"),
        correctAnswer = "电话,一直,占线。",
        audioToSpeak = "电话一直占线。"
    ),
    Exercise(
        id = "u172_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请给我留言。",
        targetPinyin = "Qǐng gěi wǒ liúyán.",
        targetTranslation = "Silakan tinggalkan pesan untuk saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "我:wǒ", "给:gěi", "留言。:liúyán."),
        correctAnswer = "请,给,我,留言。",
        audioToSpeak = "请给我留言。"
    ),
    Exercise(
        id = "u172_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "电话一直占线。",
        targetPinyin = "Diànhuà yìzhí zhànxiàn.",
        targetTranslation = "Teleponnya terus-menerus sibuk.",
        sentenceWithBlank = "____ 一直 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("电话:Diànhuà", "占线。:zhànxiàn.", "一直:yìzhí", "请:Qǐng"),
        correctAnswer = "电话,占线。",
        audioToSpeak = "电话一直占线。"
    ),
    Exercise(
        id = "u172_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请给我留言。",
        targetPinyin = "Qǐng gěi wǒ liúyán.",
        targetTranslation = "Silakan tinggalkan pesan untuk saya.",
        sentenceWithBlank = "____ 给 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "留言。:liúyán.", "我:wǒ", "给:gěi"),
        correctAnswer = "请,留言。",
        audioToSpeak = "请给我留言。"
    ),
    Exercise(
        id = "u172_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留言",
        targetPinyin = "liúyán",
        targetTranslation = "Meninggalkan pesan / pesan",
        correctAnswer = "Meninggalkan pesan / pesan",
        audioToSpeak = "留言",
        pictureOptions = listOf(
            PictureOption("u172_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u172_s2_p1_opt1_1", "Meninggalkan pesan / pesan", "", R.drawable.art_body_mouth, true),
            PictureOption("u172_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u172_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转告",
        targetPinyin = "zhuǎngào",
        targetTranslation = "Menyampaikan pesan",
        correctAnswer = "Menyampaikan pesan",
        audioToSpeak = "转告",
        pictureOptions = listOf(
            PictureOption("u172_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u172_s2_p1_opt2_1", "Menyampaikan pesan", "", R.drawable.art_weather_snow, true),
            PictureOption("u172_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u172_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u172_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占线",
        targetPinyin = "zhànxiàn",
        targetTranslation = "Saluran telepon sibuk",
        correctAnswer = "Saluran telepon sibuk",
        audioToSpeak = "占线",
        pictureOptions = listOf(
            PictureOption("u172_s2_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u172_s2_p1_q3_pc1_opt3", "Saluran telepon sibuk", "", R.drawable.art_log_question, true),
            PictureOption("u172_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u172_s2_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u172_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s2_p1_m3_1", "留言", "liúyán", "Meninggalkan pesan / pesan"),
            MatchPairItem("u172_s2_p1_m3_2", "转告", "zhuǎngào", "Menyampaikan pesan"),
            MatchPairItem("u172_s2_p1_m3_3", "占线", "zhànxiàn", "Saluran telepon sibuk")
        )
    ),

    Exercise(
        id = "u172_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meninggalkan pesan / pesan",
        sentenceWithBlank = "留言 (________)",
        targetHanzi = "留言",
        targetPinyin = "liúyán",
        correctAnswer = "liuyan",
        keyboardKeys = listOf("l", "i", "u", "y", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "留言"
    ),

    Exercise(
        id = "u172_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyampaikan pesan",
        sentenceWithBlank = "转告 (________)",
        targetHanzi = "转告",
        targetPinyin = "zhuǎngào",
        correctAnswer = "zhuangao",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "o", "e", "i", "s", "t", "l"),
        audioToSpeak = "转告"
    ),

    Exercise(
        id = "u172_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电话 一直 占线。",
        targetPinyin = "Diànhuà yìzhí zhànxiàn.",
        targetTranslation = "Teleponnya terus-menerus sibuk.",
        correctAnswer = "Teleponnya terus-menerus sibuk.",
        audioToSpeak = "电话一直占线。",
        options = listOf(
            "Teleponnya terus-menerus sibuk.",
            "Tolong bantu saya sampaikan hal ini kepadanya.",
            "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
            "Tolong serahkan kepada saya."
        )
    ),

    Exercise(
        id = "u172_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 给 我 留言。",
        targetPinyin = "Qǐng gěi wǒ liúyán.",
        targetTranslation = "Silakan tinggalkan pesan untuk saya.",
        correctAnswer = "Silakan tinggalkan pesan untuk saya.",
        illustrationRes = 0,
        audioToSpeak = "请给我留言。",
        options = listOf(
            "Silakan tinggalkan pesan untuk saya.",
            "Saya menggantikan dia pergi.",
            "Senyuman dapat menyampaikan kebahagiaan dan keramahan.",
            "Tolong serahkan buku itu kepada guru."
        )
    ),

    Exercise(
        id = "u172_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teleponnya terus-menerus sibuk.",
        targetHanzi = "电话 一直 占线。",
        targetPinyin = "Diànhuà yìzhí zhànxiàn.",
        wordChips = listOf("电话:Diànhuà", "占线。:zhànxiàn.", "一直:yìzhí"),
        correctAnswer = "电话,一直,占线。",
        illustrationRes = 0,
        audioToSpeak = "电话一直占线。"
    ),

    Exercise(
        id = "u172_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan tinggalkan pesan untuk saya.",
        targetHanzi = "请 给 我 留言。",
        targetPinyin = "Qǐng gěi wǒ liúyán.",
        wordChips = listOf("请:Qǐng", "我:wǒ", "给:gěi", "留言。:liúyán."),
        correctAnswer = "请,给,我,留言。",
        audioToSpeak = "请给我留言。"
    )
)

val bab172Stage2Part2Exercises = listOf(
    Exercise(
        id = "u172_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转告",
        targetPinyin = "zhuǎngào",
        targetTranslation = "Menyampaikan pesan",
        correctAnswer = "Menyampaikan pesan",
        audioToSpeak = "转告",
        pictureOptions = listOf(
            PictureOption("u172_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u172_s2_p2_opt1_1", "Menyampaikan pesan", "", R.drawable.art_weather_snow, true),
            PictureOption("u172_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u172_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u172_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占线",
        targetPinyin = "zhànxiàn",
        targetTranslation = "Saluran telepon sibuk",
        correctAnswer = "Saluran telepon sibuk",
        audioToSpeak = "占线",
        pictureOptions = listOf(
            PictureOption("u172_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u172_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u172_s2_p2_opt2_1", "Saluran telepon sibuk", "", R.drawable.art_log_question, true),
            PictureOption("u172_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u172_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留言",
        targetPinyin = "liúyán",
        targetTranslation = "Meninggalkan pesan / pesan",
        correctAnswer = "Meninggalkan pesan / pesan",
        audioToSpeak = "留言",
        pictureOptions = listOf(
            PictureOption("u172_s2_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s2_p2_q3_pc1_opt2", "Meninggalkan pesan / pesan", "", R.drawable.art_body_mouth, true),
            PictureOption("u172_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u172_s2_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u172_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s2_p2_m3_1", "留言", "liúyán", "Meninggalkan pesan / pesan"),
            MatchPairItem("u172_s2_p2_m3_2", "转告", "zhuǎngào", "Menyampaikan pesan"),
            MatchPairItem("u172_s2_p2_m3_3", "占线", "zhànxiàn", "Saluran telepon sibuk")
        )
    ),

    Exercise(
        id = "u172_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyampaikan pesan",
        sentenceWithBlank = "转告 (________)",
        targetHanzi = "转告",
        targetPinyin = "zhuǎngào",
        correctAnswer = "zhuangao",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "o", "e", "i", "s", "t", "l"),
        audioToSpeak = "转告"
    ),

    Exercise(
        id = "u172_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saluran telepon sibuk",
        sentenceWithBlank = "占线 (________)",
        targetHanzi = "占线",
        targetPinyin = "zhànxiàn",
        correctAnswer = "zhanxian",
        keyboardKeys = listOf("z", "h", "a", "n", "x", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "占线"
    ),

    Exercise(
        id = "u172_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 转告 他 这件事。",
        targetPinyin = "Qǐng bāng wǒ zhuǎngào tā zhèjiànshì.",
        targetTranslation = "Tolong bantu saya sampaikan hal ini kepadanya.",
        correctAnswer = "Tolong bantu saya sampaikan hal ini kepadanya.",
        audioToSpeak = "请帮我转告他这件事。",
        options = listOf(
            "Tolong bantu saya sampaikan hal ini kepadanya.",
            "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
            "Tolong serahkan kepada saya.",
            "Saya menggantikan dia pergi."
        )
    ),

    Exercise(
        id = "u172_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 没接 电话， 我 留了 留言。",
        targetPinyin = "Tā méijiē diànhuà, wǒ liúle liúyán.",
        targetTranslation = "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
        correctAnswer = "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
        illustrationRes = 0,
        audioToSpeak = "他没接电话，我留了留言。",
        options = listOf(
            "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
            "Senyuman dapat menyampaikan kebahagiaan dan keramahan.",
            "Tolong serahkan buku itu kepada guru.",
            "Upacara penutupannya sangat meriah."
        )
    ),

    Exercise(
        id = "u172_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya sampaikan hal ini kepadanya.",
        targetHanzi = "请 帮 我 转告 他 这件事。",
        targetPinyin = "Qǐng bāng wǒ zhuǎngào tā zhèjiànshì.",
        wordChips = listOf("转告:zhuǎngào", "我:wǒ", "帮:bāng", "请:Qǐng", "这件事。:zhèjiànshì.", "他:tā"),
        correctAnswer = "请,帮,我,转告,他,这件事。",
        illustrationRes = 0,
        audioToSpeak = "请帮我转告他这件事。"
    ),

    Exercise(
        id = "u172_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
        targetHanzi = "他 没接 电话， 我 留了 留言。",
        targetPinyin = "Tā méijiē diànhuà, wǒ liúle liúyán.",
        wordChips = listOf("他:Tā", "留言。:liúyán.", "没接:méijiē", "电话，:diànhuà,", "留了:liúle", "我:wǒ"),
        correctAnswer = "他,没接,电话，,我,留了,留言。",
        audioToSpeak = "他没接电话，我留了留言。"
    )
)
