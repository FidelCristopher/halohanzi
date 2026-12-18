package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage3Part1Exercises = listOf(
    Exercise(
        id = "u82_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交通",
        targetPinyin = "jiāotōng",
        targetTranslation = "lalu lintas",
        correctAnswer = "lalu lintas",
        audioToSpeak = "交通",
        pictureOptions = listOf(
            PictureOption("u82_s3_p1_opt1_1", "lalu lintas", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s3_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u82_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u82_s3_p1_opt1_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u82_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang wajib mematuhi peraturan lalu lintas.",
        targetHanzi = "每个 人 都 必须 遵守 交通 规则 。",
        targetPinyin = "Měigè rén dōu bìxū zūnshǒu jiāotōng guīzé .",
        wordChips = listOf("每个:Měigè", "人:rén", "都:dōu", "必须:bìxū", "遵守:zūnshǒu", "交通:jiāotōng", "规则:guīzé", "。:."),
        correctAnswer = "每个,人,都,必须,遵守,交通,规则,。",
        audioToSpeak = "每个人都必须遵守交通规则。"
    ),

    Exercise(
        id = "u82_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s3_p1_m3_1", "交通", "jiāotōng", "lalu lintas"),
            MatchPairItem("u82_s3_p1_m3_2", "街道", "jiēdào", "jalan kota"),
            MatchPairItem("u82_s3_p1_m3_3", "遵守", "zūnshǒu", "mematuhi"),
            MatchPairItem("u82_s3_p1_m3_4", "规则", "guīzé", "peraturan")
        )
    ),

    Exercise(
        id = "u82_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lalu lintas",
        sentenceWithBlank = "交通 (________)",
        targetHanzi = "交通",
        targetPinyin = "jiāotōng",
        correctAnswer = "jiaotong",
        keyboardKeys = listOf("j", "i", "a", "o", "t", "n", "g", "e", "u", "b", "c", "h"),
        audioToSpeak = "交通"
    ),

    Exercise(
        id = "u82_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kedua sisi jalan tua itu berjejer banyak kedai kuliner tradisional.",
        targetHanzi = "那 条 老 街道 两边 有 很多 特色 小店 。",
        targetPinyin = "Nà tiáo lǎo jiēdào liǎngbiān yǒu hěnduō tèsè xiǎodiàn .",
        wordChips = listOf("那:Nà", "条:tiáo", "老:lǎo", "街道:jiēdào", "两边:liǎngbiān", "有:yǒu", "很多:hěnduō", "特色:tèsè", "小店:xiǎodiàn", "。:."),
        correctAnswer = "那,条,老,街道,两边,有,很多,特色,小店,。",
        illustrationRes = 0,
        audioToSpeak = "那条老街道两边有很多特色小店。"
    ),

    Exercise(
        id = "u82_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 住 的 小区 附近 交通 非常 便利 。",
        targetPinyin = "Wǒmen zhù de xiǎoqū fùjìn jiāotōng fēicháng biànlì .",
        targetTranslation = "Transportasi di sekitar komplek tempat tinggal kami sangat strategis.",
        correctAnswer = "Wǒmen zhù de xiǎoqū fùjìn jiāotōng fēicháng biànlì .\n我们 住 的 小区 附近 交通 非常 便利 。",
        options = listOf(
            "Wǒmen zhù de xiǎoqū fùjìn jiāotōng fēicháng biànlì .\n我们 住 的 小区 附近 交通 非常 便利 。",
            "Gēge xǐhuan zài zhōumò gēn péngyou qù páshān .\n哥哥 喜欢 在 周末 跟 朋友 去 爬山 。",
            "Zhè jiàn dàyī bùjǐn nuǎnhuo érqiě fēicháng shíshàng .\n这 件 大衣 不仅 暖和 而且 非常 时尚 。"
        ),
        audioToSpeak = "我们住的小区附近交通非常便利。"
    ),

    Exercise(
        id = "u82_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街道",
        targetPinyin = "jiēdào",
        targetTranslation = "jalan kota",
        correctAnswer = "jalan kota",
        audioToSpeak = "街道",
        pictureOptions = listOf(
            PictureOption("u82_s3_p1_opt7_1", "jalan kota", "", R.drawable.art_pos_front, true),
            PictureOption("u82_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u82_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u82_s3_p1_opt7_4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u82_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan kota",
        sentenceWithBlank = "街道 (________)",
        targetHanzi = "街道",
        targetPinyin = "jiēdào",
        correctAnswer = "jiedao",
        keyboardKeys = listOf("j", "i", "e", "d", "a", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "街道"
    ),

    Exercise(
        id = "u82_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari lampu di sepanjang jalan kota menyala terang sekali.",
        targetHanzi = "晚上 街道 上 的 灯光 非常 明亮 。",
        targetPinyin = "Wǎnshang jiēdào shàng de dēngguāng fēicháng míngliàng .",
        wordChips = listOf("晚上:Wǎnshang", "街道:jiēdào", "上:shàng", "的:de", "灯光:dēngguāng", "非常:fēicháng", "明亮:míngliàng", "。:."),
        correctAnswer = "晚上,街道,上,的,灯光,非常,明亮,。",
        audioToSpeak = "晚上街道上的灯光非常明亮。"
    ),

    Exercise(
        id = "u82_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s3_p1_m10_1", "交通", "jiāotōng", "transportasi"),
            MatchPairItem("u82_s3_p1_m10_2", "街道", "jiēdào", "jalanan"),
            MatchPairItem("u82_s3_p1_m10_3", "便利", "biànlì", "praktis / strategis"),
            MatchPairItem("u82_s3_p1_m10_4", "明亮", "míngliàng", "terang benderang")
        )
    )
)

val bab82Stage3Part2Exercises = listOf(
    Exercise(
        id = "u82_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快餐",
        targetPinyin = "kuàicān",
        targetTranslation = "makanan cepat saji",
        correctAnswer = "makanan cepat saji",
        audioToSpeak = "快餐",
        pictureOptions = listOf(
            PictureOption("u82_s3_p2_opt1_1", "makanan cepat saji", "", R.drawable.art_action_eat, true),
            PictureOption("u82_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u82_s3_p2_opt1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u82_s3_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u82_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun makanan cepat saji praktis, jangan sering memakannya.",
        targetHanzi = "快餐 虽然 方便 ， 但是 不宜 经常 吃 。",
        targetPinyin = "Kuàicān suīrán fāngbiàn , dànshì bùyí jīngcháng chī .",
        wordChips = listOf("快餐:Kuàicān", "虽然:suīrán", "方便:fāngbiàn", "，:,", "但是:dànshì", "不宜:bùyí", "经常:jīngcháng", "吃:chī", "。:."),
        correctAnswer = "快餐,虽然,方便,，,但是,不宜,经常,吃,。",
        audioToSpeak = "快餐虽然方便，但是不宜经常吃。"
    ),

    Exercise(
        id = "u82_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s3_p2_m3_1", "快餐", "kuàicān", "makanan cepat saji"),
            MatchPairItem("u82_s3_p2_m3_2", "快速", "kuàisù", "cepat / pesat"),
            MatchPairItem("u82_s3_p2_m3_3", "健康", "jiànkāng", "kesehatan"),
            MatchPairItem("u82_s3_p2_m3_4", "通道", "tōngdào", "jalur / lorong")
        )
    ),

    Exercise(
        id = "u82_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan cepat saji",
        sentenceWithBlank = "快餐 (________)",
        targetHanzi = "快餐",
        targetPinyin = "kuàicān",
        correctAnswer = "kuaican",
        keyboardKeys = listOf("k", "u", "a", "i", "c", "n", "e", "o", "g", "b", "d", "h"),
        audioToSpeak = "快餐"
    ),

    Exercise(
        id = "u82_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jaringan transportasi modern berkembang dengan sangat pesat.",
        targetHanzi = "现代 交通 网络 正在 快速 发展 。",
        targetPinyin = "Xiàndài jiāotōng wǎngluò zhèngzài kuàisù fāzhǎn .",
        wordChips = listOf("现代:Xiàndài", "交通:jiāotōng", "网络:wǎngluò", "正在:zhèngzài", "快速:kuàisù", "发展:fāzhǎn", "。:."),
        correctAnswer = "现代,交通,网络,正在,快速,发展,。",
        illustrationRes = 0,
        audioToSpeak = "现代交通网络正在快速发展。"
    ),

    Exercise(
        id = "u82_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "赶 时间 时 ， 旅客 经常 在 车站 买 一 份 快餐 。",
        targetPinyin = "Gǎn shíjiān shí , lǚkè jīngcháng zài chēzhàn mǎi yí fèn kuàicān .",
        targetTranslation = "Saat terburu-buru, pelancong sering membeli seporsi makanan cepat saji di stasiun.",
        correctAnswer = "Gǎn shíjiān shí , lǚkè jīngcháng zài chēzhàn mǎi yí fèn kuàicān .\n赶 时间 时 ， 旅客 经常 在 车站 买 一 份 快餐 。",
        options = listOf(
            "Gǎn shíjiān shí , lǚkè jīngcháng zài chēzhàn mǎi yí fèn kuàicān .\n赶 时间 时 ， 旅客 经常 在 车站 买 一 份 快餐 。",
            "Māma zài yángtái shàng zhòng le hěnduō piàoliang de huā .\n妈妈 在 阳台 上 种 了 很多 漂亮 的 花 。",
            "Zuótiān xiàwǔ wǒmen bān jǔxíng le yì chǎng lánqiúsài .\n昨天 下午 我们 班 举行 了 一 场 篮球赛 。"
        ),
        audioToSpeak = "赶时间时，旅客经常在车站买一份快餐。"
    ),

    Exercise(
        id = "u82_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快速",
        targetPinyin = "kuàisù",
        targetTranslation = "cepat / kilat",
        correctAnswer = "cepat / kilat",
        audioToSpeak = "快速",
        pictureOptions = listOf(
            PictureOption("u82_s3_p2_opt7_1", "cepat / kilat", "", R.drawable.art_sport_running, true),
            PictureOption("u82_s3_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u82_s3_p2_opt7_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u82_s3_p2_opt7_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u82_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cepat / berkecepatan tinggi",
        sentenceWithBlank = "快速 (________)",
        targetHanzi = "快速",
        targetPinyin = "kuàisù",
        correctAnswer = "kuaisu",
        keyboardKeys = listOf("k", "u", "a", "i", "s", "e", "o", "n", "g", "b", "d", "h"),
        audioToSpeak = "快速"
    ),

    Exercise(
        id = "u82_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil ambulans melaju dengan cepat melewati jalur khusus.",
        targetHanzi = "救护车 正在 沿着 快速 通道 前进 。",
        targetPinyin = "Jiùhùchē zhèngzài yánzhe kuàisù tōngdào qiánjìn .",
        wordChips = listOf("救护车:Jiùhùchē", "正在:zhèngzài", "沿着:yánzhe", "快速:kuàisù", "通道:tōngdào", "前进:qiánjìn", "。:."),
        correctAnswer = "救护车,正在,沿着,快速,通道,前进,。",
        audioToSpeak = "救护车正在沿着快速通道前进。"
    ),

    Exercise(
        id = "u82_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s3_p2_m10_1", "快餐", "kuàicān", "sajian cepat"),
            MatchPairItem("u82_s3_p2_m10_2", "快速", "kuàisù", "cepat / kilat"),
            MatchPairItem("u82_s3_p2_m10_3", "车站", "chēzhàn", "stasiun"),
            MatchPairItem("u82_s3_p2_m10_4", "发展", "fāzhǎn", "berkembang")
        )
    )
)
