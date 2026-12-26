package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 118 (New HSK 5) — Stage 5: 土豆, 意味着, 油条, 玉米
val bab118Stage5Part1Exercises = listOf(
    Exercise(
        id = "u118_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土豆",
        targetPinyin = "tǔdòu",
        targetTranslation = "kentang",
        correctAnswer = "kentang",
        audioToSpeak = "土豆",
        pictureOptions = listOf(
            PictureOption("u118_s5_p1_q1_o_1", "kentang", "", R.drawable.art_food_bread, true),
            PictureOption("u118_s5_p1_q1_o_2", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u118_s5_p1_q1_o_3", "air putih", "", R.drawable.art_food_water, false),
            PictureOption("u118_s5_p1_q1_o_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u118_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意味着",
        targetPinyin = "yìwèizhe",
        targetTranslation = "berarti / menandakan",
        correctAnswer = "berarti / menandakan",
        audioToSpeak = "意味着",
        pictureOptions = listOf(
            PictureOption("u118_s5_p1_q2_o_1", "berarti / menandakan", "", R.drawable.art_log_question, true),
            PictureOption("u118_s5_p1_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u118_s5_p1_q2_o_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u118_s5_p1_q2_o_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u118_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s5_p1_q3_1", "土豆", "tǔdòu", "kentang"),
            MatchPairItem("u118_s5_p1_q3_2", "意味着", "yìwèizhe", "berarti / menandakan"),
            MatchPairItem("u118_s5_p1_q3_3", "丝", "sī", "irisan tipis"),
            MatchPairItem("u118_s5_p1_q3_4", "开始", "kāishǐ", "permulaan")
        )
    ),

    Exercise(
        id = "u118_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kentang",
        sentenceWithBlank = "土豆 (________)",
        targetHanzi = "土豆",
        targetPinyin = "tǔdòu",
        correctAnswer = "tudou",
        keyboardKeys = listOf("t", "u", "d", "o", "a", "e", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "土豆"
    ),

    Exercise(
        id = "u118_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berarti / menandakan",
        sentenceWithBlank = "意味着 (________)",
        targetHanzi = "意味着",
        targetPinyin = "yìwèizhe",
        correctAnswer = "yiweizhe",
        keyboardKeys = listOf("y", "i", "w", "e", "z", "h", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "意味着"
    ),

    Exercise(
        id = "u118_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "酸辣 土豆 丝 是 一 道 深受 大家 喜爱 的 家常菜",
        targetPinyin = "Suānlà tǔdòu sī shì yí dào shēnshòu dàjiā xǐ'ài de jiāchángcài",
        targetTranslation = "Tumis irisan kentang asam pedas adalah masakan rumahan yang sangat digemari.",
        options = listOf(
            "Tumis irisan kentang asam pedas adalah masakan rumahan yang sangat digemari.",
            "Sup jagung manis hangat adalah hidangan pembuka yang cocok untuk anak-anak.",
            "Nasi goreng sayuran segar adalah menu makan siang yang praktis dan lezat.",
            "Teh melati dingin adalah minuman penyegar favorit saat musim panas tiba."
        ),
        correctAnswer = "Tumis irisan kentang asam pedas adalah masakan rumahan yang sangat digemari.",
        audioToSpeak = "酸辣土豆丝是一道深受大家喜爱的家常菜。"
    ),

    Exercise(
        id = "u118_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "毕业 不仅 意味着 结束 更 意味着 全新 的 开始",
        targetPinyin = "Bìyè bùjǐn yìwèizhe jiéshù gèng yìwèizhe quánxīn de kāishǐ",
        targetTranslation = "Kelulusan bukan hanya berarti akhir, melainkan menandakan awal yang baru.",
        options = listOf(
            "Kelulusan bukan hanya berarti akhir, melainkan menandakan awal yang baru.",
            "Liburan panjang bukan hanya waktu bersantai, melainkan kesempatan belajar hal baru.",
            "Kesalahan kecil bukan alasan menyerah, melainkan pelajaran berharga untuk maju.",
            "Persahabatan sejati bukan sekadar kata manis, melainkan dukungan di saat sulit."
        ),
        correctAnswer = "Kelulusan bukan hanya berarti akhir, melainkan menandakan awal yang baru.",
        audioToSpeak = "毕业不仅意味着结束更意味着全新的开始。"
    ),

    Exercise(
        id = "u118_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "牛肉 炖 土豆 既 下饭 又 充满 家乡 味道",
        targetPinyin = "Niúròu dùn tǔdòu jì xiàfàn yòu chōngmǎn jiāxiāng wèidào",
        targetTranslation = "Semur daging sapi kentang nikmat dimakan dengan nasi dan penuh rasa kampung halaman.",
        sentenceWithBlank = "Semur daging sapi ________ nikmat dimakan dengan nasi dan penuh rasa kampung halaman.",
        options = listOf("kentang", "bensin", "bahan ajar", "sentimeter"),
        correctAnswer = "kentang",
        audioToSpeak = "牛肉炖土豆既下饭又充满家乡味道。"
    ),

    Exercise(
        id = "u118_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Awan gelap di langit menandakan hujan lebat akan segera turun.",
        targetHanzi = "乌云 意味着 马上 要 下雨 了",
        targetPinyin = "Wūyún yìwèizhe mǎshàng yào xiàyǔ le",
        wordChips = listOf("乌云:Wūyún", "意味着:yìwèizhe", "马上:mǎshàng", "要:yào", "下雨:xiàyǔ", "了:le"),
        correctAnswer = "乌云,意味着,马上,要,下雨,了",
        illustrationRes = 0,
        audioToSpeak = "乌云意味着马上要下雨了。"
    ),

    Exercise(
        id = "u118_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kentang dapat diolah dengan cara direbus, ditumis, maupun dipanggang.",
        targetHanzi = "土豆 可以 煮 也 可以 炒",
        targetPinyin = "Tǔdòu kěyǐ zhǔ yě kěyǐ chǎo",
        wordChips = listOf("土豆:Tǔdòu", "可以:kěyǐ", "煮:zhǔ", "也:yě", "可以:kěyǐ", "炒:chǎo"),
        correctAnswer = "土豆,可以,煮,也,可以,炒",
        audioToSpeak = "土豆可以煮也可以炒。"
    )
)

val bab118Stage5Part2Exercises = listOf(
    Exercise(
        id = "u118_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "油条",
        targetPinyin = "yóutiáo",
        targetTranslation = "cakwe",
        correctAnswer = "cakwe",
        audioToSpeak = "油条",
        pictureOptions = listOf(
            PictureOption("u118_s5_p2_q1_o_1", "cakwe", "", R.drawable.art_action_eat, true),
            PictureOption("u118_s5_p2_q1_o_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u118_s5_p2_q1_o_3", "membaca", "", R.drawable.art_edu_study, false),
            PictureOption("u118_s5_p2_q1_o_4", "ujian", "", R.drawable.art_edu_exam_test, false)
        )
    ),

    Exercise(
        id = "u118_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玉米",
        targetPinyin = "yùmǐ",
        targetTranslation = "jagung",
        correctAnswer = "jagung",
        audioToSpeak = "玉米",
        pictureOptions = listOf(
            PictureOption("u118_s5_p2_q2_o_1", "jagung", "", R.drawable.art_weather_sunny, true),
            PictureOption("u118_s5_p2_q2_o_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u118_s5_p2_q2_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u118_s5_p2_q2_o_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u118_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s5_p2_q3_1", "油条", "yóutiáo", "cakwe"),
            MatchPairItem("u118_s5_p2_q3_2", "玉米", "yùmǐ", "jagung"),
            MatchPairItem("u118_s5_p2_q3_3", "金黄", "jīnhuáng", "kuning keemasan"),
            MatchPairItem("u118_s5_p2_q3_4", "香脆", "xiāngcuì", "harum renyah")
        )
    ),

    Exercise(
        id = "u118_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cakwe",
        sentenceWithBlank = "油条 (________)",
        targetHanzi = "油条",
        targetPinyin = "yóutiáo",
        correctAnswer = "youtiao",
        keyboardKeys = listOf("y", "o", "u", "t", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "油条"
    ),

    Exercise(
        id = "u118_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jagung",
        sentenceWithBlank = "玉米 (________)",
        targetHanzi = "玉米",
        targetPinyin = "yùmǐ",
        correctAnswer = "yumi",
        keyboardKeys = listOf("y", "u", "m", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "玉米"
    ),

    Exercise(
        id = "u118_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 出锅 的 油条 金黄 酥脆 配 豆浆 绝配",
        targetPinyin = "Gāng chūguō de yóutiáo jīnhuáng sūcuì pèi dòujiāng juépèi",
        targetTranslation = "Cakwe yang baru diangkat dari wajan kuning renyah, paduan sempurna dengan susu kedelai.",
        options = listOf(
            "Cakwe yang baru diangkat dari wajan kuning renyah, paduan sempurna dengan susu kedelai.",
            "Beras merah yang baru ditanak sangat pulen, cocok disantap dengan tumis sayur.",
            "Jagung manis yang baru direbus sangat harum, enak dinikmati saat sore hari.",
            "Tahu sutera yang baru dikukus sangat lembut, nikmat disajikan dengan kecap asin."
        ),
        correctAnswer = "Cakwe yang baru diangkat dari wajan kuning renyah, paduan sempurna dengan susu kedelai.",
        audioToSpeak = "刚出锅的油条金黄酥脆配豆浆绝配。"
    ),

    Exercise(
        id = "u118_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农田 里 成熟 的 玉米 颗粒 饱满 颜色 金黄",
        targetPinyin = "Nóngtián lǐ chéngshú de yùmǐ kēlì bǎomǎn yánsè jīnhuáng",
        targetTranslation = "Jagung yang matang di ladang bijinya penuh berisi dan berwarna kuning keemasan.",
        options = listOf(
            "Jagung yang matang di ladang bijinya penuh berisi dan berwarna kuning keemasan.",
            "Bunga matahari di taman kota kelopaknya mekar lebar menghadap sinar pagi.",
            "Daun bambu di lereng gunung warnanya hijau segar setelah diguyur hujan.",
            "Buah jeruk di kebun desa rasanya manis segar saat dipetik langsung."
        ),
        correctAnswer = "Jagung yang matang di ladang bijinya penuh berisi dan berwarna kuning keemasan.",
        audioToSpeak = "农田里成熟的玉米颗粒饱满颜色金黄。"
    ),

    Exercise(
        id = "u118_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚上 我 煮 了 两 根 香甜 软糯 的 玉米",
        targetPinyin = "Wǎnshang wǒ zhǔ le liǎng gēn xiāngtián ruǎnnuò de yùmǐ",
        targetTranslation = "Malam ini saya merebus dua tongkol jagung yang manis dan lembut.",
        sentenceWithBlank = "Malam ini saya merebus dua tongkol ________ yang manis dan lembut.",
        options = listOf("jagung", "tahu", "bensin", "postur"),
        correctAnswer = "jagung",
        audioToSpeak = "晚上我煮了两根香甜软糯的玉米。"
    ),

    Exercise(
        id = "u118_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek suka membeli dua potong cakwe hangat setiap pagi.",
        targetHanzi = "爷爷 早上 买 了 两 根 油条",
        targetPinyin = "Yéye zǎoshang mǎi le liǎng gēn yóutiáo",
        wordChips = listOf("爷爷:Yéye", "早上:zǎoshang", "买:mǎi", "了:le", "两:liǎng", "根:gēn", "油条:yóutiáo"),
        correctAnswer = "爷爷,早上,买,了,两,根,油条",
        illustrationRes = 0,
        audioToSpeak = "爷爷早上买了两根油条。"
    ),

    Exercise(
        id = "u118_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sup jagung manis dan wortel adalah hidangan favorit adik.",
        targetHanzi = "甜 玉米 汤 既 香甜 又 营养",
        targetPinyin = "Tián yùmǐ tāng jì xiāngtián yòu yíngyǎng",
        wordChips = listOf("甜:Tián", "玉米:yùmǐ", "汤:tāng", "既:jì", "香甜:xiāngtián", "又:yòu", "营养:yíngyǎng"),
        correctAnswer = "甜,玉米,汤,既,香甜,又,营养",
        audioToSpeak = "甜玉米汤既香甜又营养。"
    )
)
