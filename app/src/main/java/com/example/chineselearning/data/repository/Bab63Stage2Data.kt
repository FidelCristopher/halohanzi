package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 63: Membaca, Menulis & Literasi Bahasa - STAGE 2
// =========================================================================

val bab63Stage2Part1Exercises = listOf(
    Exercise(
        id = "u63_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口语",
        targetPinyin = "kǒuyǔ",
        targetTranslation = "bahasa lisan",
        correctAnswer = "bahasa lisan",
        audioToSpeak = "口语",
        pictureOptions = listOf(
            PictureOption("u63_s2_p1_opt1_1", "bahasa lisan", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s2_p1_opt1_2", "kaki", "", R.drawable.art_sport_running, false),
            PictureOption("u63_s2_p1_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u63_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u63_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sering mengobrol dengan teman dapat meningkatkan bahasa lisan.",
        targetHanzi = "经常 跟 朋友 聊天 能 提高 汉语 口语",
        targetPinyin = "Jīngcháng gēn péngyou liáotiān néng tígāo Hànyǔ kǒuyǔ",
        wordChips = listOf("经常:Jīngcháng", "跟:gēn", "朋友:péngyou", "聊天:liáotiān", "能:néng", "提高:tígāo", "汉语:Hànyǔ", "口语:kǒuyǔ"),
        correctAnswer = "经常,跟,朋友,聊天,能,提高,汉语,口语",
        audioToSpeak = "经常跟朋友聊天能提高汉语口语。"
    ),

    Exercise(
        id = "u63_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s2_p1_m3_1", "口语", "kǒuyǔ", "bahasa lisan"),
            MatchPairItem("u63_s2_p1_m3_2", "两", "liǎng", "satuan 50 gram (tael)"),
            MatchPairItem("u63_s2_p1_m3_3", "聊天", "liáotiān", "mengobrol"),
            MatchPairItem("u63_s2_p1_m3_4", "提高", "tígāo", "meningkatkan")
        )
    ),

    Exercise(
        id = "u63_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa lisan",
        sentenceWithBlank = "口语 (________)",
        targetHanzi = "口语",
        targetPinyin = "kǒuyǔ",
        correctAnswer = "kouyu",
        keyboardKeys = listOf("k", "o", "u", "y", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "口语"
    ),

    Exercise(
        id = "u63_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya memesan dua tael pangsit di kedai kecil.",
        targetHanzi = "我 在 小饭馆 点 了 二 两 饺子",
        targetPinyin = "Wǒ zài xiǎofànguǎn diǎn le èr liǎng jiǎozi",
        wordChips = listOf("我:Wǒ", "在:zài", "小饭馆:xiǎofànguǎn", "点:diǎn", "了:le", "二:èr", "两:liǎng", "饺子:jiǎozi"),
        correctAnswer = "我,在,小饭馆,点,了,二,两,饺子",
        illustrationRes = 0,
        audioToSpeak = "我在小饭馆点了二两饺子。"
    ),

    Exercise(
        id = "u63_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 买 了 三 两 清香 的 绿茶 。",
        targetPinyin = "Bàba mǎi le sān liǎng qīngxiāng de lǜchá .",
        targetTranslation = "Ayah membeli tiga tael daun teh hijau wangi.",
        correctAnswer = "Bàba mǎi le sān liǎng qīngxiāng de lǜchá .\n爸爸 买 了 三 两 清香 的 绿茶 。",
        options = listOf(
            "Bàba mǎi le sān liǎng qīngxiāng de lǜchá .\n爸爸 买 了 三 两 清香 的 绿茶 。",
            "Bàba xiě le sān piān jīngcǎi de rìjì .\n爸爸 写 了 三 篇 精彩 的 日记 。",
            "Bàba kàn le sān chǎng rèliè de bǐsài .\n爸爸 看 了 三 场 热烈 的 比赛 。"
        ),
        audioToSpeak = "爸爸买了三两清香的绿茶。"
    ),

    Exercise(
        id = "u63_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        targetTranslation = "satuan 50 gram",
        correctAnswer = "satuan 50 gram",
        audioToSpeak = "两",
        pictureOptions = listOf(
            PictureOption("u63_s2_p1_opt7_1", "satuan 50 gram", "", R.drawable.art_food_tea, true),
            PictureOption("u63_s2_p1_opt7_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u63_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u63_s2_p1_opt7_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u63_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan 50 gram (tael)",
        sentenceWithBlank = "两 (________)",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "两"
    ),

    Exercise(
        id = "u63_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelafalan bahasa lisannya sangat baku dan jelas.",
        targetHanzi = "她 的 汉语 口语 发音 非常 标准 清楚",
        targetPinyin = "Tā de Hànyǔ kǒuyǔ fāyīn fēicháng biāozhǔn qīngchu",
        wordChips = listOf("她:Tā", "的:de", "汉语:Hànyǔ", "口语:kǒuyǔ", "发音:fāyīn", "非常:fēicháng", "标准:biāozhǔn", "清楚:qīngchu"),
        correctAnswer = "她,的,汉语,口语,发音,非常,标准,清楚",
        audioToSpeak = "她的汉语口语发音非常标准清楚。"
    ),

    Exercise(
        id = "u63_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s2_p1_m10_1", "口语", "kǒuyǔ", "bahasa lisan"),
            MatchPairItem("u63_s2_p1_m10_2", "两", "liǎng", "satuan 50 gram"),
            MatchPairItem("u63_s2_p1_m10_3", "标准", "biāozhǔn", "baku / standar"),
            MatchPairItem("u63_s2_p1_m10_4", "绿茶", "lǜchá", "teh hijau")
        )
    )
)

val bab63Stage2Part2Exercises = listOf(
    Exercise(
        id = "u63_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内容",
        targetPinyin = "nèiróng",
        targetTranslation = "isi / substansi",
        correctAnswer = "isi / substansi",
        audioToSpeak = "内容",
        pictureOptions = listOf(
            PictureOption("u63_s2_p2_opt1_1", "isi / substansi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u63_s2_p2_opt1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u63_s2_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u63_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Isi buku cerita ini sungguh menarik dan bermanfaat.",
        targetHanzi = "这本 故事书 的 内容 既 有趣 又 实用",
        targetPinyin = "Zhèběn gùshishū de nèiróng jì yǒuqù yòu shíyòng",
        wordChips = listOf("这本:Zhèběn", "故事书:gùshishū", "的:de", "内容:nèiróng", "既:jì", "有趣:yǒuqù", "又:yòu", "实用:shíyòng"),
        correctAnswer = "这本,故事书,的,内容,既,有趣,又,实用",
        audioToSpeak = "这本故事书的内容既有趣又实用。"
    ),

    Exercise(
        id = "u63_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s2_p2_m3_1", "内容", "nèiróng", "isi / substansi"),
            MatchPairItem("u63_s2_p2_m3_2", "日记", "rìjì", "buku harian"),
            MatchPairItem("u63_s2_p2_m3_3", "有趣", "yǒuqù", "menarik"),
            MatchPairItem("u63_s2_p2_m3_4", "记录", "jìlù", "mencatat")
        )
    ),

    Exercise(
        id = "u63_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "isi / substansi",
        sentenceWithBlank = "内容 (________)",
        targetHanzi = "内容",
        targetPinyin = "nèiróng",
        correctAnswer = "neirong",
        keyboardKeys = listOf("n", "e", "i", "r", "o", "g", "a", "u", "b", "d", "h", "j"),
        audioToSpeak = "内容"
    ),

    Exercise(
        id = "u63_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap malam sebelum tidur saya menulis buku harian Mandarin.",
        targetHanzi = "每天 晚上 睡前 我 坚持 用 中文 写 日记",
        targetPinyin = "Měitiān wǎnshang shuìqián wǒ jiānchí yòng Zhōngwén xiě rìjì",
        wordChips = listOf("每天:Měitiān", "晚上:wǎnshang", "睡前:shuìqián", "我:wǒ", "坚持:jiānchí", "用:yòng", "中文:Zhōngwén", "写:xiě", "日记:rìjì"),
        correctAnswer = "每天,晚上,睡前,我,坚持,用,中文,写,日记",
        illustrationRes = 0,
        audioToSpeak = "每天晚上睡前我坚持用中文写日记。"
    ),

    Exercise(
        id = "u63_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "日记 里 记录 了 许多 美好 的 校园 回忆 。",
        targetPinyin = "Rìjì li jìlù le xǔduō měihǎo de xiàoyuán huíyì .",
        targetTranslation = "Buku harian mencatat banyak kenangan indah masa sekolah.",
        correctAnswer = "Rìjì li jìlù le xǔduō měihǎo de xiàoyuán huíyì .\n日记 里 记录 了 许多 美好 的 校园 回忆 。",
        options = listOf(
            "Rìjì li jìlù le xǔduō měihǎo de xiàoyuán huíyì .\n日记 里 记录 了 许多 美好 的 校园 回忆 。",
            "Gōngyuán li shèngkāi le xǔduō piàoliang de chūntiān huāduǒ .\n公园 里 盛开 了 许多 漂亮 的 春天 花朵 。",
            "Chúfáng li zhǔnbèi le xǔduō xīnxiān de wǎncān shícái .\n厨房 里 准备 了 许多 新鲜 的 晚餐 食材 。"
        ),
        audioToSpeak = "日记里记录了许多美好的校园回忆。"
    ),

    Exercise(
        id = "u63_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日记",
        targetPinyin = "rìjì",
        targetTranslation = "buku harian",
        correctAnswer = "buku harian",
        audioToSpeak = "日记",
        pictureOptions = listOf(
            PictureOption("u63_s2_p2_opt7_1", "buku harian", "", R.drawable.art_edu_notebook, true),
            PictureOption("u63_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u63_s2_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u63_s2_p2_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u63_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku harian",
        sentenceWithBlank = "日记 (________)",
        targetHanzi = "日记",
        targetPinyin = "rìjì",
        correctAnswer = "riji",
        keyboardKeys = listOf("r", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "日记"
    ),

    Exercise(
        id = "u63_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap baca baik-baik seluruh isi pengumuman ini.",
        targetHanzi = "请 大家 仔细 阅读 这份 通知 的 内容",
        targetPinyin = "Qǐng dàjiā zǐxì yuèdú zhèfèn tōngzhī de nèiróng",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "仔细:zǐxì", "阅读:yuèdú", "这份:zhèfèn", "通知:tōngzhī", "的:de", "内容:nèiróng"),
        correctAnswer = "请,大家,仔细,阅读,这份,通知,的,内容",
        audioToSpeak = "请大家仔细阅读这份通知的内容。"
    ),

    Exercise(
        id = "u63_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s2_p2_m10_1", "口语", "kǒuyǔ", "bahasa lisan"),
            MatchPairItem("u63_s2_p2_m10_2", "两", "liǎng", "satuan 50 gram"),
            MatchPairItem("u63_s2_p2_m10_3", "内容", "nèiróng", "isi / substansi"),
            MatchPairItem("u63_s2_p2_m10_4", "日记", "rìjì", "buku harian")
        )
    )
)
