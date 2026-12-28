package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

/**
 * HaloHanzi New HSK 5 Units — Part 1 (Bab 106 - Bab 145, owned by dev1).
 */
val hsk5UnitsPart1: List<UnitCourse> by lazy {
    listOf(
        // ==================== BAB 106 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_106",
            unitNumber = 106,
            title = "Seruan, Interjeksi & Nuansa Percakapan",
            subtitle = "Interjeksi ekspresif, sapaan spontan, dan respons percakapan alami",
            bannerTitle = "Seruan & Nuansa Percakapan",
            emoji = "",
            level = "Level 106 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u106_n1", "Seruan Kaget & Keluhan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u106_l1"),
                PathNode("u106_n2", "Ekspresi Paham & Tawa", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u106_l2"),
                PathNode("u106_n3", "Percakapan & Nada Bicara", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u106_l3"),
                PathNode("u106_n4", "Waktu & Kalender", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u106_l4"),
                PathNode("u106_n5", "Perayaan & Tempat Santai", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u106_l5"),
                PathNode("u106_n6", "Kebiasaan & Kesulitan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u106_l6"),
                PathNode("u106_n7", "Gerakan Mendaki & Melambat", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u106_l7"),
                PathNode("u106_n8", "Tindakan & Memberi Makan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u106_l8"),
                PathNode("u106_n9", "Kuis Cerita Bab 106", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u106_l1"),
                PathNode("u106_n10", "Review & Checkpoint Bab 106", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u106_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u106_l1",
                    title = "Seruan Kaget & Keluhan",
                    subtitle = "Kosakata 哎, 哎呀, 唉",
                    grammarNote = "Latihan percakapan sehari-hari untuk 哎, 哎呀, 唉.",
                    newWords = listOf(
                        Word("w106_1", "哎", "āi", "Hei / oh", "Kosakata", "哎，你看！", "Āi, nǐ kàn!", "Hei, coba lihat!"),
                        Word("w106_2", "哎呀", "āiyā", "Ya ampun / ah", "Kosakata", "唉，今天真累啊！", "Ài, jīntiān zhēn lèi a!", "Aduh, hari ini benar-benar lelah!"),
                        Word("w106_3", "唉", "ài", "Aduh / sayangnya", "Kosakata", "唉，今天真累啊！", "Ài, jīntiān zhēn lèi a!", "Aduh, hari ini benar-benar lelah!")
                    ),
                    exercises = bab106Stage1Part1Exercises,
                    exercisesPart1 = bab106Stage1Part1Exercises,
                    exercisesPart2 = bab106Stage1Part2Exercises
                ),
                Lesson(
                    id = "u106_l2",
                    title = "Ekspresi Paham & Tawa",
                    subtitle = "Kosakata 哦, 呀, 哈",
                    grammarNote = "Latihan percakapan sehari-hari untuk 哦, 呀, 哈.",
                    newWords = listOf(
                        Word("w106_4", "哦", "ò", "Oh (paham)", "Kosakata", "哦，我明白了。", "Ò, wǒ míngbai le.", "Oh, aku mengerti."),
                        Word("w106_5", "呀", "yā", "Wah / ah", "Kosakata", "哈，你说得真好笑！", "Hā, nǐ shuō de zhēn hǎoxiào!", "Ha, yang kamu katakan sungguh lucu!"),
                        Word("w106_6", "哈", "hā", "Ha (suara tawa)", "Kosakata", "哈，你说得真好笑！", "Hā, nǐ shuō de zhēn hǎoxiào!", "Ha, yang kamu katakan sungguh lucu!")
                    ),
                    exercises = bab106Stage2Part1Exercises,
                    exercisesPart1 = bab106Stage2Part1Exercises,
                    exercisesPart2 = bab106Stage2Part2Exercises
                ),
                Lesson(
                    id = "u106_l3",
                    title = "Percakapan & Nada Bicara",
                    subtitle = "Kosakata 谈话, 语气",
                    grammarNote = "Latihan percakapan sehari-hari untuk 谈话, 语气.",
                    newWords = listOf(
                        Word("w106_7", "谈话", "tánhuà", "Berbincang / percakapan", "Kosakata", "我们正在谈话。", "Wǒmen zhèngzài tánhuà.", "Kami sedang berbincang."),
                        Word("w106_8", "语气", "yǔqì", "Nada bicara", "Kosakata", "老师和学生正在谈话。", "Lǎoshī hé xuésheng zhèngzài tánhuà.", "Guru dan murid sedang berbincang.")
                    ),
                    exercises = bab106Stage3Part1Exercises,
                    exercisesPart1 = bab106Stage3Part1Exercises,
                    exercisesPart2 = bab106Stage3Part2Exercises
                ),
                Lesson(
                    id = "u106_l4",
                    title = "Waktu & Kalender",
                    subtitle = "Kosakata 今日, 近日, 日历",
                    grammarNote = "Latihan percakapan sehari-hari untuk 今日, 近日, 日历.",
                    newWords = listOf(
                        Word("w106_9", "今日", "jīnrì", "Hari ini (formal)", "Kosakata", "今日天气很好。", "Jīnrì tiānqì hěn hǎo.", "Cuaca hari ini sangat bagus."),
                        Word("w106_10", "近日", "jìnrì", "Baru-baru ini", "Kosakata", "近日我很忙，没时间。", "Jìnrì wǒ hěn máng, méi shíjiān.", "Baru-baru ini aku sangat sibuk, tidak ada waktu."),
                        Word("w106_11", "日历", "rìlì", "Kalender", "Kosakata", "近日我很忙，没时间。", "Jìnrì wǒ hěn máng, méi shíjiān.", "Baru-baru ini aku sangat sibuk, tidak ada waktu.")
                    ),
                    exercises = bab106Stage4Part1Exercises,
                    exercisesPart1 = bab106Stage4Part1Exercises,
                    exercisesPart2 = bab106Stage4Part2Exercises
                ),
                Lesson(
                    id = "u106_l5",
                    title = "Perayaan & Tempat Santai",
                    subtitle = "Kosakata 纪念日, 酒吧",
                    grammarNote = "Latihan percakapan sehari-hari untuk 纪念日, 酒吧.",
                    newWords = listOf(
                        Word("w106_12", "纪念日", "jìniànrì", "Hari peringatan", "Kosakata", "今天是纪念日。", "Jīntiān shì jìniànrì.", "Hari ini adalah hari peringatan."),
                        Word("w106_13", "酒吧", "jiǔbā", "Bar / kedai minuman", "Kosakata", "明天是爸爸妈妈的纪念日。", "Míngtiān shì bàba māma de jìniànrì.", "Besok adalah hari peringatan ayah dan ibu.")
                    ),
                    exercises = bab106Stage5Part1Exercises,
                    exercisesPart1 = bab106Stage5Part1Exercises,
                    exercisesPart2 = bab106Stage5Part2Exercises
                ),
                Lesson(
                    id = "u106_l6",
                    title = "Kebiasaan & Kesulitan",
                    subtitle = "Kosakata 时常, 难以",
                    grammarNote = "Latihan percakapan sehari-hari untuk 时常, 难以.",
                    newWords = listOf(
                        Word("w106_14", "时常", "shícháng", "Sering kali", "Kosakata", "我时常去公园。", "Wǒ shícháng qù gōngyuán.", "Aku sering kali pergi ke taman."),
                        Word("w106_15", "难以", "nányǐ", "Sulit untuk", "Kosakata", "他时常在家看书。", "Tā shícháng zài jiā kàn shū.", "Dia sering membaca buku di rumah.")
                    ),
                    exercises = bab106Stage6Part1Exercises,
                    exercisesPart1 = bab106Stage6Part1Exercises,
                    exercisesPart2 = bab106Stage6Part2Exercises
                ),
                Lesson(
                    id = "u106_l7",
                    title = "Gerakan Mendaki & Melambat",
                    subtitle = "Kosakata 登, 绕, 缓慢",
                    grammarNote = "Latihan percakapan sehari-hari untuk 登, 绕, 缓慢.",
                    newWords = listOf(
                        Word("w106_16", "登", "dēng", "Mendaki / menaiki", "Kosakata", "我们一起登山。", "Wǒmen yīqǐ dēng shān.", "Kami mendaki gunung bersama."),
                        Word("w106_17", "绕", "rào", "Memutar / mengelilingi", "Kosakata", "大家绕着公园慢慢走。", "Dàjiā rào zhe gōngyuán mànmàn zǒu.", "Semua orang berjalan pelan mengelilingi taman."),
                        Word("w106_18", "缓慢", "huǎnmàn", "Lambat / perlahan", "Kosakata", "大家绕着公园慢慢走。", "Dàjiā rào zhe gōngyuán mànmàn zǒu.", "Semua orang berjalan pelan mengelilingi taman.")
                    ),
                    exercises = bab106Stage7Part1Exercises,
                    exercisesPart1 = bab106Stage7Part1Exercises,
                    exercisesPart2 = bab106Stage7Part2Exercises
                ),
                Lesson(
                    id = "u106_l8",
                    title = "Tindakan & Memberi Makan",
                    subtitle = "Kosakata 采取, 喂",
                    grammarNote = "Latihan percakapan sehari-hari untuk 采取, 喂.",
                    newWords = listOf(
                        Word("w106_19", "采取", "cǎiqǔ", "Mengambil langkah / menerapkan", "Kosakata", "我每天喂小狗。", "Wǒ měitiān wèi xiǎogǒu.", "Aku memberi makan anak anjing setiap hari."),
                        Word("w106_20", "喂", "wèi", "Memberi makan", "Kosakata", "妹妹喜欢在公园喂小鸟。", "Mèimei xǐhuan zài gōngyuán wèi xiǎoniǎo.", "Adik perempuan suka memberi makan burung di taman.")
                    ),
                    exercises = bab106Stage8Part1Exercises,
                    exercisesPart1 = bab106Stage8Part1Exercises,
                    exercisesPart2 = bab106Stage8Part2Exercises
                )
            )
        ),

        // ==================== BAB 107 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_107",
            unitNumber = 107,
            title = "Sukacita, Optimisme & Kehangatan Hati",
            subtitle = "Ekspresi kebahagiaan, optimisme, syukur, rasa bangga, dan antusiasme",
            bannerTitle = "Sukacita & Kehangatan Hati",
            emoji = "",
            level = "Level 107 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u107_n1", "Senyuman & Ekspresi Bahagia", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u107_l1"),
                PathNode("u107_n2", "Kehangatan & Antusiasme", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u107_l2"),
                PathNode("u107_n3", "Sikap Optimis & Sudut Pandang", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u107_l3"),
                PathNode("u107_n4", "Kepekaan & Kejujuran", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u107_l4"),
                PathNode("u107_n5", "Panas & Energi Kalori", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u107_l5"),
                PathNode("u107_n6", "Kisah, Film & Kemakmuran", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u107_l6"),
                PathNode("u107_n7", "Aksi Teknis & Login", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u107_l7"),
                PathNode("u107_n8", "Kesehatan & Penjelasan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u107_l8"),
                PathNode("u107_n9", "Kuis Cerita Bab 107", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u107_l1"),
                PathNode("u107_n10", "Review & Checkpoint Bab 107", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u107_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u107_l1",
                    title = "Senyuman & Ekspresi Bahagia",
                    subtitle = "Kosakata 微笑, 表情, 惊喜",
                    grammarNote = "Latihan percakapan sehari-hari untuk 微笑, 表情, 惊喜.",
                    newWords = listOf(
                        Word("w107_1", "微笑", "wēixiào", "Tersenyum / senyuman", "Kosakata", "她对我微笑。", "Tā duì wǒ wēixiào.", "Dia tersenyum kepadaku."),
                        Word("w107_2", "表情", "biǎoqíng", "Ekspresi wajah", "Kosakata", "这份礼物真是大惊喜！", "Zhèfèn lǐwù zhēn shì dà jīngxǐ!", "Hadiah ini sungguh kejutan besar yang menyenangkan!"),
                        Word("w107_3", "惊喜", "jīngxǐ", "Kejutan menyenangkan", "Kosakata", "这份礼物真是大惊喜！", "Zhèfèn lǐwù zhēn shì dà jīngxǐ!", "Hadiah ini sungguh kejutan besar yang menyenangkan!")
                    ),
                    exercises = bab107Stage1Part1Exercises,
                    exercisesPart1 = bab107Stage1Part1Exercises,
                    exercisesPart2 = bab107Stage1Part2Exercises
                ),
                Lesson(
                    id = "u107_l2",
                    title = "Kehangatan & Antusiasme",
                    subtitle = "Kosakata 温暖, 热烈, 热心",
                    grammarNote = "Latihan percakapan sehari-hari untuk 温暖, 热烈, 热心.",
                    newWords = listOf(
                        Word("w107_4", "温暖", "wēnnuǎn", "Hangat / menghangatkan", "Kosakata", "春天很温暖。", "Chūntiān hěn wēnnuǎn.", "Musim semi sangat hangat."),
                        Word("w107_5", "热烈", "rèliè", "Meriah / antusias", "Kosakata", "大家热烈欢迎新同学。", "Dàjiā rèliè huānyíng xīn tóngxué.", "Semua orang menyambut teman sekelas baru dengan meriah."),
                        Word("w107_6", "热心", "rèxīn", "Ramah / suka menolong", "Kosakata", "大家热烈欢迎新同学。", "Dàjiā rèliè huānyíng xīn tóngxué.", "Semua orang menyambut teman sekelas baru dengan meriah.")
                    ),
                    exercises = bab107Stage2Part1Exercises,
                    exercisesPart1 = bab107Stage2Part1Exercises,
                    exercisesPart2 = bab107Stage2Part2Exercises
                ),
                Lesson(
                    id = "u107_l3",
                    title = "Sikap Optimis & Sudut Pandang",
                    subtitle = "Kosakata 乐观, 客观, 主观",
                    grammarNote = "Latihan percakapan sehari-hari untuk 乐观, 客观, 主观.",
                    newWords = listOf(
                        Word("w107_7", "乐观", "lèguān", "Optimis", "Kosakata", "她非常乐观。", "Tā fēicháng lèguān.", "Dia sangat optimis."),
                        Word("w107_8", "客观", "kèguān", "Objektif", "Kosakata", "这个想法有点儿太主观了。", "Zhège xiǎngfǎ yǒudiǎnr tài zhǔguān le.", "Pemikiran ini agak terlalu subjektif."),
                        Word("w107_9", "主观", "zhǔguān", "Subjektif", "Kosakata", "这个想法有点儿太主观了。", "Zhège xiǎngfǎ yǒudiǎnr tài zhǔguān le.", "Pemikiran ini agak terlalu subjektif.")
                    ),
                    exercises = bab107Stage3Part1Exercises,
                    exercisesPart1 = bab107Stage3Part1Exercises,
                    exercisesPart2 = bab107Stage3Part2Exercises
                ),
                Lesson(
                    id = "u107_l4",
                    title = "Kepekaan & Kejujuran",
                    subtitle = "Kosakata 敏感, 骗",
                    grammarNote = "Latihan percakapan sehari-hari untuk 敏感, 骗.",
                    newWords = listOf(
                        Word("w107_10", "敏感", "mǐngǎn", "Peka / sensitif", "Kosakata", "她很敏感。", "Tā hěn mǐngǎn.", "Dia sangat peka."),
                        Word("w107_11", "骗", "piàn", "Menipu", "Kosakata", "好朋友之间不应该骗人。", "Hǎopéngyou zhījiān bù yīnggāi piàn rén.", "Sesama teman baik tidak seharusnya saling menipu.")
                    ),
                    exercises = bab107Stage4Part1Exercises,
                    exercisesPart1 = bab107Stage4Part1Exercises,
                    exercisesPart2 = bab107Stage4Part2Exercises
                ),
                Lesson(
                    id = "u107_l5",
                    title = "Panas & Energi Kalori",
                    subtitle = "Kosakata 加热, 热量",
                    grammarNote = "Latihan percakapan sehari-hari untuk 加热, 热量.",
                    newWords = listOf(
                        Word("w107_12", "加热", "jiārè", "Memanaskan", "Kosakata", "请加热牛奶。", "Qǐng jiārè niúnǎi.", "Tolong panaskan susu."),
                        Word("w107_13", "热量", "rèliàng", "Panas / kalori", "Kosakata", "饭凉了，去加热一下。", "Fàn liáng le, qù jiārè yīxià.", "Nasinya sudah dingin, tolong panaskan sebentar.")
                    ),
                    exercises = bab107Stage5Part1Exercises,
                    exercisesPart1 = bab107Stage5Part1Exercises,
                    exercisesPart2 = bab107Stage5Part2Exercises
                ),
                Lesson(
                    id = "u107_l6",
                    title = "Kisah, Film & Kemakmuran",
                    subtitle = "Kosakata 情景, 纪录片, 繁荣",
                    grammarNote = "Latihan percakapan sehari-hari untuk 情景, 纪录片, 繁荣.",
                    newWords = listOf(
                        Word("w107_14", "情景", "qíngjǐng", "Adegan / situasi", "Kosakata", "我喜欢看纪录片。", "Wǒ xǐhuan kàn jìlùpiàn.", "Aku suka menonton film dokumenter."),
                        Word("w107_15", "纪录片", "jìlùpiàn", "Film dokumenter", "Kosakata", "我还记得那天的情景。", "Wǒ hái jìde nàtiān de qíngjǐng.", "Aku masih ingat situasi hari itu."),
                        Word("w107_16", "繁荣", "fánróng", "Makmur / berkembang pesat", "Kosakata", "我还记得那天的情景。", "Wǒ hái jìde nàtiān de qíngjǐng.", "Aku masih ingat situasi hari itu.")
                    ),
                    exercises = bab107Stage6Part1Exercises,
                    exercisesPart1 = bab107Stage6Part1Exercises,
                    exercisesPart2 = bab107Stage6Part2Exercises
                ),
                Lesson(
                    id = "u107_l7",
                    title = "Aksi Teknis & Login",
                    subtitle = "Kosakata 插, 登录",
                    grammarNote = "Latihan percakapan sehari-hari untuk 插, 登录.",
                    newWords = listOf(
                        Word("w107_17", "插", "chā", "Menyelipkan / mencolokkan", "Kosakata", "请插上电。", "Qǐng chā shàng diàn.", "Tolong colokkan listriknya."),
                        Word("w107_18", "登录", "dēnglù", "Masuk akun / login", "Kosakata", "妈妈把花插在瓶子里。", "Māma bǎ huā chā zài píngzilǐ.", "Ibu menaruh bunga di dalam vas.")
                    ),
                    exercises = bab107Stage7Part1Exercises,
                    exercisesPart1 = bab107Stage7Part1Exercises,
                    exercisesPart2 = bab107Stage7Part2Exercises
                ),
                Lesson(
                    id = "u107_l8",
                    title = "Kesehatan & Penjelasan",
                    subtitle = "Kosakata 流感, 如下",
                    grammarNote = "Latihan percakapan sehari-hari untuk 流感, 如下.",
                    newWords = listOf(
                        Word("w107_19", "流感", "liúgǎn", "Flu / influenza", "Kosakata", "冬天容易得流感。", "Dōngtiān róngyì dé liúgǎn.", "Musim dingin mudah terkena flu."),
                        Word("w107_20", "如下", "rúxià", "Sebagai berikut", "Kosakata", "最近流感很多，要多喝水。", "Zuìjìn liúgǎn hěnduō, yào duō hēshuǐ.", "Akhir-akhir ini banyak flu, harus banyak minum air.")
                    ),
                    exercises = bab107Stage8Part1Exercises,
                    exercisesPart1 = bab107Stage8Part1Exercises,
                    exercisesPart2 = bab107Stage8Part2Exercises
                )
            )
        ),

        // ==================== BAB 108 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_108",
            unitNumber = 108,
            title = "Kecemasan, Penyesalan & Duka Mendalam",
            subtitle = "Rasa cemas, kecewa, menyesal, sedih, ketakutan batin, serta harapan baru",
            bannerTitle = "Kecemasan, Penyesalan & Duka",
            emoji = "",
            level = "Level 108 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u108_n1", "Air Mata & Kesedihan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u108_l1"),
                PathNode("u108_n2", "Rasa Sakit & Penyesalan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u108_l2"),
                PathNode("u108_n3", "Kehilangan & Kerugian", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u108_l3"),
                PathNode("u108_n4", "Kesalahan & Keteguhan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u108_l4"),
                PathNode("u108_n5", "Harapan & Kunjungan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u108_l5"),
                PathNode("u108_n6", "Aktivitas Tangan & Benda", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u108_l6"),
                PathNode("u108_n7", "Dingin & Batas Maksimal", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u108_l7"),
                PathNode("u108_n8", "Pendalaman & Penyebaran", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u108_l8"),
                PathNode("u108_n9", "Kuis Cerita Bab 108", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u108_l1"),
                PathNode("u108_n10", "Review & Checkpoint Bab 108", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u108_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u108_l1",
                    title = "Air Mata & Kesedihan",
                    subtitle = "Kosakata 泪, 泪水, 眼泪",
                    grammarNote = "Latihan percakapan sehari-hari untuk 泪, 泪水, 眼泪.",
                    newWords = listOf(
                        Word("w108_1", "泪", "lèi", "Air mata", "Kosakata", "她流泪了。", "Tā liú lèi le.", "Dia meneteskan air mata."),
                        Word("w108_2", "泪水", "lèishuǐ", "Linangan air mata", "Kosakata", "妹妹感动得流出了泪水。", "Mèimei gǎndòng de liúchū le lèishuǐ.", "Adik perempuan terharu hingga meneteskan air mata."),
                        Word("w108_3", "眼泪", "yǎnlèi", "Air mata", "Kosakata", "妹妹感动得流出了泪水。", "Mèimei gǎndòng de liúchū le lèishuǐ.", "Adik perempuan terharu hingga meneteskan air mata.")
                    ),
                    exercises = bab108Stage1Part1Exercises,
                    exercisesPart1 = bab108Stage1Part1Exercises,
                    exercisesPart2 = bab108Stage1Part2Exercises
                ),
                Lesson(
                    id = "u108_l2",
                    title = "Rasa Sakit & Penyesalan",
                    subtitle = "Kosakata 痛苦, 可怕, 遗憾",
                    grammarNote = "Latihan percakapan sehari-hari untuk 痛苦, 可怕, 遗憾.",
                    newWords = listOf(
                        Word("w108_4", "痛苦", "tòngkǔ", "Menderita / menyakitkan", "Kosakata", "那个梦很可怕。", "Nà ge mèng hěn kěpà.", "Mimpi itu sangat menakutkan."),
                        Word("w108_5", "可怕", "kěpà", "Mengerikan / menakutkan", "Kosakata", "生病的时候身体很痛苦。", "Shēngbìng de shíhou shēntǐ hěn tòngkǔ.", "Saat sakit, tubuh terasa sangat menderita."),
                        Word("w108_6", "遗憾", "yíhàn", "Penyesalan / disayangkan", "Kosakata", "生病的时候身体很痛苦。", "Shēngbìng de shíhou shēntǐ hěn tòngkǔ.", "Saat sakit, tubuh terasa sangat menderita.")
                    ),
                    exercises = bab108Stage2Part1Exercises,
                    exercisesPart1 = bab108Stage2Part1Exercises,
                    exercisesPart2 = bab108Stage2Part2Exercises
                ),
                Lesson(
                    id = "u108_l3",
                    title = "Kehilangan & Kerugian",
                    subtitle = "Kosakata 丢失, 消失, 损失",
                    grammarNote = "Latihan percakapan sehari-hari untuk 丢失, 消失, 损失.",
                    newWords = listOf(
                        Word("w108_7", "丢失", "diūshī", "Hilang / kehilangan", "Kosakata", "我的手机丢失了。", "Wǒde shǒujī diūshī le.", "Ponselku hilang."),
                        Word("w108_8", "消失", "xiāoshī", "Menghilang / lenyap", "Kosakata", "这次大雨造成了很多损失。", "Zhècì dàyǔ zàochéng le hěnduō sǔnshī.", "Hujan deras kali ini menyebabkan banyak kerugian."),
                        Word("w108_9", "损失", "sǔnshī", "Kerugian / kehilangan", "Kosakata", "这次大雨造成了很多损失。", "Zhècì dàyǔ zàochéng le hěnduō sǔnshī.", "Hujan deras kali ini menyebabkan banyak kerugian.")
                    ),
                    exercises = bab108Stage3Part1Exercises,
                    exercisesPart1 = bab108Stage3Part1Exercises,
                    exercisesPart2 = bab108Stage3Part2Exercises
                ),
                Lesson(
                    id = "u108_l4",
                    title = "Kesalahan & Keteguhan",
                    subtitle = "Kosakata 失误, 哪怕",
                    grammarNote = "Latihan percakapan sehari-hari untuk 失误, 哪怕.",
                    newWords = listOf(
                        Word("w108_10", "失误", "shīwù", "Kesalahan / kelalaian", "Kosakata", "这是我的失误。", "Zhè shì wǒde shīwù.", "Ini adalah kesalahanku."),
                        Word("w108_11", "哪怕", "nǎpà", "Meskipun / sekalipun", "Kosakata", "工作中要尽量避免失误。", "Gōngzuò zhōng yào jǐnliàng bìmiǎn shīwù.", "Dalam bekerja harus berusaha menghindari kesalahan.")
                    ),
                    exercises = bab108Stage4Part1Exercises,
                    exercisesPart1 = bab108Stage4Part1Exercises,
                    exercisesPart2 = bab108Stage4Part2Exercises
                ),
                Lesson(
                    id = "u108_l5",
                    title = "Harapan & Kunjungan",
                    subtitle = "Kosakata 愿望, 看望",
                    grammarNote = "Latihan percakapan sehari-hari untuk 愿望, 看望.",
                    newWords = listOf(
                        Word("w108_12", "愿望", "yuànwàng", "Harapan / impian", "Kosakata", "我有一个愿望。", "Wǒ yǒu yīgè yuànwàng.", "Aku punya sebuah impian."),
                        Word("w108_13", "看望", "kànwàng", "Menjenguk / mengunjungi", "Kosakata", "周末我打算去看望老师。", "Zhōumò wǒ dǎsuàn qù kànwàng lǎoshī.", "Akhir pekan aku berencana mengunjungi guru.")
                    ),
                    exercises = bab108Stage5Part1Exercises,
                    exercisesPart1 = bab108Stage5Part1Exercises,
                    exercisesPart2 = bab108Stage5Part2Exercises
                ),
                Lesson(
                    id = "u108_l6",
                    title = "Aktivitas Tangan & Benda",
                    subtitle = "Kosakata 拆, 剪刀, 洒",
                    grammarNote = "Latihan percakapan sehari-hari untuk 拆, 剪刀, 洒.",
                    newWords = listOf(
                        Word("w108_14", "拆", "chāi", "Membongkar / membuka", "Kosakata", "请帮我拿剪刀。", "Qǐng bāng wǒ ná jiǎndāo.", "Tolong ambilkan aku gunting."),
                        Word("w108_15", "剪刀", "jiǎndāo", "Gunting", "Kosakata", "哥哥用剪刀拆开了盒子。", "Gēge yòng jiǎndāo chāikāi le hézi.", "Kakak membuka kotak menggunakan gunting."),
                        Word("w108_16", "洒", "sǎ", "Memercikkan / tumpah", "Kosakata", "哥哥用剪刀拆开了盒子。", "Gēge yòng jiǎndāo chāikāi le hézi.", "Kakak membuka kotak menggunakan gunting.")
                    ),
                    exercises = bab108Stage6Part1Exercises,
                    exercisesPart1 = bab108Stage6Part1Exercises,
                    exercisesPart2 = bab108Stage6Part2Exercises
                ),
                Lesson(
                    id = "u108_l7",
                    title = "Dingin & Batas Maksimal",
                    subtitle = "Kosakata 冻, 超",
                    grammarNote = "Latihan percakapan sehari-hari untuk 冻, 超.",
                    newWords = listOf(
                        Word("w108_17", "冻", "dòng", "Membeku / kedinginan", "Kosakata", "外面好冷，我冻坏了。", "Wàimiàn hǎolěng, wǒ dònghuài le.", "Di luar dingin sekali, aku kedinginan."),
                        Word("w108_18", "超", "chāo", "Melampaui / melebihi", "Kosakata", "冬天河水都冻成冰了。", "Dōngtiān héshuǐ dōu dòngchéng bīng le.", "Di musim dingin air sungai membeku menjadi es.")
                    ),
                    exercises = bab108Stage7Part1Exercises,
                    exercisesPart1 = bab108Stage7Part1Exercises,
                    exercisesPart2 = bab108Stage7Part2Exercises
                ),
                Lesson(
                    id = "u108_l8",
                    title = "Pendalaman & Penyebaran",
                    subtitle = "Kosakata 深入, 普及",
                    grammarNote = "Latihan percakapan sehari-hari untuk 深入, 普及.",
                    newWords = listOf(
                        Word("w108_19", "深入", "shēnrù", "Mendalam / menyeluruh", "Kosakata", "我们要深入了解。", "Wǒmen yào shēnrù liǎojiě.", "Kita harus memahami secara mendalam."),
                        Word("w108_20", "普及", "pǔjí", "Menyebarluaskan / meluas", "Kosakata", "老师深入地讲这篇课文。", "Lǎoshī shēnrù de jiǎng zhèpiān kèwén.", "Guru menjelaskan teks pelajaran ini secara mendalam.")
                    ),
                    exercises = bab108Stage8Part1Exercises,
                    exercisesPart1 = bab108Stage8Part1Exercises,
                    exercisesPart2 = bab108Stage8Part2Exercises
                )
            )
        ),

        // ==================== BAB 109 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_109",
            unitNumber = 109,
            title = "Watak, Kepribadian & Integritas Moral",
            subtitle = "Sifat jujur, berani, rendah hati, bijaksana, ramah, serta karakter terpuji",
            bannerTitle = "Watak & Integritas Moral",
            emoji = "",
            level = "Level 109 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u109_n1", "Keberanian & Tekad", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u109_l1"),
                PathNode("u109_n2", "Kebaikan & Ketulusan Hati", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u109_l2"),
                PathNode("u109_n3", "Rendah Hati & Kehati-hatian", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u109_l3"),
                PathNode("u109_n4", "Kepribadian & Tokoh", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u109_l4"),
                PathNode("u109_n5", "Kejujuran & Kemahiran", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u109_l5"),
                PathNode("u109_n6", "Kesempurnaan & Kegunaan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u109_l6"),
                PathNode("u109_n7", "Sifat Benda Tipis & Berat", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u109_l7"),
                PathNode("u109_n8", "Kualitas & Barang Sekali Pakai", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u109_l8"),
                PathNode("u109_n9", "Kuis Cerita Bab 109", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u109_l1"),
                PathNode("u109_n10", "Review & Checkpoint Bab 109", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u109_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u109_l1",
                    title = "Keberanian & Tekad",
                    subtitle = "Kosakata 大胆, 敢于, 勇气",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大胆, 敢于, 勇气.",
                    newWords = listOf(
                        Word("w109_1", "大胆", "dàdǎn", "Berani / tegas", "Kosakata", "请大胆地说。", "Qǐng dàdǎn de shuō.", "Silakan bicara dengan berani."),
                        Word("w109_2", "敢于", "gǎnyú", "Berani untuk", "Kosakata", "我们要敢于面对各种困难。", "Wǒmen yào gǎnyú miànduì gèzhǒng kùnnan.", "Kita harus berani menghadapi berbagai kesulitan."),
                        Word("w109_3", "勇气", "yǒngqì", "Keberanian", "Kosakata", "我们要敢于面对各种困难。", "Wǒmen yào gǎnyú miànduì gèzhǒng kùnnan.", "Kita harus berani menghadapi berbagai kesulitan.")
                    ),
                    exercises = bab109Stage1Part1Exercises,
                    exercisesPart1 = bab109Stage1Part1Exercises,
                    exercisesPart2 = bab109Stage1Part2Exercises
                ),
                Lesson(
                    id = "u109_l2",
                    title = "Kebaikan & Ketulusan Hati",
                    subtitle = "Kosakata 善良, 真诚, 亲切",
                    grammarNote = "Latihan percakapan sehari-hari untuk 善良, 真诚, 亲切.",
                    newWords = listOf(
                        Word("w109_4", "善良", "shànliáng", "Baik hati / berbudi", "Kosakata", "奶奶非常善良。", "Nǎinai fēicháng shànliáng.", "Nenek sangat baik hati."),
                        Word("w109_5", "真诚", "zhēnchéng", "Tulus / ikhlas", "Kosakata", "她是善良真诚的人。", "Tā shì shànliáng zhēnchéng de rén.", "Dia adalah orang yang baik hati dan tulus."),
                        Word("w109_6", "亲切", "qīnqiè", "Ramah / hangat", "Kosakata", "她是善良真诚的人。", "Tā shì shànliáng zhēnchéng de rén.", "Dia adalah orang yang baik hati dan tulus.")
                    ),
                    exercises = bab109Stage2Part1Exercises,
                    exercisesPart1 = bab109Stage2Part1Exercises,
                    exercisesPart2 = bab109Stage2Part2Exercises
                ),
                Lesson(
                    id = "u109_l3",
                    title = "Rendah Hati & Kehati-hatian",
                    subtitle = "Kosakata 虚心, 谨慎",
                    grammarNote = "Latihan percakapan sehari-hari untuk 虚心, 谨慎.",
                    newWords = listOf(
                        Word("w109_7", "虚心", "xūxīn", "Rendah hati", "Kosakata", "他很虚心学习。", "Tā hěn xūxīn xuéxí.", "Dia belajar dengan sangat rendah hati."),
                        Word("w109_8", "谨慎", "jǐnshèn", "Hati-hati / bijaksana", "Kosakata", "我们应该虚心听别人意见。", "Wǒmen yīnggāi xūxīn tīng biérén yìjiàn.", "Kita harus mendengarkan pendapat orang lain dengan rendah hati.")
                    ),
                    exercises = bab109Stage3Part1Exercises,
                    exercisesPart1 = bab109Stage3Part1Exercises,
                    exercisesPart2 = bab109Stage3Part2Exercises
                ),
                Lesson(
                    id = "u109_l4",
                    title = "Kepribadian & Tokoh",
                    subtitle = "Kosakata 个性, 人物",
                    grammarNote = "Latihan percakapan sehari-hari untuk 个性, 人物.",
                    newWords = listOf(
                        Word("w109_9", "个性", "gèxìng", "Kepribadian", "Kosakata", "她很有个性。", "Tā hěn yǒu gèxìng.", "Dia sangat berkepribadian."),
                        Word("w109_10", "人物", "rénwù", "Tokoh / sosok", "Kosakata", "每个人都有自己的个性。", "Měigèrén dōu yǒu zìjǐde gèxìng.", "Setiap orang memiliki kepribadiannya masing-masing.")
                    ),
                    exercises = bab109Stage4Part1Exercises,
                    exercisesPart1 = bab109Stage4Part1Exercises,
                    exercisesPart2 = bab109Stage4Part2Exercises
                ),
                Lesson(
                    id = "u109_l5",
                    title = "Kejujuran & Kemahiran",
                    subtitle = "Kosakata 真实, 深厚, 善于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 真实, 深厚, 善于.",
                    newWords = listOf(
                        Word("w109_11", "真实", "zhēnshí", "Nyata / sejati", "Kosakata", "这是真实故事。", "Zhè shì zhēnshí gùshi.", "Ini adalah kisah nyata."),
                        Word("w109_12", "深厚", "shēnhòu", "Mendalam / erat", "Kosakata", "我们之间有深厚的友谊。", "Wǒmen zhījiān yǒu shēnhòu de yǒuyì.", "Di antara kami terjalin persahabatan yang erat."),
                        Word("w109_13", "善于", "shànyú", "Pandai / mahir dalam", "Kosakata", "我们之间有深厚的友谊。", "Wǒmen zhījiān yǒu shēnhòu de yǒuyì.", "Di antara kami terjalin persahabatan yang erat.")
                    ),
                    exercises = bab109Stage5Part1Exercises,
                    exercisesPart1 = bab109Stage5Part1Exercises,
                    exercisesPart2 = bab109Stage5Part2Exercises
                ),
                Lesson(
                    id = "u109_l6",
                    title = "Kesempurnaan & Kegunaan",
                    subtitle = "Kosakata 完善, 充足, 实用",
                    grammarNote = "Latihan percakapan sehari-hari untuk 完善, 充足, 实用.",
                    newWords = listOf(
                        Word("w109_14", "完善", "wánshàn", "Menyempurnakan / lengkap", "Kosakata", "这里阳光很充足。", "Zhèlǐ yángguāng hěn chōngzú.", "Sinar matahari di sini sangat cukup."),
                        Word("w109_15", "充足", "chōngzú", "Cukup / memadai", "Kosakata", "我们需要不断完善这个计划。", "Wǒmen xūyào bùduàn wánshàn zhège jìhuà.", "Kita perlu terus menyempurnakan rencana ini."),
                        Word("w109_16", "实用", "shíyòng", "Praktis / berguna", "Kosakata", "我们需要不断完善这个计划。", "Wǒmen xūyào bùduàn wánshàn zhège jìhuà.", "Kita perlu terus menyempurnakan rencana ini.")
                    ),
                    exercises = bab109Stage6Part1Exercises,
                    exercisesPart1 = bab109Stage6Part1Exercises,
                    exercisesPart2 = bab109Stage6Part2Exercises
                ),
                Lesson(
                    id = "u109_l7",
                    title = "Sifat Benda Tipis & Berat",
                    subtitle = "Kosakata 薄, 沉",
                    grammarNote = "Latihan percakapan sehari-hari untuk 薄, 沉.",
                    newWords = listOf(
                        Word("w109_17", "薄", "báo", "Tipis", "Kosakata", "这件衣服很薄。", "Zhè jiàn yīfu hěn báo.", "Baju ini sangat tipis."),
                        Word("w109_18", "沉", "chén", "Berat / tenggelam", "Kosakata", "今天很冷，别穿太薄。", "Jīntiān hěnlěng, bié chuān tài báo.", "Hari ini sangat dingin, jangan pakai baju terlalu tipis.")
                    ),
                    exercises = bab109Stage7Part1Exercises,
                    exercisesPart1 = bab109Stage7Part1Exercises,
                    exercisesPart2 = bab109Stage7Part2Exercises
                ),
                Lesson(
                    id = "u109_l8",
                    title = "Kualitas & Barang Sekali Pakai",
                    subtitle = "Kosakata 品, 一次性",
                    grammarNote = "Latihan percakapan sehari-hari untuk 品, 一次性.",
                    newWords = listOf(
                        Word("w109_19", "品", "pǐn", "Kualitas / menikmati / produk", "Kosakata", "爷爷喜欢品茶。", "Yéye xǐhuan pǐn chá.", "Kakek suka menikmati teh."),
                        Word("w109_20", "一次性", "yícìxìng", "Sekali pakai / sekaligus", "Kosakata", "我们要少用一次性筷子。", "Wǒmen yào shǎo yòng yícìxìng kuàizi.", "Kita harus mengurangi penggunaan sumpit sekali pakai.")
                    ),
                    exercises = bab109Stage8Part1Exercises,
                    exercisesPart1 = bab109Stage8Part1Exercises,
                    exercisesPart2 = bab109Stage8Part2Exercises
                )
            )
        ),

        // ==================== BAB 110 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_110",
            unitNumber = 110,
            title = "Persahabatan, Kekerabatan & Solidaritas",
            subtitle = "Ikatan kerabat, sahabat, rekan sebaya, kebersamaan, dan saling menolong",
            bannerTitle = "Persahabatan & Solidaritas",
            emoji = "",
            level = "Level 110 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u110_n1", "Keluarga & Sahabat Dekat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u110_l1"),
                PathNode("u110_n2", "Kebersamaan & Pasangan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u110_l2"),
                PathNode("u110_n3", "Saling Dekat & Menopang", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u110_l3"),
                PathNode("u110_n4", "Berkunjung & Berkumpul", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u110_l4"),
                PathNode("u110_n5", "Hal Positif & Keberuntungan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u110_l5"),
                PathNode("u110_n6", "Kesamaan & Perumpamaan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u110_l6"),
                PathNode("u110_n7", "Waktu Tepat & Segera", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u110_l7"),
                PathNode("u110_n8", "Kegemaran & Menghapus", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u110_l8"),
                PathNode("u110_n9", "Kuis Cerita Bab 110", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u110_l1"),
                PathNode("u110_n10", "Review & Checkpoint Bab 110", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u110_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u110_l1",
                    title = "Keluarga & Sahabat Dekat",
                    subtitle = "Kosakata 亲, 亲人, 亲朋好友",
                    grammarNote = "Latihan percakapan sehari-hari untuk 亲, 亲人, 亲朋好友.",
                    newWords = listOf(
                        Word("w110_1", "亲", "qīn", "Akrab / mencium / kerabat", "Kosakata", "我很想念亲人。", "Wǒ hěn xiǎngniàn qīnrén.", "Aku sangat merindukan keluarga."),
                        Word("w110_2", "亲人", "qīnrén", "Sanak keluarga", "Kosakata", "过年时亲朋好友都来了。", "Guònián shí qīnpénghǎoyǒu dōu lái le.", "Saat Tahun Baru sanak saudara dan sahabat semua datang."),
                        Word("w110_3", "亲朋好友", "qīnpéng hǎoyǒu", "Sanak saudara dan sahabat", "Kosakata", "过年时亲朋好友都来了。", "Guònián shí qīnpénghǎoyǒu dōu lái le.", "Saat Tahun Baru sanak saudara dan sahabat semua datang.")
                    ),
                    exercises = bab110Stage1Part1Exercises,
                    exercisesPart1 = bab110Stage1Part1Exercises,
                    exercisesPart2 = bab110Stage1Part2Exercises
                ),
                Lesson(
                    id = "u110_l2",
                    title = "Kebersamaan & Pasangan",
                    subtitle = "Kosakata 陪伴, 密切, 对象",
                    grammarNote = "Latihan percakapan sehari-hari untuk 陪伴, 密切, 对象.",
                    newWords = listOf(
                        Word("w110_4", "陪伴", "péibàn", "Menemani", "Kosakata", "谢谢你陪伴我。", "Xièxie nǐ péibàn wǒ.", "Terima kasih sudah menemaniku."),
                        Word("w110_5", "密切", "mìqiè", "Erat / akrab", "Kosakata", "哥哥最近找到了新对象。", "Gēge zuìjìn zhǎodào le xīn duìxiàng.", "Kakak baru-baru ini menemukan pasangan baru."),
                        Word("w110_6", "对象", "duìxiàng", "Pasangan / sasaran", "Kosakata", "哥哥最近找到了新对象。", "Gēge zuìjìn zhǎodào le xīn duìxiàng.", "Kakak baru-baru ini menemukan pasangan baru.")
                    ),
                    exercises = bab110Stage2Part1Exercises,
                    exercisesPart1 = bab110Stage2Part1Exercises,
                    exercisesPart2 = bab110Stage2Part2Exercises
                ),
                Lesson(
                    id = "u110_l3",
                    title = "Saling Dekat & Menopang",
                    subtitle = "Kosakata 靠, 靠近, 扶",
                    grammarNote = "Latihan percakapan sehari-hari untuk 靠, 靠近, 扶.",
                    newWords = listOf(
                        Word("w110_7", "靠", "kào", "Bersandar / mengandalkan", "Kosakata", "我们靠自己努力。", "Wǒmen kào zìjǐ nǔlì.", "Kita mengandalkan usaha sendiri."),
                        Word("w110_8", "靠近", "kàojìn", "Mendekati / dekat dengan", "Kosakata", "我家靠近学校，很方便。", "Wǒ jiā kàojìn xuéxiào, hěn fāngbiàn.", "Rumahku dekat dengan sekolah, sangat praktis."),
                        Word("w110_9", "扶", "fú", "Memapah / menopang", "Kosakata", "我家靠近学校，很方便。", "Wǒ jiā kàojìn xuéxiào, hěn fāngbiàn.", "Rumahku dekat dengan sekolah, sangat praktis.")
                    ),
                    exercises = bab110Stage3Part1Exercises,
                    exercisesPart1 = bab110Stage3Part1Exercises,
                    exercisesPart2 = bab110Stage3Part2Exercises
                ),
                Lesson(
                    id = "u110_l4",
                    title = "Berkunjung & Berkumpul",
                    subtitle = "Kosakata 前来, 围",
                    grammarNote = "Latihan percakapan sehari-hari untuk 前来, 围.",
                    newWords = listOf(
                        Word("w110_10", "前来", "qiánlái", "Datang berkunjung", "Kosakata", "欢迎大家前来参观。", "Huānyíng dàjiā qiánlái cānguān.", "Selamat datang semuanya untuk berkunjung."),
                        Word("w110_11", "围", "wéi", "Mengelilingi / melingkar", "Kosakata", "很多朋友前来祝贺他的生日。", "Hěnduō péngyou qiánlái zhùhè tāde shēngrì.", "Banyak teman datang memberi selamat ulang tahun kepadanya.")
                    ),
                    exercises = bab110Stage4Part1Exercises,
                    exercisesPart1 = bab110Stage4Part1Exercises,
                    exercisesPart2 = bab110Stage4Part2Exercises
                ),
                Lesson(
                    id = "u110_l5",
                    title = "Hal Positif & Keberuntungan",
                    subtitle = "Kosakata 良好, 好运, 有助于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 良好, 好运, 有助于.",
                    newWords = listOf(
                        Word("w110_12", "良好", "liánghǎo", "Baik / positif", "Kosakata", "祝你好运！", "Zhù nǐ hǎoyùn!", "Semoga kamu beruntung!"),
                        Word("w110_13", "好运", "hǎoyùn", "Keberuntungan", "Kosakata", "每天跑步有助于身体健康。", "Měitiān pǎobù yǒuzhùyú shēntǐ jiànkāng.", "Berlari setiap hari bermanfaat bagi kesehatan tubuh."),
                        Word("w110_14", "有助于", "yǒuzhùyú", "Bermanfaat bagi / membantu", "Kosakata", "每天跑步有助于身体健康。", "Měitiān pǎobù yǒuzhùyú shēntǐ jiànkāng.", "Berlari setiap hari bermanfaat bagi kesehatan tubuh.")
                    ),
                    exercises = bab110Stage5Part1Exercises,
                    exercisesPart1 = bab110Stage5Part1Exercises,
                    exercisesPart2 = bab110Stage5Part2Exercises
                ),
                Lesson(
                    id = "u110_l6",
                    title = "Kesamaan & Perumpamaan",
                    subtitle = "Kosakata 如同, 同一",
                    grammarNote = "Latihan percakapan sehari-hari untuk 如同, 同一.",
                    newWords = listOf(
                        Word("w110_15", "如同", "rútóng", "Bagaikan / seperti", "Kosakata", "我们在同一学校。", "Wǒmen zài tóngyī xuéxiào.", "Kami berada di sekolah yang sama."),
                        Word("w110_16", "同一", "tóngyī", "Sama / tunggal", "Kosakata", "这两个词有同一意思。", "Zhèliǎngge cí yǒu tóngyī yìsi.", "Kedua kata ini memiliki arti yang sama.")
                    ),
                    exercises = bab110Stage6Part1Exercises,
                    exercisesPart1 = bab110Stage6Part1Exercises,
                    exercisesPart2 = bab110Stage6Part2Exercises
                ),
                Lesson(
                    id = "u110_l7",
                    title = "Waktu Tepat & Segera",
                    subtitle = "Kosakata 刚好, 尽快",
                    grammarNote = "Latihan percakapan sehari-hari untuk 刚好, 尽快.",
                    newWords = listOf(
                        Word("w110_17", "刚好", "gānghǎo", "Kebetulan / pas sekali", "Kosakata", "这件衣服刚好。", "Zhè jiàn yīfu gānghǎo.", "Baju ini ukurannya pas sekali."),
                        Word("w110_18", "尽快", "jǐnkuài", "Secepat mungkin", "Kosakata", "我刚好想去买水果。", "Wǒ gānghǎo xiǎng qù mǎi shuǐguǒ.", "Kebetulan aku ingin pergi membeli buah.")
                    ),
                    exercises = bab110Stage7Part1Exercises,
                    exercisesPart1 = bab110Stage7Part1Exercises,
                    exercisesPart2 = bab110Stage7Part2Exercises
                ),
                Lesson(
                    id = "u110_l8",
                    title = "Kegemaran & Menghapus",
                    subtitle = "Kosakata 好, 删",
                    grammarNote = "Latihan percakapan sehari-hari untuk 好, 删.",
                    newWords = listOf(
                        Word("w110_19", "好", "hào", "Gemar / suka", "Kosakata", "他很好学。", "Tā hěn hào xué.", "Dia sangat gemar belajar."),
                        Word("w110_20", "删", "shān", "Menghapus", "Kosakata", "弟弟非常好动，坐不住。", "Dìdi fēicháng hàodòng, zuò bù zhù.", "Adik sangat aktif bergerak, tidak bisa duduk diam.")
                    ),
                    exercises = bab110Stage8Part1Exercises,
                    exercisesPart1 = bab110Stage8Part1Exercises,
                    exercisesPart2 = bab110Stage8Part2Exercises
                )
            )
        ),

        // ==================== BAB 111 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_111",
            unitNumber = 111,
            title = "Percintaan, Pernikahan & Dinamika Keluarga",
            subtitle = "Kisah cinta, romansa, pernikahan, pasangan hidup, dan peran keluarga",
            bannerTitle = "Percintaan & Keluarga",
            emoji = "",
            level = "Level 111 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u111_n1", "Cinta & Patah Hati", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u111_l1"),
                PathNode("u111_n2", "Pernikahan & Rumah Tangga", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u111_l2"),
                PathNode("u111_n3", "Pasangan & Kasih Keluarga", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u111_l3"),
                PathNode("u111_n4", "Putra-Putri dalam Keluarga", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u111_l4"),
                PathNode("u111_n5", "Kerabat & Orang Tua", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u111_l5"),
                PathNode("u111_n6", "Sosok Perempuan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u111_l6"),
                PathNode("u111_n7", "Kecocokan & Pengiriman", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u111_l7"),
                PathNode("u111_n8", "Surat, Perangko & Huruf", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u111_l8"),
                PathNode("u111_n9", "Kuis Cerita Bab 111", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u111_l1"),
                PathNode("u111_n10", "Review & Checkpoint Bab 111", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u111_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u111_l1",
                    title = "Cinta & Patah Hati",
                    subtitle = "Kosakata 恋爱, 失恋, 热爱",
                    grammarNote = "Latihan percakapan sehari-hari untuk 恋爱, 失恋, 热爱.",
                    newWords = listOf(
                        Word("w111_1", "恋爱", "liàn’ài", "Jatuh cinta / pacaran", "Kosakata", "我热爱音乐。", "Wǒ rè’ài yīnyuè.", "Aku sangat mencintai musik."),
                        Word("w111_2", "失恋", "shīliàn", "Patah hati / putus cinta", "Kosakata", "他失恋了，心情很不好。", "Tā shīliàn le, xīnqíng hěn bùhǎo.", "Dia patah hati, suasana hatinya sangat buruk."),
                        Word("w111_3", "热爱", "rè’ài", "Mencintai mendalam", "Kosakata", "他失恋了，心情很不好。", "Tā shīliàn le, xīnqíng hěn bùhǎo.", "Dia patah hati, suasana hatinya sangat buruk.")
                    ),
                    exercises = bab111Stage1Part1Exercises,
                    exercisesPart1 = bab111Stage1Part1Exercises,
                    exercisesPart2 = bab111Stage1Part2Exercises
                ),
                Lesson(
                    id = "u111_l2",
                    title = "Pernikahan & Rumah Tangga",
                    subtitle = "Kosakata 婚礼, 夫妇, 离婚",
                    grammarNote = "Latihan percakapan sehari-hari untuk 婚礼, 夫妇, 离婚.",
                    newWords = listOf(
                        Word("w111_4", "婚礼", "hūnlǐ", "Upacara pernikahan", "Kosakata", "婚礼非常热闹。", "Hūnlǐ fēicháng rènao.", "Upacara pernikahannya sangat meriah."),
                        Word("w111_5", "夫妇", "fūfù", "Pasangan suami istri", "Kosakata", "明天我们去参加哥哥婚礼。", "Míngtiān wǒmen qù cānjiā gēge hūnlǐ.", "Besok kami pergi menghadiri pernikahan kakak."),
                        Word("w111_6", "离婚", "líhūn", "Bercerai", "Kosakata", "明天我们去参加哥哥婚礼。", "Míngtiān wǒmen qù cānjiā gēge hūnlǐ.", "Besok kami pergi menghadiri pernikahan kakak.")
                    ),
                    exercises = bab111Stage2Part1Exercises,
                    exercisesPart1 = bab111Stage2Part1Exercises,
                    exercisesPart2 = bab111Stage2Part2Exercises
                ),
                Lesson(
                    id = "u111_l3",
                    title = "Pasangan & Kasih Keluarga",
                    subtitle = "Kosakata 老婆, 亲爱, 亲情",
                    grammarNote = "Latihan percakapan sehari-hari untuk 老婆, 亲爱, 亲情.",
                    newWords = listOf(
                        Word("w111_7", "老婆", "lǎopo", "Istri", "Kosakata", "他很爱老婆。", "Tā hěn ài lǎopo.", "Dia sangat mencintai istrinya."),
                        Word("w111_8", "亲爱", "qīn’ài", "Tersayang / terkasih", "Kosakata", "亲情是世界上最温暖的。", "Qīnqíng shì shìjièshàng zuì wēnnuǎn de.", "Kasih sayang keluarga adalah yang paling hangat di dunia."),
                        Word("w111_9", "亲情", "qīnqíng", "Kasih sayang keluarga", "Kosakata", "亲情是世界上最温暖的。", "Qīnqíng shì shìjièshàng zuì wēnnuǎn de.", "Kasih sayang keluarga adalah yang paling hangat di dunia.")
                    ),
                    exercises = bab111Stage3Part1Exercises,
                    exercisesPart1 = bab111Stage3Part1Exercises,
                    exercisesPart2 = bab111Stage3Part2Exercises
                ),
                Lesson(
                    id = "u111_l4",
                    title = "Putra-Putri dalam Keluarga",
                    subtitle = "Kosakata 儿女, 子女",
                    grammarNote = "Latihan percakapan sehari-hari untuk 儿女, 子女.",
                    newWords = listOf(
                        Word("w111_10", "儿女", "érnǚ", "Putra dan putri", "Kosakata", "父母很爱儿女。", "Fùmǔ hěn ài érnǚ.", "Orang tua sangat menyayangi putra-putrinya."),
                        Word("w111_11", "子女", "zǐnǚ", "Putra-putri / anak", "Kosakata", "奶奶的儿女在大城市工作。", "Nǎinai de érnǚ zài dàchéngshì gōngzuò.", "Putra-putri nenek bekerja di kota besar.")
                    ),
                    exercises = bab111Stage4Part1Exercises,
                    exercisesPart1 = bab111Stage4Part1Exercises,
                    exercisesPart2 = bab111Stage4Part2Exercises
                ),
                Lesson(
                    id = "u111_l5",
                    title = "Kerabat & Orang Tua",
                    subtitle = "Kosakata 大妈, 大爷, 姥爷",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大妈, 大爷, 姥爷.",
                    newWords = listOf(
                        Word("w111_12", "大妈", "dàmā", "Bibi / ibu paruh baya", "Kosakata", "大妈，您好！", "Dàmā, nín hǎo!", "Halo, Bibi!"),
                        Word("w111_13", "大爷", "dàye", "Paman / kakek", "Kosakata", "大爷每天早上在公园散步。", "Dàye měitiān zǎoshang zài gōngyuán sànbù.", "Paman berjalan santai di taman setiap pagi."),
                        Word("w111_14", "姥爷", "lǎoye", "Kakek (pihak ibu)", "Kosakata", "大爷每天早上在公园散步。", "Dàye měitiān zǎoshang zài gōngyuán sànbù.", "Paman berjalan santai di taman setiap pagi.")
                    ),
                    exercises = bab111Stage5Part1Exercises,
                    exercisesPart1 = bab111Stage5Part1Exercises,
                    exercisesPart2 = bab111Stage5Part2Exercises
                ),
                Lesson(
                    id = "u111_l6",
                    title = "Sosok Perempuan",
                    subtitle = "Kosakata 妇女, 女子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 妇女, 女子.",
                    newWords = listOf(
                        Word("w111_15", "妇女", "fùnǚ", "Kaum wanita", "Kosakata", "今天是妇女节。", "Jīntiān shì fùnǚ jié.", "Hari ini adalah Hari Perempuan."),
                        Word("w111_16", "女子", "nǚzǐ", "Wanita / putri", "Kosakata", "这位女子汉语说得很好。", "Zhèwèi nǚzǐ Hànyǔ shuō de hěnhǎo.", "Wanita ini berbicara bahasa Mandarin dengan sangat baik.")
                    ),
                    exercises = bab111Stage6Part1Exercises,
                    exercisesPart1 = bab111Stage6Part1Exercises,
                    exercisesPart2 = bab111Stage6Part2Exercises
                ),
                Lesson(
                    id = "u111_l7",
                    title = "Kecocokan & Pengiriman",
                    subtitle = "Kosakata 配, 配送",
                    grammarNote = "Latihan percakapan sehari-hari untuk 配, 配送.",
                    newWords = listOf(
                        Word("w111_17", "配", "pèi", "Serasi / mencocokkan", "Kosakata", "这颜色很配你。", "Zhè yánsè hěn pèi nǐ.", "Warna ini sangat cocok denganmu."),
                        Word("w111_18", "配送", "pèisòng", "Pengiriman / antar", "Kosakata", "白衬衫配黑裤子很好看。", "Bái chènshān pèi hēi kùzi hěnhǎokàn.", "Kemeja putih dipadukan celana hitam sangat bagus.")
                    ),
                    exercises = bab111Stage7Part1Exercises,
                    exercisesPart1 = bab111Stage7Part1Exercises,
                    exercisesPart2 = bab111Stage7Part2Exercises
                ),
                Lesson(
                    id = "u111_l8",
                    title = "Surat, Perangko & Huruf",
                    subtitle = "Kosakata 邮票, 字母",
                    grammarNote = "Latihan percakapan sehari-hari untuk 邮票, 字母.",
                    newWords = listOf(
                        Word("w111_19", "邮票", "yóupiào", "Perangko", "Kosakata", "我喜欢集邮票。", "Wǒ xǐhuan jí yóupiào.", "Aku suka mengoleksi perangko."),
                        Word("w111_20", "字母", "zìmǔ", "Huruf alfabet", "Kosakata", "爷爷收集了很多漂亮邮票。", "Yéye shōují le hěnduō piàoliang yóupiào.", "Kakek mengoleksi banyak perangko yang indah.")
                    ),
                    exercises = bab111Stage8Part1Exercises,
                    exercisesPart1 = bab111Stage8Part1Exercises,
                    exercisesPart2 = bab111Stage8Part2Exercises
                )
            )
        ),

        // ==================== BAB 112 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_112",
            unitNumber = 112,
            title = "Etika Pergaulan, Sopan Santun & Penghormatan",
            subtitle = "Tata krama, salam hormat, tamu kehormatan, pujian, dan kesantunan",
            bannerTitle = "Etika & Sopan Santun",
            emoji = "",
            level = "Level 112 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u112_n1", "Tamu & Tuan Rumah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u112_l1"),
                PathNode("u112_n2", "Menyambut & Menjamu Tamu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u112_l2"),
                PathNode("u112_n3", "Sapaan & Rasa Hormat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u112_l3"),
                PathNode("u112_n4", "Pujian & Hubungan Sosial", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u112_l4"),
                PathNode("u112_n5", "Menunggu & Menantikan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u112_l5"),
                PathNode("u112_n6", "Perhatian & Perlakuan Penting", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u112_l6"),
                PathNode("u112_n7", "Ranah Pribadi & Penyair", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u112_l7"),
                PathNode("u112_n8", "Mengulang & Mundur", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u112_l8"),
                PathNode("u112_n9", "Kuis Cerita Bab 112", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u112_l1"),
                PathNode("u112_n10", "Review & Checkpoint Bab 112", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u112_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u112_l1",
                    title = "Tamu & Tuan Rumah",
                    subtitle = "Kosakata 光临, 嘉宾, 主人",
                    grammarNote = "Latihan percakapan sehari-hari untuk 光临, 嘉宾, 主人.",
                    newWords = listOf(
                        Word("w112_1", "光临", "guānglín", "Berkenan hadir / selamat datang", "Kosakata", "欢迎光临我们店！", "Huānyíng guānglín wǒmen diàn!", "Selamat datang di toko kami!"),
                        Word("w112_2", "嘉宾", "jiābīn", "Tamu kehormatan", "Kosakata", "今天来了很多重要嘉宾。", "Jīntiān lái le hěnduō zhòngyào jiābīn.", "Hari ini datang banyak tamu kehormatan penting."),
                        Word("w112_3", "主人", "zhǔrén", "Tuan rumah / pemilik", "Kosakata", "今天来了很多重要嘉宾。", "Jīntiān lái le hěnduō zhòngyào jiābīn.", "Hari ini datang banyak tamu kehormatan penting.")
                    ),
                    exercises = bab112Stage1Part1Exercises,
                    exercisesPart1 = bab112Stage1Part1Exercises,
                    exercisesPart2 = bab112Stage1Part2Exercises
                ),
                Lesson(
                    id = "u112_l2",
                    title = "Menyambut & Menjamu Tamu",
                    subtitle = "Kosakata 迎, 迎接, 接待",
                    grammarNote = "Latihan percakapan sehari-hari untuk 迎, 迎接, 接待.",
                    newWords = listOf(
                        Word("w112_4", "迎", "yíng", "Menyambut / menghadap", "Kosakata", "我们去迎接客人。", "Wǒmen qù yíngjiē kèrén.", "Kami pergi menyambut tamu."),
                        Word("w112_5", "迎接", "yíngjiē", "Menyambut / menyongsong", "Kosakata", "大家一起迎接新一年。", "Dàjiā yīqǐ yíngjiē xīn yī nián.", "Semua orang bersama-sama menyambut tahun baru."),
                        Word("w112_6", "接待", "jiēdài", "Menjamu / menerima tamu", "Kosakata", "大家一起迎接新一年。", "Dàjiā yīqǐ yíngjiē xīn yī nián.", "Semua orang bersama-sama menyambut tahun baru.")
                    ),
                    exercises = bab112Stage2Part1Exercises,
                    exercisesPart1 = bab112Stage2Part1Exercises,
                    exercisesPart2 = bab112Stage2Part2Exercises
                ),
                Lesson(
                    id = "u112_l3",
                    title = "Sapaan & Rasa Hormat",
                    subtitle = "Kosakata 贵姓, 太太, 尊敬",
                    grammarNote = "Latihan percakapan sehari-hari untuk 贵姓, 太太, 尊敬.",
                    newWords = listOf(
                        Word("w112_7", "贵姓", "guìxìng", "Marga Anda (hormat)", "Kosakata", "请问，您贵姓？", "Qǐngwèn, nín guìxìng?", "Permisi, siapa marga Anda?"),
                        Word("w112_8", "太太", "tàitai", "Nyonya / istri (hormat)", "Kosakata", "这位是王先生的太太。", "Zhèwèi shì Wángxiānsheng de tàitai.", "Ini adalah istri Tuan Wang."),
                        Word("w112_9", "尊敬", "zūnjìng", "Menghormati", "Kosakata", "这位是王先生的太太。", "Zhèwèi shì Wángxiānsheng de tàitai.", "Ini adalah istri Tuan Wang.")
                    ),
                    exercises = bab112Stage3Part1Exercises,
                    exercisesPart1 = bab112Stage3Part1Exercises,
                    exercisesPart2 = bab112Stage3Part2Exercises
                ),
                Lesson(
                    id = "u112_l4",
                    title = "Pujian & Hubungan Sosial",
                    subtitle = "Kosakata 称赞, 人际",
                    grammarNote = "Latihan percakapan sehari-hari untuk 称赞, 人际.",
                    newWords = listOf(
                        Word("w112_10", "称赞", "chēngzàn", "Memuji", "Kosakata", "大家都称赞他。", "Dàjiā dōu chēngzàn tā.", "Semua orang memujinya."),
                        Word("w112_11", "人际", "rénjì", "Antarpribadi", "Kosakata", "老师称赞了妹妹的画。", "Lǎoshī chēngzàn le mèimei de huà.", "Guru memuji lukisan adik perempuan.")
                    ),
                    exercises = bab112Stage4Part1Exercises,
                    exercisesPart1 = bab112Stage4Part1Exercises,
                    exercisesPart2 = bab112Stage4Part2Exercises
                ),
                Lesson(
                    id = "u112_l5",
                    title = "Menunggu & Menantikan",
                    subtitle = "Kosakata 等待, 期待",
                    grammarNote = "Latihan percakapan sehari-hari untuk 等待, 期待.",
                    newWords = listOf(
                        Word("w112_12", "等待", "děngdài", "Menunggu", "Kosakata", "请耐心等待。", "Qǐng nàixīn děngdài.", "Harap menunggu dengan sabar."),
                        Word("w112_13", "期待", "qīdài", "Menantikan / berharap", "Kosakata", "大家在门口等待火车进站。", "Dàjiā zài ménkǒu děngdài huǒchē jìnzhàn.", "Semua orang menunggu kereta masuk di pintu.")
                    ),
                    exercises = bab112Stage5Part1Exercises,
                    exercisesPart1 = bab112Stage5Part1Exercises,
                    exercisesPart2 = bab112Stage5Part2Exercises
                ),
                Lesson(
                    id = "u112_l6",
                    title = "Perhatian & Perlakuan Penting",
                    subtitle = "Kosakata 注重, 重大, 待遇",
                    grammarNote = "Latihan percakapan sehari-hari untuk 注重, 重大, 待遇.",
                    newWords = listOf(
                        Word("w112_14", "注重", "zhùzhòng", "Mementingkan / memperhatikan", "Kosakata", "她很注重健康。", "Tā hěn zhùzhòng jiànkāng.", "Dia sangat mementingkan kesehatan."),
                        Word("w112_15", "重大", "zhòngdà", "Besar / sangat penting", "Kosakata", "这是一件重大的事情。", "Zhèshì yījiàn zhòngdà de shìqing.", "Ini adalah hal yang sangat penting."),
                        Word("w112_16", "待遇", "dàiyù", "Perlakuan / gaji", "Kosakata", "这是一件重大的事情。", "Zhèshì yījiàn zhòngdà de shìqing.", "Ini adalah hal yang sangat penting.")
                    ),
                    exercises = bab112Stage6Part1Exercises,
                    exercisesPart1 = bab112Stage6Part1Exercises,
                    exercisesPart2 = bab112Stage6Part2Exercises
                ),
                Lesson(
                    id = "u112_l7",
                    title = "Ranah Pribadi & Penyair",
                    subtitle = "Kosakata 私人, 诗人",
                    grammarNote = "Latihan percakapan sehari-hari untuk 私人, 诗人.",
                    newWords = listOf(
                        Word("w112_17", "私人", "sīrén", "Pribadi / privat", "Kosakata", "这是私人事情。", "Zhè shì sīrén shìqing.", "Ini adalah urusan pribadi."),
                        Word("w112_18", "诗人", "shīrén", "Penyair", "Kosakata", "不要随便问别人私人问题。", "Bùyào suíbiàn wèn biérén sīrén wèntí.", "Jangan sembarangan menanyakan masalah pribadi orang lain.")
                    ),
                    exercises = bab112Stage7Part1Exercises,
                    exercisesPart1 = bab112Stage7Part1Exercises,
                    exercisesPart2 = bab112Stage7Part2Exercises
                ),
                Lesson(
                    id = "u112_l8",
                    title = "Mengulang & Mundur",
                    subtitle = "Kosakata 重复, 退",
                    grammarNote = "Latihan percakapan sehari-hari untuk 重复, 退.",
                    newWords = listOf(
                        Word("w112_19", "重复", "chóngfù", "Mengulang", "Kosakata", "请重复一遍。", "Qǐng chóngfù yī biàn.", "Tolong ulangi satu kali."),
                        Word("w112_20", "退", "tuì", "Mundur / mengembalikan", "Kosakata", "这句话你已经重复三次了。", "Zhèjùhuà nǐ yǐjīng chóngfù sāncì le.", "Kalimat ini sudah kamu ulang tiga kali.")
                    ),
                    exercises = bab112Stage8Part1Exercises,
                    exercisesPart1 = bab112Stage8Part1Exercises,
                    exercisesPart2 = bab112Stage8Part2Exercises
                )
            )
        ),

        // ==================== BAB 113 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_113",
            unitNumber = 113,
            title = "Konflik, Kesalahpahaman & Rekonsiliasi",
            subtitle = "Perselisihan, keluhan, kesalahpahaman, komunikasi jujur, dan berdamai",
            bannerTitle = "Konflik & Rekonsiliasi",
            emoji = "",
            level = "Level 113 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u113_n1", "Pertengkaran & Keluhan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u113_l1"),
                PathNode("u113_n2", "Konflik & Meredakan Masalah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u113_l2"),
                PathNode("u113_n3", "Saling Menghargai & Patuh", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u113_l3"),
                PathNode("u113_n4", "Urusan Penting & Usaha", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u113_l4"),
                PathNode("u113_n5", "Waktu & Kebiasaan Umum", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u113_l5"),
                PathNode("u113_n6", "Kategori & Kepemilikan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u113_l6"),
                PathNode("u113_n7", "Kerusakan, Pengembalian & Nasib", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u113_l7"),
                PathNode("u113_n8", "Arah & Mengipasi", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u113_l8"),
                PathNode("u113_n9", "Kuis Cerita Bab 113", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u113_l1"),
                PathNode("u113_n10", "Review & Checkpoint Bab 113", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u113_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u113_l1",
                    title = "Pertengkaran & Keluhan",
                    subtitle = "Kosakata 吵, 骂, 抱怨",
                    grammarNote = "Latihan percakapan sehari-hari untuk 吵, 骂, 抱怨.",
                    newWords = listOf(
                        Word("w113_1", "吵", "chǎo", "Bising / bertengkar", "Kosakata", "外面太吵了。", "Wàimiàn tài chǎo le.", "Di luar terlalu bising."),
                        Word("w113_2", "骂", "mà", "Memarahi", "Kosakata", "他们昨天为小事吵起来。", "Tāmen zuótiān wèi xiǎoshì chǎo qǐlái.", "Kemarin mereka bertengkar karena hal kecil."),
                        Word("w113_3", "抱怨", "bàoyuàn", "Mengeluh", "Kosakata", "他们昨天为小事吵起来。", "Tāmen zuótiān wèi xiǎoshì chǎo qǐlái.", "Kemarin mereka bertengkar karena hal kecil.")
                    ),
                    exercises = bab113Stage1Part1Exercises,
                    exercisesPart1 = bab113Stage1Part1Exercises,
                    exercisesPart2 = bab113Stage1Part2Exercises
                ),
                Lesson(
                    id = "u113_l2",
                    title = "Konflik & Meredakan Masalah",
                    subtitle = "Kosakata 矛盾, 怪, 缓解",
                    grammarNote = "Latihan percakapan sehari-hari untuk 矛盾, 怪, 缓解.",
                    newWords = listOf(
                        Word("w113_4", "矛盾", "máodùn", "Konflik / kontradiksi", "Kosakata", "别怪我！", "Bié guài wǒ!", "Jangan salahkan aku!"),
                        Word("w113_5", "怪", "guài", "Menyalahkan / aneh", "Kosakata", "听音乐可以缓解工作压力。", "Tīng yīnyuè kěyǐ huǎnjiě gōngzuò yālì.", "Mendengarkan musik dapat meredakan tekanan kerja."),
                        Word("w113_6", "缓解", "huǎnjiě", "Meredakan / meringankan", "Kosakata", "听音乐可以缓解工作压力。", "Tīng yīnyuè kěyǐ huǎnjiě gōngzuò yālì.", "Mendengarkan musik dapat meredakan tekanan kerja.")
                    ),
                    exercises = bab113Stage2Part1Exercises,
                    exercisesPart1 = bab113Stage2Part1Exercises,
                    exercisesPart2 = bab113Stage2Part2Exercises
                ),
                Lesson(
                    id = "u113_l3",
                    title = "Saling Menghargai & Patuh",
                    subtitle = "Kosakata 彼此, 遵守",
                    grammarNote = "Latihan percakapan sehari-hari untuk 彼此, 遵守.",
                    newWords = listOf(
                        Word("w113_7", "彼此", "bǐcǐ", "Satu sama lain", "Kosakata", "我们信任彼此。", "Wǒmen xìnrèn bǐcǐ.", "Kami saling mempercayai satu sama lain."),
                        Word("w113_8", "遵守", "zūnshǒu", "Mematuhi", "Kosakata", "好朋友应该互相理解彼此。", "Hǎo péngyou yīnggāi hùxiāng lǐjiě bǐcǐ.", "Teman baik seharusnya saling memahami satu sama lain.")
                    ),
                    exercises = bab113Stage3Part1Exercises,
                    exercisesPart1 = bab113Stage3Part1Exercises,
                    exercisesPart2 = bab113Stage3Part2Exercises
                ),
                Lesson(
                    id = "u113_l4",
                    title = "Urusan Penting & Usaha",
                    subtitle = "Kosakata 大事, 争取, 搞",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大事, 争取, 搞.",
                    newWords = listOf(
                        Word("w113_9", "大事", "dàshì", "Hal penting / urusan besar", "Kosakata", "这是一件大事。", "Zhè shì yī jiàn dàshì.", "Ini adalah urusan besar."),
                        Word("w113_10", "争取", "zhēngqǔ", "Berusaha meraih", "Kosakata", "我们争取下次考得更好。", "Wǒmen zhēngqǔ xiàcì kǎo de gènghǎo.", "Kami berusaha meraih nilai lebih baik lain kali."),
                        Word("w113_11", "搞", "gǎo", "Mengurus / melakukan", "Kosakata", "我们争取下次考得更好。", "Wǒmen zhēngqǔ xiàcì kǎo de gènghǎo.", "Kami berusaha meraih nilai lebih baik lain kali.")
                    ),
                    exercises = bab113Stage4Part1Exercises,
                    exercisesPart1 = bab113Stage4Part1Exercises,
                    exercisesPart2 = bab113Stage4Part2Exercises
                ),
                Lesson(
                    id = "u113_l5",
                    title = "Waktu & Kebiasaan Umum",
                    subtitle = "Kosakata 此前, 通常",
                    grammarNote = "Latihan percakapan sehari-hari untuk 此前, 通常.",
                    newWords = listOf(
                        Word("w113_12", "此前", "cǐqián", "Sebelum ini", "Kosakata", "我此前没来过。", "Wǒ cǐqián méi lái guo.", "Aku belum pernah datang sebelum ini."),
                        Word("w113_13", "通常", "tōngcháng", "Biasanya / umumnya", "Kosakata", "此前我们已经讨论过这事。", "Cǐqián wǒmen yǐjīng tǎolùn guo zhèshì.", "Sebelum ini kami sudah mendiskusikan hal ini.")
                    ),
                    exercises = bab113Stage5Part1Exercises,
                    exercisesPart1 = bab113Stage5Part1Exercises,
                    exercisesPart2 = bab113Stage5Part2Exercises
                ),
                Lesson(
                    id = "u113_l6",
                    title = "Kategori & Kepemilikan",
                    subtitle = "Kosakata 类型, 属于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 类型, 属于.",
                    newWords = listOf(
                        Word("w113_14", "类型", "lèixíng", "Jenis / tipe", "Kosakata", "你喜欢什么类型？", "Nǐ xǐhuan shénme lèixíng?", "Kamu suka jenis yang mana?"),
                        Word("w113_15", "属于", "shǔyú", "Milik / termasuk", "Kosakata", "我最喜欢这种类型电影。", "Wǒ zuì xǐhuan zhèzhǒng lèixíng diànyǐng.", "Aku paling suka film jenis ini.")
                    ),
                    exercises = bab113Stage6Part1Exercises,
                    exercisesPart1 = bab113Stage6Part1Exercises,
                    exercisesPart2 = bab113Stage6Part2Exercises
                ),
                Lesson(
                    id = "u113_l7",
                    title = "Kerusakan, Pengembalian & Nasib",
                    subtitle = "Kosakata 碎, 退还, 运气",
                    grammarNote = "Latihan percakapan sehari-hari untuk 碎, 退还, 运气.",
                    newWords = listOf(
                        Word("w113_16", "碎", "suì", "Pecah berkeping", "Kosakata", "杯子掉地上碎了。", "Bēizi diào dìshàng suì le.", "Gelas jatuh ke lantai dan pecah."),
                        Word("w113_17", "退还", "tuìhuán", "Mengembalikan uang / refund", "Kosakata", "商店已经把钱退还了。", "Shāngdiàn yǐjīng bǎ qián tuìhuán le.", "Toko sudah mengembalikan uangnya."),
                        Word("w113_18", "运气", "yùnqi", "Keberuntungan", "Kosakata", "商店已经把钱退还了。", "Shāngdiàn yǐjīng bǎ qián tuìhuán le.", "Toko sudah mengembalikan uangnya.")
                    ),
                    exercises = bab113Stage7Part1Exercises,
                    exercisesPart1 = bab113Stage7Part1Exercises,
                    exercisesPart2 = bab113Stage7Part2Exercises
                ),
                Lesson(
                    id = "u113_l8",
                    title = "Arah & Mengipasi",
                    subtitle = "Kosakata 朝, 扇",
                    grammarNote = "Latihan percakapan sehari-hari untuk 朝, 扇.",
                    newWords = listOf(
                        Word("w113_19", "朝", "cháo", "Menghadap / menuju", "Kosakata", "这间房朝南。", "Zhè jiān fáng cháo nán.", "Kamar ini menghadap selatan."),
                        Word("w113_20", "扇", "shān", "Mengipasi", "Kosakata", "他朝我笑着挥挥手。", "Tā cháo wǒ xiàozhe huī huīshǒu.", "Dia melambaikan tangan ke arahku sambil tersenyum.")
                    ),
                    exercises = bab113Stage8Part1Exercises,
                    exercisesPart1 = bab113Stage8Part1Exercises,
                    exercisesPart2 = bab113Stage8Part2Exercises
                )
            )
        ),

        // ==================== BAB 114 (NEW HSK 5 — MODUL MAKRO 1) ====================
        UnitCourse(
            id = "unit_114",
            unitNumber = 114,
            title = "Empati, Kepedulian & Dukungan Moral",
            subtitle = "Menghibur, menyemangati, memahami perasaan, dan memberi perhatian tulus",
            bannerTitle = "Empati & Dukungan Moral",
            emoji = "",
            level = "Level 114 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u114_n1", "Ketenangan, Penghiburan & Empati", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u114_l1"),
                PathNode("u114_n2", "Menjaga & Menghargai", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u114_l2"),
                PathNode("u114_n3", "Kepercayaan & Kredibilitas", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u114_l3"),
                PathNode("u114_n4", "Sandaran & Mengandalkan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u114_l4"),
                PathNode("u114_n5", "Dasar & Keterkaitan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u114_l5"),
                PathNode("u114_n6", "Apresiasi, Acara & Semangat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u114_l6"),
                PathNode("u114_n7", "Ganti Rugi & Penutupan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u114_l7"),
                PathNode("u114_n8", "Buah Pir & Menempelkan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u114_l8"),
                PathNode("u114_n9", "Kuis Cerita Bab 114", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u114_l1"),
                PathNode("u114_n10", "Review & Checkpoint Bab 114", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u114_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u114_l1",
                    title = "Ketenangan, Penghiburan & Empati",
                    subtitle = "Kosakata 安, 安慰, 同情",
                    grammarNote = "Latihan percakapan sehari-hari untuk 安, 安慰, 同情.",
                    newWords = listOf(
                        Word("w114_1", "安", "ān", "Damai / tenang / menenangkan", "Kosakata", "我心里很安。", "Wǒ xīnlǐ hěn ān.", "Hatiku sangat tenang."),
                        Word("w114_2", "安慰", "ānwèi", "Menghibur", "Kosakata", "朋友一直温柔地安慰我。", "Péngyou yīzhí wēnróu de ānwèi wǒ.", "Teman terus menghiburku dengan lembut."),
                        Word("w114_3", "同情", "tóngqíng", "Bersimpati", "Kosakata", "朋友一直温柔地安慰我。", "Péngyou yīzhí wēnróu de ānwèi wǒ.", "Teman terus menghiburku dengan lembut.")
                    ),
                    exercises = bab114Stage1Part1Exercises,
                    exercisesPart1 = bab114Stage1Part1Exercises,
                    exercisesPart2 = bab114Stage1Part2Exercises
                ),
                Lesson(
                    id = "u114_l2",
                    title = "Menjaga & Menghargai",
                    subtitle = "Kosakata 爱护, 珍惜, 宝贝",
                    grammarNote = "Latihan percakapan sehari-hari untuk 爱护, 珍惜, 宝贝.",
                    newWords = listOf(
                        Word("w114_4", "爱护", "àihù", "Merawat dengan baik", "Kosakata", "请爱护公园花草。", "Qǐng àihù gōngyuán huācǎo.", "Tolong rawat tanaman di taman."),
                        Word("w114_5", "珍惜", "zhēnxī", "Menghargai / menjaga", "Kosakata", "小宝宝是爸爸妈妈的宝贝。", "Xiǎobǎobao shì bàba māma de bǎobèi.", "Bayi kecil adalah buah hati ayah dan ibu."),
                        Word("w114_6", "宝贝", "bǎobèi", "Buah hati / pusaka", "Kosakata", "小宝宝是爸爸妈妈的宝贝。", "Xiǎobǎobao shì bàba māma de bǎobèi.", "Bayi kecil adalah buah hati ayah dan ibu.")
                    ),
                    exercises = bab114Stage2Part1Exercises,
                    exercisesPart1 = bab114Stage2Part1Exercises,
                    exercisesPart2 = bab114Stage2Part2Exercises
                ),
                Lesson(
                    id = "u114_l3",
                    title = "Kepercayaan & Kredibilitas",
                    subtitle = "Kosakata 信任, 信用",
                    grammarNote = "Latihan percakapan sehari-hari untuk 信任, 信用.",
                    newWords = listOf(
                        Word("w114_7", "信任", "xìnrèn", "Mempercayai", "Kosakata", "我非常信任你。", "Wǒ fēicháng xìnrèn nǐ.", "Aku sangat mempercayaimu."),
                        Word("w114_8", "信用", "xìnyòng", "Kredibilitas / kredit", "Kosakata", "谢谢大家对我的信任。", "Xièxie dàjiā duì wǒde xìnrèn.", "Terima kasih atas kepercayaan semuanya kepadaku.")
                    ),
                    exercises = bab114Stage3Part1Exercises,
                    exercisesPart1 = bab114Stage3Part1Exercises,
                    exercisesPart2 = bab114Stage3Part2Exercises
                ),
                Lesson(
                    id = "u114_l4",
                    title = "Sandaran & Mengandalkan",
                    subtitle = "Kosakata 依靠, 凭, 凭借",
                    grammarNote = "Latihan percakapan sehari-hari untuk 依靠, 凭, 凭借.",
                    newWords = listOf(
                        Word("w114_9", "依靠", "yīkào", "Bergantung / sandaran", "Kosakata", "请凭票入场。", "Qǐng píng piào rùchǎng.", "Silakan masuk dengan menunjukkan tiket."),
                        Word("w114_10", "凭", "píng", "Berdasarkan / mengandalkan", "Kosakata", "她凭借努力考上了大学。", "Tā píngjiè nǔlì kǎoshàng le dàxué.", "Dia masuk universitas dengan mengandalkan kerja keras."),
                        Word("w114_11", "凭借", "píngjiè", "Mengandalkan", "Kosakata", "她凭借努力考上了大学。", "Tā píngjiè nǔlì kǎoshàng le dàxué.", "Dia masuk universitas dengan mengandalkan kerja keras.")
                    ),
                    exercises = bab114Stage4Part1Exercises,
                    exercisesPart1 = bab114Stage4Part1Exercises,
                    exercisesPart2 = bab114Stage4Part2Exercises
                ),
                Lesson(
                    id = "u114_l5",
                    title = "Dasar & Keterkaitan",
                    subtitle = "Kosakata 依据, 相关",
                    grammarNote = "Latihan percakapan sehari-hari untuk 依据, 相关.",
                    newWords = listOf(
                        Word("w114_12", "依据", "yījù", "Dasar / berdasarkan", "Kosakata", "这话有依据吗？", "Zhè huà yǒu yījù ma?", "Apakah perkataan ini ada dasarnya?"),
                        Word("w114_13", "相关", "xiāngguān", "Berkaitan / relevan", "Kosakata", "请准备好所有相关的材料。", "Qǐng zhǔnbèihǎo suǒyǒu xiāngguān de cáiliào.", "Tolong siapkan semua dokumen yang berkaitan.")
                    ),
                    exercises = bab114Stage5Part1Exercises,
                    exercisesPart1 = bab114Stage5Part1Exercises,
                    exercisesPart2 = bab114Stage5Part2Exercises
                ),
                Lesson(
                    id = "u114_l6",
                    title = "Apresiasi, Acara & Semangat",
                    subtitle = "Kosakata 奖励, 主持, 鼓",
                    grammarNote = "Latihan percakapan sehari-hari untuk 奖励, 主持, 鼓.",
                    newWords = listOf(
                        Word("w114_14", "奖励", "jiǎnglì", "Memberi penghargaan", "Kosakata", "老师奖励了我。", "Lǎoshī jiǎnglì le wǒ.", "Guru memberiku penghargaan."),
                        Word("w114_15", "主持", "zhǔchí", "Memandu acara / memimpin", "Kosakata", "今天晚会由姐姐来主持。", "Jīntiān wǎnhuì yóu jiějie lái zhǔchí.", "Acara malam hari ini dipandu oleh kakak perempuan."),
                        Word("w114_16", "鼓", "gǔ", "Genderang / mendorong", "Kosakata", "今天晚会由姐姐来主持。", "Jīntiān wǎnhuì yóu jiějie lái zhǔchí.", "Acara malam hari ini dipandu oleh kakak perempuan.")
                    ),
                    exercises = bab114Stage6Part1Exercises,
                    exercisesPart1 = bab114Stage6Part1Exercises,
                    exercisesPart2 = bab114Stage6Part2Exercises
                ),
                Lesson(
                    id = "u114_l7",
                    title = "Ganti Rugi & Penutupan",
                    subtitle = "Kosakata 赔, 关闭",
                    grammarNote = "Latihan percakapan sehari-hari untuk 赔, 关闭.",
                    newWords = listOf(
                        Word("w114_17", "赔", "péi", "Mengganti rugi", "Kosakata", "商店已经关闭了。", "Shāngdiàn yǐjīng guānbì le.", "Toko sudah tutup."),
                        Word("w114_18", "关闭", "guānbì", "Menutup", "Kosakata", "离开房间前请关闭电脑。", "Líkāi fángjiān qián qǐng guānbì diànnǎo.", "Sebelum meninggalkan ruangan harap matikan komputer.")
                    ),
                    exercises = bab114Stage7Part1Exercises,
                    exercisesPart1 = bab114Stage7Part1Exercises,
                    exercisesPart2 = bab114Stage7Part2Exercises
                ),
                Lesson(
                    id = "u114_l8",
                    title = "Buah Pir & Menempelkan",
                    subtitle = "Kosakata 梨, 贴",
                    grammarNote = "Latihan percakapan sehari-hari untuk 梨, 贴.",
                    newWords = listOf(
                        Word("w114_19", "梨", "lí", "Buah pir", "Kosakata", "这个梨很甜。", "Zhè ge lí hěn tián.", "Buah pir ini sangat manis."),
                        Word("w114_20", "贴", "tiē", "Menempelkan", "Kosakata", "妈妈买了很多新鲜梨。", "Māma mǎi le hěnduō xīnxiān lí.", "Ibu membeli banyak buah pir segar.")
                    ),
                    exercises = bab114Stage8Part1Exercises,
                    exercisesPart1 = bab114Stage8Part1Exercises,
                    exercisesPart2 = bab114Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_115",
            unitNumber = 115,
            title = "Kebiasaan Sosial, Reputasi & Gaya Hidup",
            subtitle = "Gaya pergaulan, reputasi, citra diri, tren sosial, dan sikap hidup",
            bannerTitle = "Reputasi & Gaya Hidup",
            emoji = "",
            level = "Level 115 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u115_n1", "Gaya & Model Khas", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u115_l1"),
                PathNode("u115_n2", "Sikap Mental & Citra Diri", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u115_l2"),
                PathNode("u115_n3", "Ukuran Panjang & Lebar", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u115_l3"),
                PathNode("u115_n4", "Berhenti & Mencegah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u115_l4"),
                PathNode("u115_n5", "Menyerahkan & Mewakili", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u115_l5"),
                PathNode("u115_n6", "Buah Jeruk & Bambu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u115_l6"),
                PathNode("u115_n7", "Hewan Kelinci & Bebek", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u115_l7"),
                PathNode("u115_n8", "Benda Sehari-hari", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u115_l8"),
                PathNode("u115_n9", "Kuis Cerita Bab 115", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u115_l1"),
                PathNode("u115_n10", "Review & Checkpoint Bab 115", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u115_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u115_l1",
                    title = "Gaya & Model Khas",
                    subtitle = "Kosakata 风格, 样式, 式",
                    grammarNote = "Latihan percakapan sehari-hari untuk 风格, 样式, 式.",
                    newWords = listOf(
                        Word("w115_1", "风格", "fēnggé", "Gaya khas", "Kosakata", "我喜欢这种风格。", "Wǒ xǐhuan zhèzhǒng fēnggé.", "Aku suka gaya seperti ini."),
                        Word("w115_2", "样式", "yàngshì", "Model / corak", "Kosakata", "我们很喜欢吃中式早饭。", "Wǒmen hěn xǐhuan chī Zhōngshì zǎofàn.", "Kami sangat suka makan sarapan bergaya Tiongkok."),
                        Word("w115_3", "式", "shì", "Gaya / tipe", "Kosakata", "我们很喜欢吃中式早饭。", "Wǒmen hěn xǐhuan chī Zhōngshì zǎofàn.", "Kami sangat suka makan sarapan bergaya Tiongkok.")
                    ),
                    exercises = bab115Stage1Part1Exercises,
                    exercisesPart1 = bab115Stage1Part1Exercises,
                    exercisesPart2 = bab115Stage1Part2Exercises
                ),
                Lesson(
                    id = "u115_l2",
                    title = "Sikap Mental & Citra Diri",
                    subtitle = "Kosakata 心态, 形象, 男子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 心态, 形象, 男子.",
                    newWords = listOf(
                        Word("w115_4", "心态", "xīntài", "Pola pikir / sikap mental", "Kosakata", "要保持好心态。", "Yào bǎochí hǎo xīntài.", "Harus menjaga pola pikir yang baik."),
                        Word("w115_5", "形象", "xíngxiàng", "Citra / sosok", "Kosakata", "那位男子是我们新邻居。", "Nàwèi nánzǐ shì wǒmen xīn línjū.", "Pria itu adalah tetangga baru kami."),
                        Word("w115_6", "男子", "nánzǐ", "Pria / laki-laki", "Kosakata", "那位男子是我们新邻居。", "Nàwèi nánzǐ shì wǒmen xīn línjū.", "Pria itu adalah tetangga baru kami.")
                    ),
                    exercises = bab115Stage2Part1Exercises,
                    exercisesPart1 = bab115Stage2Part1Exercises,
                    exercisesPart2 = bab115Stage2Part2Exercises
                ),
                Lesson(
                    id = "u115_l3",
                    title = "Ukuran Panjang & Lebar",
                    subtitle = "Kosakata 长度, 宽度",
                    grammarNote = "Latihan percakapan sehari-hari untuk 长度, 宽度.",
                    newWords = listOf(
                        Word("w115_7", "长度", "chángdù", "Ukuran panjang", "Kosakata", "这桌子长度两米。", "Zhè zhuōzi chángdù liǎng mǐ.", "Panjang meja ini dua meter."),
                        Word("w115_8", "宽度", "kuāndù", "Ukuran lebar", "Kosakata", "这条路的宽度够两辆车。", "Zhètiáolù de kuāndù gòu liǎngliàng chē.", "Lebar jalan ini cukup untuk dua mobil.")
                    ),
                    exercises = bab115Stage3Part1Exercises,
                    exercisesPart1 = bab115Stage3Part1Exercises,
                    exercisesPart2 = bab115Stage3Part2Exercises
                ),
                Lesson(
                    id = "u115_l4",
                    title = "Berhenti & Mencegah",
                    subtitle = "Kosakata 止, 阻止",
                    grammarNote = "Latihan percakapan sehari-hari untuk 止, 阻止.",
                    newWords = listOf(
                        Word("w115_9", "止", "zhǐ", "Berhenti / batas", "Kosakata", "快阻止他！", "Kuài zǔzhǐ tā!", "Cepat hentikan dia!"),
                        Word("w115_10", "阻止", "zǔzhǐ", "Mencegah / menghentikan", "Kosakata", "谁都不能阻止我学习。", "Shéi dōu bùnéng zǔzhǐ wǒ xuéxí.", "Siapa pun tidak bisa menghalangiku belajar.")
                    ),
                    exercises = bab115Stage4Part1Exercises,
                    exercisesPart1 = bab115Stage4Part1Exercises,
                    exercisesPart2 = bab115Stage4Part2Exercises
                ),
                Lesson(
                    id = "u115_l5",
                    title = "Menyerahkan & Mewakili",
                    subtitle = "Kosakata 提交, 替",
                    grammarNote = "Latihan percakapan sehari-hari untuk 提交, 替.",
                    newWords = listOf(
                        Word("w115_11", "提交", "tíjiāo", "Menyerahkan / mengajukan", "Kosakata", "请明天提交作业。", "Qǐng míngtiān tíjiāo zuòyè.", "Harap serahkan tugas besok."),
                        Word("w115_12", "替", "tì", "Menggantikan / mewakili", "Kosakata", "请替我向父母问好。", "Qǐng tì wǒ xiàng fùmǔ wènhǎo.", "Tolong sampaikan salamku kepada orang tua.")
                    ),
                    exercises = bab115Stage5Part1Exercises,
                    exercisesPart1 = bab115Stage5Part1Exercises,
                    exercisesPart2 = bab115Stage5Part2Exercises
                ),
                Lesson(
                    id = "u115_l6",
                    title = "Buah Jeruk & Bambu",
                    subtitle = "Kosakata 橙子, 橘子, 竹子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 橙子, 橘子, 竹子.",
                    newWords = listOf(
                        Word("w115_13", "橙子", "chéngzi", "Jeruk manis", "Kosakata", "橙子非常甜。", "Chéngzi fēicháng tián.", "Jeruk manisnya sangat manis."),
                        Word("w115_14", "橘子", "júzi", "Jeruk mandarin", "Kosakata", "秋天的橘子又甜又好吃。", "Qiūtiān de júzi yòutián yòu hǎochī.", "Jeruk mandarin musim gugur manis dan lezat."),
                        Word("w115_15", "竹子", "zhúzi", "Bambu", "Kosakata", "秋天的橘子又甜又好吃。", "Qiūtiān de júzi yòutián yòu hǎochī.", "Jeruk mandarin musim gugur manis dan lezat.")
                    ),
                    exercises = bab115Stage6Part1Exercises,
                    exercisesPart1 = bab115Stage6Part1Exercises,
                    exercisesPart2 = bab115Stage6Part2Exercises
                ),
                Lesson(
                    id = "u115_l7",
                    title = "Hewan Kelinci & Bebek",
                    subtitle = "Kosakata 兔子, 鸭子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 兔子, 鸭子.",
                    newWords = listOf(
                        Word("w115_16", "兔子", "tùzi", "Kelinci", "Kosakata", "小白兔子很可爱。", "Xiǎobái tùzi hěn kě'ài.", "Kelinci putih kecil sangat lucu."),
                        Word("w115_17", "鸭子", "yāzi", "Bebek", "Kosakata", "几只鸭子在河里快乐游泳。", "Jǐzhī yāzi zài hélǐ kuàilè yóuyǒng.", "Beberapa ekor bebek berenang riang di sungai.")
                    ),
                    exercises = bab115Stage7Part1Exercises,
                    exercisesPart1 = bab115Stage7Part1Exercises,
                    exercisesPart2 = bab115Stage7Part2Exercises
                ),
                Lesson(
                    id = "u115_l8",
                    title = "Benda Sehari-hari",
                    subtitle = "Kosakata 叉子, 扇子, 铃",
                    grammarNote = "Latihan percakapan sehari-hari untuk 叉子, 扇子, 铃.",
                    newWords = listOf(
                        Word("w115_18", "叉子", "chāzi", "Garpu", "Kosakata", "我用叉子吃面。", "Wǒ yòng chāzi chī miàn.", "Aku makan mi pakai garpu."),
                        Word("w115_19", "扇子", "shànzi", "Kipas tangan", "Kosakata", "夏天奶奶喜欢拿着扇子。", "Xiàtiān nǎinai xǐhuan ná zhe shànzi.", "Di musim panas nenek suka memegang kipas tangan."),
                        Word("w115_20", "铃", "líng", "Bel / lonceng", "Kosakata", "夏天奶奶喜欢拿着扇子。", "Xiàtiān nǎinai xǐhuan ná zhe shànzi.", "Di musim panas nenek suka memegang kipas tangan.")
                    ),
                    exercises = bab115Stage8Part1Exercises,
                    exercisesPart1 = bab115Stage8Part1Exercises,
                    exercisesPart2 = bab115Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_116",
            unitNumber = 116,
            title = "Arsitektur Rumah, Ruangan & Tata Interior",
            subtitle = "Bagian rumah, balkon, ruang baca, kamar tidur, hunian, dan dekorasi",
            bannerTitle = "Arsitektur & Interior",
            emoji = "",
            level = "Level 116 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u116_n1", "Rumah dan Hunian", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u116_l1"),
                PathNode("u116_n2", "Penginapan dan Alamat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u116_l2"),
                PathNode("u116_n3", "Ruangan dalam Rumah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u116_l3"),
                PathNode("u116_n4", "Bagian dan Isi Bangunan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u116_l4"),
                PathNode("u116_n5", "Dekorasi dan Renovasi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u116_l5"),
                PathNode("u116_n6", "Fasilitas dan Gudang", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u116_l6"),
                PathNode("u116_n7", "Kantor Pos dan Cakupan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u116_l7"),
                PathNode("u116_n8", "Jas dan Waktu Malam", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u116_l8"),
                PathNode("u116_n9", "Kuis Cerita Bab 116", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u116_l1"),
                PathNode("u116_n10", "Review & Checkpoint Bab 116", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u116_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u116_l1",
                    title = "Rumah dan Hunian",
                    subtitle = "Kosakata 房屋, 住房, 居住",
                    grammarNote = "Latihan percakapan sehari-hari untuk 房屋, 住房, 居住.",
                    newWords = listOf(
                        Word("w116_1", "房屋", "fángwū", "Rumah / bangunan", "Kosakata", "这里房屋很新。", "Zhèlǐ fángwū hěn xīn.", "Rumah-rumah di sini sangat baru."),
                        Word("w116_2", "住房", "zhùfáng", "Hunian / perumahan", "Kosakata", "这套住房很大很舒服。", "Zhè tào zhùfáng hěndà hěn shūfu.", "Hunian ini sangat besar dan nyaman."),
                        Word("w116_3", "居住", "jūzhù", "Tinggal / bermukim", "Kosakata", "这套住房很大很舒服。", "Zhè tào zhùfáng hěndà hěn shūfu.", "Hunian ini sangat besar dan nyaman.")
                    ),
                    exercises = bab116Stage1Part1Exercises,
                    exercisesPart1 = bab116Stage1Part1Exercises,
                    exercisesPart2 = bab116Stage1Part2Exercises
                ),
                Lesson(
                    id = "u116_l2",
                    title = "Penginapan dan Alamat",
                    subtitle = "Kosakata 住宿, 住址, 租金",
                    grammarNote = "Latihan percakapan sehari-hari untuk 住宿, 住址, 租金.",
                    newWords = listOf(
                        Word("w116_4", "住宿", "zhùsù", "Menginap / penginapan", "Kosakata", "请写你的住址。", "Qǐng xiě nǐde zhùzhǐ.", "Tolong tulis alamat tempat tinggalmu."),
                        Word("w116_5", "住址", "zhùzhǐ", "Alamat tempat tinggal", "Kosakata", "我们明天在这家酒店住宿。", "Wǒmen míngtiān zài zhèjiā jiǔdiàn zhùsù.", "Besok kami menginap di hotel ini."),
                        Word("w116_6", "租金", "zūjīn", "Uang sewa", "Kosakata", "我们明天在这家酒店住宿。", "Wǒmen míngtiān zài zhèjiā jiǔdiàn zhùsù.", "Besok kami menginap di hotel ini.")
                    ),
                    exercises = bab116Stage2Part1Exercises,
                    exercisesPart1 = bab116Stage2Part1Exercises,
                    exercisesPart2 = bab116Stage2Part2Exercises
                ),
                Lesson(
                    id = "u116_l3",
                    title = "Ruangan dalam Rumah",
                    subtitle = "Kosakata 卧室, 书房, 阳台",
                    grammarNote = "Latihan percakapan sehari-hari untuk 卧室, 书房, 阳台.",
                    newWords = listOf(
                        Word("w116_7", "卧室", "wòshì", "Kamar tidur", "Kosakata", "我的卧室很干净。", "Wǒde wòshì hěn gānjìng.", "Kamar tidur saya sangat bersih."),
                        Word("w116_8", "书房", "shūfáng", "Ruang baca / kerja", "Kosakata", "妈妈喜欢在阳台喝茶。", "Māma xǐhuan zài yángtái hē chá.", "Ibu suka minum teh di balkon."),
                        Word("w116_9", "阳台", "yángtái", "Balkon", "Kosakata", "妈妈喜欢在阳台喝茶。", "Māma xǐhuan zài yángtái hē chá.", "Ibu suka minum teh di balkon.")
                    ),
                    exercises = bab116Stage3Part1Exercises,
                    exercisesPart1 = bab116Stage3Part1Exercises,
                    exercisesPart2 = bab116Stage3Part2Exercises
                ),
                Lesson(
                    id = "u116_l4",
                    title = "Bagian dan Isi Bangunan",
                    subtitle = "Kosakata 墙, 窗台, 内部",
                    grammarNote = "Latihan percakapan sehari-hari untuk 墙, 窗台, 内部.",
                    newWords = listOf(
                        Word("w116_10", "墙", "qiáng", "Dinding / tembok", "Kosakata", "这面墙很白。", "Zhè miàn qiáng hěn bái.", "Dinding ini sangat putih."),
                        Word("w116_11", "窗台", "chuāngtái", "Ambang jendela", "Kosakata", "这座房子的内部很漂亮。", "Zhèzuò fángzi de nèibù hěn piàoliang.", "Bagian dalam rumah ini sangat indah."),
                        Word("w116_12", "内部", "nèibù", "Bagian dalam / internal", "Kosakata", "这座房子的内部很漂亮。", "Zhèzuò fángzi de nèibù hěn piàoliang.", "Bagian dalam rumah ini sangat indah.")
                    ),
                    exercises = bab116Stage4Part1Exercises,
                    exercisesPart1 = bab116Stage4Part1Exercises,
                    exercisesPart2 = bab116Stage4Part2Exercises
                ),
                Lesson(
                    id = "u116_l5",
                    title = "Dekorasi dan Renovasi",
                    subtitle = "Kosakata 装饰, 装修",
                    grammarNote = "Latihan percakapan sehari-hari untuk 装饰, 装修.",
                    newWords = listOf(
                        Word("w116_13", "装饰", "zhuāngshì", "Dekorasi / menghias", "Kosakata", "我们正在装修房子。", "Wǒmen zhèngzài zhuāngxiū fángzi.", "Kami sedang merenovasi rumah."),
                        Word("w116_14", "装修", "zhuāngxiū", "Renovasi interior", "Kosakata", "她用鲜花装饰自己的房间。", "Tā yòng xiānhuā zhuāngshì zìjǐde fángjiān.", "Dia menghias kamarnya dengan bunga segar.")
                    ),
                    exercises = bab116Stage5Part1Exercises,
                    exercisesPart1 = bab116Stage5Part1Exercises,
                    exercisesPart2 = bab116Stage5Part2Exercises
                ),
                Lesson(
                    id = "u116_l6",
                    title = "Fasilitas dan Gudang",
                    subtitle = "Kosakata 病房, 库",
                    grammarNote = "Latihan percakapan sehari-hari untuk 病房, 库.",
                    newWords = listOf(
                        Word("w116_15", "病房", "bìngfáng", "Ruang rawat / bangsal", "Kosakata", "这间病房很安静。", "Zhè jiān bìngfáng hěn ānjìng.", "Ruang rawat ini sangat tenang."),
                        Word("w116_16", "库", "kù", "Gudang / penyimpanan", "Kosakata", "我们去病房看望生病的朋友。", "Wǒmen qù bìngfáng kànwàng shēngbìngde péngyou.", "Kami pergi ke ruang rawat menjenguk teman yang sakit.")
                    ),
                    exercises = bab116Stage6Part1Exercises,
                    exercisesPart1 = bab116Stage6Part1Exercises,
                    exercisesPart2 = bab116Stage6Part2Exercises
                ),
                Lesson(
                    id = "u116_l7",
                    title = "Kantor Pos dan Cakupan",
                    subtitle = "Kosakata 邮局, 在内",
                    grammarNote = "Latihan percakapan sehari-hari untuk 邮局, 在内.",
                    newWords = listOf(
                        Word("w116_17", "邮局", "yóujú", "Kantor pos", "Kosakata", "邮局在学校前面。", "Yóujú zài xuéxiào qiánmiàn.", "Kantor pos ada di depan sekolah."),
                        Word("w116_18", "在内", "zàinèi", "Termasuk / di dalam", "Kosakata", "早饭也包含在房费在内。", "Zǎofàn yě bāohán zài fángfèi zàinèi.", "Sarapan juga termasuk di dalam biaya kamar.")
                    ),
                    exercises = bab116Stage7Part1Exercises,
                    exercisesPart1 = bab116Stage7Part1Exercises,
                    exercisesPart2 = bab116Stage7Part2Exercises
                ),
                Lesson(
                    id = "u116_l8",
                    title = "Jas dan Waktu Malam",
                    subtitle = "Kosakata 西装, 夜间",
                    grammarNote = "Latihan percakapan sehari-hari untuk 西装, 夜间.",
                    newWords = listOf(
                        Word("w116_19", "西装", "xīzhuāng", "Setelan jas", "Kosakata", "他穿着黑色西装。", "Tā chuān zhe hēisè xīzhuāng.", "Dia mengenakan setelan jas hitam."),
                        Word("w116_20", "夜间", "yèjiān", "Malam hari", "Kosakata", "爸爸明天要穿新西装上班。", "Bàba míngtiān yào chuān xīnxīzhuāng shàngbān.", "Besok ayah akan memakai jas baru ke kantor.")
                    ),
                    exercises = bab116Stage8Part1Exercises,
                    exercisesPart1 = bab116Stage8Part1Exercises,
                    exercisesPart2 = bab116Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_117",
            unitNumber = 117,
            title = "Perabotan, Peralatan Rumah & Kerapian",
            subtitle = "Furnitur, perkakas dapur, elektronik rumah tangga, barang harian, dan penataan rapi",
            bannerTitle = "Perabotan & Kerapian",
            emoji = "",
            level = "Level 117 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u117_n1", "Selimut, Seprai & Peralatan Listrik", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u117_l1"),
                PathNode("u117_n2", "Lemari, Panci, Hotpot & Elektronik", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u117_l2"),
                PathNode("u117_n3", "Syarat, Memiliki, Saku & Naga", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u117_l3"),
                PathNode("u117_n4", "Baskom, Lengkap & Kebutuhan Harian", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u117_l4"),
                PathNode("u117_n5", "Siaran, Lampu Meja, Rapi & Utuh", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u117_l5"),
                PathNode("u117_n6", "Kuis Cerita Bab 117", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u117_l1"),
                PathNode("u117_n7", "Review & Checkpoint Bab 117", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u117_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u117_l1",
                    title = "Perlengkapan Tidur & Peralatan Listrik",
                    subtitle = "Kosakata 被子, 采用, 床单, dan 电器",
                    grammarNote = "Kenyamanan rumah: 被子 (bèizi - selimut), 采用 (cǎiyòng - menerapkan/memakai), 床单 (chuángdān - seprai), 电器 (diànqì - peralatan listrik).",
                    newWords = listOf(
                        Word("w117_1", "被子", "bèizi", "Selimut", "Kata Benda", "天气变冷了，晚上要盖厚被子。", "Tiānqì biàn lěng le, wǎnshang yào gài hòu bèizi.", "Cuaca mulai dingin, malam hari harus memakai selimut tebal.", hskLevel = 5),
                        Word("w117_2", "采用", "cǎiyòng", "Menerapkan / memakai", "Kata Kerja", "这款新家具采用了天然环保木材。", "Zhè kuǎn xīn jiājù cǎiyòng le tiānrán huánbǎo mùcái.", "Perabotan baru ini menggunakan kayu alami yang ramah lingkungan.", hskLevel = 5),
                        Word("w117_3", "床单", "chuángdān", "Seprai", "Kata Benda", "酒店每天都会更换干净的白色床单。", "Jiǔdiàn měitiān dōu huì gēnghuàn gānjìng de báisè chuángdān.", "Hotel setiap hari mengganti seprai putih yang bersih.", hskLevel = 5),
                        Word("w117_4", "电器", "diànqì", "Peralatan listrik", "Kata Benda", "出门前请务必关闭家里所有的电器。", "Chūmén qián qǐng wùbì guānbì jiālǐ suǒyǒu de diànqì.", "Sebelum keluar rumah, harap pastikan mematikan semua peralatan listrik.", hskLevel = 5)
                    ),
                    exercises = bab117Stage1Part1Exercises,
                    exercisesPart1 = bab117Stage1Part1Exercises,
                    exercisesPart2 = bab117Stage1Part2Exercises
                ),
                Lesson(
                    id = "u117_l2",
                    title = "Lemari, Perkakas Dapur & Elektronik Rumah",
                    subtitle = "Kosakata 柜子, 锅, 火锅, dan 家电",
                    grammarNote = "Dapur & penyimpanan: 柜子 (guìzi - lemari), 锅 (guō - panci/wajan), 火锅 (huǒguō - hotpot), 家电 (jiādiàn - elektronik rumah tangga).",
                    newWords = listOf(
                        Word("w117_5", "柜子", "guìzi", "Lemari", "Kata Benda", "请把洗干净的碗放回厨房柜子里。", "Qǐng bǎ xǐ gānjìng de wǎn fàng huí chúfáng guìzi lǐ.", "Tolong masukkan kembali mangkuk yang sudah dicuci bersih ke dalam lemari dapur.", hskLevel = 5),
                        Word("w117_6", "锅", "guō", "Panci / wajan", "Kata Benda", "爸爸用新买的铁锅炒了两道拿手菜。", "Bàba yòng xīn mǎi de tiě guō chǎo le liǎng dào náshǒucài.", "Ayah memakai wajan besi yang baru dibeli untuk menumis dua hidangan andalan.", hskLevel = 5),
                        Word("w117_7", "火锅", "huǒguō", "Hotpot", "Kata Benda", "冬天和朋友一起吃热气腾腾的火锅最开心。", "Dōngtiān hé péngyou yìqǐ chī rèqìténgténg de huǒguō zuì kāixīn.", "Saat musim dingin makan hotpot yang mengepul hangat bersama teman paling menyenangkan.", hskLevel = 5),
                        Word("w117_8", "家电", "jiādiàn", "Elektronik rumah tangga", "Kata Benda", "如今越来越多家庭选购智能节能家电。", "Rújīn yuèláiyuè duō jiātíng xuǎngòu zhìnéng jiénéng jiādiàn.", "Kini semakin banyak keluarga memilih elektronik rumah tangga pintar dan hemat energi.", hskLevel = 5)
                    ),
                    exercises = bab117Stage2Part1Exercises,
                    exercisesPart1 = bab117Stage2Part1Exercises,
                    exercisesPart2 = bab117Stage2Part2Exercises
                ),
                Lesson(
                    id = "u117_l3",
                    title = "Kualifikasi, Nilai, Saku & Simbol Naga",
                    subtitle = "Kosakata 具备, 具有, 口袋, dan 龙",
                    grammarNote = "Kepemilikan formal & benda harian: 具备 (jùbèi - memiliki syarat/dilengkapi), 具有 (jùyǒu - memiliki/mengandung), 口袋 (kǒudai - saku), 龙 (lóng - naga).",
                    newWords = listOf(
                        Word("w117_9", "具备", "jùbèi", "Memiliki syarat / dilengkapi", "Kata Kerja", "优秀的设计师需要具备丰富的审美能力。", "Yōuxiù de shèjìshī xūyào jùbèi fēngfù de shěnměi nénglì.", "Desainer yang unggul perlu memiliki kemampuan estetika yang kaya.", hskLevel = 5),
                        Word("w117_10", "具有", "jùyǒu", "Memiliki / mengandung", "Kata Kerja", "这座古老的木质建筑具有极高历史价值。", "Zhè zuò gǔlǎo de mùzhì jiànzhù jùyǒu jí gāo lìshǐ jiàzhí.", "Bangunan kayu kuno ini memiliki nilai sejarah yang sangat tinggi.", hskLevel = 5),
                        Word("w117_11", "口袋", "kǒudai", "Saku / kantong", "Kata Benda", "他从外套口袋里掏出了一把钥匙。", "Tā cóng wàitào kǒudai lǐ tāochū le yì bǎ yàoshi.", "Ia mengeluarkan sebuah kunci dari dalam saku jaketnya.", hskLevel = 5),
                        Word("w117_12", "龙", "lóng", "Naga", "Kata Benda", "在传统文化中龙象征着吉祥与力量。", "Zài chuántǒng wénhuà zhōng lóng xiàngzhēng zhe jíxiáng yǔ lìliàng.", "Dalam budaya tradisional, naga melambangkan keberuntungan dan kekuatan.", hskLevel = 5)
                    ),
                    exercises = bab117Stage3Part1Exercises,
                    exercisesPart1 = bab117Stage3Part1Exercises,
                    exercisesPart2 = bab117Stage3Part2Exercises
                ),
                Lesson(
                    id = "u117_l4",
                    title = "Wadah, Kelengkapan, Kebutuhan Harian & Kecocokan",
                    subtitle = "Kosakata 盆, 齐, 日用品, dan 适用",
                    grammarNote = "Keseharian rumah: 盆 (pén - baskom/pot), 齐 (qí - rapi/lengkap), 日用品 (rìyòngpǐn - kebutuhan harian), 适用 (shìyòng - cocok/berlaku).",
                    newWords = listOf(
                        Word("w117_13", "盆", "pén", "Baskom / pot", "Kata Benda", "阳台上种着好几盆翠绿的盆栽植物。", "Yángtái shang zhòngzhe hǎo jǐ pén cuìlǜ de pénzāi zhíwù.", "Di balkon tertanam beberapa pot tanaman hias berwarna hijau zamrud.", hskLevel = 5),
                        Word("w117_14", "齐", "qí", "Rapi / lengkap", "Kata Sifat", "所有参会人员都已经到齐，会议现在开始。", "Suǒyǒu cānhuì rényuán dōu yǐjīng dào qí, huìyì xiànzài kāishǐ.", "Seluruh peserta rapat sudah hadir lengkap, rapat dimulai sekarang.", hskLevel = 5),
                        Word("w117_15", "日用品", "rìyòngpǐn", "Kebutuhan harian", "Kata Benda", "楼下的便利店可以买到各种常用日用品。", "Lóuxià de biànlìdiàn kěyǐ mǎidào gèzhǒng chángyòng rìyòngpǐn.", "Minimarket di lantai bawah menjual berbagai barang kebutuhan harian.", hskLevel = 5),
                        Word("w117_16", "适用", "shìyòng", "Cocok / berlaku", "Kata Sifat", "这条新规定适用于公司全体正式员工。", "Zhè tiáo xīn guīdìng shìyòng yú gōngsī quántǐ zhèngshì yuángōng.", "Peraturan baru ini berlaku bagi seluruh karyawan tetap perusahaan.", hskLevel = 5)
                    ),
                    exercises = bab117Stage4Part1Exercises,
                    exercisesPart1 = bab117Stage4Part1Exercises,
                    exercisesPart2 = bab117Stage4Part2Exercises
                ),
                Lesson(
                    id = "u117_l5",
                    title = "Siaran, Lampu Meja, Kerapian & Durasi Utuh",
                    subtitle = "Kosakata 收看, 台灯, 整齐, dan 整整",
                    grammarNote = "Penataan ruang & waktu: 收看 (shōukàn - menonton siaran), 台灯 (táidēng - lampu meja), 整齐 (zhěngqí - rapi/teratur), 整整 (zhěngzhěng - utuh/penuh).",
                    newWords = listOf(
                        Word("w117_17", "收看", "shōukàn", "Menonton siaran", "Kata Kerja", "感谢各位观众朋友准时收看今晚的新闻。", "Gǎnxiè gèwèi guānzhòng péngyou zhǔnshí shōukàn jīnwǎn de xīnwén.", "Terima kasih kepada para pemirsa yang tepat waktu menonton siaran berita malam ini.", hskLevel = 5),
                        Word("w117_18", "台灯", "táidēng", "Lampu meja", "Kata Benda", "晚上看书时记得打开书桌上的护眼台灯。", "Wǎnshang kànshū shí jìde dǎkāi shūzhuō shang de hùyǎn táidēng.", "Saat membaca buku di malam hari, ingat nyalakan lampu meja pelindung mata di meja belajar.", hskLevel = 5),
                        Word("w117_19", "整齐", "zhěngqí", "Rapi / teratur", "Kata Sifat", "书架上的每一本书都摆放得非常整齐。", "Shūjià shang de měi yì běn shū dōu bǎifàng de fēicháng zhěngqí.", "Setiap buku di atas rak ditata dengan sangat rapi dan teratur.", hskLevel = 5),
                        Word("w117_20", "整整", "zhěngzhěng", "Utuh / penuh", "Kata Keterangan", "为了整理新家我们连续忙碌了整整两天。", "Wèile zhěnglǐ xīnjiā wǒmen liánxù mánglù le zhěngzhěng liǎng tiān.", "Demi merapikan rumah baru, kami sibuk terus-menerus selama dua hari penuh.", hskLevel = 5)
                    ),
                    exercises = bab117Stage5Part1Exercises,
                    exercisesPart1 = bab117Stage5Part1Exercises,
                    exercisesPart2 = bab117Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_118",
            unitNumber = 118,
            title = "Bahan Pangan, Sayur, Buah & Rempah",
            subtitle = "Beras, tahu, susu kedelai, sayuran, kentang, jagung, dan bahan pangan sehari-hari",
            bannerTitle = "Bahan Pangan & Sayur",
            emoji = "",
            level = "Level 118 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u118_n1", "Beras, Tahu, Susu Kedelai", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u118_l1"),
                PathNode("u118_n2", "Kontribusi, Buah & Bahan Ajar", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u118_l2"),
                PathNode("u118_n3", "Sibuk, Bensin, Tekankan & Sekitar", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u118_l3"),
                PathNode("u118_n4", "Rela, Postur, Sayuran & Singgah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u118_l4"),
                PathNode("u118_n5", "Kentang, Menandakan, Cakwe & Jagung", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u118_l5"),
                PathNode("u118_n6", "Kuis Cerita Bab 118", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u118_l1"),
                PathNode("u118_n7", "Review & Checkpoint Bab 118", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u118_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u118_l1",
                    title = "Beras, Tahu, Susu Kedelai & Antusiasme",
                    subtitle = "Kosakata 大米, 豆腐, 豆浆, dan 纷纷",
                    grammarNote = "Pangan dasar: 大米 (dàmǐ - beras), 豆腐 (dòufu - tahu), 豆浆 (dòujiāng - susu kedelai), 纷纷 (fēnfēn - berduyun-duyun/satu per satu).",
                    newWords = listOf(
                        Word("w118_1", "大米", "dàmǐ", "Beras", "Kata Benda", "今年秋天收获的新大米煮出来特别香。", "Jīnnián qiūtiān shōuhuò de xīn dàmǐ zhǔ chūlái tèbié xiāng.", "Beras baru panen musim gugur tahun ini terasa sangat harum saat dimasak.", hskLevel = 5),
                        Word("w118_2", "豆腐", "dòufu", "Tahu", "Kata Benda", "嫩滑的豆腐既美味又富含植物蛋白。", "Nènhuá de dòufu jì měiwèi yòu fùhán zhíwù dànbái.", "Tahu yang lembut tidak hanya lezat tetapi juga kaya protein nabati.", hskLevel = 5),
                        Word("w118_3", "豆浆", "dòujiāng", "Susu kedelai", "Kata Benda", "每天早上喝一杯热豆浆既暖胃又健康。", "Měitiān zǎoshang hē yì bēi rè dòujiāng jì nuǎnwèi yòu jiànkāng.", "Setiap pagi minum segelas susu kedelai hangat menyehatkan sekaligus menghangatkan perut.", hskLevel = 5),
                        Word("w118_4", "纷纷", "fēnfēn", "Berduyun-duyun / satu per satu", "Kata Keterangan", "品尝完这道新菜后大家纷纷竖起大拇指。", "Pǐncháng wán zhè dào xīncài hòu dàjiā fēnfēn shùqǐ dàmǔzhǐ.", "Setelah mencicipi hidangan baru ini, semua orang satu per satu mengacungkan jempol.", hskLevel = 5)
                    ),
                    exercises = bab118Stage1Part1Exercises,
                    exercisesPart1 = bab118Stage1Part1Exercises,
                    exercisesPart2 = bab118Stage1Part2Exercises
                ),
                Lesson(
                    id = "u118_l2",
                    title = "Kontribusi, Hasil Panen, Bahan Ajar & Ukuran",
                    subtitle = "Kosakata 贡献, 果实, 教材, dan 厘米",
                    grammarNote = "Hasil & ukuran: 贡献 (gòngxiàn - kontribusi), 果实 (guǒshí - buah/hasil), 教材 (jiàocái - bahan ajar), 厘米 (límǐ - sentimeter).",
                    newWords = listOf(
                        Word("w118_5", "贡献", "gòngxiàn", "Kontribusi", "Kata Kerja", "许多科学家为现代农业发展做出了巨大贡献。", "Xǔduō kēxuéjiā wèi xiàndài nóngyè fāzhǎn zuòchū le jùdà gòngxiàn.", "Banyak ilmuwan memberikan kontribusi besar bagi perkembangan pertanian modern.", hskLevel = 5),
                        Word("w118_6", "果实", "guǒshí", "Buah / hasil panen", "Kata Benda", "秋天到了果园里挂满了沉甸甸的果实。", "Qiūtiān dào le guǒyuán lǐ guàmǎn le chéndiàndiàn de guǒshí.", "Musim gugur tiba, kebun buah dipenuhi buah-buahan yang ranum dan berat.", hskLevel = 5),
                        Word("w118_7", "教材", "jiàocái", "Bahan ajar", "Kata Benda", "这套汉语教材内容实用且插图丰富。", "Zhè tào Hànyǔ jiàocái nèiróng shíyòng qiě chātú fēngfù.", "Set bahan ajar bahasa Mandarin ini isinya praktis dan ilustrasinya kaya.", hskLevel = 5),
                        Word("w118_8", "厘米", "límǐ", "Sentimeter", "Kata Satuan", "把土豆切成两厘米见方的小块。", "Bǎ tǔdòu qiē chéng liǎng límǐ jiànfāng de xiǎo kuài.", "Potong kentang menjadi dadu kecil berukuran dua sentimeter.", hskLevel = 5)
                    ),
                    exercises = bab118Stage2Part1Exercises,
                    exercisesPart1 = bab118Stage2Part1Exercises,
                    exercisesPart2 = bab118Stage2Part2Exercises
                ),
                Lesson(
                    id = "u118_l3",
                    title = "Kesibukan, Bahan Bakar, Penekanan & Kisaran",
                    subtitle = "Kosakata 忙碌, 汽油, 强调, dan 上下",
                    grammarNote = "Aktivitas harian: 忙碌 (mánglù - sibuk), 汽油 (qìyóu - bensin), 强调 (qiángdiào - menekankan), 上下 (shàngxià - atas bawah/sekitar).",
                    newWords = listOf(
                        Word("w118_9", "忙碌", "mánglù", "Sibuk", "Kata Sifat", "工作再忙碌也要记得按时吃饭休息。", "Gōngzuò zài mánglù yě yào jìde ànshí chīfàn xiūxi.", "Sesibuk apa pun pekerjaan, tetap harus ingat makan dan istirahat tepat waktu.", hskLevel = 5),
                        Word("w118_10", "汽油", "qìyóu", "Bensin", "Kata Benda", "出发自驾游前我们先给汽车加满了汽油。", "Chūfā zìjiàyóu qián wǒmen xiān gěi qìchē jiāmǎn le qìyóu.", "Sebelum berangkat wisata berkendara, kami isi penuh bensin mobil terlebih dahulu.", hskLevel = 5),
                        Word("w118_11", "强调", "qiángdiào", "Menekankan", "Kata Kerja", "营养师反复强调每天要多吃新鲜蔬菜。", "Yíngyǎngshī fǎnfù qiángdiào měitiān yào duō chī xīnxiān shūcài.", "Ahli gizi berulang kali menekankan agar setiap hari banyak makan sayuran segar.", hskLevel = 5),
                        Word("w118_12", "上下", "shàngxià", "Atas bawah / sekitar", "Kata Benda", "这位经验丰富的大厨年龄在五十岁上下。", "Zhè wèi jīngyàn fēngfù de dàchú niánlíng zài wǔshí suì shàngxià.", "Usia koki berpengalaman ini sekitar lima puluh tahun.", hskLevel = 5)
                    ),
                    exercises = bab118Stage3Part1Exercises,
                    exercisesPart1 = bab118Stage3Part1Exercises,
                    exercisesPart2 = bab118Stage3Part2Exercises
                ),
                Lesson(
                    id = "u118_l4",
                    title = "Kerelaan, Kebugaran, Sayuran & Persinggahan",
                    subtitle = "Kosakata 舍得, 身材, 蔬菜, dan 停留",
                    grammarNote = "Gaya hidup sehat: 舍得 (shěde - rela/tidak segan), 身材 (shēncái - postur tubuh), 蔬菜 (shūcài - sayuran), 停留 (tíngliú - singgah/bertahan).",
                    newWords = listOf(
                        Word("w118_13", "舍得", "shěde", "Rela / tidak segan", "Kata Kerja", "为了让家人吃得健康她总是舍得买有机食材。", "Wèile ràng jiārén chī de jiànkāng tā zǒngshì shěde mǎi yǒujī shícái.", "Agar keluarga makan sehat, ia selalu rela membeli bahan pangan organik.", hskLevel = 5),
                        Word("w118_14", "身材", "shēncái", "Postur tubuh", "Kata Benda", "坚持合理饮食与规律运动让她保持苗条身材。", "Jiānchí hélǐ yǐnshí yǔ guīlǜ yùndòng ràng tā bǎochí miáotiao shēncái.", "Tekun menjaga pola makan seimbang dan olahraga teratur membuatnya menjaga postur tubuh bugar.", hskLevel = 5),
                        Word("w118_15", "蔬菜", "shūcài", "Sayuran", "Kata Benda", "农贸市场清晨的新鲜蔬菜品种特别齐全。", "Nóngmào shìchǎng qīngchén de xīnxiān shūcài pǐnzhǒng tèbié qíquán.", "Jenis sayuran segar di pasar pagi sangat lengkap sekali.", hskLevel = 5),
                        Word("w118_16", "停留", "tíngliú", "Singgah / bertahan", "Kata Kerja", "这趟列车只在这个小站停留三分钟。", "Zhè tàng lièchē zhǐ zài zhè gè xiǎozhàn tíngliú sān fēnzhōng.", "Kereta ini hanya berhenti singgah selama tiga menit di stasiun kecil ini.", hskLevel = 5)
                    ),
                    exercises = bab118Stage4Part1Exercises,
                    exercisesPart1 = bab118Stage4Part1Exercises,
                    exercisesPart2 = bab118Stage4Part2Exercises
                ),
                Lesson(
                    id = "u118_l5",
                    title = "Kentang, Makna, Cakwe & Jagung",
                    subtitle = "Kosakata 土豆, 意味着, 油条, dan 玉米",
                    grammarNote = "Bahan pangan populer: 土豆 (tǔdòu - kentang), 意味着 (yìwèizhe - berarti/menandakan), 油条 (yóutiáo - cakwe), 玉米 (yùmǐ - jagung).",
                    newWords = listOf(
                        Word("w118_17", "土豆", "tǔdòu", "Kentang", "Kata Benda", "酸辣土豆丝是一道深受大家喜爱的家常菜。", "Suānlà tǔdòu sī shì yí dào shēnshòu dàjiā xǐ'ài de jiāchángcài.", "Tumis irisan kentang asam pedas adalah masakan rumahan yang sangat digemari.", hskLevel = 5),
                        Word("w118_18", "意味着", "yìwèizhe", "Berarti / menandakan", "Kata Kerja", "毕业不仅意味着结束更意味着全新的开始。", "Bìyè bùjǐn yìwèizhe jiéshù gèng yìwèizhe quánxīn de kāishǐ.", "Kelulusan bukan hanya berarti akhir, melainkan menandakan awal yang baru.", hskLevel = 5),
                        Word("w118_19", "油条", "yóutiáo", "Cakwe", "Kata Benda", "刚出锅的油条金黄酥脆配豆浆绝配。", "Gāng chūguō de yóutiáo jīnhuáng sūcuì pèi dòujiāng juépèi.", "Cakwe yang baru diangkat dari wajan kuning renyah, paduan sempurna dengan susu kedelai.", hskLevel = 5),
                        Word("w118_20", "玉米", "yùmǐ", "Jagung", "Kata Benda", "农田里成熟的玉米颗粒饱满颜色金黄。", "Nóngtián lǐ chéngshú de yùmǐ kēlì bǎomǎn yánsè jīnhuáng.", "Jagung yang matang di ladang bijinya penuh berisi dan berwarna kuning keemasan.", hskLevel = 5)
                    ),
                    exercises = bab118Stage5Part1Exercises,
                    exercisesPart1 = bab118Stage5Part1Exercises,
                    exercisesPart2 = bab118Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_119",
            unitNumber = 119,
            title = "Seni Memasak, Jamuan & Cita Rasa Kuliner",
            subtitle = "Teknik memasak, kuliner, kudapan, cita rasa, hidangan penutup, dan jamuan",
            bannerTitle = "Seni Memasak & Kuliner",
            emoji = "",
            level = "Level 119 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u119_n1", "Kuliner, Tumis, Kudapan & Nasi Kotak", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u119_l1"),
                PathNode("u119_n2", "Perjuangan, Cita Rasa, Pangan & Mawar", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u119_l2"),
                PathNode("u119_n3", "Lezat, Masak, Barbekyu & Konsumsi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u119_l3"),
                PathNode("u119_n4", "Hidangan Manis, Masakan Barat & Diet", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u119_l4"),
                PathNode("u119_n5", "Goreng, Rebus, Makanan Pokok & Ketua", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u119_l5"),
                PathNode("u119_n6", "Kuis Cerita Bab 119", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u119_l1"),
                PathNode("u119_n7", "Review & Checkpoint Bab 119", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u119_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u119_l1",
                    title = "Industri Kuliner, Menumis, Kudapan & Nasi Kotak",
                    subtitle = "Kosakata 餐饮, 炒, 点心, dan 盒饭",
                    grammarNote = "Dunia kuliner: 餐饮 (cānyǐn - kuliner/katering), 炒 (chǎo - menumis), 点心 (diǎnxin - kudapan/dimsum), 盒饭 (héfàn - nasi kotak).",
                    newWords = listOf(
                        Word("w119_1", "餐饮", "cānyǐn", "Kuliner / katering", "Kata Benda", "这条商业街的特色餐饮行业非常发达。", "Zhè tiáo shāngyèjiē de tèsè cānyǐn hángyè fēicháng fādá.", "Industri kuliner khas di jalan perbelanjaan ini berkembang sangat pesat.", hskLevel = 5),
                        Word("w119_2", "炒", "chǎo", "Menumis", "Kata Kerja", "妈妈用蒜蓉炒的青菜清脆爽口。", "Māma yòng suànróng chǎo de qīngcài qīngcuì shuǎngkǒu.", "Sayur hijau yang ditumis ibu dengan bawang putih terasa renyah dan segar.", hskLevel = 5),
                        Word("w119_3", "点心", "diǎnxin", "Kudapan / dimsum", "Kata Benda", "下午茶时间我们品尝了几款精致的中式点心。", "Xiàwǔchá shíjiān wǒmen pǐncháng le jǐ kuǎn jīngzhì de Zhōngshì diǎnxin.", "Saat waktu teh sore kami mencicipi beberapa jenis kudapan Tionghoa yang cantik.", hskLevel = 5),
                        Word("w119_4", "盒饭", "héfàn", "Nasi kotak", "Kata Benda", "中午工作太忙时许多上班族会买一份盒饭。", "Zhōngwǔ gōngzuò tài máng shí xǔduō shàngbānzú huì mǎi yí fèn héfàn.", "Saat pekerjaan siang terlalu sibuk, banyak pekerja kantoran membeli seporsi nasi kotak.", hskLevel = 5)
                    ),
                    exercises = bab119Stage1Part1Exercises,
                    exercisesPart1 = bab119Stage1Part1Exercises,
                    exercisesPart2 = bab119Stage1Part2Exercises
                ),
                Lesson(
                    id = "u119_l2",
                    title = "Ketekunan, Cita Rasa, Bahan Pangan & Mawar",
                    subtitle = "Kosakata 艰苦, 口味, 粮食, dan 玫瑰",
                    grammarNote = "Selera & pangan: 艰苦 (jiānkǔ - berat/perjuangan), 口味 (kǒuwèi - cita rasa/selera), 粮食 (liángshi - bahan pangan), 玫瑰 (méigui - bunga mawar).",
                    newWords = listOf(
                        Word("w119_5", "艰苦", "jiānkǔ", "Berat / penuh perjuangan", "Kata Sifat", "经过多年艰苦奋斗他终于创办了自己的餐厅。", "Jīngguò duōnián jiānkǔ fèndòu tā zhōngyú chuàngbàn le zìjǐ de cāntīng.", "Setelah bertahun-tahun berjuang keras, ia akhirnya mendirikan restorannya sendiri.", hskLevel = 5),
                        Word("w119_6", "口味", "kǒuwèi", "Cita rasa / selera", "Kata Benda", "不同地区的居民在饮食口味上各有特色。", "Bùtóng dìqū de jūmín zài yǐnshí kǒuwèi shang gè yǒu tèsè.", "Penduduk dari berbagai daerah memiliki ciri khas masing-masing dalam cita rasa makanan.", hskLevel = 5),
                        Word("w119_7", "粮食", "liángshi", "Bahan pangan", "Kata Benda", "我们从小就应该养成珍惜粮食不浪费的好习惯。", "Wǒmen cóngxiǎo jiù yīnggāi yǎngchéng zhēnxī liángshi bù làngfèi de hǎoxíguàn.", "Sejak kecil kita harus membiasakan diri menghargai bahan pangan dan tidak membuang makanan.", hskLevel = 5),
                        Word("w119_8", "玫瑰", "méigui", "Bunga mawar", "Kata Benda", "晚宴餐桌中央摆放着一束鲜艳的红玫瑰。", "Wǎnyàn cānzhuō zhōngyāng bǎifàng zhe yí shù xiānyàn de hóng méigui.", "Di tengah meja jamuan makan malam terpasang seikat bunga mawar merah yang segar.", hskLevel = 5)
                    ),
                    exercises = bab119Stage2Part1Exercises,
                    exercisesPart1 = bab119Stage2Part1Exercises,
                    exercisesPart2 = bab119Stage2Part2Exercises
                ),
                Lesson(
                    id = "u119_l3",
                    title = "Kelezatan, Memasak, Barbekyu & Kelayakan Pangan",
                    subtitle = "Kosakata 美味, 烧, 烧烤, dan 食用",
                    grammarNote = "Olah masakan: 美味 (měiwèi - lezat), 烧 (shāo - memasak/mendidihkan), 烧烤 (shāokǎo - barbekyu), 食用 (shíyòng - dikonsumsi/pangan).",
                    newWords = listOf(
                        Word("w119_9", "美味", "měiwèi", "Lezat / kelezatan", "Kata Sifat", "奶奶亲手做的红烧肉是我记忆中最美味的菜。", "Nǎinai qīnshǒu zuò de hóngshāoròu shì wǒ jìyì zhōng zuì měiwèi de cài.", "Daging semur buatan tangan nenek adalah hidangan paling lezat dalam ingatanku.", hskLevel = 5),
                        Word("w119_10", "烧", "shāo", "Memasak / mendidihkan", "Kata Kerja", "客人快到了请先烧一壶热水泡茶。", "Kèrén kuài dào le qǐng xiān shāo yì hú rèshuǐ pàochá.", "Tamu sebentar lagi tiba, tolong rebus dulu satu teko air panas untuk menyeduh teh.", hskLevel = 5),
                        Word("w119_11", "烧烤", "shāokǎo", "Barbekyu / panggang", "Kata Benda", "周末我们和好友在郊外营地举办了烧烤聚会。", "Zhōumò wǒmen hé hǎoyǒu zài jiāowài yíngdì jǔbàn le shāokǎo jùhuì.", "Akhir pekan kami bersama sahabat mengadakan acara kumpul barbekyu di perkemahan pinggiran kota.", hskLevel = 5),
                        Word("w119_12", "食用", "shíyòng", "Dikonsumsi / layak makan", "Kata Kerja", "请务必确认食品保质期后再放心食用。", "Qǐng wùbì quèrèn shípǐn bǎozhìqī hòu zài fàngxīn shíyòng.", "Harap pastikan memeriksa tanggal kedaluwarsa makanan sebelum dikonsumsi dengan tenang.", hskLevel = 5)
                    ),
                    exercises = bab119Stage3Part1Exercises,
                    exercisesPart1 = bab119Stage3Part1Exercises,
                    exercisesPart2 = bab119Stage3Part2Exercises
                ),
                Lesson(
                    id = "u119_l4",
                    title = "Hidangan Manis, Masakan Barat, Kesan & Pola Makan",
                    subtitle = "Kosakata 甜品, 西餐, 显得, dan 饮食",
                    grammarNote = "Gaya kuliner: 甜品 (tiánpǐn - hidangan penutup manis), 西餐 (xīcān - masakan Barat), 显得 (xiǎnde - tampak/terlihat), 饮食 (yǐnshí - pola makan).",
                    newWords = listOf(
                        Word("w119_13", "甜品", "tiánpǐn", "Hidangan penutup manis", "Kata Benda", "这家甜品店的芒果布丁甜而不腻。", "Zhè jiā tiánpǐn diàn de mángguǒ bùdīng tián'érbúnì.", "Puding mangga di toko hidangan penutup ini manis tanpa membuat enek.", hskLevel = 5),
                        Word("w119_14", "西餐", "xīcān", "Masakan Barat", "Kata Benda", "今晚我们决定去尝试一家新开的意式西餐。", "Jīnwǎn wǒmen juédìng qù chángshì yì jiā xīnkāi de Yìshì xīcān.", "Malam ini kami memutuskan mencoba sebuah restoran masakan Barat gaya Italia yang baru buka.", hskLevel = 5),
                        Word("w119_15", "显得", "xiǎnde", "Tampak / terlihat", "Kata Kerja", "穿上这件浅色外套后她显得格外有精神。", "Chuān shang zhè jiàn qiǎnsè wàitào hòu tā xiǎnde géwài yǒu jīngshen.", "Setelah mengenakan jaket warna cerah ini, ia tampak luar biasa bersemangat.", hskLevel = 5),
                        Word("w119_16", "饮食", "yǐnshí", "Pola makan / kuliner", "Kata Benda", "保持均衡饮食是预防疾病维护健康的基础。", "Bǎochí jūnhéng yǐnshí shì yùfáng jíbìng wéihù jiànkāng de jīchǔ.", "Menjaga pola makan seimbang adalah dasar mencegah penyakit dan memelihara kesehatan.", hskLevel = 5)
                    ),
                    exercises = bab119Stage4Part1Exercises,
                    exercisesPart1 = bab119Stage4Part1Exercises,
                    exercisesPart2 = bab119Stage4Part2Exercises
                ),
                Lesson(
                    id = "u119_l5",
                    title = "Menggoreng, Merebus, Makanan Pokok & Ketua",
                    subtitle = "Kosakata 炸, 煮, 主食, dan 主席",
                    grammarNote = "Teknik dapur & forum: 炸 (zhá - menggoreng rendam), 煮 (zhǔ - merebus), 主食 (zhǔshí - makanan pokok), 主席 (zhǔxí - ketua).",
                    newWords = listOf(
                        Word("w119_17", "炸", "zhá", "Menggoreng rendam", "Kata Kerja", "油炸食品虽然香脆可口但平时要少吃。", "Yóuzhá shípǐn suīrán xiāngcuì kěkǒu dàn píngshí yào shǎo chī.", "Makanan yang digoreng rendam memang renyah dan enak, tetapi sehari-hari sebaiknya dikurangi.", hskLevel = 5),
                        Word("w119_18", "煮", "zhǔ", "Merebus", "Kata Kerja", "水烧开之后再把饺子下进锅里煮。", "Shuǐ shāokāi zhīhòu zài bǎ jiǎozi xià jìn guō lǐ zhǔ.", "Setelah air mendidih, barulah masukkan pangsit ke dalam panci untuk direbus.", hskLevel = 5),
                        Word("w119_19", "主食", "zhǔshí", "Makanan pokok", "Kata Benda", "南方人多以米饭为主食，北方人则爱吃面食。", "Nánfāngrén duō yǐ mǐfàn wéi zhǔshí, běifāngrén zé ài chī miànshí.", "Penduduk selatan umumnya menjadikan nasi sebagai makanan pokok, sedangkan utara gemar olahan tepung.", hskLevel = 5),
                        Word("w119_20", "主席", "zhǔxí", "Ketua", "Kata Benda", "会议开始时协会主席发表了热情洋溢的致辞。", "Huìyì kāishǐ shí xiéhuì zhǔxí fābiǎo le rèqíng yángyì de zhìcí.", "Saat rapat dimulai, ketua asosiasi menyampaikan pidato sambutan yang penuh semangat.", hskLevel = 5)
                    ),
                    exercises = bab119Stage5Part1Exercises,
                    exercisesPart1 = bab119Stage5Part1Exercises,
                    exercisesPart2 = bab119Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_120",
            unitNumber = 120,
            title = "Busana, Tekstil, Mode & Penampilan",
            subtitle = "Berbusana, berdandan, desain pakaian, komunikasi, dan penampilan sehari-hari",
            bannerTitle = "Busana & Penampilan",
            emoji = "",
            level = "Level 120 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u120_n1", "Telepon, Berdandan, Kemas & Sela", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u120_l1"),
                PathNode("u120_n2", "Dobrak, Cari Tahu, Busana & Guling", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u120_l2"),
                PathNode("u120_n3", "Adegan, Atasi, Kuas & Sekretaris", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u120_l3"),
                PathNode("u120_n4", "Luas, Yakinkan, Telusuri & Usil", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u120_l4"),
                PathNode("u120_n5", "Sandal, Tampil, Penghapus & Gambarkan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u120_l5"),
                PathNode("u120_n6", "Kuis Cerita Bab 120", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u120_l1"),
                PathNode("u120_n7", "Review & Checkpoint Bab 120", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u120_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u120_l1",
                    title = "Komunikasi, Berdandan, Mengemas & Etika Bicara",
                    subtitle = "Kosakata 拨打, 打扮, 打包, dan 打断",
                    grammarNote = "Kata kerja majemuk 打: 拨打 (bōdǎ - menelepon), 打扮 (dǎban - berdandan), 打包 (dǎbāo - mengemas/bungkus), 打断 (dǎduàn - menyela).",
                    newWords = listOf(
                        Word("w120_1", "拨打", "bōdǎ", "Menelepon", "Kata Kerja", "遇到紧急情况时请立即拨打急救电话。", "Yùdào jǐnjí qíngkuàng shí qǐng lìjí bōdǎ jíjiù diànhuà.", "Saat menghadapi situasi darurat, segera hubungi nomor telepon gawat darurat.", hskLevel = 5),
                        Word("w120_2", "打扮", "dǎban", "Berdandan / berhias", "Kata Kerja", "姐姐出席晚宴前精心打扮了一番。", "Jiějie chūxí wǎnyàn qián jīngxīn dǎban le yì fān.", "Kakak perempuan berdandan dengan rapi dan teliti sebelum menghadiri jamuan malam.", hskLevel = 5),
                        Word("w120_3", "打包", "dǎbāo", "Mengemas / bungkus", "Kata Kerja", "饭菜没吃完请服务员帮忙打包带走吧。", "Fàncài méi chīwán qǐng fúwùyuán bāngmáng dǎbāo dàizǒu ba.", "Makanan belum habis, mari minta pelayan membungkusnya untuk dibawa pulang.", hskLevel = 5),
                        Word("w120_4", "打断", "dǎduàn", "Menyela", "Kata Kerja", "别人正在发言时随便打断是不礼貌的。", "Biérén zhèngzài fāyán shí suíbiàn dǎduàn shì bù lǐmào de.", "Menyela sembarangan saat orang lain sedang berbicara adalah sikap yang tidak sopan.", hskLevel = 5)
                    ),
                    exercises = bab120Stage1Part1Exercises,
                    exercisesPart1 = bab120Stage1Part1Exercises,
                    exercisesPart2 = bab120Stage1Part2Exercises
                ),
                Lesson(
                    id = "u120_l2",
                    title = "Terobosan, Pencarian Info, Busana & Gerak",
                    subtitle = "Kosakata 打破, 打听, 服装, dan 滚",
                    grammarNote = "Mode & dinamika: 打破 (dǎpò - memecahkan/mendobrak), 打听 (dǎting - mencari tahu), 服装 (fúzhuāng - busana), 滚 (gǔn - berguling/mendidih).",
                    newWords = listOf(
                        Word("w120_5", "打破", "dǎpò", "Memecahkan / mendobrak", "Kata Kerja", "这位年轻选手在决赛中打破了全国纪录。", "Zhèwèi niánqīng xuǎnshǒu zài juésài zhōng dǎpò le quánguó jìlù.", "Atlet muda ini memecahkan rekor nasional dalam babak final.", hskLevel = 5),
                        Word("w120_6", "打听", "dǎting", "Mencari tahu", "Kata Kerja", "我向附近邻居打听了这家裁缝店的地址。", "Wǒ xiàng fùjìn línjū dǎting le zhè jiā cáiféngdiàn de dìzhǐ.", "Saya mencari tahu alamat toko penjahit ini kepada tetangga sekitar.", hskLevel = 5),
                        Word("w120_7", "服装", "fúzhuāng", "Busana / pakaian", "Kata Benda", "今年秋季服装展推出了多款环保面料新品。", "Jīnnián qiūjì fúzhuāng zhǎn tuīchū le duō kuǎn huánbǎo miànliào xīnpǐn.", "Pameran busana musim gugur tahun ini meluncurkan banyak produk baru berbahan ramah lingkungan.", hskLevel = 5),
                        Word("w120_8", "滚", "gǔn", "Berguling", "Kata Kerja", "皮球从山坡上顺着草地一路滚了下来。", "Píqiú cóng shānpō shang shùnzhe cǎodì yílù gǔn le xiàlái.", "Bola itu berguling turun menyusuri rumput dari atas lereng bukit.", hskLevel = 5)
                    ),
                    exercises = bab120Stage2Part1Exercises,
                    exercisesPart1 = bab120Stage2Part1Exercises,
                    exercisesPart2 = bab120Stage2Part2Exercises
                ),
                Lesson(
                    id = "u120_l3",
                    title = "Visual, Ketangguhan, Kuas Kaligrafi & Sekretaris",
                    subtitle = "Kosakata 画面, 克服, 毛笔, dan 秘书",
                    grammarNote = "Estetika & profesi: 画面 (huàmiàn - adegan/tampilan), 克服 (kèfú - mengatasi), 毛笔 (máobǐ - kuas kaligrafi), 秘书 (mìshū - sekretaris).",
                    newWords = listOf(
                        Word("w120_9", "画面", "huàmiàn", "Adegan / gambar layar", "Kata Benda", "这部动画电影的色彩和画面非常精美。", "Zhè bù dònghuà diànyǐng de sècǎi hé huàmiàn fēicháng jīngměi.", "Warna dan tampilan gambar film animasi ini sangat indah memukau.", hskLevel = 5),
                        Word("w120_10", "克服", "kèfú", "Mengatasi", "Kata Kerja", "只要保持信心我们一定能克服眼前的困难。", "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng kèfú yǎnqián de kùnnan.", "Asalkan menjaga keyakinan, kita pasti mampu mengatasi kesulitan di depan mata.", hskLevel = 5),
                        Word("w120_11", "毛笔", "máobǐ", "Kuas kaligrafi", "Kata Benda", "爷爷每天清晨都用毛笔练习传统书法。", "Yéye měitiān qīngchén dōu yòng máobǐ liànxí chuántǒng shūfǎ.", "Kakek setiap pagi menggunakan kuas kaligrafi untuk berlatih kaligrafi tradisional.", hskLevel = 5),
                        Word("w120_12", "秘书", "mìshū", "Sekretaris", "Kata Benda", "王秘书提前为经理安排好了下周的出差日程。", "Wáng mìshū tíqián wèi jīnglǐ ānpái hǎo le xiàzhōu de chūchāi rìchéng.", "Sekretaris Wang terlebih dahulu mengatur jadwal perjalanan dinas minggu depan untuk manajer.", hskLevel = 5)
                    ),
                    exercises = bab120Stage3Part1Exercises,
                    exercisesPart1 = bab120Stage3Part1Exercises,
                    exercisesPart2 = bab120Stage3Part2Exercises
                ),
                Lesson(
                    id = "u120_l4",
                    title = "Luas Ruang, Persuasi, Pencarian & Karakter Usil",
                    subtitle = "Kosakata 面积, 说服, 搜, dan 调皮",
                    grammarNote = "Ruang & interaksi: 面积 (miànjī - luas wilayah), 说服 (shuōfú - membujuk/meyakinkan), 搜 (sōu - mencari), 调皮 (tiáopí - nakal/usil).",
                    newWords = listOf(
                        Word("w120_13", "面积", "miànjī", "Luas wilayah", "Kata Benda", "这座新建城市公园的绿化面积非常广阔。", "Zhè zuò xīnjiàn chéngshì gōngyuán de lǜhuà miànjī fēicháng guǎngkuò.", "Luas area hijau taman kota yang baru dibangun ini sangat lapang.", hskLevel = 5),
                        Word("w120_14", "说服", "shuōfú", "Membujuk / meyakinkan", "Kata Kerja", "他用充分的数据终于说服了投资团队。", "Tā yòng chōngfèn de shùjù zhōngyú shuōfú le tóuzī tuánduì.", "Dengan data yang kuat, ia akhirnya berhasil meyakinkan tim investor.", hskLevel = 5),
                        Word("w120_15", "搜", "sōu", "Mencari / menelusuri", "Kata Kerja", "遇到不懂的词语可以在手机上搜一下。", "Yùdào bùdǒng de cíyǔ kěyǐ zài shǒujī shang sōu yíxià.", "Saat menemui kata yang tidak dipahami, kamu bisa menelusurinya di ponsel.", hskLevel = 5),
                        Word("w120_16", "调皮", "tiáopí", "Nakal / usil", "Kata Sifat", "这只调皮的小猫总是喜欢追着毛线球跑。", "Zhè zhī tiáopí de xiǎomāo zǒngshì xǐhuan zhuīzhe máoxiànqiú pǎo.", "Anak kucing yang usil ini selalu suka berlari mengejar bola benang wol.", hskLevel = 5)
                    ),
                    exercises = bab120Stage4Part1Exercises,
                    exercisesPart1 = bab120Stage4Part1Exercises,
                    exercisesPart2 = bab120Stage4Part2Exercises
                ),
                Lesson(
                    id = "u120_l5",
                    title = "Sandal Rumah, Tampilan, Penghapus & Deskripsi",
                    subtitle = "Kosakata 拖鞋, 显示, 橡皮, dan 形容",
                    grammarNote = "Keseharian & ekspresi: 拖鞋 (tuōxié - sandal rumah), 显示 (xiǎnshì - menampilkan), 橡皮 (xiàngpí - penghapus), 形容 (xíngróng - menggambarkan).",
                    newWords = listOf(
                        Word("w120_17", "拖鞋", "tuōxié", "Sandal rumah", "Kata Benda", "进门后请先换上门口准备好的拖鞋。", "Jìnmén hòu qǐng xiān huàn shang ménkǒu zhǔnbèi hǎo de tuōxié.", "Setelah masuk pintu, silakan ganti dulu dengan sandal rumah yang sudah disiapkan.", hskLevel = 5),
                        Word("w120_18", "显示", "xiǎnshì", "Menampilkan / menunjukkan", "Kata Kerja", "最新调查数据显示大家更注重服装舒适度。", "Zuìxīn diàochá shùjù xiǎnshì dàjiā gèng zhùzhòng fúzhuāng shūshìdù.", "Data survei terbaru menunjukkan semua orang makin mengutamakan kenyamanan busana.", hskLevel = 5),
                        Word("w120_19", "橡皮", "xiàngpí", "Penghapus", "Kata Benda", "写错了没关系用橡皮轻轻擦掉就好。", "Xiěcuò le méiguānxi yòng xiàngpí qīngqīng cādiào jiù hǎo.", "Salah tulis tidak apa-apa, cukup hapus perlahan dengan penghapus.", hskLevel = 5),
                        Word("w120_20", "形容", "xíngróng", "Menggambarkan", "Kata Kerja", "日出时的壮丽景色简直难以用语言形容。", "Rìchū shí de zhuànglì jǐngsè jiǎnzhí nányǐ yòng yǔyán xíngróng.", "Pemandangan megah saat matahari terbit sungguh sulit digambarkan dengan kata-kata.", hskLevel = 5)
                    ),
                    exercises = bab120Stage5Part1Exercises,
                    exercisesPart1 = bab120Stage5Part1Exercises,
                    exercisesPart2 = bab120Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_121",
            unitNumber = 121,
            title = "Kebersihan Diri, Perawatan & Rutinitas Harian",
            subtitle = "Rutinitas harian, kemandirian, kebersihan pribadi, pergaulan sosial, dan keselamatan pejalan kaki",
            bannerTitle = "Perawatan & Rutinitas",
            emoji = "",
            level = "Level 121 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u121_n1", "Tengah Malam, Senja & Diri Sendiri", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u121_l1"),
                PathNode("u121_n2", "Mandiri, Prakarsa & Pribadi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u121_l2"),
                PathNode("u121_n3", "Hebat, Suatu, Imlek & Talenta", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u121_l3"),
                PathNode("u121_n4", "Buatan, Populasi, Kerumunan & Jaga", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u121_l4"),
                PathNode("u121_n5", "Kenalan, Orang Lain & Pejalan Kaki", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u121_l5"),
                PathNode("u121_n6", "Kuis Cerita Bab 121", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u121_l1"),
                PathNode("u121_n7", "Review & Checkpoint Bab 121", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u121_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u121_l1",
                    title = "Waktu Malam, Senja, Identitas Diri & Lawan",
                    subtitle = "Kosakata 半夜, 傍晚, 本人, dan 敌人",
                    grammarNote = "Ritme harian & diri: 半夜 (bànyè - tengah malam), 傍晚 (bàngwǎn - senja), 本人 (běnrén - diri sendiri), 敌人 (dírén - musuh/lawan).",
                    newWords = listOf(
                        Word("w121_1", "半夜", "bànyè", "Tengah malam", "Kata Benda", "为了身体健康平时尽量不要熬到半夜。", "Wèile shēntǐ jiànkāng píngshí jǐnliàng búyào áo dào bànyè.", "Demi kesehatan tubuh, sehari-hari usahakan jangan begadang hingga tengah malam.", hskLevel = 5),
                        Word("w121_2", "傍晚", "bàngwǎn", "Senja / menjelang malam", "Kata Benda", "傍晚时分微风拂面最适合在河边散步。", "Bàngwǎn shífēn wēifēng fúmiàn zuì shìhé zài hébiān sànbù.", "Menjelang senja saat angin sepoi bertiup paling cocok berjalan santai di tepi sungai.", hskLevel = 5),
                        Word("w121_3", "本人", "běnrén", "Diri sendiri / bersangkutan", "Kata Ganti", "领取重要证件时必须由本人亲自签字。", "Lǐngqǔ zhòngyào zhèngjiàn shí bìxū yóu běnrén qīnzì qiānzì.", "Saat mengambil dokumen penting, harus ditandatangani langsung oleh yang bersangkutan.", hskLevel = 5),
                        Word("w121_4", "敌人", "dírén", "Musuh / lawan", "Kata Benda", "懒惰和拖延往往是进步最大的敌人。", "Lǎnduò hé tuōyán wǎngwǎng shì jìnbù zuìdà de dírén.", "Kemalasan dan kebiasaan menunda sering kali menjadi musuh terbesar kemajuan.", hskLevel = 5)
                    ),
                    exercises = bab121Stage1Part1Exercises,
                    exercisesPart1 = bab121Stage1Part1Exercises,
                    exercisesPart2 = bab121Stage1Part2Exercises
                ),
                Lesson(
                    id = "u121_l2",
                    title = "Kemandirian, Prakarsa & Kebersihan Pribadi",
                    subtitle = "Kosakata 独立, 发起, 个别, dan 个人",
                    grammarNote = "Individu & inisiatif: 独立 (dúlì - mandiri), 发起 (fāqǐ - memprakarsai), 个别 (gèbié - segelintir/individual), 个人 (gèrén - pribadi).",
                    newWords = listOf(
                        Word("w121_5", "独立", "dúlì", "Mandiri", "Kata Sifat", "出国留学锻炼了她独立生活和思考的能力。", "Chūguó liúxué duànliàn le tā dúlì shēnghuó hé sīkǎo de nénglì.", "Belajar di luar negeri melatih kemampuannya untuk hidup dan berpikir secara mandiri.", hskLevel = 5),
                        Word("w121_6", "发起", "fāqǐ", "Memprakarsai / meluncurkan", "Kata Kerja", "社区青年志愿者发起了一项环保公益活动。", "Shèqū qīngnián zhìyuànzhě fāqǐ le yí xiàng huánbǎo gōngyì huódòng.", "Relawan muda komunitas memprakarsai sebuah kegiatan sosial peduli lingkungan.", hskLevel = 5),
                        Word("w121_7", "个别", "gèbié", "Segelintir / individual", "Kata Sifat", "除了个别生词之外这篇文章我都看懂了。", "Chúle gèbié shēngcí zhīwài zhè piān wénzhāng wǒ dōu kàndǒng le.", "Selain segelintir kosakata baru, seluruh artikel ini sudah saya pahami.", hskLevel = 5),
                        Word("w121_8", "个人", "gèrén", "Pribadi / individu", "Kata Benda", "养成良好的个人卫生习惯能有效预防感冒。", "Yǎngchéng liánghǎo de gèrén wèishēng xíguàn néng yǒuxiào yùfáng gǎnmào.", "Membiasakan kebersihan pribadi yang baik dapat secara efektif mencegah flu.", hskLevel = 5)
                    ),
                    exercises = bab121Stage2Part1Exercises,
                    exercisesPart1 = bab121Stage2Part1Exercises,
                    exercisesPart2 = bab121Stage2Part2Exercises
                ),
                Lesson(
                    id = "u121_l3",
                    title = "Prestasi Hebat, Tradisi Imlek & Talenta Unggul",
                    subtitle = "Kosakata 了不起, 某, 年夜饭, dan 人才",
                    grammarNote = "Apresiasi & tradisi: 了不起 (liǎobuqǐ - luar biasa), 某 (mǒu - tertentu/suatu), 年夜饭 (niányèfàn - makan malam Imlek), 人才 (réncái - talenta).",
                    newWords = listOf(
                        Word("w121_9", "了不起", "liǎobuqǐ", "Luar biasa / hebat", "Kata Sifat", "他仅用两年就掌握了三门外语真了不起。", "Tā jǐn yòng liǎng nián jiù zhǎngwò le sān mén wàiyǔ zhēn liǎobuqǐ.", "Ia hanya butuh dua tahun untuk menguasai tiga bahasa asing, sungguh luar biasa.", hskLevel = 5),
                        Word("w121_10", "某", "mǒu", "Tertentu / suatu", "Kata Ganti", "这个感人的故事发生在南部某座古城。", "Zhège gǎnrén de gùshi fāshēng zài nánbù mǒu zuò gǔchéng.", "Kisah menyentuh ini terjadi di suatu kota kuno di wilayah selatan.", hskLevel = 5),
                        Word("w121_11", "年夜饭", "niányèfàn", "Makan malam Imlek", "Kata Benda", "除夕晚上全家围坐一起吃丰盛的年夜饭。", "Chúxī wǎnshang quánjiā wéizuò yìqǐ chī fēngshèng de niányèfàn.", "Pada malam Tahun Baru Imlek, seluruh keluarga duduk bersama menikmati makan malam Imlek yang meriah.", hskLevel = 5),
                        Word("w121_12", "人才", "réncái", "Talenta / SDM unggul", "Kata Benda", "高素质专业人才是企业持续创新的关键。", "Gāosùzhì zhuānyè réncái shì qǐyè chíxù chuàngxīn de guānjiàn.", "Talenta profesional berkualitas tinggi adalah kunci inovasi berkelanjutan perusahaan.", hskLevel = 5)
                    ),
                    exercises = bab121Stage3Part1Exercises,
                    exercisesPart1 = bab121Stage3Part1Exercises,
                    exercisesPart2 = bab121Stage3Part2Exercises
                ),
                Lesson(
                    id = "u121_l4",
                    title = "Teknologi Buatan, Populasi, Kerumunan & Kedisiplinan",
                    subtitle = "Kosakata 人工, 人口, 人群, dan 守",
                    grammarNote = "Masyarakat modern: 人工 (réngōng - buatan/tenaga manusia), 人口 (rénkǒu - populasi), 人群 (rénqún - kerumunan), 守 (shǒu - menjaga/mematuhi).",
                    newWords = listOf(
                        Word("w121_13", "人工", "réngōng", "Buatan / tenaga manusia", "Kata Sifat", "人工智能技术正在深刻改变我们的日常生活。", "Réngōng zhìnéng jìshù zhèngzài shēnkè gǎibiàn wǒmen de rìcháng shēnghuó.", "Teknologi kecerdasan buatan sedang mengubah kehidupan sehari-hari kita secara mendalam.", hskLevel = 5),
                        Word("w121_14", "人口", "rénkǒu", "Populasi / penduduk", "Kata Benda", "这座沿海大城市的常住人口超过了一千万。", "Zhè zuò yánhǎi dà chéngshì de chángzhù rénkǒu chāoguò le yìqiānwàn.", "Populasi penduduk tetap kota pesisir besar ini melebihi sepuluh juta jiwa.", hskLevel = 5),
                        Word("w121_15", "人群", "rénqún", "Kerumunan orang", "Kata Benda", "节日广场上挤满了欢庆新年的热闹人群。", "Jiérì guǎngchǎng shang jǐmǎn le huānqìng xīnnián de rènao rénqún.", "Alun-alun hari raya dipadati kerumunan orang yang merayakan tahun baru dengan meriah.", hskLevel = 5),
                        Word("w121_16", "守", "shǒu", "Menjaga / mematuhi", "Kata Kerja", "做人最重要的品质是守信用和守时间。", "Zuòrén zuì zhòngyào de pǐnzhì shì shǒu xìnyòng hé shǒu shíjiān.", "Sifat terpenting dalam hidup adalah menjaga kepercayaan dan menepati waktu.", hskLevel = 5)
                    ),
                    exercises = bab121Stage4Part1Exercises,
                    exercisesPart1 = bab121Stage4Part1Exercises,
                    exercisesPart2 = bab121Stage4Part2Exercises
                ),
                Lesson(
                    id = "u121_l5",
                    title = "Kenalan, Etika Terhadap Orang Lain & Pejalan Kaki",
                    subtitle = "Kosakata 熟人, 他人, 提起, dan 行人",
                    grammarNote = "Interaksi publik: 熟人 (shúrén - kenalan), 他人 (tārén - orang lain), 提起 (tíqǐ - menyebutkan), 行人 (xíngrén - pejalan kaki).",
                    newWords = listOf(
                        Word("w121_17", "熟人", "shúrén", "Kenalan", "Kata Benda", "刚走出地铁站我就碰见了一位多年不见的熟人。", "Gāng zǒuchū dìtiězhàn wǒ jiù pèngjiàn le yí wèi duōnián bújiàn de shúrén.", "Baru keluar dari stasiun kereta bawah tanah, saya bertemu seorang kenalan lama.", hskLevel = 5),
                        Word("w121_18", "他人", "tārén", "Orang lain", "Kata Ganti", "在公共场合说话轻声是尊重他人的表现。", "Zài gōnggòng chǎnghé shuōhuà qīngshēng shì zūnzhòng tārén de biǎoxiàn.", "Berbicara pelan di tempat umum adalah wujud menghormati orang lain.", hskLevel = 5),
                        Word("w121_19", "提起", "tíqǐ", "Menyebutkan / mengangkat", "Kata Kerja", "每当提起童年趣事爷爷脸上总露出笑容。", "Měidāng tíqǐ tóngnián qùshì yéye liǎnshang zǒng lù chū xiàoróng.", "Setiap kali menyebutkan kisah lucu masa kecil, wajah kakek selalu tersenyum.", hskLevel = 5),
                        Word("w121_20", "行人", "xíngrén", "Pejalan kaki", "Kata Benda", "汽车经过斑马线时应当主动减速礼让行人。", "Qìchē jīngguò bānmǎxiàn shí yīngdāng zhǔdòng jiǎnsù lǐràng xíngrén.", "Saat mobil melewati zebra cross, pengemudi wajib melambat dan mendahulukan pejalan kaki.", hskLevel = 5)
                    ),
                    exercises = bab121Stage5Part1Exercises,
                    exercisesPart1 = bab121Stage5Part1Exercises,
                    exercisesPart2 = bab121Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_122",
            unitNumber = 122,
            title = "Belanja, Pasar, Harga & Pilihan Konsumen",
            subtitle = "Minimarket, jual beli, harga, konsumen, ongkos kirim, diskon, dan pilihan produk",
            bannerTitle = "Belanja & Pilihan Konsumen",
            emoji = "",
            level = "Level 122 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u122_n1", "Berharga, Minimarket & Biaya", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u122_l1"),
                PathNode("u122_n2", "Barang, Jual Beli, Beker & Hemat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u122_l2"),
                PathNode("u122_n3", "Provinsi, Harga Jual & Memilih", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u122_l3"),
                PathNode("u122_n4", "Barang, Konsumsi & Perlengkapan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u122_l4"),
                PathNode("u122_n5", "Ongkir, Naik Harga, Diskon & Langka", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u122_l5"),
                PathNode("u122_n6", "Kuis Cerita Bab 122", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u122_l1"),
                PathNode("u122_n7", "Review & Checkpoint Bab 122", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u122_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u122_l1",
                    title = "Nilai Berharga, Minimarket & Pengeluaran",
                    subtitle = "Kosakata 宝贵, 便利店, 花费, dan 话费",
                    grammarNote = "Transaksi harian: 宝贵 (bǎoguì - berharga), 便利店 (biànlìdiàn - minimarket), 花费 (huāfèi - menghabiskan), 话费 (huàfèi - pulsa/tagihan telepon).",
                    newWords = listOf(
                        Word("w122_1", "宝贵", "bǎoguì", "Berharga", "Kata Sifat", "非常感谢您在会议上提出的宝贵建议。", "Fēicháng gǎnxiè nín zài huìyì shang tíchū de bǎoguì jiànyì.", "Terima kasih banyak atas saran berharga yang Anda sampaikan dalam rapat.", hskLevel = 5),
                        Word("w122_2", "便利店", "biànlìdiàn", "Minimarket", "Kata Benda", "小区门口的便利店二十四小时营业特别方便。", "Xiǎoqū ménkǒu de biànlìdiàn èrshísì xiǎoshí yíngyè tèbié fāngbiàn.", "Minimarket di depan kompleks buka dua puluh empat jam, sangat praktis.", hskLevel = 5),
                        Word("w122_3", "花费", "huāfèi", "Menghabiskan biaya / waktu", "Kata Kerja", "完成这项科研项目花费了团队整整一年时间。", "Wánchéng zhè xiàng kēyán xiàngmù huāfèi le tuánduì zhěngzhěng yì nián shíjiān.", "Menyelesaikan proyek riset ini menghabiskan waktu tim selama satu tahun penuh.", hskLevel = 5),
                        Word("w122_4", "话费", "huàfèi", "Pulsa / tagihan telepon", "Kata Benda", "手机提醒余额不足我马上在网上充了话费。", "Shǒujī tíxǐng yú'é bùzú wǒ mǎshàng zài wǎngshàng chōng le huàfèi.", "Ponsel mengingatkan saldo kurang, saya langsung mengisi ulang pulsa secara daring.", hskLevel = 5)
                    ),
                    exercises = bab122Stage1Part1Exercises,
                    exercisesPart1 = bab122Stage1Part1Exercises,
                    exercisesPart2 = bab122Stage1Part2Exercises
                ),
                Lesson(
                    id = "u122_l2",
                    title = "Barang Dagangan, Jual Beli, Jam Beker & Penghematan",
                    subtitle = "Kosakata 货物, 买卖, 闹钟, dan 省",
                    grammarNote = "Niaga & hemat: 货物 (huòwù - barang dagangan), 买卖 (mǎimai - jual beli), 闹钟 (nàozhōng - jam beker), 省 (shěng - menghemat).",
                    newWords = listOf(
                        Word("w122_5", "货物", "huòwù", "Barang dagangan", "Kata Benda", "这批刚运到的货物质量经过了严格检验。", "Zhè pī gāng yùndào de huòwù zhìliàng jīngguò le yángé jiǎnyàn.", "Kualitas kiriman barang dagangan yang baru tiba ini telah melewati pemeriksaan ketat.", hskLevel = 5),
                        Word("w122_6", "买卖", "mǎimai", "Jual beli / usaha", "Kata Benda", "他们家世代做茶叶买卖生意一直很兴隆。", "Tāmen jiā shìdài zuò cháyè mǎimai shēngyi yìzhí hěn xīnglóng.", "Keluarga mereka turun-temurun menjalankan usaha jual beli teh dan selalu ramai.", hskLevel = 5),
                        Word("w122_7", "闹钟", "nàozhōng", "Jam beker", "Kata Benda", "为了不错过早班飞机我定了六点的闹钟。", "Wèile bù cuòguò zǎobān fēijī wǒ dìng le liùdiǎn de nàozhōng.", "Agar tidak ketinggalan pesawat pagi, saya menyetel jam beker pukul enam.", hskLevel = 5),
                        Word("w122_8", "省", "shěng", "Menghemat / provinsi", "Kata Kerja", "坐地铁上班比开车既省时间又省钱。", "Zuò dìtiě shàngbān bǐ kāichē jì shěng shíjiān yòu shěng qián.", "Naik kereta bawah tanah ke kantor lebih hemat waktu sekaligus hemat uang dibanding menyetir.", hskLevel = 5)
                    ),
                    exercises = bab122Stage2Part1Exercises,
                    exercisesPart1 = bab122Stage2Part1Exercises,
                    exercisesPart2 = bab122Stage2Part2Exercises
                ),
                Lesson(
                    id = "u122_l3",
                    title = "Provinsi, Harga Jual, Seleksi & Harga Pasar",
                    subtitle = "Kosakata 省份, 售价, 挑选, dan 物价",
                    grammarNote = "Pasar & pilihan: 省份 (shěngfèn - provinsi), 售价 (shòujià - harga jual), 挑选 (tiāoxuǎn - memilih teliti), 物价 (wùjià - harga kebutuhan).",
                    newWords = listOf(
                        Word("w122_9", "省份", "shěngfèn", "Provinsi", "Kata Benda", "中国不同省份都有各自独特的美食与风俗。", "Zhōngguó bùtóng shěngfèn dōu yǒu gèzì dútè de měishí yǔ fēngsú.", "Berbagai provinsi di Tiongkok masing-masing memiliki kuliner dan adat istiadat yang unik.", hskLevel = 5),
                        Word("w122_10", "售价", "shòujià", "Harga jual", "Kata Benda", "商店里每件商品都清楚标明了售价。", "Shāngdiàn lǐ měi jiàn shāngpǐn dōu qīngchu biāomíng le shòujià.", "Setiap produk di dalam toko mencantumkan harga jual dengan jelas.", hskLevel = 5),
                        Word("w122_11", "挑选", "tiāoxuǎn", "Memilih dengan teliti", "Kata Kerja", "妈妈在市场里仔细挑选了最新鲜的蔬果。", "Māma zài shìchǎng lǐ zǐxì tiāoxuǎn le zuì xīnxiān de shūguǒ.", "Ibu memilih dengan teliti sayur dan buah paling segar di pasar.", hskLevel = 5),
                        Word("w122_12", "物价", "wùjià", "Harga kebutuhan", "Kata Benda", "今年以来市场供应充足整体物价保持稳定。", "Jīnnián yǐlái shìchǎng gōngyìng chōngzú zhěngtǐ wùjià bǎochí wěndìng.", "Sejak awal tahun pasokan pasar melimpah, harga kebutuhan secara umum tetap stabil.", hskLevel = 5)
                    ),
                    exercises = bab122Stage3Part1Exercises,
                    exercisesPart1 = bab122Stage3Part1Exercises,
                    exercisesPart2 = bab122Stage3Part2Exercises
                ),
                Lesson(
                    id = "u122_l4",
                    title = "Barang Bawaan, Konsumsi, Konsumen & Perlengkapan",
                    subtitle = "Kosakata 物品, 消费, 消费者, dan 用品",
                    grammarNote = "Perilaku konsumen: 物品 (wùpǐn - barang), 消费 (xiāofèi - konsumsi/belanja), 消费者 (xiāofèizhě - konsumen), 用品 (yòngpǐn - perlengkapan).",
                    newWords = listOf(
                        Word("w122_13", "物品", "wùpǐn", "Barang / benda", "Kata Benda", "外出旅游时请随身保管好贵重物品。", "Wàichū lǚyóu shí qǐng suíshēn bǎoguǎn hǎo guìzhòng wùpǐn.", "Saat bepergian wisata, harap simpan baik-baik barang berharga yang dibawa.", hskLevel = 5),
                        Word("w122_14", "消费", "xiāofèi", "Konsumsi / berbelanja", "Kata Kerja", "年轻人越来越倡导绿色环保的理性消费观。", "Niánqīngrén yuèláiyuè chàngdǎo lǜsè huánbǎo de lǐxìng xiāofèi guān.", "Generasi muda semakin menggaungkan pola konsumsi rasional yang ramah lingkungan.", hskLevel = 5),
                        Word("w122_15", "消费者", "xiāofèizhě", "Konsumen", "Kata Benda", "品牌只有坚持高品质才能赢得消费者的长期信赖。", "Pǐnpái zhǐyǒu jiānchí gāopǐnzhì cáinéng yíngdé xiāofèizhě de chángqī xìnlài.", "Merek hanya dapat meraih kepercayaan jangka panjang konsumen jika menjaga kualitas tinggi.", hskLevel = 5),
                        Word("w122_16", "用品", "yòngpǐn", "Perlengkapan / barang", "Kata Benda", "公司行政部每月会统一采购办公用品。", "Gōngsī xíngzhèngbù měi yuè huì tǒngyī cǎigòu bàngōng yòngpǐn.", "Bagian administrasi perusahaan setiap bulan membeli perlengkapan kantor secara serentak.", hskLevel = 5)
                    ),
                    exercises = bab122Stage4Part1Exercises,
                    exercisesPart1 = bab122Stage4Part1Exercises,
                    exercisesPart2 = bab122Stage4Part2Exercises
                ),
                Lesson(
                    id = "u122_l5",
                    title = "Ongkos Kirim, Kenaikan Harga, Diskon & Nilai Langka",
                    subtitle = "Kosakata 运费, 涨价, 折扣, dan 珍贵",
                    grammarNote = "Belanja modern: 运费 (yùnfèi - ongkos kirim), 涨价 (zhǎngjià - naik harga), 折扣 (zhékòu - diskon), 珍贵 (zhēnguì - bernilai tinggi/langka).",
                    newWords = listOf(
                        Word("w122_17", "运费", "yùnfèi", "Ongkos kirim", "Kata Benda", "在这家网店购物满九十九元就可以免运费。", "Zài zhè jiā wǎngdiàn gòuwù mǎn jiǔshíjiǔ yuán jiù kěyǐ miǎn yùnfèi.", "Berbelanja di toko daring ini minimal sembilan puluh sembilan yuan bebas ongkos kirim.", hskLevel = 5),
                        Word("w122_18", "涨价", "zhǎngjià", "Naik harga", "Kata Kerja", "由于原材料成本上升部分商品今年略微涨价了。", "Yóuyú yuáncáiliào chéngběn shàngshēng bùfen shāngpǐn jīnnián lüèwēi zhǎngjià le.", "Karena biaya bahan baku meningkat, sebagian barang tahun ini sedikit naik harga.", hskLevel = 5),
                        Word("w122_19", "折扣", "zhékòu", "Diskon / potongan harga", "Kata Benda", "换季促销期间这家商场的服装折扣力度很大。", "Huànjì cùxiāo qījiān zhè jiā shāngchǎng de fúzhuāng zhékòu lìdù hěn dà.", "Selama promo pergantian musim, besaran diskon pakaian di mal ini sangat besar.", hskLevel = 5),
                        Word("w122_20", "珍贵", "zhēnguì", "Bernilai tinggi / langka", "Kata Sifat", "相册里保存着我们全家最珍贵的幸福回忆。", "Xiàngcè lǐ bǎocún zhe wǒmen quánjiā zuì zhēnguì de xìngfú huíyì.", "Di dalam album foto tersimpan kenangan bahagia paling berharga keluarga kami.", hskLevel = 5)
                    ),
                    exercises = bab122Stage5Part1Exercises,
                    exercisesPart1 = bab122Stage5Part1Exercises,
                    exercisesPart2 = bab122Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_123",
            unitNumber = 123,
            title = "Rekreasi, Hobi & Waktu Luang di Rumah",
            subtitle = "Apresiasi seni, hobi, waktu luang, hiburan sehat, komunitas warga, dan kemajuan bertahap",
            bannerTitle = "Rekreasi & Waktu Luang",
            emoji = "",
            level = "Level 123 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u123_n1", "Hening, Optimalkan & Langkah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u123_l1"),
                PathNode("u123_n2", "Warga, Kesenangan, Eropa & Jemur", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u123_l2"),
                PathNode("u123_n3", "Nikmati, Ikuti, Mainan & Kelilingi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u123_l3"),
                PathNode("u123_n4", "Senggang, Maju, Apresiasi & Santai", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u123_l4"),
                PathNode("u123_n5", "Amatir, Hiburan, Bertahap & Pakar", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u123_l5"),
                PathNode("u123_n6", "Kuis Cerita Bab 123", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u123_l1"),
                PathNode("u123_n7", "Review & Checkpoint Bab 123", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u123_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u123_l1",
                    title = "Keheningan, Bakat, Kandungan & Langkah Kaki",
                    subtitle = "Kosakata 沉默, 发挥, 含, dan 脚步",
                    grammarNote = "Ekspresi diri: 沉默 (chénmò - diam/hening), 发挥 (fāhuī - mengoptimalkan), 含 (hán - mengandung), 脚步 (jiǎobù - langkah kaki).",
                    newWords = listOf(
                        Word("w123_1", "沉默", "chénmò", "Diam / hening", "Kata Kerja", "听完这段感人的演讲全场陷入了片刻沉默。", "Tīngwán zhè duàn gǎnrén de yǎnjiǎng quánchǎng xiànrù le piànkè chénmò.", "Usai mendengar pidato menyentuh itu, seluruh hadirin terdiam hening sejenak.", hskLevel = 5),
                        Word("w123_2", "发挥", "fāhuī", "Mengoptimalkan / menyalurkan", "Kata Kerja", "这次音乐会让年轻演奏者充分发挥了才华。", "Zhè cì yīnyuèhuì ràng niánqīng yǎnzòuzhě chōngfèn fāhuī le cáihuá.", "Konser musik kali ini membuat para musisi muda menyalurkan bakatnya secara maksimal.", hskLevel = 5),
                        Word("w123_3", "含", "hán", "Mengandung", "Kata Kerja", "新鲜柑橘和绿叶蔬菜中含丰富的维生素。", "Xīnxiān gānjú hé lǜyè shūcài zhōng hán fēngfù de wéishēngsù.", "Jeruk segar dan sayuran berdaun hijau mengandung vitamin yang melimpah.", hskLevel = 5),
                        Word("w123_4", "脚步", "jiǎobù", "Langkah kaki", "Kata Benda", "放慢忙碌的脚步才能细细感受生活的美好。", "Fàngmàn mánglù de jiǎobù cáinéng xìxì gǎnshòu shēnghuó de měihǎo.", "Memperlambat langkah kesibukan barulah membuat kita dapat menikmati indahnya hidup.", hskLevel = 5)
                    ),
                    exercises = bab123Stage1Part1Exercises,
                    exercisesPart1 = bab123Stage1Part1Exercises,
                    exercisesPart2 = bab123Stage1Part2Exercises
                ),
                Lesson(
                    id = "u123_l2",
                    title = "Warga Komunitas, Kesenangan, Eropa & Sinar Matahari",
                    subtitle = "Kosakata 居民, 乐趣, 欧洲, dan 晒",
                    grammarNote = "Waktu santai: 居民 (jūmín - warga), 乐趣 (lèqù - kesenangan), 欧洲 (Ōuzhōu - Eropa), 晒 (shài - menjemur/berjemur).",
                    newWords = listOf(
                        Word("w123_5", "居民", "jūmín", "Warga / penduduk", "Kata Benda", "社区公园建成后附近居民每天都来散步锻炼。", "Shèqū gōngyuán jiànchéng hòu fùjìn jūmín měitiān dōu lái sànbù duànliàn.", "Setelah taman lingkungan selesai dibangun, warga sekitar setiap hari datang berjalan santai.", hskLevel = 5),
                        Word("w123_6", "乐趣", "lèqù", "Kesenangan / kenikmatan", "Kata Benda", "在阳台种花养草给爷爷的退休生活增添了乐趣。", "Zài yángtái zhònghuā yǎngcǎo gěi yéye de tuìxiū shēnghuó zēngtiān le lèqù.", "Menanam bunga di balkon menambah banyak kesenangan bagi masa pensiun kakek.", hskLevel = 5),
                        Word("w123_7", "欧洲", "Ōuzhōu", "Eropa", "Kata Benda", "去年暑假我们乘坐火车游览了几座欧洲古城。", "Qùnián shǔjià wǒmen chéngzuò huǒchē yóulǎn le jǐ zuò Ōuzhōu gǔchéng.", "Liburan musim panas lalu kami naik kereta menjelajahi beberapa kota tua di Eropa.", hskLevel = 5),
                        Word("w123_8", "晒", "shài", "Menjemur / berjemur", "Kata Kerja", "今天阳光明媚适合把冬天的棉被拿出去晒一晒。", "Jīntiān yángguāng míngmèi shìhé bǎ dōngtiān de miánbèi ná chūqù shàiyíshài.", "Hari ini sinar matahari cerah, cocok mengeluarkan selimut musim dingin untuk dijemur.", hskLevel = 5)
                    ),
                    exercises = bab123Stage2Part1Exercises,
                    exercisesPart1 = bab123Stage2Part1Exercises,
                    exercisesPart2 = bab123Stage2Part2Exercises
                ),
                Lesson(
                    id = "u123_l3",
                    title = "Menikmati Alam, Mengikuti, Mainan & Tema Diskusi",
                    subtitle = "Kosakata 赏, 随, 玩具, dan 围绕",
                    grammarNote = "Aktivitas keluarga: 赏 (shǎng - menikmati keindahan), 随 (suí - mengikuti/seiring), 玩具 (wánjù - mainan), 围绕 (wéirào - mengelilingi/berfokus pada).",
                    newWords = listOf(
                        Word("w123_9", "赏", "shǎng", "Menikmati keindahan", "Kata Kerja", "中秋夜晚家人围坐庭院一起吃月饼赏明月。", "Zhōngqiū yèwǎn jiārén wéizuò tíngyuàn yìqǐ chī yuèbǐng shǎng míngyuè.", "Pada malam Festival Pertengahan Musim Gugur, keluarga duduk di halaman makan kue bulan sambil menikmati bulan purnama.", hskLevel = 5),
                        Word("w123_10", "随", "suí", "Mengikuti / seiring", "Kata Kerja", "请随我往这边走我带您参观展厅。", "Qǐng suí wǒ wǎng zhèbiān zǒu wǒ dài nín cānguān zhǎntīng.", "Silakan ikuti saya ke sebelah sini, saya antar Anda melihat ruang pameran.", hskLevel = 5),
                        Word("w123_11", "玩具", "wánjù", "Mainan", "Kata Benda", "益智拼图玩具既有趣又能锻炼孩子的思维。", "Yìzhì pīntú wánjù jì yǒuqù yòu néng duànliàn háizi de sīwéi.", "Mainan puzzle edukatif menyenangkan sekaligus melatih daya pikir anak.", hskLevel = 5),
                        Word("w123_12", "围绕", "wéirào", "Mengelilingi / berfokus pada", "Kata Kerja", "今天的读书会围绕现代文学主题展开讨论。", "Jīntiān de dúshūhuì wéirào xiàndài wénxué zhǔtí zhǎnkāi tǎolùn.", "Klub membaca hari ini berdiskusi dengan berfokus pada tema sastra modern.", hskLevel = 5)
                    ),
                    exercises = bab123Stage3Part1Exercises,
                    exercisesPart1 = bab123Stage3Part1Exercises,
                    exercisesPart2 = bab123Stage3Part2Exercises
                ),
                Lesson(
                    id = "u123_l4",
                    title = "Waktu Senggang, Semangat Positif, Apresiasi & Rekreasi",
                    subtitle = "Kosakata 闲, 向上, 欣赏, dan 休闲",
                    grammarNote = "Gaya hidup seimbang: 闲 (xián - senggang/luang), 向上 (xiàngshàng - ke atas/maju), 欣赏 (xīnshǎng - mengapresiasi), 休闲 (xiūxián - santai/rekreasi).",
                    newWords = listOf(
                        Word("w123_13", "闲", "xián", "Senggang / luang", "Kata Sifat", "周末闲下来的时候我喜欢泡壶茶听音乐。", "Zhōumò xián xiàlái de shíhou wǒ xǐhuan pào hú chá tīng yīnyuè.", "Saat waktu senggang di akhir pekan, saya suka menyeduh sepoci teh dan mendengar musik.", hskLevel = 5),
                        Word("w123_14", "向上", "xiàngshàng", "Ke atas / maju terus", "Kata Kerja", "这部励志电影传递了积极向上的生活态度。", "Zhè bù lìzhì diànyǐng chuándì le jījí xiàngshàng de shēnghuó tàidù.", "Film inspiratif ini menyampaikan sikap hidup yang positif dan terus maju ke atas.", hskLevel = 5),
                        Word("w123_15", "欣赏", "xīnshǎng", "Mengapresiasi / menikmati", "Kata Kerja", "站在山顶可以欣赏到整座城市的迷人夜景。", "Zhàn zài shāndǐng kěyǐ xīnshǎng dào zhěngzuò chéngshì de mírén yèjǐng.", "Berdiri di puncak bukit kita dapat menikmati pemandangan malam kota yang memikat.", hskLevel = 5),
                        Word("w123_16", "休闲", "xiūxián", "Santai / rekreasi", "Kata Kerja", "这座滨海小镇是人们周末度假休闲的好去处。", "Zhè zuò bīnhǎi xiǎozhèn shì rénmen zhōumò dùjià xiūxián de hǎo qùchù.", "Kota kecil tepi pantai ini adalah tempat ideal bagi orang-orang untuk bersantai di akhir pekan.", hskLevel = 5)
                    ),
                    exercises = bab123Stage4Part1Exercises,
                    exercisesPart1 = bab123Stage4Part1Exercises,
                    exercisesPart2 = bab123Stage4Part2Exercises
                ),
                Lesson(
                    id = "u123_l5",
                    title = "Hobi Waktu Luang, Hiburan, Bertahap & Pakar",
                    subtitle = "Kosakata 业余, 娱乐, 逐步, dan 专家",
                    grammarNote = "Pengembangan diri: 业余 (yèyú - waktu luang/amatir), 娱乐 (yúlè - hiburan), 逐步 (zhúbù - secara bertahap), 专家 (zhuānjiā - pakar/ahli).",
                    newWords = listOf(
                        Word("w123_17", "业余", "yèyú", "Waktu luang / amatir", "Kata Sifat", "业余时间他喜欢摄影和参加羽毛球俱乐部。", "Yèyú shíjiān tā xǐhuan shèyǐng hé cānjiā yǔmáoqiú jùlèbù.", "Di waktu luang ia gemar fotografi dan mengikuti klub bulu tangkis.", hskLevel = 5),
                        Word("w123_18", "娱乐", "yúlè", "Hiburan", "Kata Benda", "健康的文化娱乐活动能缓解工作带来的压力。", "Jiànkāng de wénhuà yúlè huódòng néng huǎnjiě gōngzuò dàilái de yālì.", "Kegiatan hiburan budaya yang sehat dapat meredakan tekanan akibat pekerjaan.", hskLevel = 5),
                        Word("w123_19", "逐步", "zhúbù", "Secara bertahap", "Kata Keterangan", "通过每天坚持练习她的汉语水平正在逐步提高。", "Tōngguò měitiān jiānchí liànxí tā de Hànyǔ shuǐpíng zhèngzài zhúbù tígāo.", "Melalui latihan tekun setiap hari, kemampuan bahasa Mandarinnya meningkat secara bertahap.", hskLevel = 5),
                        Word("w123_20", "专家", "zhuānjiā", "Pakar / ahli", "Kata Benda", "学校邀请了一位知名营养专家来举办健康讲座。", "Xuéxiào yāoqǐng le yí wèi zhīmíng yíngyǎng zhuānjiā lái jǔbàn jiànkāng jiǎngzuò.", "Sekolah mengundang seorang pakar gizi ternama untuk mengadakan seminar kesehatan.", hskLevel = 5)
                    ),
                    exercises = bab123Stage5Part1Exercises,
                    exercisesPart1 = bab123Stage5Part1Exercises,
                    exercisesPart2 = bab123Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_124",
            unitNumber = 124,
            title = "Pesta, Perayaan & Momen Kebersamaan",
            subtitle = "Perayaan besar, ucapan selamat, Hari Nasional, Tahun Baru, detail acara, dan saling memberi hadiah",
            bannerTitle = "Perayaan & Kebersamaan",
            emoji = "",
            level = "Level 124 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u124_n1", "Isi Ulang, Skala Besar & Masa Lalu", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u124_l1"),
                PathNode("u124_n2", "Berpamitan, Selamat & Hari Nasional", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u124_l2"),
                PathNode("u124_n3", "Segera, Awal Tahun, Muda & Kini", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u124_l3"),
                PathNode("u124_n4", "Mendalam, Ibu Kota, Momen & Detail", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u124_l4"),
                PathNode("u124_n5", "Miring, Tahun Baru & Beri Hadiah", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u124_l5"),
                PathNode("u124_n6", "Kuis Cerita Bab 124", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u124_l1"),
                PathNode("u124_n7", "Review & Checkpoint Bab 124", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u124_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u124_l1",
                    title = "Acara Skala Besar, Perbandingan & Kenangan Dulu",
                    subtitle = "Kosakata 充值, 大型, 大于, dan 当年",
                    grammarNote = "Skala & waktu: 充值 (chōngzhí - isi ulang), 大型 (dàxíng - skala besar), 大于 (dàyú - lebih besar dari), 当年 (dāngnián - tahun itu/masa lalu).",
                    newWords = listOf(
                        Word("w124_1", "充值", "chōngzhí", "Isi ulang / top up", "Kata Kerja", "现在用手机给公交卡充值几秒就能到账。", "Xiànzài yòng shǒujī gěi gōngjiāokǎ chōngzhí jǐ miǎo jiù néng dàozhàng.", "Sekarang mengisi ulang kartu transportasi lewat ponsel langsung masuk dalam beberapa detik.", hskLevel = 5),
                        Word("w124_2", "大型", "dàxíng", "Skala besar", "Kata Sifat", "本周末市体育馆将举办一场大型音乐晚会。", "Běn zhōumò shì tǐyùguǎn jiāng jǔbàn yì chǎng dàxíng yīnyuè wǎnhuì.", "Akhir pekan ini gedung olahraga kota akan menggelar konser musik skala besar.", hskLevel = 5),
                        Word("w124_3", "大于", "dàyú", "Lebih besar dari", "Kata Kerja", "这次公益活动的实际报名人数远远大于预期。", "Zhè cì gōngyì huódòng de shíjì bàomíng rénshù yuǎnyuǎn dàyú yùqī.", "Jumlah pendaftar nyata kegiatan sosial kali ini jauh lebih besar dari perkiraan.", hskLevel = 5),
                        Word("w124_4", "当年", "dāngnián", "Tahun itu / masa lalu", "Kata Benda", "老同学聚会时大家兴致勃勃地聊起当年的趣事。", "Lǎo tóngxué jùhuì shí dàjiā xìngzhìbóbó de liáoqǐ dāngnián de qùshì.", "Saat reuni teman lama, semua bersemangat mengenang kisah seru masa lalu.", hskLevel = 5)
                    ),
                    exercises = bab124Stage1Part1Exercises,
                    exercisesPart1 = bab124Stage1Part1Exercises,
                    exercisesPart2 = bab124Stage1Part2Exercises
                ),
                Lesson(
                    id = "u124_l2",
                    title = "Perpisahan, Ucapan Selamat, Hari Nasional & Perubahan Besar",
                    subtitle = "Kosakata 告别, 恭喜, 国庆, dan 巨大",
                    grammarNote = "Momen perayaan: 告别 (gàobié - berpamitan), 恭喜 (gōngxǐ - mengucapkan selamat), 国庆 (guóqìng - Hari Nasional), 巨大 (jùdà - sangat besar).",
                    newWords = listOf(
                        Word("w124_5", "告别", "gàobié", "Berpamitan", "Kata Kerja", "在机场分别时我们拥抱着向好友挥手告别。", "Zài jīchǎng fēnbié shí wǒmen yōngbào zhe xiàng hǎoyǒu huīshǒu gàobié.", "Saat berpisah di bandara, kami berpelukan dan melambaikan tangan berpamitan kepada sahabat.", hskLevel = 5),
                        Word("w124_6", "恭喜", "gōngxǐ", "Mengucapkan selamat", "Kata Kerja", "恭喜你顺利通过了汉语水平五级考试。", "Gōngxǐ nǐ shùnlì tōngguò le Hànyǔ shuǐpíng wǔjí kǎoshì.", "Selamat atas keberhasilanmu lulus ujian kemampuan bahasa Mandarin tingkat lima!", hskLevel = 5),
                        Word("w124_7", "国庆", "guóqìng", "Hari Nasional", "Kata Benda", "国庆黄金周期间许多家庭选择外出旅游度假。", "Guóqìng huángjīnzhōu qījiān xǔduō jiātíng xuǎnzé wàichū lǚyóu dùjià.", "Selama pekan libur Hari Nasional, banyak keluarga memilih bepergian wisata.", hskLevel = 5),
                        Word("w124_8", "巨大", "jùdà", "Sangat besar", "Kata Sifat", "近十年来这座城市的交通发生了巨大变化。", "Jìn shí nián lái zhè zuò chéngshì de jiāotōng fāshēng le jùdà biànhuà.", "Dalam sepuluh tahun terakhir, transportasi kota ini mengalami perubahan sangat besar.", hskLevel = 5)
                    ),
                    exercises = bab124Stage2Part1Exercises,
                    exercisesPart1 = bab124Stage2Part1Exercises,
                    exercisesPart2 = bab124Stage2Part2Exercises
                ),
                Lesson(
                    id = "u124_l3",
                    title = "Tindakan Segera, Awal Tahun, Warna Muda & Masa Kini",
                    subtitle = "Kosakata 立刻, 年初, 浅, dan 如今",
                    grammarNote = "Rentang waktu: 立刻 (lìkè - segera/langsung), 年初 (niánchū - awal tahun), 浅 (qiǎn - dangkal/warna muda), 如今 (rújīn - kini/saat ini).",
                    newWords = listOf(
                        Word("w124_9", "立刻", "lìkè", "Segera / langsung", "Kata Keterangan", "接到朋友的邀请电话后我立刻出发赶往餐厅。", "Jiēdào péngyou de yāoqǐng diànhuà hòu wǒ lìkè chūfā gǎnwǎng cāntīng.", "Setelah menerima telepon undangan teman, saya langsung berangkat menuju restoran.", hskLevel = 5),
                        Word("w124_10", "年初", "niánchū", "Awal tahun", "Kata Benda", "今年年初定下的阅读计划我已经顺利完成了。", "Jīnnián niánchū dìng xià de yuèdú jìhuà wǒ yǐjīng shùnlì wánchéng le.", "Rencana membaca yang ditetapkan pada awal tahun ini sudah berhasil saya tuntaskan.", hskLevel = 5),
                        Word("w124_11", "浅", "qiǎn", "Dangkal / warna muda", "Kata Sifat", "这条小溪的水很浅清澈得能看见鹅卵石。", "Zhè tiáo xiǎoxī de shuǐ hěn qiǎn qīngchè de néng kànjiàn éluǎnshí.", "Air sungai kecil ini sangat dangkal, begitu jernih hingga batu kerikilnya terlihat.", hskLevel = 5),
                        Word("w124_12", "如今", "rújīn", "Kini / saat ini", "Kata Benda", "如今移动支付普及出门购物变得十分便捷。", "Rújīn yídòng zhīfù pǔjí chūmén gòuwù biànde shífēn biànjié.", "Kini pembayaran seluler meluas, berbelanja di luar menjadi sangat praktis.", hskLevel = 5)
                    ),
                    exercises = bab124Stage3Part1Exercises,
                    exercisesPart1 = bab124Stage3Part1Exercises,
                    exercisesPart2 = bab124Stage3Part2Exercises
                ),
                Lesson(
                    id = "u124_l4",
                    title = "Kesan Mendalam, Ibu Kota Provinsi, Momen & Detail",
                    subtitle = "Kosakata 深刻, 省会, 时刻, dan 细节",
                    grammarNote = "Refleksi & kecermatan: 深刻 (shēnkè - mendalam), 省会 (shěnghuì - ibu kota provinsi), 时刻 (shíkè - momen/senantiasa), 细节 (xìjié - detail).",
                    newWords = listOf(
                        Word("w124_13", "深刻", "shēnkè", "Mendalam", "Kata Sifat", "那场精彩的跨年音乐会给我留下了深刻印象。", "Nà chǎng jīngcǎi de kuànián yīnyuèhuì gěi wǒ liúxià le shēnkè yìnxiàng.", "Konser malam tahun baru yang memukau itu meninggalkan kesan mendalam bagi saya.", hskLevel = 5),
                        Word("w124_14", "省会", "shěnghuì", "Ibu kota provinsi", "Kata Benda", "杭州和成都都是风景如画的著名省会城市。", "Hángzhōu hé Chéngdū dōu shì fēngjǐng rúhuà de zhùmíng shěnghuì chéngshì.", "Hangzhou dan Chengdu keduanya adalah ibu kota provinsi ternama berpanorama indah.", hskLevel = 5),
                        Word("w124_15", "时刻", "shíkè", "Momen / senantiasa", "Kata Benda", "相机记录下了家人欢聚一堂的珍贵时刻。", "Xiàngjī jìlù xià le jiārén huānjù yìtáng de zhēnguì shíkè.", "Kamera mengabadikan momen berharga saat seluruh keluarga berkumpul gembira.", hskLevel = 5),
                        Word("w124_16", "细节", "xìjié", "Detail", "Kata Benda", "筹办庆典活动时每一个小细节都不能忽视。", "Chóubàn qìngdiǎn huódòng shí měi yígè xiǎo xìjié dōu bù néng hūshì.", "Saat mempersiapkan acara perayaan, setiap detail kecil pun tidak boleh diabaikan.", hskLevel = 5)
                    ),
                    exercises = bab124Stage4Part1Exercises,
                    exercisesPart1 = bab124Stage4Part1Exercises,
                    exercisesPart2 = bab124Stage4Part2Exercises
                ),
                Lesson(
                    id = "u124_l5",
                    title = "Posisi Miring, Tahun Baru Masehi & Pemberian Hadiah",
                    subtitle = "Kosakata 斜, 元旦, 赠, dan 赠送",
                    grammarNote = "Perayaan & hadiah: 斜 (xié - miring), 元旦 (Yuándàn - Tahun Baru Masehi), 赠 (zèng - menghadiahkan), 赠送 (zèngsòng - memberikan hadiah).",
                    newWords = listOf(
                        Word("w124_17", "斜", "xié", "Miring", "Kata Sifat", "墙上那幅合影有点斜请帮忙摆正一下。", "Qiáng shang nà fú héyǐng yǒudiǎn xié qǐng bāngmáng bǎi zhèng yíxià.", "Foto bersama di dinding itu agak miring, tolong bantu luruskan sebentar.", hskLevel = 5),
                        Word("w124_18", "元旦", "Yuándàn", "Tahun Baru Masehi", "Kata Benda", "每年元旦前夕学校都会举办热闹的迎新晚会。", "Měinián Yuándàn qiánxī xuéxiào dōu huì jǔbàn rènao de yíngxīn wǎnhuì.", "Setiap malam menjelang Tahun Baru Masehi, sekolah menggelar pesta penyambutan meriah.", hskLevel = 5),
                        Word("w124_19", "赠", "zèng", "Menghadiahkan", "Kata Kerja", "作者在新书扉页上亲笔写下赠给读者的寄语。", "Zuòzhě zài xīnshū fēiyè shang qīnbǐ xiěxià zèng gěi dúzhě de jìyǔ.", "Penulis menuliskan sendiri pesan yang dihadiahkan kepada pembaca di halaman depan buku barunya.", hskLevel = 5),
                        Word("w124_20", "赠送", "zèngsòng", "Memberikan hadiah", "Kata Kerja", "主办方向每位来宾赠送了一份精美纪念品。", "Zhǔbànfāng xiàng měi wèi láibīn zèngsòng le yí fèn jīngměi jìniànpǐn.", "Penyelenggara memberikan hadiah satu cendera mata cantik kepada setiap tamu undangan.", hskLevel = 5)
                    ),
                    exercises = bab124Stage5Part1Exercises,
                    exercisesPart1 = bab124Stage5Part1Exercises,
                    exercisesPart2 = bab124Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_125",
            unitNumber = 125,
            title = "Keamanan Rumah, Perbaikan & Layanan Domestik",
            subtitle = "Keselamatan, paket, kemasan, petugas keamanan, perkakas, pekerjaan rumah, perbaikan, dan pos",
            bannerTitle = "Keamanan & Layanan Rumah",
            emoji = "",
            level = "Level 125 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u125_n1", "Sabuk Pengaman, Paket & Cakupan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u125_l1"),
                PathNode("u125_n2", "Kemasan, Keamanan & Kode QR", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u125_l2"),
                PathNode("u125_n3", "Perkakas, Rumah Tangga & Layanan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u125_l3"),
                PathNode("u125_n4", "Selamat, Gembok & Isi Formulir", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u125_l4"),
                PathNode("u125_n5", "Perbaikan, Memiliki & Kirim Pos", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u125_l5"),
                PathNode("u125_n6", "Kuis Cerita Bab 125", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u125_l1"),
                PathNode("u125_n7", "Review & Checkpoint Bab 125", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u125_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u125_l1",
                    title = "Keselamatan Berkendara, Paket & Cakupan Layanan",
                    subtitle = "Kosakata 安全带, 包裹, 包含, dan 包括",
                    grammarNote = "Layanan & keselamatan: 安全带 (ānquándài - sabuk pengaman), 包裹 (bāoguǒ - paket), 包含 (bāohán - mengandung/memuat), 包括 (bāokuò - mencakup/termasuk).",
                    newWords = listOf(
                        Word("w125_1", "安全带", "ānquándài", "Sabuk pengaman", "Kata Benda", "无论坐前排还是后排上车后都请系好安全带。", "Wúlùn zuò qiánpái háishi hòupái shàngchē hòu dōu qǐng jìhǎo ānquándài.", "Baik duduk di kursi depan maupun belakang, setelah naik mobil harap pasang sabuk pengaman.", hskLevel = 5),
                        Word("w125_2", "包裹", "bāoguǒ", "Paket / parsel", "Kata Benda", "快递员刚才把我在网上买的包裹送到了门口。", "Kuàidìyuán gāngcái bǎ wǒ zài wǎngshàng mǎi de bāoguǒ sòngdào le ménkǒu.", "Kurir baru saja mengantarkan paket yang saya beli secara daring ke depan pintu.", hskLevel = 5),
                        Word("w125_3", "包含", "bāohán", "Mengandung / memuat", "Kata Kerja", "这份维修报价单已经包含了零件费和人工费。", "Zhè fèn wéixiū bàojiàdān yǐjīng bāohán le língjiànfèi hé réngōngfèi.", "Rincian biaya perbaikan ini sudah memuat biaya suku cadang dan tenaga kerja.", hskLevel = 5),
                        Word("w125_4", "包括", "bāokuò", "Mencakup / termasuk", "Kata Kerja", "社区便民服务包括家电维修快递代收和保洁。", "Shèqū biànmín fúwù bāokuò jiādiàn wéixiū kuàidì dàishōu hé bǎojié.", "Layanan warga komunitas mencakup perbaikan elektronik, titip paket, dan kebersihan.", hskLevel = 5)
                    ),
                    exercises = bab125Stage1Part1Exercises,
                    exercisesPart1 = bab125Stage1Part1Exercises,
                    exercisesPart2 = bab125Stage1Part2Exercises
                ),
                Lesson(
                    id = "u125_l2",
                    title = "Kemasan Ramah Lingkungan, Keamanan & Kode QR",
                    subtitle = "Kosakata 包装, 保安, 补充, dan 二维码",
                    grammarNote = "Layanan modern: 包装 (bāozhuāng - kemasan), 保安 (bǎo'ān - petugas keamanan), 补充 (bǔchōng - melengkapi), 二维码 (èrwéimǎ - kode QR).",
                    newWords = listOf(
                        Word("w125_5", "包装", "bāozhuāng", "Kemasan / mengemas", "Kata Benda", "这家店铺采用可降解纸箱进行环保包装。", "Zhè jiā diànpù cǎiyòng kě jiàngjiě zhǐxiāng jìnxíng huánbǎo bāozhuāng.", "Toko ini menggunakan kardus ramah lingkungan yang mudah terurai untuk kemasan.", hskLevel = 5),
                        Word("w125_6", "保安", "bǎo'ān", "Petugas keamanan", "Kata Benda", "小区的保安叔叔每天尽职巡逻守护大家安全。", "Xiǎoqū de bǎo'ān shūshu měitiān jìnzhí xúnluó shǒuhù dàjiā ānquán.", "Petugas keamanan kompleks setiap hari berpatroli penuh tanggung jawab menjaga keselamatan warga.", hskLevel = 5),
                        Word("w125_7", "补充", "bǔchōng", "Melengkapi / menambah", "Kata Kerja", "夏天运动出汗多要及时喝水补充水分。", "Xiàtiān yùndòng chūhàn duō yào jíshí hēshuǐ bǔchōng shuǐfèn.", "Saat musim panas banyak berkeringat ketika berolahraga, harus segera minum untuk menambah cairan tubuh.", hskLevel = 5),
                        Word("w125_8", "二维码", "èrwéimǎ", "Kode QR", "Kata Benda", "用手机扫描桌上的二维码就可以直接点餐结账。", "Yòng shǒujī sǎomiáo zhuōshang de èrwéimǎ jiù kěyǐ zhíjiē diǎncān jiézhàng.", "Memindai kode QR di atas meja dengan ponsel bisa langsung memesan dan membayar.", hskLevel = 5)
                    ),
                    exercises = bab125Stage2Part1Exercises,
                    exercisesPart1 = bab125Stage2Part1Exercises,
                    exercisesPart2 = bab125Stage2Part2Exercises
                ),
                Lesson(
                    id = "u125_l3",
                    title = "Perkakas, Pekerjaan Rumah, Layanan Baru & Kebocoran",
                    subtitle = "Kosakata 工具, 家务, 开通, dan 漏",
                    grammarNote = "Perawatan rumah: 工具 (gōngjù - perkakas/alat), 家务 (jiāwù - pekerjaan rumah), 开通 (kāitōng - membuka jalur/layanan), 漏 (lòu - bocor).",
                    newWords = listOf(
                        Word("w125_9", "工具", "gōngjù", "Perkakas / alat", "Kata Benda", "家里常备一套实用维修工具能解决不少小问题。", "Jiālǐ chángbèi yí tào shíyòng wéixiū gōngjù néng jiějué bùshǎo xiǎo wèntí.", "Menyediakan seperangkat perkakas perbaikan praktis di rumah bisa mengatasi banyak masalah kecil.", hskLevel = 5),
                        Word("w125_10", "家务", "jiāwù", "Pekerjaan rumah tangga", "Kata Benda", "全家人一起分担家务既轻松又充满温馨。", "Quánjiā rén yìqǐ fēndān jiāwù jì qīngsōng yòu chōngmǎn wēnxīn.", "Seluruh anggota keluarga berbagi pekerjaan rumah tangga terasa ringan sekaligus penuh kehangatan.", hskLevel = 5),
                        Word("w125_11", "开通", "kāitōng", "Membuka layanan / jalur", "Kata Kerja", "家门口新开通的地铁线路让通勤快了一半。", "Jiā ménkǒu xīn kāitōng de dìtiě xiànlù ràng tōngqín kuài le yíbàn.", "Jalur kereta bawah tanah yang baru dibuka di dekat rumah mempercepat perjalanan kerja separuhnya.", hskLevel = 5),
                        Word("w125_12", "漏", "lòu", "Bocor", "Kata Kerja", "厨房水龙头有点漏水请尽快联系师傅修理。", "Chúfáng shuǐlóngtóu yǒudiǎn lòu shuǐ qǐng jǐnkuài liánxì shīfu xiūlǐ.", "Keran air dapur agak bocor, tolong segera hubungi teknisi untuk memperbaikinya.", hskLevel = 5)
                    ),
                    exercises = bab125Stage3Part1Exercises,
                    exercisesPart1 = bab125Stage3Part1Exercises,
                    exercisesPart2 = bab125Stage3Part2Exercises
                ),
                Lesson(
                    id = "u125_l4",
                    title = "Keselamatan, Keteguhan, Mengunci Pintu & Mengisi Formulir",
                    subtitle = "Kosakata 平安, 穷, 锁, dan 填",
                    grammarNote = "Keamanan & administrasi: 平安 (píng'ān - selamat/damai), 穷 (qióng - miskin), 锁 (suǒ - gembok/mengunci), 填 (tián - mengisi formulir).",
                    newWords = listOf(
                        Word("w125_13", "平安", "píng'ān", "Selamat / damai", "Kata Sifat", "到达目的地后请发条消息向家人报平安。", "Dàodá mùdìdì hòu qǐng fā tiáo xiāoxi xiàng jiārén bào píng'ān.", "Setelah tiba di tempat tujuan, kirimkan pesan untuk mengabarkan selamat kepada keluarga.", hskLevel = 5),
                        Word("w125_14", "穷", "qióng", "Miskin", "Kata Sifat", "无论出身穷还是富勤奋努力都能创造美好未来。", "Wúlùn chūshēn qióng háishi fù qínfèn nǔlì dōu néng chuàngzào měihǎo wèilái.", "Tidak peduli berasal dari keluarga miskin atau kaya, kerja keras dapat menciptakan masa depan cerah.", hskLevel = 5),
                        Word("w125_15", "锁", "suǒ", "Gembok / mengunci", "Kata Kerja", "晚上睡觉前记得检查大门和窗户是否锁好。", "Wǎnshang shuìjiào qián jìde jiǎnchá dàmén hé chuānghu shìfǒu suǒ hǎo.", "Sebelum tidur malam, ingat periksa apakah pintu utama dan jendela sudah terkunci baik.", hskLevel = 5),
                        Word("w125_16", "填", "tián", "Mengisi formulir", "Kata Kerja", "办理物业登记时请先认真填好这张信息表。", "Bànlǐ wùyè dēngjì shí qǐng xiān rènzhēn tián hǎo zhè zhāng xìnxībiǎo.", "Saat mengurus pendaftaran hunian, harap isi formulir informasi ini dengan teliti lebih dulu.", hskLevel = 5)
                    ),
                    exercises = bab125Stage4Part1Exercises,
                    exercisesPart1 = bab125Stage4Part1Exercises,
                    exercisesPart2 = bab125Stage4Part2Exercises
                ),
                Lesson(
                    id = "u125_l5",
                    title = "Perbaikan, Objektivitas, Kepemilikan & Pengiriman Pos",
                    subtitle = "Kosakata 维修, 无关, 拥有, dan 邮寄",
                    grammarNote = "Perawatan & ekspedisi: 维修 (wéixiū - memperbaiki/perawatan), 无关 (wúguān - tidak berkaitan), 拥有 (yōngyǒu - memiliki), 邮寄 (yóujì - mengirim lewat pos).",
                    newWords = listOf(
                        Word("w125_17", "维修", "wéixiū", "Memperbaiki / perawatan", "Kata Kerja", "空调不制冷了我预约了售后师傅上门维修。", "Kōngtiáo bù zhìlěng le wǒ yùyuē le shòuhòu shīfu shàngmén wéixiū.", "Pendingin udara tidak dingin lagi, saya sudah memesan teknisi layanan purnajual datang memperbaiki.", hskLevel = 5),
                        Word("w125_18", "无关", "wúguān", "Tidak berkaitan", "Kata Kerja", "幸福感往往和心态有关而与物质多少无关。", "Xìngfú gǎn wǎngwǎng hé xīntài yǒuguān ér yǔ wùzhì duōshao wúguān.", "Rasa bahagia sering kali berkaitan dengan pola pikir dan tidak berkaitan dengan banyaknya materi.", hskLevel = 5),
                        Word("w125_19", "拥有", "yōngyǒu", "Memiliki", "Kata Kerja", "拥有一个温暖和睦的家庭是最大的幸福。", "Yōngyǒu yí gè wēnnuǎn hémù de jiātíng shì zuìdà de xìngfú.", "Memiliki keluarga yang hangat dan harmonis adalah kebahagiaan terbesar.", hskLevel = 5),
                        Word("w125_20", "邮寄", "yóujì", "Mengirim lewat pos", "Kata Kerja", "请把签好字的合同原件通过快递邮寄给我们。", "Qǐng bǎ qiānhǎo zì de hétong yuánjiàn tōngguò kuàidì yóujì gěi wǒmen.", "Harap kirimkan dokumen asli kontrak yang sudah ditandatangani lewat pos ekspres kepada kami.", hskLevel = 5)
                    ),
                    exercises = bab125Stage5Part1Exercises,
                    exercisesPart1 = bab125Stage5Part1Exercises,
                    exercisesPart2 = bab125Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_126",
            unitNumber = 126,
            title = "Anatomi Tubuh & Pancaindra Manusia",
            subtitle = "Punggung, otak, otot, tubuh manusia, jari tangan, lambung, gigi, dan pinggang",
            bannerTitle = "Anatomi & Tubuh Manusia",
            emoji = "",
            level = "Level 126 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u126_n1", "Punggung, Otak & Menunduk", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u126_l1"),
                PathNode("u126_n2", "Lembaga, Robot, Otot & Bangun", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u126_l2"),
                PathNode("u126_n3", "Di Dalam, Menuju & Tubuh Manusia", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u126_l3"),
                PathNode("u126_n4", "Polos, Batu, Jari & Akhiran", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u126_l4"),
                PathNode("u126_n5", "Pulang Pergi, Lambung, Gigi & Pinggang", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u126_l5"),
                PathNode("u126_n6", "Kuis Cerita Bab 126", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u126_l1"),
                PathNode("u126_n7", "Review & Checkpoint Bab 126", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u126_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u126_l1",
                    title = "Punggung, Dukungan, Otak & Kebiasaan Postur",
                    subtitle = "Kosakata 背, 背后, 大脑, dan 低头",
                    grammarNote = "Anatomi & fokus: 背 (bèi - punggung/menghafal), 背后 (bèihòu - di belakang), 大脑 (dànǎo - otak), 低头 (dītóu - menundukkan kepala).",
                    newWords = listOf(
                        Word("w126_1", "背", "bèi", "Punggung / menghafal", "Kata Benda", "长期伏案工作容易引起肩膀和后背酸痛。", "Chángqī fú'àn gōngzuò róngyì yǐnqǐ jiānbǎng hé hòu bèi suāntòng.", "Bekerja membungkuk di meja dalam waktu lama mudah menyebabkan bahu dan punggung pegal.", hskLevel = 5),
                        Word("w126_2", "背后", "bèihòu", "Di belakang", "Kata Benda", "每一份耀眼成绩的背后都凝聚着辛勤汗水。", "Měi yí fèn yàoyǎn chéngjì de bèihòu dōu níngjù zhe xīnqín hànshuǐ.", "Di belakang setiap prestasi gemilang tersimpan tetesan keringat kerja keras.", hskLevel = 5),
                        Word("w126_3", "大脑", "dànǎo", "Otak", "Kata Benda", "充足的睡眠能让大脑保持清醒和高效运转。", "Chōngzú de shuìmián néng ràng dànǎo bǎochí qīngxǐng hé gāoxiào yùnzhuǎn.", "Tidur yang cukup dapat menjaga otak tetap jernih dan bekerja efisien.", hskLevel = 5),
                        Word("w126_4", "低头", "dītóu", "Menundukkan kepala", "Kata Kerja", "长时间低头看手机对视力和颈椎都不好。", "Chángshíjiān dītóu kàn shǒujī duì shìlì hé jǐngzhuī dōu bù hǎo.", "Menundukkan kepala melihat ponsel terlalu lama tidak baik bagi mata dan leher.", hskLevel = 5)
                    ),
                    exercises = bab126Stage1Part1Exercises,
                    exercisesPart1 = bab126Stage1Part1Exercises,
                    exercisesPart2 = bab126Stage1Part2Exercises
                ),
                Lesson(
                    id = "u126_l2",
                    title = "Lembaga Riset, Robot Medis, Otot & Konstruksi",
                    subtitle = "Kosakata 机构, 机器人, 肌肉, dan 建造",
                    grammarNote = "Sains & fisik: 机构 (jīgòu - lembaga), 机器人 (jīqìrén - robot), 肌肉 (jīròu - otot), 建造 (jiànzào - membangun).",
                    newWords = listOf(
                        Word("w126_5", "机构", "jīgòu", "Lembaga / institusi", "Kata Benda", "这家医学研究机构每年发布多项健康报告。", "Zhè jiā yīxué yánjiū jīgòu měinián fābù duō xiàng jiànkāng bàogào.", "Lembaga riset medis ini setiap tahun menerbitkan berbagai laporan kesehatan.", hskLevel = 5),
                        Word("w126_6", "机器人", "jīqìrén", "Robot", "Kata Benda", "现代医疗机器人可以协助医生完成精细手术。", "Xiàndài yīliáo jīqìrén kěyǐ xiézhù yīshēng wánchéng jīngxì shǒushù.", "Robot medis modern dapat membantu dokter menyelesaikan operasi presisi tinggi.", hskLevel = 5),
                        Word("w126_7", "肌肉", "jīròu", "Otot", "Kata Benda", "剧烈运动之后适当拉伸可以缓解肌肉酸痛。", "Jùliè yùndòng zhīhòu shìdàng lāshēn kěyǐ huǎnjiě jīròu suāntòng.", "Setelah olahraga berat, peregangan secukupnya dapat meredakan nyeri otot.", hskLevel = 5),
                        Word("w126_8", "建造", "jiànzào", "Membangun", "Kata Kerja", "工程师们历时三年在江面上建造了这座大桥。", "Gōngchéngshī men lìshí sān nián zài jiāngmiàn shang jiànzào le zhè zuò dàqiáo.", "Para insinyur memerlukan waktu tiga tahun untuk membangun jembatan besar di atas sungai ini.", hskLevel = 5)
                    ),
                    exercises = bab126Stage2Part1Exercises,
                    exercisesPart1 = bab126Stage2Part1Exercises,
                    exercisesPart2 = bab126Stage2Part2Exercises
                ),
                Lesson(
                    id = "u126_l3",
                    title = "Ruang Dalam, Perjalanan, Umat Manusia & Tubuh",
                    subtitle = "Kosakata 里头, 前往, 人类, dan 人体",
                    grammarNote = "Arah & kemanusiaan: 里头 (lǐtou - di dalam), 前往 (qiánwǎng - menuju ke), 人类 (rénlèi - umat manusia), 人体 (réntǐ - tubuh manusia).",
                    newWords = listOf(
                        Word("w126_9", "里头", "lǐtou", "Di dalam", "Kata Benda", "书桌抽屉里头整齐放着我的体检报告。", "Shūzhuō chōuti lǐtou zhěngqí fàngzhe wǒ de tǐjiǎn bàogào.", "Di dalam laci meja belajar tersimpan rapi laporan pemeriksaan kesehatan saya.", hskLevel = 5),
                        Word("w126_10", "前往", "qiánwǎng", "Menuju ke", "Kata Kerja", "专家团队明早将乘高铁前往上海参加峰会。", "Zhuānjiā tuánduì míngzǎo jiāng chéng gāotiě qiánwǎng Shànghǎi cānjiā fēnghuì.", "Tim pakar besok pagi akan naik kereta cepat menuju Shanghai menghadiri konferensi puncak.", hskLevel = 5),
                        Word("w126_11", "人类", "rénlèi", "Umat manusia", "Kata Benda", "保护地球生态环境是全人类共同的责任。", "Bǎohù dìqiú shēngtài huánjìng shì quán rénlèi gòngtóng de zérèn.", "Melindungi lingkungan ekologis bumi adalah tanggung jawab bersama seluruh umat manusia.", hskLevel = 5),
                        Word("w126_12", "人体", "réntǐ", "Tubuh manusia", "Kata Benda", "水分约占成年人体体重的百分之六十以上。", "Shuǐfèn yuē zhàn chéngnián réntǐ tǐzhòng de bǎifēnzhīliùshí yǐshàng.", "Air mencakup lebih dari enam puluh persen berat tubuh manusia dewasa.", hskLevel = 5)
                    ),
                    exercises = bab126Stage3Part1Exercises,
                    exercisesPart1 = bab126Stage3Part1Exercises,
                    exercisesPart2 = bab126Stage3Part2Exercises
                ),
                Lesson(
                    id = "u126_l4",
                    title = "Sikap Polos, Batu Alam, Jari Tangan & Akhiran Benda",
                    subtitle = "Kosakata 傻, 石头, 手指, dan 头",
                    grammarNote = "Benda & jari: 傻 (shǎ - polos/konyol), 石头 (shítou - batu), 手指 (shǒuzhǐ - jari tangan), 头 (tou - akhiran benda nada ringan).",
                    newWords = listOf(
                        Word("w126_13", "傻", "shǎ", "Polos / konyol", "Kata Sifat", "别站在雨里傻等了快进屋喝杯热茶吧。", "Bié zhànzài yǔ lǐ shǎ děng le kuài jìn wū hē bēi rèchá ba.", "Jangan berdiri menunggu konyol di tengah hujan, cepat masuk rumah minum teh hangat!", hskLevel = 5),
                        Word("w126_14", "石头", "shítou", "Batu", "Kata Benda", "小溪边的石头被流水冲刷得又圆又光滑。", "Xiǎoxī biān de shítou bèi liúshuǐ chōngshuā de yòu yuán yòu guānghuá.", "Batu-batu di tepi sungai kecil terkikis aliran air hingga bulat dan halus.", hskLevel = 5),
                        Word("w126_15", "手指", "shǒuzhǐ", "Jari tangan", "Kata Benda", "弹钢琴需要十根手指保持高度灵活与协调。", "Tán gāngqín xūyào shí gēn shǒuzhǐ bǎochí gāodù línghuó yǔ xiétiáo.", "Bermain piano membutuhkan sepuluh jari tangan yang sangat lentur dan terkoordinasi.", hskLevel = 5),
                        Word("w126_16", "头", "tou", "Akhiran benda", "Akhiran", "这张实木餐桌是用坚固耐用的木头做的。", "Zhè zhāng shímù cānzhuō shì yòng jiāngù nàiyòng de mùtou zuò de.", "Meja makan kayu solid ini dibuat dari bahan kayu yang kokoh dan tahan lama.", hskLevel = 5)
                    ),
                    exercises = bab126Stage4Part1Exercises,
                    exercisesPart1 = bab126Stage4Part1Exercises,
                    exercisesPart2 = bab126Stage4Part2Exercises
                ),
                Lesson(
                    id = "u126_l5",
                    title = "Pulang Pergi, Kesehatan Lambung, Gigi & Pinggang",
                    subtitle = "Kosakata 往返, 胃, 牙齿, dan 腰",
                    grammarNote = "Perawatan organ: 往返 (wǎngfǎn - pulang pergi), 胃 (wèi - lambung), 牙齿 (yáchǐ - gigi), 腰 (yāo - pinggang).",
                    newWords = listOf(
                        Word("w126_17", "往返", "wǎngfǎn", "Pulang pergi", "Kata Kerja", "提前预订往返机票通常比单程划算得多。", "Tíqián yùdìng wǎngfǎn jīpiào tōngcháng bǐ dānchéng huásuàn de duō.", "Memesan tiket pesawat pulang pergi lebih awal biasanya jauh lebih hemat daripada sekali jalan.", hskLevel = 5),
                        Word("w126_18", "胃", "wèi", "Lambung", "Kata Benda", "按时吃早餐少吃生冷食物能很好地保护胃。", "Ànshí chī zǎocān shǎo chī shēnglěng shíwù néng hěn hǎo de bǎohù wèi.", "Sarapan tepat waktu dan mengurangi makanan dingin sangat baik untuk melindungi lambung.", hskLevel = 5),
                        Word("w126_19", "牙齿", "yáchǐ", "Gigi", "Kata Benda", "早晚认真刷牙并定期检查才能拥有健康的牙齿。", "Zǎowǎn rènzhēn shuāyá bìng dìngqī jiǎnchá cáinéng yōngyǒu jiànkāng de yáchǐ.", "Rajin menyikat gigi pagi malam dan periksa rutin barulah bisa memiliki gigi yang sehat.", hskLevel = 5),
                        Word("w126_20", "腰", "yāo", "Pinggang", "Kata Benda", "保持端正坐姿每小时起身活动能保护好腰。", "Bǎochí duānzhèng zuòzī měi xiǎoshí qǐshēn huódòng néng bǎohù hǎo yāo.", "Menjaga posisi duduk tegak dan berdiri bergerak tiap jam dapat melindungi pinggang dengan baik.", hskLevel = 5)
                    ),
                    exercises = bab126Stage5Part1Exercises,
                    exercisesPart1 = bab126Stage5Part1Exercises,
                    exercisesPart2 = bab126Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_127",
            unitNumber = 127,
            title = "Gerak Fisik, Postur & Aksi Tubuh",
            subtitle = "Aksi tubuh, atletik lompat tinggi & jauh, postur olahraga, fotografi, dan sikap proaktif",
            bannerTitle = "Gerak Fisik & Postur",
            emoji = "",
            level = "Level 127 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u127_n1", "Sisihkan, Dorong, Menyentuh & Lambai", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u127_l1"),
                PathNode("u127_n2", "Sentuh, Potret, Bertemu & Berebut", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u127_l2"),
                PathNode("u127_n3", "Komunitas, Jatuh, Anjurkan & Lompat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u127_l3"),
                PathNode("u127_n4", "Lompat Jauh, Bungkuk, Geleng & Geser", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u127_l4"),
                PathNode("u127_n5", "Bergerak, Proaktif, Tangkap & Postur", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u127_l5"),
                PathNode("u127_n6", "Kuis Cerita Bab 127", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u127_l1"),
                PathNode("u127_n7", "Review & Checkpoint Bab 127", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u127_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u127_l1",
                    title = "Menyisihkan Waktu, Dorongan, Haru & Lambaian",
                    subtitle = "Kosakata 抽, 促使, 动人, dan 挥",
                    grammarNote = "Dinamika aksi: 抽 (chōu - menarik/menyisihkan), 促使 (cùshǐ - mendorong/memicu), 动人 (dòngrén - menyentuh hati), 挥 (huī - melambaikan).",
                    newWords = listOf(
                        Word("w127_1", "抽", "chōu", "Menarik / menyisihkan", "Kata Kerja", "工作再忙我每天也会抽半小时锻炼身体。", "Gōngzuò zài máng wǒ měitiān yě huì chōu bàn xiǎoshí duànliàn shēntǐ.", "Sesibuk apa pun kerja, setiap hari saya tetap menyisihkan setengah jam untuk berolahraga.", hskLevel = 5),
                        Word("w127_2", "促使", "cùshǐ", "Mendorong / memicu", "Kata Kerja", "良性的团队竞争促使每位队员不断突破自我。", "Liángxìng de tuánduì jìngzhēng cùshǐ měi wèi duìyuán búduàn tūpò zìwǒ.", "Persaingan tim yang sehat mendorong setiap anggota terus melampaui batas diri.", hskLevel = 5),
                        Word("w127_3", "动人", "dòngrén", "Menyentuh hati", "Kata Sifat", "运动场上队员们互相扶持的画面十分动人。", "Yùndòngchǎng shang duìyuán men hùxiāng fúchí de huàmiàn shífēn dòngrén.", "Pemandangan para anggota tim saling menopang di lapangan olahraga sungguh menyentuh hati.", hskLevel = 5),
                        Word("w127_4", "挥", "huī", "Melambaikan", "Kata Kerja", "冲过终点线那一刻她激动地向观众挥手致意。", "Chōngguò zhōngdiǎnxiàn nà yí kè tā jīdòng de xiàng guānzhòng huī shǒu zhìyì.", "Saat melintasi garis finis, ia dengan penuh haru melambaikan tangan menyapa penonton.", hskLevel = 5)
                    ),
                    exercises = bab127Stage1Part1Exercises,
                    exercisesPart1 = bab127Stage1Part1Exercises,
                    exercisesPart2 = bab127Stage1Part2Exercises
                ),
                Lesson(
                    id = "u127_l2",
                    title = "Sentuhan, Fotografi, Pertemuan & Perebutan Bola",
                    subtitle = "Kosakata 摸, 拍摄, 碰, dan 抢",
                    grammarNote = "Kontak & aksi cepat: 摸 (mō - menyentuh), 拍摄 (pāishè - memotret/merekam), 碰 (pèng - bersenggolan/bertemu), 抢 (qiǎng - berebut).",
                    newWords = listOf(
                        Word("w127_5", "摸", "mō", "Menyentuh / meraba", "Kata Kerja", "参观博物馆时请文明观展不要用手摸文物。", "Cānguān bówùguǎn shí qǐng wénmíng guānzhǎn búyào yòng shǒu mō wénwù.", "Saat mengunjungi museum, harap menikmati pameran dengan tertib dan jangan menyentuh artefak.", hskLevel = 5),
                        Word("w127_6", "拍摄", "pāishè", "Memotret / merekam", "Kata Kerja", "摄影师抓准瞬间拍摄下了运动员腾空的英姿。", "Shèyǐngshī zhuāzhǔn shùnjiān pāishè xià le yùndòngyuán téngkōng de yīngzī.", "Fotografer menangkap momen tepat untuk memotret gaya atlet yang melompat di udara.", hskLevel = 5),
                        Word("w127_7", "碰", "pèng", "Bersenggolan / bertemu", "Kata Kerja", "水壶刚烧开很烫小心不要碰到壶身。", "Shuǐhú gāng shāokāi hěn tàng xiǎoxīn búyào pèng dào húshēn.", "Teko air baru mendidih sangat panas, hati-hati jangan menyentuh badan teko.", hskLevel = 5),
                        Word("w127_8", "抢", "qiǎng", "Berebut", "Kata Kerja", "篮球场上双方队员积极拼抢每一个篮板球。", "Lánqiúchǎng shang shuāngfāng duìyuán jījí pīn qiǎng měi yígè lánbǎnqiú.", "Di lapangan basket, pemain kedua tim bersemangat berebut setiap bola pantul.", hskLevel = 5)
                    ),
                    exercises = bab127Stage2Part1Exercises,
                    exercisesPart1 = bab127Stage2Part1Exercises,
                    exercisesPart2 = bab127Stage2Part2Exercises
                ),
                Lesson(
                    id = "u127_l3",
                    title = "Komunitas Olahraga, Keselamatan, Anjuran & Lompat Tinggi",
                    subtitle = "Kosakata 群体, 摔, 提倡, dan 跳高",
                    grammarNote = "Atletik & komunitas: 群体 (qúntǐ - kelompok/komunitas), 摔 (shuāi - terjatuh), 提倡 (tíchàng - menganjurkan), 跳高 (tiàogāo - lompat tinggi).",
                    newWords = listOf(
                        Word("w127_9", "群体", "qúntǐ", "Kelompok / komunitas", "Kata Benda", "这项全民健身活动吸引了不同年龄群体参与。", "Zhè xiàng quánmín jiànshēn huódòng xīyǐn le bùtóng niánlíng qúntǐ cānyù.", "Kegiatan kebugaran masyarakat ini menarik partisipasi berbagai kelompok usia.", hskLevel = 5),
                        Word("w127_10", "摔", "shuāi", "Terjatuh", "Kata Kerja", "雨后路面湿滑骑自行车拐弯时小心别摔倒。", "Yǔhòu lùmiàn shīhuá qí zìxíngchē guǎiwān shí xiǎoxīn bié shuāi dǎo.", "Jalanan licin setelah hujan, saat berbelok naik sepeda hati-hati jangan sampai terjatuh.", hskLevel = 5),
                        Word("w127_11", "提倡", "tíchàng", "Menganjurkan", "Kata Kerja", "社会积极提倡绿色出行和每天坚持体育锻炼。", "Shèhuì jījí tíchàng lǜsè chūxíng hé měitiān jiānchí tǐyù duànliàn.", "Masyarakat aktif menganjurkan perjalanan ramah lingkungan dan rutin berolahraga setiap hari.", hskLevel = 5),
                        Word("w127_12", "跳高", "tiàogāo", "Lompat tinggi", "Kata Kerja", "在校运会跳高决赛中他轻盈地跃过了新高度。", "Zài xiào yùnhuì tiàogāo juésài zhōng tā qīngyíng de yuèguò le xīn gāodù.", "Pada final lompat tinggi pekan olahraga sekolah, ia melompati ketinggian baru dengan lincah.", hskLevel = 5)
                    ),
                    exercises = bab127Stage3Part1Exercises,
                    exercisesPart1 = bab127Stage3Part1Exercises,
                    exercisesPart2 = bab127Stage3Part2Exercises
                ),
                Lesson(
                    id = "u127_l4",
                    title = "Lompat Jauh, Membungkuk, Menggeleng & Menggeser",
                    subtitle = "Kosakata 跳远, 弯, 摇, dan 移",
                    grammarNote = "Gerak & arah: 跳远 (tiàoyuǎn - lompat jauh), 弯 (wān - membungkuk/tikungan), 摇 (yáo - menggeleng/menggoyang), 移 (yí - memindahkan).",
                    newWords = listOf(
                        Word("w127_13", "跳远", "tiàoyuǎn", "Lompat jauh", "Kata Kerja", "体育课上老师示范了助跑起跳的跳远技巧。", "Tǐyùkè shang lǎoshī shìfàn le zhùpǎo qǐtiào de tiàoyuǎn jìqiǎo.", "Di kelas olahraga, guru mencontohkan teknik awalan lari dan tolakan lompat jauh.", hskLevel = 5),
                        Word("w127_14", "弯", "wān", "Membungkuk / tikungan", "Kata Sifat", "前方山路有一个急弯请提前减速鸣笛。", "Qiánfāng shānlù yǒu yí gè jí wān qǐng tíqián jiǎnsù míngdí.", "Di depan jalan gunung ada tikungan tajam, harap kurangi kecepatan lebih awal.", hskLevel = 5),
                        Word("w127_15", "摇", "yáo", "Menggeleng / menggoyang", "Kata Kerja", "微风吹过湖边的柳枝轻轻摇摆起来。", "Wēifēng chuīguò húbiān de liǔzhī qīngqīng yáo bǎi qǐlái.", "Angin sepoi bertiup, ranting pohon willow di tepi danau bergoyang pelan.", hskLevel = 5),
                        Word("w127_16", "移", "yí", "Memindahkan", "Kata Kerja", "请帮忙把这张桌子往窗边移一下吧。", "Qǐng bāngmáng bǎ zhè zhāng zhuōzi wǎng chuāngbiān yí yíxià ba.", "Tolong bantu geser meja ini sedikit ke arah dekat jendela.", hskLevel = 5)
                    ),
                    exercises = bab127Stage4Part1Exercises,
                    exercisesPart1 = bab127Stage4Part1Exercises,
                    exercisesPart2 = bab127Stage4Part2Exercises
                ),
                Lesson(
                    id = "u127_l5",
                    title = "Pergerakan, Sikap Proaktif, Pegangan Erat & Postur",
                    subtitle = "Kosakata 移动, 主动, 抓, dan 姿势",
                    grammarNote = "Postur & inisiatif: 移动 (yídòng - bergerak/berpindah), 主动 (zhǔdòng - proaktif), 抓 (zhuā - menangkap/pegang erat), 姿势 (zīshì - postur).",
                    newWords = listOf(
                        Word("w127_17", "移动", "yídòng", "Bergerak / berpindah", "Kata Kerja", "蓝天上的白云正随着微风缓慢地向东移动。", "Lántiān shang de báiyún zhèng suízhe wēifēng huǎnmàn de xiàng dōng yídòng.", "Awan putih di langit biru sedang bergerak perlahan ke timur mengikuti angin sepoi.", hskLevel = 5),
                        Word("w127_18", "主动", "zhǔdòng", "Proaktif / berinisiatif", "Kata Sifat", "新同事非常热情总是主动承担团队里的任务。", "Xīn tóngshì fēicháng rèqíng zǒngshì zhǔdòng chéngdān tuánduì lǐ de rènwu.", "Rekan kerja baru sangat antusias, selalu berinisiatif mengambil tugas dalam tim.", hskLevel = 5),
                        Word("w127_19", "抓", "zhuā", "Menangkap / memegang erat", "Kata Kerja", "坐公交车站立时请一定抓紧头顶的扶手。", "Zuò gōngjiāochē zhànlì shí qǐng yídìng zhuā jǐn tóudǐng de fúshǒu.", "Saat berdiri di dalam bus umum, harap pegang erat pegangan di atas kepala.", hskLevel = 5),
                        Word("w127_20", "姿势", "zīshì", "Postur / sikap tubuh", "Kata Benda", "正确的跑步姿势既能提升速度又能保护膝盖。", "Zhèngquè de pǎobù zīshì jì néng tíshēng sùdù yòu néng bǎohù xīgài.", "Postur berlari yang benar dapat meningkatkan kecepatan sekaligus melindungi lutut.", hskLevel = 5)
                    ),
                    exercises = bab127Stage5Part1Exercises,
                    exercisesPart1 = bab127Stage5Part1Exercises,
                    exercisesPart2 = bab127Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_128",
            unitNumber = 128,
            title = "Gejala Penyakit, Nyeri & Kondisi Fisik",
            subtitle = "Kondisi penyakit, reaksi fisik, nyeri, kebiasaan buruk, pencegahan, dan pemulihan",
            bannerTitle = "Gejala & Kondisi Fisik",
            emoji = "",
            level = "Level 128 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u128_n1", "Kondisi Penyakit, Malang & Tak Sesuai", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u128_l1"),
                PathNode("u128_n2", "Buruk, Kurang, Tak Pernah & Ringan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u128_l2"),
                PathNode("u128_n3", "Sebaliknya, Reaksi & Penyakit", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u128_l3"),
                PathNode("u128_n4", "Kolektif, Gangguan, Bakar & Lemah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u128_l4"),
                PathNode("u128_n5", "Berat Hati, Secukupnya, Nyeri & Langgar", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u128_l5"),
                PathNode("u128_n6", "Kuis Cerita Bab 128", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u128_l1"),
                PathNode("u128_n7", "Review & Checkpoint Bab 128", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u128_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u128_l1",
                    title = "Kondisi Penyakit, Musibah, Ekstrem & Ketidaksesuaian",
                    subtitle = "Kosakata 病情, 不幸, 不得了, dan 不符",
                    grammarNote = "Evaluasi gejala: 病情 (bìngqíng - kondisi penyakit), 不幸 (búxìng - malang), 不得了 (bùdéliǎo - parah/luar biasa), 不符 (bùfú - tidak sesuai).",
                    newWords = listOf(
                        Word("w128_1", "病情", "bìngqíng", "Kondisi penyakit", "Kata Benda", "经过医生细心调理爷爷的病情已经明显好转。", "Jīngguò yīshēng xìxīn tiáolǐ yéye de bìngqíng yǐjīng míngxiǎn hǎozhuǎn.", "Setelah perawatan teliti dari dokter, kondisi penyakit kakek sudah jelas membaik.", hskLevel = 5),
                        Word("w128_2", "不幸", "búxìng", "Malang / musibah", "Kata Sifat", "他昨天下雨路滑不幸扭伤了脚踝。", "Tā zuótiān xiàyǔ lùhuá búxìng niǔshāng le jiǎohuái.", "Kemarin saat hujan dan jalan licin, malangnya ia terkilir di pergelangan kaki.", hskLevel = 5),
                        Word("w128_3", "不得了", "bùdéliǎo", "Parah / luar biasa", "Kata Sifat", "听到体检指标全部正常她高兴得不得了。", "Tīngdào tǐjiǎn zhǐbiāo quánbù zhèngcháng tā gāoxìng de bùdéliǎo.", "Mendengar seluruh hasil pemeriksaan kesehatannya normal, ia senang luar biasa.", hskLevel = 5),
                        Word("w128_4", "不符", "bùfú", "Tidak sesuai", "Kata Kerja", "这份药品说明书的内容与实际包装不符。", "Zhè fèn yàopǐn shuōmíngshū de nèiróng yǔ shíjì bāozhuāng bùfú.", "Isi petunjuk obat ini tidak sesuai dengan kemasan aslinya.", hskLevel = 5)
                    ),
                    exercises = bab128Stage1Part1Exercises,
                    exercisesPart1 = bab128Stage1Part1Exercises,
                    exercisesPart2 = bab128Stage1Part2Exercises
                ),
                Lesson(
                    id = "u128_l2",
                    title = "Kebiasaan Buruk, Kekurangan, Disiplin & Rasa Ringan",
                    subtitle = "Kosakata 不良, 不足, 从不, dan 淡",
                    grammarNote = "Gaya hidup sehat: 不良 (bùliáng - buruk), 不足 (bùzú - kurang), 从不 (cóng bù - tidak pernah), 淡 (dàn - hambar/ringan).",
                    newWords = listOf(
                        Word("w128_5", "不良", "bùliáng", "Buruk / tidak baik", "Kata Sifat", "熬夜和久坐等不良习惯会慢慢损害健康。", "Áoyè hé jiǔzuò děng bùliáng xíguàn huì mànmàn sǔnhài jiànkāng.", "Kebiasaan buruk seperti begadang dan duduk terlalu lama perlahan merusak kesehatan.", hskLevel = 5),
                        Word("w128_6", "不足", "bùzú", "Kurang / kekurangan", "Kata Kerja", "长期睡眠不足会导致白天注意力难以集中。", "Chángqī shuìmián bùzú huì dǎozhì báitiān zhùyìlì nányǐ jízhōng.", "Kurang tidur dalam jangka panjang menyebabkan konsentrasi sulit fokus di siang hari.", hskLevel = 5),
                        Word("w128_7", "从不", "cóng bù", "Tidak pernah", "Kata Keterangan", "爷爷非常注重养生从不抽烟也从不熬夜。", "Yéye fēicháng zhùzhòng yǎngshēng cóngbù chōuyān yě cóngbù áoyè.", "Kakek sangat menjaga kesehatan, tidak pernah merokok dan tidak pernah begadang.", hskLevel = 5),
                        Word("w128_8", "淡", "dàn", "Hambar / ringan", "Kata Sifat", "医生建议康复期间饮食尽量做得淡一点。", "Yīshēng jiànyì kāngfù qījiān yǐnshí jǐnliàng zuò de dàn yìdiǎn.", "Dokter menyarankan selama masa pemulihan masakan usahakan dibuat sedikit lebih ringan.", hskLevel = 5)
                    ),
                    exercises = bab128Stage2Part1Exercises,
                    exercisesPart1 = bab128Stage2Part1Exercises,
                    exercisesPart2 = bab128Stage2Part2Exercises
                ),
                Lesson(
                    id = "u128_l3",
                    title = "Kebalikan, Justru Sebaliknya, Reaksi & Penyakit",
                    subtitle = "Kosakata 反, 反而, 反应, dan 疾病",
                    grammarNote = "Respons tubuh: 反 (fǎn - berlawanan/terbalik), 反而 (fǎn'ér - justru sebaliknya), 反应 (fǎnyìng - reaksi), 疾病 (jíbìng - penyakit).",
                    newWords = listOf(
                        Word("w128_9", "反", "fǎn", "Sebaliknya / berlawanan", "Kata Sifat", "你的运动外套穿反了标签露在外面呢。", "Nǐ de yùndòng wàitào chuān fǎn le biāoqiān lù zài wàimiàn ne.", "Jaket olahragamu terpakai terbalik, labelnya terlihat di bagian luar.", hskLevel = 5),
                        Word("w128_10", "反而", "fǎn'ér", "Justru sebaliknya", "Kata Keterangan", "生病期间过度焦虑不仅无益反而会影响康复。", "Shēngbìng qījiān guòdù jiāolǜ bùjǐn wúyì fǎn'ér huì yǐngxiǎng kāngfù.", "Cemas berlebihan saat sakit tidak hanya sia-sia, justru sebaliknya menghambat pemulihan.", hskLevel = 5),
                        Word("w128_11", "反应", "fǎnyìng", "Reaksi / respons", "Kata Benda", "保持规律运动能让大脑思维更敏捷反应更快。", "Bǎochí guīlǜ yùndòng néng ràng dànǎo sīwéi gèng mǐnjié fǎnyìng gèng kuài.", "Menjaga olahraga teratur membuat pikiran lebih tajam dan reaksi tubuh lebih cepat.", hskLevel = 5),
                        Word("w128_12", "疾病", "jíbìng", "Penyakit", "Kata Benda", "定期体检可以帮助我们尽早发现并预防疾病。", "Dìngqī tǐjiǎn kěyǐ bāngzhù wǒmen jìnzǎo fāxiàn bìng yùfáng jíbìng.", "Pemeriksaan kesehatan rutin membantu kita mendeteksi dini dan mencegah penyakit.", hskLevel = 5)
                    ),
                    exercises = bab128Stage3Part1Exercises,
                    exercisesPart1 = bab128Stage3Part1Exercises,
                    exercisesPart2 = bab128Stage3Part2Exercises
                ),
                Lesson(
                    id = "u128_l4",
                    title = "Pemeriksaan Kolektif, Gangguan, Pembakaran Kalori & Lemah",
                    subtitle = "Kosakata 集体, 毛病, 燃烧, dan 弱",
                    grammarNote = "Kondisi fisik: 集体 (jítǐ - kolektif), 毛病 (máobìng - gangguan/kebiasaan buruk), 燃烧 (ránshāo - membakar), 弱 (ruò - lemah).",
                    newWords = listOf(
                        Word("w128_13", "集体", "jítǐ", "Kolektif / bersama", "Kata Benda", "公司每年春天都会组织员工进行集体体检。", "Gōngsī měinián chūntiān dōu huì zǔzhī yuángōng jìnxíng jítǐ tǐjiǎn.", "Setiap musim semi perusahaan mengorganisasi seluruh karyawan menjalani pemeriksaan kesehatan bersama.", hskLevel = 5),
                        Word("w128_14", "毛病", "máobìng", "Gangguan / kebiasaan buruk", "Kata Benda", "他下定决心改掉晚睡晚起的坏毛病。", "Tā xiàdìng juéxīn gǎidiào wǎnshuì wǎnqǐ de huài máobìng.", "Ia bertekad kuat menghilangkan kebiasaan buruk tidur larut dan bangun kesiangan.", hskLevel = 5),
                        Word("w128_15", "燃烧", "ránshāo", "Terbakar / membakar", "Kata Kerja", "坚持有氧运动可以帮助身体高效燃烧多余脂肪。", "Jiānchí yǒuyǎng yùndòng kěyǐ bāngzhù shēntǐ gāoxiào ránshāo duōyú zhīfáng.", "Tekun berolahraga aerobik membantu tubuh membakar lemak berlebih secara efektif.", hskLevel = 5),
                        Word("w128_16", "弱", "ruò", "Lemah", "Kata Sifat", "大病初愈后身体还比较弱切忌立刻剧烈运动。", "Dàbìng chūyù hòu shēntǐ hái bǐjiào ruò qièjì lìkè jùliè yùndòng.", "Setelah baru sembuh dari sakit berat tubuh masih agak lemah, hindari langsung olahraga berat.", hskLevel = 5)
                    ),
                    exercises = bab128Stage4Part1Exercises,
                    exercisesPart1 = bab128Stage4Part1Exercises,
                    exercisesPart2 = bab128Stage4Part2Exercises
                ),
                Lesson(
                    id = "u128_l5",
                    title = "Berat Hati, Keseimbangan, Rasa Nyeri & Kepatuhan",
                    subtitle = "Kosakata 舍不得, 适当, 疼痛, dan 违反",
                    grammarNote = "Pemulihan & etika: 舍不得 (shěbude - tidak tega/berat hati), 适当 (shìdàng - secukupnya), 疼痛 (téngtòng - rasa nyeri), 违反 (wéifǎn - melanggar).",
                    newWords = listOf(
                        Word("w128_17", "舍不得", "shěbude", "Tidak tega / berat hati", "Kata Kerja", "即将离开朝夕相处的老师和同学我真舍不得。", "Jíjiāng líkāi zhāoxīxiāngchǔ de lǎoshī hé tóngxué wǒ zhēn shěbude.", "Sebentar lagi berpisah dengan guru dan teman sekelas yang selalu bersama, saya sungguh berat hati.", hskLevel = 5),
                        Word("w128_18", "适当", "shìdàng", "Secukupnya / tepat", "Kata Sifat", "学习之余适当休息与放松能让效率更高。", "Xuéxí zhīyú shìdàng xiūxi yǔ fàngsōng néng ràng xiàolǜ gènggāo.", "Di sela belajar, istirahat dan rileks secukupnya membuat efisiensi semakin tinggi.", hskLevel = 5),
                        Word("w128_19", "疼痛", "téngtòng", "Rasa nyeri / sakit", "Kata Sifat", "如果关节持续疼痛一定要及时去医院检查。", "Rúguǒ guānjié chíxù téngtòng yídìng yào jíshí qù yīyuàn jiǎnchá.", "Jika sendi terasa nyeri terus-menerus, wajib segera pergi ke rumah sakit untuk diperiksa.", hskLevel = 5),
                        Word("w128_20", "违反", "wéifǎn", "Melanggar", "Kata Kerja", "在医院走廊大声喧哗违反了公共场所规定。", "Zài yīyuàn zǒuláng dàshēng xuānhuá wéifǎn le gōnggòng chǎngsuǒ guīdìng.", "Berbicara keras di koridor rumah sakit melanggar peraturan tempat umum.", hskLevel = 5)
                    ),
                    exercises = bab128Stage5Part1Exercises,
                    exercisesPart1 = bab128Stage5Part1Exercises,
                    exercisesPart2 = bab128Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_129",
            unitNumber = 129,
            title = "Medis, Rumah Sakit, Obat & Pemulihan",
            subtitle = "Poliklinik, operasi medis, prosedur rumah sakit, obat-obatan, ilmu kedokteran, diagnosis, dan pengobatan",
            bannerTitle = "Medis & Pemulihan",
            emoji = "",
            level = "Level 129 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u129_n1", "Patah, Bekas, Mengandung & Poliklinik", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u129_l1"),
                PathNode("u129_n2", "Lembap, Metode, Operasi & Sarung Tangan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u129_l2"),
                PathNode("u129_n3", "Prosedur, Ancaman, Jabat Tangan & Atlet", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u129_l3"),
                PathNode("u129_n4", "Farmasi, Obat, Layanan & Kedokteran", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u129_l4"),
                PathNode("u129_n5", "Pamerkan, Diagnosis & Pengobatan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u129_l5"),
                PathNode("u129_n6", "Kuis Cerita Bab 129", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u129_l1"),
                PathNode("u129_n7", "Review & Checkpoint Bab 129", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u129_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u129_l1",
                    title = "Cedera, Barang Bekas, Kandungan & Rawat Jalan",
                    subtitle = "Kosakata 断, 二手, 含有, dan 门诊",
                    grammarNote = "Layanan klinik: 断 (duàn - patah/terputus), 二手 (èrshǒu - bekas/pasif), 含有 (hányǒu - mengandung), 门诊 (ménzhěn - poliklinik rawat jalan).",
                    newWords = listOf(
                        Word("w129_1", "断", "duàn", "Patah / terputus", "Kata Kerja", "这根绳子承重太大突然从中间断了。", "Zhè gēn shéngzi chéngzhòng tài dà tūrán cóng zhōngjiān duàn le.", "Tali ini menahan beban terlalu berat sehingga tiba-tiba putus di bagian tengah.", hskLevel = 5),
                        Word("w129_2", "二手", "èrshǒu", "Bekas / tangan kedua", "Kata Sifat", "环保理念下越来越多学生愿意购买二手教材。", "Huánbǎo lǐniàn xià yuèláiyuè duō xuésheng yuànyì gòumǎi èrshǒu jiàocái.", "Dengan semangat ramah lingkungan, makin banyak siswa bersedia membeli buku ajar bekas.", hskLevel = 5),
                        Word("w129_3", "含有", "hányǒu", "Mengandung", "Kata Kerja", "这种天然饮品含有丰富的矿物质与维生素。", "Zhè zhǒng tiānrán yǐnpǐn hányǒu fēngfù de kuàngwùzhì yǔ wéishēngsù.", "Minuman alami ini mengandung mineral dan vitamin yang sangat kaya.", hskLevel = 5),
                        Word("w129_4", "门诊", "ménzhěn", "Poliklinik rawat jalan", "Kata Benda", "市民现在可以提前在手机上预约医院门诊号。", "Shìmín xiànzài kěyǐ tíqián zài shǒujī shang yùyuē yīyuàn ménzhěn hào.", "Warga kini dapat memesan nomor antrean poliklinik rawat jalan lebih awal lewat ponsel.", hskLevel = 5)
                    ),
                    exercises = bab129Stage1Part1Exercises,
                    exercisesPart1 = bab129Stage1Part1Exercises,
                    exercisesPart2 = bab129Stage1Part2Exercises
                ),
                Lesson(
                    id = "u129_l2",
                    title = "Kelembapan, Metode Medis, Operasi & Sarung Tangan",
                    subtitle = "Kosakata 湿, 手段, 手术, dan 手套",
                    grammarNote = "Tindakan klinis: 湿 (shī - lembap/basah), 手段 (shǒuduàn - cara/metode), 手术 (shǒushù - operasi medis), 手套 (shǒutào - sarung tangan).",
                    newWords = listOf(
                        Word("w129_5", "湿", "shī", "Lembap / basah", "Kata Sifat", "刚洗完头发要及时吹干湿头发睡觉容易着凉。", "Gāng xǐwán tóufa yào jíshí chuīgān shī tóufa shuìjiào róngyì zháoliáng.", "Usai keramas segera keringkan rambut, tidur dengan rambut basah mudah masuk angin.", hskLevel = 5),
                        Word("w129_6", "手段", "shǒuduàn", "Cara / metode", "Kata Benda", "现代影像检查已成为临床诊断的重要手段。", "Xiàndài yǐngxiàng jiǎnchá yǐ chéngwéi línchuáng zhěnduàn de zhòngyào shǒuduàn.", "Pemeriksaan pencitraan modern telah menjadi metode penting dalam diagnosis klinis.", hskLevel = 5),
                        Word("w129_7", "手术", "shǒushù", "Operasi medis", "Kata Benda", "手术非常成功医生说休养两周就能康复。", "Shǒushù fēicháng chénggōng yīshēng shuō xiūyǎng liǎng zhōu jiù néng kāngfù.", "Operasinya sangat berhasil, dokter berkata istirahat dua minggu sudah bisa pulih.", hskLevel = 5),
                        Word("w129_8", "手套", "shǒutào", "Sarung tangan", "Kata Benda", "医生在做检查前会先戴上干净的医用手套。", "Yīshēng zài zuò jiǎnchá qián huì xiān dài shang gānjìng de yīyòng shǒutào.", "Sebelum memeriksa pasien, dokter mengenakan sarung tangan medis yang bersih terlebih dahulu.", hskLevel = 5)
                    ),
                    exercises = bab129Stage2Part1Exercises,
                    exercisesPart1 = bab129Stage2Part1Exercises,
                    exercisesPart2 = bab129Stage2Part2Exercises
                ),
                Lesson(
                    id = "u129_l3",
                    title = "Prosedur Medis, Risiko, Jabat Tangan & Atlet",
                    subtitle = "Kosakata 手续, 威胁, 握手, dan 选手",
                    grammarNote = "Administrasi & sportivitas: 手续 (shǒuxù - prosedur), 威胁 (wēixié - mengancam), 握手 (wòshǒu - berjabat tangan), 选手 (xuǎnshǒu - peserta/atlet).",
                    newWords = listOf(
                        Word("w129_9", "手续", "shǒuxù", "Prosedur / administrasi", "Kata Benda", "在护士热情引导下我们很快办好了出院手续。", "Zài hùshi rèqíng yǐndǎo xià wǒmen hěnkuài bàn hǎo le chūyuàn shǒuxù.", "Dengan panduan ramah perawat, kami cepat menyelesaikan prosedur keluar rumah sakit.", hskLevel = 5),
                        Word("w129_10", "威胁", "wēixié", "Mengancam", "Kata Kerja", "空气污染和缺乏运动正成为威胁健康的隐患。", "Kōngqì wūrǎn hé quēfá yùndòng zhèng chéngwéi wēixié jiànkāng de yǐnhuàn.", "Polusi udara dan kurang bergerak menjadi risiko yang mengancam kesehatan.", hskLevel = 5),
                        Word("w129_11", "握手", "wòshǒu", "Berjabat tangan", "Kata Kerja", "康复出院时病人感激地与主治医生握手致谢。", "Kāngfù chūyuàn shí bìngrén gǎnjī de yǔ zhǔzhì yīshēng wòshǒu zhìxiè.", "Saat sembuh dan keluar rumah sakit, pasien berjabat tangan penuh syukur dengan dokter.", hskLevel = 5),
                        Word("w129_12", "选手", "xuǎnshǒu", "Peserta / atlet", "Kata Benda", "医疗保障团队全程守护着每位马拉松选手的安全。", "Yīliáo bǎozhàng tuánduì quánchéng shǒuhù zhe měi wèi mǎlāsōng xuǎnshǒu de ānquán.", "Tim medis siaga penuh menjaga keselamatan setiap peserta lomba maraton sepanjang rute.", hskLevel = 5)
                    ),
                    exercises = bab129Stage3Part1Exercises,
                    exercisesPart1 = bab129Stage3Part1Exercises,
                    exercisesPart2 = bab129Stage3Part2Exercises
                ),
                Lesson(
                    id = "u129_l4",
                    title = "Farmasi, Obat Medis, Layanan Kesehatan & Kedokteran",
                    subtitle = "Kosakata 药品, 药物, 医疗, dan 医学",
                    grammarNote = "Dunia kesehatan: 药品 (yàopǐn - obat-obatan), 药物 (yàowù - obat medis), 医疗 (yīliáo - layanan medis), 医学 (yīxué - ilmu kedokteran).",
                    newWords = listOf(
                        Word("w129_13", "药品", "yàopǐn", "Obat-obatan / farmasi", "Kata Benda", "家庭药箱里的常用药品应定期检查有效期。", "Jiātíng yàoxiāng lǐ de chángyòng yàopǐn yīng dìngqī jiǎnchá yǒuxiàoqī.", "Obat-obatan harian di kotak P3K rumah hendaknya diperiksa tanggal kedaluwarsanya secara rutin.", hskLevel = 5),
                        Word("w129_14", "药物", "yàowù", "Obat medis", "Kata Benda", "请严格遵照医嘱按时服用药物切勿自行停药。", "Qǐng yángé zūnzhào yīzhǔ ànshí fúyòng yàowù qièwù zìxíng tíngyào.", "Harap patuhi petunjuk dokter minum obat medis tepat waktu, jangan berhenti sendiri.", hskLevel = 5),
                        Word("w129_15", "医疗", "yīliáo", "Layanan medis", "Kata Kerja", "随着科技发展偏远地区的医疗条件也越来越好。", "Suízhe kējì fāzhǎn piānyuǎn dìqū de yīliáo tiáojiàn yě yuèláiyuè hǎo.", "Seiring kemajuan teknologi, kondisi layanan medis di daerah terpencil pun makin baik.", hskLevel = 5),
                        Word("w129_16", "医学", "yīxué", "Ilmu kedokteran", "Kata Benda", "姐姐从小梦想当医生考上了著名的医学院。", "Jiějie cóngxiǎo mèngxiǎng dāng yīshēng kǎo shang le zhùmíng de yīxué yuàn.", "Kakak sejak kecil bercita-cita menjadi dokter dan diterima di fakultas kedokteran ternama.", hskLevel = 5)
                    ),
                    exercises = bab129Stage4Part1Exercises,
                    exercisesPart1 = bab129Stage4Part1Exercises,
                    exercisesPart2 = bab129Stage4Part2Exercises
                ),
                Lesson(
                    id = "u129_l5",
                    title = "Pameran Medis, Diagnosis & Pengobatan Tuntas",
                    subtitle = "Kosakata 展示, 诊断, 治, dan 治疗",
                    grammarNote = "Diagnosis & terapi: 展示 (zhǎnshì - menampilkan), 诊断 (zhěnduàn - mendiagnosis), 治 (zhì - mengobati/menyembuhkan), 治疗 (zhìliáo - pengobatan medis).",
                    newWords = listOf(
                        Word("w129_17", "展示", "zhǎnshì", "Menampilkan / memamerkan", "Kata Kerja", "博览会集中展示了全球最新的智能医疗成果。", "Bólǎnhuì jízhōng zhǎnshì le quánqiú zuìxīn de zhìnéng yīliáo chéngguǒ.", "Pameran ini secara terpusat menampilkan capaian medis pintar terbaru dunia.", hskLevel = 5),
                        Word("w129_18", "诊断", "zhěnduàn", "Mendiagnosis", "Kata Kerja", "医生结合化验结果迅速做出了准确的诊断。", "Yīshēng jiéhé huàyàn jiéguǒ xùnsù zuòchū le zhǔnquè de zhěnduàn.", "Dokter menggabungkan hasil laboratorium dan segera membuat diagnosis yang akurat.", hskLevel = 5),
                        Word("w129_19", "治", "zhì", "Mengobati / menyembuhkan", "Kata Kerja", "这位老中医医术高明治好了许多疑难杂症。", "Zhè wèi lǎo Zhōngyī yīshù gāomíng zhì hǎo le xǔduō yínán zázhèng.", "Tabib senior pengobatan tradisional ini sangat ahli dan menyembuhkan banyak penyakit sulit.", hskLevel = 5),
                        Word("w129_20", "治疗", "zhìliáo", "Pengobatan medis", "Kata Kerja", "只要积极配合医生的治疗方案很快就会痊愈。", "Zhǐyào jījí pèihé yīshēng de zhìliáo fāng'àn hěnkuài jiù huì quányù.", "Asalkan aktif bekerja sama dengan rencana pengobatan dokter, sebentar lagi pasti sembuh.", hskLevel = 5)
                    ),
                    exercises = bab129Stage5Part1Exercises,
                    exercisesPart1 = bab129Stage5Part1Exercises,
                    exercisesPart2 = bab129Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_130",
            unitNumber = 130,
            title = "Nutrisi, Kebugaran & Pola Hidup Sehat",
            subtitle = "Nutrisi, pernapasan, lintasan lari, ketangguhan, pencernaan, dan kebiasaan hidup sehat",
            bannerTitle = "Nutrisi & Kebugaran",
            emoji = "",
            level = "Level 130 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u130_n1", "Kedaluwarsa, Napas & Tangguh", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u130_l1"),
                PathNode("u130_n2", "Kelola, Pekat, Lintasan & Bina", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u130_l2"),
                PathNode("u130_n3", "Kuat, Identitas, Hidup & Panen", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u130_l3"),
                PathNode("u130_n4", "Asrama, Sedotan, Serap & Nikmati", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u130_l4"),
                PathNode("u130_n5", "Cerna, Nutrisi, Naik & Intinya", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u130_l5"),
                PathNode("u130_n6", "Kuis Cerita Bab 130", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u130_l1"),
                PathNode("u130_n7", "Review & Checkpoint Bab 130", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u130_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u130_l1",
                    title = "Kedaluwarsa, Pernapasan, Keramaian & Ketangguhan",
                    subtitle = "Kosakata 保质期, 呼吸, 挤, dan 坚强",
                    grammarNote = "Kebugaran dasar: 保质期 (bǎozhìqī - masa kedaluwarsa), 呼吸 (hūxī - bernapas), 挤 (jǐ - padat/memeras), 坚强 (jiānqiáng - tangguh).",
                    newWords = listOf(
                        Word("w130_1", "保质期", "bǎozhìqī", "Masa kedaluwarsa", "Kata Benda", "购买牛奶和酸奶时我总是先看包装上的保质期。", "Gòumǎi niúnǎi hé suānnǎi shí wǒ zǒngshì xiān kàn bāozhuāng shang de bǎozhìqī.", "Saat membeli susu dan yogurt, saya selalu mengecek masa kedaluwarsa di kemasan dulu.", hskLevel = 5),
                        Word("w130_2", "呼吸", "hūxī", "Bernapas", "Kata Kerja", "清晨去森林公园散步可以呼吸到清新的空气。", "Qīngchén qù sēnlín gōngyuán sànbù kěyǐ hūxī dào qīngxīn de kōngqì.", "Pagi hari berjalan santai di taman hutan dapat menghirup udara yang sangat segar.", hskLevel = 5),
                        Word("w130_3", "挤", "jǐ", "Padat / memeras", "Kata Kerja", "早高峰的地铁很挤我更喜欢骑自行车通勤。", "Zǎogāofēng de dìtiě hěn jǐ wǒ gèng xǐhuan qí zìxíngchē tōngqín.", "Kereta bawah tanah di jam sibuk pagi sangat padat, saya lebih suka bersepeda ke kantor.", hskLevel = 5),
                        Word("w130_4", "坚强", "jiānqiáng", "Tangguh / tabah", "Kata Sifat", "面对康复训练的艰辛他始终保持着坚强意志。", "Miànduì kāngfù xùnliàn de jiānxīn tā shǐzhōng bǎochí zhe jiānqiáng yìzhì.", "Menghadapi beratnya latihan pemulihan, ia senantiasa menjaga tekad yang tangguh.", hskLevel = 5)
                    ),
                    exercises = bab130Stage1Part1Exercises,
                    exercisesPart1 = bab130Stage1Part1Exercises,
                    exercisesPart2 = bab130Stage1Part2Exercises
                ),
                Lesson(
                    id = "u130_l2",
                    title = "Usaha Sehat, Kepekatan, Lintasan Lari & Pembinaan",
                    subtitle = "Kosakata 经营, 浓, 跑道, dan 培养",
                    grammarNote = "Rutinitas sehat: 经营 (jīngyíng - mengelola usaha), 浓 (nóng - pekat/kental), 跑道 (pǎodào - lintasan lari), 培养 (péiyǎng - membina/menumbuhkan).",
                    newWords = listOf(
                        Word("w130_5", "经营", "jīngyíng", "Mengelola usaha", "Kata Kerja", "这对年轻夫妻用心经营着一家有机轻食店。", "Zhè duì niánqīng fūqī yòngxīn jīngyíng zhe yì jiā yǒujī qīngshí diàn.", "Pasangan muda ini dengan sepenuh hati mengelola sebuah kedai makanan sehat organik.", hskLevel = 5),
                        Word("w130_6", "浓", "nóng", "Pekat / kental", "Kata Sifat", "晚上睡觉前最好不要喝太浓的咖啡或绿茶。", "Wǎnshang shuìjiào qián zuìhǎo búyào hē tài nóng de kāfēi huò lǜchá.", "Sebelum tidur malam sebaiknya jangan minum kopi atau teh hijau yang terlalu pekat.", hskLevel = 5),
                        Word("w130_7", "跑道", "pǎodào", "Lintasan lari", "Kata Benda", "傍晚时分校园的塑胶跑道上有许多同学在慢跑。", "Bàngwǎn shífēn xiàoyuán de sùjiāo pǎodào shang yǒu xǔduō tóngxué zài mànpǎo.", "Menjelang senja di lintasan lari sintetis kampus ada banyak mahasiswa yang joging.", hskLevel = 5),
                        Word("w130_8", "培养", "péiyǎng", "Membina / menumbuhkan", "Kata Kerja", "从小培养孩子爱吃蔬菜和爱运动的好习惯。", "Cóngxiǎo péiyǎng háizi ài chī shūcài hé ài yùndòng de hǎoxíguàn.", "Sejak kecil tumbuhkan kebiasaan baik pada anak untuk gemar makan sayur dan berolahraga.", hskLevel = 5)
                    ),
                    exercises = bab130Stage2Part1Exercises,
                    exercisesPart1 = bab130Stage2Part1Exercises,
                    exercisesPart2 = bab130Stage2Part2Exercises
                ),
                Lesson(
                    id = "u130_l3",
                    title = "Imunitas Kuat, Identitas, Kelangsungan Hidup & Hasil",
                    subtitle = "Kosakata 强大, 身份, 生存, dan 收获",
                    grammarNote = "Daya tahan & hasil: 强大 (qiángdà - kuat/perkasa), 身份 (shēnfèn - identitas), 生存 (shēngcún - bertahan hidup), 收获 (shōuhuò - panen/meraih hasil).",
                    newWords = listOf(
                        Word("w130_9", "强大", "qiángdà", "Kuat / perkasa", "Kata Sifat", "均衡营养与规律作息能打造强大的免疫系统。", "Jūnhéng yíngyǎng yǔ guīlǜ zuòxī néng dǎzào qiángdà de miǎnyì xìtǒng.", "Nutrisi seimbang dan pola istirahat teratur membangun sistem imun yang kuat.", hskLevel = 5),
                        Word("w130_10", "身份", "shēnfèn", "Identitas / status", "Kata Benda", "办理健身房会员卡时需要先核实本人身份。", "Bànlǐ jiànshēnfáng huìyuánkǎ shí xūyào xiān héshí běnrén shēnfèn.", "Saat mengurus kartu anggota pusat kebugaran perlu memverifikasi identitas diri lebih dulu.", hskLevel = 5),
                        Word("w130_11", "生存", "shēngcún", "Bertahan hidup", "Kata Kerja", "清澈的水源与洁净的空气是人类生存的基础。", "Qīngchè de shuǐyuán yǔ jiéjìng de kōngqì shì rénlèi shēngcún de jīchǔ.", "Sumber air jernih dan udara bersih adalah dasar bagi manusia untuk bertahan hidup.", hskLevel = 5),
                        Word("w130_12", "收获", "shōuhuò", "Panen / meraih hasil", "Kata Kerja", "坚持科学健身半年后我收获了健康和自信。", "Jiānchí kēxué jiànshēn bàn nián hòu wǒ shōuhuò le jiànkāng hé zìxìn.", "Setelah tekun berolahraga secara ilmiah setengah tahun, saya meraih kesehatan dan rasa percaya diri.", hskLevel = 5)
                    ),
                    exercises = bab130Stage3Part1Exercises,
                    exercisesPart1 = bab130Stage3Part1Exercises,
                    exercisesPart2 = bab130Stage3Part2Exercises
                ),
                Lesson(
                    id = "u130_l4",
                    title = "Asrama, Sedotan Ramah Lingkungan, Penyerapan & Kenikmatan",
                    subtitle = "Kosakata 宿舍, 吸管, 吸收, dan 享受",
                    grammarNote = "Keseharian sehat: 宿舍 (sùshè - asrama), 吸管 (xīguǎn - sedotan), 吸收 (xīshōu - menyerap), 享受 (xiǎngshòu - menikmati).",
                    newWords = listOf(
                        Word("w130_13", "宿舍", "sùshè", "Asrama", "Kata Benda", "大学宿舍里大家约定晚上十一点准时熄灯休息。", "Dàxué sùshè lǐ dàjiā yuēdìng wǎnshang shíyīdiǎn zhǔnshí xīdēng xiūxi.", "Di asrama universitas, semua sepakat mematikan lampu dan istirahat tepat pukul sebelas malam.", hskLevel = 5),
                        Word("w130_14", "吸管", "xīguǎn", "Sedotan", "Kata Benda", "为了减少塑料污染这家饮品店改用了纸质吸管。", "Wèile jiǎnshǎo sùliào wūrǎn zhè jiā yǐnpǐndiàn gǎiyòng le zhǐzhì xīguǎn.", "Demi mengurangi polusi plastik, kedai minuman ini beralih menggunakan sedotan kertas.", hskLevel = 5),
                        Word("w130_15", "吸收", "xīshōu", "Menyerap", "Kata Kerja", "适当晒太阳能促进人体更好地吸收钙质。", "Shìdàng shài tàiyáng néng cùjìn réntǐ gènghǎode xīshōu gàizhì.", "Berjemur matahari secukupnya membantu tubuh manusia menyerap kalsium lebih baik.", hskLevel = 5),
                        Word("w130_16", "享受", "xiǎngshòu", "Menikmati", "Kata Kerja", "周末在阳台喝杯花茶静静享受温暖的阳光。", "Zhōumò zài yángtái hē bēi huāchá jìngjìng xiǎngshòu wēnnuǎn de yángguāng.", "Akhir pekan minum secangkir teh bunga di balkon sambil tenang menikmati hangatnya matahari.", hskLevel = 5)
                    ),
                    exercises = bab130Stage4Part1Exercises,
                    exercisesPart1 = bab130Stage4Part1Exercises,
                    exercisesPart2 = bab130Stage4Part2Exercises
                ),
                Lesson(
                    id = "u130_l5",
                    title = "Pencernaan, Nutrisi, Kenaikan & Kesimpulan Sehat",
                    subtitle = "Kosakata 消化, 营养, 涨, dan 总之",
                    grammarNote = "Prinsip gizi: 消化 (xiāohuà - mencerna), 营养 (yíngyǎng - nutrisi/gizi), 涨 (zhǎng - naik/meningkat), 总之 (zǒngzhī - singkatnya/intinya).",
                    newWords = listOf(
                        Word("w130_17", "消化", "xiāohuà", "Mencerna", "Kata Kerja", "吃饭时细嚼慢咽不仅更有味道还非常利于消化。", "Chīfàn shí xìjiáomànyàn bùjǐn gèngyǒu wèidào hái fēicháng lìyú xiāohuà.", "Mengunyah perlahan saat makan tidak hanya lebih nikmat tetapi juga sangat baik untuk mencerna.", hskLevel = 5),
                        Word("w130_18", "营养", "yíngyǎng", "Nutrisi / gizi", "Kata Benda", "一份营养均衡的早餐能给我们满满的活力。", "Yí fèn yíngyǎng jūnhéng de zǎocān néng gěi wǒmen mǎnmǎn de huólì.", "Seporsi sarapan bernutrisi seimbang dapat memberi kita energi penuh sepanjang pagi.", hskLevel = 5),
                        Word("w130_19", "涨", "zhǎng", "Naik / meningkat", "Kata Kerja", "连日大雨之后河水明显涨了许多请远离河岸。", "Liánrì dàyǔ zhīhòu héshuǐ míngxiǎn zhǎng le xǔduō qǐng yuǎnlí hé'àn.", "Setelah hujan deras berhari-hari, air sungai jelas naik tinggi, harap jauhi tepi sungai.", hskLevel = 5),
                        Word("w130_20", "总之", "zǒngzhī", "Singkatnya / intinya", "Kata Sambung", "总之合理饮食加上规律锻炼就是最好的养生之道。", "Zǒngzhī hélǐ yǐnshí jiāshang guīlǜ duànliàn jiùshì zuìhǎo de yǎngshēng zhīdào.", "Singkatnya, pola makan seimbang ditambah olahraga teratur adalah cara hidup sehat terbaik.", hskLevel = 5)
                    ),
                    exercises = bab130Stage5Part1Exercises,
                    exercisesPart1 = bab130Stage5Part1Exercises,
                    exercisesPart2 = bab130Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_131",
            unitNumber = 131,
            title = "Psikologi, Stres & Keseimbangan Mental",
            subtitle = "Semangat, ketenangan batin, pengelolaan emosi, kesehatan psikologis, dan performa diri",
            bannerTitle = "Psikologi & Ketenangan",
            emoji = "",
            level = "Level 131 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u131_n1", "Simpan, Sengit, Ketat & Darurat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u131_l1"),
                PathNode("u131_n2", "Erat, Semangat, Hening & Terbuka", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u131_l2"),
                PathNode("u131_n3", "Kekuatan, Tenang, Perasaan & Emosi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u131_l3"),
                PathNode("u131_n4", "Kemampuan, Nyaman, Psikologi & Angpao", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u131_l4"),
                PathNode("u131_n5", "Peduli, Manfaatkan, Kondisi & Performa", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u131_l5"),
                PathNode("u131_n6", "Kuis Cerita Bab 131", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u131_l1"),
                PathNode("u131_n7", "Review & Checkpoint Bab 131", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u131_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u131_l1",
                    title = "Penyimpanan, Intensitas, Jadwal Ketat & Kedaruratan",
                    subtitle = "Kosakata 存放, 激烈, 紧, dan 紧急",
                    grammarNote = "Mengelola tekanan: 存放 (cúnfàng - menyimpan), 激烈 (jīliè - sengit/intens), 紧 (jǐn - ketat/erat), 紧急 (jǐnjí - mendesak/darurat).",
                    newWords = listOf(
                        Word("w131_1", "存放", "cúnfàng", "Menyimpan", "Kata Kerja", "请把随身背包存放在图书馆门口的储物柜里。", "Qǐng bǎ suíshēn bēibāo cúnfàng zài túshūguǎn ménkǒu de chǔwùguì lǐ.", "Silakan simpan tas ransel bawaan di loker penyimpanan depan pintu perpustakaan.", hskLevel = 5),
                        Word("w131_2", "激烈", "jīliè", "Sengit / intens", "Kata Sifat", "经过两个小时的激烈讨论团队终于达成一致。", "Jīngguò liǎng gè xiǎoshí de jīliè tǎolùn tuánduì zhōngyú dáchéng yízhì.", "Setelah dua jam diskusi yang intens, tim akhirnya mencapai kesepakatan bersama.", hskLevel = 5),
                        Word("w131_3", "紧", "jǐn", "Ketat / erat", "Kata Sifat", "最近项目进度很紧大家更要注意劳逸结合。", "Zuìjìn xiàngmù jìndù hěn jǐn dàjiā gèng yào zhùyì láoyì jiéhé.", "Belakangan jadwal proyek sangat ketat, semua makin perlu menjaga keseimbangan kerja dan istirahat.", hskLevel = 5),
                        Word("w131_4", "紧急", "jǐnjí", "Mendesak / darurat", "Kata Sifat", "遇到紧急状况时保持沉着冷静比慌张更管用。", "Yùdào jǐnjí zhuàngkuàng shí bǎochí chénzhuó lěngjìng bǐ huāngzhāng gèng guǎnyòng.", "Saat menghadapi situasi darurat, tetap tenang jauh lebih berguna daripada panik.", hskLevel = 5)
                    ),
                    exercises = bab131Stage1Part1Exercises,
                    exercisesPart1 = bab131Stage1Part1Exercises,
                    exercisesPart2 = bab131Stage1Part2Exercises
                ),
                Lesson(
                    id = "u131_l2",
                    title = "Hubungan Erat, Semangat, Keheningan & Keterbukaan",
                    subtitle = "Kosakata 紧密, 精神, 静, dan 开放",
                    grammarNote = "Keseimbangan batin: 紧密 (jǐnmì - erat/rapat), 精神 (jīngshen - semangat/mental), 静 (jìng - tenang/hening), 开放 (kāifàng - terbuka/membuka).",
                    newWords = listOf(
                        Word("w131_5", "紧密", "jǐnmì", "Erat / rapat", "Kata Sifat", "身体健康与心理状态之间有着十分紧密的联系。", "Shēntǐ jiànkāng yǔ xīnlǐ zhuàngtài zhījiān yǒuzhe shífēn jǐnmì de liánxì.", "Kesehatan fisik dan kondisi psikologis memiliki keterkaitan yang sangat erat.", hskLevel = 5),
                        Word("w131_6", "精神", "jīngshen", "Semangat / mental", "Kata Benda", "睡了一觉之后今天早上我觉得精神饱满。", "Shuì le yí jiào zhīhòu jīntiān zǎoshang wǒ juéde jīngshen bǎomǎn.", "Setelah tidur nyenyak, pagi ini saya merasa penuh semangat dan segar.", hskLevel = 5),
                        Word("w131_7", "静", "jìng", "Tenang / hening", "Kata Sifat", "心烦的时候不妨找个安静角落静一静。", "Xīn fán de shíhou bùfáng zhǎo gè ānjìng jiǎoluò jìng yí jìng.", "Saat hati gelisah, cobalah mencari sudut tenang untuk menenangkan diri sejenak.", hskLevel = 5),
                        Word("w131_8", "开放", "kāifàng", "Terbuka / membuka", "Kata Sifat", "保持开放包容的心态能帮我们结交更多朋友。", "Bǎochí kāifàng bāoróng de xīntài néng bāng wǒmen jiéjiāo gèng duō péngyou.", "Menjaga pola pikir terbuka dan lapang membantu kita menjalin lebih banyak persahabatan.", hskLevel = 5)
                    ),
                    exercises = bab131Stage2Part1Exercises,
                    exercisesPart1 = bab131Stage2Part1Exercises,
                    exercisesPart2 = bab131Stage2Part2Exercises
                ),
                Lesson(
                    id = "u131_l3",
                    title = "Kekuatan Batin, Ketenangan, Perasaan & Emosi",
                    subtitle = "Kosakata 力量, 平静, 情感, dan 情绪",
                    grammarNote = "Pengelolaan emosi: 力量 (lìliàng - kekuatan), 平静 (píngjìng - tenang/damai), 情感 (qínggǎn - perasaan), 情绪 (qíngxù - suasana hati).",
                    newWords = listOf(
                        Word("w131_9", "力量", "lìliàng", "Kekuatan / daya", "Kata Benda", "朋友一句温暖的鼓励给了我前行的力量。", "Péngyou yí jù wēnnuǎn de gǔlì gěi le wǒ qiánxíng de lìliàng.", "Sepatah kata semangat yang hangat dari teman memberiku kekuatan untuk terus melangkah.", hskLevel = 5),
                        Word("w131_10", "平静", "píngjìng", "Tenang / damai", "Kata Sifat", "听了一会儿轻音乐后我紧张的心情渐渐平静下来。", "Tīng le yíhuìr qīngyīnyuè hòu wǒ jǐnzhāng de xīnqíng jiànjiàn píngjìng xiàlái.", "Setelah mendengarkan musik lembut sebentar, perasaanku yang tegang perlahan menjadi tenang.", hskLevel = 5),
                        Word("w131_11", "情感", "qínggǎn", "Perasaan / emosi", "Kata Benda", "真诚的沟通能拉近家人之间的情感距离。", "Zhēnchéng de gōutōng néng lājìn jiārén zhījiān de qínggǎn jùlí.", "Komunikasi yang tulus dapat mempererat jarak emosional antar anggota keluarga.", hskLevel = 5),
                        Word("w131_12", "情绪", "qíngxù", "Suasana hati", "Kata Benda", "学会合理调节负面情绪是保持心理健康的秘诀。", "Xuéhuì hélǐ tiáojié fùmiàn qíngxù shì bǎochí xīnlǐ jiànkāng de mìjué.", "Belajar mengelola suasana hati negatif dengan bijak adalah rahasia menjaga kesehatan mental.", hskLevel = 5)
                    ),
                    exercises = bab131Stage3Part1Exercises,
                    exercisesPart1 = bab131Stage3Part1Exercises,
                    exercisesPart2 = bab131Stage3Part2Exercises
                ),
                Lesson(
                    id = "u131_l4",
                    title = "Kemampuan Nyata, Kenyamanan, Psikologi & Tradisi",
                    subtitle = "Kosakata 实力, 舒适, 心理, dan 压岁钱",
                    grammarNote = "Kepercayaan diri: 实力 (shílì - kemampuan nyata), 舒适 (shūshì - nyaman), 心理 (xīnlǐ - psikologi/batin), 压岁钱 (yāsuìqián - angpao Imlek).",
                    newWords = listOf(
                        Word("w131_13", "实力", "shílì", "Kemampuan nyata", "Kata Benda", "她凭借扎实的专业实力赢得了评委一致认可。", "Tā píngjiè zhāshí de zhuānyè shílì yíngdé le píngwěi yízhì rènkě.", "Berkat kemampuan profesional yang kokoh, ia meraih pengakuan bulat dari para juri.", hskLevel = 5),
                        Word("w131_14", "舒适", "shūshì", "Nyaman", "Kata Sifat", "安静整洁的卧室环境能让人睡得格外舒适。", "Ānjìng zhěngjié de wòshì huánjìng néng ràng rén shuì de géwài shūshì.", "Lingkungan kamar tidur yang tenang dan rapi membuat tidur terasa luar biasa nyaman.", hskLevel = 5),
                        Word("w131_15", "心理", "xīnlǐ", "Psikologi / batin", "Kata Benda", "学校设立了心理咨询室帮助学生缓解考前压力。", "Xuéxiào shèlì le xīnlǐ zīxúnshì bāngzhù xuésheng huǎnjiě kǎoqián yālì.", "Sekolah menyediakan ruang konseling psikologi untuk membantu siswa meredakan stres ujian.", hskLevel = 5),
                        Word("w131_16", "压岁钱", "yāsuìqián", "Angpao Imlek", "Kata Benda", "春节拜年时长辈给孩子压岁钱寄托着美好祝福。", "Chūnjié bàinián shí zhǎngbèi gěi háizi yāsuìqián jìtuō zhe měihǎo zhùfú.", "Saat bersilaturahmi Imlek, orang tua memberi angpao kepada anak-anak sebagai wujud doa baik.", hskLevel = 5)
                    ),
                    exercises = bab131Stage4Part1Exercises,
                    exercisesPart1 = bab131Stage4Part1Exercises,
                    exercisesPart2 = bab131Stage4Part2Exercises
                ),
                Lesson(
                    id = "u131_l5",
                    title = "Kepedulian, Pemanfaatan Waktu, Kondisi & Performa",
                    subtitle = "Kosakata 在乎, 抓紧, 状况, dan 状态",
                    grammarNote = "Kesiapan mental: 在乎 (zàihu - peduli), 抓紧 (zhuājǐn - memegang erat/memanfaatkan), 状况 (zhuàngkuàng - kondisi), 状态 (zhuàngtài - keadaan/performa).",
                    newWords = listOf(
                        Word("w131_17", "在乎", "zàihu", "Peduli / memedulikan", "Kata Kerja", "不必过于在乎别人的评价专注做好自己就好。", "Búbì guòyú zàihu biérén de píngjià zhuānzhù zuòhǎo zìjǐ jiù hǎo.", "Tidak perlu terlalu memedulikan penilaian orang lain, cukup fokus melakukan yang terbaik.", hskLevel = 5),
                        Word("w131_18", "抓紧", "zhuājǐn", "Memegang erat / memanfaatkan", "Kata Kerja", "距离考试只剩两周了我们要抓紧时间复习。", "Jùlí kǎoshì zhǐ shèng liǎng zhōu le wǒmen yào zhuājǐn shíjiān fùxí.", "Menjelang ujian tinggal dua minggu lagi, kita harus memanfaatkan waktu sebaik-baiknya untuk mengulang.", hskLevel = 5),
                        Word("w131_19", "状况", "zhuàngkuàng", "Kondisi / situasi", "Kata Benda", "医生评估了老人的身体状况认为恢复非常理想。", "Yīshēng pínggū le lǎorén de shēntǐ zhuàngkuàng rènwéi huīfù fēicháng lǐxiǎng.", "Dokter mengevaluasi kondisi fisik lansia itu dan menilai pemulihannya sangat ideal.", hskLevel = 5),
                        Word("w131_20", "状态", "zhuàngtài", "Keadaan / performa", "Kata Benda", "经过充分休息她以最佳状态迎接今天的面试。", "Jīngguò chōngfèn xiūxi tā yǐ zuìjiā zhuàngtài yíngjiē jīntiān de miànshì.", "Setelah istirahat cukup, ia menyambut wawancara hari ini dalam performa terbaik.", hskLevel = 5)
                    ),
                    exercises = bab131Stage5Part1Exercises,
                    exercisesPart1 = bab131Stage5Part1Exercises,
                    exercisesPart2 = bab131Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_132",
            unitNumber = 132,
            title = "Olahraga Lapangan, Atletik & Kompetisi",
            subtitle = "Skor, wasit, babak final, latihan fisik, kemenangan, dan semangat juang",
            bannerTitle = "Olahraga & Kompetisi",
            emoji = "",
            level = "Level 132 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u132_n1", "Skor, Wasit, Fasilitas & Animasi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u132_l1"),
                PathNode("u132_n2", "Juara, Final, Berjuang & Pinyin", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u132_l2"),
                PathNode("u132_n3", "Berguru, Arena & Kemenangan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u132_l3"),
                PathNode("u132_n4", "Terampil, Persik, Cerminan & Beruntung", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u132_l4"),
                PathNode("u132_n5", "Kebutuhan, Latihan, Lurus & Dunia Kerja", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u132_l5"),
                PathNode("u132_n6", "Kuis Cerita Bab 132", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u132_l1"),
                PathNode("u132_n7", "Review & Checkpoint Bab 132", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u132_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u132_l1",
                    title = "Skor, Wasit, Fasilitas Umum & Animasi",
                    subtitle = "Kosakata 比分, 裁判, 场所, dan 动画",
                    grammarNote = "Istilah pertandingan & ruang publik: 比分 (bǐfēn - skor), 裁判 (cáipàn - wasit), 场所 (chǎngsuǒ - tempat/fasilitas), 动画 (dònghuà - animasi).",
                    newWords = listOf(
                        Word("w132_1", "比分", "bǐfēn", "Skor pertandingan", "Kata Benda", "下半场刚开始双方的比分还是二比二。", "Xiàbànchǎng gāng kāishǐ shuāngfāng de bǐfēn háishì èr bǐ èr.", "Babak kedua baru saja dimulai, skor kedua tim masih dua sama.", hskLevel = 5),
                        Word("w132_2", "裁判", "cáipàn", "Wasit", "Kata Benda", "裁判吹响哨声宣布这场足球赛正式结束。", "Cáipàn chuīxiǎng shàoshēng xuānbù zhè chǎng zúqiúsài zhèngshì jiéshù.", "Wasit meniup peluit dan mengumumkan pertandingan sepak bola ini resmi berakhir.", hskLevel = 5),
                        Word("w132_3", "场所", "chǎngsuǒ", "Tempat / fasilitas umum", "Kata Benda", "在公共场所请保持安静不要大声喧哗。", "Zài gōnggòng chǎngsuǒ qǐng bǎochí ānjìng búyào dàshēng xuānhuá.", "Di tempat umum, harap jaga ketenangan dan jangan berbicara terlalu keras.", hskLevel = 5),
                        Word("w132_4", "动画", "dònghuà", "Animasi / kartun", "Kata Benda", "这部国产动画画面精美深受孩子们喜爱。", "Zhè bù guóchǎn dònghuà huàmiàn jīngměi shēnshòu háizi men xǐài.", "Film animasi lokal ini visualnya sangat indah dan sangat digemari anak-anak.", hskLevel = 5)
                    ),
                    exercises = bab132Stage1Part1Exercises,
                    exercisesPart1 = bab132Stage1Part1Exercises,
                    exercisesPart2 = bab132Stage1Part2Exercises
                ),
                Lesson(
                    id = "u132_l2",
                    title = "Juara, Final, Berjuang Keras & Pinyin",
                    subtitle = "Kosakata 冠军, 决赛, 拼, dan 拼音",
                    grammarNote = "Kompetisi & ketekunan: 冠军 (guànjūn - juara), 决赛 (juésài - final), 拼 (pīn - berjuang habis-habisan), 拼音 (pīnyīn - pinyin).",
                    newWords = listOf(
                        Word("w132_5", "冠军", "guànjūn", "Juara pertama", "Kata Benda", "经过多年刻苦训练她终于拿到了世界冠军。", "Jīngguò duōnián kèkǔ xùnliàn tā zhōngyú nádào le shìjiè guànjūn.", "Setelah bertahun-tahun berlatih keras, ia akhirnya meraih gelar juara dunia.", hskLevel = 5),
                        Word("w132_6", "决赛", "juésài", "Babak final", "Kata Benda", "明晚的篮球决赛门票早在一周前就卖光了。", "Míngwǎn de lánqiú juésài ménpiào zǎozài yì zhōu qián jiù màiguāng le.", "Tiket babak final basket besok malam sudah habis terjual sejak seminggu lalu.", hskLevel = 5),
                        Word("w132_7", "拼", "pīn", "Berjuang habis-habisan", "Kata Kerja", "只要还有一分钟我们就要拼到最后。", "Zhǐyào háiyǒu yì fēnzhōng wǒmen jiù yào pīn dào zuìhòu.", "Selama masih ada satu menit tersisa, kita harus berjuang habis-habisan sampai akhir.", hskLevel = 5),
                        Word("w132_8", "拼音", "pīnyīn", "Pinyin / ejaan fonetik", "Kata Benda", "学好拼音能帮助初学者更快掌握标准发音。", "Xué hǎo pīnyīn néng bāngzhù chūxuézhě gèng kuài zhǎngwò biāozhǔn fāyīn.", "Menguasai pinyin dengan baik membantu pemula lebih cepat menguasai pelafalan standar.", hskLevel = 5)
                    ),
                    exercises = bab132Stage2Part1Exercises,
                    exercisesPart1 = bab132Stage2Part1Exercises,
                    exercisesPart2 = bab132Stage2Part2Exercises
                ),
                Lesson(
                    id = "u132_l3",
                    title = "Meminta Petunjuk, Arena & Kemenangan",
                    subtitle = "Kosakata 请教, 赛场, 胜, dan 胜利",
                    grammarNote = "Sportivitas & hasil laga: 请教 (qǐngjiào - meminta petunjuk), 赛场 (sàichǎng - arena), 胜 (shèng - menang), 胜利 (shènglì - kemenangan).",
                    newWords = listOf(
                        Word("w132_9", "请教", "qǐngjiào", "Meminta petunjuk / berguru", "Kata Kerja", "遇到不懂的技术动作他总是虚心向教练请教。", "Yùdào bùdǒng de jìshù dòngzuò tā zǒngshì xūxīn xiàng jiàoliàn qǐngjiào.", "Saat menemui gerakan teknik yang belum dipahami, ia selalu rendah hati meminta petunjuk pelatih.", hskLevel = 5),
                        Word("w132_10", "赛场", "sàichǎng", "Arena pertandingan", "Kata Benda", "一踏上赛场运动员们就全神贯注投入比赛。", "Yī tàshàng sàichǎng yùndòngyuán men jiù quánshénguànzhù tóurù bǐsài.", "Begitu menginjakkan kaki di arena pertandingan, para atlet langsung fokus penuh bertanding.", hskLevel = 5),
                        Word("w132_11", "胜", "shèng", "Menang / unggul", "Kata Kerja", "这场友谊赛我们队以三比一险胜对手。", "Zhè chǎng yǒuyìsài wǒmen duì yǐ sān bǐ yī xiǎnshèng duìshǒu.", "Dalam laga persahabatan ini, tim kami menang tipis tiga satu atas lawan.", hskLevel = 5),
                        Word("w132_12", "胜利", "shènglì", "Kemenangan", "Kata Benda", "这次胜利离不开每一位队员的默契配合。", "Zhè cì shènglì líbukāi měi yí wèi duìyuán de mòqì pèihé.", "Kemenangan kali ini tidak lepas dari kerja sama kompak setiap anggota tim.", hskLevel = 5)
                    ),
                    exercises = bab132Stage3Part1Exercises,
                    exercisesPart1 = bab132Stage3Part1Exercises,
                    exercisesPart2 = bab132Stage3Part2Exercises
                ),
                Lesson(
                    id = "u132_l4",
                    title = "Keterampilan, Buah Persik, Cerminan & Keberuntungan",
                    subtitle = "Kosakata 熟练, 桃, 体现, dan 幸运",
                    grammarNote = "Kualitas & sikap: 熟练 (shúliàn - terampil), 桃 (táo - buah persik), 体现 (tǐxiàn - mencerminkan), 幸运 (xìngyùn - beruntung).",
                    newWords = listOf(
                        Word("w132_13", "熟练", "shúliàn", "Terampil / mahir", "Kata Sifat", "反复练习几遍后她的运球动作越来越熟练了。", "Fǎnfù liànxí jǐ biàn hòu tā de yùnqiú dòngzuò yuèláiyuè shúliàn le.", "Setelah berlatih berulang kali, gerakan menggiring bolanya semakin terampil.", hskLevel = 5),
                        Word("w132_14", "桃", "táo", "Buah persik", "Kata Benda", "夏天刚摘下来的桃又甜又多汁特别好吃。", "Xiàtiān gāng zhāi xiàlái de táo yòu tián yòu duōzhī tèbié hǎochī.", "Buah persik yang baru dipetik di musim panas manis dan berair, sangat lezat.", hskLevel = 5),
                        Word("w132_15", "体现", "tǐxiàn", "Mencerminkan / mewujudkan", "Kata Kerja", "这场比赛充分体现了队员们永不放弃的精神。", "Zhè chǎng bǐsài chōngfèn tǐxiàn le duìyuán men yǒngbù fàngqì de jīngshén.", "Pertandingan ini sepenuhnya mencerminkan semangat pantang menyerah para pemain.", hskLevel = 5),
                        Word("w132_16", "幸运", "xìngyùn", "Beruntung", "Kata Sifat", "能结识这么多志同道合的朋友我觉得非常幸运。", "Néng jiéshí zhème duō zhìtóngdàohé de péngyou wǒ juéde fēicháng xìngyùn.", "Bisa mengenal begitu banyak teman yang sejalan, saya merasa sangat beruntung.", hskLevel = 5)
                    ),
                    exercises = bab132Stage4Part1Exercises,
                    exercisesPart1 = bab132Stage4Part1Exercises,
                    exercisesPart2 = bab132Stage4Part2Exercises
                ),
                Lesson(
                    id = "u132_l5",
                    title = "Kebutuhan, Latihan, Lurus & Dunia Kerja",
                    subtitle = "Kosakata 需, 训练, 直, dan 职场",
                    grammarNote = "Disiplin & profesionalisme: 需 (xū - memerlukan), 训练 (xùnliàn - latihan), 直 (zhí - lurus), 职场 (zhíchǎng - dunia kerja).",
                    newWords = listOf(
                        Word("w132_17", "需", "xū", "Memerlukan / butuh", "Kata Kerja", "参加马拉松比赛需提前做好充分的热身准备。", "Cānjiā mǎlāsōng bǐsài xū tíqián zuòhǎo chōngfèn de rèshēn zhǔnbèi.", "Mengikuti lomba maraton memerlukan persiapan pemanasan yang matang sebelumnya.", hskLevel = 5),
                        Word("w132_18", "训练", "xùnliàn", "Latihan / melatih", "Kata Kerja", "教练为队员们制定了科学的体能训练计划。", "Jiàoliàn wèi duìyuán men zhìdìng le kēxué de tǐnéng xùnliàn jìhuà.", "Pelatih menyusun rencana latihan fisik yang ilmiah bagi para pemain.", hskLevel = 5),
                        Word("w132_19", "直", "zhí", "Lurus", "Kata Sifat", "沿着这条马路一直往前走就能看到体育馆。", "Yánzhe zhè tiáo mǎlù yìzhí wǎngqián zǒu jiù néng kàndào tǐyùguǎn.", "Jalan lurus terus menyusuri jalan raya ini, kamu akan langsung melihat gedung olahraga.", hskLevel = 5),
                        Word("w132_20", "职场", "zhíchǎng", "Dunia kerja / tempat kerja", "Kata Benda", "在职场中良好的团队合作意识同样非常重要。", "Zài zhíchǎng zhōng liánghǎo de tuánduì hézuò yìshí tóngyàng fēicháng zhòngyào.", "Di dunia kerja, kesadaran kerja sama tim yang baik juga sangat penting.", hskLevel = 5)
                    ),
                    exercises = bab132Stage5Part1Exercises,
                    exercisesPart1 = bab132Stage5Part1Exercises,
                    exercisesPart2 = bab132Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_133",
            unitNumber = 133,
            title = "Keselamatan, Cedera & Pertolongan Pertama",
            subtitle = "Asuransi, kecelakaan lalu lintas, pencegahan, IGD, ambulans, dan P3K",
            bannerTitle = "Keselamatan & P3K",
            emoji = "",
            level = "Level 133 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u133_n1", "Asuransi, Kecelakaan & Pencegahan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u133_l1"),
                PathNode("u133_n2", "Mendesak, IGD & Pihak Pertama", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u133_l2"),
                PathNode("u133_n3", "Penyelamatan, Ambulans & Cedera", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u133_l3"),
                PathNode("u133_n4", "Melukai, Insiden, Perdana & Bahaya", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u133_l4"),
                PathNode("u133_n5", "Syal, Tak Terduga, Berbahaya & Cegah", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u133_l5"),
                PathNode("u133_n6", "Kuis Cerita Bab 133", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u133_l1"),
                PathNode("u133_n7", "Review & Checkpoint Bab 133", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u133_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u133_l1",
                    title = "Asuransi, Kecelakaan & Pencegahan",
                    subtitle = "Kosakata 保险, 车祸, 防, dan 防止",
                    grammarNote = "Perlindungan & pencegahan: 保险 (bǎoxiǎn - asuransi), 车祸 (chēhuò - kecelakaan), 防 (fáng - menangkal), 防止 (fángzhǐ - mencegah).",
                    newWords = listOf(
                        Word("w133_1", "保险", "bǎoxiǎn", "Asuransi / aman", "Kata Benda", "出国旅游前最好提前买一份医疗保险。", "Chūguó lǚyóu qián zuìhǎo tíqián mǎi yí fèn yīliáo bǎoxiǎn.", "Sebelum berwisata ke luar negeri, sebaiknya beli satu polis asuransi kesehatan terlebih dahulu.", hskLevel = 5),
                        Word("w133_2", "车祸", "chēhuò", "Kecelakaan lalu lintas", "Kata Benda", "那起车祸幸好没有造成人员重伤大家都松了口气。", "Nà qǐ chēhuò xìnghǎo méiyǒu zàochéng rényuán zhòngshāng dàjiā dōu sōnglekǒuqì.", "Kecelakaan lalu lintas itu untungnya tidak menimbulkan luka berat, semua orang merasa lega.", hskLevel = 5),
                        Word("w133_3", "防", "fáng", "Menjaga / menangkal", "Kata Kerja", "夏天去海边玩一定要涂防晒霜防晒伤。", "Xiàtiān qù hǎibiān wán yídìng yào tú fángshàishuāng fáng shàishāng.", "Saat berlibur ke pantai di musim panas, wajib memakai tabir surya untuk menangkal kulit terbakar.", hskLevel = 5),
                        Word("w133_4", "防止", "fángzhǐ", "Mencegah", "Kata Kerja", "雨天地面很滑走路要小心防止摔倒。", "Yǔtiān dìmiàn hěn huá zǒulù yào xiǎoxīn fángzhǐ shuāidǎo.", "Saat hujan lantai sangat licin, berjalanlah dengan hati-hati untuk mencegah terpeleset.", hskLevel = 5)
                    ),
                    exercises = bab133Stage1Part1Exercises,
                    exercisesPart1 = bab133Stage1Part1Exercises,
                    exercisesPart2 = bab133Stage1Part2Exercises
                ),
                Lesson(
                    id = "u133_l2",
                    title = "Situasi Mendesak, IGD & Pihak Pertama",
                    subtitle = "Kosakata 急忙, 急需, 急诊, dan 甲",
                    grammarNote = "Kedaruratan: 急忙 (jímáng - buru-buru), 急需 (jíxū - sangat butuh), 急诊 (jízhěn - IGD), 甲 (jiǎ - pihak A / pertama).",
                    newWords = listOf(
                        Word("w133_5", "急忙", "jímáng", "Tergesa-gesa / buru-buru", "Kata Keterangan", "听到孩子哭声妈妈急忙放下手里的活跑过去。", "Tīngdào háizi kūshēng māma jímáng fàngxià shǒulǐ de huó pǎo guòqù.", "Mendengar tangisan anak, ibu buru-buru meletakkan pekerjaannya dan berlari menghampiri.", hskLevel = 5),
                        Word("w133_6", "急需", "jíxū", "Sangat membutuhkan segera", "Kata Kerja", "灾区群众目前急需干净的饮用水和常用药品。", "Zāiqū qúnzhòng mùqián jíxū gānjìng de yǐnyòngshuǐ hé chángyòng yàopǐn.", "Warga di daerah bencana saat ini sangat membutuhkan air minum bersih dan obat-obatan umum.", hskLevel = 5),
                        Word("w133_7", "急诊", "jízhěn", "Unit gawat darurat (IGD)", "Kata Benda", "半夜突然发高烧家人立刻送他去医院挂急诊。", "Bànyè tūrán fā gāoshāo jiārén lìkè sòng tā qù yīyuàn guà jízhěn.", "Tengah malam mendadak demam tinggi, keluarga segera membawanya ke IGD rumah sakit.", hskLevel = 5),
                        Word("w133_8", "甲", "jiǎ", "Pertama / pihak A", "Kata Benda", "合同上清楚写着甲乙双方的权利与义务。", "Hétong shàng qīngchu xiězhe jiǎ yǐ shuāngfāng de quánlì yǔ yìwù.", "Di dalam kontrak tertulis jelas hak dan kewajiban pihak A dan pihak B.", hskLevel = 5)
                    ),
                    exercises = bab133Stage2Part1Exercises,
                    exercisesPart1 = bab133Stage2Part1Exercises,
                    exercisesPart2 = bab133Stage2Part2Exercises
                ),
                Lesson(
                    id = "u133_l3",
                    title = "Penyelamatan, Ambulans, Darurat & Luka",
                    subtitle = "Kosakata 救, 救护车, 抢救, dan 伤",
                    grammarNote = "Pertolongan medis: 救 (jiù - menyelamatkan), 救护车 (jiùhùchē - ambulans), 抢救 (qiǎngjiù - pertolongan darurat), 伤 (shāng - luka/cedera).",
                    newWords = listOf(
                        Word("w133_9", "救", "jiù", "Menyelamatkan / menolong", "Kata Kerja", "那位勇敢的青年跳进河里救起了落水儿童。", "Nà wèi yǒnggǎn de qīngnián tiào jìn hé lǐ jiù qǐ le luòshuǐ értóng.", "Pemuda pemberani itu melompat ke sungai dan menyelamatkan anak yang terjatuh ke air.", hskLevel = 5),
                        Word("w133_10", "救护车", "jiùhùchē", "Ambulans", "Kata Benda", "听到救护车的警笛声前方车辆纷纷主动让道。", "Tīngdào jiùhùchē de jǐngdíshēng qiánfāng chēliàng fēnfēn zhǔdòng ràngdào.", "Mendengar suara sirene ambulans, kendaraan di depan serempak memberi jalan.", hskLevel = 5),
                        Word("w133_11", "抢救", "qiǎngjiù", "Memberi pertolongan darurat", "Kata Kerja", "经过医生三个小时的紧张抢救病人终于脱离危险。", "Jīngguò yīshēng sāngè xiǎoshí de jǐnzhāng qiǎngjiù bìngrén zhōngyú tuōlí wēixiǎn.", "Setelah tiga jam pertolongan darurat oleh dokter, pasien akhirnya melewati masa kritis.", hskLevel = 5),
                        Word("w133_12", "伤", "shāng", "Luka / cedera", "Kata Benda", "他打篮球时不小心扭伤了脚踝需要静养一周。", "Tā dǎ lánqiú shí bùxiǎoxīn niǔ shāng le jiǎohuái xūyào jìngyǎng yì zhōu.", "Saat bermain basket ia tidak sengaja terkilir dan cedera pergelangan kaki, perlu istirahat seminggu.", hskLevel = 5)
                    ),
                    exercises = bab133Stage3Part1Exercises,
                    exercisesPart1 = bab133Stage3Part1Exercises,
                    exercisesPart2 = bab133Stage3Part2Exercises
                ),
                Lesson(
                    id = "u133_l4",
                    title = "Melukai, Insiden, Pertama Kali & Bahaya",
                    subtitle = "Kosakata 伤害, 事故, 首次, dan 危害",
                    grammarNote = "Risiko & dampak: 伤害 (shānghài - melukai), 事故 (shìgù - insiden), 首次 (shǒucì - pertama kalinya), 危害 (wēihài - membahayakan).",
                    newWords = listOf(
                        Word("w133_13", "伤害", "shānghài", "Melukai / menyakiti", "Kata Kerja", "长期熬夜不仅降低效率还会严重伤害身体健康。", "Chángqī áoyè bùjǐn jiàngdī xiàolǜ hái huì yánzhòng shānghài shēntǐ jiànkāng.", "Begadang dalam jangka panjang tidak hanya menurunkan efisiensi, tetapi juga merusak kesehatan tubuh.", hskLevel = 5),
                        Word("w133_14", "事故", "shìgù", "Insiden / kecelakaan", "Kata Benda", "交警正在现场仔细调查这起交通事故的原因。", "Jiāojǐng zhèngzài xiànchǎng zǐxì diàochá zhè qǐ jiāotōng shìgù de yuányīn.", "Polisi lalu lintas sedang menyelidiki penyebab kecelakaan lalu lintas ini di lokasi.", hskLevel = 5),
                        Word("w133_15", "首次", "shǒucì", "Pertama kalinya", "Kata Keterangan", "这是我们社区首次举办急救知识免费培训班。", "Zhè shì wǒmen shèqū shǒucì jǔbàn jíjiù zhīshi miǎnfèi péixùnbān.", "Ini adalah pertama kalinya komunitas kami mengadakan kelas pelatihan pertolongan pertama gratis.", hskLevel = 5),
                        Word("w133_16", "危害", "wēihài", "Membahayakan / bahaya", "Kata Kerja", "吸烟对肺部和心血管的危害已经得到医学证实。", "Xīyān duì fèibù hé xīnxuèguǎn de wēihài yǐjīng dédào yīxué zhèngshí.", "Bahaya merokok bagi paru-paru dan pembuluh darah telah terbukti secara medis.", hskLevel = 5)
                    ),
                    exercises = bab133Stage4Part1Exercises,
                    exercisesPart1 = bab133Stage4Part1Exercises,
                    exercisesPart2 = bab133Stage4Part2Exercises
                ),
                Lesson(
                    id = "u133_l5",
                    title = "Syal, Kejadian Tak Terduga, Zat Berbahaya & Pencegahan",
                    subtitle = "Kosakata 围巾, 意外, 有害, dan 预防",
                    grammarNote = "Kewaspadaan sehari-hari: 围巾 (wéijīn - syal), 意外 (yìwài - tak terduga), 有害 (yǒuhài - berbahaya), 预防 (yùfáng - mencegah).",
                    newWords = listOf(
                        Word("w133_17", "围巾", "wéijīn", "Syal / selendang", "Kata Benda", "外面刮大风记着戴上围巾免得脖子受凉感冒。", "Wàimiàn guā dàfēng jìzhe dài shàng wéijīn miǎnde bózi shòuliáng gǎnmào.", "Di luar angin kencang, ingat pakai syal agar leher tidak kedinginan dan masuk angin.", hskLevel = 5),
                        Word("w133_18", "意外", "yìwài", "Tak terduga / kecelakaan", "Kata Benda", "平时掌握一些急救常识遇到意外时才不会慌张。", "Píngshí zhǎngwò yìxiē jíjiù chángshí yùdào yìwài shí cái búhuì huāngzhāng.", "Biasakan menguasai sedikit pengetahuan P3K agar tidak panik saat menghadapi kejadian tak terduga.", hskLevel = 5),
                        Word("w133_19", "有害", "yǒuhài", "Berbahaya / merugikan", "Kata Sifat", "废旧电池属于有害垃圾不能随便扔进普通垃圾桶。", "Fèijiù diànchí shǔyú yǒuhài lājī bùnéng suíbiàn rēng jìn pǔtōng lājītǒng.", "Baterai bekas termasuk sampah berbahaya, tidak boleh dibuang sembarangan ke tempat sampah biasa.", hskLevel = 5),
                        Word("w133_20", "预防", "yùfáng", "Pencegahan / mencegah", "Kata Kerja", "坚持锻炼和均衡饮食能有效预防多种慢性疾病。", "Jiānchí duànliàn hé jūnhéng yǐnshí néng yǒuxiào yùfáng duōzhǒng mànxìng jíbìng.", "Rutin berolahraga dan pola makan seimbang dapat efektif mencegah berbagai penyakit kronis.", hskLevel = 5)
                    ),
                    exercises = bab133Stage5Part1Exercises,
                    exercisesPart1 = bab133Stage5Part1Exercises,
                    exercisesPart2 = bab133Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_134",
            unitNumber = 134,
            title = "Siklus Hidup, Usia & Tahapan Kehidupan",
            subtitle = "Beranjak dewasa, kematangan sikap, tahap hidup, generasi, usia, dan sejarah panjang",
            bannerTitle = "Siklus Hidup & Usia",
            emoji = "",
            level = "Level 134 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u134_n1", "Dewasa, Matang & Anggota", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u134_l1"),
                PathNode("u134_n2", "Tumbuh, Seduh, Generasi & Siram", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u134_l2"),
                PathNode("u134_n3", "Tahap, Terkini, Rakyat & Nyawa", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u134_l3"),
                PathNode("u134_n4", "Nasib, Era, Usia & Keahlian", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u134_l4"),
                PathNode("u134_n5", "Tumbuh, Perpanjang, Generasi & Kuno", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u134_l5"),
                PathNode("u134_n6", "Kuis Cerita Bab 134", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u134_l1"),
                PathNode("u134_n7", "Review & Checkpoint Bab 134", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u134_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u134_l1",
                    title = "Kedewasaan, Kematangan & Anggota Keluarga",
                    subtitle = "Kosakata 成年, 成人, 成熟, dan 成员",
                    grammarNote = "Kedewasaan & peran: 成年 (chéngnián - beranjak dewasa), 成人 (chéngrén - orang dewasa), 成熟 (chéngshú - matang), 成员 (chéngyuán - anggota).",
                    newWords = listOf(
                        Word("w134_1", "成年", "chéngnián", "Beranjak dewasa", "Kata Kerja", "成年以后我们要学会为自己的选择负责。", "Chéngnián yǐhòu wǒmen yào xuéhuì wèi zìjǐ de xuǎnzé fùzé.", "Setelah beranjak dewasa, kita harus belajar bertanggung jawab atas pilihan sendiri.", hskLevel = 5),
                        Word("w134_2", "成人", "chéngrén", "Orang dewasa", "Kata Benda", "这家游泳馆同时开设了儿童班和成人班。", "Zhè jiā yóuyǒngguǎn tóngshí kāishè le értóng bān hé chéngrén bān.", "Kolam renang ini membuka kelas anak-anak sekaligus kelas orang dewasa.", hskLevel = 5),
                        Word("w134_3", "成熟", "chéngshú", "Matang / dewasa sikap", "Kata Sifat", "经历过这些事情之后他的想法变得成熟多了。", "Jīnglì guò zhèxiē shìqing zhīhòu tā de xiǎngfǎ biànde chéngshú duō le.", "Setelah mengalami semua kejadian ini, cara berpikirnya menjadi jauh lebih matang.", hskLevel = 5),
                        Word("w134_4", "成员", "chéngyuán", "Anggota", "Kata Benda", "每位家庭成员都应该互相关心彼此支持。", "Měi wèi jiātíng chéngyuán dōu yīnggāi hùxiāng guānxīn bǐcǐ zhīchí.", "Setiap anggota keluarga seharusnya saling peduli dan saling mendukung.", hskLevel = 5)
                    ),
                    exercises = bab134Stage1Part1Exercises,
                    exercisesPart1 = bab134Stage1Part1Exercises,
                    exercisesPart2 = bab134Stage1Part2Exercises
                ),
                Lesson(
                    id = "u134_l2",
                    title = "Pertumbuhan, Menyeduh, Generasi & Menyiram",
                    subtitle = "Kosakata 成长, 冲, 代, dan 浇",
                    grammarNote = "Proses sehari-hari: 成长 (chéngzhǎng - tumbuh dewasa), 冲 (chōng - menyeduh/membilas), 代 (dài - generasi/mewakili), 浇 (jiāo - menyiram).",
                    newWords = listOf(
                        Word("w134_5", "成长", "chéngzhǎng", "Tumbuh dewasa / berkembang", "Kata Kerja", "孩子在充满爱的环境里能够健康快乐地成长。", "Háizi zài chōngmǎn ài de huánjìng lǐ nénggòu jiànkāng kuàilè de chéngzhǎng.", "Anak-anak dapat tumbuh sehat dan bahagia di lingkungan yang penuh kasih sayang.", hskLevel = 5),
                        Word("w134_6", "冲", "chōng", "Menyeduh / membilas", "Kata Kerja", "早上起床后我习惯先冲一杯热咖啡提神。", "Zǎoshang qǐchuáng hòu wǒ xíguàn xiān chōng yì bēi rè kāfēi tíshén.", "Setelah bangun pagi, saya terbiasa menyeduh secangkir kopi panas dulu agar segar.", hskLevel = 5),
                        Word("w134_7", "代", "dài", "Generasi / menggantikan", "Kata Benda", "请代我向你父母转达诚挚的节日问候。", "Qǐng dài wǒ xiàng nǐ fùmǔ zhuǎndá chéngzhì de jiérì wènhòu.", "Tolong sampaikan salam hari raya yang tulus dariku kepada kedua orang tuamu.", hskLevel = 5),
                        Word("w134_8", "浇", "jiāo", "Menyiram", "Kata Kerja", "奶奶每天清晨都会给阳台上的盆栽浇水。", "Nǎinai měitiān qīngchén dōu huì gěi yángtái shàng de pénzāi jiāo shuǐ.", "Nenek setiap pagi buta selalu menyiram tanaman pot di balkon.", hskLevel = 5)
                    ),
                    exercises = bab134Stage2Part1Exercises,
                    exercisesPart1 = bab134Stage2Part1Exercises,
                    exercisesPart2 = bab134Stage2Part2Exercises
                ),
                Lesson(
                    id = "u134_l3",
                    title = "Tahap Hidup, Tahun Terakhir, Rakyat & Nyawa",
                    subtitle = "Kosakata 阶段, 近年来, 老百姓, dan 命",
                    grammarNote = "Perjalanan waktu: 阶段 (jiēduàn - tahap), 近年来 (jìnniánlái - beberapa tahun terakhir), 老百姓 (lǎobǎixìng - rakyat biasa), 命 (mìng - nyawa/nasib).",
                    newWords = listOf(
                        Word("w134_9", "阶段", "jiēduàn", "Tahap / fase", "Kata Benda", "人生的每个阶段都有值得珍惜的风景。", "Rénshēng de měi gè jiēduàn dōu yǒu zhíde zhēnxī de fēngjǐng.", "Setiap tahap kehidupan memiliki keindahan tersendiri yang patut disyukuri.", hskLevel = 5),
                        Word("w134_10", "近年来", "jìnniánlái", "Dalam beberapa tahun terakhir", "Kata Keterangan", "近年来越来越多年轻人开始重视健康饮食和锻炼。", "Jìnniánlái yuèláiyuè duō niánqīngrén kāishǐ zhòngshì jiànkāng yǐnshí hé duànliàn.", "Dalam beberapa tahun terakhir, makin banyak anak muda mulai mementingkan pola makan sehat dan olahraga.", hskLevel = 5),
                        Word("w134_11", "老百姓", "lǎobǎixìng", "Rakyat biasa / masyarakat umum", "Kata Benda", "这项惠民政策让普通老百姓的日子过得更舒心。", "Zhè xiàng huìmín zhèngcè ràng pǔtōng lǎobǎixìng de rìzi guòde gèng shūxīn.", "Kebijakan pro-rakyat ini membuat kehidupan masyarakat biasa terasa jauh lebih nyaman.", hskLevel = 5),
                        Word("w134_12", "命", "mìng", "Nyawa / nasib", "Kata Benda", "医生精湛的医术从死神手里救回了他一条命。", "Yīshēng jīngzhàn de yīshù cóng sǐshén shǒulǐ jiù huí le tā yì tiáo mìng.", "Keahlian medis dokter yang luar biasa berhasil menyelamatkan nyawanya.", hskLevel = 5)
                    ),
                    exercises = bab134Stage3Part1Exercises,
                    exercisesPart1 = bab134Stage3Part1Exercises,
                    exercisesPart2 = bab134Stage3Part2Exercises
                ),
                Lesson(
                    id = "u134_l4",
                    title = "Nasib, Era, Usia & Bidang Keahlian",
                    subtitle = "Kosakata 命运, 年代, 年纪, dan 擅长",
                    grammarNote = "Jejak usia & bakat: 命运 (mìngyùn - nasib), 年代 (niándài - era/dekade), 年纪 (niánjì - usia), 擅长 (shàncháng - mahir dalam).",
                    newWords = listOf(
                        Word("w134_13", "命运", "mìngyùn", "Nasib / takdir", "Kata Benda", "我始终相信命运掌握在自己勤劳的双手里。", "Wǒ shǐzhōng xiāngxìn mìngyùn zhǎngwò zài zìjǐ qínláo de shuāngshǒu lǐ.", "Saya selalu percaya bahwa nasib berada di genggaman tangan kita sendiri yang tekun.", hskLevel = 5),
                        Word("w134_14", "年代", "niándài", "Era / dekade", "Kata Benda", "这首经典老歌是上世纪八十年代非常流行的。", "Zhè shǒu jīngdiǎn lǎogē shì shàng shìjì bāshí niándài fēicháng liúxíng de.", "Lagu lama klasik ini sangat populer pada era tahun delapan puluhan abad lalu.", hskLevel = 5),
                        Word("w134_15", "年纪", "niánjì", "Usia / umur", "Kata Benda", "爷爷虽然上了年纪但每天依然坚持打太极拳。", "Yéye suīrán shàng le niánjì dàn měitiān yīrán jiānchí dǎ tàijíquán.", "Meskipun kakek sudah lanjut usia, beliau tetap rutin berlatih taichi setiap hari.", hskLevel = 5),
                        Word("w134_16", "擅长", "shàncháng", "Mahir / pandai dalam", "Kata Kerja", "她特别擅长烹饪各种家常菜朋友们都爱去她家吃饭。", "Tā tèbié shàncháng pēngrèn gèzhǒng jiāchángcài péngyou men dōu ài qù tā jiā chīfàn.", "Ia sangat mahir memasak aneka masakan rumahan, teman-teman suka makan di rumahnya.", hskLevel = 5)
                    ),
                    exercises = bab134Stage4Part1Exercises,
                    exercisesPart1 = bab134Stage4Part1Exercises,
                    exercisesPart2 = bab134Stage4Part2Exercises
                ),
                Lesson(
                    id = "u134_l5",
                    title = "Pertumbuhan Alami, Perpanjangan, Generasi & Sejarah",
                    subtitle = "Kosakata 生长, 延长, 一代, dan 悠久",
                    grammarNote = "Keberlanjutan: 生长 (shēngzhǎng - tumbuh), 延长 (yáncháng - memperpanjang), 一代 (yídài - satu generasi), 悠久 (yōujiǔ - bersejarah panjang).",
                    newWords = listOf(
                        Word("w134_17", "生长", "shēngzhǎng", "Tumbuh (tanaman/makhluk)", "Kata Kerja", "这种植物喜欢温暖湿润的气候生长得特别茂盛。", "Zhè zhǒng zhíwù xǐhuan wēnnuǎn shīrùn de qìhòu shēngzhǎng de tèbié màoshèng.", "Tanaman jenis ini menyukai iklim hangat dan lembap sehingga tumbuh sangat subur.", hskLevel = 5),
                        Word("w134_18", "延长", "yáncháng", "Memperpanjang", "Kata Kerja", "为了方便上班族博物馆决定周末延长开放两小时。", "Wèile fāngbiàn shàngbānzú bówùguǎn juédìng zhōumò yáncháng kāifàng liǎng xiǎoshí.", "Demi memudahkan pekerja kantoran, museum memutuskan memperpanjang jam buka dua jam saat akhir pekan.", hskLevel = 5),
                        Word("w134_19", "一代", "yídài", "Satu generasi", "Kata Benda", "年轻一代思维活跃善于运用新科技解决问题。", "Niánqīng yídài sīwéi huóyuè shànyú yùnyòng xīn kējì jiějué wèntí.", "Generasi muda berpikiran dinamis dan pandai memanfaatkan teknologi baru untuk memecahkan masalah.", hskLevel = 5),
                        Word("w134_20", "悠久", "yōujiǔ", "Bersejarah panjang / kuno", "Kata Sifat", "这座古城拥有悠久的历史和丰富的传统文化。", "Zhè zuò gǔchéng yōngyǒu yōujiǔ de lìshǐ hé fēngfù de chuántǒng wénhuà.", "Kota tua ini memiliki sejarah yang panjang dan budaya tradisional yang kaya.", hskLevel = 5)
                    ),
                    exercises = bab134Stage5Part1Exercises,
                    exercisesPart1 = bab134Stage5Part1Exercises,
                    exercisesPart2 = bab134Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_135",
            unitNumber = 135,
            title = "Tidur, Istirahat, Energi & Pemulihan Tenaga",
            subtitle = "Pemulihan stamina, kualitas tidur, insomnia, energi, dan keseimbangan istirahat",
            bannerTitle = "Tidur & Pemulihan",
            emoji = "",
            level = "Level 135 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u135_n1", "Timbang, Afrika, Pulih & Pungut", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u135_l1"),
                PathNode("u135_n2", "Energi, Rinci, Daya & Segera", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u135_l2"),
                PathNode("u135_n3", "Sepenuh Tenaga, SDM, Mitos & Misteri", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u135_l3"),
                PathNode("u135_n4", "Insomnia, Tidur, Stamina & Ekor", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u135_l4"),
                PathNode("u135_n5", "Cari, Kuat, Terletak Pada & Hingga", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u135_l5"),
                PathNode("u135_n6", "Kuis Cerita Bab 135", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u135_l1"),
                PathNode("u135_n7", "Review & Checkpoint Bab 135", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u135_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u135_l1",
                    title = "Menimbang, Afrika, Pemulihan & Memungut",
                    subtitle = "Kosakata 称, 非洲, 恢复, dan 捡",
                    grammarNote = "Aktivitas & pemulihan: 称 (chēng - menimbang/menyebut), 非洲 (Fēizhōu - Afrika), 恢复 (huīfù - pulih), 捡 (jiǎn - memungut).",
                    newWords = listOf(
                        Word("w135_1", "称", "chēng", "Menimbang / menyebut", "Kata Kerja", "请帮我称两斤新鲜的苹果和一斤香蕉。", "Qǐng bāng wǒ chēng liǎng jīn xīnxiān de píngguǒ hé yì jīn xiāngjiāo.", "Tolong timbangkan saya dua kati apel segar dan satu kati pisang.", hskLevel = 5),
                        Word("w135_2", "非洲", "Fēizhōu", "Afrika", "Kata Benda", "这部纪录片拍摄了非洲大草原上壮观的动物迁徙。", "Zhè bù jìlùpiàn pāishè le Fēizhōu dàcǎoyuán shàng zhuàngguān de dòngwù qiānxǐ.", "Film dokumenter ini merekam migrasi satwa yang megah di padang rumput Afrika.", hskLevel = 5),
                        Word("w135_3", "恢复", "huīfù", "Pulih / memulihkan", "Kata Kerja", "好好睡了一觉之后我的体力终于恢复过来了。", "Hǎohāo shuì le yí jiào zhīhòu wǒ de tǐlì zhōngyú huīfù guòlái le.", "Setelah tidur nyenyak semalam, tenagaku akhirnya pulih kembali.", hskLevel = 5),
                        Word("w135_4", "捡", "jiǎn", "Memungut", "Kata Kerja", "他在公园门口捡到一个钱包立刻交给了保安。", "Tā zài gōngyuán ménkǒu jiǎn dào yí gè qiánbāo lìkè jiāogěi le bǎoān.", "Ia memungut sebuah dompet di depan gerbang taman dan langsung menyerahkannya ke satpam.", hskLevel = 5)
                    ),
                    exercises = bab135Stage1Part1Exercises,
                    exercisesPart1 = bab135Stage1Part1Exercises,
                    exercisesPart2 = bab135Stage1Part2Exercises
                ),
                Lesson(
                    id = "u135_l2",
                    title = "Energi, Spesifik, Daya & Cepat-cepat",
                    subtitle = "Kosakata 精力, 具体, 力, dan 连忙",
                    grammarNote = "Vitalitas & respons: 精力 (jīnglì - energi), 具体 (jùtǐ - spesifik), 力 (lì - tenaga/daya), 连忙 (liánmáng - cepat-cepat).",
                    newWords = listOf(
                        Word("w135_5", "精力", "jīnglì", "Energi / semangat kerja", "Kata Benda", "保证充足睡眠才能让我们白天保持充沛的精力。", "Bǎozhèng chōngzú shuìmián cáinéng ràng wǒmen báitiān bǎochí chōngpèi de jīnglì.", "Menjamin tidur yang cukup barulah membuat kita tetap berenergi penuh di siang hari.", hskLevel = 5),
                        Word("w135_6", "具体", "jùtǐ", "Spesifik / konkret", "Kata Sifat", "关于周末郊游的具体时间和集合地点请看群通知。", "Guānyú zhōumò jiāoyóu de jùtǐ shíjiān hé jíhé dìdiǎn qǐng kàn qún tōngzhī.", "Mengenai waktu spesifik dan titik kumpul piknik akhir pekan, silakan lihat pengumuman grup.", hskLevel = 5),
                        Word("w135_7", "力", "lì", "Tenaga / daya", "Kata Benda", "他用尽全身力气终于把那个重箱子搬上了楼。", "Tā yòng jìn quánshēn lìqì zhōngyú bǎ nà gè zhòng xiāngzi bān shàng le lóu.", "Ia mengerahkan seluruh tenaganya dan akhirnya berhasil mengangkat koper berat itu ke lantai atas.", hskLevel = 5),
                        Word("w135_8", "连忙", "liánmáng", "Segera / cepat-cepat", "Kata Keterangan", "发现自己拿错了雨伞她连忙向同事道歉并归还。", "Fāxiàn zìjǐ ná cuò le yǔsǎn tā liánmáng xiàng tóngshì dàoqiàn bìng guīhuán.", "Menyadari salah mengambil payung, ia cepat-cepat meminta maaf kepada rekan kerja dan mengembalikannya.", hskLevel = 5)
                    ),
                    exercises = bab135Stage2Part1Exercises,
                    exercisesPart1 = bab135Stage2Part1Exercises,
                    exercisesPart2 = bab135Stage2Part2Exercises
                ),
                Lesson(
                    id = "u135_l3",
                    title = "Sepenuh Tenaga, Sumber Daya Manusia, Mitos & Misteri",
                    subtitle = "Kosakata 全力, 人力, 神话, dan 神秘",
                    grammarNote = "Upaya & imajinasi: 全力 (quánlì - sepenuh tenaga), 人力 (rénlì - tenaga kerja), 神话 (shénhuà - mitologi), 神秘 (shénmì - misterius).",
                    newWords = listOf(
                        Word("w135_9", "全力", "quánlì", "Sepenuh tenaga", "Kata Benda", "面对这次重要比赛全队上下都会全力以赴。", "Miànduì zhè cì zhòngyào bǐsài quánduì shàngxià dōu huì quánlì yǐfù.", "Menghadapi pertandingan penting kali ini, seluruh tim akan mengerahkan sepenuh tenaga.", hskLevel = 5),
                        Word("w135_10", "人力", "rénlì", "Tenaga kerja / SDM", "Kata Benda", "引入自动化设备后工厂大大节省了人力和时间成本。", "Yǐnrù zìdònghuà shèbèi hòu gōngchǎng dàdà jiéshěng le rénlì hé shíjiān chéngběn.", "Setelah menerapkan peralatan otomatis, pabrik sangat menghemat biaya tenaga kerja dan waktu.", hskLevel = 5),
                        Word("w135_11", "神话", "shénhuà", "Mitologi / kisah dongeng", "Kata Benda", "睡前听妈妈讲古代神话故事是我童年最甜的回忆。", "Shuìqián tīng māma jiǎng gǔdài shénhuà gùshi shì wǒ tóngnián zuì tián de huíyì.", "Mendengar ibu bercerita kisah mitologi kuno sebelum tidur adalah kenangan masa kecil termanisku.", hskLevel = 5),
                        Word("w135_12", "神秘", "shénmì", "Misterius / penuh rahasia", "Kata Sifat", "这座深山里的古老洞穴充满了神秘色彩。", "Zhè zuò shēnshān lǐ de gǔlǎo dòngxué chōngmǎn le shénmì sècǎi.", "Gua kuno di tengah pegunungan dalam ini dipenuhi nuansa misterius.", hskLevel = 5)
                    ),
                    exercises = bab135Stage3Part1Exercises,
                    exercisesPart1 = bab135Stage3Part1Exercises,
                    exercisesPart2 = bab135Stage3Part2Exercises
                ),
                Lesson(
                    id = "u135_l4",
                    title = "Insomnia, Kualitas Tidur, Stamina & Ekor",
                    subtitle = "Kosakata 失眠, 睡眠, 体力, dan 尾巴",
                    grammarNote = "Istirahat & kebugaran: 失眠 (shīmián - insomnia), 睡眠 (shuìmián - tidur), 体力 (tǐlì - stamina), 尾巴 (wěiba - ekor).",
                    newWords = listOf(
                        Word("w135_13", "失眠", "shīmián", "Insomnia / susah tidur", "Kata Kerja", "最近工作压力太大他已经连续好几晚失眠了。", "Zuìjìn gōngzuò yālì tài dà tā yǐjīng liánxù hǎo jǐ wǎn shīmián le.", "Belakangan ini tekanan kerja terlalu besar, ia sudah beberapa malam berturut-turut mengalami insomnia.", hskLevel = 5),
                        Word("w135_14", "睡眠", "shuìmián", "Tidur / kualitas tidur", "Kata Benda", "睡前少看手机听些轻音乐有助于提高睡眠质量。", "Shuìqián shǎo kàn shǒujī tīng xiē qīngyīnyuè yǒuzhùyú tígāo shuìmián zhìliàng.", "Mengurangi melihat ponsel dan mendengarkan musik lembut sebelum tidur membantu meningkatkan kualitas tidur.", hskLevel = 5),
                        Word("w135_15", "体力", "tǐlì", "Stamina / tenaga fisik", "Kata Benda", "爬山是一项非常消耗体力的户外运动要带足饮用水。", "Páshān shì yí xiàng fēicháng xiāohào tǐlì de hùwài yùndòng yào dài zú yǐnyòngshuǐ.", "Mendaki gunung adalah olahraga luar ruang yang sangat menguras stamina, harus membawa cukup air minum.", hskLevel = 5),
                        Word("w135_16", "尾巴", "wěiba", "Ekor", "Kata Benda", "小狗见到主人回家高兴得不停地摇着尾巴。", "Xiǎogǒu jiàndào zhǔrén huíjiā gāoxìng de bùtíng de yáo zhe wěiba.", "Anak anjing itu melihat pemiliknya pulang dan dengan gembira terus mengibaskan ekornya.", hskLevel = 5)
                    ),
                    exercises = bab135Stage4Part1Exercises,
                    exercisesPart1 = bab135Stage4Part1Exercises,
                    exercisesPart2 = bab135Stage4Part2Exercises
                ),
                Lesson(
                    id = "u135_l5",
                    title = "Mencari, Kuat, Terletak Pada & Hingga",
                    subtitle = "Kosakata 寻找, 有力, 在于, dan 至",
                    grammarNote = "Prinsip & rentang: 寻找 (xúnzhǎo - mencari), 有力 (yǒulì - kuat/bertenaga), 在于 (zàiyú - terletak pada), 至 (zhì - hingga).",
                    newWords = listOf(
                        Word("w135_17", "寻找", "xúnzhǎo", "Mencari", "Kata Kerja", "遇到失眠问题时要耐心寻找适合自己的放松方法。", "Yùdào shīmián wèntí shí yào nàixīn xúnzhǎo shìhé zìjǐ de fàngsōng fāngfǎ.", "Saat mengalami masalah insomnia, carilah dengan sabar cara relaksasi yang cocok untuk diri sendiri.", hskLevel = 5),
                        Word("w135_18", "有力", "yǒulì", "Kuat / bertenaga", "Kata Sifat", "这些详实的实验数据为我们的结论提供了有力支撑。", "Zhèxiē xiángshí de shíyàn shùjù wèi wǒmen de jiélùn tígōng le yǒulì zhīchēng.", "Data eksperimen yang rinci ini memberikan dukungan kuat bagi kesimpulan kami.", hskLevel = 5),
                        Word("w135_19", "在于", "zàiyú", "Terletak pada", "Kata Kerja", "生命在于运动保持规律锻炼才能拥有好身体。", "Shēngmìng zàiyú yùndòng bǎochí guīlǜ duànliàn cái néng yōngyǒu hǎo shēntǐ.", "Kehidupan terletak pada gerak; menjaga olahraga teratur barulah bisa memiliki tubuh yang sehat.", hskLevel = 5),
                        Word("w135_20", "至", "zhì", "Hingga / sampai", "Kata Depan", "本健身房周一至周日早六点到晚十点正常营业。", "Běn jiànshēnfáng zhōuyī zhì zhōurì zǎo liù diǎn dào wǎn shí diǎn zhèngcháng yíngyè.", "Pusat kebugaran ini buka normal hari Senin hingga Minggu pukul enam pagi sampai sepuluh malam.", hskLevel = 5)
                    ),
                    exercises = bab135Stage5Part1Exercises,
                    exercisesPart1 = bab135Stage5Part1Exercises,
                    exercisesPart2 = bab135Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_136",
            unitNumber = 136,
            title = "Bentang Alam, Gunung, Sungai & Samudra",
            subtitle = "Pegunungan, gua, sungai, danau, daratan, gurun pasir, dan keajaiban alam",
            bannerTitle = "Bentang Alam & Geografi",
            emoji = "",
            level = "Level 136 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u136_n1", "Penuh, Gua, Bea Cukai & Seafood", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u136_l1"),
                PathNode("u136_n2", "Penasaran, Sungai, Danau & Gunting", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u136_l2"),
                PathNode("u136_n3", "Turun-temurun, Daratan, Bertahap & Ajaib", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u136_l3"),
                PathNode("u136_n4", "Gurun, Pasir, Pegunungan & Tanah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u136_l4"),
                PathNode("u136_n5", "Menjadi, Agung, Gigit & Konsultasi", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u136_l5"),
                PathNode("u136_n6", "Kuis Cerita Bab 136", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u136_l1"),
                PathNode("u136_n7", "Review & Checkpoint Bab 136", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u136_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u136_l1",
                    title = "Lembah, Gua, Bea Cukai & Hidangan Laut",
                    subtitle = "Kosakata 充满, 洞, 海关, dan 海鲜",
                    grammarNote = "Eksplorasi & pesisir: 充满 (chōngmǎn - penuh dengan), 洞 (dòng - gua/lubang), 海关 (hǎiguān - bea cukai), 海鲜 (hǎixiān - makanan laut).",
                    newWords = listOf(
                        Word("w136_1", "充满", "chōngmǎn", "Penuh dengan", "Kata Kerja", "清晨的山谷里充满了新鲜的草木清香。", "Qīngchén de shāngǔ lǐ chōngmǎn le xīnxiān de cǎomù qīngxiāng.", "Lembah pegunungan di pagi buta dipenuhi aroma segar pepohonan dan rumput.", hskLevel = 5),
                        Word("w136_2", "洞", "dòng", "Gua / lubang", "Kata Benda", "山脚下有一个天然石洞里面夏天非常凉快。", "Shānjiǎo xià yǒu yí gè tiānrán shí dòng lǐmiàn xiàtiān fēicháng liángkuai.", "Di kaki gunung ada sebuah gua batu alami, di dalamnya sangat sejuk saat musim panas.", hskLevel = 5),
                        Word("w136_3", "海关", "hǎiguān", "Bea cukai", "Kata Benda", "入境通过海关时请提前准备好护照和申报单。", "Rùjìng tōngguò hǎiguān shí qǐng tíqián zhǔnbèi hǎo hùzhào hé shēnbàodān.", "Saat melewati bea cukai kedatangan, harap siapkan paspor dan formulir deklarasi terlebih dahulu.", hskLevel = 5),
                        Word("w136_4", "海鲜", "hǎixiān", "Makanan laut / seafood", "Kata Benda", "这座海滨城市的夜市海鲜既新鲜又实惠。", "Zhè zuò hǎibīn chéngshì de yèshì hǎixiān jì xīnxiān yòu shíhuì.", "Makanan laut di pasar malam kota pesisir ini segar sekaligus terjangkau harganya.", hskLevel = 5)
                    ),
                    exercises = bab136Stage1Part1Exercises,
                    exercisesPart1 = bab136Stage1Part1Exercises,
                    exercisesPart2 = bab136Stage1Part2Exercises
                ),
                Lesson(
                    id = "u136_l2",
                    title = "Rasa Ingin Tahu, Sungai, Danau & Menggunting",
                    subtitle = "Kosakata 好奇, 河流, 湖, dan 剪",
                    grammarNote = "Perairan darat: 好奇 (hàoqí - penasaran), 河流 (héliú - sungai), 湖 (hú - danau), 剪 (jiǎn - menggunting).",
                    newWords = listOf(
                        Word("w136_5", "好奇", "hàoqí", "Penasaran / ingin tahu", "Kata Sifat", "孩子们对大自然的一切现象都充满了好奇。", "Háizi men duì dàzìrán de yíqiè xiànxiàng dōu chōngmǎn le hàoqí.", "Anak-anak selalu penuh rasa ingin tahu terhadap segala fenomena alam.", hskLevel = 5),
                        Word("w136_6", "河流", "héliú", "Sungai / aliran sungai", "Kata Benda", "这条绵长的河流滋养了两岸肥沃的农田。", "Zhè tiáo miáncháng de héliú zīyǎng le liǎngàn féiwò de nóngtián.", "Aliran sungai yang panjang ini mengairi lahan pertanian subur di kedua sisinya.", hskLevel = 5),
                        Word("w136_7", "湖", "hú", "Danau", "Kata Benda", "微风吹过平静的湖面泛起一层层细小的波纹。", "Wēifēng chuī guò píngjìng de hú miàn fànqǐ yì céng céng xìxiǎo de bōwén.", "Angin sepoi-sepoi bertiup melintasi permukaan danau yang tenang dan menimbulkan riak kecil.", hskLevel = 5),
                        Word("w136_8", "剪", "jiǎn", "Menggunting / memotong", "Kata Kerja", "周末我打算去附近理发店剪一个清爽的短发。", "Zhōumò wǒ dǎsuàn qù fùjìn lǐfàdiàn jiǎn yí gè qīngshuǎng de duǎnfà.", "Akhir pekan ini saya berencana pergi ke salon dekat rumah untuk memotong rambut pendek yang rapi.", hskLevel = 5)
                    ),
                    exercises = bab136Stage2Part1Exercises,
                    exercisesPart1 = bab136Stage2Part1Exercises,
                    exercisesPart2 = bab136Stage2Part2Exercises
                ),
                Lesson(
                    id = "u136_l3",
                    title = "Kisah Turun-temurun, Daratan, Bertahap & Keajaiban",
                    subtitle = "Kosakata 流传, 陆地, 陆续, dan 奇迹",
                    grammarNote = "Fenomena alam & sejarah: 流传 (liúchuán - turun-temurun), 陆地 (lùdì - daratan), 陆续 (lùxù - satu per satu), 奇迹 (qíjì - keajaiban).",
                    newWords = listOf(
                        Word("w136_9", "流传", "liúchuán", "Tersebar turun-temurun", "Kata Kerja", "这个动人的民间传说在当地流传了几百年。", "Zhè gè dòngrén de mínjiān chuánshuō zài dāngdì liúchuán le jǐ bǎi nián.", "Legenda rakyat yang menyentuh ini telah tersebar turun-temurun di daerah setempat selama ratusan tahun.", hskLevel = 5),
                        Word("w136_10", "陆地", "lùdì", "Daratan", "Kata Benda", "地球表面海洋面积远大于陆地面积。", "Dìqiú biǎomiàn hǎiyáng miànjī yuǎn dàyú lùdì miànjī.", "Luas lautan di permukaan bumi jauh lebih besar daripada luas daratan.", hskLevel = 5),
                        Word("w136_11", "陆续", "lùxù", "Satu per satu / bertahap", "Kata Keterangan", "八点半左右参加会议的代表们陆续走进会场。", "Bādiǎn bàn zuǒyòu cānjiā huìyì de dàibiǎo men lùxù zǒujìn huìchǎng.", "Sekitar pukul setengah sembilan, para delegasi rapat masuk ke aula satu per satu.", hskLevel = 5),
                        Word("w136_12", "奇迹", "qíjì", "Keajaiban", "Kata Benda", "在干旱的沙漠里种出成片绿洲真是了不起的奇迹。", "Zài gānhàn de shāmò lǐ zhòng chū chéngpiàn lǜzhōu zhēnshì liǎobuqǐ de qíjì.", "Menanam hamparan oasis hijau di tengah gurun kering sungguh sebuah keajaiban luar biasa.", hskLevel = 5)
                    ),
                    exercises = bab136Stage3Part1Exercises,
                    exercisesPart1 = bab136Stage3Part1Exercises,
                    exercisesPart2 = bab136Stage3Part2Exercises
                ),
                Lesson(
                    id = "u136_l4",
                    title = "Gurun, Pasir, Daerah Pegunungan & Tanah",
                    subtitle = "Kosakata 沙漠, 沙子, 山区, dan 土地",
                    grammarNote = "Bentang darat: 沙漠 (shāmò - gurun pasir), 沙子 (shāzi - pasir), 山区 (shānqū - daerah pegunungan), 土地 (tǔdì - tanah/lahan).",
                    newWords = listOf(
                        Word("w136_13", "沙漠", "shāmò", "Gurun pasir", "Kata Benda", "沙漠地区白天非常炎热夜晚气温却降得很低。", "Shāmò dìqū báitiān fēicháng yánrè yèwǎn qìwēn què jiàngde hěn dī.", "Di wilayah gurun pasir, siang hari sangat terik, tetapi malam hari suhunya turun sangat rendah.", hskLevel = 5),
                        Word("w136_14", "沙子", "shāzi", "Pasir", "Kata Benda", "孩子们在海滩上用细软的沙子堆出一座小城堡。", "Háizi men zài hǎitān shàng yòng xìruǎn de shāzi duī chū yí zuò xiǎo chéngbǎo.", "Anak-anak di pantai menggunakan pasir halus untuk membangun sebuah istana kecil.", hskLevel = 5),
                        Word("w136_15", "山区", "shānqū", "Daerah pegunungan", "Kata Benda", "新修的公路让偏远山区的农产品顺利运进了城市。", "Xīn xiū de gōnglù ràng piānyuǎn shānqū de nóngchǎnpǐn shùnlì yùn jìn le chéngshì.", "Jalan raya yang baru dibangun membuat hasil bumi daerah pegunungan terpencil lancar dikirim ke kota.", hskLevel = 5),
                        Word("w136_16", "土地", "tǔdì", "Tanah / lahan", "Kata Benda", "农民伯伯辛勤耕种着这片肥沃的土地。", "Nóngmín bóbo xīnqín gēngzhòng zhe zhè piàn féiwò de tǔdì.", "Paman petani dengan tekun menggarap lahan tanah yang subur ini.", hskLevel = 5)
                    ),
                    exercises = bab136Stage4Part1Exercises,
                    exercisesPart1 = bab136Stage4Part1Exercises,
                    exercisesPart2 = bab136Stage4Part2Exercises
                ),
                Lesson(
                    id = "u136_l5",
                    title = "Menjadi, Keagungan, Menggigit & Konsultasi",
                    subtitle = "Kosakata 为, 伟大, 咬, dan 咨询",
                    grammarNote = "Ekspresi & interaksi: 为 (wéi - menjadi/sebagai), 伟大 (wěidà - agung/mulia), 咬 (yǎo - menggigit), 咨询 (zīxún - berkonsultasi).",
                    newWords = listOf(
                        Word("w136_17", "为", "wéi", "Menjadi / sebagai", "Kata Kerja", "这座国家公园被评为全国最美自然景区之一。", "Zhè zuò guójiā gōngyuán bèi píng wéi quánguó zuì měi zìrán jǐngqū zhīyī.", "Taman nasional ini dinobatkan sebagai salah satu kawasan wisata alam terindah di seluruh negeri.", hskLevel = 5),
                        Word("w136_18", "伟大", "wěidà", "Agung / hebat / mulia", "Kata Sifat", "大自然的鬼斧神工创造了许多伟大的地理奇观。", "Dàzìrán de guǐfǔshéngōng chuàngzào le xǔduō wěidà de dìlǐ qíguān.", "Keajaiban karya alam telah menciptakan banyak keajaiban geografis yang agung.", hskLevel = 5),
                        Word("w136_19", "咬", "yǎo", "Menggigit", "Kata Kerja", "夏天晚上去湖边纳凉要喷防蚊液免得被蚊子咬。", "Xiàtiān wǎnshang qù hú biān nàliáng yào pēn fángwényè miǎnde bèi wénzi yǎo.", "Malam musim panas saat bersantai di tepi danau, semprotkan losion antinyamuk agar tidak digigit nyamuk.", hskLevel = 5),
                        Word("w136_20", "咨询", "zīxún", "Berkonsultasi", "Kata Kerja", "关于登山路线和天气情况您可以随时打电话咨询。", "Guānyú dēngshān lùxiàn hé tiānqì qíngkuàng nín kěyǐ suíshí dǎ diànhuà zīxún.", "Mengenai rute pendakian dan kondisi cuaca, Anda dapat menelepon kapan saja untuk berkonsultasi.", hskLevel = 5)
                    ),
                    exercises = bab136Stage5Part1Exercises,
                    exercisesPart1 = bab136Stage5Part1Exercises,
                    exercisesPart2 = bab136Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_137",
            unitNumber = 137,
            title = "Cuaca, Iklim, Musim & Fenomena Langit",
            subtitle = "Hujan badai, suhu menghangat, langit, kabut, air hujan, dan menjaga kehangatan",
            bannerTitle = "Cuaca & Langit",
            emoji = "",
            level = "Level 137 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u137_n1", "Badai, Tunggu, Baterai & Digital", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u137_l1"),
                PathNode("u137_n2", "Kuartal, Cerita, Bintang & Bagaimana", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u137_l2"),
                PathNode("u137_n3", "Menghangat, Penjuru, Sekitar & Langit", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u137_l3"),
                PathNode("u137_n4", "Angkasa, Tak Terbatas, Kabut & Simbol", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u137_l4"),
                PathNode("u137_n5", "Es Krim, Dengan, Hujan & Masuk Angin", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u137_l5"),
                PathNode("u137_n6", "Kuis Cerita Bab 137", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u137_l1"),
                PathNode("u137_n7", "Review & Checkpoint Bab 137", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u137_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u137_l1",
                    title = "Hujan Badai, Menunggu, Baterai & Versi Digital",
                    subtitle = "Kosakata 暴雨, 等候, 电池, dan 电子版",
                    grammarNote = "Cuaca & perlengkapan: 暴雨 (bàoyǔ - hujan badai), 等候 (děnghòu - menunggu), 电池 (diànchí - baterai), 电子版 (diànzǐbǎn - versi digital).",
                    newWords = listOf(
                        Word("w137_1", "暴雨", "bàoyǔ", "Hujan badai / deras", "Kata Benda", "气象台发布暴雨预警提醒市民尽量减少外出。", "Qìxiàngtái fābù bàoyǔ yùjǐng tíxǐng shìmín jǐnliàng jiǎnshǎo wàichū.", "Badan meteorologi merilis peringatan hujan badai dan mengingatkan warga agar mengurangi aktivitas di luar.", hskLevel = 5),
                        Word("w137_2", "等候", "děnghòu", "Menunggu", "Kata Kerja", "请在大厅休息区稍作等候工作人员马上来叫您。", "Qǐng zài dàtīng xiūxiqū shāozuò děnghòu gōngzuòrényuán mǎshàng lái jiào nín.", "Silakan menunggu sebentar di area istirahat lobi, petugas akan segera memanggil Anda.", hskLevel = 5),
                        Word("w137_3", "电池", "diànchí", "Baterai", "Kata Benda", "手机电池电量快用完了赶快找插座充会儿电。", "Shǒujī diànchí diànliàng kuài yòngwán le gǎnkuài zhǎo chāzuò chōng huìr diàn.", "Daya baterai ponsel hampir habis, cepat cari stopkontak untuk mengisi daya sebentar.", hskLevel = 5),
                        Word("w137_4", "电子版", "diànzǐbǎn", "Versi elektronik / digital", "Kata Benda", "为了节约纸张这次会议材料全都提供电子版。", "Wèile jiéyuē zhǐzhāng zhè cì huìyì cáiliào quándōu tígōng diànzǐbǎn.", "Demi menghemat kertas, seluruh materi rapat kali ini disediakan dalam versi digital.", hskLevel = 5)
                    ),
                    exercises = bab137Stage1Part1Exercises,
                    exercisesPart1 = bab137Stage1Part1Exercises,
                    exercisesPart2 = bab137Stage1Part2Exercises
                ),
                Lesson(
                    id = "u137_l2",
                    title = "Kuartal, Menuturkan, Selebritas & Bagaimana",
                    subtitle = "Kosakata 季度, 讲述, 明星, dan 如何",
                    grammarNote = "Waktu & narasi: 季度 (jìdù - kuartal), 讲述 (jiǎngshù - menceritakan), 明星 (míngxīng - selebritas), 如何 (rúhé - bagaimana).",
                    newWords = listOf(
                        Word("w137_5", "季度", "jìdù", "Kuartal / triwulan", "Kata Benda", "这个季度的销售业绩比去年同期增长了不少。", "Zhè gè jìdù de xiāoshòu yèjì bǐ qùnián tóngqī zēngzhǎng le bùshǎo.", "Kinerja penjualan kuartal ini meningkat cukup banyak dibanding periode sama tahun lalu.", hskLevel = 5),
                        Word("w137_6", "讲述", "jiǎngshù", "Menceritakan / menuturkan", "Kata Kerja", "这本书生动讲述了一位气象学者的科研故事。", "Zhè běn shū shēngdòng jiǎngshù le yí wèi qìxiàng xuézhě de kēyán gùshi.", "Buku ini menuturkan dengan hidup kisah penelitian seorang ilmuwan meteorologi.", hskLevel = 5),
                        Word("w137_7", "明星", "míngxīng", "Bintang / selebritas", "Kata Benda", "那位公益明星经常号召粉丝一起参与植树活动。", "Nà wèi gōngyì míngxīng jīngcháng hàozhào fěnsī yìqǐ cānyù zhíshù huódòng.", "Selebritas peduli sosial itu sering mengajak penggemarnya ikut kegiatan menanam pohon.", hskLevel = 5),
                        Word("w137_8", "如何", "rúhé", "Bagaimana", "Kata Ganti", "无论明天天气如何我们都按原定计划出发。", "Wúlùn míngtiān tiānqì rúhé wǒmen dōu àn yuándìng jìhuà chūfā.", "Bagaimanapun cuaca besok, kita tetap berangkat sesuai rencana semula.", hskLevel = 5)
                    ),
                    exercises = bab137Stage2Part1Exercises,
                    exercisesPart1 = bab137Stage2Part1Exercises,
                    exercisesPart2 = bab137Stage2Part2Exercises
                ),
                Lesson(
                    id = "u137_l3",
                    title = "Suhu Menghangat, Segala Penjuru, Sekeliling & Langit",
                    subtitle = "Kosakata 升温, 四处, 四周, dan 天空",
                    grammarNote = "Perubahan cuaca & ruang: 升温 (shēngwēn - suhu naik), 四处 (sìchù - ke mana-mana), 四周 (sìzhōu - sekeliling), 天空 (tiānkōng - langit).",
                    newWords = listOf(
                        Word("w137_9", "升温", "shēngwēn", "Suhu naik / menghangat", "Kata Kerja", "天气预报说下周开始明显升温大家可以换春装了。", "Tiānqì yùbào shuō xiàzhōu kāishǐ míngxiǎn shēngwēn dàjiā kěyǐ huàn chūnzhuāng le.", "Prakiraan cuaca mengatakan minggu depan suhu naik cukup terasa, semua orang bisa ganti baju musim semi.", hskLevel = 5),
                        Word("w137_10", "四处", "sìchù", "Ke mana-mana / segala penjuru", "Kata Keterangan", "春天来了公园里四处都是鸟语花香的景象。", "Chūntiān lái le gōngyuán lǐ sìchù dōu shì niǎoyǔhuāxiāng de jǐngxiàng.", "Musim semi telah tiba, di segala penjuru taman dipenuhi kicau burung dan harum bunga.", hskLevel = 5),
                        Word("w137_11", "四周", "sìzhōu", "Sekeliling / sekitar", "Kata Benda", "这座安静的小村庄四周环绕着郁郁葱葱的青山。", "Zhè zuò ānjìng de xiǎo cūnzhuāng sìzhōu huánrào zhe yùyùcōngcōng de qīngshān.", "Desa kecil yang tenang ini dikelilingi pegunungan hijau yang rimbun di sekelilingnya.", hskLevel = 5),
                        Word("w137_12", "天空", "tiānkōng", "Langit", "Kata Benda", "暴雨过后天空格外蔚蓝东边还挂着一道彩虹。", "Bàoyǔ guòhòu tiānkōng géwài wèilán dōngbiān hái guàzhe yí dào cǎihóng.", "Setelah hujan badai, langit tampak luar biasa biru dan di timur terbentang sebuah pelangi.", hskLevel = 5)
                    ),
                    exercises = bab137Stage3Part1Exercises,
                    exercisesPart1 = bab137Stage3Part1Exercises,
                    exercisesPart2 = bab137Stage3Part2Exercises
                ),
                Lesson(
                    id = "u137_l4",
                    title = "Di Langit, Tak Terbatas, Kabut & Simbol",
                    subtitle = "Kosakata 天上, 无限, 雾, dan 象征",
                    grammarNote = "Fenomena langit: 天上 (tiānshàng - di langit), 无限 (wúxiàn - tak terbatas), 雾 (wù - kabut), 象征 (xiàngzhēng - melambangkan).",
                    newWords = listOf(
                        Word("w137_13", "天上", "tiānshàng", "Di langit / di angkasa", "Kata Benda", "中秋节晚上天上的月亮又圆又亮像银盘一样。", "Zhōngqiūjié wǎnshang tiānshàng de yuèliang yòu yuán yòu liàng xiàng yínpán yíyàng.", "Malam Festival Pertengahan Musim Gugur, bulan di langit bulat dan terang seperti piring perak.", hskLevel = 5),
                        Word("w137_14", "无限", "wúxiàn", "Tak terbatas", "Kata Sifat", "广阔的宇宙和未知的自然蕴藏着无限的奥秘。", "Guǎngkuò de yǔzhòu hé wèizhī de zìrán yùncáng zhe wúxiàn de àomì.", "Alam semesta yang luas dan alam yang belum terjelajahi menyimpan misteri tak terbatas.", hskLevel = 5),
                        Word("w137_15", "雾", "wù", "Kabut", "Kata Benda", "今天早晨起了大雾路上开车一定要开雾灯慢行。", "Jīntiān zǎochen qǐ le dà wù lùshàng kāichē yídìng yào kāi wùdēng mànxíng.", "Pagi ini turun kabut tebal, saat menyetir di jalan wajib menyalakan lampu kabut dan melaju pelan.", hskLevel = 5),
                        Word("w137_16", "象征", "xiàngzhēng", "Melambangkan / simbol", "Kata Kerja", "洁白的鸽子和橄榄枝往往象征着世界和平与友谊。", "Jiébái de gēzi hé gǎnlǎnzhī wǎngwǎng xiàngzhēng zhe shìjiè hépíng yǔ yǒuyì.", "Merpati putih dan ranting zaitun sering melambangkan perdamaian dan persahabatan dunia.", hskLevel = 5)
                    ),
                    exercises = bab137Stage4Part1Exercises,
                    exercisesPart1 = bab137Stage4Part1Exercises,
                    exercisesPart2 = bab137Stage4Part2Exercises
                ),
                Lesson(
                    id = "u137_l5",
                    title = "Es Krim, Dengan, Air Hujan & Masuk Angin",
                    subtitle = "Kosakata 雪糕, 以, 雨水, dan 着凉",
                    grammarNote = "Musim & kesehatan: 雪糕 (xuěgāo - es krim batang), 以 (yǐ - dengan/agar), 雨水 (yǔshuǐ - air hujan), 着凉 (zháoliáng - masuk angin).",
                    newWords = listOf(
                        Word("w137_17", "雪糕", "xuěgāo", "Es krim batang", "Kata Benda", "盛夏午后吃一根冰凉的绿豆雪糕真是太解暑了。", "Shèngxià wǔhòu chī yì gēn bīngliáng de lǜdòu xuěgāo zhēnshì tài jiěshǔ le.", "Siang terik musim panas makan sebatang es krim kacang hijau dingin sungguh menyegarkan.", hskLevel = 5),
                        Word("w137_18", "以", "yǐ", "Dengan / menggunakan / agar", "Kata Depan", "这座生态公园以保护原生湿地和候鸟栖息地为主。", "Zhè zuò shēngtài gōngyuán yǐ bǎohù yuánshēng shīdì hé hòuniǎo qīxīdì wéizhǔ.", "Taman ekologi ini berfokus pada pelestarian lahan basah alami dan habitat burung migran.", hskLevel = 5),
                        Word("w137_19", "雨水", "yǔshuǐ", "Air hujan", "Kata Benda", "今年春天雨水充沛田里的庄稼长得格外茁壮。", "Jīnnián chūntiān yǔshuǐ chōngpèi tián lǐ de zhuāngjia zhǎng de géwài zhuózhuàng.", "Musim semi tahun ini air hujan melimpah sehingga tanaman di ladang tumbuh sangat subur.", hskLevel = 5),
                        Word("w137_20", "着凉", "zháoliáng", "Masuk angin / kedinginan", "Kata Kerja", "晚上睡觉记得盖好被子别踢被子免得着凉感冒。", "Wǎnshang shuìjiào jìde gài hǎo bèizi bié tī bèizi miǎnde zháoliáng gǎnmào.", "Saat tidur malam ingat pakai selimut dengan baik, jangan ditendang agar tidak masuk angin dan flu.", hskLevel = 5)
                    ),
                    exercises = bab137Stage5Part1Exercises,
                    exercisesPart1 = bab137Stage5Part1Exercises,
                    exercisesPart2 = bab137Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_138",
            unitNumber = 138,
            title = "Flora, Hutan, Pertanian & Dunia Tumbuhan",
            subtitle = "Pepohonan, benih, pertanian, varietas tanaman, makhluk hidup, dan bercocok tanam",
            bannerTitle = "Flora & Pertanian",
            emoji = "",
            level = "Level 138 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u138_n1", "Begadang, Seru, Mendasar & Donasi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u138_l1"),
                PathNode("u138_n2", "Puas, Asing, Kayu & Petani", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u138_l2"),
                PathNode("u138_n3", "Pertanian, Varietas, Begitu & Biologi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u138_l3"),
                PathNode("u138_n4", "Shio, Pepohonan, Segera & Kabupaten", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u138_l4"),
                PathNode("u138_n5", "Peluk, Jenis, Benih & Menanam", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u138_l5"),
                PathNode("u138_n6", "Kuis Cerita Bab 138", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u138_l1"),
                PathNode("u138_n7", "Review & Checkpoint Bab 138", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u138_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u138_l1",
                    title = "Begadang, Mendebarkan, Mendasar & Menyumbang",
                    subtitle = "Kosakata 熬夜, 刺激, 根本, dan 捐",
                    grammarNote = "Kebiasaan & kepedulian: 熬夜 (áoyè - begadang), 刺激 (cìjī - mendebarkan), 根本 (gēnběn - mendasar/sama sekali), 捐 (juān - menyumbang).",
                    newWords = listOf(
                        Word("w138_1", "熬夜", "áoyè", "Begadang", "Kata Kerja", "明天还要早起去果园采摘今晚千万别熬夜了。", "Míngtiān háiyào zǎoqǐ qù guǒyuán cǎizhāi jīnwǎn qiānwàn bié áoyè le.", "Besok masih harus bangun pagi pergi memetik buah di kebun, malam ini jangan sampai begadang.", hskLevel = 5),
                        Word("w138_2", "刺激", "cìjī", "Merangsang / mendebarkan", "Kata Sifat", "坐过山车虽然很刺激但心脏不好的人不宜尝试。", "Zuò guòshānchē suīrán hěn cìjī dàn xīnzàng bùhǎo de rén bùyí chángshì.", "Naik roller coaster memang sangat mendebarkan, tetapi orang yang lemah jantung sebaiknya tidak mencoba.", hskLevel = 5),
                        Word("w138_3", "根本", "gēnběn", "Mendasar / sama sekali", "Kata Keterangan", "保护森林植被是改善当地生态的根本办法。", "Bǎohù sēnlín zhíbèi shì gǎishàn dāngdì shēngtài de gēnběn bànfǎ.", "Melindungi vegetasi hutan adalah cara mendasar untuk memperbaiki ekologi setempat.", hskLevel = 5),
                        Word("w138_4", "捐", "juān", "Menyumbang / mendonasikan", "Kata Kerja", "很多爱心人士为偏远山区捐了几千棵树苗。", "Hěnduō àixīn rénshì wèi piānyuǎn shānqū juān le jǐ qiān kē shùmiáo.", "Banyak dermawan menyumbangkan beberapa ribu bibit pohon untuk daerah pegunungan terpencil.", hskLevel = 5)
                    ),
                    exercises = bab138Stage1Part1Exercises,
                    exercisesPart1 = bab138Stage1Part1Exercises,
                    exercisesPart2 = bab138Stage1Part2Exercises
                ),
                Lesson(
                    id = "u138_l2",
                    title = "Kepuasan, Asing, Kayu & Petani",
                    subtitle = "Kosakata 满足, 陌生, 木头, dan 农民",
                    grammarNote = "Kehidupan agraris: 满足 (mǎnzú - puas/memenuhi), 陌生 (mòshēng - asing), 木头 (mùtou - kayu), 农民 (nóngmín - petani).",
                    newWords = listOf(
                        Word("w138_5", "满足", "mǎnzú", "Puas / memenuhi", "Kata Kerja", "这片农场生产的有机蔬菜能满足全县的需求。", "Zhè piàn nóngchǎng shēngchǎn de yǒujī shūcài néng mǎnzú quán xiàn de xūqiú.", "Sayuran organik yang dihasilkan kebun ini mampu memenuhi kebutuhan seluruh kabupaten.", hskLevel = 5),
                        Word("w138_6", "陌生", "mòshēng", "Asing / tidak dikenal", "Kata Sifat", "刚来到一座陌生的城市时难免会感到有些孤单。", "Gāng láidào yí zuò mòshēng de chéngshì shí nánmiǎn huì gǎndào yǒuxiē gūdān.", "Saat baru tiba di kota yang asing, wajar jika terkadang merasa sedikit kesepian.", hskLevel = 5),
                        Word("w138_7", "木头", "mùtou", "Kayu", "Kata Benda", "这张结实的餐桌是爷爷用天然木头亲手做的。", "Zhè zhāng jiēshi de cānzhuō shì yéye yòng tiānrán mùtou qīnshǒu zuò de.", "Meja makan yang kokoh ini dibuat sendiri oleh kakek dari kayu alami.", hskLevel = 5),
                        Word("w138_8", "农民", "nóngmín", "Petani", "Kata Benda", "秋天稻谷金黄农民们脸上洋溢着丰收的喜悦。", "Qiūtiān dàogǔ jīnhuáng nóngmín men liǎn shàng yángyì zhe fēngshōu de xǐyuè.", "Di musim gugur padi menguning keemasan, wajah para petani memancarkan sukacita panen raya.", hskLevel = 5)
                    ),
                    exercises = bab138Stage2Part1Exercises,
                    exercisesPart1 = bab138Stage2Part1Exercises,
                    exercisesPart2 = bab138Stage2Part2Exercises
                ),
                Lesson(
                    id = "u138_l3",
                    title = "Pertanian, Varietas, Demikian & Makhluk Hidup",
                    subtitle = "Kosakata 农业, 品种, 如此, dan 生物",
                    grammarNote = "Ekosistem & agronomi: 农业 (nóngyè - pertanian), 品种 (pǐnzhǒng - varietas), 如此 (rúcǐ - demikian), 生物 (shēngwù - makhluk hidup).",
                    newWords = listOf(
                        Word("w138_9", "农业", "nóngyè", "Pertanian", "Kata Benda", "现代农业科技大大提高了粮食的产量与品质。", "Xiàndài nóngyè kējì dàdà tígāo le liángshi de chǎnliàng yǔ pǐnzhì.", "Teknologi pertanian modern sangat meningkatkan hasil panen dan kualitas pangan.", hskLevel = 5),
                        Word("w138_10", "品种", "pǐnzhǒng", "Varietas / jenis unggulan", "Kata Benda", "农业专家培育出一种既耐旱又高产的水稻新品种。", "Nóngyè zhuānjiā péiyù chū yì zhǒng jì nàihàn yòu gāochǎn de shuǐdào xīn pǐnzhǒng.", "Para ahli pertanian mengembangkan varietas padi baru yang tahan kering sekaligus berproduksi tinggi.", hskLevel = 5),
                        Word("w138_11", "如此", "rúcǐ", "Demikian / sebegitu", "Kata Ganti", "我从未见过如此壮观的原始森林景色。", "Wǒ cóngwèi jiànguò rúcǐ zhuàngguān de yuánshǐ sēnlín jǐngsè.", "Saya belum pernah melihat pemandangan hutan purba yang sedemikian megah.", hskLevel = 5),
                        Word("w138_12", "生物", "shēngwù", "Makhluk hidup / biologi", "Kata Benda", "热带雨林为无数珍稀生物提供了温暖的家园。", "Rèdài yǔlín wèi wúshù zhēnxī shēngwù tígōng le wēnnuǎn de jiāyuán.", "Hutan hujan tropis menyediakan rumah yang hangat bagi tak terhitung makhluk hidup langka.", hskLevel = 5)
                    ),
                    exercises = bab138Stage3Part1Exercises,
                    exercisesPart1 = bab138Stage3Part1Exercises,
                    exercisesPart2 = bab138Stage3Part2Exercises
                ),
                Lesson(
                    id = "u138_l4",
                    title = "Shio, Pepohonan, Kemudian & Kabupaten",
                    subtitle = "Kosakata 生肖, 树木, 随后, dan 县",
                    grammarNote = "Alam & wilayah: 生肖 (shēngxiào - shio), 树木 (shùmù - pepohonan), 随后 (suíhòu - segera setelahnya), 县 (xiàn - kabupaten).",
                    newWords = listOf(
                        Word("w138_13", "生肖", "shēngxiào", "Shio / zodiak Tionghoa", "Kata Benda", "中国传统文化中有十二生肖你知道自己属什么吗。", "Zhōngguó chuántǒng wénhuà zhōng yǒu shíèr shēngxiào nǐ zhīdào zìjǐ shǔ shénme ma.", "Dalam budaya tradisional Tiongkok ada dua belas shio, tahukah kamu apa shiomu?", hskLevel = 5),
                        Word("w138_14", "树木", "shùmù", "Pepohonan", "Kata Benda", "道路两旁高大茂盛的树木为行人挡住了烈日。", "Dàolù liǎngpáng gāodà màoshèng de shùmù wèi xíngrén dǎngzhù le lièrì.", "Pepohonan tinggi dan rimbun di kedua sisi jalan meneduhkan pejalan kaki dari terik matahari.", hskLevel = 5),
                        Word("w138_15", "随后", "suíhòu", "Kemudian / segera setelahnya", "Kata Keterangan", "向导先介绍了森林路线随后带领大家沿着小路出发。", "Xiàngdǎo xiān jièshào le sēnlín lùxiàn suíhòu dàilǐng dàjiā yánzhe xiǎolù chūfā.", "Pemandu menjelaskan rute hutan terlebih dahulu, kemudian memimpin rombongan berangkat menyusuri jalan setapak.", hskLevel = 5),
                        Word("w138_16", "县", "xiàn", "Kabupaten", "Kata Benda", "我们县盛产优质茶叶每年春天都吸引很多客商。", "Wǒmen xiàn shèngchǎn yōuzhì cháyè měinián chūntiān dōu xīyǐn hěnduō kèshāng.", "Kabupaten kami kaya akan daun teh berkualitas tinggi dan setiap musim semi menarik banyak pedagang.", hskLevel = 5)
                    ),
                    exercises = bab138Stage4Part1Exercises,
                    exercisesPart1 = bab138Stage4Part1Exercises,
                    exercisesPart2 = bab138Stage4Part2Exercises
                ),
                Lesson(
                    id = "u138_l5",
                    title = "Memeluk Alam, Jenis, Benih & Bercocok Tanam",
                    subtitle = "Kosakata 拥抱, 种类, 种子, dan 种植",
                    grammarNote = "Menanam & flora: 拥抱 (yōngbào - memeluk), 种类 (zhǒnglèi - jenis), 种子 (zhǒngzi - benih), 种植 (zhòngzhí - menanam).",
                    newWords = listOf(
                        Word("w138_17", "拥抱", "yōngbào", "Memeluk", "Kata Kerja", "周末走出城市去郊外拥抱大自然真是太放松了。", "Zhōumò zǒuchū chéngshì qù jiāowài yōngbào dàzìrán zhēnshì tài fàngsōng le.", "Akhir pekan keluar dari kota menuju pinggiran untuk memeluk alam sungguh sangat menenangkan.", hskLevel = 5),
                        Word("w138_18", "种类", "zhǒnglèi", "Jenis / macam", "Kata Benda", "这座植物园里收集了上千种不同种类的花草。", "Zhè zuò zhíwùyuán lǐ shōují le shàng qiān zhǒng bùtóng zhǒnglèi de huācǎo.", "Kebun raya ini mengoleksi ribuan jenis tanaman hias dan bunga yang berbeda.", hskLevel = 5),
                        Word("w138_19", "种子", "zhǒngzi", "Benih / biji", "Kata Benda", "春天播下一颗小小的种子秋天就会收获希望。", "Chūntiān bō xià yì kē xiǎoxiǎo de zhǒngzi qiūtiān jiù huì shōuhuò xīwàng.", "Menabur sebutir benih kecil di musim semi, pada musim gugur akan menuai harapan.", hskLevel = 5),
                        Word("w138_20", "种植", "zhòngzhí", "Menanam / bercocok tanam", "Kata Kerja", "这片山坡气候温和非常适合种植高山绿茶。", "Zhè piàn shānpō qìhòu wēnhé fēicháng shìhé zhòngzhí gāoshān lǜchá.", "Lereng bukit ini beriklim sejuk dan sangat cocok untuk menanam teh hijau pegunungan.", hskLevel = 5)
                    ),
                    exercises = bab138Stage5Part1Exercises,
                    exercisesPart1 = bab138Stage5Part1Exercises,
                    exercisesPart2 = bab138Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_139",
            unitNumber = 139,
            title = "Fauna, Satwa Liar & Hewan Peliharaan",
            subtitle = "Serangga, hewan peliharaan, gajah, monyet, kupu-kupu, ular, dan fenomena alam",
            bannerTitle = "Fauna & Satwa",
            emoji = "",
            level = "Level 139 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u139_n1", "Hindari, Ulat, Peliharaan & Eksis", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u139_l1"),
                PathNode("u139_n2", "Gajah, Monyet, Kupu-kupu & Lebar", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u139_l2"),
                PathNode("u139_n3", "Serangga, Lincah, Jins & Wafat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u139_l3"),
                PathNode("u139_n4", "Tahan, Ular, Hidup & Fenomena", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u139_l4"),
                PathNode("u139_n5", "Album, Semoga, Lama & Babi", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u139_l5"),
                PathNode("u139_n6", "Kuis Cerita Bab 139", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u139_l1"),
                PathNode("u139_n7", "Review & Checkpoint Bab 139", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u139_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u139_l1",
                    title = "Menghindari, Serangga, Hewan Peliharaan & Eksistensi",
                    subtitle = "Kosakata 避免, 虫子, 宠物, dan 存在",
                    grammarNote = "Interaksi dengan satwa: 避免 (bìmiǎn - menghindari), 虫子 (chóngzi - serangga/ulat), 宠物 (chǒngwù - hewan peliharaan), 存在 (cúnzài - ada/eksis).",
                    newWords = listOf(
                        Word("w139_1", "避免", "bìmiǎn", "Menghindari", "Kata Kerja", "在野生动物保护区游览时要尽量避免惊扰动物。", "Zài yěshēng dòngwù bǎohùqū yóulǎn shí yào jǐnliàng bìmiǎn jīngrǎo dòngwù.", "Saat berkunjung ke kawasan suaka margasatwa, usahakan menghindari mengganggu satwa.", hskLevel = 5),
                        Word("w139_2", "虫子", "chóngzi", "Serangga / ulat", "Kata Benda", "雨后的树林里经常能看到各种小虫子在树叶上爬。", "Yǔhòu de shùlín lǐ jīngcháng néng kàndào gèzhǒng xiǎo chóngzi zài shùyè shàng pá.", "Di hutan setelah hujan sering terlihat berbagai serangga kecil merayap di atas dedaunan.", hskLevel = 5),
                        Word("w139_3", "宠物", "chǒngwù", "Hewan peliharaan", "Kata Benda", "养宠物不仅能带来陪伴也需要主人细心负责地照顾。", "Yǎng chǒngwù bùjǐn néng dàilái péibàn yě xūyào zhǔrén xìxīn fùzé de zhàogù.", "Memelihara hewan peliharaan tidak hanya membawa teman, tetapi juga butuh perawatan penuh tanggung jawab.", hskLevel = 5),
                        Word("w139_4", "存在", "cúnzài", "Ada / eksis", "Kata Kerja", "自然界中存在着许多人类尚未发现的奇妙物种。", "Zìránjiè zhōng cúnzài zhe xǔduō rénlèi shàngwèi fāxiàn de qímiào wùzhǒng.", "Di alam semesta terdapat banyak spesies menakjubkan yang belum ditemukan manusia.", hskLevel = 5)
                    ),
                    exercises = bab139Stage1Part1Exercises,
                    exercisesPart1 = bab139Stage1Part1Exercises,
                    exercisesPart2 = bab139Stage1Part2Exercises
                ),
                Lesson(
                    id = "u139_l2",
                    title = "Gajah, Monyet, Kupu-kupu & Lebar",
                    subtitle = "Kosakata 大象, 猴子, 蝴蝶, dan 宽",
                    grammarNote = "Dunia fauna: 大象 (dàxiàng - gajah), 猴子 (hóuzi - monyet), 蝴蝶 (húdié - kupu-kupu), 宽 (kuān - lebar).",
                    newWords = listOf(
                        Word("w139_5", "大象", "dàxiàng", "Gajah", "Kata Benda", "大象不仅体型庞大记忆力也非常惊人还很温和。", "Dàxiàng bùjǐn tǐxíng pángdà jìyìlì yě fēicháng jīngrén hái hěn wēnhé.", "Gajah tidak hanya bertubuh besar, daya ingatnya juga luar biasa dan sifatnya lembut.", hskLevel = 5),
                        Word("w139_6", "猴子", "hóuzi", "Monyet", "Kata Benda", "几只活泼的猴子在树枝间灵活地跳来跳去。", "Jǐ zhī huópō de hóuzi zài shùzhī jiān línghuó de tiào lái tiào qù.", "Beberapa ekor monyet yang lincah melompat-lompat dengan gesit di antara dahan pohon.", hskLevel = 5),
                        Word("w139_7", "蝴蝶", "húdié", "Kupu-kupu", "Kata Benda", "五颜六色的蝴蝶在盛开的花丛中翩翩起舞。", "Wǔyánliùsè de húdié zài shèngkāi de huācóng zhōng piānpiān qǐwǔ.", "Kupu-kupu berwarna-warni menari-nari dengan indah di antara rumpun bunga yang mekar.", hskLevel = 5),
                        Word("w139_8", "宽", "kuān", "Lebar / luas", "Kata Sifat", "拓宽之后的这条滨河步道又宽又整洁特别适合慢跑。", "Tuòkuān zhīhòu de zhè tiáo bīnhé bùdào yòu kuān yòu zhěngjié tèbié shìhé mànpǎo.", "Setelah diperlebar, jalur pejalan kaki tepi sungai ini lebar dan rapi, sangat cocok untuk joging.", hskLevel = 5)
                    ),
                    exercises = bab139Stage2Part1Exercises,
                    exercisesPart1 = bab139Stage2Part1Exercises,
                    exercisesPart2 = bab139Stage2Part2Exercises
                ),
                Lesson(
                    id = "u139_l3",
                    title = "Serangga, Lincah, Celana Jins & Wafat",
                    subtitle = "Kosakata 昆虫, 灵活, 牛仔裤, dan 去世",
                    grammarNote = "Sifat & keseharian: 昆虫 (kūnchóng - serangga), 灵活 (línghuó - lincah/fleksibel), 牛仔裤 (niúzǎikù - celana jins), 去世 (qùshì - wafat).",
                    newWords = listOf(
                        Word("w139_9", "昆虫", "kūnchóng", "Serangga (ilmiah)", "Kata Benda", "蜜蜂和蝴蝶都是帮助植物传粉的益虫属于昆虫类。", "Mìfēng hé húdié dōu shì bāngzhù zhíwù chuánfěn de yìchóng shǔyú kūnchóng lèi.", "Lebah dan kupu-kupu adalah serangga bermanfaat yang membantu penyerbukan tanaman.", hskLevel = 5),
                        Word("w139_10", "灵活", "línghuó", "Lincah / fleksibel", "Kata Sifat", "小松鼠的动作十分灵活一眨眼就爬到了树顶。", "Xiǎo sōngshǔ de dòngzuò shífēn línghuó yìzhǎyǎn jiù pá dào le shùdǐng.", "Gerakan tupai kecil itu sangat lincah, dalam sekejap sudah memanjat hingga puncak pohon.", hskLevel = 5),
                        Word("w139_11", "牛仔裤", "niúzǎikù", "Celana jins", "Kata Benda", "去郊外参观农场穿一条耐磨的牛仔裤最方便了。", "Qù jiāowài cānguān nóngchǎng chuān yì tiáo nàimó de niúzǎikù zuì fāngbiàn le.", "Pergi mengunjungi peternakan di pinggiran kota paling praktis memakai celana jins yang awet.", hskLevel = 5),
                        Word("w139_12", "去世", "qùshì", "Meninggal dunia / wafat", "Kata Kerja", "那位毕生致力于动物保护的老教授去年去世了。", "Nà wèi bìshēng zhìlì yú dòngwù bǎohù de lǎo jiàoshòu qùnián qùshì le.", "Profesor tua yang sepanjang hidupnya mengabdi pada pelestarian satwa itu wafat tahun lalu.", hskLevel = 5)
                    ),
                    exercises = bab139Stage3Part1Exercises,
                    exercisesPart1 = bab139Stage3Part1Exercises,
                    exercisesPart2 = bab139Stage3Part2Exercises
                ),
                Lesson(
                    id = "u139_l4",
                    title = "Menahan, Ular, Ekspresif & Fenomena Alam",
                    subtitle = "Kosakata 忍, 蛇, 生动, dan 现象",
                    grammarNote = "Pengamatan alam: 忍 (rěn - menahan), 蛇 (shé - ular), 生动 (shēngdòng - hidup/menarik), 现象 (xiànxiàng - fenomena).",
                    newWords = listOf(
                        Word("w139_13", "忍", "rěn", "Menahan / bersabar", "Kata Kerja", "看到小猫追着自己尾巴转圈大家都忍不住笑了起来。", "Kàndào xiǎomāo zhuī zhe zìjǐ wěiba zhuànquān dàjiā dōu rěn búzhù xiào le qǐlái.", "Melihat anak kucing mengejar ekornya sendiri berputar-putar, semua orang tak tahan lalu tertawa.", hskLevel = 5),
                        Word("w139_14", "蛇", "shé", "Ular", "Kata Benda", "在野外茂密的草丛中行走要留神脚下小心遇到蛇。", "Zài yěwài màomì de cǎocóng zhōng xíngzǒu yào liúshén jiǎoxià xiǎoxīn yùdào shé.", "Saat berjalan di semak rumput lebat di alam liar, perhatikan langkah dan waspada jika bertemu ular.", hskLevel = 5),
                        Word("w139_15", "生动", "shēngdòng", "Hidup / ekspresif", "Kata Sifat", "自然老师用许多生动的例子讲解了动物迁徙的秘密。", "Zìrán lǎoshī yòng xǔduō shēngdòng de lìzi jiǎngjiě le dòngwù qiānxǐ de mìmì.", "Guru IPA menggunakan banyak contoh yang hidup untuk menjelaskan rahasia migrasi satwa.", hskLevel = 5),
                        Word("w139_16", "现象", "xiànxiàng", "Fenomena / gejala", "Kata Benda", "候鸟每年随季节南北迁徙是非常神奇的自然现象。", "Hòuniǎo měinián suí jìjié nánběi qiānxǐ shì fēicháng shénqí de zìrán xiànxiàng.", "Burung migran yang berpindah utara-selatan setiap musim adalah fenomena alam yang sangat menakjubkan.", hskLevel = 5)
                    ),
                    exercises = bab139Stage4Part1Exercises,
                    exercisesPart1 = bab139Stage4Part1Exercises,
                    exercisesPart2 = bab139Stage4Part2Exercises
                ),
                Lesson(
                    id = "u139_l5",
                    title = "Album Foto, Harapan, Sejak Lama & Peternakan",
                    subtitle = "Kosakata 相册, 愿, 早已, dan 猪",
                    grammarNote = "Kenangan & harmoni: 相册 (xiàngcè - album foto), 愿 (yuàn - berharap), 早已 (zǎoyǐ - sudah sejak lama), 猪 (zhū - babi).",
                    newWords = listOf(
                        Word("w139_17", "相册", "xiàngcè", "Album foto", "Kata Benda", "手机相册里存满了我与宠物小狗一起散步的照片。", "Shǒujī xiàngcè lǐ cúnmǎn le wǒ yǔ chǒngwù xiǎogǒu yìqǐ sànbù de zhàopiàn.", "Album foto di ponselku penuh dengan foto saat aku dan anjing peliharaanku berjalan santai bersama.", hskLevel = 5),
                        Word("w139_18", "愿", "yuàn", "Berharap / bersedia", "Kata Kerja", "愿人类与所有野生动物都能在地球上和谐共处。", "Yuàn rénlèi yǔ suǒyǒu yěshēng dòngwù dōu néng zài dìqiú shàng héxié gòngchǔ.", "Semoga manusia dan seluruh satwa liar dapat hidup berdampingan secara harmonis di bumi.", hskLevel = 5),
                        Word("w139_19", "早已", "zǎoyǐ", "Sudah sejak lama", "Kata Keterangan", "那只聪明的小狗早已把这个温暖的家当成了乐园。", "Nà zhī cōngming de xiǎogǒu zǎoyǐ bǎ zhè gè wēnnuǎn de jiā dàngchéng le lèyuán.", "Anak anjing yang pintar itu sudah sejak lama menganggap rumah hangat ini sebagai taman bermainnya.", hskLevel = 5),
                        Word("w139_20", "猪", "zhū", "Babi", "Kata Benda", "乡下生态农场里养了许多健壮的黑猪和山羊。", "Xiāngxià shēngtài nóngchǎng lǐ yǎng le xǔduō jiànzhuàng de hēi zhū hé shānyáng.", "Di peternakan ekologi pedesaan dipelihara banyak babi hitam dan kambing yang sehat.", hskLevel = 5)
                    ),
                    exercises = bab139Stage5Part1Exercises,
                    exercisesPart1 = bab139Stage5Part1Exercises,
                    exercisesPart2 = bab139Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_140",
            unitNumber = 140,
            title = "Bencana Alam, Risiko Iklim & Mitigasi",
            subtitle = "Gempa bumi, badai, mitigasi bencana, keselamatan peron, dan respons darurat cepat",
            bannerTitle = "Mitigasi Bencana",
            emoji = "",
            level = "Level 140 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u140_n1", "Garasi, Roboh, Gempa & Sendirian", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u140_l1"),
                PathNode("u140_n2", "Lain Hari, Benar Saja, Licin & Tak Disangka", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u140_l2"),
                PathNode("u140_n3", "Kebetulan, Merusak, Langsung & Merugikan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u140_l3"),
                PathNode("u140_n4", "Tangga, Jelas, Pesimis & Cepat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u140_l4"),
                PathNode("u140_n5", "Tetap, Peron, Nafkah & Otomatis", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u140_l5"),
                PathNode("u140_n6", "Kuis Cerita Bab 140", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u140_l1"),
                PathNode("u140_n7", "Review & Checkpoint Bab 140", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u140_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u140_l1",
                    title = "Garasi, Roboh, Gempa Bumi & Sendirian",
                    subtitle = "Kosakata 车库, 倒, 地震, dan 独自",
                    grammarNote = "Kesiapsiagaan: 车库 (chēkù - garasi), 倒 (dǎo - roboh/tumbang), 地震 (dìzhèn - gempa bumi), 独自 (dúzì - sendirian).",
                    newWords = listOf(
                        Word("w140_1", "车库", "chēkù", "Garasi mobil", "Kata Benda", "台风来临前爸爸赶紧把汽车停进了地下车库。", "Táifēng láilín qián bàba gǎnjǐn bǎ qìchē tíng jìn le dìxià chēkù.", "Sebelum angin topan datang, ayah buru-buru memarkir mobil ke dalam garasi bawah tanah.", hskLevel = 5),
                        Word("w140_2", "倒", "dǎo", "Roboh / jatuh", "Kata Kerja", "昨晚的狂风刮倒了公园门口的两棵老树。", "Zuówǎn de kuángfēng guā dǎo le gōngyuán ménkǒu de liǎng kē lǎoshù.", "Angin kencang semalam menumbangkan dua pohon tua di depan gerbang taman.", hskLevel = 5),
                        Word("w140_3", "地震", "dìzhèn", "Gempa bumi", "Kata Benda", "学校每学期都会组织防地震应急疏散演练。", "Xuéxiào měi xuéqī dōu huì zǔzhī fáng dìzhèn yìngjí shūsàn yǎnliàn.", "Sekolah setiap semester selalu mengadakan simulasi evakuasi darurat menghadapi gempa bumi.", hskLevel = 5),
                        Word("w140_4", "独自", "dúzì", "Sendirian", "Kata Keterangan", "暴风雨天气里千万不要独自前往偏僻的山区徒步。", "Bàofēngyǔ tiānqì lǐ qiānwàn búyào dúzì qiánwǎng piānpì de shānqū túbù.", "Saat cuaca badai, jangan sekali-kali pergi mendaki sendirian ke daerah pegunungan terpencil.", hskLevel = 5)
                    ),
                    exercises = bab140Stage1Part1Exercises,
                    exercisesPart1 = bab140Stage1Part1Exercises,
                    exercisesPart2 = bab140Stage1Part2Exercises
                ),
                Lesson(
                    id = "u140_l2",
                    title = "Lain Hari, Benar Saja, Licin & Tak Disangka",
                    subtitle = "Kosakata 改天, 果然, 滑, dan 居然",
                    grammarNote = "Cuaca ekstrem & keterangan: 改天 (gǎitiān - lain hari), 果然 (guǒrán - benar saja), 滑 (huá - licin), 居然 (jūrán - tak disangka).",
                    newWords = listOf(
                        Word("w140_5", "改天", "gǎitiān", "Lain hari / lain kali", "Kata Keterangan", "今天风雨太大了咱们改天天气好再去爬山吧。", "Jīntiān fēngyǔ tài dà le zánmen gǎitiān tiānqì hǎo zài qù páshān ba.", "Hari ini angin dan hujan terlalu besar, yuk kita mendaki gunung lain hari saat cuaca cerah.", hskLevel = 5),
                        Word("w140_6", "果然", "guǒrán", "Benar saja", "Kata Keterangan", "天气预报说午后有雷阵雨下午两点果然下起了大雨。", "Tiānqì yùbào shuō wǔhòu yǒu léizhènyǔ xiàwǔ liǎngdiǎn guǒrán xiàqǐ le dàyǔ.", "Prakiraan cuaca mengatakan siang ada hujan petir, benar saja pukul dua sore turun hujan deras.", hskLevel = 5),
                        Word("w140_7", "滑", "huá", "Licin / meluncur", "Kata Sifat", "下雪后路面结冰特别滑骑车出行一定要慢一点。", "Xiàxuě hòu lùmiàn jiébīng tèbié huá qíchē chūxíng yídìng yào màn yìdiǎn.", "Setelah turun salju jalanan membeku dan sangat licin, saat bersepeda wajib melaju lebih pelan.", hskLevel = 5),
                        Word("w140_8", "居然", "jūrán", "Ternyata / tak disangka", "Kata Keterangan", "没想到都四月份了山顶上居然还下起了一场小雪。", "Méixiǎngdào dōu sì yuèfèn le shāndǐng shàng jūrán hái xiàqǐ le yì chǎng xiǎoxuě.", "Tak disangka sudah bulan April, di puncak gunung ternyata masih turun salju ringan.", hskLevel = 5)
                    ),
                    exercises = bab140Stage2Part1Exercises,
                    exercisesPart1 = bab140Stage2Part1Exercises,
                    exercisesPart2 = bab140Stage2Part2Exercises
                ),
                Lesson(
                    id = "u140_l3",
                    title = "Kebetulan, Merusak, Secara Pribadi & Merugikan",
                    subtitle = "Kosakata 偶然, 破坏, 亲自, dan 损害",
                    grammarNote = "Dampak & kepedulian: 偶然 (ǒurán - kebetulan), 破坏 (pòhuài - merusak), 亲自 (qīnzì - langsung sendiri), 损害 (sǔnhài - merugikan).",
                    newWords = listOf(
                        Word("w140_9", "偶然", "ǒurán", "Kebetulan / tak sengaja", "Kata Sifat", "一次偶然的机会我参加了社区的防灾志愿培训。", "Yí cì ǒurán de jīhuì wǒ cānjiā le shèqū de fángzāi zhìyuàn péixùn.", "Dalam sebuah kesempatan kebetulan, saya mengikuti pelatihan relawan mitigasi bencana komunitas.", hskLevel = 5),
                        Word("w140_10", "破坏", "pòhuài", "Merusak / menghancurkan", "Kata Kerja", "乱砍伐森林会严重破坏山区的水土生态平衡。", "Luàn kǎnfá sēnlín huì yánzhòng pòhuài shānqū de shuǐtǔ shēngtài pínghéng.", "Penebangan hutan sembarangan akan merusak keseimbangan ekologi tanah dan air pegunungan secara serius.", hskLevel = 5),
                        Word("w140_11", "亲自", "qīnzì", "Secara pribadi / langsung sendiri", "Kata Keterangan", "暴雨过后村长亲自带着大家检查河堤的安全情况。", "Bàoyǔ guòhòu cūnzhǎng qīnzì dàizhe dàjiā jiǎnchá hédī de ānquán qíngkuàng.", "Setelah hujan badai, kepala desa turun langsung memimpin warga memeriksa keamanan tanggul sungai.", hskLevel = 5),
                        Word("w140_12", "损害", "sǔnhài", "Merugikan / merusak", "Kata Kerja", "长期吸入严重污染的空气会极大损害呼吸系统健康。", "Chángqī xīrù yánzhòng wūrǎn de kōngqì huì jídà sǔnhài hūxī xìtǒng jiànkāng.", "Menghirup udara tercemar berat dalam jangka panjang sangat merusak kesehatan sistem pernapasan.", hskLevel = 5)
                    ),
                    exercises = bab140Stage3Part1Exercises,
                    exercisesPart1 = bab140Stage3Part1Exercises,
                    exercisesPart2 = bab140Stage3Part2Exercises
                ),
                Lesson(
                    id = "u140_l4",
                    title = "Anak Tangga, Jelas Sekali, Pesimis & Cepat",
                    subtitle = "Kosakata 台阶, 显然, 消极, dan 迅速",
                    grammarNote = "Respons darurat: 台阶 (táijiē - anak tangga), 显然 (xiǎnrán - jelas sekali), 消极 (xiāojí - pesimis), 迅速 (xùnsù - cepat/tangkas).",
                    newWords = listOf(
                        Word("w140_13", "台阶", "táijiē", "Anak tangga", "Kata Benda", "雨天上下户外台阶时请扶好栏杆注意脚下安全。", "Yǔtiān shàngxià hùwài táijiē shí qǐng fúhǎo lángān zhùyì jiǎoxià ānquán.", "Saat naik turun anak tangga luar ruangan di hari hujan, harap pegang pagar dan perhatikan langkah.", hskLevel = 5),
                        Word("w140_14", "显然", "xiǎnrán", "Jelas sekali", "Kata Keterangan", "天空乌云密布狂风四起显然马上就要下大雨了。", "Tiānkōng wūyún mìbù kuángfēng sìqǐ xiǎnrán mǎshàng jiù yào xià dàyǔ le.", "Langit tertutup awan gelap dan angin kencang bertiup, jelas sekali sebentar lagi akan turun hujan deras.", hskLevel = 5),
                        Word("w140_15", "消极", "xiāojí", "Pasif / pesimis / negatif", "Kata Sifat", "遇到困难与灾害时消极抱怨没有用积极应对才是关键。", "Yùdào kùnnan yǔ zāihài shí xiāojí bàoyuàn méiyǒu yòng jījí yìngduì cái shì guānjiàn.", "Saat menghadapi kesulitan dan bencana, mengeluh pesimis tidak berguna; bertindak positiflah kuncinya.", hskLevel = 5),
                        Word("w140_16", "迅速", "xùnsù", "Cepat / tangkas", "Kata Sifat", "接到险情报告后救援队迅速赶赴现场展开搜救。", "Jiēdào xiǎnqíng bàogào hòu jiùyuánduì xùnsù gǎnfù xiànchǎng zhǎnkāi sōujiù.", "Setelah menerima laporan bahaya, tim penyelamat segera menuju lokasi untuk melakukan evakuasi.", hskLevel = 5)
                    ),
                    exercises = bab140Stage4Part1Exercises,
                    exercisesPart1 = bab140Stage4Part1Exercises,
                    exercisesPart2 = bab140Stage4Part2Exercises
                ),
                Lesson(
                    id = "u140_l5",
                    title = "Masih Tetap, Peron, Mencari Nafkah & Otomatis",
                    subtitle = "Kosakata 依然, 站台, 挣, dan 自动",
                    grammarNote = "Ketangguhan & sistem pintar: 依然 (yīrán - masih tetap), 站台 (zhàntái - peron), 挣 (zhèng - mencari nafkah), 自动 (zìdòng - otomatis).",
                    newWords = listOf(
                        Word("w140_17", "依然", "yīrán", "Tetap / masih tetap", "Kata Keterangan", "虽然外面刮风下雨抢修工人们依然坚守在一线。", "Suīrán wàimiàn guāfēng xiàyǔ qiǎngxiū gōngrén men yīrán jiānshǒu zài yíxiàn.", "Meskipun di luar berangin dan hujan, para pekerja perbaikan tetap berjaga di garis depan.", hskLevel = 5),
                        Word("w140_18", "站台", "zhàntái", "Peron stasiun", "Kata Benda", "受暴雨影响列车晚点请旅客在站台安全线内候车。", "Shòu bàoyǔ yǐngxiǎng lièchē wǎndiǎn qǐng lǚkè zài zhàntái ānquánxiàn nèi hòuchē.", "Karena hujan badai kereta tertunda, harap penumpang menunggu di dalam garis aman peron.", hskLevel = 5),
                        Word("w140_19", "挣", "zhèng", "Mencari nafkah / menghasilkan uang", "Kata Kerja", "父母靠勤劳的双手辛苦挣钱供我们安心读书。", "Fùmǔ kào qínláo de shuāngshǒu xīnkǔ zhèng qián gōng wǒmen ānxīn dúshū.", "Orang tua bekerja keras mencari nafkah dengan tangan sendiri agar kami tenang bersekolah.", hskLevel = 5),
                        Word("w140_20", "自动", "zìdòng", "Otomatis", "Kata Sifat", "这套智能消防系统一旦发现烟雾就会自动报警。", "Zhè tào zhìnéng xiāofáng xìtǒng yídàn fāxiàn yānwù jiù huì zìdòng bàojǐng.", "Sistem pemadam pintar ini begitu mendeteksi asap akan langsung membunyikan alarm secara otomatis.", hskLevel = 5)
                    ),
                    exercises = bab140Stage5Part1Exercises,
                    exercisesPart1 = bab140Stage5Part1Exercises,
                    exercisesPart2 = bab140Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_141",
            unitNumber = 141,
            title = "Energi, Sumber Daya Alam & Pertambangan",
            subtitle = "Pengisian daya, kendaraan listrik, pengembangan energi bersih, dan pemanfaatan sumber daya",
            bannerTitle = "Energi & Sumber Daya",
            emoji = "",
            level = "Level 141 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u141_n1", "Merugikan, Gerbong, Cas & Listrik", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u141_l1"),
                PathNode("u141_n2", "Pidato, Emas, Kembangkan & Buka", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u141_l2"),
                PathNode("u141_n3", "Pembukaan, Air Panas, Sumber & Manfaat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u141_l3"),
                PathNode("u141_n4", "Uji Coba, Deposit, Sejak & Pengguna", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u141_l4"),
                PathNode("u141_n5", "Terapkan, Gelar, Rapat & Sumber Daya", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u141_l5"),
                PathNode("u141_n6", "Kuis Cerita Bab 141", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u141_l1"),
                PathNode("u141_n7", "Review & Checkpoint Bab 141", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u141_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u141_l1",
                    title = "Merugikan, Gerbong, Mengisi Daya & Elektrik",
                    subtitle = "Kosakata 不利, 车厢, 充电, dan 电动",
                    grammarNote = "Transportasi bersih: 不利 (búlì - merugikan), 车厢 (chēxiāng - gerbong), 充电 (chōngdiàn - mengisi daya), 电动 (diàndòng - elektrik).",
                    newWords = listOf(
                        Word("w141_1", "不利", "búlì", "Merugikan / tidak menguntungkan", "Kata Sifat", "过度开采矿产资源对长期生态保护十分不利。", "Guòdù kāicǎi kuàngchǎn zīyuán duì chángqī shēngtài bǎohù shífēn búlì.", "Penambangan sumber daya mineral berlebihan sangat merugikan pelestarian ekologi jangka panjang.", hskLevel = 5),
                        Word("w141_2", "车厢", "chēxiāng", "Gerbong kereta", "Kata Benda", "这趟高铁的车厢宽敞明亮每个座位下都有充电口。", "Zhè tàng gāotiě de chēxiāng kuānchǎng míngliàng měigè zuòwèi xià dōu yǒu chōngdiànkǒu.", "Gerbong kereta cepat ini luas dan terang, di bawah setiap kursi tersedia colokan pengisi daya.", hskLevel = 5),
                        Word("w141_3", "充电", "chōngdiàn", "Mengisi daya listrik", "Kata Kerja", "小区停车场新增了十个充电桩车主们方便多了。", "Xiǎoqū tíngchēchǎng xīnzēng le shí gè chōngdiàn zhuāng chēzhǔ men fāngbiàn duō le.", "Area parkir kompleks menambah sepuluh tiang pengisian daya, pemilik mobil jauh lebih mudah.", hskLevel = 5),
                        Word("w141_4", "电动", "diàndòng", "Bertenaga listrik / elektrik", "Kata Sifat", "现在越来越多市民选择购买静音又环保的电动汽车。", "Xiànzài yuèláiyuèduō shìmín xuǎnzé gòumǎi jìngyīn yòu huánbǎo de diàndòng qìchē.", "Sekarang makin banyak warga memilih membeli mobil listrik yang senyap dan ramah lingkungan.", hskLevel = 5)
                    ),
                    exercises = bab141Stage1Part1Exercises,
                    exercisesPart1 = bab141Stage1Part1Exercises,
                    exercisesPart2 = bab141Stage1Part2Exercises
                ),
                Lesson(
                    id = "u141_l2",
                    title = "Berpidato, Emas, Mengembangkan & Pembukaan",
                    subtitle = "Kosakata 发言, 黄金, 开发, dan 开幕",
                    grammarNote = "Industri & forum: 发言 (fāyán - berbicara), 黄金 (huángjīn - emas), 开发 (kāifā - mengembangkan), 开幕 (kāimù - resmi dibuka).",
                    newWords = listOf(
                        Word("w141_5", "发言", "fāyán", "Berbicara / menyampaikan pendapat", "Kata Kerja", "在清洁能源论坛上专家的发言赢得了全场掌声。", "Zài qīngjié néngyuán lùntán shàng zhuānjiā de fāyán yíngdé le quánchǎng zhǎngshēng.", "Di forum energi bersih, pidato pakar tersebut meraih tepuk tangan meriah seluruh hadirin.", hskLevel = 5),
                        Word("w141_6", "黄金", "huángjīn", "Emas", "Kata Benda", "黄金是一种珍贵的金属广泛用于工业和金融领域。", "Huángjīn shì yì zhǒng zhēnguì de jīnshǔ guǎngfàn yòngyú gōngyè hé jīnróng lǐngyù.", "Emas adalah logam berharga yang digunakan secara luas di bidang industri dan keuangan.", hskLevel = 5),
                        Word("w141_7", "开发", "kāifā", "Mengembangkan / mengeksplorasi", "Kata Kerja", "我们应该大力开发太阳能和风能等清洁能源。", "Wǒmen yīnggāi dàlì kāifā tàiyángnéng hé fēngnéng děng qīngjié néngyuán.", "Kita harus giat mengembangkan energi bersih seperti tenaga surya dan tenaga angin.", hskLevel = 5),
                        Word("w141_8", "开幕", "kāimù", "Dibuka secara resmi", "Kata Kerja", "国际绿色科技博览会将于本周五上午正式开幕。", "Guójì lǜsè kējì bólǎnhuì jiāngyú běn zhōuwǔ shàngwǔ zhèngshì kāimù.", "Pameran Teknologi Hijau Internasional akan resmi dibuka pada Jumat pagi pekan ini.", hskLevel = 5)
                    ),
                    exercises = bab141Stage2Part1Exercises,
                    exercisesPart1 = bab141Stage2Part1Exercises,
                    exercisesPart2 = bab141Stage2Part2Exercises
                ),
                Lesson(
                    id = "u141_l3",
                    title = "Upacara Pembukaan, Air Mendidih, Sumber & Pemanfaatan",
                    subtitle = "Kosakata 开幕式, 开水, 来源, dan 利用",
                    grammarNote = "Sumber & efisiensi: 开幕式 (kāimùshì - upacara pembukaan), 开水 (kāishuǐ - air mendidih), 来源 (láiyuán - sumber), 利用 (lìyòng - memanfaatkan).",
                    newWords = listOf(
                        Word("w141_9", "开幕式", "kāimùshì", "Upacara pembukaan", "Kata Benda", "昨晚运动会的开幕式表演融合了科技与艺术非常震撼。", "Zuówǎn yùndònghuì de kāimùshì biǎoyǎn rónghé le kējì yǔ yìshù fēicháng zhènhàn.", "Pertunjukan upacara pembukaan pekan olahraga semalam memadukan teknologi dan seni, sangat memukau.", hskLevel = 5),
                        Word("w141_10", "开水", "kāishuǐ", "Air mendidih / air matang panas", "Kata Benda", "刚烧好的开水很烫倒水时请小心别烫着手。", "Gāng shāohǎo de kāishuǐ hěn tàng dào shuǐ shí qǐng xiǎoxīn bié tàngzhe shǒu.", "Air mendidih yang baru dimasak sangat panas, berhati-hatilah saat menuang agar tangan tidak melepuh.", hskLevel = 5),
                        Word("w141_11", "来源", "láiyuán", "Sumber / asal mula", "Kata Benda", "风力发电和水力发电正在成为重要的电力来源。", "Fēnglì fādiàn hé shuǐlì fādiàn zhèngzài chéngwéi zhòngyào de diànlì láiyuán.", "Pembangkit listrik tenaga angin dan air kini menjadi sumber listrik yang penting.", hskLevel = 5),
                        Word("w141_12", "利用", "lìyòng", "Memanfaatkan / menggunakan", "Kata Kerja", "我们要学会充分利用每一滴水杜绝浪费现象。", "Wǒmen yào xuéhuì chōngfèn lìyòng měiyī dī shuǐ dùjué làngfèi xiànxiàng.", "Kita harus belajar memanfaatkan setiap tetes air sepenuhnya dan menghentikan pemborosan.", hskLevel = 5)
                    ),
                    exercises = bab141Stage3Part1Exercises,
                    exercisesPart1 = bab141Stage3Part1Exercises,
                    exercisesPart2 = bab141Stage3Part2Exercises
                ),
                Lesson(
                    id = "u141_l4",
                    title = "Uji Coba, Deposit, Sejak & Pengguna",
                    subtitle = "Kosakata 试用, 押金, 以来, dan 用户",
                    grammarNote = "Layanan & konsumsi: 试用 (shìyòng - uji coba), 押金 (yājīn - uang jaminan/deposit), 以来 (yǐlái - sejak), 用户 (yònghù - pengguna).",
                    newWords = listOf(
                        Word("w141_13", "试用", "shìyòng", "Mencoba pakai / uji coba", "Kata Kerja", "这款节能智能电表可以免费试用一个月再决定。", "Zhè kuǎn jiénéng zhìnéng diànbiǎo kěyǐ miǎnfèi shìyòng yí gè yuè zài juédìng.", "Meteran listrik pintar hemat energi ini bisa dicoba gratis selama satu bulan sebelum memutuskan.", hskLevel = 5),
                        Word("w141_14", "押金", "yājīn", "Uang jaminan / deposit", "Kata Benda", "在景区租电动观光车需要交两百元押金还车时退还。", "Zài jǐngqū zū diàndòng guānguāngchē xūyào jiāo liǎngbǎi yuán yājīn huánchē shí tuìhuán.", "Menyewa mobil wisata listrik di objek wisata perlu menyerahkan deposit dua ratus yuan, dikembalikan saat pengembalian.", hskLevel = 5),
                        Word("w141_15", "以来", "yǐlái", "Sejak / semenjak", "Kata Benda", "今年以来我们城市的空气质量有了非常明显的改善。", "Jīnnián yǐlái wǒmen chéngshì de kōngqì zhìliàng yǒu le fēicháng míngxiǎn de gǎishàn.", "Sejak awal tahun ini, kualitas udara kota kami mengalami perbaikan yang sangat nyata.", hskLevel = 5),
                        Word("w141_16", "用户", "yònghù", "Pengguna / pelanggan", "Kata Benda", "电力公司推出新应用方便用户在手机上查询用电量。", "Diànlì gōngsī tuīchū xīn yìngyòng fāngbiàn yònghù zài shǒujī shàng cháxún yòngdiànliàng.", "Perusahaan listrik meluncurkan aplikasi baru agar pengguna mudah mengecek pemakaian listrik di ponsel.", hskLevel = 5)
                    ),
                    exercises = bab141Stage4Part1Exercises,
                    exercisesPart1 = bab141Stage4Part1Exercises,
                    exercisesPart2 = bab141Stage4Part2Exercises
                ),
                Lesson(
                    id = "u141_l5",
                    title = "Menerapkan, Menggelar, Menyelenggarakan & Sumber Daya",
                    subtitle = "Kosakata 运用, 展开, 召开, dan 资源",
                    grammarNote = "Inovasi & tata kelola: 运用 (yùnyòng - menerapkan), 展开 (zhǎnkāi - menggelar), 召开 (zhàokāi - mengadakan rapat), 资源 (zīyuán - sumber daya).",
                    newWords = listOf(
                        Word("w141_17", "运用", "yùnyòng", "Menerapkan / mengaplikasikan", "Kata Kerja", "工程师巧妙运用新材料大幅提高了电池的续航能力。", "Gōngchéngshī qiǎomiào yùnyòng xīn cáiliào dàfú tígāo le diànchí de xùháng nénglì.", "Insinyur dengan cerdas menerapkan material baru sehingga meningkatkan daya tahan baterai secara signifikan.", hskLevel = 5),
                        Word("w141_18", "展开", "zhǎnkāi", "Membentangkan / menggelar", "Kata Kerja", "专家们围绕新能源发展展开了深入而热烈的讨论。", "Zhuānjiā men wéirào xīnnéngyuán fāzhǎn zhǎnkāi le shēnrù ér rèliè de tǎolùn.", "Para pakar menggelar diskusi mendalam dan hangat seputar pengembangan energi baru.", hskLevel = 5),
                        Word("w141_19", "召开", "zhàokāi", "Mengadakan / menyelenggarakan", "Kata Kerja", "世界清洁能源大会下个月将在这座城市隆重召开。", "Shìjiè qīngjié néngyuán dàhuì xiàgèyuè jiāng zài zhè zuò chéngshì lóngzhòng zhàokāi.", "Konferensi Energi Bersih Dunia bulan depan akan diselenggarakan meriah di kota ini.", hskLevel = 5),
                        Word("w141_20", "资源", "zīyuán", "Sumber daya", "Kata Benda", "淡水和矿产都是有限的自然资源我们必须合理节约。", "Dànshuǐ hé kuàngchǎn dōu shì yǒuxiàn de zìrán zīyuán wǒmen bìxū hélǐ jiéyuē.", "Air tawar dan mineral adalah sumber daya alam terbatas yang wajib kita hemat secara bijak.", hskLevel = 5)
                    ),
                    exercises = bab141Stage5Part1Exercises,
                    exercisesPart1 = bab141Stage5Part1Exercises,
                    exercisesPart2 = bab141Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_142",
            unitNumber = 142,
            title = "Ekologi, Pelestarian Alam & Gaya Hidup Hijau",
            subtitle = "Pelestarian alam, daur ulang, hemat energi, air hujan, dan gaya hidup ramah lingkungan",
            bannerTitle = "Ekologi & Gaya Hijau",
            emoji = "",
            level = "Level 142 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u142_n1", "Jaga, Simpan, Hakikat & Berasal", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u142_l1"),
                PathNode("u142_n2", "Unik, Kembali, Masing-masing & Fungsi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u142_l2"),
                PathNode("u142_n3", "Tahap, Daur Ulang, Hemat & Cakap", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u142_l3"),
                PathNode("u142_n4", "Hijau, Pastikan, Kumpulkan & Sifat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u142_l4"),
                PathNode("u142_n5", "Ragu, Tabrak, Sejak & Bebas", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u142_l5"),
                PathNode("u142_n6", "Kuis Cerita Bab 142", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u142_l1"),
                PathNode("u142_n7", "Review & Checkpoint Bab 142", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u142_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u142_l1",
                    title = "Menjaga, Melestarikan, Hakikat & Asal Karya",
                    subtitle = "Kosakata 保, 保存, 本质, dan 出自",
                    grammarNote = "Konservasi: 保 (bǎo - menjaga), 保存 (bǎocún - menyimpan/melestarikan), 本质 (běnzhì - hakikat), 出自 (chūzì - berasal dari).",
                    newWords = listOf(
                        Word("w142_1", "保", "bǎo", "Menjaga / mempertahankan", "Kata Kerja", "多种树能保住水土防止暴雨冲走肥沃土壤。", "Duō zhòng shù néng bǎo zhù shuǐtǔ fángzhǐ bàoyǔ chōngzǒu féiwò tǔrǎng.", "Banyak menanam pohon dapat menjaga tanah dan air agar tidak terkikis hujan badai.", hskLevel = 5),
                        Word("w142_2", "保存", "bǎocún", "Menyimpan / melestarikan", "Kata Kerja", "这片原始湿地至今依然保存着最自然的生态面貌。", "Zhè piàn yuánshǐ shīdì zhìjīn yīrán bǎocún zhe zuì zìrán de shēngtài miànmào.", "Lahan basah alami ini hingga kini masih melestarikan kondisi ekologi yang paling alami.", hskLevel = 5),
                        Word("w142_3", "本质", "běnzhì", "Hakikat / esensi", "Kata Benda", "绿色生活的本质是珍惜资源与大自然和谐相处。", "Lǜsè shēnghuó de běnzhì shì zhēnxī zīyuán yǔ dàzìrán héxié xiāngchǔ.", "Hakikat gaya hidup hijau adalah menghargai sumber daya dan hidup selaras dengan alam.", hskLevel = 5),
                        Word("w142_4", "出自", "chūzì", "Berasal dari / karya dari", "Kata Kerja", "这幅环保主题的创意海报出自一位高中生之手。", "Zhè fú huánbǎo zhǔtí de chuàngyì hǎibào chūzì yí wèi gāozhōngshēng zhī shǒu.", "Poster kreatif bertema lingkungan hidup ini merupakan karya seorang siswa SMA.", hskLevel = 5)
                    ),
                    exercises = bab142Stage1Part1Exercises,
                    exercisesPart1 = bab142Stage1Part1Exercises,
                    exercisesPart2 = bab142Stage1Part2Exercises
                ),
                Lesson(
                    id = "u142_l2",
                    title = "Unik, Kembali, Masing-masing & Fungsi Ekologi",
                    subtitle = "Kosakata 独特, 返回, 各自, dan 功能",
                    grammarNote = "Keunikan & peran: 独特 (dútè - unik), 返回 (fǎnhuí - kembali), 各自 (gèzì - masing-masing), 功能 (gōngnéng - fungsi).",
                    newWords = listOf(
                        Word("w142_5", "独特", "dútè", "Unik / khas", "Kata Sifat", "这座生态小镇拥有独特的木质建筑风格和自然风光。", "Zhè zuò shēngtài xiǎozhèn yōngyǒu dútè de mùzhì jiànzhù fēnggé hé zìrán fēngguāng.", "Kota kecil ekologi ini memiliki gaya arsitektur kayu yang unik dan pemandangan alam.", hskLevel = 5),
                        Word("w142_6", "返回", "fǎnhuí", "Kembali / pulang", "Kata Kerja", "天快黑了登山队伍决定原路返回山脚营地。", "Tiānkuài hēi le dēngshān duìwu juédìng yuánlù fǎnhuí shānjiǎo yíngdì.", "Hari hampir gelap, rombongan pendaki memutuskan kembali lewat jalur semula ke perkemahan kaki gunung.", hskLevel = 5),
                        Word("w142_7", "各自", "gèzì", "Masing-masing", "Kata Ganti", "大家各自带上环保购物袋去菜市场买菜非常方便。", "Dàjiā gèzì dài shàng huánbǎo gòuwùdài qù càishìchǎng mǎicài fēicháng fāngbiàn.", "Semua orang masing-masing membawa tas belanja ramah lingkungan ke pasar sayur, sangat praktis.", hskLevel = 5),
                        Word("w142_8", "功能", "gōngnéng", "Fungsi / fitur", "Kata Benda", "这款环保垃圾桶具备自动分类和除味两项实用功能。", "Zhè kuǎn huánbǎo lājītǒng jùbèi zìdòng fēnlèi hé chúwèi liǎng xiàng shíyòng gōngnéng.", "Tempat sampah ramah lingkungan ini memiliki dua fungsi praktis: pemilahan otomatis dan penghilang bau.", hskLevel = 5)
                    ),
                    exercises = bab142Stage2Part1Exercises,
                    exercisesPart1 = bab142Stage2Part1Exercises,
                    exercisesPart2 = bab142Stage2Part2Exercises
                ),
                Lesson(
                    id = "u142_l3",
                    title = "Tahap Kunci, Daur Ulang, Hemat & Cakap",
                    subtitle = "Kosakata 环节, 回收, 节省, dan 能干",
                    grammarNote = "Aksi hijau: 环节 (huánjié - tahap/mata rantai), 回收 (huíshōu - daur ulang), 节省 (jiéshěng - menghemat), 能干 (nénggàn - cakap).",
                    newWords = listOf(
                        Word("w142_9", "环节", "huánjié", "Tahap / mata rantai", "Kata Benda", "垃圾分类是实现资源循环利用的第一个关键环节。", "Lājī fēnlèi shì shíxiàn zīyuán xúnhuán lìyòng de dìyī gè guānjiàn huánjié.", "Pemilahan sampah adalah tahap kunci pertama untuk mewujudkan pemanfaatan daur ulang sumber daya.", hskLevel = 5),
                        Word("w142_10", "回收", "huíshōu", "Mendaur ulang", "Kata Kerja", "请把干净的塑料瓶和旧报纸放进可回收垃圾桶。", "Qǐng bǎ gānjìng de sùliàopíng hé jiù bàozhǐ fàng jìn kě huíshōu lājītǒng.", "Tolong masukkan botol plastik bersih dan koran bekas ke dalam tempat sampah daur ulang.", hskLevel = 5),
                        Word("w142_11", "节省", "jiéshěng", "Menghemat", "Kata Kerja", "随手关灯和拧紧水龙头能为家里节省不少水电费。", "Suíshǒu guāndēng hé nǐngjǐn shuǐlóngtóu néng wèi jiālǐ jiéshěng bùshǎo shuǐdiànfèi.", "Mematikan lampu dan menutup keran air rapat-rapat dapat menghemat banyak biaya listrik dan air rumah.", hskLevel = 5),
                        Word("w142_12", "能干", "nénggàn", "Cakap / terampil / cekatan", "Kata Sifat", "这位年轻的环保队长非常能干很快就组织好了活动。", "Zhè wèi niánqīng de huánbǎo duìzhǎng fēicháng nénggàn hěnkuài jiù zǔzhī hǎo le huódòng.", "Ketua tim lingkungan hidup yang muda ini sangat cakap, dengan cepat ia mengorganisasi acara dengan baik.", hskLevel = 5)
                    ),
                    exercises = bab142Stage3Part1Exercises,
                    exercisesPart1 = bab142Stage3Part1Exercises,
                    exercisesPart2 = bab142Stage3Part2Exercises
                ),
                Lesson(
                    id = "u142_l4",
                    title = "Hijau Segar, Memastikan, Mengumpulkan & Sifat",
                    subtitle = "Kosakata 青, 确保, 收集, dan 性质",
                    grammarNote = "Pengawasan & riset: 青 (qīng - hijau/muda), 确保 (quèbǎo - memastikan), 收集 (shōují - mengumpulkan), 性质 (xìngzhì - sifat).",
                    newWords = listOf(
                        Word("w142_13", "青", "qīng", "Hijau / biru kehijauan", "Kata Sifat", "春雨过后山坡上的青草长得格外鲜嫩茂密。", "Chūnyǔ guòhòu shānpō shàng de qīngcǎo zhǎngde géwài xiānnèn màomì.", "Setelah hujan musim semi, rumput hijau di lereng bukit tumbuh sangat segar dan lebat.", hskLevel = 5),
                        Word("w142_14", "确保", "quèbǎo", "Memastikan / menjamin", "Kata Kerja", "环保部门定期检测水质以确保居民饮水安全。", "Huánbǎo bùmén dìngqī jiǎncè shuǐzhì yǐ quèbǎo jūmín yǐnshuǐ ānquán.", "Dinas lingkungan secara rutin menguji kualitas air untuk memastikan keamanan air minum warga.", hskLevel = 5),
                        Word("w142_15", "收集", "shōují", "Mengumpulkan", "Kata Kerja", "这座环保学校专门收集屋顶雨水用来浇灌校园花草。", "Zhè zuò huánbǎo xuéxiào zhuānmén shōují wūdǐng yǔshuǐ yònglái jiāoguàn xiàoyuán huācǎo.", "Sekolah ramah lingkungan ini khusus mengumpulkan air hujan atap untuk menyiram tanaman sekolah.", hskLevel = 5),
                        Word("w142_16", "性质", "xìngzhì", "Sifat / karakter", "Kata Benda", "虽然这两项环保活动形式不同但它们的公益性质相同。", "Suīrán zhè liǎng xiàng huánbǎo huódòng xíngshì bùtóng dàn tāmen de gōngyì xìngzhì xiāngtóng.", "Meskipun bentuk kedua kegiatan lingkungan ini berbeda, sifat sosialnya tetap sama.", hskLevel = 5)
                    ),
                    exercises = bab142Stage4Part1Exercises,
                    exercisesPart1 = bab142Stage4Part1Exercises,
                    exercisesPart2 = bab142Stage4Part2Exercises
                ),
                Lesson(
                    id = "u142_l5",
                    title = "Ragu-ragu, Terbentur, Sejak & Kebebasan Alam",
                    subtitle = "Kosakata 犹豫, 撞, 自从, dan 自由",
                    grammarNote = "Perubahan kebiasaan: 犹豫 (yóuyù - ragu-ragu), 撞 (zhuàng - menabrak), 自从 (zìcóng - sejak), 自由 (zìyóu - bebas).",
                    newWords = listOf(
                        Word("w142_17", "犹豫", "yóuyù", "Ragu-ragu / bimbang", "Kata Kerja", "听说社区招募环保志愿者她毫不犹豫地报了名。", "Tīngshuō shèqū zhāomù huánbǎo zhìyuànzhě tā háobù yóuyù de bào le míng.", "Mendengar komunitas merekrut relawan lingkungan, ia mendaftar tanpa ragu-ragu sedikit pun.", hskLevel = 5),
                        Word("w142_18", "撞", "zhuàng", "Menabrak / terbentur", "Kata Kerja", "走路别低头看手机小心撞到前面的路灯柱子。", "Zǒulù bié dītóu kàn shǒujī xiǎoxīn zhuàng dào qiánmiàn de lùdēng zhùzi.", "Jangan menunduk melihat ponsel saat berjalan, hati-hati menabrak tiang lampu di depan.", hskLevel = 5),
                        Word("w142_19", "自从", "zìcóng", "Sejak / semenjak", "Kata Depan", "自从改骑自行车上班后我的身体素质提高了许多。", "Zìcóng gǎi qí zìxíngchē shàngbān hòu wǒ de shēntǐ sùzhì tígāo le xǔduō.", "Sejak beralih bersepeda ke kantor, kebugaran tubuh saya meningkat sangat pesat.", hskLevel = 5),
                        Word("w142_20", "自由", "zìyóu", "Bebas / kebebasan", "Kata Sifat", "成群的水鸟在洁净的湿地上空自由自在地飞翔。", "Chéngqún de shuǐniǎo zài jiéjìng de shīdì shàngkōng zìyóu zìzài de fēixiáng.", "Kawanan burung air terbang melayang dengan bebas di atas lahan basah yang bersih.", hskLevel = 5)
                    ),
                    exercises = bab142Stage5Part1Exercises,
                    exercisesPart1 = bab142Stage5Part1Exercises,
                    exercisesPart2 = bab142Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_143",
            unitNumber = 143,
            title = "Ruang, Arah, Posisi & Dimensi Geografis",
            subtitle = "Permukaan bumi, jarak jauh, geografi, ruang, posisi, arah, dan pusat kota",
            bannerTitle = "Ruang & Geografi",
            emoji = "",
            level = "Level 143 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u143_n1", "Permukaan, Selisih, Jarak Jauh & Ngebut", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u143_l1"),
                PathNode("u143_n2", "Tuntas, Tempat, Di Tengah & Geografi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u143_l2"),
                PathNode("u143_n3", "Status, Persegi, Kuno & Berjarak", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u143_l3"),
                PathNode("u143_n4", "Ruang, Udara, Sisi & Mendalam", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u143_l4"),
                PathNode("u143_n5", "Terletak, Posisi, Menyusuri & Pusat", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u143_l5"),
                PathNode("u143_n6", "Kuis Cerita Bab 143", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u143_l1"),
                PathNode("u143_n7", "Review & Checkpoint Bab 143", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u143_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u143_l1",
                    title = "Permukaan, Selisih, Jarak Jauh & Kecepatan",
                    subtitle = "Kosakata 表面, 差距, 长途, dan 超速",
                    grammarNote = "Jarak & perjalanan: 表面 (biǎomiàn - permukaan), 差距 (chājù - selisih), 长途 (chángtú - jarak jauh), 超速 (chāosù - melampaui kecepatan).",
                    newWords = listOf(
                        Word("w143_1", "表面", "biǎomiàn", "Permukaan", "Kata Benda", "地球表面大约有百分之七十的面积被海洋覆盖。", "Dìqiú biǎomiàn dàyuē yǒu bǎifēnzhīqīshí de miànjī bèi hǎiyáng fùgài.", "Sekitar tujuh puluh persen permukaan bumi ditutupi oleh lautan.", hskLevel = 5),
                        Word("w143_2", "差距", "chājù", "Kesenjangan / selisih", "Kata Benda", "南北地区冬天的气温差距非常大穿衣截然不同。", "Nánběi dìqū dōngtiān de qìwēn chājù fēicháng dà chuānyī jiérán bùtóng.", "Selisih suhu musim dingin antara wilayah utara dan selatan sangat besar, pakaiannya pun jauh berbeda.", hskLevel = 5),
                        Word("w143_3", "长途", "chángtú", "Jarak jauh", "Kata Sifat", "跑长途自驾游之前务必仔细检查轮胎和刹车系统。", "Pǎo chángtú zìjiàyóu zhīqián wùbì zǐxì jiǎnchá lúntāi hé shāchē xìtǒng.", "Sebelum melakukan perjalanan darat jarak jauh, wajib periksa ban dan sistem rem dengan teliti.", hskLevel = 5),
                        Word("w143_4", "超速", "chāosù", "Melampaui batas kecepatan", "Kata Kerja", "高速公路上严禁超速行驶安全永远是第一位的。", "Gāosù gōnglù shàng yánjìn chāosù xíngshǐ ānquán yǒngyuǎn shì dìyīwèi de.", "Di jalan tol dilarang keras melaju melebihi batas kecepatan, keselamatan selalu nomor satu.", hskLevel = 5)
                    ),
                    exercises = bab143Stage1Part1Exercises,
                    exercisesPart1 = bab143Stage1Part1Exercises,
                    exercisesPart2 = bab143Stage1Part2Exercises
                ),
                Lesson(
                    id = "u143_l2",
                    title = "Menyeluruh, Lokasi, Di Tengah & Geografi",
                    subtitle = "Kosakata 彻底, 处, 当中, dan 地理",
                    grammarNote = "Koordinat & wilayah: 彻底 (chèdǐ - tuntas), 处 (chù - tempat/bagian), 当中 (dāngzhōng - di tengah), 地理 (dìlǐ - geografi).",
                    newWords = listOf(
                        Word("w143_5", "彻底", "chèdǐ", "Tuntas / menyeluruh", "Kata Sifat", "周末我们把房间的每个角落都彻底打扫了一遍。", "Zhōumò wǒmen bǎ fángjiān de měigè jiǎoluò dōu chèdǐ dǎsǎo le yíbiàn.", "Akhir pekan kami membersihkan setiap sudut kamar secara menyeluruh.", hskLevel = 5),
                        Word("w143_6", "处", "chù", "Tempat / lokasi / bagian", "Kata Benda", "站在山顶观景台上可以将远处的城市风光尽收眼底。", "Zhàn zài shāndǐng guānjǐngtái shàng kěyǐ jiāng yuǎnchù de chéngshì fēngguāng jìnshōuyǎndǐ.", "Berdiri di gardu pandang puncak gunung, kita bisa melihat pemandangan kota di kejauhan secara utuh.", hskLevel = 5),
                        Word("w143_7", "当中", "dāngzhōng", "Di tengah / di antara", "Kata Benda", "在我们参观过的众多古镇当中这座水乡最令人难忘。", "Zài wǒmen cānguān guò de zhòngduō gǔzhèn dāngzhōng zhè zuò shuǐxiāng zuì lìng rén nánwàng.", "Di antara banyak kota tua yang pernah kami kunjungi, desa air ini yang paling berkesan.", hskLevel = 5),
                        Word("w143_8", "地理", "dìlǐ", "Geografi", "Kata Benda", "这座港口城市地理位置优越自古就是贸易枢纽。", "Zhè zuò gǎngkǒu chéngshì dìlǐ wèizhì yōuyuè zìgǔ jiùshì màoyì shūniǔ.", "Kota pelabuhan ini memiliki letak geografis yang strategis dan sejak dulu menjadi pusat perdagangan.", hskLevel = 5)
                    ),
                    exercises = bab143Stage2Part1Exercises,
                    exercisesPart1 = bab143Stage2Part1Exercises,
                    exercisesPart2 = bab143Stage2Part2Exercises
                ),
                Lesson(
                    id = "u143_l3",
                    title = "Kedudukan, Persegi, Lampau & Jarak",
                    subtitle = "Kosakata 地位, 方, 久远, dan 距",
                    grammarNote = "Dimensi ruang & waktu: 地位 (dìwèi - kedudukan), 方 (fāng - persegi/arah), 久远 (jiǔyuǎn - kuno/lampau), 距 (jù - berjarak).",
                    newWords = listOf(
                        Word("w143_9", "地位", "dìwèi", "Kedudukan / status", "Kata Benda", "这座历史名城在东西方文化交流中占有重要地位。", "Zhè zuò lìshǐ míngchéng zài dōngxīfāng wénhuà jiāoliú zhōng zhàn yǒu zhòngyào dìwèi.", "Kota bersejarah ini menempati kedudukan penting dalam pertukaran budaya timur dan barat.", hskLevel = 5),
                        Word("w143_10", "方", "fāng", "Persegi / arah / pihak", "Kata Sifat", "客厅正中间摆着一张宽敞的方桌方便全家聚餐。", "Kètīng zhèng zhōngjiān bǎi zhe yì zhāng kuānchǎng de fāngzhuō fāngbiàn quánjiā jùcān.", "Di tengah ruang tamu diletakkan sebuah meja persegi yang luas agar keluarga nyaman makan bersama.", hskLevel = 5),
                        Word("w143_11", "久远", "jiǔyuǎn", "Sangat lama / kuno", "Kata Sifat", "这座古桥建于久远的年代至今依然结实耐用。", "Zhè zuò gǔqiáo jiàn yú jiǔyuǎn de niándài zhìjīn yīrán jiēshi nàiyòng.", "Jembatan tua ini dibangun pada zaman yang sangat lampau, hingga kini masih kokoh dipakai.", hskLevel = 5),
                        Word("w143_12", "距", "jù", "Berjarak (dari)", "Kata Kerja", "我们住的酒店距火车站仅步行十分钟非常便利。", "Wǒmen zhù de jiǔdiàn jù huǒchēzhàn jǐn bùxíng shí fēnzhōng fēicháng biànlì.", "Hotel tempat kami menginap berjarak hanya sepuluh menit jalan kaki dari stasiun kereta, sangat praktis.", hskLevel = 5)
                    ),
                    exercises = bab143Stage3Part1Exercises,
                    exercisesPart1 = bab143Stage3Part1Exercises,
                    exercisesPart2 = bab143Stage3Part2Exercises
                ),
                Lesson(
                    id = "u143_l4",
                    title = "Ruang, Di Udara, Sisi & Pengaruh Mendalam",
                    subtitle = "Kosakata 空间, 空中, 面, dan 深远",
                    grammarNote = "Ruang tiga dimensi: 空间 (kōngjiān - ruang), 空中 (kōngzhōng - di udara), 面 (miàn - sisi/permukaan), 深远 (shēnyuǎn - mendalam).",
                    newWords = listOf(
                        Word("w143_13", "空间", "kōngjiān", "Ruang / angkasa", "Kata Benda", "合理整理家具后这间小卧室的活动空间变大了许多。", "Hélǐ zhěnglǐ jiājù hòu zhè jiān xiǎo wòshì de huódòng kōngjiān biàn dà le xǔduō.", "Setelah menata perabotan dengan rapi, ruang gerak di kamar tidur kecil ini menjadi jauh lebih luas.", hskLevel = 5),
                        Word("w143_14", "空中", "kōngzhōng", "Di udara / angkasa", "Kata Benda", "晴朗的周末许多色彩鲜艳的风筝在空中自由飞舞。", "Qínglǎng de zhōumò xǔduō sècǎi xiānyàn de fēngzheng zài kōngzhōng zìyóu fēiwǔ.", "Pada akhir pekan yang cerah, banyak layang-layang berwarna cerah menari bebas di udara.", hskLevel = 5),
                        Word("w143_15", "面", "miàn", "Sisi / permukaan", "Kata Benda", "这栋房子三面环山一面临水风景极佳。", "Zhè dòng fángzi sān miàn huán shān yí miàn lín shuǐ fēngjǐng jíjiā.", "Rumah ini tiga sisinya dikelilingi gunung dan satu sisinya menghadap air, pemandangannya luar biasa.", hskLevel = 5),
                        Word("w143_16", "深远", "shēnyuǎn", "Mendalam dan jauh", "Kata Sifat", "今天种下的每一棵树都将对后代产生深远影响。", "Jīntiān zhòng xià de měi yì kē shù dōu jiāng duì hòudài chǎnshēng shēnyuǎn yǐngxiǎng.", "Setiap pohon yang ditanam hari ini akan membawa pengaruh mendalam bagi generasi mendatang.", hskLevel = 5)
                    ),
                    exercises = bab143Stage4Part1Exercises,
                    exercisesPart1 = bab143Stage4Part1Exercises,
                    exercisesPart2 = bab143Stage4Part2Exercises
                ),
                Lesson(
                    id = "u143_l5",
                    title = "Terletak Di, Posisi, Menyusuri & Pusat Kota",
                    subtitle = "Kosakata 位于, 位置, 沿, dan 中心",
                    grammarNote = "Orientasi lokasi: 位于 (wèiyú - terletak di), 位置 (wèizhì - posisi/lokasi), 沿 (yán - menyusuri), 中心 (zhōngxīn - pusat).",
                    newWords = listOf(
                        Word("w143_17", "位于", "wèiyú", "Terletak di", "Kata Kerja", "这座著名的国家森林公园位于城市的西北部。", "Zhè zuò zhùmíng de guójiā sēnlín gōngyuán wèiyú chéngshì de xīběibù.", "Taman hutan nasional yang terkenal ini terletak di bagian barat laut kota.", hskLevel = 5),
                        Word("w143_18", "位置", "wèizhì", "Posisi / lokasi", "Kata Benda", "请把你现在的位置发给我我马上开车去接你。", "Qǐng bǎ nǐ xiànzài de wèizhì fā gěi wǒ wǒ mǎshàng kāichē qù jiē nǐ.", "Tolong kirimkan lokasimu sekarang kepadaku, aku segera menyetir menjemputmu.", hskLevel = 5),
                        Word("w143_19", "沿", "yán", "Menyusuri / sepanjang", "Kata Depan", "傍晚时分我们喜欢沿着河岸绿道慢慢散步聊天。", "Bàngwǎn shífēn wǒmen xǐhuan yán zhe héàn lǜdào mànmàn sànbù liáotiān.", "Menjelang senja, kami suka berjalan santai dan mengobrol menyusuri jalur hijau tepi sungai.", hskLevel = 5),
                        Word("w143_20", "中心", "zhōngxīn", "Pusat / tengah", "Kata Benda", "这家体育中心设施齐全离地铁站只有五分钟路程。", "Zhè jiā tǐyù zhōngxīn shèshī qíquán lí dìtiězhàn zhǐyǒu wǔ fēnzhōng lùchéng.", "Pusat olahraga ini fasilitasnya lengkap dan jaraknya hanya lima menit dari stasiun MRT.", hskLevel = 5)
                    ),
                    exercises = bab143Stage5Part1Exercises,
                    exercisesPart1 = bab143Stage5Part1Exercises,
                    exercisesPart2 = bab143Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_144",
            unitNumber = 144,
            title = "Materi, Unsur Fisik, Tekstur & Bentuk Benda",
            subtitle = "Tekstur fisik, ketebalan, zat materi, wujud, bentuk geometris, dan berat benda",
            bannerTitle = "Materi & Bentuk Fisik",
            emoji = "",
            level = "Level 144 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u144_n1", "Lokal, Setempat, Lantai & Wilayah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u144_l1"),
                PathNode("u144_n2", "Bawah Tanah, Tebal, Butir & Platform", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u144_l2"),
                PathNode("u144_n3", "Balon, Bobot, Segala Hal & Ciri", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u144_l3"),
                PathNode("u144_n4", "Gumpalan, Wujud, Materi & Format", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u144_l4"),
                PathNode("u144_n5", "Bentuk, Keras, Bulat & Berat", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u144_l5"),
                PathNode("u144_n6", "Kuis Cerita Bab 144", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u144_l1"),
                PathNode("u144_n7", "Review & Checkpoint Bab 144", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u144_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u144_l1",
                    title = "Lokal, Setempat, Permukaan Tanah & Wilayah",
                    subtitle = "Kosakata 本地, 当地, 地面, dan 地区",
                    grammarNote = "Asal & permukaan: 本地 (běndì - lokal), 当地 (dāngdì - daerah setempat), 地面 (dìmiàn - permukaan tanah), 地区 (dìqū - wilayah).",
                    newWords = listOf(
                        Word("w144_1", "本地", "běndì", "Lokal / setempat", "Kata Benda", "农贸市场里卖的都是本地农户清晨刚摘的蔬菜。", "Nóngmào shìchǎng lǐ mài de dōushì běndì nónghù qīngchén gāng zhāi de shūcài.", "Yang dijual di pasar tradisional semuanya sayuran segar yang baru dipetik petani lokal pagi ini.", hskLevel = 5),
                        Word("w144_2", "当地", "dāngdì", "Daerah setempat", "Kata Benda", "每到一个新地方旅游我都喜欢尝尝当地的特色小吃。", "Měi dào yí gè xīn dìfang lǚyóu wǒ dōu xǐhuan chángchang dāngdì de tèsè xiǎochī.", "Setiap kali berwisata ke tempat baru, saya selalu suka mencicipi jajanan khas daerah setempat.", hskLevel = 5),
                        Word("w144_3", "地面", "dìmiàn", "Permukaan tanah / lantai", "Kata Benda", "清晨的阳光洒在干净的石板地面上格外温暖。", "Qīngchén de yángguāng sǎ zài gānjìng de shíbǎn dìmiàn shàng géwài wēnnuǎn.", "Sinar matahari pagi menyinari permukaan lantai batu yang bersih, terasa luar biasa hangat.", hskLevel = 5),
                        Word("w144_4", "地区", "dìqū", "Wilayah / kawasan", "Kata Benda", "不同气候地区的土壤成分和植被类型各不相同。", "Bùtóng qìhòu dìqū de tǔrǎng chéngfèn hé zhíbèi lèixíng gèbùxiāngtóng.", "Komposisi tanah dan jenis vegetasi di berbagai wilayah iklim berbeda satu sama lain.", hskLevel = 5)
                    ),
                    exercises = bab144Stage1Part1Exercises,
                    exercisesPart1 = bab144Stage1Part1Exercises,
                    exercisesPart2 = bab144Stage1Part2Exercises
                ),
                Lesson(
                    id = "u144_l2",
                    title = "Bawah Tanah, Ketebalan, Butir & Platform",
                    subtitle = "Kosakata 地下, 厚度, 颗, dan 平台",
                    grammarNote = "Dimensi fisik: 地下 (dìxià - bawah tanah), 厚度 (hòudù - ketebalan), 颗 (kē - butir), 平台 (píngtái - platform/anjungan).",
                    newWords = listOf(
                        Word("w144_5", "地下", "dìxià", "Bawah tanah", "Kata Benda", "这座现代城市修建了四通八达的地下铁路网络。", "Zhè zuò xiàndài chéngshì xiūjiàn le sìtōngbādá de dìxià tiělù wǎngluò.", "Kota modern ini membangun jaringan kereta bawah tanah yang terhubung ke segala penjuru.", hskLevel = 5),
                        Word("w144_6", "厚度", "hòudù", "Ketebalan", "Kata Benda", "科考队员正在测量湖面冰层的厚度以确保冰上安全。", "Kēkǎo duìyuán zhèngzài cèliáng húmiàn bīngcéng de hòudù yǐ quèbǎo bīngshàng ānquán.", "Tim peneliti sedang mengukur ketebalan lapisan es permukaan danau untuk memastikan keselamatan.", hskLevel = 5),
                        Word("w144_7", "颗", "kē", "Butir / buah (benda kecil bulat)", "Kata Satuan", "晴朗的夜空中闪烁着一颗颗明亮的星星。", "Qínglǎng de yèkōng zhōng shǎnshuò zhe yì kē kē míngliàng de xīngxing.", "Di langit malam yang cerah berkelap-kelip butiran bintang yang terang benderang.", hskLevel = 5),
                        Word("w144_8", "平台", "píngtái", "Platform / anjungan", "Kata Benda", "这个在线学习平台为大家提供了丰富的科普课程。", "Zhè gè zàixiàn xuéxí píngtái wèi dàjiā tígōng le fēngfù de kēpǔ kèchéng.", "Platform belajar daring ini menyediakan beragam kursus sains populer bagi semua orang.", hskLevel = 5)
                    ),
                    exercises = bab144Stage2Part1Exercises,
                    exercisesPart1 = bab144Stage2Part1Exercises,
                    exercisesPart2 = bab144Stage2Part2Exercises
                ),
                Lesson(
                    id = "u144_l3",
                    title = "Balon, Ringan-Berat, Segala Sesuatu & Ciri Khas",
                    subtitle = "Kosakata 气球, 轻重, 事物, dan 特征",
                    grammarNote = "Karakteristik benda: 气球 (qìqiú - balon), 轻重 (qīngzhòng - ringan-berat), 事物 (shìwù - segala sesuatu), 特征 (tèzhēng - ciri khas).",
                    newWords = listOf(
                        Word("w144_9", "气球", "qìqiú", "Balon", "Kata Benda", "节日的广场上飘着许多五彩缤纷的气球十分热闹。", "Jiérì de guǎngchǎng shàng piāozhe xǔduō wǔcǎibīnfēn de qìqiú shífēn rènao.", "Di alun-alun saat hari raya melayang banyak balon warna-warni, suasananya sangat meriah.", hskLevel = 5),
                        Word("w144_10", "轻重", "qīngzhòng", "Ringan-berat / bobot", "Kata Benda", "安排工作要分清轻重缓急先把最重要的事做好。", "Ānpái gōngzuò yào fēnqīng qīngzhòng huǎnjí xiān bǎ zuì zhòngyào de shì zuòhǎo.", "Mengatur pekerjaan harus membedakan bobot prioritas, selesaikan hal paling penting lebih dulu.", hskLevel = 5),
                        Word("w144_11", "事物", "shìwù", "Segala sesuatu / benda & hal", "Kata Benda", "保持好奇心能让我们不断发现新鲜事物的乐趣。", "Bǎochí hàoqíxīn néng ràng wǒmen búduàn fāxiàn xīnxiān shìwù de lèqù.", "Menjaga rasa ingin tahu membuat kita terus menemukan keseruan dari hal-hal baru.", hskLevel = 5),
                        Word("w144_12", "特征", "tèzhēng", "Ciri khas / karakteristik", "Kata Benda", "每种岩石都有自己独特的纹理颜色和物理特征。", "Měizhǒng yánshí dōu yǒu zìjǐ dútè de wénlǐ yánsè hé wùlǐ tèzhēng.", "Setiap jenis batuan memiliki tekstur, warna, dan ciri fisik yang unik tersendiri.", hskLevel = 5)
                    ),
                    exercises = bab144Stage3Part1Exercises,
                    exercisesPart1 = bab144Stage3Part1Exercises,
                    exercisesPart2 = bab144Stage3Part2Exercises
                ),
                Lesson(
                    id = "u144_l4",
                    title = "Gumpalan, Bentuk Luar, Materi & Format",
                    subtitle = "Kosakata 团, 外形, 物质, dan 形式",
                    grammarNote = "Wujud & komposisi: 团 (tuán - gumpalan/rombongan), 外形 (wàixíng - bentuk luar), 物质 (wùzhì - materi/zat), 形式 (xíngshì - format).",
                    newWords = listOf(
                        Word("w144_13", "团", "tuán", "Gumpalan / rombongan", "Kata Satuan", "一团团洁白柔软的云朵缓缓飘过蔚蓝的天空。", "Yì tuán tuán jiébái róuruǎn de yúnduǒ huǎnhuǎn piāoguò wèilán de tiānkōng.", "Gumpalan demi gumpalan awan putih lembut melayang perlahan melintasi langit biru.", hskLevel = 5),
                        Word("w144_14", "外形", "wàixíng", "Bentuk luar / wujud", "Kata Benda", "这款环保水杯不仅外形简约时尚而且保温效果极佳。", "Zhè kuǎn huánbǎo shuǐbēi bùjǐn wàixíng jiǎnyuē shíshàng érqiě bǎowēn xiàoguǒ jíjiā.", "Botol minum ramah lingkungan ini tidak hanya bentuk luarnya simpel modern, daya tahannya juga luar biasa.", hskLevel = 5),
                        Word("w144_15", "物质", "wùzhì", "Materi / zat", "Kata Benda", "新鲜蔬菜和水果中含有丰富的维生素等营养物质。", "Xīnxiān shūcài hé shuǐguǒ zhōng hányǒu fēngfù de wéishēngsù děng yíngyǎng wùzhì.", "Sayuran dan buah segar mengandung banyak zat gizi seperti vitamin.", hskLevel = 5),
                        Word("w144_16", "形式", "xíngshì", "Bentuk / format", "Kata Benda", "今年环保宣传活动形式多样有讲座展览和互动游戏。", "Jīnnián huánbǎo xuānchuán huódòng xíngshì duōyàng yǒu jiǎngzuò zhǎnlǎn hé hùdòng yóuxì.", "Format kegiatan kampanye lingkungan tahun ini sangat beragam: ada seminar, pameran, dan permainan interaktif.", hskLevel = 5)
                    ),
                    exercises = bab144Stage4Part1Exercises,
                    exercisesPart1 = bab144Stage4Part1Exercises,
                    exercisesPart2 = bab144Stage4Part2Exercises
                ),
                Lesson(
                    id = "u144_l5",
                    title = "Bentuk Geometris, Keras, Bulat & Berat",
                    subtitle = "Kosakata 形状, 硬, 圆, dan 重量",
                    grammarNote = "Sifat fisik: 形状 (xíngzhuàng - bentuk), 硬 (yìng - keras), 圆 (yuán - bulat), 重量 (zhòngliàng - berat/bobot).",
                    newWords = listOf(
                        Word("w144_17", "形状", "xíngzhuàng", "Bentuk (geometris)", "Kata Benda", "天上的白云随风变幻着各种各样有趣的形状。", "Tiānshàng de báiyún suí fēng biànhuàn zhe gèzhǒng gèyàng yǒuqù de xíngzhuàng.", "Awan putih di langit berubah-ubah mengikuti angin membentuk aneka rupa yang menarik.", hskLevel = 5),
                        Word("w144_18", "硬", "yìng", "Keras / padat", "Kata Sifat", "这种天然花岗岩质地非常硬常被用来修建桥梁。", "Zhè zhǒng tiānrán huāgāngyán zhìdì fēicháng yìng cháng bèi yònglái xiūjiàn qiáoliáng.", "Batu granit alami ini teksturnya sangat keras dan sering digunakan untuk membangun jembatan.", hskLevel = 5),
                        Word("w144_19", "圆", "yuán", "Bulat / bundar", "Kata Sifat", "十五的月亮又大又圆柔和的月光照亮了整个院子。", "Shíwǔ de yuèliang yòu dà yòu yuán róuhé de yuèguāng zhàoliàng le zhěnggè yuànzi.", "Bulan purnama sangat besar dan bulat, cahaya bulannya yang lembut menerangi seluruh halaman.", hskLevel = 5),
                        Word("w144_20", "重量", "zhòngliàng", "Berat / bobot", "Kata Benda", "托运行李时工作人员会先称量每个箱子的重量。", "Tuōyùn xíngli shí gōngzuòrényuán huì xiān chēngliáng měigè xiāngzi de zhòngliàng.", "Saat menitipkan bagasi, petugas akan menimbang berat setiap koper terlebih dahulu.", hskLevel = 5)
                    ),
                    exercises = bab144Stage5Part1Exercises,
                    exercisesPart1 = bab144Stage5Part1Exercises,
                    exercisesPart2 = bab144Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_145",
            unitNumber = 145,
            title = "Warna, Cahaya, Suara & Pesona Indrawi Alam",
            subtitle = "Spektrum warna, cahaya lampu, sinar matahari, bunyi alam, volume, dan keindahan visual",
            bannerTitle = "Warna, Cahaya & Suara",
            emoji = "",
            level = "Level 145 (HSK 5)",
            story = LearningRepository.stories.first(),
            nodes = listOf(
                PathNode("u145_n1", "Redup, Putih, Berwarna & Sembunyi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u145_l1"),
                PathNode("u145_n2", "Lampu, Berteduh, Cerah & Cahaya", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u145_l2"),
                PathNode("u145_n3", "Hitam, Merah, Mentimun & Debu", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u145_l3"),
                PathNode("u145_n4", "Abu-abu, Rona Wajah, Terpesona & Ramai", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u145_l4"),
                PathNode("u145_n5", "Nuansa Warna, Bunyi, Volume & Ungu", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u145_l5"),
                PathNode("u145_n6", "Kuis Cerita Bab 145", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u145_l1"),
                PathNode("u145_n7", "Review & Checkpoint Bab 145", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u145_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u145_l1",
                    title = "Redup, Putih, Berwarna-warni & Bersembunyi",
                    subtitle = "Kosakata 暗, 白, 彩色, dan 藏",
                    grammarNote = "Kontras warna & visual: 暗 (àn - gelap/redup), 白 (bái - putih), 彩色 (cǎisè - berwarna-warni), 藏 (cáng - bersembunyi/menyimpan).",
                    newWords = listOf(
                        Word("w145_1", "暗", "àn", "Gelap / redup", "Kata Sifat", "屋里光线太暗了读书时记得打开台灯保护眼睛。", "Wūlǐ guāngxiàn tài àn le dúshū shí jìde dǎkāi táidēng bǎohù yǎnjing.", "Cahaya di dalam ruangan terlalu redup, ingat nyalakan lampu meja saat membaca demi menjaga mata.", hskLevel = 5),
                        Word("w145_2", "白", "bái", "Putih", "Kata Sifat", "下了一夜大雪早上推开窗户满眼都是洁白的世界。", "Xià le yí yè dàxuě zǎoshang tuīkāi chuānghu mǎnyǎn dōu shì jiébái de shìjiè.", "Salju lebat turun semalaman, pagi ini saat membuka jendela seluruh pemandangan putih bersih.", hskLevel = 5),
                        Word("w145_3", "彩色", "cǎisè", "Berwarna-warni", "Kata Sifat", "小画家用彩色画笔在画纸上描绘出美丽的春天。", "Xiǎo huàjiā yòng cǎisè huàbǐ zài huàzhǐ shàng miáohuì chū měilì de chūntiān.", "Pelukis cilik itu menggunakan pensil warna-warni melukis musim semi yang indah di atas kertas.", hskLevel = 5),
                        Word("w145_4", "藏", "cáng", "Bersembunyi / menyimpan", "Kata Kerja", "茂密的森林深处藏着一处鲜为人知的清澈瀑布。", "Màomì de sēnlín shēnchù cáng zhe yí chù xiǎnwéirénzhī de qīngchè pùbù.", "Di kedalaman hutan lebat tersembunyi sebuah air terjun jernih yang jarang diketahui orang.", hskLevel = 5)
                    ),
                    exercises = bab145Stage1Part1Exercises,
                    exercisesPart1 = bab145Stage1Part1Exercises,
                    exercisesPart2 = bab145Stage1Part2Exercises
                ),
                Lesson(
                    id = "u145_l2",
                    title = "Cahaya Lampu, Berteduh, Cerah & Sinar",
                    subtitle = "Kosakata 灯光, 躲, 光明, dan 光线",
                    grammarNote = "Permainan cahaya: 灯光 (dēngguāng - cahaya lampu), 躲 (duǒ - berlindung/menghindar), 光明 (guāngmíng - terang/cerah), 光线 (guāngxiàn - cahaya).",
                    newWords = listOf(
                        Word("w145_5", "灯光", "dēngguāng", "Cahaya lampu", "Kata Benda", "夜晚河畔柔和的灯光倒映在水面上格外迷人。", "Yèwǎn hépàn róuhé de dēngguāng dàoyìng zài shuǐmiàn shàng géwài mírén.", "Di malam hari, cahaya lampu tepi sungai yang lembut memantul di permukaan air, sangat mempesona.", hskLevel = 5),
                        Word("w145_6", "躲", "duǒ", "Berlindung / bersembunyi", "Kata Kerja", "突然下起了阵雨行人们纷纷跑进走廊里躲雨。", "Tūrán xiàqǐ le zhènyǔ xíngrén men fēnfēn pǎo jìn zǒuláng lǐ duǒ yǔ.", "Hujan rintik turun mendadak, para pejalan kaki bergegas berlari ke koridor untuk berteduh.", hskLevel = 5),
                        Word("w145_7", "光明", "guāngmíng", "Terang benderang / cerah", "Kata Sifat", "绿色环保产业符合时代趋势前景非常光明。", "Lǜsè huánbǎo chǎnyè fúhé shídài qūshì qiánjǐng fēicháng guāngmíng.", "Industri hijau ramah lingkungan sesuai dengan tren zaman dan prospeknya sangat cerah.", hskLevel = 5),
                        Word("w145_8", "光线", "guāngxiàn", "Cahaya / sinar", "Kata Benda", "清晨柔和的光线透过树叶的缝隙洒在林间小路上。", "Qīngchén róuhé de guāngxiàn tòuguò shùyè de fèngxì sǎ zài línjiān xiǎolù shàng.", "Cahaya pagi yang lembut menembus celah dedaunan dan menyinari jalan setapak di hutan.", hskLevel = 5)
                    ),
                    exercises = bab145Stage2Part1Exercises,
                    exercisesPart1 = bab145Stage2Part1Exercises,
                    exercisesPart2 = bab145Stage2Part2Exercises
                ),
                Lesson(
                    id = "u145_l3",
                    title = "Hitam, Merah, Mentimun & Debu",
                    subtitle = "Kosakata 黑, 红, 黄瓜, dan 灰",
                    grammarNote = "Warna & keseharian: 黑 (hēi - hitam/gelap), 红 (hóng - merah), 黄瓜 (huángguā - mentimun), 灰 (huī - abu/debu).",
                    newWords = listOf(
                        Word("w145_9", "黑", "hēi", "Hitam / gelap", "Kata Sifat", "冬天天黑得早下午五点半街灯就全亮了。", "Dōngtiān tiān hēi de zǎo xiàwǔ wǔdiǎn bàn jiēdēng jiù quán liàng le.", "Di musim dingin hari cepat gelap, pukul setengah enam sore lampu jalan sudah menyala semua.", hskLevel = 5),
                        Word("w145_10", "红", "hóng", "Merah", "Kata Sifat", "深秋时节漫山遍野的枫叶红得像燃烧的晚霞。", "Shēnqiū shíjié mànshān biànyě de fēngyè hóng de xiàng ránshāo de wǎnxiá.", "Di penghujung musim gugur, daun maple di seluruh bukit memerah bagaikan cahaya senja.", hskLevel = 5),
                        Word("w145_11", "黄瓜", "huángguā", "Mentimun", "Kata Benda", "夏天凉拌一盘清脆爽口的拍黄瓜既开胃又解暑。", "Xiàtiān liángbàn yì pán qīngcuì shuǎngkǒu de pāi huángguā jì kāiwèi yòu jiěshǔ.", "Di musim panas, sepiring salad mentimun renyah segar menggugah selera sekaligus menyegarkan.", hskLevel = 5),
                        Word("w145_12", "灰", "huī", "Abu / debu", "Kata Benda", "这排书架好久没擦了上面落了细细一层灰。", "Zhè pái shūjià hǎojiǔ méi cā le shàngmiàn luò le xìxì yì céng huī.", "Deretan rak buku ini sudah lama tidak dilap, di atasnya tertutupi selapis debu halus.", hskLevel = 5)
                    ),
                    exercises = bab145Stage3Part1Exercises,
                    exercisesPart1 = bab145Stage3Part1Exercises,
                    exercisesPart2 = bab145Stage3Part2Exercises
                ),
                Lesson(
                    id = "u145_l4",
                    title = "Warna Abu-abu, Rona Wajah, Terpesona & Ramai",
                    subtitle = "Kosakata 灰色, 脸色, 迷, dan 闹",
                    grammarNote = "Nuansa & suasana: 灰色 (huīsè - abu-abu), 脸色 (liǎnsè - rona wajah), 迷 (mí - terpesona/tersesat), 闹 (nào - ramai/gaduh).",
                    newWords = listOf(
                        Word("w145_13", "灰色", "huīsè", "Warna abu-abu", "Kata Benda", "快下雨了原本蔚蓝的天空渐渐变成了灰沉的灰色。", "Kuài xiàyǔ le yuánběn wèilán de tiānkōng jiànjiàn biànchéng le huīchén de huīsè.", "Sebentar lagi turun hujan, langit yang semula biru perlahan berubah menjadi warna abu-abu mendung.", hskLevel = 5),
                        Word("w145_14", "脸色", "liǎnsè", "Rona wajah / ekspresi muka", "Kata Benda", "看你脸色有点苍白是不是最近太累没休息好。", "Kàn nǐ liǎnsè yǒudiǎn cāngbái shìbushì zuìjìn tài lèi méi xiūxi hǎo.", "Rona wajahmu tampak agak pucat, apakah belakangan ini terlalu lelah dan kurang istirahat?", hskLevel = 5),
                        Word("w145_15", "迷", "mí", "Terpesona / tersesat", "Kata Kerja", "山谷里雾气很浓徒步时要紧跟队伍别迷路了。", "Shāngǔ lǐ wùqì hěn nóng túbù shí yào jǐngēn duìwu bié mílù le.", "Kabut di lembah sangat tebal, saat mendaki ikuti rombongan erat-erat agar tidak tersesat.", hskLevel = 5),
                        Word("w145_16", "闹", "nào", "Ramai / gaduh / berisik", "Kata Sifat", "傍晚的夜市人声鼎沸十分热闹充满了生活气息。", "Bàngwǎn de yèshì rénshēng dǐngfèi shífēn rènao chōngmǎn le shēnghuó qìxī.", "Pasar malam menjelang senja sangat ramai penuh hiruk-pikuk dan nuansa kehidupan sehari-hari.", hskLevel = 5)
                    ),
                    exercises = bab145Stage4Part1Exercises,
                    exercisesPart1 = bab145Stage4Part1Exercises,
                    exercisesPart2 = bab145Stage4Part2Exercises
                ),
                Lesson(
                    id = "u145_l5",
                    title = "Nuansa Warna, Bunyi, Volume & Ungu",
                    subtitle = "Kosakata 色彩, 响声, 音量, dan 紫",
                    grammarNote = "Indra penglihatan & pendengaran: 色彩 (sècǎi - nuansa warna), 响声 (xiǎngshēng - bunyi), 音量 (yīnliàng - volume), 紫 (zǐ - ungu).",
                    newWords = listOf(
                        Word("w145_17", "色彩", "sècǎi", "Warna / nuansa warna", "Kata Benda", "秋天的山林色彩斑斓金黄火红与翠绿交织在一起。", "Qiūtiān de shānlín sècǎi bānlán jīnhuáng huǒhóng yǔ cuìlǜ jiāozhī zàiyìqǐ.", "Hutan pegunungan di musim gugur penuh nuansa warna: kuning emas, merah menyala, dan hijau berpadu.", hskLevel = 5),
                        Word("w145_18", "响声", "xiǎngshēng", "Suara bunyi / gemuruh", "Kata Benda", "微风吹动屋檐下的风铃发出一阵清脆悦耳的响声。", "Wēifēng chuīdòng wūyán xià de fēnglíng fāchū yí zhèn qīngcuì yuèěr de xiǎngshēng.", "Angin sepoi-sepoi menggerakkan lonceng angin di bawah atap, mengeluarkan bunyi nyaring yang merdu.", hskLevel = 5),
                        Word("w145_19", "音量", "yīnliàng", "Volume suara", "Kata Benda", "在公共交通工具上听音乐请戴耳机或调低音量。", "Zài gōnggòng jiāotōng gōngjù shàng tīng yīnyuè qǐng dài ěrjī huò tiáodī yīnliàng.", "Saat mendengarkan musik di transportasi umum, harap pakai earphone atau kecilkan volume.", hskLevel = 5),
                        Word("w145_20", "紫", "zǐ", "Ungu", "Kata Sifat", "山谷里成片的紫色薰衣草盛开时宛如梦幻的花海。", "Shāngǔ lǐ chéngpiàn de zǐsè xūnyīcǎo shèngkāi shí wǎnrú mènghuàn de huāhǎi.", "Hamparan bunga lavender warna ungu di lembah saat mekar bagaikan lautan bunga yang memukau.", hskLevel = 5)
                    ),
                    exercises = bab145Stage5Part1Exercises,
                    exercisesPart1 = bab145Stage5Part1Exercises,
                    exercisesPart2 = bab145Stage5Part2Exercises
                )
            )
        )
    )
}
