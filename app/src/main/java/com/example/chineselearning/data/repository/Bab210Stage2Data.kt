package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab210Stage2Part1Exercises = listOf(
    Exercise(
        id = "u210_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "医院的医疗器械每次使用前都要消毒",
        targetPinyin = "Yīyuàn de yīliáo qìxiè měi cì shǐyòng qián dōu yào xiāodú",
        targetTranslation = "Alat medis rumah sakit harus disterilkan sebelum setiap pemakaian.",
        dialogueSpeakerText = "野外颜色鲜艳的蘑菇往往有毒",
        dialogueSpeakerPinyin = "Yěwài yánsè xiānyàn de mógu wǎngwǎng yǒu dú",
        dialogueBlankIsFirst = true,
        wordChips = listOf("医疗:yīliáo", "消毒:xiāodú", "次:cì", "要:yào", "前:qián", "器械:qìxiè", "使用:shǐyòng", "的:de", "医院:Yīyuàn", "都:dōu", "每:měi"),
        correctAnswer = "医院,的,医疗,器械,每,次,使用,前,都,要,消毒",
        audioToSpeak = "医院的医疗器械每次使用前都要消毒"
    ),
    Exercise(
        id = "u210_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "野外颜色鲜艳的蘑菇往往有毒",
        targetPinyin = "Yěwài yánsè xiānyàn de mógu wǎngwǎng yǒu dú",
        targetTranslation = "Jamur liar berwarna mencolok sering kali beracun.",
        dialogueSpeakerText = "医院的医疗器械每次使用前都要消毒",
        dialogueSpeakerPinyin = "Yīyuàn de yīliáo qìxiè měi cì shǐyòng qián dōu yào xiāodú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "毒:dú", "鲜艳:xiānyàn", "野外:Yěwài", "往往:wǎngwǎng", "蘑菇:mógu", "颜色:yánsè", "有:yǒu"),
        correctAnswer = "野外,颜色,鲜艳,的,蘑菇,往往,有,毒",
        audioToSpeak = "野外颜色鲜艳的蘑菇往往有毒"
    ),
    Exercise(
        id = "u210_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "医院的医疗器械每次使用前都要消毒",
        targetPinyin = "Yīyuàn de yīliáo qìxiè měi cì shǐyòng qián dōu yào xiāodú",
        targetTranslation = "Alat medis rumah sakit harus disterilkan sebelum setiap pemakaian.",
        sentenceWithBlank = "____ 的 医疗 器械 每 次 使用 前 都 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("医院:Yīyuàn", "消毒:xiāodú", "医疗:yīliáo", "次:cì"),
        correctAnswer = "医院,消毒",
        audioToSpeak = "医院的医疗器械每次使用前都要消毒"
    ),
    Exercise(
        id = "u210_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "野外颜色鲜艳的蘑菇往往有毒",
        targetPinyin = "Yěwài yánsè xiānyàn de mógu wǎngwǎng yǒu dú",
        targetTranslation = "Jamur liar berwarna mencolok sering kali beracun.",
        sentenceWithBlank = "____ 颜色 鲜艳 的 蘑菇 往往 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("野外:Yěwài", "毒:dú", "的:de", "鲜艳:xiānyàn"),
        correctAnswer = "野外,毒",
        audioToSpeak = "野外颜色鲜艳的蘑菇往往有毒"
    ),
    Exercise(
        id = "u210_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消毒",
        targetPinyin = "xiāodú",
        targetTranslation = "mensterilkan / disinfeksi",
        correctAnswer = "mensterilkan / disinfeksi",
        audioToSpeak = "消毒",
        pictureOptions = listOf(
            PictureOption("u210_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u210_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u210_s2_p1_opt1_1", "mensterilkan / disinfeksi", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u210_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u210_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毒",
        targetPinyin = "dú",
        targetTranslation = "racun / beracun",
        correctAnswer = "racun / beracun",
        audioToSpeak = "毒",
        pictureOptions = listOf(
            PictureOption("u210_s2_p1_opt2_1", "racun / beracun", "", R.drawable.art_med_headache, true),
            PictureOption("u210_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u210_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u210_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u210_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发病",
        targetPinyin = "fābìng",
        targetTranslation = "jatuh sakit / kambuh",
        correctAnswer = "jatuh sakit / kambuh",
        audioToSpeak = "发病",
        pictureOptions = listOf(
            PictureOption("u210_s2_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u210_s2_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u210_s2_p1_q3_pc1_opt1", "jatuh sakit / kambuh", "", R.drawable.art_med_headache, true),
            PictureOption("u210_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u210_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s2_p1_m3_1", "消毒", "xiāodú", "mensterilkan / disinfeksi"),
            MatchPairItem("u210_s2_p1_m3_2", "毒", "dú", "racun / beracun"),
            MatchPairItem("u210_s2_p1_m3_3", "发病", "fābìng", "jatuh sakit / kambuh")
        )
    ),

    Exercise(
        id = "u210_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mensterilkan / disinfeksi",
        sentenceWithBlank = "消毒 (________)",
        targetHanzi = "消毒",
        targetPinyin = "xiāodú",
        correctAnswer = "xiaodu",
        keyboardKeys = listOf("x", "i", "a", "o", "d", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "消毒"
    ),

    Exercise(
        id = "u210_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "racun / beracun",
        sentenceWithBlank = "毒 (________)",
        targetHanzi = "毒",
        targetPinyin = "dú",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "毒"
    ),

    Exercise(
        id = "u210_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医院 的 医疗 器械 每 次 使用 前 都 要 消毒",
        targetPinyin = "Yīyuàn de yīliáo qìxiè měi cì shǐyòng qián dōu yào xiāodú",
        targetTranslation = "Alat medis rumah sakit harus disterilkan sebelum setiap pemakaian.",
        correctAnswer = "Alat medis rumah sakit harus disterilkan sebelum setiap pemakaian.",
        audioToSpeak = "医院的医疗器械每次使用前都要消毒",
        options = listOf(
            "Alat medis rumah sakit harus disterilkan sebelum setiap pemakaian.",
            "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi.",
            "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
            "Komunikasi terbuka bisa menghilangkan kesalahpahaman."
        )
    ),

    Exercise(
        id = "u210_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "野外 颜色 鲜艳 的 蘑菇 往往 有 毒",
        targetPinyin = "Yěwài yánsè xiānyàn de mógu wǎngwǎng yǒu dú",
        targetTranslation = "Jamur liar berwarna mencolok sering kali beracun.",
        correctAnswer = "Jamur liar berwarna mencolok sering kali beracun.",
        illustrationRes = 0,
        audioToSpeak = "野外颜色鲜艳的蘑菇往往有毒",
        options = listOf(
            "Jamur liar berwarna mencolok sering kali beracun.",
            "Berenang setengah jam bisa membakar banyak kalori.",
            "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.",
            "Berendam air hangat sangat efektif menghilangkan lelah seharian."
        )
    ),

    Exercise(
        id = "u210_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Alat medis rumah sakit harus disterilkan sebelum setiap pemakaian.",
        targetHanzi = "医院 的 医疗 器械 每 次 使用 前 都 要 消毒",
        targetPinyin = "Yīyuàn de yīliáo qìxiè měi cì shǐyòng qián dōu yào xiāodú",
        wordChips = listOf("医疗:yīliáo", "消毒:xiāodú", "次:cì", "要:yào", "前:qián", "器械:qìxiè", "使用:shǐyòng", "的:de", "医院:Yīyuàn", "都:dōu", "每:měi"),
        correctAnswer = "医院,的,医疗,器械,每,次,使用,前,都,要,消毒",
        illustrationRes = 0,
        audioToSpeak = "医院的医疗器械每次使用前都要消毒"
    ),

    Exercise(
        id = "u210_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jamur liar berwarna mencolok sering kali beracun.",
        targetHanzi = "野外 颜色 鲜艳 的 蘑菇 往往 有 毒",
        targetPinyin = "Yěwài yánsè xiānyàn de mógu wǎngwǎng yǒu dú",
        wordChips = listOf("的:de", "毒:dú", "鲜艳:xiānyàn", "野外:Yěwài", "往往:wǎngwǎng", "蘑菇:mógu", "颜色:yánsè", "有:yǒu"),
        correctAnswer = "野外,颜色,鲜艳,的,蘑菇,往往,有,毒",
        audioToSpeak = "野外颜色鲜艳的蘑菇往往有毒"
    )
)

val bab210Stage2Part2Exercises = listOf(
    Exercise(
        id = "u210_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毒",
        targetPinyin = "dú",
        targetTranslation = "racun / beracun",
        correctAnswer = "racun / beracun",
        audioToSpeak = "毒",
        pictureOptions = listOf(
            PictureOption("u210_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u210_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u210_s2_p2_opt1_1", "racun / beracun", "", R.drawable.art_med_headache, true),
            PictureOption("u210_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u210_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发病",
        targetPinyin = "fābìng",
        targetTranslation = "jatuh sakit / kambuh",
        correctAnswer = "jatuh sakit / kambuh",
        audioToSpeak = "发病",
        pictureOptions = listOf(
            PictureOption("u210_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u210_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u210_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u210_s2_p2_opt2_1", "jatuh sakit / kambuh", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u210_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消毒",
        targetPinyin = "xiāodú",
        targetTranslation = "mensterilkan / disinfeksi",
        correctAnswer = "mensterilkan / disinfeksi",
        audioToSpeak = "消毒",
        pictureOptions = listOf(
            PictureOption("u210_s2_p2_q3_pc1_opt1", "mensterilkan / disinfeksi", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u210_s2_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u210_s2_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u210_s2_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u210_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s2_p2_m3_1", "消毒", "xiāodú", "mensterilkan / disinfeksi"),
            MatchPairItem("u210_s2_p2_m3_2", "毒", "dú", "racun / beracun"),
            MatchPairItem("u210_s2_p2_m3_3", "发病", "fābìng", "jatuh sakit / kambuh")
        )
    ),

    Exercise(
        id = "u210_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "racun / beracun",
        sentenceWithBlank = "毒 (________)",
        targetHanzi = "毒",
        targetPinyin = "dú",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "毒"
    ),

    Exercise(
        id = "u210_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jatuh sakit / kambuh",
        sentenceWithBlank = "发病 (________)",
        targetHanzi = "发病",
        targetPinyin = "fābìng",
        correctAnswer = "fabing",
        keyboardKeys = listOf("f", "a", "b", "i", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "发病"
    ),

    Exercise(
        id = "u210_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "换季 时节 是 过敏性 鼻炎 的 高 发病 期",
        targetPinyin = "Huànjì shíjié shì guòmǐnxìng bíyán de gāo fābìng qī",
        targetTranslation = "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi.",
        correctAnswer = "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi.",
        audioToSpeak = "换季时节是过敏性鼻炎的高发病期",
        options = listOf(
            "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi.",
            "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
            "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
            "Berenang setengah jam bisa membakar banyak kalori."
        )
    ),

    Exercise(
        id = "u210_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "餐具 定期 高温 消毒 使用 起来 更 放心",
        targetPinyin = "Cānjù dìngqī gāowēn xiāodú shǐyòng qǐlái gèng fàngxīn",
        targetTranslation = "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
        correctAnswer = "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
        illustrationRes = 0,
        audioToSpeak = "餐具定期高温消毒使用起来更放心",
        options = listOf(
            "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
            "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.",
            "Berendam air hangat sangat efektif menghilangkan lelah seharian.",
            "Jalur pemadam kebakaran di lorong dilarang ditaruh barang."
        )
    ),

    Exercise(
        id = "u210_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi.",
        targetHanzi = "换季 时节 是 过敏性 鼻炎 的 高 发病 期",
        targetPinyin = "Huànjì shíjié shì guòmǐnxìng bíyán de gāo fābìng qī",
        wordChips = listOf("时节:shíjié", "过敏性:guòmǐnxìng", "期:qī", "是:shì", "鼻炎:bíyán", "换季:Huànjì", "的:de", "发病:fābìng", "高:gāo"),
        correctAnswer = "换季,时节,是,过敏性,鼻炎,的,高,发病,期",
        illustrationRes = 0,
        audioToSpeak = "换季时节是过敏性鼻炎的高发病期"
    ),

    Exercise(
        id = "u210_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
        targetHanzi = "餐具 定期 高温 消毒 使用 起来 更 放心",
        targetPinyin = "Cānjù dìngqī gāowēn xiāodú shǐyòng qǐlái gèng fàngxīn",
        wordChips = listOf("定期:dìngqī", "消毒:xiāodú", "放心:fàngxīn", "餐具:Cānjù", "起来:qǐlái", "更:gèng", "使用:shǐyòng", "高温:gāowēn"),
        correctAnswer = "餐具,定期,高温,消毒,使用,起来,更,放心",
        audioToSpeak = "餐具定期高温消毒使用起来更放心"
    )
)
