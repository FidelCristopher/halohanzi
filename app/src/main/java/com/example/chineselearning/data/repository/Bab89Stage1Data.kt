package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage1Part1Exercises = listOf(
    Exercise(
        id = "u89_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "擦",
        targetPinyin = "cā",
        targetTranslation = "mengelap / menyeka",
        correctAnswer = "mengelap / menyeka",
        audioToSpeak = "擦",
        pictureOptions = listOf(
            PictureOption("u89_s1_p1_opt1_1", "mengelap / menyeka", "", R.drawable.art_clean_bath, true),
            PictureOption("u89_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u89_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u89_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u89_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah makan malam, tolong lap meja makan hingga bersih.",
        targetHanzi = "吃完 晚饭 后 ， 请 把 餐桌 擦 干净 。",
        targetPinyin = "Chīwán wǎnfàn hòu , qǐng bǎ cānzhuō cā gānjìng .",
        wordChips = listOf("吃完:Chīwán", "晚饭:wǎnfàn", "后:hòu", "，:,", "请:qǐng", "把:bǎ", "餐桌:cānzhuō", "擦:cā", "干净:gānjìng", "。:."),
        correctAnswer = "吃完,晚饭,后,，,请,把,餐桌,擦,干净,。",
        audioToSpeak = "吃完晚饭后，请把餐桌擦干净。"
    ),

    Exercise(
        id = "u89_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s1_p1_m3_1", "擦", "cā", "mengelap / menyeka"),
            MatchPairItem("u89_s1_p1_m3_2", "袋子", "dàizi", "tas / kantong"),
            MatchPairItem("u89_s1_p1_m3_3", "环保袋", "huánbǎodài", "tas belanja ramah"),
            MatchPairItem("u89_s1_p1_m3_4", "擦亮", "cāliàng", "mengelap mengkilap")
        )
    ),

    Exercise(
        id = "u89_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelap / menyeka",
        sentenceWithBlank = "擦 (________)",
        targetHanzi = "擦",
        targetPinyin = "cā",
        correctAnswer = "ca",
        keyboardKeys = listOf("c", "a", "e", "i", "o", "u", "n", "g", "b", "d", "h", "k"),
        audioToSpeak = "擦"
    ),

    Exercise(
        id = "u89_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berbelanja di supermarket sebaiknya membawa tas ramah lingkungan sendiri.",
        targetHanzi = "去 超市 购物 时 ， 最好 自带 环保 袋子 。",
        targetPinyin = "Qù chāoshì gòuwù shí , zuìhǎo zìdài huánbǎo dàizi .",
        wordChips = listOf("去:Qù", "超市:chāoshì", "购物:gòuwù", "时:shí", "，:,", "最好:zuìhǎo", "自带:zìdài", "环保:huánbǎo", "袋子:dàizi", "。:."),
        correctAnswer = "去,超市,购物,时,，,最好,自带,环保,袋子,。",
        illustrationRes = 0,
        audioToSpeak = "去超市购物时，最好自带环保袋子。"
    ),

    Exercise(
        id = "u89_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 一起 把 客厅 的 玻璃 擦 亮 了 。",
        targetPinyin = "Zhōumò wǒmen yìqǐ bǎ kètīng de bōli cā liàng le .",
        targetTranslation = "Akhir pekan kami bersama-sama mengelap kaca ruang tamu hingga mengkilap.",
        correctAnswer = "Zhōumò wǒmen yìqǐ bǎ kètīng de bōli cā liàng le .\n周末 我们 一起 把 客厅 的 玻璃 擦 亮 了 。",
        options = listOf(
            "Zhōumò wǒmen yìqǐ bǎ kètīng de bōli cā liàng le .\n周末 我们 一起 把 客厅 的 玻璃 擦 亮 了 。",
            "Jīntiān wǎnshang wǒmen zài jiā yìqǐ kàn zúqiú bǐsài .\n今天 晚上 我们 在 家 一起 看 足球 比赛 。",
            "Tā měitiān zǎoshang dōu qù gōngyuán liànxí pǎobù .\n他 每天 早上 都 去 公园 练习 跑步 。"
        ),
        audioToSpeak = "周末我们一起把客厅的玻璃擦亮了。"
    ),

    Exercise(
        id = "u89_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "袋子",
        targetPinyin = "dàizi",
        targetTranslation = "tas / kantong",
        correctAnswer = "tas / kantong",
        audioToSpeak = "袋子",
        pictureOptions = listOf(
            PictureOption("u89_s1_p1_opt7_1", "tas / kantong", "", R.drawable.art_cloth_bag, true),
            PictureOption("u89_s1_p1_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u89_s1_p1_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u89_s1_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u89_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tas / kantong",
        sentenceWithBlank = "袋子 (________)",
        targetHanzi = "袋子",
        targetPinyin = "dàizi",
        correctAnswer = "daizi",
        keyboardKeys = listOf("d", "a", "i", "z", "e", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "袋子"
    ),

    Exercise(
        id = "u89_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kantong ini berisi buah-buahan segar yang baru dibeli ibu.",
        targetHanzi = "这个 袋子 里 装 着 妈妈 刚 买 的 水果 。",
        targetPinyin = "Zhège dàizi lǐ zhuāng zhe māma gāng mǎi de shuǐguǒ .",
        wordChips = listOf("这个:Zhège", "袋子:dàizi", "里:lǐ", "装:zhuāng", "着:zhe", "妈妈:māma", "刚:gāng", "买:mǎi", "的:de", "水果:shuǐguǒ", "。:."),
        correctAnswer = "这个,袋子,里,装,着,妈妈,刚,买,的,水果,。",
        audioToSpeak = "这个袋子里装着妈妈刚买的水果。"
    ),

    Exercise(
        id = "u89_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s1_p1_m10_1", "擦", "cā", "lap / bersihkan"),
            MatchPairItem("u89_s1_p1_m10_2", "袋子", "dàizi", "kantong"),
            MatchPairItem("u89_s1_p1_m10_3", "自带", "zìdài", "membawa sendiri"),
            MatchPairItem("u89_s1_p1_m10_4", "装", "zhuāng", "memuat / mengisi")
        )
    )
)

val bab89Stage1Part2Exercises = listOf(
    Exercise(
        id = "u89_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关键",
        targetPinyin = "guānjiàn",
        targetTranslation = "kunci / krusial",
        correctAnswer = "kunci / krusial",
        audioToSpeak = "关键",
        pictureOptions = listOf(
            PictureOption("u89_s1_p2_opt1_1", "kunci / krusial", "", R.drawable.art_log_question, true),
            PictureOption("u89_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u89_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u89_s1_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u89_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kunci menjaga rumah tetap rapi adalah mengembalikan barang ke tempat semula.",
        targetHanzi = "保持 整齐 的 关键 是 把 东西 放回 原处 。",
        targetPinyin = "Bǎochí zhěngqí de guānjiàn shì bǎ dōngxi fànghuí yuánchù .",
        wordChips = listOf("保持:Bǎochí", "整齐:zhěngqí", "的:de", "关键:guānjiàn", "是:shì", "把:bǎ", "东西:dōngxi", "放回:fànghuí", "原处:yuánchù", "。:."),
        correctAnswer = "保持,整齐,的,关键,是,把,东西,放回,原处,。",
        audioToSpeak = "保持整齐的关键是把东西放回原处。"
    ),

    Exercise(
        id = "u89_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s1_p2_m3_1", "关键", "guānjiàn", "kunci / krusial"),
            MatchPairItem("u89_s1_p2_m3_2", "盒子", "hézi", "kotak"),
            MatchPairItem("u89_s1_p2_m3_3", "原处", "yuánchù", "tempat semula"),
            MatchPairItem("u89_s1_p2_m3_4", "收纳", "shōunà", "penyimpanan rapi")
        )
    ),

    Exercise(
        id = "u89_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kunci / krusial",
        sentenceWithBlank = "关键 (________)",
        targetHanzi = "关键",
        targetPinyin = "guānjiàn",
        correctAnswer = "guanjian",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "i", "e", "o", "b", "c", "d", "h"),
        audioToSpeak = "关键"
    ),

    Exercise(
        id = "u89_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya memasukkan semua barang kecil ke dalam kotak penyimpanan yang rapi.",
        targetHanzi = "我 把 小 物品 都 收进 了 纸 盒子 里 。",
        targetPinyin = "Wǒ bǎ xiǎo wùpǐn dōu shōujìn le zhǐ hézi lǐ .",
        wordChips = listOf("我:Wǒ", "把:bǎ", "小:xiǎo", "物品:wùpǐn", "都:dōu", "收进:shōujìn", "了:le", "纸:zhǐ", "盒子:hézi", "里:lǐ", "。:."),
        correctAnswer = "我,把,小,物品,都,收进,了,纸,盒子,里,。",
        illustrationRes = 0,
        audioToSpeak = "我把小物品都收进了纸盒子里。"
    ),

    Exercise(
        id = "u89_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "打扫 房间 时 ， 分类 整理 是 最 关键 的 一 步 。",
        targetPinyin = "Dǎsǎo fángjiān shí , fēnlèi zhěnglǐ shì zuì guānjiàn de yí bù .",
        targetTranslation = "Saat membersihkan kamar, memilah dan menata adalah langkah paling kunci.",
        correctAnswer = "Dǎsǎo fángjiān shí , fēnlèi zhěnglǐ shì zuì guānjiàn de yí bù .\n打扫 房间 时 ， 分类 整理 是 最 关键 的 一 步 。",
        options = listOf(
            "Dǎsǎo fángjiān shí , fēnlèi zhěnglǐ shì zuì guānjiàn de yí bù .\n打扫 房间 时 ， 分类 整理 是 最 关键 的 一 步 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 。",
            "Wǒmen bān míngtiān xiàwǔ yào qù cānguān kējìguǎn .\n我们 班 明天 下午 要 去 参观 科技馆 。"
        ),
        audioToSpeak = "打扫房间时，分类整理是最关键的一步。"
    ),

    Exercise(
        id = "u89_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盒子",
        targetPinyin = "hézi",
        targetTranslation = "kotak",
        correctAnswer = "kotak",
        audioToSpeak = "盒子",
        pictureOptions = listOf(
            PictureOption("u89_s1_p2_opt7_1", "kotak", "", R.drawable.art_pos_in, true),
            PictureOption("u89_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u89_s1_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u89_s1_p2_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u89_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kotak",
        sentenceWithBlank = "盒子 (________)",
        targetHanzi = "盒子",
        targetPinyin = "hézi",
        correctAnswer = "hezi",
        keyboardKeys = listOf("h", "e", "z", "i", "a", "o", "u", "n", "g", "b", "c", "d"),
        audioToSpeak = "盒子"
    ),

    Exercise(
        id = "u89_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja tergeletak sebuah kotak kayu kecil yang sangat cantik.",
        targetHanzi = "桌子 上 放 着 一 个 精致 的 木 盒子 。",
        targetPinyin = "Zhuōzi shàng fàng zhe yí gè jīngzhì de mù hézi .",
        wordChips = listOf("桌子:Zhuōzi", "上:shàng", "放:fàng", "着:zhe", "一:yí", "个:gè", "精致:jīngzhì", "的:de", "木:mù", "盒子:hézi", "。:."),
        correctAnswer = "桌子,上,放,着,一,个,精致,的,木,盒子,。",
        audioToSpeak = "桌子上放着一个精致的木盒子。"
    ),

    Exercise(
        id = "u89_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s1_p2_m10_1", "关键", "guānjiàn", "inti penting"),
            MatchPairItem("u89_s1_p2_m10_2", "盒子", "hézi", "kotak penyimpan"),
            MatchPairItem("u89_s1_p2_m10_3", "分类", "fēnlèi", "memilah kategori"),
            MatchPairItem("u89_s1_p2_m10_4", "精致", "jīngzhì", "halus & cantik")
        )
    )
)
