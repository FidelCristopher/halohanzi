package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab52Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (发展 -> berkembang / kemajuan)
    Exercise(
        id = "u52_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发展",
        targetPinyin = "fāzhǎn",
        targetTranslation = "kemajuan",
        correctAnswer = "kemajuan",
        audioToSpeak = "发展",
        pictureOptions = listOf(
            PictureOption("u52_s4_p1_opt1", "kemajuan", "", R.drawable.ic_work_office_building, true),
            PictureOption("u52_s4_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Industri teknologi menyambut kemajuan pesat.)
    Exercise(
        id = "u52_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Industri teknologi mutakhir menyambut kemajuan pesat.",
        targetHanzi = "高新 科技 产业 迎来 了 快速 发展 。",
        targetPinyin = "Gāoxīn kējì chǎnyè yínglái le kuàisù fāzhǎn .",
        wordChips = listOf("高新:Gāoxīn", "科技:kējì", "产业:chǎnyè", "迎来:yínglái", "了:le", "快速:kuàisù", "发展:fāzhǎn", "。:."),
        correctAnswer = "高新,科技,产业,迎来,了,快速,发展,。",
        audioToSpeak = "近十年来中国的高新技术产业迎来了日新月异的高速发展。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemajuan & Metode)
    Exercise(
        id = "u52_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p1_m1", "发展", "fāzhǎn", "kemajuan pesat"),
            MatchPairItem("u52_s4_p1_m2", "方法", "fāngfǎ", "metode kerja"),
            MatchPairItem("u52_s4_p1_m3", "产业", "chǎnyè", "industri sektor"),
            MatchPairItem("u52_s4_p1_m4", "效率", "xiàolǜ", "efisiensi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berkembang -> fāzhǎn)
    Exercise(
        id = "u52_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemajuan / berkembang",
        sentenceWithBlank = "发展 (________)",
        targetHanzi = "发展",
        targetPinyin = "fāzhǎn",
        correctAnswer = "fazhan",
        keyboardKeys = listOf("f", "a", "z", "h", "n", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "发展"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kuasai cara ilmiah bisa dongkrak efisiensi belajar.",
        targetHanzi = "掌握 科学 方法 能够 提高 学习 效率 。",
        targetPinyin = "Zhǎngwò kēxué fāngfǎ nénggòu tígāo xuéxí xiàolǜ .",
        wordChips = listOf("掌握:Zhǎngwò", "科学:kēxué", "方法:fāngfǎ", "能够:nénggòu", "提高:tígāo", "学习:xuéxí", "效率:xiàolǜ", "。:."),
        correctAnswer = "掌握,科学,方法,能够,提高,学习,效率,。",
        illustrationRes = 0,
        audioToSpeak = "掌握了科学高效的学习方法能够达到事半功倍的效果。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 近年 取得 了 飞速 发展 。",
        targetPinyin = "Zhèzuò chéngshì jìnnián qǔdé le fēisù fāzhǎn .",
        targetTranslation = "Kota ini raih kemajuan kilat beberapa tahun ini.",
        correctAnswer = "Zhèzuò chéngshì jìnnián qǔdé le fēisù fāzhǎn .\n这座 城市 近年 取得 了 飞速 发展 。",
        options = listOf(
            "Zhèzuò chéngshì jìnnián qǔdé le fēisù fāzhǎn .\n这座 城市 近年 取得 了 飞速 发展 。",
            "Nàfāng xiāngyì jìnqī chéngxiàn chū zhǎnxīn miànmào .\n那方 乡邑 近期 呈现 出 崭新 面貌 。",
            "Zhèchù kǒu’àn dāngnián yínglái le jùdà biànqiān .\n这处 口岸 当年 迎来 了 巨大 变迁 。"
        ),
        audioToSpeak = "这座城市近年取得了飞速发展。"
    ),

    // 7. Soal 7: Pilihan Gambar (方法 -> metode kerja)
    Exercise(
        id = "u52_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方法",
        targetPinyin = "fāngfǎ",
        targetTranslation = "metode",
        correctAnswer = "metode",
        audioToSpeak = "方法",
        pictureOptions = listOf(
            PictureOption("u52_s4_p1_opt7_1", "metode", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s4_p1_opt7_2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u52_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (metode -> fāngfǎ)
    Exercise(
        id = "u52_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "metode / cara kerja",
        sentenceWithBlank = "方法 (________)",
        targetHanzi = "方法",
        targetPinyin = "fāngfǎ",
        correctAnswer = "fangfa",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "方法"
    ),

    // 9. Soal 9: Susun Kalimat (Cari cara benar adalah kunci atasi masalah.)
    Exercise(
        id = "u52_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mencari metode yang tepat adalah kunci menyelesaikan masalah.",
        targetHanzi = "寻找 正确 方法 是 解决 问题 的 关键 。",
        targetPinyin = "Xúnzhǎo zhèngquè fāngfǎ shì jiějué wèntí de guānjiàn .",
        wordChips = listOf("寻找:Xúnzhǎo", "正确:zhèngquè", "方法:fāngfǎ", "是:shì", "解决:jiějué", "问题:wèntí", "的:de", "关键:guānjiàn", "。:."),
        correctAnswer = "寻找,正确,方法,是,解决,问题,的,关键,。",
        audioToSpeak = "寻找正确方法是解决问题的关键。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kemajuan & Metode)
    Exercise(
        id = "u52_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p1_m10_1", "发展", "fāzhǎn", "kemajuan"),
            MatchPairItem("u52_s4_p1_m10_2", "方法", "fāngfǎ", "metode"),
            MatchPairItem("u52_s4_p1_m3", "解决", "jiějué", "mengatasi"),
            MatchPairItem("u52_s4_p1_m4", "关键", "guānjiàn", "kunci pokok")
        )
    )
)

val bab52Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (简单 -> sederhana ringkas)
    Exercise(
        id = "u52_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简单",
        targetPinyin = "jiǎndān",
        targetTranslation = "sederhana",
        correctAnswer = "sederhana",
        audioToSpeak = "简单",
        pictureOptions = listOf(
            PictureOption("u52_s4_p2_opt1", "sederhana", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u52_s4_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u52_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Panel mesin ini sangat sederhana dioperasikan.)
    Exercise(
        id = "u52_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panel operasi mesin ini sangat sederhana dan praktis.",
        targetHanzi = "这 台 机器 操作 面板 非常 简单 。",
        targetPinyin = "Zhè tái jīqì cāozuò miànbǎn fēicháng jiǎndān .",
        wordChips = listOf("这:Zhè", "台:tái", "机器:jīqì", "操作:cāozuò", "面板:miànbǎn", "非常:fēicháng", "简单:jiǎndān", "。:."),
        correctAnswer = "这,台,机器,操作,面板,非常,简单,。",
        audioToSpeak = "这台新家用洗碗机的操作面板非常直观简单明了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sederhana & Mudah)
    Exercise(
        id = "u52_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p2_m1", "简单", "jiǎndān", "sederhana / ringkas"),
            MatchPairItem("u52_s4_p2_m2", "容易", "róngyì", "mudah / gampang"),
            MatchPairItem("u52_s4_p2_m3_1", "变质", "biànzhì", "rusak basi"),
            MatchPairItem("u52_s4_p2_m4", "面板", "miànbǎn", "panel mesin")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sederhana -> jiǎndān)
    Exercise(
        id = "u52_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sederhana",
        sentenceWithBlank = "简单 (________)",
        targetHanzi = "简单",
        targetPinyin = "jiǎndān",
        correctAnswer = "jiandan",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "e", "o", "u", "b", "g", "h", "l"),
        audioToSpeak = "简单"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim lembab roti amat mudah basi rusak.",
        targetHanzi = "潮湿 季节 ， 面包 极 容易 变质 。",
        targetPinyin = "Cháoshī jìjié , miànbāo jí róngyì biànzhì .",
        wordChips = listOf("潮湿:Cháoshī", "季节:jìjié", "，:,", "面包:miànbāo", "极:jí", "容易:róngyì", "变质:biànzhì", "。:."),
        correctAnswer = "潮湿,季节,，,面包,极,容易,变质,。",
        illustrationRes = 0,
        audioToSpeak = "在温暖湿润的梅雨季节，放在橱柜里的面包很容易发霉变质。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 试卷 相对 简单 ， 容易 做完 。",
        targetPinyin = "Zhè cì shìjuàn xiāngduì jiǎndān , róngyì zuòwán .",
        targetTranslation = "Kertas ujian kali ini relatif ringkas, mudah tuntas.",
        correctAnswer = "Zhè cì shìjuàn xiāngduì jiǎndān , róngyì zuòwán .\n这 次 试卷 相对 简单 ， 容易 做完 。",
        options = listOf(
            "Zhè cì shìjuàn xiāngduì jiǎndān , róngyì zuòwán .\n这 次 试卷 相对 简单 ， 容易 做完 。",
            "Gāi tào kǎotí géwài qiǎnxiǎn , biànyú zuòdá .\n该 套 考题 格外 浅显 ， 便于 作答 。",
            "Běn cì cèyàn jíqí jiǎnmíng , biànjié yuèjuàn .\n本 次 测验 极其 简明 ， 便捷 阅卷 。"
        ),
        audioToSpeak = "这次试卷相对简单，容易做完。"
    ),

    // 7. Soal 7: Pilihan Gambar (容易 -> mudah gampang)
    Exercise(
        id = "u52_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "容易",
        targetPinyin = "róngyì",
        targetTranslation = "mudah",
        correctAnswer = "mudah",
        audioToSpeak = "容易",
        pictureOptions = listOf(
            PictureOption("u52_s4_p2_opt7_1", "mudah", "", R.drawable.ic_comm_happy, true),
            PictureOption("u52_s4_p2_opt7_2", "sedih", "", R.drawable.art_body_face, false),
            PictureOption("u52_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u52_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mudah -> róngyì)
    Exercise(
        id = "u52_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mudah / gampang",
        sentenceWithBlank = "容易 (________)",
        targetHanzi = "容易",
        targetPinyin = "róngyì",
        correctAnswer = "rongyi",
        keyboardKeys = listOf("r", "o", "n", "g", "y", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "容易"
    ),

    // 9. Soal 9: Susun Kalimat (Mengucap janji mudah, bertahan baru sulit.)
    Exercise(
        id = "u52_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memberi janji sangatlah mudah, gigih menepati baru sukar.",
        targetHanzi = "做出 承诺 很 容易 ， 坚持 却 难 。",
        targetPinyin = "Zuòchū chéngnuò hěn róngyì , jiānchí què nán .",
        wordChips = listOf("做出:Zuòchū", "承诺:chéngnuò", "很:hěn", "容易:róngyì", "，:,", "坚持:jiānchí", "却:què", "难:nán", "。:."),
        correctAnswer = "做出,承诺,很,容易,，,坚持,却,难,。",
        audioToSpeak = "做出承诺很容易，坚持却难。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sederhana & Mudah)
    Exercise(
        id = "u52_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p2_m10_1", "简单", "jiǎndān", "sederhana"),
            MatchPairItem("u52_s4_p2_m10_2", "容易", "róngyì", "gampang mudah"),
            MatchPairItem("u52_s4_p2_m3", "承诺", "chéngnuò", "janji ikrar"),
            MatchPairItem("u52_s4_p2_m4", "试卷", "shìjuàn", "lembar ujian")
        )
    )
)
