package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 54 - Stage 3: Hampir, Pasti & Sebaiknya
 * Kosakata: 几乎 (jīhū), 一定 (yídìng), 最好 (zuìhǎo)
 */

val bab54Stage3Part1Exercises = listOf(
    Exercise(
        id = "u54_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我几乎每天都喝绿茶",
        targetPinyin = "Wǒ jīhū měitiān dōuhē lǜchá",
        targetTranslation = "Saya hampir setiap hari minum teh hijau.",
        dialogueSpeakerText = "下雨天路滑最好慢点开车",
        dialogueSpeakerPinyin = "Xiàyǔtiān lùhuá zuìhǎo màndiǎn kāichē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("几乎:jīhū", "我:Wǒ", "都喝:dōuhē", "绿茶:lǜchá", "每天:měitiān"),
        correctAnswer = "我,几乎,每天,都喝,绿茶",
        audioToSpeak = "我几乎每天都喝绿茶。"
    ),
    Exercise(
        id = "u54_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下雨天路滑最好慢点开车",
        targetPinyin = "Xiàyǔtiān lùhuá zuìhǎo màndiǎn kāichē",
        targetTranslation = "Hari hujan jalan licin, sebaiknya menyetir lebih pelan.",
        dialogueSpeakerText = "我几乎每天都喝绿茶",
        dialogueSpeakerPinyin = "Wǒ jīhū měitiān dōuhē lǜchá",
        dialogueBlankIsFirst = false,
        wordChips = listOf("最好:zuìhǎo", "下雨天:Xiàyǔtiān", "慢点:màndiǎn", "路滑:lùhuá", "开车:kāichē"),
        correctAnswer = "下雨天,路滑,最好,慢点,开车",
        audioToSpeak = "下雨天路滑最好慢点开车。"
    ),
    Exercise(
        id = "u54_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我几乎每天都喝绿茶",
        targetPinyin = "Wǒ jīhū měitiān dōuhē lǜchá",
        targetTranslation = "Saya hampir setiap hari minum teh hijau.",
        sentenceWithBlank = "____ 几乎 每天 都喝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "绿茶:lǜchá", "几乎:jīhū", "都喝:dōuhē"),
        correctAnswer = "我,绿茶",
        audioToSpeak = "我几乎每天都喝绿茶。"
    ),
    Exercise(
        id = "u54_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下雨天路滑最好慢点开车",
        targetPinyin = "Xiàyǔtiān lùhuá zuìhǎo màndiǎn kāichē",
        targetTranslation = "Hari hujan jalan licin, sebaiknya menyetir lebih pelan.",
        sentenceWithBlank = "____ 路滑 最好 慢点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下雨天:Xiàyǔtiān", "开车:kāichē", "最好:zuìhǎo", "慢点:màndiǎn"),
        correctAnswer = "下雨天,开车",
        audioToSpeak = "下雨天路滑最好慢点开车。"
    ),
    Exercise(
        id = "u54_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "几乎",
        targetPinyin = "jīhū",
        targetTranslation = "hampir / nyaris",
        correctAnswer = "hampir / nyaris",
        audioToSpeak = "几乎",
        pictureOptions = listOf(
            PictureOption("u54_s3_p1_p1_1", "hampir / nyaris", "", R.drawable.art_num_digits, true),
            PictureOption("u54_s3_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u54_s3_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u54_s3_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u54_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一定",
        targetPinyin = "yídìng",
        targetTranslation = "pasti / tentu",
        correctAnswer = "pasti / tentu",
        audioToSpeak = "一定",
        pictureOptions = listOf(
            PictureOption("u54_s3_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u54_s3_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u54_s3_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u54_s3_p1_p2_1", "pasti / tentu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u54_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s3_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u54_s3_p1_q3_pc1_opt3", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s3_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u54_s3_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u54_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s3_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u54_s3_p1_q3_pc2_opt1", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s3_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u54_s3_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u54_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s3_p1_q3_1", "几乎", "jīhū", "hampir / nyaris"),
            MatchPairItem("u54_s3_p1_q3_2", "一定", "yídìng", "pasti / tentu"),
            MatchPairItem("u54_s3_p1_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s3_p1_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hampir / nyaris",
        sentenceWithBlank = "几乎 (________)",
        targetHanzi = "几乎",
        targetPinyin = "jīhū",
        correctAnswer = "jihu",
        keyboardKeys = listOf("j", "i", "h", "u", "a", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "几乎"
    ),
    Exercise(
        id = "u54_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti / tentu",
        sentenceWithBlank = "一定 (________)",
        targetHanzi = "一定",
        targetPinyin = "yídìng",
        correctAnswer = "yiding",
        keyboardKeys = listOf("y", "i", "d", "n", "g", "a", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "一定"
    ),
    Exercise(
        id = "u54_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 几乎 每天 都喝 绿茶",
        targetPinyin = "Wǒ jīhū měitiān dōuhē lǜchá",
        targetTranslation = "Saya hampir setiap hari minum teh hijau.",
        options = listOf(
            "Saya hampir setiap hari minum teh hijau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya hampir setiap hari minum teh hijau.",
        audioToSpeak = "我几乎每天都喝绿茶。"
    ),
    Exercise(
        id = "u54_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雨天 路滑 最好 慢点 开车",
        targetPinyin = "Xiàyǔtiān lùhuá zuìhǎo màndiǎn kāichē",
        targetTranslation = "Hari hujan jalan licin, sebaiknya menyetir lebih pelan.",
        options = listOf(
            "Hari hujan jalan licin, sebaiknya menyetir lebih pelan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari hujan jalan licin, sebaiknya menyetir lebih pelan.",
        audioToSpeak = "下雨天路滑最好慢点开车。"
    ),
    Exercise(
        id = "u54_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 几乎 每天 都喝 绿茶",
        targetPinyin = "Wǒ jīhū měitiān dōuhē lǜchá",
        targetTranslation = "Saya hampir setiap hari minum teh hijau.",
        sentenceWithBlank = "Saya ________ setiap hari minum teh hijau.",
        options = listOf("harus", "sepatutnya", "seharusnya", "hampir"),
        correctAnswer = "hampir",
        audioToSpeak = "我几乎每天都喝绿茶。"
    ),
    Exercise(
        id = "u54_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya hampir setiap hari minum teh hijau.",
        targetHanzi = "我 几乎 每天 都喝 绿茶",
        targetPinyin = "Wǒ jīhū měitiān dōuhē lǜchá",
        wordChips = listOf("几乎:jīhū", "我:Wǒ", "都喝:dōuhē", "绿茶:lǜchá", "每天:měitiān"),
        correctAnswer = "我,几乎,每天,都喝,绿茶",
        illustrationRes = 0,
        audioToSpeak = "我几乎每天都喝绿茶。"
    ),
    Exercise(
        id = "u54_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari hujan jalan licin, sebaiknya menyetir lebih pelan.",
        targetHanzi = "下雨天 路滑 最好 慢点 开车",
        targetPinyin = "Xiàyǔtiān lùhuá zuìhǎo màndiǎn kāichē",
        wordChips = listOf("最好:zuìhǎo", "下雨天:Xiàyǔtiān", "慢点:màndiǎn", "路滑:lùhuá", "开车:kāichē"),
        correctAnswer = "下雨天,路滑,最好,慢点,开车",
        audioToSpeak = "下雨天路滑最好慢点开车。"
    )
)

val bab54Stage3Part2Exercises = listOf(
    Exercise(
        id = "u54_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一定",
        targetPinyin = "yídìng",
        targetTranslation = "pasti / tentu",
        correctAnswer = "pasti / tentu",
        audioToSpeak = "一定",
        pictureOptions = listOf(
            PictureOption("u54_s3_p2_p1_1", "pasti / tentu", "", R.drawable.art_num_digits, true),
            PictureOption("u54_s3_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u54_s3_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u54_s3_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u54_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最好",
        targetPinyin = "zuìhǎo",
        targetTranslation = "sebaiknya",
        correctAnswer = "sebaiknya",
        audioToSpeak = "最好",
        pictureOptions = listOf(
            PictureOption("u54_s3_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u54_s3_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u54_s3_p2_p2_1", "sebaiknya", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u54_s3_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u54_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s3_p2_q3_pc1_opt2", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s3_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u54_s3_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u54_s3_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u54_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s3_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u54_s3_p2_q3_pc2_opt3", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s3_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u54_s3_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u54_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s3_p2_q3_1", "一定", "yídìng", "pasti / tentu"),
            MatchPairItem("u54_s3_p2_q3_2", "最好", "zuìhǎo", "sebaiknya"),
            MatchPairItem("u54_s3_p2_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s3_p2_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti / tentu",
        sentenceWithBlank = "一定 (________)",
        targetHanzi = "一定",
        targetPinyin = "yídìng",
        correctAnswer = "yiding",
        keyboardKeys = listOf("y", "i", "d", "n", "g", "a", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "一定"
    ),
    Exercise(
        id = "u54_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebaiknya",
        sentenceWithBlank = "最好 (________)",
        targetHanzi = "最好",
        targetPinyin = "zuìhǎo",
        correctAnswer = "zuihao",
        keyboardKeys = listOf("z", "u", "i", "h", "a", "o", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "最好"
    ),
    Exercise(
        id = "u54_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要用心 准备明天的 面试你 一定能够 发挥出 最佳水平",
        targetPinyin = "Zhǐyàoyòngxīn zhǔnbèimíngtiānde miànshìnǐ yídìngnénggòu fāhuīchū zuìjiāshuǐpíng",
        targetTranslation = "Asalkan disiapkan sungguh-sungguh, wawancara besok kamu pasti bisa tampil maksimal.",
        options = listOf(
            "Asalkan disiapkan sungguh-sungguh, wawancara besok kamu pasti bisa tampil maksimal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asalkan disiapkan sungguh-sungguh, wawancara besok kamu pasti bisa tampil maksimal.",
        audioToSpeak = "只要用心准备明天的面试你一定能够发挥出最佳水平。"
    ),
    Exercise(
        id = "u54_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 降温了 出门最好 带件防风 外套以防 晚上变冷",
        targetPinyin = "Zuìjìn jiàngwēnle chūménzuìhǎo dàijiànfángfēng wàitàoyǐfáng wǎnshangbiànlěng",
        targetTranslation = "Belakangan suhu turun, keluar sebaiknya bawa jaket anti-angin jaga-jaga malam dingin.",
        options = listOf(
            "Belakangan suhu turun, keluar sebaiknya bawa jaket anti-angin jaga-jaga malam dingin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belakangan suhu turun, keluar sebaiknya bawa jaket anti-angin jaga-jaga malam dingin.",
        audioToSpeak = "最近降温了出门最好带件防风外套以防晚上变冷。"
    ),
    Exercise(
        id = "u54_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只要用心 准备明天的 面试你 一定能够 发挥出 最佳水平",
        targetPinyin = "Zhǐyàoyòngxīn zhǔnbèimíngtiānde miànshìnǐ yídìngnénggòu fāhuīchū zuìjiāshuǐpíng",
        targetTranslation = "Asalkan disiapkan sungguh-sungguh, wawancara besok kamu pasti bisa tampil maksimal.",
        sentenceWithBlank = "Asalkan disiapkan sungguh-sungguh, wawancara besok kamu ________ bisa tampil maksimal.",
        options = listOf("harus", "sepatutnya", "pasti", "seharusnya"),
        correctAnswer = "pasti",
        audioToSpeak = "只要用心准备明天的面试你一定能够发挥出最佳水平。"
    ),
    Exercise(
        id = "u54_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asalkan disiapkan sungguh-sungguh, wawancara besok kamu pasti bisa tampil maksimal.",
        targetHanzi = "只要用心 准备明天的 面试你 一定能够 发挥出 最佳水平",
        targetPinyin = "Zhǐyàoyòngxīn zhǔnbèimíngtiānde miànshìnǐ yídìngnénggòu fāhuīchū zuìjiāshuǐpíng",
        wordChips = listOf("发挥出:fāhuīchū", "面试你:miànshìnǐ", "一定能够:yídìngnénggòu", "最佳水平:zuìjiāshuǐpíng", "准备明天的:zhǔnbèimíngtiānde", "只要用心:Zhǐyàoyòngxīn"),
        correctAnswer = "只要用心,准备明天的,面试你,一定能够,发挥出,最佳水平",
        illustrationRes = 0,
        audioToSpeak = "只要用心准备明天的面试你一定能够发挥出最佳水平。"
    ),
    Exercise(
        id = "u54_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Belakangan suhu turun, keluar sebaiknya bawa jaket anti-angin jaga-jaga malam dingin.",
        targetHanzi = "最近 降温了 出门最好 带件防风 外套以防 晚上变冷",
        targetPinyin = "Zuìjìn jiàngwēnle chūménzuìhǎo dàijiànfángfēng wàitàoyǐfáng wǎnshangbiànlěng",
        wordChips = listOf("出门最好:chūménzuìhǎo", "带件防风:dàijiànfángfēng", "降温了:jiàngwēnle", "晚上变冷:wǎnshangbiànlěng", "最近:Zuìjìn", "外套以防:wàitàoyǐfáng"),
        correctAnswer = "最近,降温了,出门最好,带件防风,外套以防,晚上变冷",
        audioToSpeak = "最近降温了出门最好带件防风外套以防晚上变冷。"
    )
)
