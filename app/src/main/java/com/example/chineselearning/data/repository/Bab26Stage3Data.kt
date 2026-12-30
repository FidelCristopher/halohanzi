package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 26 - Stage 3: Apotek & Tempat Tidur
 * Kosakata: 药店 (yàodiàn), 床 (chuáng)
 */

val bab26Stage3Part1Exercises = listOf(
    Exercise(
        id = "u26_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面路口有家药店",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yàodiàn",
        targetTranslation = "Di persimpangan depan ada apotek.",
        dialogueSpeakerText = "生病时多躺在床上",
        dialogueSpeakerPinyin = "Shēngbìng shíduō tǎngzài chuáng shàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("路口:lùkǒu", "有:yǒu", "药店:yàodiàn", "前面:Qiánmiàn", "家:jiā"),
        correctAnswer = "前面,路口,有,家,药店",
        audioToSpeak = "前面路口有家药店。"
    ),
    Exercise(
        id = "u26_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "生病时多躺在床上",
        targetPinyin = "Shēngbìng shíduō tǎngzài chuáng shàng",
        targetTranslation = "Saat sakit perbanyak berbaring di tempat tidur.",
        dialogueSpeakerText = "前面路口有家药店",
        dialogueSpeakerPinyin = "Qiánmiàn lùkǒu yǒu jiā yàodiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("生病:Shēngbìng", "上:shàng", "躺在:tǎngzài", "床:chuáng", "时多:shíduō"),
        correctAnswer = "生病,时多,躺在,床,上",
        audioToSpeak = "生病时多躺在床上。"
    ),
    Exercise(
        id = "u26_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面路口有家药店",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yàodiàn",
        targetTranslation = "Di persimpangan depan ada apotek.",
        sentenceWithBlank = "____ 路口 有 家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "药店:yàodiàn", "路口:lùkǒu", "有:yǒu"),
        correctAnswer = "前面,药店",
        audioToSpeak = "前面路口有家药店。"
    ),
    Exercise(
        id = "u26_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "生病时多躺在床上",
        targetPinyin = "Shēngbìng shíduō tǎngzài chuáng shàng",
        targetTranslation = "Saat sakit perbanyak berbaring di tempat tidur.",
        sentenceWithBlank = "____ 时多 躺在 床 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("生病:Shēngbìng", "上:shàng", "躺在:tǎngzài", "床:chuáng"),
        correctAnswer = "生病,上",
        audioToSpeak = "生病时多躺在床上。"
    ),
    Exercise(
        id = "u26_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药店",
        targetPinyin = "yàodiàn",
        targetTranslation = "apotek",
        correctAnswer = "apotek",
        audioToSpeak = "药店",
        pictureOptions = listOf(
            PictureOption("u26_s3_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u26_s3_p1_p1_1", "apotek", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u26_s3_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u26_s3_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u26_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "床",
        targetPinyin = "chuáng",
        targetTranslation = "tempat tidur / ranjang",
        correctAnswer = "tempat tidur / ranjang",
        audioToSpeak = "床",
        pictureOptions = listOf(
            PictureOption("u26_s3_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u26_s3_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u26_s3_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u26_s3_p1_p2_1", "tempat tidur / ranjang", "", R.drawable.art_action_sleep, true)
        )
    ),
    Exercise(
        id = "u26_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s3_p1_q3_pc1_opt4", "kepala", "", R.drawable.art_body_mouth, true),
            PictureOption("u26_s3_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u26_s3_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u26_s3_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u26_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s3_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u26_s3_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u26_s3_p1_q3_pc2_opt1", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u26_s3_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u26_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s3_p1_q3_1", "药店", "yàodiàn", "apotek"),
            MatchPairItem("u26_s3_p1_q3_2", "床", "chuáng", "tempat tidur / ranjang"),
            MatchPairItem("u26_s3_p1_q3_3", "头", "tóu", "kepala"),
            MatchPairItem("u26_s3_p1_q3_4", "疼", "téng", "sakit / nyeri")
        )
    ),
    Exercise(
        id = "u26_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apotek",
        sentenceWithBlank = "药店 (________)",
        targetHanzi = "药店",
        targetPinyin = "yàodiàn",
        correctAnswer = "yaodian",
        keyboardKeys = listOf("y", "a", "o", "d", "i", "n", "e", "u", "b", "g", "h", "j"),
        audioToSpeak = "药店"
    ),
    Exercise(
        id = "u26_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat tidur / ranjang",
        sentenceWithBlank = "床 (________)",
        targetHanzi = "床",
        targetPinyin = "chuáng",
        correctAnswer = "chuang",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "床"
    ),
    Exercise(
        id = "u26_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 路口 有 家 药店",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yàodiàn",
        targetTranslation = "Di persimpangan depan ada apotek.",
        options = listOf(
            "Di persimpangan depan ada apotek.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di persimpangan depan ada apotek.",
        audioToSpeak = "前面路口有家药店。"
    ),
    Exercise(
        id = "u26_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生病 时多 躺在 床 上",
        targetPinyin = "Shēngbìng shíduō tǎngzài chuáng shàng",
        targetTranslation = "Saat sakit perbanyak berbaring di tempat tidur.",
        options = listOf(
            "Saat sakit perbanyak berbaring di tempat tidur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat sakit perbanyak berbaring di tempat tidur.",
        audioToSpeak = "生病时多躺在床上。"
    ),
    Exercise(
        id = "u26_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前面 路口 有 家 药店",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yàodiàn",
        targetTranslation = "Di persimpangan depan ada apotek.",
        sentenceWithBlank = "Di persimpangan depan ada ________.",
        options = listOf("apotek", "sakit", "nyaman", "kepala"),
        correctAnswer = "apotek",
        audioToSpeak = "前面路口有家药店。"
    ),
    Exercise(
        id = "u26_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di persimpangan depan ada apotek.",
        targetHanzi = "前面 路口 有 家 药店",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yàodiàn",
        wordChips = listOf("路口:lùkǒu", "有:yǒu", "药店:yàodiàn", "前面:Qiánmiàn", "家:jiā"),
        correctAnswer = "前面,路口,有,家,药店",
        illustrationRes = 0,
        audioToSpeak = "前面路口有家药店。"
    ),
    Exercise(
        id = "u26_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat sakit perbanyak berbaring di tempat tidur.",
        targetHanzi = "生病 时多 躺在 床 上",
        targetPinyin = "Shēngbìng shíduō tǎngzài chuáng shàng",
        wordChips = listOf("生病:Shēngbìng", "上:shàng", "躺在:tǎngzài", "床:chuáng", "时多:shíduō"),
        correctAnswer = "生病,时多,躺在,床,上",
        audioToSpeak = "生病时多躺在床上。"
    )
)

val bab26Stage3Part2Exercises = listOf(
    Exercise(
        id = "u26_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药店",
        targetPinyin = "yàodiàn",
        targetTranslation = "apotek",
        correctAnswer = "apotek",
        audioToSpeak = "药店",
        pictureOptions = listOf(
            PictureOption("u26_s3_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u26_s3_p2_p1_1", "apotek", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u26_s3_p2_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u26_s3_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u26_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "床",
        targetPinyin = "chuáng",
        targetTranslation = "tempat tidur / ranjang",
        correctAnswer = "tempat tidur / ranjang",
        audioToSpeak = "床",
        pictureOptions = listOf(
            PictureOption("u26_s3_p2_p2_1", "tempat tidur / ranjang", "", R.drawable.art_action_sleep, true),
            PictureOption("u26_s3_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u26_s3_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u26_s3_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u26_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s3_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u26_s3_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u26_s3_p2_q3_pc1_opt3", "kepala", "", R.drawable.art_body_mouth, true),
            PictureOption("u26_s3_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u26_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s3_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u26_s3_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u26_s3_p2_q3_pc2_opt2", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u26_s3_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u26_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s3_p2_q3_1", "药店", "yàodiàn", "apotek"),
            MatchPairItem("u26_s3_p2_q3_2", "床", "chuáng", "tempat tidur / ranjang"),
            MatchPairItem("u26_s3_p2_q3_3", "头", "tóu", "kepala"),
            MatchPairItem("u26_s3_p2_q3_4", "疼", "téng", "sakit / nyeri")
        )
    ),
    Exercise(
        id = "u26_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apotek",
        sentenceWithBlank = "药店 (________)",
        targetHanzi = "药店",
        targetPinyin = "yàodiàn",
        correctAnswer = "yaodian",
        keyboardKeys = listOf("y", "a", "o", "d", "i", "n", "e", "u", "b", "g", "h", "j"),
        audioToSpeak = "药店"
    ),
    Exercise(
        id = "u26_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat tidur / ranjang",
        sentenceWithBlank = "床 (________)",
        targetHanzi = "床",
        targetPinyin = "chuáng",
        correctAnswer = "chuang",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "床"
    ),
    Exercise(
        id = "u26_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我去 楼下 药店给 妈妈 买盒 创可贴",
        targetPinyin = "Wǒqù lóuxià yàodiàngěi māma mǎihé chuāngkětiē",
        targetTranslation = "Saya ke apotek bawah membelikan ibu sekotak plester luka.",
        options = listOf(
            "Saya ke apotek bawah membelikan ibu sekotak plester luka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya ke apotek bawah membelikan ibu sekotak plester luka.",
        audioToSpeak = "我去楼下药店给妈妈买盒创可贴。"
    ),
    Exercise(
        id = "u26_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这张 新床 软硬 适中 睡着很 舒服",
        targetPinyin = "Zhèzhāng xīnchuáng ruǎnyìng shìzhōng shuìzhehěn shūfu",
        targetTranslation = "Ranjang baru ini empuknya pas, sangat nyaman ditiduri.",
        options = listOf(
            "Ranjang baru ini empuknya pas, sangat nyaman ditiduri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ranjang baru ini empuknya pas, sangat nyaman ditiduri.",
        audioToSpeak = "这张新床软硬适中睡着很舒服。"
    ),
    Exercise(
        id = "u26_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我去 楼下 药店给 妈妈 买盒 创可贴",
        targetPinyin = "Wǒqù lóuxià yàodiàngěi māma mǎihé chuāngkětiē",
        targetTranslation = "Saya ke apotek bawah membelikan ibu sekotak plester luka.",
        sentenceWithBlank = "Saya ke ________ bawah membelikan ibu sekotak plester luka.",
        options = listOf("sakit", "kepala", "apotek", "nyaman"),
        correctAnswer = "apotek",
        audioToSpeak = "我去楼下药店给妈妈买盒创可贴。"
    ),
    Exercise(
        id = "u26_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ke apotek bawah membelikan ibu sekotak plester luka.",
        targetHanzi = "我去 楼下 药店给 妈妈 买盒 创可贴",
        targetPinyin = "Wǒqù lóuxià yàodiàngěi māma mǎihé chuāngkětiē",
        wordChips = listOf("创可贴:chuāngkětiē", "药店给:yàodiàngěi", "妈妈:māma", "我去:Wǒqù", "楼下:lóuxià", "买盒:mǎihé"),
        correctAnswer = "我去,楼下,药店给,妈妈,买盒,创可贴",
        illustrationRes = 0,
        audioToSpeak = "我去楼下药店给妈妈买盒创可贴。"
    ),
    Exercise(
        id = "u26_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ranjang baru ini empuknya pas, sangat nyaman ditiduri.",
        targetHanzi = "这张 新床 软硬 适中 睡着很 舒服",
        targetPinyin = "Zhèzhāng xīnchuáng ruǎnyìng shìzhōng shuìzhehěn shūfu",
        wordChips = listOf("睡着很:shuìzhehěn", "舒服:shūfu", "适中:shìzhōng", "软硬:ruǎnyìng", "新床:xīnchuáng", "这张:Zhèzhāng"),
        correctAnswer = "这张,新床,软硬,适中,睡着很,舒服",
        audioToSpeak = "这张新床软硬适中睡着很舒服。"
    )
)
