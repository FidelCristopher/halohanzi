package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab40Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (数学 -> matematika)
    Exercise(
        id = "u40_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数学",
        targetPinyin = "shùxué",
        targetTranslation = "matematika",
        correctAnswer = "matematika",
        audioToSpeak = "数学",
        pictureOptions = listOf(
            PictureOption("u40_s5_p1_opt1", "matematika", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u40_s5_p1_opt2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u40_s5_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s5_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Soal matematika sulit ini akhirnya selesai.)
    Exercise(
        id = "u40_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal matematika yang rumit ini akhirnya berhasil dipecahkan.",
        targetHanzi = "这 道 数学 难题 终于 解决 了 。",
        targetPinyin = "Zhè dào shùxué nántí zhōngyú jiějué le .",
        wordChips = listOf("这:zhè", "道:dào", "数学:shùxué", "难题:nántí", "终于:zhōngyú", "解决:jiějué", "了:le", "。:."),
        correctAnswer = "这,道,数学,难题,终于,解决,了,。",
        audioToSpeak = "经过大家热烈讨论，这道数学难题终于被攻克了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Soal Sulit & Matematika)
    Exercise(
        id = "u40_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p1_m1", "难题", "nántí", "soal sulit / rumit"),
            MatchPairItem("u40_s5_p1_m2", "数学", "shùxué", "matematika"),
            MatchPairItem("u40_s5_p1_m3", "解决", "jiějué", "memecahkan"),
            MatchPairItem("u40_s5_p1_m4", "满分", "mǎnfēn", "nilai sempurna")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (soal sulit -> nántí)
    Exercise(
        id = "u40_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "soal sulit",
        sentenceWithBlank = "难题 (________)",
        targetHanzi = "难题",
        targetPinyin = "nántí",
        correctAnswer = "nanti",
        keyboardKeys = listOf("n", "a", "t", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "难题"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia di ujian matematika meraih nilai sempurna.",
        targetHanzi = "他 在 数学 考试 拿到 了 满分 。",
        targetPinyin = "Tā zài shùxué kǎoshì nádào le mǎnfēn .",
        wordChips = listOf("他:tā", "在:zài", "数学:shùxué", "考试:kǎoshì", "拿到:nádào", "了:le", "满分:mǎnfēn", "。:."),
        correctAnswer = "他,在,数学,考试,拿到,了,满分,。",
        illustrationRes = 0,
        audioToSpeak = "他在数学考试中凭借严谨的逻辑拿到了满分。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 数学 能 锻炼 我们 的 思维 。",
        targetPinyin = "Xuéxí shùxué néng duànliàn wǒmen de sīwéi .",
        targetTranslation = "Belajar matematika melatih pola pikir kita.",
        correctAnswer = "Xuéxí shùxué néng duànliàn wǒmen de sīwéi .\n学习 数学 能 锻炼 我们 的 思维 。",
        options = listOf(
            "Xuéxí shùxué néng duànliàn wǒmen de sīwéi .\n学习 数学 能 锻炼 我们 的 思维 。",
            "Xuéxí yǔyán néng kāikuò wǒmen de shìyě .\n学习 语言 能 开阔 我们 的 视野 。",
            "Liànxí huìhuà néng táoyě wǒmen de qíngcāo .\n练习 绘画 能 陶冶 我们 的 情操 。"
        ),
        audioToSpeak = "学习数学能锻炼我们的思维。"
    ),

    // 7. Soal 7: Pilihan Gambar (难题 -> soal sulit)
    Exercise(
        id = "u40_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难题",
        targetPinyin = "nántí",
        targetTranslation = "soal sulit",
        correctAnswer = "soal sulit",
        audioToSpeak = "难题",
        pictureOptions = listOf(
            PictureOption("u40_s5_p1_opt7_1", "soal sulit", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u40_s5_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s5_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s5_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (matematika -> shùxué)
    Exercise(
        id = "u40_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "matematika",
        sentenceWithBlank = "数学 (________)",
        targetHanzi = "数学",
        targetPinyin = "shùxué",
        correctAnswer = "shuxue",
        keyboardKeys = listOf("s", "h", "u", "x", "e", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "数学"
    ),

    // 9. Soal 9: Susun Kalimat (Saat bertemu soal sulit jangan menyerah.)
    Exercise(
        id = "u40_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika menemui soal sulit jangan pernah menyerah.",
        targetHanzi = "遇到 难题 时候 千万 别 放弃 。",
        targetPinyin = "Yùdào nántí shíhou qiānwàn bié fàngqì .",
        wordChips = listOf("遇到:yùdào", "难题:nántí", "时候:shíhou", "千万:qiānwàn", "别:bié", "放弃:fàngqì", "。:."),
        correctAnswer = "遇到,难题,时候,千万,别,放弃,。",
        audioToSpeak = "遇到难题时候千万别放弃。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Soal & Matematika)
    Exercise(
        id = "u40_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p1_m10_1", "难题", "nántí", "soal sulit"),
            MatchPairItem("u40_s5_p1_m10_2", "数学", "shùxué", "matematika"),
            MatchPairItem("u40_s5_p1_m3", "思维", "sīwéi", "pola pikir"),
            MatchPairItem("u40_s5_p1_m4", "放弃", "fàngqì", "menyerah")
        )
    )
)

val bab40Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (放学 -> pulang sekolah)
    Exercise(
        id = "u40_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放学",
        targetPinyin = "fàngxué",
        targetTranslation = "pulang sekolah",
        correctAnswer = "pulang sekolah",
        audioToSpeak = "放学",
        pictureOptions = listOf(
            PictureOption("u40_s5_p2_opt1", "pulang sekolah", "", R.drawable.ic_edu_finish_class, true),
            PictureOption("u40_s5_p2_opt2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u40_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u40_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Asalkan tekun bisa raih prestasi baik.)
    Exercise(
        id = "u40_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan tekun berusaha, bisa meraih prestasi yang baik.",
        targetHanzi = "只要 努力 ， 就 能 取得 好 成绩 。",
        targetPinyin = "Zhǐyào nǔlì , jiù néng qǔdé hǎo chéngjì .",
        wordChips = listOf("只要:zhǐyào", "努力:nǔlì", "，:,", "就:jiù", "能:néng", "取得:qǔdé", "好:hǎo", "成绩:chéngjì", "。:."),
        correctAnswer = "只要,努力,，,就,能,取得,好,成绩,。",
        audioToSpeak = "只要平时肯努力付出，期末就一定能取得好成绩。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Nilai & Pulang Sekolah)
    Exercise(
        id = "u40_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p2_m1", "成绩", "chéngjì", "nilai prestasi"),
            MatchPairItem("u40_s5_p2_m2", "放学", "fàngxué", "pulang sekolah"),
            MatchPairItem("u40_s5_p2_m3", "广播", "guǎngbō", "siaran radio"),
            MatchPairItem("u40_s5_p2_m4", "期末", "qīmò", "akhir semester")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (nilai prestasi -> chéngjì)
    Exercise(
        id = "u40_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nilai prestasi",
        sentenceWithBlank = "成绩 (________)",
        targetHanzi = "成绩",
        targetPinyin = "chéngjì",
        correctAnswer = "chengji",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "j", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "成绩"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore pulang sekolah, radio berbunyi musik.",
        targetHanzi = "下午 放学 后 ， 广播 响 起 音乐 。",
        targetPinyin = "Xiàwǔ fàngxué hòu , guǎngbō xiǎng qǐ yīnyuè .",
        wordChips = listOf("下午:xiàwǔ", "放学:fàngxué", "后:hòu", "，:,", "广播:guǎngbō", "响:xiǎng", "起:qǐ", "音乐:yīnyuè", "。:."),
        correctAnswer = "下午,放学,后,，,广播,响,起,音乐,。",
        illustrationRes = 0,
        audioToSpeak = "下午四点半放学后，校园广播响起了轻快的音乐。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 这个 学期 的 考试 成绩 很 好 。",
        targetPinyin = "Tā zhège xuéqī de kǎoshì chéngjì hěn hǎo .",
        targetTranslation = "Prestasi ujian dia semester ini sangat baik.",
        correctAnswer = "Tā zhège xuéqī de kǎoshì chéngjì hěn hǎo .\n他 这个 学期 的 考试 成绩 很 好 。",
        options = listOf(
            "Tā zhège xuéqī de kǎoshì chéngjì hěn hǎo .\n他 这个 学期 的 考试 成绩 很 好 。",
            "Tā nàge xuénián de zōnghé biǎoxiàn hěn bàng .\n他 那个 学年 的 综合 表现 很 棒 。",
            "Dàjiā zhège jìdù de yèwù zhǐbiāo hěn gāo .\n大家 这个 季度 的 业务 指标 很 高 。"
        ),
        audioToSpeak = "他这个学期的考试成绩很好。"
    ),

    // 7. Soal 7: Pilihan Gambar (成绩 -> nilai prestasi ujian)
    Exercise(
        id = "u40_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成绩",
        targetPinyin = "chéngjì",
        targetTranslation = "nilai prestasi",
        correctAnswer = "nilai prestasi",
        audioToSpeak = "成绩",
        pictureOptions = listOf(
            PictureOption("u40_s5_p2_opt7_1", "nilai prestasi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u40_s5_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pulang sekolah -> fàngxué)
    Exercise(
        id = "u40_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang sekolah",
        sentenceWithBlank = "放学 (________)",
        targetHanzi = "放学",
        targetPinyin = "fàngxué",
        correctAnswer = "fangxue",
        keyboardKeys = listOf("f", "a", "n", "g", "x", "u", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "放学"
    ),

    // 9. Soal 9: Susun Kalimat (Setelah pulang sekolah murid olahraga.)
    Exercise(
        id = "u40_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah pulang sekolah para murid bersama pergi olahraga.",
        targetHanzi = "放学 之后 同学 们 一起 去 运动 。",
        targetPinyin = "Fàngxué zhīhòu tóngxué men yìqǐ qù yùndòng .",
        wordChips = listOf("放学:fàngxué", "之后:zhīhòu", "同学:tóngxué", "们:men", "一起:yìqǐ", "去:qù", "运动:yùndòng", "。:."),
        correctAnswer = "放学,之后,同学,们,一起,去,运动,。",
        audioToSpeak = "放学之后同学们一起去运动。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Akademik Bab 40)
    Exercise(
        id = "u40_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p2_m10_1", "班级", "bānjí", "kelas"),
            MatchPairItem("u40_s5_p2_m10_2", "课本", "kèběn", "buku paket"),
            MatchPairItem("u40_s5_p2_m3", "数学", "shùxué", "matematika"),
            MatchPairItem("u40_s5_p2_m4", "放学", "fàngxué", "pulang sekolah")
        )
    )
)
