package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage1Part1Exercises = listOf(
    Exercise(
        id = "u91_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按照",
        targetPinyin = "ànzhào",
        targetTranslation = "sesuai dengan",
        correctAnswer = "sesuai dengan",
        audioToSpeak = "按照",
        pictureOptions = listOf(
            PictureOption("u91_s1_p1_opt1_1", "sesuai dengan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u91_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u91_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u91_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u91_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para penonton harap masuk teater dan duduk sesuai nomor tiket.",
        targetHanzi = "请 观众 按照 票号 顺序 进场 入座 。",
        targetPinyin = "Qǐng guānzhòng ànzhào piàohào shùnxù jìnchǎng rùzuò .",
        wordChips = listOf("请:Qǐng", "观众:guānzhòng", "按照:ànzhào", "票号:piàohào", "顺序:shùnxù", "进场:jìnchǎng", "入座:rùzuò", "。:."),
        correctAnswer = "请,观众,按照,票号,顺序,进场,入座,。",
        audioToSpeak = "请观众按照票号顺序进场入座。"
    ),

    Exercise(
        id = "u91_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s1_p1_m3_1", "按照", "ànzhào", "sesuai dengan"),
            MatchPairItem("u91_s1_p1_m3_2", "表现", "biǎoxiàn", "penampilan / tampil"),
            MatchPairItem("u91_s1_p1_m3_3", "导演", "dǎoyǎn", "sutradara"),
            MatchPairItem("u91_s1_p1_m3_4", "印象", "yìnxiàng", "kesan")
        )
    ),

    Exercise(
        id = "u91_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesuai dengan",
        sentenceWithBlank = "按照 (________)",
        targetHanzi = "按照",
        targetPinyin = "ànzhào",
        correctAnswer = "anzhao",
        keyboardKeys = listOf("a", "n", "z", "h", "o", "e", "i", "u", "g", "b", "c", "d"),
        audioToSpeak = "按照"
    ),

    Exercise(
        id = "u91_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penampilan pemeran utama di atas panggung meninggalkan kesan mendalam bagi penonton.",
        targetHanzi = "主角 的 精彩 表现 给 观众 留下 了 深刻 印象 。",
        targetPinyin = "Zhǔjué de jīngcǎi biǎoxiàn gěi guānzhòng liúxià le shēnkè yìnxiàng .",
        wordChips = listOf("主角:Zhǔjué", "的:de", "精彩:jīngcǎi", "表现:biǎoxiàn", "给:gěi", "观众:guānzhòng", "留下:liúxià", "了:le", "深刻:shēnkè", "印象:yìnxiàng", "。:."),
        correctAnswer = "主角,的,精彩,表现,给,观众,留下,了,深刻,印象,。",
        illustrationRes = 0,
        audioToSpeak = "主角的精彩表现给观众留下了深刻印象。"
    ),

    Exercise(
        id = "u91_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "演员 们 按照 导演 的 要求 认真 排练 节目 。",
        targetPinyin = "Yǎnyuán men ànzhào dǎoyǎn de yāoqiú rènzhēn páiliàn jiémù .",
        targetTranslation = "Para aktor berlatih pertunjukan dengan sungguh-sungguh sesuai arahan sutradara.",
        correctAnswer = "Yǎnyuán men ànzhào dǎoyǎn de yāoqiú rènzhēn páiliàn jiémù .\n演员 们 按照 导演 的 要求 认真 排练 节目 。",
        options = listOf(
            "Yǎnyuán men ànzhào dǎoyǎn de yāoqiú rènzhēn páiliàn jiémù .\n演员 们 按照 导演 的 要求 认真 排练 节目 。",
            "Jīntiān wǎnshang wǒmen zài jiā yìqǐ kàn zúqiú bǐsài .\n今天 晚上 我们 在 家 一起 看 足球 比赛 。",
            "Tā měitiān zǎoshang dōu qù gōngyuán liànxí pǎobù .\n他 每天 早上 都 去 公园 练习 跑步 。"
        ),
        audioToSpeak = "演员们按照导演的要求认真排练节目。"
    ),

    Exercise(
        id = "u91_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表现",
        targetPinyin = "biǎoxiàn",
        targetTranslation = "menampilkan / performa",
        correctAnswer = "menampilkan / performa",
        audioToSpeak = "表现",
        pictureOptions = listOf(
            PictureOption("u91_s1_p1_opt7_1", "menampilkan / performa", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u91_s1_p1_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u91_s1_p1_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u91_s1_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u91_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / performa",
        sentenceWithBlank = "表现 (________)",
        targetHanzi = "表现",
        targetPinyin = "biǎoxiàn",
        correctAnswer = "biaoxian",
        keyboardKeys = listOf("b", "i", "a", "o", "x", "n", "e", "u", "g", "c", "d", "h"),
        audioToSpeak = "表现"
    ),

    Exercise(
        id = "u91_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam konser malam ini, penyanyi muda itu tampil sangat memukau.",
        targetHanzi = "今晚 音乐会 上 ， 这位 年轻 歌手 表现 非常 出色 。",
        targetPinyin = "Jīnwǎn yīnyuèhuì shàng , zhèwèi niánqīng gēshǒu biǎoxiàn fēicháng chūsè .",
        wordChips = listOf("今晚:Jīnwǎn", "音乐会:yīnyuèhuì", "上:shàng", "，:,", "这位:zhèwèi", "年轻:niánqīng", "歌手:gēshǒu", "表现:biǎoxiàn", "非常:fēicháng", "出色:chūsè", "。:."),
        correctAnswer = "今晚,音乐会,上,，,这位,年轻,歌手,表现,非常,出色,。",
        audioToSpeak = "今晚音乐会上，这位年轻歌手表现非常出色。"
    ),

    Exercise(
        id = "u91_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s1_p1_m10_1", "按照", "ànzhào", "berdasarkan"),
            MatchPairItem("u91_s1_p1_m10_2", "表现", "biǎoxiàn", "performa panggung"),
            MatchPairItem("u91_s1_p1_m10_3", "排练", "páiliàn", "latihan pentas"),
            MatchPairItem("u91_s1_p1_m10_4", "出色", "chūsè", "luar biasa")
        )
    )
)

val bab91Stage1Part2Exercises = listOf(
    Exercise(
        id = "u91_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不断",
        targetPinyin = "búduàn",
        targetTranslation = "terus-menerus",
        correctAnswer = "terus-menerus",
        audioToSpeak = "不断",
        pictureOptions = listOf(
            PictureOption("u91_s1_p2_opt1_1", "terus-menerus", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u91_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u91_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u91_s1_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u91_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertunjukan selesai, tepuk tangan meriah dari penonton terdengar terus-menerus.",
        targetHanzi = "演出 结束 后 ， 台下 掌声 不断 响起 。",
        targetPinyin = "Yǎnchū jiéshù hòu , táixià zhǎngshēng búduàn xiǎngqǐ .",
        wordChips = listOf("演出:Yǎnchū", "结束:jiéshù", "后:hòu", "，:,", "台下:táixià", "掌声:zhǎngshēng", "不断:búduàn", "响起:xiǎngqǐ", "。:."),
        correctAnswer = "演出,结束,后,，,台下,掌声,不断,响起,。",
        audioToSpeak = "演出结束后，台下掌声不断响起。"
    ),

    Exercise(
        id = "u91_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s1_p2_m3_1", "不断", "búduàn", "terus-menerus"),
            MatchPairItem("u91_s1_p2_m3_2", "电视剧", "diànshìjù", "drama televisi"),
            MatchPairItem("u91_s1_p2_m3_3", "剧情", "jùqíng", "alur cerita"),
            MatchPairItem("u91_s1_p2_m3_4", "部", "bù", "satuan film/drama")
        )
    ),

    Exercise(
        id = "u91_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terus-menerus",
        sentenceWithBlank = "不断 (________)",
        targetHanzi = "不断",
        targetPinyin = "búduàn",
        correctAnswer = "buduan",
        keyboardKeys = listOf("b", "u", "d", "a", "n", "e", "i", "o", "g", "c", "h", "k"),
        audioToSpeak = "不断"
    ),

    Exercise(
        id = "u91_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Drama TV sejarah ini tidak hanya gambarnya indah, tetapi alurnya sangat menyentuh.",
        targetHanzi = "这 部 电视剧 不仅 画面 优美 ， 而且 剧情 很 感人 。",
        targetPinyin = "Zhè bù diànshìjù bùjǐn huàmiàn yōuměi , érqiě jùqíng hěn gǎnrén .",
        wordChips = listOf("这:Zhè", "部:bù", "电视剧:diànshìjù", "不仅:bùjǐn", "画面:huàmiàn", "优美:yōuměi", "，:,", "而且:érqiě", "剧情:jùqíng", "很:hěn", "感人:gǎnrén", "。:."),
        correctAnswer = "这,部,电视剧,不仅,画面,优美,，,而且,剧情,很,感人,。",
        illustrationRes = 0,
        audioToSpeak = "这部电视剧不仅画面优美，而且剧情很感人。"
    ),

    Exercise(
        id = "u91_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 最近 每晚 都 在 追 这 部 热门 电视剧 。",
        targetPinyin = "Māma zuìjìn měiwǎn dōu zài zhuī zhè bù rèmén diànshìjù .",
        targetTranslation = "Belakangan ini ibu setiap malam mengikuti drama TV populer ini.",
        correctAnswer = "Māma zuìjìn měiwǎn dōu zài zhuī zhè bù rèmén diànshìjù .\n妈妈 最近 每晚 都 在 追 这 部 热门 电视剧 。",
        options = listOf(
            "Māma zuìjìn měiwǎn dōu zài zhuī zhè bù rèmén diànshìjù .\n妈妈 最近 每晚 都 在 追 这 部 热门 电视剧 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 。",
            "Wǒmen bān míngtiān xiàwǔ yào qù cānguān kējìguǎn .\n我们 班 明天 下午 要 去 参观 科技馆 。"
        ),
        audioToSpeak = "妈妈最近每晚都在追这部热门电视剧。"
    ),

    Exercise(
        id = "u91_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电视剧",
        targetPinyin = "diànshìjù",
        targetTranslation = "drama televisi",
        correctAnswer = "drama televisi",
        audioToSpeak = "电视剧",
        pictureOptions = listOf(
            PictureOption("u91_s1_p2_opt7_1", "drama televisi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u91_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u91_s1_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u91_s1_p2_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u91_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "drama televisi",
        sentenceWithBlank = "电视剧 (________)",
        targetHanzi = "电视剧",
        targetPinyin = "diànshìjù",
        correctAnswer = "dianshiju",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "j", "u", "e", "o", "g", "b"),
        audioToSpeak = "电视剧"
    ),

    Exercise(
        id = "u91_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya dengan terus berlatih tanpa henti, kemampuan akting dapat meningkat pesat.",
        targetHanzi = "只有 不断 练习 ， 演技 才 会 越来越 好 。",
        targetPinyin = "Zhǐyǒu búduàn liànxí , yǎnjì cái huì yuèláiyuè hǎo .",
        wordChips = listOf("只有:Zhǐyǒu", "不断:búduàn", "练习:liànxí", "，:,", "演技:yǎnjì", "才:cái", "会:huì", "越来越:yuèláiyuè", "好:hǎo", "。:."),
        correctAnswer = "只有,不断,练习,，,演技,才,会,越来越,好,。",
        audioToSpeak = "只有不断练习，演技才会越来越好。"
    ),

    Exercise(
        id = "u91_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s1_p2_m10_1", "不断", "búduàn", "tiada henti"),
            MatchPairItem("u91_s1_p2_m10_2", "电视剧", "diànshìjù", "serial TV"),
            MatchPairItem("u91_s1_p2_m10_3", "感人", "gǎnrén", "menyentuh hati"),
            MatchPairItem("u91_s1_p2_m10_4", "演技", "yǎnjì", "kemampuan akting")
        )
    )
)
