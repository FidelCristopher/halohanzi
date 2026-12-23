package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 108 (NEW HSK 5) - STAGE 5: Kecemasan, Penyesalan & Duka Mendalam
// =========================================================================

val bab108Stage5Part1Exercises = listOf(
    Exercise(
        id = "u108_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消失",
        targetPinyin = "xiāoshī",
        targetTranslation = "menghilang / lenyap",
        correctAnswer = "menghilang / lenyap",
        audioToSpeak = "消失",
        pictureOptions = listOf(
            PictureOption("u108_s5_p1_o1_1", "menghilang / lenyap", "", R.drawable.art_pos_out, true),
            PictureOption("u108_s5_p1_o1_2", "olahraga gym", "", R.drawable.art_sport_fitness, false),
            PictureOption("u108_s5_p1_o1_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u108_s5_p1_o1_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u108_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah matahari terbit, kabut tebal perlahan menghilang.",
        targetHanzi = "太阳 升起 后 大雾 慢慢 消失 了",
        targetPinyin = "Tàiyáng shēngqǐ hòu dàwù mànmàn xiāoshī le",
        wordChips = listOf("太阳:Tàiyáng", "升起:shēngqǐ", "后:hòu", "大雾:dàwù", "慢慢:mànmàn", "消失:xiāoshī", "了:le"),
        correctAnswer = "太阳,升起,后,大雾,慢慢,消失,了",
        audioToSpeak = "太阳升起后，大雾慢慢消失了。"
    ),

    Exercise(
        id = "u108_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s5_p1_m1_1", "消失", "xiāoshī", "menghilang"),
            MatchPairItem("u108_s5_p1_m1_2", "眼泪", "yǎnlèi", "air mata"),
            MatchPairItem("u108_s5_p1_m1_3", "大雾", "dàwù", "kabut tebal"),
            MatchPairItem("u108_s5_p1_m1_4", "微笑", "wēixiào", "tersenyum")
        )
    ),

    Exercise(
        id = "u108_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghilang",
        sentenceWithBlank = "消失 (________)",
        targetHanzi = "消失",
        targetPinyin = "xiāoshī",
        correctAnswer = "xiaoshi",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "消失"
    ),

    Exercise(
        id = "u108_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar lagu lama itu, air matanya tak tertahankan mengalir.",
        targetHanzi = "听到 这 首 老歌 她 流 下 了 眼泪",
        targetPinyin = "Tīngdào zhè shǒu lǎogē tā liú xià le yǎnlèi",
        wordChips = listOf("听到:Tīngdào", "这:zhè", "首:shǒu", "老歌:lǎogē", "她:tā", "流:liú", "下:xià", "了:le", "眼泪:yǎnlèi"),
        correctAnswer = "听到,这,首,老歌,她,流,下,了,眼泪",
        illustrationRes = 0,
        audioToSpeak = "听到这首老歌，她流下了眼泪。"
    ),

    Exercise(
        id = "u108_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 及时 治疗 病痛 很快 就 消失 了",
        targetPinyin = "Jīngguò jíshí zhìliáo bìngtòng hěnkuài jiù xiāoshī le",
        targetTranslation = "Dengan perawatan yang baik, gejala sakit itu segera menghilang.",
        correctAnswer = "Jīngguò jíshí zhìliáo bìngtòng hěnkuài jiù xiāoshī le\n经过 及时 治疗 病痛 很快 就 消失 了",
        options = listOf(
            "Jīngguò jíshí zhìliáo bìngtòng hěnkuài jiù xiāoshī le\n经过 及时 治疗 病痛 很快 就 消失 了",
            "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn\n昨天 晚上 我们 在 餐厅 吃了 牛肉面",
            "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn\n明天 早上 请 提前 十分钟 到达 车站"
        ),
        audioToSpeak = "经过及时治疗，病痛很快就消失了。"
    ),

    Exercise(
        id = "u108_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼泪",
        targetPinyin = "yǎnlèi",
        targetTranslation = "air mata",
        correctAnswer = "air mata",
        audioToSpeak = "眼泪",
        pictureOptions = listOf(
            PictureOption("u108_s5_p1_o7_1", "air mata", "", R.drawable.art_body_face, true),
            PictureOption("u108_s5_p1_o7_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u108_s5_p1_o7_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u108_s5_p1_o7_4", "ruang kelas", "", R.drawable.art_edu_classroom, false)
        )
    ),

    Exercise(
        id = "u108_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air mata",
        sentenceWithBlank = "眼泪 (________)",
        targetHanzi = "眼泪",
        targetPinyin = "yǎnlèi",
        correctAnswer = "yanlei",
        keyboardKeys = listOf("y", "a", "n", "l", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "眼泪"
    ),

    Exercise(
        id = "u108_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan menangis lagi, cepat usap air matamu.",
        targetHanzi = "别 难过 了 快 把 眼泪 擦 干 吧",
        targetPinyin = "Bié nánguò le kuài bǎ yǎnlèi cā gān ba",
        wordChips = listOf("别:Bié", "难过:nánguò", "了:le", "快:kuài", "把:bǎ", "眼泪:yǎnlèi", "擦:cā", "干:gān", "吧:ba"),
        correctAnswer = "别,难过,了,快,把,眼泪,擦,干,吧",
        audioToSpeak = "别难过了，快把眼泪擦干吧。"
    ),

    Exercise(
        id = "u108_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s5_p1_m2_1", "消失", "xiāoshī", "lenyap / hilang"),
            MatchPairItem("u108_s5_p1_m2_2", "眼泪", "yǎnlèi", "tetes air mata"),
            MatchPairItem("u108_s5_p1_m2_3", "治疗", "zhìliáo", "pengobatan"),
            MatchPairItem("u108_s5_p1_m2_4", "难过", "nánguò", "sedih")
        )
    )
)

val bab108Stage5Part2Exercises = listOf(
    Exercise(
        id = "u108_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遗憾",
        targetPinyin = "yíhàn",
        targetTranslation = "penyesalan / disayangkan",
        correctAnswer = "penyesalan / disayangkan",
        audioToSpeak = "遗憾",
        pictureOptions = listOf(
            PictureOption("u108_s5_p2_o1_1", "penyesalan / disayangkan", "", R.drawable.art_person_single, true),
            PictureOption("u108_s5_p2_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u108_s5_p2_o1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u108_s5_p2_o1_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u108_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sungguh disayangkan kamu tidak sempat menghadiri konser malam ini.",
        targetHanzi = "真 遗憾 你 没 能 参加 今晚 的 音乐会",
        targetPinyin = "Zhēn yíhàn nǐ méi néng cānjiā jīnwǎn de yīnyuèhuì",
        wordChips = listOf("真:Zhēn", "遗憾:yíhàn", "你:nǐ", "没:méi", "能:néng", "参加:cānjiā", "今晚:jīnwǎn", "的:de", "音乐会:yīnyuèhuì"),
        correctAnswer = "真,遗憾,你,没,能,参加,今晚,的,音乐会",
        audioToSpeak = "真遗憾，你没能参加今晚的音乐会。"
    ),

    Exercise(
        id = "u108_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s5_p2_m1_1", "遗憾", "yíhàn", "penyesalan"),
            MatchPairItem("u108_s5_p2_m1_2", "愿望", "yuànwàng", "harapan / impian"),
            MatchPairItem("u108_s5_p2_m1_3", "实现", "shíxiàn", "mewujudkan"),
            MatchPairItem("u108_s5_p2_m1_4", "美好", "měihǎo", "indah")
        )
    ),

    Exercise(
        id = "u108_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyesalan",
        sentenceWithBlank = "遗憾 (________)",
        targetHanzi = "遗憾",
        targetPinyin = "yíhàn",
        correctAnswer = "yihan",
        keyboardKeys = listOf("y", "i", "h", "a", "n", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "遗憾"
    ),

    Exercise(
        id = "u108_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga semua harapan indahmu tahun ini dapat terwujud.",
        targetHanzi = "祝 你 今年 所有 美好 的 愿望 都 实现",
        targetPinyin = "Zhù nǐ jīnnián suǒyǒu měihǎo de yuànwàng dōu shíxiàn",
        wordChips = listOf("祝:Zhù", "你:nǐ", "今年:jīnnián", "所有:suǒyǒu", "美好:měihǎo", "的:de", "愿望:yuànwàng", "都:dōu", "实现:shíxiàn"),
        correctAnswer = "祝,你,今年,所有,美好,的,愿望,都,实现",
        illustrationRes = 0,
        audioToSpeak = "祝你今年所有美好的愿望都能实现。"
    ),

    Exercise(
        id = "u108_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 全力 努力 就 不会 留下 遗憾",
        targetPinyin = "Xiànzài quánlì nǔlì jiù búhuì liúxià yíhàn",
        targetTranslation = "Berusaha sekuat tenaga hari ini agar tidak meninggalkan penyesalan.",
        correctAnswer = "Xiànzài quánlì nǔlì jiù búhuì liúxià yíhàn\n现在 全力 努力 就 不会 留下 遗憾",
        options = listOf(
            "Xiànzài quánlì nǔlì jiù búhuì liúxià yíhàn\n现在 全力 努力 就 不会 留下 遗憾",
            "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē\n公园 里面 的 小鸟 在 树枝 上 唱歌",
            "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí\n明天 早上 我们 一起 去 图书馆 复习"
        ),
        audioToSpeak = "现在全力努力，就不会留下遗憾。"
    ),

    Exercise(
        id = "u108_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿望",
        targetPinyin = "yuànwàng",
        targetTranslation = "harapan / impian",
        correctAnswer = "harapan / impian",
        audioToSpeak = "愿望",
        pictureOptions = listOf(
            PictureOption("u108_s5_p2_o7_1", "harapan / impian", "", R.drawable.art_gram_future, true),
            PictureOption("u108_s5_p2_o7_2", "perjalanan wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u108_s5_p2_o7_3", "piala lomba", "", R.drawable.art_eval_trophy, false),
            PictureOption("u108_s5_p2_o7_4", "menghormat", "", R.drawable.art_etq_bow, false)
        )
    ),

    Exercise(
        id = "u108_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harapan / impian",
        sentenceWithBlank = "愿望 (________)",
        targetHanzi = "愿望",
        targetPinyin = "yuànwàng",
        correctAnswer = "yuanwang",
        keyboardKeys = listOf("y", "u", "a", "n", "w", "g", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "愿望"
    ),

    Exercise(
        id = "u108_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harapan terbesarnya adalah berkeliling dunia bersama keluarga.",
        targetHanzi = "他 最大 的 愿望 是 带 家人 环游 世界",
        targetPinyin = "Tā zuìdà de yuànwàng shì dài jiārén huányóu shìjiè",
        wordChips = listOf("他:Tā", "最大:zuìdà", "的:de", "愿望:yuànwàng", "是:shì", "带:dài", "家人:jiārén", "环游:huányóu", "世界:shìjiè"),
        correctAnswer = "他,最大,的,愿望,是,带,家人,环游,世界",
        audioToSpeak = "他最大的愿望是带家人环游世界。"
    ),

    Exercise(
        id = "u108_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s5_p2_m2_1", "消失", "xiāoshī", "menghilang"),
            MatchPairItem("u108_s5_p2_m2_2", "眼泪", "yǎnlèi", "air mata"),
            MatchPairItem("u108_s5_p2_m2_3", "遗憾", "yíhàn", "penyesalan"),
            MatchPairItem("u108_s5_p2_m2_4", "愿望", "yuànwàng", "harapan")
        )
    )
)
