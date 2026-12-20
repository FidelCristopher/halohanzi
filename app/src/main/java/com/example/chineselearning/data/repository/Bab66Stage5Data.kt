package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 66: Rekrutmen, Wawancara & Awal Karier - STAGE 5
// =========================================================================

val bab66Stage5Part1Exercises = listOf(
    Exercise(
        id = "u66_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着火",
        targetPinyin = "zháohuǒ",
        targetTranslation = "terbakar / kebakaran",
        correctAnswer = "terbakar / kebakaran",
        audioToSpeak = "着火",
        pictureOptions = listOf(
            PictureOption("u66_s5_p1_opt1_1", "terbakar / kebakaran", "", R.drawable.art_weather_hot, true),
            PictureOption("u66_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u66_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u66_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u66_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pabrik harus memperhatikan keselamatan agar tidak terjadi kebakaran.",
        targetHanzi = "工厂 里 要 注意 安全 防止 发生 着火",
        targetPinyin = "Gōngchǎng li yào zhùyì ānquán fángzhǐ fāshēng zháohuǒ",
        wordChips = listOf("工厂:Gōngchǎng", "里:li", "要:yào", "注意:zhùyì", "安全:ānquán", "防止:fángzhǐ", "发生:fāshēng", "着火:zháohuǒ"),
        correctAnswer = "工厂,里,要,注意,安全,防止,发生,着火",
        audioToSpeak = "工厂里要注意安全，防止发生着火。"
    ),

    Exercise(
        id = "u66_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s5_p1_m3_1", "着火", "zháohuǒ", "terbakar / kebakaran"),
            MatchPairItem("u66_s5_p1_m3_2", "支付", "zhīfù", "membayar"),
            MatchPairItem("u66_s5_p1_m3_3", "安全", "ānquán", "keselamatan"),
            MatchPairItem("u66_s5_p1_m3_4", "手机", "shǒujī", "ponsel")
        )
    ),

    Exercise(
        id = "u66_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbakar / kebakaran",
        sentenceWithBlank = "着火 (________)",
        targetHanzi = "着火",
        targetPinyin = "zháohuǒ",
        correctAnswer = "zhaohuo",
        keyboardKeys = listOf("z", "h", "a", "o", "u", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "着火"
    ),

    Exercise(
        id = "u66_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang pelanggan dapat membayar dengan sangat praktis memakai ponsel.",
        targetHanzi = "现在 顾客 可以 用 手机 方便 地 支付 费用",
        targetPinyin = "Xiànzài gùkè kěyǐ yòng shǒujī fāngbiàn de zhīfù fèiyòng",
        wordChips = listOf("现在:Xiànzài", "顾客:gùkè", "可以:kěyǐ", "用:yòng", "手机:shǒujī", "方便:fāngbiàn", "地:de", "支付:zhīfù", "费用:fèiyòng"),
        correctAnswer = "现在,顾客,可以,用,手机,方便,地,支付,费用",
        illustrationRes = 0,
        audioToSpeak = "现在顾客可以用手机方便地支付费用。"
    ),

    Exercise(
        id = "u66_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 这家 商店 支持 用 银行卡 支付 吗 ？",
        targetPinyin = "Qǐngwèn zhèjiā shāngdiàn zhīchí yòng yínhángkǎ zhīfù ma ?",
        targetTranslation = "Apakah toko ini mendukung pembayaran melalui kartu bank?",
        correctAnswer = "Qǐngwèn zhèjiā shāngdiàn zhīchí yòng yínhángkǎ zhīfù ma ?\n请问 这家 商店 支持 用 银行卡 支付 吗 ？",
        options = listOf(
            "Qǐngwèn zhèjiā shāngdiàn zhīchí yòng yínhángkǎ zhīfù ma ?\n请问 这家 商店 支持 用 银行卡 支付 吗 ？",
            "Qǐngwèn zhètàng lièchē jīngguò qiánmiàn huǒchēzhàn tíngchē ma ?\n请问 这趟 列车 经过 前面 火车站 停车 吗 ？",
            "Qǐngwèn zhèběn cídiǎn shìhé chūjí xuéxízhě yuèdú ma ?\n请问 这本 词典 适合 初级 学习者 阅读 吗 ？"
        ),
        audioToSpeak = "请问这家商店支持用银行卡支付吗？"
    ),

    Exercise(
        id = "u66_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支付",
        targetPinyin = "zhīfù",
        targetTranslation = "membayar",
        correctAnswer = "membayar",
        audioToSpeak = "支付",
        pictureOptions = listOf(
            PictureOption("u66_s5_p1_opt7_1", "membayar", "", R.drawable.art_yuan_currency, true),
            PictureOption("u66_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u66_s5_p1_opt7_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u66_s5_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u66_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membayar",
        sentenceWithBlank = "支付 (________)",
        targetHanzi = "支付",
        targetPinyin = "zhīfù",
        correctAnswer = "zhifu",
        keyboardKeys = listOf("z", "h", "i", "f", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "支付"
    ),

    Exercise(
        id = "u66_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika gudang terbakar segera hubungi nomor pemadam kebakaran.",
        targetHanzi = "如果 发现 仓库 着火 要 立刻 拨打 火警",
        targetPinyin = "Rúguǒ fāxiàn cāngkù zháohuǒ yào lìkè bōdǎ huǒjǐng",
        wordChips = listOf("如果:Rúguǒ", "发现:fāxiàn", "仓库:cāngkù", "着火:zháohuǒ", "要:yào", "立刻:lìkè", "拨打:bōdǎ", "火警:huǒjǐng"),
        correctAnswer = "如果,发现,仓库,着火,要,立刻,拨打,火警",
        audioToSpeak = "如果发现仓库着火，要立刻拨打火警。"
    ),

    Exercise(
        id = "u66_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s5_p1_m10_1", "着火", "zháohuǒ", "terbakar / kebakaran"),
            MatchPairItem("u66_s5_p1_m10_2", "支付", "zhīfù", "membayar"),
            MatchPairItem("u66_s5_p1_m10_3", "费用", "fèiyòng", "biaya"),
            MatchPairItem("u66_s5_p1_m10_4", "立刻", "lìkè", "segera")
        )
    )
)

val bab66Stage5Part2Exercises = listOf(
    Exercise(
        id = "u66_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职业",
        targetPinyin = "zhíyè",
        targetTranslation = "profesi / pekerjaan",
        correctAnswer = "profesi / pekerjaan",
        audioToSpeak = "职业",
        pictureOptions = listOf(
            PictureOption("u66_s5_p2_opt1_1", "profesi / pekerjaan", "", R.drawable.art_person_dokter, true),
            PictureOption("u66_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u66_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u66_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u66_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjadi guru adalah profesi mulia yang sangat dihormati.",
        targetHanzi = "教师 是 一项 非常 受人 尊敬 的 职业",
        targetPinyin = "Jiàoshī shì yíxiàng fēicháng shòurén zūnjìng de zhíyè",
        wordChips = listOf("教师:Jiàoshī", "是:shì", "一项:yíxiàng", "非常:fēicháng", "受人:shòurén", "尊敬:zūnjìng", "的:de", "职业:zhíyè"),
        correctAnswer = "教师,是,一项,非常,受人,尊敬,的,职业",
        audioToSpeak = "教师是一项非常受人尊敬的职业。"
    ),

    Exercise(
        id = "u66_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s5_p2_m3_1", "职业", "zhíyè", "profesi / pekerjaan"),
            MatchPairItem("u66_s5_p2_m3_2", "祝贺", "zhùhè", "mengucapkan selamat"),
            MatchPairItem("u66_s5_p2_m3_3", "尊敬", "zūnjìng", "menghormati"),
            MatchPairItem("u66_s5_p2_m3_4", "录取", "lùqǔ", "diterima / lolos seleksi")
        )
    ),

    Exercise(
        id = "u66_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "profesi / pekerjaan",
        sentenceWithBlank = "职业 (________)",
        targetHanzi = "职业",
        targetPinyin = "zhíyè",
        correctAnswer = "zhiye",
        keyboardKeys = listOf("z", "h", "i", "y", "e", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "职业"
    ),

    Exercise(
        id = "u66_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat kepadamu telah diterima oleh perusahaan impian tersebut.",
        targetHanzi = "热烈 祝贺 你 被 那家 理想 的 公司 录取",
        targetPinyin = "Rèliè zhùhè nǐ bèi nàjiā lǐxiǎng de gōngsī lùqǔ",
        wordChips = listOf("热烈:Rèliè", "祝贺:zhùhè", "你:nǐ", "被:bèi", "那家:nàjiā", "理想:lǐxiǎng", "的:de", "公司:gōngsī", "录取:lùqǔ"),
        correctAnswer = "热烈,祝贺,你,被,那家,理想,的,公司,录取",
        illustrationRes = 0,
        audioToSpeak = "热烈祝贺你被那家理想的公司录取。"
    ),

    Exercise(
        id = "u66_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友们 送来 鲜花 祝贺 他 找到 新 工作 。",
        targetPinyin = "Péngyoumen sònglái xiānhuā zhùhè tā zhǎodào xīn gōngzuò .",
        targetTranslation = "Teman-teman mengirim bunga untuk mengucapkan selamat atas jabatan barunya.",
        correctAnswer = "Péngyoumen sònglái xiānhuā zhùhè tā zhǎodào xīn gōngzuò .\n朋友们 送来 鲜花 祝贺 他 找到 新 工作 。",
        options = listOf(
            "Péngyoumen sònglái xiānhuā zhùhè tā zhǎodào xīn gōngzuò .\n朋友们 送来 鲜花 祝贺 他 找到 新 工作 。",
            "Tóngxuémen dàilái cídiǎn bāngzhù tā fùxí xīn cíyǔ .\n同学们 带来 词典 帮助 他 复习 新 词语 。",
            "Jiārénmen zuòhǎo wǎnfàn děngdài tā huídào lǎo fángzi .\n家人们 做好 晚饭 等待 他 回到 老 房子 。"
        ),
        audioToSpeak = "朋友们送来鲜花祝贺他找到新工作。"
    ),

    Exercise(
        id = "u66_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝贺",
        targetPinyin = "zhùhè",
        targetTranslation = "mengucapkan selamat",
        correctAnswer = "mengucapkan selamat",
        audioToSpeak = "祝贺",
        pictureOptions = listOf(
            PictureOption("u66_s5_p2_opt7_1", "mengucapkan selamat", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u66_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u66_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u66_s5_p2_opt7_4", "pasangan", "", R.drawable.art_rel_couple, false)
        )
    ),

    Exercise(
        id = "u66_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengucapkan selamat",
        sentenceWithBlank = "祝贺 (________)",
        targetHanzi = "祝贺",
        targetPinyin = "zhùhè",
        correctAnswer = "zhuhe",
        keyboardKeys = listOf("z", "h", "u", "e", "a", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "祝贺"
    ),

    Exercise(
        id = "u66_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum lulus sebaiknya merencanakan arah perkembangan karier sejak dini.",
        targetHanzi = "毕业 前 应该 提前 做好 职业 发展 规划",
        targetPinyin = "Bìyè qián yīnggāi tíqián zuòhǎo zhíyè fāzhǎn guīhuà",
        wordChips = listOf("毕业:Bìyè", "前:qián", "应该:yīnggāi", "提前:tíqián", "做好:zuòhǎo", "职业:zhíyè", "发展:fāzhǎn", "规划:guīhuà"),
        correctAnswer = "毕业,前,应该,提前,做好,职业,发展,规划",
        audioToSpeak = "毕业前应该提前做好职业发展规划。"
    ),

    Exercise(
        id = "u66_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s5_p2_m10_1", "着火", "zháohuǒ", "terbakar"),
            MatchPairItem("u66_s5_p2_m10_2", "支付", "zhīfù", "membayar"),
            MatchPairItem("u66_s5_p2_m10_3", "职业", "zhíyè", "profesi / pekerjaan"),
            MatchPairItem("u66_s5_p2_m10_4", "祝贺", "zhùhè", "mengucapkan selamat")
        )
    )
)
