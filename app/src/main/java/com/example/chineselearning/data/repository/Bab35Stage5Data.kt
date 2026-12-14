package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab35Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (借 -> meminjam)
    Exercise(
        id = "u35_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "借",
        targetPinyin = "jiè",
        targetTranslation = "meminjam",
        correctAnswer = "meminjam",
        audioToSpeak = "借",
        pictureOptions = listOf(
            PictureOption("u35_s5_p1_opt1", "meminjam", "", R.drawable.art_two_friends, true),
            PictureOption("u35_s5_p1_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u35_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Saya ingin meminjam kamus darimu.)
    Exercise(
        id = "u35_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin meminjam kamus ini darimu sebentar.",
        targetHanzi = "我 想 向 你 借 这 本 字典 一下 。",
        targetPinyin = "Wǒ xiǎng xiàng nǐ jiè zhè běn zìdiǎn yíxià .",
        wordChips = listOf("我:wǒ", "想:xiǎng", "向:xiàng", "你:nǐ", "借:jiè", "这:zhè", "本:běn", "字典:zìdiǎn", "一下:yíxià", "。:."),
        correctAnswer = "我,想,向,你,借,这,本,字典,一下,。",
        audioToSpeak = "我想向你借这本字典一下。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Meminjam & Mengembalikan)
    Exercise(
        id = "u35_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p1_m1", "借", "jiè", "meminjam"),
            MatchPairItem("u35_s5_p1_m2", "还", "huán", "mengembalikan"),
            MatchPairItem("u35_s5_p1_m3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u35_s5_p1_m4", "字典", "zìdiǎn", "kamus")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (meminjam -> jiè)
    Exercise(
        id = "u35_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminjam",
        sentenceWithBlank = "借 (________)",
        targetHanzi = "借",
        targetPinyin = "jiè",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "借"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meminjam barang orang lain harus dikembalikan tepat waktu.",
        targetHanzi = "借 了 别人 的 东西 要 按时 还 给 他 。",
        targetPinyin = "Jiè le biérén de dōngxi yào ànshí huán gěi tā .",
        wordChips = listOf("借:jiè", "了:le", "别人:biérén", "的:de", "东西:dōngxi", "要:yào", "按时:ànshí", "还:huán", "给:gěi", "他:tā", "。:."),
        correctAnswer = "借,了,别人,的,东西,要,按时,还,给,他,。",
        illustrationRes = 0,
        audioToSpeak = "借了别人的东西要按时还给他。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 图书馆 借 的 书 昨天 还 了 。",
        targetPinyin = "Cóng túshūguǎn jiè de shū zuótiān huán le .",
        targetTranslation = "Buku yang dipinjam dari perpustakaan kemarin sudah dikembalikan.",
        correctAnswer = "Cóng túshūguǎn jiè de shū zuótiān huán le .\n从 图书馆 借 的 书 昨天 还 了 。",
        options = listOf(
            "Cóng túshūguǎn jiè de shū zuótiān huán le .\n从 图书馆 借 的 书 昨天 还 了 。",
            "Cóng lǎoshī jiè de zìdiǎn jīntiān huán le .\n从 老师 借 的 字典 今天 还 了 。",
            "Cóng péngyou jiè de zìxíngchē yǐjīng huán le .\n从 朋友 借 的 自行车 已经 还 了 。"
        ),
        audioToSpeak = "从图书馆借的书昨天还了。"
    ),

    // 7. Soal 7: Pilihan Gambar (还 -> mengembalikan)
    Exercise(
        id = "u35_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "还",
        targetPinyin = "huán",
        targetTranslation = "mengembalikan",
        correctAnswer = "mengembalikan",
        audioToSpeak = "还",
        pictureOptions = listOf(
            PictureOption("u35_s5_p1_opt7_1", "mengembalikan", "", R.drawable.art_two_friends, true),
            PictureOption("u35_s5_p1_opt7_2", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u35_s5_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mengembalikan -> huán)
    Exercise(
        id = "u35_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengembalikan",
        sentenceWithBlank = "还 (________)",
        targetHanzi = "还",
        targetPinyin = "huán",
        correctAnswer = "huan",
        keyboardKeys = listOf("h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "还"
    ),

    // 9. Soal 9: Susun Kalimat (Dia pinjam 100 yuan, besok akan kembalikan.)
    Exercise(
        id = "u35_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meminjam seratus yuan, besok akan mengembalikannya.",
        targetHanzi = "他 借 走 一百 块 钱 ， 明天 会 还 。",
        targetPinyin = "Tā jiè zǒu yìbǎi kuài qián , míngtiān huì huán .",
        wordChips = listOf("他:tā", "借:jiè", "走:zǒu", "一百:yìbǎi", "块:kuài", "钱:qián", "，:,", "明天:míngtiān", "会:huì", "还:huán", "。:."),
        correctAnswer = "他,借,走,一百,块,钱,，,明天,会,还,。",
        audioToSpeak = "他借走一百块钱，明天会还。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pinjam & Kembalikan)
    Exercise(
        id = "u35_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p1_m10_1", "借", "jiè", "meminjam"),
            MatchPairItem("u35_s5_p1_m10_2", "还", "huán", "mengembalikan"),
            MatchPairItem("u35_s5_p1_m3", "东西", "dōngxi", "barang"),
            MatchPairItem("u35_s5_p1_m4", "图书馆", "túshūguǎn", "perpustakaan")
        )
    )
)

val bab35Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (生活 -> kehidupan)
    Exercise(
        id = "u35_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生活",
        targetPinyin = "shēnghuó",
        targetTranslation = "kehidupan",
        correctAnswer = "kehidupan",
        audioToSpeak = "生活",
        pictureOptions = listOf(
            PictureOption("u35_s5_p2_opt1", "kehidupan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s2_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u35_s5_p2_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kehidupannya saat studi sangat bermakna.)
    Exercise(
        id = "u35_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kehidupannya selama belajar di Tiongkok sangat bermakna.",
        targetHanzi = "他 在 中国 留学 期间 的 生活 很 充实 。",
        targetPinyin = "Tā zài Zhōngguó liúxué qījiān de shēnghuó hěn chōngshí .",
        wordChips = listOf("他:tā", "在:zài", "中国:Zhōngguó", "留学:liúxué", "期间:qījiān", "的:de", "生活:shēnghuó", "很:hěn", "充实:chōngshí", "。:."),
        correctAnswer = "他,在,中国,留学,期间,的,生活,很,充实,。",
        audioToSpeak = "他在中国留学期间的生活很充实。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kehidupan & Kebiasaan)
    Exercise(
        id = "u35_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p2_m1", "生活", "shēnghuó", "kehidupan"),
            MatchPairItem("u35_s5_p2_m2", "习惯", "xíguàn", "kebiasaan"),
            MatchPairItem("u35_s5_p2_m3", "身体", "shēntǐ", "badan / tubuh"),
            MatchPairItem("u35_s5_p2_m4", "健康", "jiànkāng", "sehat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kehidupan -> shēnghuó)
    Exercise(
        id = "u35_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehidupan",
        sentenceWithBlank = "生活 (________)",
        targetHanzi = "生活",
        targetPinyin = "shēnghuó",
        correctAnswer = "shenghuo",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "u", "o", "a", "i", "b", "d", "j"),
        audioToSpeak = "生活"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidur awal bangun pagi adalah kebiasaan baik bagi tubuh.",
        targetHanzi = "早睡 早起 是 对 身体 很好 的 好 习惯 。",
        targetPinyin = "Zǎoshuì zǎoqǐ shì duì shēntǐ hěnhǎo de hǎo xíguàn .",
        wordChips = listOf("早睡:zǎoshuì", "早起:zǎoqǐ", "是:shì", "对:duì", "身体:shēntǐ", "很好:hěnhǎo", "的:de", "好:hǎo", "习惯:xíguàn", "。:."),
        correctAnswer = "早睡,早起,是,对,身体,很好,的,好,习惯,。",
        illustrationRes = 0,
        audioToSpeak = "早睡早起是对身体很好的好习惯。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 已经 习惯 了 这里 的 气候 生活 。",
        targetPinyin = "Tā yǐjīng xíguàn le zhèlǐ de qìhòu shēnghuó .",
        targetTranslation = "Dia sudah terbiasa dengan iklim dan kehidupan di sini.",
        correctAnswer = "Tā yǐjīng xíguàn le zhèlǐ de qìhòu shēnghuó .\n他 已经 习惯 了 这里 的 气候 生活 。",
        options = listOf(
            "Tā yǐjīng xíguàn le zhèlǐ de qìhòu shēnghuó .\n他 已经 习惯 了 这里 的 气候 生活 。",
            "Wǒ yǐjīng shìyìng le xuéxiào de yǐnshí xíguàn .\n我 已经 适应 了 学校 的 饮食 习惯 。",
            "Dàjiā yǐjīng shúxī le chéngshì de jiāotōng huánjìng .\n大家 已经 熟悉 了 城市 的 交通 环境 。"
        ),
        audioToSpeak = "他已经习惯了这里的气候生活。"
    ),

    // 7. Soal 7: Pilihan Gambar (习惯 -> kebiasaan)
    Exercise(
        id = "u35_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "习惯",
        targetPinyin = "xíguàn",
        targetTranslation = "kebiasaan",
        correctAnswer = "kebiasaan",
        audioToSpeak = "习惯",
        pictureOptions = listOf(
            PictureOption("u35_s5_p2_opt7_1", "kebiasaan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s5_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s5_p2_opt7_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u35_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kebiasaan -> xíguàn)
    Exercise(
        id = "u35_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebiasaan",
        sentenceWithBlank = "习惯 (________)",
        targetHanzi = "习惯",
        targetPinyin = "xíguàn",
        correctAnswer = "xiguan",
        keyboardKeys = listOf("x", "i", "g", "u", "a", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "习惯"
    ),

    // 9. Soal 9: Susun Kalimat (Kita harus membiasakan diri membaca tiap hari.)
    Exercise(
        id = "u35_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus membiasakan diri membaca buku setiap hari.",
        targetHanzi = "我们 应该 养成 每天 看书 的 好 习惯 。",
        targetPinyin = "Wǒmen yīnggāi yǎngchéng měitiān kànshū de hǎo xíguàn .",
        wordChips = listOf("我们:wǒmen", "应该:yīnggāi", "养成:yǎngchéng", "每天:měitiān", "看书:kànshū", "的:de", "好:hǎo", "习惯:xíguàn", "。:."),
        correctAnswer = "我们,应该,养成,每天,看书,的,好,习惯,。",
        audioToSpeak = "我们应该养成每天看书的好习惯。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rumah Tangga Bab 35)
    Exercise(
        id = "u35_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p2_m10_1", "房子", "fángzi", "rumah"),
            MatchPairItem("u35_s5_p2_m10_2", "沙发", "shāfā", "sofa"),
            MatchPairItem("u35_s5_p2_m10_3", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u35_s5_p2_m10_4", "习惯", "xíguàn", "kebiasaan")
        )
    )
)
