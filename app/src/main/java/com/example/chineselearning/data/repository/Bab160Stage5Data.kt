package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage5Part1Exercises = listOf(
    Exercise(
        id = "u160_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜市",
        targetPinyin = "yèshì",
        targetTranslation = "pasar malam",
        correctAnswer = "pasar malam",
        audioToSpeak = "夜市",
        pictureOptions = listOf(
            PictureOption("u160_s5_p1_opt1_1", "pasar malam", "", R.drawable.art_food_restaurant, true),
            PictureOption("u160_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u160_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u160_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u160_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引进",
        targetPinyin = "yǐnjìn",
        targetTranslation = "mendatangkan / memperkenalkan",
        correctAnswer = "mendatangkan / memperkenalkan",
        audioToSpeak = "引进",
        pictureOptions = listOf(
            PictureOption("u160_s5_p1_opt2_1", "mendatangkan / memperkenalkan", "", R.drawable.art_pos_in, true),
            PictureOption("u160_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u160_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u160_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u160_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s5_p1_m3_1", "夜市", "yèshì", "pasar malam"),
            MatchPairItem("u160_s5_p1_m3_2", "引进", "yǐnjìn", "mendatangkan / memperkenalkan"),
            MatchPairItem("u160_s5_p1_m3_3", "营业", "yíngyè", "beroperasi / buka usaha"),
            MatchPairItem("u160_s5_p1_m3_4", "增进", "zēngjìn", "meningkatkan / mempererat")
        )
    ),

    Exercise(
        id = "u160_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasar malam",
        sentenceWithBlank = "夜市 (________)",
        targetHanzi = "夜市",
        targetPinyin = "yèshì",
        correctAnswer = "yeshi",
        keyboardKeys = listOf("y", "e", "s", "h", "i", "n", "j", "g", "z", "a", "o", "u"),
        audioToSpeak = "夜市"
    ),

    Exercise(
        id = "u160_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendatangkan / memperkenalkan",
        sentenceWithBlank = "引进 (________)",
        targetHanzi = "引进",
        targetPinyin = "yǐnjìn",
        correctAnswer = "yinjin",
        keyboardKeys = listOf("y", "i", "n", "j", "e", "s", "h", "g", "z", "a", "o", "u"),
        audioToSpeak = "引进"
    ),

    Exercise(
        id = "u160_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 时分 ， 这 条 特色 夜市 热闹 非凡 ， 美食 飘香 。",
        targetPinyin = "Bàngwǎn shífēn , zhè tiáo tèsè yèshì rènao fēifán , měishí piāoxiāng .",
        targetTranslation = "Menjelang petang, pasar malam khas ini luar biasa ramai dan harum oleh aneka kuliner.",
        correctAnswer = "Bàngwǎn shífēn , zhè tiáo tèsè yèshì rènao fēifán , měishí piāoxiāng .\n傍晚 时分 ， 这 条 特色 夜市 热闹 非凡 ， 美食 飘香 。",
        options = listOf(
            "Bàngwǎn shífēn , zhè tiáo tèsè yèshì rènao fēifán , měishí piāoxiāng .\n傍晚 时分 ， 这 条 特色 夜市 热闹 非凡 ， 美食 飘香 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "傍晚时分，这条特色夜市热闹非凡，美食飘香。"
    ),

    Exercise(
        id = "u160_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "企业 积极 引进 先进 技术 以 提升 核心 竞争力 。",
        targetPinyin = "Qǐyè jījí yǐnjìn xiānjìn jìshù yǐ tíshēng héxīn jìngzhēnglì .",
        targetTranslation = "Perusahaan aktif mendatangkan teknologi mutakhir untuk meningkatkan daya saing inti.",
        correctAnswer = "Qǐyè jījí yǐnjìn xiānjìn jìshù yǐ tíshēng héxīn jìngzhēnglì .\n企业 积极 引进 先进 技术 以 提升 核心 竞争力 。",
        options = listOf(
            "Qǐyè jījí yǐnjìn xiānjìn jìshù yǐ tíshēng héxīn jìngzhēnglì .\n企业 积极 引进 先进 技术 以 提升 核心 竞争力 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "企业积极引进先进技术以提升核心竞争力。"
    ),

    Exercise(
        id = "u160_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam ini mari kita berjalan-jalan ke pasar malam mencicipi jajanan khas.",
        targetHanzi = "今晚 我们 去 夜市 逛逛 品尝 小吃 吧 。",
        targetPinyin = "Jīnwǎn wǒmen qù yèshì guàngguang pǐncháng xiǎochī ba .",
        wordChips = listOf("今晚:Jīnwǎn", "我们:wǒmen", "去:qù", "夜市:yèshì", "逛逛:guàngguang", "品尝:pǐncháng", "小吃:xiǎochī", "吧:ba", "。:."),
        correctAnswer = "今晚,我们,去,夜市,逛逛,品尝,小吃,吧,。",
        illustrationRes = 0,
        audioToSpeak = "今晚我们去夜市逛逛品尝小吃吧。"
    ),

    Exercise(
        id = "u160_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasar malam budaya ini menarik banyak wisatawan dalam dan luar negeri.",
        targetHanzi = "这 个 文化 夜市 吸引 了 许多 游客 。",
        targetPinyin = "Zhè ge wénhuà yèshì xīyǐn le xǔduō yóukè .",
        wordChips = listOf("这:Zhè", "个:ge", "文化:wénhuà", "夜市:yèshì", "吸引:xīyǐn", "了:le", "许多:xǔduō", "游客:yóukè", "。:."),
        correctAnswer = "这,个,文化,夜市,吸引,了,许多,游客,。",
        audioToSpeak = "这个文化夜市吸引了许多游客。"
    ),

    Exercise(
        id = "u160_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Universitas kami tahun ini merekrut dan mendatangkan sejumlah profesor ahli.",
        targetHanzi = "学校 今年 引进 了 多 位 知名 专家 。",
        targetPinyin = "Xuéxiào jīnnián yǐnjìn le duō wèi zhīmíng zhuānjiā .",
        wordChips = listOf("学校:Xuéxiào", "今年:jīnnián", "引进:yǐnjìn", "了:le", "多:duō", "位:wèi", "知名:zhīmíng", "专家:zhuānjiā", "。:."),
        correctAnswer = "学校,今年,引进,了,多,位,知名,专家,。",
        audioToSpeak = "学校今年引进了多位知名专家。"
    )
)

val bab160Stage5Part2Exercises = listOf(
    Exercise(
        id = "u160_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "营业",
        targetPinyin = "yíngyè",
        targetTranslation = "beroperasi / buka usaha",
        correctAnswer = "beroperasi / buka usaha",
        audioToSpeak = "营业",
        pictureOptions = listOf(
            PictureOption("u160_s5_p2_opt1_1", "beroperasi / buka usaha", "", R.drawable.art_shop_mall, true),
            PictureOption("u160_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u160_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u160_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u160_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增进",
        targetPinyin = "zēngjìn",
        targetTranslation = "meningkatkan / mempererat",
        correctAnswer = "meningkatkan / mempererat",
        audioToSpeak = "增进",
        pictureOptions = listOf(
            PictureOption("u160_s5_p2_opt2_1", "meningkatkan / mempererat", "", R.drawable.art_two_friends, true),
            PictureOption("u160_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u160_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u160_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u160_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s5_p2_m3_1", "营业", "yíngyè", "beroperasi / buka usaha"),
            MatchPairItem("u160_s5_p2_m3_2", "增进", "zēngjìn", "meningkatkan / mempererat"),
            MatchPairItem("u160_s5_p2_m3_3", "夜市", "yèshì", "pasar malam"),
            MatchPairItem("u160_s5_p2_m3_4", "引进", "yǐnjìn", "mendatangkan / memperkenalkan")
        )
    ),

    Exercise(
        id = "u160_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beroperasi / buka usaha",
        sentenceWithBlank = "营业 (________)",
        targetHanzi = "营业",
        targetPinyin = "yíngyè",
        correctAnswer = "yingye",
        keyboardKeys = listOf("y", "i", "n", "g", "e", "z", "j", "s", "h", "a", "o", "u"),
        audioToSpeak = "营业"
    ),

    Exercise(
        id = "u160_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meningkatkan / mempererat",
        sentenceWithBlank = "增进 (________)",
        targetHanzi = "增进",
        targetPinyin = "zēngjìn",
        correctAnswer = "zengjin",
        keyboardKeys = listOf("z", "e", "n", "g", "j", "i", "y", "s", "h", "a", "o", "u"),
        audioToSpeak = "增进"
    ),

    Exercise(
        id = "u160_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 便利店 每天 二十四 小时 正常 营业 。",
        targetPinyin = "Zhè jiā biànlìdiàn měitiān èrshísì xiǎoshí zhèngcháng yíngyè .",
        targetTranslation = "Toko serba ada ini beroperasi normal dua puluh empat jam setiap hari.",
        correctAnswer = "Zhè jiā biànlìdiàn měitiān èrshísì xiǎoshí zhèngcháng yíngyè .\n这 家 便利店 每天 二十四 小时 正常 营业 。",
        options = listOf(
            "Zhè jiā biànlìdiàn měitiān èrshísì xiǎoshí zhèngcháng yíngyè .\n这 家 便利店 每天 二十四 小时 正常 营业 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "这家便利店每天二十四小时正常营业。"
    ),

    Exercise(
        id = "u160_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经常 交流 互访 能够 增进 合作伙伴 之间 的 友谊 。",
        targetPinyin = "Jīngcháng jiāoliú hùfǎng nénggòu zēngjìn hézuòhuǒbàn zhījiān de yǒuyì .",
        targetTranslation = "Sering berdialog dan saling berkunjung mampu mempererat persahabatan antarmitra kerja.",
        correctAnswer = "Jīngcháng jiāoliú hùfǎng nénggòu zēngjìn hézuòhuǒbàn zhījiān de yǒuyì .\n经常 交流 互访 能够 增进 合作伙伴 之间 的 友谊 。",
        options = listOf(
            "Jīngcháng jiāoliú hùfǎng nénggòu zēngjìn hézuòhuǒbàn zhījiān de yǒuyì .\n经常 交流 互访 能够 增进 合作伙伴 之间 的 友谊 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经常交流互访能够增进合作伙伴之间的友谊。"
    ),

    Exercise(
        id = "u160_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, sampai pukul berapa jam operasional pusat perbelanjaan ini?",
        targetHanzi = "请问 商场 的 营业 时间 到 几 点 ？",
        targetPinyin = "Qǐngwèn shāngchǎng de yíngyè shíjiān dào jǐ diǎn ?",
        wordChips = listOf("请问:Qǐngwèn", "商场:shāngchǎng", "的:de", "营业:yíngyè", "时间:shíjiān", "到:dào", "几:jǐ", "点:diǎn", "？:?"),
        correctAnswer = "请问,商场,的,营业,时间,到,几,点,？",
        illustrationRes = 0,
        audioToSpeak = "请问商场的营业时间到几点？"
    ),

    Exercise(
        id = "u160_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Restoran baru di sudut jalan akan resmi mulai beroperasi akhir pekan ini.",
        targetHanzi = "街角 的 新 餐厅 本 周末 正式 营业 。",
        targetPinyin = "Jiējiǎo de xīn cāntīng běn zhōumò zhèngshì yíngyè .",
        wordChips = listOf("街角:Jiējiǎo", "的:de", "新:xīn", "餐厅:cāntīng", "本:běn", "周末:zhōumò", "正式:zhèngshì", "营业:yíngyè", "。:."),
        correctAnswer = "街角,的,新,餐厅,本,周末,正式,营业,。",
        audioToSpeak = "街角的新餐厅本周末正式营业。"
    ),

    Exercise(
        id = "u160_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kegiatan tim luar ruang ini berhasil mempererat saling pengertian antarrekan.",
        targetHanzi = "团建 活动 增进 了 同事 之间 的 了解 。",
        targetPinyin = "Tuánjiàn huódòng zēngjìn le tóngshì zhījiān de liǎojiě .",
        wordChips = listOf("团建:Tuánjiàn", "活动:huódòng", "增进:zēngjìn", "了:le", "同事:tóngshì", "之间:zhījiān", "的:de", "了解:liǎojiě", "。:."),
        correctAnswer = "团建,活动,增进,了,同事,之间,的,了解,。",
        audioToSpeak = "团建活动增进了同事之间的了解。"
    )
)
