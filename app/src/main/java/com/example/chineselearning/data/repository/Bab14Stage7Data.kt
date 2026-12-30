package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 7: Anjing & Kucing
 * Kosakata: 狗 (gǒu), 猫 (māo)
 */

val bab14Stage7Part1Exercises = listOf(
    Exercise(
        id = "u14_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我家养了小狗",
        targetPinyin = "Wǒjiā yǎng le xiǎo gǒu",
        targetTranslation = "Rumah saya memelihara anak anjing.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "养:yǎng", "我家:Wǒjiā", "狗:gǒu", "小:xiǎo"),
        correctAnswer = "我家,养,了,小,狗",
        audioToSpeak = "我家养了小狗。"
    ),
    Exercise(
        id = "u14_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这只小猫很可爱",
        targetPinyin = "Zhèzhī xiǎo māo hěn kěài",
        targetTranslation = "Anak kucing ini sangat lucu.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("猫:māo", "这只:Zhèzhī", "很:hěn", "可爱:kěài", "小:xiǎo"),
        correctAnswer = "这只,小,猫,很,可爱",
        audioToSpeak = "这只小猫很可爱。"
    ),
    Exercise(
        id = "u14_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我家养了小狗",
        targetPinyin = "Wǒjiā yǎng le xiǎo gǒu",
        targetTranslation = "Rumah saya memelihara anak anjing.",
        sentenceWithBlank = "____ 养 了 小 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我家:Wǒjiā", "狗:gǒu", "了:le", "养:yǎng"),
        correctAnswer = "我家,狗",
        audioToSpeak = "我家养了小狗。"
    ),
    Exercise(
        id = "u14_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这只小猫很可爱",
        targetPinyin = "Zhèzhī xiǎo māo hěn kěài",
        targetTranslation = "Anak kucing ini sangat lucu.",
        sentenceWithBlank = "____ 小 猫 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这只:Zhèzhī", "可爱:kěài", "猫:māo", "很:hěn"),
        correctAnswer = "这只,可爱",
        audioToSpeak = "这只小猫很可爱。"
    ),
    Exercise(
        id = "u14_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "狗",
        targetPinyin = "gǒu",
        targetTranslation = "anjing",
        correctAnswer = "anjing",
        audioToSpeak = "狗",
        pictureOptions = listOf(
            PictureOption("u14_s7_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u14_s7_p1_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u14_s7_p1_p1_1", "anjing", "", R.drawable.art_nature_bird, true),
            PictureOption("u14_s7_p1_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u14_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猫",
        targetPinyin = "māo",
        targetTranslation = "kucing",
        correctAnswer = "kucing",
        audioToSpeak = "猫",
        pictureOptions = listOf(
            PictureOption("u14_s7_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s7_p1_p2_1", "kucing", "", R.drawable.art_nature_bird, true),
            PictureOption("u14_s7_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u14_s7_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u14_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s7_p1_q3_pc1_opt2", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s7_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u14_s7_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u14_s7_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u14_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s7_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u14_s7_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s7_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u14_s7_p1_q3_pc2_opt1", "cinta / gemar", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u14_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s7_p1_q3_1", "狗", "gǒu", "anjing"),
            MatchPairItem("u14_s7_p1_q3_2", "猫", "māo", "kucing"),
            MatchPairItem("u14_s7_p1_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s7_p1_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anjing",
        sentenceWithBlank = "狗 (________)",
        targetHanzi = "狗",
        targetPinyin = "gǒu",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u", "a", "e", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "狗"
    ),
    Exercise(
        id = "u14_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kucing",
        sentenceWithBlank = "猫 (________)",
        targetHanzi = "猫",
        targetPinyin = "māo",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "猫"
    ),
    Exercise(
        id = "u14_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我家 养 了 小 狗",
        targetPinyin = "Wǒjiā yǎng le xiǎo gǒu",
        targetTranslation = "Rumah saya memelihara anak anjing.",
        options = listOf(
            "Rumah saya memelihara anak anjing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah saya memelihara anak anjing.",
        audioToSpeak = "我家养了小狗。"
    ),
    Exercise(
        id = "u14_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这只 小 猫 很 可爱",
        targetPinyin = "Zhèzhī xiǎo māo hěn kěài",
        targetTranslation = "Anak kucing ini sangat lucu.",
        options = listOf(
            "Anak kucing ini sangat lucu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak kucing ini sangat lucu.",
        audioToSpeak = "这只小猫很可爱。"
    ),
    Exercise(
        id = "u14_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我家 养 了 小 狗",
        targetPinyin = "Wǒjiā yǎng le xiǎo gǒu",
        targetTranslation = "Rumah saya memelihara anak anjing.",
        sentenceWithBlank = "Rumah saya memelihara anak ________.",
        options = listOf("cinta", "anjing", "bermain", "suka"),
        correctAnswer = "anjing",
        audioToSpeak = "我家养了小狗。"
    ),
    Exercise(
        id = "u14_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah saya memelihara anak anjing.",
        targetHanzi = "我家 养 了 小 狗",
        targetPinyin = "Wǒjiā yǎng le xiǎo gǒu",
        wordChips = listOf("了:le", "养:yǎng", "我家:Wǒjiā", "狗:gǒu", "小:xiǎo"),
        correctAnswer = "我家,养,了,小,狗",
        illustrationRes = 0,
        audioToSpeak = "我家养了小狗。"
    ),
    Exercise(
        id = "u14_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak kucing ini sangat lucu.",
        targetHanzi = "这只 小 猫 很 可爱",
        targetPinyin = "Zhèzhī xiǎo māo hěn kěài",
        wordChips = listOf("猫:māo", "这只:Zhèzhī", "很:hěn", "可爱:kěài", "小:xiǎo"),
        correctAnswer = "这只,小,猫,很,可爱",
        audioToSpeak = "这只小猫很可爱。"
    )
)

val bab14Stage7Part2Exercises = listOf(
    Exercise(
        id = "u14_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "狗",
        targetPinyin = "gǒu",
        targetTranslation = "anjing",
        correctAnswer = "anjing",
        audioToSpeak = "狗",
        pictureOptions = listOf(
            PictureOption("u14_s7_p2_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s7_p2_p1_1", "anjing", "", R.drawable.art_nature_bird, true),
            PictureOption("u14_s7_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u14_s7_p2_p1_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u14_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猫",
        targetPinyin = "māo",
        targetTranslation = "kucing",
        correctAnswer = "kucing",
        audioToSpeak = "猫",
        pictureOptions = listOf(
            PictureOption("u14_s7_p2_p2_1", "kucing", "", R.drawable.art_nature_bird, true),
            PictureOption("u14_s7_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u14_s7_p2_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u14_s7_p2_p2_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u14_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s7_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u14_s7_p2_q3_pc1_opt1", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s7_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s7_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u14_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s7_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u14_s7_p2_q3_pc2_opt2", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s7_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u14_s7_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u14_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s7_p2_q3_1", "狗", "gǒu", "anjing"),
            MatchPairItem("u14_s7_p2_q3_2", "猫", "māo", "kucing"),
            MatchPairItem("u14_s7_p2_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s7_p2_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anjing",
        sentenceWithBlank = "狗 (________)",
        targetHanzi = "狗",
        targetPinyin = "gǒu",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u", "a", "e", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "狗"
    ),
    Exercise(
        id = "u14_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kucing",
        sentenceWithBlank = "猫 (________)",
        targetHanzi = "猫",
        targetPinyin = "māo",
        correctAnswer = "mao",
        keyboardKeys = listOf("m", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "猫"
    ),
    Exercise(
        id = "u14_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚奶奶 经常 带小 狗去 公园 散步",
        targetPinyin = "Bàngwǎnnǎinai jīngcháng dàixiǎo gǒuqù gōngyuán sànbù",
        targetTranslation = "Menjelang sore nenek sering mengajak anjing kecil jalan di taman.",
        options = listOf(
            "Menjelang sore nenek sering mengajak anjing kecil jalan di taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjelang sore nenek sering mengajak anjing kecil jalan di taman.",
        audioToSpeak = "傍晚奶奶经常带小狗去公园散步。"
    ),
    Exercise(
        id = "u14_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那只 白猫 喜欢在 阳台 上晒 太阳",
        targetPinyin = "Nàzhī báimāo xǐhuanzài yángtái shàngshài tàiyáng",
        targetTranslation = "Kucing putih itu suka berjemur di balkon.",
        options = listOf(
            "Kucing putih itu suka berjemur di balkon.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kucing putih itu suka berjemur di balkon.",
        audioToSpeak = "那只白猫喜欢在阳台上晒太阳。"
    ),
    Exercise(
        id = "u14_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "傍晚奶奶 经常 带小 狗去 公园 散步",
        targetPinyin = "Bàngwǎnnǎinai jīngcháng dàixiǎo gǒuqù gōngyuán sànbù",
        targetTranslation = "Menjelang sore nenek sering mengajak anjing kecil jalan di taman.",
        sentenceWithBlank = "Menjelang sore nenek sering mengajak ________ kecil jalan di taman.",
        options = listOf("bermain", "suka", "cinta", "anjing"),
        correctAnswer = "anjing",
        audioToSpeak = "傍晚奶奶经常带小狗去公园散步。"
    ),
    Exercise(
        id = "u14_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjelang sore nenek sering mengajak anjing kecil jalan di taman.",
        targetHanzi = "傍晚奶奶 经常 带小 狗去 公园 散步",
        targetPinyin = "Bàngwǎnnǎinai jīngcháng dàixiǎo gǒuqù gōngyuán sànbù",
        wordChips = listOf("狗去:gǒuqù", "公园:gōngyuán", "经常:jīngcháng", "带小:dàixiǎo", "散步:sànbù", "傍晚奶奶:Bàngwǎnnǎinai"),
        correctAnswer = "傍晚奶奶,经常,带小,狗去,公园,散步",
        illustrationRes = 0,
        audioToSpeak = "傍晚奶奶经常带小狗去公园散步。"
    ),
    Exercise(
        id = "u14_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kucing putih itu suka berjemur di balkon.",
        targetHanzi = "那只 白猫 喜欢在 阳台 上晒 太阳",
        targetPinyin = "Nàzhī báimāo xǐhuanzài yángtái shàngshài tàiyáng",
        wordChips = listOf("白猫:báimāo", "那只:Nàzhī", "太阳:tàiyáng", "喜欢在:xǐhuanzài", "上晒:shàngshài", "阳台:yángtái"),
        correctAnswer = "那只,白猫,喜欢在,阳台,上晒,太阳",
        audioToSpeak = "那只白猫喜欢在阳台上晒太阳。"
    )
)
