package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage3Part1Exercises = listOf(
    Exercise(
        id = "u104_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肯定",
        targetPinyin = "kěndìng",
        targetTranslation = "pasti / menegaskan",
        correctAnswer = "pasti / menegaskan",
        audioToSpeak = "肯定",
        pictureOptions = listOf(
            PictureOption("u104_s3_p1_opt1_1", "pasti / menegaskan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u104_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u104_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u104_s3_p1_opt1_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u104_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan persiapan matang seperti ini, kamu pasti akan lulus ujian HSK 4 dengan nilai bagus.",
        targetHanzi = "准备 得 这么 充分 ， 你 肯定 能 顺利 通过 考试 。",
        targetPinyin = "Zhǔnbèi de zhème chōngfèn , nǐ kěndìng néng shùnlì tōngguò kǎoshì .",
        wordChips = listOf("准备:Zhǔnbèi", "得:de", "这么:zhème", "充分:chōngfèn", "，:,", "你:nǐ", "肯定:kěndìng", "能:néng", "顺利:shùnlì", "通过:tōngguò", "考试:kǎoshì", "。:."),
        correctAnswer = "准备,得,这么,充分,，,你,肯定,能,顺利,通过,考试,。",
        audioToSpeak = "准备得这么充分，你肯定能顺利通过考试。"
    ),

    Exercise(
        id = "u104_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s3_p1_m3_1", "肯定", "kěndìng", "pasti / yakin"),
            MatchPairItem("u104_s3_p1_m3_2", "恐怕", "kǒngpà", "khawatirnya / mungkin"),
            MatchPairItem("u104_s3_p1_m3_3", "未必", "wèibì", "belum tentu"),
            MatchPairItem("u104_s3_p1_m3_4", "大概", "dàgài", "barangkali / kira-kira")
        )
    ),

    Exercise(
        id = "u104_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti / menegaskan",
        sentenceWithBlank = "肯定 (________)",
        targetHanzi = "肯定",
        targetPinyin = "kěndìng",
        correctAnswer = "kending",
        keyboardKeys = listOf("k", "e", "n", "d", "i", "g", "a", "o", "u", "b", "h", "s"),
        audioToSpeak = "肯定"
    ),

    Exercise(
        id = "u104_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat awan gelap di langit, khawatirnya sore ini akan turun hujan deras.",
        targetHanzi = "天边 乌云 密布 ， 下午 恐怕 要 下 一 场 大雨 。",
        targetPinyin = "Tiānbiān wūyún mìbù , xiàwǔ kǒngpà yào xià yì chǎng dàyǔ .",
        wordChips = listOf("天边:Tiānbiān", "乌云:wūyún", "密布:mìbù", "，:,", "下午:xiàwǔ", "恐怕:kǒngpà", "要:yào", "下:xià", "一:yì", "场:chǎng", "大雨:dàyǔ", "。:."),
        correctAnswer = "天边,乌云,密布,，,下午,恐怕,要,下,一,场,大雨,。",
        illustrationRes = 0,
        audioToSpeak = "天边乌云密布，下午恐怕要下一场大雨。"
    ),

    Exercise(
        id = "u104_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "专家 充分 肯定 了 团队 在 科研 中 的 辛勤 努力 。",
        targetPinyin = "Zhuānjiā chōngfèn kěndìng le tuánduì zài kēyán zhōng de xīnqín nǔlì .",
        targetTranslation = "Para ahli memberikan pengakuan penuh atas kerja keras tim dalam riset ilmiah.",
        correctAnswer = "Zhuānjiā chōngfèn kěndìng le tuánduì zài kēyán zhōng de xīnqín nǔlì .\n专家 充分 肯定 了 团队 在 科研 中 的 辛勤 努力 。",
        options = listOf(
            "Zhuānjiā chōngfèn kěndìng le tuánduì zài kēyán zhōng de xīnqín nǔlì .\n专家 充分 肯定 了 团队 在 科研 中 的 辛勤 努力 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "专家充分肯定了团队在科研中的辛勤努力。"
    ),

    Exercise(
        id = "u104_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恐怕",
        targetPinyin = "kǒngpà",
        targetTranslation = "khawatirnya / barangkali",
        correctAnswer = "khawatirnya / barangkali",
        audioToSpeak = "恐怕",
        pictureOptions = listOf(
            PictureOption("u104_s3_p1_opt7_1", "khawatirnya / barangkali", "", R.drawable.art_log_question, true),
            PictureOption("u104_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u104_s3_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u104_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u104_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khawatirnya / barangkali",
        sentenceWithBlank = "恐怕 (________)",
        targetHanzi = "恐怕",
        targetPinyin = "kǒngpà",
        correctAnswer = "kongpa",
        keyboardKeys = listOf("k", "o", "n", "g", "p", "a", "e", "i", "u", "b", "d", "s"),
        audioToSpeak = "恐怕"
    ),

    Exercise(
        id = "u104_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu tinggal sepuluh menit, khawatirnya kita tidak sempat mampir ke toko buku.",
        targetHanzi = "时间 只 剩 十分钟 ， 恐怕 来不及 去 书店 了 。",
        targetPinyin = "Shíjiān zhǐ shèng shífēnzhōng , kǒngpà láibují qù shūdiàn le .",
        wordChips = listOf("时间:Shíjiān", "只:zhǐ", "剩:shèng", "十分钟:shífēnzhōng", "，:,", "恐怕:kǒngpà", "来不及:láibují", "去:qù", "书店:shūdiàn", "了:le", "。:."),
        correctAnswer = "时间,只,剩,十分钟,，,恐怕,来不及,去,书店,了,。",
        audioToSpeak = "时间只剩十分钟，恐怕来不及去书店了。"
    ),

    Exercise(
        id = "u104_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s3_p1_m10_1", "肯定", "kěndìng", "mengapresiasi / pasti"),
            MatchPairItem("u104_s3_p1_m10_2", "恐怕", "kǒngpà", "jangan-jangan"),
            MatchPairItem("u104_s3_p1_m10_3", "辛勤", "xīnqín", "tekun bekerja keras"),
            MatchPairItem("u104_s3_p1_m10_4", "顺利", "shùnlì", "berjalan mulus")
        )
    )
)

val bab104Stage3Part2Exercises = listOf(
    Exercise(
        id = "u104_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全",
        targetPinyin = "quán",
        targetTranslation = "seluruhnya / lengkap",
        correctAnswer = "seluruhnya / lengkap",
        audioToSpeak = "全",
        pictureOptions = listOf(
            PictureOption("u104_s3_p2_opt1_1", "seluruhnya / lengkap", "", R.drawable.art_edu_classroom, true),
            PictureOption("u104_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u104_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u104_s3_p2_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u104_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keberhasilan konser amal ini sepenuhnya berkat dukungan tulus seluruh sukarelawan.",
        targetHanzi = "音乐会 的 成功 全 靠 全体 志愿者 的 默默 付出 。",
        targetPinyin = "Yīnyuèhuì de chénggōng quán kào quántǐ zhìyuànzhě de mòmò fùchū .",
        wordChips = listOf("音乐会:Yīnyuèhuì", "的:de", "成功:chénggōng", "全:quán", "靠:kào", "全体:quántǐ", "志愿者:zhìyuànzhě", "的:de", "默默:mòmò", "付出:fùchū", "。:."),
        correctAnswer = "音乐会,的,成功,全,靠,全体,志愿者,的,默默,付出,。",
        audioToSpeak = "音乐会的成功全靠全体志愿者的默默付出。"
    ),

    Exercise(
        id = "u104_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s3_p2_m3_1", "全", "quán", "seluruhnya / total"),
            MatchPairItem("u104_s3_p2_m3_2", "确实", "quèshí", "memang / sungguh"),
            MatchPairItem("u104_s3_p2_m3_3", "果然", "guǒrán", "sesuai dugaan"),
            MatchPairItem("u104_s3_p2_m3_4", "总之", "zǒngzhī", "singkatnya")
        )
    ),

    Exercise(
        id = "u104_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seluruhnya / lengkap",
        sentenceWithBlank = "全 (________)",
        targetHanzi = "全",
        targetPinyin = "quán",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "e", "i", "o", "g", "b", "d", "h", "s"),
        audioToSpeak = "全"
    ),

    Exercise(
        id = "u104_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Metode belajar baru yang diperkenalkan guru itu memang sangat membantu meningkatkan hafalan.",
        targetHanzi = "老师 推荐 的 学习 方法 确实 非常 实用 有效 。",
        targetPinyin = "Lǎoshī tuījiàn de xuéxí fāngfǎ quèshí fēicháng shíyòng yǒuxiào .",
        wordChips = listOf("老师:Lǎoshī", "推荐:tuījiàn", "的:de", "学习:xuéxí", "方法:fāngfǎ", "确实:quèshí", "非常:fēicháng", "实用:shíyòng", "有效:yǒuxiào", "。:."),
        correctAnswer = "老师,推荐,的,学习,方法,确实,非常,实用,有效,。",
        illustrationRes = 0,
        audioToSpeak = "老师推荐的学习方法确实非常实用有效。"
    ),

    Exercise(
        id = "u104_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 词典 收录 的 例句 非常 全 ， 查 起来 很 方便 。",
        targetPinyin = "Zhè běn cídiǎn shōulù de lìjù fēicháng quán , chá qǐlái hěn fāngbiàn .",
        targetTranslation = "Contoh kalimat dalam kamus ini sangat lengkap sehingga praktis sekali untuk dicari.",
        correctAnswer = "Zhè běn cídiǎn shōulù de lìjù fēicháng quán , chá qǐlái hěn fāngbiàn .\n这 本 词典 收录 的 例句 非常 全 ， 查 起来 很 方便 。",
        options = listOf(
            "Zhè běn cídiǎn shōulù de lìjù fēicháng quán , chá qǐlái hěn fāngbiàn .\n这 本 词典 收录 的 例句 非常 全 ， 查 起来 很 方便 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "这本词典收录的例句非常全，查起来很方便。"
    ),

    Exercise(
        id = "u104_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确实",
        targetPinyin = "quèshí",
        targetTranslation = "memang / sungguh",
        correctAnswer = "memang / sungguh",
        audioToSpeak = "确实",
        pictureOptions = listOf(
            PictureOption("u104_s3_p2_opt7_1", "memang / sungguh", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u104_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u104_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u104_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u104_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memang / sungguh",
        sentenceWithBlank = "确实 (________)",
        targetHanzi = "确实",
        targetPinyin = "quèshí",
        correctAnswer = "queshi",
        keyboardKeys = listOf("q", "u", "e", "s", "h", "i", "a", "o", "n", "g", "b", "d"),
        audioToSpeak = "确实"
    ),

    Exercise(
        id = "u104_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah mencobanya sendiri, restoran masakan tradisional ini memang luar biasa lezat.",
        targetHanzi = "亲自 品尝 过后 ， 这家 老字号 的 菜品 确实 名不虚传 。",
        targetPinyin = "Qīnzì pǐncháng guòhòu , zhèjiā lǎozìhào de càipǐn quèshí míngbùxūchuán .",
        wordChips = listOf("亲自:Qīnzì", "品尝:pǐncháng", "过后:guòhòu", "，:,", "这家:zhèjiā", "老字号:lǎozìhào", "的:de", "菜品:càipǐn", "确实:quèshí", "名不虚传:míngbùxūchuán", "。:."),
        correctAnswer = "亲自,品尝,过后,，,这家,老字号,的,菜品,确实,名不虚传,。",
        audioToSpeak = "亲自品尝过后，这家老字号的菜品确实名不虚传。"
    ),

    Exercise(
        id = "u104_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s3_p2_m10_1", "全", "quán", "sepenuhnya / komplit"),
            MatchPairItem("u104_s3_p2_m10_2", "确实", "quèshí", "benar-benar"),
            MatchPairItem("u104_s3_p2_m10_3", "例句", "lìjù", "contoh kalimat"),
            MatchPairItem("u104_s3_p2_m10_4", "推荐", "tuījiàn", "merekomendasikan")
        )
    )
)
