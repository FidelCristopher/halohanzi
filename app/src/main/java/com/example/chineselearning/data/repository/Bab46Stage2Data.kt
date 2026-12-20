package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab46Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (网球 -> tenis lapangan)
    Exercise(
        id = "u46_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网球",
        targetPinyin = "wǎngqiú",
        targetTranslation = "tenis lapangan",
        correctAnswer = "tenis lapangan",
        audioToSpeak = "网球",
        pictureOptions = listOf(
            PictureOption("u46_s2_p1_opt1", "tenis lapangan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s2_p1_opt2", "bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u46_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Main tenis melatih stamina tubuh.)
    Exercise(
        id = "u46_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Main tenis dapat melatih stamina tubuh dengan efektif.",
        targetHanzi = "打 网球 能 有效 锻炼 身体 体能 。",
        targetPinyin = "Dǎ wǎngqiú néng yǒuxiào duànliàn shēntǐ tǐnéng .",
        wordChips = listOf("打:Dǎ", "网球:wǎngqiú", "能:néng", "有效:yǒuxiào", "锻炼:duànliàn", "身体:shēntǐ", "体能:tǐnéng", "。:."),
        correctAnswer = "打,网球,能,有效,锻炼,身体,体能,。",
        audioToSpeak = "打网球不仅考验眼手协调，而且能有效锻炼体能。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tenis & Bulu Tangkis)
    Exercise(
        id = "u46_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p1_m1", "网球", "wǎngqiú", "tenis lapangan"),
            MatchPairItem("u46_s2_p1_m2", "羽毛球", "yǔmáoqiú", "bulu tangkis"),
            MatchPairItem("u46_s2_p1_m3", "室内", "shìnèi", "dalam ruangan"),
            MatchPairItem("u46_s2_p1_m4", "场馆", "chǎngguǎn", "gedung fasilitas")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tenis -> wǎngqiú)
    Exercise(
        id = "u46_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenis lapangan",
        sentenceWithBlank = "网球 (________)",
        targetHanzi = "网球",
        targetPinyin = "wǎngqiú",
        correctAnswer = "wangqiu",
        keyboardKeys = listOf("w", "a", "n", "g", "q", "i", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "网球"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan dia sering main bulu tangkis dengan rekan.",
        targetHanzi = "周末 他 常 和 同事 打 羽毛球 。",
        targetPinyin = "Zhōumò tā cháng hé tóngshì dǎ yǔmáoqiú .",
        wordChips = listOf("周末:Zhōumò", "他:tā", "常:cháng", "和:hé", "同事:tóngshì", "打:dǎ", "羽毛球:yǔmáoqiú", "。:."),
        correctAnswer = "周末,他,常,和,同事,打,羽毛球,。",
        illustrationRes = 0,
        audioToSpeak = "周末他经常和同事相约在室内场馆打羽毛球。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 喜欢 打 网球 还是 羽毛球 ？",
        targetPinyin = "Nǐ xǐhuan dǎ wǎngqiú háishi yǔmáoqiú ?",
        targetTranslation = "Kamu suka main tenis atau bulu tangkis?",
        correctAnswer = "Nǐ xǐhuan dǎ wǎngqiú háishi yǔmáoqiú ?\n你 喜欢 打 网球 还是 羽毛球 ？",
        options = listOf(
            "Nǐ xǐhuan dǎ wǎngqiú háishi yǔmáoqiú ?\n你 喜欢 打 网球 还是 羽毛球 ？",
            "Tā xǐhuan tī zúqiú háishi lánqiú ?\n他 喜欢 踢 足球 还是 篮球 ？",
            "Nǐ àihào yóu shuǐ háishi pǎobù ?\n你 爱好 游 水 还是 跑步 ？"
        ),
        audioToSpeak = "你喜欢打网球还是羽毛球？"
    ),

    // 7. Soal 7: Pilihan Gambar (羽毛球 -> bulu tangkis)
    Exercise(
        id = "u46_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羽毛球",
        targetPinyin = "yǔmáoqiú",
        targetTranslation = "bulu tangkis",
        correctAnswer = "bulu tangkis",
        audioToSpeak = "羽毛球",
        pictureOptions = listOf(
            PictureOption("u46_s2_p1_opt7_1", "bulu tangkis", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s2_p1_opt7_2", "tenis", "", R.drawable.art_sport_soccer, false),
            PictureOption("u46_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (bulu tangkis -> yǔmáoqiú)
    Exercise(
        id = "u46_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulu tangkis",
        sentenceWithBlank = "羽毛球 (________)",
        targetHanzi = "羽毛球",
        targetPinyin = "yǔmáoqiú",
        correctAnswer = "yumaoqiu",
        keyboardKeys = listOf("y", "u", "m", "a", "o", "q", "i", "e", "b", "d", "g", "h"),
        audioToSpeak = "羽毛球"
    ),

    // 9. Soal 9: Susun Kalimat (Raket bulu tangkis baru ini sangat ringan.)
    Exercise(
        id = "u46_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Raket bulu tangkis baru ini sangat ringan.",
        targetHanzi = "这 副 新 羽毛球 拍 很 轻便 。",
        targetPinyin = "Zhè fù xīn yǔmáoqiú pāi hěn qīngbiàn .",
        wordChips = listOf("这:Zhè", "副:fù", "新:xīn", "羽毛球:yǔmáoqiú", "拍:pāi", "很:hěn", "轻便:qīngbiàn", "。:."),
        correctAnswer = "这,副,新,羽毛球,拍,很,轻便,。",
        audioToSpeak = "这副新羽毛球拍很轻便。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tenis & Badminton)
    Exercise(
        id = "u46_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p1_m10_1", "网球", "wǎngqiú", "tenis"),
            MatchPairItem("u46_s2_p1_m10_2", "羽毛球", "yǔmáoqiú", "bulu tangkis"),
            MatchPairItem("u46_s2_p1_m3", "轻便", "qīngbiàn", "ringan praktis"),
            MatchPairItem("u46_s2_p1_m4", "喜欢", "xǐhuan", "menyukai")
        )
    )
)

val bab46Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (锻炼 -> berolahraga)
    Exercise(
        id = "u46_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锻炼",
        targetPinyin = "duànliàn",
        targetTranslation = "berolahraga",
        correctAnswer = "berolahraga",
        audioToSpeak = "锻炼",
        pictureOptions = listOf(
            PictureOption("u46_s2_p2_opt1", "berolahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s2_p2_opt2", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u46_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pagi lari adalah cara baik menempa tubuh.)
    Exercise(
        id = "u46_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi hari lari adalah cara baik menempa tubuh.",
        targetHanzi = "早晨 跑步 是 锻炼 身体 的 好 办法 。",
        targetPinyin = "Zǎochen pǎobù shì duànliàn shēntǐ de hǎo bànfǎ .",
        wordChips = listOf("早晨:Zǎochen", "跑步:pǎobù", "是:shì", "锻炼:duànliàn", "身体:shēntǐ", "的:de", "好:hǎo", "办法:bànfǎ", "。:."),
        correctAnswer = "早晨,跑步,是,锻炼,身体,的,好,办法,。",
        audioToSpeak = "每天清晨坚持跑步半小时是锻炼身体的绝佳方法。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menempa & Olahraga)
    Exercise(
        id = "u46_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p2_m1", "锻炼", "duànliàn", "berolahraga / menempa"),
            MatchPairItem("u46_s2_p2_m2", "体育", "tǐyù", "olahraga / penjaskes"),
            MatchPairItem("u46_s2_p2_m3", "活动", "huódòng", "kegiatan"),
            MatchPairItem("u46_s2_p2_m4", "健康", "jiànkāng", "sehat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berolahraga -> duànliàn)
    Exercise(
        id = "u46_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berolahraga / menempa tubuh",
        sentenceWithBlank = "锻炼 (________)",
        targetHanzi = "锻炼",
        targetPinyin = "duànliàn",
        correctAnswer = "duanlian",
        keyboardKeys = listOf("d", "u", "a", "n", "l", "i", "e", "o", "b", "g", "h", "j"),
        audioToSpeak = "锻炼"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah sangat mementingkan kegiatan olahraga.",
        targetHanzi = "学校 非常 重视 开展 校园 体育 活动 。",
        targetPinyin = "Xuéxiào fēicháng zhòngshì kāizhǎn xiàoyuán tǐyù huódòng .",
        wordChips = listOf("学校:Xuéxiào", "非常:fēicháng", "重视:zhòngshì", "开展:kāizhǎn", "校园:xiàoyuán", "体育:tǐyù", "活动:huódòng", "。:."),
        correctAnswer = "学校,非常,重视,开展,校园,体育,活动,。",
        illustrationRes = 0,
        audioToSpeak = "这所大学非常重视开展丰富多彩的校园体育活动。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 傍晚 我们 在 操场 锻炼 身体 。",
        targetPinyin = "Měitiān bàngwǎn wǒmen zài cāochǎng duànliàn shēntǐ .",
        targetTranslation = "Tiap petang kami berolahraga di lapangan.",
        correctAnswer = "Měitiān bàngwǎn wǒmen zài cāochǎng duànliàn shēntǐ .\n每天 傍晚 我们 在 操场 锻炼 身体 。",
        options = listOf(
            "Měitiān bàngwǎn wǒmen zài cāochǎng duànliàn shēntǐ .\n每天 傍晚 我们 在 操场 锻炼 身体 。",
            "Měitiān qīngchén wǒmen zài huāyuán hūxī xīnxiān .\n每天 清晨 我们 在 花园 呼吸 新鲜 。",
            "Měigè zhōumò wǒmen zài chǎngguǎn jìnxíng xùnliàn .\n每个 周末 我们 在 场馆 进行 训练 。"
        ),
        audioToSpeak = "每天傍晚我们在操场锻炼身体。"
    ),

    // 7. Soal 7: Pilihan Gambar (体育 -> olahraga jasmani)
    Exercise(
        id = "u46_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体育",
        targetPinyin = "tǐyù",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "体育",
        pictureOptions = listOf(
            PictureOption("u46_s2_p2_opt7_1", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s2_p2_opt7_2", "renang", "", R.drawable.art_sport_swim, false),
            PictureOption("u46_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (olahraga -> tǐyù)
    Exercise(
        id = "u46_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "olahraga",
        sentenceWithBlank = "体育 (________)",
        targetHanzi = "体育",
        targetPinyin = "tǐyù",
        correctAnswer = "tiyu",
        keyboardKeys = listOf("t", "i", "y", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "体育"
    ),

    // 9. Soal 9: Susun Kalimat (Guru olahraga mengajari kami menendang bola.)
    Exercise(
        id = "u46_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru olahraga mengajar kami menendang bola yang benar.",
        targetHanzi = "体育 老师 教 我们 正确 踢 足球 。",
        targetPinyin = "Tǐyù lǎoshī jiāo wǒmen zhèngquè tī zúqiú .",
        wordChips = listOf("体育:Tǐyù", "老师:lǎoshī", "教:jiāo", "我们:wǒmen", "正确:zhèngquè", "踢:tī", "足球:zúqiú", "。:."),
        correctAnswer = "体育,老师,教,我们,正确,踢,足球,。",
        audioToSpeak = "体育老师教我们正确踢足球。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Olahraga & Bugar)
    Exercise(
        id = "u46_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p2_m10_1", "锻炼", "duànliàn", "berolahraga"),
            MatchPairItem("u46_s2_p2_m10_2", "体育", "tǐyù", "olahraga"),
            MatchPairItem("u46_s2_p2_m3", "重视", "zhòngshì", "mementingkan"),
            MatchPairItem("u46_s2_p2_m4", "操场", "cāochǎng", "lapangan")
        )
    )
)
