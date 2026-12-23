package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 106 (NEW HSK 5) - STAGE 4: Seruan, Interjeksi & Nuansa Percakapan
// =========================================================================

val bab106Stage4Part1Exercises = listOf(
    Exercise(
        id = "u106_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哦",
        targetPinyin = "ò",
        targetTranslation = "oh (paham)",
        correctAnswer = "oh (paham)",
        audioToSpeak = "哦",
        pictureOptions = listOf(
            PictureOption("u106_s4_p1_o1_1", "oh (paham)", "", R.drawable.art_person_murid, true),
            PictureOption("u106_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u106_s4_p1_o1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u106_s4_p1_o1_4", "air putih", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u106_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Oh, ternyata kalian semua berasal dari kota yang sama.",
        targetHanzi = "哦 原来 你们 都 来自 同 一 座 城市",
        targetPinyin = "Ò yuánlái nǐmen dōu láizì tóng yí zuò chéngshì",
        wordChips = listOf("哦:Ò", "原来:yuánlái", "你们:nǐmen", "都:dōu", "来自:láizì", "同:tóng", "一:yí", "座:zuò", "城市:chéngshì"),
        correctAnswer = "哦,原来,你们,都,来自,同,一,座,城市",
        audioToSpeak = "哦，原来你们都来自同一座城市！"
    ),

    Exercise(
        id = "u106_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s4_p1_m1_1", "哦", "ò", "oh (mengerti)"),
            MatchPairItem("u106_s4_p1_m1_2", "绕", "rào", "memutar / mengelilingi"),
            MatchPairItem("u106_s4_p1_m1_3", "原来", "yuánlái", "ternyata"),
            MatchPairItem("u106_s4_p1_m1_4", "公园", "gōngyuán", "taman")
        )
    ),

    Exercise(
        id = "u106_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oh (paham)",
        sentenceWithBlank = "哦 (________)",
        targetHanzi = "哦",
        targetPinyin = "ò",
        correctAnswer = "o",
        keyboardKeys = listOf("o", "a", "e", "i", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "哦"
    ),

    Exercise(
        id = "u106_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi kakek berjalan santai mengelilingi danau.",
        targetHanzi = "爷爷 每天 早上 绕 着 湖边 散步",
        targetPinyin = "Yéye měitiān zǎoshang rào zhe húbiān sànbù",
        wordChips = listOf("爷爷:Yéye", "每天:měitiān", "早上:zǎoshang", "绕:rào", "着:zhe", "湖边:húbiān", "散步:sànbù"),
        correctAnswer = "爷爷,每天,早上,绕,着,湖边,散步",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天早上绕着湖边散步。"
    ),

    Exercise(
        id = "u106_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 修路 我们 只好 绕 路 过去",
        targetPinyin = "Qiánmiàn xiūlù wǒmen zhǐhǎo rào lù guòqù",
        targetTranslation = "Jalan di depan sedang diperbaiki, kita harus memutar lewat jalan lain.",
        correctAnswer = "Qiánmiàn xiūlù wǒmen zhǐhǎo rào lù guòqù\n前面 修路 我们 只好 绕 路 过去",
        options = listOf(
            "Qiánmiàn xiūlù wǒmen zhǐhǎo rào lù guòqù\n前面 修路 我们 只好 绕 路 过去",
            "Qiánmiàn shāngdiàn wǒmen shùnbiàn jìnqù mǎi shuǐguǒ\n前面 商店 我们 顺便 进去 买 水果",
            "Qiánmiàn chēzhàn dàjiā páiduì děnghòu gōngjiāochē\n前面 车站 大家 排队 等候 公交车"
        ),
        audioToSpeak = "前面修路，我们只好绕路过去。"
    ),

    Exercise(
        id = "u106_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绕",
        targetPinyin = "rào",
        targetTranslation = "memutar / keliling",
        correctAnswer = "memutar / keliling",
        audioToSpeak = "绕",
        pictureOptions = listOf(
            PictureOption("u106_s4_p1_o7_1", "memutar / keliling", "", R.drawable.art_trans_go, true),
            PictureOption("u106_s4_p1_o7_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u106_s4_p1_o7_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u106_s4_p1_o7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u106_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memutar / keliling",
        sentenceWithBlank = "绕 (________)",
        targetHanzi = "绕",
        targetPinyin = "rào",
        correctAnswer = "rao",
        keyboardKeys = listOf("r", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "绕"
    ),

    Exercise(
        id = "u106_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Oh, saya mengerti maksud penjelasan guru barusan.",
        targetHanzi = "哦 我 明白 老师 刚才 讲 的 意思 了",
        targetPinyin = "Ò wǒ míngbai lǎoshī gāngcái jiǎng de yìsi le",
        wordChips = listOf("哦:Ò", "我:wǒ", "明白:míngbai", "老师:lǎoshī", "刚才:gāngcái", "讲:jiǎng", "的:de", "意思:yìsi", "了:le"),
        correctAnswer = "哦,我,明白,老师,刚才,讲,的,意思,了",
        audioToSpeak = "哦，我明白老师刚才讲的意思了。"
    ),

    Exercise(
        id = "u106_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s4_p1_m2_1", "哦", "ò", "seruan paham"),
            MatchPairItem("u106_s4_p1_m2_2", "绕路", "ràolù", "ambil jalan memutar"),
            MatchPairItem("u106_s4_p1_m2_3", "湖边", "húbiān", "tepi danau"),
            MatchPairItem("u106_s4_p1_m2_4", "明白", "míngbai", "mengerti")
        )
    )
)

val bab106Stage4Part2Exercises = listOf(
    Exercise(
        id = "u106_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日历",
        targetPinyin = "rìlì",
        targetTranslation = "kalender",
        correctAnswer = "kalender",
        audioToSpeak = "日历",
        pictureOptions = listOf(
            PictureOption("u106_s4_p2_o1_1", "kalender", "", R.drawable.art_calendar_clock, true),
            PictureOption("u106_s4_p2_o1_2", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u106_s4_p2_o1_3", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u106_s4_p2_o1_4", "olahraga gym", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u106_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menandai tanggal ujian penting di atas kalender.",
        targetHanzi = "我 在 日历 上 标出 了 重要 考试 日期",
        targetPinyin = "Wǒ zài rìlì shang biāochū le zhòngyào kǎoshì rìqī",
        wordChips = listOf("我:Wǒ", "在:zài", "日历:rìlì", "上:shang", "标出:biāochū", "了:le", "重要:zhòngyào", "考试:kǎoshì", "日期:rìqī"),
        correctAnswer = "我,在,日历,上,标出,了,重要,考试,日期",
        audioToSpeak = "我在日历上标出了重要考试日期。"
    ),

    Exercise(
        id = "u106_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s4_p2_m1_1", "日历", "rìlì", "kalender"),
            MatchPairItem("u106_s4_p2_m1_2", "时常", "shícháng", "sering kali"),
            MatchPairItem("u106_s4_p2_m1_3", "日期", "rìqī", "tanggal"),
            MatchPairItem("u106_s4_p2_m1_4", "联系", "liánxì", "menghubungi")
        )
    ),

    Exercise(
        id = "u106_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalender",
        sentenceWithBlank = "日历 (________)",
        targetHanzi = "日历",
        targetPinyin = "rìlì",
        correctAnswer = "rili",
        keyboardKeys = listOf("r", "i", "l", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "日历"
    ),

    Exercise(
        id = "u106_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun tinggal jauh, mereka tetap sering saling menghubungi.",
        targetHanzi = "虽然 住 得 很 远 他们 仍 时常 联系",
        targetPinyin = "Suīrán zhù de hěn yuǎn tāmen réng shícháng liánxì",
        wordChips = listOf("虽然:Suīrán", "住:zhù", "得:de", "很:hěn", "远:yuǎn", "他们:tāmen", "仍:réng", "时常:shícháng", "联系:liánxì"),
        correctAnswer = "虽然,住,得,很,远,他们,仍,时常,联系",
        illustrationRes = 0,
        audioToSpeak = "虽然住得很远，他们仍时常联系。"
    ),

    Exercise(
        id = "u106_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 时常 提醒 我 要 注意 身体 健康",
        targetPinyin = "Māma shícháng tíxǐng wǒ yào zhùyì shēntǐ jiànkāng",
        targetTranslation = "Ibu sering mengingatkan saya agar menjaga kesehatan tubuh.",
        correctAnswer = "Māma shícháng tíxǐng wǒ yào zhùyì shēntǐ jiànkāng\n妈妈 时常 提醒 我 要 注意 身体 健康",
        options = listOf(
            "Māma shícháng tíxǐng wǒ yào zhùyì shēntǐ jiànkāng\n妈妈 时常 提醒 我 要 注意 身体 健康",
            "Māma zuótiān xiàwǔ qù chāoshì mǎile hěnduō shūcài\n妈妈 昨天 下午 去 超市 买了 很多 蔬菜",
            "Māma zhèngzài chúfáng zhǔnbèi fēngshèng de wǎnfàn\n妈妈 正在 厨房 准备 丰盛 的 晚饭"
        ),
        audioToSpeak = "妈妈时常提醒我要注意身体健康。"
    ),

    Exercise(
        id = "u106_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时常",
        targetPinyin = "shícháng",
        targetTranslation = "sering kali",
        correctAnswer = "sering kali",
        audioToSpeak = "时常",
        pictureOptions = listOf(
            PictureOption("u106_s4_p2_o7_1", "sering kali", "", R.drawable.art_time_clock, true),
            PictureOption("u106_s4_p2_o7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u106_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u106_s4_p2_o7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u106_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering kali",
        sentenceWithBlank = "时常 (________)",
        targetHanzi = "时常",
        targetPinyin = "shícháng",
        correctAnswer = "shichang",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "时常"
    ),

    Exercise(
        id = "u106_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dinding ruang tamu tergantung sebuah kalender baru.",
        targetHanzi = "客厅 的 墙 上 挂 着 一 本 新 日历",
        targetPinyin = "Kètīng de qiáng shang guà zhe yì běn xīn rìlì",
        wordChips = listOf("客厅:Kètīng", "的:de", "墙:qiáng", "上:shang", "挂:guà", "着:zhe", "一:yì", "本:běn", "新:xīn", "日历:rìlì"),
        correctAnswer = "客厅,的,墙,上,挂,着,一,本,新,日历",
        audioToSpeak = "客厅的墙上挂着一本新日历。"
    ),

    Exercise(
        id = "u106_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s4_p2_m2_1", "哦", "ò", "oh (paham)"),
            MatchPairItem("u106_s4_p2_m2_2", "绕", "rào", "mengelilingi"),
            MatchPairItem("u106_s4_p2_m2_3", "日历", "rìlì", "kalender"),
            MatchPairItem("u106_s4_p2_m2_4", "时常", "shícháng", "sering kali")
        )
    )
)
