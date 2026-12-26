package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 131 (New HSK 5) — Stage 3: 力量, 平静, 情感, 情绪
val bab131Stage3Part1Exercises = listOf(
    Exercise(
        id = "u131_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力量",
        targetPinyin = "lìliàng",
        targetTranslation = "kekuatan / daya",
        correctAnswer = "kekuatan / daya",
        audioToSpeak = "力量",
        pictureOptions = listOf(
            PictureOption("u131_s3_p1_q1_o_1", "kekuatan / daya", "", R.drawable.art_sport_fitness, true),
            PictureOption("u131_s3_p1_q1_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u131_s3_p1_q1_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u131_s3_p1_q1_o_4", "koper", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u131_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平静",
        targetPinyin = "píngjìng",
        targetTranslation = "tenang / damai",
        correctAnswer = "tenang / damai",
        audioToSpeak = "平静",
        pictureOptions = listOf(
            PictureOption("u131_s3_p1_q2_o_1", "tenang / damai", "", R.drawable.art_weather_sunny, true),
            PictureOption("u131_s3_p1_q2_o_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u131_s3_p1_q2_o_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u131_s3_p1_q2_o_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u131_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s3_p1_q3_1", "力量", "lìliàng", "kekuatan / daya"),
            MatchPairItem("u131_s3_p1_q3_2", "平静", "píngjìng", "tenang / damai"),
            MatchPairItem("u131_s3_p1_q3_3", "鼓舞", "gǔwǔ", "menyemangati"),
            MatchPairItem("u131_s3_p1_q3_4", "湖面", "húmiàn", "permukaan danau")
        )
    ),

    Exercise(
        id = "u131_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekuatan / daya",
        sentenceWithBlank = "力量 (________)",
        targetHanzi = "力量",
        targetPinyin = "lìliàng",
        correctAnswer = "liliang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "力量"
    ),

    Exercise(
        id = "u131_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / damai",
        sentenceWithBlank = "平静 (________)",
        targetHanzi = "平静",
        targetPinyin = "píngjìng",
        correctAnswer = "pingjing",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "平静"
    ),

    Exercise(
        id = "u131_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 一 句 温暖 的 鼓励 给 了 我 前行 的 力量",
        targetPinyin = "Péngyou yí jù wēnnuǎn de gǔlì gěi le wǒ qiánxíng de lìliàng",
        targetTranslation = "Sepatah kata semangat yang hangat dari teman memberiku kekuatan untuk terus melangkah.",
        options = listOf(
            "Sepatah kata semangat yang hangat dari teman memberiku kekuatan untuk terus melangkah.",
            "Secangkir teh melati hangat di sore hari membuat suasana ruang tamu terasa nyaman.",
            "Sebuah catatan kecil di meja belajar mengingatkanku pada jadwal ujian besok.",
            "Sepasang sepatu lari baru membuat latihan pagi di taman terasa lebih ringan."
        ),
        correctAnswer = "Sepatah kata semangat yang hangat dari teman memberiku kekuatan untuk terus melangkah.",
        audioToSpeak = "朋友一句温暖的鼓励给了我前行的力量。"
    ),

    Exercise(
        id = "u131_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听 了 一会儿 轻音乐 后 我 紧张 的 心情 渐渐 平静 下来",
        targetPinyin = "Tīng le yíhuìr qīngyīnyuè hòu wǒ jǐnzhāng de xīnqíng jiànjiàn píngjìng xiàlái",
        targetTranslation = "Setelah mendengarkan musik lembut sebentar, perasaanku yang tegang perlahan menjadi tenang.",
        options = listOf(
            "Setelah mendengarkan musik lembut sebentar, perasaanku yang tegang perlahan menjadi tenang.",
            "Setelah berlatih menyusun kalimat setiap hari, tulisanku perlahan menjadi rapi.",
            "Setelah hujan turun selama satu jam, jalanan kota perlahan menjadi bersih.",
            "Setelah menyantap makan siang hangat, tenagaku perlahan pulih untuk rapat sore."
        ),
        correctAnswer = "Setelah mendengarkan musik lembut sebentar, perasaanku yang tegang perlahan menjadi tenang.",
        audioToSpeak = "听了一会儿轻音乐后我紧张的心情渐渐平静下来。"
    ),

    Exercise(
        id = "u131_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早晨 的 湖面 平静 得 像 一 面 镜子 倒映 着 蓝天",
        targetPinyin = "Zǎochén de húmiàn píngjìng de xiàng yí miàn jìngzi dàoyìng zhe lántiān",
        targetTranslation = "Permukaan danau pagi hari begitu tenang bagaikan cermin memantulkan langit biru.",
        sentenceWithBlank = "Permukaan danau pagi hari begitu ________ bagaikan cermin memantulkan langit biru.",
        options = listOf("tenang", "sengit", "mendesak", "ketat"),
        correctAnswer = "tenang",
        audioToSpeak = "早晨的湖面平静得像一面镜子倒映着蓝天。"
    ),

    Exercise(
        id = "u131_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persatuan dan kerja sama melahirkan kekuatan yang luar biasa besar.",
        targetHanzi = "团结 合作 能 产生 巨大 力量",
        targetPinyin = "Tuánjié hézuò néng chǎnshēng jùdà lìliàng",
        wordChips = listOf("团结:Tuánjié", "合作:hézuò", "能:néng", "产生:chǎnshēng", "巨大:jùdà", "力量:lìliàng"),
        correctAnswer = "团结,合作,能,产生,巨大,力量",
        illustrationRes = 0,
        audioToSpeak = "团结合作能产生巨大力量。"
    ),

    Exercise(
        id = "u131_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tarik napas pelan dan biarkan suasana hatimu kembali tenang.",
        targetHanzi = "放慢 呼吸 让 心情 恢复 平静",
        targetPinyin = "Fàngmàn hūxī ràng xīnqíng huīfù píngjìng",
        wordChips = listOf("放慢:Fàngmàn", "呼吸:hūxī", "让:ràng", "心情:xīnqíng", "恢复:huīfù", "平静:píngjìng"),
        correctAnswer = "放慢,呼吸,让,心情,恢复,平静",
        audioToSpeak = "放慢呼吸让心情恢复平静。"
    )
)

val bab131Stage3Part2Exercises = listOf(
    Exercise(
        id = "u131_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情感",
        targetPinyin = "qínggǎn",
        targetTranslation = "perasaan / emosi",
        correctAnswer = "perasaan / emosi",
        audioToSpeak = "情感",
        pictureOptions = listOf(
            PictureOption("u131_s3_p2_q1_o_1", "perasaan / emosi", "", R.drawable.art_rel_care, true),
            PictureOption("u131_s3_p2_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u131_s3_p2_q1_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u131_s3_p2_q1_o_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u131_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情绪",
        targetPinyin = "qíngxù",
        targetTranslation = "suasana hati",
        correctAnswer = "suasana hati",
        audioToSpeak = "情绪",
        pictureOptions = listOf(
            PictureOption("u131_s3_p2_q2_o_1", "suasana hati", "", R.drawable.art_body_face, true),
            PictureOption("u131_s3_p2_q2_o_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u131_s3_p2_q2_o_3", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u131_s3_p2_q2_o_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u131_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s3_p2_q3_1", "情感", "qínggǎn", "perasaan / emosi"),
            MatchPairItem("u131_s3_p2_q3_2", "情绪", "qíngxù", "suasana hati"),
            MatchPairItem("u131_s3_p2_q3_3", "交流", "jiāoliú", "berkomunikasi"),
            MatchPairItem("u131_s3_p2_q3_4", "调节", "tiáojié", "mengelola / menyeimbangkan")
        )
    ),

    Exercise(
        id = "u131_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perasaan / emosi",
        sentenceWithBlank = "情感 (________)",
        targetHanzi = "情感",
        targetPinyin = "qínggǎn",
        correctAnswer = "qinggan",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "情感"
    ),

    Exercise(
        id = "u131_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana hati",
        sentenceWithBlank = "情绪 (________)",
        targetHanzi = "情绪",
        targetPinyin = "qíngxù",
        correctAnswer = "qingxu",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "情绪"
    ),

    Exercise(
        id = "u131_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真诚 的 沟通 能 拉近 家人 之间 的 情感 距离",
        targetPinyin = "Zhēnchéng de gōutōng néng lājìn jiārén zhījiān de qínggǎn jùlí",
        targetTranslation = "Komunikasi yang tulus dapat mempererat jarak emosional antar anggota keluarga.",
        options = listOf(
            "Komunikasi yang tulus dapat mempererat jarak emosional antar anggota keluarga.",
            "Perencanaan yang cermat dapat mempercepat penyelesaian proyek kerja tim.",
            "Pemanasan yang cukup dapat mengurangi risiko cedera saat berolahraga.",
            "Pencahayaan yang baik dapat menjaga kesehatan mata saat membaca malam."
        ),
        correctAnswer = "Komunikasi yang tulus dapat mempererat jarak emosional antar anggota keluarga.",
        audioToSpeak = "真诚的沟通能拉近家人之间的情感距离。"
    ),

    Exercise(
        id = "u131_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学会 合理 调节 负面 情绪 是 保持 心理 健康 的 秘诀",
        targetPinyin = "Xuéhuì hélǐ tiáojié fùmiàn qíngxù shì bǎochí xīnlǐ jiànkāng de mìjué",
        targetTranslation = "Belajar mengelola suasana hati negatif dengan bijak adalah rahasia menjaga kesehatan mental.",
        options = listOf(
            "Belajar mengelola suasana hati negatif dengan bijak adalah rahasia menjaga kesehatan mental.",
            "Belajar mengatur jadwal belajar harian adalah cara efektif meraih nilai tinggi.",
            "Belajar memilih sayuran segar di pasar adalah bekal penting memasak hidangan sehat.",
            "Belajar membaca peta rute metro adalah keterampilan praktis saat berkunjung ke kota besar."
        ),
        correctAnswer = "Belajar mengelola suasana hati negatif dengan bijak adalah rahasia menjaga kesehatan mental.",
        audioToSpeak = "学会合理调节负面情绪是保持心理健康的秘诀。"
    ),

    Exercise(
        id = "u131_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到 压力 大 时 和 好友 倾诉 能 有效 舒缓 情绪",
        targetPinyin = "Yùdào yālì dà shí hé hǎoyǒu qīngsù néng yǒuxiào shūhuǎn qíngxù",
        targetTranslation = "Saat tekanan besar, bercerita kepada sahabat sangat efektif meredakan suasana hati.",
        sentenceWithBlank = "Saat tekanan besar, bercerita kepada sahabat sangat efektif meredakan ________.",
        options = listOf("suasana hati", "angpao", "kekuatan", "loker"),
        correctAnswer = "suasana hati",
        audioToSpeak = "遇到压力大时和好友倾诉能有效舒缓情绪。"
    ),

    Exercise(
        id = "u131_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Puisi indah ini mengungkapkan perasaan rindu yang dalam pada kampung halaman.",
        targetHanzi = "这 首 诗 表达 了 真挚 情感",
        targetPinyin = "Zhè shǒu shī biǎodá le zhēnzhì qínggǎn",
        wordChips = listOf("这:Zhè", "首:shǒu", "诗:shī", "表达:biǎodá", "了:le", "真挚:zhēnzhì", "情感:qínggǎn"),
        correctAnswer = "这,首,诗,表达,了,真挚,情感",
        illustrationRes = 0,
        audioToSpeak = "这首诗表达了真挚情感。"
    ),

    Exercise(
        id = "u131_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan mengambil keputusan penting ketika suasana hati sedang tidak stabil.",
        targetHanzi = "情绪 激动 时 别 急着 做 决定",
        targetPinyin = "Qíngxù jīdòng shí bié jízhe zuò juédìng",
        wordChips = listOf("情绪:Qíngxù", "激动:jīdòng", "时:shí", "别:bié", "急着:jízhe", "做:zuò", "决定:juédìng"),
        correctAnswer = "情绪,激动,时,别,急着,做,决定",
        audioToSpeak = "情绪激动时别急着做决定。"
    )
)
