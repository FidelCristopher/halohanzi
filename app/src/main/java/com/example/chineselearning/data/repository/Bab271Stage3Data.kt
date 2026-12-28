package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 271 - Stage 3: Peduli, Perhatian Hangat & Ramah Tamu
 * Kosakata: 关爱 (guān'ài), 关怀 (guānhuái), 好客 (hàokè)
 */

val bab271Stage3Part1Exercises = listOf(
    Exercise(
        id = "u271_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关爱",
        targetPinyin = "guān'ài",
        targetTranslation = "menyayangi / peduli",
        correctAnswer = "menyayangi / peduli",
        audioToSpeak = "关爱",
        pictureOptions = listOf(
            PictureOption("u271_s3_p1_p1_1", "menyayangi / peduli", "", R.drawable.art_edu_study, true),
            PictureOption("u271_s3_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u271_s3_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u271_s3_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u271_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关怀",
        targetPinyin = "guānhuái",
        targetTranslation = "perhatian hangat",
        correctAnswer = "perhatian hangat",
        audioToSpeak = "关怀",
        pictureOptions = listOf(
            PictureOption("u271_s3_p1_p2_1", "perhatian hangat", "", R.drawable.art_tour_travel, true),
            PictureOption("u271_s3_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u271_s3_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u271_s3_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u271_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s3_p1_q3_1", "关爱", "guān'ài", "menyayangi / peduli"),
            MatchPairItem("u271_s3_p1_q3_2", "关怀", "guānhuái", "perhatian hangat"),
            MatchPairItem("u271_s3_p1_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s3_p1_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyayangi / peduli",
        sentenceWithBlank = "关爱 (________)",
        targetHanzi = "关爱",
        targetPinyin = "guān'ài",
        correctAnswer = "guanai",
        keyboardKeys = listOf("g", "u", "a", "n", "i", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "关爱"
    ),
    Exercise(
        id = "u271_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perhatian hangat",
        sentenceWithBlank = "关怀 (________)",
        targetHanzi = "关怀",
        targetPinyin = "guānhuái",
        correctAnswer = "guanhuai",
        keyboardKeys = listOf("g", "u", "a", "n", "h", "i", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "关怀"
    ),
    Exercise(
        id = "u271_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社区 志愿者 经常 去 关爱 独居 的 老人",
        targetPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        targetTranslation = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        options = listOf(
            "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        audioToSpeak = "社区志愿者经常去关爱独居的老人。"
    ),
    Exercise(
        id = "u271_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里的 居民 非常 热情 好客 让人 很 温暖",
        targetPinyin = "Zhèlǐde jūmín fēicháng rèqíng hàokè ràngrén hěn wēnnuǎn",
        targetTranslation = "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
        options = listOf(
            "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
        audioToSpeak = "这里的居民非常热情好客让人很温暖。"
    ),
    Exercise(
        id = "u271_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "社区 志愿者 经常 去 关爱 独居 的 老人",
        targetPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        targetTranslation = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        sentenceWithBlank = "Relawan komunitas sering mengunjungi dan peduli pada lansia. (arti 关爱 = ________)",
        options = listOf("menyayangi", "poin utama", "unsur penting", "menimbang"),
        correctAnswer = "menyayangi",
        audioToSpeak = "社区志愿者经常去关爱独居的老人。"
    ),
    Exercise(
        id = "u271_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        targetHanzi = "社区 志愿者 经常 去 关爱 独居 的 老人",
        targetPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        wordChips = listOf("社区:Shèqū", "志愿者:zhìyuànzhě", "经常:jīngcháng", "去:qù", "关爱:guān'ài", "独居:dújū", "的:de", "老人:lǎorén"),
        correctAnswer = "社区,志愿者,经常,去,关爱,独居,的,老人",
        illustrationRes = 0,
        audioToSpeak = "社区志愿者经常去关爱独居的老人。"
    ),
    Exercise(
        id = "u271_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
        targetHanzi = "这里的 居民 非常 热情 好客 让人 很 温暖",
        targetPinyin = "Zhèlǐde jūmín fēicháng rèqíng hàokè ràngrén hěn wēnnuǎn",
        wordChips = listOf("这里的:Zhèlǐde", "居民:jūmín", "非常:fēicháng", "热情:rèqíng", "好客:hàokè", "让人:ràngrén", "很:hěn", "温暖:wēnnuǎn"),
        correctAnswer = "这里的,居民,非常,热情,好客,让人,很,温暖",
        audioToSpeak = "这里的居民非常热情好客让人很温暖。"
    )
)

val bab271Stage3Part2Exercises = listOf(
    Exercise(
        id = "u271_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关怀",
        targetPinyin = "guānhuái",
        targetTranslation = "perhatian hangat",
        correctAnswer = "perhatian hangat",
        audioToSpeak = "关怀",
        pictureOptions = listOf(
            PictureOption("u271_s3_p2_p1_1", "perhatian hangat", "", R.drawable.art_two_friends, true),
            PictureOption("u271_s3_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u271_s3_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u271_s3_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u271_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好客",
        targetPinyin = "hàokè",
        targetTranslation = "ramah menyambut tamu",
        correctAnswer = "ramah menyambut tamu",
        audioToSpeak = "好客",
        pictureOptions = listOf(
            PictureOption("u271_s3_p2_p2_1", "ramah menyambut tamu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u271_s3_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u271_s3_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u271_s3_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u271_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s3_p2_q3_1", "关怀", "guānhuái", "perhatian hangat"),
            MatchPairItem("u271_s3_p2_q3_2", "好客", "hàokè", "ramah menyambut tamu"),
            MatchPairItem("u271_s3_p2_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s3_p2_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perhatian hangat",
        sentenceWithBlank = "关怀 (________)",
        targetHanzi = "关怀",
        targetPinyin = "guānhuái",
        correctAnswer = "guanhuai",
        keyboardKeys = listOf("g", "u", "a", "n", "h", "i", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "关怀"
    ),
    Exercise(
        id = "u271_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah menyambut tamu",
        sentenceWithBlank = "好客 (________)",
        targetHanzi = "好客",
        targetPinyin = "hàokè",
        correctAnswer = "haoke",
        keyboardKeys = listOf("h", "a", "o", "k", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "好客"
    ),
    Exercise(
        id = "u271_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生病 时 朋友们的 关怀 让我 很快 好了 起来",
        targetPinyin = "Shēngbìng shí péngyoumende guānhuái ràngwǒ hěnkuài hǎole qǐlái",
        targetTranslation = "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
        options = listOf(
            "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
        audioToSpeak = "生病时朋友们的关怀让我很快好了起来。"
    ),
    Exercise(
        id = "u271_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "关爱 家人 就从 每天 一句 温暖 问候 开始",
        targetPinyin = "Guān'ài jiārén jiùcóng měitiān yíjù wēnnuǎn wènhòu kāishǐ",
        targetTranslation = "Menyayangi keluarga dimulai dari sapaan hangat setiap hari.",
        options = listOf(
            "Menyayangi keluarga dimulai dari sapaan hangat setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menyayangi keluarga dimulai dari sapaan hangat setiap hari.",
        audioToSpeak = "关爱家人就从每天一句温暖问候开始。"
    ),
    Exercise(
        id = "u271_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "生病 时 朋友们的 关怀 让我 很快 好了 起来",
        targetPinyin = "Shēngbìng shí péngyoumende guānhuái ràngwǒ hěnkuài hǎole qǐlái",
        targetTranslation = "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
        sentenceWithBlank = "Saat sakit, perhatian teman-teman membuat saya cepat pulih. (arti 关怀 = ________)",
        options = listOf("perhatian hangat", "poin utama", "unsur penting", "menimbang"),
        correctAnswer = "perhatian hangat",
        audioToSpeak = "生病时朋友们的关怀让我很快好了起来。"
    ),
    Exercise(
        id = "u271_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
        targetHanzi = "生病 时 朋友们的 关怀 让我 很快 好了 起来",
        targetPinyin = "Shēngbìng shí péngyoumende guānhuái ràngwǒ hěnkuài hǎole qǐlái",
        wordChips = listOf("生病:Shēngbìng", "时:shí", "朋友们的:péngyoumende", "关怀:guānhuái", "让我:ràngwǒ", "很快:hěnkuài", "好了:hǎole", "起来:qǐlái"),
        correctAnswer = "生病,时,朋友们的,关怀,让我,很快,好了,起来",
        illustrationRes = 0,
        audioToSpeak = "生病时朋友们的关怀让我很快好了起来。"
    ),
    Exercise(
        id = "u271_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menyayangi keluarga dimulai dari sapaan hangat setiap hari.",
        targetHanzi = "关爱 家人 就从 每天 一句 温暖 问候 开始",
        targetPinyin = "Guān'ài jiārén jiùcóng měitiān yíjù wēnnuǎn wènhòu kāishǐ",
        wordChips = listOf("关爱:Guān'ài", "家人:jiārén", "就从:jiùcóng", "每天:měitiān", "一句:yíjù", "温暖:wēnnuǎn", "问候:wènhòu", "开始:kāishǐ"),
        correctAnswer = "关爱,家人,就从,每天,一句,温暖,问候,开始",
        audioToSpeak = "关爱家人就从每天一句温暖问候开始。"
    )
)
