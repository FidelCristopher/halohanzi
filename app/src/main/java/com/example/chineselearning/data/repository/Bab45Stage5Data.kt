package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 45 - Stage 5: Terjadi, Menyadari & Khawatir
 * Kosakata: 发生 (fāshēng), 发现 (fāxiàn), 担心 (dānxīn)
 */

val bab45Stage5Part1Exercises = listOf(
    Exercise(
        id = "u45_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发生",
        targetPinyin = "fāshēng",
        targetTranslation = "terjadi / berlangsung",
        correctAnswer = "terjadi / berlangsung",
        audioToSpeak = "发生",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_p1_1", "terjadi / berlangsung", "", R.drawable.art_two_friends, true),
            PictureOption("u45_s5_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u45_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u45_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u45_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        targetTranslation = "menyadari / menemukan",
        correctAnswer = "menyadari / menemukan",
        audioToSpeak = "发现",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_p2_1", "menyadari / menemukan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u45_s5_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u45_s5_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u45_s5_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u45_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p1_q3_1", "发生", "fāshēng", "terjadi / berlangsung"),
            MatchPairItem("u45_s5_p1_q3_2", "发现", "fāxiàn", "menyadari / menemukan"),
            MatchPairItem("u45_s5_p1_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s5_p1_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terjadi / berlangsung",
        sentenceWithBlank = "发生 (________)",
        targetHanzi = "发生",
        targetPinyin = "fāshēng",
        correctAnswer = "fasheng",
        keyboardKeys = listOf("f", "a", "s", "h", "e", "n", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "发生"
    ),
    Exercise(
        id = "u45_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyadari / menemukan",
        sentenceWithBlank = "发现 (________)",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        correctAnswer = "faxian",
        keyboardKeys = listOf("f", "a", "x", "i", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "发现"
    ),
    Exercise(
        id = "u45_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 外面 发生 什么 事了",
        targetPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        targetTranslation = "Barusan di luar terjadi hal apa?",
        options = listOf(
            "Barusan di luar terjadi hal apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barusan di luar terjadi hal apa?",
        audioToSpeak = "刚才外面发生什么事了。"
    ),
    Exercise(
        id = "u45_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别担心 我已经 平安 到家 了",
        targetPinyin = "Biédānxīn wǒyǐjīng píngān dàojiā le",
        targetTranslation = "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
        options = listOf(
            "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
        audioToSpeak = "别担心我已经平安到家了。"
    ),
    Exercise(
        id = "u45_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚才 外面 发生 什么 事了",
        targetPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        targetTranslation = "Barusan di luar terjadi hal apa?",
        sentenceWithBlank = "Barusan di luar terjadi hal apa? (arti 发生 = ________)",
        options = listOf("terjadi", "pasien", "rawat inap", "keluar RS (sembuh)"),
        correctAnswer = "terjadi",
        audioToSpeak = "刚才外面发生什么事了。"
    ),
    Exercise(
        id = "u45_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barusan di luar terjadi hal apa?",
        targetHanzi = "刚才 外面 发生 什么 事了",
        targetPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        wordChips = listOf("刚才:Gāngcái", "外面:wàimiàn", "发生:fāshēng", "什么:shénme", "事了:shìle"),
        correctAnswer = "刚才,外面,发生,什么,事了",
        illustrationRes = 0,
        audioToSpeak = "刚才外面发生什么事了。"
    ),
    Exercise(
        id = "u45_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
        targetHanzi = "别担心 我已经 平安 到家 了",
        targetPinyin = "Biédānxīn wǒyǐjīng píngān dàojiā le",
        wordChips = listOf("别担心:Biédānxīn", "我已经:wǒyǐjīng", "平安:píngān", "到家:dàojiā", "了:le"),
        correctAnswer = "别担心,我已经,平安,到家,了",
        audioToSpeak = "别担心我已经平安到家了。"
    )
)

val bab45Stage5Part2Exercises = listOf(
    Exercise(
        id = "u45_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        targetTranslation = "menyadari / menemukan",
        correctAnswer = "menyadari / menemukan",
        audioToSpeak = "发现",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_p1_1", "menyadari / menemukan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u45_s5_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u45_s5_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u45_s5_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u45_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担心",
        targetPinyin = "dānxīn",
        targetTranslation = "khawatir / cemas",
        correctAnswer = "khawatir / cemas",
        audioToSpeak = "担心",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_p2_1", "khawatir / cemas", "", R.drawable.art_edu_study, true),
            PictureOption("u45_s5_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u45_s5_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u45_s5_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u45_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p2_q3_1", "发现", "fāxiàn", "menyadari / menemukan"),
            MatchPairItem("u45_s5_p2_q3_2", "担心", "dānxīn", "khawatir / cemas"),
            MatchPairItem("u45_s5_p2_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s5_p2_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyadari / menemukan",
        sentenceWithBlank = "发现 (________)",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        correctAnswer = "faxian",
        keyboardKeys = listOf("f", "a", "x", "i", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "发现"
    ),
    Exercise(
        id = "u45_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khawatir / cemas",
        sentenceWithBlank = "担心 (________)",
        targetHanzi = "担心",
        targetPinyin = "dānxīn",
        correctAnswer = "danxin",
        keyboardKeys = listOf("d", "a", "n", "x", "i", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "担心"
    ),
    Exercise(
        id = "u45_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "定期体检 能帮我们 及早发现 身体潜在 的小 问题",
        targetPinyin = "Dìngqītǐjiǎn néngbāngwǒmen jízǎofāxiàn shēntǐqiánzài dexiǎo wèntí",
        targetTranslation = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
        options = listOf(
            "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
        audioToSpeak = "定期体检能帮我们及早发现身体潜在的小问题。"
    ),
    Exercise(
        id = "u45_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门在外 记得常给 家里 报平安 免得父母 总是担心",
        targetPinyin = "Chūménzàiwài jìdechánggěi jiālǐ bàopíngān miǎndefùmǔ zǒngshìdānxīn",
        targetTranslation = "Saat di perantauan ingat sering beri kabar agar orang tua tidak selalu khawatir.",
        options = listOf(
            "Saat di perantauan ingat sering beri kabar agar orang tua tidak selalu khawatir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat di perantauan ingat sering beri kabar agar orang tua tidak selalu khawatir.",
        audioToSpeak = "出门在外记得常给家里报平安免得父母总是担心。"
    ),
    Exercise(
        id = "u45_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "定期体检 能帮我们 及早发现 身体潜在 的小 问题",
        targetPinyin = "Dìngqītǐjiǎn néngbāngwǒmen jízǎofāxiàn shēntǐqiánzài dexiǎo wèntí",
        targetTranslation = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
        sentenceWithBlank = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini. (arti 发现 = ________)",
        options = listOf("menyadari", "pasien", "rawat inap", "keluar RS (sembuh)"),
        correctAnswer = "menyadari",
        audioToSpeak = "定期体检能帮我们及早发现身体潜在的小问题。"
    ),
    Exercise(
        id = "u45_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
        targetHanzi = "定期体检 能帮我们 及早发现 身体潜在 的小 问题",
        targetPinyin = "Dìngqītǐjiǎn néngbāngwǒmen jízǎofāxiàn shēntǐqiánzài dexiǎo wèntí",
        wordChips = listOf("定期体检:Dìngqītǐjiǎn", "能帮我们:néngbāngwǒmen", "及早发现:jízǎofāxiàn", "身体潜在:shēntǐqiánzài", "的小:dexiǎo", "问题:wèntí"),
        correctAnswer = "定期体检,能帮我们,及早发现,身体潜在,的小,问题",
        illustrationRes = 0,
        audioToSpeak = "定期体检能帮我们及早发现身体潜在的小问题。"
    ),
    Exercise(
        id = "u45_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat di perantauan ingat sering beri kabar agar orang tua tidak selalu khawatir.",
        targetHanzi = "出门在外 记得常给 家里 报平安 免得父母 总是担心",
        targetPinyin = "Chūménzàiwài jìdechánggěi jiālǐ bàopíngān miǎndefùmǔ zǒngshìdānxīn",
        wordChips = listOf("出门在外:Chūménzàiwài", "记得常给:jìdechánggěi", "家里:jiālǐ", "报平安:bàopíngān", "免得父母:miǎndefùmǔ", "总是担心:zǒngshìdānxīn"),
        correctAnswer = "出门在外,记得常给,家里,报平安,免得父母,总是担心",
        audioToSpeak = "出门在外记得常给家里报平安免得父母总是担心。"
    )
)
