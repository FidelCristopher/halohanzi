package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 261 - Stage 2: Mengenang, Merindukan & Berkhayal
 * Kosakata: 怀念 (huáiniàn), 思念 (sīniàn), 幻想 (huànxiǎng)
 */

val bab261Stage2Part1Exercises = listOf(
    Exercise(
        id = "u261_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "毕业多年我依然十分怀念大学时光",
        targetPinyin = "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng",
        targetTranslation = "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.",
        dialogueSpeakerText = "每到中秋节游子格外思念远方的家人",
        dialogueSpeakerPinyin = "Měidào Zhōngqiūjié yóuzǐ géwài sīniàn yuǎnfāngde jiārén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("十分:shífēn", "时光:shíguāng", "毕业:Bìyè", "多年:duōnián", "我:wǒ", "大学:dàxué", "怀念:huáiniàn", "依然:yīrán"),
        correctAnswer = "毕业,多年,我,依然,十分,怀念,大学,时光",
        audioToSpeak = "毕业多年我依然十分怀念大学时光。"
    ),
    Exercise(
        id = "u261_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每到中秋节游子格外思念远方的家人",
        targetPinyin = "Měidào Zhōngqiūjié yóuzǐ géwài sīniàn yuǎnfāngde jiārén",
        targetTranslation = "Setiap Festival Pertengahan Musim Gugur, perantau sangat merindukan keluarga.",
        dialogueSpeakerText = "毕业多年我依然十分怀念大学时光",
        dialogueSpeakerPinyin = "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("中秋节:Zhōngqiūjié", "家人:jiārén", "每到:Měidào", "游子:yóuzǐ", "格外:géwài", "远方的:yuǎnfāngde", "思念:sīniàn"),
        correctAnswer = "每到,中秋节,游子,格外,思念,远方的,家人",
        audioToSpeak = "每到中秋节游子格外思念远方的家人。"
    ),
    Exercise(
        id = "u261_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "毕业多年我依然十分怀念大学时光",
        targetPinyin = "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng",
        targetTranslation = "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.",
        sentenceWithBlank = "____ 多年 我 依然 十分 怀念 大学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("毕业:Bìyè", "时光:shíguāng", "十分:shífēn", "多年:duōnián"),
        correctAnswer = "毕业,时光",
        audioToSpeak = "毕业多年我依然十分怀念大学时光。"
    ),
    Exercise(
        id = "u261_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每到中秋节游子格外思念远方的家人",
        targetPinyin = "Měidào Zhōngqiūjié yóuzǐ géwài sīniàn yuǎnfāngde jiārén",
        targetTranslation = "Setiap Festival Pertengahan Musim Gugur, perantau sangat merindukan keluarga.",
        sentenceWithBlank = "____ 中秋节 游子 格外 思念 远方的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每到:Měidào", "家人:jiārén", "中秋节:Zhōngqiūjié", "游子:yóuzǐ"),
        correctAnswer = "每到,家人",
        audioToSpeak = "每到中秋节游子格外思念远方的家人。"
    ),
    Exercise(
        id = "u261_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怀念",
        targetPinyin = "huáiniàn",
        targetTranslation = "mengenang dengan rindu",
        correctAnswer = "mengenang dengan rindu",
        audioToSpeak = "怀念",
        pictureOptions = listOf(
            PictureOption("u261_s2_p1_p1_1", "mengenang dengan rindu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u261_s2_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u261_s2_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u261_s2_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u261_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思念",
        targetPinyin = "sīniàn",
        targetTranslation = "merindukan",
        correctAnswer = "merindukan",
        audioToSpeak = "思念",
        pictureOptions = listOf(
            PictureOption("u261_s2_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u261_s2_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u261_s2_p1_p2_1", "merindukan", "", R.drawable.art_action_think, true),
            PictureOption("u261_s2_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u261_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s2_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u261_s2_p1_q3_pc1_opt2", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s2_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u261_s2_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u261_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s2_p1_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u261_s2_p1_q3_pc2_opt1", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s2_p1_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u261_s2_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u261_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s2_p1_q3_1", "怀念", "huáiniàn", "mengenang dengan rindu"),
            MatchPairItem("u261_s2_p1_q3_2", "思念", "sīniàn", "merindukan"),
            MatchPairItem("u261_s2_p1_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s2_p1_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenang dengan rindu",
        sentenceWithBlank = "怀念 (________)",
        targetHanzi = "怀念",
        targetPinyin = "huáiniàn",
        correctAnswer = "huainian",
        keyboardKeys = listOf("h", "u", "a", "i", "n", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "怀念"
    ),
    Exercise(
        id = "u261_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merindukan",
        sentenceWithBlank = "思念 (________)",
        targetHanzi = "思念",
        targetPinyin = "sīniàn",
        correctAnswer = "sinian",
        keyboardKeys = listOf("s", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "思念"
    ),
    Exercise(
        id = "u261_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "毕业 多年 我 依然 十分 怀念 大学 时光",
        targetPinyin = "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng",
        targetTranslation = "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.",
        options = listOf(
            "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.",
        audioToSpeak = "毕业多年我依然十分怀念大学时光。"
    ),
    Exercise(
        id = "u261_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每到 中秋节 游子 格外 思念 远方的 家人",
        targetPinyin = "Měidào Zhōngqiūjié yóuzǐ géwài sīniàn yuǎnfāngde jiārén",
        targetTranslation = "Setiap Festival Pertengahan Musim Gugur, perantau sangat merindukan keluarga.",
        options = listOf(
            "Setiap Festival Pertengahan Musim Gugur, perantau sangat merindukan keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap Festival Pertengahan Musim Gugur, perantau sangat merindukan keluarga.",
        audioToSpeak = "每到中秋节游子格外思念远方的家人。"
    ),
    Exercise(
        id = "u261_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "毕业 多年 我 依然 十分 怀念 大学 时光",
        targetPinyin = "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng",
        targetTranslation = "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.",
        sentenceWithBlank = "Arti dari 「怀念」 adalah ________.",
        options = listOf("konsep", "mengenang dengan rindu", "membayangkan", "alur pemikiran"),
        correctAnswer = "mengenang dengan rindu",
        audioToSpeak = "毕业多年我依然十分怀念大学时光。"
    ),
    Exercise(
        id = "u261_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.",
        targetHanzi = "毕业 多年 我 依然 十分 怀念 大学 时光",
        targetPinyin = "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng",
        wordChips = listOf("十分:shífēn", "时光:shíguāng", "毕业:Bìyè", "多年:duōnián", "我:wǒ", "大学:dàxué", "怀念:huáiniàn", "依然:yīrán"),
        correctAnswer = "毕业,多年,我,依然,十分,怀念,大学,时光",
        illustrationRes = 0,
        audioToSpeak = "毕业多年我依然十分怀念大学时光。"
    ),
    Exercise(
        id = "u261_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap Festival Pertengahan Musim Gugur, perantau sangat merindukan keluarga.",
        targetHanzi = "每到 中秋节 游子 格外 思念 远方的 家人",
        targetPinyin = "Měidào Zhōngqiūjié yóuzǐ géwài sīniàn yuǎnfāngde jiārén",
        wordChips = listOf("中秋节:Zhōngqiūjié", "家人:jiārén", "每到:Měidào", "游子:yóuzǐ", "格外:géwài", "远方的:yuǎnfāngde", "思念:sīniàn"),
        correctAnswer = "每到,中秋节,游子,格外,思念,远方的,家人",
        audioToSpeak = "每到中秋节游子格外思念远方的家人。"
    )
)

val bab261Stage2Part2Exercises = listOf(
    Exercise(
        id = "u261_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思念",
        targetPinyin = "sīniàn",
        targetTranslation = "merindukan",
        correctAnswer = "merindukan",
        audioToSpeak = "思念",
        pictureOptions = listOf(
            PictureOption("u261_s2_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u261_s2_p2_p1_1", "merindukan", "", R.drawable.art_action_think, true),
            PictureOption("u261_s2_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u261_s2_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u261_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幻想",
        targetPinyin = "huànxiǎng",
        targetTranslation = "berkhayal / fantasi",
        correctAnswer = "berkhayal / fantasi",
        audioToSpeak = "幻想",
        pictureOptions = listOf(
            PictureOption("u261_s2_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u261_s2_p2_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u261_s2_p2_p2_1", "berkhayal / fantasi", "", R.drawable.art_action_think, true),
            PictureOption("u261_s2_p2_p2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u261_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s2_p2_q3_pc1_opt2", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s2_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u261_s2_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u261_s2_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u261_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s2_p2_q3_pc2_opt3", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s2_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u261_s2_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u261_s2_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u261_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s2_p2_q3_1", "思念", "sīniàn", "merindukan"),
            MatchPairItem("u261_s2_p2_q3_2", "幻想", "huànxiǎng", "berkhayal / fantasi"),
            MatchPairItem("u261_s2_p2_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s2_p2_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merindukan",
        sentenceWithBlank = "思念 (________)",
        targetHanzi = "思念",
        targetPinyin = "sīniàn",
        correctAnswer = "sinian",
        keyboardKeys = listOf("s", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "思念"
    ),
    Exercise(
        id = "u261_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkhayal / fantasi",
        sentenceWithBlank = "幻想 (________)",
        targetHanzi = "幻想",
        targetPinyin = "huànxiǎng",
        correctAnswer = "huanxiang",
        keyboardKeys = listOf("h", "u", "a", "n", "x", "i", "g", "e", "o", "b", "d", "j"),
        audioToSpeak = "幻想"
    ),
    Exercise(
        id = "u261_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小时候 我 常常 幻想 自己 能在 天上 飞",
        targetPinyin = "Xiǎoshíhou wǒ chángcháng huànxiǎng zìjǐ néngzài tiānshàng fēi",
        targetTranslation = "Waktu kecil saya sering berkhayal bisa terbang di langit.",
        options = listOf(
            "Waktu kecil saya sering berkhayal bisa terbang di langit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu kecil saya sering berkhayal bisa terbang di langit.",
        audioToSpeak = "小时候我常常幻想自己能在天上飞。"
    ),
    Exercise(
        id = "u261_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "给 父母 打个 电话 表达 一下 思念 之情",
        targetPinyin = "Gěi fùmǔ dǎgè diànhuà biǎodá yíxià sīniàn zhīqíng",
        targetTranslation = "Teleponlah orang tua untuk mengungkapkan rasa rindu.",
        options = listOf(
            "Teleponlah orang tua untuk mengungkapkan rasa rindu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teleponlah orang tua untuk mengungkapkan rasa rindu.",
        audioToSpeak = "给父母打个电话表达一下思念之情。"
    ),
    Exercise(
        id = "u261_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小时候 我 常常 幻想 自己 能在 天上 飞",
        targetPinyin = "Xiǎoshíhou wǒ chángcháng huànxiǎng zìjǐ néngzài tiānshàng fēi",
        targetTranslation = "Waktu kecil saya sering berkhayal bisa terbang di langit.",
        sentenceWithBlank = "Arti dari 「思念」 adalah ________.",
        options = listOf("membayangkan", "merindukan", "alur pemikiran", "konsep"),
        correctAnswer = "merindukan",
        audioToSpeak = "小时候我常常幻想自己能在天上飞。"
    ),
    Exercise(
        id = "u261_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktu kecil saya sering berkhayal bisa terbang di langit.",
        targetHanzi = "小时候 我 常常 幻想 自己 能在 天上 飞",
        targetPinyin = "Xiǎoshíhou wǒ chángcháng huànxiǎng zìjǐ néngzài tiānshàng fēi",
        wordChips = listOf("自己:zìjǐ", "幻想:huànxiǎng", "天上:tiānshàng", "飞:fēi", "我:wǒ", "小时候:Xiǎoshíhou", "能在:néngzài", "常常:chángcháng"),
        correctAnswer = "小时候,我,常常,幻想,自己,能在,天上,飞",
        illustrationRes = 0,
        audioToSpeak = "小时候我常常幻想自己能在天上飞。"
    ),
    Exercise(
        id = "u261_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teleponlah orang tua untuk mengungkapkan rasa rindu.",
        targetHanzi = "给 父母 打个 电话 表达 一下 思念 之情",
        targetPinyin = "Gěi fùmǔ dǎgè diànhuà biǎodá yíxià sīniàn zhīqíng",
        wordChips = listOf("表达:biǎodá", "一下:yíxià", "之情:zhīqíng", "父母:fùmǔ", "思念:sīniàn", "给:Gěi", "电话:diànhuà", "打个:dǎgè"),
        correctAnswer = "给,父母,打个,电话,表达,一下,思念,之情",
        audioToSpeak = "给父母打个电话表达一下思念之情。"
    )
)
