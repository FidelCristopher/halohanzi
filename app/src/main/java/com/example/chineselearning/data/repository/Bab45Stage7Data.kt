package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 45 - Stage 7: Penting & Dampak
 * Kosakata: 重要 (zhòngyào), 影响 (yǐngxiǎng)
 */

val bab45Stage7Part1Exercises = listOf(
    Exercise(
        id = "u45_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "充足睡眠对健康很重要",
        targetPinyin = "Chōngzú shuìmiánduì jiànkāng hěn zhòngyào",
        targetTranslation = "Tidur cukup sangat penting bagi kesehatan.",
        dialogueSpeakerText = "熬夜会影响第二天的精神",
        dialogueSpeakerPinyin = "Áoyèhuì yǐngxiǎng dìèrtiān de jīngshen",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "重要:zhòngyào", "睡眠对:shuìmiánduì", "充足:Chōngzú", "健康:jiànkāng"),
        correctAnswer = "充足,睡眠对,健康,很,重要",
        audioToSpeak = "充足睡眠对健康很重要。"
    ),
    Exercise(
        id = "u45_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "熬夜会影响第二天的精神",
        targetPinyin = "Áoyèhuì yǐngxiǎng dìèrtiān de jīngshen",
        targetTranslation = "Begadang akan memengaruhi semangat keesokan harinya.",
        dialogueSpeakerText = "充足睡眠对健康很重要",
        dialogueSpeakerPinyin = "Chōngzú shuìmiánduì jiànkāng hěn zhòngyào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("影响:yǐngxiǎng", "第二天:dìèrtiān", "的:de", "熬夜会:Áoyèhuì", "精神:jīngshen"),
        correctAnswer = "熬夜会,影响,第二天,的,精神",
        audioToSpeak = "熬夜会影响第二天的精神。"
    ),
    Exercise(
        id = "u45_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "充足睡眠对健康很重要",
        targetPinyin = "Chōngzú shuìmiánduì jiànkāng hěn zhòngyào",
        targetTranslation = "Tidur cukup sangat penting bagi kesehatan.",
        sentenceWithBlank = "____ 睡眠对 健康 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("充足:Chōngzú", "重要:zhòngyào", "很:hěn", "睡眠对:shuìmiánduì"),
        correctAnswer = "充足,重要",
        audioToSpeak = "充足睡眠对健康很重要。"
    ),
    Exercise(
        id = "u45_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "熬夜会影响第二天的精神",
        targetPinyin = "Áoyèhuì yǐngxiǎng dìèrtiān de jīngshen",
        targetTranslation = "Begadang akan memengaruhi semangat keesokan harinya.",
        sentenceWithBlank = "____ 影响 第二天 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("熬夜会:Áoyèhuì", "精神:jīngshen", "影响:yǐngxiǎng", "第二天:dìèrtiān"),
        correctAnswer = "熬夜会,精神",
        audioToSpeak = "熬夜会影响第二天的精神。"
    ),
    Exercise(
        id = "u45_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重要",
        targetPinyin = "zhòngyào",
        targetTranslation = "penting / krusial",
        correctAnswer = "penting / krusial",
        audioToSpeak = "重要",
        pictureOptions = listOf(
            PictureOption("u45_s7_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u45_s7_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u45_s7_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u45_s7_p1_p1_1", "penting / krusial", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u45_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影响",
        targetPinyin = "yǐngxiǎng",
        targetTranslation = "dampak / memengaruhi",
        correctAnswer = "dampak / memengaruhi",
        audioToSpeak = "影响",
        pictureOptions = listOf(
            PictureOption("u45_s7_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u45_s7_p1_p2_1", "dampak / memengaruhi", "", R.drawable.art_two_friends, true),
            PictureOption("u45_s7_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u45_s7_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u45_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s7_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u45_s7_p1_q3_pc1_opt2", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s7_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u45_s7_p1_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u45_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s7_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s7_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u45_s7_p1_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u45_s7_p1_q3_pc2_opt3", "rawat inap", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u45_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s7_p1_q3_1", "重要", "zhòngyào", "penting / krusial"),
            MatchPairItem("u45_s7_p1_q3_2", "影响", "yǐngxiǎng", "dampak / memengaruhi"),
            MatchPairItem("u45_s7_p1_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s7_p1_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penting / krusial",
        sentenceWithBlank = "重要 (________)",
        targetHanzi = "重要",
        targetPinyin = "zhòngyào",
        correctAnswer = "zhongyao",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "重要"
    ),
    Exercise(
        id = "u45_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dampak / memengaruhi",
        sentenceWithBlank = "影响 (________)",
        targetHanzi = "影响",
        targetPinyin = "yǐngxiǎng",
        correctAnswer = "yingxiang",
        keyboardKeys = listOf("y", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "影响"
    ),
    Exercise(
        id = "u45_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "充足 睡眠对 健康 很 重要",
        targetPinyin = "Chōngzú shuìmiánduì jiànkāng hěn zhòngyào",
        targetTranslation = "Tidur cukup sangat penting bagi kesehatan.",
        options = listOf(
            "Tidur cukup sangat penting bagi kesehatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidur cukup sangat penting bagi kesehatan.",
        audioToSpeak = "充足睡眠对健康很重要。"
    ),
    Exercise(
        id = "u45_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "熬夜会 影响 第二天 的 精神",
        targetPinyin = "Áoyèhuì yǐngxiǎng dìèrtiān de jīngshen",
        targetTranslation = "Begadang akan memengaruhi semangat keesokan harinya.",
        options = listOf(
            "Begadang akan memengaruhi semangat keesokan harinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Begadang akan memengaruhi semangat keesokan harinya.",
        audioToSpeak = "熬夜会影响第二天的精神。"
    ),
    Exercise(
        id = "u45_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "充足 睡眠对 健康 很 重要",
        targetPinyin = "Chōngzú shuìmiánduì jiànkāng hěn zhòngyào",
        targetTranslation = "Tidur cukup sangat penting bagi kesehatan.",
        sentenceWithBlank = "Tidur cukup sangat ________ bagi kesehatan.",
        options = listOf("pasien", "keluar RS (sembuh)", "rawat inap", "penting"),
        correctAnswer = "penting",
        audioToSpeak = "充足睡眠对健康很重要。"
    ),
    Exercise(
        id = "u45_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidur cukup sangat penting bagi kesehatan.",
        targetHanzi = "充足 睡眠对 健康 很 重要",
        targetPinyin = "Chōngzú shuìmiánduì jiànkāng hěn zhòngyào",
        wordChips = listOf("很:hěn", "重要:zhòngyào", "睡眠对:shuìmiánduì", "充足:Chōngzú", "健康:jiànkāng"),
        correctAnswer = "充足,睡眠对,健康,很,重要",
        illustrationRes = 0,
        audioToSpeak = "充足睡眠对健康很重要。"
    ),
    Exercise(
        id = "u45_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Begadang akan memengaruhi semangat keesokan harinya.",
        targetHanzi = "熬夜会 影响 第二天 的 精神",
        targetPinyin = "Áoyèhuì yǐngxiǎng dìèrtiān de jīngshen",
        wordChips = listOf("影响:yǐngxiǎng", "第二天:dìèrtiān", "的:de", "熬夜会:Áoyèhuì", "精神:jīngshen"),
        correctAnswer = "熬夜会,影响,第二天,的,精神",
        audioToSpeak = "熬夜会影响第二天的精神。"
    )
)

val bab45Stage7Part2Exercises = listOf(
    Exercise(
        id = "u45_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重要",
        targetPinyin = "zhòngyào",
        targetTranslation = "penting / krusial",
        correctAnswer = "penting / krusial",
        audioToSpeak = "重要",
        pictureOptions = listOf(
            PictureOption("u45_s7_p2_p1_1", "penting / krusial", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u45_s7_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u45_s7_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u45_s7_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u45_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影响",
        targetPinyin = "yǐngxiǎng",
        targetTranslation = "dampak / memengaruhi",
        correctAnswer = "dampak / memengaruhi",
        audioToSpeak = "影响",
        pictureOptions = listOf(
            PictureOption("u45_s7_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u45_s7_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u45_s7_p2_p2_1", "dampak / memengaruhi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u45_s7_p2_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u45_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s7_p2_q3_pc1_opt1", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s7_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s7_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u45_s7_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u45_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s7_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s7_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u45_s7_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u45_s7_p2_q3_pc2_opt1", "rawat inap", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u45_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s7_p2_q3_1", "重要", "zhòngyào", "penting / krusial"),
            MatchPairItem("u45_s7_p2_q3_2", "影响", "yǐngxiǎng", "dampak / memengaruhi"),
            MatchPairItem("u45_s7_p2_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s7_p2_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penting / krusial",
        sentenceWithBlank = "重要 (________)",
        targetHanzi = "重要",
        targetPinyin = "zhòngyào",
        correctAnswer = "zhongyao",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "重要"
    ),
    Exercise(
        id = "u45_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dampak / memengaruhi",
        sentenceWithBlank = "影响 (________)",
        targetHanzi = "影响",
        targetPinyin = "yǐngxiǎng",
        correctAnswer = "yingxiang",
        keyboardKeys = listOf("y", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "影响"
    ),
    Exercise(
        id = "u45_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持积极 乐观的 心态对 身体康复 有着非常 重要的影响",
        targetPinyin = "Bǎochíjījí lèguānde xīntàiduì shēntǐkāngfù yǒuzhefēicháng zhòngyàodeyǐngxiǎng",
        targetTranslation = "Menjaga sikap optimis memiliki dampak sangat penting bagi pemulihan tubuh.",
        options = listOf(
            "Menjaga sikap optimis memiliki dampak sangat penting bagi pemulihan tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga sikap optimis memiliki dampak sangat penting bagi pemulihan tubuh.",
        audioToSpeak = "保持积极乐观的心态对身体康复有着非常重要的影响。"
    ),
    Exercise(
        id = "u45_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这场突如其来 的大雨 没有影响 大家参加 公益健步走 的热情",
        targetPinyin = "Zhèchǎngtūrúqílái dedàyǔ méiyǒuyǐngxiǎng dàjiācānjiā gōngyìjiànbùzǒu derèqíng",
        targetTranslation = "Hujan deras mendadak ini tidak memengaruhi semangat warga ikut jalan sehat amal.",
        options = listOf(
            "Hujan deras mendadak ini tidak memengaruhi semangat warga ikut jalan sehat amal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hujan deras mendadak ini tidak memengaruhi semangat warga ikut jalan sehat amal.",
        audioToSpeak = "这场突如其来的大雨没有影响大家参加公益健步走的热情。"
    ),
    Exercise(
        id = "u45_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "保持积极 乐观的 心态对 身体康复 有着非常 重要的影响",
        targetPinyin = "Bǎochíjījí lèguānde xīntàiduì shēntǐkāngfù yǒuzhefēicháng zhòngyàodeyǐngxiǎng",
        targetTranslation = "Menjaga sikap optimis memiliki dampak sangat penting bagi pemulihan tubuh.",
        sentenceWithBlank = "Menjaga sikap optimis memiliki dampak sangat ________ bagi pemulihan tubuh.",
        options = listOf("keluar RS (sembuh)", "pasien", "rawat inap", "penting"),
        correctAnswer = "penting",
        audioToSpeak = "保持积极乐观的心态对身体康复有着非常重要的影响。"
    ),
    Exercise(
        id = "u45_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga sikap optimis memiliki dampak sangat penting bagi pemulihan tubuh.",
        targetHanzi = "保持积极 乐观的 心态对 身体康复 有着非常 重要的影响",
        targetPinyin = "Bǎochíjījí lèguānde xīntàiduì shēntǐkāngfù yǒuzhefēicháng zhòngyàodeyǐngxiǎng",
        wordChips = listOf("身体康复:shēntǐkāngfù", "保持积极:Bǎochíjījí", "有着非常:yǒuzhefēicháng", "重要的影响:zhòngyàodeyǐngxiǎng", "乐观的:lèguānde", "心态对:xīntàiduì"),
        correctAnswer = "保持积极,乐观的,心态对,身体康复,有着非常,重要的影响",
        illustrationRes = 0,
        audioToSpeak = "保持积极乐观的心态对身体康复有着非常重要的影响。"
    ),
    Exercise(
        id = "u45_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hujan deras mendadak ini tidak memengaruhi semangat warga ikut jalan sehat amal.",
        targetHanzi = "这场突如其来 的大雨 没有影响 大家参加 公益健步走 的热情",
        targetPinyin = "Zhèchǎngtūrúqílái dedàyǔ méiyǒuyǐngxiǎng dàjiācānjiā gōngyìjiànbùzǒu derèqíng",
        wordChips = listOf("的热情:derèqíng", "这场突如其来:Zhèchǎngtūrúqílái", "的大雨:dedàyǔ", "没有影响:méiyǒuyǐngxiǎng", "公益健步走:gōngyìjiànbùzǒu", "大家参加:dàjiācānjiā"),
        correctAnswer = "这场突如其来,的大雨,没有影响,大家参加,公益健步走,的热情",
        audioToSpeak = "这场突如其来的大雨没有影响大家参加公益健步走的热情。"
    )
)
