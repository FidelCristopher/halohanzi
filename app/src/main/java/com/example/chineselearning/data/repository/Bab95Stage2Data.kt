package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage2Part1Exercises = listOf(
    Exercise(
        id = "u95_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环保",
        targetPinyin = "huánbǎo",
        targetTranslation = "ramah lingkungan",
        correctAnswer = "ramah lingkungan",
        audioToSpeak = "环保",
        pictureOptions = listOf(
            PictureOption("u95_s2_p1_opt1_1", "ramah lingkungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u95_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u95_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u95_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menganjurkan membawa tas kain ramah lingkungan saat berbelanja untuk mengurangi plastik.",
        targetHanzi = "我们 提倡 购物 时 自带 环保 布袋 减少 塑料 。",
        targetPinyin = "Wǒmen tíchàng gòuwù shí zìdài huánbǎo bùdài jiǎnshǎo sùliào .",
        wordChips = listOf("我们:Wǒmen", "提倡:tíchàng", "购物:gòuwù", "时:shí", "自带:zìdài", "环保:huánbǎo", "布袋:bùdài", "减少:jiǎnshǎo", "塑料:sùliào", "。:."),
        correctAnswer = "我们,提倡,购物,时,自带,环保,布袋,减少,塑料,。",
        audioToSpeak = "我们提倡购物时自带环保布袋减少塑料。"
    ),

    Exercise(
        id = "u95_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s2_p1_m3_1", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u95_s2_p1_m3_2", "节约", "jiéyuē", "menghemat"),
            MatchPairItem("u95_s2_p1_m3_3", "回收", "huíshōu", "daur ulang"),
            MatchPairItem("u95_s2_p1_m3_4", "能源", "néngyuán", "energi")
        )
    ),

    Exercise(
        id = "u95_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah lingkungan",
        sentenceWithBlank = "环保 (________)",
        targetHanzi = "环保",
        targetPinyin = "huánbǎo",
        correctAnswer = "huanbao",
        keyboardKeys = listOf("h", "u", "a", "n", "b", "o", "e", "i", "g", "d", "s", "t"),
        audioToSpeak = "环保"
    ),

    Exercise(
        id = "u95_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika kita tidak menghemat air dan listrik, sumber daya bumi akan semakin menipis.",
        targetHanzi = "如果 不 节约 水电 ， 地球 资源 就 会 越来越 少 。",
        targetPinyin = "Rúguǒ bù jiéyuē shuǐdiàn , dìqiú zīyuán jiù huì yuèláiyuè shǎo .",
        wordChips = listOf("如果:Rúguǒ", "不:bù", "节约:jiéyuē", "水电:shuǐdiàn", "，:,", "地球:dìqiú", "资源:zīyuán", "就:jiù", "会:huì", "越来越:yuèláiyuè", "少:shǎo", "。:."),
        correctAnswer = "如果,不,节约,水电,，,地球,资源,就,会,越来越,少,。",
        illustrationRes = 0,
        audioToSpeak = "如果不节约水电，地球资源就会越来越少。"
    ),

    Exercise(
        id = "u95_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 呼吁 大家 实行 垃圾 分类 ， 践行 环保 生活 。",
        targetPinyin = "Xuéxiào hūyù dàjiā shíxíng lājī fēnlèi , jiànxíng huánbǎo shēnghuó .",
        targetTranslation = "Sekolah menyerukan semua orang memilah sampah dan menjalani gaya hidup ramah lingkungan.",
        correctAnswer = "Xuéxiào hūyù dàjiā shíxíng lājī fēnlèi , jiànxíng huánbǎo shēnghuó .\n学校 呼吁 大家 实行 垃圾 分类 ， 践行 环保 生活 。",
        options = listOf(
            "Xuéxiào hūyù dàjiā shíxíng lājī fēnlèi , jiànxíng huánbǎo shēnghuó .\n学校 呼吁 大家 实行 垃圾 分类 ， 践行 环保 生活 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "学校呼吁大家实行垃圾分类，践行环保生活。"
    ),

    Exercise(
        id = "u95_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节约",
        targetPinyin = "jiéyuē",
        targetTranslation = "menghemat",
        correctAnswer = "menghemat",
        audioToSpeak = "节约",
        pictureOptions = listOf(
            PictureOption("u95_s2_p1_opt7_1", "menghemat", "", R.drawable.art_yuan_currency, true),
            PictureOption("u95_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u95_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u95_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u95_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghemat",
        sentenceWithBlank = "节约 (________)",
        targetHanzi = "节约",
        targetPinyin = "jiéyuē",
        correctAnswer = "jieyue",
        keyboardKeys = listOf("j", "i", "e", "y", "u", "a", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "节约"
    ),

    Exercise(
        id = "u95_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghemat kertas dan mendaur ulang botol bekas membantu melestarikan hutan.",
        targetHanzi = "节约 用纸 和 回收 废品 有助于 保护 森林 。",
        targetPinyin = "Jiéyuē yòngzhǐ hé huíshōu fèipǐn yǒuzhùyú bǎohù sēnlín .",
        wordChips = listOf("节约:Jiéyuē", "用纸:yòngzhǐ", "和:hé", "回收:huíshōu", "废品:fèipǐn", "有助于:yǒuzhùyú", "保护:bǎohù", "森林:sēnlín", "。:."),
        correctAnswer = "节约,用纸,和,回收,废品,有助于,保护,森林,。",
        audioToSpeak = "节约用纸和回收废品有助于保护森林。"
    ),

    Exercise(
        id = "u95_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s2_p1_m10_1", "环保", "huánbǎo", "pelestarian lingkungan"),
            MatchPairItem("u95_s2_p1_m10_2", "节约", "jiéyuē", "berhemat sumber daya"),
            MatchPairItem("u95_s2_p1_m10_3", "塑料", "sùliào", "plastik"),
            MatchPairItem("u95_s2_p1_m10_4", "垃圾", "lājī", "sampah")
        )
    )
)

val bab95Stage2Part2Exercises = listOf(
    Exercise(
        id = "u95_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老虎",
        targetPinyin = "lǎohǔ",
        targetTranslation = "harimau",
        correctAnswer = "harimau",
        audioToSpeak = "老虎",
        pictureOptions = listOf(
            PictureOption("u95_s2_p2_opt1_1", "harimau", "", R.drawable.art_sport_running, true),
            PictureOption("u95_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u95_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u95_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u95_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harimau liar merupakan satwa dilindungi yang habitat hutannya harus dijaga.",
        targetHanzi = "野生 老虎 是 珍稀 保护 动物 ， 需要 守护 栖息地 。",
        targetPinyin = "Yěshēng lǎohǔ shì zhēnxī bǎohù dòngwù , xūyào shǒuhù qīxīdì .",
        wordChips = listOf("野生:Yěshēng", "老虎:lǎohǔ", "是:shì", "珍稀:zhēnxī", "保护:bǎohù", "动物:dòngwù", "，:,", "需要:xūyào", "守护:shǒuhù", "栖息地:qīxīdì", "。:."),
        correctAnswer = "野生,老虎,是,珍稀,保护,动物,，,需要,守护,栖息地,。",
        audioToSpeak = "野生老虎是珍稀保护动物，需要守护栖息地。"
    ),

    Exercise(
        id = "u95_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s2_p2_m3_1", "老虎", "lǎohǔ", "harimau"),
            MatchPairItem("u95_s2_p2_m3_2", "年龄", "niánlíng", "usia / umur"),
            MatchPairItem("u95_s2_p2_m3_3", "栖息地", "qīxīdì", "habitat"),
            MatchPairItem("u95_s2_p2_m3_4", "年轮", "niánlún", "lingkaran tahun pohon")
        )
    ),

    Exercise(
        id = "u95_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harimau",
        sentenceWithBlank = "老虎 (________)",
        targetHanzi = "老虎",
        targetPinyin = "lǎohǔ",
        correctAnswer = "laohu",
        keyboardKeys = listOf("l", "a", "o", "h", "u", "e", "i", "n", "g", "b", "d", "s"),
        audioToSpeak = "老虎"
    ),

    Exercise(
        id = "u95_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ilmuwan dapat memperkirakan usia pohon kuno itu dari lingkaran tahun batangnya.",
        targetHanzi = "科学家 通过 年轮 判断 这 棵 古树 的 年龄 。",
        targetPinyin = "Kēxuéjiā tōngguò niánlún pànduàn zhè kē gǔshù de niánlíng .",
        wordChips = listOf("科学家:Kēxuéjiā", "通过:tōngguò", "年轮:niánlún", "判断:pànduàn", "这:zhè", "棵:kē", "古树:gǔshù", "的:de", "年龄:niánlíng", "。:."),
        correctAnswer = "科学家,通过,年轮,判断,这,棵,古树,的,年龄,。",
        illustrationRes = 0,
        audioToSpeak = "科学家通过年轮判断这棵古树的年龄。"
    ),

    Exercise(
        id = "u95_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由于 森林 恢复 良好 ， 保护区 里 的 老虎 数量 增加 了 。",
        targetPinyin = "Yóuyú sēnlín huīfù liánghǎo , bǎohùqū lǐ de lǎohǔ shùliàng zēngjiā le .",
        targetTranslation = "Karena pemulihan hutan berjalan baik, populasi harimau di cagar alam meningkat.",
        correctAnswer = "Yóuyú sēnlín huīfù liánghǎo , bǎohùqū lǐ de lǎohǔ shùliàng zēngjiā le .\n由于 森林 恢复 良好 ， 保护区 里 的 老虎 数量 增加 了 。",
        options = listOf(
            "Yóuyú sēnlín huīfù liánghǎo , bǎohùqū lǐ de lǎohǔ shùliàng zēngjiā le .\n由于 森林 恢复 良好 ， 保护区 里 的 老虎 数量 增加 了 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "由于森林恢复良好，保护区里的老虎数量增加了。"
    ),

    Exercise(
        id = "u95_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年龄",
        targetPinyin = "niánlíng",
        targetTranslation = "usia / umur",
        correctAnswer = "usia / umur",
        audioToSpeak = "年龄",
        pictureOptions = listOf(
            PictureOption("u95_s2_p2_opt7_1", "usia / umur", "", R.drawable.art_calendar_clock, true),
            PictureOption("u95_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u95_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u95_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u95_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "usia / umur",
        sentenceWithBlank = "年龄 (________)",
        targetHanzi = "年龄",
        targetPinyin = "niánlíng",
        correctAnswer = "nianling",
        keyboardKeys = listOf("n", "i", "a", "l", "g", "e", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "年龄"
    ),

    Exercise(
        id = "u95_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penanaman pohon diikuti warga dari berbagai usia dengan penuh antusias.",
        targetHanzi = "不同 年龄 的 市民 都 积极 参加 植树 活动 。",
        targetPinyin = "Bùtóng niánlíng de shìmín dōu jījí cānjiā zhíshù huódòng .",
        wordChips = listOf("不同:Bùtóng", "年龄:niánlíng", "的:de", "市民:shìmín", "都:dōu", "积极:jījí", "参加:cānjiā", "植树:zhíshù", "活动:huódòng", "。:."),
        correctAnswer = "不同,年龄,的,市民,都,积极,参加,植树,活动,。",
        audioToSpeak = "不同年龄的市民都积极参加植树活动。"
    ),

    Exercise(
        id = "u95_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s2_p2_m10_1", "老虎", "lǎohǔ", "satwa harimau"),
            MatchPairItem("u95_s2_p2_m10_2", "年龄", "niánlíng", "umur"),
            MatchPairItem("u95_s2_p2_m10_3", "古树", "gǔshù", "pohon kuno"),
            MatchPairItem("u95_s2_p2_m10_4", "植树", "zhíshù", "menanam pohon")
        )
    )
)
