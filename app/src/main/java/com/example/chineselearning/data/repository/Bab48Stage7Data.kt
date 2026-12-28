package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 48 - Stage 7: Lazim Digunakan & Di Bawah
 * Kosakata: 常用 (chángyòng), 以下 (yǐxià)
 */

val bab48Stage7Part1Exercises = listOf(
    Exercise(
        id = "u48_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常用",
        targetPinyin = "chángyòng",
        targetTranslation = "lazim digunakan",
        correctAnswer = "lazim digunakan",
        audioToSpeak = "常用",
        pictureOptions = listOf(
            PictureOption("u48_s7_p1_p1_1", "lazim digunakan", "", R.drawable.art_two_friends, true),
            PictureOption("u48_s7_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u48_s7_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u48_s7_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u48_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以下",
        targetPinyin = "yǐxià",
        targetTranslation = "di bawah / kurang dari",
        correctAnswer = "di bawah / kurang dari",
        audioToSpeak = "以下",
        pictureOptions = listOf(
            PictureOption("u48_s7_p1_p2_1", "di bawah / kurang dari", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u48_s7_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u48_s7_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u48_s7_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u48_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s7_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u48_s7_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u48_s7_p1_q3_pc1_opt3", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s7_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u48_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s7_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u48_s7_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u48_s7_p1_q3_pc2_opt3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u48_s7_p1_q3_pc2_opt4", "kebun binatang", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u48_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s7_p1_q3_1", "常用", "chángyòng", "lazim digunakan"),
            MatchPairItem("u48_s7_p1_q3_2", "以下", "yǐxià", "di bawah / kurang dari"),
            MatchPairItem("u48_s7_p1_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s7_p1_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lazim digunakan",
        sentenceWithBlank = "常用 (________)",
        targetHanzi = "常用",
        targetPinyin = "chángyòng",
        correctAnswer = "changyong",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "y", "o", "e", "i", "u", "b", "d"),
        audioToSpeak = "常用"
    ),
    Exercise(
        id = "u48_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di bawah / kurang dari",
        sentenceWithBlank = "以下 (________)",
        targetHanzi = "以下",
        targetPinyin = "yǐxià",
        correctAnswer = "yixia",
        keyboardKeys = listOf("y", "i", "x", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以下"
    ),
    Exercise(
        id = "u48_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 都是 日常 常用 词",
        targetPinyin = "Zhèxiē dōushì rìcháng chángyòng cí",
        targetTranslation = "Semua ini adalah kosakata yang lazim digunakan sehari-hari.",
        options = listOf(
            "Semua ini adalah kosakata yang lazim digunakan sehari-hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua ini adalah kosakata yang lazim digunakan sehari-hari.",
        audioToSpeak = "这些都是日常常用词。"
    ),
    Exercise(
        id = "u48_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "六岁 以下 儿童 免票 入园",
        targetPinyin = "Liùsuì yǐxià értóng miǎnpiào rùyuán",
        targetTranslation = "Anak di bawah enam tahun gratis tiket masuk taman.",
        options = listOf(
            "Anak di bawah enam tahun gratis tiket masuk taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak di bawah enam tahun gratis tiket masuk taman.",
        audioToSpeak = "六岁以下儿童免票入园。"
    ),
    Exercise(
        id = "u48_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这些 都是 日常 常用 词",
        targetPinyin = "Zhèxiē dōushì rìcháng chángyòng cí",
        targetTranslation = "Semua ini adalah kosakata yang lazim digunakan sehari-hari.",
        sentenceWithBlank = "Semua ini adalah kosakata yang lazim digunakan sehari-hari. (arti 常用 = ________)",
        options = listOf("kebun binatang", "lazim digunakan", "panda raksasa", "hewan"),
        correctAnswer = "lazim digunakan",
        audioToSpeak = "这些都是日常常用词。"
    ),
    Exercise(
        id = "u48_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua ini adalah kosakata yang lazim digunakan sehari-hari.",
        targetHanzi = "这些 都是 日常 常用 词",
        targetPinyin = "Zhèxiē dōushì rìcháng chángyòng cí",
        wordChips = listOf("都是:dōushì", "词:cí", "常用:chángyòng", "日常:rìcháng", "这些:Zhèxiē"),
        correctAnswer = "这些,都是,日常,常用,词",
        illustrationRes = 0,
        audioToSpeak = "这些都是日常常用词。"
    ),
    Exercise(
        id = "u48_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak di bawah enam tahun gratis tiket masuk taman.",
        targetHanzi = "六岁 以下 儿童 免票 入园",
        targetPinyin = "Liùsuì yǐxià értóng miǎnpiào rùyuán",
        wordChips = listOf("儿童:értóng", "六岁:Liùsuì", "入园:rùyuán", "免票:miǎnpiào", "以下:yǐxià"),
        correctAnswer = "六岁,以下,儿童,免票,入园",
        audioToSpeak = "六岁以下儿童免票入园。"
    )
)

val bab48Stage7Part2Exercises = listOf(
    Exercise(
        id = "u48_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常用",
        targetPinyin = "chángyòng",
        targetTranslation = "lazim digunakan",
        correctAnswer = "lazim digunakan",
        audioToSpeak = "常用",
        pictureOptions = listOf(
            PictureOption("u48_s7_p2_p1_1", "lazim digunakan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u48_s7_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u48_s7_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u48_s7_p2_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u48_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以下",
        targetPinyin = "yǐxià",
        targetTranslation = "di bawah / kurang dari",
        correctAnswer = "di bawah / kurang dari",
        audioToSpeak = "以下",
        pictureOptions = listOf(
            PictureOption("u48_s7_p2_p2_1", "di bawah / kurang dari", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u48_s7_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u48_s7_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u48_s7_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u48_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s7_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u48_s7_p2_q3_pc1_opt2", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s7_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u48_s7_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u48_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s7_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u48_s7_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u48_s7_p2_q3_pc2_opt3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u48_s7_p2_q3_pc2_opt4", "kebun binatang", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u48_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s7_p2_q3_1", "常用", "chángyòng", "lazim digunakan"),
            MatchPairItem("u48_s7_p2_q3_2", "以下", "yǐxià", "di bawah / kurang dari"),
            MatchPairItem("u48_s7_p2_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s7_p2_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lazim digunakan",
        sentenceWithBlank = "常用 (________)",
        targetHanzi = "常用",
        targetPinyin = "chángyòng",
        correctAnswer = "changyong",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "y", "o", "e", "i", "u", "b", "d"),
        audioToSpeak = "常用"
    ),
    Exercise(
        id = "u48_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di bawah / kurang dari",
        sentenceWithBlank = "以下 (________)",
        targetHanzi = "以下",
        targetPinyin = "yǐxià",
        correctAnswer = "yixia",
        keyboardKeys = listOf("y", "i", "x", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以下"
    ),
    Exercise(
        id = "u48_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "野外露营 时请务必 随身携带 常用急救 药品和 手电筒",
        targetPinyin = "Yěwàilùyíng shíqǐngwùbì suíshēnxiédài chángyòngjíjiù yàopǐnhé shǒudiàntǒng",
        targetTranslation = "Saat berkemah di alam wajib membawa obat P3K umum dan senter.",
        options = listOf(
            "Saat berkemah di alam wajib membawa obat P3K umum dan senter.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berkemah di alam wajib membawa obat P3K umum dan senter.",
        audioToSpeak = "野外露营时请务必随身携带常用急救药品和手电筒。"
    ),
    Exercise(
        id = "u48_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天夜间 山区气温将 降至零度 以下请 注意防寒 保暖",
        targetPinyin = "Jīntiānyèjiān shānqūqìwēnjiāng jiàngzhìlíngdù yǐxiàqǐng zhùyìfánghán bǎonuǎn",
        targetTranslation = "Malam ini suhu pegunungan turun di bawah nol derajat, harap jaga kehangatan.",
        options = listOf(
            "Malam ini suhu pegunungan turun di bawah nol derajat, harap jaga kehangatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam ini suhu pegunungan turun di bawah nol derajat, harap jaga kehangatan.",
        audioToSpeak = "今天夜间山区气温将降至零度以下请注意防寒保暖。"
    ),
    Exercise(
        id = "u48_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "野外露营 时请务必 随身携带 常用急救 药品和 手电筒",
        targetPinyin = "Yěwàilùyíng shíqǐngwùbì suíshēnxiédài chángyòngjíjiù yàopǐnhé shǒudiàntǒng",
        targetTranslation = "Saat berkemah di alam wajib membawa obat P3K umum dan senter.",
        sentenceWithBlank = "Saat berkemah di alam wajib membawa obat P3K umum dan senter. (arti 常用 = ________)",
        options = listOf("panda raksasa", "kebun binatang", "lazim digunakan", "hewan"),
        correctAnswer = "lazim digunakan",
        audioToSpeak = "野外露营时请务必随身携带常用急救药品和手电筒。"
    ),
    Exercise(
        id = "u48_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berkemah di alam wajib membawa obat P3K umum dan senter.",
        targetHanzi = "野外露营 时请务必 随身携带 常用急救 药品和 手电筒",
        targetPinyin = "Yěwàilùyíng shíqǐngwùbì suíshēnxiédài chángyòngjíjiù yàopǐnhé shǒudiàntǒng",
        wordChips = listOf("手电筒:shǒudiàntǒng", "野外露营:Yěwàilùyíng", "药品和:yàopǐnhé", "常用急救:chángyòngjíjiù", "随身携带:suíshēnxiédài", "时请务必:shíqǐngwùbì"),
        correctAnswer = "野外露营,时请务必,随身携带,常用急救,药品和,手电筒",
        illustrationRes = 0,
        audioToSpeak = "野外露营时请务必随身携带常用急救药品和手电筒。"
    ),
    Exercise(
        id = "u48_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Malam ini suhu pegunungan turun di bawah nol derajat, harap jaga kehangatan.",
        targetHanzi = "今天夜间 山区气温将 降至零度 以下请 注意防寒 保暖",
        targetPinyin = "Jīntiānyèjiān shānqūqìwēnjiāng jiàngzhìlíngdù yǐxiàqǐng zhùyìfánghán bǎonuǎn",
        wordChips = listOf("降至零度:jiàngzhìlíngdù", "今天夜间:Jīntiānyèjiān", "保暖:bǎonuǎn", "注意防寒:zhùyìfánghán", "山区气温将:shānqūqìwēnjiāng", "以下请:yǐxiàqǐng"),
        correctAnswer = "今天夜间,山区气温将,降至零度,以下请,注意防寒,保暖",
        audioToSpeak = "今天夜间山区气温将降至零度以下请注意防寒保暖。"
    )
)
