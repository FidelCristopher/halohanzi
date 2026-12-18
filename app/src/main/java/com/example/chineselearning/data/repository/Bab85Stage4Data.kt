package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage4Part1Exercises = listOf(
    Exercise(
        id = "u85_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前方",
        targetPinyin = "qiánfāng",
        targetTranslation = "bagian depan",
        correctAnswer = "bagian depan",
        audioToSpeak = "前方",
        pictureOptions = listOf(
            PictureOption("u85_s4_p1_opt1_1", "bagian depan", "", R.drawable.art_pos_front, true),
            PictureOption("u85_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u85_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u85_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u85_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan sana sedang ada perbaikan jalan, harap berhati-hati saat menyetir.",
        targetHanzi = "前方 道路 正在 施工 ， 请 小心 驾驶 。",
        targetPinyin = "Qiánfāng dàolù zhèngzài shīgōng , qǐng xiǎoxīn jiàshǐ .",
        wordChips = listOf("前方:Qiánfāng", "道路:dàolù", "正在:zhèngzài", "施工:shīgōng", "，:,", "请:qǐng", "小心:xiǎoxīn", "驾驶:jiàshǐ", "。:."),
        correctAnswer = "前方,道路,正在,施工,，,请,小心,驾驶,。",
        audioToSpeak = "前方道路正在施工，请小心驾驶。"
    ),

    Exercise(
        id = "u85_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s4_p1_m3_1", "前方", "qiánfāng", "bagian depan"),
            MatchPairItem("u85_s4_p1_m3_2", "区", "qū", "distrik / wilayah"),
            MatchPairItem("u85_s4_p1_m3_3", "属于", "shǔyú", "termasuk wilayah"),
            MatchPairItem("u85_s4_p1_m3_4", "靠近", "kàojìn", "mendekati / dekat")
        )
    ),

    Exercise(
        id = "u85_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian depan",
        sentenceWithBlank = "前方 (________)",
        targetHanzi = "前方",
        targetPinyin = "qiánfāng",
        correctAnswer = "qianfang",
        keyboardKeys = listOf("q", "i", "a", "n", "f", "g", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "前方"
    ),

    Exercise(
        id = "u85_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Universitas ini termasuk dalam distrik pendidikan dan budaya kota.",
        targetHanzi = "这 所 大学 属于 城市 的 文化 教育 区 。",
        targetPinyin = "Zhè suǒ dàxué shǔyú chéngshì de wénhuà jiàoyù qū .",
        wordChips = listOf("这:Zhè", "所:suǒ", "大学:dàxué", "属于:shǔyú", "城市:chéngshì", "的:de", "文化:wénhuà", "教育:jiàoyù", "区:qū", "。:."),
        correctAnswer = "这,所,大学,属于,城市,的,文化,教育,区,。",
        illustrationRes = 0,
        audioToSpeak = "这所大学属于城市的文化教育区。"
    ),

    Exercise(
        id = "u85_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沿着 这 条 路 走 ， 前方 五百 米 就 是 车站 。",
        targetPinyin = "Yánzhe zhè tiáo lù zǒu , qiánfāng wǔbǎi mǐ jiù shì chēzhàn .",
        targetTranslation = "Ikuti jalan ini, lima ratus meter di depan adalah stasiun.",
        correctAnswer = "Yánzhe zhè tiáo lù zǒu , qiánfāng wǔbǎi mǐ jiù shì chēzhàn .\n沿着 这 条 路 走 ， 前方 五百 米 就 是 车站 。",
        options = listOf(
            "Yánzhe zhè tiáo lù zǒu , qiánfāng wǔbǎi mǐ jiù shì chēzhàn .\n沿着 这 条 路 走 ， 前方 五百 米 就 是 车站 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn zhǔnshí guānmén .\n学校 的 图书馆 今天 晚上 八点 准时 关门 。"
        ),
        audioToSpeak = "沿着这条路走，前方五百米就是车站。"
    ),

    Exercise(
        id = "u85_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区",
        targetPinyin = "qū",
        targetTranslation = "distrik / wilayah",
        correctAnswer = "distrik / wilayah",
        audioToSpeak = "区",
        pictureOptions = listOf(
            PictureOption("u85_s4_p1_opt7_1", "distrik / wilayah", "", R.drawable.art_work_office, true),
            PictureOption("u85_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u85_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u85_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u85_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "distrik / wilayah",
        sentenceWithBlank = "区 (________)",
        targetHanzi = "区",
        targetPinyin = "qū",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "区"
    ),

    Exercise(
        id = "u85_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kawasan bisnis di kota ini dekat dengan sungai dan sangat ramai.",
        targetHanzi = "这个 商业 区 靠近 江 边 ， 非常 热闹 。",
        targetPinyin = "Zhège shāngyè qū kàojìn jiāng biān , fēicháng rènao .",
        wordChips = listOf("这个:Zhège", "商业:shāngyè", "区:qū", "靠近:kàojìn", "江:jiāng", "边:biān", "，:,", "非常:fēicháng", "热闹:rènao", "。:."),
        correctAnswer = "这个,商业,区,靠近,江,边,，,非常,热闹,。",
        audioToSpeak = "这个商业区靠近江边，非常热闹。"
    ),

    Exercise(
        id = "u85_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s4_p1_m10_1", "前方", "qiánfāng", "di depan sana"),
            MatchPairItem("u85_s4_p1_m10_2", "区", "qū", "kawasan / distrik"),
            MatchPairItem("u85_s4_p1_m10_3", "商业", "shāngyè", "bisnis / niaga"),
            MatchPairItem("u85_s4_p1_m10_4", "米", "mǐ", "meter")
        )
    )
)

val bab85Stage4Part2Exercises = listOf(
    Exercise(
        id = "u85_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "森林",
        targetPinyin = "sēnlín",
        targetTranslation = "hutan",
        correctAnswer = "hutan",
        audioToSpeak = "森林",
        pictureOptions = listOf(
            PictureOption("u85_s4_p2_opt1_1", "hutan", "", R.drawable.art_nature_flower, true),
            PictureOption("u85_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u85_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u85_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u85_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam hutan tropis yang luas ini hidup banyak satwa langka.",
        targetHanzi = "这 片 热带 森林 里 生活 着 很多 野生 动物 。",
        targetPinyin = "Zhè piàn rèdài sēnlín lǐ shēnghuó zhe hěnduō yěshēng dòngwù .",
        wordChips = listOf("这:Zhè", "片:piàn", "热带:rèdài", "森林:sēnlín", "里:lǐ", "生活:shēnghuó", "着:zhe", "很多:hěnduō", "野生:yěshēng", "动物:dòngwù", "。:."),
        correctAnswer = "这,片,热带,森林,里,生活,着,很多,野生,动物,。",
        audioToSpeak = "这片热带森林里生活着很多野生动物。"
    ),

    Exercise(
        id = "u85_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s4_p2_m3_1", "森林", "sēnlín", "hutan"),
            MatchPairItem("u85_s4_p2_m3_2", "省", "shěng", "provinsi"),
            MatchPairItem("u85_s4_p2_m3_3", "热带", "rèdài", "tropis"),
            MatchPairItem("u85_s4_p2_m3_4", "野生", "yěshēng", "liar / alam bebas")
        )
    ),

    Exercise(
        id = "u85_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hutan",
        sentenceWithBlank = "森林 (________)",
        targetHanzi = "森林",
        targetPinyin = "sēnlín",
        correctAnswer = "senlin",
        keyboardKeys = listOf("s", "e", "n", "l", "i", "a", "o", "u", "g", "b", "c", "h"),
        audioToSpeak = "森林"
    ),

    Exercise(
        id = "u85_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Provinsi Yunnan memiliki keragaman budaya etnis dan pemandangan yang indah.",
        targetHanzi = "云南 省 风景 优美 ， 民族 文化 非常 丰富 。",
        targetPinyin = "Yúnnán shěng fēngjǐng yōuměi , mínzú wénhuà fēicháng fēngfù .",
        wordChips = listOf("云南:Yúnnán", "省:shěng", "风景:fēngjǐng", "优美:yōuměi", "，:,", "民族:mínzú", "文化:wénhuà", "非常:fēicháng", "丰富:fēngfù", "。:."),
        correctAnswer = "云南,省,风景,优美,，,民族,文化,非常,丰富,。",
        illustrationRes = 0,
        audioToSpeak = "云南省风景优美，民族文化非常丰富。"
    ),

    Exercise(
        id = "u85_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 森林 资源 对 调节 地球 气候 至关重要 。",
        targetPinyin = "Bǎohù sēnlín zīyuán duì tiáojié dìqiú qìhòu zhìguānzhòngyào .",
        targetTranslation = "Melindungi sumber daya hutan sangat penting untuk mengatur iklim bumi.",
        correctAnswer = "Bǎohù sēnlín zīyuán duì tiáojié dìqiú qìhòu zhìguānzhòngyào .\n保护 森林 资源 对 调节 地球 气候 至关重要 。",
        options = listOf(
            "Bǎohù sēnlín zīyuán duì tiáojié dìqiú qìhòu zhìguānzhòngyào .\n保护 森林 资源 对 调节 地球 气候 至关重要 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié yōuměi mírén .\n这 个 公园 的 秋天 风景 特别 优美 迷人 。"
        ),
        audioToSpeak = "保护森林资源对调节地球气候至关重要。"
    ),

    Exercise(
        id = "u85_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省",
        targetPinyin = "shěng",
        targetTranslation = "provinsi",
        correctAnswer = "provinsi",
        audioToSpeak = "省",
        pictureOptions = listOf(
            PictureOption("u85_s4_p2_opt7_1", "provinsi", "", R.drawable.art_edu_school, true),
            PictureOption("u85_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u85_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u85_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u85_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "provinsi",
        sentenceWithBlank = "省 (________)",
        targetHanzi = "省",
        targetPinyin = "shěng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "c", "d"),
        audioToSpeak = "省"
    ),

    Exercise(
        id = "u85_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kampung halaman saya terletak di sebuah provinsi pesisir yang makmur.",
        targetHanzi = "我 的 家乡 位于 一 个 沿海 省 。",
        targetPinyin = "Wǒ de jiāxiāng wèiyú yí gè yánhǎi shěng .",
        wordChips = listOf("我:Wǒ", "的:de", "家乡:jiāxiāng", "位于:wèiyú", "一:yí", "个:gè", "沿海:yánhǎi", "省:shěng", "。:."),
        correctAnswer = "我,的,家乡,位于,一,个,沿海,省,。",
        audioToSpeak = "我的家乡位于一个沿海省。"
    ),

    Exercise(
        id = "u85_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s4_p2_m10_1", "森林", "sēnlín", "rimba / hutan"),
            MatchPairItem("u85_s4_p2_m10_2", "省", "shěng", "provinsi"),
            MatchPairItem("u85_s4_p2_m10_3", "资源", "zīyuán", "sumber daya"),
            MatchPairItem("u85_s4_p2_m10_4", "家乡", "jiāxiāng", "kampung halaman")
        )
    )
)
