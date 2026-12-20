package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage4Part1Exercises = listOf(
    Exercise(
        id = "u98_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弄",
        targetPinyin = "nòng",
        targetTranslation = "menangani / membuat",
        correctAnswer = "menangani / membuat",
        audioToSpeak = "弄",
        pictureOptions = listOf(
            PictureOption("u98_s4_p1_opt1_1", "menangani / membuat", "", R.drawable.art_edu_study, true),
            PictureOption("u98_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u98_s4_p1_opt1_3", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u98_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u98_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menyimpulkan, kita harus memastikan duduk perkaranya dengan sangat jelas.",
        targetHanzi = "下 结论 前 必须 先 把 事情 原因 弄 清楚 。",
        targetPinyin = "Xià jiélùn qián bìxū xiān bǎ shìqing yuányīn nòng qīngchu .",
        wordChips = listOf("下:Xià", "结论:jiélùn", "前:qián", "必须:bìxū", "先:xiān", "把:bǎ", "事情:shìqing", "原因:yuányīn", "弄:nòng", "清楚:qīngchu", "。:."),
        correctAnswer = "下,结论,前,必须,先,把,事情,原因,弄,清楚,。",
        audioToSpeak = "下结论前必须先把事情原因弄清楚。"
    ),

    Exercise(
        id = "u98_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s4_p1_m3_1", "弄", "nòng", "menangani / membuat"),
            MatchPairItem("u98_s4_p1_m3_2", "晚餐", "wǎncān", "makan malam"),
            MatchPairItem("u98_s4_p1_m3_3", "原因", "yuányīn", "penyebab"),
            MatchPairItem("u98_s4_p1_m3_4", "结论", "jiélùn", "kesimpulan")
        )
    ),

    Exercise(
        id = "u98_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangani / membuat",
        sentenceWithBlank = "弄 (________)",
        targetHanzi = "弄",
        targetPinyin = "nòng",
        correctAnswer = "nong",
        keyboardKeys = listOf("n", "o", "g", "a", "e", "i", "u", "b", "d", "h", "s", "t"),
        audioToSpeak = "弄"
    ),

    Exercise(
        id = "u98_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat makan malam bersama, kami berdua meluruskan salah paham yang sempat terjadi.",
        targetHanzi = "吃 晚餐 时 ， 我们 俩 彻底 消除 了 之前 的 分歧 。",
        targetPinyin = "Chī wǎncān shí , wǒmen liǎ chèdǐ xiāochú le zhīqián de fēnqí .",
        wordChips = listOf("吃:Chī", "晚餐:wǎncān", "时:shí", "，:,", "我们:wǒmen", "俩:liǎ", "彻底:chèdǐ", "消除:xiāochú", "了:le", "之前:zhīqián", "的:de", "分歧:fēnqí", "。:."),
        correctAnswer = "吃,晚餐,时,，,我们,俩,彻底,消除,了,之前,的,分歧,。",
        illustrationRes = 0,
        audioToSpeak = "吃晚餐时，我们俩彻底消除了之前的分歧。"
    ),

    Exercise(
        id = "u98_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "千万 别 把 重要 的 备份 文件 弄 丢 了 。",
        targetPinyin = "Qiānwàn bié bǎ zhòngyào de bèifèn wénjiàn nòng diū le .",
        targetTranslation = "Jangan sekali-kali sampai menghilangkan berkas cadangan yang penting itu.",
        correctAnswer = "Qiānwàn bié bǎ zhòngyào de bèifèn wénjiàn nòng diū le .\n千万 别 把 重要 的 备份 文件 弄 丢 了 。",
        options = listOf(
            "Qiānwàn bié bǎ zhòngyào de bèifèn wénjiàn nòng diū le .\n千万 别 把 重要 的 备份 文件 弄 丢 了 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "千万别把重要的备份文件弄丢了。"
    ),

    Exercise(
        id = "u98_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚餐",
        targetPinyin = "wǎncān",
        targetTranslation = "makan malam",
        correctAnswer = "makan malam",
        audioToSpeak = "晚餐",
        pictureOptions = listOf(
            PictureOption("u98_s4_p1_opt7_1", "makan malam", "", R.drawable.art_action_eat, true),
            PictureOption("u98_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u98_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u98_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u98_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makan malam",
        sentenceWithBlank = "晚餐 (________)",
        targetHanzi = "晚餐",
        targetPinyin = "wǎncān",
        correctAnswer = "wancan",
        keyboardKeys = listOf("w", "a", "n", "c", "e", "i", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "晚餐"
    ),

    Exercise(
        id = "u98_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berhasil menyelesaikan gangguan sistem, tim akhirnya bisa menikmati makan malam tenang.",
        targetHanzi = "排除 故障 后 ， 大家 终于 安心 吃 上 了 晚餐 。",
        targetPinyin = "Páichú gùzhàng hòu , dàjiā zhōngyú ānxīn chī shàng le wǎncān .",
        wordChips = listOf("排除:Páichú", "故障:gùzhàng", "后:hòu", "，:,", "大家:dàjiā", "终于:zhōngyú", "安心:ānxīn", "吃:chī", "上:shàng", "了:le", "晚餐:wǎncān", "。:."),
        correctAnswer = "排除,故障,后,，,大家,终于,安心,吃,上,了,晚餐,。",
        audioToSpeak = "排除故障后，大家终于安心吃上了晚餐。"
    ),

    Exercise(
        id = "u98_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s4_p1_m10_1", "弄清楚", "nòngqīngchu", "memastikan jelas"),
            MatchPairItem("u98_s4_p1_m10_2", "晚餐", "wǎncān", "santapan malam"),
            MatchPairItem("u98_s4_p1_m10_3", "分歧", "fēnqí", "perbedaan pendapat"),
            MatchPairItem("u98_s4_p1_m10_4", "故障", "gùzhàng", "kerusakan / gangguan")
        )
    )
)

val bab98Stage4Part2Exercises = listOf(
    Exercise(
        id = "u98_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危险",
        targetPinyin = "wēixiǎn",
        targetTranslation = "bahaya / berbahaya",
        correctAnswer = "bahaya / berbahaya",
        audioToSpeak = "危险",
        pictureOptions = listOf(
            PictureOption("u98_s4_p2_opt1_1", "bahaya / berbahaya", "", R.drawable.art_weather_rain, true),
            PictureOption("u98_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u98_s4_p2_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u98_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u98_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyentuh kabel listrik dengan tangan basah sangat berbahaya dan harus dihindari.",
        targetHanzi = "湿 手 触摸 电源 非常 危险 ， 必须 严加 防范 。",
        targetPinyin = "Shī shǒu chùmō diànyuán fēicháng wēixiǎn , bìxū yánjiā fángfàn .",
        wordChips = listOf("湿:Shī", "手:shǒu", "触摸:chùmō", "电源:diànyuán", "非常:fēicháng", "危险:wēixiǎn", "，:,", "必须:bìxū", "严加:yánjiā", "防范:fángfàn", "。:."),
        correctAnswer = "湿,手,触摸,电源,非常,危险,，,必须,严加,防范,。",
        audioToSpeak = "湿手触摸电源非常危险，必须严加防范。"
    ),

    Exercise(
        id = "u98_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s4_p2_m3_1", "危险", "wēixiǎn", "bahaya / berbahaya"),
            MatchPairItem("u98_s4_p2_m3_2", "午餐", "wǔcān", "makan siang"),
            MatchPairItem("u98_s4_p2_m3_3", "防范", "fángfàn", "waspada / mencegah"),
            MatchPairItem("u98_s4_p2_m3_4", "演练", "yǎnliàn", "simulasi / latihan")
        )
    ),

    Exercise(
        id = "u98_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahaya / berbahaya",
        sentenceWithBlank = "危险 (________)",
        targetHanzi = "危险",
        targetPinyin = "wēixiǎn",
        correctAnswer = "weixian",
        keyboardKeys = listOf("w", "e", "i", "x", "a", "n", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "危险"
    ),

    Exercise(
        id = "u98_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat jam istirahat makan siang, rekan kerja berdiskusi mencari solusi atas kendala proyek.",
        targetHanzi = "同事 们 利用 午餐 时间 商量 解决 方案 。",
        targetPinyin = "Tóngshì men lìyòng wǔcān shíjiān shāngliang jiějué fāngàn .",
        wordChips = listOf("同事:Tóngshì", "们:men", "利用:lìyòng", "午餐:wǔcān", "时间:shíjiān", "商量:shāngliang", "解决:jiějué", "方案:fāngàn", "。:."),
        correctAnswer = "同事,们,利用,午餐,时间,商量,解决,方案,。",
        illustrationRes = 0,
        audioToSpeak = "同事们利用午餐时间商量解决方案。"
    ),

    Exercise(
        id = "u98_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 危险 情况 时 ， 保持 冷静 比 什么 都 重要 。",
        targetPinyin = "Yùdào wēixiǎn qíngkuàng shí , bǎochí lěngjìng bǐ shénme dōu zhòngyào .",
        targetTranslation = "Saat menghadapi situasi berbahaya, tetap tenang lebih penting daripada apa pun.",
        correctAnswer = "Yùdào wēixiǎn qíngkuàng shí , bǎochí lěngjìng bǐ shénme dōu zhòngyào .\n遇到 危险 情况 时 ， 保持 冷静 比 什么 都 重要 。",
        options = listOf(
            "Yùdào wēixiǎn qíngkuàng shí , bǎochí lěngjìng bǐ shénme dōu zhòngyào .\n遇到 危险 情况 时 ， 保持 冷静 比 什么 都 重要 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "遇到危险情况时，保持冷静比什么都重要。"
    ),

    Exercise(
        id = "u98_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "午餐",
        targetPinyin = "wǔcān",
        targetTranslation = "makan siang",
        correctAnswer = "makan siang",
        audioToSpeak = "午餐",
        pictureOptions = listOf(
            PictureOption("u98_s4_p2_opt7_1", "makan siang", "", R.drawable.art_food_rice, true),
            PictureOption("u98_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u98_s4_p2_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u98_s4_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u98_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makan siang",
        sentenceWithBlank = "午餐 (________)",
        targetHanzi = "午餐",
        targetPinyin = "wǔcān",
        correctAnswer = "wucan",
        keyboardKeys = listOf("w", "u", "c", "a", "n", "e", "i", "o", "g", "b", "d", "s"),
        audioToSpeak = "午餐"
    ),

    Exercise(
        id = "u98_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun pekerjaan mendesak, jangan melewatkan makan siang agar kesehatan tetap terjaga.",
        targetHanzi = "工作 再 忙 也 要 按时 吃 午餐 ， 否则 伤 身体 。",
        targetPinyin = "Gōngzuò zài máng yě yào ànshí chī wǔcān , fǒuzé shāng shēntǐ .",
        wordChips = listOf("工作:Gōngzuò", "再:zài", "忙:máng", "也:yě", "要:yào", "按时:ànshí", "吃:chī", "午餐:wǔcān", "，:,", "否则:fǒuzé", "伤:shāng", "身体:shēntǐ", "。:."),
        correctAnswer = "工作,再,忙,也,要,按时,吃,午餐,，,否则,伤,身体,。",
        audioToSpeak = "工作再忙也要按时吃午餐，否则伤身体。"
    ),

    Exercise(
        id = "u98_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s4_p2_m10_1", "危险", "wēixiǎn", "risiko bahaya"),
            MatchPairItem("u98_s4_p2_m10_2", "午餐", "wǔcān", "santapan siang"),
            MatchPairItem("u98_s4_p2_m10_3", "商量", "shāngliang", "berdiskusi"),
            MatchPairItem("u98_s4_p2_m10_4", "按时", "ànshí", "tepat waktu")
        )
    )
)
