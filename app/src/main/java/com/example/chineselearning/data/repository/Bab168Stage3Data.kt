package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage3Part1Exercises = listOf(
    Exercise(
        id = "u168_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公平",
        targetPinyin = "gōngpíng",
        targetTranslation = "adil",
        correctAnswer = "adil",
        audioToSpeak = "公平",
        pictureOptions = listOf(
            PictureOption("u168_s3_p1_opt1_1", "adil", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u168_s3_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u168_s3_p1_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u168_s3_p1_opt1_4", "baju", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u168_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规律",
        targetPinyin = "guīlǜ",
        targetTranslation = "pola teratur / hukum alam",
        correctAnswer = "pola teratur / hukum alam",
        audioToSpeak = "规律",
        pictureOptions = listOf(
            PictureOption("u168_s3_p1_opt2_1", "pola teratur / hukum alam", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u168_s3_p1_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u168_s3_p1_opt2_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u168_s3_p1_opt2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),

    Exercise(
        id = "u168_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s3_p1_m3_1", "公平", "gōngpíng", "adil"),
            MatchPairItem("u168_s3_p1_m3_2", "规律", "guīlǜ", "pola teratur / hukum alam"),
            MatchPairItem("u168_s3_p1_m3_3", "规模", "guīmó", "skala / ukuran"),
            MatchPairItem("u168_s3_p1_m3_4", "规则", "guīzé", "aturan / peraturan")
        )
    ),

    Exercise(
        id = "u168_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adil",
        sentenceWithBlank = "公平 (________)",
        targetHanzi = "公平",
        targetPinyin = "gōngpíng",
        correctAnswer = "gongping",
        keyboardKeys = listOf("g", "o", "n", "p", "i", "u", "l", "m", "z", "e", "a", "s"),
        audioToSpeak = "公平"
    ),

    Exercise(
        id = "u168_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pola teratur / hukum alam",
        sentenceWithBlank = "规律 (________)",
        targetHanzi = "规律",
        targetPinyin = "guīlǜ",
        correctAnswer = "guilu",
        keyboardKeys = listOf("g", "u", "i", "l", "o", "n", "p", "m", "z", "e", "a", "s"),
        audioToSpeak = "规律"
    ),

    Exercise(
        id = "u168_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 场 比赛 的 评分 标准 对 每 位 选手 都 很 公平 。",
        targetPinyin = "Zhè chǎng bǐsài de píngfēn biāozhǔn duì měi wèi xuǎnshǒu dōu hěn gōngpíng .",
        targetTranslation = "Standar penilaian kompetisi ini sangat adil bagi setiap peserta.",
        correctAnswer = "Standar penilaian kompetisi ini sangat adil bagi setiap peserta.",
        audioToSpeak = "这场比赛的评分标准对每位选手都很公平。",
        options = listOf(
            "Standar penilaian kompetisi ini sangat adil bagi setiap peserta.",
            "Pola hidup yang teratur sangat bermanfaat bagi kesehatan tubuh.",
            "Skala pameran buku internasional tahun ini jauh lebih besar.",
            "Semua peserta wajib membaca aturan lomba sebelum memulai."
        )
    ),

    Exercise(
        id = "u168_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "保持 规律 的 作息 习惯 有助于 提高 工作 效率 。",
        targetPinyin = "Bǎochí guīlǜ de zuòxī xíguàn yǒuzhùyú tígāo gōngzuò xiàolǜ .",
        targetTranslation = "Menjaga kebiasaan jadwal istirahat yang teratur membantu meningkatkan efisiensi kerja.",
        correctAnswer = "Menjaga kebiasaan jadwal istirahat yang teratur membantu meningkatkan efisiensi kerja.",
        illustrationRes = 0,
        audioToSpeak = "保持规律的作息习惯有助于提高工作效率。",
        options = listOf(
            "Menjaga kebiasaan jadwal istirahat yang teratur membantu meningkatkan efisiensi kerja.",
            "Persaingan yang adil mendorong inovasi di berbagai bidang.",
            "Perusahaan itu terus memperluas skala produksinya tahun ini.",
            "Aturan baru ini mulai diberlakukan sejak awal bulan depan."
        )
    ),

    Exercise(
        id = "u168_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang berhak mendapatkan kesempatan pendidikan yang adil.",
        targetHanzi = "每个 人 都 应该 享有 公平 的 教育 机会 。",
        targetPinyin = "Měigè rén dōu yīnggāi xiǎngyǒu gōngpíng de jiàoyù jīhuì .",
        wordChips = listOf("每个:Měigè", "人:rén", "都:dōu", "应该:yīnggāi", "享有:xiǎngyǒu", "公平:gōngpíng", "的:de", "教育:jiàoyù", "机会:jīhuì", "。:."),
        correctAnswer = "每个,人,都,应该,享有,公平,的,教育,机会,。",
        illustrationRes = 0,
        audioToSpeak = "每个人都应该享有公平的教育机会。"
    ),

    Exercise(
        id = "u168_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para ilmuwan berusaha menemukan hukum alam yang mengatur perubahan iklim.",
        targetHanzi = "科学家们 努力 寻找 气候 变化 的 自然 规律 。",
        targetPinyin = "Kēxuéjiāmen nǔlì xúnzhǎo qìhòu biànhuà de zìrán guīlǜ .",
        wordChips = listOf("科学家们:Kēxuéjiāmen", "努力:nǔlì", "寻找:xúnzhǎo", "气候:qìhòu", "变化:biànhuà", "的:de", "自然:zìrán", "规律:guīlǜ", "。:."),
        correctAnswer = "科学家们,努力,寻找,气候,变化,的,自然,规律,。",
        audioToSpeak = "科学家们努力寻找气候变化的自然规律。"
    ),

    Exercise(
        id = "u168_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hukum yang adil melindungi kepentingan bersama seluruh lapisan masyarakat.",
        targetHanzi = "公平 的 法律 保护 着 社会 各界 的 利益 。",
        targetPinyin = "Gōngpíng de fǎlǜ bǎohù zhe shèhuì gèjiè de lìyì .",
        wordChips = listOf("公平:Gōngpíng", "的:de", "法律:fǎlǜ", "保护:bǎohù", "着:zhe", "社会:shèhuì", "各界:gèjiè", "的:de", "利益:lìyì", "。:."),
        correctAnswer = "公平,的,法律,保护,着,社会,各界,的,利益,。",
        audioToSpeak = "公平的法律保护着社会各界的利益。"
    )
)

val bab168Stage3Part2Exercises = listOf(
    Exercise(
        id = "u168_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规模",
        targetPinyin = "guīmó",
        targetTranslation = "skala / ukuran",
        correctAnswer = "skala / ukuran",
        audioToSpeak = "规模",
        pictureOptions = listOf(
            PictureOption("u168_s3_p2_opt1_1", "skala / ukuran", "", R.drawable.art_shop_mall, true),
            PictureOption("u168_s3_p2_opt1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u168_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u168_s3_p2_opt1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u168_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规则",
        targetPinyin = "guīzé",
        targetTranslation = "aturan / peraturan",
        correctAnswer = "aturan / peraturan",
        audioToSpeak = "规则",
        pictureOptions = listOf(
            PictureOption("u168_s3_p2_opt2_1", "aturan / peraturan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s3_p2_opt2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u168_s3_p2_opt2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u168_s3_p2_opt2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u168_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s3_p2_m3_1", "规模", "guīmó", "skala / ukuran"),
            MatchPairItem("u168_s3_p2_m3_2", "规则", "guīzé", "aturan / peraturan"),
            MatchPairItem("u168_s3_p2_m3_3", "公平", "gōngpíng", "adil"),
            MatchPairItem("u168_s3_p2_m3_4", "规律", "guīlǜ", "pola teratur / hukum alam")
        )
    ),

    Exercise(
        id = "u168_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "skala / ukuran",
        sentenceWithBlank = "规模 (________)",
        targetHanzi = "规模",
        targetPinyin = "guīmó",
        correctAnswer = "guimo",
        keyboardKeys = listOf("g", "u", "i", "m", "o", "z", "e", "l", "n", "p", "a", "s"),
        audioToSpeak = "规模"
    ),

    Exercise(
        id = "u168_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aturan / peraturan",
        sentenceWithBlank = "规则 (________)",
        targetHanzi = "规则",
        targetPinyin = "guīzé",
        correctAnswer = "guize",
        keyboardKeys = listOf("g", "u", "i", "z", "e", "m", "o", "l", "n", "p", "a", "s"),
        audioToSpeak = "规则"
    ),

    Exercise(
        id = "u168_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 五 年 发展 ， 这 家 企业 的 规模 扩大 了 一 倍 。",
        targetPinyin = "Jīngguò wǔ nián fāzhǎn , zhè jiā qǐyè de guīmó kuòdà le yí bèi .",
        targetTranslation = "Setelah lima tahun berkembang, skala perusahaan ini bertambah dua kali lipat.",
        correctAnswer = "Setelah lima tahun berkembang, skala perusahaan ini bertambah dua kali lipat.",
        audioToSpeak = "经过五年发展，这家企业的规模扩大了一倍。",
        options = listOf(
            "Setelah lima tahun berkembang, skala perusahaan ini bertambah dua kali lipat.",
            "Mematuhi aturan permainan adalah sikap dasar setiap atlet.",
            "Setiap warga wajib memperlakukan sesama secara adil.",
            "Kita harus memahami pola belajar bahasa agar cepat mahir."
        )
    ),

    Exercise(
        id = "u168_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "无论是 谁 ， 在 公共 场所 都 必须 遵守 规则 。",
        targetPinyin = "Wúlùnshì shéi , zài gōnggòng chǎngsuǒ dōu bìxū zūnshǒu guīzé .",
        targetTranslation = "Siapa pun orangnya, di tempat umum wajib mematuhi peraturan.",
        correctAnswer = "Siapa pun orangnya, di tempat umum wajib mematuhi peraturan.",
        illustrationRes = 0,
        audioToSpeak = "无论是谁，在公共场所都必须遵守规则。",
        options = listOf(
            "Siapa pun orangnya, di tempat umum wajib mematuhi peraturan.",
            "Skala festival budaya tahun ini mencapai rekor tertinggi.",
            "Pembagian tugas tim harus dilakukan secara adil dan terbuka.",
            "Cuaca di daerah tropis memiliki pola musim yang jelas."
        )
    ),

    Exercise(
        id = "u168_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Skala perpustakaan universitas ini termasuk yang terbesar di seluruh provinsi.",
        targetHanzi = "这 所 大学 图书馆 的 规模 在 全省 数一数二 。",
        targetPinyin = "Zhè suǒ dàxué túshūguǎn de guīmó zài quánshěng shǔyīshǔ'èr .",
        wordChips = listOf("这:Zhè", "所:suǒ", "大学:dàxué", "图书馆:túshūguǎn", "的:de", "规模:guīmó", "在:zài", "全省:quánshěng", "数一数二:shǔyīshǔ'èr", "。:."),
        correctAnswer = "这,所,大学,图书馆,的,规模,在,全省,数一数二,。",
        illustrationRes = 0,
        audioToSpeak = "这所大学图书馆的规模在全省数一数二。"
    ),

    Exercise(
        id = "u168_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum pertandingan dimulai, wasit menjelaskan aturan utama dengan jelas.",
        targetHanzi = "比赛 开始 前 ， 裁判 清楚 地 说明 了 规则 。",
        targetPinyin = "Bǐsài kāishǐ qián , cáipàn qīngchu de shuōmíng le guīzé .",
        wordChips = listOf("比赛:Bǐsài", "开始:kāishǐ", "前:qián", "，:,", "裁判:cáipàn", "清楚:qīngchu", "地:de", "说明:shuōmíng", "了:le", "规则:guīzé", "。:."),
        correctAnswer = "比赛,开始,前,，,裁判,清楚,地,说明,了,规则,。",
        audioToSpeak = "比赛开始前，裁判清楚地说明了规则。"
    ),

    Exercise(
        id = "u168_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya dengan menaati peraturan lalu lintas kita dapat menjaga keselamatan bersama.",
        targetHanzi = "只有 遵守 交通 规则 ， 才能 保障 大家 的 安全 。",
        targetPinyin = "Zhǐyǒu zūnshǒu jiāotōng guīzé , cáinéng bǎozhàng dàjiā de ānquán .",
        wordChips = listOf("只有:Zhǐyǒu", "遵守:zūnshǒu", "交通:jiāotōng", "规则:guīzé", "，:,", "才能:cáinéng", "保障:bǎozhàng", "大家:dàjiā", "的:de", "安全:ānquán", "。:."),
        correctAnswer = "只有,遵守,交通,规则,，,才能,保障,大家,的,安全,。",
        audioToSpeak = "只有遵守交通规则，才能保障大家的安全。"
    )
)
