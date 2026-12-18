package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage1Part1Exercises = listOf(
    Exercise(
        id = "u84_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便于",
        targetPinyin = "biànyú",
        targetTranslation = "memudahkan",
        correctAnswer = "memudahkan",
        audioToSpeak = "便于",
        pictureOptions = listOf(
            PictureOption("u84_s1_p1_opt1_1", "memudahkan", "", R.drawable.art_pos_front, true),
            PictureOption("u84_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u84_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u84_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u84_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komplek ini dekat dengan stasiun MRT sehingga memudahkan warga berangkat kerja.",
        targetHanzi = "这个 小区 离 地铁 很 近 ， 便于 上班 。",
        targetPinyin = "Zhège xiǎoqū lí dìtiě hěn jìn , biànyú shàngbān .",
        wordChips = listOf("这个:Zhège", "小区:xiǎoqū", "离:lí", "地铁:dìtiě", "很:hěn", "近:jìn", "，:,", "便于:biànyú", "上班:shàngbān", "。:."),
        correctAnswer = "这个,小区,离,地铁,很,近,，,便于,上班,。",
        audioToSpeak = "这个小区离地铁很近，便于上班。"
    ),

    Exercise(
        id = "u84_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s1_p1_m3_1", "便于", "biànyú", "memudahkan"),
            MatchPairItem("u84_s1_p1_m3_2", "城", "chéng", "kota"),
            MatchPairItem("u84_s1_p1_m3_3", "小区", "xiǎoqū", "komplek hunian"),
            MatchPairItem("u84_s1_p1_m3_4", "广场", "guǎngchǎng", "alun-alun / plaza")
        )
    ),

    Exercise(
        id = "u84_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memudahkan",
        sentenceWithBlank = "便于 (________)",
        targetHanzi = "便于",
        targetPinyin = "biànyú",
        correctAnswer = "bianyu",
        keyboardKeys = listOf("b", "i", "a", "n", "y", "u", "e", "o", "g", "c", "d", "h"),
        audioToSpeak = "便于"
    ),

    Exercise(
        id = "u84_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan gedung ada sebuah alun-alun besar tempat warga kota bersantai.",
        targetHanzi = "楼 前 有 一个 大 广场 ， 供 城 里 人 休息 。",
        targetPinyin = "Lóu qián yǒu yígè dà guǎngchǎng , gōng chéng lǐ rén xiūxi .",
        wordChips = listOf("楼:Lóu", "前:qián", "有:yǒu", "一个:yígè", "大:dà", "广场:guǎngchǎng", "，:,", "供:gōng", "城:chéng", "里:lǐ", "人:rén", "休息:xiūxi", "。:."),
        correctAnswer = "楼,前,有,一个,大,广场,，,供,城,里,人,休息,。",
        illustrationRes = 0,
        audioToSpeak = "楼前有一个大广场，供城里人休息。"
    ),

    Exercise(
        id = "u84_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 公寓 格局 合理 ， 非常 便于 日常 生活 。",
        targetPinyin = "Zhè tào gōngyù géjú hélǐ , fēicháng biànyú rìcháng shēnghuó .",
        targetTranslation = "Tata ruang apartemen ini sangat masuk akal dan memudahkan kehidupan sehari-hari.",
        correctAnswer = "Zhè tào gōngyù géjú hélǐ , fēicháng biànyú rìcháng shēnghuó .\n这 套 公寓 格局 合理 ， 非常 便于 日常 生活 。",
        options = listOf(
            "Zhè tào gōngyù géjú hélǐ , fēicháng biànyú rìcháng shēnghuó .\n这 套 公寓 格局 合理 ， 非常 便于 日常 生活 。",
            "Jīntiān wǎnshang wǒmen quánjiā zài jiā chī huǒguō .\n今天 晚上 我们 全家 在 家 吃 火锅 。",
            "Tā měitiān zǎoshang dōu qù cāochǎng pǎobù duànliàn .\n他 每天 早上 都 去 操场 跑步 锻炼 。"
        ),
        audioToSpeak = "这套公寓格局合理，非常便于日常生活。"
    ),

    Exercise(
        id = "u84_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城",
        targetPinyin = "chéng",
        targetTranslation = "kota",
        correctAnswer = "kota",
        audioToSpeak = "城",
        pictureOptions = listOf(
            PictureOption("u84_s1_p1_opt7_1", "kota", "", R.drawable.art_work_office, true),
            PictureOption("u84_s1_p1_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u84_s1_p1_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u84_s1_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u84_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota",
        sentenceWithBlank = "城 (________)",
        targetHanzi = "城",
        targetPinyin = "chéng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "k"),
        audioToSpeak = "城"
    ),

    Exercise(
        id = "u84_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap akhir pekan banyak orang kota pergi ke pegunungan menghirup udara segar.",
        targetHanzi = "每到 周末 ， 很多 城 里 人 去 郊外 呼吸 新鲜 空气 。",
        targetPinyin = "Měidào zhōumò , hěnduō chéng lǐ rén qù jiāowài hūxī xīnxiān kōngqì .",
        wordChips = listOf("每到:Měidào", "周末:zhōumò", "，:,", "很多:hěnduō", "城:chéng", "里:lǐ", "人:rén", "去:qù", "郊外:jiāowài", "呼吸:hūxī", "新鲜:xīnxiān", "空气:kōngqì", "。:."),
        correctAnswer = "每到,周末,，,很多,城,里,人,去,郊外,呼吸,新鲜,空气,。",
        audioToSpeak = "每到周末，很多城里人去郊外呼吸新鲜空气。"
    ),

    Exercise(
        id = "u84_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s1_p1_m10_1", "便于", "biànyú", "praktis untuk"),
            MatchPairItem("u84_s1_p1_m10_2", "城", "chéng", "kota"),
            MatchPairItem("u84_s1_p1_m10_3", "公寓", "gōngyù", "apartemen"),
            MatchPairItem("u84_s1_p1_m10_4", "套", "tào", "unit / set rumah")
        )
    )
)

val bab84Stage1Part2Exercises = listOf(
    Exercise(
        id = "u84_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出口",
        targetPinyin = "chūkǒu",
        targetTranslation = "pintu keluar",
        correctAnswer = "pintu keluar",
        audioToSpeak = "出口",
        pictureOptions = listOf(
            PictureOption("u84_s1_p2_opt1_1", "pintu keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u84_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u84_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u84_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u84_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluar dari pintu keluar B stasiun MRT, langsung terlihat gedung apartemen ini.",
        targetHanzi = "从 地铁 出口 出来 ， 就能 看到 这 栋 大楼 。",
        targetPinyin = "Cóng dìtiě chūkǒu chūlái , jiùnéng kàndào zhè dòng dàlóu .",
        wordChips = listOf("从:Cóng", "地铁:dìtiě", "出口:chūkǒu", "出来:chūlái", "，:,", "就能:jiùnéng", "看到:kàndào", "这:zhè", "栋:dòng", "大楼:dàlóu", "。:."),
        correctAnswer = "从,地铁,出口,出来,，,就能,看到,这,栋,大楼,。",
        audioToSpeak = "从地铁出口出来，就能看到这栋大楼。"
    ),

    Exercise(
        id = "u84_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s1_p2_m3_1", "出口", "chūkǒu", "pintu keluar"),
            MatchPairItem("u84_s1_p2_m3_2", "出租", "chūzū", "menyewakan"),
            MatchPairItem("u84_s1_p2_m3_3", "大楼", "dàlóu", "gedung bertingkat"),
            MatchPairItem("u84_s1_p2_m3_4", "搬家", "bānjiā", "pindah rumah")
        )
    ),

    Exercise(
        id = "u84_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pintu keluar",
        sentenceWithBlank = "出口 (________)",
        targetHanzi = "出口",
        targetPinyin = "chūkǒu",
        correctAnswer = "chukou",
        keyboardKeys = listOf("c", "h", "u", "k", "o", "a", "e", "i", "n", "g", "b", "d"),
        audioToSpeak = "出口"
    ),

    Exercise(
        id = "u84_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan komplek tertempel pengumuman apartemen siap disewakan.",
        targetHanzi = "小区 门口 贴 着 一 套 房子 出租 的 信息 。",
        targetPinyin = "Xiǎoqū ménkǒu tiē zhe yí tào fángzi chūzū de xìnxī .",
        wordChips = listOf("小区:Xiǎoqū", "门口:ménkǒu", "贴:tiē", "着:zhe", "一:yí", "套:tào", "房子:fángzi", "出租:chūzū", "的:de", "信息:xìnxī", "。:."),
        correctAnswer = "小区,门口,贴,着,一,套,房子,出租,的,信息,。",
        illustrationRes = 0,
        audioToSpeak = "小区门口贴着一套房子出租的信息。"
    ),

    Exercise(
        id = "u84_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 栋 楼 的 安全 出口 标志 非常 醒目 。",
        targetPinyin = "Zhè dòng lóu de ānquán chūkǒu biāozhì fēicháng xǐngmù .",
        targetTranslation = "Tanda pintu keluar darurat di gedung ini sangat jelas terlihat.",
        correctAnswer = "Zhè dòng lóu de ānquán chūkǒu biāozhì fēicháng xǐngmù .\n这 栋 楼 的 安全 出口 标志 非常 醒目 。",
        options = listOf(
            "Zhè dòng lóu de ānquán chūkǒu biāozhì fēicháng xǐngmù .\n这 栋 楼 的 安全 出口 标志 非常 醒目 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 。",
            "Wǒmen bān míngtiān xiàwǔ yào qù cānguān kējìguǎn .\n我们 班 明天 下午 要 去 参观 科技馆 。"
        ),
        audioToSpeak = "这栋楼的安全出口标志非常醒目。"
    ),

    Exercise(
        id = "u84_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出租",
        targetPinyin = "chūzū",
        targetTranslation = "menyewakan",
        correctAnswer = "menyewakan",
        audioToSpeak = "出租",
        pictureOptions = listOf(
            PictureOption("u84_s1_p2_opt7_1", "menyewakan", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u84_s1_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u84_s1_p2_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u84_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyewakan",
        sentenceWithBlank = "出租 (________)",
        targetHanzi = "出租",
        targetPinyin = "chūzū",
        correctAnswer = "chuzu",
        keyboardKeys = listOf("c", "h", "u", "z", "a", "e", "i", "o", "n", "g", "b", "d"),
        audioToSpeak = "出租"
    ),

    Exercise(
        id = "u84_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paman ingin menyewakan satu kamar kosong di lantai dua.",
        targetHanzi = "叔叔 打算 把 二 层 的 空 房间 出租 。",
        targetPinyin = "Shūshu dǎsuàn bǎ èr céng de kōng fángjiān chūzū .",
        wordChips = listOf("叔叔:Shūshu", "打算:dǎsuàn", "把:bǎ", "二:èr", "层:céng", "的:de", "空:kōng", "房间:fángjiān", "出租:chūzū", "。:."),
        correctAnswer = "叔叔,打算,把,二,层,的,空,房间,出租,。",
        audioToSpeak = "叔叔打算把二层的空房间出租。"
    ),

    Exercise(
        id = "u84_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s1_p2_m10_1", "出口", "chūkǒu", "jalan keluar"),
            MatchPairItem("u84_s1_p2_m10_2", "出租", "chūzū", "disewakan"),
            MatchPairItem("u84_s1_p2_m10_3", "层", "céng", "lantai / tingkat"),
            MatchPairItem("u84_s1_p2_m10_4", "栋", "dòng", "satuan gedung")
        )
    )
)
