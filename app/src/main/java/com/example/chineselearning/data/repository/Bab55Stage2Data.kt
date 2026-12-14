package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab55Stage2Part1Exercises = listOf(
    Exercise(
        id = "u55_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一样",
        targetPinyin = "yíyàng",
        targetTranslation = "sama persis",
        correctAnswer = "sama persis",
        audioToSpeak = "一样",
        pictureOptions = listOf(
            PictureOption("u55_s2_p1_opt1_1", "sama persis", "", R.drawable.ic_gram_compare_scale, true),
            PictureOption("u55_s2_p1_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u55_s2_p1_opt1_3", "hujan", "", R.drawable.ic_weather_raining, false),
            PictureOption("u55_s2_p1_opt1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u55_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Model kedua mantel ini terlihat hampir sama persis.",
        targetHanzi = "这 两件 风衣 的 款式 看起来 几乎 一样 。",
        targetPinyin = "Zhè liǎngjiàn fēngyī de kuǎnshì kànqǐlái jīhū yíyàng .",
        wordChips = listOf("这:Zhè", "两件:liǎngjiàn", "风衣:fēngyī", "的:de", "款式:kuǎnshì", "看起来:kànqǐlái", "几乎:jīhū", "一样:yíyàng", "。:."),
        correctAnswer = "这,两件,风衣,的,款式,看起来,几乎,一样,。",
        audioToSpeak = "这两件风衣的款式和裁剪针脚看起来几乎完全一样。"
    ),

    Exercise(
        id = "u55_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s2_p1_m3_1", "一样", "yíyàng", "sama persis"),
            MatchPairItem("u55_s2_p1_m3_2", "一共", "yígòng", "total keseluruhan"),
            MatchPairItem("u55_s2_p1_m3_3", "年级", "niánjí", "tingkat kelas"),
            MatchPairItem("u55_s2_p1_m3_4", "款式", "kuǎnshì", "model gaya")
        )
    ),

    Exercise(
        id = "u55_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama persis / serupa",
        sentenceWithBlank = "一样 (________)",
        targetHanzi = "一样",
        targetPinyin = "yíyàng",
        correctAnswer = "yiyang",
        keyboardKeys = listOf("y", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "一样"
    ),

    Exercise(
        id = "u55_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh tingkat tiga kami total memiliki tiga ratus lima puluh siswa.",
        targetHanzi = "我们 三年级 一共 有 三百五十 名 学生 。",
        targetPinyin = "Wǒmen sānniánjí yígòng yǒu sānbǎiwǔshí míng xuésheng .",
        wordChips = listOf("我们:Wǒmen", "三年级:sānniánjí", "一共:yígòng", "有:yǒu", "三百五十:sānbǎiwǔshí", "名:míng", "学生:xuésheng", "。:."),
        correctAnswer = "我们,三年级,一共,有,三百五十,名,学生,。",
        illustrationRes = 0,
        audioToSpeak = "我们三年级全年级一共有三百五十名勤勉求知的优秀学子。"
    ),

    Exercise(
        id = "u55_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 汉语 教材 一共 有 五十五 课 。",
        targetPinyin = "Zhèběn Hànyǔ jiàocái yígòng yǒu wǔshíwǔ kè .",
        targetTranslation = "Buku Mandarin baru ini total terdiri dari lima puluh lima bab.",
        correctAnswer = "Zhèběn Hànyǔ jiàocái yígòng yǒu wǔshíwǔ kè .\n这本 汉语 教材 一共 有 五十五 课 。",
        options = listOf(
            "Zhèběn Hànyǔ jiàocái yígòng yǒu wǔshíwǔ kè .\n这本 汉语 教材 一共 有 五十五 课 。",
            "Jīntiān zǎoshang cāochǎng shang yǒu hěnduō tóngxué pǎobù .\n今天 早上 操场 上 有 很多 同学 跑步 。",
            "Wǒmen dǎsuàn xiàzhōu yìqǐ qù túshūguǎn fùxí .\n我们 打算 下周 一起 去 图书馆 复习 。"
        ),
        audioToSpeak = "这本汉语教材一共有五十五课。"
    ),

    Exercise(
        id = "u55_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一共",
        targetPinyin = "yígòng",
        targetTranslation = "total semua",
        correctAnswer = "total semua",
        audioToSpeak = "一共",
        pictureOptions = listOf(
            PictureOption("u55_s2_p1_opt7_1", "total semua", "", R.drawable.ic_gram_all, true),
            PictureOption("u55_s2_p1_opt7_2", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u55_s2_p1_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u55_s2_p1_opt7_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u55_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "total secara keseluruhan",
        sentenceWithBlank = "一共 (________)",
        targetHanzi = "一共",
        targetPinyin = "yígòng",
        correctAnswer = "yigong",
        keyboardKeys = listOf("y", "i", "g", "o", "n", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "一共"
    ),

    Exercise(
        id = "u55_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelafalan Mandarin dia sudah sefasih penutur asli.",
        targetHanzi = "他 的 汉语 发音 和 本地人 一样 标准 。",
        targetPinyin = "Tā de Hànyǔ fāyīn hé běndìrén yíyàng biāozhǔn .",
        wordChips = listOf("他:Tā", "的:de", "汉语:Hànyǔ", "发音:fāyīn", "和:hé", "本地人:běndìrén", "一样:yíyàng", "标准:biāozhǔn", "。:."),
        correctAnswer = "他,的,汉语,发音,和,本地人,一样,标准,。",
        audioToSpeak = "他的汉语发音和本地人一样标准。"
    ),

    Exercise(
        id = "u55_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s2_p1_m10_1", "一样", "yíyàng", "serupa sama"),
            MatchPairItem("u55_s2_p1_m10_2", "一共", "yígòng", "jumlah total"),
            MatchPairItem("u55_s2_p1_m10_3", "标准", "biāozhǔn", "standar baku"),
            MatchPairItem("u55_s2_p1_m10_4", "教材", "jiàocái", "buku ajar")
        )
    )
)

val bab55Stage2Part2Exercises = listOf(
    Exercise(
        id = "u55_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一块儿",
        targetPinyin = "yíkuàir",
        targetTranslation = "bersama-sama",
        correctAnswer = "bersama-sama",
        audioToSpeak = "一块儿",
        pictureOptions = listOf(
            PictureOption("u55_s2_p2_opt1_1", "bersama-sama", "", R.drawable.ic_people_group, true),
            PictureOption("u55_s2_p2_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u55_s2_p2_opt1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u55_s2_p2_opt1_4", "salju", "", R.drawable.ic_weather_snow, false)
        )
    ),

    Exercise(
        id = "u55_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepulang sekolah semua janjian bersama-sama ke GOR main bulu tangkis.",
        targetHanzi = "放学 后 ， 大家 一块儿 去 体育馆 打 羽毛球 。",
        targetPinyin = "Fàngxué hòu , dàjiā yíkuàir qù tǐyùguǎn dǎ yǔmáoqiú .",
        wordChips = listOf("放学:Fàngxué", "后:hòu", "，:,", "大家:dàjiā", "一块儿:yíkuàir", "去:qù", "体育馆:tǐyùguǎn", "打:dǎ", "羽毛球:yǔmáoqiú", "。:."),
        correctAnswer = "放学,后,，,大家,一块儿,去,体育馆,打,羽毛球,。",
        audioToSpeak = "放学之后，大家相约一块儿前往学校体育馆开展羽毛球友谊赛。"
    ),

    Exercise(
        id = "u55_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s2_p2_m3_1", "一块儿", "yíkuàir", "bersama-sama"),
            MatchPairItem("u55_s2_p2_m3_2", "总", "zǒng", "selalu / pasti jua"),
            MatchPairItem("u55_s2_p2_m3_3", "彩虹", "cǎihóng", "pelangi"),
            MatchPairItem("u55_s2_p2_m3_4", "收获", "shōuhuò", "hasil panen / buah")
        )
    ),

    Exercise(
        id = "u55_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersama-sama / satu tempat",
        sentenceWithBlank = "一块儿 (________)",
        targetHanzi = "一块儿",
        targetPinyin = "yíkuàir",
        correctAnswer = "yikuair",
        keyboardKeys = listOf("y", "i", "k", "u", "a", "r", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "一块儿"
    ),

    Exercise(
        id = "u55_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah hujan badai selalu tampak pelangi, usaha keras selalu membuahkan hasil.",
        targetHanzi = "只要 努力 付出 ， 就 总 会 有 丰厚 收获 。",
        targetPinyin = "Zhǐyào nǔlì fùchū , jiù zǒng huì yǒu fēnghòu shōuhuò .",
        wordChips = listOf("只要:Zhǐyào", "努力:nǔlì", "付出:fùchū", "，:,", "就:jiù", "总:zǒng", "会:huì", "有:yǒu", "丰厚:fēnghòu", "收获:shōuhuò", "。:."),
        correctAnswer = "只要,努力,付出,，,就,总,会,有,丰厚,收获,。",
        illustrationRes = 0,
        audioToSpeak = "风雨过后总能见到美丽的彩虹，只要努力付出就总会有丰厚收获。"
    ),

    Exercise(
        id = "u55_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 不 放弃 ， 我们 总 能 找到 办法 。",
        targetPinyin = "Zhǐyào bù fàngqì , wǒmen zǒng néng zhǎodào bànfǎ .",
        targetTranslation = "Asalkan tidak menyerah, kita selalu bisa menemukan jalan keluar.",
        correctAnswer = "Zhǐyào bù fàngqì , wǒmen zǒng néng zhǎodào bànfǎ .\n只要 不 放弃 ， 我们 总 能 找到 办法 。",
        options = listOf(
            "Zhǐyào bù fàngqì , wǒmen zǒng néng zhǎodào bànfǎ .\n只要 不 放弃 ， 我们 总 能 找到 办法 。",
            "Jīntiān tiānqì qínglǎng , dàjiā juédìng bùxíng qù gōngyuán .\n今天 天气 晴朗 ， 大家 决定 步行 去 公园 。",
            "Zuótiān wǎnshang yīnyuèhuì de jiémù yǎnchū fēicháng jīngcǎi .\n昨天 晚上 音乐会 的 节目 演出 非常 精彩 。"
        ),
        audioToSpeak = "只要不放弃，我们总能找到办法。"
    ),

    Exercise(
        id = "u55_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总",
        targetPinyin = "zǒng",
        targetTranslation = "selalu jua",
        correctAnswer = "selalu jua",
        audioToSpeak = "总",
        pictureOptions = listOf(
            PictureOption("u55_s2_p2_opt7_1", "selalu jua", "", R.drawable.ic_eval_mastery_trophy, true),
            PictureOption("u55_s2_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u55_s2_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u55_s2_p2_opt7_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u55_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selalu / bagaimanapun jua",
        sentenceWithBlank = "总 (________)",
        targetHanzi = "总",
        targetPinyin = "zǒng",
        correctAnswer = "zong",
        keyboardKeys = listOf("z", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "总"
    ),

    Exercise(
        id = "u55_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini mari kita bersama-sama merayakan kelulusan ujian.",
        targetHanzi = "这个 周末 我们 一块儿 庆祝 考试 顺利 通过 。",
        targetPinyin = "Zhège zhōumò wǒmen yíkuàir qìngzhù kǎoshì shùnlì tōngguò .",
        wordChips = listOf("这个:Zhège", "周末:zhōumò", "我们:wǒmen", "一块儿:yíkuàir", "庆祝:qìngzhù", "考试:kǎoshì", "顺利:shùnlì", "通过:tōngguò", "。:."),
        correctAnswer = "这个,周末,我们,一块儿,庆祝,考试,顺利,通过,。",
        audioToSpeak = "这个周末我们一块儿庆祝考试顺利通过。"
    ),

    Exercise(
        id = "u55_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s2_p2_m10_1", "一样", "yíyàng", "sama persis"),
            MatchPairItem("u55_s2_p2_m10_2", "一共", "yígòng", "total semua"),
            MatchPairItem("u55_s2_p2_m10_3", "一块儿", "yíkuàir", "bersama-sama"),
            MatchPairItem("u55_s2_p2_m10_4", "总", "zǒng", "selalu jua")
        )
    )
)
