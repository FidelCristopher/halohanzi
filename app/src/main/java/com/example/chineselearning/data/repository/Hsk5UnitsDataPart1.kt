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
        )
    )
}
