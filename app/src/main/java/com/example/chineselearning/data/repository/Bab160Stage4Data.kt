package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage4Part1Exercises = listOf(
    Exercise(
        id = "u160_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推广",
        targetPinyin = "tuīguǎng",
        targetTranslation = "memopulerkan / promosi",
        correctAnswer = "memopulerkan / promosi",
        audioToSpeak = "推广",
        pictureOptions = listOf(
            PictureOption("u160_s4_p1_opt1_1", "memopulerkan / promosi", "", R.drawable.art_digi_internet, true),
            PictureOption("u160_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u160_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u160_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u160_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推荐",
        targetPinyin = "tuījiàn",
        targetTranslation = "merekomendasikan",
        correctAnswer = "merekomendasikan",
        audioToSpeak = "推荐",
        pictureOptions = listOf(
            PictureOption("u160_s4_p1_opt2_1", "merekomendasikan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u160_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u160_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u160_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u160_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s4_p1_m3_1", "推广", "tuīguǎng", "memopulerkan / promosi"),
            MatchPairItem("u160_s4_p1_m3_2", "推荐", "tuījiàn", "merekomendasikan"),
            MatchPairItem("u160_s4_p1_m3_3", "销量", "xiāoliàng", "volume penjualan"),
            MatchPairItem("u160_s4_p1_m3_4", "销售", "xiāoshòu", "pemasaran / menjual")
        )
    ),

    Exercise(
        id = "u160_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memopulerkan / promosi",
        sentenceWithBlank = "推广 (________)",
        targetHanzi = "推广",
        targetPinyin = "tuīguǎng",
        correctAnswer = "tuiguang",
        keyboardKeys = listOf("t", "u", "i", "g", "a", "n", "j", "e", "x", "o", "l", "s"),
        audioToSpeak = "推广"
    ),

    Exercise(
        id = "u160_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekomendasikan",
        sentenceWithBlank = "推荐 (________)",
        targetHanzi = "推荐",
        targetPinyin = "tuījiàn",
        correctAnswer = "tuijian",
        keyboardKeys = listOf("t", "u", "i", "j", "a", "n", "g", "e", "x", "o", "l", "s"),
        audioToSpeak = "推荐"
    ),

    Exercise(
        id = "u160_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 节能 环保 技术 值得 在 全 国 推广 。",
        targetPinyin = "Zhè xiàng jiénéng huánbǎo jìshù zhídé zài quán guó tuīguǎng .",
        targetTranslation = "Teknologi hemat energi ramah lingkungan ini layak disebarluaskan ke seluruh negeri.",
        correctAnswer = "Zhè xiàng jiénéng huánbǎo jìshù zhídé zài quán guó tuīguǎng .\n这 项 节能 环保 技术 值得 在 全 国 推广 。",
        options = listOf(
            "Zhè xiàng jiénéng huánbǎo jìshù zhídé zài quán guó tuīguǎng .\n这 项 节能 环保 技术 值得 在 全 国 推广 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "这项节能环保技术值得在全国推广。"
    ),

    Exercise(
        id = "u160_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "朋友 向 我 推荐 了 一 本 非常 实用 的 商务 书籍 。",
        targetPinyin = "Péngyou xiàng wǒ tuījiàn le yì běn fēicháng shíyòng de shāngwù shūjí .",
        targetTranslation = "Teman merekomendasikan sebuah buku bisnis yang sangat praktis kepada saya.",
        correctAnswer = "Péngyou xiàng wǒ tuījiàn le yì běn fēicháng shíyòng de shāngwù shūjí .\n朋友 向 我 推荐 了 一 本 非常 实用 的 商务 书籍 。",
        options = listOf(
            "Péngyou xiàng wǒ tuījiàn le yì běn fēicháng shíyòng de shāngwù shūjí .\n朋友 向 我 推荐 了 一 本 非常 实用 的 商务 书籍 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "朋友向我推荐了一本非常实用的商务书籍。"
    ),

    Exercise(
        id = "u160_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bolehkah Anda merekomendasikan beberapa hidangan khas di restoran ini?",
        targetHanzi = "请问 您 能 推荐 几 道 招牌菜 吗 ？",
        targetPinyin = "Qǐngwèn nín néng tuījiàn jǐ dào zhāopáicài ma ?",
        wordChips = listOf("请问:Qǐngwèn", "您:nín", "能:néng", "推荐:tuījiàn", "几:jǐ", "道:dào", "招牌菜:zhāopáicài", "吗:ma", "？:?"),
        correctAnswer = "请问,您,能,推荐,几,道,招牌菜,吗,？",
        illustrationRes = 0,
        audioToSpeak = "请问您能推荐几道招牌菜吗？"
    ),

    Exercise(
        id = "u160_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim pemasaran sedang merancang rencana promosi produk baru bulan depan.",
        targetHanzi = "市场 部 正在 策划 新品 推广 方案 。",
        targetPinyin = "Shìchǎng bù zhèngzài cèhuà xīnpǐn tuīguǎng fāng'àn .",
        wordChips = listOf("市场:Shìchǎng", "部:bù", "正在:zhèngzài", "策划:cèhuà", "新品:xīnpǐn", "推广:tuīguǎng", "方案:fāng'àn", "。:."),
        correctAnswer = "市场,部,正在,策划,新品,推广,方案,。",
        audioToSpeak = "市场部正在策划新品推广方案。"
    ),

    Exercise(
        id = "u160_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya dengan tulus merekomendasikan kursus bahasa Mandarin interaktif ini.",
        targetHanzi = "我 真诚 推荐 这 门 互动 汉语 课程 。",
        targetPinyin = "Wǒ zhēnchéng tuījiàn zhè mén hùdòng Hànyǔ kèchéng .",
        wordChips = listOf("我:Wǒ", "真诚:zhēnchéng", "推荐:tuījiàn", "这:zhè", "门:mén", "互动:hùdòng", "汉语:Hànyǔ", "课程:kèchéng", "。:."),
        correctAnswer = "我,真诚,推荐,这,门,互动,汉语,课程,。",
        audioToSpeak = "我真诚推荐这门互动汉语课程。"
    )
)

val bab160Stage4Part2Exercises = listOf(
    Exercise(
        id = "u160_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "销量",
        targetPinyin = "xiāoliàng",
        targetTranslation = "volume penjualan",
        correctAnswer = "volume penjualan",
        audioToSpeak = "销量",
        pictureOptions = listOf(
            PictureOption("u160_s4_p2_opt1_1", "volume penjualan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u160_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u160_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u160_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u160_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "销售",
        targetPinyin = "xiāoshòu",
        targetTranslation = "pemasaran / menjual",
        correctAnswer = "pemasaran / menjual",
        audioToSpeak = "销售",
        pictureOptions = listOf(
            PictureOption("u160_s4_p2_opt2_1", "pemasaran / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u160_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u160_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u160_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u160_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s4_p2_m3_1", "销量", "xiāoliàng", "volume penjualan"),
            MatchPairItem("u160_s4_p2_m3_2", "销售", "xiāoshòu", "pemasaran / menjual"),
            MatchPairItem("u160_s4_p2_m3_3", "推广", "tuīguǎng", "memopulerkan / promosi"),
            MatchPairItem("u160_s4_p2_m3_4", "推荐", "tuījiàn", "merekomendasikan")
        )
    ),

    Exercise(
        id = "u160_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "volume penjualan",
        sentenceWithBlank = "销量 (________)",
        targetHanzi = "销量",
        targetPinyin = "xiāoliàng",
        correctAnswer = "xiaoliang",
        keyboardKeys = listOf("x", "i", "a", "o", "l", "n", "g", "s", "h", "u", "t", "j"),
        audioToSpeak = "销量"
    ),

    Exercise(
        id = "u160_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemasaran / menjual",
        sentenceWithBlank = "销售 (________)",
        targetHanzi = "销售",
        targetPinyin = "xiāoshòu",
        correctAnswer = "xiaoshou",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "u", "l", "n", "g", "t", "j"),
        audioToSpeak = "销售"
    ),

    Exercise(
        id = "u160_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "凭借 出色 的 口碑 ， 这 款 手机 销量 稳居 第一 。",
        targetPinyin = "Píngjiè chūsè de kǒubēi , zhè kuǎn shǒujī xiāoliàng wěnjū dìyī .",
        targetTranslation = "Berkat reputasi yang luar biasa, volume penjualan ponsel ini kokoh di peringkat pertama.",
        correctAnswer = "Píngjiè chūsè de kǒubēi , zhè kuǎn shǒujī xiāoliàng wěnjū dìyī .\n凭借 出色 的 口碑 ， 这 款 手机 销量 稳居 第一 。",
        options = listOf(
            "Píngjiè chūsè de kǒubēi , zhè kuǎn shǒujī xiāoliàng wěnjū dìyī .\n凭借 出色 的 口碑 ， 这 款 手机 销量 稳居 第一 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "凭借出色的口碑，这款手机销量稳居第一。"
    ),

    Exercise(
        id = "u160_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "销售 团队 本 季度 提前 完成 了 全年 目标 。",
        targetPinyin = "Xiāoshòu tuánduì běn jìdù tíqián wánchéng le quánnián mùbiāo .",
        targetTranslation = "Tim penjualan pada triwulan ini menuntaskan target setahun lebih awal.",
        correctAnswer = "Xiāoshòu tuánduì běn jìdù tíqián wánchéng le quánnián mùbiāo .\n销售 团队 本 季度 提前 完成 了 全年 目标 。",
        options = listOf(
            "Xiāoshòu tuánduì běn jìdù tíqián wánchéng le quánnián mùbiāo .\n销售 团队 本 季度 提前 完成 了 全年 目标 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "销售团队本季度提前完成了全年目标。"
    ),

    Exercise(
        id = "u160_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Volume penjualan buku anak-anak terus tumbuh stabil setiap tahun.",
        targetHanzi = "儿童 图书 的 销量 每年 都 稳步 增长 。",
        targetPinyin = "Értóng túshū de xiāoliàng měinián dōu wěnbù zēngzhǎng .",
        wordChips = listOf("儿童:Értóng", "图书:túshū", "的:de", "销量:xiāoliàng", "每年:měinián", "都:dōu", "稳步:wěnbù", "增长:zēngzhǎng", "。:."),
        correctAnswer = "儿童,图书,的,销量,每年,都,稳步,增长,。",
        illustrationRes = 0,
        audioToSpeak = "儿童图书的销量每年都稳步增长。"
    ),

    Exercise(
        id = "u160_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kampanye promosi daring berhasil mendorong lonjakan volume penjualan bulan ini.",
        targetHanzi = "线上 推广 带动 了 本 月 产品 销量 。",
        targetPinyin = "Xiànshàng tuīguǎng dàidòng le běn yuè chǎnpǐn xiāoliàng .",
        wordChips = listOf("线上:Xiànshàng", "推广:tuīguǎng", "带动:dàidòng", "了:le", "本:běn", "月:yuè", "产品:chǎnpǐn", "销量:xiāoliàng", "。:."),
        correctAnswer = "线上,推广,带动,了,本,月,产品,销量,。",
        audioToSpeak = "线上推广带动了本月产品销量。"
    ),

    Exercise(
        id = "u160_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia memiliki pengalaman luas dalam pemasaran internasional dan negosiasi.",
        targetHanzi = "她 拥有 丰富 的 国际 销售 经验 。",
        targetPinyin = "Tā yōngyǒu fēngfù de guójì xiāoshòu jīngyàn .",
        wordChips = listOf("她:Tā", "拥有:yōngyǒu", "丰富:fēngfù", "的:de", "国际:guójì", "销售:xiāoshòu", "经验:jīngyàn", "。:."),
        correctAnswer = "她,拥有,丰富,的,国际,销售,经验,。",
        audioToSpeak = "她拥有丰富的国际销售经验。"
    )
)
