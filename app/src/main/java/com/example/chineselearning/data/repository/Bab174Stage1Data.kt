package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage1Part1Exercises = listOf(
    Exercise(
        id = "u174_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "承受",
        targetPinyin = "chéngshòu",
        targetTranslation = "menanggung / menahan",
        correctAnswer = "menanggung / menahan",
        audioToSpeak = "承受",
        pictureOptions = listOf(
            PictureOption("u174_s1_p1_opt1_1", "menanggung / menahan", "", R.drawable.art_med_healthy, true),
            PictureOption("u174_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u174_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u174_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u174_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传说",
        targetPinyin = "chuánshuō",
        targetTranslation = "legenda",
        correctAnswer = "legenda",
        audioToSpeak = "传说",
        pictureOptions = listOf(
            PictureOption("u174_s1_p1_opt2_1", "legenda", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u174_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u174_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u174_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u174_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s1_p1_m3_1", "承受", "chéngshòu", "menanggung / menahan"),
            MatchPairItem("u174_s1_p1_m3_2", "传说", "chuánshuō", "legenda"),
            MatchPairItem("u174_s1_p1_m3_3", "传统", "chuántǒng", "tradisi / tradisional"),
            MatchPairItem("u174_s1_p1_m3_4", "风俗", "fēngsú", "adat istiadat")
        )
    ),

    Exercise(
        id = "u174_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menanggung / menahan",
        sentenceWithBlank = "承受 (________)",
        targetHanzi = "承受",
        targetPinyin = "chéngshòu",
        correctAnswer = "chengshou",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "s", "o", "u", "a", "i", "t", "l"),
        audioToSpeak = "承受"
    ),

    Exercise(
        id = "u174_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "legenda",
        sentenceWithBlank = "传说 (________)",
        targetHanzi = "传说",
        targetPinyin = "chuánshuō",
        correctAnswer = "chuanshuo",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "s", "o", "e", "i", "g", "t", "l"),
        audioToSpeak = "传说"
    ),

    Exercise(
        id = "u174_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 古桥 已经 承受 了 几百 年 的 风雨 。",
        targetPinyin = "Zhèzuò gǔqiáo yǐjīng chéngshòu le jǐbǎi nián de fēngyǔ .",
        targetTranslation = "Jembatan tua ini telah menahan terpaan angin dan hujan selama ratusan tahun.",
        correctAnswer = "Jembatan tua ini telah menahan terpaan angin dan hujan selama ratusan tahun.",
        audioToSpeak = "这座古桥已经承受了几百年的风雨。",
        options = listOf(
            "Jembatan tua ini telah menahan terpaan angin dan hujan selama ratusan tahun.",
            "Ada banyak legenda menarik tentang danau ini.",
            "Makan pangsit saat Imlek adalah tradisi keluarga kami.",
            "Setiap daerah memiliki adat istiadat pernikahan yang unik."
        )
    ),

    Exercise(
        id = "u174_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "关于 这个 传统 节日 ， 民间 流传 着 美丽 的 传说 。",
        targetPinyin = "Guānyú zhège chuántǒng jiérì , mínjiān liúchuán zhe měilì de chuánshuō .",
        targetTranslation = "Tentang hari raya tradisional ini, di masyarakat beredar legenda yang indah.",
        correctAnswer = "Tentang hari raya tradisional ini, di masyarakat beredar legenda yang indah.",
        illustrationRes = 0,
        audioToSpeak = "关于这个传统节日，民间流传着美丽的传说。",
        options = listOf(
            "Tentang hari raya tradisional ini, di masyarakat beredar legenda yang indah.",
            "Ia mampu menanggung tekanan pekerjaan dengan tenang.",
            "Kami sangat menghormati adat istiadat penduduk setempat.",
            "Kue bulan merupakan makanan tradisional musim gugur."
        )
    ),

    Exercise(
        id = "u174_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak muda harus belajar menanggung kegagalan dan tekanan.",
        targetHanzi = "年轻 人 要 学会 承受 失败 和 压力 。",
        targetPinyin = "Niánqīng rén yào xuéhuì chéngshòu shībài hé yālì .",
        wordChips = listOf("年轻:Niánqīng", "人:rén", "要:yào", "学会:xuéhuì", "承受:chéngshòu", "失败:shībài", "和:hé", "压力:yālì", "。:."),
        correctAnswer = "年轻,人,要,学会,承受,失败,和,压力,。",
        illustrationRes = 0,
        audioToSpeak = "年轻人要学会承受失败和压力。"
    ),

    Exercise(
        id = "u174_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu kecil nenek sering bercerita legenda rakyat kepada saya.",
        targetHanzi = "小时候 奶奶 经常 给 我 讲 民间 传说 。",
        targetPinyin = "Xiǎoshíhou nǎinai jīngcháng gěi wǒ jiǎng mínjiān chuánshuō .",
        wordChips = listOf("小时候:Xiǎoshíhou", "奶奶:nǎinai", "经常:jīngcháng", "给:gěi", "我:wǒ", "讲:jiǎng", "民间:mínjiān", "传说:chuánshuō", "。:."),
        correctAnswer = "小时候,奶奶,经常,给,我,讲,民间,传说,。",
        audioToSpeak = "小时候奶奶经常给我讲民间传说。"
    ),

    Exercise(
        id = "u174_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah ini mampu menahan gempa bumi yang sangat kuat.",
        targetHanzi = "这 栋 房子 能 承受 很 强 的 地震 。",
        targetPinyin = "Zhè dòng fángzi néng chéngshòu hěn qiáng de dìzhèn .",
        wordChips = listOf("这:Zhè", "栋:dòng", "房子:fángzi", "能:néng", "承受:chéngshòu", "很:hěn", "强:qiáng", "的:de", "地震:dìzhèn", "。:."),
        correctAnswer = "这,栋,房子,能,承受,很,强,的,地震,。",
        audioToSpeak = "这栋房子能承受很强的地震。"
    )
)

val bab174Stage1Part2Exercises = listOf(
    Exercise(
        id = "u174_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传统",
        targetPinyin = "chuántǒng",
        targetTranslation = "tradisi / tradisional",
        correctAnswer = "tradisi / tradisional",
        audioToSpeak = "传统",
        pictureOptions = listOf(
            PictureOption("u174_s1_p2_opt1_1", "tradisi / tradisional", "", R.drawable.art_etq_bow, true),
            PictureOption("u174_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u174_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u174_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风俗",
        targetPinyin = "fēngsú",
        targetTranslation = "adat istiadat",
        correctAnswer = "adat istiadat",
        audioToSpeak = "风俗",
        pictureOptions = listOf(
            PictureOption("u174_s1_p2_opt2_1", "adat istiadat", "", R.drawable.art_rel_wedding, true),
            PictureOption("u174_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u174_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u174_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s1_p2_m3_1", "承受", "chéngshòu", "menanggung / menahan"),
            MatchPairItem("u174_s1_p2_m3_2", "传说", "chuánshuō", "legenda"),
            MatchPairItem("u174_s1_p2_m3_3", "传统", "chuántǒng", "tradisi / tradisional"),
            MatchPairItem("u174_s1_p2_m3_4", "风俗", "fēngsú", "adat istiadat")
        )
    ),

    Exercise(
        id = "u174_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tradisi / tradisional",
        sentenceWithBlank = "传统 (________)",
        targetHanzi = "传统",
        targetPinyin = "chuántǒng",
        correctAnswer = "chuantong",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "t", "o", "g", "e", "i", "s", "l"),
        audioToSpeak = "传统"
    ),

    Exercise(
        id = "u174_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adat istiadat",
        sentenceWithBlank = "风俗 (________)",
        targetHanzi = "风俗",
        targetPinyin = "fēngsú",
        correctAnswer = "fengsu",
        keyboardKeys = listOf("f", "e", "n", "g", "s", "u", "a", "i", "o", "h", "t", "l"),
        audioToSpeak = "风俗"
    ),

    Exercise(
        id = "u174_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该 保护 和 传承 优秀 的 传统 文化 。",
        targetPinyin = "Wǒmen yīnggāi bǎohù hé chuánchéng yōuxiù de chuántǒng wénhuà .",
        targetTranslation = "Kita seharusnya melindungi dan mewariskan budaya tradisional yang luhur.",
        correctAnswer = "Kita seharusnya melindungi dan mewariskan budaya tradisional yang luhur.",
        audioToSpeak = "我们应该保护和传承优秀的传统文化。",
        options = listOf(
            "Kita seharusnya melindungi dan mewariskan budaya tradisional yang luhur.",
            "Saat berkunjung ke daerah lain, hormatilah adat istiadat setempat.",
            "Legenda gunung itu sangat terkenal di kalangan wisatawan.",
            "Jembatan kayu itu tidak sanggup menahan beban terlalu berat."
        )
    ),

    Exercise(
        id = "u174_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不同 民族 在 过年 时 有 各自 独特 的 风俗 。",
        targetPinyin = "Bùtóng mínzú zài guònián shí yǒu gèzì dútè de fēngsú .",
        targetTranslation = "Berbagai suku bangsa saat tahun baru memiliki adat istiadat unik masing-masing.",
        correctAnswer = "Berbagai suku bangsa saat tahun baru memiliki adat istiadat unik masing-masing.",
        illustrationRes = 0,
        audioToSpeak = "不同民族在过年时有各自独特的风俗。",
        options = listOf(
            "Berbagai suku bangsa saat tahun baru memiliki adat istiadat unik masing-masing.",
            "Seni potong kertas adalah kerajinan tradisional Tiongkok.",
            "Konon menurut legenda, pohon ini sudah berusia seribu tahun.",
            "Ia tidak sanggup menanggung kesedihan itu sendirian."
        )
    ),

    Exercise(
        id = "u174_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menempelkan kaligrafi Imlek saat Tahun Baru adalah tradisi Tiongkok.",
        targetHanzi = "春节 贴 春联 是 中国 的 传统 习俗 。",
        targetPinyin = "Chūnjié tiē chūnlián shì Zhōngguó de chuántǒng xísú .",
        wordChips = listOf("春节:Chūnjié", "贴:tiē", "春联:chūnlián", "是:shì", "中国:Zhōngguó", "的:de", "传统:chuántǒng", "习俗:xísú", "。:."),
        correctAnswer = "春节,贴,春联,是,中国,的,传统,习俗,。",
        illustrationRes = 0,
        audioToSpeak = "春节贴春联是中国的传统习俗。"
    ),

    Exercise(
        id = "u174_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memahami adat istiadat setempat dapat membuat perjalanan lebih menyenangkan.",
        targetHanzi = "了解 当地 风俗 能 让 旅行 更 愉快 。",
        targetPinyin = "Liǎojiě dāngdì fēngsú néng ràng lǚxíng gèng yúkuài .",
        wordChips = listOf("了解:Liǎojiě", "当地:dāngdì", "风俗:fēngsú", "能:néng", "让:ràng", "旅行:lǚxíng", "更:gèng", "愉快:yúkuài", "。:."),
        correctAnswer = "了解,当地,风俗,能,让,旅行,更,愉快,。",
        audioToSpeak = "了解当地风俗能让旅行更愉快。"
    ),

    Exercise(
        id = "u174_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko tua ini selalu mempertahankan cara pembuatan tradisional.",
        targetHanzi = "这 家 老店 一直 保留 着 传统 的 制作 方法 。",
        targetPinyin = "Zhè jiā lǎodiàn yìzhí bǎoliú zhe chuántǒng de zhìzuò fāngfǎ .",
        wordChips = listOf("这:Zhè", "家:jiā", "老店:lǎodiàn", "一直:yìzhí", "保留:bǎoliú", "着:zhe", "传统:chuántǒng", "的:de", "制作:zhìzuò", "方法:fāngfǎ", "。:."),
        correctAnswer = "这,家,老店,一直,保留,着,传统,的,制作,方法,。",
        audioToSpeak = "这家老店一直保留着传统的制作方法。"
    )
)
