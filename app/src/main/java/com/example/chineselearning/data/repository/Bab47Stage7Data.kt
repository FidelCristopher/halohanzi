package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 47 - Stage 7: Sudah Lama & Sering Dijumpai
 * Kosakata: 好久 (hǎojiǔ), 常见 (chángjiàn)
 */

val bab47Stage7Part1Exercises = listOf(
    Exercise(
        id = "u47_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "好久不见你最近怎么样",
        targetPinyin = "Hǎojiǔ bújiàn nǐ zuìjìn zěnmeyàng",
        targetTranslation = "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?",
        dialogueSpeakerText = "这种乐器在民间很常见",
        dialogueSpeakerPinyin = "Zhèzhǒng yuèqìzài mínjiān hěn chángjiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("怎么样:zěnmeyàng", "你:nǐ", "不见:bújiàn", "最近:zuìjìn", "好久:Hǎojiǔ"),
        correctAnswer = "好久,不见,你,最近,怎么样",
        audioToSpeak = "好久不见你最近怎么样。"
    ),
    Exercise(
        id = "u47_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种乐器在民间很常见",
        targetPinyin = "Zhèzhǒng yuèqìzài mínjiān hěn chángjiàn",
        targetTranslation = "Alat musik jenis ini sangat sering dijumpai di masyarakat.",
        dialogueSpeakerText = "好久不见你最近怎么样",
        dialogueSpeakerPinyin = "Hǎojiǔ bújiàn nǐ zuìjìn zěnmeyàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这种:Zhèzhǒng", "民间:mínjiān", "常见:chángjiàn", "很:hěn", "乐器在:yuèqìzài"),
        correctAnswer = "这种,乐器在,民间,很,常见",
        audioToSpeak = "这种乐器在民间很常见。"
    ),
    Exercise(
        id = "u47_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "好久不见你最近怎么样",
        targetPinyin = "Hǎojiǔ bújiàn nǐ zuìjìn zěnmeyàng",
        targetTranslation = "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?",
        sentenceWithBlank = "____ 不见 你 最近 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("好久:Hǎojiǔ", "怎么样:zěnmeyàng", "你:nǐ", "不见:bújiàn"),
        correctAnswer = "好久,怎么样",
        audioToSpeak = "好久不见你最近怎么样。"
    ),
    Exercise(
        id = "u47_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种乐器在民间很常见",
        targetPinyin = "Zhèzhǒng yuèqìzài mínjiān hěn chángjiàn",
        targetTranslation = "Alat musik jenis ini sangat sering dijumpai di masyarakat.",
        sentenceWithBlank = "____ 乐器在 民间 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这种:Zhèzhǒng", "常见:chángjiàn", "民间:mínjiān", "很:hěn"),
        correctAnswer = "这种,常见",
        audioToSpeak = "这种乐器在民间很常见。"
    ),
    Exercise(
        id = "u47_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好久",
        targetPinyin = "hǎojiǔ",
        targetTranslation = "sudah lama",
        correctAnswer = "sudah lama",
        audioToSpeak = "好久",
        pictureOptions = listOf(
            PictureOption("u47_s7_p1_p1_1", "sudah lama", "", R.drawable.art_time_clock, true),
            PictureOption("u47_s7_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u47_s7_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u47_s7_p1_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u47_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常见",
        targetPinyin = "chángjiàn",
        targetTranslation = "sering dijumpai / umum",
        correctAnswer = "sering dijumpai / umum",
        audioToSpeak = "常见",
        pictureOptions = listOf(
            PictureOption("u47_s7_p1_p2_1", "sering dijumpai / umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u47_s7_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u47_s7_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u47_s7_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u47_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s7_p1_q3_pc1_opt3", "musik / melodi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s7_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s7_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u47_s7_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u47_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s7_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u47_s7_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u47_s7_p1_q3_pc2_opt4", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s7_p1_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u47_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s7_p1_q3_1", "好久", "hǎojiǔ", "sudah lama"),
            MatchPairItem("u47_s7_p1_q3_2", "常见", "chángjiàn", "sering dijumpai / umum"),
            MatchPairItem("u47_s7_p1_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s7_p1_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah lama",
        sentenceWithBlank = "好久 (________)",
        targetHanzi = "好久",
        targetPinyin = "hǎojiǔ",
        correctAnswer = "haojiu",
        keyboardKeys = listOf("h", "a", "o", "j", "i", "u", "e", "b", "d", "g", "l", "m"),
        audioToSpeak = "好久"
    ),
    Exercise(
        id = "u47_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering dijumpai / umum",
        sentenceWithBlank = "常见 (________)",
        targetHanzi = "常见",
        targetPinyin = "chángjiàn",
        correctAnswer = "changjian",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "常见"
    ),
    Exercise(
        id = "u47_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好久 不见 你 最近 怎么样",
        targetPinyin = "Hǎojiǔ bújiàn nǐ zuìjìn zěnmeyàng",
        targetTranslation = "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?",
        options = listOf(
            "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?",
        audioToSpeak = "好久不见你最近怎么样。"
    ),
    Exercise(
        id = "u47_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 乐器在 民间 很 常见",
        targetPinyin = "Zhèzhǒng yuèqìzài mínjiān hěn chángjiàn",
        targetTranslation = "Alat musik jenis ini sangat sering dijumpai di masyarakat.",
        options = listOf(
            "Alat musik jenis ini sangat sering dijumpai di masyarakat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Alat musik jenis ini sangat sering dijumpai di masyarakat.",
        audioToSpeak = "这种乐器在民间很常见。"
    ),
    Exercise(
        id = "u47_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "好久 不见 你 最近 怎么样",
        targetPinyin = "Hǎojiǔ bújiàn nǐ zuìjìn zěnmeyàng",
        targetTranslation = "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?",
        sentenceWithBlank = "________ tidak berjumpa, bagaimana kabarmu belakangan?",
        options = listOf("acara pertunjukan", "musik", "sudah lama", "pesta gala malam"),
        correctAnswer = "sudah lama",
        audioToSpeak = "好久不见你最近怎么样。"
    ),
    Exercise(
        id = "u47_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?",
        targetHanzi = "好久 不见 你 最近 怎么样",
        targetPinyin = "Hǎojiǔ bújiàn nǐ zuìjìn zěnmeyàng",
        wordChips = listOf("怎么样:zěnmeyàng", "你:nǐ", "不见:bújiàn", "最近:zuìjìn", "好久:Hǎojiǔ"),
        correctAnswer = "好久,不见,你,最近,怎么样",
        illustrationRes = 0,
        audioToSpeak = "好久不见你最近怎么样。"
    ),
    Exercise(
        id = "u47_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Alat musik jenis ini sangat sering dijumpai di masyarakat.",
        targetHanzi = "这种 乐器在 民间 很 常见",
        targetPinyin = "Zhèzhǒng yuèqìzài mínjiān hěn chángjiàn",
        wordChips = listOf("这种:Zhèzhǒng", "民间:mínjiān", "常见:chángjiàn", "很:hěn", "乐器在:yuèqìzài"),
        correctAnswer = "这种,乐器在,民间,很,常见",
        audioToSpeak = "这种乐器在民间很常见。"
    )
)

val bab47Stage7Part2Exercises = listOf(
    Exercise(
        id = "u47_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好久",
        targetPinyin = "hǎojiǔ",
        targetTranslation = "sudah lama",
        correctAnswer = "sudah lama",
        audioToSpeak = "好久",
        pictureOptions = listOf(
            PictureOption("u47_s7_p2_p1_1", "sudah lama", "", R.drawable.art_time_clock, true),
            PictureOption("u47_s7_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u47_s7_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u47_s7_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u47_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常见",
        targetPinyin = "chángjiàn",
        targetTranslation = "sering dijumpai / umum",
        correctAnswer = "sering dijumpai / umum",
        audioToSpeak = "常见",
        pictureOptions = listOf(
            PictureOption("u47_s7_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u47_s7_p2_p2_1", "sering dijumpai / umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u47_s7_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u47_s7_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u47_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s7_p2_q3_pc1_opt2", "musik / melodi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s7_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u47_s7_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u47_s7_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u47_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s7_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u47_s7_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u47_s7_p2_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u47_s7_p2_q3_pc2_opt4", "pesta gala malam", "", R.drawable.art_social_party, true)
        )
    ),
    Exercise(
        id = "u47_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s7_p2_q3_1", "好久", "hǎojiǔ", "sudah lama"),
            MatchPairItem("u47_s7_p2_q3_2", "常见", "chángjiàn", "sering dijumpai / umum"),
            MatchPairItem("u47_s7_p2_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s7_p2_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah lama",
        sentenceWithBlank = "好久 (________)",
        targetHanzi = "好久",
        targetPinyin = "hǎojiǔ",
        correctAnswer = "haojiu",
        keyboardKeys = listOf("h", "a", "o", "j", "i", "u", "e", "b", "d", "g", "l", "m"),
        audioToSpeak = "好久"
    ),
    Exercise(
        id = "u47_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering dijumpai / umum",
        sentenceWithBlank = "常见 (________)",
        targetHanzi = "常见",
        targetPinyin = "chángjiàn",
        correctAnswer = "changjian",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "常见"
    ),
    Exercise(
        id = "u47_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "咱们好久没 一起看 演出了这 周末去 剧场 怎么样",
        targetPinyin = "Zánmenhǎojiǔméi yìqǐkàn yǎnchūlezhè zhōumòqù jùchǎng zěnmeyàng",
        targetTranslation = "Kita sudah lama tidak nonton pertunjukan bareng, akhir pekan ini ke teater yuk?",
        options = listOf(
            "Kita sudah lama tidak nonton pertunjukan bareng, akhir pekan ini ke teater yuk?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita sudah lama tidak nonton pertunjukan bareng, akhir pekan ini ke teater yuk?",
        audioToSpeak = "咱们好久没一起看演出了这周末去剧场怎么样。"
    ),
    Exercise(
        id = "u47_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感冒和 过敏是换季 期间最 常见 的两种 身体不适",
        targetPinyin = "Gǎnmàohé guòmǐnshìhuànjì qījiānzuì chángjiàn deliǎngzhǒng shēntǐbúshì",
        targetTranslation = "Flu dan alergi adalah dua keluhan kesehatan paling umum saat pergantian musim.",
        options = listOf(
            "Flu dan alergi adalah dua keluhan kesehatan paling umum saat pergantian musim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Flu dan alergi adalah dua keluhan kesehatan paling umum saat pergantian musim.",
        audioToSpeak = "感冒和过敏是换季期间最常见的两种身体不适。"
    ),
    Exercise(
        id = "u47_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "咱们好久没 一起看 演出了这 周末去 剧场 怎么样",
        targetPinyin = "Zánmenhǎojiǔméi yìqǐkàn yǎnchūlezhè zhōumòqù jùchǎng zěnmeyàng",
        targetTranslation = "Kita sudah lama tidak nonton pertunjukan bareng, akhir pekan ini ke teater yuk?",
        sentenceWithBlank = "Kita ________ tidak nonton pertunjukan bareng, akhir pekan ini ke teater yuk?",
        options = listOf("musik", "sudah lama", "pesta gala malam", "acara pertunjukan"),
        correctAnswer = "sudah lama",
        audioToSpeak = "咱们好久没一起看演出了这周末去剧场怎么样。"
    ),
    Exercise(
        id = "u47_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita sudah lama tidak nonton pertunjukan bareng, akhir pekan ini ke teater yuk?",
        targetHanzi = "咱们好久没 一起看 演出了这 周末去 剧场 怎么样",
        targetPinyin = "Zánmenhǎojiǔméi yìqǐkàn yǎnchūlezhè zhōumòqù jùchǎng zěnmeyàng",
        wordChips = listOf("演出了这:yǎnchūlezhè", "一起看:yìqǐkàn", "周末去:zhōumòqù", "咱们好久没:Zánmenhǎojiǔméi", "怎么样:zěnmeyàng", "剧场:jùchǎng"),
        correctAnswer = "咱们好久没,一起看,演出了这,周末去,剧场,怎么样",
        illustrationRes = 0,
        audioToSpeak = "咱们好久没一起看演出了这周末去剧场怎么样。"
    ),
    Exercise(
        id = "u47_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Flu dan alergi adalah dua keluhan kesehatan paling umum saat pergantian musim.",
        targetHanzi = "感冒和 过敏是换季 期间最 常见 的两种 身体不适",
        targetPinyin = "Gǎnmàohé guòmǐnshìhuànjì qījiānzuì chángjiàn deliǎngzhǒng shēntǐbúshì",
        wordChips = listOf("常见:chángjiàn", "期间最:qījiānzuì", "过敏是换季:guòmǐnshìhuànjì", "身体不适:shēntǐbúshì", "感冒和:Gǎnmàohé", "的两种:deliǎngzhǒng"),
        correctAnswer = "感冒和,过敏是换季,期间最,常见,的两种,身体不适",
        audioToSpeak = "感冒和过敏是换季期间最常见的两种身体不适。"
    )
)
