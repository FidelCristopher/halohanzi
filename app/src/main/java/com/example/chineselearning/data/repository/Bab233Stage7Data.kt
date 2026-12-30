package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 233 - Stage 7: Jenis & Alat Musik
 * Kosakata: 样 (yàng), 乐器 (yuèqì)
 */

val bab233Stage7Part1Exercises = listOf(
    Exercise(
        id = "u233_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子上摆了五样家常菜",
        targetPinyin = "Zhuōzishàng bǎi le wǔ yàng jiāchángcài",
        targetTranslation = "Di atas meja tersaji lima macam masakan rumahan.",
        dialogueSpeakerText = "弟弟从小就喜欢练习各种乐器",
        dialogueSpeakerPinyin = "Dìdi cóngxiǎo jiù xǐhuan liànxí gèzhǒng yuèqì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("五:wǔ", "了:le", "桌子上:Zhuōzishàng", "家常菜:jiāchángcài", "样:yàng", "摆:bǎi"),
        correctAnswer = "桌子上,摆,了,五,样,家常菜",
        audioToSpeak = "桌子上摆了五样家常菜。"
    ),
    Exercise(
        id = "u233_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟从小就喜欢练习各种乐器",
        targetPinyin = "Dìdi cóngxiǎo jiù xǐhuan liànxí gèzhǒng yuèqì",
        targetTranslation = "Adik laki-laki sejak kecil suka berlatih berbagai alat musik.",
        dialogueSpeakerText = "桌子上摆了五样家常菜",
        dialogueSpeakerPinyin = "Zhuōzishàng bǎi le wǔ yàng jiāchángcài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("从小:cóngxiǎo", "练习:liànxí", "弟弟:Dìdi", "各种:gèzhǒng", "喜欢:xǐhuan", "乐器:yuèqì", "就:jiù"),
        correctAnswer = "弟弟,从小,就,喜欢,练习,各种,乐器",
        audioToSpeak = "弟弟从小就喜欢练习各种乐器。"
    ),
    Exercise(
        id = "u233_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子上摆了五样家常菜",
        targetPinyin = "Zhuōzishàng bǎi le wǔ yàng jiāchángcài",
        targetTranslation = "Di atas meja tersaji lima macam masakan rumahan.",
        sentenceWithBlank = "____ 摆 了 五 样 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子上:Zhuōzishàng", "家常菜:jiāchángcài", "五:wǔ", "了:le"),
        correctAnswer = "桌子上,家常菜",
        audioToSpeak = "桌子上摆了五样家常菜。"
    ),
    Exercise(
        id = "u233_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟从小就喜欢练习各种乐器",
        targetPinyin = "Dìdi cóngxiǎo jiù xǐhuan liànxí gèzhǒng yuèqì",
        targetTranslation = "Adik laki-laki sejak kecil suka berlatih berbagai alat musik.",
        sentenceWithBlank = "____ 从小 就 喜欢 练习 各种 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "乐器:yuèqì", "从小:cóngxiǎo", "练习:liànxí"),
        correctAnswer = "弟弟,乐器",
        audioToSpeak = "弟弟从小就喜欢练习各种乐器。"
    ),
    Exercise(
        id = "u233_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "样",
        targetPinyin = "yàng",
        targetTranslation = "macam / jenis",
        correctAnswer = "macam / jenis",
        audioToSpeak = "样",
        pictureOptions = listOf(
            PictureOption("u233_s7_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u233_s7_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u233_s7_p1_p1_1", "macam / jenis", "", R.drawable.art_two_friends, true),
            PictureOption("u233_s7_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u233_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐器",
        targetPinyin = "yuèqì",
        targetTranslation = "alat musik",
        correctAnswer = "alat musik",
        audioToSpeak = "乐器",
        pictureOptions = listOf(
            PictureOption("u233_s7_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u233_s7_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u233_s7_p1_p2_1", "alat musik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u233_s7_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u233_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s7_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u233_s7_p1_q3_pc1_opt1", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s7_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u233_s7_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u233_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s7_p1_q3_pc2_opt3", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s7_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u233_s7_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u233_s7_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u233_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s7_p1_q3_1", "样", "yàng", "macam / jenis"),
            MatchPairItem("u233_s7_p1_q3_2", "乐器", "yuèqì", "alat musik"),
            MatchPairItem("u233_s7_p1_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s7_p1_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macam / jenis",
        sentenceWithBlank = "样 (________)",
        targetHanzi = "样",
        targetPinyin = "yàng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "样"
    ),
    Exercise(
        id = "u233_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alat musik",
        sentenceWithBlank = "乐器 (________)",
        targetHanzi = "乐器",
        targetPinyin = "yuèqì",
        correctAnswer = "yueqi",
        keyboardKeys = listOf("y", "u", "e", "q", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "乐器"
    ),
    Exercise(
        id = "u233_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子上 摆 了 五 样 家常菜",
        targetPinyin = "Zhuōzishàng bǎi le wǔ yàng jiāchángcài",
        targetTranslation = "Di atas meja tersaji lima macam masakan rumahan.",
        options = listOf(
            "Di atas meja tersaji lima macam masakan rumahan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas meja tersaji lima macam masakan rumahan.",
        audioToSpeak = "桌子上摆了五样家常菜。"
    ),
    Exercise(
        id = "u233_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 从小 就 喜欢 练习 各种 乐器",
        targetPinyin = "Dìdi cóngxiǎo jiù xǐhuan liànxí gèzhǒng yuèqì",
        targetTranslation = "Adik laki-laki sejak kecil suka berlatih berbagai alat musik.",
        options = listOf(
            "Adik laki-laki sejak kecil suka berlatih berbagai alat musik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik laki-laki sejak kecil suka berlatih berbagai alat musik.",
        audioToSpeak = "弟弟从小就喜欢练习各种乐器。"
    ),
    Exercise(
        id = "u233_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "桌子上 摆 了 五 样 家常菜",
        targetPinyin = "Zhuōzishàng bǎi le wǔ yàng jiāchángcài",
        targetTranslation = "Di atas meja tersaji lima macam masakan rumahan.",
        sentenceWithBlank = "Di atas meja tersaji lima ________ masakan rumahan.",
        options = listOf("macam", "mengukur", "akurat dan tepat", "menguji"),
        correctAnswer = "macam",
        audioToSpeak = "桌子上摆了五样家常菜。"
    ),
    Exercise(
        id = "u233_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas meja tersaji lima macam masakan rumahan.",
        targetHanzi = "桌子上 摆 了 五 样 家常菜",
        targetPinyin = "Zhuōzishàng bǎi le wǔ yàng jiāchángcài",
        wordChips = listOf("五:wǔ", "了:le", "桌子上:Zhuōzishàng", "家常菜:jiāchángcài", "样:yàng", "摆:bǎi"),
        correctAnswer = "桌子上,摆,了,五,样,家常菜",
        illustrationRes = 0,
        audioToSpeak = "桌子上摆了五样家常菜。"
    ),
    Exercise(
        id = "u233_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik laki-laki sejak kecil suka berlatih berbagai alat musik.",
        targetHanzi = "弟弟 从小 就 喜欢 练习 各种 乐器",
        targetPinyin = "Dìdi cóngxiǎo jiù xǐhuan liànxí gèzhǒng yuèqì",
        wordChips = listOf("从小:cóngxiǎo", "练习:liànxí", "弟弟:Dìdi", "各种:gèzhǒng", "喜欢:xǐhuan", "乐器:yuèqì", "就:jiù"),
        correctAnswer = "弟弟,从小,就,喜欢,练习,各种,乐器",
        audioToSpeak = "弟弟从小就喜欢练习各种乐器。"
    )
)

val bab233Stage7Part2Exercises = listOf(
    Exercise(
        id = "u233_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "样",
        targetPinyin = "yàng",
        targetTranslation = "macam / jenis",
        correctAnswer = "macam / jenis",
        audioToSpeak = "样",
        pictureOptions = listOf(
            PictureOption("u233_s7_p2_p1_1", "macam / jenis", "", R.drawable.art_work_clipboard, true),
            PictureOption("u233_s7_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u233_s7_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u233_s7_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u233_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐器",
        targetPinyin = "yuèqì",
        targetTranslation = "alat musik",
        correctAnswer = "alat musik",
        audioToSpeak = "乐器",
        pictureOptions = listOf(
            PictureOption("u233_s7_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u233_s7_p2_p2_1", "alat musik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u233_s7_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u233_s7_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u233_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s7_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u233_s7_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u233_s7_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u233_s7_p2_q3_pc1_opt3", "mengukur", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u233_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s7_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u233_s7_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u233_s7_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u233_s7_p2_q3_pc2_opt1", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u233_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s7_p2_q3_1", "样", "yàng", "macam / jenis"),
            MatchPairItem("u233_s7_p2_q3_2", "乐器", "yuèqì", "alat musik"),
            MatchPairItem("u233_s7_p2_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s7_p2_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macam / jenis",
        sentenceWithBlank = "样 (________)",
        targetHanzi = "样",
        targetPinyin = "yàng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "样"
    ),
    Exercise(
        id = "u233_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alat musik",
        sentenceWithBlank = "乐器 (________)",
        targetHanzi = "乐器",
        targetPinyin = "yuèqì",
        correctAnswer = "yueqi",
        keyboardKeys = listOf("y", "u", "e", "q", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "乐器"
    ),
    Exercise(
        id = "u233_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 乐器 店 可以 试 弹 吉他",
        targetPinyin = "Zhè jiā yuèqì diàn kěyǐ shì tán jítā",
        targetTranslation = "Toko alat musik ini memperbolehkan mencoba bermain gitar.",
        options = listOf(
            "Toko alat musik ini memperbolehkan mencoba bermain gitar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko alat musik ini memperbolehkan mencoba bermain gitar.",
        audioToSpeak = "这家乐器店可以试弹吉他。"
    ),
    Exercise(
        id = "u233_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 一 样 礼物 都 充满 了 心意",
        targetPinyin = "Měi yí yàng lǐwù dōu chōngmǎn le xīnyì",
        targetTranslation = "Setiap macam hadiah penuh dengan ketulusan.",
        options = listOf(
            "Setiap macam hadiah penuh dengan ketulusan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap macam hadiah penuh dengan ketulusan.",
        audioToSpeak = "每一样礼物都充满了心意。"
    ),
    Exercise(
        id = "u233_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 乐器 店 可以 试 弹 吉他",
        targetPinyin = "Zhè jiā yuèqì diàn kěyǐ shì tán jítā",
        targetTranslation = "Toko alat musik ini memperbolehkan mencoba bermain gitar.",
        sentenceWithBlank = "Arti dari 「样」 adalah ________.",
        options = listOf("akurat dan tepat", "macam", "mengukur", "menguji"),
        correctAnswer = "macam",
        audioToSpeak = "这家乐器店可以试弹吉他。"
    ),
    Exercise(
        id = "u233_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko alat musik ini memperbolehkan mencoba bermain gitar.",
        targetHanzi = "这 家 乐器 店 可以 试 弹 吉他",
        targetPinyin = "Zhè jiā yuèqì diàn kěyǐ shì tán jítā",
        wordChips = listOf("乐器:yuèqì", "店:diàn", "弹:tán", "吉他:jítā", "家:jiā", "可以:kěyǐ", "这:Zhè", "试:shì"),
        correctAnswer = "这,家,乐器,店,可以,试,弹,吉他",
        illustrationRes = 0,
        audioToSpeak = "这家乐器店可以试弹吉他。"
    ),
    Exercise(
        id = "u233_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap macam hadiah penuh dengan ketulusan.",
        targetHanzi = "每 一 样 礼物 都 充满 了 心意",
        targetPinyin = "Měi yí yàng lǐwù dōu chōngmǎn le xīnyì",
        wordChips = listOf("都:dōu", "每:Měi", "心意:xīnyì", "礼物:lǐwù", "了:le", "充满:chōngmǎn", "一:yí", "样:yàng"),
        correctAnswer = "每,一,样,礼物,都,充满,了,心意",
        audioToSpeak = "每一样礼物都充满了心意。"
    )
)
