package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab50Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (最近 -> baru-baru ini)
    Exercise(
        id = "u50_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最近",
        targetPinyin = "zuìjìn",
        targetTranslation = "baru-baru ini",
        correctAnswer = "baru-baru ini",
        audioToSpeak = "最近",
        pictureOptions = listOf(
            PictureOption("u50_s2_p1_opt1", "baru-baru ini", "", R.drawable.art_cal_today, true),
            PictureOption("u50_s2_p1_opt2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u50_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Akhir-akhir ini dia sibuk siapkan ujian.)
    Exercise(
        id = "u50_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir-akhir ini dia sibuk mempersiapkan ujian akhir semester.",
        targetHanzi = "最近 他 忙 于 准备 期末 考试 。",
        targetPinyin = "Zuìjìn tā máng yú zhǔnbèi qīmò kǎoshì .",
        wordChips = listOf("最近:Zuìjìn", "他:tā", "忙:máng", "于:yú", "准备:zhǔnbèi", "期末:qīmò", "考试:kǎoshì", "。:."),
        correctAnswer = "最近,他,忙,于,准备,期末,考试,。",
        audioToSpeak = "最近这段时间他忙于备战考研，每天都在图书馆自习。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kekinian & Sejarah)
    Exercise(
        id = "u50_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p1_m1", "最近", "zuìjìn", "akhir-akhir ini"),
            MatchPairItem("u50_s2_p1_m2", "历史", "lìshǐ", "sejarah peradaban"),
            MatchPairItem("u50_s2_p1_m3", "长城", "chángchéng", "tembok besar"),
            MatchPairItem("u50_s2_p1_m4", "见证", "jiànzhèng", "menyaksikan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (akhir-akhir ini -> zuìjìn)
    Exercise(
        id = "u50_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir-akhir ini",
        sentenceWithBlank = "最近 (________)",
        targetHanzi = "最近",
        targetPinyin = "zuìjìn",
        correctAnswer = "zuijin",
        keyboardKeys = listOf("z", "u", "i", "j", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "最近"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tembok Besar menjadi saksi ribuan tahun sejarah.",
        targetHanzi = "长城 见证 了 数 千年 悠久 历史 。",
        targetPinyin = "Chángchéng jiànzhèng le shù qiānnián yōujiǔ lìshǐ .",
        wordChips = listOf("长城:Chángchéng", "见证:jiànzhèng", "了:le", "数:shù", "千年:qiānnián", "悠久:yōujiǔ", "历史:lìshǐ", "。:."),
        correctAnswer = "长城,见证,了,数,千年,悠久,历史,。",
        illustrationRes = 0,
        audioToSpeak = "长城是一座见证了中华民族数千年灿烂文明的古老历史丰碑。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 书 记录 了 古代 历史 发展 。",
        targetPinyin = "Zhè běn shū jìlù le gǔdài lìshǐ fāzhǎn .",
        targetTranslation = "Buku ini mencatat perkembangan sejarah zaman kuno.",
        correctAnswer = "Zhè běn shū jìlù le gǔdài lìshǐ fāzhǎn .\n这 本 书 记录 了 古代 历史 发展 。",
        options = listOf(
            "Zhè běn shū jìlù le gǔdài lìshǐ fāzhǎn .\n这 本 书 记录 了 古代 历史 发展 。",
            "Nà bù jù zhǎnxiàn le jìndài gémìng zhēngchéng .\n那 部 剧 展现 了 近代 革命 征程 。",
            "Nà fèn zhì jìzǎi le jiāxiāng biànqiān suìyuè .\n那 份 志 记载 了 家乡 变迁 岁月 。"
        ),
        audioToSpeak = "这本书记录了古代历史发展。"
    ),

    // 7. Soal 7: Pilihan Gambar (历史 -> sejarah)
    Exercise(
        id = "u50_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "历史",
        targetPinyin = "lìshǐ",
        targetTranslation = "sejarah",
        correctAnswer = "sejarah",
        audioToSpeak = "历史",
        pictureOptions = listOf(
            PictureOption("u50_s2_p1_opt7_1", "sejarah", "", R.drawable.ic_story_book_open, true),
            PictureOption("u50_s2_p1_opt7_2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u50_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u50_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sejarah -> lìshǐ)
    Exercise(
        id = "u50_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejarah",
        sentenceWithBlank = "历史 (________)",
        targetHanzi = "历史",
        targetPinyin = "lìshǐ",
        correctAnswer = "lishi",
        keyboardKeys = listOf("l", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "历史"
    ),

    // 9. Soal 9: Susun Kalimat (Bagaimana kabarmu akhir-akhir ini?)
    Exercise(
        id = "u50_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kesehatanmu baik akhir-akhir ini, kerja lancar?",
        targetHanzi = "你 最近 身体 好 吗 ， 工作 顺利 吗 ？",
        targetPinyin = "Nǐ zuìjìn shēntǐ hǎo ma , gōngzuò shùnlì ma ?",
        wordChips = listOf("你:Nǐ", "最近:zuìjìn", "身体:shēntǐ", "好:hǎo", "吗:ma", "，:,", "工作:gōngzuò", "顺利:shùnlì", "吗:ma", "？:?"),
        correctAnswer = "你,最近,身体,好,吗,，,工作,顺利,吗,？",
        audioToSpeak = "你最近身体好吗，工作顺利吗？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Akhir-akhir ini & Sejarah)
    Exercise(
        id = "u50_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p1_m10_1", "最近", "zuìjìn", "baru-baru ini"),
            MatchPairItem("u50_s2_p1_m10_2", "历史", "lìshǐ", "sejarah"),
            MatchPairItem("u50_s2_p1_m3", "顺利", "shùnlì", "lancar sukses"),
            MatchPairItem("u50_s2_p1_m4", "发展", "fāzhǎn", "perkembangan")
        )
    )
)

val bab50Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (新年 -> tahun baru)
    Exercise(
        id = "u50_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新年",
        targetPinyin = "xīnnián",
        targetTranslation = "tahun baru",
        correctAnswer = "tahun baru",
        audioToSpeak = "新年",
        pictureOptions = listOf(
            PictureOption("u50_s2_p2_opt1", "tahun baru", "", R.drawable.ic_cal_year, true),
            PictureOption("u50_s2_p2_opt2", "minggu", "", R.drawable.ic_cal_sunday, false),
            PictureOption("u50_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sambut tahun baru semoga semua sehat bahagia.)
    Exercise(
        id = "u50_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di momen tahun baru mendoakan semua sehat dan bahagia.",
        targetHanzi = "值此 新年 祝 大家 身体 健康 快乐 。",
        targetPinyin = "Zhícǐ xīnnián zhù dàjiā shēntǐ jiànkāng kuàilè .",
        wordChips = listOf("值此:Zhícǐ", "新年:xīnnián", "祝:zhù", "大家:dàjiā", "身体:shēntǐ", "健康:jiànkāng", "快乐:kuàilè", "。:."),
        correctAnswer = "值此,新年,祝,大家,身体,健康,快乐,。",
        audioToSpeak = "值此辞旧迎新之际，我们满怀喜悦恭祝大家新年身体健康！"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tahun Baru & Akhir Pekan)
    Exercise(
        id = "u50_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p2_m1", "新年", "xīnnián", "tahun baru"),
            MatchPairItem("u50_s2_p2_m2", "周末", "zhōumò", "akhir pekan"),
            MatchPairItem("u50_s2_p2_m3", "郊外", "jiāowài", "luar kota"),
            MatchPairItem("u50_s2_p2_m4", "散心", "sànxīn", "jalan santai")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tahun baru -> xīnnián)
    Exercise(
        id = "u50_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun baru",
        sentenceWithBlank = "新年 (________)",
        targetHanzi = "新年",
        targetPinyin = "xīnnián",
        correctAnswer = "xinnian",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "新年"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan sekeluarga pergi jalan-jalan ke luar kota.",
        targetHanzi = "周末 全 家人 一起 去 郊外 散心 。",
        targetPinyin = "Zhōumò quán jiārén yìqǐ qù jiāowài sànxīn .",
        wordChips = listOf("周末:Zhōumò", "全:quán", "家人:jiārén", "一起:yìqǐ", "去:qù", "郊外:jiāowài", "散心:sànxīn", "。:."),
        correctAnswer = "周末,全,家人,一起,去,郊外,散心,。",
        illustrationRes = 0,
        audioToSpeak = "平常工作忙碌，到了周末全家人总会一起去郊外散散心。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新年 前夕 全家人 围坐 在 一起 聚餐 。",
        targetPinyin = "Xīnnián qiánxī quánjiārén wéizuò zài yìqǐ jùcān .",
        targetTranslation = "Malam jelang tahun baru sekeluarga makan bersama.",
        correctAnswer = "Xīnnián qiánxī quánjiārén wéizuò zài yìqǐ jùcān .\n新年 前夕 全家人 围坐 在 一起 聚餐 。",
        options = listOf(
            "Xīnnián qiánxī quánjiārén wéizuò zài yìqǐ jùcān .\n新年 前夕 全家人 围坐 在 一起 聚餐 。",
            "Chúxī yèwǎn línlǐmen jùjí zài tíngyuàn shǒusuì .\n除夕 夜晚 邻里们 聚集 在 庭院 守岁 。",
            "Yuánxiāo jiājié qīnyǒumen xiāngyuē zài shìjí guāndēng .\n元宵 佳节 亲友们 相约 在 市集 观灯 。"
        ),
        audioToSpeak = "新年前夕全家人围坐在一起聚餐。"
    ),

    // 7. Soal 7: Pilihan Gambar (周末 -> akhir pekan)
    Exercise(
        id = "u50_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周末",
        targetPinyin = "zhōumò",
        targetTranslation = "akhir pekan",
        correctAnswer = "akhir pekan",
        audioToSpeak = "周末",
        pictureOptions = listOf(
            PictureOption("u50_s2_p2_opt7_1", "akhir pekan", "", R.drawable.ic_cal_sunday, true),
            PictureOption("u50_s2_p2_opt7_2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u50_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u50_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (akhir pekan -> zhōumò)
    Exercise(
        id = "u50_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir pekan",
        sentenceWithBlank = "周末 (________)",
        targetHanzi = "周末",
        targetPinyin = "zhōumò",
        correctAnswer = "zhoumo",
        keyboardKeys = listOf("z", "h", "o", "u", "m", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "周末"
    ),

    // 9. Soal 9: Susun Kalimat (Akhir pekan ini kami habiskan di toko buku.)
    Exercise(
        id = "u50_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini kami lewati sore hari di toko buku.",
        targetHanzi = "这个 周末 我们 在 书店 度过 午后 。",
        targetPinyin = "Zhège zhōumò wǒmen zài shūdiàn dùguò wǔhòu .",
        wordChips = listOf("这个:Zhège", "周末:zhōumò", "我们:wǒmen", "在:zài", "书店:shūdiàn", "度过:dùguò", "午后:wǔhòu", "。:."),
        correctAnswer = "这个,周末,我们,在,书店,度过,午后,。",
        audioToSpeak = "这个周末我们在书店度过午后。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tahun Baru & Akhir Pekan)
    Exercise(
        id = "u50_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p2_m10_1", "新年", "xīnnián", "tahun baru"),
            MatchPairItem("u50_s2_p2_m10_2", "周末", "zhōumò", "akhir pekan"),
            MatchPairItem("u50_s2_p2_m3", "聚餐", "jùcān", "makan bersama"),
            MatchPairItem("u50_s2_p2_m4", "度过", "dùguò", "menghabiskan waktu")
        )
    )
)
