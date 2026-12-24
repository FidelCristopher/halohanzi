package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 114 (NEW HSK 5) - STAGE 1: Empati, Kepedulian & Dukungan Moral
// =========================================================================

val bab114Stage1Part1Exercises = listOf(
    Exercise(
        id = "u114_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱护",
        targetPinyin = "àihù",
        targetTranslation = "merawat dengan baik",
        correctAnswer = "merawat dengan baik",
        audioToSpeak = "爱护",
        pictureOptions = listOf(
            PictureOption("u114_s1_p1_o1_1", "merawat dengan baik", "", R.drawable.art_nature_flower, true),
            PictureOption("u114_s1_p1_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u114_s1_p1_o1_3", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u114_s1_p1_o1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u114_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang hendaknya menjaga dan merawat lingkungan alam kita.",
        targetHanzi = "每个 人 都 应该 爱护 自然 环境",
        targetPinyin = "Měige rén dōu yīnggāi àihù zìrán huánjìng",
        wordChips = listOf("每个:Měige", "人:rén", "都:dōu", "应该:yīnggāi", "爱护:àihù", "自然:zìrán", "环境:huánjìng"),
        correctAnswer = "每个,人,都,应该,爱护,自然,环境",
        audioToSpeak = "每个人都应该爱护自然环境。"
    ),

    Exercise(
        id = "u114_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s1_p1_m1_1", "爱护", "àihù", "merawat / menyayangi"),
            MatchPairItem("u114_s1_p1_m1_2", "安", "ān", "damai / tenang"),
            MatchPairItem("u114_s1_p1_m1_3", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u114_s1_p1_m1_4", "平安", "píng'ān", "selamat sentosa")
        )
    ),

    Exercise(
        id = "u114_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merawat / menyayangi",
        sentenceWithBlank = "爱护 (________)",
        targetHanzi = "爱护",
        targetPinyin = "àihù",
        correctAnswer = "aihu",
        keyboardKeys = listOf("a", "i", "h", "u", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "爱护"
    ),

    Exercise(
        id = "u114_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar kamu tiba dengan selamat, hatiku akhirnya terasa tenang.",
        targetHanzi = "听说 你 平安 到达 我 心里 终于 安 了",
        targetPinyin = "Tīngshuō nǐ píng'ān dàodá wǒ xīnlǐ zhōngyú ān le",
        wordChips = listOf("听说:Tīngshuō", "你:nǐ", "平安:píng'ān", "到达:dàodá", "我:wǒ", "心里:xīnlǐ", "终于:zhōngyú", "安:ān", "了:le"),
        correctAnswer = "听说,你,平安,到达,我,心里,终于,安,了",
        illustrationRes = 0,
        audioToSpeak = "听说你平安到达，我心里终于安了。"
    ),

    Exercise(
        id = "u114_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "同学们 要 爱护 图书馆 借来 的 书籍",
        targetPinyin = "Tóngxuémen yào àihù túshūguǎn jièlái de shūjí",
        targetTranslation = "Siswa wajib merawat buku perpustakaan agar bisa dibaca banyak orang.",
        correctAnswer = "Tóngxuémen yào àihù túshūguǎn jièlái de shūjí\n同学们 要 爱护 图书馆 借来 的 书籍",
        options = listOf(
            "Tóngxuémen yào àihù túshūguǎn jièlái de shūjí\n同学们 要 爱护 图书馆 借来 的 书籍",
            "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng\n小 朋友 昨天 下午 去 公园 放 风筝",
            "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo\n今天 早上 妈妈 做 了 一 锅 热 面条"
        ),
        audioToSpeak = "同学们要爱护图书馆借来的书籍。"
    ),

    Exercise(
        id = "u114_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安",
        targetPinyin = "ān",
        targetTranslation = "tenang / damai",
        correctAnswer = "tenang / damai",
        audioToSpeak = "安",
        pictureOptions = listOf(
            PictureOption("u114_s1_p1_o7_1", "tenang / damai", "", R.drawable.art_weather_sunny, true),
            PictureOption("u114_s1_p1_o7_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u114_s1_p1_o7_3", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u114_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u114_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "damai / tenang",
        sentenceWithBlank = "安 (________)",
        targetHanzi = "安",
        targetPinyin = "ān",
        correctAnswer = "an",
        keyboardKeys = listOf("a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "安"
    ),

    Exercise(
        id = "u114_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tukang baru saja memasang lampu baru di langit-langit ruang tamu.",
        targetHanzi = "师傅 刚 在 客厅 顶上 安 了 新 灯",
        targetPinyin = "Shīfu gāng zài kètīng dǐngshang ān le xīn dēng",
        wordChips = listOf("师傅:Shīfu", "刚:gāng", "在:zài", "客厅:kètīng", "顶上:dǐngshang", "安:ān", "了:le", "新:xīn", "灯:dēng"),
        correctAnswer = "师傅,刚,在,客厅,顶上,安,了,新,灯",
        audioToSpeak = "师傅刚在客厅顶上安了新灯。"
    ),

    Exercise(
        id = "u114_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s1_p1_m2_1", "爱护", "àihù", "menjaga baik-baik"),
            MatchPairItem("u114_s1_p1_m2_2", "安", "ān", "tenang / pasang"),
            MatchPairItem("u114_s1_p1_m2_3", "安心", "ānxīn", "lega / tenang hati"),
            MatchPairItem("u114_s1_p1_m2_4", "书籍", "shūjí", "buku-buku")
        )
    )
)

val bab114Stage1Part2Exercises = listOf(
    Exercise(
        id = "u114_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安慰",
        targetPinyin = "ānwèi",
        targetTranslation = "menghibur sahabat",
        correctAnswer = "menghibur sahabat",
        audioToSpeak = "安慰",
        pictureOptions = listOf(
            PictureOption("u114_s1_p2_o1_1", "menghibur sahabat", "", R.drawable.art_rel_care, true),
            PictureOption("u114_s1_p2_o1_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u114_s1_p2_o1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u114_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u114_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat aku sedih, kata-kata lembut sahabat selalu menghiburku.",
        targetHanzi = "我 难过 时 朋友 温暖 的 话 总是 安慰 我",
        targetPinyin = "Wǒ nánguò shí péngyou wēnnuǎn de huà zǒngshì ānwèi wǒ",
        wordChips = listOf("我:Wǒ", "难过:nánguò", "时:shí", "朋友:péngyou", "温暖:wēnnuǎn", "的:de", "话:huà", "总是:zǒngshì", "安慰:ānwèi", "我:wǒ"),
        correctAnswer = "我,难过,时,朋友,温暖,的,话,总是,安慰,我",
        audioToSpeak = "我难过时，朋友温暖的话总是安慰我。"
    ),

    Exercise(
        id = "u114_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s1_p2_m1_1", "安慰", "ānwèi", "menghibur"),
            MatchPairItem("u114_s1_p2_m1_2", "宝贝", "bǎobèi", "buah hati / pusaka"),
            MatchPairItem("u114_s1_p2_m1_3", "温暖", "wēnnuǎn", "hangat"),
            MatchPairItem("u114_s1_p2_m1_4", "珍贵", "zhēnguì", "sangat berharga")
        )
    ),

    Exercise(
        id = "u114_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghibur",
        sentenceWithBlank = "安慰 (________)",
        targetHanzi = "安慰",
        targetPinyin = "ānwèi",
        correctAnswer = "anwei",
        keyboardKeys = listOf("a", "n", "w", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "安慰"
    ),

    Exercise(
        id = "u114_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kecil yang lucu ini adalah buah hati seluruh keluarga.",
        targetHanzi = "这个 可爱 的 小 孩子 是 全家 的 宝贝",
        targetPinyin = "Zhège kě'ài de xiǎo háizi shì quánjiā de bǎobèi",
        wordChips = listOf("这个:Zhège", "可爱:kě'ài", "的:de", "小:xiǎo", "孩子:háizi", "是:shì", "全家:quánjiā", "的:de", "宝贝:bǎobèi"),
        correctAnswer = "这个,可爱,的,小,孩子,是,全家,的,宝贝",
        illustrationRes = 0,
        audioToSpeak = "这个可爱的小孩子是全家的宝贝。"
    ),

    Exercise(
        id = "u114_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 里 这 幅 古画 是 珍贵 的 宝贝",
        targetPinyin = "Bówùguǎn lǐ zhè fú gǔhuà shì zhēnguì de bǎobèi",
        targetTranslation = "Lukisan kuno di museum ini adalah harta pusaka yang tak ternilai.",
        correctAnswer = "Bówùguǎn lǐ zhè fú gǔhuà shì zhēnguì de bǎobèi\n博物馆 里 这 幅 古画 是 珍贵 的 宝贝",
        options = listOf(
            "Bówùguǎn lǐ zhè fú gǔhuà shì zhēnguì de bǎobèi\n博物馆 里 这 幅 古画 是 珍贵 的 宝贝",
            "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ\n明天 下午 大家 一起 去 超市 买 水果",
            "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě\n昨天 晚上 天气 寒冷 外面 下 了 雪"
        ),
        audioToSpeak = "博物馆里这幅古画是珍贵的宝贝。"
    ),

    Exercise(
        id = "u114_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝贝",
        targetPinyin = "bǎobèi",
        targetTranslation = "buah hati / tersayang",
        correctAnswer = "buah hati / tersayang",
        audioToSpeak = "宝贝",
        pictureOptions = listOf(
            PictureOption("u114_s1_p2_o7_1", "buah hati / tersayang", "", R.drawable.art_child_boy, true),
            PictureOption("u114_s1_p2_o7_2", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u114_s1_p2_o7_3", "roti pagi", "", R.drawable.art_food_bread, false),
            PictureOption("u114_s1_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u114_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harta / buah hati",
        sentenceWithBlank = "宝贝 (________)",
        targetHanzi = "宝贝",
        targetPinyin = "bǎobèi",
        correctAnswer = "baobei",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "宝贝"
    ),

    Exercise(
        id = "u114_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih menghibur para pemain agar tetap semangat menatap laga berikutnya.",
        targetHanzi = "教练 安慰 队员 们 继续 准备 下 一 场 比赛",
        targetPinyin = "Jiàoliàn ānwèi duìyuán men jìxù zhǔnbèi xià yì chǎng bǐsài",
        wordChips = listOf("教练:Jiàoliàn", "安慰:ānwèi", "队员:duìyuán", "们:men", "继续:jìxù", "准备:zhǔnbèi", "下:xià", "一:yì", "场:chǎng", "比赛:bǐsài"),
        correctAnswer = "教练,安慰,队员,们,继续,准备,下,一,场,比赛",
        audioToSpeak = "教练安慰队员们继续准备下一场比赛。"
    ),

    Exercise(
        id = "u114_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s1_p2_m2_1", "爱护", "àihù", "merawat baik"),
            MatchPairItem("u114_s1_p2_m2_2", "安", "ān", "tenang damai"),
            MatchPairItem("u114_s1_p2_m2_3", "安慰", "ānwèi", "menghibur"),
            MatchPairItem("u114_s1_p2_m2_4", "宝贝", "bǎobèi", "buah hati / harta")
        )
    )
)
