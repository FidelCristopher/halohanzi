package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 257 - Stage 3: Karya Tulis, Literatur & Ilmu Pengetahuan
 * Kosakata: 著作 (zhùzuò), 文献 (wénxiàn), 学问 (xuéwen)
 */

val bab257Stage3Part1Exercises = listOf(
    Exercise(
        id = "u257_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这位老教授一生出版了多部学术著作",
        targetPinyin = "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò",
        targetTranslation = "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.",
        dialogueSpeakerText = "写毕业论文需要查阅大量中英文文献",
        dialogueSpeakerPinyin = "Xiě bìyè lùnwén xūyào cháyuè dàliàng ZhōngYīngwén wénxiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("出版:chūbǎn", "著作:zhùzuò", "多部:duōbù", "了:le", "一生:yìshēng", "学术:xuéshù", "这位老:Zhèwèilǎo", "教授:jiàoshòu"),
        correctAnswer = "这位老,教授,一生,出版,了,多部,学术,著作",
        audioToSpeak = "这位老教授一生出版了多部学术著作。"
    ),
    Exercise(
        id = "u257_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "写毕业论文需要查阅大量中英文文献",
        targetPinyin = "Xiě bìyè lùnwén xūyào cháyuè dàliàng ZhōngYīngwén wénxiàn",
        targetTranslation = "Menulis skripsi perlu menelusuri banyak literatur Mandarin dan Inggris.",
        dialogueSpeakerText = "这位老教授一生出版了多部学术著作",
        dialogueSpeakerPinyin = "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("文献:wénxiàn", "需要:xūyào", "毕业:bìyè", "论文:lùnwén", "中英文:ZhōngYīngwén", "查阅:cháyuè", "写:Xiě", "大量:dàliàng"),
        correctAnswer = "写,毕业,论文,需要,查阅,大量,中英文,文献",
        audioToSpeak = "写毕业论文需要查阅大量中英文文献。"
    ),
    Exercise(
        id = "u257_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这位老教授一生出版了多部学术著作",
        targetPinyin = "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò",
        targetTranslation = "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.",
        sentenceWithBlank = "____ 教授 一生 出版 了 多部 学术 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这位老:Zhèwèilǎo", "著作:zhùzuò", "出版:chūbǎn", "多部:duōbù"),
        correctAnswer = "这位老,著作",
        audioToSpeak = "这位老教授一生出版了多部学术著作。"
    ),
    Exercise(
        id = "u257_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "写毕业论文需要查阅大量中英文文献",
        targetPinyin = "Xiě bìyè lùnwén xūyào cháyuè dàliàng ZhōngYīngwén wénxiàn",
        targetTranslation = "Menulis skripsi perlu menelusuri banyak literatur Mandarin dan Inggris.",
        sentenceWithBlank = "____ 毕业 论文 需要 查阅 大量 中英文 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("写:Xiě", "文献:wénxiàn", "需要:xūyào", "毕业:bìyè"),
        correctAnswer = "写,文献",
        audioToSpeak = "写毕业论文需要查阅大量中英文文献。"
    ),
    Exercise(
        id = "u257_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "著作",
        targetPinyin = "zhùzuò",
        targetTranslation = "karya tulis / buku ilmiah",
        correctAnswer = "karya tulis / buku ilmiah",
        audioToSpeak = "著作",
        pictureOptions = listOf(
            PictureOption("u257_s3_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u257_s3_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u257_s3_p1_p1_1", "karya tulis / buku ilmiah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s3_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u257_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文献",
        targetPinyin = "wénxiàn",
        targetTranslation = "literatur / referensi",
        correctAnswer = "literatur / referensi",
        audioToSpeak = "文献",
        pictureOptions = listOf(
            PictureOption("u257_s3_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u257_s3_p1_p2_1", "literatur / referensi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u257_s3_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u257_s3_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u257_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u257_s3_p1_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u257_s3_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u257_s3_p1_q3_pc1_opt4", "puisi klasik", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s3_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u257_s3_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u257_s3_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u257_s3_p1_q3_pc2_opt2", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s3_p1_q3_1", "著作", "zhùzuò", "karya tulis / buku ilmiah"),
            MatchPairItem("u257_s3_p1_q3_2", "文献", "wénxiàn", "literatur / referensi"),
            MatchPairItem("u257_s3_p1_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s3_p1_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karya tulis / buku ilmiah",
        sentenceWithBlank = "著作 (________)",
        targetHanzi = "著作",
        targetPinyin = "zhùzuò",
        correctAnswer = "zhuzuo",
        keyboardKeys = listOf("z", "h", "u", "o", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "著作"
    ),
    Exercise(
        id = "u257_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "literatur / referensi",
        sentenceWithBlank = "文献 (________)",
        targetHanzi = "文献",
        targetPinyin = "wénxiàn",
        correctAnswer = "wenxian",
        keyboardKeys = listOf("w", "e", "n", "x", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "文献"
    ),
    Exercise(
        id = "u257_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位老 教授 一生 出版 了 多部 学术 著作",
        targetPinyin = "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò",
        targetTranslation = "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.",
        options = listOf(
            "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.",
        audioToSpeak = "这位老教授一生出版了多部学术著作。"
    ),
    Exercise(
        id = "u257_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写 毕业 论文 需要 查阅 大量 中英文 文献",
        targetPinyin = "Xiě bìyè lùnwén xūyào cháyuè dàliàng ZhōngYīngwén wénxiàn",
        targetTranslation = "Menulis skripsi perlu menelusuri banyak literatur Mandarin dan Inggris.",
        options = listOf(
            "Menulis skripsi perlu menelusuri banyak literatur Mandarin dan Inggris.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menulis skripsi perlu menelusuri banyak literatur Mandarin dan Inggris.",
        audioToSpeak = "写毕业论文需要查阅大量中英文文献。"
    ),
    Exercise(
        id = "u257_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位老 教授 一生 出版 了 多部 学术 著作",
        targetPinyin = "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò",
        targetTranslation = "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.",
        sentenceWithBlank = "Profesor senior ini menerbitkan banyak ________ ilmiah sepanjang hidupnya.",
        options = listOf("prosa", "puisi klasik", "karya tulis", "puisi"),
        correctAnswer = "karya tulis",
        audioToSpeak = "这位老教授一生出版了多部学术著作。"
    ),
    Exercise(
        id = "u257_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.",
        targetHanzi = "这位老 教授 一生 出版 了 多部 学术 著作",
        targetPinyin = "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò",
        wordChips = listOf("出版:chūbǎn", "著作:zhùzuò", "多部:duōbù", "了:le", "一生:yìshēng", "学术:xuéshù", "这位老:Zhèwèilǎo", "教授:jiàoshòu"),
        correctAnswer = "这位老,教授,一生,出版,了,多部,学术,著作",
        illustrationRes = 0,
        audioToSpeak = "这位老教授一生出版了多部学术著作。"
    ),
    Exercise(
        id = "u257_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menulis skripsi perlu menelusuri banyak literatur Mandarin dan Inggris.",
        targetHanzi = "写 毕业 论文 需要 查阅 大量 中英文 文献",
        targetPinyin = "Xiě bìyè lùnwén xūyào cháyuè dàliàng ZhōngYīngwén wénxiàn",
        wordChips = listOf("文献:wénxiàn", "需要:xūyào", "毕业:bìyè", "论文:lùnwén", "中英文:ZhōngYīngwén", "查阅:cháyuè", "写:Xiě", "大量:dàliàng"),
        correctAnswer = "写,毕业,论文,需要,查阅,大量,中英文,文献",
        audioToSpeak = "写毕业论文需要查阅大量中英文文献。"
    )
)

val bab257Stage3Part2Exercises = listOf(
    Exercise(
        id = "u257_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文献",
        targetPinyin = "wénxiàn",
        targetTranslation = "literatur / referensi",
        correctAnswer = "literatur / referensi",
        audioToSpeak = "文献",
        pictureOptions = listOf(
            PictureOption("u257_s3_p2_p1_1", "literatur / referensi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u257_s3_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u257_s3_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u257_s3_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u257_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学问",
        targetPinyin = "xuéwen",
        targetTranslation = "ilmu pengetahuan",
        correctAnswer = "ilmu pengetahuan",
        audioToSpeak = "学问",
        pictureOptions = listOf(
            PictureOption("u257_s3_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u257_s3_p2_p2_1", "ilmu pengetahuan", "", R.drawable.art_edu_study, true),
            PictureOption("u257_s3_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u257_s3_p2_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u257_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s3_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u257_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u257_s3_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u257_s3_p2_q3_pc1_opt1", "puisi klasik", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s3_p2_q3_pc2_opt2", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s3_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u257_s3_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u257_s3_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u257_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s3_p2_q3_1", "文献", "wénxiàn", "literatur / referensi"),
            MatchPairItem("u257_s3_p2_q3_2", "学问", "xuéwen", "ilmu pengetahuan"),
            MatchPairItem("u257_s3_p2_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s3_p2_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "literatur / referensi",
        sentenceWithBlank = "文献 (________)",
        targetHanzi = "文献",
        targetPinyin = "wénxiàn",
        correctAnswer = "wenxian",
        keyboardKeys = listOf("w", "e", "n", "x", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "文献"
    ),
    Exercise(
        id = "u257_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ilmu pengetahuan",
        sentenceWithBlank = "学问 (________)",
        targetHanzi = "学问",
        targetPinyin = "xuéwen",
        correctAnswer = "xuewen",
        keyboardKeys = listOf("x", "u", "e", "w", "n", "a", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "学问"
    ),
    Exercise(
        id = "u257_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别看 做菜 简单 其实 里面 学问 很大",
        targetPinyin = "Biékàn zuòcài jiǎndān qíshí lǐmiàn xuéwen hěndà",
        targetTranslation = "Jangan anggap memasak itu mudah, sebenarnya ilmunya sangat dalam.",
        options = listOf(
            "Jangan anggap memasak itu mudah, sebenarnya ilmunya sangat dalam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan anggap memasak itu mudah, sebenarnya ilmunya sangat dalam.",
        audioToSpeak = "别看做菜简单其实里面学问很大。"
    ),
    Exercise(
        id = "u257_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图书馆 保存 着 许多 珍贵的 历史 文献",
        targetPinyin = "Túshūguǎn bǎocún zhe xǔduō zhēnguìde lìshǐ wénxiàn",
        targetTranslation = "Perpustakaan menyimpan banyak dokumen literatur sejarah berharga.",
        options = listOf(
            "Perpustakaan menyimpan banyak dokumen literatur sejarah berharga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perpustakaan menyimpan banyak dokumen literatur sejarah berharga.",
        audioToSpeak = "图书馆保存着许多珍贵的历史文献。"
    ),
    Exercise(
        id = "u257_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "别看 做菜 简单 其实 里面 学问 很大",
        targetPinyin = "Biékàn zuòcài jiǎndān qíshí lǐmiàn xuéwen hěndà",
        targetTranslation = "Jangan anggap memasak itu mudah, sebenarnya ilmunya sangat dalam.",
        sentenceWithBlank = "Arti dari 「文献」 adalah ________.",
        options = listOf("puisi klasik", "literatur", "prosa", "puisi"),
        correctAnswer = "literatur",
        audioToSpeak = "别看做菜简单其实里面学问很大。"
    ),
    Exercise(
        id = "u257_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan anggap memasak itu mudah, sebenarnya ilmunya sangat dalam.",
        targetHanzi = "别看 做菜 简单 其实 里面 学问 很大",
        targetPinyin = "Biékàn zuòcài jiǎndān qíshí lǐmiàn xuéwen hěndà",
        wordChips = listOf("学问:xuéwen", "里面:lǐmiàn", "做菜:zuòcài", "简单:jiǎndān", "很大:hěndà", "别看:Biékàn", "其实:qíshí"),
        correctAnswer = "别看,做菜,简单,其实,里面,学问,很大",
        illustrationRes = 0,
        audioToSpeak = "别看做菜简单其实里面学问很大。"
    ),
    Exercise(
        id = "u257_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perpustakaan menyimpan banyak dokumen literatur sejarah berharga.",
        targetHanzi = "图书馆 保存 着 许多 珍贵的 历史 文献",
        targetPinyin = "Túshūguǎn bǎocún zhe xǔduō zhēnguìde lìshǐ wénxiàn",
        wordChips = listOf("历史:lìshǐ", "图书馆:Túshūguǎn", "保存:bǎocún", "文献:wénxiàn", "着:zhe", "许多:xǔduō", "珍贵的:zhēnguìde"),
        correctAnswer = "图书馆,保存,着,许多,珍贵的,历史,文献",
        audioToSpeak = "图书馆保存着许多珍贵的历史文献。"
    )
)
