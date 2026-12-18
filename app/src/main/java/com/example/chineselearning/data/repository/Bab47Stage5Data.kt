package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab47Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (认真 -> tekun sungguh-sungguh)
    Exercise(
        id = "u47_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认真",
        targetPinyin = "rènzhēn",
        targetTranslation = "tekun",
        correctAnswer = "tekun",
        audioToSpeak = "认真",
        pictureOptions = listOf(
            PictureOption("u47_s5_p1_opt1", "tekun", "", R.drawable.art_edu_study, true),
            PictureOption("u47_s5_p1_opt2", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u47_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia menyikapi tiap latihan dengan sungguh-sungguh.)
    Exercise(
        id = "u47_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tekun bersungguh-sungguh dalam setiap latihan seni.",
        targetHanzi = "他 认真 对待 每 一 次 艺术 练习 。",
        targetPinyin = "Tā rènzhēn duìdài měi yí cì yìshù liànxí .",
        wordChips = listOf("他:Tā", "认真:rènzhēn", "对待:duìdài", "每:měi", "一:yí", "次:cì", "艺术:yìshù", "练习:liànxí", "。:."),
        correctAnswer = "他,认真,对待,每,一,次,艺术,练习,。",
        audioToSpeak = "对待艺术创作必须保持一丝不苟、精益求精的认真态度。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tekun & Ramah Hangat)
    Exercise(
        id = "u47_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p1_m1", "认真", "rènzhēn", "sungguh-sungguh"),
            MatchPairItem("u47_s5_p1_m2", "热情", "rèqíng", "ramah hangat"),
            MatchPairItem("u47_s5_p1_m3", "对待", "duìdài", "memperlakukan"),
            MatchPairItem("u47_s5_p1_m4", "招待", "zhāodài", "menyambut tamu")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tekun -> rènzhēn)
    Exercise(
        id = "u47_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungguh-sungguh / tekun",
        sentenceWithBlank = "认真 (________)",
        targetHanzi = "认真",
        targetPinyin = "rènzhēn",
        correctAnswer = "renzhen",
        keyboardKeys = listOf("r", "e", "n", "z", "h", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "认真"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tuan rumah ramah hangat menyambut setiap tamu berkunjung.",
        targetHanzi = "主人 热情 招待 每 位 到访 客人 。",
        targetPinyin = "Zhǔrén rèqíng zhāodài měi wèi dàofǎng kèrén .",
        wordChips = listOf("主人:Zhǔrén", "热情:rèqíng", "招待:zhāodài", "每:měi", "位:wèi", "到访:dàofǎng", "客人:kèrén", "。:."),
        correctAnswer = "主人,热情,招待,每,位,到访,客人,。",
        illustrationRes = 0,
        audioToSpeak = "剧场工作人员以饱满的热情微笑着接待每一位观众。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 认真 学习 的 态度 值得 学习 。",
        targetPinyin = "Tā rènzhēn xuéxí de tàidu zhíde xuéxí .",
        targetTranslation = "Sikap belajarnya yang sungguh-sungguh patut dicontoh.",
        correctAnswer = "Tā rènzhēn xuéxí de tàidu zhíde xuéxí .\n他 认真 学习 的 态度 值得 学习 。",
        options = listOf(
            "Tā rènzhēn xuéxí de tàidu zhíde xuéxí .\n他 认真 学习 的 态度 值得 学习 。",
            "Tā kèkǔ zuānyán de jīngshén zhíde zànyáng .\n她 刻苦 钻研 的 精神 值得 赞扬 。",
            "Tuánduì tuánjié xiézuò de zuòfēng zhíde fāyáng .\n团队 团结 协作 的 作风 值得 发扬 。"
        ),
        audioToSpeak = "他认真学习的态度值得学习。"
    ),

    // 7. Soal 7: Pilihan Gambar (热情 -> ramah hangat)
    Exercise(
        id = "u47_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热情",
        targetPinyin = "rèqíng",
        targetTranslation = "ramah hangat",
        correctAnswer = "ramah hangat",
        audioToSpeak = "热情",
        pictureOptions = listOf(
            PictureOption("u47_s5_p1_opt7_1", "ramah hangat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u47_s5_p1_opt7_2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u47_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (ramah hangat -> rèqíng)
    Exercise(
        id = "u47_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah / bersemangat",
        sentenceWithBlank = "热情 (________)",
        targetHanzi = "热情",
        targetPinyin = "rèqíng",
        correctAnswer = "reqing",
        keyboardKeys = listOf("r", "e", "q", "i", "n", "g", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "热情"
    ),

    // 9. Soal 9: Susun Kalimat (Petugas ramah memandu penonton duduk.)
    Exercise(
        id = "u47_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Petugas dengan ramah mengarahkan penonton ke tempat duduk.",
        targetHanzi = "工作人员 热情 引导 观众 入座 就座 。",
        targetPinyin = "Gōngzuòrényuán rèqíng yǐndǎo guānzhòng rùzuò jiùzuò .",
        wordChips = listOf("工作人员:Gōngzuòrényuán", "热情:rèqíng", "引导:yǐndǎo", "观众:guānzhòng", "入座:rùzuò", "就座:jiùzuò", "。:."),
        correctAnswer = "工作人员,热情,引导,观众,入座,就座,。",
        audioToSpeak = "工作人员热情引导观众入座就座。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tekun & Ramah)
    Exercise(
        id = "u47_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p1_m10_1", "认真", "rènzhēn", "tekun cermat"),
            MatchPairItem("u47_s5_p1_m10_2", "热情", "rèqíng", "ramah hangat"),
            MatchPairItem("u47_s5_p1_m3", "态度", "tàidu", "sikap pendirian"),
            MatchPairItem("u47_s5_p1_m4", "引导", "yǐndǎo", "memandu arah")
        )
    )
)

val bab47Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (好久 -> sudah sekian lama)
    Exercise(
        id = "u47_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好久",
        targetPinyin = "hǎojiǔ",
        targetTranslation = "sudah lama",
        correctAnswer = "sudah lama",
        audioToSpeak = "好久",
        pictureOptions = listOf(
            PictureOption("u47_s5_p2_opt1", "sudah lama", "", R.drawable.art_rel_couple, true),
            PictureOption("u47_s5_p2_opt2", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u47_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sudah sekian lama tidak menonton pentas.)
    Exercise(
        id = "u47_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sudah lama tidak bersama menonton pertunjukan seni.",
        targetHanzi = "我们 已经 好久 没有 一起 看 演出 。",
        targetPinyin = "Wǒmen yǐjīng hǎojiǔ méiyǒu yìqǐ kàn yǎnchū .",
        wordChips = listOf("我们:Wǒmen", "已经:yǐjīng", "好久:hǎojiǔ", "没有:méiyǒu", "一起:yìqǐ", "看:kàn", "演出:yǎnchū", "。:."),
        correctAnswer = "我们,已经,好久,没有,一起,看,演出,。",
        audioToSpeak = "大学毕业告别之后，我们大家已经好久没有欢聚重逢了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sudah Lama & Lumrah Dijumpai)
    Exercise(
        id = "u47_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p2_m1", "好久", "hǎojiǔ", "sudah sekian lama"),
            MatchPairItem("u47_s5_p2_m2", "常见", "chángjiàn", "sering dijumpai"),
            MatchPairItem("u47_s5_p2_m3_1", "演出", "yǎnchū", "pertunjukan seni"),
            MatchPairItem("u47_s5_p2_m4", "装饰", "zhuāngshì", "hiasan dekorasi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sudah lama -> hǎojiǔ)
    Exercise(
        id = "u47_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah lama",
        sentenceWithBlank = "好久 (________)",
        targetHanzi = "好久",
        targetPinyin = "hǎojiǔ",
        correctAnswer = "haojiu",
        keyboardKeys = listOf("h", "a", "o", "j", "i", "u", "e", "b", "d", "g", "l", "m"),
        audioToSpeak = "好久"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guntingan kertas merah hiasan lumrah tradisi.",
        targetHanzi = "红 窗花 是 常见 的 传统 装饰 。",
        targetPinyin = "Hóng chuānghuā shì chángjiàn de chuántǒng zhuāngshì .",
        wordChips = listOf("红:Hóng", "窗花:chuānghuā", "是:shì", "常见:chángjiàn", "的:de", "传统:chuántǒng", "装饰:zhuāngshì", "。:."),
        correctAnswer = "红,窗花,是,常见,的,传统,装饰,。",
        illustrationRes = 0,
        audioToSpeak = "这种富有民间特色的剪纸窗花是北方农家常见的装饰。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 朋友 ， 好久 不见 ， 你 好 吗 ？",
        targetPinyin = "Lǎo péngyou , hǎojiǔ bújiàn , nǐ hǎo ma ?",
        targetTranslation = "Kawan lama, lama tak jumpa, apa kabarmu?",
        correctAnswer = "Lǎo péngyou , hǎojiǔ bújiàn , nǐ hǎo ma ?\n老 朋友 ， 好久 不见 ， 你 好 吗 ？",
        options = listOf(
            "Lǎo péngyou , hǎojiǔ bújiàn , nǐ hǎo ma ?\n老 朋友 ， 好久 不见 ， 你 好 吗 ？",
            "Lǎo tóngxué , jìnlái kěhǎo , yíqiè shùn ma ?\n老 同学 ， 近来 可好 ， 一切 顺 吗 ？",
            "Lǎo línjū , jìnkuàng rúhé , shēnxīn jiàn ma ?\n老 邻居 ， 近况 如何 ， 身心 健 吗 ？"
        ),
        audioToSpeak = "老朋友，好久不见，你好吗？"
    ),

    // 7. Soal 7: Pilihan Gambar (常见 -> sering dijumpai / lumrah)
    Exercise(
        id = "u47_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常见",
        targetPinyin = "chángjiàn",
        targetTranslation = "sering dijumpai",
        correctAnswer = "sering dijumpai",
        audioToSpeak = "常见",
        pictureOptions = listOf(
            PictureOption("u47_s5_p2_opt7_1", "sering dijumpai", "", R.drawable.art_hobby_painting, true),
            PictureOption("u47_s5_p2_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u47_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u47_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sering dijumpai -> chángjiàn)
    Exercise(
        id = "u47_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering dijumpai / lumrah",
        sentenceWithBlank = "常见 (________)",
        targetHanzi = "常见",
        targetPinyin = "chángjiàn",
        correctAnswer = "changjian",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "常见"
    ),

    // 9. Soal 9: Susun Kalimat (Lagu rakyat ini karya yang lumrah didengar di utara.)
    Exercise(
        id = "u47_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lagu rakyat ini adalah tembang lumrah di wilayah utara.",
        targetHanzi = "这 支 民歌 是 北方 常见 曲目 。",
        targetPinyin = "Zhè zhī míngē shì běifāng chángjiàn qǔmù .",
        wordChips = listOf("这:Zhè", "支:zhī", "民歌:míngē", "是:shì", "北方:běifāng", "常见:chángjiàn", "曲目:qǔmù", "。:."),
        correctAnswer = "这,支,民歌,是,北方,常见,曲目,。",
        audioToSpeak = "这支民歌是北方常见曲目。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Seni & Budaya Bab 47)
    Exercise(
        id = "u47_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p2_m10_1", "音乐", "yīnyuè", "seni musik"),
            MatchPairItem("u47_s5_p2_m10_2", "画家", "huàjiā", "pelukis seni"),
            MatchPairItem("u47_s5_p2_m3", "好久", "hǎojiǔ", "sudah lama"),
            MatchPairItem("u47_s5_p2_m4", "常见", "chángjiàn", "sering dijumpai")
        )
    )
)
