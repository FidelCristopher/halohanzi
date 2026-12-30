package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 50 - Stage 5: Lusa, Dua Tahun Lagi & Tadi
 * Kosakata: 后天 (hòutiān), 后年 (hòunián), 刚才 (gāngcái)
 */

val bab50Stage5Part1Exercises = listOf(
    Exercise(
        id = "u50_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "后天上午有汉语考试",
        targetPinyin = "Hòutiān shàngwǔ yǒu Hànyǔ kǎoshì",
        targetTranslation = "Lusa pagi ada ujian bahasa Mandarin.",
        dialogueSpeakerText = "刚才有人给你打电话",
        dialogueSpeakerPinyin = "Gāngcái yǒurén gěi nǐ dǎdiànhuà",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上午:shàngwǔ", "有:yǒu", "汉语:Hànyǔ", "后天:Hòutiān", "考试:kǎoshì"),
        correctAnswer = "后天,上午,有,汉语,考试",
        audioToSpeak = "后天上午有汉语考试。"
    ),
    Exercise(
        id = "u50_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "刚才有人给你打电话",
        targetPinyin = "Gāngcái yǒurén gěi nǐ dǎdiànhuà",
        targetTranslation = "Tadi ada seseorang menelepon kamu.",
        dialogueSpeakerText = "后天上午有汉语考试",
        dialogueSpeakerPinyin = "Hòutiān shàngwǔ yǒu Hànyǔ kǎoshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有人:yǒurén", "给:gěi", "你:nǐ", "刚才:Gāngcái", "打电话:dǎdiànhuà"),
        correctAnswer = "刚才,有人,给,你,打电话",
        audioToSpeak = "刚才有人给你打电话。"
    ),
    Exercise(
        id = "u50_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "后天上午有汉语考试",
        targetPinyin = "Hòutiān shàngwǔ yǒu Hànyǔ kǎoshì",
        targetTranslation = "Lusa pagi ada ujian bahasa Mandarin.",
        sentenceWithBlank = "____ 上午 有 汉语 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("后天:Hòutiān", "考试:kǎoshì", "上午:shàngwǔ", "有:yǒu"),
        correctAnswer = "后天,考试",
        audioToSpeak = "后天上午有汉语考试。"
    ),
    Exercise(
        id = "u50_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "刚才有人给你打电话",
        targetPinyin = "Gāngcái yǒurén gěi nǐ dǎdiànhuà",
        targetTranslation = "Tadi ada seseorang menelepon kamu.",
        sentenceWithBlank = "____ 有人 给 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("刚才:Gāngcái", "打电话:dǎdiànhuà", "有人:yǒurén", "给:gěi"),
        correctAnswer = "刚才,打电话",
        audioToSpeak = "刚才有人给你打电话。"
    ),
    Exercise(
        id = "u50_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后天",
        targetPinyin = "hòutiān",
        targetTranslation = "lusa mendatang",
        correctAnswer = "lusa mendatang",
        audioToSpeak = "后天",
        pictureOptions = listOf(
            PictureOption("u50_s5_p1_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u50_s5_p1_p1_1", "lusa mendatang", "", R.drawable.art_cal_today, true),
            PictureOption("u50_s5_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u50_s5_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u50_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后年",
        targetPinyin = "hòunián",
        targetTranslation = "dua tahun lagi",
        correctAnswer = "dua tahun lagi",
        audioToSpeak = "后年",
        pictureOptions = listOf(
            PictureOption("u50_s5_p1_p2_1", "dua tahun lagi", "", R.drawable.art_num_digits, true),
            PictureOption("u50_s5_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u50_s5_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u50_s5_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u50_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s5_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u50_s5_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s5_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u50_s5_p1_q3_pc1_opt1", "dahulu / sebelum", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u50_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s5_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u50_s5_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u50_s5_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u50_s5_p1_q3_pc2_opt1", "setelah / kelak", "", R.drawable.art_pos_back, true)
        )
    ),
    Exercise(
        id = "u50_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s5_p1_q3_1", "后天", "hòutiān", "lusa mendatang"),
            MatchPairItem("u50_s5_p1_q3_2", "后年", "hòunián", "dua tahun lagi"),
            MatchPairItem("u50_s5_p1_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s5_p1_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lusa mendatang",
        sentenceWithBlank = "后天 (________)",
        targetHanzi = "后天",
        targetPinyin = "hòutiān",
        correctAnswer = "houtian",
        keyboardKeys = listOf("h", "o", "u", "t", "i", "a", "n", "e", "b", "d", "g", "j"),
        audioToSpeak = "后天"
    ),
    Exercise(
        id = "u50_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua tahun lagi",
        sentenceWithBlank = "后年 (________)",
        targetHanzi = "后年",
        targetPinyin = "hòunián",
        correctAnswer = "hounian",
        keyboardKeys = listOf("h", "o", "u", "n", "i", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "后年"
    ),
    Exercise(
        id = "u50_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "后天 上午 有 汉语 考试",
        targetPinyin = "Hòutiān shàngwǔ yǒu Hànyǔ kǎoshì",
        targetTranslation = "Lusa pagi ada ujian bahasa Mandarin.",
        options = listOf(
            "Lusa pagi ada ujian bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lusa pagi ada ujian bahasa Mandarin.",
        audioToSpeak = "后天上午有汉语考试。"
    ),
    Exercise(
        id = "u50_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 有人 给 你 打电话",
        targetPinyin = "Gāngcái yǒurén gěi nǐ dǎdiànhuà",
        targetTranslation = "Tadi ada seseorang menelepon kamu.",
        options = listOf(
            "Tadi ada seseorang menelepon kamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tadi ada seseorang menelepon kamu.",
        audioToSpeak = "刚才有人给你打电话。"
    ),
    Exercise(
        id = "u50_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "后天 上午 有 汉语 考试",
        targetPinyin = "Hòutiān shàngwǔ yǒu Hànyǔ kǎoshì",
        targetTranslation = "Lusa pagi ada ujian bahasa Mandarin.",
        sentenceWithBlank = "Arti dari 「后天」 adalah ________.",
        options = listOf("kemudian", "setelah", "lusa mendatang", "dahulu"),
        correctAnswer = "lusa mendatang",
        audioToSpeak = "后天上午有汉语考试。"
    ),
    Exercise(
        id = "u50_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lusa pagi ada ujian bahasa Mandarin.",
        targetHanzi = "后天 上午 有 汉语 考试",
        targetPinyin = "Hòutiān shàngwǔ yǒu Hànyǔ kǎoshì",
        wordChips = listOf("上午:shàngwǔ", "有:yǒu", "汉语:Hànyǔ", "后天:Hòutiān", "考试:kǎoshì"),
        correctAnswer = "后天,上午,有,汉语,考试",
        illustrationRes = 0,
        audioToSpeak = "后天上午有汉语考试。"
    ),
    Exercise(
        id = "u50_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tadi ada seseorang menelepon kamu.",
        targetHanzi = "刚才 有人 给 你 打电话",
        targetPinyin = "Gāngcái yǒurén gěi nǐ dǎdiànhuà",
        wordChips = listOf("有人:yǒurén", "给:gěi", "你:nǐ", "刚才:Gāngcái", "打电话:dǎdiànhuà"),
        correctAnswer = "刚才,有人,给,你,打电话",
        audioToSpeak = "刚才有人给你打电话。"
    )
)

val bab50Stage5Part2Exercises = listOf(
    Exercise(
        id = "u50_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后年",
        targetPinyin = "hòunián",
        targetTranslation = "dua tahun lagi",
        correctAnswer = "dua tahun lagi",
        audioToSpeak = "后年",
        pictureOptions = listOf(
            PictureOption("u50_s5_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u50_s5_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u50_s5_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u50_s5_p2_p1_1", "dua tahun lagi", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u50_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚才",
        targetPinyin = "gāngcái",
        targetTranslation = "baru saja / tadi",
        correctAnswer = "baru saja / tadi",
        audioToSpeak = "刚才",
        pictureOptions = listOf(
            PictureOption("u50_s5_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u50_s5_p2_p2_1", "baru saja / tadi", "", R.drawable.art_time_clock, true),
            PictureOption("u50_s5_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u50_s5_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u50_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s5_p2_q3_pc1_opt3", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s5_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u50_s5_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u50_s5_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u50_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s5_p2_q3_pc2_opt1", "setelah / kelak", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s5_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u50_s5_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u50_s5_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u50_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s5_p2_q3_1", "后年", "hòunián", "dua tahun lagi"),
            MatchPairItem("u50_s5_p2_q3_2", "刚才", "gāngcái", "baru saja / tadi"),
            MatchPairItem("u50_s5_p2_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s5_p2_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua tahun lagi",
        sentenceWithBlank = "后年 (________)",
        targetHanzi = "后年",
        targetPinyin = "hòunián",
        correctAnswer = "hounian",
        keyboardKeys = listOf("h", "o", "u", "n", "i", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "后年"
    ),
    Exercise(
        id = "u50_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja / tadi",
        sentenceWithBlank = "刚才 (________)",
        targetHanzi = "刚才",
        targetPinyin = "gāngcái",
        correctAnswer = "gangcai",
        keyboardKeys = listOf("g", "a", "n", "c", "i", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "刚才"
    ),
    Exercise(
        id = "u50_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐计划 后年 研究生 毕业后回 家乡创业 发展",
        targetPinyin = "Jiějiejìhuà hòunián yánjiūshēng bìyèhòuhuí jiāxiāngchuàngyè fāzhǎn",
        targetTranslation = "Kakak berencana dua tahun lagi setelah lulus S2 pulang kampung membangun usaha.",
        options = listOf(
            "Kakak berencana dua tahun lagi setelah lulus S2 pulang kampung membangun usaha.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak berencana dua tahun lagi setelah lulus S2 pulang kampung membangun usaha.",
        audioToSpeak = "姐姐计划后年研究生毕业后回家乡创业发展。"
    ),
    Exercise(
        id = "u50_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才老师 布置的 作业你 记下来了吗 能借我 看看吗",
        targetPinyin = "Gāngcáilǎoshī bùzhìde zuòyènǐ jìxiàláilema néngjièwǒ kànkanma",
        targetTranslation = "PR yang tadi diberikan guru sudah kamu catat? Boleh saya lihat sebentar?",
        options = listOf(
            "PR yang tadi diberikan guru sudah kamu catat? Boleh saya lihat sebentar?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "PR yang tadi diberikan guru sudah kamu catat? Boleh saya lihat sebentar?",
        audioToSpeak = "刚才老师布置的作业你记下来了吗能借我看看吗。"
    ),
    Exercise(
        id = "u50_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐计划 后年 研究生 毕业后回 家乡创业 发展",
        targetPinyin = "Jiějiejìhuà hòunián yánjiūshēng bìyèhòuhuí jiāxiāngchuàngyè fāzhǎn",
        targetTranslation = "Kakak berencana dua tahun lagi setelah lulus S2 pulang kampung membangun usaha.",
        sentenceWithBlank = "Kakak berencana ________ setelah lulus S2 pulang kampung membangun usaha.",
        options = listOf("kemudian", "dahulu", "dua tahun lagi", "setelah"),
        correctAnswer = "dua tahun lagi",
        audioToSpeak = "姐姐计划后年研究生毕业后回家乡创业发展。"
    ),
    Exercise(
        id = "u50_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak berencana dua tahun lagi setelah lulus S2 pulang kampung membangun usaha.",
        targetHanzi = "姐姐计划 后年 研究生 毕业后回 家乡创业 发展",
        targetPinyin = "Jiějiejìhuà hòunián yánjiūshēng bìyèhòuhuí jiāxiāngchuàngyè fāzhǎn",
        wordChips = listOf("研究生:yánjiūshēng", "发展:fāzhǎn", "毕业后回:bìyèhòuhuí", "后年:hòunián", "家乡创业:jiāxiāngchuàngyè", "姐姐计划:Jiějiejìhuà"),
        correctAnswer = "姐姐计划,后年,研究生,毕业后回,家乡创业,发展",
        illustrationRes = 0,
        audioToSpeak = "姐姐计划后年研究生毕业后回家乡创业发展。"
    ),
    Exercise(
        id = "u50_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "PR yang tadi diberikan guru sudah kamu catat? Boleh saya lihat sebentar?",
        targetHanzi = "刚才老师 布置的 作业你 记下来了吗 能借我 看看吗",
        targetPinyin = "Gāngcáilǎoshī bùzhìde zuòyènǐ jìxiàláilema néngjièwǒ kànkanma",
        wordChips = listOf("布置的:bùzhìde", "看看吗:kànkanma", "能借我:néngjièwǒ", "记下来了吗:jìxiàláilema", "刚才老师:Gāngcáilǎoshī", "作业你:zuòyènǐ"),
        correctAnswer = "刚才老师,布置的,作业你,记下来了吗,能借我,看看吗",
        audioToSpeak = "刚才老师布置的作业你记下来了吗能借我看看吗。"
    )
)
