package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 126 (New HSK 5) — Stage 2: 机构, 机器人, 肌肉, 建造
val bab126Stage2Part1Exercises = listOf(
    Exercise(
        id = "u126_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机构",
        targetPinyin = "jīgòu",
        targetTranslation = "lembaga / institusi",
        correctAnswer = "lembaga / institusi",
        audioToSpeak = "机构",
        pictureOptions = listOf(
            PictureOption("u126_s2_p1_q1_o_1", "lembaga / institusi", "", R.drawable.art_work_office, true),
            PictureOption("u126_s2_p1_q1_o_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u126_s2_p1_q1_o_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u126_s2_p1_q1_o_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u126_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机器人",
        targetPinyin = "jīqìrén",
        targetTranslation = "robot",
        correctAnswer = "robot",
        audioToSpeak = "机器人",
        pictureOptions = listOf(
            PictureOption("u126_s2_p1_q2_o_1", "robot", "", R.drawable.art_digi_internet, true),
            PictureOption("u126_s2_p1_q2_o_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u126_s2_p1_q2_o_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u126_s2_p1_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u126_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s2_p1_q3_1", "机构", "jīgòu", "lembaga / institusi"),
            MatchPairItem("u126_s2_p1_q3_2", "机器人", "jīqìrén", "robot"),
            MatchPairItem("u126_s2_p1_q3_3", "科研", "kēyán", "riset ilmiah"),
            MatchPairItem("u126_s2_p1_q3_4", "智能", "zhìnéng", "cerdas / pintar")
        )
    ),

    Exercise(
        id = "u126_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembaga / institusi",
        sentenceWithBlank = "机构 (________)",
        targetHanzi = "机构",
        targetPinyin = "jīgòu",
        correctAnswer = "jigou",
        keyboardKeys = listOf("j", "i", "g", "o", "u", "a", "e", "b", "d", "h", "l", "m"),
        audioToSpeak = "机构"
    ),

    Exercise(
        id = "u126_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "robot",
        sentenceWithBlank = "机器人 (________)",
        targetHanzi = "机器人",
        targetPinyin = "jīqìrén",
        correctAnswer = "jiqiren",
        keyboardKeys = listOf("j", "i", "q", "r", "e", "n", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "机器人"
    ),

    Exercise(
        id = "u126_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 医学 研究 机构 每年 发布 多 项 健康 报告",
        targetPinyin = "Zhè jiā yīxué yánjiū jīgòu měinián fābù duō xiàng jiànkāng bàogào",
        targetTranslation = "Lembaga riset medis ini setiap tahun menerbitkan berbagai laporan kesehatan.",
        options = listOf(
            "Lembaga riset medis ini setiap tahun menerbitkan berbagai laporan kesehatan.",
            "Perpustakaan pusat kota ini setiap pekan menggelar kelas membaca anak.",
            "Restoran vegetarian ini setiap musim menghadirkan menu sayuran baru.",
            "Komunitas lari ini setiap Minggu pagi berlatih bersama di stadion."
        ),
        correctAnswer = "Lembaga riset medis ini setiap tahun menerbitkan berbagai laporan kesehatan.",
        audioToSpeak = "这家医学研究机构每年发布多项健康报告。"
    ),

    Exercise(
        id = "u126_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现代 医疗 机器人 可以 协助 医生 完成 精细 手术",
        targetPinyin = "Xiàndài yīliáo jīqìrén kěyǐ xiézhù yīshēng wánchéng jīngxì shǒushù",
        targetTranslation = "Robot medis modern dapat membantu dokter menyelesaikan operasi presisi tinggi.",
        options = listOf(
            "Robot medis modern dapat membantu dokter menyelesaikan operasi presisi tinggi.",
            "Kamera satelit modern dapat memantau perubahan cuaca di seluruh samudra.",
            "Kereta cepat modern dapat menghubungkan dua kota besar dalam satu jam.",
            "Kamus digital modern dapat melafalkan kosakata dengan intonasi yang jelas."
        ),
        correctAnswer = "Robot medis modern dapat membantu dokter menyelesaikan operasi presisi tinggi.",
        audioToSpeak = "现代医疗机器人可以协助医生完成精细手术。"
    ),

    Exercise(
        id = "u126_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "家里 的 扫地 机器人 帮 我们 省下 了 不少 时间",
        targetPinyin = "Jiālǐ de sǎodì jīqìrén bāng wǒmen shěngxià le bùshǎo shíjiān",
        targetTranslation = "Robot penyapu lantai di rumah menghemat banyak waktu kami.",
        sentenceWithBlank = "________ penyapu lantai di rumah menghemat banyak waktu kami.",
        options = listOf("Robot", "Otot", "Batu", "Gigi"),
        correctAnswer = "Robot",
        audioToSpeak = "家里的扫地机器人帮我们省下了不少时间。"
    ),

    Exercise(
        id = "u126_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lembaga pelatihan bahasa ini memiliki pengajar yang sangat berpengalaman.",
        targetHanzi = "这家 培训 机构 师资 力量 雄厚",
        targetPinyin = "Zhèjiā péixùn jīgòu shīzī lìliàng xiónghòu",
        wordChips = listOf("这家:Zhèjiā", "培训:péixùn", "机构:jīgòu", "师资:shīzī", "力量:lìliàng", "雄厚:xiónghòu"),
        correctAnswer = "这家,培训,机构,师资,力量,雄厚",
        illustrationRes = 0,
        audioToSpeak = "这家培训机构师资力量雄厚。"
    ),

    Exercise(
        id = "u126_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Robot layanan di lobi hotel dapat mengantar barang ke kamar tamu.",
        targetHanzi = "智能 机器人 能 协助 人类 工作",
        targetPinyin = "Zhìnéng jīqìrén néng xiézhù rénlèi gōngzuò",
        wordChips = listOf("智能:Zhìnéng", "机器人:jīqìrén", "能:néng", "协助:xiézhù", "人类:rénlèi", "工作:gōngzuò"),
        correctAnswer = "智能,机器人,能,协助,人类,工作",
        audioToSpeak = "智能机器人能协助人类工作。"
    )
)

val bab126Stage2Part2Exercises = listOf(
    Exercise(
        id = "u126_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肌肉",
        targetPinyin = "jīròu",
        targetTranslation = "otot",
        correctAnswer = "otot",
        audioToSpeak = "肌肉",
        pictureOptions = listOf(
            PictureOption("u126_s2_p2_q1_o_1", "otot", "", R.drawable.art_sport_fitness, true),
            PictureOption("u126_s2_p2_q1_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u126_s2_p2_q1_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u126_s2_p2_q1_o_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u126_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建造",
        targetPinyin = "jiànzào",
        targetTranslation = "membangun",
        correctAnswer = "membangun",
        audioToSpeak = "建造",
        pictureOptions = listOf(
            PictureOption("u126_s2_p2_q2_o_1", "membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u126_s2_p2_q2_o_2", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u126_s2_p2_q2_o_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u126_s2_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u126_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s2_p2_q3_1", "肌肉", "jīròu", "otot"),
            MatchPairItem("u126_s2_p2_q3_2", "建造", "jiànzào", "membangun"),
            MatchPairItem("u126_s2_p2_q3_3", "拉伸", "lāshēn", "peregangan"),
            MatchPairItem("u126_s2_p2_q3_4", "桥梁", "qiáoliáng", "jembatan")
        )
    ),

    Exercise(
        id = "u126_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "otot",
        sentenceWithBlank = "肌肉 (________)",
        targetHanzi = "肌肉",
        targetPinyin = "jīròu",
        correctAnswer = "jirou",
        keyboardKeys = listOf("j", "i", "r", "o", "u", "a", "e", "b", "d", "g", "h", "l"),
        audioToSpeak = "肌肉"
    ),

    Exercise(
        id = "u126_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun",
        sentenceWithBlank = "建造 (________)",
        targetHanzi = "建造",
        targetPinyin = "jiànzào",
        correctAnswer = "jianzao",
        keyboardKeys = listOf("j", "i", "a", "n", "z", "o", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "建造"
    ),

    Exercise(
        id = "u126_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "剧烈 运动 之后 适当 拉伸 可以 缓解 肌肉 酸痛",
        targetPinyin = "Jùliè yùndòng zhīhòu shìdàng lāshēn kěyǐ huǎnjiě jīròu suāntòng",
        targetTranslation = "Setelah olahraga berat, peregangan secukupnya dapat meredakan nyeri otot.",
        options = listOf(
            "Setelah olahraga berat, peregangan secukupnya dapat meredakan nyeri otot.",
            "Setelah membaca lama, melihat tanaman hijau dapat merilekskan mata lelah.",
            "Setelah bekerja seharian, mandi air hangat dapat membantu tidur lebih lelap.",
            "Setelah makan siang, berjalan santai sebentar dapat membantu pencernaan."
        ),
        correctAnswer = "Setelah olahraga berat, peregangan secukupnya dapat meredakan nyeri otot.",
        audioToSpeak = "剧烈运动之后适当拉伸可以缓解肌肉酸痛。"
    ),

    Exercise(
        id = "u126_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工程师 们 历时 三 年 在 江面 上 建造 了 这 座 大桥",
        targetPinyin = "Gōngchéngshī men lìshí sān nián zài jiāngmiàn shang jiànzào le zhè zuò dàqiáo",
        targetTranslation = "Para insinyur memerlukan waktu tiga tahun untuk membangun jembatan besar di atas sungai ini.",
        options = listOf(
            "Para insinyur memerlukan waktu tiga tahun untuk membangun jembatan besar di atas sungai ini.",
            "Para arsitek merancang ulang taman budaya dengan jalur pejalan kaki yang rindang.",
            "Para peneliti mengumpulkan data iklim selama sepuluh tahun di wilayah pegunungan.",
            "Para seniman menyelesaikan lukisan dinding raksasa di aula utama stasiun kota."
        ),
        correctAnswer = "Para insinyur memerlukan waktu tiga tahun untuk membangun jembatan besar di atas sungai ini.",
        audioToSpeak = "工程师们历时三年在江面上建造了这座大桥。"
    ),

    Exercise(
        id = "u126_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "规律 的 力量 训练 有助于 增强 核心 肌肉 力量",
        targetPinyin = "Guīlǜ de lìliàng xùnliàn yǒuzhùyú zēngqiáng héxīn jīròu lìliàng",
        targetTranslation = "Latihan kekuatan secara teratur membantu meningkatkan kekuatan otot inti.",
        sentenceWithBlank = "Latihan kekuatan secara teratur membantu meningkatkan kekuatan ________ inti.",
        options = listOf("otot", "batu", "lembaga", "robot"),
        correctAnswer = "otot",
        audioToSpeak = "规律的力量训练有助于增强核心肌肉力量。"
    ),

    Exercise(
        id = "u126_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota kami sedang membangun sebuah gedung olahraga modern baru.",
        targetHanzi = "城市 正在 建造 新 的 体育馆",
        targetPinyin = "Chéngshì zhèngzài jiànzào xīn de tǐyùguǎn",
        wordChips = listOf("城市:Chéngshì", "正在:zhèngzài", "建造:jiànzào", "新:xīn", "的:de", "体育馆:tǐyùguǎn"),
        correctAnswer = "城市,正在,建造,新,的,体育馆",
        illustrationRes = 0,
        audioToSpeak = "城市正在建造新的体育馆。"
    ),

    Exercise(
        id = "u126_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemanasan sebelum berlari melindungi otot agar tidak cedera.",
        targetHanzi = "运动 前 热身 保护 肌肉 健康",
        targetPinyin = "Yùndòng qián rèshēn bǎohù jīròu jiànkāng",
        wordChips = listOf("运动:Yùndòng", "前:qián", "热身:rèshēn", "保护:bǎohù", "肌肉:jīròu", "健康:jiànkāng"),
        correctAnswer = "运动,前,热身,保护,肌肉,健康",
        audioToSpeak = "运动前热身保护肌肉健康。"
    )
)
