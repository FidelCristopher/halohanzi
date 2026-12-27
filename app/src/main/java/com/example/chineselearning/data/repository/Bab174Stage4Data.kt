package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage4Part1Exercises = listOf(
    Exercise(
        id = "u174_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "统一",
        targetPinyin = "tǒngyī",
        targetTranslation = "bersatu / seragam",
        correctAnswer = "bersatu / seragam",
        audioToSpeak = "统一",
        pictureOptions = listOf(
            PictureOption("u174_s4_p1_opt1_1", "bersatu / seragam", "", R.drawable.art_edu_school, true),
            PictureOption("u174_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u174_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u174_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中华",
        targetPinyin = "Zhōnghuá",
        targetTranslation = "Tionghoa / Tiongkok",
        correctAnswer = "Tionghoa / Tiongkok",
        audioToSpeak = "中华",
        pictureOptions = listOf(
            PictureOption("u174_s4_p1_opt2_1", "Tionghoa / Tiongkok", "", R.drawable.art_hobby_painting, true),
            PictureOption("u174_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u174_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u174_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u174_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s4_p1_m3_1", "统一", "tǒngyī", "bersatu / seragam"),
            MatchPairItem("u174_s4_p1_m3_2", "中华", "Zhōnghuá", "Tionghoa / Tiongkok"),
            MatchPairItem("u174_s4_p1_m3_3", "中华民族", "Zhōnghuá mínzú", "bangsa Tionghoa"),
            MatchPairItem("u174_s4_p1_m3_4", "中介", "zhōngjiè", "agen perantara")
        )
    ),

    Exercise(
        id = "u174_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersatu / seragam",
        sentenceWithBlank = "统一 (________)",
        targetHanzi = "统一",
        targetPinyin = "tǒngyī",
        correctAnswer = "tongyi",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "统一"
    ),

    Exercise(
        id = "u174_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tionghoa / Tiongkok",
        sentenceWithBlank = "中华 (________)",
        targetHanzi = "中华",
        targetPinyin = "Zhōnghuá",
        correctAnswer = "zhonghua",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "u", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "中华"
    ),

    Exercise(
        id = "u174_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "活动 当天 ， 所有 志愿者 都 穿 统一 的 服装 。",
        targetPinyin = "Huódòng dàngtiān , suǒyǒu zhìyuànzhě dōu chuān tǒngyī de fúzhuāng .",
        targetTranslation = "Pada hari acara, seluruh sukarelawan memakai pakaian yang seragam.",
        correctAnswer = "Pada hari acara, seluruh sukarelawan memakai pakaian yang seragam.",
        audioToSpeak = "活动当天，所有志愿者都穿统一的服装。",
        options = listOf(
            "Pada hari acara, seluruh sukarelawan memakai pakaian yang seragam.",
            "Kuliner Tionghoa sangat kaya rasa dan beragam.",
            "Bangsa Tionghoa memiliki sejarah peradaban ribuan tahun.",
            "Saya menemukan apartemen ini melalui agen perantara properti."
        )
    ),

    Exercise(
        id = "u174_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中华 美食 在 世界 各地 都 很 受 欢迎 。",
        targetPinyin = "Zhōnghuá měishí zài shìjiè gèdì dōu hěn shòu huānyíng .",
        targetTranslation = "Kuliner Tionghoa sangat digemari di berbagai penjuru dunia.",
        correctAnswer = "Kuliner Tionghoa sangat digemari di berbagai penjuru dunia.",
        illustrationRes = 0,
        audioToSpeak = "中华美食在世界各地都很受欢迎。",
        options = listOf(
            "Kuliner Tionghoa sangat digemari di berbagai penjuru dunia.",
            "Kami perlu menyamakan standar penilaian terlebih dahulu.",
            "Bangsa Tionghoa menjunjung tinggi nilai persatuan dan kerja keras.",
            "Agen perantara itu membantu kami mengurus kontrak sewa."
        )
    ),

    Exercise(
        id = "u174_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita diskusi dulu, usahakan mencapai pendapat yang seragam.",
        targetHanzi = "大家 先 讨论 一下 ， 争取 达成 统一 意见 。",
        targetPinyin = "Dàjiā xiān tǎolùn yíxià , zhēngqǔ dáchéng tǒngyī yìjiàn .",
        wordChips = listOf("大家:Dàjiā", "先:xiān", "讨论:tǎolùn", "一下:yíxià", "，:,", "争取:zhēngqǔ", "达成:dáchéng", "统一:tǒngyī", "意见:yìjiàn", "。:."),
        correctAnswer = "大家,先,讨论,一下,，,争取,达成,统一,意见,。",
        illustrationRes = 0,
        audioToSpeak = "大家先讨论一下，争取达成统一意见。"
    ),

    Exercise(
        id = "u174_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Budaya Tionghoa sangat luas dan mendalam, layak dinikmati pelan-pelan.",
        targetHanzi = "中华 文化 博大精深 ， 值得 细细 品味 。",
        targetPinyin = "Zhōnghuá wénhuà bódàjīngshēn , zhídé xìxì pǐnwèi .",
        wordChips = listOf("中华:Zhōnghuá", "文化:wénhuà", "博大精深:bódàjīngshēn", "，:,", "值得:zhídé", "细细:xìxì", "品味:pǐnwèi", "。:."),
        correctAnswer = "中华,文化,博大精深,，,值得,细细,品味,。",
        audioToSpeak = "中华文化博大精深，值得细细品味。"
    ),

    Exercise(
        id = "u174_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah mengatur kendaraan antar-jemput secara terpadu.",
        targetHanzi = "学校 统一 安排 了 接送 车辆 。",
        targetPinyin = "Xuéxiào tǒngyī ānpái le jiēsòng chēliàng .",
        wordChips = listOf("学校:Xuéxiào", "统一:tǒngyī", "安排:ānpái", "了:le", "接送:jiēsòng", "车辆:chēliàng", "。:."),
        correctAnswer = "学校,统一,安排,了,接送,车辆,。",
        audioToSpeak = "学校统一安排了接送车辆。"
    )
)

val bab174Stage4Part2Exercises = listOf(
    Exercise(
        id = "u174_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中华民族",
        targetPinyin = "Zhōnghuá mínzú",
        targetTranslation = "bangsa Tionghoa",
        correctAnswer = "bangsa Tionghoa",
        audioToSpeak = "中华民族",
        pictureOptions = listOf(
            PictureOption("u174_s4_p2_opt1_1", "bangsa Tionghoa", "", R.drawable.art_rel_care, true),
            PictureOption("u174_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u174_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u174_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u174_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中介",
        targetPinyin = "zhōngjiè",
        targetTranslation = "agen perantara",
        correctAnswer = "agen perantara",
        audioToSpeak = "中介",
        pictureOptions = listOf(
            PictureOption("u174_s4_p2_opt2_1", "agen perantara", "", R.drawable.art_person_guru, true),
            PictureOption("u174_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u174_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u174_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s4_p2_m3_1", "统一", "tǒngyī", "bersatu / seragam"),
            MatchPairItem("u174_s4_p2_m3_2", "中华", "Zhōnghuá", "Tionghoa / Tiongkok"),
            MatchPairItem("u174_s4_p2_m3_3", "中华民族", "Zhōnghuá mínzú", "bangsa Tionghoa"),
            MatchPairItem("u174_s4_p2_m3_4", "中介", "zhōngjiè", "agen perantara")
        )
    ),

    Exercise(
        id = "u174_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangsa Tionghoa",
        sentenceWithBlank = "中华民族 (________)",
        targetHanzi = "中华民族",
        targetPinyin = "Zhōnghuá mínzú",
        correctAnswer = "zhonghuaminzu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "u", "a", "m", "i", "e", "s", "t"),
        audioToSpeak = "中华民族"
    ),

    Exercise(
        id = "u174_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agen perantara",
        sentenceWithBlank = "中介 (________)",
        targetHanzi = "中介",
        targetPinyin = "zhōngjiè",
        correctAnswer = "zhongjie",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "e", "a", "u", "s", "t"),
        audioToSpeak = "中介"
    ),

    Exercise(
        id = "u174_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "勤劳 勇敢 是 中华民族 的 优良 传统 。",
        targetPinyin = "Qínláo yǒnggǎn shì Zhōnghuámínzú de yōuliáng chuántǒng .",
        targetTranslation = "Rajin dan berani adalah tradisi luhur bangsa Tionghoa.",
        correctAnswer = "Rajin dan berani adalah tradisi luhur bangsa Tionghoa.",
        audioToSpeak = "勤劳勇敢是中华民族的优良传统。",
        options = listOf(
            "Rajin dan berani adalah tradisi luhur bangsa Tionghoa.",
            "Sewa rumah lewat agen perantara memang lebih praktis.",
            "Seluruh cabang toko memakai logo yang seragam.",
            "Kaligrafi adalah salah satu permata budaya Tionghoa."
        )
    ),

    Exercise(
        id = "u174_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "通过 正规 中介 租房 会 更 省心 。",
        targetPinyin = "Tōngguò zhèngguī zhōngjiè zūfáng huì gèng shěngxīn .",
        targetTranslation = "Menyewa rumah melalui agen perantara resmi akan lebih tenang.",
        correctAnswer = "Menyewa rumah melalui agen perantara resmi akan lebih tenang.",
        illustrationRes = 0,
        audioToSpeak = "通过正规中介租房会更省心。",
        options = listOf(
            "Menyewa rumah melalui agen perantara resmi akan lebih tenang.",
            "Bangsa Tionghoa terdiri dari banyak kelompok etnis.",
            "Harga tiket semua zona sudah disatukan.",
            "Ia sedang mempelajari sejarah peradaban Tionghoa."
        )
    ),

    Exercise(
        id = "u174_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungai Kuning disebut sebagai sungai ibu bangsa Tionghoa.",
        targetHanzi = "黄河 被 称为 中华民族 的 母亲河 。",
        targetPinyin = "Huánghé bèi chēngwéi Zhōnghuámínzú de mǔqīnhé .",
        wordChips = listOf("黄河:Huánghé", "被:bèi", "称为:chēngwéi", "中华民族:Zhōnghuámínzú", "的:de", "母亲河:mǔqīnhé", "。:."),
        correctAnswer = "黄河,被,称为,中华民族,的,母亲河,。",
        illustrationRes = 0,
        audioToSpeak = "黄河被称为中华民族的母亲河。"
    ),

    Exercise(
        id = "u174_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menghubungi sebuah agen properti untuk melihat rumah.",
        targetHanzi = "我 联系 了 一 家 房产 中介 看 房子 。",
        targetPinyin = "Wǒ liánxì le yì jiā fángchǎn zhōngjiè kàn fángzi .",
        wordChips = listOf("我:Wǒ", "联系:liánxì", "了:le", "一:yì", "家:jiā", "房产:fángchǎn", "中介:zhōngjiè", "看:kàn", "房子:fángzi", "。:."),
        correctAnswer = "我,联系,了,一,家,房产,中介,看,房子,。",
        audioToSpeak = "我联系了一家房产中介看房子。"
    ),

    Exercise(
        id = "u174_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menandatangani kontrak harus menanyakan biaya agen dengan jelas.",
        targetHanzi = "签 合同 前 要 问 清楚 中介 费用 。",
        targetPinyin = "Qiān hétong qián yào wèn qīngchu zhōngjiè fèiyòng .",
        wordChips = listOf("签:Qiān", "合同:hétong", "前:qián", "要:yào", "问:wèn", "清楚:qīngchu", "中介:zhōngjiè", "费用:fèiyòng", "。:."),
        correctAnswer = "签,合同,前,要,问,清楚,中介,费用,。",
        audioToSpeak = "签合同前要问清楚中介费用。"
    )
)
