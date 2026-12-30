package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 3: Nasi, Mi & Roti
 * Kosakata: 米饭 (mǐfàn), 面条儿 (miàntiáor), 面包 (miànbāo)
 */

val bab7Stage3Part1Exercises = listOf(
    Exercise(
        id = "u7_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我爱吃米饭",
        targetPinyin = "Wǒ ài chī mǐfàn",
        targetTranslation = "Saya suka makan nasi.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "吃:chī", "爱:ài", "米饭:mǐfàn"),
        correctAnswer = "我,爱,吃,米饭",
        audioToSpeak = "我爱吃米饭。"
    ),
    Exercise(
        id = "u7_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早饭我吃面包",
        targetPinyin = "Zǎofàn wǒ chī miànbāo",
        targetTranslation = "Sarapan saya makan roti.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早饭:Zǎofàn", "我:wǒ", "吃:chī", "面包:miànbāo"),
        correctAnswer = "早饭,我,吃,面包",
        audioToSpeak = "早饭我吃面包。"
    ),
    Exercise(
        id = "u7_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我爱吃米饭",
        targetPinyin = "Wǒ ài chī mǐfàn",
        targetTranslation = "Saya suka makan nasi.",
        sentenceWithBlank = "____ 爱 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "米饭:mǐfàn", "吃:chī", "爱:ài"),
        correctAnswer = "我,米饭",
        audioToSpeak = "我爱吃米饭。"
    ),
    Exercise(
        id = "u7_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早饭我吃面包",
        targetPinyin = "Zǎofàn wǒ chī miànbāo",
        targetTranslation = "Sarapan saya makan roti.",
        sentenceWithBlank = "____ 我 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早饭:Zǎofàn", "面包:miànbāo", "我:wǒ", "吃:chī"),
        correctAnswer = "早饭,面包",
        audioToSpeak = "早饭我吃面包。"
    ),
    Exercise(
        id = "u7_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "米饭",
        targetPinyin = "mǐfàn",
        targetTranslation = "nasi",
        correctAnswer = "nasi",
        audioToSpeak = "米饭",
        pictureOptions = listOf(
            PictureOption("u7_s3_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u7_s3_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u7_s3_p1_p1_1", "nasi", "", R.drawable.art_food_rice, true),
            PictureOption("u7_s3_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u7_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面条儿",
        targetPinyin = "miàntiáor",
        targetTranslation = "mi",
        correctAnswer = "mi",
        audioToSpeak = "面条儿",
        pictureOptions = listOf(
            PictureOption("u7_s3_p1_p2_1", "mi", "", R.drawable.art_food_noodles, true),
            PictureOption("u7_s3_p1_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u7_s3_p1_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u7_s3_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u7_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s3_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u7_s3_p1_q3_pc1_opt1", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s3_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u7_s3_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u7_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s3_p1_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u7_s3_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u7_s3_p1_q3_pc2_opt4", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s3_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u7_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s3_p1_q3_1", "米饭", "mǐfàn", "nasi"),
            MatchPairItem("u7_s3_p1_q3_2", "面条儿", "miàntiáor", "mi"),
            MatchPairItem("u7_s3_p1_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s3_p1_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nasi",
        sentenceWithBlank = "米饭 (________)",
        targetHanzi = "米饭",
        targetPinyin = "mǐfàn",
        correctAnswer = "mifan",
        keyboardKeys = listOf("m", "i", "f", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "米饭"
    ),
    Exercise(
        id = "u7_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mi",
        sentenceWithBlank = "面条儿 (________)",
        targetHanzi = "面条儿",
        targetPinyin = "miàntiáor",
        correctAnswer = "miantiaor",
        keyboardKeys = listOf("m", "i", "a", "n", "t", "o", "r", "e", "u", "b", "d", "g"),
        audioToSpeak = "面条儿"
    ),
    Exercise(
        id = "u7_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 爱 吃 米饭",
        targetPinyin = "Wǒ ài chī mǐfàn",
        targetTranslation = "Saya suka makan nasi.",
        options = listOf(
            "Saya suka makan nasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya suka makan nasi.",
        audioToSpeak = "我爱吃米饭。"
    ),
    Exercise(
        id = "u7_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早饭 我 吃 面包",
        targetPinyin = "Zǎofàn wǒ chī miànbāo",
        targetTranslation = "Sarapan saya makan roti.",
        options = listOf(
            "Sarapan saya makan roti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sarapan saya makan roti.",
        audioToSpeak = "早饭我吃面包。"
    ),
    Exercise(
        id = "u7_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 爱 吃 米饭",
        targetPinyin = "Wǒ ài chī mǐfàn",
        targetTranslation = "Saya suka makan nasi.",
        sentenceWithBlank = "Saya suka makan ________.",
        options = listOf("air", "minum", "makan", "nasi"),
        correctAnswer = "nasi",
        audioToSpeak = "我爱吃米饭。"
    ),
    Exercise(
        id = "u7_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka makan nasi.",
        targetHanzi = "我 爱 吃 米饭",
        targetPinyin = "Wǒ ài chī mǐfàn",
        wordChips = listOf("我:Wǒ", "吃:chī", "爱:ài", "米饭:mǐfàn"),
        correctAnswer = "我,爱,吃,米饭",
        illustrationRes = 0,
        audioToSpeak = "我爱吃米饭。"
    ),
    Exercise(
        id = "u7_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sarapan saya makan roti.",
        targetHanzi = "早饭 我 吃 面包",
        targetPinyin = "Zǎofàn wǒ chī miànbāo",
        wordChips = listOf("早饭:Zǎofàn", "我:wǒ", "吃:chī", "面包:miànbāo"),
        correctAnswer = "早饭,我,吃,面包",
        audioToSpeak = "早饭我吃面包。"
    )
)

val bab7Stage3Part2Exercises = listOf(
    Exercise(
        id = "u7_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面条儿",
        targetPinyin = "miàntiáor",
        targetTranslation = "mi",
        correctAnswer = "mi",
        audioToSpeak = "面条儿",
        pictureOptions = listOf(
            PictureOption("u7_s3_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u7_s3_p2_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u7_s3_p2_p1_1", "mi", "", R.drawable.art_food_noodles, true),
            PictureOption("u7_s3_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u7_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面包",
        targetPinyin = "miànbāo",
        targetTranslation = "roti",
        correctAnswer = "roti",
        audioToSpeak = "面包",
        pictureOptions = listOf(
            PictureOption("u7_s3_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u7_s3_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u7_s3_p2_p2_1", "roti", "", R.drawable.art_food_bread, true),
            PictureOption("u7_s3_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u7_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s3_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u7_s3_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u7_s3_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u7_s3_p2_q3_pc1_opt3", "makan", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u7_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s3_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u7_s3_p2_q3_pc2_opt3", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s3_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u7_s3_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u7_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s3_p2_q3_1", "面条儿", "miàntiáor", "mi"),
            MatchPairItem("u7_s3_p2_q3_2", "面包", "miànbāo", "roti"),
            MatchPairItem("u7_s3_p2_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s3_p2_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mi",
        sentenceWithBlank = "面条儿 (________)",
        targetHanzi = "面条儿",
        targetPinyin = "miàntiáor",
        correctAnswer = "miantiaor",
        keyboardKeys = listOf("m", "i", "a", "n", "t", "o", "r", "e", "u", "b", "d", "g"),
        audioToSpeak = "面条儿"
    ),
    Exercise(
        id = "u7_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "roti",
        sentenceWithBlank = "面包 (________)",
        targetHanzi = "面包",
        targetPinyin = "miànbāo",
        correctAnswer = "mianbao",
        keyboardKeys = listOf("m", "i", "a", "n", "b", "o", "e", "u", "d", "g", "h", "j"),
        audioToSpeak = "面包"
    ),
    Exercise(
        id = "u7_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老板 请给 我来 一 碗 面条儿",
        targetPinyin = "Lǎobǎn qǐnggěi wǒlái yì wǎn miàntiáor",
        targetTranslation = "Bos, tolong beri saya semangkuk mi.",
        options = listOf(
            "Bos, tolong beri saya semangkuk mi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bos, tolong beri saya semangkuk mi.",
        audioToSpeak = "老板请给我来一碗面条儿。"
    ),
    Exercise(
        id = "u7_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚烤 好的 面包 又香 又 软",
        targetPinyin = "Gāngkǎo hǎode miànbāo yòuxiāng yòu ruǎn",
        targetTranslation = "Roti yang baru dipanggang harum dan lembut.",
        options = listOf(
            "Roti yang baru dipanggang harum dan lembut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Roti yang baru dipanggang harum dan lembut.",
        audioToSpeak = "刚烤好的面包又香又软。"
    ),
    Exercise(
        id = "u7_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老板 请给 我来 一 碗 面条儿",
        targetPinyin = "Lǎobǎn qǐnggěi wǒlái yì wǎn miàntiáor",
        targetTranslation = "Bos, tolong beri saya semangkuk mi.",
        sentenceWithBlank = "Bos, tolong beri saya semangkuk ________.",
        options = listOf("mi", "minum", "air", "makan"),
        correctAnswer = "mi",
        audioToSpeak = "老板请给我来一碗面条儿。"
    ),
    Exercise(
        id = "u7_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bos, tolong beri saya semangkuk mi.",
        targetHanzi = "老板 请给 我来 一 碗 面条儿",
        targetPinyin = "Lǎobǎn qǐnggěi wǒlái yì wǎn miàntiáor",
        wordChips = listOf("碗:wǎn", "面条儿:miàntiáor", "一:yì", "老板:Lǎobǎn", "我来:wǒlái", "请给:qǐnggěi"),
        correctAnswer = "老板,请给,我来,一,碗,面条儿",
        illustrationRes = 0,
        audioToSpeak = "老板请给我来一碗面条儿。"
    ),
    Exercise(
        id = "u7_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Roti yang baru dipanggang harum dan lembut.",
        targetHanzi = "刚烤 好的 面包 又香 又 软",
        targetPinyin = "Gāngkǎo hǎode miànbāo yòuxiāng yòu ruǎn",
        wordChips = listOf("又:yòu", "好的:hǎode", "又香:yòuxiāng", "软:ruǎn", "刚烤:Gāngkǎo", "面包:miànbāo"),
        correctAnswer = "刚烤,好的,面包,又香,又,软",
        audioToSpeak = "刚烤好的面包又香又软。"
    )
)
