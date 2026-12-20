package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 72: Keuangan Pribadi, Bank & Anggaran - STAGE 4
// =========================================================================

val bab72Stage4Part1Exercises = listOf(
    Exercise(
        id = "u72_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零花钱",
        targetPinyin = "línghuāqián",
        targetTranslation = "uang saku",
        correctAnswer = "uang saku",
        audioToSpeak = "零花钱",
        pictureOptions = listOf(
            PictureOption("u72_s4_p1_opt1_1", "uang saku", "", R.drawable.art_yuan_currency, true),
            PictureOption("u72_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u72_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u72_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u72_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik menabung sebagian uang sakunya di celengan setiap minggu.",
        targetHanzi = "弟弟 每周 都 把 部分 零花钱 存 起来",
        targetPinyin = "Dìdi měizhōu dōu bǎ bùfen línghuāqián cún qǐlái",
        wordChips = listOf("弟弟:Dìdi", "每周:měizhōu", "都:dōu", "把:bǎ", "部分:bùfen", "零花钱:línghuāqián", "存:cún", "起来:qǐlái"),
        correctAnswer = "弟弟,每周,都,把,部分,零花钱,存,起来",
        audioToSpeak = "弟弟每周都把部分零花钱存起来。"
    ),

    Exercise(
        id = "u72_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s4_p1_m3_1", "零花钱", "línghuāqián", "uang saku"),
            MatchPairItem("u72_s4_p1_m3_2", "取得", "qǔdé", "meraih / memperoleh"),
            MatchPairItem("u72_s4_p1_m3_3", "存钱", "cúnqián", "menabung uang"),
            MatchPairItem("u72_s4_p1_m3_4", "进步", "jìnbù", "kemajuan")
        )
    ),

    Exercise(
        id = "u72_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang saku",
        sentenceWithBlank = "零花钱 (________)",
        targetHanzi = "零花钱",
        targetPinyin = "línghuāqián",
        correctAnswer = "linghuaqian",
        keyboardKeys = listOf("l", "i", "n", "g", "h", "u", "a", "q", "e", "o", "b", "d"),
        audioToSpeak = "零花钱"
    ),

    Exercise(
        id = "u72_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berkat kerja keras selama setahun dia meraih kemajuan sangat pesat.",
        targetHanzi = "经过 一年 努力 她 在 专业 上 取得 了 很大 进步",
        targetPinyin = "Jīngguò yìnián nǔlì tā zài zhuānyè shang qǔdé le hěndà jìnbù",
        wordChips = listOf("经过:Jīngguò", "一年:yìnián", "努力:nǔlì", "她:tā", "在:zài", "专业:zhuānyè", "上:shang", "取得:qǔdé", "了:le", "很大:hěndà", "进步:jìnbù"),
        correctAnswer = "经过,一年,努力,她,在,专业,上,取得,了,很大,进步",
        illustrationRes = 0,
        audioToSpeak = "经过一年努力，她在专业上取得了很大进步。"
    ),

    Exercise(
        id = "u72_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母 从小 教 孩子 合理 使用 零花钱 。",
        targetPinyin = "Fùmǔ cóngxiǎo jiāo háizi hélǐ shǐyòng línghuāqián .",
        targetTranslation = "Orang tua mengajar anak mengelola uang saku secara bijak sejak kecil.",
        correctAnswer = "Fùmǔ cóngxiǎo jiāo háizi hélǐ shǐyòng línghuāqián .\n父母 从小 教 孩子 合理 使用 零花钱 。",
        options = listOf(
            "Fùmǔ cóngxiǎo jiāo háizi hélǐ shǐyòng línghuāqián .\n父母 从小 教 孩子 合理 使用 零花钱 。",
            "Lǎoshī měitiān gǔlì xuésheng jiānchí yuèdú hǎo shūjí .\n老师 每天 鼓励 学生 坚持 阅读 好 书籍 。",
            "Yīshēng fǎnfù dīngzhǔ bìngrén ànshí xiūxi duō hēshuǐ .\n医生 反复 叮嘱 病人 按时 休息 多 喝水 。"
        ),
        audioToSpeak = "父母从小教孩子合理使用零花钱。"
    ),

    Exercise(
        id = "u72_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取得",
        targetPinyin = "qǔdé",
        targetTranslation = "meraih / memperoleh",
        correctAnswer = "meraih / memperoleh",
        audioToSpeak = "取得",
        pictureOptions = listOf(
            PictureOption("u72_s4_p1_opt7_1", "meraih / memperoleh", "", R.drawable.art_eval_trophy, true),
            PictureOption("u72_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u72_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u72_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u72_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih / memperoleh",
        sentenceWithBlank = "取得 (________)",
        targetHanzi = "取得",
        targetPinyin = "qǔdé",
        correctAnswer = "qude",
        keyboardKeys = listOf("q", "u", "d", "e", "a", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "取得"
    ),

    Exercise(
        id = "u72_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua belah pihak akhirnya meraih kesepakatan kerja sama yang memuaskan.",
        targetHanzi = "双方 最终 在 合作 方案 上 取得 了 共识",
        targetPinyin = "Shuāngfāng zuìzhōng zài hézuò fāng'àn shang qǔdé le gòngshí",
        wordChips = listOf("双方:Shuāngfāng", "最终:zuìzhōng", "在:zài", "合作:hézuò", "方案:fāng'àn", "上:shang", "取得:qǔdé", "了:le", "共识:gòngshí"),
        correctAnswer = "双方,最终,在,合作,方案,上,取得,了,共识",
        audioToSpeak = "双方最终在合作方案上取得了共识。"
    ),

    Exercise(
        id = "u72_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s4_p1_m10_1", "零花钱", "línghuāqián", "uang saku"),
            MatchPairItem("u72_s4_p1_m10_2", "取得", "qǔdé", "meraih / memperoleh"),
            MatchPairItem("u72_s4_p1_m10_3", "共识", "gòngshí", "kesepakatan"),
            MatchPairItem("u72_s4_p1_m10_4", "合理", "hélǐ", "bijak / wajar")
        )
    )
)

val bab72Stage4Part2Exercises = listOf(
    Exercise(
        id = "u72_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散步",
        targetPinyin = "sànbù",
        targetTranslation = "berjalan-jalan santai",
        correctAnswer = "berjalan-jalan santai",
        audioToSpeak = "散步",
        pictureOptions = listOf(
            PictureOption("u72_s4_p2_opt1_1", "berjalan-jalan santai", "", R.drawable.art_two_friends, true),
            PictureOption("u72_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u72_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u72_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u72_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah makan malam kakek dan nenek sering berjalan-jalan di taman.",
        targetHanzi = "晚饭 后 爷爷 奶奶 常常 去 公园 散步",
        targetPinyin = "Wǎnfàn hòu yéye nǎinai chángcháng qù gōngyuán sànbù",
        wordChips = listOf("晚饭:Wǎnfàn", "后:hòu", "爷爷:yéye", "奶奶:nǎinai", "常常:chángcháng", "去:qù", "公园:gōngyuán", "散步:sànbù"),
        correctAnswer = "晚饭,后,爷爷,奶奶,常常,去,公园,散步",
        audioToSpeak = "晚饭后爷爷奶奶常常去公园散步。"
    ),

    Exercise(
        id = "u72_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s4_p2_m3_1", "散步", "sànbù", "berjalan-jalan santai"),
            MatchPairItem("u72_s4_p2_m3_2", "扫码", "sǎomǎ", "memindai kode QR"),
            MatchPairItem("u72_s4_p2_m3_3", "公园", "gōngyuán", "taman"),
            MatchPairItem("u72_s4_p2_m3_4", "付款", "fùkuǎn", "melakukan pembayaran")
        )
    ),

    Exercise(
        id = "u72_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjalan-jalan santai",
        sentenceWithBlank = "散步 (________)",
        targetHanzi = "散步",
        targetPinyin = "sànbù",
        correctAnswer = "sanbu",
        keyboardKeys = listOf("s", "a", "n", "b", "u", "e", "i", "o", "d", "g", "h", "j"),
        audioToSpeak = "散步"
    ),

    Exercise(
        id = "u72_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di toko ini pelanggan bisa langsung memindai kode untuk membayar.",
        targetHanzi = "在 这家 店 顾客 可以 直接 扫码 付款",
        targetPinyin = "Zài zhèjiā diàn gùkè kěyǐ zhíjiē sǎomǎ fùkuǎn",
        wordChips = listOf("在:Zài", "这家:zhèjiā", "店:diàn", "顾客:gùkè", "可以:kěyǐ", "直接:zhíjiē", "扫码:sǎomǎ", "付款:fùkuǎn"),
        correctAnswer = "在,这家,店,顾客,可以,直接,扫码,付款",
        illustrationRes = 0,
        audioToSpeak = "在这家店顾客可以直接扫码付款。"
    ),

    Exercise(
        id = "u72_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 坐 地铁 只要 用 手机 扫码 就 行 。",
        targetPinyin = "Xiànzài zuò dìtiě zhǐyào yòng shǒujī sǎomǎ jiù xíng .",
        targetTranslation = "Naik kereta bawah tanah sekarang cukup memindai kode di ponsel.",
        correctAnswer = "Xiànzài zuò dìtiě zhǐyào yòng shǒujī sǎomǎ jiù xíng .\n现在 坐 地铁 只要 用 手机 扫码 就 行 。",
        options = listOf(
            "Xiànzài zuò dìtiě zhǐyào yòng shǒujī sǎomǎ jiù xíng .\n现在 坐 地铁 只要 用 手机 扫码 就 行 。",
            "Jīntiān qù jiāoyóu zhǐyào dàibǎ yǔsǎn yùfáng jiù xíng .\n今天 去 郊游 只要 带把 雨伞 预防 就 行 。",
            "Wǎnshang xiě rìjì zhǐyào jìxià zhǔyào shìqing jiù xíng .\n晚上 写 日记 只要 记下 主要 事情 就 行 。"
        ),
        audioToSpeak = "现在坐地铁只要用手机扫码就行。"
    ),

    Exercise(
        id = "u72_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扫码",
        targetPinyin = "sǎomǎ",
        targetTranslation = "memindai kode QR",
        correctAnswer = "memindai kode QR",
        audioToSpeak = "扫码",
        pictureOptions = listOf(
            PictureOption("u72_s4_p2_opt7_1", "memindai kode QR", "", R.drawable.art_shop_mall, true),
            PictureOption("u72_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u72_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u72_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u72_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindai kode QR",
        sentenceWithBlank = "扫码 (________)",
        targetHanzi = "扫码",
        targetPinyin = "sǎomǎ",
        correctAnswer = "saoma",
        keyboardKeys = listOf("s", "a", "o", "m", "e", "i", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "扫码"
    ),

    Exercise(
        id = "u72_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berjalan santai di tepi danau sore hari membuat pikiran rileks.",
        targetHanzi = "傍晚 在 湖边 散步 让 人 心情 很 放松",
        targetPinyin = "Bàngwǎn zài húbiān sànbù ràng rén xīnqíng hěn fàngsōng",
        wordChips = listOf("傍晚:Bàngwǎn", "在:zài", "湖边:húbiān", "散步:sànbù", "让:ràng", "人:rén", "心情:xīnqíng", "很:hěn", "放松:fàngsōng"),
        correctAnswer = "傍晚,在,湖边,散步,让,人,心情,很,放松",
        audioToSpeak = "傍晚在湖边散步让人心情很放松。"
    ),

    Exercise(
        id = "u72_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s4_p2_m10_1", "零花钱", "línghuāqián", "uang saku"),
            MatchPairItem("u72_s4_p2_m10_2", "取得", "qǔdé", "meraih"),
            MatchPairItem("u72_s4_p2_m10_3", "散步", "sànbù", "berjalan-jalan"),
            MatchPairItem("u72_s4_p2_m10_4", "扫码", "sǎomǎ", "memindai kode QR")
        )
    )
)
