package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage3Part1Exercises = listOf(
    Exercise(
        id = "u173_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图画",
        targetPinyin = "túhuà",
        targetTranslation = "gambar / lukisan",
        correctAnswer = "gambar / lukisan",
        audioToSpeak = "图画",
        pictureOptions = listOf(
            PictureOption("u173_s3_p1_opt1_1", "gambar / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u173_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u173_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u173_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文学",
        targetPinyin = "wénxué",
        targetTranslation = "sastra",
        correctAnswer = "sastra",
        audioToSpeak = "文学",
        pictureOptions = listOf(
            PictureOption("u173_s3_p1_opt2_1", "sastra", "", R.drawable.art_edu_study, true),
            PictureOption("u173_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u173_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u173_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s3_p1_m3_1", "图画", "túhuà", "gambar / lukisan"),
            MatchPairItem("u173_s3_p1_m3_2", "文学", "wénxué", "sastra"),
            MatchPairItem("u173_s3_p1_m3_3", "舞蹈", "wǔdǎo", "tarian"),
            MatchPairItem("u173_s3_p1_m3_4", "武术", "wǔshù", "seni bela diri")
        )
    ),

    Exercise(
        id = "u173_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gambar / lukisan",
        sentenceWithBlank = "图画 (________)",
        targetHanzi = "图画",
        targetPinyin = "túhuà",
        correctAnswer = "tuhua",
        keyboardKeys = listOf("t", "u", "h", "a", "e", "i", "o", "n", "g", "s", "l", "m"),
        audioToSpeak = "图画"
    ),

    Exercise(
        id = "u173_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sastra",
        sentenceWithBlank = "文学 (________)",
        targetHanzi = "文学",
        targetPinyin = "wénxué",
        correctAnswer = "wenxue",
        keyboardKeys = listOf("w", "e", "n", "x", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "文学"
    ),

    Exercise(
        id = "u173_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 儿童 书 里 有 很多 色彩 丰富 的 图画 。",
        targetPinyin = "Zhè běn értóng shū lǐ yǒu hěnduō sècǎi fēngfù de túhuà .",
        targetTranslation = "Di dalam buku anak ini ada banyak gambar yang penuh warna.",
        correctAnswer = "Di dalam buku anak ini ada banyak gambar yang penuh warna.",
        audioToSpeak = "这本儿童书里有很多色彩丰富的图画。",
        options = listOf(
            "Di dalam buku anak ini ada banyak gambar yang penuh warna.",
            "Ia gemar membaca karya sastra klasik dari berbagai negara.",
            "Pertunjukan tarian tradisional itu memukau semua penonton.",
            "Banyak orang asing tertarik belajar seni bela diri Tiongkok."
        )
    ),

    Exercise(
        id = "u173_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 大学 时 学 的 专业 是 中国 现代 文学 。",
        targetPinyin = "Tā dàxué shí xué de zhuānyè shì Zhōngguó xiàndài wénxué .",
        targetTranslation = "Jurusan yang ia ambil saat kuliah adalah sastra modern Tiongkok.",
        correctAnswer = "Jurusan yang ia ambil saat kuliah adalah sastra modern Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "她大学时学的专业是中国现代文学。",
        options = listOf(
            "Jurusan yang ia ambil saat kuliah adalah sastra modern Tiongkok.",
            "Anak-anak menempelkan gambar hasil karya mereka di dinding.",
            "Gerakan tarian itu sangat luwes dan anggun.",
            "Berlatih seni bela diri membuat tubuh lebih bugar."
        )
    ),

    Exercise(
        id = "u173_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak itu mengungkapkan isi pikirannya melalui gambar.",
        targetHanzi = "孩子 用 图画 表达 了 自己 内心 的 想法 。",
        targetPinyin = "Háizi yòng túhuà biǎodá le zìjǐ nèixīn de xiǎngfǎ .",
        wordChips = listOf("孩子:Háizi", "用:yòng", "图画:túhuà", "表达:biǎodá", "了:le", "自己:zìjǐ", "内心:nèixīn", "的:de", "想法:xiǎngfǎ", "。:."),
        correctAnswer = "孩子,用,图画,表达,了,自己,内心,的,想法,。",
        illustrationRes = 0,
        audioToSpeak = "孩子用图画表达了自己内心的想法。"
    ),

    Exercise(
        id = "u173_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya sastra yang bermutu dapat memberi inspirasi mendalam bagi pembaca.",
        targetHanzi = "优秀 的 文学 作品 能 给 读者 带来 深刻 的 启发 。",
        targetPinyin = "Yōuxiù de wénxué zuòpǐn néng gěi dúzhě dàilái shēnkè de qǐfā .",
        wordChips = listOf("优秀:Yōuxiù", "的:de", "文学:wénxué", "作品:zuòpǐn", "能:néng", "给:gěi", "读者:dúzhě", "带来:dàilái", "深刻:shēnkè", "的:de", "启发:qǐfā", "。:."),
        correctAnswer = "优秀,的,文学,作品,能,给,读者,带来,深刻,的,启发,。",
        audioToSpeak = "优秀的文学作品能给读者带来深刻的启发。"
    ),

    Exercise(
        id = "u173_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia biasanya suka jalan-jalan ke toko buku, terutama suka membeli buku sastra.",
        targetHanzi = "他 平时 喜欢 逛 书店 ， 特别 爱 买 文学 类 书籍 。",
        targetPinyin = "Tā píngshí xǐhuan guàng shūdiàn , tèbié ài mǎi wénxué lèi shūjí .",
        wordChips = listOf("他:Tā", "平时:píngshí", "喜欢:xǐhuan", "逛:guàng", "书店:shūdiàn", "，:,", "特别:tèbié", "爱:ài", "买:mǎi", "文学:wénxué", "类:lèi", "书籍:shūjí", "。:."),
        correctAnswer = "他,平时,喜欢,逛,书店,，,特别,爱,买,文学,类,书籍,。",
        audioToSpeak = "他平时喜欢逛书店，特别爱买文学类书籍。"
    )
)

val bab173Stage3Part2Exercises = listOf(
    Exercise(
        id = "u173_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舞蹈",
        targetPinyin = "wǔdǎo",
        targetTranslation = "tarian",
        correctAnswer = "tarian",
        audioToSpeak = "舞蹈",
        pictureOptions = listOf(
            PictureOption("u173_s3_p2_opt1_1", "tarian", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u173_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u173_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u173_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u173_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "武术",
        targetPinyin = "wǔshù",
        targetTranslation = "seni bela diri",
        correctAnswer = "seni bela diri",
        audioToSpeak = "武术",
        pictureOptions = listOf(
            PictureOption("u173_s3_p2_opt2_1", "seni bela diri", "", R.drawable.art_med_healthy, true),
            PictureOption("u173_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u173_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u173_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s3_p2_m3_1", "图画", "túhuà", "gambar / lukisan"),
            MatchPairItem("u173_s3_p2_m3_2", "文学", "wénxué", "sastra"),
            MatchPairItem("u173_s3_p2_m3_3", "舞蹈", "wǔdǎo", "tarian"),
            MatchPairItem("u173_s3_p2_m3_4", "武术", "wǔshù", "seni bela diri")
        )
    ),

    Exercise(
        id = "u173_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tarian",
        sentenceWithBlank = "舞蹈 (________)",
        targetHanzi = "舞蹈",
        targetPinyin = "wǔdǎo",
        correctAnswer = "wudao",
        keyboardKeys = listOf("w", "u", "d", "a", "o", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "舞蹈"
    ),

    Exercise(
        id = "u173_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seni bela diri",
        sentenceWithBlank = "武术 (________)",
        targetHanzi = "武术",
        targetPinyin = "wǔshù",
        correctAnswer = "wushu",
        keyboardKeys = listOf("w", "u", "s", "h", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "武术"
    ),

    Exercise(
        id = "u173_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 支 民族 舞蹈 的 动作 既 优雅 又 有 力量 。",
        targetPinyin = "Zhè zhī mínzú wǔdǎo de dòngzuò jì yōuyǎ yòu yǒu lìliàng .",
        targetTranslation = "Gerakan tarian tradisional ini anggun sekaligus bertenaga.",
        correctAnswer = "Gerakan tarian tradisional ini anggun sekaligus bertenaga.",
        audioToSpeak = "这支民族舞蹈的动作既优雅又有力量。",
        options = listOf(
            "Gerakan tarian tradisional ini anggun sekaligus bertenaga.",
            "Ia berlatih seni bela diri di taman setiap pagi.",
            "Gambar di sampul majalah itu sangat menarik perhatian.",
            "Klub sastra kami mengadakan diskusi buku setiap bulan."
        )
    ),

    Exercise(
        id = "u173_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中国 武术 不仅 能 强身健体 ， 还 蕴含 着 哲学 思想 。",
        targetPinyin = "Zhōngguó wǔshù bùjǐn néng qiángshēnjiàntǐ , hái yùnhán zhe zhéxué sīxiǎng .",
        targetTranslation = "Seni bela diri Tiongkok tidak hanya menyehatkan tubuh, tetapi juga mengandung filosofi.",
        correctAnswer = "Seni bela diri Tiongkok tidak hanya menyehatkan tubuh, tetapi juga mengandung filosofi.",
        illustrationRes = 0,
        audioToSpeak = "中国武术不仅能强身健体，还蕴含着哲学思想。",
        options = listOf(
            "Seni bela diri Tiongkok tidak hanya menyehatkan tubuh, tetapi juga mengandung filosofi.",
            "Adik mengikuti kelas tarian setiap Sabtu sore.",
            "Buku bergambar ini cocok untuk anak prasekolah.",
            "Ia bercita-cita menjadi penulis sastra terkenal."
        )
    ),

    Exercise(
        id = "u173_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan sudah belajar menari selama lima tahun.",
        targetHanzi = "妹妹 已经 学习 舞蹈 五 年 了 。",
        targetPinyin = "Mèimei yǐjīng xuéxí wǔdǎo wǔ nián le .",
        wordChips = listOf("妹妹:Mèimei", "已经:yǐjīng", "学习:xuéxí", "舞蹈:wǔdǎo", "五:wǔ", "年:nián", "了:le", "。:."),
        correctAnswer = "妹妹,已经,学习,舞蹈,五,年,了,。",
        illustrationRes = 0,
        audioToSpeak = "妹妹已经学习舞蹈五年了。"
    ),

    Exercise(
        id = "u173_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adegan seni bela diri di dalam film itu diambil dengan sangat apik.",
        targetHanzi = "电影 里 的 武术 动作 拍 得 非常 精彩 。",
        targetPinyin = "Diànyǐng lǐ de wǔshù dòngzuò pāi de fēicháng jīngcǎi .",
        wordChips = listOf("电影:Diànyǐng", "里:lǐ", "的:de", "武术:wǔshù", "动作:dòngzuò", "拍:pāi", "得:de", "非常:fēicháng", "精彩:jīngcǎi", "。:."),
        correctAnswer = "电影,里,的,武术,动作,拍,得,非常,精彩,。",
        audioToSpeak = "电影里的武术动作拍得非常精彩。"
    ),

    Exercise(
        id = "u173_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak kecil ia berlatih seni bela diri tradisional bersama gurunya.",
        targetHanzi = "他 从小 跟着 师父 练习 传统 武术 。",
        targetPinyin = "Tā cóngxiǎo gēnzhe shīfu liànxí chuántǒng wǔshù .",
        wordChips = listOf("他:Tā", "从小:cóngxiǎo", "跟着:gēnzhe", "师父:shīfu", "练习:liànxí", "传统:chuántǒng", "武术:wǔshù", "。:."),
        correctAnswer = "他,从小,跟着,师父,练习,传统,武术,。",
        audioToSpeak = "他从小跟着师父练习传统武术。"
    )
)
