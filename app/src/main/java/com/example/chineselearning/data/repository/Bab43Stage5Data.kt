package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab43Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (关于 -> tentang / mengenai)
    Exercise(
        id = "u43_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关于",
        targetPinyin = "guānyú",
        targetTranslation = "tentang",
        correctAnswer = "tentang",
        audioToSpeak = "关于",
        pictureOptions = listOf(
            PictureOption("u43_s5_p1_opt1", "tentang", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u43_s5_p1_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u43_s5_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Ini buku tentang arsitektur kuno.)
    Exercise(
        id = "u43_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah sebuah buku tentang arsitektur kuno.",
        targetHanzi = "这是 一 本 关于 古代 建筑 的 书 。",
        targetPinyin = "Zhèshì yì běn guānyú gǔdài jiànzhù de shū .",
        wordChips = listOf("这是:zhèshì", "一:yì", "本:běn", "关于:guānyú", "古代:gǔdài", "建筑:jiànzhù", "的:de", "书:shū", "。:."),
        correctAnswer = "这是,一,本,关于,古代,建筑,的,书,。",
        audioToSpeak = "这是一本关于古代建筑的书。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tentang & Berkaitan)
    Exercise(
        id = "u43_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p1_m1", "关于", "guānyú", "tentang / mengenai"),
            MatchPairItem("u43_s5_p1_m2", "有关", "yǒuguān", "berkaitan / relevan"),
            MatchPairItem("u43_s5_p1_m3", "建筑", "jiànzhù", "arsitektur"),
            MatchPairItem("u43_s5_p1_m4", "原因", "yuányīn", "sebab / alasan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tentang -> guānyú)
    Exercise(
        id = "u43_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentang / mengenai",
        sentenceWithBlank = "关于 (________)",
        targetHanzi = "关于",
        targetPinyin = "guānyú",
        correctAnswer = "guanyu",
        keyboardKeys = listOf("g", "u", "a", "n", "y", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "关于"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyebab kecelakaan berkaitan langsung dengan cuaca buruk.",
        targetHanzi = "事故 原因 与 恶劣 天气 有 直接 关系 。",
        targetPinyin = "Shìgù yuányīn yǔ èliè tiānqì yǒu zhíjiē guānxì .",
        wordChips = listOf("事故:shìgù", "原因:yuányīn", "与:yǔ", "恶劣:èliè", "天气:tiānqì", "有:yǒu", "直接:zhíjiē", "关系:guānxì", "。:."),
        correctAnswer = "事故,原因,与,恶劣,天气,有,直接,关系,。",
        illustrationRes = 0,
        audioToSpeak = "这起事故的原因与恶劣天气有着直接关系。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 报告 与 环保 问题 有关 。",
        targetPinyin = "Zhè fèn bàogào yǔ huánbǎo wèntí yǒuguān .",
        targetTranslation = "Laporan ini berkaitan dengan masalah perlindungan lingkungan.",
        correctAnswer = "Zhè fèn bàogào yǔ huánbǎo wèntí yǒuguān .\n这 份 报告 与 环保 问题 有关 。",
        options = listOf(
            "Zhè fèn bàogào yǔ huánbǎo wèntí yǒuguān .\n这 份 报告 与 环保 问题 有关 。",
            "Nà piān lùnwén yǔ jīngjì fāzhǎn yǒuguān .\n那 篇 论文 与 经济 发展 有关 。",
            "Zhè bù zhuānzhù yǔ yǔyán yǎnbiàn yǒuguān .\n这 部 专著 与 语言 演变 有关 。"
        ),
        audioToSpeak = "这份报告与环保问题有关。"
    ),

    // 7. Soal 7: Pilihan Gambar (有关 -> berkaitan)
    Exercise(
        id = "u43_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有关",
        targetPinyin = "yǒuguān",
        targetTranslation = "berkaitan",
        correctAnswer = "berkaitan",
        audioToSpeak = "有关",
        pictureOptions = listOf(
            PictureOption("u43_s5_p1_opt7_1", "berkaitan", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u43_s5_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s5_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u43_s5_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (berkaitan -> yǒuguān)
    Exercise(
        id = "u43_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkaitan / relevan",
        sentenceWithBlank = "有关 (________)",
        targetHanzi = "有关",
        targetPinyin = "yǒuguān",
        correctAnswer = "youguan",
        keyboardKeys = listOf("y", "o", "u", "g", "a", "n", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "有关"
    ),

    // 9. Soal 9: Susun Kalimat (Buku ini menjelaskan pengetahuan tentang bahasa Mandarin.)
    Exercise(
        id = "u43_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini membahas pengetahuan tentang bahasa Mandarin.",
        targetHanzi = "这 本 书 讲 了 关于 汉语 的 知识 。",
        targetPinyin = "Zhè běn shū jiǎng le guānyú Hànyǔ de zhīshi .",
        wordChips = listOf("这:zhè", "本:běn", "书:shū", "讲:jiǎng", "了:le", "关于:guānyú", "汉语:Hànyǔ", "的:de", "知识:zhīshi", "。:."),
        correctAnswer = "这,本,书,讲,了,关于,汉语,的,知识,。",
        audioToSpeak = "这本书讲了关于汉语的知识。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tentang & Relevan)
    Exercise(
        id = "u43_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p1_m10_1", "关于", "guānyú", "tentang"),
            MatchPairItem("u43_s5_p1_m10_2", "有关", "yǒuguān", "berkaitan"),
            MatchPairItem("u43_s5_p1_m3", "知识", "zhīshi", "pengetahuan"),
            MatchPairItem("u43_s5_p1_m4", "报告", "bàogào", "laporan")
        )
    )
)

val bab43Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (游戏 -> game / permainan)
    Exercise(
        id = "u43_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游戏",
        targetPinyin = "yóuxì",
        targetTranslation = "game",
        correctAnswer = "game",
        audioToSpeak = "游戏",
        pictureOptions = listOf(
            PictureOption("u43_s5_p2_opt1", "game", "", R.drawable.ic_hobby_fun, true),
            PictureOption("u43_s5_p2_opt2", "komputer", "", R.drawable.ic_work_computer, false),
            PictureOption("u43_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Main game secukupnya bisa merilekskan stres.)
    Exercise(
        id = "u43_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Main game secukupnya bisa melepaskan stres pikiran.",
        targetHanzi = "适当 玩 游戏 能够 有效 放松 压力 。",
        targetPinyin = "Shìdàng wán yóuxì nénggòu yǒuxiào fàngsōng yālì .",
        wordChips = listOf("适当:shìdàng", "玩:wán", "游戏:yóuxì", "能够:nénggòu", "有效:yǒuxiào", "放松:fàngsōng", "压力:yālì", "。:."),
        correctAnswer = "适当,玩,游戏,能够,有效,放松,压力,。",
        audioToSpeak = "适当玩益智游戏能够有效放松身心压力。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Game & Budaya)
    Exercise(
        id = "u43_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p2_m1", "游戏", "yóuxì", "permainan / game"),
            MatchPairItem("u43_s5_p2_m2", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u43_s5_p2_m3", "放松", "fàngsōng", "merilekskan"),
            MatchPairItem("u43_s5_p2_m4", "传统", "chuántǒng", "tradisional")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (game -> yóuxì)
    Exercise(
        id = "u43_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permainan / game",
        sentenceWithBlank = "游戏 (________)",
        targetHanzi = "游戏",
        targetPinyin = "yóuxì",
        correctAnswer = "youxi",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "游戏"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kebudayaan Tiongkok yang luhur menarik banyak pelajar.",
        targetHanzi = "博大精深 的 中华 文化 吸引 很多 学子 。",
        targetPinyin = "Bódàjīngshēn de Zhōnghuá wénhuà xīyǐn hěnduō xuézǐ .",
        wordChips = listOf("博大精深:bódàjīngshēn", "的:de", "中华:Zhōnghuá", "文化:wénhuà", "吸引:xīyǐn", "很多:hěnduō", "学子:xuézǐ", "。:."),
        correctAnswer = "博大精深,的,中华,文化,吸引,很多,学子,。",
        illustrationRes = 0,
        audioToSpeak = "博大精深的中华文化吸引了众多海外学子。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 朋友 们 特别 喜欢 玩 手机 游戏 。",
        targetPinyin = "Xiǎo péngyou men tèbié xǐhuan wán shǒujī yóuxì .",
        targetTranslation = "Anak-anak sangat suka bermain game ponsel.",
        correctAnswer = "Xiǎo péngyou men tèbié xǐhuan wán shǒujī yóuxì .\n小 朋友 们 特别 喜欢 玩 手机 游戏 。",
        options = listOf(
            "Xiǎo péngyou men tèbié xǐhuan wán shǒujī yóuxì .\n小 朋友 们 特别 喜欢 玩 手机 游戏 。",
            "Dà xuésheng men tèbié xǐhuan dǎ diànnǎo yóuxì .\n大 学生 们 特别 喜欢 打 电脑 游戏 。",
            "Lǎo niánrén men tèbié xǐhuan xià qípán yóuxì .\n老 年人 们 特别 喜欢 下 棋盘 游戏 。"
        ),
        audioToSpeak = "小朋友们特别喜欢玩手机游戏。"
    ),

    // 7. Soal 7: Pilihan Gambar (文化 -> kebudayaan)
    Exercise(
        id = "u43_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文化",
        targetPinyin = "wénhuà",
        targetTranslation = "kebudayaan",
        correctAnswer = "kebudayaan",
        audioToSpeak = "文化",
        pictureOptions = listOf(
            PictureOption("u43_s5_p2_opt7_1", "kebudayaan", "", R.drawable.art_fam_home, true),
            PictureOption("u43_s5_p2_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s5_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u43_s5_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kebudayaan -> wénhuà)
    Exercise(
        id = "u43_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebudayaan",
        sentenceWithBlank = "文化 (________)",
        targetHanzi = "文化",
        targetPinyin = "wénhuà",
        correctAnswer = "wenhua",
        keyboardKeys = listOf("w", "e", "n", "h", "u", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "文化"
    ),

    // 9. Soal 9: Susun Kalimat (Bahasa adalah kunci mengenal budaya suatu bangsa.)
    Exercise(
        id = "u43_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa adalah kunci untuk mengenal budaya suatu bangsa.",
        targetHanzi = "语言 是 了解 一 国 文化 的 钥匙 。",
        targetPinyin = "Yǔyán shì liǎojiě yì guó wénhuà de yàoshi .",
        wordChips = listOf("语言:yǔyán", "是:shì", "了解:liǎojiě", "一:yì", "国:guó", "文化:wénhuà", "的:de", "钥匙:yàoshi", "。:."),
        correctAnswer = "语言,是,了解,一,国,文化,的,钥匙,。",
        audioToSpeak = "语言是了解一国文化的钥匙。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Internet & Digital Bab 43)
    Exercise(
        id = "u43_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p2_m10_1", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s5_p2_m10_2", "报纸", "bàozhǐ", "koran"),
            MatchPairItem("u43_s5_p2_m3", "游戏", "yóuxì", "game"),
            MatchPairItem("u43_s5_p2_m4", "文化", "wénhuà", "kebudayaan")
        )
    )
)
