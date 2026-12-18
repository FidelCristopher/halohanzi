package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab38Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (汽车 -> mobil)
    Exercise(
        id = "u38_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s1_p1_opt1", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s1_p1_opt2", "bus", "", R.drawable.ic_trans_bus, false),
            PictureOption("u38_s1_p1_opt3", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Paman baru saja membeli mobil putih.)
    Exercise(
        id = "u38_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paman baru saja membeli sebuah mobil putih.",
        targetHanzi = "叔叔 刚 买 了 一 辆 白色 汽车 。",
        targetPinyin = "Shūshu gāng mǎi le yí liàng báisè qìchē .",
        wordChips = listOf("叔叔:shūshu", "刚:gāng", "买:mǎi", "了:le", "一:yí", "辆:liàng", "白色:báisè", "汽车:qìchē", "。:."),
        correctAnswer = "叔叔,刚,买,了,一,辆,白色,汽车,。",
        audioToSpeak = "叔叔最近刚买了一辆崭新的白色汽车。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mobil & Sepeda)
    Exercise(
        id = "u38_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p1_m1", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s1_p1_m2", "自行车", "zìxíngchē", "sepeda"),
            MatchPairItem("u38_s1_p1_m3", "白色", "báisè", "warna putih"),
            MatchPairItem("u38_s1_p1_m4", "方便", "fāngbiàn", "praktis / mudah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mobil -> qìchē)
    Exercise(
        id = "u38_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mobil",
        sentenceWithBlank = "汽车 (________)",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        correctAnswer = "qiche",
        keyboardKeys = listOf("q", "i", "c", "h", "e", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "汽车"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kota bersepeda sangat praktis.",
        targetHanzi = "在 城市 里 骑 自行车 很 方便 。",
        targetPinyin = "Zài chéngshì lǐ qí zìxíngchē hěn fāngbiàn .",
        wordChips = listOf("在:zài", "城市:chéngshì", "里:lǐ", "骑:qí", "自行车:zìxíngchē", "很:hěn", "方便:fāngbiàn", "。:."),
        correctAnswer = "在,城市,里,骑,自行车,很,方便,。",
        illustrationRes = 0,
        audioToSpeak = "在城市里骑自行车很方便。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 骑 自行车 去 公司 上班 。",
        targetPinyin = "Tā měitiān qí zìxíngchē qù gōngsī shàngbān .",
        targetTranslation = "Dia setiap hari bersepeda pergi bekerja di kantor.",
        correctAnswer = "Tā měitiān qí zìxíngchē qù gōngsī shàngbān .\n他 每天 骑 自行车 去 公司 上班 。",
        options = listOf(
            "Tā měitiān qí zìxíngchē qù gōngsī shàngbān .\n他 每天 骑 自行车 去 公司 上班 。",
            "Tā měitiān zuò dìtiě qù gōngsī shàngbān .\n他 每天 坐 地铁 去 公司 上班 。",
            "Tā jīngcháng chéng gōngjiāochē qù xuéxiào shàngkè .\n他 经常 乘 公交车 去 学校 上课 。"
        ),
        audioToSpeak = "他每天骑自行车去公司上班。"
    ),

    // 7. Soal 7: Pilihan Gambar (自行车 -> sepeda)
    Exercise(
        id = "u38_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s1_p1_opt7_1", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s1_p1_opt7_2", "bus", "", R.drawable.ic_trans_bus, false),
            PictureOption("u38_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sepeda -> zìxíngchē)
    Exercise(
        id = "u38_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepeda",
        sentenceWithBlank = "自行车 (________)",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        correctAnswer = "zixingche",
        keyboardKeys = listOf("z", "i", "x", "n", "g", "c", "h", "e", "a", "o", "u", "b"),
        audioToSpeak = "自行车"
    ),

    // 9. Soal 9: Susun Kalimat (Ayah mengendarai mobil antar adik ke sekolah.)
    Exercise(
        id = "u38_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah mengendarai mobil mengantar adik ke sekolah.",
        targetHanzi = "爸爸 开 汽车 送 弟弟 去 学校 。",
        targetPinyin = "Bàba kāi qìchē sòng dìdi qù xuéxiào .",
        wordChips = listOf("爸爸:bàba", "开:kāi", "汽车:qìchē", "送:sòng", "弟弟:dìdi", "去:qù", "学校:xuéxiào", "。:."),
        correctAnswer = "爸爸,开,汽车,送,弟弟,去,学校,。",
        audioToSpeak = "爸爸开汽车送弟弟去学校。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mobil & Sepeda)
    Exercise(
        id = "u38_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p1_m10_1", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s1_p1_m2", "自行车", "zìxíngchē", "sepeda"),
            MatchPairItem("u38_s1_p1_m3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u38_s1_p1_m4", "上班", "shàngbān", "berangkat kerja")
        )
    )
)

val bab38Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (高铁 -> kereta cepat)
    Exercise(
        id = "u38_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高铁",
        targetPinyin = "gāotiě",
        targetTranslation = "kereta cepat",
        correctAnswer = "kereta cepat",
        audioToSpeak = "高铁",
        pictureOptions = listOf(
            PictureOption("u38_s1_p2_opt1", "kereta cepat", "", R.drawable.art_trans_train, true),
            PictureOption("u38_s1_p2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s1_p2_opt3", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Naik kereta cepat hanya butuh empat jam.)
    Exercise(
        id = "u38_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik kereta cepat hanya butuh empat jam.",
        targetHanzi = "坐 高铁 只 需要 四 个 小时 。",
        targetPinyin = "Zuò gāotiě zhǐ xūyào sì gè xiǎoshí .",
        wordChips = listOf("坐:zuò", "高铁:gāotiě", "只:zhǐ", "需要:xūyào", "四:sì", "个:gè", "小时:xiǎoshí", "。:."),
        correctAnswer = "坐,高铁,只,需要,四,个,小时,。",
        audioToSpeak = "乘坐高铁只需要四个小时。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kereta Cepat & Kapal)
    Exercise(
        id = "u38_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p2_m1", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u38_s1_p2_m2", "船", "chuán", "kapal / perahu"),
            MatchPairItem("u38_s1_p2_m3", "小时", "xiǎoshí", "jam"),
            MatchPairItem("u38_s1_p2_m4", "水面", "shuǐmiàn", "permukaan air")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kereta cepat -> gāotiě)
    Exercise(
        id = "u38_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta cepat",
        sentenceWithBlank = "高铁 (________)",
        targetHanzi = "高铁",
        targetPinyin = "gāotiě",
        correctAnswer = "gaotie",
        keyboardKeys = listOf("g", "a", "o", "t", "i", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "高铁"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menaiki kapal di atas air melihat pemandangan malam.",
        targetHanzi = "我们 坐 轮船 在 水面 看 夜景 。",
        targetPinyin = "Wǒmen zuò lúnchuán zài shuǐmiàn kàn yèjǐng .",
        wordChips = listOf("我们:wǒmen", "坐:zuò", "轮船:lúnchuán", "在:zài", "水面:shuǐmiàn", "看:kàn", "夜景:yèjǐng", "。:."),
        correctAnswer = "我们,坐,轮船,在,水面,看,夜景,。",
        illustrationRes = 0,
        audioToSpeak = "我们坐上一艘轮船在江面上观赏夜景。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 的 高铁 又 舒适 又 快捷 。",
        targetPinyin = "Zhōngguó de gāotiě yòu shūshì yòu kuàijié .",
        targetTranslation = "Kereta cepat Tiongkok nyaman dan cepat.",
        correctAnswer = "Zhōngguó de gāotiě yòu shūshì yòu kuàijié .\n中国 的 高铁 又 舒适 又 快捷 。",
        options = listOf(
            "Zhōngguó de gāotiě yòu shūshì yòu kuàijié .\n中国 的 高铁 又 舒适 又 快捷 。",
            "Dà chéngshì de dìtiě yòu piányi yòu zhǔnshí .\n大 城市 的 地铁 又 便宜 又 准时 。",
            "Xiǎo chéngzhèn de bānchē yòu ānquán yòu fāngbiàn .\n小 城镇 的 班车 又 安全 又 方便 。"
        ),
        audioToSpeak = "中国的高铁又舒适又快捷。"
    ),

    // 7. Soal 7: Pilihan Gambar (船 -> kapal / perahu)
    Exercise(
        id = "u38_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "船",
        targetPinyin = "chuán",
        targetTranslation = "kapal / perahu",
        correctAnswer = "kapal / perahu",
        audioToSpeak = "船",
        pictureOptions = listOf(
            PictureOption("u38_s1_p2_opt7_1", "kapal / perahu", "", R.drawable.art_trans_train, true),
            PictureOption("u38_s1_p2_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s1_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u38_s1_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kapal -> chuán)
    Exercise(
        id = "u38_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapal / perahu",
        sentenceWithBlank = "船 (________)",
        targetHanzi = "船",
        targetPinyin = "chuán",
        correctAnswer = "chuan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "船"
    ),

    // 9. Soal 9: Susun Kalimat (Kapal besar perlahan berlayar ke laut.)
    Exercise(
        id = "u38_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kapal besar perlahan berlayar menuju laut.",
        targetHanzi = "大 船 慢慢 向 大海 开去 。",
        targetPinyin = "Dà chuán mànmàn xiàng dàhǎi kāiqù .",
        wordChips = listOf("大:dà", "船:chuán", "慢慢:mànmàn", "向:xiàng", "大海:dàhǎi", "开去:kāiqù", "。:."),
        correctAnswer = "大,船,慢慢,向,大海,开去,。",
        audioToSpeak = "大船慢慢向大海开去。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kereta Cepat & Kapal)
    Exercise(
        id = "u38_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p2_m10_1", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u38_s1_p2_m2", "船", "chuán", "kapal"),
            MatchPairItem("u38_s1_p2_m3", "大海", "dàhǎi", "laut lepas"),
            MatchPairItem("u38_s1_p2_m4", "夜景", "yèjǐng", "pemandangan malam")
        )
    )
)
