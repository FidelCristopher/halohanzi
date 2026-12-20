package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage3Part1Exercises = listOf(
    Exercise(
        id = "u92_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食品",
        targetPinyin = "shípǐn",
        targetTranslation = "makanan / pangan",
        correctAnswer = "makanan / pangan",
        audioToSpeak = "食品",
        pictureOptions = listOf(
            PictureOption("u92_s3_p1_opt1_1", "makanan / pangan", "", R.drawable.art_food_bread, true),
            PictureOption("u92_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u92_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u92_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u92_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi melindungi koleksi lukisan, dilarang membawa makanan dan minuman ke museum seni.",
        targetHanzi = "美术馆 内 禁止 携带 任何 食品 和 饮料 。",
        targetPinyin = "Měishùguǎn nèi jìnzhǐ xiédài rènhé shípǐn hé yǐnliào .",
        wordChips = listOf("美术馆:Měishùguǎn", "内:nèi", "禁止:jìnzhǐ", "携带:xiédài", "任何:rènhé", "食品:shípǐn", "和:hé", "饮料:yǐnliào", "。:."),
        correctAnswer = "美术馆,内,禁止,携带,任何,食品,和,饮料,。",
        audioToSpeak = "美术馆内禁止携带任何食品和饮料。"
    ),

    Exercise(
        id = "u92_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s3_p1_m3_1", "食品", "shípǐn", "makanan / pangan"),
            MatchPairItem("u92_s3_p1_m3_2", "所有", "suǒyǒu", "semua / seluruh"),
            MatchPairItem("u92_s3_p1_m3_3", "美术馆", "měishùguǎn", "museum seni"),
            MatchPairItem("u92_s3_p1_m3_4", "展品", "zhǎnpǐn", "benda pameran")
        )
    ),

    Exercise(
        id = "u92_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan / pangan",
        sentenceWithBlank = "食品 (________)",
        targetHanzi = "食品",
        targetPinyin = "shípǐn",
        correctAnswer = "shipin",
        keyboardKeys = listOf("s", "h", "i", "p", "n", "a", "e", "o", "u", "g", "b", "d"),
        audioToSpeak = "食品"
    ),

    Exercise(
        id = "u92_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua pengunjung memuji keanggunan lukisan klasik di aula utama.",
        targetHanzi = "所有 观众 都 对 那 幅 古画 赞叹 不已 。",
        targetPinyin = "Suǒyǒu guānzhòng dōu duì nà fú gǔhuà zàntàn bùyǐ .",
        wordChips = listOf("所有:Suǒyǒu", "观众:guānzhòng", "都:dōu", "对:duì", "那:nà", "幅:fú", "古画:gǔhuà", "赞叹:zàntàn", "不已:bùyǐ", "。:."),
        correctAnswer = "所有,观众,都,对,那,幅,古画,赞叹,不已,。",
        illustrationRes = 0,
        audioToSpeak = "所有观众都对那幅古画赞叹不已。"
    ),

    Exercise(
        id = "u92_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书店 角落 的 咖啡区 提供 简单 的 食品 。",
        targetPinyin = "Shūdiàn jiǎoluò de kāfēiqū tígōng jiǎndān de shípǐn .",
        targetTranslation = "Area kopi di sudut toko buku menyediakan makanan ringan sederhana.",
        correctAnswer = "Shūdiàn jiǎoluò de kāfēiqū tígōng jiǎndān de shípǐn .\n书店 角落 的 咖啡区 提供 简单 的 食品 。",
        options = listOf(
            "Shūdiàn jiǎoluò de kāfēiqū tígōng jiǎndān de shípǐn .\n书店 角落 的 咖啡区 提供 简单 的 食品 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "书店角落的咖啡区提供简单的食品。"
    ),

    Exercise(
        id = "u92_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所有",
        targetPinyin = "suǒyǒu",
        targetTranslation = "semua / seluruh",
        correctAnswer = "semua / seluruh",
        audioToSpeak = "所有",
        pictureOptions = listOf(
            PictureOption("u92_s3_p1_opt7_1", "semua / seluruh", "", R.drawable.art_edu_classroom, true),
            PictureOption("u92_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u92_s3_p1_opt7_3", "air minum", "", R.drawable.art_food_water, false),
            PictureOption("u92_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u92_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semua / seluruh",
        sentenceWithBlank = "所有 (________)",
        targetHanzi = "所有",
        targetPinyin = "suǒyǒu",
        correctAnswer = "suoyou",
        keyboardKeys = listOf("s", "u", "o", "y", "a", "e", "i", "n", "g", "b", "d", "h"),
        audioToSpeak = "所有"
    ),

    Exercise(
        id = "u92_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua puisi yang ia tulis penuh dengan daya tarik seni dan nuansa puitis.",
        targetHanzi = "他 写 的 所有 诗歌 都 富有 艺术 魅力 。",
        targetPinyin = "Tā xiě de suǒyǒu shīgē dōu fùyǒu yìshù mèilì .",
        wordChips = listOf("他:Tā", "写:xiě", "的:de", "所有:suǒyǒu", "诗歌:shīgē", "都:dōu", "富有:fùyǒu", "艺术:yìshù", "魅力:mèilì", "。:."),
        correctAnswer = "他,写,的,所有,诗歌,都,富有,艺术,魅力,。",
        audioToSpeak = "他写的所有诗歌都富有艺术魅力。"
    ),

    Exercise(
        id = "u92_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s3_p1_m10_1", "食品", "shípǐn", "bahan pangan"),
            MatchPairItem("u92_s3_p1_m10_2", "所有", "suǒyǒu", "keseluruhan"),
            MatchPairItem("u92_s3_p1_m10_3", "诗歌", "shīgē", "puisi"),
            MatchPairItem("u92_s3_p1_m10_4", "魅力", "mèilì", "pesona / daya tarik")
        )
    )
)

val bab92Stage3Part2Exercises = listOf(
    Exercise(
        id = "u92_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抬",
        targetPinyin = "tái",
        targetTranslation = "mengangkat bersama",
        correctAnswer = "mengangkat bersama",
        audioToSpeak = "抬",
        pictureOptions = listOf(
            PictureOption("u92_s3_p2_opt1_1", "mengangkat bersama", "", R.drawable.art_two_friends, true),
            PictureOption("u92_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u92_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u92_s3_p2_opt1_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u92_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua orang petugas dengan hati-hati mengangkat bingkai lukisan besar itu ke ruang pamer.",
        targetHanzi = "两位 工作人员 小心翼翼 地 抬 起 那 幅 大 画框 。",
        targetPinyin = "Liǎngwèi gōngzuòrényuán xiǎoxīnyìyì de tái qǐ nà fú dà huàkuàng .",
        wordChips = listOf("两位:Liǎngwèi", "工作人员:gōngzuòrényuán", "小心翼翼:xiǎoxīnyìyì", "地:de", "抬:tái", "起:qǐ", "那:nà", "幅:fú", "大:dà", "画框:huàkuàng", "。:."),
        correctAnswer = "两位,工作人员,小心翼翼,地,抬,起,那,幅,大,画框,。",
        audioToSpeak = "两位工作人员小心翼翼地抬起那幅大画框。"
    ),

    Exercise(
        id = "u92_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s3_p2_m3_1", "抬", "tái", "mengangkat bersama"),
            MatchPairItem("u92_s3_p2_m3_2", "弹", "tán", "memetik / main piano"),
            MatchPairItem("u92_s3_p2_m3_3", "画框", "huàkuàng", "bingkai lukisan"),
            MatchPairItem("u92_s3_p2_m3_4", "古筝", "gǔzhēng", "kecapi guzheng")
        )
    ),

    Exercise(
        id = "u92_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengangkat bersama",
        sentenceWithBlank = "抬 (________)",
        targetHanzi = "抬",
        targetPinyin = "tái",
        correctAnswer = "tai",
        keyboardKeys = listOf("t", "a", "i", "e", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "抬"
    ),

    Exercise(
        id = "u92_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sudut galeri, seorang musisi sedang memetik kecapi guzheng klasik.",
        targetHanzi = "画廊 角落 里 ， 一 位 乐手 正在 弹 古筝 。",
        targetPinyin = "Huàláng jiǎoluò lǐ , yí wèi yuèshǒu zhèngzài tán gǔzhēng .",
        wordChips = listOf("画廊:Huàláng", "角落:jiǎoluò", "里:lǐ", "，:,", "一:yí", "位:wèi", "乐手:yuèshǒu", "正在:zhèngzài", "弹:tán", "古筝:gǔzhēng", "。:."),
        correctAnswer = "画廊,角落,里,，,一,位,乐手,正在,弹,古筝,。",
        illustrationRes = 0,
        audioToSpeak = "画廊角落里，一位乐手正在弹古筝。"
    ),

    Exercise(
        id = "u92_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "游客 们 抬头 欣赏 教堂 顶部 精美 的 壁画 。",
        targetPinyin = "Yóukè men táitóu xīnshǎng jiàotáng dǐngbù jīngměi de bìhuà .",
        targetTranslation = "Para wisatawan menengadah mengagumi lukisan dinding indah di langit-langit gereja.",
        correctAnswer = "Yóukè men táitóu xīnshǎng jiàotáng dǐngbù jīngměi de bìhuà .\n游客 们 抬头 欣赏 教堂 顶部 精美 的 壁画 。",
        options = listOf(
            "Yóukè men táitóu xīnshǎng jiàotáng dǐngbù jīngměi de bìhuà .\n游客 们 抬头 欣赏 教堂 顶部 精美 的 壁画 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "游客们抬头欣赏教堂顶部精美的壁画。"
    ),

    Exercise(
        id = "u92_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弹",
        targetPinyin = "tán",
        targetTranslation = "memetik / main piano",
        correctAnswer = "memetik / main piano",
        audioToSpeak = "弹",
        pictureOptions = listOf(
            PictureOption("u92_s3_p2_opt7_1", "memetik / main piano", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u92_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u92_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u92_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u92_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memetik / main piano",
        sentenceWithBlank = "弹 (________)",
        targetHanzi = "弹",
        targetPinyin = "tán",
        correctAnswer = "tan",
        keyboardKeys = listOf("t", "a", "n", "e", "i", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "弹"
    ),

    Exercise(
        id = "u92_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia suka memetik gitar di sore hari sambil mencari inspirasi menulis puisi.",
        targetHanzi = "他 喜欢 傍晚 弹 吉他 ， 寻找 写诗 的 灵感 。",
        targetPinyin = "Tā xǐhuan bàngwǎn tán jítā , xúnzhǎo xiěshī de línggǎn .",
        wordChips = listOf("他:Tā", "喜欢:xǐhuan", "傍晚:bàngwǎn", "弹:tán", "吉他:jítā", "，:,", "寻找:xúnzhǎo", "写诗:xiěshī", "的:de", "灵感:línggǎn", "。:."),
        correctAnswer = "他,喜欢,傍晚,弹,吉他,，,寻找,写诗,的,灵感,。",
        audioToSpeak = "他喜欢傍晚弹吉他，寻找写诗的灵感。"
    ),

    Exercise(
        id = "u92_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s3_p2_m10_1", "抬", "tái", "mengangkat"),
            MatchPairItem("u92_s3_p2_m10_2", "弹", "tán", "memainkan alat petik"),
            MatchPairItem("u92_s3_p2_m10_3", "壁画", "bìhuà", "lukisan dinding / mural"),
            MatchPairItem("u92_s3_p2_m10_4", "灵感", "línggǎn", "inspirasi")
        )
    )
)
