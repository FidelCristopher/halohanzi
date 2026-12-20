package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 78: Media Massa, Berita & Iklan - STAGE 2
// =========================================================================

val bab78Stage2Part1Exercises = listOf(
    Exercise(
        id = "u78_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道",
        targetPinyin = "dào",
        targetTranslation = "jalan / satuan soal",
        correctAnswer = "jalan / satuan soal",
        audioToSpeak = "道",
        pictureOptions = listOf(
            PictureOption("u78_s2_p1_opt1_1", "jalan / satuan soal", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u78_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u78_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u78_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u78_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah hujan reda muncul seberkas pelangi indah di langit.",
        targetHanzi = "雨停 以后 天空 中 出现 了 一 道 彩虹",
        targetPinyin = "Yǔtíng yǐhòu tiānkōng zhōng chūxiàn le yí dào cǎihóng",
        wordChips = listOf("雨停:Yǔtíng", "以后:yǐhòu", "天空:tiānkōng", "中:zhōng", "出现:chūxiàn", "了:le", "一:yí", "道:dào", "彩虹:cǎihóng"),
        correctAnswer = "雨停,以后,天空,中,出现,了,一,道,彩虹",
        audioToSpeak = "雨停以后，天空中出现了一道彩虹。"
    ),

    Exercise(
        id = "u78_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s2_p1_m3_1", "道", "dào", "jalan / satuan berkas"),
            MatchPairItem("u78_s2_p1_m3_2", "道歉", "dàoqiàn", "meminta maaf"),
            MatchPairItem("u78_s2_p1_m3_3", "诚恳", "chéngkěn", "tulus"),
            MatchPairItem("u78_s2_p1_m3_4", "失误", "shīwù", "kekeliruan")
        )
    ),

    Exercise(
        id = "u78_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan / satuan",
        sentenceWithBlank = "道 (________)",
        targetHanzi = "道",
        targetPinyin = "dào",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "道"
    ),

    Exercise(
        id = "u78_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Redaksi surat kabar menyampaikan permintaan maaf tulus atas kekeliruan cetak.",
        targetHanzi = "报社 就 印刷 失误 向 读者 诚恳 道歉",
        targetPinyin = "Bàoshè jiù yìnshuā shīwù xiàng dúzhě chéngkěn dàoqiàn",
        wordChips = listOf("报社:Bàoshè", "就:jiù", "印刷:yìnshuā", "失误:shīwù", "向:xiàng", "读者:dúzhě", "诚恳:chéngkěn", "道歉:dàoqiàn"),
        correctAnswer = "报社,就,印刷,失误,向,读者,诚恳,道歉",
        illustrationRes = 0,
        audioToSpeak = "报社就印刷失误向读者诚恳道歉。"
    ),

    Exercise(
        id = "u78_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做错 事情 应该 主动 承认 错误 并 道歉 。",
        targetPinyin = "Zuòcuò shìqing yīnggāi zhǔdòng chéngrèn cuòwù bìng dàoqiàn .",
        targetTranslation = "Jika berbuat salah kita hendaknya berani mengakui dan meminta maaf.",
        correctAnswer = "Zuòcuò shìqing yīnggāi zhǔdòng chéngrèn cuòwù bìng dàoqiàn .\n做错 事情 应该 主动 承认 错误 并 道歉 。",
        options = listOf(
            "Zuòcuò shìqing yīnggāi zhǔdòng chéngrèn cuòwù bìng dàoqiàn .\n做错 事情 应该 主动 承认 错误 并 道歉 。",
            "Dàodá chēzhàn zhīhòu yīnggāi tíqián jiǎnpiào zhǔnbèi shàngchē .\n到达 车站 之后 应该 提前 检票 准备 上车 。",
            "Jìnrù gōngyuán cānguān yīnggāi àihù huācǎo bǎochí qīngjié .\n进入 公园 参观 应该 爱护 花草 保持 清洁 。"
        ),
        audioToSpeak = "做错事情应该主动承认错误并道歉。"
    ),

    Exercise(
        id = "u78_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道歉",
        targetPinyin = "dàoqiàn",
        targetTranslation = "meminta maaf",
        correctAnswer = "meminta maaf",
        audioToSpeak = "道歉",
        pictureOptions = listOf(
            PictureOption("u78_s2_p1_opt7_1", "meminta maaf", "", R.drawable.art_rel_care, true),
            PictureOption("u78_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u78_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u78_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u78_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta maaf",
        sentenceWithBlank = "道歉 (________)",
        targetHanzi = "道歉",
        targetPinyin = "dàoqiàn",
        correctAnswer = "daoqian",
        keyboardKeys = listOf("d", "a", "o", "q", "i", "n", "e", "u", "b", "g", "h", "j"),
        audioToSpeak = "道歉"
    ),

    Exercise(
        id = "u78_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam acara kuliner itu koki menyiapkan tiga hidangan khas lezat.",
        targetHanzi = "美食 节目 里 厨师 准备 了 三 道 特色菜",
        targetPinyin = "Měishí jiémù li chúshī zhǔnbèi le sān dào tèsècài",
        wordChips = listOf("美食:Měishí", "节目:jiémù", "里:li", "厨师:chúshī", "准备:zhǔnbèi", "了:le", "三:sān", "道:dào", "特色菜:tèsècài"),
        correctAnswer = "美食,节目,里,厨师,准备,了,三,道,特色菜",
        audioToSpeak = "美食节目里厨师准备了三道特色菜。"
    ),

    Exercise(
        id = "u78_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s2_p1_m10_1", "道", "dào", "jalan / satuan hidangan"),
            MatchPairItem("u78_s2_p1_m10_2", "道歉", "dàoqiàn", "meminta maaf"),
            MatchPairItem("u78_s2_p1_m10_3", "彩虹", "cǎihóng", "pelangi"),
            MatchPairItem("u78_s2_p1_m10_4", "美食", "měishí", "kuliner lezat")
        )
    )
)

val bab78Stage2Part2Exercises = listOf(
    Exercise(
        id = "u78_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读者",
        targetPinyin = "dúzhě",
        targetTranslation = "pembaca",
        correctAnswer = "pembaca",
        audioToSpeak = "读者",
        pictureOptions = listOf(
            PictureOption("u78_s2_p2_opt1_1", "pembaca", "", R.drawable.art_edu_study, true),
            PictureOption("u78_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u78_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u78_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u78_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kolom opini di surat kabar ini sangat disukai banyak pembaca.",
        targetHanzi = "这份 报纸 的 评论 专栏 很 受 读者 欢迎",
        targetPinyin = "Zhèfèn bàozhǐ de pínglùn zhuānlán hěn shòu dúzhě huānyíng",
        wordChips = listOf("这份:Zhèfèn", "报纸:bàozhǐ", "的:de", "评论:pínglùn", "专栏:zhuānlán", "很:hěn", "受:shòu", "读者:dúzhě", "欢迎:huānyíng"),
        correctAnswer = "这份,报纸,的,评论,专栏,很,受,读者,欢迎",
        audioToSpeak = "这份报纸的评论专栏很受读者欢迎。"
    ),

    Exercise(
        id = "u78_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s2_p2_m3_1", "读者", "dúzhě", "pembaca"),
            MatchPairItem("u78_s2_p2_m3_2", "发出", "fāchū", "mengirim / mengeluarkan"),
            MatchPairItem("u78_s2_p2_m3_3", "邀请", "yāoqǐng", "undangan"),
            MatchPairItem("u78_s2_p2_m3_4", "预警", "yùjǐng", "peringatan dini")
        )
    ),

    Exercise(
        id = "u78_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pembaca",
        sentenceWithBlank = "读者 (________)",
        targetHanzi = "读者",
        targetPinyin = "dúzhě",
        correctAnswer = "duzhe",
        keyboardKeys = listOf("d", "u", "z", "h", "e", "a", "i", "o", "b", "g", "j", "l"),
        audioToSpeak = "读者"
    ),

    Exercise(
        id = "u78_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan hujan lebat kepada seluruh warga.",
        targetHanzi = "气象台 向 全市 居民 发出 了 暴雨 预警",
        targetPinyin = "Qìxiàngtái xiàng quánshì jūmín fāchū le bàoyǔ yùjǐng",
        wordChips = listOf("气象台:Qìxiàngtái", "向:xiàng", "全市:quánshì", "居民:jūmín", "发出:fāchū", "了:le", "暴雨:bàoyǔ", "预警:yùjǐng"),
        correctAnswer = "气象台,向,全市,居民,发出,了,暴雨,预警",
        illustrationRes = 0,
        audioToSpeak = "气象台向全市居民发出了暴雨预警。"
    ),

    Exercise(
        id = "u78_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "主办方 已经 向 各家 媒体 发出 采访 邀请 。",
        targetPinyin = "Zhǔbànfāng yǐjīng xiàng gèjiā méitǐ fāchū cǎifǎng yāoqǐng .",
        targetTranslation = "Penyelenggara sudah mengirimkan undangan liputan kepada para wartawan.",
        correctAnswer = "Zhǔbànfāng yǐjīng xiàng gèjiā méitǐ fāchū cǎifǎng yāoqǐng .\n主办方 已经 向 各家 媒体 发出 采访 邀请 。",
        options = listOf(
            "Zhǔbànfāng yǐjīng xiàng gèjiā méitǐ fāchū cǎifǎng yāoqǐng .\n主办方 已经 向 各家 媒体 发出 采访 邀请 。",
            "Fúwùyuán yǐjīng gěi měizhuō kèrén sòngshàng càidān rèchá .\n服务员 已经 给 每桌 客人 送上 菜单 热茶 。",
            "Lǎoshī yǐjīng bǎ qīmò kǎoshì chéngjì gàosu dàjiā .\n老师 已经 把 期末 考试 成绩 告诉 大家 。"
        ),
        audioToSpeak = "主办方已经向各家媒体发出采访邀请。"
    ),

    Exercise(
        id = "u78_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发出",
        targetPinyin = "fāchū",
        targetTranslation = "mengirim / mengeluarkan",
        correctAnswer = "mengirim / mengeluarkan",
        audioToSpeak = "发出",
        pictureOptions = listOf(
            PictureOption("u78_s2_p2_opt7_1", "mengirim / mengeluarkan", "", R.drawable.art_pos_out, true),
            PictureOption("u78_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u78_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u78_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u78_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim / mengeluarkan",
        sentenceWithBlank = "发出 (________)",
        targetHanzi = "发出",
        targetPinyin = "fāchū",
        correctAnswer = "fachu",
        keyboardKeys = listOf("f", "a", "c", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "发出"
    ),

    Exercise(
        id = "u78_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penulis buku mengadakan acara jumpa pembaca di toko buku pusat.",
        targetHanzi = "作者 在 中心 书店 举办 了 读者 见面会",
        targetPinyin = "Zuòzhě zài zhōngxīn shūdiàn jǔbàn le dúzhě jiànmiànhuì",
        wordChips = listOf("作者:Zuòzhě", "在:zài", "中心:zhōngxīn", "书店:shūdiàn", "举办:jǔbàn", "了:le", "读者:dúzhě", "见面会:jiànmiànhuì"),
        correctAnswer = "作者,在,中心,书店,举办,了,读者,见面会",
        audioToSpeak = "作者在中心书店举办了读者见面会。"
    ),

    Exercise(
        id = "u78_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s2_p2_m10_1", "道", "dào", "jalan / satuan"),
            MatchPairItem("u78_s2_p2_m10_2", "道歉", "dàoqiàn", "meminta maaf"),
            MatchPairItem("u78_s2_p2_m10_3", "读者", "dúzhě", "pembaca"),
            MatchPairItem("u78_s2_p2_m10_4", "发出", "fāchū", "mengeluarkan / kirim")
        )
    )
)
