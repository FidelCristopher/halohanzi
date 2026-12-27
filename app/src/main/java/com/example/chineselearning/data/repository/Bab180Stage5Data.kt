package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage5Part1Exercises = listOf(
    Exercise(
        id = "u180_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整体",
        targetPinyin = "zhěngtǐ",
        targetTranslation = "keseluruhan",
        correctAnswer = "keseluruhan",
        audioToSpeak = "整体",
        pictureOptions = listOf(
            PictureOption("u180_s5_p1_opt1_1", "keseluruhan", "", R.drawable.art_fam_home, true),
            PictureOption("u180_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u180_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u180_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支",
        targetPinyin = "zhī",
        targetTranslation = "batang (pena) / regu",
        correctAnswer = "batang (pena) / regu",
        audioToSpeak = "支",
        pictureOptions = listOf(
            PictureOption("u180_s5_p1_opt2_1", "batang (pena) / regu", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u180_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u180_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u180_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u180_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s5_p1_m3_1", "整体", "zhěngtǐ", "keseluruhan"),
            MatchPairItem("u180_s5_p1_m3_2", "支", "zhī", "batang (pena) / regu"),
            MatchPairItem("u180_s5_p1_m3_3", "总数", "zǒngshù", "jumlah total"),
            MatchPairItem("u180_s5_p1_m3_4", "总体", "zǒngtǐ", "secara umum / keseluruhan")
        )
    ),

    Exercise(
        id = "u180_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keseluruhan",
        sentenceWithBlank = "整体 (________)",
        targetHanzi = "整体",
        targetPinyin = "zhěngtǐ",
        correctAnswer = "zhengti",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "t", "i", "a", "o", "u", "s", "l"),
        audioToSpeak = "整体"
    ),

    Exercise(
        id = "u180_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batang (pena) / regu",
        sentenceWithBlank = "支 (________)",
        targetHanzi = "支",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "支"
    ),

    Exercise(
        id = "u180_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 整体 上 看 ， 这 份 设计 方案 非常 协调 。",
        targetPinyin = "Cóng zhěngtǐ shàng kàn , zhè fèn shèjì fāng'àn fēicháng xiétiáo .",
        targetTranslation = "Dilihat secara keseluruhan, rancangan desain ini sangat serasi.",
        correctAnswer = "Dilihat secara keseluruhan, rancangan desain ini sangat serasi.",
        audioToSpeak = "从整体上看，这份设计方案非常协调。",
        options = listOf(
            "Dilihat secara keseluruhan, rancangan desain ini sangat serasi.",
            "Boleh saya pinjam sebatang pena untuk tanda tangan?",
            "Jumlah total peserta tahun ini melebihi lima ratus orang.",
            "Secara umum, perjalanan wisata kami berjalan sangat lancar."
        )
    ),

    Exercise(
        id = "u180_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请问 可以 借 我 一 支 签字笔 用 一下 吗 ？",
        targetPinyin = "Qǐngwèn kěyǐ jiè wǒ yì zhī qiānzìbǐ yòng yíxià ma ?",
        targetTranslation = "Permisi, boleh saya pinjam sebatang pulpen sebentar?",
        correctAnswer = "Permisi, boleh saya pinjam sebatang pulpen sebentar?",
        illustrationRes = 0,
        audioToSpeak = "请问可以借我一支签字笔用一下吗？",
        options = listOf(
            "Permisi, boleh saya pinjam sebatang pulpen sebentar?",
            "Kualitas keseluruhan film ini patut diacungi jempol.",
            "Jumlah total buku di perpustakaan ini terus bertambah.",
            "Secara umum, kondisi cuaca minggu ini cukup bersahabat."
        )
    ),

    Exercise(
        id = "u180_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kekuatan keseluruhan tim meningkat pesat dibanding tahun lalu.",
        targetHanzi = "团队 的 整体 实力 比 去年 提升 了 很多 。",
        targetPinyin = "Tuánduì de zhěngtǐ shílì bǐ qùnián tíshēng le hěnduō .",
        wordChips = listOf("团队:Tuánduì", "的:de", "整体:zhěngtǐ", "实力:shílì", "比:bǐ", "去年:qùnián", "提升:tíshēng", "了:le", "很多:hěnduō", "。:."),
        correctAnswer = "团队,的,整体,实力,比,去年,提升,了,很多,。",
        illustrationRes = 0,
        audioToSpeak = "团队的整体实力比去年提升了很多。"
    ),

    Exercise(
        id = "u180_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami membentuk satu regu sukarelawan yang penuh semangat.",
        targetHanzi = "我们 组建 了 一 支 充满 活力 的 志愿 队伍 。",
        targetPinyin = "Wǒmen zǔjiàn le yì zhī chōngmǎn huólì de zhìyuàn duìwu .",
        wordChips = listOf("我们:Wǒmen", "组建:zǔjiàn", "了:le", "一:yì", "支:zhī", "充满:chōngmǎn", "活力:huólì", "的:de", "志愿:zhìyuàn", "队伍:duìwu", "。:."),
        correctAnswer = "我们,组建,了,一,支,充满,活力,的,志愿,队伍,。",
        audioToSpeak = "我们组建了一支充满活力的志愿队伍。"
    ),

    Exercise(
        id = "u180_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah selesai direnovasi, gaya keseluruhan kamar terasa sangat hangat.",
        targetHanzi = "装修 完 以后 ， 房间 的 整体 风格 很 温馨 。",
        targetPinyin = "Zhuāngxiū wán yǐhòu , fángjiān de zhěngtǐ fēnggé hěn wēnxīn .",
        wordChips = listOf("装修:Zhuāngxiū", "完:wán", "以后:yǐhòu", "，:,", "房间:fángjiān", "的:de", "整体:zhěngtǐ", "风格:fēnggé", "很:hěn", "温馨:wēnxīn", "。:."),
        correctAnswer = "装修,完,以后,，,房间,的,整体,风格,很,温馨,。",
        audioToSpeak = "装修完以后，房间的整体风格很温馨。"
    )
)

val bab180Stage5Part2Exercises = listOf(
    Exercise(
        id = "u180_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总数",
        targetPinyin = "zǒngshù",
        targetTranslation = "jumlah total",
        correctAnswer = "jumlah total",
        audioToSpeak = "总数",
        pictureOptions = listOf(
            PictureOption("u180_s5_p2_opt1_1", "jumlah total", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u180_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u180_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u180_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u180_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总体",
        targetPinyin = "zǒngtǐ",
        targetTranslation = "secara umum / keseluruhan",
        correctAnswer = "secara umum / keseluruhan",
        audioToSpeak = "总体",
        pictureOptions = listOf(
            PictureOption("u180_s5_p2_opt2_1", "secara umum / keseluruhan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u180_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u180_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u180_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u180_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s5_p2_m3_1", "整体", "zhěngtǐ", "keseluruhan"),
            MatchPairItem("u180_s5_p2_m3_2", "支", "zhī", "batang (pena) / regu"),
            MatchPairItem("u180_s5_p2_m3_3", "总数", "zǒngshù", "jumlah total"),
            MatchPairItem("u180_s5_p2_m3_4", "总体", "zǒngtǐ", "secara umum / keseluruhan")
        )
    ),

    Exercise(
        id = "u180_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah total",
        sentenceWithBlank = "总数 (________)",
        targetHanzi = "总数",
        targetPinyin = "zǒngshù",
        correctAnswer = "zongshu",
        keyboardKeys = listOf("z", "o", "n", "g", "s", "h", "u", "a", "e", "i", "t", "l"),
        audioToSpeak = "总数"
    ),

    Exercise(
        id = "u180_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara umum / keseluruhan",
        sentenceWithBlank = "总体 (________)",
        targetHanzi = "总体",
        targetPinyin = "zǒngtǐ",
        correctAnswer = "zongti",
        keyboardKeys = listOf("z", "o", "n", "g", "t", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "总体"
    ),

    Exercise(
        id = "u180_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 统计 一下 今天 签到 人员 的 总数 。",
        targetPinyin = "Qǐng tǒngjì yíxià jīntiān qiāndào rényuán de zǒngshù .",
        targetTranslation = "Tolong hitung jumlah total peserta yang sudah absen hari ini.",
        correctAnswer = "Tolong hitung jumlah total peserta yang sudah absen hari ini.",
        audioToSpeak = "请统计一下今天签到人员的总数。",
        options = listOf(
            "Tolong hitung jumlah total peserta yang sudah absen hari ini.",
            "Secara umum, nilai ujian kelas kami cukup memuaskan.",
            "Desain keseluruhan taman ini sangat ramah anak.",
            "Ia membawa tiga batang pensil warna ke sekolah."
        )
    ),

    Exercise(
        id = "u180_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "总体 来说 ， 这 次 合作 给 双方 都 带来 了 收获 。",
        targetPinyin = "Zǒngtǐ láishuō , zhè cì hézuò gěi shuāngfāng dōu dàilái le shōuhuò .",
        targetTranslation = "Secara umum, kerja sama kali ini membawa hasil bagi kedua belah pihak.",
        correctAnswer = "Secara umum, kerja sama kali ini membawa hasil bagi kedua belah pihak.",
        illustrationRes = 0,
        audioToSpeak = "总体来说，这次合作给双方都带来了收获。",
        options = listOf(
            "Secara umum, kerja sama kali ini membawa hasil bagi kedua belah pihak.",
            "Jumlah total tiket yang terjual sudah mencapai target.",
            "Kita harus memperhatikan kepentingan keseluruhan tim.",
            "Regu penyelamat segera menuju lokasi bencana."
        )
    ),

    Exercise(
        id = "u180_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumlah total koleksi buku perpustakaan ini melebihi seratus ribu jilid.",
        targetHanzi = "这个 图书馆 的 藏书 总数 超过 了 十万 册 。",
        targetPinyin = "Zhège túshūguǎn de cángshū zǒngshù chāoguò le shíwàn cè .",
        wordChips = listOf("这个:Zhège", "图书馆:túshūguǎn", "的:de", "藏书:cángshū", "总数:zǒngshù", "超过:chāoguò", "了:le", "十万:shíwàn", "册:cè", "。:."),
        correctAnswer = "这个,图书馆,的,藏书,总数,超过,了,十万,册,。",
        illustrationRes = 0,
        audioToSpeak = "这个图书馆的藏书总数超过了十万册。"
    ),

    Exercise(
        id = "u180_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun ada sedikit kendala kecil, secara umum tetap sangat lancar.",
        targetHanzi = "虽然 遇到 了 点 小 插曲 ， 但 总体 还是 很 顺利 。",
        targetPinyin = "Suīrán yùdào le diǎn xiǎo chāqǔ , dàn zǒngtǐ háishì hěn shùnlì .",
        wordChips = listOf("虽然:Suīrán", "遇到:yùdào", "了:le", "点:diǎn", "小:xiǎo", "插曲:chāqǔ", "，:,", "但:dàn", "总体:zǒngtǐ", "还是:háishì", "很:hěn", "顺利:shùnlì", "。:."),
        correctAnswer = "虽然,遇到,了,点,小,插曲,，,但,总体,还是,很,顺利,。",
        audioToSpeak = "虽然遇到了点小插曲，但总体还是很顺利。"
    ),

    Exercise(
        id = "u180_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong susun dulu sebuah rencana kegiatan secara keseluruhan.",
        targetHanzi = "请 先 制定 一 个 总体 的 活动 规划 。",
        targetPinyin = "Qǐng xiān zhìdìng yí ge zǒngtǐ de huódòng guīhuà .",
        wordChips = listOf("请:Qǐng", "先:xiān", "制定:zhìdìng", "一:yí", "个:ge", "总体:zǒngtǐ", "的:de", "活动:huódòng", "规划:guīhuà", "。:."),
        correctAnswer = "请,先,制定,一,个,总体,的,活动,规划,。",
        audioToSpeak = "请先制定一个总体的活动规划。"
    )
)
